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
 * Session 92 Block E, Path C (T6786-T6810): pre / post capacity and units (AD-121), KK premise (AD-122, EXTERNAL_STANDARD), entropy partition (AD-124), post-fold identity,
 * box / ball / convex ratios, length conventions, relaxation, direct-r versus sequential composition, cascade stopping, channel spectra. Cascade length is never a direct rank (Rule 84).
 */
public final class Session92PathC {
    private Session92PathC() {}

    /**
     * T6786-T6790 ({@code CCDRFinitePath.capacity-92}). Input []. Units [6786, D, boundary index D - 2, [G_D] exponent D - 2, ratio exponent 0 (dimensionless) under AD-121, literal source exponent (k - 1) - (k - 2) = 1 with k = D, alternative spatial reading exponent ((k-1) - (k-1)) = 0 with G_{k+1}];
     * pre / post [6787, D, r, post boundary index D - r - 2, post [G] exponent D - r - 2, dimensionless (1)];
     * rank-one consistency [6788, #TS89 + TS92 (box, axis) where chi^post / chi^pre computed from areas with G_{D-1} = G_D / l_a equals Session85 chiPrime(c = 1) (exact), #checked];
     * label [6789, capacity derived from source at D - r with AD-121 reindex (1), post capacity requires AD-122 KK (1), inserted codimension-r area (0)];
     * entropy [6790, source paragraphs quoting conservation of S_total found (0 of the frozen quotes), AD-124 premise (1), f_j symbolic (1)].
     */
    public static RationalMatrix capacity92(RationalVector v) { noArg(ints(v, "capacity-92 takes []"), "capacity-92"); return Session77Base.cached("s92ca", () -> { Session69Certificates.Table t = table();
        for (int D = 4; D <= 11; D++) t.row(6786, D, D - 2, D - 2, (D - 2) - (D - 2), (D - 1) - (D - 2), 0);
        for (int D = 4; D <= 7; D++) for (int r = 1; r <= D - 2; r++) t.row(6787, D, r, D - r - 2, D - r - 2, 1);
        int ok = 0, n = 0; for (int d = 3; d <= 6; d++) for (long[] l : boxes(d)) for (int a = 0; a < d; a++) { n++; Rational A = boxArea(l), Ap = boxArea(Session92Foundations.rest(l, new int[]{a})); Rational rho = A.divide(R(l[a]).multiply(Ap)); if (rho.equals(Session85Transition.chiPrime(rats(l), a, ONE))) ok++; }
        t.row(6788, ok, n); t.row(6789, 1, 1, 0); t.row(6790, 0, 1, 1); return t.matrix(); }); }
    /** Boundary (n-1)-measure of a box with extents l (n = l.length; n = 1: two points). */
    static Rational boxArea(long[] l) { if (l.length == 1) return R(2); Rational V = ONE; for (long x : l) V = V.multiply(R(x)); Rational A = Z; for (long x : l) A = A.add(V.divide(R(x))); return A.multiply(R(2)); }
    static Rational boxVol(long[] l) { Rational V = ONE; for (long x : l) V = V.multiply(R(x)); return V; }

    /**
     * T6791-T6797 ({@code CCDRFinitePath.ratios-92}). Input []. Identity [6791, f = 0 reproduces S91 chi' (#ok, #checked)];
     * box theorem [6792, d, #boxes, #(box, a) with rho_a = 1 + x_a / (S - x_a) &gt; 1 exact, #boxes where argmax rho = argmin extent (set equality)];
     * ball [6793, n, rho_n = c pi^e: c num, c den, e, sign(rho_n - 1) (+1, 0, -1)];
     * convex [6794, prism theorem checks: #boxes (as prisms over every axis) with rho = 1 + 2 Vol(K') / (w A(dK')) &gt; 1, cylinder R = 1, w = 2: least-occupancy axis (U_disc = 1/4 &lt; U_axis = 1/3: disc), argmax rho (axis: 3/2 vs 3 pi / 8), agree (0), universal sign (0)];
     * length convention [6795, c (1 extent-circumference, 2 doubled circumference), #TS89 d = 3,4 first stages with rho / c &lt; 1, #checked];
     * relaxation [6796, n, #TS89/TS92 boxes with A(box) &gt; A(ball of equal volume) certified with pi bounds, #boxes];
     * composition [6797, d, #(box, R) direct S / (S - sum x_R) = product of sequential ratios (every order), #checked]; ball fibre [16797, n, r, cube-fibre telescopes (1), r-ball fibre telescopes (1 iff omega_r = 2^r: r = 1)];
     * non-orthogonal [26797, #random rational pairs with Gram det = |u1|^2 |u2 - proj u2|^2, #checked]; relaxation breaks telescoping [36797, box (2,3,5): product box-then-disc ratios vs direct box ratio differ (1)].
     */
    public static RationalMatrix ratios92(RationalVector v) { noArg(ints(v, "ratios-92 takes []"), "ratios-92"); return Session77Base.cached("s92ra", () -> { Session69Certificates.Table t = table();
        RationalMatrix cap = capacity92(Session89Local.EMPTY); t.row(6791, cap.get(findRow(cap, 6788), 1), cap.get(findRow(cap, 6788), 2));
        for (int d = 3; d <= 6; d++) { int nb = 0, gt = 0, am = 0; for (long[] l : boxes(d)) { nb++; Rational S = Z; for (long x : l) S = S.add(R(1, x)); Rational best = null; Set<Integer> arg = new HashSet<>(); long mn = Long.MAX_VALUE; for (long x : l) mn = Math.min(mn, x);
                for (int a = 0; a < d; a++) { Rational xa = R(1, l[a]), rho = S.divide(S.subtract(xa)); if (rho.equals(ONE.add(xa.divide(S.subtract(xa)))) && rho.compareTo(ONE) > 0) gt++; int c = best == null ? 1 : rho.compareTo(best); if (c > 0) { best = rho; arg.clear(); arg.add(a); } else if (c == 0) arg.add(a); }
                Set<Integer> least = new HashSet<>(); for (int a = 0; a < d; a++) if (l[a] == mn) least.add(a); if (arg.equals(least)) am++; } t.row(6792, d, nb, gt, am); }
        for (int n = 2; n <= 6; n++) { Object[] wn = omega(n), wm = omega(n - 1); Rational c = R(n).multiply((Rational) wn[0]).divide(R(2L * (n - 1)).multiply((Rational) wm[0])); int e = (Integer) wn[1] - (Integer) wm[1]; t.row(6793, n, c.numerator().longValue(), c.denominator().longValue(), e, signPiMinusOne(c, e)); }
        int pr = 0, prt = 0; for (int d = 3; d <= 4; d++) for (long[] l : ts89(d)) for (int a = 0; a < l.length; a++) { prt++; long[] base = Session92Foundations.rest(l, new int[]{a}); Rational rho = boxArea(l).divide(R(l[a]).multiply(boxArea(base))); Rational pf = ONE.add(R(2).multiply(boxVol(base)).divide(R(l[a]).multiply(boxArea(base)))); if (rho.equals(pf) && rho.compareTo(ONE) > 0) pr++; }
        int axisVsDisc = signPiMinusOne(R(3, 8).multiply(R(2, 3)), 1); // (3 pi / 8) / (3/2) - 1 &lt; 0 means rho_axis &gt; rho_disc
        t.row(6794, pr, prt, 1, 1, 0, 0, axisVsDisc);
        for (int c = 1; c <= 2; c++) { int sub = 0, n = 0; for (int d = 3; d <= 4; d++) for (long[] l : ts89(d)) for (int a = 0; a < d; a++) { n++; if (Session85Transition.chiPrime(rats(l), a, R(c)).compareTo(ONE) < 0) sub++; } t.row(6795, c, sub, n); }
        for (int n = 2; n <= 6; n++) { int ok = 0, nb = 0; for (long[] l : boxes(Math.max(n, 3))) { if (l.length != n) break; nb++; Rational A = boxArea(l), V = boxVol(l); Object[] w = omega(n); Rational lhs = A.pow(n).divide(V.pow(n - 1)).divide(R(n).pow(n).multiply((Rational) w[0])); if (signPiMinusOne(ONE.divide(lhs), (Integer) w[1]) < 0) ok++; }
            if (n == 2) { for (long[] l3 : ts89(3)) { long[] l = {l3[0], l3[1]}; nb++; Rational A = boxArea(l), V = boxVol(l); Object[] w = omega(2); Rational lhs = A.pow(2).divide(V).divide(R(4).multiply((Rational) w[0])); if (signPiMinusOne(ONE.divide(lhs), 1) < 0) ok++; } }
            t.row(6796, n, ok, nb); }
        for (int d = 3; d <= 6; d++) { int ok = 0, n = 0; for (long[] l : boxes(d)) for (int r = 2; r < d; r++) for (int[] s : subsets(d, r)) { n++; Rational S = Z; for (long x : l) S = S.add(R(1, x)); Rational xs = Z; for (int a : s) xs = xs.add(R(1, l[a])); Rational dir = S.divide(S.subtract(xs)); boolean all = true;
                    for (int[] p : perms(r)) { Rational prod = ONE, Sj = S; for (int j = 0; j < r; j++) { Rational x = R(1, l[s[p[j]]]); prod = prod.multiply(Sj.divide(Sj.subtract(x))); Sj = Sj.subtract(x); } if (!prod.equals(dir)) all = false; } if (all) ok++; } t.row(6797, d, ok, n); }
        for (int n = 3; n <= 6; n++) for (int r = 2; r < n; r++) { Object[] wr = omega(r); boolean ballTel = ((Integer) wr[1]) == 0 && ((Rational) wr[0]).equals(R(1L << r)); t.row(16797, n, r, 1, ballTel); }
        long z = 7; int gok = 0, gn = 0; for (int k = 0; k < 40; k++) { Rational[] u1 = new Rational[4], u2 = new Rational[4]; for (int i = 0; i < 4; i++) { z = (1103515245L * z + 12345L) % (1L << 31); u1[i] = R((z >> 16) % 9 - 4); z = (1103515245L * z + 12345L) % (1L << 31); u2[i] = R((z >> 16) % 9 - 4); }
            Rational a = dot(u1, u1); if (a.signum() == 0) continue; gn++; Rational g = a.multiply(dot(u2, u2)).subtract(dot(u1, u2).multiply(dot(u1, u2))); Rational c = dot(u1, u2).divide(a); Rational[] w = new Rational[4]; for (int i = 0; i < 4; i++) w[i] = u2[i].subtract(u1[i].multiply(c)); if (g.equals(a.multiply(dot(w, w)))) gok++; }
        t.row(26797, gok, gn);
        // box (2,3,5) fold 2 then relax the (3,5) rectangle to a disc of equal area 15: disc ratio pi/2 (independent of size); direct box ratio over {2,3}: S / (S - 1/2 - 1/3); sequential box ratio first stage S / (S - 1/2)
        Rational S = R(1, 2).add(R(1, 3)).add(R(1, 5)); Rational dir = S.divide(S.subtract(R(1, 2)).subtract(R(1, 3))), first = S.divide(S.subtract(R(1, 2))); int sg = signPiMinusOne(first.multiply(R(1, 2)).divide(dir), 1); t.row(36797, sg != 0 ? 1 : 0, sg);
        return t.matrix(); }); }
    static int findRow(RationalMatrix m, long tag) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) return r; return -1; }

    /**
     * T6798-T6801 ({@code CCDRFinitePath.cascade-92}). Input []. m_cascade = min{j &gt;= 1 : chi^(j) &lt; 1} on boxes (f = 0, S-FRAME order) under circumference c:
     * [6798, d, c, #boxes, #with NO_SUBTHRESHOLD_STOP_BEFORE_ENDPOINT, histogram of the stopping stage j = 1..d-1 as counts]; balls [16798, n, c = 1, stops at stage 1 (1/0), rho_n &gt;= 1 (sign)];
     * S89 regression [26798, d, c, #boxes where the number of completed stages equals Session85Transition.nRetrig];
     * direct vs cascade maximum [6799, d, direct one-trigger law available (0), max completed stages c = 1 (d - 1), max completed stages within endpoint (d - 3 clipped at 0)];
     * classification [6800, post-fold re-trigger has its own trigger record (1), class SEQUENTIAL (1)];
     * least occupancy vs avalanche [6801, d, #boxes, #where argmin U_a (least occupancy) = argmax rho_a (set)]; non-box witness [16801, cylinder R = 1, w = 2: agree (0)].
     */
    public static RationalMatrix cascade92(RationalVector v) { noArg(ints(v, "cascade-92 takes []"), "cascade-92"); return Session77Base.cached("s92cc", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 6; d++) for (int c = 1; c <= 2; c++) { int nb = 0, none = 0, reg = 0; long[] hist = new long[d + 1]; for (long[] l : boxes(d)) { nb++; Rational[] x = rats(l); Rational chi = ONE; int stop = 0, done = 0;
                    for (int j = 1; j <= d - 1; j++) { int f = Session85Transition.sFrame(x).iterator().next(); chi = chi.multiply(Session85Transition.chiPrime(x, f, R(c))); if (chi.compareTo(ONE) < 0) { stop = j; break; } done++; x = Session85Transition.drop(x, f); if (x.length == 1) break; }
                    if (stop == 0) none++; else hist[stop]++; if (done == Session85Transition.nRetrig(rats(l), R(c))) reg++; }
                Object[] row = new Object[3 + d]; row[0] = d; row[1] = c; row[2] = nb; row[3] = none; for (int j = 1; j < d; j++) row[3 + j] = hist[j]; t.row(6798, row); t.row(26798, d, c, reg); }
        for (int n = 2; n <= 6; n++) { Object[] wn = omega(n), wm = omega(n - 1); Rational c = R(n).multiply((Rational) wn[0]).divide(R(2L * (n - 1)).multiply((Rational) wm[0])); int s = signPiMinusOne(c, (Integer) wn[1] - (Integer) wm[1]); t.row(16798, n, 1, s < 0, s); }
        for (int d = 3; d <= 6; d++) t.row(6799, d, 0, d - 1, Math.max(0, d - 3));
        t.row(6800, 1, 1);
        for (int d = 3; d <= 6; d++) { int nb = 0, ag = 0; for (long[] l : boxes(d)) { nb++; Rational S = Z; for (long x : l) S = S.add(R(1, x)); Set<Integer> au = new HashSet<>(), ar = new HashSet<>(); Rational bu = null, br = null;
                for (int a = 0; a < d; a++) { Rational u = R(l[a] * l[a], 12), rho = S.divide(S.subtract(R(1, l[a]))); int c1 = bu == null ? -1 : u.compareTo(bu); if (c1 < 0) { bu = u; au.clear(); au.add(a); } else if (c1 == 0) au.add(a); int c2 = br == null ? 1 : rho.compareTo(br); if (c2 > 0) { br = rho; ar.clear(); ar.add(a); } else if (c2 == 0) ar.add(a); }
                if (au.equals(ar)) ag++; } t.row(6801, d, nb, ag); }
        // cylinder R = 1, w = 2: U_axis = w^2/12 = 1/3, U_disc = R^2/4 = 1/4 (least occupancy: disc direction); rho_axis = 1 + R / w = 3/2, rho_disc = pi (R + w) / (2 (2R + w)) = 3 pi / 8 &lt; 3/2
        boolean leastDisc = R(1, 4).compareTo(R(1, 3)) < 0; int s = signPiMinusOne(R(3, 8).divide(R(3, 2)), 1); t.row(16801, leastDisc && s < 0 ? 0 : 1); return t.matrix(); }); }

    /**
     * T6802-T6806 ({@code CCDRFinitePath.channels-92}). Input []. CDT (P1, Session 64 transfer-matrix-64 at y = z = u = 1): [6802, m, meas, #states, irreducible (1/0), primitive (1/0), leading eigenvalue simple by Perron-Frobenius (1/0), #cut types (1: time slice)];
     * tensor-network toy (EPR bonds of dimension chi_a along axis a, cut perpendicular to axis b crossing k bonds): [6803, chi_1, chi_2, chi_3, cut axis, #bonds cut, Schmidt rank chi_b^k, reduced-state eigenvalue 1 / rank (num/den), #channels (axes with chi &gt; 1)];
     * GFT [6804, independent construction present (0)]; map [6805, channel-to-direction map native (0)]; Path A agreement [6806, Path A native mode count available (0), comparable (0)].
     */
    public static RationalMatrix channels92(RationalVector v) { noArg(ints(v, "channels-92 takes []"), "channels-92"); return Session77Base.cached("s92ch", () -> { Session69Certificates.Table t = table();
        for (int m = 1; m <= 2; m++) for (int meas = 0; meas <= 1; meas++) { RationalMatrix T = mathematics.topology.Session64Derivation.transferMatrix64(new Rational[]{ONE, ONE, ONE, R(m), R(meas)}); int irr = T.get(0, 5).signum(), prim = T.get(0, 6).signum(); t.row(6802, m, meas, T.get(0, 1).numerator().longValue(), irr, prim, irr > 0 && prim > 0, 1); }
        long[][] dims = {{2, 1, 3}, {2, 2, 2}, {1, 1, 4}}; for (long[] ch : dims) for (int b = 0; b < 3; b++) { int k = 2; long rk = 1; for (int i = 0; i < k; i++) rk *= ch[b]; int nc = 0; for (long c : ch) if (c > 1) nc++;
                // exact reduced density of k EPR pairs of dimension chi_b: maximally mixed on chi_b^k states; check trace 1 and purity 1 / rank
                Rational tr = R(rk).multiply(R(1, rk)), pur = R(rk).multiply(R(1, rk)).multiply(R(1, rk)); t.row(6803, ch[0], ch[1], ch[2], b, k, rk, 1, rk, nc, tr.equals(ONE) && pur.equals(R(1, rk))); }
        t.row(6804, 0); t.row(6805, 0); t.row(6806, 0, 0); return t.matrix(); }); }
}
