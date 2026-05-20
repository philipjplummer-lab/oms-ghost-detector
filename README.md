# About
The primary objective of the Ghost Detector Hackathon application is to enable users to jump into OMS/UCI concepts and better understand the normalized behavior of capabilities. The application connects to an ASB and displays participants who publish messages on a hackathon webpage. The webpage is an interactive hackathon progress monitor where participants can view prompts and test their own Ghost Detector services. While the application hosts a webserver at localhost:8080 by default, an IP address can be supplied via command line argument (detailed within the run script) to make it accessible over the network. Maven is used for dependency management and building.

```mermaid
graph TB

    classDef invisible height:0,width:120,stroke-width:0

    subgraph GhostDetector[Ghost Detector Monitor Service]
        GUI["Hackathon Frontend"] <-->
        MonitorService["Hackathon Backend /<br/> Solution Validation"] <-->
        JavaCAL[Java CAL]
    end

    subgraph Browser[" "]
        browser["Internet Browser <br/> &lt;hackathon.com:8080&gt;"]
        class browser invisible
    end

    subgraph ServiceA[Ghost Detector Service B]
        Solutions1[Hackathon Solution] <-->
        JavaCAL2[Java CAL]
    end
    subgraph ServiceB[Ghost Detector Service A]
        Solutions2[Hackathon Solution] <-->
        C++CAL[C++ CAL]
    end

    subgraph ActiveMQ[" "]
        activeMQ["ActiveMQ Server"]
        class activeMQ invisible
    end

    %% Connections
    GUI <-- HTTP --> Browser
    JavaCAL <-- XML --> ActiveMQ
    ActiveMQ <-- XML ---> C++CAL
    ActiveMQ <-- XML ---> JavaCAL2
```
<br/>

# Requirements

### Executing Binaries
* Linux or Windows Operating System
* Active MQ Server version 5.8.0 or newer
* Java 8 (JRE or JDK) (likely to work with other versions, compatibility just not tested)
* JAVA_HOME set as an env variables in the Operating System

### Maven Project
* Requirements listed above (Note: Java 8 JDK needed)  
* Maven 3.8.8 (Anything below this version may work as well, above 4.0.0 will not work/is not compatible with Java 8)
* Maven configured to pull from local-repo [(See example)](#configuring-maven)

# Building Ghost Detector Hackathon Application

Execute from project directory:
* `mvn -s .\settings.xml clean package`

# Distributing Ghost Detector Hackathon Application

Compress the following four files found in `/target` directory after compiling:
* `CALConfig.xml`
* `RunGhostDetector.sh`
* `RunGhostDetector.bat`
* `spring-boot-ghost-detector-<version>.jar`

# Executing Ghost Detector Hackathon Application

Executing Binary: (Execute from `/target` directory after compiling):
* Linux: `./RunGhostDetector.sh`
* Windows: `RunGhostDetector.bat`

# Configuring Webserver Address

### Binary
Edit the apropraite run script to pass the desired IP address and port as a command line argument
* `-Dserver.address=XXX.XXX.XXX.XXX`
* `-Dserver.port=XXXX`

### Maven:
Edit the `application.properties` file directly
* `server.address=XXX.XXX.XXX.XXX`

<a id="configuring-maven"></a>
# Configuring Maven

Not all Maven depednecies may be available on your current network (e.g. via Maven Central). Dependencies may be collected into the `local-repo` folder and Maven may be configured to use that folder as its local repository for dependencies. By default, Maven will use the settings file in defined in the `~/.m2` folder (`settings.xml`), so you will either need to update the settings in this location or supply an alternate settings file with each `mvn` command using the CLI option (e.g. `-s /path/to/custom/settings.xml`). The commands in this README utilize the alternate `settings.xml` file that is included in this project.