package com.ng.oa.monitor.dto;

import uci.types.SubsystemID_Type;
import uci.types.SubsystemStateEnum;
import uci.types.SubsystemStatusMT;
import uci.types.SystemID_Type;

public class SubsystemStatusDTO extends DTOBase<SubsystemStatusMT> {

	private SystemID_Type systemID;
	private SubsystemID_Type subsystemID;
	private SubsystemStateEnum subsystemStateEnum;

	@Override
	public void updateDto(SubsystemStatusMT msg) {
		
		setSystemID(msg.getMessageHeader().getSystemID());
		setSubsystemID(msg.getMessageData().getSubsystemID());
		setSubsystemStateEnum(msg.getMessageData().getSubsystemState());
		updateLastReceivedTime();
	}

	public SystemID_Type getSystemID() {
		return systemID;
	}

	public void setSystemID(SystemID_Type systemID) {
		this.systemID = systemID;
	}

	public SubsystemID_Type getSubsystemID() {
		return subsystemID;
	}

	public void setSubsystemID(SubsystemID_Type subsystemID) {
		this.subsystemID = subsystemID;
	}

	public SubsystemStateEnum getSubsystemStateEnum() {
		return subsystemStateEnum;
	}

	public void setSubsystemStateEnum(SubsystemStateEnum subsystemStateEnum) {
		this.subsystemStateEnum = subsystemStateEnum;
	}
}
