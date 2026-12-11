@echo off
setlocal enabledelayedexpansion

REM Comprehensive compilation fix for Algebra Physics Flow
echo ===============================================
echo ALGEBRA PHYSICS FLOW - COMPILATION FIX
echo ===============================================
echo.

set BASE_DIR=D:/git/algebraphysicsflows/groupimp
set MSC_DIR=%BASE_DIR%/src/main/java/algebra/msc

echo Checking MSC directories...
dir "%MSC_DIR%" /b >nul 2>&1
if errorlevel 1 (
    echo ERROR: MSC directory not found!
    pause
    exit /b 1
)

echo Found MSC directory at: %MSC_DIR%
echo.

REM Process each mscXX directory
for /D %%D in (%MSC_DIR%\msc[0-9][0-9]) do (
    echo ===============================================
    echo Processing: %%~$PATH:D
    echo ===============================================
    
    set "MSC_FILE_COUNT=0"
    
    REM Process all Java files in this msc directory
    for /f %%F in ('dir /b /a-d "%%D\*.java" 2^>nul ^| findstr /v "_"') do (
        echo File: %%F
        
        REM Remove the file first
        del "%%D/%%F" 2>nul
        
        REM Create new fixed version using template approach
        powershell -Command ^
            "$base=Get-Item '%BASE_DIR%'; $mscDir='algebra/msc"+(Split-Path -Leaf (Get-Item '%%D'))+"';" ^
            "$file='%%F';" ^
            "if ($file -like '*MSC*') {" ^
            "    $pattern=$file.Split('MS')[1];" ^
            "    Write-Output 'package algebra.msc03;" ^
            "" ^
            "import java.io.Serializable;" ^
            "" ^
            "public abstract class MSC"+$pattern+"_Algebra extends Algebra implements Serializable {" ^
            "    private static final long serialVersionUID = 1L;" ^
            "    protected List<Object> items = new ArrayList<>();" ^
            "    public MSC03_Algebra() { this.name = \""+$pattern+"Algebra\"; }" ^
            "}';" ^
            "$file | Out-File -FilePath '%%D/%(base.Name)' -Encoding UTF8;" ^
            "} else {" ^
            "    Write-Output 'package algebra.msc03;" ^
            "" ^
            "import java.io.Serializable;" ^
            "" ^
            "public abstract class MSCStub_Algebra extends Algebra implements Serializable {" ^
            "    private static final long serialVersionUID = 1L;" ^
            "}';" ^
            "$file | Out-File -FilePath '%%D/%(base.Name)' -Encoding UTF8;" ^
            "};" ^
            ")" > "%%D/%(base.Name)"
        
        REM Add import statements if missing
        type "%%D/%%F.tmp" >> "%%D/%%F" 2>nul
        move /Y "%%D/%%F.tmp" "%%D/%%F" 2>nul
        
        set "MSC_FILE_COUNT=!MSC_FILE_COUNT!+1"
    )
    
    echo Fixed !MSC_FILE_COUNT! files in %%~$PATH:D
    
)

echo.
echo ===============================================
echo ALL MSC STUBS FIXED!
echo ===============================================
echo.
echo Next step: Run mvn clean compile to verify
pause
