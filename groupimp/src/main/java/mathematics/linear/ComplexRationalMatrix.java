package mathematics.linear;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.io.Serializable;
import java.util.Arrays;

/**
 * Exact matrices over the Gaussian rationals Q(i), stored as a real and an imaginary
 * part over {@link Rational}. This is the minimal primitive needed to write gauge
 * generators (Gell-Mann and Pauli matrices) without floating point.
 *
 * <p>All operations are exact; no numerical tolerance is used anywhere.</p>
 */
public final class ComplexRationalMatrix implements Serializable {
    private static final long serialVersionUID = 1L;
    private final RationalMatrix real;
    private final RationalMatrix imaginary;

    public ComplexRationalMatrix(RationalMatrix real, RationalMatrix imaginary) {
        if (real.rows() != imaginary.rows() || real.columns() != imaginary.columns()) {
            throw new IllegalArgumentException("real and imaginary parts must have the same shape");
        }
        this.real = real;
        this.imaginary = imaginary;
    }

    public static ComplexRationalMatrix real(RationalMatrix matrix) {
        return new ComplexRationalMatrix(matrix, zeroLike(matrix));
    }

    public static ComplexRationalMatrix zero(int rows, int columns) {
        return new ComplexRationalMatrix(zeroLike(rows, columns), zeroLike(rows, columns));
    }

    public static ComplexRationalMatrix identity(int size) {
        return real(RationalMatrix.identity(size));
    }

    public int rows() { return real.rows(); }
    public int columns() { return real.columns(); }
    public RationalMatrix realPart() { return real; }
    public RationalMatrix imaginaryPart() { return imaginary; }
    public RationalComplex get(int row, int column) {
        return new RationalComplex(real.get(row, column), imaginary.get(row, column));
    }

    public ComplexRationalMatrix add(ComplexRationalMatrix b) {
        shape(b);
        return new ComplexRationalMatrix(real.add(b.real), imaginary.add(b.imaginary));
    }

    public ComplexRationalMatrix subtract(ComplexRationalMatrix b) {
        shape(b);
        return new ComplexRationalMatrix(real.add(b.real.scale(Rational.of(-1))),
                imaginary.add(b.imaginary.scale(Rational.of(-1))));
    }

    public ComplexRationalMatrix scale(Rational factor) {
        return new ComplexRationalMatrix(real.scale(factor), imaginary.scale(factor));
    }

    public ComplexRationalMatrix scale(RationalComplex factor) {
        // (a+bi)(R+iI) = (aR - bI) + i(aI + bR)
        RationalMatrix newReal = real.scale(factor.real).add(imaginary.scale(factor.imaginary.negate()));
        RationalMatrix newImaginary = real.scale(factor.imaginary).add(imaginary.scale(factor.real));
        return new ComplexRationalMatrix(newReal, newImaginary);
    }

    public ComplexRationalMatrix multiply(ComplexRationalMatrix b) {
        if (columns() != b.rows()) throw new IllegalArgumentException("shape mismatch in product");
        RationalMatrix newReal = real.multiply(b.real).add(imaginary.multiply(b.imaginary).scale(Rational.of(-1)));
        RationalMatrix newImaginary = real.multiply(b.imaginary).add(imaginary.multiply(b.real));
        return new ComplexRationalMatrix(newReal, newImaginary);
    }

    public ComplexRationalMatrix conjugateTranspose() {
        return new ComplexRationalMatrix(real.transpose(),
                imaginary.transpose().scale(Rational.of(-1)));
    }

    /** Trace in the complex sense, i.e. sum of the diagonal Gaussian rationals. */
    public RationalComplex trace() {
        return new RationalComplex(real.trace(), imaginary.trace());
    }

    public boolean isHermitian() {
        return equals(conjugateTranspose());
    }

    public boolean isZero() {
        return equals(zero(rows(), columns()));
    }

    private void shape(ComplexRationalMatrix b) {
        if (rows() != b.rows() || columns() != b.columns()) {
            throw new IllegalArgumentException("shape mismatch");
        }
    }

    private static RationalMatrix zeroLike(RationalMatrix template) {
        return zeroLike(template.rows(), template.columns());
    }

    private static RationalMatrix zeroLike(int rows, int columns) {
        Rational[][] entries = new Rational[rows][columns];
        for (int r = 0; r < rows; r++) Arrays.fill(entries[r], Rational.ZERO);
        return new RationalMatrix(entries);
    }

    @Override public boolean equals(Object other) {
        return other instanceof ComplexRationalMatrix
                && real.equals(((ComplexRationalMatrix) other).real)
                && imaginary.equals(((ComplexRationalMatrix) other).imaginary);
    }

    @Override public int hashCode() {
        return 31 * real.hashCode() + imaginary.hashCode();
    }

    @Override public String toString() {
        return "(" + real + ") + i(" + imaginary + ")";
    }
}
