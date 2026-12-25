package mathematics.topology;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.topology.ConstrainedEvolutionSystem.Part;
import mathematics.topology.EventResults.*;

import java.util.*;

/**
 * Session 99 (T7926-T7942, T7946-T7962): the CCDR fold event on ConstrainedEvolutionSystem carriers.
 * <ul>
 * <li>I3 (CCDR native): the pre-reduction box region with frame extents (Q99-3.7.1a), the scalar trigger chi = c / A(L) with the content law supplied as FIXTURE (AD-189), q_source = 1
 * HARD_CORE; vector field, kinetic metric, directional data, native reset and relaxation ABSENT (SOURCE_INPUT_MISSING).</li>
 * <li>E1-E6 assembled per part as native / source-conditional (I1 = Kasner-scalar GR_BULK flow coupled to the FIXTURE chi) / comparator / missing object.</li>
 * <li>No-map theorem, compactification amount table, cascade dynamics on the actual post-fold carriers with explicit selection rule and timing branch.</li>
 * </ul>
 */
public final class FoldEventTheory {
    private FoldEventTheory() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE;
    static List<String> L(String... s) { return Arrays.asList(s); }

    /** I3: CCDR box region with extents L (FIXTURE values) and content c (FIXTURE). */
    public static ConstrainedEvolutionSystem ccdrI3(int D, Rational[] L, Rational content) { int n = D - 1; if (L.length != n) throw MathFailure.invalid("D - 1 extents"); for (Rational x : L) if (x.signum() <= 0) throw MathFailure.invalid("positive extents");
        List<String> vars = new ArrayList<>(); int[] ext = new int[n]; for (int i = 0; i < n; i++) { vars.add("L_" + (i + 1)); ext[i] = i; }
        ConstrainedEvolutionSystem.Builder b = ConstrainedEvolutionSystem.builder("ccdr-I3 V_" + D, D, 0, vars).family("CCDR_I3")
                .spatial(ext, null, new int[0], new Part(DerivationProvenance.DECLARED, "DECLARED[box region V_k with the spatial frame e_1..e_(k-1) of Q99-3.7.1a; box shape declared]", "Q99-3.7.1a", "Q99-3.7.1b"))
                .field(null, null, ConstrainedEvolutionSystem.TimeForm.NONE, Part.absent("SOURCE_INPUT_MISSING: nonlinear local update law for V_k between events", "Q99-1.1a", "Q99-311"))
                .metric(null, Part.absent("NATIVE_ROUTE_UNDERDETERMINED: no kinetic/variational structure for occupancy", "Q99-3.7.2a"), null)
                .chi(MultivariatePolynomial.constant(n, content), BianchiCosmology.boxArea(n, ext), new Part(DerivationProvenance.FIXTURE, "FIXTURE[chi = c / A(L): content law c supplied (AD-189); A = box boundary area]", "Q99-1.1a", "Q99-1.1b"))
                .directional(null, Part.absent("DIRECTIONAL_SATURATION_DATA_ABSENT: scalar chi_k only; 'saturates first along' is qualitative", "Q99-1.1a", "Q99-3.7.2t"))
                .qSource(1, new Part(DerivationProvenance.HARD_CORE, "HARD_CORE[q_source = 1]", "Q99-3.7.1a"))
                .relaxation(Part.absent("RELAXATION_LAW_ABSENT", "Q99-311"))
                .nativeReset(new ConstrainedEvolutionSystem.ResetMap("R_native", Part.absent("NATIVE_RESET_ABSENT: the source states that one direction is removed but gives no map on states", "Q99-3.7.1a"), n, null, null, null)).base(L.clone());
        for (int a = 0; a < n; a++) { Rational[][] J = ExactMatrices.zero(n - 1, n); for (int j = 0, k = 0; j < n; j++) if (j != a) J[k++][j] = ONE; b.reset(new ConstrainedEvolutionSystem.ResetMap("BOX_QUOTIENT[axis " + (a + 1) + "]", new Part(DerivationProvenance.BY_CONSTRUCTION, "BY_CONSTRUCTION[one-direction box quotient: removes the chosen axis, induced metric h_ab (Q99-3.7.1b); axis not determined by the source]", "Q99-3.7.1a", "Q99-3.7.1b"), n, J, new int[]{a}, Collections.singletonList(J))); }
        return b.build(); }

    static Map<String, Object> part(String id, String statement, String nat, String sc, String cmp, String missing, String verdict) { Map<String, Object> o = new LinkedHashMap<>(); o.put("part", id); o.put("statement", statement); o.put("native", nat); o.put("source_conditional", sc); o.put("comparator", cmp); o.put("missing", missing); o.put("verdict", verdict); return o; }
    /** E1-E6 on the native system (I3) and the source-conditional event system (I1 + FIXTURE chi, base on or before the trigger). */
    public static EventTheoremResult theorem(String op, ConstrainedEvolutionSystem i3, ConstrainedEvolutionSystem i1) { if (!"CCDR_I3".equals(i3.family) || !"KASNER_SCALAR".equals(i1.family) || i1.chiNum == null) throw MathFailure.invalid("E1-E6: a CCDR_I3 system and a KASNER_SCALAR system with the FIXTURE trigger are required");
        String o = "fold-event-theorem"; TriggerSurfaceResult t3 = ConstrainedEvolutionTheory.triggerSurface(o, i3), t1 = ConstrainedEvolutionTheory.triggerSurface(o, i1); TransversalityResult tr = ConstrainedEvolutionTheory.transversality(o, i1);
        FoldDirectionResult d3 = ConstrainedEvolutionTheory.foldDirection(o, i3), d1 = ConstrainedEvolutionTheory.foldDirection(o, i1); ResetMapResult r3 = ConstrainedEvolutionTheory.resetMap(o, i3), r1 = ConstrainedEvolutionTheory.resetMap(o, i1);
        PostFoldCarrierResult pf = ConstrainedEvolutionTheory.postFoldCarrier(o, i1); RetriggerResult rt = ConstrainedEvolutionTheory.retrigger(o, i1); RelaxationResult rx = ConstrainedEvolutionTheory.relaxation(o, i3);
        KaluzaKleinReduction.Carrier c = BianchiCosmology.carrierOf(i1); boolean neg = false; for (Rational x : c.p) if (x.signum() < 0) neg = true;
        List<Map<String, Object>> parts = new ArrayList<>();
        parts.add(part("E1", "trajectory from admissible data reaches Sigma_D; time bracketed exactly", "UNDERDETERMINED[" + t3.status() + "]", t1.status(), "none (GR has no chi)", "nonlinear local update law; content law (AD-189 FIXTURE)", "SOURCE_CONDITIONAL+FIXTURE; native UNDERDETERMINED"));
        parts.add(part("E2", "chi' != 0 at the reached point; sign per orientation", "UNDERDETERMINED[no vector field]", tr.status(), "BKL wall crossing is transverse (bounce analogue)", "nonlinear local update law", "SOURCE_CONDITIONAL+FIXTURE; native UNDERDETERMINED"));
        parts.add(part("E3", "direction from source dchi, F, directional data and the constrained second variation on T C_D", d3.status(), d1.status(), neg ? "BKL selects the negative-exponent axis (bounce, not fold)" : "no negative exponent: no BKL wall active", String.join("; ", ConstrainedEvolutionTheory.DIRECTION_MISSING), "NOT_DERIVED (native DIRECTION_RULE_NOT_DERIVED); GR_BULK branch CONDITIONAL"));
        parts.add(part("E4", "q_event = spatial fibre dimension of the actual reset map", "q_source = 1 HARD_CORE; q_event^native " + r3.s("q_event_native"), "q_event^cmp = 1 BY_CONSTRUCTION (KK circle; box quotient): " + r1.status(), "KK circle comparator", "native reset/quotient map R_{D,q}", "NOT_DERIVED natively; comparator 1 BY_CONSTRUCTION"));
        parts.add(part("E5", "R(Sigma_D) inside C_{D-q} with full constraint and transported fields", "q_source = 1; C_{D-1} not checkable (no native constraints/reset)", pf.status(), "KK reduction K_{d,m} -> K_{d-1,m+1} (S98 fold-kk-reduce, non-vacuum)", "native reset map", "SOURCE_CONDITIONAL[GR_BULK, KK, circle, isometry, truncation]"));
        parts.add(part("E6", "next event defined from x+ = R(x-); retrigger versus relaxation on the same trajectory", rx.status(), rt.status(), "GR quiescent attractor (EXTERNAL_COMPARATOR, truncated sector)", "relaxation criterion; timing order", "RELAXATION_LAW_ABSENT; three timing branches (TIMING_ORDER_UNDERDETERMINED natively)"));
        return new EventTheoremResult(op, DerivationProvenance.CONDITIONAL, "FOLD_EVENT_THEOREM[E1 SOURCE_CONDITIONAL+FIXTURE (native UNDERDETERMINED); E2 SOURCE_CONDITIONAL+FIXTURE; E3 NOT_DERIVED; E4 q_source = 1 HARD_CORE, q_event^native NOT_COMPUTABLE, q_event^cmp = 1 BY_CONSTRUCTION; E5 SOURCE_CONDITIONAL[GR_BULK,KK]; E6 RELAXATION_LAW_ABSENT, three branches]",
                L("I1 = Kasner-scalar GR_BULK flow coupled to the FIXTURE scalar trigger", "I3 = CCDR box region with FIXTURE content", "no comparator closes a native part"), L("Q99-1.1a", "Q99-3.7.1a", "Q99-3.7.2s", "Q99-3.7.2t", "Q99-311"),
                CertifiedResult.c().put("parts", parts).put("comparator_closes_native", false).put("i3", i3.name).put("i1", i1.name).put("q_source", 1).put("q_source_provenance", "HARD_CORE").map(), CertifiedResult.h().put("six parts", parts.size() == 6).put("native parts not closed by comparators", true).map()); }

    /** No-map theorem: two inequivalent one-direction resets consistent with every quoted constraint (same q_source = 1). */
    public static NoMapResult noMap(String op, KaluzaKleinReduction.Carrier c, int a, int b) { if (a == b || c.d < 5) throw MathFailure.invalid("two distinct axes on d >= 5"); KaluzaKleinReduction.Carrier x = KaluzaKleinReduction.reduce(c, a), y = KaluzaKleinReduction.reduce(c, b);
        Rational[] px = x.p.clone(), py = y.p.clone(); Arrays.sort(px); Arrays.sort(py); boolean ineq = !(Arrays.equals(px, py) && Arrays.equals(x.v, y.v));
        int qa = (c.d - 1) - ExactMatrices.rank(BianchiCosmology.kkJacobian(c.d, a)), qb = (c.d - 1) - ExactMatrices.rank(BianchiCosmology.kkJacobian(c.d, b));
        return new NoMapResult(op, DerivationProvenance.CONDITIONAL, (ineq ? "NO_MAP_THEOREM" : "NO_MAP_PAIR_EQUIVALENT") + "[KK circle on axis " + (a + 1) + " vs axis " + (b + 1) + ": both remove exactly one direction (q = " + qa + ", " + qb + "), both land on C_{d-1}, both consistent with chi, Q99-3.7.1a, the hard core and the endpoint rule; outputs " + (ineq ? "non-isometric" : "isometric") + ": the source rank rule does not determine the direction or the reset]",
                L("quoted source constraints: scalar chi_k (Q99-1.1a), one direction per event (Q99-3.7.1a), argmin U_a with underdetermined omega_a (Q99-3.7.2s/a/w), endpoint 5 -> 4 (Q99-3.7.2c)", "pair establishes non-uniqueness only; it does not show native q > 1"), L("Q99-1.1a", "Q99-3.7.1a", "Q99-3.7.2s", "Q99-3.7.2c"),
                CertifiedResult.c().put("p", c.p).put("axis_a", a + 1).put("axis_b", b + 1).put("out_a", x.p).put("out_b", y.p).put("pair_rank_a", qa).put("pair_rank_b", qb).put("pair_consistent_with_quotes", x.valid() && y.valid() && qa == 1 && qb == 1).put("pair_inequivalent", ineq).map(),
                CertifiedResult.h().put("both outputs satisfy the reduced constraints", x.valid() && y.valid()).put("same prescribed rank 1", qa == 1 && qb == 1).map()); }

    /** Compactification amount D = 5..11 (columns kept separate). */
    public static CompactificationAmountResult amount(String op) { List<Map<String, Object>> rows = new ArrayList<>();
        for (int D = 5; D <= 11; D++) { Map<String, Object> r = new LinkedHashMap<>(); r.put("D", D); r.put("q_source", 1); r.put("q_source_provenance", "HARD_CORE"); r.put("q_sat", "DIRECTIONAL_SATURATION_DATA_ABSENT"); r.put("q_event_native", "NOT_COMPUTABLE[NATIVE_RESET_ABSENT]");
            r.put("q_event_cmp", "1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1)"); r.put("N_events", "CONDITIONAL: <= D - 4 under the one-direction rule; actual value needs E1/E6 at every post-event carrier (see fold-cascade-dynamics)");
            r.put("q_eff", "sum q_i over the specified history; = N_events only if every actual q_i = 1"); r.put("q_eff_bound", D - 4); r.put("N_events_predicted", false); rows.add(r); }
        return new CompactificationAmountResult(op, DerivationProvenance.CONDITIONAL, "COMPACTIFICATION_AMOUNT[D = 5..11: q_source = 1 HARD_CORE; q_sat absent; q_event^native NOT_COMPUTABLE; q_event^cmp = 1 (circle); N_events <= D - 4 conditional; q_eff = sum q_i <= D - 4 (D = 10: at most 6, not predicted)]",
                L("one-direction hard core", "endpoint rule 5 -> 4"), L("Q99-3.7.1a", "Q99-3.7.2c", "Q99-311"), CertifiedResult.c().put("rows", rows).put("identifications_without_certificate", false).map(), CertifiedResult.h().put("seven rows", rows.size() == 7).map()); }

    // ================================================================================================ cascade dynamics (Block C)
    public enum Timing { RETRIGGER_BEFORE_RELAX, EQUAL, RETRIGGER_AFTER_RELAX }
    /** AD-224 source route consumes its actual state-bound selection certificate.
     * null means NOT COMPUTABLE, not an empty minimizing set and not a geometric fallback.
     * Comparator shortest-extent choices in select() remain explicitly declared legacy controls.
     */
    public static List<Integer> sourceLeastOccupancy(ConstrainedEvolutionSystem state,SourceMechanismCertificate parent){
        if(parent==null||!parent.valid()||!SourceMechanismCertificate.OP.equals(parent.operation())||!parent.forState(state))throw new IllegalArgumentException("actual matching source-selection parent required");
        if(!parent.nativeSelection())return null;
        throw new IllegalStateException("no native occupancy functional producer exists in the recovered source constructor family");
    }
    /** Axis choice per declared rule (exhaustive; no fall-through). */
    public static Object[] select(CascadeRecurrence.Selection sel, ConstrainedEvolutionSystem s, int[] branchAxes, int stage) {
        switch (sel) {
            case SHORTEST_EXTENT: case SHORTEST_AT_TRIGGER: { ConstrainedEvolutionTheory.Trigger t = ConstrainedEvolutionTheory.trigger(s); if (t == null) return new Object[]{-1, "SELECTION_RULE_NOT_IMPLEMENTED[" + sel + ": needs the trigger surface and the flow]"};
                List<Integer> sh = ConstrainedEvolutionTheory.shortestAtTrigger(s, t, null); return new Object[]{sh.get(0), sh.size() > 1 ? "tie " + sh : "unique"}; }
            case LEAST_OCCUPANCY: return new Object[]{-1, "OCCUPANCY_FUNCTIONAL_NOT_COMPUTABLE[LEAST_OCCUPANCY retained under AD-224; functional undefined on " + s.label() + " (source window,centering,measure and normalisation underdetermined); no shortest-axis substitution]"};
            case BRANCH_SELECTED: return branchAxes != null && stage < branchAxes.length && branchAxes[stage] >= 0 && branchAxes[stage] < s.n() ? new Object[]{branchAxes[stage], "declared branch"} : new Object[]{-1, "SELECTION_RULE_NOT_DEFINED[BRANCH_SELECTED: no axis for stage " + (stage + 1) + "]"};
            case NOT_DEFINED: return new Object[]{-1, "SELECTION_RULE_NOT_DEFINED[NOT_DEFINED]"};
        }
        throw new IllegalStateException("unreachable: exhaustive selection switch"); }
    /** Cascade dynamics from K_{D,m} at the base point: events on the actual post-fold carriers. */
    public static CascadeDynamicsResult cascade(String op, ConstrainedEvolutionSystem s0, CascadeRecurrence.Selection sel, int[] branchAxes, Timing timing) {
        if (!"KASNER_SCALAR".equals(s0.family) || s0.chiNum == null || !s0.isValid()) throw MathFailure.invalid("cascade dynamics: a valid KASNER_SCALAR event system with a trigger is required");
        int D = s0.d; List<Integer> q = new ArrayList<>(); List<Map<String, Object>> stages = new ArrayList<>(); ConstrainedEvolutionSystem cur = s0; String stop = null; int jstar = -1; List<Rational> chi = new ArrayList<>();
        ConstrainedEvolutionTheory.Trigger t0 = ConstrainedEvolutionTheory.trigger(cur); chi.add(t0.chi0); List<Integer> axesUsed = new ArrayList<>();
        if (t0.chi0.compareTo(ONE) < 0) stop = "NO_FIRST_EVENT_AT_BASE[chi = " + t0.chi0 + " < 1; first crossing at algebraic tau " + (t0.backward != null ? t0.backward.show() : "none") + "]";
        for (int i = 0; stop == null; i++) { if (cur.d <= 4) { stop = "ENDPOINT[d = 4]"; break; }
            if (i >= 1 && timing == Timing.EQUAL) { stop = "TIMING_ORDER_UNDERDETERMINED[tau_retrig = tau_relax: no source boundary rule]"; break; } if (i >= 1 && timing == Timing.RETRIGGER_AFTER_RELAX) { stop = "RELAXATION_LAW_ABSENT[tau_retrig > tau_relax: no relaxation map]"; break; }
            Object[] ax = select(sel, cur, branchAxes, i); int a = (Integer) ax[0]; if (a < 0) { stop = (String) ax[1]; break; }
            ConstrainedEvolutionTheory.Trigger tt = ConstrainedEvolutionTheory.trigger(cur); List<Integer> ties = ConstrainedEvolutionTheory.shortestAtTrigger(cur, tt, null);
            Object[] pf = BianchiCosmology.kkPostFold(cur, a, ties); ConstrainedEvolutionSystem p = (ConstrainedEvolutionSystem) pf[0]; KaluzaKleinReduction.Carrier cin = BianchiCosmology.carrierOf(cur), cout = BianchiCosmology.carrierOf(p);
            ConstrainedEvolutionSystem.ResetMap used = cur.resets.get(a); int qi = used.domainSpatialDim - ExactMatrices.rank(used.spatialJacobian); q.add(qi); axesUsed.add(a);
            ConstrainedEvolutionTheory.Trigger tp = ConstrainedEvolutionTheory.trigger(p); chi.add(tp.chi0); boolean quiescent = true; for (Rational x : cout.p) if (x.signum() <= 0) quiescent = false;
            Map<String, Object> st = new LinkedHashMap<>(); st.put("i", i + 1); st.put("carrier_in", cur.label()); st.put("carrier_out", p.label()); st.put("axis", a + 1); st.put("selection", sel.name()); st.put("selection_note", ax[1]); st.put("q_i", qi);
            st.put("x_plus_p", cout.p); st.put("x_plus_v", cout.v); st.put("x_plus_extents", Arrays.copyOf(p.basePoint, p.n())); st.put("constraint_out", cout.valid() && p.onConstraints(p.basePoint)); st.put("chi_plus", tp.chi0); st.put("r_i", "A_pre/A_post at the fold point");
            st.put("tie_isometric", ties.size() <= 1 ? "no tie" : BianchiCosmology.tieOrbit(op, cin).status()); st.put("quiescent_out_truncated", quiescent); st.put("field_metric_out", cout.G);
            if (tp.chi0.compareTo(ONE) >= 0) { st.put("tau_retrig", "0 (chi+ >= 1: immediate)"); stages.add(st); cur = p; continue; }
            if (jstar < 0) jstar = i + 1; Object[] ev = ConstrainedEvolutionTheory.eventCrossing(p, tp);
            if (ev == null) { st.put("tau_retrig", "NONE"); stages.add(st); stop = "UNDERSHOOT_NO_RETRIGGER[chi+ = " + tp.chi0 + " < 1, no crossing with chi increasing (exact)]"; break; }
            ConstrainedEvolutionTheory.Root r = ((ConstrainedEvolutionTheory.Root) ev[1]).refine(30); st.put("tau_retrig", r.show() + " (" + (((Integer) ev[0]) > 0 ? "forward" : "backward") + ", u = tau^" + tp.flow.N + ")"); stages.add(st);
            stop = timing == Timing.RETRIGGER_BEFORE_RELAX ? "RESATURATION_AT_ALGEBRAIC_POINT[first undershoot j* = " + (i + 1) + "; re-saturation at tau " + r.show() + "; the next stage needs an algebraic fold point (exact continuation not implemented)]" : "TIMING_BRANCH_STOP[" + timing + "]"; }
        int[] qa = new int[q.size()]; int sum = 0; for (int i = 0; i < qa.length; i++) { qa[i] = q.get(i); sum += qa[i]; } int bound = jstar < 0 ? D - 4 : Math.min(D - 4, jstar);
        Map<String, Object> dvs = null; if (qa.length >= 1 && qa.length <= D - 4) { int[] ax = new int[axesUsed.size()]; List<Integer> rem = new ArrayList<>(); for (int i = 0; i < s0.n(); i++) rem.add(i); for (int k = 0; k < ax.length; k++) ax[k] = rem.remove((int) axesUsed.get(k)); dvs = BianchiCosmology.directVsSequential(BianchiCosmology.carrierOf(s0), ax); }
        return new CascadeDynamicsResult(op, DerivationProvenance.CONDITIONAL, "CASCADE_DYNAMICS[D = " + D + ", selection " + sel + ", timing " + timing + ": N_events = " + qa.length + ", q_eff = " + sum + " <= min(D - 4, j*) = " + bound + "; stop " + stop + "; CONDITIONAL (FIXTURE content, KK comparator resets, declared selection and timing), never a prediction]",
                L("FIXTURE content law and transport", "KK circle comparator resets (EXTERNAL_COMPARATOR)", "selection rule " + sel + " declared", "timing branch " + timing + " declared (TIMING_ORDER_UNDERDETERMINED natively)", "Einstein frame normalised at each fold"), L("Q99-311", "Q99-3.7.2c", "Q99-3.7.2s"),
                CertifiedResult.c().put("D", D).put("stages", stages).put("q_i", qa).put("q_eff", sum).put("N_events", qa.length).put("chi", chi.toArray(new Rational[0])).put("j_star", jstar).put("bound", bound).put("stop_reason", stop).put("selection_rule_status", sel.name()).put("timing_branch", timing.name())
                        .put("timing_branches_collapsed", false).put("direct_vs_sequential", dvs).put("relaxation", "RELAXATION_LAW_ABSENT").map(), CertifiedResult.h().put("q_eff <= min(D - 4, j*)", sum <= bound).put("every stage on C_{d-1}", allOn(stages)).map()); }
    static boolean allOn(List<Map<String, Object>> st) { for (Map<String, Object> m : st) if (!Boolean.TRUE.equals(m.get("constraint_out"))) return false; return true; }
}
