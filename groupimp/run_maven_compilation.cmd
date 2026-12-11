@echo off
cd /d "D:\git\algebraphysicsflows\groupimp"

echo ================================================
echo MAVEN COMPILATION CHECK
echo ================================================
echo.

mvn clean compile -q > maven_output.txt 2>&1
set EXIT_CODE=%ERRORLEVEL%

if %EXIT_CODE%==0 (
    echo [OK] Compilation succeeded!
) else (
    echo [FAIL] Compilation failed with errors
    echo ================================================
    type maven_output.txt
)
