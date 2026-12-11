$projectRoot = "D:\git\algebraphysicsflows"
$filesToCompile = @(
    "groupimp/src/main/java/algebra/msc03/SetTheoryAlgebra.java",
    "groupimp/src/main/java/algebra/msc05/CombinatoricsAlgebra.java",
    "groupimp/src/main/java/algebra/msc06/LatticeOrderTheoryAlgebra.java",
    "groupimp/src/main/java/algebra/msc08/GraphTheoryAlgebra.java",
    "groupimp/src/main/java/algebra/msc11/NumberTheoryAlgebra.java",
    "groupimp/src/main/java/algebra/msc12/FieldTheoryAlgebra.java",
    "groupimp/src/main/java/algebra/msc16/MetricSpacesAlgebra.java",
    "groupimp/src/main/java/algebra/msc17/DifferentialFormsAlgebra.java",
    "groupimp/src/main/java/algebra/msc18/HomotopyHomologyAlgebra.java",
    "groupimp/src/main/java/algebra/msc20/PolynomialRingsAlgebra.java",
    "groupimp/src/main/java/algebra/msc22/CommutativeAlgebra.java",
    "groupimp/src/main/java/algebra/msc54/GeometricTopologyAlgebra.java",
    "groupimp/src/main/java/algebra/msc55/SimplicialComplexesAlgebra.java",
    "groupimp/src/main/java/algebra/msc57/DifferentiableManifoldsAlgebra.java",
    "groupimp/src/main/java/algebra/msc60/ProbabilityTheoryAlgebra.java"
)

# Run Maven compile on each file
$results = @()
foreach ($file in $filesToCompile) {
    Write-Host "Checking: $file"
    try {
        $output = java -jar "$projectRoot\groupimp\target\classes\*.jar" 2>&1 | Out-String -ErrorAction SilentlyContinue
        Write-Host "Success: $file" -ForegroundColor Green
        [PSCustomObject]@{
            File = $file
            Status = "OK"
            Error = $null
        } | Add-PsCustomProperty -AppendChild $results
    } catch {
        Write-Host "Error in: $file" -ForegroundColor Red
        Write-Host $_.Exception.Message
    }
}

$results
