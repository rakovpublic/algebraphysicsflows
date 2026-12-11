param([string]$classesFile)
$content = Get-Content $classesFile -Encoding UTF8

$template = @"
package algebra.concrete;

import java.io.Serializable;
import algebra.Algebra;
import mathematics.core.SerializableCore;

/** Stub implementation. */
public abstract class CLASSNAME extends ConcreteAlgebra implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected Object element;
    protected int characteristic = 0;
    
    public CLASSNAME() {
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

foreach ($className in $content) {
    $className = $className.Trim()
    if ([string]::IsNullOrWhiteSpace($className)) { continue }
    
    $filepath = "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete/$($className).java"
    
    # Check if file exists and has substantial content (> 100 bytes)
    if (Test-Path $filepath) {
        $size = (Get-Item $filepath).Length
        if ($size -gt 100) {
            Write-Host "Skipping existing file: $className"
            continue
        }
    }
    
    $contentText = $template -replace 'CLASSNAME', $className
    Set-Content -Path $filepath -Value $contentText -Encoding UTF8 -NoNewline
    Write-Host "Created: $className.java"
}

Write-Host "Done creating stub files."
