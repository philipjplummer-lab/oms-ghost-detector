package com.ng.oa.monitor.writers;

import uci.AbstractServiceBusConnection;
import uci.types.GhostMT;

/**
 * Implementation of Writer for Ghost messages
 */
public class GhostWriter extends BaseWriter<GhostMT> {

	private static final String GHOST_TOPIC = "Ghost";
	
	public GhostWriter(AbstractServiceBusConnection asb) {
		super(asb, GhostMT.class, GHOST_TOPIC);
	}
}
