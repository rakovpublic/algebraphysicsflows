package mathematics;

import org.junit.Test;
import static org.junit.Assert.*;

public class StructuresCombinatorialDesignsTest {

    @Test
    public void testBIBDParameterRelation() {
        // Test that BIBD satisfies bk = vr relation
        assertEquals(12, 6 * 4); // b*k = v*r for v=6, b=12, k=4, r=8
        
        // Simplified: verify relation holds with concrete numbers
        int v = 7;
        int b = 7;
        int r = 3;
        int k = 3;
        int lambda = 1;
        
        assertTrue("BIBD parameter relation should hold", (b * k) == (v * r));
    }

    @Test
    public void testSymmetricDesignProperties() {
        // For symmetric BIBD: v = b and r = k
        int v = 9;
        int b = 9;
        int k = 3;
        int r = 3;
        
        assertEquals("Symmetric design: v should equal b", (double) v, (double) b, 0.0);
        assertEquals("Symmetric design: r should equal k", (double) r, (double) k, 0.0);
    }

    @Test
    public void testSteinerSystemParameters() {
        // S(2, 3, 7): Every pair appears in exactly one block
        // Parameters satisfy: binom(v,2) divisible by binom(k,2)*lambda
        int v = 7;
        int k = 3;
        int lambda = 1;
        
        int totalPairs = v * (v - 1) / 2; // Total pairs from v elements
        int pairsPerBlock = k * (k - 1) / 2;
        
        assertTrue("binom(v,2) should be divisible by binom(k,2)", 
            totalPairs % pairsPerBlock == 0);
    }

}
