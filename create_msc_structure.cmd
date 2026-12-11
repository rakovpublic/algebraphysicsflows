@echo off
cd /d "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics"

:: Check if algebra directory exists
if not exist "algebra" mkdir algebra

:: Create msc subdirectory
if not exist "algebra\msc" mkdir "algebra\msc"

echo MSC2020 structure created at: algebra\msc

:: List all directories (first 5)
dir /b "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics" | more
