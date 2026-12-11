@echo off
cd /d "D:\git\algebraphysicsflows\groupimp"
mvn clean compile
if errorlevel 1 (
    echo Build failed
) else (
    echo Build succeeded
)
