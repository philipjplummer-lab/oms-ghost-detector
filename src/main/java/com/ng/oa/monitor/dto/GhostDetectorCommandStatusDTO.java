package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.GhostDetectorCommandStatusMT;

public class GhostDetectorCommandStatusDTO extends DTOBase<GhostDetectorCommandStatusMT> {

	private UUID commandUUID;
	private UUID referencedActivityUUID;

	@Override
	public void updateDto(GhostDetectorCommandStatusMT msg) throws NullPointerException {
		updateLastReceivedTime();
		if (!msg.getMessageData().getActivity().isEmpty()) {
			referencedActivityUUID = msg.getMessageData().getActivity().get(0).getActivityID().getUUID();
		}
		commandUUID = msg.getMessageData().getCommandID().getUUID();
	}

	public UUID getReferencedActivityUUID() {
		return referencedActivityUUID;
	}

	public UUID getCommandUUID() {
		return commandUUID;
	}
}
