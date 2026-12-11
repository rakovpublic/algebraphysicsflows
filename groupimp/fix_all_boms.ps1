# Fix UTF-8 BOM files - Process each file
$files = @(
    "analytic\FourierAlgebra.java",
    "graphtheory\GraphAlgebra.java", 
    "modularforms\ModularFormAlgebra.java",
    "modularforms\ThetaFunctionAlgebra.java",
    "numbertheory\RiemannZetaAlgebra.java",
    "settheory\SetTheoryAlgebra.java"
)

foreach($file in $files) {
    Write-Host "Processing: $file" -ForegroundColor Cyan
    
    $fullPath = Join-Path "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete" $file
    
    if(Test-Path $fullPath) {
        # Read bytes from position 1 (skip first byte which is BOM)
        try {
            $bytesFromByte1 = [System.IO.File]::ReadAllBytes($fullPath, 1)
            
            # Write clean content back (without BOM)
            [System.IO.File]::WriteAllBytes($fullPath, $bytesFromByte1)
            
            # Verify fix worked
            $firstByte = [System.IO.File]::ReadByte($fullPath, 0)
            Write-Host "  FIXED: Removed BOM (was EF, now: $($firstByte.ToString('X').PadLeft(2,'0')))" -ForegroundColor Green
        } catch {
            Write-Host "  Error processing $file: $_" -ForegroundColor Red
        }
    } else {
        Write-Host "  File not found: $fullPath" -ForegroundColor Yellow
    }
}

Write-Host "`nAll BOM fixes complete!" -ForegroundColor Green
