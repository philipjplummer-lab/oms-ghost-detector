package com.ng.oa.monitor.processors;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.ChallengeOneStates;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.ServiceStatusDataRequestMT;
import uci.types.ServiceStatusDataRequestStatusMT;
import uci.types.SystemID_Type;

public class ServiceStatusDataRequestStatusProc extends BaseProc {

	private SystemID_Type playerSysId;
	private ChallengeOneStates challengeOneStates;

	public ServiceStatusDataRequestStatusProc(SystemID_Type playerSysId, PlayerStates playerStates,
			MsgProcManager msgProcManager) {
		super(ServiceStatusDataRequestStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates,
				msgProcManager);
		this.challengeOneStates = playerStates.getChallengeOneState();
		this.playerSysId = playerSysId;
	}

	public synchronized void process(ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus)
			throws UCIException {
		try {
			playerStates.getMessages().setServiceStatusDataRequestStatusMT(serviceStatusDataRequestStatus.clone());
			updateChallengeOneRequestStatusTimeReceived(serviceStatusDataRequestStatus);
			updateChallengeOneRequestStatusReceived(serviceStatusDataRequestStatus);
			updateChallengeOneDataRequestSubsystemState(serviceStatusDataRequestStatus);
			requestStatusUuidMatchesRequestUuid(serviceStatusDataRequestStatus);
		} catch (Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in ServiceStatusDataRequestStatus message ", e);
		}
	}

	private synchronized void updateChallengeOneDataRequestSubsystemState(
			ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus) throws NullPointerException {

		challengeOneStates.setServiceStateFromDataRequest(
				serviceStatusDataRequestStatus.getMessageData().getServiceStatusData().getServiceState());
	}

	private synchronized void updateChallengeOneRequestStatusReceived(
			ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus) throws NullPointerException {
		ServiceStatusDataRequestMT serviceStatusDataRequest = playerStates.getMessages()
				.getServiceStatusDataRequestMT();
		if (serviceStatusDataRequest == null) {
			logger.error("No ServiceStatusDataRequest Exists");
			return;
		}
		UUID origninalRequestId = serviceStatusDataRequest.getMessageData().getRequestID().getUUID();
		if (serviceStatusDataRequestStatus.getMessageData().getRequestID().getUUID().equals(origninalRequestId)) {
			challengeOneStates.setServiceStatusDataRequestStatusReceived(COLOR_ENUM.NORMAL);
		} else {
			challengeOneStates.setServiceStatusDataRequestStatusReceived(COLOR_ENUM.CAUTION);
			logger.error("The Request ID in the ServiceStatusDataRequestStatusMT does not match the\n"
					+ "requestID in the ServiceStatusDataRequestMT");
		}
	}

	private synchronized void updateChallengeOneRequestStatusTimeReceived(
			ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus) throws Exception {
		LocalTime now = LocalTime.now();
		String formattedTime = "Received - " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
		challengeOneStates.setServiceStatusDataRequestStatusTimeReceived(formattedTime);
	}

	private synchronized void requestStatusUuidMatchesRequestUuid(
		ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus) throws NullPointerException {

		if (serviceStatusDataRequestStatus.getMessageData().getRequestID().getUUID()
		.equals(playerStates.getCurMsgDTO().getServiceStatusDataRequestDTO().getRequestUUID())) {
			challengeOneStates.setServiceStatusDataRequestStatusMatchesOriginalUUID(COLOR_ENUM.NORMAL);
		} else {
			challengeOneStates.setServiceStatusDataRequestStatusMatchesOriginalUUID(COLOR_ENUM.CRITICAL);
		}
	}
}
