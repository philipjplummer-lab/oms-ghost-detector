package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.SubsystemStatusDataRequestStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for SubsystemStatusDataRequestStatus messages
 */
public class SubsystemStatusDataRequestStatusReader extends BaseReader<SubsystemStatusDataRequestStatusMT> implements MessageListener<SubsystemStatusDataRequestStatusMT> {
			
	private static final String SUBSYSTEM_STATUS_DATA_REQUEST_TOPIC = "SubsystemStatusDataRequestStatus";
	
	public SubsystemStatusDataRequestStatusReader(AbstractServiceBusConnection asb) {
		super(asb, SubsystemStatusDataRequestStatusMT.class, SUBSYSTEM_STATUS_DATA_REQUEST_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}
	
	@Override
	public void handleMessage(SubsystemStatusDataRequestStatusMT msg) throws UCIException {
		
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received SubsystemStatusDataRequestStatus message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processSubsystemStatusDataRequestStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + SUBSYSTEM_STATUS_DATA_REQUEST_TOPIC + "message", e.getMessage());
		}
	}
}
