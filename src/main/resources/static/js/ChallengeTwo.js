// Values from before UI migration

// const chalOneHealthColor = playerContainer.playerState.challengeOneState.overallHealth.toLowerCase();
// const chalTwoHealthColor = playerContainer.playerState.challengeTwoState.challengeTwoOverallHealth.toLowerCase();
// // We have to set all the states to something initially otherwise we might get 
// // null pointer exceptions in some cases
// // GhostCapability
// const ghostCapeSysUuid = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityDTO?.systemID?.uuid || "N/A"
// const ghostCapeServiceUuid = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityDTO?.serviceID?.uuid || "N/A";
// const ghostCapeUuid = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityDTO?.ghostDetectorCapabilityType?.capabilityID?.uuid || "N/A";
// const ghostCape = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityDTO?.ghostDetectorCapabilityType?.capabilityType || "N/A";
// // GhostCapabilityStatus
// const ghostCapeStatusSysUuid = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityStatusDTO?.systemID?.uuid || "N/A"
// const ghostCapeStatusServiceUuid = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityStatusDTO?.serviceID?.uuid || "N/A";
// const ghostCapeStatusUuid = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityStatusDTO?.capabilityID?.uuid || "N/A";
// const ghostCapeStatusUuidMatches = playerContainer.playerState.challengeTwoState.ghostCapeUuidAndStatusUuidMatch.toLowerCase();
// const ghostCapeStatusAvailability = playerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityStatusDTO?.availability || "N/A"; 
// const ghostCapeStatusAvailabilityStopLight = playerContainer.playerState.challengeTwoState.ghostCapeStatusAvailabilityStoplight.toLowerCase();
// const ghostCapeStatusInterval = playerContainer.playerState.challengeTwoState.timeBetweenLastGhostStatusMsgMilliSeconds;
// const ghostCapeStatusIntervalStoplight = playerContainer.playerState.challengeTwoState.ghostCapeStatusIntervalStoplight.toLowerCase();
// // System 
// const sysIdDescriptiveLabel = playerContainer.playerSysId?.descriptiveLabel || "N/A";
// const systemStatusStateStoplightColor = playerContainer.playerState.challengeOneState.systemStatusStateStoplight.toLowerCase();
// const systemStatusIntervalStoplightColor = playerContainer.playerState.challengeOneState.systemStatusIntervalStoplight.toLowerCase();
// const systemIdUuid = playerContainer.playerState.curMsgDTO?.systemStatusDTO?.mdtSystemID?.uuid || "N/A";
// const systemIdDescriptiveLabel = playerContainer.playerState.curMsgDTO?.systemStatusDTO?.systemID?.descriptiveLabel || "N/A";
// const systemStatusState = playerContainer.playerState.curMsgDTO?.systemStatusDTO?.systemStateEnum || "N/A";
// const systemStatusInterval = playerContainer.playerState.challengeOneState.timeBetweenLastSystemStatusMsgMilliSeconds;

async function fetchSystem(playerContainerMap) {

   try {

      const table = document.getElementById('sys-table');

      //check if there is a player/system row selected from the table
      const selected = document.querySelector("rux-table-row[selected='true']");
      if(selected){

         //find the player container corresponding to the selected row
         const selectedPlayerContainer = Object.entries(playerContainerMap).find(([uuid]) => uuid === selected.getAttribute("data-uuid"))?.[1];

         populateContainerDisplay(selectedPlayerContainer);

      }
      
      //loop thru players in json to fill player/system table
      Object.entries(playerContainerMap).forEach(([uuid, playerContainer], index) => {
         let element = table.children[index];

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
            table.appendChild(row);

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

      document.getElementById('detail-container-header').textContent = selectedPlayerContainer.playerSysId?.descriptiveLabel;

      document.getElementById('cape-lbl').textContent = selectedPlayerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityDTO?.ghostDetectorCapabilityType?.capabilityType;
      document.getElementById('cape-uuid').textContent = selectedPlayerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityDTO?.ghostDetectorCapabilityType?.capabilityID?.uuid;
      const capeStatusStateStoplightColor = selectedPlayerContainer.playerState.challengeTwoState.ghostCapeStatusAvailabilityStoplight.toLowerCase();
      document.getElementById('cape-state').textContent = selectedPlayerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityStatusDTO?.availability;
      document.getElementById('cape-state-symb').setAttribute("status", capeStatusStateStoplightColor);
      const capeStatusIntervalStoplightColor = selectedPlayerContainer.playerState.challengeTwoState.ghostCapeStatusIntervalStoplight.toLowerCase();
      document.getElementById('cape-interval').textContent = selectedPlayerContainer.playerState.challengeTwoState.timeBetweenLastGhostStatusMsgMilliSeconds;
      document.getElementById('cape-int-symb').setAttribute("status", capeStatusIntervalStoplightColor);
      document.getElementById('cape-last').textContent = selectedPlayerContainer.playerState?.curMsgDTO?.ghostDetectorCapabilityStatusDTO?.lastProcessed;

      if(selectedPlayerContainer.playerState.challengeOneState.overallHealth === "NORMAL" || selectedPlayerContainer.playerState.challengeOneState.overallHealth === "CAUTION"){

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