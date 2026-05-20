package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.ServiceStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for ServiceStatus messages
 */
public class ServiceStatusReader extends BaseReader<ServiceStatusMT> implements MessageListener<ServiceStatusMT> {

	private static final String SERVICE_STATUS_TOPIC = "ServiceStatus";
	
	public ServiceStatusReader(AbstractServiceBusConnection asb) {
		super(asb, ServiceStatusMT.class, SERVICE_STATUS_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}
	
	@Override
	public void handleMessage(ServiceStatusMT msg) throws UCIException {
		
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received System Status message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processServiceStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + SERVICE_STATUS_TOPIC + "message", e.getMessage());
		}
	}
}


