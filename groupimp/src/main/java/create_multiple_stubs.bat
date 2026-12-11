@echo off
setlocal enabledelayedexpansion

:: Create all concrete algebra stubs from a template approach
:: This batch file will create multiple files in sequence

set "base_path=D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

:: Function to create a stub file (run as sub-routine with different class name)
(
    echo Creating FiniteCategoryAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteCategoryAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteCategoryAlgebra() {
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
    ) > "!base_path!\FiniteCategoryAlgebra.java"
    echo Done: FiniteCategoryAlgebra.java
) > NUL

(
    echo Creating FiniteCoconeAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteCoconeAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteCoconeAlgebra() {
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
    ) > "!base_path!\FiniteCoconeAlgebra.java"
    echo Done: FiniteCoconeAlgebra.java
) > NUL

(
    echo Creating FiniteConeAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteConeAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteConeAlgebra() {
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
    ) > "!base_path!\FiniteConeAlgebra.java"
    echo Done: FiniteConeAlgebra.java
) > NUL

(
    echo Creating FiniteEquivalenceAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteEquivalenceAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteEquivalenceAlgebra() {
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
    ) > "!base_path!\FiniteEquivalenceAlgebra.java"
    echo Done: FiniteEquivalenceAlgebra.java
) > NUL

(
    echo Creating FiniteFunctorAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteFunctorAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteFunctorAlgebra() {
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
    ) > "!base_path!\FiniteFunctorAlgebra.java"
    echo Done: FiniteFunctorAlgebra.java
) > NUL

(
    echo Creating FiniteIntegerFunctionAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteIntegerFunctionAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteIntegerFunctionAlgebra() {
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
    ) > "!base_path!\FiniteIntegerFunctionAlgebra.java"
    echo Done: FiniteIntegerFunctionAlgebra.java
) > NUL

(
    echo Creating FiniteIntegerRelationAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteIntegerRelationAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteIntegerRelationAlgebra() {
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
    ) > "!base_path!\FiniteIntegerRelationAlgebra.java"
    echo Done: FiniteIntegerRelationAlgebra.java
) > NUL

(
    echo Creating FiniteMarkovAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteMarkovAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteMarkovAlgebra() {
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
    ) > "!base_path!\FiniteMarkovAlgebra.java"
    echo Done: FiniteMarkovAlgebra.java
) > NUL

(
    echo Creating FiniteNaturalTransformationAlgebra.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public abstract class FiniteNaturalTransformationAlgebra extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public FiniteNaturalTransformationAlgebra() {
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
    ) > "!base_path!\FiniteNaturalTransformationAlgebra.java"
    echo Done: FiniteNaturalTransformationAlgebra.java
) > NUL

(
    echo Creating ConcreteMathematics.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public class ConcreteMathematics extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public ConcreteMathematics() {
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
    ) > "!base_path!\ConcreteMathematics.java"
    echo Done: ConcreteMathematics.java
) > NUL

(
    echo Creating DynamicalStandardModelFlow.java...
    (
        echo package algebra.concrete;
        echo.
        echo import java.io.Serializable;
        echo import algebra.Algebra;
        echo import mathematics.core.SerializableCore;
        echo.
        echo /** Stub implementation. */
        echo public class DynamicalStandardModelFlow extends ConcreteAlgebra implements SerializableCore {
        echo     private static final long serialVersionUID = 1L;
        echo     
        echo     protected Object element;
        echo     protected int characteristic = 0;
        echo     
        echo     public DynamicalStandardModelFlow() {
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
    ) > "!base_path!\DynamicalStandardModelFlow.java"
    echo Done: DynamicalStandardModelFlow.java
) > NUL

echo Created 9 more stub files.
