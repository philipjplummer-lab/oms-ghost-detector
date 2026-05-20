package com.ng.oa.spring_boot_ghost_detector.service;

import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import javax.annotation.PreDestroy;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;

import com.ng.oa.monitor.Monitor;
import com.ng.oa.monitor.data.PlayerContainer;
import com.ng.oa.monitor.data.PlayerContainerManager;
import com.ng.oa.monitor.state.GhostImageManager;
import com.ng.oa.monitor.state.GhostInfoContainer;
import com.ng.oa.monitor.writers.WriterManager;

/**
 * Spring Boot Service Class. This starts up prior to the Controllers
 */
@Service
public class PlayerService {

	/**
	 * Map of players represented by their System UUID and their PlayerContainer.
	 * This map is passed in used by the Controller wich pulblishes it out as JSON
	 */
	private ConcurrentHashMap<UUID, PlayerContainer> playerContainerMap;
	/**
	 * This is a list contains a wrapper class for the "Ghost" that are loose and
	 * need to be detected
	 */
	private ArrayList<GhostInfoContainer> ghostContainerList;
	/**
	 * Monitor is the entry point of the OMS/UCI facing side of things
	 */
	private Monitor monitor;
	/**
	 * Used by controller to tell the OMS/UCI side of things to send out updated
	 * GhostMT messages
	 */
	private WriterManager writerManager;
	private Thread monitorThread;

	public PlayerService() {
		final ArrayList<String> ghostDetectImagesFileArray = getGhostDetectorImageFilesFromJar();

		monitorThread = new Thread(() -> {
			this.monitor = new Monitor(ghostDetectImagesFileArray);
			// Wait/loop untill the WriterManager is initialized via the Monitor
			while (monitor.getWriterManager() == null) {
				try {
					Thread.sleep(10000);
					System.out.println("writerManager is null");
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			this.writerManager = monitor.getWriterManager();
		}, "Monitor Thread");
		monitorThread.start();
		playerContainerMap = PlayerContainerManager.getInstance().getPlayerContainerLookUp();
		ghostContainerList = GhostImageManager.getInstance().getGhostContainerList();
	}

	/**
	 * Shut down the monitor OMS/UCI facing side before shutting down the Spring
	 * Boot Service
	 */
	@PreDestroy
	public void shutdownMonitor() {

		monitor.shutdown();
		monitorThread.interrupt();
		try {
			monitorThread.join(5000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/**
	 * Getter for player map containing System UUID and repective PlayerContainer.
	 * 
	 * @return
	 */
	public Map<UUID, PlayerContainer> getPlayerContainerMap() {
		return playerContainerMap;
	}

	/**
	 * Getter for OMS/UCI facing WriterManager
	 * 
	 * @return
	 */
	public WriterManager getWriterManager() {

		return writerManager;
	}

	/**
	 * Getter for Array of Loose Ghosts
	 * 
	 * @return
	 */
	public ArrayList<GhostInfoContainer> getGhostInfoContainerList() {
		return ghostContainerList;
	}

	/**
	 * This function gets the ghost image names from the jar, if it is running from
	 * the pakcaged jar via: mvn package If running: mvn spring-boot:run this method
	 * will fail, and return an empty list, but the GhostImageManager will populate
	 * them from within the reources directory
	 * 
	 * @return List of the Ghost Image names as Strings
	 */
	private ArrayList<String> getGhostDetectorImageFilesFromJar() {
		PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
		Resource[] resources = null;
		ArrayList<String> ghostImageNameList = new ArrayList<>();
		try {
			resources = resolver.getResources("classpath:BOOT-INF/classes/static/ghost-images/**");

			if (resources != null) {
				for (Resource res : resources) {
					if (!res.getFilename().isEmpty()) {
						ghostImageNameList.add(res.getFilename());
						System.out.println("Found Ghost Image: " + res.getFilename());
					}
				}
			}
		} catch (Exception e) {
			System.out.println("Unable to find resource in Jar or program is running without a packaged Jar.\n"
					+ "The GhostImageManger will try to find GhostImages in the resource dir later.");
		}

		return ghostImageNameList;
	}
}
