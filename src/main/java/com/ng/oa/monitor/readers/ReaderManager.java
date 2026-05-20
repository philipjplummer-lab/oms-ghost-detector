package com.ng.oa.monitor.readers;

import uci.AbstractServiceBusConnection;

/**
 * This class manages all the readers.
 */
public class ReaderManager {

	private ServiceStatusReader serviceStatusReader;
	private SystemStatusReader systemStatusReader;
	private SubsystemStatusReader subSystemStatusReader;
	private ServiceStatusDataRequestStatusReader serviceStatusDataRequestStatus;
	private SubsystemStatusDataRequestStatusReader subsystemStatusDataRequestStatus;
	private GhostDetectorCapabilityReader ghostDetectorCapabilityReader;
	private GhostDetectorCapabilityStatusReader ghostDetectorCapabilityStatusReader;
	private GhostDetectorCommandStatusReader ghostDetectorCommandStatusReader;
	private GhostDetectorSettingsCommandReader ghostDetectorSettingsCommandReader;
	private GhostDetectorActivityReader ghostDetectorActivityReader;
	private ProductMetadataReader productMetadataReader;
	private ProductLocationReader productLocationReader;

	public ReaderManager(AbstractServiceBusConnection asb) {
		createReaders(asb);
	}

	/**
	 * Shut down all the readers gracefully
	 */
	public void shutdownReaders() {
		serviceStatusReader.shutdown();
		systemStatusReader.shutdown();
		subSystemStatusReader.shutdown();
		serviceStatusDataRequestStatus.shutdown();
		subsystemStatusDataRequestStatus.shutdown();
		ghostDetectorCapabilityReader.shutdown();
		ghostDetectorCapabilityStatusReader.shutdown();
		ghostDetectorCommandStatusReader.shutdown();
		ghostDetectorSettingsCommandReader.shutdown();
		ghostDetectorActivityReader.shutdown();
		productMetadataReader.shutdown();
		productLocationReader.shutdown();
	}

	/**
	 * Create all the readers
	 * @param asb
	 */
	private void createReaders(AbstractServiceBusConnection asb) {
		serviceStatusReader = new ServiceStatusReader(asb);
		systemStatusReader = new SystemStatusReader(asb);
		subSystemStatusReader = new SubsystemStatusReader(asb);
		serviceStatusDataRequestStatus = new ServiceStatusDataRequestStatusReader(asb);
		subsystemStatusDataRequestStatus = new SubsystemStatusDataRequestStatusReader(asb);
		ghostDetectorCapabilityReader = new GhostDetectorCapabilityReader(asb);
		ghostDetectorCapabilityStatusReader = new GhostDetectorCapabilityStatusReader(asb);
		ghostDetectorCommandStatusReader = new GhostDetectorCommandStatusReader(asb);
		ghostDetectorSettingsCommandReader = new GhostDetectorSettingsCommandReader(asb);
		ghostDetectorActivityReader = new GhostDetectorActivityReader(asb);
		productMetadataReader = new ProductMetadataReader(asb);
		productLocationReader = new ProductLocationReader(asb);
	}
}
