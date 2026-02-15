@echo off
setlocal

set "MAVEN_HOME=%~dp0tools\apache-maven-3.9.11"
set "MVN_CMD=%MAVEN_HOME%\bin\mvn.cmd"
set "JDK21_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"

if exist "%JDK21_HOME%\bin\java.exe" (
  set "JAVA_HOME=%JDK21_HOME%"
  set "PATH=%JAVA_HOME%\bin;%PATH%"
)

if not exist "%MVN_CMD%" (
  echo Local Maven not found at "%MVN_CMD%".
  echo Expected path: .\tools\apache-maven-3.9.11\bin\mvn.cmd
  exit /b 1
)

call "%MVN_CMD%" %*
