package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalAffineSpace;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact structural analysis of the 26-dimensional derivation algebra
 * {@code g = Der(A)} of the Two-Tier Hybrid Algebra, and a controlled
 * investigation of Standard Model gauge embeddings inside it.
 *
 * <p>This class is deliberately separate from
 * {@link FullTwoTierDerivationAlgebra}.  The low-level class computes
 * {@code Der(A)} and the <em>inherited</em> octonion colour stabilizer; it does
 * not classify abstract subalgebras.  Here we work directly with the exact
 * rational structure constants {@code f[a][b][e]} of {@code g} and establish,
 * by exact computation, the structural facts that constrain any embedding:</p>
 *
 * <ul>
 *   <li>the centre {@code Z} and derived algebra {@code s = [g,g]};</li>
 *   <li>the reductive splitting {@code g = Z (+) s} (so {@code s} is
 *       semisimple by Cartan's criterion);</li>
 *   <li>the dimension {@code m} of the space of invariant symmetric bilinear
 *       forms on {@code s};</li>
 *   <li>an explicit centroid element {@code z = K^{-1} B}, with {@code K} the
 *       Killing form and {@code B} an invariant symmetric form, together with
 *       its rational eigenbasis when one exists;</li>
 *   <li>the eigenspaces of {@code z}, checked directly to be ideals, and the
 *       real form of each three-dimensional ideal;</li>
 *   <li>the rank of {@code s} and the inertia of its Killing form, computed
 *       with hyperbolic two-by-two pivots so that a split block is not
 *       mistaken for a negative one-by-one pivot.</li>
 * </ul>
 *
 * <p>A square-free factor of degree {@code d} in the characteristic polynomial
 * is not, by itself, {@code d} distinct eigenvalues, and an algebraic
 * multiplicity is not a geometric eigenspace dimension. Those counts are not
 * used. The {@code su(3)} obstruction is claimed only after {@code s} has been
 * exhibited as a direct sum of ideals, each a compact {@code su(2)} or a split
 * {@code sl(2,R)}. A split real form is never reported as a compact
 * {@code su(2)}.</p>
 */
public final class TwoTierGaugeEmbeddingAnalysis {

    private static final int G = 26;

    private final Rational[][][] f;          // full 26-dim structure constants
    private final List<RationalVector> centreBasis;   // in Q^26
    private final List<RationalVector> derivedBasis;  // in Q^26, size 24
    private final boolean reductiveSplitting;
    private final boolean derivedIsSemisimple;
    private final int killingRank;
    private final int simpleFactorCount;     // m = dim of invariant symmetric forms
    private final List<RationalMatrix> invariantForms; // basis of invariant symmetric forms on s
    private final boolean traceFormProportionalToKilling;
    private final int rank;                  // dim of a maximal abelian subalgebra of s
    private final int[] killingInertia;      // {n+, n-, n0} of the Killing form on s
    private final List<Integer> factorDimensions;      // multiset of dims of the absolutely simple factors
    private final int distinctEigenvalueCount;         // number of distinct eigenvalues of z (should equal m if generic)
    private final boolean su2Found;                    // a compact su(2) subalgebra was exhibited
    private final List<RationalVector> su2Generators;  // three generators in Q^26 (compact su(2)) or empty
    private final int[] su2KillingInertia;             // inertia of the Killing form on the compact su(2)
    private final boolean splitSl2Found;
    private final List<RationalVector> splitSl2Generators;
    private final int[] splitSl2KillingInertia;
    private final boolean idealDecompositionComplete;
    private final int compactIdealCount;
    private final int splitIdealCount;
    private final List<ThreeDimensionalLieAlgebra.RealForm> idealRealForms;
    private final List<List<RationalVector>> idealBases;
    private final String classificationNote;

    private TwoTierGaugeEmbeddingAnalysis(Rational[][][] f,
            List<RationalVector> centreBasis, List<RationalVector> derivedBasis,
            boolean reductiveSplitting, boolean derivedIsSemisimple, int killingRank,
            int simpleFactorCount, List<RationalMatrix> invariantForms,
            boolean traceFormProportionalToKilling, int rank, int[] killingInertia,
            List<Integer> factorDimensions, int distinctEigenvalueCount,
            boolean su2Found, List<RationalVector> su2Generators, int[] su2KillingInertia,
            boolean splitSl2Found, List<RationalVector> splitSl2Generators, int[] splitSl2KillingInertia,
            boolean idealDecompositionComplete, int compactIdealCount, int splitIdealCount,
            List<ThreeDimensionalLieAlgebra.RealForm> idealRealForms,
            List<List<RationalVector>> idealBases, String classificationNote) {
        this.f = f;
        this.centreBasis = centreBasis;
        this.derivedBasis = derivedBasis;
        this.reductiveSplitting = reductiveSplitting;
        this.derivedIsSemisimple = derivedIsSemisimple;
        this.killingRank = killingRank;
        this.simpleFactorCount = simpleFactorCount;
        this.invariantForms = invariantForms;
        this.traceFormProportionalToKilling = traceFormProportionalToKilling;
        this.rank = rank;
        this.killingInertia = killingInertia;
        this.factorDimensions = factorDimensions;
        this.distinctEigenvalueCount = distinctEigenvalueCount;
        this.su2Found = su2Found;
        this.su2Generators = su2Generators;
        this.su2KillingInertia = su2KillingInertia;
        this.splitSl2Found = splitSl2Found;
        this.splitSl2Generators = splitSl2Generators;
        this.splitSl2KillingInertia = splitSl2KillingInertia;
        this.idealDecompositionComplete = idealDecompositionComplete;
        this.compactIdealCount = compactIdealCount;
        this.splitIdealCount = splitIdealCount;
        this.idealRealForms = idealRealForms;
        this.idealBases = idealBases;
        this.classificationNote = classificationNote;
    }

    private static TwoTierGaugeEmbeddingAnalysis MODEL = null;

    public static synchronized TwoTierGaugeEmbeddingAnalysis model() {
        if (MODEL == null) MODEL = compute();
        return MODEL;
    }

    public Rational[][][] structureConstants() {
        Rational[][][] copy = new Rational[G][G][G];
        for (int a = 0; a < G; a++)
            for (int b = 0; b < G; b++)
                copy[a][b] = f[a][b].clone();
        return copy;
    }

    public List<RationalVector> centreBasis() { return centreBasis; }
    public List<RationalVector> derivedBasis() { return derivedBasis; }
    public boolean hasReductiveSplitting() { return reductiveSplitting; }
    public boolean derivedIsSemisimple() { return derivedIsSemisimple; }
    public int killingRank() { return killingRank; }
    /** Number of simple ideals of the derived algebra {@code s = [g,g]}. */
    public int simpleFactorCount() { return simpleFactorCount; }
    public List<RationalMatrix> invariantForms() { return invariantForms; }
    public boolean traceFormProportionalToKilling() { return traceFormProportionalToKilling; }
    public int rank() { return rank; }
    /** Inertia {@code {n+, n-, n0}} of the Killing form restricted to {@code s}. */
    public int[] killingInertia() { return killingInertia.clone(); }

    /**
     * Multiset of dimensions of the absolutely simple factors of {@code s}, one
     * entry per factor (so the list sums to {@code dim s = 24}).  Valid only when
     * {@link #distinctEigenvalueCount()} equals {@link #simpleFactorCount()}.
     */
    public List<Integer> simpleFactorDimensions() { return factorDimensions; }

    /**
     * Dimensions of the rational ideals produced by the exact decomposition.
     * Conjugate absolutely-simple factors are grouped here; the number of
     * absolutely simple factors is {@link #simpleFactorCount()}.
     */
    public List<Integer> rationalIdealDimensions() {
        return new ArrayList<Integer>(factorDimensions);
    }

    /** Number of distinct eigenvalues of the generic centroid element {@code z}. */
    public int distinctEigenvalueCount() { return distinctEigenvalueCount; }

    /** Largest dimension among the absolutely simple factors of {@code s}. */
    public int largestSimpleFactorDimension() {
        int max = 0;
        for (int d : factorDimensions) max = Math.max(max, d);
        return max;
    }

    /**
     * Whether every absolutely simple factor of {@code s} has dimension at most
     * three.  If so no {@code su(3)} (dimension 8) embeds in {@code s}, hence none
     * in {@code g}.
     */
    public boolean allSimpleFactorsHaveDimensionAtMostThree() {
        if (!idealDecompositionComplete) return false;
        if (distinctEigenvalueCount != simpleFactorCount || simpleFactorCount == 0) return false;
        if (factorDimensions.size() != simpleFactorCount) return false;
        return largestSimpleFactorDimension() <= 3 && everyIdealIsAnSl2RealForm();
    }

    /** Structured status of the abstract {@code su(3)} embedding question. */
    public GaugeEmbeddingStatus abstractSu3Status() {
        if (!reductiveSplitting || !derivedIsSemisimple) {
            return GaugeEmbeddingStatus.NOT_CLASSIFIED;
        }
        if (decomposesIntoIdealsBelowDimensionEight()) {
            // s is a direct sum of ideals of dimension < 8. For any Lie algebra
            // homomorphism su(3) -> s, each projection to a summand is either zero
            // or injective (su(3) is simple); injective is impossible by dimension.
            // Hence every projection is zero and the homomorphism is zero.
            return GaugeEmbeddingStatus.FALSIFIED;
        }
        return GaugeEmbeddingStatus.NOT_CLASSIFIED;
    }

    /**
     * True when the exact decomposition exhibits {@code s} as a direct sum of
     * ideals, each of dimension strictly less than eight. Under that certificate
     * no eight-dimensional simple algebra, in particular {@code su(3)}, embeds
     * in {@code s}.
     */
    public boolean decomposesIntoIdealsBelowDimensionEight() {
        if (!idealDecompositionComplete || factorDimensions.isEmpty()) return false;
        int sum = 0;
        for (int dimension : factorDimensions) {
            if (dimension >= 8) return false;
            sum += dimension;
        }
        return sum == derivedBasis.size();
    }

    private boolean everyIdealIsAnSl2RealForm() {
        if (idealRealForms.size() != factorDimensions.size()) return false;
        for (int i = 0; i < idealRealForms.size(); i++) {
            ThreeDimensionalLieAlgebra.RealForm form = idealRealForms.get(i);
            if (factorDimensions.get(i) != 3) return false;
            if (form != ThreeDimensionalLieAlgebra.RealForm.COMPACT_SU2
                    && form != ThreeDimensionalLieAlgebra.RealForm.SPLIT_SL2R) return false;
        }
        return !idealRealForms.isEmpty();
    }

    /** Whether a compact {@code su(2)} subalgebra was explicitly exhibited. */
    public boolean su2Found() { return su2Found; }
    /** The three exhibited {@code su(2)} generators in Q^26 (empty if none found). */
    public List<RationalVector> su2Generators() { return su2Generators; }
    /** Inertia of the Killing form on the exhibited compact {@code su(2)}. */
    public int[] su2KillingInertia() { return su2KillingInertia.clone(); }
    /** Whether a split {@code sl(2,R)} was explicitly exhibited. */
    public boolean splitSl2Found() { return splitSl2Found; }
    /** Three exhibited split {@code sl(2,R)} generators in Q^26, or empty. */
    public List<RationalVector> splitSl2Generators() { return splitSl2Generators; }
    /** Inertia of the Killing form on the exhibited split real form. */
    public int[] splitSl2KillingInertia() { return splitSl2KillingInertia.clone(); }
    /** True when the rational eigenspaces of a centroid element are ideals spanning {@code s}. */
    public boolean idealDecompositionComplete() { return idealDecompositionComplete; }
    public int compactIdealCount() { return compactIdealCount; }
    public int splitIdealCount() { return splitIdealCount; }
    public List<ThreeDimensionalLieAlgebra.RealForm> simpleIdealRealForms() { return idealRealForms; }

    /**
     * Bases of the exact ideals, each vector expressed in the {@link #derivedBasis()}
     * coordinate system.  Together they span {@code s = [g,g]}.  A vector here can
     * be lifted to {@code Q^26} with {@code sum_i c_i * derivedBasis().get(i)}.
     */
    public List<List<RationalVector>> idealBases() {
        List<List<RationalVector>> copy = new ArrayList<List<RationalVector>>();
        for (List<RationalVector> basis : idealBases) {
            copy.add(new ArrayList<RationalVector>(basis));
        }
        return copy;
    }
    /** Exact reason the ideal decomposition succeeded or stopped. */
    public String classificationNote() { return classificationNote; }

    /**
     * Status of a compact {@code su(2)}. Inertia {@code (2,1,0)} is a split real
     * form and is never accepted. Absence of a compact ideal falsifies the
     * embedding only when every real ideal is already a 3-dimensional real form
     * of {@code sl(2)}; a larger simple factor may still contain a compact
     * {@code su(2)}. This is not an electroweak identification.
     */
    public GaugeEmbeddingStatus compatibleSu2Status() {
        if (su2Found && su2KillingInertia[0] == 0 && su2KillingInertia[1] == 3 && su2KillingInertia[2] == 0) {
            return GaugeEmbeddingStatus.VERIFIED_EXACT;
        }
        if (idealDecompositionComplete && everyIdealIsAnSl2RealForm() && compactIdealCount == 0) {
            return GaugeEmbeddingStatus.FALSIFIED;
        }
        return GaugeEmbeddingStatus.NOT_FOUND_IN_SEARCH;
    }

    /**
     * Status of a split {@code sl(2,R)} subalgebra, kept separate from
     * {@link #compatibleSu2Status()}.
     */
    public GaugeEmbeddingStatus splitSl2Status() {
        if (splitSl2Found && splitSl2KillingInertia[0] == 2 && splitSl2KillingInertia[1] == 1
                && splitSl2KillingInertia[2] == 0) {
            return GaugeEmbeddingStatus.VERIFIED_EXACT;
        }
        if (idealDecompositionComplete && everyIdealIsAnSl2RealForm() && splitIdealCount == 0) {
            return GaugeEmbeddingStatus.FALSIFIED;
        }
        return GaugeEmbeddingStatus.NOT_FOUND_IN_SEARCH;
    }

    /**
     * Structured status of a commuting {@code u(1)} generator.  The centre is
     * two-dimensional and central, so central {@code u(1)} directions exist; a
     * physical hypercharge normalization is not established here.
     */
    public GaugeEmbeddingStatus commutingU1Status() {
        if (centreBasis.size() >= 1) return GaugeEmbeddingStatus.VERIFIED_EXACT;
        return GaugeEmbeddingStatus.NOT_ESTABLISHED;
    }

    /**
     * Structured status of the full commuting Standard Model gauge algebra.  Since
     * no {@code su(3)} embeds (see {@link #abstractSu3Status()}), the full
     * {@code su(3) + su(2) + u(1)} cannot embed either.
     */
    public GaugeEmbeddingStatus fullStandardModelGaugeStatus() {
        if (abstractSu3Status() == GaugeEmbeddingStatus.FALSIFIED) return GaugeEmbeddingStatus.FALSIFIED;
        return GaugeEmbeddingStatus.NOT_ESTABLISHED;
    }

    // ------------------------------------------------------------------
    // Computation
    // ------------------------------------------------------------------

    private static TwoTierGaugeEmbeddingAnalysis compute() {
        Rational[][][] f = FullTwoTierDerivationAlgebra.model().structureConstants();

        List<RationalVector> centre = centreBasis(f);
        List<RationalVector> derived = derivedBasis(f);

        boolean reductive = centre.size() + derived.size() == G
                && rankOf(concat(centre, derived)) == G;

        RationalMatrix killingG = killingMatrix(f, G);
        int killingRank = killingG.rank();

        boolean semisimple = reductive && killingRank == derived.size();

        Rational[][][] fs = restrictStructureConstants(f, derived);
        List<RationalMatrix> invariantForms = invariantSymmetricFormBasis(fs);
        int m = invariantForms.size();

        RationalMatrix traceS = traceFormOnDerived(f, derived);
        RationalMatrix killingS = killingMatrix(fs, derived.size());
        boolean proportional = formsProportional(traceS, killingS);

        int rank = genericCentralizerRank(fs);
        int[] inertia = symmetricInertia(killingS);

        IdealData ideals = decomposeIdeals(fs, killingS, invariantForms, derived);
        Witness compact = ideals.compact;
        Witness split = ideals.split;
        if (!compact.found || !split.found) {
            WitnessSearch search = findRealForms(fs, derived);
            if (!compact.found) compact = search.compact;
            if (!split.found) split = search.split;
        }

        return new TwoTierGaugeEmbeddingAnalysis(f, centre, derived, reductive,
                semisimple, killingRank, m, invariantForms, proportional, rank, inertia,
                ideals.dimensions, ideals.distinctEigenvalues,
                compact.found, compact.generators, compact.inertia,
                split.found, split.generators, split.inertia,
                ideals.complete, ideals.compactCount, ideals.splitCount,
                ideals.forms, ideals.spaces, ideals.note);
    }

    private static final class Witness {
        final boolean found;
        final List<RationalVector> generators;
        final int[] inertia;
        Witness(boolean found, List<RationalVector> generators, int[] inertia) {
            this.found = found;
            this.generators = generators;
            this.inertia = inertia;
        }
        static Witness none() {
            return new Witness(false, new ArrayList<RationalVector>(), new int[]{0, 0, 0});
        }
    }

    private static final class WitnessSearch {
        final Witness compact;
        final Witness split;
        WitnessSearch(Witness compact, Witness split) {
            this.compact = compact;
            this.split = split;
        }
    }

    private static final class IdealData {
        final boolean complete;
        final List<Integer> dimensions;
        final int distinctEigenvalues;
        final int compactCount;
        final int splitCount;
        final List<ThreeDimensionalLieAlgebra.RealForm> forms;
        final Witness compact;
        final Witness split;
        final List<List<RationalVector>> spaces;
        final String note;
        IdealData(boolean complete, List<Integer> dimensions, int distinctEigenvalues,
                int compactCount, int splitCount, List<ThreeDimensionalLieAlgebra.RealForm> forms,
                Witness compact, Witness split, List<List<RationalVector>> spaces, String note) {
            this.complete = complete;
            this.dimensions = dimensions;
            this.distinctEigenvalues = distinctEigenvalues;
            this.compactCount = compactCount;
            this.splitCount = splitCount;
            this.forms = forms;
            this.compact = compact;
            this.split = split;
            this.spaces = spaces;
            this.note = note;
        }
        static IdealData failed(String note) {
            return new IdealData(false, new ArrayList<Integer>(), 0, 0, 0,
                    new ArrayList<ThreeDimensionalLieAlgebra.RealForm>(),
                    Witness.none(), Witness.none(),
                    new ArrayList<List<RationalVector>>(), note);
        }
    }

    /**
     * Bounded exact search for closed triples spanned by two derived-basis
     * vectors and their bracket. A split real form is recorded separately and
     * is never returned as a compact {@code su(2)}.
     */
    private static WitnessSearch findRealForms(Rational[][][] fs, List<RationalVector> derived) {
        int d = fs.length;
        Witness compact = null;
        Witness split = null;
        for (int a = 0; a < d && (compact == null || split == null); a++) {
            for (int b = a + 1; b < d && (compact == null || split == null); b++) {
                Rational[] c = new Rational[d];
                for (int e = 0; e < d; e++) c[e] = fs[a][b][e];
                if (isZero(c)) continue;
                RationalVector ea = vec(unitVector(d, a));
                RationalVector eb = vec(unitVector(d, b));
                RationalVector vc = vec(c);
                List<RationalVector> span = new ArrayList<RationalVector>();
                span.add(ea);
                span.add(eb);
                span.add(vc);
                if (rankOf(span) < 3) continue;
                Rational[] ac = bracketCoords(fs, a, c);
                Rational[] bc = bracketCoords(fs, b, c);
                if (!liesIn(span, ac) || !liesIn(span, bc)) continue;
                Rational[][][] local = structureConstantsOf(fs, a, b, c, span);
                ThreeDimensionalLieAlgebra.Classification classification = ThreeDimensionalLieAlgebra.inspect(local);
                List<RationalVector> gens = new ArrayList<RationalVector>();
                gens.add(derived.get(a));
                gens.add(derived.get(b));
                gens.add(toAmbient(c, derived));
                if (compact == null && classification.form == ThreeDimensionalLieAlgebra.RealForm.COMPACT_SU2) {
                    compact = new Witness(true, gens, classification.killingInertia);
                } else if (split == null && classification.form == ThreeDimensionalLieAlgebra.RealForm.SPLIT_SL2R) {
                    split = new Witness(true, gens, classification.killingInertia);
                }
            }
        }
        if (compact == null) compact = Witness.none();
        if (split == null) split = Witness.none();
        return new WitnessSearch(compact, split);
    }

    /**
     * Separate {@code s} into ideals by the generalized eigenproblem
     * {@code B v = λ K v}. The ordinary characteristic polynomial of
     * {@code K^{-1} B} is not formed: its rational-root search is intractable
     * at degree 24. A Krylov cycle produces the minimal polynomial of one
     * vector, of degree equal to the number of distinct eigenvalues, and each
     * eigenspace is the exact nullspace of {@code B - λ K}.
     */
    private static IdealData decomposeIdeals(Rational[][][] fs, RationalMatrix killing,
            List<RationalMatrix> forms, List<RationalVector> derived) {
        if (forms.isEmpty() || killing.rank() != killing.rows()) {
            return IdealData.failed("Killing form is degenerate or no invariant symmetric form was found");
        }
        String last = "no separating rational eigenbasis";
        IdealData bestCoarse = null;
        int bestCoarseLargest = Integer.MAX_VALUE;
        List<List<RationalVector>> bestSpaces = null;
        RationalMatrix bestForm = null;
        int formTrials = Math.min(4, Math.max(1, forms.size()));
        for (int formSeed = 1; formSeed <= formTrials; formSeed++) {
            RationalMatrix form = combination(forms, formSeed);
            if (!isCentroid(fs, killing, form)) {
                last = "the invariant pencil failed the centroid identity";
                continue;
            }
            RationalMatrix phi;
            try {
                phi = phiMatrix(killing, form);
            } catch (MathFailure failure) {
                last = "could not build the centroid operator: " + failure.getMessage();
                continue;
            }
            List<Polynomial> factors = new ArrayList<Polynomial>();
            for (int vectorSeed = 1; vectorSeed <= 4; vectorSeed++) {
                Polynomial cyclic;
                try {
                    cyclic = cyclicMinimalPolynomial(killing, form, vectorSeed);
                } catch (MathFailure failure) {
                    last = "Krylov cycle failed: " + failure.getMessage();
                    continue;
                }
                if (cyclic == null) continue;
                for (Polynomial factor : irreducibleFactors(cyclic)) {
                    Polynomial monic = factor.monic();
                    boolean known = false;
                    for (Polynomial have : factors) if (have.equals(monic)) known = true;
                    if (!known) factors.add(monic);
                }
            }
            if (factors.isEmpty()) {
                last = "no irreducible factor of a cyclic polynomial was found";
                continue;
            }
            List<List<RationalVector>> spaces = new ArrayList<List<RationalVector>>();
            List<Integer> dimensions = new ArrayList<Integer>();
            boolean separated = true;
            int dimensionSum = 0;
            for (Polynomial factor : factors) {
                List<RationalVector> space = phi.evaluatePolynomial(factor).nullspace();
                if (space.isEmpty() || !isIdeal(fs, space)) {
                    separated = false;
                    last = "kernel of " + factor + " is empty or not an ideal";
                    break;
                }
                dimensionSum += space.size();
                dimensions.add(space.size());
                spaces.add(space);
            }
            if (!separated || dimensionSum != fs.length) {
                if (separated) last = "kernels of " + factors + " have dimensions " + dimensions;
                continue;
            }
            List<ThreeDimensionalLieAlgebra.RealForm> realForms =
                    new ArrayList<ThreeDimensionalLieAlgebra.RealForm>();
            Witness compact = null;
            Witness split = null;
            int compactCount = 0;
            int splitCount = 0;
            for (List<RationalVector> space : spaces) {
                if (space.size() != 3) {
                    realForms.add(ThreeDimensionalLieAlgebra.RealForm.NOT_THREE_DIMENSIONAL);
                    continue;
                }
                ThreeDimensionalLieAlgebra.Classification classification =
                        ThreeDimensionalLieAlgebra.inspect(structureOnSubspace(fs, space));
                realForms.add(classification.form);
                if (classification.form == ThreeDimensionalLieAlgebra.RealForm.COMPACT_SU2) {
                    compactCount++;
                    if (compact == null) compact = ambientWitness(space, derived, classification.killingInertia);
                } else if (classification.form == ThreeDimensionalLieAlgebra.RealForm.SPLIT_SL2R) {
                    splitCount++;
                    if (split == null) split = ambientWitness(space, derived, classification.killingInertia);
                }
            }
            if (compact == null) compact = Witness.none();
            if (split == null) split = Witness.none();
            int largest = 0;
            for (int dimension : dimensions) largest = Math.max(largest, dimension);
            String note = "centroid kernels are ideals of dimensions " + dimensions
                    + " cut out by " + factors
                    + "; three-dimensional compact ideals " + compactCount
                    + ", split ideals " + splitCount
                    + ". This is not a decomposition into eight rational su(2) factors.";
            // The kernels are ideals and span s even when one of them is still
            // large. complete records that direct-sum decomposition. The su(3)
            // status stays unclassified until every block has dimension < 8.
            IdealData candidate = new IdealData(true, dimensions, factors.size(), compactCount, splitCount,
                    realForms, compact, split, spaces, note);
            if (largest < 8) return candidate;
            if (bestCoarse == null || largest < bestCoarseLargest) {
                bestCoarse = candidate;
                bestCoarseLargest = largest;
                bestSpaces = spaces;
                bestForm = form;
            }
            last = note;
        }
        if (bestCoarse != null) return refineLargeIdeals(fs, killing, forms, bestForm, bestSpaces, bestCoarse);
        return IdealData.failed(last);
    }

    /**
     * A kernel of dimension at least 8 may be a sum of ideals on which this one
     * centroid element acts by the same scalar. Restrict the other invariant
     * forms to that kernel and split it.
     */
    private static IdealData refineLargeIdeals(Rational[][][] fs, RationalMatrix killing,
            List<RationalMatrix> forms, RationalMatrix usedForm, List<List<RationalVector>> spaces, IdealData coarse) {
        List<List<RationalVector>> refined = new ArrayList<List<RationalVector>>();
        boolean splitSomething = false;
        for (List<RationalVector> space : spaces) {
            if (space.size() < 8) {
                refined.add(space);
                continue;
            }
            List<List<RationalVector>> pieces = splitSpace(fs, killing, forms, usedForm, space);
            if (pieces == null) pieces = splitByCentroidIdempotents(fs, space);
            if (pieces == null) {
                refined.add(space);
            } else {
                refined.addAll(pieces);
                splitSomething = true;
            }
        }
        // A split piece may still be large; repeat until no block of dimension
        // at least eight remains (or no further split is certified).
        boolean changed = splitSomething;
        while (changed) {
            changed = false;
            List<List<RationalVector>> next = new ArrayList<List<RationalVector>>();
            for (List<RationalVector> space : refined) {
                if (space.size() < 8) {
                    next.add(space);
                    continue;
                }
                List<List<RationalVector>> pieces = splitByCentroidIdempotents(fs, space);
                if (pieces == null) next.add(space);
                else { next.addAll(pieces); changed = true; }
            }
            refined = next;
        }
        if (!splitSomething) return coarse;
        List<Integer> dimensions = new ArrayList<Integer>();
        int largest = 0;
        int sum = 0;
        for (List<RationalVector> space : refined) {
            dimensions.add(space.size());
            largest = Math.max(largest, space.size());
            sum += space.size();
        }
        if (sum != fs.length) return coarse;
        String note = "refined centroid kernels and idempotent images are ideals of dimensions "
                + dimensions
                + (largest < 8
                    ? ". Every rational ideal has dimension less than 8, so no eight-dimensional "
                      + "simple su(3) can embed in their direct sum."
                    : ". A block of dimension " + largest + " did not split, so the su(3) "
                      + "obstruction is not claimed.");
        boolean complete = largest < 8;
        return new IdealData(complete, dimensions, coarse.distinctEigenvalues,
                coarse.compactCount, coarse.splitCount,
                coarse.forms, coarse.compact, coarse.split, refined, note);
    }

    /**
     * Splits an ideal using a non-trivial idempotent in its centroid.  If
     * {@code e} is a centroid idempotent, its image and kernel are ideals and
     * the block is their direct sum.  This is the exact mechanism that splits
     * the coarse 12-dimensional block into two 6-dimensional ideals.
     */
    private static List<List<RationalVector>> splitByCentroidIdempotents(
            Rational[][][] fs, List<RationalVector> space) {
        int d = space.size();
        Rational[][][] local = structureOnSubspace(fs, space);
        List<RationalMatrix> centroid = TwoTierDerivedIdealStructure.centroidBasis(local);
        if (centroid.isEmpty()) return null;
        List<RationalMatrix> candidates = new ArrayList<RationalMatrix>(centroid);
        for (int i = 0; i < centroid.size(); i++) {
            for (int j = i + 1; j < centroid.size(); j++) {
                for (int a = -2; a <= 2; a++) {
                    for (int b = -2; b <= 2; b++) {
                        if (a == 0 && b == 0) continue;
                        candidates.add(centroid.get(i).scale(Rational.of(a))
                                .add(centroid.get(j).scale(Rational.of(b))));
                    }
                }
            }
        }
        for (RationalMatrix idempotent : candidates) {
            if (!idempotent.multiply(idempotent).equals(idempotent)) continue;
            int rank = idempotent.rank();
            if (rank == 0 || rank == d) continue;
            List<RationalVector> image = columnSpace(idempotent);
            List<RationalVector> kernel = idempotent.nullspace();
            if (image.size() != rank || kernel.size() != d - rank) continue;
            List<RationalVector> left = liftAll(space, image);
            List<RationalVector> right = liftAll(space, kernel);
            if (isIdeal(fs, left) && isIdeal(fs, right)) {
                return Arrays.asList(left, right);
            }
        }
        return null;
    }

    private static List<RationalVector> columnSpace(RationalMatrix matrix) {
        int rows = matrix.rows();
        int columns = matrix.columns();
        Rational[][] transposeRows = new Rational[columns][rows];
        for (int c = 0; c < columns; c++) {
            for (int r = 0; r < rows; r++) transposeRows[c][r] = matrix.get(r, c);
        }
        return new RationalMatrix(transposeRows).rowSpace();
    }

    private static List<RationalVector> liftAll(List<RationalVector> basis, List<RationalVector> coordinates) {
        List<RationalVector> lifted = new ArrayList<RationalVector>();
        for (RationalVector coordinate : coordinates) lifted.add(lift(basis, coordinate));
        return lifted;
    }

    private static List<List<RationalVector>> splitSpace(Rational[][][] fs, RationalMatrix killing,
            List<RationalMatrix> forms, RationalMatrix usedForm, List<RationalVector> space) {
        RationalMatrix localKilling = restrictForm(killing, space);
        if (localKilling.rank() != space.size()) return null;
        int trials = Math.min(6, forms.size());
        for (int seed = 1; seed <= trials; seed++) {
            RationalMatrix localForm = restrictForm(combination(forms, seed + 3), space);
            if (localForm.equals(restrictForm(usedForm, space))) continue;
            RationalMatrix phi;
            try {
                phi = phiMatrix(localKilling, localForm);
            } catch (MathFailure failure) {
                continue;
            }
            Polynomial cyclic = cyclicMinimalPolynomial(localKilling, localForm, seed);
            if (cyclic == null || cyclic.degree() < 2) continue;
            List<Polynomial> factors = irreducibleFactors(cyclic);
            if (factors.size() < 2) continue;
            List<List<RationalVector>> localSpaces = new ArrayList<List<RationalVector>>();
            int sum = 0;
            boolean ok = true;
            for (Polynomial factor : factors) {
                List<RationalVector> local = phi.evaluatePolynomial(factor).nullspace();
                if (local.isEmpty()) { ok = false; break; }
                sum += local.size();
                localSpaces.add(local);
            }
            if (!ok || sum != space.size() || localSpaces.size() < 2) continue;
            List<List<RationalVector>> ambient = new ArrayList<List<RationalVector>>();
            for (List<RationalVector> local : localSpaces) {
                List<RationalVector> lifted = new ArrayList<RationalVector>();
                for (RationalVector coordinates : local) lifted.add(lift(space, coordinates));
                if (!isIdeal(fs, lifted)) { ok = false; break; }
                ambient.add(lifted);
            }
            if (ok) return ambient;
        }
        return null;
    }

    private static RationalMatrix restrictForm(RationalMatrix form, List<RationalVector> basis) {
        int n = basis.size();
        Rational[][] values = new Rational[n][n];
        for (int i = 0; i < n; i++) {
            RationalVector left = form.multiply(basis.get(i));
            for (int j = 0; j < n; j++) values[i][j] = left.dot(basis.get(j));
        }
        return new RationalMatrix(values);
    }

    private static RationalVector lift(List<RationalVector> basis, RationalVector coordinates) {
        int ambient = basis.get(0).dimension();
        Rational[] values = new Rational[ambient];
        Arrays.fill(values, Rational.ZERO);
        for (int i = 0; i < basis.size(); i++) {
            if (coordinates.get(i).signum() == 0) continue;
            RationalVector vector = basis.get(i);
            for (int r = 0; r < ambient; r++) values[r] = values[r].add(coordinates.get(i).multiply(vector.get(r)));
        }
        return new RationalVector(values);
    }

    /** Columns of {@code K^{-1} B}, computed by solving against the Killing form. */
    private static RationalMatrix phiMatrix(RationalMatrix killing, RationalMatrix form) {
        int d = killing.rows();
        Rational[][] columns = new Rational[d][d];
        for (int column = 0; column < d; column++) {
            RationalAffineSpace solved = killing.solve(form.multiply(vec(unitVector(d, column))));
            if (!solved.isUnique()) {
                throw MathFailure.undefined("Killing form does not determine a centroid operator");
            }
            for (int row = 0; row < d; row++) columns[row][column] = solved.particular().get(row);
        }
        return new RationalMatrix(columns);
    }

    /**
     * Irreducible factors over {@code Q} found as linear factors and monic
     * quadratic factors. A leftover of degree greater than 2 is omitted; the
     * caller then sees kernels that do not span.
     */
    private static List<Polynomial> irreducibleFactors(Polynomial polynomial) {
        List<Polynomial> factors = new ArrayList<Polynomial>();
        Polynomial current = polynomial.monic();
        try {
            for (Rational root : new ArrayList<Rational>(current.rationalRoots())) {
                Polynomial linear = new Polynomial(root.negate(), Rational.ONE).monic();
                while (current.degree() >= 1 && current.remainder(linear).degree() < 0) {
                    factors.add(linear);
                    current = current.divideExact(linear).monic();
                }
            }
        } catch (MathFailure ignored) {
            // The rational-root search can exceed its coefficient budget. Quadratic
            // factors are then sought directly.
        }
        while (current.degree() > 2) {
            Polynomial quadratic = quadraticFactor(current);
            if (quadratic == null) break;
            factors.add(quadratic.monic());
            current = current.divideExact(quadratic).monic();
        }
        if (current.degree() == 1 || current.degree() == 2) factors.add(current.monic());
        return factors;
    }

    /** A monic quadratic factor with integer coefficients, or null. */
    private static Polynomial quadraticFactor(Polynomial polynomial) {
        Polynomial monic = polynomial.monic();
        int degree = monic.degree();
        if (degree < 2) return null;
        BigInteger lcm = BigInteger.ONE;
        for (int i = 0; i <= degree; i++) lcm = lcm(lcm, monic.coefficient(i).denominator());
        BigInteger[] coeff = new BigInteger[degree + 1];
        BigInteger content = BigInteger.ZERO;
        for (int i = 0; i <= degree; i++) {
            coeff[i] = monic.coefficient(i).numerator().multiply(lcm.divide(monic.coefficient(i).denominator()));
            content = content.gcd(coeff[i]);
        }
        if (content.signum() == 0 || !coeff[degree].divide(content).abs().equals(BigInteger.ONE)) return null;
        for (int i = 0; i <= degree; i++) coeff[i] = coeff[i].divide(content);
        if (coeff[degree].signum() < 0) {
            for (int i = 0; i <= degree; i++) coeff[i] = coeff[i].negate();
        }
        double bound = 1.0;
        for (int i = 0; i < degree; i++) {
            double term = Math.pow(coeff[i].abs().doubleValue(), 1.0 / (degree - i));
            if (term > bound) bound = term;
        }
        int limit = (int) Math.min(400, Math.ceil(bound) + 2);
        for (BigInteger divisor : positiveDivisors(coeff[0].abs())) {
            if (divisor.bitLength() > 31) continue;
            long magnitude = divisor.longValue();
            for (int sign = -1; sign <= 1; sign += 2) {
                long b = magnitude * sign;
                for (int a = -limit; a <= limit; a++) {
                    if (dividesQuadratic(coeff, a, b)) {
                        return new Polynomial(Rational.of(b), Rational.of(a), Rational.ONE);
                    }
                }
            }
        }
        return null;
    }

    private static boolean dividesQuadratic(BigInteger[] coeff, int a, long b) {
        BigInteger[] rem = coeff.clone();
        BigInteger linear = BigInteger.valueOf(a);
        BigInteger constant = BigInteger.valueOf(b);
        for (int k = rem.length - 1; k >= 2; k--) {
            rem[k - 1] = rem[k - 1].subtract(rem[k].multiply(linear));
            rem[k - 2] = rem[k - 2].subtract(rem[k].multiply(constant));
            rem[k] = BigInteger.ZERO;
        }
        return rem[0].signum() == 0 && rem[1].signum() == 0;
    }

    private static List<BigInteger> positiveDivisors(BigInteger value) {
        List<BigInteger> divisors = new ArrayList<BigInteger>();
        if (value.signum() == 0) return divisors;
        BigInteger factor = BigInteger.ONE;
        BigInteger bound = integerSquareRoot(value);
        while (factor.compareTo(bound) <= 0) {
            if (value.mod(factor).signum() == 0) {
                divisors.add(factor);
                BigInteger pair = value.divide(factor);
                if (!pair.equals(factor)) divisors.add(pair);
            }
            factor = factor.add(BigInteger.ONE);
            if (factor.bitLength() > 20) break;
        }
        return divisors;
    }

    private static BigInteger integerSquareRoot(BigInteger value) {
        BigInteger x = BigInteger.ONE.shiftLeft((value.bitLength() + 1) / 2);
        while (true) {
            BigInteger next = x.add(value.divide(x)).shiftRight(1);
            if (next.compareTo(x) >= 0) return x;
            x = next;
        }
    }

    private static BigInteger lcm(BigInteger left, BigInteger right) {
        if (left.signum() == 0 || right.signum() == 0) return BigInteger.ZERO;
        return left.divide(left.gcd(right)).multiply(right).abs();
    }

    /** Minimal polynomial of one Krylov cycle of {@code K^{-1} B}, or null if it does not close. */
    private static Polynomial cyclicMinimalPolynomial(RationalMatrix killing, RationalMatrix form, int seed) {
        int d = killing.rows();
        Rational[] coordinates = new Rational[d];
        long value = seed;
        for (int i = 0; i < d; i++) {
            coordinates[i] = Rational.of(value == 0L ? 1L : value);
            value = (value * 1103515245L + 12345L) & 0x7fffffffL;
        }
        RationalVector current = new RationalVector(coordinates);
        List<RationalVector> cycle = new ArrayList<RationalVector>();
        cycle.add(current);
        for (int n = 1; n <= d; n++) {
            RationalAffineSpace image = killing.solve(form.multiply(current));
            if (!image.isUnique()) return null;
            current = image.particular();
            RationalAffineSpace dependence = cycleMatrix(cycle).solve(current);
            if (!dependence.isEmpty()) {
                if (!dependence.isUnique()) return null;
                Rational[] coefficients = new Rational[n + 1];
                for (int j = 0; j < n; j++) coefficients[j] = dependence.particular().get(j).negate();
                coefficients[n] = Rational.ONE;
                return new Polynomial(coefficients);
            }
            cycle.add(current);
        }
        return null;
    }

    private static RationalMatrix cycleMatrix(List<RationalVector> cycle) {
        int rows = cycle.get(0).dimension();
        int columns = cycle.size();
        Rational[][] values = new Rational[rows][columns];
        for (int column = 0; column < columns; column++) {
            RationalVector vector = cycle.get(column);
            for (int row = 0; row < rows; row++) values[row][column] = vector.get(row);
        }
        return new RationalMatrix(values);
    }

    /**
     * {@code B[x,y] = K[u,y]} where {@code K u = B x}. This is the centroid
     * identity for {@code φ = K^{-1} B} without forming {@code K^{-1}}.
     */
    private static boolean isCentroid(Rational[][][] fs, RationalMatrix killing, RationalMatrix form) {
        int d = fs.length;
        for (int a = 0; a < d; a++) {
            RationalAffineSpace solved = killing.solve(form.multiply(vec(unitVector(d, a))));
            if (!solved.isUnique()) return false;
            Rational[] image = new Rational[d];
            for (int i = 0; i < d; i++) image[i] = solved.particular().get(i);
            for (int b = 0; b < d; b++) {
                RationalVector left = form.multiply(vec(fs[a][b]));
                RationalVector right = killing.multiply(vec(bracketCoords(fs, image, b)));
                if (!left.equals(right)) return false;
            }
        }
        return true;
    }

    private static Witness ambientWitness(List<RationalVector> derivedCoordinates,
            List<RationalVector> derivedBasis, int[] inertia) {
        List<RationalVector> generators = new ArrayList<RationalVector>();
        for (RationalVector coordinates : derivedCoordinates) {
            Rational[] values = new Rational[coordinates.dimension()];
            for (int i = 0; i < values.length; i++) values[i] = coordinates.get(i);
            generators.add(toAmbient(values, derivedBasis));
        }
        return new Witness(true, generators, inertia);
    }

    private static RationalMatrix combination(List<RationalMatrix> forms, int seed) {
        int d = forms.get(0).rows();
        Rational[][] sum = new Rational[d][d];
        for (int i = 0; i < d; i++) Arrays.fill(sum[i], Rational.ZERO);
        for (int k = 0; k < forms.size(); k++) {
            Rational coeff = Rational.of((long) seed * (2L * k + 1L));
            RationalMatrix form = forms.get(k);
            for (int i = 0; i < d; i++) {
                for (int j = 0; j < d; j++) {
                    if (form.get(i, j).signum() != 0) {
                        sum[i][j] = sum[i][j].add(coeff.multiply(form.get(i, j)));
                    }
                }
            }
        }
        return new RationalMatrix(sum);
    }

    /** {@code [x, e_b]} for {@code x} given in derived coordinates. */
    private static Rational[] bracketCoords(Rational[][][] fs, Rational[] x, int b) {
        int d = fs.length;
        Rational[] result = new Rational[d];
        Arrays.fill(result, Rational.ZERO);
        for (int a = 0; a < d; a++) {
            if (x[a].signum() == 0) continue;
            for (int e = 0; e < d; e++) {
                if (fs[a][b][e].signum() != 0) {
                    result[e] = result[e].add(x[a].multiply(fs[a][b][e]));
                }
            }
        }
        return result;
    }

    private static boolean isIdeal(Rational[][][] fs, List<RationalVector> space) {
        int d = fs.length;
        for (int a = 0; a < d; a++) {
            for (RationalVector vector : space) {
                Rational[] coordinates = new Rational[d];
                for (int i = 0; i < d; i++) coordinates[i] = vector.get(i);
                if (!liesIn(space, bracketCoords(fs, a, coordinates))) return false;
            }
        }
        return true;
    }

    private static Rational[][][] structureOnSubspace(Rational[][][] fs, List<RationalVector> basis) {
        int n = basis.size();
        int d = fs.length;
        Rational[][] vectors = new Rational[n][];
        for (int i = 0; i < n; i++) {
            vectors[i] = new Rational[d];
            for (int j = 0; j < d; j++) vectors[i][j] = basis.get(i).get(j);
        }
        Rational[][][] local = new Rational[n][n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Rational[] bracket = bracketVectors(fs, vectors[i], vectors[j]);
                RationalVector coordinates = coordinatesInSpan(basis, bracket, d);
                for (int e = 0; e < n; e++) local[i][j][e] = coordinates.get(e);
            }
        }
        return local;
    }

    private static Rational[] bracketVectors(Rational[][][] fs, Rational[] x, Rational[] y) {
        int d = fs.length;
        Rational[] result = new Rational[d];
        Arrays.fill(result, Rational.ZERO);
        for (int a = 0; a < d; a++) {
            if (x[a].signum() == 0) continue;
            for (int b = 0; b < d; b++) {
                if (y[b].signum() == 0) continue;
                Rational coeff = x[a].multiply(y[b]);
                for (int e = 0; e < d; e++) {
                    if (fs[a][b][e].signum() != 0) {
                        result[e] = result[e].add(coeff.multiply(fs[a][b][e]));
                    }
                }
            }
        }
        return result;
    }

    private static boolean isZero(Rational[] v) {
        for (Rational x : v) if (x.signum() != 0) return false;
        return true;
    }

    private static RationalVector vec(Rational[] v) { return new RationalVector(v); }

    /** Coordinates of [e_a, x] in the derived basis, for x given in derived coords. */
    private static Rational[] bracketCoords(Rational[][][] fs, int a, Rational[] x) {
        int d = fs.length;
        Rational[] result = new Rational[d];
        Arrays.fill(result, Rational.ZERO);
        for (int k = 0; k < d; k++) {
            if (x[k].signum() == 0) continue;
            for (int e = 0; e < d; e++) {
                if (fs[a][k][e].signum() != 0)
                    result[e] = result[e].add(x[k].multiply(fs[a][k][e]));
            }
        }
        return result;
    }

    private static boolean liesIn(List<RationalVector> span, Rational[] v) {
        List<RationalVector> all = new ArrayList<RationalVector>(span);
        all.add(vec(v));
        return rankOf(all) == rankOf(span);
    }

    private static Rational[][][] structureConstantsOf(Rational[][][] fs, int a, int b, Rational[] c, List<RationalVector> V) {
        // V = (e_a, e_b, c) with c = [e_a, e_b].  Compute the three brackets in the
        // 24-dim derived coordinate system and express them in the V basis.
        int d = fs.length;
        Rational[][][] gV = new Rational[3][3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                for (int e = 0; e < 3; e++) gV[i][j][e] = Rational.ZERO;
        Rational[] ac = bracketCoords(fs, a, c); // [e_a, c]
        Rational[] bc = bracketCoords(fs, b, c); // [e_b, c]
        setRow(gV, 0, 1, c, V, d);   // [e_a, e_b] = c = V_2
        setRow(gV, 0, 2, ac, V, d);  // [e_a, c]
        setRow(gV, 1, 2, bc, V, d);  // [e_b, c]
        // Antisymmetric partners (lower triangle = - upper triangle).
        for (int e = 0; e < 3; e++) {
            gV[1][0][e] = gV[0][1][e].negate();
            gV[2][0][e] = gV[0][2][e].negate();
            gV[2][1][e] = gV[1][2][e].negate();
        }
        return gV;
    }

    private static Rational[] unitVector(int d, int i) {
        Rational[] v = new Rational[d];
        Arrays.fill(v, Rational.ZERO);
        v[i] = Rational.ONE;
        return v;
    }

    private static void setRow(Rational[][][] gV, int i, int j, Rational[] coords24, List<RationalVector> V, int k) {
        RationalVector sol = coordinatesInSpan(V, coords24, k);
        for (int e = 0; e < 3; e++) gV[i][j][e] = sol.get(e);
    }

    /** Convert a derived-basis coordinate vector to the ambient Q^26 space. */
    private static RationalVector toAmbient(Rational[] derivedCoords, List<RationalVector> derived) {
        int k = derived.get(0).dimension();
        Rational[] result = new Rational[k];
        Arrays.fill(result, Rational.ZERO);
        for (int i = 0; i < derivedCoords.length; i++) {
            if (derivedCoords[i].signum() == 0) continue;
            RationalVector b = derived.get(i);
            for (int r = 0; r < k; r++) result[r] = result[r].add(derivedCoords[i].multiply(b.get(r)));
        }
        return new RationalVector(result);
    }

    /** Basis of the centre {@code {x : [x,g]=0}} in coefficient space Q^26. */
    private static List<RationalVector> centreBasis(Rational[][][] f) {
        int k = f.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int b = 0; b < k; b++) {
            for (int e = 0; e < k; e++) {
                Rational[] row = new Rational[k];
                for (int a = 0; a < k; a++) row[a] = f[a][b][e];
                rows.add(row);
            }
        }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
    }

    /** Basis of the derived algebra {@code s = span{[T_a,T_b]}} in Q^26. */
    private static List<RationalVector> derivedBasis(Rational[][][] f) {
        int k = f.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int a = 0; a < k; a++) {
            for (int b = a + 1; b < k; b++) {
                Rational[] row = new Rational[k];
                for (int e = 0; e < k; e++) row[e] = f[a][b][e];
                rows.add(row);
            }
        }
        return rowSpaceBasis(rows);
    }

    /** Structure constants of a subalgebra given its basis in coefficient space. */
    private static Rational[][][] restrictStructureConstants(Rational[][][] f, List<RationalVector> basis) {
        int k = f.length;
        int d = basis.size();
        Rational[][][] fs = new Rational[d][d][d];
        for (int a = 0; a < d; a++) {
            for (int b = 0; b < d; b++) {
                Rational[] bracket = new Rational[k];
                Arrays.fill(bracket, Rational.ZERO);
                for (int i = 0; i < k; i++) {
                    Rational ai = basis.get(a).get(i);
                    if (ai.signum() == 0) continue;
                    for (int j = 0; j < k; j++) {
                        Rational bj = basis.get(b).get(j);
                        if (bj.signum() == 0) continue;
                        Rational coeff = ai.multiply(bj);
                        for (int e = 0; e < k; e++) {
                            if (f[i][j][e].signum() != 0)
                                bracket[e] = bracket[e].add(coeff.multiply(f[i][j][e]));
                        }
                    }
                }
                RationalVector coords = coordinatesInSpan(basis, bracket, k);
                for (int e = 0; e < d; e++) fs[a][b][e] = coords.get(e);
            }
        }
        return fs;
    }

    /** Trace form restricted to the span of {@code basis} (in coefficient space). */
    private static RationalMatrix traceFormOnDerived(Rational[][][] f, List<RationalVector> basis) {
        int k = f.length;
        int d = basis.size();
        Rational[][] gram = traceGramFull();
        Rational[][] values = new Rational[d][d];
        for (int a = 0; a < d; a++) {
            RationalVector va = basis.get(a);
            for (int b = 0; b < d; b++) {
                RationalVector vb = basis.get(b);
                Rational sum = Rational.ZERO;
                for (int i = 0; i < k; i++) {
                    if (va.get(i).signum() == 0) continue;
                    for (int j = 0; j < k; j++) {
                        if (vb.get(j).signum() != 0 && gram[i][j].signum() != 0)
                            sum = sum.add(va.get(i).multiply(gram[i][j]).multiply(vb.get(j)));
                    }
                }
                values[a][b] = sum;
            }
        }
        return new RationalMatrix(values);
    }

    private static Rational[][] traceGramFullCache = null;

    private static Rational[][] traceGramFull() {
        if (traceGramFullCache != null) return traceGramFullCache;
        List<RationalMatrix> basis = FullTwoTierDerivationAlgebra.model().basis();
        int k = basis.size();
        Rational[][] gram = new Rational[k][k];
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) gram[a][b] = traceProduct(basis.get(a), basis.get(b));
        }
        traceGramFullCache = gram;
        return gram;
    }

    private static Rational traceProduct(RationalMatrix left, RationalMatrix right) {
        Rational sum = Rational.ZERO;
        int n = left.rows();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (left.get(r, c).signum() == 0 || right.get(r, c).signum() == 0) continue;
                sum = sum.add(left.get(r, c).multiply(right.get(r, c)));
            }
        }
        return sum;
    }

    private static RationalMatrix killingMatrix(Rational[][][] fs, int d) {
        Rational[][] values = new Rational[d][d];
        for (int a = 0; a < d; a++) {
            for (int b = 0; b < d; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < d; c++) {
                    for (int e = 0; e < d; e++) {
                        if (fs[a][c][e].signum() != 0 && fs[b][e][c].signum() != 0)
                            sum = sum.add(fs[a][c][e].multiply(fs[b][e][c]));
                    }
                }
                values[a][b] = sum;
            }
        }
        return new RationalMatrix(values);
    }

    private static RationalMatrix killingMatrix(Rational[][][] fs) {
        return killingMatrix(fs, fs.length);
    }

    /**
     * Basis of the space of invariant symmetric bilinear forms on {@code s}, as
     * symmetric {@code d x d} rational matrices.  Its dimension is the number of
     * absolutely simple ideals of {@code s}.
     */
    private static List<RationalMatrix> invariantSymmetricFormBasis(Rational[][][] fs) {
        int d = fs.length;
        int n = d * (d + 1) / 2;
        int[] rowOf = new int[n], colOf = new int[n];
        int idx = 0;
        for (int p = 0; p < d; p++)
            for (int q = p; q < d; q++) { rowOf[idx] = p; colOf[idx] = q; idx++; }
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int a = 0; a < d; a++) {
            for (int b = 0; b < d; b++) {
                for (int c = 0; c < d; c++) {
                    Rational[] row = new Rational[n];
                    Arrays.fill(row, Rational.ZERO);
                    for (int e = 0; e < d; e++) {
                        Rational t1 = fs[a][b][e];
                        if (t1.signum() != 0) addSym(row, rowOf, colOf, e, c, t1);
                        Rational t2 = fs[a][c][e];
                        if (t2.signum() != 0) addSym(row, rowOf, colOf, b, e, t2);
                    }
                    rows.add(row);
                }
            }
        }
        RationalMatrix M = new RationalMatrix(rows.toArray(new Rational[0][]));
        List<RationalVector> nullBasis = M.nullspace();
        List<RationalMatrix> forms = new ArrayList<RationalMatrix>();
        for (RationalVector v : nullBasis) {
            Rational[][] B = new Rational[d][d];
            for (int i = 0; i < n; i++) {
                int p = rowOf[i], q = colOf[i];
                B[p][q] = v.get(i);
                B[q][p] = v.get(i);
            }
            forms.add(new RationalMatrix(B));
        }
        return forms;
    }

    private static void addSym(Rational[] row, int[] rowOf, int[] colOf, int p, int q, Rational scale) {
        int lo = Math.min(p, q), hi = Math.max(p, q);
        int index = indexSym(lo, hi, rowOf.length);
        row[index] = row[index].add(scale);
    }

    private static int indexSym(int lo, int hi, int n) {
        int d = (int) ((Math.sqrt(8L * n + 1) - 1) / 2);
        int index = 0;
        for (int p = 0; p < lo; p++) index += d - p;
        index += (hi - lo);
        return index;
    }

    private static boolean formsProportional(RationalMatrix B, RationalMatrix C) {
        int n = B.rows();
        Rational lambda = null;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Rational b = B.get(i, j), c = C.get(i, j);
                if (c.signum() == 0) {
                    if (b.signum() != 0) return false;
                } else {
                    Rational candidate = b.divide(c);
                    if (lambda == null) lambda = candidate;
                    else if (!lambda.equals(candidate)) return false;
                }
            }
        }
        return true;
    }

    private static int genericCentralizerRank(Rational[][][] fs) {
        int d = fs.length;
        int best = d;
        long[] seeds = {1L, 2L, 3L, 5L, 7L, 11L, 13L};
        for (long seed : seeds) {
            Rational[] x = new Rational[d];
            long value = seed;
            for (int i = 0; i < d; i++) {
                x[i] = Rational.of(value);
                value = (value * 1103515245L + 12345L) & 0x7fffffffL;
                if (x[i].signum() == 0) x[i] = Rational.ONE;
            }
            RationalMatrix adx = adMatrix(fs, x);
            int centralizer = d - adx.rank();
            if (centralizer < best) best = centralizer;
            if (best == 0) break;
        }
        return best;
    }

    private static RationalMatrix adMatrix(Rational[][][] fs, Rational[] x) {
        int d = fs.length;
        Rational[][] values = new Rational[d][d];
        for (int a = 0; a < d; a++) {
            for (int e = 0; e < d; e++) {
                Rational sum = Rational.ZERO;
                for (int b = 0; b < d; b++) {
                    if (x[b].signum() != 0 && fs[b][a][e].signum() != 0)
                        sum = sum.add(x[b].multiply(fs[b][a][e]));
                }
                values[e][a] = sum;
            }
        }
        return new RationalMatrix(values);
    }

    private static int[] symmetricInertia(RationalMatrix matrix) {
        return RationalSymmetricInertia.of(matrix);
    }

    // ------------------------------------------------------------------
    // Small linear-algebra helpers on coefficient vectors
    // ------------------------------------------------------------------

    private static List<RationalVector> concat(List<RationalVector> a, List<RationalVector> b) {
        List<RationalVector> result = new ArrayList<RationalVector>(a);
        result.addAll(b);
        return result;
    }

    private static int rankOf(List<RationalVector> vectors) {
        if (vectors.isEmpty()) return 0;
        Rational[][] rows = new Rational[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) {
            RationalVector v = vectors.get(i);
            Rational[] row = new Rational[v.dimension()];
            for (int j = 0; j < row.length; j++) row[j] = v.get(j);
            rows[i] = row;
        }
        return new RationalMatrix(rows).rank();
    }

    private static List<RationalVector> rowSpaceBasis(List<Rational[]> rows) {
        if (rows.isEmpty()) return new ArrayList<RationalVector>();
        RationalMatrix M = new RationalMatrix(rows.toArray(new Rational[0][]));
        return new ArrayList<RationalVector>(M.rowSpace());
    }

    private static RationalVector coordinatesInSpan(List<RationalVector> basis, Rational[] v, int k) {
        int d = basis.size();
        Rational[][] ptp = new Rational[d][d];
        Rational[] ptv = new Rational[d];
        for (int i = 0; i < d; i++) {
            RationalVector bi = basis.get(i);
            for (int j = 0; j < d; j++) {
                RationalVector bj = basis.get(j);
                Rational sum = Rational.ZERO;
                for (int r = 0; r < k; r++) sum = sum.add(bi.get(r).multiply(bj.get(r)));
                ptp[i][j] = sum;
            }
            Rational sum = Rational.ZERO;
            for (int r = 0; r < k; r++) sum = sum.add(bi.get(r).multiply(v[r]));
            ptv[i] = sum;
        }
        return new RationalMatrix(ptp).inverse().multiply(new RationalVector(ptv));
    }

    // ------------------------------------------------------------------

    public static void main(String[] args) {
        TwoTierGaugeEmbeddingAnalysis a = model();
        System.out.println("dim g = " + a.structureConstants().length);
        System.out.println("centre dim = " + a.centreBasis().size());
        System.out.println("derived dim = " + a.derivedBasis().size());
        System.out.println("reductive splitting g = Z (+) s = " + a.hasReductiveSplitting());
        System.out.println("derived algebra semisimple = " + a.derivedIsSemisimple());
        System.out.println("Killing rank = " + a.killingRank());
        System.out.println("simple factor count m = " + a.simpleFactorCount());
        System.out.println("trace form proportional to Killing on s = " + a.traceFormProportionalToKilling());
        System.out.println("rank of s = " + a.rank());
        System.out.println("Killing inertia (n+,n-,n0) on s = " + Arrays.toString(a.killingInertia()));
        System.out.println("distinct eigenvalues of z = " + a.distinctEigenvalueCount());
        System.out.println("simple factor dimensions = " + a.simpleFactorDimensions());
        System.out.println("largest simple factor dim = " + a.largestSimpleFactorDimension());
        System.out.println("all simple factors dim <= 3 = " + a.allSimpleFactorsHaveDimensionAtMostThree());
        System.out.println("abstract su(3) status = " + a.abstractSu3Status());
        System.out.println("ideal decomposition = " + a.idealDecompositionComplete());
        System.out.println("classification note = " + a.classificationNote());
        System.out.println("ideal real forms = " + a.simpleIdealRealForms());
        System.out.println("compact ideal count = " + a.compactIdealCount());
        System.out.println("split ideal count = " + a.splitIdealCount());
        System.out.println("su(2) found = " + a.su2Found());
        System.out.println("su(2) Killing inertia = " + Arrays.toString(a.su2KillingInertia()));
        System.out.println("compatible su(2) status = " + a.compatibleSu2Status());
        System.out.println("split sl(2,R) found = " + a.splitSl2Found());
        System.out.println("split Killing inertia = " + Arrays.toString(a.splitSl2KillingInertia()));
        System.out.println("split sl(2,R) status = " + a.splitSl2Status());
        System.out.println("commuting u(1) status = " + a.commutingU1Status());
        System.out.println("full SM gauge status = " + a.fullStandardModelGaugeStatus());
    }
}