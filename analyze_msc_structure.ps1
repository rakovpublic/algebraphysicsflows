param()

Write-Host "=== MSC2020 Implementation Analysis ===" -ForegroundColor Cyan
$mscPath = "D:/git/algebraphysicsflows/groupimp/src/main/java/mathematics/algebra/msc"

# List all msc directories
if (Test-Path $mscPath) {
    Write-Host ""
    Write-Host "[1] MSC directories found:" -ForegroundColor Yellow
    
    $dirs = Get-ChildItem -Path $mscPath -Directory | ForEach-Object { $_.Name }
    $dirs | ForEach-Object { Write-Host "  $($_.Substring(0,2)) (MSC$($_.Substring(0,2)))" }
    
    # Count Java files in each msc subdirectory
    Write-Host ""
    Write-Host "[2] Files per MSC directory:" -ForegroundColor Yellow
    
    foreach ($dir in $dirs) {
        $count = 0
        try {
            $dirPath = "$mscPath\$dir"
            if (Test-Path $dirPath) {
                $count = Get-ChildItem -Path $dirPath -Recurse -Filter "*.java" | Measure-Object | Select-Object -ExpandProperty Count
            }
        } catch {}
        
        # Determine category prefix
        $categoryNum = [int]$dir.Substring(1)
        $prefix = "MSC$($categoryNum)"
        
        if ($count -gt 0) {
            Write-Host "  $prefix: $count files" -ForegroundColor Green
        } else {
            Write-Host "  $prefix: 0 files (empty or not implemented)" -ForegroundColor Gray
        }
    }
    
} else {
    Write-Host ""
    Write-Host "[1] MSC directory does NOT exist at: $mscPath" -ForegroundColor Red
    Write-Host "  This is a major gap - MSC2020 structure needs to be created!" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "=== MSC Coverage Analysis Complete ===" -ForegroundColor Cyan
