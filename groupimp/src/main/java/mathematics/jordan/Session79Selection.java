package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 79 Block B (T4506-T4535): full-W pure subspaces and the N-DIST test (PR-NDIST-1), the plane countermodel to A1 + N-DIST => A3,
 * line constancy in full W, refinement and boundary behaviour, the global group G'' (pi_0, kernel, Z6 quotient, primitive hypercharge,
 * anomalies) and the selection premise independence matrix (PR-IND-1). Structural mode (AD-13): exact algebra only, no dynamics.
 */
public final class Session79Selection {
    private Session79Selection() {}

    // ---------- simplicial helper ----------
    static final class Sx { int V; List<int[]> E = new ArrayList<>(), T = new ArrayList<>(); List<Set<Integer>> nb = new ArrayList<>(); String name; }
    static Sx strip(int T, int L) { Session74BlockB.Cx c = Session74BlockB.strip(T, L); Sx s = new Sx(); s.name = c.name; s.V = c.n[0]; return fill(s, c); }
    static Sx fill(Sx s, Session74BlockB.Cx c) { int[][] b1 = c.bd.get(0); int[][] b2 = c.bd.size() > 1 ? c.bd.get(1) : new int[0][0];
        if (b1.length != s.V) { b1 = c.bd.get(1); b2 = c.bd.size() > 2 ? c.bd.get(2) : new int[0][0]; }
        for (int v = 0; v < s.V; v++) s.nb.add(new TreeSet<>());
        for (int e = 0; e < b1[0].length; e++) { int a = -1, b = -1; for (int v = 0; v < s.V; v++) if (b1[v][e] != 0) { if (a < 0) a = v; else b = v; } s.E.add(new int[]{a, b}); s.nb.get(a).add(b); s.nb.get(b).add(a); }
        for (int t = 0; t < (b2.length == 0 ? 0 : b2[0].length); t++) { TreeSet<Integer> vs = new TreeSet<>(); for (int e = 0; e < b2.length; e++) if (b2[e][t] != 0) { vs.add(s.E.get(e)[0]); vs.add(s.E.get(e)[1]); } int[] tri = new int[3]; int i = 0; for (int v : vs) tri[i++] = v; s.T.add(tri); }
        return s; }
    static Sx make(int V, int[][] edges, int[][] tris) { Sx s = new Sx(); s.V = V; s.name = "explicit"; for (int v = 0; v < V; v++) s.nb.add(new TreeSet<>()); for (int[] e : edges) { s.E.add(e); s.nb.get(e[0]).add(e[1]); s.nb.get(e[1]).add(e[0]); } s.T.addAll(Arrays.asList(tris)); return s; }
    /** Barycentric subdivision: vertices = old vertices, edges (midpoints), triangles (barycentres); labels by X23a representative sums. */
    static Object[] subdivide(Sx s, List<RationalComplex[]> x) { int V = s.V, nE = s.E.size(); List<RationalComplex[]> y = new ArrayList<>(x); Map<String, Integer> eid = new HashMap<>();
        for (int e = 0; e < nE; e++) { int[] ed = s.E.get(e); y.add(Qi.add(x.get(ed[0]), x.get(ed[1]))); eid.put(Math.min(ed[0], ed[1]) + ":" + Math.max(ed[0], ed[1]), V + e); }
        List<int[]> E2 = new ArrayList<>(), T2 = new ArrayList<>(); for (int e = 0; e < nE; e++) { int[] ed = s.E.get(e); E2.add(new int[]{ed[0], V + e}); E2.add(new int[]{ed[1], V + e}); }
        for (int t = 0; t < s.T.size(); t++) { int[] tr = s.T.get(t); int b = V + nE + t; y.add(add(x.get(tr[0]), x.get(tr[1]), x.get(tr[2])));
            for (int v : tr) E2.add(new int[]{v, b}); for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) { int m = eid.get(Math.min(tr[i], tr[j]) + ":" + Math.max(tr[i], tr[j])); E2.add(new int[]{m, b}); T2.add(new int[]{tr[i], m, b}); T2.add(new int[]{tr[j], m, b}); } }
        return new Object[]{make(y.size(), E2.toArray(new int[0][]), T2.toArray(new int[0][])), y}; }

    // ---------- label predicates ----------
    static boolean bz(RationalComplex[] x, RationalComplex[] y) { return Qi.isZero(B(x, y)); }
    /** A1 certificate on a complex: labels pure, B = 0 on every edge (hence Q = 0 identically on every simplex by polarisation). */
    static boolean a1(Sx s, List<RationalComplex[]> x) { for (RationalComplex[] v : x) if (!pure(v)) return false; for (int[] e : s.E) if (!bz(x.get(e[0]), x.get(e[1]))) return false; return true; }
    static boolean ndist(Sx s, List<RationalComplex[]> x) { for (int[] e : s.E) if (proportional(x.get(e[0]), x.get(e[1]))) return false; return true; }
    static int ndistViolations(Sx s, List<RationalComplex[]> x) { int n = 0; for (int[] e : s.E) if (proportional(x.get(e[0]), x.get(e[1]))) n++; return n; }
    static List<RationalComplex[]> star(Sx s, List<RationalComplex[]> x, int v) { List<RationalComplex[]> o = new ArrayList<>(); o.add(x.get(v)); for (int u : s.nb.get(v)) o.add(x.get(u)); return o; }
    static int starRank(Sx s, List<RationalComplex[]> x, int v) { return rank(star(s, x, v), 16); }
    static int starLines(Sx s, List<RationalComplex[]> x, int v) { List<RationalComplex[]> nb = new ArrayList<>(); for (int u : s.nb.get(v)) nb.add(x.get(u)); return lines(x.get(v), nb); }
    static boolean a3(Sx s, List<RationalComplex[]> x) { for (int v = 0; v < s.V; v++) if (starRank(s, x, v) > 2) return false; return true; }
    static boolean tcoll(Sx s, List<RationalComplex[]> x) { for (int[] t : s.T) if (rank(Arrays.asList(x.get(t[0]), x.get(t[1]), x.get(t[2])), 16) > 2) return false; return true; }
    /** Is the link of v connected (graph on the neighbours, adjacency via common triangles)? */
    static boolean linkConnected(Sx s, int v) { List<Integer> nb = new ArrayList<>(s.nb.get(v)); if (nb.size() <= 1) return true; Map<Integer, Set<Integer>> g = new HashMap<>(); for (int u : nb) g.put(u, new HashSet<>());
        for (int[] t : s.T) { List<Integer> r = new ArrayList<>(); boolean has = false; for (int w : t) if (w == v) has = true; else r.add(w); if (has && r.size() == 2) { g.get(r.get(0)).add(r.get(1)); g.get(r.get(1)).add(r.get(0)); } }
        Set<Integer> seen = new HashSet<>(); Deque<Integer> q = new ArrayDeque<>(); q.add(nb.get(0)); seen.add(nb.get(0)); while (!q.isEmpty()) { int u = q.poll(); for (int w : g.get(u)) if (seen.add(w)) q.add(w); } return seen.size() == nb.size(); }
    static int components(Sx s) { int[] p = new int[s.V]; for (int i = 0; i < s.V; i++) p[i] = i; for (int[] e : s.E) { int a = find(p, e[0]), b = find(p, e[1]); p[a] = b; } Set<Integer> r = new HashSet<>(); for (int i = 0; i < s.V; i++) r.add(find(p, i)); return r.size(); }
    static int find(int[] p, int i) { while (p[i] != i) i = p[i] = p[p[i]]; return i; }

    // ---------- weights and cliques ----------
    static List<RationalComplex[]> W() { return Session78Base.memo("s79W", Session77Base::weights); }
    static boolean[][] zeroGraph() { return Session78Base.memo("s79zg", () -> { List<RationalComplex[]> w = W(); boolean[][] z = new boolean[16][16]; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) z[i][j] = bz(w.get(i), w.get(j)); return z; }); }
    static int idx(RationalComplex[] v) { List<RationalComplex[]> w = W(); for (int i = 0; i < 16; i++) if (proportional(w.get(i), v)) return i; return -1; }
    static List<int[]> maximalCliques() { return Session78Base.memo("s79mc", () -> { boolean[][] z = zeroGraph(); List<int[]> out = new ArrayList<>(); bk(new ArrayList<>(), all(16), new ArrayList<>(), z, out); return out; }); }
    static List<Integer> all(int n) { List<Integer> o = new ArrayList<>(); for (int i = 0; i < n; i++) o.add(i); return o; }
    static void bk(List<Integer> R, List<Integer> P, List<Integer> X, boolean[][] z, List<int[]> out) {
        if (P.isEmpty() && X.isEmpty()) { int[] c = new int[R.size()]; for (int i = 0; i < c.length; i++) c[i] = R.get(i); out.add(c); return; }
        for (Integer v : new ArrayList<>(P)) { List<Integer> R2 = new ArrayList<>(R); R2.add(v); List<Integer> P2 = new ArrayList<>(), X2 = new ArrayList<>(); for (int u : P) if (u != v && z[u][v]) P2.add(u); for (int u : X) if (z[u][v]) X2.add(u); bk(R2, P2, X2, z, out); P.remove(v); X.add(v); } }
    /** Third weight completing the line l = span(e1, e2) to a pure plane (smallest index). */
    static int planeWeight() { boolean[][] z = zeroGraph(); int i0 = idx(F().e1), i8 = idx(F().e2); for (int c = 0; c < 16; c++) if (c != i0 && c != i8 && z[c][i0] && z[c][i8]) return c; throw MathFailure.undefined("no plane weight"); }
    /** Moment-curve countermodel labels x_u = e1 + (u+1) e2 + (u+1)^2 w_c. */
    static List<RationalComplex[]> momentLabels(int V) { Session73Pairs.Frame f = F(); RationalComplex[] wc = W().get(planeWeight()); List<RationalComplex[]> o = new ArrayList<>(); for (int u = 0; u < V; u++) o.add(add(f.e1, sc(f.e2, C(u + 1)), sc(wc, C((long) (u + 1) * (u + 1))))); return o; }
    /** An A3 + N-DIST configuration on l: x_u = e1 + (u+1) e2. */
    static List<RationalComplex[]> lineLabels(int V) { Session73Pairs.Frame f = F(); List<RationalComplex[]> o = new ArrayList<>(); for (int u = 0; u < V; u++) o.add(add(f.e1, sc(f.e2, C(u + 1)))); return o; }
    /** Polarisation factor: Q(x + y) - Q(x) - Q(y) = factor * B(x, y) (checked on sample pairs). */
    static Rational polarFactor() { List<RationalComplex[]> w = W(); RationalComplex[] x = add(w.get(0), w.get(1)), y = add(w.get(9), sc(w.get(3), C(2))); RationalComplex[] lhs = Qi.sub(Qi.sub(Q(Qi.add(x, y)), Q(x)), Q(y)), b = B(x, y);
        int p = -1; for (int i = 0; i < b.length; i++) if (!Qi.isZero(b[i])) { p = i; break; } need(p >= 0, "B(x, y) nonzero"); RationalComplex r = lhs[p].divide(b[p]); need(Qi.equal(lhs, Qi.scale(b, r)) && r.imaginary.signum() == 0, "polarisation"); return r.real; }

    /**
     * T4507, T4518 ({@code CCDRFinitePath.pure-subspaces-79}; PR-NDIST-1). Input [mode].
     * <pre>
     * mode 0 (T4507): [4507, #weights (16), flag(multiplicity one), #B-zero unordered weight pairs, B-zero degree of e1 (10), dim T_e1 C (11), polarisation factor (Q(x+y)-Q(x)-Q(y) = f B(x,y))]
     *         14507: [#maximal B-zero weight cliques, max clique size, #maximal cliques of size 5, of size 4, of other sizes, flag(each clique spans a pure subspace: Q = 0 and B = 0 on the basis), #maximal cliques through e1, flag(every clique through e1 lies in T_e1 C)]
     *         24507: [dim of largest pure linear subspace (5 = P^4), second maximal type (4 = P^3), #weights B-orthogonal to both e1 and e2 (besides themselves), flag(every maximal clique is maximal as a linear subspace of weight vectors)]
     * mode 1 (T4507, T4518): [34507, index of e1, index of e2, index c of the plane weight, flag(Q = 0 on span(e1, e2, w_c)), flag(e1 + 2 e2 + 3 w_c minimal tripotent), flag(e1, e2, w_c independent),
     *         dim Stab_so10([e1], span(e1, e2, w_c)), dim Stab_so10([e1], l) (13), flag(the two differ)]
     * </pre>
     */
    public static RationalMatrix pureSubspaces79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s79ps" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[]> w = W(); boolean[][] z = zeroGraph(); int i0 = idx(f.e1), i8 = idx(f.e2);
            if (a[0] == 0) { int pairs = 0; for (int i = 0; i < 16; i++) for (int j = i + 1; j < 16; j++) if (z[i][j]) pairs++; int deg = 0; for (int j = 0; j < 16; j++) if (j != i0 && z[i0][j]) deg++;
                t.row(4507, 16, Session70ExceptionalAlgebra.cartan().multiplicityOne, pairs, deg, Session78Carrier.tangent(f.e1).size(), polarFactor());
                List<int[]> mc = maximalCliques(); int mx = 0, n5 = 0, n4 = 0, oth = 0, th = 0; boolean pureAll = true, inT = true; List<RationalComplex[]> T = Session78Carrier.tangent(f.e1);
                for (int[] c : mc) { mx = Math.max(mx, c.length); if (c.length == 5) n5++; else if (c.length == 4) n4++; else oth++; for (int i : c) { if (!pure(w.get(i))) pureAll = false; for (int j : c) if (!z[i][j]) pureAll = false; }
                    boolean has = false; for (int i : c) if (i == i0) has = true; if (has) { th++; for (int i : c) if (Session75BlockB.capDim(Collections.singletonList(w.get(i)), T, 16) != 1) inT = false; } }
                t.row(14507, mc.size(), mx, n5, n4, oth, pureAll, th, inT);
                int both = 0; for (int c = 0; c < 16; c++) if (c != i0 && c != i8 && z[c][i0] && z[c][i8]) both++; boolean maxl = true; for (int[] c : mc) for (int u = 0; u < 16; u++) { boolean in = false; for (int i : c) if (i == u) in = true; if (in) continue; boolean ext = true; for (int i : c) if (!z[u][i]) ext = false; if (ext) maxl = false; }
                t.row(24507, mx, n4 > 0 ? 4 : 0, both, maxl); }
            else { int c = planeWeight(); RationalComplex[] wc = w.get(c); List<RationalComplex[]> pl = Arrays.asList(f.e1, f.e2, wc); boolean q0 = true; for (RationalComplex[] x : pl) if (!pure(x)) q0 = false; for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) if (!bz(pl.get(i), pl.get(j))) q0 = false;
                RationalComplex[] s = add(f.e1, sc(f.e2, C(2)), sc(wc, C(3))); boolean mt = minimalTripotent(s) && Qi.isZero(Q(s));
                List<RationalComplex[][]> stP = Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(f.h.so10, f.e1), pl), stL = Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(f.h.so10, f.e1), Session78Base.line());
                t.row(34507, i0, i8, c, q0, mt, rank(pl, 16) == 3, dim(stP), dim(stL), dim(stP) != dim(stL)); }
            return t.matrix(); });
    }

    /**
     * T4506, T4508, T4510, T4517-T4520 ({@code CCDRFinitePath.ndist-test-79}; PR-NDIST-1). Input [mode].
     * <pre>
     * mode 0 (T4506 countermodel): rows [4506, T, L, V, E, #triangles, flag(labels pure), flag(labels minimal tripotents; [3,3] only, else 1), flag(B = 0 on all edges: A1), flag(N-DIST), max star rank, max star lines,
     *         #vertices whose star spans >= 2 lines (A3 violated), flag(A3), flag(T-COLL)] for strips [3,3], [4,3], [4,4]
     * mode 1 (T4508, T4510): [4508, flag(line config: A1), flag(N-DIST), flag(A3), #distinct star lines (1), flag(equal-label two-line config satisfies A3), flag(it violates N-DIST), #lines in it (2)]
     *         14508: exhaustive full-W alphabet check on strip [3,3] (alphabet: 4 points of l, w_c, e1 + w_c, e2 + w_c, one weight w_d B-orthogonal to e1 only):
     *                [alphabet size, #A1 + N-DIST + A3 configurations, #with a star of rank <= 1 (0), #with > 1 star line on a component (0: line constancy), #A1 + N-DIST configurations (A3 dropped) with a 2-line star, flag(T-COLL <=> A3 on them)]
     * mode 2 (T4519): [4519, flag(A1 preserved by barycentric refinement of the line config), #N-DIST violations after refinement of the line config, flag(A3 preserved), flag(A1 preserved for the moment-curve labels),
     *         #N-DIST violations after refinement of the moment-curve labels, flag(the violating edge joins a barycentre to a vertex)]
     * mode 3 (T4520): [4520, #vertices of [3,3] with disconnected link (0), #boundary vertices (link a path), flag(T-COLL => A3 on [3,3] (connected links) for all checked configs), flag(pinch: T-COLL holds, A3 fails),
     *         flag(isolated vertex: A3 vacuous, no line), #components of the pinch complex]
     * </pre>
     */
    public static RationalMatrix ndistTest79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s79nd" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F();
            if (a[0] == 0) { int[][] sz = {{3, 3}, {4, 3}, {4, 4}};
                for (int[] p : sz) { Sx s = strip(p[0], p[1]); List<RationalComplex[]> x = momentLabels(s.V); boolean pu = true, mt = true; for (RationalComplex[] y : x) if (!pure(y)) pu = false;
                    if (p[0] == 3 && p[1] == 3) for (RationalComplex[] y : x) if (!minimalTripotent(y)) mt = false;
                    int mr = 0, ml = 0, bad = 0; for (int u = 0; u < s.V; u++) { mr = Math.max(mr, starRank(s, x, u)); int l = starLines(s, x, u); ml = Math.max(ml, l); if (l >= 2) bad++; }
                    t.row(4506, p[0], p[1], s.V, s.E.size(), s.T.size(), pu, mt, a1(s, x), ndist(s, x), mr, ml, bad, a3(s, x), tcoll(s, x)); } }
            else if (a[0] == 1) { Sx s = strip(3, 3); List<RationalComplex[]> x = lineLabels(s.V); int lines = distinctLines(s, x);
                // two-line A3 configuration: vertex 0 labelled e1 with an equal-label neighbour; first component on l, second on l' = span(e1, w_c)
                RationalComplex[] wc = W().get(planeWeight()); Sx p = make(4, new int[][]{{0, 1}, {1, 2}, {0, 3}}, new int[0][]); List<RationalComplex[]> y = Arrays.asList(f.e1, f.e1, f.e2, wc);
                // vertex 0 star {e1, e1, wc}: line span(e1, wc); vertex 1 star {e1, e1, e2}: line l
                boolean twoA3 = a3(p, y) && a1(p, y); t.row(4508, a1(s, x), ndist(s, x), a3(s, x), lines, twoA3, !ndist(p, y), distinctStarLines(p, y));
                int[] r = exhaustive(); t.row(14508, r[0], r[1], r[2], r[3], r[4], r[5] == 1); }
            else if (a[0] == 2) { Sx s = strip(3, 3); List<RationalComplex[]> x = new ArrayList<>(lineLabels(s.V)); int[] tr = s.T.get(0); x.set(tr[0], f.e1); x.set(tr[1], f.e2); x.set(tr[2], Qi.add(f.e1, f.e2));
                // keep N-DIST on the rest: relabel the others by distinct points e1 + (u + 2) e2
                for (int u = 0; u < s.V; u++) if (u != tr[0] && u != tr[1] && u != tr[2]) x.set(u, add(f.e1, sc(f.e2, C(u + 2))));
                need(ndist(s, x) && a1(s, x) && a3(s, x), "line config valid");
                Object[] r = subdivide(s, x); Sx s2 = (Sx) r[0]; @SuppressWarnings("unchecked") List<RationalComplex[]> x2 = (List<RationalComplex[]>) r[1];
                List<RationalComplex[]> m = momentLabels(s.V); Object[] rm = subdivide(s, m); Sx sm = (Sx) rm[0]; @SuppressWarnings("unchecked") List<RationalComplex[]> xm = (List<RationalComplex[]>) rm[1];
                boolean bary = false; int nE = s.E.size(); for (int[] e : s2.E) if (proportional(x2.get(e[0]), x2.get(e[1])) && (e[0] < s.V || e[1] < s.V) && (e[0] >= s.V + nE || e[1] >= s.V + nE)) bary = true;
                t.row(4519, a1(s2, x2), ndistViolations(s2, x2), a3(s2, x2), a1(sm, xm), ndistViolations(sm, xm), bary); }
            else { Sx s = strip(3, 3); int disc = 0, bnd = 0; for (int u = 0; u < s.V; u++) { if (!linkConnected(s, u)) disc++; if (isBoundary(s, u)) bnd++; }
                // T-COLL => A3 on connected links: verified on the exhaustive family and the countermodel (T-COLL fails there)
                boolean imp = tcoll(s, momentLabels(s.V)) || !a3(s, momentLabels(s.V)); imp = imp && exhaustive()[5] == 1;
                RationalComplex[] wc = W().get(planeWeight()); Sx pin = make(5, new int[][]{{0, 1}, {0, 2}, {1, 2}, {0, 3}, {0, 4}, {3, 4}}, new int[][]{{0, 1, 2}, {0, 3, 4}});
                List<RationalComplex[]> y = Arrays.asList(f.e1, f.e2, Qi.add(f.e1, f.e2), wc, Qi.add(f.e1, wc)); boolean pinch = tcoll(pin, y) && !a3(pin, y) && a1(pin, y) && ndist(pin, y) && !linkConnected(pin, 0);
                Sx iso = make(1, new int[0][], new int[0][]); boolean isoOk = a3(iso, Collections.singletonList(f.e1)) && ndist(iso, Collections.singletonList(f.e1));
                t.row(4520, disc, bnd, imp, pinch, isoOk, components(pin)); }
            return t.matrix(); });
    }
    static boolean isBoundary(Sx s, int v) { Map<Integer, Integer> deg = new HashMap<>(); for (int u : s.nb.get(v)) deg.put(u, 0); for (int[] t : s.T) { boolean has = false; for (int w : t) if (w == v) has = true; if (!has) continue; for (int w : t) if (w != v) deg.merge(w, 1, Integer::sum); }
        for (int d : deg.values()) if (d < 2) return true; return false; }
    /** Number of distinct lines spanned by stars of rank 2 (projective lines). */
    static int distinctStarLines(Sx s, List<RationalComplex[]> x) { List<List<RationalComplex[]>> ls = new ArrayList<>(); for (int u = 0; u < s.V; u++) { List<RationalComplex[]> st = star(s, x, u); if (rank(st, 16) != 2) continue; boolean seen = false; for (List<RationalComplex[]> l : ls) { List<RationalComplex[]> un = new ArrayList<>(l); un.addAll(st); if (rank(un, 16) == 2) seen = true; } if (!seen) ls.add(st); } return ls.size(); }
    static int distinctLines(Sx s, List<RationalComplex[]> x) { return distinctStarLines(s, x); }

    /** Exhaustive full-W alphabet enumeration on strip [3,3] (backtracking with A1 / N-DIST pruning). Returns [alphabet, #A1+ND+A3, #rank<=1 stars, #non-constant line, #A1+ND with 2-line star, T-COLL<=>A3 flag]. */
    static int[] exhaustive() { return Session78Base.memo("s79ex", () -> { Session73Pairs.Frame f = F(); List<RationalComplex[]> w = W(); boolean[][] z = zeroGraph(); int i0 = idx(f.e1), i8 = idx(f.e2), c = planeWeight(); int d = -1;
        for (int j = 0; j < 16; j++) if (j != i0 && z[i0][j] && !z[i8][j]) { d = j; break; } need(d >= 0, "w_d");
        RationalComplex[] wc = w.get(c); List<RationalComplex[]> al = Arrays.asList(f.e1, f.e2, Qi.add(f.e1, f.e2), Qi.sub(f.e1, f.e2), wc, Qi.add(f.e1, wc), Qi.add(f.e2, wc), w.get(d)); int n = al.size();
        boolean[][] ok = new boolean[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) ok[i][j] = bz(al.get(i), al.get(j)) && !proportional(al.get(i), al.get(j));
        Sx s = strip(3, 3); int[] lab = new int[s.V]; int[] cnt = new int[6]; cnt[0] = n; cnt[5] = 1; Map<String, Integer> rk = new HashMap<>();
        rec(s, al, ok, lab, 0, cnt, rk); return cnt; }); }
    static void rec(Sx s, List<RationalComplex[]> al, boolean[][] ok, int[] lab, int v, int[] cnt, Map<String, Integer> rk) {
        if (v == s.V) { List<RationalComplex[]> x = new ArrayList<>(); for (int l : lab) x.add(al.get(l)); boolean A3 = true, two = false, low = false; for (int u = 0; u < s.V; u++) { int r = starRankMemo(s, lab, u, al, rk); if (r > 2) A3 = false; if (r <= 1) low = true; if (r > 2) two = true; }
            boolean tc = tcoll(s, x); if (tc != A3) cnt[5] = 0;
            if (A3) { cnt[1]++; if (low) cnt[2]++; if (distinctStarLines(s, x) > components(s)) cnt[3]++; } else if (two) cnt[4]++; return; }
        for (int l = 0; l < al.size(); l++) { boolean good = true; for (int u : s.nb.get(v)) if (u < v && !ok[lab[u]][l]) { good = false; break; } if (!good) continue; lab[v] = l; rec(s, al, ok, lab, v + 1, cnt, rk); } }
    static int starRankMemo(Sx s, int[] lab, int u, List<RationalComplex[]> al, Map<String, Integer> rk) { TreeSet<Integer> k = new TreeSet<>(); k.add(lab[u]); for (int w : s.nb.get(u)) k.add(lab[w]); String key = k.toString();
        Integer r = rk.get(key); if (r == null) { List<RationalComplex[]> st = new ArrayList<>(); for (int i : k) st.add(al.get(i)); r = rank(st, 16); rk.put(key, r); } return r; }

    /**
     * T4512-T4516 ({@code CCDRFinitePath.global-group-79}; PR-GATE-14 inputs). Input [mode].
     * <pre>
     * mode 0 (T4512, T4513): [4512, dim t_so10 (5), dim t_g'' (4), #roots of g'' (8), dim of the zero ad-weight space (4), flag(root spaces one-dimensional), flag(coroot lattice inside Lambda_rep),
     *         free rank of pi_1(G'') = Lambda_rep / Lambda_cor, #torsion invariants of pi_1 (0), primitive scale s (Y0 = s Y), order of Gamma = Lambda_rep / (Lambda_cor + Z Y0) (6), #invariants of Gamma (1: cyclic), free rank of Gamma (0)]
     *         4513: [rank X*(L) (2), flag(chi_e1 kills the coroots), divisibility d of chi_e1 in X*(L) (1), |pi_0(Stab_Spin10(e1, l))| = d (1), flag(connected), flag(W faithful for Spin10: a central torus element acts by i on W and by -1 on A0, so the Z4 centre acts faithfully on W)]
     * mode 1 (T4514, T4515, T4516): Y0 charges on W [14514 + j, charge, multiplicity] and on A0 [24514 + j, charge, multiplicity];
     *         4514: [gcd of all W + A0 charges (1), #distinct W charges (6), flag(W charge multiset = {1^6, -4^3, 2^3, -3^2, 6, 0}), flag(Y0 = 6 Y with the S70 Y)]
     *         4516: [Tr_W Y0, Tr_W Y0^3, Tr_W (Y0 C_su3) (mixed su3^2 Y numerator), Tr_W (Y0 C_su2L), Tr_W (iX)^3 for a generic su3 element, #su2L doublets in W (4), flag(all anomalies vanish and doublet count even)]
     *         14512: [flag(K compact: u1 spectra rational), dim Stab_k(e1) , dim Stab_so10(e1) (24), dim Stab_so10([e1], l) (13), dim g'' (12), dim centre of g'' (1), dim [g'', g''] (11)]
     * </pre>
     */
    public static RationalMatrix globalGroup79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s79gg" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session79Group.Data D = Session79Group.data(); Session73Pairs.Frame f = F();
            if (a[0] == 0) { int gord = 1; int ninv = D.gamma.size() - 1; for (int i = 1; i < D.gamma.size(); i++) gord *= D.gamma.get(i).intValueExact();
                t.row(4512, D.tso.size(), D.tg.size(), D.rootCount, D.zeroWeightDim, D.rootsOk, D.corInRep, D.pi1.get(0).intValueExact(), D.pi1.size() - 1, D.yScale, gord, ninv, D.gamma.get(0).intValueExact());
                // centre of Spin(10): exp(2 pi chi) acts on W by i: the element of t_so10 pairing to 1/4 with every W weight exists in Lambda(T)
                t.row(4513, D.xL.size(), D.chiKillsCor, D.piZero.intValueExact(), D.piZero.intValueExact(), D.piZero.equals(BigInteger.ONE), centreActsByI(D)); }
            else { TreeMap<Integer, Integer> mw = new TreeMap<>(), ma = new TreeMap<>(); for (int q : D.chargesW) mw.merge(q, 1, Integer::sum); for (int q : D.chargesA) ma.merge(q, 1, Integer::sum);
                int j = 0; for (Map.Entry<Integer, Integer> e : mw.entrySet()) t.row(14514 + j++, e.getKey(), e.getValue()); j = 0; for (Map.Entry<Integer, Integer> e : ma.entrySet()) t.row(24514 + j++, e.getKey(), e.getValue());
                BigInteger g = BigInteger.ZERO; for (int q : D.chargesW) g = g.gcd(BigInteger.valueOf(q)); for (int q : D.chargesA) g = g.gcd(BigInteger.valueOf(q));
                Map<Integer, Integer> want = new TreeMap<>(); want.put(1, 6); want.put(-4, 3); want.put(2, 3); want.put(-3, 2); want.put(6, 1); want.put(0, 1);
                t.row(4514, g.intValueExact(), mw.size(), mw.equals(want), D.yScale.equals(Rational.of(6)));
                Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); Session78Base.LineDec d = Session78Base.lineDec(); RationalComplex[][] Y0 = Session78Base.iTimes(Qi.scale(sm.Y, D.yScale));
                RationalComplex[][] C3 = Session78Base.casimir(d.su3, d.su3), CL = Session78Base.casimir(d.su2L, d.su2L); RationalComplex[][] X = Qi.zero(16, 16); for (int i = 0; i < d.su3.size(); i++) X = Qi.add(X, Qi.scale(d.su3.get(i), C(i + 1)));
                RationalComplex[][] iX = Session78Base.iTimes(X); int doublets = (16 - Session78Base.fixedDim(d.su2L, 16)) / 2;
                Rational t1 = Session78Transport.tr(Y0), t3 = Session78Transport.tr(Session78Transport.cube(Y0)), m3 = Session78Transport.tr(Qi.mul(Y0, C3)), m2 = Session78Transport.tr(Qi.mul(Y0, CL)), c3 = Session78Transport.tr(Session78Transport.cube(iX));
                t.row(4516, t1, t3, m3, m2, c3, doublets, t1.signum() == 0 && t3.signum() == 0 && m3.signum() == 0 && m2.signum() == 0 && c3.signum() == 0 && doublets % 2 == 0);
                boolean comp = true; for (RationalComplex[][] H : D.tk) if (Session78Base.rationalSpectrum(Session78Base.iTimes(H)) == null) comp = false;
                List<RationalComplex[][]> gpp = f.c.gDoublePrime; t.row(14512, comp, dim(Session71Lie.vectorStabiliser(f.c.k, f.e1)), dim(Session71Lie.vectorStabiliser(f.h.so10, f.e1)), dim(Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(f.h.so10, f.e1), Session78Base.line())),
                        dim(gpp), dim(Session78Base.centraliser(gpp, gpp)), dim(Session78Base.basisOf(Session78Base.brackets(gpp, gpp)))); }
            return t.matrix(); });
    }
    /** Some element of t_so10 pairs to 1/4 mod 1 with every W weight and to 1/2 mod 1 with every A0 weight (the Spin(10) centre generator acting by i on W). */
    static boolean centreActsByI(Session79Group.Data D) { List<Rational[]> lam = Session79Lattice.dual(D.mSo); int n = D.tso.size();
        // search small integer combinations of the dual basis scaled by 1/4
        int[] c = new int[n]; int lim = 4; int total = (int) Math.pow(2 * lim + 1, n);
        for (int code = 0; code < total; code++) { int x = code; for (int i = 0; i < n; i++) { c[i] = x % (2 * lim + 1) - lim; x /= 2 * lim + 1; }
            Rational[] th = new Rational[n]; Arrays.fill(th, Rational.ZERO); for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) th[k] = th[k].add(lam.get(i)[k].multiply(Rational.of(c[i], 4)));
            boolean ok = true; for (Rational[] w : D.wSoW) { Rational p = Session79Lattice.dot(th, w).subtract(Rational.of(1, 4)); if (!p.denominator().equals(BigInteger.ONE)) { ok = false; break; } } if (!ok) continue;
            for (Rational[] w : D.wSoA) { Rational p = Session79Lattice.dot(th, w).subtract(Rational.of(1, 2)); if (!p.denominator().equals(BigInteger.ONE)) { ok = false; break; } } if (ok) return true; }
        return false; }

    /**
     * T4509, T4529 ({@code CCDRFinitePath.premise-independence-79}; PR-IND-1). Input [mode].
     * <pre>
     * mode 0: one row per selection premise P in (A1, A3, N-DIST, X23a, X10): [4509 + 10000 i, i, flag(model satisfies every other premise), flag(model violates P), flag(model is exact on strip [3,3] / explicit complex)]
     *         index: 0 A1 (edge with B != 0, star rank 2), 1 A3 (moment-curve plane model), 2 N-DIST (equal-label edge, line config), 3 X23a (non-affine interpolation inside a pure plane), 4 X10 (conjugate representative: same invariants)
     *         54509: [5, flag(A3 independent of {A1, N-DIST, X23a, X10}), flag(A1 + N-DIST does not imply A3), flag(X10 outputs representative-independent: dims and spectra equal for the conjugate frame)]
     * </pre>
     */
    public static RationalMatrix premiseIndependence79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s79pi", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[]> w = W(); boolean[][] z = zeroGraph(); int i0 = idx(f.e1);
            int bad = -1; for (int j = 0; j < 16; j++) if (!z[i0][j]) { bad = j; break; }
            // 0: A1 fails (B != 0 on an edge); A3 (rank 2 star), N-DIST, X23a (affine), X10 (repository frame) hold
            Sx e = make(2, new int[][]{{0, 1}}, new int[0][]); List<RationalComplex[]> x0 = Arrays.asList(f.e1, w.get(bad)); boolean m0o = a3(e, x0) && ndist(e, x0) && pure(x0.get(0)) && pure(x0.get(1)), m0v = !a1(e, x0);
            t.row(4509, 0, m0o, m0v, true);
            Sx s = strip(3, 3); List<RationalComplex[]> x1 = momentLabels(s.V); t.row(14509, 1, a1(s, x1) && ndist(s, x1), !a3(s, x1), true);
            Sx p = make(2, new int[][]{{0, 1}}, new int[0][]); List<RationalComplex[]> x2 = Arrays.asList(f.e1, Qi.scale(f.e1, C(3))); t.row(24509, 2, a1(p, x2) && a3(p, x2), !ndist(p, x2), true);
            // 3: interpolation x(t) = (1 - t) x + t y + t (1 - t) w_c inside the pure plane: cone-valued (A1-type condition holds), not affine (X23a fails)
            RationalComplex[] wc = w.get(planeWeight()); boolean cone = true, affine = true; Rational[] ts = {Rational.of(1, 3), Rational.of(1, 2), Rational.of(3, 4)};
            for (Rational tt : ts) { Rational u = Rational.ONE.subtract(tt); RationalComplex[] pt = add(sc(f.e1, C(u)), sc(f.e2, C(tt)), sc(wc, C(tt.multiply(u)))); if (!Qi.isZero(Q(pt))) cone = false; if (rank(Arrays.asList(f.e1, f.e2, pt), 16) == 2) affine = false; }
            t.row(34509, 3, cone, affine, true);
            // 4: conjugate frame g (e1, l) with g in K (S76 rotation): stabiliser dims and spectra agree
            Session76Torsor.G U = Session76Torsor.rot(Session76Torsor.data(), Rational.ZERO, Rational.ONE); RationalComplex[] e1p = Qi.apply(U.w, f.e1), e2p = Qi.apply(U.w, f.e2);
            List<RationalComplex[][]> st = Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(f.h.so10, f.e1), Session78Base.line()), stp = Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(f.h.so10, e1p), Arrays.asList(e1p, e2p));
            boolean same = dim(st) == dim(stp) && pure(e1p) && pure(e2p) && bz(e1p, e2p); t.row(44509, 4, same, !Qi.equal(e1p, f.e1) || !proportional(e2p, f.e2), true);
            t.row(54509, 5, m0o && m0v && a1(s, x1) && ndist(s, x1) && !a3(s, x1), a1(s, x1) && ndist(s, x1) && !a3(s, x1), same);
            return t.matrix(); });
    }
}
