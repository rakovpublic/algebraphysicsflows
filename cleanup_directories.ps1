# PowerShell script to clean up wrongly created directories and create correct stubs

Write-Host "Cleaning up wrong directory structure..." -ForegroundColor Yellow

# Remove wrongly created nested directories
$wrongPaths = @(
    "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete/algebra",
    "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/msc08/algebra"
)

foreach ($path in $wrongPaths) {
    if (Test-Path $path) {
        Remove-Item -Recurse -Force $path
        Write-Host "Removed: $path"
    }
}

# Also check and remove any incorrectly nested algebra directories
$baseAlgebra = "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra"
if (Test-Path $baseAlgebra) {
    $subdirs = Get-ChildItem -Path $baseAlgebra -Directory | Where-Object { $_.Name -like "*algebra*" }
    foreach ($dir in $subdirs) {
        if ($dir.FullName -notmatch "^D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/[\w]+/$") {
            Write-Host "Removing wrong directory: $($dir.FullName)"
            Remove-Item -Recurse -Force $dir.FullName
        }
    }
} else {
    Write-Host "$baseAlgebra does not exist"
}

Write-Host "Cleanup complete." -ForegroundColor Green
