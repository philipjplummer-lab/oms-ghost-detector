package com.ng.oa.monitor.readers;

import org.apache.logging.log4j.LogManager;

import uci.AbstractServiceBusConnection;
import uci.MessageListener;
import uci.UCIException;
import uci.types.ProductLocationMT;
import uci.types.SystemID_Type;

/**
 * Reads and calls processing methods for ProductLocationMT messages
 */
public class ProductLocationReader extends BaseReader<ProductLocationMT> implements MessageListener<ProductLocationMT> {

	private static final String PRODUCT_LOCATION_TOPIC = "ProductLocation";

	public ProductLocationReader(AbstractServiceBusConnection asb) {
		super(asb, ProductLocationMT.class, PRODUCT_LOCATION_TOPIC);
		logger = LogManager.getLogger(this.getClass());
		try {
			reader.addListener(this);
		} catch (UCIException e) {
			logger.error("Unable to add listener to reader", e);
		}
	}

	@Override
	public void handleMessage(ProductLocationMT msg) throws UCIException {

		try {
			if (messageIsFromOurSystem(msg)) {
				return;
			}
			SystemID_Type sysId = extractSystemId(msg);
			logger.trace(
					"Received ProductMetadataMT message from other system: " + sysId.getDescriptiveLabel());
			getMsgProcManager(sysId).processProductLocation(msg);
		}
		catch (Exception e) {
			logger.error("Unable to process " + PRODUCT_LOCATION_TOPIC + "message", e.getMessage());
		}
	}
}
