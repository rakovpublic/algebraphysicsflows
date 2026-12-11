$baseDir = "D:\git\algebraphysicsflows\groupimp\src\main\java\algebra"
$concreteDir = $baseDir + "\concrete"

# Files to fix - remove <T> from ConcreteAlgebra<T>
$filesToFix = @(
    "AbelianGroupElementAlgebra.java",
    "PresentedAbelianGroupAlgebra.java", 
    "IntegerVectorFamily.java",
    "IntegerRing.java",
    "NaturalSemiring.java",
    "BooleanAlgebra.java",
    "RationalField.java",
    "RationalComplexField.java",
    "RationalQuaternionAlgebra.java",
    "RationalImaginaryAlgebra.java",
    "RationalOctonionAlgebra.java",
    "RationalDixonZ2Algebra.java",
    "RationalTwistedHahnMalcevNeumannAlgebra.java",
    "RationalCyclotomicAlgebra.java",
    "RationalTwistedLatticeAlgebraFamily.java",
    "RationalPolynomialRing.java",
    "RationalFunctionField.java",
    "RationalTensorAlgebra.java"
)

foreach ($file in $filesToFix) {
    $filePath = Join-Path $concreteDir $file
    if (Test-Path $filePath) {
        $content = Get-Content $filePath -Raw
        # Replace ConcreteAlgebra<T> with ConcreteAlgebra
        $newContent = [regex]::Replace($content, 'extends ConcreteAlgebra<[^>]+>', 'extends ConcreteAlgebra')
        if ($newContent -ne $content) {
            Set-Content -Path $filePath -Value $newContent -NoNewline
            Write-Host "Fixed: $file" -ForegroundColor Green
        } else {
            Write-Host "Already fixed or no match: $file" -ForegroundColor Yellow
        }
    } else {
        Write-Host "Not found: $filePath" -ForegroundColor Red
    }
}

Write-Host "Batch fix complete." -ForegroundColor Cyan
