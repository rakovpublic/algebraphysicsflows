$contents = Get-Content "D:\git\algebraphysicsflows\groupimp\pom.xml" -Raw
Write-Host "POM contents:"
$contents | Select-Object -First 30
