package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/**
 * Session 97 (T7601-T7604): chi(t) on a comoving Kasner box l_i = l0_i t^{p_i} with constant comoving content (formal R-ENT form chi = 4 G S / A).
 * With t = s^D (D a common denominator) A(s) = 2 sum_i prod_{j != i} l0_j s^{D (1 - p_i)} is a polynomial with positive coefficients and positive exponents: strictly increasing,
 * A(0+) = 0, so chi = 1 has a unique root; the root is bracketed exactly in s.
 */
public final class TriggerTimeResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final Rational[] p, l0; public final int denominator; public final int[] areaExponents; public final Rational[] areaCoefficients; public final boolean strictlyIncreasing, uniqueRoot;
    public final Rational sLow, sHigh; public final int shortestAtLow, shortestAtHigh; public final int[] asymptoticShortest; public final boolean finiteTimeDiffersFromAsymptotic;
    TriggerTimeResult(String op, DerivationProvenance pv, String st, List<String> a, List<String> q, Rational[] p, Rational[] l0, int den, int[] ex, Rational[] co, boolean inc, Rational lo, Rational hi, int sl, int sh, int[] asym) {
        super(op, pv, st, a, q); this.p = p; this.l0 = l0; this.denominator = den; this.areaExponents = ex; this.areaCoefficients = co; this.strictlyIncreasing = inc; this.uniqueRoot = inc; this.sLow = lo; this.sHigh = hi;
        this.shortestAtLow = sl; this.shortestAtHigh = sh; this.asymptoticShortest = asym; boolean in = false; for (int x : asym) in |= x == sl; this.finiteTimeDiffersFromAsymptotic = !in; }
    public static boolean isValid(TriggerTimeResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && strictlyIncreasing && sLow.compareTo(sHigh) < 0 && sLow.signum() > 0 && status().startsWith("TRIGGER_TIME_UNDERDETERMINED"); }
    @Override protected void body(TypedJson j) { j.rr("p", p).rr("l0", l0).i("denominator", denominator).ii("area_exponents", areaExponents).rr("area_coefficients", areaCoefficients).z("strictly_increasing", strictlyIncreasing)
            .z("unique_root", uniqueRoot).r("s_low", sLow).r("s_high", sHigh).i("shortest_at_low", shortestAtLow).i("shortest_at_high", shortestAtHigh).ii("asymptotic_shortest", asymptoticShortest)
            .z("finite_time_differs_from_asymptotic", finiteTimeDiffersFromAsymptotic); }
}
