#!/bin/bash
# Final compilation error fixes for Algebra Physics Flow

echo "=== APPLYING FINAL COMPILATION FIXES ==="
cd "D:/git/algebraphysicsflows/groupimp"

# Run Python-based comprehensive fixes
python fix_all_errors.py

# Clean and recompile with Maven
echo "=== RUNNING MAVEN COMPILE ==="
mvn clean compile -q
