package com.ng.oa.monitor.state;

/**
* State class associated with each player. The variables in this class
* are pushed/accessed via the front end
*/ 
public class ChallengeFourStates {

	// This is an active roll up that shows all requirements are being met
	private COLOR_ENUM overallHealth;
	
	// Player request states - these correspond to requests made by the player, typically used to indicate if our 
	// monitor has sent a particular message to the player or some other action the player has requested from the UI.
	// Validated in WriterManager
	private COLOR_ENUM playerRequestedCommandPriorityOne;
	private COLOR_ENUM playerRequestedSettingsCommand;
	
	// Player progress states - these correspond to messages that our monitor has received from the player's system,
	// or any 'checkpoints' that a player needs to fulfill in order to beat the challenge
	
	// Validated in SettingsCommandStatusProc
	private COLOR_ENUM receivedReceivedGhostDetectorSettingsCommandStatus;
	private COLOR_ENUM receivedSettingsCommandStatusMatchesOriginalUUID;
	private COLOR_ENUM receivedAcceptedGhostDetectorSettingsCommandStatus;
	private COLOR_ENUM acceptedSettingsCommandStatusMatchesOriginalUUID;
	
	// Validated in CommandStatusProc
	private COLOR_ENUM receivedReceivedGhostDetectorCommandStatus;
	private COLOR_ENUM receivedCommandStatusMatchesOriginalUUID;
	private COLOR_ENUM receivedAcceptedGhostDetectorCommandStatus;
	private COLOR_ENUM acceptedCommandStatusMatchesOriginalUUID;
	
	// Validated in ActivtyStatusProc
	private COLOR_ENUM receivedActiveGhostDetectorActivityStatus;
	private COLOR_ENUM activeActivityStatusReferencedInCommandStatus; //RE-validate in commandStatusProc
	private COLOR_ENUM activeActivityStatusComesFromCorrectSubsystem;
	private COLOR_ENUM activeActivityStatusComesFromCorrectCapability; 
	
	// Validated in ProductLocationProc
	private COLOR_ENUM receivedProductLocation;
	private COLOR_ENUM productLocationReferencesMonitorSystemID;
	
	// Validated in ProductMetadataProc
	private COLOR_ENUM receivedProductMetadata; 
	private COLOR_ENUM productMetadataReferencedInProductLocation; //RE-validate in productLocationProc
	private COLOR_ENUM productMetadataFileNameMatchesAssignedFileName;
	
	// Validated in ActivityStatusProc
	private COLOR_ENUM receivedCompletedGhostDetectorActivityStatus; 
	private COLOR_ENUM completedActivityStatusReferencedInCommandStatus; //RE-validate in commandStatusProc
	private COLOR_ENUM completedActivityStatusComesFromCorrectSubsystem;
	private COLOR_ENUM completedActivityStatusComesFromCorrectCapability;
	
	public ChallengeFourStates() {
		initialize();
	}
	
	public void updateOverallHealth() {
		if (statesAreAllNormal()){
			overallHealth = COLOR_ENUM.NORMAL;
		} else if (playerStartedChallenge()) {
			overallHealth = COLOR_ENUM.STANDBY;
		} 
	}

	public COLOR_ENUM getOverallHealth() {
		return overallHealth;
	}

	public COLOR_ENUM getPlayerRequestedSettingsCommand() {
		return playerRequestedSettingsCommand;
	}

	public void setPlayerRequestedSettingsCommand(COLOR_ENUM playerRequestedSettingsCommand) {
		this.initialize();
		this.playerRequestedSettingsCommand = playerRequestedSettingsCommand;
	}

	public COLOR_ENUM getReceivedGhostDetectorSettingsCommandStatus() {
		return receivedAcceptedGhostDetectorSettingsCommandStatus;
	}

	public void setReceivedGhostDetectorSettingsCommandStatus(COLOR_ENUM receivedGhostDetectorSettingsCommandStatus) {
		this.receivedAcceptedGhostDetectorSettingsCommandStatus = receivedGhostDetectorSettingsCommandStatus;
	}

	public COLOR_ENUM getSettingsCommandStatusMatchesOriginalUUID() {
		return acceptedSettingsCommandStatusMatchesOriginalUUID;
	}

	public void setSettingsCommandStatusMatchesOriginalUUID(COLOR_ENUM settingsCommandStatusMatchesOriginalUUID) {
		this.acceptedSettingsCommandStatusMatchesOriginalUUID = settingsCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getPlayerRequestedCommandPriorityOne() {
		return playerRequestedCommandPriorityOne;
	}

	public void setPlayerRequestedCommandPriorityOne(COLOR_ENUM playerRequestedCommandPriorityOne) {
		this.playerRequestedCommandPriorityOne = playerRequestedCommandPriorityOne;
	}

	public COLOR_ENUM getReceivedAcceptedGhostDetectorCommandStatus() {
		return receivedAcceptedGhostDetectorCommandStatus;
	}

	public void setReceivedAcceptedGhostDetectorCommandStatus(COLOR_ENUM receivedGhostDetectorCommandStatus) {
		this.receivedAcceptedGhostDetectorCommandStatus = receivedGhostDetectorCommandStatus;
	}

	public COLOR_ENUM getAcceptedCommandStatusMatchesOriginalUUID() {
		return acceptedCommandStatusMatchesOriginalUUID;
	}

	public void setAcceptedCommandStatusMatchesOriginalUUID(COLOR_ENUM commandStatusMatchesOriginalUUID) {
		this.acceptedCommandStatusMatchesOriginalUUID = commandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getReceivedActiveGhostDetectorActivityStatus() {
		return receivedActiveGhostDetectorActivityStatus;
	}

	public void setReceivedActiveGhostDetectorActivityStatus(COLOR_ENUM receivedActiveGhostDetectorActivityStatus) {
		this.receivedActiveGhostDetectorActivityStatus = receivedActiveGhostDetectorActivityStatus;
	}

	public COLOR_ENUM getActiveActivityStatusReferencedInCommandStatus() {
		return activeActivityStatusReferencedInCommandStatus;
	}

	public void setActiveActivityStatusReferencedInCommandStatus(COLOR_ENUM activeActivityStatusReferencedInCommandStatus) {
		this.activeActivityStatusReferencedInCommandStatus = activeActivityStatusReferencedInCommandStatus;
	}

	public COLOR_ENUM getReceivedProductLocation() {
		return receivedProductLocation;
	}

	public void setReceivedProductLocation(COLOR_ENUM receivedProductLocation) {
		this.receivedProductLocation = receivedProductLocation;
	}

	public COLOR_ENUM getProductLocationReferencesMonitorSystemID() {
		return productLocationReferencesMonitorSystemID;
	}

	public void setProductLocationReferencesMonitorSystemID(COLOR_ENUM productLocationReferencesMonitorSystemID) {
		this.productLocationReferencesMonitorSystemID = productLocationReferencesMonitorSystemID;
	}

	public COLOR_ENUM getReceivedProductMetadata() {
		return receivedProductMetadata;
	}

	public void setReceivedProductMetadata(COLOR_ENUM receivedProductMetadata) {
		this.receivedProductMetadata = receivedProductMetadata;
	}

	public COLOR_ENUM getProductMetadataReferencedInProductLocation() {
		return productMetadataReferencedInProductLocation;
	}

	public void setProductMetadataReferencedInProductLocation(COLOR_ENUM productMetadataReferencedInProductLocation) {
		this.productMetadataReferencedInProductLocation = productMetadataReferencedInProductLocation;
	}

	public COLOR_ENUM getProductMetadataFileNameMatchesAssignedFileName() {
		return productMetadataFileNameMatchesAssignedFileName;
	}

	public void setProductMetadataFileNameMatchesAssignedFileName(
			COLOR_ENUM productMetadataFileNameMatchesAssignedFileName) {
		this.productMetadataFileNameMatchesAssignedFileName = productMetadataFileNameMatchesAssignedFileName;
	}

	public COLOR_ENUM getReceivedCompletedGhostDetectorActivityStatus() {
		return receivedCompletedGhostDetectorActivityStatus;
	}

	public void setReceivedCompletedGhostDetectorActivityStatus(COLOR_ENUM receivedCompletedGhostDetectorActivityStatus) {
		this.receivedCompletedGhostDetectorActivityStatus = receivedCompletedGhostDetectorActivityStatus;
	}

	public COLOR_ENUM getCompletedActivityStatusReferencedInCommandStatus() {
		return completedActivityStatusReferencedInCommandStatus;
	}

	public void setCompletedActivityStatusReferencedInCommandStatus(
			COLOR_ENUM completedActivityStatusReferencedInCommandStatus) {
		this.completedActivityStatusReferencedInCommandStatus = completedActivityStatusReferencedInCommandStatus;
	}

	public COLOR_ENUM getActiveActivityStatusComesFromCorrectCapability() {
		return activeActivityStatusComesFromCorrectCapability;
	}

	public void setActiveActivityStatusComesFromCorrectCapability(
			COLOR_ENUM activeActivityStatusComesFromCorrectCapability) {
		this.activeActivityStatusComesFromCorrectCapability = activeActivityStatusComesFromCorrectCapability;
	}

	public COLOR_ENUM getCompletedActivityStatusComesFromCorrectCapability() {
		return completedActivityStatusComesFromCorrectCapability;
	}

	public void setCompletedActivityStatusComesFromCorrectCapability(
			COLOR_ENUM completedActivityStatusComesFromCorrectCapability) {
		this.completedActivityStatusComesFromCorrectCapability = completedActivityStatusComesFromCorrectCapability;
	}

	public COLOR_ENUM getActiveActivityStatusComesFromCorrectSubsystem() {
		return activeActivityStatusComesFromCorrectSubsystem;
	}

	public void setActiveActivityStatusComesFromCorrectSubsystem(COLOR_ENUM activeActivityStatusComesFromCorrectSubsystem) {
		this.activeActivityStatusComesFromCorrectSubsystem = activeActivityStatusComesFromCorrectSubsystem;
	}

	public COLOR_ENUM getCompletedActivityStatusComesFromCorrectSubsystem() {
		return completedActivityStatusComesFromCorrectSubsystem;
	}

	public void setCompletedActivityStatusComesFromCorrectSubsystem(
			COLOR_ENUM completedActivityStatusComesFromCorrectSubsystem) {
		this.completedActivityStatusComesFromCorrectSubsystem = completedActivityStatusComesFromCorrectSubsystem;
	}

	public COLOR_ENUM getReceivedReceivedGhostDetectorSettingsCommandStatus() {
		return receivedReceivedGhostDetectorSettingsCommandStatus;
	}

	public void setReceivedReceivedGhostDetectorSettingsCommandStatus(
			COLOR_ENUM receivedReceivedGhostDetectorSettingsCommandStatus) {
		this.receivedReceivedGhostDetectorSettingsCommandStatus = receivedReceivedGhostDetectorSettingsCommandStatus;
	}

	public COLOR_ENUM getReceivedSettingsCommandStatusMatchesOriginalUUID() {
		return receivedSettingsCommandStatusMatchesOriginalUUID;
	}

	public void setReceivedSettingsCommandStatusMatchesOriginalUUID(
			COLOR_ENUM receivedSettingsCommandStatusMatchesOriginalUUID) {
		this.receivedSettingsCommandStatusMatchesOriginalUUID = receivedSettingsCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getReceivedAcceptedGhostDetectorSettingsCommandStatus() {
		return receivedAcceptedGhostDetectorSettingsCommandStatus;
	}

	public void setReceivedAcceptedGhostDetectorSettingsCommandStatus(
			COLOR_ENUM receivedAcceptedGhostDetectorSettingsCommandStatus) {
		this.receivedAcceptedGhostDetectorSettingsCommandStatus = receivedAcceptedGhostDetectorSettingsCommandStatus;
	}

	public COLOR_ENUM getAcceptedSettingsCommandStatusMatchesOriginalUUID() {
		return acceptedSettingsCommandStatusMatchesOriginalUUID;
	}

	public void setAcceptedSettingsCommandStatusMatchesOriginalUUID(
			COLOR_ENUM acceptedSettingsCommandStatusMatchesOriginalUUID) {
		this.acceptedSettingsCommandStatusMatchesOriginalUUID = acceptedSettingsCommandStatusMatchesOriginalUUID;
	}

	public COLOR_ENUM getReceivedReceivedGhostDetectorCommandStatus() {
		return receivedReceivedGhostDetectorCommandStatus;
	}

	public void setReceivedReceivedGhostDetectorCommandStatus(COLOR_ENUM receivedReceivedGhostDetectorCommandStatus) {
		this.receivedReceivedGhostDetectorCommandStatus = receivedReceivedGhostDetectorCommandStatus;
	}

	public COLOR_ENUM getReceivedCommandStatusMatchesOriginalUUID() {
		return receivedCommandStatusMatchesOriginalUUID;
	}

	public void setReceivedCommandStatusMatchesOriginalUUID(COLOR_ENUM receivedCommandStatusMatchesOriginalUUID) {
		this.receivedCommandStatusMatchesOriginalUUID = receivedCommandStatusMatchesOriginalUUID;
	}

	private boolean statesAreAllNormal() {

		if (playerRequestedSettingsCommand == COLOR_ENUM.NORMAL
				&& playerRequestedCommandPriorityOne == COLOR_ENUM.NORMAL
				&& receivedReceivedGhostDetectorSettingsCommandStatus == COLOR_ENUM.NORMAL
				&& receivedSettingsCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& receivedAcceptedGhostDetectorSettingsCommandStatus == COLOR_ENUM.NORMAL
				&& acceptedSettingsCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& receivedReceivedGhostDetectorCommandStatus == COLOR_ENUM.NORMAL
				&& receivedCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& receivedAcceptedGhostDetectorCommandStatus == COLOR_ENUM.NORMAL
				&& acceptedCommandStatusMatchesOriginalUUID == COLOR_ENUM.NORMAL
				&& receivedActiveGhostDetectorActivityStatus == COLOR_ENUM.NORMAL
				&& activeActivityStatusReferencedInCommandStatus == COLOR_ENUM.NORMAL
				&& activeActivityStatusComesFromCorrectSubsystem == COLOR_ENUM.NORMAL
				&& activeActivityStatusComesFromCorrectCapability == COLOR_ENUM.NORMAL
				&& receivedProductLocation == COLOR_ENUM.NORMAL
				&& productLocationReferencesMonitorSystemID == COLOR_ENUM.NORMAL
				&& receivedProductMetadata == COLOR_ENUM.NORMAL
				&& productMetadataReferencedInProductLocation == COLOR_ENUM.NORMAL
				&& productMetadataFileNameMatchesAssignedFileName == COLOR_ENUM.NORMAL
				&& receivedCompletedGhostDetectorActivityStatus == COLOR_ENUM.NORMAL
				&& completedActivityStatusReferencedInCommandStatus == COLOR_ENUM.NORMAL
				&& completedActivityStatusComesFromCorrectSubsystem == COLOR_ENUM.NORMAL
				&& completedActivityStatusComesFromCorrectCapability == COLOR_ENUM.NORMAL) {
			return true;
		}
		return false;
	}
	
	private boolean playerStartedChallenge() {
		if(playerRequestedSettingsCommand != COLOR_ENUM.NORMAL
				|| playerRequestedCommandPriorityOne != COLOR_ENUM.NORMAL
				|| receivedReceivedGhostDetectorSettingsCommandStatus != COLOR_ENUM.NORMAL
				|| receivedSettingsCommandStatusMatchesOriginalUUID != COLOR_ENUM.NORMAL
				|| receivedAcceptedGhostDetectorSettingsCommandStatus != COLOR_ENUM.NORMAL
				|| acceptedSettingsCommandStatusMatchesOriginalUUID != COLOR_ENUM.NORMAL
				|| receivedReceivedGhostDetectorCommandStatus != COLOR_ENUM.NORMAL
				|| receivedCommandStatusMatchesOriginalUUID != COLOR_ENUM.NORMAL
				|| receivedAcceptedGhostDetectorCommandStatus != COLOR_ENUM.NORMAL
				|| acceptedCommandStatusMatchesOriginalUUID != COLOR_ENUM.NORMAL
				|| receivedActiveGhostDetectorActivityStatus != COLOR_ENUM.NORMAL
				|| activeActivityStatusReferencedInCommandStatus != COLOR_ENUM.NORMAL
				|| activeActivityStatusComesFromCorrectSubsystem != COLOR_ENUM.NORMAL
				|| activeActivityStatusComesFromCorrectCapability != COLOR_ENUM.NORMAL
				|| receivedProductLocation != COLOR_ENUM.NORMAL
				|| productLocationReferencesMonitorSystemID != COLOR_ENUM.NORMAL
				|| receivedProductMetadata != COLOR_ENUM.NORMAL
				|| productMetadataReferencedInProductLocation != COLOR_ENUM.NORMAL
				|| productMetadataFileNameMatchesAssignedFileName != COLOR_ENUM.NORMAL
				|| receivedCompletedGhostDetectorActivityStatus != COLOR_ENUM.NORMAL
				|| completedActivityStatusReferencedInCommandStatus != COLOR_ENUM.NORMAL
				|| completedActivityStatusComesFromCorrectSubsystem != COLOR_ENUM.NORMAL
				|| completedActivityStatusComesFromCorrectCapability != COLOR_ENUM.NORMAL) {
			return true;
		}
		return false;
	}
	
	private void initialize() {
		overallHealth = COLOR_ENUM.OFF;
		
		playerRequestedSettingsCommand = COLOR_ENUM.OFF;
		playerRequestedCommandPriorityOne = COLOR_ENUM.OFF;
		
		receivedReceivedGhostDetectorSettingsCommandStatus = COLOR_ENUM.OFF;
		receivedSettingsCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		receivedAcceptedGhostDetectorSettingsCommandStatus = COLOR_ENUM.OFF;
		acceptedSettingsCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		
		receivedReceivedGhostDetectorCommandStatus = COLOR_ENUM.OFF;
		receivedCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		receivedAcceptedGhostDetectorCommandStatus = COLOR_ENUM.OFF;
		acceptedCommandStatusMatchesOriginalUUID = COLOR_ENUM.OFF;
		
		receivedActiveGhostDetectorActivityStatus = COLOR_ENUM.OFF;
		activeActivityStatusReferencedInCommandStatus = COLOR_ENUM.OFF;
		activeActivityStatusComesFromCorrectSubsystem = COLOR_ENUM.OFF;
		activeActivityStatusComesFromCorrectCapability = COLOR_ENUM.OFF;
		
		receivedProductLocation = COLOR_ENUM.OFF;
		productLocationReferencesMonitorSystemID = COLOR_ENUM.OFF;
		
		receivedProductMetadata = COLOR_ENUM.OFF;
		productMetadataReferencedInProductLocation = COLOR_ENUM.OFF;
		productMetadataFileNameMatchesAssignedFileName = COLOR_ENUM.OFF;
		
		receivedCompletedGhostDetectorActivityStatus = COLOR_ENUM.OFF;
		completedActivityStatusReferencedInCommandStatus = COLOR_ENUM.OFF;
		completedActivityStatusComesFromCorrectSubsystem = COLOR_ENUM.OFF;
		completedActivityStatusComesFromCorrectCapability = COLOR_ENUM.OFF;
	}
}
