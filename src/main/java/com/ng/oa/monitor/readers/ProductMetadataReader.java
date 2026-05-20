package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.ProductMetadataMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for ProductMetadataMT messages
 */
public class ProductMetadataReader extends BaseReader<ProductMetadataMT> implements MessageListener<ProductMetadataMT> {

	private static final String PRODUCT_METADATA_TOPIC = "ProductMetadata";

	public ProductMetadataReader(AbstractServiceBusConnection asb) {
		super(asb, ProductMetadataMT.class, PRODUCT_METADATA_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(ProductMetadataMT msg) throws UCIException {
		
		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace(
					"Received ProductMetadataMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processProductMetadata(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + PRODUCT_METADATA_TOPIC + "message", e.getMessage());
		}
	}
}
