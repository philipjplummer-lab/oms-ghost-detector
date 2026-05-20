package com.ng.oa.monitor.state;

/**
* State class associated with each player. The variables in this class
* are pushed/accessed via the front end
*/ 
public class ChallengeThreeStates {

	// This is an active roll up that shows all requirements are being met
	private COLOR_ENUM challengeThreeOverallHealth;
	
	// Player request states - these correspond to requests made by the player, typically used to indicate if our 
	// monitor has sent a particular message to the player or some other action the player has requested from the UI.	
	// Validated in WriterManager
	private COLOR_ENUM playerRequestedCommandPriorityThree;
	private COLOR_ENUM playerRequestedCommandPriorityTwo;
	private COLOR_ENUM playerRequestedSettingsCommand;
	
	// Player progress states - these correspond to messages that our monitor has received from the player's system,
	// or any 'checkpoints' that a player needs to fulfill in order to beat the challenge
	// Validated in CommandStatusProc
	private COLOR_ENUM receivedCommandStatusReceived;
	private COLOR_ENUM receivedCommandStatusMatchesOriginalUUID;
	private COLOR_ENUM rejectCommandStatusReceived;
	private COLOR_ENUM rejectCommandStatusMatchesOriginalUUID;
	private COLOR_ENUM acceptCommandStatusReceived;
	private COLOR_ENUM acceptCommandStatusMatchesOriginalUUID;
	private COLOR_ENUM cancelCommandStatusReceived;
	private COLOR_ENUM cancelCommandStatusMatchesOriginalUUID;
	
	// Validated in SettingsCommandStatusProc
	private COLOR_ENUM receivedSettingsCommandStatusReceived;
	private COLOR_ENUM receivedSettingsCommandStatusMatchesOriginalUUID;
	private COLOR_ENUM acceptedSettingsCommandStatusReceived;
	private COLOR_ENUM acceptedSettingsCommandStatusMatchesOriginalUUID;

	/**
	 * State class associated with each player. The variables in this class
	 * are pushed/accessed via the front end
	 */
	public ChallengeThreeStates() {

		this.challengeThreeOverallHealth = COLOR_ENUM.OFF;
		// GhostDetectorCommandStatus States
		this.playerRequestedCommandPriorityThree = COLOR_ENUM.OFF;
		this.playerRequestedCommandPriorityTwo = COLOR_ENUM.OFF;
		this.receivedCommandStatusReceived = COLOR_ENUM.OFF;
		this.receivedCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		this.rejectCommandStatusReceived = COLOR_ENUM.OFF;
		this.rejectCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		this.acceptCommandStatusReceived = COLOR_ENUM.OFF;
		this.acceptCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		this.cancelCommandStatusReceived = COLOR_ENUM.OFF;
		this.cancelCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		// GhostDetectorSettingsCommandStatus States
		this.playerRequestedSettingsCommand = COLOR_ENUM.OFF;
		this.receivedSettingsCommandStatusReceived = COLOR_ENUM.OFF;
		this.receivedSettingsCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		this.acceptedSettingsCommandStatusReceived = COLOR_ENUM.OFF;
		this.acceptedSettingsCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
	}

	/**
	 * Should be called by processors that deal with messages in
	 * Challenge Three after a message has been processed.
	 */
	public void updateChallengeThreeOverallHealth() {
		if (allStatesAreNormal()){
			challengeThreeOverallHealth = COLOR_ENUM.NORMAL;
		} else if (playerStartedChallengeThree()) {
			challengeThreeOverallHealth = COLOR_ENUM.STANDBY;
		}
		else {
			// Do Nothing
		}
	}
	
	public COLOR_ENUM getReceivedSettingsCommandStatusReceived() {
		return receivedSettingsCommandStatusReceived;
	}

	public void setReceivedSettingsCommandStatusReceived(COLOR_ENUM receivedGhostDetectorSettingsCommandStatus) {
		this.receivedSettingsCommandStatusReceived = receivedGhostDetectorSettingsCommandStatus;
	}

	public COLOR_ENUM getRejectCommandStatusReceived() {
		return rejectCommandStatusReceived;
	}

	public void setRejectCommandStatusReceived(COLOR_ENUM rejectCommandStatusReceived) {
		this.rejectCommandStatusReceived = rejectCommandStatusReceived;
	}

	public COLOR_ENUM getAcceptCommandStatusReceived() {
		return acceptCommandStatusReceived;
	}

	public void setAcceptCommandStatusReceived(COLOR_ENUM acceptCommandStatusReceived) {
		this.acceptCommandStatusReceived = acceptCommandStatusReceived;
	}

	public COLOR_ENUM getCancelCommandStatusReceived() {
		return cancelCommandStatusReceived;
	}

	public void setCancelCommandStatusReceived(COLOR_ENUM cancelCommandStatusReceived) {
		this.cancelCommandStatusReceived = cancelCommandStatusReceived;
	}

	public COLOR_ENUM getChallengeThreeOverallHealth() {
		return challengeThreeOverallHealth;
	}

	public COLOR_ENUM getReceivedCommandStatusReceived() {
		return receivedCommandStatusReceived;
	}

	public void setReceivedCommandStatusReceived(COLOR_ENUM receivedCommandStatusReceived) {
		this.receivedCommandStatusReceived = receivedCommandStatusReceived;
	}

	public COLOR_ENUM getPlayerRequestedCommandPriorityThree() {
		return playerRequestedCommandPriorityThree;
	}

	public void setPlayerRequestedCommandPriorityThree(COLOR_ENUM playerRequestedCommandPriorityThree) {
		this.playerRequestedCommandPriorityThree = playerRequestedCommandPriorityThree;
	}

	public COLOR_ENUM getPlayerRequestedCommandPriorityTwo() {
		return playerRequestedCommandPriorityTwo;
	}

	public void setPlayerRequestedCommandPriorityTwo(COLOR_ENUM playerRequestedCommandPriorityTwo) {
		this.playerRequestedCommandPriorityTwo = playerRequestedCommandPriorityTwo;
	}

	public COLOR_ENUM getPlayerRequestedSettingsCommand() {
		return playerRequestedSettingsCommand;
	}

	public void setPlayerRequestedSettingsCommand(COLOR_ENUM playerRequestedSettingsCommand) {
		this.playerRequestedSettingsCommand = playerRequestedSettingsCommand;
	}

	public COLOR_ENUM getReceivedCommandStatusMatchesOriginalUUID() {
		return receivedCommandStatusMatchesOriginalUUID;
	}

	public void setReceivedCommandStatusMatchesOriginalUUID(COLOR_ENUM receivedCommandStatusMatchesOriginalUUID) {
		this.receivedCommandStatusMatchesOriginalUUID = receivedCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getRejectCommandStatusMatchesOriginalUUID() {
		return rejectCommandStatusMatchesOriginalUUID;
	}

	public void setRejectCommandStatusMatchesOriginalUUID(COLOR_ENUM rejectCommandStatusMatchesOriginalUUID) {
		this.rejectCommandStatusMatchesOriginalUUID = rejectCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getAcceptCommandStatusMatchesOriginalUUID() {
		return acceptCommandStatusMatchesOriginalUUID;
	}

	public void setAcceptCommandStatusMatchesOriginalUUID(COLOR_ENUM acceptCommandStatusMatchesOriginalUUID) {
		this.acceptCommandStatusMatchesOriginalUUID = acceptCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getCancelCommandStatusMatchesOriginalUUID() {
		return cancelCommandStatusMatchesOriginalUUID;
	}

	public void setCancelCommandStatusMatchesOriginalUUID(COLOR_ENUM cancelCommandStatusMatchesOriginalUUID) {
		this.cancelCommandStatusMatchesOriginalUUID = cancelCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getReceivedSettingsCommandStatusMatchesOriginalUUID() {
		return receivedSettingsCommandStatusMatchesOriginalUUID;
	}

	public void setReceivedSettingsCommandStatusMatchesOriginalUUID(COLOR_ENUM settingsCommandStatusMatchesOriginalUUID) {
		this.receivedSettingsCommandStatusMatchesOriginalUUID = settingsCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getAcceptedSettingsCommandStatusReceived() {
		return acceptedSettingsCommandStatusReceived;
	}

	public void setAcceptedSettingsCommandStatusReceived(COLOR_ENUM acceptedSettingsCommandStatusReceived) {
		this.acceptedSettingsCommandStatusReceived = acceptedSettingsCommandStatusReceived;
	}

	public COLOR_ENUM getAcceptedSettingsCommandStatusMatchesOriginalUUID() {
		return acceptedSettingsCommandStatusMatchesOriginalUUID;
	}

	public void setAcceptedSettingsCommandStatusMatchesOriginalUUID(
			COLOR_ENUM acceptedSettingsCommandStatusMatchesOriginalUUID) {
		this.acceptedSettingsCommandStatusMatchesOriginalUUID = acceptedSettingsCommandStatusMatchesOriginalUUID;
	}

	private boolean allStatesAreNormal() {
		if (playerRequestedSettingsCommand == COLOR_ENUM.NORMAL
				&& receivedSettingsCommandStatusReceived == COLOR_ENUM.NORMAL
				&& receivedSettingsCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& acceptedSettingsCommandStatusReceived == COLOR_ENUM.NORMAL
				&& acceptedSettingsCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& playerRequestedCommandPriorityThree == COLOR_ENUM.NORMAL
				&& playerRequestedCommandPriorityTwo == COLOR_ENUM.NORMAL
				&& receivedCommandStatusReceived == COLOR_ENUM.NORMAL
				&& receivedCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& rejectCommandStatusReceived == COLOR_ENUM.NORMAL
				&& rejectCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& acceptCommandStatusReceived == COLOR_ENUM.NORMAL
				&& acceptCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& cancelCommandStatusReceived == COLOR_ENUM.NORMAL
				&& cancelCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL) {
			return true;
		}
		return false;
	}
	
	private boolean playerStartedChallengeThree() {
		if (playerRequestedSettingsCommand != COLOR_ENUM.OFF || receivedSettingsCommandStatusReceived != COLOR_ENUM.OFF
				|| receivedSettingsCommandStatusMatchesOriginalUUID != COLOR_ENUM.OFF
				|| acceptedSettingsCommandStatusReceived != COLOR_ENUM.OFF
				|| acceptedSettingsCommandStatusMatchesOriginalUUID != COLOR_ENUM.OFF
				|| playerRequestedCommandPriorityThree != COLOR_ENUM.OFF
				|| playerRequestedCommandPriorityTwo != COLOR_ENUM.OFF
				|| receivedCommandStatusReceived != COLOR_ENUM.OFF
				|| receivedCommandStatusMatchesOriginalUUID != COLOR_ENUM.OFF
				|| rejectCommandStatusReceived != COLOR_ENUM.OFF
				|| rejectCommandStatusMatchesOriginalUUID != COLOR_ENUM.OFF
				|| acceptCommandStatusReceived != COLOR_ENUM.OFF
				|| acceptCommandStatusMatchesOriginalUUID != COLOR_ENUM.OFF
				|| cancelCommandStatusReceived != COLOR_ENUM.OFF
				|| cancelCommandStatusMatchesOriginalUUID != COLOR_ENUM.OFF) {
			return true;
		}
		return false;
	}
}
