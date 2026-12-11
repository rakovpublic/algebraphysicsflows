@echo off
echo Checking Java and Maven availability...
java -version 2>&1
echo.
mvn -version 2>&1
echo.
echo Starting compilation check...
mvn clean compile
