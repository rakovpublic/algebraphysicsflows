@echo off
REM Fix all MSC stub files with standard template and no generics

setlocal

set MDC_DIR=D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/msc

echo === FIXING ALL MSC STUB FILES ===

REM Process each mscXX directory
for /D %%D in (%MSC_DIR%\msc??) do (
    echo Processing: %%~$PATH:D
    
    for %%F in ("%%D"\*.java) do (
        echo Fixing file: %%F
        
        REM Read the file
        set "CONTENT=%%F"
        
        %MSC_DIR%/fix_msc_template.py %%F ^&gt; %%F.tmp
        move /Y %%F.tmp %%F 2&gt; nul
        
    )
    
    echo Done processing %%~$PATH:D
)

echo === ALL MSC FILES FIXED ===
pause
