
async function fetchSystem(playerContainerMap) {

   try {

      const chalFourTable = document.getElementById('sys-table');

      //check if there is a player/system row selected from the table
      const selected = document.querySelector("rux-table-row[selected='true']");
      if(selected){

         //find the player container corresponding to the selected row
         const selectedPlayerContainer = Object.entries(playerContainerMap).find(([uuid]) => uuid === selected.getAttribute("data-uuid"))?.[1];

         populateContainerDisplay(selectedPlayerContainer);

      }
      
      //loop thru players in json to fill player/system table
      Object.entries(playerContainerMap).forEach(([uuid, playerContainer], index) => {
         let element = chalFourTable.children[index];

         if (!element){
            
            //new row if the current player/system isn't already listed
            const row = document.createElement('rux-table-row');
            row.setAttribute("onclick","selectFromSystemTable(this)");
            row.setAttribute("data-uuid",`${playerContainer.playerSysId?.uuid}`);

            let html = `
               <rux-table-cell>${playerContainer.playerSysId?.descriptiveLabel}</rux-table-cell>
               <rux-table-cell>
                  <rux-status style="display: flex; justify-content: center;" status="${playerContainer.playerState.challengeOneState.overallHealth.toLowerCase()}"/>
               </rux-table-cell>
               <rux-table-cell>
                  <rux-status style="display: flex; justify-content: center;" status="${playerContainer.playerState.challengeTwoState.challengeTwoOverallHealth.toLowerCase()}"/>
               </rux-table-cell>
               <rux-table-cell>
                  <rux-status style="display: flex; justify-content: center;" status="${playerContainer.playerState.challengeThreeState.challengeThreeOverallHealth.toLowerCase()}"/>
               </rux-table-cell>
               <rux-table-cell>
                  <rux-status style="display: flex; justify-content: center;" status="${playerContainer.playerState.challengeFourState.overallHealth.toLowerCase()}"/>
               </rux-table-cell>                        
            `;
            row.innerHTML = html;
            chalFourTable.appendChild(row);

         } else {

            //do not create duplicate rows, simply refresh the details
            element.setAttribute("data-uuid", `${uuid}`);
            element.children[0].textContent = playerContainer.playerSysId?.descriptiveLabel;
            element.children[1].children[0].setAttribute("status",playerContainer.playerState.challengeOneState.overallHealth.toLowerCase());
            element.children[2].children[0].setAttribute("status",playerContainer.playerState.challengeTwoState.challengeTwoOverallHealth.toLowerCase());
            element.children[3].children[0].setAttribute("status",playerContainer.playerState.challengeThreeState.challengeThreeOverallHealth.toLowerCase());
            element.children[4].children[0].setAttribute("status",playerContainer.playerState.challengeFourState.overallHealth.toLowerCase());

         }

      });

   } catch (error) {

      console.error('Error fetching service', error);

   }

}

async function updateMonitor(systemUuid, action) {
   try {
      console.log(`Attempting to call: api/${systemUuid}/${action}`);
      const response = await fetch(`/api/${systemUuid}/${action}`, {
         method: 'POST',
         headers: {
            'Content-Type': 'application/json',
            'Accept': 'application/json'
         }
      });
      if (!response.ok) {
         throw new Error(`HTTP error! status: ${response.status}`);
      }
      const data = await response.text();
      console.log('Response:', data);
   }
   catch (error) {
      console.error('Error with button click', error);
   }
}

async function selectFromSystemTable(row){

   try {

      //deselect the currently selected row
      const selected = document.querySelector("rux-table-row[selected='true']");
      if(selected){

         selected.removeAttribute("selected");

      }

      //select the row
      row.setAttribute("selected","true");

      if(playerContainerMap){

         fetchSystem(playerContainerMap);

      }

   }
   catch (error) {

      console.error('Error selecting player', error);

   }

}

async function populateContainerDisplay(selectedPlayerContainer){

   try {
      const challengeFourState = selectedPlayerContainer.playerState.challengeFourState;
      const msgDtos = selectedPlayerContainer.playerState.curMsgDTO;
      document.getElementById('detail-container-header').textContent = selectedPlayerContainer.playerSysId?.descriptiveLabel;

      document.getElementById('tgt-btn').setAttribute("onclick", `updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendGhostDectectorSettingsCommand')`);
      document.getElementById('gds-cmd-last-sent').textContent = msgDtos.ghostDetectorSettingsCommandDTO?.lastProcessed;
      document.getElementById('tgt-stat').setAttribute("status", challengeFourState.receivedGhostDetectorSettingsCommandStatus?.toLowerCase());

      document.getElementById('cmd-btn').setAttribute("onclick", `updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendGhostDectectorCommand(NEW) P&P=1')`);
      if (challengeFourState.playerRequestedCommandPriorityOne.toLowerCase() === "normal") {
         document.getElementById('gd-cmd-last-sent').textContent = msgDtos.ghostDetectorCommandDTO?.lastProcessed;
      } else {
         document.getElementById('gd-cmd-last-sent').textContent = "None"
      }
      document.getElementById('cmd-stat').setAttribute("status", challengeFourState.receivedAcceptedGhostDetectorCommandStatus.toLowerCase());

      document.getElementById('player-requested-settings').setAttribute("status", challengeFourState.playerRequestedSettingsCommand.toLowerCase());
      document.getElementById('got-received-state-settings').setAttribute("status", challengeFourState.receivedReceivedGhostDetectorSettingsCommandStatus.toLowerCase());
      document.getElementById('received-settings-uuid-match').setAttribute("status", challengeFourState.receivedSettingsCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('got-accept-state-settings').setAttribute("status", challengeFourState.receivedAcceptedGhostDetectorSettingsCommandStatus.toLowerCase());
      document.getElementById('accept-settings-uuid-match').setAttribute("status", challengeFourState.acceptedSettingsCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('last-settings-command-uuid').textContent = msgDtos.ghostDetectorSettingsCommandDTO.commandUUID;
      document.getElementById('last-settings-status-uuid').textContent = msgDtos.ghostDetectorSettingsCommandStatusDTO.commandUUID;

      document.getElementById('player-requested-p1').setAttribute("status", challengeFourState.playerRequestedCommandPriorityOne.toLowerCase());
      document.getElementById('got-received-state').setAttribute("status", challengeFourState.receivedReceivedGhostDetectorCommandStatus.toLowerCase());
      document.getElementById('received-uuid-match').setAttribute("status", challengeFourState.receivedCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('got-accept-state').setAttribute("status", challengeFourState.receivedAcceptedGhostDetectorCommandStatus.toLowerCase());
      document.getElementById('accept-uuid-match').setAttribute("status", challengeFourState.acceptedCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('last-command-uuid').textContent = msgDtos.ghostDetectorCommandDTO.commandUUID;
      document.getElementById('last-status-uuid').textContent = msgDtos.ghostDetectorCommandStatusDTO.commandUUID;

      document.getElementById('act-stat').setAttribute("status", challengeFourState.receivedActiveGhostDetectorActivityStatus.toLowerCase());
      document.getElementById('gd-act-last-received').textContent = msgDtos.ghostDetectorActivityDTO?.lastProcessed;
      document.getElementById('prd-loc-stat').setAttribute("status", challengeFourState.receivedProductLocation.toLowerCase());
      document.getElementById('prod-loc-last-received').textContent = msgDtos.productLocationDTO?.lastProcessed;
      document.getElementById('prd-mtdt-stat').setAttribute("status", challengeFourState.receivedProductMetadata.toLowerCase());
      document.getElementById('prod-mtdt-last-received').textContent = msgDtos.productMetadataDTO?.lastProcessed;
      
      if(msgDtos.productMetadataDTO?.ghostImageName !== ""){
         document.getElementById('prd-img').setAttribute("src",`ghost-images/${msgDtos.productMetadataDTO?.ghostImageName}`);
         document.getElementById('prd-img-lbl').textContent = msgDtos.productMetadataDTO?.ghostImageName;
      } else{
         document.getElementById('prd-img').setAttribute("src","hackathon-images/Question.svg");
         document.getElementById('prd-img-lbl').textContent = "None";
      }

      document.getElementById('prd-tgt-stat').setAttribute("status", `${challengeFourState.productMetadataFileNameMatchesAssignedFileName?.toLowerCase()}`);

      document.getElementById('got-active-state').setAttribute("status", challengeFourState.receivedActiveGhostDetectorActivityStatus.toLowerCase());
      document.getElementById('active-uuid-match').setAttribute("status", challengeFourState.activeActivityStatusReferencedInCommandStatus.toLowerCase());
      document.getElementById('active-state-subsytem-match').setAttribute("status", challengeFourState.activeActivityStatusComesFromCorrectSubsystem.toLowerCase());
      document.getElementById('active-state-capability-match').setAttribute("status", challengeFourState.activeActivityStatusComesFromCorrectCapability.toLowerCase());
      
      document.getElementById('got-prd-loc').setAttribute("status", challengeFourState.receivedProductLocation.toLowerCase());
      document.getElementById('location-monitor-uuid-match').setAttribute("status", challengeFourState.productLocationReferencesMonitorSystemID.toLowerCase());
      document.getElementById('prd-loc-system-uuid').textContent = msgDtos.productLocationDTO.locatedOnSystemUUID;
      document.getElementById('system-uuid').textContent = msgDtos.ghostDetectorCommandDTO.monitorUUID;
      
      document.getElementById('got-prd-metadata').setAttribute("status", challengeFourState.receivedProductMetadata.toLowerCase());
      document.getElementById('location-metadata-uuid-match').setAttribute("status", challengeFourState.productMetadataReferencedInProductLocation.toLowerCase());
      document.getElementById('prd-loc-metadata-uuid').textContent = msgDtos.productLocationDTO.referencedProductMetadataUUID;
      document.getElementById('prd-metadata-metadata-uuid').textContent = msgDtos.productMetadataDTO.metadataUUID;
      document.getElementById('file-match').setAttribute("status", challengeFourState.productMetadataFileNameMatchesAssignedFileName.toLowerCase());
      document.getElementById('file-name-metadata').textContent = msgDtos.productMetadataDTO.ghostImageName;
      document.getElementById('file-name-settings').textContent = msgDtos.ghostDetectorSettingsCommandDTO.fileName;

      document.getElementById('got-completed-state').setAttribute("status", challengeFourState.receivedCompletedGhostDetectorActivityStatus.toLowerCase());
      document.getElementById('completed-uuid-match').setAttribute("status", challengeFourState.completedActivityStatusReferencedInCommandStatus.toLowerCase());
      document.getElementById('completed-state-subsytem-match').setAttribute("status", challengeFourState.completedActivityStatusComesFromCorrectSubsystem.toLowerCase());
      document.getElementById('completed-state-capability-match').setAttribute("status", challengeFourState.completedActivityStatusComesFromCorrectCapability.toLowerCase());

      document.querySelectorAll("#detail-container span#activity-uuid").forEach(text => {
         text.textContent = msgDtos.ghostDetectorActivityDTO.activityUUID;
      });
      document.querySelectorAll("#detail-container span#command-activity-uuid").forEach(text => {
         text.textContent = msgDtos.ghostDetectorCommandStatusDTO.referencedActivityUUID;
      });
      document.querySelectorAll("#detail-container span#activity-subsystem-uuid").forEach(text => {
         text.textContent = msgDtos.ghostDetectorActivityDTO.subsystemUUID;
      });
      document.querySelectorAll("#detail-container span#player-subsystem-uuid").forEach(text => {
         text.textContent = msgDtos.subsystemStatusDTO.subsystemID.uuid;
      });
      document.querySelectorAll("#detail-container span#activity-capabliity-uuid").forEach(text => {
         text.textContent = msgDtos.ghostDetectorActivityDTO.capabilityUUID;
      });
      document.querySelectorAll("#detail-container span#player-capabliity-uuid").forEach(text => {
         text.textContent = msgDtos.ghostDetectorCapabilityStatusDTO.capabilityID.uuid;
      });

      if(selectedPlayerContainer.playerState.challengeThreeState.challengeThreeOverallHealth === "NORMAL" || selectedPlayerContainer.playerState.challengeThreeState.challengeThreeOverallHealth === "CAUTION"){

         document.querySelectorAll("#detail-container rux-button").forEach(button => {

            button.removeAttribute("disabled");
            button.setAttribute("icon","lock-open");

         });

      } else {

         document.querySelectorAll("#detail-container rux-button").forEach(button => {

            button.setAttribute("disabled","true");
            button.setAttribute("icon","lock");

         });

      }

   } catch (error) {

      console.error('Error listing player details', error);

   }
   
}