@echo off
set "JAVA_HOME=C:\Program Files\Java\jdk-17"
set "PATH=C:\Program Files\Java\jdk-17\bin;%PATH%"

cd /d "D:\git\algebraphysicsflows\groupimp"

echo ====================================
echo Testing Maven Compilation
echo ====================================
echo.

mvn clean compile -q > "%TEMP%\build_output.txt" 2>&1

if %ERRORLEVEL% EQU 0 (
    echo BUILD SUCCESSFUL!
) else (
    echo BUILD FAILED or had errors
    echo.
    
    echo Output from build:
    type "%TEMP%\build_output.txt"
)
