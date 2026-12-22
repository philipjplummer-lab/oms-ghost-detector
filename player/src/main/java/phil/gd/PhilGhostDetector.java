package phil.gd;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

// If any of these fail to resolve, copy the import from BaseWriter.java (step 7)
import uci.AbstractServiceBusConnection;
import uci.AbstractServiceBusConnectionFactory;
import uci.MessageWriter;
import uci.UCIException;
import uci.service.AbstractServiceBusConnectionFactoryLoader;
import uci.types.*;

public class PhilGhostDetector {

    // Must match the name in CALConfig.xml (step 12)
    static final String SERVICE_NAME = "Phil GhostDetector";

    private final AbstractServiceBusConnection asb;
    private final MessageWriter<SystemStatusMT> systemWriter;
    private final MessageWriter<SubsystemStatusMT> subsystemWriter;
    private final MessageWriter<ServiceStatusMT> serviceWriter;
    private final MessageWriter<GhostDetectorCapabilityMT> capabilityWriter;
    private final MessageWriter<GhostDetectorCapabilityStatusMT> capabilityStatusWriter;
    private final CapabilityID_Type capabilityId;   // made once, reused in every message
    private final Instant start = Instant.now();

    @SuppressWarnings("unchecked")
    public PhilGhostDetector() throws UCIException {
        AbstractServiceBusConnectionFactory factory =
            AbstractServiceBusConnectionFactoryLoader.getAbstractServiceBusConnectionFactory();
        asb = factory.createAbstractServiceBusConnection(SERVICE_NAME);

        // Topic strings from step 6
        systemWriter    = (MessageWriter<SystemStatusMT>)    asb.createWriter("SystemStatus",    SystemStatusMT.class);
        subsystemWriter = (MessageWriter<SubsystemStatusMT>) asb.createWriter("SubsystemStatus", SubsystemStatusMT.class);
        serviceWriter   = (MessageWriter<ServiceStatusMT>)   asb.createWriter("ServiceStatus",   ServiceStatusMT.class);
        capabilityWriter = (MessageWriter<GhostDetectorCapabilityMT>) asb.createWriter("GhostDetectorCapability", GhostDetectorCapabilityMT.class);
        capabilityStatusWriter = (MessageWriter<GhostDetectorCapabilityStatusMT>) asb.createWriter("GhostDetectorCapabilityStatus", GhostDetectorCapabilityStatusMT.class);
        
        capabilityId = new CapabilityID_Type();
        capabilityId.setUUID(asb.generateUUID());      // the Monitor uses this same call
        capabilityId.setDescriptiveLabel("Phil PKE Meter");
    }

    // ---- IDs: the same UUIDs in every message, each with a DescriptiveLabel ----
    private SystemID_Type systemId() {
        SystemID_Type id = new SystemID_Type();
        id.setUUID(asb.getMySystemUUID());
        id.setDescriptiveLabel(asb.getMySystemLabel());
        return id;
    }

    private ServiceID_Type serviceId() {
        ServiceID_Type id = new ServiceID_Type();
        id.setUUID(asb.getMyServiceUUID());
        id.setDescriptiveLabel(SERVICE_NAME);
        return id;
    }

    private SubsystemID_Type subsystemId() {
        SubsystemID_Type id = new SubsystemID_Type();
        id.setUUID(asb.getMySubSystemUUID());   // confirm the name in step 9
        id.setDescriptiveLabel("Phil GhostDetector Subsystem");
        return id;
    }

    // ---- Header and security, copied from the Monitor's BaseWriter ----
    private HeaderType header() {
        HeaderType h = new HeaderType();
        h.setSystemID(systemId());
        h.setServiceID(serviceId());
        h.setTimestamp(Instant.now());
        h.setSchemaVersion("002.5.0");
        h.setMode(MessageModeEnum.EXERCISE);
        return h;
    }

    private SecurityInformationType security() {
        SecurityInformationType s = new SecurityInformationType();
        s.setClassification(ClassificationEnum.U);
        s.getOwnerProducer().add(new OwnerProducerChoiceType());
        s.getOwnerProducer().get(0).chooseGovernmentIdentifier(OwnerProducerEnum.USA);
        return s;
    }

    private void sendCapability() {
        try {
            GhostDetectorCapabilityType c = new GhostDetectorCapabilityType();
            c.setCapabilityID(capabilityId);
            c.setCapabilityType(GhostDetectorCapabilityEnum.PSYCHOKINETIC_ENERGY_METER);
            c.getAcceptedInterface().add(CapabilityControlInterfacesEnum.CAPABILITY_COMMAND); // value from step 6/7

            GhostDetectorCapabilityOptionsType opts = new GhostDetectorCapabilityOptionsType();
            opts.setInterruptOtherActivities(false);
            c.setCapabilityOptions(opts);

            GhostDetectorCapabilityMDT data = new GhostDetectorCapabilityMDT();
            // if step 5 showed setters on CapabilityBaseType, fill them here
            data.getCapability().add(c);

            GhostDetectorCapabilityMT msg = new GhostDetectorCapabilityMT();
            msg.setMessageHeader(header());
            msg.setSecurityInformation(security());
            msg.setMessageData(data);
            capabilityWriter.write(msg);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---- One tick: send all three messages ----
    private void sendAll() {
        // Catch everything: one uncaught exception would silently stop the timer
        try {
            SystemStatusMT sys = new SystemStatusMT();
            sys.setMessageHeader(header());
            sys.setSecurityInformation(security());
            SystemStatusMDT sysData = new SystemStatusMDT();
            sysData.setSystemID(systemId());
            sysData.setSystemState(SystemStateEnum.OPERATIONAL);
            sys.setMessageData(sysData);
            systemWriter.write(sys);

            SubsystemStatusMT sub = new SubsystemStatusMT();
            sub.setMessageHeader(header());
            sub.setSecurityInformation(security());
            SubsystemStatusMDT subData = new SubsystemStatusMDT();
            subData.setSubsystemID(subsystemId());
            subData.setSubsystemState(SubsystemStateEnum.OPERATE);  // confirm in step 9
            sub.setMessageData(subData);
            subsystemWriter.write(sub);

            ServiceStatusMT svc = new ServiceStatusMT();
            svc.setMessageHeader(header());
            svc.setSecurityInformation(security());

            ServiceStatusMDT svcData = new ServiceStatusMDT();
            svcData.setServiceID(serviceId());
            svcData.setServiceState(ServiceStateEnum.NORMAL);
            svcData.setTimeUp(Duration.between(start, Instant.now()));
            svc.setMessageData(svcData);
            serviceWriter.write(svc);

            CapabilityStatusType cs = new CapabilityStatusType();
            cs.setCapabilityID(capabilityId);                         // must match the Capability's ID
            cs.setAvailability(AvailabilityEnum.AVAILABLE); // enum class name from step 6

            GhostDetectorCapabilityStatusMDT csData = new GhostDetectorCapabilityStatusMDT();
            csData.getCapabilityStatus().add(cs);
            GhostDetectorCapabilityStatusMT csMsg = new GhostDetectorCapabilityStatusMT();
            csMsg.setMessageHeader(header());
            csMsg.setSecurityInformation(security());
            csMsg.setMessageData(csData);
            capabilityStatusWriter.write(csMsg);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        PhilGhostDetector gd = new PhilGhostDetector();

        // Fixed-rate timer: holds 1000 ms better than Thread.sleep in a loop
        ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor();
        timer.scheduleAtFixedRate(gd::sendCapability, 0, 10, TimeUnit.SECONDS);
        timer.scheduleAtFixedRate(gd::sendAll, 200, 1000, TimeUnit.MILLISECONDS);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            timer.shutdown();
            try { gd.asb.shutdown(); } catch (Exception ignored) { }
        }));
        System.out.println("Phil GhostDetector running. Ctrl+C to stop.");
    }
}
