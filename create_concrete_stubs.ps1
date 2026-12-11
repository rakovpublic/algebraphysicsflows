# PowerShell script to create all MSC concrete algebra stub files

$baseDir = "D:/git/algebraphysicsflows/groupimp/src/main/java"

function Create-StubFile {
    param(
        [string]$dir,
        [string]$filename
    )
    
    $fullPath = "$baseDir/$dir"
    
    if (-not (Test-Path $fullPath)) {
        New-Item -ItemType Directory -Force -Path $fullPath | Out-Null
    }
    
    $filePath = "$fullPath/$filename"
    
    if (Test-Path $filePath) {
        Write-Host "  Already exists: $filePath"
        return $filePath
    }
    
    # Extract class name from filename
    $className = $filename -replace "Algebra\.java", ""
    
    # Determine package based on directory name pattern
    if ($dir -eq "concrete") {
        $pkg = "algebra.concrete"
    } else {
        # For MSC directories like msc03, msc12, etc.
        if ($dir.Length -eq 4) {
            $numPart = [int]::Parse($dir.Substring(0, 2))
            if ($numPart -gt 10) {
                $pkg = "algebra.$dir"
            } else {
                $pkg = "algebra.concrete"
            }
        } else {
            $pkg = "algebra.concrete"
        }
    }
    
    # Generate content
    $content = @"
package $pkg;

import java.util.*;
import mathematics.core.SerializableCore;
import algebra.Algebra;

/**
 * Algebra for $className (MSC classification).
 */
public class $className implements Algebra, SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected String name = "$className";
    
    public int getDimension() { return -1; }
    @Override
    public int getCharacteristic() { return 0; }
    public boolean isFiniteDimensional() { return false; }
}
"@

    Set-Content -Path $filePath -Value $content -Encoding UTF8
    Write-Host "Created: $filePath"
    
    return $filePath
}

Write-Host "Creating MSC concrete algebra stubs..." -ForegroundColor Cyan

# List of MSC directories that need files
$mscDirs = @(
    "algebra/concrete",
    "algebra/msc08",
    "algebra/msc14",
    "algebra/msc15",
    "algebra/msc17",
    "algebra/msc19",
    "algebra/msc26",
    "algebra/msc34",
    "algebra/msc35",
    "algebra/msc47",
    "algebra/msc53",
    "algebra/msc58",
    "algebra/msc60",
    "algebra/msc62",
    "algebra/msc70"
)

$count = 0
foreach ($dir in $mscDirs) {
    Create-StubFile -dir $dir -filename "$dir.Algebra.java"
    $count++
}

Write-Host ""
Write-Host "Created $count stub files." -ForegroundColor Green
