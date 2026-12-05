package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Exact derivation algebra of the full 128-dimensional Two-Tier Hybrid Algebra
 * {@code A = C tensor H tensor (O semidirect C2)}.
 *
 * <p>The factor-wise computation in {@link TwoTierDerivationAlgebra} gives a
 * 10-dimensional subalgebra.  This class computes the <em>whole</em> derivation
 * algebra, including the mixed derivations, and shows that it is
 * 26-dimensional.  The computation is exact over the rationals.</p>
 *
 * <p>Method.  Write {@code B = H tensor (O semidirect C2)}, so that
 * {@code A = C tensor B} with {@code C = Q(i)}.  A derivation of {@code A}
 * satisfies {@code D(i) = 0} because {@code i} is central, a unit, and
 * {@code i^2 = -1}: applying the Leibniz rule to {@code i*i = -1} gives
 * {@code 2 i D(i) = 0}.  Consequently every derivation is {@code C}-linear and
 * is determined by its restriction to {@code B}.  The restriction is a
 * derivation of {@code B}, and the extensions of a fixed {@code D} form the
 * two-dimensional {@code Q}-vector space with basis {@code D} and
 * {@code i D}; every rational linear combination
 * {@code a D + b (i D)} is again a derivation.  The linear maps
 * {@link #extendLinearly} and {@link #extendByImaginaryUnit} construct a basis
 * of that space, so {@code dim_Q Der(A) = 2 dim_Q Der(B)}.  The map
 * {@code J(a D + b iD) = a(iD) - b D} is the associated exact complex
 * structure; it is verified in {@code TwoTierGaugeEmbeddingAnalysis}.</p>
 *
 * <p>{@code Der(B)} is computed from a finite presentation of {@code B} with
 * eleven generators {@code hi, hj, hk, o1, ..., o7, u} and eighty-seven binary
 * relations.  A derivation is determined by the images of the generators, so
 * the Leibniz equations on the defining relations form a linear system with
 * {@code 11 * 64 = 704} unknowns.  Its exact nullspace has dimension 13.  The
 * result is therefore {@code 2 * 13 = 26}, not the factor-wise 10.</p>
 *
 * <p>The class also computes the Lie structure of {@code Der(A)} (bracket
 * closure, Jacobi, centre, derived algebra, trace-form and Killing-form ranks),
 * the annihilation of {@code u}, the grading split, and the colour-extension
 * question for the supplied octonion stabilizer.  It does not claim a Standard
 * Model gauge derivation; the specific colour extension fails.  It also does not
 * classify abstract subalgebras of {@code Der(A)}: the negative colour result is
 * about the stabilizer inherited from {@code Der(O)}, not about every possible
 * embedded {@code su(3)}.</p>
 */
public final class FullTwoTierDerivationAlgebra implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final int B_DIMENSION = 64;
    private static final int A_DIMENSION = TwoTierAlgebra.DIMENSION;
    private static final int GENERATOR_COUNT = 11;

    /** Rational basis index of the eleven B generators. */
    private static final int[] GENERATOR_BASIS = {16, 32, 48, 2, 4, 6, 8, 10, 12, 14, 64};

    private static final FullTwoTierDerivationAlgebra MODEL = compute();

    private final int derivationDimension;
    private final int factorWiseDimension;
    private final int mixedDimension;
    private final int annihilatingUDimension;
    private final int gradingPreservingDimension;
    private final int gradingReversingDimension;
    private final int centreDimension;
    private final int derivedDimension;
    private final int traceFormRank;
    private final int killingFormRank;
    private final boolean jacobiSatisfied;
    private final boolean everyBasisMatrixIsADerivation;
    private final int octonionPreservingDimension;
    private final int octonionRestrictionImageDimension;
    private final int octonionRestrictionKernelDimension;
    private final int colourExtensionDimension;
    private final boolean containsFullColourSu3;
    private final boolean gradingRespected;
    private final boolean bracketClosureVerified;
    private final Rational[][][] structureConstants;
    private final List<RationalMatrix> basis;

    private FullTwoTierDerivationAlgebra(int derivationDimension, int factorWiseDimension,
            int annihilatingUDimension, int gradingPreservingDimension, int gradingReversingDimension,
            int centreDimension, int derivedDimension, int traceFormRank, int killingFormRank,
            boolean jacobiSatisfied,
            boolean everyBasisMatrixIsADerivation, int octonionPreservingDimension,
            int octonionRestrictionImageDimension, int octonionRestrictionKernelDimension,
            int colourExtensionDimension, boolean containsFullColourSu3,
            boolean gradingRespected, boolean bracketClosureVerified,
            Rational[][][] structureConstants, List<RationalMatrix> basis) {
        this.derivationDimension = derivationDimension;
        this.factorWiseDimension = factorWiseDimension;
        this.mixedDimension = derivationDimension - factorWiseDimension;
        this.annihilatingUDimension = annihilatingUDimension;
        this.gradingPreservingDimension = gradingPreservingDimension;
        this.gradingReversingDimension = gradingReversingDimension;
        this.centreDimension = centreDimension;
        this.derivedDimension = derivedDimension;
        this.traceFormRank = traceFormRank;
        this.killingFormRank = killingFormRank;
        this.jacobiSatisfied = jacobiSatisfied;
        this.everyBasisMatrixIsADerivation = everyBasisMatrixIsADerivation;
        this.octonionPreservingDimension = octonionPreservingDimension;
        this.octonionRestrictionImageDimension = octonionRestrictionImageDimension;
        this.octonionRestrictionKernelDimension = octonionRestrictionKernelDimension;
        this.colourExtensionDimension = colourExtensionDimension;
        this.containsFullColourSu3 = containsFullColourSu3;
        this.gradingRespected = gradingRespected;
        this.bracketClosureVerified = bracketClosureVerified;
        this.structureConstants = structureConstants;
        this.basis = Collections.unmodifiableList(basis);
    }

    public static FullTwoTierDerivationAlgebra model() { return MODEL; }

    /** Exact dimension of {@code Der(A)} over Q; expected 26. */
    public int dimension() { return derivationDimension; }
    /** Dimension of the factor-wise subalgebra; expected 10. */
    public int factorWiseDimension() { return factorWiseDimension; }
    /** Dimension of the mixed derivations beyond the factor-wise ones; expected 16. */
    public int mixedDimension() { return mixedDimension; }
    /** Derivations annihilating the C2 generator {@code u}; expected 26 (all of them). */
    public int annihilatingUDimension() { return annihilatingUDimension; }
    public int gradingPreservingDimension() { return gradingPreservingDimension; }
    public int gradingReversingDimension() { return gradingReversingDimension; }
    /** Centre of the Lie algebra {@code Der(A)}; expected 2. */
    public int centreDimension() { return centreDimension; }
    /** Dimension of the derived Lie algebra; expected 24. */
    public int derivedDimension() { return derivedDimension; }
    /** Rank of the trace form {@code <X,Y> = tr(X^T Y)}; expected 26. */
    public int traceFormRank() { return traceFormRank; }
    /** Rank of the Killing form of the computed Lie algebra; reported as a computed value, not assumed. */
    public int killingFormRank() { return killingFormRank; }
    public boolean jacobiSatisfied() { return jacobiSatisfied; }
    public boolean everyBasisMatrixIsADerivation() { return everyBasisMatrixIsADerivation; }
    /** Derivations mapping the octonion factor into itself; expected 12. */
    public int octonionPreservingDimension() { return octonionPreservingDimension; }
    /** Image of the restriction to O inside Der(O); expected 6. */
    public int octonionRestrictionImageDimension() { return octonionRestrictionImageDimension; }
    /** Kernel of the restriction to O; expected 6. */
    public int octonionRestrictionKernelDimension() { return octonionRestrictionKernelDimension; }
    /**
     * Dimension of the intersection of the restriction image with the
     * eight-dimensional colour stabilizer {@code su(3)}; expected 3.  Because
     * this is less than 8, the full colour algebra does not extend.
     */
    public int colourExtensionDimension() { return colourExtensionDimension; }
    /**
     * Whether the <em>inherited</em> octonion colour stabilizer extends to an
     * eight-dimensional {@code su(3)} inside {@code Der(A)}.  This is a
     * statement about that specific stabilizer only; see
     * {@link #alternativeAbstractSu3Status()}.
     */
    public boolean containsFullColourSu3() { return containsFullColourSu3; }

    /**
     * Structured status of the inherited colour stabilizer's extension.  The
     * exact computation gives a three-dimensional intersection, so the
     * inherited eight-dimensional colour algebra does not extend.
     */
    public GaugeEmbeddingStatus inheritedColourExtensionStatus() {
        return containsFullColourSu3 ? GaugeEmbeddingStatus.VERIFIED_EXACT : GaugeEmbeddingStatus.FALSIFIED;
    }

    /**
     * Status of the <em>global</em> question whether any abstract
     * {@code su(3)} embeds in {@code Der(A)}.  This class computes the
     * derivation algebra and the inherited stabilizer, but does not itself
     * classify abstract subalgebras.  The exact ideal-decomposition
     * classification is implemented in {@code TwoTierGaugeEmbeddingAnalysis}.
     * That classification exhibits ideals of dimensions 6, 6 and 12 and does
     * not exclude an abstract {@code su(3)}; it reports {@code NOT_CLASSIFIED}.
     */
    public GaugeEmbeddingStatus alternativeAbstractSu3Status() {
        return GaugeEmbeddingStatus.NOT_CLASSIFIED;
    }

    /**
     * Status of a compatible {@code su(2)} embedding.  This class does not
     * construct one; {@code TwoTierGaugeEmbeddingAnalysis} verifies an explicit
     * exact compact {@code su(2)} subalgebra.
     */
    public GaugeEmbeddingStatus compatibleSu2Status() {
        return GaugeEmbeddingStatus.NOT_ESTABLISHED;
    }

    /**
     * Status of a commuting {@code u(1)} generator.  The two-dimensional centre
     * supplies central generators, but this class does not construct a physical
     * hypercharge; see {@code TwoTierGaugeEmbeddingAnalysis}.
     */
    public GaugeEmbeddingStatus commutingU1Status() {
        return GaugeEmbeddingStatus.NOT_ESTABLISHED;
    }

    /**
     * Status of the full commuting Standard Model gauge algebra
     * {@code su(3) + su(2) + u(1)} inside {@code Der(A)}.  This class alone does
     * not classify the abstract subalgebra question and therefore reports
     * {@code NOT_CLASSIFIED}. {@code TwoTierGaugeEmbeddingAnalysis} likewise
     * reports {@code NOT_ESTABLISHED} while a 12-dimensional ideal remains.
     */
    public GaugeEmbeddingStatus fullStandardModelGaugeStatus() {
        return GaugeEmbeddingStatus.NOT_CLASSIFIED;
    }

    /** True when the {@code 18 + 8} crossed-product grading is respected by the bracket. */
    public boolean gradingIsRespected() { return gradingRespected; }
    /** True when every computed bracket lies in the computed span of the basis. */
    public boolean bracketClosureVerified() { return bracketClosureVerified; }

    /**
     * Exact structure constants {@code f[a][b][e]} with
     * {@code [T_a,T_b] = sum_e f[a][b][e] T_e}.  A defensive copy is returned.
     */
    public Rational[][][] structureConstants() {
        int k = structureConstants.length;
        Rational[][][] copy = new Rational[k][k][k];
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                copy[a][b] = structureConstants[a][b].clone();
            }
        }
        return copy;
    }

    public List<RationalMatrix> basis() { return basis; }

    // ------------------------------------------------------------------

    private static FullTwoTierDerivationAlgebra compute() {
        List<RationalMatrix> bDerivations = computeBDerivations();
        int bDimension = bDerivations.size();
        if (bDimension != 13) {
            throw new IllegalStateException("Expected dim Der(B) = 13 but computed " + bDimension);
        }

        List<RationalMatrix> aDerivations = new ArrayList<RationalMatrix>();
        for (RationalMatrix derivation : bDerivations) {
            aDerivations.add(extendLinearly(derivation));
            aDerivations.add(extendByImaginaryUnit(derivation));
        }
        int aDimension = aDerivations.size();

        boolean everyDerivation = true;
        for (RationalMatrix derivation : aDerivations) {
            if (!isDerivationOfA(derivation)) { everyDerivation = false; break; }
        }

        StructureData structureData = structureData(aDerivations);
        Rational[][][] structure = structureData.constants;
        boolean jacobi = jacobiHolds(structure);
        int centre = centreDimension(structure);
        int derived = derivedDimension(structure);
        int traceRank = traceFormMatrix(aDerivations).rank();
        int killingRank = killingForm(structure).rank();

        int annihilatingU = constrainedDimension(aDerivations, uAnnihilationConstraints());
        List<RationalVector> gradingPreservingBasis =
                constraintNullspace(aDerivations, gradingPreservingConstraints());
        List<RationalVector> gradingReversingBasis =
                constraintNullspace(aDerivations, gradingReversingConstraints());
        int gradingPreserving = gradingPreservingBasis.size();
        int gradingReversing = gradingReversingBasis.size();
        boolean gradingRespected = gradingRespected(structure, gradingPreservingBasis, gradingReversingBasis);

        int octonionPreserving = constrainedDimension(aDerivations, octonionPreservingConstraints());
        int octonionKernel = constrainedDimension(aDerivations, octonionKillingConstraints());
        int octonionImage = octonionPreserving - octonionKernel;
        int colourExtension = constrainedDimension(aDerivations, octonionPreservingAndFixingColourConstraints()) - octonionKernel;

        boolean fullColour = colourExtension >= 8;

        int factorWise = 10; // Der(H) + Der(D), verified by TwoTierDerivationAlgebra.
        return new FullTwoTierDerivationAlgebra(aDimension, factorWise, annihilatingU,
                gradingPreserving, gradingReversing, centre, derived, traceRank, killingRank, jacobi,
                everyDerivation, octonionPreserving, octonionImage, octonionKernel, colourExtension,
                fullColour, gradingRespected, structureData.bracketClosure, structure, aDerivations);
    }

    // ------------------------------------------------------------------
    // Der(B) from the generator/relation presentation
    // ------------------------------------------------------------------

    private static List<RationalMatrix> computeBDerivations() {
        List<List<RelationTerm>> relations = bRelations();
        int variables = GENERATOR_COUNT * B_DIMENSION;
        int rows = relations.size() * B_DIMENSION;
        Rational[][] values = new Rational[rows][variables];
        int[][] integral = new int[rows][variables];
        for (int r = 0; r < rows; r++) Arrays.fill(values[r], Rational.ZERO);

        for (int relationIndex = 0; relationIndex < relations.size(); relationIndex++) {
            for (RelationTerm term : relations.get(relationIndex)) {
                int[] word = term.word;
                int m = word.length;
                int[] prefixIndex = new int[m + 1];
                int[] prefixSign = new int[m + 1];
                prefixIndex[0] = 0; prefixSign[0] = 1;
                for (int r = 0; r < m; r++) {
                    int generator = word[r];
                    prefixIndex[r + 1] = productIndex(prefixIndex[r], generatorBasis(generator));
                    prefixSign[r + 1] = prefixSign[r] * productSign(prefixIndex[r], generatorBasis(generator));
                }
                int[] suffixIndex = new int[m + 1];
                int[] suffixSign = new int[m + 1];
                suffixIndex[m] = 0; suffixSign[m] = 1;
                for (int r = m - 1; r >= 0; r--) {
                    int generator = word[r];
                    suffixIndex[r] = productIndex(generatorBasis(generator), suffixIndex[r + 1]);
                    suffixSign[r] = productSign(generatorBasis(generator), suffixIndex[r + 1]) * suffixSign[r + 1];
                }
                for (int r = 0; r < m; r++) {
                    int generator = word[r];
                    for (int t = 0; t < B_DIMENSION; t++) {
                        int leftIndex = productIndex(prefixIndex[r], t);
                        int leftSign = prefixSign[r] * productSign(prefixIndex[r], t);
                        int outputIndex = productIndex(leftIndex, suffixIndex[r + 1]);
                        int outputSign = leftSign * productSign(leftIndex, suffixIndex[r + 1]) * suffixSign[r + 1];
                        int row = relationIndex * B_DIMENSION + outputIndex;
                        int column = generator * B_DIMENSION + t;
                        int coefficient = term.coefficient * outputSign;
                        integral[row][column] += coefficient;
                        values[row][column] = values[row][column].add(Rational.of(coefficient));
                    }
                }
            }
        }
        // First find a maximal independent set of rows over F_p.  The rational
        // nullspace of that subset is computed exactly and then checked against
        // every row; a pass proves both bounds and avoids reducing the full
        // 5568 x 704 rational matrix.
        int[] independentRows = independentRowSubset(integral);
        Rational[][] subset = new Rational[independentRows.length][variables];
        for (int r = 0; r < independentRows.length; r++) {
            subset[r] = values[independentRows[r]];
        }
        List<RationalVector> nullspace = new RationalMatrix(subset).nullspace();
        for (RationalVector vector : nullspace) {
            for (int r = 0; r < rows; r++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < variables; c++) {
                    if (values[r][c].signum() == 0 || vector.get(c).signum() == 0) continue;
                    sum = sum.add(values[r][c].multiply(vector.get(c)));
                }
                if (sum.signum() != 0) {
                    // The subset was not a complete row basis over Q; fall back
                    // to the full exact system.
                    return deriveFromSystem(values);
                }
            }
        }
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : nullspace) {
            result.add(toDerivationMatrix(vector));
        }
        return result;
    }

    private static List<RationalMatrix> deriveFromSystem(Rational[][] values) {
        List<RationalVector> nullspace = new RationalMatrix(values).nullspace();
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : nullspace) result.add(toDerivationMatrix(vector));
        return result;
    }

    /**
     * Returns the original row indices of a maximal independent row subset,
     * computed modulo the prime 1000003.
     */
    private static int[] independentRowSubset(int[][] source) {
        final int prime = 1000003;
        int rows = source.length, columns = source[0].length;
        int[][] matrix = new int[rows][columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                int value = source[r][c] % prime;
                matrix[r][c] = value < 0 ? value + prime : value;
            }
        }
        int[] origin = new int[rows];
        for (int r = 0; r < rows; r++) origin[r] = r;
        int rank = 0;
        for (int c = 0; c < columns && rank < rows; c++) {
            int selected = rank;
            while (selected < rows && matrix[selected][c] == 0) selected++;
            if (selected == rows) continue;
            if (selected != rank) {
                int[] swap = matrix[rank]; matrix[rank] = matrix[selected]; matrix[selected] = swap;
                int originSwap = origin[rank]; origin[rank] = origin[selected]; origin[selected] = originSwap;
            }
            long inverse = powerMod(matrix[rank][c], prime - 2, prime);
            for (int j = c; j < columns; j++) {
                matrix[rank][j] = (int) (matrix[rank][j] * inverse % prime);
            }
            for (int r = rank + 1; r < rows; r++) {
                if (matrix[r][c] == 0) continue;
                long factor = matrix[r][c];
                for (int j = c; j < columns; j++) {
                    matrix[r][j] = (int) ((matrix[r][j] - factor * matrix[rank][j]) % prime);
                    if (matrix[r][j] < 0) matrix[r][j] += prime;
                }
            }
            rank++;
        }
        int[] result = new int[rank];
        System.arraycopy(origin, 0, result, 0, rank);
        return result;
    }

    private static long powerMod(long base, long exponent, long modulus) {
        long result = 1;
        long value = base % modulus;
        while (exponent > 0) {
            if ((exponent & 1) == 1) result = result * value % modulus;
            value = value * value % modulus;
            exponent >>= 1;
        }
        return result;
    }

    /** Product index in the 64-dimensional B basis, given B-basis indices. */
    private static int productIndex(int left, int right) {
        return TwoTierAlgebra.productBasisIndex(2 * left, 2 * right) / 2;
    }

    private static int productSign(int left, int right) {
        return TwoTierAlgebra.productBasisSign(2 * left, 2 * right);
    }

    private static int generatorBasis(int generator) {
        return rationalToBasis(GENERATOR_BASIS[generator]);
    }

    private static int rationalToBasis(int rationalIndex) {
        return rationalIndex / 2;
    }

    private static RationalMatrix toDerivationMatrix(RationalVector images) {
        Rational[][] matrix = new Rational[B_DIMENSION][B_DIMENSION];
        for (int t = 0; t < B_DIMENSION; t++) {
            Rational[] image = new Rational[B_DIMENSION];
            int[] factors = factorisation(t);
            for (int r = 0; r < B_DIMENSION; r++) image[r] = Rational.ZERO;
            for (int position = 0; position < factors.length; position++) {
                Rational[] term = new Rational[B_DIMENSION];
                Arrays.fill(term, Rational.ZERO);
                term[0] = Rational.ONE;
                for (int p = 0; p < factors.length; p++) {
                    if (p == position) {
                        term = multiplyByGeneratorImage(term, factors[p], images);
                    } else {
                        term = multiplyByBasis(term, generatorBasis(factors[p]));
                    }
                }
                for (int r = 0; r < B_DIMENSION; r++) image[r] = image[r].add(term[r]);
            }
            for (int r = 0; r < B_DIMENSION; r++) matrix[r][t] = image[r];
        }
        return new RationalMatrix(matrix);
    }

    /** Generators whose product (in any order) is the B basis element {@code t}. */
    private static int[] factorisation(int t) {
        int quaternion = (t % 32) / 8;
        int octonion = t % 8;
        int delta = t / 32;
        List<Integer> factors = new ArrayList<Integer>();
        if (quaternion != 0) factors.add(quaternion - 1);       // hi, hj, hk
        if (octonion != 0) factors.add(3 + octonion - 1);        // o1..o7
        if (delta != 0) factors.add(10);                         // u
        int[] result = new int[factors.size()];
        for (int i = 0; i < result.length; i++) result[i] = factors.get(i);
        return result;
    }

    private static Rational[] multiplyByBasis(Rational[] vector, int basis) {
        Rational[] result = new Rational[B_DIMENSION];
        Arrays.fill(result, Rational.ZERO);
        for (int i = 0; i < B_DIMENSION; i++) {
            if (vector[i].signum() == 0) continue;
            int index = productIndex(i, basis);
            int sign = productSign(i, basis);
            result[index] = result[index].add(vector[i].multiply(Rational.of(sign)));
        }
        return result;
    }

    private static Rational[] multiplyByGeneratorImage(Rational[] vector, int generator, RationalVector images) {
        Rational[] image = new Rational[B_DIMENSION];
        for (int i = 0; i < B_DIMENSION; i++) image[i] = images.get(generator * B_DIMENSION + i);
        Rational[] result = new Rational[B_DIMENSION];
        Arrays.fill(result, Rational.ZERO);
        for (int i = 0; i < B_DIMENSION; i++) {
            if (vector[i].signum() == 0) continue;
            for (int j = 0; j < B_DIMENSION; j++) {
                if (image[j].signum() == 0) continue;
                int index = productIndex(i, j);
                int sign = productSign(i, j);
                result[index] = result[index].add(vector[i].multiply(image[j]).multiply(Rational.of(sign)));
            }
        }
        return result;
    }

    // ------------------------------------------------------------------
    // The presentation of B
    // ------------------------------------------------------------------

    private static final class RelationTerm {
        final int coefficient;
        final int[] word;
        RelationTerm(int coefficient, int... word) { this.coefficient = coefficient; this.word = word; }
    }

    private static List<List<RelationTerm>> bRelations() {
        List<List<RelationTerm>> relations = new ArrayList<List<RelationTerm>>();
        // Quaternion relations: hi^2 = hj^2 = hk^2 = -1, hi hj = hk, hj hk = hi, hk hi = hj.
        relations.add(term(1, 0, 0));
        relations.add(term(1, 1, 1));
        relations.add(term(1, 2, 2));
        relations.add(terms(new RelationTerm(1, 0, 1), new RelationTerm(-1, 2)));
        relations.add(terms(new RelationTerm(1, 1, 2), new RelationTerm(-1, 0)));
        relations.add(terms(new RelationTerm(1, 2, 0), new RelationTerm(-1, 1)));
        // Octonion multiplication table (generators 3..9 are o1..o7).
        for (int a = 1; a <= 7; a++) {
            for (int b = 1; b <= 7; b++) {
                List<RelationTerm> relation = new ArrayList<RelationTerm>();
                relation.add(new RelationTerm(1, 3 + a - 1, 3 + b - 1));
                int[] product = octonionProduct(a, b);
                if (product[0] >= 0) {
                    relation.add(new RelationTerm(-product[1], 3 + product[0] - 1));
                }
                relations.add(relation);
            }
        }
        // u^2 = 1.
        relations.add(term(1, 10, 10));
        // u o_a = alpha(o_a) u, with alpha = +1 on o1..o3 and -1 on o4..o7.
        for (int a = 1; a <= 7; a++) {
            int sign = a <= 3 ? 1 : -1;
            relations.add(terms(new RelationTerm(1, 10, 3 + a - 1),
                    new RelationTerm(-sign, 3 + a - 1, 10)));
        }
        // H commutes with O.
        for (int h = 0; h < 3; h++) {
            for (int a = 1; a <= 7; a++) {
                relations.add(terms(new RelationTerm(1, h, 3 + a - 1),
                        new RelationTerm(-1, 3 + a - 1, h)));
            }
        }
        // H commutes with u.
        for (int h = 0; h < 3; h++) {
            relations.add(terms(new RelationTerm(1, h, 10), new RelationTerm(-1, 10, h)));
        }
        return relations;
    }

    private static List<RelationTerm> term(int coefficient, int... word) {
        List<RelationTerm> relation = new ArrayList<RelationTerm>();
        relation.add(new RelationTerm(coefficient, word));
        return relation;
    }

    private static List<RelationTerm> terms(RelationTerm... terms) {
        List<RelationTerm> relation = new ArrayList<RelationTerm>();
        Collections.addAll(relation, terms);
        return relation;
    }

    /** Signed octonion product: result[0] is the index 1..7, or -1 for the unit; result[1] is the sign. */
    private static int[] octonionProduct(int a, int b) {
        int index = productIndex(a, b);
        int sign = productSign(a, b);
        return new int[]{index == 0 ? -1 : index, sign};
    }

    // ------------------------------------------------------------------
    // Extension from B to A = C tensor B
    // ------------------------------------------------------------------

    private static RationalMatrix extendLinearly(RationalMatrix b) {
        Rational[][] matrix = new Rational[A_DIMENSION][A_DIMENSION];
        for (int r = 0; r < A_DIMENSION; r++) Arrays.fill(matrix[r], Rational.ZERO);
        for (int p = 0; p < B_DIMENSION; p++) {
            for (int q = 0; q < B_DIMENSION; q++) {
                Rational value = b.get(p, q);
                matrix[2 * p][2 * q] = value;
                matrix[2 * p + 1][2 * q + 1] = value;
            }
        }
        return new RationalMatrix(matrix);
    }

    private static RationalMatrix extendByImaginaryUnit(RationalMatrix b) {
        Rational[][] matrix = new Rational[A_DIMENSION][A_DIMENSION];
        for (int r = 0; r < A_DIMENSION; r++) Arrays.fill(matrix[r], Rational.ZERO);
        for (int p = 0; p < B_DIMENSION; p++) {
            for (int q = 0; q < B_DIMENSION; q++) {
                Rational value = b.get(p, q);
                matrix[2 * p + 1][2 * q] = value;
                matrix[2 * p][2 * q + 1] = value.negate();
            }
        }
        return new RationalMatrix(matrix);
    }

    private static boolean isDerivationOfA(RationalMatrix derivation) {
        for (int i = 0; i < A_DIMENSION; i++) {
            for (int j = 0; j < A_DIMENSION; j++) {
                int product = TwoTierAlgebra.productBasisIndex(i, j);
                int sign = TwoTierAlgebra.productBasisSign(i, j);
                // D(e_i e_j) = sign * D(e_product).
                Rational[] lhs = new Rational[A_DIMENSION];
                for (int r = 0; r < A_DIMENSION; r++) lhs[r] = derivation.get(r, product).multiply(Rational.of(sign));
                // (D e_i) e_j + e_i (D e_j).
                Rational[] rhs = new Rational[A_DIMENSION];
                Arrays.fill(rhs, Rational.ZERO);
                for (int k = 0; k < A_DIMENSION; k++) {
                    Rational left = derivation.get(k, i);
                    if (left.signum() != 0) {
                        int index = TwoTierAlgebra.productBasisIndex(k, j);
                        int s = TwoTierAlgebra.productBasisSign(k, j);
                        rhs[index] = rhs[index].add(left.multiply(Rational.of(s)));
                    }
                    Rational right = derivation.get(k, j);
                    if (right.signum() != 0) {
                        int index = TwoTierAlgebra.productBasisIndex(i, k);
                        int s = TwoTierAlgebra.productBasisSign(i, k);
                        rhs[index] = rhs[index].add(right.multiply(Rational.of(s)));
                    }
                }
                for (int r = 0; r < A_DIMENSION; r++) if (!lhs[r].equals(rhs[r])) return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------
    // Lie structure
    // ------------------------------------------------------------------

    private static final class StructureData {
        final Rational[][][] constants;
        final boolean bracketClosure;

        StructureData(Rational[][][] constants, boolean bracketClosure) {
            this.constants = constants;
            this.bracketClosure = bracketClosure;
        }
    }

    private static StructureData structureData(List<RationalMatrix> basis) {
        int k = basis.size();
        Rational[][][] constants = new Rational[k][k][k];
        // The trace form <X,Y> = trace(X^T Y) is non-degenerate on Der(A), so the
        // bracket coefficients are obtained by solving a 26 x 26 Gram system.
        Rational[][] gramValues = new Rational[k][k];
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) gramValues[a][b] = traceProduct(basis.get(a), basis.get(b));
        }
        RationalMatrix gramInverse = new RationalMatrix(gramValues).inverse();
        boolean closure = true;
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                if (a == b) {
                    for (int e = 0; e < k; e++) constants[a][b][e] = Rational.ZERO;
                    continue;
                }
                RationalMatrix bracket = commutator(basis.get(a), basis.get(b));
                Rational[] target = new Rational[k];
                for (int e = 0; e < k; e++) target[e] = traceProduct(bracket, basis.get(e));
                RationalVector coefficients = gramInverse.multiply(new RationalVector(target));
                for (int e = 0; e < k; e++) constants[a][b][e] = coefficients.get(e);
                // The trace form is positive definite, so the residual
                // bracket - sum f[a][b][e] T_e vanishes exactly when its
                // squared norm vanishes.  By Pythagoras that squared norm is
                // ||bracket||^2 - sum_e f[a][b][e] <bracket,T_e>.
                Rational projectedSquared = Rational.ZERO;
                for (int e = 0; e < k; e++) {
                    if (coefficients.get(e).signum() != 0 && target[e].signum() != 0) {
                        projectedSquared = projectedSquared.add(coefficients.get(e).multiply(target[e]));
                    }
                }
                if (!projectedSquared.equals(traceProduct(bracket, bracket))) closure = false;
            }
        }
        return new StructureData(constants, closure);
    }

    private static Rational traceProduct(RationalMatrix left, RationalMatrix right) {
        Rational sum = Rational.ZERO;
        for (int r = 0; r < A_DIMENSION; r++) {
            for (int c = 0; c < A_DIMENSION; c++) {
                if (left.get(r, c).signum() == 0 || right.get(r, c).signum() == 0) continue;
                sum = sum.add(left.get(r, c).multiply(right.get(r, c)));
            }
        }
        return sum;
    }

    /** Gram matrix {@code G_ab = tr(T_a^T T_b)} of the extracted basis. */
    private static RationalMatrix traceFormMatrix(List<RationalMatrix> basis) {
        int k = basis.size();
        Rational[][] values = new Rational[k][k];
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) values[a][b] = traceProduct(basis.get(a), basis.get(b));
        }
        return new RationalMatrix(values);
    }

    /**
     * Killing form {@code K_ab = sum_{c,d} f_{a c}^d f_{b d}^c} from the exact
     * structure constants.  This is computed, not assumed.
     */
    private static RationalMatrix killingForm(Rational[][][] constants) {
        int k = constants.length;
        Rational[][] values = new Rational[k][k];
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < k; c++) {
                    for (int d = 0; d < k; d++) {
                        Rational left = constants[a][c][d];
                        if (left.signum() == 0) continue;
                        Rational right = constants[b][d][c];
                        if (right.signum() == 0) continue;
                        sum = sum.add(left.multiply(right));
                    }
                }
                values[a][b] = sum;
            }
        }
        return new RationalMatrix(values);
    }

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return sparseAdd(sparseMultiply(left, right), sparseMultiply(right, left), Rational.ONE.negate());
    }

    /** Sparse matrix product for the 128 x 128 derivation matrices. */
    private static RationalMatrix sparseMultiply(RationalMatrix left, RationalMatrix right) {
        int n = A_DIMENSION;
        Rational[][] result = new Rational[n][n];
        for (int r = 0; r < n; r++) Arrays.fill(result[r], Rational.ZERO);
        for (int r = 0; r < n; r++) {
            for (int k = 0; k < n; k++) {
                Rational leftValue = left.get(r, k);
                if (leftValue.signum() == 0) continue;
                for (int c = 0; c < n; c++) {
                    Rational rightValue = right.get(k, c);
                    if (rightValue.signum() == 0) continue;
                    result[r][c] = result[r][c].add(leftValue.multiply(rightValue));
                }
            }
        }
        return new RationalMatrix(result);
    }

    private static RationalMatrix sparseAdd(RationalMatrix left, RationalMatrix right, Rational scale) {
        int n = A_DIMENSION;
        Rational[][] result = new Rational[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                Rational value = left.get(r, c);
                Rational other = right.get(r, c);
                result[r][c] = other.signum() == 0 ? value : value.add(other.multiply(scale));
            }
        }
        return new RationalMatrix(result);
    }

    private static boolean jacobiHolds(Rational[][][] constants) {
        int k = constants.length;
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                for (int c = 0; c < k; c++) {
                    Rational[] sum = new Rational[k];
                    Arrays.fill(sum, Rational.ZERO);
                    for (int e = 0; e < k; e++) {
                        if (constants[b][c][e].signum() != 0) {
                            for (int f = 0; f < k; f++) sum[f] = sum[f].add(constants[b][c][e].multiply(constants[a][e][f]));
                        }
                        if (constants[c][a][e].signum() != 0) {
                            for (int f = 0; f < k; f++) sum[f] = sum[f].add(constants[c][a][e].multiply(constants[b][e][f]));
                        }
                        if (constants[a][b][e].signum() != 0) {
                            for (int f = 0; f < k; f++) sum[f] = sum[f].add(constants[a][b][e].multiply(constants[c][e][f]));
                        }
                    }
                    for (int f = 0; f < k; f++) if (sum[f].signum() != 0) return false;
                }
            }
        }
        return true;
    }

    private static int centreDimension(Rational[][][] constants) {
        int k = constants.length;
        Rational[][] rows = new Rational[k * k][k];
        for (int b = 0; b < k; b++) {
            for (int e = 0; e < k; e++) {
                int row = b * k + e;
                for (int a = 0; a < k; a++) rows[row][a] = constants[a][b][e];
            }
        }
        return k - new RationalMatrix(rows).rank();
    }

    private static int derivedDimension(Rational[][][] constants) {
        int k = constants.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int a = 0; a < k; a++) {
            for (int b = a + 1; b < k; b++) {
                Rational[] row = new Rational[k];
                for (int e = 0; e < k; e++) row[e] = constants[a][b][e];
                rows.add(row);
            }
        }
        return new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }

    // ------------------------------------------------------------------
    // Constraint subspaces
    // ------------------------------------------------------------------

    private static int constrainedDimension(List<RationalMatrix> basis, List<RationalVector> constraints) {
        return constraintNullspace(basis, constraints).size();
    }

    /**
     * Solves for coefficients {@code c_a} such that {@code sum c_a basis_a}
     * satisfies every constraint.  The returned vectors live in the
     * {@code k}-dimensional coefficient space of the derivation basis.
     */
    private static List<RationalVector> constraintNullspace(
            List<RationalMatrix> basis, List<RationalVector> constraints) {
        int k = basis.size();
        int rows = constraints.size();
        Rational[][] system = new Rational[rows][k];
        for (int r = 0; r < rows; r++) {
            RationalVector constraint = constraints.get(r);
            for (int a = 0; a < k; a++) {
                Rational sum = Rational.ZERO;
                RationalMatrix matrix = basis.get(a);
                for (int i = 0; i < A_DIMENSION; i++) {
                    for (int j = 0; j < A_DIMENSION; j++) {
                        int index = i * A_DIMENSION + j;
                        if (constraint.get(index).signum() != 0 && matrix.get(i, j).signum() != 0) {
                            sum = sum.add(constraint.get(index).multiply(matrix.get(i, j)));
                        }
                    }
                }
                system[r][a] = sum;
            }
        }
        return new RationalMatrix(system).nullspace();
    }

    /**
     * Verifies the crossed-product grading directly on the structure constants:
     * {@code [g0,g0] <= g0}, {@code [g0,g1] <= g1}, {@code [g1,g1] <= g0}.
     */
    private static boolean gradingRespected(Rational[][][] constants,
            List<RationalVector> even, List<RationalVector> odd) {
        return bracketSubspaceIn(constants, even, even, even)
                && bracketSubspaceIn(constants, even, odd, odd)
                && bracketSubspaceIn(constants, odd, odd, even);
    }

    private static boolean bracketSubspaceIn(Rational[][][] constants,
            List<RationalVector> left, List<RationalVector> right, List<RationalVector> target) {
        int k = constants.length;
        int targetRank = rankOf(target);
        for (RationalVector x : left) {
            for (RationalVector y : right) {
                Rational[] bracket = new Rational[k];
                Arrays.fill(bracket, Rational.ZERO);
                for (int a = 0; a < k; a++) {
                    if (x.get(a).signum() == 0) continue;
                    for (int b = 0; b < k; b++) {
                        if (y.get(b).signum() == 0) continue;
                        Rational product = x.get(a).multiply(y.get(b));
                        if (product.signum() == 0) continue;
                        for (int e = 0; e < k; e++) {
                            if (constants[a][b][e].signum() != 0) {
                                bracket[e] = bracket[e].add(product.multiply(constants[a][b][e]));
                            }
                        }
                    }
                }
                if (!liesIn(target, bracket, targetRank)) return false;
            }
        }
        return true;
    }

    private static int rankOf(List<RationalVector> vectors) {
        Rational[][] rows = new Rational[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) {
            RationalVector vector = vectors.get(i);
            Rational[] row = new Rational[vector.dimension()];
            for (int j = 0; j < row.length; j++) row[j] = vector.get(j);
            rows[i] = row;
        }
        return new RationalMatrix(rows).rank();
    }

    private static boolean liesIn(List<RationalVector> span, Rational[] vector, int spanRank) {
        Rational[][] rows = new Rational[span.size() + 1][];
        for (int i = 0; i < span.size(); i++) {
            RationalVector basisVector = span.get(i);
            Rational[] row = new Rational[basisVector.dimension()];
            for (int j = 0; j < row.length; j++) row[j] = basisVector.get(j);
            rows[i] = row;
        }
        rows[span.size()] = vector;
        return new RationalMatrix(rows).rank() == spanRank;
    }

    private static List<RationalVector> uAnnihilationConstraints() {
        // Generator 10 is u; its rational basis index is 64.
        return columnZeroConstraints(64);
    }

    private static List<RationalVector> columnZeroConstraints(int basisIndex) {
        List<RationalVector> constraints = new ArrayList<RationalVector>();
        for (int r = 0; r < A_DIMENSION; r++) {
            Rational[] row = new Rational[A_DIMENSION * A_DIMENSION];
            Arrays.fill(row, Rational.ZERO);
            row[r * A_DIMENSION + basisIndex] = Rational.ONE;
            constraints.add(new RationalVector(row));
        }
        return constraints;
    }

    private static List<RationalVector> gradingPreservingConstraints() {
        List<RationalVector> constraints = new ArrayList<RationalVector>();
        // Even basis indices are < 64; odd are >= 64.
        for (int even = 0; even < 64; even++) {
            for (int odd = 64; odd < A_DIMENSION; odd++) {
                constraints.add(matrixEntryConstraint(odd, even));
                constraints.add(matrixEntryConstraint(even, odd));
            }
        }
        return constraints;
    }

    private static List<RationalVector> gradingReversingConstraints() {
        List<RationalVector> constraints = new ArrayList<RationalVector>();
        for (int even = 0; even < 64; even++) {
            for (int even2 = 0; even2 < 64; even2++) {
                constraints.add(matrixEntryConstraint(even, even2));
            }
        }
        for (int odd = 64; odd < A_DIMENSION; odd++) {
            for (int odd2 = 64; odd2 < A_DIMENSION; odd2++) {
                constraints.add(matrixEntryConstraint(odd, odd2));
            }
        }
        return constraints;
    }

    private static List<RationalVector> octonionPreservingConstraints() {
        // The octonion factor O sits in B with rational indices 0,1,2,3,4,5,6,7.
        List<RationalVector> constraints = new ArrayList<RationalVector>();
        boolean[] octonion = new boolean[A_DIMENSION];
        for (int o = 0; o < 8; o++) octonion[o] = true;
        for (int generator = 3; generator <= 9; generator++) {
            int basis = GENERATOR_BASIS[generator];
            for (int target = 0; target < A_DIMENSION; target++) {
                if (!octonion[target]) constraints.add(matrixEntryConstraint(target, basis));
            }
        }
        return constraints;
    }

    private static List<RationalVector> octonionKillingConstraints() {
        List<RationalVector> constraints = new ArrayList<RationalVector>();
        for (int generator = 3; generator <= 9; generator++) {
            int basis = GENERATOR_BASIS[generator];
            for (int target = 0; target < A_DIMENSION; target++) {
                if (target >= 8) constraints.add(matrixEntryConstraint(target, basis));
            }
        }
        return constraints;
    }

    private static List<RationalVector> octonionPreservingAndFixingColourConstraints() {
        List<RationalVector> constraints = new ArrayList<RationalVector>(octonionPreservingConstraints());
        // Enforce su(3) invariance on the 6-plane (orthogonal complement of e4).
        // The 6-plane is spanned by indices {1, 2, 3, 5, 6, 7}.
        int[] sixPlane = {1, 2, 3, 5, 6, 7};
        for (int i : sixPlane) {
            for (int target = 0; target < A_DIMENSION; target++) {
                boolean isSixPlane = false;
                for (int p : sixPlane) if (target == p) isSixPlane = true;
                // Ensure the derivation maps the 6-plane to itself.
                // We exclude index 8 as it is the fixed e4 unit.
                if (!isSixPlane && target != 8) {
                    constraints.add(matrixEntryConstraint(target, i));
                }
            }
        }
        // Fix the distinguished unit imaginary octonion l = e4, rational index 8.
        for (int target = 0; target < A_DIMENSION; target++) {
            constraints.add(matrixEntryConstraint(target, 8));
        }
        return constraints;
    }

    private static RationalVector matrixEntryConstraint(int row, int column) {
        Rational[] values = new Rational[A_DIMENSION * A_DIMENSION];
        Arrays.fill(values, Rational.ZERO);
        values[row * A_DIMENSION + column] = Rational.ONE;
        return new RationalVector(values);
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        FullTwoTierDerivationAlgebra model = model();
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("Der(A) = " + model.dimension());
        System.out.println("factor-wise = " + model.factorWiseDimension());
        System.out.println("mixed = " + model.mixedDimension());
        System.out.println("D(u)=0 = " + model.annihilatingUDimension());
        System.out.println("grading preserving = " + model.gradingPreservingDimension());
        System.out.println("grading reversing = " + model.gradingReversingDimension());
        System.out.println("centre = " + model.centreDimension());
        System.out.println("derived = " + model.derivedDimension());
        System.out.println("trace form rank = " + model.traceFormRank());
        System.out.println("Killing form rank = " + model.killingFormRank());
        System.out.println("Jacobi = " + model.jacobiSatisfied());
        System.out.println("every basis matrix is a derivation = " + model.everyBasisMatrixIsADerivation());
        System.out.println("O-preserving = " + model.octonionPreservingDimension());
        System.out.println("restriction image = " + model.octonionRestrictionImageDimension());
        System.out.println("restriction kernel = " + model.octonionRestrictionKernelDimension());
        System.out.println("colour extension = " + model.colourExtensionDimension());
        System.out.println("contains full colour su(3) = " + model.containsFullColourSu3());
        System.out.println("inherited colour status = " + model.inheritedColourExtensionStatus());
        System.out.println("alternative abstract su(3) status = " + model.alternativeAbstractSu3Status());
        System.out.println("grading respected = " + model.gradingIsRespected());
        System.out.println("bracket closure verified = " + model.bracketClosureVerified());
        System.out.println("full SM gauge status = " + model.fullStandardModelGaugeStatus());
        System.out.println("elapsed ms = " + elapsed);
    }
}
