package com.ng.oa.monitor.processors;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;

import com.ng.oa.monitor.state.ChallengeOneStates;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.ServiceStateEnum;
import uci.types.ServiceStatusMT;
import uci.types.SystemID_Type;

public class ServiceStatusProc extends BaseProc {

	private SystemID_Type playerSysId;
	private ServiceStatusMT serviceStatus;
	private Temporal lastReceivedServiceStatusTime;
	private ChallengeOneStates challengeOneStates;

	public ServiceStatusProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(ServiceStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.challengeOneStates = playerStates.getChallengeOneState();
		this.playerSysId = playerSysId;
	}

	public synchronized void process(ServiceStatusMT serviceStatusUpdate) throws UCIException {
		try {
			playerStates.getMessages().setServiceStatusMT(serviceStatusUpdate.clone());
			updateServiceStatusInterval(serviceStatusUpdate);
			updateServiceStatusState(serviceStatusUpdate);
			updateServiceIdFromMdt(serviceStatusUpdate);
		} catch (Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in ServiceStatus message ", e);
		}
	}

	public synchronized ServiceStatusMT getLastServiceStatusReceived() throws Exception {
		return serviceStatus.clone();
	}

	private synchronized void updateServiceIdFromMdt(ServiceStatusMT serviceStatusUpdate) throws Exception {
		challengeOneStates.setServiceId(serviceStatusUpdate.getMessageData().getServiceID());
	}

	private synchronized void updateServiceStatusState(ServiceStatusMT serviceStatusUpdate) throws Exception {

		ServiceStateEnum serviceStateUpdate = serviceStatusUpdate.getMessageData().getServiceState();
		if (serviceStateUpdate == challengeOneStates.getServiceState()) {
			return;
		}
		logger.trace("Updating ServiceState to: " + serviceStatusUpdate.getMessageData().getServiceState());
		challengeOneStates.setServiceState(serviceStatusUpdate.getMessageData().getServiceState());
	}

	private synchronized void updateServiceStatusInterval(ServiceStatusMT serviceStatusUpdate) throws Exception {

		Temporal curTime = Instant.now();
		long timeBetweenLastServiceStatusMsgMilliSeconds = -1;
		if (serviceStatus != null) {
			timeBetweenLastServiceStatusMsgMilliSeconds = Duration.between(lastReceivedServiceStatusTime, curTime)
					.toMillis();
			challengeOneStates
					.setTimeBetweenLastServiceStatusMsgMilliSeconds(timeBetweenLastServiceStatusMsgMilliSeconds);
		} else {
			logger.debug("This was the first service status recieved");
		}
		serviceStatus = serviceStatusUpdate;
		lastReceivedServiceStatusTime = curTime;
	}
}
