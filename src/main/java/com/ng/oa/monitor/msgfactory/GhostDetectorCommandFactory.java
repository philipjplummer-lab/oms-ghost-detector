package com.ng.oa.monitor.msgfactory;

import java.util.UUID;

import com.ng.oa.monitor.data.PlayerContainer;

import uci.AbstractServiceBusConnection;
import uci.types.CapabilityCommandRankingType;
import uci.types.CommandID_Type;
import uci.types.CommandStateEnum;
import uci.types.ComparableRankingType;
import uci.types.GhostDetectorCapabilityCommandType;
import uci.types.GhostDetectorCommandMDT;
import uci.types.GhostDetectorCommandMT;
import uci.types.GhostDetectorCommandType;

/**
 * Factory for generating GhostDetectorCommandMT messages
 */
public class GhostDetectorCommandFactory extends MsgFactoryBase {

	public GhostDetectorCommandFactory(AbstractServiceBusConnection asb) {
		super(asb);
	}
	
	/**
	 * Generates a GhostDetectorCommandMT message based on the input parameters
	 * @param playerContainer
	 * @param systemUuid
	 * @param state
	 * @param priorityAndPrecedence
	 * @return
	 */
	public GhostDetectorCommandMT generateGhostDetectorCommandMsg(PlayerContainer playerContainer, UUID systemUuid,
			CommandStateEnum state, int priorityAndPrecedence) {
		GhostDetectorCommandMT ghostDetectorCommandMt = new GhostDetectorCommandMT();
		GhostDetectorCommandMDT ghostDetectorCommandMdt = new GhostDetectorCommandMDT();
		GhostDetectorCommandType ghostDetectorCommandType = new GhostDetectorCommandType();
		GhostDetectorCapabilityCommandType ghostDetectorCapeCommandType = new GhostDetectorCapabilityCommandType();

		// Create and set the command type
		CommandID_Type commandId = new CommandID_Type();
		try {
			commandId.setUUID(genCmdUUID(playerContainer, systemUuid, state));
			commandId.setDescriptiveLabel("Command from Monitor");
			ghostDetectorCapeCommandType.setCommandID(commandId);
			// Set the Command State
			ghostDetectorCapeCommandType.setCommandState(state);
			ghostDetectorCapeCommandType.setCapabilityID(playerContainer.getPlayerState().getMessages()
					.getGhostDetectorCapabilityMT().getMessageData().getCapability().get(0).getCapabilityID());
		}
		catch(NullPointerException e) {
			throw new NullPointerException("The Monitor does not have a CapabilityMT associated with your service\n"
					+ "Please resend your CapabilityMT to the monitor and try again.");
		}
		//Set priority and precedence
		ComparableRankingType compRank = new ComparableRankingType();
		compRank.setPriority(priorityAndPrecedence);
		compRank.setPrecedenceWithinPriority(priorityAndPrecedence);
		CapabilityCommandRankingType capeCmdRankingType = new CapabilityCommandRankingType();
		capeCmdRankingType.setRank(compRank);
		
		ghostDetectorCapeCommandType.setRanking(capeCmdRankingType);
		ghostDetectorCommandType.chooseCapability(ghostDetectorCapeCommandType);
		ghostDetectorCommandMdt.addCommand(ghostDetectorCommandType);
		ghostDetectorCommandMt.setMessageData(ghostDetectorCommandMdt);
		return ghostDetectorCommandMt;
	}
	
	/**
	 * Getter for the UUID of the GhostDetectorCommandMT
	 * @param playerContainer
	 * @param systemUuid
	 * @param state
	 * @return
	 */
	private UUID genCmdUUID(PlayerContainer playerContainer, UUID systemUuid, CommandStateEnum state) {
		
		UUID uuid;
		if(state == CommandStateEnum.CANCEL || state == CommandStateEnum.UPDATE) {
			uuid = playerContainer.getPlayerState().getMessages().getGhostDetectorCommandMT().getMessageData()
					.getCommand().get(0).asCapability().getCommandID().getUUID();
		} else {	
			uuid = generateRandomUuid();
		}
		return uuid;
	}
}
