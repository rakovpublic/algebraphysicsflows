# Fix generic type references in Java files (PowerShell version)
$basePath = "D:/git/algebraphysicsflows/groupimp"

Write-Host "======================================================================" -ForegroundColor Cyan
Write-Host "FIXING GENERIC TYPE REFERENCES" -ForegroundColor Cyan
Write-Host "======================================================================" -ForegroundColor Cyan

# Files to skip (these have declarations, not just references)
$skipFiles = @(
    'algebra/Algebra.java',
    'algebra/FieldExtension.java', 
    'mathematics/foundations/FiniteSet.java',
    'mathematics/core/Domain.java',
    'algebra/imp/PhysicsItem.java',
    'example/ListInput.java'
)

# Find all Java files in src/main/java
$javaFiles = Get-ChildItem -Path "$basePath/src/main/java" -Filter "*.java" -Recurse

$count = 0

foreach ($file in $javaFiles) {
    $relativePath = $file.FullName.Replace($basePath, '').TrimStart('src').Replace('/', '.\')
    $filename = [System.IO.Path]::GetFileName($file.Name)
    
    # Skip files with declarations
    $shouldSkip = $false
    foreach ($skip in $skipFiles) {
        if ($filename -like "*$skip*") {
            $shouldSkip = $true
            break
        }
    }
    
    if ($shouldSkip) {
        continue
    }
    
    # Read file content
    try {
        $content = Get-Content -Path $file.FullName -Raw -Encoding UTF8
        
        # Skip already processed files (no generic references)
        $hasGenerics = $false
        if ($content -match 'Domain<T>') { $hasGenerics = $true }
        if ($content -match 'FiniteSet<T>') { $hasGenerics = $true }
        if ($content -match 'FiniteFunction<T>') { $hasGenerics = $true }
        if ($content -match 'Algebra<T>') { $hasGenerics = $true }
        if ($content -match 'IAlgebraItem<T>') { $hasGenerics = $true }
        
        if (-not $hasGenerics) { continue }
        
        Write-Host "Processing: $($file.FullName)" -ForegroundColor Yellow
        
        # Fix Domain<T> references (but not class declarations)
        $content = $content -replace '(?<!extends)Domain<T>\b', 'Domain', 'UTF8'
        
        # Fix FiniteSet<T> references  
        $content = $content -replace '(?<!extends)FiniteSet<T>\b', 'FiniteSet', 'UTF8'
        
        # Fix FiniteFunction<T> references
        $content = $content -replace '(?<!implements)FiniteFunction<T>\b', 'FiniteFunction', 'UTF8'
        
        # Fix Algebra<T> references in type positions (not declarations)
        $content = $content -replace '(?<!extends|implements)Algebra<T>', 'Algebra', 'UTF8'
        
        # Fix IAlgebraItem<T> references
        $content = $content -replace '(?<!extends|implements)IAlgebraItem<T>', 'IAlgebraItem', 'UTF8'
        
        # Write back if changed
        Set-Content -Path $file.FullName -Value $content -Encoding UTF8
        
        $count++
        Write-Host "  Modified: $($file.Name)" -ForegroundColor Green
        
    } catch {
        Write-Host "  ERROR processing $file: $_" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "======================================================================" -ForegroundColor Cyan
Write-Host "Total files modified: $count" -ForegroundColor Green
Write-Host "======================================================================" -ForegroundColor Cyan
