# Fix UTF-8 BOM files
$basis = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

$files = @(
    "analytic\FourierAlgebra.java",
    "graphtheory\GraphAlgebra.java", 
    "modularforms\ModularFormAlgebra.java",
    "modularforms\ThetaFunctionAlgebra.java",
    "numbertheory\RiemannZetaAlgebra.java",
    "settheory\SetTheoryAlgebra.java"
)

foreach($file in $files) {
    Write-Host "Processing: $file"
    
    $fullPath = Join-Path $basis $file
    
    if(Test-Path $fullPath) {
        # Read all bytes starting from byte 1 (skip first byte which is BOM)
        try {
            $bytesFromByte1 = [System.IO.File]::ReadAllBytes($fullPath, 1, 2147483640)
            
            # Write clean content back
            Set-Content -Path $fullPath -Value (New-Object byte[] ($bytesFromByte1.Length)) -Encoding Byte -NoNewline
            
            # Copy bytes back
            [System.IO.File]::WriteAllBytes($fullPath, $bytesFromByte1)
            
            Write-Host "  FIXED: Removed BOM from $file"
        } catch {
            Write-Host "  Error processing $file: $_.Exception.Message" -ForegroundColor Red
        }
    } else {
        Write-Host "  File not found: $fullPath"
    }
}
