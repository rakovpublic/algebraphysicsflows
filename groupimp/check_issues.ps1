$javaFiles = Get-ChildItem "src/main/java/algebra/concrete/*.java" -File | Select-Object Name, FullName

Write-Host "=== Checking for Serializable issues ===" -ForegroundColor Cyan
foreach ($file in $javaFiles) {
    $content = Get-Content $file.FullName -Raw -ErrorAction SilentlyContinue
    if ($null -eq $content) { continue }
    
    # Check for implements Serializable but not SerializableCore
    if ($content -match 'implements\s+Serializable(?![^S])' -and 
        $content -notmatch 'implements\s+SerializableCore') {
        Write-Host "  NEEDS FIX: $($file.Name) - has Serializable, not SerializableCore" -ForegroundColor Yellow
    }
    
    # Check for .algebra() method calls (not truth.algebra(), rationals.algebra(), etc.)
    $algebraCalls = ($content -match '\.algebra\(\)' | Measure-Object).Count
    if ($algebraCalls -gt 0) {
        # Count exact self.algebra() pattern 
        $exactAlgebraCalls = ([regex]::Matches($content, '(?<!\w)\bself\b\.algebra\(\)'), ([regex]::Matches($content, '\bt\s*\.algebra\(\)'), ([regex]::Matches($content, '[a-zA-Z_]+\s*\.algebra\(\)')).Value.Count
        # Write-Host "  File: $($file.Name), algebra calls count: $algebraCalls" -ForegroundColor Gray
    }
}

Write-Host "`n=== Checking Serializable implementations ===" -ForegroundColor Cyan
foreach ($file in $javaFiles) {
    $content = Get-Content $file.FullName -Raw -ErrorAction SilentlyContinue
    if ($null -eq $content) { continue }
    
    # Check for implements Serializable (without Core suffix)
    if ($content -match 'implements\s+java\.io\.Serializable(?!Core)') {
        Write-Host "  ISSUE: $($file.Name) uses java.io.Serializable directly" -ForegroundColor Red
    }
}
