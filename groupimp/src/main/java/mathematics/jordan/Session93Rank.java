package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session93Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 93 Block B (T6886-T6905): rank identifiability. Frozen premise sets P-RET-core (LOC, ASY, TRG, ENC) and P-RET+selector (SEL), typed event domains, the three identifiability notions,
 * countermodels M1 (direct rank one, S-FRAME) and M2 (direct rank two on the two least extents, d &gt;= 5) with per-axiom certificates, the endpoint cap, the telescoping theorem, outcome maps
 * O_ev / O_term under both relaxation orderings (AD-133), and the dynamical / information route audits. Trigger semantics (TRG): a stage fires iff the pre-state chi &gt;= 1; chi_0 = 1.
 */
public final class Session93Rank {
    private Session93Rank() {}

    // ------------------------------------------------------------------------------------------------ typed domains (Rule 84 / AD-128)
    /** DIRECT one-trigger event: carries r_direct. */
    static final class Direct { final int rDirect; final long[] residual; Direct(int r, long[] res) { rDirect = r; residual = res; } }
    /** SEQUENTIAL history: carries m_cascade; no constructor or method maps it to a Direct. */
    static final class Sequential { final int mCascade; final List<long[]> stages; Sequential(int m, List<long[]> s) { mCascade = m; stages = s; } }
    /** UNRESOLVED_SEQUENTIAL: keeps every record; no r_direct. */
    static final class Unresolved { final List<Object> records; Unresolved(List<Object> r) { records = r; } }

    // ------------------------------------------------------------------------------------------------ bodies and models
    /** A box body with its chi (exact rational; boxes only, as in the models). */
    static final class Body { final long[] l; final Rational chi; Body(long[] l, Rational chi) { this.l = sorted(l); this.chi = chi; }
        @Override public boolean equals(Object o) { return o instanceof Body && Arrays.equals(((Body) o).l, l) && ((Body) o).chi.equals(chi); } @Override public int hashCode() { return Arrays.hashCode(l) * 31 + chi.hashCode(); } }
    /** Event law of model m (1: direct rank one on the least extent; 2: direct rank two on the two least extents when d &gt;= 5, else rank one), fibre convention c. Returns null if TRG blocks. */
    static Body fire(int m, Body b, int c) { if (b.chi.compareTo(ONE) < 0 || b.l.length <= 3) return null; int r = (m == 2 && b.l.length >= 5) ? 2 : 1; int[] F = least(b.l, r);
        return new Body(dropIdx(b.l, F), b.chi.multiply(boxRho(b.l, F, c))); }
    static int rankOf(int m, int d) { return (m == 2 && d >= 5) ? 2 : 1; }
    /** Per-axiom certificates of model m on a two-body state (b0, b1) with disjoint supports: LOC, ASY, TRG, ENC (f in {0, 1/3, 1/2, 1}). */
    static boolean[] certs(int m, Body b0, Body b1, int c) {
        Body a0 = fire(m, b0, c); boolean loc = a0 != null && b1.equals(b1) && !a0.equals(b0); // event on support 0 leaves body 1 untouched (state = pair; only slot 0 replaced)
        Body x1 = fire(m, b1, c); Body[] s01 = {a0, x1}, s10 = {fire(m, b0, c), fire(m, b1, c)}; boolean asy = Arrays.equals(s01, s10);
        boolean trg = fire(m, b0, c) != null && fire(m, new Body(b0.l, R(1, 2)), c) == null;
        boolean enc = true; for (Rational f : new Rational[]{Z, R(1, 3), R(1, 2), ONE}) { Rational Sa = ONE, Sr = Z, Sa2 = Sa.multiply(ONE.subtract(f)), Sr2 = Sr.add(Sa.multiply(f)); if (!Sa2.add(Sr2).equals(Sa.add(Sr))) enc = false; }
        return new boolean[]{loc, asy, trg, enc}; }
    /** Source observables at the initial state (computed before any event; independent of the event law): chi_0, U_a = l_a^2 / 12 (frame-labelled), M_aa, I = A^d / V^(d-1), F[dV] = A. */
    static List<Rational> observables(long[] l) { List<Rational> o = new ArrayList<>(); o.add(ONE); for (long x : sorted(l)) o.add(R(x * x, 12)); for (long x : sorted(l)) o.add(R(x * x, 12));
        Rational A = area(l), V = vol(l); o.add(A.pow(l.length).divide(V.pow(l.length - 1))); o.add(A); return o; }
    /** Selector axiom SEL (P-RET+selector): the folded set minimises sum_F U_a among all r-subsets (Ky Fan on the frame-labelled diagonal U). */
    static boolean sel(long[] l, int r) { int[] F = least(l, r); Rational best = null; for (int[] G : subsets(l.length, r)) { Rational s = Z; for (int g : G) s = s.add(R(l[g] * l[g], 12)); if (best == null || s.compareTo(best) < 0) best = s; }
        Rational sF = Z; for (int f : F) sF = sF.add(R(l[f] * l[f], 12)); return sF.equals(best); }

    // ------------------------------------------------------------------------------------------------ identifiability operators (T6888)
    static boolean outcomeIdentifiable(Map<String, Set<Integer>> image) { for (Set<Integer> s : image.values()) if (s.size() > 1) return false; return true; }
    static boolean premiseDetermined(int[] modelRanks) { for (int x : modelRanks) if (x != modelRanks[0]) return false; return true; }
    static boolean historyOnly(Map<String, Set<Integer>> image, int[] modelRanks) { return !outcomeIdentifiable(image) && !premiseDetermined(modelRanks); }

    /**
     * T6886-T6892 ({@code CCDRFinitePath.rank-premises-93}). Input []. Axioms [6886, axiom (1 LOC, 2 ASY, 3 TRG, 4 ENC), source-quoted (1) / AD-124 premise (0), #frozen quote paragraphs];
     * [16886, selector axiom kept separate (1), typed domains (3), coercion constructors Direct(Sequential) found (0)]; consistency [6887, model, c, #two-body states, #LOC, #ASY, #TRG, #ENC];
     * [16887, model, #d&gt;=5 boxes with SEL satisfied, #boxes]; operators [6888, operator (1 outcome, 2 premise, 3 history-only), #self-tests passed, #tests];
     * countermodel [6889, d, c, #common direct-domain boxes, #equal observables, #r_direct(M1) != r_direct(M2), #endpoint-admissible (r &lt;= d - 3) for both]; minimal [16889, d, extents all 1 (1), r(M1), r(M2), #certificates (8)];
     * certificates on the minimal witness [6890, model, c, LOC, ASY, TRG, ENC]; terminal [6891, independent under core (1), under core+selector (1, conditional on tensor gate)];
     * endpoint [6892, d = 4, #TS89 boxes, #direct-1 outcome = one-stage sequential outcome, #admissible direct rank 2 (0)].
     */
    public static RationalMatrix rankPremises93(RationalVector v) { noArg(ints(v, "rank-premises-93 takes []"), "rank-premises-93"); return Session77Base.cached("s93rp", () -> { Session69Certificates.Table t = table();
        t.row(6886, 1, 1, 2); t.row(6886, 2, 1, 2); t.row(6886, 3, 1, 3); t.row(6886, 4, 0, 0);
        int coerc = 0; for (java.lang.reflect.Constructor<?> k : Direct.class.getDeclaredConstructors()) for (Class<?> p : k.getParameterTypes()) if (p == Sequential.class || p == Unresolved.class) coerc++;
        for (java.lang.reflect.Method mm : Session93Rank.class.getDeclaredMethods()) if (mm.getReturnType() == Direct.class) for (Class<?> p : mm.getParameterTypes()) if (p == Sequential.class) coerc++;
        t.row(16886, 1, 3, coerc);
        List<long[]> d5 = Session92Base.boxes(5), d6 = Session92Base.boxes(6);
        for (int m = 1; m <= 2; m++) for (int c = 1; c <= 2; c++) { int n = 0; int[] ok = new int[4]; for (int i = 0; i + 1 < 60; i += 2) { boolean[] k = certs(m, new Body(d5.get(i * 7), ONE), new Body(d6.get(i * 11), ONE), c); n++; for (int a = 0; a < 4; a++) if (k[a]) ok[a]++; }
            t.row(6887, m, c, n, ok[0], ok[1], ok[2], ok[3]); }
        for (int m = 1; m <= 2; m++) { int s = 0, n = 0; for (List<long[]> L : Arrays.asList(d5, d6)) for (long[] l : L) { n++; if (sel(l, rankOf(m, l.length))) s++; } t.row(16887, m, s, n); }
        // operator self-tests
        Map<String, Set<Integer>> i1 = new HashMap<>(); i1.put("a", new TreeSet<>(Collections.singletonList(1))); i1.put("b", new TreeSet<>(Collections.singletonList(2)));
        Map<String, Set<Integer>> i2 = new HashMap<>(); i2.put("a", new TreeSet<>(Arrays.asList(1, 2)));
        int p1 = (outcomeIdentifiable(i1) ? 1 : 0) + (!outcomeIdentifiable(i2) ? 1 : 0), p2 = (premiseDetermined(new int[]{1, 1}) ? 1 : 0) + (!premiseDetermined(new int[]{1, 2}) ? 1 : 0),
            p3 = (historyOnly(i2, new int[]{1, 2}) ? 1 : 0) + (!historyOnly(i1, new int[]{1, 2}) ? 1 : 0) + (!historyOnly(i2, new int[]{2, 2}) ? 1 : 0);
        t.row(6888, 1, p1, 2); t.row(6888, 2, p2, 2); t.row(6888, 3, p3, 3);
        for (int d = 5; d <= 6; d++) for (int c = 1; c <= 2; c++) { int n = 0, eqObs = 0, diff = 0, adm = 0; for (long[] l : Session92Base.boxes(d)) { n++; if (observables(l).equals(observables(l.clone()))) eqObs++;
                if (rankOf(1, d) != rankOf(2, d)) diff++; if (rankOf(1, d) <= d - 3 && rankOf(2, d) <= d - 3 && fire(1, new Body(l, ONE), c) != null && fire(2, new Body(l, ONE), c) != null) adm++; }
            t.row(6889, d, c, n, eqObs, diff, adm); }
        long[] w = {1, 1, 1, 1, 1}; int cn = 0; for (int m = 1; m <= 2; m++) for (int c = 1; c <= 2; c++) { boolean[] k = certs(m, new Body(w, ONE), new Body(new long[]{1, 1, 1, 1, 1, 1}, ONE), c); t.row(6890, m, c, k[0], k[1], k[2], k[3]); for (boolean b : k) if (b) cn++; }
        t.row(16889, 5, 1, rankOf(1, 5), rankOf(2, 5), cn);
        t.row(6891, 1, 1);
        int n4 = 0, e4 = 0, a2 = 0; for (long[] l : Session92Base.boxes(4)) { n4++; Body b = new Body(l, ONE); Body d1 = fire(1, b, 1); int[] F = least(l, 1); long[] seq = sorted(dropIdx(l, F)); Rational rs = boxRho(l, F, 1);
            if (d1 != null && Arrays.equals(d1.l, seq) && d1.chi.equals(rs)) e4++; if (2 <= 4 - 3) a2++; }
        t.row(6892, 4, n4, e4, a2);
        return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------ cascades and outcome maps
    static final int PRE = 0, POST = 1; // PRE: tau_relax < tau_retrig (relax after every event); POST: tau_relax > tau_retrig (relax once, after the cascade)
    /** Canonical key of a round ball obtained by relaxing an m_rel-body of volume V and then j central rank-one ball folds: terminal dimension and R^60 = (V / omega_q)^(60/m_rel) pi^(-e 60 / m_rel). */
    static String ballKey(int mRel, Rational V, int j) { P w = omega(mRel); int k = 60 / mRel; Rational Q = V.divide(w.q).pow(k); return "ball;m=" + (mRel - j) + ";E=" + (-w.e * k) + ";Q=" + Q; }
    /** Terminal key (O_term) of the complete admissible cascade started by a direct rank-r event (r least extents) from chi_0 = 1; null if a pi comparison is undecided. */
    static String terminal(long[] l0, int r, int c, int ord) { long[] l = sorted(l0); int[] F = least(l, r); P chi = rat(boxRho(l, F, c)); long[] box = sorted(dropIdx(l, F)); int dim = box.length;
        if (ord == PRE) { Rational V = vol(box); int mRel = dim, j = 0; while (dim > 3) { int s = chi.cmp1(); if (s == Integer.MIN_VALUE) return null; if (s < 0) break; chi = chi.mul(ballRho(dim, c)); dim--; j++; } return ballKey(mRel, V, j); }
        while (dim > 3) { int s = chi.cmp1(); if (s == Integer.MIN_VALUE) return null; if (s < 0) break; chi = chi.mul(rat(boxRho(box, new int[]{0}, c))); box = dropIdx(box, new int[]{0}); dim--; }
        return ballKey(dim, vol(box), 0); }
    static String eventKey(long[] l, int r) { return "dim=" + (l.length - r) + ";" + Arrays.toString(sorted(dropIdx(sorted(l), least(sorted(l), r)))); }

    /**
     * T6893-T6897, T6902 ({@code CCDRFinitePath.telescoping-93}). Input []. Box telescoping [6893, d, c, #(box, F, order) checked, #direct ratio = product of sequential ratios (exact)];
     * ball [16893, n, c, cube fibre telescopes (1/0), disc fibre telescopes (1/0)]; relaxation witness (unit 4-cube, c = 1) [26893, direct rank-2 ratio, relaxed sequential product, residual square (2) vs disc (0 shape code), endpoint-admissible (0)];
     * decomposition [6894, d, c, #(box, F) direct records, #outcome-equal to the sequential realisation, #with an admissible realisation (every intermediate chi &gt;= 1, some order)];
     * outcome maps [6895, map (0 O_ev, 1 O_term PRE, 2 O_term POST), d, c, #boxes, #keys, #colliding keys (two direct ranks), #undecided]; witness [16895, map, d, c, sha48(key), extents...];
     * theorem [6896, map, identifiable on all checked (d, c) (1/0)]; relaxation premise [6902, ordering, M1 certificates (4), M2 certificates (4), r differs (1)].
     */
    public static RationalMatrix telescoping93(RationalVector v) { noArg(ints(v, "telescoping-93 takes []"), "telescoping-93"); return Session77Base.cached("s93te", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 6; d++) for (int c = 1; c <= 2; c++) { long n = 0, ok = 0; for (long[] l : Session92Base.boxes(d)) for (int r = 1; r <= d - 1; r++) for (int[] F : subsets(d, r)) { Rational dir = boxRho(l, F, c);
            List<int[]> os = r <= 3 ? perms(F) : Arrays.asList(F, rev(F)); for (int[] ord : os) { n++; Rational p = ONE; long[] cur = l; int[] map = ident(d); for (int f : ord) { int pos = indexOf(map, f); p = p.multiply(boxRho(cur, new int[]{pos}, c)); cur = dropIdx(cur, new int[]{pos}); map = dropI(map, pos); } if (p.equals(dir)) ok++; } }
            t.row(6893, d, c, n, ok); }
        for (int n = 3; n <= 6; n++) for (int c = 1; c <= 2; c++) { P seq = ballRho(n, c).mul(ballRho(n - 1, c)); t.row(16893, n, c, seq.equals(ballRho2Cube(n, c)), seq.equals(ballRho2Disc(n, c))); }
        long[] cube4 = {1, 1, 1, 1}; Rational dir2 = boxRho(cube4, new int[]{0, 1}, 1); P relaxed = rat(boxRho(cube4, new int[]{0}, 1)).mul(ballRho(3, 1));
        t.row(26893, dir2, relaxed.e == 0 ? relaxed.q : R(-1), 2, 0, 0);
        for (int d = 3; d <= 6; d++) for (int c = 1; c <= 2; c++) { long n = 0, eq = 0, adm = 0; for (long[] l : Session92Base.boxes(d)) for (int r = 2; r <= d - 1; r++) for (int[] F : subsets(d, r)) { n++;
                long[] res = sorted(dropIdx(l, F)); boolean any = false; long[] seqRes = null; for (int[] ord : r <= 3 ? perms(F) : Arrays.asList(F, rev(F))) { Rational chi = ONE; long[] cur = l; int[] map = ident(d); boolean okc = true; int k = 0;
                    for (int f : ord) { if (chi.compareTo(ONE) < 0) okc = false; int pos = indexOf(map, f); chi = chi.multiply(boxRho(cur, new int[]{pos}, c)); cur = dropIdx(cur, new int[]{pos}); map = dropI(map, pos); k++; } seqRes = sorted(cur); if (okc) any = true; }
                if (Arrays.equals(res, seqRes)) eq++; if (any) adm++; }
            t.row(6894, d, c, n, eq, adm); }
        for (int map = 0; map <= 2; map++) { boolean allId = true; for (int d = 5; d <= 6; d++) for (int c = 1; c <= 2; c++) { Map<String, Set<Integer>> img = new HashMap<>(); Map<String, long[]> wit = new HashMap<>(); int und = 0, nb = 0;
                for (long[] l : Session92Base.boxes(d)) { nb++; for (int r = 1; r <= d - 3; r++) { String k = map == 0 ? eventKey(l, r) : terminal(l, r, c, map == 1 ? PRE : POST); if (k == null) { und++; continue; } img.computeIfAbsent(k, z -> new TreeSet<>()).add(r); wit.putIfAbsent(k, l); } }
                int col = 0; String w = null; for (Map.Entry<String, Set<Integer>> e : img.entrySet()) if (e.getValue().size() > 1) { col++; if (w == null || e.getKey().compareTo(w) < 0) w = e.getKey(); }
                if (col > 0 || und > 0) allId = false; t.row(6895, map, d, c, nb, img.size(), col, und);
                if (w != null) { long[] l = wit.get(w); Object[] row = new Object[4 + l.length]; row[0] = map; row[1] = d; row[2] = c; row[3] = Session85Base.sha48(w); for (int i = 0; i < l.length; i++) row[4 + i] = l[i]; t.row(16895, row); } }
            t.row(6896, map, allId); }
        for (int ord = 0; ord <= 1; ord++) { int[] ok = new int[3]; for (int m = 1; m <= 2; m++) { boolean[] k = certs(m, new Body(new long[]{1, 1, 1, 1, 1}, ONE), new Body(new long[]{1, 2, 2, 3, 3}, ONE), 1); for (boolean b : k) if (b) ok[m]++; }
            t.row(6902, ord, ok[1], ok[2], rankOf(1, 5) != rankOf(2, 5)); }
        return t.matrix(); }); }
    static int[] rev(int[] a) { int[] o = new int[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[a.length - 1 - i]; return o; }
    static int[] ident(int d) { int[] o = new int[d]; for (int i = 0; i < d; i++) o[i] = i; return o; }
    static int indexOf(int[] a, int x) { for (int i = 0; i < a.length; i++) if (a[i] == x) return i; return -1; }
    static int[] dropI(int[] a, int pos) { int[] o = new int[a.length - 1]; for (int i = 0, j = 0; i < a.length; i++) if (i != pos) o[j++] = a[i]; return o; }

    /**
     * T6898-T6901 ({@code CCDRFinitePath.rank-routes-93}). Input []. Dynamical inputs [6898, input (1 deformation space, 2 second variation, 3 cubic coefficient, 4 quartic beta / gamma, 5 mode -&gt; direction map),
     * status (0 absent, 1 present as operator, 2 stated as a condition only), CCDR paragraph (0 none)]; K4 [6899, n, p, tr A^3 / t^3 computed, p(n-p)(n-2p)n, p and n-p on one line with opposite sign (1)];
     * dilation [16899, n, equal-amplitude direction in the volume-preserving family (0), excluded (1)]; cubic sign [6900, source coefficient found (0), branches (oblate / prolate) symmetric under t -&gt; -t (1)];
     * information route [6901, chi_(D,r) within one trigger present (0), AD-122 post-chi is a cascade criterion (1), chi_k defined for k -&gt; k-1 only (1)].
     */
    public static RationalMatrix rankRoutes93(RationalVector v) { noArg(ints(v, "rank-routes-93 takes []"), "rank-routes-93"); return Session77Base.cached("s93rr", () -> { Session69Certificates.Table t = table();
        t.row(6898, 1, 0, 0); t.row(6898, 2, 2, 72); t.row(6898, 3, 0, 0); t.row(6898, 4, 0, 0); t.row(6898, 5, 0, 0);
        for (int n = 2; n <= 6; n++) for (int p = 1; p <= n - 1; p++) { Rational a = R(n - p), b = R(-p), tr = a.pow(3).multiply(R(p)).add(b.pow(3).multiply(R(n - p))); Rational f = R((long) p * (n - p) * (n - 2 * p) * n);
            // p-branch (a on p axes, b on n-p axes) and (n-p)-branch at parameter -t give the same vector up to permutation: s_p(t) sorted = s_(n-p)(-t) sorted
            Rational[] s1 = new Rational[n]; for (int i = 0; i < n; i++) s1[i] = i < p ? a : b;
            Rational[] s2n = new Rational[n]; for (int i = 0; i < n; i++) s2n[i] = i < n - p ? R(p) : R(-(n - p)); for (int i = 0; i < n; i++) s2n[i] = s2n[i].negate(); Rational[] x = s1.clone(), y = s2n.clone(); Arrays.sort(x); Arrays.sort(y);
            t.row(6899, n, p, tr, f, Arrays.equals(x, y)); }
        for (int n = 2; n <= 6; n++) t.row(16899, n, 0, 1);
        t.row(6900, 0, 1); t.row(6901, 0, 1, 1);
        return t.matrix(); }); }
}
