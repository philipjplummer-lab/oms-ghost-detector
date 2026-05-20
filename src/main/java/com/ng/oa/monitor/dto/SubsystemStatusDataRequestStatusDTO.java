package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.SubsystemID_Type;
import uci.types.SubsystemStateEnum;
import uci.types.SubsystemStatusDataRequestStatusMT;

public class SubsystemStatusDataRequestStatusDTO extends DTOBase<SubsystemStatusDataRequestStatusMT> {

	private SubsystemStateEnum subsystemStateEnum;
	private SubsystemID_Type subsystemID;
	private UUID requestUUID;
	
	@Override
	public void updateDto(SubsystemStatusDataRequestStatusMT msg) {
		setSubsystemID(msg.getMessageData().getSubsystemStatusData().getSubsystemID());
		setSubsystemStateEnum(msg.getMessageData().getSubsystemStatusData().getSubsystemState());
		requestUUID = msg.getMessageData().getRequestID().getUUID();
		updateLastReceivedTime();
	}

	public SubsystemStateEnum getSubsystemStateEnum() {
		return subsystemStateEnum;
	}

	public void setSubsystemStateEnum(SubsystemStateEnum subsystemStateEnum) {
		this.subsystemStateEnum = subsystemStateEnum;
	}

	public SubsystemID_Type getSubsystemID() {
		return subsystemID;
	}

	public void setSubsystemID(SubsystemID_Type subsystemID) {
		this.subsystemID = subsystemID;
	}

	public UUID getRequestUUID() {
		return requestUUID;
	} 
}
