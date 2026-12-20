package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 95 Block B (T7226-T7247): the graph-holonomy *-algebra on the S91/S94 transport graphs. Carrier and groupoid checks (inverse, unitarity, triangle curvature, path independence),
 * the certified Wedderburn decomposition of every component's holonomy *-algebra ({@link Session95Wedderburn}), the invariant-two-plane variety by Rule 128 with exact tangent-space
 * checks, the central projector lattice, the functorial representations Lambda^2 L, Lambda^even L and Lbar, basepoint re-rooting, inter-component gluing data, and the Dirichlet label energy
 * on components and on the 84 P7 stars. Every number is computed; no plane, type or verdict is an input (Rules 117-121, 128).
 */
public final class Session95Holonomy {
    private Session95Holonomy() {}
    /** Declared dimension of u(1) (Rule 121 allow-list). */
    static final int U1_DIM = 1;
    static int ncx() { return Session91Base.cxs().size(); }
    static Session94Kato.Result cx(int ci) { return Session94Kato.analyse(Session94Kato.complexGraph(ci)); }

    /** Hermitian Gram matrix of h in the rref basis of L (h(x, y) = x^dagger G y in pivot coordinates). */
    static RationalComplex[][][] gram(Session94Field K, Sp L) { List<RationalComplex[]> B = L.vecs(); int d = B.size(); RationalComplex[][][] G = K.zeroM(d, d);
        for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) G[i][j] = K.of(Session94Kato.herm(B.get(i), B.get(j))); return G; }
    static final Map<String, Session95Wedderburn.Cert> WC = new HashMap<>();
    static synchronized Session95Wedderburn.Cert cert(Session94Kato.Result r, Session94Kato.Comp c) { return WC.computeIfAbsent(r.g.id + "#" + c.root, k -> Session95Wedderburn.certify(r.K, new ArrayList<>(c.hol), gram(r.K, r.g.L.get(c.root)))); }
    static int typeCode(List<int[]> types) { int c = 0; for (int[] t : types) c = c * 100 + t[0] * 10 + t[1]; return c; }
    static List<int[]> sorted(List<int[]> t) { List<int[]> o = new ArrayList<>(); for (int[] x : t) o.add(x.clone()); o.sort((x, y) -> x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]); return o; }
    /** Every (complex, component) pair. */
    static List<int[]> comps() { List<int[]> o = new ArrayList<>(); for (int ci = 0; ci < ncx(); ci++) for (int k = 0; k < cx(ci).comps.size(); k++) o.add(new int[]{ci, k}); return o; }

    // ------------------------------------------------------------------------------------------------------------------------------------------ T7226-T7230
    /**
     * T7226-T7230 ({@code CCDRFinitePath.groupoid-95}). Input []. Carrier per complex [7226, complex, #vertices, #edges, #singular edges, #triangles, every fibre 5-dimensional with h positive (1/0)];
     * groupoid [7227, complex, #components, #non-singular oriented edges, #with U_yx U_xy = P_x (inverse), #triangles both bracketings equal (associativity)];
     * unitarity [7228, complex, #non-singular edges, #U*U = P_x and UU* = P_y]; curvature [7229, complex, #defined triangles, #flat triangles (holonomy = identity), #fundamental cycles,
     * #identity cycle holonomies, path independent (1/0)]; holonomy generators per component [7230, complex, component, root, #vertices, #cycles, #non-identity, all det in Q(i), all det = 1];
     * summaries [17226, #complexes, #vertices, #edges, #singular, #triangles] and [17230, #components, #cycles, #non-identity generators, #path-independent components].
     */
    public static RationalMatrix groupoid95(RationalVector v) { noArg(ints(v, "groupoid-95 takes []"), "groupoid-95"); return Session77Base.cached("s95grp", () -> { Session69Certificates.Table t = table();
        int nV = 0, nE = 0, nS = 0, nT = 0, nC = 0, nCyc = 0, nNon = 0, nPI = 0;
        for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Result r = cx(ci); Session94Field K = r.K; Session94Kato.Graph g = r.g; boolean fib = true;
            for (Sp L : g.L) { if (L.dim() != 5) fib = false; for (RationalComplex[] b : Session91Base.hgs(L.vecs())) if (Session94Kato.herm(b, b).real.signum() <= 0) fib = false; }
            t.row(7226, ci, g.L.size(), g.edges.size(), r.singular, g.tri.size(), fib); nV += g.L.size(); nE += g.edges.size(); nS += r.singular; nT += g.tri.size();
            int ns = 0, inv = 0, uni = 0; Map<String, RationalComplex[][][]> U = new HashMap<>();
            for (Map.Entry<String, Session94Kato.Edge> en : r.byKey.entrySet()) if (!en.getValue().singular) U.put(en.getKey(), Session94Kato.U(K, en.getValue()));
            for (Session94Kato.Edge e : r.edges) { if (e.singular) continue; for (int dir = 0; dir < 2; dir++) { int x = dir == 0 ? e.x : e.y, y = dir == 0 ? e.y : e.x; ns++;
                    RationalComplex[][][] Px = K.lift(Session94Kato.P(g.L.get(x))), Py = K.lift(Session94Kato.P(g.L.get(y))), Uxy = K.mulM(U.get(Session94Kato.key(x, y)), Px), Uyx = K.mulM(U.get(Session94Kato.key(y, x)), Py);
                    if (K.eqM(K.mulM(Uyx, Uxy), Px)) inv++; if (K.eqM(K.mulM(K.adj(Uxy), Uxy), Px) && K.eqM(K.mulM(Uxy, K.adj(Uxy)), Py)) uni++; } }
            int assoc = 0, defT = 0, flat = 0;
            for (int i = 0; i < g.tri.size(); i++) { int[] tr = g.tri.get(i); if (!r.triDefined.get(i)) continue; defT++; RationalComplex[][][] a = U.get(Session94Kato.key(tr[0], tr[1])), b = U.get(Session94Kato.key(tr[1], tr[2])), c = U.get(Session94Kato.key(tr[2], tr[0]));
                if (K.eqM(K.mulM(K.mulM(c, b), a), K.mulM(c, K.mulM(b, a)))) assoc++; if (K.eqM(r.triHol.get(i), K.idM(5))) flat++; }
            int cyc = 0, idc = 0; for (Session94Kato.Comp c : r.comps) { cyc += c.cyc.size(); idc += c.cyc.size() - c.nonId; }
            t.row(7227, ci, r.comps.size(), ns, inv, assoc); t.row(7228, ci, ns, uni); t.row(7229, ci, defT, flat, cyc, idc, cyc == idc);
            for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); nC++; nCyc += c.cyc.size(); nNon += c.nonId; if (c.nonId == 0) nPI++;
                t.row(7230, ci, k, c.root, c.verts.size(), c.cyc.size(), c.nonId, c.allDetInQi, c.allDetOne); } }
        t.row(17226, ncx(), nV, nE, nS, nT); t.row(17230, nC, nCyc, nNon, nPI); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------------------------------------ T7231-T7235
    /**
     * T7231-T7235 ({@code CCDRFinitePath.wedderburn-95}). Input []. Per component: [7231, complex, component, dim A (products), dim A (products and h-adjoints), closed under * (1/0)];
     * [7232, complex, component, dim commutant, dim centre]; [7233, complex, component, #central idempotents, e^2 = e (1/0), central (1/0), pairwise orthogonal (1/0), sum = 1 (1/0), e* = e (1/0),
     * #quadratic factors split over K]; [7234, complex, component, #blocks, matrix units in profile (1/0), matrix units certified (1/0), certified type code (sum n*10 + m in base 100)];
     * [7235, complex, component, S94 inferred type code, S95 certified type code, equal (1/0), dim A = sum n_i^2 (1/0), dim L = sum n_i m_i (1/0), dim A' = sum m_i^2 (1/0), dim Z = #blocks (1/0)];
     * quadratic-path control on a synthetic algebra over Q(i) generated by the h-self-adjoint [[0,1],[1,1]] (eigenvalues (1 +- sqrt 5)/2, delta = 5/4 not a square in Q(i)) [27233, #blocks, all identities (1/0), blocks quadratic (1/0)];
     * summary [17235, #components, #fully certified, #reconciled with S94].
     */
    public static RationalMatrix wedderburn95(RationalVector v) { noArg(ints(v, "wedderburn-95 takes []"), "wedderburn-95"); return Session77Base.cached("s95wed", () -> { Session69Certificates.Table t = table(); int n = 0, ok = 0, rec = 0;
        for (int[] cc : comps()) { Session94Kato.Result r = cx(cc[0]); Session94Kato.Comp c = r.comps.get(cc[1]); Session95Wedderburn.Cert w = cert(r, c); n++;
            boolean allU = true, inP = true; for (Session95Wedderburn.Block b : w.blocks) { if (!b.unitsInProfile) inP = false; if (!b.unitsOK) allU = false; }
            boolean ids = w.idemOK && w.centralOK && w.orthoOK && w.sumOK && w.selfAdjOK; int sA = 0, sL = 0, sC = 0; for (Session95Wedderburn.Block b : w.blocks) { sA += b.n * b.n; sL += b.n * b.m; sC += b.m * b.m; }
            t.row(7231, cc[0], cc[1], w.dimA, w.dimAstar, w.closedUnderStar); t.row(7232, cc[0], cc[1], w.dimC, w.dimZ);
            t.row(7233, cc[0], cc[1], w.blocks.size(), w.idemOK, w.centralOK, w.orthoOK, w.sumOK, w.selfAdjOK, w.splitQuadratics);
            t.row(7234, cc[0], cc[1], w.blocks.size(), inP, allU, typeCode(w.types()));
            boolean eq = typeCode(sorted(c.types)) == typeCode(w.types());
            t.row(7235, cc[0], cc[1], typeCode(sorted(c.types)), typeCode(w.types()), eq, sA == w.dimAstar, sL == w.d, sC == w.dimC, w.blocks.size() == w.dimZ);
            if (ids && !w.blocked && inP && allU && w.closedUnderStar && sA == w.dimAstar && sL == w.d && sC == w.dimC) ok++; if (eq) rec++; }
        Session94Field K = Session94Field.fromRadicands(new ArrayList<>()); RationalComplex[][][] g = K.zeroM(2, 2); g[0][1] = K.one(); g[1][0] = K.one(); g[1][1] = K.one();
        Session95Wedderburn.Cert q = Session95Wedderburn.certify(K, Collections.singletonList(g), K.idM(2)); boolean allQ = !q.blocks.isEmpty(); for (Session95Wedderburn.Block b : q.blocks) if (!b.quadratic) allQ = false;
        t.row(27233, q.blocks.size(), q.idemOK && q.centralOK && q.orthoOK && q.sumOK && q.selfAdjOK, allQ);
        t.row(17235, n, ok, rec); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------------------------------------ helpers for T7236-T7240
    /** h-orthogonal projector onto span of the columns (vectors of length d over K). */
    static RationalComplex[][][] hproj(Session94Field K, RationalComplex[][][] G, List<RationalComplex[][]> B) { int d = G.length, k = B.size(); RationalComplex[][][] M = K.zeroM(k, k);
        for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) M[i][j] = Session95Wedderburn.h(K, G, B.get(i), B.get(j)); RationalComplex[][][] Mi = Session95Wedderburn.inv(K, M);
        RationalComplex[][][] P = K.zeroM(d, d); RationalComplex[][][] BG = K.zeroM(k, d); for (int i = 0; i < k; i++) for (int j = 0; j < d; j++) { RationalComplex[] s = K.zero(); for (int a = 0; a < d; a++) s = K.add(s, K.mul(K.conj(B.get(i)[a]), G[a][j])); BG[i][j] = s; }
        for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) { RationalComplex[] s = K.zero(); for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) s = K.add(s, K.mul(K.mul(B.get(i)[a], Mi[i][j]), BG[j][b])); P[a][b] = s; } return P; }
    static List<RationalComplex[][]> range(Session94Field K, RationalComplex[][][] e) { int d = e.length; Session94Kato.Ech E = new Session94Kato.Ech(K); List<RationalComplex[][]> o = new ArrayList<>();
        for (int j = 0; j < d; j++) { RationalComplex[][] col = new RationalComplex[d][]; for (int i = 0; i < d; i++) col[i] = e[i][j]; if (E.add(col.clone())) o.add(col); } return o; }
    /** dim Hom_A(W, W^perp) = dim {X = P_perp Y P_W : [X, g] = 0 for all generators and adjoints}. */
    static int tangentDim(Session94Field K, Session95Wedderburn.Cert w, RationalComplex[][][] PW) { int d = w.d; RationalComplex[][][] Pp = K.subM(K.idM(d), PW); List<RationalComplex[][][]> S = new ArrayList<>(); Session94Kato.Ech E = new Session94Kato.Ech(K);
        for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) { RationalComplex[][][] Y = K.zeroM(d, d); Y[i][j] = K.one(); RationalComplex[][][] X = K.mulM(Pp, K.mulM(Y, PW)); if (E.add(K.flat(X))) S.add(X); }
        List<RationalComplex[][][]> gs = new ArrayList<>(); for (RationalComplex[][][] g : w.gens) { gs.add(g); gs.add(Session95Wedderburn.star(K, g, w.G, w.Gi)); }
        if (S.isEmpty()) return 0; int rows = gs.size() * d * d; RationalComplex[][][] M = K.zeroM(Math.max(rows, 1), S.size());
        for (int j = 0; j < S.size(); j++) { int r0 = 0; for (RationalComplex[][][] g : gs) { RationalComplex[][][] cm = K.subM(K.mulM(S.get(j), g), K.mulM(g, S.get(j))); for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) M[r0++][j] = cm[a][b]; } }
        return K.kernel(M, S.size()).size(); }
    static boolean invariant(Session94Field K, List<RationalComplex[][][]> gens, List<RationalComplex[][]> B) { for (RationalComplex[][][] H : gens) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[][] b : B) e.add(b.clone());
            for (RationalComplex[][] b : B) if (e.add(Session94Kato.mulV(K, H, b))) return false; } return true; }
    /** Sample point of the variety component d: the first d_i range vectors of each n_i = 1 block, the whole range of an n_i &gt; 1 block with d_i = m_i = 1 (K-rational blocks only). */
    static List<RationalComplex[][]> sample(Session94Field K, Session95Wedderburn.Cert w, int[] dv) { List<RationalComplex[][]> W = new ArrayList<>();
        for (int i = 0; i < w.blocks.size(); i++) { Session95Wedderburn.Block b = w.blocks.get(i); if (dv[i] == 0) continue; if (b.quadratic) return null; List<RationalComplex[][]> R = range(K, b.e0);
            if (b.n == 1) W.addAll(R.subList(0, dv[i])); else if (b.m == 1) W.addAll(R); else return null; } return W; }
    /** Block list in the order of {@link Session95Wedderburn.Cert#types()} is not needed: variety() is taken over the certificate's block order. */
    static List<int[]> blockTypes(Session95Wedderburn.Cert w) { List<int[]> o = new ArrayList<>(); for (Session95Wedderburn.Block b : w.blocks) o.add(new int[]{b.n, b.m}); return o; }

    /** Exterior power Lambda^k of a d x d matrix in the basis of increasing k-subsets (minors). */
    static RationalComplex[][][] wedge(Session94Field K, RationalComplex[][][] H, int k) { int d = H.length; List<int[]> S = subsets(d, k); int n = S.size(); RationalComplex[][][] M = K.zeroM(n, n);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { if (k == 0) { M[a][b] = K.one(); continue; } RationalComplex[][][] sub = K.zeroM(k, k); for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) sub[i][j] = H[S.get(a)[i]][S.get(b)[j]]; M[a][b] = K.det(sub); } return M; }
    static List<int[]> subsets(int d, int k) { List<int[]> o = new ArrayList<>(); sub(d, k, 0, new int[k], 0, o); return o; }
    private static void sub(int d, int k, int s, int[] cur, int i, List<int[]> o) { if (i == k) { o.add(cur.clone()); return; } for (int x = s; x < d; x++) { cur[i] = x; sub(d, k, x + 1, cur, i + 1, o); } }
    static RationalComplex[][][] blockDiag(Session94Field K, List<RationalComplex[][][]> bs) { int n = 0; for (RationalComplex[][][] b : bs) n += b.length; RationalComplex[][][] M = K.zeroM(n, n); int o = 0;
        for (RationalComplex[][][] b : bs) { for (int i = 0; i < b.length; i++) for (int j = 0; j < b.length; j++) M[o + i][o + j] = b[i][j]; o += b.length; } return M; }
    static RationalComplex[][][] conjM(Session94Field K, RationalComplex[][][] X) { RationalComplex[][][] M = K.zeroM(X.length, X.length); for (int i = 0; i < X.length; i++) for (int j = 0; j < X.length; j++) M[i][j] = K.conj(X[i][j]); return M; }
    /** Functorial representation: 1 = Lambda^2 L, 2 = Lambda^even L (Lambda^0 + Lambda^2 + Lambda^4), 3 = Lbar. */
    static RationalComplex[][][] functor(Session94Field K, int rep, RationalComplex[][][] X) { if (rep == 1) return wedge(K, X, 2); if (rep == 3) return conjM(K, X);
        return blockDiag(K, Arrays.asList(wedge(K, X, 0), wedge(K, X, 2), wedge(K, X, 4))); }

    /** Basepoint re-rooting: the same complex with vertex labels permuted so that the BFS root of the component becomes the given vertex (new graph id). */
    static Session94Kato.Graph reroot(Session94Kato.Graph g, int newRoot) { int n = g.L.size(); int[] perm = new int[n]; perm[newRoot] = 0; int k = 1; for (int x = 0; x < n; x++) if (x != newRoot) perm[x] = k++;
        Session94Kato.Graph h = new Session94Kato.Graph(); h.id = g.id + "#ROOT" + newRoot; Sp[] L = new Sp[n]; RationalComplex[][] p = new RationalComplex[n][]; for (int x = 0; x < n; x++) { L[perm[x]] = g.L.get(x); p[perm[x]] = g.p.get(x); }
        h.L.addAll(Arrays.asList(L)); h.p.addAll(Arrays.asList(p)); for (int[] e : g.edges) { int a = perm[e[0]], b = perm[e[1]]; h.edges.add(new int[]{Math.min(a, b), Math.max(a, b)}); }
        for (int[] tr : g.tri) { int[] q = {perm[tr[0]], perm[tr[1]], perm[tr[2]]}; Arrays.sort(q); h.tri.add(q); } return h; }

    // ------------------------------------------------------------------------------------------------------------------------------------------ T7236-T7240
    /**
     * T7236-T7240 ({@code CCDRFinitePath.hhold-95}). Input []. Rule 128 (k = 2) from the certified (n_i, m_i): [7236, complex, component, #variety components, maximal dimension, unique point (1/0), S94 class
     * (0 none, 1 unique, 2 family, -1 unresolved), S95 class, agree (1/0)]; tangent checks [7237, complex, component, #variety components with a K-rational sample point, #with dim Hom_A(W, W^perp) = component
     * dimension, #sample planes invariant, unique Q equals the S94 extracted Q (1/0, -1 n/a)]; projector lattice [7238, complex, component, #central idempotents, #central projectors (2^blocks), #rank-2 central
     * projectors, #rank-2 dimension vectors of projectors in A (sum n'_i m_i = 2, n'_i &lt;= n_i), #rank-2 variety components (projectors in A')]; functorial [7239, complex, component, representation
     * (1 Lambda^2, 2 Lambda^even, 3 Lbar), dimension, dim A, dim A', dim Z, #certified central idempotents, matrix units in profile (1/0), certified type code (-1 if blocked)]; re-rooting [7240, complex,
     * component, new root, dim A equal, dim A' equal, dim Z equal, certified types equal, variety class equal] (all 1/0); summary [17236, #components, #agree, #unique, #family, #none].
     */
    public static RationalMatrix hhold95(RationalVector v) { noArg(ints(v, "hhold-95 takes []"), "hhold-95"); return Session77Base.cached("s95hh", () -> { Session69Certificates.Table t = table(); int n = 0, ag = 0, nu = 0, nf = 0, nn = 0;
        for (int[] cc : comps()) { Session94Kato.Result r = cx(cc[0]); Session94Field K = r.K; Session94Kato.Comp c = r.comps.get(cc[1]); Session95Wedderburn.Cert w = cert(r, c); n++;
            List<int[]> bt = blockTypes(w); int[] cl = Session95Wedderburn.classify(bt, 2); int s95 = cl[0] == 0 ? 0 : cl[2] == 1 ? 1 : 2; boolean agree = s95 == c.q2class; if (agree) ag++; if (s95 == 0) nn++; else if (s95 == 1) nu++; else nf++;
            t.row(7236, cc[0], cc[1], cl[0], cl[1], cl[2], c.q2class, s95, agree);
            int rat = 0, tan = 0, invc = 0; int qeq = -1; for (int[] dv : Session95Wedderburn.variety(bt, 2)) { List<RationalComplex[][]> W = sample(K, w, dv); if (W == null) continue; rat++;
                if (tangentDim(K, w, hproj(K, w.G, W)) == dv[dv.length - 1]) tan++; List<RationalComplex[][][]> gs = new ArrayList<>(w.gens); if (invariant(K, gs, W)) invc++;
                if (cl[2] == 1) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[][] b : W) e.add(b.clone()); boolean same = c.Qbasis != null; if (same) for (RationalComplex[][] q : c.Qbasis) if (e.add(q.clone())) same = false; qeq = same ? 1 : 0; } }
            int rk2c = 0, nb = w.blocks.size(); for (int mask = 0; mask < (1 << nb); mask++) { int rk = 0; for (int i = 0; i < nb; i++) if ((mask >> i & 1) == 1) rk += w.blocks.get(i).rank; if (rk == 2) rk2c++; }
            int rk2A = countVec(bt, 0, 0, true), rk2Ap = Session95Wedderburn.variety(bt, 2).size();
            t.row(7237, cc[0], cc[1], rat, tan, invc, qeq); t.row(7238, cc[0], cc[1], nb, 1 << nb, rk2c, rk2A, rk2Ap);
            for (int rep = 1; rep <= 3; rep++) { List<RationalComplex[][][]> gs = new ArrayList<>(); for (RationalComplex[][][] H : c.hol) gs.add(functor(K, rep, H)); RationalComplex[][][] Gf = functor(K, rep, w.G);
                if (rep == 3) Gf = conjM(K, w.G); Session95Wedderburn.Cert f = Session95Wedderburn.certify(K, gs, Gf); boolean inP = !f.blocked; for (Session95Wedderburn.Block b : f.blocks) if (!b.unitsInProfile) inP = false;
                t.row(7239, cc[0], cc[1], rep, f.d, f.dimAstar, f.dimC, f.dimZ, f.blocked ? 0 : f.blocks.size(), inP, f.blocked ? -1 : typeCode(f.types())); }
            if (c.verts.size() > 1) { int nr = c.verts.get(c.verts.size() - 1); Session94Kato.Result r2 = Session94Kato.analyse(reroot(r.g, nr)); Session94Kato.Comp c2 = null; for (Session94Kato.Comp x : r2.comps) if (x.root == 0) c2 = x;
                Session95Wedderburn.Cert w2 = cert(r2, c2); int[] cl2 = Session95Wedderburn.classify(blockTypes(w2), 2);
                t.row(7240, cc[0], cc[1], nr, w2.dimAstar == w.dimAstar, w2.dimC == w.dimC, w2.dimZ == w.dimZ, typeCode(w2.types()) == typeCode(w.types()), cl2[0] == cl[0] && cl2[2] == cl[2]); } }
        t.row(17236, n, ag, nu, nf, nn); return t.matrix(); }); }
    /** Number of dimension vectors n' (0 &lt;= n'_i &lt;= n_i) with sum n'_i m_i = 2 (rank-2 projectors in A up to unitary conjugation in A). */
    static int countVec(List<int[]> t, int i, int acc, boolean top) { if (acc > 2) return 0; if (i == t.size()) return acc == 2 ? 1 : 0; int s = 0; for (int x = 0; x <= t.get(i)[0]; x++) s += countVec(t, i + 1, acc + x * t.get(i)[1], false); return s; }

    // ------------------------------------------------------------------------------------------------------------------------------------------ T7241-T7243
    /**
     * T7241-T7243 ({@code CCDRFinitePath.gluing-95}). Input []. Fibre coincidences [7241, #vertex fibres, #distinct fibres, #fibres shared by two or more complexes, #component pairs (different complexes)
     * sharing a fibre, #non-singular edges joining different components (native gluing transports), #singular edges joining different components]; unique-Q components [7242, complex a, complex b, root
     * fibres equal (1/0), dim(L_a cap L_b), Q_a = Q_b in the ambient C^10 (1/0), dim(Q_a cap Q_b)]; shared-fibre gluing (see {@link #union}) [17243, mode (0 listed edges, 1 clique closure), #vertices,
     * #edges, #triangles, #components, #field generators, largest component size, its #cycles, #non-identity holonomies, dim A, certified type code, two-plane class (0 none, 1 unique, 2 family),
     * both unique-Q roots inside (1/0)]; verdict [7243, code (0 GLUING[absent]: no native transport joins components; 1 present and a unique Q survives; 2 present and the glued holonomy leaves no
     * unique invariant two-plane), #components, #component pairs sharing a fibre].
     */
    public static RationalMatrix gluing95(RationalVector v) { noArg(ints(v, "gluing-95 takes []"), "gluing-95"); return Session77Base.cached("s95glu", () -> { Session69Certificates.Table t = table();
        Map<String, Set<String>> at = new LinkedHashMap<>(); int nv = 0; for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Result r = cx(ci); for (int k = 0; k < r.comps.size(); k++) for (int x : r.comps.get(k).verts) { nv++; at.computeIfAbsent(r.g.L.get(x).key, z -> new TreeSet<>()).add(ci + ":" + k); } }
        Set<String> pairs = new TreeSet<>(); int shared = 0; for (Set<String> s : at.values()) { Set<Integer> cxSet = new TreeSet<>(); for (String a : s) cxSet.add(Integer.parseInt(a.split(":")[0])); if (cxSet.size() > 1) shared++;
            for (String a : s) for (String b : s) if (a.compareTo(b) < 0 && !a.split(":")[0].equals(b.split(":")[0])) pairs.add(a + "|" + b); }
        int glue = 0, singJoin = 0; for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Result r = cx(ci); for (Session94Kato.Edge e : r.edges) { int ca = -1, cb = -1; for (int k = 0; k < r.comps.size(); k++) { if (r.comps.get(k).verts.contains(e.x)) ca = k; if (r.comps.get(k).verts.contains(e.y)) cb = k; }
                if (ca != cb) { if (e.singular) singJoin++; else glue++; } } }
        t.row(7241, nv, at.size(), shared, pairs.size(), glue, singJoin);
        List<int[]> uq = new ArrayList<>(); for (int[] cc : comps()) if (cx(cc[0]).comps.get(cc[1]).q2class == 1) uq.add(cc);
        for (int i = 0; i < uq.size(); i++) for (int j = i + 1; j < uq.size(); j++) { Session94Kato.Result ra = cx(uq.get(i)[0]), rb = cx(uq.get(j)[0]); Session94Kato.Comp a = ra.comps.get(uq.get(i)[1]), b = rb.comps.get(uq.get(j)[1]);
            Sp La = ra.g.L.get(a.root), Lb = rb.g.L.get(b.root); boolean same = La.key.equals(Lb.key); int capd = Session86Base.cap(La, Lb).dim(); int qeq = -1, qcap = -1;
            if (a.Qbasis != null && b.Qbasis != null) { List<Rational> rad = new ArrayList<>(); for (java.math.BigInteger q : ra.K.p) rad.add(Rational.of(q)); for (java.math.BigInteger q : rb.K.p) rad.add(Rational.of(q)); Session94Field K = Session94Field.fromRadicands(rad);
                List<RationalComplex[][]> Qa = amb(K, ra.K, La, a.Qbasis), Qb = amb(K, rb.K, Lb, b.Qbasis); Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[][] q : Qa) e.add(q); int da = e.dim(); for (RationalComplex[][] q : Qb) e.add(q);
                qcap = da + Qb.size() - e.dim(); qeq = qcap == 2 && da == 2 ? 1 : 0; }
            t.row(7242, uq.get(i)[0], uq.get(j)[0], same, capd, qeq, qcap); }
        int code = glue == 0 ? 0 : 1;
        for (int mode = 0; mode < 2; mode++) { Session94Kato.Graph u = union(mode == 1); Session94Kato.Result r = Session94Kato.analyse(u); Session94Kato.Comp big = r.comps.get(0); for (Session94Kato.Comp c : r.comps) if (c.verts.size() > big.verts.size()) big = c;
            Session95Wedderburn.Cert w = cert(r, big); int[] cl = Session95Wedderburn.classify(blockTypes(w), 2); int cls = cl[0] == 0 ? 0 : cl[2] == 1 ? 1 : 2; boolean bothRoots = true;
            for (int[] cc : comps()) if (cx(cc[0]).comps.get(cc[1]).q2class == 1) { String k = cx(cc[0]).g.L.get(cx(cc[0]).comps.get(cc[1]).root).key; boolean in = false; for (int x : big.verts) if (u.L.get(x).key.equals(k)) in = true; if (!in) bothRoots = false; }
            t.row(17243, mode, u.L.size(), u.edges.size(), u.tri.size(), r.comps.size(), r.K.p.length, big.verts.size(), big.cyc.size(), big.nonId, w.dimAstar, typeCode(w.types()), cls, bothRoots); if (mode == 0 && cls != 1) code = 2; }
        t.row(7243, code, comps().size(), pairs.size()); return t.matrix(); }); }
    /**
     * Shared-fibre gluing: vertices of different complexes with the same fibre L are the same point of OG+(5,10) and are identified. mode false: union of the listed complex edges and triangles
     * (native Kato transports between listed neighbours); mode true: every pair with dim(L cap L') = 3 (clique closure, as for star graphs).
     */
    static Session94Kato.Graph union(boolean clique) { Session94Kato.Graph u = new Session94Kato.Graph(); u.id = clique ? "S95-UNION-CLIQUE" : "S95-UNION-LISTED"; Map<String, Integer> idx = new LinkedHashMap<>(); Set<String> ek = new TreeSet<>(), tk = new TreeSet<>();
        for (int ci = 0; ci < ncx(); ci++) { Session94Kato.Graph g = Session94Kato.complexGraph(ci); int[] m = new int[g.L.size()];
            for (int x = 0; x < g.L.size(); x++) { String k = g.L.get(x).key; Integer i = idx.get(k); if (i == null) { i = u.L.size(); idx.put(k, i); u.L.add(g.L.get(x)); u.p.add(g.p.get(x)); } m[x] = i; }
            for (int[] e : g.edges) { int p = Math.min(m[e[0]], m[e[1]]), q = Math.max(m[e[0]], m[e[1]]); if (ek.add(p + "-" + q)) u.edges.add(new int[]{p, q}); }
            for (int[] tr : g.tri) { int[] q = {m[tr[0]], m[tr[1]], m[tr[2]]}; Arrays.sort(q); if (tk.add(Arrays.toString(q))) u.tri.add(q); } }
        if (clique) { u.edges.clear(); u.tri.clear(); Session94Kato.cliques(u); } return u; }
    /** Ambient C^10 vectors of root-coordinate vectors (coordinates on the rref basis of L), re-expressed in a common field. */
    static List<RationalComplex[][]> amb(Session94Field K, Session94Field K0, Sp L, RationalComplex[][][] Q) { List<RationalComplex[][]> o = new ArrayList<>(); List<RationalComplex[]> B = L.vecs();
        for (RationalComplex[][] q : Q) { RationalComplex[][] x = new RationalComplex[10][]; for (int a = 0; a < 10; a++) x[a] = K.zero(); for (int i = 0; i < B.size(); i++) { RationalComplex[] qi = recast(K, K0, q[i]); for (int a = 0; a < 10; a++) if (!Qi.isZero(B.get(i)[a])) x[a] = K.add(x[a], K.scale(qi, B.get(i)[a])); } o.add(x); } return o; }
    /** Re-express an element of the subfield K0 in K (K0's generators are products of K's radicands; each basis element sqrt(prod) is rebuilt by multiplication). */
    static RationalComplex[] recast(Session94Field K, Session94Field K0, RationalComplex[] a) { RationalComplex[] o = K.zero(); for (int m = 0; m < a.length; m++) { if (Qi.isZero(a[m])) continue; RationalComplex[] b = K.of(a[m]);
            for (int j = 0; j < K0.p.length; j++) if ((m >> j & 1) == 1) b = K.mul(b, K.sqrt(Rational.of(K0.p[j]))); o = K.add(o, b); } return o; }

    // ------------------------------------------------------------------------------------------------------------------------------------------ T7244-T7247
    /** Dirichlet label energy of the tree-transported section with value N at the root: E = sum over cycle generators of ||P_N - H P_N H*||_h^2 = sum tr((P_N - H P_N H*)^2) (exact in K). */
    static RationalComplex[] energy(Session94Field K, RationalComplex[][][] G, List<RationalComplex[][][]> hol, List<RationalComplex[][]> N) { RationalComplex[][][] P = hproj(K, G, N), Gi = Session95Wedderburn.inv(K, G); RationalComplex[] E = K.zero();
        for (RationalComplex[][][] H : hol) { RationalComplex[][][] X = K.subM(P, K.mulM(H, K.mulM(P, Session95Wedderburn.star(K, H, G, Gi)))); E = K.add(E, K.trace(K.mulM(X, X))); } return E; }
    static List<RationalComplex[][]> coordPlane(Session94Field K, int d, int i, int j) { List<RationalComplex[][]> o = new ArrayList<>(); for (int a : new int[]{i, j}) { RationalComplex[][] x = new RationalComplex[d][]; for (int b = 0; b < d; b++) x[b] = K.zero(); x[a] = K.one(); o.add(x); } return o; }
    /**
     * T7244-T7247 ({@code CCDRFinitePath.dirichlet-95}). Input []. Components [7244, complex, component, #cycle generators, E(unique Q) = 0 (1/0, -1 n/a), #coordinate 2-planes tested, #with E = 0,
     * #invariant, #where (E = 0) equals (invariant)]; variety samples [7245, complex, component, #K-rational variety sample points, #with E = 0]; stars [7246, star, #labels, #labels with E = 0 at the centre,
     * all labels E = 0 (1/0), one-line A3 (1/0), E = 0 agrees with S94 parallelism for every label (1/0)]; summary [17246, #stars, #all-zero, #all-zero and one-line, #all-zero and multi-line, #one-line];
     * verdict [7247, E-minimisation selects A3 (1/0) = (no all-zero multi-line star and every one-line star all-zero), #counterexample stars].
     */
    public static RationalMatrix dirichlet95(RationalVector v) { noArg(ints(v, "dirichlet-95 takes []"), "dirichlet-95"); return Session77Base.cached("s95dirich", () -> { Session69Certificates.Table t = table();
        for (int[] cc : comps()) { Session94Kato.Result r = cx(cc[0]); Session94Field K = r.K; Session94Kato.Comp c = r.comps.get(cc[1]); Session95Wedderburn.Cert w = cert(r, c); int d = w.d;
            int eq = -1; if (c.Qbasis != null) eq = K.isZero(energy(K, w.G, c.hol, Arrays.asList(c.Qbasis))) ? 1 : 0;
            int tested = 0, zero = 0, inv = 0, agree = 0; for (int i = 0; i < d; i++) for (int j = i + 1; j < d; j++) { List<RationalComplex[][]> N = coordPlane(K, d, i, j); tested++; boolean z = K.isZero(energy(K, w.G, c.hol, N)), iv = invariant(K, c.hol, N);
                if (z) zero++; if (iv) inv++; if (z == iv) agree++; }
            t.row(7244, cc[0], cc[1], c.hol.size(), eq, tested, zero, inv, agree);
            int rat = 0, z = 0; for (int[] dv : Session95Wedderburn.variety(blockTypes(w), 2)) { List<RationalComplex[][]> W = sample(K, w, dv); if (W == null) continue; rat++; if (K.isZero(energy(K, w.G, c.hol, W))) z++; } t.row(7245, cc[0], cc[1], rat, z); }
        int ns = 0, az = 0, az1 = 0, azM = 0, one = 0, cex = 0; boolean oneAllZero = true;
        for (Session84Base.Star s : Session84Base.tnat()) { ns++; Session94Kato.Result r = Session94Kato.analyse(Session94Kato.starGraph(s)); Session94Field K = r.K; Session94Kato.Comp c = null; for (Session94Kato.Comp x : r.comps) if (x.verts.contains(0)) c = x;
            boolean ol = Session86Base.npu(s); if (ol) one++; int nz = 0, agreeS = 0; RationalComplex[][][] G = gram(K, r.g.L.get(0));
            for (int i = 0; i < s.u.size(); i++) { Sp lab = Session86Base.plane(s.u.get(i)); List<RationalComplex[][]> N = new ArrayList<>(); for (RationalComplex[] b : lab.vecs()) N.add(Session94Connection.liftV(K, b));
                boolean zz = c == null || c.hol.isEmpty() || K.isZero(energy(K, G, c.hol, N)); if (zz) nz++; boolean par = c == null || Session94Connection.invariant(K, c.hol, lab); if (zz == par) agreeS++; }
            boolean all = nz == s.u.size(); if (all) { az++; if (ol) az1++; else { azM++; cex++; } } else if (ol) oneAllZero = false;
            t.row(7246, s.idx, s.u.size(), nz, all, ol, agreeS == s.u.size()); }
        t.row(17246, ns, az, az1, azM, one); t.row(7247, cex == 0 && oneAllZero, cex); return t.matrix(); }); }
}
