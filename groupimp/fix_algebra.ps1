# Fix all Algebra<T> references in concrete directory
$files = Get-ChildItem -Path "src/main/java/concrete" -Filter "*Algebra.java" | Where-Object {$_.Extension -eq ".java"}

foreach ($file in $files) {
    Write-Host "Processing: $($file.Name)"
    
    # Read current content
    $content = Get-Content -Path $file.FullName
    
    # Remove Algebra<T> and make non-generic
    $newContent = $content | ForEach-Object {
        $_ -replace 'Algebra<[^>]+>', 'Algebra'
    }
    
    # Fix any remaining issues
    if ($newContent -match 'implements.*Algebra<Object>') {
        $newContent = $newContent -replace 'implements.*Algebra<Object>', 'implements Algebra'
    }
    
    # Write back
    Set-Content -Path $file.FullName -Value $newContent -Encoding UTF8
    Write-Host "  Fixed"
}
