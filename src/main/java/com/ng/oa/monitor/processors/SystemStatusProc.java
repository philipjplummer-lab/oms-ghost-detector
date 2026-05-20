package com.ng.oa.monitor.processors;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;

import com.ng.oa.monitor.state.ChallengeOneStates;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.SystemID_Type;
import uci.types.SystemStatusMT;

public class SystemStatusProc extends BaseProc {

	private SystemID_Type playerSysId;
	private SystemStatusMT systemStatus;
	private Temporal lastReceivedSystemStatusTime;
	private ChallengeOneStates challengeOneStates;

	public SystemStatusProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(SystemStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.challengeOneStates = playerStates.getChallengeOneState();
		this.playerSysId = playerSysId;
	}

	public synchronized void process(SystemStatusMT systemStatusUpdate) throws UCIException {
		try {
			playerStates.getMessages().setSystemStatusMT(systemStatusUpdate.clone());
			updateSystemState(systemStatusUpdate);
			updateSystemIdFromMdt(systemStatusUpdate);
			updateSystemStatusInterval(systemStatusUpdate);
		}
		catch (Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in SystemStatus message ", e);
		}
	}

	private synchronized void updateSystemState(SystemStatusMT systemStatusUpdate) throws NullPointerException {

		challengeOneStates.setSystemState(systemStatusUpdate.getMessageData().getSystemState());
	}

	private synchronized void updateSystemIdFromMdt(SystemStatusMT systemStatusUpdate) throws NullPointerException {

		challengeOneStates.setSystemId(systemStatusUpdate.getMessageData().getSystemID());
	}

	private synchronized void updateSystemStatusInterval(SystemStatusMT systemStatusUpdate) throws Exception {

		Temporal curTime = Instant.now();
		long timeBetweenLastSubsystemStatusMsgMilliSeconds = -1;
		if (systemStatus != null) {
			timeBetweenLastSubsystemStatusMsgMilliSeconds = Duration.between(lastReceivedSystemStatusTime, curTime)
					.toMillis();
			challengeOneStates
					.setTimeBetweenLastSystemStatusMsgMilliSeconds(timeBetweenLastSubsystemStatusMsgMilliSeconds);
		} else {
			logger.debug("This was the first system status recieved");
		}
		systemStatus = systemStatusUpdate;
		lastReceivedSystemStatusTime = curTime;
	}
}
