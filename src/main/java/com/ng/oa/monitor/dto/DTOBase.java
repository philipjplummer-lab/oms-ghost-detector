package com.ng.oa.monitor.dto;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.ng.oa.monitor.state.COLOR_ENUM;

/**
 * Base class for Data Transfer Objects (DTOs)
 * Contains information pertaining to 
 */
public abstract class DTOBase<T> {

	private String lastProcessed = "None";
	private COLOR_ENUM processed = COLOR_ENUM.OFF;
	
	public abstract void updateDto(T msgType);
	
	/**
	 * Used for messages that are sent from the monitor
	 */
	protected void updateLastSentTime() {
		LocalTime now = LocalTime.now();
		String formattedTime = "Sent - " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		lastProcessed = formattedTime;
		processed = COLOR_ENUM.NORMAL;
	}
	
	/**
	 * Used for messages that are recieved by the monitor
	 */
	protected void updateLastReceivedTime() {
		LocalTime now = LocalTime.now();
		String formattedTime = "Received - " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		lastProcessed = formattedTime;
		processed = COLOR_ENUM.NORMAL;
	}

	/**
	 * Getter for time of a message was last processed
	 * @return
	 */
	public String getLastProcessed() {
		return lastProcessed;
	}
	
	/**
	 * Getter for the status of the last processed states
	 * @return
	 */
	public COLOR_ENUM getProcessed() {
		return processed;
	}
}
