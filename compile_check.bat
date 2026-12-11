@echo off
cd /d "D:\git\algebraphysicsflows"
if exist mvnw.cmd (
    echo Running mvnw clean compile...
    mvnw.cmd clean compile > mvn_output.txt 2>&1
) else if exist pom.xml (
    echo Using maven from PATH...
    call mvn clean compile > mvn_output.txt 2>&1
) else (
    echo No Maven found, checking source structure only...
    dir src /s > src_tree.txt
)
if exist mvn_output.txt (
    findstr /i "BUILD SUCCESS" mvn_output.txt >nul 2>&1
    if %errorlevel%==0 (
        echo BUILD SUCCESS - last line:
        findstr /n /m "BUILD SUCCESS\|BUILD FAILURE" mvn_output.txt | findstr /m "FAILURE" -v -c 
    ) else (
        findstr /i "BUILD FAILURE\|ERROR:" mvn_output.txt >nul 2>&1
        if %errorlevel%==0 (
            echo BUILD FAILED. Checking errors...
            type mvn_output.txt | findstr /i "ERROR:"
        )
    )
)
