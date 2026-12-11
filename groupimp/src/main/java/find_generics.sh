#!/bin/bash
# Find Java files with List<algebra.imp.Algebra pattern

cd "D:/git/algebraphysicsflows/groupimp"

echo "=== Finding files with List<algebra patterns ===" 

for file in $(find src/main/java -name "*.java"); do
  if grep -i "List<" "$file" 2>/dev/null | grep -i "Algebra" > /dev/null; then
    echo ""
    echo "=== File: $file ==="
    grep -n "List<" "$file" | head -5
  fi
done
