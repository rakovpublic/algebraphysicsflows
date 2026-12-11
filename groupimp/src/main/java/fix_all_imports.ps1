# Fix all remaining algebraphysicsflows imports
$javaDir = "D:/git/algebraphysicsflows/groupimp/src/main/java"

Write-Host "=== Fixing algebraphysicsflows imports ===" -ForegroundColor Cyan

# List of files to process
$filesToFix = @(
    "algebra/AbstractAlgebra.java",
    "algebra/IAlgebraItem.java",
    "algebra/concrete/ConcreteMathematics.java",
    "algebra/concrete/IntegerRing.java",
    "algebra/concrete/NaturalSemiring.java",
    "algebraflow/IAlgebraFlow.java",
    "mathematics/adapters/LegacyAdapters.java",
    "mathematics/adapters/MapAdapter.java",
    "mathematics/probability/FiniteDistribution.java",
    "operations/simple/CustomMemberOperation.java",
    "operations/simple/ClosedOperation.java"
)

foreach ($relativePath in $filesToFix) {
    $fullPath = Join-Path $javaDir $relativePath
    
    # Check if file exists
    if (-not (Test-Path $fullPath)) {
        Write-Host "Skipping (not found): $relativePath" -ForegroundColor Yellow
        continue
    }
    
    # Read content
    try {
        $content = Get-Content $fullPath -Raw -Encoding UTF8
        
        # Remove algebraphysicsflows.Serializable imports
        $content = $content -replace 'import\s+algebraphysicsflows\.Serializable;', ''
        
        # Replace algebraphysicsflows.Outcome with mathematics.core.Outcome
        $content = $content -replace 'import\s+algebraphysicsflows\.Outcome;', 'import mathematics.core.Outcome;'
        
        # Write back if changed
        if ($content -ne (Get-Content $fullPath -Raw -Encoding UTF8)) {
            Set-Content $fullPath $content -NoNewline -Encoding UTF8
            Write-Host "Fixed: $relativePath" -ForegroundColor Green
        } else {
            Write-Host "Already fixed or no changes needed: $relativePath" -ForegroundColor Gray
        }
    } catch {
        Write-Host "Error processing $relativePath: $_" -ForegroundColor Red
    }
}

Write-Host "`n=== Fix complete ===" -ForegroundColor Cyan
