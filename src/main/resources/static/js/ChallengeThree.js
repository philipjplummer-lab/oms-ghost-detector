// Values from before UI migration

// const sysIdDescriptiveLabel = playerContainer.playerSysId?.descriptiveLabel || "N/A";
// const chalOneHealthColor = playerContainer.playerState.challengeOneState.overallHealth.toLowerCase();
// const chalTwoHealthColor = playerContainer.playerState.challengeTwoState.challengeTwoOverallHealth.toLowerCase();
// const chalThreeHealthColor = playerContainer.playerState.challengeThreeState.challengeThreeOverallHealth.toLowerCase();
// const rejectCommandStatusReceived = playerContainer.playerState.challengeThreeState.rejectCommandStatusReceived.toLowerCase();
// const acceptCommandStatusReceived = playerContainer.playerState.challengeThreeState.acceptCommandStatusReceived.toLowerCase();
// const cancelCommandStatusReceived = playerContainer.playerState.challengeThreeState.cancelCommandStatusReceived.toLowerCase();
// const acceptSettingsCommandStatusReceived = playerContainer.playerState.challengeThreeState.receivedGhostDetectorSettingsCommandStatus.toLowerCase();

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

      document.getElementById('step-1').setAttribute("onclick", `updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendGhostDectectorCommand(NEW) P&P=3')`);
      document.getElementById('step-1-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.rejectCommandStatusReceived.toLowerCase());

      document.getElementById('player-requested-p3').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.playerRequestedCommandPriorityThree.toLowerCase());
      document.getElementById('got-reject-state').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.rejectCommandStatusReceived.toLowerCase());
      document.getElementById('reject-uuid-match').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.rejectCommandStatusMatchesOriginalUUID.toLowerCase());

      document.getElementById('step-2-1').setAttribute("onclick", `updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendGhostDectectorCommand(NEW) P&P=2')`);
      document.getElementById('step-2-1-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.acceptCommandStatusReceived.toLowerCase());

      document.getElementById('step-2-2').setAttribute("onclick", `updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendGhostDectectorCommand(CANCEL)')`);
      document.getElementById('step-2-2-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.cancelCommandStatusReceived.toLowerCase());

      document.getElementById('player-requested-p2').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.playerRequestedCommandPriorityTwo.toLowerCase());
      document.getElementById('got-accept-state').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.acceptCommandStatusReceived.toLowerCase());
      document.getElementById('accept-uuid-match').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.acceptCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('got-cancel-state').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.cancelCommandStatusReceived.toLowerCase());
      document.getElementById('cancel-uuid-match').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.cancelCommandStatusMatchesOriginalUUID.toLowerCase());

      document.getElementById('step-3').setAttribute("onclick", `updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendGhostDectectorSettingsCommand')`);
      document.getElementById('step-3-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.acceptedSettingsCommandStatusReceived.toLowerCase());

      document.getElementById('player-requested-settings').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.playerRequestedSettingsCommand.toLowerCase());
      document.getElementById('got-received-state-settings').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.receivedSettingsCommandStatusReceived.toLowerCase());
      document.getElementById('received-settings-uuid-match').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.receivedSettingsCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('got-accept-state-settings').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.acceptedSettingsCommandStatusReceived.toLowerCase());
      document.getElementById('accept-settings-uuid-match').setAttribute("status", selectedPlayerContainer.playerState.challengeThreeState.acceptedSettingsCommandStatusMatchesOriginalUUID.toLowerCase());
      document.getElementById('last-settings-command-uuid').textContent = selectedPlayerContainer.playerState.curMsgDTO.ghostDetectorSettingsCommandDTO.commandUUID;
      document.getElementById('last-settings-status-uuid').textContent = selectedPlayerContainer.playerState.curMsgDTO.ghostDetectorSettingsCommandStatusDTO.commandUUID;

      document.querySelectorAll("#detail-container rux-status#got-received-state").forEach(status => {
         status.setAttribute("status",selectedPlayerContainer.playerState.challengeThreeState.receivedCommandStatusReceived.toLowerCase());
      });

      document.querySelectorAll("#detail-container span#last-command-uuid").forEach(text => {
         text.textContent = selectedPlayerContainer.playerState.curMsgDTO.ghostDetectorCommandDTO.commandUUID;
      });

      document.querySelectorAll("#detail-container span#last-status-uuid").forEach(text => {
         text.textContent = selectedPlayerContainer.playerState.curMsgDTO.ghostDetectorCommandStatusDTO.commandUUID;
      });

      document.querySelectorAll("#detail-container rux-status#received-uuid-match").forEach(status => {
         status.setAttribute("status",selectedPlayerContainer.playerState.challengeThreeState.receivedCommandStatusMatchesOriginalUUID.toLowerCase());
      });

      if(selectedPlayerContainer.playerState.challengeTwoState.challengeTwoOverallHealth === "NORMAL" || selectedPlayerContainer.playerState.challengeTwoState.challengeTwoOverallHealth === "CAUTION"){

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
         // This allows us to buble up errors from java to the user
         const error = await response.text();
         throw new Error(`HTTP error! status: ${response.status}\n ${error}`);
      }
      const data = await response.text();
      console.log('Response:', data);
   }
   catch (error) {
      console.error('Error with button click', error)
   }

}