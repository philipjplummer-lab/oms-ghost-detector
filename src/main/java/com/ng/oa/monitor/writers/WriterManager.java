package com.ng.oa.monitor.writers;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.data.PlayerContainer;
import com.ng.oa.monitor.data.PlayerContainerManager;
import com.ng.oa.monitor.msgfactory.GhostDetectorCommandFactory;
import com.ng.oa.monitor.msgfactory.GhostDetectorSettingsCommandFactory;
import com.ng.oa.monitor.msgfactory.GhostFactory;
import com.ng.oa.monitor.msgfactory.ServiceStatusDataRequestFactory;
import com.ng.oa.monitor.msgfactory.SubsystemStatusDataRequestFactory;
import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.GhostImageManager;

import uci.AbstractServiceBusConnection;
import uci.types.CommandStateEnum;
import uci.types.GhostDetectorCommandMT;
import uci.types.GhostDetectorSettingsCommandMT;
import uci.types.GhostMT;
import uci.types.ServiceStatusDataRequestMT;
import uci.types.SubsystemStatusDataRequestMT;

public class WriterManager {

	private ConcurrentHashMap<UUID, PlayerContainer> playerContainerLookUp;
	private static AbstractServiceBusConnection asb;
	private Logger logger;
	// Writers
	private ServiceStatusDataRequestWriter serviceStatusDataRequestWriter;
	private SubsystemStatusDataRequestWriter subsystemStatusDataRequestWriter;
	private GhostDetectorCommandWriter ghostDetectorCommandWriter;
	private GhostDetectorSettingsCommandWriter ghostDetectorSettingsCommandWriter;
	private GhostWriter ghostWriter;
	// Factories
	private ServiceStatusDataRequestFactory serviceStatusDataRequestFactory;
	private SubsystemStatusDataRequestFactory subsystemStatusDataRequestFactory;
	private GhostDetectorCommandFactory ghostDetectorCommandFactory;
	private GhostDetectorSettingsCommandFactory ghostDetectorSettingsCommandFactory;
	private GhostFactory ghostFactory;
	
	/**
	 * At this point we are not creating any service, subsystem or system status
	 * message to write out but could make them if needed.
	 * private ServiceStatusWriter serviceStatusWriter;
	 * private SystemStatusWriter systemStatusWriter;
	 * private SubsystemStatusWriter subsystemStatusWriter;
	 */
	public WriterManager(AbstractServiceBusConnection asb) {
		this.asb = asb;
		logger = LogManager.getLogger(this.getClass());
		try {
			createWriters(asb);
			createMsgFactories(asb);
			playerContainerLookUp = PlayerContainerManager.getInstance().getPlayerContainerLookUp();
		}
		catch (Exception e) {
			logger.fatal(e);
		}
	}

	/**
	 * Helper method to shutdown the writers gracefully
	 */
	public void shutdownWriters() {
		serviceStatusDataRequestWriter.shutdown();
		subsystemStatusDataRequestWriter.shutdown();
		ghostDetectorCommandWriter.shutdown();
		ghostDetectorSettingsCommandWriter.shutdown();
		ghostWriter.shutdown();
	}

	/**
	 * Helper method to send the ServiceStatusDataRequest to a specific player
	 * 
	 * @param systemUuidString
	 */
	public void sendServiceStatusDataRequest(String systemUuidString) {
		UUID systemUuid = UUID.fromString(systemUuidString);
		if (!playerContainerExists(systemUuid)) {
			return;
		}
		PlayerContainer playerContainer = playerContainerLookUp.get(systemUuid);
		UUID requestUUID = asb.generateUUID();
		ServiceStatusDataRequestMT serviceStatusDataRequestMsg = serviceStatusDataRequestFactory
				.generateStatusDataRequestMsg(playerContainer, systemUuid, requestUUID);
		serviceStatusDataRequestWriter.write(serviceStatusDataRequestMsg);
		LocalTime now = LocalTime.now();
		String formattedTime = "Sent - " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		playerContainer.getPlayerState().getChallengeOneState()
				.setServiceStatusDataRequestStatusTimeSent(formattedTime);
		playerContainer.getPlayerState().getMessages()
				.setServiceStatusDataRequestMT(serviceStatusDataRequestMsg.clone());
	}

	/**
	 * Helper method to send the SubsystemStatusDataRequest to a specific player
	 * 
	 * @param systemUuidString
	 */
	public void sendSubsystemStatusDataRequest(String systemUuidString) {
		UUID systemUuid = UUID.fromString(systemUuidString);
		if (!playerContainerExists(systemUuid)) {
			return;
		}
		PlayerContainer playerContainer = playerContainerLookUp.get(systemUuid);
		UUID requestUUID = asb.generateUUID();
		SubsystemStatusDataRequestMT subsystemtatusDataRequestMsg = subsystemStatusDataRequestFactory
				.generateStatusDataRequestMsg(playerContainer, systemUuid, requestUUID);
		subsystemStatusDataRequestWriter.write(subsystemtatusDataRequestMsg);
		LocalTime now = LocalTime.now();
		String formattedTime = "Sent - " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		playerContainer.getPlayerState().getChallengeOneState()
				.setSubsystemStatusDataRequestStatusTimeSent(formattedTime);
		playerContainer.getPlayerState().getMessages()
				.setSubsystemStatusDataRequestMT(subsystemtatusDataRequestMsg.clone());
	}

	/**
	 * Helper method to send the ghost detector command to a specific player
	 * 
	 * @param systemUuidString
	 * @param state
	 * @param priorityAndPrecedence
	 */
	public void sendGhostDetectorCommand(String systemUuidString, CommandStateEnum state, int priorityAndPrecedence) {
		UUID systemUuid = UUID.fromString(systemUuidString);
		if (!playerContainerExists(systemUuid)) {
			return;
		}
		PlayerContainer playerContainer = playerContainerLookUp.get(systemUuid);
		GhostDetectorCommandMT ghostDetectorCommandMsg = ghostDetectorCommandFactory
				.generateGhostDetectorCommandMsg(playerContainer, systemUuid, state, priorityAndPrecedence);
		ghostDetectorCommandWriter.write(ghostDetectorCommandMsg);
		updateGhostDetectorCommandRelatedStates(playerContainer, priorityAndPrecedence);
		playerContainer.getPlayerState().getMessages().setGhostDetectorCommandMT(ghostDetectorCommandMsg.clone());
	}

	/**
	 * Helper method to send the ghost detector settings command to a specific player
	 * 
	 * @param systemUuidString
	 */
	public void sendGhostDetectorSettingsCommand(String systemUuidString) {
		UUID systemUuid = UUID.fromString(systemUuidString);
		if (!playerContainerExists(systemUuid)) {
			return;
		}
		PlayerContainer playerContainer = playerContainerLookUp.get(systemUuid);
		GhostDetectorSettingsCommandMT ghostDetectorSettingsCommandMsg = ghostDetectorSettingsCommandFactory
				.generateGhostDetectorSettingsCommandMsg(playerContainer, systemUuid);
		try {
			ghostDetectorSettingsCommandWriter.write(ghostDetectorSettingsCommandMsg);
		} catch (Exception e) {
			logger.error("Error when writing GhostDetectorSettingsCommandMT");
			throw new NullPointerException("Error when writing GhostDetectorSettingsCommandMT");
		}
		// Hold onto the message in case it needs to be referenced later
		playerContainer.getPlayerState().getMessages().setGhostDetectorSettingsCommandMT(ghostDetectorSettingsCommandMsg.clone());
		// Update the challenge states
		playerContainer.getPlayerState().getChallengeThreeState().setPlayerRequestedSettingsCommand(COLOR_ENUM.NORMAL);
		playerContainer.getPlayerState().getChallengeFourState().setPlayerRequestedSettingsCommand(COLOR_ENUM.NORMAL);
	}	

	/**
	 * Helper method to update the the challenge states based on the player and the specific priority and precedence
	 * contained in the instructions
	 * 
	 * @param playerContainer
	 * @param priorityAndPrecedence
	 */
	private void updateGhostDetectorCommandRelatedStates(PlayerContainer playerContainer, int priorityAndPrecedence) {
		switch(priorityAndPrecedence) {
			case 3:
				playerContainer.getPlayerState().getChallengeThreeState().setPlayerRequestedCommandPriorityThree(COLOR_ENUM.NORMAL);
				break;
			case 2:
				playerContainer.getPlayerState().getChallengeThreeState().setPlayerRequestedCommandPriorityTwo(COLOR_ENUM.NORMAL);
				break;
			case 1:
				playerContainer.getPlayerState().getChallengeFourState().setPlayerRequestedCommandPriorityOne(COLOR_ENUM.NORMAL);
				break;
			default:
		}
	}

	/**
	 * Called by GhostController to send updated ghost messages
	 * over the ASB
	 */
	public synchronized void sendUpdatedGhostMessages() {
		
		GhostImageManager ghostManger = GhostImageManager.getInstance();
		ghostManger.updateGhostLocation();
		ghostManger.getGhostContainerList().forEach(ghostCont -> {
			GhostMT ghostMt = ghostFactory.generateGhostMT(ghostCont);
			ghostWriter.write(ghostMt);
		});
	}
	
	/**
	 * Helper method to check if the player container exists
	 * @param systemUuid
	 * @return true if it exist else false
	 */
	private boolean playerContainerExists(UUID systemUuid) {
		if (!playerContainerLookUp.containsKey(systemUuid)) {
			logger.fatal("Unable to find system with UUID of: " + systemUuid.toString());
			return false;
		}
		return true;
	}

	/**
	 * Helper method to start up the writers
	 * @param asb
	 */
	private void createWriters(AbstractServiceBusConnection asb) {
		serviceStatusDataRequestWriter = new ServiceStatusDataRequestWriter(asb);
		subsystemStatusDataRequestWriter = new SubsystemStatusDataRequestWriter(asb);
		ghostDetectorCommandWriter = new GhostDetectorCommandWriter(asb);
		ghostDetectorSettingsCommandWriter = new GhostDetectorSettingsCommandWriter(asb);
		ghostWriter = new GhostWriter(asb);

		/**
		 * At this point we are not creating any service, subsystem or system status
		 * message to write out. However, any added messages would need writers
		 * added here.
		 */
	}

	/**
	 * Helper method to create the message factories
	 * @param asb
	 */
	private void createMsgFactories(AbstractServiceBusConnection asb) {
		serviceStatusDataRequestFactory = new ServiceStatusDataRequestFactory(asb);
		subsystemStatusDataRequestFactory = new SubsystemStatusDataRequestFactory(asb);
		ghostDetectorCommandFactory = new GhostDetectorCommandFactory(asb);
		ghostDetectorSettingsCommandFactory = new GhostDetectorSettingsCommandFactory(asb);
		ghostFactory = new GhostFactory(asb);
	}
}
