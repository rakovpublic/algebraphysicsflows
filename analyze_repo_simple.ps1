param()

Write-Host "Repository Analysis" -ForegroundColor Cyan
$root = "D:/git/algebraphysicsflows"
$mathPath = "$root/groupimp/src/main/java/mathematics"

# List mathematical packages
Write-Host ""
Write-Host "Mathematical packages:" -ForegroundColor Yellow
Get-ChildItem $mathPath -Directory | ForEach-Object { Write-Host "  $($_.Name)" }

# Count files
$allJava = Get-ChildItem -Path $mathPath -Recurse -Filter "*.java" | Measure-Object | Select-Object -ExpandProperty Count
Write-Host ""
Write-Host "Total Java files in mathematics: $allJava" -ForegroundColor Green
