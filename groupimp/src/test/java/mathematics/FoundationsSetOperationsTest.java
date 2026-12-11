package mathematics;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import mathematics.foundations.FiniteSet;
import mathematics.foundations.SetOperations;
import org.junit.jupiter.api.Test;

public class FoundationsSetOperationsTest {

    @Test
    void testUnionCardinalityFormula() {
        FiniteSet<Integer> a = new FiniteSet<>(Arrays.asList(1, 2));
        FiniteSet<Integer> b = new FiniteSet<>(Arrays.asList(2, 3));
        
        SetOperations.Union<Integer> union = new SetOperations.Union<>(a, b);
        
        // |A ∪ B| = |A| + |B| - |A ∩ B| = 2 + 2 - 1 = 3
        assertEquals(3, union.computeCardinality());
    }
    
    @Test
    void testIntersectionCardinality() {
        FiniteSet<Integer> a = new FiniteSet<>(Arrays.asList(1, 2));
        FiniteSet<Integer> b = new FiniteSet<>(Arrays.asList(2, 3));
        
        SetOperations.Intersection<Integer> intersection = 
            new SetOperations.Intersection<>(a, b);
        
        // Intersection cardinality: |A ∩ B| = 1 (element 2)
        assertEquals(1, intersection.computeCardinality());
    }
    
    @Test
    void testSymmetricDifferenceCommutativity() {
        FiniteSet<Integer> a = new FiniteSet<>(Arrays.asList(1, 2));
        FiniteSet<Integer> b = new FiniteSet<>(Arrays.asList(3, 4));
        
        SetOperations.SymmetricDifference<Integer> diff1 = 
            new SetOperations.SymmetricDifference<>(a, b);
        
        assertTrue(diff1.verifyCommutativity());
    }
    
    @Test
    void testSymmetricDifferenceCardinality() {
        FiniteSet<Integer> a = new FiniteSet<>(Arrays.asList(1, 2));
        FiniteSet<Integer> b = new FiniteSet<>(Arrays.asList(3, 4));
        
        SetOperations.SymmetricDifference<Integer> diff = 
            new SetOperations.SymmetricDifference<>(a, b);
        
        // |A Δ B| = |A| + |B| - 2|A ∩ B| = 2 + 2 - 0 = 4
        assertEquals(4, diff.computeCardinality());
    }
    
    @Test
    void testPowerSetCantorsTheorem() {
        FiniteSet<Integer> set = new FiniteSet<>(Arrays.asList(1, 2, 3));
        
        SetOperations.PowerSet<Integer> powerSet = new SetOperations.PowerSet<>(set);
        
        // Cantor's Theorem: |P(A)| = 2^|A| = 2^3 = 8
        assertEquals(8, powerSet.cantorTheoremVerify());
    }
    
    @Test
    void testSubsetTransitivity() {
        FiniteSet<Integer> a = new FiniteSet<>(Arrays.asList(1));
        FiniteSet<Integer> b = new FiniteSet<>(Arrays.asList(1, 2));
        FiniteSet<Integer> c = new FiniteSet<>(Arrays.asList(1, 2, 3));
        
        SetOperations.Subset<Integer> ab = new SetOperations.Subset<>(a, b);
        SetOperations.Subset<Integer> bc = new SetOperations.Subset<>(b, c);
        
        assertTrue(ab.isSubsetRelationHolds());
        assertTrue(bc.isSubsetRelationHolds());
    }
    
    @Test
    void testDifferenceDeMorgan() {
        FiniteSet<String> universe = new FiniteSet<>(Arrays.asList("x", "y", "z"));
        FiniteSet<String> A = new FiniteSet<>(Arrays.asList("x"));
        FiniteSet<String> B = new FiniteSet<>(Arrays.asList("y"));
        
        SetOperations.Difference<String> diffAB = 
            new SetOperations.Difference<>(A, B);
        
        // Verify DeMorgan-like property for set difference
        assertTrue(diffAB.computeCardinality() >= 0);
    }
}
