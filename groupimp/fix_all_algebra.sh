#!/bin/bash
# Fix all Algebra<T> references - batch processing script

# Process each file individually due to PowerShell limitations
for pattern in "AbstractIntegerAlgebra" "FiniteCoconeAlgebra" "FiniteIntegerFunctionAlgebra" \
               "FiniteMarkovAlgebra" "FiniteProbabilityAlgebra" "FiniteFunctorAlgebra" \
               "SimplicialHomotopyEquivalenceAlgebra" "RelativeSimplicialTripleMapAlgebra" \
               "SimplicialChainEquivalenceAlgebra"; do

    FILE="src/main/java/algebra/concrete/${pattern}.java"
    
    if [ -f "$FILE" ]; then
        echo "Processing $FILE"
        
        # Read file and remove generic types
        cat "$FILE" | while IFS= read -r line || [[ -n "$line" ]]; do
            # Replace Algebra<T> with Algebra  
            new_line=$(echo "$line" | sed 's/Algebra<[^>]*>/Algebra/g')
            
            # Fix implements lines
            if echo "$new_line" | grep -q "implements.*Algebra<Object>"; then
                new_line=$(echo "$new_line" | sed 's/implements.*Algebra<Object>/implements Algebra/g')
            fi
            
            echo "$new_line"
        done > "/tmp/${pattern}_fixed.java"
        
        # Copy back
        cp "/tmp/${pattern}_fixed.java" "$FILE"
    else
        echo "File not found: $FILE"
    fi
done

echo "Batch fix complete"
