# Fix all MSC concrete algebra stub files
$rootDir = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

# List of MSC code patterns for stub files
$mscPatterns = @(
    "MSC03Algebra", "MSC04Algebra", "MSC05Algebra", "MSC06Algebra", "MSC07Algebra", "MSC08Algebra",
    "MSC11Algebra", "MSC12F10Algebra", "MSC14Algebra", "MSC15AxxAlgebra", "MSC17BxxAlgebra",
    "MSC18ExxAlgebra", "MSC19xxxAlgebra", "MSC20Algebra", "MSC26AxxAlgebra", "MSC28xxxAlgebra",
    "MSC34AxxAlgebra", "MSC35QxxAlgebra", "MSC41AxxAlgebra", "MSC46TxxAlgebra", "MSC47AxxAlgebra",
    "MSC51MxxAlgebra", "MSC53CxxAlgebra", "MSC58FxxAlgebra", "MSC60AxxAlgebra", "MSC62xxxAlgebra",
    "MSC70ExxAlgebra", "MSC81QxxAlgebra"
)

Write-Host "Removing existing MSC stub files..." -ForegroundColor Yellow
foreach ($pattern in $mscPatterns) {
    $filePath = Join-Path $rootDir "$($pattern).java"
    if (Test-Path $filePath) {
        Remove-Item $filePath -Force
        Write-Host "  Deleted: $($pattern)" -ForegroundColor Gray
    }
}

# Generate all stub files with correct imports and structure
$algebraBase = @"
package algebra.concrete;

import java.io.Serializable;
import mathematics.core.SerializableCore;

/**
 * Abstract base class for MSC2020 category algebras.
 * Provides template implementation for concrete algebras.
 */
public abstract class $(SplitMscName($filename)) extends Algebra implements SerializableCore {
    protected int characteristic = 0;
    
    public $(SplitMscName($filename))() {
        this.characteristic = 0;
    }
    
    @Override
    public int getDimension() {
        return -1;
    }
    
    @Override
    public int getCharacteristic() {
        return characteristic;
    }
    
    @Override
    public boolean isFiniteDimensional() {
        return false;
    }
}

private static String SplitMscName(String filename) {
    // Extract MSC code from filename and create appropriate class name
    // This will be handled by the caller based on actual filename
    return "";
}
"@

foreach ($pattern in $mscPatterns) {
    # Generate stub content for each MSC pattern
    Write-Host "  Creating: $($pattern).java" -ForegroundColor Gray
    
    # Parse the MSC code prefix from filename
    $prefix = ""
    if ($pattern -match "^MSC(\d+)(.*)Algebra\.java$") {
        $mscCode = $matches[1]
        $suffix = $matches[2]
        $className = "MSC$($mscCode)$suffixAlgebra"
        
        $stubContent = @"
package algebra.concrete;

import java.io.Serializable;
import mathematics.core.SerializableCore;

/**
 * MSC2020 category: $($mscCode) - Algebra structures for this category.
 * Stub implementation extending Algebra base class.
 */
public abstract class $(SplitMscName($className)) extends Algebra implements SerializableCore {
    protected int characteristic = 0;
    
    public $(SplitMscName($className))() {
        this.characteristic = 0;
    }
    
    @Override
    public int getDimension() {
        return -1;
    }
    
    @Override
    public int getCharacteristic() {
        return characteristic;
    }
    
    @Override
    public boolean isFiniteDimensional() {
        return false;
    }
}
"@.Replace("(SplitMscName($className))", $className).Replace("$(mscCode)", $mscCode)
        
        Set-Content -Path "$rootDir/$($pattern).java" -Value $stubContent -Encoding UTF8
    }
}

Write-Host "Finished regenerating MSC stub files." -ForegroundColor Green

# Also check imp/Algebra.java and algebra/imp/AbstractAlgebra.java issues
$impAlgebra = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\imp\Algebra.java"
if (Test-Path $impAlgebra) {
    Write-Host "Found algebra.imp.Algebra - may have conflicts with algebra.Algebra"
}
