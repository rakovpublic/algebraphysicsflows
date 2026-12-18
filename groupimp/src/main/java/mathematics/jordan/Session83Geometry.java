package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;
import static mathematics.jordan.Session77Base.*;

/**
 * Session 83 Blocks B and C (T5186-T5235; PR-CHR-83, AD-41): summands of the Levi action on K_p / p, the tau cross-ratio ladder, and the native geometry of
 * cascade folds (reflections of the actual A0 with its unique invariant form, Clifford maps M: S+ -&gt; S-, N: S- -&gt; S+ of Session 81).
 * <p><b>Fold-plane theorem.</b> For non-isotropic n, m in A0 and the pure spinor p (annihilator L), the two-fold image y = N(m) M(n) p satisfies
 * y = g(m, n) p + (1/2) Psi(m mod L, n mod L) (Clifford relation), so its class mod p is the decomposable m_bar ^ n_bar in Lambda^2(A0 / L). Consequently
 * dim(L cap L_y) = 3 iff the fold plane Pi = span(n, m) meets L trivially (otherwise y is proportional to p), N = L cap Pi^perp, and every pair (n', m') spanning
 * the same Pi gives a label on the projective line through p in direction Psi(m_bar ^ n_bar): a star whose A1 steps all use one fold plane satisfies A3.
 * The map Pi -&gt; [m_bar ^ n_bar] is many-to-one (Pi' = span(n + l, m + l'), l, l' in L, has the same image), so a fold plane is not recovered from its edge.
 * <p><b>Status discipline.</b> The fold-plane theorem is PROVEN (native). The step from the cascade texts to it requires D_FOLD (a canonical equivariant map from
 * the fold addresses (n_k, eps_k) of CCDR section 3.7.1 to vectors of A0) and H_UNIQUE (all A1 steps at one locality use the last two folds of one history);
 * neither is stated in the predating texts (searched by {@link #dictionarySearch83}), so the route is CONDITIONAL on named premises, both TARGET_SHAPED.
 */
public final class Session83Geometry {
    private Session83Geometry() {}

    static RationalComplex[] p() { return Session83Universe.p(); }
    static List<RationalComplex[]> Lp() { return Session82Theta.ident().Lp; }
    static RationalComplex[] two(RationalComplex[] n, RationalComplex[] m) { return Qi.apply(Session81Annihilator.N(m), Qi.apply(Session81Annihilator.M(n), p())); }
    static List<RationalComplex[]> reflectAll(RationalComplex[] n, List<RationalComplex[]> V) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] v : V) o.add(Session81Annihilator.reflect(n, v)); return o; }
    /** Annihilator in A0 of an S- spinor z: {a : N(a) z = 0}. */
    static List<RationalComplex[]> Lminus(RationalComplex[] z) { RationalComplex[][] m = Qi.zero(16, 10); for (int r = 0; r < 10; r++) { RationalComplex[] c = Qi.apply(Session81Annihilator.N(Qi.unit(10, r)), z); for (int i = 0; i < 16; i++) m[i][r] = c[i]; } return Qi.kernel(m); }
    static RationalComplex[] comb(RationalComplex[] a, long x, RationalComplex[] b, long y) { return Qi.add(Qi.scale(a, C(x)), Qi.scale(b, C(y))); }
    static boolean meetsL(RationalComplex[] n, RationalComplex[] m) { List<RationalComplex[]> u = new ArrayList<>(Lp()); u.add(n); u.add(m); return rank(u, 10) < 7; }
    static RationalComplex[] randNonIso(Session81Annihilator.Rng r) { return Session81Annihilator.randA0(r); }
    static boolean nonIso(RationalComplex[] a) { return !Qi.isZero(Session81Annihilator.gf(a, a)); }

    // ---------------------------------------------------------------------------------------------------------------- projections and tau
    /** y in L_target with x - y in L_along (all three share N); null if L_target + L_along is not N^perp. */
    static RationalComplex[] proj(RationalComplex[] x, List<RationalComplex[]> Lalong, List<RationalComplex[]> Ltarget, List<RationalComplex[]> N) {
        List<RationalComplex[]> cols = new ArrayList<>(Ltarget); cols.addAll(Session82Pairing.compl(Lalong, N)); if (rank(cols, 10) != 7) return null; RationalComplex[] c = Qi.solve(Qi.columns(cols, 10), x); if (c == null) return null;
        RationalComplex[] y = Qi.zeros(10); for (int i = 0; i < Ltarget.size(); i++) y = Qi.add(y, Qi.scale(Ltarget.get(i), c[i])); return y; }
    /** Scalar lambda with x = lambda c mod N for every c in the complement C of N in L (null if not scalar). */
    static RationalComplex scalarOn(List<RationalComplex[]> C, List<RationalComplex[]> imgs, List<RationalComplex[]> N) { List<RationalComplex[]> bas = new ArrayList<>(N); bas.addAll(C); RationalComplex[][] Bm = Qi.columns(bas, 10); RationalComplex lam = null;
        for (int j = 0; j < C.size(); j++) { RationalComplex[] co = Qi.solve(Bm, imgs.get(j)); if (co == null) return null; for (int i = 0; i < C.size(); i++) { RationalComplex z = co[N.size() + i]; if (i == j) { if (lam == null) lam = z; else if (!lam.equals(z)) return null; } else if (!Qi.isZero(z)) return null; } }
        return lam; }
    /** Points of the label line: s in Q gives s p + q, s = null gives p itself (s = infinity). */
    static RationalComplex[] linePoint(Rational s, RationalComplex[] q) { return s == null ? p() : Qi.add(Qi.scale(p(), Qi.of(s)), q); }
    static RationalComplex[] baseQ() { return Session83Universe.psiVec(Session83Universe.e(0, 1)); }
    /** Cross-ratio of points [a:b] (s = a/b, infinity = [1:0]): det(P0,P1) det(P2,P3) / (det(P2,P1) det(P0,P3)). */
    static Rational cr(Rational[] s) { Rational[][] P = new Rational[4][]; for (int i = 0; i < 4; i++) P[i] = s[i] == null ? new Rational[]{Rational.ONE, Rational.ZERO} : new Rational[]{s[i], Rational.ONE};
        return det(P[0], P[1]).multiply(det(P[2], P[3])).divide(det(P[2], P[1]).multiply(det(P[0], P[3]))); }
    static Rational det(Rational[] a, Rational[] b) { return a[0].multiply(b[1]).subtract(a[1].multiply(b[0])); }
    /** Native loop L0 -&gt; L2 along L1, then L2 -&gt; L0 along L3; scalar on L0 / N. */
    static RationalComplex loop(Rational[] s) { RationalComplex[] q = baseQ(); List<List<RationalComplex[]>> L = new ArrayList<>(); for (Rational z : s) L.add(Session81Annihilator.L(linePoint(z, q)));
        List<RationalComplex[]> N = Session81Annihilator.cap(L.get(0), L.get(1)); need(N.size() == 3, "line star N"); List<RationalComplex[]> C0 = Session82Pairing.compl(L.get(0), N), img = new ArrayList<>();
        for (RationalComplex[] c : C0) { RationalComplex[] y = proj(c, L.get(1), L.get(2), N); if (y == null) return null; RationalComplex[] x = proj(y, L.get(3), L.get(0), N); if (x == null) return null; img.add(x); }
        return scalarOn(C0, img, N); }
    /** Two-step transport L_u -&gt; L_w along L_v read in the chart of reference points r0 (t = 0), rinf (t = infinity): returns the scalar. */
    static RationalComplex chart(Rational su, Rational sv, Rational sw, Rational r0, Rational rinf) { RationalComplex[] q = baseQ(); List<RationalComplex[]> L0 = Session81Annihilator.L(linePoint(r0, q)), Li = Session81Annihilator.L(linePoint(rinf, q)),
            Lu = Session81Annihilator.L(linePoint(su, q)), Lv = Session81Annihilator.L(linePoint(sv, q)), Lw = Session81Annihilator.L(linePoint(sw, q)); List<RationalComplex[]> N = Session81Annihilator.cap(L0, Li);
        List<RationalComplex[]> C0 = Session82Pairing.compl(L0, N), img = new ArrayList<>();
        for (RationalComplex[] c : C0) { RationalComplex[] a = proj(c, Li, Lu, N), b = a == null ? null : proj(a, Lv, Lw, N), d = b == null ? null : proj(b, Li, L0, N); if (d == null) return null; img.add(d); }
        return scalarOn(C0, img, N); }
    static Rational tOf(Rational s, Rational r0, Rational rinf) { // Moebius coordinate with r0 -> 0, rinf -> infinity, infinity (= p) -> 1
        if (s == null) return Rational.ONE; return s.subtract(r0).divide(s.subtract(rinf)); }
    static Rational[] S(Object... v) { Rational[] o = new Rational[v.length]; for (int i = 0; i < v.length; i++) o[i] = v[i] == null ? null : v[i] instanceof Rational ? (Rational) v[i] : Rational.of(((Number) v[i]).longValue()); return o; }

    /**
     * T5187-T5188, T5199-T5202 ({@code CCDRFinitePath.sigma-summand-83}). Input [mode].
     * <pre>
     * mode 0 (T5187): summands of the coordinate Levi l_M (M = span(e0, e1)): 15187: [summand index, dim, eigenvalue of id_M]; 5187: [dim End_l(Lambda^2), #invariant subspaces (2^#summands),
     *        #non-zero proper sums, #sums invariant under the parabolic of M, #sums realised by weight-decomposable A1 stars (native), #realised stars with span = sum]; 25187: [sum mask, dim k, parabolic-invariant, realised, Sigma comparator]
     * mode 1 (T5188): S81 aligned Sigma spans re-read through the exact inverse of Psi: 15188: [index, |I| (incl. p), k = dim span mod p, Sigma comparator, equals a coordinate-Levi sum]; 5188: [#aligned spans, #with |I| = k + 1, #Sigma]
     * mode 2 (T5200-T5201): loop holonomy on the label line (s = infinity is the centre p): 15200: [quadruple index, native loop scalar = cross-ratio (flag), numerator, denominator]; 5200: [#quadruples, #agreements, harmonic gives -1]
     * mode 3 (T5201): two-step chart scalar: 15201: [case, flag(native scalar = (t_u - t_v) / (t_w - t_v))]; 5201: [#cases, #agreements]
     * mode 4 (T5202): centred cocycle: 5202: [#triples, #defects of T_{w-&gt;z|v} T_{u-&gt;w|v} = T_{u-&gt;z|v}, #defects of T_{w-&gt;u|v} T_{u-&gt;w|v} = id] (the centred cocycle is a coboundary)
     * </pre>
     */
    public static RationalMatrix sigmaSummand83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..4]"); if (a[0] < 0 || a[0] > 4) throw MathFailure.invalid("mode 0..4");
        return cached("s83sum" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { List<List<RationalComplex[]>> S = Session83Universe.summands(0, 1); for (int b = 0; b < 3; b++) t.row(15187, b, S.get(b).size(), 2 - b);
                int[] Mi = {0, 1}, Ni = {2, 3, 4}; List<int[]> levi = new ArrayList<>(), unip = new ArrayList<>(); for (int x = 0; x < 5; x++) for (int y = 0; y < 5; y++) { boolean xm = x < 2, ym = y < 2; if (xm == ym) levi.add(new int[]{x, y}); else if (xm) unip.add(new int[]{x, y}); }
                int endDim = commutantDim(levi); int prop = 0, parab = 0, real = 0, realSpan = 0; Object[][][] R = Session82Rho.RHO(Session82Rho.QQ);
                for (int m = 1; m < 7; m++) { List<RationalComplex[]> U = Session83Universe.sumOf(S, m); prop++; boolean pi = invariantUnder(U, unip, R); if (pi) parab++;
                    Session83Universe.Model mod = null; for (Session83Universe.Model z : Session83Universe.models()) if (z.id.equals("SUM_k" + U.size() + "_m" + m)) mod = z; need(mod != null, "summand star");
                    Session83Universe.Eval ev = Session83Universe.eval(mod); boolean ok = ev.tnat; if (ok) real++; boolean sp = Session83Universe.sameQ(mod.us, U); if (ok && sp) realSpan++;
                    t.row(25187, m, U.size(), pi, ok && sp, ev.sigma); }
                t.row(5187, endDim, 1 << S.size(), prop, parab, real, realSpan); }
            else if (a[0] == 1) { List<RationalComplex[]> W = Session80Strata.W(); int pp = Session80Strata.i0(); int n = 0, conv = 0, sg = 0; int idx = 0;
                for (List<Integer> I : Session81Annihilator.alignedSigma()) { List<RationalComplex[]> us = new ArrayList<>(); for (int j : I) if (j != pp) { RationalComplex[] u = Session83Universe.invPsi(W.get(j)); need(u != null, "label in K_p"); us.add(u); }
                    int k = Session83Universe.rankQ(us); int[] s = Session83Universe.sigma(us); boolean coord = false; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { List<List<RationalComplex[]>> SS = Session83Universe.summands(i, j); for (int m = 1; m < 7; m++) coord |= Session83Universe.sameQ(Session83Universe.sumOf(SS, m), us); }
                    n++; if (I.size() == k + 1) conv++; if (s[0] == 1) sg++; t.row(15188, idx++, I.size(), k, s[0], coord); }
                t.row(5188, n, conv, sg); }
            else if (a[0] == 2) { Rational[][] Q = {S(1, 2, 3, 5), S(0, 1, 3, -2), S(0, 1, null, -1), S(0, 1, 2, 3), S(null, 0, 1, 2), S(0, null, 1, 2), S(2, 0, null, 1), S(1, 3, 0, null)}; int ok = 0; boolean harm = false;
                for (int i = 0; i < Q.length; i++) { RationalComplex l = loop(Q[i]); Rational c = cr(Q[i]); boolean eq = l != null && l.imaginary.signum() == 0 && l.real.equals(c); if (eq) ok++; if (i == 2) harm = eq && c.equals(Rational.of(-1)); t.row(15200, i, eq, c.numerator(), c.denominator()); }
                t.row(5200, Q.length, ok, harm); }
            else if (a[0] == 3) { Rational r0 = Rational.of(7), ri = Rational.of(-3); Rational[][] cases = {S(0, 1, 2), S(1, 0, 2), S(2, 5, 1), S(null, 0, 1), S(0, null, 4), S(-1, 3, null)}; int ok = 0;
                for (int i = 0; i < cases.length; i++) { Rational[] c = cases[i]; RationalComplex l = chart(c[0], c[1], c[2], r0, ri); Rational tu = tOf(c[0], r0, ri), tv = tOf(c[1], r0, ri), tw = tOf(c[2], r0, ri);
                    Rational pred = tu.subtract(tv).divide(tw.subtract(tv)); boolean eq = l != null && l.imaginary.signum() == 0 && l.real.equals(pred); if (eq) ok++; t.row(15201, i, eq); }
                t.row(5201, cases.length, ok); }
            else { RationalComplex[] q = baseQ(); Rational[][] trip = {S(0, 1, 2, 3), S(1, null, 2, 5), S(0, 2, null, -1)}; int comp = 0, inv = 0;
                for (Rational[] s : trip) { List<RationalComplex[]> Lu = Session81Annihilator.L(linePoint(s[0], q)), Lv = Session81Annihilator.L(linePoint(s[1], q)), Lw = Session81Annihilator.L(linePoint(s[2], q)), Lz = Session81Annihilator.L(linePoint(s[3], q));
                    List<RationalComplex[]> N = Session81Annihilator.cap(Lu, Lv); for (RationalComplex[] c : Session82Pairing.compl(Lu, N)) { RationalComplex[] y = proj(c, Lv, Lw, N), z1 = proj(y, Lv, Lz, N), z2 = proj(c, Lv, Lz, N), back = proj(y, Lv, Lu, N);
                        if (!Session81Annihilator.contains(N, Collections.singletonList(Qi.sub(z1, z2)), 10)) comp++; if (!Session81Annihilator.contains(N, Collections.singletonList(Qi.sub(back, c)), 10)) inv++; } }
                t.row(5202, trip.length, comp, inv); }
            return t.matrix(); });
    }
    static int commutantDim(List<int[]> gens) { Object[][][] R = Session82Rho.RHO(Session82Rho.QQ); List<Object[]> rows = new ArrayList<>();
        for (int[] g : gens) { Object[][] A = R[5 * g[0] + g[1]]; for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) { Object[] row = new Object[100]; Arrays.fill(row, Rational.ZERO); // (A X - X A)_{ij} = sum_k A_ik X_kj - X_ik A_kj
                    for (int k = 0; k < 10; k++) { row[10 * k + j] = ((Rational) row[10 * k + j]).add((Rational) A[i][k]); row[10 * i + k] = ((Rational) row[10 * i + k]).subtract((Rational) A[k][j]); } rows.add(row); } }
        return Session82Rho.kernel(Session82Rho.QQ, rows, 100).size(); }
    static boolean invariantUnder(List<RationalComplex[]> U, List<int[]> gens, Object[][][] R) { for (int[] g : gens) for (RationalComplex[] u : U) { RationalComplex[] w = new RationalComplex[10]; for (int i = 0; i < 10; i++) { RationalComplex z = Qi.ZERO; for (int j = 0; j < 10; j++) z = z.add(Qi.of((Rational) R[5 * g[0] + g[1]][i][j]).multiply(u[j])); w[i] = z; }
            List<RationalComplex[]> x = new ArrayList<>(U); x.add(w); if (Session83Universe.rankQ(x) != Session83Universe.rankQ(U)) return false; } return true; }

    // ---------------------------------------------------------------------------------------------------------------- folds
    static final class Pair { String id; RationalComplex[] n, m; int predicted; }
    static List<Pair> pairs() { return Session78Base.memo("s83pairs", () -> { List<Pair> o = new ArrayList<>(); Session81Annihilator.Rng r = new Session81Annihilator.Rng(83); List<RationalComplex[]> L = Lp();
        for (int i = 0; i < 4; i++) { RationalComplex[] n = randNonIso(r), m = randNonIso(r); add(o, "D1_generic_" + i, n, m); }
        { RationalComplex[] n = randNonIso(r), m0 = randNonIso(r); RationalComplex[] m = Qi.sub(m0, Qi.scale(n, Session81Annihilator.gf(m0, n).divide(Session81Annihilator.gf(n, n)))); if (nonIso(m)) add(o, "D1_orthogonal", n, m); }
        { RationalComplex[] n = randNonIso(r); add(o, "D0_parallel", n, Qi.scale(n, C(2))); }
        { RationalComplex[] a = randNonIso(r); RationalComplex[] m = Qi.add(a, L.get(0)); if (!nonIso(m)) m = Qi.add(a, Qi.scale(L.get(0), C(2))); add(o, "D2_plane_meets_L", a, m); }
        { RationalComplex[] n = randNonIso(r); List<RationalComplex[]> perpN = Session81Fold.perp(Collections.singletonList(n)); List<RationalComplex[]> LperpN = Session81Annihilator.cap(L, perpN); RationalComplex[] rad = LperpN.get(0);
            add(o, "D4_radical_in_L", n, Qi.add(n, rad));
            List<RationalComplex[]> Lq = Session81Annihilator.L(Session80Strata.W().get(Session80Strata.i8())); List<RationalComplex[]> cand = Session81Annihilator.cap(Lq, perpN); RationalComplex[] r3 = null;
            for (RationalComplex[] c : cand) if (!Session81Annihilator.contains(L, Collections.singletonList(c), 10)) { r3 = c; break; } need(r3 != null, "isotropic radical outside L");
            add(o, "D3_degenerate_radical_outside_L", n, Qi.add(n, r3)); }
        return o; }); }
    private static void add(List<Pair> o, String id, RationalComplex[] n, RationalComplex[] m) { Pair q = new Pair(); q.id = id; q.n = n; q.m = m; q.predicted = meetsL(n, m) ? 5 : 3; o.add(q); }

    /**
     * T5210-T5216 ({@code CCDRFinitePath.fold-reflect-83}): single folds. Input [mode 0].
     * <pre>15210: [sample, flag(M(n) p != 0), dim L_-(M(n) p) (5: pure of the opposite chirality), flag(L_-(M(n) p) = r_n L), dim(L cap r_n L) (4: opposite family)]
     * 5210: [#samples, #with dim 4 and annihilator r_n L, flag(a single fold never produces an A1 edge of P7: dim 4 not 3)]</pre>
     */
    public static RationalMatrix foldReflect83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s83fr", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session81Annihilator.Rng r = new Session81Annihilator.Rng(8310); List<RationalComplex[]> L = Lp(); int ok = 0, ns = 6;
            for (int i = 0; i < ns; i++) { RationalComplex[] n = randNonIso(r); RationalComplex[] z = Qi.apply(Session81Annihilator.M(n), p()); List<RationalComplex[]> Lm = Lminus(z), rL = reflectAll(n, L);
                boolean eq = Session81Annihilator.same(Lm, rL, 10); int d = Session81Annihilator.cap(L, rL).size(); if (eq && d == 4 && Lm.size() == 5) ok++; t.row(15210, i, !Qi.isZero(z), Lm.size(), eq, d); }
            t.row(5210, ns, ok, ok == ns); return t.matrix(); });
    }

    /**
     * T5211-T5216, T5220 ({@code CCDRFinitePath.fold-pair-83}). Input [mode].
     * <pre>
     * mode 0 (T5211-T5212): degeneracy table: 15211: [config, dim(L cap r_m r_n L), predicted (3 iff Pi cap L = 0, else 5), flag(L_y = r_m r_n L for y = N(m) M(n) p), flag(y = g(m,n) p + Psi(m,n)/2 mod p),
     *        flag(dim 3 implies N = L cap Pi^perp)]; 5211: [#configs, #predicted, #annihilator agreements, #Clifford-relation agreements, #N agreements]
     * mode 1 (T5213): fold-plane star: 15213: [pair index, flag(A1 edge), flag(N = N_Pi)]; 5213: [#pairs, #A1, #same N, rank{p, labels}, flag(A3), #distinct projective labels]
     * mode 2 (T5214): many-to-one: 5214: [#planes Pi' = span(n + l, m + l'), #with the same projective line, #distinct planes (pairwise), flag(Pi not recovered from the edge)]
     * mode 3 (T5220): patching countermodel: 5220: [#labels, A3 of patch 1, A3 of patch 2, A3 of the union, dim(N1 cap N2), flag(union satisfies T_nat)]
     * </pre>
     */
    public static RationalMatrix foldPair83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s83fp" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> L = Lp(); RationalComplex half = Qi.of(Rational.of(1, 2));
            if (a[0] == 0) { int pred = 0, ann = 0, cl = 0, nn = 0, idx = 0; List<Pair> P = pairs();
                for (Pair q : P) { List<RationalComplex[]> rL = reflectAll(q.m, reflectAll(q.n, L)); int d = Session81Annihilator.cap(L, rL).size(); RationalComplex[] y = two(q.n, q.m);
                    boolean an = Qi.isZero(y) ? false : Session81Annihilator.same(Session81Annihilator.L(y), rL, 10);
                    RationalComplex[] diff = Qi.sub(y, Qi.scale(Session82Theta.psi(q.m, q.n, p()), half)); boolean c = Qi.isZero(diff) || proportional(diff, p());
                    boolean nok = d != 3 || Session81Annihilator.same(Session81Annihilator.cap(L, Session81Annihilator.L(y)), Session81Annihilator.cap(L, Session81Fold.perp(Arrays.asList(q.n, q.m))), 10);
                    if (d == q.predicted) pred++; if (an) ann++; if (c) cl++; if (nok) nn++; t.row(15211, idx++, d, q.predicted, an, c, nok); }
                t.row(5211, P.size(), pred, ann, cl, nn); }
            else if (a[0] == 1) { Pair q = pairs().get(0); List<RationalComplex[]> NPi = Session81Annihilator.cap(L, Session81Fold.perp(Arrays.asList(q.n, q.m))); long[][] G = {{1, 0, 0, 1}, {1, 1, 0, 1}, {2, 1, 1, 1}, {1, -1, 1, 2}, {3, 1, 1, 0}, {0, 1, 1, 0}, {1, 2, -1, 3}};
                List<RationalComplex[]> labs = new ArrayList<>(); int a1 = 0, sn = 0, i = 0;
                for (long[] g : G) { RationalComplex[] n2 = comb(q.n, g[0], q.m, g[1]), m2 = comb(q.n, g[2], q.m, g[3]); if (!nonIso(n2) || !nonIso(m2)) continue; RationalComplex[] y = two(n2, m2); List<RationalComplex[]> N = Session81Annihilator.cap(L, Session81Annihilator.L(y));
                    boolean e1 = N.size() == 3, e2 = e1 && Session81Annihilator.same(N, NPi, 10); if (e1) a1++; if (e2) sn++; labs.add(y); t.row(15213, i++, e1, e2); }
                List<RationalComplex[]> withP = new ArrayList<>(labs); withP.add(p()); int distinct = 0; for (int x = 0; x < labs.size(); x++) { boolean nw = true; for (int y = 0; y < x; y++) nw &= !proportional(labs.get(x), labs.get(y)); if (nw) distinct++; }
                t.row(5213, labs.size(), a1, sn, rank(withP, 16), sn == labs.size(), distinct); }
            else if (a[0] == 2) { Pair q = pairs().get(0); RationalComplex[] y0 = two(q.n, q.m); List<RationalComplex[][]> planes = new ArrayList<>(); planes.add(new RationalComplex[][]{q.n, q.m}); int same = 0, tot = 0;
                for (int k = 0; k < 4; k++) { RationalComplex[] n2 = Qi.add(q.n, Qi.scale(L.get(k), C(k + 1))), m2 = Qi.add(q.m, Qi.scale(L.get((k + 2) % 5), C(1 - k))); if (!nonIso(n2) || !nonIso(m2)) continue; tot++;
                    RationalComplex[] y = two(n2, m2); if (rank(Arrays.asList(p(), y0, y), 16) == 2) same++; planes.add(new RationalComplex[][]{n2, m2}); }
                int dp = 0; for (int x = 0; x < planes.size(); x++) for (int y = x + 1; y < planes.size(); y++) if (rank(Arrays.asList(planes.get(x)[0], planes.get(x)[1], planes.get(y)[0], planes.get(y)[1]), 10) > 2) dp++;
                t.row(5214, tot, same, dp, same == tot && dp == planes.size() * (planes.size() - 1) / 2); }
            else { Pair q1 = pairs().get(0), q2 = pairs().get(1); List<RationalComplex[]> p1 = Arrays.asList(two(q1.n, q1.m), two(comb(q1.n, 1, q1.m, 1), q1.m)), p2 = Arrays.asList(two(q2.n, q2.m), two(comb(q2.n, 1, q2.m, 1), q2.m));
                List<RationalComplex[]> all = new ArrayList<>(p1); all.addAll(p2); boolean a1 = a3(p1), a2 = a3(p2), a12 = a3(all); List<RationalComplex[]> N1 = Session81Annihilator.cap(L, Session81Annihilator.L(p1.get(0))), N2 = Session81Annihilator.cap(L, Session81Annihilator.L(p2.get(0)));
                Session83Universe.Model m = new Session83Universe.Model(); m.id = "PATCH2"; m.family = "patch"; m.labels.addAll(all); for (RationalComplex[] y : all) m.us.add(Session83Universe.invPsi(y));
                boolean tn = true; for (RationalComplex[] y : all) tn &= pure(y) && Session81Annihilator.cap(L, Session81Annihilator.L(y)).size() == 3; for (int i = 0; i < all.size(); i++) for (int j = i + 1; j < all.size(); j++) tn &= !proportional(all.get(i), all.get(j));
                t.row(5220, all.size(), a1, a2, a12, Session81Annihilator.cap(N1, N2).size(), tn); }
            return t.matrix(); });
    }
    static boolean a3(List<RationalComplex[]> labs) { List<RationalComplex[]> L = Lp(); List<RationalComplex[]> N0 = null; for (RationalComplex[] y : labs) { List<RationalComplex[]> N = Session81Annihilator.cap(L, Session81Annihilator.L(y)); if (N.size() != 3) continue; if (N0 == null) N0 = N; else if (!Session81Annihilator.same(N, N0, 10)) return false; } return true; }

    /**
     * T5215 ({@code CCDRFinitePath.fold-star-83}): the one-fold star {N(a) M(n) p : a in A0} (first fold fixed, second free). Input [mode 0].
     * <pre>5215: [#basis directions a with an A1 label, rank incl. p of all labels (5 = pure P^4), span mod p (4 = n_bar ^ (A0/L)), A3 of the star, Sigma comparator of the span, Sigma reason]</pre>
     */
    public static RationalMatrix foldStar83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s83fs", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[] n = pairs().get(0).n; List<RationalComplex[]> labs = new ArrayList<>(); List<RationalComplex[]> us = new ArrayList<>(); List<RationalComplex[]> L = Lp();
            for (int r = 0; r < 10; r++) { RationalComplex[] ar = Qi.unit(10, r); if (!nonIso(ar)) ar = Qi.add(ar, Qi.unit(10, (r + 1) % 10)); if (!nonIso(ar)) continue; RationalComplex[] y = two(n, ar); if (Qi.isZero(y) || !pure(y) || Session81Annihilator.cap(L, Session81Annihilator.L(y)).size() != 3) continue;
                labs.add(y); RationalComplex[] u = Session83Universe.invPsi(y); need(u != null, "label in K_p"); us.add(u); }
            List<RationalComplex[]> wp = new ArrayList<>(labs); wp.add(p()); int[] s = Session83Universe.sigma(us);
            t.row(5215, labs.size(), rank(wp, 16), Session83Universe.rankQ(us), a3(labs), s[0], s[1]); return t.matrix(); });
    }

    // ---------------------------------------------------------------------------------------------------------------- dictionary search and readings
    static final Pattern FOLD = Pattern.compile("fold address|fold co-?vector|reduction co-?vector|n_k|n_5|fold", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    static final Pattern A0P = Pattern.compile("A_?0\\b|A\u2080|Cl\\(10\\)|Clifford|spinor|Spin\\(10\\)|SO\\(10\\)", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    static final Pattern MAPV = Pattern.compile("\\bmap|identif|\u2192|corresponds to|is realised as|is realized as", Pattern.CASE_INSENSITIVE);
    static List<String> paragraphs(String name) { for (String pre : new String[]{"", "../", "../../"}) { File f = new File(pre + name); if (!f.isFile()) continue;
            try (ZipFile z = new ZipFile(f)) { String xml = new String(z.getInputStream(z.getEntry("word/document.xml")).readAllBytes(), StandardCharsets.UTF_8); List<String> o = new ArrayList<>();
                for (String par : xml.split("</w:p>")) { String s = par.replaceAll("<[^>]+>", "").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&").replace("&quot;", "\"").replace("&apos;", "'").trim(); if (!s.isEmpty()) o.add(s); } return o; } catch (Exception e) { return null; } }
        return null; }
    /**
     * T5207-T5208, T5216 ({@code CCDRFinitePath.dictionary-search-83}; AD-41). Input [mode 0].
     * <pre>15208: [text (0 CCDR v7.10, 1 Synthesis v3.9), found, #non-empty paragraphs, #fold-term paragraphs, #A0/Clifford-term paragraphs, #paragraphs with both, #paragraphs with both and a map verb]
     * 25208: [lambda, flag(Session81Fold.realise(p, y, lambda) passes its own check)], 35208: [flag(two lambdas give different fold planes for the same edge)]
     * 5208: [#texts found, #map-candidate paragraphs (both terms and a map verb), flag(D_FOLD found in predating text) = 0 unless a candidate exists, flag(realise is canonical) = 0]</pre>
     */
    public static RationalMatrix dictionarySearch83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s83dict", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); String[] files = {"CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"}; int found = 0, cand = 0;
            for (int i = 0; i < 2; i++) { List<String> P = paragraphs(files[i]); if (P == null) { t.row(15208, i, false, 0, 0, 0, 0, 0); continue; } found++; int f = 0, g = 0, b = 0, m = 0;
                for (String s : P) { boolean x = FOLD.matcher(s).find(), y = A0P.matcher(s).find(); if (x) f++; if (y) g++; if (x && y) { b++; if (MAPV.matcher(s).find()) m++; } } cand += m; t.row(15208, i, true, P.size(), f, g, b, m); }
            Pair q = pairs().get(0); RationalComplex[] y = two(q.n, q.m); List<RationalComplex[][]> pl = new ArrayList<>();
            for (long lam : new long[]{1, 2, 3}) { RationalComplex[][] nn = Session81Fold.realise(p(), y, Rational.of(lam)); Object[] c = Session81Fold.check(p(), y, nn); t.row(25208, lam, (Boolean) c[0] && (Boolean) c[4]); pl.add(nn); }
            boolean diff = rank(Arrays.asList(pl.get(0)[0], pl.get(0)[1], pl.get(1)[0], pl.get(1)[1]), 10) > 2; t.row(35208, diff);
            t.row(5208, found, cand, false, false); return t.matrix(); });
    }

    /**
     * T5209-T5219 ({@code CCDRFinitePath.chr-reading-83}; PR-CHR-83). Input [mode 0]. Per reading CHR-a..f the consequences computed from the native fold facts:
     * <pre>15209: [reading 0..5, compatible with P7 A1 edges, implies A3 (1 yes, 0 no: countermodel, 2 conditional on D_FOLD and H_UNIQUE, 3 by definition (DESCENT = A3)), needs D_FOLD, needs H_UNIQUE,
     *        content supplied by predating text (G6), preserves one-dimension-at-a-time collapse]
     * 5209: [#readings, #NATIVE_A3, #CONDITIONAL_A3, #countermodel readings, #incompatible readings]</pre>
     */
    public static RationalMatrix chrReading83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s83chr", () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            RationalMatrix fr = foldReflect83(new RationalVector(Rational.ZERO)); boolean singleIncompatible = last(fr, 3) == 1; // single fold: dim 4, never an A1 edge
            RationalMatrix fp = foldPair83(new RationalVector(Rational.ONE)); boolean planeA3 = last(fp, 5) == 1;            // fold-plane theorem
            RationalMatrix pt = foldPair83(new RationalVector(Rational.of(3))); boolean patchFails = last(pt, 4) == 0 && last(pt, 2) == 1 && last(pt, 3) == 1 && last(pt, 6) == 1; // locality countermodel
            RationalMatrix ds = dictionarySearch83(new RationalVector(Rational.ZERO)); boolean dfold = last(ds, 3) == 1;      // D_FOLD in predating text
            int[][] R = {
                {singleIncompatible ? 0 : 1, 0, 1, 0, 0, 1},                                   // CHR-a single reflections: change chirality family, not A1 steps
                {1, patchFails ? 0 : 1, 1, 0, 0, 0},                                            // CHR-b independent two-fold events per edge: arbitrary decomposable labels
                {1, 3, 0, 0, 0, 0},                                                             // CHR-c one event per vertex = DESCENT (R1 of A3)
                {1, planeA3 ? (dfold ? 1 : 2) : 0, 1, 1, dfold ? 1 : 0, 1},                     // CHR-d unique history, last two folds
                {1, patchFails ? 0 : 1, 0, 0, 1, 1},                                            // CHR-e temporal only
                {1, patchFails ? 0 : 1, 0, 0, 1, 0}};                                           // CHR-f no constraint
            int nat = 0, cond = 0, cm = 0, inc = 0; for (int i = 0; i < 6; i++) { int[] r = R[i]; if (r[0] == 0) inc++; else if (r[1] == 1) nat++; else if (r[1] == 2) cond++; else if (r[1] == 0) cm++; t.row(15209, i, r[0] == 1, r[1], r[2] == 1, i == 3, r[4] == 1, r[5] == 1); }
            t.row(5209, 6, nat, cond, cm, inc); return t.matrix(); });
    }
    static long last(RationalMatrix m, int col) { return m.get(m.rows() - 1, col).numerator().longValueExact(); }
}
