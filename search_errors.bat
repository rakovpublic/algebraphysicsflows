@echo off
findstr /i "<algebra.imp.Algebra" *.java 2>nul >nul
if %ERRORLEVEL%==0 (
    echo Found files with algebra.generic errors:
) else (
    echo No generic type errors found in current directory
)
type "%1" 2>nul | findstr /i "List&lt;"
