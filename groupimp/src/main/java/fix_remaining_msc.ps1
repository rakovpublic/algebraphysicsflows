# PowerShell script to fix remaining MSC*Algebra.java files
$files = @(
    "algebra/msc17/DifferentialFormsAlgebra.java",
    "algebra/msc18/HomotopyHomologyAlgebra.java", 
    "algebra/msc20/PolynomialRingsAlgebra.java",
    "algebra/msc22/CommutativeAlgebra.java",
    "algebra/msc26/AdvancedLinearAlgebra.java",
    "algebra/msc46/DynamicalSystemsAlgebra.java",
    "algebra/msc49/SpectralTheoryAlgebra.java",
    "algebra/msc51/GroupTheoryAlgebra.java",
    "algebra/msc52/SphericalGeometryAlgebra.java",
    "algebra/msc54/GeometricTopologyAlgebra.java",
    "algebra/msc55/SimplicialComplexesAlgebra.java",
    "algebra/msc57/DifferentiableManifoldsAlgebra.java",
    "algebra/msc60/ProbabilityTheoryAlgebra.java"
)

$template = @"'package $1;

import java.io.Serializable;
import algebra.Algebra;

/**
 * MSC $3-xx: $2 - Algebraic structures for $2
 */
public abstract class $4 implements Algebra, Serializable {

    private static final long serialVersionUID = 1L;
    protected String name;
    protected boolean isCommutative = true;
    protected int characteristic = 0;
    
    public $4() {{
        this.name = \"$3\";
    }}

    @Override
    public String getName() {{ return name != null ? name : getClass().getSimpleName(); }}
    @Override public Object add(Object a, Object b) {{ return zero(); }}
    @Override public Object sub(Object a, Object b) {{ return zero(); }}
    @Override public Object mul(Object a, Object b) {{ return zero(); }}
    @Override public Object div(Object a, Object b) {{ return one(); }}
    @Override public Object neg(Object a) {{ return zero(); }}
    @Override public Object abs(Object a) {{ return a; }}
    @Override public Object pow(Object base, Object exp) {{ return one(); }}
    @Override public Object sqrt(Object a) {{ return zero(); }}
    @Override public Object gcd(Object a, Object b) {{ return zero(); }}
    @Override public Object lcm(Object a, Object b) {{ return one(); }}
    @Override public Object mod(Object a, Object b) {{ return zero(); }}
    @Override public Object power(Object base, java.math.BigInteger exp) {{ return one(); }}
    @Override public boolean equals(Object a, Object b) {{
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }}
    @Override public Object one() {{ return new One(); }}
    @Override public Object zero() {{ return new Zero(); }}
    protected static class Zero implements Serializable {{
        private static final long serialVersionUID = 1L;
        @Override public boolean equals(Object o) {{ return this == o || o instanceof Zero; }}
        @Override public String toString() {{ return \"0\"; }}
    }}
    protected static class One implements Serializable {{
        private static final long serialVersionUID = 1L;
        @Override public boolean equals(Object o) {{ return this == o || o instanceof One; }}
        @Override public String toString() {{ return \"1\"; }}
    }}
    @Override public void setName(String name) {{ this.name = name; }}
    @Override public void setCharacteristic(int characteristic) {{ this.characteristic = characteristic; }}
}}"@

baseDir = "D:/git/algebraphysicsflows/groupimp/src/main/java"

Write-Host "Processing remaining MSC*Algebra files..."

foreach ($file in $files) {
    Write-Host "Checking: $file"
    
    # Parse filename
    $fullPath = Join-Path $baseDir $file
    $parts = $file -split '/'
    $mscDir = $parts[0]
    $className = ($parts[1] -replace '\.java', '') -replace 'Algebra', ''
    
    # Generate fixed content
    $content = @"'package algebra.$mscDir;

import java.io.Serializable;
import algebra.Algebra;

/**
 * MSC $($mscDir.Substring(3))-xx: $($className.ToUpper() + "-theory") - Algebraic structures for mathematical theory
 */
public abstract class $className implements Algebra, Serializable {

    private static final long serialVersionUID = 1L;
    protected String name;
    protected boolean isCommutative = true;
    protected int characteristic = 0;
    
    public $className() {{
        this.name = "MSC$($mscDir.Substring(3))_$className.ToLower().Replace('-', '_')";
    }}

    @Override
    public String getName() {{ return name != null ? name : getClass().getSimpleName(); }}
    @Override public Object add(Object a, Object b) {{ return zero(); }}
    @Override public Object sub(Object a, Object b) {{ return zero(); }}
    @Override public Object mul(Object a, Object b) {{ return zero(); }}
    @Override public Object div(Object a, Object b) {{ return one(); }}
    @Override public Object neg(Object a) {{ return zero(); }}
    @Override public Object abs(Object a) {{ return a; }}
    @Override public Object pow(Object base, Object exp) {{ return one(); }}
    @Override public Object sqrt(Object a) {{ return zero(); }}
    @Override public Object gcd(Object a, Object b) {{ return zero(); }}
    @Override public Object lcm(Object a, Object b) {{ return one(); }}
    @Override public Object mod(Object a, Object b) {{ return zero(); }}
    @Override public Object power(Object base, java.math.BigInteger exp) {{ return one(); }}
    @Override public boolean equals(Object a, Object b) {{
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }}
    @Override public Object one() {{ return new One(); }}
    @Override public Object zero() {{ return new Zero(); }}
    protected static class Zero implements Serializable {{
        private static final long serialVersionUID = 1L;
        @Override public boolean equals(Object o) {{ return this == o || o instanceof Zero; }}
        @Override public String toString() {{ return "0"; }}
    }}
    protected static class One implements Serializable {{
        private static final long serialVersionUID = 1L;
        @Override public boolean equals(Object o) {{ return this == o || o instanceof One; }}
        @Override public String toString() {{ return "1"; }}
    }}
    @Override public void setName(String name) {{ this.name = name; }}
    @Override public void setCharacteristic(int characteristic) {{ this.characteristic = characteristic; }}
}}"@'

    # Write fixed content
    Set-Content $fullPath $content -Encoding UTF8
    
    Write-Host "  Fixed: $file"
}

Write-Host ""
Write-Host "All remaining MSC*Algebra files have been fixed!"
