@echo off
echo ====================================
echo Running DB-MQ-Demo Application
echo ====================================
echo.

echo [1] Setting JAVA_HOME to JDK 21
set JAVA_HOME=D:\app\zulu21.48.17-ca-jdk21.0.10
set PATH=%JAVA_HOME%\bin;%PATH%

echo [2] Starting Spring Boot application
call mvn spring-boot:run

pause
