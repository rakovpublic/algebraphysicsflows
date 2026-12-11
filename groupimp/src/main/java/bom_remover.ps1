# BOM Remover Script
$basePath = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

$files = @(
    "analytic\FourierAlgebra.java",
    "graphtheory\GraphAlgebra.java", 
    "modularforms\ModularFormAlgebra.java",
    "modularforms\ThetaFunctionAlgebra.java",
    "numbertheory\RiemannZetaAlgebra.java",
    "settheory\SetTheoryAlgebra.java"
)

Write-Host "=== Starting BOM Removal ===" -ForegroundColor Cyan

foreach($file in $files) {
    Write-Host "`nProcessing: $file" -ForegroundColor Yellow
    
    $fullPath = Join-Path $basePath $file
    
    if(Test-Path $fullPath) {
        try {
            # Read file bytes
            $bytes = [System.IO.File]::ReadAllBytes($fullPath)
            
            # Check first byte for BOM (0xFEFF)
            Write-Host "  First byte: $($bytes[0].ToString('X').PadLeft(2,'0'))" -ForegroundColor Gray
            
            if ([int]$bytes[0] -eq 0xFEFF) {
                # Remove BOM and write back
                $cleanBytes = $bytes.Skip(1).ToArray()
                [System.IO.File]::WriteAllBytes($fullPath, $cleanBytes)
                Write-Host "  FIXED: Removed BOM from $file" -ForegroundColor Green
            } else {
                Write-Host "  No BOM found (byte: $($bytes[0].ToString('X')))" -ForegroundColor Gray
            }
        } catch {
            Write-Host "  ERROR: $_.Exception.Message" -ForegroundColor Red
        }
    } else {
        Write-Host "  File not found: $fullPath" -ForegroundColor Yellow
    }
}

Write-Host "`n=== BOM Removal Complete ===" -ForegroundColor Cyan
