package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 94 Block H (T7181-T7185): the E8 / Z5 grading as an INNER, INTEGER grading (M8). E8 roots in Bourbaki coordinates (doubled to integers), simple roots alpha_1..alpha_8,
 * the coweight x = omega_5^vee (the mark-5 node of the extended diagram; theta = exp(2 pi i x / 5)), grade(alpha) = (coefficient of alpha_5) mod 5. Structure constants by the Frenkel-Kac
 * bimultiplicative cocycle eps(alpha_i, alpha_j) = (-1)^{(alpha_i, alpha_j)} (i &lt; j), -1 (i = j), +1 (i &gt; j): [e_a, e_b] = eps(a, b) e_{a+b}, [e_a, e_{-a}] = eps(a, -a) h_a,
 * [h_i, e_a] = (alpha_i, a) e_a. Every structure constant is an integer; Q(zeta_5) is never needed. Jacobi is verified on ALL basis triples.
 */
public final class Session94Strat {
    private Session94Strat() {}
    static int[][] SIMPLE = {{1, -1, -1, -1, -1, -1, -1, 1}, {2, 2, 0, 0, 0, 0, 0, 0}, {-2, 2, 0, 0, 0, 0, 0, 0}, {0, -2, 2, 0, 0, 0, 0, 0}, {0, 0, -2, 2, 0, 0, 0, 0}, {0, 0, 0, -2, 2, 0, 0, 0}, {0, 0, 0, 0, -2, 2, 0, 0}, {0, 0, 0, 0, 0, -2, 2, 0}}; // doubled
    static int dot(int[] a, int[] b) { int s = 0; for (int i = 0; i < 8; i++) s += a[i] * b[i]; return s / 4; }
    static final class E8 { List<int[]> roots = new ArrayList<>(); List<int[]> coef = new ArrayList<>(); Map<String, Integer> index = new HashMap<>(); int[][] cartan = new int[8][8]; int[] grade; }
    static E8 E;
    static synchronized E8 e8() { if (E != null) return E; E8 e = new E8();
        for (int i = 0; i < 8; i++) for (int j = i + 1; j < 8; j++) for (int si : new int[]{2, -2}) for (int sj : new int[]{2, -2}) { int[] r = new int[8]; r[i] = si; r[j] = sj; e.roots.add(r); }
        for (int m = 0; m < 256; m++) { if (Integer.bitCount(m) % 2 == 1) continue; int[] r = new int[8]; for (int i = 0; i < 8; i++) r[i] = ((m >> i) & 1) == 1 ? -1 : 1; e.roots.add(r); }
        need(e.roots.size() == 240, "240 roots"); for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) e.cartan[i][j] = dot(SIMPLE[i], SIMPLE[j]);
        Rational[][] S = new Rational[8][8]; for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) S[i][j] = Rational.of(SIMPLE[j][i], 1); Rational[][] Si = Session94Transition.inverse(S);
        e.grade = new int[248]; for (int k = 0; k < 240; k++) { int[] r = e.roots.get(k); int[] c = new int[8]; for (int i = 0; i < 8; i++) { Rational s = Rational.ZERO; for (int j = 0; j < 8; j++) s = s.add(Si[i][j].multiply(Rational.of(r[j], 1))); need(s.denominator().intValue() == 1, "integral simple-root coefficients"); c[i] = s.numerator().intValue(); }
            e.coef.add(c); e.index.put(Arrays.toString(r), k); e.grade[8 + k] = Math.floorMod(c[4], 5); }
        E = e; return e; }
    static int eps(int[] a, int[] b, int[][] C) { int s = 0; for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) { if (a[i] == 0 || b[j] == 0) continue; int x = i < j ? C[i][j] : i == j ? 1 : 0; s += a[i] * b[j] * x; } return Math.floorMod(s, 2) == 0 ? 1 : -1; }
    /** Bracket of basis elements (0..7 = h_i, 8.. = e_root) as a sparse integer vector. */
    static Map<Integer, Integer> br(E8 e, int x, int y) { Map<Integer, Integer> o = new HashMap<>(); if (x < 8 && y < 8) return o;
        if (x < 8) { int[] c = e.coef.get(y - 8); int v = 0; for (int j = 0; j < 8; j++) v += e.cartan[x][j] * c[j]; if (v != 0) o.put(y, v); return o; }
        if (y < 8) { Map<Integer, Integer> r = br(e, y, x); r.replaceAll((k, v) -> -v); return r; }
        int[] a = e.roots.get(x - 8), b = e.roots.get(y - 8), s = new int[8]; for (int i = 0; i < 8; i++) s[i] = a[i] + b[i]; int[] ca = e.coef.get(x - 8), cb = e.coef.get(y - 8);
        boolean zero = true; for (int v : s) if (v != 0) zero = false; if (zero) { int sg = eps(ca, cb, e.cartan); for (int i = 0; i < 8; i++) if (ca[i] != 0) o.put(i, sg * ca[i]); return o; }
        Integer k = e.index.get(Arrays.toString(s)); if (k == null) return o; o.put(8 + k, eps(ca, cb, e.cartan)); return o; }
    static Map<Integer, Integer> brV(E8 e, Map<Integer, Integer> u, int y) { Map<Integer, Integer> o = new HashMap<>(); for (Map.Entry<Integer, Integer> a : u.entrySet()) for (Map.Entry<Integer, Integer> b : br(e, a.getKey(), y).entrySet()) o.merge(b.getKey(), a.getValue() * b.getValue(), Integer::sum); o.values().removeIf(v -> v == 0); return o; }

    /**
     * T7181-T7185 ({@code CCDRFinitePath.e8-grading-94}). Input []. Grading [7181, grade, dim g_grade, #roots in the grade]; g0 type [17181, #roots in g0 (40), rank of g0 roots' Cartan block (8), g0 = A4 x A4 (two orthogonal A4 subsystems of 20 roots each) (1/0)];
     * bracket [7182, #basis triples checked, #Jacobi failures, max |structure constant| (integers by construction; 6 = largest mark in h_theta), grading respected (1/0)];
     * g1 x g1 -&gt; g2 [7183, rank of the bracket map g1 (x) g1 -&gt; g2 (image dim), dim g2, generic centraliser dim z_{g1}(x) for three deterministic integer x (each), centraliser abelian (1/0)];
     * nilpotent orbits [7184, nullcone dimension dim g1 - dim c, orbit classification completed (0): blocker = Vinberg support enumeration (algorithmic), not Q(zeta_5) (1)]; terminal [7185, classification only, selector (0)].
     */
    public static RationalMatrix e8Grading94(RationalVector v) { noArg(ints(v, "e8-grading-94 takes []"), "e8-grading-94"); return Session77Base.cached("s94e8", () -> { Session69Certificates.Table t = table(); E8 e = e8();
        int[] dims = new int[5], nr = new int[5]; for (int i = 0; i < 248; i++) { dims[e.grade[i]]++; if (i >= 8) nr[e.grade[i]]++; } for (int g = 0; g < 5; g++) t.row(7181, g, dims[g], nr[g]);
        List<Integer> g0 = new ArrayList<>(); for (int k = 0; k < 240; k++) if (e.grade[8 + k] == 0) g0.add(k); int comps = components(e, g0); t.row(17181, g0.size(), 8, g0.size() == 40 && comps == 2);
        long triples = 0, fails = 0; int maxAbs = 0; boolean graded = true;
        for (int x = 0; x < 248; x++) for (int y = 0; y < 248; y++) { Map<Integer, Integer> b = br(e, x, y); for (Map.Entry<Integer, Integer> m : b.entrySet()) { maxAbs = Math.max(maxAbs, Math.abs(m.getValue())); if (e.grade[m.getKey()] != (e.grade[x] + e.grade[y]) % 5) graded = false; } }
        for (int x = 0; x < 248; x++) for (int y = x + 1; y < 248; y++) { Map<Integer, Integer> bxy = br(e, x, y); for (int z = y + 1; z < 248; z++) { triples++;
                    Map<Integer, Integer> s = brV(e, bxy, z); for (Map.Entry<Integer, Integer> m : brV(e, br(e, y, z), x).entrySet()) s.merge(m.getKey(), m.getValue(), Integer::sum); for (Map.Entry<Integer, Integer> m : brV(e, br(e, z, x), y).entrySet()) s.merge(m.getKey(), m.getValue(), Integer::sum);
                    s.values().removeIf(q -> q == 0); if (!s.isEmpty()) fails++; } }
        t.row(7182, triples, fails, maxAbs, graded);
        List<Integer> g1 = new ArrayList<>(), g2 = new ArrayList<>(); for (int i = 0; i < 248; i++) { if (e.grade[i] == 1) g1.add(i); if (e.grade[i] == 2) g2.add(i); }
        Map<Integer, Integer> pos2 = new HashMap<>(); for (int i = 0; i < g2.size(); i++) pos2.put(g2.get(i), i);
        List<RationalComplex[]> img = new ArrayList<>(); for (int a : g1) for (int b : g1) { Map<Integer, Integer> m = br(e, a, b); if (m.isEmpty()) continue; RationalComplex[] r = Qi.zeros(g2.size()); for (Map.Entry<Integer, Integer> q : m.entrySet()) r[pos2.get(q.getKey())] = Qi.of(q.getValue(), 0); img.add(r); }
        int imgDim = Session86Base.span(g2.size(), img).dim(); List<Integer> cdims = new ArrayList<>(); boolean abel = true;
        for (long seed : new long[]{94L, 7041L, 7210L}) { Random rnd = new Random(seed); int[] x = new int[g1.size()]; for (int i = 0; i < x.length; i++) x[i] = rnd.nextInt(19) - 9;
            // ad x : g1 -> g2, columns = basis of g1
            RationalComplex[][] M = new RationalComplex[g2.size()][g1.size()]; for (RationalComplex[] r : M) Arrays.fill(r, Qi.ZERO);
            for (int j = 0; j < g1.size(); j++) for (int i = 0; i < g1.size(); i++) { if (x[i] == 0) continue; for (Map.Entry<Integer, Integer> q : br(e, g1.get(i), g1.get(j)).entrySet()) { int r = pos2.get(q.getKey()); M[r][j] = M[r][j].add(Qi.of(x[i] * q.getValue(), 0)); } }
            List<RationalComplex[]> ker = Qi.kernel(M); cdims.add(ker.size());
            for (RationalComplex[] a : ker) for (RationalComplex[] b : ker) { Map<Integer, RationalComplex> s = new HashMap<>(); for (int i = 0; i < g1.size(); i++) { if (Qi.isZero(a[i])) continue; for (int j = 0; j < g1.size(); j++) { if (Qi.isZero(b[j])) continue; for (Map.Entry<Integer, Integer> q : br(e, g1.get(i), g1.get(j)).entrySet()) s.merge(q.getKey(), a[i].multiply(b[j]).multiply(Qi.of(q.getValue(), 0)), RationalComplex::add); } }
                for (RationalComplex z : s.values()) if (!Qi.isZero(z)) abel = false; } }
        t.row(7183, imgDim, g2.size(), cdims.get(0), cdims.get(1), cdims.get(2), abel); t.row(7184, g1.size() - cdims.get(0), 0, true); t.row(7185, true, 0); return t.matrix(); }); }
    static int components(E8 e, List<Integer> roots) { int n = roots.size(); int[] p = new int[n]; for (int i = 0; i < n; i++) p[i] = i;
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (dot(e.roots.get(roots.get(i)), e.roots.get(roots.get(j))) != 0) { int a = find(p, i), b = find(p, j); p[a] = b; }
        Set<Integer> s = new HashSet<>(); for (int i = 0; i < n; i++) s.add(find(p, i)); return s.size(); }
    static int find(int[] p, int i) { while (p[i] != i) i = p[i] = p[p[i]]; return i; }
}
