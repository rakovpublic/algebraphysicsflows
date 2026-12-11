package algebra;

import java.util.Map;

/**
 * Ring - An abstract algebraic structure supporting addition and multiplication.
 * 
 * A ring is a set R equipped with two binary operations (+ and *) satisfying:
 * 1. (R, +) forms an abelian group
 * 2. Multiplication is associative
 * 3. Left and right distributive laws hold
 */
public interface Ring {
    
    // Basic operations
    Object zero();
    Object one();
    
    /**
     * Add two elements in the ring
     */
    Object add(Object a, Object b);
    
    /**
     * Subtract two elements in the ring
     */
    Object subtract(Object a, Object b);
    
    /**
     * Multiply two elements in the ring
     */
    Object multiply(Object a, Object b);
    
    /**
     * Scalar multiplication (for modules)
     */
    default Object scalarMultiply(Object r, Object x) {
        return multiply(r, x);
    }
    
    /**
     * Check if an element is zero
     */
    boolean isZero(Object a);
    
    /**
     * Negate an element
     */
    Object negate(Object a);
    
    // Optional operations
    default Object pow(Object base, int exponent) {
        throw new UnsupportedOperationException("Power operation not supported");
    }
    
    default Object divide(Object a, Object b) {
        throw new UnsupportedOperationException("Division not supported in this ring");
    }
    
    /**
     * Get the characteristic of the ring (0 for fields/infinite rings)
     */
    default int getCharacteristic() {
        return 0;
    }
}
