package mathematics.numbers;

import java.io.Serializable;

/**
 * Exact rational number representation using Integer numerator and denominator.
 * Provides exact arithmetic without floating-point approximations.
 */
public final class RationalNumber implements Serializable, Comparable<RationalNumber> {

    private static final long serialVersionUID = 1L;
    private final Integer numerator;
    private final Integer denominator;

    /**
     * Creates a rational number from integer values.
     * @throws IllegalArgumentException if denominator is zero
     */
    public RationalNumber(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        // Simplify by GCD
        int num = numerator;
        int den = Math.abs(denominator);
        int g = gcd(num, den);
        this.numerator = new Integer(num / g);
        this.denominator = new Integer(Math.signum(den) * Math.abs(den) / g); // Preserve sign in denominator
    }

    /**
     * Gets the numerator.
     */
    public NaturalNumber getNumerator() {
        return numerator;
    }

    /**
     * Gets the denominator (always positive).
     */
    public NaturalNumber getDenominator() {
        return new Integer(Math.abs(denominator.value)); // Use Integer helper
    }

    /**
     * Computes GCD of absolute values.
     */
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Checks if this is zero.
     */
    public boolean isZero() {
        return numerator.value == 0;
    }

    /**
     * Adds another rational number (exact arithmetic).
     */
    public RationalNumber add(RationalNumber other) {
        int newNum = this.numerator.value * other.denominator.value + 
                     other.numerator.value * this.denominator.value;
        int newDen = this.denominator.value * other.denominator.value;
        return new RationalNumber(newNum, newDen);
    }

    /**
     * Subtracts another rational number.
     */
    public RationalNumber subtract(RationalNumber other) {
        int newNum = this.numerator.value * other.denominator.value - 
                     other.numerator.value * this.denominator.value;
        int newDen = this.denominator.value * other.denominator.value;
        return new RationalNumber(newNum, newDen);
    }

    /**
     * Multiplies another rational number (exact arithmetic).
     */
    public RationalNumber multiply(RationalNumber other) {
        int newNum = this.numerator.value * other.numerator.value;
        int newDen = this.denominator.value * other.denominator.value;
        return new RationalNumber(newNum, newDen);
    }

    /**
     * Divides by another rational number.
     */
    public RationalNumber divide(RationalNumber other) {
        if (other.isZero()) {
            throw new IllegalArgumentException("Division by zero");
        }
        int newNum = this.numerator.value * other.denominator.value;
        int newDen = this.denominator.value * other.numerator.value;
        return new RationalNumber(newNum, newDen);
    }

    /**
     * Converts to integer if whole number.
     */
    public NaturalNumber intValue() {
        if (denominator.value == 1) {
            return numerator;
        }
        throw new IllegalArgumentException("Not a whole number");
    }

    @Override
    public String toString() {
        if (numerator.value == 0) {
            return "0";
        }
        if (denominator.value == 1) {
            return numerator.value + "";
        }
        return numerator.value + "/" + denominator.value;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof RationalNumber)) {
            return false;
        }
        RationalNumber other = (RationalNumber) obj;
        // Cross-multiply to avoid floating point
        return this.numerator.value * other.denominator.value == 
               other.numerator.value * this.denominator.value;
    }

    @Override
    public int hashCode() {
        return 31 * numerator.value + denominator.value;
    }

    @Override
    public int compareTo(RationalNumber other) {
        // Cross-multiply for comparison
        long lhs = (long) this.numerator.value * other.denominator.value;
        long rhs = (long) other.numerator.value * this.denominator.value;
        return Long.compare(lhs, rhs);
    }
}
