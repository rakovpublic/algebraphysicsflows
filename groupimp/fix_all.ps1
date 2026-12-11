# Batch fix all Java files - replace generic type parameters with raw types

$basePath = "D:/git/algebraphysicsflows/groupimp"
$filesFixed = 0

Get-ChildItem -Path "$basePath/src/main/java" -Recurse -Filter "*.java" | ForEach-Object {
    $filePath = $_.FullName
    
    # Read file content
    try {
        $content = Get-Content -Path $filePath -Raw -Encoding UTF8
        
        # Replace Domain<T> with Domain (not in class declarations)
        if ($content -match 'Domain<T>') {
            $content = $content -replace 'Domain<T>\b', 'Domain', "UTF8"
            Write-Host "  Fixed: $($_.Name)" -ForegroundColor Green
            Set-Content -Path $filePath -Value $content -Encoding UTF8
            $filesFixed++
        }
        
    } catch {
        Write-Host "  ERROR: $_" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "Files fixed: $filesFixed" -ForegroundColor Cyan
