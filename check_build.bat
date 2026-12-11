@echo off
cd /d "D:\git\algebraphysicsflows"
mvn clean compile > "%TEMP%\build_output.txt" 2>&1

if exist "%TEMP%\build_output.txt" (
    type "%TEMP%\build_output.txt" | findstr /i "BUILD SUCCESS BUILD FAILURE ERROR"
    
    if not exist "%TEMP%\errors_only.txt" (
        powershell -Command "$content = Get-Content '%TEMP%\build_output.txt' -Raw; $lines = $content -split 'ERROR'; Write-Output '=== Error lines ==='; for ($i = 0; $i -lt $lines.Length; $i++) { if ($lines[$i] -match '[^E].*ERROR') { $lines[$i] } }" > "%TEMP%\errors_only.txt" 2>$null
    )
    
    if exist "%TEMP%\errors_only.txt" (
        type "%TEMP%\errors_only.txt"
    )
)
