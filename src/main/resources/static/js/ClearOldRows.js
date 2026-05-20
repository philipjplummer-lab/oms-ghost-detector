function checkForRemovedPlayers(playerContainerMap, previousPlayers) {
   let indexesDeleted = 0;
   // Intial case
   if (previousPlayers.length == 0) {
      console.log('No Players');
      updatePreviousPlayers(playerContainerMap);
   }
   // No new players have joined or left
   else if (previousPlayers.length <= Object.entries(playerContainerMap).length) {
      // there is an edge case where a player drops and a new player comes in for
      // the open window of time before this is called, but that is 1 second...
      updatePreviousPlayers(playerContainerMap);
   }
   else {
      console.log('Finding player to remove');
      indexesDeleted = removePlayers(playerContainerMap);
   }

   return indexesDeleted;
}

function updatePreviousPlayers(playerContainerMap) {

   Object.entries(playerContainerMap).forEach(([uuid, playerContainer]) => {

      const descriptiveLabel = playerContainer.playerSysId?.descriptiveLabel;
      if (!previousPlayers.includes(descriptiveLabel)) {
         console.log(`Adding in : ${descriptiveLabel}`);
         previousPlayers.push(descriptiveLabel);
      }
   });
}

function removePlayers(playerContainerMap){ 
   // Get all system descriptive lbls from container map
   const descriptiveLbls = [];

   Object.entries(playerContainerMap).forEach(([uuid, playerContainer], index) => {
      descriptiveLbls.push(playerContainer.playerSysId?.descriptiveLabel);
   });

   // Get the descriptive lables that were removed
   const removedDescriptiveLbls = previousPlayers.filter(oldUuid => !descriptiveLbls.includes(oldUuid));

   // Go through the table/rows and remove players
   removedDescriptiveLbls.forEach(desriptiveLabel => {
      removeRowByTableCellValue(desriptiveLabel);
      previousPlayers = previousPlayers.filter(str => str !== desriptiveLabel);
   });

   var removedDescriptiveLblsLen = removedDescriptiveLbls.length;
   return removedDescriptiveLblsLen;
}

function removeRowByTableCellValue(descriptiveLbl) {

   console.log(`Removing player ${descriptiveLbl}`);
   const table = document.getElementById('sys-table');
   const cells = table.querySelectorAll('rux-table-cell');
   const cellsArray = Array.from(cells);

   const cell = Array.from(cells).find(cell => cell.textContent.trim().includes(descriptiveLbl));
   if (cell) {
      const row = cell.closest('rux-table-row')
      if (row) {
         row.remove();
      }
      else {
         console.error(`Unable to get parent from row`);
      }
   }
   else {
      console.error(`Unable to find cells with ${descriptiveLbl} to remove`);
   }
}