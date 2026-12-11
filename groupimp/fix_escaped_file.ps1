param(
    [string]$filePath = (Join-Path $PSScriptRoot "src\main\java\algebra\concrete" -Resolve)
)

# Function to decode escaped characters and write valid Java file
function Fix-File {
    param([string]$inputPath, [string]$outputPath)
    
    # Read the raw bytes
    $bytes = Get-Content -Path $inputPath -Encoding Byte -Raw
    
    # Replace escape sequences like \n with actual newlines, \" with quotes
    $decoded = $bytes -replace '\\\n', "`n" -replace '\\\\"'"'"'", """
    
    # Remove trailing newline before closing brace issue
    # Find and fix the file structure
    
    $content = $decoded -replace "^package ", "" -replace ";$", ""
    
    # Write clean content back with proper formatting
    Write-Output "Writing valid file to: $outputPath"
    Set-Content -Path $outputPath -Value $content -Encoding UTF8
}

if (-not $filePath) {
    $filePath = Join-Path (Get-Location) "src\main\java\algebra\concrete"
}

$filesToFix = @(
    "AbelianGroupElementAlgebra.java",
    "IntegerRing.java"
)

foreach ($file in $filesToFix) {
    $inputPath = Join-Path (Get-Location) $file
    if (Test-Path -Path $inputPath) {
        Write-Host "Processing: $file"
        Fix-File -inputPath $inputPath -outputPath $inputPath
    } else {
        Write-Host "Not found: $inputPath"
    }
}

Write-Host "Done!"
