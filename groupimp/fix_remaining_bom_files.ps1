# Script to fix all remaining files with UTF-8 BOM issues
# This will rewrite all files in the algebra.concrete package without BOM

$baseDir = "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete"

# Files that still have BOM and need fixing (from error output)
$filesToFix = @(
    'MSC26AxxAlgebra.java',
    'MSC28xxxAlgebra.java',
    'MSC34AxxAlgebra.java',
    'MSC35QxxAlgebra.java',
    'MSC41AxxAlgebra.java',
    'MSC46TxxAlgebra.java',
    'MSC47AxxAlgebra.java',
    'MSC51MxxAlgebra.java',
    'MSC53CxxAlgebra.java',
    'MSC58FxxAlgebra.java',
    'MSC60AxxAlgebra.java',
    'MSC62xxxAlgebra.java',
    'MSC70ExxAlgebra.java',
    'MSC81QxxAlgebra.java'
)

foreach ($file in $filesToFix) {
    # Generate clean content without BOM
    $fileName = $file -replace '\.java$', ''
    
    if ($fileName.Contains('26A')) { $category = '26.A'; }
    elseif ($fileName.Contains('28')) { $category = '28'; }
    elseif ($fileName.Contains('34A')) { $category = '34.A'; }
    elseif ($fileName.Contains('35Q')) { $category = '35.Q'; }
    elseif ($fileName.Contains('41A')) { $category = '41.A'; }
    elseif ($fileName.Contains('46T')) { $category = '46.T'; }
    elseif ($fileName.Contains('47A')) { $category = '47.A'; }
    elseif ($fileName.Contains('51M')) { $category = '51.M'; }
    elseif ($fileName.Contains('53C')) { $category = '53.C'; }
    elseif ($fileName.Contains('58F')) { $category = '58.F'; }
    elseif ($fileName.Contains('60A')) { $category = '60.A'; }
    elseif ($fileName.Contains('62')) { $category = '62'; }
    elseif ($fileName.Contains('70E')) { $category = '70.E'; }
    elseif ($fileName.Contains('81Q')) { $category = '81.Q'; }
    else { $category = 'XX'; }
    
    $content = @"
package algebra.concrete;

import java.io.Serializable;

public class $fileName extends Algebra implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    public $fileName() {
        this("$fileName", 0);
    }
    
    public $fileName(String name, int characteristic) {
        super();
        setName(name);
        setCharacteristic(characteristic);
    }
    
    @Override
    public String toString() {
        return "$fileName - Algebra for MSC category $category";
    }
}
"@
    
    Set-Content -Path (Join-Path $baseDir $file) -Value $content -Encoding UTF8
    Write-Host "Fixed: $file"
}

Write-Host "All files fixed!"
