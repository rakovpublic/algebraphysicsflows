# Final compilation fix for Algebra Physics Flow project
$basePath = "D:/git/algebraphysicsflows/groupimp"

Write-Host "=" * 80 -ForegroundColor Cyan
Write-Host "FINAL COMPILE FIX SCRIPT" -ForegroundColor Cyan
Write-Host "=" * 80 -ForegroundColor Cyan

# Helper: fix a single file
function Fix-FileContent {
    param([string]$filePath)
    
    try {
        $content = Get-Content -Path $filePath -Raw
        
        # Replace all generic type references with raw types
        if ($content -match 'Domain<T>') {
            $content = $content -replace '\bDomain<T>\b', 'Domain'
        }
        
        if ($content -match 'FiniteSet<T>') {
            $content = $content -replace '\bFiniteSet<T>\b', 'FiniteSet'
        }
        
        if ($content -match 'FiniteFunction<T>') {
            $content = $content -replace '\bFiniteFunction<T>\b', 'FiniteFunction'
        }
        
        if ($content -match 'Algebra<T>') {
            $content = $content -replace '\bAlgebra<T>', 'Algebra'
        }
        
        if ($content -match 'IAlgebraItem<T>') {
            $content = $content -replace '\bIAlgebraItem<T>\b', 'IAlgebraItem'
        }
        
        # Fix extends clause for Algebra (but not declarations)
        $content = $content -replace '(?<!class|interface)\bextends\s+Algebra<T>', 'extends Algebra'
        
        return [bool]$content -ne ''
    } catch {
        Write-Host "  ERROR processing file: $_" -ForegroundColor Red
        return $false
    }
}

# Fix missing imports in msc03 files (add import algebra.Algebra)
$msc03Files = Get-ChildItem -Path "$basePath/algebra/msc03/*.java" -Filter "*.java" -ErrorAction SilentlyContinue

foreach ($file in $msc03Files) {
    $content = Get-Content -Path $file.FullName -Raw
    
    if ($content -notmatch 'import algebra.Algebra;') {
        # Check if it already imports Algebra without semicolon (in class declaration)
        if ($content -notmatch 'class Algebra\b') {
            Write-Host "Adding import algebra.Algebra to: $($file.Name)" -ForegroundColor Yellow
            $content = $content + "`nimport algebra.Algebra;"
            
            # Also add FieldExtension import for msc12 field theory
            if ($file.FullName -match 'msc12/FieldTheoryAlgebra\.java$') {
                $content = $content + "`nimport algebra.FieldExtension;"
            }
            
            Set-Content -Path $file.FullName -Value $content -Encoding UTF8
        }
    }
}

# Process all Java files to fix generic type references
Write-Host "`nProcessing all Java files for generic type fixes..." -ForegroundColor Cyan

$javaFiles = Get-ChildItem -Path "$basePath/src/main/java" -Recurse -Filter "*.java"

foreach ($file in $javaFiles) {
    Fix-FileContent $file.FullName
}

Write-Host "`nAll fixes applied!" -ForegroundColor Green
Write-Host "=" * 80 -ForegroundColor Cyan
