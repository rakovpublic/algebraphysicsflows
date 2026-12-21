package mathematics.linear;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.calculus.PolynomialMap;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.*;

/**
 * An actual nonlinear residual F(x, lambda) : V x Q -> W with exact rational polynomial components (variables x_1..x_n, lambda last), carried together with its linearisation
 * {@link EquivariantOperatorFamily}. Regularity is POLYNOMIAL, or TAYLOR[k] for an analytic residual given by its exact Taylor polynomial to order k (remainder O(|x|^(k+1)) declared).
 * Validity: dim V = n; F(0, lambda) = 0 identically; the x-linear part of F equals L(lambda) coefficient by coefficient; Gamma-equivariance F(rho_V(s) x, lambda) = rho_W(s) F(x, lambda)
 * as a polynomial identity for every generator s. Lyapunov-Schmidt and branching operations accept only this carrier (operator-only data give REDUCTION_LINEAR_ONLY).
 */
public final class EquivariantEquationFamily implements Serializable {
    private static final long serialVersionUID = 1L;
    public final EquivariantOperatorFamily linear; final List<MultivariatePolynomial> F; public final String regularity; private final String invalidReason;
    public EquivariantEquationFamily(EquivariantOperatorFamily linear, List<MultivariatePolynomial> F, String regularity) { this.linear = Objects.requireNonNull(linear); this.F = Collections.unmodifiableList(new ArrayList<>(F)); this.regularity = Objects.requireNonNull(regularity); invalidReason = check(); }
    public int n() { return linear.dimV; }
    private String check() { if (!EquivariantOperatorFamily.isValid(linear)) return "linearisation invalid: " + linear.invalidReason(); int n = n(); if (F.size() != linear.dimW) return "one component per dimension of W";
        if (!(regularity.equals("POLYNOMIAL") || regularity.matches("TAYLOR\\[[1-9]\\]"))) return "regularity must be POLYNOMIAL or TAYLOR[k]";
        for (MultivariatePolynomial f : F) { if (f.variableCount() != n + 1) return "components need n + 1 variables (x_1..x_n, lambda)";
            for (List<Integer> e : f.coefficients().keySet()) { int xd = 0; for (int i = 0; i < n; i++) xd += e.get(i); if (xd == 0) return "F(0, lambda) != 0"; } }
        for (int i = 0; i < F.size(); i++) { Map<String, Rational> lin = new HashMap<>(); for (Map.Entry<List<Integer>, Rational> t : F.get(i).coefficients().entrySet()) { List<Integer> e = t.getKey(); int xd = 0, j = -1; for (int a = 0; a < n; a++) { xd += e.get(a); if (e.get(a) > 0) j = a; } if (xd == 1) lin.put(j + ":" + e.get(n), t.getValue()); }
            for (int j = 0; j < n; j++) for (int k = 0; k <= Math.max(linear.degree(), maxLambda(lin)); k++) { Rational want = k <= linear.degree() ? linear.coeffs.get(k)[i][j] : Rational.ZERO; Rational got = lin.getOrDefault(j + ":" + k, Rational.ZERO); if (!want.equals(got)) return "D_xF(0, lambda) != L(lambda) at (" + i + ", " + j + ", lambda^" + k + ")"; } }
        for (int s : linear.gens) { Rational[][] rv = linear.repV.get(s), rw = linear.repW.get(s); MultivariatePolynomial[] sub = new MultivariatePolynomial[n + 1];
            for (int a = 0; a < n; a++) { MultivariatePolynomial p = MultivariatePolynomial.constant(n + 1, Rational.ZERO); for (int b = 0; b < n; b++) if (rv[a][b].signum() != 0) p = p.add(MultivariatePolynomial.variable(n + 1, b).scale(rv[a][b])); sub[a] = p; }
            sub[n] = MultivariatePolynomial.variable(n + 1, n); PolynomialMap S = new PolynomialMap(sub);
            for (int i = 0; i < F.size(); i++) { MultivariatePolynomial lhs = F.get(i).substitute(S), rhs = MultivariatePolynomial.constant(n + 1, Rational.ZERO); for (int j = 0; j < F.size(); j++) if (rw[i][j].signum() != 0) rhs = rhs.add(F.get(j).scale(rw[i][j])); if (!lhs.equals(rhs)) return "NOT_EQUIVARIANT: F(rho_V(g) x) != rho_W(g) F(x)"; } }
        return null; }
    static int maxLambda(Map<String, Rational> lin) { int m = 0; for (String k : lin.keySet()) m = Math.max(m, Integer.parseInt(k.split(":")[1])); return m; }
    public static boolean isValid(EquivariantEquationFamily e) { return e != null && e.invalidReason == null; }
    public String invalidReason() { return invalidReason; }
    public List<MultivariatePolynomial> components() { return F; }
    public int order() { return regularity.equals("POLYNOMIAL") ? Integer.MAX_VALUE : Integer.parseInt(regularity.substring(7, regularity.length() - 1)); }
    public String hash() { StringBuilder b = new StringBuilder(linear.hash()).append('|').append(regularity); for (MultivariatePolynomial f : F) b.append('|').append(f.coefficients().toString()); return EquivariantOperatorFamily.sha(b.toString()); }
}
