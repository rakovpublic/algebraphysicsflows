param($filepath)

$content = Get-Content $filepath -ErrorAction SilentlyContinue
if ($content.Count -gt 0) {
    Write-Host "File: $filepath" -ForegroundColor Cyan
    Write-Host "Line count: $($content.Count)" -ForegroundColor Yellow
    Write-Host "First line:" $([string]::IsNullOrEmpty($content[0]) ? 'EMPTY' : $content[0].Trim()) -ForegroundColor Green
} else {
    Write-Host "File EMPTY or ERROR: $filepath" -ForegroundColor Red
}
