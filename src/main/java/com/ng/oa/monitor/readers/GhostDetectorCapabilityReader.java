package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.GhostDetectorCapabilityMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for GhostDetectorCapabilityMT messages
 */
public class GhostDetectorCapabilityReader extends BaseReader<GhostDetectorCapabilityMT>
		implements MessageListener<GhostDetectorCapabilityMT> {

	private static final String GHOST_DETECTOR_CAPABILITY_TOPIC = "GhostDetectorCapability";

	public GhostDetectorCapabilityReader(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorCapabilityMT.class, GHOST_DETECTOR_CAPABILITY_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(GhostDetectorCapabilityMT msg) throws UCIException {

		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received GhostDetectorCapabilityMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processGhostDetectorCapability(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + GHOST_DETECTOR_CAPABILITY_TOPIC + " message", e.getMessage());
		}
	}
}
