@echo off
setlocal enabledelayedexpansion

:: List of concrete algebra class names to generate stubs for
:: Format: CLASSNAME - first line creates header, remaining lines append content

echo Generating all stub files...

:: Define the base template as a variable in batches
(
    echo Creating AlgebraFactories.java stub...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public class AlgebraFactories extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public AlgebraFactories() {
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
    ) > "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\AlgebraFactories.java"
    
    echo Done: AlgebraFactories.java
    
    echo Creating BooleanAlgebra.java stub...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class BooleanAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public BooleanAlgebra() {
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
    ) > "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete\BooleanAlgebra.java"
    
    echo Done: BooleanAlgebra.java

) > NUL

echo Template created.
