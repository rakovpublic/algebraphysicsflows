package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 85 Block C (T5561-T5580): U85-CX census, moment maps (U(5) on configurations of 2-planes, Spin(10) on P(S+)), scheme-theoretic and derived
 * incidence (Buchsbaum-Eisenbud complex restricted to star spans) and derived descent on U85-CX. Compact forms are the frozen external inputs H-STD,
 * H-DIAG12345 and H-SPIN of PR-I85 (AD-56).
 */
public final class Session85Selection {
    private Session85Selection() {}

    // ================================================================== u85cx (T5561, T5571)
    /** Census row per complex: [5561, index, #V, #E, #triangles, max clique, components, first Betti number of the graph, #A3 vertices, #line vertices, #A3 == line agreements, #chart-beta vertices, sha48]. [] */
    public static RationalMatrix u85cx(RationalVector v) { int[] a = ints(v, "u85cx needs []"); noArg(a, "u85cx");
        return Session77Base.cached("s85cx", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> L = Session85Complex.all(); int i = 0;
            for (Session85Complex.Cx c : L) { int n = c.V.size(), a3 = 0, line = 0, agree = 0, beta = 0; for (int x = 0; x < n; x++) { boolean A = Session85Complex.a3At(c, x), Ln = Session85Complex.lineAt(c, x); if (A) a3++; if (Ln) line++; if (A == Ln) agree++; if (c.V.get(x).chart == 1) beta++; }
                int comp = Session85Complex.components(c.adj); t.row(5561, i++, n, c.edges.size(), c.tri.size(), c.maxClique, comp, c.edges.size() - n + comp, a3, line, agree, beta, sha48(Session85Complex.sha(c))); }
            t.row(15561, L.size());
            return t.matrix(); }); }

    // ================================================================== moment-map-85 (T5562, T5563)
    /** Planes M(u) of a decomposable u as a 5x2 basis. */
    static RationalComplex[][] planeBasis(RationalComplex[] u) { List<Object[]> P = Session84Base.plane(u); need(P.size() == 2, "decomposable label spans a 2-plane"); RationalComplex[][] B = new RationalComplex[5][2]; for (int i = 0; i < 5; i++) for (int j = 0; j < 2; j++) B[i][j] = (RationalComplex) P.get(j)[i]; return B; }
    static RationalComplex[][] inv2(RationalComplex[][] m) { RationalComplex det = m[0][0].multiply(m[1][1]).subtract(m[0][1].multiply(m[1][0])); need(!Qi.isZero(det), "Gram matrix invertible"); return new RationalComplex[][]{{m[1][1].divide(det), m[0][1].negate().divide(det)}, {m[1][0].negate().divide(det), m[0][0].divide(det)}}; }
    /** H-orthogonal projector onto the column span of B: P = B (B* H B)^-1 B* H. */
    static RationalComplex[][] projector(RationalComplex[][] B, RationalComplex[][] H) { RationalComplex[][] Bs = Qi.adjoint(B); return Qi.mul(Qi.mul(B, inv2(Qi.mul(Qi.mul(Bs, H), B))), Qi.mul(Bs, H)); }
    static RationalComplex[][] hForm(int id) { RationalComplex[][] H = Qi.identity(5); if (id == 1) for (int i = 0; i < 5; i++) H[i][i] = cq(i + 1); return H; }
    /** Rows: [5562, star, n, form, eqTriangle, equalPlanes, a3, line, mu=0, stabiliser dim (form 0)]; summary [15562, form, #stars, eq==a3, eq==line, eq==equalPlanes, norms 6/5 ok, #mu=0]; Spin(10): [25562, #stars, #equal-mu pairs among distinct labels, #distinct |mu|^2 values]. [] */
    public static RationalMatrix momentMap85(RationalVector v) { int[] a = ints(v, "moment-map-85 needs []"); noArg(a, "moment-map-85");
        return Session77Base.cached("s85mm", () -> { Session69Certificates.Table t = table(); List<Session84Base.Star> S = Session84Base.tnat(); Rational sixFifths = R(6, 5);
            for (int form = 0; form <= 1; form++) { RationalComplex[][] H = hForm(form); long n = 0, eqA3 = 0, eqLine = 0, eqPl = 0, normOk = 0, zero = 0; Set<String> trValues = new TreeSet<>();
                for (Session84Base.Star s : S) { n++; int r = s.u.size(); List<RationalComplex[][]> P = new ArrayList<>(); for (RationalComplex[] u : s.u) P.add(projector(planeBasis(u), H));
                    RationalComplex[][] mu = Qi.zero(5, 5); boolean norms = true; for (RationalComplex[][] p : P) { RationalComplex[][] m = Qi.sub(p, Qi.scale(Qi.identity(5), cq(R(2, 5)))); mu = Qi.add(mu, m); if (!Qi.trace(Qi.mul(m, m)).equals(cq(sixFifths))) norms = false; }
                    if (norms) normOk++;
                    RationalComplex nrm = Qi.trace(Qi.mul(mu, mu)); boolean eq = nrm.equals(cq(sixFifths.multiply(R((long) r * r))));
                    boolean equalPlanes = true; for (RationalComplex[][] p : P) if (!Qi.equal(p, P.get(0))) equalPlanes = false;
                    for (int i = 0; i < r; i++) for (int j = i + 1; j < r; j++) trValues.add(Qi.trace(Qi.mul(P.get(i), P.get(j))).toString());
                    boolean isZero = Qi.isZero(mu); if (isZero) zero++;
                    if (eq == s.v.a3) eqA3++; if (eq == s.v.line) eqLine++; if (eq == equalPlanes) eqPl++;
                    int stab = form == 0 ? commutantDim(P) : -1; t.row(5562, s.idx, r, form, eq, equalPlanes, s.v.a3, s.v.line, isZero, stab); }
                t.row(15562, form, n, eqA3, eqLine, eqPl, normOk, zero, sha48(trValues.toString())); }
            // explicit witness from the prompt: u1 = e1^e2, u2 = e1^e3 (two distinct planes, rank{p, y1, y2} = 3)
            RationalComplex[] u1 = Qi.zeros(10), u2 = Qi.zeros(10); u1[Session82Rho.IDX[0][1]] = Qi.ONE; u2[Session82Rho.IDX[0][2]] = Qi.ONE;
            RationalComplex[][] P1 = projector(planeBasis(u1), hForm(0)), P2 = projector(planeBasis(u2), hForm(0)); RationalComplex[][] mu = Qi.add(Qi.sub(P1, Qi.scale(Qi.identity(5), cq(R(2, 5)))), Qi.sub(P2, Qi.scale(Qi.identity(5), cq(R(2, 5)))));
            List<RationalComplex[]> lab = Arrays.asList(Session84Base.modelVec(Qi.ONE, Qi.zeros(10)), Session84Base.modelVec(Qi.ONE, u1), Session84Base.modelVec(Qi.ONE, u2));
            t.row(35562, Qi.trace(Qi.mul(P1, P2)).real, Qi.trace(Qi.mul(mu, mu)).real, R(24, 5), Qi.rank(Qi.columns(lab, 32)));
            // Spin(10) moment map on labels in the Lambda^even model (H-SPIN): mu_y(ab) = y* gamma_a gamma_b y / y* y
            List<RationalComplex[][]> G = new ArrayList<>(); for (int x = 0; x < 10; x++) G.add(Session85Complex.gamma(x)); List<RationalComplex[][]> GG = new ArrayList<>(); for (int x = 0; x < 10; x++) for (int y = x + 1; y < 10; y++) GG.add(Qi.mul(G.get(x), G.get(y)));
            long stars = 0, equalPairs = 0; Set<Rational> norms = new TreeSet<>();
            for (Session84Base.Star s : S) { stars++; List<RationalComplex[]> mus = new ArrayList<>(); for (int k = 0; k < s.u.size(); k++) { RationalComplex[] y = Session84Base.modelVec(s.s.get(k), s.u.get(k)); RationalComplex yy = Qi.dot(Qi.conj(y), y); RationalComplex[] m = new RationalComplex[GG.size()]; Rational nn = Rational.ZERO;
                    for (int g = 0; g < GG.size(); g++) { m[g] = Qi.dot(Qi.conj(y), Qi.apply(GG.get(g), y)).divide(yy); nn = nn.add(m[g].normSquared()); } norms.add(nn); mus.add(m); }
                for (int i = 0; i < mus.size(); i++) for (int j = i + 1; j < mus.size(); j++) if (Arrays.equals(mus.get(i), mus.get(j))) equalPairs++; }
            t.row(25562, stars, equalPairs, norms.size(), norms.iterator().next());
            return t.matrix(); }); }
    /** Complex dimension of the commutant {X in gl5 : [X, P_i] = 0 for all i} (= real dimension of the U(5)-stabiliser of the configuration). */
    static int commutantDim(List<RationalComplex[][]> P) { List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] p : P) for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { RationalComplex[] r = Qi.zeros(25); for (int k = 0; k < 5; k++) { r[i * 5 + k] = r[i * 5 + k].add(p[k][j]); r[k * 5 + j] = r[k * 5 + j].subtract(p[i][k]); } rows.add(r); }
        RationalComplex[][] M = new RationalComplex[rows.size()][]; for (int i = 0; i < M.length; i++) M[i] = rows.get(i); return 25 - Qi.rank(M); }

    // ================================================================== scheme-incidence-85 (T5564) and the pointwise derived tangent (T5565 part)
    /** Rows per T_nat star: [5564, star, w, q_W (rank of the restricted Pluecker quadrics), W in D, reduced code, a3, sum over labels of h0, sum of h1]; summary [15564, #stars, #(a3 == (w == 1)), #(W in D), #(a3 and q_W = 0)]. Reduced code: 0 = W (linear, reduced), 1 = two distinct lines, 2 = double line (non-reduced), 3 = fat point / embedded (non-reduced), 4 = higher w with q_W > 0 (Hilbert function only). [] */
    public static RationalMatrix schemeIncidence85(RationalVector v) { int[] a = ints(v, "scheme-incidence-85 needs []"); noArg(a, "scheme-incidence-85");
        return Session77Base.cached("s85sch", () -> { Session69Certificates.Table t = table(); long n = 0, a3w = 0, inD = 0, a3q0 = 0;
            for (Session84Base.Star s : Session84Base.tnat()) { n++; List<RationalComplex[]> W = Session83Universe.basisQ(s.u); int w = W.size(); List<RationalComplex[]> Q = restrictedQuadrics(W); int q = Q.isEmpty() ? 0 : Qi.rank(Qi.columns(Q, Q.get(0).length));
                int red = q == 0 ? 0 : (w == 2 ? (q == 1 ? (discZero(Q, W) ? 2 : 1) : 3) : (w == 1 ? 3 : 4));
                long h0 = 0, h1 = 0; for (RationalComplex[] u : s.u) { int[] h = derivedTangent(u, W); h0 += h[0]; h1 += h[1]; }
                if (s.v.a3 == (w == 1)) a3w++; if (q == 0) inD++; if (s.v.a3 && q == 0) a3q0++;
                t.row(5564, s.idx, w, q, q == 0, red, s.v.a3, h0, h1); }
            t.row(15564, n, a3w, inD, a3q0);
            return t.matrix(); }); }
    /** Restricted quadrics u ^ u / 2 on W (coordinates c_1..c_w), as vectors in Sym^2 W* (monomials c_i c_j, i <= j). */
    static List<RationalComplex[]> restrictedQuadrics(List<RationalComplex[]> W) { int w = W.size(); int dim = w * (w + 1) / 2; List<RationalComplex[]> out = new ArrayList<>(); for (int k = 0; k < 5; k++) out.add(Qi.zeros(dim));
        int idx = 0; for (int i = 0; i < w; i++) for (int j = i; j < w; j++) { Object[] x = Session84Base.w22(W.get(i), W.get(j)); for (int k = 0; k < 5; k++) { RationalComplex c = (RationalComplex) x[k]; if (i != j) c = c.multiply(cq(2)); out.get(k)[idx] = c; } idx++; }
        List<RationalComplex[]> nz = new ArrayList<>(); for (RationalComplex[] r : out) if (!Qi.isZero(r)) nz.add(r); return nz; }
    /** w = 2, one quadric a c1^2 + b c1 c2 + c c2^2: discriminant b^2 - 4ac = 0 means a double line. */
    static boolean discZero(List<RationalComplex[]> Q, List<RationalComplex[]> W) { RationalComplex[] q = Q.get(0); return q[1].multiply(q[1]).subtract(cq(4).multiply(q[0]).multiply(q[2])).equals(Qi.ZERO); }
    /** h0 = dim(T_u D cap W), h1 = 10 - dim(T_u D + W), T_u D = {x : u ^ x = 0}. */
    static int[] derivedTangent(RationalComplex[] u, List<RationalComplex[]> W) { List<RationalComplex[]> rows = new ArrayList<>(); for (int k = 0; k < 5; k++) rows.add(Qi.zeros(10));
        for (int tt = 0; tt < 10; tt++) { RationalComplex[] e = Qi.unit(10, tt); Object[] x = Session84Base.w22(u, e); for (int k = 0; k < 5; k++) rows.get(k)[tt] = (RationalComplex) x[k]; }
        RationalComplex[][] M = rows.toArray(new RationalComplex[0][]); List<RationalComplex[]> T = Qi.kernel(M); int dT = T.size(), dW = W.size(); List<RationalComplex[]> sum = new ArrayList<>(T); sum.addAll(W); int dSum = Qi.rank(Qi.columns(sum, 10));
        return new int[]{dT + dW - dSum, 10 - dSum}; }

    // ================================================================== derived-tor-85 (T5565)
    /** Graded Tor_i(R/I_D, R/I_W) = H_i(BE complex restricted to W). [] = census over the T_nat stars; rows [5565, star, w, a3, t, Tor0, Tor1, Tor2, Tor3]; summary [15565, #stars, #(a3 == (Tor0 degree-1 dim == 1)), #stars with Tor3 != 0 in degree 5]. */
    public static RationalMatrix derivedTor85(RationalVector v) { int[] a = ints(v, "derived-tor-85 needs []"); noArg(a, "derived-tor-85");
        return Session77Base.cached("s85tor", () -> { Session69Certificates.Table t = table(); long n = 0, sep = 0, tor3 = 0; checkBE();
            for (Session84Base.Star s : Session84Base.tnat()) { n++; List<RationalComplex[]> W = Session83Universe.basisQ(s.u); int w = W.size(); int tmax = w <= 3 ? 8 : (w == 4 ? 6 : 4); long[] deg1 = null; boolean t3 = false;
                for (int tt = 0; tt <= tmax; tt++) { long[] h = torDims(W, tt); if (tt == 1) deg1 = h; if (tt == 5 && h[3] > 0) t3 = true; t.row(5565, s.idx, w, s.v.a3, tt, h[0], h[1], h[2], h[3]); }
                if (s.v.a3 == (deg1[0] == 1)) sep++; if (t3) tor3++; }
            t.row(15565, n, sep, tor3);
            return t.matrix(); }); }
    // polynomials in w variables: Map<exponent key, coefficient>; monomials of degree t enumerated in a fixed order
    static List<int[]> monos(int w, int t) { List<int[]> o = new ArrayList<>(); if (t < 0) return o; monoRec(w, t, 0, new int[w], o); return o; }
    private static void monoRec(int w, int left, int pos, int[] cur, List<int[]> o) { if (pos == w - 1) { cur[pos] = left; o.add(cur.clone()); return; } for (int k = left; k >= 0; k--) { cur[pos] = k; monoRec(w, left - k, pos + 1, cur, o); } }
    static String key(int[] m) { return Arrays.toString(m); }
    static Map<String, RationalComplex> pmul(Map<String, RationalComplex> f, int[] mono) { Map<String, RationalComplex> o = new HashMap<>(); for (Map.Entry<String, RationalComplex> e : f.entrySet()) { int[] k = parse(e.getKey()); for (int i = 0; i < k.length; i++) k[i] += mono[i]; o.merge(key(k), e.getValue(), RationalComplex::add); } return o; }
    static int[] parse(String s) { String[] p = s.substring(1, s.length() - 1).split(", "); int[] o = new int[p.length]; for (int i = 0; i < p.length; i++) o[i] = Integer.parseInt(p[i].trim()); return o; }
    /** Linear forms X_ij(c) = sum_s c_s u^(s)_ij on W. */
    static Map<String, RationalComplex>[][] skew(List<RationalComplex[]> W) { int w = W.size(); @SuppressWarnings("unchecked") Map<String, RationalComplex>[][] X = new Map[5][5];
        for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) X[i][j] = new HashMap<>();
        for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) for (int s = 0; s < w; s++) { RationalComplex c = W.get(s)[Session82Rho.IDX[i][j]]; if (Qi.isZero(c)) continue; int[] m = new int[w]; m[s] = 1; X[i][j].merge(key(m), c, RationalComplex::add); X[j][i].merge(key(m), c.negate(), RationalComplex::add); }
        return X; }
    static Map<String, RationalComplex> mulP(Map<String, RationalComplex> f, Map<String, RationalComplex> g) { Map<String, RationalComplex> o = new HashMap<>(); for (Map.Entry<String, RationalComplex> a : f.entrySet()) for (Map.Entry<String, RationalComplex> b : g.entrySet()) { int[] x = parse(a.getKey()), y = parse(b.getKey()); for (int i = 0; i < x.length; i++) x[i] += y[i]; o.merge(key(x), a.getValue().multiply(b.getValue()), RationalComplex::add); } return o; }
    static Map<String, RationalComplex> addP(Map<String, RationalComplex> f, Map<String, RationalComplex> g, int sign) { Map<String, RationalComplex> o = new HashMap<>(f); for (Map.Entry<String, RationalComplex> b : g.entrySet()) o.merge(b.getKey(), sign > 0 ? b.getValue() : b.getValue().negate(), RationalComplex::add); return o; }
    /** p_k = (-1)^k Pf(X without row/column k). */
    static List<Map<String, RationalComplex>> pf(Map<String, RationalComplex>[][] X) { List<Map<String, RationalComplex>> o = new ArrayList<>();
        for (int k = 0; k < 5; k++) { int[] r = new int[4]; int c = 0; for (int i = 0; i < 5; i++) if (i != k) r[c++] = i;
            Map<String, RationalComplex> f = addP(addP(mulP(X[r[0]][r[1]], X[r[2]][r[3]]), mulP(X[r[0]][r[2]], X[r[1]][r[3]]), -1), mulP(X[r[0]][r[3]], X[r[1]][r[2]]), 1); if (k % 2 == 1) f = addP(new HashMap<>(), f, -1); o.add(f); }
        return o; }
    static boolean isZeroP(Map<String, RationalComplex> f) { for (RationalComplex c : f.values()) if (!Qi.isZero(c)) return false; return true; }
    /** Certificate that the sign convention gives a complex: X p = 0 for the generic skew matrix (w = 10, W = all of Lambda^2). */
    static void checkBE() { List<RationalComplex[]> W = new ArrayList<>(); for (int s = 0; s < 10; s++) W.add(Qi.unit(10, s)); Map<String, RationalComplex>[][] X = skew(W); List<Map<String, RationalComplex>> p = pf(X);
        for (int i = 0; i < 5; i++) { Map<String, RationalComplex> s = new HashMap<>(); for (int j = 0; j < 5; j++) s = addP(s, mulP(X[i][j], p.get(j)), 1); need(isZeroP(s), "Buchsbaum-Eisenbud complex: X p = 0"); } }
    static long[] torDims(List<RationalComplex[]> W, int t) { int w = W.size(); Map<String, RationalComplex>[][] X = skew(W); List<Map<String, RationalComplex>> p = pf(X);
        List<int[]> m0 = monos(w, t), m2 = monos(w, t - 2), m3 = monos(w, t - 3), m5 = monos(w, t - 5); Map<String, Integer> i0 = index(m0), i2 = index(m2), i3 = index(m3);
        long c0 = m0.size(), c1 = 5L * m2.size(), c2 = 5L * m3.size(), c3 = m5.size();
        // d1: S(-2)^5 -> S, column (k, m) = m p_k
        int r1 = 0; if (c1 > 0 && c0 > 0) { RationalComplex[][] M = Qi.zero((int) c0, (int) c1); int col = 0; for (int k = 0; k < 5; k++) for (int[] m : m2) { for (Map.Entry<String, RationalComplex> e : pmul(p.get(k), m).entrySet()) M[i0.get(e.getKey())][col] = M[i0.get(e.getKey())][col].add(e.getValue()); col++; } r1 = Qi.rank(M); }
        // d2: S(-3)^5 -> S(-2)^5, column (j, m), row (i, m'): m X_ij
        int r2 = 0; if (c2 > 0 && c1 > 0) { RationalComplex[][] M = Qi.zero((int) c1, (int) c2); int col = 0; for (int j = 0; j < 5; j++) for (int[] m : m3) { for (int i = 0; i < 5; i++) for (Map.Entry<String, RationalComplex> e : pmul(X[i][j], m).entrySet()) { int row = i * m2.size() + i2.get(e.getKey()); M[row][col] = M[row][col].add(e.getValue()); } col++; } r2 = Qi.rank(M); }
        // d3: S(-5) -> S(-3)^5, column m, row (j, m'): m p_j
        int r3 = 0; if (c3 > 0 && c2 > 0) { RationalComplex[][] M = Qi.zero((int) c2, (int) c3); int col = 0; for (int[] m : m5) { for (int j = 0; j < 5; j++) for (Map.Entry<String, RationalComplex> e : pmul(p.get(j), m).entrySet()) { int row = j * m3.size() + i3.get(e.getKey()); M[row][col] = M[row][col].add(e.getValue()); } col++; } r3 = Qi.rank(M); }
        return new long[]{c0 - r1, c1 - r1 - r2, c2 - r2 - r3, c3 - r3}; }
    static Map<String, Integer> index(List<int[]> m) { Map<String, Integer> o = new HashMap<>(); for (int i = 0; i < m.size(); i++) o.put(key(m.get(i)), i); return o; }

    // ================================================================== derived-descent-85 (T5566-T5570)
    /** Rows: [5566, complex, #vertices with neighbours, #A3, descends (all edges compatible)]; refinement [5567, pair, common vertices, status changes]; ordering [5568, #orders, #distinct final statuses, #distinct histories];
     *  mixed [5569, complex, #A3, #non-A3]; raw G_min k = 7 [5570, 0] (gap). [] */
    public static RationalMatrix derivedDescent85(RationalVector v) { int[] a = ints(v, "derived-descent-85 needs []"); noArg(a, "derived-descent-85");
        return Session77Base.cached("s85desc", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> L = Session85Complex.all(); Map<String, Session85Complex.Cx> byId = new HashMap<>(); for (Session85Complex.Cx c : L) byId.put(c.id, c);
            int ci = 0; for (Session85Complex.Cx c : L) { int n = c.V.size(), withN = 0, a3 = 0; for (int x = 0; x < n; x++) { if (!Session85Complex.nbrs(c, x).isEmpty()) withN++; if (Session85Complex.a3At(c, x)) a3++; }
                // descent of the A3 line field: on every edge both endpoints A3 and their lines span{p_x, nbrs} coincide
                boolean descends = a3 == withN && withN > 0; if (descends) for (int[] e : c.edges) { List<RationalComplex[]> s = new ArrayList<>(); s.add(c.V.get(e[0]).p); for (int y : Session85Complex.nbrs(c, e[0])) s.add(c.V.get(y).p); for (int y : Session85Complex.nbrs(c, e[1])) s.add(c.V.get(y).p); if (Qi.rank(Qi.columns(s, 32)) != 2) descends = false; }
                t.row(5566, ci, withN, a3, descends); t.row(5569, ci, a3, n - a3); ci++; }
            // refinement pairs: common vertices (by name) and A3 status changes
            String[][] pairs = {{"CX-LINE4", "CX-LINE4-REF"}, {"CX-C4", "CX-C4-REF"}}; int pi = 0;
            for (String[] pr : pairs) { Session85Complex.Cx A = byId.get(pr[0]), B = byId.get(pr[1]); int common = 0, changes = 0;
                for (int x = 0; x < A.V.size(); x++) for (int y = 0; y < B.V.size(); y++) if (A.V.get(x).name.equals(B.V.get(y).name)) { common++; if (Session85Complex.a3At(A, x) != Session85Complex.a3At(B, y)) changes++; }
                int a3A = 0, a3B = 0; for (int x = 0; x < A.V.size(); x++) if (Session85Complex.a3At(A, x)) a3A++; for (int y = 0; y < B.V.size(); y++) if (Session85Complex.a3At(B, y)) a3B++;
                t.row(5567, pi++, common, changes, a3A, A.V.size(), a3B, B.V.size()); }
            // event ordering: CX-MIX built vertex by vertex in every order; history = number of A3 vertices after each insertion
            Session85Complex.Cx M = byId.get("CX-MIX"); int n = M.V.size(); Set<String> finals = new TreeSet<>(), hist = new TreeSet<>(); long orders = 0;
            for (int[] perm : perms(n)) { orders++; StringBuilder h = new StringBuilder(); for (int k = 1; k <= n; k++) { boolean[] in = new boolean[n]; for (int j = 0; j < k; j++) in[perm[j]] = true; h.append(a3Induced(M, in)).append(','); } hist.add(h.toString()); boolean[] all = new boolean[n]; Arrays.fill(all, true); finals.add(Integer.toString(a3Induced(M, all))); }
            t.row(5568, orders, finals.size(), hist.size());
            t.row(5570, 0);
            return t.matrix(); }); }
    /** same[x][y][z]: N_xy = N_xz (y, z neighbours of x), precomputed once per complex. */
    static boolean[][][] sameN(Session85Complex.Cx c) { return Session78Base.memo("s85same" + c.id, () -> { int n = c.V.size(); boolean[][][] o = new boolean[n][n][n]; for (int x = 0; x < n; x++) { List<Object[]> Lx = Session84Base.modelL(c.V.get(x).p); List<List<Object[]>> N = new ArrayList<>(); for (int y = 0; y < n; y++) N.add(c.adj[x][y] ? Session85Complex.intersect(Lx, Session84Base.modelL(c.V.get(y).p), 10) : null);
            for (int y = 0; y < n; y++) for (int z = 0; z < n; z++) if (N.get(y) != null && N.get(z) != null) o[x][y][z] = Session84Base.sameF(N.get(y), N.get(z), 10); } return o; }); }
    static int a3Induced(Session85Complex.Cx c, boolean[] in) { int n = c.V.size(), cnt = 0; boolean[][][] S = sameN(c); for (int x = 0; x < n; x++) { if (!in[x]) continue; int first = -1; boolean ok = true, any = false; for (int y = 0; y < n; y++) { if (!in[y] || !c.adj[x][y]) continue; any = true; if (first < 0) first = y; else if (!S[x][first][y]) ok = false; } if (any && ok) cnt++; }
        return cnt; }
    static List<int[]> perms(int n) { List<int[]> o = new ArrayList<>(); permRec(new int[n], new boolean[n], 0, o); return o; }
    private static void permRec(int[] cur, boolean[] used, int pos, List<int[]> o) { if (pos == cur.length) { o.add(cur.clone()); return; } for (int i = 0; i < cur.length; i++) if (!used[i]) { used[i] = true; cur[pos] = i; permRec(cur, used, pos + 1, o); used[i] = false; } }
}
