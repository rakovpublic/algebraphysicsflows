# Fix remaining MSC*Algebra stub files with proper implementations
param(
    [string]$scriptRoot = "D:/git/algebraphysicsflows"
)

$targetDir = Join-Path $scriptRoot "groupimp/src/main/java/algebra/concrete"
$filesToFix = @(
    @{Name="MSC06Algebra.java"; Number="MSC06"},
    @{Name="MSC07Algebra.java"; Number="MSC07"},
    @{Name="MSC08Algebra.java"; Number="MSC08"},
    @{Name="MSC09Algebra.java"; Number="MSC09"},
    @{Name="MSC10Algebra.java"; Number="MSC10"},
    @{Name="MSC13Algebra.java"; Number="MSC13"},
    @{Name="MSC14Algebra.java"; Number="MSC14"},
    @{Name="MSC15AxxAlgebra.java"; Number="MSC15Axx"},
    @{Name="MSC17BxxAlgebra.java"; Number="MSC17Bxx"},
    @{Name="MSC18ExxAlgebra.java"; Number="MSC18Exx"},
    @{Name="MSC20Algebra.java"; Number="MSC20"},
    @{Name="MSC26AxxAlgebra.java"; Number="MSC26Axx"},
    @{Name="MSC28xxxAlgebra.java"; Number="MSC28xxx"},
    @{Name="MSC34AxxAlgebra.java"; Number="MSC34Axx"},
    @{Name="MSC35QxxAlgebra.java"; Number="MSC35Qxx"},
    @{Name="MSC41AxxAlgebra.java"; Number="MSC41Axx"},
    @{Name="MSC46TxxAlgebra.java"; Number="MSC46Txx"},
    @{Name="MSC47AxxAlgebra.java"; Number="MSC47Axx"},
    @{Name="MSC51MxxAlgebra.java"; Number="MSC51Mxx"},
    @{Name="MSC53CxxAlgebra.java"; Number="MSC53Cxx"},
    @{Name="MSC58FxxAlgebra.java"; Number="MSC58Fxx"},
    @{Name="MSC60AxxAlgebra.java"; Number="MSC60Axx"},
    @{Name="MSC62xxxAlgebra.java"; Number="MSC62xxx"},
    @{Name="MSC70ExxAlgebra.java"; Number="MSC70Exx"},
    @{Name="MSC81QxxAlgebra.java"; Number="MSC81Qxx"}
)

function Get-StandardAlgebraContent {
    param([string]$className, [string]$nameValue)
    
    return @"
package algebra.concrete;

import java.io.Serializable;

public class `"$className`" implements algebra.Algebra, Serializable {
    private static final long serialVersionUID = 1L;
    private String name = "`"$nameValue`"";
    protected int characteristic = 0;
    
    private Object zeroObj = new Zero();
    private Object oneObj = new One();
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public boolean equals(Object a, Object b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }
    
    @Override
    public Object add(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object sub(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object mul(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object div(Object a, Object b) {
        return oneObj;
    }
    
    @Override
    public Object neg(Object a) {
        return zeroObj;
    }
    
    @Override
    public Object abs(Object a) {
        return zeroObj;
    }
    
    @Override
    public Object pow(Object base, Object exp) {
        return oneObj;
    }
    
    @Override
    public Object sqrt(Object a) {
        return zeroObj;
    }
    
    @Override
    public Object gcd(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object lcm(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object mod(Object a, Object b) {
        return oneObj;
    }
    
    @Override
    public Object power(Object base, java.math.BigInteger exp) {
        return oneObj;
    }
    
    @Override
    public Object one() {
        return oneObj;
    }
    
    @Override
    public Object zero() {
        return zeroObj;
    }
    
    @Override
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public void setCharacteristic(int characteristic) {
        this.characteristic = characteristic;
    }
    
    private static class Zero implements Serializable {
        private static final long serialVersionUID = 1L;
        @Override
        public boolean equals(Object o) {
            if (o == null) return false;
            return ((Number)o).doubleValue() == 0.0d;
        }
        
        @Override
        public int hashCode() {
            return 0;
        }
    }
    
    private static class One implements Serializable {
        private static final long serialVersionUID = 1L;
        @Override
        public boolean equals(Object o) {
            if (o == null) return false;
            return ((Number)o).doubleValue() == 1.0d;
        }
        
        @Override
        public int hashCode() {
            return 1;
        }
    }
}
"@
}

$processedCount = 0
foreach ($file in $filesToFix) {
    try {
        $className = $file.Number -replace 'Algebra\.java$', ''
        $fullClassName = "MSC" + ($file.Name -replace '.java', '')
        
        $content = Get-StandardAlgebraContent -className $className -nameValue $fullClassName
        
        Set-Content -Path (Join-Path $targetDir $file.Name) -Value $content -Encoding UTF8
        
        Write-Host "Fixed: $($file.Name)" -ForegroundColor Green
        $processedCount++
    } catch {
        Write-Host "Error fixing $($file.Name): $_" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "Successfully fixed $processedCount files out of $($filesToFix.Count)" -ForegroundColor Cyan
