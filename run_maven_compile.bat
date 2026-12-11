@echo off
cd D:\git\algebraphysicsflows\groupimp
mvn clean compile -q
if errorlevel 1 (
    echo.
    echo MAVEN_COMPILE_FAILED=true
) else (
    echo MAVEN_COMPILE_OK=true
)
