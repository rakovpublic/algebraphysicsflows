# Check if Maven compilation succeeded
$mvnLogPath = "D:/git/algebraphysicsflows/mvn.log"

if (Test-Path $mvnLogPath) {
    Write-Host "Maven log exists." -ForegroundColor Green
    
    # Check for SUCCESS in the log
    if (Get-Content $mvnLogPath | Select-String "BUILD SUCCESS") {
        Write-Host "BUILD SUCCESSFUL!" -ForegroundColor Green
    } elseif (Get-Content $mvnLogPath | Select-String "BUILD FAILURE") {
        Write-Host "BUILD FAILED" -ForegroundColor Red
        
        # Show only error lines
        Write-Host ""
        Write-Host "Error summary:" -ForegroundColor Yellow
        Get-Content $mvnLogPath | Select-String "\[ERROR\]" | Select-Object -First 20
    }
}
