package mathematics.core;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * Mutable wrapper for BigInteger allowing arithmetic operations.
 */
public class MutableBigInteger implements SerializableCore {
    
    private static final long serialVersionUID = 1L;
    private BigInteger value;
    
    public MutableBigInteger() {
        this.value = BigInteger.ZERO;
    }
    
    public MutableBigInteger(BigInteger value) {
        this.value = (value != null) ? value : BigInteger.ZERO;
    }
    
    /**
     * Add another MutableBigInteger to this.
     */
    public MutableBigInteger add(MutableBigInteger other) {
        if (other == null || other.value == null) {
            return this;
        }
        this.value = this.value.add(other.value);
        return this;
    }
    
    /**
     * Subtract another MutableBigInteger from this.
     */
    public MutableBigInteger subtract(MutableBigInteger other) {
        if (other == null || other.value == null) {
            return this;
        }
        this.value = this.value.subtract(other.value);
        return this;
    }
    
    /**
     * Multiply this by another MutableBigInteger.
     */
    public MutableBigInteger multiply(MutableBigInteger other) {
        if (other == null || other.value == null) {
            return this;
        }
        this.value = this.value.multiply(other.value);
        return this;
    }
    
    /**
     * Get the current value.
     */
    public BigInteger getValue() {
        return value;
    }
    
}
