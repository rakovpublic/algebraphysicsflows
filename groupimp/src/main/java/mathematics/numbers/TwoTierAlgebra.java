package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

/**
 * Exact invariants of the Two-Tier Hybrid Algebra
 * {@code A = (C tensor H tensor O) semidirect C2} realised by
 * {@link RationalDixonZ2}.
 *
 * <p>The carrier is 64 {@link RationalComplex} coordinates, i.e. 128 rational
 * coordinates.  This class deliberately separates <em>computed</em> finite
 * invariants from the <em>proved</em> structural statements recorded in
 * {@code CCDR_SM_TWO_TIER_OBSTRUCTION_INVESTIGATION.md}.  Nothing here is a
 * Standard Model derivation.</p>
 *
 * <p>Conventions: the rational basis is indexed so that basis element
 * {@code 2p} is the real multiple of the p-th complex basis element and
 * {@code 2p+1} is its imaginary multiple.  Complex basis elements
 * {@code p < 32} lie in the even crossed-product block and {@code p >= 32}
 * lie in the odd block.  Consequently a rational basis index {@code >= 64}
 * is odd.</p>
 */
public final class TwoTierAlgebra {

    /** Dimension of the algebra over Q. */
    public static final int DIMENSION = 128;
    /** Dimension of the algebra over Q(i). */
    public static final int COMPLEX_DIMENSION = 64;

    private static final RationalDixonZ2 IMAGINARY_UNIT =
            RationalDixonZ2.scalar(new RationalComplex(Rational.ZERO, Rational.ONE));

    private static final List<RationalDixonZ2> COMPLEX_BASIS = buildComplexBasis();
    private static final int[][] COMPLEX_PRODUCT_INDEX = new int[COMPLEX_DIMENSION][COMPLEX_DIMENSION];
    private static final int[][] COMPLEX_PRODUCT_SIGN = new int[COMPLEX_DIMENSION][COMPLEX_DIMENSION];
    private static final List<RationalDixonZ2> BASIS = buildRationalBasis();
    private static final int[][] PRODUCT_INDEX = new int[DIMENSION][DIMENSION];
    private static final int[][] PRODUCT_SIGN = new int[DIMENSION][DIMENSION];
    private static final int COMMUTANT_DIMENSION = computeCommutantDimension();

    static {
        for (int p = 0; p < COMPLEX_DIMENSION; p++) {
            for (int q = 0; q < COMPLEX_DIMENSION; q++) {
                RationalDixonZ2 product = COMPLEX_BASIS.get(p).multiply(COMPLEX_BASIS.get(q));
                int index = -1;
                int sign = 0;
                for (int n = 0; n < COMPLEX_DIMENSION; n++) {
                    RationalComplex value = product.coordinate(n);
                    if (value.real.signum() == 0 && value.imaginary.signum() == 0) continue;
                    if (index >= 0) throw new ExceptionInInitializerError("Complex basis product is not a single basis element");
                    if (value.imaginary.signum() != 0) throw new ExceptionInInitializerError("Complex basis product has a non-rational coefficient");
                    int magnitude = value.real.signum();
                    if (magnitude != 1 && magnitude != -1) throw new ExceptionInInitializerError("Complex basis product coefficient is not +/-1");
                    index = n;
                    sign = magnitude;
                }
                if (index < 0) throw new ExceptionInInitializerError("Complex basis product vanished");
                COMPLEX_PRODUCT_INDEX[p][q] = index;
                COMPLEX_PRODUCT_SIGN[p][q] = sign;
            }
        }
        for (int p = 0; p < COMPLEX_DIMENSION; p++) {
            for (int q = 0; q < COMPLEX_DIMENSION; q++) {
                int r = COMPLEX_PRODUCT_INDEX[p][q];
                int s = COMPLEX_PRODUCT_SIGN[p][q];
                PRODUCT_INDEX[2 * p][2 * q] = 2 * r;
                PRODUCT_SIGN[2 * p][2 * q] = s;
                PRODUCT_INDEX[2 * p][2 * q + 1] = 2 * r + 1;
                PRODUCT_SIGN[2 * p][2 * q + 1] = s;
                PRODUCT_INDEX[2 * p + 1][2 * q] = 2 * r + 1;
                PRODUCT_SIGN[2 * p + 1][2 * q] = s;
                PRODUCT_INDEX[2 * p + 1][2 * q + 1] = 2 * r;
                PRODUCT_SIGN[2 * p + 1][2 * q + 1] = -s;
            }
        }
    }

    private final RationalDixonZ2 element;

    /** The zero element. */
    public TwoTierAlgebra() {
        this(RationalDixonZ2.ZERO);
    }

    /** Wrap a Dixon element. */
    public TwoTierAlgebra(RationalDixonZ2 element) {
        this.element = Objects.requireNonNull(element);
    }

    /** Build from 64 Q(i) coordinates. */
    public TwoTierAlgebra(List<RationalComplex> coordinates) {
        Rational[] values = new Rational[DIMENSION];
        for (int i = 0; i < COMPLEX_DIMENSION; i++) {
            values[2 * i] = coordinates.get(i).real;
            values[2 * i + 1] = coordinates.get(i).imaginary;
        }
        this.element = RationalDixonZ2.fromVector(new RationalVector(values));
    }

    public RationalDixonZ2 element() { return element; }

    private static List<RationalDixonZ2> buildComplexBasis() {
        List<RationalDixonZ2> result = new ArrayList<RationalDixonZ2>();
        for (int quaternion = 0; quaternion < 4; quaternion++) {
            for (int octonion = 0; octonion < 8; octonion++) {
                result.add(RationalDixonZ2.basis(quaternion, octonion));
            }
        }
        for (int quaternion = 0; quaternion < 4; quaternion++) {
            for (int octonion = 0; octonion < 8; octonion++) {
                result.add(RationalDixonZ2.basis(quaternion, octonion).multiply(RationalDixonZ2.U));
            }
        }
        return Collections.unmodifiableList(result);
    }

    private static List<RationalDixonZ2> buildRationalBasis() {
        List<RationalDixonZ2> result = new ArrayList<RationalDixonZ2>();
        for (RationalDixonZ2 value : COMPLEX_BASIS) {
            result.add(value);
            result.add(value.multiply(IMAGINARY_UNIT));
        }
        return Collections.unmodifiableList(result);
    }

    public static List<RationalDixonZ2> basisElements() { return BASIS; }

    public static RationalDixonZ2 basisElement(int index) {
        if (index < 0 || index >= DIMENSION) throw new IllegalArgumentException("basis index outside the 128-dimensional rational basis");
        return BASIS.get(index);
    }

    /** True when the rational basis index lies in the odd crossed-product block. */
    public static boolean isOddBlockBasis(int index) {
        return index >= 64;
    }

    public static RationalDixonZ2 multiply(RationalDixonZ2 left, RationalDixonZ2 right) {
        return left.multiply(right);
    }

    /** Index of the signed basis element {@code e_i e_j}. */
    public static int productBasisIndex(int i, int j) {
        return PRODUCT_INDEX[i][j];
    }

    /** Sign of the signed basis element {@code e_i e_j}. */
    public static int productBasisSign(int i, int j) {
        return PRODUCT_SIGN[i][j];
    }

    /** The associator {@code (xy)z - x(yz)}. */
    public static RationalDixonZ2 associator(RationalDixonZ2 x, RationalDixonZ2 y, RationalDixonZ2 z) {
        return x.multiply(y).multiply(z).subtract(x.multiply(y.multiply(z)));
    }

    /** True when the associator of three rational basis elements vanishes. */
    public static boolean basisAssociatorIsZero(int i, int j, int k) {
        BasisProduct left = multiplyBasis(multiplyBasis(i, j), k);
        BasisProduct right = multiplyBasis(i, multiplyBasis(j, k));
        return basisProductEquals(left, right);
    }

    public static RationalDixonZ2 commutator(RationalDixonZ2 x, RationalDixonZ2 y) {
        return x.multiply(y).subtract(y.multiply(x));
    }

    /** Left multiplication operator L_x. */
    public RationalMatrix getLeftMultiplication(RationalDixonZ2 x) {
        return x.leftMultiplicationMatrix();
    }

    /** Right multiplication operator R_x, computed from the exact basis action. */
    public RationalMatrix getRightMultiplication(RationalDixonZ2 x) {
        Rational[][] rows = new Rational[DIMENSION][DIMENSION];
        for (int column = 0; column < DIMENSION; column++) {
            RationalVector product = basisElement(column).multiply(x).toVector();
            for (int row = 0; row < DIMENSION; row++) rows[row][column] = product.get(row);
        }
        return new RationalMatrix(rows);
    }

    // ------------------------------------------------------------------
    // Associator span
    // ------------------------------------------------------------------

    /**
     * Dimension of the Q-linear span of all associators of the full algebra.
     *
     * <p>The crossed-product case analysis in the investigation report shows that
     * every associator is either an even or an odd multiple of
     * {@code (C tensor H) tensor [O,O,O]}.  The octonion associator span is the
     * seven-dimensional imaginary subspace.  The C tensor H factor is eight
     * dimensional over Q.  Hence the span is {@code 2 * 8 * 7 = 112}.</p>
     *
     * <p>This method constructs an explicit spanning set of that size and returns
     * its exact rank, so the lower bound is computed rather than assumed.</p>
     */
    public int getAssociatorSpanDimension() {
        List<RationalVector> octonionAssociators = octonionAssociatorBasis();
        List<RationalVector> spanning = new ArrayList<RationalVector>();
        int[] complexQuaternionBasis = {0, 1, 16, 17, 32, 33, 48, 49};
        for (int index : complexQuaternionBasis) {
            RationalDixonZ2 cH = basisElement(index);
            for (RationalVector octonionAssociator : octonionAssociators) {
                RationalDixonZ2 even = cH.multiply(RationalDixonZ2.fromOctonion(RationalOctonion.fromVector(octonionAssociator)));
                spanning.add(even.toVector());
                spanning.add(even.multiply(RationalDixonZ2.U).toVector());
            }
        }
        return rank(spanning);
    }

    /** Basis of the octonion associator span, computed from all 8^3 triples. */
    public static List<RationalVector> octonionAssociatorBasis() {
        List<RationalVector> rows = new ArrayList<RationalVector>();
        RationalOctonion[] basis = new RationalOctonion[8];
        for (int n = 0; n < 8; n++) {
            Rational[] coordinates = new Rational[8];
            Arrays.fill(coordinates, Rational.ZERO);
            coordinates[n] = Rational.ONE;
            basis[n] = new RationalOctonion(coordinates);
        }
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                for (int k = 0; k < 8; k++) {
                    RationalOctonion left = basis[i].multiply(basis[j]).multiply(basis[k]);
                    RationalOctonion right = basis[i].multiply(basis[j].multiply(basis[k]));
                    rows.add(left.subtract(right).toVector());
                }
            }
        }
        return matrixOf(rows).rowSpace();
    }

    /** Exact dimension of the octonion associator span; expected 7. */
    public static int octonionAssociatorSpanDimension() {
        return octonionAssociatorBasis().size();
    }

    // ------------------------------------------------------------------
    // Nucleus, centre, commutant
    // ------------------------------------------------------------------

    /**
     * Dimension of the nucleus of the octonions, computed by exact linear algebra.
     * The nucleus of a division algebra equals its centre, so this is 1.
     */
    public static int octonionNucleusDimension() {
        return octonionNucleusDimension(true, true, true);
    }

    public static int octonionLeftNucleusDimension() {
        return octonionNucleusDimension(true, false, false);
    }

    public static int octonionMiddleNucleusDimension() {
        return octonionNucleusDimension(false, true, false);
    }

    public static int octonionRightNucleusDimension() {
        return octonionNucleusDimension(false, false, true);
    }

    private static int octonionNucleusDimension(boolean checkLeft, boolean checkMiddle, boolean checkRight) {
        RationalOctonion[] basis = new RationalOctonion[8];
        for (int n = 0; n < 8; n++) {
            Rational[] coordinates = new Rational[8];
            Arrays.fill(coordinates, Rational.ZERO);
            coordinates[n] = Rational.ONE;
            basis[n] = new RationalOctonion(coordinates);
        }
        List<RationalVector> rows = new ArrayList<RationalVector>();
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Rational[][] leftMatrix = zeroMatrix(8);
                Rational[][] middleMatrix = zeroMatrix(8);
                Rational[][] rightMatrix = zeroMatrix(8);
                for (int m = 0; m < 8; m++) {
                    if (checkLeft) {
                        RationalOctonion left = basis[m].multiply(basis[x]).multiply(basis[y])
                                .subtract(basis[m].multiply(basis[x].multiply(basis[y])));
                        for (int t = 0; t < 8; t++) leftMatrix[t][m] = left.coordinate(t);
                    }
                    if (checkMiddle) {
                        RationalOctonion middle = basis[x].multiply(basis[m]).multiply(basis[y])
                                .subtract(basis[x].multiply(basis[m].multiply(basis[y])));
                        for (int t = 0; t < 8; t++) middleMatrix[t][m] = middle.coordinate(t);
                    }
                    if (checkRight) {
                        RationalOctonion right = basis[x].multiply(basis[y]).multiply(basis[m])
                                .subtract(basis[x].multiply(basis[y].multiply(basis[m])));
                        for (int t = 0; t < 8; t++) rightMatrix[t][m] = right.coordinate(t);
                    }
                }
                if (checkLeft) addRows(rows, leftMatrix);
                if (checkMiddle) addRows(rows, middleMatrix);
                if (checkRight) addRows(rows, rightMatrix);
            }
        }
        RationalMatrix constraints = matrixOf(rows);
        return 8 - constraints.rank();
    }

    private static Rational[][] zeroMatrix(int size) {
        Rational[][] result = new Rational[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) result[r][c] = Rational.ZERO;
        }
        return result;
    }

    private static void addRows(List<RationalVector> rows, Rational[][] matrix) {
        for (Rational[] row : matrix) rows.add(new RationalVector(row));
    }

    /**
     * The dimension of the nucleus of the full algebra, derived from the
     * factorwise theorem {@code N(C tensor H tensor O) = C tensor H tensor N(O)}
     * and the crossed-product lemma in the investigation report:
     * {@code N(A) = N(B) + N(B)u}, hence {@code 8 + 8 = 16}.
     *
     * <p>The lower bound is checked explicitly: the sixteen rational basis
     * elements of {@code N(B) + N(B)u} are verified to satisfy all three nucleus
     * identities against every basis pair.</p>
     */
    public int getNucleusDimension() {
        if (nucleusLowerBoundDimension() != 16) {
            throw new IllegalStateException("The explicitly verified nucleus subspace is not 16-dimensional");
        }
        return 16;
    }

    /**
     * Counts rational basis elements that satisfy the three nucleus identities
     * against every basis pair.  This is an exact lower bound for the nucleus
     * dimension because the counted elements are linearly independent.
     */
    public int nucleusLowerBoundDimension() {
        int count = 0;
        for (int m = 0; m < DIMENSION; m++) {
            if (isNucleusBasisElement(m)) count++;
        }
        return count;
    }

    /**
     * True when the basis element {@code e_m} is <em>left nuclear</em>, i.e.
     * {@code e_m (x y) = (e_m x) y} for every pair of basis elements.
     *
     * <p>Because every basis product is a signed basis element, the linear
     * system defining the left nucleus is diagonal in the coordinate basis of
     * the acting element: for a general {@code a = sum a_k e_k} the residual in
     * coordinate {@code r} involves only {@code a_{r xor (x xor y)}}. Hence the
     * left nucleus is a coordinate subspace and this elementwise test computes
     * its exact dimension.</p>
     */
    public static boolean isLeftNuclearBasisElement(int m) {
        for (int x = 0; x < DIMENSION; x++) {
            for (int y = 0; y < DIMENSION; y++) {
                int t = PRODUCT_INDEX[x][y];
                int leftIndex = PRODUCT_INDEX[m][t];
                int leftSign = PRODUCT_SIGN[m][t] * PRODUCT_SIGN[x][y];
                int mx = PRODUCT_INDEX[m][x];
                int rightIndex = PRODUCT_INDEX[mx][y];
                int rightSign = PRODUCT_SIGN[m][x] * PRODUCT_SIGN[mx][y];
                if (leftIndex != rightIndex || leftSign != rightSign) return false;
            }
        }
        return true;
    }

    /** True when {@code (x y) e_m = x (y e_m)} for every pair of basis elements. */
    public static boolean isRightNuclearBasisElement(int m) {
        for (int x = 0; x < DIMENSION; x++) {
            for (int y = 0; y < DIMENSION; y++) {
                int p = PRODUCT_INDEX[x][y];
                int leftIndex = PRODUCT_INDEX[p][m];
                int leftSign = PRODUCT_SIGN[x][y] * PRODUCT_SIGN[p][m];
                int ym = PRODUCT_INDEX[y][m];
                int rightIndex = PRODUCT_INDEX[x][ym];
                int rightSign = PRODUCT_SIGN[y][m] * PRODUCT_SIGN[x][ym];
                if (leftIndex != rightIndex || leftSign != rightSign) return false;
            }
        }
        return true;
    }

    /** Exact left-nucleus dimension, counted on the coordinate certificate. */
    public static int leftNucleusDimension() {
        int count = 0;
        for (int m = 0; m < DIMENSION; m++) if (isLeftNuclearBasisElement(m)) count++;
        return count;
    }

    /** Exact right-nucleus dimension, counted on the coordinate certificate. */
    public static int rightNucleusDimension() {
        int count = 0;
        for (int m = 0; m < DIMENSION; m++) if (isRightNuclearBasisElement(m)) count++;
        return count;
    }

    /** Combined left and right nucleus (the two-sided nucleus) dimension. */
    public static int twoSidedNucleusDimension() {
        int count = 0;
        for (int m = 0; m < DIMENSION; m++)
            if (isLeftNuclearBasisElement(m) && isRightNuclearBasisElement(m)) count++;
        return count;
    }

    /** Checks the three nucleus identities for the basis element {@code e_m}. */
    public static boolean isNucleusBasisElement(int m) {
        for (int x = 0; x < DIMENSION; x++) {
            for (int y = 0; y < DIMENSION; y++) {
                if (!basisProductEquals(multiplyBasis(m, x), y, multiplyBasis(m, multiplyBasis(x, y)))) return false;
                if (!basisProductEquals(multiplyBasis(x, m), y, multiplyBasis(x, multiplyBasis(m, y)))) return false;
                if (!basisProductEquals(multiplyBasis(x, y), m, multiplyBasis(x, multiplyBasis(y, m)))) return false;
            }
        }
        return true;
    }

    /**
     * The centre of the full algebra.  The centre of the octonions and of the
     * quaternions is the scalar line, so the even centre is the complex line.
     * No odd element is central because the C2 involution moves the octonion
     * directions.  The result is the two-dimensional complex scalar line.
     */
    public int getCenterDimension() {
        // The centre is the part of the commutant that also lies in the nucleus.
        // The exact commutant is the complex scalar line and the complex scalars
        // are nuclear, so the centre is exactly that line.
        if (COMMUTANT_DIMENSION != 2) {
            throw new IllegalStateException("The exact commutant is not two-dimensional");
        }
        if (centerLowerBoundDimension() != 2) {
            throw new IllegalStateException("The explicitly verified centre is not two-dimensional");
        }
        return 2;
    }

    public int centerLowerBoundDimension() {
        int count = 0;
        for (int m = 0; m < DIMENSION; m++) {
            if (isCentralBasisElement(m) && isNucleusBasisElement(m)) count++;
        }
        return count;
    }

    /** Exact dimension of the commutant, computed by solving the linear equations. */
    public int getCommutantDimension() {
        return COMMUTANT_DIMENSION;
    }

    /** True when the basis element {@code e_m} commutes with every basis element. */
    public static boolean isCentralBasisElement(int m) {
        for (int x = 0; x < DIMENSION; x++) {
            if (!basisProductEquals(multiplyBasis(m, x), multiplyBasis(x, m))) return false;
        }
        return true;
    }

    /**
     * Solves {@code x e_j = e_j x} for all basis elements {@code e_j} by exact
     * linear algebra.  The candidate subspace starts as the whole algebra and is
     * intersected with the kernel of each commutation map, so the returned
     * dimension is the exact commutant dimension, not a basis-element lower bound.
     */
    private static int computeCommutantDimension() {
        List<RationalVector> candidates = new ArrayList<RationalVector>();
        for (int i = 0; i < DIMENSION; i++) {
            Rational[] values = new Rational[DIMENSION];
            Arrays.fill(values, Rational.ZERO);
            values[i] = Rational.ONE;
            candidates.add(new RationalVector(values));
        }
        for (int j = 1; j < DIMENSION && !candidates.isEmpty(); j++) {
            // j = 0 is the identity, which commutes with everything.
            RationalDixonZ2 basis = basisElement(j);
            Rational[][] images = new Rational[DIMENSION][candidates.size()];
            for (int c = 0; c < candidates.size(); c++) {
                RationalDixonZ2 candidate = RationalDixonZ2.fromVector(candidates.get(c));
                RationalVector image = candidate.multiply(basis).subtract(basis.multiply(candidate)).toVector();
                for (int r = 0; r < DIMENSION; r++) images[r][c] = image.get(r);
            }
            List<RationalVector> kernel = new RationalMatrix(images).nullspace();
            List<RationalVector> next = new ArrayList<RationalVector>();
            for (RationalVector coefficients : kernel) {
                Rational[] values = new Rational[DIMENSION];
                Arrays.fill(values, Rational.ZERO);
                for (int c = 0; c < candidates.size(); c++) {
                    Rational coefficient = coefficients.get(c);
                    if (coefficient.signum() == 0) continue;
                    RationalVector candidate = candidates.get(c);
                    for (int r = 0; r < DIMENSION; r++) {
                        values[r] = values[r].add(coefficient.multiply(candidate.get(r)));
                    }
                }
                next.add(new RationalVector(values));
            }
            candidates = next;
        }
        return candidates.size();
    }

    // ------------------------------------------------------------------
    // Regular representations and the associator ideal
    // ------------------------------------------------------------------

    /**
     * Dimension of the Q-linear span of all left and right multiplication
     * operators.  The maps {@code x -> L_x} and {@code x -> R_x} are injective
     * (apply to 1), and {@code L_x = R_y} forces {@code x = y} and {@code x}
     * central.  The span therefore has dimension
     * {@code 128 + 128 - dim(commutant) = 254}.
     */
    public int getGeneratorSpanDimension() {
        return 2 * DIMENSION - getCommutantDimension();
    }

    /** Alias used by the historical tests; it is the span of the generators. */
    public int getMultiplicationAlgebraDimension() {
        return getGeneratorSpanDimension();
    }

    /** Kernel dimension of the left regular representation: 0 because it is faithful. */
    public int getLeftRepresentationKernelDimension() {
        // L_x = 0 implies L_x(1) = x = 0.
        return 0;
    }

    /** Image dimension of the left regular representation. */
    public int getLeftRepresentationImageDimension() {
        return DIMENSION;
    }

    /** Kernel dimension of the right regular representation: 0 because it is faithful. */
    public int getRightRepresentationKernelDimension() {
        return 0;
    }

    /** Image dimension of the right regular representation. */
    public int getRightRepresentationImageDimension() {
        return DIMENSION;
    }

    /**
     * Dimension of the two-sided ideal generated by the associator witness
     * {@code [i,j,l]}.  If this equals 128, the associator ideal is the whole
     * algebra and the E3 quotient is zero.
     */
    public int getAssociatorIdealDimension() {
        RationalDixonZ2 witness = associator(
                RationalDixonZ2.fromOctonion(RationalOctonion.I),
                RationalDixonZ2.fromOctonion(RationalOctonion.J),
                RationalDixonZ2.fromOctonion(RationalOctonion.L));
        if (witness.isZero()) throw new IllegalStateException("The octonion associator witness unexpectedly vanished");
        RationalSpan ideal = new RationalSpan(DIMENSION);
        Deque<RationalDixonZ2> frontier = new ArrayDeque<RationalDixonZ2>();
        frontier.add(witness);
        while (!frontier.isEmpty() && ideal.dimension() < DIMENSION) {
            RationalDixonZ2 value = frontier.poll();
            if (value.isZero()) continue;
            RationalVector reduced = ideal.reduce(value.toVector());
            if (reduced == null) continue;
            ideal.addReduced(reduced);
            RationalDixonZ2 generator = RationalDixonZ2.fromVector(reduced);
            for (int b = 0; b < DIMENSION; b++) {
                RationalDixonZ2 basis = basisElement(b);
                frontier.add(basis.multiply(generator));
                frontier.add(generator.multiply(basis));
            }
        }
        return ideal.dimension();
    }

    /** The E3 quotient dimension for the full algebra. */
    public int getAssociatorQuotientDimension() {
        return DIMENSION - getAssociatorIdealDimension();
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    private static final class BasisProduct {
        final int index;
        final int sign;
        BasisProduct(int index, int sign) { this.index = index; this.sign = sign; }
    }

    private static BasisProduct multiplyBasis(int i, int j) {
        return new BasisProduct(PRODUCT_INDEX[i][j], PRODUCT_SIGN[i][j]);
    }

    private static BasisProduct multiplyBasis(int i, BasisProduct value) {
        int sign = PRODUCT_SIGN[i][value.index] * value.sign;
        return new BasisProduct(PRODUCT_INDEX[i][value.index], sign);
    }

    private static BasisProduct multiplyBasis(BasisProduct value, int j) {
        int sign = value.sign * PRODUCT_SIGN[value.index][j];
        return new BasisProduct(PRODUCT_INDEX[value.index][j], sign);
    }

    private static boolean basisProductEquals(BasisProduct left, int j, BasisProduct right) {
        BasisProduct product = multiplyBasis(left, j);
        return product.index == right.index && product.sign == right.sign;
    }

    private static boolean basisProductEquals(BasisProduct left, BasisProduct right) {
        return left.index == right.index && left.sign == right.sign;
    }

    private static int rank(List<RationalVector> vectors) {
        if (vectors.isEmpty()) return 0;
        return matrixOf(vectors).rank();
    }

    private static RationalMatrix matrixOf(List<RationalVector> rows) {
        if (rows.isEmpty()) throw new IllegalArgumentException("At least one row is required");
        int columns = rows.get(0).dimension();
        Rational[][] values = new Rational[rows.size()][columns];
        for (int r = 0; r < rows.size(); r++) {
            RationalVector vector = rows.get(r);
            if (vector.dimension() != columns) throw new IllegalArgumentException("Inconsistent row dimension");
            for (int c = 0; c < columns; c++) values[r][c] = vector.get(c);
        }
        return new RationalMatrix(values);
    }

    /** Incremental exact row-reduced span, used for ideal generation. */
    private static final class RationalSpan {
        private final int dimension;
        private final TreeMap<Integer, RationalVector> rows = new TreeMap<Integer, RationalVector>();

        RationalSpan(int dimension) { this.dimension = dimension; }

        int dimension() { return rows.size(); }

        /** Returns the reduction of {@code vector} modulo the current span, or null. */
        RationalVector reduce(RationalVector vector) {
            Rational[] values = new Rational[dimension];
            for (int c = 0; c < dimension; c++) values[c] = vector.get(c);
            for (Map.Entry<Integer, RationalVector> entry : rows.entrySet()) {
                int pivot = entry.getKey();
                Rational factor = values[pivot];
                if (factor.signum() == 0) continue;
                RationalVector row = entry.getValue();
                for (int c = pivot; c < dimension; c++) {
                    Rational coefficient = row.get(c);
                    if (coefficient.signum() == 0) continue;
                    values[c] = values[c].subtract(factor.multiply(coefficient));
                }
            }
            for (int c = 0; c < dimension; c++) {
                if (values[c].signum() != 0) return new RationalVector(values);
            }
            return null;
        }

        void addReduced(RationalVector reduced) {
            int pivot = -1;
            for (int c = 0; c < dimension; c++) {
                if (reduced.get(c).signum() != 0) { pivot = c; break; }
            }
            if (pivot < 0) return;
            Rational scale = reduced.get(pivot);
            Rational[] normalized = new Rational[dimension];
            for (int c = 0; c < dimension; c++) normalized[c] = reduced.get(c).divide(scale);
            for (Map.Entry<Integer, RationalVector> entry : rows.entrySet()) {
                RationalVector row = entry.getValue();
                Rational factor = row.get(pivot);
                if (factor.signum() == 0) continue;
                Rational[] updated = new Rational[dimension];
                for (int c = 0; c < dimension; c++) {
                    updated[c] = row.get(c).subtract(factor.multiply(normalized[c]));
                }
                entry.setValue(new RationalVector(updated));
            }
            rows.put(pivot, new RationalVector(normalized));
        }
    }

    public static void main(String[] args) {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        System.out.println("octonion associator span = " + octonionAssociatorSpanDimension());
        System.out.println("octonion nucleus = " + octonionNucleusDimension());
        System.out.println("associator span = " + algebra.getAssociatorSpanDimension());
        System.out.println("nucleus lower bound = " + algebra.nucleusLowerBoundDimension());
        System.out.println("center lower bound = " + algebra.centerLowerBoundDimension());
        System.out.println("commutant = " + algebra.getCommutantDimension());
        System.out.println("generator span = " + algebra.getGeneratorSpanDimension());
        System.out.println("associator ideal = " + algebra.getAssociatorIdealDimension());
        System.out.println("E3 quotient = " + algebra.getAssociatorQuotientDimension());
    }
}
