package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.GhostDetectorSettingsCommandStatusMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for GhostDetectorSettingsCommandStatusMT messages
 */
public class GhostDetectorSettingsCommandReader extends BaseReader<GhostDetectorSettingsCommandStatusMT>
		implements MessageListener<GhostDetectorSettingsCommandStatusMT> {

	private static final String GHOST_DETECTOR_SETTINGS_COMMAND_STATUS_TOPIC = "GhostDetectorSettingsCommandStatus";

	public GhostDetectorSettingsCommandReader(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorSettingsCommandStatusMT.class, GHOST_DETECTOR_SETTINGS_COMMAND_STATUS_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(GhostDetectorSettingsCommandStatusMT msg) throws UCIException {

		try { 
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace(
					"Received GhostDetectorCapabilityStatusMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processGhostDetectorSettingsCommandStatus(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + GHOST_DETECTOR_SETTINGS_COMMAND_STATUS_TOPIC + "message", e.getMessage());
		}
	}
}
