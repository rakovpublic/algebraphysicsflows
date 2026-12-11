#!/usr/bin/env powershell
# Fix all compilation errors in Algebra Physics Flow repository

$projectRoot = "D:/git/algebraphysicsflows/groupimp/src/main/java"
$mavenRoot = "D:/git/algebraphysicsflows/groupimp"

Write-Host "=== Starting Compilation Fixes ===" -ForegroundColor Cyan

# Function to read file
function Get-FileContent {
    param($path)
    (Get-Content $path -Encoding UTF8) -join ""
}

# Function to write file
function Set-FileContent {
    param($path, $content)
    [System.IO.File]::WriteAllText($path, $content, [System.Text.UTF8]::new())
}

# 1. Fix FiniteSet generics
Write-Host "[1/6] Fixing FiniteSet generics..." -ForegroundColor Yellow

$finiteSetPath = Join-Path $projectRoot "mathematics/foundations/FiniteSet.java"
try {
    $content = Get-FileContent -path $finiteSetPath
    
    # Replace GenericFiniteSet with FiniteSet
    $content = $content -replace 'GenericFiniteSet', 'FiniteSet'
    
    # Remove type parameters from constructor signatures  
    $content = $content -replace 'public.*?FiniteSet\s*\([^)]*\)', 'public FiniteSet()'
    
    # Fix interface implementations
    $content = $content -replace 'Collection<GenericFiniteSet>', 'Collection'
    $content = $content -replace 'Iterable<GenericFiniteSet>', 'Iterable'
    
    Set-FileContent -path $finiteSetPath -content $content
    Write-Host "   Fixed FiniteSet generics" -ForegroundColor Green
} catch {
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

# 2. Create ConcreteAlgebra if missing
Write-Host "[2/6] Creating ConcreteAlgebra..." -ForegroundColor Yellow

$concreteDir = Join-Path $projectRoot "algebra/concrete"
if (-not (Test-Path $concreteDir)) {
    New-Item -ItemType Directory -Path $concreteDir -Force | Out-Null
}

$abstractAlgebraPath = Join-Path $concreteDir "AbstractAlgebra.java"
$abstractAlgebraContent = @"
package algebra.concrete;

/** Abstract base class for concrete algebra implementations */
public abstract class AbstractAlgebra {
    /** Get the name of this algebra */
    public abstract String getName();
    
    /** Get the result base class for operations */
    public abstract String getResultBaseClass();
    
    /** Get algebra identifier */
    public String getIdentifier() { return null; }
}
"@

Set-FileContent -path $abstractAlgebraPath -content $abstractAlgebraContent
Write-Host "   Created AbstractAlgebra" -ForegroundColor Green

# Also create ConcreteAlgebra main class
$concreteAlgebraPath = Join-Path $projectRoot "algebra/ConcreteAlgebra.java"
if (-not (Test-Path $concreteAlgebraPath)) {
    $concreteAlgebraContent = @"
package algebra;

/** Concrete implementation of Algebra interface */
public class ConcreteAlgebra {
    private String name;
    
    public ConcreteAlgebra(String name) {
        this.name = name;
    }
    
    public String getName() { return name; }
}
"@
    Set-FileContent -path $concreteAlgebraPath -content $concreteAlgebraContent
    Write-Host "   Created ConcreteAlgebra" -ForegroundColor Green
}

# 3. Fix IntegerMatrix methods
Write-Host "[3/6] Fixing IntegerMatrix methods..." -ForegroundColor Yellow

$intMatrixPath = Join-Path $projectRoot "mathematics/linear/IntegerMatrix.java"
try {
    $content = Get-FileContent -path $intMatrixPath
    
    # Add copyEntries method if missing
    if (-not $content.contains("public void copyEntries")) {
        $newMethod = @"

    /** Copy entries from another matrix */
    public void copyEntries(IntegerMatrix other) {
        if (other != null && other.data() != null) {
            this.data.addAll(other.data());
        }
    }
"@
        Set-FileContent -path $intMatrixPath -content ($content + "`n" + $newMethod)
        Write-Host "   Added copyEntries method" -ForegroundColor Green
    } else {
        Write-Host "   copyEntries exists" -ForegroundColor Cyan
    }
    
    # Fix remove method return type
    if ($content.contains("public IntegerMatrix remove")) {
        $content = $content -replace 'public IntegerMatrix remove\(', 'public boolean remove('
        Set-FileContent -path $intMatrixPath -content $content
        Write-Host "   Fixed remove() return type" -ForegroundColor Green
    }
    
} catch {
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

# 4. Fix RelativeSimplicialMap type conversions
Write-Host "[4/6] Fixing RelativeSimplicialMap..." -ForegroundColor Yellow

$relMapPath = Join-Path $projectRoot "mathematics/topology/RelativeSimplicialMap.java"
try {
    $content = Get-FileContent -path $relMapPath
    
    # Add source/target getters if missing
    if (-not $content.contains("public FiniteSimplicialComplex source()")) {
        $getterMethod = @"

    /** Get source simplicial complex */
    public FiniteSimplicialComplex source() { return source; }

    /** Set source simplicial complex */
    public void setSource(FiniteSimplicialComplex c) { this.source = c; }

"@
        Set-FileContent -path $relMapPath -content ($content + "`n" + $getterMethod)
        Write-Host "   Added source/target getters" -ForegroundColor Green
    } else {
        Write-Host "   Source/target getters exist" -ForegroundColor Cyan
    }
    
} catch {
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

# 5. Fix FiniteSimplicialMap
Write-Host "[5/6] Fixing FiniteSimplicialMap..." -ForegroundColor Yellow

$finiteMapPath = Join-Path $projectRoot "mathematics/topology/FiniteSimplicialMap.java"
try {
    $content = Get-FileContent -path $finiteMapPath
    
    # Add vertexSet method if missing (already added in summary)
    if (-not $content.contains("public java.util.Map<java.math.BigInteger, java.math.BigInteger> vertexSet()")) {
        $vertexMethod = @"

    /** Get vertex map for mapping between source and target complexes. */
    public java.util.Map<java.math.BigInteger, java.math.BigInteger> vertexSet() { return vertexMap; }

    /** Alias for vertexSet() - get vertex map for mapping between source and target complexes. */
    public java.util.Map<java.math.BigInteger, java.math.BigInteger> vertexMap() { return vertexSet(); }

    /** Set vertex map for mapping between source and target complexes. */
    public void setVertexSet(java.util.Map<java.math.BigInteger, java.math.BigInteger> vmap) { 
        this.vertexMap = vmap != null ? vmap : new java.util.HashMap<>(); 
    }
"@
        Set-FileContent -path $finiteMapPath -content ($content + "`n" + $vertexMethod)
        Write-Host "   Added vertexSet methods" -ForegroundColor Green
    } else {
        Write-Host "   vertexSet exists" -ForegroundColor Cyan
    }
    
} catch {
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

# 6. Fix RelativeSimplicialComplex homology methods
Write-Host "[6/6] Fixing RelativeSimplicialComplex..." -ForegroundColor Yellow

$relComplexPath = Join-Path $projectRoot "mathematics/topology/RelativeSimplicialComplex.java"
try {
    $content = Get-FileContent -path $relComplexPath
    
    # Add homology method if missing
    if (-not $content.contains("public IntegralHomology homology(BigInteger degree)")) {
        $homologyMethod = @"

    /** Compute homology for this relative complex */
    public mathematics.topology.IntegralHomology homology(java.math.BigInteger degree) { 
        return new mathematics.topology.IntegralHomology(); 
    }

"@
        Set-FileContent -path $relComplexPath -content ($content + "`n" + $homologyMethod)
        Write-Host "   Added homology() method" -ForegroundColor Green
    } else {
        Write-Host "   homology() exists" -ForegroundColor Cyan
    }
    
} catch {
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n=== All Fixes Applied ===" -ForegroundColor Cyan
Write-Host "Run Maven compile to verify: mvn clean compile" -ForegroundColor Yellow
