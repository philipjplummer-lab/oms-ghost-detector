package com.ng.oa.monitor.processors;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.ChallengeOneStates;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.SubsystemStatusDataRequestMT;
import uci.types.SubsystemStatusDataRequestStatusMT;
import uci.types.SystemID_Type;

public class SubsystemStatusDataRequestProc extends BaseProc {

	private SystemID_Type playerSysId;
	private ChallengeOneStates challengeOneStates;

	public SubsystemStatusDataRequestProc(SystemID_Type playerSysId, PlayerStates playerStates,
			MsgProcManager msgProcManager) {
		super(SubsystemStatusDataRequestProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates,
				msgProcManager);
		this.challengeOneStates = playerStates.getChallengeOneState();
		this.playerSysId = playerSysId;

	}

	public synchronized void process(SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatus)
			throws UCIException {
		try {
			playerStates.getMessages().setSubsystemStatusDataRequestStatusMT(subsystemStatusDataRequestStatus.clone());
			updateChallengeOneRequestStatusTimeReceived(subsystemStatusDataRequestStatus);
			updateChallengeOneRequestStatusReceived(subsystemStatusDataRequestStatus);
			updateChallengeOneDataRequestSubsystemState(subsystemStatusDataRequestStatus);
			requestStatusUuidMatchesRequestUuid(subsystemStatusDataRequestStatus);
		} catch (Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in SubystemStatusDataRequestStatus message ", e);
		}
	}

	private synchronized void updateChallengeOneDataRequestSubsystemState(
			SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatus) throws Exception {

		challengeOneStates.setSubsystemStateFromDataRequest(
				subsystemStatusDataRequestStatus.getMessageData().getSubsystemStatusData().getSubsystemState());
	}

	private synchronized void updateChallengeOneRequestStatusReceived(
			SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatus) throws Exception {
		SubsystemStatusDataRequestMT subsystemStatusDataRequest = playerStates.getMessages()
				.getSubsystemStatusDataRequestMT();
		if (subsystemStatusDataRequest == null) {
			logger.error("No SubsystemStatusDataRequest Exists");
			return;
		}
		UUID origninalRequestId = subsystemStatusDataRequest.getMessageData().getRequestID().getUUID();
		if (subsystemStatusDataRequestStatus.getMessageData().getRequestID().getUUID().equals(origninalRequestId)) {
			challengeOneStates.setSubsystemStatusDataRequestStatusReceived(COLOR_ENUM.NORMAL);
		} else {
			challengeOneStates.setSubsystemStatusDataRequestStatusReceived(COLOR_ENUM.CAUTION);
			logger.error("The Request ID in the SubystemStatusDataRequestStatusMT does not match the\n"
					+ "requestID in the SubsystemStatusDataRequestMT");
		}
	}

	private synchronized void updateChallengeOneRequestStatusTimeReceived(
			SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatus) throws Exception {
		LocalTime now = LocalTime.now();
		String formattedTime = "Received - " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
		challengeOneStates.setSubsystemStatusDataRequestStatusTimeReceived(formattedTime);
	}

	private synchronized void requestStatusUuidMatchesRequestUuid(
			SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatus) throws NullPointerException {
			
		if (subsystemStatusDataRequestStatus.getMessageData().getRequestID().getUUID()
			.equals(playerStates.getCurMsgDTO().getSubsystemStatusDataRequestDTO().getRequestUUID())) {
			playerStates.getChallengeOneState().setSubsystemStatusDataRequestStatusMatchesOriginalUUID(COLOR_ENUM.NORMAL);
		} else {
			playerStates.getChallengeOneState().setSubsystemStatusDataRequestStatusMatchesOriginalUUID(COLOR_ENUM.CRITICAL);
		}
	}
}
