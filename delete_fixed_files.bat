@echo off
setlocal enabledelayedexpansion

cd "groupimp\src\main\java"

for %%i in (*_fixed.java) do (
    echo Deleting: %%~nxi
    del /f "%%~ni" 2>nul
)

for %%i in (*_original.java) do (
    echo Deleting: %%~nxi
    del /f "%%~ni" 2>nul
)

echo Done deleting duplicate files.
cd ..
cd ..