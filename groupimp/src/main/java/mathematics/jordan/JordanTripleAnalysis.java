package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.AlbertJordanElement;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.io.Serializable;
import java.util.*;

/**
 * Session 69 (T2826-T2833, T2848-T2857, T2883-T2885): tripotents, Peirce projectors, Peirce multiplication rules, orthogonal frames and ranks for the
 * hermitian Jordan triple W = V- of a {@link JordanPairStructure}, plus the real Albert Jordan-algebra Peirce and rank certificates.
 * Normalisation: e is a tripotent iff [e,e,e] = e; then D(e,e) has eigenvalues 1, 1/2, 0 and
 * P1 = Q_e^2, P1/2 = 2(D(e,e) - Q_e^2), P0 = 1 - 2 D(e,e) + Q_e^2, where Q_e^2 = M conj(M) is complex linear although Q_e is antilinear.
 */
public final class JordanTripleAnalysis {
    private JordanTripleAnalysis() {}
    public static final Rational HALF = Rational.of(1, 2);

    public static boolean isTripotent(JordanPairStructure v, RationalComplex[] e) { return !Qi.isZero(e) && Qi.equal(v.herm(e, e, e), e); }

    /**
     * Real Albert idempotent test e o e = e (T2827), deliberately separate from the tripotent test [e,e,e] = e of the complex hermitian triple.
     * Complex coordinates are rejected with a typed SCALAR_FIELD failure: H3(O_Q) is a real (rational) form.
     */
    public static boolean isRealAlbertIdempotent(RationalComplex[] e) {
        if (e.length != 27) throw JordanPairStructure.failure(JordanPairStructure.Defect.DIMENSION, "Albert elements have 27 coordinates");
        Rational[] r = new Rational[27];
        for (int k = 0; k < 27; k++) { if (e[k].imaginary.signum() != 0) throw JordanPairStructure.failure(JordanPairStructure.Defect.SCALAR_FIELD, "e o e = e is tested in the real form H3(O_Q); coordinate " + k + " is not rational"); r[k] = e[k].real; }
        boolean zero = true; for (Rational q : r) if (q.signum() != 0) zero = false;
        return !zero && java.util.Arrays.equals(ExceptionalJordanPairs.jordan(r, r), r);
    }
    /** Exact Peirce decomposition of a tripotent. */
    public static final class Peirce implements Serializable {
        private static final long serialVersionUID = 1L;
        public final RationalComplex[] tripotent;
        public final RationalComplex[][] p1, pHalf, p0, d;
        public final int dim1, dimHalf, dim0;
        Peirce(RationalComplex[] e, RationalComplex[][] p1, RationalComplex[][] ph, RationalComplex[][] p0, RationalComplex[][] d) {
            this.tripotent = e.clone(); this.p1 = p1; this.pHalf = ph; this.p0 = p0; this.d = d;
            dim1 = Qi.rank(p1); dimHalf = Qi.rank(ph); dim0 = Qi.rank(p0);
        }
        public RationalComplex[][] projector(int twiceEigenvalue) { switch (twiceEigenvalue) { case 2: return p1; case 1: return pHalf; case 0: return p0; default: throw MathFailure.invalid("Peirce eigenvalue must be 0, 1/2 or 1"); } }
        public List<RationalComplex[]> basis(int twiceEigenvalue) { return Qi.image(projector(twiceEigenvalue)); }
        public boolean minimal() { return dim1 == 1; }
    }
    public static Peirce peirce(JordanPairStructure v, RationalComplex[] e) {
        if (!isTripotent(v, e)) throw JordanPairStructure.failure(JordanPairStructure.Defect.NOT_TRIPOTENT, "[e,e,e] != e");
        int n = v.tripleDimension();
        RationalComplex[][] d = v.hermD(e, e), q2 = v.quadraticSquared(e), id = Qi.identity(n);
        RationalComplex[][] two = Qi.scale(d, Rational.of(2));
        RationalComplex[][] p1 = q2, ph = Qi.scale(Qi.sub(d, q2), Rational.of(2)), p0 = Qi.add(Qi.sub(id, two), q2);
        return new Peirce(e, p1, ph, p0, d);
    }
    /** Exact projector identities: idempotent, mutually annihilating, complete, and D(e,e) P_i = i P_i. Returns number of failed identities. */
    public static int projectorDefects(Peirce p) {
        int bad = 0; RationalComplex[][][] ps = {p.p0, p.pHalf, p.p1}; Rational[] ev = {Rational.ZERO, HALF, Rational.ONE};
        int n = p.d.length;
        for (int i = 0; i < 3; i++) {
            if (!Qi.equal(Qi.mul(ps[i], ps[i]), ps[i])) bad++;
            if (!Qi.equal(Qi.mul(p.d, ps[i]), Qi.scale(ps[i], ev[i]))) bad++;
            for (int j = 0; j < 3; j++) if (i != j && !Qi.isZero(Qi.mul(ps[i], ps[j]))) bad++;
        }
        if (!Qi.equal(Qi.add(Qi.add(p.p0, p.pHalf), p.p1), Qi.identity(n))) bad++;
        return bad;
    }
    /** Peirce rules [W_i, W_j, W_k] in W_{i-j+k} (zero outside {0,1/2,1}) on all basis triples, plus [W_0,W_1,W]=[W_1,W_0,W]=0 (T2829). */
    public static long peirceRuleDefects(JordanPairStructure v, Peirce p) {
        List<List<RationalComplex[]>> b = Arrays.asList(p.basis(0), p.basis(1), p.basis(2));
        RationalComplex[][][] proj = {p.p0, p.pHalf, p.p1};
        long bad = 0;
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) for (int k = 0; k < 3; k++) {
            int target = i - j + k;
            for (RationalComplex[] x : b.get(i)) for (RationalComplex[] y : b.get(j)) for (RationalComplex[] z : b.get(k)) {
                RationalComplex[] t = v.herm(x, y, z);
                for (int l = 0; l < 3; l++) if (l != target && !Qi.isZero(Qi.apply(proj[l], t))) bad++;
                if (((i == 0 && j == 2) || (i == 2 && j == 0)) && !Qi.isZero(t)) bad++;
            }
        }
        return bad;
    }
    /** Orthogonality of tripotents: D(e,f) = D(f,e) = 0. */
    public static boolean orthogonal(JordanPairStructure v, RationalComplex[] e, RationalComplex[] f) { return Qi.isZero(v.hermD(e, f)) && Qi.isZero(v.hermD(f, e)); }
    /**
     * Exact frame certificate (T2829): the supplied tripotents are pairwise orthogonal minimal tripotents, and the Peirce-0 space of
     * their sum is zero, so the frame cannot be extended; its length is the rank of W.
     */
    public static int[] frameCertificate(JordanPairStructure v, List<RationalComplex[]> frame) {
        int minimal = 0, orth = 1; RationalComplex[] sum = Qi.zeros(v.tripleDimension());
        for (int a = 0; a < frame.size(); a++) {
            if (peirce(v, frame.get(a)).minimal()) minimal++;
            for (int b = a + 1; b < frame.size(); b++) if (!orthogonal(v, frame.get(a), frame.get(b))) orth = 0;
            sum = Qi.add(sum, frame.get(a));
        }
        Peirce s = peirce(v, sum);
        return new int[]{frame.size(), minimal, orth, s.dim0, s.dim1, s.dimHalf};
    }

    // ---------- real Albert Jordan algebra ----------
    /** Dimensions of the eigenspaces 0, 1/2, 1 of L_e for the real diagonal idempotent E_kk, plus the minimal-polynomial check (T2848). */
    public static int[] realAlbertPeirce(int k) {
        if (k < 0 || k > 2) throw MathFailure.invalid("Diagonal index must be 0, 1 or 2");
        Rational[][] l = new Rational[27][27];
        Rational[] e = ExceptionalJordanPairs.unitVec(27, k);
        for (int j = 0; j < 27; j++) { Rational[] c = ExceptionalJordanPairs.jordan(e, ExceptionalJordanPairs.unitVec(27, j)); for (int i = 0; i < 27; i++) l[i][j] = c[i]; }
        int[] dims = new int[3]; Rational[] ev = {Rational.ZERO, HALF, Rational.ONE};
        for (int t = 0; t < 3; t++) { Rational[][] m = new Rational[27][27]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) m[i][j] = i == j ? l[i][j].subtract(ev[t]) : l[i][j]; dims[t] = 27 - new mathematics.linear.RationalMatrix(m).rank(); }
        // L_e (L_e - 1/2)(L_e - 1) = 0 exactly
        Rational[][] a = l, b = shift(l, HALF), c = shift(l, Rational.ONE);
        boolean minpoly = isZero(JordanPairStructure.mul(JordanPairStructure.mul(a, b), c));
        return new int[]{dims[0], dims[1], dims[2], minpoly ? 1 : 0};
    }
    private static Rational[][] shift(Rational[][] a, Rational s) { Rational[][] o = new Rational[a.length][]; for (int i = 0; i < a.length; i++) { o[i] = a[i].clone(); o[i][i] = o[i][i].subtract(s); } return o; }
    private static boolean isZero(Rational[][] a) { for (Rational[] r : a) for (Rational x : r) if (x.signum() != 0) return false; return true; }
    /**
     * Rank-three certificate for the Albert algebra (T2856): the homogeneous cubic map x -> x^3 - t x^2 + S x - N 1 (native cubicResidual)
     * vanishes identically, proved by its full trilinear polarisation vanishing on every basis triple (with repetition); and the element
     * diag(0,1,2) has the independent powers 1, x, x^2, so the generic minimal polynomial has degree exactly 3.
     */
    public static int[] albertRankCertificate() {
        long triples = 0, bad = 0;
        for (int i = 0; i < 27; i++) for (int j = i; j < 27; j++) for (int k = j; k < 27; k++) {
            triples++;
            Rational[] x = ExceptionalJordanPairs.unitVec(27, i), y = ExceptionalJordanPairs.unitVec(27, j), z = ExceptionalJordanPairs.unitVec(27, k);
            Rational[] p = cubic(sum(x, y, z)); p = sub(p, cubic(sum(x, y))); p = sub(p, cubic(sum(x, z))); p = sub(p, cubic(sum(y, z)));
            p = add(p, cubic(x)); p = add(p, cubic(y)); p = add(p, cubic(z));
            for (Rational r : p) if (r.signum() != 0) { bad++; break; }
        }
        Rational[] g = ExceptionalJordanPairs.unitVec(27, 1); g[2] = Rational.of(2);
        Rational[] one = new Rational[27]; Arrays.fill(one, Rational.ZERO); one[0] = one[1] = one[2] = Rational.ONE;
        int deg = RationalEchelon.rank(Arrays.asList(one, g, ExceptionalJordanPairs.jordan(g, g)), 27);
        return new int[]{(int) triples, (int) bad, deg};
    }
    private static Rational[] cubic(Rational[] x) { return vec(new AlbertJordanElement(new RationalVector(x)).cubicResidual().coordinates()); }
    private static Rational[] vec(RationalVector v) { Rational[] o = new Rational[v.dimension()]; for (int i = 0; i < o.length; i++) o[i] = v.get(i); return o; }
    private static Rational[] sum(Rational[]... v) { Rational[] o = new Rational[v[0].length]; Arrays.fill(o, Rational.ZERO); for (Rational[] w : v) o = add(o, w); return o; }
    private static Rational[] add(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    private static Rational[] sub(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }
    /** Coordinates (indices) of the Peirce-0 subalgebra of E_kk: the 2x2 Hermitian corner H2(O) (dimension 10). */
    public static int[] peirceZeroCorner(int k) {
        int[][] corner = {{1, 2, 19}, {0, 2, 11}, {0, 1, 3}};
        int[] c = corner[k]; int[] o = new int[10]; o[0] = c[0]; o[1] = c[1]; for (int a = 0; a < 8; a++) o[2 + a] = c[2] + a; return o;
    }
    /**
     * Rank-two certificate for the Peirce-0 corner J0 = H2(O) of E_kk (T2851): J0 is closed under the product, and the quadratic map
     * x -> x^2 - t(x) x + n(x) 1_0 (t = sum of the two diagonal entries, n = product of diagonal entries minus the octonion norm) vanishes,
     * proved by its symmetric polarisation on every basis pair; diag gives degree exactly 2.
     */
    public static int[] peirceZeroRankCertificate(int k) {
        int[] idx = peirceZeroCorner(k); int bad = 0, closed = 1, pairs = 0;
        Set<Integer> inside = new HashSet<>(); for (int i : idx) inside.add(i);
        Rational[] unit0 = new Rational[27]; Arrays.fill(unit0, Rational.ZERO); unit0[idx[0]] = unit0[idx[1]] = Rational.ONE;
        for (int a = 0; a < 10; a++) for (int b = a; b < 10; b++) {
            pairs++;
            Rational[] x = ExceptionalJordanPairs.unitVec(27, idx[a]), y = ExceptionalJordanPairs.unitVec(27, idx[b]);
            Rational[] xy = ExceptionalJordanPairs.jordan(x, y);
            for (int t = 0; t < 27; t++) if (xy[t].signum() != 0 && !inside.contains(t)) closed = 0;
            // polarisation of q(x) = x^2 - t(x)x + n(x)1: B(x,y) = 2 x.y - t(x)y - t(y)x + 2 n(x,y) 1, n(x,y) symmetric bilinear
            Rational[] bxy = add(xy, xy); bxy = sub(bxy, scale(y, tr0(x, idx))); bxy = sub(bxy, scale(x, tr0(y, idx))); bxy = add(bxy, scale(unit0, Rational.of(2).multiply(n0(x, y, idx))));
            for (Rational r : bxy) if (r.signum() != 0) { bad++; break; }
        }
        Rational[] g = ExceptionalJordanPairs.unitVec(27, idx[0]); g[idx[1]] = Rational.of(2);
        int deg = RationalEchelon.rank(Arrays.asList(unit0, g), 27);
        Rational[] g2 = ExceptionalJordanPairs.jordan(g, g);
        int deg3 = RationalEchelon.rank(Arrays.asList(unit0, g, g2), 27);
        return new int[]{pairs, bad, closed, deg, deg3};
    }
    private static Rational[] scale(Rational[] a, Rational s) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s); return o; }
    private static Rational tr0(Rational[] x, int[] idx) { return x[idx[0]].add(x[idx[1]]); }
    /** Polar form of n(x) = x_b x_c - |z|^2 on the corner: n(x,y) = (x_b y_c + y_b x_c)/2 - <z_x, z_y>. */
    private static Rational n0(Rational[] x, Rational[] y, int[] idx) {
        Rational s = x[idx[0]].multiply(y[idx[1]]).add(y[idx[0]].multiply(x[idx[1]])).multiply(HALF);
        for (int a = 2; a < 10; a++) s = s.subtract(x[idx[a]].multiply(y[idx[a]]));
        return s;
    }
}
