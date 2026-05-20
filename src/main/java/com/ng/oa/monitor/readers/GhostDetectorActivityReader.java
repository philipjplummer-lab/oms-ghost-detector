package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.GhostDetectorActivityMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for GhostDetectorActivityMT messages
 */
public class GhostDetectorActivityReader extends BaseReader<GhostDetectorActivityMT>
		implements MessageListener<GhostDetectorActivityMT> {

	private static final String GHOST_DETECTOR_ACTIVITY_TOPIC = "GhostDetectorActivity";

	public GhostDetectorActivityReader(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorActivityMT.class, GHOST_DETECTOR_ACTIVITY_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(GhostDetectorActivityMT msg) throws UCIException {

		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace("Received GhostDetectorActivityMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processGhostDetectorActivity(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + GHOST_DETECTOR_ACTIVITY_TOPIC + "message", e.getMessage());
		}
	}
}
