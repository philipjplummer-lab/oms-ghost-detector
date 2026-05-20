window.onload = initializePage;
var selectedNode;

async function initializePage() {
    
    document.getElementById("cal-config-example").textContent = calConfigExample;

    document.getElementById("tree-root").addEventListener("ruxtreenodeselected", (event) => {

        if(event.target.hasAttribute("data-labelOnly")){

            event.target.setSelected(false);
            
            if(event.target.hasAttribute("expanded")){
                event.target.setExpanded(false);
            } else {
                event.target.setExpanded(true);
            }

        } else {
            
            if (selectedNode && selectedNode !== event.target){
                selectedNode.setSelected(false);
            }

            selectedNode = event.target;

            document.getElementById("message-container-header").textContent = event.target.textContent;
            document.getElementById("message-example").textContent = messageCollection[event.target.getAttribute("data-msg")];

        }

    });
    
}

//Sample CAL Config for players to copy. Defined in JS to preserve formatting.
const calConfigExample = 
 `<CALConfig xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:noNamespaceSchemaLocation="CALConfig.xsd">

  <UUIDGeneratorType>
    <RandomUUIDGenerator/>
  </UUIDGeneratorType>
  
  <UUIDGenerationNamespace>
    <Name>OAMO Starter Kit CAL Version 3 UUID Name Internal</Name>
    <ID>00000000-0000-0000-0000-000000000000</ID>
  </UUIDGenerationNamespace>
  
  <!-- This should be a unique name of your choice, to help you identify your system in the system table -->
  <SystemLabel>[INSERT_YOUR_UNIQUE_SYSTEM_NAME]</SystemLabel>
  <SystemUUID>
    <UUIDName>[INSERT_YOUR_UNIQUE_SYSTEM_NAME]</UUIDName>
  </SystemUUID>
  
  <DefaultQoS/>

  <Connections>
    <Connection>
      <Name>default</Name>
      <Type>uci.types.MessageType</Type>
      <URL>failover://tcp://localhost:61615</URL>
    </Connection>
  </Connections>

  <Services>
    <!-- This should be a unique name of your choice, to help you identify your system in the system table -->
    <Service id="[INSERT_YOUR_UNIQUE_SERVICE_NAME]">
      <ServiceUUID>
        <UUIDName>[INSERT_YOUR_UNIQUE_SERVICE_NAME]</UUIDName>
      </ServiceUUID>
      <SubSystemUUID>
        <UUIDName>[INSERT_YOUR_UNIQUE_SUBSYSTEM_NAME]</UUIDName>
      </SubSystemUUID>
      <Topics>
        <DefaultConnection>default</DefaultConnection>
      </Topics>
    </Service>
    <!-- If using GRID tool as a message viewer -->
    <Service id="Grid Transport Plugin">
      <ServiceUUID>
    	  <UUIDName>GRID Service</UUIDName>
   	  </ServiceUUID>
      <SubSystemUUID>
        <UUIDName>GRID Subsystem</UUIDName>
      </SubSystemUUID>   	  
      <Topics>
        <DefaultConnection>default</DefaultConnection>
      </Topics>
    </Service>     
  </Services>

</CALConfig>`;

//Sample UCI Messages for players to reference. Defined in JS to preserve formatting.
const messageCollection = {

    //=======================================================SAMPLE PLAYER MESSAGES=============================================

    //Challenge one player messages
    systemStatusExample: 
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <SystemStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:07:20.368Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>ISR Platform</DescriptiveLabel>
                </SystemID>
                <SystemState>OPERATIONAL</SystemState>
                <Source>ACTUAL</Source>
                <Communications>
                    <MissionCommunicationsState>ACTIVE</MissionCommunicationsState>
                </Communications>
            </MessageData>
        </SystemStatus>`,

    subsystemStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <SubsystemStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:08:16.4Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <SubsystemID>
                    <UUID>3516628E66F63ECAA32B5121DFA14E46</UUID>
                    <DescriptiveLabel>Ghost Detector Subsystem</DescriptiveLabel>
                </SubsystemID>
                <SubsystemState>OPERATE</SubsystemState>
                <About>
                    <Model>Ghost Detector 3000 Pro</Model>
                </About>
            </MessageData>
        </SubsystemStatus>`,

    serviceStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <ServiceStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:08:32.883Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
                <TimeUp>PT4524.216S</TimeUp>
                <ServiceState>NORMAL</ServiceState>
            </MessageData>
        </ServiceStatus>`,

    subsystemStatusDataRequestStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <SubsystemStatusDataRequestStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:09:19.924Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <RequestID>
                    <UUID>EABE30C50FDE4E73A18A36F9571880CD</UUID>
                </RequestID>
                <RequestProcessingState>COMPLETED</RequestProcessingState>
                <SubsystemStatusData>
                    <SubsystemID>
                        <UUID>3516628E66F63ECAA32B5121DFA14E46</UUID>
                        <DescriptiveLabel>Ghost Detector Subsystem</DescriptiveLabel>
                    </SubsystemID>
                    <SubsystemState>OPERATE</SubsystemState>
                    <About>
                        <Model>Ghost Detector 3000 Pro</Model>
                    </About>
                </SubsystemStatusData>
            </MessageData>
        </SubsystemStatusDataRequestStatus>`,

    serviceStatusDataRequestStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <ServiceStatusDataRequestStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:09:21.457Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <RequestID>
                    <UUID>21DE22AD774741F6B13D4D2E0E903374</UUID>
                </RequestID>
                <RequestProcessingState>COMPLETED</RequestProcessingState>
                <ServiceStatusData>
                    <ServiceID>
                        <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                        <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                    </ServiceID>
                    <TimeUp>PT4572.79S</TimeUp>
                    <ServiceState>NORMAL</ServiceState>
                </ServiceStatusData>
            </MessageData>
        </ServiceStatusDataRequestStatus>`,

    //Challenge two player messages
    ghostDetectorCapabilityExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorCapability xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>D487DD8D048232AFBB8E43F40468DAE7</UUID>
                    <DescriptiveLabel>Ghost Detector System Four</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T20:53:23.882Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>D0345A95700C3887AA60C37C440E1154</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_Four</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <Capability>
                    <CapabilityID>
                        <UUID>ACA98A089691403DBF2C014F7CB9A959</UUID>
                    </CapabilityID>
                    <CapabilityType>PSYCHOKINETIC_ENERGY_METER</CapabilityType>
                    <AcceptedInterface>CAPABILITY_COMMAND</AcceptedInterface>
                    <CapabilityOptions>
                        <InterruptOtherActivities>false</InterruptOtherActivities>
                    </CapabilityOptions>
                </Capability>
            </MessageData>
        </GhostDetectorCapability>`,

    ghostDetectorCapabilityStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorCapabilityStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F942-0B9C-3C0E-AA68-26DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2026-03-23T14:56:54.275Z</Timestamp>
                <SchemaVersion>002.5.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB-0706-3032-84F9-6F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <CapabilityStatus>
                    <CapabilityID>
                        <UUID>854E89EB-5F06-48FC-9C1C-68924A4DA462</UUID>
                    </CapabilityID>
                    <Availability>AVAILABLE</Availability>
                </CapabilityStatus>
            </MessageData>
        </GhostDetectorCapabilityStatus>`,

    //Challenge three player messages
    ghostDetectorCommandStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorCommandStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T21:00:41.4Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <CommandID>
                    <UUID>5775C960271D465B9D5D8FA740668598</UUID>
                    <DescriptiveLabel>ISR Response</DescriptiveLabel>
                </CommandID>
                <CommandProcessingState>ACCEPTED</CommandProcessingState>
                <Activity>
                    <ActivityID>
                        <UUID>6DDF5B81674542CA90A1F9C6FCD4BE2F</UUID>
                    </ActivityID>
                    <NewActivity>true</NewActivity>
                </Activity>
            </MessageData>
        </GhostDetectorCommandStatus>`,

    ghostDetectorSettingsCommandStatusExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorSettingsCommandStatus xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T20:57:06.757Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <CommandID>
                    <UUID>F0AF4C6A7195458483B7942E7D609548</UUID>
                    <DescriptiveLabel>ISR Response</DescriptiveLabel>
                </CommandID>
                <CommandProcessingState>ACCEPTED</CommandProcessingState>
            </MessageData>
        </GhostDetectorSettingsCommandStatus>`,

    //challenge four player messages
    ghostDetectorActivityExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorActivity xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>88A9C88EC991369588E31DA55C0FDAC1</UUID>
                    <DescriptiveLabel>Ghost Detector System Two</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T21:11:16.637Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>6C2336BB9257304A8B693FE9CB744CA0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_Two</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <SubsystemID>
                    <UUID>99BA8185E1AB35D2AA10424DDDC81A7E</UUID>
                </SubsystemID>
                <Activity>
                    <ActivityID>
                        <UUID>3D0E15B5AF50495B946E6BE0872FF1C4</UUID>
                    </ActivityID>
                    <CapabilityID>
                        <UUID>7DCB1A1D702E4C59954F531C2432DE8E</UUID>
                    </CapabilityID>
                    <Interactive>false</Interactive>
                    <ActivityState>COMPLETED</ActivityState>
                    <GhostLocation>
                        <X_GridLocation>4</X_GridLocation>
                        <Y_GridLocation>3</Y_GridLocation>
                    </GhostLocation>
                </Activity>
            </MessageData>
        </GhostDetectorActivity>`,

    productLocationExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <ProductLocation xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T21:00:43.406Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <ProductLocationID>
                    <UUID>A64C53580C834D66A9C328FFC289F909</UUID>
                </ProductLocationID>
                <ProductMetadataID>
                    <UUID>BB03CAE499FB4310B5DE76DE85F6055B</UUID>
                </ProductMetadataID>
                <LocationAndStatus>
                    <Status>FINAL</Status>
                    <Location>
                        <System>
                            <SystemID>
                                <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                                <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                            </SystemID>
                        </System>
                    </Location>
                </LocationAndStatus>
            </MessageData>
        </ProductLocation>`,

    productMetadataExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <ProductMetadata xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T21:00:43.407Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>NONEXERCISE_SIMULATION</Mode>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <ProductMetadataID>
                    <UUID>BB03CAE499FB4310B5DE76DE85F6055B</UUID>
                </ProductMetadataID>
                <ProductDescription>
                    <ProductType>IMAGE</ProductType>
                    <ProductFormat>
                        <MIME>jpg</MIME>
                    </ProductFormat>
                </ProductDescription>
                <FileName>MoaningMyrtle.jpg</FileName>
                <SystemID>
                    <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                    <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                </SystemID>
                <ProductSource>
                    <SystemID>
                        <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                        <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                    </SystemID>
                </ProductSource>
                <CreationSource>EXTERNAL</CreationSource>
                <UntrustedModification>false</UntrustedModification>
                <Timestamp>2025-02-27T21:00:43.409Z</Timestamp>
                <SecurityInformation>
                    <Classification>U</Classification>
                    <OwnerProducer>
                        <GovernmentIdentifier>USA</GovernmentIdentifier>
                    </OwnerProducer>
                </SecurityInformation>
            </MessageData>
        </ProductMetadata>`,

    //=======================================================SAMPLE MONITOR MESSAGES=============================================

    //challenge one monitor message examples
    subsystemStatusDataRequestExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <SubsystemStatusDataRequest xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                    <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:09:19.92Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>EXERCISE</Mode>
                <ServiceID>
                    <UUID>4D4F530F0A1633B6931D8803073D0827</UUID>
                    <DescriptiveLabel>Ghost Monitor Service</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <RequestID>
                    <UUID>EABE30C50FDE4E73A18A36F9571880CD</UUID>
                    <DescriptiveLabel>Request from: Monitor</DescriptiveLabel>
                </RequestID>
                <RequestState>NEW</RequestState>
                <SubsystemID>
                    <UUID>3516628E66F63ECAA32B5121DFA14E46</UUID>
                    <DescriptiveLabel>Ghost Detector Subsystem</DescriptiveLabel>
                </SubsystemID>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
            </MessageData>
        </SubsystemStatusDataRequest>`,

    serviceStatusDataRequestExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <ServiceStatusDataRequest xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                    <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:09:21.451Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>EXERCISE</Mode>
                <ServiceID>
                    <UUID>4D4F530F0A1633B6931D8803073D0827</UUID>
                    <DescriptiveLabel>Ghost Monitor Service</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <RequestID>
                    <UUID>21DE22AD774741F6B13D4D2E0E903374</UUID>
                    <DescriptiveLabel>Request from: Monitor</DescriptiveLabel>
                </RequestID>
                <RequestState>NEW</RequestState>
                <ServiceID>
                    <UUID>663B16AB0706303284F96F396D9E81D0</UUID>
                    <DescriptiveLabel>Ghost_Detector_Service_One</DescriptiveLabel>
                </ServiceID>
                <SystemID>
                    <UUID>3656F9420B9C3C0EAA6826DBF1E6D973</UUID>
                    <DescriptiveLabel>Ghost Detector System One</DescriptiveLabel>
                </SystemID>
            </MessageData>
        </ServiceStatusDataRequest>`,

    //challenge three + four monitor message examples
    ghostDetectorCommandExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorCommand xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                    <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T21:11:14.121Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>EXERCISE</Mode>
                <ServiceID>
                    <UUID>4D4F530F0A1633B6931D8803073D0827</UUID>
                    <DescriptiveLabel>Ghost Monitor Service</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <Command>
                    <Capability>
                        <CommandID>
                            <UUID>8DB1552783884FF99E0D346F989BABEF</UUID>
                            <DescriptiveLabel>Command from Monitor</DescriptiveLabel>
                        </CommandID>
                        <CommandState>NEW</CommandState>
                        <CapabilityID>
                            <UUID>7DCB1A1D702E4C59954F531C2432DE8E</UUID>
                        </CapabilityID>
                        <Ranking>
                            <Rank>
                                <Priority>1</Priority>
                                <PrecedenceWithinPriority>1</PrecedenceWithinPriority>
                            </Rank>
                        </Ranking>
                    </Capability>
                </Command>
            </MessageData>
        </GhostDetectorCommand>`,

    ghostDetectorSettingsCommandExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <GhostDetectorSettingsCommand xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                    <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T21:11:04.444Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>EXERCISE</Mode>
                <ServiceID>
                    <UUID>4D4F530F0A1633B6931D8803073D0827</UUID>
                    <DescriptiveLabel>Ghost Monitor Service</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <MessageData>
                <CommandID>
                    <UUID>C12DF1EA581243B9AC97B74F7D5288B1</UUID>
                </CommandID>
                <CommandState>NEW</CommandState>
                <SubsystemID>
                    <UUID>99BA8185E1AB35D2AA10424DDDC81A7E</UUID>
                    <DescriptiveLabel>Ghost Detector Subsystem</DescriptiveLabel>
                </SubsystemID>
                <FileName>Librarian.jpeg</FileName>
            </MessageData>
        </GhostDetectorSettingsCommand>`,

    //challenge five monitor messages
    ghostExample:
        `<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
        <Ghost xmlns="https://www.vdl.afrl.af.mil/programs/oam">
            <SecurityInformation>
                <Classification>U</Classification>
                <OwnerProducer>
                    <GovernmentIdentifier>USA</GovernmentIdentifier>
                </OwnerProducer>
            </SecurityInformation>
            <MessageHeader>
                <SystemID>
                    <UUID>9BF09A09A00C314697B34598EB11CB59</UUID>
                    <DescriptiveLabel>GhostDetector Monitor</DescriptiveLabel>
                </SystemID>
                <Timestamp>2025-02-27T22:18:48.531Z</Timestamp>
                <SchemaVersion>002.4.0</SchemaVersion>
                <Mode>EXERCISE</Mode>
                <ServiceID>
                    <UUID>4D4F530F0A1633B6931D8803073D0827</UUID>
                    <DescriptiveLabel>Ghost Monitor Service</DescriptiveLabel>
                </ServiceID>
            </MessageHeader>
            <ObjectState>UPDATED</ObjectState>
            <MessageData>
                <GhostID>
                    <UUID>11DC530B9F1F434EB66A9B78617665F6</UUID>
                    <DescriptiveLabel>TheRing</DescriptiveLabel>
                </GhostID>
                <FileName>TheRing.png</FileName>
                <GhostLocation>
                    <X_GridLocation>1</X_GridLocation>
                    <Y_GridLocation>1</Y_GridLocation>
                </GhostLocation>
            </MessageData>
        </Ghost>`,

};