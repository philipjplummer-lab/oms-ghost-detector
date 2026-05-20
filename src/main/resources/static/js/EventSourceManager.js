var eventSource;
var reconnectFreq = 1000;
var playerContainerMap;
let previousPlayers = [];

//Destroy the connection before closing or refreshing the page
window.addEventListener("beforeunload", () => {

   if(eventSource){

      eventSource.close();

   }

});

//Wait until the window is fully loaded before performing these actions
window.onload = () => {

   try{

      //Open a new sse connection with some configurations
      setupEventSource();

   } catch {

      console.error('Error with window initialization', error);

   }

}

function setupEventSource(){

   try {

      eventSource = new EventSource('api/states');

      eventSource.onopen = function(e){

         reconnectFreq = 1000;
         console.info("SSE connection successfully established.");

      };

      eventSource.onmessage = function(e){

         playerContainerMap = JSON.parse(e.data);
         checkForRemovedPlayers(playerContainerMap, previousPlayers);
         fetchSystem(playerContainerMap);
      
      };

      eventSource.onerror = function(e){

         eventSource.close();
         console.warn("SSE connection severed, attempting reconnect in " + reconnectFreq + "ms.");
         reconnect();

      };

   } catch {

      console.error('Error setting up event source: ', error);

   }

}

// this essentially makes sure wait a certain amount of time before trying to reconnect.
// The amount of time doubles with each attempt. Starting small and increasing the wait
// with each reconnection attempt balances responsiveness with limiting requests to the server.
var reconnect = debounce(function(){

   setupEventSource();
   reconnectFreq *= 2;
   if(reconnectFreq >= 64000){

      reconnectFreq = 64000;

   }

}, function(){ 
   
   // here we are passing the reconnect frequency contained within a function so that 
   // the value gets refreshed each time the timeoutHandler is called
   return reconnectFreq 

}); 

function debounce (func, wait){

   var timeout;
   var waitFunc;

   return function (){

      //ensuring the delay (second parameter) is contained within a function
      if (wait && {}.toString.call(wait) === '[object Function]'){

         waitFunc = wait;

      } else {

         waitFunc = function(){ return wait };

      }

      var context = this, args = arguments;
      var timeoutHandler = function(){

         timeout = null;
         func.apply(context, args);

      };

      clearTimeout(timeout);
      timeout = setTimeout(timeoutHandler, waitFunc());

   };

}

