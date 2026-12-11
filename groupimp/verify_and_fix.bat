@echo off
echo ========================================
echo Algebra Physics Flows Compilation Fix
echo ========================================
echo.

echo [Phase 1] Checking Java and Maven availability...
java -version 2>&1
echo.

echo [Phase 2] Starting compilation check...
echo.

echo Building project with Maven clean compile...
mvn clean compile -e 2>&1 > "%TEMP%\compile_output.txt"

echo.
echo ========================================
echo Compilation Summary
echo ========================================
type "%TEMP%\compile_output.txt"

echo.
if exist "%TEMP%\compile_output.txt" (
    echo.
    echo Checking for compilation errors...
    findstr /i "ERROR" "%TEMP%\compile_output.txt" | Select-Object -First 50
) else (
    echo No output file found
)

pause
