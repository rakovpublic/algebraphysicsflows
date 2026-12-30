package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.need;
import static mathematics.jordan.Session86Base.Sp;
import static mathematics.jordan.Session86Base.cap;
import static mathematics.jordan.Session86Base.span;

/**
 * Session 94 Block B core (PR-CONN94): native projectors, the Kato polar transport, discrete holonomy groups and their generated algebras.
 *
 * <p>Native data: fibre L_x = {@link Session88Clifford#Lof} of the vertex pure spinor, ambient Hermitian form h(u, v) = q(sigma u, v) = sum conj(u_a) v_a (positive definite),
 * P_x the h-orthogonal projector onto L_x. For an edge with N = L_x cap L_y (dim 3) and Q_x = L_x cap N^perp: T = P_y Pi_{Q_x}, T*T = lambda Pi_{Q_x} (rational lambda),
 * and the Kato polar transport is U_yx = P_y P_x A^{-1/2} = Pi_N + lambda^{-1/2} T, computed exactly over K = Q(i)(sqrt p) ({@link Session94Field}). lambda = 0 is a singular edge (no
 * ordinary polar transport). No invariant plane, gauge group or target is an input: every invariant subspace is computed from the generated algebra.
 */
final class Session94Kato {
    private Session94Kato() {}
    static final RationalComplex Z = Qi.ZERO, ONE = Qi.ONE;
    /** Mutation guard (test M4): on the first non-singular edge with lambda != 1, T*T = lambda Pi_Qx holds but T*T != Pi_Qx, so dropping the lambda^(-1/2) normalisation breaks unitarity. */
    static boolean normalisationMatters() { for (int ci = 0; ci < Session91Base.cxs().size(); ci++) { Graph g = complexGraph(ci); for (int[] ed : g.edges) { Edge E = edge(g.L.get(ed[0]), g.L.get(ed[1]), ed[0], ed[1]);
        if (!E.singular && !E.lam.equals(Rational.ONE)) return E.ttOK && !Qi.equal(Qi.mul(Qi.adjoint(E.T), E.T), E.PiQx); } } return false; }

    /** A finite native transport graph: fibres L (10-dim ambient), optional pure spinors p (for line-bundle phases), edges, triangles. */
    static final class Graph implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        String id; List<Sp> L = new ArrayList<>(); List<RationalComplex[]> p = new ArrayList<>(); List<int[]> edges = new ArrayList<>(), tri = new ArrayList<>();
    }

    static Graph complexGraph(int ci) { Graph g = new Graph(); Session85Complex.Cx c = Session91Base.cxs().get(ci); g.id = c.id; for (int x = 0; x < c.V.size(); x++) { g.L.add(Session91Base.L(ci, x)); g.p.add(c.V.get(x).p); }
        for (int[] e : c.edges) g.edges.add(new int[]{Math.min(e[0], e[1]), Math.max(e[0], e[1])}); for (int[] t : c.tri) g.tri.add(t.clone()); return g; }
    /** Star graph: vertex 0 = centre (vacuum fibre), 1..n = leaves; an edge wherever dim(L cap L') = 3; triangles = 3-cliques. */
    static Graph starGraph(Session84Base.Star s) { Graph g = new Graph(); g.id = "STAR-" + s.idx; g.L.add(Session86Base.Lvac()); g.p.add(Session84Base.modelVec(Qi.ONE, Qi.zeros(10)));
        for (int i = 0; i < s.u.size(); i++) { g.L.add(Session86Base.Ly(s, i)); g.p.add(Session84Base.modelVec(s.s.get(i), s.u.get(i))); } cliques(g); return g; }
    static void cliques(Graph g) { int n = g.L.size(); boolean[][] a = new boolean[n][n]; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (cap(g.L.get(i), g.L.get(j)).dim() == 3) { a[i][j] = a[j][i] = true; g.edges.add(new int[]{i, j}); }
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) for (int k = j + 1; k < n; k++) if (a[i][j] && a[j][k] && a[i][k]) g.tri.add(new int[]{i, j, k}); }

    // ---------------------------------------------------------------------------------------------------------------- projectors and edges
    static RationalComplex[][] P(Sp L) { return Session91Base.proj(Session91Base.hgs(L.vecs())); }
    /** Oriented edge data x -&gt; y (rational part; the polar factor needs sqrt(1/lambda)). */
    static final class Edge { int x, y, nDim, perpDim; Rational lam; boolean singular, ttOK, ttStarOK, crossOK, adjointOK, geodesicOG; RationalComplex[][] PiN, PiQx, PiQy, T; }
    static Edge edge(Sp Lx, Sp Ly, int x, int y) { Edge e = new Edge(); e.x = x; e.y = y; Sp N = cap(Lx, Ly); e.nDim = N.dim(); need(e.nDim == 3, "native edge: dim(L_x cap L_y) = 3");
        RationalComplex[][] Px = P(Lx), Py = P(Ly); e.PiN = P(N); e.PiQx = Qi.sub(Px, e.PiN); e.PiQy = Qi.sub(Py, e.PiN); e.T = Qi.mul(Py, e.PiQx);
        RationalComplex[][] TT = Qi.mul(Qi.adjoint(e.T), e.T); RationalComplex tr = Qi.trace(TT); need(tr.imaginary.signum() == 0, "real trace"); e.lam = tr.real.divide(R(2));
        e.ttOK = Qi.equal(TT, Qi.scale(e.PiQx, Qi.of(e.lam))) || false; e.ttStarOK = Qi.equal(Qi.mul(e.T, Qi.adjoint(e.T)), Qi.scale(e.PiQy, Qi.of(e.lam)));
        e.crossOK = Qi.isZero(Qi.mul(e.PiN, e.T)) || Qi.equal(Qi.mul(e.PiN, e.T), Qi.zero(10, 10)); e.adjointOK = Qi.equal(Qi.adjoint(e.T), Qi.mul(Px, e.PiQy));
        e.singular = e.lam.signum() == 0; e.perpDim = cap(Lx, Session90Spectral.hperp(Ly)).dim();
        // geodesic test: S_ij = q(q_i, P_y q_j) + q(P_y q_i, q_j) = 0 on a basis of Q_x  <=>  the Grassmann geodesic N + span(cos q + sin r) stays q-isotropic
        List<RationalComplex[]> qx = Session91Base.hgs(cap(Lx, Session90Spectral.hperp(N)).vecs()); boolean geo = !e.singular;
        for (RationalComplex[] a : qx) for (RationalComplex[] b : qx) if (!Qi.isZero(Session88Clifford.q(a, Qi.apply(Py, b)).add(Session88Clifford.q(Qi.apply(Py, a), b)))) geo = false;
        e.geodesicOG = geo; return e; }
    static Rational inv(Rational r) { return Rational.ONE.divide(r); }
    static boolean qEq(RationalComplex[][] A, RationalComplex[][] B) { return Qi.equal(A, B); }
    /** Exact polar transport over K: U = Pi_N + sqrt(1/lambda) T (ambient 10 x 10). */
    static RationalComplex[][][] U(Session94Field K, Edge e) { need(!e.singular, "singular edge: no polar transport"); return K.addM(K.lift(e.PiN), K.scaleM(K.lift(e.T), K.sqrt(inv(e.lam)))); }

    // ---------------------------------------------------------------------------------------------------------------- holonomy analysis
    static final class Comp { int root; List<Integer> verts = new ArrayList<>(); List<int[]> cyc = new ArrayList<>(); List<RationalComplex[][][]> hol = new ArrayList<>(); int nonId, dimA, dimC, dimZ, q2class, q2famDim, q2count, qExtracted;
        /** Metadata captured from the existing BFS; no second forest/transport computation. */
        Map<Integer,Integer> forestParent = new LinkedHashMap<>(); Map<Integer,RationalComplex[][][]> fromRoot = new LinkedHashMap<>();
        List<int[]> types = new ArrayList<>(); int nTypeSolutions; RationalComplex[][][] Qbasis; List<RationalComplex[]> detH = new ArrayList<>(); boolean allDetInQi = true, allDetOne = true; int qInvariantChecked = -1; List<RationalComplex[][][]> algebra; }
    static final class Result { Graph g; Session94Field K; List<Edge> edges = new ArrayList<>(); Map<String, Edge> byKey = new HashMap<>(); List<Comp> comps = new ArrayList<>(); int singular;
        List<int[]> triRows = new ArrayList<>(); List<RationalComplex[][][]> triHol = new ArrayList<>(); List<Boolean> triDefined = new ArrayList<>(); List<RationalComplex[]> triDet = new ArrayList<>(); List<RationalComplex> triBargmann = new ArrayList<>(); }

    static List<Integer> pivots(Sp L) { List<Integer> o = new ArrayList<>(); for (RationalComplex[] b : L.vecs()) { int c = 0; while (Qi.isZero(b[c])) c++; o.add(c); } return o; }
    /** Matrix (over K) of an ambient endomorphism H of L_root in the rref basis of L_root (coordinates = pivot entries). */
    static RationalComplex[][][] restrict(Session94Field K, RationalComplex[][][] H, Sp L) { return restrict(K,H,L,L); }
    /** Exact source/target coordinate map; rejects an ambient image outside the stated target fibre. */
    static RationalComplex[][][] restrict(Session94Field K, RationalComplex[][][] H, Sp L, Sp target) { List<RationalComplex[]> B = L.vecs(), targetB = target.vecs(); List<Integer> pv = pivots(target); int d = B.size(); RationalComplex[][][] M = K.zeroM(targetB.size(), d);
        for (int j = 0; j < d; j++) { RationalComplex[][] v = new RationalComplex[10][]; for (int a = 0; a < 10; a++) { RationalComplex[] s = K.zero(); for (int b = 0; b < 10; b++) if (!Qi.isZero(B.get(j)[b])) s = K.add(s, K.scale(H[a][b], B.get(j)[b])); v[a] = s; }
            RationalComplex[][] back = new RationalComplex[10][]; for (int a = 0; a < 10; a++) back[a] = K.zero(); for (int i = 0; i < targetB.size(); i++) { M[i][j] = v[pv.get(i)]; for (int a = 0; a < 10; a++) if (!Qi.isZero(targetB.get(i)[a])) back[a] = K.add(back[a], K.scale(M[i][j], targetB.get(i)[a])); }
            for (int a = 0; a < 10; a++) need(K.eq(back[a], v[a]), "holonomy preserves the base fibre"); }
        return M; }
    static String key(int x, int y) { return x + ">" + y; }

    static final Map<String, Result> CACHE = new HashMap<>();
    static synchronized Result analyse(Graph g) { return CACHE.computeIfAbsent(g.id, k -> doAnalyse(g)); }
    static Result doAnalyse(Graph g) { Result r = new Result(); r.g = g; Set<BigInteger> primes = new TreeSet<>();
        for (int[] e : g.edges) { Edge f = edge(g.L.get(e[0]), g.L.get(e[1]), e[0], e[1]), b = edge(g.L.get(e[1]), g.L.get(e[0]), e[1], e[0]); r.edges.add(f); r.byKey.put(key(e[0], e[1]), f); r.byKey.put(key(e[1], e[0]), b);
            if (f.singular) r.singular++; else primes.addAll(Session94Field.oddPrimes(f.lam)); }
        List<Rational> rad = new ArrayList<>(); for (Edge f : r.edges) if (!f.singular) rad.add(f.lam); Session94Field K = Session94Field.fromRadicands(rad); r.K = K; int n = g.L.size();
        Map<String, RationalComplex[][][]> Uc = new HashMap<>(); for (Map.Entry<String, Edge> en : r.byKey.entrySet()) if (!en.getValue().singular) Uc.put(en.getKey(), U(K, en.getValue()));
        List<List<Integer>> adj = new ArrayList<>(); for (int i = 0; i < n; i++) adj.add(new ArrayList<>()); Set<Integer> touched = new TreeSet<>();
        for (int[] e : g.edges) { touched.add(e[0]); touched.add(e[1]); if (r.byKey.get(key(e[0], e[1])).singular) continue; adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        Map<Integer, RationalComplex[][][]> G = new HashMap<>(); Set<String> tree = new HashSet<>(); Map<Integer, Integer> compOf = new HashMap<>();
        for (int root : touched) { if (G.containsKey(root)) continue; Comp c = new Comp(); c.root = root; G.put(root, K.lift(P(g.L.get(root)))); c.forestParent.put(root,-1); c.fromRoot.put(root,G.get(root)); Deque<Integer> dq = new ArrayDeque<>(); dq.add(root);
            while (!dq.isEmpty()) { int v = dq.poll(); c.verts.add(v); compOf.put(v, r.comps.size()); for (int w : adj.get(v)) if (!G.containsKey(w)) { G.put(w, K.mulM(Uc.get(key(v, w)), G.get(v))); c.forestParent.put(w,v); c.fromRoot.put(w,G.get(w)); tree.add(Math.min(v, w) + "-" + Math.max(v, w)); dq.add(w); } }
            r.comps.add(c); }
        for (int[] e : g.edges) { if (r.byKey.get(key(e[0], e[1])).singular || tree.contains(e[0] + "-" + e[1])) continue; Comp c = r.comps.get(compOf.get(e[0]));
            RationalComplex[][][] H = K.mulM(K.adj(G.get(e[1])), K.mulM(Uc.get(key(e[0], e[1])), G.get(e[0]))); c.cyc.add(e.clone()); c.hol.add(restrict(K, H, g.L.get(c.root))); }
        for (Comp c : r.comps) holonomyAlgebra(K, c, g.L.get(c.root).dim());
        for (int[] t : g.tri) { boolean def = true; for (int i = 0; i < 3; i++) if (r.byKey.get(key(t[i], t[(i + 1) % 3])).singular) def = false; r.triDefined.add(def);
            RationalComplex[] pa = g.p.get(t[0]), pb = g.p.get(t[1]), pc = g.p.get(t[2]); r.triBargmann.add(herm(pa, pc).multiply(herm(pc, pb)).multiply(herm(pb, pa)));
            if (!def) { r.triHol.add(null); r.triDet.add(null); continue; }
            RationalComplex[][][] H = K.mulM(Uc.get(key(t[2], t[0])), K.mulM(Uc.get(key(t[1], t[2])), K.mulM(Uc.get(key(t[0], t[1])), K.lift(P(g.L.get(t[0]))))));
            RationalComplex[][][] M = restrict(K, H, g.L.get(t[0])); r.triHol.add(M); r.triDet.add(K.det(M)); }
        return r; }
    static RationalComplex herm(RationalComplex[] a, RationalComplex[] b) { RationalComplex s = Z; for (int i = 0; i < a.length; i++) s = s.add(a[i].conjugate().multiply(b[i])); return s; }

    /** Incremental row echelon over K (for spans of flattened matrices). */
    static final class Ech { final Session94Field K; final List<RationalComplex[][]> rows = new ArrayList<>(); final List<Integer> piv = new ArrayList<>(); Ech(Session94Field K) { this.K = K; }
        boolean add(RationalComplex[][] v0) { RationalComplex[][] v = v0.clone(); for (int i = 0; i < rows.size(); i++) { int c = piv.get(i); if (!K.isZero(v[c])) { RationalComplex[] f = v[c]; for (int j = 0; j < v.length; j++) if (!K.isZero(rows.get(i)[j])) v[j] = K.sub(v[j], K.mul(f, rows.get(i)[j])); } }
            int c = -1; for (int j = 0; j < v.length; j++) if (!K.isZero(v[j])) { c = j; break; } if (c < 0) return false; RationalComplex[] iv = K.inv(v[c]); for (int j = 0; j < v.length; j++) v[j] = K.mul(v[j], iv);
            for (int i = 0; i < rows.size(); i++) { RationalComplex[] f = rows.get(i)[c]; if (!K.isZero(f)) for (int j = 0; j < v.length; j++) if (!K.isZero(v[j])) rows.get(i)[j] = K.sub(rows.get(i)[j], K.mul(f, v[j])); }
            rows.add(v); piv.add(c); return true; }
        int dim() { return rows.size(); } }

    static RationalComplex[][][] unflat(Session94Field K, RationalComplex[][] v, int d) { RationalComplex[][][] M = new RationalComplex[d][d][]; for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) M[i][j] = v[i * d + j]; return M; }

    /** Generated unital algebra, commutant, centre, type solutions {(d_i, m_i)} and the complete invariant-two-plane classification. */
    static void holonomyAlgebra(Session94Field K, Comp c, int d) { RationalComplex[][][] I = K.idM(d); List<RationalComplex[][][]> gens = new ArrayList<>();
        for (RationalComplex[][][] H : c.hol) { RationalComplex[] dt = K.det(H); c.detH.add(dt); if (!K.inQi(dt)) c.allDetInQi = false; if (!K.eq(dt, K.one())) c.allDetOne = false; if (!K.eqM(H, I)) { c.nonId++; gens.add(H); } }
        Ech A = new Ech(K); List<RationalComplex[][][]> basis = new ArrayList<>(); A.add(K.flat(I)); basis.add(I); for (int i = 0; i < basis.size(); i++) for (RationalComplex[][][] gm : gens) { RationalComplex[][][] m = K.mulM(gm, basis.get(i)); if (A.add(K.flat(m))) basis.add(m); }
        c.dimA = A.dim(); c.algebra = basis;
        List<RationalComplex[][]> eqs = new ArrayList<>(); for (RationalComplex[][][] H : gens) for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) { RationalComplex[][] row = new RationalComplex[d * d][]; for (int t = 0; t < d * d; t++) row[t] = K.zero();
            // (X H - H X)_{ij} = sum_t X_it H_tj - H_it X_tj
            for (int t = 0; t < d; t++) { row[i * d + t] = K.add(row[i * d + t], H[t][j]); row[t * d + j] = K.sub(row[t * d + j], H[i][t]); } eqs.add(row); }
        Ech E = new Ech(K); for (RationalComplex[][] row : eqs) E.add(row); c.dimC = d * d - E.dim();
        List<RationalComplex[][]> comm = K.kernel(E.rows.toArray(new RationalComplex[0][][]), d * d); need(comm.size() == c.dimC, "commutant kernel size");
        Ech S = new Ech(K); for (RationalComplex[][][] b : basis) S.add(K.flat(b)); for (RationalComplex[][] v : comm) S.add(v); c.dimZ = c.dimA + c.dimC - S.dim();
        List<List<int[]>> sols = typeSolutions(d, c.dimA, c.dimC, c.dimZ); c.nTypeSolutions = sols.size(); if (sols.size() == 1) c.types = sols.get(0);
        if (sols.size() == 1) { int[] cls = twoPlanes(c.types); c.q2class = cls[0]; c.q2famDim = cls[1]; c.q2count = cls[2]; } else { c.q2class = -1; }
        // unique-plane extraction when the unique 2-plane is the m = 2 isotypic block of a one-dimensional type: common kernel of all commutators [a, b] of the algebra
        c.qExtracted = 0; if (c.q2class == 1) { int mult1 = 0; for (int[] t : c.types) if (t[0] == 1) mult1 += t[1];
            if (mult1 == 2) { List<RationalComplex[][]> rows = new ArrayList<>(); for (RationalComplex[][][] a : basis) for (RationalComplex[][][] b : basis) { RationalComplex[][][] cm = K.subM(K.mulM(a, b), K.mulM(b, a)); for (RationalComplex[][] row : cm) rows.add(row); }
                List<RationalComplex[][]> ker = K.kernel(rows.toArray(new RationalComplex[0][][]), d); if (ker.size() == 2) { c.Qbasis = new RationalComplex[][][]{ker.get(0), ker.get(1)}; c.qExtracted = 1;
                    boolean inv = true; for (RationalComplex[][][] H : c.hol) for (RationalComplex[][] q : c.Qbasis) { RationalComplex[][] Hq = mulV(K, H, q); Ech chk = new Ech(K); chk.add(c.Qbasis[0]); chk.add(c.Qbasis[1]); if (chk.add(Hq)) inv = false; } c.qInvariantChecked = inv ? 1 : 0; } } } }
    static RationalComplex[][] mulV(Session94Field K, RationalComplex[][][] H, RationalComplex[][] v) { RationalComplex[][] o = new RationalComplex[H.length][]; for (int i = 0; i < H.length; i++) { RationalComplex[] s = K.zero(); for (int j = 0; j < v.length; j++) s = K.add(s, K.mul(H[i][j], v[j])); o[i] = s; } return o; }

    /** All multisets {(d_i, m_i)} with sum d_i m_i = n, sum d_i^2 = dimA, sum m_i^2 = dimC, #types = dimZ (semisimple *-algebra on C^n). */
    static List<List<int[]>> typeSolutions(int n, int dimA, int dimC, int dimZ) { List<List<int[]>> out = new ArrayList<>(); rec(n, dimA, dimC, dimZ, 1, 1, new ArrayList<>(), out); return out; }
    private static void rec(int n, int a, int c, int z, int dmin, int mmin, List<int[]> cur, List<List<int[]>> out) { if (z == 0) { if (n == 0 && a == 0 && c == 0) out.add(new ArrayList<>(cur)); return; }
        for (int d = dmin; d <= n; d++) for (int m = (d == dmin ? mmin : 1); d * m <= n; m++) { if (d * d > a || m * m > c) continue; cur.add(new int[]{d, m}); rec(n - d * m, a - d * d, c - m * m, z - 1, d, m, cur, out); cur.remove(cur.size() - 1); } }
    /** Invariant 2-planes of a module with isotypic types {(d, m)}: [class 0 none / 1 unique / 2 positive-dimensional or several, max family dimension, #components]. */
    static int[] twoPlanes(List<int[]> types) { int comps = 0, maxDim = -1; for (int i = 0; i < types.size(); i++) { int d = types.get(i)[0], m = types.get(i)[1];
            if (d == 2) { comps++; maxDim = Math.max(maxDim, m - 1); } if (d == 1 && m >= 2) { comps++; maxDim = Math.max(maxDim, 2 * (m - 2)); }
            if (d == 1) for (int j = i + 1; j < types.size(); j++) if (types.get(j)[0] == 1) { comps++; maxDim = Math.max(maxDim, (m - 1) + (types.get(j)[1] - 1)); } }
        if (comps == 0) return new int[]{0, -1, 0}; if (comps == 1 && maxDim == 0) return new int[]{1, 0, 1}; return new int[]{2, maxDim, comps}; }
}
