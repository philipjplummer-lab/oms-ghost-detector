package com.ng.oa.monitor.dto;

import com.ng.oa.monitor.state.COLOR_ENUM;

import uci.types.AvailabilityEnum;
import uci.types.CapabilityID_Type;
import uci.types.GhostDetectorCapabilityStatusMT;
import uci.types.ServiceID_Type;
import uci.types.SystemID_Type;

public class GhostDetectorCapabilityStatusDTO extends DTOBase<GhostDetectorCapabilityStatusMT> {

	private SystemID_Type systemID;
	private ServiceID_Type serviceID;
	private CapabilityID_Type capabilityID;
	private AvailabilityEnum availability;
	private COLOR_ENUM commandUuidMatches;

	@Override
	public void updateDto(GhostDetectorCapabilityStatusMT msg) throws NullPointerException {
		setSystemID(msg.getMessageHeader().getSystemID());
		setServiceID(msg.getMessageHeader().getServiceID());
		setCapabilityID(msg.getMessageData().getCapabilityStatus().get(0).getCapabilityID());
		setAvailability(msg.getMessageData().getCapabilityStatus().get(0).getAvailability());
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

	public CapabilityID_Type getCapabilityID() {
		return capabilityID;
	}

	public void setCapabilityID(CapabilityID_Type capabilityID) {
		this.capabilityID = capabilityID;
	}

	public AvailabilityEnum getAvailability() {
		return availability;
	}

	public void setAvailability(AvailabilityEnum availability) {
		this.availability = availability;
	}

	public COLOR_ENUM getCommandUuidMatches() {
		return commandUuidMatches;
	}

	public void setCommandUuidMatches(COLOR_ENUM capeUuidMatches) {
		this.commandUuidMatches = capeUuidMatches;
	}
}
