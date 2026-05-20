package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.SystemID_Type;
import uci.types.SystemStatusMT;

/**
 * Reads and calls processing methods for SystemStatus messages
 */
public class SystemStatusReader extends BaseReader<SystemStatusMT> implements MessageListener<SystemStatusMT> {

	private static final String SYSTEM_STATUS_TOPIC = "SystemStatus";
	
	public SystemStatusReader(AbstractServiceBusConnection asb) {
		super(asb, SystemStatusMT.class, SYSTEM_STATUS_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}
	
	@Override
	public void handleMessage(SystemStatusMT msg) throws UCIException {
		
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received Service Status message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).procesSystemStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + SYSTEM_STATUS_TOPIC + "message", e.getMessage());
		}
	}
}
