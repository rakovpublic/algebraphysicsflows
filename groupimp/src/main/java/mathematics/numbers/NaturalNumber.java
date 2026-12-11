package mathematics.numbers;

import java.io.Serializable;

/**
 * Natural numbers (N = {0, 1, 2, ...}) with exact arithmetic.
 * Implements Peano axioms and basic number theoretic operations.
 */
public final class NaturalNumber implements Serializable, Comparable<NaturalNumber> {

    private static final long serialVersionUID = 1L;
    private final int value;

    /**
     * Creates a natural number from integer value.
     * @throws IllegalArgumentException if value < 0
     */
    public NaturalNumber(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Natural numbers must be non-negative: " + value);
        }
        this.value = value;
    }

    /**
     * Creates zero.
     */
    public static final NaturalNumber ZERO = new NaturalNumber(0);

    /**
     * Creates one.
     */
    public static final NaturalNumber ONE = new NaturalNumber(1);

    /**
     * Creates two.
     */
    public static final NaturalNumber TWO = new NaturalNumber(2);

    /**
     * Gets zero.
     */
    public static NaturalNumber zero() {
        return ZERO;
    }

    /**
     * Gets one.
     */
    public static NaturalNumber one() {
        return ONE;
    }

    /**
     * Gets two.
     */
    public static NaturalNumber two() {
        return TWO;
    }

    /**
     * Gets the successor of this natural number (n + 1).
     */
    public NaturalNumber successor() {
        return new NaturalNumber(value + 1);
    }

    /**
     * Checks if this is zero.
     */
    public boolean isZero() {
        return value == 0;
    }

    /**
     * Checks if this is one.
     */
    public boolean isOne() {
        return value == 1;
    }

    /**
     * Adds another natural number (exact arithmetic).
     */
    public NaturalNumber add(NaturalNumber other) {
        return new NaturalNumber(value + other.value);
    }

    /**
     * Static addition.
     */
    public static NaturalNumber add(int a, int b) {
        return new NaturalNumber(a + b);
    }

    /**
     * Adds and returns this with other added.
     */
    public NaturalNumber add(int other) {
        return new NaturalNumber(value + other);
    }

    /**
     * Subtracts another natural number (exact, may produce zero for n - m where n < m).
     */
    public NaturalNumber subtract(NaturalNumber other) {
        int result = value - other.value;
        return result < 0 ? ZERO : new NaturalNumber(result);
    }

    /**
     * Checks if a divides b (exact divisibility).
     */
    public boolean divides(NaturalNumber other) {
        return other.value % value == 0 && value != 0;
    }

    /**
     * Computes greatest common divisor using Euclidean algorithm.
     */
    public NaturalNumber gcd(NaturalNumber other) {
        int a = this.value;
        int b = other.value;
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return new NaturalNumber(a);
    }

    /**
     * Computes least common multiple.
     */
    public NaturalNumber lcm(NaturalNumber other) {
        if (other.value == 0 || this.value == 0) {
            return ZERO;
        }
        return (this.value / gcd(other).value) * other.value;
    }

    /**
     * Multiplies two natural numbers (exact arithmetic).
     */
    public NaturalNumber multiply(NaturalNumber other) {
        return new NaturalNumber(value * other.value);
    }

    /**
     * Static multiplication.
     */
    public static NaturalNumber multiply(int a, int b) {
        return new NaturalNumber(a * b);
    }

    /**
     * Multiplies and returns this with other multiplied.
     */
    public NaturalNumber multiply(int other) {
        return new NaturalNumber(value * other);
    }

    /**
     * Computes power (exact, no overflow for reasonable exponents).
     */
    public NaturalNumber power(int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Non-negative exponent required: " + exponent);
        }
        return new NaturalNumber((int) Math.pow(value, exponent));
    }

    /**
     * Checks if this is less than or equal to another.
     */
    public boolean lessOrEqual(NaturalNumber other) {
        return value <= other.value;
    }

    /**
     * Computes factorial (exact for n < 13 due to int range).
     */
    public NaturalNumber factorial() {
        if (value > 12) {
            throw new IllegalArgumentException("Factorial exceeds Integer range for n > 12");
        }
        int result = 1;
        for (int i = 2; i <= value; i++) {
            result *= i;
        }
        return new NaturalNumber(result);
    }

    /**
     * Gets string representation.
     */
    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof NaturalNumber)) {
            return false;
        }
        return value == ((NaturalNumber) obj).value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }

    @Override
    public int compareTo(NaturalNumber other) {
        return Integer.compare(value, other.value);
    }
}
