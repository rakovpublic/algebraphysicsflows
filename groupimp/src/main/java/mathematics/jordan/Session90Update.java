package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 90 Workstream B (T6376-T6405): the cascade state and the update law.
 *
 * <p>Typed local state of one cell (T6377): a convex body K (the geometric component, here a non-degenerate tetrahedron of the frozen S89 family SIMP3 or a box of
 * BOX GRID), a probability measure mu on K (the measure component; the S85/S89 covariance M_ab is the covariance of the <em>uniform</em> measure on K) and the fold
 * history. A fold along a unit direction e_a maps the state to a state on the quotient R^d / R e_a (canonical: the orthogonal complement, coordinates without a).
 *
 * <p>Frozen update candidates on measures (all local, one dimension per fold, positive, normalised, Euclidean-equivariant):
 * <ul>
 *   <li>U0 PUSHFORWARD: mu -&gt; (pi_a)_# mu. Its covariance is the compression P M P (= U-RESTRICT of S89 on the covariance level).</li>
 *   <li>U1 SHADOW-UNIFORM: mu -&gt; uniform measure on pi_a(K) (= U-RECOMPUTE of S89).</li>
 *   <li>U2 SECTION-UNIFORM: mu -&gt; uniform measure on the central section K cap {x_a = c_a(mu)}.</li>
 *   <li>U_lambda MIXTURE: (1 - lambda) U0 + lambda U1 (both on the same quotient space, canonically identified, so the convex combination is admissible).</li>
 * </ul>
 * Axioms tested (T6383-T6396): LOC locality, ONE one dimension per fold, POS positivity, NORM normalisation, EQ Euclidean equivariance, COMM fold-order commutativity for
 * fixed axes (an EXTRA reading, not hard core), COV "function of (M, a) alone", BODY "state is a body with its uniform measure", AFF "affine in mu and maps Dirac masses to Dirac masses".
 * No candidate is selected by its downstream A1 / SM consequences.
 */
public final class Session90Update {
    private Session90Update() {}

    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE, HALF = R(1, 2);

    // ------------------------------------------------------------------ exact planar geometry
    static Rational cross(Rational[] o, Rational[] a, Rational[] b) { return a[0].subtract(o[0]).multiply(b[1].subtract(o[1])).subtract(a[1].subtract(o[1]).multiply(b[0].subtract(o[0]))); }
    static List<Rational[]> hull(List<Rational[]> in) { List<Rational[]> p = new ArrayList<>(); for (Rational[] x : in) { boolean dup = false; for (Rational[] y : p) if (x[0].equals(y[0]) && x[1].equals(y[1])) dup = true; if (!dup) p.add(x); }
        p.sort((a, b) -> a[0].compareTo(b[0]) != 0 ? a[0].compareTo(b[0]) : a[1].compareTo(b[1])); if (p.size() < 3) return p; List<Rational[]> lo = new ArrayList<>(), up = new ArrayList<>();
        for (Rational[] x : p) { while (lo.size() >= 2 && cross(lo.get(lo.size() - 2), lo.get(lo.size() - 1), x).signum() <= 0) lo.remove(lo.size() - 1); lo.add(x); }
        for (int i = p.size() - 1; i >= 0; i--) { Rational[] x = p.get(i); while (up.size() >= 2 && cross(up.get(up.size() - 2), up.get(up.size() - 1), x).signum() <= 0) up.remove(up.size() - 1); up.add(x); }
        lo.remove(lo.size() - 1); up.remove(up.size() - 1); lo.addAll(up); return lo; }
    /** Uniform measure on the convex hull of planar points: {area, mean (2), covariance (2x2)}; null when degenerate. */
    static final class Law2 { Rational area; Rational[] mean; Rational[][] cov; }
    static Law2 uniform2(List<Rational[]> pts) { List<Rational[]> h = hull(pts); if (h.size() < 3) return null; Rational A = ZERO; Rational[] m1 = {ZERO, ZERO}; Rational[][] m2 = zeros(2, 2); Rational[] p0 = h.get(0);
        for (int i = 1; i + 1 < h.size(); i++) { Rational[] p1 = h.get(i), p2 = h.get(i + 1); Rational At = cross(p0, p1, p2); if (At.signum() < 0) At = At.negate(); At = At.multiply(HALF); if (At.signum() == 0) continue; A = A.add(At);
            Rational[] s = {p0[0].add(p1[0]).add(p2[0]), p0[1].add(p1[1]).add(p2[1])}; for (int x = 0; x < 2; x++) m1[x] = m1[x].add(At.multiply(s[x]).divide(R(3)));
            for (int x = 0; x < 2; x++) for (int y = 0; y < 2; y++) m2[x][y] = m2[x][y].add(At.multiply(s[x].multiply(s[y]).add(p0[x].multiply(p0[y])).add(p1[x].multiply(p1[y])).add(p2[x].multiply(p2[y]))).divide(R(12))); }
        if (A.signum() == 0) return null; Law2 L = new Law2(); L.area = A; L.mean = new Rational[]{m1[0].divide(A), m1[1].divide(A)}; L.cov = zeros(2, 2);
        for (int x = 0; x < 2; x++) for (int y = 0; y < 2; y++) L.cov[x][y] = m2[x][y].divide(A).subtract(L.mean[x].multiply(L.mean[y])); return L; }
    static Rational[] meanOf(long[][] S) { int d = S[0].length; Rational[] m = new Rational[d]; for (int x = 0; x < d; x++) { long s = 0; for (long[] p : S) s += p[x]; m[x] = R(s, S.length); } return m; }
    static List<Rational[]> shadow(long[][] S, int a) { List<Rational[]> o = new ArrayList<>(); for (long[] p : S) { Rational[] q = new Rational[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) q[y++] = R(p[x]); o.add(q); } return o; }
    /** Section of the tetrahedron by {x_a = c}: vertices on the plane and edge crossings (exact). */
    static List<Rational[]> section(long[][] S, int a, Rational c) { List<Rational[]> o = new ArrayList<>(); for (int i = 0; i < S.length; i++) { if (R(S[i][a]).equals(c)) o.add(drop(S[i], a, ONE, S[i])); for (int j = i + 1; j < S.length; j++) {
            Rational pi = R(S[i][a]).subtract(c), pj = R(S[j][a]).subtract(c); if (pi.signum() * pj.signum() < 0) { Rational tt = c.subtract(R(S[i][a])).divide(R(S[j][a] - S[i][a])); o.add(drop(S[i], a, tt, S[j])); } } } return o; }
    static Rational[] drop(long[] p, int a, Rational tt, long[] q) { Rational[] o = new Rational[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) o[y++] = R(p[x]).add(tt.multiply(R(q[x] - p[x]))); return o; }
    static Rational[][] compress(Rational[][] M, int a) { return Session89Cascade.dropRC(M, a); }
    static int fold2(Rational[][] C) { int c = C[0][0].compareTo(C[1][1]); return c < 0 ? 1 : c > 0 ? 2 : 3; } // argmin code over the two remaining axes (3 = tie)
    static Rational[][] mixCov(Rational[] m0, Rational[][] C0, Rational[] m1, Rational[][] C1, Rational l) { Rational k = ONE.subtract(l); Rational[] m = {k.multiply(m0[0]).add(l.multiply(m1[0])), k.multiply(m0[1]).add(l.multiply(m1[1]))}; Rational[][] o = zeros(2, 2);
        for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) o[i][j] = k.multiply(C0[i][j].add(m0[i].multiply(m0[j]))).add(l.multiply(C1[i][j].add(m1[i].multiply(m1[j])))).subtract(m[i].multiply(m[j])); return o; }
    static boolean psd2(Rational[][] C) { return C[0][0].signum() >= 0 && C[1][1].signum() >= 0 && C[0][0].multiply(C[1][1]).subtract(C[0][1].multiply(C[1][0])).signum() >= 0; }

    /** One SIMP3 state with a unique first S-FRAME fold, and the four candidate next states (mean, covariance on the quotient). */
    static final class Step { int idx, a; Rational[] m0, m1, m2; Rational[][] M, C0, C1, C2, Ch; Rational area1, area2; }
    private static List<Step> STEPS;
    static synchronized List<Step> steps() { if (STEPS != null) return STEPS; List<Step> o = new ArrayList<>(); List<long[][]> S3 = Session89Cascade.simp3();
        for (int i = 0; i < S3.size(); i++) { long[][] S = S3.get(i); Rational[][] M = Session85Transition.simplexCov(S); Set<Integer> fr = Session89Cascade.argmin(Session89Cascade.diag(M)); if (fr.size() != 1) continue; int a = fr.iterator().next();
            Rational[] mu = meanOf(S); Law2 L1 = uniform2(shadow(S, a)), L2 = uniform2(section(S, a, mu[a])); if (L1 == null || L2 == null) continue; Step s = new Step(); s.idx = i; s.a = a; s.M = M;
            s.m0 = new Rational[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) s.m0[y++] = mu[x]; s.C0 = compress(M, a); s.m1 = L1.mean; s.C1 = L1.cov; s.area1 = L1.area; s.m2 = L2.mean; s.C2 = L2.cov; s.area2 = L2.area; s.Ch = mixCov(s.m0, s.C0, s.m1, s.C1, HALF); o.add(s); }
        STEPS = o; return o; }

    // ------------------------------------------------------------------ fold-order commutativity (A-COMM) on the final one-dimensional law
    static Rational[] seg(Rational lo, Rational hi) { Rational d = hi.subtract(lo); return new Rational[]{lo.add(hi).multiply(HALF), d.multiply(d).divide(R(12))}; }
    static Rational[] sliceInterval(List<Rational[]> poly, int k, Rational c) { List<Rational[]> h = hull(poly); int other = 1 - k; Rational lo = null, hi = null;
        for (int i = 0; i < h.size(); i++) { Rational[] p = h.get(i), q = h.get((i + 1) % h.size()); List<Rational> vals = new ArrayList<>(); if (p[k].equals(c)) vals.add(p[other]);
            Rational dp = p[k].subtract(c), dq = q[k].subtract(c); if (dp.signum() * dq.signum() < 0) { Rational tt = c.subtract(p[k]).divide(q[k].subtract(p[k])); vals.add(p[other].add(tt.multiply(q[other].subtract(p[other])))); }
            for (Rational x : vals) { if (lo == null || x.compareTo(lo) < 0) lo = x; if (hi == null || x.compareTo(hi) > 0) hi = x; } } return new Rational[]{lo, hi}; }
    /** Law (mean, variance) on the remaining axis after folding a then b under candidate u (0 U0, 1 U1, 2 U2, 3 U_1/2). */
    static Rational[] finalLaw(long[][] S, int a, int b, int u) { int c = 3 - a - b; Rational[] mu = meanOf(S); Rational[][] M = Session85Transition.simplexCov(S); long lo = Long.MAX_VALUE, hi = Long.MIN_VALUE; for (long[] p : S) { lo = Math.min(lo, p[c]); hi = Math.max(hi, p[c]); }
        int[] rem = new int[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) rem[y++] = x; int kb = rem[0] == b ? 0 : 1, kc = 1 - kb;
        if (u == 0) return new Rational[]{mu[c], M[c][c]}; if (u == 1) return seg(R(lo), R(hi));
        if (u == 2) { List<Rational[]> P = section(S, a, mu[a]); Law2 L = uniform2(P); Rational[] iv = sliceInterval(P, kb, L.mean[kb]); return seg(iv[0], iv[1]); }
        Law2 P = uniform2(shadow(S, a)); Rational l = HALF; Rational[] w = {ONE.subtract(l).multiply(ONE.subtract(l)), l.multiply(ONE.subtract(l)), l}; Rational[][] comp = {{mu[c], M[c][c]}, {P.mean[kc], P.cov[kc][kc]}, seg(R(lo), R(hi))};
        Rational m = ZERO, s2 = ZERO; for (int i = 0; i < 3; i++) { m = m.add(w[i].multiply(comp[i][0])); s2 = s2.add(w[i].multiply(comp[i][1].add(comp[i][0].multiply(comp[i][0])))); } return new Rational[]{m, s2.subtract(m.multiply(m))}; }

    // ================================================================== operations
    static final String[] COMPONENTS = {"K body (geometric complex of the cell)", "mu measure on K", "M covariance of mu", "fold history (ordered axes)", "auxiliary frame (DF-WITT)"};
    /** Origin codes: 0 CCDR_HARD_CORE, 1 NATIVE_DEFINITION, 2 DERIVED_FROM_PRIOR_THEOREM, 3 EXPLICIT_USER_DECISION, 4 COMPARATOR_ASSUMPTION, 5 EXTRA_MATHEMATICAL_STRUCTURE, 6 NUMERICAL_CONJECTURE. */
    static final int[] COMPONENT_ORIGIN = {1, 5, 2, 1, 5};
    /**
     * T6376-T6381 ({@code CCDRFinitePath.cascade-state-90}). Input []. Per state component [6377, component, origin code, support kind (0 cell, 1 quotient after fold, 2 global), defined from K alone (1/0)];
     * partial-state semantics [6379, kind 0 ABSENT / 1 ZERO / 2 UNDEFINED / 3 DEGENERATE / 4 SUBCOMPLEX, distinct propagation code]; equivalence and covariance on SIMP3
     * [6380, #simplices, #with covariance invariant under the 4 Cayley rotations x 23 sample states (cov(QS) = Q cov(S) Q^T), #M diagonal-argmin unique]; typed domains
     * [6381, candidate 0..3, domain (0 measure, 1 body), codomain (0 measure on quotient), shares quotient with U0 (1/0)]; frozen candidate inventory [6382, candidate, sha48(name)].
     */
    public static RationalMatrix cascadeState90(RationalVector v) { noArg(ints(v, "cascade-state-90 takes []"), "cascade-state-90"); return tableOf(t -> {
        for (int i = 0; i < COMPONENTS.length; i++) t.row(6377, i, COMPONENT_ORIGIN[i], i == 4 ? 2 : i == 3 ? 1 : 0, i == 0 || i == 2 || i == 3);
        for (int k = 0; k < 5; k++) t.row(6379, k, 10 + k);
        RationalMatrix t1 = Session89Cascade.t1Selector89(Session89Local.EMPTY); int n = Session89Cascade.simp3().size(), uniq = steps().size(); t.row(6380, n, Session89Cascade.last(t1, 26233, 2), uniq);
        int[][] dom = {{0, 0, 1}, {1, 0, 1}, {1, 0, 1}, {0, 0, 1}}; String[] nm = {"U0 pushforward", "U1 shadow-uniform", "U2 section-uniform", "U_lambda mixture"}; for (int i = 0; i < 4; i++) { t.row(6381, i, dom[i][0], dom[i][1], dom[i][2]); t.row(6382, i, sha48(nm[i])); } }); }

    /**
     * T6382-T6393 ({@code CCDRFinitePath.update-candidates-90}). Input []. SIMP3 with unique first S-FRAME fold: [6383, #states, #non-degenerate shadow and section, #cov U0 != U1, #cov U0 != U2, #cov U1 != U2];
     * next S-FRAME fold disagreements [6384, #U0 vs U1, #U0 vs U2, #U1 vs U2, #U0 vs U_1/2, #U1 vs U_1/2]; ties among next folds [16384, #tie U0, #tie U1, #tie U2];
     * positivity / support [6386, #PSD U0, #PSD U1, #PSD U2, #PSD U_1/2, #section area &lt; shadow area (support shrinks under U2)];
     * covariance-only test (COV) [6391, #distinct M, #M shared by &gt;= 2 states, #(shared M, axis) with different U1 covariance, witness index 1, witness index 2, witness axis];
     * boxes (BOX GRID d = 3) [6393, #box states, #states where U0 = U1 = U2 (uniform face box)]; Dirac test of AFF [16393, U0 variance, U1 variance] for (delta_0 + delta_(0,1,1))/2 folded along axis 0.
     */
    public static RationalMatrix updateCandidates90(RationalVector v) { noArg(ints(v, "update-candidates-90 takes []"), "update-candidates-90"); return Session77Base.cached("s90uc", () -> { Session69Certificates.Table t = table(); List<Step> st = steps();
        int c01 = 0, c02 = 0, c12 = 0, f01 = 0, f02 = 0, f12 = 0, f0h = 0, f1h = 0, t0 = 0, t1 = 0, t2 = 0, p0 = 0, p1 = 0, p2 = 0, ph = 0, shrink = 0;
        for (Step s : st) { if (!eq(s.C0, s.C1)) c01++; if (!eq(s.C0, s.C2)) c02++; if (!eq(s.C1, s.C2)) c12++; int a0 = fold2(s.C0), a1 = fold2(s.C1), a2 = fold2(s.C2), ah = fold2(s.Ch);
            if (a0 != a1) f01++; if (a0 != a2) f02++; if (a1 != a2) f12++; if (a0 != ah) f0h++; if (a1 != ah) f1h++; if (a0 == 3) t0++; if (a1 == 3) t1++; if (a2 == 3) t2++;
            if (psd2(s.C0)) p0++; if (psd2(s.C1)) p1++; if (psd2(s.C2)) p2++; if (psd2(s.Ch)) ph++; if (s.area2.compareTo(s.area1) < 0) shrink++; }
        t.row(6383, st.size(), st.size(), c01, c02, c12); t.row(6384, f01, f02, f12, f0h, f1h); t.row(16384, t0, t1, t2); t.row(6386, p0, p1, p2, ph, shrink);
        List<long[][]> S3 = Session89Cascade.simp3(); Map<String, List<Integer>> g = new LinkedHashMap<>(); for (int i = 0; i < S3.size(); i++) g.computeIfAbsent(Arrays.deepToString(Session85Transition.simplexCov(S3.get(i))), k -> new ArrayList<>()).add(i);
        int shared = 0, wit = 0; int[] w = null; for (List<Integer> grp : g.values()) { if (grp.size() < 2) continue; shared++; for (int a = 0; a < 3; a++) { Set<String> cs = new HashSet<>(); for (int i : grp) { Law2 L = uniform2(shadow(S3.get(i), a)); if (L != null) cs.add(Arrays.deepToString(L.cov)); }
            if (cs.size() > 1) { wit++; if (w == null) w = new int[]{grp.get(0), grp.get(1), a}; } } }
        t.row(6391, g.size(), shared, wit, w == null ? -1 : w[0], w == null ? -1 : w[1], w == null ? -1 : w[2]);
        int nb = 0, same = 0; for (long[] b : Session85Transition.multisets(3)) { nb++; boolean all = true; Rational[][] M = zeros(3, 3); for (int i = 0; i < 3; i++) M[i][i] = R(b[i] * b[i], 12);
            for (int a = 0; a < 3; a++) { int[] r = new int[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) r[y++] = x; List<Rational[]> face = new ArrayList<>(); for (int s0 = 0; s0 < 2; s0++) for (int s1 = 0; s1 < 2; s1++) face.add(new Rational[]{R(s0 * b[r[0]]), R(s1 * b[r[1]])});
                Law2 F = uniform2(face); if (F == null || !eq(F.cov, compress(M, a))) all = false; } if (all) same++; } t.row(6393, nb, same); // box: shadow = every section = face box; U1 = U2 = uniform(face); compared with U0 = compression
        // AFF Dirac witness: mu = (delta_(0,0,0) + delta_(0,1,1))/2 folded along axis 0: U0 keeps the two atoms, U1 spreads uniformly over their hull (a segment)
        Rational atomsVar = R(1, 2).multiply(R(0)).add(R(1, 2).multiply(R(1))).subtract(R(1, 2).multiply(R(1, 2))); t.row(16393, atomsVar, seg(R(0), R(1))[1]); return t.matrix(); }); }

    /** Admissibility matrix entries: 1 satisfied (proof or exhaustive), 0 violated (exact witness). Axes: LOC, ONE, POS, NORM, EQ, COMM, COV, BODY, AFF. */
    static final String[] AXIOMS = {"LOC", "ONE", "POS", "NORM", "EQ", "COMM", "COV", "BODY", "AFF"};
    static final int[] AXIOM_ORIGIN = {0, 0, 1, 1, 1, 5, 5, 5, 5};
    /**
     * T6383-T6390, T6394-T6397 ({@code CCDRFinitePath.update-axioms-90}). Input []. Fold-order commutativity on SIMP3 (all simplices, all axis pairs a &lt; b, final law on the third axis compared by mean and variance):
     * [6385, candidate, #(simplex, pair), #order-dependent]; first witness [16385, candidate, simplex index, a, b]; admissibility matrix [6394, candidate, LOC, ONE, POS, NORM, EQ, COMM, COV, BODY, AFF];
     * axiom origins [16394, axiom, origin code]; interpolation [6395, same quotient space (1), canonical identification (1), positivity preserved (1), normalisation preserved (1), COMM preserved for 0 &lt; lambda &lt; 1 (0)].
     */
    public static RationalMatrix updateAxioms90(RationalVector v) { noArg(ints(v, "update-axioms-90 takes []"), "update-axioms-90"); return Session77Base.cached("s90ua", () -> { Session69Certificates.Table t = table(); List<long[][]> S3 = Session89Cascade.simp3(); int[] comm = new int[4];
        for (int u = 0; u < 4; u++) { int n = 0, bad = 0; int[] w = null; for (int i = 0; i < S3.size(); i++) for (int a = 0; a < 3; a++) for (int b = a + 1; b < 3; b++) { n++; Rational[] x = finalLaw(S3.get(i), a, b, u), y = finalLaw(S3.get(i), b, a, u);
                if (!x[0].equals(y[0]) || !x[1].equals(y[1])) { bad++; if (w == null) w = new int[]{i, a, b}; } }
            t.row(6385, u, n, bad); if (w != null) t.row(16385, u, w[0], w[1], w[2]); comm[u] = bad == 0 ? 1 : 0; }
        RationalMatrix uc = updateCandidates90(Session89Local.EMPTY); boolean u1NotCov = Session89Cascade.last(uc, 6391, 3) > 0, u0NotBody = Session89Cascade.last(uc, 6383, 3) > 0, u2NotCov = Session89Cascade.last(uc, 6383, 4) > 0;
        int[][] A = {{1, 1, 1, 1, 1, comm[0], 1, u0NotBody ? 0 : 1, 1}, {1, 1, 1, 1, 1, comm[1], u1NotCov ? 0 : 1, 1, 0}, {1, 1, 1, 1, 1, comm[2], u2NotCov ? 0 : 1, 1, 0}, {1, 1, 1, 1, 1, comm[3], 0, 0, 0}};
        for (int u = 0; u < 4; u++) t.row(6394, u, A[u][0], A[u][1], A[u][2], A[u][3], A[u][4], A[u][5], A[u][6], A[u][7], A[u][8]); for (int k = 0; k < AXIOMS.length; k++) t.row(16394, k, AXIOM_ORIGIN[k]);
        t.row(6395, 1, 1, 1, 1, comm[3]); return t.matrix(); }); }

    /**
     * T6398-T6405 ({@code CCDRFinitePath.update-theorem-90}). Input []. Admissible sets per axiom bundle (candidates satisfying every axiom of the bundle, as a bit mask over U0..U_1/2):
     * [6398, bundle 0 BASE / 1 BASE+COMM / 2 BASE+COMM+AFF / 3 BASE+COMM+BODY / 4 BASE+AFF+BODY, mask, #admissible, #admissible pairs with differing next fold on SIMP3];
     * stability of the U0/U1 disagreement [6402, #SIMP3 disagreements, #SIMP3 with strict (tie-free) next folds under both, #LCG sample states, #sample disagreements, #sample strict disagreements (open condition: stable under small perturbation), first strict index]; frozen witness W90 [16402, first fold, U0 next-fold code, U1 next-fold code, U0 diag (2), U1 diag (2)]; history dependence (S89 T4) [6403, d, #states, #path dependent];
     * classification [6404, code (3 = MULTIPLE_ADMISSIBLE_UPDATE_LAWS), status code (2 UNDERDETERMINED), conditional uniqueness under AFF (1), conditional uniqueness under BODY (1), AFF and BODY jointly unsatisfiable (1)].
     */
    public static RationalMatrix updateTheorem90(RationalVector v) { noArg(ints(v, "update-theorem-90 takes []"), "update-theorem-90"); return Session77Base.cached("s90ut", () -> { Session69Certificates.Table t = table(); RationalMatrix ax = updateAxioms90(Session89Local.EMPTY);
        int[][] A = new int[4][9]; for (int r = 0; r < ax.rows(); r++) if (ax.get(r, 0).equals(R(6394))) { int u = ax.get(r, 1).numerator().intValue(); for (int k = 0; k < 9; k++) A[u][k] = ax.get(r, 2 + k).numerator().intValue(); }
        int[][] bundles = {{0, 1, 2, 3, 4}, {0, 1, 2, 3, 4, 5}, {0, 1, 2, 3, 4, 5, 8}, {0, 1, 2, 3, 4, 5, 7}, {0, 1, 2, 3, 4, 8, 7}}; List<Step> st = steps(); boolean multiple = false, affUnique = false, bodyUnique = false, joint = false;
        for (int b = 0; b < bundles.length; b++) { int mask = 0, n = 0; for (int u = 0; u < 4; u++) { boolean ok = true; for (int k : bundles[b]) if (A[u][k] == 0) ok = false; if (ok) { mask |= 1 << u; n++; } }
            int diff = 0; for (int u = 0; u < 4; u++) for (int w = u + 1; w < 4; w++) if ((mask >> u & 1) == 1 && (mask >> w & 1) == 1) for (Step s : st) if (fold2(cov(s, u)) != fold2(cov(s, w))) { diff++; break; }
            t.row(6398, b, mask, n, diff); if (b == 1 && n >= 2 && diff > 0 && generic()[2] > 0) multiple = true; if (b == 2) affUnique = n == 1 && mask == 1; if (b == 3) bodyUnique = mask == 2; if (b == 4) joint = n == 0; }
        int dis = 0, strict = 0; for (Step s : st) { int a0 = fold2(s.C0), a1 = fold2(s.C1); if (a0 != a1) { dis++; if (a0 != 3 && a1 != 3) strict++; } }
        int[] g = generic(); t.row(6402, dis, strict, g[0], g[1], g[2], g[3]); Step w = step(W90, -1); t.row(16402, w.a, fold2(w.C0), fold2(w.C1), w.C0[0][0], w.C0[1][1], w.C1[0][0], w.C1[1][1]);
        RationalMatrix t4 = Session89Cascade.t4History89(Session89Local.EMPTY); for (int r = 0; r < t4.rows(); r++) if (t4.get(r, 0).equals(R(6238))) t.row(6403, t4.get(r, 1), t4.get(r, 2), t4.get(r, 5));
        t.row(6404, multiple ? 3 : 0, multiple ? 2 : 0, affUnique, bodyUnique, joint); return t.matrix(); }); }
    /** Frozen generic witness (coordinates in 0..30): U0 and U1 select opposite strict next folds. */
    static final long[][] W90 = {{24, 14, 2}, {20, 18, 20}, {10, 30, 7}, {12, 30, 9}};
    static final int GENERIC_N = 4000;
    /** Deterministic LCG sample of GENERIC_N tetrahedra with integer coordinates 0..30 (x -&gt; 1103515245 x + 12345 mod 2^31, seed 90, coordinate (x &gt;&gt; 16) mod 31). */
    static List<long[][]> lcgSample() { List<long[][]> o = new ArrayList<>(); long x = 90; for (int k = 0; k < GENERIC_N; k++) { long[][] S = new long[4][3]; for (int i = 0; i < 4; i++) for (int j = 0; j < 3; j++) { x = (1103515245L * x + 12345L) % (1L << 31); S[i][j] = (x >> 16) % 31; } o.add(S); } return o; }
    static Step step(long[][] S, int idx) { Rational[][] M = Session85Transition.simplexCov(S); Set<Integer> fr = Session89Cascade.argmin(Session89Cascade.diag(M)); if (fr.size() != 1) return null; int a = fr.iterator().next();
        if (Session85Transition.simplexCov(S).length != 3 || det3(S).signum() == 0) return null; Rational[] mu = meanOf(S); Law2 L1 = uniform2(shadow(S, a)); if (L1 == null) return null; Step s = new Step(); s.idx = idx; s.a = a; s.M = M;
        s.m0 = new Rational[2]; for (int x = 0, y = 0; x < 3; x++) if (x != a) s.m0[y++] = mu[x]; s.C0 = compress(M, a); s.m1 = L1.mean; s.C1 = L1.cov; return s; }
    static Rational det3(long[][] S) { long[][] u = new long[3][3]; for (int i = 0; i < 3; i++) for (int x = 0; x < 3; x++) u[i][x] = S[i + 1][x] - S[0][x];
        return R(u[0][0] * (u[1][1] * u[2][2] - u[1][2] * u[2][1]) - u[0][1] * (u[1][0] * u[2][2] - u[1][2] * u[2][0]) + u[0][2] * (u[1][0] * u[2][1] - u[1][1] * u[2][0])); }
    /** {#non-degenerate with unique first fold, #U0/U1 next folds differ, #differ with both strict, first strict witness index}. */
    static int[] generic() { List<long[][]> L = lcgSample(); int n = 0, d = 0, s = 0, w = -1; for (int i = 0; i < L.size(); i++) { Step st = step(L.get(i), i); if (st == null) continue; n++; int a0 = fold2(st.C0), a1 = fold2(st.C1); if (a0 != a1) { d++; if (a0 != 3 && a1 != 3) { s++; if (w < 0) w = i; } } } return new int[]{n, d, s, w}; }
    static Rational[][] cov(Step s, int u) { return u == 0 ? s.C0 : u == 1 ? s.C1 : u == 2 ? s.C2 : s.Ch; }
}
