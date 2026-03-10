@echo off
setlocal enabledelayedexpansion

echo ==============================================
echo Simple Spring Boot Test
echo ==============================================

cd target/dependency
set CP=.

for %%f in (*.jar) do (
    set CP=!CP!;%%f
)

cd ../classes
echo Classpath set.
echo Running with full classpath...

java -cp "!CP!" com.example.demo.DemoApplication

endlocal
pause
