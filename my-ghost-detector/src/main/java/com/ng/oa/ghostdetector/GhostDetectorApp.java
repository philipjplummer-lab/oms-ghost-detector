package com.ng.oa.ghostdetector;

import uci.AbstractServiceBusConnection;
import uci.AbstractServiceBusConnectionFactory;
import uci.UCIException;
import uci.service.AbstractServiceBusConnectionFactoryLoader;

public class GhostDetectorApp {

    // Must match <Service id="..."> in your CALConfig.xml
    private static final String SERVICE_NAME = "PHIL GHOST SERVICE 1";

    public static void main(String[] args) throws UCIException {
        AbstractServiceBusConnectionFactory factory =

AbstractServiceBusConnectionFactoryLoader.getAbstractServiceBusConnectionFactory();
        AbstractServiceBusConnection asb =
factory.createAbstractServiceBusConnection(SERVICE_NAME);

        System.out.println("System:    " + asb.getMySystemLabel() + " / " +
asb.getMySystemUUID());
        System.out.println("Subsystem: " + asb.getMySubSystemUUID());
        System.out.println("Service:   " + asb.getMyServiceUUID());

        // TODO Step 2: create a writer on "ServiceStatus" and send one message
        // TODO Step 3: add SubsystemStatus and SystemStatus writers
        // TODO Step 4: send all three every 1000 ms with a ScheduledExecutorService
        // TODO Step 5: add a shutdown hook that closes the writers and calls asb.shutdown()

        asb.shutdown();
    }
}