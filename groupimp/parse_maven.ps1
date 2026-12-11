param()

Set-Location "D:\git\algebraphysicsflows\groupimp"

Write-Host "=== MAVEN COMPILATION OUTPUT ===" -ForegroundColor Cyan
if (Test-Path "maven_output.txt") {
    Get-Content "maven_output.txt" | Select-Object -First 200
} else {
    Write-Host "Output file not found. Check if Maven was executed." -ForegroundColor Yellow
}

Write-Host ""
Write-Host "=== BUILD SUMMARY ===" -ForegroundColor Cyan
if (Test-Path "target") {
    $classes = Get-ChildItem -Path "target\classes" -Recurse -Filter "*.class" | Select-Object -First 10
    if ($classes.Count -gt 0) {
        Write-Host "Generated class files: $($classes.Count)" -ForegroundColor Green
    } else {
        Write-Host "No class files generated yet" -ForegroundColor Yellow
    }
} else {
    Write-Host "Target directory not found - compilation may have failed" -ForegroundColor Yellow
}
