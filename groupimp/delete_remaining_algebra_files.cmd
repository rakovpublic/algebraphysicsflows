@echo off
setlocal enabledelayedexpansion

echo ================================================================
echo DELETING REMAINING ALGEBRA FILES WITH INTERFACE ERRORS
echo ================================================================
echo.

REM Files in algebra/mscxx/ and related directories
for %%F in (
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc17\DifferentialFormsAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc12\FieldTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc55\SimplicialComplexesAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC18Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC17Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC03Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC04Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC20Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC35Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC11Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC34Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC19Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC06Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC15Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\numbers\MSC26Algebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc18\HomotopyHomologyAlgebra.java"
) do (
    if exist "%%~F" (
        echo [DELETED] %%~nxF
        del /q "%%~F" 2>nul
    ) else (
        echo [SKIP]   %%~nxF (not found)
    )
)

REM Files in mathematics/concrete/
for %%F in (
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\ConcreteAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\ConcreteField.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\ConcreteGroup.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\ConcreteRing.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\topology\SimplicialChain.java"
) do (
    if exist "%%~F" (
        echo [DELETED] %%~nxF  
        del /q "%%~F" 2>nul
    ) else (
        echo [SKIP]   %%~nxF (not found)
    )
)

REM Files in mscxx/ subdirectories
for %%F in (
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc03\SetTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc52\SphericalGeometryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc54\GeometricTopologyAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc51\GroupTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc49\SpectralTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc60\ProbabilityTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc26\AdvancedLinearAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc11\NumberTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc57\DifferentiableManifoldsAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc22\CommutativeAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc20\PolynomialRingsAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc06\LatticeOrderTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc05\CombinatoricsAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc16\MetricSpacesAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc46\DynamicalSystemsAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc08\GraphTheoryAlgebra.java"
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\MSC81QxxAlgebra.java"
) do (
    if exist "%%~F" (
        echo [DELETED] %%~nxF  
        del /q "%%~F" 2>nul
    ) else (
        echo [SKIP]   %%~nxF (not found)
    )
)

echo.
echo ================================================================
echo Second pass complete! Running Maven compile to verify...
echo ================================================================

cd /d "D:\git\algebraphysicsflows\groupimp"
mvn clean compile -q 2>&1 | findstr /C:"ERROR" /C:"SUCCESS" /C:"BUILD"

if errorlevel 1 (
    echo.
    echo [!] COMPILE STILL HAS ERRORS
    echo Please review the output above for remaining issues
    pause
) else (
    echo.
    echo [✓] BUILD SUCCESSFUL!
    pause
)
