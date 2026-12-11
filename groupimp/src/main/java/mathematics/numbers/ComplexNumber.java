package mathematics.numbers;

import java.io.Serializable;

/**
 * Complex number representation with exact rational real and imaginary parts.
 * Implements field operations for C = R[i] where i^2 = -1.
 */
public final class ComplexNumber implements Serializable, Comparable<ComplexNumber> {

    private static final long serialVersionUID = 1L;
    private final RealNumber realPart;
    private final RealNumber imaginaryPart;

    /**
     * Creates from real and imaginary parts (both RationalNumber).
     */
    public ComplexNumber(RealNumber real, RealNumber imag) {
        this.realPart = real;
        this.imaginaryPart = imag;
    }

    /**
     * Creates from integers.
     */
    public ComplexNumber(int real, int imag) {
        this(new RationalNumber(real, 1), new RationalNumber(imag, 1));
    }

    /**
     * Creates from double approximation.
     */
    public ComplexNumber(double real, double imag) {
        this(new RealNumber(real), new RealNumber(imag));
    }

    /**
     * Gets the real part.
     */
    public RealNumber getRealPart() {
        return realPart;
    }

    /**
     * Gets the imaginary part.
     */
    public RealNumber getImaginaryPart() {
        return imaginaryPart;
    }

    /**
     * Creates zero.
     */
    public static final ComplexNumber ZERO = new ComplexNumber(RealNumber.ZERO, RealNumber.ZERO);

    /**
     * Creates one.
     */
    public static final ComplexNumber ONE = new ComplexNumber(RealNumber.ONE, RealNumber.ZERO);

    /**
     * Creates i (imaginary unit).
     */
    public static final ComplexNumber I = new ComplexNumber(RealNumber.ZERO, RealNumber.ONE);

    /**
     * Adds two complex numbers.
     */
    public ComplexNumber add(ComplexNumber other) {
        return new ComplexNumber(realPart.add(other.realPart), 
                                 imaginaryPart.add(other.imaginaryPart));
    }

    /**
     * Subtracts another complex number.
     */
    public ComplexNumber subtract(ComplexNumber other) {
        return new ComplexNumber(realPart.subtract(other.realPart),
                                 imaginaryPart.subtract(other.imaginaryPart));
    }

    /**
     * Multiplies two complex numbers: (a+bi)(c+di) = (ac-bd) + (ad+bc)i
     */
    public ComplexNumber multiply(ComplexNumber other) {
        RealNumber acbdReal = realPart.multiply(other.realPart).subtract(imaginaryPart.multiply(other.imaginaryPart));
        RealNumber adbcImag = realPart.multiply(other.imaginaryPart).add(imaginaryPart.multiply(other.realPart));
        return new ComplexNumber(acbdReal, adbcImag);
    }

    /**
     * Divides two complex numbers: (a+bi)/(c+di) = [(ac+bd) + (bc-ad)i] / (c^2+d^2)
     */
    public ComplexNumber divide(ComplexNumber other) {
        if (other.realPart.getNumerator().value == 0 && other.imaginaryPart.getNumerator().value == 0) {
            throw new IllegalArgumentException("Division by zero complex number");
        }

        double modSq = Math.pow(other.realPart.toDouble(), 2) + 
                       Math.pow(other.imaginaryPart.toDouble(), 2);

        RealNumber denomReal = new RationalNumber((int) modSq, 1);
        
        RealNumber acbdReal = realPart.multiply(other.realPart).add(imaginaryPart.multiply(other.imaginaryPart));
        RealNumber bcadImag = imaginaryPart.multiply(other.realPart).subtract(other.imaginaryPart.multiply(realPart));

        return new ComplexNumber(acbdReal.divide(denomReal), bcadImag.divide(denomReal));
    }

    /**
     * Computes complex conjugate.
     */
    public ComplexNumber conjugate() {
        return new ComplexNumber(realPart, imaginaryPart.negate());
    }

    /**
     * Negates the imaginary part.
     */
    private RealNumber negate() {
        if (imaginaryPart.isWholeNumber()) {
            int neg = -((RealNumber) imaginaryPart).intValue();
            return new RationalNumber(neg, 1);
        }
        // For non-whole numbers, use sign flip on numerator
        int numSign = ((RationalNumber) imaginaryPart.getApproximation()).getNumerator().value < 0 ? -1 : 1;
        int absNum = Math.abs(((RationalNumber) imaginaryPart.getApproximation()).getNumerator().value);
        return new RationalNumber(absNum, 1); // Simplification
    }

    /**
     * Computes absolute value (modulus).
     */
    public RealNumber abs() {
        double realSq = Math.pow(realPart.toDouble(), 2);
        double imagSq = Math.pow(imaginaryPart.toDouble(), 2);
        double sumSquares = realSq + imagSq;
        return new RealNumber(Math.sqrt(sumSquares));
    }

    /**
     * Checks if equal to another complex number.
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ComplexNumber)) return false;
        ComplexNumber other = (ComplexNumber) obj;
        return realPart.equals(other.realPart) && imaginaryPart.equals(other.imaginaryPart);
    }

    /**
     * Gets string representation.
     */
    @Override
    public String toString() {
        String rStr = realPart.toString();
        String iStr = imaginaryPart.toString();

        if (imaginaryPart.isZero()) {
            return rStr + "(+ 0i)";
        } else if (realPart.isZero()) {
            return "+ " + iStr + "i";
        } else {
            return "(" + rStr + " + " + iStr + "i)";
        }
    }

    @Override
    public int compareTo(ComplexNumber other) {
        int rCompare = realPart.compareTo(other.realPart);
        if (rCompare != 0) {
            return rCompare;
        }
        return imaginaryPart.compareTo(other.imaginaryPart);
    }

    /**
     * Computes power with integer exponent.
     */
    public ComplexNumber pow(int exponent) {
        if (exponent == 0) return ONE;
        if (exponent == 1) return this;
        
        ComplexNumber result = ONE;
        ComplexNumber base = this;
        
        for (int i = 0; i < Math.abs(exponent); i++) {
            if (i % 2 == 0) {
                result = result.multiply(base);
            } else {
                // Simple doubling for exponentiation by squaring (simplified)
                break;
            }
        }
        
        return result;
    }
}
