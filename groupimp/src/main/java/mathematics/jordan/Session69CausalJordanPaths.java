package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.AlbertJordanElement;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 69 Blocks F-H (T2916-T2960): exact finite tests of the exceptional-Jordan paths P7 (CDT), P8 (CST) and P9 (CFS).
 * Jordan data are attached FIBREWISE: a section pair over a finite base B is V tensor Q^B with the pointwise triple product.
 * An operator A tensor 1 (A a base matrix) is a pair homomorphism with partner B tensor 1 iff A_xv B_xw A_xu = delta_{v=w=u} A_xv for all
 * x,v,w,u (given one nonzero fibre triple, verified); it is a derivation iff A_xv delta_{vwu} = A_xv delta_{xwu} + A_xw delta_{vxu} + A_xu delta_{vwx}.
 * These exact criteria decide which causal/incidence operators can act on the Jordan data. Status vocabulary is fixed by the caller.
 */
public final class Session69CausalJordanPaths {
    private Session69CausalJordanPaths() {}

    // ---------------- generic fibrewise criteria ----------------
    /** Number of index tuples (x,v,w,u) violating the homomorphism criterion for (A on V+, B on V-). */
    public static long homomorphismDefects(Rational[][] a, Rational[][] b) {
        int n = a.length; long bad = 0;
        for (int x = 0; x < n; x++) for (int v = 0; v < n; v++) for (int w = 0; w < n; w++) for (int u = 0; u < n; u++) {
            Rational lhs = a[x][v].multiply(b[x][w]).multiply(a[x][u]); Rational rhs = (v == w && w == u) ? a[x][v] : Rational.ZERO;
            if (!lhs.equals(rhs)) bad++;
        }
        return bad;
    }
    /** Number of index tuples violating the derivation criterion (A on both carriers). */
    public static long derivationDefects(Rational[][] a) {
        int n = a.length; long bad = 0;
        for (int x = 0; x < n; x++) for (int v = 0; v < n; v++) for (int w = 0; w < n; w++) for (int u = 0; u < n; u++) {
            Rational lhs = (v == w && w == u) ? a[x][v] : Rational.ZERO;
            Rational rhs = Rational.ZERO;
            if (x == w && w == u) rhs = rhs.add(a[x][v]); if (v == x && x == u) rhs = rhs.add(a[x][w]); if (v == w && w == x) rhs = rhs.add(a[x][u]);
            if (!lhs.equals(rhs)) bad++;
        }
        return bad;
    }
    /** Section pair V tensor Q^n as an explicit Jordan pair (for exhaustive identity checks on small bases). */
    public static JordanPairStructure sectionPair(JordanPairStructure fibre, int n) {
        int p = fibre.dimension(1), m = fibre.dimension(-1);
        JordanPairStructure.BasisProduct plus = (i, j, l) -> sectionTriple(fibre, 1, n, i, j, l), minus = (i, j, l) -> sectionTriple(fibre, -1, n, i, j, l);
        Rational[][] kp = null, km = null;
        if (fibre.hasKappa()) { kp = blockDiag(fibre.kappaMatrix(1), n); km = blockDiag(fibre.kappaMatrix(-1), n); }
        return new JordanPairStructure("Sections(" + fibre.name + "," + n + ")", p * n, m * n, plus, minus, kp, km);
    }
    private static Rational[] sectionTriple(JordanPairStructure f, int s, int n, int i, int j, int l) {
        int d = f.dimension(s), e = f.dimension(-s); Rational[] o = new Rational[d * n]; Arrays.fill(o, Rational.ZERO);
        int vi = i / d, vj = j / e, vl = l / d; if (vi != vj || vj != vl) return o;
        Rational[] t = f.basisTriple(s, i % d, j % e, l % d); for (int k = 0; k < d; k++) o[vi * d + k] = t[k]; return o;
    }
    private static Rational[][] blockDiag(Rational[][] k, int n) {
        int r = k.length, c = k[0].length; Rational[][] o = new Rational[r * n][c * n]; for (Rational[] row : o) Arrays.fill(row, Rational.ZERO);
        for (int v = 0; v < n; v++) for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) o[v * r + i][v * c + j] = k[i][j];
        return o;
    }
    static Rational[][] zero(int n) { Rational[][] o = new Rational[n][n]; for (Rational[] r : o) Arrays.fill(r, Rational.ZERO); return o; }
    static Rational[][] permutation(int[] p) { Rational[][] o = zero(p.length); for (int v = 0; v < p.length; v++) o[p[v]][v] = Rational.ONE; return o; }

    // ---------------- P7: CDT ----------------
    /** 1+1 CDT strip with T slices of L vertices (periodic): vertex (t,x) -> t*L+x, timelike links (t,x)->(t+1,x),(t+1,x+1). */
    public static Rational[][] cdtForwardIncidence(int slices, int length) {
        int n = slices * length; Rational[][] a = zero(n);
        for (int t = 0; t + 1 < slices; t++) for (int x = 0; x < length; x++) { a[(t + 1) * length + x][t * length + x] = Rational.ONE; a[(t + 1) * length + (x + 1) % length][t * length + x] = Rational.ONE; }
        return a;
    }
    /** Transfer operator averaging the two past neighbours (weights 1/2). */
    public static Rational[][] cdtAveragingTransfer(int slices, int length) {
        Rational[][] a = cdtForwardIncidence(slices, length); Rational h = Rational.of(1, 2);
        for (int i = 0; i < a.length; i++) for (int j = 0; j < a.length; j++) if (a[i][j].signum() != 0) a[i][j] = h;
        return a;
    }
    /** Time reversal of the strip: (t,x) -> (T-1-t, x) (a base automorphism of the foliation, reversing time orientation). */
    public static Rational[][] cdtTimeReversal(int slices, int length) {
        int[] p = new int[slices * length]; for (int t = 0; t < slices; t++) for (int x = 0; x < length; x++) p[t * length + x] = (slices - 1 - t) * length + x; return permutation(p);
    }
    public static Rational[][] cdtSpatialTranslation(int slices, int length) {
        int[] p = new int[slices * length]; for (int t = 0; t < slices; t++) for (int x = 0; x < length; x++) p[t * length + x] = t * length + (x + 1) % length; return permutation(p);
    }
    /** Pullback along the refinement vertex map L -> 2L (fine vertex 2x and 2x+1 both read coarse vertex x): rows have a single 1. */
    public static Rational[][] refinementPullback(int coarse) { Rational[][] a = new Rational[2 * coarse][coarse]; for (Rational[] r : a) Arrays.fill(r, Rational.ZERO); for (int y = 0; y < 2 * coarse; y++) a[y][y / 2] = Rational.ONE; return a; }
    /** Midpoint-averaging refinement: fine 2x reads x, fine 2x+1 reads (x + x+1)/2 periodically. */
    public static Rational[][] refinementMidpoint(int coarse) { Rational[][] a = new Rational[2 * coarse][coarse]; for (Rational[] r : a) Arrays.fill(r, Rational.ZERO); Rational h = Rational.of(1, 2); for (int x = 0; x < coarse; x++) { a[2 * x][x] = Rational.ONE; a[2 * x + 1][x] = h; a[2 * x + 1][(x + 1) % coarse] = a[2 * x + 1][(x + 1) % coarse].add(h); } return a; }
    /** Homomorphism defects for a rectangular base map (fine x coarse), same matrix on both carriers. */
    public static long rectangularHomomorphismDefects(Rational[][] a) {
        int r = a.length, c = a[0].length; long bad = 0;
        for (int x = 0; x < r; x++) for (int v = 0; v < c; v++) for (int w = 0; w < c; w++) for (int u = 0; u < c; u++) {
            Rational lhs = a[x][v].multiply(a[x][w]).multiply(a[x][u]); Rational rhs = (v == w && w == u) ? a[x][v] : Rational.ZERO; if (!lhs.equals(rhs)) bad++; }
        return bad;
    }
    /** Witness of the fibre: the Albert triple {E00,E00,E00} = E00 is nonzero, so the base criteria are exact. */
    public static boolean nonzeroFibreTriple() { Rational[] t = ExceptionalJordanPairs.albertTriple(0, 0, 0); return t[0].equals(Rational.ONE); }

    /**
     * Asynchronous local tripotent selection on the Albert section triple (T2922-T2924): e(v) = E_{k(v)k(v)} or 0 per vertex.
     * Returns {is tripotent, dim P1, dim P1/2, dim P0} of the section, computed fibrewise from the exact Peirce projectors.
     */
    public static int[] asynchronousSelection(int[] choice) {
        JordanPairStructure a = ExceptionalJordanPairs.albertPair(); int d1 = 0, dh = 0, d0 = 0; boolean trip = true;
        for (int c : choice) {
            if (c < 0) { d0 += 27; continue; }
            RationalComplex[] e = ExceptionalJordanPairs.albertDiagonal(c);
            if (!JordanTripleAnalysis.isTripotent(a, e)) { trip = false; continue; }
            JordanTripleAnalysis.Peirce p = peirceCache(c); d1 += p.dim1; dh += p.dimHalf; d0 += p.dim0;
        }
        return new int[]{trip ? 1 : 0, d1, dh, d0};
    }
    private static final JordanTripleAnalysis.Peirce[] PEIRCE = new JordanTripleAnalysis.Peirce[3];
    static synchronized JordanTripleAnalysis.Peirce peirceCache(int c) { if (PEIRCE[c] == null) PEIRCE[c] = JordanTripleAnalysis.peirce(ExceptionalJordanPairs.albertPair(), ExceptionalJordanPairs.albertDiagonal(c)); return PEIRCE[c]; }

    /** Albert generic norm N and trace on rational coordinates (native implementation). */
    public static Rational norm(Rational[] x) { return new AlbertJordanElement(new RationalVector(x)).determinant(); }
    public static Rational trace(Rational[] x) { return x[0].add(x[1]).add(x[2]); }
    /**
     * Invariance of the Jordan-invariant action density lambda1 tr(e) + lambda2 N(e) under all 52 f4 derivations at an exact element e
     * (T2929): returns {derivations tested, trace failures, norm failures}. The first-order variation of N is (N(e+h)-N(e-h))/2 - N(h).
     */
    public static int[] actionInvariance(Rational[] e) {
        List<Rational[]> der = ExceptionalLieCertificates.albertInnerDerivations(); int tf = 0, nf = 0;
        for (Rational[] f : der) {
            Rational[][] D = ExceptionalLieCertificates.block(f, 0, 27); Rational[] h = JordanPairStructure.mulVec(D, e);
            if (trace(h).signum() != 0) tf++;
            Rational c1 = norm(add(e, h)).subtract(norm(sub(e, h))).multiply(Rational.of(1, 2)).subtract(norm(h));
            if (c1.signum() != 0) nf++;
        }
        return new int[]{der.size(), tf, nf};
    }
    static Rational[] add(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    static Rational[] sub(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }

    // ---------------- P8: CST ----------------
    /** Order automorphisms of a finite poset given by its strict relation matrix rel[i][j] = 1 iff i < j (brute force, n <= 7). */
    public static List<int[]> orderAutomorphisms(int[][] rel) {
        int n = rel.length; if (n > 7) throw MathFailure.invalid("Poset automorphism enumeration supports at most 7 elements");
        List<int[]> out = new ArrayList<>(); permute(new int[n], new boolean[n], 0, rel, out); return out;
    }
    private static void permute(int[] p, boolean[] used, int k, int[][] rel, List<int[]> out) {
        int n = rel.length; if (k == n) { for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (rel[i][j] != rel[p[i]][p[j]]) return; out.add(p.clone()); return; }
        for (int v = 0; v < n; v++) if (!used[v]) { used[v] = true; p[k] = v; permute(p, used, k + 1, rel, out); used[v] = false; }
    }
    public static int[][] chain(int n) { int[][] r = new int[n][n]; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) r[i][j] = 1; return r; }
    public static int[][] diamond() { int[][] r = new int[4][4]; r[0][1] = r[0][2] = r[0][3] = r[1][3] = r[2][3] = 1; return r; }
    public static int[][] antichain(int n) { return new int[n][n]; }
    /** Number of related pairs R; the ordering fraction is R / C(n,2) (input of Myrheim-Meyer estimators). */
    public static int relations(int[][] rel) { int c = 0; for (int[] r : rel) for (int x : r) c += x; return c; }
    /** Link matrix (covering relations). */
    public static Rational[][] links(int[][] rel) {
        int n = rel.length; Rational[][] a = zero(n);
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (rel[i][j] == 1) { boolean cover = true; for (int k = 0; k < n; k++) if (rel[i][k] == 1 && rel[k][j] == 1) cover = false; if (cover) a[j][i] = Rational.ONE; }
        return a;
    }
    public static Rational[][] causal(int[][] rel) { int n = rel.length; Rational[][] a = zero(n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (rel[i][j] == 1) a[j][i] = Rational.ONE; return a; }
    /** Restriction of sections to an induced subposet (rows: sub elements, single 1). */
    public static Rational[][] restriction(int n, int[] sub) { Rational[][] a = new Rational[sub.length][n]; for (Rational[] r : a) Arrays.fill(r, Rational.ZERO); for (int i = 0; i < sub.length; i++) a[i][sub[i]] = Rational.ONE; return a; }
    /** Past-cardinality profile |{y < x}| (order invariant). */
    public static int[] pastCardinality(int[][] rel) { int n = rel.length; int[] o = new int[n]; for (int x = 0; x < n; x++) for (int y = 0; y < n; y++) o[x] += rel[y][x]; return o; }
    /** Is the integer labelling invariant under every automorphism? */
    public static boolean invariant(int[] labels, List<int[]> autos) { for (int[] p : autos) for (int x = 0; x < labels.length; x++) if (labels[p[x]] != labels[x]) return false; return true; }

    // ---------------- P9: CFS ----------------
    /** Embedding H3(Q(i)) -> H3(O_Q) through C = span(1, e_k): coordinates (a,b,c, z01, z02, z12) to Albert. */
    public static Rational[] embedHermitian(RationalComplex[][] x, int unit) {
        if (unit < 1 || unit > 7) throw MathFailure.invalid("Imaginary octonion unit must be 1..7");
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) if (!x[j][i].equals(x[i][j].conjugate())) throw MathFailure.invalid("CFS local operator must be Hermitian");
        Rational[] o = new Rational[27]; Arrays.fill(o, Rational.ZERO); for (int i = 0; i < 3; i++) o[i] = x[i][i].real;
        int[][] slots = {{0, 1, 3}, {0, 2, 11}, {1, 2, 19}};
        for (int[] s : slots) { o[s[2]] = x[s[0]][s[1]].real; o[s[2] + unit] = x[s[0]][s[1]].imaginary; }
        return o;
    }
    /** Real basis of H3(Q(i)) (9 elements). */
    public static List<RationalComplex[][]> hermitianBasis() {
        List<RationalComplex[][]> b = new ArrayList<>();
        for (int i = 0; i < 3; i++) { RationalComplex[][] m = Qi.zero(3, 3); m[i][i] = Qi.ONE; b.add(m); }
        int[][] pr = {{0, 1}, {0, 2}, {1, 2}};
        for (int[] p : pr) { RationalComplex[][] m = Qi.zero(3, 3); m[p[0]][p[1]] = Qi.ONE; m[p[1]][p[0]] = Qi.ONE; b.add(m); RationalComplex[][] q = Qi.zero(3, 3); q[p[0]][p[1]] = Qi.I; q[p[1]][p[0]] = Qi.I.negate(); b.add(q); }
        return b;
    }
    public static RationalComplex[][] jordan(RationalComplex[][] x, RationalComplex[][] y) { return Qi.scale(Qi.add(Qi.mul(x, y), Qi.mul(y, x)), Rational.of(1, 2)); }
    /** Jordan homomorphism defects of the embedding through e_unit on all basis pairs (T2948/T2949). */
    public static int embeddingDefects(int unit) {
        List<RationalComplex[][]> b = hermitianBasis(); int bad = 0;
        for (int i = 0; i < b.size(); i++) for (int j = i; j < b.size(); j++) if (!Arrays.equals(embedHermitian(jordan(b.get(i), b.get(j)), unit), ExceptionalJordanPairs.jordan(embedHermitian(b.get(i), unit), embedHermitian(b.get(j), unit)))) bad++;
        return bad;
    }
    /** Characteristic-coefficient identities trace, S (sum of principal 2-minors) and det = Albert (T, S, N) on the embedding, proved by polarisation. */
    public static int[] characteristicPolynomialCertificate(int unit) {
        List<RationalComplex[][]> b = hermitianBasis(); int sBad = 0, nBad = 0, pairs = 0, triples = 0;
        for (int i = 0; i < 9; i++) for (int j = i; j < 9; j++) { pairs++; RationalComplex[][] x = b.get(i), y = b.get(j);
            Rational lhs = s2(Qi.add(x, y)).subtract(s2(x)).subtract(s2(y)); Rational rhs = albertS(add(embedHermitian(x, unit), embedHermitian(y, unit))).subtract(albertS(embedHermitian(x, unit))).subtract(albertS(embedHermitian(y, unit)));
            if (!lhs.equals(rhs)) sBad++; }
        for (int i = 0; i < 9; i++) for (int j = i; j < 9; j++) for (int k = j; k < 9; k++) { triples++;
            if (!polar3Det(b.get(i), b.get(j), b.get(k)).equals(polar3Norm(embedHermitian(b.get(i), unit), embedHermitian(b.get(j), unit), embedHermitian(b.get(k), unit)))) nBad++; }
        return new int[]{pairs, sBad, triples, nBad};
    }
    static Rational s2(RationalComplex[][] x) { RationalComplex s = Qi.ZERO; for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) s = s.add(x[i][i].multiply(x[j][j]).subtract(x[i][j].multiply(x[j][i]))); return s.real; }
    static Rational det3(RationalComplex[][] m) { RationalComplex d = m[0][0].multiply(m[1][1].multiply(m[2][2]).subtract(m[1][2].multiply(m[2][1]))).subtract(m[0][1].multiply(m[1][0].multiply(m[2][2]).subtract(m[1][2].multiply(m[2][0])))).add(m[0][2].multiply(m[1][0].multiply(m[2][1]).subtract(m[1][1].multiply(m[2][0])))); if (d.imaginary.signum() != 0) throw MathFailure.undefined("Hermitian determinant must be real"); return d.real; }
    static Rational albertS(Rational[] x) { Rational t = trace(x); Rational t2 = trace(ExceptionalJordanPairs.jordan(x, x)); return t.multiply(t).subtract(t2).multiply(Rational.of(1, 2)); }
    static Rational polar3Det(RationalComplex[][] x, RationalComplex[][] y, RationalComplex[][] z) { return det3(Qi.add(Qi.add(x, y), z)).subtract(det3(Qi.add(x, y))).subtract(det3(Qi.add(x, z))).subtract(det3(Qi.add(y, z))).add(det3(x)).add(det3(y)).add(det3(z)); }
    static Rational polar3Norm(Rational[] x, Rational[] y, Rational[] z) { return norm(add(add(x, y), z)).subtract(norm(add(x, y))).subtract(norm(add(x, z))).subtract(norm(add(y, z))).add(norm(x)).add(norm(y)).add(norm(z)); }
    /** U_x y = 2 x.(x.y) - (x.x).y in the Albert algebra. */
    public static Rational[] quadraticRep(Rational[] x, Rational[] y) { Rational[] xy = ExceptionalJordanPairs.jordan(x, y); Rational[] a = ExceptionalJordanPairs.jordan(x, xy); return sub(add(a, a), ExceptionalJordanPairs.jordan(ExceptionalJordanPairs.jordan(x, x), y)); }
    /** CFS spectral weight sum lambda_i^2 of xy equals the Jordan invariant T(U_x y, y) = tr((U_x y).y) on the embedding (T2944). */
    public static Rational[] spectralSquareCertificate(RationalComplex[][] x, RationalComplex[][] y, int unit) {
        Rational cfs = Qi.trace(Qi.mul(Qi.mul(x, y), Qi.mul(x, y))).real;
        Rational[] jx = embedHermitian(x, unit), jy = embedHermitian(y, unit);
        Rational jordanSide = trace(ExceptionalJordanPairs.jordan(quadraticRep(jx, jy), jy));
        return new Rational[]{cfs, jordanSide};
    }
    /** Pair functional S(e,f) = T(U_e f, f) on Albert idempotents. */
    public static Rational pairFunctional(Rational[] e, Rational[] f) { return trace(ExceptionalJordanPairs.jordan(quadraticRep(e, f), f)); }
    /** Derivation defects of L_x and of [L_x, L_y] on the Albert algebra (all basis pairs). */
    public static long[] multiplicationDerivationDefects(Rational[] x, Rational[] y) {
        Rational[][] lx = left(x), ly = left(y); Rational[][] c = JordanPairStructure.mul(lx, ly), d = JordanPairStructure.mul(ly, lx);
        Rational[] lxf = flat(lx), comm = new Rational[729]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) comm[i * 27 + j] = c[i][j].subtract(d[i][j]);
        return new long[]{ExceptionalLieCertificates.albertDerivationDefects(Collections.singletonList(lxf)), ExceptionalLieCertificates.albertDerivationDefects(Collections.singletonList(comm))};
    }
    static Rational[][] left(Rational[] x) { Rational[][] l = new Rational[27][27]; for (int j = 0; j < 27; j++) { Rational[] c = ExceptionalJordanPairs.jordan(x, ExceptionalJordanPairs.unitVec(27, j)); for (int i = 0; i < 27; i++) l[i][j] = c[i]; } return l; }
    static Rational[] flat(Rational[][] m) { Rational[] o = new Rational[729]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) o[i * 27 + j] = m[i][j]; return o; }
    public static RationalMatrix matrix(List<Rational[]> rows) { return new RationalMatrix(rows.toArray(new Rational[0][])); }
}
