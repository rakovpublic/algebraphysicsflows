#!/bin/bash
# Comprehensive fix script for all algebra classes with missing setDimension/setCharacteristic methods

# List all algebra files that need fixing
echo "Checking for Algebra compilation errors..."

# Check each file and report issues
for file in $(find "groupimp/src/main/java/algebra" -name "*.java" -type f); do
    echo "=== $file ==="
    cat "$file" | grep -n "setDimension\|setCharacteristic\|isFiniteDimensional" || true
done

echo "Done checking."
