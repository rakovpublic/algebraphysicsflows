# Simple file fix script for topology files
param($filePath)

$lines = Get-Content $filePath -Raw
$content = $lines

# Apply fixes line by line using regex replacement
$content = $content -replace 'List<FiniteSet<[^>]+>>', 'List<Object>'
$content = $content -replace 'Map<[^,]+,\s*FiniteSet<[^>]+>>', 'Map<String,Object>'
$content = $content -replace 'Set<FiniteSet<[^>]+>>', 'Set<Object>'
$content = $content -replace 'new\s+FiniteSet<[^>]+>\s*\(\)', 'new List<Object>()'

# Handle -> FiniteSet< patterns in return types  
# This is tricky, need to be more careful
# Let's skip this for now and handle method signatures differently

# Write back the file
Set-Content $filePath -Value $content

Write-Host "Fixed: $filePath"
