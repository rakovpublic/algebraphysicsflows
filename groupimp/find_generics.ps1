# PowerShell script to find Java files with List<Algebra patterns
$files = Get-ChildItem "D:\git\algebraphysicsflows\groupimp" -Recurse -Filter "*.java"
foreach ($file in $files) {
    try {
        $content = Get-Content $file.FullName -Raw
        if ([string]::IsNullOrEmpty($content)) { continue }
        
        # Find matches for List<algebra.imp.Algebra>
        $matches = Select-String -Input $content -Pattern "List<[^>]*Algebra[^>]*>" -All
        
        foreach ($m in $matches) {
            Write-Host $file.FullName
            Write-Host "$($m.LineNumber): $($m.Line)"
        }
    } catch {
        # Continue on error
    }
}
