package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 73 carriers on the bi-Cayley triple W = O_C^2 (Blocks C, D, E). Infrastructure only in this section (section 0.8 of the Session 73 prompt
 * allows carriers and invariants before the pre-registration commit): the Peirce frame of e1, the pair orbit square, the native Yukawa trilinear and
 * the k-invariant hermitian forms. Functionals are evaluated in {@link Session73Selection} after the pre-registration commit.
 */
public final class Session73Pairs {
    private Session73Pairs() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }

    /** Frame and forms. */
    static final class Frame {
        final BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get();
        final Session71StructuralChain.Chain h = Session71StructuralChain.chain();
        final JordanPairStructure p = c.pair;
        final RationalComplex[] e1 = c.e1, e2 = c.e2;
        final RationalComplex[] f1 = ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1, -1), mathematics.numbers.Bioctonion.ZERO);
        final RationalComplex[][] gram = c.gram, gramInv;
        final List<RationalComplex[][]> kA, so10A; final RationalComplex[][] HA, HAinv;
        Frame() {
            gramInv = Session72Selection.inverse(gram);
            kA = Session71StructuralChain.onA0(c.k); so10A = Session71StructuralChain.onA0(h.so10);
            HA = invariantForm(kA); HAinv = Session72Selection.inverse(HA);
        }
    }
    private static volatile Frame frame;
    static Frame frame() { Frame f = frame; if (f == null) { synchronized (Session73Pairs.class) { if (frame == null) frame = new Frame(); f = frame; } } return f; }

    /** Positive-definite hermitian H on C^n with X^H H + H X = 0 for all X (unique up to scale if the action is irreducible); normalised H[0][0]... first nonzero diagonal = 1. */
    static RationalComplex[][] invariantForm(List<RationalComplex[][]> ops) {
        int n = ops.get(0).length; // real unknowns: H hermitian -> n real diagonals + n(n-1) real off-diagonal parts
        List<int[]> var = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { var.add(new int[]{i, j, 0}); if (i != j) var.add(new int[]{i, j, 1}); }
        int nv = var.size(); List<Rational[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) {
            // (X^H H + H X)_{ab} = sum_k conj(X_ka) H_kb + H_ak X_kb
            for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { Rational[] re = zeros(nv), im = zeros(nv);
                for (int t = 0; t < nv; t++) { int[] v = var.get(t); RationalComplex[][] E = basisHerm(n, v); RationalComplex s = Qi.ZERO;
                    for (int k = 0; k < n; k++) { if (!Qi.isZero(E[k][b])) s = s.add(X[k][a].conjugate().multiply(E[k][b])); if (!Qi.isZero(E[a][k])) s = s.add(E[a][k].multiply(X[k][b])); }
                    re[t] = s.real; im[t] = s.imaginary; }
                rows.add(re); rows.add(im); } }
        List<Rational[]> ns = mathematics.jordan.RationalEchelon.nullspace(rows, nv); if (ns.isEmpty()) throw MathFailure.undefined("no invariant hermitian form");
        Rational[] v = ns.get(0); RationalComplex[][] H = Qi.zero(n, n); for (int t = 0; t < nv; t++) if (v[t].signum() != 0) H = Qi.add(H, Qi.scale(basisHerm(n, var.get(t)), v[t]));
        if (H[0][0].real.signum() < 0) H = Qi.scale(H, R(-1)); return H;
    }
    static RationalComplex[][] basisHerm(int n, int[] v) { RationalComplex[][] E = Qi.zero(n, n); int i = v[0], j = v[1];
        if (i == j) E[i][i] = Qi.ONE; else if (v[2] == 0) { E[i][j] = Qi.ONE; E[j][i] = Qi.ONE; } else { E[i][j] = Qi.I; E[j][i] = Qi.I.negate(); } return E; }
    static Rational[] zeros(int n) { Rational[] z = new Rational[n]; Arrays.fill(z, Rational.ZERO); return z; }

    // ------------------------------------------------------------------ Albert embedding and the native trilinear
    static RationalComplex traceC(RationalComplex[] x) { return x[0].add(x[1]).add(x[2]); }
    /** Polarised Freudenthal cross product X x Y = 2 X o Y - T(X) Y - T(Y) X + (T(X) T(Y) - T(X o Y)) 1 on the complexified Albert algebra. */
    static RationalComplex[] cross(RationalComplex[] X, RationalComplex[] Y) {
        RationalComplex[] xy = Session71StructuralChain.jordanC(X, Y); RationalComplex tx = traceC(X), ty = traceC(Y);
        RationalComplex[] o = Qi.sub(Qi.sub(Qi.scale(xy, Qi.of(R(2))), Qi.scale(Y, tx)), Qi.scale(X, ty)); RationalComplex s = tx.multiply(ty).subtract(traceC(xy));
        o[0] = o[0].add(s); o[1] = o[1].add(s); o[2] = o[2].add(s); return o; }
    /** Native Yukawa trilinear Phi(x, y, a) = T((X x Y) o A) on W x W x A0 (X, Y = images of x, y in the 27, A = embedding of a). */
    static RationalComplex phi(RationalComplex[] x, RationalComplex[] y, RationalComplex[] a) {
        RationalComplex[] X = ExceptionalJordanPairs.biCayleyToAlbert(x), Y = ExceptionalJordanPairs.biCayleyToAlbert(y), A = Session71StructuralChain.embedA0(a);
        return traceC(Session71StructuralChain.jordanC(cross(X, Y), A)); }
    /** Phi as a tensor Phi[i][j][r] on the standard bases (symmetric in i, j). */
    static RationalComplex[][][] phiTensor() { return PHI.get(); }
    private static final Lazy<RationalComplex[][][]> PHI = new Lazy<>(() -> { int n = 16; RationalComplex[][][] t = new RationalComplex[n][n][10];
        for (int i = 0; i < n; i++) for (int j = i; j < n; j++) for (int r = 0; r < 10; r++) { t[i][j][r] = phi(Qi.unit(n, i), Qi.unit(n, j), Qi.unit(10, r)); t[j][i][r] = t[i][j][r]; } return t; });
    static final class Lazy<T> { private final java.util.function.Supplier<T> s; private volatile T v; Lazy(java.util.function.Supplier<T> s) { this.s = s; } T get() { T x = v; if (x == null) { synchronized (this) { if (v == null) v = s.get(); x = v; } } return x; } }
    /** Defects of so(10)-invariance of Phi: #(generator, i, j, r) with sum Phi(X e_i, e_j, e_r) + Phi(e_i, X e_j, e_r) + Phi(e_i, e_j, X_A e_r) != 0. */
    static int invarianceDefects(List<RationalComplex[][]> opsW, List<RationalComplex[][]> opsA) {
        RationalComplex[][][] t = phiTensor(); int bad = 0;
        for (int g = 0; g < opsW.size(); g++) { RationalComplex[][] X = opsW.get(g), XA = opsA.get(g);
            for (int i = 0; i < 16; i++) for (int j = i; j < 16; j++) for (int r = 0; r < 10; r++) { RationalComplex s = Qi.ZERO;
                for (int k = 0; k < 16; k++) { if (!Qi.isZero(X[k][i])) s = s.add(X[k][i].multiply(t[k][j][r])); if (!Qi.isZero(X[k][j])) s = s.add(X[k][j].multiply(t[i][k][r])); }
                for (int k = 0; k < 10; k++) if (!Qi.isZero(XA[k][r])) s = s.add(XA[k][r].multiply(t[i][j][k]));
                if (!Qi.isZero(s)) bad++; } }
        return bad; }
    /** T_s : W -&gt; A0* , (T_s)[r][i] = Phi(e_i, s, e_r). */
    static RationalComplex[][] Tmat(RationalComplex[] s) { RationalComplex[][][] t = phiTensor(); RationalComplex[][] T = Qi.zero(10, 16);
        for (int r = 0; r < 10; r++) for (int i = 0; i < 16; i++) { RationalComplex z = Qi.ZERO; for (int j = 0; j < 16; j++) if (!Qi.isZero(s[j])) z = z.add(t[i][j][r].multiply(s[j])); T[r][i] = z; } return T; }
    /** Y_h : W -&gt; W*, (Y_h)[j][i] = Phi(e_i, e_j, h). */
    static RationalComplex[][] Ymat(RationalComplex[] hA) { RationalComplex[][][] t = phiTensor(); RationalComplex[][] Y = Qi.zero(16, 16);
        for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { RationalComplex z = Qi.ZERO; for (int r = 0; r < 10; r++) if (!Qi.isZero(hA[r])) z = z.add(t[i][j][r].multiply(hA[r])); Y[j][i] = z; } return Y; }
    /** Hilbert adjoint of a map (V, G_V) -&gt; (U, G_U): A^dag = G_V^{-1} A^H G_U. */
    static RationalComplex[][] adj(RationalComplex[][] A, RationalComplex[][] GVinv, RationalComplex[][] GU) { return Qi.mul(GVinv, Qi.mul(Qi.adjoint(A), GU)); }
    /** T_s^dag T_s as an operator on W (forms: gram on W, HA^{-1} on A0*). */
    static RationalComplex[][] TT(RationalComplex[] s) { Frame F = frame(); RationalComplex[][] T = Tmat(s); return Qi.mul(adj(T, F.gramInv, F.HAinv), T); }
    /** Y_h^dag Y_h on W (forms: gram on W, gram^{-1} on W*). */
    static RationalComplex[][] YY(RationalComplex[] hA) { Frame F = frame(); RationalComplex[][] Y = Ymat(hA); return Qi.mul(adj(Y, F.gramInv, F.gramInv), Y); }

    // ------------------------------------------------------------------ pair orbit square
    /** Rational trigonometric point (c, s) = ((1 - t^2)/(1 + t^2), 2t/(1 + t^2)). */
    static Rational[] cs(Rational t) { Rational d = Rational.ONE.add(t.multiply(t)); return new Rational[]{Rational.ONE.subtract(t.multiply(t)).divide(d), t.multiply(R(2)).divide(d)}; }
    /** Second colinear corner v = (-i e_2 + e_3)/2 in the first octonion slot: a unit rank-1 tripotent in V1(e1) inter V0(e2). */
    static RationalComplex[] vCorner() { RationalComplex[] v = Qi.zeros(16); v[2] = Qi.I.negate().multiply(C(R(1, 2))); v[3] = C(R(1, 2)); return v; }
    /** Orthogonal corner w = 2 {e2, e1, v} (in V0(e1) inter V1(e2) inter V1(v)): the fourth vertex of the quadrangle (e1, e2, w, v). */
    static RationalComplex[] wCorner() { Frame F = frame(); return Qi.scale(F.p.herm(F.e2, F.e1, vCorner()), C(R(2))); }
    /** Point of the pair square y(c1, s1, c2, s2) = c1 c2 e1 + s1 c2 e2 + c1 s2 v + sigma s1 s2 w. */
    static RationalComplex[] square(Rational c1, Rational s1, Rational c2, Rational s2, RationalComplex sigma) { Frame F = frame();
        RationalComplex[] y = Qi.scale(F.e1, C(c1.multiply(c2))); y = Qi.add(y, Qi.scale(F.e2, C(s1.multiply(c2)))); y = Qi.add(y, Qi.scale(vCorner(), C(c1.multiply(s2)))); y = Qi.add(y, Qi.scale(wCorner(), sigma.multiply(C(s1.multiply(s2))))); return y; }
    /** Phases sigma in {1, -1, i, -i} for which y(3/5, 4/5, 4/5, 3/5) is a tripotent ({y, y, y} = y); the square is defined with the unique one (computed: +1). */
    static List<RationalComplex> squarePhases() { Rational[] a = cs(R(1, 2)), b = cs(R(1, 3)); List<RationalComplex> o = new ArrayList<>();
        for (RationalComplex sg : new RationalComplex[]{Qi.ONE, Qi.ONE.negate(), Qi.I, Qi.I.negate()}) { RationalComplex[] y = square(a[0], a[1], b[0], b[1], sg); if (Qi.equal(frame().p.herm(y, y, y), y)) o.add(sg); } return o; }
    /** The four quadrangle labels Omega = (e1, e2, v, w) used by the finite path actions. */
    static RationalComplex[][] omega() { Frame F = frame(); return new RationalComplex[][]{F.e1, F.e2, vCorner(), wCorner()}; }
    /** Peirce components (V2, V1, V0) of y relative to e1. */
    static RationalComplex[][] peirce(RationalComplex[] y) { BiCayleyStandardModelChain c = frame().c; return new RationalComplex[][]{Qi.apply(c.peirce1.p1, y), Qi.apply(c.peirce1.pHalf, y), Qi.apply(c.peirce1.p0, y)}; }
    // ------------------------------------------------------------------ pre-registered pair functionals (definitions; evaluated only after the prereg commit)
    /** PR-P7-2 / PR-P8-2: tau_A(x, y) = |G(x, y)|^2 / (G(x, x) G(y, y)) with G the trace form (gram). */
    static Rational tauA(RationalComplex[] x, RationalComplex[] y) { RationalComplex[][] g = frame().gram; RationalComplex xy = JordanPairStructure.form(g, x, y);
        return xy.multiply(xy.conjugate()).real.divide(JordanPairStructure.form(g, x, x).real.multiply(JordanPairStructure.form(g, y, y).real)); }
    /** PR-P7-3 / PR-P8-3: tau_B(x, y) = tr(D(x, x) D(y, y)) / tr(D(x, x)^2) (D = hermitian triple operator). */
    static Rational tauB(RationalComplex[] x, RationalComplex[] y) { JordanPairStructure p = frame().p; RationalComplex[][] dx = p.hermD(x, x), dy = p.hermD(y, y);
        RationalComplex num = Qi.trace(Qi.mul(dx, dy)), den = Qi.trace(Qi.mul(dx, dx)); if (num.imaginary.signum() != 0 || den.imaginary.signum() != 0) throw MathFailure.undefined("non-real tau_B"); return num.real.divide(den.real); }
    /** PR-P9-2: L_A = tau_A^2 / 2 (Session 70 CFS-type Lagrangian on the projector correlation). */
    static Rational lagA(RationalComplex[] x, RationalComplex[] y) { Rational t = tauA(x, y); return t.multiply(t).divide(R(2)); }
    /** PR-P9-3: CFS spectral Lagrangian L_B = tr(A^2) - (1/16) tr(A)^2 for the closed chain A = F(x) F(y), F(z) = D(z, z) / tr(D(z, z)) * 16 / rank-normalised. */
    static Rational lagB(RationalComplex[] x, RationalComplex[] y) { JordanPairStructure p = frame().p; RationalComplex[][] fx = normalised(p.hermD(x, x)), fy = normalised(p.hermD(y, y));
        RationalComplex[][] A = Qi.mul(fx, fy); RationalComplex a2 = Qi.trace(Qi.mul(A, A)), a1 = Qi.trace(A); RationalComplex l = a2.subtract(a1.multiply(a1).multiply(C(R(1, 16))));
        if (l.imaginary.signum() != 0) throw MathFailure.undefined("non-real L_B"); return l.real; }
    static RationalComplex[][] normalised(RationalComplex[][] d) { RationalComplex t = Qi.trace(d); return Qi.scale(d, C(R(16)).divide(t)); }
    /** PR-SH-1 relation term: P_SH(x, y) = Tr(T_x^dag T_x T_y^dag T_y) (spectral-action quartic cross term, coefficient 4 f0 &gt; 0). */
    static Rational pSH(RationalComplex[] x, RationalComplex[] y) { RationalComplex z = Qi.trace(Qi.mul(TT(x), TT(y))); if (z.imaginary.signum() != 0) throw MathFailure.undefined("non-real P_SH"); return z.real; }
    /** Relation class of two labels in Omega: 2 identical, 1 colinear (Peirce-1), 0 orthogonal (Peirce-0). */
    static int relation(RationalComplex[] x, RationalComplex[] y) { JordanTripleAnalysis.Peirce pe = JordanTripleAnalysis.peirce(frame().p, x);
        if (Qi.equal(Qi.apply(pe.p1, y), y)) return 2; if (Qi.equal(Qi.apply(pe.pHalf, y), y)) return 1; if (Qi.equal(Qi.apply(pe.p0, y), y)) return 0; return -1; }
}
