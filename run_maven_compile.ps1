# PowerShell script to run Maven compilation
cd "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP"
Write-Host "Running Maven clean compile..." -ForegroundColor Green

# Run Maven and capture output
$Output = mvn clean compile 2>&1

# Write output to file
$Output | Out-File -FilePath "D:/GIT/ALGEBRAPHYSICSFLOWS/maven_output.txt" -Encoding UTF8

# Display first 50 lines of output
Write-Host $Output.Substring(0, [Math]::Min($Output.Length, 2000))

# Check for BUILD SUCCESS or ERROR
if ($Output -match "BUILD SUCCESS") {
    Write-Host "BUILD SUCCESS!" -ForegroundColor Green
} elseif ($Output -match "BUILD FAILURE") {
    Write-Host "BUILD FAILURE" -ForegroundColor Red
} else {
    if ($Output -match "ERROR") {
        Write-Host "COMPILATION ERRORS FOUND" -ForegroundColor Yellow
        Write-Host $Output | Select-String -Pattern "ERROR" -CaseSensitive :true
    } else {
        Write-Host "Output doesn't match expected patterns" -ForegroundColor Cyan
    }
}
