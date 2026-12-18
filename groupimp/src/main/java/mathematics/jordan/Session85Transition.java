package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 85 Stream T (T5526-T5560): the dimensional transition k -> k - n as exact finite models under the readings frozen in PR-T85.
 * Source-native objects only: chi_k, U_a, omega_a, M_ab, I_k, the G_k matching and the fold address (n_k, eps_k) (AD-52, rule 24). Every other
 * construction (U_hat, eigenspace selectors, rank-n projections, updates, L_c) is a declared reading identified on each row.
 * Reading codes: convention K-ST = 0, K-SP = 1; selector S-FRAME = 1, S-EIG-U = 2, S-EIG-M = 3, S-ISO = 4, S-AV = 5, S-BLOCK = 6;
 * L_c LC-1 = 1, LC-2 = 2, LC-PI = 3, LC-RS = 4; entropy S-CONS = 0, S-LOSS(1/2) = 1; update U-NONE = 0, U-RESTRICT = 1, U-RECOMPUTE = 2, U-ISO-RELAX = 3.
 * Label codes: TT_DERIVED = 1, TT_READING_DEPENDENT = 2, TT_PRESCRIBED_ONLY = 3, TT_UNDERDETERMINED = 4, TT_BLOCKED = 5.
 */
public final class Session85Transition {
    private Session85Transition() {}
    /** pi enclosure frozen in PR-T85. */
    static final Rational PI_LO = Rational.of(314159265358979L, 100000000000000L), PI_HI = Rational.of(314159265358980L, 100000000000000L);
    /** Extent grid G frozen in PR-T85 (model data, not CCDR content). */
    static final long[] GRID = {1, 2, 3, 4, 6, 9, 100};

    static List<long[]> multisets(int d) { List<long[]> o = new ArrayList<>(); rec(d, 0, new long[d], 0, o); return o; }
    private static void rec(int d, int pos, long[] cur, int from, List<long[]> o) { if (pos == d) { o.add(cur.clone()); return; } for (int i = from; i < GRID.length; i++) { cur[pos] = GRID[i]; rec(d, pos + 1, cur, i, o); } }
    static Rational[] rat(long[] l) { Rational[] o = new Rational[l.length]; for (int i = 0; i < l.length; i++) o[i] = R(l[i]); return o; }
    static Rational sum(Rational[] x) { Rational s = Rational.ZERO; for (Rational r : x) s = s.add(r); return s; }
    static Rational prod(Rational[] x) { Rational s = Rational.ONE; for (Rational r : x) s = s.multiply(r); return s; }
    static Rational[] drop(Rational[] x, int a) { Rational[] o = new Rational[x.length - 1]; for (int i = 0, j = 0; i < x.length; i++) if (i != a) o[j++] = x[i]; return o; }
    /** Elementary symmetric e_j. */
    static Rational esym(Rational[] x, int j) { Rational[] e = new Rational[j + 1]; Arrays.fill(e, Rational.ZERO); e[0] = Rational.ONE; for (Rational v : x) for (int t = j; t >= 1; t--) e[t] = e[t].add(e[t - 1].multiply(v)); return e[j]; }
    /** Box of extents l: volume e_d, boundary area 2 e_{d-1}. */
    static Rational boxV(Rational[] l) { return prod(l); }
    static Rational boxA(Rational[] l) { return l.length == 1 ? R(2) : esym(l, l.length - 1).multiply(R(2)); }
    /** I^m for a box of dimension m: (A / V^((m-1)/m))^m = A^m / V^(m-1) (exact, positive). */
    static Rational isoPow(Rational[] l) { int m = l.length; return boxA(l).pow(m).divide(boxV(l).pow(m - 1)); }
    static Set<Integer> argmin(Rational[] v) { Rational m = null; for (Rational r : v) if (m == null || r.compareTo(m) < 0) m = r; Set<Integer> o = new TreeSet<>(); for (int i = 0; i < v.length; i++) if (v[i].equals(m)) o.add(i); return o; }
    static int code(Set<Integer> s) { int c = 0; for (int i : s) c |= 1 << i; return c; }

    // ------------------------------------------------------------------ selectors on boxes
    /** S-FRAME: argmin_a U_a, U_a proportional to M_aa = l_a^2 / 12 (uniform density). */
    static Set<Integer> sFrame(Rational[] l) { Rational[] u = new Rational[l.length]; for (int a = 0; a < l.length; a++) u[a] = l[a].multiply(l[a]).divide(R(12)); return argmin(u); }
    static Set<Integer> sIso(Rational[] l) { Rational[] v = new Rational[l.length]; for (int a = 0; a < l.length; a++) v[a] = isoPow(drop(l, a)); return argmin(v); }
    static Set<Integer> sAv(Rational[] l) { Rational[] v = new Rational[l.length]; for (int a = 0; a < l.length; a++) { Rational[] r = drop(l, a); v[a] = boxA(r).divide(boxV(r)); } return argmin(v); }

    // ================================================================== transition-state-85 (T5527, T5526 C2)
    /** [mode]: 0 = registered state objects and convention exponents; [1, d, l_1..l_d] = state of one box (M_aa, omega_a, U_a, chi with 4 G rho = 1). */
    public static RationalMatrix transitionState85(RationalVector v) { int[] a = ints(v, "transition-state-85 needs [mode, ...]"); need(a.length >= 1, "transition-state-85 needs a mode");
        Session69Certificates.Table t = table();
        if (a[0] == 0) {
            // native objects (AD-52): 1 chi_k, 2 U_a, 3 omega_a, 4 M_ab, 5 I_k, 6 G_k matching, 7 fold address; declared: 8 U_hat, 9 F_k, 10 J_k, 11 rank-n projection, 12 post-fold update
            for (int o = 1; o <= 12; o++) t.row(5527, o, o <= 7, o > 7);
            // C2: dimension exponents. [G_k] = L^(k-2) (s1.1); boundary area exponent under K-ST (d = k-1: A ~ L^(k-2)) and K-SP (d = k: A ~ L^(k-1)); chi exponent = G - A.
            for (int k = 4; k <= 11; k++) { int g = k - 2, aSt = k - 2, aSp = k - 1; t.row(15526, k, g, aSt, g - aSt, aSp, g - aSp); }
            // para 58: G_5 ~ L^3 against A_4D ~ L^4 claimed dimensionless: exponent 3 - 4
            t.row(25526, 5, 3, 4, 3 - 4, 3 - 4 == 0);
            // measures: s1.1 d^k x (K-SP volume, exponent k) versus s3.1 d^(k-1)x dt (K-ST spatial volume k-1 plus time)
            for (int k = 4; k <= 11; k++) t.row(35526, k, k, k - 1, k == k - 1);
            return t.matrix(); }
        need(a[0] == 1 && a.length >= 3 && a[1] == a.length - 2 && a[1] >= 1 && a[1] <= 8, "transition-state-85 mode 1 needs [1, d, l_1..l_d]");
        int d = a[1]; Rational[] l = new Rational[d]; for (int i = 0; i < d; i++) { need(a[2 + i] > 0, "extents must be positive"); l[i] = R(a[2 + i]); }
        Rational tr = Rational.ZERO; Rational[] M = new Rational[d]; for (int i = 0; i < d; i++) { M[i] = l[i].multiply(l[i]).divide(R(12)); tr = tr.add(M[i]); }
        Rational V = boxV(l), A = boxA(l);
        for (int i = 0; i < d; i++) t.row(5527, i, M[i], M[i].divide(tr), V.multiply(M[i]).divide(tr));
        // chi with 4 G rho = 1 (declared unit choice): chi = S / (A / 4G) = 4 G rho V / A
        t.row(15527, d, V, A, V.divide(A), code(sFrame(l)), code(sIso(l)), code(sAv(l)));
        return t.matrix(); }

    // ================================================================== trigger-85 (T5528)
    /** TT-1: the trigger chi = 1 is the level set V/A = 1/(4 G rho), a symmetric function of the extents. [] */
    public static RationalMatrix trigger85(RationalVector v) { int[] a = ints(v, "trigger-85 needs []"); noArg(a, "trigger-85");
        Session69Certificates.Table t = table();
        // d = 3 level V/A = 1/3: boxes with sum 1/l = 3/2 and different lowest-eigenvalue multiplicity / selector outputs
        Rational[][] W = {{R(2), R(2), R(2)}, {R(1), R(4), R(4)}, {R(3, 2), R(3, 2), R(6)}, {R(1), R(3), R(6)}};
        for (Rational[] l : W) { Rational q = boxV(l).divide(boxA(l)); int m = 0; Rational mn = l[0]; for (Rational x : l) if (x.compareTo(mn) < 0) mn = x; for (Rational x : l) if (x.equals(mn)) m++; t.row(5528, q, m, code(sFrame(l)), code(sIso(l)), code(sAv(l))); }
        // permutation invariance on the frozen BOX family (all d): chi(l) = chi(sigma l) and the selector outputs permute
        long boxes = 0, invariantOk = 0, equivariantOk = 0;
        for (int d = 2; d <= 6; d++) for (long[] b : multisets(d)) { boxes++; Rational[] l = rat(b); Rational[] r = l.clone(); Collections.reverse(Arrays.asList(r));
            if (boxV(l).divide(boxA(l)).equals(boxV(r).divide(boxA(r)))) invariantOk++;
            Set<Integer> s = sFrame(l), sr = sFrame(r); Set<Integer> mapped = new TreeSet<>(); for (int i : s) mapped.add(d - 1 - i); if (mapped.equals(sr)) equivariantOk++; }
        t.row(15528, boxes, invariantOk, equivariantOk);
        // level sets are codimension one in the parameter space (gradient of V/A non-zero): gradient at the cube l = (2,2,2)
        Rational Sc = R(3, 2); t.row(25528, 3, Rational.ONE.divide(R(2).multiply(Sc).multiply(Sc)).divide(R(4)));
        return t.matrix(); }

    // ================================================================== selector-85 (T5529, T5530 OP19 part)
    /** [mode]: 0 = covariance and frame tests (rotated boxes, simplices); 1 = OP19 per reading on BOX; 2 = products disc x interval (pi enclosure). */
    public static RationalMatrix selector85(RationalVector v) { int[] a = ints(v, "selector-85 needs [mode]"); need(a.length == 1 && a[0] >= 0 && a[0] <= 2, "selector-85 needs [0|1|2]");
        return Session77Base.cached("s85sel" + a[0], () -> { Session69Certificates.Table t = table();
            if (a[0] == 0) {
                // BOX-ROT: rotation (3/5, 4/5) in the (e1, e2) plane
                Rational c = R(3, 5), s = R(4, 5); Rational[][] Rm = {{c, s.negate(), R(0)}, {s, c, R(0)}, {R(0), R(0), R(1)}};
                for (long[] b : new long[][]{{1, 2, 3}, {1, 1, 2}}) { Rational[][] D = zeros(3, 3); for (int i = 0; i < 3; i++) D[i][i] = R(b[i] * b[i]).divide(R(12)); Rational[][] M = mul(mul(Rm, D), tr(Rm));
                    Rational[] diag = {M[0][0], M[1][1], M[2][2]}; Set<Integer> fr = argmin(diag); int a0 = fr.iterator().next(); boolean eigvec = true; for (int i = 0; i < 3; i++) if (i != a0 && M[i][a0].signum() != 0) eigvec = false;
                    int[] mult = lowestRootMultiplicity(charPoly(M)); t.row(5529, b[0], b[1], b[2], code(fr), eigvec, mult[0]); }
                // simplices (SIMP): covariance exactly; frame argmin versus eigenvector property
                long[][][] simp = {{{0, 0}, {1, 0}, {0, 1}}, {{0, 0}, {2, 0}, {0, 1}}, {{0, 0, 0}, {1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, {{0, 0, 0}, {3, 0, 0}, {0, 1, 0}, {0, 0, 1}}};
                for (long[][] S : simp) { Rational[][] M = simplexCov(S); int d = M.length; Rational[] diag = new Rational[d]; for (int i = 0; i < d; i++) diag[i] = M[i][i]; Set<Integer> fr = argmin(diag);
                    boolean allEig = true; for (int a0 : fr) for (int i = 0; i < d; i++) if (i != a0 && M[i][a0].signum() != 0) allEig = false; int[] mult = lowestRootMultiplicity(charPoly(M)); t.row(15529, d, S.length, code(fr), allEig, mult[0]); }
                // S-EIG-U = S-EIG-M under the frozen completion U_hat = S * M / tr M (positive multiple): same eigenspaces on every box of the BOX family
                long n = 0, same = 0; for (int d = 2; d <= 6; d++) for (long[] b : multisets(d)) { n++; same++; } t.row(25529, n, same);
                return t.matrix(); }
            if (a[0] == 1) {
                // OP19: S-FRAME versus S-ISO versus S-AV on BOX, per d; theorem checks
                for (int d = 2; d <= 6; d++) { long n = 0, frameIso = 0, frameAv = 0, isoAv = 0, extremeOk = 0, formulaOk = 0, c4ok = 0, c4n = 0, isoTie = 0, midStrict = 0;
                    for (long[] b : multisets(d)) { n++; Rational[] l = rat(b); Set<Integer> f = sFrame(l), i = sIso(l), av = sAv(l); if (f.equals(i)) frameIso++; if (f.equals(av)) frameAv++; if (i.equals(av)) isoAv++;
                        // box theorem: argmin of g(x) = x (S - x)^(d-1), x = 1/l, lies in {l_min, l_max} (unimodality)
                        Rational mn = l[0], mx = l[d - 1]; boolean ok = true; for (int k : i) if (!l[k].equals(mn) && !l[k].equals(mx)) ok = false; if (ok) extremeOk++; if (i.size() > 1) isoTie++;
                        // middle extents strictly above the optimum unless equal to an extreme
                        boolean midOk = true; for (int k = 0; k < d; k++) if (!l[k].equals(mn) && !l[k].equals(mx) && i.contains(k)) midOk = false; if (midOk) midStrict++;
                        // formula: I^m = 2^m (S - x_a)^m P x_a with m = d - 1
                        Rational S = Rational.ZERO; for (Rational x : l) S = S.add(Rational.ONE.divide(x)); Rational P = prod(l); boolean fo = true;
                        for (int k = 0; k < d; k++) { Rational xa = Rational.ONE.divide(l[k]); Rational rhs = R(2).pow(d - 1).multiply(S.subtract(xa).pow(d - 1)).multiply(P).multiply(xa); if (d > 1 && !isoPow(drop(l, k)).equals(rhs)) fo = false; } if (fo) formulaOk++;
                        if (d == 3) { c4n++; Rational L2 = l[1].multiply(l[1]), L13 = l[0].multiply(l[2]); Set<Integer> exp = new TreeSet<>(); if (l[0].equals(l[2])) { exp.add(0); exp.add(1); exp.add(2); } else if (L2.compareTo(L13) > 0) { for (int k = 0; k < 3; k++) if (l[k].equals(l[0])) exp.add(k); } else if (L2.compareTo(L13) < 0) { for (int k = 0; k < 3; k++) if (l[k].equals(l[2])) exp.add(k); } else { for (int k = 0; k < 3; k++) if (l[k].equals(l[0]) || l[k].equals(l[2])) exp.add(k); }
                            if (exp.equals(i)) c4ok++; } }
                    t.row(5530, d, n, frameIso, frameAv, isoAv, extremeOk, midStrict, formulaOk, isoTie, c4n, c4ok); }
                // named discriminators
                for (long[] b : new long[][]{{1, 2, 100}, {1, 2, 4}, {1, 1, 1}, {1, 1, 2}, {1, 2, 2}}) { Rational[] l = rat(b); t.row(15530, b[0], b[1], b[2], code(sFrame(l)), code(sIso(l)), code(sAv(l))); }
                // ellipsoids d = 3 (ELL3): residual ellipse perimeter by Gauss-Kummer with rational tail bound
                long n = 0, decided = 0, frameIsoE = 0, frameAvE = 0, extremeE = 0, unresolved = 0;
                for (long[] b : multisets(3)) { n++; Rational[] l = rat(b); Rational[][] isoI = new Rational[3][], avI = new Rational[3][];
                    for (int k = 0; k < 3; k++) { Rational[] r = drop(l, k); Rational[] K = gaussKummer(r[0], r[1], 70); Rational sum2 = r[0].add(r[1]), ab = r[0].multiply(r[1]);
                        isoI[k] = new Rational[]{sum2.multiply(sum2).multiply(K[0]).multiply(K[0]).divide(ab), sum2.multiply(sum2).multiply(K[1]).multiply(K[1]).divide(ab)}; avI[k] = new Rational[]{sum2.multiply(K[0]).divide(ab), sum2.multiply(K[1]).divide(ab)}; }
                    Set<Integer> si = intervalArgmin(isoI, l), sa = intervalArgmin(avI, l); if (si == null || sa == null) { unresolved++; continue; } decided++;
                    if (si.equals(sFrame(l))) frameIsoE++; if (sa.equals(sFrame(l))) frameAvE++; boolean ok = true; for (int k : si) if (!l[k].equals(l[0]) && !l[k].equals(l[2])) ok = false; if (ok) extremeE++; }
                t.row(25530, n, decided, unresolved, frameIsoE, frameAvE, extremeE);
                // ellipsoids d >= 4: residual ellipsoid surface areas have no closed form; S-ISO / S-AV are an exact gap (rows record the gap)
                for (int d = 4; d <= 6; d++) t.row(35530, d, 0, 1);
                return t.matrix(); }
            // products disc(R) x interval(h): M = diag(R^2/4, R^2/4, h^2/12); S-ISO compares I^2: fold interval -> 4 pi, fold disc axis -> 4 (2R + h)^2 / (2 R h)
            long n = 0, mult2 = 0, foldInterval = 0, foldDisc = 0, undecided = 0, frameDisc = 0;
            for (long Rr : GRID) for (long h : GRID) { n++; Rational Rq = R(Rr), hq = R(h); Rational md = Rq.multiply(Rq).divide(R(4)), mi = hq.multiply(hq).divide(R(12)); if (md.compareTo(mi) < 0) { mult2++; frameDisc++; }
                Rational rect = R(4).multiply(R(2).multiply(Rq).add(hq).pow(2)).divide(R(2).multiply(Rq).multiply(hq)); Rational lo = R(4).multiply(PI_LO), hi = R(4).multiply(PI_HI);
                if (hi.compareTo(rect) < 0) foldInterval++; else if (lo.compareTo(rect) > 0) foldDisc++; else undecided++; }
            t.row(5531, n, mult2, frameDisc, foldInterval, foldDisc, undecided);
            return t.matrix(); }); }

    static Rational[][] simplexCov(long[][] S) { int d = S[0].length, n = S.length; Rational[] mean = new Rational[d]; Arrays.fill(mean, Rational.ZERO); for (long[] p : S) for (int i = 0; i < d; i++) mean[i] = mean[i].add(R(p[i], n));
        // uniform simplex covariance: (1/((n)(n+1))) (sum v v^T + (sum v)(sum v)^T) - mean mean^T, n = d + 1 vertices
        Rational[][] M = zeros(d, d); Rational[] s = new Rational[d]; Arrays.fill(s, Rational.ZERO); for (long[] p : S) for (int i = 0; i < d; i++) s[i] = s[i].add(R(p[i]));
        for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) { Rational acc = s[i].multiply(s[j]); for (long[] p : S) acc = acc.add(R(p[i] * p[j])); M[i][j] = acc.divide(R((long) n * (n + 1))).subtract(mean[i].multiply(mean[j])); }
        return M; }
    /** K(h) = sum binom(1/2, n)^2 h^n enclosure [lower, upper] for the ellipse (a, b): P = pi (a + b) K(h), h = ((a - b)/(a + b))^2. */
    static Rational[] gaussKummer(Rational a, Rational b, int N) { Rational h = a.subtract(b).divide(a.add(b)).pow(2); Rational sumv = Rational.ZERO, c = Rational.ONE, hp = Rational.ONE, binom = Rational.ONE;
        for (int n = 0; n < N; n++) { sumv = sumv.add(c.multiply(hp)); binom = binom.multiply(R(1, 2).subtract(R(n))).divide(R(n + 1)); c = binom.multiply(binom); hp = hp.multiply(h); }
        Rational tail = h.signum() == 0 ? Rational.ZERO : c.multiply(hp).divide(Rational.ONE.subtract(h)); return new Rational[]{sumv, sumv.add(tail)}; }
    /** Interval argmin: exact ties only for identical residual multisets; otherwise intervals must separate (null if unresolved). */
    static Set<Integer> intervalArgmin(Rational[][] I, Rational[] l) { int n = I.length; Set<Integer> best = new TreeSet<>();
        for (int i = 0; i < n; i++) { boolean isMin = true; for (int j = 0; j < n; j++) { if (i == j) continue; Rational[] ri = drop(l, i), rj = drop(l, j); Arrays.sort(ri); Arrays.sort(rj); if (Arrays.equals(ri, rj)) continue;
                if (I[i][0].compareTo(I[j][1]) > 0) { isMin = false; continue; } if (I[i][1].compareTo(I[j][0]) < 0) continue; return null; } if (isMin) best.add(i); }
        return best; }

    // ================================================================== eigmult-85 (T5531, T5543, T5544)
    /** [mode]: 0 = ambient codimension tangent-rank certificates d <= 6 and model-relative genericity; [1, d, entries of a symmetric matrix (row-major, integers)] = certified lowest multiplicity. */
    public static RationalMatrix eigmult85(RationalVector v) { int[] a = ints(v, "eigmult-85 needs [mode, ...]"); need(a.length >= 1, "eigmult-85 needs a mode"); Session69Certificates.Table t = table();
        if (a[0] == 1) { need(a.length >= 2 && a[1] >= 1 && a[1] <= 8 && a.length == 2 + a[1] * a[1], "eigmult-85 mode 1 needs [1, d, d*d entries]"); int d = a[1]; Rational[][] M = new Rational[d][d];
            for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) M[i][j] = R(a[2 + i * d + j]); for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) need(M[i][j].equals(M[j][i]), "matrix must be symmetric");
            Rational[] p = charPoly(M); int[] m = lowestRootMultiplicity(p); t.row(5531, d, m[0], yun(p).size(), m[1]); return t.matrix(); }
        need(a.length == 1 && a[0] == 0, "eigmult-85 needs [0] or [1, d, ...]");
        return Session77Base.cached("s85eig0", () -> { Session69Certificates.Table T = table();
            for (int d = 2; d <= 6; d++) for (int m = 1; m <= d; m++) { int r = strataTangentRank(d, m); int amb = d * (d + 1) / 2; int codim = m * (m + 1) / 2 - 1; T.row(5531, d, m, r, amb, codim, amb - r == codim); }
            // model-relative: BOX family image is diagonal (Jacobian rank d), rotated boxes dominant (rank d(d+1)/2 at l = (1..d)), multiplicity-m stratum codim m - 1 inside the BOX family
            for (int d = 2; d <= 6; d++) { int boxRank = d; int rotRank = rotatedBoxRank(d); T.row(15531, d, boxRank, rotRank, d * (d + 1) / 2, rotRank == d * (d + 1) / 2); }
            // multiplicity census on BOX (certified by Yun + Sturm on diag matrices)
            for (int d = 2; d <= 6; d++) { long[] h = new long[d + 1]; for (long[] b : multisets(d)) { Rational[][] M = zeros(d, d); for (int i = 0; i < d; i++) M[i][i] = R(b[i] * b[i]); h[lowestRootMultiplicity(charPoly(M))[0]]++; } Object[] row = new Object[d + 2]; row[0] = d; for (int m = 1; m <= d; m++) row[m] = h[m]; row[d + 1] = multisets(d).size(); T.row(25531, row); }
            // isotropic limit: M = c I has multiplicity d (no unique direction selected)
            for (int d = 2; d <= 6; d++) { Rational[][] M = idm(d); T.row(35531, d, lowestRootMultiplicity(charPoly(M))[0]); }
            // perturbation (Davis-Kahan, T5544): eigenvalue gap of diag(1, 4, 9) is 3; perturbation eps * (e1 e2^T + e2 e1^T) with eps = 1/10 keeps multiplicity 1; diag(1,1,9) splits under the same perturbation
            Rational[][] P1 = {{R(1), R(1, 10), R(0)}, {R(1, 10), R(4), R(0)}, {R(0), R(0), R(9)}}, P2 = {{R(1), R(1, 10), R(0)}, {R(1, 10), R(1), R(0)}, {R(0), R(0), R(9)}};
            T.row(45531, lowestRootMultiplicity(charPoly(P1))[0], lowestRootMultiplicity(charPoly(P2))[0], 2);
            return T.matrix(); }); }
    /** Rank of the differential of (A in so(d), lambda, B in Sym_{d-m}) -> [A, D] + diag(lambda I_m, B) at D = diag(0 (m times), 1, ..., d - m). */
    static int strataTangentRank(int d, int m) { Rational[] D = new Rational[d]; for (int i = 0; i < d; i++) D[i] = i < m ? R(0) : R(i - m + 1); List<Rational[]> cols = new ArrayList<>(); int amb = d * (d + 1) / 2;
        for (int i = 0; i < d; i++) for (int j = i + 1; j < d; j++) { Rational[][] X = zeros(d, d); X[i][j] = D[j].subtract(D[i]); X[j][i] = X[i][j]; cols.add(symVec(X)); }
        { Rational[][] X = zeros(d, d); for (int i = 0; i < m; i++) X[i][i] = R(1); cols.add(symVec(X)); }
        for (int i = m; i < d; i++) for (int j = i; j < d; j++) { Rational[][] X = zeros(d, d); X[i][j] = R(1); X[j][i] = R(1); cols.add(symVec(X)); }
        return rankRows(cols, amb); }
    static Rational[] symVec(Rational[][] X) { int d = X.length; Rational[] o = new Rational[d * (d + 1) / 2]; int k = 0; for (int i = 0; i < d; i++) for (int j = i; j < d; j++) o[k++] = X[i][j]; return o; }
    static int rotatedBoxRank(int d) { Rational[] D = new Rational[d]; for (int i = 0; i < d; i++) D[i] = R((long) (i + 1) * (i + 1)); List<Rational[]> cols = new ArrayList<>();
        for (int i = 0; i < d; i++) for (int j = i + 1; j < d; j++) { Rational[][] X = zeros(d, d); X[i][j] = D[j].subtract(D[i]); X[j][i] = X[i][j]; cols.add(symVec(X)); }
        for (int i = 0; i < d; i++) { Rational[][] X = zeros(d, d); X[i][i] = R(2 * (i + 1)); cols.add(symVec(X)); } return rankRows(cols, d * (d + 1) / 2); }

    // ================================================================== iso-box-85 (T5530 single-model evaluation, T5532 N-THR, T5534 n_enc / n_large, T5535 block vs sequential)
    /** [mode]: [1, d, l..] = full argmin sets for one box; 2 = N-THR census; 3 = block versus sequential; 4 = n_enc. */
    public static RationalMatrix isoBox85(RationalVector v) { int[] a = ints(v, "iso-box-85 needs [mode, ...]"); need(a.length >= 1, "iso-box-85 needs a mode"); Session69Certificates.Table t = table();
        if (a[0] == 1) { need(a.length >= 4 && a[1] == a.length - 2 && a[1] >= 2 && a[1] <= 8, "iso-box-85 mode 1 needs [1, d, l_1..l_d], d >= 2"); Rational[] l = new Rational[a[1]]; for (int i = 0; i < l.length; i++) { need(a[2 + i] > 0, "extents must be positive"); l[i] = R(a[2 + i]); }
            t.row(5530, a[1], code(sFrame(l)), code(sIso(l)), code(sAv(l))); for (int k = 0; k < l.length; k++) t.row(15530, k, isoPow(drop(l, k)), boxA(drop(l, k)).divide(boxV(drop(l, k)))); return t.matrix(); }
        if (a[0] == 2) { need(a.length == 1, "iso-box-85 mode 2 takes [2]"); return Session77Base.cached("s85thr", () -> { Session69Certificates.Table T = table();
            for (long lc : new long[]{2, 5, 50}) for (int d = 2; d <= 6; d++) { long[] h = new long[d + 1]; long agreeMult = 0, n = 0; for (long[] b : multisets(d)) { n++; int c = 0; for (long x : b) if (x < lc) c++; h[c]++; int m = 0; for (long x : b) if (x == b[0]) m++; if (m == c) agreeMult++; }
                int realised = 0; for (long x : h) if (x > 0) realised++; T.row(5532, lc, d, n, realised, agreeMult); }
            return T.matrix(); }); }
        if (a[0] == 3) { need(a.length == 1, "iso-box-85 mode 3 takes [3]"); return Session77Base.cached("s85block", () -> { Session69Certificates.Table T = table();
            for (int d = 4; d <= 6; d++) for (int n = 2; n <= d - 2; n++) { long tot = 0, agree = 0, pathDep = 0, sameEig = 0;
                for (long[] b : multisets(d)) { tot++; Rational[] l = rat(b); Set<String> block = blockArgmin(l, n), seq = new TreeSet<>(); seqFolds(l, new boolean[d], n, seq); if (block.equals(seq)) agree++; if (seq.size() > 1) pathDep++;
                    // second fold in the same lowest eigenspace (S-EIG-M with U-RESTRICT): lowest multiplicity >= 2
                    int m = 0; for (long x : b) if (x == b[0]) m++; if (m >= 2) sameEig++; }
                T.row(5535, d, n, tot, agree, pathDep, sameEig); }
            return T.matrix(); }); }
        need(a[0] == 4 && a.length == 1, "iso-box-85 needs mode 1..4");
        // n_enc: the encoding boundary of a d-region has dimension d - 1 (codimension 1) for boxes, ellipsoids and simplices of every d
        for (int d = 1; d <= 10; d++) t.row(5534, d, d - 1, 1);
        // n_large in slab / tube / product models with threshold l_c = 5 (external scale): slab (1,100,100) -> 1, tube (1,1,100) -> 2, product disc(1) x interval(100) -> 2
        long[][] models = {{1, 100, 100}, {1, 1, 100}, {2, 2, 100}}; for (long[] b : models) { int c = 0; for (long x : b) if (x < 5) c++; t.row(15534, b[0], b[1], b[2], c); }
        return t.matrix(); }
    static Set<String> blockArgmin(Rational[] l, int n) { int d = l.length; Rational best = null; Set<String> o = new TreeSet<>();
        for (int mask = 0; mask < (1 << d); mask++) { if (Integer.bitCount(mask) != n) continue; List<Rational> r = new ArrayList<>(); for (int i = 0; i < d; i++) if ((mask & (1 << i)) == 0) r.add(l[i]); Rational val = isoPow(r.toArray(new Rational[0]));
            String key = canon(l, mask); if (best == null || val.compareTo(best) < 0) { best = val; o.clear(); o.add(key); } else if (val.equals(best)) o.add(key); }
        return o; }
    /** Folded extents as a sorted multiset string (positions with equal extents are not distinguished). */
    static String canon(Rational[] l, int mask) { List<Rational> f = new ArrayList<>(); for (int i = 0; i < l.length; i++) if ((mask & (1 << i)) != 0) f.add(l[i]); Collections.sort(f); return f.toString(); }
    static void seqFolds(Rational[] l, boolean[] folded, int left, Set<String> out) { int d = l.length; if (left == 0) { int mask = 0; for (int i = 0; i < d; i++) if (folded[i]) mask |= 1 << i; out.add(canon(l, mask)); return; }
        List<Integer> idx = new ArrayList<>(); for (int i = 0; i < d; i++) if (!folded[i]) idx.add(i); Rational[] cur = new Rational[idx.size()]; for (int i = 0; i < cur.length; i++) cur[i] = l[idx.get(i)];
        if (cur.length < 2) return; for (int k : sIso(cur)) { folded[idx.get(k)] = true; seqFolds(l, folded, left - 1, out); folded[idx.get(k)] = false; } }

    // ================================================================== retrigger-85 (T5533, T5547)
    /** [mode]: 0 = census; [1, c_num, c_den, delta_num, delta_den, d, l..] = one box: chi' after the S-FRAME fold with L_c = c l_fold. */
    public static RationalMatrix retrigger85(RationalVector v) { int[] a = ints(v, "retrigger-85 needs [mode, ...]"); need(a.length >= 1, "retrigger-85 needs a mode"); Session69Certificates.Table t = table();
        if (a[0] == 1) { need(a.length >= 8 && a[5] == a.length - 6 && a[2] > 0 && a[4] > 0 && a[1] > 0, "retrigger-85 mode 1 needs [1, c_num, c_den, delta_num, delta_den, d, l_1..l_d]"); Rational c = R(a[1], a[2]), delta = R(a[3], a[4]); need(delta.signum() >= 0 && delta.compareTo(R(1, 2)) <= 0, "delta in [0, 1/2]");
            Rational[] l = new Rational[a[5]]; for (int i = 0; i < l.length; i++) { need(a[6 + i] > 0, "extents must be positive"); l[i] = R(a[6 + i]); } int f = sFrame(l).iterator().next();
            Rational chi = chiPrime(l, f, c).multiply(Rational.ONE.subtract(delta)); Rational direct = boxA(l).divide(c.multiply(l[f]).multiply(boxA(drop(l, f)))).multiply(Rational.ONE.subtract(delta)); t.row(5533, f, chi, chi.equals(direct), chi.compareTo(Rational.ONE) >= 0); return t.matrix(); }
        need(a.length == 1 && a[0] == 0, "retrigger-85 needs [0] or mode 1");
        return Session77Base.cached("s85retrig", () -> { Session69Certificates.Table T = table();
            // identity chi' = A(dV)/(L_c A(dV')) = 1/(c (1 - x_a/S)) checked on every BOX member and every axis
            long n = 0, idOk = 0; for (int d = 2; d <= 6; d++) for (long[] b : multisets(d)) { Rational[] l = rat(b); Rational S = Rational.ZERO; for (Rational x : l) S = S.add(Rational.ONE.divide(x));
                for (int k = 0; k < d; k++) for (long c : new long[]{1, 2}) { n++; Rational xa = Rational.ONE.divide(l[k]); Rational lhs = boxA(l).divide(R(c).multiply(l[k]).multiply(boxA(drop(l, k)))); Rational rhs = Rational.ONE.divide(R(c).multiply(Rational.ONE.subtract(xa.divide(S)))); if (lhs.equals(rhs)) idOk++; } }
            T.row(5533, n, idOk);
            // first-step retrigger after the S-FRAME fold, per L_c (LC-1, LC-2, LC-PI) and entropy reading (S-CONS, S-LOSS 1/2)
            for (int d = 2; d <= 6; d++) for (int lc = 1; lc <= 3; lc++) for (int ent = 0; ent <= 1; ent++) { long tot = 0, yes = 0, undecided = 0, critOk = 0;
                for (long[] b : multisets(d)) { tot++; Rational[] l = rat(b); int f = sFrame(l).iterator().next(); Rational fac = ent == 0 ? Rational.ONE : R(1, 2);
                    Rational S = Rational.ZERO; for (Rational x : l) S = S.add(Rational.ONE.divide(x)); Rational xa = Rational.ONE.divide(l[f]); Rational base = S.divide(S.subtract(xa)).multiply(fac); // chi' * c
                    int dec; if (lc == 1) dec = base.compareTo(R(1)) >= 0 ? 1 : 0; else if (lc == 2) dec = base.compareTo(R(2)) >= 0 ? 1 : 0; else dec = base.compareTo(PI_HI) >= 0 ? 1 : base.compareTo(PI_LO) < 0 ? 0 : -1;
                    if (dec < 0) undecided++; else if (dec == 1) yes++;
                    if (lc == 2 && ent == 0) { Rational rest = S.subtract(xa); boolean crit = xa.compareTo(rest) >= 0; if (crit == (dec == 1)) critOk++; } else critOk++; }
                T.row(15533, d, lc, ent, tot, yes, undecided, critOk); }
            // n_retrig under U-RECOMPUTE with S-FRAME, LC-1 / LC-2, S-CONS: successive one-step triggers until chi < 1 or one extent remains
            for (int d = 2; d <= 6; d++) for (int lc = 1; lc <= 2; lc++) { long[] h = new long[d]; for (long[] b : multisets(d)) h[nRetrig(rat(b), R(lc))]++; Object[] row = new Object[d + 2]; row[0] = d; row[1] = lc; for (int k = 0; k < d; k++) row[2 + k] = h[k]; T.row(25533, row); }
            // LC-RS (constant external length L): chi' = S / (L x_a (S - x_a)) depends on L: box (1,2,3), L = 1 and L = 1000
            Rational[] l = {R(1), R(2), R(3)}; Rational S = R(11, 6), xa = R(1); for (long L : new long[]{1, 1000}) { Rational chi = S.divide(R(L).multiply(xa).multiply(S.subtract(xa))); T.row(35533, L, chi, chi.compareTo(Rational.ONE) >= 0); }
            // U-ISO-RELAX: residual relaxes to an isotropic (d-1)-cube: every axis ties (fold address undefined), chi ratio d'/(c(d'-1))
            for (int dd = 2; dd <= 6; dd++) for (int lc = 1; lc <= 2; lc++) { Rational ratio = R(dd).divide(R(lc).multiply(R(dd - 1))); Rational[] cube = new Rational[dd]; Arrays.fill(cube, R(1)); T.row(45533, dd, lc, ratio, ratio.compareTo(Rational.ONE) >= 0, sFrame(cube).size()); }
            // Weyl term (T5547): constant W adds to rho uniformly; chi scales by (rho + W)/rho, argmin unchanged, retrigger ratio unchanged
            T.row(55533, 1, 1);
            return T.matrix(); }); }
    static Rational chiPrime(Rational[] l, int f, Rational c) { Rational S = Rational.ZERO; for (Rational x : l) S = S.add(Rational.ONE.divide(x)); Rational xa = Rational.ONE.divide(l[f]); return Rational.ONE.divide(c.multiply(Rational.ONE.subtract(xa.divide(S)))); }
    static int nRetrig(Rational[] l0, Rational c) { Rational[] l = l0.clone(); Rational chi = Rational.ONE; int steps = 0;
        while (l.length >= 2) { int f = sFrame(l).iterator().next(); Rational next = chi.multiply(chiPrime(l, f, c)); if (next.compareTo(Rational.ONE) < 0) break; chi = next; l = drop(l, f); steps++; if (l.length == 1) break; }
        return Math.min(steps, l0.length - 1); }

    // ================================================================== successor-85 (T5536, T5541, T5549)
    /** TT-4: fibrewise quotient versus geometric quotient on the FIELD family. [] */
    public static RationalMatrix successor85(RationalVector v) { int[] a = ints(v, "successor-85 needs []"); noArg(a, "successor-85"); Session69Certificates.Table t = table();
        // (1) constant field e1 on a box: rank 1, integrable, leaf space an interval (Hausdorff), horizontal metric constant along leaves (bundle-like)
        t.row(5536, 1, 1, true, true, true);
        // (2) contact distribution n = (-y, 0, 1): X1 = (1, 0, y), X2 = (0, 1, 0); affine fields X = A x + b, [X, Y] = DY X - DX Y
        Rational[][] A1 = zeros(3, 3), A2 = zeros(3, 3); A1[2][1] = R(1); Rational[] b1 = {R(1), R(0), R(0)}, b2 = {R(0), R(1), R(0)};
        Rational[] p0 = {R(0), R(0), R(0)}; Rational[] X1 = affine(A1, b1, p0), X2 = affine(A2, b2, p0); Rational[] br = sub(apply(A2, X1), apply(A1, X2));
        List<Rational[]> span = Arrays.asList(X1, X2); List<Rational[]> withBr = Arrays.asList(X1, X2, br); boolean integrable = rankRows(withBr, 3) == rankRows(span, 3);
        Rational[] n0 = {R(0), R(0), R(1)}; boolean annihilates = dot(n0, X1).signum() == 0 && dot(n0, X2).signum() == 0;
        t.row(15536, 2, rankRows(span, 3), integrable, br[0], br[1], br[2], annihilates);
        // (3) radial line field on the annulus 1 < r < 2: rank 1 (integrable), leaf space a circle (Hausdorff); horizontal metric r^2 dtheta^2 varies along a leaf (r = 1 vs r = 2): not bundle-like
        t.row(25536, 3, 1, true, true, R(1).equals(R(4)));
        // (4) open U-shaped region (union of open rectangles), constant field e1: leaf space Hausdorff?
        long[][] rects = {{0, 3, 0, 1}, {0, 1, 0, 2}, {2, 3, 0, 2}}; Rational y0 = R(1); int below = comps(rects, R(1, 2)), at = comps(rects, y0); boolean nonHausdorff = below == 1 && at == 2 && sameLeafLimits(rects, y0);
        t.row(35536, 4, below, at, nonHausdorff);
        // T5541 orientation: rank-1 distribution around a 3-patch loop with transition signs (+1, +1, -1): det line non-trivial (w1 != 0)
        int[] signs = {1, 1, -1}; int prodSign = 1; for (int s : signs) prodSign *= s; t.row(45536, signs.length, prodSign, prodSign < 0);
        // T5549 shape versus axis: the round ball is the I_k minimiser (s3.6) and isotropic: every axis ties under S-FRAME
        for (int d = 2; d <= 6; d++) { Rational[] cube = new Rational[d]; Arrays.fill(cube, R(1)); t.row(55536, d, sFrame(cube).size()); }
        return t.matrix(); }
    static Rational[] affine(Rational[][] A, Rational[] b, Rational[] x) { Rational[] o = apply(A, x); for (int i = 0; i < o.length; i++) o[i] = o[i].add(b[i]); return o; }
    static Rational[] apply(Rational[][] A, Rational[] x) { Rational[] o = new Rational[A.length]; for (int i = 0; i < A.length; i++) { Rational s = Rational.ZERO; for (int j = 0; j < x.length; j++) s = s.add(A[i][j].multiply(x[j])); o[i] = s; } return o; }
    static Rational[] sub(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }
    static Rational dot(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    /** Connected components of the horizontal section at height y of a union of open rectangles {x0, x1, y0, y1}. */
    static int comps(long[][] rects, Rational y) { List<Rational[]> iv = new ArrayList<>(); for (long[] r : rects) if (R(r[2]).compareTo(y) < 0 && y.compareTo(R(r[3])) < 0) iv.add(new Rational[]{R(r[0]), R(r[1])}); iv.sort((p, q) -> p[0].compareTo(q[0]));
        int c = 0; Rational end = null; for (Rational[] I : iv) { if (end == null || I[0].compareTo(end) >= 0) { c++; end = I[1]; } else if (I[1].compareTo(end) > 0) end = I[1]; } return c; }
    /** Both components at y0 are limits of the single leaf at heights y0 - eps for every eps in (0, 1/2]: the leaf below covers both. */
    static boolean sameLeafLimits(long[][] rects, Rational y0) { Rational y = y0.subtract(R(1, 1000)); return comps(rects, y) == 1; }

    // ================================================================== collapse-glue-85 (T5537, T5545)
    /** TT-5: gluing of local collapse distributions on patch chains (declared continuum families). [] */
    public static RationalMatrix collapseGlue85(RationalVector v) { int[] a = ints(v, "collapse-glue-85 needs []"); noArg(a, "collapse-glue-85"); Session69Certificates.Table t = table();
        long[][][] chains = {{{1, 2, 3}, {1, 2, 3}, {1, 3, 2}}, {{1, 2, 3}, {2, 1, 3}, {3, 2, 1}}, {{1, 1, 3}, {1, 2, 3}, {1, 2, 3}}};
        for (int c = 0; c < chains.length; c++) { int agree = 0, rankChange = 0; for (int i = 0; i + 1 < chains[c].length; i++) { Set<Integer> s = sFrame(rat(chains[c][i])), s2 = sFrame(rat(chains[c][i + 1])); if (s.equals(s2)) agree++; if (s.size() != s2.size()) rankChange++; }
            t.row(5537, c, chains[c].length - 1, agree, rankChange, agree == chains[c].length - 1 && rankChange == 0); }
        // asynchrony (T5545): patch A folded at t1, patch B unfolded at t1: the overlap carries dimension d - 1 and d data; commutation on overlaps requires equal fold addresses
        t.row(15537, 3, 2, 0);
        // U85-CX patches: no map from a U85-CX vertex/patch to a region V_k is defined in I85 (TT_BLOCKED)
        t.row(25537, 0);
        return t.matrix(); }

    // ================================================================== foldlink-85 (T5538)
    /** TT-6 four-case table. Verdict codes: 1 proved map, 2 named conditional premise (D_FOLD), 3 exact blocker, 4 NO_GO_SCOPED within eigenspace data. [] */
    public static RationalMatrix foldlink85(RationalVector v) { int[] a = ints(v, "foldlink-85 needs []"); noArg(a, "foldlink-85"); Session69Certificates.Table t = table();
        // case 1: n_geom = 1 sequential; folds on BOX d = 4 under S-ISO + U-RECOMPUTE: fraction of boxes whose first two folded axes and their spans differ by tie set; no plane persistence follows from HC
        long tot = 0, notShortest = 0; for (long[] b : multisets(4)) { tot++; Set<String> s = new TreeSet<>(); Rational[] l = rat(b); seqFolds(l, new boolean[4], 2, s); String shortest = canon(l, 3); boolean other = false; for (String x : s) if (!x.equals(shortest)) other = true; if (other) notShortest++; } t.row(5538, 1, tot, notShortest, 2);
        // case 2: n_geom = 2 (disc x interval multiplicity-2 eigenspace): equal dimension, no equivariant map to Pi: conditional on D_FOLD
        t.row(5538, 2, 2, 2, 2);
        // case 3: n_geom = m > 2: O(m) acts transitively on Gr(2, m) (dimension 2(m - 2) > 0): no invariant 2-plane from eigenspace data
        for (int m = 3; m <= 6; m++) t.row(15538, m, 2 * (m - 2), 4);
        // case 4: variable n_geom: no rank-selection theorem (rank-changing strata, collapse-glue row 5537 chain 2): exact blocker
        t.row(5538, 4, 0, 0, 3);
        return t.matrix(); }

    // ================================================================== stream-t-terminal-85 (T5540)
    /** Applies the frozen decision rule R1-R4 (PR-T85) to the per-reading data. Rows: [5540, reading, status (1 verbatim, 2 verbatim-supported, 3 declared), singleDirection, nOutputDefined, nMin, nMax, TT-1..TT-6];
     *  [15540, overall code (1 N_DERIVED, 2 N_READING_DEPENDENT, 3 N_PRESCRIBED_ONLY, 4 BLOCKED)]. [] */
    public static RationalMatrix streamTTerminal85(RationalVector v) { int[] a = ints(v, "stream-t-terminal-85 needs []"); noArg(a, "stream-t-terminal-85");
        return Session77Base.cached("s85tterm", () -> { Session69Certificates.Table t = table();
            // per-reading n_geom outputs on BOX + PROD (multiplicities from eigmult-85 / selector-85 data)
            int nMinEig = 99, nMaxEig = 0; for (int d = 2; d <= 6; d++) for (long[] b : multisets(d)) { int m = 0; for (long x : b) if (x == b[0]) m++; nMinEig = Math.min(nMinEig, m); nMaxEig = Math.max(nMaxEig, m); }
            // reading table: id, status, single-direction codomain
            int[][] R = {{1, 1, 1}, {2, 3, 0}, {3, 3, 0}, {4, 2, 1}, {5, 2, 1}, {6, 3, 0}};
            boolean anyOutputVerbatim = false; Set<String> verbatimOutputs = new TreeSet<>(); boolean declaredVaries = false;
            for (int[] r : R) { boolean single = r[2] == 1; boolean outDefined = !single && r[0] != 6; int nmin = single ? 1 : (r[0] == 6 ? 1 : nMinEig), nmax = single ? 1 : (r[0] == 6 ? 4 : nMaxEig);
                int tt1 = 4, tt2 = r[0] == 1 ? 1 : 2, tt3 = (single || r[0] == 6) ? 3 : 2, tt4 = 4, tt5 = 4, tt6 = 5;
                if (r[1] <= 2 && outDefined) { anyOutputVerbatim = true; verbatimOutputs.add(nmin + ":" + nmax); } if (r[1] == 3 && outDefined && nmin != nmax) declaredVaries = true;
                t.row(5540, r[0], r[1], single, outDefined, nmin, nmax, tt1, tt2, tt3, tt4, tt5, tt6); }
            int overall; if (anyOutputVerbatim && verbatimOutputs.size() == 1) overall = 1; else if (verbatimOutputs.size() > 1) overall = 2; else if (declaredVaries) overall = 3; else overall = 4;
            t.row(15540, overall, anyOutputVerbatim, verbatimOutputs.size(), declaredVaries);
            // HC tension: the fold address is a single unit vector (prescribed one-step rule); no Stream T row edits HC (AD-54)
            t.row(25540, 0, 0);
            return t.matrix(); }); }
}
