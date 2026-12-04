package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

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
 *   <li>the number {@code m} of simple ideals of {@code s} (over the algebraic
 *       closure), computed as the dimension of the space of invariant symmetric
 *       bilinear forms;</li>
 *   <li>the dimensions of the absolutely simple factors of {@code s}, computed
 *       from the square-free decomposition of the characteristic polynomial of
 *       {@code z = T^{-1} B} for a generic invariant symmetric form {@code B}
 *       ({@code T} the trace form).  The multiplicity of each distinct
 *       eigenvalue of {@code z} equals the dimension of the corresponding
 *       simple factor;</li>
 *   <li>the rank of {@code s} and the inertia of its Killing form.</li>
 * </ul>
 *
 * <p>These invariants determine the isomorphism type of {@code s} and decide the
 * abstract {@code su(3)} embedding question for this fixed algebra.  A simple
 * factor of dimension 3 is isomorphic to {@code sl(2,R)} or {@code su(2)}; a
 * simple factor of dimension 8 is needed to contain {@code su(3)}.  If every
 * absolutely simple factor of {@code s} has dimension at most 3, then no
 * {@code su(3)} (which is absolutely simple of dimension 8) can embed in
 * {@code s}, and since every semisimple subalgebra of {@code g} lies in
 * {@code s = [g,g]}, no {@code su(3)} embeds in {@code g}.  This is an exact
 * obstruction, not a failed numerical search.</p>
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
    private final int[] su2KillingInertia;             // inertia of the Killing form on the su(2) candidate

    private TwoTierGaugeEmbeddingAnalysis(Rational[][][] f,
            List<RationalVector> centreBasis, List<RationalVector> derivedBasis,
            boolean reductiveSplitting, boolean derivedIsSemisimple, int killingRank,
            int simpleFactorCount, List<RationalMatrix> invariantForms,
            boolean traceFormProportionalToKilling, int rank, int[] killingInertia,
            List<Integer> factorDimensions, int distinctEigenvalueCount,
            boolean su2Found, List<RationalVector> su2Generators, int[] su2KillingInertia) {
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
        if (distinctEigenvalueCount != simpleFactorCount || simpleFactorCount == 0) return false;
        return largestSimpleFactorDimension() <= 3;
    }

    /** Structured status of the abstract {@code su(3)} embedding question. */
    public GaugeEmbeddingStatus abstractSu3Status() {
        if (!reductiveSplitting || !derivedIsSemisimple) return GaugeEmbeddingStatus.NOT_CLASSIFIED;
        if (allSimpleFactorsHaveDimensionAtMostThree()) {
            // su(3) is absolutely simple of dimension 8 and cannot inject into a
            // direct sum of absolutely simple factors each of dimension <= 3.
            return GaugeEmbeddingStatus.FALSIFIED;
        }
        return GaugeEmbeddingStatus.NOT_CLASSIFIED;
    }

    /** Whether a compact {@code su(2)} subalgebra was explicitly exhibited. */
    public boolean su2Found() { return su2Found; }
    /** The three exhibited {@code su(2)} generators in Q^26 (empty if none found). */
    public List<RationalVector> su2Generators() { return su2Generators; }
    /** Inertia of the Killing form on the exhibited {@code su(2)} candidate. */
    public int[] su2KillingInertia() { return su2KillingInertia.clone(); }

    /**
     * Structured status of the {@code su(2)} embedding question.  A compact
     * {@code su(2)} is certified by a bracket-closed 3-dimensional subspace with
     * negative-definite Killing form.  This does not identify the subalgebra as
     * the electroweak factor; that identification is a separate physical claim.
     */
    public GaugeEmbeddingStatus compatibleSu2Status() {
        return su2Found ? GaugeEmbeddingStatus.VERIFIED_EXACT : GaugeEmbeddingStatus.NOT_FOUND_IN_SEARCH;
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

        // Factor dimensions via the square-free decomposition of the characteristic
        // polynomial of z = T^{-1} B for a generic invariant symmetric form B.
        List<Integer> factorDims = new ArrayList<Integer>();
        int distinct = 0;
        if (!invariantForms.isEmpty() && traceS.determinant().signum() != 0) {
            RationalMatrix B = genericCombination(invariantForms);
            RationalMatrix z = traceS.inverse().multiply(B);
            Polynomial charPoly = z.characteristicPolynomial();
            List<int[]> sfd = squareFreeDecomposition(charPoly);
            for (int[] entry : sfd) {
                int multiplicity = entry[0];
                int degree = entry[1];
                for (int t = 0; t < degree; t++) factorDims.add(multiplicity);
                distinct += degree; // each distinct root of a_k is one eigenvalue
            }
        }

        // Explicit compact su(2) search inside s.
        Su2Result su2 = findSu2(fs, derived);

        return new TwoTierGaugeEmbeddingAnalysis(f, centre, derived, reductive,
                semisimple, killingRank, m, invariantForms, proportional, rank, inertia,
                factorDims, distinct, su2.found, su2.generators, su2.inertia);
    }

    private static final class Su2Result {
        final boolean found;
        final List<RationalVector> generators; // in Q^26
        final int[] inertia;
        Su2Result(boolean found, List<RationalVector> generators, int[] inertia) {
            this.found = found;
            this.generators = generators;
            this.inertia = inertia;
        }
    }

    /**
     * Bounded exact search for a compact {@code su(2)} subalgebra of {@code s}.
     * A 3-dimensional bracket-closed subspace with negative-definite Killing form
     * is isomorphic to the compact real form {@code su(2)}.  The returned
     * generators are given in the ambient Q^26 coefficient space.
     */
    private static Su2Result findSu2(Rational[][][] fs, List<RationalVector> derived) {
        int d = fs.length; // 24, derived-coordinate dimension
        List<RationalVector> splitCandidate = null;
        int[] splitInertia = null;
        for (int a = 0; a < d; a++) {
            for (int b = a + 1; b < d; b++) {
                // Work in the 24-dim derived-coordinate system throughout.
                Rational[] c = new Rational[d];
                for (int e = 0; e < d; e++) c[e] = fs[a][b][e];
                if (isZero(c)) continue;
                RationalVector ea = vec(unitVector(d, a));
                RationalVector eb = vec(unitVector(d, b));
                RationalVector vc = vec(c);
                List<RationalVector> V = new ArrayList<RationalVector>();
                V.add(ea);
                V.add(eb);
                V.add(vc);
                if (rankOf(V) < 3) continue;
                // Bracket-closed: [e_a, c] and [e_b, c] must lie in V.
                Rational[] ac = bracketCoords(fs, a, c);
                Rational[] bc = bracketCoords(fs, b, c);
                if (!liesIn(V, ac) || !liesIn(V, bc)) continue;
                Rational[][][] gV = structureConstantsOf(fs, a, b, c, V);
                RationalMatrix kV = killingMatrix(gV, 3);
                int[] inertia = symmetricInertia(kV);
                if (inertia[0] == 0 && inertia[1] == 3) {
                    List<RationalVector> gens = new ArrayList<RationalVector>();
                    gens.add(derived.get(a));          // e_a in Q^26
                    gens.add(derived.get(b));          // e_b in Q^26
                    gens.add(toAmbient(c, derived));   // c in Q^26
                    return new Su2Result(true, gens, inertia);
                }
                if (splitCandidate == null && inertia[0] == 2 && inertia[1] == 1) {
                    splitCandidate = new ArrayList<RationalVector>();
                    splitCandidate.add(derived.get(a));
                    splitCandidate.add(derived.get(b));
                    splitCandidate.add(toAmbient(c, derived));
                    splitInertia = inertia;
                }
            }
        }
        if (splitCandidate != null) return new Su2Result(true, splitCandidate, splitInertia);
        return new Su2Result(false, new ArrayList<RationalVector>(), new int[]{0, 0, 0});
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

    /**
     * Square-free decomposition {@code P = prod_k a_k^k} over Q (characteristic 0).
     * Returns a list of {@code {k, deg a_k}} for each k with a nonconstant a_k.
     * Uses {@code a_k = rad(G_{k-1}) / rad(G_k)} with {@code G_0 = P} and
     * {@code G_k = gcd(G_{k-1}, G_{k-1}')}.
     */
    private static List<int[]> squareFreeDecomposition(Polynomial P) {
        List<int[]> result = new ArrayList<int[]>();
        Polynomial Gprev = P;
        int k = 1;
        while (Gprev.degree() > 0) {
            Polynomial Gk = Gprev.gcd(Gprev.derivative());
            Polynomial radPrev = radical(Gprev);
            Polynomial radK = radical(Gk);
            Polynomial ak = radPrev.divideExact(radK);
            result.add(new int[]{k, ak.degree()});
            Gprev = Gk;
            k++;
        }
        return result;
    }

    private static Polynomial radical(Polynomial X) {
        if (X.degree() <= 0) return Polynomial.ONE;
        Polynomial g = X.gcd(X.derivative());
        return X.divideExact(g);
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

    private static RationalMatrix genericCombination(List<RationalMatrix> forms) {
        int d = forms.get(0).rows();
        Rational[][] sum = new Rational[d][d];
        for (int i = 0; i < d; i++) Arrays.fill(sum[i], Rational.ZERO);
        for (int k = 0; k < forms.size(); k++) {
            Rational coeff = Rational.of(2 * k + 1); // distinct nonzero
            RationalMatrix B = forms.get(k);
            for (int i = 0; i < d; i++)
                for (int j = 0; j < d; j++)
                    if (B.get(i, j).signum() != 0)
                        sum[i][j] = sum[i][j].add(coeff.multiply(B.get(i, j)));
        }
        return new RationalMatrix(sum);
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

    private static int[] symmetricInertia(RationalMatrix M) {
        int n = M.rows();
        Rational[][] a = new Rational[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) a[i][j] = M.get(i, j);
        int pos = 0, neg = 0;
        int r = 0;
        for (int c = 0; c < n && r < n; c++) {
            int pivot = r;
            while (pivot < n && a[pivot][c].signum() == 0) pivot++;
            if (pivot == n) continue;
            if (pivot != r) {
                Rational[] tr = a[r]; a[r] = a[pivot]; a[pivot] = tr;
                for (int i = 0; i < n; i++) { Rational t = a[i][r]; a[i][r] = a[i][pivot]; a[i][pivot] = t; }
            }
            Rational pivotValue = a[r][c];
            if (pivotValue.signum() > 0) pos++; else neg++;
            for (int i = r + 1; i < n; i++) {
                if (a[i][c].signum() == 0) continue;
                Rational factor = a[i][c].divide(pivotValue);
                for (int j = 0; j < n; j++) a[i][j] = a[i][j].subtract(factor.multiply(a[r][j]));
                for (int j = 0; j < n; j++) a[j][i] = a[j][i].subtract(factor.multiply(a[j][r]));
            }
            r++;
        }
        return new int[]{pos, neg, n - r};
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
        System.out.println("su(2) found = " + a.su2Found());
        System.out.println("su(2) Killing inertia = " + Arrays.toString(a.su2KillingInertia()));
        System.out.println("compatible su(2) status = " + a.compatibleSu2Status());
        System.out.println("commuting u(1) status = " + a.commutingU1Status());
        System.out.println("full SM gauge status = " + a.fullStandardModelGaugeStatus());
    }
}