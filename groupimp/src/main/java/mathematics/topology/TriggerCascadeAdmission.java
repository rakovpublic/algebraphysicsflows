package mathematics.topology;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.S100Results.SourceFrameSelectionResult;
import java.io.Serializable;
import java.util.*;

/** Existing-owner adapter, not a dynamics or rank engine. The source path returns an
 * actual-parent missing-equation result. The separately named comparator path derives
 * a unique axis from a registered occupancy/frame parent, then constructs the EXISTING
 * CascadeStepRequest. Queue, reset, transfer and history admission remain their owners' work.
 */
public final class TriggerCascadeAdmission extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String SOURCE="CascadeHistory.source-event-admission";
    public static final String DECLARED="CascadeHistory.declared-event-admission";
    public static final String STEP="CascadeHistory.admission-step";
    public static final String TRACE="CascadeHistory.trace-admitted-event";

    /** Explicit event data only; no axis, default policy, native flag or target rank. */
    public static final class Candidate implements Serializable {
        private static final long serialVersionUID=1L;
        public final String eventId; public final int ordinal;
        public final CascadeStepRequest.Geometry geometry; public final EventQueuePolicy policy;
        public final TransitionState transition; public final ResetStateCertificate reset;
        public final ContentTransferCertificate transfer; private final List<String> ties;
        public Candidate(String eventId,int ordinal,CascadeStepRequest.Geometry geometry,EventQueuePolicy policy,
                         TransitionState transition,ResetStateCertificate reset,ContentTransferCertificate transfer,List<String> ties){
            this.eventId=DerivationIdentity.requireText(eventId);this.ordinal=ordinal;this.geometry=Objects.requireNonNull(geometry);
            if(ordinal<0||ties==null||ties.isEmpty()||!ties.contains(eventId)||new HashSet<>(ties).size()!=ties.size())throw new IllegalArgumentException("explicit unique event/tie addresses required");
            for(String id:ties)DerivationIdentity.requireText(id);
            this.ties=Collections.unmodifiableList(new ArrayList<>(ties));this.policy=policy;this.transition=transition;this.reset=reset;this.transfer=transfer;
        }
        public List<String> ties(){return ties;}
        private void validate(String region,int n){
            if(policy!=null&&(!policy.isValid()||!policy.region.equals(region)))throw new IllegalArgumentException("policy region mismatch");
            if(transition!=null&&(!transition.isValid()||!transition.identity.region.equals(region)||transition.request.preState.dimension()!=n||transition.request.parameter.signum()<0))throw new IllegalArgumentException("actual forward transition in this region/domain required");
            if(reset!=null&&(!reset.isValid()||!reset.identity.region.equals(region)||reset.input.preState!=null&&reset.input.preState.dimension()!=n))throw new IllegalArgumentException("reset region/domain mismatch");
            if(transfer!=null&&(!transfer.isValid()||!transfer.input.region.equals(region)))throw new IllegalArgumentException("transfer region mismatch");
            if(transition!=null&&transition.postState!=null&&reset!=null&&reset.input.preState!=null&&!transition.postState.equals(reset.input.preState))throw new IllegalArgumentException("actual transition/reset states disagree");
        }
        String canonical(){return eventId+";ordinal="+ordinal+";geometry="+geometry+";policy="+(policy==null?"ABSENT":policy.canonical())+";transition="+(transition==null?"ABSENT":transition.identity.runId+":"+transition.identity.outputHash)+";reset="+(reset==null?"ABSENT":reset.identity.runId+":"+reset.identity.outputHash)+";transfer="+(transfer==null?"ABSENT":transfer.identity.runId+":"+transfer.identity.outputHash)+";ties="+ties;}
    }
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final ConstrainedEvolutionSystem state;
        public final SourceMechanismCertificate trigger,resetCut;
        public final SourceFrameSelectionResult selection;
        public final Candidate candidate;
        public Request(ConstrainedEvolutionSystem state,SourceMechanismCertificate trigger,SourceMechanismCertificate resetCut,SourceFrameSelectionResult selection,Candidate candidate){
            if(state==null||!state.isValid()||state.extents==null||state.extents.length<2||state.extents.length>12)throw new IllegalArgumentException("supported existing CCDR spatial state required");
            requireCut(trigger,SourceMechanismCertificate.OP,state);requireCut(resetCut,SourceMechanismCertificate.RESET,state);
            if(!trigger.s("state_sha256").equals(resetCut.s("state_sha256")))throw new IllegalArgumentException("same actual constrained state required");
            if(selection!=null&&(!selection.valid()||!selection.executionValid()||!"NativeLocalDynamics.source-frame-selection".equals(selection.operation())||!state.name.equals(((Map<?,?>)selection.certificate().get("execution")).get("region"))||selection.has("n")&&selection.i("n")!=state.extents.length))throw new IllegalArgumentException("registered same-region source-frame comparator parent required");
            if(selection!=null&&selection.has("frame_values")&&selection.rats("frame_values").length!=state.extents.length)throw new IllegalArgumentException("selection/state spatial dimensions disagree");
            if(candidate!=null)candidate.validate(state.name,state.extents.length);
            this.state=state;this.trigger=trigger;this.resetCut=resetCut;this.selection=selection;this.candidate=candidate;
        }
        private static void requireCut(SourceMechanismCertificate r,String operation,ConstrainedEvolutionSystem s){if(r==null||!r.valid()||!r.executionValid()||!operation.equals(r.operation())||!r.forState(s))throw new IllegalArgumentException("actual role-correct source parent bound to this entire state required");}
        public boolean isValid(){try{new Request(state,trigger,resetCut,selection,candidate);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return trigger.json()+"\n"+resetCut.json()+"\nselection="+(selection==null?"ABSENT":selection.json())+"\ncandidate="+(candidate==null?"ABSENT":candidate.canonical());}
    }
    private final Request request;
    private final CascadeStepRequest step;
    private TriggerCascadeAdmission(String operation,Request r,CascadeStepRequest step,Map<String,Object> data){
        super(operation,DerivationProvenance.CONDITIONAL,terminal(operation,r),Collections.singletonList("Source-native admission and separately declared product-box execution are different paths; supplied occupancy/reset/policy data never become native"),Arrays.asList("AD-224 least occupancy;retain every minimizer","AD-225 conditional KK;AD-226 no native priority or equality firing"),immutableCertificate(data),h().put("actual source parents and region",true).nc("source-native event law").map());
        request=r;this.step=step;
    }
    public static TriggerCascadeAdmission source(Request r){return compute(SOURCE,r);}
    public static TriggerCascadeAdmission declared(Request r){return compute(DECLARED,r);}
    private static TriggerCascadeAdmission compute(String op,Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("valid admission parents required");CascadeStepRequest s=adapt(op,r);TriggerCascadeAdmission p=new TriggerCascadeAdmission(op,r,s,data(op,r,s));return new TriggerCascadeAdmission(op,r,s,executionCertificate(p,op+"\n"+r.canonical(),r.state.name));}
    /** Actual parent identities for same-state comparator audits; not a native producer. */
    public Request parents(){return request;}
    public boolean ready(){return step!=null;}
    public CascadeStepRequest requireDeclaredStep(){if(!valid()||!DECLARED.equals(operation())||step==null)throw new IllegalArgumentException("no uniquely selected declared step;native absence and ties cannot execute");return step;}
    public TriggerCascadeAdmission withCertificate(Map<String,Object> d){return new TriggerCascadeAdmission(operation(),request,step,d);}
    protected boolean check(){try{CascadeStepRequest expected=adapt(operation(),request);return request.isValid()&&executionValid()&&Objects.equals(step==null?null:step.canonical(),expected==null?null:expected.canonical())&&jsonWithoutCertificateField("execution").equals(new TriggerCascadeAdmission(operation(),request,step,data(operation(),request,step)).json())&&(operation()+"\n"+request.canonical()).equals(((Map<?,?>)certificate().get("execution")).get("input_canonical"));}catch(RuntimeException e){return false;}}
    private static List<Integer> minimizers(Request r){return r.selection==null||!r.selection.has("argmin_frame_axes")?null:r.selection.<Integer>list("argmin_frame_axes");}
    private static boolean coordinateFrame(Request r){if(r.selection==null||!r.selection.has("g")||!r.selection.has("frame"))return false;RationalMatrix id=RationalMatrix.identity(r.state.extents.length);return id.equals(new RationalMatrix((Rational[][])r.selection.certificate().get("g")))&&id.equals(new RationalMatrix((Rational[][])r.selection.certificate().get("frame")));}
    private static String terminal(String op,Request r){
        if(SOURCE.equals(op))return "SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS";
        if(!DECLARED.equals(op))throw new IllegalArgumentException("registered admission operation required");
        if(chi(r.state)==null)return "DECLARED_STATE_POINT_OR_CHI_ABSENT";
        if(chi(r.state).signum()<0)return "DECLARED_STATE_OUTSIDE_TRIGGER_DOMAIN";
        for(Rational l:extents(r.state))if(l.signum()<=0)return "DECLARED_STATE_OUTSIDE_PRODUCT_DOMAIN";
        if(r.selection==null||minimizers(r)==null)return "DECLARED_OCCUPANCY_PARENT_ABSENT";
        if(minimizers(r).size()!=1)return "DECLARED_OCCUPANCY_TIE_UNRESOLVED";
        if(!coordinateFrame(r))return "DECLARED_SELECTION_GEOMETRY_INTERTWINER_ABSENT";
        if(r.candidate==null)return "DECLARED_EVENT_DATA_ABSENT";
        return "DECLARED_STEP_ADAPTED_NOT_NATIVE";
    }
    private static Rational[] extents(ConstrainedEvolutionSystem s){if(s.basePoint==null)return null;Rational[] l=new Rational[s.extents.length];for(int i=0;i<l.length;i++)l[i]=s.basePoint[s.extents[i]];return l;}
    private static Rational chi(ConstrainedEvolutionSystem s){if(s.basePoint==null||s.chiNum==null||s.chiDen==null)return null;RationalVector p=new RationalVector(s.basePoint);Rational d=s.chiDen.evaluate(p);return d.signum()==0?null:s.chiNum.evaluate(p).divide(d);}
    private static CascadeStepRequest adapt(String op,Request r){if(!"DECLARED_STEP_ADAPTED_NOT_NATIVE".equals(terminal(op,r)))return null;Candidate c=r.candidate;return new CascadeStepRequest(r.state.name,c.eventId,c.ordinal,minimizers(r).get(0),c.geometry,c.policy,c.transition,c.reset,c.transfer,chi(r.state),extents(r.state),c.ties);}
    private static Map<String,Object> data(String op,Request r,CascadeStepRequest s){return c().put("region",r.state.name).put("state_sha256",r.trigger.s("state_sha256"))
        .put("trigger_parent_payload",r.trigger.json()).put("trigger_parent_hash",r.trigger.resultHash()).put("reset_cut_parent_payload",r.resetCut.json()).put("reset_cut_parent_hash",r.resetCut.resultHash())
        .put("selection_parent_payload",r.selection==null?null:r.selection.json()).put("selection_parent_hash",r.selection==null?null:r.selection.resultHash())
        .put("minimizing_axes",minimizers(r)).put("selected_axis",s==null?null:s.axis).put("source_minimizing_axes",null).put("extents",extents(r.state)).put("chi_before",chi(r.state))
        .put("candidate_canonical",r.candidate==null?null:r.candidate.canonical()).put("step_canonical",s==null?null:s.canonical()).put("step_sha256",s==null?null:sha256(s.canonical()))
        .put("source_blockers",Arrays.asList(r.trigger.s("first_missing_physical_producer"),r.trigger.s("occupancy_status"),r.resetCut.s("first_missing_physical_producer"),"NATIVE_FIELD_CONTENT_TRANSFER_AND_EVENT_POLICY_NOT_DERIVED"))
        .put("native_trigger",false).put("native_selection",false).put("native_event",false).put("native_physical_admission",false).put("geometric_override_adopted",false).put("equality_fires_native_event",false).put("ordering_policy_adopted",false)
        .put("q_source",1).put("q_source_provenance","SOURCE_QUOTED/HARD_CORE;not used as an adapter input").put("q_event_native",null).put("historical_native_arrow_denominator",10).map();}

    /** Receipts consume the ACTUAL separately executed existing-owner queue/history parents.
     * They cannot fill absent parents, reconstruct a queue state or silently run an event.
     */
    public static final class TraceInput implements Serializable {
        private static final long serialVersionUID=1L;
        public final TriggerCascadeAdmission admission;public final CascadeState queue;public final CascadeHistory history;
        public TraceInput(TriggerCascadeAdmission admission,CascadeState queue,CascadeHistory history){
            if(admission==null||!admission.valid())throw new IllegalArgumentException("actual valid admission parent required");
            if(!admission.ready()){if(queue!=null||history!=null)throw new IllegalArgumentException("blocked source/tie cannot acquire an event parent");}
            else{
                if(queue==null||!queue.isValid()||queue.input!=admission.step||!Arrays.asList("CascadeHistory.queue-step","CascadeHistory.queue-boundary").contains(queue.identity.operationId))throw new IllegalArgumentException("actual queue result of the adapted request required;no compatible replacement");
                if(queue.currentEventEnabled){if(history==null||!history.isValid()||history.nEvents()!=1||history.events.get(0).state!=queue||!"CascadeHistory.event-history".equals(history.identity.operationId))throw new IllegalArgumentException("actual single-event history consuming this queue parent required");}
                else if(history!=null)throw new IllegalArgumentException("blocked queue cannot acquire event history");
            }
            this.admission=admission;this.queue=queue;this.history=history;
        }
        public boolean isValid(){try{new TraceInput(admission,queue,history);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return admission.json()+"\nqueue="+(queue==null?"ABSENT":queue.identity.runId+":"+queue.identity.outputHash)+"\nhistory="+(history==null?"ABSENT":history.identity.runId+":"+history.identity.outputHash);}
    }
    public static final class Trace extends CertifiedResult {
        private static final long serialVersionUID=1L;private final TraceInput input;
        private Trace(TraceInput in,Map<String,Object>d){super(TRACE,DerivationProvenance.CONDITIONAL,in.queue==null?in.admission.status():in.history==null?"DECLARED_QUEUE_BLOCKED":"DECLARED_EVENT_HISTORY_VERIFIED_NOT_NATIVE",Collections.singletonList("Actual registered comparator queue/history parents only;no physical closure or native entropy/reset/policy inferred"),Arrays.asList("AD-224","AD-225","AD-226"),immutableCertificate(d),h().put("actual source/admission/queue/history ancestry",true).nc("native physical event").map());input=in;}
        public static Trace compute(TraceInput in){if(in==null||!in.isValid())throw new IllegalArgumentException("valid actual trace parents required");Trace p=new Trace(in,traceData(in));return new Trace(in,executionCertificate(p,in.canonical(),in.admission.s("region")));}
        /** Exact graph parents, not reconstructions from the serialized receipt. */
        public TraceInput parents(){return input;}
        public Trace withCertificate(Map<String,Object>d){return new Trace(input,d);}
        protected boolean check(){try{return input.isValid()&&executionValid()&&input.canonical().equals(((Map<?,?>)certificate().get("execution")).get("input_canonical"))&&jsonWithoutCertificateField("execution").equals(new Trace(input,traceData(input)).json());}catch(RuntimeException e){return false;}}
    }
    private static Map<String,Object> identity(DerivationIdentity d,String input,String payload){return c().put("operation",d.operationId).put("run_id",d.runId).put("region",d.region).put("provenance",d.provenance.name()).put("input_canonical",input).put("payload_canonical",payload).put("input_hash",d.inputHash).put("output_hash",d.outputHash).map();}
    private static Rational[] array(RationalVector p){if(p==null)return null;Rational[] a=new Rational[p.dimension()];for(int i=0;i<a.length;i++)a[i]=p.get(i);return a;}
    private static Rational[][] array(RationalMatrix m){if(m==null)return null;Rational[][] a=new Rational[m.rows()][m.columns()];for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)a[i][j]=m.get(i,j);return a;}
    private static Map<String,Object> queueData(CascadeState s){
        if(s==null)return null;CascadeStepRequest r=s.input;Map<String,Object> out=c().put("identity",identity(s.identity,r.canonical(),s.certificatePayload())).put("status",s.status.name()).put("axis",r.axis).put("extents",r.extents()).put("chi_before",r.chiBefore).put("chi_after",s.chiAfter).put("phi",s.phi).put("enabled",s.currentEventEnabled).put("spatial_rank",s.spatialRank).put("geometric_drop",s.geometricDimensionDrop).put("pre_state_hash",s.preStateHash).put("post_state_hash",s.postStateHash).put("capacity",s.capacity==null?null:s.capacity.json()).map();
        if(r.policy!=null)out.put("policy",c().put("canonical",r.policy.canonical()).put("hash",r.policy.definitionHash).put("boundary",r.policy.boundary.name()).put("continuity",r.policy.continuity.name()).put("tie",r.policy.tie.name()).map());
        if(r.transition!=null)out.put("transition",identity(r.transition.identity,r.transition.certificateInput(),r.transition.certificatePayload()));
        if(r.transfer!=null)out.put("transfer",c().put("identity",identity(r.transfer.identity,r.transfer.input.canonical(),r.transfer.certificatePayload())).put("before",r.transfer.input.before).put("after",r.transfer.input.after).put("fraction",r.transfer.fraction).map());
        if(r.reset!=null){ResetDifferentialCertificate d=r.reset.input.reset;out.put("reset",c().put("identity",identity(r.reset.identity,r.reset.input.canonical(),r.reset.certificatePayload())).put("differential_identity",identity(d.identity,d.input.canonical(),d.certificatePayload())).put("J",d.input.jacobian()).put("I",d.input.spatialInclusion()).put("map_kind",d.input.kind.name()).put("map_canonical",d.input.mapDefinition==null?null:d.input.mapDefinition.canonical()).put("module_verified",r.reset.moduleMapVerified).put("pre",array(r.reset.input.preState)).put("post",array(r.reset.postState)).put("full_nullity",d.fullNullity).put("spatial_fibre_dimension",d.spatialFibreDimension).map());}
        if(r.reset!=null&&r.reset.input.constraints!=null){ResetStateRequest.ConstraintModule m=r.reset.input.constraints;out.put("constraints",c().put("pre_generators",array(m.preGenerators)).put("pre_constants",array(m.preConstants)).put("post_generators",array(m.postGenerators)).put("post_constants",array(m.postConstants)).put("coefficients",array(m.coefficients)).map());}
        return out;
    }
    private static Map<String,Object> traceData(TraceInput in){
        CascadeState q=in.queue;CascadeHistory h=in.history;Map<String,Object> history=null;
        if(h!=null){CascadeHistory.Event e=h.events.get(0);history=c().put("identity",identity(h.identity,h.canonicalKey(),"events="+h.nEvents())).put("events",h.nEvents()).put("event_key",e.key()).put("event_id",e.state.input.eventId).put("queue_output_hash",e.state.identity.outputHash).put("transition_hash",e.transitionHash).put("reset_hash",e.resetHash).put("spatial_rank_hash",e.spatialRankHash).put("capacity_hash",e.capacityHash).put("rank",e.rank).put("from_D",e.fromD).put("to_D",e.toD).put("native_q_eff",h.nativeQEff()).map();}
        return c().put("region",in.admission.s("region")).put("admission_parent_payload",in.admission.json()).put("admission_parent_hash",in.admission.resultHash()).put("queue",queueData(q)).put("history",history)
            .put("executed_comparator_event_count",h==null?0:h.nEvents()).put("q_source",1).put("q_diff",q==null?null:q.spatialRank).put("q_eff",h==null?null:h.qEff().get("COMPARATOR")).put("q_net",h==null?null:q.spatialRank).put("candidate_geometric_drop",q==null?null:q.geometricDimensionDrop).put("executed_geometric_delta",h==null?null:h.events.get(0).fromD-h.events.get(0).toD)
            .put("q_event_native",null).put("native_event_count",null).put("native_event",false).put("native_first_hit",false).put("native_selection",false).put("native_physical_admission",false).put("fairness_proven",false).put("physical_queue_closure",false).put("new_native_arrows_closed",0).put("historical_native_arrow_denominator",10).map();
    }
}
