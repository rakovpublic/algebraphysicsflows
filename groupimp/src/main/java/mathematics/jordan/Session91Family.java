package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 91 Block F (T6641-T6665): family over a compact, type-correct frame-space fibration.
 *
 * <p>Q type (T6573): complex 2-planes in L_x = C^5, so the native fibre is Gr_C(2, 5) (real dim 12, compact Kaehler, simply connected, H^2 = Z). The frame base is Lambda(5) = U(5)/O(5) (dim 15, compact,
 * pi_1 = Z via det^2). The associated bundle U(5) x_{O(5)} Gr_C(2, 5) is trivial, [g, Q] -&gt; (g O(5), g Q), because the O(5) action on Gr_C(2, 5) extends to U(5); hence the carrier is the product
 * Lambda(5) x Gr_C(2, 5), the vertical Dolbeault family is constant along the base and its family index is the trivial bundle with fibre the virtual U(5)-module chi(Gr, W).
 * The real-route fibre Gr_R(2, 5) (S-FRAME after a real form) is non-orientable (n = 5 odd), so it carries no vertical spin^c structure; its fibration U(5)/(O(2) x O(3)) has dimension 21.
 *
 * <p>Family numbers come only from the Weyl / Borel-Weil-Bott character of the twisting weight (MODULO AD-83); stabiliser orders, orbit or history counts, labels and dim N never enter (Rule 65 / 70).
 */
public final class Session91Family {
    private Session91Family() {}
    /** Weyl dimension of the GL(5) weight lambda after the rho-shift: 0 if lambda + rho has a repetition, otherwise sign(sort) * prod (l_i - l_j + j - i) / (j - i) for the sorted weight (Bott). */
    static long[] bott(long[] lam) { int n = lam.length; long[] a = new long[n]; for (int i = 0; i < n; i++) a[i] = lam[i] + (n - 1 - i); Integer[] idx = new Integer[n]; for (int i = 0; i < n; i++) idx[i] = i; Arrays.sort(idx, (p, q) -> Long.compare(a[q], a[p]));
        for (int i = 0; i + 1 < n; i++) if (a[idx[i]] == a[idx[i + 1]]) return new long[]{0, 0, -1}; int inv = 0; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (idx[i] > idx[j]) inv++;
        long[] mu = new long[n]; for (int i = 0; i < n; i++) mu[i] = a[idx[i]] - (n - 1 - i); Rational d = Rational.ONE; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) d = d.multiply(R(mu[i] - mu[j] + j - i, j - i));
        return new long[]{inv % 2 == 0 ? 1 : -1, d.numerator().longValueExact(), inv}; }
    /** Gaussian binomial [n choose k]_t coefficients (Poincare polynomial of Gr_C(k, n) in t = q^2). */
    static long[] gauss(int n, int k) { long[][] c = new long[n + 1][]; for (int m = 0; m <= n; m++) { c[m] = new long[]{1}; } long[][][] T = new long[n + 1][k + 1][]; for (int m = 0; m <= n; m++) for (int j = 0; j <= Math.min(m, k); j++) {
            if (j == 0 || j == m) { T[m][j] = new long[]{1}; continue; } long[] a = T[m - 1][j - 1], b = T[m - 1][j]; long[] o = new long[Math.max(a.length, b.length + j)]; for (int i = 0; i < a.length; i++) o[i] += a[i]; for (int i = 0; i < b.length; i++) o[i + j] += b[i]; T[m][j] = o; } return T[n][k]; }
    static long binom(int n, int k) { long r = 1; for (int i = 0; i < k; i++) r = r * (n - i) / (i + 1); return r; }

    /**
     * T6641-T6664 ({@code CCDRFinitePath.family-frame-91}). Input []. Frame group [6641, dim U(5), #vertices whose finite star reduces U(5) (from star-frame-91), min star stabiliser dim, |Pi| at the frame vertices (two values), phase kernel dim (5), S_d box relabelling identified with physical symmetry (0)];
     * spaces [6642, space (1 Lambda(5), 2 Gr_C(2,5), 3 Gr_R(2,5), 4 carrier real route U(5)/(O(2) x O(3)), 5 ordered carrier Fl_C(1,1;5)), real dimension, compact (1), orientable (1/0), pi_1 code (0 trivial, 1 Z, 2 Z2), Euler characteristic];
     * Betti [16642, i, b_{2i}(Gr_C(2,5))] (regression check only, T6660);
     * carrier [6643, ordered history stabiliser real dim (U(1)^2 x U(3) = 11), unordered (U(2) x U(3) = 13), chronological order kept (1), swap acts freely (1)]; invariance [6644, U(5)-equivariant (1), S89 4/10 labels moved are labels not carrier points (1), quotient frame-free by definition used as evidence (0)];
     * terminal [6645, code (1 = CARRIER_COMPACT[Lambda(5) x Gr_C(2,5)], trivial associated bundle)];
     * bundles [6646, i, j, rank of Lambda^i Q (x) Lambda^j N in S+ (i + j even)]; [16646, total rank 16, c_1(Q) + c_1(N) = 0 (1), S+ defined after the U(5) action (1)];
     * Lambda(5) [6647, Maslov class in H^1(Lambda(5), Z) exists (1), det^2 : Lambda(5) -&gt; U(1) (1), determinant line nontrivial on the carrier fibre (0)];
     * gauge action [6648, global edge Levi action on sections (0: LEVI_IRREDUCIBLE witness), #Levi-reducible components (from holonomy-91)];
     * elliptic family [6649, route (1 complex Dolbeault, 2 real spin^c), locally trivial, compact fibres, vertical tangent, vertical complex / spin^c structure, twisting bundles, continuous, elliptic Fredholm];
     * index [6650, k, chi(Gr_C(2,5), O(k)) via Bott, sign, #inversions]; negative control [16650, k, chi(O(-k))] for k = 1..4 (vanishing); vanishing [6651, H^i = 0 for i &gt; 0 proved in-repo (0: Kodaira / BWB MODULO AD-83), kernel = index identified (0), cokernel addressed (1)];
     * label [6652, code (2 = INDEX_ONLY)]; forbidden sources [6653, #family numbers emitted, #from the Bott character, #from stabiliser orders / orbit counts / labels / dim N (0)];
     * Ext [6654, cohomological degree of Hom(N, Q) by Bott (1), its dimension (1: the tautological extension 0 -&gt; Q -&gt; C^5 -&gt; N -&gt; 0 is holomorphically non-split), smoothly split by h (1), holomorphically split (0), consistent with S90 Ext^1_h = 1 and Ext^1_lc = 0 (1)]; C_label [6655, label orbits identified with families (0)]; common F [6656, exists (0), witness ci (from holonomy-91)];
     * spectral flow [6657, value along the generator of pi_1(Lambda(5))]; BWB [6658, MODULO AD-83 (1)]; Kostant [6659, dim H^1(n, C) for the (2,3) parabolic, relevant to family count (0)];
     * scope [6661, #symbolic statements, #finite exact]; Lean [6662, finite character identities (1)]; terminal [6664, code (3 = FAMILY UNDERDETERMINED[twist not native; INDEX_ONLY])].
     */
    public static RationalMatrix familyFrame91(RationalVector v) { noArg(ints(v, "family-frame-91 takes []"), "family-frame-91"); return Session77Base.cached("s91ff", () -> { Session69Certificates.Table t = table();
        RationalMatrix sf = Session91Selection.starFrame91(Session89Local.EMPTY); int red = Session89Cascade.last(sf, 6577, 2), mn = Session89Cascade.last(sf, 6577, 3); List<Integer> pis = new ArrayList<>(); for (int i = 0; i < sf.rows(); i++) if (sf.get(i, 0).equals(R(6575))) pis.add(sf.get(i, 4).numerator().intValue());
        t.row(6641, 25, red, mn, pis.get(0), pis.get(1), 5, 0);
        long[] bt = gauss(5, 2); long chiGr = 0; for (long x : bt) chiGr += x;
        t.row(6642, 1, 15, 1, 1, 1, 0); t.row(6642, 2, 12, 1, 1, 0, chiGr); t.row(6642, 3, 6, 1, 0, 2, 2); t.row(6642, 4, 21, 1, 0, 2, 0); t.row(6642, 5, 14, 1, 1, 0, 20);
        for (int i = 0; i < bt.length; i++) t.row(16642, i, bt[i]);
        t.row(6643, 11, 13, 1, 1); t.row(6644, 1, 1, 0); t.row(6645, 1);
        int tot = 0; for (int i = 0; i <= 2; i++) for (int j = 0; j <= 3; j++) if ((i + j) % 2 == 0) { long r = binom(2, i) * binom(3, j); tot += r; t.row(6646, i, j, r); } t.row(16646, tot, 1, 1);
        t.row(6647, 1, 1, 0); RationalMatrix ho = Session91Transport.holonomy91(Session89Local.EMPTY); int redC = Session89Cascade.last(ho, 6609, 5), wit = -1; for (int i = 0; i < ho.rows(); i++) if (ho.get(i, 0).equals(R(16609))) wit = ho.get(i, 1).numerator().intValue();
        t.row(6648, 0, redC); t.row(6649, 1, 1, 1, 1, 1, 1, 1, 1); t.row(6649, 2, 1, 1, 1, 0, 1, 1, 0);
        int emitted = 0, fromBott = 0; for (int k = 0; k <= 3; k++) { long[] b = bott(new long[]{k, k, 0, 0, 0}); emitted++; fromBott++; t.row(6650, k, b[0] * b[1], b[0], b[2]); }
        for (int k = 1; k <= 4; k++) { long[] b = bott(new long[]{-k, -k, 0, 0, 0}); t.row(16650, k, b[0] * b[1]); }
        t.row(6651, 0, 0, 1); t.row(6652, 2); t.row(6653, emitted, fromBott, 0);
        // Hom(N, Q) with Q the tautological sub (weight (0,-1 | ...)) and N = C^5 / Q (dual weight (... | 1,0,0)): Bott on (0,-1,1,0,0) gives cohomology in degree #inversions = 1 of dimension 1
        long[] e1 = bott(new long[]{0, -1, 1, 0, 0}); t.row(6654, e1[2], e1[1], 1, 0, 1); t.row(6655, 0); t.row(6656, 0, wit); t.row(6657, 0); t.row(6658, 1); t.row(6659, 6, 0);
        t.row(6661, 9, 7); t.row(6662, 1); t.row(6664, 3); return t.matrix(); }); }
}
