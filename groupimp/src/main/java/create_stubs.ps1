param([string[]]$classes)

$template = @"
package algebra.concrete;

import java.io.Serializable;
import algebra.Algebra;
import mathematics.core.SerializableCore;

/** Stub implementation for the {0} class. */
public abstract class {0} extends ConcreteAlgebra implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected Object element;
    protected int characteristic = 0;
    
    public {0}() {{
    }}

    @Override
    public int getDimension() {{
        return -1;
    }}
    
    @Override 
    public int getCharacteristic() {{
        return characteristic;
    }}
    
    @Override
    public boolean isFiniteDimensional() {{
        return false;
    }}
}

"@

foreach ($className in $classes) {
    # Remove angle brackets if any and convert to class name
    $cleanName = $className.Trim().Trim('"')
    
    # Create content with string interpolation manually using placeholders
    $content = "package algebra.concrete;" + [string]::Empty
    
    # Write minimal abstract class
    $content += [string]::Empty
    
    # Better approach: write each file directly
    $filepath = "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete/$($cleanName).java"
    
    if (Test-Path $filepath) {
        Write-Host "File exists, skipping: $($cleanName)"
        continue
    }
    
    # Use format string approach - replace {0} in template
    $template = @"
package algebra.concrete;

import java.io.Serializable;
import algebra.Algebra;
import mathematics.core.SerializableCore;

/** Stub implementation for the class. */
public abstract class CLASSNAME extends ConcreteAlgebra implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected Object element;
    protected int characteristic = 0;
    
    public CLASSNAME() {{
    }}

    @Override
    public int getDimension() {{
        return -1;
    }}
    
    @Override 
    public int getCharacteristic() {{
        return characteristic;
    }}
    
    @Override
    public boolean isFiniteDimensional() {{
        return false;
    }}
}
"@

    $content = $template -replace 'CLASSNAME', $cleanName
    
    Set-Content -Path $filepath -Value $content -Encoding UTF8 -NoNewline
    Write-Host "Created: $($cleanName).java"
}

Write-Host "All stub files created."
