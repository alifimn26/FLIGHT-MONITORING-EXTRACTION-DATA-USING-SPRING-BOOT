@echo off
java -Dspring.profiles.active=db2 "-Dserver.port=8081" -jar target/groupproject-thread-masters-0.0.1-SNAPSHOT.jar 