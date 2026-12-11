$files = Get-ChildItem -Path "D:\git\algebraphysicsflows" -Recurse -Filter "*Algebra.java" | Select-Object FullName
$files
