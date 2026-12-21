package mathematics.topology;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.StructuralResults.NuTriggerBridgeResult;

import java.util.*;

/**
 * Concrete builder for the nu-trigger bridge (Session 98, section 3.4, T7788-T7795). Identities are verified as exact polynomial identities in Q[H, rho_m, G, pi, c, alpha, H_I^-2, nu]
 * (pi is a symbol). The numeric nu of OP11 is provenance only and never enters a trigger; bulk triggers (k > 4) use only a symbolic nu_bulk (AD-197).
 */
public final class RunningVacuumBridge {
    private RunningVacuumBridge() {}
    // variables: 0 H, 1 rho_m, 2 G, 3 pi, 4 c, 5 alpha, 6 iHI2 (= 1/H_I^2)
    static final int V = 7; static MultivariatePolynomial x(int i) { return MultivariatePolynomial.variable(V, i); } static MultivariatePolynomial k(long a, long b) { return MultivariatePolynomial.constant(V, Rational.of(a, b)); }
    /** Flat FLRW with dust and rho_vac(H) = C0 + c H^2 + alpha H^4/H_I^2 (C0 drifting on the bulk clock, held constant here): H^2 = (8 pi G/3) rho_tot and total conservation give dH/dt = -4 pi G rho_m.
     *  Then d rho_vac/dt = (2 c H + 4 alpha H^3/H_I^2) dH/dt = -3 nu_eff(H) H rho_m with nu_eff = (8 pi G/3)(c + 2 alpha H^2/H_I^2). Returns whether the identity holds exactly. */
    public static boolean exchangeIdentity() { MultivariatePolynomial H = x(0), rho = x(1), G = x(2), pi = x(3), c = x(4), al = x(5), ih = x(6);
        MultivariatePolynomial Hdot = k(-4, 1).multiply(pi).multiply(G).multiply(rho); MultivariatePolynomial rvDot = k(2, 1).multiply(c).multiply(H).add(k(4, 1).multiply(al).multiply(H).multiply(H).multiply(H).multiply(ih)).multiply(Hdot);
        MultivariatePolynomial nuEff = k(8, 3).multiply(pi).multiply(G).multiply(c.add(k(2, 1).multiply(al).multiply(H).multiply(H).multiply(ih))); return rvDot.equals(k(-3, 1).multiply(nuEff).multiply(H).multiply(rho)); }
    /** dH/dt = -4 pi G rho_m from d/dt[H^2] = (8 pi G/3)(d rho_m/dt + d rho_vac/dt) = (8 pi G/3)(-3 H rho_m) using the full continuity law; identity 2 H Hdot = -8 pi G H rho_m. */
    public static boolean raychaudhuriIdentity() { MultivariatePolynomial H = x(0), rho = x(1), G = x(2), pi = x(3); MultivariatePolynomial Hdot = k(-4, 1).multiply(pi).multiply(G).multiply(rho);
        return k(2, 1).multiply(H).multiply(Hdot).equals(k(8, 3).multiply(pi).multiply(G).multiply(k(-3, 1)).multiply(H).multiply(rho)); }
    /** Exponents (linear in nu): rho_m ~ a^{-3(1-nu)}, M_com ~ a^{3 nu}, chi ~ G_4 M/R ~ a^{3 nu - 1} with R ~ a. Returns {coefficient of nu, constant} pairs. */
    public static Rational[][] exponents() { return new Rational[][]{{Rational.of(3), Rational.of(-3)}, {Rational.of(3), Rational.ZERO}, {Rational.of(3), Rational.of(-1)}}; }
    /** For nu < 1/3 the chi exponent is negative: on an expanding homogeneous region chi(a) = chi(a0)(a/a0)^{3 nu - 1} <= chi(a0) < 1. */
    public static boolean noGo(Rational nuSymbolicBound) { Rational[] e = exponents()[2]; return e[0].multiply(nuSymbolicBound).add(e[1]).signum() <= 0; }

    public static NuTriggerBridgeResult bridge(String op, int k, boolean useNumericNu) { if (k < 4 || k > 11) throw MathFailure.invalid("4 <= k <= 11");
        if (useNumericNu) throw MathFailure.invalid("NUMERIC_NU_FORBIDDEN: the OP11 value is provenance only and never enters a trigger (Rule 162 / AD-197)");
        boolean ex = exchangeIdentity(), ra = raychaudhuriIdentity(), ng = noGo(Rational.of(1, 3));
        Map<String, Object> defs = new LinkedHashMap<>(); defs.put("nu", "coefficient in rho_vac(H) = C0(t) + nu m^2 H^2/M_pl^2 + alpha H^4/H_I^2 (Q98-1.3b); 4D slice only"); defs.put("nu_bulk", "bulk RVM coefficient on a slower clock (Q98-1.3c), free parameter (Q98-2.5)");
        defs.put("numeric_nu", "nu = 5.08e-3 +- 1.2e-3 (Q98-OP11): PROVENANCE_ONLY"); defs.put("units", "nu m^2/M_pl^2 multiplies H^2: nu_eff = 8 pi G c/3 with c = nu m^2/M_pl^2, so nu_eff = nu only under the normalisation 8 pi G m^2 = 3 M_pl^2; nu_eff != nu in general");
        Map<String, Object> o = new LinkedHashMap<>();
        o.put("source_relation", "d rho_vac/dt = - d rho_m/dt (Q98-519): INCOMPLETE as dust continuity (omits 3 H rho_m); densities vs comoving contents not stated");
        o.put("continuity_law", "d rho_m/dt + 3 H rho_m = - d rho_vac/dt (covariant, pressureless)"); o.put("exchange_identity_exact", ex); o.put("raychaudhuri_identity_exact", ra);
        o.put("nu_eff", "(8 pi G/3)(c + 2 alpha H^2/H_I^2): constant only for alpha = 0 or H << H_I");
        o.put("content_law", "rho_m ~ a^{-3(1 - nu_eff)}, M_com ~ a^{3 nu_eff} (constant nu_eff, comoving volume ~ a^3)"); o.put("regional_measure", "R-MASS: chi ~ G_4 M/R, hoop radius R ~ a; R-ENT: separate dimensional issue (AD-188), not substituted");
        o.put("chi_exponent", "3 nu_eff - 1"); o.put("homogeneous_no_go", ng ? "NO_GO[homogeneous expanding region, nu_eff < 1/3]: chi(a) = chi(a0)(a/a0)^{3 nu_eff - 1} < 1 for a > a0 when chi(a0) < 1" : "FAILED");
        o.put("local_collapse", "MISSING: local density/content/volume/radius law of a collapsing region (homogeneous scaling not transferred)");
        o.put("bulk", k > 4 ? "k = " + k + ": symbolic nu_bulk only; no admissible appearance of the 4D nu" : "k = 4 -> 3: 4D nu admissible symbolically");
        String verdict = k == 4 ? "NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent]" : "NU_TRIGGER_NOT_DERIVED[k=" + k + ": nu_bulk symbolic, bulk content law absent]";
        o.put("verdict", verdict);
        return new NuTriggerBridgeResult(op, DerivationProvenance.SOURCE_CONDITIONAL, verdict + "[exchange identity " + ex + ", Raychaudhuri identity " + ra + "; source relation omits 3 H rho_m; nu_eff != nu in general]",
                Arrays.asList("flat FLRW, pressureless matter, fixed G_4", "C0 drift neglected on the 4D clock", "comoving volume ~ a^3, R-MASS hoop radius R ~ a"), Arrays.asList("Q98-1.3a", "Q98-1.3b", "Q98-1.3c", "Q98-2.5", "Q98-OP11", "Q98-519", "Q98-1403"),
                CertifiedResult.c().put("k", k).put("definitions", defs).putAll(o).put("numeric_nu_in_trigger", false).put("nu_equals_nu_bulk", false).put("exponents_nu_coefficient_constant", exponents()).map(),
                CertifiedResult.h().put("exact exchange identity", ex).put("exact Raychaudhuri identity", ra).put("no numeric nu in trigger", true).map()); }
}
