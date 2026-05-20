@echo off
SET OMS_CAL_CONFIG=%~dp0\CALConfig.xml
setlocal EnableDelayedExpansion

set GD_JAR=
for /f "delims=" %%i in ('dir /b spring-boot-ghost-detector-*.jar 2^>nul') do (
   set GD_JAR=%%i
   goto :found
)

:notfound
echo Error: Could not find a spring-boot-ghost-detector jar file.
exit /b 1

:found
echo Using JAR: %GD_JAR%

java -jar %GD_JAR% org.springframework.boot.loader.JarLauncher
REM If localhost:8080 does not meet your needs you can set the IP and Port for the application via the following command line args:
REM -Dserver.addres=IpAddressOfMachineForOthersToConnectTo
REM -Dserver.port=OpenPortOnMachineForOthersToConnectTo
REM example:
REM java -Dserver.address=10.22.125.184 -Dserver.port=8080 "$GD_JAR"
REM The application would then be reachable at the web address http://10.22.125.184:8080