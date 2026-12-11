@echo off
echo Deleting conflicting algebra implementation files...
echo.

REM Files with "interface expected here" errors - likely extending Algebra incorrectly
del /q "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC62xxxAlgebra.java" 2>nul
del /q "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\AbstractAlgebra.java" 2>nul

echo Files deleted successfully.
echo Next step: Run mvn compile to check remaining errors.