package com.ng.oa.monitor.msgfactory;

import java.util.UUID;

import com.ng.oa.monitor.Monitor;

import uci.AbstractServiceBusConnection;

/**
 * Base class with helper functions to get CAL API objects
 * without exposing the ASB
 */
public abstract class MsgFactoryBase {
	
	private AbstractServiceBusConnection asb;
	public MsgFactoryBase(AbstractServiceBusConnection asb) {
		this.asb = asb;
	}
	
	/**
	 * Generates a random UUID using the CAL API
	 * @return
	 */
	protected UUID generateRandomUuid() {
		return asb.generateUUID();
	}
	
	/**
	 * Returns the system UUID of this system
	 * @return
	 */
	protected UUID getSystemUuid() {
		return asb.getMySystemUUID();
	}
	
	/**
	 * Returns the system label of this system
	 * @return
	 */
	protected String getSystemDescriptiveLabel() {
		return asb.getMySystemLabel();
	}
	
	/**
	 * Returns the service UUID of this service
	 * @return
	 */
	protected UUID getServiceUuid() {
		return asb.getMyServiceUUID();
	}
	
	/**
	 * Returns the service label of this service
	 * @return
	 */
	protected String getServiceDescriptiveLabel() {
		return	Monitor.MONITOR_SERVICE_NAME;
	}
	
	/**
	 * Returns the subsystem UUID of the subsystem
	 * @return
	 */
	protected UUID getSubSystemUUID() {
		return asb.getMySubSystemUUID();
	}
}
