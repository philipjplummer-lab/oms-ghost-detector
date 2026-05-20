package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.ActivityStateEnum;
import uci.types.GhostDetectorActivityMT;

public class GhostDetectorActivityDTO extends DTOBase<GhostDetectorActivityMT> {

	private UUID subsystemUUID;
	private UUID capabilityUUID;
	private UUID activityUUID;
	private ActivityStateEnum activityState;

	@Override
	public void updateDto(GhostDetectorActivityMT msg) throws NullPointerException {
		updateLastReceivedTime();
		subsystemUUID = msg.getMessageData().getSubsystemID().getUUID();
		capabilityUUID = msg.getMessageData().getActivity().get(0).getCapabilityID().get(0).getUUID();
		activityUUID = msg.getMessageData().getActivity().get(0).getActivityID().getUUID();
		activityState = msg.getMessageData().getActivity().get(0).getActivityState();
	}
	
	public UUID getSubsystemUUID() {
		return subsystemUUID;
	}

	public UUID getCapabilityUUID() {
		return capabilityUUID;
	}

	public UUID getActivityUUID() {
		return activityUUID;
	}

	public ActivityStateEnum getActivityState() {
		return activityState;
	}
}
