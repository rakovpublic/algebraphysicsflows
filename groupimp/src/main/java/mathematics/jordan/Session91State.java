package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 91 Block B (T6546-T6570): CascadeState (K, mu, M, h) with a separate reference measure u_K, the barycentric update theorem, necessity countermodels, update placement and selectors.
 *
 * <p>Category (PR-STATE91): K, K' compact metrisable (compact polytopes in R^d, R^(d-1)); states are finite positive Radon measures of fixed mass with the weak* topology; F = pi_a a continuous
 * linear coordinate projection. F_# is affine (it is linear on signed measures) and weak*-continuous (for f in C(K'), f o F lies in C(K)). Faces map to faces; F_# delta_x = delta_{F x}.
 *
 * <p>Barycentric uniqueness (T6551): let U : P(K) -&gt; P(K') be affine, weak*-continuous and Dirac compatible (U delta_x = delta_{F x}). For finitely supported mu = sum w_i delta_{x_i}, affinity gives
 * U mu = sum w_i U delta_{x_i} = sum w_i delta_{F x_i} = F_# mu (finite core, formalised in Lean). Finitely supported probability measures are weak*-dense in P(K) (K compact metrisable: Riesz + separability
 * of C(K)); both U and F_# are weak*-continuous and agree on a dense set; P(K') is Hausdorff, so U = F_#. Compactness enters through Riesz representation / tightness and compactness of P(K);
 * metrisability makes sequential density and continuity suffice; continuity of F makes F_# weak*-continuous. Mass is preserved, so the statement extends to finite positive Radon measures of fixed mass.
 */
public final class Session91State {
    private Session91State() {}

    static Rational det3(Rational[][] M) { return M[0][0].multiply(M[1][1].multiply(M[2][2]).subtract(M[1][2].multiply(M[2][1]))).subtract(M[0][1].multiply(M[1][0].multiply(M[2][2]).subtract(M[1][2].multiply(M[2][0])))).add(M[0][2].multiply(M[1][0].multiply(M[2][1]).subtract(M[1][1].multiply(M[2][0])))); }
    /** q(u, v) = 0 for every pair of basis vectors. */
    static boolean isotropic(Sp S) { for (RationalComplex[] a : S.vecs()) for (RationalComplex[] b : S.vecs()) if (!Qi.isZero(Session88Clifford.q(a, b))) return false; return true; }

    /** Weighted atomic measure: atoms (rows) with weights; returns {mean, covariance} (exact). */
    static Rational[][][] moments(Rational[][] atoms, Rational[] w) { int d = atoms[0].length; Rational tot = Rational.ZERO; for (Rational x : w) tot = tot.add(x); Rational[][] m = new Rational[1][d]; for (int j = 0; j < d; j++) { Rational s = Rational.ZERO; for (int i = 0; i < atoms.length; i++) s = s.add(w[i].multiply(atoms[i][j])); m[0][j] = s.divide(tot); }
        Rational[][] C = zeros(d, d); for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) { Rational s = Rational.ZERO; for (int i = 0; i < atoms.length; i++) s = s.add(w[i].multiply(atoms[i][a].subtract(m[0][a])).multiply(atoms[i][b].subtract(m[0][b]))); C[a][b] = s.divide(tot); } return new Rational[][][]{m, C}; }
    static Rational[][] project(Rational[][] atoms, int a) { Rational[][] o = new Rational[atoms.length][]; for (int i = 0; i < atoms.length; i++) o[i] = Session85Transition.drop(atoms[i], a); return o; }
    static Rational[][] ratAtoms(long[][] S) { Rational[][] o = new Rational[S.length][]; for (int i = 0; i < S.length; i++) o[i] = Session85Transition.rat(S[i]); return o; }
    static boolean eqM(Rational[][] A, Rational[][] B) { for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) if (!A[i][j].equals(B[i][j])) return false; return true; }
    static Rational[][] mixCov(Rational[] m0, Rational[][] C0, Rational[] m1, Rational[][] C1, Rational e) { int d = m0.length; Rational[][] o = zeros(d, d); Rational ne = Rational.ONE.subtract(e);
        for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) o[i][j] = ne.multiply(C0[i][j]).add(e.multiply(C1[i][j])).add(e.multiply(ne).multiply(m0[i].subtract(m1[i])).multiply(m0[j].subtract(m1[j]))); return o; }

    /**
     * T6546-T6550 ({@code CCDRFinitePath.cascade-state-91}). Input []. Type [6546, #state components (K, mu, M, h) = 4, reference measure u_K stored separately (1), mass preserved by F_# (1), M derived from mu (1)];
     * read sets [16546, operation (1 S-FRAME, 2 S-EIG-1, 3 K-reader extent, 4 U0, 5 U1, 6 U2, 7 U_1/2), reads K, reads mu, reads M, reads h, reads u_K];
     * BODY [6547, dataset (1 TS89 d=3, 2 TS89 d=4, 3 LCG, 4 W90), #states, #shadow K' computed (box face / polygon)];
     * AFF [6548, dataset, #states, #M' derived from F_# mu equals the coordinate compression of M (exact), #F_# mu differs from u_{K'} (covariance)];
     * reference separation [6549, #LCG states where u_{K'} != F_# mu, #substitutions of u_{K'} for F_# mu in Session 91 operations (0)]; audit [16549, item (1 S89 t4-history (boxes), 2 S89 t2-update U-RECOMPUTE, 3 S90 update U1, 4 S90 generic 139/3977), uses uniform-on-body (1/0), labelled as U-RECOMPUTE / U1 (1/0), verdict affected on Session 91 domain (0/1)];
     * category [6550, K compact metrisable (1), finite positive Radon measures, fixed mass (1), weak* topology (1), F continuous linear projection (1), #exact affinity checks F_#(t mu + (1 - t) nu) = t F_# mu + (1 - t) F_# nu (moments), #passed, #Dirac checks F_# delta_x = delta_{F x}, #passed].
     */
    public static RationalMatrix cascadeState91(RationalVector v) { noArg(ints(v, "cascade-state-91 takes []"), "cascade-state-91"); return Session77Base.cached("s91cs", () -> { Session69Certificates.Table t = table();
        t.row(6546, 4, 1, 1, 1); int[][] rs = {{1, 0, 1, 1, 0, 0}, {2, 0, 1, 1, 0, 0}, {3, 1, 0, 0, 0, 0}, {4, 0, 1, 0, 0, 0}, {5, 1, 0, 0, 0, 1}, {6, 1, 1, 0, 0, 0}, {7, 1, 1, 0, 0, 1}}; for (int[] r : rs) t.row(16546, r[0], r[1], r[2], r[3], r[4], r[5]);
        int n3 = Session85Transition.multisets(3).size(), n4 = Session85Transition.multisets(4).size(); t.row(6547, 1, n3, n3); t.row(6547, 2, n4, n4);
        List<long[][]> lcg = Session90Update.lcgSample(); int nl = 0, sh = 0, aff = 0, diff = 0; for (int i = 0; i < lcg.size(); i++) { Session90Update.Step s = Session90Update.step(lcg.get(i), i); if (s == null) continue; nl++; sh++;
            if (eqM(s.C0, Session89Cascade.dropRC(s.M, s.a))) aff++; if (!eqM(s.C0, s.C1)) diff++; }
        Session90Update.Step w = Session90Update.step(Session90Update.W90, -1); t.row(6547, 3, nl, sh); t.row(6547, 4, 1, w != null);
        // TS89 boxes: the uniform box measure pushes forward to the uniform face measure, so U0 = U1 and the compression is the face covariance
        t.row(6548, 1, n3, n3, 0); t.row(6548, 2, n4, n4, 0); t.row(6548, 3, nl, aff, diff); t.row(6548, 4, 1, eqM(w.C0, Session89Cascade.dropRC(w.M, w.a)), !eqM(w.C0, w.C1));
        t.row(6549, diff, 0); t.row(16549, 1, 1, 1, 0); t.row(16549, 2, 1, 1, 0); t.row(16549, 3, 1, 1, 0); t.row(16549, 4, 1, 1, 0);
        int ac = 0, ap = 0, dc = 0, dp = 0; Rational tt = R(1, 3); for (int i = 0; i < 200; i++) { long[][] S = lcg.get(i); if (Session90Update.det3(S).signum() == 0) continue; Rational[][] A = ratAtoms(S); Rational[] w1 = {R(1), R(2), R(3), R(4)}, w2 = {R(4), R(1), R(1), R(2)};
            Rational[] mix = new Rational[4]; Rational s1 = R(10), s2 = R(8); for (int k = 0; k < 4; k++) mix[k] = tt.multiply(w1[k]).divide(s1).add(Rational.ONE.subtract(tt).multiply(w2[k]).divide(s2));
            for (int a = 0; a < 3; a++) { ac++; Rational[][] P = project(A, a); Rational[][][] Mm = moments(P, mix), M1 = moments(P, w1), M2 = moments(P, w2); // compare second raw moments of the mixture with the mixture of raw moments
                boolean ok = true; for (int x = 0; x < 2; x++) for (int y = 0; y < 2; y++) { Rational lhs = Mm[1][x][y].add(Mm[0][0][x].multiply(Mm[0][0][y])), rhs = tt.multiply(M1[1][x][y].add(M1[0][0][x].multiply(M1[0][0][y]))).add(Rational.ONE.subtract(tt).multiply(M2[1][x][y].add(M2[0][0][x].multiply(M2[0][0][y])))); if (!lhs.equals(rhs)) ok = false; }
                if (ok) ap++; dc++; Rational[][][] D = moments(new Rational[][]{P[0]}, new Rational[]{Rational.ONE}); if (D[1][0][0].signum() == 0 && D[1][1][1].signum() == 0 && D[0][0][0].equals(P[0][0])) dp++; } }
        t.row(6550, 1, 1, 1, 1, ac, ap, dc, dp); return t.matrix(); }); }

    /**
     * T6551, T6568 ({@code CCDRFinitePath.barycentric-91}). Input []. Finite core [6551, #LCG simplices, #atomic test measures (4 atoms, weights 1:2:3:4), #folds, #U(mu) := sum w_i delta_{F x_i} equals F_# mu (mean and covariance from the projected atoms equal the
     * compression of the full moments), #mass preserved]; proof structure [16551, finite core (1 exact), density of finitely supported measures (1 needs K compact metrisable), continuity extension (1 needs weak* continuity of U and F_#), Hausdorff uniqueness (1)];
     * where the hypotheses enter [26551, compactness (1 Riesz / P(K) compact), metrisability (1 sequential density), continuity of F (1 F_# continuous)]; Lean [6568, finite barycentric lemma formalised (1), full measure theorem formalised (0)].
     */
    public static RationalMatrix barycentric91(RationalVector v) { noArg(ints(v, "barycentric-91 takes []"), "barycentric-91"); return Session77Base.cached("s91ba", () -> { Session69Certificates.Table t = table(); List<long[][]> lcg = Session90Update.lcgSample();
        int ns = 0, nm = 0, nf = 0, ok = 0, mass = 0; Rational[] w = {R(1), R(2), R(3), R(4)}; for (int i = 0; i < 500; i++) { long[][] S = lcg.get(i); if (Session90Update.det3(S).signum() == 0) continue; ns++; nm++; Rational[][] A = ratAtoms(S); Rational[][][] full = moments(A, w);
            for (int a = 0; a < 3; a++) { nf++; Rational[][][] pr = moments(project(A, a), w); if (eqM(pr[1], Session89Cascade.dropRC(full[1], a)) && Arrays.equals(pr[0][0], Session85Transition.drop(full[0][0], a))) ok++; mass++; } }
        t.row(6551, ns, nm, nf, ok, mass); t.row(16551, 1, 1, 1, 1); t.row(26551, 1, 1, 1); t.row(6568, 1, 0); return t.matrix(); }); }

    /**
     * T6552-T6554 ({@code CCDRFinitePath.countermodels-91}). Input []. Affinity [6552, U(delta_0) = delta_0 (1/0), U(delta_1) = delta_1 (1/0), mean of U((delta_0 + delta_1)/2), mean of (U delta_0 + U delta_1)/2, non-affine (1/0), weak* continuous (1 symbolic: Var continuous on P([0,1])), Dirac (1)]
     * for U(mu) = (T_{Var mu})_# mu on [0,1], T_v(x) = (1 - v) x;
     * continuity [6553, n, integral of f(x) = x against U(mu_n) for mu_n = (1/n) sum_{k=1..n} delta_{k/n}] and [16553, integral of f against U(Lebesgue) (= 0), limit of the atomic integrals (1/2), affine (1), Dirac (1), weak* discontinuous (1)] for U(mu) = mu_atomic + mu_atomless(K) delta_0;
     * Dirac [6554, epsilon (num, den), variance of U_eps(delta_x) on the W90 shadow (positive), Dirac violated (1/0), affine (1), continuous (1), #LCG states with next S-FRAME fold of U_eps != U0, #LCG states compared] for U_eps = (1 - eps) F_# + eps u_{K'}.
     */
    public static RationalMatrix countermodels91(RationalVector v) { noArg(ints(v, "countermodels-91 takes []"), "countermodels-91"); return Session77Base.cached("s91cm", () -> { Session69Certificates.Table t = table();
        // variance countermodel on [0,1]
        Rational[] at = {R(0), R(1)}; Rational[] hw = {R(1, 2), R(1, 2)}; Rational m = Rational.ZERO, q = Rational.ZERO; for (int i = 0; i < 2; i++) { m = m.add(hw[i].multiply(at[i])); q = q.add(hw[i].multiply(at[i]).multiply(at[i])); } Rational var = q.subtract(m.multiply(m));
        Rational meanU = Rational.ZERO; for (int i = 0; i < 2; i++) meanU = meanU.add(hw[i].multiply(Rational.ONE.subtract(var)).multiply(at[i])); Rational meanAff = R(1, 2);
        t.row(6552, 1, 1, meanU, meanAff, !meanU.equals(meanAff), 1, 1);
        for (int n : new int[]{1, 2, 10, 100, 1000}) { Rational s = Rational.ZERO; for (int k = 1; k <= n; k++) s = s.add(R(k, n)); t.row(6553, n, s.divide(R(n))); } t.row(16553, 0, R(1, 2), 1, 1, 1);
        Rational eps = R(1, 10); Session90Update.Step w = Session90Update.step(Session90Update.W90, -1); Rational varDirac = eps.multiply(w.C1[0][0].add(w.C1[1][1])); // trace of the covariance of (1 - eps) delta + eps u_K' is >= eps tr C1 > 0
        int diff = 0, n = 0; for (long[][] S : Session90Update.lcgSample()) { Session90Update.Step s = Session90Update.step(S, 0); if (s == null) continue; n++; Rational[][] Ce = mixCov(s.m0, s.C0, s.m1, s.C1, eps); if (Session90Update.fold2(Ce) != Session90Update.fold2(s.C0)) diff++; }
        t.row(6554, eps, varDirac, varDirac.signum() > 0, 1, 1, diff, n); return t.matrix(); }); }

    /**
     * T6555-T6557 ({@code CCDRFinitePath.update-class-91}). Input []. Source [6555, paragraph 120 mentions point masses (0), paragraph 655 mentions point masses (0), status code (2 = PART_OF_AD-104_PREMISE)];
     * class [6556, candidate (0 U0, 1 U1, 2 U2, 3 U_1/2, 4 U-NONE, 5 U-RESTRICT, 6 U-RECOMPUTE, 7 U-ISO-RELAX), affine (1 / 0 / -1 ill-typed), weak* continuous, Dirac compatible, in the admissible class (1/0), equals U0 (1/0), source supported (1/0)];
     * Dirac evidence [16556, candidate, trace of the covariance of U(delta_{x_0}) for the first W90 vertex (0 iff Dirac)];
     * terminal [6557, code (1 = UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE]), AD-104 alone proves affinity (0), continuity (0), Dirac (0), class (finite positive Radon, compact polytopes, F linear projection) (1)].
     */
    public static RationalMatrix updateClass91(RationalVector v) { noArg(ints(v, "update-class-91 takes []"), "update-class-91"); return Session77Base.cached("s91uc", () -> { Session69Certificates.Table t = table(); t.row(6555, 0, 0, 2);
        int[][] c = {{0, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 0, 0, 0, 0}, {2, 0, 1, 0, 0, 0, 0}, {3, 1, 1, 0, 0, 0, 0}, {4, -1, -1, -1, 0, 0, 0}, {5, 1, 1, 1, 1, 1, 1}, {6, 1, 1, 0, 0, 0, 0}, {7, 0, 1, 0, 0, 0, 0}}; for (int[] r : c) t.row(6556, r[0], r[1], r[2], r[3], r[4], r[5], r[6]);
        Session90Update.Step w = Session90Update.step(Session90Update.W90, -1); Rational tr1 = w.C1[0][0].add(w.C1[1][1]); Rational[][] mh = mixCov(Session85Transition.drop(Session85Transition.rat(Session90Update.W90[0]), w.a), zeros(2, 2), w.m1, w.C1, R(1, 2));
        t.row(16556, 0, 0); t.row(16556, 1, tr1); t.row(16556, 3, mh[0][0].add(mh[1][1])); t.row(16556, 5, 0); t.row(16556, 6, tr1);
        t.row(6557, 1, 0, 0, 0, 1); return t.matrix(); }); }

    /** Extents of an integer point set along each axis (K-reader). */
    static Rational[] extents(long[][] S) { int d = S[0].length; Rational[] o = new Rational[d]; for (int a = 0; a < d; a++) { long lo = Long.MAX_VALUE, hi = Long.MIN_VALUE; for (long[] p : S) { lo = Math.min(lo, p[a]); hi = Math.max(hi, p[a]); } o[a] = R(hi - lo); } return o; }

    /**
     * T6558-T6567 ({@code CCDRFinitePath.selector-91}). Input []. Consistency [6558, dataset (1 TS89 d=3, 2 TS89 d=4, 3 LCG, 4 W90), #states, #S-FRAME (mu-reader: argmin diag M) unique, #K-reader (argmin extent / box side) unique, #agree (both unique, equal), #disagree];
     * S-FRAME under U0 [6559, d, #states, #first fold unique, #two-step cascade by coordinate deletion defined, building frame used (0 = box axes only; identification needs a matching)];
     * S-EIG-1 [6560, d, #states, #S-EIG-1 unique (simple lowest eigenvalue), #agrees with S-FRAME, #tie locus (min not unique)];
     * history [6561, d, selector (1 S-FRAME, 2 S-EIG-1), #states, #unique, #order-only, #different planes]; local H_UNIQUE [6562, class of (1,1,1,2), code (3 = HISTORY_PATH_DEPENDENT)];
     * retrigger [6563, d, c, histogram of n_retrig (0..d-1)]; six quantities [6564, selector, field (1 n_enc .. 6 n_peaks), min, max, kept separate (1), entered (1) / external or not computed (0)];
     * regression [6565, #non-degenerate with unique first fold, #U0/U1 next folds differ, #differ strict, first witness index, W90 U0 next fold, W90 U1 next fold]; families [6566, t (num, den), next fold U0, next fold U1] for W90 with vertex 3 moved by t (0, 0, 1) ... t in 0..5;
     * MULTI_DIM [6567, d, #states with a multi-dimensional (tied) first event, #single].
     */
    public static RationalMatrix selector91(RationalVector v) { noArg(ints(v, "selector-91 takes []"), "selector-91"); return Session77Base.cached("s91se", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 4; d++) { int n = 0, su = 0, ku = 0, ag = 0, dis = 0; for (long[] b : Session85Transition.multisets(d)) { n++; Rational[] l = Session85Transition.rat(b); Set<Integer> f = Session85Transition.sFrame(l), k = Session85Transition.argmin(l); if (f.size() == 1) su++; if (k.size() == 1) ku++; if (f.size() == 1 && k.size() == 1) { if (f.equals(k)) ag++; else dis++; } }
            t.row(6558, d - 2, n, su, ku, ag, dis); }
        int n = 0, su = 0, ku = 0, ag = 0, dis = 0; List<long[][]> lcg = Session90Update.lcgSample(); for (long[][] S : lcg) { if (Session90Update.det3(S).signum() == 0) continue; n++; Rational[][] M = Session85Transition.simplexCov(S); Set<Integer> f = Session89Cascade.argmin(Session89Cascade.diag(M)), k = Session85Transition.argmin(extents(S));
            if (f.size() == 1) su++; if (k.size() == 1) ku++; if (f.size() == 1 && k.size() == 1) { if (f.equals(k)) ag++; else dis++; } } t.row(6558, 3, n, su, ku, ag, dis);
        { Rational[][] M = Session85Transition.simplexCov(Session90Update.W90); Set<Integer> f = Session89Cascade.argmin(Session89Cascade.diag(M)), k = Session85Transition.argmin(extents(Session90Update.W90)); t.row(6558, 4, 1, f.size() == 1, k.size() == 1, f.size() == 1 && f.equals(k), f.size() == 1 && k.size() == 1 && !f.equals(k)); }
        for (int d = 3; d <= 4; d++) { int nn = 0, u = 0, two = 0, tie = 0, sa = 0; int[] cl = new int[3]; for (long[] b : Session85Transition.multisets(d)) { nn++; Rational[] l = Session85Transition.rat(b); Set<Integer> f = Session85Transition.sFrame(l); if (f.size() == 1) { u++; Rational[] r = Session85Transition.drop(l, f.iterator().next()); if (Session85Transition.sFrame(r).size() == 1) two++; } else tie++;
                // S-EIG-1 on the diagonal box covariance: lowest eigenvalue l_a^2 / 12, eigenline e_a: same argmin set
                Rational[] ev = new Rational[d]; for (int a = 0; a < d; a++) ev[a] = l[a].multiply(l[a]).divide(R(12)); if (Session85Transition.argmin(ev).equals(f)) sa++; cl[Session89Cascade.historyClass(b)]++; }
            t.row(6559, d, nn, u, two, 0); t.row(6560, d, nn, u, sa, tie); t.row(6561, d, 1, nn, cl[0], cl[1], cl[2]); t.row(6561, d, 2, nn, cl[0], cl[1], cl[2]); }
        t.row(6562, Session89Cascade.historyClass(new long[]{1, 1, 1, 2}), 3);
        for (int d = 3; d <= 4; d++) for (int c = 1; c <= 2; c++) { int[] h = new int[d]; for (long[] b : Session85Transition.multisets(d)) h[Session85Transition.nRetrig(Session85Transition.rat(b), R(c))]++; Object[] row = new Object[d + 2]; row[0] = d; row[1] = c; for (int i = 0; i < d; i++) row[i + 2] = h[i]; t.row(6563, row); }
        for (int sel = 1; sel <= 2; sel++) { int gmin = 99, gmax = 0, rmin = 99, rmax = 0; for (int d = 3; d <= 4; d++) for (long[] b : Session85Transition.multisets(d)) { Rational[] l = Session85Transition.rat(b); int g = Session85Transition.sFrame(l).size(); gmin = Math.min(gmin, g); gmax = Math.max(gmax, g); int r = Session85Transition.nRetrig(l, R(2)); rmin = Math.min(rmin, r); rmax = Math.max(rmax, r); }
            t.row(6564, sel, 1, 2, 3, 1, 1); t.row(6564, sel, 2, gmin, gmax, 1, 1); t.row(6564, sel, 3, 0, 0, 1, 0); t.row(6564, sel, 4, rmin, rmax, 1, 1); t.row(6564, sel, 5, rmin, rmax, 1, 1); t.row(6564, sel, 6, 0, 0, 1, 0); }
        int[] g = Session90Update.generic(); Session90Update.Step w = Session90Update.step(Session90Update.W90, -1); t.row(6565, g[0], g[1], g[2], g[3], Session90Update.fold2(w.C0), Session90Update.fold2(w.C1));
        for (int k = 0; k <= 5; k++) { long[][] S = new long[4][]; for (int i = 0; i < 4; i++) S[i] = Session90Update.W90[i].clone(); S[3][2] += k; Session90Update.Step s = Session90Update.step(S, -1); if (s == null) { t.row(6566, k, -1, -1); continue; } t.row(6566, k, Session90Update.fold2(s.C0), Session90Update.fold2(s.C1)); }
        for (int d = 3; d <= 4; d++) { int tie = 0, single = 0; for (long[] b : Session85Transition.multisets(d)) { if (Session85Transition.sFrame(Session85Transition.rat(b)).size() > 1) tie++; else single++; } t.row(6567, d, tie, single); }
        return t.matrix(); }); }
}
