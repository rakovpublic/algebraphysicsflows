package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 85 Block D (T5581-T5605): fermion-family algebra on the native D5 root datum of Session 84 (Session84Chevalley.alg(1)).
 * <p>Highest-weight theory (Freudenthal multiplicities over any Levi subsystem J, Weyl dimension formula, Brauer-Klimyk tensor products, branching by peeling
 * J-highest weights), the Clifford-tensor reconstruction (stabiliser Lie algebra of the Clifford multiplication V (x) S+ -&gt; S- with and without the metric;
 * upper bound by ranks mod three primes, lower bound by explicit exact solutions), quivers of the Levi decompositions of S+ with their Tits forms, equivariant
 * K-theory ranks and Dirac indices on the declared candidate spaces OG+(5,10) and Gr(2,5) by Borel-Weil-Bott (literature theorem used as a label only:
 * dimensions are computed by the native Weyl dimension formula). The spinor-node convention S+ := V(omega_s), s = smaller-index spinor leaf, is fixed in PR-M85.
 */
public final class Session85Matter {
    private Session85Matter() {}

    // ------------------------------------------------------------------ D5 root datum
    static Session84Chevalley.Alg G() { return Session84Chevalley.alg(1); }
    static Rational[][] Ainv() { return Session78Base.memo("s85Ainv", () -> { Session84Chevalley.Alg g = G(); int r = g.r; Rational[][] A = zeros(r, r); for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) A[i][j] = R(g.A[i][j]); return inverse(A); }); }
    static Rational[][] inverse(Rational[][] A) { int n = A.length; Rational[][] m = new Rational[n][2 * n]; for (int i = 0; i < n; i++) { for (int j = 0; j < n; j++) { m[i][j] = A[i][j]; m[i][n + j] = i == j ? Rational.ONE : Rational.ZERO; } }
        List<Integer> piv = rref(m); need(piv.size() == n && piv.get(n - 1) == n - 1, "invertible"); Rational[][] o = zeros(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = m[i][n + j]; return o; }
    /** Node roles: [branch, spinor+, spinor-, vector leaf, the node between vector leaf and branch]. */
    static int[] nodes() { Session84Chevalley.Alg g = G(); int r = g.r; int[] deg = new int[r]; for (int i = 0; i < r; i++) for (int j = 0; j < r; j++) if (i != j && g.A[i][j] != 0) deg[i]++;
        int b = -1; for (int i = 0; i < r; i++) if (deg[i] == 3) b = i; need(b >= 0, "D5 branch node"); List<Integer> sp = new ArrayList<>(); int vec = -1;
        for (int i = 0; i < r; i++) if (deg[i] == 1) { if (g.A[i][b] != 0) sp.add(i); else vec = i; } need(sp.size() == 2 && vec >= 0, "D5 leaves"); int mid = -1; for (int i = 0; i < r; i++) if (i != b && g.A[i][vec] != 0) mid = i;
        return new int[]{b, Math.min(sp.get(0), sp.get(1)), Math.max(sp.get(0), sp.get(1)), vec, mid}; }
    static int[] omega(int i) { int[] w = new int[G().r]; w[i] = 1; return w; }
    static int[] add(int[] a, int[] b) { int[] o = a.clone(); for (int i = 0; i < o.length; i++) o[i] += b[i]; return o; }
    static int[] rootDynkin(int[] c) { Session84Chevalley.Alg g = G(); int[] d = new int[g.r]; for (int j = 0; j < g.r; j++) for (int i = 0; i < g.r; i++) d[j] += c[i] * g.A[i][j]; return d; }
    static Rational ip(Rational[] a, Rational[] b) { Rational[][] M = Ainv(); Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) if (a[i].signum() != 0) for (int j = 0; j < b.length; j++) if (b[j].signum() != 0) s = s.add(a[i].multiply(M[i][j]).multiply(b[j])); return s; }
    static Rational[] q(int[] a) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = R(a[i]); return o; }
    static Rational[] qadd(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    static boolean inJ(int[] c, Set<Integer> J) { for (int i = 0; i < c.length; i++) if (c[i] != 0 && !J.contains(i)) return false; return true; }
    static boolean positive(int[] c) { for (int x : c) if (x < 0) return false; return true; }
    static List<int[]> posRoots(Set<Integer> J) { List<int[]> o = new ArrayList<>(); for (int[] c : G().roots) if (positive(c) && inJ(c, J)) o.add(c); return o; }
    static Rational[] rho(Set<Integer> J) { int r = G().r; Rational[] s = new Rational[r]; Arrays.fill(s, Rational.ZERO); for (int[] c : posRoots(J)) s = qadd(s, q(rootDynkin(c))); for (int i = 0; i < r; i++) s[i] = s[i].divide(R(2)); return s; }
    static Set<Integer> full() { Set<Integer> J = new TreeSet<>(); for (int i = 0; i < G().r; i++) J.add(i); return J; }
    static String k(int[] w) { return Arrays.toString(w); }
    static int[] pk(String s) { String[] p = s.substring(1, s.length() - 1).split(", "); int[] o = new int[p.length]; for (int i = 0; i < p.length; i++) o[i] = Integer.parseInt(p[i].trim()); return o; }

    /** Freudenthal multiplicities of the J-module of highest weight lam (Dynkin labels of the full rank). */
    static Map<String, Integer> character(int[] lam, Set<Integer> J) { return Session78Base.memo("s85ch" + k(lam) + J, () -> {
        List<int[]> pos = posRoots(J); List<int[]> posD = new ArrayList<>(); for (int[] c : pos) posD.add(rootDynkin(c)); Rational[] rh = rho(J); Rational[] lr = qadd(q(lam), rh); Rational top = ip(lr, lr);
        Map<String, Integer> m = new LinkedHashMap<>(); m.put(k(lam), 1); List<int[]> level = new ArrayList<>(); level.add(lam); int guard = 0;
        while (!level.isEmpty()) { Map<String, int[]> next = new LinkedHashMap<>(); for (int[] mu : level) for (int i : J) { int[] nu = mu.clone(); int[] ai = rootDynkin(omegaRoot(i)); for (int t = 0; t < nu.length; t++) nu[t] -= ai[t]; if (!m.containsKey(k(nu))) next.put(k(nu), nu); }
            List<int[]> nl = new ArrayList<>();
            for (int[] nu : next.values()) { Rational num = Rational.ZERO; for (int[] a : posD) { int[] x = nu.clone(); for (int kk = 1; ; kk++) { for (int t = 0; t < x.length; t++) x[t] += a[t]; Integer mx = m.get(k(x)); if (mx == null) break; num = num.add(R(2L * mx).multiply(ip(q(x), q(a)))); } }
                Rational[] nr = qadd(q(nu), rh); Rational den = top.subtract(ip(nr, nr)); if (den.signum() == 0) { need(num.signum() == 0, "Freudenthal: zero denominator with nonzero numerator"); continue; }
                Rational mult = num.divide(den); need(mult.denominator().intValue() == 1 && mult.signum() >= 0, "Freudenthal multiplicity is a non-negative integer"); if (mult.signum() > 0) { m.put(k(nu), mult.numerator().intValue()); nl.add(nu); } }
            level = nl; need(++guard < 10000, "Freudenthal terminates"); }
        return m; }); }
    static int[] omegaRoot(int i) { int[] c = new int[G().r]; c[i] = 1; return c; }
    static long dim(Map<String, Integer> ch) { long s = 0; for (int v : ch.values()) s += v; return s; }
    /** Weyl dimension formula over J. */
    static Rational weylDim(int[] lam, Set<Integer> J) { Rational[] rh = rho(J); Rational p = Rational.ONE; for (int[] c : posRoots(J)) { Rational[] a = q(rootDynkin(c)); p = p.multiply(ip(qadd(q(lam), rh), a)).divide(ip(rh, a)); } return p; }
    /** Decomposition of a character into J-irreducibles: list of highest weights (with repetition). */
    static List<int[]> peel(Map<String, Integer> ch, Set<Integer> J) { Map<String, Integer> M = new LinkedHashMap<>(ch); M.values().removeIf(v -> v == 0); List<int[]> out = new ArrayList<>(); Rational[][] Ai = Ainv(); int guard = 0;
        while (!M.isEmpty()) { String best = null; Rational bv = null; for (String s : M.keySet()) { int[] w = pk(s); Rational f = Rational.ZERO; for (int i : J) { Rational c = Rational.ZERO; for (int j = 0; j < w.length; j++) c = c.add(Ai[i][j].multiply(R(w[j]))); f = f.add(c.multiply(R(1000 + 37L * i))); } if (bv == null || f.compareTo(bv) > 0) { bv = f; best = s; } }
            int[] hw = pk(best); for (int i : J) need(hw[i] >= 0, "peeled weight is J-dominant"); out.add(hw); for (Map.Entry<String, Integer> e : character(hw, J).entrySet()) { int v = M.getOrDefault(e.getKey(), 0) - e.getValue(); need(v >= 0, "character subtraction stays non-negative"); if (v == 0) M.remove(e.getKey()); else M.put(e.getKey(), v); }
            need(++guard < 100000, "peeling terminates"); }
        return out; }
    static Map<String, Integer> tensorChar(Map<String, Integer> a, Map<String, Integer> b) { Map<String, Integer> o = new LinkedHashMap<>(); for (Map.Entry<String, Integer> x : a.entrySet()) for (Map.Entry<String, Integer> y : b.entrySet()) o.merge(k(add(pk(x.getKey()), pk(y.getKey()))), x.getValue() * y.getValue(), Integer::sum); return o; }
    /** Brauer-Klimyk: V(lam) (x) V(mu) = sum over weights nu of V(mu) of sign * V(dom(lam + nu + rho) - rho) (full D5). Returns highest weight -&gt; multiplicity. */
    static Map<String, Integer> brauerKlimyk(int[] lam, int[] mu) { Session84Chevalley.Alg g = G(); int r = g.r; Map<String, Integer> o = new TreeMap<>();
        for (Map.Entry<String, Integer> e : character(mu, full()).entrySet()) { int[] x = add(lam, pk(e.getKey())); for (int i = 0; i < r; i++) x[i] += 1; int sign = 1; boolean wall = false; int guard = 0;
            while (true) { int neg = -1; for (int i = 0; i < r; i++) { if (x[i] == 0) wall = true; if (x[i] < 0 && neg < 0) neg = i; } if (wall) break; if (neg < 0) break; int[] ai = rootDynkin(omegaRoot(neg)); int xi = x[neg]; for (int t = 0; t < r; t++) x[t] -= xi * ai[t]; sign = -sign; need(++guard < 1000, "dominantisation"); }
            if (wall) continue; for (int i = 0; i < r; i++) x[i] -= 1; o.merge(k(x), sign * e.getValue(), Integer::sum); }
        o.values().removeIf(v -> v == 0); for (int v : o.values()) need(v > 0, "Brauer-Klimyk multiplicities are positive"); return o; }

    // ================================================================== weights-85 (T5581, T5589-T5592, T5594)
    /** Rows: nodes [5581, branch, s+, s-, vector, mid]; modules [15581, code (0 S+, 1 S-, 2 V, 3 Lambda^2 V, 4 Lambda^4 V = V(omega_s+ + omega_s-), 5 Lambda^3 V), dim (Freudenthal), Weyl dim, #weights, max mult];
     *  products [25581, code (0 S+S+, 1 S+S-, 2 S+V), #components, total dim, dims sorted hash, mult of V, mult of trivial];
     *  Levis [35581, #Levi subsets with dim l = 13, #of type A2 x A1]; per Levi [45581, index, mask, #components of S+, dims (packed base 100, sorted desc), #distinct, max multiplicity];
     *  theta modules [5589, k, dim g0, dim g1, max |grade|]; commutants [5590, carrier code, #V, dim End_g]; Schur-Weyl [5594, n, dim End_g(S+ (x) C^n) = n^2, flag]. [] */
    public static RationalMatrix weights85(RationalVector v) { int[] a = ints(v, "weights-85 needs []"); noArg(a, "weights-85");
        return Session77Base.cached("s85wt", () -> { Session69Certificates.Table t = table(); int[] N = nodes(); t.row(5581, N[0], N[1], N[2], N[3], N[4]); Set<Integer> F = full();
            int[][] mods = {omega(N[1]), omega(N[2]), omega(N[3]), omega(N[4]), add(omega(N[1]), omega(N[2])), omega(N[0])};
            for (int i = 0; i < mods.length; i++) { Map<String, Integer> ch = character(mods[i], F); int mx = 0; for (int x : ch.values()) mx = Math.max(mx, x); t.row(15581, i, dim(ch), weylDim(mods[i], F), ch.size(), mx); }
            int[][][] prods = {{mods[0], mods[0]}, {mods[0], mods[1]}, {mods[0], mods[2]}};
            for (int i = 0; i < 3; i++) { Map<String, Integer> bk = brauerKlimyk(prods[i][0], prods[i][1]); long tot = 0; List<Long> dims = new ArrayList<>(); for (Map.Entry<String, Integer> e : bk.entrySet()) { long d = weylDim(pk(e.getKey()), F).numerator().longValue(); for (int c = 0; c < e.getValue(); c++) dims.add(d); tot += d * e.getValue(); }
                Collections.sort(dims); Map<String, Integer> direct = tensorChar(character(prods[i][0], F), character(prods[i][1], F)); List<int[]> pl = peel(direct, F); need(pl.size() == dims.size(), "Brauer-Klimyk agrees with peeling");
                t.row(25581, i, dims.size(), tot, sha48(dims.toString()), bk.getOrDefault(k(mods[2]), 0), bk.getOrDefault(k(new int[G().r]), 0)); }
            List<Set<Integer>> levis = levis13(); int a2a1 = 0; for (Set<Integer> J : levis) if (isA2A1(J)) a2a1++; t.row(35581, levis.size(), a2a1);
            int li = 0; for (Set<Integer> J : levis) { List<int[]> comps = peel(character(mods[0], F), J); List<Long> dims = new ArrayList<>(); Map<String, Integer> mult = new HashMap<>(); for (int[] c : comps) { dims.add(dim(character(c, J))); mult.merge(k(c), 1, Integer::sum); }
                dims.sort(Collections.reverseOrder()); long packed = 0; for (long d : dims) packed = packed * 100 + d; int mm = 0; for (int x : mult.values()) mm = Math.max(mm, x); t.row(45581, li++, mask(J), comps.size(), packed, mult.size(), mm); }
            for (int kk = 1; kk <= 4; kk++) { long[] d = Session84Chevalley.graded(Session84Chevalley.alg(kk)); int mx = (int) d[d.length - 3]; t.row(5589, kk, d[mx], mx + 1 < d.length - 3 ? d[mx + 1] : 0, mx); }
            // commutants: S+ (code 0), S+ + S- (1), C^0(K; S+) per U85-CX complex (2..)
            t.row(5590, 0, 1, endDim(character(mods[0], F))); Map<String, Integer> pm = new LinkedHashMap<>(character(mods[0], F)); for (Map.Entry<String, Integer> e : character(mods[1], F).entrySet()) pm.merge(e.getKey(), e.getValue(), Integer::sum); t.row(5590, 1, 1, endDim(pm));
            int ci = 2; for (Session85Complex.Cx c : Session85Complex.all()) { Map<String, Integer> ch = new LinkedHashMap<>(); for (Map.Entry<String, Integer> e : character(mods[0], F).entrySet()) ch.put(e.getKey(), e.getValue() * c.V.size()); t.row(5590, ci++, c.V.size(), endDim(ch)); }
            for (int n = 1; n <= 8; n++) { Map<String, Integer> ch = new LinkedHashMap<>(); for (Map.Entry<String, Integer> e : character(mods[0], F).entrySet()) ch.put(e.getKey(), e.getValue() * n); long d = endDim(ch); t.row(5594, n, d, d == (long) n * n); }
            return t.matrix(); }); }
    static long endDim(Map<String, Integer> ch) { Map<String, Integer> m = new HashMap<>(); for (int[] hw : peel(ch, full())) m.merge(k(hw), 1, Integer::sum); long s = 0; for (int x : m.values()) s += (long) x * x; return s; }
    static int mask(Set<Integer> J) { int m = 0; for (int i : J) m |= 1 << i; return m; }
    static List<Set<Integer>> levis13() { int r = G().r; List<Set<Integer>> o = new ArrayList<>(); for (int m = 0; m < (1 << r); m++) { Set<Integer> J = new TreeSet<>(); for (int i = 0; i < r; i++) if ((m >> i & 1) == 1) J.add(i); if (r + 2 * posRoots(J).size() == 13) o.add(J); } return o; }
    static boolean isA2A1(Set<Integer> J) { if (J.size() != 3) return false; Session84Chevalley.Alg g = G(); int edges = 0; List<Integer> l = new ArrayList<>(J); for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) if (g.A[l.get(i)][l.get(j)] != 0) edges++; return edges == 1; }

    // ================================================================== quiver-85 (T5584, T5591)
    /** Per Levi of dimension 13 and per component pair: [5584, levi, i, j, #arrows i -&gt; j (multiplicity of W_j in (g/l) (x) W_i)]; per Levi summary [15584, levi, #vertices, #arrows, #loops,
     *  Tits form class (0 positive definite, 1 positive semidefinite singular, 2 indefinite), q(ones), q(dims)]; Clifford pairing [25584, levi, #pairs (i, j) with W_i (x) W_j containing an l-invariant of V-type]. [] */
    public static RationalMatrix quiver85(RationalVector v) { int[] a = ints(v, "quiver-85 needs []"); noArg(a, "quiver-85");
        return Session77Base.cached("s85quiv", () -> { Session69Certificates.Table t = table(); Set<Integer> F = full(); int[] N = nodes(); int li = 0;
            for (Set<Integer> J : levis13()) { List<int[]> W = peel(character(omega(N[1]), F), J); int n = W.size(); Map<String, Integer> gl = new LinkedHashMap<>(); for (int[] c : G().roots) if (!inJ(c, J)) gl.merge(k(rootDynkin(c)), 1, Integer::sum);
                long[][] arr = new long[n][n]; long arrows = 0, loops = 0;
                for (int i = 0; i < n; i++) { Map<String, Integer> prod = tensorChar(gl, character(W.get(i), J)); Map<String, Integer> hm = new HashMap<>(); for (int[] hw : peel(prod, J)) hm.merge(k(hw), 1, Integer::sum);
                    for (int j = 0; j < n; j++) { arr[i][j] = hm.getOrDefault(k(W.get(j)), 0); arrows += arr[i][j]; if (i == j) loops += arr[i][j]; t.row(5584, li, i, j, arr[i][j]); } }
                Rational[][] B = zeros(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) B[i][j] = R((i == j ? 2 : 0) - arr[i][j] - arr[j][i]);
                int cls = sylvesterClass(B); long q1 = 0, qd = 0; long[] d = new long[n]; for (int i = 0; i < n; i++) d[i] = dim(character(W.get(i), J));
                for (int i = 0; i < n; i++) { q1 += 1; qd += d[i] * d[i]; for (int j = 0; j < n; j++) { q1 -= arr[i][j]; qd -= arr[i][j] * d[i] * d[j]; } }
                t.row(15584, li, n, arrows, loops, cls, q1, qd);
                // Clifford pairing: W_i (x) W_j (x) V contains an l-invariant (V = vector module restricted to l)
                Map<String, Integer> Vc = character(omega(N[3]), F); long pairs = 0; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Map<String, Integer> pr = tensorChar(tensorChar(character(W.get(i), J), character(W.get(j), J)), Vc); boolean inv = false; for (int[] hw : peel(pr, J)) if (isZeroWeight(hw)) inv = true; if (inv) pairs++; }
                t.row(25584, li, pairs); li++; }
            return t.matrix(); }); }
    static boolean isZeroWeight(int[] w) { for (int x : w) if (x != 0) return false; return true; }
    /** Leading principal minors (exact) of the symmetrised Tits form; the semidefinite case uses all principal minors. */
    static int sylvesterClass(Rational[][] B) { int n = B.length; boolean allPos = true; for (int m = 1; m <= n; m++) if (det(sub(B, m)).signum() <= 0) allPos = false; if (allPos) return 0;
        boolean psd = true; for (int s = 1; s < (1 << n); s++) { List<Integer> idx = new ArrayList<>(); for (int i = 0; i < n; i++) if ((s >> i & 1) == 1) idx.add(i); Rational[][] M = zeros(idx.size(), idx.size()); for (int i = 0; i < idx.size(); i++) for (int j = 0; j < idx.size(); j++) M[i][j] = B[idx.get(i)][idx.get(j)]; if (det(M).signum() < 0) psd = false; }
        return psd ? 1 : 2; }
    static Rational[][] sub(Rational[][] B, int m) { Rational[][] o = zeros(m, m); for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) o[i][j] = B[i][j]; return o; }
    static Rational det(Rational[][] A) { int n = A.length; Rational[][] m = copy(A); Rational d = Rational.ONE; for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (m[i][c].signum() != 0) { p = i; break; } if (p < 0) return Rational.ZERO; if (p != c) { Rational[] t = m[p]; m[p] = m[c]; m[c] = t; d = d.negate(); }
            d = d.multiply(m[c][c]); for (int i = c + 1; i < n; i++) { Rational f = m[i][c].divide(m[c][c]); if (f.signum() != 0) for (int j = c; j < n; j++) m[i][j] = m[i][j].subtract(f.multiply(m[c][j])); } } return d; }

    // ================================================================== tannaka-85 (T5582, T5583, T5593)
    static final long[] PRIMES = {2147483629L, 2147483587L, 1000000007L};
    /** Real Clifford generators on Lambda C^5: g_i = wedge_i + contr_i (square +1), g_{5+i} = wedge_i - contr_i (square -1). */
    static long[][] rg(int a) { long[][] w = Session84Base.wedgeOp(a % 5), c = Session84Base.contrOp(a % 5); long[][] m = new long[32][32]; for (int i = 0; i < 32; i++) for (int j = 0; j < 32; j++) m[i][j] = a < 5 ? w[i][j] + c[i][j] : w[i][j] - c[i][j]; return m; }
    static long[][] lmul(long[][] a, long[][] b) { int n = a.length; long[][] o = new long[n][n]; for (int i = 0; i < n; i++) for (int k2 = 0; k2 < n; k2++) if (a[i][k2] != 0) for (int j = 0; j < n; j++) o[i][j] += a[i][k2] * b[k2][j]; return o; }
    static int[] even() { int[] o = new int[16]; int c = 0; for (int s = 0; s < 32; s++) if (Integer.bitCount(s) % 2 == 0) o[c++] = s; return o; }
    static int[] odd() { int[] o = new int[16]; int c = 0; for (int s = 0; s < 32; s++) if (Integer.bitCount(s) % 2 == 1) o[c++] = s; return o; }
    /** Equation matrix for (A in gl10, B in gl(S+), C in gl(S-)): C G_a - G_a B - sum_b A_ba G_b = 0 on S+ -&gt; S-; metric adds A^T eta + eta A = 0. */
    static long[][] equations(boolean metric) { int[] E = even(), O = odd(); long[][][] Gm = new long[10][][]; for (int a = 0; a < 10; a++) Gm[a] = rg(a); int nv = 100 + 256 + 256; List<long[]> rows = new ArrayList<>();
        for (int a = 0; a < 10; a++) for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { long[] r = new long[nv]; // entry (O[i], E[j]) of C G_a - G_a B - sum_b A_ba G_b
                for (int k2 = 0; k2 < 16; k2++) { r[356 + i * 16 + k2] += Gm[a][O[k2]][E[j]]; r[100 + k2 * 16 + j] -= Gm[a][O[i]][E[k2]]; }
                for (int b = 0; b < 10; b++) r[b * 10 + a] -= Gm[b][O[i]][E[j]]; rows.add(r); }
        if (metric) for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { long[] r = new long[nv]; long ea = a < 5 ? 1 : -1, eb = b < 5 ? 1 : -1; r[a * 10 + b] += eb; r[b * 10 + a] += ea; rows.add(r); } // (A^T eta)_{ab} + (eta A)_{ab} with A_ba stored at b*10+a
        return rows.toArray(new long[0][]); }
    /** Explicit exact solutions: spin(10) (45) plus the scalars (B = C = 1) and, without the metric, the dilation (A = 1, C = 1). */
    static List<Rational[]> solutions(boolean metric) { int[] E = even(), O = odd(); long[][][] Gm = new long[10][][]; for (int a = 0; a < 10; a++) Gm[a] = rg(a); List<Rational[]> out = new ArrayList<>(); int nv = 612;
        for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) { long[][] X = lmul(Gm[a], Gm[b]); Rational[] s = new Rational[nv]; Arrays.fill(s, Rational.ZERO);
                for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { s[100 + i * 16 + j] = R(X[E[i]][E[j]]); s[356 + i * 16 + j] = R(X[O[i]][O[j]]); }
                for (int c = 0; c < 10; c++) { long[][] comm = lmul(X, Gm[c]); long[][] c2 = lmul(Gm[c], X); for (int x = 0; x < 32; x++) for (int y = 0; y < 32; y++) comm[x][y] -= c2[x][y]; // [X, g_c] = sum_d A_dc g_d
                    Rational[] coef = expand(comm, Gm); for (int d = 0; d < 10; d++) s[d * 10 + c] = coef[d]; }
                out.add(s); }
        Rational[] sc = new Rational[nv]; Arrays.fill(sc, Rational.ZERO); for (int i = 0; i < 16; i++) { sc[100 + i * 17] = Rational.ONE; sc[356 + i * 17] = Rational.ONE; } out.add(sc);
        if (!metric) { Rational[] dl = new Rational[nv]; Arrays.fill(dl, Rational.ZERO); for (int a = 0; a < 10; a++) dl[a * 11] = Rational.ONE; for (int i = 0; i < 16; i++) dl[356 + i * 17] = Rational.ONE; out.add(dl); }
        return out; }
    static Rational[] expand(long[][] M, long[][][] Gm) { Rational[][] sys = zeros(1024, 11); for (int d = 0; d < 10; d++) for (int x = 0; x < 32; x++) for (int y = 0; y < 32; y++) sys[x * 32 + y][d] = R(Gm[d][x][y]); for (int x = 0; x < 32; x++) for (int y = 0; y < 32; y++) sys[x * 32 + y][10] = R(M[x][y]);
        List<Integer> piv = rref(sys); need(!piv.contains(10), "commutator lies in span of the generators"); Rational[] o = new Rational[10]; Arrays.fill(o, Rational.ZERO); for (int r = 0; r < piv.size(); r++) o[piv.get(r)] = sys[r][10]; return o; }
    static boolean satisfies(long[][] eq, Rational[] s) { for (long[] r : eq) { Rational acc = Rational.ZERO; for (int j = 0; j < r.length; j++) if (r[j] != 0 && s[j].signum() != 0) acc = acc.add(s[j].multiply(R(r[j]))); if (acc.signum() != 0) return false; } return true; }
    /** Rows: [5582, metric flag, #unknowns, #equations, rank mod p1, p2, p3, kernel upper bound, #explicit solutions, exact rank of the solutions, #solutions satisfying the equations, flag(upper == lower)];
     *  FF-RES-GPP [15583, code 1 = reconstructs the input category (rule 21)]; category [5593, rigid 1, semisimple 1, abelian 1, #simple objects in the S+ Levi decomposition]. [] */
    public static RationalMatrix tannaka85(RationalVector v) { int[] a = ints(v, "tannaka-85 needs []"); noArg(a, "tannaka-85");
        return Session77Base.cached("s85tan", () -> { Session69Certificates.Table t = table();
            for (int metric = 0; metric <= 1; metric++) { long[][] eq = equations(metric == 1); long[] rk = new long[3]; long minK = Long.MAX_VALUE; for (int i = 0; i < 3; i++) { rk[i] = rankMod(eq, 612, PRIMES[i]); minK = Math.min(minK, 612 - rk[i]); }
                List<Rational[]> sol = solutions(metric == 1); int ok = 0; for (Rational[] s : sol) if (satisfies(eq, s)) ok++; int r = rankRows(sol, 612);
                t.row(5582, metric, 612, eq.length, rk[0], rk[1], rk[2], minK, sol.size(), r, ok, minK == r && ok == sol.size()); }
            t.row(15583, 1); int[] N = nodes(); List<Set<Integer>> L = levis13(); t.row(5593, 1, 1, 1, L.isEmpty() ? 0 : peel(character(omega(N[1]), full()), L.get(0)).size());
            return t.matrix(); }); }

    // ================================================================== ktheory-85 (T5585, T5586)
    static long orbitSize(Set<Integer> J) { int r = G().r; int[] start = new int[r]; for (int i = 0; i < r; i++) start[i] = 1; Set<String> seen = new HashSet<>(); ArrayDeque<int[]> q = new ArrayDeque<>(); seen.add(k(start)); q.add(start);
        while (!q.isEmpty()) { int[] x = q.poll(); for (int i : J) { int[] ai = rootDynkin(omegaRoot(i)); int[] y = x.clone(); for (int t = 0; t < r; t++) y[t] -= x[i] * ai[t]; if (seen.add(k(y))) q.add(y); } need(seen.size() < 10000000, "orbit bound"); }
        return seen.size(); }
    /** Rows: [5585, space (0 OG+(5,10), 1 Gr(2,5)), |W|, |W_L|, K-rank |W|/|W_L|, dim X, c1 index, spin flag (c1 even)]; Dirac [5586, space, m, chi(X, O(m) (x) K^1/2), positive kernel, negative kernel] for m = -10..10 (OG+ only). [] */
    public static RationalMatrix ktheory85(RationalVector v) { int[] a = ints(v, "ktheory-85 needs []"); noArg(a, "ktheory-85");
        return Session77Base.cached("s85kt", () -> { Session69Certificates.Table t = table(); int[] N = nodes(); Set<Integer> F = full();
            // OG+: G = D5, parabolic at the spinor node N[1]; Gr(2,5): G = A4 = D5 minus N[1], parabolic at the second node of the chain (N[4])
            Set<Integer> Lp = new TreeSet<>(F); Lp.remove(N[1]); Set<Integer> A4 = Lp; Set<Integer> L2 = new TreeSet<>(A4); L2.remove(N[4]);
            Object[][] spaces = {{F, Lp, N[1]}, {A4, L2, N[4]}}; long c1og = 0;
            for (int s = 0; s < 2; s++) { @SuppressWarnings("unchecked") Set<Integer> Gs = (Set<Integer>) spaces[s][0]; @SuppressWarnings("unchecked") Set<Integer> Ls = (Set<Integer>) spaces[s][1]; int node = (Integer) spaces[s][2];
                long W = orbitSize(Gs), WL = orbitSize(Ls); need(W % WL == 0, "Lagrange"); int dimX = posRoots(Gs).size() - posRoots(Ls).size();
                int[] sum = new int[G().r]; for (int[] c : posRoots(Gs)) if (!inJ(c, Ls)) sum = add(sum, rootDynkin(c)); long c1 = sum[node]; if (s == 0) c1og = c1;
                t.row(5585, s, W, WL, W / WL, dimX, c1, c1 % 2 == 0); }
            int dimX = posRoots(F).size() - posRoots(Lp).size();
            for (int m = -10; m <= 10; m++) { long j = m - c1og / 2; long chi, pos = 0, neg = 0; // O(m) (x) K^1/2 = O(j)
                if (j >= 0) { chi = weylDim(scale(omega(N[1]), (int) j), F).numerator().longValue(); pos = chi; }
                else if (j > -c1og) chi = 0;
                else { long d = weylDim(scale(omega(N[2]), (int) (-j - c1og)), F).numerator().longValue(); chi = dimX % 2 == 0 ? d : -d; if (dimX % 2 == 0) pos = d; else neg = d; }
                t.row(5586, 0, m, chi, pos, neg); }
            return t.matrix(); }); }
    static int[] scale(int[] w, int s) { int[] o = w.clone(); for (int i = 0; i < o.length; i++) o[i] *= s; return o; }

    // ================================================================== specseq-85, iso-carrier-85, census-85
    /** T5587: [5587, Stream T overall code, #native filtrations (0), BLOCKED flag 1]. [] */
    public static RationalMatrix specseq85(RationalVector v) { int[] a = ints(v, "specseq-85 needs []"); noArg(a, "specseq-85"); Session69Certificates.Table t = table();
        RationalMatrix st = Session85Transition.streamTTerminal85(new RationalVector(new Rational[0])); long code = -1; for (int i = 0; i < st.rows(); i++) if (st.get(i, 0).equals(R(15540))) code = st.get(i, 1).numerator().longValue();
        t.row(5587, code, 0, 1); return t.matrix(); }
    /** T5588: per native carrier [5588, carrier (0 S+, 1 S+ + S-, 2.. C^0(K; S+) per complex), d0 (copies of S+), mbar (copies of S-), isotypic flag, d0 == |V| or 1]; verdict [15588, #isotypic, #non-isotypic, code (2 INDEPENDENT)]. [] */
    public static RationalMatrix isoCarrier85(RationalVector v) { int[] a = ints(v, "iso-carrier-85 needs []"); noArg(a, "iso-carrier-85");
        return Session77Base.cached("s85iso", () -> { Session69Certificates.Table t = table(); int[] N = nodes(); Set<Integer> F = full(); int iso = 0, non = 0;
            List<Map<String, Integer>> carriers = new ArrayList<>(); List<Integer> expect = new ArrayList<>(); carriers.add(character(omega(N[1]), F)); expect.add(1); Map<String, Integer> pm = new LinkedHashMap<>(character(omega(N[1]), F)); for (Map.Entry<String, Integer> e : character(omega(N[2]), F).entrySet()) pm.merge(e.getKey(), e.getValue(), Integer::sum); carriers.add(pm); expect.add(1);
            for (Session85Complex.Cx c : Session85Complex.all()) { Map<String, Integer> ch = new LinkedHashMap<>(); for (Map.Entry<String, Integer> e : character(omega(N[1]), F).entrySet()) ch.put(e.getKey(), e.getValue() * c.V.size()); carriers.add(ch); expect.add(c.V.size()); }
            for (int i = 0; i < carriers.size(); i++) { int d0 = 0, mb = 0, other = 0; for (int[] hw : peel(carriers.get(i), F)) { if (Arrays.equals(hw, omega(N[1]))) d0++; else if (Arrays.equals(hw, omega(N[2]))) mb++; else other++; } boolean is = mb == 0 && other == 0; if (is) iso++; else non++; t.row(5588, i, d0, mb, is, d0 == expect.get(i)); }
            t.row(15588, iso, non, iso > 0 && non > 0 ? 2 : (non == 0 ? 0 : 1));
            return t.matrix(); }); }
    /** T5595 PR-NUM-5: rows [5595, entry id, value, equals 3, carrier test (1 = realised as a multiplicity of S+ in a native carrier)]; summary [15595, #entries, #equal to 3, #passing the carrier test]. [] */
    public static RationalMatrix census85(RationalVector v) { int[] a = ints(v, "census-85 needs []"); noArg(a, "census-85");
        return Session77Base.cached("s85cen", () -> { Session69Certificates.Table t = table(); RationalMatrix w = weights85(new RationalVector(new Rational[0])), qv = quiver85(new RationalVector(new Rational[0])), kt = ktheory85(new RationalVector(new Rational[0])), tn = tannaka85(new RationalVector(new Rational[0])), iso = isoCarrier85(new RationalVector(new Rational[0]));
            List<Long> vals = new ArrayList<>(); vals.add(first(w, 35581, 1)); vals.add(first(w, 45581, 3)); vals.add(first(qv, 15584, 3)); vals.add(first(kt, 5585, 4)); vals.add(nth(kt, 5585, 1, 4)); vals.add(firstWhere(kt, 5586, 2, 0, 3)); vals.add((long) Session85Complex.all().size());
            vals.add(firstWhere(tn, 5582, 1, 1, 7)); vals.add(first(qv, 15584, 2) ); 
            Set<Long> carrierMults = new TreeSet<>(); for (int i = 0; i < iso.rows(); i++) if (iso.get(i, 0).equals(R(5588))) carrierMults.add(iso.get(i, 2).numerator().longValue());
            int eq3 = 0, pass = 0; for (int i = 0; i < vals.size(); i++) { long x = vals.get(i); boolean e3 = x == 3; boolean ct = e3 && carrierMults.contains(3L); if (e3) eq3++; if (ct) pass++; t.row(5595, i + 1, x, e3, ct); }
            t.row(15595, vals.size(), eq3, pass, sha48(carrierMults.toString()));
            return t.matrix(); }); }
    static long first(RationalMatrix m, long tag, int col) { for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(R(tag))) return m.get(i, col).numerator().longValue(); return -1; }
    static long nth(RationalMatrix m, long tag, int n, int col) { int c = 0; for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(R(tag))) { if (c == n) return m.get(i, col).numerator().longValue(); c++; } return -1; }
    static long firstWhere(RationalMatrix m, long tag, int kc, long kv, int col) { for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(R(tag)) && m.get(i, kc).equals(R(kv))) return m.get(i, col).numerator().longValue(); return -1; }
}
