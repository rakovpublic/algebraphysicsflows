package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 91 shared exact geometry (no registered operation here).
 *
 * <p>Native vertex fibre L_x = {@link Session88Clifford#Lof} (a Q(i)-span in C^10, maximal isotropic for q), Hermitian form h = {@link Session88Clifford#herm} (positive definite),
 * sigma the compact real structure with q(sigma u, v) = h(u, v). For an A1 edge x - y: N = L_x cap L_y (complex dim 3), Q_x = L_x cap N^perp_h (complex dim 2), Q_y likewise.
 *
 * <p>Vertex-fibre transport (PR-TRN91): Phi_xy = id on N (+) T_xy on Q_x, where T_xy : Q_x -&gt; Q_y is the complex-linear map with q(w, T w) = 0 for all w (Segre / beta-plane rule).
 * In bases (q_1, q_2) of Q_x and (r_1, r_2) of Q_y with pairing B_ij = q(q_i, r_j) (invertible on native edges), the condition is that B T^ is antisymmetric, so T^ = c B^-1 J,
 * J = [[0, 1], [-1, 0]]; the representative c = 1 is a declared Gaussian-rational convention (a change of bases rescales T by a scalar, so T is unique up to C*).
 * T*T = s id with s &gt; 0 rational; the unitary representatives are lambda T with |lambda|^2 = 1 / s (a U(1) torsor). The ambient 10 x 10 matrices kill L_x^perp_h.
 */
final class Session91Base {
    private Session91Base() {}
    static final RationalComplex Z = Qi.ZERO, ONE = Qi.ONE;

    static List<Session85Complex.Cx> cxs() { return Session86Selection.allCx(); }
    static RationalComplex h(RationalComplex[] a, RationalComplex[] b) { return Session88Clifford.herm(a, b); }
    static RationalComplex q(RationalComplex[] a, RationalComplex[] b) { return Session88Clifford.q(a, b); }
    static RationalComplex[] sg(RationalComplex[] a) { return Session88Clifford.sigma(a); }
    static Sp hperp(Sp S) { return Session90Spectral.hperp(S); }
    static List<RationalComplex[]> hgs(List<RationalComplex[]> v) { return Session89Local.hgs(v); }
    static boolean same(Sp a, Sp b) { return Session89Local.sameSp(a, b); }
    static Sp sp(List<RationalComplex[]> v) { return span(10, v); }

    private static final Map<String, Sp> LC = new HashMap<>();
    static synchronized Sp L(int ci, int x) { return LC.computeIfAbsent(ci + ":" + x, k -> Session88Clifford.Lof(cxs().get(ci).V.get(x).p)); }
    private static final Map<String, List<RationalComplex[]>> LB = new HashMap<>();
    /** h-orthogonal basis of L_x (deterministic: Gram-Schmidt of the rref basis). */
    static synchronized List<RationalComplex[]> LB(int ci, int x) { return LB.computeIfAbsent(ci + ":" + x, k -> hgs(L(ci, x).vecs())); }

    /** Coordinates of v in an h-orthogonal list f. */
    static RationalComplex[] coords(List<RationalComplex[]> f, RationalComplex[] v) { RationalComplex[] c = new RationalComplex[f.size()]; for (int i = 0; i < f.size(); i++) c[i] = h(f.get(i), v).divide(h(f.get(i), f.get(i))); return c; }
    /** Matrix of an ambient map G restricted to span(f) -&gt; span(g), both h-orthogonal lists (G must map span f into span g). */
    static RationalComplex[][] restrict(RationalComplex[][] G, List<RationalComplex[]> f, List<RationalComplex[]> g) { RationalComplex[][] M = Qi.zero(g.size(), f.size());
        for (int j = 0; j < f.size(); j++) { RationalComplex[] w = Qi.apply(G, f.get(j)); RationalComplex[] c = coords(g, w); RationalComplex[] back = Qi.zeros(10); for (int i = 0; i < g.size(); i++) back = Qi.add(back, Qi.scale(g.get(i), c[i]));
            need(Qi.equal(back, w), "restricted map leaves the target span"); for (int i = 0; i < g.size(); i++) M[i][j] = c[i]; } return M; }
    /** Compression P_g G restricted to span(f) (no invariance required). */
    static RationalComplex[][] compress(RationalComplex[][] G, List<RationalComplex[]> f, List<RationalComplex[]> g) { RationalComplex[][] M = Qi.zero(g.size(), f.size()); for (int j = 0; j < f.size(); j++) { RationalComplex[] c = coords(g, Qi.apply(G, f.get(j))); for (int i = 0; i < g.size(); i++) M[i][j] = c[i]; } return M; }
    /** h-orthogonal projector of C^10 onto span(f) (f h-orthogonal), as an ambient matrix. */
    static RationalComplex[][] proj(List<RationalComplex[]> f) { RationalComplex[][] P = Qi.zero(10, 10); for (RationalComplex[] u : f) { RationalComplex n = h(u, u); for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) P[i][j] = P[i][j].add(u[i].multiply(u[j].conjugate()).divide(n)); } return P; }
    /** Ambient matrix sending the basis vectors src_k to img_k and killing span(src)^perp_h. */
    static RationalComplex[][] ambient(List<RationalComplex[]> src, List<RationalComplex[]> img) { List<RationalComplex[]> cols = new ArrayList<>(src); List<RationalComplex[]> im = new ArrayList<>(img);
        for (RationalComplex[] p : hperp(sp(src)).vecs()) { cols.add(p); im.add(Qi.zeros(10)); } RationalComplex[][] B = Qi.columns(cols, 10), I = Qi.columns(im, 10); return Qi.mul(I, Session88Clifford.inverse(B)); }

    /** Oriented A1 edge data. */
    static final class EdgeT { int ci, x, y; Sp N; List<RationalComplex[]> nb, qx, qy; RationalComplex[][] B, That, PhiN, PhiQ, RevN, RevQ; Rational s; boolean pairingInvertible, ttScalar, segre; }
    private static final Map<String, EdgeT> EC = new HashMap<>();
    static synchronized EdgeT edge(int ci, int x, int y) { return EC.computeIfAbsent(ci + ":" + x + ":" + y, k -> build(ci, x, y)); }
    static EdgeT build(int ci, int x, int y) { EdgeT e = buildFrom(L(ci, x), L(ci, y)); e.ci = ci; e.x = x; e.y = y; return e; }
    static EdgeT buildFrom(Sp Lx, Sp Ly) { EdgeT e = new EdgeT(); e.N = cap(Lx, Ly); need(e.N.dim() == 3, "A1 edge: dim N = 3");
        e.nb = hgs(e.N.vecs()); e.qx = hgs(cap(Lx, hperp(e.N)).vecs()); e.qy = hgs(cap(Ly, hperp(e.N)).vecs()); need(e.qx.size() == 2 && e.qy.size() == 2, "dim Q = 2");
        e.B = new RationalComplex[2][2]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) e.B[i][j] = q(e.qx.get(i), e.qy.get(j)); e.pairingInvertible = !Qi.isZero(Session88Clifford.det(e.B)); need(e.pairingInvertible, "q pairs Q_x with Q_y");
        RationalComplex[][] J = {{Z, ONE}, {ONE.negate(), Z}}; e.That = Qi.mul(Session88Clifford.inverse(e.B), J);
        List<RationalComplex[]> tq = new ArrayList<>(); for (int j = 0; j < 2; j++) tq.add(Qi.add(Qi.scale(e.qy.get(0), e.That[0][j]), Qi.scale(e.qy.get(1), e.That[1][j])));
        // Segre identity q(w, T w) = 0 on a generic w and on the basis; T*T = s id
        RationalComplex[] w = Qi.add(e.qx.get(0), Qi.scale(e.qx.get(1), new RationalComplex(R(2), R(-1)))), tw = Qi.add(tq.get(0), Qi.scale(tq.get(1), new RationalComplex(R(2), R(-1))));
        e.segre = Qi.isZero(q(w, tw)) && Qi.isZero(q(e.qx.get(0), tq.get(0))) && Qi.isZero(q(e.qx.get(1), tq.get(1)));
        RationalComplex s0 = h(tq.get(0), tq.get(0)).divide(h(e.qx.get(0), e.qx.get(0))), s1 = h(tq.get(1), tq.get(1)).divide(h(e.qx.get(1), e.qx.get(1)));
        e.ttScalar = Qi.isZero(h(tq.get(0), tq.get(1))) && s0.equals(s1) && s0.imaginary.signum() == 0 && s0.real.signum() > 0; e.s = s0.real;
        List<RationalComplex[]> src = new ArrayList<>(e.nb); src.addAll(e.qx); List<RationalComplex[]> imN = new ArrayList<>(e.nb), imQ = new ArrayList<>(); imN.add(Qi.zeros(10)); imN.add(Qi.zeros(10));
        for (int i = 0; i < 3; i++) imQ.add(Qi.zeros(10)); imQ.addAll(tq); e.PhiN = ambient(src, imN); e.PhiQ = ambient(src, imQ);
        // reverse: id on N, T^-1 on Q_y
        RationalComplex[][] Ti = Session88Clifford.inverse(e.That); List<RationalComplex[]> srcR = new ArrayList<>(e.nb); srcR.addAll(e.qy); List<RationalComplex[]> rq = new ArrayList<>();
        for (int i = 0; i < 3; i++) rq.add(Qi.zeros(10)); for (int j = 0; j < 2; j++) rq.add(Qi.add(Qi.scale(e.qx.get(0), Ti[0][j]), Qi.scale(e.qx.get(1), Ti[1][j])));
        e.RevN = ambient(srcR, imN); e.RevQ = ambient(srcR, rq); return e; }
    /** Parts (N-part, Q-part) of the oriented traversal u -&gt; v of an edge of complex ci (edge stored with x &lt; y). */
    static RationalComplex[][][] parts(int ci, int u, int v) { if (u < v) { EdgeT e = edge(ci, u, v); return new RationalComplex[][][]{e.PhiN, e.PhiQ}; } EdgeT e = edge(ci, v, u); return new RationalComplex[][][]{e.RevN, e.RevQ}; }
    static RationalComplex[][] phi(int ci, int u, int v) { RationalComplex[][][] p = parts(ci, u, v); return Qi.add(p[0], p[1]); }
    static Rational sOf(int ci, int u, int v) { return edge(ci, Math.min(u, v), Math.max(u, v)).s; }

    /** Unordered edges of complex ci as {min, max}. */
    static List<int[]> edges(int ci) { List<int[]> o = new ArrayList<>(); for (int[] e : cxs().get(ci).edges) o.add(new int[]{Math.min(e[0], e[1]), Math.max(e[0], e[1])}); return o; }
    static List<Integer> nbrs(int ci, int x) { List<Integer> o = new ArrayList<>(); for (int[] e : edges(ci)) { if (e[0] == x) o.add(e[1]); if (e[1] == x) o.add(e[0]); } Collections.sort(o); return o; }

    // ------------------------------------------------------------------ spanning forest and cycle basis
    static final class Forest { int ci; List<Integer> roots = new ArrayList<>(); Map<Integer, Integer> parent = new HashMap<>(), root = new HashMap<>(); List<int[]> tree = new ArrayList<>(), nonTree = new ArrayList<>(); int V, E; }
    static Forest forest(int ci) { Forest f = new Forest(); f.ci = ci; Set<Integer> touched = new TreeSet<>(); for (int[] e : edges(ci)) { touched.add(e[0]); touched.add(e[1]); } f.V = touched.size(); f.E = edges(ci).size();
        Set<String> treeKeys = new HashSet<>(); for (int s : touched) { if (f.root.containsKey(s)) continue; f.roots.add(s); f.root.put(s, s); Deque<Integer> dq = new ArrayDeque<>(); dq.add(s);
            while (!dq.isEmpty()) { int u = dq.poll(); for (int w : nbrs(ci, u)) if (!f.root.containsKey(w)) { f.root.put(w, s); f.parent.put(w, u); f.tree.add(new int[]{Math.min(u, w), Math.max(u, w)}); treeKeys.add(Math.min(u, w) + "-" + Math.max(u, w)); dq.add(w); } } }
        for (int[] e : edges(ci)) if (!treeKeys.contains(e[0] + "-" + e[1])) f.nonTree.add(e); return f; }
    /** Path of vertices from the root of x's component to x. */
    static List<Integer> rootPath(Forest f, int x) { LinkedList<Integer> p = new LinkedList<>(); int u = x; p.addFirst(u); while (f.parent.containsKey(u)) { u = f.parent.get(u); p.addFirst(u); } return p; }
    /** Ambient transport along a vertex path with per-traversal parts weights: lambda = 1 for all edges (non-normalised Gaussian-rational representative). */
    static RationalComplex[][] along(int ci, List<Integer> path) { RationalComplex[][] G = null; for (int i = 0; i + 1 < path.size(); i++) { RationalComplex[][] P = phi(ci, path.get(i), path.get(i + 1)); G = G == null ? P : Qi.mul(P, G); }
        return G == null ? proj(LB(ci, path.get(0))) : G; }
    /** Frozen generic Gaussian-rational edge parameters lambda_e (seed 91, PR-TRN91 Class B certificate point): (a + b i) / c with a, b in [-3, 3] not both 0, c in {1, 2, 3}. */
    static RationalComplex lambda0(int ci, int x, int y) { long seed = 91 + 1000L * ci + 37L * Math.min(x, y) + Math.max(x, y); long z = lcg(lcg(seed)); long a = (z >> 16) % 7 - 3; z = lcg(z); long b = (z >> 16) % 7 - 3; z = lcg(z); long c = (z >> 16) % 3 + 1; if (a == 0 && b == 0) a = 2;
        return new RationalComplex(R(a, c), R(b, c)); }
    /** Transport u -&gt; v at the edge parameter lam (lam for the stored direction x &lt; y, lam^-1 on the reverse). */
    static RationalComplex[][] phiAt(int ci, int u, int v, RationalComplex lam) { RationalComplex[][][] p = parts(ci, u, v); return Qi.add(p[0], Qi.scale(p[1], u < v ? lam : ONE.divide(lam))); }
    static RationalComplex[][] alongAt(int ci, List<Integer> path, boolean generic) { RationalComplex[][] G = null; for (int i = 0; i + 1 < path.size(); i++) { int u = path.get(i), w = path.get(i + 1); RationalComplex[][] P = generic ? phiAt(ci, u, w, lambda0(ci, u, w)) : phi(ci, u, w); G = G == null ? P : Qi.mul(P, G); }
        return G == null ? proj(LB(ci, path.get(0))) : G; }
    static List<Integer> loopOf(Forest f, int a, int b) { List<Integer> pa = rootPath(f, a), pb = rootPath(f, b); List<Integer> loop = new ArrayList<>(pa); loop.add(b); List<Integer> back = new ArrayList<>(pb); Collections.reverse(back); for (int i = 1; i < back.size(); i++) loop.add(back.get(i)); return loop; }
    static RationalComplex[][] cycleHolAt(Forest f, int a, int b, boolean generic) { int r = f.root.get(a); return restrict(alongAt(f.ci, loopOf(f, a, b), generic), LB(f.ci, r), LB(f.ci, r)); }
    /** Saturated generators (all representatives): tau_v^-1 X tau_u for X the N-part and the Q-part of every oriented edge u -&gt; v of the component, tau the lambda = 1 tree transport from the root. */
    static List<RationalComplex[][]> saturated(Forest f, int root) { List<RationalComplex[][]> o = new ArrayList<>(); Map<Integer, RationalComplex[][]> tau = new HashMap<>(), tauInv = new HashMap<>();
        for (Map.Entry<Integer, Integer> en : f.root.entrySet()) if (en.getValue() == root) { List<Integer> p = rootPath(f, en.getKey()); tau.put(en.getKey(), alongAt(f.ci, p, false)); List<Integer> r = new ArrayList<>(p); Collections.reverse(r); tauInv.put(en.getKey(), alongAt(f.ci, r, false)); }
        for (int[] e : edges(f.ci)) { if (!tau.containsKey(e[0])) continue; for (int d = 0; d < 2; d++) { int u = d == 0 ? e[0] : e[1], v = d == 0 ? e[1] : e[0]; for (RationalComplex[][] X : parts(f.ci, u, v)) o.add(restrict(Qi.mul(tauInv.get(v), Qi.mul(X, tau.get(u))), LB(f.ci, root), LB(f.ci, root))); } }
        return o; }
    /** Fundamental-cycle holonomy at the component root for a non-tree edge (a, b): root -&gt; a -&gt; b -&gt; root, restricted to L_root (5 x 5, h-orthogonal basis). */
    static RationalComplex[][] cycleHol(Forest f, int a, int b) { int r = f.root.get(a); List<Integer> pa = rootPath(f, a), pb = rootPath(f, b); List<Integer> loop = new ArrayList<>(pa); loop.add(b); List<Integer> back = new ArrayList<>(pb); Collections.reverse(back);
        for (int i = 1; i < back.size(); i++) loop.add(back.get(i)); return restrict(along(f.ci, loop), LB(f.ci, r), LB(f.ci, r)); }

    // ------------------------------------------------------------------ finite-dimensional algebras over Q(i)
    static RationalComplex[] flat(RationalComplex[][] A) { int n = A.length; RationalComplex[] v = new RationalComplex[n * n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) v[n * i + j] = A[i][j]; return v; }
    static RationalComplex[][] unflat(RationalComplex[] v, int n) { RationalComplex[][] A = new RationalComplex[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) A[i][j] = v[n * i + j]; return A; }
    /** Incremental echelon basis for membership tests. */
    static final class Ech { final List<RationalComplex[]> rows = new ArrayList<>(); final List<Integer> piv = new ArrayList<>();
        RationalComplex[] reduce(RationalComplex[] v) { RationalComplex[] w = v.clone(); for (int k = 0; k < rows.size(); k++) { int p = piv.get(k); if (!Qi.isZero(w[p])) w = Qi.sub(w, Qi.scale(rows.get(k), w[p])); } return w; }
        boolean add(RationalComplex[] v) { RationalComplex[] w = reduce(v); int p = -1; for (int i = 0; i < w.length; i++) if (!Qi.isZero(w[i])) { p = i; break; } if (p < 0) return false; w = Qi.scale(w, ONE.divide(w[p]));
            for (int k = 0; k < rows.size(); k++) { RationalComplex[] r = rows.get(k); if (!Qi.isZero(r[p])) rows.set(k, Qi.sub(r, Qi.scale(w, r[p]))); } rows.add(w); piv.add(p); return true; } }
    /** Unital associative algebra generated by gens (n x n): a basis of matrices. */
    static List<RationalComplex[][]> algebra(List<RationalComplex[][]> gens, int n) { Ech E = new Ech(); List<RationalComplex[][]> basis = new ArrayList<>(); Deque<RationalComplex[][]> todo = new ArrayDeque<>();
        RationalComplex[][] I = Qi.identity(n); if (E.add(flat(I))) { basis.add(I); todo.add(I); }
        while (!todo.isEmpty()) { RationalComplex[][] a = todo.poll(); for (RationalComplex[][] g : gens) { RationalComplex[][] p = Qi.mul(g, a); if (E.add(flat(p))) { basis.add(p); todo.add(p); } } if (basis.size() == n * n) break; } return basis; }
    /** {dim A, dim J(A) (trace-form radical, Dickson, char 0), dim Z(A/J) = number of simple components over C}. */
    static int[] structure(List<RationalComplex[][]> A) { int m = A.size(); RationalComplex[][] G = new RationalComplex[m][m]; for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) G[i][j] = Qi.trace(Qi.mul(A.get(i), A.get(j)));
        int rad = m - Qi.rank(G); List<RationalComplex[]> rows = new ArrayList<>(); for (int j = 0; j < m; j++) { RationalComplex[][][] cm = new RationalComplex[m][][]; for (int i = 0; i < m; i++) cm[i] = Qi.commutator(A.get(i), A.get(j));
            for (int l = 0; l < m; l++) { RationalComplex[] r = new RationalComplex[m]; for (int i = 0; i < m; i++) r[i] = Qi.trace(Qi.mul(cm[i], A.get(l))); rows.add(r); } }
        int zpre = Qi.kernel(rows.toArray(new RationalComplex[0][])).size(); return new int[]{m, rad, zpre - rad}; }
    /** All (d_i, m_i) multisets with k parts, sum d_i^2 = ss, sum m_i d_i = n; returns {#candidates, #candidates admitting an invariant subspace of dimension t}. */
    static int[] compositionCandidates(int k, int ss, int n, int t) { List<int[][]> out = new ArrayList<>(); comp(k, ss, n, 1, 1, new ArrayList<>(), out); int adm = 0;
        for (int[][] c : out) { boolean[] reach = new boolean[n + 1]; reach[0] = true; for (int[] dm : c) for (int r = 0; r < dm[1]; r++) for (int s = n; s >= dm[0]; s--) if (reach[s - dm[0]]) reach[s] = true; if (reach[t]) adm++; } return new int[]{out.size(), adm}; }
    private static void comp(int k, int ss, int n, int dmin, int mmin, List<int[]> cur, List<int[][]> out) { if (k == 0) { if (ss == 0 && n == 0) out.add(cur.toArray(new int[0][])); return; }
        for (int d = dmin; d * d <= ss; d++) for (int m = (d == dmin ? mmin : 1); m * d <= n; m++) { cur.add(new int[]{d, m}); comp(k - 1, ss - d * d, n - m * d, d, m, cur, out); cur.remove(cur.size() - 1); } }
    /** Complex dimension of the commutant of a set of n x n matrices and of its centre. */
    static int[] commutant(List<RationalComplex[][]> mats, int n) { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] A : mats) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[] r = Qi.zeros(n * n);
            for (int k = 0; k < n; k++) { r[i * n + k] = r[i * n + k].add(A[k][j]); r[k * n + j] = r[k * n + j].subtract(A[i][k]); } rows.add(r); }
        List<RationalComplex[]> K = rows.isEmpty() ? identityBasis(n) : Qi.kernel(rows.toArray(new RationalComplex[0][])); List<RationalComplex[][]> Km = new ArrayList<>(); for (RationalComplex[] v : K) Km.add(unflat(v, n));
        List<RationalComplex[]> zr = new ArrayList<>(); for (RationalComplex[][] Bm : Km) { RationalComplex[][][] c = new RationalComplex[Km.size()][][]; for (int a = 0; a < Km.size(); a++) c[a] = Qi.commutator(Km.get(a), Bm);
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[] r = new RationalComplex[Km.size()]; for (int a = 0; a < Km.size(); a++) r[a] = c[a][i][j]; zr.add(r); } }
        int z = zr.isEmpty() ? Km.size() : Qi.kernel(zr.toArray(new RationalComplex[0][])).size(); return new int[]{K.size(), z}; }
    static List<RationalComplex[]> identityBasis(int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < n * n; i++) o.add(Qi.unit(n * n, i)); return o; }

    // ------------------------------------------------------------------ permutations
    static List<int[]> perms(int d) { return Session90Family.perms(d); }

    // ------------------------------------------------------------------ deterministic test data (seed 91)
    static long lcg(long x) { return (1103515245L * x + 12345L) % (1L << 31); }
    /** Gaussian-rational Cayley unitary (I - K)^-1 (I + K), K skew-Hermitian with small integer entries from the LCG seeded by seed. */
    static RationalComplex[][] cayley(long seed, int n) { long x = seed; RationalComplex[][] K = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { x = lcg(x); long a = (x >> 16) % 5 - 2; x = lcg(x); long b = (x >> 16) % 5 - 2;
            if (i == j) K[i][i] = new RationalComplex(Rational.ZERO, R(b)); else { K[i][j] = new RationalComplex(R(a), R(b)); K[j][i] = new RationalComplex(R(-a), R(b)); } }
        RationalComplex[][] I = Qi.identity(n); return Qi.mul(Session88Clifford.inverse(Qi.sub(I, K)), Qi.add(I, K)); }
    /** The U(5) element g acting on C^10 = C^5 (+) C^5 (Witt coordinates of q) as g (+) conj(g); it preserves q and h and commutes with sigma. */
    static RationalComplex[][] u5(RationalComplex[][] g) { RationalComplex[][] G = Qi.zero(10, 10); for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { G[i][j] = g[i][j]; G[i + 5][j + 5] = g[i][j].conjugate(); } return G; }
    static Sp image(RationalComplex[][] G, Sp S) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] v : S.vecs()) o.add(Qi.apply(G, v)); return sp(o); }

    // ------------------------------------------------------------------ building star of a vertex inside its native complex
    /** Distinct 3-planes N = L_x cap L_y over the A1 neighbours y of x (in neighbour order). */
    static List<Sp> distinctN(int ci, int x) { List<Sp> o = new ArrayList<>(); for (int y : nbrs(ci, x)) { Sp N = cap(L(ci, x), L(ci, y)); boolean nw = true; for (Sp M : o) if (same(M, N)) nw = false; if (nw) o.add(N); } return o; }
    /** h-orthogonal projectors onto the distinct N, as 5 x 5 matrices in the h-orthogonal basis of L_x. */
    static List<RationalComplex[][]> starProjectors(int ci, int x) { List<RationalComplex[][]> o = new ArrayList<>(); for (Sp N : distinctN(ci, x)) o.add(restrict(proj(hgs(N.vecs())), LB(ci, x), LB(ci, x))); return o; }
    /** Joint lines of the star (1-dim intersections of each N or its h-complement in L_x); empty unless the star determines 5 lines. */
    static List<Sp> starLines(int ci, int x) { List<Sp> Ns = distinctN(ci, x); Sp Lx = L(ci, x); List<Sp> lines = new ArrayList<>(); int k = Ns.size();
        for (int mask = 0; mask < (1 << k); mask++) { Sp S = Lx; for (int i = 0; i < k && S.dim() > 0; i++) S = cap(S, ((mask >> i) & 1) == 1 ? Ns.get(i) : cap(Lx, hperp(Ns.get(i)))); if (S.dim() == 1) { boolean nw = true; for (Sp l : lines) if (same(l, S)) nw = false; if (nw) lines.add(S); } }
        return lines.size() == 5 ? lines : new ArrayList<>(); }
    /** Subsets (bitmasks over the lines) spanned by each N. */
    static List<Integer> starSubsets(List<Sp> Ns, List<Sp> lines) { List<Integer> o = new ArrayList<>(); for (Sp N : Ns) { int m = 0; for (int i = 0; i < lines.size(); i++) if (cap(N, lines.get(i)).dim() == 1) m |= 1 << i; o.add(m); } return o; }
    /** Permutations of the lines preserving the set of subsets. */
    static List<int[]> setAut(List<Integer> subsets, int n) { Set<Integer> S = new HashSet<>(subsets); List<int[]> o = new ArrayList<>(); for (int[] p : perms(n)) { boolean ok = true; for (int m : subsets) { int im = 0; for (int i = 0; i < n; i++) if (((m >> i) & 1) == 1) im |= 1 << p[i]; if (!S.contains(im)) ok = false; } if (ok) o.add(p); } return o; }
}
