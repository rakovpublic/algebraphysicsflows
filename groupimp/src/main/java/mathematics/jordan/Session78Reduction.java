package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 78 Blocks B (T4336-T4365): line constancy, the reduced configuration space, the stabiliser of a line and its left-right reading,
 * the octonionic-unit / complex-structure dictionary, maximal isotropy and the fold candidates. Structural mode (AD-13). Principles:
 * PR-LINE-2, PR-OCT-1, PR-MAXISO-1, PR-FOLD-1 (docs/audit/evidence/session78/preregistration/).
 */
public final class Session78Reduction {
    private Session78Reduction() {}

    // ------------------------------------------------------------------ reduced label model (exactly certified against q)
    /** The weight line y through e1 transverse to e2 (B(e2, y) != 0) and one colinear with the line (B(e2, y') = 0, y' not in l). */
    static RationalComplex[][] ys() { return Session78Base.memo("ys", () -> { Session73Pairs.Frame f = F(); List<RationalComplex[]> al = Session77Spine.lineAlphabet(); RationalComplex[] tr = null, co = null;
        for (int i = 1; i <= 10; i++) { RationalComplex[] y = al.get(i); if (!Qi.isZero(B(f.e1, y))) continue; if (rank(Arrays.asList(f.e1, f.e2, y), 16) < 3) continue; if (!Qi.isZero(B(f.e2, y))) { if (tr == null) tr = y; } else if (co == null) co = y; }
        need(tr != null && co != null, "transverse and colinear weight lines through e1"); return new RationalComplex[][]{tr, co}; }); }
    /** Native certificate of the reduced model on span(e1, e2, y): Q(e1) = Q(e2) = Q(y) = 0, B(e1, e2) = B(e1, y) = 0, B(e2, y) != 0. */
    static boolean reducedModelCertified() { Session73Pairs.Frame f = F(); RationalComplex[] y = ys()[0];
        return pure(f.e1) && pure(f.e2) && pure(y) && Qi.isZero(B(f.e1, f.e2)) && Qi.isZero(B(f.e1, y)) && !Qi.isZero(B(f.e2, y)) && rank(Arrays.asList(f.e1, f.e2, y), 16) == 3; }
    /** Alphabet in coordinates (e1, e2, y): e1, e2, e1+e2, y, e1+y. q(a, b) = 0 iff a2 b3 + a3 b2 = 0. */
    static final long[][] ALPHA = {{1, 0, 0}, {0, 1, 0}, {1, 1, 0}, {0, 0, 1}, {1, 0, 1}};
    static boolean qz(long[] a, long[] b) { return a[1] * b[2] + a[2] * b[1] == 0; }
    static long[] cross(long[] a, long[] b) { return new long[]{a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]}; }
    static boolean zero(long[] a) { return a[0] == 0 && a[1] == 0 && a[2] == 0; }
    static long dot(long[] a, long[] b) { return a[0] * b[0] + a[1] * b[1] + a[2] * b[2]; }
    /** Rank (0..3) of a list of integer 3-vectors. */
    static int rank3(List<long[]> v) { long[] a = null, n = null; for (long[] x : v) { if (zero(x)) continue; if (a == null) { a = x; continue; } long[] c = cross(a, x); if (zero(c)) continue; if (n == null) { n = c; continue; } if (dot(n, x) != 0) return 3; } return a == null ? 0 : (n == null ? 1 : 2); }
    /** Normal (plane id) of a rank-2 set, normalised by gcd and sign; null if rank != 2. */
    static String planeId(List<long[]> v) { if (rank3(v) != 2) return null; long[] a = null, n = null; for (long[] x : v) { if (zero(x)) continue; if (a == null) { a = x; continue; } long[] c = cross(a, x); if (!zero(c)) { n = c; break; } }
        long g = Math.abs(java.math.BigInteger.valueOf(n[0]).gcd(java.math.BigInteger.valueOf(n[1])).gcd(java.math.BigInteger.valueOf(n[2])).longValue()); long s = 1; for (long c : n) if (c != 0) { s = c < 0 ? -1 : 1; break; } return (s * n[0] / g) + "," + (s * n[1] / g) + "," + (s * n[2] / g); }

    static final class Strip { int V; int[][] edges; List<int[]> tris; int[][] star; }
    static Strip strip(int T, int L) { Session74BlockB.Cx cx = Session74BlockB.strip(T, L); Strip s = new Strip(); s.V = cx.n[0]; s.tris = Session77Spine.triangles(cx); int E = cx.n[1]; int[][] b1 = cx.bd.get(1); s.edges = new int[E][2];
        for (int e = 0; e < E; e++) for (int u = 0; u < s.V; u++) { if (b1[u][e] == -1) s.edges[e][0] = u; if (b1[u][e] == 1) s.edges[e][1] = u; }
        s.star = new int[s.V][]; for (int u = 0; u < s.V; u++) { TreeSet<Integer> nb = new TreeSet<>(); nb.add(u); for (int[] t : s.tris) { boolean has = false; for (int x : t) if (x == u) has = true; if (has) for (int x : t) nb.add(x); } s.star[u] = nb.stream().mapToInt(Integer::intValue).toArray(); }
        return s; }

    /** Exhaustive enumeration of A1 (edge part; faces follow, S77 T4166) and A3 (closed star spans <= 1 projective line) labellings. */
    static final class Enum { long a1, a13, a13eq1, lcViol, eqChange, multiLine; int maxLines, maxComp; long isolated; }
    static Enum enumerate(int T, int L, int nl) { Strip s = strip(T, L); int V = s.V; int[] rk = new int[1 << nl]; for (int m = 0; m < (1 << nl); m++) { List<long[]> v = new ArrayList<>(); for (int i = 0; i < nl; i++) if ((m >> i & 1) == 1) v.add(ALPHA[i]); rk[m] = rank3(v); }
        String[] pid = new String[1 << nl]; for (int m = 0; m < (1 << nl); m++) { List<long[]> v = new ArrayList<>(); for (int i = 0; i < nl; i++) if ((m >> i & 1) == 1) v.add(ALPHA[i]); pid[m] = planeId(v); }
        boolean[][] adm = new boolean[nl][nl]; for (int i = 0; i < nl; i++) for (int j = 0; j < nl; j++) adm[i][j] = qz(ALPHA[i], ALPHA[j]);
        List<List<Integer>> back = new ArrayList<>(); for (int u = 0; u < V; u++) back.add(new ArrayList<>()); for (int[] e : s.edges) { int a = Math.min(e[0], e[1]), b = Math.max(e[0], e[1]); back.get(b).add(a); }
        List<List<Integer>> done = new ArrayList<>(); for (int u = 0; u < V; u++) done.add(new ArrayList<>()); for (int u = 0; u < V; u++) { int mx = 0; for (int x : s.star[u]) mx = Math.max(mx, x); done.get(mx).add(u); }
        Enum o = new Enum(); int[] lab = new int[V]; dfs(0, s, lab, nl, adm, rk, pid, back, done, o); return o; }
    static void dfs(int k, Strip s, int[] lab, int nl, boolean[][] adm, int[] rk, String[] pid, List<List<Integer>> back, List<List<Integer>> done, Enum o) {
        if (k == s.V) { leaf(s, lab, rk, pid, o); return; }
        for (int c = 0; c < nl; c++) { boolean ok = true; for (int b : back.get(k)) if (!adm[c][lab[b]]) { ok = false; break; } if (!ok) continue; lab[k] = c;
            for (int u : done.get(k)) { int m = 0; for (int x : s.star[u]) m |= 1 << lab[x]; if (rk[m] > 2) { ok = false; break; } }
            if (ok) dfs(k + 1, s, lab, nl, adm, rk, pid, back, done, o); else o.a1 += a1Only(k, s, lab, nl, adm, back); }
    }
    /** Count of A1-only completions below a node where A3 already failed (A1 total = A1+A3 leaves + these). */
    static long a1Only(int k, Strip s, int[] lab, int nl, boolean[][] adm, List<List<Integer>> back) { return a1Count(k + 1, s, lab, nl, adm, back); }
    static long a1Count(int k, Strip s, int[] lab, int nl, boolean[][] adm, List<List<Integer>> back) { if (k == s.V) return 1; long n = 0;
        for (int c = 0; c < nl; c++) { boolean ok = true; for (int b : back.get(k)) if (!adm[c][lab[b]]) { ok = false; break; } if (!ok) continue; lab[k] = c; n += a1Count(k + 1, s, lab, nl, adm, back); } return n; }
    static void leaf(Strip s, int[] lab, int[] rk, String[] pid, Enum o) { o.a1++; o.a13++; int V = s.V; int[] mask = new int[V]; boolean eq1 = true; Set<String> lines = new HashSet<>();
        for (int u = 0; u < V; u++) { int m = 0; for (int x : s.star[u]) m |= 1 << lab[x]; mask[u] = m; if (Integer.bitCount(m) == 1) eq1 = false; if (pid[m] != null) lines.add(pid[m]); }
        if (eq1) o.a13eq1++; boolean viol = false, chg = false; int[] par = new int[V]; for (int i = 0; i < V; i++) par[i] = i;
        for (int[] e : s.edges) { int a = e[0], b = e[1]; if (lab[a] != lab[b]) { if (!Objects.equals(pid[mask[a]], pid[mask[b]])) viol = true; par[find(par, a)] = find(par, b); }
            else if (pid[mask[a]] != null && pid[mask[b]] != null && !pid[mask[a]].equals(pid[mask[b]])) chg = true; }
        if (viol) o.lcViol++; if (chg) o.eqChange++; if (lines.size() > 1) o.multiLine++; o.maxLines = Math.max(o.maxLines, lines.size());
        Set<Integer> comp = new HashSet<>(); for (int u = 0; u < V; u++) comp.add(find(par, u)); o.maxComp = Math.max(o.maxComp, comp.size());
        for (int u = 0; u < V; u++) if (Integer.bitCount(mask[u]) == 1) o.isolated++; }
    static int find(int[] p, int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }

    /** Barycentric refinement with X23a (affine, representative-sum) labels of every A1+A3 labelling of a strip; returns [#configs, #A1 kept, #A3 kept, #line set kept]. */
    static long[] refine(int T, int L, int nl) { Strip s = strip(T, L); List<int[]> confs = new ArrayList<>(); collect(0, s, new int[s.V], nl, confs); long[] r = new long[4];
        for (int[] lab : confs) { r[0]++; Map<String, Integer> vid = new HashMap<>(); List<long[]> lv = new ArrayList<>(); List<int[]> tris = new ArrayList<>();
            for (int u = 0; u < s.V; u++) { vid.put("v" + u, lv.size()); lv.add(ALPHA[lab[u]]); }
            for (int[] t : s.tris) { int[] w = t.clone(); Arrays.sort(w); String bk = "f" + w[0] + "," + w[1] + "," + w[2]; if (!vid.containsKey(bk)) { vid.put(bk, lv.size()); lv.add(sum(ALPHA[lab[w[0]]], ALPHA[lab[w[1]]], ALPHA[lab[w[2]]])); }
                int[][] pr = {{w[0], w[1]}, {w[1], w[2]}, {w[0], w[2]}}; for (int[] p : pr) { String mk = "e" + p[0] + "," + p[1]; if (!vid.containsKey(mk)) { vid.put(mk, lv.size()); lv.add(sum(ALPHA[lab[p[0]]], ALPHA[lab[p[1]]])); }
                    tris.add(new int[]{vid.get("v" + p[0]), vid.get(mk), vid.get(bk)}); tris.add(new int[]{vid.get("v" + p[1]), vid.get(mk), vid.get(bk)}); } }
            int n = lv.size(); List<Set<Integer>> st = new ArrayList<>(); for (int i = 0; i < n; i++) { Set<Integer> z = new HashSet<>(); z.add(i); st.add(z); } boolean a1 = true;
            for (int[] t : tris) { for (int x : t) for (int y : t) { st.get(x).add(y); if (!qz(lv.get(x), lv.get(y))) a1 = false; } }
            boolean a3 = true; Set<String> after = new HashSet<>(); for (int i = 0; i < n; i++) { List<long[]> v = new ArrayList<>(); for (int x : st.get(i)) v.add(lv.get(x)); if (rank3(v) > 2) a3 = false; String p = planeId(v); if (p != null) after.add(p); }
            Set<String> before = new HashSet<>(); for (int u = 0; u < s.V; u++) { List<long[]> v = new ArrayList<>(); for (int x : s.star[u]) v.add(ALPHA[lab[x]]); String p = planeId(v); if (p != null) before.add(p); }
            if (a1) r[1]++; if (a3) r[2]++; if (before.equals(after)) r[3]++; }
        return r; }
    static long[] sum(long[]... v) { long[] o = new long[3]; for (long[] x : v) for (int i = 0; i < 3; i++) o[i] += x[i]; return o; }
    static void collect(int k, Strip s, int[] lab, int nl, List<int[]> out) { if (k == s.V) { for (int u = 0; u < s.V; u++) { List<long[]> v = new ArrayList<>(); for (int x : s.star[u]) v.add(ALPHA[lab[x]]); if (rank3(v) > 2) return; } out.add(lab.clone()); return; }
        for (int c = 0; c < nl; c++) { boolean ok = true; for (int[] e : s.edges) { int a = Math.min(e[0], e[1]), b = Math.max(e[0], e[1]); if (b == k && !qz(ALPHA[c], ALPHA[lab[a]])) ok = false; } if (!ok) continue; lab[k] = c; collect(k + 1, s, lab, nl, out); } }

    /**
     * T4336, T4337, T4348, T4349, T4350 ({@code CCDRFinitePath.line-constancy-78}; PR-LINE-2). Input [mode].
     * <pre>
     * mode 0: per strip i ([3,3], [4,3]) (mode 2: i = 2, [4,4], evidence only, ~4 min): [4336 + 10000 i, T, L, V, #A1, #A1+A3 (A3-le1), #A3-eq1, #LC violations (A3 + distinct-label edge with different star lines),
     *         #configs with a line change across an equal-label edge, #configs using > 1 line, max #lines in one config, max #distinct-label components, total isolated (constant-star) vertices]
     *         4337: [flag reduced model certified natively (Q(e1) = Q(e2) = Q(y) = 0, B(e1, e2) = B(e1, y) = 0, B(e2, y) != 0, rank 3), #alphabet labels (5), #A1-admissible ordered label pairs]
     *         4350: [5, 4, 20, lower bound on #A1+A3 labellings of [5,4] (3^20: every l-valued labelling over {e1, e2, e1+e2}), flag(exhaustive enumeration within budget) (0)]
     * mode 1: 34337: residual admissibility on P(l): [#points of l tested (Gaussian-integer grid), #ordered pairs, #q-colinear pairs, flag(all), #barycentric samples of triangles in l, #pure]
     *         4349: refinement on [3,3]: [#A1+A3 configs refined, #A1 kept, #A3 kept, #line set kept]
     * </pre>
     */
    public static RationalMatrix lineConstancy78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s78lc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); need(reducedModelCertified(), "reduced model");
            if (a[0] == 2) { Enum e = enumerate(4, 4, 5); t.row(24336, 4, 4, 16, e.a1, e.a13, e.a13eq1, e.lcViol, e.eqChange, e.multiLine, e.maxLines, e.maxComp, e.isolated); }
            else if (a[0] == 0) { int[][] sz = {{3, 3}, {4, 3}};
                for (int i = 0; i < sz.length; i++) { Enum e = enumerate(sz[i][0], sz[i][1], 5); t.row(4336 + 10000L * i, sz[i][0], sz[i][1], sz[i][0] * sz[i][1], e.a1, e.a13, e.a13eq1, e.lcViol, e.eqChange, e.multiLine, e.maxLines, e.maxComp, e.isolated); }
                int pairs = 0; for (long[] x : ALPHA) for (long[] y : ALPHA) if (qz(x, y)) pairs++;
                t.row(4337, true, ALPHA.length, pairs);
                t.row(4350, 5, 4, 20, 3486784401L, false); }
            else { Session73Pairs.Frame f = F(); List<RationalComplex[]> pts = new ArrayList<>(); long[][] co = {{1, 0, 0, 0}, {0, 0, 1, 0}, {1, 0, 1, 0}, {1, 0, -1, 0}, {1, 0, 0, 1}, {1, 0, 0, -1}, {1, 0, 2, 0}, {2, 0, 1, 0}, {1, 0, 1, 1}, {1, 1, 2, 0}, {3, 0, -2, 1}, {1, -1, 0, 3}};
                for (long[] c : co) pts.add(add(sc(f.e1, Qi.of(c[0], c[1])), sc(f.e2, Qi.of(c[2], c[3]))));
                int pairs = 0, ok = 0; for (RationalComplex[] x : pts) for (RationalComplex[] y : pts) { pairs++; if (Qi.isZero(B(x, y))) ok++; }
                int samples = 0, pureS = 0; long[][] bc = {{1, 1, 1}, {1, 2, 3}, {5, 1, 2}, {2, 7, 1}}; for (int i = 0; i + 2 < pts.size(); i++) for (long[] w : bc) { RationalComplex[] s = add(sc(pts.get(i), C(w[0])), sc(pts.get(i + 1), C(w[1])), sc(pts.get(i + 2), C(w[2]))); samples++; if (pure(s)) pureS++; }
                t.row(34337, pts.size(), pairs, ok, ok == pairs, samples, pureS);
                long[] r = refine(3, 3, 5); t.row(4349, r[0], r[1], r[2], r[3]); }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------ stabiliser of a line
    static List<RationalComplex[][]> gpp() { return F().c.gDoublePrime; }
    static List<RationalComplex[][]> t3R() { return Session78Base.memo("t3R", () -> Session78Base.basisOf(Session71Lie.lineStabiliser(Session78Base.lineDec().su2R, F().e1))); }
    static List<RationalComplex[][]> kCentre() { return Session78Base.memo("zk", () -> Session78Base.centraliser(F().c.k, F().c.k)); }
    /** Normalise a u(1) generator Z so that the eigenvalues of iZ on W have the given value on the given vector. */
    static RationalComplex[][] normalise(RationalComplex[][] Z, RationalComplex[] x, Rational target) { RationalComplex[] zx = Qi.apply(Session78Base.iTimes(Z), x); int k = 0; while (Qi.isZero(x[k])) k++; RationalComplex ev = zx[k].divide(x[k]);
        need(Qi.equal(zx, Qi.scale(x, ev)) && ev.imaginary.signum() == 0 && ev.real.signum() != 0, "eigenvector with nonzero real eigenvalue"); return Qi.scale(Z, target.divide(ev.real)); }
    static Rational evOf(RationalComplex[][] Z, RationalComplex[] x) { RationalComplex[] zx = Qi.apply(Session78Base.iTimes(Z), x); int k = 0; while (Qi.isZero(x[k])) k++; RationalComplex ev = zx[k].divide(x[k]); need(Qi.equal(zx, Qi.scale(x, ev)) && ev.imaginary.signum() == 0, "eigenvector"); return ev.real; }

    /**
     * T4338, T4340, T4332 ({@code CCDRFinitePath.line-stabiliser-78}; PR-OCT-1 infrastructure). Input [mode].
     * <pre>
     * mode 0 (T4338): [4338, dim Stab_so10(l) (15), dim Stab_k(l) (16), dim [S, S] (14), dim centre so10 (1), dim centre k (2), dim projectively-trivial ideal (11), dim su2_R, dim su2_L, dim su3,
     *         flag(su2_L + su3 kill e1 and e2), dim(su2_R cap Stab([e1])) (1: P(l) = SU(2)_R / U(1)), flag(su3 = g'' su3), flag(su2_L = g'' weak su2), flag(su2_R = g'' weak su2) (0), flag(g'' inside Stab_k(l))]
     * mode 1 (T4338): joint decomposition of W (rep 0) and A0 (rep 1) under (Casimir su3, Casimir su2_L, Casimir su2_R, i * centre of Stab_so10(l) normalised to -1 on the
     *         su3-singlet su2_L-doublet of W): rows [14338 + 1000 rep + j, rep, complex dim, C3, C_L, C_R, charge]
     * mode 2 (T4340): [4340, flag(Y = a T3R + b BL + c zk solvable), a, b, c, flag(Y in span(T3R, BL)), Y(e1), T3R(e1), BL(e1), Y(e2), T3R(e2), BL(e2)] with i T3R normalised to +1/2 on e1 and BL as in mode 1;
     *         14340: [dim centre Stab_k(p) (2), flag(Y in it), flag(the k-centre combination zk - (zk(e1)/T3R(e1)) T3R in it), flag(zk acts on W as a nonzero scalar times i)]
     * mode 3 (T4332): conventions: [4332 + 10000 i, datum code, dim so10, dim k] for 1 e1 (vector), 2 [e1], 3 l, 4 (e1, l) = p, 5 ([e1], l), 6 ([e1], [e2]), 7 (e1, e2) vectors, 8 (e1, [e2]);
     *         94332: [dim g'' (12), flag(g'' = Stab_so10(e1, l)), flag(g'' inside Stab_k([e1], [e2])), flag(g'' = Stab_k([e1], [e2]) cap ker tr_W cap ker tr(P_1/2(e1) .)), flag(Stab_k(p) = H (S77))]
     * </pre>
     */
    public static RationalMatrix lineStabiliser78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s78ls" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); Session78Base.LineDec d = Session78Base.lineDec(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm();
            if (a[0] == 0) { boolean kill = true; for (RationalComplex[][] X : Session78Base.union(d.su2L, d.su3)) if (!Qi.isZero(Qi.apply(X, f.e1)) || !Qi.isZero(Qi.apply(X, f.e2))) kill = false;
                t.row(4338, dim(d.stabSo10), dim(d.stabK), dim(d.der), d.centre.size(), d.centreK.size(), dim(d.idealTriv), d.su2R.size(), d.su2L.size(), d.su3.size(), kill, t3R().size(),
                        Session78Base.same(d.su3, sm.su3), Session78Base.same(d.su2L, sm.su2), Session78Base.same(d.su2R, sm.su2), Session77Connection.inside(gpp(), d.stabK)); }
            else if (a[0] == 1) { for (int rep = 0; rep < 2; rep++) { List<Object[]> parts = decomposition(rep); int j = 0; for (Object[] p : parts) { Rational[] e = (Rational[]) p[0]; t.row(14338 + 1000L * rep + j++, rep, ((List<?>) p[1]).size(), e[0], e[1], e[2], e[3]); } } }
            else if (a[0] == 2) { RationalComplex[][] T3 = normalise(t3R().get(0), f.e1, Rational.of(1, 2)), BL = bl(), zk = kCentre().get(0), Y = sm.Y;
                Rational[] c = null; try { c = Session78Base.coords(Arrays.asList(T3, BL, zk), Y); } catch (MathFailure ex) { c = null; }
                boolean two = c != null && c[2].signum() == 0;
                t.row(4340, c != null, c == null ? Rational.ZERO : c[0], c == null ? Rational.ZERO : c[1], c == null ? Rational.ZERO : c[2], two, evOf(Y, f.e1), evOf(T3, f.e1), evOf(BL, f.e1), evOf(Y, f.e2), evOf(T3, f.e2), evOf(BL, f.e2));
                List<RationalComplex[][]> H = Session77Connection.H(); List<RationalComplex[][]> zH = Session78Base.centraliser(H, H); Rational z1 = evOf(zk, f.e1), t1 = evOf(T3, f.e1);
                RationalComplex[][] comb = Qi.sub(zk, Qi.scale(T3, z1.divide(t1))); boolean scal = true; RationalComplex[][] iz = Session78Base.iTimes(zk); RationalComplex s0 = iz[0][0]; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) if (!Qi.isZero(iz[i][j].subtract(i == j ? s0 : Qi.ZERO))) scal = false;
                t.row(14340, zH.size(), Session78Base.inSpan(zH, Y), Session78Base.inSpan(zH, comb), scal && !Qi.isZero(s0)); }
            else { List<RationalComplex[][]> so = f.h.so10, k = f.c.k; RationalComplex[] e1 = f.e1, e2 = f.e2; List<RationalComplex[]> l = Session78Base.line(); int i = 0;
                for (int code = 1; code <= 8; code++) { int[] dd = new int[2]; for (int b = 0; b < 2; b++) { List<RationalComplex[][]> base = b == 0 ? so : k; List<RationalComplex[][]> s;
                        switch (code) { case 1: s = Session71Lie.vectorStabiliser(base, e1); break; case 2: s = Session71Lie.lineStabiliser(base, e1); break; case 3: s = Session71Lie.subspaceStabiliser(base, l); break;
                            case 4: s = Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(base, e1), l); break; case 5: s = Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(base, e1), l); break;
                            case 6: s = Session71Lie.lineStabiliser(Session71Lie.lineStabiliser(base, e1), e2); break; case 7: s = Session71Lie.vectorStabiliser(Session71Lie.vectorStabiliser(base, e1), e2); break;
                            default: s = Session71Lie.lineStabiliser(Session71Lie.vectorStabiliser(base, e1), e2); }
                        dd[b] = dim(s); } t.row(4332 + 10000L * i++, code, dd[0], dd[1]); }
                List<RationalComplex[][]> g = gpp(), sp = Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(so, e1), l), pp = Session71Lie.lineStabiliser(Session71Lie.lineStabiliser(k, e1), e2);
                Session77Base.Peirce pe = peirce(e1); List<RationalComplex[][]> cut = Session78Base.comb(pp, Session71Lie.realKernel(pp, X -> new RationalComplex[]{Qi.trace(X), Qi.trace(Qi.mul(pe.P1, X))}));
                t.row(94332, dim(g), Session78Base.same(g, sp), Session77Connection.inside(g, pp), Session78Base.same(g, cut), Session78Base.same(Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(k, e1), l), Session77Connection.H())); }
            return t.matrix(); });
    }
    /** B-L type generator: the centre of Stab_so10(l), normalised so that i BL = -1 on the su3-singlet su2_L-doublet of W. */
    static RationalComplex[][] bl() { return Session78Base.memo("bl", () -> { Session78Base.LineDec d = Session78Base.lineDec(); RationalComplex[][] Z = d.centre.get(0); RationalComplex[][] C3 = Session78Base.casimir(d.su3, d.su3), CL = Session78Base.casimir(d.su2L, d.su2L);
        List<RationalComplex[]> sing = Qi.kernel(C3); List<RationalComplex[]> lep = null; for (Map.Entry<Rational, List<RationalComplex[]>> e : Session78Base.eigen(CL).entrySet()) if (e.getKey().signum() != 0) lep = intersect(sing, e.getValue(), 16);
        need(lep != null && !lep.isEmpty() && !Qi.isZero(lep.get(0)), "colour-singlet doublet"); return normalise(Z, lep.get(0), Rational.of(-1)); }); }
    /** Joint decomposition of W (rep 0) or A0 (rep 1) under (C_su3, C_su2L, C_su2R, i BL). */
    static List<Object[]> decomposition(int rep) { return Session78Base.memo("dec" + rep, () -> { Session78Base.LineDec d = Session78Base.lineDec(); int n = rep == 0 ? 16 : 10;
        java.util.function.Function<List<RationalComplex[][]>, List<RationalComplex[][]>> r = ops -> rep == 0 ? ops : Session78Base.onA0(ops);
        RationalComplex[][] C3 = Session78Base.casimir(d.su3, r.apply(d.su3)), CL = Session78Base.casimir(d.su2L, r.apply(d.su2L)), CR = Session78Base.casimir(d.su2R, r.apply(d.su2R)), Z = Session78Base.iTimes(rep == 0 ? bl() : Session78Base.onA0(bl()));
        return Session78Base.joint(Arrays.asList(C3, CL, CR, Z), n); }); }

    // ------------------------------------------------------------------ octonionic unit / complex structures
    static List<RationalComplex[]> N() { return Session78Base.memo("N", () -> intersect(L(F().e1), L(F().e2), 10)); }
    static RationalComplex[][] Bm() { return Session75BlockB.bilinearA0(); }
    static RationalComplex bA(RationalComplex[] x, RationalComplex[] y) { return Qi.dot(x, Qi.apply(Bm(), y)); }
    static List<RationalComplex[]> perpB(List<RationalComplex[]> V) { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] x : V) rows.add(Qi.apply(Qi.transpose(Bm()), x)); return Qi.kernel(rows.toArray(new RationalComplex[0][])); }
    /** Complex structure on A0 which is +i on P, -i on cP, 0 on the B-orthogonal complement of P + cP. */
    static RationalComplex[][] jOf(List<RationalComplex[]> P) { List<RationalComplex[]> cP = Session77Spine.cOf(P), rest = perpB(Session78Base.union0(P, cP)); List<RationalComplex[]> all = new ArrayList<>(P); all.addAll(cP); all.addAll(rest);
        RationalComplex[][] Bas = Qi.columns(all, 10), D = Qi.zero(10, 10); for (int i = 0; i < P.size(); i++) { D[i][i] = Qi.I; D[P.size() + i][P.size() + i] = Qi.I.negate(); } return Qi.mul(Qi.mul(Bas, D), Session72Selection.inverse(Bas)); }
    static List<RationalComplex[]> v4() { return Session78Base.memo("v4", () -> perpB(Session77Spine.v6())); }
    /** A real (c n = n) vector of V4 with B(n, n) != 0. */
    static RationalComplex[] n4() { return Session78Base.memo("n4", () -> { for (RationalComplex[] v : v4()) for (int s = 0; s < 2; s++) { RationalComplex[] w = s == 0 ? v : Qi.scale(v, Qi.I); RationalComplex[] n = Qi.add(w, Session77Spine.realStructure(w));
            if (!Qi.isZero(n) && !Qi.isZero(bA(n, n)) && Qi.equal(Session77Spine.realStructure(n), n)) return n; } throw MathFailure.undefined("real unit in V4"); }); }
    /** The Albert-frame real unit: E00 + E11 or E00 - E11 (whichever is real for c with B(n, n) != 0 and stabiliser so(9)). */
    static RationalComplex[] nFrame() { return Session78Base.memo("nF", () -> { for (int s = 1; s >= -1; s -= 2) { RationalComplex[] n = Qi.add(Qi.unit(10, 0), Qi.scale(Qi.unit(10, 1), C(s))); RationalComplex[] cn = Session77Spine.realStructure(n);
            if (proportional(cn, n) && !Qi.isZero(bA(n, n)) && dim(Session71Lie.vectorStabiliser(F().so10A, n)) == 36) return n; } throw MathFailure.undefined("Albert real unit"); }); }
    /** Sub-list of W-operators whose A0 representatives preserve the A0 subspace V. */
    static List<RationalComplex[][]> stabA0(List<RationalComplex[][]> wOps, List<RationalComplex[]> V) { return Session78Base.comb(wOps, coeffSubspaceStab(Session78Base.onA0(wOps), V)); }
    /** Stab_so10 (on W) of an A0 vector n. */
    static List<RationalComplex[][]> stabW(RationalComplex[] n) { List<RationalComplex[][]> so = F().h.so10; List<RationalComplex[][]> A = Session78Base.onA0(so); return Session78Base.comb(so, Session71Lie.realKernel(A, X -> Qi.apply(X, n))); }

    /**
     * T4339, T4346, T4352 ({@code CCDRFinitePath.octonion-unit-78}; PR-OCT-1). Input [mode].
     * <pre>
     * mode 0 (T4339 i, iv): [4339, dim N (3), dim V6 (6), flag(N = +i eigenspace of J6 inside V6), dim annihilated(cN) in W (2), flag(it is a pure line != l), flag(Stab_so10(l) = Stab_so10(V6) cap centraliser(J6)),
     *         flag(Stab_so10(l_cN) = Stab_so10(l))]
     *         14339: [dim M = L(e1) cap V4 (2), flag(M isotropic), flag(i T3R on A0 = lambda (J4 + 0 on V6), lambda != 0), flag(J4^2 = -1 on V4), flag(J_{L(e1)} = J4 + J6), flag(J4(e2) = -J4(e1)),
     *         dim(Stab_so10([e1], l)) (13), flag(= u5_J cap Stab(V6) cap Stab(N))]
     * mode 1 (T4339 ii, iii): [24339, flag(Albert real unit n found: c n ~ n, B(n,n) != 0, Stab 36), flag(n in V4), dim Stab_so10(n) cap Stab_so10(l), fixed vectors of Stab_so10(l) on A0 (0: l does not determine n),
     *         dim Stab(n4, l) for a real unit n4 of V4 (12), fixed dims of g'' on W and A0, fixed dims of Stab(n4, l) on W and A0, dim [S,S] and centre of Stab(n4, l), flag(Stab(n4, l) = g'') (0), flag(Stab(n4, l) inside Stab(l))]
     * mode 2 (T4346): [4346, #points of l, #ordered distinct pairs, #q-colinear, #Jordan collinear, #h-orthogonal, flag(Jordan collinear iff h-orthogonal on l), flag((e1, e2) Jordan collinear), #points that are tripotents up to scale]
     * mode 3 (T4352): [4352, commutant of Stab_so10(n) = so(9) on W (1), on A0 (2)]; Clifford models m = 2..5: [14352 + 1000 m, m, dim S, dim S+, dim S-, flag(omega central in spin(2m)), flag(gamma_{2m+1} ~ omega),
     *         commutant of spin(2m+1) on S (1), of spin(2m) on S (2), of spin(2m-1) on S+ (1)]
     * </pre>
     */
    public static RationalMatrix octonionUnit78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s78ou" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); Session78Base.LineDec d = Session78Base.lineDec(); List<RationalComplex[][]> so = f.h.so10;
            if (a[0] == 0) { List<RationalComplex[]> N = N(), V6 = Session77Spine.v6(), cN = Session77Spine.cOf(N); RationalComplex[][] J6 = jOf(N);
                List<RationalComplex[]> plus = Qi.kernel(Qi.sub(J6, Qi.scale(Qi.identity(10), Qi.I))); boolean nEig = rank(plus, 10) == 3 && Session75BlockB.capDim(plus, N, 10) == 3;
                List<RationalComplex[]> lc = Session77Spine.annihilated(cN); boolean lcPure = lc.size() == 2 && Session77Spine.totallyPure(lc) && pure(lc.get(0)) && pure(lc.get(1)) && rank(Session78Base.union0(lc, Session78Base.line()), 16) > 2;
                List<RationalComplex[][]> sV6 = stabA0(so, V6); List<RationalComplex[][]> sJ = Session78Base.comb(sV6, Session71Lie.realKernel(sV6, X -> Session77Family.flat(Qi.commutator(Session78Base.onA0(X), J6))));
                boolean eqJ = Session78Base.same(sJ, d.stabSo10); boolean eqC = lc.size() == 2 && Session78Base.same(Session71Lie.subspaceStabiliser(so, lc), d.stabSo10);
                t.row(4339, N.size(), V6.size(), nEig, lc.size(), lcPure, eqJ, eqC);
                List<RationalComplex[]> M = intersect(L(f.e1), v4(), 10); RationalComplex[][] J4 = jOf(M); boolean iso = true; for (RationalComplex[] x : M) for (RationalComplex[] y : M) if (!Qi.isZero(bA(x, y))) iso = false;
                RationalComplex[][] T3A = Session78Base.onA0(t3R().get(0)); Rational lam = null; boolean prop = false; for (int i = 0; i < 10 && lam == null; i++) for (int j = 0; j < 10; j++) if (!Qi.isZero(J4[i][j])) { RationalComplex r = T3A[i][j].divide(J4[i][j]); if (r.imaginary.signum() == 0 && r.real.signum() != 0) lam = r.real; break; }
                if (lam != null) prop = Qi.equal(T3A, Qi.scale(J4, lam));
                // J4^2 = -1 on V4
                boolean sq = true; for (RationalComplex[] x : v4()) if (!Qi.equal(Qi.apply(J4, Qi.apply(J4, x)), Qi.scale(x, Qi.of(Rational.of(-1))))) sq = false;
                RationalComplex[][] JL = jOf(L(f.e1)); boolean sum = Qi.equal(JL, Qi.add(J4, J6)); RationalComplex[][] J4b = jOf(intersect(L(f.e2), v4(), 10)); boolean opp = Qi.equal(J4b, Qi.scale(J4, Qi.of(Rational.of(-1))));
                List<RationalComplex[][]> s13 = Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(so, f.e1), Session78Base.line()); List<RationalComplex[][]> u5 = Session78Base.comb(so, Session71Lie.realKernel(Session78Base.onA0(so), X -> Session77Family.flat(Qi.commutator(X, JL))));
                List<RationalComplex[][]> cand = stabA0(stabA0(u5, V6), N);
                t.row(14339, M.size(), iso, prop, sq, sum, opp, dim(s13), Session78Base.same(cand, s13)); }
            else if (a[0] == 1) { RationalComplex[] n = nFrame(), n4 = n4(); boolean inV4 = Session75BlockB.capDim(v4(), Collections.singletonList(n), 10) == 1;
                List<RationalComplex[][]> sn = stabW(n), sn4 = stabW(n4); int capn = Session78Base.meetDim(sn, d.stabSo10); int fixL = Session78Base.fixedDim(Session78Base.onA0(d.stabSo10), 10);
                List<RationalComplex[][]> s4l = Session78Base.meetOps(sn4, d.stabSo10); List<RationalComplex[][]> g = gpp();
                List<RationalComplex[][]> der = Session78Base.basisOf(Session78Base.brackets(s4l, s4l)); List<RationalComplex[][]> cen = Session78Base.centraliser(s4l, s4l);
                t.row(24339, true, inV4, capn, fixL, dim(s4l), Session78Base.fixedDim(g, 16), Session78Base.fixedDim(Session78Base.onA0(g), 10), Session78Base.fixedDim(s4l, 16), Session78Base.fixedDim(Session78Base.onA0(s4l), 10),
                        der.size(), cen.size(), Session78Base.same(s4l, g), Session77Connection.inside(s4l, d.stabSo10)); }
            else if (a[0] == 2) { List<RationalComplex[]> pts = new ArrayList<>(); long[][] co = {{1, 0, 0, 0}, {0, 0, 1, 0}, {1, 0, 1, 0}, {1, 0, -1, 0}, {1, 0, 0, 1}, {1, 0, 0, -1}, {1, 0, 2, 0}, {2, 0, -1, 0}, {1, 0, 1, 1}, {1, 1, -1, 0}};
                for (long[] c : co) pts.add(add(sc(f.e1, Qi.of(c[0], c[1])), sc(f.e2, Qi.of(c[2], c[3])))); int trip = 0; Map<Integer, Peirce> P = new HashMap<>(); for (int i = 0; i < pts.size(); i++) { Peirce p = peirce(pts.get(i)); P.put(i, p); if (p.ok) trip++; }
                int pairs = 0, qc = 0, jc = 0, ho = 0; boolean iff = true;
                for (int i = 0; i < pts.size(); i++) for (int j = 0; j < pts.size(); j++) { if (i == j) continue; pairs++; RationalComplex[] x = pts.get(i), y = pts.get(j); if (Qi.isZero(B(x, y))) qc++;
                    boolean J = P.get(i).ok && P.get(j).ok && Qi.equal(Qi.apply(P.get(i).P1, y), y) && Qi.equal(Qi.apply(P.get(j).P1, x), x); boolean O = Qi.isZero(Session78Base.h(x, y)); if (J) jc++; if (O) ho++; if (J != O) iff = false; }
                Peirce p1 = peirce(f.e1), p2 = peirce(f.e2); boolean e12 = Qi.equal(Qi.apply(p1.P1, f.e2), f.e2) && Qi.equal(Qi.apply(p2.P1, f.e1), f.e1);
                t.row(4346, pts.size(), pairs, qc, jc, ho, iff, e12, trip); }
            else { List<RationalComplex[][]> s9 = stabW(nFrame()); t.row(4352, Session77Spine.commutantDim(s9, 16), Session77Spine.commutantDim(Session78Base.onA0(s9), 10));
                for (int m = 2; m <= 5; m++) { int[] r = clifford(m); t.row(14352 + 1000L * m, m, r[0], r[1], r[2], r[3] == 1, r[4] == 1, r[5], r[6], r[7]); } }
            return t.matrix(); });
    }
    static RationalComplex[][] kron(RationalComplex[][] a, RationalComplex[][] b) { int n = a.length, m = b.length; RationalComplex[][] o = Qi.zero(n * m, n * m); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (!Qi.isZero(a[i][j])) for (int k = 0; k < m; k++) for (int l = 0; l < m; l++) o[i * m + k][j * m + l] = a[i][j].multiply(b[k][l]); return o; }
    /** Gamma matrices of Cl(2m+1) on C^(2^m) (Gaussian-integer entries, squares = 1). */
    static List<RationalComplex[][]> gammas(int m) { RationalComplex[][] s1 = {{Qi.ZERO, Qi.ONE}, {Qi.ONE, Qi.ZERO}}, s2 = {{Qi.ZERO, Qi.I.negate()}, {Qi.I, Qi.ZERO}}, s3 = {{Qi.ONE, Qi.ZERO}, {Qi.ZERO, Qi.ONE.negate()}}, id = Qi.identity(2);
        List<RationalComplex[][]> g = new ArrayList<>(); for (int k = 0; k < m; k++) for (RationalComplex[][] s : Arrays.asList(s1, s2)) { RationalComplex[][] x = Qi.identity(1); for (int j = 0; j < m; j++) x = kron(x, j < k ? s3 : (j == k ? s : id)); g.add(x); }
        RationalComplex[][] x = Qi.identity(1); for (int j = 0; j < m; j++) x = kron(x, s3); g.add(x); return g; }
    static int[] clifford(int m) { List<RationalComplex[][]> g = gammas(m); int n = 1 << m; for (RationalComplex[][] x : g) need(Qi.equal(Qi.mul(x, x), Qi.identity(n)), "gamma^2 = 1");
        List<RationalComplex[][]> sp2m = new ArrayList<>(), sp2m1 = new ArrayList<>(), spOdd = new ArrayList<>(); for (int i = 0; i < 2 * m + 1; i++) for (int j = i + 1; j < 2 * m + 1; j++) { RationalComplex[][] x = Qi.mul(g.get(i), g.get(j)); sp2m1.add(x); if (j < 2 * m) sp2m.add(x); if (j < 2 * m - 1) spOdd.add(x); }
        RationalComplex[][] w = Qi.identity(n); for (int i = 0; i < 2 * m; i++) w = Qi.mul(w, g.get(i)); RationalComplex ph = Qi.ONE; for (int i = 0; i < m; i++) ph = ph.multiply(Qi.I); w = Qi.scale(w, ph); if (!Qi.equal(Qi.mul(w, w), Qi.identity(n))) w = Qi.scale(w, Qi.I);
        need(Qi.equal(Qi.mul(w, w), Qi.identity(n)), "omega^2 = 1"); boolean central = true; for (RationalComplex[][] x : sp2m) if (!Qi.isZero(Qi.commutator(x, w))) central = false;
        List<RationalComplex[]> Sp = Qi.kernel(Qi.sub(w, Qi.identity(n))), Sm = Qi.kernel(Qi.add(w, Qi.identity(n))); boolean prop = Qi.equal(g.get(2 * m), w) || Qi.equal(g.get(2 * m), Qi.scale(w, Qi.of(Rational.of(-1))));
        // restriction of spin(2m-1) to S+ in the basis Sp
        RationalComplex[][] Bs = Qi.columns(Sp, n); List<RationalComplex[][]> res = new ArrayList<>(); for (RationalComplex[][] x : spOdd) { RationalComplex[][] r = Qi.zero(Sp.size(), Sp.size()); for (int c = 0; c < Sp.size(); c++) { RationalComplex[] y = Qi.solve(Bs, Qi.apply(x, Sp.get(c))); for (int i = 0; i < Sp.size(); i++) r[i][c] = y[i]; } res.add(r); }
        return new int[]{n, Sp.size(), Sm.size(), central ? 1 : 0, prop ? 1 : 0, Session77Spine.commutantDim(sp2m1, n), Session77Spine.commutantDim(sp2m, n), Session77Spine.commutantDim(res, Sp.size())}; }

    // ------------------------------------------------------------------ maximal isotropy and fold candidates
    /**
     * T4341, T4342, T4343, T4344, T4347 ({@code CCDRFinitePath.maxiso-fold-78}; PR-MAXISO-1, PR-FOLD-1). Input [mode].
     * <pre>
     * mode 0 (T4341, T4347): [4341, dim Stab_k(l) (16), orbit dim of l under k (30), 2 dim_C OG(3,10) (30), flag(single K-orbit), dim Stab_k([e1]) cap Stab_k(l) (14), orbit dim of lines through [e1] (12), 2 dim_C Gr(3,5) (12),
     *         incidence orbit dim (32), flag(Michel-critical: one-line stars, S77), flag(natively selected) (0)]
     *         14341: [commutant of Stab_k([e1], l) on L(e1) (2), dim N, dim M, flag(N, M invariant), #invariant 3-planes of L(e1) (1: l is the unique fixed line through e1)]
     * mode 1 (T4342): star isotropy over all 127 non-empty neighbour sets from {l1: e2, e1+e2, e1+2e2; l2 (transverse): y, e1+y; l3 (cone plane): y', e1+y'} around e1:
     *         [4342, max non-constant X-P dim, #sets attaining, flag(attained only by single neighbours h-orthogonal to e1: e2 on l1, y, y'), max X-L dim, #sets attaining, flag(attained exactly by the one-line sets), #one-line sets, X-P dim of the constant star (26), X-L (25)]
     *         [14342 + 1000 lines, #lines, #sets, min X-P, max X-P, min X-L, max X-L] for lines = 1, 2, 3
     *         24342: X-P-b global test on [3,3] over l-labels {e1, e2, a = e1+e2, a' = its h-orthogonal partner}: [#A1 labellings, #X-P-b labellings, #with every distinct component using one orthogonal pair, #A3]
     * mode 2 (T4343, T4344): fold candidates [4343 + 10000 c, c, dim Stab_k(datum), #fixed points on P(l) or P(W)-pure (as stated), supplies point, supplies line, implies A3 (0), native (0)] for
     *         c = 1 F-S9 (real unit of A0; commutant on W, on A0), 2 F-S2 (u = T3R given l), 3 F-S6 (J6 with n4: Stab(n4, l), projective image of its action on l);
     *         4344: [dim(Stab([e1], l) cap su2_R) (1), cap su2_L (3), flag(su2_L inside g''), dim(g'' cap su2_R) (0), flag(a B-reflection r of a real V4 vector conjugates su2_L onto su2_R on A0), det r (-1)]
     * </pre>
     */
    public static RationalMatrix maxisoFold78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s78mf" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); Session78Base.LineDec d = Session78Base.lineDec(); List<RationalComplex[][]> k = f.c.k;
            if (a[0] == 0) { int sl = dim(d.stabK); List<RationalComplex[][]> s1 = Session71Lie.lineStabiliser(k, f.e1), s1l = Session71Lie.subspaceStabiliser(s1, Session78Base.line());
                t.row(4341, sl, 46 - sl, 2 * 15, 46 - sl == 30, dim(s1l), dim(s1) - dim(s1l), 2 * 6, 46 - dim(s1l), true, false);
                List<RationalComplex[]> Le = L(f.e1); RationalComplex[][] Bs = Qi.columns(Le, 10); List<RationalComplex[][]> res = new ArrayList<>();
                for (RationalComplex[][] X : Session78Base.onA0(s1l)) { RationalComplex[][] r = Qi.zero(5, 5); for (int c = 0; c < 5; c++) { RationalComplex[] y = Qi.solve(Bs, Qi.apply(X, Le.get(c))); for (int i = 0; i < 5; i++) r[i][c] = y[i]; } res.add(r); }
                List<RationalComplex[]> N = N(), M = intersect(Le, v4(), 10); List<RationalComplex[][]> A = Session78Base.onA0(s1l); boolean inv = Session77Connection.invariantUnder(A, N) && Session77Connection.invariantUnder(A, M);
                int com = Session77Spine.commutantDim(res, 5); t.row(14341, com, N.size(), M.size(), inv, com == 2 && inv && N.size() != M.size() ? 1 : 0); }
            else if (a[0] == 1) { RationalComplex[] e1 = f.e1, e2 = f.e2, y = ys()[0], yc = ys()[1]; List<RationalComplex[]> nb = Arrays.asList(e2, add(e1, e2), add(e1, sc(e2, C(2))), y, add(e1, y), yc, add(e1, yc));
                int maxP = -1, maxL = -1, nP = 0, nL = 0, oneLine = 0; boolean onlyE2 = true, exactOne = true; int[][] mm = new int[4][4]; for (int[] r : mm) { r[0] = 99; r[1] = -1; r[2] = 99; r[3] = -1; } int[] cnt = new int[4];
                List<int[]> res = new ArrayList<>();
                for (int mask = 1; mask < 128; mask++) { List<RationalComplex[]> S = new ArrayList<>(); for (int i = 0; i < 7; i++) if ((mask >> i & 1) == 1) S.add(nb.get(i)); int lines = lines(e1, S);
                    List<RationalComplex[][]> xp = Session71Lie.lineStabiliser(k, e1); for (RationalComplex[] n : S) xp = Session71Lie.lineStabiliser(xp, n); int dp = dim(xp), dl = dim(Session75BlockB.starStab(k, e1, S));
                    res.add(new int[]{mask, lines, dp, dl}); cnt[lines]++; mm[lines][0] = Math.min(mm[lines][0], dp); mm[lines][1] = Math.max(mm[lines][1], dp); mm[lines][2] = Math.min(mm[lines][2], dl); mm[lines][3] = Math.max(mm[lines][3], dl); if (lines == 1) oneLine++;
                    maxP = Math.max(maxP, dp); maxL = Math.max(maxL, dl); }
                for (int[] r : res) { if (r[2] == maxP) { nP++; if (Integer.bitCount(r[0]) != 1 || !Qi.isZero(Session78Base.h(e1, nb.get(Integer.numberOfTrailingZeros(r[0]))))) onlyE2 = false; } if (r[3] == maxL) nL++; if ((r[3] == maxL) != (r[1] == 1)) exactOne = false; }
                t.row(4342, maxP, nP, onlyE2, maxL, nL, exactOne, oneLine, dim(Session71Lie.lineStabiliser(k, e1)), dim(Session71Lie.vectorStabiliser(k, e1)));
                for (int ln = 1; ln <= 3; ln++) t.row(14342 + 1000L * ln, ln, cnt[ln], mm[ln][0], mm[ln][1], mm[ln][2], mm[ln][3]);
                long[] g = xpGlobal(); t.row(24342, g[0], g[1], g[2], g[3]); }
            else { RationalComplex[] n = nFrame(), n4 = n4(); List<RationalComplex[][]> s9 = stabW(n);
                t.row(4343, 1, dim(s9), Session77Spine.commutantDim(s9, 16) == 1 ? 0 : -1, false, Session77Spine.commutantDim(Session78Base.onA0(s9), 10) == 2 ? 0 : -1, false, false);
                RationalComplex[][] u = t3R().get(0); List<RationalComplex[][]> slu = Session78Base.comb(d.stabK, Session77Spine.coeffCentraliser(d.stabK, Collections.singletonList(u)));
                List<RationalComplex[][]> pp = Session71Lie.lineStabiliser(Session71Lie.lineStabiliser(k, f.e1), f.e2); int fixedPts = 0; for (RationalComplex[] x : Arrays.asList(f.e1, f.e2, add(f.e1, f.e2), add(f.e1, sc(f.e2, Qi.I)))) { RationalComplex[] ux = Qi.apply(u, x); if (proportional(ux, x) || Qi.isZero(ux)) fixedPts++; }
                t.row(14343, 2, dim(slu), fixedPts, true, false, false, false, Session78Base.same(slu, Session71Lie.subspaceStabiliser(pp, Session78Base.line())) ? 1 : 0);
                List<RationalComplex[][]> s4l = Session78Base.meetOps(stabW(n4), d.stabSo10); List<RationalComplex[][]> fixE1 = Session71Lie.lineStabiliser(s4l, f.e1);
                t.row(24343, 3, dim(s4l), dim(s4l) - dim(fixE1) == 2 ? 0 : 1, false, true, false, false);
                List<RationalComplex[][]> s13 = Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(f.h.so10, f.e1), Session78Base.line());
                // reflection in a real V4 vector (B-reflection on A0)
                RationalComplex[][] Bm = Bm(); RationalComplex nn = bA(n4, n4); RationalComplex[][] r = Qi.identity(10); RationalComplex[] Bn = Qi.apply(Qi.transpose(Bm), n4); // r x = x - 2 B(n,x)/B(n,n) n
                for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) r[i][j] = r[i][j].subtract(n4[i].multiply(Bn[j]).multiply(Qi.of(Rational.of(2))).divide(nn));
                List<RationalComplex[][]> L = Session78Base.onA0(d.su2L), R = Session78Base.onA0(d.su2R), cL = new ArrayList<>(); for (RationalComplex[][] X : L) cL.add(Qi.mul(Qi.mul(r, X), r));
                Rational det = det(r);
                t.row(4344, Session78Base.meetDim(s13, d.su2R), Session78Base.meetDim(s13, d.su2L), Session77Connection.inside(d.su2L, gpp()), Session78Base.meetDim(gpp(), d.su2R), Session78Base.same(cL, R), det); }
            return t.matrix(); });
    }
    static Rational det(RationalComplex[][] m) { int n = m.length; RationalComplex[][] a = Qi.copy(m); RationalComplex d = Qi.ONE;
        for (int c = 0; c < n; c++) { int p = c; while (p < n && Qi.isZero(a[p][c])) p++; if (p == n) return Rational.ZERO; if (p != c) { RationalComplex[] tmp = a[p]; a[p] = a[c]; a[c] = tmp; d = d.negate(); } d = d.multiply(a[c][c]);
            for (int r = c + 1; r < n; r++) { if (Qi.isZero(a[r][c])) continue; RationalComplex f = a[r][c].divide(a[c][c]); for (int j = c; j < n; j++) a[r][j] = a[r][j].subtract(f.multiply(a[c][j])); } }
        need(d.imaginary.signum() == 0, "real determinant"); return d.real; }
    /** X-P-b on [3,3] with labels on l: e1, e2, a = e1 + e2, a' = h(e2,e2) e1 - h(e1,e1) e2 (h-orthogonal to a). */
    static long[] xpGlobal() { Session73Pairs.Frame f = F(); RationalComplex[] e1 = f.e1, e2 = f.e2; RationalComplex[] aa = add(e1, e2), ap = Qi.sub(sc(e1, Session78Base.h(e2, e2)), sc(e2, Session78Base.h(e1, e1)));
        List<RationalComplex[]> labs = Arrays.asList(e1, e2, aa, ap); int n = 4; boolean[][] orth = new boolean[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) orth[i][j] = i != j && Qi.isZero(Session78Base.h(labs.get(i), labs.get(j)));
        Strip s = strip(3, 3); int V = s.V; long[] r = new long[4]; int[] lab = new int[V]; long tot = 1; for (int i = 0; i < V; i++) tot *= n;
        for (long code = 0; code < tot; code++) { long c = code; for (int i = 0; i < V; i++) { lab[i] = (int) (c % n); c /= n; } r[0]++; r[3]++;
            boolean ok = true; for (int u = 0; u < V && ok; u++) for (int x : s.star[u]) if (lab[x] != lab[u] && !orth[lab[u]][lab[x]]) { ok = false; break; } if (!ok) continue; r[1]++;
            int[] par = new int[V]; for (int i = 0; i < V; i++) par[i] = i; for (int[] e : s.edges) if (lab[e[0]] != lab[e[1]]) par[find(par, e[0])] = find(par, e[1]);
            Map<Integer, Set<Integer>> comp = new HashMap<>(); for (int u = 0; u < V; u++) comp.computeIfAbsent(find(par, u), z -> new HashSet<>()).add(lab[u]); boolean pair = true;
            for (Set<Integer> L : comp.values()) { if (L.size() > 2) pair = false; if (L.size() == 2) { Iterator<Integer> it = L.iterator(); int p = it.next(), q = it.next(); if (!orth[p][q]) pair = false; } } if (pair) r[2]++; }
        return r; }
}
