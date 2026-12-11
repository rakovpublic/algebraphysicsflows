param(
    $files
)

$basis = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra\concrete"

foreach($file in $files) {
    Write-Host "Processing: $file"
    
    $fullPath = Join-Path $basis $file
    
    if(Test-Path $fullPath) {
        try {
            $lines = Get-Content -Path $fullPath -Encoding Default
            
            # Check first line is empty (BOM indicator)
            if($lines.Count -ge 1 -and [string]::IsNullOrWhiteSpace($lines[0])) {
                Write-Host "  Found BOM in first line, removing it"
                
                # Remove first line and join rest
                $contentWithoutBom = @()
                for($i = 1; $i -lt $lines.Count; $i++) {
                    $contentWithoutBom += $lines[$i]
                }
                
                Write-Host "  Removed $($lines.Count - 1) lines, kept $($contentWithoutBom.Count)"
                
                Set-Content -Path $fullPath -Value $contentWithoutBom -Encoding Default -NoNewline
                
                Write-Host "  FIXED: BOM removed from $file"
            } else {
                Write-Host "  No BOM in first line"
            }
        } catch {
            Write-Host "  Error processing $file: $_.Exception.Message" -ForegroundColor Red
        }
    } else {
        Write-Host "  File not found: $fullPath"
    }
}
