param(
    $Path = "D:/git/algebraphysicsflows/groupimp"
)

$mvn = Get-Command mvn -ErrorAction SilentlyContinue
if (-not $mvn) {
    Write-Host "Maven not found in PATH"
    return
}

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Algebra Physics Flows Compilation Test" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""

# Clean target directory if exists
if (Test-Path "$Path/target") {
    Remove-Item -Path "$Path/target" -Recurse -Force
    Write-Host "[CLEAN] Removed previous build artifacts" -ForegroundColor Yellow
}

Write-Host "Starting Maven clean compile..." -ForegroundColor Yellow
try {
    $output = & mvn clean compile 2>&1
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host ""
        Write-Host "==========================================" -ForegroundColor Green
        Write-Host "BUILD SUCCESS!" -ForegroundColor Green
        Write-Host "==========================================" -ForegroundColor Green
    } else {
        $lines = $output -split "`n"
        $errorLines = $null
        
        # Find error lines (containing ERROR or FAILURE)
        for ($i = 0; $i -lt $lines.Count; $i++) {
            if ($lines[$i] -match "ERROR|FAILURE") {
                $errorLines = $lines[$i..($i+5)]
                break
            }
        }
        
        Write-Host ""
        Write-Host "==========================================" -ForegroundColor Red
        Write-Host "BUILD FAILED!" -ForegroundColor Red
        Write-Host "==========================================" -ForegroundColor Red
        
        if ($errorLines) {
            Write-Host ""
            Write-Host "Error Details:" -ForegroundColor Yellow
            $errorLines | ForEach-Object { Write-Host $_ -ForegroundColor Red }
        } else {
            Write-Host "Output:" -ForegroundColor Yellow
            $lines | Select-Object -Last 50 | ForEach-Object { Write-Host $_ -ForegroundColor Gray }
        }
    }
} catch {
    Write-Host "Exception occurred: $_" -ForegroundColor Red
}

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Test completed." -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
