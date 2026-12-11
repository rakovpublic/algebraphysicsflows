# Create fixed MSC stub files for all categories
Write-Host "=== CREATING FIXED MSC STUB FILES ===" -ForegroundColor Cyan

$MSC_BASE = "D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/msc"

# Process each MSC directory (msc03, msc05, etc.)
for ($i = 1; $i -le 99; $i++) {
    $mscNum = [int]$i.ToString().PadLeft(2, '0')
    $dirName = "msc$mscNum"
    $path = Join-Path $MSC_BASE $dirName
    
    if (Test-Path $path) {
        Write-Host "`nProcessing: $dirName" -ForegroundColor Yellow
        
        # Remove existing Java files
        Get-ChildItem -Path $path -Filter *.java | ForEach-Object {
            $_.Delete()
        }
        
        # Create new stub file with template
        $template = @"
package algebra.msc$mscNum;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class MSC$mscNum_Algebra extends Algebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    protected ArrayList<Object> items = new ArrayList<>();
    
    public MSC$mscNum_Algebra() {
        this.name = "MSC" + $mscNum + "Algebra";
    }
}
"@
        
        # Create the file in the directory
        New-Item -ItemType Directory -Force -Path $path | Out-Null
        Set-Content (Join-Path $path "$mscNum_Algebra.java") -Value $template
        
        Write-Host "  Created: $dirName/$mscNum_Algebra.java" -ForegroundColor Green
    } else {
        # Create directory and file if it doesn't exist
        try {
            New-Item -ItemType Directory -Force -Path $path | Out-Null
            
            $template = @"
package algebra.msc$mscNum;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class MSC$mscNum_Algebra extends Algebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    protected ArrayList<Object> items = new ArrayList<>();
    
    public MSC$mscNum_Algebra() {
        this.name = "MSC" + $mscNum + "Algebra";
    }
}
"@
            
            Set-Content (Join-Path $path "$mscNum_Algebra.java") -Value $template
            
            Write-Host "  Created: $dirName/$mscNum_Algebra.java (new directory)" -ForegroundColor Green
        } catch {
            Write-Host "  Error processing $dirName: $_" -ForegroundColor Red
        }
    }
}

Write-Host "`n=== ALL MSC STUBS CREATED ===" -ForegroundColor Cyan
