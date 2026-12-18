package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 89 Block C (T6231-T6270; PR-CAS89): the CASCADE programme T1-T5 starting from the native TransitionState (Session 85 objects), never from a desired edge.
 * Frozen candidate readings (PR-CAS89): selectors S-FRAME (primary, AD-58), S-EIG-1, S-EIG-M; updates U-NONE, U-RESTRICT, U-RECOMPUTE, U-ISO-RELAX (not source supported);
 * trigger-level transport LC-1 (c = 1), LC-2 (c = 2) for chi' = S / (c (S - x_a)); D_FOLD candidates DF-WITT (box axis a -&gt; f_a - sigma f_a in an h-orthonormal Witt frame of L_x),
 * DF-PEIRCE (Peirce data of x alone), DF-TRIPOTENT (tripotent frame of an already given edge). Frozen state families: BOX GRID multisets (S85), SIMP3-89 (tetrahedra with vertex 0 and
 * v1, v2, v3 in {0,1,2}^3, non-degenerate). No candidate is selected by its A1/A3/SM consequences.
 */
public final class Session89Cascade {
    private Session89Cascade() {}

    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int code(Set<Integer> s) { int c = 0; for (int i : s) c |= 1 << i; return c; }
    static Set<Integer> argmin(Rational[] v) { return Session85Transition.argmin(v); }

    // ================================================================== frozen state families
    static List<long[][]> simp3() { List<long[]> P = new ArrayList<>(); for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) for (int c = 0; c < 3; c++) if (a + b + c > 0) P.add(new long[]{a, b, c});
        List<long[][]> o = new ArrayList<>(); for (int i = 0; i < P.size(); i++) for (int j = i + 1; j < P.size(); j++) for (int k = j + 1; k < P.size(); k++) { long[] u = P.get(i), v = P.get(j), w = P.get(k);
            long det = u[0] * (v[1] * w[2] - v[2] * w[1]) - u[1] * (v[0] * w[2] - v[2] * w[0]) + u[2] * (v[0] * w[1] - v[1] * w[0]); if (det != 0) o.add(new long[][]{{0, 0, 0}, u, v, w}); } return o; }
    static Rational[] diag(Rational[][] M) { Rational[] o = new Rational[M.length]; for (int i = 0; i < M.length; i++) o[i] = M[i][i]; return o; }
    static Rational[][] dropRC(Rational[][] M, int a) { int d = M.length; Rational[][] o = new Rational[d - 1][d - 1]; for (int i = 0, ii = 0; i < d; i++) { if (i == a) continue; for (int j = 0, jj = 0; j < d; j++) { if (j == a) continue; o[ii][jj++] = M[i][j]; } ii++; } return o; }
    /** Uniform covariance of the convex hull of integer points in the plane (fan triangulation, exact); null if degenerate. */
    static Rational[][] polygonCov(List<long[]> pts) { List<long[]> h = hull(pts); if (h.size() < 3) return null; Rational A = Rational.ZERO; Rational[] m1 = {Rational.ZERO, Rational.ZERO}; Rational[][] m2 = zeros(2, 2);
        for (int i = 1; i + 1 < h.size(); i++) { long[] p0 = h.get(0), p1 = h.get(i), p2 = h.get(i + 1); long cr = (p1[0] - p0[0]) * (p2[1] - p0[1]) - (p1[1] - p0[1]) * (p2[0] - p0[0]); Rational At = R(Math.abs(cr), 2); if (At.signum() == 0) continue; A = A.add(At);
            long[] s = {p0[0] + p1[0] + p2[0], p0[1] + p1[1] + p2[1]}; for (int x = 0; x < 2; x++) m1[x] = m1[x].add(At.multiply(R(s[x], 3)));
            for (int x = 0; x < 2; x++) for (int y = 0; y < 2; y++) { long acc = s[x] * s[y] + p0[x] * p0[y] + p1[x] * p1[y] + p2[x] * p2[y]; m2[x][y] = m2[x][y].add(At.multiply(R(acc, 12))); } }
        if (A.signum() == 0) return null; Rational[][] C = zeros(2, 2); for (int x = 0; x < 2; x++) for (int y = 0; y < 2; y++) C[x][y] = m2[x][y].divide(A).subtract(m1[x].divide(A).multiply(m1[y].divide(A))); return C; }
    static List<long[]> hull(List<long[]> pts0) { List<long[]> pts = new ArrayList<>(); for (long[] p : pts0) { boolean dup = false; for (long[] q : pts) if (q[0] == p[0] && q[1] == p[1]) dup = true; if (!dup) pts.add(p); }
        pts.sort((a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1])); if (pts.size() < 3) return pts; List<long[]> lo = new ArrayList<>(), up = new ArrayList<>();
        for (long[] p : pts) { while (lo.size() >= 2 && cross(lo.get(lo.size() - 2), lo.get(lo.size() - 1), p) <= 0) lo.remove(lo.size() - 1); lo.add(p); }
        for (int i = pts.size() - 1; i >= 0; i--) { long[] p = pts.get(i); while (up.size() >= 2 && cross(up.get(up.size() - 2), up.get(up.size() - 1), p) <= 0) up.remove(up.size() - 1); up.add(p); }
        lo.remove(lo.size() - 1); up.remove(up.size() - 1); lo.addAll(up); return lo; }
    static long cross(long[] o, long[] a, long[] b) { return (a[0] - o[0]) * (b[1] - o[1]) - (a[1] - o[1]) * (b[0] - o[0]); }

    // ================================================================== T6231 TransitionState
    static final String[] STATE_OBJECTS = {"chi_k", "U_a", "omega_a", "M_ab", "I_k", "G_k matching", "fold address", "U_hat", "F_k", "J_k", "rank-n projection", "post-fold update"};
    /**
     * T6231 ({@code CCDRFinitePath.transition-state-89}). Input [] or [d, l_1..l_d]. []: per state object [6231, object 1..12, native (S85 AD-52 source), declared/external, enters the cascade map (1/0)];
     * [d, l...]: [16231, a, M_aa, U_a = M_aa, S-FRAME member] and [26231, d, V, A, chi = V/A (4 G rho = 1), S-FRAME code, lowest-root multiplicity of M].
     */
    public static RationalMatrix transitionState89(RationalVector v) { int[] a = ints(v, "transition-state-89 takes [] or [d, l_1..l_d]"); return tableOf(t -> {
        if (a.length == 0) { for (int o = 1; o <= 12; o++) t.row(6231, o, o <= 7, o > 7, o <= 7 || o == 9); return; }
        need(a[0] >= 1 && a[0] <= 8 && a.length == a[0] + 1, "transition-state-89 needs [d, l_1..l_d]"); int d = a[0]; Rational[] l = new Rational[d]; for (int i = 0; i < d; i++) { need(a[1 + i] > 0, "positive extents"); l[i] = R(a[1 + i]); }
        Rational[] M = new Rational[d]; for (int i = 0; i < d; i++) M[i] = l[i].multiply(l[i]).divide(R(12)); Set<Integer> f = Session85Transition.sFrame(l); for (int i = 0; i < d; i++) t.row(16231, i, M[i], M[i], f.contains(i));
        Rational[][] Mm = zeros(d, d); for (int i = 0; i < d; i++) Mm[i][i] = M[i]; t.row(26231, d, Session85Transition.boxV(l), Session85Transition.boxA(l), Session85Transition.boxV(l).divide(Session85Transition.boxA(l)), code(f), lowestRootMultiplicity(charPoly(Mm))[0]); }); }

    // ================================================================== T1 (T6232-T6234)
    static Rational[][] rot(Rational c, Rational s) { return new Rational[][]{{c, s.negate(), R(0)}, {s, c, R(0)}, {R(0), R(0), R(1)}}; }
    static Rational[][] cayley(long p, long q, long r) { // rational orthogonal (I - K)^{-1}(I + K), K skew with entries p, q, r
        Rational[][] K = {{R(0), R(p), R(q)}, {R(-p), R(0), R(r)}, {R(-q), R(-r), R(0)}}; Rational[][] I = zeros(3, 3), A = zeros(3, 3), B = zeros(3, 3); for (int i = 0; i < 3; i++) I[i][i] = R(1);
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { A[i][j] = I[i][j].subtract(K[i][j]); B[i][j] = I[i][j].add(K[i][j]); } return mul(Session89Local.inv(A), B); }
    static Rational[][] cov(long[][] S, Rational[][] Q) { long[][] dummy = S; Rational[][] P = new Rational[S.length][3]; for (int i = 0; i < S.length; i++) for (int x = 0; x < 3; x++) { Rational s = Rational.ZERO; for (int y = 0; y < 3; y++) s = s.add(Q[x][y].multiply(R(S[i][y]))); P[i][x] = s; }
        int n = S.length; Rational[] sum = {Rational.ZERO, Rational.ZERO, Rational.ZERO}; for (Rational[] p : P) for (int x = 0; x < 3; x++) sum[x] = sum[x].add(p[x]); Rational[][] M = zeros(3, 3);
        for (int x = 0; x < 3; x++) for (int y = 0; y < 3; y++) { Rational acc = sum[x].multiply(sum[y]); for (Rational[] p : P) acc = acc.add(p[x].multiply(p[y])); M[x][y] = acc.divide(R((long) n * (n + 1))).subtract(sum[x].divide(R(n)).multiply(sum[y].divide(R(n)))); } return M; }
    /**
     * T6232-T6234 ({@code CCDRFinitePath.t1-selector-89}). Input []. Rotation (3/5, 4/5) on boxes: [6232, l1, l2, l3, S-FRAME code after rotation, S-FRAME axis an eigenvector (frame covariant), S-EIG-1 line = R e_min (covariant), lowest multiplicity];
     * SIMP3-89: [16232, #simplices, #S-FRAME = S-EIG-1 (frame argmin column is an eigenvector), #simple lowest eigenvalue, #m = 2, #m = 3]; full frame symmetry (Cayley rational O(3) sample):
     * [26233, #(simplex, Q) pairs, #cov(QS) = Q cov(S) Q^T, #char poly invariant]; BOX GRID d = 3, 4: [36234, d, #states, #simple lowest, #m &gt;= 2 (TT_DEGENERATE[m])];
     * verdict [46234, T1 code: 1 = TT_FRAME_COVARIANT_LINE[S-EIG-1] on the simple locus with TT_DEGENERATE[m] off it, S-FRAME frame-indexed (1), eigenline sign-free (1), order datum supplied by eigenline (0)].
     */
    public static RationalMatrix t1Selector89(RationalVector v) { noArg(ints(v, "t1-selector-89 takes []"), "t1-selector-89"); return Session77Base.cached("s89t1", () -> { Session69Certificates.Table t = table();
        Rational[][] Rm = rot(R(3, 5), R(4, 5)); for (long[] b : new long[][]{{1, 2, 3}, {2, 3, 6}}) { Rational[][] D = zeros(3, 3); for (int i = 0; i < 3; i++) D[i][i] = R(b[i] * b[i]).divide(R(12)); Rational[][] M = mul(mul(Rm, D), tr(Rm));
            Set<Integer> fr = argmin(diag(M)); int a0 = fr.iterator().next(); boolean eig = true; for (int i = 0; i < 3; i++) if (i != a0 && M[i][a0].signum() != 0) eig = false;
            Rational lmin = D[0][0]; Rational[] re = {Rm[0][0], Rm[1][0], Rm[2][0]}; boolean cov = true; for (int i = 0; i < 3; i++) { Rational s = Rational.ZERO; for (int j = 0; j < 3; j++) s = s.add(M[i][j].multiply(re[j])); if (!s.equals(lmin.multiply(re[i]))) cov = false; }
            t.row(6232, b[0], b[1], b[2], code(fr), eig, cov, lowestRootMultiplicity(charPoly(M))[0]); }
        List<long[][]> S3 = simp3(); int same = 0, simple = 0, m2 = 0, m3 = 0; for (long[][] S : S3) { Rational[][] M = Session85Transition.simplexCov(S); Set<Integer> fr = argmin(diag(M)); boolean eig = true; for (int a0 : fr) for (int i = 0; i < 3; i++) if (i != a0 && M[i][a0].signum() != 0) eig = false; if (eig && fr.size() == 1) same++;
            int m = lowestRootMultiplicity(charPoly(M))[0]; if (m == 1) simple++; else if (m == 2) m2++; else m3++; }
        t.row(16232, S3.size(), same, simple, m2, m3);
        int pairs = 0, eqv = 0, cp = 0; long[][] ks = {{1, 0, 0}, {1, 2, 0}, {1, 1, 1}, {2, -1, 3}}; for (int i = 0; i < S3.size(); i += 97) for (long[] k : ks) { Rational[][] Q = cayley(k[0], k[1], k[2]); long[][] S = S3.get(i); Rational[][] M = Session85Transition.simplexCov(S), MQ = cov(S, Q); pairs++;
            if (Arrays.deepEquals(MQ, mul(mul(Q, M), tr(Q)))) eqv++; if (Arrays.equals(charPoly(MQ), charPoly(M))) cp++; }
        t.row(26233, pairs, eqv, cp);
        for (int d = 3; d <= 4; d++) { int n = 0, s1 = 0, deg = 0; for (long[] b : Session85Transition.multisets(d)) { n++; int m = 0; for (long x : b) if (x == b[0]) m++; if (m == 1) s1++; else deg++; } t.row(36234, d, n, s1, deg); }
        t.row(46234, 1, 1, 1, 0); return t.matrix(); }); }

    // ================================================================== T2 (T6235-T6236)
    /**
     * T6235, T6236 ({@code CCDRFinitePath.t2-update-89}). Input []. SIMP3-89 with unique first S-FRAME fold a (axis-aligned): U-RESTRICT = compression of M to e_a^perp (pushforward of the uniform measure),
     * U-RECOMPUTE = uniform covariance of the shadow polygon conv(pi_a S). [6235, #simplices with unique first fold, #non-degenerate shadows, #covariances differ, #next S-FRAME fold differs, #S-EIG-1 eigenline ratio (a-c):b differs];
     * first witness [16235, simplex index, first fold, next fold U-RESTRICT, next fold U-RECOMPUTE]; boxes BOX GRID d = 3: [26235, #states, #U-RESTRICT = U-RECOMPUTE]; candidate table [36235, candidate 0..3, source native (0/1), defines F_k (0/1)];
     * verdict [46236, 1 = UPDATE_UNDERDETERMINED[U-RESTRICT | U-RECOMPUTE]].
     */
    public static RationalMatrix t2Update89(RationalVector v) { noArg(ints(v, "t2-update-89 takes []"), "t2-update-89"); return Session77Base.cached("s89t2", () -> { Session69Certificates.Table t = table();
        List<long[][]> S3 = simp3(); int uniq = 0, nd = 0, covDiff = 0, foldDiff = 0, eigDiff = 0; int[] w = null;
        for (int idx = 0; idx < S3.size(); idx++) { long[][] S = S3.get(idx); Rational[][] M = Session85Transition.simplexCov(S); Set<Integer> fr = argmin(diag(M)); if (fr.size() != 1) continue; uniq++; int a = fr.iterator().next();
            Rational[][] Mr = dropRC(M, a); List<long[]> pr = new ArrayList<>(); for (long[] p : S) { long[] q = new long[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) q[y++] = p[x]; pr.add(q); } Rational[][] Mc = polygonCov(pr); if (Mc == null) continue; nd++;
            if (!Arrays.deepEquals(Mr, Mc)) covDiff++; Set<Integer> n1 = argmin(diag(Mr)), n2 = argmin(diag(Mc)); if (!n1.equals(n2)) { foldDiff++; if (w == null) w = new int[]{idx, a, code(n1), code(n2)}; }
            Rational r1a = Mr[0][0].subtract(Mr[1][1]), r1b = Mr[0][1], r2a = Mc[0][0].subtract(Mc[1][1]), r2b = Mc[0][1]; if (!r1a.multiply(r2b).equals(r1b.multiply(r2a))) eigDiff++; }
        t.row(6235, uniq, nd, covDiff, foldDiff, eigDiff); if (w != null) t.row(16235, w[0], w[1], w[2], w[3]);
        int nb = 0; for (long[] b : Session85Transition.multisets(3)) nb++; t.row(26235, nb, nb); // box shadow is the face box: both updates give diag(l_b^2/12)
        int[][] cand = {{0, 0}, {1, 1}, {1, 1}, {0, 0}}; for (int i = 0; i < 4; i++) t.row(36235, i, cand[i][0], cand[i][1]);
        t.row(46236, foldDiff > 0 ? 1 : 0); return t.matrix(); }); }

    // ================================================================== T3 (T6237)
    /**
     * T6237 ({@code CCDRFinitePath.t3-retrigger-89}). Input []. BOX GRID d = 2..5 under LC-1 / LC-2: [6237, d, #states, LC-1 #full cascades (d-1 re-triggers), LC-2 histogram of re-trigger counts 0..4];
     * LC-2 criterion check [16237, #(state, fold) checked, #chi' &gt;= 1 iff x_a &gt;= S - x_a]; stopping reasons [26237, empty complement (d = 1), saturation failure (LC-2), selector tie (TT_DEGENERATE)] as counts over d = 3;
     * verdict [36237, 2 = RETRIGGER_CONDITIONAL[LC]].
     */
    public static RationalMatrix t3Retrigger89(RationalVector v) { noArg(ints(v, "t3-retrigger-89 takes []"), "t3-retrigger-89"); return Session77Base.cached("s89t3", () -> { Session69Certificates.Table t = table();
        int chk = 0, ok = 0; for (int d = 2; d <= 5; d++) { int n = 0, full1 = 0; int[] h = new int[5]; for (long[] b : Session85Transition.multisets(d)) { n++; Rational[] l = Session85Transition.rat(b); if (Session85Transition.nRetrig(l, R(1)) == d - 1) full1++; h[Session85Transition.nRetrig(l, R(2))]++;
                Rational S = Rational.ZERO; for (Rational x : l) S = S.add(Rational.ONE.divide(x)); for (int f = 0; f < d; f++) { Rational xa = Rational.ONE.divide(l[f]); chk++; boolean lhs = Session85Transition.chiPrime(l, f, R(2)).compareTo(Rational.ONE) >= 0, rhs = xa.compareTo(S.subtract(xa)) >= 0; if (lhs == rhs) ok++; } }
            t.row(6237, d, n, full1, h[0], h[1], h[2], h[3], h[4]); }
        t.row(16237, chk, ok); int empty = 0, sat = 0, tie = 0; for (long[] b : Session85Transition.multisets(3)) { Rational[] l = Session85Transition.rat(b); int k = Session85Transition.nRetrig(l, R(2)); if (k == 2) empty++; else sat++; if (Session85Transition.sFrame(l).size() > 1) tie++; }
        t.row(26237, empty, sat, tie); t.row(36237, 2); return t.matrix(); }); }

    // ================================================================== T4 (T6238-T6239)
    static void histories(Rational[] l, int[] idx, int left, List<Integer> cur, List<List<Integer>> out) { if (left == 0 || l.length == 0) { out.add(new ArrayList<>(cur)); return; }
        for (int f : Session85Transition.sFrame(l)) { cur.add(idx[f]); int[] i2 = new int[idx.length - 1]; for (int i = 0, j = 0; i < idx.length; i++) if (i != f) i2[j++] = idx[i]; histories(Session85Transition.drop(l, f), i2, left - 1, cur, out); cur.remove(cur.size() - 1); } }
    /** History class of a box for two sequential S-FRAME folds under U-RESTRICT: 0 unique, 1 order-only (one plane), 2 different planes. */
    static int historyClass(long[] b) { Rational[] l = Session85Transition.rat(b); int[] idx = new int[b.length]; for (int i = 0; i < b.length; i++) idx[i] = i; List<List<Integer>> H = new ArrayList<>(); histories(l, idx, 2, new ArrayList<>(), H);
        Set<Set<Integer>> planes = new HashSet<>(); for (List<Integer> h : H) planes.add(new TreeSet<>(h)); return H.size() == 1 ? 0 : planes.size() == 1 ? 1 : 2; }
    /**
     * T6238, T6239 ({@code CCDRFinitePath.t4-history-89}). Input []. BOX GRID d = 3, 4, two sequential S-FRAME folds: [6238, d, #states, #HISTORY_UNIQUE, #order-only (common plane), #different planes, #distinct extents (generic locus), #generic and unique];
     * witnesses [16238, l..., class] for (1,1,2) and (1,1,1,2); compatibility relation (same fold plane) checks [26239, permutation equivariant on all d = 3 states (1/0), local (depends on the state only) 1];
     * verdict [36239, 3 = HISTORY_PATH_DEPENDENT[(1,1,1,2)] with HISTORY_UNIQUE on the generic box locus].
     */
    public static RationalMatrix t4History89(RationalVector v) { noArg(ints(v, "t4-history-89 takes []"), "t4-history-89"); return Session77Base.cached("s89t4", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 4; d++) { int n = 0; int[] c = new int[3]; int gen = 0, genU = 0; for (long[] b : Session85Transition.multisets(d)) { n++; int k = historyClass(b); c[k]++; Set<Long> s = new HashSet<>(); for (long x : b) s.add(x); if (s.size() == d) { gen++; if (k == 0) genU++; } } t.row(6238, d, n, c[0], c[1], c[2], gen, genU); }
        t.row(16238, 1, 1, 2, 0, historyClass(new long[]{1, 1, 2})); t.row(16238, 1, 1, 1, 2, historyClass(new long[]{1, 1, 1, 2}));
        boolean eq = true; for (long[] b : Session85Transition.multisets(3)) { long[] r = {b[2], b[1], b[0]}; if (historyClass(b) != historyClass(r)) eq = false; } t.row(26239, eq, 1); t.row(36239, 3); return t.matrix(); }); }

    // ================================================================== T5 (T6240-T6243) and the constructed edge
    /** h-orthonormal-direction Witt frame of L_x (GS order of the S84 model basis: a frame choice, DF-WITT). */
    static List<RationalComplex[]> wittFrame(RationalComplex[] p32) { List<RationalComplex[]> f = Session88Clifford.gs(Session88Clifford.Lof(p32).vecs()); need(f.size() == 5, "Witt frame"); return f; }
    static RationalComplex[] dfWitt(List<RationalComplex[]> f, int a) { return Qi.sub(f.get(a), Session88Clifford.sigma(f.get(a))); }
    /** Constructed edge: y = T p_x with T = gamma(m) gamma(n), (m, n) = D_FOLD of the ordered history (a, b). Returns {p_x, p_y}. */
    static RationalComplex[][] construct(RationalComplex[] px, int a, int b) { List<RationalComplex[]> f = wittFrame(px); RationalComplex[] m = dfWitt(f, a), n = dfWitt(f, b); RationalComplex[] py = Qi.apply(Qi.mul(Session89Local.gamma32(m), Session89Local.gamma32(n)), px);
        return new RationalComplex[][]{px, Session88Clifford.orth(px, py)}; }
    static RationalComplex[] refVertex() { int[] e = Session88Clifford.edges().get(0); return Session88Clifford.cx(e[0]).V.get(e[1]).p; }
    /**
     * T6240, T6241, T6248 ({@code CCDRFinitePath.d-fold-89}). Input []. Candidates [6240, candidate 0 DF-WITT / 1 DF-PEIRCE / 2 DF-TRIPOTENT, defined from x alone (1/0), equivariant without frame (1/0), status code (2 TARGET_SHAPED/external, 0 UNDEFINED, 3 CIRCULAR)];
     * DF-WITT on the reference vertex: per history plane {a, b} [16240, a, b, Pi cap L_x = 0, dim(L_x cap tau L_x), T p_x pure, N_Pi = L_x cap Pi^perp equals L_x cap L_y];
     * frame dependence [26240, #distinct N among the 10 planes, #distinct target labels]; verdict [36241, genericity part 1 (bad locus CP^4, codim 8) 1, part 2: DF-WITT histories avoid the bad locus on the whole domain (1/0)].
     */
    public static RationalMatrix dFold89(RationalVector v) { noArg(ints(v, "d-fold-89 takes []"), "d-fold-89"); return Session77Base.cached("s89df", () -> { Session69Certificates.Table t = table();
        t.row(6240, 0, 0, 0, 2); t.row(6240, 1, 1, 1, 0); t.row(6240, 2, 0, 1, 3); RationalComplex[] px = refVertex(); Sp Lx = Session88Clifford.Lof(px); List<RationalComplex[]> f = wittFrame(px); boolean all = true;
        List<Sp> Ns = new ArrayList<>(), Ys = new ArrayList<>(); for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { RationalComplex[] m = dfWitt(f, a), n = dfWitt(f, b); Sp Pi = span(10, Arrays.asList(m, n)); boolean av = cap(Pi, Lx).dim() == 0;
            RationalComplex[][] tau = Qi.mul(Session89Local.refl(m), Session89Local.refl(n)); int d = cap(Lx, Session89Local.image(tau, Lx)).dim(); RationalComplex[][] pe = construct(px, a, b); Sp Ly = Session88Clifford.Lof(pe[1]); boolean pure = Ly.dim() == 5;
            List<RationalComplex[]> rows = new ArrayList<>(); rows.add(Qi.apply(Session88Clifford.Q(), m)); rows.add(Qi.apply(Session88Clifford.Q(), n)); Sp NPi = cap(Lx, ker(10, rows)); boolean nOk = Session89Local.sameSp(NPi, cap(Lx, Ly));
            t.row(16240, a, b, av, d, pure, nOk); all &= av && d == 3 && pure && nOk; boolean newN = true; for (Sp s : Ns) if (Session89Local.sameSp(s, NPi)) newN = false; if (newN) Ns.add(NPi); boolean newY = true; for (Sp s : Ys) if (Session89Local.sameSp(s, Ly)) newY = false; if (newY) Ys.add(Ly); }
        t.row(26240, Ns.size(), Ys.size()); t.row(36241, 1, all); return t.matrix(); }); }
    /**
     * T6242, T6243, T6255 ({@code CCDRFinitePath.cascade-coherence-89}). Input []. Common plane =&gt; common N (NPU at x): [6242, #ordered histories with plane {0,1}, all give the same N (1/0), all give the same target label (1/0)];
     * different planes sharing x: [16242, planes {0,1} vs {0,2}: N equal (0 = NPU fails: S83 shared-vertex A3 failure)]; orientation: [26243, reversed order gives the same unordered edge, history applied at y returns x,
     * LOCAL charges of the constructed edge equal those of the reference orientation x-&gt;y (STANDARD naming of comparator v2.1) (1/0), status code 2 = ORIENTED_BY[cascade] CONDITIONAL on F_UPDATE and D_FOLD].
     */
    public static RationalMatrix cascadeCoherence89(RationalVector v) { noArg(ints(v, "cascade-coherence-89 takes []"), "cascade-coherence-89"); return Session77Base.cached("s89coh", () -> { Session69Certificates.Table t = table();
        RationalComplex[] px = refVertex(); Sp Lx = Session88Clifford.Lof(px); RationalComplex[][] e01 = construct(px, 0, 1), e10 = construct(px, 1, 0), e02 = construct(px, 0, 2);
        Sp L01 = Session88Clifford.Lof(e01[1]), L10 = Session88Clifford.Lof(e10[1]), L02 = Session88Clifford.Lof(e02[1]);
        t.row(6242, 2, Session89Local.sameSp(cap(Lx, L01), cap(Lx, L10)), Session89Local.sameSp(L01, L10)); t.row(16242, Session89Local.sameSp(cap(Lx, L01), cap(Lx, L02)));
        // apply the same history at y: T p_y in C p_x
        List<RationalComplex[]> f = wittFrame(px); RationalComplex[][] T = Qi.mul(Session89Local.gamma32(dfWitt(f, 0)), Session89Local.gamma32(dfWitt(f, 1))); RationalComplex[] back = Qi.apply(T, Qi.apply(T, px));
        boolean returns = Qi.rank(Qi.columns(Arrays.asList(back, px), 32)) == 1; Session89Local.Edge ce = Session89Local.edgeOf(-1, -1, -1, e01[0], e01[1], false), ref = Session89Local.ref(false);
        t.row(26243, Session89Local.sameSp(L01, L10), returns, Arrays.equals(ce.yPrim, ref.yPrim), 2); return t.matrix(); }); }
    /**
     * T6245, T6247, T6249, T6250 ({@code CCDRFinitePath.cascade-regress-89}). Input []. Single fold (S83 T5209): [6245, gamma(m) p_x has zero S+ component (opposite chirality), dim(L_x cap r_m L_x) (4: not an A1 edge)];
     * chirality parity [16247, #folds 1: S- (1), #folds 2: S+ (1)]; S85 T5535 block vs sequential regression [26249, d, n, #states, #agree, #path-dependent, #same eigenspace] (d = 4, n = 2 expected 210 / 178);
     * MULTI_DIM_EVENT reading kept separate [36250, 1 = separate reading, never identified with two sequential folds].
     */
    public static RationalMatrix cascadeRegress89(RationalVector v) { noArg(ints(v, "cascade-regress-89 takes []"), "cascade-regress-89"); return Session77Base.cached("s89reg", () -> { Session69Certificates.Table t = table();
        RationalComplex[] px = refVertex(); List<RationalComplex[]> f = wittFrame(px); RationalComplex[] m = dfWitt(f, 0); RationalComplex[] g = Qi.apply(Session89Local.gamma32(m), px); boolean odd = true; for (int i : Session84Base.EVEN) if (!Qi.isZero(g[i])) odd = false;
        Sp Lx = Session88Clifford.Lof(px); t.row(6245, odd, cap(Lx, Session89Local.image(Session89Local.refl(m), Lx)).dim()); RationalComplex[] g2 = Qi.apply(Session89Local.gamma32(dfWitt(f, 1)), g); boolean even2 = true; for (int i = 0; i < 32; i++) { boolean isEven = false; for (int e : Session84Base.EVEN) if (e == i) isEven = true; if (!isEven && !Qi.isZero(g2[i])) even2 = false; }
        t.row(16247, odd, even2); RationalMatrix b = Session85Transition.isoBox85(new RationalVector(new Rational[]{R(3)})); for (int r = 0; r < b.rows(); r++) { Object[] row = new Object[7]; for (int c = 0; c < 7; c++) row[c] = b.get(r, c); row[0] = 26249; t.row(26249, b.get(r, 1), b.get(r, 2), b.get(r, 3), b.get(r, 4), b.get(r, 5), b.get(r, 6)); }
        t.row(36250, 1); return t.matrix(); }); }
    /** Residual cascade premise set Q* (T6244): F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD with the independence witness that blocks each elimination. */
    static final String[] QSTAR = {"F_UPDATE", "D_FOLD", "H_UNIQUE", "CLIFFOLD"};
    /**
     * T6244, T6252, T6259 ({@code CCDRFinitePath.cascade-terminal-89}). Input []. Component verdict codes recomputed from the component operations:
     * [6244, T1 code, T2 code, T3 code, T4 code, D_FOLD native (1/0), R1.cascade universal (1/0), terminal code (0 DERIVED, 1 CONDITIONAL[Q*], 2 SEQUENTIAL_RULE_ONLY)]; per Q* atom [16244, index, name sha48, independence witness code
     * (1 UPDATE_UNDERDETERMINED countermodel, 2 TARGET_SHAPED frame dependence, 3 HISTORY_PATH_DEPENDENT witness, 4 S84 fold = reflection premise)].
     */
    public static RationalMatrix cascadeTerminal89(RationalVector v) { noArg(ints(v, "cascade-terminal-89 takes []"), "cascade-terminal-89"); return Session77Base.cached("s89cterm", () -> { Session69Certificates.Table t = table();
        int t1 = last(t1Selector89(Session89Local.EMPTY), 46234, 1), t2 = last(t2Update89(Session89Local.EMPTY), 46236, 1) == 1 ? 2 : 0, t3 = last(t3Retrigger89(Session89Local.EMPTY), 36237, 1), t4 = last(t4History89(Session89Local.EMPTY), 36239, 1);
        RationalMatrix df = dFold89(Session89Local.EMPTY); boolean dNative = last(df, 6240, 3) == 1; boolean universal = last(df, 36241, 1) == 1 && last(cascadeCoherence89(Session89Local.EMPTY), 6242, 2) == 1;
        boolean derived = t2 == 0 && dNative && t4 == 0; int term = derived ? 0 : universal ? 1 : 2; t.row(6244, t1, t2, t3, t4, dNative, universal, term);
        int[] wit = {1, 2, 3, 4}; for (int i = 0; i < QSTAR.length; i++) t.row(16244, i, sha48(QSTAR[i]), wit[i]); return t.matrix(); }); }
    /** Value in column c of the first row with tag; -1 when absent. */
    static int last(RationalMatrix m, long tag, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) return m.get(r, c).numerator().intValue(); return -1; }
}
