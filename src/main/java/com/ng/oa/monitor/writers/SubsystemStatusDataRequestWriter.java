package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.SubsystemStatusDataRequestMT;

/**
 * Implements the SubsystemStatusDataRequest message writer.
 */
public class SubsystemStatusDataRequestWriter extends BaseWriter<SubsystemStatusDataRequestMT>{

	private static final String SUBSYSTEM_STATUS_DATA_REQUEST_TOPIC = "SubsystemStatusDataRequest";
	
	public SubsystemStatusDataRequestWriter(AbstractServiceBusConnection asb) {
		super(asb, SubsystemStatusDataRequestMT.class, SUBSYSTEM_STATUS_DATA_REQUEST_TOPIC);
	}
}
