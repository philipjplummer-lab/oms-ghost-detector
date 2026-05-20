package com.ng.oa.monitor.processors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.state.PlayerStates;

/**
 * Base class for processors. Processors are responsible for the buisness logic of doing
 * something with a received message.
 */
public abstract class BaseProc {
	
	protected Logger logger;
	protected PlayerStates playerStates;
	protected MsgProcManager msgProcManager;
	
	public BaseProc(String subClassNameForLogger, String playerSystemDescriptiveLabel, PlayerStates playerStates, MsgProcManager msgProcManager) {
		logger = LogManager.getLogger(subClassNameForLogger + ": " + playerSystemDescriptiveLabel);
		logger.trace("Processor Instantiated");
		this.playerStates = playerStates;
		this.msgProcManager = msgProcManager;
	}
}
