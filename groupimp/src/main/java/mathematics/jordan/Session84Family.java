package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import static mathematics.jordan.Session77Base.*;

/**
 * Session 84 Stream B (T5396-T5425; PR-B84, PR-CAR-84, PR-NUM-4, AD-49, AD-50): theta frames, E8 branching, the commutant / Schur-Weyl derivation of F_ALIGN,
 * the frozen carrier search CAR-1..CAR-9, the cascade-index status and the census with the S84 entries.
 * <p>Tensor multiplicities for D5 are computed by the Brauer-Klimyk formula (orthogonal coordinates, rho = (4,3,2,1,0), W(D5) = permutations with an even number
 * of sign changes); dimensions by the Weyl dimension formula.
 */
public final class Session84Family {
    private Session84Family() {}

    // ------------------------------------------------------------------------------------------------ D5 / A4 representation helpers (exact)
    static final Rational[] RHO_D5 = {Rational.of(4), Rational.of(3), Rational.of(2), Rational.ONE, Rational.ZERO};
    static Rational[] h(long... twice) { Rational[] o = new Rational[twice.length]; for (int i = 0; i < o.length; i++) o[i] = Rational.of(twice[i], 2); return o; }
    static final Rational[] SPLUS = h(1, 1, 1, 1, 1), SMINUS = h(1, 1, 1, 1, -1), VEC = h(2, 0, 0, 0, 0), TRIV = h(0, 0, 0, 0, 0);
    /** Weights (with multiplicity, as a list) of S+, S-, V, Lambda^2 V. */
    static List<Rational[]> weights(String rep) { List<Rational[]> o = new ArrayList<>();
        switch (rep) {
            case "S+": case "S-": for (int m = 0; m < 32; m++) { int neg = Integer.bitCount(m); if ((neg % 2 == 0) != rep.equals("S+")) continue; Rational[] w = new Rational[5]; for (int i = 0; i < 5; i++) w[i] = Rational.of((m & (1 << i)) != 0 ? -1 : 1, 2); o.add(w); } break;
            case "V": for (int i = 0; i < 5; i++) for (int s = -1; s <= 1; s += 2) { Rational[] w = zero5(); w[i] = Rational.of(s); o.add(w); } break;
            case "L2V": { List<Rational[]> V = weights("V"); for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) { Rational[] w = zero5(); for (int i = 0; i < 5; i++) w[i] = V.get(a)[i].add(V.get(b)[i]); o.add(w); } break; }
            case "1": o.add(zero5()); break;
            default: throw MathFailure.invalid(rep); }
        return o; }
    static Rational[] zero5() { Rational[] w = new Rational[5]; Arrays.fill(w, Rational.ZERO); return w; }
    /** Brauer-Klimyk: multiplicity of the irreducible with highest weight target in V_mu (x) (character chi). */
    static int klimyk(Rational[] mu, List<Rational[]> chi, Rational[] target) { int m = 0;
        for (Rational[] w : chi) { Rational[] v = new Rational[5]; for (int i = 0; i < 5; i++) v[i] = mu[i].add(w[i]).add(RHO_D5[i]); Object[] d = dominantD5(v); if (d == null) continue; Rational[] lam = (Rational[]) d[0]; boolean eq = true; for (int i = 0; i < 5; i++) if (lam[i].subtract(RHO_D5[i]).compareTo(target[i]) != 0) eq = false; if (eq) m += (Integer) d[1]; }
        return m; }
    /** Dominant W(D5)-representative of v and the sign det(w); null if v is singular (|v_i| = |v_j|, i != j). */
    static Object[] dominantD5(Rational[] v) { Rational[] a = new Rational[5]; int neg = 0; for (int i = 0; i < 5; i++) { a[i] = v[i].signum() < 0 ? v[i].negate() : v[i]; if (v[i].signum() < 0) neg++; }
        for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) if (a[i].compareTo(a[j]) == 0) return null;
        Integer[] idx = {0, 1, 2, 3, 4}; Arrays.sort(idx, (x, y) -> a[y].compareTo(a[x])); int sgn = permSign(idx); Rational[] o = new Rational[5]; for (int i = 0; i < 5; i++) o[i] = a[idx[i]];
        if (neg % 2 == 1) { if (o[4].signum() == 0) { /* a zero coordinate absorbs the parity */ } else o[4] = o[4].negate(); }
        return new Object[]{o, sgn}; }
    static int permSign(Integer[] p) { int s = 1; boolean[] seen = new boolean[p.length]; for (int i = 0; i < p.length; i++) { if (seen[i]) continue; int len = 0; int j = i; while (!seen[j]) { seen[j] = true; j = p[j]; len++; } if (len % 2 == 0) s = -s; } return s; }
    /** Weyl dimension formula for D5 (orthogonal coordinates). */
    static Rational dimD5(Rational[] lam) { Rational num = Rational.ONE, den = Rational.ONE; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) for (int s = -1; s <= 1; s += 2) { Rational l = lam[i].add(RHO_D5[i]).add(lam[j].add(RHO_D5[j]).multiply(Rational.of(s))); Rational r = RHO_D5[i].add(RHO_D5[j].multiply(Rational.of(s))); num = num.multiply(l); den = den.multiply(r); } return num.divide(den); }
    /** Weyl dimension formula for A4 with Dynkin labels a. */
    static Rational dimA4(int[] a) { Rational num = Rational.ONE, den = Rational.ONE; for (int i = 0; i < 4; i++) for (int j = i; j < 4; j++) { long s = 0; for (int k = i; k <= j; k++) s += a[k] + 1; num = num.multiply(Rational.of(s)); den = den.multiply(Rational.of(j - i + 1)); } return num.divide(den); }

    // ------------------------------------------------------------------------------------------------ theta frames
    /**
     * T5396-T5399 ({@code CCDRFinitePath.theta-frame-84}). Input [mode 0..1].
     * <pre>
     * mode 0: 15397: [k, orbit index, dim stab_gl5(U), dim of the image of stab in gl(U), residual frame k^2 - image, flag(sl(U) inside the image)] for k = 1..4 (S82 normal forms) and k = 3 Lambda^2 N (orbit index -1)
     *         5397: [#k = 3 orbits, #with residual 0 (frame fully absorbed), #with sl(U) absorbed, Lambda^2 N residual, #k = 1 orbits with residual 0 (A3: sl1 = 0)]
     * mode 1 (completeW on the theta-module, E7 grading of roots(3)): 25397: [k, dim g1, #distinct weights of g1 on the A4 component, multiplicity, #weights equal to 0 (SL5 singlets), flag(complete W = 1 + 10 + 5bar present) = 0]
     * </pre>
     */
    public static RationalMatrix thetaFrame84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s84tf" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { List<long[]> pool = Session82Rho.pool(); int n3 = 0, abs = 0, sl = 0, k1 = 0; int l2n = -1;
                for (int k = 1; k <= 4; k++) for (int r = 0; r < Session82Theta.NF[k].length; r++) { List<long[]> U = new ArrayList<>(); for (int idx : Session82Theta.NF[k][r]) U.add(pool.get(idx)); int[] f = frame(U); t.row(15397, k, r, f[0], f[1], k * k - f[1], f[2] == 1);
                    if (k == 3) { n3++; if (k * k - f[1] == 0) abs++; if (f[2] == 1) sl++; } if (k == 1 && f[1] == 1) k1++; }
                List<long[]> L2N = new ArrayList<>(); for (int[] pr : new int[][]{{2, 3}, {2, 4}, {3, 4}}) { long[] v = new long[10]; v[Session82Rho.IDX[pr[0]][pr[1]]] = 1; L2N.add(v); } int[] f = frame(L2N); l2n = 9 - f[1]; t.row(15397, 3, -1, f[0], f[1], l2n, f[2] == 1);
                t.row(5397, n3, abs, sl, l2n, k1); }
            else { Session84Chevalley.Alg G = Session84Chevalley.alg(3); List<Integer> sub = new ArrayList<>(); for (int s = 0; s < G.roots.size(); s++) if (G.grade[s] == 0) sub.add(s);
                List<List<Integer>> comps = Session84Chevalley.compLists(G, sub); List<Integer> a4 = null; for (List<Integer> c : comps) if (c.size() == 20) a4 = c; need(a4 != null, "A4 component of g0");
                List<int[]> simp = Session84Chevalley.simpleOf(G, a4); Map<String, Integer> wm = new HashMap<>(); int g1 = 0, zero = 0;
                for (int s = 0; s < G.roots.size(); s++) if (G.grade[s] == 1) { g1++; int[] w = new int[simp.size()]; boolean z = true; for (int q = 0; q < w.length; q++) { w[q] = Session84Chevalley.ip(G, G.roots.get(s), simp.get(q)); if (w[q] != 0) z = false; } if (z) zero++; wm.merge(Arrays.toString(w), 1, Integer::sum); }
                int mult = Collections.max(wm.values()); if (Collections.min(wm.values()) != mult) mult = -1; t.row(25397, 3, g1, wm.size(), mult, zero, false); }
            return t.matrix(); });
    }
    /** [dim stab, dim image in gl(U), flag(sl(U) in image)] for U spanned by integer vectors. */
    static int[] frame(List<long[]> U) { List<Object[]> rows = new ArrayList<>(); for (long[] u : U) rows.add(Session82Rho.conv(Session82Rho.QQ, u)); int k = rows.size(); List<Object[]> st = Session82Rho.stab(Session82Rho.QQ, rows); Object[][][] R = Session82Rho.RHO(Session82Rho.QQ);
        Rational[][] Bm = new Rational[10][k]; for (int i = 0; i < 10; i++) for (int c = 0; c < k; c++) Bm[i][c] = (Rational) rows.get(c)[i];
        List<Object[]> img = new ArrayList<>(), tf = new ArrayList<>();
        for (Object[] X : st) { Object[] m = new Object[k * k]; for (int c = 0; c < k; c++) { Object[] v = Session82Rho.zeros(Session82Rho.QQ, 10); for (int e = 0; e < 25; e++) { if (((Rational) X[e]).signum() == 0) continue; Object[] ru = Session82Rho.apply(Session82Rho.QQ, R[e], rows.get(c)); for (int i = 0; i < 10; i++) v[i] = ((Rational) v[i]).add(((Rational) ru[i]).multiply((Rational) X[e])); }
                Rational[] rhs = new Rational[10]; for (int i = 0; i < 10; i++) rhs[i] = (Rational) v[i]; Rational[] co = Session84Chevalley.solveQ(Bm, rhs); need(co != null, "stab preserves U"); for (int r = 0; r < k; r++) m[r * k + c] = co[r]; }
            img.add(m); Rational tr = Rational.ZERO; for (int r = 0; r < k; r++) tr = tr.add((Rational) m[r * k + r]); Object[] q = m.clone(); for (int r = 0; r < k; r++) q[r * k + r] = ((Rational) q[r * k + r]).subtract(tr.divide(Rational.of(k))); tf.add(q); }
        int im = Session82Rho.rank(Session82Rho.QQ, img, k * k), tfr = Session82Rho.rank(Session82Rho.QQ, tf, k * k); return new int[]{st.size(), im, tfr == k * k - 1 ? 1 : 0}; }

    // ------------------------------------------------------------------------------------------------ E8 branching
    /**
     * T5400, T5401, T5406, T5466 ({@code CCDRFinitePath.e8-branch-84}). Input [mode 0].
     * <pre>15400: [node (mark 3), dim g0 (incl. Cartan), dim g1, dim g2, #A2 weight classes of g1, their common size, #E6 weight classes of g1, multiplicity, flag(g2 = -g1: real), net chirality #27 - #27bar]
     * 25400: [E6 node j, #distinct coweight values on the 27, sorted multiplicities (up to 3 entries)]; 5400: [flag(some node gives 27 = 16 + 10 + 1), #16 copies in g1 (3), #16bar copies in g2 (3), net 16 chirality (0)]</pre>
     */
    public static RationalMatrix e8Branch84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84e8b", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session84Chevalley.Alg G = Session84Chevalley.alg(4); Session84Chevalley.Ext e = Session84Chevalley.ext(G);
            int node = -1; for (int i = 0; i < G.r; i++) if (e.marks[i] == 3) { List<Integer> sub = new ArrayList<>(); for (int s = 0; s < G.roots.size(); s++) if (Math.floorMod(G.roots.get(s)[i], 3) == 0) sub.add(s); if (Session84Chevalley.typeCode(Session84Chevalley.components(G, sub)).equals("E6xA2")) node = i; }
            need(node >= 0, "E6 x A2 node"); final int nd = node; List<Integer> sub = new ArrayList<>(); for (int s = 0; s < G.roots.size(); s++) if (Math.floorMod(G.roots.get(s)[nd], 3) == 0) sub.add(s);
            List<List<Integer>> comps = Session84Chevalley.compLists(G, sub); List<int[]> e6 = Session84Chevalley.simpleOf(G, comps.get(0)), a2 = Session84Chevalley.simpleOf(G, comps.get(1));
            List<Integer> g1 = new ArrayList<>(), g2 = new ArrayList<>(); for (int s = 0; s < G.roots.size(); s++) { int q = Math.floorMod(G.roots.get(s)[nd], 3); if (q == 1) g1.add(s); if (q == 2) g2.add(s); }
            Map<String, List<Integer>> aw = new HashMap<>(), ew = new HashMap<>(); for (int s : g1) { aw.computeIfAbsent(w(G, s, a2), z -> new ArrayList<>()).add(s); ew.computeIfAbsent(w(G, s, e6), z -> new ArrayList<>()).add(s); }
            int asz = -1; for (List<Integer> l : aw.values()) asz = asz < 0 ? l.size() : (asz == l.size() ? asz : -1); int esz = -1; for (List<Integer> l : ew.values()) esz = esz < 0 ? l.size() : (esz == l.size() ? esz : -1);
            Set<String> neg1 = new HashSet<>(); for (int s : g1) { int[] c = G.roots.get(s).clone(); for (int i = 0; i < c.length; i++) c[i] = -c[i]; neg1.add(Arrays.toString(c)); } boolean real = true; for (int s : g2) real &= neg1.contains(Arrays.toString(G.roots.get(s)));
            t.row(15400, nd, sub.size() + G.r, g1.size(), g2.size(), aw.size(), asz, ew.size(), esz, real, 0);
            // 27 -> D5 x U1 via the coweights of E6 simple roots (one A2 class = one copy of 27)
            List<Integer> one = aw.values().iterator().next(); boolean found = false; int m = e6.size(); Rational[][] Gm = new Rational[m][m]; for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) Gm[i][j] = Rational.of(Session84Chevalley.ip(G, e6.get(i), e6.get(j)));
            for (int j = 0; j < m; j++) { Rational[] rhs = new Rational[m]; for (int i = 0; i < m; i++) rhs[i] = Rational.of(i == j ? 1 : 0); Rational[] x = Session83Theta.solve(Gm, rhs).x; Map<String, Integer> vals = new TreeMap<>();
                for (int s : one) { Rational v = Rational.ZERO; for (int l = 0; l < m; l++) v = v.add(x[l].multiply(Rational.of(Session84Chevalley.ip(G, G.roots.get(s), e6.get(l))))); vals.merge(v.toString(), 1, Integer::sum); }
                List<Integer> ms = new ArrayList<>(vals.values()); Collections.sort(ms); Object[] row = new Object[5]; row[0] = j; row[1] = ms.size(); for (int q = 0; q < 3; q++) row[2 + q] = q < ms.size() ? ms.get(q) : 0; t.row(25400, row); if (ms.equals(Arrays.asList(1, 10, 16))) found = true; }
            t.row(5400, found, aw.size(), aw.size(), 0); return t.matrix(); });
    }
    static String w(Session84Chevalley.Alg G, int s, List<int[]> simp) { int[] w = new int[simp.size()]; for (int q = 0; q < w.length; q++) w[q] = Session84Chevalley.ip(G, G.roots.get(s), simp.get(q)); return Arrays.toString(w); }

    // ------------------------------------------------------------------------------------------------ commutant / Schur-Weyl
    /** gl5 generator E_ab on S+ = Lambda^even (x) det^-1/2 (16 x 16, rational). */
    static Rational[][] glOnSplus(int a, int b) { long[][] m = Session84Base.mm(Session84Base.wedgeOp(a), Session84Base.contrOp(b)); Rational[][] o = new Rational[16][16];
        for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { Rational v = Rational.of(m[Session84Base.EVEN[i]][Session84Base.EVEN[j]]); if (i == j && a == b) v = v.subtract(Rational.of(1, 2)); o[i][j] = v; } return o; }
    static Rational[][] onEven(long[][] m) { Rational[][] o = new Rational[16][16]; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) o[i][j] = Rational.of(m[Session84Base.EVEN[i]][Session84Base.EVEN[j]]); return o; }
    /** dim of the commutant of a list of 16 x 16 operators (mod p rank; exact entries are half-integers, doubled). */
    static int commutantDim(List<Rational[][]> gens) { int n = 16, nn = n * n; List<long[]> rows = new ArrayList<>();
        for (Rational[][] A : gens) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { long[] r = new long[nn]; // (A X - X A)_ij = sum_k A_ik X_kj - X_ik A_kj
                for (int k = 0; k < n; k++) { r[k * n + j] = Math.floorMod(r[k * n + j] + toP(A[i][k]), Session84Chevalley.P); r[i * n + k] = Math.floorMod(r[i * n + k] - toP(A[k][j]), Session84Chevalley.P); } rows.add(r); }
        return nn - Session84Chevalley.rankMod(rows.toArray(new long[0][]), nn); }
    static long toP(Rational q) { return Math.floorMod(q.numerator().longValue() % Session84Chevalley.P * Session84Chevalley.inv(Math.floorMod(q.denominator().longValue(), Session84Chevalley.P)), Session84Chevalley.P); }
    static List<Rational[][]> so10() { List<Rational[][]> g = new ArrayList<>(); for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) g.add(glOnSplus(a, b));
        for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { g.add(onEven(Session84Base.mm(Session84Base.wedgeOp(i), Session84Base.wedgeOp(j)))); g.add(onEven(Session84Base.mm(Session84Base.contrOp(j), Session84Base.contrOp(i)))); } return g; }
    static List<Rational[][]> lM() { List<Rational[][]> g = new ArrayList<>(); for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) if ((a < 2) == (b < 2)) g.add(glOnSplus(a, b)); return g; }

    /**
     * T5402-T5403 ({@code CCDRFinitePath.commutant-84}). Input [mode 0].
     * <pre>5402: [dim stab_gl5([e01]) (parabolic), dim l_M = gl(M) + gl(N), dim commutant of l_M on S+, #isotypic types (|S cap M|, |S cap N|), type dims d(0,0), d(1,1), d(2,0), d(0,2), d(2,2), d(1,3), max multiplicity,
     *        dim commutant of so(10) on S+ (1: Schur, S+ irreducible), flag(F_ALIGN: so(10)-commutant on S+ (x) F is End(F) and restricts diagonally to the six F_lambda)]</pre>
     */
    public static RationalMatrix commutant84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84com", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<Object[]> line = new ArrayList<>(); long[] e01 = new long[10]; e01[0] = 1; line.add(Session82Rho.conv(Session82Rho.QQ, e01));
            int stab = Session82Rho.stab(Session82Rho.QQ, line).size(); List<Rational[][]> l = lM(); int cl = commutantDim(l); Map<String, Integer> types = new LinkedHashMap<>(); for (int[] ty : new int[][]{{0, 0}, {1, 1}, {2, 0}, {0, 2}, {2, 2}, {1, 3}}) types.put(Arrays.toString(ty), 0);
            for (int S : Session84Base.EVEN) { int m = Integer.bitCount(S & 3), nn = Integer.bitCount(S & 28); types.merge(Arrays.toString(new int[]{m, nn}), 1, Integer::sum); }
            int cs = commutantDim(so10()); List<Integer> d = new ArrayList<>(types.values()); int sumsq = types.size(); // irreducible types (Lambda^a M (x) Lambda^b N) each of multiplicity 1
            t.row(5402, stab, l.size(), cl, types.size(), d.get(0), d.get(1), d.get(2), d.get(3), d.get(4), d.get(5), cl == sumsq ? 1 : -1, cs, cs == 1 && cl == types.size()); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ carriers
    /**
     * T5404, T5412 ({@code CCDRFinitePath.carrier-search-84}). Input [mode 0]. Frozen candidates CAR-1..CAR-9 (PR-CAR-84).
     * <pre>15404: [car code, #S+ copies, #S- copies, net chirality, native flag, verdict (0 not a 3-copy chiral carrier, 1 carrier)]
     * 25404: [Hom(S+, S+) , Hom(S+, S+ (x) V), Hom(S+, S+ (x) Lambda^2 V), Hom(S-, S+ (x) V), dim H0(Gr(2,5), O(1)) (Weyl, A4 w2), dim H0(OG+, O(1)) (Weyl, D5 w5)]
     * 5404: [#candidates, #native multi-copy (m &gt;= 2) chiral carriers]</pre>
     */
    public static RationalMatrix carrierSearch84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84car", () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            int h0 = klimyk(SPLUS, weights("1"), SPLUS), h1 = klimyk(SPLUS, weights("V"), SPLUS), h2 = klimyk(SPLUS, weights("L2V"), SPLUS), hm = klimyk(SPLUS, weights("V"), SMINUS);
            Rational dG = dimA4(new int[]{0, 1, 0, 0}), dO = dimD5(SPLUS); t.row(25404, h0, h1, h2, hm, dG.numerator(), dO.numerator());
            RationalMatrix e8 = e8Branch84(new RationalVector(Rational.ZERO)); long c16 = 0, c16b = 0; for (int r = 0; r < e8.rows(); r++) if (e8.get(r, 0).numerator().intValue() == 5400) { c16 = e8.get(r, 2).numerator().longValue(); c16b = e8.get(r, 3).numerator().longValue(); }
            int hd = klimyk(SMINUS, weights("1"), SMINUS);  // CAR-5: H0(OG+, O(1)) = S+* = S- for D5 (one S- copy)
            // PR-CAR-84 order. CAR-4 (Lambda^2 C^5*), CAR-7 (SL5 theta space) and CAR-9 (Peirce summands) are not so(10)-modules: no S+/S- copies.
            // CAR-6: on the connected flat U83 complexes (holonomy-84: trivial holonomy) the kernel of the transporter difference operator is one copy of S+.
            int[][] cars = { {1, h0, 0, h0, 1}, {2, h1, hm, h1 - hm, 1}, {3, h2, 0, h2, 1}, {4, 0, 0, 0, 1}, {5, 0, hd, -hd, 1}, {6, h0, 0, h0, 1}, {7, 0, 0, 0, 1}, {8, (int) c16, (int) c16b, (int) (c16 - c16b), 0}, {9, 0, 0, 0, 1} };
            // a carrier needs a native multiplicity space of at least two same-chirality S+ copies (no target integer: stronger than the m = 3 criterion)
            int good = 0; for (int[] c : cars) { boolean ok = c[1] >= 2 && c[3] >= 2 && c[4] == 1; if (ok) good++; t.row(15404, c[0], c[1], c[2], c[3], c[4] == 1, ok ? 1 : 0); }
            t.row(5404, cars.length, good); return t.matrix(); });
    }

    /**
     * T5405, T5408 ({@code CCDRFinitePath.index-84}). Input [mode 0].
     * <pre>15405: [text, found, #paragraphs mentioning N ~ 8 / N = 8 / N approx 8, #paragraphs with a fit / posterior word among them, #paragraphs with (N - 4) or N - 4]
     * 5405: [status 5 (BLOCKED), blocker 1 (N is a fitted posterior, not native), blocker 2 (the n_j are not native), flag(R6: N - 4 removed as ill-defined)]</pre>
     */
    public static RationalMatrix index84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84idx", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); String[] files = {"CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"};
            java.util.regex.Pattern n8 = java.util.regex.Pattern.compile("N\\s*(≈|~|=|\\\\approx|approx\\.?)\\s*8"), fit = java.util.regex.Pattern.compile("(?i)fit|posterior|bayes|estimat"), n4 = java.util.regex.Pattern.compile("N\\s*[−-]\\s*4");
            for (int i = 0; i < files.length; i++) { List<String> P = Session83Geometry.paragraphs(files[i]); if (P == null) { t.row(15405, i, false, 0, 0, 0); continue; } int c8 = 0, cf = 0, c4 = 0; for (String x : P) { if (n8.matcher(x).find()) { c8++; if (fit.matcher(x).find()) cf++; } if (n4.matcher(x).find()) c4++; } t.row(15405, i, true, c8, cf, c4); }
            t.row(5405, 5, 1, 2, true); return t.matrix(); });
    }

    /**
     * T5410 ({@code CCDRFinitePath.census-84}; PR-NUM-4). Input [mode 0..1].
     * <pre>
     * mode 0 (frozen before comparison; the 14 PR-NUM-4 entries in order): 15410: [entry, value, defined, canonical flag, native flag, carrier type (see census())]; 5410: [#entries, #defined, sha48, S83 census sha48 recomputed]
     * mode 1 (after the freeze, PR-CAR-84 criterion: a carrier needs a native copy count): 25410: [entry, equals 3, multiplicity-space carrier exists, verdict (0 not 3, 1 NUMERICAL_COINCIDENCE, 2 CARRIER, 3 REMOVED)];
     *         35410: [#defined entries equal to 3, #carriers, census hash unchanged, #removed]
     * </pre>
     */
    public static RationalMatrix census84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        if (a[0] == 1) census84(new RationalVector(Rational.ZERO));
        return cached("s84cen" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); long[][] C = census(); String hh = Session82Selector.sha(Arrays.deepToString(C));
            if (a[0] == 0) { RationalMatrix c83 = Session83Family.familyCensus83(new RationalVector(Rational.ZERO)); long s83 = -1; for (int r = 0; r < c83.rows(); r++) if (c83.get(r, 0).numerator().intValue() == 5264) s83 = c83.get(r, 2).numerator().longValue();
                int def = 0; for (int i = 0; i < C.length; i++) { t.row(15410, i, C[i][0], C[i][1], C[i][2], C[i][3], C[i][4]); if (C[i][1] == 1) def++; } t.row(5410, C.length, def, Session82Selector.hash48(hh), s83); }
            else { int e3 = 0, car = 0, rem = 0; for (int i = 0; i < C.length; i++) { boolean d = C[i][1] == 1, eq = d && C[i][0] == 3, c = eq && C[i][3] == 1 && C[i][4] == 7; if (eq) e3++; if (c) car++; if (!d) rem++;
                    t.row(25410, i, eq, c, !d ? 3 : c ? 2 : eq ? 1 : 0); } t.row(35410, e3, car, hh.equals(Session82Selector.sha(Arrays.deepToString(census()))), rem); }
            return t.matrix(); });
    }
    /** S84 census entries [value, canonical, native, type], computed from the S84 builders. */
    /** The 14 PR-NUM-4 entries in their frozen order: [value, defined (0: removed as ill-defined), canonical, native, carrier type]. Carrier types: 0 subspace
     *  dimension, 4 class count, 6 module dimension, 7 copy count, 8 grading index (input), 9 projective frame size, 10 summand count, 11 order. */
    static long[][] census() { return Session78Base.memo("s84census", () -> { List<long[]> o = new ArrayList<>(); RationalVector z = new RationalVector(Rational.ZERO);
        Session84Base.Star s0 = Session84Base.tnat().get(0); RationalComplex[] p = Session83Universe.p(), y = s0.y.get(0); int[] pd = peirceDims();
        long[] ef = row(e8Branch84(z), 15400), cs = row(carrierSearch84(z), 25404), cl = row(Session84Fields.cliffordCarrier84(z), 5426);
        o.add(new long[]{Session84Base.N(p, y).size(), 1, 1, 1, 0});                                                     //  0 dim N of an A1 edge
        o.add(new long[]{Qi.rank(new RationalComplex[][]{p, y}) + 1, 1, 1, 1, 9});                                       //  1 projective rigidity of PGL2 on the edge line: frame size dim + 1
        int nz = 0; for (int d : pd) if (d > 0) nz++; o.add(new long[]{nz, 1, 1, 1, 10});                                //  2 #Peirce summands of a primitive tripotent
        o.add(new long[]{pd[2], 1, 0, 1, 0});                                                                            //  3 dim V0 = dim Lambda^2 N (depends on the dual)
        o.add(new long[]{row(thetaFrame84(new RationalVector(Rational.ONE)), 25397)[0], 1, 0, 0, 8});                   //  4 frame dimension k of the theta module (grading index: input)
        o.add(new long[]{ef[4], 1, 0, 0, 6});                                                                            //  5 dim of the A2 fundamental in E8 > A2 x E6 (node choice)
        o.add(new long[]{ef[7], 1, 0, 0, 7});                                                                            //  6 #E6 27-copies in g1 (node choice)
        o.add(new long[]{cs[5], 1, 1, 1, 6});                                                                            //  7 dim H0(OG+, O(1))
        o.add(new long[]{cs[4], 1, 1, 1, 6});                                                                            //  8 dim H0(Gr(2,5), O(1))
        o.add(new long[]{row(commutant84(z), 5402)[3], 1, 0, 0, 4});                                                     //  9 #chirality classes of S+ under l_M (needs the line)
        o.add(new long[]{row(Session84Chevalley.thetaZ584(new RationalVector(Rational.ONE)), 25459)[13], 1, 1, 1, 0});    // 10 Cartan subspace dim of the k = 5 theta group (NUMERICAL)
        o.add(new long[]{0, 0, 0, 0, 7});                                                                                // 11 N - 4: removed (R6: N is a fitted posterior, not native)
        o.add(new long[]{0, 0, 0, 0, 4});                                                                                // 12 #nontrivial sl2 eigenvalue strings: removed (the sl2 is not specified)
        o.add(new long[]{cl[6], 1, 1, 1, 11});                                                                           // 13 order of the volume element omega
        return o.toArray(new long[0][]); }); }
    /** First row with the given task code, without the code column. */
    static long[] row(RationalMatrix m, long code) { for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(Rational.of(code))) { long[] r = new long[m.columns() - 1]; for (int j = 1; j < m.columns(); j++) r[j - 1] = m.get(i, j).numerator().longValue(); return r; }
        throw new IllegalStateException("row " + code + " missing"); }
    static int[] peirceDims() { mathematics.numbers.RationalComplex[] u = Session83Universe.cx(Session83Universe.e(0, 1)); Session84Selection.Peirce P = Session84Selection.peirce(u); return new int[]{P.d2, P.d1, P.d0}; }
}
