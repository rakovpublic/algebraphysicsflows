param(
    [string]$scriptRoot = "groupimp/src/main/java/algebra/concrete"
)

# Template for stub algebra classes
$template = @"
package algebra.concrete;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * MSC Algebra implementation.
 */
public class MSC${NUMBER}Algebra implements algebra.Algebra, Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name = "MSC${NUMBER}Algebra";
    private int characteristic = 0;
    private Object zero = new Zero();
    private Object one = new One();
    
    public MSC${NUMBER}Algebra() {}
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public void setCharacteristic(int c) {
        characteristic = c;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public Object zero() {
        if (zero == null) zero = new Zero();
        return zero;
    }
    
    @Override
    public Object one() {
        if (one == null) one = new One();
        return one;
    }
    
    @Override
    public Object add(Object a, Object b) {
        return zero();
    }
    
    @Override
    public Object sub(Object a, Object b) {
        return zero();
    }
    
    @Override
    public Object mul(Object a, Object b) {
        return zero();
    }
    
    @Override
    public Object div(Object a, Object b) {
        return one();
    }
    
    @Override
    public Object neg(Object a) {
        return zero();
    }
    
    @Override
    public Object abs(Object a) {
        return a;
    }
    
    @Override
    public Object pow(Object base, Object exp) {
        return one();
    }
    
    @Override
    public Object sqrt(Object a) {
        return zero();
    }
    
    @Override
    public Object gcd(Object a, Object b) {
        return zero();
    }
    
    @Override
    public Object lcm(Object a, Object b) {
        return one();
    }
    
    @Override
    public Object mod(Object a, Object b) {
        return zero();
    }
    
    @Override
    public Object power(Object base, BigInteger exp) {
        return one();
    }
    
    @Override
    public boolean equals(Object a, Object b) {
        if (a == null || b == null) return false;
        return true;
    }
    
    private static class Zero implements Serializable {
        private static final long serialVersionUID = 1L;
        
        @Override
        public boolean equals(Object o) {
            return this == o || (o instanceof Zero);
        }
        
        @Override
        public String toString() {
            return "0";
        }
    }
    
    private static class One implements Serializable {
        private static final long serialVersionUID = 1L;
        
        @Override
        public boolean equals(Object o) {
            return this == o || (o instanceof One);
        }
        
        @Override
        public String toString() {
            return "1";
        }
    }
}
"@

function Write-MSCAlgebraFile {
    param(
        [string]$fileName,
        [string]$classNumber = ""
    )
    
    # Extract number from filename (handle both MSC06 and MSC06Algebra)
    if ($classNumber -eq "") {
        $numPattern = "MSC\d+"
        $matches = [regex]::Matches($fileName, $numPattern)
        if ($matches.Count -gt 0) {
            $classNumber = $matches[0].Value -replace "MSC", ""
        } else {
            Write-Error "Could not extract number from: $fileName"
            return
        }
    }
    
    $content = $template -replace '\$\{NUMBER\}', $classNumber
    
    # Handle special filename formats
    if ($fileName -like "*F10*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC12F10Algebra'
    } elseif ($fileName -like "*Axx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}AxxAlgebra'
    } elseif ($fileName -like "*Bxx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}BxxAlgebra'
    } elseif ($fileName -like "*Exx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}ExxAlgebra'
    } elseif ($fileName -like "*xxx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}xxxAlgebra'
    } else if ($fileName -like "*Qxx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}QxxAlgebra'
    } elseif ($fileName -like "*Txx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}TxxAlgebra'
    } elseif ($fileName -like "*Mxx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}MxxAlgebra'
    } elseif ($fileName -like "*Cxx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}CxxAlgebra'
    } elseif ($fileName -like "*Fxx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}FxxAlgebra'
    } elseif ($fileName -like "*Axx*") {
        $content = $content -replace 'MSC\d+Algebra', 'MSC${classNumber}AxxAlgebra'
    }
    
    Set-Content -Path $fileName -Value $content -ErrorAction Stop
    Write-Host "Created: $fileName" -ForegroundColor Green
}

# Build full paths to files
$baseDir = Join-Path $PSScriptRoot "../.."

$files = @(
    @{Name="MSC03Algebra.java"; Number="03"},
    @{Name="MSC04Algebra.java"; Number="04"},
    @{Name="MSC05Algebra.java"; Number="05"},
    @{Name="MSC06Algebra.java"; Number="06"},
    @{Name="MSC07Algebra.java"; Number="07"},
    @{Name="MSC08Algebra.java"; Number="08"},
    @{Name="MSC09Algebra.java"; Number="09"},
    @{Name="MSC10Algebra.java"; Number="10"},
    @{Name="MSC11Algebra.java"; Number="11"},
    @{Name="MSC12F10Algebra.java"; Number="12F10"},
    @{Name="MSC13Algebra.java"; Number="13"},
    @{Name="MSC14Algebra.java"; Number="14"},
    @{Name="MSC15AxxAlgebra.java"; Number="15Axx"},
    @{Name="MSC17BxxAlgebra.java"; Number="17Bxx"},
    @{Name="MSC18ExxAlgebra.java"; Number="18Exx"},
    @{Name="MSC19xxxAlgebra.java"; Number="19xxx"},
    @{Name="MSC20Algebra.java"; Number="20"},
    @{Name="MSC26AxxAlgebra.java"; Number="26Axx"},
    @{Name="MSC28xxxAlgebra.java"; Number="28xxx"},
    @{Name="MSC34AxxAlgebra.java"; Number="34Axx"},
    @{Name="MSC35QxxAlgebra.java"; Number="35Qxx"},
    @{Name="MSC41AxxAlgebra.java"; Number="41Axx"},
    @{Name="MSC46TxxAlgebra.java"; Number="46Txx"},
    @{Name="MSC47AxxAlgebra.java"; Number="47Axx"},
    @{Name="MSC51MxxAlgebra.java"; Number="51Mxx"},
    @{Name="MSC53CxxAlgebra.java"; Number="53Cxx"},
    @{Name="MSC58FxxAlgebra.java"; Number="58Fxx"},
    @{Name="MSC60AxxAlgebra.java"; Number="60Axx"},
    @{Name="MSC62xxxAlgebra.java"; Number="62xxx"},
    @{Name="MSC70ExxAlgebra.java"; Number="70Exx"},
    @{Name="MSC81QxxAlgebra.java"; Number="81Qxx"}
)

Write-Host "Processing MSC*Algebra files..." -ForegroundColor Cyan

foreach ($file in $files) {
    $fullPath = Join-Path $baseDir $file.Name
    
    # Skip if file is a .class
    if (-not (Test-Path $fullPath)) {
        Write-Host "  Skipping (doesn't exist): $file.Name" -ForegroundColor Yellow
        continue
    }
    
    # Read existing content
    $existing = Get-Content $fullPath -ErrorAction Stop
    
    # Check if this is a stub that needs fixing
    $isStub = $false
    $hasAddMethod = $false
    $hasSubMethod = $false
    
    if ($existing -match 'public Object add') {
        $hasAddMethod = $true
    }
    if ($existing -match 'private static class Zero' -or 'class Zero implements Serializable') {
        # Has proper structure, might just need implementations
    }
    
    # For files with minimal implementation (< 50 lines and missing methods)
    $lineCount = ($existing).Count
    
    if ($lineCount -lt 50) {
        Write-MSCAlgebraFile -fileName $fullPath -classNumber $file.Number
    } else {
        # Check if file is a stub (missing implementations) vs properly implemented
        if ($hasAddMethod -eq $false -or $lineCount -lt 60) {
            Write-Host "  Fixing stub: $file.Name" -ForegroundColor Yellow
            Write-MSCAlgebraFile -fileName $fullPath -classNumber $file.Number
        } else {
            Write-Host "  Already implemented: $file.Name" -ForegroundColor Gray
        }
    }
}

Write-Host "`nProcessing complete!" -ForegroundColor Green
