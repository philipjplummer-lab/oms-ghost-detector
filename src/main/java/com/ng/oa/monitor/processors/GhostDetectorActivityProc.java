package com.ng.oa.monitor.processors;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.GhostImageManager;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.GhostDetectorActivityMT;
import uci.types.GhostEtherealPlaneType;
import uci.types.SystemID_Type;

/**
 * Class is used to process a GhostDetectorActivityMT message
 */
public class GhostDetectorActivityProc extends BaseProc {

	private SystemID_Type playerSysId;

	public GhostDetectorActivityProc(SystemID_Type playerSysId, PlayerStates playerStates,
			MsgProcManager msgProcManager) {
		super(GhostDetectorActivityProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates,
				msgProcManager);
		this.playerSysId = playerSysId;
	}

	/**
	 * Processes a GhostDetectorActivityMT message
	 * 
	 * @param ghostDetectorActivity
	 * @throws UCIException Bubble up any Null Pointer exceptions w/in the message as a custom UCIException
	 */
	public synchronized void process(GhostDetectorActivityMT ghostDetectorActivity) throws UCIException {

		try {
			playerStates.getMessages().setGhostDetectorActivityMT(ghostDetectorActivity.clone());

			switch (ghostDetectorActivity.getMessageData().getActivity().get(0).getActivityState()) {
				case ENABLED:
				case ACTIVE_FULLY_CONSTRAINED:
					playerStates.getChallengeFourState().setReceivedActiveGhostDetectorActivityStatus(COLOR_ENUM.NORMAL);
				case ACTIVE_PARTIALLY_CONSTRAINED:
					playerStates.getChallengeFourState().setReceivedActiveGhostDetectorActivityStatus(COLOR_ENUM.NORMAL);
				case ACTIVE_UNCONSTRAINED:
					playerStates.getChallengeFourState().setReceivedActiveGhostDetectorActivityStatus(COLOR_ENUM.NORMAL);
					break;
				case COMPLETED:
					playerStates.getChallengeFourState().setReceivedCompletedGhostDetectorActivityStatus(COLOR_ENUM.NORMAL);
					break;
				case DELETED:
				case DISABLED:
				case FAILED:
				default:
			}

			tryVerifyingCapabilityUUID(ghostDetectorActivity);
			tryVerifyingSubsystemUUID(ghostDetectorActivity);
			tryVerifyingUUIDToCommandStatusReference(ghostDetectorActivity);

			playerStates.getChallengeFourState().updateOverallHealth();
			// Quick way to validate that all the UUIDs match, so now check that location
			// matches
			if (playerStates.getChallengeFourState().getOverallHealth() == COLOR_ENUM.NORMAL
					&& ghostDetectorActivity.getMessageData().getActivity().get(0).getGhostLocation() != null) {
				lookForEmbededCordinatesAndValidated(ghostDetectorActivity);
			}
		} catch (NullPointerException e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in GhostDetectorActivity message ", e);
		}
	}

	private void lookForEmbededCordinatesAndValidated(GhostDetectorActivityMT ghostDetectorActivity) throws NullPointerException {
		GhostEtherealPlaneType coords = ghostDetectorActivity.getMessageData().getActivity().get(0).getGhostLocation();
		if (coords != null) {
			GhostImageManager.getInstance().validateGhostLocation(playerSysId, coords);
		}
	}

	private void tryVerifyingUUIDToCommandStatusReference(GhostDetectorActivityMT ghostDetectorActivity)
			throws NullPointerException {
		
		COLOR_ENUM colorState = COLOR_ENUM.CRITICAL;
		if (playerStates.getChallengeFourState().getReceivedAcceptedGhostDetectorCommandStatus()
				.equals(COLOR_ENUM.NORMAL)) {

			if (ghostDetectorActivity.getMessageData().getActivity().get(0).getActivityID().getUUID().equals(
					playerStates.getCurMsgDTO().getGhostDetectorCommandStatusDTO().getReferencedActivityUUID())) {
				colorState = COLOR_ENUM.NORMAL;
			}

			switch (ghostDetectorActivity.getMessageData().getActivity().get(0).getActivityState()) {
				case ENABLED:
				case ACTIVE_FULLY_CONSTRAINED:
					playerStates.getChallengeFourState()
							.setActiveActivityStatusReferencedInCommandStatus(colorState);
				case ACTIVE_PARTIALLY_CONSTRAINED:
					playerStates.getChallengeFourState()
							.setActiveActivityStatusReferencedInCommandStatus(colorState);
				case ACTIVE_UNCONSTRAINED:
					playerStates.getChallengeFourState()
							.setActiveActivityStatusReferencedInCommandStatus(colorState);
					break;
				case COMPLETED:
					playerStates.getChallengeFourState()
							.setCompletedActivityStatusReferencedInCommandStatus(colorState);
					break;
				case DELETED:
				case DISABLED:
				case FAILED:
				default:
			}
		}
	}

	private void tryVerifyingCapabilityUUID(GhostDetectorActivityMT ghostDetectorActivity) throws NullPointerException {

		COLOR_ENUM colorState = COLOR_ENUM.CRITICAL;
		if (ghostDetectorActivity.getMessageData().getActivity().get(0).getCapabilityID().get(0).getUUID()
				.equals(playerStates.getCurMsgDTO().getGhostDetectorCapabilityDTO().getGhostDetectorCapabilityType()
						.getCapabilityID().getUUID())) {
			colorState = COLOR_ENUM.NORMAL;
		}
		switch (ghostDetectorActivity.getMessageData().getActivity().get(0).getActivityState()) {
			case ENABLED:
			case ACTIVE_FULLY_CONSTRAINED:
				playerStates.getChallengeFourState()
						.setActiveActivityStatusComesFromCorrectCapability(colorState);
			case ACTIVE_PARTIALLY_CONSTRAINED:
				playerStates.getChallengeFourState()
						.setActiveActivityStatusComesFromCorrectCapability(colorState);
			case ACTIVE_UNCONSTRAINED:
				playerStates.getChallengeFourState()
						.setActiveActivityStatusComesFromCorrectCapability(colorState);
				break;
			case COMPLETED:
				playerStates.getChallengeFourState()
						.setCompletedActivityStatusComesFromCorrectCapability(colorState);
				break;
			case DELETED:
			case DISABLED:
			case FAILED:
			default:
		}
	}

	private void tryVerifyingSubsystemUUID(GhostDetectorActivityMT ghostDetectorActivity) throws NullPointerException {
		
		COLOR_ENUM colorState = COLOR_ENUM.CRITICAL;
		if (ghostDetectorActivity.getMessageData().getSubsystemID().getUUID()
				.equals(playerStates.getCurMsgDTO().getSubsystemStatusDTO().getSubsystemID().getUUID())) {
			colorState = COLOR_ENUM.NORMAL;
		}
		switch (ghostDetectorActivity.getMessageData().getActivity().get(0).getActivityState()) {
			case ENABLED:
			case ACTIVE_FULLY_CONSTRAINED:
				playerStates.getChallengeFourState()
						.setActiveActivityStatusComesFromCorrectSubsystem(colorState);
			case ACTIVE_PARTIALLY_CONSTRAINED:
				playerStates.getChallengeFourState()
						.setActiveActivityStatusComesFromCorrectSubsystem(colorState);
			case ACTIVE_UNCONSTRAINED:
				playerStates.getChallengeFourState()
						.setActiveActivityStatusComesFromCorrectSubsystem(colorState);
				break;
			case COMPLETED:
				playerStates.getChallengeFourState()
						.setCompletedActivityStatusComesFromCorrectSubsystem(colorState);
				break;
			case DELETED:
			case DISABLED:
			case FAILED:
			default:
		}
	}
}
