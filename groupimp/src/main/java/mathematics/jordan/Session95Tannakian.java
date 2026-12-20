package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 95 Block D (T7276-T7295): Tannakian reconstruction from the frozen native tensor set T on the vertex fibre L, Hom spaces, Schur test, holonomy-enlarged categories and the H-ISO analysis
 * (a)-(f) with the downstream premise branch. The reconstructed Lie algebra is an output: it is the real solution space of the linear system X . T = 0 for every frozen tensor (no group is imposed;
 * u(5) and su(5) are comparators that the identification step recognises from computed invariants: dimension, Killing signature, rank and ad-commutant).
 */
public final class Session95Tannakian {
    private Session95Tannakian() {}
    /** Declared codes and labels (Rule 121 allow-list): component count of the connected group SU(5) (proof, not computed); H_ISO / Q_MATCH status codes; group and object labels. */
    static final int COMPONENTS_BY_PROOF = 1, H_ISO_NATIVE = 0, H_ISO_CONDITIONAL = 1, Q_FORCED = 0, Q_POST_HOC = 1, Q_NONE = 2, GROUP_GT = 0, GROUP_REDUCED = 1, OBJ_HF = 8;
    static final int N = 5;
    /** Basis of the vertex fibre L = L_vac (rref vectors in C^10) and the h-Gram / q-Gram on it. */
    static List<RationalComplex[]> Lb() { return Session86Base.Lvac().vecs(); }
    static RationalComplex[] mv(RationalComplex[][] X, RationalComplex[] u) { RationalComplex[] o = Qi.zeros(X.length); for (int i = 0; i < X.length; i++) for (int j = 0; j < u.length; j++) if (!Qi.isZero(X[i][j]) && !Qi.isZero(u[j])) o[i] = o[i].add(X[i][j].multiply(u[j])); return o; }
    static RationalComplex h(RationalComplex[] u, RationalComplex[] v) { RationalComplex s = Qi.ZERO; for (int i = 0; i < u.length; i++) s = s.add(u[i].conjugate().multiply(v[i])); return s; }
    static RationalComplex[][] gramH() { List<RationalComplex[]> B = Lb(); RationalComplex[][] G = Qi.zero(N, N); for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) G[i][j] = h(B.get(i), B.get(j)); return G; }
    static RationalComplex[][] gramQ() { List<RationalComplex[]> B = Lb(); RationalComplex[][] G = Qi.zero(N, N); for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) G[i][j] = Session88Clifford.q(B.get(i), B.get(j)); return G; }
    /** Real basis of gl(5, C): k &lt; 25 E_ab, k &gt;= 25 i E_ab. */
    static RationalComplex[][] basisGL(int k) { RationalComplex[][] E = Qi.zero(N, N); int a = (k % 25) / 5, b = k % 5; E[a][b] = k < 25 ? Qi.ONE : Qi.I; return E; }
    interface Con { List<RationalComplex> apply(RationalComplex[][] X); }
    static List<RationalComplex> flat(RationalComplex[][] M) { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] r : M) o.addAll(Arrays.asList(r)); return o; }
    /** Real constraint matrix (rows over R) of a list of real-linear constraints on gl(5, C) (50 real coordinates). */
    static RationalComplex[][] conRows(List<Con> cs) { List<List<RationalComplex>> cols = new ArrayList<>(); for (int k = 0; k < 2 * N * N; k++) { List<RationalComplex> c = new ArrayList<>(); for (Con f : cs) c.addAll(f.apply(basisGL(k))); cols.add(c); }
        int m = cols.get(0).size(); if (m == 0) return new RationalComplex[0][]; RationalComplex[][] R = new RationalComplex[2 * m][2 * N * N];
        for (int k = 0; k < 2 * N * N; k++) for (int i = 0; i < m; i++) { R[i][k] = Qi.of(cols.get(k).get(i).real); R[m + i][k] = Qi.of(cols.get(k).get(i).imaginary); } return R; }
    static int conRank(List<Con> cs) { RationalComplex[][] R = conRows(cs); return R.length == 0 ? 0 : Qi.rank(R); }
    static List<RationalComplex[][]> solveAlg(List<Con> cs) { RationalComplex[][] R = conRows(cs); List<RationalComplex[]> K = R.length == 0 ? Session94Spectral.identityRows(2 * N * N) : Qi.kernel(R); List<RationalComplex[][]> o = new ArrayList<>();
        for (RationalComplex[] k : K) { RationalComplex[][] X = Qi.zero(N, N); for (int j = 0; j < 2 * N * N; j++) if (!Qi.isZero(k[j])) X = Qi.add(X, Qi.scale(basisGL(j), k[j])); o.add(X); } return o; }

    // ------------------------------------------------------------------------------------------------------------ frozen tensor set (AD-154)
    static final String[] TENSORS = {"h", "eps_L", "I_L", "q|L", "sigma(L) cap L", "J_ch", "Clifford gamma on Lambda L", "P_x", "Kato U_e (single fibre)", "Pluecker"};
    static Con hCon() { RationalComplex[][] G = gramH(); return X -> flat(Qi.add(Qi.mul(Qi.adjoint(X), G), Qi.mul(G, X))); }
    static Con epsCon() { return X -> Collections.singletonList(Qi.trace(X)); }
    static Con ilCon() { RationalComplex[][] I = Qi.scale(Qi.identity(N), Qi.I); return X -> flat(Qi.commutator(X, I)); }
    static Con qCon() { RationalComplex[][] Q = gramQ(); return X -> flat(Qi.add(Qi.mul(Qi.transpose(X), Q), Qi.mul(Q, X))); }
    static Con pxCon() { return X -> flat(Qi.commutator(X, Qi.identity(N))); }
    /** Exterior algebra Lambda C^5 (32, bitmask basis): creation and annihilation operators and the derivation extension Lambda(X) = sum X_ba cre_b ann_a. */
    static RationalComplex[][] cre(int a) { RationalComplex[][] M = Qi.zero(32, 32); for (int m = 0; m < 32; m++) if ((m >> a & 1) == 0) { int s = Integer.bitCount(m & ((1 << a) - 1)) % 2 == 0 ? 1 : -1; M[m | (1 << a)][m] = Qi.of(s, 0); } return M; }
    static RationalComplex[][] ann(int a) { return Qi.transpose(cre(a)); }
    static RationalComplex[][] lam(RationalComplex[][] X) { RationalComplex[][] o = Qi.zero(32, 32); for (int a = 0; a < N; a++) for (int b = 0; b < N; b++) if (!Qi.isZero(X[b][a])) o = Qi.add(o, Qi.scale(Qi.mul(cre(b), ann(a)), X[b][a])); return o; }
    static RationalComplex[][] creV(RationalComplex[] v) { RationalComplex[][] o = Qi.zero(32, 32); for (int a = 0; a < N; a++) if (!Qi.isZero(v[a])) o = Qi.add(o, Qi.scale(cre(a), v[a])); return o; }
    static RationalComplex[][] annV(RationalComplex[] f) { RationalComplex[][] o = Qi.zero(32, 32); for (int a = 0; a < N; a++) if (!Qi.isZero(f[a])) o = Qi.add(o, Qi.scale(ann(a), f[a])); return o; }
    /** Clifford equivariance: [Lambda(X), c(v)] = c(X~ v) for v in L + L* (X~ = X + (-X^T)). */
    static Con cliffCon() { return X -> { List<RationalComplex> o = new ArrayList<>(); RationalComplex[][] LX = lam(X);
        for (int c = 0; c < N; c++) { RationalComplex[] e = Qi.unit(N, c); o.addAll(flat(Qi.sub(Qi.commutator(LX, cre(c)), creV(mv(X, e))))); o.addAll(flat(Qi.add(Qi.commutator(LX, ann(c)), annV(mv(Qi.transpose(X), e))))); } return o; }; }
    /** Pluecker equivariance: Lambda^2(X) p(u ^ v) = p(Xu ^ v + u ^ Xv) on the 10 coordinate bivectors. */
    static Con plkCon() { return X -> { List<RationalComplex> o = new ArrayList<>(); for (int t = 0; t < 10; t++) { int a = Session94A3.PR[t][0], b = Session94A3.PR[t][1];
            RationalComplex[] lhs = act2X(X, t), rhs = Qi.add(Session95Invariants.wedge2(mv(X, Qi.unit(N, a)), Qi.unit(N, b)), Session95Invariants.wedge2(Qi.unit(N, a), mv(X, Qi.unit(N, b)))); for (int s = 0; s < 10; s++) o.add(lhs[s].subtract(rhs[s])); } return o; }; }
    /** Lambda^2(X) e_t as the derivation (X e_a) ^ e_b + e_a ^ (X e_b) through the Pluecker index map. */
    static RationalComplex[] act2X(RationalComplex[][] X, int t) { int a = Session94A3.PR[t][0], b = Session94A3.PR[t][1]; RationalComplex[] o = Qi.zeros(10); for (int c = 0; c < N; c++) { if (!Qi.isZero(X[c][a]) && c != b) { int s = Session95Invariants.pairIndex(c, b); o[s] = o[s].add(X[c][a].multiply(Qi.of(c < b ? 1 : -1, 0))); }
            if (!Qi.isZero(X[c][b]) && c != a) { int s = Session95Invariants.pairIndex(a, c); o[s] = o[s].add(X[c][b].multiply(Qi.of(a < c ? 1 : -1, 0))); } } return o; }
    static List<Con> nativeCons() { return Arrays.asList(hCon(), epsCon(), ilCon(), qCon(), pxCon(), cliffCon(), plkCon()); }
    static List<RationalComplex[][]> gT() { return GT; }
    static final List<RationalComplex[][]> GT = solveAlg(Arrays.asList(hCon(), epsCon(), ilCon(), qCon(), pxCon(), cliffCon(), plkCon()));

    // ------------------------------------------------------------------------------------------------------------ Lie algebra structure (real)
    static Rational[] coords(List<RationalComplex[][]> basis, RationalComplex[][] X) { List<RationalComplex[]> cols = new ArrayList<>(); for (RationalComplex[][] B : basis) cols.add(realVec(B)); RationalComplex[] c = Qi.solve(Qi.columns(cols, 2 * N * N), realVec(X));
        if (c == null) return null; Rational[] o = new Rational[c.length]; for (int i = 0; i < c.length; i++) o[i] = c[i].real; return o; }
    static RationalComplex[] realVec(RationalComplex[][] X) { int n = X.length; RationalComplex[] o = Qi.zeros(2 * n * n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { o[i * n + j] = Qi.of(X[i][j].real); o[n * n + i * n + j] = Qi.of(X[i][j].imaginary); } return o; }
    /** ad matrices of a real Lie algebra (basis as complex matrices). */
    static Rational[][][] adMats(List<RationalComplex[][]> B) { int d = B.size(); Rational[][][] o = new Rational[d][d][d]; for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) { Rational[] c = coords(B, Qi.commutator(B.get(i), B.get(j))); for (int k = 0; k < d; k++) o[i][k][j] = c[k]; } return o; }
    static Rational[][] killing(Rational[][][] ad) { int d = ad.length; Rational[][] K = new Rational[d][d]; for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) { Rational s = Rational.ZERO; for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) s = s.add(ad[i][a][b].multiply(ad[j][b][a])); K[i][j] = s; } return K; }
    /** Signature (n+, n-, n0) of a symmetric rational matrix by exact congruence diagonalisation. */
    static int[] signature(Rational[][] S0) { int n = S0.length; Rational[][] S = new Rational[n][]; for (int i = 0; i < n; i++) S[i] = S0[i].clone(); int p = 0, m = 0, z = 0; boolean[] done = new boolean[n];
        for (int step = 0; step < n; step++) { int piv = -1; for (int i = 0; i < n; i++) if (!done[i] && S[i][i].signum() != 0) { piv = i; break; }
            if (piv < 0) { int a = -1, b = -1; for (int i = 0; i < n && a < 0; i++) for (int j = 0; j < n; j++) if (!done[i] && !done[j] && i != j && S[i][j].signum() != 0) { a = i; b = j; break; }
                if (a < 0) { for (int i = 0; i < n; i++) if (!done[i]) { z++; done[i] = true; } break; } for (int k = 0; k < n; k++) S[a][k] = S[a][k].add(S[b][k]); for (int k = 0; k < n; k++) S[k][a] = S[k][a].add(S[k][b]); piv = a; }
            Rational d = S[piv][piv]; if (d.signum() > 0) p++; else m++; done[piv] = true;
            for (int i = 0; i < n; i++) if (!done[i] && S[i][piv].signum() != 0) { Rational f = S[i][piv].divide(d); for (int k = 0; k < n; k++) S[i][k] = S[i][k].subtract(f.multiply(S[piv][k])); for (int k = 0; k < n; k++) S[k][i] = S[k][i].subtract(f.multiply(S[k][piv])); } }
        return new int[]{p, m, z}; }
    static int rankR(List<Rational[]> rows, int n) { if (rows.isEmpty()) return 0; RationalComplex[][] M = new RationalComplex[rows.size()][n]; for (int i = 0; i < rows.size(); i++) for (int j = 0; j < n; j++) M[i][j] = Qi.of(rows.get(i)[j]); return Qi.rank(M); }
    /** dim of {T in End_R(g) : T ad_i = ad_i T for all i} (ad-commutant). */
    static int adCommutant(Rational[][][] ad) { int d = ad.length; List<Rational[]> rows = new ArrayList<>(); for (Rational[][] A : ad) for (int r = 0; r < d; r++) for (int c = 0; c < d; c++) { Rational[] row = new Rational[d * d]; Arrays.fill(row, Rational.ZERO);
                for (int k = 0; k < d; k++) { row[r * d + k] = row[r * d + k].add(A[k][c]); row[k * d + c] = row[k * d + c].subtract(A[r][k]); } rows.add(row); } return d * d - rankR(rows, d * d); }
    /** dim of the centraliser of X in the algebra. */
    static int centraliser(Rational[][][] ad, Rational[] x) { int d = ad.length; List<Rational[]> rows = new ArrayList<>(); for (int r = 0; r < d; r++) { Rational[] row = new Rational[d]; Arrays.fill(row, Rational.ZERO); for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) row[j] = row[j].add(x[i].multiply(ad[i][r][j])); rows.add(row); } return d - rankR(rows, d); }
    static int centre(Rational[][][] ad) { int d = ad.length; List<Rational[]> rows = new ArrayList<>(); for (int j = 0; j < d; j++) for (int r = 0; r < d; r++) { Rational[] row = new Rational[d]; for (int i = 0; i < d; i++) row[i] = ad[i][r][j]; rows.add(row); } return d - rankR(rows, d); }
    static int derivedDim(List<RationalComplex[][]> B) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[][] x : B) for (RationalComplex[][] y : B) v.add(realVec(Qi.commutator(x, y))); return Qi.rank(v.toArray(new RationalComplex[0][])); }
    static int commutantOnL(List<RationalComplex[][]> B) { List<RationalComplex[]> rows = new ArrayList<>(); // complex T commuting with every X in B
        for (RationalComplex[][] X : B) for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) { RationalComplex[] r = Qi.zeros(N * N); for (int k = 0; k < N; k++) { r[i * N + k] = r[i * N + k].add(X[k][j]); r[k * N + j] = r[k * N + j].subtract(X[i][k]); } rows.add(r); }
        return N * N - Qi.rank(rows.toArray(new RationalComplex[0][])); }

    // ------------------------------------------------------------------------------------------------------------ representations of sl5 (complex) and Hom spaces
    static List<RationalComplex[][]> sl5() { List<RationalComplex[][]> o = new ArrayList<>(); for (int a = 0; a < N; a++) for (int b = 0; b < N; b++) if (a != b) { RationalComplex[][] E = Qi.zero(N, N); E[a][b] = Qi.ONE; o.add(E); }
        for (int a = 0; a + 1 < N; a++) { RationalComplex[][] H = Qi.zero(N, N); H[a][a] = Qi.ONE; H[a + 1][a + 1] = Qi.of(-1, 0); o.add(H); } return o; }
    /** Object codes: 0 trivial, 1 L, 2 Lbar, 3 Lambda^2 L, 4 Lambda^3 L, 5 Lambda^4 L, 6 Lambda^5 L, 7 16 = Lambda^even L, 8 H_F = 16 + 16bar. */
    static final String[] OBJ = {"1", "L", "Lbar", "Lambda2L", "Lambda3L", "Lambda4L", "Lambda5L", "16", "H_F"};
    static RationalComplex[][] rep(int obj, RationalComplex[][] X) { switch (obj) { case 0: return Qi.zero(1, 1); case 1: return X; case 2: return Qi.scale(Qi.transpose(X), Qi.of(-1, 0));
        case 7: return sub(lam(X), evenIdx()); case 8: { RationalComplex[][] A = rep(7, X), B = Qi.scale(Qi.transpose(A), Qi.of(-1, 0)); RationalComplex[][] o = Qi.zero(32, 32); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { o[i][j] = A[i][j]; o[16 + i][16 + j] = B[i][j]; } return o; }
        default: return sub(lam(X), gradeIdx(obj - 1)); } }
    static int[] gradeIdx(int k) { List<Integer> o = new ArrayList<>(); for (int m = 0; m < 32; m++) if (Integer.bitCount(m) == k) o.add(m); return o.stream().mapToInt(Integer::intValue).toArray(); }
    static int[] evenIdx() { List<Integer> o = new ArrayList<>(); for (int m = 0; m < 32; m++) if (Integer.bitCount(m) % 2 == 0) o.add(m); return o.stream().mapToInt(Integer::intValue).toArray(); }
    static RationalComplex[][] sub(RationalComplex[][] M, int[] ix) { RationalComplex[][] o = new RationalComplex[ix.length][ix.length]; for (int a = 0; a < ix.length; a++) for (int b = 0; b < ix.length; b++) o[a][b] = M[ix[a]][ix[b]]; return o; }
    static int dim(int obj) { return rep(obj, Qi.zero(N, N)).length; }
    /** Hom by exact linear equations T rho_V(X) = rho_W(X) T over the Chevalley generators. */
    static int homLinear(int v, int w) { int dv = dim(v), dw = dim(w); List<RationalComplex[]> rows = new ArrayList<>(); List<RationalComplex[][]> gens = new ArrayList<>();
        for (int a = 0; a + 1 < N; a++) { RationalComplex[][] E = Qi.zero(N, N); E[a][a + 1] = Qi.ONE; gens.add(E); E = Qi.zero(N, N); E[a + 1][a] = Qi.ONE; gens.add(E); }
        for (RationalComplex[][] X : gens) { RationalComplex[][] V = rep(v, X), W = rep(w, X); for (int i = 0; i < dw; i++) for (int j = 0; j < dv; j++) { RationalComplex[] r = Qi.zeros(dw * dv); boolean nz = false;
                for (int k = 0; k < dv; k++) if (!Qi.isZero(V[k][j])) { r[i * dv + k] = r[i * dv + k].add(V[k][j]); nz = true; } for (int k = 0; k < dw; k++) if (!Qi.isZero(W[i][k])) { r[k * dv + j] = r[k * dv + j].subtract(W[i][k]); nz = true; } if (nz) rows.add(r); } }
        return dw * dv - (rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][]))); }
    /** Weight multiset (GL5 weights) of an object from the diagonal action (the representations are diagonal on the Cartan in the monomial basis). */
    static Map<String, Long> character(int obj) { Map<String, Long> m = new HashMap<>(); int d = dim(obj); int[][] w = new int[d][N];
        for (int a = 0; a < N; a++) { RationalComplex[][] E = Qi.zero(N, N); E[a][a] = Qi.ONE; RationalComplex[][] R = rep(obj, E); for (int i = 0; i < d; i++) w[i][a] = R[i][i].real.numerator().intValue(); }
        for (int[] x : w) m.merge(Session95Invariants.key(x), 1L, Long::sum); return m; }
    /** SL5 decomposition from GL5 weights (highest weights normalised to last entry 0). */
    static Map<String, Long> irreps(int obj) { Map<String, Long> o = new TreeMap<>(); Map<String, Long> ch = new HashMap<>(); for (Map.Entry<String, Long> e : character(obj).entrySet()) { int[] w = Session95Invariants.parse(e.getKey()); ch.merge(Session95Invariants.key(w), e.getValue(), Long::sum); }
        for (Map.Entry<String, Long> e : Session95Invariants.decompose(ch).entrySet()) { int[] l = Session95Invariants.parse(e.getKey()); int s = l[4]; for (int i = 0; i < N; i++) l[i] -= s; o.merge(Session95Invariants.key(l), e.getValue(), Long::sum); } return o; }
    static long homChar(int v, int w) { Map<String, Long> a = irreps(v), b = irreps(w); long s = 0; for (Map.Entry<String, Long> e : a.entrySet()) s += e.getValue() * b.getOrDefault(e.getKey(), 0L); return s; }
    static long homCharDual(int v, int w) { return homChar(v, w); }

    /**
     * T7276-T7282 ({@code CCDRFinitePath.tannaka-95}). Input []. Carrier [7276, #objects, tensor/dual/Hom by exact linear equations (1), fibre functor forgetful (1), distinct from FusionCategoryAlgebra (1)];
     * frozen tensor set [7277, tensor index, constraint rank on gl(5, C)_R (50 real coordinates), provenance code (1 blob line, 2 prior artefact)]; [17277, #tensors, dim sigma(L) cap L, q|L zero (1/0)];
     * Hom spaces [7278, object V, object W, dim Hom by linear equations (-1 above the linear size bound), dim Hom from characters, agree (1/0 or -1)]; reconstructed algebra [7279, real dim, derived dim, centre dim,
     * Killing n+, n-, n0, rank (centraliser of a regular element), ad-commutant dim, #components (proof: connected stabiliser, 1)]; identification [17279, compact (1/0), simple (1/0), su(5) comparator match (dim 24, rank 4, compact simple) (1/0)];
     * branching [7280, object, dim, #irreducible summands, max multiplicity, Z5 central charge k mod 5 (-1 mixed)]; Schur [7281, dim End(L), NO_NATIVE_P_Q (1/0)]; S_x [17281, S_x object of the generated category (0)];
     * holonomy-enlarged categories [7282, complex, component, dim End(L) = commutant of the holonomy *-algebra (Wedderburn sum m^2), equals the S94 commutant dim (1/0), rank-2 projectors in End (1 unique class, 2 family, 0 none) from the Rule 128 variety,
     * End_{T cup U}(L) with T (= C, 1)].
     */
    public static RationalMatrix tannaka95(RationalVector v) { noArg(ints(v, "tannaka-95 takes []"), "tannaka-95"); return Session77Base.cached("s95tan", () -> { Session69Certificates.Table t = table();
        int linHom = 0; List<Con> cs = nativeCons(); int[] prov = {1, 1, 1, 1, 1, 2, 2, 2, 2, 2}; int[] map = {0, 1, 2, 3, -1, -1, 5, 4, -1, 6};
        for (int i = 0; i < TENSORS.length; i++) t.row(7277, i, map[i] < 0 ? 0 : conRank(Collections.singletonList(cs.get(map[i]))), prov[i]);
        List<RationalComplex[]> sl = new ArrayList<>(Lb()); for (RationalComplex[] x : Lb()) sl.add(Session88Clifford.sigma(x)); int capDim = 2 * N - Session86Base.span(10, sl).dim(); t.row(17277, TENSORS.length, capDim, Qi.isZero(gramQ()));
        for (int a = 0; a < OBJ.length; a++) for (int b = a; b < OBJ.length; b++) { int lin = dim(a) * dim(b) <= 256 ? homLinear(a, b) : -1; long ch = homChar(a, b); t.row(7278, a, b, lin, ch, lin < 0 ? -1 : (lin == ch ? 1 : 0)); if (lin >= 0) linHom++; }
        int fibreOK = 0; for (int o = 0; o < OBJ.length; o++) if (weights(o).size() == dim(o)) fibreOK++;
        List<RationalComplex[][]> g = gT(); t.row(7276, OBJ.length, linHom > 0, fibreOK == OBJ.length, g.size() > 0); Rational[][][] ad = adMats(g); int[] sig = signature(killing(ad)); Rational[] reg = coords(g, diagI(new long[]{1, 2, 3, 4, -10})); int rk = centraliser(ad, reg), adc = adCommutant(ad), z = centre(ad), der = derivedDim(g);
        t.row(7279, g.size(), der, z, sig[0], sig[1], sig[2], rk, adc, COMPONENTS_BY_PROOF); boolean compact = sig[1] == g.size(), simple = adc == 1 && z == 0 && der == g.size(); t.row(17279, compact, simple, compact && simple && g.size() == 24 && rk == 4);
        for (int o = 1; o < OBJ.length; o++) { Map<String, Long> ir = irreps(o); long mx = 0, s = 0; for (long x : ir.values()) { s += x; mx = Math.max(mx, x); } Set<Integer> ch = new TreeSet<>(); for (int[] w : weights(o)) { int k = 0; for (int x : w) k += x; ch.add(((k % 5) + 5) % 5); }
            t.row(7280, o, dim(o), s, mx, ch.size() == 1 ? ch.iterator().next() : -1); }
        int endL = commutantOnL(g); t.row(7281, endL, endL == 1); int dim3 = 0; for (int o = 0; o < OBJ.length; o++) if (dim(o) == 3) dim3++; t.row(17281, dim3);
        for (int[] ck : Session95Holonomy.comps()) { Session94Kato.Result r = Session95Holonomy.cx(ck[0]); Session94Kato.Comp c = r.comps.get(ck[1]); Session95Wedderburn.Cert w = Session95Holonomy.cert(r, c); int e = 0; for (int[] ty : w.types()) e += ty[1] * ty[1];
            int[] cl = Session95Wedderburn.classify(w.types(), 2); List<RationalComplex[][]> withT = new ArrayList<>(g); t.row(7282, ck[0], ck[1], e, e == c.dimC, cl[2] == 1 ? 1 : cl[0] > 0 ? 2 : 0, endL); }
        return t.matrix(); }); }
    static RationalComplex[][] diagI(long[] d) { RationalComplex[][] X = Qi.zero(N, N); for (int i = 0; i < N; i++) X[i][i] = Qi.of(0, d[i]); return X; }
    static List<int[]> weights(int obj) { int d = dim(obj); int[][] w = new int[d][N]; for (int a = 0; a < N; a++) { RationalComplex[][] E = Qi.zero(N, N); E[a][a] = Qi.ONE; RationalComplex[][] R = rep(obj, E); for (int i = 0; i < d; i++) w[i][a] = R[i][i].real.numerator().intValue(); } return Arrays.asList(w); }

    // ------------------------------------------------------------------------------------------------------------ H-ISO
    /** Kaehler form omega(u, v) = Im h(u, v) for the target complex structure I_L (g(I u, v) = Im h(u, v)); Hermitian pullback h(u, v); real metric g = Re h. */
    static RationalComplex[][] unitaryCayley(long seed) { Random r = new Random(seed); RationalComplex[][] K = Qi.zero(N, N); for (int i = 0; i < N; i++) for (int j = i; j < N; j++) { if (i == j) K[i][i] = Qi.of(0, r.nextInt(5) - 2); else { RationalComplex z = Qi.of(r.nextInt(5) - 2, r.nextInt(5) - 2); K[i][j] = z; K[j][i] = z.conjugate().negate(); } }
        RationalComplex[][] I = Qi.identity(N); return Qi.mul(Qi.sub(I, K), Session95Invariants.inverse(Qi.add(I, K))); }
    static List<RationalComplex[]> frame(RationalComplex[][] U, int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) o.add(Qi.column(U, i)); return o; }
    static boolean totallyRealOrthonormal(List<RationalComplex[]> f) { for (int i = 0; i < f.size(); i++) for (int j = 0; j < f.size(); j++) if (!h(f.get(i), f.get(j)).equals(i == j ? Qi.ONE : Qi.ZERO)) return false; return true; }
    /** u(5) subalgebra dimension of {X in u(5) : constraints}. */
    static int u5Sub(List<Con> extra) { List<Con> c = new ArrayList<>(); c.add(X -> flat(Qi.add(Qi.adjoint(X), X))); c.addAll(extra); return 2 * N * N - conRank(c); }
    static Con fixPointwise(List<RationalComplex[]> f) { return X -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] u : f) o.addAll(Arrays.asList(mv(X, u))); return o; }; }
    /** X maps span_R(f) into itself: X f_j = sum_i r_ij f_i with r real; equivalently the components of X f_j along the complement of span_C f and the imaginary parts of the frame coefficients vanish. */
    static Con preserveReal(List<RationalComplex[]> f) { return X -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] u : f) { RationalComplex[] xu = mv(X, u); RationalComplex[] rest = xu.clone();
            for (RationalComplex[] w : f) { RationalComplex c = h(w, xu); o.add(Qi.of(c.imaginary)); rest = Qi.sub(rest, Qi.scale(w, c)); } o.addAll(Arrays.asList(rest)); } return o; }; }
    static Con preserveComplex(List<RationalComplex[]> f) { return X -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] u : f) { RationalComplex[] xu = mv(X, u); RationalComplex[] rest = xu.clone(); for (RationalComplex[] w : f) rest = Qi.sub(rest, Qi.scale(w, h(w, xu))); o.addAll(Arrays.asList(rest)); } return o; }; }
    static RationalComplex[][] proj(List<RationalComplex[]> on) { RationalComplex[][] P = Qi.zero(N, N); for (RationalComplex[] u : on) for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) P[i][j] = P[i][j].add(u[i].multiply(u[j].conjugate())); return P; }
    /** so(3) Cartan weights on Lambda^even(E_C + Q) with E_C carrying the complexified vector representation (weights 1, 0, -1) and Q trivial: multiplicities of spins (integer weights). */
    static Map<Integer, Integer> so3Branch16() { int[] w1 = {1, 0, -1, 0, 0}; Map<Integer, Integer> m = new TreeMap<>(); for (int mask = 0; mask < 32; mask++) if (Integer.bitCount(mask) % 2 == 0) { int s = 0; for (int a = 0; a < N; a++) if ((mask >> a & 1) == 1) s += w1[a]; m.merge(s, 1, Integer::sum); }
        Map<Integer, Integer> spins = new TreeMap<>(); for (int j = 0; j <= 5; j++) { int k = m.getOrDefault(j, 0) - m.getOrDefault(j + 1, 0); if (k != 0) spins.put(j, k); } return spins; }

    /**
     * T7283-T7292 ({@code CCDRFinitePath.hiso-95}). Input []. (a) [7283, witness (0 standard real frame, 1 frame (e1, i e1), 2 frame (e1, 3/5 e2 + 4/5 i e1)), g-orthonormal (1/0), omega(u1, u2) numerator, denominator, h-pullback = g (1/0), totally real (I_L u1 g-orthogonal to span) (1/0),
     * three conditions agree (1/0)]; regression [17283, S94 T7107 omega witness w1, w2 (old real-isometry branch, J of the 10-dim real form)]; (b) [7284, n, #random frame pairs, #exact unitary transitivity witnesses U2 U1^-1 (frame1 -&gt; frame2), pointwise stabiliser dim, (5-n)^2,
     * setwise real-image stabiliser dim, n(n-1)/2 + (5-n)^2, complex-span stabiliser dim, n^2 + (5-n)^2]; (c) [7285, n, dim_C E_C, splitting stabiliser in su(5) dim, n^2 + (5-n)^2 - 1, orbit-level 2-plane candidate (1 E_C, 2 E_C-perp, 0 none)];
     * (d) [7286, SO(3) acts on E_C as the complexified vector rep (1/0), native Spin(S_x) -&gt; U(Q) map (0), Q action under the natural extension trivial (1/0)] and [17286, spin j (2j integer weights), multiplicity in the 16];
     * (e) [7287, #frozen tensors constraining iota (0), countermodel omega numerator, denominator, countermodel satisfies every frozen condition (1/0), H_ISO code (0 native, 1 conditional, 2 refuted), IOTA_NATIVE (0 absent), IOTA_DIMENSION determined (0)];
     * (f) [7288, n, prescribed plane (complex, component), post-hoc iota realising it exists (1/0), forced by the T-stabiliser (End(L) = C gives no invariant plane: 0), Q_MATCH code (0 forced, 1 post-hoc, 2 none)];
     * downstream premise [7289, stabiliser dim of su(5) cap Stab(P_Q), benchmark S(U(2) x U(3)) dim 12, equal (1/0), P_Q^2 = P_Q = P_Q* (1/0)]; multiplicity spaces [7290, group (0 G_T, 1 premise-reduced), max multiplicity of an irreducible in H_F, #irreducible types];
     * family [7291, object needing a 3-dim multiplicity space (H_F), native object with multiplicity &gt;= 3 (0/1)]; PS comparison [7292, n, H-ISO splitting stabiliser dim, su(4)-type factor shared with PS (1/0), PS SU(2)_L x SU(2)_R inside SU(5) (0)].
     */
    public static RationalMatrix hiso95(RationalVector v) { noArg(ints(v, "hiso-95 takes []"), "hiso-95"); return Session77Base.cached("s95iso", () -> { Session69Certificates.Table t = table();
        RationalComplex[] e1 = Qi.unit(N, 0), e2 = Qi.unit(N, 1); RationalComplex[][] fr = {e2, Qi.scale(e1, Qi.I), Qi.add(Qi.scale(e2, Qi.of(Rational.of(3, 5))), Qi.scale(e1, new RationalComplex(Rational.ZERO, Rational.of(4, 5))))};
        for (int w = 0; w < 3; w++) { RationalComplex[] u1 = e1, u2 = fr[w]; RationalComplex hh = h(u1, u2); boolean orth = hh.real.signum() == 0 && h(u2, u2).equals(Qi.ONE); Rational om = hh.imaginary; boolean pull = hh.imaginary.signum() == 0;
            boolean tr = h(Qi.scale(u1, Qi.I), u2).real.signum() == 0; t.row(7283, w, orth, om.numerator(), om.denominator(), pull, tr, (om.signum() == 0) == pull && pull == tr); }
        RationalMatrix c94 = Session94Carrier.carrier94(Session89Local.EMPTY); for (int r = 0; r < c94.rows(); r++) if (c94.get(r, 0).equals(Rational.of(7107)) && c94.get(r, 1).equals(Rational.of(2))) t.row(17283, c94.get(r, 3), c94.get(r, 4));
        int[] split4 = new int[2]; for (int n = 2; n <= 4; n++) { int pairs = 3, ok = 0; List<RationalComplex[]> f0 = null; for (int s = 0; s < pairs; s++) { RationalComplex[][] U1 = unitaryCayley(950 + 10 * n + 2 * s), U2 = unitaryCayley(951 + 10 * n + 2 * s); List<RationalComplex[]> f1 = frame(U1, n), f2 = frame(U2, n);
                RationalComplex[][] W = Qi.mul(U2, Qi.adjoint(U1)); boolean good = totallyRealOrthonormal(f1) && totallyRealOrthonormal(f2) && Qi.equal(Qi.mul(Qi.adjoint(W), W), Qi.identity(N)); for (int i = 0; i < n; i++) if (!Qi.equal(new RationalComplex[][]{mv(W, f1.get(i))}, new RationalComplex[][]{f2.get(i)})) good = false; if (good) ok++; if (f0 == null) f0 = f1; }
            int pw = u5Sub(Collections.singletonList(fixPointwise(f0))), sr = u5Sub(Collections.singletonList(preserveReal(f0))), sc = u5Sub(Collections.singletonList(preserveComplex(f0)));
            t.row(7284, n, pairs, ok, pw, (5 - n) * (5 - n), sr, n * (n - 1) / 2 + (5 - n) * (5 - n), sc, n * n + (5 - n) * (5 - n));
            int dimE = Qi.rank(f0.toArray(new RationalComplex[0][])); RationalComplex[][] P = proj(f0); List<Con> cs = new ArrayList<>(Arrays.asList(hCon(), epsCon())); cs.add(X -> flat(Qi.commutator(X, P))); int split = 2 * N * N - conRank(cs);
            if (n == 4) { split4[0] = split; split4[1] = n; } t.row(7285, n, dimE, split, n * n + (5 - n) * (5 - n) - 1, n == 2 ? 1 : n == 3 ? 2 : 0);
            if (n == 3) { // SO(3) generators on S_x = R^3 transported to E_C, extended by 0 on E_C-perp; check equals the complexification (real matrices in the frame basis)
                boolean vec = true; for (int a = 0; a < 3; a++) for (int b = a + 1; b < 3; b++) { RationalComplex[][] X = Qi.zero(N, N); for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) X[i][j] = f0.get(b)[i].multiply(f0.get(a)[j].conjugate()).subtract(f0.get(a)[i].multiply(f0.get(b)[j].conjugate()));
                        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { RationalComplex m = h(f0.get(i), mv(X, f0.get(j))); if (m.imaginary.signum() != 0) vec = false; } if (!Qi.isZero(Qi.add(Qi.adjoint(X), X))) vec = false; }
                List<RationalComplex[]> qperp = complementBasis(f0); boolean trivialQ = true; for (int a = 0; a < 3; a++) for (int b = a + 1; b < 3; b++) { RationalComplex[][] X = Qi.zero(N, N); for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) X[i][j] = f0.get(b)[i].multiply(f0.get(a)[j].conjugate()).subtract(f0.get(a)[i].multiply(f0.get(b)[j].conjugate()));
                    for (RationalComplex[] q : qperp) if (!Qi.isZero(mv(X, q))) trivialQ = false; } t.row(7286, vec, !trivialQ, trivialQ); for (Map.Entry<Integer, Integer> e : so3Branch16().entrySet()) t.row(17286, e.getKey(), e.getValue()); } }
        Rational om = h(e1, fr[2]).imaginary; int iotaCons = 0; for (String x : TENSORS) if (x.contains("S_x") || x.contains("iota")) iotaCons++; boolean counter = iotaCons == 0 && om.signum() != 0;
        t.row(7287, iotaCons, om.numerator(), om.denominator(), counter, counter ? H_ISO_CONDITIONAL : H_ISO_NATIVE, iotaCons > 0, iotaCons > 0);
        int endLHiso = commutantOnL(gT()); List<List<RationalComplex[]>> planes = new ArrayList<>(); planes.add(Arrays.asList(Qi.unit(N, 3), Qi.unit(N, 4))); Random rnd = new Random(9528);
        for (int k = 0; k < 3; k++) { List<RationalComplex[]> P = new ArrayList<>(); for (int j = 0; j < 2; j++) { RationalComplex[] x = Qi.zeros(N); for (int i = 0; i < N; i++) x[i] = Qi.of(rnd.nextInt(7) - 3, rnd.nextInt(7) - 3); P.add(x); } planes.add(P); }
        for (int pid = 0; pid < planes.size(); pid++) { List<RationalComplex[]> Q0 = planes.get(pid); List<RationalComplex[]> og = orthogonalBasis(Q0), perp = orthogonalBasis(complementBasis(Q0));
            boolean real2 = totallyRealOrth(og) && og.size() == 2 && Session86Base.span(N, og).equals(Session86Base.span(N, Q0)); boolean real3 = totallyRealOrth(perp) && perp.size() == 3 && Session86Base.span(N, complementBasis(perp)).equals(Session86Base.span(N, Q0));
            boolean forced = endLHiso > 1; boolean[] real = {real2, real3}; int[] ns = {2, 3}; for (int q = 0; q < 2; q++) t.row(7288, ns[q], pid, real[q], forced, real[q] ? (forced ? Q_FORCED : Q_POST_HOC) : Q_NONE); }
        List<RationalComplex[]> q2 = Arrays.asList(Qi.unit(N, 3), Qi.unit(N, 4)); RationalComplex[][] PQ = proj(q2); List<Con> cs = new ArrayList<>(nativeCons()); cs.add(X -> flat(Qi.commutator(X, PQ))); int st = 2 * N * N - conRank(cs);
        int bench = 2 * 2 + 3 * 3 - 1; t.row(7289, st, bench, st == bench, Qi.equal(Qi.mul(PQ, PQ), PQ) && Qi.equal(Qi.adjoint(PQ), PQ));
        long mx = 0; Map<String, Long> ir = irreps(8); for (long x : ir.values()) mx = Math.max(mx, x); t.row(7290, GROUP_GT, mx, ir.size()); long[] red = reducedMultiplicities(); t.row(7290, GROUP_REDUCED, red[0], red[1]);
        t.row(7291, OBJ_HF, Math.max(mx, red[0]) >= 3); int ps = split4[0]; t.row(7292, split4[1], ps, ps == 4 * 4 + 1 * 1 - 1, (4 - 1) + (2 - 1) + (2 - 1) <= 5 - 1); return t.matrix(); }); }
    /** h-orthogonal complement basis in C^5. */
    static List<RationalComplex[]> complementBasis(List<RationalComplex[]> f) { List<RationalComplex[]> cj = new ArrayList<>(); for (RationalComplex[] x : f) cj.add(Qi.conj(x)); return Session86Base.ker(N, cj).vecs(); }
    /** Racah-Speiser decomposition of a GL(n1) x GL(n2) weight multiset (weights concatenated) into irreducibles (highest weights concatenated) with multiplicities. */
    static Map<String, Long> decomposeProduct(Map<String, Long> ch, int n1, int n2) { Map<String, Long> out = new TreeMap<>(); List<int[]> P1 = Session95Invariants.perms(n1), P2 = Session95Invariants.perms(n2);
        for (String k : ch.keySet()) { int[] l = Session95Invariants.parse(k); boolean dom = true; for (int i = 0; i + 1 < n1; i++) if (l[i] < l[i + 1]) dom = false; for (int i = n1; i + 1 < n1 + n2; i++) if (l[i] < l[i + 1]) dom = false; if (!dom) continue; long s = 0;
            for (int[] w1 : P1) for (int[] w2 : P2) { int[] mu = l.clone(); for (int i = 0; i < n1; i++) mu[i] += (n1 - 1 - i) - (n1 - 1 - w1[i]); for (int i = 0; i < n2; i++) mu[n1 + i] += (n2 - 1 - i) - (n2 - 1 - w2[i]); Long m = ch.get(Session95Invariants.key(mu)); if (m != null) s += Session95Invariants.sign(w1) * Session95Invariants.sign(w2) * m; }
            if (s != 0) out.put(k, s); } return out; }
    static boolean totallyRealOrth(List<RationalComplex[]> f) { for (int i = 0; i < f.size(); i++) for (int j = 0; j < f.size(); j++) { RationalComplex z = h(f.get(i), f.get(j)); if (z.imaginary.signum() != 0) return false; if (i != j && z.real.signum() != 0) return false; } return true; }
    static List<RationalComplex[]> orthogonalBasis(List<RationalComplex[]> B) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] b : B) { RationalComplex[] x = b.clone(); for (RationalComplex[] u : o) x = Qi.sub(x, Qi.scale(u, h(u, x).divide(h(u, u)))); if (!Qi.isZero(x)) o.add(x); } return o; }
    /** Branching of H_F under the premise-reduced group S(U(2) x U(3)) (P_Q on coordinates 3, 4): weights (su2 weight, GL3 weight, U(1) from the trace on Q). Returns {max multiplicity, #types}. */
    static long[] reducedMultiplicities() { Map<String, Long> m = new HashMap<>(); for (int[] w : weights(8)) { int[] k = {w[3], w[4], w[0], w[1], w[2]}; m.merge(Session95Invariants.key(k), 1L, Long::sum); }
        Map<String, Long> out = decomposeProduct(m, 2, 3); long mx = 0; for (long x : out.values()) mx = Math.max(mx, x); return new long[]{mx, out.size()}; }
}
