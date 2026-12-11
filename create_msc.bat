@echo off
setlocal enabledelayedexpansion

echo Creating MSC2020 directory structure...

set "MSC_PATH=D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\algebra"

:: Create msc base directory
if not exist "%MSC_PATH%\msc" mkdir "%MSC_PATH%\msc"

echo MSC base created.

:: Loop through 01-63 and create directories
for /L %%i in (1,1,63) do (
    set "n=%%i"
    if "!n!"=="1" set "n=01"
    if "!n!"=="2" set "n=02"
    if "!n!"=="3" set "n=03"
    if "!n!"=="4" set "n=04"
    if "!n!"=="5" set "n=05"
    if "!n!"=="6" set "n=06"
    if "!n!"=="7" set "n=07"
    if "!n!"=="8" set "n=08"
    if "!n!"=="9" set "n=09"
    
    echo Creating MSC!!n!! directory...
    mkdir "%MSC_PATH%\msc\msc!n!" 2>nul
)

echo.
echo MSC directories created successfully!
