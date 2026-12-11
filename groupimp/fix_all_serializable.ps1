param()

$rootDir = "src/main/java/algebra"
$issuesCount = 0

Get-ChildItem "$rootDir/*.java", "$rootDir/**/*.java" -File | ForEach-Object {
    $file = $_
    try {
        $content = Get-Content $file.FullName -Raw
        
        # Check for Serializable issues but skip our temporary scripts
        if ($file.Name -match '\.(ps1|sh|cmd)$') {
            return
        }
        
        if ($content -match 'import java\.io\.Serializable;') {
            Write-Host "Fixing: $($file.Name)" -ForegroundColor Yellow
            $fixed = $content -replace 'import java\.io\.Serializable;', 'import mathematics.core.SerializableCore;'
            Set-Content $file.FullName -Value $fixed -Encoding UTF8
            Write-Host "  Fixed import" -ForegroundColor Green
            
        } elseif ($content -match 'implements\s+Serializable(?![a-z])') {
            Write-Host "Fixing: $($file.Name)" -ForegroundColor Yellow
            $fixed = $content -replace 'implements\s+Serializable([^C]|$)', 'implements SerializableCore'
            Set-Content $file.FullName -Value $fixed -Encoding UTF8
            Write-Host "  Fixed implementation" -ForegroundColor Green
        }
        
    } catch {
        Write-Host "Error processing $($file.FullName): $_" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "Fix complete!" -ForegroundColor Cyan
