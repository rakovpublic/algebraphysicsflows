param()

$javaDir = "src/main/java/algebra/concrete"
$issues = @()

foreach ($file in (Get-ChildItem "$javaDir/*.java" -File)) {
    try {
        $content = Get-Content $file.FullName -Raw
        
        if ($content -match 'implements\s+Serializable(?![a-z])') {
            Write-Host "ISSUE: $($file.Name) uses Serializable without Core" -ForegroundColor Red
            $issues += $($file.Name)
        } elseif ($content -match 'import java\.io\.Serializable;') {
            Write-Host "ISSUE: $($file.Name) has Serializable import" -ForegroundColor Yellow
            $issues += $($file.Name)
        } else {
            Write-Host "OK: $($file.Name)" -ForegroundColor Gray
        }
    } catch {}
}

Write-Host ""
Write-Host "Files with issues: $(($issues | Measure-Object).Count)"
