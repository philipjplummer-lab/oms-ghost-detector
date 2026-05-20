#!/bin/bash
export OMS_CAL_CONFIG=CALConfig.xml
# Get the ghost detecor jar agnostic of version
GD_JAR=$(ls -1 spring-boot-ghost-detector-*.jar 2>/dev/null | head -n 1)

if [ -z "GD_JAR" ]; then
   echo "Error: Could not find the spring-boot-ghost-detector jar file"
   exit 1
fi  

java -jar "$GD_JAR"
# If localhost:8080 does not meet your needs you can set the IP and Port for the application via the following command line args:
# -Dserver.addres=IpAddressOfMachineForOthersToConnectTo
# -Dserver.port=OpenPortOnMachineForOthersToConnectTo
# example:
# java -Dserver.address=10.22.125.184 -Dserver.port=8080 -jar "$GD_JAR"
# The application would then be reachable at the web address http://10.22.125.184:8080