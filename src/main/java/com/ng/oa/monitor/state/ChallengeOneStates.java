package com.ng.oa.monitor.state;

import uci.types.ServiceID_Type;
import uci.types.ServiceStateEnum;
import uci.types.SubsystemID_Type;
import uci.types.SubsystemStateEnum;
import uci.types.SystemID_Type;
import uci.types.SystemStateEnum;

/**
* State class associated with each player. The variables in this class
* are pushed/accessed via the front end
*/ 
public class ChallengeOneStates {

	/**
	 * ServiceStatusMT, SubsystemStatusMT and SystemStaus should be sent at
	 * a 1 second interval with a threshold of +/- 100 milliseconds
	 */
	private static final long MIN_SERVICE_STATUS_THRESHOLD_RATE = 990;
	private static final long MAX_SREVICE_STATUS_THRESHOLD_RATE = 1100;
	
	// This is an active roll up that shows all requirements are being met
	private COLOR_ENUM overallHealth;
	// Service Status vars
	private ServiceStateEnum serviceState;
	private long timeBetweenLastServiceStatusMsgMilliSeconds;
	private ServiceID_Type serviceId;
	private COLOR_ENUM serviceStatusIntervalStoplight;
	private COLOR_ENUM serviceStatusStateStoplight;
	// Subsystem Status vars
	private SubsystemStateEnum subsystemState;
	private long timeBetweenLastSubsystemStatusMsgMilliSeconds;
	private SubsystemID_Type subsystemId;
	private COLOR_ENUM subsystemStatusIntervalStoplight;
	private COLOR_ENUM subsytemStatusStateStoplight;
	// System Status vars
	private SystemStateEnum systemState;
	private long timeBetweenLastSystemStatusMsgMilliSeconds;
	private SystemID_Type systemId;
	private COLOR_ENUM systemStatusIntervalStoplight;
	private COLOR_ENUM systemStatusStateStoplight;
	
	// Indicates bonus is active
	private boolean isBonusActive;
	// Subsystem bonus vars
	private String subsystemStatusDataRequestStatusTimeSent;
	private COLOR_ENUM subsystemStatusDataRequestStatusMatchesOriginalUUID;
	private COLOR_ENUM subsystemStatusDataRequestStatusReceived;
	private String subsystemStatusDataRequestStatusTimeReceived;
	private SubsystemStateEnum subsystemStateFromDataRequest;
	private COLOR_ENUM subsytemStatusStateStoplightFromDataRequest;
	// Service bonus vars
	private String serviceStatusDataRequestStatusTimeSent;
	private COLOR_ENUM serviceStatusDataRequestStatusReceived;
	private COLOR_ENUM serviceStatusDataRequestStatusMatchesOriginalUUID;
	private String serviceStatusDataRequestStatusTimeReceived;
	private ServiceStateEnum serviceStateFromDataRequest;
	private COLOR_ENUM serviceStatusStateStoplightFromDataRequest;
	
	public ChallengeOneStates() {
		overallHealth = COLOR_ENUM.CRITICAL;
		
		serviceStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		serviceStatusStateStoplight = COLOR_ENUM.CRITICAL;
		
		subsystemStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		subsytemStatusStateStoplight = COLOR_ENUM.CRITICAL;
		
		systemStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		systemStatusStateStoplight = COLOR_ENUM.CRITICAL;
		
		subsystemStatusDataRequestStatusTimeSent = "Not Sent";
		subsystemStatusDataRequestStatusReceived = COLOR_ENUM.CRITICAL;
		subsystemStatusDataRequestStatusTimeReceived = "Not Received";
		subsytemStatusStateStoplightFromDataRequest = COLOR_ENUM.OFF;
		
		serviceStatusDataRequestStatusTimeSent = "Not Sent";
		serviceStatusDataRequestStatusReceived = COLOR_ENUM.CRITICAL;
		serviceStatusDataRequestStatusTimeReceived = "Not Received";
		serviceStatusStateStoplightFromDataRequest = COLOR_ENUM.OFF;
	}
	
	public COLOR_ENUM getOverallHealth() {
		if (serviceStatusStateStoplight == COLOR_ENUM.NORMAL
				&& serviceStatusIntervalStoplight == COLOR_ENUM.NORMAL
				// Subsystem
				&& subsystemStatusIntervalStoplight == COLOR_ENUM.NORMAL
				&& subsytemStatusStateStoplight == COLOR_ENUM.NORMAL
				// System
				&& systemStatusIntervalStoplight == COLOR_ENUM.NORMAL
				&& systemStatusStateStoplight == COLOR_ENUM.NORMAL) {
			overallHealth = COLOR_ENUM.NORMAL;
			isBonusActive = true;
		} else if (isBonusActive) {
			// This means at some point all the states were correct, but
			// for some reason something isn't currently green
			overallHealth = COLOR_ENUM.CAUTION;
		}
		else {
			overallHealth = COLOR_ENUM.CRITICAL;
		}
		return overallHealth;
	}

	public ServiceStateEnum getServiceState() {
		return serviceState;
	}

	public void setServiceState(ServiceStateEnum serviceState) {
		this.serviceState = serviceState;
		if (serviceState == ServiceStateEnum.NORMAL) {
			serviceStatusStateStoplight = COLOR_ENUM.NORMAL;
		}
		else if (serviceState == ServiceStateEnum.INITIALIZING ||
				serviceState == ServiceStateEnum.PAUSED) {
			serviceStatusStateStoplight = COLOR_ENUM.CAUTION;
		}
		else {
			serviceStatusStateStoplight = COLOR_ENUM.CRITICAL;
		}
	}

	public long getTimeBetweenLastServiceStatusMsgMilliSeconds() {
		return timeBetweenLastServiceStatusMsgMilliSeconds;
	}

	public void setTimeBetweenLastServiceStatusMsgMilliSeconds(long timeBetweenLastServiceStatusMsgMiliSeconds) {
		this.timeBetweenLastServiceStatusMsgMilliSeconds = timeBetweenLastServiceStatusMsgMiliSeconds;
		// Inside the alloted reporting period time
		if (timeBetweenLastServiceStatusMsgMilliSeconds > MIN_SERVICE_STATUS_THRESHOLD_RATE && timeBetweenLastServiceStatusMsgMilliSeconds < MAX_SREVICE_STATUS_THRESHOLD_RATE) {
			serviceStatusIntervalStoplight = COLOR_ENUM.NORMAL;
		}
		else {
			serviceStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		} 
	}

	public COLOR_ENUM getServiceStatusIntervalStoplight() {
		return serviceStatusIntervalStoplight;
	}

	public ServiceID_Type getServiceId() {
		return serviceId;
	}

	public void setServiceId(ServiceID_Type serviceId) {
		this.serviceId = serviceId;
	}
	
	public String getServiceIdDescriptiveLabel() {
		if (serviceId != null) {
			return serviceId.getDescriptiveLabel();
		}
		return null;
	}

	public COLOR_ENUM getServiceStatusStateStoplight() {
		return serviceStatusStateStoplight;
	}
	// End of ServiceStatus getter/setters

	// Start of SubsystemStatus getter/setters
	public SubsystemStateEnum getSubsystemState() {
		return subsystemState;
	}

	public void setSubsystemState(SubsystemStateEnum subsystemState) {
		this.subsystemState = subsystemState;
		if (subsystemState == SubsystemStateEnum.OPERATE 
				|| subsystemState == SubsystemStateEnum.OPERATE_RX_ONLY
				|| subsystemState == SubsystemStateEnum.OPERATE_TX_ONLY) {
			subsytemStatusStateStoplight = COLOR_ENUM.NORMAL;
		} else if (subsystemState == SubsystemStateEnum.CALIBRATION
				|| subsystemState == SubsystemStateEnum.INITIALIZATION
				|| subsystemState == SubsystemStateEnum.INITIATED_BIT
				|| subsystemState == SubsystemStateEnum.MAINTENANCE
				|| subsystemState == SubsystemStateEnum.PRE_INITIALIZATION
				|| subsystemState == SubsystemStateEnum.STANDBY) {
			subsytemStatusStateStoplight = COLOR_ENUM.CAUTION;
		} else {
			subsytemStatusStateStoplight = COLOR_ENUM.CRITICAL;
		}
	}

	public SubsystemID_Type getSubsystemId() {
		return subsystemId;
	}

	public void setSubsystemId(SubsystemID_Type subsystemId) {
		this.subsystemId = subsystemId;
	}
	
	public COLOR_ENUM getSubsystemStatusIntervalStoplight() {
		return subsystemStatusIntervalStoplight;
	}
	
	public COLOR_ENUM getSubsystemStatusStateStoplight() {
		return subsytemStatusStateStoplight;
	}
	
	public long getTimeBetweenLastSubsystemStatusMsgMilliSeconds() {
		return timeBetweenLastSubsystemStatusMsgMilliSeconds;
	}

	public void setTimeBetweenLastSubsystemStatusMsgMilliSeconds(long timeBetweenLastSubsystemStatusMsgMilliSeconds) {
		this.timeBetweenLastSubsystemStatusMsgMilliSeconds = timeBetweenLastSubsystemStatusMsgMilliSeconds;
		// Inside the alloted reporting period time
		if (timeBetweenLastSubsystemStatusMsgMilliSeconds > MIN_SERVICE_STATUS_THRESHOLD_RATE && timeBetweenLastSubsystemStatusMsgMilliSeconds < MAX_SREVICE_STATUS_THRESHOLD_RATE) {
			subsystemStatusIntervalStoplight = COLOR_ENUM.NORMAL;
		}
		else {
			subsystemStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		} 
	}

	public SystemStateEnum getSystemState() {
		return systemState;
	}

	public void setSystemState(SystemStateEnum systemState) {
		this.systemState = systemState;
		
		switch (systemState) {
			case OPERATIONAL:
				systemStatusStateStoplight = COLOR_ENUM.NORMAL;
				break;
			case INACTIVE:
				systemStatusStateStoplight = COLOR_ENUM.CAUTION;
				break;
			default:
				systemStatusStateStoplight = COLOR_ENUM.CRITICAL;
		}
	}

	public long getTimeBetweenLastSystemStatusMsgMilliSeconds() {
		return timeBetweenLastSystemStatusMsgMilliSeconds;
	}

	public void setTimeBetweenLastSystemStatusMsgMilliSeconds(long timeBetweenLastSystemStatusMsgMilliSeconds) {
		this.timeBetweenLastSystemStatusMsgMilliSeconds = timeBetweenLastSystemStatusMsgMilliSeconds;
		// Inside the alloted reporting period time
		if (timeBetweenLastSystemStatusMsgMilliSeconds > MIN_SERVICE_STATUS_THRESHOLD_RATE && timeBetweenLastSystemStatusMsgMilliSeconds < MAX_SREVICE_STATUS_THRESHOLD_RATE) {
			systemStatusIntervalStoplight = COLOR_ENUM.NORMAL;
		}
		else {
			systemStatusIntervalStoplight = COLOR_ENUM.CRITICAL;
		} 
	}

	public SystemID_Type getSystemId() {
		return systemId;
	}

	public void setSystemId(SystemID_Type systemId) {
		this.systemId = systemId;
	}

	public COLOR_ENUM getSystemStatusIntervalStoplight() {
		return systemStatusIntervalStoplight;
	}

	public COLOR_ENUM getSystemStatusStateStoplight() {
		return systemStatusStateStoplight;
	}
	
	public boolean getIsBonusActive() {
		return isBonusActive;
	}
	
	public void setServiceStatusDataRequestStatusReceived(COLOR_ENUM colorEnum) {
		serviceStatusDataRequestStatusReceived = colorEnum;
	}
	
	public COLOR_ENUM getServiceStatusDataRequestStatusReceived() {
		return serviceStatusDataRequestStatusReceived;
	}

	public String getSubsystemStatusDataRequestStatusTimeSent() {
		return subsystemStatusDataRequestStatusTimeSent;
	}

	public void setSubsystemStatusDataRequestStatusTimeSent(String subsystemStatusDataRequestStatusTimeSent) {
		this.subsystemStatusDataRequestStatusTimeSent = subsystemStatusDataRequestStatusTimeSent;
	}

	public COLOR_ENUM getSubsystemStatusDataRequestStatusReceived() {
		return subsystemStatusDataRequestStatusReceived;
	}

	public void setSubsystemStatusDataRequestStatusReceived(COLOR_ENUM subsystemStatusDataRequestStatusReceived) {
		this.subsystemStatusDataRequestStatusReceived = subsystemStatusDataRequestStatusReceived;
	}

	public String getSubsystemStatusDataRequestStatusTimeReceived() {
		return subsystemStatusDataRequestStatusTimeReceived;
	}

	public void setSubsystemStatusDataRequestStatusTimeReceived(String subsystemStatusDataRequestStatusTimeReceived) {
		this.subsystemStatusDataRequestStatusTimeReceived = subsystemStatusDataRequestStatusTimeReceived;
	}

	public void setServiceStatusDataRequestStatusTimeReceived(String serviceStatusDataRequestStatusTimeReceived) {
		this.serviceStatusDataRequestStatusTimeReceived = serviceStatusDataRequestStatusTimeReceived;
	}
	
	public String getServiceStatusDataRequestStatusTimeReceived() {
		return serviceStatusDataRequestStatusTimeReceived;
	}

	public void setServicetatusDataRequestStatusTimeReceived(String serviceStatusDataRequestStatusTimeReceived) {
		this.serviceStatusDataRequestStatusTimeReceived = serviceStatusDataRequestStatusTimeReceived;
	}
	
	public SubsystemStateEnum getSubsystemStateFromDataRequest() {
		return subsystemStateFromDataRequest;
	}

	public void setSubsystemStateFromDataRequest(SubsystemStateEnum subsystemStateFromDataRequest) {
		this.subsystemStateFromDataRequest = subsystemStateFromDataRequest;
		switch(subsystemStateFromDataRequest) {
			case OPERATE:
			case OPERATE_RX_ONLY:
			case OPERATE_TX_ONLY:
				subsytemStatusStateStoplightFromDataRequest = COLOR_ENUM.NORMAL;
				break;
			case CALIBRATION:
			case INITIALIZATION:
			case INITIATED_BIT:
			case MAINTENANCE:
			case PRE_INITIALIZATION:
			case STANDBY:
				subsytemStatusStateStoplightFromDataRequest = COLOR_ENUM.CAUTION;
				break;
			default:
				subsytemStatusStateStoplightFromDataRequest = COLOR_ENUM.CRITICAL;
				break;
		}
	}

	public COLOR_ENUM getSubsytemStatusStateStoplightFromDataRequest() {
		return subsytemStatusStateStoplightFromDataRequest;
	}
	
	public ServiceStateEnum getServiceStateFromDataRequest() {
		return serviceStateFromDataRequest;
	}

	public void setServiceStateFromDataRequest(ServiceStateEnum serviceStateFromDataRequest) {
		switch (serviceStateFromDataRequest) {
			case NORMAL:
				serviceStatusStateStoplightFromDataRequest = COLOR_ENUM.NORMAL;
				break;
			case INITIALIZING:
			case PAUSED:
				serviceStatusStateStoplightFromDataRequest = COLOR_ENUM.CAUTION;
				break;
			case INOPERABLE:
			case DEGRADED:
			default:
				serviceStatusStateStoplightFromDataRequest = COLOR_ENUM.CRITICAL;
		}
		this.serviceStateFromDataRequest = serviceStateFromDataRequest;
	}

	public String getServiceStatusDataRequestStatusTimeSent() {
		return serviceStatusDataRequestStatusTimeSent;
	}

	public void setServiceStatusDataRequestStatusTimeSent(String serviceStatusDataRequestStatusTimeSent) {
		this.serviceStatusDataRequestStatusTimeSent = serviceStatusDataRequestStatusTimeSent;
	}

	public COLOR_ENUM getServiceStatusStateStoplightFromDataRequest() {
		return serviceStatusStateStoplightFromDataRequest;
	}

	public COLOR_ENUM getSubsystemStatusDataRequestStatusMatchesOriginalUUID() {
		return subsystemStatusDataRequestStatusMatchesOriginalUUID;
	}

	public void setSubsystemStatusDataRequestStatusMatchesOriginalUUID(
			COLOR_ENUM subsystemStatusDataRequestStatusMatchesOriginalUUID) {
		this.subsystemStatusDataRequestStatusMatchesOriginalUUID = subsystemStatusDataRequestStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getServiceStatusDataRequestStatusMatchesOriginalUUID() {
		return serviceStatusDataRequestStatusMatchesOriginalUUID;
	}

	public void setServiceStatusDataRequestStatusMatchesOriginalUUID(
			COLOR_ENUM serviceStatusDataRequestStatusMatchesOriginalUUID) {
		this.serviceStatusDataRequestStatusMatchesOriginalUUID = serviceStatusDataRequestStatusMatchesOriginalUUID;
	}
}
