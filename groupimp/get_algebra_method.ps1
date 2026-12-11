param()

$algebraDir = "src/main/java/algebra/concrete"

Write-Host "=== Checking for Missing getAlgebra() Methods ===" -ForegroundColor Cyan
Write-Host ""

# Get all .java files (skip subdirectories and our test scripts)
$files = @(Get-ChildItem "$algebraDir/*.java", 
               $algebraDir/**/*.java | Where-Object { $_.Name -notmatch '\.(ps1|sh)$' } |
           Sort-Object FullName)

$totalFiles = $files.Count
Write-Host "Total Java files: $totalFiles" -ForegroundColor Gray
Write-Host ""

$missingGetAlgebra = @()

foreach ($file in $files) {
    try {
        $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
        
        # Only process the main directory files (not subdirectories) 
        if (-not ($file.DirectoryName -match '\d+$')) {
            continue
        }
        
        $content = Get-Content $file.FullName -Raw
        
        # Check if implements SerializableCore and has getAlgebra() method
        $hasSerializableCore = $content -match 'implements\s+SerializableCore'
        
        # Check for getAlgebra() method in class body
        # Look for: public Algebra getAlgebra() { ... }
        $hasGetAlgebraMethod = [regex]::Matches($content, '(?<![a-z0-9_\W])public\s+(?:static\s+)?(?:<[^>]*>\s*)?Algebra\s+getAlgebra\(\)')
        
        if ($hasSerializableCore -and $hasGetAlgebraMethod.Count -eq 0) {
            Write-Host "MISSING getAlgebra(): $name" -ForegroundColor Red
            $missingGetAlgebra += $name
            
            # Add the method implementation
            $newCode = '
            /**
             * Returns the algebra this class implements.
             */
            public Algebra getAlgebra() {
                // Return the algebra field or compute it if needed
                return algebra;
            }
            '
            
            # Try to find where to insert - after the constructor usually works best
            $insertPos = ($content | Select-String -Pattern '^    [A-Z]\w+\s+(?:extends|implements).*\{$').Matches[0].Index
            
            if ($insertPos -ge 0) {
                # Insert after class declaration
                $newContent = $content.Insert($insertPos + 1, $newCode.TrimEnd())
                if ($content -ne $newContent) {
                    Set-Content -Path $file.FullName -Value $newContent -Encoding UTF8
                    Write-Host "  Added getAlgebra() method to: $name" -ForegroundColor Green
                }
            }
        } else {
            Write-Host "OK: $name ($(if($hasSerializableCore){'implements SerializableCore '}else{'does NOT implement SerializableCore '})$(if($hasGetAlgebraMethod.Count -gt 0){'has getAlgebra()'}else{'no getAlgebra() method yet'}))" -ForegroundColor Gray
        }
        
    } catch {
        Write-Host "ERROR processing $($file.FullName): $_" -ForegroundColor Red
    }
}

Write-Host "`n=== Summary ===" -ForegroundColor Cyan
if ($missingGetAlgebra.Count -eq 0) {
    Write-Host "All files have getAlgebra() methods!" -ForegroundColor Green
} else {
    Write-Host "Files missing getAlgebra(): $($missingGetAlgebra -join ', ')" -ForegroundColor Yellow
}
