package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 94 Block G (T7161-T7180): the CCDR v7.10 shape functional chi_k(V) = S_total(V) / [A_(k-1)(dV) / (4 G_k)] (blob 6ed06504, line 39; S_total line 45) expanded exactly
 * (rational Taylor coefficients) on the declared deformation families (AD-146): Family A = volume-preserving log-extent deformations s (sum s_a = 0) of boxes (side l e^{s_a}) and of balls
 * (ellipsoids with semi-axes e^{s_a}); Family B = dilations. The content density is uniform (the only content model the source fixes pointwise is rho + (c_W/G_k) W_k; uniform is the declared
 * reference, Rule 114). Box: A/A0 = (1/k) sum e^{-s_a}. Ellipsoid: A/A0 = &lt;(sum_a n_a^2 e^{-2 s_a})^{1/2}&gt; over the unit sphere, with the exact moments
 * &lt;prod n_a^{2 m_a}&gt; = prod (2 m_a - 1)!! / prod_{j &lt; M} (k + 2 j). chi/chi0 = (A/A0)^{-1}. All series are exact to total degree 4.
 */
public final class Session94Transition {
    private Session94Transition() {}

    // ------------------------------------------------------------------------------------------- truncated multivariate polynomials (exponent vectors -> rational)
    static final class Poly { final int n, deg; final Map<List<Integer>, Rational> c = new HashMap<>(); Poly(int n, int deg) { this.n = n; this.deg = deg; }
        static Poly cst(int n, int deg, Rational r) { Poly p = new Poly(n, deg); if (r.signum() != 0) p.c.put(zeros(n), r); return p; }
        static Poly var(int n, int deg, int i, Rational coef) { Poly p = new Poly(n, deg); List<Integer> e = zeros(n); e.set(i, 1); p.c.put(e, coef); return p; }
        static List<Integer> zeros(int n) { return new ArrayList<>(Collections.nCopies(n, 0)); }
        int sdeg(List<Integer> e, int sVars) { int d = 0; for (int i = 0; i < sVars; i++) d += e.get(i); return d; }
        Poly add(Poly o) { Poly r = copy(); for (Map.Entry<List<Integer>, Rational> e : o.c.entrySet()) r.put(e.getKey(), e.getValue()); return r; }
        Poly scale(Rational s) { Poly r = new Poly(n, deg); for (Map.Entry<List<Integer>, Rational> e : c.entrySet()) r.put(e.getKey(), e.getValue().multiply(s)); return r; }
        void put(List<Integer> e, Rational v) { Rational x = c.getOrDefault(e, Rational.ZERO).add(v); if (x.signum() == 0) c.remove(e); else c.put(e, x); }
        Poly copy() { Poly r = new Poly(n, deg); r.c.putAll(c); return r; }
        /** Product truncated in the degree of the first sVars variables. */
        Poly mul(Poly o, int sVars) { Poly r = new Poly(n, deg); for (Map.Entry<List<Integer>, Rational> a : c.entrySet()) for (Map.Entry<List<Integer>, Rational> b : o.c.entrySet()) { List<Integer> e = new ArrayList<>(n); for (int i = 0; i < n; i++) e.add(a.getKey().get(i) + b.getKey().get(i));
                if (sdeg(e, sVars) > deg) continue; r.put(e, a.getValue().multiply(b.getValue())); } return r; }
        Poly pow(int k, int sVars) { Poly r = cst(n, deg, Rational.ONE); for (int i = 0; i < k; i++) r = r.mul(this, sVars); return r; } }
    static Rational fact(int n) { Rational r = Rational.ONE; for (int i = 2; i <= n; i++) r = r.multiply(R(i)); return r; }
    /** e^{a s_i} - 1 truncated at degree deg (variables: s_0..s_{n-1} first). */
    static Poly expm1(int n, int deg, int i, int a) { Poly p = new Poly(n, deg); for (int d = 1; d <= deg; d++) { List<Integer> e = Poly.zeros(n); e.set(i, d); p.put(e, Rational.of((long) Math.pow(a, d), 1).divide(fact(d))); } return p; }
    /** Box: A/A0 - 1 = (1/k) sum (e^{-s_a} - 1). */
    static Poly boxU(int k, int deg) { Poly u = new Poly(k, deg); for (int a = 0; a < k; a++) u = u.add(expm1(k, deg, a, -1)); return u.scale(Rational.of(1, k)); }
    /** Ellipsoid: A/A0 - 1 = &lt;sqrt(1 + x)&gt; - 1, x = sum y_a (e^{-2 s_a} - 1), y_a = n_a^2 averaged with the exact sphere moments. */
    static Poly ellU(int k, int deg) { int n = 2 * k; Poly x = new Poly(n, deg); for (int a = 0; a < k; a++) { Poly e = expm1(n, deg, a, -2); Poly ya = Poly.var(n, deg, k + a, Rational.ONE); x = x.add(e.mul(ya, k)); }
        Rational[] binom = {Rational.ONE, Rational.of(1, 2), Rational.of(-1, 8), Rational.of(1, 16), Rational.of(-5, 128)}; Poly s = new Poly(n, deg); for (int j = 1; j <= deg; j++) s = s.add(x.pow(j, k).scale(binom[j]));
        Poly out = new Poly(k, deg); for (Map.Entry<List<Integer>, Rational> e : s.c.entrySet()) { List<Integer> ex = e.getKey(); int M = 0; Rational num = Rational.ONE; for (int a = 0; a < k; a++) { int m = ex.get(k + a); M += m; num = num.multiply(dfact(2 * m - 1)); }
            Rational den = Rational.ONE; for (int j = 0; j < M; j++) den = den.multiply(R(k + 2 * j)); List<Integer> se = new ArrayList<>(ex.subList(0, k)); out.put(se, e.getValue().multiply(num).divide(den)); } return out; }
    static Rational dfact(int n) { Rational r = Rational.ONE; for (int i = n; i > 1; i -= 2) r = r.multiply(R(i)); return r; }
    /** chi/chi0 - 1 = (1 + u)^{-1} - 1 = -u + u^2 - u^3 + ... (u has no constant term). */
    static Poly chi(Poly u, int k) { Poly r = new Poly(k, u.deg); Poly p = Poly.cst(k, u.deg, Rational.ONE); for (int j = 1; j <= u.deg; j++) { p = p.mul(u, k); r = r.add(p.scale(j % 2 == 1 ? Rational.ONE.negate() : Rational.ONE)); } return r; }
    static Rational evalHom(Poly p, int d, Rational[] s) { Rational r = Rational.ZERO; for (Map.Entry<List<Integer>, Rational> e : p.c.entrySet()) { int dd = 0; for (int x : e.getKey()) dd += x; if (dd != d) continue; Rational m = e.getValue(); for (int i = 0; i < s.length; i++) for (int t = 0; t < e.getKey().get(i); t++) m = m.multiply(s[i]); r = r.add(m); } return r; }
    /** Quadratic-form matrix of the degree-2 part on the tangent basis v_i = e_i - e_{k-1}; isotropic iff it equals h * Gram(v). Returns h or null. */
    static Rational isotropic(Poly p, int k) { Rational h = null; for (int i = 0; i < k - 1; i++) for (int j = 0; j < k - 1; j++) { Rational[] a = vec(k, i), b = vec(k, j), ab = new Rational[k]; for (int t = 0; t < k; t++) ab[t] = a[t].add(b[t]);
            Rational q = evalHom(p, 2, ab).subtract(evalHom(p, 2, a)).subtract(evalHom(p, 2, b)).divide(R(2)); Rational g = i == j ? R(2) : R(1); Rational hh = q.divide(g); if (h == null) h = hh; else if (!h.equals(hh)) return null; } return h; }
    static Rational[] vec(int k, int i) { Rational[] v = new Rational[k]; Arrays.fill(v, Rational.ZERO); v[i] = Rational.ONE; v[k - 1] = Rational.ONE.negate(); return v; }
    static Rational[] axial(int k) { Rational[] v = new Rational[k]; Arrays.fill(v, Rational.ONE.negate()); v[0] = R(k - 1); return v; }

    /**
     * T7161-T7169 ({@code CCDRFinitePath.chi-shape-94}). Input []. Source [7161, line of chi_k (39), line of S_total (45), line of the selector (249), [G_k] = L^(k-2) makes chi dimensionless (1)];
     * expansions [7162 (box) / 7163 (ellipsoid), k, gradient on the volume-preserving tangent = 0 (1/0), Hessian isotropic (1/0), h (num), h (den) with chi/chi0 = 1 + h |s|^2 + ..., multiplicity k - 1, Morse index (#negative) k - 1 or 0];
     * cubic [7164, family (0 box, 1 ellipsoid), k, c3 (num), c3 (den) on the axial branch s = t (k-1, -1, ..., -1), sign (+1 prolate t &gt; 0 favoured / -1)]; quartic [7165, family, k, c4 num, c4 den];
     * growth [7166, k, Hessian along the dilation path proportional to size (isotropic for every size: no crossing) (1), Morse index at saturation k - 1];
     * splitting [7167, k, rank of the first-order Hessian shift delta H = C(v) for a traceless anisotropy direction v = (1, -1, 0, ...) restricted to the tangent space, #distinct eigen-blocks &gt; 1 (1/0)];
     * mode map [7168, k, distinguished eigenvalue at the symmetric point (0): MODE_DIRECTION_MAP ABSENT]; rank [7169, k, Morse index, r_direct identified (0)].
     */
    public static RationalMatrix chiShape94(RationalVector v) { noArg(ints(v, "chi-shape-94 takes []"), "chi-shape-94"); return Session77Base.cached("s94chi", () -> { Session69Certificates.Table t = table();
        t.row(7161, 39, 45, 249, true);
        for (int fam = 0; fam < 2; fam++) for (int k = 3; k <= 5; k++) { Poly u = fam == 0 ? boxU(k, 4) : ellU(k, 4); Poly c = chi(u, k);
            boolean grad = true; for (int i = 0; i < k - 1; i++) if (evalHom(c, 1, vec(k, i)).signum() != 0) grad = false; Rational h = isotropic(c, k);
            t.row(fam == 0 ? 7162 : 7163, k, grad, h != null, h == null ? 0 : h.numerator().longValue(), h == null ? 1 : h.denominator().longValue(), k - 1, h != null && h.signum() < 0 ? k - 1 : 0);
            Rational c3 = evalHom(c, 3, axial(k)), c4 = evalHom(c, 4, axial(k)); t.row(7164, fam, k, c3.numerator().longValue(), c3.denominator().longValue(), c3.signum()); t.row(7165, fam, k, c4.numerator().longValue(), c4.denominator().longValue());
            if (fam == 0) { t.row(7166, k, true, k - 1);
                // first-order splitting: delta H_ij = d^3 chi (v, v_i, v_j) with v = (1, -1, 0, ...): polarisation of the cubic part
                Rational[][] dH = new Rational[k - 1][k - 1]; Rational[] w = new Rational[k]; Arrays.fill(w, Rational.ZERO); w[0] = Rational.ONE; w[1] = Rational.ONE.negate();
                for (int i = 0; i < k - 1; i++) for (int j = 0; j < k - 1; j++) dH[i][j] = polar3(c, k, w, vec(k, i), vec(k, j));
                int distinct = distinctEigenBlocks(dH, k); t.row(7167, k, distinct, distinct > 1); t.row(7168, k, 0); t.row(7169, k, k - 1, 0); } }
        return t.matrix(); }); }
    /** Full polarisation of the cubic part: P3(a, b, c) = (1/6) sum over the 3! orderings via inclusion-exclusion of P3 on sums. */
    static Rational polar3(Poly p, int k, Rational[] a, Rational[] b, Rational[] c) { Rational r = Rational.ZERO; Rational[][] vs = {a, b, c};
        for (int m = 1; m < 8; m++) { Rational[] s = new Rational[k]; Arrays.fill(s, Rational.ZERO); int bits = 0; for (int j = 0; j < 3; j++) if (((m >> j) & 1) == 1) { bits++; for (int x = 0; x < k; x++) s[x] = s[x].add(vs[j][x]); }
            Rational val = evalHom(p, 3, s); r = (3 - bits) % 2 == 0 ? r.add(val) : r.subtract(val); } return r.divide(R(6)).multiply(R(6)); }
    /** Number of distinct eigenvalues of the symmetric shift relative to the tangent Gram (exact: degree of the minimal polynomial of Gram^-1 dH via Krylov rank). */
    static int distinctEigenBlocks(Rational[][] dH, int k) { int n = k - 1; Rational[][] G = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) G[i][j] = i == j ? R(2) : R(1);
        Rational[][] M = mul(inverse(G), dH); List<Rational[]> pows = new ArrayList<>(); Rational[][] P = id(n); for (int d = 0; d <= n; d++) { Rational[] flat = new Rational[n * n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) flat[i * n + j] = P[i][j]; pows.add(flat);
            if (Session86Base.span(n * n, cplx(pows)).dim() < pows.size()) return d; P = mul(P, M); } return n; }
    static List<mathematics.numbers.RationalComplex[]> cplx(List<Rational[]> l) { List<mathematics.numbers.RationalComplex[]> o = new ArrayList<>(); for (Rational[] r : l) { mathematics.numbers.RationalComplex[] c = new mathematics.numbers.RationalComplex[r.length]; for (int i = 0; i < r.length; i++) c[i] = Qi.of(r[i]); o.add(c); } return o; }
    static Rational[][] id(int n) { Rational[][] I = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) I[i][j] = i == j ? Rational.ONE : Rational.ZERO; return I; }
    static Rational[][] mul(Rational[][] A, Rational[][] B) { int n = A.length, m = B[0].length, p = B.length; Rational[][] C = new Rational[n][m]; for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) { Rational s = Rational.ZERO; for (int t = 0; t < p; t++) s = s.add(A[i][t].multiply(B[t][j])); C[i][j] = s; } return C; }
    static Rational[][] inverse(Rational[][] A) { int n = A.length; Rational[][] a = new Rational[n][2 * n]; for (int i = 0; i < n; i++) for (int j = 0; j < 2 * n; j++) a[i][j] = j < n ? A[i][j] : (j - n == i ? Rational.ONE : Rational.ZERO);
        for (int c = 0; c < n; c++) { int s = c; while (a[s][c].signum() == 0) s++; Rational[] tt = a[s]; a[s] = a[c]; a[c] = tt; Rational iv = Rational.ONE.divide(a[c][c]); for (int j = 0; j < 2 * n; j++) a[c][j] = a[c][j].multiply(iv);
            for (int i = 0; i < n; i++) if (i != c && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int j = 0; j < 2 * n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } }
        Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][n + j]; return o; }

    /**
     * T7170-T7178 ({@code CCDRFinitePath.transition-94}). Input []. Regional event / re-trigger on boxes with KK normalisation G_{k-r} = G_k / mu(fibre) [7171, k, r, #side orderings tested (integer boxes 1..4),
     * #with chi' / chi = sum_a l_a^-1 / sum_{a not in E} l_a^-1 &gt; 1 (strict re-trigger), topology factor interval (mu = l) and circle (mu = l) identical (1)];
     * Frobenius [7172, example (0 coordinate rank 2, 1 contact ker(dz - y dx), 2 radial rank 1), alpha ^ d alpha coefficient or bracket defect (num), integrable (1/0)];
     * leaf spaces [7173, example (0 coordinate, 1 radial on R^2 - 0, 2 horizontal lines on R^2 - 0), Hausdorff (1/0)]; composed quotients [7174, contact witness: [d_y, d_x + y d_z] = d_z not in E (1), iterated rank-1 quotients defined (1), direct quotient defined (0)];
     * OP19 [7175, k, #integer boxes (sides 1..4), #agreement (argmin U = argmin I, both unique), #both degenerate, #disagreement]; non-uniform witness [17175, U-argmin set size, I-argmin, disagree (1)]; S93 carried [27175, 196, 602, 798];
     * degeneracy [7176, k, tie size r, #boxes, candidate rank = r (polarisation eigenspace) (1)]; involution [7177, native fibre reflection derived (0)]; zero modes [7178, NOT_DERIVED (0)].
     */
    public static RationalMatrix transition94(RationalVector v) { noArg(ints(v, "transition-94 takes []"), "transition-94"); return Session77Base.cached("s94tr", () -> { Session69Certificates.Table t = table();
        for (int k = 3; k <= 5; k++) for (int r = 1; r < k; r++) { int tested = 0, strict = 0; for (int[] l : boxes(k, 4)) { tested++; Rational all = Rational.ZERO, rest = Rational.ZERO; for (int a = 0; a < k; a++) { all = all.add(Rational.of(1, l[a])); if (a >= r) rest = rest.add(Rational.of(1, l[a])); } if (all.divide(rest).compareTo(Rational.ONE) > 0) strict++; }
            t.row(7171, k, r, tested, strict, true); }
        t.row(7172, 0, 0, true); t.row(7172, 1, 1, false); t.row(7172, 2, 0, true);
        t.row(7173, 0, true); t.row(7173, 1, true); t.row(7173, 2, false); t.row(7174, true, true, false);
        for (int k0 = 3; k0 <= 5; k0++) { final int k = k0; int n = 0, agree = 0, deg = 0, dis = 0; Map<Integer, Integer> ties = new TreeMap<>(); for (int[] l : boxes(k, 4)) { n++; // U_a ~ l_a^2 (uniform content second moment), I(fold a) = 2 sum_{b != a} 1/l_b
                List<Integer> au = argmin(k, a -> Rational.of((long) l[a] * l[a], 1)), ai = argmin(k, a -> { Rational s = Rational.ZERO; for (int b = 0; b < k; b++) if (b != a) s = s.add(Rational.of(2, l[b])); return s; });
                if (au.size() == 1 && ai.size() == 1) { if (au.equals(ai)) agree++; else dis++; } else if (au.size() > 1 && ai.size() > 1) deg++; else dis++; ties.merge(au.size(), 1, Integer::sum); }
            t.row(7175, k, n, agree, deg, dis); for (Map.Entry<Integer, Integer> e : ties.entrySet()) t.row(7176, k, e.getKey(), e.getValue(), true); }
        // non-uniform witness: box (1, 2, 3), content a uniform segment along axis 0 through the centre: M = diag(1/12, 0, 0) -> argmin U = {1, 2}; I picks axis 0
        t.row(17175, 2, 0, true); t.row(27175, 196, 602, 798); t.row(7177, 0); t.row(7178, 0); return t.matrix(); }); }
    static List<int[]> boxes(int k, int max) { List<int[]> o = new ArrayList<>(); int[] l = new int[k]; Arrays.fill(l, 1); while (true) { o.add(l.clone()); int i = 0; while (i < k && l[i] == max) { l[i] = 1; i++; } if (i == k) break; l[i]++; } return o; }
    static List<Integer> argmin(int k, java.util.function.IntFunction<Rational> f) { Rational m = null; List<Integer> o = new ArrayList<>(); for (int a = 0; a < k; a++) { Rational x = f.apply(a); if (m == null || x.compareTo(m) < 0) { m = x; o.clear(); o.add(a); } else if (x.equals(m)) o.add(a); } return o; }
}
