param()

# Set environment
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "C:\Program Files\Java\jdk-17\bin;" + $env:PATH

Write-Host "=== Step 1: Maven Compilation Check ===" -ForegroundColor Cyan
Write-Host ""

cd "D:/git/algebraphysicsflows/groupimp"

# Run Maven build
Write-Host "Running: mvn clean compile" -ForegroundColor Yellow
$mvnLog = "$env:TEMP/maven_build.log"
& mvn clean compile >> $mvnLog 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "=== BUILD SUCCESSFUL! ===" -ForegroundColor Green
    
    # Count compiled classes
    try {
        $classCount = Get-ChildItem "$PSScriptRoot\target\classes" -Filter "*.class" | Measure-Object | Select-Object -ExpandProperty Count
        if ($classCount) {
            Write-Host "Compiled classes: $classCount" -ForegroundColor Yellow
        }
    } catch {}
    
} else {
    Write-Host ""
    Write-Host "=== BUILD FAILED ===" -ForegroundColor Red
    
    # Extract and display errors
    Write-Host ""
    Write-Host "Error output (relevant lines):" -ForegroundColor Red
    
    $lines = Get-Content $mvnLog | Select-Object -Last 300
    
    foreach ($line in $lines) {
        if ($line -match "ERROR|error:|BUILD FAILURE") {
            Write-Host $line -ForegroundColor Yellow
        }
    }
}

Write-Host ""
Write-Host "=== Step Complete ===" -ForegroundColor Cyan
