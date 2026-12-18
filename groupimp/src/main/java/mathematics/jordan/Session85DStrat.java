package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 85 Block F (T5626-T5640): D-STRAT completion attempts.
 * <p><b>k = 4 (T5626).</b> The single ambiguous Session 84 candidate h is decided by the Vinberg / sl2 criterion: h is a characteristic iff some e in g(1,2) has
 * [g(0,0), e] = g(1,2) and h in [e, g(-1,-2)]. Ranks of ad e over three primes give lower bounds for the rank over Q at that integer e; full rank plus an exact
 * f with [e, f] = h certifies; a proper span [g(0,0), g(1,2)] (exact) rejects for every e.
 * <p><b>k = 5 (T5627).</b> Native Weyl group of E8 (simple reflections on simple-root coordinates), Coxeter element c = s1 ... s8, its order h, w = c^(h/5);
 * characteristic polynomial, freeness on roots, Z_W(w) by exhaustive root-pair search (z is fixed by the images of eight vectors w^i b1, w^i b2), reflections
 * (rank(z - 1) = 4), degrees from d1 d2 = |Z|, d1 + d2 = N + 2; Kac coordinates of rho/5 compared with the mark-5 node. The identification of the little Weyl
 * group with Z_W(w) and Aut(E8 lattice) = W(E8) are literature labels (Springer 1974, Vinberg 1976, Bourbaki VI).
 */
public final class Session85DStrat {
    private Session85DStrat() {}
    static final long[] PR = {2147483629L, 2147483587L, 1000000007L};

    // ================================================================== theta-k4-85 (T5626)
    /** Rows per ambiguous k = 4 candidate: [5626, index, d2, d0, max rank mod p over trials, #trials, exact span rank [g00, g12], certified (exact triple), rejected (span proper, or open-orbit e without an exact triple), verdict (1 characteristic, 0 not, -1 open)];
     *  summary [15626, #Session 84 certified, #ambiguous, #resolved, total characteristics after resolution, complete flag]. [] */
    public static RationalMatrix thetaK485(RationalVector v) { int[] a = ints(v, "theta-k4-85 needs []"); noArg(a, "theta-k4-85");
        return Session77Base.cached("s85k4", () -> { Session69Certificates.Table t = table(); Session84Chevalley.Alg G = Session84Chevalley.alg(4); Session84Chevalley.Theta T = Session84Chevalley.theta(4); int resolved = 0, add = 0;
            for (int idx = 0; idx < T.amb.size(); idx++) { int[] lam = T.amb.get(idx); int r = G.r; List<Integer> s2 = new ArrayList<>(), s0 = new ArrayList<>(), sm = new ArrayList<>(); for (int i = 0; i < r; i++) s0.add(i);
                for (int q = 0; q < G.roots.size(); q++) { int j = Session84Chevalley.val(G.roots.get(q), lam), g = G.grade[q]; if (j == 2 && g == 1) s2.add(r + q); if (j == 0 && g == 0) s0.add(r + q); if (j == -2 && g == -1) sm.add(r + q); }
                int d2 = s2.size(), d0 = s0.size(); int maxRank = 0, trials = 0; Map<Integer, Long> bestE = null;
                for (int tr = 0; tr < 8; tr++) { Session81Annihilator.Rng rng = new Session81Annihilator.Rng(85000 + 31L * tr + idx); Map<Integer, Long> e = new HashMap<>(); for (int b : s2) { long c = rng.next(-50, 50); if (c == 0) c = 51; e.put(b, c); }
                    long[][] M = adInt(G, e, s0, s2); for (long p : PR) { trials++; int rk = rankMod(M, s0.size(), p); if (rk > maxRank) { maxRank = rk; bestE = e; } } }
                // exact span [g00, g12]
                List<Rational[]> span = new ArrayList<>(); Map<Integer, Integer> row = new HashMap<>(); for (int i = 0; i < d2; i++) row.put(s2.get(i), i);
                for (int b : s2) for (int x : s0) { Rational[] vv = new Rational[d2]; Arrays.fill(vv, Rational.ZERO); boolean nz = false; for (int[] u : Session84Chevalley.br(G, b, x)) { Integer rr = row.get(u[0]); if (rr != null) { vv[rr] = vv[rr].add(R(u[1])); nz = true; } } if (nz) span.add(vv); }
                int spanRank = rankRows(span, d2); boolean certified = false, rejected = spanRank < d2;
                // full rank mod p at the integer e implies full rank over Q: e lies in the open G00-orbit of g(1,2). G00 fixes h (h is central in g(0,0)), and every e' with an
                // sl2-triple (e', h, f') lies in that orbit (sl2 theory: ad e' maps the 0-eigenspace onto the 2-eigenspace in each grade), so the exact (in)solvability of [e, f] = h decides h.
                if (maxRank == d2 && bestE != null) { certified = exactTriple(G, bestE, lam, s0, sm); if (!certified) rejected = true; }
                int verdict = certified ? 1 : (rejected ? 0 : -1); if (verdict >= 0) resolved++; if (verdict == 1) add++;
                t.row(5626, idx, d2, d0, maxRank, trials, spanRank, certified, rejected, verdict); }
            t.row(15626, T.certified, T.amb.size(), resolved, T.certified + add, resolved == T.amb.size());
            return t.matrix(); }); }
    static long[][] adInt(Session84Chevalley.Alg G, Map<Integer, Long> e, List<Integer> src, List<Integer> tgt) { Map<Integer, Integer> row = new HashMap<>(); for (int i = 0; i < tgt.size(); i++) row.put(tgt.get(i), i); long[][] M = new long[tgt.size()][src.size()];
        for (int c = 0; c < src.size(); c++) for (Map.Entry<Integer, Long> t : e.entrySet()) for (int[] u : Session84Chevalley.br(G, t.getKey(), src.get(c))) { Integer rr = row.get(u[0]); if (rr != null) M[rr][c] += t.getValue() * u[1]; } return M; }
    static boolean exactTriple(Session84Chevalley.Alg G, Map<Integer, Long> e, int[] lam, List<Integer> s0, List<Integer> sm) { if (sm.isEmpty()) return false; Rational[] x = Session84Chevalley.corootCoords(G, lam);
        Rational[][] M = zeros(s0.size(), sm.size()); Map<Integer, Integer> rowIdx = new HashMap<>(); for (int i = 0; i < s0.size(); i++) rowIdx.put(s0.get(i), i);
        for (int c = 0; c < sm.size(); c++) for (Map.Entry<Integer, Long> t : e.entrySet()) for (int[] u : Session84Chevalley.br(G, t.getKey(), sm.get(c))) { Integer rr = rowIdx.get(u[0]); if (rr != null) M[rr][c] = M[rr][c].add(R(t.getValue() * u[1])); }
        Rational[] rhs = new Rational[s0.size()]; Arrays.fill(rhs, Rational.ZERO); for (int i = 0; i < G.r; i++) rhs[i] = x[i]; return Session84Chevalley.solveQ(M, rhs) != null; }

    // ================================================================== theta-z5-weyl-85 (T5627, T5628)
    static long[][] refl(Session84Chevalley.Alg G, int i) { int r = G.r; long[][] S = new long[r][r]; for (int c = 0; c < r; c++) { long[] b = new long[r]; b[c] = 1; long p = 0; for (int j = 0; j < r; j++) p += b[j] * G.A[j][i]; b[i] -= p; for (int q = 0; q < r; q++) S[q][c] = b[q]; } return S; }
    static long[][] mm(long[][] a, long[][] b) { int n = a.length; long[][] o = new long[n][n]; for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) if (a[i][k] != 0) for (int j = 0; j < n; j++) o[i][j] += a[i][k] * b[k][j]; return o; }
    static long[][] lid(int n) { long[][] o = new long[n][n]; for (int i = 0; i < n; i++) o[i][i] = 1; return o; }
    static long[] mv(long[][] a, long[] x) { long[] o = new long[x.length]; for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) o[i] += a[i][j] * x[j]; return o; }
    static long gram(Session84Chevalley.Alg G, long[] a, long[] b) { long s = 0; for (int i = 0; i < G.r; i++) if (a[i] != 0) for (int j = 0; j < G.r; j++) s += a[i] * G.A[i][j] * b[j]; return s; }
    static final class Z5 { int h; long[][] c, w; Rational[] charPoly; boolean phi5sq, free; int orbits; long order, reflections, d1, d2; int[] kac = new int[9]; int markNode; boolean kacMatch; long g0rho, g1rho, g0mark, g1mark; int eig; }
    static Z5 z5() { return Session78Base.memo("s85z5", () -> { Session84Chevalley.Alg G = Session84Chevalley.alg(4); int r = G.r; need(r == 8 && G.roots.size() == 240, "E8 root datum"); Z5 Z = new Z5();
        long[][] c = lid(r); for (int i = 0; i < r; i++) c = mm(c, refl(G, i)); Z.c = c; long[][] p = c; int h = 1; while (!Arrays.deepEquals(p, lid(r))) { p = mm(p, c); h++; need(h <= 1000, "Coxeter order"); } Z.h = h; need(h % 5 == 0, "5 divides h");
        long[][] w = lid(r); for (int i = 0; i < h / 5; i++) w = mm(w, c); Z.w = w;
        Rational[][] W = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) W[i][j] = R(w[i][j]); Z.charPoly = charPoly(W); Rational[] phi = {R(1), R(2), R(3), R(4), R(5), R(4), R(3), R(2), R(1)}; Z.phi5sq = Arrays.equals(trim(Z.charPoly), phi);
        Z.eig = 2; // multiplicity of Phi5 in the characteristic polynomial: each primitive fifth root has a 2-dimensional eigenspace
        List<long[]> roots = new ArrayList<>(); for (int[] x : G.roots) { long[] y = new long[r]; for (int i = 0; i < r; i++) y[i] = x[i]; roots.add(y); }
        Set<String> rs = new HashSet<>(); for (long[] x : roots) rs.add(Arrays.toString(x)); boolean free = true; Set<String> seen = new HashSet<>(); int orbits = 0;
        for (long[] x : roots) { long[] y = x; for (int k2 = 1; k2 < 5; k2++) { y = mv(w, y); if (Arrays.equals(y, x)) free = false; } if (seen.add(Arrays.toString(x))) { orbits++; long[] z = x; for (int k2 = 1; k2 < 5; k2++) { z = mv(w, z); seen.add(Arrays.toString(z)); } } }
        Z.free = free; Z.orbits = orbits;
        // centraliser
        long[] b1 = roots.get(0); long[] b2 = null; List<long[]> src = new ArrayList<>();
        for (long[] cand : roots) { List<long[]> s = new ArrayList<>(); long[] y = b1; for (int i = 0; i < 4; i++) { s.add(y); y = mv(w, y); } y = cand; for (int i = 0; i < 4; i++) { s.add(y); y = mv(w, y); }
            Rational[][] M = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) M[j][i] = R(s.get(i)[j]); if (rank(M) == r) { b2 = cand; src = s; break; } }
        need(b2 != null, "basis from two w-orbits"); Rational[][] Bs = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) Bs[j][i] = R(src.get(i)[j]); Rational[][] BsInv = Session85Matter.inverse(Bs);
        long[][] gs = new long[r][r]; for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) gs[i][j] = gram(G, src.get(i), src.get(j));
        long order = 0, refl = 0;
        for (long[] g1 : roots) { long[][] o1 = new long[4][]; long[] y = g1; for (int i = 0; i < 4; i++) { o1[i] = y; y = mv(w, y); } boolean ok = true; for (int i = 0; i < 4 && ok; i++) for (int j = 0; j < 4; j++) if (gram(G, o1[i], o1[j]) != gs[i][j]) { ok = false; break; } if (!ok) continue;
            for (long[] g2 : roots) { long[][] o2 = new long[4][]; y = g2; for (int i = 0; i < 4; i++) { o2[i] = y; y = mv(w, y); } boolean ok2 = true; for (int i = 0; i < 4 && ok2; i++) for (int j = 0; j < 4; j++) if (gram(G, o1[i], o2[j]) != gs[i][4 + j] || gram(G, o2[i], o2[j]) != gs[4 + i][4 + j]) { ok2 = false; break; } if (!ok2) continue;
                Rational[][] Bi = zeros(r, r); for (int i = 0; i < 4; i++) for (int j = 0; j < r; j++) { Bi[j][i] = R(o1[i][j]); Bi[j][4 + i] = R(o2[i][j]); } Rational[][] z = mul(Bi, BsInv); long[][] zl = new long[r][r]; boolean integral = true;
                for (int i = 0; i < r && integral; i++) for (int j = 0; j < r; j++) { if (z[i][j].denominator().intValue() != 1) { integral = false; break; } zl[i][j] = z[i][j].numerator().longValue(); } if (!integral) continue;
                need(Arrays.deepEquals(mm(zl, w), mm(w, zl)), "centraliser element commutes with w"); order++;
                Rational[][] zm = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) zm[i][j] = R(zl[i][j] - (i == j ? 1 : 0)); if (rank(zm) == 4) refl++; } }
        Z.order = order; Z.reflections = refl; long s = refl + 2, pr = order; long disc = s * s - 4 * pr; long sq = (long) Math.round(Math.sqrt((double) disc)); if (sq * sq == disc) { Z.d1 = (s - sq) / 2; Z.d2 = (s + sq) / 2; } else { Z.d1 = -1; Z.d2 = -1; }
        // Kac coordinates of rho/5 (simply laced: rho^vee = rho); y_i = (alpha_i, x)
        Session84Chevalley.Ext ex = Session84Chevalley.ext(G); int[] th = ex.marks; Rational[] yv = new Rational[r]; Arrays.fill(yv, R(1, 5)); int guard = 0;
        int[] thD = new int[r]; for (int j = 0; j < r; j++) for (int k2 = 0; k2 < r; k2++) thD[j] += th[k2] * G.A[k2][j];
        while (true) { Rational tv = Rational.ZERO; for (int i = 0; i < r; i++) tv = tv.add(R(th[i]).multiply(yv[i])); int neg = -1; for (int i = 0; i < r; i++) if (yv[i].signum() < 0) { neg = i; break; }
            if (neg >= 0) { Rational yi = yv[neg]; for (int j = 0; j < r; j++) yv[j] = yv[j].subtract(yi.multiply(R(G.A[neg][j]))); }
            else if (tv.compareTo(Rational.ONE) > 0) { Rational f = tv.subtract(Rational.ONE); for (int j = 0; j < r; j++) yv[j] = yv[j].subtract(f.multiply(R(thD[j]))); }
            else break; need(++guard < 100000, "alcove reduction terminates"); }
        Rational tv = Rational.ZERO; for (int i = 0; i < r; i++) tv = tv.add(R(th[i]).multiply(yv[i])); Rational k0 = Rational.ONE.subtract(tv).multiply(R(5)); need(k0.denominator().intValue() == 1, "integral Kac coordinate"); Z.kac[0] = k0.numerator().intValue();
        for (int i = 0; i < r; i++) { Rational ki = yv[i].multiply(R(5)); need(ki.denominator().intValue() == 1, "integral Kac coordinate"); Z.kac[i + 1] = ki.numerator().intValue(); }
        int mk = -1; for (int i = 0; i < r; i++) if (th[i] == 5) mk = i; Z.markNode = mk; int[] exp = new int[9]; exp[mk + 1] = 1; Z.kacMatch = Arrays.equals(exp, Z.kac);
        for (int q = 0; q < 240; q++) { int ht = G.height[q]; if (Math.floorMod(ht, 5) == 0) Z.g0rho++; if (Math.floorMod(ht, 5) == 1) Z.g1rho++; int cm = G.roots.get(q)[mk]; if (Math.floorMod(cm, 5) == 0) Z.g0mark++; if (Math.floorMod(cm, 5) == 1) Z.g1mark++; }
        Z.g0rho += r; Z.g0mark += r; return Z; }); }
    /** Rows: [5627, Coxeter number h, char poly of w = Phi5^2, free on roots, #w-orbits on roots, Cartan subspace dim, |Z_W(w)|, #reflections, d1, d2, d1 d2 == |Z|];
     *  Kac [15627, kac_0..kac_8, mark-5 node, match]; gradings [25627, dim g0 (rho/5), dim g1 (rho/5), dim g0 (mark-5), dim g1 (mark-5)];
     *  orbits [5628, semisimple quotient c/W dims (2), invariant degrees d1, d2, nilpotent classification done (0), mixed (0), BLOCKED flag 1]. [] */
    public static RationalMatrix thetaZ5Weyl85(RationalVector v) { int[] a = ints(v, "theta-z5-weyl-85 needs []"); noArg(a, "theta-z5-weyl-85");
        return Session77Base.cached("s85z5w", () -> { Session69Certificates.Table t = table(); Z5 Z = z5();
            t.row(5627, Z.h, Z.phi5sq, Z.free, Z.orbits, Z.eig, Z.order, Z.reflections, Z.d1, Z.d2, Z.d1 * Z.d2 == Z.order);
            Object[] k = new Object[11]; for (int i = 0; i < 9; i++) k[i] = Z.kac[i]; k[9] = Z.markNode; k[10] = Z.kacMatch; t.row(15627, k);
            t.row(25627, Z.g0rho, Z.g1rho, Z.g0mark, Z.g1mark);
            t.row(5628, 2, Z.d1, Z.d2, 0, 0, 1);
            return t.matrix(); }); }
}
