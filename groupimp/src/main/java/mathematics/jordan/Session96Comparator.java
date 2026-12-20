package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 96 Block F (T7496-T7515): two separately typed EXTERNAL_COMPARATOR branches on the S95 one-generation finite space H_F = C^32 (particles 0-15, antiparticles 16-31; flavour (nu_R, e_R, nu_L, e_L) x
 * colour (lepton, 3 quark colours): colour 0 at [0, 1, 2, 3], colour c+1 at [4+c, 7+c, 10+c, 13+c]; J = S94 Jm(1) antilinear, Gamma and D_F from S95 Session95Spectral.cc()).
 * CC08_WHY_SM (Chamseddine-Connes, arXiv:0706.3688): initial A = M_2(H) + M_4(C) acting as M_2(H) on flavour (particles) and M_4(C) on colour (antiparticles); irreducibility of (A, H, J) and the separating
 * vector are checked at this initial stage; then the grading gives A^ev = H_R + H_L + M_4(C); then the order-one subalgebra A_F = C + H + M_3(C) for the S95 D_F with its Majorana block, with maximality
 * proved by the linear order-one closure. CCM07_ALR (Chamseddine-Connes-Marcolli, hep-th/0610241): A_LR = C + H_L + H_R + M_3(C) on M_F = E + E^0 (dim 32), the off-diagonal block T (Majorana nu_R - nu_R-bar),
 * the maximal subalgebra A(T) commuting with T, and N = 3 generations as an INPUT. Exact arithmetic over Q(i) except where a rank over F_p (p = 2^31 - 1) bounds a kernel from above and an exact
 * witness of the same dimension bounds it from below (both recorded). Rows begin with the task number.
 */
public final class Session96Comparator {
    private Session96Comparator() {}
    static Session69Certificates.Table table() { return Session85Base.table(); }
    static final int N = 32, HALF = 16;
    /** Branch type codes (T7496). */
    static final int CC08_WHY_SM = 1, CCM07_ALR = 2;
    /** CCM07 section 2: the number of generations N = 3 is an input of the construction (multiplicity space C^N of M_F); declared source fact. */
    static final boolean SRC_CCM07_N_INPUT = true;
    /** Comparator results are EXTERNAL_COMPARATOR (provenance code 4 in the S96 matrix) and never enter STRICT. */
    static final int PROV_EXTERNAL_COMPARATOR = 4;
    static final int[][] COLOUR = {{0, 1, 2, 3}, {4, 7, 10, 13}, {5, 8, 11, 14}, {6, 9, 12, 15}};
    static int idx(int f, int col) { return COLOUR[col][f]; }
    static final RationalComplex Z = Qi.ZERO, O = Qi.ONE, I = Qi.I;

    // ------------------------------------------------------------------ algebra elements: (a = 4x4 flavour matrix on particles, m = 4x4 colour matrix on antiparticles)
    static final class El { final RationalComplex[][] a, m; final String name; El(String n, RationalComplex[][] a, RationalComplex[][] m) { name = n; this.a = a; this.m = m; } }
    static RationalComplex[][] z4() { return Qi.zero(4, 4); }
    static RationalComplex[][][] quat() { return new RationalComplex[][][]{{{O, Z}, {Z, O}}, {{I, Z}, {Z, I.negate()}}, {{Z, O.negate()}, {O, Z}}, {{Z, I}, {I, Z}}}; }
    static RationalComplex[][] block(int r, int s, RationalComplex[][] h) { RationalComplex[][] a = z4(); for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) a[2 * r + i][2 * s + j] = h[i][j]; return a; }
    static RationalComplex[][] unit(int a, int b, RationalComplex s) { RationalComplex[][] o = z4(); o[a][b] = s; return o; }
    static RationalComplex[][] pi(El e) { RationalComplex[][] M = Qi.zero(N, N);
        for (int col = 0; col < 4; col++) for (int f = 0; f < 4; f++) for (int g = 0; g < 4; g++) if (!Qi.isZero(e.a[f][g])) M[idx(f, col)][idx(g, col)] = e.a[f][g];
        for (int f = 0; f < 4; f++) for (int c = 0; c < 4; c++) for (int d = 0; d < 4; d++) if (!Qi.isZero(e.m[c][d])) M[HALF + idx(f, c)][HALF + idx(f, d)] = e.m[c][d];
        return M; }
    /** CC08 initial algebra M_2(H) + M_4(C): 16 + 32 real generators. */
    static List<El> algA() { List<El> o = new ArrayList<>(); RationalComplex[][][] H = quat(); for (int r = 0; r < 2; r++) for (int s = 0; s < 2; s++) for (int k = 0; k < 4; k++) o.add(new El("M2H" + r + s + k, block(r, s, H[k]), z4()));
        for (int a = 0; a < 4; a++) for (int b = 0; b < 4; b++) for (RationalComplex s : new RationalComplex[]{O, I}) o.add(new El("M4C" + a + b, z4(), unit(a, b, s))); return o; }
    /** Even part generators: H_R (block 00), H_L (block 11), M_4(C). */
    static List<El> algEven() { List<El> o = new ArrayList<>(); for (El e : algA()) if (!e.name.startsWith("M2H01") && !e.name.startsWith("M2H10")) o.add(e); return o; }
    /** A_F = C + H + M_3(C): lambda -&gt; (diag(lambda, lambda-bar) on (nu_R, e_R), lambda on colour 0), H_L, M_3 on colours 1-3. */
    static List<El> algF() { List<El> o = new ArrayList<>(); for (RationalComplex l : new RationalComplex[]{O, I}) { RationalComplex[][] a = z4(); a[0][0] = l; a[1][1] = l.conjugate(); o.add(new El("C", a, unit(0, 0, l))); }
        RationalComplex[][][] H = quat(); for (int k = 0; k < 4; k++) o.add(new El("HL" + k, block(1, 1, H[k]), z4())); for (int a = 1; a < 4; a++) for (int b = 1; b < 4; b++) for (RationalComplex s : new RationalComplex[]{O, I}) o.add(new El("M3", z4(), unit(a, b, s))); return o; }
    /** A_LR = C + H_L + H_R + M_3(C) (CCM07): C on colour 0 of the antiparticles only. */
    static List<El> algLR() { List<El> o = new ArrayList<>(); for (RationalComplex l : new RationalComplex[]{O, I}) o.add(new El("C", z4(), unit(0, 0, l))); RationalComplex[][][] H = quat();
        for (int k = 0; k < 4; k++) o.add(new El("HL" + k, block(1, 1, H[k]), z4())); for (int k = 0; k < 4; k++) o.add(new El("HR" + k, block(0, 0, H[k]), z4()));
        for (int a = 1; a < 4; a++) for (int b = 1; b < 4; b++) for (RationalComplex s : new RationalComplex[]{O, I}) o.add(new El("M3", z4(), unit(a, b, s))); return o; }

    // ------------------------------------------------------------------ sparse-aware exact matrix helpers
    static RationalComplex[][] mul(RationalComplex[][] A, RationalComplex[][] B) { int n = A.length; RationalComplex[][] C = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { RationalComplex a = A[i][k]; if (Qi.isZero(a)) continue; for (int j = 0; j < n; j++) if (!Qi.isZero(B[k][j])) C[i][j] = C[i][j].add(a.multiply(B[k][j])); } return C; }
    static RationalComplex[][] com(RationalComplex[][] A, RationalComplex[][] B) { return Qi.sub(mul(A, B), mul(B, A)); }
    static boolean zero(RationalComplex[][] A) { for (RationalComplex[] r : A) for (RationalComplex x : r) if (!Qi.isZero(x)) return false; return true; }
    static RationalComplex[][] J() { return Session94Spectral.Jm(1); }
    /** b^o = J b J^-1 (J antilinear: Jm conj(.) with Jm real, Jm^-1 = Jm for eps = 1). */
    static RationalComplex[][] opp(RationalComplex[][] b) { RationalComplex[][] Jm = J(); return mul(mul(Jm, Qi.conj(b)), Jm); }
    static boolean orderOne(List<RationalComplex[][]> P, RationalComplex[][] D) { for (RationalComplex[][] a : P) { RationalComplex[][] c = com(D, a); for (RationalComplex[][] b : P) if (!zero(com(c, opp(b)))) return false; } return true; }
    static boolean orderZero(List<RationalComplex[][]> P) { for (RationalComplex[][] a : P) for (RationalComplex[][] b : P) if (!zero(com(a, opp(b)))) return false; return true; }
    static List<RationalComplex[][]> pis(List<El> L) { List<RationalComplex[][]> o = new ArrayList<>(); for (El e : L) o.add(pi(e)); return o; }

    /** Exact incremental row echelon over Q (real unknowns): rank of the span of the added rows. */
    static final class Ech { final List<Rational[]> rows = new ArrayList<>(); final List<Integer> piv = new ArrayList<>(); final int m; Ech(int m) { this.m = m; }
        boolean add(Rational[] r0) { Rational[] r = r0.clone(); for (int k = 0; k < rows.size(); k++) { int p = piv.get(k); if (r[p].signum() != 0) { Rational f = r[p]; Rational[] b = rows.get(k); for (int j = 0; j < m; j++) if (b[j].signum() != 0) r[j] = r[j].subtract(f.multiply(b[j])); } }
            int p = -1; for (int j = 0; j < m; j++) if (r[j].signum() != 0) { p = j; break; } if (p < 0) return false; Rational iv = Rational.ONE.divide(r[p]); for (int j = 0; j < m; j++) r[j] = r[j].multiply(iv);
            for (int k = 0; k < rows.size(); k++) { Rational[] b = rows.get(k); if (b[p].signum() != 0) { Rational f = b[p]; for (int j = 0; j < m; j++) b[j] = b[j].subtract(f.multiply(r[j])); } } rows.add(r); piv.add(p); return true; }
        int rank() { return rows.size(); } }
    /** Kernel dimension of a real-linear map x -&gt; sum x_i M_i (M_i complex matrices), exact. */
    static int kernelDim(List<RationalComplex[][]> M) { int m = M.size(), n = M.get(0).length, c = M.get(0)[0].length; Ech e = new Ech(m);
        for (int i = 0; i < n; i++) for (int j = 0; j < c; j++) for (int part = 0; part < 2; part++) { Rational[] r = new Rational[m]; boolean nz = false; for (int k = 0; k < m; k++) { RationalComplex x = M.get(k)[i][j]; r[k] = part == 0 ? x.real : x.imaginary; if (r[k].signum() != 0) nz = true; } if (nz) { e.add(r); if (e.rank() == m) return 0; } }
        return m - e.rank(); }
    static List<Rational[]> kernelBasis(List<RationalComplex[][]> M) { int m = M.size(), n = M.get(0).length, c = M.get(0)[0].length; List<Rational[]> rows = new ArrayList<>(); Ech e = new Ech(m);
        for (int i = 0; i < n; i++) for (int j = 0; j < c; j++) for (int part = 0; part < 2; part++) { Rational[] r = new Rational[m]; boolean nz = false; for (int k = 0; k < m; k++) { RationalComplex x = M.get(k)[i][j]; r[k] = part == 0 ? x.real : x.imaginary; if (r[k].signum() != 0) nz = true; } if (nz) e.add(r); }
        Rational[][] A = e.rows.toArray(new Rational[0][]); return A.length == 0 ? identityRows(m) : Session96Base.kernel(A); }
    static List<Rational[]> identityRows(int m) { List<Rational[]> o = new ArrayList<>(); for (int i = 0; i < m; i++) { Rational[] r = new Rational[m]; Arrays.fill(r, Rational.ZERO); r[i] = Rational.ONE; o.add(r); } return o; }
    static RationalComplex[][] combo(List<RationalComplex[][]> P, Rational[] x) { RationalComplex[][] o = Qi.zero(N, N); for (int k = 0; k < P.size(); k++) if (x[k].signum() != 0) o = Qi.add(o, Qi.scale(P.get(k), x[k])); return o; }


    /** Structure constants of the monomial basis P (products of basis units are 0 or +-one unit; anything else is an error): st[p][q] = (sign, index) or null. */
    static int[][][] structure(List<RationalComplex[][]> P) { int m = P.size(); int[][][] st = new int[m][m][]; for (int p = 0; p < m; p++) for (int q = 0; q < m; q++) { RationalComplex[][] x = mul(P.get(p), P.get(q)); if (zero(x)) continue;
            for (int r = 0; r < m && st[p][q] == null; r++) { if (Qi.equal(x, P.get(r))) st[p][q] = new int[]{1, r}; else if (Qi.equal(x, Qi.scale(P.get(r), Qi.of(-1, 0)))) st[p][q] = new int[]{-1, r}; }
            if (st[p][q] == null) throw new IllegalStateException("basis not monomial"); } return st; }
    static Rational[] prod(int[][][] st, Rational[] x, Rational[] y) { int m = x.length; Rational[] o = new Rational[m]; Arrays.fill(o, Rational.ZERO); for (int p = 0; p < m; p++) if (x[p].signum() != 0) for (int q = 0; q < m; q++) if (y[q].signum() != 0 && st[p][q] != null) { Rational c = x[p].multiply(y[q]); o[st[p][q][1]] = st[p][q][0] > 0 ? o[st[p][q][1]].add(c) : o[st[p][q][1]].subtract(c); } return o; }
    /**
     * Largest subalgebra contained in the linear space S (coefficient vectors over the basis P): S_(k+1) = {a in S_k : a s, s a in S_k for all s in S_k}; every subalgebra inside S lies in every S_k, the limit is closed under products.
     */
    static List<Rational[]> largestSubalgebra(List<RationalComplex[][]> P, List<Rational[]> S0) { int[][][] st = structure(P); List<Rational[]> S = S0;
        while (!S.isEmpty()) { int s = S.size(), m = P.size(); List<Rational[]> N = Session96Base.kernel(S.toArray(new Rational[0][])); List<Rational[]> rows = new ArrayList<>();
            Rational[][][] L = new Rational[s][s][], R = new Rational[s][s][]; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) { L[i][j] = prod(st, S.get(i), S.get(j)); R[i][j] = prod(st, S.get(j), S.get(i)); }
            for (int j = 0; j < s; j++) for (Rational[] n : N) for (Rational[][][] T : new Rational[][][][]{L, R}) { Rational[] row = new Rational[s]; boolean nz = false; for (int i = 0; i < s; i++) { Rational a = Rational.ZERO; for (int k = 0; k < m; k++) if (n[k].signum() != 0 && T[i][j][k].signum() != 0) a = a.add(n[k].multiply(T[i][j][k])); row[i] = a; nz |= a.signum() != 0; } if (nz) rows.add(row); }
            if (rows.isEmpty()) return S; List<Rational[]> c = Session96Base.kernel(rows.toArray(new Rational[0][])); if (c.size() == s) return S;
            List<Rational[]> next = new ArrayList<>(); for (Rational[] x : c) { Rational[] y = new Rational[m]; Arrays.fill(y, Rational.ZERO); for (int i = 0; i < s; i++) if (x[i].signum() != 0) for (int k = 0; k < m; k++) y[k] = y[k].add(x[i].multiply(S.get(i)[k])); next.add(y); } S = next; }
        return S; }


    /** Complement W of span(PF) inside span{combo(PE, x) : x in B}: greedy exact rank extension. */
    static List<RationalComplex[][]> complement(List<RationalComplex[][]> PE, List<Rational[]> B, List<RationalComplex[][]> PF) { List<RationalComplex[][]> cur = new ArrayList<>(PF), W = new ArrayList<>(); int r = cur.size() - kernelDim(cur);
        for (Rational[] x : B) { RationalComplex[][] g = combo(PE, x); cur.add(g); int r2 = cur.size() - kernelDim(cur); if (r2 > r) { W.add(g); r = r2; } else cur.remove(cur.size() - 1); } return W; }
    /** Real quadratic forms q_r(x) = component r of [[D, x], x^o] on W (symmetric w x w matrices from polarisation, distinct non-zero ones). */
    static List<Rational[][]> quadForms(List<RationalComplex[][]> W, RationalComplex[][] D) { int w = W.size(); RationalComplex[][][][] Bm = new RationalComplex[w][w][][];
        for (int i = 0; i < w; i++) for (int j = 0; j < w; j++) { RationalComplex[][] x = com(com(D, W.get(i)), opp(W.get(j))), y = com(com(D, W.get(j)), opp(W.get(i))); Bm[i][j] = Qi.add(x, y); }
        List<Rational[][]> o = new ArrayList<>(); for (int a = 0; a < N; a++) for (int b = 0; b < N; b++) for (int part = 0; part < 2; part++) { Rational[][] q = new Rational[w][w]; boolean nz = false;
            for (int i = 0; i < w; i++) for (int j = 0; j < w; j++) { RationalComplex z = Bm[i][j][a][b]; q[i][j] = (part == 0 ? z.real : z.imaginary).divide(Rational.of(2)); nz |= q[i][j].signum() != 0; }
            if (nz) { boolean dup = false; for (Rational[][] e : o) dup |= Arrays.deepEquals(e, q); if (!dup) o.add(q); } } return o; }
    /** A sign-definite real symmetric matrix (all leading principal minors of q or -q positive), exact. */
    static boolean definite(Rational[][] q) { int n = q.length; boolean pos = true, neg = true; for (int k = 1; k <= n; k++) { Rational[][] m = new Rational[k][k]; for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) m[i][j] = q[i][j]; Rational d = Session96Base.det(m); pos &= d.signum() > 0; neg &= (k % 2 == 1 ? -d.signum() : d.signum()) > 0; } return pos || neg; }


    /** q or -q positive semidefinite (all principal minors non-negative), exact. */
    static boolean semidefinite(Rational[][] q) { int n = q.length; boolean pos = true, neg = true; for (int mask = 1; mask < (1 << n); mask++) { int k = Integer.bitCount(mask); int[] ix = new int[k]; int c = 0; for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) ix[c++] = i;
            Rational[][] m = new Rational[k][k]; for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) m[i][j] = q[ix[i]][ix[j]]; int s = Session96Base.det(m).signum(); pos &= s >= 0; neg &= (k % 2 == 1 ? -s : s) >= 0; } return pos || neg; }
    /**
     * Exact certificate that the quadratic forms have no common non-zero real zero: repeatedly restrict to the kernel of a non-zero semidefinite form (its real zero set);
     * in dimension 2 a non-zero resultant of two binary forms excludes a common zero. Returns false when no certificate is found (inconclusive).
     */
    static boolean noCommonRealZero(List<Rational[][]> forms0) { List<Rational[][]> forms = forms0; int k = forms.isEmpty() ? 0 : forms.get(0).length;
        while (k > 0) { Rational[][] sd = null; for (Rational[][] q : forms) { boolean nz = false; for (Rational[] r : q) for (Rational x : r) nz |= x.signum() != 0; if (nz && semidefinite(q)) { sd = q; break; } }
            if (sd == null) { if (k != 2) return false; for (Rational[][] a : forms) for (Rational[][] b : forms) if (binaryResultant(a, b).signum() != 0) return true; return false; }
            List<Rational[]> K = Session96Base.kernel(sd); if (K.isEmpty()) return true; int kk = K.size(); List<Rational[][]> next = new ArrayList<>();
            for (Rational[][] q : forms) { Rational[][] r = new Rational[kk][kk]; boolean nz = false; for (int a = 0; a < kk; a++) for (int b = 0; b < kk; b++) { Rational s = Rational.ZERO; for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) s = s.add(K.get(a)[i].multiply(q[i][j]).multiply(K.get(b)[j])); r[a][b] = s; nz |= s.signum() != 0; } if (nz) next.add(r); }
            if (next.isEmpty()) return false; forms = next; k = kk; }
        return true; }
    /** Resultant of the binary quadratic forms a x^2 + 2b xy + c y^2 (Sylvester 4x4 of the two quadratics in x/y). */
    static Rational binaryResultant(Rational[][] p, Rational[][] q) { Rational a = p[0][0], b = p[0][1].multiply(Rational.of(2)), c = p[1][1], d = q[0][0], e = q[0][1].multiply(Rational.of(2)), f = q[1][1], z = Rational.ZERO;
        return Session96Base.det(new Rational[][]{{a, b, c, z}, {z, a, b, c}, {d, e, f, z}, {z, d, e, f}}); }

    // ------------------------------------------------------------------ commutant of (pi(A), J) over F_p (upper bound) with exact witnesses (lower bound)
    static final long P = 2147483647L;
    static long md(long a) { a %= P; return a < 0 ? a + P : a; }
    static long modR(Rational r) { java.math.BigInteger p = java.math.BigInteger.valueOf(P); return md(r.numerator().mod(p).longValue() * r.denominator().modInverse(p).longValue() % P); }
    /** Real dimension (over F_p) of {X in M_32(C) : [X, g] = 0 for all generators g, Jm conj(X) Jm = X}; unknowns Re X, Im X (2048). */
    static int commutantDimModP(List<RationalComplex[][]> gens, boolean withJ) { int n = N, u = 2 * n * n; long[][] piv = new long[u][]; int[] rank = {0};
        java.util.function.Consumer<long[]> reduce = e -> { long[] r = e; for (int j = 0; j < u; j++) { if (r[j] == 0) continue; if (piv[j] == null) { long iv = pw(r[j], P - 2); for (int k = j; k < u; k++) r[k] = r[k] * iv % P; piv[j] = r; rank[0]++; return; }
                long f = r[j]; long[] b = piv[j]; for (int k = j; k < u; k++) if (b[k] != 0) r[k] = md(r[k] - f * b[k] % P); } };
        for (RationalComplex[][] g : gens) { for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) { // (X g - g X)_{rc} = sum_k X_rk g_kc - g_rk X_kc
                Map<Integer, long[]> coef = new HashMap<>(); for (int k = 0; k < n; k++) { RationalComplex a = g[k][c]; if (!Qi.isZero(a)) addC(coef, r * n + k, a, 1); RationalComplex b = g[r][k]; if (!Qi.isZero(b)) addC(coef, k * n + c, b, -1); }
                long[] re = new long[u], im = new long[u]; boolean nz = false;
                for (Map.Entry<Integer, long[]> e : coef.entrySet()) { int x = e.getKey(); long ar = e.getValue()[0], ai = e.getValue()[1]; if (ar == 0 && ai == 0) continue; // (ar + i ai)(Xr + i Xi) = (ar Xr - ai Xi) + i (ar Xi + ai Xr)
                    re[x] = md(re[x] + ar); re[n * n + x] = md(re[n * n + x] - ai); im[x] = md(im[x] + ai); im[n * n + x] = md(im[n * n + x] + ar); nz = true; }
                if (nz) { reduce.accept(re); reduce.accept(im); } } }
        if (withJ) { RationalComplex[][] Jm = J(); for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) { int rr = -1, cc = -1; for (int k = 0; k < n; k++) { if (!Qi.isZero(Jm[r][k])) rr = k; if (!Qi.isZero(Jm[k][c])) cc = k; }
                // (Jm conj(X) Jm)_{rc} = conj(X)_{rr, cc}: real part X_r[rr,cc] - X_r[r,c] = 0, imaginary part -X_i[rr,cc] - X_i[r,c] = 0
                long[] re = new long[u], im = new long[u]; int x = r * n + c, y = rr * n + cc; re[y] = md(re[y] + 1); re[x] = md(re[x] - 1); im[n * n + y] = md(im[n * n + y] - 1); im[n * n + x] = md(im[n * n + x] - 1); reduce.accept(re); reduce.accept(im); } }
        return u - rank[0]; }
    static void addC(Map<Integer, long[]> m, int x, RationalComplex a, int s) { long[] v = m.computeIfAbsent(x, k -> new long[2]); v[0] = md(v[0] + s * modR(a.real)); v[1] = md(v[1] + s * modR(a.imaginary)); }
    static long pw(long b, long e) { long r = 1; b = md(b); while (e > 0) { if ((e & 1) == 1) r = r * b % P; b = b * b % P; e >>= 1; } return r; }
    /** Exact witnesses of the commutant of (pi(A), J): 1 and i (Pi_particles - Pi_antiparticles). */
    static List<RationalComplex[][]> commutantWitnesses() { RationalComplex[][] one = Qi.identity(N), K = Qi.zero(N, N); for (int i = 0; i < N; i++) K[i][i] = i < HALF ? I : I.negate(); return Arrays.asList(one, K); }
    static boolean commutesWithJ(RationalComplex[][] X) { RationalComplex[][] Jm = J(); return Qi.equal(mul(mul(Jm, Qi.conj(X)), Jm), X); }

    /**
     * {@code CCDRFinitePath.comparator-cc08-96}. Input []. Branch [7496, CC08 type code, CCM07 type code, merged object rejected (1/0)]; initial triple [7497, dim_R A, commutant dimension of (pi(A), J) over F_p (upper bound),
     * #exact commutant witnesses (lower bound), commutant a field (K^2 = -1) => irreducible (1/0), separating rank of a -&gt; pi(a) xi, separating (1/0)]; grading [7498, dim_R A^ev (exact kernel of [pi(a), Gamma]),
     * Gamma odd for D (1/0), J Gamma = -Gamma J (1/0)]; order one [7499, dim A_F, order zero and order one for A_F (1/0), order one fails on A^ev (1/0), dim of the linear order-one closure S in A^ev, dim of the largest subalgebra inside S, the quadratic order-one form [[D, x], x^o] on a complement W of A_F in S has no non-zero real zero (exact certificate) => A_F maximal (1/0)];
     * finite data [7500, dim H_F, #particles, #antiparticles, J^2 = 1 (1/0), JD = DJ (1/0), KO-dimension 6 signs (eps, eps', eps'') = (1, 1, -1) (1/0)].
     */
    public static RationalMatrix cc08(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "comparator-cc08-96 takes []"), "comparator-cc08-96"); return Session77Base.cached("s96cc08", () -> { Session69Certificates.Table t = table();
        Session95Spectral.Triple T = Session95Spectral.cc(); RationalComplex[][] D = T.D, G = T.G, Jm = J();
        t.row(7496, CC08_WHY_SM, CCM07_ALR, CC08_WHY_SM != CCM07_ALR);
        List<RationalComplex[][]> PA = pis(algA()); int dimA = PA.size() - kernelDim(PA); int cp = commutantDimModP(PA, true); List<RationalComplex[][]> W = commutantWitnesses(); int wOK = 0; for (RationalComplex[][] X : W) { boolean ok = commutesWithJ(X); for (RationalComplex[][] g : PA) ok &= zero(com(X, g)); if (ok) wOK++; }
        boolean field = Qi.equal(mul(W.get(1), W.get(1)), Qi.scale(Qi.identity(N), Qi.of(-1, 0)));
        RationalComplex[] xi = Qi.zeros(N); for (int f = 0; f < 4; f++) { xi[idx(f, f)] = O; xi[HALF + idx(f, f)] = O; } Ech sep = new Ech(2 * N); for (RationalComplex[][] g : PA) { RationalComplex[] y = Session96Q.mvC(g, xi); Rational[] r = new Rational[2 * N]; for (int i = 0; i < N; i++) { r[i] = y[i].real; r[N + i] = y[i].imaginary; } sep.add(r); }
        t.row(7497, dimA, cp, wOK, cp == wOK && field, sep.rank(), sep.rank() == dimA);
        List<RationalComplex[][]> GC = new ArrayList<>(); for (RationalComplex[][] g : PA) GC.add(com(g, G)); int dimEv = kernelDim(GC); List<RationalComplex[][]> PE = pis(algEven()); boolean evenOK = true; for (RationalComplex[][] g : PE) evenOK &= zero(com(g, G));
        boolean dOdd = zero(Qi.add(mul(D, G), mul(G, D))), jg = Qi.equal(mul(Jm, Qi.conj(G)), Qi.scale(mul(G, Jm), Qi.of(-1, 0))); t.row(7498, dimEv, dOdd, jg && evenOK && PE.size() == dimEv);
        List<RationalComplex[][]> PF = pis(algF()); boolean oneF = orderZero(PF) && orderOne(PF, D), oneEv = orderOne(PE, D);
        // linear closure S = {a in A^ev : [[D, a], b^o] = 0 and [[D, b], a^o] = 0 for all b in A_F}
        List<RationalComplex[][]> lin = new ArrayList<>(); for (RationalComplex[][] g : PE) { RationalComplex[][] big = Qi.zero(N * PF.size() * 2, N); int row = 0; RationalComplex[][] dg = com(D, g), go = opp(g);
            for (RationalComplex[][] b : PF) { RationalComplex[][] x = com(dg, opp(b)), y = com(com(D, b), go); for (int i = 0; i < N; i++) { System.arraycopy(x[i], 0, big[row + i], 0, N); System.arraycopy(y[i], 0, big[row + N + i], 0, N); } row += 2 * N; } lin.add(big); }
        List<Rational[]> S = kernelBasis(lin); int dimS = S.size(); int dimF = PF.size() - kernelDim(PF); List<Rational[]> B = largestSubalgebra(PE, S);
        List<RationalComplex[][]> both = new ArrayList<>(); for (Rational[] x : B) both.add(combo(PE, x)); both.addAll(PF); boolean containsF = both.size() - kernelDim(both) == B.size();
        List<RationalComplex[][]> Wc = complement(PE, S, PF); boolean noZero = !Wc.isEmpty() && noCommonRealZero(quadForms(Wc, D));
        // a = f + x (f in A_F, x in W): cross terms vanish on S, so [[D, a], a^o] = Q(x); a subalgebra between A_F and A^ev with order one lies in S and needs Q(x) = 0, hence x = 0
        t.row(7499, dimF, oneF, !oneEv, dimS, B.size(), containsF && Wc.size() == dimS - dimF && noZero);
        boolean j2 = Qi.equal(mul(Jm, Qi.conj(Jm)), Qi.identity(N)), jd = Qi.equal(mul(Jm, Qi.conj(D)), mul(D, Jm)); t.row(7500, N, HALF, N - HALF, j2, jd, j2 && jd && jg);
        return t.matrix(); }); }

    /**
     * {@code CCDRFinitePath.comparator-ccm07-96}. Input []. A_LR stage [7501, dim_R A_LR, P_R + J P_R J^-1 commutes with pi(A_LR) and J (1/0), proper projection (1/0) => reducible at the A_LR stage (1/0),
     * separating rank of A_LR at the CC08 vector]; bimodule [7502, dim M_F, dim E, dim E^0, left action faithful (rank = dim A_LR) (1/0)]; T [7503, #nonzero T entries, T joins nu_R and nu_R-bar only (1/0),
     * T complex-linear Majorana block commuting with J (1/0)]; A(T) [7504, dim A(T) = dim{a in A_LR : [pi(a), T] = 0}, closed under products (1/0), A(T) = A_F (spans equal) (1/0)]; N [7505, N input (1/0), order one at N = 1 holds (1/0)];
     * separation [7506, CC08 irreducibility at its initial stage (1/0), the same condition at the CCM07 A_LR stage (1/0), transplant rejected (1/0)].
     */
    public static RationalMatrix ccm07(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "comparator-ccm07-96 takes []"), "comparator-ccm07-96"); return Session77Base.cached("s96ccm07", () -> { Session69Certificates.Table t = table();
        Session95Spectral.Triple Tr = Session95Spectral.cc(); RationalComplex[][] D = Tr.D, Jm = J(); List<RationalComplex[][]> PL = pis(algLR()); int dimLR = PL.size() - kernelDim(PL);
        RationalComplex[][] PR = Qi.zero(N, N); for (int col = 0; col < 4; col++) for (int f = 0; f < 2; f++) PR[idx(f, col)][idx(f, col)] = O; RationalComplex[][] PRJ = Qi.add(PR, mul(mul(Jm, Qi.conj(PR)), Jm));
        boolean comm = commutesWithJ(PRJ); for (RationalComplex[][] g : PL) comm &= zero(com(PRJ, g)); boolean proper = !zero(PRJ) && !Qi.equal(PRJ, Qi.identity(N)) && Qi.equal(mul(PRJ, PRJ), PRJ);
        RationalComplex[] xi = Qi.zeros(N); for (int f = 0; f < 4; f++) { xi[idx(f, f)] = O; xi[HALF + idx(f, f)] = O; } Ech sep = new Ech(2 * N); for (RationalComplex[][] g : PL) { RationalComplex[] y = Session96Q.mvC(g, xi); Rational[] r = new Rational[2 * N]; for (int i = 0; i < N; i++) { r[i] = y[i].real; r[N + i] = y[i].imaginary; } sep.add(r); }
        t.row(7501, dimLR, comm, proper, comm && proper, sep.rank());
        t.row(7502, N, HALF, N - HALF, dimLR == PL.size());
        RationalComplex[][] T = Qi.zero(N, N); for (int i = 0; i < HALF; i++) for (int j = HALF; j < N; j++) { T[i][j] = D[i][j]; T[j][i] = D[j][i]; } int nz = 0; boolean nuOnly = true; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) if (!Qi.isZero(T[i][j])) { nz++; if (!((i == 0 && j == HALF) || (i == HALF && j == 0))) nuOnly = false; }
        t.row(7503, nz, nuOnly, Qi.equal(mul(Jm, Qi.conj(T)), mul(T, Jm)));
        List<RationalComplex[][]> CT = new ArrayList<>(); for (RationalComplex[][] g : PL) CT.add(com(g, T)); List<Rational[]> kb = kernelBasis(CT); List<RationalComplex[][]> AT = new ArrayList<>(); for (Rational[] x : kb) AT.add(combo(PL, x));
        boolean closed = true; Ech span = new Ech(2 * N * N); for (RationalComplex[][] a : AT) span.add(flat(a)); int base = span.rank(); for (RationalComplex[][] a : AT) for (RationalComplex[][] b : AT) { Ech s2 = copy(span); if (s2.add(flat(mul(a, b)))) closed = false; }
        List<RationalComplex[][]> PF = pis(algF()); Ech both = copy(span); int addF = 0; for (RationalComplex[][] f : PF) if (both.add(flat(f))) addF++; boolean eqF = addF == 0 && base == PF.size() - kernelDim(PF);
        t.row(7504, AT.size(), closed, eqF);
        t.row(7505, SRC_CCM07_N_INPUT, orderOne(AT, D));
        RationalMatrix c8 = Session96Terminal.registered("comparator-cc08-96"); boolean irrA = Session96Terminal.at(c8, 7497, 4) == 1; boolean irrLR = !(comm && proper); t.row(7506, irrA, irrLR, irrA && !irrLR);
        return t.matrix(); }); }
    static Rational[] flat(RationalComplex[][] A) { Rational[] r = new Rational[2 * N * N]; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) { r[i * N + j] = A[i][j].real; r[N * N + i * N + j] = A[i][j].imaginary; } return r; }
    static Ech copy(Ech e) { Ech o = new Ech(e.m); for (Rational[] r : e.rows) o.rows.add(r.clone()); o.piv.addAll(e.piv); return o; }

    /**
     * {@code CCDRFinitePath.comparator-native-96}. Input []. Reads q-gluing-96, a3-kempf-96, comparator-cc08-96, comparator-ccm07-96, fluct-95 through the MathTool flow. Native inputs [7507, global Q code, A3 code,
     * native finite algebra candidate available (1/0)]; representations [7508, branch, #irreducible isotypes of H_F under the final algebra, max multiplicity]; order one [7509, branch, holds at its stage (1/0)];
     * reality [7510, branch, KO-6 signs consistent (1/0)]; D_F [7511, #nonzero D_F entries, D odd (1/0), JD = DJ (1/0), #Yukawa blocks, Majorana block present (1/0)]; Higgs [7512, #physical Higgs doublets (AD-156 criterion, fluct-95),
     * #triplets]; Yukawa/family [7513, #permitted Yukawa blocks, values supplied as generic fixtures (1/0), N input (1/0)]; cross table [7514, branch, dim initial algebra, dim final algebra, irreducible at the initial stage (1/0),
     * order one (1/0), N input (1/0), provenance code]; terminal [7515, comparators reproduced (1/0), native data fed (1/0), STRICT changed (1/0)].
     */
    public static RationalMatrix nativeCompare(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "comparator-native-96 takes []"), "comparator-native-96"); return Session77Base.cached("s96ccn", () -> { Session69Certificates.Table t = table();
        RationalMatrix qg = Session96Terminal.registered("q-gluing-96"), km = Session96Terminal.registered("a3-kempf-96"), c8 = Session96Terminal.registered("comparator-cc08-96"), c7 = Session96Terminal.registered("comparator-ccm07-96"), fl = Session96Terminal.registered("fluct-95");
        int q = Session96Terminal.at(qg, 7475, 1), a3 = Session96Terminal.at(km, 7494, 1); boolean nativeAvail = q == Session96Q.Q_NATIVE && a3 == Session96Kempf.A3_DERIVED; t.row(7507, q, a3, nativeAvail);
        Session95Spectral.Triple T = Session95Spectral.cc(); Map<String, Integer> iso = Session95Spectral.isotypes(T); int mx = 0; for (int x : iso.values()) mx = Math.max(mx, x); t.row(7508, CC08_WHY_SM, iso.size(), mx); t.row(7508, CCM07_ALR, iso.size(), mx);
        boolean o8 = Session96Terminal.at(c8, 7499, 2) == 1, o7 = Session96Terminal.at(c7, 7505, 2) == 1; t.row(7509, CC08_WHY_SM, o8); t.row(7509, CCM07_ALR, o7);
        boolean ko = Session96Terminal.at(c8, 7500, 6) == 1; t.row(7510, CC08_WHY_SM, ko); t.row(7510, CCM07_ALR, ko);
        int nzD = 0; for (RationalComplex[] r : T.D) for (RationalComplex x : r) if (!Qi.isZero(x)) nzD++; RationalComplex[][] Jm = J(); boolean odd = zero(Qi.add(mul(T.D, T.G), mul(T.G, T.D))), jd = Qi.equal(mul(Jm, Qi.conj(T.D)), mul(T.D, Jm));
        int yuk = Session95Spectral.blockCountCC(T); boolean maj = !Qi.isZero(T.D[0][HALF]); t.row(7511, nzD, odd, jd, yuk, maj);
        t.row(7512, Session96Terminal.at(fl, 7302, 7), Session96Terminal.at(fl, 7302, 8));
        boolean fixtures = T.generic; t.row(7513, yuk, fixtures, SRC_CCM07_N_INPUT);
        t.row(7514, CC08_WHY_SM, Session96Terminal.at(c8, 7497, 1), Session96Terminal.at(c8, 7499, 1), Session96Terminal.at(c8, 7497, 4) == 1, o8, SRC_CCM07_N_INPUT, PROV_EXTERNAL_COMPARATOR);
        t.row(7514, CCM07_ALR, Session96Terminal.at(c7, 7501, 1), Session96Terminal.at(c7, 7504, 1), Session96Terminal.at(c7, 7501, 4) == 0, o7, SRC_CCM07_N_INPUT, PROV_EXTERNAL_COMPARATOR);
        boolean reproduced = o8 && o7 && Session96Terminal.at(c8, 7499, 6) == 1 && Session96Terminal.at(c7, 7504, 3) == 1; t.row(7515, reproduced, nativeAvail, nativeAvail && reproduced);
        return t.matrix(); }); }
}
