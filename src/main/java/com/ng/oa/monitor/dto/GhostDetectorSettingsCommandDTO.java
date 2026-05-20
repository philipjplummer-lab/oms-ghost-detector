package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.GhostDetectorSettingsCommandMT;

public class GhostDetectorSettingsCommandDTO extends DTOBase<GhostDetectorSettingsCommandMT> {

	private UUID commandUUID;
	private String fileName;

	@Override
	public void updateDto(GhostDetectorSettingsCommandMT msg) throws NullPointerException {
		updateLastSentTime();
		commandUUID = msg.getMessageData().getCommandID().getUUID();
		fileName = msg.getMessageData().getFileName();
	}

	public UUID getCommandUUID() {
		return commandUUID;
	}

	public String getFileName() {
		return fileName;
	}
}
