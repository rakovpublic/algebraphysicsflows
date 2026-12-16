package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalOctonion;

import java.util.*;

import static mathematics.jordan.Session71Lie.*;

/**
 * Session 71 Blocks F, G, H (T3201-T3225): orbit structure of the native selectors on the causal paths P7 (CDT strip selector), P8 (BD-type
 * action on finite posets) and P9 (CFS-type action), with a generic exact orbit checker (frame permutations S3 x combinatorial automorphisms),
 * flatness of vertex-built connections (S10), and the G2 / F4 isotropy data of P9 compared with the colour su(3) of the bi-Cayley chain.
 */
public final class Session71CausalOrbits {
    private Session71CausalOrbits() {}
    static final int[][] S3 = {{0, 1, 2}, {1, 0, 2}, {0, 2, 1}, {2, 1, 0}, {1, 2, 0}, {2, 0, 1}};

    /** All vertex permutations preserving the undirected edge set (backtracking). */
    static List<int[]> graphAutomorphisms(int n, List<int[]> edges) {
        boolean[][] adj = new boolean[n][n]; for (int[] e : edges) { adj[e[0]][e[1]] = true; adj[e[1]][e[0]] = true; }
        List<int[]> out = new ArrayList<>(); int[] p = new int[n]; Arrays.fill(p, -1); boolean[] used = new boolean[n]; back(0, n, adj, p, used, out); return out;
    }
    static void back(int k, int n, boolean[][] adj, int[] p, boolean[] used, List<int[]> out) {
        if (k == n) { out.add(p.clone()); return; }
        for (int c = 0; c < n; c++) { if (used[c]) continue; boolean ok = true; for (int j = 0; j < k && ok; j++) if (adj[k][j] != adj[c][p[j]]) ok = false; if (!ok) continue; p[k] = c; used[c] = true; back(k + 1, n, adj, p, used, out); used[c] = false; p[k] = -1; }
    }
    /** All order automorphisms of a finite poset given by rel[x][y] = 1 iff x &lt; y. */
    static List<int[]> orderAutomorphisms(int[][] rel) {
        int n = rel.length; List<int[]> out = new ArrayList<>(); int[] p = new int[n]; boolean[] used = new boolean[n];
        backO(0, rel, p, used, out); return out;
    }
    static void backO(int k, int[][] rel, int[] p, boolean[] used, List<int[]> out) {
        int n = rel.length; if (k == n) { out.add(p.clone()); return; }
        for (int c = 0; c < n; c++) { if (used[c]) continue; boolean ok = true; for (int j = 0; j < k && ok; j++) if (rel[k][j] != rel[c][p[j]] || rel[j][k] != rel[p[j]][c]) ok = false; if (!ok) continue; p[k] = c; used[c] = true; backO(k + 1, rel, p, used, out); used[c] = false; }
    }
    /** Number of orbits of the assignment set under S3 (labels) x the vertex group (sigma acts by (sigma a)(sigma(v)) = a(v)). */
    static int orbitCount(List<int[]> set, List<int[]> group) {
        Set<String> seen = new HashSet<>(); int orbits = 0;
        for (int[] a : set) { String k = Arrays.toString(a); if (seen.contains(k)) continue; orbits++;
            for (int[] s : S3) for (int[] g : group) { int[] b = new int[a.length]; for (int v = 0; v < a.length; v++) b[g[v]] = s[a[v]]; seen.add(Arrays.toString(b)); } }
        return orbits;
    }
    /**
     * T3137 ({@code CCDRFinitePath.orbit-checker-71}). Generic exact orbit checker (section 0.9). Input
     * [n, q, labelFlag, s, a_1 (n entries), ..., a_s, r, g_1 (n entries), ..., g_r]: s assignments V -> {0..q-1} on n points, r generators of a point-permutation group
     * (images 0..n-1), labelFlag = 1 to adjoin all permutations of the q labels. The group is closed exactly (BFS); orbits are computed by exact orbit enumeration. Row:
     * <pre>
     * 3137: [|G| (points), #assignments, #orbits, flag(set closed under the group), flag(single orbit), size of the largest orbit, size of the smallest orbit]
     * </pre>
     */
    public static RationalMatrix orbitChecker(RationalVector v) {
        int len = v.dimension(); if (len < 4) throw MathFailure.invalid("Supply [n, q, labelFlag, s, assignments..., r, generators...]");
        int[] a = new int[len]; for (int i = 0; i < len; i++) a[i] = Session69Certificates.integer(v.get(i), "entry");
        int n = a[0], q = a[1], lf = a[2], s = a[3], p = 4; if (n < 1 || n > 12 || q < 1 || q > 4 || s < 1 || s > 20000) throw MathFailure.invalid("n 1..12, q 1..4, s 1..20000");
        List<int[]> set = new ArrayList<>(); Set<String> keys = new HashSet<>();
        for (int i = 0; i < s; i++) { int[] x = Arrays.copyOfRange(a, p, p + n); p += n; for (int y : x) if (y < 0 || y >= q) throw MathFailure.invalid("label out of range"); set.add(x); keys.add(Arrays.toString(x)); }
        int r = a[p++]; List<int[]> gens = new ArrayList<>(); for (int i = 0; i < r; i++) { int[] g = Arrays.copyOfRange(a, p, p + n); p += n; boolean[] seen = new boolean[n]; for (int y : g) { if (y < 0 || y >= n || seen[y]) throw MathFailure.invalid("generator is not a permutation"); seen[y] = true; } gens.add(g); }
        if (p != len) throw MathFailure.invalid("input length mismatch");
        List<int[]> grp = new ArrayList<>(); Set<String> gk = new HashSet<>(); Deque<int[]> todo = new ArrayDeque<>(); int[] id = identity(n); grp.add(id); gk.add(Arrays.toString(id)); todo.add(id);
        while (!todo.isEmpty()) { int[] h = todo.pop(); for (int[] g : gens) { int[] c = new int[n]; for (int i = 0; i < n; i++) c[i] = g[h[i]]; if (gk.add(Arrays.toString(c))) { grp.add(c); todo.add(c); } } }
        List<int[]> labels = new ArrayList<>(); if (lf == 1) permutations(q, new int[q], new boolean[q], 0, labels); else labels.add(identity(q));
        Set<String> done = new HashSet<>(); int orbits = 0, big = 0, small = Integer.MAX_VALUE; boolean closed = true;
        for (int[] x : set) { String k = Arrays.toString(x); if (done.contains(k)) continue; orbits++; Set<String> orb = new HashSet<>();
            for (int[] l : labels) for (int[] g : grp) { int[] y = new int[n]; for (int i = 0; i < n; i++) y[g[i]] = l[x[i]]; String ky = Arrays.toString(y); orb.add(ky); if (!keys.contains(ky)) closed = false; }
            done.addAll(orb); big = Math.max(big, orb.size()); small = Math.min(small, orb.size()); }
        Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3137, grp.size(), keys.size(), orbits, closed, orbits == 1, big, small); return t.matrix();
    }
    static void permutations(int q, int[] cur, boolean[] used, int k, List<int[]> out) { if (k == q) { out.add(cur.clone()); return; } for (int i = 0; i < q; i++) if (!used[i]) { used[i] = true; cur[k] = i; permutations(q, cur, used, k + 1, out); used[i] = false; } }

    static Rational[][] tau() { Rational[][] t = new Rational[3][3]; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) t[i][j] = Session70ExceptionalAlgebra.tform(Session70CausalEJP.E(i), Session70CausalEJP.E(j)); return t; }

    /**
     * T3201-T3206 ({@code CCDRFinitePath.selector-orbits-71}). Input [slices, length, beta] (slices 2..4, length 2..3, beta = +-1). Rows:
     * <pre>
     * 3201: [#vertices, #edges, |Aut(strip graph)|, |foliation-preserving subgroup| (maps every time slice onto a time slice)]
     * 3202: [#assignments, minimum, #minimisers, #orbits under S3 x Aut, #orbits under S3 x Aut_fol, #orbits under S3 alone, flag(unique orbit under S3 x Aut)]
     * 3203: [flag(minimisers are the constant assignments), #distinct idempotent labels used by a minimiser (min, max)]
     * </pre>
     */
    public static RationalMatrix selectorOrbits(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 3, "Supply [slices, length, beta]"); if (a[0] < 2 || a[0] > 4 || a[1] < 2 || a[1] > 3 || Math.abs(a[2]) != 1) throw MathFailure.invalid("slices 2..4, length 2..3, beta = +-1");
        Session70CausalEJP.Strip st = new Session70CausalEJP.Strip(a[0], a[1]); int n = st.vertices(); Session69Certificates.Table t = new Session69Certificates.Table();
        List<int[]> und = new ArrayList<>(); Set<String> es = new HashSet<>(); for (int[] e : st.edges) { int x = Math.min(e[0], e[1]), y = Math.max(e[0], e[1]); if (x != y && es.add(x + "," + y)) und.add(new int[]{x, y}); }
        List<int[]> aut = graphAutomorphisms(n, und), fol = new ArrayList<>();
        for (int[] g : aut) { boolean ok = true; for (int s = 0; s < a[0] && ok; s++) { int target = g[s * a[1]] / a[1]; for (int x = 0; x < a[1]; x++) if (g[s * a[1] + x] / a[1] != target) ok = false; } if (ok) fol.add(g); }
        t.row(3201, n, st.edges.size(), aut.size(), fol.size());
        Rational[][] tau = tau(); int total = 1; for (int i = 0; i < n; i++) total *= 3; Rational best = null; List<int[]> mins = new ArrayList<>();
        for (int c = 0; c < total; c++) { int[] as = new int[n]; int r = c; for (int i = 0; i < n; i++) { as[i] = r % 3; r /= 3; }
            Rational s = Rational.ZERO; for (int[] ed : st.edges) s = s.add(tau[as[ed[0]]][as[ed[1]]]); if (a[2] < 0) s = s.negate();
            int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); } if (cmp <= 0) mins.add(as); }
        List<int[]> idg = Collections.singletonList(identity(n)); int oa = orbitCount(mins, aut), of = orbitCount(mins, fol), os = orbitCount(mins, idg);
        t.row(3202, total, best, mins.size(), oa, of, os, oa == 1);
        boolean constant = true; int lo = 3, hi = 0; for (int[] m : mins) { Set<Integer> u = new HashSet<>(); for (int x : m) u.add(x); lo = Math.min(lo, u.size()); hi = Math.max(hi, u.size()); constant &= u.size() == 1; }
        t.row(3203, constant, lo, hi);
        return t.matrix();
    }
    static int[] identity(int n) { int[] p = new int[n]; for (int i = 0; i < n; i++) p[i] = i; return p; }

    /**
     * T3211-T3214 ({@code CCDRFinitePath.bd-orbits-71}). Input [poset code] (1 chain4, 2 diamond, 3 antichain3, 4 chain5, 5 the 2+2 poset {a&lt;c, b&lt;d}). BD-type action as in S70
     * (sum over links T(e_x o e_y) minus 1/2 sum over non-link relations). Rows:
     * <pre>
     * 3211: [#elements, #relations, #links, |Aut(poset)|]
     * 3212: [#assignments, minimum, #minimisers, #orbits under S3 x Aut, #orbits under S3, flag(unique orbit)]
     * </pre>
     */
    public static RationalMatrix bdOrbits(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [poset code]"); int[][] rel;
        switch (a[0]) { case 1: case 2: case 3: rel = Session69Certificates.poset(a[0]); break; case 4: rel = Session69CausalJordanPaths.chain(5); break;
            case 5: rel = new int[4][4]; rel[0][2] = 1; rel[1][3] = 1; break; default: throw MathFailure.invalid("Poset code 1..5"); }
        int n = rel.length; Session69Certificates.Table t = new Session69Certificates.Table(); Rational[][] L = Session69CausalJordanPaths.links(rel);
        List<int[]> links = new ArrayList<>(); int nrel = 0; for (int x = 0; x < n; x++) for (int y = 0; y < n; y++) { if (rel[x][y] == 1) nrel++; if (L[y][x].signum() != 0) links.add(new int[]{x, y}); }
        List<int[]> aut = orderAutomorphisms(rel);
        t.row(3211, n, nrel, links.size(), aut.size());
        Rational[][] tau = tau(); int total = 1; for (int i = 0; i < n; i++) total *= 3; Rational best = null; List<int[]> mins = new ArrayList<>();
        for (int c = 0; c < total; c++) { int[] as = new int[n]; int r = c; for (int i = 0; i < n; i++) { as[i] = r % 3; r /= 3; } Rational s = Rational.ZERO;
            for (int[] l : links) s = s.add(tau[as[l[0]]][as[l[1]]]);
            for (int x = 0; x < n; x++) for (int y = 0; y < n; y++) if (rel[x][y] == 1 && L[y][x].signum() == 0) s = s.subtract(tau[as[x]][as[y]].multiply(Rational.of(1, 2)));
            int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); } if (cmp <= 0) mins.add(as); }
        int oa = orbitCount(mins, aut), os = orbitCount(mins, Collections.singletonList(identity(n)));
        t.row(3212, total, best, mins.size(), oa, os, oa == 1);
        return t.matrix();
    }

    /**
     * T3207-T3208, T3215-T3216 ({@code CCDRFinitePath.vertex-connection-71}). Input [0]. Flatness of connections built from vertex data on the [3,2] strip and on the diamond. Rows:
     * <pre>
     * 3207: [#triangles of the [3,2] strip, #triangles with nontrivial holonomy for g_vw = U(x_w) U(x_v)^-1 (vertex data x_v), same for independent link elements (S70 linkElement)]
     * 3215: [diamond: #pairs of maximal chains with equal ends, #pairs with different chain holonomies for vertex-built links, same for independent links]
     * </pre>
     */
    public static RationalMatrix vertexConnection(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]"); Session69Certificates.Table t = new Session69Certificates.Table();
        Session70CausalEJP.Strip st = new Session70CausalEJP.Strip(3, 2); int n = st.vertices();
        Rational[][][] Ux = new Rational[n][][], Uxi = new Rational[n][][]; for (int i = 0; i < n; i++) { Rational[] x = Session70CausalEJP.linkElement(200 + i); Ux[i] = Session70CausalEJP.U(x); Uxi[i] = Session70CausalEJP.U(Session70CausalEJP.inverse(x)); }
        Map<Long, Rational[][]> gv = new HashMap<>(); for (int[] e : st.edges) { gv.put(Session70CausalEJP.key(e[0], e[1]), Session70CausalEJP.mul(Ux[e[1]], Uxi[e[0]])); gv.put(Session70CausalEJP.key(e[1], e[0]), Session70CausalEJP.mul(Ux[e[0]], Uxi[e[1]])); }
        Map<Long, Rational[][]> gi = Session70CausalEJP.transports(st, 0);
        Rational[][] I = Session70CausalEJP.id(); int fv = 0, fi = 0;
        for (int[] tri : st.triangles) { if (!Arrays.deepEquals(Session70CausalEJP.holonomy(gv, tri), I)) fv++; if (!Arrays.deepEquals(Session70CausalEJP.holonomy(gi, tri), I)) fi++; }
        t.row(3207, st.triangles.size(), fv, fi);
        int[][] rel = Session69Certificates.poset(2); int m = rel.length; Rational[][] L = Session69CausalJordanPaths.links(rel);
        List<int[]> chains = new ArrayList<>(); for (int x = 0; x < m; x++) { boolean minimal = true; for (int w = 0; w < m; w++) if (L[x][w].signum() != 0) minimal = false; if (minimal) Session70CausalEJP.extend(new ArrayList<>(Collections.singletonList(x)), L, chains); }
        Rational[][][] Vx = new Rational[m][][], Vxi = new Rational[m][][]; for (int i = 0; i < m; i++) { Rational[] x = Session70CausalEJP.linkElement(300 + i); Vx[i] = Session70CausalEJP.U(x); Vxi[i] = Session70CausalEJP.U(Session70CausalEJP.inverse(x)); }
        Map<Long, Rational[][]> lv = new HashMap<>(), li = new HashMap<>(); int k = 0;
        for (int x = 0; x < m; x++) for (int y = 0; y < m; y++) if (L[y][x].signum() != 0) { lv.put(Session70CausalEJP.key(x, y), Session70CausalEJP.mul(Vx[y], Vxi[x])); li.put(Session70CausalEJP.key(x, y), Session70CausalEJP.U(Session70CausalEJP.linkElement(400 + k++))); }
        int pairs = 0, dv = 0, di = 0;
        for (int p = 0; p < chains.size(); p++) for (int q = p + 1; q < chains.size(); q++) { int[] c1 = chains.get(p), c2 = chains.get(q); if (c1[0] != c2[0] || c1[c1.length - 1] != c2[c2.length - 1]) continue; pairs++;
            if (!Arrays.deepEquals(chainHol(lv, c1), chainHol(lv, c2))) dv++; if (!Arrays.deepEquals(chainHol(li, c1), chainHol(li, c2))) di++; }
        t.row(3215, pairs, dv, di);
        return t.matrix();
    }
    static Rational[][] chainHol(Map<Long, Rational[][]> g, int[] ch) { Rational[][] H = Session70CausalEJP.id(); for (int i = 0; i + 1 < ch.length; i++) H = Session70CausalEJP.mul(g.get(Session70CausalEJP.key(ch[i], ch[i + 1])), H); return H; }

    // ------------------------------------------------------------------ P9: G2, F4
    /** Real 8 x 8 matrices of Der(O): D(xy) = D(x) y + x D(y) on basis units. */
    static List<Rational[][]> g2() {
        int n = 8; List<Rational[]> rows = new ArrayList<>();
        RationalOctonion[] u = new RationalOctonion[8]; for (int i = 0; i < 8; i++) u[i] = Session70ExceptionalAlgebra.octUnit(i);
        for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) { RationalOctonion p = u[i].multiply(u[j]);
            for (int r = 0; r < 8; r++) { Rational[] row = new Rational[64]; Arrays.fill(row, Rational.ZERO);
                // (D p)_r - sum_k D_ki (u_k u_j)_r - sum_k D_kj (u_i u_k)_r = 0 with D_{ab} = row index a*8+b (D u_b = sum_a D_ab u_a)
                for (int a = 0; a < 8; a++) { Rational pa = p.coordinate(a); if (pa.signum() != 0) row[r * 8 + a] = row[r * 8 + a].add(pa); }
                for (int k = 0; k < 8; k++) { Rational c1 = u[k].multiply(u[j]).coordinate(r); if (c1.signum() != 0) row[k * 8 + i] = row[k * 8 + i].subtract(c1); Rational c2 = u[i].multiply(u[k]).coordinate(r); if (c2.signum() != 0) row[k * 8 + j] = row[k * 8 + j].subtract(c2); }
                rows.add(row); } }
        List<Rational[][]> out = new ArrayList<>(); for (Rational[] s : RationalEchelon.nullspace(rows, 64)) { Rational[][] m = new Rational[8][8]; for (int a = 0; a < 8; a++) for (int b = 0; b < 8; b++) m[a][b] = s[a * 8 + b]; out.add(m); }
        return out;
    }
    /**
     * T3219-T3224 ({@code ejp-cfs-isotropy-71}). Input [0]. Rows:
     * <pre>
     * 3219: [dim Der(O) = g2, dim stabiliser of the imaginary unit e1, orbit tangent dim at e1, flag(stabiliser semisimple of dim 8 and rank 2)]
     * 3220: [flag(the g2-stabiliser of e1, acting diagonally on both bi-Cayley slots (complexified), lies in the colour su(3) of g''), flag(spans it), dim colour su(3)]
     * 3221: [dim f4 = Der(h3(O)), dim stabiliser of E00, orbit dim, dim stabiliser of the frame (E00, E11, E22)]
     * 3222: [#ordered pairs of frame idempotents whose T-value changes when an automorphism (cyclic frame permutation) is applied at one point only, out of 6]
     * </pre>
     */
    public static RationalMatrix cfsIsotropy(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]"); Session69Certificates.Table t = new Session69Certificates.Table();
        List<Rational[][]> g = g2(); List<RationalComplex[][]> gc = new ArrayList<>(); for (Rational[][] m : g) gc.add(Qi.fromRational(m));
        RationalComplex[] e1 = Qi.unit(8, 1); List<RationalComplex[][]> stab = vectorStabiliser(gc, e1); Alg as = new Alg(stab);
        t.row(3219, g.size(), stab.size(), orbitTangent(gc, e1), stab.size() == 8 && as.centre().isEmpty() && as.genericRank() == 2);
        List<RationalComplex[][]> su3 = Session70ExceptionalAlgebra.sm().su3; List<RationalComplex[][]> diag = new ArrayList<>();
        for (RationalComplex[][] d : stab) { RationalComplex[][] m = Qi.zero(16, 16); for (int a = 0; a < 8; a++) for (int b = 0; b < 8; b++) { m[a][b] = d[a][b]; m[8 + a][8 + b] = d[a][b]; } diag.add(m); }
        int cap = intersectionDim(diag, su3);
        t.row(3220, cap == diag.size(), sameSpan(diag, su3), su3.size());
        List<RationalComplex[][]> Lm = new ArrayList<>(); for (int a = 0; a < 27; a++) Lm.add(Session71StructuralChain.realLeft(a));
        RationalEchelon de = new RationalEchelon(2 * 27 * 27); List<RationalComplex[][]> f4 = new ArrayList<>();
        for (int a = 0; a < 27; a++) for (int b = a + 1; b < 27; b++) { RationalComplex[][] x = Qi.commutator(Lm.get(a), Lm.get(b)); if (de.add(flat(x))) f4.add(x); }
        RationalComplex[] E0 = Session71StructuralChain.albertVector(1); List<RationalComplex[][]> s0 = vectorStabiliser(f4, E0);
        List<RationalComplex[][]> fr = vectorStabiliser(vectorStabiliser(s0, Session71StructuralChain.albertVector(0, 1)), Session71StructuralChain.albertVector(0, 0, 1));
        t.row(3221, f4.size(), s0.size(), orbitTangent(f4, E0), fr.size());
        Rational[][] S = Session70ExceptionalAlgebra.albertPermutation(new int[]{1, 2, 0}); int changed = 0;
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { if (i == j) continue; Rational[] ei = Session70CausalEJP.E(i), ej = Session70CausalEJP.E(j); Rational before = Session70ExceptionalAlgebra.tform(ei, ej), after = Session70ExceptionalAlgebra.tform(Session70CausalEJP.apply(S, ei), ej); if (!before.equals(after)) changed++; }
        t.row(3222, changed);
        return t.matrix();
    }
}
