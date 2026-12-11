@echo off
set "JAVA_HOME=C:\Program Files\Java\jdk-17"
set "PATH=C:\Program Files\Java\jdk-17\bin;%PATH%"

cd /d "D:\git\algebraphysicsflows\groupimp"

echo ======================================
echo Starting Maven clean compile...
echo ======================================
echo.

mvn clean compile

if %ERRORLEVEL% EQU 0 (
    echo.
    echo BUILD SUCCESSFUL!
) else (
    echo.
    echo BUILD FAILED
)
