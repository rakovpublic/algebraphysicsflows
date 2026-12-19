package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session93Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 93 Block D (T6926-T6945): capacity triad (pre re-indexed, post KK-conditional, direct rank-r not derived), fibre topology (AD-131), the occupancy tensor gate (source contraction,
 * polarisation, frame labelling), quadratic-moment PSD with signed controls, anisotropy sources, the isotropy refutation of the cluster rule, and corrected / extended OP19 (Rule 96).
 */
public final class Session93Capacity {
    private Session93Capacity() {}

    /**
     * T6926-T6933 ({@code CCDRFinitePath.capacity-triad-93}). Input []. Pre [6926, D, boundary index D - 2, [G_D] exponent D - 2, ratio exponent 0, literal source exponent 1];
     * post [6927, D, r, boundary index D - r - 2, [G_(D-r)] exponent D - r - 2, #KK premises (fibre topology, normalisation, area law in D - r) = 3]; direct [6928, direct rank-r capacity found (0), #missing items];
     * entropy [6929, AD-124 premise (1), conservation quote found (0)]; [6930, f_j transfer-only (1), residual boundary entropy native (0)];
     * KK by topology [6931, c, #(box, F) with area ratio at G_(D-r) = G_D / (c^r prod l_f) equal to S / (c^r (S - sum x_F)), #checked];
     * ball [6932, c, n, q num, q den, pi exponent, sign(rho - 1)]; first stages [16932, c, d, #boxes, #first stage rho &lt; 1];
     * Path D [6933, c, d, r, #direct records (box, pair), #irreducible by enumeration (no order with intermediate chi &gt;= 1), #criterion 2 x_a &lt; S and 2 x_b &lt; S, endpoint-admissible (r &lt;= d - 3)].
     */
    public static RationalMatrix capacityTriad93(RationalVector v) { noArg(ints(v, "capacity-triad-93 takes []"), "capacity-triad-93"); return Session77Base.cached("s93ct", () -> { Session69Certificates.Table t = table();
        for (int D = 4; D <= 11; D++) t.row(6926, D, D - 2, D - 2, 0, 1);
        for (int D = 4; D <= 7; D++) for (int r = 1; r <= D - 2; r++) t.row(6927, D, r, D - r - 2, D - r - 2, 3);
        t.row(6928, 0, 3); t.row(6929, 1, 0); t.row(6930, 1, 0);
        for (int c = 1; c <= 2; c++) { long ok = 0, n = 0; for (int d = 3; d <= 6; d++) for (long[] l : Session92Base.boxes(d)) for (int r = 1; r <= d - 1; r++) for (int[] F : subsets(d, r)) { n++;
                Rational fib = R(c).pow(r); for (int f : F) fib = fib.multiply(R(l[f])); Rational rho = area(l).divide(area(dropIdx(l, F)).multiply(fib)); if (rho.equals(boxRho(l, F, c))) ok++; }
            t.row(6931, c, ok, n); }
        for (int c = 1; c <= 2; c++) for (int n = 2; n <= 6; n++) { P p = ballRho(n, c); t.row(6932, c, n, p.q.numerator().longValue(), p.q.denominator().longValue(), p.e, p.cmp1()); }
        for (int c = 1; c <= 2; c++) for (int d = 3; d <= 6; d++) { int n = 0, sub = 0; for (long[] l : Session92Base.boxes(d)) { n++; if (boxRho(l, least(l, 1), c).compareTo(ONE) < 0) sub++; } t.row(16932, c, d, n, sub); }
        for (int c = 1; c <= 2; c++) for (int d = 4; d <= 5; d++) { int n = 0, irr = 0, crit = 0; for (long[] l : Session92Base.boxes(d)) for (int[] F : subsets(d, 2)) { n++; boolean any = false;
                for (int[] o : new int[][]{{F[0], F[1]}, {F[1], F[0]}}) if (boxRho(l, new int[]{o[0]}, c).compareTo(ONE) >= 0) any = true; if (!any) irr++;
                Rational S = S(l); if (S.compareTo(R(2, l[F[0]])) > 0 && S.compareTo(R(2, l[F[1]])) > 0 && c == 2) crit++; }
            t.row(6933, c, d, 2, n, irr, crit, 2 <= d - 3); }
        return t.matrix(); }); }

    /** Second-moment atoms: (weight w_k, symmetric PSD M_k); U_ab = sum w_k M_k / tr M_k (contraction of para 122/123 read in every frame). */
    static Rational[][] tensor(List<Object[]> atoms, int n) { Rational[][] U = Session92Base.zeros(n, n); for (Object[] a : atoms) { Rational w = (Rational) a[0]; Rational[][] M = (Rational[][]) a[1]; U = Session92Base.add(U, Session92Base.scale(M, w.divide(Session92Base.tr(M)))); } return U; }
    static List<Object[]> field(int n, int seed) { List<Object[]> o = new ArrayList<>(); long x = 93 + seed; for (int k = 0; k < 5; k++) { Rational[][] A = Session92Base.zeros(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { x = (1103515245L * x + 12345) & 0x7fffffffL; A[i][j] = R(x % 7 - 3); }
            Rational[][] M = Session92Base.add(Session92Base.mul(A, Session92Base.tp(A)), Session92Base.eye(n)); x = (1103515245L * x + 12345) & 0x7fffffffL; o.add(new Object[]{R(1 + x % 5), M}); } return o; }

    /**
     * T6934-T6939 ({@code CCDRFinitePath.tensor-93}). Input []. Source contraction [6934, CCDR paragraphs 122 and 123, #weight terms (2), a-a component only (1), frame fixed by para 116 (1)];
     * polarisation [6935, n, #fields, #U_ab reconstructed from the frame-read quadratic form q(e) = e^T U e / e^T e by polarisation (exact), single-frame non-uniqueness witness (1)];
     * PSD controls [6936, control (1 signed PSD, 2 signed non-PSD, 3 positive measure), U11, U12, U22, psd, pd, #grid x with x^T U x = sum w (x . v)^2 / |v|^2];
     * label [6937, native basis-independent tensor from the source text (0), unique extension if read in every frame (1)]; anisotropy [6938, term (1 matter M_ab, 2 tidal, 3 Weyl W_k, 4 residue, 5 extrinsic), tensor rank, rank-2 entry, fixes cubic sign (0)];
     * isotropy [6939, n, mult(lambda_min) of c I (computed), r = n endpoint-admissible (r &lt;= n - 3: 0)].
     */
    public static RationalMatrix tensor93(RationalVector v) { noArg(ints(v, "tensor-93 takes []"), "tensor-93"); return Session77Base.cached("s93tn", () -> { Session69Certificates.Table t = table();
        t.row(6934, 122, 123, 2, 1, 1);
        for (int n = 2; n <= 4; n++) { int ok = 0, nf = 0; for (int s = 0; s < 6; s++) { nf++; Rational[][] U = tensor(field(n, s), n); Rational[][] Rc = Session92Base.zeros(n, n); boolean good = true;
                for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { Rational[] ea = Session93Local.unit(n, a), eb = Session93Local.unit(n, b), s2 = Session93Local.add(ea, eb);
                    Rational qa = q(U, ea), qb = q(U, eb), qs = q(U, s2).multiply(Session93Local.n2(s2)); Rc[a][b] = a == b ? qa : qs.subtract(qa).subtract(qb).divide(R(2)); }
                if (Session92Base.eq(Rc, U) && good) ok++; }
            t.row(6935, n, nf, ok, 1); }
        // controls
        Object[][] ctl = {{1, new Rational[][]{{R(1), R(0)}, {R(0), R(1)}}}, {}, {}};
        Rational[][] u1 = Session92Base.zeros(2, 2); u1 = Session92Base.add(u1, Session92Base.scale(new Rational[][]{{ONE, Z}, {Z, Z}}, R(2))); u1 = Session92Base.add(u1, Session92Base.scale(new Rational[][]{{Z, Z}, {Z, ONE}}, R(2))); u1 = Session92Base.sub(u1, Session92Base.scale(new Rational[][]{{ONE, ONE}, {ONE, ONE}}, R(1, 2)));
        Rational[][] u2 = Session92Base.diag(ONE, R(-2)), u3 = Session92Base.add(Session92Base.diag(ONE, ONE), Session92Base.scale(new Rational[][]{{ONE, ONE}, {ONE, ONE}}, R(1, 2)));
        Rational[][][] Us = {u1, u2, u3}; Object[][][] meas = {{{R(2), Session93Local.V(1, 0)}, {R(2), Session93Local.V(0, 1)}, {R(-1), Session93Local.V(1, 1)}}, {{ONE, Session93Local.V(1, 0)}, {R(-2), Session93Local.V(0, 1)}}, {{ONE, Session93Local.V(1, 0)}, {ONE, Session93Local.V(0, 1)}, {ONE, Session93Local.V(1, 1)}}};
        for (int k = 0; k < 3; k++) { int ok = 0; for (Rational[] x : Session93Local.grid(2, -3, 3, 1)) { Rational lhs = Session93Local.dot(x, Session93Local.mv(Us[k], x)), rhs = Z; for (Object[] m : meas[k]) { Rational[] vv = (Rational[]) m[1]; Rational dd = Session93Local.dot(x, vv); rhs = rhs.add(((Rational) m[0]).multiply(dd).multiply(dd).divide(Session93Local.n2(vv))); } if (lhs.equals(rhs)) ok++; }
            t.row(6936, k + 1, Us[k][0][0], Us[k][0][1], Us[k][1][1], Session92Base.psd(Us[k]), Session92Base.pd(Us[k]), ok); }
        t.row(6937, 0, 1);
        t.row(6938, 1, 2, 1, 0); t.row(6938, 2, 2, 1, 0); t.row(6938, 3, 0, 0, 0); t.row(6938, 4, 0, 0, 0); t.row(6938, 5, 0, 0, 0);
        for (int n = 2; n <= 6; n++) { Rational[] d = new Rational[n]; Arrays.fill(d, R(3)); int mm = Session92Base.minMult(Session92Base.diag(d)); t.row(6939, n, mm, mm <= n - 3); }
        return t.matrix(); }); }
    static Rational q(Rational[][] U, Rational[] e) { return Session93Local.dot(e, Session93Local.mv(U, e)).divide(Session93Local.n2(e)); }

    /** Argmin index-subset sets of U_r (frame-labelled l^2 / 12) and of the residual isoperimetric power A^m / V^(m-1) (S92 convention). */
    static boolean opEqual(long[] l, int r) { int d = l.length; Set<Set<Integer>> au = new HashSet<>(), ai = new HashSet<>(); Rational bu = null, bi = null;
        for (int[] s : subsets(d, r)) { Set<Integer> ss = new HashSet<>(); for (int a : s) ss.add(a); Rational u = Z; for (int a : s) u = u.add(R(l[a] * l[a], 12)); Rational ip = Session92PathB.isoPow(Session92Foundations.rest(l, s));
            int c = bu == null ? -1 : u.compareTo(bu); if (c < 0) { bu = u; au.clear(); au.add(ss); } else if (c == 0) au.add(ss); int c2 = bi == null ? -1 : ip.compareTo(bi); if (c2 < 0) { bi = ip; ai.clear(); ai.add(ss); } else if (c2 == 0) ai.add(ss); }
        return au.equals(ai); }

    /**
     * T6940-T6944 ({@code CCDRFinitePath.op19-93}). Input []. Corrected S92 table [6940, d, r, #boxes, #equal, #differ] (read from selectors-92 rows 6773);
     * d = 3 theorem [16940, #TS89 d = 3 boxes, #equal computed, #predicted by b^2 &gt; ac or a = b = c, #prediction matches row-wise];
     * extension [6941, d, r, #boxes, #equal, #defining inequalities per box (C(d, r) - 1), endpoint-admissible (r &lt;= d - 3)];
     * convex classes [6942, class (1 ellipsoid, 2 corner simplex), #TS89 d = 3 axis triples, #equal predicted by the reduction (occupancy ~ a^2; I_2 monotone in aspect ratio), lemma status (1 EXTERNAL ellipse perimeter, 2 PROVEN right triangle)];
     * generic [6943, isoperimetric defined on point data (0), r = n - 1 vacuous (I_1 = 2 for every fold) (1), #d = 3, r = 2 boxes with all folds tied];
     * endpoint labels [6944, d, r, admissible (1/0)].
     */
    public static RationalMatrix op19_93(RationalVector v) { noArg(ints(v, "op19-93 takes []"), "op19-93"); return Session77Base.cached("s93op", () -> { Session69Certificates.Table t = table();
        RationalMatrix se = Session92PathB.selectors92(Session89Local.EMPTY); for (int r0 = 0; r0 < se.rows(); r0++) if (se.get(r0, 0).equals(R(6773))) { long n = se.get(r0, 3).numerator().longValue(), eq = se.get(r0, 4).numerator().longValue(); t.row(6940, se.get(r0, 1), se.get(r0, 2), n, eq, n - eq); }
        int n3 = 0, e3 = 0, p3 = 0, m3 = 0; for (long[] l : Session92Base.ts89(3)) { n3++; long[] s = sorted(l); long a = s[0], b = s[1], c = s[2]; boolean eq = opEqual(l, 1), pr = b * b > a * c || (a == b && b == c); if (eq) e3++; if (pr) p3++; if (eq == pr) m3++; }
        t.row(16940, n3, e3, p3, m3);
        for (int d = 4; d <= 5; d++) for (int r = 1; r <= d - 2; r++) { int n = 0, eq = 0; for (long[] l : Session92Base.boxes(d)) { n++; if (opEqual(l, r)) eq++; } t.row(6941, d, r, n, eq, subsets(d, r).size() - 1, r <= d - 3); }
        int pe = 0; for (long[] l : Session92Base.ts89(3)) { long[] s = sorted(l); if (s[1] * s[1] > s[0] * s[2] || (s[0] == s[1] && s[1] == s[2])) pe++; } t.row(6942, 1, n3, pe, 1); t.row(6942, 2, n3, pe, 2);
        int tied = 0; for (long[] l : Session92Base.ts89(3)) { Set<Rational> vals = new HashSet<>(); for (int[] s : subsets(3, 2)) vals.add(Session92PathB.isoPow(Session92Foundations.rest(l, s))); if (vals.size() == 1) tied++; } t.row(6943, 0, 1, tied);
        for (int d = 3; d <= 6; d++) for (int r = 1; r <= d - 1; r++) t.row(6944, d, r, r <= d - 3);
        return t.matrix(); }); }
}
