package com.ng.oa.monitor.dto;

import uci.types.GhostDetectorCapabilityMT;
import uci.types.GhostDetectorCapabilityType;
import uci.types.ServiceID_Type;
import uci.types.SystemID_Type;

public class GhostDetectorCapabilityDTO extends DTOBase<GhostDetectorCapabilityMT> {

	private SystemID_Type systemID;
	private ServiceID_Type serviceID;
	private GhostDetectorCapabilityType ghostDetectorCapabilityType;
	
	@Override
	public void updateDto(GhostDetectorCapabilityMT msg) throws NullPointerException {
		setServiceID(msg.getMessageHeader().getServiceID());
		setSystemID(msg.getMessageHeader().getSystemID());
		setGhostDetectorCapabilityType(msg.getMessageData().getCapability().get(0));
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
	
	public GhostDetectorCapabilityType getGhostDetectorCapabilityType() {
		return ghostDetectorCapabilityType;
	}
	
	public void setGhostDetectorCapabilityType(GhostDetectorCapabilityType ghostDetectorCapabilityType) {
		this.ghostDetectorCapabilityType = ghostDetectorCapabilityType;
	}
}
