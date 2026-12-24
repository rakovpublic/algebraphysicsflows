package mathematics.topology;

import java.util.*;

/**
 * Session 99 named typed results (prompt section 6.5). Each class is an immutable {@link CertifiedResult} with its own validity predicate over typed certificate fields;
 * the class simple name is the type declared in the S99 typed graph. Results are produced only by the concrete builders behind registered operations.
 */
public final class EventResults {
    private EventResults() {}
    static boolean st(CertifiedResult r, String... prefixes) { for (String p : prefixes) if (r.status().startsWith(p)) return true; return false; }
    static final String[] Q_KINDS = {"q_source", "q_sat", "q_event_native", "q_event_cmp", "q_mode", "q_shrink", "N_events", "q_eff"};

    public static final class ConstraintManifoldResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ConstraintManifoldResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return i("jacobian_rank") <= i("constraints") && i("tangent_dimension") == i("variables") - i("jacobian_rank") && z("regular") == (i("jacobian_rank") == i("constraints")); } }
    public static final class ConstraintPreservationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ConstraintPreservationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() {
            if (st(this, "RESET_TRANSPORT_NOT_DERIVED")) return has("preserved") && !z("preserved") && has("transport_derived") && !z("transport_derived") && has("post_fold_carrier") && has("pre_fold_used_as_post_fold") && !z("pre_fold_used_as_post_fold");
            return st(this, "CONSTRAINTS_PRESERVED") == z("preserved") && (st(this, "CONSTRAINTS_PRESERVED", "CONSTRAINT_NOT_PRESERVED", "VECTOR_FIELD_ABSENT")); } }
    public static final class KineticMetricResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public KineticMetricResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("forced_positive") && (st(this, "METRIC_ABSENT", "NATIVE_ROUTE_UNDERDETERMINED") || has("signature") && has("metric_provenance") && !s("metric_provenance").isEmpty()); } }
    public static final class ConstrainedHessianResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ConstrainedHessianResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("operator_available") || !s("metric_provenance").equals("NONE"); } }
    public static final class FlowResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public FlowResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "NOT_INTEGRABLE_EXACTLY", "VECTOR_FIELD_ABSENT")) return true; String law = s("composition_law"); return law.equals("AUTONOMOUS_GROUP_LAW") == s("time_form").equals("LOG_TIME_AUTONOMOUS") && z("composition_law_holds"); } }
    public static final class SaturationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SaturationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try {
            if (has("q_sat") || has("chi_a") || has("U") || has("q_sel") || has("q_frame") || z("numeric_nu") || s("content_law_provenance").trim().isEmpty()) return false;
            if (st(this,"SATURATION_FUNCTIONAL_ABSENT")) return !has("numerator") && !has("denominator") && !has("chi_at_base");
            return st(this,"SATURATION_FUNCTIONAL[") && z("scalar") && !s("numerator").isEmpty() && !s("denominator").isEmpty() && has("chi_at_base");
        } catch (RuntimeException malformed) { return false; } } }
    public static final class TriggerSurfaceResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public TriggerSurfaceResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return st(this, "TRIGGER_SURFACE_ABSENT", "TRIGGER_NOT_REACHED") || has("regular") && has("orientations"); } }
    public static final class SpatialFibrationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SpatialFibrationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return st(this, "SPATIAL_FIBRATION_ABSENT") || i("spatial_dimension") >= 1 && !z("inferred_from_phase_space"); } }
    public static final class DirectionalSaturationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public DirectionalSaturationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try {
            if (has("U") || has("q_sel") || has("q_frame") || has("chi_D") || z("inferred_from_scalar_chi") || z("tolerance_used")) return false;
            if (st(this, "DIRECTIONAL_SATURATION_DATA_ABSENT")) return !has("q_sat") && !z("exact_simultaneity_certificate");
            return st(this,"DIRECTIONAL_SATURATION[") && i("directions")>=1 && z("exact_simultaneity_certificate")==has("q_sat") && (!has("q_sat") || i("q_sat")>=1 && i("q_sat")<=i("directions"));
        } catch (RuntimeException malformed) { return false; } } }
    public static final class TransversalityResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public TransversalityResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "TRIGGER_NOT_REACHED", "VECTOR_FIELD_ABSENT", "TRIGGER_SURFACE_ABSENT")) return true; for (Map<String, Object> o : this.<Map<String, Object>>list("crossings")) { int sg = (Integer) o.get("chi_dot_sign"); boolean tan = (Boolean) o.get("tangential"); if (tan != (sg == 0)) return false; } return true; } }
    public static final class FoldDirectionResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public FoldDirectionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("eigenvalue_convention_used") && !z("s50_extremum_used") && (provenance().strict() ? st(this, "DIRECTION_DERIVED") : true) && (st(this, "DIRECTION_DERIVED") || has("missing")); } }
    public static final class ResetMapResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ResetMapResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (!z("q_from_spatial_fibres")) return false; if (has("q_event_native") && !s("q_event_native").startsWith("NOT_COMPUTABLE") && !z("native_map_derived")) return false;
            return !z("comparator_used_as_native") && (!has("rank_I_minus_dR") || z("declared_identification")); } }
    public static final class PostFoldCarrierResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public PostFoldCarrierResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return st(this, "POST_FOLD_CARRIER_ABSENT", "RESET_OUTPUT_FAILS_CONSTRAINT") || z("constraint_out") && z("produced_by_reset_map") && i("d_out") < i("d_in"); } }
    public static final class RelaxationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public RelaxationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("tolerance_inserted") && (st(this, "RELAXATION_LAW_ABSENT") || provenance() != DerivationProvenance.EXTERNAL_COMPARATOR || !st(this, "RELAXATION_LAW_DERIVED")); } }
    public static final class RetriggerResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public RetriggerResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return z("on_post_fold_carrier") && (st(this, "NO_RETRIGGER", "RETRIGGER_UNDEFINED") || has("interval_lo") && has("interval_hi") && q("interval_lo").compareTo(q("interval_hi")) <= 0); } }
    public static final class EventSequenceResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public EventSequenceResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { int sum = 0; for (int x : ints("q_i")) sum += x; return sum == i("q_eff") && ints("q_i").length == i("N_events") && has("stop_reason"); } }
    public static final class SimultaneousRankResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SimultaneousRankResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("q_event_inferred_from_q_sat") && !z("tolerance_used") && !z("separate_regions_merged") && (has("q_sat") == z("directional_data_present")); } }
    public static final class EventTheoremResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public EventTheoremResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { List<Map<String, Object>> parts = list("parts"); if (parts.size() != 6) return false; for (Map<String, Object> m : parts) if (!m.containsKey("native") || !m.containsKey("source_conditional") || !m.containsKey("comparator") || !m.containsKey("missing")) return false;
            return provenance() != DerivationProvenance.NATIVE || !z("comparator_closes_native"); } }
    public static final class CompactificationAmountResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public CompactificationAmountResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { for (Map<String, Object> r : this.<Map<String, Object>>list("rows")) { if (!r.get("q_source_provenance").equals("HARD_CORE")) return false; if (((Integer) r.get("q_eff_bound")) != ((Integer) r.get("D")) - 4) return false; if (Boolean.TRUE.equals(r.get("N_events_predicted"))) return false; } return !z("identifications_without_certificate"); } }
    public static final class GenericityResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public GenericityResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return provenance() == DerivationProvenance.CONDITIONAL && !z("derives_q_event") && !z("selection_rule"); } }
    public static final class TieOrbitResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public TieOrbitResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return provenance() == DerivationProvenance.CONDITIONAL && !z("selection_rule") && i("ties_checked") == i("ties_isometric") + i("ties_failing"); } }
    public static final class ComparatorResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ComparatorResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return (provenance() == DerivationProvenance.EXTERNAL_COMPARATOR || provenance() == DerivationProvenance.EXTERNAL_THEOREM || provenance() == DerivationProvenance.SOURCE_CONDITIONAL) && !z("closes_native_arrow") && !z("explains_N_le_11"); } }
    public static final class GaugeSpectrumResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public GaugeSpectrumResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return z("gauge_quotiented") && i("physical_growing_forward") >= 0 && i("constrained_solution_dimension") == i("time_translation") + i("sphere_moves"); } }
    public static final class NoMapResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public NoMapResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !st(this, "NO_MAP_THEOREM") || z("pair_consistent_with_quotes") && z("pair_inequivalent") && i("pair_rank_a") == i("pair_rank_b"); } }
    public static final class CascadeDynamicsResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public CascadeDynamicsResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { int sum = 0; for (int x : ints("q_i")) sum += x; return sum == i("q_eff") && i("q_eff") <= i("D") - 4 && has("stop_reason") && has("selection_rule_status") && !z("timing_branches_collapsed"); } }
    public static final class QDescentResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public QDescentResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("assigned_planes") && !z("clique_closure") && (!st(this, "GLOBAL_Q_DESCENT_DERIVED") || z("cocycle_trivial") && z("all_laws_hold")); } }
    public static final class SelectorResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SelectorResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("preselected_star") && !z("invariant_used_as_selector") && (st(this, "A3_SELECTED") == z("selected")) && (!z("kempf_equals_hn") || z("model_equivalence")); } }
    public static final class SpectralTripleConstructionResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SpectralTripleConstructionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("comparator_as_construction") && (!z("constructed") || z("axioms_checked")); } }
    public static final class E8ClassificationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public E8ClassificationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return (!st(this, "E8_CLASSIFICATION_EXHAUSTIVE") || z("coverage_certificate")) && !z("vinberg_outside_scope") && !z("hard_coded_sm") && !z("adjoint_chirality"); } }
    public static final class ChiralSectorResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ChiralSectorResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("spin_structure_chosen") && !z("inserted_fixed_point") && !z("chirality_on_self_conjugate"); } }
}
