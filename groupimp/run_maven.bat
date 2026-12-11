@echo off
setlocal enabledelayedexpansion

cd /d "D:\git\algebraphysicsflows\groupimp"

echo ================================================
echo RUNNING MAVEN CLEAN COMPILATION
echo ================================================
echo.

REM Run Maven clean compile
mvn clean compile -q > maven_output.txt 2>&1
set EXIT_CODE=%ERRORLEVEL%

if %EXIT_CODE%==0 (
    echo [SUCCESS] Compilation completed without errors!
) else (
    echo [FAILED] Compilation encountered errors.
    echo ================================================
    echo COMPILATION ERRORS:
    echo ================================================
    type maven_output.txt
)

echo.
echo ================================================
echo BUILD COMPLETE
echo ================================================
pause
