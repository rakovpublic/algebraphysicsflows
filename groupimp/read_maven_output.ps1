param()

Set-Location "D:\git\algebraphysicsflows\groupimp"

Write-Host "=== MAVEN OUTPUT ===" -ForegroundColor Cyan
if (Test-Path "maven_output.txt") {
    Get-Content "maven_output.txt" | Format-Table -AutoSize
} else {
    Write-Host "Output file not found: maven_output.txt" -ForegroundColor Yellow
}
