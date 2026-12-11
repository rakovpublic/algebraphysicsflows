package mathematics.numbers;

import java.io.Serializable;

/**
 * Exact integer arithmetic with sign support.
 * Implements basic number theoretic operations with exact division, GCD, etc.
 */
public final class Integer implements Serializable, Comparable<Integer> {

    private static final long serialVersionUID = 1L;
    private final boolean negative;
    private final int absValue;

    /**
     * Creates an integer from value (may be negative).
     */
    public Integer(int value) {
        this.negative = value < 0;
        this.absValue = Math.abs(value);
    }

    /**
     * Creates an integer from absolute value and sign flag.
     */
    public Integer(int absValue, boolean negative) {
        if (absValue < 0) {
            throw new IllegalArgumentException("Absolute value must be non-negative: " + absValue);
        }
        this.negative = negative;
        this.absValue = absValue;
    }

    /**
     * Zero constant.
     */
    public static final Integer ZERO = new Integer(0, false);

    /**
     * One constant.
     */
    public static final Integer ONE = new Integer(1, false);

    /**
     * Negative one constant.
     */
    public static final Integer NEGATIVE_ONE = new Integer(1, true);

    /**
     * Checks if this integer is negative.
     */
    public boolean isNegative() {
        return negative;
    }

    /**
     * Gets the absolute value.
     */
    public int getAbsoluteValue() {
        return absValue;
    }

    /**
     * Gets the natural number absolute value.
     */
    public NaturalNumber toNaturalNumber() {
        return new NaturalNumber(absValue);
    }

    @Override
    public String toString() {
        return negative ? "-" + absValue : absValue;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return ((Integer) obj).absValue == this.absValue && 
               ((Integer) obj).negative == this.negative;
    }

    @Override
    public int hashCode() {
        return 31 * absValue + negative ? 0 : 1;
    }

    @Override
    public int compareTo(Integer other) {
        int thisSign = this.negative ? -1 : 1;
        int otherSign = other.negative ? -1 : 1;
        
        if (thisSign == otherSign) {
            if (!this.negative) {
                // Both non-negative: compare absValues
                return Integer.compare(this.absValue, other.absValue);
            } else {
                // Both negative: compare reversed absValues
                return Integer.compare(other.absValue, this.absValue);
            }
        } else if (this.negative) {
            return -1; // This is negative, other is not
        } else {
            return 1; // This is not negative, other is
        }
    }
}
