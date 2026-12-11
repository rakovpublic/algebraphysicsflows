#!/bin/bash

# Fix all concrete algebra files in one go

echo "=== Fixing Serializable imports ==="
for file in src/main/java/algebra/concrete/*.java; do
    if grep -q "import java.io.Serializable;" "$file" 2>/dev/null; then
        echo "Fixing: $(basename $file)"
        sed -i 's/import java\.io\.Serializable;/import mathematics.core.SerializableCore;/' "$file"
        sed -i 's/implements Serializable {/implements SerializableCore {/' "$file"
        sed -i 's/implements Serializable$/implements SerializableCore/' "$file"
    fi
done

echo ""
echo "=== Fixing .algebra() calls ==="
for file in src/main/java/algebra/concrete/*.java; do
    if grep -qE '\b\.algebra\(\)\b' "$file" 2>/dev/null; then
        echo "Fixing: $(basename $file)"
        # Only replace exact .algebra() with arguments after comma
        sed -i 's/\([^,]*\)self\.algebra()/\1self.getAlgebra()/g' "$file"
    fi
done

echo ""
echo "=== Verification ==="
for file in src/main/java/algebra/concrete/*.java; do
    name=$(basename $file)
    has_import=$(grep -c "import mathematics.core.SerializableCore;" "$file" 2>/dev/null || echo 0)
    has_correct_impl=$(grep -c "implements SerializableCore {" "$file" 2>/dev/null || echo 0)
    has_old_impl=$(grep -c "implements Serializable[^C]" "$file" 2>/dev/null || echo 0)
    
    # Check for .algebra() that needs fixing (not method signatures or truth.algebra, etc.)
    bad_calls=$(grep -oE '\b\.algebra\(\)' "$file" 2>/dev/null | wc -l)
    
    status="OK"
    if [ "$has_old_impl" -gt 0 ]; then
        status="FAIL: implements Serializable (not Core)"
    fi
    if [ "$bad_calls" -gt 0 ]; then
        status="FAIL: has .algebra() calls"
    fi
    
    echo "$name: $status (import=$has_import, impl=$has_correct_impl/$has_old_impl, .algebra()=$bad_calls)"
done
