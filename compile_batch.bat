@echo off
setlocal enabledelayedexpansion

cd /d "D:\git\algebraphysicsflows"

echo ========================================
echo Algebra Physics Flow - Compilation Batch
echo ========================================
echo.

REM Check for Java compiler
where javac >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: javac not found in PATH
    echo Please install JDK 8 or later
    exit /b 1
)

REM Compile core mathematics directory
echo [1/4] Compiling core mathematics...
cd groupimp\src\main\java\mathematics
javac /core\AbstractAlgebra.java /core/MathTool.java /core\Domain.java 2>&1 | findstr /i "error" >nul
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed in core directory
    type NUL
) else (
    echo [OK] Core mathematics compiled successfully
)

REM Compile Algebra implementations  
echo [2/4] Compiling MSC algebra implementations...
cd numbers
javac /MSC*.java 2>&1 | findstr /i "error" >nul
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed in MSC directory
) else (
    echo [OK] MSC algebra implementations compiled successfully
)

REM Compile structures
echo [3/4] Compiling structures...
cd ../../structures  
javac /Field.java /Group.java /Ring.java 2>&1 | findstr /i "error" >nul
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed in structures directory
) else (
    echo [OK] Structures compiled successfully
)

REM Compile linear algebra
echo [4/4] Compiling linear algebra...
cd ../linear
javac /Determinant.java /Eigenvalue.java /IntegerMatrix.java 2>&1 | findstr /i "error" >nul
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed in linear directory
) else (
    echo [OK] Linear algebra compiled successfully
)

cd ../../..

echo.
echo ========================================
echo Compilation Complete
echo ========================================
echo Check groupimp\src\main\java for .class files
echo.

endlocal
