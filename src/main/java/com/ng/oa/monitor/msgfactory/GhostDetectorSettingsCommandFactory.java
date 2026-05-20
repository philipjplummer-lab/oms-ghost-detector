package com.ng.oa.monitor.msgfactory;

import java.util.UUID;

import com.ng.oa.monitor.data.PlayerContainer;
import com.ng.oa.monitor.state.GhostImageManager;

import uci.AbstractServiceBusConnection;
import uci.types.CommandID_Type;
import uci.types.CommandStateEnum;
import uci.types.GhostDetectorSettingsCommandMDT;
import uci.types.GhostDetectorSettingsCommandMT;
import uci.types.SubsystemID_Type;

/**
 * Factory for generating GhostDetectorSettingsCommandMT messages
 */
public class GhostDetectorSettingsCommandFactory extends MsgFactoryBase {

	public GhostDetectorSettingsCommandFactory(AbstractServiceBusConnection asb) {
		super(asb);
	}

	/**
	 * Generates a GhostDetectorSettingsCommandMT message based on the input parameters
	 * 
	 * @param playerContainer
	 * @param systemUuid
	 * @return
	 */
	public GhostDetectorSettingsCommandMT generateGhostDetectorSettingsCommandMsg(PlayerContainer playerContainer,
			UUID systemUuid) {
		GhostDetectorSettingsCommandMT ghostDetectorSettingsCommandMt = new GhostDetectorSettingsCommandMT();
		GhostDetectorSettingsCommandMDT ghostDetectorSettingsCommandMdt = new GhostDetectorSettingsCommandMDT();

		ghostDetectorSettingsCommandMdt.setCommandState(CommandStateEnum.NEW);

		CommandID_Type commandId = new CommandID_Type();
		commandId.setUUID(generateRandomUuid());
		ghostDetectorSettingsCommandMdt.setCommandID(commandId);
		
		SubsystemID_Type subsystemID;
		try {
			subsystemID = playerContainer.getPlayerState().getMessages().getSubSystemStatusMT().getMessageData().getSubsystemID();
		}
		catch (NullPointerException e) {
			throw new NullPointerException("No SubsystemStatusMT exists from this player, re-send and try again");
		}
		
		ghostDetectorSettingsCommandMdt.setSubsystemID(subsystemID);
		
		String ghostImageName = GhostImageManager.getInstance().getRandomGhostFileName(systemUuid);
		if (ghostImageName == null) {
			ghostImageName = "ErrorGhost.png";
		}
		
		ghostDetectorSettingsCommandMdt.setFileName(ghostImageName);
		ghostDetectorSettingsCommandMt.setMessageData(ghostDetectorSettingsCommandMdt);
		return ghostDetectorSettingsCommandMt;
	}
}
