package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.StructuralResults.CascadeResult;

import java.util.*;

/**
 * Concrete builder for the stage-indexed cascade recurrence (Session 98, section 3.5, T7796-T7810). chi^(i+1) = chi^(i) (1 - f_i) gamma_(k_i,1) r_i with r_i = A_pre^(i)/A_post^(i)
 * (S96 T7436 orientation, content-preserving quotient branch) computed exactly on box carriers; stage-indexed k_i = D - i; explicit selection rule and timing branch. Event i+1 is admissible
 * only if chi^(i) >= 1, the selection map exists, the carrier is valid and the timing branch permits it; q_eff <= min(D - 4, j*) with j* the first post-stage undershoot.
 */
public final class CascadeRecurrence {
    private CascadeRecurrence() {}
    public enum Selection { SHORTEST_EXTENT, LEAST_OCCUPANCY, BRANCH_SELECTED, SHORTEST_AT_TRIGGER, NOT_DEFINED }
    public enum Timing { RETRIGGER_BEFORE_RELAX, EQUAL, RETRIGGER_AFTER_RELAX }
    static final Rational ONE = Rational.ONE;

    /** One typed stage: index, dimension, f_i, gamma_i, r_i = A_pre/A_post, selection rule, timing branch, removed axis, per-field provenance. */
    public static Map<String, Object> stage(int i, int k, Rational f, Rational g, Rational r, Selection sel, Timing t, int axis, String prov) { Map<String, Object> o = new LinkedHashMap<>(); o.put("i", i); o.put("k", k); o.put("carrier", "K_{" + k + "," + (i - 1) + "} box quotient (pre-event)");
        o.put("f", f); o.put("gamma", g); o.put("r", r); o.put("r_orientation", "A_pre/A_post"); o.put("selection", sel.name()); o.put("timing", t.name()); o.put("axis", axis); o.put("provenance", prov); return o; }
    /** Session 99 (E25 repair, T7946): exhaustive switch, no default fall-through. Returns the axis or a negative value (typed reason in the second slot). */
    static int select(Selection s, Rational[] ext, int[] branchAxes, int stage) { return (Integer) selectTyped(s, ext, branchAxes, stage)[0]; }
    public static Object[] selectTyped(Selection s, Rational[] ext, int[] branchAxes, int stage) {
        switch (s) {
            case SHORTEST_EXTENT: { int b = 0; for (int i = 1; i < ext.length; i++) if (ext[i].compareTo(ext[b]) < 0) b = i; return new Object[]{b, null}; }
            case BRANCH_SELECTED: return branchAxes != null && stage < branchAxes.length && branchAxes[stage] >= 0 && branchAxes[stage] < ext.length ? new Object[]{branchAxes[stage], null} : new Object[]{-1, "SELECTION_RULE_NOT_DEFINED[BRANCH_SELECTED: no declared axis for stage " + (stage + 1) + "]"};
            case SHORTEST_AT_TRIGGER: return new Object[]{-1, "SELECTION_RULE_NOT_IMPLEMENTED[SHORTEST_AT_TRIGGER: needs trigger-surface and flow; implemented on ConstrainedEvolutionSystem carriers by fold-cascade-dynamics]"};
            case LEAST_OCCUPANCY: return new Object[]{-1, "SELECTION_RULE_NOT_IMPLEMENTED[LEAST_OCCUPANCY: functional undefined on K_{" + (ext.length + 1) + "," + stage + "}]"};
            case NOT_DEFINED: return new Object[]{-1, "SELECTION_RULE_NOT_DEFINED[NOT_DEFINED]"};
        }
        throw new IllegalStateException("unreachable: exhaustive selection switch"); }

    /**
     * @param fixture per-stage {chi0, f_1..f_(D-4), gamma_1..gamma_(D-4)} (FIXTURE values) or null for the symbolic statement only.
     */
    public static CascadeResult run(String op, int D, Rational[] ext, Selection sel, int[] branchAxes, Timing timing, Rational[] fixture, boolean swapRatio) {
        if (D < 5 || D > 11 || ext.length != D - 1) throw MathFailure.invalid("5 <= D <= 11 with D - 1 positive extents"); for (Rational x : ext) if (x.signum() <= 0) throw MathFailure.invalid("positive extents");
        int maxE = D - 4; if (fixture != null && fixture.length != 1 + 2 * maxE) throw MathFailure.invalid("fixture {chi0, f_1..f_(D-4), gamma_1..gamma_(D-4)}");
        List<Map<String, Object>> stages = new ArrayList<>(); List<String> conditions = new ArrayList<>(); List<Rational> chi = new ArrayList<>(); Rational c = fixture == null ? null : fixture[0]; if (c != null) chi.add(c);
        List<Rational> cur = new ArrayList<>(Arrays.asList(ext)); int events = 0, jstar = -1; String stop = "ENDPOINT[D - 4 events]"; String product = "chi^(0)";
        for (int i = 0; i < maxE; i++) { int k = D - i;
            if (c != null && c.compareTo(ONE) < 0) { stop = i == 0 ? "NO_FIRST_EVENT[chi^(0) < 1]" : "UNDERSHOOT[chi^(" + i + ") < 1]"; break; }
            if (i >= 1 && timing == Timing.EQUAL) { stop = "TIMING_ORDER_UNDERDETERMINED[tau_retrig = tau_relax: no source boundary rule]"; break; }
            if (i >= 1 && timing == Timing.RETRIGGER_AFTER_RELAX) { stop = "RELAXATION_LAW_ABSENT[tau_retrig > tau_relax: no relaxation map]"; break; }
            Rational[] e = cur.toArray(new Rational[0]); Object[] so = selectTyped(sel, e, branchAxes, i); int a = (Integer) so[0]; if (a < 0) { stop = (String) so[1]; break; }
            Rational[] q = CCDRBoxFoldGeometry.rankQQuotient(e, new int[]{a}); Rational r = q[2]; if (!r.equals(q[0].divide(q[1]))) throw MathFailure.invalid("ratio orientation");
            Rational used = swapRatio ? ONE.divide(r) : r; Rational f = fixture == null ? null : fixture[1 + i], g = fixture == null ? null : fixture[1 + maxE + i];
            product = product + " (1 - f_" + (i + 1) + ") gamma_(" + k + ",1) " + r; conditions.add("event " + (i + 1) + " admissible iff " + (i == 0 ? "chi^(0)" : product.substring(0, product.lastIndexOf(" (1 - f_"))) + " >= 1");
            stages.add(stage(i + 1, k, f, g, r, sel, timing, a, fixture == null ? "SYMBOLIC f, gamma; r DERIVED (box)" : "FIXTURE f, gamma; r DERIVED (box)"));
            if (c != null) { c = c.multiply(ONE.subtract(f)).multiply(g).multiply(used); chi.add(c); if (jstar < 0 && c.compareTo(ONE) < 0) jstar = i + 1; }
            events++; cur.remove(a); }
        int bound = jstar < 0 ? maxE : Math.min(maxE, jstar); boolean holds = events <= bound;
        Map<String, Object> direct = new LinkedHashMap<>(); direct.put("gamma", "gamma_(k,q) = G_(k-q)/G_k = prod gamma_(k-i,1) by telescoping definition (conditional on each G_k)"); direct.put("residue", "f_(k,q) vs 1 - prod(1 - f_i): UNDERDETERMINED (no composition law)");
        direct.put("counter_model", "f_1 = f_2 = 1/2: multiplicative model f_(k,2) = 3/4, saturating additive model f_(k,2) = min(1, f_1 + f_2) = 1; both consistent with every source datum");
        String st = "CASCADE_RECURRENCE_PROVED[conditional: content-preserving quotient, r_i = A_pre/A_post, stage-indexed gamma_(k_i,1)]; Q_EFF_BOUND[min(D-4, j*) = " + bound + (jstar < 0 ? " (no undershoot: endpoint)" : "") + "]; events " + events + (fixture == null ? " (symbolic: upper count only)" : " (FIXTURE)") + "; stop " + stop + "; timing " + timing + "; selection " + sel;
        return new CascadeResult(op, fixture == null ? DerivationProvenance.DERIVED : DerivationProvenance.FIXTURE, st, Arrays.asList("content preserved across the quotient (S96 T7436 branch)", "selection rule " + sel + " declared, not native", "timing branch " + timing + " declared", "box carrier: exact area ratio"),
                Arrays.asList("Q98-3.7.2c", "Q98-311", "Q98-1.1a"),
                CertifiedResult.c().put("D", D).put("extents", ext.clone()).put("ratio_orientation", swapRatio ? "A_post/A_pre" : "A_pre/A_post").put("selection_rule", sel.name()).put("timing_branch", timing.name()).put("stages", stages).put("chi", chi.toArray(new Rational[0]))
                        .put("events", events).put("j_star", jstar).put("endpoint_bound", bound).put("bound_holds", holds).put("stop", stop).put("full_cascade_conditions", conditions).put("direct_vs_sequential", direct)
                        .put("frame", "quotient (Jordan) frame of S96 T7436; Einstein-frame rescaling multiplies A_post by the removed extent, so gamma and r must be taken in the same frame").put("orientation", "r_i at a fixed trigger instant is orientation-independent; orientation enters via which extents shrink (q_shrink both orientations, R1)").map(),
                CertifiedResult.h().put("r_i = A_pre/A_post", !swapRatio).put("event admissibility uses pre-event chi >= 1", true).put("q_eff <= min(D-4, j*)", holds).map()); }
}
