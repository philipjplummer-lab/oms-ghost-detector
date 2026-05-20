package com.ng.oa.monitor.state;

import com.ng.oa.monitor.dto.CurMsgDTO;

import uci.types.GhostDetectorActivityMT;
import uci.types.GhostDetectorCapabilityMT;
import uci.types.GhostDetectorCapabilityStatusMT;
import uci.types.GhostDetectorCommandMT;
import uci.types.GhostDetectorCommandStatusMT;
import uci.types.GhostDetectorSettingsCommandMT;
import uci.types.GhostDetectorSettingsCommandStatusMT;
import uci.types.ProductLocationMT;
import uci.types.ProductMetadataMT;
import uci.types.ServiceStatusDataRequestMT;
import uci.types.ServiceStatusDataRequestStatusMT;
import uci.types.ServiceStatusMT;
import uci.types.SubsystemStatusDataRequestMT;
import uci.types.SubsystemStatusDataRequestStatusMT;
import uci.types.SubsystemStatusMT;
import uci.types.SystemStatusMT;

/**
 * Class is a container class for keeping track of messages associated with a
 * player
 */
public class Messages {
	
	private ServiceStatusMT serviceStatusMT;
	private SystemStatusMT systemStatusMT;
	private SubsystemStatusMT subSystemStatusMT;
	private ServiceStatusDataRequestMT serviceStatusDataRequestMT;
	private ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatusMT;
	private SubsystemStatusDataRequestMT subsystemStatusDataRequestMT;
	private SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatusMT;
	private GhostDetectorCapabilityMT ghostDetectorCapabilityMT;
	private GhostDetectorCapabilityStatusMT ghostDetectorCapabilityStatusMT;
	private GhostDetectorCommandMT ghostDetectorCommandMT;
	private GhostDetectorCommandStatusMT ghostDetectorCommandStatusMT;
	private GhostDetectorActivityMT ghostDetectorActivityMT;
	private ProductLocationMT productLocationMT;
	private ProductMetadataMT productMetadataMT;
	private GhostDetectorSettingsCommandMT ghostDetectorSettingsCommandMT;
	private GhostDetectorSettingsCommandStatusMT ghostDetectorSettingsCommandStatusMT;
	private CurMsgDTO curMsgDTO;
	
	public Messages(CurMsgDTO curMsgDTO) {
		this.curMsgDTO = curMsgDTO;
	}
	
	public synchronized ServiceStatusMT getServiceStatusMT() {
		return serviceStatusMT;
	}

	public synchronized void setServiceStatusMT(ServiceStatusMT serviceStatusMT) {
		this.serviceStatusMT = serviceStatusMT;
		curMsgDTO.setServiceStatusDTO(serviceStatusMT);
	}

	public synchronized SystemStatusMT getSystemStatusMT() {
		return systemStatusMT;
	}

	public synchronized void setSystemStatusMT(SystemStatusMT systemStatusMT) {
		this.systemStatusMT = systemStatusMT;
		curMsgDTO.setSystemStatusDTO(systemStatusMT);
	}

	public synchronized SubsystemStatusMT getSubSystemStatusMT() {
		return subSystemStatusMT;
	}

	public synchronized void setSubSystemStatusMT(SubsystemStatusMT subSystemStatusMT) {
		this.subSystemStatusMT = subSystemStatusMT;
		curMsgDTO.setSubsystemStatusDTO(subSystemStatusMT);
	}

	public synchronized ServiceStatusDataRequestMT getServiceStatusDataRequestMT() {
		return serviceStatusDataRequestMT;
	}

	public synchronized void setServiceStatusDataRequestMT(ServiceStatusDataRequestMT serviceStatusDataRequestMT) {
		this.serviceStatusDataRequestMT = serviceStatusDataRequestMT;
		curMsgDTO.setServiceStatusDataRequestDTO(serviceStatusDataRequestMT);
	}

	public synchronized ServiceStatusDataRequestStatusMT getServiceStatusDataRequestStatus() {
		return serviceStatusDataRequestStatusMT;
	}

	public synchronized void setServiceStatusDataRequestStatusMT(
			ServiceStatusDataRequestStatusMT serviceStatusDataRequestStatus) {
		this.serviceStatusDataRequestStatusMT = serviceStatusDataRequestStatus;
		curMsgDTO.setServiceStatusDataRequestStatusDTO(serviceStatusDataRequestStatus);
	}

	public synchronized SubsystemStatusDataRequestMT getSubsystemStatusDataRequestMT() {
		return subsystemStatusDataRequestMT;
	}

	public synchronized void setSubsystemStatusDataRequestMT(
			SubsystemStatusDataRequestMT subsystemStatusDataRequestMT) {
		this.subsystemStatusDataRequestMT = subsystemStatusDataRequestMT;
		curMsgDTO.setSubsystemStatusDataRequestDTO(subsystemStatusDataRequestMT);
	}

	public synchronized SubsystemStatusDataRequestStatusMT getSubsystemStatusDataRequestStatusMT() {
		return subsystemStatusDataRequestStatusMT;
	}

	public synchronized void setSubsystemStatusDataRequestStatusMT(
			SubsystemStatusDataRequestStatusMT subsystemStatusDataRequestStatusMT) {
		this.subsystemStatusDataRequestStatusMT = subsystemStatusDataRequestStatusMT;
		curMsgDTO.setSubsystemStatusDataRequestStatusDTO(subsystemStatusDataRequestStatusMT);
	}

	public GhostDetectorCapabilityMT getGhostDetectorCapabilityMT() {
		return ghostDetectorCapabilityMT;
	}

	public void setGhostDetectorCapabilityMT(GhostDetectorCapabilityMT ghostDetectorCapabilityMT) {
		this.ghostDetectorCapabilityMT = ghostDetectorCapabilityMT;
		curMsgDTO.setGhostDetectorCapabilityDTO(ghostDetectorCapabilityMT);
	}

	public GhostDetectorCapabilityStatusMT getGhostDetectorCapabilityStatusMT() {
		return ghostDetectorCapabilityStatusMT;
	}

	public void setGhostDetectorCapabilityStatusMT(GhostDetectorCapabilityStatusMT ghostDetectorCapabilityStatusMT) {
		this.ghostDetectorCapabilityStatusMT = ghostDetectorCapabilityStatusMT;
		curMsgDTO.setGhostDetectorCapabilityStatusDTO(ghostDetectorCapabilityStatusMT);
	}

	public GhostDetectorCommandMT getGhostDetectorCommandMT() {
		return ghostDetectorCommandMT;
	}

	public void setGhostDetectorCommandMT(GhostDetectorCommandMT ghostDetectorCommandMT) {
		this.ghostDetectorCommandMT = ghostDetectorCommandMT;
		curMsgDTO.setGhostDetectorCommandDTO(ghostDetectorCommandMT);
	}

	public GhostDetectorCommandStatusMT getGhostDetectorCommandStatusMT() {
		return ghostDetectorCommandStatusMT;
	}

	public void setGhostDetectorCommandStatusMT(GhostDetectorCommandStatusMT ghostDetectorCommandStatusMT) {
		this.ghostDetectorCommandStatusMT = ghostDetectorCommandStatusMT;
		curMsgDTO.setGhostDetectorCommandStatusDTO(ghostDetectorCommandStatusMT);
	}

	public ServiceStatusDataRequestStatusMT getServiceStatusDataRequestStatusMT() {
		return serviceStatusDataRequestStatusMT;
	}

	public GhostDetectorActivityMT getGhostDetectorActivityMT() {
		return ghostDetectorActivityMT;
	}

	public void setGhostDetectorActivityMT(GhostDetectorActivityMT ghostDetectorActivityMT) {
		this.ghostDetectorActivityMT = ghostDetectorActivityMT;
		curMsgDTO.setGhostDetectorActivityDTO(ghostDetectorActivityMT);
	}

	public ProductLocationMT getProductLocationMT() {
		return productLocationMT;
	}

	public void setProductLocationMT(ProductLocationMT productLocationMT) {
		this.productLocationMT = productLocationMT;
		curMsgDTO.setProductLocationDTO(productLocationMT);
	}

	public ProductMetadataMT getProductMetadataMT() {
		return productMetadataMT;
	}

	public void setProductMetadataMT(ProductMetadataMT productMetadataMT) {
		this.productMetadataMT = productMetadataMT;
		curMsgDTO.setProductMetadataDTO(productMetadataMT);
	}

	public GhostDetectorSettingsCommandMT getGhostDetectorSettingsCommandMT() {
		return ghostDetectorSettingsCommandMT;
	}

	public void setGhostDetectorSettingsCommandMT(GhostDetectorSettingsCommandMT ghostDetectorSettingsCommandMT) {
		this.ghostDetectorSettingsCommandMT = ghostDetectorSettingsCommandMT;
		curMsgDTO.setGhostDetectorSettingsCommandDTO(ghostDetectorSettingsCommandMT);
	}

	public GhostDetectorSettingsCommandStatusMT getGhostDetectorSettingsCommandStatusMT() {
		return ghostDetectorSettingsCommandStatusMT;
	}

	public void setGhostDetectorSettingsCommandStatusMT(
			GhostDetectorSettingsCommandStatusMT ghostDetectorSettingsCommandStatusMT) {
		this.ghostDetectorSettingsCommandStatusMT = ghostDetectorSettingsCommandStatusMT;
		curMsgDTO.setGhostDetectorSettingsCommandStatusDTO(ghostDetectorSettingsCommandStatusMT);
	}
}
