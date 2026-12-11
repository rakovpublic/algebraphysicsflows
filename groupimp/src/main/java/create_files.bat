@echo off
setlocal enabledelayedexpansion

:: Read each line from the file and create corresponding Java files
set "classes_file=D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\all_concrete_classes.txt"
set "base_path=D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

for /f "usebackq delims=" %%a in ("%classes_file%") do (
    set "className=%%a"
    set "className=!className!"
    
    if "!className!"=="" continue
    
    echo Creating !className!.java...
    
    :: Write the file content line by line to avoid FOR loop escaping issues
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class !className! extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public !className!() {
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
    ) > "!base_path!\!className!.java"
    
    echo Done: !className!.java
)

echo.
echo All files created successfully.
