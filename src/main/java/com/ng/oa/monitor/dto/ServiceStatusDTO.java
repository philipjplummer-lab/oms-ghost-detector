package com.ng.oa.monitor.dto;

import uci.types.ServiceID_Type;
import uci.types.ServiceStateEnum;
import uci.types.ServiceStatusMT;
import uci.types.SystemID_Type;

public class ServiceStatusDTO extends DTOBase<ServiceStatusMT> {

	ServiceStateEnum serviceStateEnum;
	private SystemID_Type systemID;
	private ServiceID_Type serviceID;

	@Override
	public void updateDto(ServiceStatusMT msg) {

		setSystemID(msg.getMessageHeader().getSystemID());
		setServiceID(msg.getMessageHeader().getServiceID());
		setServiceStateEnum(msg.getMessageData().getServiceState());
		updateLastReceivedTime();
	}

	public ServiceStateEnum getServiceStateEnum() {
		return serviceStateEnum;
	}

	public void setServiceStateEnum(ServiceStateEnum serviceStateEnum) {
		this.serviceStateEnum = serviceStateEnum;
	}

	public SystemID_Type getSystemID() {
		return systemID;
	}

	public void setSystemID(SystemID_Type systemID) {
		this.systemID = systemID;
	}

	public ServiceID_Type getServiceID() {
		return serviceID;
	}

	public void setServiceID(ServiceID_Type serviceID) {
		this.serviceID = serviceID;
	}
}
