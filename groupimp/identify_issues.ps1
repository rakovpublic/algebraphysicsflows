param()

$algebraDir = "src/main/java/algebra/concrete"

Write-Host "=== Identifying Issues in Algebra Files ===" -ForegroundColor Cyan
Write-Host ""

# Get all .java files (skip subdirectories and our test scripts)
$files = @(Get-ChildItem "$algebraDir/*.java", 
               $algebraDir/**/*.java | Where-Object { $_.Name -notmatch '\.(ps1|sh)$' } |
           Sort-Object FullName)

$totalFiles = $files.Count
Write-Host "Total Java files: $totalFiles" -ForegroundColor Gray
Write-Host ""

$issues = @()

foreach ($file in $files) {
    try {
        $content = Get-Content $file.FullName -Raw
        
        # Check for Serializable import/implementation issues
        if ($content -match 'import java\.io\.Serializable;') {
            $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
            $issues += [PSCustomObject]@{
                File = $name
                Issue = "uses java.io.Serializable import"
                Action = "Replace with mathematics.core.SerializableCore import"
            }
        }
        
        # Check for Serializable without Core in implementation
        if ($content -match 'implements\s+Serializable(?![a-z])') {
            $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
            $issues += [PSCustomObject]@{
                File = $name
                Issue = "implements Serializable (without Core suffix)"
                Action = "Change to implements SerializableCore"
            }
        }
        
    } catch {
        Write-Host "Error reading $($file.FullName): $_" -ForegroundColor Red
    }
}

# Check for .algebra() calls that should be getAlgebra()
foreach ($file in $files) {
    try {
        $content = Get-Content $file.FullName -Raw
        $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
        
        # Look for patterns: self.algebra(), this.algebra() but NOT truth.algebra(), rationals.algebra(), etc.
        $matches = [regex]::Matches($content, '(?<![a-z0-9_])(truth|rationals|vectors|matrices|integers|rational|polynomials)\b\.algebra\(\)')
        
        if ($matches.Count -eq 0) {
            # Check for self.algebra() calls
            $selfAlgebra = [regex]::Matches($content, '\bself\b\.algebra\(\)|\bthis\b\.algebra\(\)')
            
            if ($selfAlgebra.Count -gt 0) {
                $issues += [PSCustomObject]@{
                    File = $name
                    Issue = "$($selfAlgebra.Count) self.algebra() calls need getAlgebra()"
                    Action = "Replace self.algebra()/this.algebra() with getAlgebra()"
                }
            }
        } else {
            # Has field references like truth.algebra(), rationals.algebra() - these are correct
            $sampleMatch = [regex]::Matches($content, '\b\w+\.algebra\(\)')[0].Value
            Write-Host "File: $name has algebra() call pattern: $(($matches | Select-Object -First 1).Value)" -ForegroundColor Gray
        }
        
    } catch {
        # Ignore errors for files we can't read
    }
}

Write-Host "`n=== Issues Found ===" -ForegroundColor Cyan
if ($issues.Count -eq 0) {
    Write-Host "No issues found - all files look correct!" -ForegroundColor Green
} else {
    foreach ($issue in $issues) {
        Write-Host "  [$(($issues | Measure-Object).Count)] $($_.Issue)" -ForegroundColor Yellow
        Write-Host "     File: $($_.File)"
        Write-Host "     Action: $_.Action"
    }
}

Write-Host "`nTotal issues found: $($issues.Count)"
