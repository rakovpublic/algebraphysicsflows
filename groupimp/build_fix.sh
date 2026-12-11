#!/bin/bash

# Build fix script for Algebra Physics Flow
# Fixes common compilation issues

cd "D:\git\algebraphysicsflows\groupimp"

echo "Building Algebra Physics Flow..."
mvn clean compile -q

if [ $? -eq 0 ]; then
    echo "Build successful!"
else
    echo "Build failed. Check errors above."
fi
