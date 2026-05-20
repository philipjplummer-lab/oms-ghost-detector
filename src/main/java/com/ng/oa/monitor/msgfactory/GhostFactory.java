package com.ng.oa.monitor.msgfactory;

import com.ng.oa.monitor.state.GhostInfoContainer;

import uci.AbstractServiceBusConnection;
import uci.types.GhostEtherealPlaneType;
import uci.types.GhostMDT;
import uci.types.GhostMT;
import uci.types.ID_Type;
import uci.types.ObjectStateEnum;

/**
 * Factory for generating GhostMT messages
 */
public class GhostFactory extends MsgFactoryBase {

	
	public GhostFactory(AbstractServiceBusConnection asb) {
		super(asb);
	}
	
	/**
	 * Generates a GhostMT message based on the input parameters
	 * 
	 * @param ghostCont
	 * @return
	 */
	public GhostMT generateGhostMT(GhostInfoContainer ghostCont) {
		GhostMT ghostMt = null;
		if (ghostCont.getGhostMsg() == null) {
			ghostMt = initializeGhostMT(ghostCont);
		}
		else {
			ghostMt = updateGhostMT(ghostCont);
		}

		return ghostMt;
	}
	
	private GhostMT initializeGhostMT(GhostInfoContainer ghostCont) {
		GhostMT ghostMt = new GhostMT();
		GhostMDT ghostMdt = new GhostMDT();
		ID_Type ghostId = new ID_Type();
		ghostMt.setObjectState(ObjectStateEnum.NEW);
		ghostId.setUUID(generateRandomUuid());
		ghostId.setDescriptiveLabel(ghostCont.getGhostImageName());
		ghostMdt.setGhostID(ghostId);
		ghostMdt.setFileName(ghostCont.getGhostImageFilePath());
		GhostEtherealPlaneType plain = new GhostEtherealPlaneType();
		plain.setX_GridLocation(ghostCont.getxCord());
		plain.setX_GridLocation(ghostCont.getyCord());
		ghostMdt.setGhostLocation(plain);
		ghostMt.setMessageData(ghostMdt);
		ghostCont.initializeGhostMsg(ghostMt);
		return ghostMt;
	}
	
	public GhostMT updateGhostMT(GhostInfoContainer ghostCont) {
		GhostMT ghostMsg = ghostCont.getGhostMsg();
		ghostMsg.setObjectState(ObjectStateEnum.UPDATED);
		ghostMsg.getMessageData().getGhostLocation().setX_GridLocation(ghostCont.getxCord());
		ghostMsg.getMessageData().getGhostLocation().setY_GridLocation(ghostCont.getyCord());
		return ghostMsg;
	}
}
