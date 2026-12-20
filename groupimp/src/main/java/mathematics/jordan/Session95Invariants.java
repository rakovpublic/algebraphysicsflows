package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 95 Block C (T7252-T7271): the reductive incidence-invariant layer on the 84-star label configurations. Pluecker ideal (budgeted Buchberger, Hilbert series), decomposability,
 * incidence covariants p_i ^ p_j in Lambda^4, incidence ideals, SL5 characters of S^d1(Lambda^2) x ... x S^dk(Lambda^2) (k &lt;= 4, d_i &lt;= 3) with the Brauer / Racah-Speiser multiplicity formula,
 * two-epsilon bracket invariants, nullcone 1-PS certificates, coordinate-torus Hesselink data, U5 trace invariants, Peirce spaces of rank-one tripotents of the alternating Jordan pair, 1-PS limits,
 * stabilisers and the descent ideal. Every row is computed; no verdict is an input (Rules 117, 121, 135).
 */
public final class Session95Invariants {
    private Session95Invariants() {}
    /** Declared (not computed) codes: not-available / not-run markers and declared implementation scope (Rule 121 allow-list, reported by the verifier). */
    static final int NA = -1, MOLIEN_NOT_RUN = 0, SCOPE_TWO_EPSILON_BRACKETS = 1, SCOPE_NO_FFT_ENGINE = 0;
    static final int[][] PR = Session94A3.PR;
    static int pairIndex(int a, int b) { for (int t = 0; t < 10; t++) if (PR[t][0] == Math.min(a, b) && PR[t][1] == Math.max(a, b)) return t; return -1; }
    static List<Session84Base.Star> stars() { return Session84Base.tnat(); }
    static List<RationalComplex[]> pl(Session84Base.Star s) { List<RationalComplex[]> o = new ArrayList<>(); for (Sp N : Session94A3.labels(s)) o.add(Session94A3.plucker(N)); return o; }

    // ------------------------------------------------------------------------------------------------------------ Pluecker ideal
    static Comparator<Session95Poly.Mono> GREVLEX = Session95Poly.order(false), LEX = Session95Poly.order(true);
    /** The 5 Pluecker quadrics p_ab p_cd - p_ac p_bd + p_ad p_bc (a &lt; b &lt; c &lt; d) on variables offset..offset+9 of n. */
    static List<Session95Poly.P> pluckerQuadrics(int n, int off, Comparator<Session95Poly.Mono> ord) { List<Session95Poly.P> o = new ArrayList<>();
        for (int miss = 4; miss >= 0; miss--) { int[] q = new int[4]; int k = 0; for (int a = 0; a < 5; a++) if (a != miss) q[k++] = a;
            o.add(quad(n, ord, off + pairIndex(q[0], q[1]), off + pairIndex(q[2], q[3]), 1).add(quad(n, ord, off + pairIndex(q[0], q[2]), off + pairIndex(q[1], q[3]), 1), Rational.ONE.negate(), null)
                    .add(quad(n, ord, off + pairIndex(q[0], q[3]), off + pairIndex(q[1], q[2]), 1), Rational.ONE, null)); } return o; }
    static Session95Poly.P quad(int n, Comparator<Session95Poly.Mono> ord, int i, int j, long c) { int[] e = new int[n]; e[i]++; e[j]++; Session95Poly.P p = new Session95Poly.P(n, ord); p.t.put(new Session95Poly.Mono(e), Rational.of(c)); return p; }
    /** Incidence covariant p ^ q in Lambda^4 (5 bilinear forms, coordinate = missing index) for copies at offsets o1, o2. */
    static List<Session95Poly.P> wedgeForms(int n, int o1, int o2, Comparator<Session95Poly.Mono> ord) { List<Session95Poly.P> o = new ArrayList<>();
        for (int miss = 4; miss >= 0; miss--) { int[] q = new int[4]; int k = 0; for (int a = 0; a < 5; a++) if (a != miss) q[k++] = a; Session95Poly.P f = new Session95Poly.P(n, ord);
            int[][] split = {{0, 1, 2, 3}, {0, 2, 1, 3}, {0, 3, 1, 2}}; int[] sg = {1, -1, 1};
            for (int s = 0; s < 3; s++) { int x = pairIndex(q[split[s][0]], q[split[s][1]]), y = pairIndex(q[split[s][2]], q[split[s][3]]); f = f.add(quad(n, ord, o1 + x, o2 + y, sg[s]), Rational.ONE, null).add(quad(n, ord, o1 + y, o2 + x, sg[s]), Rational.ONE, null); }
            o.add(f); } return o; }
    static RationalComplex[] wedge4(RationalComplex[] p, RationalComplex[] q) { RationalComplex[] o = new RationalComplex[5]; int k = 0;
        for (int miss = 4; miss >= 0; miss--) { int[] r = new int[4]; int j = 0; for (int a = 0; a < 5; a++) if (a != miss) r[j++] = a; int[][] split = {{0, 1, 2, 3}, {0, 2, 1, 3}, {0, 3, 1, 2}}; int[] sg = {1, -1, 1}; RationalComplex s = Qi.ZERO;
            for (int t = 0; t < 3; t++) { int x = pairIndex(r[split[t][0]], r[split[t][1]]), y = pairIndex(r[split[t][2]], r[split[t][3]]); RationalComplex v = p[x].multiply(q[y]).add(p[y].multiply(q[x])); s = sg[t] > 0 ? s.add(v) : s.subtract(v); } o[k++] = s; } return o; }
    static boolean decomposable(RationalComplex[] p) { for (RationalComplex x : wedge4(p, p)) if (!Qi.isZero(x)) return false; return true; }

    /**
     * T7252-T7254 ({@code CCDRFinitePath.plucker-95}). Input []. Groebner [7252, order (0 grevlex, 1 lex), #generators, #S-pairs reduced, #reduced to zero, #criterion-1, #criterion-2, #reduced basis, max degree];
     * budget control [27252, blocked (1/0) for a 3-variable cubic system under a 2-pair budget]; Hilbert [7253, Krull dimension (affine), degree, numerator coefficient t^0, t^1, t^2, #numerator terms];
     * Hilbert function [17253, d, h(d) from the monomial ideal, (d+1)(d+2)^2(d+3)^2(d+4)/144, equal]; decomposability [7254, #stars, #labels, #decomposable (p ^ p = 0), #nonzero, #normal form e0 ^ e1 after an exact
     * SL5 (GL5) change of basis].
     */
    public static RationalMatrix plucker95(RationalVector v) { noArg(ints(v, "plucker-95 takes []"), "plucker-95"); return Session77Base.cached("s95plk", () -> { Session69Certificates.Table t = table();
        for (int o = 0; o < 2; o++) { Comparator<Session95Poly.Mono> ord = o == 0 ? GREVLEX : LEX; List<Session95Poly.P> F = pluckerQuadrics(10, 0, ord); Session95Poly.GB g = Session95Poly.groebner(F, 20000, 2000); int md = 0; for (Session95Poly.P p : g.basis) md = Math.max(md, p.deg());
            t.row(7252, o, F.size(), g.pairs, g.zero, g.crit1, g.crit2, g.basis.size(), md);
            if (o == 0) { long[] K = Session95Poly.hilbertNumerator(Session95Poly.leading(g.basis)); long[] dd = Session95Poly.dimDeg(K, 10); t.row(7253, dd[0], dd[1], dd.length > 2 ? dd[2] : 0, dd.length > 3 ? dd[3] : 0, dd.length > 4 ? dd[4] : 0, dd.length - 2);
                for (int d = 0; d <= 6; d++) { BigInteger h = Session95Poly.hilbertFunction(K, 10, d), f = BigInteger.valueOf((long) (d + 1) * (d + 2) * (d + 2) * (d + 3) * (d + 3) * (d + 4) / 144); t.row(17253, d, h, f, h.equals(f)); } } }
        boolean blocked = false; try { List<Session95Poly.P> F = new ArrayList<>(); int n = 3; Session95Poly.P x = Session95Poly.var(n, GREVLEX, 0), y = Session95Poly.var(n, GREVLEX, 1), z = Session95Poly.var(n, GREVLEX, 2);
            F.add(x.mul(x).mul(y).add(z.mul(z).mul(z), Rational.ONE.negate(), null).add(Session95Poly.constant(n, GREVLEX, Rational.ONE), Rational.ONE, null)); F.add(y.mul(y).mul(z).add(x.mul(x).mul(x), Rational.ONE.negate(), null)); F.add(z.mul(z).mul(x).add(y.mul(y).mul(y), Rational.ONE.negate(), null).add(x, Rational.ONE, null));
            Session95Poly.groebner(F, 2, 2000); } catch (Session95Poly.Budget b) { blocked = true; } t.row(27252, blocked);
        int nl = 0, dec = 0, nz = 0, nf = 0; for (Session84Base.Star s : stars()) for (Sp N : Session94A3.labels(s)) { RationalComplex[] p = Session94A3.plucker(N); nl++; if (decomposable(p)) dec++; if (!Qi.isZero(p)) nz++; if (normalForm(N, p)) nf++; }
        t.row(7254, stars().size(), nl, dec, nz, nf); return t.matrix(); }); }
    /** Change of basis g (columns: basis of N completed by unit vectors) with Lambda^2(g^-1) p = c e0 ^ e1. */
    static boolean normalForm(Sp N, RationalComplex[] p) { RationalComplex[][] g = adapted(Collections.singletonList(N)); RationalComplex[] q = act2(inverse(g), p); for (int t = 1; t < 10; t++) if (!Qi.isZero(q[t])) return false; return !Qi.isZero(q[0]); }
    /** Basis of C^5 adapted to a chain of subspaces (columns): the vectors of each subspace in order, completed by unit vectors. */
    static RationalComplex[][] adapted(List<Sp> chain) { List<RationalComplex[]> cols = new ArrayList<>(); for (Sp S : chain) for (RationalComplex[] b : S.vecs()) { List<RationalComplex[]> c2 = new ArrayList<>(cols); c2.add(b); if (Qi.rank(Qi.columns(c2, 5)) == c2.size()) cols.add(b); }
        for (int i = 0; i < 5; i++) { List<RationalComplex[]> c2 = new ArrayList<>(cols); c2.add(Qi.unit(5, i)); if (cols.size() < 5 && Qi.rank(Qi.columns(c2, 5)) == c2.size()) cols.add(Qi.unit(5, i)); } return Qi.columns(cols, 5); }
    static RationalComplex[][] inverse(RationalComplex[][] g) { int n = g.length; RationalComplex[][] o = Qi.zero(n, n); for (int j = 0; j < n; j++) { RationalComplex[] x = Qi.solve(g, Qi.unit(n, j)); for (int i = 0; i < n; i++) o[i][j] = x[i]; } return o; }
    /** Lambda^2(g) acting on Pluecker coordinates. */
    static RationalComplex[] act2(RationalComplex[][] g, RationalComplex[] p) { RationalComplex[] o = Qi.zeros(10); for (int s = 0; s < 10; s++) for (int t = 0; t < 10; t++) { if (Qi.isZero(p[t])) continue; int a = PR[s][0], b = PR[s][1], c = PR[t][0], d = PR[t][1];
            RationalComplex m = g[a][c].multiply(g[b][d]).subtract(g[a][d].multiply(g[b][c])); o[s] = o[s].add(m.multiply(p[t])); } return o; }

    // ------------------------------------------------------------------------------------------------------------ incidence
    static int dimSum(Sp a, Sp b) { return Session86Base.sum(a, b).dim(); }
    /**
     * T7255-T7256 ({@code CCDRFinitePath.incidence-95}). Input []. Covariant check over all label pairs of all stars [7255, #pairs, #(p ^ q = 0) = (dim(l + l') &lt;= 3) agreements, #(p parallel q) = (l = l') agreements,
     * #meeting distinct pairs, #equal pairs]; per star [17255, star, #labels, #distinct lines, #meeting pairs of distinct lines, #pairs of distinct lines, common point of all lines (1/0), all in one P^3 (1/0), pattern code];
     * [27255, #stars, #distinct incidence patterns]; incidence ideals in two Pluecker copies (20 variables, grevlex) [7256, ideal (1 meet: Pluecker + p ^ q, 2 equal: Pluecker + 2 x 2 minors, 3 three pairwise meeting copies (30 variables)),
     * blocked (1/0), #reduced basis, Krull dimension, degree, #S-pairs].
     */
    public static RationalMatrix incidence95(RationalVector v) { noArg(ints(v, "incidence-95 takes []"), "incidence-95"); return Session77Base.cached("s95inc", () -> { Session69Certificates.Table t = table();
        int np = 0, agM = 0, agE = 0, meet = 0, eq = 0; Set<String> pats = new TreeSet<>();
        for (Session84Base.Star s : stars()) { List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = pl(s);
            for (int i = 0; i < L.size(); i++) for (int j = i + 1; j < L.size(); j++) { np++; boolean w0 = Qi.isZero(wedge4(P.get(i), P.get(j))[0]) && Qi.isZero(wedge4(P.get(i), P.get(j))[1]) && Qi.isZero(wedge4(P.get(i), P.get(j))[2]) && Qi.isZero(wedge4(P.get(i), P.get(j))[3]) && Qi.isZero(wedge4(P.get(i), P.get(j))[4]);
                boolean m = dimSum(L.get(i), L.get(j)) <= 3; if (w0 == m) agM++; boolean par = Qi.rank(new RationalComplex[][]{P.get(i), P.get(j)}) == 1, same = L.get(i).equals(L.get(j)); if (par == same) agE++; if (same) eq++; else if (m) meet++; }
            List<Sp> D = new ArrayList<>(); for (Sp x : L) if (!D.contains(x)) D.add(x); int mp = 0, pp = 0; for (int i = 0; i < D.size(); i++) for (int j = i + 1; j < D.size(); j++) { pp++; if (dimSum(D.get(i), D.get(j)) <= 3) mp++; }
            Sp cap = D.get(0), sum = D.get(0); for (Sp x : D) { cap = Session86Base.cap(cap, x); sum = Session86Base.sum(sum, x); } int code = D.size() * 1000 + mp * 10 + (cap.dim() > 0 ? 1 : 0) * 2 + (sum.dim() <= 4 ? 1 : 0);
            pats.add(L.size() + ":" + code); t.row(17255, s.idx, L.size(), D.size(), mp, pp, cap.dim() > 0, sum.dim() <= 4, code); }
        t.row(7255, np, agM, agE, meet, eq); t.row(27255, stars().size(), pats.size());
        for (int kind = 1; kind <= 3; kind++) { int n = kind == 3 ? 30 : 20; List<Session95Poly.P> F = new ArrayList<>(); for (int c = 0; c < n / 10; c++) F.addAll(pluckerQuadrics(n, 10 * c, GREVLEX));
            if (kind == 1) F.addAll(wedgeForms(n, 0, 10, GREVLEX)); if (kind == 3) { F.addAll(wedgeForms(n, 0, 10, GREVLEX)); F.addAll(wedgeForms(n, 0, 20, GREVLEX)); F.addAll(wedgeForms(n, 10, 20, GREVLEX)); }
            if (kind == 2) for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) F.add(quad(n, GREVLEX, a, 10 + b, 1).add(quad(n, GREVLEX, b, 10 + a, 1), Rational.ONE.negate(), null));
            int budget = kind == 3 ? 3000 : 20000; Session95Poly.GB g = null; try { g = Session95Poly.groebner(F, budget, 2000); } catch (Session95Poly.Budget b) { g = null; }
            if (g != null) { long[] dd = Session95Poly.dimDeg(Session95Poly.hilbertNumerator(Session95Poly.leading(g.basis)), n); t.row(7256, kind, g == null, g.basis.size(), dd[0], dd[1], g.pairs); } else t.row(7256, kind, g == null, NA, NA, NA, budget); }
        return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ characters
    static final int[][] W2 = new int[10][]; static { for (int t = 0; t < 10; t++) { W2[t] = new int[5]; W2[t][PR[t][0]]++; W2[t][PR[t][1]]++; } }
    static String key(int[] w) { return Arrays.toString(w); }
    static int[] parse(String k) { String[] s = k.substring(1, k.length() - 1).split(", "); int[] o = new int[s.length]; for (int i = 0; i < s.length; i++) o[i] = Integer.parseInt(s[i]); return o; }
    /** Weight multiplicities of S^d(Lambda^2 C^5) (multisets of the 10 weights e_a + e_b). */
    static Map<String, Long> symPower(int d) { Map<String, Long> m = new HashMap<>(); sp(d, 0, new int[5], m); return m; }
    private static void sp(int d, int from, int[] w, Map<String, Long> m) { if (d == 0) { m.merge(key(w), 1L, Long::sum); return; } for (int t = from; t < 10; t++) { for (int a = 0; a < 5; a++) w[a] += W2[t][a]; sp(d - 1, t, w, m); for (int a = 0; a < 5; a++) w[a] -= W2[t][a]; } }
    static Map<String, Long> conv(Map<String, Long> a, Map<String, Long> b) { Map<String, Long> o = new HashMap<>(); for (Map.Entry<String, Long> x : a.entrySet()) { int[] wx = parse(x.getKey()); for (Map.Entry<String, Long> y : b.entrySet()) { int[] wy = parse(y.getKey()), w = new int[5]; for (int i = 0; i < 5; i++) w[i] = wx[i] + wy[i]; o.merge(key(w), x.getValue() * y.getValue(), Long::sum); } } return o; }
    static final List<int[]> S5 = perms(5);
    static List<int[]> perms(int n) { List<int[]> o = new ArrayList<>(); perm(new int[n], new boolean[n], 0, o); return o; }
    private static void perm(int[] p, boolean[] u, int i, List<int[]> o) { if (i == p.length) { o.add(p.clone()); return; } for (int x = 0; x < p.length; x++) if (!u[x]) { u[x] = true; p[i] = x; perm(p, u, i + 1, o); u[x] = false; } }
    static int sign(int[] p) { int s = 1; for (int i = 0; i < p.length; i++) for (int j = i + 1; j < p.length; j++) if (p[i] > p[j]) s = -s; return s; }
    /** Brauer / Racah-Speiser: multiplicity of the GL5 irreducible lambda = sum_w sgn(w) m(lambda + rho - w rho), rho = (4,3,2,1,0). Returns map dominant lambda -&gt; multiplicity (nonzero only). */
    static Map<String, Long> decompose(Map<String, Long> ch) { int[] rho = {4, 3, 2, 1, 0}; Map<String, Long> out = new TreeMap<>();
        for (String k : ch.keySet()) { int[] l = parse(k); boolean dom = true; for (int i = 0; i < 4; i++) if (l[i] < l[i + 1]) dom = false; if (!dom) continue; long s = 0;
            for (int[] w : S5) { int[] mu = new int[5]; for (int i = 0; i < 5; i++) mu[i] = l[i] + rho[i] - rho[w[i]]; Long m = ch.get(key(mu)); if (m != null) s += sign(w) * m; } if (s != 0) out.put(k, s); }
        return out; }
    static long weylDim(int[] l) { int[] rho = {4, 3, 2, 1, 0}; BigInteger num = BigInteger.ONE, den = BigInteger.ONE; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { num = num.multiply(BigInteger.valueOf(l[i] - l[j] + j - i)); den = den.multiply(BigInteger.valueOf(j - i)); } return num.divide(den).longValue(); }
    /** Multidegrees (d_1 &gt;= ... &gt;= d_k &gt;= 1), k &lt;= 4, d_i &lt;= 3. */
    static List<int[]> profile() { List<int[]> o = new ArrayList<>(); for (int k = 1; k <= 4; k++) md(k, 3, new int[k], 0, o); return o; }
    private static void md(int k, int max, int[] d, int i, List<int[]> o) { if (i == k) { o.add(d.clone()); return; } for (int x = max; x >= 1; x--) { d[i] = x; md(k, x, d, i + 1, o); } }

    // ------------------------------------------------------------------------------------------------------------ two-epsilon bracket invariants
    static RationalComplex[][] anti(RationalComplex[] p) { RationalComplex[][] P = Qi.zero(5, 5); for (int t = 0; t < 10; t++) { P[PR[t][0]][PR[t][1]] = p[t]; P[PR[t][1]][PR[t][0]] = p[t].negate(); } return P; }
    static final List<int[]> S5P = perms(5);
    /** w(p, q)_e = sum eps_{abcde} P^{ab} Q^{cd}. */
    static RationalComplex[] w(RationalComplex[] p, RationalComplex[] q) { RationalComplex[][] P = anti(p), Q = anti(q); RationalComplex[] o = Qi.zeros(5); for (int[] s : S5P) { RationalComplex x = P[s[0]][s[1]].multiply(Q[s[2]][s[3]]); if (Qi.isZero(x)) continue; o[s[4]] = sign(s) > 0 ? o[s[4]].add(x) : o[s[4]].subtract(x); } return o; }
    /** Bracket B(p, q, r, s, u) = sum_{a,b} w(s, u)_a R^{ab} w(p, q)_b (SL5-invariant of degree 5, two epsilons). */
    static RationalComplex bracket(RationalComplex[] p, RationalComplex[] q, RationalComplex[] r, RationalComplex[] s, RationalComplex[] u) { RationalComplex[] a = w(s, u), b = w(p, q); RationalComplex[][] R = anti(r); RationalComplex o = Qi.ZERO;
        for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) o = o.add(a[i].multiply(R[i][j]).multiply(b[j])); return o; }
    /** All slot assignments of copies 0..k-1 to the 5 bracket slots with the given multidegree (multiset). */
    static List<int[]> slotAssignments(int[] d) { List<int[]> o = new ArrayList<>(); slot(d.clone(), new int[5], 0, o); return o; }
    private static void slot(int[] rem, int[] cur, int i, List<int[]> o) { if (i == 5) { o.add(cur.clone()); return; } for (int c = 0; c < rem.length; c++) if (rem[c] > 0) { rem[c]--; cur[i] = c; slot(rem, cur, i + 1, o); rem[c]++; } }
    static RationalComplex[] randomP(Random r) { RationalComplex[] p = new RationalComplex[10]; for (int i = 0; i < 10; i++) p[i] = Qi.of(r.nextInt(7) - 3, 0); return p; }
    /** Rank of the span of the bracket invariants of multidegree d (evaluated at enough exact random points; rank is a certified lower bound of the span dimension). */
    static int bracketRank(int[] d, int points) { List<int[]> as = slotAssignments(d); Random r = new Random(9500 + Arrays.hashCode(d)); RationalComplex[][] M = Qi.zero(points, as.size());
        for (int pt = 0; pt < points; pt++) { RationalComplex[][] cp = new RationalComplex[d.length][]; for (int c = 0; c < d.length; c++) cp[c] = randomP(r); for (int j = 0; j < as.size(); j++) { int[] a = as.get(j); M[pt][j] = bracket(cp[a[0]], cp[a[1]], cp[a[2]], cp[a[3]], cp[a[4]]); } }
        return Qi.rank(M); }

    /**
     * T7257-T7258 ({@code CCDRFinitePath.characters-95}). Input []. Coefficient field Q; basis: the monomials in the Pluecker coordinates p_ab (a &lt; b, lexicographic) of each copy; GL5 weights e_a + e_b.
     * Per multidegree (d_1 &gt;= ... &gt;= d_k), k &lt;= 4, d_i &lt;= 3: [7257, k, d1, d2, d3, d4, dim (sum of weight multiplicities), #distinct dominant constituents, #irreducible summands (with multiplicity), sum of Weyl dimensions
     * (= dim, 1/0), trivial multiplicity (SL5 invariants: constituents (c,c,c,c,c))]; bracket rows for total degree 5 [7258, k, d1, d2, d3, d4, invariant dimension, #bracket slot assignments, rank of brackets, basis certified (1/0)];
     * Molien-Weyl [17258, 0 = NOT_RUN (no fully specified residue calculation in this profile)]; FFT scope [27258, two-epsilon brackets of degree 5 implemented (1), unrestricted FFT engine (0)].
     */
    public static RationalMatrix characters95(RationalVector v) { noArg(ints(v, "characters-95 takes []"), "characters-95"); return Session77Base.cached("s95chr", () -> { Session69Certificates.Table t = table();
        Map<Integer, Map<String, Long>> sym = new HashMap<>(); for (int d = 1; d <= 3; d++) sym.put(d, symPower(d));
        for (int[] d : profile()) { Map<String, Long> ch = sym.get(d[0]); for (int i = 1; i < d.length; i++) ch = conv(ch, sym.get(d[i])); long dim = 0; for (long x : ch.values()) dim += x;
            Map<String, Long> dec = decompose(ch); long summ = 0, wd = 0, triv = 0; for (Map.Entry<String, Long> en : dec.entrySet()) { int[] l = parse(en.getKey()); summ += en.getValue(); wd += en.getValue() * weylDim(l); boolean c = true; for (int i = 1; i < 5; i++) if (l[i] != l[0]) c = false; if (c) triv += en.getValue(); }
            int[] dd = Arrays.copyOf(d, 4); t.row(7257, d.length, dd[0], dd[1], dd[2], dd[3], dim, dec.size(), summ, wd == dim, triv);
            int tot = 0; for (int x : d) tot += x; if (tot == 5) { int n = slotAssignments(d).size(); int rk = bracketRank(d, Math.max(4, (int) triv + 3)); t.row(7258, d.length, dd[0], dd[1], dd[2], dd[3], triv, n, rk, rk == triv); } }
        t.row(17258, MOLIEN_NOT_RUN); t.row(27258, SCOPE_TWO_EPSILON_BRACKETS, SCOPE_NO_FFT_ENGINE); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ nullcone, Hesselink, blindness
    /** Weights (sum-zero, times 5) of the Pluecker support of the configuration in the basis g (columns). */
    static Set<String> support(List<RationalComplex[]> P, RationalComplex[][] g) { RationalComplex[][] gi = inverse(g); Set<String> o = new TreeSet<>(); for (RationalComplex[] p : P) { RationalComplex[] q = act2(gi, p); for (int t = 0; t < 10; t++) if (!Qi.isZero(q[t])) { int[] w = new int[5]; for (int a = 0; a < 5; a++) w[a] = 5 * W2[t][a] - 2; o.add(key(w)); } } return o; }
    /** Minimal-norm point beta of the convex hull of the weights (exact; enumeration of affinely independent subsets of size &lt;= 5); returns {num..., den} scaled, or null when 0 is in the hull. */
    static Rational[] minNorm(Set<String> ws) { List<int[]> W = new ArrayList<>(); for (String k : ws) W.add(parse(k)); Rational[] best = null; Rational bn = null; int n = W.size();
        for (int mask = 1; mask < (1 << n); mask++) { if (Integer.bitCount(mask) > 5) continue; List<int[]> S = new ArrayList<>(); for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) S.add(W.get(i)); Rational[] lam = affineMin(S); if (lam == null) continue;
            boolean pos = true; for (Rational x : lam) if (x.signum() < 0) pos = false; if (!pos) continue; Rational[] b = new Rational[5]; for (int a = 0; a < 5; a++) { Rational s = Rational.ZERO; for (int i = 0; i < S.size(); i++) s = s.add(lam[i].multiply(Rational.of(S.get(i)[a]))); b[a] = s; }
            Rational nb = Rational.ZERO; for (Rational x : b) nb = nb.add(x.multiply(x)); boolean opt = true; for (int[] w0 : W) { Rational d = Rational.ZERO; for (int a = 0; a < 5; a++) d = d.add(b[a].multiply(Rational.of(w0[a]))); if (d.compareTo(nb) < 0) opt = false; }
            if (opt && (bn == null || nb.compareTo(bn) < 0)) { bn = nb; best = b; } }
        return best; }
    /** Barycentric coordinates of the min-norm point of the affine hull of S (Gram system), or null if degenerate. */
    static Rational[] affineMin(List<int[]> S) { int k = S.size(); Rational[][] A = new Rational[k + 1][k + 2]; for (int i = 0; i <= k; i++) for (int j = 0; j <= k + 1; j++) A[i][j] = Rational.ZERO;
        for (int i = 0; i < k; i++) { for (int j = 0; j < k; j++) { long s = 0; for (int a = 0; a < 5; a++) s += (long) S.get(i)[a] * S.get(j)[a]; A[i][j] = Rational.of(s); } A[i][k] = Rational.ONE; A[k][i] = Rational.ONE; }
        A[k][k + 1] = Rational.ONE; // [G 1; 1^T 0] [lam; -mu] = [0; 1]
        int n = k + 1; for (int c = 0, r = 0; c < n; c++) { int p = -1; for (int i = r; i < n; i++) if (A[i][c].signum() != 0) { p = i; break; } if (p < 0) return null; Rational[] tmp = A[p]; A[p] = A[r]; A[r] = tmp; Rational iv = Rational.ONE.divide(A[r][c]); for (int j = 0; j <= n; j++) A[r][j] = A[r][j].multiply(iv);
            for (int i = 0; i < n; i++) if (i != r && A[i][c].signum() != 0) { Rational f = A[i][c]; for (int j = 0; j <= n; j++) A[i][j] = A[i][j].subtract(f.multiply(A[r][j])); } r++; }
        Rational[] lam = new Rational[k]; for (int i = 0; i < k; i++) lam[i] = A[i][n]; return lam; }
    static boolean allZeroBeta(Rational[] b) { if (b == null) return true; for (Rational x : b) if (x.signum() != 0) return false; return true; }
    /** Flag chain adapted to the configuration: intersection of all lines, the lines themselves, their span. */
    static List<Sp> flag(List<Sp> L) { Sp cap = L.get(0), sum = L.get(0); for (Sp x : L) { cap = Session86Base.cap(cap, x); sum = Session86Base.sum(sum, x); } List<Sp> o = new ArrayList<>(); o.add(cap); o.add(L.get(0)); o.add(sum); return o; }
    /** Values of every degree-5 bracket on 5-tuples of labels (with repetition): #nonzero. */
    static int nonzeroBrackets(List<RationalComplex[]> P) { int nz = 0; int k = P.size(); int[] ix = new int[5]; for (int c = 0; c < Math.pow(k, 5); c++) { int x = c; for (int i = 0; i < 5; i++) { ix[i] = x % k; x /= k; }
            if (!Qi.isZero(bracket(P.get(ix[0]), P.get(ix[1]), P.get(ix[2]), P.get(ix[3]), P.get(ix[4])))) nz++; } return nz; }
    /**
     * T7259-T7262 ({@code CCDRFinitePath.nullcone-95}). Input []. One-line stars [7259, star, #labels, adapted basis exact (1/0), all support weights positive under lambda = (3,3,-2,-2,-2) (1/0), #nonzero degree-5 brackets];
     * per star Hesselink data [7260, star, one-line (1/0), S94 AD-142 status (1 unstable, 0 stable, -1 not in AD-142 list), standard-torus unstable (1/0), flag-torus unstable (1/0), |beta|^2 numerator, |beta|^2 denominator (flag torus, sum-zero weights x5),
     * #nonzero degree-5 brackets]; summary [17260, #stars, #one-line, #one-line flag-torus unstable, #multi-line flag-torus unstable, #standard-torus unstable, #torus-semistable in both, #stars with a nonzero bracket, star with nonzero bracket all torus-semistable (1/0)];
     * A3 optimal [27260, |lambda|^2 of lambda = (3,3,-2,-2,-2) (= 25 |beta|^2 of lambda/5), lambda in the sum-zero Lie algebra of the torus (1/0)]; blindness [7261, #nullcone (unstable) stars with a nonzero bracket (0 required by Hilbert-Mumford), #one-line stars with a nonzero bracket];
     * [7262, Rule 117 hook: no unstable star carries a nonzero bracket (1/0; any SL5-invariant selector vanishes on all nullcone stars)].
     */
    public static RationalMatrix nullcone95(RationalVector v) { noArg(ints(v, "nullcone-95 takes []"), "nullcone-95"); return Session77Base.cached("s95nul", () -> { Session69Certificates.Table t = table();
        Map<Integer, Integer> ad = new HashMap<>(); RationalMatrix a3c = Session94A3.a3Cert94(Session89Local.EMPTY); for (int r = 0; r < a3c.rows(); r++) if (a3c.get(r, 0).equals(Rational.of(7081))) ad.put(a3c.get(r, 1).numerator().intValue(), a3c.get(r, 9).signum());
        int ns = 0, one = 0, oneU = 0, mlU = 0, stdU = 0, semi = 0, nzStars = 0, nzUnstable = 0, nzOne = 0; boolean nzSemi = true;
        for (Session84Base.Star s : stars()) { ns++; List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = pl(s); boolean ol = Session86Base.npu(s); int nzb = nonzeroBrackets(P);
            if (ol) { one++; RationalComplex[][] g = adapted(Collections.singletonList(L.get(0))); Set<String> sup = support(P, g); boolean pos = true; int[] lam = {3, 3, -2, -2, -2};
                for (String k : sup) { int[] w = parse(k); long d = 0; for (int a = 0; a < 5; a++) d += (long) lam[a] * (w[a] + 2); if (d <= 0) pos = false; } t.row(7259, s.idx, L.size(), Qi.rank(g) == 5, pos, nzb); }
            Rational[] bs = minNorm(support(P, Qi.identity(5))), bf = minNorm(support(P, adapted(flag(L)))); boolean us = !allZeroBeta(bs), uf = !allZeroBeta(bf); Rational nb = Rational.ZERO; if (bf != null) for (Rational x : bf) nb = nb.add(x.multiply(x));
            if (ol && uf) oneU++; if (!ol && uf) mlU++; if (us) stdU++; if (!us && !uf) semi++; if (nzb > 0) { nzStars++; if (us || uf) nzSemi = false; if (us || uf || ol) nzUnstable++; if (ol) nzOne++; }
            t.row(7260, s.idx, ol, ad.getOrDefault(s.idx, -1), us, uf, nb.numerator(), nb.denominator(), nzb); }
        t.row(17260, ns, one, oneU, mlU, stdU, semi, nzStars, nzSemi); int[] lamA = {3, 3, -2, -2, -2}; int l2 = 0, l1 = 0; for (int x : lamA) { l2 += x * x; l1 += x; } t.row(27260, l2, l1 == 0); t.row(7261, nzUnstable, nzOne); t.row(7262, nzUnstable == 0); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ U5 traces and characterisations
    static RationalComplex tr(List<RationalComplex[][]> Ps, int... w) { RationalComplex[][] M = Qi.identity(5); for (int i : w) M = Qi.mul(M, Ps.get(i)); return Qi.trace(M); }
    /**
     * T7263-T7264 ({@code CCDRFinitePath.traces-95}). Input []. Per star [7263, star, #labels, #distinct tr(P_i P_j) values (i &lt; j), min tr(P_i P_j) num, den, all tr(P_i P_j) = 2 (1/0), trace class id];
     * [17263, #stars, #trace classes (word length &lt;= 3 signatures), #incidence-pattern classes, #classes of (pattern, trace signature)]; characterisations equivalent to A3 on the 84 stars
     * [7264, characterisation (1 p_i parallel p_j, 2 Gram rank 1 of Pluecker vectors, 3 commutant (u(5)-stabiliser) dimension 13, 4 tr(P_i P_j) = 2, 5 joint Peirce-2 span dimension 1), #stars where it equals A3, all 84 (1/0),
     * the characterisation is a RESTATEMENT of A3 when it agrees on all stars].
     */
    public static RationalMatrix traces95(RationalVector v) { noArg(ints(v, "traces-95 takes []"), "traces-95"); return Session77Base.cached("s95trc", () -> { Session69Certificates.Table t = table();
        Map<String, Integer> cls = new LinkedHashMap<>(); Set<String> pat = new TreeSet<>(), both = new TreeSet<>(); int[] eqA3 = new int[6]; int ns = 0;
        for (Session84Base.Star s : stars()) { ns++; List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = pl(s); List<RationalComplex[][]> Ps = new ArrayList<>(); for (Sp N : L) Ps.add(Session94A3.proj(N)); int k = L.size(); boolean a3 = Session94A3.a3(L);
            List<String> w2 = new ArrayList<>(), w3 = new ArrayList<>(); Set<String> d2 = new TreeSet<>(); Rational mn = null; boolean all2 = true;
            for (int i = 0; i < k; i++) for (int j = i + 1; j < k; j++) { RationalComplex x = tr(Ps, i, j); w2.add(x.toString()); d2.add(x.toString()); if (!x.equals(Qi.of(2, 0))) all2 = false; if (mn == null || x.real.compareTo(mn) < 0) mn = x.real; }
            for (int i = 0; i < k; i++) for (int j = i + 1; j < k; j++) for (int l = j + 1; l < k; l++) { w3.add(tr(Ps, i, j, l).toString()); w3.add(tr(Ps, i, l, j).toString()); }
            Collections.sort(w2); Collections.sort(w3); String sig = k + "|" + w2 + "|" + w3; cls.putIfAbsent(sig, cls.size());
            List<Sp> D = new ArrayList<>(); for (Sp x : L) if (!D.contains(x)) D.add(x); int mp = 0; for (int i = 0; i < D.size(); i++) for (int j = i + 1; j < D.size(); j++) if (dimSum(D.get(i), D.get(j)) <= 3) mp++; String pc = k + ":" + D.size() + ":" + mp; pat.add(pc); both.add(pc + "#" + sig);
            if (mn == null) mn = Rational.of(2); t.row(7263, s.idx, k, d2.size(), mn.numerator(), mn.denominator(), all2, cls.get(sig));
            boolean c1 = true; for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) if (Qi.rank(new RationalComplex[][]{P.get(i), P.get(j)}) != 1) c1 = false;
            boolean c2 = Qi.rank(P.toArray(new RationalComplex[0][])) == 1, c3 = Session94A3.commDim(L) == 13, c4 = all2;
            List<RationalComplex[]> v2 = new ArrayList<>(); for (Sp N : L) v2.addAll(peirce(N)[2].vecs()); boolean c5 = Session86Base.span(10, v2).dim() == 1;
            boolean[] c = {false, c1, c2, c3, c4, c5}; for (int q = 1; q <= 5; q++) if (c[q] == a3) eqA3[q]++; }
        t.row(17263, ns, cls.size(), pat.size(), both.size()); for (int q = 1; q <= 5; q++) t.row(7264, q, eqA3[q], eqA3[q] == ns); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ Peirce spaces of rank-one tripotents in the alternating Jordan pair
    /** Peirce spaces of the rank-one tripotent l (2-plane) in Lambda^2 C^5: V2 = Lambda^2 l, V1 = l ^ l_perp, V0 = Lambda^2 l_perp (h-orthogonal complement). Returns spans in Pluecker coordinates. */
    static Sp[] peirce(Sp l) { List<RationalComplex[]> cj = new ArrayList<>(); for (RationalComplex[] x : l.vecs()) cj.add(Qi.conj(x)); Sp lp = Session86Base.ker(5, cj); List<RationalComplex[]> a = l.vecs(), b = lp.vecs(); List<RationalComplex[]> v2 = new ArrayList<>(), v1 = new ArrayList<>(), v0 = new ArrayList<>();
        v2.add(wedge2(a.get(0), a.get(1))); for (RationalComplex[] x : a) for (RationalComplex[] y : b) v1.add(wedge2(x, y)); for (int i = 0; i < b.size(); i++) for (int j = i + 1; j < b.size(); j++) v0.add(wedge2(b.get(i), b.get(j)));
        return new Sp[]{Session86Base.span(10, v0), Session86Base.span(10, v1), Session86Base.span(10, v2)}; }
    static RationalComplex[] wedge2(RationalComplex[] u, RationalComplex[] v) { RationalComplex[] o = new RationalComplex[10]; for (int t = 0; t < 10; t++) o[t] = u[PR[t][0]].multiply(v[PR[t][1]]).subtract(u[PR[t][1]].multiply(v[PR[t][0]])); return o; }
    static boolean in(Sp S, RationalComplex[] x) { List<RationalComplex[]> v = new ArrayList<>(S.vecs()); v.add(x); return Session86Base.span(S.n, v).dim() == S.dim(); }
    /**
     * T7265-T7266 ({@code CCDRFinitePath.peirce-95}). Input []. Regression with the EJP nested flag [7265, flag dims 27, 16, 10, 6 reproduced by ejp-nested-peirce-flag (1/0)]; per star [17265, star, #labels,
     * Peirce dims (V0, V1, V2) of label 1, dim of the joint V2 span, dim of the joint V0 intersection, #ordered pairs with p_j in V2(p_i) + V1(p_i), #ordered pairs with p_j in V2(p_i) + V0(p_i)];
     * candidate Peirce conditions vs A3 [7266, condition (1 joint V2 span dim 1, 2 joint V0 intersection dim 3, 3 all p_j in V2 + V1 of every p_i (pairwise meeting), 4 all p_j in V2 + V0 of every p_i), #stars equal to A3,
     * equivalent on 84 (1/0), first counterexample star (-1 none), encodes one line (1/0)].
     */
    public static RationalMatrix peirce95(RationalVector v) { noArg(ints(v, "peirce-95 takes []"), "peirce-95"); return Session77Base.cached("s95prc", () -> { Session69Certificates.Table t = table();
        RationalMatrix nf = Session69Certificates.nestedFlag(new RationalVector(new Rational[]{Rational.ZERO})); boolean flag = false; for (int r = 0; r < nf.rows(); r++) { StringBuilder b = new StringBuilder(); for (int c = 0; c < nf.columns(); c++) b.append(nf.get(r, c)).append(','); if (b.toString().contains("27,16,10,6")) flag = true; }
        t.row(7265, flag); int[] eq = new int[5], cex = {0, -1, -1, -1, -1};
        for (Session84Base.Star s : stars()) { List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = pl(s); int k = L.size(); List<Sp[]> pe = new ArrayList<>(); for (Sp l : L) pe.add(peirce(l));
            List<RationalComplex[]> v2 = new ArrayList<>(); for (Sp[] x : pe) v2.addAll(x[2].vecs()); int j2 = Session86Base.span(10, v2).dim(); Sp j0 = pe.get(0)[0]; for (Sp[] x : pe) j0 = Session86Base.cap(j0, x[0]);
            int c21 = 0, c20 = 0; for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) { if (in(Session86Base.sum(pe.get(i)[2], pe.get(i)[1]), P.get(j))) c21++; if (in(Session86Base.sum(pe.get(i)[2], pe.get(i)[0]), P.get(j))) c20++; }
            t.row(17265, s.idx, k, pe.get(0)[0].dim(), pe.get(0)[1].dim(), pe.get(0)[2].dim(), j2, j0.dim(), c21, c20); boolean a3 = Session94A3.a3(L);
            boolean[] c = {false, j2 == 1, j0.dim() == 3, c21 == k * k, c20 == k * k}; for (int q = 1; q <= 4; q++) { if (c[q] == a3) eq[q]++; else if (cex[q] < 0) cex[q] = s.idx; } }
        int[] enc = {0, 1, 1, 0, 0}; for (int q = 1; q <= 4; q++) t.row(7266, q, eq[q], eq[q] == stars().size(), cex[q], enc[q]); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ orbit closures, stabilisers, descent, star 71
    /** 1-PS limit (t -&gt; 0) of the configuration under beta in the basis g: each label replaced by its lowest-weight component (projective limit). */
    static List<RationalComplex[]> limit(List<RationalComplex[]> P, RationalComplex[][] g, Rational[] beta) { RationalComplex[][] gi = inverse(g); List<RationalComplex[]> o = new ArrayList<>();
        for (RationalComplex[] p : P) { RationalComplex[] q = act2(gi, p); Rational mn = null; Rational[] wt = new Rational[10]; for (int t = 0; t < 10; t++) { Rational s = Rational.ZERO; for (int a = 0; a < 5; a++) s = s.add(beta[a].multiply(Rational.of(W2[t][a] * 5L - 2))); wt[t] = s; if (!Qi.isZero(q[t]) && (mn == null || s.compareTo(mn) < 0)) mn = s; }
            RationalComplex[] r = Qi.zeros(10); for (int t = 0; t < 10; t++) if (!Qi.isZero(q[t]) && wt[t].equals(mn)) r[t] = q[t]; o.add(r); } return o; }
    static String classOf(List<RationalComplex[]> P) { List<Sp> D = new ArrayList<>(); for (RationalComplex[] p : P) { Sp l = lineOf(p); if (!D.contains(l)) D.add(l); } int mp = 0; for (int i = 0; i < D.size(); i++) for (int j = i + 1; j < D.size(); j++) if (dimSum(D.get(i), D.get(j)) <= 3) mp++;
        Sp cap = D.get(0), sum = D.get(0); for (Sp x : D) { cap = Session86Base.cap(cap, x); sum = Session86Base.sum(sum, x); } return D.size() + ":" + mp + ":" + cap.dim() + ":" + sum.dim(); }
    /** The 2-plane of a decomposable p (span of the columns of its antisymmetric matrix). */
    static Sp lineOf(RationalComplex[] p) { RationalComplex[][] P = anti(p); List<RationalComplex[]> c = new ArrayList<>(); for (int j = 0; j < 5; j++) c.add(Qi.column(P, j)); return Session86Base.span(5, c); }
    /** Dimension of the projective stabiliser {X in gl5 : Lambda^2(X) p_i in C p_i} minus the scalars (sl5 part). */
    static int stabDim(List<RationalComplex[]> P) { List<Sp> D = new ArrayList<>(); for (RationalComplex[] p : P) { Sp l = lineOf(p); if (!D.contains(l)) D.add(l); }
        List<RationalComplex[]> rows = new ArrayList<>(); for (Sp l : D) { List<RationalComplex[]> ann = Session86Base.ann(l).vecs(); for (RationalComplex[] f : ann) for (RationalComplex[] x : l.vecs()) { RationalComplex[] r = Qi.zeros(25); for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) r[a * 5 + b] = f[a].multiply(x[b]); rows.add(r); } }
        int ker = 25 - (rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][]))); return ker - 1; }
    /**
     * T7267-T7271 ({@code CCDRFinitePath.closures-95}). Input []. 1-PS limits [7267, star, class id, flag-torus beta exists (1/0), limit class id, limit is one-line (1/0)]; Hasse data [17267, #classes, #distinct closure edges (class -&gt; limit class, different),
     * #stars whose limit is one-line]; stabilisers [7268, star, sl5 stabiliser dimension of the line set, u(5) commutant dimension, one-line (1/0)] with [17268, #one-line with sl5 stabiliser 18 and u(5) commutant 13];
     * descent [7269, #generators of I_desc (2 x 2 minors p_I q_J - p_J q_I), #in the native ideal (Pluecker + incidence) by normal form, native ideal reduced basis size]; [7270, A3 generator needed (1/0)];
     * star 71 [7271, #labels, class id, #nonzero degree-5 brackets, all tr(P_i P_j) = 2 (1/0), u(5) commutant dimension, flag-torus unstable (1/0), separated from A3 by an unweighted invariant (1/0)].
     */
    public static RationalMatrix closures95(RationalVector v) { noArg(ints(v, "closures-95 takes []"), "closures-95"); return Session77Base.cached("s95clo", () -> { Session69Certificates.Table t = table();
        Map<String, Integer> cid = new LinkedHashMap<>(); Set<String> edges = new TreeSet<>(); int toOne = 0, oneStab = 0;
        for (Session84Base.Star s : stars()) { List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = pl(s); String c = classOf(P); cid.putIfAbsent(c, cid.size()); RationalComplex[][] g = adapted(flag(L)); Rational[] b = minNorm(support(P, g));
            int lc = -1; boolean lo = false; if (!allZeroBeta(b)) { List<RationalComplex[]> lim = limit(P, g, b); String c2 = classOf(lim); cid.putIfAbsent(c2, cid.size()); lc = cid.get(c2); lo = c2.startsWith("1:"); if (lc != cid.get(c)) edges.add(cid.get(c) + ">" + lc); if (lo) toOne++; }
            t.row(7267, s.idx, cid.get(c), !allZeroBeta(b), lc, lo); int sd = stabDim(P), cd = Session94A3.commDim(L); boolean ol = Session86Base.npu(s); if (ol && sd == 18 && cd == 13) oneStab++; t.row(7268, s.idx, sd, cd, ol); }
        t.row(17267, cid.size(), edges.size(), toOne); t.row(17268, oneStab);
        int n = 20; List<Session95Poly.P> nat = new ArrayList<>(pluckerQuadrics(n, 0, GREVLEX)); nat.addAll(pluckerQuadrics(n, 10, GREVLEX)); nat.addAll(wedgeForms(n, 0, 10, GREVLEX)); Session95Poly.GB g = Session95Poly.groebner(nat, 20000, 2000); int gen = 0, mem = 0;
        for (int a = 0; a < 10; a++) for (int b2 = a + 1; b2 < 10; b2++) { gen++; if (Session95Poly.member(quad(n, GREVLEX, a, 10 + b2, 1).add(quad(n, GREVLEX, b2, 10 + a, 1), Rational.ONE.negate(), null), g.basis)) mem++; }
        t.row(7269, gen, mem, g.basis.size()); t.row(7270, mem < gen);
        Session84Base.Star s71 = Session94A3.byIdx(71); List<Sp> L = Session94A3.labels(s71); List<RationalComplex[]> P = pl(s71); List<RationalComplex[][]> Ps = new ArrayList<>(); for (Sp N : L) Ps.add(Session94A3.proj(N));
        boolean all2 = true; for (int i = 0; i < L.size(); i++) for (int j = i + 1; j < L.size(); j++) if (!tr(Ps, i, j).equals(Qi.of(2, 0))) all2 = false; int nzb = nonzeroBrackets(P); boolean uf = !allZeroBeta(minNorm(support(P, adapted(flag(L)))));
        t.row(7271, L.size(), cid.get(classOf(P)), nzb, all2, Session94A3.commDim(L), uf, nzb > 0); return t.matrix(); }); }
}
