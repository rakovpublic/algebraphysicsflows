package mathematics.topology;

import java.util.*;

/**
 * Session 100 named typed results (T8071, prompt section 6.5). Each class is an immutable {@link CertifiedResult} with its own validity predicate over typed certificate fields;
 * the class simple name is the type declared in the S100 typed graph. Rank quantities are kept in separate fields (q_source, q_sel, q_frame, q_sat, q_metric, q_event_native,
 * q_event_cmp, q_burst, N_events, q_eff) and are never coerced into one another (Rules 182, 185, locks C53, C57).
 */
public final class S100Results {
    private S100Results() {}
    static boolean st(CertifiedResult r, String... p) { for (String x : p) if (r.status().startsWith(x)) return true; return false; }
    static boolean absentOr(CertifiedResult r, String k, String prefix) { return !r.has(k) || String.valueOf(r.certificate().get(k)).startsWith(prefix); }
    abstract static class R extends CertifiedResult { private static final long serialVersionUID = 1L;
        R(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); } }

    /** OT1: U_ab, trace identity, measure branch, zero-measure exclusions, kernel class. */
    public static final class OccupancyTensorResult extends R { private static final long serialVersionUID = 1L;
        public OccupancyTensorResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "OCCUPANCY_TENSOR_NOT_COMPUTABLE")) return !has("U"); return has("U") && has("trace_identity") && has("measure_branch") && has("kernel") && !has("q_sat") && z("symmetric"); } }
    /** OT2/OT3: E_min = ker(U# - lambda_min), q_sel by exact multiplicity. */
    public static final class SelectionSubspaceResult extends R { private static final long serialVersionUID = 1L;
        public SelectionSubspaceResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "SELECTION_NOT_COMPUTABLE")) return !has("q_sel"); return has("q_sel") && i("q_sel") >= 1 && z("multiplicity_exact") && z("metric_sharp_used") && !has("q_sat") && (!z("lambda_min_rational") || i("e_min_dimension") == i("q_sel")); } }
    /** Source-frame minimisers and q_frame (C53). */
    public static final class SourceFrameSelectionResult extends R { private static final long serialVersionUID = 1L;
        public SourceFrameSelectionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "SOURCE_FRAME_DATA_ABSENT")) return !has("q_frame"); return has("q_frame") && has("reading") && has("frame_g_orthonormal") && z("frame_g_orthonormal") && (z("eigenframe") || !z("q_frame_identified_with_q_sel")); } }
    /** OT3: stratum codimension by exact tangent rank. */
    public static final class SelectionCodimensionResult extends R { private static final long serialVersionUID = 1L;
        public SelectionCodimensionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("rows").size() > 0 && z("general_formula_holds") && z("diagonal_formula_holds") && s("genericity_transfer").startsWith("GENERICITY_NOT_TRANSFERRED") == !z("first_hit_transversality_certified"); } }
    /** OT4 / SF1: least occupancy vs capacity vs residual isoperimetric rules. */
    public static final class SelectionRuleComparison extends R { private static final long serialVersionUID = 1L;
        public SelectionRuleComparison(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("argmin_U") && has("isoperimetric") && (st(this, "SELECTION_RULES_DISTINCT") == !z("all_rules_agree")) && !z("bridge_silently_resolved"); } }
    /** CD1 product-region certificate. */
    public static final class ProductRegionResult extends R { private static final long serialVersionUID = 1L;
        public ProductRegionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "PRODUCT_CERTIFICATE_FAILED")) return !has("phi"); return z("constant_fibre_length") && z("area_identity_holds") && has("phi"); } }
    /** CD1 capacity ratio C_post / C_pre = 1 - phi and chi+. */
    public static final class CapacityRatioResult extends R { private static final long serialVersionUID = 1L;
        public CapacityRatioResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("phi") && has("capacity_ratio") && q("capacity_ratio").add(q("phi")).equals(mathematics.numbers.Rational.ONE) && has("f") && !z("f_numeric_production") && has("premises"); } }
    /** CD2 timing trichotomy by sign(phi - f). */
    public static final class TimingBranchResult extends R { private static final long serialVersionUID = 1L;
        public TimingBranchResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("branches").size() == 3 && !z("fixture_decides_timing") && has("equality_semantics"); } }
    /** CD3 / CD4 burst as a word of rank-one events. */
    public static final class BurstResult extends R { private static final long serialVersionUID = 1L;
        public BurstResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("q_burst") && has("events") && i("q_burst") == list("events").size() && !z("stored_as_event_rank") && has("hypotheses"); } }
    /** NR1 metric projection completion (SINGLE / PROJECTOR). */
    public static final class MetricResetResult extends R { private static final long serialVersionUID = 1L;
        public MetricResetResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("completion") && has("q_metric") && s("q_event_native").startsWith("NOT_COMPUTABLE") && i("q_metric") == i("kernel_dimension") && has("choice_space"); } }
    /** First hit of Sigma from an initial datum. */
    public static final class FirstHitResult extends R { private static final long serialVersionUID = 1L;
        public FirstHitResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "VECTOR_FIELD_ABSENT")) return !has("first_hit"); if (st(this, "BY_CONSTRUCTION")) return z("initial_on_sigma"); return has("first_hit") && !z("initial_on_sigma") && has("exact_isolation"); } }
    /** Per-instance hard-core consistency test (q_source = 1). */
    public static final class HardCoreTestResult extends R { private static final long serialVersionUID = 1L;
        public HardCoreTestResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return i("q_source") == 1 && "HARD_CORE".equals(s("q_source_provenance")) && list("rows").size() > 0 && !z("hard_core_derived"); } }
    /** Compactification amount table v2. */
    public static final class CompactificationAmountTable extends R { private static final long serialVersionUID = 1L;
        public CompactificationAmountTable(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("rows").size() > 0 && !z("hardcoded_D_minus_4"); } }
    /** Compression-order lemma (C47). */
    public static final class CompressionResult extends R { private static final long serialVersionUID = 1L;
        public CompressionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("h_hom") && (z("h_hom") || has("deviation")); } }
    /** Direct (T^q) vs burst (q circles) carrier comparison. */
    public static final class DirectBurstResult extends R { private static final long serialVersionUID = 1L;
        public DirectBurstResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("direct") && has("burst") && z("field_content_equal") == st(this, "HARD_CORE_INDISTINGUISHABLE"); } }
    /** Endpoint check (CD4). */
    public static final class EndpointResult extends R { private static final long serialVersionUID = 1L;
        public EndpointResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("endpoint") && has("stop_condition") && !z("physical_identification"); } }
    /** P7 per-component / per-vertex invariant plane variety Inv_2. */
    public static final class InvariantPlaneVariety extends R { private static final long serialVersionUID = 1L;
        public InvariantPlaneVariety(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("components").size() > 0 && !z("local_choice_made"); } }
    /** Q extension / fibre product. */
    public static final class QExtensionResult extends R { private static final long serialVersionUID = 1L;
        public QExtensionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return !z("local_choice_made") && has("rows") && (!st(this, "Q_DETERMINED") || z("fibre_product_certificate")); } }
    /** Path-groupoid independence via cycle basis (C52, C59). */
    public static final class PathIndependenceResult extends R { private static final long serialVersionUID = 1L;
        public PathIndependenceResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return z("cycle_basis_complete") && !z("sampled_walks") && list("components").size() > 0; } }
    /** Global descent existence / uniqueness / obstruction. */
    public static final class DescentResult extends R { private static final long serialVersionUID = 1L;
        public DescentResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("existence") && has("uniqueness") && !z("cech_h1_used_without_cover") && !z("local_choice_made") && (!st(this, "Q_DESCENT_OBSTRUCTED") || has("witness")); } }
    /** A3 selector theorem: equivariance, existence, uniqueness, compatibility (Rule 194). */
    public static final class A3SelectorTheoremResult extends R { private static final long serialVersionUID = 1L;
        public A3SelectorTheoremResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { List<Map<String, Object>> cs = list("candidates"); if (cs.isEmpty()) return false; boolean any = false; for (Map<String, Object> c : cs) { boolean all = Boolean.TRUE.equals(c.get("equivariance")) && Boolean.TRUE.equals(c.get("existence")) && Boolean.TRUE.equals(c.get("uniqueness")) && Boolean.TRUE.equals(c.get("compatibility")); if (all) any = true; }
            return any == st(this, "A3_SELECTED") && !z("invariant_used_as_selector"); } }
    /** Fermionic realisation: five separately certified components (Rule 195, C50). */
    public static final class FermionicRealizationResult extends R { private static final long serialVersionUID = 1L;
        public FermionicRealizationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("components").size() == 5 && !z("gauge_rep_certifies_fermions") && !z("dimension_match_certifies_carrier"); } }
    /** E8 Kac-coordinate grading scan (Rule 190, C49, C51). */
    public static final class KacGradingResult extends R { private static final long serialVersionUID = 1L;
        public KacGradingResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("label") && (s("label").equals("SCAN") || s("label").equals("NATIVE-INDUCED")) && z("cap_hit") == st(this, "SEARCH_INCOMPLETE") && !z("multiplicity_read_as_family_number"); } }
    /** Quote-criterion evaluation (KA1); never changes adoption (Rule 193). */
    public static final class QuoteCriterionResult extends R { private static final long serialVersionUID = 1L;
        public QuoteCriterionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("criteria").size() > 0 && !z("adoption_changed") && s("adoption").equals("NOT YET"); } }
    /** Spin lifts / burst index / Lorentz lemma records. */
    public static final class SpinIndexResult extends R { private static final long serialVersionUID = 1L;
        public SpinIndexResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("record") && !z("chirality_claimed_native"); } }
}
