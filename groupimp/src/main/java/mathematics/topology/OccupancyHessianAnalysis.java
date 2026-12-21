package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.EquivariantBifurcationTheory;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.topology.StructuralResults.SpectralDecompositionResult;
import mathematics.topology.StructuralResults.StabilityOperatorResult;

import java.util.*;

/**
 * Concrete builder for the occupancy second variation (Session 98, section 3.6, T7781-T7787). The occupancy tensor of a branch (S97 {@link OccupancyBranchAnalysis}) is diagonal t = matter + w
 * in the common frame. Three admissible variation families: (i) log-extent box deformations y with sum y = 0 (uniform content, second moments scale as e^{2 y_i}, so U(y) = sum t_i e^{2 y_i});
 * (ii) symmetric traceless strain eps with U_a(eps) = (e^eps M e^eps)_aa; (iii) content redistribution at fixed total (U linear in the density). Bilinear forms are exact; an operator is formed
 * only with a declared inner product (DECLARED_COMPARATOR). Positivity of U or of the integrand never implies a PSD Hessian (counterexample U(x) = 2 - x^2).
 */
public final class OccupancyHessianAnalysis {
    private OccupancyHessianAnalysis() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE;
    static Rational[] branchTensor(OccupancyBranch b, Rational[] matter, Rational[] weyl) { Rational[] t = new Rational[matter.length]; for (int i = 0; i < t.length; i++) { Rational w = b == OccupancyBranch.POSITIVE_MEASURE && weyl[i].signum() < 0 ? weyl[i].negate() : weyl[i]; t[i] = matter[i].add(w); } return t; }
    /** Box Hessian diag(4 t) restricted to the tangent space sum dy = 0 in the basis e_i - e_n. */
    static Rational[][] boxForm(Rational[] t) { int n = t.length; Rational[][] Q = ExactMatrices.zero(n - 1, n - 1); for (int j = 0; j < n - 1; j++) for (int k = 0; k < n - 1; k++) Q[j][k] = Rational.of(4).multiply(t[n - 1]).add(j == k ? Rational.of(4).multiply(t[j]) : ZERO); return Q; }
    static Rational[][] tangentGram(int n) { Rational[][] G = ExactMatrices.zero(n - 1, n - 1); for (int j = 0; j < n - 1; j++) for (int k = 0; k < n - 1; k++) G[j][k] = j == k ? Rational.of(2) : ONE; return G; }
    /** Strain form: second-order part of U_a is sum_k (t_a + t_k) eps_ak^2 (eps_aa counted with 2 t_a); on traceless symmetric strain: inertia from the coefficients, other entries null. */
    static int[] strainInertia(Rational[] t, int a) { int n = t.length, pos = 0, neg = 0; int dim = n * (n + 1) / 2 - 1; if (t[a].signum() > 0) pos++; else if (t[a].signum() < 0) neg++;
        for (int k = 0; k < n; k++) if (k != a) { int s = t[a].add(t[k]).signum(); if (s > 0) pos++; else if (s < 0) neg++; } return new int[]{pos, neg, dim - pos - neg}; }

    public static StabilityOperatorResult analyse(String op, OccupancyBranch b, Rational[] matter, Rational[] weyl, int axis, boolean declaredInnerProduct) { int n = matter.length; if (n < 2 || weyl.length != n || axis < 0 || axis >= n) throw MathFailure.invalid("occupancy Hessian: matter, Weyl diagonals of length n >= 2 and an axis");
        CertifiedResult.C c = CertifiedResult.c().put("branch", b.name()).put("n", n).put("functional", "U_a[V] = int [rho + (c_W/G_k) W_k] omega_a (Q98-3.7.2a)");
        c.put("positivity_counterexample", "U(x) = 2 - x^2 > 0 near 0 with U''(0) = -2: positivity of U or of the integrand does not imply a PSD Hessian");
        if (b == OccupancyBranch.SOURCE_FAITHFUL) { c.put("operator_available", false).put("norm_provenance", "NONE").put("missing", "omega_a, averaging domain, origin, normalisation and transformation law not stated in the source");
            return new StabilityOperatorResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "UNDERDETERMINED[SOURCE_FAITHFUL: occupancy weight omega_a and domain not source-defined; no Hessian computed]", Collections.singletonList("U_a as written"), Arrays.asList("Q98-3.7.2a"), c.map(), CertifiedResult.h().put("source definition complete", false).map()); }
        Rational[] t = branchTensor(b, matter, weyl); boolean allPos = true, allNeg = true, allEq = true; for (Rational x : t) { allPos &= x.signum() > 0; allNeg &= x.signum() < 0; allEq &= x.equals(t[0]); }
        Rational[][] Q = boxForm(t); int[] in0 = ExactMatrices.inertia(Q); String stationary = allEq ? "y = 0 stationary (all t_i equal)" : allPos || allNeg ? "unique stationary point y*_i = (1/2) ln(mu/(2 t_i)) (irrational in general); constrained Hessian there = 2 mu I on the tangent space, mu of sign " + (allPos ? "+" : "-") : "NO stationary point on the box family (t has mixed signs or zeros: first variation never vanishes)";
        int[] inStat = allPos ? new int[]{n - 1, 0, 0} : allNeg ? new int[]{0, n - 1, 0} : null;
        c.put("tensor", t).put("box_first_variation_at_0", "2 t projected to sum dy = 0").put("box_stationary", stationary).put("box_form_at_0", Q).put("box_inertia_at_0", in0).put("box_inertia_at_stationary", inStat == null ? (Object) "NO_STATIONARY_POINT" : inStat)
                .put("strain_axis", axis).put("strain_first_variation", "2 t_a eps_aa (zero iff t_a = 0)").put("strain_inertia", strainInertia(t, axis)).put("content_redistribution_form", "ZERO (U linear in the density at fixed total)");
        String norm = declaredInnerProduct ? "DECLARED_COMPARATOR[Euclidean metric on log extents]" : "NONE"; c.put("norm_provenance", norm).put("operator_available", declaredInnerProduct);
        if (declaredInnerProduct) { Rational[][] G = tangentGram(n); SpectralDecompositionResult sp = EquivariantBifurcationTheory.spectral(op + ":operator", ExactMatrices.mul(ExactMatrices.inverse(G), Q), G, norm); c.put("operator_spectrum", sp.status()).put("operator_hash", sp.resultHash()); }
        c.put("trigger_surface_direction", "NOT_DEFINED[no native update/content law at chi = 1; fixture content law would be FIXTURE (AD-189)]").put("s50_extremum", "RETIRED (E17)");
        String st = "NATIVE_ROUTE_UNDERDETERMINED[" + b + ": box form at 0 inertia " + Arrays.toString(in0) + ", " + (inStat == null ? "no stationary point" : "stationary inertia " + Arrays.toString(inStat)) + "; strain inertia " + Arrays.toString(strainInertia(t, axis)) + "; operator " + (declaredInnerProduct ? "with DECLARED_COMPARATOR metric" : "UNAVAILABLE (bilinear form only)") + "; trigger-surface direction NOT_DEFINED]";
        return new StabilityOperatorResult(op, b == OccupancyBranch.SIGNED ? DerivationProvenance.SOURCE_CONDITIONAL : DerivationProvenance.PREMISE_SUPPLIED, st, Arrays.asList(b == OccupancyBranch.SIGNED ? "signed Weyl summand in the e_0 frame" : "positive replacement |W| (premise)", "uniform content: second moments scale as e^{2 y_i}"), Arrays.asList("Q98-3.7.2a", "Q98-3.7.1a"),
                c.map(), CertifiedResult.h().put("PSD not imported from positivity", true).put("operator only with declared inner product", true).map()); }
}
