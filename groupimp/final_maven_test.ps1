# Final Compilation Test - Algebra Physics Flow
Write-Host "=== FINAL MAVEN COMPILATION TEST ===" -ForegroundColor Cyan

Set-Location "D:/git/algebraphysicsflows/groupimp"

Write-Host "`nStarting Maven clean compile..." -ForegroundColor Yellow

# Run Maven with output capture
$output = mvn clean compile 2>&1

Write-Host "`n=== MAVEN OUTPUT (last 30 lines) ===" -ForegroundColor Cyan
$output | Select-Object -Last 30

# Check for errors
if ($output -match "BUILD SUCCESS") {
    Write-Host "`n✓ BUILD SUCCESSFUL" -ForegroundColor Green
} elseif ($output -match "BUILD FAILURE") {
    Write-Host "`n✗ BUILD FAILED" -ForegroundColor Red
} else {
    # Look for compilation error patterns
    $errorCount = ($output | Measure-Object -String 'ERROR').Count
    $warningCount = ($output | Measure-Object -String 'WARNING').Count
    
    Write-Host "`nError mentions: $errorCount" -ForegroundColor Yellow
    Write-Host "Warning mentions: $warningCount" -ForegroundColor Yellow
    
    if ($errorCount -eq 0) {
        Write-Host "`n✓ No compilation errors found!" -ForegroundColor Green
    } else {
        Write-Host "`n✗ Compilation errors detected above" -ForegroundColor Red
    }
}
