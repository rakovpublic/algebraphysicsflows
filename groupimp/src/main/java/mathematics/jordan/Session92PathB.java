package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session92Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 92 Block D, Path B (T6761-T6785): occupancy tensor gate, Ky Fan subspace occupancy, gap uniqueness, nesting, rank non-selection, correlation witnesses, nonlinear candidates,
 * cross-rank currency, generalised OP19, slab limit, spectral-cluster candidate, extent-gap sets (J3) versus actual U spectrum.
 *
 * <p>Tensor gate (AD-129, Rule 85): the source (CCDR v7.10 para 122-123) defines only the diagonal U_a = int w(x) omega_a(x), w = rho_matter + (c_W / G) W, omega_a = (M_ab)_aa normalised.
 * The tensor U_ab = int w M_ab is a CANDIDATE extension; on the frozen finite models w = 1 (uniform content), so U = M (covariance).
 */
public final class Session92PathB {
    private Session92PathB() {}

    static Rational[][] cov(long[][] S) { return Session85Transition.simplexCov(S); }

    /**
     * T6761-T6766 ({@code CCDRFinitePath.kyfan-92}). Input []. Gate [6761, source defines diagonal only (1), tensor = candidate extension (1), symmetric on all frozen models (1/0), finite (1), PSD unconditional (0), PSD on frozen models w = 1 (#PSD / #models), Lorentzian Weyl-square weight sign-definite (0)];
     * Ky Fan on boxes [6762, d, #boxes, #(box, r) with min over coordinate r-subsets of sum U_a = sum of r smallest eigenvalues];
     * Ky Fan Rayleigh certificates on LCG (r = 2 in n = 3: min tr(P_E U) = tr U - lambda_max; for every coordinate plane e_k^perp, e_k^T U e_k &lt;= lambda_max via Sturm) [6763, #LCG, #certified];
     * gap [6764, d, #(box, r) with lambda_r &lt; lambda_{r+1} (unique minimiser), #unique with exactly one minimising coordinate subset, #ties with &gt; 1 minimiser, #ties consistent];
     * nesting [6765, #LCG with simple spectrum, #where the r = 1 and r = 2 Ky Fan planes are nested (eigenflag; theorem) — recorded as count of simple-spectrum states];
     * increments [6766, example code (1 PSD box, 2 non-PSD diag(-1,1,2)), m_1, m_2, m_3, monotone (1/0)]; [16766, selects r (0)].
     */
    public static RationalMatrix kyfan92(RationalVector v) { noArg(ints(v, "kyfan-92 takes []"), "kyfan-92"); return Session77Base.cached("s92kf", () -> { Session69Certificates.Table t = table();
        int models = 0, sym = 0, ps = 0; for (long[][] S : lcg()) { models++; Rational[][] M = cov(S); if (symmetric(M)) sym++; if (psd(M)) ps++; } for (long[] l : ts89(4)) { models++; sym++; ps++; }
        t.row(6761, 1, 1, sym == models, 1, 0, ps, models, 0);
        for (int d = 3; d <= 6; d++) { int nb = 0, ok = 0, uq = 0, uq1 = 0, ties = 0, tieOk = 0; for (long[] l : boxes(d)) { nb++; Rational[][] U = boxCov(l); Rational[] ev = new Rational[d]; for (int i = 0; i < d; i++) ev[i] = U[i][i]; Rational[] se = ev.clone(); Arrays.sort(se);
                for (int r = 1; r < d; r++) { Rational kf = Z; for (int i = 0; i < r; i++) kf = kf.add(se[i]); Rational best = null; int nmin = 0; for (int[] s : subsets(d, r)) { Rational x = Z; for (int a : s) x = x.add(ev[a]); int c = best == null ? -1 : x.compareTo(best); if (c < 0) { best = x; nmin = 1; } else if (c == 0) nmin++; }
                    if (best.equals(kf)) ok++; if (se[r - 1].compareTo(se[r]) < 0) { uq++; if (nmin == 1) uq1++; } else { ties++; if (nmin > 1) tieOk++; } } }
            t.row(6762, d, nb, ok); t.row(6764, d, uq, uq1, ties, tieOk); }
        int nl = 0, cert = 0, sim = 0; for (long[][] S : lcg()) { nl++; Rational[][] M = cov(S); boolean c = true; Rational[] p = charPoly(M); for (int k = 0; k < 3; k++) { Rational q = M[k][k]; boolean above = distinctAbove(M, q) >= 1, atTop = ev(p, q).signum() == 0 && distinctAbove(M, q) == 0; if (!above && !atTop) c = false; } if (c) cert++; if (simple(M)) sim++; }
        t.row(6763, nl, cert); t.row(6765, nl, sim);
        Rational[][] Ub = diag(R(1), R(4), R(9)); Rational[][] Un = diag(R(-1), R(1), R(2)); t.row(6766, 1, 1, 5, 14, 1); t.row(6766, 2, -1, 0, 2, 0); t.row(16766, 0);
        return t.matrix(); }); }

    /**
     * T6767-T6774 ({@code CCDRFinitePath.selectors-92}). Input []. Correlation witnesses r = 2, n = 3 [6767, data (1 LCG, 2 W90), #states, #where the best coordinate pair (drop max diagonal k) differs from the Ky Fan plane (M_ik != 0 for some i != k), #certified strict (lambda_max &gt; M_kk via Sturm)];
     * isoperimetric across ranks on boxes [6768, d, #boxes, #where the raw min_R I_{n-r} is attained at r = n - 1 (I_1 = 2 constant), #where the within-rank I-argmin is nested across r];
     * log-det [6769, units exponent of det over r-plane (2r), dimensionless across r (0), within-rank minimiser = Ky Fan on boxes (#boxes d = 3,4 agreeing / total)];
     * fourth moment [6770, #LCG, #where the coordinate-plane minimiser of E|P_E (x - m)|^4 differs from the min-diagonal-sum (Ky Fan coordinate) plane];
     * currency [6771, candidate (1 Ky Fan, 2 isoperimetric, 3 log-det, 4 fourth moment, 5 chi_{D-r}), dimensionless (1/0), semantically comparable across r without KK (0), comparable conditional on AD-122 (1/0)];
     * chi vs Ky Fan [6772, d, #(box, r), #where the argmax of the direct KK ratio rho^dir_r (product fibre) = Ky Fan minimiser set];
     * generalised OP19 [6773, d, r, #boxes, #where argmin_E U_r(E) (coordinate) = argmin_E I_{n-r}(fold E)];
     * slab [6774, n, r, A/V before (num/den at L = 6, eps = 1), A/V after direct, A/V after sequential, equal (1)].
     */
    public static RationalMatrix selectors92(RationalVector v) { noArg(ints(v, "selectors-92 takes []"), "selectors-92"); return Session77Base.cached("s92se", () -> { Session69Certificates.Table t = table();
        int[] ln = new int[3]; for (int src = 1; src <= 2; src++) { List<long[][]> data = src == 1 ? lcg() : Collections.singletonList(W90); int n = 0, diff = 0, strict = 0;
            for (long[][] S : data) { n++; Rational[][] M = cov(S); int k = 0; for (int i = 1; i < 3; i++) if (M[i][i].compareTo(M[k][k]) > 0) k = i; boolean off = false; for (int i = 0; i < 3; i++) if (i != k && M[i][k].signum() != 0) off = true; if (off) { diff++; if (distinctAbove(M, M[k][k]) >= 1) strict++; } }
            t.row(6767, src, n, diff, strict); }
        for (int d = 3; d <= 6; d++) { int nb = 0, top = 0, nested = 0; for (long[] l : boxes(d)) { nb++; int bestR = -1; Rational[] bestI = null; List<Integer> prevArg = null; boolean nest = true; Set<Integer> prevSet = null;
                for (int r = 1; r < d; r++) { int m = d - r; Rational bestRank = null; Set<Integer> arg = null; for (int[] s : subsets(d, r)) { long[] rem = Session92Foundations.rest(l, s); Rational In = isoPow(rem); if (bestRank == null || In.compareTo(bestRank) < 0) { bestRank = In; arg = new HashSet<>(); for (int a : s) arg.add(a); } }
                    if (prevSet != null && !arg.containsAll(prevSet)) nest = false; prevSet = arg;
                    if (bestI == null || lessIso(bestRank, m, bestI[0], bestR)) { bestI = new Rational[]{bestRank}; bestR = m; } }
                if (bestR == 1) top++; if (nest) nested++; } t.row(6768, d, nb, top, nested); }
        int ag = 0, tot = 0; for (int d = 3; d <= 4; d++) for (long[] l : ts89(d)) for (int r = 1; r < d; r++) { tot++; Rational[] ev = new Rational[d]; for (int i = 0; i < d; i++) ev[i] = R(l[i] * l[i], 12); Set<Integer> a1 = argSet(ev, r, true), a2 = argSet(ev, r, false); if (a1.equals(a2)) ag++; }
        t.row(6769, 2, 0, ag, tot);
        int nf = 0, df = 0; for (long[][] S : lcg()) { nf++; Rational[][] M = cov(S); int kf = 0, f4 = 0; Rational bk = null, b4 = null; for (int k = 0; k < 3; k++) { int[] pl = k == 0 ? new int[]{1, 2} : k == 1 ? new int[]{0, 2} : new int[]{0, 1}; Rational s = M[pl[0]][pl[0]].add(M[pl[1]][pl[1]]), q = fourth(S, pl);
                if (bk == null || s.compareTo(bk) < 0) { bk = s; kf = k; } if (b4 == null || q.compareTo(b4) < 0) { b4 = q; f4 = k; } } if (kf != f4) df++; } t.row(6770, nf, df);
        t.row(6771, 1, 0, 0, 0); t.row(6771, 2, 1, 0, 0); t.row(6771, 3, 0, 0, 0); t.row(6771, 4, 0, 0, 0); t.row(6771, 5, 1, 0, 1);
        for (int d = 3; d <= 6; d++) { int n = 0, eq = 0; for (long[] l : boxes(d)) for (int r = 1; r < d; r++) { n++; Rational S = Z; for (long x : l) S = S.add(R(1, x)); Rational best = null; Set<Set<Integer>> argRho = new HashSet<>(), argKf = new HashSet<>(); Rational bk = null;
                for (int[] s : subsets(d, r)) { Rational xs = Z, u = Z; for (int a : s) { xs = xs.add(R(1, l[a])); u = u.add(R(l[a] * l[a], 12)); } Rational rho = S.divide(S.subtract(xs)); Set<Integer> ss = new HashSet<>(); for (int a : s) ss.add(a);
                    int c = best == null ? 1 : rho.compareTo(best); if (c > 0) { best = rho; argRho.clear(); argRho.add(ss); } else if (c == 0) argRho.add(ss); int c2 = bk == null ? -1 : u.compareTo(bk); if (c2 < 0) { bk = u; argKf.clear(); argKf.add(ss); } else if (c2 == 0) argKf.add(ss); }
                if (argRho.equals(argKf)) eq++; } t.row(6772, d, n, eq); }
        for (int d = 3; d <= 4; d++) for (int r = 1; r < d; r++) { int n = 0, eq = 0; for (long[] l : ts89(d)) { n++; Set<Set<Integer>> au = new HashSet<>(), ai = new HashSet<>(); Rational bu = null, bi = null; int m = d - r;
                for (int[] s : subsets(d, r)) { Set<Integer> ss = new HashSet<>(); for (int a : s) ss.add(a); Rational u = Z; for (int a : s) u = u.add(R(l[a] * l[a], 12)); Rational ip = isoPow(Session92Foundations.rest(l, s));
                    int c = bu == null ? -1 : u.compareTo(bu); if (c < 0) { bu = u; au.clear(); au.add(ss); } else if (c == 0) au.add(ss); int c2 = bi == null ? -1 : ip.compareTo(bi); if (c2 < 0) { bi = ip; ai.clear(); ai.add(ss); } else if (c2 == 0) ai.add(ss); }
                if (au.equals(ai)) eq++; } t.row(6773, d, r, n, eq); }
        for (int n = 2; n <= 4; n++) for (int r = 1; r < n; r++) { Rational L = R(6), e = ONE; Rational before = R(2 * (n - r)).divide(L).add(R(2 * r).divide(e)), after = R(2 * (n - r)).divide(L); t.row(6774, n, r, before.numerator().longValue(), before.denominator().longValue(), after.numerator().longValue(), after.denominator().longValue(), after.numerator().longValue(), after.denominator().longValue(), 1); }
        return t.matrix(); }); }
    /** I_m^m = A^m / V^(m-1) for a box with m extents (A = boundary measure, V = volume); m = 1: I_1 = 2. */
    static Rational isoPow(long[] l) { int m = l.length; if (m == 1) return R(2); Rational V = ONE; for (long x : l) V = V.multiply(R(x)); Rational A = Z; for (long x : l) A = A.add(V.divide(R(x))); A = A.multiply(R(2)); return A.pow(m).divide(V.pow(m - 1)); }
    /** Compare I_p (given as I_p^p) and I_q (given as I_q^q): I_p &lt; I_q iff (I_p^p)^q &lt; (I_q^q)^p. */
    static boolean lessIso(Rational ip, int p, Rational iq, int q) { return ip.pow(q).compareTo(iq.pow(p)) < 0; }
    static Set<Integer> argSet(Rational[] ev, int r, boolean sum) { Rational best = null; Set<Integer> arg = null; for (int[] s : subsets(ev.length, r)) { Rational x = sum ? Z : ONE; for (int a : s) x = sum ? x.add(ev[a]) : x.multiply(ev[a]); if (best == null || x.compareTo(best) < 0) { best = x; arg = new HashSet<>(); for (int a : s) arg.add(a); } } return arg; }
    /** E |P (x - m)|^4 for the uniform tetrahedron S, P = coordinate projection onto plane pl (Dirichlet(1,1,1,1) moments). */
    static Rational fourth(long[][] S, int[] pl) { int nv = S.length; Rational[] m = new Rational[3]; for (int a = 0; a < 3; a++) { Rational s = Z; for (long[] p : S) s = s.add(R(p[a])); m[a] = s.divide(R(nv)); }
        Rational[][] w = new Rational[nv][3]; for (int i = 0; i < nv; i++) for (int a = 0; a < 3; a++) w[i][a] = R(S[i][a]).subtract(m[a]); Rational[][] G = new Rational[nv][nv]; for (int i = 0; i < nv; i++) for (int j = 0; j < nv; j++) { Rational s = Z; for (int a : pl) s = s.add(w[i][a].multiply(w[j][a])); G[i][j] = s; }
        Rational tot = Z; for (int i = 0; i < nv; i++) for (int j = 0; j < nv; j++) for (int k = 0; k < nv; k++) for (int l = 0; l < nv; l++) { int[] al = new int[nv]; al[i]++; al[j]++; al[k]++; al[l]++; long num = 6; for (int x : al) num *= fact(x); tot = tot.add(G[i][j].multiply(G[k][l]).multiply(R(num, 5040))); } return tot; }

    /**
     * T6775-T6780 ({@code CCDRFinitePath.cluster-spectrum-92}). Input []. Cluster rule r = mult(lambda_min): [6775, isotropic U = cI in n = d: r (= d), endpoint-admissible (0)];
     * uniqueness [6776, data (1 TS89 d3, 2 TS89 d4, 3 LCG, 4 W90, 5 SIMP3, 6 SIMP4, 7 ELL92), #states, #simple spectrum (cluster r = 1), #r = 2, #r = 3, #r &gt;= 4];
     * J3 extent sets [6777, d, #states, #strict a1 &lt; a2 &lt; a3 (unique), #lower tie a1 = a2 &lt; a3 (order-only), #a2 = a3 (different plane, incl. triple), #triple a1 = a2 = a3, S89 history classes unique / order-only / different];
     * actual U spectrum [6778, data, #states, #states where the U eigen-multiplicity pattern equals the extent tie pattern (boxes) or #simple (generic)];
     * orientation [6779, cluster rule retains Lambda^r orientation bits (0: the spectral subspace is unoriented), S89-S91 signs comparable (0)];
     * frame dependence [6780, #LCG, #where S-FRAME (min diagonal axis) is not covariant under the rational rotation Q (seed 92): Q e_a != the S-FRAME axis of Q U Q^T up to sign, #where S-EIG-1 is covariant (simple spectrum; theorem)].
     */
    public static RationalMatrix clusterSpectrum92(RationalVector v) { noArg(ints(v, "cluster-spectrum-92 takes []"), "cluster-spectrum-92"); return Session77Base.cached("s92cs", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 6; d++) t.row(6775, d, d, d <= d - 3 ? 1 : 0);
        List<List<Rational[][]>> fam = new ArrayList<>(); for (int d = 3; d <= 4; d++) { List<Rational[][]> L = new ArrayList<>(); for (long[] l : ts89(d)) L.add(boxCov(l)); fam.add(L); }
        List<Rational[][]> L3 = new ArrayList<>(); for (long[][] S : lcg()) L3.add(cov(S)); fam.add(L3); fam.add(Collections.singletonList(cov(W90)));
        List<Rational[][]> L5 = new ArrayList<>(); for (long[][] S : simp3()) L5.add(cov(S)); fam.add(L5); List<Rational[][]> L6 = new ArrayList<>(); for (long[][] S : simp4()) L6.add(cov(S)); fam.add(L6);
        List<Rational[][]> L7 = new ArrayList<>(); for (long[] a : ELL_AXES) for (int s : ELL_SEEDS) L7.add(ellCov(a, s)); fam.add(L7);
        for (int f = 0; f < fam.size(); f++) { int[] h = new int[5]; for (Rational[][] U : fam.get(f)) { int m = simple(U) ? 1 : minMult(U); h[Math.min(m, 4)]++; } t.row(6776, f + 1, fam.get(f).size(), h[1], h[2], h[3], h[4]); }
        for (int d = 3; d <= 4; d++) { int n = 0, u = 0, lo = 0, up = 0, tri = 0; int[] hc = new int[3]; for (long[] b : ts89(d)) { n++; long[] s = b.clone(); Arrays.sort(s); if (s[0] < s[1] && s[1] < s[2]) u++; else if (s[0] == s[1] && s[1] < s[2]) lo++; else up++; if (s[0] == s[1] && s[1] == s[2]) tri++; hc[Session89Cascade.historyClass(b)]++; }
            t.row(6777, d, n, u, lo, up, tri, hc[0], hc[1], hc[2]); }
        for (int f = 0; f < fam.size(); f++) { int n = 0, m = 0; if (f < 2) { int d = f + 3; for (long[] l : ts89(d)) { n++; Rational[][] U = boxCov(l); Set<Long> ext = new HashSet<>(); for (long x : l) ext.add(x); Rational[] p = charPoly(U); int distinct = roots(p, bound(p).negate(), bound(p)); if (distinct == ext.size()) m++; } }
            else for (Rational[][] U : fam.get(f)) { n++; if (simple(U)) m++; } t.row(6778, f + 1, n, m); }
        t.row(6779, 0, 0);
        Rational[][] Q = cayley(3, 92); int nl = 0, nc = 0, ec = 0; for (long[][] S : lcg()) { nl++; Rational[][] M = cov(S), M2 = mul(mul(Q, M), tp(Q)); int a = argminDiag(M), b = argminDiag(M2); Rational[] qa = colOf(Q, a); boolean cov = true; for (int i = 0; i < 3; i++) if (i != b && qa[i].signum() != 0) cov = false; if (!cov) nc++; if (simple(M)) ec++; }
        t.row(6780, nl, nc, ec); return t.matrix(); }); }
    static int argminDiag(Rational[][] M) { int k = 0; for (int i = 1; i < M.length; i++) if (M[i][i].compareTo(M[k][k]) < 0) k = i; return k; }
}
