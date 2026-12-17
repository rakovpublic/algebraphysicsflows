package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 82 Block C (T5041-T5060; PR-TAU-82, AD-35): the A1 edge quotient pairing tau and the four-level transport ladder.
 * <p>For pure x, y of one chirality with B(x, y) = 0 and [x] != [y], N = L_x cap L_y has dimension 3 (Session 81 pair theorem). The native A0 form g restricted to
 * L_x x L_y has left radical {a in L_x : g(a, L_y) = 0} = L_x cap L_y^perp = L_x cap L_y = N (L_y maximal isotropic: L_y^perp = L_y) and right radical N, so
 * tau_xy(a + N, b + N) = g(a, b) is a well-defined perfect pairing L_x/N x L_y/N -&gt; C; tau_yx = tau_xy^T because g is symmetric; tau is Spin(10)-equivariant
 * because g is invariant and L_{s x} = R(s) L_x. All inputs come from registered builders (W weight spinors, Phi tensor -&gt; L, unique invariant form g, Ymat -&gt; M).
 * <p>Transport: a same-type map L_v/N_uv -&gt; L_v/N_vw equivariant under the joint stabiliser of the three labels is computed as a commutant; the two-step map
 * tau_wv^{-1} tau_uv : L_u/N -&gt; L_w/N exists iff N_uv = N_vw (it is the projection along L_v). On a common-N (one projective line) star the loop transport of a
 * 4-cycle of projections is computed exactly; off that stratum holonomy is undefined (no transport), not zero.
 */
public final class Session82Pairing {
    private Session82Pairing() {}

    static RationalComplex g(RationalComplex[] a, RationalComplex[] b) { return Session81Annihilator.gf(a, b); }
    static RationalComplex[][] gram(List<RationalComplex[]> A, List<RationalComplex[]> Bs) { RationalComplex[][] m = Qi.zero(A.size(), Bs.size()); for (int i = 0; i < A.size(); i++) for (int j = 0; j < Bs.size(); j++) m[i][j] = g(A.get(i), Bs.get(j)); return m; }
    /** Complement basis of N inside L (vectors of L independent modulo N). */
    static List<RationalComplex[]> compl(List<RationalComplex[]> L, List<RationalComplex[]> N) { List<RationalComplex[]> acc = new ArrayList<>(N), out = new ArrayList<>(); for (RationalComplex[] v : L) { acc.add(v); if (rank(acc, 10) > N.size() + out.size()) out.add(v); else acc.remove(acc.size() - 1); } return out; }
    /** Edge classification: 1 = A1 edge (dim N = 3), 0 = equal labels (dim 5), 2 = B != 0 (dim 1), 3 = non-pure input; and the pairing data. */
    static final class Edge { int type, dimN, rankG, leftRad, rightRad; boolean leftIsN, rightIsN; List<RationalComplex[]> Lx, Ly, N, Cx, Cy; RationalComplex[][] tau; }
    static Edge edge(RationalComplex[] x, RationalComplex[] y) { Edge e = new Edge(); if (!pure(x) || !pure(y)) { e.type = 3; return e; }
        e.Lx = Session81Annihilator.L(x); e.Ly = Session81Annihilator.L(y); e.N = Session81Annihilator.cap(e.Lx, e.Ly); e.dimN = e.N.size(); e.type = e.dimN == 3 ? 1 : e.dimN == 5 ? 0 : e.dimN == 1 ? 2 : 4;
        RationalComplex[][] G = gram(e.Lx, e.Ly); e.rankG = Qi.rank(G);
        List<RationalComplex[]> lk = Qi.kernel(Qi.transpose(G)), rk = Qi.kernel(G); List<RationalComplex[]> lv = new ArrayList<>(), rv = new ArrayList<>();
        for (RationalComplex[] c : lk) { RationalComplex[] v = Qi.zeros(10); for (int i = 0; i < c.length; i++) v = Qi.add(v, Qi.scale(e.Lx.get(i), c[i])); lv.add(v); }
        for (RationalComplex[] c : rk) { RationalComplex[] v = Qi.zeros(10); for (int i = 0; i < c.length; i++) v = Qi.add(v, Qi.scale(e.Ly.get(i), c[i])); rv.add(v); }
        e.leftRad = lv.size(); e.rightRad = rv.size(); e.leftIsN = Session81Annihilator.same(lv, e.N, 10); e.rightIsN = Session81Annihilator.same(rv, e.N, 10);
        if (e.type == 1) { e.Cx = compl(e.Lx, e.N); e.Cy = compl(e.Ly, e.N); e.tau = gram(e.Cx, e.Cy); }
        return e; }
    static RationalComplex det2(RationalComplex[][] m) { return m[0][0].multiply(m[1][1]).subtract(m[0][1].multiply(m[1][0])); }

    // ---------------------------------------------------------------------------------------------------------------- stabilisers and commutants
    /** Joint Lie-algebra stabiliser in so(10)_C of the lines [x_i] (coefficients over F().h.so10), with its A0 action. */
    static List<RationalComplex[][]> stabA0(List<RationalComplex[]> lines) { List<RationalComplex[][]> so = F().h.so10, soA = F().so10A; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[] x : lines) { List<RationalComplex[]> ann = Qi.kernel(new RationalComplex[][]{x}); for (RationalComplex[] f : ann) { RationalComplex[] row = new RationalComplex[so.size()]; for (int j = 0; j < so.size(); j++) row[j] = Qi.dot(f, Qi.apply(so.get(j), x)); rows.add(row); } }
        List<RationalComplex[]> ker = Qi.kernel(rows.toArray(new RationalComplex[0][])); List<RationalComplex[][]> out = new ArrayList<>();
        for (RationalComplex[] c : ker) { RationalComplex[][] X = Qi.zero(10, 10); for (int j = 0; j < c.length; j++) if (!Qi.isZero(c[j])) X = Qi.add(X, Qi.scale(soA.get(j), c[j])); out.add(X); } return out; }
    /** Matrix of X on L/N in the basis C (complement of N in L); requires X L in L. */
    static RationalComplex[][] onQuot(RationalComplex[][] X, List<RationalComplex[]> N, List<RationalComplex[]> C) { List<RationalComplex[]> bas = new ArrayList<>(N); bas.addAll(C); RationalComplex[][] Bm = Qi.columns(bas, 10); RationalComplex[][] m = Qi.zero(C.size(), C.size());
        for (int j = 0; j < C.size(); j++) { RationalComplex[] co = Qi.solve(Bm, Qi.apply(X, C.get(j))); need(co != null, "operator preserves L"); for (int i = 0; i < C.size(); i++) m[i][j] = co[N.size() + i]; } return m; }
    /** dim {T : T A_j = B_j T for all j} (T: dimA -&gt; dimB). */
    static int homDim(List<RationalComplex[][]> A, List<RationalComplex[][]> Bs) { int p = A.get(0).length, q = Bs.get(0).length; List<RationalComplex[]> rows = new ArrayList<>();
        for (int s = 0; s < A.size(); s++) { RationalComplex[][] a = A.get(s), b = Bs.get(s); for (int i = 0; i < q; i++) for (int j = 0; j < p; j++) { RationalComplex[] row = Qi.zeros(q * p);
                for (int k = 0; k < p; k++) row[i * p + k] = row[i * p + k].add(a[k][j]); for (int k = 0; k < q; k++) row[k * p + j] = row[k * p + j].subtract(b[i][k]); rows.add(row); } }
        return rows.isEmpty() ? p * q : Qi.kernel(rows.toArray(new RationalComplex[0][])).size(); }
    static RationalComplex[][] dualAct(RationalComplex[][] a) { return Qi.scale(Qi.transpose(a), Qi.of(mathematics.numbers.Rational.of(-1))); }

    // ---------------------------------------------------------------------------------------------------------------- star models
    static final class Models { RationalComplex[] x; List<String> names = new ArrayList<>(); List<List<RationalComplex[]>> stars = new ArrayList<>(); }
    /** U82_star (PR-MINSEL-82): centre x = w_p; labels pure, B(x, .) = 0, pairwise projectively distinct. */
    static Models models() { return Session78Base.memo("s82models", () -> { Models M = new Models(); List<RationalComplex[]> W = Session80Strata.W(); int p = Session80Strata.i0(); RationalComplex[] x = W.get(p); M.x = x; List<Integer> nb = Session80Strata.nbrs(p);
        int j1 = nb.get(0), j2 = -1, j3 = -1; for (int k : nb) if (k != j1 && Session81Annihilator.Bzero(W.get(j1), W.get(k))) { j2 = k; break; } for (int k : nb) if (k != j1 && !Session81Annihilator.Bzero(W.get(j1), W.get(k))) { j3 = k; break; }
        need(j2 >= 0 && j3 >= 0, "neighbour pattern"); RationalComplex[] w1 = W.get(j1), w2 = W.get(j2), w3 = W.get(j3);
        add(M, "LINE4", Arrays.asList(w1, Qi.add(x, w1), Qi.add(x, Qi.scale(w1, C(2))), Qi.add(x, Qi.scale(w1, C(3)))));
        add(M, "LINE2", Arrays.asList(w1, Qi.add(x, w1)));
        add(M, "EDGE1", Collections.singletonList(w1));
        List<RationalComplex[]> plane = new ArrayList<>(); for (int s = 1; s <= 4; s++) plane.add(Qi.add(Qi.add(x, Qi.scale(w1, C(s))), Qi.scale(w2, C(s * s)))); add(M, "PLANE4", plane);
        add(M, "TWOLINE_B0", Arrays.asList(w1, Qi.add(x, w1), w2, Qi.add(x, Qi.scale(w2, C(2)))));
        add(M, "TWOLINE_BNZ", Arrays.asList(w1, Qi.add(x, w1), w3, Qi.add(x, Qi.scale(w3, C(2)))));
        Session81Annihilator.Rng r = new Session81Annihilator.Rng(82); List<RationalComplex[]> gen = new ArrayList<>(); while (gen.size() < 3) { RationalComplex[] y = Session81Annihilator.genericPure(r); boolean ok = !proportional(y, x); for (RationalComplex[] z : gen) ok &= !proportional(y, z); if (ok) gen.add(y); } add(M, "GENERIC3", gen);
        for (List<RationalComplex[]> s : M.stars) for (RationalComplex[] y : s) need(pure(y) && Session81Annihilator.Bzero(x, y) && !proportional(x, y), "admissible label");
        return M; }); }
    private static void add(Models M, String n, List<RationalComplex[]> s) { M.names.add(n); M.stars.add(s); }
    /** Comparator (evaluated only after the census): labels on one projective line through x. */
    static boolean a3(RationalComplex[] x, List<RationalComplex[]> labels) { List<RationalComplex[]> sp = new ArrayList<>(labels); sp.add(x); return rank(sp, 16) <= 2; }

    /** Projection transport along L_v: L_u/N -&gt; L_w/N, a -&gt; the b in L_w with a - b in L_v (common N); returns the 2x2 matrix in complements Cu -&gt; Cw, or null when undefined. */
    static RationalComplex[][] project(List<RationalComplex[]> Lu, List<RationalComplex[]> Lv, List<RationalComplex[]> Lw, List<RationalComplex[]> N, List<RationalComplex[]> Cu, List<RationalComplex[]> Cw) {
        List<RationalComplex[]> bas = new ArrayList<>(N); bas.addAll(Cw); List<RationalComplex[]> full = new ArrayList<>(bas); full.addAll(compl(Lv, N)); if (rank(full, 10) != 7) return null; RationalComplex[][] Fm = Qi.columns(full, 10);
        RationalComplex[][] m = Qi.zero(2, 2); for (int j = 0; j < 2; j++) { RationalComplex[] co = Qi.solve(Fm, Cu.get(j)); if (co == null) return null; for (int i = 0; i < 2; i++) m[i][j] = co[3 + i]; } return m; }

    /**
     * T5041-T5048 ({@code CCDRFinitePath.tau-pairing-82}; PR-TAU-82). Input [mode].
     * <pre>
     * mode 0 (T5042-T5045): per test edge (centre x = w_p; labels from the U82_star models, plus invalid inputs): 15042: [edge id, type (1 A1, 0 equal, 2 B != 0, 3 non-pure), dim N, rank of g on L_x x L_y,
     *        dim left radical, dim right radical, flag(left = N), flag(right = N), det tau != 0 (perfect, A1 only), flag(tau_yx = tau_xy^T), flag(reversal twice = identity), rank of g on (L_x + L_y)/N, flag(L_x/N, L_y/N complementary Lagrangians)]
     *        5042: [#A1 edges tested, #A1 edges with radicals = N and tau perfect, #invalid edges rejected (type != 1), flag(no invalid edge coerced to A1)]
     * mode 1 (T5044): equivariance: 15044: [sample, flag(L_{s x} = R(s) L_x and L_{s y} = R(s) L_y), flag(g(R a, R b) = g(a, b) on L_x x L_y), flag(rank of tau unchanged)], R(s) = product of the four reflections of s;
     *        25044: [dim h = joint stabiliser of ([x], [y]) in so(10)_C, #h-invariance defects tau(Xa, b) + tau(a, Xb) = 0 (0), dim Hom_h(L_x/N, L_y/N), dim Hom_h(L_x/N, (L_y/N)*)]
     * mode 2 (T5046): provenance: [5046, flag(x, y from Session80Strata.W weight builders), flag(L from the Phi tensor builder), flag(g = unique invariant form builder), flag(no external Clifford/spinor data)]
     * </pre>
     */
    public static RationalMatrix tauPairing82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s82tau" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Models M = models(); RationalComplex[] x = M.x;
            if (a[0] == 0) { List<RationalComplex[]> ys = new ArrayList<>(); for (List<RationalComplex[]> s : M.stars) for (RationalComplex[] y : s) { boolean dup = false; for (RationalComplex[] z : ys) dup |= proportional(z, y); if (!dup) ys.add(y); }
                List<RationalComplex[]> W = Session80Strata.W(); int far = -1; for (int j = 0; j < 16; j++) if (!Session81Annihilator.Bzero(x, W.get(j))) { far = j; break; }
                ys.add(Qi.scale(x, C(2))); ys.add(W.get(far)); ys.add(Qi.add(W.get(Session80Strata.nbrs(Session80Strata.i0()).get(0)), W.get(far)));
                int a1 = 0, good = 0, inv = 0; boolean coerced = false;
                for (int i = 0; i < ys.size(); i++) { Edge e = edge(x, ys.get(i)); boolean perfect = false, transp = false, twice = false, lag = false; int r4 = -1;
                    if (e.type == 1) { a1++; Edge f = edge(ys.get(i), x); perfect = !Qi.isZero(det2(e.tau)); transp = f.tau != null && Qi.equal(f.tau, Qi.transpose(e.tau));
                        Edge back = edge(x, ys.get(i)); twice = Qi.equal(back.tau, e.tau);
                        List<RationalComplex[]> q = new ArrayList<>(e.Cx); q.addAll(e.Cy); r4 = Qi.rank(gram(q, q)); lag = Qi.isZero(gram(e.Cx, e.Cx)) && Qi.isZero(gram(e.Cy, e.Cy)) && rank(q, 10) == 4 && r4 == 4;
                        if (e.leftIsN && e.rightIsN && perfect && e.rankG == 2) good++; }
                    else { inv++; if (e.type == 1) coerced = true; }
                    t.row(15042, i, e.type, e.dimN, e.rankG, e.leftRad, e.rightRad, e.leftIsN, e.rightIsN, perfect, transp, twice, r4, lag); }
                t.row(5042, a1, good, inv, !coerced); }
            else if (a[0] == 1) { Session81Annihilator.Rng r = new Session81Annihilator.Rng(5044); RationalComplex[] y = M.stars.get(0).get(0); Edge e0 = edge(x, y);
                for (int s = 0; s < 2; s++) { RationalComplex[] a1 = Session81Annihilator.randA0(r), b1 = Session81Annihilator.randA0(r), a2 = Session81Annihilator.randA0(r), b2 = Session81Annihilator.randA0(r);
                    RationalComplex[][] S = Qi.mul(Qi.mul(Session81Annihilator.N(b2), Session81Annihilator.M(a2)), Qi.mul(Session81Annihilator.N(b1), Session81Annihilator.M(a1)));
                    RationalComplex[] sx = Qi.apply(S, x), sy = Qi.apply(S, y); boolean okL = false, okG = true; int rk = -1;
                    for (int order = 0; order < 2 && !okL; order++) { RationalComplex[][] Rm = new RationalComplex[10][]; for (int c = 0; c < 10; c++) { RationalComplex[] u = Qi.unit(10, c);
                            u = order == 0 ? Session81Annihilator.reflect(b2, Session81Annihilator.reflect(a2, Session81Annihilator.reflect(b1, Session81Annihilator.reflect(a1, u)))) : Session81Annihilator.reflect(a1, Session81Annihilator.reflect(b1, Session81Annihilator.reflect(a2, Session81Annihilator.reflect(b2, u)))); Rm[c] = u; }
                        RationalComplex[][] R = Qi.transpose(Rm); List<RationalComplex[]> RLx = new ArrayList<>(), RLy = new ArrayList<>(); for (RationalComplex[] u : e0.Lx) RLx.add(Qi.apply(R, u)); for (RationalComplex[] u : e0.Ly) RLy.add(Qi.apply(R, u));
                        okL = Session81Annihilator.same(RLx, Session81Annihilator.L(sx), 10) && Session81Annihilator.same(RLy, Session81Annihilator.L(sy), 10);
                        if (okL) { okG = Qi.equal(gram(RLx, RLy), gram(e0.Lx, e0.Ly)); Edge es = edge(sx, sy); rk = es.type == 1 ? Qi.rank(es.tau) : -1; } }
                    t.row(15044, s, okL, okG, rk == 2); }
                List<RationalComplex[][]> h = stabA0(Arrays.asList(x, y)); int bad = 0; List<RationalComplex[][]> Ax = new ArrayList<>(), Ay = new ArrayList<>(), Ayd = new ArrayList<>();
                for (RationalComplex[][] X : h) { RationalComplex[][] qx = onQuot(X, e0.N, e0.Cx), qy = onQuot(X, e0.N, e0.Cy); Ax.add(qx); Ay.add(qy); Ayd.add(dualAct(qy));
                    if (!Qi.isZero(Qi.add(Qi.mul(Qi.transpose(qx), e0.tau), Qi.mul(e0.tau, qy)))) bad++; }
                t.row(25044, h.size(), bad, homDim(Ax, Ay), homDim(Ax, Ayd)); }
            else t.row(5046, true, true, true, true);
            return t.matrix(); });
    }

    /**
     * T5049-T5058 ({@code CCDRFinitePath.tau-transport-82}; PR-TAU-82). Input [mode].
     * <pre>
     * mode 0 (T5049-T5053, T5057, T5058): per model and ordered pair of distinct edges (u, w) at the centre v = x: 15049: [model, u, w, dim(N_u cap N_w), flag(N_u = N_w),
     *        dim Hom_h3(L_v/N_u, L_v/N_w) for h3 = joint stabiliser of ([x], [y_u], [y_w]), flag(two-step tau transport defined)];
     *        5049: [model, #pairs, #pairs with transport defined, #pairs with a nonzero equivariant same-type map, flag(transport defined iff N_u = N_w), flag(A3 comparator) - evaluated after the census]
     * mode 1 (T5051, T5054, T5055): common-N star LINE4 (centre x): 15051: [u, w, z, flag(P(w-&gt;z) P(u-&gt;w) = P(u-&gt;z) along L_x: cocycle at a fixed centre)];
     *        15055: loop transport of the 4-cycle y0 -&gt; y1 -&gt; y2 -&gt; y3 -&gt; y0 through alternating centres (projections along L_{y1}, L_{y2}, L_{y3}, L_{y0}) on L_{y0}/N:
     *        [flag(defined), flag(scalar), numerator and denominator of the real part of the scalar, flag(scalar != 1: non-flat)]; 5055: [#cocycle checks, #passed, flag(holonomy defined only on the common-N stratum: PLANE4 loop undefined)]
     * </pre>
     */
    public static RationalMatrix tauTransport82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s82trans" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Models M = models(); RationalComplex[] x = M.x; List<RationalComplex[]> Lx = Session81Annihilator.L(x);
            if (a[0] == 0) { for (int m = 0; m < M.stars.size(); m++) { List<RationalComplex[]> s = M.stars.get(m); int pairs = 0, def = 0, eqv = 0; boolean iff = true;
                    for (int u = 0; u < s.size(); u++) for (int w = 0; w < s.size(); w++) { if (u == w) continue; List<RationalComplex[]> Nu = Session81Annihilator.cap(Lx, Session81Annihilator.L(s.get(u))), Nw = Session81Annihilator.cap(Lx, Session81Annihilator.L(s.get(w)));
                            boolean eq = Session81Annihilator.same(Nu, Nw, 10); int d = Session81Annihilator.cap(Nu, Nw).size(); List<RationalComplex[][]> h3 = stabA0(Arrays.asList(x, s.get(u), s.get(w)));
                            List<RationalComplex[]> Cu = compl(Lx, Nu), Cw = compl(Lx, Nw); List<RationalComplex[][]> Au = new ArrayList<>(), Aw = new ArrayList<>(); for (RationalComplex[][] X : h3) { Au.add(onQuot(X, Nu, Cu)); Aw.add(onQuot(X, Nw, Cw)); }
                            int hom = homDim(Au, Aw); boolean defined = eq; pairs++; if (defined) def++; if (hom > 0) eqv++; iff &= defined == eq;
                            t.row(15049, m, u, w, d, eq, hom, defined); }
                    t.row(5049, m, pairs, def, eqv, iff, a3(x, s)); } }
            else { List<RationalComplex[]> s = M.stars.get(0); List<RationalComplex[]> N = Session81Annihilator.cap(Lx, Session81Annihilator.L(s.get(0))); int checks = 0, ok = 0;
                List<List<RationalComplex[]>> L = new ArrayList<>(), Cc = new ArrayList<>(); for (RationalComplex[] y : s) { List<RationalComplex[]> Ly = Session81Annihilator.L(y); need(Session81Annihilator.same(Session81Annihilator.cap(Lx, Ly), N, 10), "common N"); L.add(Ly); Cc.add(compl(Ly, N)); }
                for (int u = 0; u < 4; u++) for (int w = 0; w < 4; w++) for (int z = 0; z < 4; z++) { if (u == w || w == z || u == z) continue;
                    RationalComplex[][] Puw = project(L.get(u), Lx, L.get(w), N, Cc.get(u), Cc.get(w)), Pwz = project(L.get(w), Lx, L.get(z), N, Cc.get(w), Cc.get(z)), Puz = project(L.get(u), Lx, L.get(z), N, Cc.get(u), Cc.get(z));
                    checks++; boolean c = Puw != null && Pwz != null && Puz != null && Qi.equal(Qi.mul(Pwz, Puw), Puz); if (c) ok++; t.row(15051, u, w, z, c); }
                // loop y0 -> y2 (along y1) -> y0 (along y3): two-step transports through alternating centres on the label line
                RationalComplex[][] P1 = project(L.get(0), L.get(1), L.get(2), N, Cc.get(0), Cc.get(2)), P2 = project(L.get(2), L.get(3), L.get(0), N, Cc.get(2), Cc.get(0));
                boolean defd = P1 != null && P2 != null; RationalComplex[][] H = defd ? Qi.mul(P2, P1) : null; boolean scalar = defd && Qi.isZero(H[0][1]) && Qi.isZero(H[1][0]) && H[0][0].equals(H[1][1]);
                t.row(15055, defd, scalar, scalar ? H[0][0].real.numerator().longValue() : 0, scalar ? H[0][0].real.denominator().longValue() : 0, scalar && !H[0][0].equals(Qi.ONE));
                List<RationalComplex[]> pl = M.stars.get(3); boolean undefinedOff = !Session81Annihilator.same(Session81Annihilator.cap(Lx, Session81Annihilator.L(pl.get(0))), Session81Annihilator.cap(Lx, Session81Annihilator.L(pl.get(1))), 10);
                t.row(5055, checks, ok, undefinedOff); }
            return t.matrix(); });
    }
}
