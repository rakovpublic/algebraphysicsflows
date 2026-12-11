@echo off
setlocal EnableDelayedExpansion

cd /d "D:\git\algebraphysicsflows\groupimp"

REM Files to fix
for %%F in (analytic\FourierAlgebra.java graphtheory\GraphAlgebra.java modularforms\ModularFormAlgebra.java modularforms\ThetaFunctionAlgebra.java numbertheory\RiemannZetaAlgebra.java settheory\SetTheoryAlgebra.java) do (
    echo Processing %%F...
    
    REM Read file as binary and process in PowerShell inline
    powershell -Command "
        \$file = '%~dp0%%F'
        \$bytes = [System.IO.File]::ReadAllBytes(\$file)
        Write-Host \"File: %%F, First byte: 0x([int]\$bytes[0])\"
        
        if ([int]\$bytes[0] -eq 0xFEFF) {
            # Remove first byte (BOM) and write back
            \$cleanBytes = \$bytes.Skip(1).ToArray()
            [System.IO.File]::WriteAllBytes(\$file, \$cleanBytes)
            Write-Host \"  FIXED BOM in %%F\"
        } else {
            Write-Host \"  No BOM to remove\"
        }
    " 2>&1
)

echo All files processed!
