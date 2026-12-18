package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 69 Blocks D/E (T2873-T2894, T2908-T2913): the exact real-form computation on the bi-Cayley hermitian triple W = O_C^2.
 * <ol>
 *   <li>k = inn_R(W) = real span of D(a,b)-D(b,a) and i(D(a,b)+D(b,a)) (skew-Hermitian; real dimension computed).</li>
 *   <li>Minimal tripotent e1 = (u,0), u = (1 + i e_1)/2, and a colinear minimal tripotent e2 = (0,u) in W_1/2(e1).</li>
 *   <li>g' = {A in k : tr A = 0, A e1 in C e1};  g'' = {A in g' : tr(P_1/2(e1) A) = 0, A e2 in C e2}. All conditions are REAL-linear
 *       (A -> A-dagger is antilinear), so they are solved on the realified rational carrier.</li>
 *   <li>Joint Peirce sectors P_j(e2) P_i(e1), invariance, pairwise Hom spaces, centre eigenvalues, the su(3)/su(2) ideals, colour
 *       triality by explicit intertwiners, and the kernel of SU(3) x SU(2) x U(1) -> GL(W).</li>
 * </ol>
 * Nothing is fitted: hypercharge ratios are eigenvalues of the computed centre element.
 */
public final class BiCayleyStandardModelChain implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int N = 16;
    public final JordanPairStructure pair = ExceptionalJordanPairs.biCayleyPair();
    public final RationalComplex[] e1, e2;
    public final List<RationalComplex[][]> k = new ArrayList<>();       // complex form of a real basis of k
    public final List<RationalComplex[][]> gPrime, gDoublePrime;
    public final JordanTripleAnalysis.Peirce peirce1, peirce2;
    public final RationalComplex[][] gram;

    private static volatile BiCayleyStandardModelChain instance;
    public static BiCayleyStandardModelChain get() { BiCayleyStandardModelChain c = instance; if (c == null) { c = new BiCayleyStandardModelChain(); instance = c; } return c; }
    /** Session 88 (T6067): real basis of k = inn_R(W), computed once (same order as the Session 69 constructor) and shared by every W-native chain. */
    private static volatile List<RationalComplex[][]> K_W;
    private static synchronized List<RationalComplex[][]> kW(JordanPairStructure pair) { if (K_W != null) return K_W; List<RationalComplex[][]> k = new ArrayList<>(); RationalEchelon e = new RationalEchelon(2 * N * N);
        for (int a = 0; a < N; a++) for (int b = 0; b < N; b++) {
            RationalComplex[][] dab = pair.hermD(Qi.unit(N, a), Qi.unit(N, b)), dba = pair.hermD(Qi.unit(N, b), Qi.unit(N, a));
            RationalComplex[][] x = Qi.sub(dab, dba), y = Qi.scale(Qi.add(dab, dba), Qi.I);
            if (e.add(Qi.flattenRealified(x))) k.add(x);
            if (e.add(Qi.flattenRealified(y))) k.add(y);
        }
        K_W = Collections.unmodifiableList(k); return K_W; }

    private BiCayleyStandardModelChain() {
        this(ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1, 1), mathematics.numbers.Bioctonion.ZERO),
             ExceptionalJordanPairs.column(mathematics.numbers.Bioctonion.ZERO, ExceptionalJordanPairs.halfIdempotent(1, 1)), null, null, null, null);
    }
    /**
     * Session 88 general constructor (T6067). W-native when kIn == null (k = inn_R(W), Peirce from the Jordan triple, trace gram); otherwise a module model
     * (the Clifford model S+ of Session88Clifford) supplying its own real basis of k, Peirce data of e1 / e2 and hermitian gram. The defining conditions of g' and g''
     * are exactly those of the Session 69 chain; get() is this constructor at the Session 69 fixed pair.
     */
    private BiCayleyStandardModelChain(RationalComplex[] e1, RationalComplex[] e2, List<RationalComplex[][]> kIn, JordanTripleAnalysis.Peirce p1, JordanTripleAnalysis.Peirce p2, RationalComplex[][] gramIn) {
        need(e1 != null && e2 != null && e1.length == N && e2.length == N, "chain input: two vectors of length 16");
        this.e1 = e1.clone(); this.e2 = e2.clone();
        gram = gramIn == null ? pair.traceGram() : gramIn;
        k.addAll(kIn == null ? kW(pair) : kIn);
        peirce1 = p1 == null ? JordanTripleAnalysis.peirce(pair, this.e1) : p1; peirce2 = p2 == null ? JordanTripleAnalysis.peirce(pair, this.e2) : p2;
        // g'
        List<Rational[]> cond = new ArrayList<>();
        addComplexCondition(cond, k, a -> Qi.trace(a));
        addVectorCondition(cond, k, a -> Qi.sub(Qi.apply(a, this.e1), project(Qi.apply(a, this.e1), this.e1)));
        gPrime = combine(k, RationalEchelon.nullspace(cond, k.size()));
        List<Rational[]> cond2 = new ArrayList<>();
        addComplexCondition(cond2, gPrime, a -> Qi.trace(Qi.mul(peirce1.pHalf, a)));
        addVectorCondition(cond2, gPrime, a -> Qi.sub(Qi.apply(a, this.e2), project(Qi.apply(a, this.e2), this.e2)));
        gDoublePrime = combine(gPrime, RationalEchelon.nullspace(cond2, gPrime.size()));
    }
    private static void need(boolean b, String m) { if (!b) throw MathFailure.invalid(m); }
    /**
     * Session 88 (T6067): the chain at an arbitrary W-native pair. Requires e1, e2 minimal tripotents (Peirce dims (1, 10, 5)) with e2 in W_1/2(e1) (colinear);
     * otherwise MathFailure. No fixed coordinates are used.
     */
    public static BiCayleyStandardModelChain of(RationalComplex[] e1, RationalComplex[] e2) {
        JordanPairStructure pair = ExceptionalJordanPairs.biCayleyPair();
        JordanTripleAnalysis.Peirce a = JordanTripleAnalysis.peirce(pair, e1), b = JordanTripleAnalysis.peirce(pair, e2);
        need(a.dim1 == 1 && a.dimHalf == 10 && a.dim0 == 5, "e1 is not a minimal tripotent");
        need(b.dim1 == 1 && b.dimHalf == 10 && b.dim0 == 5, "e2 is not a minimal tripotent");
        need(Qi.equal(Qi.apply(a.pHalf, e2), e2), "e2 is not colinear with e1 (e2 not in W_1/2(e1))");
        return new BiCayleyStandardModelChain(e1, e2, null, a, b, null);
    }
    /** Session 88 (T6067): the chain in a 16-dimensional module model (k basis, Peirce data, hermitian gram supplied and checked by the caller). */
    public static BiCayleyStandardModelChain ofModel(List<RationalComplex[][]> kBasis, RationalComplex[] e1, RationalComplex[] e2, JordanTripleAnalysis.Peirce p1, JordanTripleAnalysis.Peirce p2, RationalComplex[][] gram) {
        need(kBasis != null && !kBasis.isEmpty() && p1 != null && p2 != null && gram != null, "ofModel: complete model data");
        need(p1.dim1 == 1 && p2.dim1 == 1, "ofModel: minimal (rank-one) inputs");
        need(Qi.equal(Qi.apply(p1.pHalf, e2), e2), "ofModel: e2 not colinear with e1");
        return new BiCayleyStandardModelChain(e1, e2, kBasis, p1, p2, gram);
    }
    interface ScalarMap { RationalComplex apply(RationalComplex[][] a); }
    interface VectorMap { RationalComplex[] apply(RationalComplex[][] a); }
    private static void addComplexCondition(List<Rational[]> rows, List<RationalComplex[][]> basis, ScalarMap f) {
        Rational[] re = new Rational[basis.size()], im = new Rational[basis.size()];
        for (int m = 0; m < basis.size(); m++) { RationalComplex z = f.apply(basis.get(m)); re[m] = z.real; im[m] = z.imaginary; }
        rows.add(re); rows.add(im);
    }
    private static void addVectorCondition(List<Rational[]> rows, List<RationalComplex[][]> basis, VectorMap f) {
        List<RationalComplex[]> vals = new ArrayList<>(); for (RationalComplex[][] a : basis) vals.add(f.apply(a));
        int n = vals.get(0).length;
        for (int i = 0; i < n; i++) { Rational[] re = new Rational[basis.size()], im = new Rational[basis.size()]; for (int m = 0; m < basis.size(); m++) { re[m] = vals.get(m)[i].real; im[m] = vals.get(m)[i].imaginary; } rows.add(re); rows.add(im); }
    }
    private static List<RationalComplex[][]> combine(List<RationalComplex[][]> basis, List<Rational[]> coeffs) {
        List<RationalComplex[][]> out = new ArrayList<>();
        for (Rational[] c : coeffs) { RationalComplex[][] s = Qi.zero(N, N); for (int m = 0; m < c.length; m++) if (c[m].signum() != 0) s = Qi.add(s, Qi.scale(basis.get(m), c[m])); out.add(s); }
        return out;
    }
    /** Orthogonal projection onto C v for the trace form: v <x|v>/<v|v>. */
    public RationalComplex[] project(RationalComplex[] x, RationalComplex[] v) {
        RationalComplex num = JordanPairStructure.form(gram, x, v), den = JordanPairStructure.form(gram, v, v);
        return Qi.scale(v, num.divide(den));
    }
    public int kDimension() { return k.size(); }
    /** Complex rank of the real basis of k: equals dim_R k iff k is a real form of its complex span (T2875/T2876). */
    public int kComplexRank() { List<Rational[]> f = new ArrayList<>(); RationalComplex[][] m = Qi.zero(k.size(), N * N); for (int t = 0; t < k.size(); t++) { int c = 0; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) m[t][c++] = k.get(t)[i][j]; } return Qi.rank(m); }
    /** Every basis element of k is skew-Hermitian for the (proportional-to-standard) trace form. */
    public boolean kSkewHermitian() { for (RationalComplex[][] a : k) if (!Qi.equal(Qi.mul(gram, a), Qi.scale(Qi.mul(Qi.adjoint(a), gram), Qi.of(Rational.of(-1))))) return false; return true; }
    /** -Re tr(XY) on k is positive definite: compactness certificate. */
    public boolean kCompact() {
        int m = k.size(); Rational[][] g = new Rational[m][m];
        for (int a = 0; a < m; a++) for (int b = a; b < m; b++) { Rational t = Qi.trace(Qi.mul(k.get(a), k.get(b))).real.negate(); g[a][b] = g[b][a] = t; }
        return RationalEchelon.positiveDefinite(g);
    }
    /** Real dimension of the tangent space k.e1 of the K-orbit of e1. */
    public int orbitTangentDimension() { List<Rational[]> v = new ArrayList<>(); for (RationalComplex[][] a : k) v.add(Qi.realify(Qi.apply(a, e1))); return RationalEchelon.rank(v, 2 * N); }
    public ExactLieAlgebra lie(String name, List<RationalComplex[][]> basis) {
        List<Rational[]> f = new ArrayList<>(); for (RationalComplex[][] a : basis) f.add(Qi.flattenRealified(a));
        // realified flattening is a linear iso onto real matrices of the shape [[A,-B],[B,A]]; brackets computed in the realified 2N block
        List<Rational[]> r = new ArrayList<>(); for (RationalComplex[][] a : basis) r.add(flat(Qi.realify(a)));
        return ExactLieAlgebra.ofOperators(name, r, new int[]{2 * N});
    }
    private static Rational[] flat(Rational[][] m) { int n = m.length; Rational[] o = new Rational[n * n]; for (int i = 0; i < n; i++) System.arraycopy(m[i], 0, o, i * n, n); return o; }

    // ---------- sectors ----------
    /** Joint Peirce projectors P_j(e2) P_i(e1), i,j in {0,1,2} = twice the eigenvalue; null when zero. */
    public RationalComplex[][] sectorProjector(int i, int j) { return Qi.mul(peirce2.projector(j), peirce1.projector(i)); }
    public boolean peirceProjectorsCommute() {
        for (int i = 0; i <= 2; i++) for (int j = 0; j <= 2; j++) if (!Qi.equal(Qi.mul(peirce2.projector(j), peirce1.projector(i)), Qi.mul(peirce1.projector(i), peirce2.projector(j)))) return false;
        return true;
    }
    /** The nonzero sectors as {i, j, dim}. */
    public List<int[]> sectors() { List<int[]> o = new ArrayList<>(); for (int i = 0; i <= 2; i++) for (int j = 0; j <= 2; j++) { int d = Qi.rank(sectorProjector(i, j)); if (d > 0) o.add(new int[]{i, j, d}); } return o; }
    public List<RationalComplex[]> sectorBasis(int i, int j) { return Qi.image(sectorProjector(i, j)); }
    /** Every g'' basis element preserves every sector: P A P = A P. */
    public boolean sectorsInvariant() {
        for (int[] s : sectors()) { RationalComplex[][] p = sectorProjector(s[0], s[1]); for (RationalComplex[][] a : gDoublePrime) if (!Qi.equal(Qi.mul(p, Qi.mul(a, p)), Qi.mul(a, p))) return false; }
        return true;
    }
    /** Restriction of an operator to an invariant subspace with the given basis (columns). */
    public static RationalComplex[][] restrict(RationalComplex[][] a, List<RationalComplex[]> basis) {
        RationalComplex[][] b = Qi.columns(basis, a.length); int d = basis.size(); RationalComplex[][] o = Qi.zero(d, d);
        for (int t = 0; t < d; t++) { RationalComplex[] c = Qi.solve(b, Qi.apply(a, basis.get(t))); for (int r = 0; r < d; r++) o[r][t] = c[r]; }
        return o;
    }
    /** dim Hom_L(V_s, V_t) for restricted representation matrices of a Lie algebra L. */
    public static int homDimension(List<RationalComplex[][]> rs, List<RationalComplex[][]> rt) {
        int ds = rs.get(0).length, dt = rt.get(0).length; List<RationalComplex[]> eqs = new ArrayList<>();
        for (int g = 0; g < rs.size(); g++) { RationalComplex[][] as = rs.get(g), at = rt.get(g);
            for (int r = 0; r < dt; r++) for (int c = 0; c < ds; c++) { RationalComplex[] row = Qi.zeros(dt * ds); // (A_t T - T A_s)_{rc}
                for (int k = 0; k < dt; k++) if (!Qi.isZero(at[r][k])) row[k * ds + c] = row[k * ds + c].add(at[r][k]);
                for (int k = 0; k < ds; k++) if (!Qi.isZero(as[k][c])) row[r * ds + k] = row[r * ds + k].subtract(as[k][c]);
                eqs.add(row); } }
        RationalComplex[][] m = eqs.toArray(new RationalComplex[0][]);
        return dt * ds - Qi.rank(m);
    }
    public List<RationalComplex[][]> restrictAll(List<RationalComplex[][]> ops, List<RationalComplex[]> basis) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] a : ops) o.add(restrict(a, basis)); return o; }
    /** Hom-dimension matrix between all sectors under g'' (identity iff the sectors are irreducible and pairwise inequivalent). */
    public int[][] sectorHomMatrix() {
        List<int[]> s = sectors(); int m = s.size(); int[][] h = new int[m][m]; List<List<RationalComplex[][]>> reps = new ArrayList<>();
        for (int[] x : s) reps.add(restrictAll(gDoublePrime, sectorBasis(x[0], x[1])));
        for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) h[a][b] = homDimension(reps.get(a), reps.get(b));
        return h;
    }
    /** Centre of g'' (as operators). */
    public List<RationalComplex[][]> centre() {
        List<Rational[]> rows = new ArrayList<>();
        for (RationalComplex[][] b : gDoublePrime) addComplexMatrixCondition(rows, gDoublePrime, a -> Qi.commutator(a, b));
        return combine(gDoublePrime, RationalEchelon.nullspace(rows, gDoublePrime.size()));
    }
    interface MatrixMap { RationalComplex[][] apply(RationalComplex[][] a); }
    private static void addComplexMatrixCondition(List<Rational[]> rows, List<RationalComplex[][]> basis, MatrixMap f) {
        List<RationalComplex[][]> vals = new ArrayList<>(); for (RationalComplex[][] a : basis) vals.add(f.apply(a));
        for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) { Rational[] re = new Rational[basis.size()], im = new Rational[basis.size()]; boolean any = false;
            for (int m = 0; m < basis.size(); m++) { re[m] = vals.get(m)[i][j].real; im[m] = vals.get(m)[i][j].imaginary; if (re[m].signum() != 0 || im[m].signum() != 0) any = true; }
            if (any) { rows.add(re); rows.add(im); } }
    }
    /** Eigenvalue (in iQ) of an operator acting as a scalar on a sector; throws if it is not scalar there. */
    public RationalComplex scalarOn(RationalComplex[][] z, int i, int j) {
        List<RationalComplex[]> b = sectorBasis(i, j); RationalComplex lambda = null;
        for (RationalComplex[] v : b) { RationalComplex[] zv = Qi.apply(z, v); int p = 0; while (Qi.isZero(v[p])) p++; RationalComplex l = zv[p].divide(v[p]);
            if (!Qi.equal(zv, Qi.scale(v, l))) throw MathFailure.undefined("Centre element is not scalar on sector (" + i + "," + j + ")");
            if (lambda == null) lambda = l; else if (!lambda.equals(l)) throw MathFailure.undefined("Centre element has two eigenvalues on a sector"); }
        return lambda;
    }
    /** Derived algebra of g'' (complex forms of a real basis). */
    public List<RationalComplex[][]> derived() {
        RationalEchelon e = new RationalEchelon(2 * N * N); List<RationalComplex[][]> out = new ArrayList<>();
        for (int a = 0; a < gDoublePrime.size(); a++) for (int b = a + 1; b < gDoublePrime.size(); b++) { RationalComplex[][] c = Qi.commutator(gDoublePrime.get(a), gDoublePrime.get(b)); if (e.add(Qi.flattenRealified(c))) out.add(c); }
        return out;
    }
    /** Real-linear kernel of the restriction of the span of ops to a sector. */
    public List<RationalComplex[][]> kernelOnSector(List<RationalComplex[][]> ops, int i, int j) {
        List<RationalComplex[]> b = sectorBasis(i, j); List<Rational[]> rows = new ArrayList<>();
        addComplexMatrixCondition(rows, ops, a -> { RationalComplex[][] o = Qi.zero(N, N); for (int t = 0; t < b.size(); t++) { RationalComplex[] c = Qi.apply(a, b.get(t)); for (int r = 0; r < N; r++) o[r][t] = c[r]; } return o; });
        return combine(ops, RationalEchelon.nullspace(rows, ops.size()));
    }
    public static int realRank(List<RationalComplex[][]> ops) { List<Rational[]> f = new ArrayList<>(); for (RationalComplex[][] a : ops) f.add(Qi.flattenRealified(a)); return RationalEchelon.rank(f, f.isEmpty() ? 1 : f.get(0).length); }
    /** Dual representation matrices -A^T. */
    public static List<RationalComplex[][]> dual(List<RationalComplex[][]> reps) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] a : reps) o.add(Qi.scale(Qi.transpose(a), Qi.of(Rational.of(-1)))); return o; }

    /**
     * Kernel of SU(3) x SU(2) x U(1) -> GL(W) by exact enumeration (T2889): sector data (triality t in {0,1,2}, doublet flag d, integer
     * charge n) with primitive integer charges. Central elements (omega^a, (-1)^b, exp(2 pi i k/K)) with K = max |n| over sectors whose
     * colour and weak data are trivial; returns the kernel order and whether it is cyclic.
     */
    public static int[] centralKernel(int[][] sectorData) {
        int K = 0; for (int[] s : sectorData) if (s[0] == 0 && s[1] == 0) K = Math.max(K, Math.abs(s[2]));
        if (K == 0) throw MathFailure.undefined("No colour/weak singlet with nonzero charge: the U(1) circle is not fixed by the data");
        List<int[]> kernel = new ArrayList<>();
        for (int a = 0; a < 3; a++) for (int b = 0; b < 2; b++) for (int k = 0; k < K; k++) {
            boolean ok = true;
            for (int[] s : sectorData) { // phase a t/3 + b d/2 + n k/K in Z  <=>  (2K a t + 3K b d + 6 n k) divisible by 6K
                long num = 2L * K * a * s[0] + 3L * K * b * s[1] + 6L * s[2] * k; if (Math.floorMod(num, 6L * K) != 0) { ok = false; break; } }
            if (ok) kernel.add(new int[]{a, b, k});
        }
        int order = kernel.size(); int maxOrder = 1;
        for (int[] g : kernel) { int o = 1; int[] p = g.clone(); while (!(p[0] == 0 && p[1] == 0 && p[2] == 0)) { p = new int[]{(p[0] + g[0]) % 3, (p[1] + g[1]) % 2, (p[2] + g[2]) % K}; o++; } maxOrder = Math.max(maxOrder, o); }
        return new int[]{order, maxOrder == order ? 1 : 0, K};
    }
    /** Primitive integer vector proportional to the given rationals (scaling sign fixed so that the reference entry is positive). */
    public static int[] primitive(Rational[] v, int reference) {
        BigInteger l = BigInteger.ONE; for (Rational r : v) l = l.divide(l.gcd(r.denominator())).multiply(r.denominator());
        BigInteger[] z = new BigInteger[v.length]; BigInteger g = BigInteger.ZERO;
        for (int i = 0; i < v.length; i++) { z[i] = v[i].multiply(Rational.of(l)).numerator(); g = g.gcd(z[i]); }
        if (g.signum() == 0) throw MathFailure.undefined("Zero charge vector");
        int s = z[reference].signum() < 0 ? -1 : 1; int[] o = new int[v.length]; for (int i = 0; i < v.length; i++) o[i] = z[i].divide(g).intValueExact() * s; return o;
    }
}
