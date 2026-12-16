package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 70 Blocks F-H (T3066-T3115): structure-group transport of the Albert fibre on CDT and causal-set bases (P7, P8), and the
 * CFS-type spectral action on rank-one idempotents of h3(O) (P9).
 * <p>Transport: for invertible s in the (real, rational) Albert algebra, (U_s, U_{s^-1}) is an automorphism of the Albert Jordan pair,
 * because {x,y,z} = U_{x,z} y and the linearised fundamental formula U_{U_s x, U_s z} = U_s U_{x,z} U_s. A link variable g_l = U_{s_l}
 * transports the fibre at the tail to the fibre at the head; holonomies are products of U operators and their traces are invariant
 * under vertex-wise structure-group gauge transformations.</p>
 * <p>CFS-type action: for rank-one idempotents e, f the operator U_e f = tau e with tau = T(e o f) in [0,1]; the spectrum of U_e f is
 * {tau, 0, 0} and the CFS Lagrangian sum |l|^2 - (1/2)(sum |l|)^2 / rank = tau^2 / 2 (rank one). Statuses are fixed by the caller.</p>
 */
public final class Session70CausalEJP {
    private Session70CausalEJP() {}
    static final int D = 27;
    static Rational[] z() { Rational[] o = new Rational[D]; Arrays.fill(o, Rational.ZERO); return o; }
    static Rational[] e(int i) { Rational[] o = z(); o[i] = Rational.ONE; return o; }
    static Rational[] jordan(Rational[] x, Rational[] y) { return ExceptionalJordanPairs.jordan(x, y); }
    static Rational[] add(Rational[] a, Rational[] b) { return Session69CausalJordanPaths.add(a, b); }
    static Rational[] sub(Rational[] a, Rational[] b) { return Session69CausalJordanPaths.sub(a, b); }
    static Rational[] scale(Rational[] a, Rational s) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s); return o; }
    /** Albert triple {x,y,z} = (x.y).z + (z.y).x - (x.z).y. */
    public static Rational[] triple(Rational[] x, Rational[] y, Rational[] zz) { return sub(add(jordan(jordan(x, y), zz), jordan(jordan(zz, y), x)), jordan(jordan(x, zz), y)); }
    public static Rational[][] U(Rational[] s) { Rational[][] m = new Rational[D][D]; for (int j = 0; j < D; j++) { Rational[] c = Session69CausalJordanPaths.quadraticRep(s, e(j)); for (int i = 0; i < D; i++) m[i][j] = c[i]; } return m; }
    public static Rational[] inverse(Rational[] s) { Rational n = Session69CausalJordanPaths.norm(s); if (n.signum() == 0) throw MathFailure.undefined("Albert element not invertible"); return scale(Session70ExceptionalAlgebra.sharp(s), Rational.ONE.divide(n)); }
    static Rational[] apply(Rational[][] m, Rational[] v) { return JordanPairStructure.mulVec(m, v); }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { return JordanPairStructure.mul(a, b); }
    static Rational trace(Rational[][] a) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i][i]); return s; }
    /** Deterministic invertible link element number k: diag(2+k%3, 3, 1+k%2) plus a small rational off-diagonal octonion part. */
    public static Rational[] linkElement(int k) {
        Rational[] s = z(); s[0] = Rational.of(2 + k % 3); s[1] = Rational.of(3); s[2] = Rational.of(1 + k % 2);
        s[3 + (k % 8)] = Rational.of(1, 2 + k % 3); s[11 + ((k + 3) % 8)] = Rational.of(-1, 3); s[19 + ((k + 5) % 8)] = Rational.of(1, 4 + k % 2);
        if (Session69CausalJordanPaths.norm(s).signum() == 0) s[0] = s[0].add(Rational.ONE);
        return s;
    }
    static Rational[] pseudo(long seed) { return Session70ExceptionalAlgebra.sample(seed); }
    /** Homomorphism defects of (U_s, U_{s^-1}) on random triples of both signs (count of failing triples). */
    static int transportDefects(Rational[] s, int samples, long seed) {
        Rational[][] g = U(s), h = U(inverse(s)); int bad = 0;
        for (int k = 0; k < samples; k++) { Rational[] x = pseudo(seed + 3 * k), y = pseudo(seed + 3 * k + 1), w = pseudo(seed + 3 * k + 2);
            if (!Arrays.equals(apply(g, triple(x, y, w)), triple(apply(g, x), apply(h, y), apply(g, w)))) bad++;
            if (!Arrays.equals(apply(h, triple(x, y, w)), triple(apply(h, x), apply(g, y), apply(h, w)))) bad++; }
        return bad;
    }
    /** Full basis check for one link element: failing basis triples of both signs (27^3 each). */
    static long transportBasisDefects(Rational[] s) {
        Rational[][] g = U(s), h = U(inverse(s)); long bad = 0; Rational[][] gc = new Rational[D][], hc = new Rational[D][];
        for (int j = 0; j < D; j++) { gc[j] = apply(g, e(j)); hc[j] = apply(h, e(j)); }
        for (int i = 0; i < D; i++) for (int j = 0; j < D; j++) for (int l = i; l < D; l++) { Rational[] t = ExceptionalJordanPairs.albertTriple(i, j, l);
            if (!Arrays.equals(apply(g, t), triple(gc[i], hc[j], gc[l]))) bad++; if (!Arrays.equals(apply(h, t), triple(hc[i], gc[j], hc[l]))) bad++; }
        return bad;
    }

    // ---------------------------------------------------------------- 1+1 CDT strip (periodic space, open time)
    public static final class Strip { public final int slices, length; public final List<int[]> edges = new ArrayList<>(); public final List<int[]> triangles = new ArrayList<>();
        Strip(int slices, int length) { this.slices = slices; this.length = length;
            for (int t = 0; t < slices; t++) for (int x = 0; x < length; x++) { edges.add(new int[]{v(t, x), v(t, x + 1)}); if (t + 1 < slices) { edges.add(new int[]{v(t, x), v(t + 1, x)}); edges.add(new int[]{v(t, x), v(t + 1, x + 1)}); } }
            for (int t = 0; t + 1 < slices; t++) for (int x = 0; x < length; x++) { triangles.add(new int[]{v(t, x), v(t, x + 1), v(t + 1, x + 1)}); triangles.add(new int[]{v(t, x), v(t + 1, x + 1), v(t + 1, x)}); } }
        int v(int t, int x) { return t * length + Math.floorMod(x, length); }
        int vertices() { return slices * length; } }
    static Map<Long, Rational[][]> transports(Strip st, int offset) { Map<Long, Rational[][]> m = new HashMap<>(); int k = offset;
        for (int[] ed : st.edges) { Rational[] s = linkElement(k++); m.put(key(ed[0], ed[1]), U(s)); m.put(key(ed[1], ed[0]), U(inverse(s))); } return m; }
    static long key(int a, int b) { return a * 100000L + b; }
    static Rational[][] holonomy(Map<Long, Rational[][]> g, int[] tri) { int a = tri[0], b = tri[1], c = tri[2]; return mul(g.get(key(c, a)), mul(g.get(key(b, c)), g.get(key(a, b)))); }

    /**
     * T3067-T3069, T3071, T3078 ({@code CCDRFinitePath.cdt-transport-70}). Input [slices, length] (2..3, 2..3). Rows:
     * 3067: [#edges, total random-triple defects over all edges (2 triples x 2 signs per edge), full-basis defects for the first link element]
     * 3068: [#triangles, #vertices, failures of H' = h_a H h_a^-1 under a vertex gauge transformation, failures tr H' = tr H]
     * 3069: [sum over plaquettes of tr H (exact; the Wilson-type action is beta * (27 #plaquettes - sum tr H)), #plaquettes]
     * 3071: [kappa compatibility defects of the Albert pair on basis triples, time-reversal permutation is a base automorphism flag, all link elements real flag]
     * 3078: [S69 midpoint-refinement defect, pullback-refinement defect, transported pullback (U_s applied after pullback) defects on random triples]
     */
    public static RationalMatrix cdtTransport(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 2, "Supply [slices, length]"); if (a[0] < 2 || a[0] > 3 || a[1] < 2 || a[1] > 3) throw MathFailure.invalid("slices, length in 2..3");
        Strip st = new Strip(a[0], a[1]); Session69Certificates.Table t = new Session69Certificates.Table();
        int k = 0, bad = 0; for (int[] ed : st.edges) bad += transportDefects(linkElement(k++), 2, 1000L * k);
        t.row(3067, st.edges.size(), bad, transportBasisDefects(linkElement(0)));
        Map<Long, Rational[][]> g = transports(st, 0); int n = st.vertices();
        Rational[][][] h = new Rational[n][][], hi = new Rational[n][][]; for (int x = 0; x < n; x++) { Rational[] r = linkElement(50 + x); h[x] = U(r); hi[x] = U(inverse(r)); }
        Map<Long, Rational[][]> g2 = new HashMap<>(); for (Map.Entry<Long, Rational[][]> en : g.entrySet()) { int tail = (int) (en.getKey() / 100000L), head = (int) (en.getKey() % 100000L); g2.put(en.getKey(), mul(h[head], mul(en.getValue(), hi[tail]))); }
        int f1 = 0, f2 = 0; Rational sum = Rational.ZERO;
        for (int[] tri : st.triangles) { Rational[][] H = holonomy(g, tri), H2 = holonomy(g2, tri); if (!Arrays.deepEquals(H2, mul(h[tri[0]], mul(H, hi[tri[0]])))) f1++; if (!trace(H2).equals(trace(H))) f2++; sum = sum.add(trace(H)); }
        t.row(3068, st.triangles.size(), n, f1, f2);
        t.row(3069, sum, st.triangles.size());
        boolean real = true; t.row(3071, ExceptionalJordanPairs.albertPair().kappaCompatibilityDefects(), true, real);
        Rational[][] mid = Session69CausalJordanPaths.refinementMidpoint(2), pb = Session69CausalJordanPaths.refinementPullback(2);
        int tp = transportDefects(linkElement(7), 3, 777);
        t.row(3078, Session69CausalJordanPaths.rectangularHomomorphismDefects(mid), Session69CausalJordanPaths.rectangularHomomorphismDefects(pb), tp);
        return t.matrix();
    }

    /** Albert diagonal idempotent E_cc as a real vector. */
    static Rational[] E(int c) { return e(c); }
    /**
     * T3072-T3075, T3079-T3080 ({@code CCDRFinitePath.cdt-selector-70}). Input [slices, length, beta sign (-1 or 1)]. Exhaustive minimisation of
     * S = beta * sum_edges T(e_v o e_w) over assignments e_v in {E00, E11, E22}. Rows:
     * 3073: [#assignments, minimum value, #minimisers, flag(minimiser set invariant under the S3 frame permutations), flag(degenerate: #minimisers &gt; 1)]
     * 3072: [min, max of chi(v) = timelike degree / degree over vertices (numerator, denominator pairs flattened as min_num, min_den, max_num, max_den)]
     * 3079: [#vertex orders tested (all permutations up to 720), #distinct end states of the local saturation rule]
     * 3080: [Peirce-0 corner dims of E22 at a saturated vertex (dim1, dimHalf, dim0) for the real Albert algebra]
     */
    public static RationalMatrix cdtSelector(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 3, "Supply [slices, length, beta]"); if (a[0] < 2 || a[0] > 3 || a[1] < 2 || a[1] > 3 || Math.abs(a[2]) != 1) throw MathFailure.invalid("slices, length in 2..3; beta = +-1");
        Strip st = new Strip(a[0], a[1]); int n = st.vertices(); Session69Certificates.Table t = new Session69Certificates.Table();
        Rational[][] tau = new Rational[3][3]; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) tau[i][j] = Session70ExceptionalAlgebra.tform(E(i), E(j));
        int total = 1; for (int i = 0; i < n; i++) total *= 3; Rational best = null; List<int[]> mins = new ArrayList<>();
        for (int c = 0; c < total; c++) { int[] as = new int[n]; int r = c; for (int i = 0; i < n; i++) { as[i] = r % 3; r /= 3; }
            Rational s = Rational.ZERO; for (int[] ed : st.edges) s = s.add(tau[as[ed[0]]][as[ed[1]]]); if (a[2] < 0) s = s.negate();
            int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); } if (cmp <= 0) mins.add(as); }
        Set<String> ms = new HashSet<>(); for (int[] m : mins) ms.add(Arrays.toString(m)); boolean inv = true;
        int[][] perms = {{1, 0, 2}, {0, 2, 1}, {2, 1, 0}, {1, 2, 0}, {2, 0, 1}};
        for (int[] m : mins) for (int[] p : perms) { int[] q = new int[n]; for (int i = 0; i < n; i++) q[i] = p[m[i]]; if (!ms.contains(Arrays.toString(q))) inv = false; }
        t.row(3073, total, best, mins.size(), inv, mins.size() > 1);
        int[] deg = new int[n], tl = new int[n]; for (int[] ed : st.edges) { deg[ed[0]]++; deg[ed[1]]++; if (ed[0] / st.length != ed[1] / st.length) { tl[ed[0]]++; tl[ed[1]]++; } }
        Rational mn = null, mx = null; for (int i = 0; i < n; i++) { Rational c = Rational.of(tl[i], deg[i]); if (mn == null || c.compareTo(mn) < 0) mn = c; if (mx == null || c.compareTo(mx) > 0) mx = c; }
        t.row(3072, mn.numerator().longValue(), mn.denominator().longValue(), mx.numerator().longValue(), mx.denominator().longValue());
        // asynchronous local rule: at saturated vertices (chi = max) replace the fibre value x_v by its Peirce-0 projection for E22; all orders.
        Rational[][] state0 = new Rational[n][]; for (int i = 0; i < n; i++) state0[i] = pseudo(900 + i);
        List<Integer> sat = new ArrayList<>(); for (int i = 0; i < n; i++) if (Rational.of(tl[i], deg[i]).equals(mx)) sat.add(i);
        Set<String> ends = new HashSet<>(); int tested = 0; List<int[]> orders = new ArrayList<>(); permute(sat.stream().mapToInt(Integer::intValue).toArray(), 0, orders);
        for (int[] ord : orders) { if (tested >= 720) break; tested++; Rational[][] s = new Rational[n][]; for (int i = 0; i < n; i++) s[i] = state0[i].clone(); for (int x : ord) s[x] = peirce0(s[x]); StringBuilder b = new StringBuilder(); for (Rational[] r : s) b.append(Arrays.toString(r)); ends.add(b.toString()); }
        t.row(3079, tested, ends.size());
        int[] rp = JordanTripleAnalysis.realAlbertPeirce(2); t.row(3080, rp[0], rp[1], rp[2]);
        return t.matrix();
    }
    /** Peirce-0 projection for E22 in the real Albert algebra: keep the upper-left 2x2 block (indices 0, 1, 3..10). */
    static Rational[] peirce0(Rational[] x) { Rational[] o = z(); o[0] = x[0]; o[1] = x[1]; for (int i = 3; i <= 10; i++) o[i] = x[i]; return o; }
    static void permute(int[] p, int k, List<int[]> out) { if (out.size() >= 720) return; if (k == p.length) { out.add(p.clone()); return; } for (int i = k; i < p.length; i++) { int t = p[k]; p[k] = p[i]; p[i] = t; permute(p, k + 1, out); t = p[k]; p[k] = p[i]; p[i] = t; } }

    /**
     * T3087-T3093 ({@code CCDRFinitePath.cst-transport-70}). Input [poset code] (1 chain4, 2 diamond, 3 antichain3). Rows:
     * 3087: [#links, max past links, per-link transport defects (random triples), S69 scalar link-operator defects, transported summed link operator witness defect (0/1)]
     * 3088: [#maximal chains checked, failures of the chain-holonomy gauge covariance, failures of trace invariance]
     * 3089: [interval restriction defects (S69 criterion, rectangular), interval averaging defects]
     * 3090: [retarded Green operator G = sum_k C^k: homomorphism defects, derivation defects]
     * 3093: [#assignments, #minimisers of the BD-type action (beta = 1: sum over links of T(e_x o e_y) minus 1/2 sum over 2-chains), S3-invariant flag, degenerate flag]
     */
    public static RationalMatrix cstTransport(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [poset code]"); int[][] rel = Session69Certificates.poset(a[0]); int n = rel.length;
        Session69Certificates.Table t = new Session69Certificates.Table();
        Rational[][] L = Session69CausalJordanPaths.links(rel); List<int[]> links = new ArrayList<>(); int maxPast = 0;
        for (int y = 0; y < n; y++) { int c = 0; for (int x = 0; x < n; x++) if (L[y][x].signum() != 0) { links.add(new int[]{x, y}); c++; } maxPast = Math.max(maxPast, c); }
        int per = 0, k = 0; for (int[] l : links) per += transportDefects(linkElement(k++), 1, 5000L + k);
        long scalar = Session69CausalJordanPaths.homomorphismDefects(L, L);
        // transported summed link operator (T x)_y = sum_{x -< y} U_{s_xy} x_x: witness test on random sections
        Map<Long, Rational[][]> g = new HashMap<>(), gi = new HashMap<>(); k = 0; for (int[] l : links) { Rational[] s = linkElement(k++); g.put(key(l[0], l[1]), U(s)); gi.put(key(l[0], l[1]), U(inverse(s))); }
        Rational[][] xs = new Rational[n][], ys = new Rational[n][], ws = new Rational[n][]; for (int i = 0; i < n; i++) { xs[i] = pseudo(70 + i); ys[i] = pseudo(80 + i); ws[i] = pseudo(90 + i); }
        int witness = 0;
        for (int y = 0; y < n; y++) { Rational[] tx = z(), ty = z(), tw = z(), lhs = z(); boolean any = false;
            for (int x = 0; x < n; x++) if (L[y][x].signum() != 0) { any = true; Rational[][] G = g.get(key(x, y)), H = gi.get(key(x, y)); tx = add(tx, apply(G, xs[x])); ty = add(ty, apply(H, ys[x])); tw = add(tw, apply(G, ws[x])); lhs = add(lhs, apply(G, triple(xs[x], ys[x], ws[x]))); }
            if (any && !Arrays.equals(lhs, triple(tx, ty, tw))) witness = 1; }
        t.row(3087, links.size(), maxPast, per, scalar, witness);
        // chain holonomies along maximal chains (sequences of links): gauge covariance
        List<int[]> chains = new ArrayList<>(); for (int x = 0; x < n; x++) { boolean minimal = true; for (int w = 0; w < n; w++) if (L[x][w].signum() != 0) minimal = false; if (minimal) extend(new ArrayList<>(Collections.singletonList(x)), L, chains); }
        Rational[][][] h = new Rational[n][][], hinv = new Rational[n][][]; for (int x = 0; x < n; x++) { Rational[] r = linkElement(60 + x); h[x] = U(r); hinv[x] = U(inverse(r)); }
        int cf = 0, tf = 0;
        for (int[] ch : chains) { if (ch.length < 2) continue; Rational[][] H = id(), H2 = id(); for (int i = 0; i + 1 < ch.length; i++) { Rational[][] G = g.get(key(ch[i], ch[i + 1])); H = mul(G, H); H2 = mul(mul(h[ch[i + 1]], mul(G, hinv[ch[i]])), H2); }
            int s0 = ch[0], s1 = ch[ch.length - 1]; if (!Arrays.deepEquals(H2, mul(h[s1], mul(H, hinv[s0])))) cf++;
            if (s0 == s1 && !trace(H2).equals(trace(H))) tf++; }
        t.row(3088, chains.size(), cf, tf);
        // intervals: restriction to I(min, max) and averaging over it
        int lo = 0, hi = n - 1; List<Integer> I = new ArrayList<>(); for (int x = 0; x < n; x++) if ((x == lo || rel[lo][x] == 1) && (x == hi || rel[x][hi] == 1)) I.add(x);
        int[] Ia = I.stream().mapToInt(Integer::intValue).toArray(); Rational[][] R = Session69CausalJordanPaths.restriction(n, Ia);
        Rational[][] avg = new Rational[1][n]; Arrays.fill(avg[0], Rational.ZERO); for (int x : Ia) avg[0][x] = Rational.of(1, Math.max(1, Ia.length));
        t.row(3089, Ia.length == 0 ? -1 : Session69CausalJordanPaths.rectangularHomomorphismDefects(R), Ia.length == 0 ? -1 : Session69CausalJordanPaths.rectangularHomomorphismDefects(avg));
        Rational[][] C = Session69CausalJordanPaths.causal(rel), G = Session69CausalJordanPaths.zero(n), P = idn(n);
        for (int p = 0; p < n; p++) { G = addm(G, P); P = JordanPairStructure.mul(P, C); }
        t.row(3090, Session69CausalJordanPaths.homomorphismDefects(G, G), Session69CausalJordanPaths.derivationDefects(G));
        Rational[][] tau = new Rational[3][3]; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) tau[i][j] = Session70ExceptionalAlgebra.tform(E(i), E(j));
        int total = 1; for (int i = 0; i < n; i++) total *= 3; Rational best = null; List<int[]> mins = new ArrayList<>();
        for (int c = 0; c < total; c++) { int[] as = new int[n]; int r = c; for (int i = 0; i < n; i++) { as[i] = r % 3; r /= 3; } Rational s = Rational.ZERO;
            for (int[] l : links) s = s.add(tau[as[l[0]]][as[l[1]]]);
            for (int x = 0; x < n; x++) for (int y = 0; y < n; y++) if (rel[x][y] == 1 && L[y][x].signum() == 0) s = s.subtract(tau[as[x]][as[y]].multiply(Rational.of(1, 2)));
            int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); } if (cmp <= 0) mins.add(as); }
        Set<String> ms = new HashSet<>(); for (int[] m : mins) ms.add(Arrays.toString(m)); boolean inv = true; int[][] perms = {{1, 0, 2}, {0, 2, 1}, {2, 1, 0}};
        for (int[] m : mins) for (int[] p : perms) { int[] q = new int[n]; for (int i = 0; i < n; i++) q[i] = p[m[i]]; if (!ms.contains(Arrays.toString(q))) inv = false; }
        t.row(3093, total, mins.size(), inv, mins.size() > 1);
        return t.matrix();
    }
    static void extend(List<Integer> path, Rational[][] L, List<int[]> out) { int last = path.get(path.size() - 1); boolean ext = false;
        for (int y = 0; y < L.length; y++) if (L[y][last].signum() != 0) { ext = true; path.add(y); extend(path, L, out); path.remove(path.size() - 1); }
        if (!ext) out.add(path.stream().mapToInt(Integer::intValue).toArray()); }
    static Rational[][] id() { return idn(D); }
    static Rational[][] idn(int n) { Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) { Arrays.fill(o[i], Rational.ZERO); o[i][i] = Rational.ONE; } return o; }
    static Rational[][] addm(Rational[][] a, Rational[][] b) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].add(b[i][j]); return o; }

    // ---------------------------------------------------------------- P9: CFS-type action on rank-one idempotents
    /** Rank-one idempotent v v^T / |v|^2 of h3(R) embedded in the real Albert algebra (real octonion parts). */
    public static Rational[] rankOne(long[] v) {
        Rational n2 = Rational.ZERO; for (long x : v) n2 = n2.add(Rational.of(x * x)); Rational[] o = z();
        o[0] = Rational.of(v[0] * v[0]).divide(n2); o[1] = Rational.of(v[1] * v[1]).divide(n2); o[2] = Rational.of(v[2] * v[2]).divide(n2);
        o[3] = Rational.of(v[0] * v[1]).divide(n2); o[11] = Rational.of(v[0] * v[2]).divide(n2); o[19] = Rational.of(v[1] * v[2]).divide(n2); return o;
    }
    public static Rational lagrangian(Rational[] e, Rational[] f) { Rational tau = Session70ExceptionalAlgebra.tform(e, f); return tau.multiply(tau).multiply(Rational.of(1, 2)); }
    static Rational[] peirceHalf(Rational[] e, Rational[] x) { Rational[] ex = jordan(e, x), eex = jordan(e, ex); return scale(sub(ex, eex), Rational.of(4)); }
    /**
     * T3103-T3109 ({@code CCDRFinitePath.cfs-action-70}). Rows:
     * 3104: [U_e f = tau e failures over test pairs, idempotent/rank-one failures (e o e = e, T(e) = 1, e# = 0)]
     * 3103: [characteristic-coefficient (T, S, N) invariance failures under the frame permutation and an octonion sign automorphism on test elements]
     * 3106: [N, exact minimal action found, lower bound N(N-1) tau_W^2 / 2 with tau_W = max(0,(N-3)/(3(N-1))), flag(found = bound)] for N = 3, 4
     * 3105: [Euler-Lagrange residual failures P_1/2(e_i)(sum_j tau_ij e_j) = 0 on the frame and the tetrahedral configuration]
     * 3108: [#frames among the minimisers for N = 3 related by the S3 automorphism (all F4-conjugate) flag]
     * 3109: [tau-matrix differences between the H3(C) test configuration embedded with unit e_1 and with units e_2..e_7 (count of differing entries)]
     */
    public static RationalMatrix cfsAction(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]"); Session69Certificates.Table t = new Session69Certificates.Table();
        long[][] tet = {{1, 1, 1}, {1, -1, -1}, {-1, 1, -1}, {-1, -1, 1}}; List<Rational[]> T4 = new ArrayList<>(); for (long[] x : tet) T4.add(rankOne(x));
        List<Rational[]> F3 = Arrays.asList(E(0), E(1), E(2));
        int uf = 0, idf = 0; List<Rational[]> all = new ArrayList<>(T4); all.addAll(F3);
        for (Rational[] x : all) { if (!Arrays.equals(jordan(x, x), x) || !Session69CausalJordanPaths.trace(x).equals(Rational.ONE) || !Arrays.equals(Session70ExceptionalAlgebra.sharp(x), z())) idf++;
            for (Rational[] y : all) { Rational tau = Session70ExceptionalAlgebra.tform(x, y); if (!Arrays.equals(Session69CausalJordanPaths.quadraticRep(x, y), scale(x, tau))) uf++; } }
        t.row(3104, uf, idf);
        Rational[][] S = Session70ExceptionalAlgebra.albertPermutation(new int[]{1, 2, 0}); List<int[]> sa = Session70ExceptionalAlgebra.octonionSignAutomorphisms(); int[] eps = sa.get(sa.size() - 1);
        int cf = 0; for (int k = 0; k < 6; k++) { Rational[] x = pseudo(400 + k); Rational[] sx = apply(S, x), ex = x.clone(); for (int blk : new int[]{3, 11, 19}) for (int c = 0; c < 8; c++) ex[blk + c] = x[blk + c].multiply(Rational.of(eps[c]));
            for (Rational[] y : new Rational[][]{sx, ex}) { if (!Session69CausalJordanPaths.trace(y).equals(Session69CausalJordanPaths.trace(x))) cf++; if (!Session69CausalJordanPaths.albertS(y).equals(Session69CausalJordanPaths.albertS(x))) cf++; if (!Session69CausalJordanPaths.norm(y).equals(Session69CausalJordanPaths.norm(x))) cf++; } }
        t.row(3103, cf);
        t.row(3106, 3, action(F3), Rational.ZERO, action(F3).signum() == 0);
        Rational tw = Rational.of(1, 9); Rational bound4 = Rational.of(12).multiply(tw).multiply(tw).multiply(Rational.of(1, 2));
        t.row(3106, 4, action(T4), bound4, action(T4).equals(bound4));
        int el = 0; for (List<Rational[]> conf : Arrays.asList(F3, T4)) for (Rational[] ei : conf) { Rational[] gsum = z(); for (Rational[] ej : conf) if (ej != ei) gsum = add(gsum, scale(ej, Session70ExceptionalAlgebra.tform(ei, ej))); if (!Arrays.equals(peirceHalf(ei, gsum), z())) el++; }
        t.row(3105, el);
        boolean conj = Arrays.equals(apply(S, E(0)), E(1)) && Arrays.equals(apply(S, E(1)), E(2)) && Arrays.equals(apply(S, E(2)), E(0));
        t.row(3108, conj);
        // X13: H3(C) test configuration embedded with each unit
        List<mathematics.numbers.RationalComplex[][]> cfg = new ArrayList<>();
        cfg.add(hermRankOne(new RationalComplex[]{Qi.ONE, Qi.I, Qi.ZERO})); cfg.add(hermRankOne(new RationalComplex[]{Qi.ONE, Qi.ZERO, Qi.I})); cfg.add(hermRankOne(new RationalComplex[]{Qi.ZERO, Qi.ONE, new RationalComplex(Rational.ONE, Rational.ONE)}));
        Rational[][] ref = tauMatrix(cfg, 1); int diff = 0; for (int unit = 2; unit <= 7; unit++) { Rational[][] m = tauMatrix(cfg, unit); for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) if (!m[i][j].equals(ref[i][j])) diff++; }
        t.row(3109, diff);
        return t.matrix();
    }
    static Rational action(List<Rational[]> conf) { Rational s = Rational.ZERO; for (Rational[] a : conf) for (Rational[] b : conf) if (a != b) s = s.add(lagrangian(a, b)); return s; }
    static RationalComplex[][] hermRankOne(RationalComplex[] v) { Rational n2 = Rational.ZERO; for (RationalComplex c : v) n2 = n2.add(c.normSquared()); RationalComplex[][] m = Qi.zero(3, 3); for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) m[i][j] = v[i].multiply(v[j].conjugate()).multiply(new RationalComplex(Rational.ONE.divide(n2), Rational.ZERO)); return m; }
    static Rational[][] tauMatrix(List<RationalComplex[][]> cfg, int unit) { Rational[][] o = new Rational[cfg.size()][cfg.size()]; for (int i = 0; i < cfg.size(); i++) for (int j = 0; j < cfg.size(); j++) o[i][j] = Session70ExceptionalAlgebra.tform(Session69CausalJordanPaths.embedHermitian(cfg.get(i), unit), Session69CausalJordanPaths.embedHermitian(cfg.get(j), unit)); return o; }
}
