package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.GhostDetectorCommandMT;

public class GhostDetectorCommandDTO extends DTOBase<GhostDetectorCommandMT> {

	private UUID commandUUID;
	private UUID capabilityUUID;
	private UUID monitorUUID;

	@Override
	public void updateDto(GhostDetectorCommandMT msg) throws NullPointerException {
		updateLastSentTime();
		commandUUID = msg.getMessageData().getCommand().get(0).asCapability().getCommandID().getUUID();
		capabilityUUID = msg.getMessageData().getCommand().get(0).asCapability().getCapabilityID().getUUID();
		monitorUUID = msg.getMessageHeader().getSystemID().getUUID();
	}

	public UUID getCommandUUID() {
		return commandUUID;
	}

	public UUID getCapabilityUUID() {
		return capabilityUUID;
	}

	public UUID getMonitorUUID() {
		return monitorUUID;
	}
}
