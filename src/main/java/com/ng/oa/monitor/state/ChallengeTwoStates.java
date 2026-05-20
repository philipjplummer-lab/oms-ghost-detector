package com.ng.oa.monitor.state;

import uci.types.AvailabilityEnum;
import uci.types.ServiceID_Type;
import uci.types.SystemID_Type;

/**
* State class associated with each player. The variables in this class
* are pushed/accessed via the front end
*/ 
public class ChallengeTwoStates {

	// GhostDetectorCapability MesageInfo
	private SystemID_Type ghostDetectorCapabilitySystemId;
	private ServiceID_Type ghostDetectorCapabilityServiceId;
	
	//GhostDetectorCapabilityStatus Info
	private SystemID_Type ghostDetectorCapabilityStatusSystemId;
	private ServiceID_Type ghostDetectorCapabilityStatusServiceId;
	private AvailabilityEnum ghostDetectorCapabilityStatusEnum;
	private long timeBetweenLastGhostStatusMsgMilliSeconds;
	private COLOR_ENUM ghostCapeStatusIntervalStoplight;
	private COLOR_ENUM ghostCapeStatusAvailabilityStoplight;
	private COLOR_ENUM ghostCapeUuidAndStatusUuidMatch;
	
	private COLOR_ENUM challengeTwoOverallHealth;
	
	public ChallengeTwoStates() {
		this.ghostCapeStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		this.challengeTwoOverallHealth = COLOR_ENUM.CRITICAL;
		this.ghostCapeUuidAndStatusUuidMatch = COLOR_ENUM.CRITICAL;
		this.ghostCapeStatusAvailabilityStoplight = COLOR_ENUM.CRITICAL;
	}
	
	public SystemID_Type getGhostDetectorCapabilitySystemId() {
		return ghostDetectorCapabilitySystemId;
	}

	public void setGhostDetectorCapabilitySystemId(SystemID_Type ghostDetectorCapabilitySystemId) {
		this.ghostDetectorCapabilitySystemId = ghostDetectorCapabilitySystemId;
	}

	public ServiceID_Type getGhostDetectorCapabilityServiceId() {
		return ghostDetectorCapabilityServiceId;
	}

	public void setGhostDetectorCapabilityServiceId(ServiceID_Type ghostDetectorCapabilityServiceId) {
		this.ghostDetectorCapabilityServiceId = ghostDetectorCapabilityServiceId;
	}

	public SystemID_Type getGhostDetectorCapabilityStatusSystemId() {
		return ghostDetectorCapabilityStatusSystemId;
	}

	public void setGhostDetectorCapabilityStatusSystemId(SystemID_Type ghostDetectorCapabilityStatusSystemId) {
		this.ghostDetectorCapabilityStatusSystemId = ghostDetectorCapabilityStatusSystemId;
	}

	public ServiceID_Type getGhostDetectorCapabilityStatusServiceId() {
		return ghostDetectorCapabilityStatusServiceId;
	}

	public void setGhostDetectorCapabilityStatusServiceId(ServiceID_Type ghostDetectorCapabilityStatusServiceId) {
		this.ghostDetectorCapabilityStatusServiceId = ghostDetectorCapabilityStatusServiceId;
	}

	public AvailabilityEnum getGhostDetectorCapabilityStatusEnum() {
		return ghostDetectorCapabilityStatusEnum;
	}

	public void setGhostDetectorCapabilityStatusEnum(AvailabilityEnum ghostDetectorCapabilityStatusEnum) {
		this.ghostDetectorCapabilityStatusEnum = ghostDetectorCapabilityStatusEnum;
	}

	public COLOR_ENUM getGhostCapeStatusIntervalStoplight() {
		return ghostCapeStatusIntervalStoplight;
	}

	public void setGhostCapeStatusIntervalStoplight(COLOR_ENUM ghostCapeStatusIntervalStoplight) {
		this.ghostCapeStatusIntervalStoplight = ghostCapeStatusIntervalStoplight;
	}

	public COLOR_ENUM getChallengeTwoOverallHealth() {
		return challengeTwoOverallHealth;
	}

	public void setChallengeTwoOverallHealth(COLOR_ENUM challengeTwoOverallHealth) {
		this.challengeTwoOverallHealth = challengeTwoOverallHealth;
	}

	public COLOR_ENUM getGhostCapeStatusAvailabilityStoplight() {
		return ghostCapeStatusAvailabilityStoplight;
	}

	public void setGhostCapeStatusAvailabilityStoplight(COLOR_ENUM ghostCapeStatusAvailabilityStoplight) {
		this.ghostCapeStatusAvailabilityStoplight = ghostCapeStatusAvailabilityStoplight;
	}

	public COLOR_ENUM getGhostCapeUuidAndStatusUuidMatch() {
		return ghostCapeUuidAndStatusUuidMatch;
	}

	public void setGhostCapeUuidAndStatusUuidMatch(COLOR_ENUM ghostCapeUuidAndStatusUuidMatch) {
		this.ghostCapeUuidAndStatusUuidMatch = ghostCapeUuidAndStatusUuidMatch;
	}

	public long getTimeBetweenLastGhostStatusMsgMilliSeconds() {
		return timeBetweenLastGhostStatusMsgMilliSeconds;
	}

	public void setTimeBetweenLastGhostStatusMsgMilliSeconds(long timeBetweenLastGhostStatusMsgMilliSeconds) {
		this.timeBetweenLastGhostStatusMsgMilliSeconds = timeBetweenLastGhostStatusMsgMilliSeconds;
	}
}
