package com.ng.oa.monitor.msgfactory;

import java.util.UUID;

import com.ng.oa.monitor.data.PlayerContainer;

import uci.AbstractServiceBusConnection;
import uci.types.RequestID_Type;
import uci.types.RequestStateEnum;
import uci.types.SubsystemStatusDataRequestMDT;
import uci.types.SubsystemStatusDataRequestMT;
import uci.types.SubsystemStatusMT;

/**
 * Factory for generating SubsystemStatusDataRequestMT messages
 */
public class SubsystemStatusDataRequestFactory extends MsgFactoryBase {

	public SubsystemStatusDataRequestFactory(AbstractServiceBusConnection asb) {
		super(asb);
	}
	
	/**
	 * Generate a SubsystemStatusDataRequestMT based on the input parameters
	 * @param playerContainer
	 * @param systemUuid
	 * @param requestUUID
	 * @return
	 */
	public SubsystemStatusDataRequestMT generateStatusDataRequestMsg(PlayerContainer playerContainer, UUID systemUuid, UUID requestUUID) {
		SubsystemStatusDataRequestMT subsystemStatusDataRequestMt = new SubsystemStatusDataRequestMT();
		SubsystemStatusDataRequestMDT subsystemStatusDataRequestMdt = new SubsystemStatusDataRequestMDT();
		RequestID_Type requestIdType = new RequestID_Type();
		requestIdType.setUUID(requestUUID);
		requestIdType.setDescriptiveLabel("Request from: Monitor");
		subsystemStatusDataRequestMdt.setRequestID(requestIdType);
		subsystemStatusDataRequestMdt.setRequestState(RequestStateEnum.NEW);
//		// Put in both a SubsystemID and a System ID
		SubsystemStatusMT subsystemStatus = playerContainer.getPlayerState().getMessages().getSubSystemStatusMT().clone();
		subsystemStatusDataRequestMdt.addSystemID(subsystemStatus.getMessageHeader().getSystemID().clone());
		subsystemStatusDataRequestMdt.addSubsystemID(subsystemStatus.getMessageData().getSubsystemID().clone());
		subsystemStatusDataRequestMt.setMessageData(subsystemStatusDataRequestMdt);
		return subsystemStatusDataRequestMt;
	}
}
