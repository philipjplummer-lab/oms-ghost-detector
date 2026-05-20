package com.ng.oa.spring_boot_ghost_detector.controller;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.ng.oa.monitor.writers.WriterManager;
import com.ng.oa.spring_boot_ghost_detector.service.PlayerService;

/**
 * Controller managing the loose ghosts
 */
@RestController
@RequestMapping("api")
@CrossOrigin(origins = "*")
@EnableScheduling
public class GhostController {
	/**
	 * Interval to push updated json Ghost information (value: {@VALUE}) 
	*/ 
	private static final int PUSH_GHOST_JSON_MS = 1000;
	/**
	 * Factor used to send new messages vs update page (value: {@VALUE}) 
	 */
	private static final int UPDATE_TO_SEND_FACTOR = 30;
	// Initialize counter to the value at which to send GhostMT messages
	private int sendNewGhostMtMsgsCounter = PUSH_GHOST_JSON_MS * UPDATE_TO_SEND_FACTOR;
	private final PlayerService service;
	private WriterManager writerManager;

	// Store all active client connections, using a ConcurrentHashMap as opposed to
	// a HashSet to make this thread safe
	private final Set<SseEmitter> emittersToClientsSet = Collections.newSetFromMap(new ConcurrentHashMap<>());

	public GhostController(PlayerService service) {
		this.service = service;
		this.writerManager = service.getWriterManager();
	}
	
	/**
	 * Emitters are 1 to 1, so for every client subscribed, a new emitter is added
	 * This code just establishes the connection, data is pushed every second by
	 * updateEmittersToClientsSet method.
	 * Maps to IP:PORT/api/ghost
	 * @return
	 */
	@GetMapping(value = "ghost")
	public SseEmitter subscribe() {
		SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
		emittersToClientsSet.add(emitter);		
		// Clean up on disconnect automatically
		emitter.onCompletion(() -> emittersToClientsSet.remove(emitter));
		emitter.onTimeout(() -> emittersToClientsSet.remove(emitter));
		return emitter;
	}

	/**
	 * This is the update and clean up function. At the specified fixed rate of 
	 * {@VALUE #PUSH_GHOST_JSON_MS} it will push an updated event to each 
	 * connected client. if for some reason there is an error when trying 
	 * to push to client it will remove the client from the 
	 * emiitersToClientsSet
	 */
	@Scheduled(fixedDelay = PUSH_GHOST_JSON_MS)
	private void updateEmittersToClientsSet() {
		// Just needed for start up to allow the Monitor to instantiate
		while(service.getWriterManager() == null) {
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		writerManager = service.getWriterManager();

		if (sendNewGhostMtMsgsCounter == (PUSH_GHOST_JSON_MS * UPDATE_TO_SEND_FACTOR)) {
			writerManager.sendUpdatedGhostMessages();
			sendNewGhostMtMsgsCounter = 0;
		}
		else {
			sendNewGhostMtMsgsCounter += PUSH_GHOST_JSON_MS;
		}
		
		Set<SseEmitter> disconnectedClients = new HashSet<>();
		SseEmitter.SseEventBuilder event = SseEmitter.event().data(service.getGhostInfoContainerList(),
				MediaType.APPLICATION_JSON);
		
		emittersToClientsSet.forEach(emitter -> {
			try {
				emitter.send(event);
			}
			catch(IOException e) {
				disconnectedClients.add(emitter);
			}
		});
		
		emittersToClientsSet.removeAll(disconnectedClients);
	}
}
