[CmdletBinding()]
param()

$allFiles = Get-ChildItem ".\src\main\java\algebra\concrete" -Filter "*.java" -File | Sort-Object Name
$count = 0

Write-Host "=== BATCH FIX: Converting Serializable to SerializableCore ===" 
foreach ($f in $allFiles) {
    $content = Get-Content $f.FullName -Raw
    if ($content -match "implements Serializable[^\wC]") {
        # Replace import java.io.Serializable with mathematics.core.SerializableCore
        $newContent = $content -replace "import java\.io\.Serializable;", "import mathematics.core.SerializableCore;"
        # Replace implements Serializable with implements SerializableCore
        $newContent = $newContent -replace "implements Serializable\s*{", "implements SerializableCore {"
        # Write back if changed
        if ($newContent -ne $content) {
            Set-Content $f.FullName $newContent -NoNewline
            Write-Host "Fixed: $($f.Name)"
            $count++
        } else {
            Write-Host "Already OK: $($f.Name)"
        }
    }
}

Write-Host ""
Write-Host "=== BATCH FIX: Converting .algebra() to getAlgebra() ===" 
foreach ($f in $allFiles) {
    $content = Get-Content $f.FullName -Raw
    if ($content -match "\.algebra\(\)") {
        # Replace all .algebra() with getAlgebra()
        $newContent = $content -replace "\.algebra\(\)", "getAlgebra()"
        # Write back if changed
        if ($newContent -ne $content) {
            Set-Content $f.FullName $newContent -NoNewline
            Write-Host "Fixed: $($f.Name)"
            $count++
        } else {
            Write-Host "Already OK: $($f.Name)"
        }
    }
}

Write-Host ""
Write-Host "Total files fixed: $count"
