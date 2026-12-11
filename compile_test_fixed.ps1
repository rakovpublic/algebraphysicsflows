param()

# Set up environment
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "C:\Program Files\Java\jdk-17\bin;" + $env:PATH

Write-Host "=== Maven Compilation Test ===" -ForegroundColor Cyan
Write-Host ""

cd "D:/git/algebraphysicsflows/groupimp"

# Run Maven and capture output
$mvnLog = "$env:TEMP/maven_build.log"
& mvn clean compile >> $mvnLog 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "BUILD SUCCESSFUL!" -ForegroundColor Green
} else {
    Write-Host "BUILD FAILED with exit code $($LASTEXITCODE)" -ForegroundColor Red
    Write-Host ""
    Write-Host "=== Error Output (last 200 lines) ===" -ForegroundColor Red
    $lines = Get-Content $mvnLog | Select-Object -Last 200
    foreach ($line in $lines) {
        if ($line -match "ERROR|FAILURE") {
            Write-Host $line -ForegroundColor Red
        } else if ($line -match "error:") {
            Write-Host $line -ForegroundColor Yellow
        }
    }
}

Write-Host ""
Write-Host "=== Test Complete ===" -ForegroundColor Cyan
