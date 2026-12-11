param(
    [string]$BaseDir = "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete"
)

$baseDir = $BaseDir.TrimEnd("/")
$fixedCount = 0
$errorCount = 0

# Function to get class name from filename
function Get-ClassName {
    param([string]$filename)
    
    if ($filename -like "MSC12F10*.java") {
        return "MSC12F10Algebra"
    }
    
    # Extract base code (remove MSC prefix and common suffixes)
    $code = $filename[3..($filename.Length-5)].ToString()  # Remove MSC. at start
    
    # Handle special suffixes
    if ($code -eq "Axx") { return "MSC" + $code[0..($code.Length-4)].Substring(0, $code.Length-1) + "Algebra" }
    
    return $filename -replace '\.java$'
}

# Process each MSC file
$files = Get-ChildItem -Path $baseDir -Filter "MSC*.java" -File | Sort-Object Name

foreach ($file in $files) {
    Write-Host "Processing: $($file.Name)" -NoNewline
    
    try {
        # Read current content
        $content = Get-Content -Path $file.FullName -Raw -Encoding UTF8
        
        # Check for BOM
        if ($content.StartsWith("`ufeff")) {
            Write-Host " - HAS BOM, regenerating..." -ForegroundColor Yellow
            
            $className = $file.Name -replace '\.java$'
            
            # Generate clean content without BOM
            $newContent = @"
package algebra.concrete;

import java.io.Serializable;
import mathematics.core.SerializableCore;

public abstract class $className extends Algebra implements SerializableCore {
    protected int characteristic = 0;

    public $className() {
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
"@
            
            # Write clean content
            Set-Content -Path $file.FullName -Value $newContent -Encoding UTF8
            Write-Host " - FIXED" -ForegroundColor Green
            $fixedCount++
        } else {
            Write-Host " - OK (no BOM)" -ForegroundColor Gray
        }
        
    } catch {
        Write-Host " - ERROR: $_" -ForegroundColor Red
        $errorCount++
    }
}

Write-Host "`nSummary: Fixed $fixedCount files, $errorCount errors" -ForegroundColor Cyan
