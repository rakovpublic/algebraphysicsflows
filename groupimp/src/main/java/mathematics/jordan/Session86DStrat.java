package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;
import java.util.concurrent.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 86 Block E (T5771-T5785, PR-DS86): D-STRAT final closure attempts on the native E8 Chevalley data (Session 84 bracket, Session 85 Z/5 data).
 * <ul>
 * <li>k = 4 dual certificate (T5772): an exact left-null vector y of the f-system M (y M = 0, y . h != 0) at the S85 open-orbit e, after the exact rank of ad e on g(0,0) -> g(1,2).</li>
 * <li>k = 5 normaliser (T5771): Z_W(w) stored as 600 exact 8 x 8 integer matrices; group closure, root-set preservation, reflections and degrees. The identification with
 *     N_G0(c)/Z_G0(c) (realisation by G0 elements) is Springer-Vinberg: MODULO retained.</li>
 * <li>k = 5 nilpotent orbits (T5773): Z/5 grading by the mark-5 coefficient mod 5; candidate characteristics = W0-classes of W.h_O (all certified E8 characteristics);
 *     rigorous sl2 filter on diagonals 2i - j mod 10; exact certificate by a homogeneous triple; exact rejection by a proper span [g(0,0), g(1,2)] or an open-orbit e
 *     (full rank) without exact triple. Vinberg's theorem (classes of characteristics = G0-orbits): MODULO[Vinberg].</li>
 * <li>closure order (T5775): necessary conditions only (orbit dimension and the ranks of ad e on each graded piece, both read exactly from sl2 theory on the bigraded dimensions).</li>
 * </ul>
 */
public final class Session86DStrat {
    private Session86DStrat() {}

    // ================================================================== Z/5 graded copy of E8
    static Session84Chevalley.Alg alg5() { return Session78Base.memo("s86alg5", () -> { Session84Chevalley.Alg E = Session84Chevalley.alg(4); Session84Chevalley.Alg G = new Session84Chevalley.Alg(); G.k = 45; G.r = E.r; G.n = E.n; G.A = E.A; G.roots = E.roots; G.idx = E.idx; G.epsNeg = E.epsNeg; G.orig = E.orig; G.height = E.height;
        int mk = markNode(E); G.grade = new int[E.roots.size()]; for (int t = 0; t < E.roots.size(); t++) { int g = Math.floorMod(E.roots.get(t)[mk], 5); G.grade[t] = g <= 2 ? g : g - 5; } return G; }); }
    static int markNode(Session84Chevalley.Alg E) { int[] th = Session84Chevalley.ext(E).marks; int mk = -1; for (int i = 0; i < E.r; i++) if (th[i] == 5) mk = i; need(mk >= 0, "mark-5 node"); return mk; }

    // ================================================================== theta-normaliser-86 (T5771)
    static final class Norm { List<long[][]> el = new ArrayList<>(); long reflections; boolean closed, inverses, rootPerm, commute; long d1, d2; int[] orderHist = new int[31]; }
    static Norm norm() { return Session78Base.memo("s86norm", () -> { Session84Chevalley.Alg G = Session84Chevalley.alg(4); int r = G.r; Session85DStrat.Z5 Z = Session85DStrat.z5(); long[][] w = Z.w; Norm N = new Norm();
        List<long[]> roots = new ArrayList<>(); for (int[] x : G.roots) { long[] y = new long[r]; for (int i = 0; i < r; i++) y[i] = x[i]; roots.add(y); }
        long[] b1 = roots.get(0); List<long[]> src = null; for (long[] cand : roots) { List<long[]> s = new ArrayList<>(); long[] y = b1; for (int i = 0; i < 4; i++) { s.add(y); y = Session85DStrat.mv(w, y); } y = cand; for (int i = 0; i < 4; i++) { s.add(y); y = Session85DStrat.mv(w, y); }
            Rational[][] M = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) M[j][i] = R(s.get(i)[j]); if (rank(M) == r) { src = s; break; } }
        need(src != null, "basis from two w-orbits"); Rational[][] Bs = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) Bs[j][i] = R(src.get(i)[j]); Rational[][] BsInv = Session85Matter.inverse(Bs);
        long[][] gs = new long[r][r]; for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) gs[i][j] = Session85DStrat.gram(G, src.get(i), src.get(j)); N.commute = true;
        for (long[] g1 : roots) { long[][] o1 = new long[4][]; long[] y = g1; for (int i = 0; i < 4; i++) { o1[i] = y; y = Session85DStrat.mv(w, y); } boolean ok = true; for (int i = 0; i < 4 && ok; i++) for (int j = 0; j < 4; j++) if (Session85DStrat.gram(G, o1[i], o1[j]) != gs[i][j]) { ok = false; break; } if (!ok) continue;
            for (long[] g2 : roots) { long[][] o2 = new long[4][]; y = g2; for (int i = 0; i < 4; i++) { o2[i] = y; y = Session85DStrat.mv(w, y); } boolean ok2 = true; for (int i = 0; i < 4 && ok2; i++) for (int j = 0; j < 4; j++) if (Session85DStrat.gram(G, o1[i], o2[j]) != gs[i][4 + j] || Session85DStrat.gram(G, o2[i], o2[j]) != gs[4 + i][4 + j]) { ok2 = false; break; } if (!ok2) continue;
                Rational[][] Bi = zeros(r, r); for (int i = 0; i < 4; i++) for (int j = 0; j < r; j++) { Bi[j][i] = R(o1[i][j]); Bi[j][4 + i] = R(o2[i][j]); } Rational[][] z = mul(Bi, BsInv); long[][] zl = new long[r][r]; boolean integral = true;
                for (int i = 0; i < r && integral; i++) for (int j = 0; j < r; j++) { if (z[i][j].denominator().intValue() != 1) { integral = false; break; } zl[i][j] = z[i][j].numerator().longValue(); } if (!integral) continue;
                if (!Arrays.deepEquals(Session85DStrat.mm(zl, w), Session85DStrat.mm(w, zl))) N.commute = false; N.el.add(zl); } }
        Set<String> keys = new HashSet<>(); for (long[][] z : N.el) keys.add(Arrays.deepToString(z)); boolean closed = keys.size() == N.el.size();
        for (long[][] a : N.el) for (long[][] b : N.el) if (!keys.contains(Arrays.deepToString(Session85DStrat.mm(a, b)))) { closed = false; break; } N.closed = closed;
        boolean inv = true; long[][] I = Session85DStrat.lid(r); for (long[][] a : N.el) { boolean f = false; for (long[][] b : N.el) if (Arrays.deepEquals(Session85DStrat.mm(a, b), I)) { f = true; break; } if (!f) inv = false; } N.inverses = inv;
        Set<String> rs = new HashSet<>(); for (long[] x : roots) rs.add(Arrays.toString(x)); boolean rp = true; for (long[][] a : N.el) for (long[] x : roots) if (!rs.contains(Arrays.toString(Session85DStrat.mv(a, x)))) { rp = false; break; } N.rootPerm = rp;
        for (long[][] a : N.el) { Rational[][] zm = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) zm[i][j] = R(a[i][j] - (i == j ? 1 : 0)); if (rank(zm) == 4) N.reflections++;
            long[][] p = a; int o = 1; while (!Arrays.deepEquals(p, I)) { p = Session85DStrat.mm(p, a); o++; need(o <= 30, "element order"); } N.orderHist[o]++; }
        long s = N.reflections + 2, pr = N.el.size(), disc = s * s - 4 * pr, sq = Math.round(Math.sqrt((double) disc)); if (sq * sq == disc) { N.d1 = (s - sq) / 2; N.d2 = (s + sq) / 2; } else { N.d1 = -1; N.d2 = -1; }
        return N; }); }
    /**
     * [5771, |Z_W(w)| (stored elements), closed under products, inverses present, every element permutes the 240 roots, every element commutes with w, #reflections (rank(z - 1) = 4), d1, d2, d1 d2 == order, MODULO retained (1: G0 realisation not certified)];
     * element orders [15771, order, #elements]; sha48 of the sorted element list [25771, sha48]. []
     */
    public static RationalMatrix thetaNormaliser86(RationalVector v) { noArg(ints(v, "theta-normaliser-86 takes []"), "theta-normaliser-86"); return Session77Base.cached("s86norm", () -> { Session69Certificates.Table t = table(); Norm N = norm();
        t.row(5771, N.el.size(), N.closed, N.inverses, N.rootPerm, N.commute, N.reflections, N.d1, N.d2, N.d1 * N.d2 == N.el.size(), 1);
        for (int o = 1; o <= 30; o++) if (N.orderHist[o] > 0) t.row(15771, o, N.orderHist[o]);
        List<String> ks = new ArrayList<>(); for (long[][] z : N.el) ks.add(Arrays.deepToString(z)); Collections.sort(ks); t.row(25771, sha48(String.join("|", ks))); return t.matrix(); }); }

    // ================================================================== theta-dual-cert-86 (T5772)
    /**
     * Per ambiguous S84 k = 4 candidate [5772, index, d2, exact rank of ad e : g(0,0) -> g(1,2) over Q, #rows of M, #columns of M, dim left kernel, y . rhs (non-zero certifies), #non-zero entries of y, y M == 0 verified, verdict (0 rejected by the dual certificate, 1 certified by an exact triple, -1 undecided)];
     * the integer e and y are hashed [15772, index, sha48(e), sha48(y)]. []
     */
    public static RationalMatrix thetaDualCert86(RationalVector v) { noArg(ints(v, "theta-dual-cert-86 takes []"), "theta-dual-cert-86"); return Session77Base.cached("s86dual", () -> { Session69Certificates.Table t = table(); Session84Chevalley.Alg G = Session84Chevalley.alg(4); Session84Chevalley.Theta T = Session84Chevalley.theta(4);
        for (int idx = 0; idx < T.amb.size(); idx++) { int[] lam = T.amb.get(idx); int r = G.r; List<Integer> s2 = new ArrayList<>(), s0 = new ArrayList<>(), sm = new ArrayList<>(); for (int i = 0; i < r; i++) s0.add(i);
            for (int q = 0; q < G.roots.size(); q++) { int j = Session84Chevalley.val(G.roots.get(q), lam), g = G.grade[q]; if (j == 2 && g == 1) s2.add(r + q); if (j == 0 && g == 0) s0.add(r + q); if (j == -2 && g == -1) sm.add(r + q); }
            Map<Integer, Long> best = null; int bestRank = -1;
            for (int tr = 0; tr < 8 && bestRank < s2.size(); tr++) { Session81Annihilator.Rng rng = new Session81Annihilator.Rng(85000 + 31L * tr + idx); Map<Integer, Long> e = new HashMap<>(); for (int b : s2) { long c = rng.next(-50, 50); if (c == 0) c = 51; e.put(b, c); }
                long[][] A = Session85DStrat.adInt(G, e, s0, s2); Rational[][] Aq = zeros(A.length, s0.size()); for (int i = 0; i < A.length; i++) for (int j = 0; j < s0.size(); j++) Aq[i][j] = R(A[i][j]); int rk = rank(Aq); if (rk > bestRank) { bestRank = rk; best = e; } }
            Rational[] x = Session84Chevalley.corootCoords(G, lam); Rational[][] M = zeros(s0.size(), sm.size()); Map<Integer, Integer> rowIdx = new HashMap<>(); for (int i = 0; i < s0.size(); i++) rowIdx.put(s0.get(i), i);
            for (int c = 0; c < sm.size(); c++) for (Map.Entry<Integer, Long> te : best.entrySet()) for (int[] u : Session84Chevalley.br(G, te.getKey(), sm.get(c))) { Integer rr = rowIdx.get(u[0]); if (rr != null) M[rr][c] = M[rr][c].add(R(te.getValue() * u[1])); }
            Rational[] rhs = new Rational[s0.size()]; Arrays.fill(rhs, Rational.ZERO); for (int i = 0; i < r; i++) rhs[i] = x[i];
            List<Rational[]> left = kernel(tr(M), s0.size()); Rational[] y = null; Rational yr = Rational.ZERO; for (Rational[] k : left) { Rational d = Rational.ZERO; for (int i = 0; i < k.length; i++) d = d.add(k[i].multiply(rhs[i])); if (d.signum() != 0) { y = k; yr = d; break; } }
            boolean verified = false; int nz = 0; if (y != null) { verified = true; for (int c = 0; c < sm.size(); c++) { Rational s = Rational.ZERO; for (int i = 0; i < s0.size(); i++) s = s.add(y[i].multiply(M[i][c])); if (s.signum() != 0) verified = false; } for (Rational q : y) if (q.signum() != 0) nz++; }
            boolean triple = y == null && Session84Chevalley.solveQ(M, rhs) != null; int verdict = bestRank == s2.size() && verified ? 0 : (triple ? 1 : -1);
            t.row(5772, idx, s2.size(), bestRank, s0.size(), sm.size(), left.size(), yr, nz, verified, verdict);
            t.row(15772, idx, sha48(new TreeMap<>(best).toString()), sha48(y == null ? "none" : Arrays.toString(y))); }
        return t.matrix(); }); }

    // ================================================================== k = 5 nilpotent classification (T5773)
    static final class Cls { int[] lam; int orbit; boolean filter, certified, rejected; int d2, d0, dimOrbit; int[] ranks = new int[5]; String how = ""; }
    static final class Nilp { long classes, filtered, certified, rejectedSpan, rejectedOpen, ambiguous, zeroD2; int gOrbits; boolean complete; long millis; List<Cls> chars = new ArrayList<>(); List<Cls> amb = new ArrayList<>(); long[] perOrbit; boolean budget; }
    static long enc(int[] h) { long k = 0; for (int x : h) { need(x >= -128 && x <= 127, "label range"); k = (k << 8) | (x & 0xff); } return k; }
    /** Rigorous Z/5 sl2 filter: on each diagonal c = (2i - j) mod 10 the multiplicities in j are symmetric and unimodal per parity. */
    static boolean sl2Z5(Map<Long, Integer> D) { Map<Integer, TreeMap<Integer, Integer>> diag = new HashMap<>(); for (Map.Entry<Long, Integer> e : D.entrySet()) { int i = (int) (e.getKey() >> 32), j = (int) (long) e.getKey(); diag.computeIfAbsent(Math.floorMod(2 * i - j, 10), z -> new TreeMap<>()).merge(j, e.getValue(), Integer::sum); }
        for (TreeMap<Integer, Integer> m : diag.values()) for (Map.Entry<Integer, Integer> e : m.entrySet()) { int j = e.getKey(); if (!m.getOrDefault(-j, 0).equals(e.getValue())) return false; if (j >= 0 && m.getOrDefault(j + 2, 0) > e.getValue()) return false; } return true; }
    static Map<Long, Integer> bigraded(Session84Chevalley.Alg G, int[] lam) { Map<Long, Integer> D = new HashMap<>(); for (int t = 0; t < G.roots.size(); t++) D.merge(Session84Chevalley.key(G.grade[t], Session84Chevalley.val(G.roots.get(t), lam)), 1, Integer::sum); D.merge(Session84Chevalley.key(0, 0), G.r, Integer::sum); return D; }
    static int D(Map<Long, Integer> D, int i, int j) { int ii = Math.floorMod(i, 5); ii = ii <= 2 ? ii : ii - 5; return D.getOrDefault(Session84Chevalley.key(ii, j), 0); }
    /** Exact orbit dimension and ranks of ad e on g_i -> g_{i+1} from sl2 theory on each diagonal (valid once e, h, f is a homogeneous triple). */
    static void sl2Data(Map<Long, Integer> Dm, Cls c, int minJ, int maxJ) { int z = 0; for (int j = 0; j <= maxJ; j++) z += D(Dm, 0, j) - D(Dm, 1, j + 2); c.dimOrbit = D0(Dm, minJ, maxJ) - z;
        for (int i = 0; i < 5; i++) { int rk = 0; for (int j = minJ; j <= maxJ; j++) rk += j <= -1 ? D(Dm, i, j) : D(Dm, i + 1, j + 2); c.ranks[i] = rk; } }
    static int D0(Map<Long, Integer> Dm, int minJ, int maxJ) { int s = 0; for (int j = minJ; j <= maxJ; j++) s += D(Dm, 0, j); return s; }
    static Cls decide(Session84Chevalley.Alg G, int[] lam, int orbit, long seed) { Cls c = new Cls(); c.lam = lam; c.orbit = orbit; int r = G.r; Map<Long, Integer> Dm = bigraded(G, lam); c.filter = sl2Z5(Dm); if (!c.filter) return c;
        int mn = 0, mx = 0; for (long k : Dm.keySet()) { int j = (int) k; mn = Math.min(mn, j); mx = Math.max(mx, j); }
        boolean zero = true; for (int x : lam) if (x != 0) zero = false; if (zero) { c.certified = true; c.how = "zero"; sl2Data(Dm, c, mn, mx); return c; }
        List<Integer> s2 = new ArrayList<>(), s0 = new ArrayList<>(), sm = new ArrayList<>(); for (int i = 0; i < r; i++) s0.add(i);
        for (int t = 0; t < G.roots.size(); t++) { int j = Session84Chevalley.val(G.roots.get(t), lam), g = G.grade[t]; if (j == 2 && g == 1) s2.add(r + t); if (j == 0 && g == 0) s0.add(r + t); if (j == -2 && g == -1) sm.add(r + t); }
        c.d2 = s2.size(); c.d0 = s0.size(); if (s2.isEmpty() || sm.isEmpty()) { c.rejected = true; c.how = "d2=0"; return c; }
        Rational[] x = Session84Chevalley.corootCoords(G, lam); Rational[] rhs = new Rational[s0.size()]; Arrays.fill(rhs, Rational.ZERO); for (int i = 0; i < r; i++) rhs[i] = x[i]; Map<Integer, Integer> rowIdx = new HashMap<>(); for (int i = 0; i < s0.size(); i++) rowIdx.put(s0.get(i), i);
        for (int attempt = 0; attempt < 4; attempt++) { Session81Annihilator.Rng rng = new Session81Annihilator.Rng(seed + 7919L * attempt); Map<Integer, Long> e = new HashMap<>(); for (int b : s2) { long cc = rng.next(-40, 40); if (cc == 0) cc = 41; e.put(b, cc); }
            long[][] A = Session85DStrat.adInt(G, e, s0, s2); boolean open = false; for (long p : Session85DStrat.PR) if (Session85Base.rankMod(A, s0.size(), p) == s2.size()) { open = true; break; }
            Rational[][] M = zeros(s0.size(), sm.size()); for (int cc = 0; cc < sm.size(); cc++) for (Map.Entry<Integer, Long> te : e.entrySet()) for (int[] u : Session84Chevalley.br(G, te.getKey(), sm.get(cc))) { Integer rr = rowIdx.get(u[0]); if (rr != null) M[rr][cc] = M[rr][cc].add(R(te.getValue() * u[1])); }
            boolean sol = Session84Chevalley.solveQ(M, rhs) != null; if (sol) { c.certified = true; c.how = "triple"; sl2Data(Dm, c, mn, mx); return c; } if (open) { c.rejected = true; c.how = "open"; return c; } }
        List<Rational[]> span = new ArrayList<>(); Map<Integer, Integer> row = new HashMap<>(); for (int i = 0; i < s2.size(); i++) row.put(s2.get(i), i);
        for (int b : s2) for (int y : s0) { Rational[] vv = new Rational[s2.size()]; Arrays.fill(vv, Rational.ZERO); boolean nz = false; for (int[] u : Session84Chevalley.br(G, b, y)) { Integer rr = row.get(u[0]); if (rr != null) { vv[rr] = vv[rr].add(R(u[1])); nz = true; } } if (nz) span.add(vv); }
        if (rankRows(span, s2.size()) < s2.size()) { c.rejected = true; c.how = "span"; } return c; }
    /** W0-classes of W.h by the reflection graph on W0-dominant representatives (fast integer version of Session84Chevalley.w0Classes). */
    static List<int[]> classes(Session84Chevalley.Alg G, int[] lam, int[][] pos, int[][] posPair, int[][] s0, int[][] s0Pair, long bound) { int r = G.r; Map<Long, int[]> seen = new LinkedHashMap<>(); ArrayDeque<int[]> q = new ArrayDeque<>(); int[] s = dom(lam, s0, s0Pair, r); seen.put(enc(s), s); q.add(s);
        while (!q.isEmpty()) { int[] h = q.poll(); for (int b = 0; b < pos.length; b++) { int hb = 0; for (int i = 0; i < r; i++) hb += pos[b][i] * h[i]; if (hb == 0) continue; int[] g = new int[r]; for (int i = 0; i < r; i++) g[i] = h[i] - posPair[b][i] * hb; g = dom(g, s0, s0Pair, r); long k = enc(g); if (!seen.containsKey(k)) { seen.put(k, g); q.add(g); } } if (seen.size() > bound) return null; }
        return new ArrayList<>(seen.values()); }
    static int[] dom(int[] h0, int[][] s0, int[][] s0Pair, int r) { int[] h = h0.clone(); boolean ch = true; int guard = 0; while (ch) { ch = false; for (int b = 0; b < s0.length; b++) { int hb = 0; for (int i = 0; i < r; i++) hb += s0[b][i] * h[i]; if (hb < 0) { for (int i = 0; i < r; i++) h[i] -= s0Pair[b][i] * hb; ch = true; } } need(++guard < 100000, "W0 dominantisation"); } return h; }
    static final long MAX_CLASSES = 3000000L, MAX_MILLIS = 3600_000L;
    static Nilp nilp() { return Session78Base.memo("s86nilp", () -> { long t0 = System.currentTimeMillis(); Session84Chevalley.Alg G = alg5(); int r = G.r; Nilp N = new Nilp(); Session84Chevalley.GOrbits O = Session84Chevalley.gOrbits(4); N.gOrbits = O.chars.size();
        Session84Chevalley.W0 w = Session84Chevalley.w0(G); int[][] pos = w.pos.toArray(new int[0][]), s0 = w.simple0.toArray(new int[0][]); int[][] pp = new int[pos.length][r], sp = new int[s0.length][r];
        for (int b = 0; b < pos.length; b++) for (int i = 0; i < r; i++) pp[b][i] = Session84Chevalley.pair(G, pos[b], i); for (int b = 0; b < s0.length; b++) for (int i = 0; i < r; i++) sp[b][i] = Session84Chevalley.pair(G, s0[b], i);
        ExecutorService ex = Executors.newFixedThreadPool(Math.max(1, Math.min(8, Runtime.getRuntime().availableProcessors()))); List<Future<List<Cls>>> fs = new ArrayList<>(); long[] per = new long[O.chars.size()]; N.perOrbit = per;
        for (int o = 0; o < O.chars.size(); o++) { final int oo = o; fs.add(ex.submit(() -> { List<int[]> cl = classes(G, O.chars.get(oo), pos, pp, s0, sp, MAX_CLASSES); if (cl == null) return null; per[oo] = cl.size(); List<Cls> out = new ArrayList<>();
                for (int[] h : cl) { if (System.currentTimeMillis() - t0 > MAX_MILLIS) return null; out.add(decide(G, h, oo, 86000L + 131L * oo + Arrays.hashCode(h))); } return out; })); }
        boolean ok = true; try { for (Future<List<Cls>> f : fs) { List<Cls> L = f.get(); if (L == null) { ok = false; continue; } for (Cls c : L) { N.classes++; if (!c.filter) continue; N.filtered++; if (c.certified) { N.certified++; N.chars.add(c); } else if (c.rejected) { if (c.how.equals("span")) N.rejectedSpan++; else if (c.how.equals("open")) N.rejectedOpen++; else N.zeroD2++; } else { N.ambiguous++; N.amb.add(c); } } } }
        catch (Exception e) { throw new IllegalStateException(e); } finally { ex.shutdown(); }
        long total = 0; for (long x : per) total += x; N.budget = ok && total <= MAX_CLASSES; N.complete = N.budget && N.ambiguous == 0; N.millis = System.currentTimeMillis() - t0;
        N.chars.sort((a, b) -> { if (a.dimOrbit != b.dimOrbit) return Integer.compare(a.dimOrbit, b.dimOrbit); for (int i = 0; i < a.lam.length; i++) if (a.lam[i] != b.lam[i]) return Integer.compare(a.lam[i], b.lam[i]); return 0; }); return N; }); }
    /**
     * [5773, #G-level characteristics (E8), #W0-classes enumerated, #passing the Z/5 sl2 filter, #certified (exact triples, incl. 0), #rejected by proper span, #rejected at an open-orbit e, #rejected d2 = 0, #ambiguous, complete flag, within budget, wall ms (informative)];
     * per certified class [15773, index, orbit dimension, ranks of ad e on g_0..g_4 (5), G-orbit index, sha48(lambda)]; distribution [25773, orbit dimension, #classes]; sha48 of the certified list [35773, sha48]; dims [45773, dim g0, dim g1, dim g2, dim g-2, dim g-1]. []
     */
    public static RationalMatrix thetaNilp86(RationalVector v) { noArg(ints(v, "theta-nilp-86 takes []"), "theta-nilp-86"); return Session77Base.cached("s86nilpm", () -> { Session69Certificates.Table t = table(); Nilp N = nilp();
        t.row(5773, N.gOrbits, N.classes, N.filtered, N.certified, N.rejectedSpan, N.rejectedOpen, N.zeroD2, N.ambiguous, N.complete, N.budget, N.millis);
        TreeMap<Integer, Integer> dist = new TreeMap<>(); List<String> ks = new ArrayList<>(); for (int i = 0; i < N.chars.size(); i++) { Cls c = N.chars.get(i); dist.merge(c.dimOrbit, 1, Integer::sum); ks.add(Arrays.toString(c.lam));
            t.row(15773, i, c.dimOrbit, c.ranks[0], c.ranks[1], c.ranks[2], c.ranks[3], c.ranks[4], c.orbit, sha48(Arrays.toString(c.lam))); }
        for (Map.Entry<Integer, Integer> e : dist.entrySet()) t.row(25773, e.getKey(), e.getValue()); Collections.sort(ks); t.row(35773, sha48(String.join("|", ks)));
        Session84Chevalley.Alg G = alg5(); int[] d = new int[5]; for (int g : G.grade) d[g + 2]++; d[2] += G.r; t.row(45773, d[2], d[3], d[4], d[0], d[1]); return t.matrix(); }); }

    // ================================================================== theta-mixed-86 (T5774, T5776)
    /** [5774, nilpotent classification complete, mixed orbits computed (0), j-invariant separation decided (0), status (3 BLOCKED_WITH_EXACT_REASON: no native algorithm for the Z_G0(s)-orbits on the graded centralisers over the strata of c/W)]; component groups [5776, computed (0), status 3]. [] */
    public static RationalMatrix thetaMixed86(RationalVector v) { noArg(ints(v, "theta-mixed-86 takes []"), "theta-mixed-86"); return Session77Base.cached("s86mixed", () -> { Session69Certificates.Table t = table(); Nilp N = nilp(); t.row(5774, N.complete, 0, 0, 3); t.row(5776, 0, 3); return t.matrix(); }); }

    // ================================================================== orbit-closure-86 (T5775)
    static List<Cls> zClasses(int k) { Session84Chevalley.Alg G = Session84Chevalley.alg(k); List<Cls> out = new ArrayList<>(); for (int[] lam : Session84Chevalley.theta(k).chars) { Cls c = new Cls(); c.lam = lam; Map<Long, Integer> Dm = new HashMap<>();
            for (int q = 0; q < G.roots.size(); q++) Dm.merge(Session84Chevalley.key(G.grade[q], Session84Chevalley.val(G.roots.get(q), lam)), 1, Integer::sum); Dm.merge(Session84Chevalley.key(0, 0), G.r, Integer::sum);
            int mn = 0, mx = 0, gmn = 0, gmx = 0; for (long key : Dm.keySet()) { int j = (int) key, i = (int) (key >> 32); mn = Math.min(mn, j); mx = Math.max(mx, j); gmn = Math.min(gmn, i); gmx = Math.max(gmx, i); }
            int z = 0, d0 = 0; for (int j = mn; j <= mx; j++) d0 += Dm.getOrDefault(Session84Chevalley.key(0, j), 0); for (int j = 0; j <= mx; j++) z += Dm.getOrDefault(Session84Chevalley.key(0, j), 0) - Dm.getOrDefault(Session84Chevalley.key(1, j + 2), 0); c.dimOrbit = d0 - z;
            c.ranks = new int[gmx - gmn + 1]; for (int i = gmn; i <= gmx; i++) { int rk = 0; for (int j = mn; j <= mx; j++) rk += j <= -1 ? Dm.getOrDefault(Session84Chevalley.key(i, j), 0) : Dm.getOrDefault(Session84Chevalley.key(i + 1, j + 2), 0); c.ranks[i - gmn] = rk; } out.add(c); }
        return out; }
    static boolean leq(Cls a, Cls b) { if (a.dimOrbit > b.dimOrbit) return false; for (int i = 0; i < a.ranks.length; i++) if (a.ranks[i] > b.ranks[i]) return false; return true; }
    /** Per k [5775, k, #classes in the closed list, #ordered pairs (a, b), a != b, satisfying the necessary condition a <= b (dim and every rank of ad e), #Hasse covers of that relation, #pairs with equal invariants (not separated), sufficiency certified (0)]; k = 5 only if the nilpotent classification is complete (else status row [5775, 5, -1, ...]). [] */
    public static RationalMatrix orbitClosure86(RationalVector v) { noArg(ints(v, "orbit-closure-86 takes []"), "orbit-closure-86"); return Session77Base.cached("s86closure", () -> { Session69Certificates.Table t = table();
        for (int k = 1; k <= 5; k++) { List<Cls> L; if (k <= 4) L = zClasses(k); else { Nilp N = nilp(); if (!N.complete) { t.row(5775, 5, -1, -1, -1, -1, 0); continue; } L = N.chars; }
            int n = L.size(); boolean[][] le = new boolean[n][n]; long pairs = 0, eqInv = 0; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) if (a != b && leq(L.get(a), L.get(b))) { le[a][b] = true; pairs++; if (leq(L.get(b), L.get(a))) eqInv++; }
            long covers = 0; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { if (!le[a][b] || le[b][a]) continue; boolean cov = true; for (int c = 0; c < n && cov; c++) if (c != a && c != b && le[a][c] && le[c][b] && !le[c][a] && !le[b][c]) cov = false; if (cov) covers++; }
            t.row(5775, k, n, pairs, covers, eqInv / 2, 0); }
        return t.matrix(); }); }
}
