package com.ng.oa.monitor.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ng.oa.monitor.dto.CurMsgDTO;

import uci.types.SystemID_Type;

/**
 * METHODS IN THIS CLASS MUST USE SYNCHRONIZED TO MAINTAIN
 * THREAD SAFE OPERATIONS.
 */
public class PlayerStates {

	protected Logger logger;
	private SystemID_Type playerSysId;
	private ChallengeOneStates challengeOneState;
	private ChallengeTwoStates challengeTwoState;
	private ChallengeThreeStates challengeThreeState;
	private ChallengeFourStates challengeFourState;
	private CurMsgDTO curMsgDTO;
	@JsonIgnore
	private Messages messages;
	
	public PlayerStates(SystemID_Type playerSysId) {
		logger = LogManager.getLogger(this.getClass() + playerSysId.getDescriptiveLabel());
		this.setPlayerSysId(playerSysId);
		this.challengeOneState = new ChallengeOneStates(); 
		this.challengeTwoState = new ChallengeTwoStates(); 
		this.challengeThreeState = new ChallengeThreeStates();
		this.challengeFourState = new ChallengeFourStates();
		this.curMsgDTO = new CurMsgDTO();
		this.messages = new Messages(curMsgDTO);
	}

	public ChallengeOneStates getChallengeOneState() {
		return challengeOneState;
	}

	public ChallengeTwoStates getChallengeTwoState() {
		return challengeTwoState;
	}
	
	public ChallengeThreeStates getChallengeThreeState() {
		return challengeThreeState;
	}

	public ChallengeFourStates getChallengeFourState() {
		return challengeFourState;
	}
	
	public Messages getMessages() {
		return messages;
	}
	
	public void setPlayerSysId(SystemID_Type playerSysId) {
		this.playerSysId = playerSysId;
	}

	public CurMsgDTO getCurMsgDTO() {
		return curMsgDTO;
	}
}
