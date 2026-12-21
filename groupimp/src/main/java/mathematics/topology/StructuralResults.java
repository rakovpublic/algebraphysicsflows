package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 98 named typed results (prompt section 6.5). Each class is an immutable {@link CertifiedResult} with its own validity predicate over the certificate fields; the class
 * simple name is the type declared in the S98 typed graph. Results are produced only by the concrete builders behind registered operations.
 */
public final class StructuralResults {
    private StructuralResults() {}
    static boolean st(CertifiedResult r, String... prefixes) { for (String p : prefixes) if (r.status().startsWith(p)) return true; return false; }

    /** Exact spectral / Jordan data of one operator. */
    public static final class SpectralDecompositionResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SpectralDecompositionResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { int dim = i("dimension"), tot = i("residual_degree"); List<Map<String, Object>> ev = list("eigenvalues");
            for (Map<String, Object> e : ev) { int alg = (Integer) e.get("algebraic"), geo = (Integer) e.get("geometric"); int[] b = (int[]) e.get("jordan_blocks"); int s = 0; for (int x : b) s += x; if (geo > alg || s != alg || b.length != geo) return false; tot += alg; }
            return tot == dim && (!z("self_adjoint_fast_path") || z("inner_product_certified")); } }
    /** Isotypic decomposition of a finite-group representation (character projectors / class sums). */
    public static final class IsotypicResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public IsotypicResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { int s = 0; for (int[] comp : this.<int[]>list("components")) s += comp[0]; return z("finite_group_certified") && s == i("dimension") && (z("absolutely_irreducible") == (i("character_norm") == 1)); } }
    /** Spectral flow of a self-adjoint family on [a, b]. */
    public static final class SpectralFlowResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public SpectralFlowResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { if (!z("inner_product_certified")) return status().startsWith("SELF_ADJOINTNESS_NOT_CERTIFIED"); int[] ia = ints("inertia_a"), ib = ints("inertia_b"); return i("spectral_flow") == ib[0] - ia[0] || status().startsWith("ENDPOINT_DEGENERATE"); } }
    /** Morse index with explicit sign convention and time orientation. */
    public static final class MorseIndexResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public MorseIndexResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { int k = i("index"); return k >= 0 && k <= i("dimension") && has("orientation") && has("convention"); } }
    /** Crossing classification of a one-parameter family at a crossing. */
    public static final class CrossingResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public CrossingResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !status().startsWith("GENUINE") || z("crossing_form_nondegenerate"); } }
    /** Isotropy lattice / subgroup census with fixed-space dimensions and axial subgroups. */
    public static final class IsotropyResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public IsotropyResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { int tot = 0, ax = 0; for (int[] r : this.<int[]>list("classes")) { tot += r[1]; if (r[2] == 1) ax++; } return tot == i("subgroups") && ax == i("axial_classes") && z("enumeration_complete"); } }
    /** Bifurcation / branching / Lyapunov-Schmidt / admissibility result. */
    public static final class BifurcationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public BifurcationResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        public String qFoldCandidate() { return s("q_fold_candidate"); }
        protected boolean check() { boolean branches = !this.<Object>list("branches").isEmpty(); if (branches && (!z("nonlinear_residual") || !allHypothesesPass())) return false;
            if (!z("nonlinear_residual") && !(st(this, "REDUCTION_LINEAR_ONLY", "BRANCHING_HYPOTHESES_FAIL", "LINEAR_SPECTRAL_DATA", "MODE_FOLD_MAP_ABSENT", "LYAPUNOV_SCHMIDT_NOT_DEFINED"))) return false;
            return !s("q_fold_candidate").matches("\\d+") || z("native_map"); } }
    /** Persistence radius of a critical spectral cluster. */
    public static final class PersistenceResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public PersistenceResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !status().startsWith("PERSISTENT") || (q("gap").signum() > 0 && q("radius_frobenius_squared").equals(q("gap").multiply(q("gap")).divide(Rational.of(4)))); } }
    /** Compactification-rank theorem R1-R5 with identification lemmas. */
    public static final class RankTheoremResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public RankTheoremResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { if (!s("q_fold_provenance").equals("HARD_CORE")) return false; for (Object l : this.<Object>list("identification_lemmas")) if (!String.valueOf(l).contains("NOT_IDENTIFIED")) return false; return has("R1") && has("R2") && has("R3") && has("R4"); } }
    /** Post-fold carrier K_{d,m} -> K_{d-1,m+1} (Einstein-frame KK reduction on a circle). */
    public static final class CarrierTransitionResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public CarrierTransitionResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !st(this, "CARRIER_PRESERVED") || (z("constraint_in") && z("constraint_out") && q("denominator").signum() > 0 && i("d_out") == i("d_in") - 1 && i("m_out") == i("m_in") + 1 && provenance() == DerivationProvenance.SOURCE_CONDITIONAL); } }
    /** Occupancy second variation (bilinear form; operator only with an inner product). */
    public static final class StabilityOperatorResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public StabilityOperatorResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !z("operator_available") || !s("norm_provenance").equals("NONE"); } }
    /** nu-trigger bridge (section 3.4). */
    public static final class NuTriggerBridgeResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public NuTriggerBridgeResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !z("numeric_nu_in_trigger") && !z("nu_equals_nu_bulk") && has("continuity_law") && has("content_law") && has("verdict"); } }
    /** Stage-indexed cascade recurrence. */
    public static final class CascadeResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public CascadeResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return s("ratio_orientation").equals("A_pre/A_post") && !s("selection_rule").isEmpty() && has("timing_branch") && i("events") <= i("endpoint_bound"); } }
    /** Deformation / obstruction / moduli result with governing-complex certificate. */
    public static final class DeformationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public DeformationResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { if (has("H1") && !z("governing_complex_certified")) return false; return !z("family_count_from_cohomology"); } }
    /** Q shared-vertex morphisms, groupoid laws and loop holonomy. */
    public static final class QMorphismResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public QMorphismResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !z("clique_closure") && (!st(this, "GLUING_DERIVED") || (z("groupoid_laws") && z("holonomy_consistent"))); } }
    /** A3 star structure / selector / A3 -> finite map. */
    public static final class StarAnalysisResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public StarAnalysisResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !st(this, "A3_SELECTOR_DERIVED") || z("native_discriminator"); } }
    /** Exceptional Lie data / highest-weight module. */
    public static final class ExceptionalRepresentationResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ExceptionalRepresentationResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !has("weyl_dimension") || !has("freudenthal_total") || i("weyl_dimension") == i("freudenthal_total"); } }
    /** Derived subalgebra / embedding from a carrier. */
    public static final class EmbeddingResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public EmbeddingResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return z("derived_from_carrier") && !z("hard_coded_subgroup"); } }
    /** Branching along a derived embedding. */
    public static final class BranchingResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public BranchingResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return z("derived_from_carrier") && !z("hypercharge_inserted") && i("total_dimension") == i("module_dimension"); } }
    /** G_0-conjugacy / classification scope (bounded). */
    public static final class ConjugacyResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ConjugacyResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return i("lower_bound") <= i("upper_bound") && (!st(this, "E8_CARRIER_CLASSIFICATION_COMPLETE") || z("exhaustive_parametrisation_proof")) && (!st(this, "G0_CLASSES_DECIDED") || i("lower_bound") == i("upper_bound")); } }
    /** Ordinary / equivariant index. */
    public static final class IndexResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public IndexResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { if (st(this, "EQUIVARIANT_INDEX_REGULAR_REPRESENTATION")) return z("free_action") && z("lift_certified") && z("operator_equivariant"); if (has("index") && has("kernel_even") && has("kernel_odd")) return i("index") == i("kernel_even") - i("kernel_odd"); return true; } }
    /** Anomaly traces on typed representation data. */
    public static final class AnomalyResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public AnomalyResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return !st(this, "ANOMALY_FREE_DERIVED") || z("derived_representation"); } }
    /** Result of an extension operation on an existing algebra. */
    public static final class ExtensionResult extends CertifiedResult { private static final long serialVersionUID = 1L;
        public ExtensionResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, status, a, q, c, h); }
        protected boolean check() { return has("scope"); } }
}
