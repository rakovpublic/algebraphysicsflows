# Final Comprehensive Fix Script - PowerShell
# Runs in: D:\git\algebraphysicsflows\groupimp

$root = "src/main/java"

Write-Host "==============================================" -ForegroundColor Cyan
Write-Host "Final Compilation Error Fix" -ForegroundColor Yellow  
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host ""

# Function to fix generic type parameters in a file
function Fix-GenericTypes {
    param($filepath)
    
    $content = Get-Content $filepath -Raw
    
    # Remove generic type parameters from method signatures
    $content = $content -replace ':\s*List<Object<T>>', ': List<Object>'
    $content = $content -replace ':\s*Set<Object<T>>', ': Set<Object>'
    $content = $content -replace ':\s*Map<Object<T>, Object<V>>', ': Map<Object, Object>'
    
    # Remove extends Algebra<T>
    $content = $content -replace 'extends\s+Algebra<\w+\s*>', 'extends Algebra'
    
    # Fix List<T> type declarations  
    $content = $content -replace 'List<Object<T>>', 'List<Object>'
    $content = $content -replace 'Set<Object<T>>', 'Set<Object>'
    
    return $content
}

# Process each file that needs fixing
$filesToProcess = @(
    "algebra/msc06/LatticeOrderTheoryAlgebra.java",
    "algebra/msc49/SpectralTheoryAlgebra.java", 
    "algebraflow/IPhysicsFlow.java",
    "mathematics/foundations/FiniteFunction.java",
    "mathematics/foundations/Relation.java",
    "mathematics/probability/FiniteDistribution.java"
)

foreach ($file in $filesToProcess) {
    $fullPath = Join-Path $root $file
    
    Write-Host "Processing: $file" -NoNewline
    try {
        if (Test-Path $fullPath) {
            $content = Get-Content $fullPath -Raw
            $fixed = Fix-GenericTypes -filepath $fullPath
            
            if ($content -ne $fixed) {
                Set-Content -Path $fullPath -Value $fixed -NoNewline
                Write-Host " Fixed" -ForegroundColor Green
            } else {
                Write-Host " Already fixed" -ForegroundColor Gray
            }
        } else {
            Write-Host " Not found" -ForegroundColor Yellow
        }
    } catch {
        Write-Host " Error: $($_.Exception.Message)" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host "Next Step: Run Maven Compilation" -ForegroundColor Green  
Write-Host "Command: mvn clean compile" -ForegroundColor Gray
Write-Host "==============================================" -ForegroundColor Cyan
