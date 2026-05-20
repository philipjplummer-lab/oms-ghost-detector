package com.ng.oa.monitor.dto;

import java.util.UUID;

import uci.types.ProductLocationMT;

public class ProductLocationDTO extends DTOBase<ProductLocationMT> {

	private UUID referencedProductMetadataUUID;
	private UUID locatedOnSystemUUID;

	@Override
	public void updateDto(ProductLocationMT msg) throws NullPointerException {

		updateLastReceivedTime();
		referencedProductMetadataUUID = msg.getMessageData().getProductMetadataID().getUUID();
		locatedOnSystemUUID = msg.getMessageData().getLocationAndStatus().get(0).getLocation().asSystem().getSystemID()
				.getUUID();
	}

	public UUID getReferencedProductMetadataUUID() {
		return referencedProductMetadataUUID;
	}

	public void setReferencedProductMetadataUUID(UUID referencedProductMetadataUUID) {
		this.referencedProductMetadataUUID = referencedProductMetadataUUID;
	}

	public UUID getLocatedOnSystemUUID() {
		return locatedOnSystemUUID;
	}

	public void setLocatedOnSystemUUID(UUID locatedOnSystemUUID) {
		this.locatedOnSystemUUID = locatedOnSystemUUID;
	}
}
