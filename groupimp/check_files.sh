#!/bin/bash

echo "=== Checking for Serializable issues ==="
for file in src/main/java/algebra/concrete/*.java; do
    name=$(basename "$file")
    
    # Check for Serializable without Core
    if grep -q 'implements.*java\.io\.Serializable[^C]' "$file" 2>/dev/null; then
        echo "ISSUE: $name uses java.io.Serializable directly"
    fi
    
    # Check for Serializable without SerializableCore
    if grep -q 'implements.*Serializable([^C])' "$file" 2>/dev/null; then
        if ! grep -q 'implements.*SerializableCore' "$file"; then
            echo "ISSUE: $name has Serializable, not SerializableCore"
        fi
    fi
    
    # Check for .algebra() method calls (need careful check)
    # Look for patterns like self.algebra(), truth.algebra(), etc.
    algebra_count=$(grep -oE '\w+\.algebra\(\)' "$file" 2>/dev/null | wc -l)
    if [ "$algebra_count" -gt 0 ]; then
        echo "INFO: $name has $algebra_count .algebra() calls"
    fi
done

echo ""
echo "=== Detailed analysis of specific files ==="

# Check BooleanAlgebra.java
echo "--- BooleanAlgebra.java ---"
if [ -f "src/main/java/algebra/concrete/BooleanAlgebra.java" ]; then
    grep -n "Serializable\|getAlgebra\(\)" src/main/java/algebra/concrete/BooleanAlgebra.java || echo "Not found or empty"
fi

# Check PrimeField.java  
echo ""
echo "--- PrimeField.java ---"
if [ -f "src/main/java/algebra/concrete/PrimeField.java" ]; then
    grep -n "Serializable\|algebra()" src/main/java/algebra/concrete/PrimeField.java || echo "Not found or empty"
fi
