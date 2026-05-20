package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.SubsystemStatusDataRequestMT;

public class SubsystemStatusDataRequestDTO extends DTOBase<SubsystemStatusDataRequestMT> {

	private UUID requestUUID;
	
	@Override
	public void updateDto(SubsystemStatusDataRequestMT msg) {
		updateLastSentTime();
		requestUUID = msg.getMessageData().getRequestID().getUUID();
	}

	public UUID getRequestUUID() {
		return requestUUID;
	}
}
