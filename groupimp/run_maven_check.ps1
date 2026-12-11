param(
    [string]$projectPath = "D:\git\algebraphysicsflows\groupimp"
)

# Navigate to project directory
Set-Location $projectPath

# Check if Maven is available
Write-Host "=== MAVEN COMPILATION CHECK ===" -ForegroundColor Cyan
$mavenCheck = mvn -version 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "Maven version:" $mavenCheck.Trim() -ForegroundColor Green
} else {
    Write-Host "Maven not available. Error: $($mavenCheck)" -ForegroundColor Red
}

Write-Host ""
Write-Host "=== PROJECT STRUCTURE ===" -ForegroundColor Cyan

# List main source directory contents
$mainSrc = Join-Path $projectPath "src\main\java"
if (Test-Path $mainSrc) {
    Write-Host "Main source files:" -ForegroundColor Yellow
    Get-ChildItem -Path $mainSrc -Recurse -Filter "*.java" | Select-Object FullName | Format-Table -AutoSize
} else {
    Write-Host "Main source directory not found: $mainSrc" -ForegroundColor Red
}

# Compile the project
Write-Host ""
Write-Host "=== COMPILING PROJECT ===" -ForegroundColor Cyan
$mavenCompile = mvn clean compile 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "COMPILATION SUCCESSFUL!" -ForegroundColor Green
} else {
    Write-Host "COMPILATION FAILED!" -ForegroundColor Red
    Write-Host $mavenCompile | Select-Object -First 50
}
