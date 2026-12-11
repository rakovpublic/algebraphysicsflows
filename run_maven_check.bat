@echo off
setlocal enabledelayedexpansion

cd /d "D:\git\algebraphysicsflows\groupimp"

:: Check Java availability
where java >nul 2>&1
if %ERRORLEVEL% neq 0 (
    echo JAVA not found in PATH
    echo Please set JAVA_HOME environment variable
    pause
    exit /b 1
)

echo [OK] Java is available
java -version >nul 2>&1

:: Check Maven availability
where mvn >nul 2>&1
if %ERRORLEVEL% neq 0 (
    echo MAVEN not found in PATH
    pause
    exit /b 1
)

echo [OK] Maven is available
mvn -version

echo.
echo ================================================
echo Starting Maven clean compile...
echo ================================================
echo.

:: Run Maven with output redirection
mvn clean compile -q > "%TEMP%\mvn_output.log" 2>&1

if %ERRORLEVEL% equ 0 (
    echo BUILD SUCCESSFUL!
) else (
    echo BUILD FAILED or had errors
    echo.
    echo Output log contents:
    type "%TEMP%\mvn_output.log"
)

pause
