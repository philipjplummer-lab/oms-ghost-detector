package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.ProductMetadataMT;

public class ProductMetadataDTO extends DTOBase<ProductMetadataMT> {

	private String ghostImageName = "";
	private UUID metadataUUID;

	@Override
	public void updateDto(ProductMetadataMT msg) {
		setGhostImageName(msg.getMessageData().getFileName());
		metadataUUID = msg.getMessageData().getProductMetadataID().getUUID(); 
		updateLastReceivedTime();
	}

	public String getGhostImageName() {
		return ghostImageName;
	}

	public void setGhostImageName(String ghostImageName) {
		this.ghostImageName = ghostImageName;
	}
	
	public UUID getMetadataUUID() {
		return metadataUUID;
	}
}
