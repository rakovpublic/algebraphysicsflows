param()

# Set up environment
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "C:\Program Files\Java\jdk-17\bin;" + $env:PATH

Write-Host "=== Maven Compilation Test ===" -ForegroundColor Cyan
Write-Host ""

cd "D:/git/algebraphysicsflows/groupimp"

# Run Maven and capture output
try {
    $mvnLog = "$env:TEMP/maven_build.log"
    & mvn clean compile >> $mvnLog 2>&1
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "BUILD SUCCESSFUL!" -ForegroundColor Green
        Write-Host ""
        
        # Check for any compilation warnings or notes
        $logContent = Get-Content $mvnLog -Raw
        
        # Count compiled classes
        $classCount = (Get-ChildItem "$PSScriptRoot\target\classes" -Filter "*.class" | Measure-Object).Count
        Write-Host "Compiled classes: $classCount" -ForegroundColor Yellow
        
    } else {
        Write-Host "BUILD FAILED with exit code: $($LASTEXITCODE)" -ForegroundColor Red
        Write-Host ""
        Write-Host "=== Error Output ===" -ForegroundColor Red
        $logContent = Get-Content $mvnLog
        $errorLines = $null
        
        # Extract error lines (last 200 lines to see errors)
        $lines = $logContent.Split("`n") | Select-Object -Last 200
        $lines | ForEach-Object {
            if ($_ -match "ERROR|FAILURE|BUILD FAILED") {
                Write-Host $_ -ForegroundColor Red
            } else if ($_ -match "error:") {
                Write-Host $_ -ForegroundColor Yellow
            }
        }
    }
} catch {
    Write-Host "Exception: $_" -ForegroundColor Red
}

Write-Host ""
Write-Host "=== Test Complete ===" -ForegroundColor Cyan
