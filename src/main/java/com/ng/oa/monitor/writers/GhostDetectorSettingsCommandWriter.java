package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.GhostDetectorSettingsCommandMT;

/**
 * Implementation of Writer for GhostDetectorSettingsCommand messages
 */
public class GhostDetectorSettingsCommandWriter extends BaseWriter<GhostDetectorSettingsCommandMT>{

	private static final String GHOST_DETECTOR_SETTINGS_COMMAND_TOPIC = "GhostDetectorSettingsCommand";
	
	public GhostDetectorSettingsCommandWriter(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorSettingsCommandMT.class, GHOST_DETECTOR_SETTINGS_COMMAND_TOPIC);
	}
}
