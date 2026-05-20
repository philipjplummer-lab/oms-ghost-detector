package com.ng.oa.monitor.data;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.processors.MsgProcManager;

import uci.types.SystemID_Type;

public class PlayerContainerManager {

	private static final long TIME_TO_BOOT_PLAYER_IN_MILLISECONDS = 10000;
	private static PlayerContainerManager playerStateManager;
	private ConcurrentHashMap<UUID, PlayerContainer> playerContainerLookUp;
	private Logger logger;

	private PlayerContainerManager() {
		playerContainerLookUp = new ConcurrentHashMap<>();
		logger = LogManager.getLogger(this.getClass());
	}

	public static PlayerContainerManager getInstance() {

		if (playerStateManager == null) {
			playerStateManager = new PlayerContainerManager();
		}
		return playerStateManager;
	}

	public MsgProcManager getMsgProcManager(SystemID_Type sysId) {

		PlayerContainer playerContainer = getPlayerContainer(sysId);
		return playerContainer.getMsgProcManager();
	}

	public ConcurrentHashMap<UUID, PlayerContainer> getPlayerContainerLookUp() {
		return playerContainerLookUp;
	}

	/**
	 * Will removed a player, as they have been deemed "inactive" if they have not
	 * sent a message w/in {@value #TIME_TO_BOOT_PLAYER_IN_MILLISECONDS}
	 * Milliseconds
	 */
	public synchronized void removeInactivePlayers() {
		Temporal curTime = Instant.now();

		// Concurrent maps allow removal via forEach
		playerContainerLookUp.forEach((uuid, playerCont) -> {
			Temporal lastUpdated = playerCont.getMsgProcManager().getLastMessageRecieved();
			// Last received message was malformed, remove player
			if (lastUpdated == null) {
				logger.info("Removing Player: " + playerCont.getPlayerSysId().getDescriptiveLabel()
						+ "to preserve Monitor functions.\nLast received was malformed, internal logic"
						+ "was unable to operate. Fix message and try again.\n");
				playerContainerLookUp.remove(uuid);
			} else {
				Long minsElapsed = Duration.between(lastUpdated, curTime).toMillis();
				if (minsElapsed > TIME_TO_BOOT_PLAYER_IN_MILLISECONDS) {
					playerContainerLookUp.remove(uuid);
					logger.info("Removing Player: " + playerCont.getPlayerSysId().getDescriptiveLabel()
							+ "\n Player has not not sent a message w/in " + TIME_TO_BOOT_PLAYER_IN_MILLISECONDS
							+ "Milliseconds.");
				}
			}
		});
	}

	/**
	 * This will generated a new Player container if ANY Message with a
	 * new/different System UUID in the message header is received.
	 * 
	 * @param sysId
	 * @return
	 */
	private synchronized PlayerContainer getPlayerContainer(SystemID_Type sysId) {
		UUID sysUuid = sysId.getUUID();
		if (!playerContainerLookUp.containsKey(sysUuid)) {
			PlayerContainer playerState = new PlayerContainer(sysId);
			playerContainerLookUp.put(sysId.getUUID(), playerState);
		}
		return playerContainerLookUp.get(sysUuid);
	}
}
