package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.GhostDetectorCommandMT;

/**
 * Implementation of Writer for GhostDetectorCommandWriter
 */
public class GhostDetectorCommandWriter extends BaseWriter<GhostDetectorCommandMT>{

	private static final String GHOST_DETECTOR_COMMAND_TOPIC = "GhostDetectorCommand";
	
	public GhostDetectorCommandWriter(AbstractServiceBusConnection asb) {
		super(asb, GhostDetectorCommandMT.class, GHOST_DETECTOR_COMMAND_TOPIC);
	}
}
