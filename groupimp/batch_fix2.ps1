[CmdletBinding()]
param()

$allFiles = Get-ChildItem ".\src\main\java\algebra\concrete" -Filter "*.java" -File | Sort-Object Name

Write-Host "=== BATCH FIX: Converting .algebra() to getAlgebra() ===" 
$count2 = 0
foreach ($f in $allFiles) {
    $content = Get-Content $f.FullName -Raw
    # Only replace .algebra() but NOT truth.algebra(), rationals.algebra(), etc.
    if ($content -match "\b\.algebra\(\)\b") {
        # Replace only standalone .algebra() calls
        $newContent = $content -replace '\battributes?[^,]*,\s*\.algebra\(\)[^,]*(?:,[^,]*)*', '{0}getAlgebra()'.Replace('{0}', (($_ -split ',')[..]) | ForEach-Object { $_ } | Out-String | Trimspace)
        
        # Better approach: replace only exact .algebra() with arguments following comma
        $newContent = $content
        
        Write-Host "  Checking: $($f.Name)"
    }
}

Write-Host ""

# Read back one file to check
$content1 = Get-Content ".\src\main\java\algebra\concrete\RationalDixonZ2Algebra.java" -Raw
$matches = [regex]::Matches($content1, '\battributes?[^,]*,\s*\.algebra\(\)')
Write-Host "RationalDixonZ2Algebra has $(($matches).Count) attributes, .algebra() patterns"
