@echo off
REM Create all MSC stub files with consistent structure

set "root=D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

REM List of all MSC codes for concrete algebras
set "files=MSC03Algebra, MSC04Algebra, MSC05Algebra, MSC06Algebra, MSC07Algebra, MSC08Algebra"
for %%F in (%files%) do (
    echo Writing %%F...
    > "%root%\%%~nxF.java"
    echo package algebra.concrete; >> "%root%\%%~nxF.java"
    echo. >> "%root%\%%~nxF.java"
    echo import java.io.Serializable; >> "%root%\%%~nxF.java"
    echo import mathematics.core.SerializableCore; >> "%root%\%%~nxF.java"
    echo. >> "%root%\%%~nxF.java"
    echo /** MSC2020 category: %%F - Algebra structures for this category. */ >> "%root%\%%~nxF.java"
    echo public abstract class %%F extends Algebra implements SerializableCore { >> "%root%\%%~nxF.java"
    echo     protected int characteristic = 0; >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     public %%F() { this.characteristic = 0; } >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     @Override >> "%root%\%%~nxF.java"
    echo     public int getDimension() { return -1; } >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     @Override >> "%root%\%%~nxF.java"
    echo     public int getCharacteristic() { return characteristic; } >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     @Override >> "%root%\%%~nxF.java"
    echo     public boolean isFiniteDimensional() { return false; } >> "%root%\%%~nxF.java"
    echo } >> "%root%\%%~nxF.java"
)

echo Files written: 03-08 done, continue with others...

REM Write remaining files (11, 12F10, 14, 15Axx, 17Bxx, 18Exx, 19xxx, 20)
for %%F in (MSC11Algebra MSC14Algebra MSC20Algebra) do (
    echo Writing %%F...
    > "%root%\%%~nxF.java"
    echo package algebra.concrete; >> "%root%\%%~nxF.java"
    echo. >> "%root%\%%~nxF.java"
    echo import java.io.Serializable; >> "%root%\%%~nxF.java"
    echo import mathematics.core.SerializableCore; >> "%root%\%%~nxF.java"
    echo. >> "%root%\%%~nxF.java"
    echo /** MSC2020 category: %%F - Algebra structures for this category. */ >> "%root%\%%~nxF.java"
    echo public abstract class %%F extends Algebra implements SerializableCore { >> "%root%\%%~nxF.java"
    echo     protected int characteristic = 0; >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     public %%F() { this.characteristic = 0; } >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     @Override >> "%root%\%%~nxF.java"
    echo     public int getDimension() { return -1; } >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     @Override >> "%root%\%%~nxF.java"
    echo     public int getCharacteristic() { return characteristic; } >> "%root%\%%~nxF.java"
    echo >> "%root%\%%~nxF.java"
    echo     @Override >> "%root%\%%~nxF.java"
    echo     public boolean isFiniteDimensional() { return false; } >> "%root%\%%~nxF.java"
    echo } >> "%root%\%%~nxF.java"
)

echo Remaining files with xxx/xxx suffixes need manual handling via Python script...
REM Write special files
python "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete/create_special_stubs.py"

echo All stub files created!
pause
