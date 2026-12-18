package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;
import static mathematics.jordan.Session77Base.*;

/**
 * Session 84 Stream D (T5456-T5475; PR-B84 theta_characteristics, AD-42, AD-50): the native Chevalley bracket on the Session 83 root data and D-STRAT by
 * Vinberg characteristics.
 * <p><b>Bracket (T5456).</b> The root systems roots(k), k = 1..4 (D5, E6, E7, E8; Session 83 reflection closure, I84 item 8) are rewritten in simple-root
 * coordinates. With the bimultiplicative sign cocycle eps(a_i, a_j) = -1 if i = j or (i &lt; j and A_ij = -1), +1 otherwise (Frenkel-Kac; Kac, Infinite-dimensional
 * Lie algebras 7.8), the bracket is [h, e_a] = a(h) e_a, [e_a, e_-a] = -h_a, [e_a, e_b] = eps(a, b) e_{a+b} if a + b is a root, 0 otherwise. Antisymmetry and the
 * Jacobi identity are checked on every unordered triple of distinct basis elements (exhaustive, exact integers).
 * <p><b>Characteristics (T5457-T5458).</b> Nilpotent G-orbits: every dominant labelling h in {0,1,2}^r is tested (Dynkin); a labelling is certified by an explicit
 * integer e in g(h,2) and an exact rational f in g(h,-2) with [e, f] = h. Theta level (Z-grading by d = grade): candidates are the W0-classes of W.h_O, enumerated by
 * a reflection graph on W0-dominant representatives (W0 = Weyl group of the grade-0 roots). A candidate is rejected rigorously by the bigraded sl2 condition
 * (on each diagonal 2i - j = c the dimensions are symmetric and unimodal), certified positively by an exact triple, otherwise screened over F_p; survivors of the
 * rigorous filter that fail every screen are counted as AMBIGUOUS. By Vinberg's theorem the G0-orbits of nilpotent e in g1 correspond bijectively to the W0-classes
 * of their characteristics; for a Z-grading every element of g1 is nilpotent, so the count is the number of G0-orbits on g1.
 * <p><b>k = 5 (T5459).</b> The Z/5 grading is derived from Kac coordinates (the mark-5 node of the extended E8 diagram of roots(4)); g0 and g_i dimensions, the
 * identification of g1 by weight multiplicities and the Cartan-subspace dimension at a pseudo-random point (NUMERICAL) are computed; the little Weyl group is
 * BLOCKED_WITH_EXACT_REASON (no native normaliser algorithm).
 */
public final class Session84Chevalley {
    private Session84Chevalley() {}
    static final long P = 2147483647L;

    // ---------------------------------------------------------------------------------------------------------------- root data in simple coordinates
    static final class Alg { int k, r, n; int[][] A; List<int[]> roots = new ArrayList<>(); Map<String, Integer> idx = new HashMap<>(); int[] grade; boolean[] epsNeg; List<Rational[]> orig = new ArrayList<>(); int[] height;
        int root(int[] c) { Integer i = idx.get(Arrays.toString(c)); return i == null ? -1 : i; } }
    static Alg alg(int k) { return Session78Base.memo("s84alg" + k, () -> { Session83Theta.Roots R = Session83Theta.roots(k); Alg G = new Alg(); G.k = k; G.r = R.simple.size(); int r = G.r;
        G.A = new int[r][r]; Rational[][] Am = new Rational[r][r]; for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) { Rational b = Session83Theta.B(R.simple.get(i), R.simple.get(j), k); need(b.denominator().intValue() == 1, "integral Cartan"); G.A[i][j] = b.numerator().intValue(); Am[i][j] = b; }
        G.grade = new int[R.roots.size()]; G.height = new int[R.roots.size()];
        for (Rational[] a : R.roots) { Rational[] rhs = new Rational[r]; for (int i = 0; i < r; i++) rhs[i] = Session83Theta.B(a, R.simple.get(i), k); Rational[] c = Session83Theta.solve(Am, rhs).x; int[] ci = new int[r]; int h = 0;
            for (int i = 0; i < r; i++) { need(c[i].denominator().intValue() == 1, "integral simple coordinates"); ci[i] = c[i].numerator().intValue(); h += ci[i]; } G.idx.put(Arrays.toString(ci), G.roots.size()); G.grade[G.roots.size()] = Session83Theta.grade(a); G.height[G.roots.size()] = h; G.roots.add(ci); G.orig.add(a); }
        G.n = r + G.roots.size(); G.epsNeg = new boolean[r * r]; for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) G.epsNeg[i * r + j] = i == j || (i < j && G.A[i][j] == -1);
        for (int[] c : G.roots) { boolean pos = true, neg = true; for (int x : c) { if (x < 0) pos = false; if (x > 0) neg = false; } need(pos || neg, "every root positive or negative in the simple system"); }
        return G; }); }
    static int eps(Alg G, int[] a, int[] b) { int s = 0; for (int i = 0; i < G.r; i++) if (a[i] != 0) for (int j = 0; j < G.r; j++) if (b[j] != 0 && G.epsNeg[i * G.r + j]) s += a[i] * b[j]; return (s & 1) == 0 ? 1 : -1; }
    static int pair(Alg G, int[] a, int i) { int s = 0; for (int j = 0; j < G.r; j++) s += a[j] * G.A[j][i]; return s; } // a(h_i) = <a, a_i>
    /** Bracket of basis elements as a sparse vector {index -&gt; coefficient}. */
    static int[][] br(Alg G, int x, int y) { int r = G.r;
        if (x < r && y < r) return new int[0][];
        if (x < r) { int c = pair(G, G.roots.get(y - r), x); return c == 0 ? new int[0][] : new int[][]{{y, c}}; }
        if (y < r) { int c = pair(G, G.roots.get(x - r), y); return c == 0 ? new int[0][] : new int[][]{{x, -c}}; }
        int[] a = G.roots.get(x - r), b = G.roots.get(y - r); int[] s = new int[r]; boolean zero = true; for (int i = 0; i < r; i++) { s[i] = a[i] + b[i]; if (s[i] != 0) zero = false; }
        if (zero) { List<int[]> o = new ArrayList<>(); for (int i = 0; i < r; i++) if (a[i] != 0) o.add(new int[]{i, -a[i]}); return o.toArray(new int[0][]); }
        int t = G.root(s); if (t < 0) return new int[0][]; return new int[][]{{r + t, eps(G, a, b)}}; }
    static Map<Integer, Long> brv(Alg G, int x, Map<Integer, Long> v) { Map<Integer, Long> o = new HashMap<>(); for (Map.Entry<Integer, Long> e : v.entrySet()) for (int[] t : br(G, x, e.getKey())) o.merge(t[0], t[1] * e.getValue(), Long::sum); o.values().removeIf(z -> z == 0); return o; }
    static Map<Integer, Long> one(int[][] s) { Map<Integer, Long> o = new HashMap<>(); for (int[] t : s) o.merge(t[0], (long) t[1], Long::sum); o.values().removeIf(z -> z == 0); return o; }
    /** [#basis triples checked, #Jacobi failures, #antisymmetry failures, #pairs] (exhaustive over unordered triples of distinct basis elements). */
    static long[] jacobi(Alg G) { long fails = 0, anti = 0, tr = 0, pairs = 0; int n = G.n;
        int[][][][] B = new int[n][n][][]; for (int x = 0; x < n; x++) for (int y = 0; y < n; y++) B[x][y] = br(G, x, y);
        for (int x = 0; x < n; x++) for (int y = x; y < n; y++) { pairs++; Map<Integer, Long> a = one(B[x][y]), b = one(B[y][x]); b.replaceAll((q, v) -> -v); if (!a.equals(b)) anti++; }
        for (int x = 0; x < n; x++) for (int y = x + 1; y < n; y++) { int[][] xy = B[x][y]; for (int z = y + 1; z < n; z++) { tr++; long[] acc = null; Map<Integer, Long> s = new HashMap<>();
                    for (int[] t : B[y][z]) for (int[] u : B[x][t[0]]) s.merge(u[0], (long) t[1] * u[1], Long::sum);
                    for (int[] t : B[z][x]) for (int[] u : B[y][t[0]]) s.merge(u[0], (long) t[1] * u[1], Long::sum);
                    for (int[] t : xy) for (int[] u : B[z][t[0]]) s.merge(u[0], (long) t[1] * u[1], Long::sum);
                    for (long v : s.values()) if (v != 0) { fails++; break; } } }
        return new long[]{tr, fails, anti, pairs}; }

    // ---------------------------------------------------------------------------------------------------------------- linear algebra on root-vector spaces
    /** Matrix (mod p or exact) of ad e restricted to a source list of basis indices, with rows indexed by a target list. e given as {basis index -&gt; integer coefficient}. */
    static long[][] adMod(Alg G, Map<Integer, Long> e, int[] src, int[] tgt) { Map<Integer, Integer> row = new HashMap<>(); for (int i = 0; i < tgt.length; i++) row.put(tgt[i], i); long[][] M = new long[tgt.length][src.length];
        for (int c = 0; c < src.length; c++) for (Map.Entry<Integer, Long> t : e.entrySet()) for (int[] u : br(G, t.getKey(), src[c])) { Integer rr = row.get(u[0]); if (rr == null) continue; M[rr][c] = Math.floorMod(M[rr][c] + Math.floorMod(t.getValue() * u[1], P), P); }
        return M; }
    static int rankMod(long[][] M, int cols) { long[][] m = new long[M.length][]; for (int i = 0; i < M.length; i++) m[i] = M[i].clone(); int r = 0;
        for (int c = 0; c < cols && r < m.length; c++) { int pv = -1; for (int i = r; i < m.length; i++) if (m[i][c] != 0) { pv = i; break; } if (pv < 0) continue; long[] t = m[pv]; m[pv] = m[r]; m[r] = t; long iv = inv(m[r][c]);
            for (int j = c; j < cols; j++) m[r][j] = m[r][j] * iv % P; for (int i = 0; i < m.length; i++) if (i != r && m[i][c] != 0) { long q = m[i][c]; for (int j = c; j < cols; j++) m[i][j] = Math.floorMod(m[i][j] - q * m[r][j] % P, P); } r++; }
        return r; }
    static long inv(long a) { long r = 1, b = Math.floorMod(a, P), e = P - 2; while (e > 0) { if ((e & 1) == 1) r = r * b % P; b = b * b % P; e >>= 1; } return r; }
    /** Solvability of M x = v over F_p. */
    static boolean solvableMod(long[][] M, long[] v, int cols) { long[][] aug = new long[M.length][cols + 1]; for (int i = 0; i < M.length; i++) { System.arraycopy(M[i], 0, aug[i], 0, cols); aug[i][cols] = Math.floorMod(v[i], P); } return rankMod(M, cols) == rankMod(aug, cols + 1); }
    /** Exact solvability over Q (Rational elimination); returns a solution or null. */
    static Rational[] solveQ(Rational[][] M, Rational[] v) { int R = M.length, C = M[0].length; Rational[][] m = new Rational[R][C + 1]; for (int i = 0; i < R; i++) { System.arraycopy(M[i], 0, m[i], 0, C); m[i][C] = v[i]; }
        int r = 0; int[] pc = new int[C]; Arrays.fill(pc, -1);
        for (int c = 0; c < C && r < R; c++) { int pv = -1; for (int i = r; i < R; i++) if (m[i][c].signum() != 0) { pv = i; break; } if (pv < 0) continue; Rational[] t = m[pv]; m[pv] = m[r]; m[r] = t; Rational iv = Rational.ONE.divide(m[r][c]);
            for (int j = c; j <= C; j++) m[r][j] = m[r][j].multiply(iv); for (int i = 0; i < R; i++) if (i != r && m[i][c].signum() != 0) { Rational q = m[i][c]; for (int j = c; j <= C; j++) m[i][j] = m[i][j].subtract(q.multiply(m[r][j])); } pc[c] = r; r++; }
        for (int i = r; i < R; i++) if (m[i][C].signum() != 0) return null;
        Rational[] x = new Rational[C]; Arrays.fill(x, Rational.ZERO); for (int c = 0; c < C; c++) if (pc[c] >= 0) x[c] = m[pc[c]][C]; return x; }

    // ---------------------------------------------------------------------------------------------------------------- characteristics
    /** h given by its values lambda_i = a_i(h) on the simple roots; a(h) = sum c_i lambda_i. */
    static int val(int[] c, int[] lam) { int s = 0; for (int i = 0; i < c.length; i++) s += c[i] * lam[i]; return s; }
    /** h in coroot coordinates x (h = sum x_i h_i), from A^T x = lambda (A symmetric). */
    static Rational[] corootCoords(Alg G, int[] lam) { Rational[][] Am = new Rational[G.r][G.r]; Rational[] rhs = new Rational[G.r]; for (int i = 0; i < G.r; i++) { for (int j = 0; j < G.r; j++) Am[i][j] = Rational.of(G.A[j][i]); rhs[i] = Rational.of(lam[i]); } return Session83Theta.solve(Am, rhs).x; }
    static final class Test { boolean filterOk, certified, screenedPass; int d2, d0; String e = ""; }
    /** Test whether h (values lam) is the characteristic of a homogeneous sl2-triple with e in degree gE (Integer.MIN_VALUE: ungraded, G-level). */
    static Test test(Alg G, int[] lam, boolean graded, long seed) { Test T = new Test(); int r = G.r;
        // bigraded dimensions D(i, j)
        Map<Long, Integer> D = new HashMap<>(); for (int t = 0; t < G.roots.size(); t++) { int i = graded ? G.grade[t] : 0, j = val(G.roots.get(t), lam); D.merge(key(i, j), 1, Integer::sum); } D.merge(key(0, 0), r, Integer::sum);
        T.filterOk = sl2Condition(D, graded); List<Integer> s2 = new ArrayList<>(), s0 = new ArrayList<>(), sm = new ArrayList<>(); for (int i = 0; i < r; i++) s0.add(i);
        for (int t = 0; t < G.roots.size(); t++) { int j = val(G.roots.get(t), lam), g = G.grade[t];
            if (j == 2 && (!graded || g == 1)) s2.add(r + t); if (j == 0 && (!graded || g == 0)) s0.add(r + t); if (j == -2 && (!graded || g == -1)) sm.add(r + t); }
        T.d2 = s2.size(); T.d0 = s0.size(); boolean zero = true; for (int x : lam) if (x != 0) zero = false;
        if (zero) { T.certified = true; T.screenedPass = true; return T; } if (!T.filterOk || s2.isEmpty()) return T;
        int[] S2 = ints(s2), S0 = ints(s0), SM = ints(sm); Rational[] x = corootCoords(G, lam);
        for (int attempt = 0; attempt < 4 && !T.certified; attempt++) { Session81Annihilator.Rng rng = new Session81Annihilator.Rng(seed + attempt); Map<Integer, Long> e = new HashMap<>(); for (int b : S2) { long c = rng.next(-6, 6); if (c == 0) c = 7; e.put(b, c); }
            long[][] Mf = adMod(G, e, SM, S0); long[] hv = new long[S0.length]; boolean bad = false; for (int i = 0; i < r; i++) { Rational q = x[i]; hv[i] = Math.floorMod(q.numerator().longValue() % P * inv(q.denominator().longValue() % P), P); }
            if (!solvableMod(Mf, hv, SM.length)) continue; T.screenedPass = true;
            // exact certificate
            Rational[][] M = new Rational[S0.length][SM.length]; for (Rational[] row : M) Arrays.fill(row, Rational.ZERO); Map<Integer, Integer> rowIdx = new HashMap<>(); for (int i = 0; i < S0.length; i++) rowIdx.put(S0[i], i);
            for (int c = 0; c < SM.length; c++) for (Map.Entry<Integer, Long> t : e.entrySet()) for (int[] u : br(G, t.getKey(), SM[c])) { Integer rr = rowIdx.get(u[0]); if (rr != null) M[rr][c] = M[rr][c].add(Rational.of(t.getValue() * u[1])); }
            Rational[] rhs = new Rational[S0.length]; Arrays.fill(rhs, Rational.ZERO); for (int i = 0; i < r; i++) rhs[i] = x[i];
            if (SM.length > 0 && solveQ(M, rhs) != null) { T.certified = true; T.e = e.toString(); } }
        return T; }
    static long key(int i, int j) { return ((long) i << 32) ^ (j & 0xffffffffL); }
    static int[] ints(List<Integer> l) { int[] o = new int[l.size()]; for (int i = 0; i < o.length; i++) o[i] = l.get(i); return o; }
    /** Rigorous necessary condition: on every diagonal c = 2i - j the dimensions D(i, j) form the weight multiplicities of an sl2-module (symmetric, unimodal, one parity). */
    static boolean sl2Condition(Map<Long, Integer> D, boolean graded) { Map<Integer, TreeMap<Integer, Integer>> diag = new HashMap<>();
        for (Map.Entry<Long, Integer> e : D.entrySet()) { int i = (int) (e.getKey() >> 32), j = (int) (long) e.getKey(); int c = graded ? 2 * i - j : 0; diag.computeIfAbsent(c, z -> new TreeMap<>()).merge(j, e.getValue(), Integer::sum); }
        for (TreeMap<Integer, Integer> m : diag.values()) { for (int par = 0; par < 2; par++) { for (Map.Entry<Integer, Integer> e : m.entrySet()) { int j = e.getKey(); if (Math.floorMod(j, 2) != par) continue; if (!m.getOrDefault(-j, 0).equals(e.getValue())) return false;
                    if (j >= 0 && m.getOrDefault(j + 2, 0) > e.getValue()) return false; } } }
        return true; }

    /** G-level nilpotent orbits: dominant labellings in {0,1,2}^r certified as characteristics. Returns list of lam. */
    static final class GOrbits { List<int[]> chars = new ArrayList<>(); int candidates, filtered, certified, ambiguous; }
    static GOrbits gOrbits(int k) { return Session78Base.memo("s84gorb" + k, () -> { Alg G = alg(k); GOrbits O = new GOrbits(); int r = G.r; int tot = 1; for (int i = 0; i < r; i++) tot *= 3;
        for (int c = 0; c < tot; c++) { int[] lam = new int[r]; int z = c; for (int i = 0; i < r; i++) { lam[i] = z % 3; z /= 3; } O.candidates++; Test T = test(G, lam, false, 841);
            if (!T.filterOk) continue; O.filtered++; if (T.certified) { O.certified++; O.chars.add(lam); } else if (T.d2 > 0) O.ambiguous++; }
        return O; }); }

    // ---------------------------------------------------------------------------------------------------------------- W0-classes of W.h
    static final class W0 { List<int[]> simple0 = new ArrayList<>(); List<int[]> pos = new ArrayList<>(); }
    static W0 w0(Alg G) { return Session78Base.memo("s84w0" + G.k, () -> { W0 w = new W0(); List<int[]> pos0 = new ArrayList<>();
        for (int t = 0; t < G.roots.size(); t++) { int[] c = G.roots.get(t); boolean pos = false; for (int x : c) if (x > 0) pos = true; if (pos) w.pos.add(c); }
        // positive grade-0 roots with respect to a generic functional on simple coordinates, then their simple system
        long[] f = new long[G.r]; for (int i = 0; i < G.r; i++) f[i] = 1000L + 37L * i * i + i;
        for (int t = 0; t < G.roots.size(); t++) if (G.grade[t] == 0) { long s = 0; int[] c = G.roots.get(t); for (int i = 0; i < G.r; i++) s += f[i] * c[i]; if (s > 0) pos0.add(c); }
        Set<String> sums = new HashSet<>(); for (int[] a : pos0) for (int[] b : pos0) { int[] s = new int[G.r]; for (int i = 0; i < G.r; i++) s[i] = a[i] + b[i]; sums.add(Arrays.toString(s)); }
        for (int[] a : pos0) if (!sums.contains(Arrays.toString(a))) w.simple0.add(a); return w; }); }
    static int[] reflect(Alg G, int[] lam, int[] beta) { int hb = val(beta, lam); if (hb == 0) return lam; int[] o = new int[G.r]; for (int i = 0; i < G.r; i++) o[i] = lam[i] - pairRoots(G, beta, i) * hb; return o; }
    static int pairRoots(Alg G, int[] beta, int i) { return pair(G, beta, i); } // <a_i, beta> (symmetric)
    static int[] dom0(Alg G, W0 w, int[] lam) { int[] h = lam; boolean ch = true; int guard = 0; while (ch) { ch = false; for (int[] b : w.simple0) if (val(b, h) < 0) { h = reflect(G, h, b); ch = true; } need(++guard < 100000, "W0 dominantisation terminates"); } return h; }
    static List<int[]> w0Classes(Alg G, int[] lam) { W0 w = w0(G); Map<String, int[]> seen = new LinkedHashMap<>(); ArrayDeque<int[]> q = new ArrayDeque<>(); int[] s = dom0(G, w, lam); seen.put(Arrays.toString(s), s); q.add(s);
        while (!q.isEmpty()) { int[] h = q.poll(); for (int[] b : w.pos) { if (val(b, h) == 0) continue; int[] g = dom0(G, w, reflect(G, h, b)); String kk = Arrays.toString(g); if (!seen.containsKey(kk)) { seen.put(kk, g); q.add(g); } } need(seen.size() <= 3000000, "class bound"); }
        return new ArrayList<>(seen.values()); }
    static final class Theta { int k, gOrbits, candidates, filtered, certified, ambiguous, nonzeroG1; List<int[]> chars = new ArrayList<>(), amb = new ArrayList<>(), ambDims = new ArrayList<>(); long classesTotal; int extraCertified, extraFailed; }
    static Theta theta(int k) { return Session78Base.memo("s84theta" + k, () -> { Alg G = alg(k); Theta T = new Theta(); T.k = k; GOrbits O = gOrbits(k); T.gOrbits = O.certified;
        for (int[] lam : O.chars) { List<int[]> cl = w0Classes(G, lam); T.classesTotal += cl.size();
            for (int[] h : cl) { T.candidates++; Test t = test(G, h, true, 841); if (!t.filterOk) continue; boolean zero = true; for (int x : h) if (x != 0) zero = false; if (!zero && t.d2 == 0) continue; T.filtered++;
                if (t.certified) { T.certified++; T.chars.add(h); } else { T.ambiguous++; T.amb.add(h); Test x = test(G, h, true, 9001); if (x.certified) T.extraCertified++; else T.extraFailed++; T.ambDims.add(new int[]{t.d2, t.d0}); } } }
        return T; }); }

    // ---------------------------------------------------------------------------------------------------------------- graded structure (T5396, T5456)
    /** Z-graded dimensions by d-degree, the minimal order m of a Z/m grading with the same g0 and g1, and the bracket degree rule check. */
    static long[] graded(Alg G) { int max = 0; for (int g : G.grade) max = Math.max(max, Math.abs(g)); long[] dims = new long[2 * max + 1]; dims[max] += G.r; for (int g : G.grade) dims[g + max]++;
        long bad = 0; for (int x = 0; x < G.n; x++) for (int y = 0; y < G.n; y++) { int gx = x < G.r ? 0 : G.grade[x - G.r], gy = y < G.r ? 0 : G.grade[y - G.r]; for (int[] t : br(G, x, y)) { int gt = t[0] < G.r ? 0 : G.grade[t[0] - G.r]; if (gt != gx + gy) bad++; } }
        int m = 2; for (; m < 50; m++) { boolean ok = true; for (int j = -max; j <= max; j++) { if (j == 1 || dims[j + max] == 0) continue; if (Math.floorMod(j - 1, m) == 0) ok = false; } for (int j = -max; j <= max; j++) if (j != 0 && dims[j + max] > 0 && Math.floorMod(j, m) == 0) ok = false; if (ok) break; }
        long[] o = new long[dims.length + 3]; System.arraycopy(dims, 0, o, 0, dims.length); o[dims.length] = max; o[dims.length + 1] = m; o[dims.length + 2] = bad; return o; }
    /** dim [g0, g0] and dim of the centre of g0 (exact). */
    static int[] g0Structure(Alg G) { List<Integer> b0 = new ArrayList<>(); for (int i = 0; i < G.r; i++) b0.add(i); for (int t = 0; t < G.roots.size(); t++) if (G.grade[t] == 0) b0.add(G.r + t);
        Map<Integer, Integer> pos = new HashMap<>(); for (int i = 0; i < b0.size(); i++) pos.put(b0.get(i), i); int d = b0.size(); List<Object[]> rows = new ArrayList<>();
        for (int x : b0) for (int y : b0) { Object[] v = Session82Rho.zeros(Session82Rho.QQ, d); boolean nz = false; for (int[] t : br(G, x, y)) { v[pos.get(t[0])] = Rational.of(t[1]); nz = true; } if (nz) rows.add(v); }
        int derived = Session82Rho.rank(Session82Rho.QQ, rows, d);
        // centre: z with [z, b] = 0 for all b in g0: linear in z's coordinates
        List<Object[]> eq = new ArrayList<>(); for (int b : b0) { Rational[][] cols = new Rational[d][d]; for (Rational[] c : cols) Arrays.fill(c, Rational.ZERO); for (int zi = 0; zi < d; zi++) for (int[] t : br(G, b0.get(zi), b)) cols[pos.get(t[0])][zi] = cols[pos.get(t[0])][zi].add(Rational.of(t[1]));
            for (Rational[] c : cols) { Object[] o = new Object[d]; System.arraycopy(c, 0, o, 0, d); eq.add(o); } }
        int centre = Session82Rho.kernel(Session82Rho.QQ, eq, d).size(); return new int[]{d, derived, centre}; }

    // ---------------------------------------------------------------------------------------------------------------- operations
    /**
     * T5456 ({@code CCDRFinitePath.chevalley-84}). Input [mode].
     * <pre>
     * mode 0: per k = 1..4: 15456: [k, rank, dim g, #roots, #unordered basis triples checked, #Jacobi failures, #antisymmetry failures, #nonzero structure constants g1 x g-1 -&gt; g0, #nonzero g1 x g1 -&gt; g2,
     *         flag(every root positive or negative), #pairs checked]; 5456: [#k with 0 failures]
     * mode 1 (T5396): per k: 15396: [k, max |degree| D, dim g_{-D}, ..., dim g_D (padded to 11 entries, D &lt;= 5), sum, minimal order m of a Z/m grading with the same g0, g1, #bracket degree violations, dim g0, dim [g0,g0], dim centre(g0)]
     * </pre>
     */
    public static RationalMatrix chevalley84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s84chev" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int ok = 0;
            for (int k = 1; k <= 4; k++) { Alg G = alg(k);
                if (a[0] == 0) { long[] j = jacobi(G); long c11 = 0, c12 = 0; for (int x = G.r; x < G.n; x++) for (int y = G.r; y < G.n; y++) { int gx = G.grade[x - G.r], gy = G.grade[y - G.r]; int nz = br(G, x, y).length; if (gx == 1 && gy == -1) c11 += nz; if (gx == 1 && gy == 1) c12 += nz; }
                    t.row(15456, k, G.r, G.n, G.roots.size(), j[0], j[1], j[2], c11, c12, true, j[3]); if (j[1] == 0 && j[2] == 0) ok++; }
                else { long[] g = graded(G); int D = (int) g[g.length - 3]; Object[] row = new Object[18]; row[0] = k; row[1] = D; long sum = 0; for (int i = 0; i < 11; i++) { long v = i < 2 * D + 1 ? g[i] : 0; row[2 + i] = v; sum += v; } row[13] = sum; row[14] = g[g.length - 2]; row[15] = g[g.length - 1];
                    int[] s = g0Structure(G); Object[] r2 = Arrays.copyOf(row, 19); r2[16] = s[0]; r2[17] = s[1]; r2[18] = s[2]; t.row(15396, r2); ok++; } }
            t.row(a[0] == 0 ? 5456 : 5396, ok); return t.matrix(); });
    }

    /**
     * T5457-T5458 ({@code CCDRFinitePath.theta-char-84}). Input [k] (1..4).
     * <pre>
     * 15457: [k, #G-level labellings tested (3^r), #passing the rigorous sl2 filter, #G-orbits certified (exact triples), #G-level ambiguous]
     * 25457: [k, #W0-classes of W.h_O enumerated (all orbits), #theta candidates passing the filter, #theta characteristics certified (exact triples; incl. 0), #ambiguous,
     *         completeness flag (ambiguous = 0), #full-rank orbits by difference with k - 1, sha48 of the certified list]
 * 35457: per AMBIGUOUS candidate (passes the rigorous filter, fails the four preregistered F_p screens, seeds 841..844): [k, i, sha48 of h, dim g1(h,2), dim g0(h,0),
 *         #ambiguous certified by the post-hoc extra screens (seeds 9001..9004; diagnostic only, does not change the preregistered count), #ambiguous failing them]
     * </pre>
     */
    public static RationalMatrix thetaChar84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [k 1..4]"); if (a[0] < 1 || a[0] > 4) throw MathFailure.invalid("k 1..4");
        return cached("s84thc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); GOrbits O = gOrbits(a[0]); Theta T = theta(a[0]);
            t.row(15457, a[0], O.candidates, O.filtered, O.certified, O.ambiguous);
            StringBuilder b = new StringBuilder(); List<String> ks = new ArrayList<>(); for (int[] h : T.chars) ks.add(Arrays.toString(h)); Collections.sort(ks); for (String s : ks) b.append(s).append(';');
            long prev = a[0] == 1 ? 1 : theta(a[0] - 1).certified; t.row(25457, a[0], T.classesTotal, T.filtered, T.certified, T.ambiguous, T.ambiguous == 0, T.certified - prev, Session82Selector.hash48(Session82Selector.sha(b.toString())));
            for (int i = 0; i < T.amb.size(); i++) t.row(35457, a[0], i, Session82Selector.hash48(Session82Selector.sha(Arrays.toString(T.amb.get(i)))), T.ambDims.get(i)[0], T.ambDims.get(i)[1], T.extraCertified, T.extraFailed);
            return t.matrix(); });
    }
    /** Ambiguous candidates of theta(k) as strings (for the evidence export). */
    static List<String> ambiguous(int k) { List<String> o = new ArrayList<>(); for (int[] h : theta(k).amb) o.add(Arrays.toString(h)); return o; }

    // ---------------------------------------------------------------------------------------------------------------- extended diagram, Kac coordinates
    static final class Ext { int[] theta; int[] marks; }
    static Ext ext(Alg G) { Ext e = new Ext(); int best = -1; for (int t = 0; t < G.roots.size(); t++) if (best < 0 || G.height[t] > G.height[best]) best = t; e.theta = G.roots.get(best); e.marks = e.theta.clone(); return e; }
    /** Maximal-rank subsystem obtained by deleting node i (mark m_i &gt; 1) of the extended diagram: roots with c_i = 0 mod m_i; components by (#roots, rank). */
    static List<int[]> components(Alg G, List<Integer> sub) { List<int[]> comps = new ArrayList<>(); boolean[] used = new boolean[sub.size()];
        for (int s = 0; s < sub.size(); s++) { if (used[s]) continue; List<Integer> comp = new ArrayList<>(); ArrayDeque<Integer> q = new ArrayDeque<>(); q.add(s); used[s] = true;
            while (!q.isEmpty()) { int x = q.poll(); comp.add(sub.get(x)); for (int y = 0; y < sub.size(); y++) if (!used[y] && ip(G, G.roots.get(sub.get(x)), G.roots.get(sub.get(y))) != 0) { used[y] = true; q.add(y); } }
            List<Object[]> rows = new ArrayList<>(); for (int c : comp) { Object[] o = new Object[G.r]; for (int i = 0; i < G.r; i++) o[i] = Rational.of(G.roots.get(c)[i]); rows.add(o); }
            comps.add(new int[]{comp.size(), Session82Rho.rank(Session82Rho.QQ, rows, G.r)}); }
        comps.sort((x, y) -> y[0] != x[0] ? y[0] - x[0] : y[1] - x[1]); return comps; }
    static int ip(Alg G, int[] a, int[] b) { int s = 0; for (int i = 0; i < G.r; i++) for (int j = 0; j < G.r; j++) s += a[i] * G.A[i][j] * b[j]; return s; }
    static String type(int roots, int rank) { if (roots == rank * (rank + 1)) return "A" + rank; if (rank >= 4 && roots == 2 * rank * (rank - 1)) return "D" + rank; if (rank == 6 && roots == 72) return "E6"; if (rank == 7 && roots == 126) return "E7"; if (rank == 8 && roots == 240) return "E8"; return "?" + roots + "/" + rank; }
    static String typeCode(List<int[]> comps) { StringBuilder b = new StringBuilder(); for (int[] c : comps) b.append(b.length() > 0 ? "x" : "").append(type(c[0], c[1])); return b.toString(); }
    /** Grade counts c_i mod m. */
    static int[] modCounts(Alg G, int i, int m) { int[] o = new int[m]; for (int[] c : G.roots) o[Math.floorMod(c[i], m)]++; return o; }

    /**
     * T5459 ({@code CCDRFinitePath.theta-z5-84}). Input [mode].
     * <pre>
     * mode 0 (Kac coordinates of E8 = roots(4), T5400/T5459): per node i: 15459: [i, mark m_i, #roots of the subsystem (c_i = 0 mod m_i), #components, roots and rank of the first three components, grade counts c_i mod m_i for residues 0..5]
     * mode 1 (Z/5, T5459): 25459: [node, m = 5, dim g0, dim g1, dim g2, dim g3, dim g4, sum, #distinct weights of g1 on component 1, multiplicity, #distinct on component 2, multiplicity,
     *         generic orbit dimension of G0 on g1 at a pseudo-random point over F_p (NUMERICAL), Cartan-subspace dimension 50 - orbit dim (NUMERICAL), little Weyl group status 5 (BLOCKED), blocker code 3 (no native normaliser algorithm)]
     * </pre>
     */
    public static RationalMatrix thetaZ584(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s84z5" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Alg G = alg(4); Ext e = ext(G);
            if (a[0] == 0) { for (int i = 0; i < G.r; i++) { int m = e.marks[i]; List<Integer> sub = new ArrayList<>(); for (int s = 0; s < G.roots.size(); s++) if (Math.floorMod(G.roots.get(s)[i], m) == 0) sub.add(s); List<int[]> cs = components(G, sub);
                    int[] mc = modCounts(G, i, m); Object[] row = new Object[17]; row[0] = i; row[1] = m; row[2] = sub.size(); row[3] = cs.size(); for (int c = 0; c < 3; c++) { row[4 + 2 * c] = c < cs.size() ? cs.get(c)[0] : 0; row[5 + 2 * c] = c < cs.size() ? cs.get(c)[1] : 0; } for (int q = 0; q < 6; q++) row[10 + q] = q < m ? mc[q] : 0; row[16] = 0; t.row(15459, row); } }
            else { int node = -1; for (int i = 0; i < G.r; i++) if (e.marks[i] == 5) node = i; need(node >= 0, "mark-5 node exists");
                List<Integer> sub = new ArrayList<>(); for (int s = 0; s < G.roots.size(); s++) if (Math.floorMod(G.roots.get(s)[node], 5) == 0) sub.add(s); int[] mc = modCounts(G, node, 5); int g0 = mc[0] + G.r;
                // components (two A4) and weight multiplicities of g1 on each
                List<List<Integer>> comps = compLists(G, sub); int[] w1 = new int[2], mult = new int[2];
                for (int c = 0; c < Math.min(2, comps.size()); c++) { Map<String, Integer> wm = new HashMap<>(); List<int[]> simp = simpleOf(G, comps.get(c)); for (int s = 0; s < G.roots.size(); s++) if (Math.floorMod(G.roots.get(s)[node], 5) == 1) { int[] w = new int[simp.size()]; for (int q = 0; q < w.length; q++) w[q] = ip(G, G.roots.get(s), simp.get(q)); wm.merge(Arrays.toString(w), 1, Integer::sum); }
                    w1[c] = wm.size(); mult[c] = wm.isEmpty() ? 0 : Collections.max(wm.values()); if (Collections.min(wm.values()) != mult[c]) mult[c] = -1; }
                // generic orbit dimension: rank of ad x : g0 -&gt; g1 for x random in g1 (mod p)
                List<Integer> b0 = new ArrayList<>(), b1 = new ArrayList<>(); for (int i = 0; i < G.r; i++) b0.add(i); for (int s = 0; s < G.roots.size(); s++) { int q = Math.floorMod(G.roots.get(s)[node], 5); if (q == 0) b0.add(G.r + s); if (q == 1) b1.add(G.r + s); }
                Session81Annihilator.Rng rng = new Session81Annihilator.Rng(845); Map<Integer, Long> x = new HashMap<>(); for (int b : b1) x.put(b, (long) rng.next(1, 1000));
                long[][] M = adMod(G, x, ints(b0), ints(b1)); int orb = rankMod(M, b0.size());
                t.row(25459, node, 5, g0, mc[1], mc[2], mc[3], mc[4], g0 + mc[1] + mc[2] + mc[3] + mc[4], w1[0], mult[0], w1[1], mult[1], orb, b1.size() - orb, 5, 3); }
            return t.matrix(); });
    }
    static List<List<Integer>> compLists(Alg G, List<Integer> sub) { List<List<Integer>> out = new ArrayList<>(); boolean[] used = new boolean[sub.size()];
        for (int s = 0; s < sub.size(); s++) { if (used[s]) continue; List<Integer> comp = new ArrayList<>(); ArrayDeque<Integer> q = new ArrayDeque<>(); q.add(s); used[s] = true;
            while (!q.isEmpty()) { int x = q.poll(); comp.add(sub.get(x)); for (int y = 0; y < sub.size(); y++) if (!used[y] && ip(G, G.roots.get(sub.get(x)), G.roots.get(sub.get(y))) != 0) { used[y] = true; q.add(y); } } out.add(comp); }
        out.sort((x, y) -> y.size() - x.size()); return out; }
    /** Simple roots of a component (positive by a generic functional, indecomposable). */
    static List<int[]> simpleOf(Alg G, List<Integer> comp) { long[] f = new long[G.r]; for (int i = 0; i < G.r; i++) f[i] = 1009L + 31L * i * i + 3L * i; List<int[]> pos = new ArrayList<>();
        for (int s : comp) { long v = 0; for (int i = 0; i < G.r; i++) v += f[i] * G.roots.get(s)[i]; if (v > 0) pos.add(G.roots.get(s)); }
        Set<String> sums = new HashSet<>(); for (int[] a : pos) for (int[] b : pos) { int[] s = new int[G.r]; for (int i = 0; i < G.r; i++) s[i] = a[i] + b[i]; sums.add(Arrays.toString(s)); }
        List<int[]> o = new ArrayList<>(); for (int[] a : pos) if (!sums.contains(Arrays.toString(a))) o.add(a); return o; }
}
