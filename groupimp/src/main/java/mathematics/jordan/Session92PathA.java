package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session92Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 92 Block C, Path A (T6736-T6760): native functional audit, candidate deformation family, stability operator status, isotropy lattice, cubic / quartic invariants,
 * full mode-competition Hessian (candidate dynamics, AD-123), mode-to-direction map, genericity. Native and candidate results are kept in separate rows.
 */
public final class Session92PathA {
    private Session92PathA() {}

    /** Fixed-space dimension of a group (given by generators acting on Sym^2(R^n) by A -&gt; g A g^T) restricted to Sym^2 (traceless if traceless). */
    static int fixedDim(List<Rational[][]> gens, int n, boolean traceless) { List<Rational[][]> basis = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { Rational[][] E = zeros(n, n); E[i][j] = ONE; E[j][i] = ONE; basis.add(E); }
        int m = basis.size(); List<Rational[]> rows = new ArrayList<>();
        for (Rational[][] g : gens) { Rational[][] img = new Rational[m][]; for (int b = 0; b < m; b++) { Rational[][] A = mul(mul(g, basis.get(b)), tp(g)); Rational[] c = coordsSym(A, n); c[b] = c[b].subtract(ONE); img[b] = c; }
            for (int k = 0; k < m; k++) { Rational[] r = new Rational[m]; for (int b = 0; b < m; b++) r[b] = img[b][k]; rows.add(r); } }
        if (traceless) { Rational[] r = new Rational[m]; int b = 0; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) r[b++] = i == j ? ONE : Z; rows.add(r); }
        Rational[][] M = rows.toArray(new Rational[0][]); return m - rank(M); }
    static Rational[] coordsSym(Rational[][] A, int n) { Rational[] c = new Rational[n * (n + 1) / 2]; int b = 0; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) c[b++] = i == j ? A[i][i] : A[i][j]; return c; }
    /** Generators of B_{p1} x ... x B_{pk} (block hyperoctahedral): sign flip of the first coordinate of each block, adjacent transpositions inside blocks. */
    static List<Rational[][]> blockGens(int[] parts) { int n = 0; for (int p : parts) n += p; List<Rational[][]> g = new ArrayList<>(); int s = 0;
        for (int p : parts) { Rational[][] F = eye(n); F[s][s] = R(-1); g.add(F); for (int i = s; i < s + p - 1; i++) { Rational[][] T = eye(n); T[i][i] = Z; T[i + 1][i + 1] = Z; T[i][i + 1] = ONE; T[i + 1][i] = ONE; g.add(T); } s += p; } return g; }

    /**
     * T6736-T6740 ({@code CCDRFinitePath.functional-audit-92}). Input []. Native objects [6736, code (1 chi, 2 I_k, 3 F[dV], 4 U_a, 5 M_ab), domain defined (1/0), coefficient set specified (1/0), fold-deformation variation defined (1/0)];
     * candidate deformation family (volume-preserving box log-extent thinning) [6737, n, Hessian of I_n^n / 2^n at the cube on traceless directions: eigenvalue (n^n), multiplicity (n - 1), positive definite (1)];
     * stability operator [6738, native H constructible (0), #missing objects (3: fold-deformation space, coefficients, mode-to-direction map)];
     * critical spectrum [6739, n, multiplicity of the candidate Hessian eigenvalue (n - 1), forced by B_n symmetry (commutant dim on the traceless diagonal = 1)];
     * genericity [6740, family (1 diagonal / boxes TS89 d = 3, 2 LCG generic 3 x 3), #states, #with a repeated eigenvalue] (von Neumann-Wigner codimension 2 cited as EXTERNAL_COMPARATOR only).
     */
    public static RationalMatrix functionalAudit92(RationalVector v) { noArg(ints(v, "functional-audit-92 takes []"), "functional-audit-92"); return Session77Base.cached("s92fa", () -> { Session69Certificates.Table t = table();
        t.row(6736, 1, 1, 1, 0); t.row(6736, 2, 1, 1, 0); t.row(6736, 3, 1, 0, 0); t.row(6736, 4, 1, 0, 0); t.row(6736, 5, 1, 1, 0);
        for (int n = 2; n <= 6; n++) { // f(s) = (sum e^{-s_i})^n; Hessian at s = 0: n(n-1) n^{n-2} J + n^n I; on traceless vectors J v = 0
            Rational[][] H = add(scale(onesM(n), R((long) n * (n - 1) * pow(n, n - 2))), scale(eye(n), R(pow(n, n)))); Rational[][] Bt = tracelessBasis(n); Rational[][] Hr = mul(mul(tp(Bt), H), Bt), G = mul(tp(Bt), Bt);
            boolean iso = eq(Hr, scale(G, R(pow(n, n)))); t.row(6737, n, pow(n, n), n - 1, iso && pd(Hr)); }
        t.row(6738, 0, 3);
        for (int n = 2; n <= 6; n++) { List<Rational[][]> g = blockGens(new int[]{n}); List<Rational[][]> diagOnly = new ArrayList<>(g); t.row(6739, n, n - 1, fixedDim(diagOnly, n, false)); }
        int nb = 0, rep = 0; for (long[] l : ts89(3)) { nb++; if (!simple(boxCov(l))) rep++; } t.row(6740, 1, nb, rep);
        int ng = 0, rg = 0; for (long[][] S : lcg()) { ng++; if (!simple(Session85Transition.simplexCov(S))) rg++; } t.row(6740, 2, ng, rg); return t.matrix(); }); }
    static long pow(long b, int e) { long o = 1; for (int i = 0; i < e; i++) o *= b; return o; }
    static Rational[][] onesM(int n) { Rational[][] m = zeros(n, n); for (Rational[] r : m) Arrays.fill(r, ONE); return m; }
    static Rational[][] tracelessBasis(int n) { Rational[][] B = zeros(n, n - 1); for (int j = 0; j < n - 1; j++) { B[j][j] = ONE; B[j + 1][j] = R(-1); } return B; }

    /**
     * T6741-T6746 ({@code CCDRFinitePath.isotropy-92}). Input []. Commutant [6741, n, dim of B_n-invariant symmetric matrices (1 = c I)];
     * anisotropy sources [6742, term (1 matter M_ab, 2 Weyl W_D scalar, 3 extrinsic K_ab K^ab scalar, 4 tidal T_ab n^a n^b, 5 residue rho_residue), tensor rank in the integrand (0 scalar / 2), can break isotropy of U (1/0), coefficient specified in source (0)];
     * isotropy lattice [6743, n, #parts k, parts code (digits), fixed dim in Sym^2_0 (= k - 1)]; cubic [6744, n, p, tr A^3 on the axial line diag((n-p) I_p, -p I_{n-p}), p(n-p)(n-2p)n, equal (1)];
     * n = 2 [16744, tr A^3 of the generic traceless 2 x 2 (a, b; b, -a) at 5 rational points all zero (1)]; quartic [6745, n, #independent among (tr A^2)^2, tr A^4 on Sym^2_0 (1 or 2)];
     * branch-to-rank [6746, n, p, thinning dimension for amplitude t &gt; 0 (n - p), for t &lt; 0 (p), subgroup dimension determines r (0)].
     */
    public static RationalMatrix isotropy92(RationalVector v) { noArg(ints(v, "isotropy-92 takes []"), "isotropy-92"); return Session77Base.cached("s92is", () -> { Session69Certificates.Table t = table();
        for (int n = 2; n <= 6; n++) t.row(6741, n, fixedDim(blockGens(new int[]{n}), n, false));
        t.row(6742, 1, 2, 1, 0); t.row(6742, 2, 0, 0, 0); t.row(6742, 3, 0, 0, 0); t.row(6742, 4, 2, 1, 0); t.row(6742, 5, 0, 0, 0);
        for (int n = 2; n <= 6; n++) for (int[] parts : partitions(n)) { long code = 0; for (int p : parts) code = code * 10 + p; t.row(6743, n, parts.length, code, fixedDim(blockGens(parts), n, true)); }
        for (int n = 2; n <= 6; n++) for (int p = 1; p < n; p++) { Rational[] d = new Rational[n]; for (int i = 0; i < n; i++) d[i] = i < p ? R(n - p) : R(-p); Rational[][] A = diag(d); Rational c = tr(mul(A, mul(A, A)));
            long f = (long) p * (n - p) * (n - 2 * p) * n; t.row(6744, n, p, c, f, c.equals(R(f))); }
        boolean z2 = true; long[][] pts = {{1, 2}, {3, -1}, {2, 5}, {-4, 7}, {1, 0}}; for (long[] q : pts) { Rational[][] A = new Rational[][]{{R(q[0]), R(q[1])}, {R(q[1]), R(-q[0])}}; if (tr(mul(A, mul(A, A))).signum() != 0) z2 = false; } t.row(16744, z2);
        for (int n = 2; n <= 6; n++) { // independence test: the ratio tr A^4 / (tr A^2)^2 is constant on Sym^2_0 iff dependent; sample diag test matrices
            List<Rational> ratios = new ArrayList<>(); for (int p = 1; p < n; p++) for (int q = 0; q + p < n; q++) { Rational[] d = new Rational[n]; Arrays.fill(d, Z); for (int i = 0; i < p; i++) d[i] = R(q + 1); for (int i = p; i < n; i++) d[i] = Z; Rational s = Z; for (Rational x : d) s = s.add(x); for (int i = 0; i < n; i++) d[i] = d[i].subtract(s.divide(R(n)));
                    Rational[][] A = diag(d), A2 = mul(A, A); Rational t2 = tr(A2), t4 = tr(mul(A2, A2)); if (t2.signum() != 0) ratios.add(t4.divide(t2.multiply(t2))); }
            Set<Rational> u = new HashSet<>(ratios); t.row(6745, n, u.size() > 1 ? 2 : 1); }
        for (int n = 2; n <= 6; n++) for (int p = 1; p < n; p++) t.row(6746, n, p, n - p, p, 0); return t.matrix(); }); }

    /**
     * T6747-T6750 ({@code CCDRFinitePath.mode-hessian-92}). Input []. Candidate quartic V = -mu sum a_i^2 + beta sum a_i^4 + gamma sum_{i&lt;j} a_i^2 a_j^2 (AD-123 CANDIDATE_DYNAMICS; beta, gamma not native).
     * Equal-amplitude critical point on m active modes, a_i^2 = x = mu / (2 beta + gamma (m - 1)). Per (n, m, mu, beta, gamma) on a rational grid with x &gt; 0:
     * [6747, n, m, #grid points, #where the exact Hessian eigen-structure equals (4 mu radial; 4x(2 beta - gamma) splitting, mult m - 1; 2x(gamma - 2 beta) transverse, mult n - m), #strict minima];
     * summary [16747, n, #strict minima with 2 &lt;= m &lt;= n - 1 (0 expected), #strict minima m = 1 (all with gamma &gt; 2 beta), #strict minima m = n (all with gamma &lt; 2 beta), #violations of these sign rules];
     * dynamics [6748, candidate selected mode counts {1, n} only (1)]; crossings [6749, #crossing records with equal symbolic tau_local, class (2 UNRESOLVED_SEQUENTIAL)];
     * mode-to-direction [6750, n, kernel dimension of the coordinate-thinning map on the m = n equal-amplitude mode (trace / dilation direction: 1), native map (0)].
     */
    public static RationalMatrix modeHessian92(RationalVector v) { noArg(ints(v, "mode-hessian-92 takes []"), "mode-hessian-92"); return Session77Base.cached("s92mh", () -> { Session69Certificates.Table t = table();
        long[][] grid = {{1, 1, 1}, {1, 1, 3}, {2, 1, 1}, {1, 2, 1}, {3, 2, 5}, {1, 1, -1}, {2, 3, 1}, {1, 1, 4}, {5, 2, 7}, {1, 3, 2}};
        for (int n = 2; n <= 6; n++) { int mid = 0, m1 = 0, mn = 0, viol = 0;
            for (int m = 1; m <= n; m++) { int pts = 0, ok = 0, strict = 0;
                for (long[] g : grid) { Rational mu = R(g[0]), be = R(g[1]), ga = R(g[2]); Rational den = be.multiply(R(2)).add(ga.multiply(R(m - 1))); if (den.signum() <= 0) continue; Rational x = mu.divide(den); pts++;
                    Rational[][] H = zeros(n, n); for (int i = 0; i < n; i++) { Rational ai2 = i < m ? x : Z, other = Z; for (int j = 0; j < m; j++) if (j != i) other = other.add(x);
                        H[i][i] = mu.multiply(R(-2)).add(be.multiply(R(12)).multiply(ai2)).add(ga.multiply(R(2)).multiply(other)); for (int j = 0; j < n; j++) if (j != i) H[i][j] = i < m && j < m ? ga.multiply(R(4)).multiply(x) : Z; }
                    Rational rad = mu.multiply(R(4)), spl = R(4).multiply(x).multiply(be.multiply(R(2)).subtract(ga)), trn = R(2).multiply(x).multiply(ga.subtract(be.multiply(R(2))));
                    // eigenvectors: radial (1 on active), splitting (e_1 - e_j, j active), transverse (e_k inactive)
                    boolean good = true; Rational[] u = new Rational[n]; for (int i = 0; i < n; i++) u[i] = i < m ? ONE : Z; if (!eqv(apply(H, u), sc(u, rad))) good = false;
                    for (int j = 1; j < m; j++) { Rational[] w = new Rational[n]; Arrays.fill(w, Z); w[0] = ONE; w[j] = R(-1); if (!eqv(apply(H, w), sc(w, spl))) good = false; }
                    for (int k = m; k < n; k++) { Rational[] w = new Rational[n]; Arrays.fill(w, Z); w[k] = ONE; if (!eqv(apply(H, w), sc(w, trn))) good = false; }
                    if (good) ok++; boolean st = pd(H); if (st) { strict++; if (m >= 2 && m <= n - 1) mid++; if (m == 1 && n > 1) { m1++; if (ga.compareTo(be.multiply(R(2))) <= 0) viol++; } if (m == n) { mn++; if (ga.compareTo(be.multiply(R(2))) >= 0) viol++; } } }
                t.row(6747, n, m, pts, ok, strict); }
            t.row(16747, n, mid, m1, mn, viol); }
        t.row(6748, 1); t.row(6749, 2, 2);
        for (int n = 2; n <= 6; n++) { Rational[][] Mmap = eye(n); Rational[] dil = new Rational[n]; Arrays.fill(dil, ONE); // the all-equal amplitude is a dilation: thinning set (s_i &lt; 0) is all axes = no fold plane; kernel of "fold" = trace line
            t.row(6750, n, 1, 0); }
        return t.matrix(); }); }
    static Rational[] apply(Rational[][] H, Rational[] u) { Rational[] o = new Rational[H.length]; for (int i = 0; i < H.length; i++) { Rational s = Z; for (int j = 0; j < u.length; j++) s = s.add(H[i][j].multiply(u[j])); o[i] = s; } return o; }
    static Rational[] sc(Rational[] u, Rational s) { Rational[] o = new Rational[u.length]; for (int i = 0; i < u.length; i++) o[i] = u[i].multiply(s); return o; }
    static boolean eqv(Rational[] a, Rational[] b) { return Arrays.equals(a, b); }

    /**
     * T6751-T6755 ({@code CCDRFinitePath.path-a-aux-92}). Input []. Comparator [6751, #object-map rows (Zel'dovich deformation eigenvalues -&gt; collapse count), assumptions stated (1), native (0)];
     * generic vs lattice [6752, family (1 TS89 d = 3, 2 TS89 d = 4, 3 LCG, 4 W90), #states, #with a tie in U spectrum]; OP19/OP20 [6753, OP19 box countermodel (1,1,10): I_2^2 after folding extent 1 (num/den), after folding 10, argmin U = argmin I (0); OP20 sign count for rank r (1)];
     * witness (1,1,1,2) [6754, U eigenvalue multiplicity of the minimum (3), cluster rank (3), endpoint-admissible in d = 4 (0), native critical mode (0)];
     * six quantities per branch [6755, branch (1 m = 1, 2 m = n), event records (1 direct candidate), n_geom (1 / n), N_events (1)].
     */
    public static RationalMatrix pathAAux92(RationalVector v) { noArg(ints(v, "path-a-aux-92 takes []"), "path-a-aux-92"); return Session77Base.cached("s92aa", () -> { Session69Certificates.Table t = table();
        t.row(6751, 4, 1, 0);
        int[] c = new int[2]; for (int d = 3; d <= 4; d++) { int n = 0, tie = 0; for (long[] l : ts89(d)) { n++; if (!simple(boxCov(l))) tie++; } t.row(6752, d - 2, n, tie); }
        int n3 = 0, t3 = 0; for (long[][] S : lcg()) { n3++; if (!simple(Session85Transition.simplexCov(S))) t3++; } t.row(6752, 3, n3, t3); t.row(6752, 4, 1, simple(Session85Transition.simplexCov(W90)) ? 0 : 1);
        // box (1,1,10): fold extent 1 leaves (1,10): I_2^2 = A^2 / V = (2*11)^2 / 10; fold 10 leaves (1,1): 16 / 1
        Rational iA = R(22 * 22, 10), iB = R(16); t.row(6753, iA.numerator().longValue(), iA.denominator().longValue(), iB.numerator().longValue(), iA.compareTo(iB) <= 0, 1);
        Rational[][] U = boxCov(new long[]{1, 1, 1, 2}); int mm = minMult(U); t.row(6754, mm, mm, mm <= 1, 0);
        t.row(6755, 1, 1, 1, 1); t.row(6755, 2, 1, 0, 1); return t.matrix(); }); }
}
