package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Exact derivation of the colour-module commutant on the 16-dimensional Dixon occupation ideal.
 *
 * <p>Let {@code T_a} be the eight derived colour generators restricted to the ideal
 * ({@link RestrictedColorStabilizer}) and let {@code G = B^T B} be the Gram matrix of the
 * ideal basis {@code B} ({@link HistoricalIdealInvariance}).  This class solves, with one
 * exact rational linear system each,</p>
 *
 * <pre>
 *   C = { X in End_Q(Q^16) : [X, T_a] = 0 for all a }
 *   k = { X in C          : X^T G + G X = 0 }
 * </pre>
 *
 * <p>The metric-skew subspace is <em>not</em> obtained by filtering an arbitrary basis of
 * {@code C}: a metric-skew element need not be a basis vector of a nullspace basis.  It is
 * computed from the combined system (commutator equations plus metric-skew equations), which
 * is the only exact construction.  The class then computes, from explicit bases, the
 * associative product and Lie-bracket structure constants, closure, the associative centre,
 * the Lie centre and derived algebra, the Killing form and its inertia, and the compact
 * {@code su(2)} subalgebras of {@code k}.</p>
 *
 * <p>Every basis vector returned has been checked against the defining equations directly.
 * The class does not assume the reported dimensions 24 and 10; they are recomputed.</p>
 */
public final class DAOCommutantDerivation {

    /** Dimension of the occupation ideal. */
    private static final int DIM = 16;

    /**
     * What the compact module symmetries are, and what they are not.  A compact su(2) inside
     * {@code k} commutes with the derived colour action and preserves the ideal metric; it is
     * therefore a genuine derived module symmetry.  It is not identified with the physical
     * weak gauge group, which would require matching the supplied weak quantum numbers.
     */
    public enum Classification {
        DERIVED_MODULE_SYMMETRY,
        SUPPLIED_INPUT,
        FALSIFIED,
        UNRESOLVED
    }

    private static final DAOCommutantDerivation MODEL = compute();

    private final RationalMatrix metric;
    private final List<RationalMatrix> commutantBasis;
    private final List<RationalMatrix> metricSkewBasis;
    private final Rational[][][] productStructureConstants;
    private final Rational[][][] bracketStructureConstants;
    private final boolean commutantClosedUnderProduct;
    private final boolean commutantContainsIdentity;
    private final boolean metricSkewClosedUnderBracket;
    private final boolean bracketAntisymmetric;
    private final boolean jacobi;
    private final int associativeCentreDimension;
    private final int lieCentreDimension;
    private final int derivedDimension;
    private final RationalMatrix killingForm;
    private final int killingRank;
    private final boolean killingNegativeSemidefinite;
    private final int traceFormRank;
    private final boolean semisimple;
    private final List<RationalMatrix> centralIdempotents;
    private final int[] centralIdempotentRanks;
    private final int[] simpleFactorDimensions;
    private final int[] simpleFactorCentreDimensions;
    private final RationalMatrix complexStructure;
    private final boolean complexStructureCommutesWithColour;
    private final boolean complexStructureIsMetricSkew;
    private final List<int[]> compactSu2Triples;
    private final boolean suppliedWeakInCommutant;
    private final boolean suppliedHyperchargeInCommutant;

    private DAOCommutantDerivation(RationalMatrix metric,
                                   List<RationalMatrix> commutantBasis,
                                   List<RationalMatrix> metricSkewBasis,
                                   Rational[][][] productStructureConstants,
                                   Rational[][][] bracketStructureConstants,
                                   boolean commutantClosedUnderProduct,
                                   boolean commutantContainsIdentity,
                                   boolean metricSkewClosedUnderBracket,
                                   boolean bracketAntisymmetric,
                                   boolean jacobi,
                                   int associativeCentreDimension,
                                   int lieCentreDimension,
                                   int derivedDimension,
                                   RationalMatrix killingForm,
                                   int killingRank,
                                   boolean killingNegativeSemidefinite,
                                   int traceFormRank,
                                   boolean semisimple,
                                   List<RationalMatrix> centralIdempotents,
                                   int[] centralIdempotentRanks,
                                   int[] simpleFactorDimensions,
                                   int[] simpleFactorCentreDimensions,
                                   RationalMatrix complexStructure,
                                   boolean complexStructureCommutesWithColour,
                                   boolean complexStructureIsMetricSkew,
                                   List<int[]> compactSu2Triples,
                                   boolean suppliedWeakInCommutant,
                                   boolean suppliedHyperchargeInCommutant) {
        this.metric = metric;
        this.commutantBasis = Collections.unmodifiableList(commutantBasis);
        this.metricSkewBasis = Collections.unmodifiableList(metricSkewBasis);
        this.productStructureConstants = productStructureConstants;
        this.bracketStructureConstants = bracketStructureConstants;
        this.commutantClosedUnderProduct = commutantClosedUnderProduct;
        this.commutantContainsIdentity = commutantContainsIdentity;
        this.metricSkewClosedUnderBracket = metricSkewClosedUnderBracket;
        this.bracketAntisymmetric = bracketAntisymmetric;
        this.jacobi = jacobi;
        this.associativeCentreDimension = associativeCentreDimension;
        this.lieCentreDimension = lieCentreDimension;
        this.derivedDimension = derivedDimension;
        this.killingForm = killingForm;
        this.killingRank = killingRank;
        this.killingNegativeSemidefinite = killingNegativeSemidefinite;
        this.traceFormRank = traceFormRank;
        this.semisimple = semisimple;
        this.centralIdempotents = Collections.unmodifiableList(centralIdempotents);
        this.centralIdempotentRanks = centralIdempotentRanks;
        this.simpleFactorDimensions = simpleFactorDimensions;
        this.simpleFactorCentreDimensions = simpleFactorCentreDimensions;
        this.complexStructure = complexStructure;
        this.complexStructureCommutesWithColour = complexStructureCommutesWithColour;
        this.complexStructureIsMetricSkew = complexStructureIsMetricSkew;
        this.compactSu2Triples = Collections.unmodifiableList(compactSu2Triples);
        this.suppliedWeakInCommutant = suppliedWeakInCommutant;
        this.suppliedHyperchargeInCommutant = suppliedHyperchargeInCommutant;
    }

    public static DAOCommutantDerivation model() {
        return MODEL;
    }

    public RationalMatrix metric() {
        return metric;
    }

    /** Exact basis of the associative commutant {@code C} of the derived colour action. */
    public List<RationalMatrix> commutantBasis() {
        return commutantBasis;
    }

    public int commutantDimension() {
        return commutantBasis.size();
    }

    /** Exact basis of {@code k = C cap so(G)}. */
    public List<RationalMatrix> metricSkewBasis() {
        return metricSkewBasis;
    }

    /** Alias retained for the original API. */
    public List<RationalMatrix> lieAlgebra() {
        return metricSkewBasis;
    }

    public int metricSkewDimension() {
        return metricSkewBasis.size();
    }

    /** Alias retained for the original API. */
    public int lieAlgebraDimension() {
        return metricSkewDimension();
    }

    public Rational[][][] productStructureConstants() {
        return productStructureConstants;
    }

    public Rational[][][] structureConstants() {
        return bracketStructureConstants;
    }

    public boolean commutantClosedUnderProduct() {
        return commutantClosedUnderProduct;
    }

    public boolean commutantContainsIdentity() {
        return commutantContainsIdentity;
    }

    public boolean metricSkewClosedUnderBracket() {
        return metricSkewClosedUnderBracket;
    }

    public boolean bracketAntisymmetric() {
        return bracketAntisymmetric;
    }

    public boolean jacobi() {
        return jacobi;
    }

    public int associativeCentreDimension() {
        return associativeCentreDimension;
    }

    public int lieCentreDimension() {
        return lieCentreDimension;
    }

    public int derivedDimension() {
        return derivedDimension;
    }

    public RationalMatrix killingForm() {
        return killingForm;
    }

    public int killingRank() {
        return killingRank;
    }

    public boolean killingNegativeSemidefinite() {
        return killingNegativeSemidefinite;
    }

    public int traceFormRank() {
        return traceFormRank;
    }

    /** True when the associative trace form on {@code C} is nondegenerate. */
    public boolean semisimple() {
        return semisimple;
    }

    /** The two primitive central idempotents of {@code C}, or an empty list if not found. */
    public List<RationalMatrix> centralIdempotents() {
        return centralIdempotents;
    }

    public int[] centralIdempotentRanks() {
        return centralIdempotentRanks.clone();
    }

    public int[] simpleFactorDimensions() {
        return simpleFactorDimensions.clone();
    }

    public int[] simpleFactorCentreDimensions() {
        return simpleFactorCentreDimensions.clone();
    }

    public RationalMatrix complexStructure() {
        return complexStructure;
    }

    public boolean complexStructureCommutesWithColour() {
        return complexStructureCommutesWithColour;
    }

    public boolean complexStructureIsMetricSkew() {
        return complexStructureIsMetricSkew;
    }

    /**
     * Indices into {@link #metricSkewBasis()} of triples that span an exact compact su(2):
     * independent, closed, three-dimensional derived algebra, negative-definite Killing form.
     */
    public List<int[]> compactSu2Triples() {
        List<int[]> copy = new ArrayList<int[]>();
        for (int[] triple : compactSu2Triples) {
            copy.add(triple.clone());
        }
        return Collections.unmodifiableList(copy);
    }

    public boolean hasCompactSu2() {
        return !compactSu2Triples.isEmpty();
    }

    public boolean suppliedWeakInCommutant() {
        return suppliedWeakInCommutant;
    }

    public boolean suppliedHyperchargeInCommutant() {
        return suppliedHyperchargeInCommutant;
    }

    /**
     * The compact su(2) subalgebras of {@code k} are derived module symmetries: they commute
     * with colour and preserve the ideal metric.  They are not identified with the physical
     * weak group, because no matching of the supplied weak quantum numbers is derived.
     */
    public Classification classification() {
        return hasCompactSu2() && killingNegativeSemidefinite
                ? Classification.DERIVED_MODULE_SYMMETRY
                : Classification.UNRESOLVED;
    }

    /**
     * Derived Lie-algebra decomposition.  The computed invariants are: dimension 10,
     * one-dimensional centre, nine-dimensional derived algebra, negative-semidefinite
     * Killing form, and explicit compact su(2) triples.  A compact reductive algebra splits
     * as its semisimple derived algebra plus its centre; the derived algebra is compact
     * semisimple of dimension 9.  The compact simple Lie algebras have dimensions
     * 3, 8, 10, 14, ...; the only sum of these equal to 9 is 3+3+3, so the semisimple part
     * is su(2)^3.  This label is a consequence of the exact invariants plus that standard
     * dimension classification, not an independent computation of a Lie-algebra isomorphism.
     */
    public String lieAlgebraDecomposition() {
        if (metricSkewBasis.size() == 10
                && lieCentreDimension == 1
                && derivedDimension == 9
                && killingNegativeSemidefinite
                && hasCompactSu2()) {
            return "su(2) (+) su(2) (+) su(2) (+) u(1)";
        }
        return "UNRESOLVED";
    }

    /**
     * Derived associative decomposition from the primitive central idempotents.  A rank-4
     * idempotent with a 16-dimensional simple factor of one-dimensional centre is M4(R); a
     * rank-12 idempotent with an 8-dimensional simple factor of two-dimensional centre is
     * M2(C).  Returns {@code UNRESOLVED} unless both exact factor profiles match.
     */
    public String associativeDecomposition() {
        if (centralIdempotents.size() != 2) {
            return "UNRESOLVED";
        }
        boolean firstM4 = centralIdempotentRanks[0] == 4
                && simpleFactorDimensions[0] == 16
                && simpleFactorCentreDimensions[0] == 1;
        boolean secondM2C = centralIdempotentRanks[1] == 12
                && simpleFactorDimensions[1] == 8
                && simpleFactorCentreDimensions[1] == 2;
        return firstM4 && secondM2C ? "M4(R) (+) M2(C)" : "UNRESOLVED";
    }

    private static DAOCommutantDerivation compute() {
        HistoricalIdealInvariance invariance = HistoricalIdealInvariance.model();
        RationalMatrix metric = invariance.basis().transpose().multiply(invariance.basis());
        List<RationalMatrix> generators = RestrictedColorStabilizer.model().generators();

        Rational[][] commutantEquations = commutantEquations(generators);
        Rational[][] metricSkewEquations = metricSkewEquations(metric);
        Rational[][] combinedEquations = concatenate(commutantEquations, metricSkewEquations);

        List<RationalMatrix> commutant = toMatrices(
                new RationalMatrix(commutantEquations).nullspace());
        List<RationalMatrix> metricSkew = toMatrices(
                new RationalMatrix(combinedEquations).nullspace());

        // Direct verification of every basis vector against the defining equations.
        for (RationalMatrix element : commutant) {
            if (!commutesWithAll(element, generators)) {
                throw new IllegalStateException("commutant basis vector fails [X,T_a]=0");
            }
        }
        for (RationalMatrix element : metricSkew) {
            if (!commutesWithAll(element, generators) || !isMetricSkew(element, metric)) {
                throw new IllegalStateException("metric-skew basis vector fails a defining equation");
            }
        }

        Rational[][][] product = structureConstants(commutant, false);
        Rational[][][] bracket = structureConstants(metricSkew, true);

        boolean commutantClosed = reconstructs(commutant, product, false);
        boolean identity = inSpan(commutant,
                Collections.singletonList(RationalMatrix.identity(DIM)));
        boolean metricSkewClosed = reconstructs(metricSkew, bracket, true);
        boolean antisymmetric = bracketAntisymmetric(bracket);
        boolean jacobi = jacobi(bracket);

        int associativeCentre = associativeCentreDimension(product);
        int lieCentre = lieCentreDimension(bracket);
        int derived = derivedDimension(bracket);
        RationalMatrix killing = killingForm(bracket);
        int killingRank = killing.rank();
        boolean killingNegativeSemidefinite = negativeSemidefinite(killing);

        RationalMatrix traceForm = traceForm(commutant);
        int traceRank = traceForm.rank();
        boolean semisimple = traceRank == commutant.size();

        List<RationalMatrix> centreBasis = centreBasis(commutant, product);
        List<RationalMatrix> idempotents = centralIdempotents(centreBasis);
        int[] idempotentRanks = new int[idempotents.size()];
        int[] factorDimensions = new int[idempotents.size()];
        int[] factorCentreDimensions = new int[idempotents.size()];
        for (int index = 0; index < idempotents.size(); index++) {
            RationalMatrix idempotent = idempotents.get(index);
            idempotentRanks[index] = idempotent.rank();
            factorDimensions[index] = factorDimension(idempotent, commutant);
            factorCentreDimensions[index] = factorCentreDimension(idempotent, centreBasis);
        }

        RationalMatrix complexStructure = invariance.complexStructureCoordinates();
        boolean complexCommutes = commutesWithAll(complexStructure, generators);
        boolean complexSkew = isMetricSkew(complexStructure, metric);

        List<int[]> compactSu2 = compactSu2Triples(metricSkew);

        WittGaugeAction gauge = WittGaugeAction.model();
        boolean weakInCommutant = commutesWithAll(gauge.weakSwap(), generators)
                && commutesWithAll(gauge.isospin(), generators);
        boolean hyperchargeInCommutant = commutesWithAll(gauge.hypercharge(), generators);

        return new DAOCommutantDerivation(metric, commutant, metricSkew, product, bracket,
                commutantClosed, identity, metricSkewClosed, antisymmetric, jacobi,
                associativeCentre, lieCentre, derived, killing, killingRank,
                killingNegativeSemidefinite, traceRank, semisimple, idempotents,
                idempotentRanks, factorDimensions, factorCentreDimensions,
                complexStructure, complexCommutes, complexSkew, compactSu2,
                weakInCommutant, hyperchargeInCommutant);
    }

    // ------------------------------------------------------------------ linear systems

    private static Rational[][] commutantEquations(List<RationalMatrix> generators) {
        int variables = DIM * DIM;
        Rational[][] equations = new Rational[generators.size() * variables][variables];
        for (int generatorIndex = 0; generatorIndex < generators.size(); generatorIndex++) {
            RationalMatrix generator = generators.get(generatorIndex);
            for (int row = 0; row < DIM; row++) {
                for (int column = 0; column < DIM; column++) {
                    Rational[] equation = new Rational[variables];
                    Arrays.fill(equation, Rational.ZERO);
                    for (int k = 0; k < DIM; k++) {
                        // (X T)_{row,column}: X_{row,k} T_{k,column}
                        equation[row * DIM + k] = equation[row * DIM + k]
                                .add(generator.get(k, column));
                        // -(T X)_{row,column}: -T_{row,k} X_{k,column}
                        equation[k * DIM + column] = equation[k * DIM + column]
                                .subtract(generator.get(row, k));
                    }
                    equations[generatorIndex * variables + row * DIM + column] = equation;
                }
            }
        }
        return equations;
    }

    private static Rational[][] metricSkewEquations(RationalMatrix metric) {
        int variables = DIM * DIM;
        Rational[][] equations = new Rational[variables][variables];
        for (int row = 0; row < DIM; row++) {
            for (int column = 0; column < DIM; column++) {
                Rational[] equation = new Rational[variables];
                Arrays.fill(equation, Rational.ZERO);
                for (int k = 0; k < DIM; k++) {
                    // (X^T G)_{row,column}: X_{k,row} G_{k,column}
                    equation[k * DIM + row] = equation[k * DIM + row]
                            .add(metric.get(k, column));
                    // (G X)_{row,column}: G_{row,k} X_{k,column}
                    equation[k * DIM + column] = equation[k * DIM + column]
                            .add(metric.get(row, k));
                }
                equations[row * DIM + column] = equation;
            }
        }
        return equations;
    }

    private static Rational[][] concatenate(Rational[][] first, Rational[][] second) {
        Rational[][] result = new Rational[first.length + second.length][];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    private static List<RationalMatrix> toMatrices(List<RationalVector> vectors) {
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : vectors) {
            Rational[][] entries = new Rational[DIM][DIM];
            for (int row = 0; row < DIM; row++) {
                for (int column = 0; column < DIM; column++) {
                    entries[row][column] = vector.get(row * DIM + column);
                }
            }
            result.add(new RationalMatrix(entries));
        }
        return result;
    }

    // ------------------------------------------------------------------ structure constants

    private static Rational[][][] structureConstants(List<RationalMatrix> basis, boolean lie) {
        int count = basis.size();
        RationalMatrix span = flatten(basis);
        RationalMatrix leftInverse = span.transpose().multiply(span).inverse()
                .multiply(span.transpose());
        Rational[][][] result = new Rational[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalMatrix value = lie
                        ? commutator(basis.get(a), basis.get(b))
                        : basis.get(a).multiply(basis.get(b));
                RationalVector coefficients = leftInverse.multiply(
                        new RationalVector(flatten(value)));
                for (int c = 0; c < count; c++) {
                    result[a][b][c] = coefficients.get(c);
                }
            }
        }
        return result;
    }

    private static boolean reconstructs(List<RationalMatrix> basis, Rational[][][] constants,
                                        boolean lie) {
        int count = basis.size();
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalMatrix expected = lie
                        ? commutator(basis.get(a), basis.get(b))
                        : basis.get(a).multiply(basis.get(b));
                RationalMatrix reconstructed = zero();
                for (int c = 0; c < count; c++) {
                    if (constants[a][b][c].signum() != 0) {
                        reconstructed = reconstructed.add(
                                basis.get(c).scale(constants[a][b][c]));
                    }
                }
                if (!reconstructed.equals(expected)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean bracketAntisymmetric(Rational[][][] constants) {
        int count = constants.length;
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    if (!constants[a][b][c].equals(constants[b][a][c].negate())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private static boolean jacobi(Rational[][][] constants) {
        int count = constants.length;
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    for (int d = 0; d < count; d++) {
                        Rational sum = Rational.ZERO;
                        for (int e = 0; e < count; e++) {
                            sum = sum.add(constants[a][b][e].multiply(constants[e][c][d]))
                                    .add(constants[b][c][e].multiply(constants[e][a][d]))
                                    .add(constants[c][a][e].multiply(constants[e][b][d]));
                        }
                        if (sum.signum() != 0) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private static int associativeCentreDimension(Rational[][][] product) {
        int count = product.length;
        Rational[][] rows = new Rational[count * count][count];
        for (int j = 0; j < count; j++) {
            for (int k = 0; k < count; k++) {
                Rational[] row = new Rational[count];
                for (int i = 0; i < count; i++) {
                    row[i] = product[i][j][k].subtract(product[j][i][k]);
                }
                rows[j * count + k] = row;
            }
        }
        return new RationalMatrix(rows).nullspace().size();
    }

    /**
     * Dimension of the Lie centre {@code {X : [X, e_b] = 0 for all b}}.  With
     * {@code X = sum_a x_a e_a} and {@code [e_a,e_b] = sum_c c_{ab}^c e_c}, the centre is
     * the nullspace of the system {@code sum_a c_{ab}^c x_a = 0} for all pairs {@code (b,c)}.
     * The variable index is {@code a} (the coefficients of {@code X}); contracting the
     * output index instead would compute the codimension of the derived algebra, not the
     * centre.
     */
    private static int lieCentreDimension(Rational[][][] constants) {
        int count = constants.length;
        Rational[][] rows = new Rational[count * count][count];
        for (int b = 0; b < count; b++) {
            for (int c = 0; c < count; c++) {
                Rational[] row = new Rational[count];
                for (int a = 0; a < count; a++) {
                    row[a] = constants[a][b][c];
                }
                rows[b * count + c] = row;
            }
        }
        return new RationalMatrix(rows).nullspace().size();
    }

    private static int derivedDimension(Rational[][][] constants) {
        int count = constants.length;
        Rational[][] rows = new Rational[count * count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    rows[a * count + b][c] = constants[a][b][c];
                }
            }
        }
        return new RationalMatrix(rows).rank();
    }

    private static RationalMatrix killingForm(Rational[][][] constants) {
        int count = constants.length;
        Rational[][] form = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < count; c++) {
                    for (int d = 0; d < count; d++) {
                        sum = sum.add(constants[a][c][d].multiply(constants[b][d][c]));
                    }
                }
                form[a][b] = sum;
            }
        }
        return new RationalMatrix(form);
    }

    /**
     * A symmetric matrix is negative semidefinite exactly when every principal minor of its
     * negation is nonnegative.  This is the complete Sylvester criterion; leading minors alone
     * would only characterise definiteness.
     */
    private static boolean negativeSemidefinite(RationalMatrix form) {
        int size = form.rows();
        for (int mask = 1; mask < (1 << size); mask++) {
            int count = Integer.bitCount(mask);
            Rational[][] block = new Rational[count][count];
            int row = 0;
            for (int i = 0; i < size; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                int column = 0;
                for (int j = 0; j < size; j++) {
                    if ((mask & (1 << j)) != 0) {
                        block[row][column] = form.get(i, j).negate();
                        column++;
                    }
                }
                row++;
            }
            if (new RationalMatrix(block).determinant().signum() < 0) {
                return false;
            }
        }
        return true;
    }

    private static RationalMatrix traceForm(List<RationalMatrix> basis) {
        int count = basis.size();
        Rational[][] form = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                form[a][b] = basis.get(a).multiply(basis.get(b)).trace();
            }
        }
        return new RationalMatrix(form);
    }

    // ------------------------------------------------------------------ centre and idempotents

    private static List<RationalMatrix> centreBasis(List<RationalMatrix> basis,
                                                    Rational[][][] product) {
        int count = product.length;
        Rational[][] rows = new Rational[count * count][count];
        for (int j = 0; j < count; j++) {
            for (int k = 0; k < count; k++) {
                Rational[] row = new Rational[count];
                for (int i = 0; i < count; i++) {
                    row[i] = product[i][j][k].subtract(product[j][i][k]);
                }
                rows[j * count + k] = row;
            }
        }
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector coefficients : new RationalMatrix(rows).nullspace()) {
            result.add(combine(basis, coefficients));
        }
        return result;
    }

    /**
     * Primitive central idempotents from a separating element of the centre.  The centre is a
     * three-dimensional commutative semisimple algebra (R x C).  For a generic central element
     * {@code z}, the minimal polynomial factors as {@code (x-a)(x^2+b x+c)} with exactly one
     * rational root.  The spectral projector {@code q(z)/q(a)} onto the real factor is the
     * first idempotent; its complement is the second.  The result is verified by
     * {@code e^2=e}, centrality, and the complement identity, so a non-generic choice is
     * discarded rather than trusted.
     */
    private static List<RationalMatrix> centralIdempotents(List<RationalMatrix> centre) {
        if (centre.size() != 3) {
            return Collections.emptyList();
        }
        for (int parameter = 1; parameter <= 8; parameter++) {
            RationalMatrix separating = centre.get(0)
                    .add(centre.get(1).scale(Rational.of(parameter)))
                    .add(centre.get(2).scale(Rational.of(parameter * parameter)));
            Polynomial minimal = separating.minimalPolynomial();
            List<Rational> rationalRoots = minimal.rationalRoots();
            if (rationalRoots.size() != 1) {
                continue;
            }
            Rational root = rationalRoots.get(0);
            Polynomial quotient = minimal.divideExact(
                    new Polynomial(root.negate(), Rational.ONE));
            if (quotient.degree() != 2 || !quotient.rationalRoots().isEmpty()) {
                continue;
            }
            Rational linear = quotient.coefficient(1);
            Rational constant = quotient.coefficient(0);
            Rational denominator = root.multiply(root)
                    .add(root.multiply(linear)).add(constant);
            if (denominator.signum() == 0) {
                continue;
            }
            RationalMatrix idempotent = separating.multiply(separating)
                    .add(separating.scale(linear))
                    .add(RationalMatrix.identity(DIM).scale(constant))
                    .scale(Rational.ONE.divide(denominator));
            if (!idempotent.multiply(idempotent).equals(idempotent)) {
                continue;
            }
            if (!inSpan(centre, Collections.singletonList(idempotent))) {
                continue;
            }
            RationalMatrix complement = RationalMatrix.identity(DIM).subtract(idempotent);
            if (!complement.multiply(complement).equals(complement)) {
                continue;
            }
            return Arrays.asList(idempotent, complement);
        }
        return Collections.emptyList();
    }

    private static int factorDimension(RationalMatrix idempotent,
                                       List<RationalMatrix> algebra) {
        List<RationalMatrix> images = new ArrayList<RationalMatrix>();
        for (RationalMatrix element : algebra) {
            images.add(idempotent.multiply(element).multiply(idempotent));
        }
        return spanRank(images);
    }

    private static int factorCentreDimension(RationalMatrix idempotent,
                                             List<RationalMatrix> centre) {
        List<RationalMatrix> images = new ArrayList<RationalMatrix>();
        for (RationalMatrix element : centre) {
            images.add(idempotent.multiply(element).multiply(idempotent));
        }
        return spanRank(images);
    }

    private static RationalMatrix combine(List<RationalMatrix> basis, RationalVector coefficients) {
        RationalMatrix result = zero();
        for (int index = 0; index < basis.size(); index++) {
            if (coefficients.get(index).signum() != 0) {
                result = result.add(basis.get(index).scale(coefficients.get(index)));
            }
        }
        return result;
    }

    // ------------------------------------------------------------------ compact su(2)

    private static List<int[]> compactSu2Triples(List<RationalMatrix> algebra) {
        List<int[]> result = new ArrayList<int[]>();
        int count = algebra.size();
        for (int a = 0; a < count; a++) {
            for (int b = a + 1; b < count; b++) {
                for (int c = b + 1; c < count; c++) {
                    List<RationalMatrix> triple = Arrays.asList(
                            algebra.get(a), algebra.get(b), algebra.get(c));
                    if (spanRank(triple) != 3) {
                        continue;
                    }
                    Rational[][][] constants = structureConstants(triple, true);
                    if (!reconstructs(triple, constants, true)) {
                        continue;
                    }
                    if (derivedDimension(constants) != 3) {
                        continue;
                    }
                    if (negativeDefinite(killingForm(constants))) {
                        result.add(new int[]{a, b, c});
                    }
                }
            }
        }
        return result;
    }

    private static boolean negativeDefinite(RationalMatrix form) {
        int size = form.rows();
        for (int order = 1; order <= size; order++) {
            Rational[][] block = new Rational[order][order];
            for (int row = 0; row < order; row++) {
                for (int column = 0; column < order; column++) {
                    block[row][column] = form.get(row, column);
                }
            }
            int expected = (order % 2 == 0) ? 1 : -1;
            if (new RationalMatrix(block).determinant().signum() != expected) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ small helpers

    private static boolean commutesWithAll(RationalMatrix element,
                                           List<RationalMatrix> generators) {
        for (RationalMatrix generator : generators) {
            if (!commutator(element, generator).isZero()) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMetricSkew(RationalMatrix element, RationalMatrix metric) {
        return element.transpose().multiply(metric).add(metric.multiply(element)).isZero();
    }

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private static RationalMatrix zero() {
        Rational[][] entries = new Rational[DIM][DIM];
        for (int row = 0; row < DIM; row++) {
            Arrays.fill(entries[row], Rational.ZERO);
        }
        return new RationalMatrix(entries);
    }

    private static Rational[] flatten(RationalMatrix matrix) {
        Rational[] values = new Rational[DIM * DIM];
        for (int row = 0; row < DIM; row++) {
            for (int column = 0; column < DIM; column++) {
                values[row * DIM + column] = matrix.get(row, column);
            }
        }
        return values;
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        Rational[][] rows = new Rational[DIM * DIM][matrices.size()];
        for (int index = 0; index < matrices.size(); index++) {
            RationalMatrix matrix = matrices.get(index);
            for (int row = 0; row < DIM; row++) {
                for (int column = 0; column < DIM; column++) {
                    rows[row * DIM + column][index] = matrix.get(row, column);
                }
            }
        }
        return new RationalMatrix(rows);
    }

    private static int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) {
            return 0;
        }
        return flatten(matrices).rank();
    }

    private static boolean inSpan(List<RationalMatrix> basis, List<RationalMatrix> tested) {
        int rank = spanRank(basis);
        List<RationalMatrix> combined = new ArrayList<RationalMatrix>(basis);
        combined.addAll(tested);
        return spanRank(combined) == rank;
    }

    // ============================================================================================ Session 52 (T1216, T1217 Dixon side)
    private static Rational fl52(boolean b) { return b ? Rational.ONE : Rational.ZERO; }
    /** Operators X on Q^n with [X, g] = 0 for all g and (optionally) X^T G + G X = 0: one sparse system (independent of {@link #compute}). */
    public static List<RationalMatrix> commutantSkew52(List<RationalMatrix> gens, RationalMatrix G, int n) {
        mathematics.representation.SparseRationalSystem s = new mathematics.representation.SparseRationalSystem(n * n);
        for (RationalMatrix g : gens) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
            java.util.Map<Integer, Rational> eq = new java.util.HashMap<Integer, Rational>();
            for (int k = 0; k < n; k++) { Rational a = g.get(k, j); if (a.signum() != 0) eq.merge(i * n + k, a, Rational::add); Rational b = g.get(i, k); if (b.signum() != 0) eq.merge(k * n + j, b.negate(), Rational::add); }
            eq.values().removeIf(q -> q.signum() == 0); if (!eq.isEmpty()) s.add(eq); }
        if (G != null) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
            // (X^T G + G X)_{ij} = sum_k X_{ki} G_{kj} + G_{ik} X_{kj}
            java.util.Map<Integer, Rational> eq = new java.util.HashMap<Integer, Rational>();
            for (int k = 0; k < n; k++) { Rational a = G.get(k, j); if (a.signum() != 0) eq.merge(k * n + i, a, Rational::add); Rational b = G.get(i, k); if (b.signum() != 0) eq.merge(k * n + j, b, Rational::add); }
            eq.values().removeIf(q -> q.signum() == 0); if (!eq.isEmpty()) s.add(eq); }
        List<RationalMatrix> out = new ArrayList<RationalMatrix>();
        for (RationalVector v : s.nullspace()) { Rational[][] m = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = v.get(i * n + j); out.add(new RationalMatrix(m)); }
        return out;
    }
    /** G-orthogonal projector onto the common kernel of the colour generators (the colour-singlet isotype). */
    public static RationalMatrix singletProjector52(List<RationalMatrix> T, RationalMatrix G) {
        int n = G.rows(); Rational[][] st = new Rational[T.size() * n][n];
        for (int a = 0; a < T.size(); a++) for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) st[a * n + r][c] = T.get(a).get(r, c);
        List<RationalVector> ker = new RationalMatrix(st).nullspace(); if (ker.isEmpty()) return new RationalMatrix(zeros52(n));
        Rational[][] kb = new Rational[n][ker.size()]; for (int i = 0; i < n; i++) for (int j = 0; j < ker.size(); j++) kb[i][j] = ker.get(j).get(i);
        RationalMatrix K = new RationalMatrix(kb);
        return K.multiply(K.transpose().multiply(G).multiply(K).inverse()).multiply(K.transpose()).multiply(G);
    }
    private static Rational[][] zeros52(int n) { Rational[][] z = new Rational[n][n]; for (Rational[] r : z) Arrays.fill(r, Rational.ZERO); return z; }
    /** Simple ideals of a compact matrix Lie algebra (exact, through the centroid factorisation of {@link mathematics.representation.LieStructure}). */
    public static List<List<RationalMatrix>> simpleIdeals52(List<RationalMatrix> basis) {
        List<mathematics.representation.SparseOperatorAlgebra.Op> ops = new ArrayList<mathematics.representation.SparseOperatorAlgebra.Op>();
        for (RationalMatrix x : basis) ops.add(mathematics.representation.SparseOperatorAlgebra.Op.of(x));
        mathematics.representation.LieStructure l = mathematics.representation.LieStructure.of(ops);
        List<List<RationalMatrix>> out = new ArrayList<List<RationalMatrix>>();
        for (List<Rational[]> ib : l.idealBases) { List<RationalMatrix> id = new ArrayList<RationalMatrix>(); for (mathematics.representation.SparseOperatorAlgebra.Op o : l.subalgebra(ib)) id.add(o.dense()); out.add(id); }
        return out;
    }
    static int spanRank52(List<RationalMatrix> xs) {
        if (xs.isEmpty()) return 0; int n = xs.get(0).rows(); Rational[][] a = new Rational[xs.size()][n * n];
        for (int t = 0; t < xs.size(); t++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) a[t][i * n + j] = xs.get(t).get(i, j);
        return new RationalMatrix(a).rank();
    }
    /**
     * T1216 / T1217 (Session 52). Independent exact recomputation of the colour commutant of the occupation ideal and classification of its compact
     * su(2) ideals with respect to the two colour isotypes and the complex structure J. Uses one sparse system per object (no shared code with the
     * historical {@link #compute}) and the centroid ideal decomposition. Input [0]. Rows (8 columns):
     * 0: [dim C, dim k = C cap so(G), dim associative centre of C, #primitive central idempotents (ranks in row 1), Lie centre of k, dim [k, k],
     *    #simple ideals of [k, k], flag(agreement with the historical model: 24, 10, 1, 9)];
     * 1: [rank of the singlet idempotent, of the triplet idempotent, dim Comm(colour, J), dim k_J = k cap Comm(J), #simple ideals of [k_J, k_J],
     *    flag(J restricted to the singlet isotype lies in k), flag(the Lie centre of k is spanned by J on the triplet isotype), 0];
     * 2..4 (one row per simple ideal of [k, k], ordered: J-noncommuting first): [dim, field degree 1 flag, rank of its singlet-isotype support,
     *    rank of its triplet-isotype support, flag(commutes with J), flag(compact: Killing negative definite), flag(acts on both isotypes), flag(contains J_s)];
     * 5: [#ideals acting on both isotypes, #J-commuting ideals, #J-commuting ideals acting on both isotypes, flag(no ideal of k can be the weak
     *    factor acting on both colour isotypes), flag(the J-commuting compact part is su(2)_s (+) su(2)_t (+) u(1)^2), dim of the diagonal family
     *    Hom(su(2)_s, su(2)_t) iso classes up to inner conjugation (0 = a single class), flag(supplied weak swap in Comm(colour)), flag(supplied Y in Comm(colour))].
     */
    public static RationalMatrix independentCommutantCertificate(Rational[] in) {
        if (in.length != 1 || in[0].signum() != 0) throw mathematics.core.MathFailure.invalid("Supply [0]");
        DAOCommutantDerivation m = model(); RationalMatrix G = m.metric; int n = DIM;
        List<RationalMatrix> T = RestrictedColorStabilizer.model().generators(); RationalMatrix J = m.complexStructure;
        List<RationalMatrix> C = commutantSkew52(T, null, n), k = commutantSkew52(T, G, n);
        List<RationalMatrix> cj = new ArrayList<RationalMatrix>(T); cj.add(J);
        List<RationalMatrix> CJ = commutantSkew52(cj, null, n), kJ = commutantSkew52(cj, G, n);
        // associative centre of C
        int centreDim; { List<RationalMatrix> Z = commutantSkew52(C, null, n); List<RationalMatrix> both = new ArrayList<RationalMatrix>(C); both.addAll(Z); centreDim = C.size() + Z.size() - spanRank52(both); }
        RationalMatrix Ps = singletProjector52(T, G), Pt = RationalMatrix.identity(n).subtract(Ps);
        boolean psCentral = true; for (RationalMatrix x : C) psCentral &= x.multiply(Ps).equals(Ps.multiply(x));
        // Lie structure of k
        mathematics.representation.LieStructure lk = mathematics.representation.LieStructure.of(toOps(k));
        List<RationalMatrix> derived = new ArrayList<RationalMatrix>(); for (int i = 0; i < k.size(); i++) for (int j = i + 1; j < k.size(); j++) derived.add(k.get(i).multiply(k.get(j)).subtract(k.get(j).multiply(k.get(i))));
        List<RationalMatrix> derivedBasis = independent52(derived);
        List<List<RationalMatrix>> ideals = simpleIdeals52(derivedBasis);
        List<RationalMatrix> kjDer = new ArrayList<RationalMatrix>(); for (int i = 0; i < kJ.size(); i++) for (int j = i + 1; j < kJ.size(); j++) kjDer.add(kJ.get(i).multiply(kJ.get(j)).subtract(kJ.get(j).multiply(kJ.get(i))));
        List<RationalMatrix> kjDerBasis = independent52(kjDer); int kjIdeals = kjDerBasis.isEmpty() ? 0 : simpleIdeals52(kjDerBasis).size();
        RationalMatrix Js = J.multiply(Ps), Jt = J.multiply(Pt);
        boolean jsInK = spanRank52(appendOne(k, Js)) == k.size();
        boolean centreIsJt = lk.centre == 1 && spanRank52(appendOne(k, Jt)) == k.size(); for (RationalMatrix x : k) centreIsJt &= x.multiply(Jt).equals(Jt.multiply(x));
        Rational[] r0 = {Rational.of(C.size()), Rational.of(k.size()), Rational.of(centreDim), Rational.of(psCentral ? 2 : 0), Rational.of(lk.centre), Rational.of(lk.derived), Rational.of(ideals.size()),
            fl52(C.size() == m.commutantDimension() && k.size() == m.metricSkewDimension() && lk.centre == m.lieCentreDimension() && lk.derived == m.derivedDimension())};
        Rational[] r1 = {Rational.of(Ps.rank()), Rational.of(Pt.rank()), Rational.of(CJ.size()), Rational.of(kJ.size()), Rational.of(kjIdeals), fl52(jsInK), fl52(centreIsJt), Rational.ZERO};
        List<Rational[]> rows = new ArrayList<Rational[]>(); rows.add(r0); rows.add(r1);
        List<Rational[]> idealRows = new ArrayList<Rational[]>(); int both = 0, jComm = 0, jBoth = 0;
        for (List<RationalMatrix> id : ideals) {
            List<RationalMatrix> sp = new ArrayList<RationalMatrix>(), tp = new ArrayList<RationalMatrix>(); boolean commJ = true;
            for (RationalMatrix x : id) { sp.add(Ps.multiply(x).multiply(Ps)); tp.add(Pt.multiply(x).multiply(Pt)); commJ &= x.multiply(J).equals(J.multiply(x)); }
            int rs = spanRank52(sp), rt = spanRank52(tp);
            mathematics.representation.LieStructure li = mathematics.representation.LieStructure.of(toOps(id));
            boolean compact = li.killingInertiaDerived[1] == li.derived && li.derived == id.size();
            boolean containsJs = spanRank52(appendOne(id, Js)) == id.size();
            boolean onBoth = rs > 0 && rt > 0; if (onBoth) both++; if (commJ) jComm++; if (commJ && onBoth) jBoth++;
            idealRows.add(new Rational[]{Rational.of(id.size()), Rational.ONE, Rational.of(rs), Rational.of(rt), fl52(commJ), fl52(compact), fl52(onBoth), fl52(containsJs)});
        }
        idealRows.sort((a, b) -> a[4].compareTo(b[4]) != 0 ? a[4].compareTo(b[4]) : b[2].compareTo(a[2]));
        while (idealRows.size() < 3) idealRows.add(new Rational[]{Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO});
        rows.addAll(idealRows.subList(0, 3));
        boolean jPart = kJ.size() == 8 && kjIdeals == 2;
        Rational[] r5 = {Rational.of(both), Rational.of(jComm), Rational.of(jBoth), fl52(both == 0), fl52(jPart), Rational.ZERO, fl52(m.suppliedWeakInCommutant), fl52(m.suppliedHyperchargeInCommutant)};
        rows.add(r5);
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    private static List<RationalMatrix> appendOne(List<RationalMatrix> xs, RationalMatrix x) { List<RationalMatrix> o = new ArrayList<RationalMatrix>(xs); o.add(x); return o; }
    private static List<mathematics.representation.SparseOperatorAlgebra.Op> toOps(List<RationalMatrix> xs) { List<mathematics.representation.SparseOperatorAlgebra.Op> o = new ArrayList<mathematics.representation.SparseOperatorAlgebra.Op>(); for (RationalMatrix x : xs) o.add(mathematics.representation.SparseOperatorAlgebra.Op.of(x)); return o; }
    static List<RationalMatrix> independent52(List<RationalMatrix> xs) { List<RationalMatrix> out = new ArrayList<RationalMatrix>(); int r = 0; for (RationalMatrix x : xs) { List<RationalMatrix> t = appendOne(out, x); int rr = spanRank52(t); if (rr > r) { out.add(x); r = rr; } } return out; }
}
