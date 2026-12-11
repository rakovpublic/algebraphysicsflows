#!/bin/bash
# Compile dependencies in order

echo "=== Compiling Algebra Physics Flow Dependencies ==="
cd /d "D:\git\algebraphysicsflows"

# List and compile core algebra files
echo "Core algebra interface:"
javac groupimp/src/main/java/algebra/Algebra.java 2>&1

echo ""
echo "Abstract algebra:"
javac groupimp/src/main/java/mathematics/core/AbstractAlgebra.java 2>&1

echo ""
echo "Domain class:"  
javac groupimp/src/main/java/mathematics/core/Domain.java 2>&1

echo ""
echo "ConcreteAlgebra:"
javac groupimp/src/main/java/algebra/ConcreteAlgebra.java 2>&1

echo ""
echo "Field extension:"
javac groupimp/src/main/java/algebra/FieldExtension.java 2>&1

echo ""
echo "MathTool:"
javac groupimp/src/main/java/mathematics/core/MathTool.java 2>&1

echo ""
echo "=== Compilation Complete ==="
