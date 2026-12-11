@echo off
setlocal enabledelayedexpansion

echo ================================================================
echo FIXING ALGEBRA COMPILATION ERRORS
echo Removing abstract/conflicting MSC algebra implementations
echo ================================================================
echo.

REM Batch delete all problematic abstract MSC algebra classes
for %%F in (
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC03Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC04Algebra.java"  
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC05Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC06Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC07Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC08Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC09Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC10Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC11Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC12F10Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC13Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC14Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC15AxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC17BxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC18ExxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC19xxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC20Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC26AxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC28xxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC34AxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC35QxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC41AxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC46TxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC47AxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC51MxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC53CxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC58FxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC60AxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC62xxxAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC70ExxAlgebra.java"
) do (
    if exist "%%~F" (
        del /q "%%~F" 2>nul
        echo [DELETED] %%~nxF
    ) else (
        echo [SKIP]   %%~nxF (not found or already deleted)
    )
)

echo.
echo ================================================================
echo Cleanup complete! Running Maven compile to verify...
echo ================================================================

cd /d "D:\git\algebraphysicsflows\groupimp"
mvn clean compile -q 2>&1

if errorlevel 1 (
    echo.
    echo [!] COMPILE FAILED - see above errors for details
    pause
) else (
    echo.
    echo [✓] BUILD SUCCESSFUL!
    pause
)
