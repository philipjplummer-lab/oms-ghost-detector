// This waits for dom to load then calls inner contents
document.addEventListener('DOMContentLoaded', function() {
   
   const capturedGrid = document.getElementById('capturedGhostGrid');
   const TOTAL_GHOST = 10;
   const FREE_GHOST_GRID_WIDTH = 10;
   const FREE_GHOST_GRID_HEIGHT = 4;

   // Initialize
   for (let i = 0; i < TOTAL_GHOST; i++) {
      const cell = document.createElement('div');
      cell.className = 'grid-cell-captured-ghost';
      cell.id = `captured-ghost-cell-${i}`;
      cell.src = '';
      
      const imageContainer = document.createElement('div');
      imageContainer.className = 'top-row-image-container';

      const textContainer = document.createElement('div');
      textContainer.className = 'top-row-text';
      
      cell.appendChild(imageContainer);
      cell.appendChild(textContainer);
      
      capturedGrid.appendChild(cell);
   }

   const freeGrid = document.getElementById('freeGhostGrid');
   
   // Initialize
   for (let row = 0; row < FREE_GHOST_GRID_WIDTH; row++) {
      for (let col = 0; col < FREE_GHOST_GRID_HEIGHT; col++) {
         const cell = document.createElement('div');
         cell.className = 'grid-cell-free-ghost ';
         cell.id = `free-ghost-cell-${row}-${col}`;
         cell.src = '';
         freeGrid.appendChild(cell);
      }
   }
   console.log('Setup Grids');
   sessionStorage.setItem('gd', 'null');
   setUpSSE();
});

async function setUpSSE() {
   // Create new event source
   let eventSource = new EventSource('api/ghost');
   console.log("Setup Event Source");
   // Handle incoming messages
   eventSource.onmessage = function(event) {
      try {
         console.log("received On Message");
         const newGhostData = JSON.parse(event.data);
         const ghostJson = JSON.stringify(event.data);
         const oldGhostJson = sessionStorage.getItem('gd');
         if (ghostJson !== oldGhostJson) {
            console.log("Updating GhostData");
            clearOldImages();
            placeImages(newGhostData);
            sessionStorage.setItem('gd', ghostJson);
         }
      }
      catch (error) {
         console.error('Error processing SSE messages:', error);
      }
   };

   eventSource.onopen = function(event) {
      console.log("Opened");
   }

   eventSource.onerror = function(event) {
      console.error("Error")
      eventSource.close()
   }
}

function clearOldImages() {
      // Clear any existing images
      document.querySelectorAll('.grid-cell-captured-ghost, .grid-cell-free-ghost').forEach(cell => {
         cell.innerHTML = "";
      });
}

function placeImages(ghostData) {
   try {
      // Need to keep track of captured ghost
      let capturedGhostIndex = 0;
      // Ensure data is in array Form
      if(Array.isArray(ghostData)) {
         ghostData.forEach((ghost, index) => {
            // Ghost is free
            if (ghost.capturedBySystem.length === 0) {
               putGhostInFreeGrid(ghost);
            }
            // Ghost is captured
            else {
               putGhostInCapturedRow(ghost, capturedGhostIndex); 
               capturedGhostIndex++;
            } 
         });
      }
   }
   catch(exception) {
      console.error("Unable to render images");
   }
}

function putGhostInCapturedRow(ghost, indexForGhost) {

   // Get index to put image in, and place image in cell
   const cell = document.getElementById(`captured-ghost-cell-${indexForGhost}`);
   // Get ghost name, put in an img element
   const ghostFileName = ghost.ghostImageFilePath;
   const img = document.createElement('img');
   img.src = `ghost-images/${ghostFileName}`;
   cell.appendChild(img);
   
   // Get the systems that have captured a specific ghost
   const capturedText = document.createElement('div');
   capturedText.className = 'captured-text';
   let capturedBy = "";
   ghost.capturedBySystem.forEach((sysLbl, index) => {
      if (index === 0) {
         capturedBy += `Detected By: ${sysLbl}`;
      }
      else {
         capturedBy += `\n${sysLbl}`;
      }
   });

   capturedText.textContent = capturedBy;
   if (cell) {
      // Put captured by which system in the container when they hover
      cell.appendChild(capturedText);
   }
   return false;
}

function putGhostInFreeGrid(ghost) {
   const x = ghost.xCord;
   const y = ghost.yCord;
   const ghostFileName = ghost.ghostImageFilePath;
   const img = document.createElement('img');
   img.src = `ghost-images/${ghostFileName}`;
   const cell = document.getElementById(`free-ghost-cell-${x}-${y}`);
   if (cell) {
      cell.appendChild(img);
   }
}

