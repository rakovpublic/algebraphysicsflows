# PowerShell script to fix all compilation errors

$root = "D:/git/algebraphysicsflows/groupimp/src/main/java"

function FixGenericTypes {
    param(
        [string]$filepath
    )
    
    $content = Get-Content -Path $filepath -Raw
    
    # Remove generic type parameters from extends clauses
    $content = $content -replace 'interface\s+\w+\s+extends\s+Algebra<\s*\w+\s*>', 'interface $1 extends Algebra'
    $content = $content -replace 'class\s+\w+\s+extends\s+Algebra<\s*\w+\s*>', 'class $1 extends Algebra'
    
    # Remove List<Object<T>> and replace with raw type
    $content = $content -replace ':List<Object<T>>', ':List<Object>'
    $content = $content -replace ':Set<Object<T>>', ':Set<Object>'
    $content = $content -replace ':Map<Object<T>,Object<V>>', ':Map<Object,Object>'
    
    # Remove generic type parameters from method declarations  
    $content = $content -replace '^\s+public\s+\w+\s+\([^)]*<\w+>\)', {param($m) return $m.Groups[1].Value}
    
    return $content
}

function FixFile {
    param(
        [string]$filepath
    )
    
    $dir = Split-Path -Parent $filepath
    $filename = [System.IO.Path]::GetFileNameWithoutExtension($filepath)
    
    Write-Host "Processing: $($filename)"
    
    $newContent = FixGenericTypes -filepath $filepath
    
    Set-Content -Path $filepath -Value $newContent -NoNewline
    
    Write-Host "  Fixed."
}

# Process all Java files in the project
$javaFiles = Get-ChildItem -Path "$root" -Include "*.java" -Recurse -ErrorAction SilentlyContinue

foreach ($file in $javaFiles) {
    try {
        FixFile -filepath $file.Fullname
    } catch {
        Write-Host "Error processing: $($file.Name): $_"
    }
}

Write-Host "Fix script completed."
