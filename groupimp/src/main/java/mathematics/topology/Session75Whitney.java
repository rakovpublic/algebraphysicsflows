package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/**
 * Session 75 T3826 ({@code CCDRFinitePath.whitney-provenance-75}): the repository Whitney machinery (Session68Derivation.whitneyLocal, Session 63/68 scalar cochains)
 * restricted to 0-forms is the affine / barycentric (P1 Lagrange) interpolation. This certifies what the existing code computes; the provenance audit
 * (tools/session75/provenance75.py) establishes separately that no registered operation applies it to P7 rank-one selector labels before Session 74 PR-P7-LIN.
 */
public final class Session75Whitney {
    private Session75Whitney() {}

    /**
     * Input [n] (simplex dimension 1..4). Row [3826, n, #vertices, flag(whitneyLocal(C, 0) = (1 + delta_ij) / ((n + 1)(n + 2)) for the standard simplex gradient Gram C:
     * the Whitney 0-form mass is the barycentric P1 mass), flag(same for a second, non-isometric simplex), trace of the local 0-form mass, flag(sum of all entries = 1: partition of unity)].
     */
    public static RationalMatrix whitneyProvenance75(RationalVector v) {
        if (v.dimension() != 1) throw MathFailure.invalid("Supply [n]"); int n = v.get(0).numerator().intValueExact(); if (n < 1 || n > 4) throw MathFailure.invalid("n in 1..4");
        Rational[][] C1 = gram(n, 1), C2 = gram(n, 3); Rational[][] M1 = Session68Derivation.whitneyLocal(C1, 0), M2 = Session68Derivation.whitneyLocal(C2, 0);
        Rational den = Rational.of((long) (n + 1) * (n + 2)); boolean b1 = true, b2 = true; Rational tr = Rational.ZERO, sum = Rational.ZERO;
        for (int i = 0; i <= n; i++) for (int j = 0; j <= n; j++) { Rational e = Rational.of(i == j ? 2 : 1).divide(den); b1 &= M1[i][j].equals(e); b2 &= M2[i][j].equals(e); sum = sum.add(M1[i][j]); if (i == j) tr = tr.add(M1[i][i]); }
        Rational[][] out = {{Rational.of(3826), Rational.of(n), Rational.of(n + 1), b1 ? Rational.ONE : Rational.ZERO, b2 ? Rational.ONE : Rational.ZERO, tr, sum.equals(Rational.ONE) ? Rational.ONE : Rational.ZERO}};
        return new RationalMatrix(out);
    }
    /** Gradient Gram of the barycentric coordinates of a simplex whose edge vectors from vertex 0 are s * e_1, e_2, ..., e_n (s = 1: standard simplex). */
    static Rational[][] gram(int n, int s) { Rational[][] C = new Rational[n + 1][n + 1]; Rational[] w = new Rational[n + 1]; w[0] = null; for (int i = 1; i <= n; i++) w[i] = i == 1 ? Rational.of(1, (long) s * s) : Rational.ONE;
        for (int i = 1; i <= n; i++) for (int j = 1; j <= n; j++) C[i][j] = i == j ? w[i] : Rational.ZERO; Rational all = Rational.ZERO;
        for (int j = 1; j <= n; j++) { C[0][j] = w[j].negate(); C[j][0] = w[j].negate(); all = all.add(w[j]); } C[0][0] = all; return C; }
}
