param()

$algebraDir = "src/main/java/algebra/concrete"

Write-Host "=== FIX 2: .algebra() -> getAlgebra() ===" -ForegroundColor Cyan
Write-Host ""

# Get all .java files (skip subdirectories and our test scripts)
$files = @(Get-ChildItem "$algebraDir/*.java", 
               $algebraDir/**/*.java | Where-Object { $_.Name -notmatch '\.(ps1|sh)$' } |
           Sort-Object FullName)

$totalFiles = $files.Count
Write-Host "Total Java files: $totalFiles" -ForegroundColor Gray
Write-Host ""

foreach ($file in $files) {
    try {
        $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
        
        # Only process the main directory files (not subdirectories) 
        if (-not ($file.DirectoryName -match '\d+$')) {
            continue
        }
        
        $content = Get-Content $file.FullName -Raw
        
        # Pattern matching: We need to replace patterns like:
        # unary("negate",algebra(),algebra(),false,RationalDixonZ2::negate);
        # But NOT truth.algebra(), rationals.algebra(), vectors.algebra(), etc.
        
        # Check what .algebra() patterns exist in the file
        $allAlgebraMatches = [regex]::Matches($content, '\b\w+\.algebra\(\)') | Select-Object -First 5
        
        if ($allAlgebraMatches.Count -gt 0) {
            Write-Host "Checking: $name" -ForegroundColor Gray
            
            # Check each match to see which needs fixing
            foreach ($match in $allAlgebraMatches) {
                $matchedText = $match.Value
                
                # Skip field references (these are correct - they refer to OTHER objects' algebra methods)
                if ($matchedText -match '(truth|rationals|vectors|matrices|integers|rational|polynomials)\b\.algebra\(\)') {
                    # This is a field reference like truth.algebra() - CORRECT, don't change
                    continue
                }
                
                # Skip empty matches or null
                if ([string]::IsNullOrWhiteSpace($matchedText)) {
                    continue
                }
                
                # Check if it's a method call on self/this (needs fixing)
                # Pattern: word.algebra() where word is likely a parameter name like "algebra"
                # Look for: unary("name", algebra(), algebra(), ...) - these need to be getAlgebra()
                
                # Also check for explicit self.algebra(), this.algebra()
                if ($matchedText -match '(self|this)\.algebra\(\)') {
                    Write-Host "  -> REPLACE: $(($content | Select-String -Pattern 'self\.algebra\(\)' -Context 0,0).Context.Trim())" -ForegroundColor Yellow
                    $fixedContent = $content -replace '\b(algebra|self|this)\.algebra\(\)', 'getAlgebra()'
                    if ($content -ne $fixedContent) {
                        Set-Content -Path $file.FullName -Value $fixedContent -Encoding UTF8
                        Write-Host "    Fixed!" -ForegroundColor Green
                    }
                } else {
                    # Check for bare algebra() call (not preceded by specific field name)
                    if ($matchedText -eq 'algebra()') {
                        Write-Host "  -> REPLACE: $(($content | Select-String -Pattern 'algebra\(\)' -Context 0,0).Context.Trim())" -ForegroundColor Yellow
                        $fixedContent = $content -replace '\balgebra\(\)', 'getAlgebra()'
                        if ($content -ne $fixedContent) {
                            Set-Content -Path $file.FullName -Value $fixedContent -Encoding UTF8
                            Write-Host "    Fixed!" -ForegroundColor Green
                        }
                    } else {
                        # It's a field reference like truth.algebra(), rationals.algebra() - CORRECT
                        Write-Host "  -> Keep: $matchedText (field reference)" -ForegroundColor Gray
                    }
                }
            }
        }
        
    } catch {
        Write-Host "ERROR processing $($file.FullName): $_" -ForegroundColor Red
    }
}

Write-Host "`n=== .algebra() fix complete ===" -ForegroundColor Cyan
