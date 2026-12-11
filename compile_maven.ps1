param(
    [string]$projectPath = "D:\git\algebraphysicsflows\groupimp"
)

# Navigate to project directory
Set-Location $projectPath

Write-Host "=== MAVEN COMPILATION CHECK ===" -ForegroundColor Cyan
Write-Host ""

# Compile the project
Write-Host "Running: mvn clean compile" -ForegroundColor Yellow
$mavenCompile = mvn clean compile -q 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "=== COMPILATION SUCCESSFUL ===" -ForegroundColor Green
} else {
    Write-Host "=== COMPILATION FAILED ===" -ForegroundColor Red
    Write-Host $mavenCompile | Select-Object -First 100
}

Write-Host ""
Write-Host "=== BUILD ARTIFACTS ===" -ForegroundColor Cyan
if (Test-Path "target") {
    Write-Host "Target directory exists:"
    Get-ChildItem -Path "target" -Recurse -ErrorAction SilentlyContinue | Select-Object FullName | Format-Table -AutoSize
} else {
    Write-Host "No target directory found" -ForegroundColor Yellow
}
