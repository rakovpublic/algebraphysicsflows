package mathematics.core;

import org.junit.jupiter.api.Test;
import java.math.BigInteger;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Property-based tests for CommutativeRing.
 */
class CommutativeRingVerificationTest {
    
    @Test
    void testCharacteristicZero() {
        // Characteristic 0 ring should have no positive integer n where n*1 = 0
        CommutativeRing ring = new CommutativeRing(BigInteger.ZERO, true);
        
        assertTrue(ring.getCharacteristic().equals(BigInteger.ZERO));
        assertTrue(ring.hasUnity());
    }
    
    @Test
    void testCharacteristicFinite() {
        // In characteristic p, p*1 = 0
        BigInteger p = BigInteger.valueOf(7);
        CommutativeRing ring = new CommutativeRing(p, true);
        
        assertEquals(p, ring.getCharacteristic());
    }
    
    @Test
    void testPolynomialRingCreation() {
        CommutativeRing base = new CommutativeRing(BigInteger.ZERO, true);
        CommutativeRing polyRing = CommutativeRing.ofPolynomialRing(base, 2);
        
        assertNotNull(polyRing);
        assertEquals(base.getCharacteristic(), polyRing.getCharacteristic());
    }
    
    @Test
    void testUnityExists() {
        CommutativeRing ring = new CommutativeRing(BigInteger.ZERO, true);
        
        assertTrue(ring.hasUnity());
        // Zero element should not equal one in a proper ring
        assertFalse(ring.getZero().equals(ring.getOne()));
    }
    
    @Test
    void testZeroElement() {
        CommutativeRing ring = new CommutativeRing();
        
        assertNotNull(ring.getZero());
    }
    
    @Test
    void testOneElement() {
        CommutativeRing ring = new CommutativeRing();
        
        assertNotNull(ring.getOne());
    }
}
