package mathematics.topology;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.topology.StructuralResults.CarrierTransitionResult;

import java.util.*;

/**
 * Concrete builder for the post-fold carrier (Session 98, section 3.3, T7771-T7780): Einstein-frame Kaluza-Klein reduction of a d-dimensional Kasner-scalar solution K_{d,m} on a compact
 * isometric circle x_a, giving K_{d-1,m+1}. Convention: d = spacetime dimension, n = d - 1 spatial exponents, action R - (1/2) G_AB d phi^A d phi^B with phi^A = v^A ln t, radion
 * sigma = ln R_a = p_a ln t. Everything is exact; the identification of a CCDR fold with a circle reduction is SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation].
 */
public final class KaluzaKleinReduction {
    private KaluzaKleinReduction() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE, HALF = Rational.of(1, 2);
    public static final String CONDITION = "SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]";
    public static final List<String> ASSUMPTIONS = Arrays.asList("compact circle x_a of fixed coordinate period; Killing (isometry) direction; retained fields independent of x_a", "consistent truncation to the zero-mode sector (massive KK tower dropped, not shown absent)",
            "vacuum GR (Einstein-scalar) bulk; diagonal Kasner background (KK vector background A_mu = 0; vector fluctuations not removed)", "AD-196 conditional, not adopted");
    public static final String DERIVATION = "ds_d^2 = e^{-2 sigma/(d-3)} g_E + e^{2 sigma}(dx_a + A)^2 with sigma = ln R_a, A = 0 for diagonal Kasner; g_{d-1,E} = e^{2 sigma/(d-3)} g_hat with g_hat the induced (d-1)-metric; "
            + "lapse becomes t^{p_a/(d-3)} so d tau = t^{p_a/(d-3)} dt, tau ~ t^s, s = 1 + p_a/(d-3); spatial factors t^{2 p_i + 2 p_a/(d-3)} = tau^{2 p'_i}; reduced action R - (1/2) G_AB d phi d phi - ((d-2)/(d-3)) (d sigma)^2 - (1/4) e^{2 sigma (d-2)/(d-3)} F^2, "
            + "so G'_{sigma sigma} = 2(d-2)/(d-3) and the old block is preserved; in tau: phi^A = (v^A/s) ln tau, sigma = (p_a/s) ln tau.";

    /** The Kasner-scalar carrier K_{d,m}: d spacetime dimensions, n = d - 1 exponents p, m scalar exponents v with positive-definite field-space metric G. */
    public static final class Carrier { public final int d; public final Rational[] p, v; public final Rational[][] G;
        public Carrier(int d, Rational[] p, Rational[] v, Rational[][] G) { this.d = d; this.p = p.clone(); this.v = v.clone(); this.G = ExactMatrices.copy(G); }
        public int n() { return d - 1; } public int m() { return v.length; }
        public Rational scalarEnergy() { Rational s = ZERO; for (int a = 0; a < v.length; a++) for (int b = 0; b < v.length; b++) s = s.add(G[a][b].multiply(v[a]).multiply(v[b])); return s.multiply(HALF); }
        public boolean sumRule() { Rational s = ZERO; for (Rational x : p) s = s.add(x); return s.equals(ONE); }
        public boolean constraint() { Rational s = scalarEnergy(); for (Rational x : p) s = s.add(x.multiply(x)); return s.equals(ONE); }
        public boolean metricPD() { return v.length == 0 || ExactMatrices.positiveDefinite(G); }
        public boolean valid() { return d >= 4 && p.length == d - 1 && G.length == v.length && metricPD() && sumRule() && constraint(); }
        public int[] signs() { return CompactificationRankTheory.signs(p); }
        public Map<String, Object> describe() { Map<String, Object> o = new LinkedHashMap<>(); o.put("label", "K_{" + d + "," + m() + "}"); o.put("d", d); o.put("p", p); o.put("v", v); o.put("G", G); o.put("scalar_energy", scalarEnergy()); o.put("sum_rule", sumRule()); o.put("constraint", constraint());
            int[] s = signs(); o.put("q_shrink_toward_t0", s[0]); o.put("q_shrink_toward_t_inf", s[1]); return o; } }
    public static Carrier vacuum(Rational[] p) { return new Carrier(p.length + 1, p, new Rational[0], new Rational[0][0]); }

    /** One reduction step on axis a; exact. Throws for d < 5 (the S98 chain stops at d = 4) or an invalid carrier. */
    public static Carrier reduce(Carrier c, int a) { if (!c.valid()) throw MathFailure.invalid("K_{d,m}: constraints fail"); if (c.d < 5) throw MathFailure.invalid("chain stops at d = 4"); if (a < 0 || a >= c.n()) throw MathFailure.invalid("axis");
        int d = c.d, m = c.m(); Rational dm3 = Rational.of(d - 3), pa = c.p[a], den = dm3.add(pa); if (den.signum() <= 0) throw MathFailure.invalid("proper-time denominator d - 3 + p_a <= 0 (excluded by the constraint)"); Rational s = den.divide(dm3);
        Rational[] p2 = new Rational[c.n() - 1]; for (int i = 0, k = 0; i < c.n(); i++) if (i != a) p2[k++] = dm3.multiply(c.p[i]).add(pa).divide(den);
        Rational[] v2 = new Rational[m + 1]; for (int i = 0; i < m; i++) v2[i] = c.v[i].divide(s); v2[m] = pa.divide(s);
        Rational[][] G2 = ExactMatrices.zero(m + 1, m + 1); for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) G2[i][j] = c.G[i][j]; G2[m][m] = Rational.of(2L * (d - 2), d - 3);
        return new Carrier(d - 1, p2, v2, G2); }
    /** Polynomial identity behind the constraint transport: with mm = d - 3, S the scalar energy, (mm p_i + p_a) summed using sum' p = 1 - p_a and sum' p^2 = 1 - S - p_a^2:
     *  mm^2(1 - S - p_a^2) + 2 mm p_a (1 - p_a) + (mm + 1) p_a^2 + mm^2 S + (mm + 1) mm p_a^2 == (mm + p_a)^2 in Q[mm, p_a, S]. */
    public static boolean constraintIdentity() { MultivariatePolynomial m = MultivariatePolynomial.variable(3, 0), pa = MultivariatePolynomial.variable(3, 1), S = MultivariatePolynomial.variable(3, 2), one = MultivariatePolynomial.constant(3, ONE), two = MultivariatePolynomial.constant(3, Rational.of(2));
        MultivariatePolynomial lhs = m.multiply(m).multiply(one.subtract(S).subtract(pa.multiply(pa))).add(two.multiply(m).multiply(pa).multiply(one.subtract(pa))).add(m.add(one).multiply(pa).multiply(pa)).add(m.multiply(m).multiply(S)).add(m.add(one).multiply(m).multiply(pa).multiply(pa));
        MultivariatePolynomial rhs = m.add(pa).multiply(m.add(pa)); return lhs.equals(rhs); }
    /** Sum rule identity: sum_{i != a} (mm p_i + p_a) = mm (1 - p_a) + (mm + 1) p_a = mm + p_a (n - 1 = mm + 1 retained axes). */
    public static boolean sumIdentity() { MultivariatePolynomial m = MultivariatePolynomial.variable(2, 0), pa = MultivariatePolynomial.variable(2, 1), one = MultivariatePolynomial.constant(2, ONE); return m.multiply(one.subtract(pa)).add(m.add(one).multiply(pa)).equals(m.add(pa)); }
    /** Lower bound p_a >= -(n-2)/n from Cauchy-Schwarz on the full constraint (S >= 0) and the denominator bound. */
    public static Rational paLowerBound(int d) { int n = d - 1; return Rational.of(-(n - 2), n); }
    public static Rational denominatorLowerBound(int d) { return Rational.of((long) (d - 3) * (d - 2), d - 1); }
    /** Witnesses with positive scalar energy: all-positive p_i = 1/n and p = (x, x, -a, ..., -a), a = 1/[4n(n-2)], x = (1 + (n-2) a)/2 (scalar norm fixed by the constraint, one scalar with G = (2)). */
    public static Carrier scalarWitness(int d, boolean allPositive) { int n = d - 1; Rational[] p = new Rational[n]; if (allPositive) Arrays.fill(p, Rational.of(1, n)); else { Rational a = Rational.of(1, 4L * n * (n - 2)), x = ONE.add(Rational.of(n - 2).multiply(a)).multiply(HALF); for (int i = 0; i < n; i++) p[i] = i < 2 ? x : a.negate(); }
        Rational s2 = ZERO; for (Rational x : p) s2 = s2.add(x.multiply(x)); Rational S = ONE.subtract(s2); if (S.signum() <= 0) throw MathFailure.invalid("witness has no positive scalar energy");
        // one scalar with G = (2): S = v^2; v rational iff S is a rational square; otherwise use G = (2 S) and v = 1
        Rational[][] G = {{Rational.of(2).multiply(S)}}; return new Carrier(d, p, new Rational[]{ONE}, G); }

    /** R1 analogue with scalar energy: S = 0 recovers R1; S > 0 gives 2 <= #pos <= n, 0 <= #neg <= n - 2 (one positive entry would exceed 1 while sum p^2 = 1 - S < 1). */
    public static Map<String, Object> signBounds(int d) { int n = d - 1; Map<String, Object> o = new LinkedHashMap<>(); o.put("proof", "sum p = 1, sum p^2 = 1 - S. S > 0: zero positive entries contradict sum p = 1; exactly one positive p_j = 1 - sum(neg) >= 1 gives p_j^2 >= 1 > 1 - S; so #pos >= 2, #neg <= n - 2; all-positive allowed. S = 0: R1.");
        Carrier w1 = scalarWitness(d, true), w2 = scalarWitness(d, false); o.put("all_positive_witness", w1.describe()); o.put("n_minus_2_negative_witness", w2.describe()); int[] s1 = w1.signs(), s2 = w2.signs();
        o.put("witnesses_valid", w1.valid() && w2.valid() && s1[0] == n && s2[1] == n - 2 && s2[0] == 2); return o; }
    public static CarrierTransitionResult transition(String op, Carrier c, int[] axes) { if (!c.valid()) throw MathFailure.invalid("incoming carrier K_{d,m} invalid"); if (axes.length < 1 || axes.length > c.d - 4) throw MathFailure.invalid("1 <= steps <= d - 4");
        List<Map<String, Object>> chain = new ArrayList<>(); chain.add(c.describe()); Carrier cur = c; boolean ok = true; Rational minDen = null;
        for (int a : axes) { Rational den = Rational.of(cur.d - 3).add(cur.p[a]); minDen = minDen == null || den.compareTo(minDen) < 0 ? den : minDen; ok &= den.compareTo(denominatorLowerBound(cur.d)) >= 0; cur = reduce(cur, a); ok &= cur.valid(); chain.add(cur.describe()); }
        Carrier first = reduce(c, axes[0]); boolean radionZero = first.v[first.m() - 1].signum() == 0, vacuumPreserved = first.scalarEnergy().signum() == 0; boolean t7776 = radionZero == (c.p[axes[0]].signum() == 0) && (c.scalarEnergy().signum() != 0 || vacuumPreserved == radionZero);
        boolean idC = constraintIdentity(), idS = sumIdentity(); ok &= idC && idS && t7776;
        String st = (ok ? "CARRIER_PRESERVED[K_{" + cur.d + "," + cur.m() + "}," + CONDITION + "]" : "CARRIER_OBSTRUCTED[exact check failed]") + "[" + axes.length + " step(s) from K_{" + c.d + "," + c.m() + "}; sum rule and full constraint transported exactly (polynomial identity); G'_{sigma sigma} = 2(d-2)/(d-3); vacuum preserved iff p_a = 0: " + t7776 + "]";
        Map<String, Object> notDerived = new LinkedHashMap<>(); notDerived.put("background_vector", "A_mu = 0 (diagonal Kasner)"); notDerived.put("vector_fluctuations", "NOT_REMOVED"); notDerived.put("massive_KK_tower", "TRUNCATED_NOT_SHOWN_ABSENT"); notDerived.put("radius_stabilisation", "NOT_DERIVED");
        notDerived.put("matter_content", "NOT_DERIVED"); notDerived.put("truncation_consistency_beyond_sector", "NOT_DERIVED"); notDerived.put("fold_is_circle_reduction", CONDITION); notDerived.put("later_stage_compactification", "ASSUMED_PER_STAGE (not inherited)");
        return new CarrierTransitionResult(op, DerivationProvenance.SOURCE_CONDITIONAL, st, ASSUMPTIONS, Arrays.asList("Q98-3.7.1a", "Q98-3.7.1c"),
                CertifiedResult.c().put("d_in", c.d).put("m_in", c.m()).put("d_out", c.d - 1).put("m_out", c.m() + 1).put("final_d", cur.d).put("final_m", cur.m()).put("axes", axes.clone()).put("chain", chain).put("derivation", DERIVATION)
                        .put("constraint_in", c.constraint() && c.sumRule()).put("constraint_out", cur.constraint() && cur.sumRule()).put("denominator", minDen).put("denominator_lower_bound_first", denominatorLowerBound(c.d)).put("pa_lower_bound_first", paLowerBound(c.d))
                        .put("constraint_identity", idC).put("sum_identity", idS).put("radion_zero_iff_pa_zero", t7776).put("not_derived", notDerived).put("renormalised_exponents", false).put("scalar_sign_bounds", signBounds(c.d)).map(),
                CertifiedResult.h().put("incoming constraints", true).put("denominator >= (d-3)(d-2)/(d-1)", ok).put("outgoing constraints", cur.valid()).put("exact polynomial identities", idC && idS).map()); }
}
