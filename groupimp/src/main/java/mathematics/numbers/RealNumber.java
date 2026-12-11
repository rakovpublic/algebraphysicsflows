package mathematics.numbers;

import java.io.Serializable;

/**
 * Real number approximation using rational continued fraction representation.
 * Provides high-precision real arithmetic with configurable precision.
 */
public final class RealNumber implements Serializable, Comparable<RealNumber> {

    private static final long serialVersionUID = 1L;
    private final RationalNumber approximation;
    private final int precisionBits;

    /**
     * Default constructor using double for initialization.
     */
    public RealNumber(double value) {
        this.approximation = new RationalNumber((int) value, 1);
        this.precisionBits = 64;
    }

    /**
     * Creates from rational number with given precision.
     */
    public RealNumber(RationalNumber rational, int precisionBits) {
        this.approximation = rational;
        this.precisionBits = precisionBits;
    }

    /**
     * Gets the rational approximation.
     */
    public RationalNumber getApproximation() {
        return approximation;
    }

    /**
     * Gets number of precision bits.
     */
    public int getPrecisionBits() {
        return precisionBits;
    }

    /**
     * Checks if this represents a whole number.
     */
    public boolean isWholeNumber() {
        return approximation.getDenominator().value == 1;
    }

    /**
     * Converts to integer if whole number.
     */
    public Integer intValue() {
        if (isWholeNumber()) {
            return approximation.getNumerator();
        }
        throw new IllegalArgumentException("Not a whole number");
    }

    /**
     * Converts to double (for compatibility).
     */
    public double toDouble() {
        int num = approximation.getNumerator().value;
        int den = approximation.getDenominator().value;
        return den != 0 ? (double) num / den : 0.0;
    }

    /**
     * Adds another real number.
     */
    public RealNumber add(RealNumber other) {
        RationalNumber sum = this.approximation.add(other.getApproximation());
        return new RealNumber(sum, Math.min(this.precisionBits, other.precisionBits));
    }

    /**
     * Subtracts another real number.
     */
    public RealNumber subtract(RealNumber other) {
        RationalNumber diff = this.approximation.subtract(other.getApproximation());
        return new RealNumber(diff, Math.min(this.precisionBits, other.precisionBits));
    }

    /**
     * Multiplies by a real number.
     */
    public RealNumber multiply(RealNumber other) {
        RationalNumber product = this.approximation.multiply(other.getApproximation());
        return new RealNumber(product, Math.min(this.precisionBits, other.precisionBits));
    }

    /**
     * Divides by a real number.
     */
    public RealNumber divide(RealNumber other) {
        if (other.approximation.getNumerator().value == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        RationalNumber quotient = this.approximation.divide(other.getApproximation());
        return new RealNumber(quotient, Math.min(this.precisionBits, other.precisionBits));
    }

    /**
     * Computes absolute value.
     */
    public RealNumber abs() {
        if (approximation.getNumerator().value < 0) {
            RationalNumber neg = new RationalNumber(-approximation.getNumerator().value, 
                                                     approximation.getDenominator().value);
            return new RealNumber(neg, precisionBits);
        }
        return this;
    }

    @Override
    public String toString() {
        if (isWholeNumber()) {
            return Integer.toString(intValue());
        }
        return Double.toString(toDouble());
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof RealNumber)) {
            return false;
        }
        RealNumber other = (RealNumber) obj;
        return this.approximation.equals(other.getApproximation());
    }

    @Override
    public int hashCode() {
        return approximation.hashCode();
    }

    @Override
    public int compareTo(RealNumber other) {
        return this.approximation.compareTo(other.getApproximation());
    }
}
