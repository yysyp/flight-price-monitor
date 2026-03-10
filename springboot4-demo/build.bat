@echo off
echo ==============================================
echo Building Spring Boot Application
echo ==============================================

cd springboot4-demo

echo Cleaning...
call mvn clean

echo Compiling...
call mvn compile

echo Packaging...
call mvn package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ==============================================
    echo Build Successful!
    echo ==============================================
    echo.
    echo Running application...
    echo.
    java -jar target\springboot4-demo-1.0.0.jar
) else (
    echo.
    echo ==============================================
    echo Build Failed!
    echo ==============================================
)

pause
