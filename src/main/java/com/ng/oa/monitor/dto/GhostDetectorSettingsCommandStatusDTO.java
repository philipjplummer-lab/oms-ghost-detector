package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.CommandProcessingStateEnum;
import uci.types.GhostDetectorSettingsCommandStatusMT;

public class GhostDetectorSettingsCommandStatusDTO extends DTOBase<GhostDetectorSettingsCommandStatusMT> {

	private UUID commandUUID;
	private CommandProcessingStateEnum commandProcessingState;

	@Override
	public void updateDto(GhostDetectorSettingsCommandStatusMT msg) throws NullPointerException {
		updateLastReceivedTime();
		commandUUID = msg.getMessageData().getCommandID().getUUID();
		commandProcessingState = msg.getMessageData().getCommandProcessingState();
	}

	public UUID getCommandUUID() {
		return commandUUID;
	}

	public CommandProcessingStateEnum getCommandProcessingState() {
		return commandProcessingState;
	}
}
