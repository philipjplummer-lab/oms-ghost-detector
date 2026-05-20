package com.ng.oa.monitor.processors;

import com.ng.oa.monitor.state.COLOR_ENUM;
import com.ng.oa.monitor.state.PlayerStates;

import uci.UCIException;
import uci.types.ProductMetadataMT;
import uci.types.SystemID_Type;

public class ProductMetadataProc extends BaseProc {

	private SystemID_Type playerSysId;
	
	public ProductMetadataProc(SystemID_Type playerSysId, PlayerStates playerStates, MsgProcManager msgProcManager) {
		super(ProductMetadataProc.class.toString(), playerSysId.getDescriptiveLabel(), playerStates, msgProcManager);
		this.playerSysId = playerSysId;
	}
	
	public synchronized void process(ProductMetadataMT productMetadata) throws UCIException {
		
		try { 
			playerStates.getMessages().setProductMetadataMT(productMetadata.clone());
			playerStates.getChallengeFourState().setReceivedProductMetadata(COLOR_ENUM.NORMAL);
			tryVerifyingGhostImageName(productMetadata);
			tryVerifyingUUIDToProductLocationReference(productMetadata);
			playerStates.getChallengeFourState().updateOverallHealth();
		}
		catch(Exception e) {
			logger.error("Missing Manditory Element");
			throw new UCIException("Missing Manditory Element in ProductMetadata message ", e);
		}
	}
	
	private void tryVerifyingGhostImageName(ProductMetadataMT productMetadata) throws NullPointerException {
		
		if(productMetadata.getMessageData().getFileName().equals(
				playerStates.getCurMsgDTO().getGhostDetectorSettingsCommandDTO().getFileName())) {
			playerStates.getChallengeFourState().setProductMetadataFileNameMatchesAssignedFileName(COLOR_ENUM.NORMAL);
		} else {
			playerStates.getChallengeFourState().setProductMetadataFileNameMatchesAssignedFileName(COLOR_ENUM.CRITICAL);
		}
	}
	
	private void tryVerifyingUUIDToProductLocationReference(ProductMetadataMT productMetadata) throws NullPointerException {
		
		if(playerStates.getChallengeFourState().getReceivedProductLocation().equals(COLOR_ENUM.NORMAL)) {
			if(productMetadata.getMessageData().getProductMetadataID().getUUID().equals(
					playerStates.getCurMsgDTO().getProductLocationDTO().getReferencedProductMetadataUUID())) {
				playerStates.getChallengeFourState().setProductMetadataReferencedInProductLocation(COLOR_ENUM.NORMAL);
			} else {
				playerStates.getChallengeFourState().setProductMetadataReferencedInProductLocation(COLOR_ENUM.CRITICAL);
			}
		}
	}
}
