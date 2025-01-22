@echo off
echo Starting Flight DB2 API...
set JAVA_HOME=C:\Program Files\Java\jdk-21
set PATH=%JAVA_HOME%\bin;%PATH%
set MAVEN_OPTS=-Dspring-boot.run.mainClass=my.uum.groupproject_thread_masters.FlightDb2Application -Dspring.profiles.active=db2
call mvn clean spring-boot:run 