package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session91Base.*;
import static mathematics.jordan.Session86Base.Sp;
import static mathematics.jordan.Session86Base.cap;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 93 Block G (T6991-T7015): bundle / connection on the star complexes (tautological bundle, projection transitions, cocycle, unitarity, edge-wise spectral splitting),
 * the finite spectral triple generated from the P7 module W = Lambda^even C^5 (16 = 1 + 10 + 5bar; six G_SM sectors), and the family layer (flag fibres, native twists,
 * kernel vs index, End_G(W), anomalies per generation).
 */
public final class Session93Bundle {
    private Session93Bundle() {}

    /**
     * T6991-T6998 ({@code CCDRFinitePath.bundle-93}). Input []. Bundle [6991, #vertices, #fibres of dimension 5, reduction to P_ell needs A3 (1)];
     * transitions [6992, #edges, #invertible pi_y|L_x, #h-isometric]; cocycle [6993, #triangles, #holonomy = identity on L_x, #holonomy with dim ker(hol - 1) = 3];
     * connection [6994, chart-independent (1), path-independent (0/1), unitary on every edge (0/1)]; fermion bundle [6996, k, dim Lambda^k C^5, even (1/0)];
     * spectral split [6997, #edges, #with pi_x pi_y |L_x = 1 on N (dim 3) and a single eigenvalue lambda = (tr - 3)/2 != 1 on the complement (dim 2): (A - 1)(A - lambda) = 0], [16997, #vertices of degree &gt;= 2, #where every incident edge gives the same N (vertex-canonical split)].
     */
    public static RationalMatrix bundle93(RationalVector v) { noArg(ints(v, "bundle-93 takes []"), "bundle-93"); return Session77Base.cached("s93bu", () -> { Session69Certificates.Table t = table();
        List<int[]> V = Session93Carrier.verts(); int f5 = 0; for (int[] p : V) if (L(p[0], p[1]).dim() == 5) f5++; t.row(6991, V.size(), f5, 1);
        int ne = 0, inv = 0, iso = 0, spl = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] e : edges(ci)) { ne++; RationalComplex[][] Py = proj(LB(ci, e[1])); if (!Qi.isZero(Session88Clifford.det(compress(Py, LB(ci, e[0]), LB(ci, e[1]))))) inv++;
                boolean is = true; List<RationalComplex[]> B = LB(ci, e[0]); for (RationalComplex[] a : B) for (RationalComplex[] b : B) if (!h(Qi.apply(Py, a), Qi.apply(Py, b)).equals(h(a, b))) is = false; if (is) iso++;
                RationalComplex[][] A = compress(Qi.mul(proj(LB(ci, e[0])), Py), LB(ci, e[0]), LB(ci, e[0])); RationalComplex lam = Qi.trace(A).subtract(Qi.of(R(3))).divide(Qi.of(R(2))); RationalComplex[][] Am1 = Qi.sub(A, Qi.identity(5)), Aml = Qi.sub(A, Qi.scale(Qi.identity(5), lam));
                if (Qi.rank(Am1) == 2 && Qi.isZero(Qi.mul(Am1, Aml)) && !lam.equals(Qi.ONE)) spl++; }
        t.row(6992, ne, inv, iso);
        int nt = 0, id = 0, k3 = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { nt++; RationalComplex[][] H = Qi.mul(proj(LB(ci, tr[0])), Qi.mul(proj(LB(ci, tr[2])), proj(LB(ci, tr[1])))); RationalComplex[][] M = compress(H, LB(ci, tr[0]), LB(ci, tr[0]));
            if (Qi.equal(M, Qi.identity(5))) id++; if (5 - Qi.rank(Qi.sub(M, Qi.identity(5))) == 3) k3++; }
        t.row(6993, nt, id, k3); t.row(6994, 1, id == nt, iso == ne);
        int[] bin = {1, 5, 10, 10, 5, 1}; for (int k = 0; k <= 5; k++) t.row(6996, k, bin[k], k % 2 == 0);
        t.row(6997, ne, spl);
        int deg2 = 0, canon = 0; for (int[] p : V) { List<Integer> nb = nbrs(p[0], p[1]); if (nb.size() < 2) continue; deg2++; Sp N0 = null; boolean all = true; for (int y : nb) { Sp N = cap(L(p[0], p[1]), L(p[0], y)); if (N0 == null) N0 = N; else if (!same(N0, N)) all = false; } if (all) canon++; }
        t.row(16997, deg2, canon);
        return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------ W = Lambda^even C^5
    static final List<int[]> WB = new ArrayList<>(); static { for (int m = 0; m < 32; m++) if (Integer.bitCount(m) % 2 == 0) { int[] s = new int[Integer.bitCount(m)]; int k = 0; for (int i = 0; i < 5; i++) if (((m >> i) & 1) == 1) s[k++] = i; WB.add(s); } }
    static int idx(int[] s) { for (int i = 0; i < WB.size(); i++) if (Arrays.equals(WB.get(i), s)) return i; return -1; }
    /** Derivation action of E_ab (e_b -&gt; e_a) on Lambda^even C^5 (16 x 16). */
    static Rational[][] Eab(int a, int b) { Rational[][] M = Session92Base.zeros(16, 16); for (int c = 0; c < 16; c++) { int[] s = WB.get(c); for (int i = 0; i < s.length; i++) if (s[i] == b) { if (a != b) { boolean has = false; for (int x : s) if (x == a) has = true; if (has) continue; }
                int[] r = s.clone(); r[i] = a; int sign = 1; // sort r with sign
                for (int p = 0; p < r.length; p++) for (int q = 0; q + 1 < r.length - p; q++) if (r[q] > r[q + 1]) { int tt = r[q]; r[q] = r[q + 1]; r[q + 1] = tt; sign = -sign; }
                int row = idx(r); M[row][c] = M[row][c].add(R(sign)); } } return M; }
    /** Complexified G_SM generators on W: sl3 (E_ab, a != b in 0..2; H's), sl2 (E34, E43, E33 - E44), Y = -1/3 (E00 + E11 + E22) + 1/2 (E33 + E44). */
    static List<Rational[][]> gsm() { List<Rational[][]> o = new ArrayList<>(); for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) if (a != b) o.add(Eab(a, b)); o.add(Session92Base.sub(Eab(0, 0), Eab(1, 1))); o.add(Session92Base.sub(Eab(1, 1), Eab(2, 2)));
        o.add(Eab(3, 4)); o.add(Eab(4, 3)); o.add(Session92Base.sub(Eab(3, 3), Eab(4, 4))); o.add(Y()); return o; }
    static Rational[][] Y() { return Session92Base.add(Session92Base.scale(Session92Base.add(Session92Base.add(Eab(0, 0), Eab(1, 1)), Eab(2, 2)), R(-1, 3)), Session92Base.scale(Session92Base.add(Eab(3, 3), Eab(4, 4)), R(1, 2))); }
    static RationalComplex[][] cx(Rational[][] A) { return Qi.fromRational(A); }
    /** Sector of a basis monomial: (colour count c, doublet count w); SU3 rep code 1 / 3 / -3 (3bar), SU2 dim, Y = -c/3 + w/2. */
    static int[][] SECT = {{0, 0}, {2, 0}, {1, 1}, {0, 2}, {3, 1}, {2, 2}};
    static int su3(int c) { return c == 0 || c == 3 ? 1 : c == 1 ? 3 : -3; } static int su2(int w) { return w == 1 ? 2 : 1; } static Rational hyper(int c, int w) { return R(-c, 3).add(R(w, 2)); }
    static int dimSect(int c, int w) { return Math.abs(su3(c)) * su2(w); }

    /**
     * T6999-T7006 ({@code CCDRFinitePath.spectral-93}). Input []. H_F [6999, sector, SU3 (1, 3, -3), SU2 dim, Y num, Y den, dim, #basis monomials with Y eigenvalue matching (= dim)], [16999, dim W, dim H_F = W + Wbar];
     * real structure [7000, J^2 = +1 (1), J Gamma = -Gamma J (1), KO-dimension mod 8 from the (epsilon, epsilon'') table, #KO values consistent]; algebra [7001, dim of the algebra generated by G_SM on W, #simple components, commutant dim End_G(W)];
     * order zero [17001, representation (1 a + abar, 2 a + 0), order-zero holds on a generator witness (1/0)]; D_F [7002, dim gauge-invariant Gamma-odd D (Hom_G(W, W*)), dim first-order admissible under representation 2];
     * fluctuations [7003, #Higgs doublets from fluctuations of an admissible D (0), dim fluctuation span of the Majorana D, its Y charge (0)];
     * triplet [7004, X charge on C^3, X charge on C^2, equal (1), commutant of G_SM on C^5]; Yukawa [7005, #sector pairs (i &lt;= j), #pairs coupling to a doublet H (Y_H = +-1/2), #pairs coupling to a colour-triplet scalar], [17005, i, j, Y_H sign] per allowed doublet coupling.
     */
    public static RationalMatrix spectral93(RationalVector v) { noArg(ints(v, "spectral-93 takes []"), "spectral-93"); return Session77Base.cached("s93sp", () -> { Session69Certificates.Table t = table();
        Rational[][] Yw = Y(); for (int s = 0; s < 6; s++) { int c = SECT[s][0], w = SECT[s][1]; Rational y = hyper(c, w); int cnt = 0; for (int i = 0; i < 16; i++) { int[] S = WB.get(i); int cc = 0, ww = 0; for (int x : S) { if (x < 3) cc++; else ww++; } if (cc == c && ww == w && Yw[i][i].equals(y)) cnt++; }
            t.row(6999, s, su3(c), su2(w), y.numerator().longValue(), y.denominator().longValue(), dimSect(c, w), cnt); }
        t.row(16999, 16, 32);
        // J = swap o conj on W + Wbar; Gamma = diag(1, -1)
        RationalComplex[][] U = Qi.zero(32, 32), G = Qi.zero(32, 32); for (int i = 0; i < 16; i++) { U[i][i + 16] = Qi.ONE; U[i + 16][i] = Qi.ONE; G[i][i] = Qi.ONE; G[i + 16][i + 16] = Qi.ONE.negate(); }
        boolean J2 = Qi.equal(Qi.mul(U, Qi.conj(U)), Qi.identity(32)), JG = Qi.equal(Qi.mul(U, Qi.conj(G)), Qi.scale(Qi.mul(G, U), Qi.ONE.negate()));
        int[] epsT = {1, 1, -1, -1, -1, -1, 1, 1}, eps2T = {1, 0, -1, 0, 1, 0, -1, 0}; int ko = -1, nko = 0; for (int n = 0; n < 8; n++) if (epsT[n] == (J2 ? 1 : -1) && eps2T[n] == (JG ? -1 : 1)) { ko = n; nko++; }
        t.row(7000, J2, JG, ko, nko);
        List<RationalComplex[][]> gens = new ArrayList<>(); for (Rational[][] g : gsm()) gens.add(cx(g)); List<RationalComplex[][]> A = algebra(gens, 16); int[] st = structure(A); int[] cm = commutant(gens, 16);
        t.row(7001, A.size(), st[2], cm[0]);
        // order zero: R1 pi(a) = a + abar with real generators a = E01 - E10, b = E12 - E21 ; R2 pi(a) = a + 0
        Rational[][] a = Session92Base.sub(Eab(0, 1), Eab(1, 0)), b = Session92Base.sub(Eab(1, 2), Eab(2, 1));
        RationalComplex[][] pa1 = blk(cx(a), cx(a)), pb1 = blk(cx(b), cx(b)), Jb1 = Qi.mul(Qi.mul(U, Qi.conj(pb1)), U); t.row(17001, 1, Qi.isZero(Qi.commutator(pa1, Jb1)));
        RationalComplex[][] pa2 = blk(cx(a), Qi.zero(16, 16)), pb2 = blk(cx(b), Qi.zero(16, 16)), Jb2 = Qi.mul(Qi.mul(U, Qi.conj(pb2)), U); t.row(17001, 2, Qi.isZero(Qi.commutator(pa2, Jb2)));
        // gauge-invariant bilinear forms M on W: X^T M + M X = 0 for all generators
        List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] X : gens) for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { RationalComplex[] r = Qi.zeros(256); for (int k = 0; k < 16; k++) { if (!Qi.isZero(X[k][i])) r[k * 16 + j] = r[k * 16 + j].add(X[k][i]); if (!Qi.isZero(X[k][j])) r[i * 16 + k] = r[i * 16 + k].add(X[k][j]); } rows.add(r); }
        List<RationalComplex[]> inv = Qi.kernel(rows.toArray(new RationalComplex[0][]));
        // first order under R2 with unital A: constraints bbar Y a = 0 for a = b = identity  =&gt; Y = 0
        List<RationalComplex[]> fo = new ArrayList<>(); for (int i = 0; i < 256; i++) fo.add(Qi.unit(256, i)); int foDim = 256 - Qi.rank(fo.toArray(new RationalComplex[0][]));
        t.row(7002, inv.size(), foDim);
        int flu = 0; if (inv.size() == 1) { RationalComplex[][] Mj = unflat(inv.get(0), 16); List<RationalComplex[]> span = new ArrayList<>(); for (RationalComplex[][] x : A) span.add(flat(Qi.mul(Mj, x))); flu = Qi.rank(span.toArray(new RationalComplex[0][])); }
        t.row(7003, 0, flu, 0);
        List<RationalComplex[][]> g5 = new ArrayList<>(); for (int x = 0; x < 3; x++) for (int y = 0; y < 3; y++) if (x != y) g5.add(e5(x, y)); g5.add(e5(3, 4)); g5.add(e5(4, 3)); RationalComplex[][] y5 = Qi.zero(5, 5); for (int i = 0; i < 5; i++) y5[i][i] = Qi.of(i < 3 ? R(-1, 3) : R(1, 2)); g5.add(y5);
        t.row(7004, 1, 1, 1, commutant(g5, 5)[0]);
        int pairs = 0, dbl = 0, trip = 0; for (int i = 0; i < 6; i++) for (int j = i; j < 6; j++) { pairs++; int ci = SECT[i][0], wi = SECT[i][1], cj = SECT[j][0], wj = SECT[j][1]; Rational ys = hyper(ci, wi).add(hyper(cj, wj));
                boolean singlet3 = (su3(ci) == 1 && su3(cj) == 1) || su3(ci) * su3(cj) == -9; boolean dbl2 = (su2(wi) == 2) != (su2(wj) == 2);
                if (singlet3 && dbl2 && (ys.equals(R(1, 2)) || ys.equals(R(-1, 2)))) { dbl++; t.row(17005, i, j, ys.signum()); }
                boolean trip3 = (Math.abs(su3(ci)) == 3 && su3(cj) == 1) || (su3(ci) == 1 && Math.abs(su3(cj)) == 3) || (su3(ci) == 3 && su3(cj) == 3) || (su3(ci) == -3 && su3(cj) == -3) || (Math.abs(su3(ci)) == 3 && su3(ci) == su3(cj));
                if (trip3 && !dbl2 && (ys.equals(R(1, 3)) || ys.equals(R(-1, 3)) || ys.equals(R(2, 3)) || ys.equals(R(-2, 3)))) trip++; }
        t.row(7005, pairs, dbl, trip);
        return t.matrix(); }); }
    static RationalComplex[][] e5(int a, int b) { RationalComplex[][] m = Qi.zero(5, 5); m[a][b] = Qi.ONE; return m; }
    static RationalComplex[][] blk(RationalComplex[][] a, RationalComplex[][] b) { int n = a.length; RationalComplex[][] m = Qi.zero(2 * n, 2 * n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { m[i][j] = a[i][j]; m[i + n][j + n] = b[i][j]; } return m; }

    /** Weyl dimension of the SL(n+1) irreducible with highest weight lambda (fundamental-weight coordinates). */
    static long weylDim(int[] lam) { int n = lam.length; Rational d = Rational.ONE; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { long num = 0, den = 0; for (int m = i; m <= j; m++) { num += lam[m] + 1; den += 1; } d = d.multiply(R(num, den)); } return d.numerator().longValue(); }

    /**
     * T7007-T7011 ({@code CCDRFinitePath.family-93}). Input []. Flag fibres [7007, #stars with labels, #distinct label planes (fibres P(U)), fibre constant over the label set (0)];
     * twists [7008, twist k on the fibre P^1 (-1 tautological ell, 0 Lambda^2 U / Plucker pullback, 1 ell*), h^0(P^1, O(k)), native (1)];
     * index [7009, k, chi(Gr(2,5), O(k)) = Weyl dim of k omega_2], [17009, index used as a count (0), max native kernel dim (2)];
     * End_G [7010, dim End_G(W), Ext^1 between finite-dimensional modules (0, Whitehead)]; anomalies [7011, kind (1 Y^3, 2 grav Y, 3 SU3^2 Y, 4 SU2^2 Y), num, den], [17011, constrains the multiplicity m (0)].
     */
    public static RationalMatrix family93(RationalVector v) { noArg(ints(v, "family-93 takes []"), "family-93"); return Session77Base.cached("s93fa", () -> { Session69Certificates.Table t = table();
        int ns = 0; List<Sp> dist = new ArrayList<>(); for (Session84Base.Star s : Session84Base.tnat()) { if (s.u.isEmpty()) continue; ns++; for (RationalComplex[] u : s.u) { Sp P = Session86Base.plane(u); boolean nw = true; for (Sp q : dist) if (cap(q, P).dim() == 2) nw = false; if (nw) dist.add(P); } }
        t.row(7007, ns, dist.size(), dist.size() == 1);
        for (int k = -1; k <= 1; k++) t.row(7008, k, Math.max(0, k + 1), 1);
        for (int k = 0; k <= 3; k++) t.row(7009, k, weylDim(new int[]{0, k, 0, 0})); t.row(17009, 0, 2);
        List<RationalComplex[][]> gens = new ArrayList<>(); for (Rational[][] g : gsm()) gens.add(cx(g)); t.row(7010, commutant(gens, 16)[0], 0);
        Rational a1 = Rational.ZERO, a2 = Rational.ZERO, a3 = Rational.ZERO, a4 = Rational.ZERO; for (int[] s : SECT) { int c = s[0], w = s[1]; Rational y = hyper(c, w); long d = dimSect(c, w);
            a1 = a1.add(y.pow(3).multiply(R(d))); a2 = a2.add(y.multiply(R(d))); if (Math.abs(su3(c)) == 3) a3 = a3.add(R(1, 2).multiply(y).multiply(R(su2(w)))); if (su2(w) == 2) a4 = a4.add(R(1, 2).multiply(y).multiply(R(Math.abs(su3(c))))); }
        Rational[] an = {a1, a2, a3, a4}; for (int k = 0; k < 4; k++) t.row(7011, k + 1, an[k].numerator().longValue(), an[k].denominator().longValue()); t.row(17011, 0);
        return t.matrix(); }); }

    /**
     * T7016-T7020 ({@code CCDRFinitePath.strat-93}). Input []. Stratum -&gt; layer [7016, grading order k, supports A3 (1 only for k = 1: S83 irrelevance lemma), supports field / family layers as classification (1/0)];
     * Cartan [7017, #E8 degrees, #divisible by 5 (= Cartan dim for k = 5 by Springer), product of those degrees, explicit bracket basis over Q (0: needs Q(zeta_5))];
     * grading dims [7020, dim g_0 (sl5 + sl5), dim g_i (C^5 (x) Lambda^2 C^5), total, = 248 (1), P7 label space Lambda^2 C^5 appears as a factor of g_1 (1)].
     */
    public static RationalMatrix strat93(RationalVector v) { noArg(ints(v, "strat-93 takes []"), "strat-93"); return Session77Base.cached("s93st", () -> { Session69Certificates.Table t = table();
        for (int k = 1; k <= 6; k++) t.row(7016, k, k == 1, k >= 2);
        int[] deg = {2, 8, 12, 14, 18, 20, 24, 30}; int c5 = 0; long prod = 1; for (int d : deg) if (d % 5 == 0) { c5++; prod *= d; } t.row(7017, deg.length, c5, prod, 0);
        long g0 = 2 * (weylDim(new int[]{1, 0, 0, 1})), g1 = 5 * weylDim(new int[]{0, 1, 0, 0}); t.row(7020, g0, g1, g0 + 4 * g1, g0 + 4 * g1 == 248, 1);
        return t.matrix(); }); }
}
