package com.ng.oa.monitor.dto;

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
 * Class holds onto the Data Transfer Objects (DTOs) for each message. Most if
 * not all of the information w/in these objects is exposed to the front end for
 * displaying.
 */
public class CurMsgDTO {

	private GhostDetectorCapabilityDTO ghostDetectorCapabilityDTO;
	private GhostDetectorCapabilityStatusDTO ghostDetectorCapabilityStatusDTO;
	private SystemStatusDTO systemStatusDTO;
	private ServiceStatusDTO serviceStatusDTO;
	private SubsystemStatusDTO subsystemStatusDTO;
	private SubsystemStatusDataRequestStatusDTO subsystemStatusDataRequestStatusDTO;
	private ServiceStatusDataRequestStatusDTO serviceStatusDataRequestStatusDTO;
	private GhostDetectorSettingsCommandStatusDTO ghostDetectorSettingsCommandStatusDTO;
	private GhostDetectorActivityDTO ghostDetectorActivityDTO;
	private ProductMetadataDTO productMetadataDTO;
	private ProductLocationDTO productLocationDTO;
	private GhostDetectorCommandStatusDTO ghostDetectorCommandStatusDTO;
	private GhostDetectorCommandDTO ghostDetectorCommandDTO;
	private GhostDetectorSettingsCommandDTO ghostDetectorSettingsCommandDTO;
	private ServiceStatusDataRequestDTO serviceStatusDataRequestDTO;
	private SubsystemStatusDataRequestDTO subsystemStatusDataRequestDTO;

	public CurMsgDTO() {

		ghostDetectorCapabilityDTO = new GhostDetectorCapabilityDTO();
		ghostDetectorCapabilityStatusDTO = new GhostDetectorCapabilityStatusDTO();
		systemStatusDTO = new SystemStatusDTO();
		serviceStatusDTO = new ServiceStatusDTO();
		subsystemStatusDTO = new SubsystemStatusDTO();
		subsystemStatusDataRequestStatusDTO = new SubsystemStatusDataRequestStatusDTO();
		serviceStatusDataRequestStatusDTO = new ServiceStatusDataRequestStatusDTO();
		ghostDetectorSettingsCommandStatusDTO = new GhostDetectorSettingsCommandStatusDTO();
		ghostDetectorActivityDTO = new GhostDetectorActivityDTO();
		productMetadataDTO = new ProductMetadataDTO();
		productLocationDTO = new ProductLocationDTO();
		ghostDetectorCommandStatusDTO = new GhostDetectorCommandStatusDTO();
		ghostDetectorCommandDTO = new GhostDetectorCommandDTO();
		ghostDetectorSettingsCommandDTO = new GhostDetectorSettingsCommandDTO();
		serviceStatusDataRequestDTO = new ServiceStatusDataRequestDTO();
		subsystemStatusDataRequestDTO = new SubsystemStatusDataRequestDTO();
	}

	public GhostDetectorCapabilityDTO getGhostDetectorCapabilityDTO() {
		return ghostDetectorCapabilityDTO;
	}

	public void setGhostDetectorCapabilityDTO(GhostDetectorCapabilityMT msg) {
		ghostDetectorCapabilityDTO.updateDto(msg);
	}

	public GhostDetectorCapabilityStatusDTO getGhostDetectorCapabilityStatusDTO() {
		return ghostDetectorCapabilityStatusDTO;
	}

	public void setGhostDetectorCapabilityStatusDTO(GhostDetectorCapabilityStatusMT msg) {
		ghostDetectorCapabilityStatusDTO.updateDto(msg);
	}

	public SystemStatusDTO getSystemStatusDTO() {
		return systemStatusDTO;
	}

	public void setSystemStatusDTO(SystemStatusMT msg) {
		systemStatusDTO.updateDto(msg);
	}

	public ServiceStatusDTO getServiceStatusDTO() {
		return serviceStatusDTO;
	}

	public void setServiceStatusDTO(ServiceStatusMT msg) {
		serviceStatusDTO.updateDto(msg);
	}

	public SubsystemStatusDTO getSubsystemStatusDTO() {
		return subsystemStatusDTO;
	}

	public void setSubsystemStatusDTO(SubsystemStatusMT msg) {
		subsystemStatusDTO.updateDto(msg);
	}

	public SubsystemStatusDataRequestStatusDTO getSubsystemStatusDataRequestStatusDTO() {
		return subsystemStatusDataRequestStatusDTO;
	}

	public void setSubsystemStatusDataRequestStatusDTO(SubsystemStatusDataRequestStatusMT msg) {
		subsystemStatusDataRequestStatusDTO.updateDto(msg);
	}

	public ServiceStatusDataRequestStatusDTO getServiceStatusDataRequestStatusDTO() {
		return serviceStatusDataRequestStatusDTO;
	}

	public void setServiceStatusDataRequestStatusDTO(ServiceStatusDataRequestStatusMT msg) {
		serviceStatusDataRequestStatusDTO.updateDto(msg);
	}

	public GhostDetectorSettingsCommandStatusDTO getGhostDetectorSettingsCommandStatusDTO() {
		return ghostDetectorSettingsCommandStatusDTO;
	}

	public void setGhostDetectorSettingsCommandStatusDTO(GhostDetectorSettingsCommandStatusMT msg) {
		ghostDetectorSettingsCommandStatusDTO.updateDto(msg);
	}

	public GhostDetectorActivityDTO getGhostDetectorActivityDTO() {
		return ghostDetectorActivityDTO;
	}

	public void setGhostDetectorActivityDTO(GhostDetectorActivityMT msg) {
		ghostDetectorActivityDTO.updateDto(msg);
	}

	public ProductMetadataDTO getProductMetadataDTO() {
		return productMetadataDTO;
	}

	public void setProductMetadataDTO(ProductMetadataMT msg) {
		productMetadataDTO.updateDto(msg);
	}

	public ProductLocationDTO getProductLocationDTO() {
		return productLocationDTO;
	}

	public void setProductLocationDTO(ProductLocationMT msg) {
		productLocationDTO.updateDto(msg);
	}

	public GhostDetectorCommandStatusDTO getGhostDetectorCommandStatusDTO() {
		return ghostDetectorCommandStatusDTO;
	}

	public void setGhostDetectorCommandStatusDTO(GhostDetectorCommandStatusMT msg) {
		ghostDetectorCommandStatusDTO.updateDto(msg);
	}

	public GhostDetectorCommandDTO getGhostDetectorCommandDTO() {
		return ghostDetectorCommandDTO;
	}

	public void setGhostDetectorCommandDTO(GhostDetectorCommandMT msg) {
		ghostDetectorCommandDTO.updateDto(msg);
	}

	public GhostDetectorSettingsCommandDTO getGhostDetectorSettingsCommandDTO() {
		return ghostDetectorSettingsCommandDTO;
	}

	public void setGhostDetectorSettingsCommandDTO(GhostDetectorSettingsCommandMT msg) {
		ghostDetectorSettingsCommandDTO.updateDto(msg);
	}

	public ServiceStatusDataRequestDTO getServiceStatusDataRequestDTO() {
		return serviceStatusDataRequestDTO;
	}

	public void setServiceStatusDataRequestDTO(ServiceStatusDataRequestMT msg) {
		serviceStatusDataRequestDTO.updateDto(msg);
	}

	public SubsystemStatusDataRequestDTO getSubsystemStatusDataRequestDTO() {
		return subsystemStatusDataRequestDTO;
	}

	public void setSubsystemStatusDataRequestDTO(SubsystemStatusDataRequestMT msg) {
		subsystemStatusDataRequestDTO.updateDto(msg);
	}
}
