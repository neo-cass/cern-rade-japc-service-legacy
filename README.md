# JAPC_RDA_BLM

Java web service (WAR) that gives LabVIEW clients access to JAPC/RDA devices (subscriptions, get/set, TGM, RBAC, LASER alarms).

## Build

JDK 21 and Gradle (wrapper, CERN CBNG plugin `cern.devops.cbng.dependency` 5.1.0):

    ./gradlew clean build

Output: `japc-1.0.0.war` in the project root. CI (`.gitlab-ci.yml`) runs `./gradlew war`.

## Deployment

Rename the WAR to `JAPC_RDA_BLM_1_0_0.war` and deploy on the rade hosts (Tomcat 11) with lumensctl / `install_tomcat.sh`
from `/mcr/labview/RADE-Java-Services/JAPC_RDA_BLM/prod`.
