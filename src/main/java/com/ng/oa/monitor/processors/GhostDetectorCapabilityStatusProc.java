package com.ng.oa.monitor.processors;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.CapabilityStatusType;
import uci.types.GhostDetectorCapabilityStatusMT;
import uci.types.SystemID_Type;

/**
 * Class is used to process a GhostDetectorCapabilityStatusMT message
 */
public class GhostDetectorCapabilityStatusProc extends BaseProc {

	/**
	 * Ghost CapabilityStatus should be recieved by processor every 1000ms
	 */
	private static final long MIN_GHOST_CAPE_STATUS_THRESHOLD_RATE_MS = 990;
	private static final long MAX_GHOST_CAPE_STATUS_THRESHOLD_RATE_MS = 1100;
	private long timeBetweenLastGhostStatusMsgMilliSeconds = -1;
	private SystemID_Type playerSysId;
	private Temporal lastReceivedGhostStatusTime;

	public GhostDetectorCapabilityStatusProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(GhostDetectorCapabilityStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.playerSysId = playerSysId;
		this.lastReceivedGhostStatusTime = Instant.MIN;
	}

	/**
	 * Process GhostDetectorCapabilityStatusMT message
	 * @param ghostDetectorCapabilityStatus
	 * @throws UCIException Bubble up any Null Pointer exceptions w/in the message as a custom UCIException
	 */
	public synchronized void process(GhostDetectorCapabilityStatusMT ghostDetectorCapabilityStatus) throws UCIException {

		try {
			playerStates.getMessages().setGhostDetectorCapabilityStatusMT(ghostDetectorCapabilityStatus.clone());
			
			updateGhostStatusInterval(ghostDetectorCapabilityStatus);
			updateGhostSatusIntervalStopLight();
			Optional<CapabilityStatusType> capeFound = checkIfCapeUuidAndStatusUuidMatch(ghostDetectorCapabilityStatus);
			updateAvailabiliyStopLight(capeFound);
			updateChallengeTwoOverallHealth();
		}
		catch(NullPointerException e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in GhostDetectorCapabilityStatus message ", e);
		}
	}

	private synchronized void updateChallengeTwoOverallHealth() throws NullPointerException {
		
		if (playerStates.getChallengeOneState().getOverallHealth() == COLOR_ENUM.NORMAL
				&& playerStates.getChallengeTwoState().getGhostCapeStatusIntervalStoplight() == COLOR_ENUM.NORMAL
				&& playerStates.getChallengeTwoState().getGhostCapeStatusAvailabilityStoplight() == COLOR_ENUM.NORMAL 
				&& playerStates.getChallengeTwoState().getGhostCapeUuidAndStatusUuidMatch() == COLOR_ENUM.NORMAL) {
			playerStates.getChallengeTwoState().setChallengeTwoOverallHealth(COLOR_ENUM.NORMAL);
		}
		else if (playerStates.getChallengeOneState().getOverallHealth() == COLOR_ENUM.CRITICAL
				|| playerStates.getChallengeTwoState().getGhostCapeStatusIntervalStoplight() == COLOR_ENUM.CRITICAL
				|| playerStates.getChallengeTwoState().getGhostCapeStatusAvailabilityStoplight() == COLOR_ENUM.CRITICAL 
				|| playerStates.getChallengeTwoState().getGhostCapeUuidAndStatusUuidMatch() == COLOR_ENUM.CRITICAL) {
			playerStates.getChallengeTwoState().setChallengeTwoOverallHealth(COLOR_ENUM.CRITICAL);
		}
		else {
			playerStates.getChallengeTwoState().setChallengeTwoOverallHealth(COLOR_ENUM.CAUTION);
		}
	}
	
	private synchronized void updateAvailabiliyStopLight(Optional<CapabilityStatusType> capeFound) throws NullPointerException {
		if (capeFound != null && capeFound.isPresent()) {
			switch (capeFound.get().getAvailability()) {
				case AVAILABLE:
					playerStates.getChallengeTwoState().setGhostCapeStatusAvailabilityStoplight(COLOR_ENUM.NORMAL);
					break;
				case TEMPORARILY_UNAVAILABLE:
					playerStates.getChallengeTwoState().setGhostCapeStatusAvailabilityStoplight(COLOR_ENUM.CAUTION);
					break;
				// fall through to default
				case DISABLED:
				case EXPENDED:
				case UNAVAILABLE:
				case FAULTED:
				default:
					playerStates.getChallengeTwoState().setGhostCapeStatusAvailabilityStoplight(COLOR_ENUM.CRITICAL);
			}
		}
		else {
			playerStates.getChallengeTwoState().setGhostCapeStatusAvailabilityStoplight(COLOR_ENUM.CRITICAL);
		}
	}

	private synchronized Optional<CapabilityStatusType> checkIfCapeUuidAndStatusUuidMatch(
			GhostDetectorCapabilityStatusMT ghostDetectorCapabilityStatus) throws NullPointerException {
		Optional<CapabilityStatusType> capeFound = null;
		if (playerStates.getMessages().getGhostDetectorCapabilityMT() != null) {

			// Has to be at least one cape ID. Operation is O(n)
			Set<UUID> capabilitySet = playerStates.getMessages().getGhostDetectorCapabilityMT().getMessageData()
					.getCapability().stream().map(cape -> cape.getCapabilityID().getUUID()).collect(Collectors.toSet());

			// Operation is O(m), however look up is O(1) (because of how the contains
			// works), so O(n + m) run time
			capeFound = ghostDetectorCapabilityStatus.getMessageData().getCapabilityStatus().stream()
					.filter(cape -> capabilitySet.contains(cape.getCapabilityID().getUUID())).findFirst();
			if (capeFound.isPresent()) {
				// TODO REMOVE challenge two state and use DTO
				playerStates.getChallengeTwoState().setGhostCapeUuidAndStatusUuidMatch(COLOR_ENUM.NORMAL);
				playerStates.getCurMsgDTO().getGhostDetectorCapabilityStatusDTO().setCommandUuidMatches(COLOR_ENUM.NORMAL);
			} else {
				// TODO REMOVE challenge two state and use DTO
				playerStates.getChallengeTwoState().setGhostCapeUuidAndStatusUuidMatch(COLOR_ENUM.CRITICAL);
				playerStates.getCurMsgDTO().getGhostDetectorCapabilityStatusDTO().setCommandUuidMatches(COLOR_ENUM.CRITICAL);
			}
		}
		return capeFound;
	}

	private synchronized void updateGhostSatusIntervalStopLight() {

		if (timeBetweenLastGhostStatusMsgMilliSeconds >= MIN_GHOST_CAPE_STATUS_THRESHOLD_RATE_MS
				&& timeBetweenLastGhostStatusMsgMilliSeconds <= MAX_GHOST_CAPE_STATUS_THRESHOLD_RATE_MS) {
			playerStates.getChallengeTwoState().setGhostCapeStatusIntervalStoplight(COLOR_ENUM.NORMAL);
		} else {
			playerStates.getChallengeTwoState().setGhostCapeStatusIntervalStoplight(COLOR_ENUM.CRITICAL);
		}
	}

	private synchronized void updateGhostStatusInterval(GhostDetectorCapabilityStatusMT ghostDetectorUpdate) throws NullPointerException {

		Temporal curTime = Instant.now();
		if (lastReceivedGhostStatusTime != Instant.MIN) {
			timeBetweenLastGhostStatusMsgMilliSeconds = Duration.between(lastReceivedGhostStatusTime, curTime)
					.toMillis();
			playerStates.getChallengeTwoState()
					.setTimeBetweenLastGhostStatusMsgMilliSeconds(timeBetweenLastGhostStatusMsgMilliSeconds);
		} else {
			logger.debug("This was the first GhostDetectorCapabilityStatus recieved");
		}
		lastReceivedGhostStatusTime = curTime;
	}
}
