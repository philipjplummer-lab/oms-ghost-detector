package com.ng.oa.monitor.state;

import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.annotation.JsonIgnore;

import uci.types.GhostMT;

/**
 * Container class for storing information regarding
 * a particular ghost.
 */
public class GhostInfoContainer {

	private String ghostImageName;
	private final ArrayList<String> capturedBySystem = new ArrayList<>();
	private final String ghostImageFileName;
	private int xCord;
	private int yCord;
	private Logger logger;
	@JsonIgnore
	private GhostMT ghostMsg;;

	
	public GhostInfoContainer(String imageName) {
		logger = LogManager.getLogger(imageName);
		this.ghostImageName = imageName.split("\\.")[0];
		this.ghostImageFileName = imageName;
		this.xCord = -1;
		this.yCord = -1;
	}
	
	public void addCapturedBySystem(String sysDescriptiveLbl) {
		capturedBySystem.add(sysDescriptiveLbl);
	}

	public String getGhostImageName() {
		return ghostImageName;
	}

	public void setGhostImageName(String ghostImageName) {
		this.ghostImageName = ghostImageName;
	}
	
	public void updateCordinates(int x, int y) {
		this.xCord = x;
		this.yCord = y;
	}

	public int getxCord() {
		return xCord;
	}

	public int getyCord() {
		return yCord;
	}
	
	public void initializeGhostMsg(GhostMT ghostMsg) {
		this.ghostMsg = ghostMsg;
	}

	public GhostMT getGhostMsg() {
		return ghostMsg;
	}

	public String getGhostImageFilePath() {
		return ghostImageFileName;
	}
	
	public ArrayList<String> getCapturedBySystem() {
		return capturedBySystem;
	}
	
	public void clearCapturedBySystem() {
		capturedBySystem.clear();
	}
}
