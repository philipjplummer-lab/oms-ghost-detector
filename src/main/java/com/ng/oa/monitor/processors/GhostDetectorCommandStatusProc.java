package com.ng.oa.monitor.processors;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.GhostDetectorCommandStatusMT;
import uci.types.SystemID_Type;

/**
 * Class is used to process a GhostDetectorCommandStatusMT message
 */
public class GhostDetectorCommandStatusProc extends BaseProc {

	private SystemID_Type playerSysId;

	public GhostDetectorCommandStatusProc(SystemID_Type playerSysId, PlayerStates playerStates,
			MsgProcManager msgProcManager) {
		super(GhostDetectorCommandStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates,
				msgProcManager);
		this.playerSysId = playerSysId;
	}

	/**
	 * Process GhostDetectorCommandStatusMT message
	 * 
	 * @param ghostDetectorCmdStatus
	 * @throws UCIException Bubble up any Null Pointer exceptions w/in the message
	 *                      as a custom UCIException
	 */
	public synchronized void process(GhostDetectorCommandStatusMT ghostDetectorCmdStatus) throws UCIException {

		try {
			playerStates.getMessages().setGhostDetectorCommandStatusMT(ghostDetectorCmdStatus.clone());

			if (playerStates.getChallengeThreeState().getChallengeThreeOverallHealth() == COLOR_ENUM.NORMAL) {
				// Challenge 3 is complete, process for challenge 4
				processCommandStateForChallengeFour(ghostDetectorCmdStatus);
				// re-process the activity message so that it can validate the activity ID
				// reference in this message
				reprocessGhostDetectorActivity();
				playerStates.getChallengeFourState().updateOverallHealth();
			} else {
				processCommandStateForChallengeThree(ghostDetectorCmdStatus);
				playerStates.getChallengeThreeState().updateChallengeThreeOverallHealth();
			}
		} catch (NullPointerException e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in GhostDetectorCommandStatus message ", e);
		}
	}

	private void processCommandStateForChallengeFour(GhostDetectorCommandStatusMT ghostDetectorCmdStatus)
			throws NullPointerException {
		
		COLOR_ENUM colorState = null;
		if (checkAcceptedCommandStatusMatchesCmdUUID(ghostDetectorCmdStatus)) {
			colorState = COLOR_ENUM.NORMAL;
		}
		else {
			colorState = COLOR_ENUM.CRITICAL;
		}
		
		switch (ghostDetectorCmdStatus.getMessageData().getCommandProcessingState()) {
			case RECEIVED:
				playerStates.getChallengeFourState().setReceivedReceivedGhostDetectorCommandStatus(COLOR_ENUM.NORMAL);
				playerStates.getChallengeFourState().setReceivedCommandStatusMatchesOriginalUUID(colorState);
				break;
			case ACCEPTED:
				playerStates.getChallengeFourState().setReceivedAcceptedGhostDetectorCommandStatus(COLOR_ENUM.NORMAL);
				playerStates.getChallengeFourState().setAcceptedCommandStatusMatchesOriginalUUID(colorState);
				break;
			case REJECTED:
			case CANCELED:
				// do nothing
				break;
			default:
				break;
		}
	}

	private boolean checkAcceptedCommandStatusMatchesCmdUUID(GhostDetectorCommandStatusMT ghostDetectorCmdStatus)
			throws NullPointerException {
		if (ghostDetectorCmdStatus.getMessageData().getCommandID().getUUID()
				.equals(playerStates.getCurMsgDTO().getGhostDetectorCommandDTO().getCommandUUID())) {
			return true;
		}
		return false;
	}

	private void reprocessGhostDetectorActivity() throws UCIException {
		if (playerStates.getChallengeFourState().getReceivedActiveGhostDetectorActivityStatus() == COLOR_ENUM.NORMAL) {
			msgProcManager.processGhostDetectorActivity(playerStates.getMessages().getGhostDetectorActivityMT());
		}
	}

	private void processCommandStateForChallengeThree(GhostDetectorCommandStatusMT ghostDetectorCmdStatus)
			throws NullPointerException {
		// Challenge 3 is not complete, process for challenge 3
		COLOR_ENUM colorState = null;
		if (checkAcceptedCommandStatusMatchesCmdUUID(ghostDetectorCmdStatus)) {
			colorState = COLOR_ENUM.NORMAL;
		} else {
			colorState = COLOR_ENUM.CRITICAL;
		}

		switch (ghostDetectorCmdStatus.getMessageData().getCommandProcessingState()) {
			case RECEIVED:
				playerStates.getChallengeThreeState().setReceivedCommandStatusReceived(COLOR_ENUM.NORMAL);
				playerStates.getChallengeThreeState().setReceivedCommandStatusMatchesOriginalUUID(colorState);
				break;
			case ACCEPTED:
				playerStates.getChallengeThreeState().setAcceptCommandStatusReceived(COLOR_ENUM.NORMAL);
				playerStates.getChallengeThreeState().setAcceptCommandStatusMatchesOriginalUUID(colorState);
				break;
			case REJECTED:
				playerStates.getChallengeThreeState().setRejectCommandStatusReceived(COLOR_ENUM.NORMAL);
				playerStates.getChallengeThreeState().setRejectCommandStatusMatchesOriginalUUID(colorState);
				break;
			case CANCELED:
				playerStates.getChallengeThreeState().setCancelCommandStatusReceived(COLOR_ENUM.NORMAL);
				playerStates.getChallengeThreeState().setCancelCommandStatusMatchesOriginalUUID(colorState);
				break;
			default:
		}
	}
}
