package com.ng.oa.monitor.processors;

import java.time.Instant;
import java.time.temporal.Temporal;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.GhostDetectorActivityMT;
import uci.types.GhostDetectorCapabilityMT;
import uci.types.GhostDetectorCapabilityStatusMT;
import uci.types.GhostDetectorCommandStatusMT;
import uci.types.GhostDetectorSettingsCommandStatusMT;
import uci.types.ProductLocationMT;
import uci.types.ProductMetadataMT;
import uci.types.ServiceStatusDataRequestStatusMT;
import uci.types.ServiceStatusMT;
import uci.types.SubsystemStatusDataRequestStatusMT;
import uci.types.SubsystemStatusMT;
import uci.types.SystemID_Type;
import uci.types.SystemStatusMT;

/**
 * This class is created once a message from a new player/SystemUUID is received.
 * Thefore each player has its own instance of this class.
 * It creates all the processors needed to handle each one of the specific messages
 * that can be received from the player,
 */
public class MsgProcManager {

	private SystemID_Type playerSysId;
	private PlayerStates playerState;
	private Logger logger;
	private ServiceStatusProc serviceStatusProc;
	private SubsystemStatusProc subsystemStatusProc;
	private SystemStatusProc systemStatusProc;
	private ServiceStatusDataRequestStatusProc serviceStatusDataRequestStatusProc;
	private SubsystemStatusDataRequestProc subsystemStatusDataRequestProc;
	private GhostDetectorCapabilityProc ghostDetectorCapabilityProc;
	private GhostDetectorCapabilityStatusProc ghostDetectorCapabilityStatusProc;
	private GhostDetectorCommandStatusProc ghostDetectorCommandStatusProc;
	private GhostDetectorActivityProc ghostDetectorActivityProc;
	private ProductLocationProc productLocationProc;
	private ProductMetadataProc productMetadataProc;
	private GhostDetectorSettingsCommandStatusProc ghostDetectorSettingsCommandStatusProc;
	private Temporal lastMessageReceived;

	public MsgProcManager(SystemID_Type playerSysId, PlayerStates playerState) {
		logger = LogManager.getLogger(this.getClass());
		this.playerSysId = playerSysId;
		this.playerState = playerState;
		createMessageProcessors();
	}

	/**
	 * Returns the time of the last message was received
	 * @return
	 */
	public synchronized Temporal getLastMessageRecieved() {
		return lastMessageReceived;
	}

	/**
	 * Intermediary method to pass ServiceStatus message to its respective processor
	 * @param serviceStatus
	 * @throws UCIException
	 */
	public synchronized void processServiceStatus(ServiceStatusMT serviceStatus) throws UCIException {
		serviceStatusProc.process(serviceStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass SubsystemStatus message to its respective processor
	 * @param subsystemStatus
	 * @throws UCIException
	 */
	public synchronized void procesSubsystemStatus(SubsystemStatusMT subsystemStatus) throws UCIException {
		subsystemStatusProc.process(subsystemStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass SystemStatus message to its respective processor
	 * @param systemStatus
	 * @throws UCIException
	 */
	public synchronized void procesSystemStatus(SystemStatusMT systemStatus) throws UCIException {
		systemStatusProc.process(systemStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass ServiceStatusDataRequestStatus message to its respective processor
	 * @param serviceStatusDataRequestStatus
	 * @throws UCIException
	 */
	public synchronized void processServiceStatusDataRequestStatus(
			ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus) throws UCIException {
		serviceStatusDataRequestStatusProc.process(serviceStatusDataRequestStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass SubsystemStatusDataRequestStatus message to its respective processor
	 * @param subsystemStatusDataRequestStatus
	 * @throws UCIException
	 */
	public synchronized void processSubsystemStatusDataRequestStatus(
			SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatus) throws UCIException {
		subsystemStatusDataRequestProc.process(subsystemStatusDataRequestStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass GhostDetectorCapability message to its respective processor
	 * @param ghostDetectorCapability
	 * @throws UCIException
	 */
	public synchronized void processGhostDetectorCapability(GhostDetectorCapabilityMT ghostDetectorCapability)
			throws UCIException {
		ghostDetectorCapabilityProc.process(ghostDetectorCapability);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass GhostDetectorCapabilityStatus message to its respective processor
	 * @param ghostDetectorCapabilityStatus
	 * @throws UCIException
	 */
	public synchronized void processGhostDetectorCapabilityStatus(
			GhostDetectorCapabilityStatusMT ghostDetectorCapabilityStatus) throws UCIException {
		ghostDetectorCapabilityStatusProc.process(ghostDetectorCapabilityStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass GhostDetectorCommandStatus message to its respective processor
	 * @param ghostDetectorCommandStatus
	 * @throws UCIException
	 */
	public synchronized void processGhostDetectorCommandStatus(GhostDetectorCommandStatusMT ghostDetectorCommandStatus)
			throws UCIException {
		ghostDetectorCommandStatusProc.process(ghostDetectorCommandStatus);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass GhostDetectorActivity message to its respective processor
	 * @param ghostDetectorActivity
	 * @throws UCIException
	 */
	public synchronized void processGhostDetectorActivity(GhostDetectorActivityMT ghostDetectorActivity)
			throws UCIException {
		ghostDetectorActivityProc.process(ghostDetectorActivity);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass ProductLocation message to its respective processor
	 * @param productLocation
	 * @throws UCIException
	 */
	public synchronized void processProductLocation(ProductLocationMT productLocationMT) throws UCIException {
		productLocationProc.process(productLocationMT);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass ProductMetadata message to its respective processor
	 * @param productMetadataMT
	 * @throws UCIException
	 */
	public synchronized void processProductMetadata(ProductMetadataMT productMetadataMT) throws UCIException {
		productMetadataProc.process(productMetadataMT);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Intermediary method to pass GhostDetectorSettingsCommandStatus message to its respective processor
	 * @param ghostDetectorSettingsCommandStatusMT
	 * @throws UCIException
	 */
	public synchronized void processGhostDetectorSettingsCommandStatus(
			GhostDetectorSettingsCommandStatusMT ghostDetectorSettingsCommandStatusMT) throws UCIException {
		ghostDetectorSettingsCommandStatusProc.process(ghostDetectorSettingsCommandStatusMT);
		lastMessageReceived = Instant.now();
	}

	/**
	 * Helper method to create all the message processors
	 */
	private void createMessageProcessors() {
		serviceStatusProc = new ServiceStatusProc(playerSysId, playerState, this);
		subsystemStatusProc = new SubsystemStatusProc(playerSysId, playerState, this);
		systemStatusProc = new SystemStatusProc(playerSysId, playerState, this);
		serviceStatusDataRequestStatusProc = new ServiceStatusDataRequestStatusProc(playerSysId, playerState, this);
		subsystemStatusDataRequestProc = new SubsystemStatusDataRequestProc(playerSysId, playerState, this);
		ghostDetectorCapabilityProc = new GhostDetectorCapabilityProc(playerSysId, playerState, this);
		ghostDetectorCapabilityStatusProc = new GhostDetectorCapabilityStatusProc(playerSysId, playerState, this);
		ghostDetectorCommandStatusProc = new GhostDetectorCommandStatusProc(playerSysId, playerState, this);
		ghostDetectorActivityProc = new GhostDetectorActivityProc(playerSysId, playerState, this);
		productLocationProc = new ProductLocationProc(playerSysId, playerState, this);
		productMetadataProc = new ProductMetadataProc(playerSysId, playerState, this);
		ghostDetectorSettingsCommandStatusProc = new GhostDetectorSettingsCommandStatusProc(playerSysId, playerState,
				this);
		logger.trace("Initialized all message processors");
	}
}
