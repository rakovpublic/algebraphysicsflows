package mathematics.core;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test VectorSpace implementation with MSC 15Vxx coverage.
 */
public class VectorSpaceTest {
    
    @Test
    public void testZeroVectorCreation() {
        VectorSpace vs = new VectorSpace("2");
        Object zeroVector = vs.getZeroVector();
        
        assertNotNull(zeroVector);
        assertTrue(zeroVector.toString().contains("0"));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDimension() {
        new VectorSpace("-1"); // Should throw
    }
    
    @Test
    public void testAdditionClosure() {
        VectorSpace vs = new VectorSpace("2");
        
        Object v1 = vs.createZeroVector(2);
        Object v2 = vs.createBasisVector(0, 2);
        
        Object sum = vs.add(v1, v2);
        
        assertNotNull(sum);
    }
    
    @Test
    public void testScalarMultiplicationClosure() {
        VectorSpace vs = new VectorSpace("2");
        Object v = vs.createBasisVector(0, 2);
        Object scalar = 2;
        
        Object scaled = vs.scalarMult(scalar, v);
        
        assertNotNull(scaled);
    }
    
    @Test
    public void testDotProduct() {
        VectorSpace vs = new VectorSpace("3");
        
        // Create a simple vector [1, 1, 1]
        Object[] components = {1.0, 1.0, 1.0};
        Object v1 = createVector(vs, components);
        
        Object dotResult = vs.dotProduct(v1, v1);
        
        assertNotNull(dotResult);
    }
    
    @Test
    public void testNorm() {
        VectorSpace vs = new VectorSpace("3");
        
        Object[] components = {3.0, 4.0, 0.0}; // Right triangle: 3-4-5
        Object v = createVector(vs, components);
        
        double normResult = vs.norm(v);
        
        assertEquals(5.0, normResult, 0.001);
    }
    
    @Test(expected = UnsupportedOperationException.class)
    public void testCrossProductInR2() {
        VectorSpace vs = new VectorSpace("2");
        
        Object[] components1 = {1.0, 0.0};
        Object[] components2 = {0.0, 1.0};
        
        Object v1 = createVector(vs, components1);
        Object v2 = createVector(vs, components2);
        
        vs.crossProduct(v1, v2); // Should throw - cross product only for R^3
    }
    
    @Test
    public void testCrossProductInR3() {
        VectorSpace vs = new VectorSpace("3");
        
        Object[] components1 = {1.0, 0.0, 0.0}; // x-axis
        Object[] components2 = {0.0, 1.0, 0.0}; // y-axis
        
        Object v1 = createVector(vs, components1);
        Object v2 = createVector(vs, components2);
        
        Object crossProductResult = vs.crossProduct(v1, v2);
        
        assertNotNull(crossProductResult);
        assertTrue(crossProductResult.toString().contains("z")); // Should be z-axis
    }
    
    @Test
    public void testVectorSpaceAxioms() {
        VectorSpace vs = new VectorSpace("2");
        boolean axiomsHold = vs.verifyVectorSpaceAxioms();
        
        assertTrue(axiomsHold);
    }
    
    @Test
    public void testBasisVectorsLinearIndependence() {
        VectorSpace vs = new VectorSpace("3");
        
        Object[] basis1 = {1.0, 0.0, 0.0};
        Object[] basis2 = {0.0, 1.0, 0.0};
        Object[] basis3 = {0.0, 0.0, 1.0};
        
        Object v1 = createVector(vs, basis1);
        Object v2 = createVector(vs, basis2);
        Object v3 = createVector(vs, basis3);
        
        // They should be linearly independent (not in each other's span)
        assertFalse(vs.isInSpan(v1, java.util.List.of(v2, v3)));
    }
    
    @Test
    public void testScalarZeroIdentity() {
        VectorSpace vs = new VectorSpace("2");
        Object zeroVector = vs.getZeroVector();
        
        // Adding zero vector should not change the other vector
        Object identityResult = vs.add(zeroVector, zeroVector);
        
        assertNotNull(identityResult);
    }
    
    @Test
    public void testCharacteristic() {
        VectorSpace vs = new VectorSpace("3");
        
        int characteristic = vs.getCharacteristic();
        
        assertEquals(0, characteristic); // Characteristic 0 for R^n
    }
    
    @Test
    public void testNameSetting() {
        VectorSpace vs = new VectorSpace("2");
        String oldName = vs.getName();
        
        vs.setName("Q^2");
        
        assertEquals("Q^2", vs.getName());
    }
    
    @Test
    public void testVectorImplEquality() {
        VectorImpl v1 = new VectorImpl(3, java.util.List.of(1.0, 2.0, 3.0));
        VectorImpl v2 = new VectorImpl(3, java.util.List.of(1.0, 2.0, 3.0));
        VectorImpl v3 = new VectorImpl(3, java.util.List.of(4.0, 5.0, 6.0));
        
        assertTrue(v1.equals(v2));
        assertFalse(v1.equals(v3));
        assertEquals(v1.hashCode(), v2.hashCode());
    }
    
    @Test
    public void testVectorImplAddition() {
        VectorImpl v1 = new VectorImpl(2, java.util.List.of(1.0, 2.0));
        VectorImpl v2 = new VectorImpl(2, java.util.List.of(3.0, 4.0));
        
        VectorImpl sum = v1.add(v2);
        
        assertNotNull(sum);
    }
    
    @Test
    public void testVectorImplScalarMultiplication() {
        VectorImpl v = new VectorImpl(2, java.util.List.of(1.0, 2.0));
        double scalar = 3;
        
        VectorImpl scaled = v.scalarMultiply(scalar);
        
        assertNotNull(scaled);
    }
    
    @Test(expected = UnsupportedOperationException.class)
    public void testVectorImplCrossProductInR2() {
        VectorImpl v1 = new VectorImpl(2, java.util.List.of(1.0, 2.0));
        VectorImpl v2 = new VectorImpl(2, java.util.List.of(3.0, 4.0));
        
        v1.crossProduct(v2); // Should throw
    }
    
    @Test(expected = UnsupportedOperationException.class)
    public void testVectorImplCrossProductDifferentDimensions() {
        VectorImpl v1 = new VectorImpl(3, java.util.List.of(1.0, 2.0, 3.0));
        VectorImpl v2 = new VectorImpl(2, java.util.List.of(4.0, 5.0));
        
        v1.crossProduct(v2); // Should throw
    }
    
    private Object createVector(VectorSpace vs, Object[] components) {
        VectorImpl v = new VectorImpl(components.length);
        for (int i = 0; i < components.length && i < v.getDimension(); i++) {
            v.setComponent(i, components[i]);
        }
        return v;
    }
}
