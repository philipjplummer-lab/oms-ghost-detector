package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.SubsystemStatusMT;

/**
 * NOT CURRENTLY USED, RETAINING IF NEEDED LATER NOT FULLY FLESHED OUT
 * 
 * Implements the SubsystemStatus message writer.
 */
public class SubsystemStatusWriter extends BaseWriter<SubsystemStatusMT> {

	private static final String SUBSYSTEM_STATUS_TOPIC = "SubsystemStatus";
	private SubsystemStatusMT subsystemStatusMsg;
	
	public SubsystemStatusWriter(AbstractServiceBusConnection asb) {
		super(asb, SubsystemStatusMT.class, SUBSYSTEM_STATUS_TOPIC);
		subsystemStatusMsg = new SubsystemStatusMT();
		initializeMessageHeaderAndSecurityInfo(subsystemStatusMsg);
	}
}
	

