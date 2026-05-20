package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.GhostDetectorCommandStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for GhostDetectorCommandStatusMT messages
 */
public class GhostDetectorCommandStatusReader extends BaseReader<GhostDetectorCommandStatusMT>
		implements MessageListener<GhostDetectorCommandStatusMT> {

	private static final String GHOST_DETECTOR_COMMAND_STATUS_TOPIC = "GhostDetectorCommandStatus";

	public GhostDetectorCommandStatusReader(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorCommandStatusMT.class, GHOST_DETECTOR_COMMAND_STATUS_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(GhostDetectorCommandStatusMT msg) throws UCIException {

		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace(
					"Received GhostDetectorCapabilityStatusMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processGhostDetectorCommandStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + GHOST_DETECTOR_COMMAND_STATUS_TOPIC + "message", e.getMessage());
		}
	}
}
