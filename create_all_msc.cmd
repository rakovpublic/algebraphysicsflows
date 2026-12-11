@echo off
setlocal

:: Create MSC2020 directory structure
set "MSC_BASE=D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\algebra"

echo Creating MSC2020 directories...

:: Create base msc directory
if not exist "%MSC_BASE%\msc" mkdir "%MSC_BASE%\msc"

:: Create all 63 MSC category directories
for %%i in (01 02 03 04 05 06 07 08 09 10) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

for %%i in (11 12 13 14 15 16 17 18 19 20) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

for %%i in (21 22 23 24 25 26 27 28 29 30) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

for %%i in (31 32 33 34 35 36 37 38 39 40) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

for %%i in (41 42 43 44 45 46 47 48 49 50) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

for %%i in (51 52 53 54 55 56 57 58 59 60) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

for %%i in (61 62 63) do (
    if not exist "%MSC_BASE%\msc\%%~n1" mkdir "%MSC_BASE%\msc\%%~n1"
)

echo.
echo MSC2020 directories created successfully!

:: Show count of created directories
dir /s /b "%MSC_BASE%\msc" | findstr "MS_C" >nul
if errorlevel 1 (
    echo No MS_C files found - check paths
) else (
    dir "%MSC_BASE%\msc" /b | find "dir" | findstr ".txt"
)

echo.
echo Count of MSC directories:
dir "%MSC_BASE%\msc" /b /s

endlocal
