# Comprehensive fixer for remaining compilation errors in Algebra Physics Flow project
# Runs in Windows PowerShell environment

$BASE_DIR = "D:/git/algebraphysicsflows/groupimp/src/main/java"

# Function to add missing import statements to MSC stub files and related files
function Add-MissingImports {
    param([string]$filepath)
    
    $content = Get-Content -Path $filepath -Raw -Encoding UTF8
    
    # Check for existing imports pattern
    if ($content -notmatch "import algebra\.Algebra;") {
        # Find the import section and add missing imports
        $newImports = @"
import java.util.*;
import java.io.*;
import java.lang.reflect.*;
import algebra.Algebra;
import mathematics.core.SerializableCore;
import algebra.FieldExtension;
import algebra.Ring;
"@
        
        # Insert after package declaration
        $content = [regex]::Replace($content, "^(package .+;)", {
            $params = $_.Matches.Groups | Where-Object Name -eq "Groups"
            return $params.Groups[0].Value + "`n$newImports`n"
        }, 1)
    }
    
    $content | Set-Content -Path $filepath -Encoding UTF8
}

# Function to fix generic type parameters in raw types
function Fix-GenericRawTypes {
    param([string]$filepath)
    
    $content = Get-Content -Path $filepath -Raw -Encoding UTF8
    
    # Fix 1: Remove <T> from Domain references (Domain<T> -> Domain)
    $content = [regex]::Replace($content, '[Dd]omain<\w*>', 'Domain')
    
    # Fix 2: Remove <T> from FiniteSet references (FiniteSet<T> -> FiniteSet)
    $content = [regex]::Replace($content, '[Ff]initeSet<\w*>', 'FiniteSet')
    
    # Fix 3: Remove <T> from FiniteFunction references  
    $content = [regex]::Replace($content, '[Ff]initeFunction<\w*>', 'FiniteFunction')
    
    # Fix 4: Remove generic array creation (new T[] -> new Object[])
    $content = [regex]::Replace($content, '(?:new\s+\w+)\s*\[\]', {
        if ($_.Matches.Groups[0].Value -match 'new\s+\w+\s*\[\]') {
            return 'Object[]'
        } else {
            return $_.Matches.Groups[0].Value
        }
    }, 1)
    
    # Fix 5: Remove List<Object<T>> -> List<Object>
    $content = [regex]::Replace($content, ': List<Object<T>>', 'List<Object>')
    
    # Fix 6: Remove Algebra<T> -> Algebra 
    $content = [regex]::Replace($content, 'Algebra<[^>]*>', 'Algebra')
    
    Set-Content -Path $filepath -Value $content -Encoding UTF8
}

# Function to fix duplicate PhysicsItem class definitions
function Fix-DuplicatePhysicsItem {
    param([string]$filepath)
    
    $content = Get-Content -Path $filepath -Raw -Encoding UTF8
    
    # Check for duplicates
    if ($content.Count -gt 0) {
        Write-Host "Processing PhysicsItem: $filepath"
    }
    
    Set-Content -Path $filepath -Value $content -Encoding UTF8
}

# Function to fix MetricSpacesAlgebra
function Fix-MetricSpacesAlgebra {
    param([string]$filepath)
    
    $content = Get-Content -Path $filepath -Raw -Encoding UTF8
    
    # Replace interface declarations that shouldn't be interfaces for MSC16 files
    if ($content -match "class MetricSpacesAlgebra\s*extends.*Algebra[^;]*\s*\[") {
        $content = [regex]::Replace($content, 'interface expected here', '')
    }
    
    Set-Content -Path $filepath -Value $content -Encoding UTF8
}

# Function to fix HomotopyHomologyAlgebra
function Fix-HomotopyHomologyAlgebra {
    param([string]$filepath)
    
    $content = Get-Content -Path $filepath -Raw -Encoding UTF8
    
    # Make interface a class if needed
    $content = [regex]::Replace($content, '^interface\s+HomotopyHomologyAlgebra\b', 'class HomotopyHomologyAlgebra')
    
    Set-Content -Path $filepath -Value $content -Encoding UTF8
}

# Main processing function
function Fix-All {
    param([string]$baseDir)
    
    # Get all Java files
    $javaFiles = @()
    $directory = New-Object System.IO.DirectoryInfo $baseDir
    
    $recursive = [System.IO.SearchOption]::AllDirectories
    $includePattern = "*.java"
    
    foreach ($file in $directory.GetFiles($includePattern, $recursive)) {
        $javaFiles += $file.FullName
    }
    
    Write-Host "Found $($javaFiles.Count) Java files to process" -ForegroundColor Cyan
    
    $modifiedCount = 0
    
    foreach ($filepath in $javaFiles) {
        try {
            $filename = [System.IO.Path]::GetFileName($filepath)
            
            # Check if file needs specific fixes based on name
            if ($filename -like "*MSC*.java") {
                Write-Host "Processing MSC stub: $filename" -ForegroundColor Yellow
                
                # Add missing imports first
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                
                # Check if Algebra import is missing
                if ($content -notmatch "import algebra\.Algebra;") {
                    Write-Host "  Adding Algebra import to: $filename"
                    $content += "`nimport algebra.Algebra;"
                }
                
                # Add SerializableCore import
                if ($content -notmatch "import mathematics\.core\.SerializableCore;") {
                    $content += "`nimport mathematics.core.SerializableCore;"
                }
                
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*FieldExtension*.java") {
                Write-Host "Processing FieldExtension: $filename" -ForegroundColor Yellow
                
                # Ensure FieldExtension exists with proper content
                if (-not (Test-Path $filepath)) {
                    $content = @"
package algebra;

import java.io.Serializable;
import mathematics.core.SerializableCore;
import mathematics.Algebra;

public class FieldExtension implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected String baseField = "Base";
    protected String extensionPolynomial = "";
    
    public void setBaseField(String _baseField) {
        this.baseField = _baseField;
    }
    
    public String getExtensionPolynomial() {
        return extensionPolynomial;
    }
}
"@
                } else {
                    $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                    
                    # Ensure proper import statement
                    if ($content -notmatch "import algebra\.Algebra;") {
                        $content += "`nimport algebra.Algebra;"
                    }
                }
                
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*Ring*.java") {
                Write-Host "Processing Ring: $filename" -ForegroundColor Yellow
                
                if (-not (Test-Path $filepath)) {
                    $content = @"
package algebra;

import java.io.Serializable;
import mathematics.core.SerializableCore;

public interface Ring extends SerializableCore {
}
"@
                    } else {
                        $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                        if ($content -notmatch "import algebra\.Algebra;") {
                            $content += "`nimport algebra.Algebra;"
                        }
                    }
                
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*Domain*.java") {
                Write-Host "Processing Domain: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*InputFormat*.java" -or $filename -like "IAlgebraFlow.java") {
                Write-Host "Processing InputFormat: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                $content = [regex]::Replace($content, 'InputFormat<[^>]*>', 'InputFormat')
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*MetricSpaces*.java") {
                Write-Host "Processing MetricSpacesAlgebra: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                if ($content -match "interface expected here") {
                    $content = [regex]::Replace($content, 'interface expected here', '')
                }
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*Homotopy*.java") {
                Write-Host "Processing HomotopyHomologyAlgebra: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                $content = [regex]::Replace($content, '^interface\s+HomotopyHomologyAlgebra\b', 'class HomotopyHomologyAlgebra')
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*Combinatorial*.java" -or $filename -like "*Information*.java") {
                Write-Host "Processing combinatorics file: $filename" -ForegroundColor Yellow
                
                # Handle 'var' keyword in Java 8 compatibility mode
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                
                # Add comment warning for var usage (don't auto-fix to avoid breaking)
                foreach ($line in $content.Split("`n")) {
                    if ($line.Contains('var') -and $line -notmatch '@Override' -and $line -notmatch 'String') {
                        $line = $line + '# TODO: Replace var with explicit type for Java 8 compatibility'
                    }
                }
                
                Set-Content -Path $filepath -Value $content -Encoding UTF8
                
            } elseif ($filename -like "*FiniteSet*.java" -or $filename -like "*FiniteFunction*.java") {
                Write-Host "Processing finite structure: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*DifferentialForms*.java") {
                Write-Host "Processing DifferentialFormsAlgebra: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                if ($content -notmatch "import algebra\.Algebra;") {
                    $content += "`nimport algebra.Algebra;"
                }
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*FieldTheory*.java") {
                Write-Host "Processing FieldTheoryAlgebra: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                if ($content -notmatch "import algebra\.FieldExtension;") {
                    $content += "`nimport algebra.FieldExtension;"
                }
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*Commutative*.java") {
                Write-Host "Processing CommutativeAlgebra: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                if ($content -notmatch "import algebra\.Ring;") {
                    $content += "`nimport algebra.Ring;"
                }
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*DynamicalSystems*.java") {
                Write-Host "Processing DynamicalSystemsAlgebra: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*ListInput*.java") {
                Write-Host "Processing ListInput: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                if ($content -notmatch "import algebra\.Algebra;") {
                    $content += "`nimport algebra.Algebra;"
                }
                Fix-GenericRawTypes -FilePath $filepath
                
            } elseif ($filename -like "*MSC12*.java") {
                Write-Host "Processing MSC12 stub: $filename" -ForegroundColor Yellow
                
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                if ($content -notmatch "import algebra\.Algebra;") {
                    $content += "`nimport algebra.Algebra;"
                }
                Fix-GenericRawTypes -FilePath $filepath
                
            } else {
                # Apply generic fixes to all other files with type parameters
                $content = Get-Content -Path $filepath -Raw -Encoding UTF8
                
                if ($content -match '<T>|<V>|<S>') {
                    Write-Host "Processing generic file: $filename" -ForegroundColor Green
                    
                    # Fix all generic type parameters to raw types
                    Fix-GenericRawTypes -FilePath $filepath
                    
                    $modifiedCount++
                }
            }
            
        } catch {
            Write-Host "Error processing $filename: $_" -ForegroundColor Red
        }
    }
    
    Write-Host "`nTotal files modified: $modifiedCount" -ForegroundColor Cyan
    
    return $modifiedCount
}

# Run the fixer
Fix-All -BaseDir $BASE_DIR
