package com.ng.oa.monitor.writers;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.Monitor;

import uci.AbstractServiceBusConnection;
import uci.MessageWriter;
import uci.UCIException;
import uci.types.ClassificationEnum;
import uci.types.HeaderType;
import uci.types.MessageModeEnum;
import uci.types.MessageType;
import uci.types.OwnerProducerChoiceType;
import uci.types.OwnerProducerEnum;
import uci.types.SecurityInformationType;
import uci.types.ServiceID_Type;
import uci.types.SystemID_Type;

/**
 * Base class used to create OMS/UCI message writers.
 */
public abstract class BaseWriter<T extends MessageType> {

	protected AbstractServiceBusConnection asb;
	protected MessageWriter<T> writer;
	protected Logger logger;
	/**
	 * The class associated with the message e.x. ServiceStatusMT
	 */
	protected Class<T> msgType;
	protected AtomicBoolean isRunning;
	protected Instant writerStartTime;
	
	/**
	 * Constructor to create a OMS/UCI writer
	 * 
	 * @param asb
	 * @param msgType
	 * @param topic
	 */
	public BaseWriter(AbstractServiceBusConnection asb, Class<T> msgType, String topic) {
		logger = LogManager.getLogger(msgType.toString() + "-Writer");
		this.msgType = msgType; 
		this.asb = asb;
		isRunning = new AtomicBoolean();
		writerStartTime = Instant.now();
		try {
			this.writer = (MessageWriter<T>) asb.createWriter(topic, msgType);
		} catch (UCIException e) {
			logger.error("Unable to create writer for: " + msgType.toString(), e);
		}
	}
	
	/**
	 * Shutdown the writer gracefully
	 */
	protected void shutdown() {
		try {
			writer.close();
		} catch (UCIException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Note this function WILL inject the System/Service information into the
	 * message header and set the SecurityInfo portion of the message
	 * @param msg
	 */
	protected void write(T msg) {
		try {
			initializeMessageHeaderAndSecurityInfo(msg);
			this.writer.write(msg);
		} catch (UCIException e) {
			logger.error("Unable to write : " + msgType.toString());
		}
	}
	
	/**
	 * This function will populate the message Header and SecurityInfo
	 * @param msgType
	 */
	public void initializeMessageHeaderAndSecurityInfo(MessageType msgType) {
		populateMessageHeader(msgType);
		populateSecurityInfo(msgType);
	}

	private void populateMessageHeader(MessageType msg) {
		HeaderType header = new HeaderType();
		ServiceID_Type serviceId = new ServiceID_Type();
		header.setServiceID(serviceId);
		header.getServiceID().setUUID(asb.getMyServiceUUID());
		header.getServiceID().setDescriptiveLabel(Monitor.MONITOR_SERVICE_NAME);
		SystemID_Type systemId = new SystemID_Type();
		systemId.setUUID(asb.getMySystemUUID());
		systemId.setDescriptiveLabel(asb.getMySystemLabel());
		header.setSystemID(systemId);
		header.setTimestamp(Instant.now());
		header.setSchemaVersion("002.5.0");
		header.setMode(MessageModeEnum.EXERCISE);
		msg.setMessageHeader(header);
	}

	private void populateSecurityInfo(MessageType msg) {
		SecurityInformationType securityInfo = new SecurityInformationType();
		securityInfo.setClassification(ClassificationEnum.U);
		securityInfo.getOwnerProducer().add(new OwnerProducerChoiceType());
		securityInfo.getOwnerProducer().get(0).chooseGovernmentIdentifier(OwnerProducerEnum.USA);
		msg.setSecurityInformation(securityInfo);
	}
}
