@echo off
echo ====================================
echo Building DB-MQ-Demo Project
echo ====================================
echo.

echo [1] Setting JAVA_HOME to JDK 21
set JAVA_HOME=D:\app\zulu21.48.17-ca-jdk21.0.10
set PATH=%JAVA_HOME%\bin;%PATH%

echo [2] Cleaning previous builds
call mvn clean

echo [3] Compiling the project
call mvn compile

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ====================================
    echo Build FAILED!
    echo ====================================
    pause
    exit /b 1
)

echo.
echo ====================================
echo Build SUCCESSFUL!
echo ====================================
pause
