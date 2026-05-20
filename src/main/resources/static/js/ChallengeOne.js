
async function fetchSystem(playerContainerMap) {

   try {

      const chalOneTable = document.getElementById('sys-table');

      //check if there is a player/system row selected from the table
      const selected = document.querySelector("rux-table-row[selected='true']");
      if(selected){

         //find the player container corresponding to the selected row
         const selectedPlayerContainer = Object.entries(playerContainerMap).find(([uuid]) => uuid === selected.getAttribute("data-uuid"))?.[1];
         if (!selectedPlayerContainer) {
            window.location.reload(true);
         }
         else {
            populateContainerDisplay(selectedPlayerContainer);
         }
      }

      //loop thru players in json to fill player/system table
      Object.entries(playerContainerMap).forEach(([uuid, playerContainer], index) => {
         let element = chalOneTable.children[index];

         if (!element){
            
            //new row if the current player/system isn't already listed
            const row = document.createElement('rux-table-row');
            row.setAttribute("onclick","selectFromSystemTable(this)");
            row.setAttribute("data-uuid",`${uuid}`);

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
            chalOneTable.appendChild(row);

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

      document.getElementById('detail-container-header').textContent = selectedPlayerContainer.playerSysId?.descriptiveLabel;

      document.getElementById('sys-lbl').textContent = selectedPlayerContainer.playerState.curMsgDTO.systemStatusDTO?.systemID?.descriptiveLabel;
      document.getElementById('sys-uuid').textContent = selectedPlayerContainer.playerState.curMsgDTO.systemStatusDTO?.systemID?.uuid;
      const systemStatusStateStoplightColor = selectedPlayerContainer.playerState.challengeOneState.systemStatusStateStoplight.toLowerCase();
      document.getElementById('sys-state').textContent = selectedPlayerContainer.playerState.curMsgDTO.systemStatusDTO?.systemStateEnum;
      document.getElementById('sys-state-symb').setAttribute("status", systemStatusStateStoplightColor);
      const systemStatusIntervalStoplightColor = selectedPlayerContainer.playerState.challengeOneState.systemStatusIntervalStoplight.toLowerCase();
      document.getElementById('sys-interval').textContent = selectedPlayerContainer.playerState.challengeOneState.timeBetweenLastSystemStatusMsgMilliSeconds;
      document.getElementById('sys-int-symb').setAttribute("status", systemStatusIntervalStoplightColor);
      document.getElementById('sys-last').textContent = selectedPlayerContainer.playerState.curMsgDTO.systemStatusDTO?.lastProcessed;

      document.getElementById('sub-lbl').textContent = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDTO?.subsystemID?.descriptiveLabel;
      document.getElementById('sub-uuid').textContent = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDTO?.subsystemID?.uuid;
      const subsystemIdStatusStateStoplightColor = selectedPlayerContainer.playerState.challengeOneState.subsystemStatusStateStoplight.toLowerCase();
      document.getElementById('sub-state').textContent = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDTO?.subsystemStateEnum;
      document.getElementById('sub-state-symb').setAttribute("status", subsystemIdStatusStateStoplightColor);
      const subsystemStatusIntervalStoplightColor = selectedPlayerContainer.playerState.challengeOneState.subsystemStatusIntervalStoplight.toLowerCase();
      document.getElementById('sub-interval').textContent = selectedPlayerContainer.playerState.challengeOneState.timeBetweenLastSubsystemStatusMsgMilliSeconds;
      document.getElementById('sub-int-symb').setAttribute("status", subsystemStatusIntervalStoplightColor);
      document.getElementById('sub-last').textContent = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDTO?.lastProcessed;

      document.getElementById('serv-lbl').textContent = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDTO?.serviceID?.descriptiveLabel;
      document.getElementById('serv-uuid').textContent = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDTO?.serviceID?.uuid;
      const serviceStatusStateStoplightColor = selectedPlayerContainer.playerState.challengeOneState.serviceStatusStateStoplight.toLowerCase();
      document.getElementById('serv-state').textContent = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDTO?.serviceStateEnum;
      document.getElementById('serv-state-symb').setAttribute("status", serviceStatusStateStoplightColor);
      const serviceStatusIntervalStoplightColor = selectedPlayerContainer.playerState.challengeOneState.serviceStatusIntervalStoplight.toLowerCase();
      document.getElementById('serv-interval').textContent = selectedPlayerContainer.playerState.challengeOneState.timeBetweenLastServiceStatusMsgMilliSeconds;
      document.getElementById('serv-int-symb').setAttribute("status", serviceStatusIntervalStoplightColor);
      document.getElementById('serv-last').textContent = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDTO?.lastProcessed;


      const subUUIDFromDatReqStatus = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDataRequestStatusDTO?.subsystemID?.descriptiveLabel ?? " - ";
      const subLabelFromDatReqStatus = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDataRequestStatusDTO?.subsystemID?.uuid ?? " - ";
      document.getElementById('sub-dr-lbl').textContent = subUUIDFromDatReqStatus;
      document.getElementById('sub-dr-uuid').textContent = subLabelFromDatReqStatus;
      document.getElementById('sub-dr-state').textContent = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDataRequestStatusDTO?.subsystemStateEnum ?? " - ";
      document.getElementById('sub-dr-state-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeOneState.subsytemStatusStateStoplightFromDataRequest.toLowerCase());
      document.getElementById('sub-dr-response').textContent = selectedPlayerContainer.playerState.curMsgDTO.subsystemStatusDataRequestStatusDTO?.lastProcessed;
      document.getElementById('sub-dr-response-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeOneState.subsystemStatusDataRequestStatusReceived.toLowerCase());
      document.getElementById('sub-dr-msg').textContent = selectedPlayerContainer.playerState.challengeOneState.subsystemStatusDataRequestStatusTimeSent;

      const servUUIDFromDatReqStatus = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDataRequestStatusDTO?.serviceID?.descriptiveLabel ?? " - ";
      const servLabelFromDatReqStatus = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDataRequestStatusDTO?.serviceID?.uuid ?? " - ";
      document.getElementById('serv-dr-lbl').textContent = servUUIDFromDatReqStatus;
      document.getElementById('serv-dr-uuid').textContent = servLabelFromDatReqStatus;
      document.getElementById('serv-dr-state').textContent = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDataRequestStatusDTO?.serviceStateEnum ?? " - ";
      document.getElementById('serv-dr-state-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeOneState.serviceStatusStateStoplightFromDataRequest.toLowerCase());
      document.getElementById('serv-dr-response').textContent = selectedPlayerContainer.playerState.curMsgDTO.serviceStatusDataRequestStatusDTO?.lastProcessed;
      document.getElementById('serv-dr-response-symb').setAttribute("status", selectedPlayerContainer.playerState.challengeOneState.serviceStatusDataRequestStatusReceived.toLowerCase());
      document.getElementById('serv-dr-msg').textContent = selectedPlayerContainer.playerState.challengeOneState.serviceStatusDataRequestStatusTimeSent;

      if(selectedPlayerContainer.playerState.challengeOneState.isBonusActive){

         document.getElementById('sub-dr-button').setAttribute("onclick",`updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendSubsystemStatusDataRequest')`);

         document.getElementById('serv-dr-button').setAttribute("onclick",`updateMonitor('${selectedPlayerContainer.playerSysId?.uuid}', 'sendServiceStatusDataRequest')`);
         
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