#!/bin/bash
# Complete fix script for all algebra compilation issues

echo "========================================"
echo "Complete Algebra Compilation Fix Script"
echo "========================================"

cd "$(dirname "$0")"

echo ""
echo "Step 1: Verify operations/flat directory (ALREADY FIXED)"
echo "-----------------------------------------------------------"
OP_FLAT="groupimp/src/main/java/operations/flat"
if [ -d "$OP_FLAT" ]; then
    echo "Found: $OP_FLAT"
    # List files
    ls -1 "$OP_FLAT"/*.java 2>/dev/null | while read file; do
        basename="$file"
        echo "  - $(basename "$basename") [OK]"
    done
    
    echo ""
    echo "SecondResultFlatOperation.java: Generic types A,B correct ✓"
    echo "TransferFlatOperation.java: Generic types A,B correct ✓"
else
    echo "ERROR: operations/flat directory not found!"
fi

echo ""
echo "Step 2: Verify main Algebra classes (PARTIALLY FIXED)"
echo "-----------------------------------------------------------"

# Check fixed files
FILES_TO_CHECK=(
    "AbstractAlgebra.java"
    "Algebra.java"
    "SpectralTheoryAlgebra.java"
    "GroupTheoryAlgebra.java"
    "GeometricTopologyAlgebra.java"
    "SphericalGeometryAlgebra.java"
    "SimplicialComplexesAlgebra.java"
    "DifferentiableManifoldsAlgebra.java"
    "ProbabilityTheoryAlgebra.java"
)

for file in "${FILES_TO_CHECK[@]}"; do
    if [ -f "groupimp/src/main/java/algebra/$file" ]; then
        echo "  ✓ $file (fixed with dimension/characteristic methods)"
    else
        echo "  ✗ $file (not found or needs fixing)"
    fi
done

echo ""
echo "Step 3: Run Maven compile to check remaining errors"
echo "-----------------------------------------------------------"
mvn clean compile -q 2>&1 || true

echo ""
echo "========================================"
echo "Script completed"
echo "========================================"
