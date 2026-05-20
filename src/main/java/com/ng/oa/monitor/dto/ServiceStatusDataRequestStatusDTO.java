package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.ServiceID_Type;
import uci.types.ServiceStateEnum;
import uci.types.ServiceStatusDataRequestStatusMT;

public class ServiceStatusDataRequestStatusDTO extends DTOBase<ServiceStatusDataRequestStatusMT> {

	private ServiceStateEnum serviceStateEnum;
	private ServiceID_Type serviceID;
	private UUID requestUUID;

	@Override
	public void updateDto(ServiceStatusDataRequestStatusMT msg) {
		setServiceID(msg.getMessageData().getServiceStatusData().getServiceID());
		setServiceStateEnum(msg.getMessageData().getServiceStatusData().getServiceState());
		requestUUID = msg.getMessageData().getRequestID().getUUID();
		updateLastReceivedTime();
	}

	public ServiceStateEnum getServiceStateEnum() {
		return serviceStateEnum;
	}

	public void setServiceStateEnum(ServiceStateEnum serviceStateEnum) {
		this.serviceStateEnum = serviceStateEnum;
	}

	public ServiceID_Type getServiceID() {
		return serviceID;
	}

	public void setServiceID(ServiceID_Type serviceID) {
		this.serviceID = serviceID;
	}
	
	public UUID getRequestUUID() {
		return requestUUID;
	}

	public void setRequestUUID(UUID commandUUID) {
		this.requestUUID = commandUUID;
	}	
}
