@echo off
setlocal enabledelayedexpansion

echo ==============================================
echo Starting Spring Boot Application
echo ==============================================

cd target

echo Setting classpath...
set CLASSPATH=%CLASSPATH%

echo Running application...
java -cp "dependency\*;classes" com.example.demo.DemoApplication

endlocal
