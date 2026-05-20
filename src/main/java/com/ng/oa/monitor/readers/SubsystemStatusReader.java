package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.SubsystemStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for SubsystemStatus messages
 */
public class SubsystemStatusReader extends BaseReader<SubsystemStatusMT> implements MessageListener<SubsystemStatusMT> {

	private static final String SUBSYSTEM_STATUS_TOPIC = "SubsystemStatus";
	
	public SubsystemStatusReader(AbstractServiceBusConnection asb) {
		super(asb, SubsystemStatusMT.class, SUBSYSTEM_STATUS_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}
	
	@Override
	public void handleMessage(SubsystemStatusMT msg) throws UCIException {
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received Subsystem Status message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).procesSubsystemStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + SUBSYSTEM_STATUS_TOPIC + "message", e.getMessage());
		}
	}

}
