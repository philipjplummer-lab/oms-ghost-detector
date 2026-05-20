package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.GhostDetectorCapabilityStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for GhostDetectorCapabilityStatusMT messages
 */
public class GhostDetectorCapabilityStatusReader extends BaseReader<GhostDetectorCapabilityStatusMT>
		implements MessageListener<GhostDetectorCapabilityStatusMT> {

	private static final String GHOST_DETECTOR_CAPABILITY_STATUS_TOPIC = "GhostDetectorCapabilityStatus";

	public GhostDetectorCapabilityStatusReader(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorCapabilityStatusMT.class, GHOST_DETECTOR_CAPABILITY_STATUS_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(GhostDetectorCapabilityStatusMT msg) throws UCIException {
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace(
					"Received GhostDetectorCapabilityStatusMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processGhostDetectorCapabilityStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + GHOST_DETECTOR_CAPABILITY_STATUS_TOPIC + "message", e.getMessage());
		}
	}
}
