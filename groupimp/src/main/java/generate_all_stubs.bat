@echo off
setlocal enabledelayedexpansion

set "concrete_dir=D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"
set "classes_file=%concrete_dir%\all_concrete_classes.txt"
set "template_file=D:\git\algebraphysicsflows\groupimp\src\main\java\stubs_template.java"

:: Create template file first
(
echo package algebra.concrete;
echo.
echo import java.io.Serializable;
echo import algebra.Algebra;
echo import mathematics.core.SerializableCore;
echo.
echo /** Stub implementation. */
echo public abstract class CLASSNAME extends ConcreteAlgebra implements SerializableCore {
echo     private static final long serialVersionUID = 1L;
echo     
echo     protected Object element;
echo     protected int characteristic = 0;
echo     
echo     public CLASSNAME() {
echo     }
echo.
echo     @Override
echo     public int getDimension() {
echo         return -1;
echo     }
echo     
echo     @Override 
echo     public int getCharacteristic() {
echo         return characteristic;
echo     }
echo     
echo     @Override
echo     public boolean isFiniteDimensional() {
echo         return false;
echo     }
echo }
) > "%template_file%"

:: Read each class name and generate file
set /p "lines=" < "%classes_file%"

:: Create a batch script that will process each line
(
@echo off
for /f "usebackq delims=" %%A in ("%classes_file%") do (
    set "className=%%A"
    set "className=!className!"
    
    if "!className!"=="" continue
    
    echo Creating !className!.java...
    
    :: Create the file using temp variables to avoid FOR loop issues
    echo package algebra.concrete; > "%concrete_dir!\!className!.java"
    echo. >> "%concrete_dir!\!className!.java"
    echo import java.io.Serializable; >> "%concrete_dir!\!className!.java"
    echo import algebra.Algebra; >> "%concrete_dir!\!className!.java"
    echo import mathematics.core.SerializableCore; >> "%concrete_dir!\!className!.java"
    echo. >> "%concrete_dir!\!className!.java"
    echo /** Stub implementation. */ >> "%concrete_dir!\!className!.java"
    echo public abstract class !className! extends ConcreteAlgebra implements SerializableCore { >> "%concrete_dir!\!className!.java"
    echo     private static final long serialVersionUID = 1L; >> "%concrete_dir!\!className!.java"
    echo     >> "%concrete_dir!\!className!.java"
    echo     protected Object element; >> "%concrete_dir!\!className!.java"
    echo     protected int characteristic = 0; >> "%concrete_dir!\!className!.java"
    echo     >> "%concrete_dir!\!className!.java"
    echo     public !className!() { >> "%concrete_dir!\!className!.java"
    echo     } >> "%concrete_dir!\!className!.java"
    echo. >> "%concrete_dir!\!className!.java"
    echo     @Override >> "%concrete_dir!\!className!.java"
    echo     public int getDimension() { >> "%concrete_dir!\!className!.java"
    echo         return -1; >> "%concrete_dir!\!className!.java"
    echo     } >> "%concrete_dir!\!className!.java"
    echo     >> "%concrete_dir!\!className!.java"
    echo     @Override  >> "%concrete_dir!\!className!.java"
    echo     public int getCharacteristic() { >> "%concrete_dir!\!className!.java"
    echo         return characteristic; >> "%concrete_dir!\!className!.java"
    echo     } >> "%concrete_dir!\!className!.java"
    echo     >> "%concrete_dir!\!className!.java"
    echo     @Override  >> "%concrete_dir!\!className!.java"
    echo     public boolean isFiniteDimensional() { >> "%concrete_dir!\!className!.java"
    echo         return false; >> "%concrete_dir!\!className!.java"
    echo     } >> "%concrete_dir!\!className!.java"
    echo } >> "%concrete_dir!\!className!.java"

    echo Done: !className!.java
)
@echo off
) > NUL

:: Run the generated batch script
"%concrete_dir%\generate_stubs_temp.bat" 2>&1 || (
    :: If above fails, try simpler approach - generate one by one
    for /f "usebackq delims=" %%A in ("%classes_file%") do (
        set "cls=%%A"
        cls=!cls!
        if "!cls!"=="" continue
        
        echo Generating !cls!.java...
        
        > "%concrete_dir!\!cls!.java" (
            echo package algebra.concrete;
            echo.
            echo import java.io.Serializable;
            echo import algebra.Algebra;
            echo import mathematics.core.SerializableCore;
            echo.
            echo /** Stub implementation. */
            echo public abstract class !cls! extends ConcreteAlgebra implements SerializableCore {
            echo     private static final long serialVersionUID = 1L;
            echo     
            echo     protected Object element;
            echo     protected int characteristic = 0;
            echo     
            echo     public !cls!() {
            echo     }
            echo.
            echo     @Override
            echo     public int getDimension() {
            echo         return -1;
            echo     }
            echo     
            echo     @Override 
            echo     public int getCharacteristic() {
            echo         return characteristic;
            echo     }
            echo     
            echo     @Override
            echo     public boolean isFiniteDimensional() {
            echo         return false;
            echo     }
            echo }
        )
        
        echo Created: !cls!.java
    )
)
