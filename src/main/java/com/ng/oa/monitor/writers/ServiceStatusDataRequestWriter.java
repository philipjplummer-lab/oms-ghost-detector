package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.ServiceStatusDataRequestMT;

/**
 * Implemenation of ServiceStatusDataRequest message writer
 */
public class ServiceStatusDataRequestWriter extends BaseWriter<ServiceStatusDataRequestMT>{

	private static final String SERVICE_STATUS_DATA_REQUEST_TOPIC = "ServiceStatusDataRequest";
	
	public ServiceStatusDataRequestWriter(AbstractServiceBusConnection asb) {
		super(asb, ServiceStatusDataRequestMT.class, SERVICE_STATUS_DATA_REQUEST_TOPIC);
	}
}
