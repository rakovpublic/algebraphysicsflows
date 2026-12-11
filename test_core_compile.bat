@echo off
setlocal enabledelayedexpansion

cd /d "D:\git\algebraphysicsflows"

echo ========================================
echo Testing Core Compilation with Dependencies
echo ========================================
echo.

REM Find the correct package directory for compiled classes
if exist groupimp\src\main\java (
    echo [1] Found src/main/java directory
) else (
    echo [ERROR] src/main/java not found
    exit /b 1
)

REM Create output directory if needed
if not exist outdir mkdir outdir

REM Compile core algebra interface first
echo [2] Compiling algebra.Algebra.java...
if exist groupimp\src\main\java\algebra\Algebra.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\algebra\Algebra.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
    if %errorlevel%==0 (
        echo [OK] Algebra.java compiled
    ) else (
        echo [ERROR] Algebra.java compilation failed - check output above
    )
) else (
    echo [SKIP] algebra/Algebra.java not found
)
echo.

REM Compile MathCategory (used by MathTool)
echo [3] Compiling math category utilities...
if exist groupimp\src\main\java\mathematics\core*MathCategory.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\mathematics\core*MathCategory.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
) else (
    echo [SKIP] MathCategory.java not found or skipped
)
echo.

REM Compile Domain
echo [4] Compiling Domain.java...
if exist groupimp\src\main\java\mathematics\core\Domain.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\mathematics\core\Domain.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
) else (
    echo [SKIP] Domain.java not found
)
echo.

REM Compile Matrix
echo [5] Compiling Matrix.java...
if exist groupimp\src\main\java\mathematics\core*Matrix.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\mathematics\core*Matrix.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
) else (
    echo [SKIP] Matrix.java not found
)
echo.

REM Compile Pair
echo [6] Compiling Pair.java...
if exist groupimp\src\main\java\mathematics\core*Pair.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\mathematics\core*Pair.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
) else (
    echo [SKIP] Pair.java not found
)
echo.

REM Compile AbstractAlgebra
echo [7] Compiling AbstractAlgebra.java...
if exist groupimp\src\main\java\mathematics\core\AbstractAlgebra.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\mathematics\core\AbstractAlgebra.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
) else (
    echo [SKIP] AbstractAlgebra.java not found
)
echo.

REM Compile MathTool
echo [8] Compiling MathTool.java...
if exist groupimp\src\main\java\mathematics\core*MathTool.java (
    javac /nologo -sourcepath "groupimp\src\main\java" -d "outdir" ^
        groupimp\src\main\java\mathematics\core*MathTool.java 2>&1 | findstr /v "^$" | findstr /i "error" >nul
) else (
    echo [SKIP] MathTool.java not found
)
echo.

echo ========================================
echo Core compilation testing complete
echo ========================================
echo.
echo Check outdir/ for compiled .class files
dir /b outdir\*.class 2>nul

endlocal
