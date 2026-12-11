package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact derivation-algebra dimensions for the factors of the Two-Tier Hybrid
 * Algebra.
 *
 * <p>The derivation algebra {@code Der(A)} of a finite-dimensional algebra over
 * Q is the solution space of the linear Leibniz equations.  This class solves
 * those equations exactly for the octonion factor {@code O} (dimension 8), the
 * quaternion factor {@code H} (dimension 4) and the crossed product
 * {@code D = O semidirect C2} (dimension 16).  It does not claim a derivation of
 * the Standard Model gauge algebra.</p>
 */
public final class TwoTierDerivationAlgebra {

    private static final int[] OCTONION_INDICES = {0, 2, 4, 6, 8, 10, 12, 14};
    private static final int[] QUATERNION_INDICES = {0, 16, 32, 48};
    private static final int[] CROSSED_PRODUCT_INDICES =
            {0, 2, 4, 6, 8, 10, 12, 14, 64, 66, 68, 70, 72, 74, 76, 78};

    private static final FiniteDimensionalAlgebra OCTONIONS = buildAlgebra(OCTONION_INDICES);
    private static final FiniteDimensionalAlgebra QUATERNIONS = buildAlgebra(QUATERNION_INDICES);
    private static final FiniteDimensionalAlgebra CROSSED_PRODUCT = buildAlgebra(CROSSED_PRODUCT_INDICES);

    private static final int OCTONION_DERIVATION_DIMENSION = derivationDimension(OCTONIONS);
    private static final int QUATERNION_DERIVATION_DIMENSION = derivationDimension(QUATERNIONS);
    private static final int CROSSED_PRODUCT_DERIVATION_DIMENSION = derivationDimension(CROSSED_PRODUCT);
    private static final int CROSSED_PRODUCT_ANNIHILATING_U_DIMENSION =
            derivationDimension(CROSSED_PRODUCT, annihilateColumn(CROSSED_PRODUCT.dimension(), 8));
    private static final int CROSSED_PRODUCT_GRADING_PRESERVING_DIMENSION =
            derivationDimension(CROSSED_PRODUCT, gradingPreserving(CROSSED_PRODUCT.dimension(), 8));

    /** Dimension of {@code Der(O)}; expected 14 (the compact Lie algebra g2). */
    public int getOctonionDerivationDimension() {
        return OCTONION_DERIVATION_DIMENSION;
    }

    /** Dimension of {@code Der(H)}; expected 3 (su(2)). */
    public int getQuaternionDerivationDimension() {
        return QUATERNION_DERIVATION_DIMENSION;
    }

    /** Dimension of {@code Der(O semidirect C2)}, computed exactly. */
    public int getCrossedProductDerivationDimension() {
        return CROSSED_PRODUCT_DERIVATION_DIMENSION;
    }

    /**
     * Derivations of the crossed product that annihilate the C2 generator
     * {@code u}.  The exact computation shows that every derivation of
     * {@code O semidirect C2} annihilates {@code u}, so this dimension equals
     * the full crossed-product derivation dimension 7.
     */
    public int getCrossedProductDerivationsAnnihilatingUDimension() {
        return CROSSED_PRODUCT_ANNIHILATING_U_DIMENSION;
    }

    /**
     * Derivations of the crossed product that preserve the even/odd block
     * decomposition.  The exact computation gives 6; the remaining one
     * reverses the grading, so the split is {@code 6 + 1 = 7}.
     */
    public int getCrossedProductGradingPreservingDerivationDimension() {
        return CROSSED_PRODUCT_GRADING_PRESERVING_DIMENSION;
    }

    /** Derivations that reverse the grading. */
    public int getCrossedProductGradingReversingDerivationDimension() {
        return CROSSED_PRODUCT_DERIVATION_DIMENSION - CROSSED_PRODUCT_GRADING_PRESERVING_DIMENSION;
    }

    /**
     * Dimension of the factor-wise derivations of the full algebra
     * {@code A = C tensor H tensor D} that act on the quaternion factor or on
     * the crossed product and annihilate the complex scalar factor.  They
     * satisfy the Leibniz rule by the tensor-product construction, and their
     * intersection is zero, so the sum has dimension {@code 3 + 7 = 10}.
     * The class does not assert that they exhaust {@code Der(A)}; mixed
     * derivations are not excluded.
     */
    public int getFactorWiseDerivationDimension() {
        return QUATERNION_DERIVATION_DIMENSION + CROSSED_PRODUCT_DERIVATION_DIMENSION;
    }

    /** The historical entry point retained for compatibility. */
    public int getDerivationAlgebraDimension() {
        return getFactorWiseDerivationDimension();
    }

    // ------------------------------------------------------------------

    private static FiniteDimensionalAlgebra buildAlgebra(int[] indices) {
        int dimension = indices.length;
        Rational[][][] constants = FiniteDimensionalAlgebra.cube(dimension);
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                int productIndex = TwoTierAlgebra.productBasisIndex(indices[i], indices[j]);
                int productSign = TwoTierAlgebra.productBasisSign(indices[i], indices[j]);
                int position = positionOf(indices, productIndex);
                if (position < 0) {
                    throw new IllegalStateException("The declared factor is not closed under multiplication");
                }
                constants[i][j][position] = productSign > 0 ? Rational.ONE : Rational.ONE.negate();
            }
        }
        return new FiniteDimensionalAlgebra(constants);
    }

    private static int positionOf(int[] values, int target) {
        for (int i = 0; i < values.length; i++) if (values[i] == target) return i;
        return -1;
    }

    /**
     * Solves the Leibniz equations for a finite-dimensional rational algebra.
     *
     * <p>With {@code e_i e_j = sum_s c[i][j][s] e_s} and
     * {@code D(e_i) = sum_k M[k][i] e_k}, the equation
     * {@code D(e_i e_j) = D(e_i)e_j + e_i D(e_j)} gives, for every output
     * coordinate {@code t},
     * {@code sum_s c[i][j][s] M[t][s]
     *      - sum_k M[k][i] c[k][j][t]
     *      - sum_k M[k][j] c[i][k][t] = 0}.
     * The unknown is the vector of all {@code n^2} matrix entries.</p>
     */
    static int derivationDimension(FiniteDimensionalAlgebra algebra) {
        return derivationDimension(algebra, new ArrayList<RationalVector>());
    }

    static int derivationDimension(FiniteDimensionalAlgebra algebra, List<RationalVector> extraConstraints) {
        int n = algebra.dimension();
        int variables = n * n;
        List<RationalVector> rows = new ArrayList<RationalVector>(extraConstraints);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int t = 0; t < n; t++) {
                    Rational[] row = new Rational[variables];
                    Arrays.fill(row, Rational.ZERO);
                    for (int s = 0; s < n; s++) {
                        Rational coefficient = algebra.coefficient(i, j, s);
                        if (coefficient.signum() == 0) continue;
                        int variable = t * n + s;
                        row[variable] = row[variable].add(coefficient);
                    }
                    for (int k = 0; k < n; k++) {
                        Rational coefficient = algebra.coefficient(k, j, t);
                        if (coefficient.signum() == 0) continue;
                        int variable = k * n + i;
                        row[variable] = row[variable].subtract(coefficient);
                    }
                    for (int k = 0; k < n; k++) {
                        Rational coefficient = algebra.coefficient(i, k, t);
                        if (coefficient.signum() == 0) continue;
                        int variable = k * n + j;
                        row[variable] = row[variable].subtract(coefficient);
                    }
                    rows.add(new RationalVector(row));
                }
            }
        }
        Rational[][] values = new Rational[rows.size()][variables];
        for (int r = 0; r < rows.size(); r++) {
            RationalVector vector = rows.get(r);
            for (int c = 0; c < variables; c++) values[r][c] = vector.get(c);
        }
        RationalMatrix constraints = new RationalMatrix(values);
        return variables - constraints.rank();
    }

    private static List<RationalVector> annihilateColumn(int n, int column) {
        List<RationalVector> rows = new ArrayList<RationalVector>();
        for (int k = 0; k < n; k++) {
            Rational[] row = new Rational[n * n];
            Arrays.fill(row, Rational.ZERO);
            row[k * n + column] = Rational.ONE;
            rows.add(new RationalVector(row));
        }
        return rows;
    }

    private static List<RationalVector> gradingPreserving(int n, int evenCount) {
        List<RationalVector> rows = new ArrayList<RationalVector>();
        for (int i = 0; i < evenCount; i++) {
            for (int k = evenCount; k < n; k++) {
                Rational[] row = new Rational[n * n];
                Arrays.fill(row, Rational.ZERO);
                row[k * n + i] = Rational.ONE;
                rows.add(new RationalVector(row));
            }
        }
        for (int i = evenCount; i < n; i++) {
            for (int k = 0; k < evenCount; k++) {
                Rational[] row = new Rational[n * n];
                Arrays.fill(row, Rational.ZERO);
                row[k * n + i] = Rational.ONE;
                rows.add(new RationalVector(row));
            }
        }
        return rows;
    }

    public static void main(String[] args) {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        System.out.println("Der(O) = " + derivations.getOctonionDerivationDimension());
        System.out.println("Der(H) = " + derivations.getQuaternionDerivationDimension());
        System.out.println("Der(D) = " + derivations.getCrossedProductDerivationDimension());
        System.out.println("Der(D), u -> 0 = " + derivations.getCrossedProductDerivationsAnnihilatingUDimension());
        System.out.println("Der(D), grading preserving = " + derivations.getCrossedProductGradingPreservingDerivationDimension());
        System.out.println("Der(D), grading reversing = " + derivations.getCrossedProductGradingReversingDerivationDimension());
        System.out.println("factor-wise = " + derivations.getFactorWiseDerivationDimension());
    }
}
