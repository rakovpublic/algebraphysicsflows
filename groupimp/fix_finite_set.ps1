# PowerShell script to fix FiniteSet<Integer> -> FiniteSet
param(
    [string]$sourceDir = "src"
)

Write-Host "==============================================" -ForegroundColor Cyan
Write-Host "Fixing FiniteSet type issues" -ForegroundColor Cyan
Write-Host "==============================================" -ForegroundColor Cyan

$files = @(Get-ChildItem -Path "D:\git\algebraphysicsflows\groupimp\$sourceDir" -Recurse -Filter "*.java" | 
    Select-String -Pattern "FiniteSet<Int" -List)

Write-Host ""
Write-Host "Found $($files.Count) lines with FiniteSet<Integer>:" -ForegroundColor Yellow
$files | ForEach-Object {
    Write-Host "$($_.Filename):$($_.LineNumber) : $($_.Line)" -ForegroundColor Gray
}

# Ask user confirmation before making changes
$confirm = Read-Host "Would you like to fix these files? (Y/N)"

if ($confirm -eq 'Y' -or $confirm -eq 'y') {
    Write-Host ""
    Write-Host "Making replacements..." -ForegroundColor Green
    
    foreach ($file in $files) {
        try {
            $content = Get-Content -Path ("D:\git\algebraphysicsflows\groupimp\" + $file.Filename) -Raw
            $newContent = $content -replace "\bFiniteSet<Integer>", "FiniteSet"
            
            Set-Content -Path ("D:\git\algebraphysicsflows\groupimp\" + $file.Filename) -Value $newContent -NoNewline
            
            Write-Host "$($file.Filename): Fixed!" -ForegroundColor Green
        } catch {
            Write-Host "Error fixing $($file.Filename): $_" -ForegroundColor Red
        }
    }
    
    Write-Host ""
    Write-Host "==============================================" -ForegroundColor Cyan
    Write-Host "Fix complete! Running Maven compile..." -ForegroundColor Cyan
    Write-Host "==============================================" -ForegroundColor Cyan
} else {
    Write-Host "Skipping fixes. Use run_maven_compile.ps1 to verify current state." -ForegroundColor Yellow
}
