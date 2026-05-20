package com.ng.oa.monitor;

import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ng.oa.monitor.readers.ReaderManager;
import com.ng.oa.monitor.state.GhostImageManager;
import com.ng.oa.monitor.writers.WriterManager;

import uci.AbstractServiceBusConnection;
import uci.AbstractServiceBusConnectionFactory;
import uci.UCIException;
import uci.service.AbstractServiceBusConnectionFactoryLoader;

/**
 * Entry Point for the OMS/UCI facting side of GhostDetector
 */
public class Monitor {

	/**
	 * The name of the service, must be conained in CAL configuration file
	 */
	public static final String MONITOR_SERVICE_NAME = "GhostDetector Monitor";
	private static AbstractServiceBusConnection asb;
	private WriterManager writerManager;
	private ReaderManager readerManager;
	protected Logger logger;
	
	public Monitor(ArrayList<String> ghostDetectorImagesFileArray) {
		logger = LogManager.getLogger(this.getClass());
		startUpAsb();
		writerManager = new WriterManager(asb);
		readerManager = new ReaderManager(asb);
		GhostImageManager.getInstance().initialize(ghostDetectorImagesFileArray);
	}
	
	/**
	 * Shutdown the OMS/UCI API gracefully
	 */
	public void shutdown () {
		try {
			readerManager.shutdownReaders();
			writerManager.shutdownWriters();
			asb.shutdown();
		} catch (UCIException e) {
			logger.error("Unable to shutdown ASB gracefully", e);			
			e.printStackTrace();
		}
	}
	
	/**
	 * Helper method to start up the ASB
	 */
	private void startUpAsb() {
		try {
			AbstractServiceBusConnectionFactory asbFactory = AbstractServiceBusConnectionFactoryLoader
					.getAbstractServiceBusConnectionFactory();
			asb = asbFactory.createAbstractServiceBusConnection(MONITOR_SERVICE_NAME);
		} catch (UCIException e) {
			logger.error("Unable to instantiate ASB", e);
		}
	}

	/**
	 * Getter to pass the writer manager to the spring-boot
	 * side of the application
	 * @return
	 */
	public WriterManager getWriterManager() {
		return writerManager;
	}
}
