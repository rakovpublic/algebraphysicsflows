package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The quotient of a finite-dimensional rational algebra by the two-sided ideal generated
 * by all associators {@code (ab)c - a(bc)}.
 *
 * <p>This is the precise sense in which the associator obstruction can be removed: the
 * quotient is associative by construction, but the map to it is not injective unless the
 * original algebra was already associative. The construction is intended as a concrete
 * alternative to the perpetually {@code FALSIFIED} full embedding of a nonassociative
 * Tier 1 into an associative Tier 2.</p>
 *
 * <p>Everything is exact: the ideal is closed under left and right multiplication by the
 * algebra basis, the quotient basis is an explicit complement, and the quotient
 * structure constants are obtained by solving one rational linear system. No numerical
 * tolerance enters.</p>
 */
public final class AssociativeQuotient implements Serializable {
    private static final long serialVersionUID = 1L;

    private final FiniteDimensionalAlgebra original;
    private final FiniteDimensionalAlgebra quotient;
    private final List<Rational[]> idealBasis;
    private final List<Rational[]> complementBasis;
    private final RationalMatrix coordinates;
    private final int idealDimension;

    private AssociativeQuotient(FiniteDimensionalAlgebra original, FiniteDimensionalAlgebra quotient,
            List<Rational[]> idealBasis, List<Rational[]> complementBasis,
            RationalMatrix coordinates, int idealDimension) {
        this.original = original;
        this.quotient = quotient;
        this.idealBasis = Collections.unmodifiableList(idealBasis);
        this.complementBasis = Collections.unmodifiableList(complementBasis);
        this.coordinates = coordinates;
        this.idealDimension = idealDimension;
    }

    public static AssociativeQuotient byAssociatorIdeal(FiniteDimensionalAlgebra algebra) {
        List<Rational[]> ideal = closeUnderTwoSidedMultiplication(algebra, algebra.allAssociators());
        List<Rational[]> complement = complementOf(algebra.dimension(), ideal);
        int quotientDimension = complement.size();

        FiniteDimensionalAlgebra quotient;
        RationalMatrix changeOfBasis = null;
        if (quotientDimension == 0) {
            quotient = FiniteDimensionalAlgebra.zero(0);
        } else {
            List<Rational[]> full = new ArrayList<Rational[]>(ideal);
            full.addAll(complement);
            changeOfBasis = matrix(full).transpose().inverse();
            Rational[][][] constants = FiniteDimensionalAlgebra.cube(quotientDimension);
            for (int p = 0; p < quotientDimension; p++) {
                for (int q = 0; q < quotientDimension; q++) {
                    Rational[] product = algebra.multiply(complement.get(p), complement.get(q));
                    RationalVector coefficients = changeOfBasis.multiply(new RationalVector(product));
                    for (int r = 0; r < quotientDimension; r++) {
                        constants[p][q][r] = coefficients.get(ideal.size() + r);
                    }
                }
            }
            quotient = new FiniteDimensionalAlgebra(constants);
        }
        return new AssociativeQuotient(algebra, quotient, ideal, complement, changeOfBasis, ideal.size());
    }

    public FiniteDimensionalAlgebra original() { return original; }
    public FiniteDimensionalAlgebra quotient() { return quotient; }
    public List<Rational[]> idealBasis() { return idealBasis; }
    public List<Rational[]> complementBasis() { return complementBasis; }
    public int idealDimension() { return idealDimension; }
    public int quotientDimension() { return quotient.dimension(); }
    public boolean associatorIdealIsWholeAlgebra() { return idealDimension == original.dimension(); }
    public boolean quotientIsAssociative() { return quotient.isAssociative(); }

    /**
     * Projects a vector to the quotient coordinates in the chosen complement basis.
     * Returns an empty vector when the quotient is zero-dimensional.
     */
    public Rational[] project(Rational[] vector) {
        if (vector.length != original.dimension()) {
            throw new IllegalArgumentException("vector dimension mismatch");
        }
        int size = quotientDimension();
        Rational[] result = new Rational[size];
        if (size == 0 || coordinates == null) return result;
        RationalVector coefficients = coordinates.multiply(new RationalVector(vector));
        for (int i = 0; i < size; i++) result[i] = coefficients.get(idealDimension + i);
        return result;
    }

    // ------------------------------------------------------------------ exact linear algebra

    private static List<Rational[]> closeUnderTwoSidedMultiplication(FiniteDimensionalAlgebra algebra,
            List<Rational[]> generators) {
        List<Rational[]> basis = spanBasis(algebra.dimension(), generators);
        while (true) {
            List<Rational[]> candidates = new ArrayList<Rational[]>(basis);
            for (Rational[] generator : basis) {
                for (int i = 0; i < algebra.dimension(); i++) {
                    Rational[] unit = algebra.basisVector(i);
                    candidates.add(algebra.multiply(unit, generator));
                    candidates.add(algebra.multiply(generator, unit));
                }
            }
            List<Rational[]> enlarged = spanBasis(algebra.dimension(), candidates);
            if (enlarged.size() == basis.size()) return basis;
            basis = enlarged;
        }
    }

    /** A canonical row-echelon basis of the span of the given vectors. */
    static List<Rational[]> spanBasis(int dimension, List<Rational[]> vectors) {
        List<Rational[]> nonzero = new ArrayList<Rational[]>();
        for (Rational[] vector : vectors) {
            boolean zero = true;
            for (Rational value : vector) if (value.signum() != 0) zero = false;
            if (!zero) nonzero.add(vector);
        }
        if (nonzero.isEmpty()) return nonzero;
        RationalMatrix reduced = matrix(nonzero).rref();
        List<Rational[]> basis = new ArrayList<Rational[]>();
        for (int r = 0; r < reduced.rows(); r++) {
            Rational[] row = new Rational[dimension];
            boolean zero = true;
            for (int c = 0; c < dimension; c++) {
                row[c] = reduced.get(r, c);
                if (row[c].signum() != 0) zero = false;
            }
            if (!zero) basis.add(row);
        }
        return basis;
    }

    /** Standard basis vectors that extend the ideal basis to a basis of the whole space. */
    static List<Rational[]> complementOf(int dimension, List<Rational[]> subspaceBasis) {
        List<Rational[]> complement = new ArrayList<Rational[]>();
        List<Rational[]> current = new ArrayList<Rational[]>(subspaceBasis);
        int rank = current.size();
        for (int i = 0; i < dimension; i++) {
            Rational[] unit = new Rational[dimension];
            for (int j = 0; j < dimension; j++) unit[j] = i == j ? Rational.ONE : Rational.ZERO;
            List<Rational[]> test = new ArrayList<Rational[]>(current);
            test.add(unit);
            List<Rational[]> basis = spanBasis(dimension, test);
            if (basis.size() > rank) {
                complement.add(unit);
                current.add(unit);
                rank = basis.size();
            }
        }
        return complement;
    }

    private static RationalMatrix matrix(List<Rational[]> rows) {
        Rational[][] entries = new Rational[rows.size()][];
        for (int i = 0; i < rows.size(); i++) entries[i] = rows.get(i);
        return new RationalMatrix(entries);
    }
}
