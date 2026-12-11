# Script to inspect MSC Algebra implementations
$files = @(
    "groupimp/src/main/java/mathematics/numbers/MSC03Algebra.java",
    "groupimp/src/main/java/mathematics/numbers/MSC04Algebra.java",
    "groupimp/src/main/java/mathematics/numbers/MSC06Algebra.java",
    "groupimp/src/main/java/mathematics/numbers/MSC11Algebra.java",
    "groupimp/src/main/java/mathematics/numbers/MSC15Algebra.java"
)

foreach ($file in $files) {
    Write-Host "=== $file ===" 
    Get-Content $file | Select-Object -First 30
    Write-Host ""
}
