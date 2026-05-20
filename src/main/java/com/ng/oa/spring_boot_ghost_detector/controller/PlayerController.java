package com.ng.oa.spring_boot_ghost_detector.controller;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.ng.oa.monitor.data.PlayerContainerManager;
import com.ng.oa.monitor.writers.WriterManager;
import com.ng.oa.spring_boot_ghost_detector.service.PlayerService;

import uci.types.CommandStateEnum;

@RestController
@RequestMapping("api")
@CrossOrigin(origins = "*")
@EnableScheduling
public class PlayerController {

	/**
	 * Interval at which inactive players will be removed from the
	 * front/back end
	 */
	private static final int INACTIVE_PLAYER_REMOVAL_MS = 2500;
	private final PlayerService service;
	private WriterManager writerManager;

	/**
	 * Store all active client connections, using a ConcurrentHashMap as opposed to
	 * a HashSet to make this thread safe
	 */
	private final Set<SseEmitter> emittersToClientsSet = Collections.newSetFromMap(new ConcurrentHashMap<>());

	public PlayerController(PlayerService service) {
		this.service = service;
		this.writerManager = service.getWriterManager();
	}
	
	/**
	 * Emitters are 1 to 1, so for every client subscribed, a new emitter is added
	 * This code just establishes the connection, data is pushed every second by
	 * updateEmittersToClientsSet method. Maps to IP:PORT/api/states
	 * @return
	 */
	@GetMapping(value = "states")
	public SseEmitter subscribe() {
		SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
		emittersToClientsSet.add(emitter);		
		// Clean up on disconnect automatically
		emitter.onCompletion(() -> emittersToClientsSet.remove(emitter));
		emitter.onTimeout(() -> emittersToClientsSet.remove(emitter));
		return emitter;
	}

	/**
	 * The front end will post actions for each system uuid on button clicks. This
	 * method will intercet those actions, and call the respective writer method
	 * for the action and pass in the calling system uuid
	 * 
	 * @param systemUuid
	 * @param action
	 * @return
	 */
	@PostMapping("/{systemUuid}/{action}")
	public ResponseEntity<?> handleSystemAction(@PathVariable String systemUuid, @PathVariable String action) {
		if (writerManager == null) {
			writerManager = service.getWriterManager();
		}
		try {
			switch (action) {
				case "sendServiceStatusDataRequest":
					writerManager.sendServiceStatusDataRequest(systemUuid);
					break;
				case "sendSubsystemStatusDataRequest":
					writerManager.sendSubsystemStatusDataRequest(systemUuid);
					break;
				// They should reject this in Challenge 3
				case "sendGhostDectectorCommand(NEW) P&P=3":
					writerManager.sendGhostDetectorCommand(systemUuid, CommandStateEnum.NEW, 3);
					break;
				// They should accept this in Challenge 3	
				case "sendGhostDectectorCommand(NEW) P&P=2":
					writerManager.sendGhostDetectorCommand(systemUuid, CommandStateEnum.NEW, 2);
					break;
				// They should accept this in Challenge 4
				case "sendGhostDectectorCommand(NEW) P&P=1":
					writerManager.sendGhostDetectorCommand(systemUuid, CommandStateEnum.NEW, 1);
					break;				
				case "sendGhostDectectorCommand(CANCEL)":
					writerManager.sendGhostDetectorCommand(systemUuid, CommandStateEnum.CANCEL, 2);
					break;
				case "sendGhostDectectorSettingsCommand":
					writerManager.sendGhostDetectorSettingsCommand(systemUuid);
					break;
				default:
					return ResponseEntity.badRequest().body("Invalid action");
			}
			return ResponseEntity.ok().body("Action: " + action + " completed for system: " + systemUuid);
		} catch (Exception e) {
			String errorMsg = e.toString();
			return ResponseEntity.internalServerError().body(errorMsg);
		}
	}

	/**
	 * This is the update and clean up function. At the specified fixed rate it
	 * will push an updated event to each connected client, if for some reason there
	 * is an error when trying to push to client it will remove the client from the 
	 * emiitersToClientsSet
	 */
	@Scheduled(fixedDelay = 1000)
	private void updateEmittersToClientsSet() {
		
		Set<SseEmitter> disconnectedClients = new HashSet<>();
		
		SseEmitter.SseEventBuilder event = SseEmitter.event().data(service.getPlayerContainerMap(),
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
	
	/**
	 * Call player removal method at the specified fixed rate.
	 * of {@VALUE #INACTIVE_PLAYER_REMOVAL_MS}
	 */
	@Scheduled(fixedDelay = INACTIVE_PLAYER_REMOVAL_MS)
	private void removeInactivePlayers() {
		PlayerContainerManager.getInstance().removeInactivePlayers();
	}
}
