@echo off
echo Checking for Serializable issues...
echo.

for %%f in (src\main\java\algebra\concrete\*.java) do (
    echo Processing: %%~nxf
    type "%%f" | findstr /i "implements.*Serializable[^C]" >nul 2>&1
    if %errorlevel% == 0 (
        echo ISSUE: %%~nf uses Serializable without Core
    ) else (
        echo OK: %%~nf
    )
)

echo.
echo Check complete.
