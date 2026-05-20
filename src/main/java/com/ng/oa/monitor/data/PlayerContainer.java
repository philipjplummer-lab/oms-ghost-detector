package com.ng.oa.monitor.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ng.oa.monitor.processors.MsgProcManager;
import com.ng.oa.monitor.state.PlayerStates;

import uci.types.SystemID_Type;

/**
 * A new player container is created for each new player, where a new player
 * is signified by a new unique SystemID in a message header. The annotations
 * map the bean to JSON data or hide it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PlayerContainer {
	@JsonProperty("playerSysId")
	private SystemID_Type playerSysId;
	@JsonProperty("playerState")
	private PlayerStates playerState;
	@JsonIgnore
	private MsgProcManager msgProcManager;

	public PlayerContainer(SystemID_Type playerSysId) {
		this.playerSysId = playerSysId;
		playerState = new PlayerStates(playerSysId);
		msgProcManager = new MsgProcManager(playerSysId, playerState);
	}

	public SystemID_Type getPlayerSysId() {
		return playerSysId;
	}

	public synchronized MsgProcManager getMsgProcManager() {
		return msgProcManager;
	}

	public synchronized PlayerStates getPlayerState() {
		return playerState;
	}
}
