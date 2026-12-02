package mathematics.numbers;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A finite-dimensional, not necessarily associative, algebra over the rationals.
 *
 * <p>The algebra is specified by structure constants
 * {@code e_i e_j = sum_k c[i][j][k] e_k}. This is the minimal exact carrier needed to
 * state and test the two-tier alternatives that do not presuppose associativity. It
 * makes no claim about division, composition, or normed structure.</p>
 */
public final class FiniteDimensionalAlgebra implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int dimension;
    private final Rational[][][] product;

    public FiniteDimensionalAlgebra(Rational[][][] product) {
        if (product == null) throw new IllegalArgumentException("structure constants are required");
        int n = product.length;
        for (int i = 0; i < n; i++) {
            if (product[i] == null || product[i].length != n) {
                throw new IllegalArgumentException("structure constants must be an n x n x n cube");
            }
            for (int j = 0; j < n; j++) {
                if (product[i][j] == null || product[i][j].length != n) {
                    throw new IllegalArgumentException("structure constants must be an n x n x n cube");
                }
                for (int k = 0; k < n; k++) {
                    if (product[i][j][k] == null) {
                        throw new IllegalArgumentException("structure constants must be defined");
                    }
                }
            }
        }
        this.dimension = n;
        this.product = product;
    }

    /** The algebra with zero multiplication. */
    public static FiniteDimensionalAlgebra zero(int dimension) {
        Rational[][][] constants = cube(dimension);
        return new FiniteDimensionalAlgebra(constants);
    }

    public static Rational[][][] cube(int dimension) {
        Rational[][][] constants = new Rational[dimension][dimension][dimension];
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                for (int k = 0; k < dimension; k++) constants[i][j][k] = Rational.ZERO;
            }
        }
        return constants;
    }

    public int dimension() { return dimension; }

    public Rational coefficient(int i, int j, int k) {
        if (i < 0 || i >= dimension || j < 0 || j >= dimension || k < 0 || k >= dimension) {
            throw new IllegalArgumentException("basis index out of range");
        }
        return product[i][j][k];
    }

    public Rational[] basisVector(int index) {
        Rational[] vector = new Rational[dimension];
        for (int i = 0; i < dimension; i++) vector[i] = i == index ? Rational.ONE : Rational.ZERO;
        return vector;
    }

    public Rational[] multiply(Rational[] left, Rational[] right) {
        if (left.length != dimension || right.length != dimension) {
            throw new IllegalArgumentException("vector dimension mismatch");
        }
        Rational[] result = new Rational[dimension];
        for (int k = 0; k < dimension; k++) result[k] = Rational.ZERO;
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                if (left[i].signum() == 0 || right[j].signum() == 0) continue;
                Rational scale = left[i].multiply(right[j]);
                for (int k = 0; k < dimension; k++) {
                    result[k] = result[k].add(scale.multiply(product[i][j][k]));
                }
            }
        }
        return result;
    }

    public Rational[] add(Rational[] left, Rational[] right) {
        Rational[] result = new Rational[dimension];
        for (int i = 0; i < dimension; i++) result[i] = left[i].add(right[i]);
        return result;
    }

    public Rational[] subtract(Rational[] left, Rational[] right) {
        Rational[] result = new Rational[dimension];
        for (int i = 0; i < dimension; i++) result[i] = left[i].subtract(right[i]);
        return result;
    }

    public Rational[] scale(Rational[] vector, Rational factor) {
        Rational[] result = new Rational[dimension];
        for (int i = 0; i < dimension; i++) result[i] = vector[i].multiply(factor);
        return result;
    }

    public boolean isZero(Rational[] vector) {
        for (Rational value : vector) if (value.signum() != 0) return false;
        return true;
    }

    /** The associator {@code (e_i e_j) e_k - e_i (e_j e_k)}. */
    public Rational[] associator(int i, int j, int k) {
        Rational[] left = multiply(multiply(basisVector(i), basisVector(j)), basisVector(k));
        Rational[] right = multiply(basisVector(i), multiply(basisVector(j), basisVector(k)));
        return subtract(left, right);
    }

    /** Associativity is checked on the basis, which is equivalent to checking every triple. */
    public boolean isAssociative() {
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                for (int k = 0; k < dimension; k++) {
                    if (!isZero(associator(i, j, k))) return false;
                }
            }
        }
        return true;
    }

    /** All associators, in lexicographic basis order. */
    public List<Rational[]> allAssociators() {
        List<Rational[]> result = new ArrayList<Rational[]>();
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                for (int k = 0; k < dimension; k++) result.add(associator(i, j, k));
            }
        }
        return Collections.unmodifiableList(result);
    }

    /** True when {@code e_0} is a two-sided identity. */
    public boolean hasIdentity() {
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                Rational expected = i == j ? Rational.ONE : Rational.ZERO;
                if (!product[0][i][j].equals(expected) || !product[i][0][j].equals(expected)) {
                    return false;
                }
            }
        }
        return true;
    }
}
