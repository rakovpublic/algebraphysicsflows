# Compilation Fix Plan

## Current Situation

- Repository has Java source files in `groupimp/src/main/java/`
- Has pom.xml but no mvnw wrapper (Windows environment)
- Can compile Java files directly with javac if Maven is installed
- Alternative: Create simple build script to compile all sources

## Immediate Fixes Needed

### 1. Fix MSC Algebra Implementations

All MSC*Algebra classes need verification for:
- Extending imp.Algebra vs implementing algebra.Algebra
- Zero()/one() visibility (public)
- toString() signatures matching interface

### 2. Add Missing Field Implementation

Field.java is needed for MSC04 field extension theory.

### 3. Fix Java Version Compatibility

Pattern matching in instanceof not supported in Java 8 - need explicit casts.

## Step-by-Step Fix Plan

1. **Compile existing files to identify errors**
   - Use javac directly or install Maven
2. **Fix compilation errors one by one**
   - Start with core interface files
3. **Add missing Field implementation**
4. **Verify all MSC*Algebra implementations**
5. **Add property-based tests**
6. **Run verification suite**

## Commands for Windows

```powershell
# Check if javac exists
javac -version

# Compile core files first
cd groupimp/src/main/java/mathematics/core
javac AbstractAlgebra.java Domain.java MathTool.java Matrix.java Pair.java ...

# Then MSC implementations
cd ../numbers
javac MSC03Algebra.java MSC04Algebra.java ...

# Run tests
cd ../../../../groupimp/src/test/java
```

## Alternative: Create Batch Compiler Script

Create a script that compiles all source files in order of dependencies.
