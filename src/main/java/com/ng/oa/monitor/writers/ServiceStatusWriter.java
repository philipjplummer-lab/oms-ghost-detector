package com.ng.oa.monitor.writers;

import java.time.Duration;
import java.time.Instant;

import uci.AbstractServiceBusConnection;
import uci.UCIException;
import uci.types.ServiceID_Type;
import uci.types.ServiceStateEnum;
import uci.types.ServiceStatusMDT;
import uci.types.ServiceStatusMT;

/**
 * NOT CURRENTLY USED, RETAINING IF NEEDED LATER NOT FULLY FLESHED OUT
 * 
 * Implementation of the ServiceStatus Writer
 */
public class ServiceStatusWriter extends BaseWriter<ServiceStatusMT>{

	private static final String SERVICE_STATUS_TOPIC = "ServiceStatus";
	private static final int SERVICE_STATUS_HZ = 1000;
	private ServiceStatusMT serviceStatusMsg;
	 
	public ServiceStatusWriter(AbstractServiceBusConnection asb) {
		
		super(asb, ServiceStatusMT.class, SERVICE_STATUS_TOPIC);
		serviceStatusMsg = new ServiceStatusMT();
		initializeMessageHeaderAndSecurityInfo(serviceStatusMsg);
		populateMessageData(serviceStatusMsg);
		updateServiceState(ServiceStateEnum.INOPERABLE);
		startServiceStatusSendThread();
		//Give the service some time to send out initial messages
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			logger.error("Unable to sleep", e);
		}
	}
	
	/**
	 * Needs to be called to shutdown the service
	 */
	public void shutDownServiceStatusSendThread() {
		
		isRunning.set(false);
		writerStartTime = Instant.now();
		try {
			writer.write(serviceStatusMsg);
		} catch (UCIException e) {
			logger.error("Unable to write message", e);
		}
	}
	
	/**
	 * Updates the ServiceStateEnum 
	 * 
	 * @param serviceStateEnum
	 */
	public void updateServiceState(ServiceStateEnum serviceStateEnum) {
		
		serviceStatusMsg.getMessageData().setServiceState(serviceStateEnum);
	}
	
	/**
	 * Sends out a ServiceStatusMessage at a pre-defined rate,
	 * called by constructor
	 */
	private void startServiceStatusSendThread() {
		
		isRunning.set(true);
		while(isRunning.get()) {
			updateServiceStatusSendTimeAndTimeUp();
			try {
				writer.write(serviceStatusMsg);
				Thread.sleep(SERVICE_STATUS_HZ);
			} catch (UCIException | InterruptedException e) {
				logger.error("Unable to write message", e);
			}
		}
	}	
	
	private void populateMessageData(ServiceStatusMT serviceStatusMt) {
		ServiceStatusMDT serviceMdt = new ServiceStatusMDT();
		ServiceID_Type serviceId = new ServiceID_Type();
		serviceId.setUUID(asb.getMyServiceUUID());
		serviceMdt.setServiceID(serviceId);
		serviceMdt.setTimeUp(Duration.ZERO);
		serviceMdt.setServiceState(ServiceStateEnum.INITIALIZING);
		serviceStatusMt.setMessageData(serviceMdt);
	}
	
	private void updateServiceStatusSendTimeAndTimeUp() {
		Instant now = Instant.now();
		serviceStatusMsg.getMessageHeader().setTimestamp(now);
		Duration timeUp = Duration.between(writerStartTime, now);
		serviceStatusMsg.getMessageData().setTimeUp(timeUp);
	}
}
