package com.ng.oa.monitor.dto;

import uci.types.ServiceID_Type;
import uci.types.SystemID_Type;
import uci.types.SystemStateEnum;
import uci.types.SystemStatusMT;

public class SystemStatusDTO extends DTOBase<SystemStatusMT> {

	private SystemID_Type systemID;
	private ServiceID_Type serviceID;
	private SystemStateEnum systemStateEnum;
	private SystemID_Type mdtSystemID;

	@Override
	public void updateDto(SystemStatusMT msg) {
		
		setServiceID(msg.getMessageHeader().getServiceID());
		setSystemID(msg.getMessageHeader().getSystemID());
		setSystemStateEnum(msg.getMessageData().getSystemState());
		setMdtSystemID(msg.getMessageData().getSystemID());
		updateLastReceivedTime();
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
	
	public SystemStateEnum getSystemStateEnum() {
		return systemStateEnum;
	}

	public void setSystemStateEnum(SystemStateEnum systemStateEnum) {
		this.systemStateEnum = systemStateEnum;
	}

	public SystemID_Type getMdtSystemID() {
		return mdtSystemID;
	}

	public void setMdtSystemID(SystemID_Type mdtSystemID) {
		this.mdtSystemID = mdtSystemID;
	}
}
