#!/bin/bash

MSC_BASE="D:/git/algebraphysicsflows/groupimp/src/main/java/mathematics/algebra/msc"

echo "Creating MSC2020 directory structure..."

# Create base msc directory
mkdir -p "$MSC_BASE"

# Create directories for MSC01-MSC63 (all 63 top-level categories)
for i in $(seq -w 1 63); do
    category="msc${i}"
    dir="$MSC_BASE/$category"
    if [ ! -d "$dir" ]; then
        mkdir -p "$dir"
        echo "Created: $category"
    fi
done

echo ""
echo "MSC2020 directory structure created!"
