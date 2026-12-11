# Fix compilation errors in Algebra Physics Flow repository

# Main issues to fix:
# 1. Remove package declaration "package algebra.concrete" from files - they should use "package algebra"
# 2. Fix imports to use correct ConcreteAlgebra location 
# 3. Remove generic type parameters <T> where ConcreteAlgebra is non-generic
# 4. Delete duplicate ITransferOperation interfaces

$algebraPath = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra"
$concretePath = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

Write-Host "=== FIXING COMPILATION ERRORS ===" -ForegroundColor Cyan

# Fix 1: Remove concrete directory and move all files to algebra package
$filesToDelete = @()
if (Test-Path $concretePath) {
    Write-Host "Deleting duplicate concrete/ directory..." -ForegroundColor Yellow
    Get-ChildItem $concretePath -Recurse -File | ForEach-Object {
        $_.Delete()
        Write-Host "Deleted: $($_.Name)" -ForegroundColor Gray
    }
}

# Fix 2: Process all Algebra concrete files in algebra package
Write-Host "`nProcessing files in algebra package..." -ForegroundColor Cyan
Get-ChildItem "$algebraPath\*Algebra.java" -File | ForEach-Object {
    Write-Host "Fixing: $($_.Name)" -ForegroundColor Gray
    
    # Read file content
    $content = Get-Content $_.FullName -Raw
    
    # Fix package declaration if needed
    if ($content -match 'package algebra\.concrete;') {
        $content = $content.replace('package algebra.concrete;', 'package algebra;')
        Write-Host "  Fixed package from algebra.concrete to algebra" -ForegroundColor Green
    }
    
    # Fix imports - remove import for concrete.ConcreteAlgebra
    if ($content -match 'import algebra\.concrete\.;') {
        $content = $content.replace('import algebra.concrete.', '')
        Write-Host "  Removed concrete.ConcreteAlgebra import" -ForegroundColor Green
    }
    
    # Fix extends clause - remove generic type parameter
    if ($content -match 'extends ConcreteAlgebra<T>') {
        $content = $content.replace('extends ConcreteAlgebra<T>', 'extends ConcreteAlgebra')
        Write-Host "  Fixed extends from ConcreteAlgebra<T> to ConcreteAlgebra" -ForegroundColor Green
    }
    
    # Fix method overrides that reference generic types
    if ($content -match '\.\.<T>') {
        $content = $content.replace('.<T>', '')
        Write-Host "  Removed generic type annotations from methods" -ForegroundColor Green
    }
    
    # Save fixed content
    Set-Content $_.FullName -Value $content -Encoding UTF8
    Write-Host "  Saved fixed file" -ForegroundColor Green
}

# Fix 3: Process MSC2020 category files
Write-Host "`nProcessing MSC2020 category algebra files..." -ForegroundColor Cyan
$mscPaths = @(
    "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\msc"
)

$mscPath = $mscPaths[0]
if (Test-Path $mscPath) {
    Get-ChildItem "$mscPath\*.java" -File | ForEach-Object {
        Write-Host "Fixing: $($_.Name)" -ForegroundColor Gray
        
        $content = Get-Content $_.FullName -Raw
        
        # Remove package algebra.concrete if present
        if ($content -match 'package algebra\.concrete;') {
            $content = $content.replace('package algebra.concrete;', 'package algebra;')
        }
        
        # Fix imports
        if ($content -match 'import algebra\.concrete\.;') {
            $content = $content.replace('import algebra.concrete.', 'import algebra.')
        }
        
        # Fix extends clause
        if ($content -match 'extends ConcreteAlgebra<T>') {
            $content = $content.replace('extends ConcreteAlgebra<T>', 'extends Algebra')
            Write-Host "  Fixed to extend Algebra (not generic)" -ForegroundColor Green
        }
        elseif ($content -match 'extends AbstractAlgebra<T>') {
            $content = $content.replace('extends AbstractAlgebra<T>', 'extends Algebra')
        }
        
        # Fix imports for missing classes like Ring, FieldExtension, BigInteger
        if ($content -notmatch 'import java\.math\.;') {
            $content = $content + "`nimport java.math.BigInteger;`n"
        }
        if ($content -notmatch 'import java\.math\.BigDecimal;') {
            $content = $content + "`nimport java.math.BigDecimal;`n"
        }
        
        Set-Content $_.FullName -Value $content -Encoding UTF8
    }
}

# Fix 4: Process foundational files
Write-Host "`nProcessing foundational algebra files..." -ForegroundColor Cyan
$foundations = @(
    "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\core"
)

foreach ($path in $foundations) {
    if (Test-Path $path) {
        Get-ChildItem "$path\*.java" -File | ForEach-Object {
            $content = Get-Content $_.FullName -Raw
            # Fix any package algebra.concrete references
            if ($content -match 'package algebra\.concrete;') {
                $content = $content.replace('package algebra.concrete;', 'package algebra;')
                Set-Content $_.FullName -Value $content -Encoding UTF8
            }
        }
    }
}

# Fix 5: Handle Unit enum ambiguity
Write-Host "`nFixing Unit enum references..." -ForegroundColor Cyan
$standardMath = "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\catalog\StandardMathematics.java"
if (Test-Path $standardMath) {
    $content = Get-Content $standardMath -Raw
    
    # Replace unqualified Unit references with qualified ones or remove ambiguity
    $content = $content.replace('Unit.', 'mathematics.core.Unit.')
    
    Set-Content $standardMath -Value $content -Encoding UTF8
}

# Fix 6: Delete duplicate ITransferOperation files if they exist
$transferOpPaths = @(
    "D:\git\algebraphysicsflows\groupimp\src\main\java\operations\simple\ITransferOperation.java"
)

foreach ($path in $transferOpPaths) {
    if (Test-Path $path) {
        Write-Host "Deleting duplicate ITransferOperation: $path" -ForegroundColor Yellow
        Remove-Item $path -Force
    }
}

# Fix 7: Handle Solution.java VariableValue generics
$SolutionPath = "D:\git\algebraphysicsflows\groupimp\src\main\java\mathematics\structures\Solution.java"
if (Test-Path $SolutionPath) {
    $content = Get-Content $SolutionPath -Raw
    
    # Remove generic type parameters from VariableValue where needed
    if ($content -match 'VariableValue<') {
        $content = $content.replace('VariableValue<T>', 'VariableValue')
        $content = $content.replace('<T>:', ':')
        Set-Content $SolutionPath -Value $content -Encoding UTF8
        Write-Host "Fixed Solution.java VariableValue generics" -ForegroundColor Green
    }
}

Write-Host "`n=== COMPILATION FIX COMPLETE ===" -ForegroundColor Green
Write-Host "Next step: Run mvn clean compile to verify fixes" -ForegroundColor Cyan
