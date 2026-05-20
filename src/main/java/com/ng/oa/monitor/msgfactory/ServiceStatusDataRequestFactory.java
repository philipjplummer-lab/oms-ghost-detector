package com.ng.oa.monitor.msgfactory;

import java.util.UUID;

import com.ng.oa.monitor.data.PlayerContainer;

import uci.AbstractServiceBusConnection;
import uci.types.RequestID_Type;
import uci.types.RequestStateEnum;
import uci.types.ServiceStatusDataRequestMDT;
import uci.types.ServiceStatusDataRequestMT;
import uci.types.ServiceStatusMT;

/**
 * Factory for generating ServiceStatusDataRequestMT messages
 */
public class ServiceStatusDataRequestFactory extends MsgFactoryBase {

	public ServiceStatusDataRequestFactory(AbstractServiceBusConnection asb) {
		super(asb);
	}
	
	/**
	 * Generate a ServiceStatusDataRequestMT based on the input parameters
	 * @param playerContainer
	 * @param systemUuid
	 * @param requestUUID
	 * @return
	 */
	public ServiceStatusDataRequestMT generateStatusDataRequestMsg(PlayerContainer playerContainer, UUID systemUuid, UUID requestUUID) {
		ServiceStatusDataRequestMT serviceStatusDataRequestMt = new ServiceStatusDataRequestMT();
		ServiceStatusDataRequestMDT serviceStatusDataRequestMdt = new ServiceStatusDataRequestMDT();
		RequestID_Type requestIdType = new RequestID_Type();
		requestIdType.setUUID(requestUUID);
		requestIdType.setDescriptiveLabel("Request from: Monitor");
		serviceStatusDataRequestMdt.setRequestID(requestIdType);
		serviceStatusDataRequestMdt.setRequestState(RequestStateEnum.NEW);
		// Put in both a ServiceID and a System ID
		ServiceStatusMT serviceStatus = playerContainer.getPlayerState().getMessages().getServiceStatusMT().clone();
		serviceStatusDataRequestMdt.addSystemID(serviceStatus.getMessageHeader().getSystemID().clone());
		serviceStatusDataRequestMdt.addServiceID(serviceStatus.getMessageData().getServiceID());
		serviceStatusDataRequestMt.setMessageData(serviceStatusDataRequestMdt);
		return serviceStatusDataRequestMt;
	}
}
