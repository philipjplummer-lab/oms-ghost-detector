package com.ng.oa.monitor.processors;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.ProductLocationMT;
import uci.types.SystemID_Type;

public class ProductLocationProc extends BaseProc {

	private SystemID_Type playerSysId;
	
	public ProductLocationProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(ProductLocationProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.playerSysId = playerSysId;
	}
	
	public synchronized void process(ProductLocationMT productLocation) throws UCIException {
		
		try {
			playerStates.getMessages().setProductLocationMT(productLocation.clone());
			playerStates.getChallengeFourState().setReceivedProductLocation(COLOR_ENUM.NORMAL);
			
			if(productLocation.getMessageData().getLocationAndStatus().get(0).getLocation().asSystem().getSystemID().getUUID().equals(
					playerStates.getMessages().getGhostDetectorSettingsCommandMT().getMessageHeader().getSystemID().getUUID())) {
				playerStates.getChallengeFourState().setProductLocationReferencesMonitorSystemID(COLOR_ENUM.NORMAL);
			} else {
				playerStates.getChallengeFourState().setProductLocationReferencesMonitorSystemID(COLOR_ENUM.CRITICAL);
			}
			
			if(playerStates.getChallengeFourState().getReceivedProductMetadata().equals(COLOR_ENUM.NORMAL)) {
				msgProcManager.processProductMetadata(playerStates.getMessages().getProductMetadataMT());
			}
			playerStates.getChallengeFourState().updateOverallHealth();
		}
		catch(Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in ProductLocation message ", e);
		}
	}
}