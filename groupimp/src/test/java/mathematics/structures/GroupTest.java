package mathematics.structures;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for Group implementations.
 */
public class GroupTest {
    
    @Test
    public void testCyclicGroupOrder() {
        CyclicGroup group = new CyclicGroup(5);
        assertEquals(5, ((CyclicGroup) group).getOrder());
    }
    
    @Test
    public void testCyclicGroupIdentity() {
        CyclicGroup group = new CyclicGroup(7);
        Object identity = ((CyclicGroup) group).getIdentity();
        assertNotNull(identity);
        assertEquals(0, identity);
    }
    
    @Test
    public void testCyclicGroupMultiplication() {
        CyclicGroup group = new CyclicGroup(12);
        
        Integer a = 3;
        Integer b = 5;
        Object product = ((CyclicGroup) group).multiply(a, b);
        
        assertEquals((int)((Integer) 8), (int)product);  // (3+5) mod 12 = 8
    }
    
    @Test
    public void testCyclicGroupInverse() {
        CyclicGroup group = new CyclicGroup(10);
        
        Integer a = 7;
        Object inv = ((CyclicGroup) group).inverse(a);
        
        // Inverse of 7 mod 10 is -7 ≡ 3 mod 10
        assertEquals(3, inv);
    }
    
    @Test
    public void testCyclicGroupClosure() {
        CyclicGroup group = new CyclicGroup(6);
        
        Object a = 4;
        Object b = 5;
        Object product = ((CyclicGroup) group).multiply(a, b);
        
        // Product should be in [0, 5]
        assertTrue(((Integer) product).intValue() >= 0 && 
                   ((Integer) product).intValue() < 6);
    }
    
    @Test
    public void testCyclicGroupAssociativity() {
        CyclicGroup group = new CyclicGroup(9);
        
        Integer a = 2;
        Integer b = 4;
        Integer c = 5;
        
        Object left = ((CyclicGroup) group).multiply(
            ((CyclicGroup) group).multiply(a, b), c);
        
        Object right = ((CyclicGroup) group).multiply(
            a, ((CyclicGroup) group).multiply(b, c));
        
        assertTrue(((CyclicGroup) group).isEqual(left, right));
    }
    
    @Test
    public void testCyclicGroupIdentityProperty() {
        CyclicGroup group = new CyclicGroup(8);
        Object identity = ((CyclicGroup) group).getIdentity();
        
        Integer a = 5;
        
        assertEquals(a, ((CyclicGroup) group).multiply(a, identity));
        assertEquals(a, ((CyclicGroup) group).multiply(identity, a));
    }
    
    @Test
    public void testCyclicGroupInverseProperty() {
        CyclicGroup group = new CyclicGroup(11);
        Object identity = ((CyclicGroup) group).getIdentity();
        
        Integer a = 7;
        Object inv = ((CyclicGroup) group).inverse(a);
        
        assertEquals(identity, ((CyclicGroup) group).multiply(a, inv));
        assertEquals(identity, ((CyclicGroup) group).multiply(inv, a));
    }
    
    @Test
    public void testInfiniteCyclicGroup() {
        CyclicGroup infinite = new CyclicGroup();
        
        // Infinite cyclic group has no order limit
        assertTrue(((CyclicGroup) infinite).getOrder() == 0 || 
                   ((CyclicGroup) infinite).getOrder() > 1000);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testNegativeOrderThrows() {
        new CyclicGroup(-5);
    }
}
