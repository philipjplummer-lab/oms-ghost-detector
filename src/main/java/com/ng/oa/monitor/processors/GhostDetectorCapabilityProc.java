package com.ng.oa.monitor.processors;

import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.GhostDetectorCapabilityMT;
import uci.types.SystemID_Type;

/**
 * Class to process GhostDetectorCapabilityMT messages
 */
public class GhostDetectorCapabilityProc extends BaseProc {

	private SystemID_Type playerSysId;
	
	public GhostDetectorCapabilityProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(GhostDetectorCapabilityProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.playerSysId = playerSysId;
	}
	
	/**
	 * Process GhostDetectorCapabilityMT message
	 * @param ghostDetectorCapability
	 * @throws UCIException Throws exception if there is an issue cloning the message
	 */
	public synchronized void process(GhostDetectorCapabilityMT ghostDetectorCapability) throws UCIException{
		try {
			playerStates.getMessages().setGhostDetectorCapabilityMT(ghostDetectorCapability.clone());
		}
		catch(Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in GhostDetectorCapability message ", e);
		}
		
	}
}
