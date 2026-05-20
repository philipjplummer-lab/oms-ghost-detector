package com.ng.oa.monitor.processors;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;

import com.ng.oa.monitor.state.ChallengeOneStates;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.SubsystemStatusMT;
import uci.types.SystemID_Type;

public class SubsystemStatusProc extends BaseProc {

	private SystemID_Type playerSysId;
	private SubsystemStatusMT subsystemStatus;
	private Temporal lastReceivedSubsystemStatusTime;
	private ChallengeOneStates challengeOneStates;
	
	public SubsystemStatusProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(SubsystemStatusProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.challengeOneStates = playerStates.getChallengeOneState();
		this.playerSysId = playerSysId;
	}

	public synchronized void process(SubsystemStatusMT subsystemStatusUpdate) throws UCIException {

		try {
			playerStates.getMessages().setSubSystemStatusMT(subsystemStatusUpdate.clone());
			updateSubsystemState(subsystemStatusUpdate);
			updateSubsystemIdFromMdt(subsystemStatusUpdate);
			updateSubsystemStatusInterval(subsystemStatusUpdate);
		}
		catch(Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in SubsystemStatus message ", e);
		}
	}
	
	private synchronized void updateSubsystemState(SubsystemStatusMT subsystemStatusUpdate) throws NullPointerException {
		
		challengeOneStates.setSubsystemState(subsystemStatusUpdate.getMessageData().getSubsystemState());
	}

	private synchronized void updateSubsystemIdFromMdt(SubsystemStatusMT subsystemStatusUpdate) throws NullPointerException {
		
		challengeOneStates.setSubsystemId(subsystemStatusUpdate.getMessageData().getSubsystemID());
	}
	
	private synchronized void updateSubsystemStatusInterval(SubsystemStatusMT subsystemStatusUpdate) throws Exception {
		
		Temporal curTime = Instant.now();
		long timeBetweenLastSubsystemStatusMsgMilliSeconds = -1;
		if (subsystemStatus != null) {
			timeBetweenLastSubsystemStatusMsgMilliSeconds = Duration.between(lastReceivedSubsystemStatusTime, curTime)
					.toMillis();
			challengeOneStates.setTimeBetweenLastSubsystemStatusMsgMilliSeconds(timeBetweenLastSubsystemStatusMsgMilliSeconds);
		}
		else {
			logger.debug("This was the first subsystem status recieved");
		}
		subsystemStatus = subsystemStatusUpdate;
		lastReceivedSubsystemStatusTime = curTime;
	}
}
