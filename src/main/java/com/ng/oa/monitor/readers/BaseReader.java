package com.ng.oa.monitor.readers;

import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.data.PlayerContainerManager;
import com.ng.oa.monitor.processors.MsgProcManager;

import uci.AbstractServiceBusConnection;
import uci.MessageReader;
import uci.UCIException;
import uci.types.MessageType;
import uci.types.ServiceID_Type;
import uci.types.SystemID_Type;

/**
 * Base class used to create OMS/UCI mess readers.
 * The concrete class will implement the listener/callback
 * 
 * @param <T> MessageType
 */
public abstract class BaseReader<T extends MessageType>{

	private PlayerContainerManager playerContMan;
	protected Logger logger;
	protected MessageReader<T> reader;
	protected UUID monitorSysId;
	
	/**
	 * Constructor for OMS/UCI writers
	 * @param asb
	 * @param msgType type of message example ServiceStatusMT.class
	 * @param topic topic to listen on
	 */
	public BaseReader(AbstractServiceBusConnection asb, Class<T> msgType, String topic) {
		logger = LogManager.getLogger(this.getClass());
		playerContMan = PlayerContainerManager.getInstance();
		try {
			this.reader = (MessageReader<T>) asb.createReader(topic, msgType);
		} catch (UCIException e) {
			logger.error("Unable to create reader for : " + topic, e);
		}
		monitorSysId = asb.getMySystemUUID();
	}
	
	/**
	 * Shut down the reader gracefully
	 */
	protected void shutdown() {
		try {
			reader.close();
		} catch (UCIException e) {
			e.printStackTrace();
		};
	}
	
	/**
	 * Helper function to check if the message is from our system
	 * @param msg
	 * @return
	 * @throws UCIException bubble up any UCIException
	 */
	protected boolean messageIsFromOurSystem(MessageType msg) throws UCIException {
		if (monitorSysId.equals(extractSystemIdUuid(msg))) {
			return true;
		}
		return false;
	}
	
	/**
	 * Helper function to extract the SystemID from the header of the message.
	 * Logs en error if the message is missing the SystemID or Header
	 * @param msg
	 * @return
	 * @throws UCIException Throws exception if message is missing SystemID or Header
	 */
	protected SystemID_Type extractSystemId(MessageType msg) throws UCIException {
		try {
			return msg.getMessageHeader().getSystemID();
		}
		catch (NullPointerException e) {
			logger.error("Player is missing SystemID in thier message header, unable to add them to player state.");
			throw new UCIException ("Message has missing SystemID in message header, unable to add player to Monitor", e);
		}
	}
	
	/**
	 * Helper function to extract the UUID from the SystemID in the Header of the message.
	 * @param msg
	 * @return
	 * @throws UCIException Throws exception if message is missing UUID, SystemID or Header
	 */
	protected UUID extractSystemIdUuid(MessageType msg) throws UCIException {
		try {
			return msg.getMessageHeader().getSystemID().getUUID();
		}
		catch (NullPointerException e) {
			logger.error("Player is missing SystemID in thier message header, unable to add them to player state.");
			throw new UCIException ("Message has missing SystemID in message header, unable to add player to Monitor", e);
		}
	}
	
	/**
	 * Helper function to extract the ServiceID from the Header of the message.
	 * @param msg
	 * @return
	 * @throws UCIException Throws exception if message is missing ServiceID or Header
	 */
	protected ServiceID_Type extractServiceInfo(MessageType msg) throws UCIException {
		try {
			return msg.getMessageHeader().getServiceID();
		}
		catch (NullPointerException e) {
			logger.error("Player is missing ServiceID in thier message header, unable to add them to player state.");
			throw new UCIException ("Message has missing ServiceID in message header, unable to add player to Monitor", e);
		}
	}
	
	/**
	 * Helper function to get the MessageProcessManager for the given SystemID
	 * @param sysIdType
	 * @return
	 * @throws UCIException Throws exception if the SystemID or its descriptive label or UUID is null
	 */
	protected synchronized MsgProcManager getMsgProcManager(SystemID_Type sysIdType) throws UCIException {
		if (sysIdType == null) {
			logger.error("SystemID is null in message! Unable to process or get MessageProcessManager");
			throw new UCIException ("Message has missing SystemID in message header, unable to add player to Monitor");
		}
		else if (sysIdType.getDescriptiveLabel() == null || sysIdType.getDescriptiveLabel().isEmpty()) {
			logger.error("System: " + sysIdType.getUUID() + " does not have a Descriptive Label in Message Header's SystemID!\n"
					+"This is used by the monitor to display names. Please update and try again.");
			throw new UCIException ("Message has missing Descriptive Label in SystemID w/in message header, unable to process message.");
		}
		return playerContMan.getMsgProcManager(sysIdType);
	}
}
