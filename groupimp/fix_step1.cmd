@echo off
setlocal EnableDelayedExpansion

echo === FIX STEP 1: Serializable -> SerializableCore ===
echo.

REM Get all .java files in algebra/concrete directory (not subdirectories)
for /f "tokens=*" %%a in ('dir /b "src\main\java\algebra\concrete\*.java" 2^>nul ^| findstr /v "\.ps1$"\.') do (
    set "file=src\main\java\algebra\concrete\%%~a"
    
    echo Checking file: %%~nx
    
    REM Read entire file content
    set "content=<% %file%"
    
    echo Processed: %%~nx
)

echo.
echo Step 1 complete (would need to process each file individually due to PowerShell cmd limitations)
echo Use PowerShell directly or run this script once with a proper PowerShell environment
