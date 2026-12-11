param()

Write-Host "=== Algebra Physics Flow Repository Analysis ===" -ForegroundColor Cyan
Write-Host ""

$root = "D:/git/algebraphysicsflows"
$mathPath = "$root/groupimp/src/main/java/mathematics"

# 1. Check POM properties
Write-Host "[1] Maven Project Properties:" -ForegroundColor Yellow
$pom = Get-Content "$root/pom.xml" | Select-String '<groupId>|<artifactId>|<version>'
$pom | ForEach-Object { Write-Host "    $_" }

# 2. List mathematical packages
Write-Host ""
"[2] Mathematical Packages:" -ForegroundColor Yellow
$packages = Get-ChildItem -Path $mathPath -Directory | ForEach-Object { $_.Name }
$packages | Sort-Object | ForEach-Object { Write-Host "    $($_.Substring(0,[$_.Length -gt 4 ? 3 : $_.Length]))" }

# 3. Count files per package
Write-Host ""
"[3] File counts per package:" -ForegroundColor Yellow
$packages | ForEach-Object {
    $count = (Get-ChildItem -Path "$mathPath\$($_)" -Recurse -Filter "*.java" | Measure-Object).Count
    if ($count -gt 0) {
        Write-Host "    $($_): $count files"
    }
}

# 4. List key infrastructure files
Write-Host ""
"[4] Key Infrastructure Files:" -ForegroundColor Yellow
$keyFiles = @("MathTool.java", "ConcreteAlgebra.java", "AlgebraFlow.java")
foreach ($file in $keyFiles) {
    $path = "$root/groupimp/src/main/java/mathematics/core/$file"
    if (Test-Path $path) {
        Write-Host "    FOUND: $file"
    } else {
        # Try alternative location
        foreach ($dir in @("core", "", "..")) {
            $alt = "$root/groupimp/src/main/java$dir/$file"
            if (Test-Path $alt) {
                Write-Host "    FOUND at: $file ($dir)"
                break
            }
        }
    }
}

# 5. MSC2020 directory structure
Write-Host ""
"[5] MSC2020 Implementation Directory:" -ForegroundColor Yellow
$mscPath = "$root/groupimp/src/main/java/mathematics/algebra/msc"
if (Test-Path $mscPath) {
    Write-Host "    MSC2020 directory exists at: $mscPath"
} else {
    Write-Host "    MSC2020 directory NOT found - needs creation"
}

Write-Host ""
"=== Analysis complete ===" -ForegroundColor Cyan
