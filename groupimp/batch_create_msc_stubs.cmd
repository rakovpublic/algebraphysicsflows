@echo off
setlocal enabledelayedexpansion

echo MSC03Algebra.java already exists or created

rem Create remaining MSC*Algebra stub files
for %%f in (09 10 13 16 21 23 24 25 27 29 30 31 32 33 36 37 38 39 40 42 43 44 45 48 50 52 56 59 61 63 64 65 66 67 68 69 71 72 73 74 75 76 77 78 79 80) do (
    set "name=MSC%%fAlgebra"
    echo Creating !name!.java
    echo package algebra.concrete;import java.io.Serializable;public class !name! implements algebra.Algebra, Serializable { private static final long serialVersionUID = 1L; private String name = "%%f"; private int characteristic = 0; private Object zero = new Zero(); private Object one = new One(); public !name!() {} @Override public String getName() { return name; } public void setCharacteristic(int c) { characteristic = c; } @Override public Object zero() { if (zero == null) zero = new Zero(); return zero; } @Override public Object one() { if (one == null) one = new One(); return one; } private static class Zero implements Serializable {} private static class One implements Serializable {} } > "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete/!name!.java"
)

echo All remaining MSC*Algebra stubs created!
endlocal
