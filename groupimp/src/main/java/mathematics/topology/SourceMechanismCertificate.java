package mathematics.topology;

import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Source-bound missing-producer cuts on the EXISTING constrained-state carrier.
 * Mathematical rank/observable results survive; no physical event is manufactured.
 */
public final class SourceMechanismCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OP="NativeLocalDynamics.source-trigger-selection-audit",RESET="NativeResetDifferential.source-reset-h1-audit";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final ConstrainedEvolutionSystem state;public final ObservableIdentifiabilityCertificate observable;
        public final ResetDifferentialCertificate reset;
        public Request(ConstrainedEvolutionSystem state,ObservableIdentifiabilityCertificate observable,ResetDifferentialCertificate reset){if(state==null||!state.isValid()||!"CCDR_I3".equals(state.family)||observable!=null&&(!observable.valid()||!state.name.equals(observable.s("region")))||reset!=null&&(!reset.hasRegisteredProducer()||!state.name.equals(reset.input.region)))throw new IllegalArgumentException("actual CCDR constrained-state and valid optional parents required");this.state=state;this.observable=observable;this.reset=reset;}
        public boolean isValid(){try{new Request(state,observable,reset);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return stateKey(state)+";observable="+(observable==null?"ABSENT":observable.json())+";reset="+(reset==null?"ABSENT":reset.identity.runId+":"+reset.identity.outputHash+":"+reset.input.canonical());}
    }
    private final Request request;
    private SourceMechanismCertificate(String op,Request r,Map<String,Object>d){super(op,DerivationProvenance.SOURCE_CONDITIONAL,OP.equals(op)?"OCCUPANCY_FUNCTIONAL_NOT_COMPUTABLE":"NATIVE_COMPLETE_RESET_NOT_DERIVED",Arrays.asList("CCDR source audit under AD-224..229","Existing CCDR_I3 region/box/content are supplied fixtures,not a derived physical chart"),Arrays.asList("CCDR SHA256 05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb sections1.1,2.1,3.6,3.7","Synthesis SHA256 b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6 sections9.3,21.2,21.9"),immutableCertificate(d),h().put("actual constrained-state parent",true).nc("native physical closure").map());request=r;}
    public static SourceMechanismCertificate trigger(Request r){return compute(OP,r);}public static SourceMechanismCertificate reset(Request r){return compute(RESET,r);}
    private static SourceMechanismCertificate compute(String op,Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("valid actual parents required");SourceMechanismCertificate p=new SourceMechanismCertificate(op,r,data(op,r));return new SourceMechanismCertificate(op,r,executionCertificate(p,r.canonical(),r.state.name));}
    protected boolean check(){try{Map<?,?>e=(Map<?,?>)certificate().get("execution");return request.isValid()&&executionValid()&&request.canonical().equals(e.get("input_canonical"))&&request.state.name.equals(e.get("region"))&&jsonWithoutCertificateField("execution").equals(new SourceMechanismCertificate(operation(),request,data(operation(),request)).json());}catch(RuntimeException e){return false;}}
    public boolean nativeSelection(){return false;}public boolean nativeEvent(){return false;}
    /** The historical state key is reproducibility metadata, not an ownership token. */
    public boolean forState(ConstrainedEvolutionSystem s){return s!=null&&s==request.state;}

    /** T15740: facts read from the actual parent, not evidence that a producer exists.
     * In particular a time-form tag is not a state-to-balance clock conversion, and a
     * spatial reset Jacobian is not complete field transport. This view adds no persisted data.
     */
    public Map<String, Object> sourceCarrierInventory() {
        ConstrainedEvolutionSystem s = request.state;
        Map<String, Object> facts = new LinkedHashMap<>();
        facts.put("state_variables", s.variables);
        facts.put("spatial_part", s.spatial.label());
        facts.put("scalar_saturation_part", s.chiPart.label());
        facts.put("state_evolution_part", s.fieldPart.label());
        facts.put("state_time_form", s.timeForm.name());
        facts.put("state_vector_field_present", s.field != null);
        // CCDR §3.1's integration dt and Synthesis §9.3's order do not identify a clock map.
        facts.put("balance_clock_conversion_admitted", false);
        facts.put("directional_data_part", s.directionalPart.label());
        facts.put("constraint_count", s.constraints.size());
        facts.put("native_reset_slot", s.nativeReset == null ? null : s.nativeReset.part.label());
        facts.put("native_reset_spatial_jacobian_present", s.nativeReset != null && s.nativeReset.present());
        facts.put("reset_candidate_count", s.resets.size());
        facts.put("content_transport_slot", s.contentTransportPart == null ? null : s.contentTransportPart.label());
        facts.put("stage_content_transport_pair_count", s.contentTransport == null ? 0 : s.contentTransport.length / 2);
        // Stage (f_i, gamma_i) parameters are not a spatially resolved entropy balance.
        facts.put("local_entropy_balance_admitted", false);
        facts.put("state_to_balance_projection_admitted", false);
        facts.put("physical_leaf_admitted", false);
        facts.put("occupancy_source_quote", "Q99-3.7.2a");
        facts.put("occupancy_quoted_density", "rho_matter");
        facts.put("occupancy_quoted_integrand", "(rho_matter+(c_W/G_k)W_k)*omega_a");
        // Keep old certificate bytes reproducible; the quoted density is authoritative for source audits.
        facts.put("legacy_occupancy_rendering_density", "rho_entropy");
        facts.put("matter_to_entropy_identification_admitted", false);
        return Collections.unmodifiableMap(facts);
    }

    private static Map<String,Object> data(String op,Request r){C c=c().put("state_key",stateKey(r.state)).put("state_sha256",sha256(stateKey(r.state))).put("spacetime_D",r.state.d).put("spatial_dimension",r.state.extents.length).put("source_dimension_notation","section1.1 k-spatial/G_spacetime versus section3.1 d^(k-1)x dt and section3.7 k-spacetime;not silently identified").put("observable_parent",r.observable==null?null:r.observable.json()).put("observable_parent_hash",r.observable==null?null:r.observable.resultHash()).put("reset_parent_hash",r.reset==null?null:r.reset.identity.outputHash).put("reset_parent_run",r.reset==null?null:r.reset.identity.runId).put("native_event",false).put("native_selection",false).put("native_arrow_closed",false).put("historical_native_arrow_denominator",10).put("comparator_closes_native",false).put("STRICT_and_SPLIT_ALL_merged",false);
        c.put("chi_derivative","4G/A * dotS + chi*(dotG/G-dotA/A)").put("moving_domain_content","For a chosen Riemannian spatial measure: dotS=integral_V(partial_tau s + s partial_tau log sqrt(det g)) dmu + integral_boundary s v_boundary.n dA; if partial_tau(s dmu)+div(j)dmu=sigma dmu, then dotS=integral sigma dmu + integral_boundary(s v_boundary-j).n dA").put("transport_scope","Conditional Reynolds identity;source measure,window,flux,entropy production and tau/time conversion unprovided").put("source_energy_is_entropy",false).put("static_functional_is_kinetic_law",false).put("stationarity_scope","delta F=0,delta^2 F>0 on stated constraints selects a local stable extremum;no velocity,mobility or symplectic form");
        if(OP.equals(op))return c.put("first_missing_physical_producer","NATIVE_STATE_TO_BALANCE_PROJECTION_AND_ENTROPY_AREA_EVOLUTION").put("native_first_hit","NOT_DERIVED: existence,invariant forward domain and uniform positive derivative bound absent").put("occupancy_status","OCCUPANCY_FUNCTIONAL_NOT_COMPUTABLE").put("primary_criterion","ARGMIN_U;AD-224").put("source_U","U_a=integral_V (rho_entropy+(c_W/G)W) omega_a dmu").put("missing_occupancy_data",Arrays.asList("local content averaging/window","centering point and dependence on x","normalisation convention and zero-trace treatment","source measure,time window and actual source-adapted frame")).put("kernel_independent","Symmetry;conditional PSD for nonnegative content measure;trace U=S only if trace-normalisation holds on content support").put("minimizing_axes",null).put("q_frame",null).put("q_sel",null).put("q_sat",null).put("argmin_invariance_proved",false).put("geometric_substitution_permitted",false).put("source_admissible_kernel_family_characterized",false).map();
        return c.put("first_missing_physical_producer","COMPLETE_NATIVE_RESET_AND_PHYSICAL_LEAF").put("required_reset_components",Arrays.asList("geometry","matter","Weyl","gauge","entropy/content","constraints","orientation","P7 carrier/action" )).put("source_metric_component","h_ab=g_ab-(g n)_a(g n)_b/|n|^2;not a complete state map").put("native_full_reset",false).put("reset_transport","RESET_TRANSPORT_NOT_DERIVED").put("physical_spatial_leaf","SOURCE_ORTHONORMAL_FRAME_NOT_STATE_LEAF_EMBEDDING").put("H1_result","UNDERDETERMINED").put("B_without_H1","Retain entropy trigger,actual energy row,static constrained geometry,least-occupancy criterion,ordering/no-FTL. Exclude source one-direction sentence,k->k-1 endpoint prescriptions,one-axis quotient constructors,circle-KK ansatz,SINGLE and any acceptance test enforcing rank1. Complete admissible reset family not characterized.").put("FORCED_ONE",false).put("source_admissible_q_not_one_witness",false).put("q_source",1).put("q_source_provenance","SOURCE_QUOTED/HARD_CORE;AD-226;not an evaluator input").put("q_metric",null).put("q_fullJac",r.reset==null?null:r.reset.fullNullity).put("q_diff",r.reset==null?null:r.reset.spatialNullity).put("q_fibre",r.reset==null?null:r.reset.spatialFibreDimension).put("supplied_ranks_scope","Declared comparator only;never a source-admissible countermodel without remaining source constraints").put("q_event_native",null).put("q_eff",null).put("q_net",null).put("delta_D",null).put("elementary_event_count",null).put("direct_sequential_intertwiner","NOT_DERIVED:missing full-state,constraint,field,content and leaf identification").put("kk_can_fill_missing_reset",false).map();}
    private static String stateKey(ConstrainedEvolutionSystem s){return s.name+";"+s.family+";D="+s.d+";vars="+s.variables+";point="+Arrays.toString(s.basePoint)+";spatial="+s.spatial+";extents="+Arrays.toString(s.extents)+";chi="+s.chiNum+"/"+s.chiDen+";chiPart="+s.chiPart+";field="+Arrays.toString(s.field)+";fieldPart="+s.fieldPart+";constraints="+s.constraints+";source_reset="+(s.nativeReset==null?"ABSENT":s.nativeReset.part.toString());}

    public enum HitHypothesis { ABSOLUTELY_CONTINUOUS_TRAJECTORY, FORWARD_TIME, EXISTS_THROUGH_BOUND_HORIZON, CONTROLLED_DOMAIN_UNTIL_HIT, CONTINUOUS_ATTAINMENT, DERIVATIVE_LOWER_BOUND_ALMOST_EVERYWHERE }
    public static final class HitRequest implements Serializable {
        private static final long serialVersionUID=1L;public final Rational chi0,c0;private final Set<HitHypothesis> assumptions;public final ObservableIdentifiabilityCertificate parent;
        public HitRequest(Rational chi0,Rational c0,Set<HitHypothesis> assumptions,ObservableIdentifiabilityCertificate parent){ObservableIdentifiabilityCertificate.vector(new Rational[]{chi0,c0});if(chi0.signum()<0||chi0.compareTo(Rational.ONE)>=0||c0.signum()<=0||assumptions==null||parent==null||!parent.valid())throw new IllegalArgumentException("below-threshold chi0,positive c0,and actual observable parent required");this.chi0=chi0;this.c0=c0;this.assumptions=Collections.unmodifiableSet(new HashSet<>(assumptions));this.parent=parent;}
        public boolean isValid(){try{new HitRequest(chi0,c0,assumptions,parent);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return chi0+";"+c0+";"+new TreeSet<>(assumptions)+";"+parent.json();}
    }
    public static final class FirstHit extends CertifiedResult {
        private static final long serialVersionUID=1L;public static final String OP="NativeLocalDynamics.conditional-first-hit-bound";private final HitRequest request;
        private FirstHit(HitRequest r,Map<String,Object>d){super(OP,DerivationProvenance.CONDITIONAL,r.assumptions.containsAll(EnumSet.allOf(HitHypothesis.class))?"CONDITIONAL_FIRST_HIT_BOUND":"FIRST_HIT_PREMISES_MISSING",Collections.singletonList("Hypotheses are explicitly supplied,not native existence/invariance proofs"),Collections.singletonList("Integrate dot chi>=c0 until first hit;continuity excludes overshoot without hitting"),immutableCertificate(d),h().nc("native trajectory hypotheses").map());request=r;}
        public static FirstHit compute(HitRequest r){if(r==null||!r.isValid())throw new IllegalArgumentException("valid conditional hit request required");FirstHit p=new FirstHit(r,hitData(r));return new FirstHit(r,executionCertificate(p,r.canonical(),r.parent.s("region")));}
        protected boolean check(){try{return request.isValid()&&executionValid()&&request.canonical().equals(((Map<?,?>)certificate().get("execution")).get("input_canonical"))&&jsonWithoutCertificateField("execution").equals(new FirstHit(request,hitData(request)).json());}catch(RuntimeException e){return false;}}
        private static Map<String,Object> hitData(HitRequest r){List<String> missing=new ArrayList<>(),supplied=new ArrayList<>();for(HitHypothesis x:HitHypothesis.values())(r.assumptions.contains(x)?supplied:missing).add(x.name());return c().put("chi0",r.chi0).put("c0",r.c0).put("supplied_hypotheses",supplied).put("missing_hypotheses",missing).put("time_bound",missing.isEmpty()?Rational.ONE.subtract(r.chi0).divide(r.c0):null).put("parent_hash",r.parent.resultHash()).put("parent_payload",r.parent.json()).put("uniform_bound_from_pointwise_parent",false).put("native_first_hit",false).map();}
    }

    /** Compare a conditional first-hit envelope with a DECLARED regular invariant-boundary envelope. */
    public static final class RegularityComparison implements Serializable {
        private static final long serialVersionUID=1L;
        public static final class Request implements Serializable {
            private static final long serialVersionUID=1L;
            public final FirstHit parent;
            /** Assumed on the identical supplied absolutely continuous local trajectory, from the same initial value through its pre-hit interval: chi' <= K(1-chi). */
            public final Rational upperRate;
            public Request(FirstHit parent,Rational upperRate){
                this.parent=parent;this.upperRate=upperRate;
                if(!valid())throw new IllegalArgumentException("actual conditional first-hit parent and declared nonnegative regularity coefficient");
            }
            public boolean valid(){return parent!=null&&parent.valid()&&upperRate!=null&&upperRate.signum()>=0;}
        }
        public enum Status { INCOMPATIBLE_DECLARED_ENVELOPES, LOWER_HIT_PREMISES_MISSING }
        public final Request parents;
        public final Status status;
        public final Rational initialGap, lowerHitHorizon, conflictAfter;
        public final String scope="SUPPLIED_SAME_LOCAL_TRAJECTORY_ENVELOPES_ONLY; no native evolution, clock, law or first hit";
        private RegularityComparison(Request p){
            parents=p;
            var request=p.parent.request;
            initialGap=Rational.ONE.subtract(request.chi0);
            if(!request.assumptions.containsAll(EnumSet.allOf(HitHypothesis.class))){
                status=Status.LOWER_HIT_PREMISES_MISSING;lowerHitHorizon=null;conflictAfter=null;
            }else{
                status=Status.INCOMPATIBLE_DECLARED_ENVELOPES;
                lowerHitHorizon=initialGap.divide(request.c0);
                Rational start=p.upperRate.signum()==0?Rational.ZERO:lowerHitHorizon.subtract(Rational.ONE.divide(p.upperRate));
                conflictAfter=start.signum()<0?Rational.ZERO:start;
                if(conflictAfter.compareTo(lowerHitHorizon)>=0)throw new IllegalStateException("the open contradiction interval must be nonempty");
            }
        }
        public boolean valid(){return parents.valid();}
        public static RegularityComparison compute(Request p){
            if(p==null||!p.valid())throw new IllegalArgumentException("actual supplied regularity comparison request");
            return new RegularityComparison(p);
        }
    }
}
