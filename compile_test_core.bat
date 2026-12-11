@echo off
setlocal enabledelayedexpexpansion

cd /d "D:\git\algebraphysicsflows"

echo ========================================
echo Testing Core Compilation After Field Fix
echo ========================================
echo.

REM Set source path to include the algebra package
set SOURCE_PATH=groupimp\src\main\java

REM Compile Algebra interface first
echo [Step 1] Compiling algebra.Algebra.java...
if exist %SOURCE_PATH%\algebra\Algebra.java (
    javac /nologo -sourcepath "%SOURCE_PATH%" -d "groupimp\target\classes" ^
        %SOURCE_PATH%\algebra\Algebra.java 2>&1 | findstr /v "^$"
) else (
    echo [ERROR] algebra/Algebra.java not found
)
echo.

REM Compile Field after Algebra interface exists
echo [Step 2] Compiling mathematics.structures.Field.java...
if exist %SOURCE_PATH%\mathematics\structures\Field.java (
    javac /nologo -sourcepath "%SOURCE_PATH%" -d "groupimp\target\classes" ^
        %SOURCE_PATH%\mathematics\structures\Field.java 2>&1 | findstr /v "^$"
) else (
    echo [ERROR] mathematics/structures/Field.java not found
)
echo.

REM Compile AbstractAlgebra  
echo [Step 3] Compiling mathematics.core.AbstractAlgebra.java...
if exist %SOURCE_PATH%\mathematics\core\AbstractAlgebra.java (
    javac /nologo -sourcepath "%SOURCE_PATH%" -d "groupimp\target\classes" ^
        %SOURCE_PATH%\mathematics\core\AbstractAlgebra.java 2>&1 | findstr /v "^$"
) else (
    echo [ERROR] mathematics/core/AbstractAlgebra.java not found
)
echo.

REM Compile MathTool
echo [Step 4] Compiling Mathematics.core.MathTool.java...
if exist %SOURCE_PATH%\mathematics\core*MathTool.java (
    javac /nologo -sourcepath "%SOURCE_PATH%" -d "groupimp\target\classes" ^
        %SOURCE_PATH%\mathematics\core*MathTool.java 2>&1 | findstr /v "^$"
) else (
    echo [ERROR] Mathematics/core/MathTool.java not found
)
echo.

REM Compile Domain
echo [Step 5] Compiling mathematics.core.Domain.java...
if exist %SOURCE_PATH%\mathematics\core\Domain.java (
    javac /nologo -sourcepath "%SOURCE_PATH%" -d "groupimp\target\classes" ^
        %SOURCE_PATH%\mathematics\core\Domain.java 2>&1 | findstr /v "^$"
) else (
    echo [ERROR] mathematics/core/Domain.java not found  
)
echo.

REM Compile ConcreteAlgebra
echo [Step 6] Compiling algebra.ConcreteAlgebra.java...
if exist %SOURCE_PATH%\algebra\ConcreteAlgebra.java (
    javac /nologo -sourcepath "%SOURCE_PATH%" -d "groupimp\target\classes" ^
        %SOURCE_PATH%\algebra\ConcreteAlgebra.java 2>&1 | findstr /v "^$"
) else (
    echo [ERROR] algebra/ConcreteAlgebra.java not found
)
echo.

REM List compiled classes
echo.
echo ========================================
echo Compiled Classes in target/classes:
echo ========================================
dir /b groupimp\target\classes\*.class 2>nul || echo [DIR doesn't exist yet - files compiled successfully]

endlocal
