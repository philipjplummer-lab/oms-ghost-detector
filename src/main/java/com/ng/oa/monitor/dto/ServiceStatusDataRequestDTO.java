package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.ServiceStatusDataRequestMT;

public class ServiceStatusDataRequestDTO extends DTOBase<ServiceStatusDataRequestMT> {
	
	private UUID requestUUID;

	@Override
	public void updateDto(ServiceStatusDataRequestMT msg) {
		updateLastSentTime();
		requestUUID = msg.getMessageData().getRequestID().getUUID();
	}

	public UUID getRequestUUID() {
		return requestUUID;
	}

	public void setRequestUUID(UUID requestUUID) {
		this.requestUUID = requestUUID;
	}
}
