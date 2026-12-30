package mathematics.topology;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 100 named typed results (T8071, prompt section 6.5). Each class is an immutable {@link CertifiedResult} with its own validity predicate over typed certificate fields;
 * the class simple name is the type declared in the S100 typed graph. Rank quantities are kept in separate fields (q_source, q_sel, q_frame, q_sat, q_metric, q_event_native,
 * q_event_cmp, q_burst, N_events, q_eff) and are never coerced into one another (Rules 182, 185, locks C53, C57).
 */
public final class S100Results {
    private S100Results() {}
    /** Discrete source axes and the continuous extension are distinct readings,not physical adoptions. */
    public enum SelectionClassification { FRAME_AXIS_SELECTION, CONTINUOUS_SPECTRAL_SELECTION, EIGENFRAME_CASE, FRAME_DATA_ABSENT, UNDERDETERMINED }
    static boolean occupancyOnly(CertifiedResult r) { return !r.has("q_sat") && !r.has("chi_D") && !r.has("chi_a") && !r.has("directional_saturation"); }
    static boolean st(CertifiedResult r, String... p) { for (String x : p) if (r.status().startsWith(x)) return true; return false; }
    static boolean absentOr(CertifiedResult r, String k, String prefix) { return !r.has(k) || String.valueOf(r.certificate().get(k)).startsWith(prefix); }
    abstract static class R extends CertifiedResult { private static final long serialVersionUID = 1L;
        R(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); } }

    /** OT1: U_ab, trace identity, measure branch, zero-measure exclusions, kernel class. */
    public static final class OccupancyTensorResult extends R { private static final long serialVersionUID = 1L;
        public OccupancyTensorResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try { return occupancyOnly(this) && OccupancySelectionTheory.validOccupancyTensor(this); } catch (RuntimeException malformed) { return false; } } }
    /** OT2/OT3: E_min = ker(U# - lambda_min), q_sel by exact multiplicity. */
    public static final class SelectionSubspaceResult extends R { private static final long serialVersionUID = 1L;
        public SelectionSubspaceResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try { if (!occupancyOnly(this)) return false; if (st(this, "SELECTION_NOT_COMPUTABLE")) return !has("q_sel") && !has("e_min_basis"); return st(this,"E_MIN[") && has("q_sel") && i("q_sel") >= 1 && i("q_sel") <= i("n") && z("multiplicity_exact") && z("metric_sharp_used") && (!z("lambda_min_rational") || i("e_min_dimension") == i("q_sel")); } catch (RuntimeException malformed) { return false; } }
        public SelectionClassification classification() { if (!valid()) throw new IllegalStateException("invalid selection certificate"); return st(this,"SELECTION_NOT_COMPUTABLE") ? SelectionClassification.UNDERDETERMINED : SelectionClassification.CONTINUOUS_SPECTRAL_SELECTION; } }
    /** Source-frame minimisers and q_frame (C53). */
    public static final class SourceFrameSelectionResult extends R { private static final long serialVersionUID = 1L;
        public SourceFrameSelectionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try {
            if (!occupancyOnly(this)) return false;
            if (st(this, "FRAME_AND_TENSOR_ABSENT")) return !has("q_frame") && !has("q_sel") && !z("frame_supplied") && !z("tensor_supplied");
            if (st(this, "SOURCE_FRAME_DATA_ABSENT")) return !has("q_frame") && !has("q_sel") && !z("frame_supplied") && z("tensor_supplied");
            if (st(this, "OCCUPANCY_TENSOR_ABSENT")) return !has("q_frame") && !has("q_sel") && z("frame_supplied") && !z("tensor_supplied");
            return st(this, "SOURCE_FRAME_SELECTION") && z("frame_supplied") && z("tensor_supplied") && OccupancySelectionTheory.validSourceFrame(this);
        } catch (RuntimeException malformed) { return false; } }
        public SelectionClassification classification() {
            if (!valid()) throw new IllegalStateException("invalid source-frame certificate");
            if (st(this,"FRAME_AND_TENSOR_ABSENT","SOURCE_FRAME_DATA_ABSENT")) return SelectionClassification.FRAME_DATA_ABSENT;
            if (st(this,"OCCUPANCY_TENSOR_ABSENT")) return SelectionClassification.UNDERDETERMINED;
            return z("eigenframe") ? SelectionClassification.EIGENFRAME_CASE : SelectionClassification.FRAME_AXIS_SELECTION;
        } }
    /** OT3: stratum codimension by exact tangent rank. */
    public static final class SelectionCodimensionResult extends R { private static final long serialVersionUID = 1L;
        public SelectionCodimensionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("rows").size() > 0 && z("general_formula_holds") && z("diagonal_formula_holds") && s("genericity_transfer").startsWith("GENERICITY_NOT_TRANSFERRED") == !z("first_hit_transversality_certified"); } }
    /** OT4 / SF1: least occupancy vs capacity vs residual isoperimetric rules. */
    public static final class SelectionRuleComparison extends R { private static final long serialVersionUID = 1L;
        public SelectionRuleComparison(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try{return has("argmin_U") && has("isoperimetric") && (st(this, "SELECTION_RULES_DISTINCT") == !z("all_rules_agree")) && !z("bridge_silently_resolved") && provenance()==DerivationProvenance.CONDITIONAL && "AD-224".equals(s("author_decision")) && "LEAST_OCCUPANCY".equals(s("primary_axis_criterion")) && Objects.equals(certificate().get("selected_axes"),certificate().get("argmin_U")) && !z("geometric_override_adopted");}catch(RuntimeException x){return false;} } }
    /** CD1 product-region certificate. */
    public static final class ProductRegionResult extends R { private static final long serialVersionUID = 1L;
        public ProductRegionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { if (st(this, "PRODUCT_CERTIFICATE_FAILED")) return !has("phi"); return z("constant_fibre_length") && z("area_identity_holds") && has("phi"); } }
    /** CD1 capacity ratio C_post / C_pre = 1 - phi and chi+. */
    public static final class CapacityRatioResult extends R { private static final long serialVersionUID = 1L;
        public CapacityRatioResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try{return has("phi") && has("capacity_ratio") && q("capacity_ratio").add(q("phi")).equals(mathematics.numbers.Rational.ONE) && has("f") && !z("f_numeric_production") && has("premises") && provenance()==DerivationProvenance.SOURCE_CONDITIONAL && "AD-225".equals(s("author_decision")) && !z("native_kk_derived") && !z("kk_closes_missing_compactification") && "NOT_CHECKED".equals(hypotheses().get("KK relation (source-conditional)"));}catch(RuntimeException x){return false;} } }
    /** CD2 timing trichotomy by sign(phi - f). */
    public static final class TimingBranchResult extends R { private static final long serialVersionUID = 1L;
        public TimingBranchResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try{return list("branches").size() == 3 && !z("fixture_decides_timing") && has("equality_semantics") && provenance()==DerivationProvenance.SOURCE_CONDITIONAL && "AD-226".equals(s("author_decision")) && z("serialization_required") && !z("ordering_policy_adopted") && !z("equality_fires_native_event") && !z("simultaneous_collapse_adopted");}catch(RuntimeException x){return false;} } }
    /** CD3 / CD4 burst as a word of rank-one events. */
    public static final class BurstResult extends R { private static final long serialVersionUID = 1L;
        public BurstResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("q_burst") && has("events") && i("q_burst") == list("events").size() && !z("stored_as_event_rank") && has("hypotheses"); } }
    /** NR1 metric projection completion (SINGLE / PROJECTOR). */
    public static final class MetricResetResult extends R { private static final long serialVersionUID = 1L;
        public MetricResetResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try{return has("completion") && has("q_metric") && s("q_event_native").startsWith("NOT_COMPUTABLE") && i("q_metric") == i("kernel_dimension") && has("choice_space") && provenance()==DerivationProvenance.SOURCE_CONDITIONAL && "AD-228".equals(s("author_decision")) && !z("completion_adopted");}catch(RuntimeException x){return false;} }

        /** T15744: relative orientation of the linear quotient by ker(h), conditional on a
         * supplied signed generator and ambient chart sign. Columns are ordered lifts of a
         * quotient basis. This selects neither a fold sign nor an embedded physical leaf.
         */
        public int declaredQuotientOrientationSign(RationalVector signedNormal, RationalMatrix lifts, int ambientChartSign) {
            Object payload = certificate().get("h");
            if (!valid() || i("q_metric") != 1 || !(payload instanceof Rational[][])
                    || signedNormal == null || lifts == null || Math.abs(ambientChartSign) != 1)
                throw new IllegalArgumentException("exact rank-one metric cut and supplied orientation data required");
            RationalMatrix h = new RationalMatrix((Rational[][]) payload);
            int n = h.rows();
            if (n < 2 || h.columns() != n || signedNormal.dimension() != n
                    || lifts.rows() != n || lifts.columns() != n - 1 || h.rank() != n - 1)
                throw new IllegalArgumentException("incompatible quotient dimensions");
            RationalVector residual = h.multiply(signedNormal);
            Rational[][] columns = new Rational[n][n];
            for (int j = 0; j < n; j++) {
                if (residual.get(j).signum() != 0)
                    throw new IllegalArgumentException("normal must generate the metric kernel");
                columns[j][0] = signedNormal.get(j);
                for (int k = 1; k < n; k++) columns[j][k] = lifts.get(j, k - 1);
            }
            int sign = new RationalMatrix(columns).determinant().signum();
            if (sign == 0) throw new IllegalArgumentException("normal and lifts must form an ambient basis");
            return ambientChartSign * sign;
        }
    }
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
        protected boolean check() { return has("direct") && has("burst") && (st(this, "FIELD_CONTENT_EQUAL", "DISTINGUISHABLE")) && z("field_content_equal") == st(this, "FIELD_CONTENT_EQUAL"); } }
    /** Endpoint check (CD4). */
    public static final class EndpointResult extends R { private static final long serialVersionUID = 1L;
        public EndpointResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return has("endpoint") && has("stop_condition") && !z("physical_identification"); } }
    /** P7 per-component / per-vertex invariant plane variety Inv_2. */
    public static final class InvariantPlaneVariety extends R { private static final long serialVersionUID = 1L;
        public InvariantPlaneVariety(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try {
            if(list("components").isEmpty()||z("local_choice_made"))return false;
            if(!Arrays.asList("LocalCarrierAtlas.p7-matrix-presentation","LocalCarrierAtlas.p7-glued-matrix-presentation","LocalCarrierAtlas.p7-shared-matrix-presentation").contains(operation()))return true;
            if(!executionValid())return false;String inputHash=String.valueOf(((Map<?,?>)certificate().get("execution")).get("input_hash"));
            for(Object value:list("components")){Map<?,?> c=(Map<?,?>)value;
                if(!c.containsKey("cycle_holonomies")){if(!"RESOURCE_OR_PROFILE_LIMITED_NOT_OBSTRUCTED".equals(c.get("exact_status")))return false;continue;}
                List<?> H=(List<?>)c.get("cycle_holonomies"),rows=(List<?>)c.get("holonomy_base_actions");if(rows.size()!=H.size()||((List<?>)c.get("invariance_ideal_generators_by_cycle")).size()!=H.size())return false;
                for(int i=0;i<rows.size();i++){Map<?,?> row=(Map<?,?>)rows.get(i);if(!Integer.valueOf(i).equals(row.get("cycle_index"))||!Integer.valueOf(i).equals(row.get("invariance_equations_cycle_index"))||!(row.get("matrix_rank") instanceof Integer)||!(row.get("is_identity_matrix") instanceof Boolean))return false;int rank=(Integer)row.get("matrix_rank");
                    if(rank<0||rank>5||!Boolean.valueOf(rank==5).equals(row.get("is_automorphism"))||Boolean.TRUE.equals(row.get("is_identity_matrix"))&&rank!=5)return false;
                    if(!("T8340."+inputHash+"."+c.get("component")+"."+i).equals(row.get("assertion_id")))return false;
                    if(!(rank==5?"IDENTITY_ON_COMMON_INV2_BASE":"AUTOMORPHISM_NOT_ESTABLISHED").equals(row.get("base_variety_action"))||!(rank==5?"INVERTIBLE_COMMON_INVARIANCE_IMPLIES_SAME_GRASSMANN_POINT":"NOT_APPLICABLE").equals(row.get("proof")))return false;
                    for(String flag:Arrays.asList("plane_existence_derived","emptiness_inferred_from_nonidentity","tautological_fibre_triviality_derived","global_trivialization_derived"))if(!Boolean.FALSE.equals(row.get(flag)))return false;
                }
            }return true;
        }catch(RuntimeException malformed){return false;} } }
    /** Q extension / fibre product. */
    public static final class QExtensionResult extends R { private static final long serialVersionUID = 1L;
        public QExtensionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try {if(z("local_choice_made")||!has("rows")||st(this,"Q_DETERMINED")&&!z("fibre_product_certificate"))return false;if(!"LocalCarrierAtlas.p7-q-descent-presentation".equals(operation()))return true;
            if(!executionValid()||z("physical_Q_or_A3_derived")||!z("independent_of_spatial_spectral_flags")||!"SCHEME_FIBRE_PRODUCTS_OF_ALL_ACTUAL_SHARED_IDENTICAL_CANONICAL_FIBRES_NOT_PHYSICAL_Q".equals(s("fibre_product_certificate_scope")))return false;
            Set<String> roots=new HashSet<>(),vertices=new HashSet<>();boolean complete=i("off_component_vertices")==0;
            for(Map<String,Object> r:this.<Map<String,Object>>list("root_modules")){if(!roots.add((String)r.get("component"))||!(r.get("invariant_plane_ideal") instanceof Map))return false;Map<?,?> ideal=(Map<?,?>)r.get("invariant_plane_ideal");if(((List<?>)ideal.get("plucker_variables")).size()!=10||((List<?>)ideal.get("plucker_ideal_generators")).size()!=5||((List<?>)ideal.get("invariance_ideal_generators_by_cycle")).size()!=((List<?>)r.get("generators")).size())return false;complete&=classified(r);}
            for(Map<String,Object> v:this.<Map<String,Object>>list("rows")){if(!vertices.add((String)v.get("occurrence")))return false;if(!v.containsKey("variety_transport")){if(!"INPUT_MISSING_VERTEX_OUTSIDE_CAPTURED_TRANSPORT_COMPONENT".equals(v.get("root_status"))||!Integer.valueOf(-1).equals(((List<?>)v.get("address")).get(1)))return false;complete=false;continue;}Map<?,?> t=(Map<?,?>)v.get("variety_transport");if(!roots.contains(t.get("root_component"))||!t.get("root_component").equals(v.get("component"))||!Boolean.TRUE.equals(t.get("projective_nonzero_required"))||!Boolean.TRUE.equals(t.get("entire_variety_not_chosen_plane"))||!"I_vertex(p)=I_root(exterior_square_inverse*p)".equals(t.get("ideal_definition")))return false;complete&=Boolean.TRUE.equals(t.get("isomorphism_verified"));for(String key:Arrays.asList("inverse_transport","exterior_square","exterior_square_inverse")){Map<?,?> matrix=(Map<?,?>)t.get(key);int n="inverse_transport".equals(key)?5:10;if(!Integer.valueOf(n).equals(matrix.get("rows"))||!Integer.valueOf(n).equals(matrix.get("columns")))return false;}}
            Set<String> expected=new HashSet<>(),actual=new HashSet<>();Map<String,Integer> counts=new TreeMap<>();
            for(Map<String,Object> g:this.<Map<String,Object>>list("shared_fibres")){List<?> ids=(List<?>)g.get("occurrences");if(!vertices.containsAll(ids)||!presentation(g.get("fibre_product_presentation"),ids,roots))return false;complete&=classified(g.get("simultaneous_single_fibre_equaliser"))&&Boolean.TRUE.equals(((Map<?,?>)g.get("fibre_product_presentation")).get("complete"));for(int a=0;a<ids.size();a++)for(int b=a+1;b<ids.size();b++){String x=(String)ids.get(a),y=(String)ids.get(b);if(!x.split(":")[0].equals(y.split(":")[0]))if(!expected.add(g.get("fibre")+"|"+x+"|"+y))return false;}}
            int index=0;for(Map<String,Object> p:this.<Map<String,Object>>list("overlap_candidates")){String x=(String)p.get("first"),y=(String)p.get("second");if(!Integer.valueOf(++index).equals(p.get("candidate"))||!actual.add(p.get("fibre")+"|"+x+"|"+y)||!presentation(p.get("fibre_product_presentation"),Arrays.asList(x,y),roots))return false;Map<?,?> m=(Map<?,?>)p.get("equaliser");String status=String.valueOf(m.get("exact_status"));counts.put(status,counts.getOrDefault(status,0)+1);complete&=classified(m)&&Boolean.TRUE.equals(((Map<?,?>)p.get("fibre_product_presentation")).get("complete"));}
            return expected.equals(actual)&&index==i("overlap_candidate_count")&&counts.equals(certificate().get("overlap_candidate_status_counts"))&&z("fibre_product_certificate")==complete;
        }catch(RuntimeException malformed){return false;} }
        private static boolean classified(Object raw){if(!(raw instanceof Map))return false;Map<?,?> m=(Map<?,?>)raw;return Boolean.TRUE.equals(m.get("semisimple_certificate_pass"))&&Arrays.asList("DETERMINED","MODULI","OBSTRUCTED_EMPTY").contains(m.get("exact_status"));}
        private static boolean presentation(Object raw,List<?> ids,Set<String> roots){
            if(!(raw instanceof Map))return false;Map<?,?> p=(Map<?,?>)raw;if(!"CLOSED_SUBSCHEME_OF_COMMON_PROJECTIVE_P9".equals(p.get("scheme_model"))||!Boolean.TRUE.equals(p.get("projective_nonzero_required"))||!Boolean.FALSE.equals(p.get("additional_glued_fibre_constraints_included"))||!(p.get("complete") instanceof Boolean)||!Integer.valueOf(64).equals(p.get("coefficient_mask_cap")))return false;
            boolean complete=Boolean.TRUE.equals(p.get("complete"));List<?> rad=(List<?>)p.get("common_field_generators_squared");if(rad.size()>20||!Integer.valueOf(2<<rad.size()).equals(p.get("common_field_degree_over_Q"))||!"i maps to i;root positive square-root generators map in stored order to coefficient_generator_images before inverse-exterior substitution".equals(p.get("coefficient_base_change")))return false;
            if(complete?(rad.size()>6||p.get("resource_frontier")!=null||p.get("incomplete_reason")!=null):!(p.get("incomplete_reason") instanceof String))return false;
            List<?> terms=(List<?>)p.get("ideal_sum_terms");if(terms.size()!=ids.size())return false;for(int i=0;i<terms.size();i++){Map<?,?> t=(Map<?,?>)terms.get(i);boolean root=roots.contains(t.get("root_component"))&&String.valueOf(ids.get(i)).startsWith(t.get("root_component")+"@");if(!ids.get(i).equals(t.get("occurrence"))||(!root&&(complete||!String.valueOf(ids.get(i)).contains(":OFF@")))||!"occurrence.variety_transport.exterior_square_inverse*p".equals(t.get("substitution"))||!(t.get("coefficient_generator_images") instanceof List))return false;}return true;
        }
    }
    /** Path-groupoid independence via cycle basis (C52, C59). */
    public static final class PathIndependenceResult extends R { private static final long serialVersionUID = 1L;
        public PathIndependenceResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return z("cycle_basis_complete") && !z("sampled_walks") && list("components").size() > 0; } }
    /** Global descent existence / uniqueness / obstruction. */
    public static final class DescentResult extends R { private static final long serialVersionUID = 1L;
        public DescentResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() {
            if(!has("existence")||!has("uniqueness")||z("cech_h1_used_without_cover")||z("local_choice_made"))return false;
            Object ex=certificate().get("existence");if(!(ex instanceof Boolean)&&!"UNDETERMINED".equals(ex))return false;
            if(st(this,"Q_DESCENT_UNDERDETERMINED")&&!"UNDETERMINED".equals(ex))return false;
            if(st(this,"Q_DESCENT_OBSTRUCTED")&&(!Boolean.FALSE.equals(ex)||!has("witness")))return false;
            if(st(this,"Q_DESCENT_UNIQUE","Q_DESCENT_EXISTS_NOT_UNIQUE")&&!Boolean.TRUE.equals(ex))return false;
            return true;
        } }
    /** A3 selector theorem: equivariance, existence, uniqueness, compatibility (Rule 194). */
    public static final class A3SelectorTheoremResult extends R { private static final long serialVersionUID = 1L;
        public A3SelectorTheoremResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { List<Map<String, Object>> cs = list("candidates"); if (cs.isEmpty()) return false; boolean any = false; for (Map<String, Object> c : cs) { boolean all = Boolean.TRUE.equals(c.get("equivariance")) && Boolean.TRUE.equals(c.get("existence")) && Boolean.TRUE.equals(c.get("uniqueness")) && Boolean.TRUE.equals(c.get("compatibility")); if (all) any = true; }
            boolean valid=any == st(this, "A3_SELECTED") && !z("invariant_used_as_selector");
            if(P7AuditInputs.a3Operation(operation())) {
                if(!valid||any||!has("selected_native")||z("selected_native")||!z("spatial_spectral_flag_excluded")||!has("q_parent_payload")||!has("q_parent_execution")||!has("obligations")||!has("first_failing_condition"))return false;
                if(!CertifiedResult.sha256(s("q_parent_payload")).equals(s("q_parent_hash"))||certificate().get("target_group")!=null||certificate().get("target_action")!=null||certificate().get("selector_map")!=null)return false;
                Object q=certificate().get("q_global_existence");String first=Boolean.FALSE.equals(q)?"DESCENDED_Q_OBJECT_OBSTRUCTED":Boolean.TRUE.equals(q)?"TARGET_STAR_GROUP_ACTION_INPUT_MISSING":"Q_EXISTENCE_NOT_VERIFIED";return first.equals(s("first_failing_condition"));
            }return valid; } }
    /** Fermionic realisation: five separately certified components (Rule 195, C50). */
    public static final class FermionicRealizationResult extends R { private static final long serialVersionUID = 1L;
        private final A3SelectorTheoremResult nativeA3Parent;
        private final FermionicRealizationResult referenceParent;
        public A3SelectorTheoremResult nativeA3Parent(){return nativeA3Parent;}
        public FermionicRealizationResult referenceParent(){return referenceParent;}
        public FermionicRealizationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { this(op,p,s,a,q,c,h,null,null); }
        public FermionicRealizationResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h,A3SelectorTheoremResult nativeParent,FermionicRealizationResult reference) { super(op, p, s, a, q, immutableCertificate(c), h);this.nativeA3Parent=nativeParent;this.referenceParent=reference; }
        protected boolean check() {
            try{return FermionicRealizationTheory.validFermionicContract(this);}catch(RuntimeException malformed){return false;}
        } }
    /** E8 Kac-coordinate grading scan (Rule 190, C49, C51). */
    public static final class KacGradingResult extends R { private static final long serialVersionUID = 1L;
        public KacGradingResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { try{return has("label") && z("cap_hit") == st(this, "SEARCH_INCOMPLETE") && mathematics.jordan.E8KacGradings.validScanScope(this);}catch(RuntimeException x){return false;} } }
    /** Quote-criterion evaluation (KA1); never changes adoption (Rule 193). */
    public static final class QuoteCriterionResult extends R { private static final long serialVersionUID = 1L;
        public QuoteCriterionResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, c, h); }
        protected boolean check() { return list("criteria").size() > 0 && !z("adoption_changed") && s("adoption").equals("NOT YET"); } }
    /** Spin lifts / burst index / Lorentz lemma records. */
    public static final class SpinIndexResult extends R { private static final long serialVersionUID = 1L;
        public SpinIndexResult(String op, DerivationProvenance p, String s, List<String> a, List<String> q, Map<String, Object> c, Map<String, String> h) { super(op, p, s, a, q, immutableCertificate(c), h); }
        protected boolean check() {
            try{
                if(!has("record")||z("chirality_claimed_native")||!executionValid())return false;
                if(st(this,"CONDITIONAL_CIRCLE_SPIN_SPECTRUM","CONDITIONAL_ORBIFOLD_PARITY_SPECTRUM"))return FermionicRealizationTheory.validDeclaredContract(this);
                return FermionicRealizationTheory.validLegacySpinContract(this);
            }catch(RuntimeException malformed){return false;}
        } }
}
