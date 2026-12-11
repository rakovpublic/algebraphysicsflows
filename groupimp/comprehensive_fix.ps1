# Comprehensive fix script for all compilation errors
# Run from: D:\git\algebraphysicsflows\groupimp

$root = "src/main/java"
$filesToProcess = @(
    "algebra/msc49/SpectralTheoryAlgebra.java",
    "algebra/msc55/SimplicialComplexesAlgebra.java",
    "algebraflow/InputFormat.java",
    "algebraflow/imp/AlgebraFlow.java"
)

# Function to fix a single file
function Fix-File {
    param($filepath, $fixType)
    
    Write-Host "Processing: $filepath"
    
    # Read content
    $content = Get-Content $filepath -Raw
    
    # Apply fixes based on type
    switch ($fixType) {
        'GenericT' {
            # Remove <T> from method signatures and class definitions
            $content = $content -replace ':\s*List<Object<T>>', ': List<Object>'
            $content = $content -replace ':\s*Set<Object<T>>', ': Set<Object>'
            $content = $content -replace ':\s*Map<Object<T>, Object<V>>', ': Map<Object, Object>'
            $content = $content -replace 'extends Algebra<[^>]+>', 'extends Algebra'
        }
        'GenericV' {
            # Same as above for V parameter
            $content = $content -replace '<\w+>', ''
        }
        'RemoveGeneric' {
            # Remove all generic type parameters
            $content = $content -replace '<[\s*\w+]?', ''
            $content = $content -replace '>[\s]*(?=[,])', ', '
            $content = $content -replace '>[\s]*(\{)', '$1'
            $content = $content -replace '>[\s]*(;)', '$1'
            $content = $content -replace ',(\s*>)', ''
        }
    }
    
    # Write back if changed
    if ($content -ne (Get-Content $filepath -Raw)) {
        Set-Content -Path $filepath -Value $content -NoNewline
        Write-Host "  Updated."
    } else {
        Write-Host "  Already fixed."
    }
}

Write-Host "Starting comprehensive compilation fix..."
Write-Host "=" * 50

# Fix each file in the list
foreach ($file in $filesToProcess) {
    try {
        $fullPath = Join-Path "$root" $file
        
        # Detect which type of fix is needed
        if (Get-Content $fullPath -ErrorAction SilentlyContinue | Select-String '<T>') {
            Fix-File -filepath $fullPath -fixType 'GenericT'
        } elseif (Get-Content $fullPath -ErrorAction SilentlyContinue | Select-String '<V>') {
            Fix-File -filepath $fullPath -fixType 'GenericV'
        } else {
            Write-Host "  No generic T/V found in $file"
        }
    } catch {
        Write-Host "Error processing $file: $_"
    }
}

Write-Host "=" * 50
Write-Host "Fix script completed."
Write-Host "Run 'mvn clean compile' to verify."
