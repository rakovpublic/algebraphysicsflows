param()

$algebraDir = "src/main/java/algebra/concrete"

Write-Host "=== FIX 1: Serializable -> SerializableCore ===" -ForegroundColor Cyan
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
        $content = Get-Content $file.FullName -Raw
        
        # Check for import java.io.Serializable;
        if ($content -match 'import java\.io\.Serializable;') {
            $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
            Write-Host "FIXING: $name" -ForegroundColor Yellow
            
            # Replace the import only
            $fixedContent = $content -replace 'import java\.io\.Serializable;', 'import mathematics.core.SerializableCore;'
            
            if ($content -ne $fixedContent) {
                Set-Content -Path $file.FullName -Value $fixedContent -Encoding UTF8
                Write-Host "  Applied: import fix" -ForegroundColor Green
            } else {
                Write-Host "  No change needed" -ForegroundColor Gray
            }
        }
        
        # Check for Serializable without Core in implementation (but NOT after fixing the import)
        if ($content -match 'implements\s+Serializable(?![a-z])' -and 
            $content -notmatch 'import java\.io\.Serializable;') {
            
            $name = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
            Write-Host "FIXING: $name" -ForegroundColor Yellow
            
            # Replace implementation
            $fixedContent = $content -replace 'implements\s+Serializable([^C]|$)', 'implements SerializableCore'
            
            if ($content -ne $fixedContent) {
                Set-Content -Path $file.FullName -Value $fixedContent -Encoding UTF8
                Write-Host "  Applied: implementation fix" -ForegroundColor Green
            } else {
                Write-Host "  No change needed" -ForegroundColor Gray
            }
        }
        
    } catch {
        Write-Host "ERROR processing $($file.FullName): $_" -ForegroundColor Red
    }
}

Write-Host "`n=== Serializable fix complete ===" -ForegroundColor Cyan
