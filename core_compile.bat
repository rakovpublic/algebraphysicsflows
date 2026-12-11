@echo off
setlocal enabledelayedexpansion

cd /d "D:\git\algebraphysicsflows"

echo ========================================
echo Compiling Core Algebra Dependencies
echo ========================================
echo.

REM Step 1: Compile algebra interface first
echo [Step 1] Compiling algebra.Algebra.java...
if exist groupimp\src\main\java\algebra\Algebra.java (
    javac /nologo -d . groupimp\src\main\java\algebra\Algebra.java 2>&1 | findstr /v "^$"
) else (
    echo [SKIP] Algebra.java not found
)
echo.

REM Step 2: Compile concrete algebra
echo [Step 2] Compiling ConcreteAlgebra.java...
if exist groupimp\src\main\java\algebra\ConcreteAlgebra.java (
    javac /nologo -d . groupimp\src\main\java\algebra\ConcreteAlgebra.java 2>&1 | findstr /v "^$"
) else (
    echo [SKIP] ConcreteAlgebra.java not found  
)
echo.

REM Step 3: Compile abstract algebra
echo [Step 3] Compiling AbstractAlgebra.java...
if exist groupimp\src\main\java\mathematics\core\AbstractAlgebra.java (
    javac /nologo -d . groupimp\src\main\java\mathematics\core\AbstractAlgebra.java 2>&1 | findstr /v "^$"
) else (
    echo [SKIP] AbstractAlgebra.java not found
)
echo.

REM Step 4: Compile MathTool and dependencies
echo [Step 4] Compiling MathTool.java and core utilities...
javac /nologo -d . groupimp\src\main\java\mathematics\core\MathCategory.java 2>&1 | findstr /v "^$"
javac /nologo -d . groupimp\src\main\java\mathematics\core\Domain.java 2>&1 | findstr /v "^$"
javac /nologo -d . groupimp\src\main\java\mathematics\core\Matrix.java 2>&1 | findstr /v "^$"
javac /nologo -d . groupimp\src\main\java\mathematics\core\Pair.java 2>&1 | findstr /v "^$"
javac /nologo -d . groupimp\src\main\java\mathematics\core*MathTool.java 2>&1 | findstr /v "^$"
echo.

REM Step 5: Compile core operations
echo [Step 5] Compiling core operation utilities...
javac /nologo -d . groupimp\src\main\java\mathematics\core*UnaryOperation.java 2>&1 | findstr /v "^$"
javac /nologo -d . groupimp\src\main\java\mathematics\core*BinaryOperation.java 2>&1 | findstr /v "^$"
javac /nologo -d . groupimp\src\main\java\mathematics\core*NullaryOperation.java 2>&1 | findstr /v "^$"
echo.

echo ========================================
echo Core Dependencies Compilation Complete
echo ========================================
echo.
dir /b *.class >nul 2>&1
if exist *.class (
    echo Compiled classes: %*.class
) else (
    echo No .class files found in current directory
)
echo.

endlocal
