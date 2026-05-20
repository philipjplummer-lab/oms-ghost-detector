package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.SystemStatusMT;

/**
 * NOT CURRENTLY USED, RETAINING IF NEEDED LATER NOT FULLY FLESHED OUT
 * 
 * Implementation of the SystemStatus Writer
 */
public class SystemStatusWriter extends BaseWriter<SystemStatusMT>{

	private static final String SYSTEM_STATUS_TOPIC = "SystemStatus";
	private SystemStatusMT systemStatusMsg;
	
	public SystemStatusWriter(AbstractServiceBusConnection asb) {
		super(asb, SystemStatusMT.class, SYSTEM_STATUS_TOPIC);
		systemStatusMsg = new SystemStatusMT();
		initializeMessageHeaderAndSecurityInfo(systemStatusMsg);
	}
}
