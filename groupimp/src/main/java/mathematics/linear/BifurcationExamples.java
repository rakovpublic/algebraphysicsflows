package mathematics.linear;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 98 (T7741-T7750): declared test families for EquivariantBifurcationAlgebra. The S_n standard family is the tied-cluster model of n equal Kasner axes (AD-196 tie equivariance):
 * permutation representation on Q^n, L(lambda) = -J + lambda (I - J) with J the averaging projector, and the S_n-equivariant quadratic F_i = L(lambda) x + x_i^2 - (1/n) sum_j x_j^2. It is a
 * DECLARED test geometry (gram = identity, DECLARED) and never a source datum.
 */
public final class BifurcationExamples {
    private BifurcationExamples() {}
    public static EquivariantOperatorFamily symmetricStandard(int n) { if (n < 2 || n > 5) throw MathFailure.invalid("2 <= n <= 5"); FiniteGroup g = FiniteGroup.symmetric(n); Rational[][] J = new Rational[n][n]; for (Rational[] x : J) Arrays.fill(x, Rational.of(1, n));
        return EquivariantOperatorFamily.permutation("S" + n + "-standard", g, Arrays.asList(ExactMatrices.scale(Rational.of(-1), J), ExactMatrices.sub(ExactMatrices.id(n), J)), ExactMatrices.id(n), "DECLARED"); }
    public static EquivariantEquationFamily symmetricStandardEquation(int n) { EquivariantOperatorFamily f = symmetricStandard(n); Rational[][] L0 = f.coefficient(0), L1 = f.coefficient(1); int v = n + 1; MultivariatePolynomial lam = MultivariatePolynomial.variable(v, n);
        List<MultivariatePolynomial> F = new ArrayList<>(); for (int i = 0; i < n; i++) { MultivariatePolynomial s = MultivariatePolynomial.constant(v, Rational.ZERO);
            for (int j = 0; j < n; j++) { MultivariatePolynomial xj = MultivariatePolynomial.variable(v, j); s = s.add(lam.multiply(xj).scale(L1[i][j])).add(xj.scale(L0[i][j])).add(xj.multiply(xj).scale(Rational.of(-1, n))); }
            MultivariatePolynomial xi = MultivariatePolynomial.variable(v, i); F.add(s.add(xi.multiply(xi))); }
        EquivariantEquationFamily e = new EquivariantEquationFamily(f, F, "POLYNOMIAL"); if (!EquivariantEquationFamily.isValid(e)) throw MathFailure.invalid(e.invalidReason()); return e; }
    /** Linear-only equation (no nonlinear terms): used for families without a native nonlinear equation. */
    public static EquivariantEquationFamily linearEquation(EquivariantOperatorFamily f) { int n = f.dimV, v = n + 1; MultivariatePolynomial lam = MultivariatePolynomial.variable(v, n); List<MultivariatePolynomial> F = new ArrayList<>();
        for (int i = 0; i < f.dimW; i++) { MultivariatePolynomial s = MultivariatePolynomial.constant(v, Rational.ZERO); MultivariatePolynomial pw = MultivariatePolynomial.constant(v, Rational.ONE);
            for (int k = 0; k <= f.degree(); k++) { Rational[][] Lk = f.coefficient(k); for (int j = 0; j < n; j++) s = s.add(pw.multiply(MultivariatePolynomial.variable(v, j)).scale(Lk[i][j])); pw = pw.multiply(lam); } F.add(s); }
        return new EquivariantEquationFamily(f, F, "POLYNOMIAL"); }
}
