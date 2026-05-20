package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.ServiceStatusDataRequestStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for ServiceStatusDataRequestStatusMT messages
 */
public class ServiceStatusDataRequestStatusReader extends BaseReader<ServiceStatusDataRequestStatusMT> implements MessageListener<ServiceStatusDataRequestStatusMT> {

	private static final String SERVICE_STATUS_DATA_REQUEST_TOPIC = "ServiceStatusDataRequestStatus";
	
	public ServiceStatusDataRequestStatusReader(AbstractServiceBusConnection asb) {
		super(asb, ServiceStatusDataRequestStatusMT.class, SERVICE_STATUS_DATA_REQUEST_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}
	
	@Override
	public void handleMessage(ServiceStatusDataRequestStatusMT msg) throws UCIException {
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received ServiceStatusDataRequestStatus message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processServiceStatusDataRequestStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + SERVICE_STATUS_DATA_REQUEST_TOPIC + "message", e.getMessage());
		}
	}
}
