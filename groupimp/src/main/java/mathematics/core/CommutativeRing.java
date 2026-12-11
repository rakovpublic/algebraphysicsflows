package mathematics.core;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/**
 * Commutative Ring structure with exact arithmetic.
 * MSC2020: 13-xx (Commutative Rings)
 */
public class CommutativeRing implements Serializable {
    
    public static final long serialVersionUID = 1L;
    
    private BigInteger charZero;  // Characteristic of the ring (0 for characteristic 0)
    private boolean isIntegralDomain;
    private boolean hasUnity;
    
    private transient Object zeroElement;
    private transient Object oneElement;
    
    public CommutativeRing() {
        this.charZero = BigInteger.ZERO;
        this.isIntegralDomain = true;
        this.hasUnity = true;
        this.zeroElement = Integer.valueOf(0);
        this.oneElement = Integer.valueOf(1);
    }
    
    /**
     * Create commutative ring with specified characteristic.
     */
    public CommutativeRing(BigInteger characteristic, boolean hasUnity) {
        this.charZero = characteristic;
        this.hasUnity = hasUnity;
        if (hasUnity) {
            this.zeroElement = BigInteger.ZERO;
            this.oneElement = BigInteger.ONE;
        } else {
            this.zeroElement = BigInteger.ZERO;
        }
    }
    
    /**
     * Create polynomial ring over a base ring.
     */
    public static CommutativeRing ofPolynomialRing(CommutativeRing base, int numVariables) {
        CommutativeRing ring = new CommutativeRing();
        ring.charZero = base.charZero;
        ring.isIntegralDomain = base.isIntegralDomain;
        ring.hasUnity = base.hasUnity;
        ring.zeroElement = base.zeroElement;
        ring.oneElement = base.oneElement;
        return ring;
    }
    
    /**
     * Get zero element.
     */
    public Object getZero() {
        return zeroElement;
    }
    
    /**
     * Get one element.
     */
    public Object getOne() {
        return oneElement;
    }
    
    /**
     * Check if ring has unity (1 ≠ 0).
     */
    public boolean hasUnity() {
        return hasUnity && !getZero().equals(getOne());
    }
    
    /**
     * Get characteristic of the ring.
     */
    public BigInteger getCharacteristic() {
        return charZero;
    }
    
    /**
     * Create quotient ring by ideal (simplified - actual implementation needs ideal structure).
     */
    public CommutativeRing quotientByIdeal(List<String> generators) {
        // Placeholder for proper ideal quotient implementation
        // Returns a new ring modulo the given generators
        return this; // Simplified - should implement proper quotient logic
    }
    
    /**
     * Compute direct product of rings.
     */
    public static CommutativeRing directProduct(CommutativeRing... rings) {
        if (rings == null || rings.length == 0) {
            throw new IllegalArgumentException("Need at least one ring");
        }
        
        // Find common characteristic (Lcm of all characteristics)
        BigInteger charZero = BigInteger.ONE;
        for (CommutativeRing r : rings) {
            charZero = lcm(charZero, r.getCharacteristic());
        }
        
        CommutativeRing product = new CommutativeRing(charZero, true);
        return product;
    }
    
    private static BigInteger gcd(BigInteger a, BigInteger b) {
        return a.gcd(b);
    }
    
    private static BigInteger lcm(BigInteger a, BigInteger b) {
        if (a.equals(BigInteger.ZERO)) return a;
        if (b.equals(BigInteger.ZERO)) return b;
        BigInteger g = a.divide(gcd(a, b));
        return g.multiply(b).abs();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("CommutativeRing{");
        sb.append("characteristic=").append(charZero);
        sb.append(", isIntegralDomain=").append(isIntegralDomain);
        sb.append("}");
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CommutativeRing that = (CommutativeRing) o;
        return charZero.equals(that.charZero) && isIntegralDomain == that.isIntegralDomain && hasUnity == that.hasUnity;
    }
    
    @Override
    public int hashCode() {
        int result = charZero.hashCode();
        result = 31 * result + (isIntegralDomain ? 1 : 0);
        result = 31 * result + (hasUnity ? 1 : 0);
        return result;
    }
}
