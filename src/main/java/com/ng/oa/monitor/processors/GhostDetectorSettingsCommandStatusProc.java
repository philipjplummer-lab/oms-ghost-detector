package com.ng.oa.monitor.processors;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.GhostDetectorSettingsCommandStatusMT;
import uci.types.SystemID_Type;

public class GhostDetectorSettingsCommandStatusProc extends BaseProc {

	private SystemID_Type playerSysId;

	public GhostDetectorSettingsCommandStatusProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(GhostDetectorSettingsCommandStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.playerSysId = playerSysId;
	}
	
	public synchronized void process(GhostDetectorSettingsCommandStatusMT ghostDetectorSettingsCommandStatusMT) throws UCIException {

		try {
			playerStates.getMessages().setGhostDetectorSettingsCommandStatusMT(ghostDetectorSettingsCommandStatusMT.clone());
			
			COLOR_ENUM colorState = statusUuidMatchesCmdUuid(ghostDetectorSettingsCommandStatusMT);

			switch(ghostDetectorSettingsCommandStatusMT.getMessageData().getCommandProcessingState()) {
				case RECEIVED:
					// Set Challenge Three States
					playerStates.getChallengeThreeState().setReceivedSettingsCommandStatusReceived(COLOR_ENUM.NORMAL);
					playerStates.getChallengeThreeState().setReceivedSettingsCommandStatusMatchesOriginalUUID(colorState);
					// Set Challenge Four States
					playerStates.getChallengeFourState().setReceivedReceivedGhostDetectorSettingsCommandStatus(COLOR_ENUM.NORMAL);
					playerStates.getChallengeFourState().setReceivedSettingsCommandStatusMatchesOriginalUUID(colorState);
					break;
				case ACCEPTED:
					// Set Challenge Three States
					playerStates.getChallengeThreeState().setAcceptedSettingsCommandStatusReceived(COLOR_ENUM.NORMAL);
					playerStates.getChallengeThreeState().setAcceptedSettingsCommandStatusMatchesOriginalUUID(colorState);
					// Set Challenge Four States
					playerStates.getChallengeFourState().setReceivedAcceptedGhostDetectorSettingsCommandStatus(COLOR_ENUM.NORMAL);
					playerStates.getChallengeFourState().setAcceptedSettingsCommandStatusMatchesOriginalUUID(colorState);
					break;
				case REJECTED:
					// Fall through to default
				case CANCELED:
					// Fall through to default
				default:
					playerStates.getChallengeThreeState().setReceivedSettingsCommandStatusReceived(COLOR_ENUM.CAUTION);
					break;
			}
			playerStates.getChallengeFourState().setReceivedGhostDetectorSettingsCommandStatus(COLOR_ENUM.NORMAL);
			playerStates.getChallengeThreeState().updateChallengeThreeOverallHealth();
			playerStates.getChallengeFourState().updateOverallHealth();
		}
		catch(Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in GhostDetectorSettingsCommandStatus message ", e);
		}
	}
	
	private COLOR_ENUM statusUuidMatchesCmdUuid(GhostDetectorSettingsCommandStatusMT ghostDetectorSettingsCommandStatusMT) throws NullPointerException {
		if (ghostDetectorSettingsCommandStatusMT.getMessageData().getCommandID().getUUID().equals(
						playerStates.getCurMsgDTO().getGhostDetectorSettingsCommandDTO().getCommandUUID())) {
			return COLOR_ENUM.NORMAL;
		} else {
			return COLOR_ENUM.CRITICAL;
		}
	}
}