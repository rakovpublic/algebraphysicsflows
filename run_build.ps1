param(
    $Path = "D:/git/algebraphysicsflows/groupimp",
    $LogPath = "D:/git/algebraphysicsflows/build.log"
)

# Set environment variables
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "C:\Program Files\Java\jdk-17\bin;" + $env:PATH

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Algebra Physics Flows Maven Build" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""

$buildProcess = Start-Process -FilePath "mvn.cmd" -ArgumentList "clean", "compile" -Wait -PassThru -NoNewWindow

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "BUILD COMPLETED SUCCESSFULLY!" -ForegroundColor Green
    
    # Check if there were any compilation errors
    $buildLogPath = Join-Path -Path $env:TEMP -ChildPath "maven-build.log"
    if (Test-Path $buildLogPath) {
        $logContent = Get-Content $buildLogPath -ErrorAction SilentlyContinue
        if ($logContent) {
            $errorCount = ($logContent | Measure-Object -String "BUILD FAILURE").Count
            if ($errorCount -gt 0) {
                Write-Host ""
                Write-Host "Found $($errorCount) compilation error(s) in output" -ForegroundColor Yellow
                # Show last 100 lines
                $logContent | Select-Object -Last 100 | ForEach-Object { 
                    if ($_ -match "ERROR") { 
                        Write-Host $_ -ForegroundColor Red 
                    }
                }
            } else {
                Write-Host ""
                Write-Host "No compilation errors detected!" -ForegroundColor Green
            }
        }
    }
} else {
    Write-Host ""
    Write-Host "BUILD FAILED with exit code: $($LASTEXITCODE)" -ForegroundColor Red
}

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Build process completed." -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Output to log file
$output = Get-Content $env:TEMP\maven-build.log -ErrorAction SilentlyContinue | Select-Object -Last 200
if ($output) {
    Set-Content $LogPath $output -Force
}
