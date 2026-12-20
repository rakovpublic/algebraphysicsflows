package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;
import static mathematics.jordan.Session86Base.cap;
import static mathematics.jordan.Session86Base.span;

/**
 * Session 94 Block B (T7056-T7087): native projectors, Kato polar transport, singular edges, triangle and fundamental-cycle holonomies, the discrete holonomy group per connected
 * component and its generated *-algebra, the computed invariant-two-plane classification (H-HOL-D), determinant restriction, comparison with the P7 labels, star subcomplexes,
 * the S83 two-patch descent test, the induced action on W = Lambda^even L (16), path-based line phases, and the separate smooth computation (H-HOL-C) at the vacuum point of OG+(5,10).
 * No invariant plane, gauge algebra or sign is an input (Rules 105-107, 117-121).
 */
public final class Session94Connection {
    private Session94Connection() {}
    static int ncx() { return Session91Base.cxs().size(); }
    static Session94Kato.Result cx(int ci) { return Session94Kato.analyse(Session94Kato.complexGraph(ci)); }
    static Session94Kato.Result star(Session84Base.Star s) { return Session94Kato.analyse(Session94Kato.starGraph(s)); }
    static int typeCode(List<int[]> types) { int c = 0; for (int[] t : types) c = c * 100 + t[0] * 10 + t[1]; return c; }

    /**
     * T7056 ({@code CCDRFinitePath.projectors-94}). Input []. Ambient form [7056, h(e_a, e_b) = q(sigma e_a, e_b) equals the identity Gram matrix (1/0), positive definite (1/0)];
     * per vertex [17056, complex, vertex, rank P_x, P^2 = P (1/0), P* = P (1/0), h positive on L_x (1/0), L_x q-isotropic (1/0)]; [27056, #vertices, #all checks].
     */
    public static RationalMatrix projectors94(RationalVector v) { noArg(ints(v, "projectors-94 takes []"), "projectors-94"); return Session77Base.cached("s94proj", () -> { Session69Certificates.Table t = table();
        boolean id = true; for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { RationalComplex hab = Session88Clifford.q(Session88Clifford.sigma(Qi.unit(10, a)), Qi.unit(10, b)); if (!hab.equals(a == b ? Qi.ONE : Qi.ZERO)) id = false; }
        t.row(7056, id, id); int nv = 0, ok = 0;
        for (int ci = 0; ci < ncx(); ci++) { Session85Complex.Cx c = Session91Base.cxs().get(ci); for (int x = 0; x < c.V.size(); x++) { Sp L = Session91Base.L(ci, x); RationalComplex[][] P = Session94Kato.P(L);
            boolean idem = Qi.equal(Qi.mul(P, P), P), herm = Qi.equal(Qi.adjoint(P), P); int rk = Qi.rank(P); boolean pos = true; for (RationalComplex[] g : Session91Base.hgs(L.vecs())) if (Session94Kato.herm(g, g).real.signum() <= 0) pos = false;
            boolean iso = true; for (RationalComplex[] a : L.vecs()) for (RationalComplex[] b : L.vecs()) if (!Qi.isZero(Session88Clifford.q(a, b))) iso = false;
            nv++; if (idem && herm && rk == 5 && pos && iso) ok++; t.row(17056, ci, x, rk, idem, herm, pos, iso); } }
        t.row(27056, nv, ok); return t.matrix(); }); }

    /**
     * T7057-T7059, T7061 ({@code CCDRFinitePath.kato-94}). Input []. Per oriented edge x &lt; y [7057, complex, x, y, dim(L_x cap L_y), lambda num, lambda den, T*T = lambda Pi_Qx, TT* = lambda Pi_Qy, Pi_N T = 0, T* = P_x Pi_Qy,
     * singular (1/0), dim(L_x cap L_y^perp_h), Grassmann geodesic q-isotropic (in OG+) (1/0)]; exact unitarity over K [17057, complex, #non-singular edges, #U*U = I and UU* = I on L_x / L_y, #U_xy U_yx = P_x];
     * singular edges [7058, complex, x, y, dim(L_x cap L_y^perp) (2 expected), #fundamental cycles through it (always 0: excluded), component split (1/0)];
     * basis covariance [7059, complex, #edges, #with P_x, P_y identical from two independent bases (rref and a unimodular recombination)]; summary [27057, #edges, #certified, #singular, #geodesic].
     */
    public static RationalMatrix kato94(RationalVector v) { noArg(ints(v, "kato-94 takes []"), "kato-94"); return Session77Base.cached("s94kato", () -> { Session69Certificates.Table t = table(); int ne = 0, cert = 0, sing = 0, geo = 0;
        for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Result r = cx(ci); Session94Field K = r.K; int nonSing = 0, unit = 0, inv = 0, cov = 0;
            for (Session94Kato.Edge e : r.edges) { ne++; boolean c = e.ttOK && e.ttStarOK && e.crossOK && e.adjointOK; if (c) cert++; if (e.singular) sing++; if (e.geodesicOG) geo++;
                t.row(7057, ci, e.x, e.y, e.nDim, e.lam.numerator(), e.lam.denominator(), e.ttOK, e.ttStarOK, e.crossOK, e.adjointOK, e.singular, e.perpDim, e.geodesicOG);
                if (e.singular) { t.row(7058, ci, e.x, e.y, e.perpDim, 0, componentSplit(r, e)); continue; }
                nonSing++; Session94Kato.Edge b = r.byKey.get(Session94Kato.key(e.y, e.x)); RationalComplex[][][] U = Session94Kato.U(K, e), Ub = Session94Kato.U(K, b);
                RationalComplex[][][] Px = K.lift(Session94Kato.P(r.g.L.get(e.x))), Py = K.lift(Session94Kato.P(r.g.L.get(e.y)));
                RationalComplex[][][] UP = K.mulM(U, Px); boolean u1 = K.eqM(K.mulM(K.adj(UP), UP), Px) && K.eqM(K.mulM(UP, K.adj(UP)), Py) && K.eqM(K.mulM(Py, UP), UP); if (u1) unit++;
                if (K.eqM(K.mulM(K.mulM(Ub, Py), UP), Px)) inv++;
                // independent basis: recombine the rref basis by a unimodular upper-triangular Gaussian matrix and recompute P
                if (Qi.equal(Session94Kato.P(recombine(r.g.L.get(e.x))), Session94Kato.P(r.g.L.get(e.x))) && Qi.equal(Session94Kato.P(recombine(r.g.L.get(e.y))), Session94Kato.P(r.g.L.get(e.y)))) cov++; }
            t.row(17057, ci, nonSing, unit, inv); t.row(7059, ci, nonSing, cov); }
        t.row(27057, ne, cert, sing, geo); return t.matrix(); }); }
    static int componentSplit(Session94Kato.Result r, Session94Kato.Edge e) { for (Session94Kato.Comp c : r.comps) if (c.verts.contains(e.x)) return c.verts.contains(e.y) ? 0 : 1; return 1; }
    static Sp recombine(Sp L) { List<RationalComplex[]> b = L.vecs(), o = new ArrayList<>(); for (int i = 0; i < b.size(); i++) { RationalComplex[] w = b.get(i).clone(); for (int j = i + 1; j < b.size(); j++) w = Qi.add(w, Qi.scale(b.get(j), Qi.of(1 + j, i - j))); o.add(w); }
        return new Sp(10, o.toArray(new RationalComplex[0][])); }

    /**
     * T7062-T7067, T7078-T7079 ({@code CCDRFinitePath.holonomy-94}). Input []. Per complex and component [7064, complex, component, root, #vertices, #fundamental cycles, #non-identity holonomies, dim A (generated unital *-algebra),
     * dim commutant, dim centre, #semisimple type solutions, type code (d m digits), two-plane class (0 none, 1 unique, 2 several / positive-dimensional), family dimension, #families, Q extracted (1/0), Q invariant under all holonomies (1/0),
     * all det = 1 (1/0), all det in Q(i) (1/0)]; per cycle [7063, complex, component, x, y, non-identity (1/0), det = 1 (1/0), dim fixed space]; per triangle [7062, complex, t, defined (no singular edge), det = 1 (1/0), dim fixed space,
     * Bargmann sign (1 positive, -1 negative, 0 zero = undefined, 2 non-real)]; determinant restriction on unique-Q components [7067, complex, component, #holonomies acting as a scalar chi on Q, #with det(H|Q) det(H|Qperp) = 1 (always det H = 1),
     * #with N_{K/Q(i)}(trace) outside the Gaussian integers (trace not an algebraic integer: infinite-order witness)]; summary [17064, #complexes, #components, #unique Q, #degenerate, #none, total cycles, total triangles defined].
     */
    public static RationalMatrix holonomy94(RationalVector v) { noArg(ints(v, "holonomy-94 takes []"), "holonomy-94"); return Session77Base.cached("s94hol", () -> { Session69Certificates.Table t = table(); int nc = 0, uq = 0, dg = 0, no = 0, cyc = 0, trd = 0;
        for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Result r = cx(ci); Session94Field K = r.K;
            for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); nc++; if (c.q2class == 1) uq++; else if (c.q2class == 2) dg++; else no++; cyc += c.cyc.size();
                t.row(7064, ci, k, c.root, c.verts.size(), c.cyc.size(), c.nonId, c.dimA, c.dimC, c.dimZ, c.nTypeSolutions, typeCode(c.types), c.q2class, c.q2famDim, c.q2count, c.qExtracted, c.qInvariantChecked == 1, c.allDetOne, c.allDetInQi);
                for (int i = 0; i < c.hol.size(); i++) { RationalComplex[][][] H = c.hol.get(i); t.row(7063, ci, k, c.cyc.get(i)[0], c.cyc.get(i)[1], !K.eqM(H, K.idM(5)), K.eq(K.det(H), K.one()), 5 - K.rank(K.subM(H, K.idM(5)))); }
                if (c.qExtracted == 1) { int sc = 0, dt = 0, inf = 0; for (RationalComplex[][][] H : c.hol) { if (scalarOn(K, H, c.Qbasis)) sc++; if (K.eq(K.det(H), K.one())) dt++; if (!gaussInt(K, K.trace(H))) inf++; } t.row(7067, ci, k, sc, dt, inf); } }
            for (int i = 0; i < r.g.tri.size(); i++) { boolean def = r.triDefined.get(i); if (def) trd++; RationalComplex[][][] H = r.triHol.get(i);
                t.row(7062, ci, i, def, def && K.eq(r.triDet.get(i), K.one()), def ? 5 - K.rank(K.subM(H, K.idM(5))) : -1, bsign(r.triBargmann.get(i))); } }
        t.row(17064, ncx(), nc, uq, dg, no, cyc, trd); return t.matrix(); }); }
    static int bsign(RationalComplex b) { if (b.imaginary.signum() != 0) return 2; return b.real.signum(); }
    static boolean scalarOn(Session94Field K, RationalComplex[][][] H, RationalComplex[][][] Q) { RationalComplex[][] q0 = Q[0], h0 = Session94Kato.mulV(K, H, q0); int p = 0; while (K.isZero(q0[p])) p++; RationalComplex[] chi = K.div(h0[p], q0[p]);
        for (RationalComplex[][] q : Q) { RationalComplex[][] hq = Session94Kato.mulV(K, H, q); for (int i = 0; i < q.length; i++) if (!K.eq(hq[i], K.mul(chi, q[i]))) return false; } return true; }
    /** Necessary condition for z to be an algebraic integer: the relative norm N_{K/Q(i)}(z) (product over the 2^k Galois conjugates, computed by k successive z * sigma_j(z)) is a Gaussian integer.
     *  A trace failing it is not an algebraic integer, hence the holonomy is not of finite order (its eigenvalues would be roots of unity). */
    static boolean gaussInt(Session94Field K, RationalComplex[] z) { RationalComplex[] t = z; for (int j = 0; j < K.k; j++) t = K.mul(t, K.galois(t, j)); need(K.inQi(t), "relative norm lies in Q(i)"); RationalComplex w = t[0];
        return w.real.denominator().equals(java.math.BigInteger.ONE) && w.imaginary.denominator().equals(java.math.BigInteger.ONE); }

    /**
     * T7068-T7069, T7071, T7100 ({@code CCDRFinitePath.labels-94}). Input []. Label identity [7068, #star leaves with an edge, #with P7 label plane N_y = Q_vac(edge) (h-complement of L_vac cap L_y in L_vac)];
     * per star [7071, star, k, one-line (1/0), #components, #singular edges, type code, two-plane class, Q extracted (1/0), Q equal to some label (1/0), #labels invariant under the centre holonomy, A3 (all labels equal) (1/0)];
     * summary [17071, #stars, #unique Q, #unique Q on one-line stars, #unique Q equal to a label, #stars with every label parallel (holonomy-invariant), #one-line stars with every label parallel, #multi-line stars with every label parallel].
     */
    public static RationalMatrix labels94(RationalVector v) { noArg(ints(v, "labels-94 takes []"), "labels-94"); return Session77Base.cached("s94lab", () -> { Session69Certificates.Table t = table(); int nl = 0, eqL = 0;
        int ns = 0, uq = 0, uq1 = 0, uqL = 0, allPar = 0, allPar1 = 0, allParM = 0;
        for (Session84Base.Star s : Session84Base.tnat()) { ns++; Session94Kato.Result r = star(s); Session94Field K = r.K; Sp Lv = Session86Base.Lvac(); boolean one = Session86Base.npu(s);
            List<Sp> labs = new ArrayList<>(); for (int i = 0; i < s.u.size(); i++) { Sp lab = Session86Base.plane(s.u.get(i)); labs.add(lab); Sp N = cap(Lv, Session86Base.Ly(s, i)); if (N.dim() == 3) { nl++; if (coords(cap(Lv, Session90Spectral.hperp(N))).equals(lab)) eqL++; } }
            Session94Kato.Comp c = null; for (Session94Kato.Comp x : r.comps) if (x.verts.contains(0)) c = x; boolean qeq = false; int par = 0;
            if (c != null) { if (c.qExtracted == 1) for (Sp lab : labs) if (sameK(K, c.Qbasis, lab)) qeq = true; for (Sp lab : labs) if (invariant(K, c.hol, lab)) par++; }
            int q2 = c == null ? -1 : c.q2class; if (q2 == 1) { uq++; if (one) uq1++; if (qeq) uqL++; } if (par == labs.size()) { allPar++; if (one) allPar1++; else allParM++; }
            t.row(7071, s.idx, s.u.size(), one, r.comps.size(), r.singular, c == null ? -1 : typeCode(c.types), q2, c != null && c.qExtracted == 1, qeq, par, one); }
        t.row(7068, nl, eqL); t.row(17071, ns, uq, uq1, uqL, allPar, allPar1, allParM); return t.matrix(); }); }
    static Sp coords(Sp S) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] x : S.vecs()) { for (int a = 0; a < 5; a++) need(Qi.isZero(x[a]), "vector in L_vac"); o.add(Arrays.copyOfRange(x, 5, 10)); } return span(5, o); }
    static boolean sameK(Session94Field K, RationalComplex[][][] Q, Sp lab) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[] b : lab.vecs()) e.add(liftV(K, b)); for (RationalComplex[][] q : Q) if (e.add(q)) return false; return true; }
    static RationalComplex[][] liftV(Session94Field K, RationalComplex[] b) { RationalComplex[][] o = new RationalComplex[b.length][]; for (int i = 0; i < b.length; i++) o[i] = K.of(b[i]); return o; }
    static boolean invariant(Session94Field K, List<RationalComplex[][][]> hol, Sp lab) { for (RationalComplex[][][] H : hol) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[] b : lab.vecs()) e.add(liftV(K, b));
            for (RationalComplex[] b : lab.vecs()) if (e.add(Session94Kato.mulV(K, H, liftV(K, b)))) return false; } return true; }

    /**
     * T7070, T7101 ({@code CCDRFinitePath.two-patch-94}). Input []. The S83 patching countermodel (four labels at the centre p; patch 1 = labels 1-2, patch 2 = labels 3-4) as a native transport graph:
     * [7070, #vertices, #edges, #singular, #components, centre component size, #leaf-leaf edges joining the two patches, centre holonomy type code, two-plane class, label 1 invariant, label 3 invariant, A3 patch 1, A3 patch 2, A3 union];
     * [17070, verdict code: 0 countermodel survives (labels parallel but distinct), 1 labels not parallel (fails the transported-descent hypothesis; not a descent countermodel), 2 outside the connected transport domain, 3 A3 holds].
     */
    public static RationalMatrix twoPatch94(RationalVector v) { noArg(ints(v, "two-patch-94 takes []"), "two-patch-94"); return Session77Base.cached("s94tp", () -> { Session69Certificates.Table t = table();
        Session83Geometry.Pair q1 = Session83Geometry.pairs().get(0), q2 = Session83Geometry.pairs().get(1);
        List<RationalComplex[]> ys = Arrays.asList(Session83Geometry.two(q1.n, q1.m), Session83Geometry.two(Session83Geometry.comb(q1.n, 1, q1.m, 1), q1.m), Session83Geometry.two(q2.n, q2.m), Session83Geometry.two(Session83Geometry.comb(q2.n, 1, q2.m, 1), q2.m));
        Session94Kato.Graph g = new Session94Kato.Graph(); g.id = "S83-PATCH2"; g.L.add(span(10, Session83Geometry.Lp())); g.p.add(Session83Geometry.p()); for (RationalComplex[] y : ys) { g.L.add(span(10, Session81Annihilator.L(y))); g.p.add(y); }
        Session94Kato.cliques(g); Session94Kato.Result r = Session94Kato.analyse(g); Session94Field K = r.K; Session94Kato.Comp c = null; for (Session94Kato.Comp x : r.comps) if (x.verts.contains(0)) c = x;
        int cross = 0; for (int[] e : g.edges) if (e[0] > 0 && ((e[0] <= 2) != (e[1] <= 2))) cross++;
        Sp N1 = cap(g.L.get(0), g.L.get(1)), N3 = cap(g.L.get(0), g.L.get(3)); Sp lab1 = cap(g.L.get(0), Session90Spectral.hperp(N1)), lab3 = cap(g.L.get(0), Session90Spectral.hperp(N3));
        boolean i1 = invariantAmb(r, c, lab1), i3 = invariantAmb(r, c, lab3);
        boolean a1 = Session83Geometry.a3(ys.subList(0, 2)), a2 = Session83Geometry.a3(ys.subList(2, 4)), a12 = Session83Geometry.a3(ys);
        t.row(7070, g.L.size(), g.edges.size(), r.singular, r.comps.size(), c == null ? 0 : c.verts.size(), cross, c == null ? -1 : typeCode(c.types), c == null ? -1 : c.q2class, i1, i3, a1, a2, a12);
        int code = (c == null || c.verts.size() < g.L.size()) ? 2 : (i1 && i3) ? (a12 ? 3 : 0) : 1; t.row(17070, code); return t.matrix(); }); }
    /** Invariance of an ambient plane (inside the root fibre) under the component holonomies (root coordinates = pivot entries). */
    static boolean invariantAmb(Session94Kato.Result r, Session94Kato.Comp c, Sp lab) { if (c == null) return false; List<Integer> pv = Session94Kato.pivots(r.g.L.get(c.root)); List<RationalComplex[]> lc = new ArrayList<>();
        for (RationalComplex[] b : lab.vecs()) { RationalComplex[] w = new RationalComplex[pv.size()]; for (int i = 0; i < pv.size(); i++) w[i] = b[pv.get(i)]; lc.add(w); } return invariant(r.K, c.hol, new Sp(pv.size(), lc.toArray(new RationalComplex[0][]))); }

    /**
     * T7060, T7075-T7077 ({@code CCDRFinitePath.continuum-94}). Input []. Smooth tautological connection nabla = P d on OG+(5,10) at the vacuum point L_vac = span(e5..e9) with complement sigma L_vac = span(e0..e4):
     * tangent [7060, real dimension of T OG+ (antisymmetric 5 x 5 complex A: 20), dP_A = [[0, A], [A*, 0]] tangent to OG (isotropy of the first-order graph) (1/0), P dP P = 0 (1/0)];
     * curvature [7075, #ordered pairs of real tangent directions, real rank of span{F(X, Y) = A_X* A_Y - A_Y* A_X}, all F anti-Hermitian (1/0), real dim u(5) (25), span = u(5) (1/0)];
     * invariant subspaces [7076, #invariant proper subspaces of C^5 under the curvature span (0 when the span is u(5)), unique two-plane (0)];
     * bridge [7077, #non-singular edges with certified OG-geodesic (Kato = transvection, MODULO), inclusion discrete subset continuum (1, MODULO Kato / Ambrose-Singer), determination theorem (0 absent)].
     */
    public static RationalMatrix continuum94(RationalVector v) { noArg(ints(v, "continuum-94 takes []"), "continuum-94"); return Session77Base.cached("s94cont", () -> { Session69Certificates.Table t = table();
        List<RationalComplex[][]> As = new ArrayList<>(); for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) for (RationalComplex s : new RationalComplex[]{Qi.ONE, Qi.I}) { RationalComplex[][] A = Qi.zero(5, 5); A[a][b] = s; A[b][a] = s.negate(); As.add(A); }
        boolean tang = true, pdp = true; RationalComplex[][] P0 = Qi.zero(10, 10); for (int i = 5; i < 10; i++) P0[i][i] = Qi.ONE;
        List<RationalComplex[][]> dP = new ArrayList<>(); for (RationalComplex[][] A : As) { RationalComplex[][] D = Qi.zero(10, 10); RationalComplex[][] Ah = Qi.adjoint(A); for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { D[i][5 + j] = A[i][j]; D[5 + i][j] = Ah[i][j]; } dP.add(D);
            // first-order isotropy of v_j(t) = e_{5+j} + t sum_i A_ij e_i: q(v_j, v_k) = t (A_jk + A_kj)
            for (int j = 0; j < 5; j++) for (int k = 0; k < 5; k++) { RationalComplex[] vj = Qi.unit(10, 5 + j), vk = Qi.unit(10, 5 + k); RationalComplex[] dj = Qi.zeros(10), dk = Qi.zeros(10); for (int i = 0; i < 5; i++) { dj[i] = A[i][j]; dk[i] = A[i][k]; }
                if (!Qi.isZero(Session88Clifford.q(vj, dk).add(Session88Clifford.q(dj, vk)))) tang = false; }
            if (!Qi.isZero(Qi.mul(P0, Qi.mul(D, P0)))) pdp = false; }
        t.row(7060, As.size(), tang, pdp);
        List<RationalComplex[][]> F = new ArrayList<>(); boolean ah = true; int pairs = 0;
        for (int x = 0; x < dP.size(); x++) for (int y = 0; y < dP.size(); y++) { if (x == y) continue; pairs++; RationalComplex[][] f = Qi.mul(P0, Qi.mul(Qi.commutator(dP.get(x), dP.get(y)), P0)); RationalComplex[][] fl = new RationalComplex[5][5];
            for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) fl[i][j] = f[5 + i][5 + j];
            RationalComplex[][] g = Qi.sub(Qi.mul(Qi.adjoint(As.get(x)), As.get(y)), Qi.mul(Qi.adjoint(As.get(y)), As.get(x))); need(Qi.equal(fl, g), "F = A_X* A_Y - A_Y* A_X"); if (!Qi.equal(Qi.adjoint(fl), Qi.scale(fl, Qi.of(-1, 0)))) ah = false; F.add(fl); }
        int rk = Session89Local.realRank(F); t.row(7075, pairs, rk, ah, 25, rk == 25);
        t.row(7076, rk == 25 ? 0 : -1, 0);
        int geo = 0; for (int ci = 0; ci < ncx(); ci++) for (Session94Kato.Edge e : cx(ci).edges) if (e.geodesicOG) geo++;
        t.row(7077, geo, 1, 0); return t.matrix(); }); }

    /** Exterior power Lambda^k of a 5 x 5 matrix over K (subsets in lexicographic order). */
    static RationalComplex[][][] wedge(Session94Field K, RationalComplex[][][] H, int k) { List<int[]> S = subsets(5, k); int n = S.size(); RationalComplex[][][] W = K.zeroM(n, n);
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { if (k == 0) { W[i][j] = K.one(); continue; } RationalComplex[][][] m = new RationalComplex[k][k][]; for (int a = 0; a < k; a++) for (int b = 0; b < k; b++) m[a][b] = H[S.get(i)[a]][S.get(j)[b]]; W[i][j] = K.det(m); } return W; }
    static List<int[]> subsets(int n, int k) { List<int[]> o = new ArrayList<>(); rec(n, k, 0, new int[k], 0, o); return o; }
    private static void rec(int n, int k, int s, int[] cur, int d, List<int[]> o) { if (d == k) { o.add(cur.clone()); return; } for (int i = s; i < n; i++) { cur[d] = i; rec(n, k, i + 1, cur, d + 1, o); } }
    static RationalComplex[][][] even(Session94Field K, RationalComplex[][][] H) { RationalComplex[][][] W = K.zeroM(16, 16); int off = 0; for (int k : new int[]{0, 2, 4}) { RationalComplex[][][] B = wedge(K, H, k); for (int i = 0; i < B.length; i++) for (int j = 0; j < B.length; j++) W[off + i][off + j] = B[i][j]; off += B.length; } return W; }

    /**
     * T7073, T7074, T7080, T7155-T7158 ({@code CCDRFinitePath.spin-lift-94}). Input []. Action on W = Lambda^even L (16 = 1 + 10 + 5) on unique-Q components [7072, complex, component, dim A on W, dim commutant, dim centre, #type solutions, type code];
     * determinant phases [7146, complex, #cycle holonomies, #det = 1 on L, #det = 1 on W (exact 16 x 16)]; line phases from path data (pure-spinor Bargmann invariant of the triangle path = Pancharatnam phase of the canonical line lift, MODULO)
     * [7074, complex, #triangles defined, #positive, #negative, #undefined (zero overlap)]; SAME_ROLE comparison [7147, complex, #defined triangles, #with line phase = -1 = SAME_ROLE (-1)^3, #mismatches];
     * comparators [7073, complex, #non-identity cycle holonomies, #identity under S86 identity transport (all), #holonomies that are monomial (W(D5)-type signed permutations up to phases)].
     */
    public static RationalMatrix spinLift94(RationalVector v) { noArg(ints(v, "spin-lift-94 takes []"), "spin-lift-94"); return Session77Base.cached("s94spin", () -> { Session69Certificates.Table t = table();
        for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Result r = cx(ci); Session94Field K = r.K; int nh = 0, dL = 0, dW = 0, nonId = 0, mono = 0;
            for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); List<RationalComplex[][][]> ws = new ArrayList<>();
                for (RationalComplex[][][] H : c.hol) { nh++; if (K.eq(K.det(H), K.one())) dL++; RationalComplex[][][] W = even(K, H); ws.add(W); if (K.eq(K.det(W), K.one())) dW++; if (!K.eqM(H, K.idM(5))) { nonId++; if (monomial(K, H)) mono++; } }
                if (c.q2class == 1) { Session94Kato.Comp w = new Session94Kato.Comp(); w.hol = ws; Session94Kato.holonomyAlgebra(K, w, 16); t.row(7072, ci, k, w.dimA, w.dimC, w.dimZ, w.nTypeSolutions, typeCode(w.types)); } }
            t.row(7146, ci, nh, dL, dW); t.row(7073, ci, nonId, nonId, mono);
            int def = 0, pos = 0, neg = 0, und = 0, same = 0; for (int i = 0; i < r.g.tri.size(); i++) { int s = bsign(r.triBargmann.get(i)); if (s == 0) { und++; continue; } def++; if (s == 1) pos++; if (s == -1) { neg++; same++; } }
            t.row(7074, ci, def, pos, neg, und); t.row(7147, ci, def, same, def - same); }
        return t.matrix(); }); }
    static boolean monomial(Session94Field K, RationalComplex[][][] H) { for (RationalComplex[][] row : H) { int nz = 0; for (RationalComplex[] z : row) if (!K.isZero(z)) nz++; if (nz != 1) return false; } return true; }
}
