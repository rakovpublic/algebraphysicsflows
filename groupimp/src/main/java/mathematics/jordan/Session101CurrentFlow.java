package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import java.io.Serializable;
import java.util.*;

/** Current registered flow orchestration only. No domain mathematics, global owner, callback or native premise. */
public final class Session101CurrentFlow {
    private Session101CurrentFlow(){}
    public enum Branch { COMPACTIFICATION,P7,BOTH }
    public enum Mode { STRICT,SPLIT_ALL,FIXTURE }
    /** Read-only view of the real owners' registration catalogues,not a second registry or physical bridge. */
    public static final class ArrowDefinition implements Serializable {
        private static final long serialVersionUID=1L;
        public final String id,inputClass,secondInputClass,outputClass,owner,definitionCanonical,definitionHash;
        private ArrowDefinition(algebra.concrete.OperationRegistration r,String owner,String ownerHash){id=r.id;inputClass=r.first.getParamClass().getName();secondInputClass=r.second==null?null:r.second.getParamClass().getName();outputClass=r.result.getParamClass().getName();this.owner=owner;definitionCanonical=new TypedJson().s("id",id).s("alias",r.alias).s("owner",owner).s("owner_contract_hash",ownerHash).s("input_class",inputClass).s("second_input_class",secondInputClass).s("output_class",outputClass).s("input_algebra",r.first.getAlgebraName()).s("output_algebra",r.result.getAlgebraName()).z("flat",r.flat).z("partial",r.partial).s("hypotheses","actual registered carrier predicates;not evaluated without typed input").s("provenance","REGISTRATION_CONTRACT_NOT_A_NATIVE_SCIENTIFIC_CERTIFICATE").close();definitionHash=CertifiedResult.sha256(definitionCanonical);}
        public String json(){return new TypedJson().s("definition_canonical",definitionCanonical).s("definition_hash",definitionHash).close();}
    }
    public static final class ArrowInventory implements Serializable {
        private static final long serialVersionUID=1L;
        public final List<ArrowDefinition> arrows;
        public final Map<String,List<String>> consumerGroups;
        public final String canonical,definitionHash;
        private ArrowInventory(ConcreteMathematics m){List<ArrowDefinition> a=new ArrayList<>();Map<String,List<String>> groups=new TreeMap<>();Set<String> ids=new HashSet<>();List<String> owners=new ArrayList<>();
            for(algebra.concrete.ConcreteAlgebra<?> o:Arrays.<algebra.concrete.ConcreteAlgebra<?>>asList(m.nativeLocalDynamics,m.nativeResetDifferentials,m.compactificationCascades,m.localCarrierDescent,m.ccdrFinitePaths)){String name=o.getClass().getName();String contract=new TypedJson().s("class",name).s("compiled_owner_sha256",classHash(o.getClass())).ss("laws_documentation_not_proofs",o.laws()).close(),hash=CertifiedResult.sha256(contract);owners.add(new TypedJson().s("contract",contract).s("hash",hash).i("registered_operations",o.operations().size()).close());for(algebra.concrete.OperationRegistration r:o.operations().values()){if(!ids.add(r.id))throw new IllegalStateException("duplicate actual operation id "+r.id);ArrowDefinition d=new ArrowDefinition(r,name,hash);a.add(d);groups.computeIfAbsent(d.inputClass,x->new ArrayList<>()).add(d.id);if(d.secondInputClass!=null&&!d.secondInputClass.equals(d.inputClass))groups.computeIfAbsent(d.secondInputClass,x->new ArrayList<>()).add(d.id);}}
            a.sort(Comparator.comparing(x->x.id));Map<String,List<String>> frozen=new TreeMap<>();StringBuilder gj=new StringBuilder("{");for(Map.Entry<String,List<String>> e:groups.entrySet()){Collections.sort(e.getValue());frozen.put(e.getKey(),Collections.unmodifiableList(new ArrayList<>(e.getValue())));if(gj.length()>1)gj.append(',');String member=new TypedJson().ss(e.getKey(),e.getValue()).close();gj.append(member,1,member.length()-1);}gj.append('}');arrows=Collections.unmodifiableList(a);consumerGroups=Collections.unmodifiableMap(frozen);List<String> defs=new ArrayList<>();for(ArrowDefinition d:a)defs.add(d.json());canonical=new TypedJson().s("schema","S101ActualOwnerArrowInventory-v1").raw("owners","["+String.join(",",owners)+"]").raw("arrows","["+String.join(",",defs)+"]").raw("consumer_groups",gj.toString()).s("consumer_semantics","output class indexes possible registered consumers;domain predicates and actual consumed-parent traces are still required;type matching is NOT a physical bridge").s("terminal_consumer","public typed result read interface when no registered consumer accepts that output class").z("native_physical_admission_implied",false).close();definitionHash=CertifiedResult.sha256(canonical);
        }
        public boolean valid(){if(!definitionHash.equals(CertifiedResult.sha256(canonical))||arrows.isEmpty())return false;Set<String> ids=new HashSet<>();for(ArrowDefinition a:arrows)if(!ids.add(a.id)||!a.definitionHash.equals(CertifiedResult.sha256(a.definitionCanonical)))return false;for(List<String> consumers:consumerGroups.values())if(!ids.containsAll(consumers))return false;return true;}
        public String json(){return new TypedJson().s("definition_hash",definitionHash).raw("catalogue",canonical).close();}
    }
    public static ArrowInventory arrowInventory(ConcreteMathematics m){return new ArrowInventory(Objects.requireNonNull(m));}
    private static String classHash(Class<?> c){try(java.io.InputStream in=c.getResourceAsStream("/"+c.getName().replace('.','/')+".class")){if(in==null)throw new IllegalStateException("compiled owner unavailable");java.security.MessageDigest md=java.security.MessageDigest.getInstance("SHA-256");byte[] b=new byte[8192];int n;while((n=in.read(b))!=-1)md.update(b,0,n);StringBuilder out=new StringBuilder();for(byte x:md.digest())out.append(String.format(Locale.ROOT,"%02x",x&255));return out.toString();}catch(java.io.IOException|java.security.NoSuchAlgorithmException ex){throw new IllegalStateException("actual owner fingerprint unavailable",ex);}}
    public static final class Compactification implements Serializable {
        private static final long serialVersionUID=1L;
        public final LocalTransitionRequest transition;
        public final ResetDifferentialInput differential;
        public final ResetStateRequest.ConstraintModule constraints;
        public final ContentTransferRequest transfer;
        public final SourceFrameSelectionRequest frame;
        public final SpectralFlagRequest spectral;
        public final SpectralRestrictionRequest restriction;
        public final String eventId;
        public final int ordinal,axis;
        public final CascadeStepRequest.Geometry geometry;
        public final EventQueuePolicy policy;
        public final Rational chiBefore;
        private final Rational[] extents;
        private final List<String> tieSet;
        public Compactification(LocalTransitionRequest transition,ResetDifferentialInput differential,ResetStateRequest.ConstraintModule constraints,ContentTransferRequest transfer,SourceFrameSelectionRequest frame,SpectralFlagRequest spectral,SpectralRestrictionRequest restriction,String eventId,int ordinal,int axis,CascadeStepRequest.Geometry geometry,EventQueuePolicy policy,Rational chiBefore,Rational[] extents,List<String> ties){
            this.transition=transition;this.differential=differential;this.constraints=constraints;this.transfer=transfer;this.frame=frame;this.spectral=spectral;this.restriction=restriction;this.eventId=eventId;this.ordinal=ordinal;this.axis=axis;this.geometry=geometry;this.policy=policy;this.chiBefore=chiBefore;this.extents=extents==null?null:extents.clone();this.tieSet=ties==null?null:Collections.unmodifiableList(new ArrayList<>(ties));if(!isValid())throw new IllegalArgumentException("explicit valid local/reset/transfer/event inputs in the same region required");
        }
        public boolean isValid(){try{return transition!=null&&transition.isValid()&&differential!=null&&differential.isValid()&&transition.region.equals(differential.region)&&transfer!=null&&transfer.isValid()&&transfer.region.equals(transition.region)&&(constraints==null||constraints.isValid())&&(frame==null||frame.isValid()&&frame.region.equals(transition.region))&&(spectral==null||spectral.isValid()&&spectral.region.equals(transition.region))&&(restriction==null||restriction.isValid()&&restriction.spatial.region.equals(transition.region))&&new CascadeStepRequest(transition.region,eventId,ordinal,axis,geometry,policy,null,null,null,chiBefore,extents,tieSet).isValid();}catch(RuntimeException e){return false;}}
        public String canonical(){return new TypedJson().s("transition",transition.canonical()).s("reset",differential.canonical()).s("constraints",constraints==null?null:constraints.canonical()).s("transfer",transfer.canonical()).s("frame",frame==null?null:frame.canonical()).s("spectral",spectral==null?null:spectral.canonical()).s("restriction",restriction==null?null:restriction.canonical()).s("event",eventId).i("ordinal",ordinal).i("axis",axis).s("geometry",geometry.name()).s("policy",policy==null?null:policy.definitionHash).r("chi",chiBefore).rr("extents",extents).ss("ties",tieSet).close();}
    }
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Branch branch;
        public final Compactification compactification;
        public final RationalVector atlasQuery;
        public final boolean fixture;
        public final String inputScope;
        public Request(Branch branch,Compactification compactification,RationalVector atlasQuery,boolean fixture,String inputScope){this.branch=branch;this.compactification=compactification;this.atlasQuery=atlasQuery;this.fixture=fixture;this.inputScope=inputScope;if(!isValid())throw new IllegalArgumentException("independent explicit branch request and nonempty provenance scope required");}
        public boolean isValid(){return branch!=null&&inputScope!=null&&!inputScope.trim().isEmpty()&&(branch==Branch.P7?compactification==null:compactification!=null&&compactification.isValid())&&(branch==Branch.COMPACTIFICATION?atlasQuery==null:atlasQuery!=null);}
        public String canonical(){return new TypedJson().s("schema","SST101CurrentRequest-v1").s("branch",branch.name()).s("compactification",compactification==null?null:compactification.canonical()).s("atlas_query",atlasQuery==null?null:FermionicRealizationTheory.vectorInput(atlasQuery)).z("fixture",fixture).s("input_scope",inputScope).close();}
    }
    private enum Step {
        LAW("NativeLocalDynamics.update-law-inspect",UpdateLaw.class,TransitionState.class),
        TRANSITION("NativeLocalDynamics.transition-apply",LocalTransitionRequest.class,TransitionState.class),
        FRAME("NativeLocalDynamics.source-frame-selection",SourceFrameSelectionRequest.class,SourceFrameSelectionResult.class),
        FLAG("NativeLocalDynamics.spectral-flag",SpectralFlagRequest.class,SpectralFlag.class),
        RESTRICTION("NativeLocalDynamics.spectral-restriction",SpectralRestrictionRequest.class,SpectralRestrictionCertificate.class),
        DIFFERENTIAL("NativeResetDifferential.differentiate",ResetDifferentialInput.class,ResetDifferentialCertificate.class),
        RESET("NativeResetDifferential.apply-reset",ResetStateRequest.class,ResetStateCertificate.class,DIFFERENTIAL,TRANSITION),
        RANKS("NativeResetDifferential.rank-record",ResetDifferentialCertificate.class,ResetRankRecord.class,DIFFERENTIAL),
        FIELDS("NativeResetDifferential.field-transfer-audit",ResetStateCertificate.class,ResetFieldTransferCertificate.class,RESET),
        CONTENT("CascadeHistory.content-transfer",ContentTransferRequest.class,ContentTransferCertificate.class),
        CASCADE("CascadeHistory.queue-step",CascadeStepRequest.class,CascadeState.class,TRANSITION,RESET,CONTENT),
        ATLAS("LocalCarrierAtlas.p7-atlas",RationalVector.class,LocalCarrierAtlas.class),
        MATRICES("LocalCarrierAtlas.p7-matrix-presentation",LocalCarrierAtlas.class,InvariantPlaneVariety.class,ATLAS),
        PATHS("LocalCarrierAtlas.p7-path-presentation",LocalCarrierAtlas.class,PathIndependenceResult.class,ATLAS),
        TRANSPORTERS("LocalCarrierAtlas.p7-transporter-comparison",LocalCarrierAtlas.class,TransporterComparisonResult.class,ATLAS),
        ORIENTATION("LocalCarrierAtlas.p7-orientation-system",LocalCarrierAtlas.class,OrientationLocalSystem.class,ATLAS),
        INTRINSIC("LocalCarrierAtlas.p7-intrinsic-carrier",LocalCarrierAtlas.class,IntrinsicCarrierResult.class,ATLAS),
        Q("LocalCarrierAtlas.p7-q-descent-presentation",LocalCarrierAtlas.class,QExtensionResult.class,ATLAS),
        A3(P7AuditInputs.A3,P7AuditInputs.Descent.class,A3SelectorTheoremResult.class,ATLAS,Q),
        REFERENCE("CCDRFinitePath.p7-fermionic-realization",RationalVector.class,FermionicRealizationResult.class),
        FERMION(P7AuditInputs.FERMION,P7AuditInputs.Fermion.class,FermionicRealizationResult.class,A3,REFERENCE);
        final String operation;final Class<?> inputType,outputType;final List<Step> parents;
        Step(String op,Class<?> in,Class<?> out,Step...parents){operation=op;inputType=in;outputType=out;this.parents=Collections.unmodifiableList(Arrays.asList(parents.clone()));}
        String producer(){return this==REFERENCE?"p7-fermionic-realization":operation;}
        boolean p7(){return ordinal()>=ATLAS.ordinal();}
    }
    public static final class Entry implements Serializable {
        private static final long serialVersionUID=1L;
        private final Step step;
        private final Object input,output;
        public final String runId,inputHash,outputHash,inputCanonical,outputCanonical;
        public final List<String> parents;
        private Entry(String run,Step step,Object input,Object output,Map<Step,Entry> prior){this.step=step;this.input=input;this.output=output;runId=run;inputCanonical=inputText(input);outputCanonical=outputText(output);inputHash=CertifiedResult.sha256(inputCanonical);outputHash=CertifiedResult.sha256(outputCanonical);List<String> p=new ArrayList<>();for(Step parent:step.parents){Entry e=prior.get(parent);if(e==null)throw new IllegalStateException("actual parent not produced: "+parent);p.add(parent.name()+"="+e.outputHash);}parents=Collections.unmodifiableList(p);if(!valid())throw new IllegalArgumentException("invalid actual registered current producer: "+step);}
        public String operation(){return step.operation;}
        public Object input(){return input;}
        public Object output(){return output;}
        public boolean valid(){return input!=null&&output!=null&&input.getClass()==step.inputType&&output.getClass()==step.outputType&&validOutput(output,step.producer())&&inputCanonical.equals(inputText(input))&&outputCanonical.equals(outputText(output))&&inputHash.equals(CertifiedResult.sha256(inputCanonical))&&outputHash.equals(CertifiedResult.sha256(outputCanonical));}
        private String json(){return new TypedJson().s("node",step.name()).s("operation",step.operation).s("producer",step.producer()).s("run_id",runId).s("input_class",step.inputType.getName()).s("output_class",step.outputType.getName()).s("input_canonical",inputCanonical).s("input_hash",inputHash).s("output_canonical",outputCanonical).s("output_hash",outputHash).ss("consumed_parents",parents).close();}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final String runId,operation,inputSnapshot;
        public final Request request;
        public final Mode mode;
        public final ArrowInventory arrowInventory;
        public final Session100Integration.CurrentOrigin commonOrigin;
        private final Map<Step,Entry> entries;
        private Result(String op,Request request,Mode mode,String run,Map<Step,Entry> entries,ArrowInventory inventory){operation=op;this.request=request;this.mode=mode;runId=run;inputSnapshot=request.canonical();this.entries=Collections.unmodifiableMap(new LinkedHashMap<>(entries));arrowInventory=inventory;commonOrigin=Session100Integration.currentOrigin(this);if(!isValid())throw new IllegalStateException("invalid current flow/consumed-parent graph");}
        public String traceHash(){StringBuilder b=new StringBuilder(runId+"\n"+mode+"\n"+inputSnapshot+"\n"+arrowInventory.definitionHash);for(Entry e:entries.values())b.append('\n').append(e.operation()).append('=').append(e.inputHash).append(':').append(e.outputHash);return CertifiedResult.sha256(b.toString());}
        public boolean isValid(){return traceValid()&&arrowInventory!=null&&arrowInventory.valid()&&commonOrigin!=null&&commonOrigin.validFor(this);}
        public Entry entry(String name){return entries.get(Step.valueOf(name));}
        public List<String> nodes(){List<String> out=new ArrayList<>();for(Step s:entries.keySet())out.add(s.name());return Collections.unmodifiableList(out);}
        public boolean traceValid(){try{if(request==null||!request.isValid()||!request.canonical().equals(inputSnapshot)||mode==null||Session100Integration.requiredProducers().size()!=10||!operation.equals(operation(mode))||request.fixture!=(mode==Mode.FIXTURE)||runId==null||runId.isEmpty()||!new ArrayList<>(entries.keySet()).equals(plan(request)))return false;
            Map<Step,Entry> prior=new LinkedHashMap<>();for(Map.Entry<Step,Entry> pair:entries.entrySet()){Step s=pair.getKey();Entry e=pair.getValue();if(e==null||e.step!=s||!runId.equals(e.runId)||!e.valid())return false;List<String> hashes=new ArrayList<>();for(Step parent:s.parents){Entry p=prior.get(parent);if(p==null||p.step.p7()!=s.p7())return false;hashes.add(parent.name()+"="+p.outputHash);}if(!hashes.equals(e.parents)||!consumes(s,e.input,e.output,prior))return false;prior.put(s,e);}
            if(request.branch!=Branch.P7){Compactification c=request.compactification;if(entries.get(Step.LAW).input!=c.transition.law||entries.get(Step.TRANSITION).input!=c.transition||entries.get(Step.DIFFERENTIAL).input!=c.differential||entries.get(Step.CONTENT).input!=c.transfer)return false;if(c.frame!=null&&entries.get(Step.FRAME).input!=c.frame||c.spectral!=null&&entries.get(Step.FLAG).input!=c.spectral||c.restriction!=null&&entries.get(Step.RESTRICTION).input!=c.restriction)return false;ResetStateRequest actualReset=(ResetStateRequest)entries.get(Step.RESET).input;if(actualReset.constraints!=c.constraints)return false;CascadeStepRequest expected=new CascadeStepRequest(c.transition.region,c.eventId,c.ordinal,c.axis,c.geometry,c.policy,(TransitionState)entries.get(Step.TRANSITION).output,(ResetStateCertificate)entries.get(Step.RESET).output,(ContentTransferCertificate)entries.get(Step.CONTENT).output,c.chiBefore,c.extents,c.tieSet);if(!expected.canonical().equals(((CascadeStepRequest)entries.get(Step.CASCADE).input).canonical()))return false;}
            return request.branch==Branch.COMPACTIFICATION||entries.get(Step.ATLAS).input==request.atlasQuery;
        }catch(RuntimeException e){return false;}}
        /** Trace validity is not native proof admission. The historical ten-arrow gate is intentionally not run here. */
        public String json(){StringBuilder a=new StringBuilder("[");for(Entry e:entries.values()){if(a.length()>1)a.append(',');a.append(e.json());}a.append(']');return new TypedJson().s("schema","SST101CurrentFlow-v1").s("operation",operation).s("run_id",runId).s("mode",mode.name()).s("branch",request.branch.name()).s("input_canonical",inputSnapshot).s("input_hash",CertifiedResult.sha256(inputSnapshot)).z("trace_valid",isValid()).z("native_physical_gate_evaluated",false).i("historical_gate_denominator",Session100Integration.requiredProducers().size()).ss("historical_required_producers",Session100Integration.requiredProducers()).z("historical_gate_recomputed",false).z("full_current_graph_claimed",false).s("scope","actual implemented registered current routes; optional unsupplied spectral inputs remain unsupplied; no physical theorem or common-origin bridge").s("law_relation","LAW and TRANSITION share the supplied law;inspection output is not a consumed transition parent").s("spectral_relation","FRAME,FLAG,RESTRICTION are separate supplied-input audits,not a chosen eigenline or Fold-to-Q bridge").z("registered_arrow_inventory_complete",arrowInventory.valid()).raw("registered_arrow_inventory",arrowInventory.json()).raw("current_common_origin_audit",commonOrigin.json()).raw("entries",a.toString()).close();}
    }
    public static String operation(Mode mode){return "CCDRFinitePath.sst101-current-"+mode.name().toLowerCase(Locale.ROOT).replace('_','-');}
    private static List<Step> plan(Request r){List<Step> p=new ArrayList<>();if(r.branch!=Branch.P7){Collections.addAll(p,Step.LAW,Step.TRANSITION);if(r.compactification.frame!=null)p.add(Step.FRAME);if(r.compactification.spectral!=null)p.add(Step.FLAG);if(r.compactification.restriction!=null)p.add(Step.RESTRICTION);Collections.addAll(p,Step.DIFFERENTIAL,Step.RESET,Step.RANKS,Step.FIELDS,Step.CONTENT,Step.CASCADE);}if(r.branch!=Branch.COMPACTIFICATION)Collections.addAll(p,Step.ATLAS,Step.MATRICES,Step.PATHS,Step.TRANSPORTERS,Step.ORIENTATION,Step.INTRINSIC,Step.Q,Step.A3,Step.REFERENCE,Step.FERMION);return p;}
    private static Object parent(Map<Step,Entry> m,Step s){Entry e=m.get(s);return e==null?null:e.output;}
    /** Internal trace lineage, not a native transition or a coordinate comparison.
     * A missing post-state must pass through as a missing reset point. */
    static boolean ownsResetPoint(TransitionState transition, ResetStateRequest reset){
        return transition!=null&&reset!=null&&reset.preState==transition.postState;
    }
    private static boolean consumes(Step s,Object input,Object output,Map<Step,Entry> m){
        if(s==Step.LAW)return ((TransitionState)output).request.law==input;
        if(s==Step.TRANSITION)return ((TransitionState)output).request==input;
        if(s==Step.FLAG)return ((SpectralFlag)output).input==input;
        if(s==Step.RESTRICTION)return ((SpectralRestrictionCertificate)output).input==input;
        if(s==Step.DIFFERENTIAL)return ((ResetDifferentialCertificate)output).input==input;
        if(s==Step.CONTENT)return ((ContentTransferCertificate)output).input==input;
        if(s==Step.FRAME)return inputText(input).equals(((Map<?,?>)((CertifiedResult)output).certificate().get("execution")).get("input_canonical"));
        if(s==Step.RESET){ResetStateRequest x=(ResetStateRequest)input;return x.reset==parent(m,Step.DIFFERENTIAL)&&ownsResetPoint((TransitionState)parent(m,Step.TRANSITION),x)&&((ResetStateCertificate)output).input==x;}
        if(s==Step.RANKS)return input==parent(m,Step.DIFFERENTIAL)&&((ResetRankRecord)output).differentialParent()==input;
        if(s==Step.FIELDS)return input==parent(m,Step.RESET)&&((ResetFieldTransferCertificate)output).stateParent()==input;
        if(s==Step.CASCADE){CascadeStepRequest x=(CascadeStepRequest)input;return x.transition==parent(m,Step.TRANSITION)&&x.reset==parent(m,Step.RESET)&&x.transfer==parent(m,Step.CONTENT)&&((CascadeState)output).input==x;}
        if(s==Step.A3){P7AuditInputs.Descent x=(P7AuditInputs.Descent)input;A3SelectorTheoremResult y=(A3SelectorTheoremResult)output;return x.atlas==parent(m,Step.ATLAS)&&x.q==parent(m,Step.Q)&&x.isValid()&&x.q.json().equals(y.certificate().get("q_parent_payload"))&&x.q.resultHash().equals(y.certificate().get("q_parent_hash"));}
        if(s==Step.FERMION){P7AuditInputs.Fermion x=(P7AuditInputs.Fermion)input;FermionicRealizationResult y=(FermionicRealizationResult)output;return x.a3==parent(m,Step.A3)&&x.reference==parent(m,Step.REFERENCE)&&y.nativeA3Parent()==x.a3&&y.referenceParent()==x.reference;}
        return !s.parents.contains(Step.ATLAS)||input==parent(m,Step.ATLAS)&&LocalCarrierDescentTheory.atlasCanonical((LocalCarrierAtlas)input).equals(((Map<?,?>)((CertifiedResult)output).certificate().get("execution")).get("input_canonical"));
    }
    private static <A> Object invoke(ConcreteMathematics m,Algebra<A> carrier,A input,Step step){
        String alias=null;
        for(algebra.concrete.ConcreteAlgebra<?> owner:Arrays.<algebra.concrete.ConcreteAlgebra<?>>asList(m.nativeLocalDynamics,m.nativeResetDifferentials,m.compactificationCascades,m.localCarrierDescent,m.ccdrFinitePaths))for(algebra.concrete.OperationRegistration r:owner.operations().values())if(r.id.equals(step.operation)){
            if(alias!=null||r.first!=carrier||r.second!=null||r.result.getParamClass()!=step.outputType)throw new IllegalStateException("ambiguous or incorrectly typed actual registration: "+step.operation);
            alias=r.alias;
        }
        if(alias==null)throw new IllegalStateException("missing actual registration: "+step.operation);
        return m.flow(carrier,Collections.singletonList(input)).performAlgebraTransfer(alias).collectAlgebraItems().get(0).getResult();
    }
    private static <A> Object add(ConcreteMathematics m,Map<Step,Entry> out,String run,Step step,Algebra<A> carrier,A input){Object value=invoke(m,carrier,input,step);out.put(step,new Entry(run,step,input,value,out));return value;}
    public static Result run(ConcreteMathematics m,Request request,Mode mode){Objects.requireNonNull(m);if(mode==null||request==null||!request.isValid()||request.fixture!=(mode==Mode.FIXTURE))throw new IllegalArgumentException("valid request and independently recomputed matching mode required");String snapshot=request.canonical(),run=UUID.randomUUID().toString();Map<Step,Entry> out=new LinkedHashMap<>();
        if(request.branch!=Branch.P7){Compactification c=request.compactification;add(m,out,run,Step.LAW,m.nativeLocalDynamics.updateLaws(),c.transition.law);TransitionState transition=(TransitionState)add(m,out,run,Step.TRANSITION,m.nativeLocalDynamics.requests(),c.transition);
            if(c.frame!=null)add(m,out,run,Step.FRAME,m.nativeLocalDynamics.sourceFrameInputs(),c.frame);if(c.spectral!=null)add(m,out,run,Step.FLAG,m.nativeLocalDynamics.spectralInputs(),c.spectral);if(c.restriction!=null)add(m,out,run,Step.RESTRICTION,m.nativeLocalDynamics.restrictionInputs(),c.restriction);
            ResetDifferentialCertificate differential=(ResetDifferentialCertificate)add(m,out,run,Step.DIFFERENTIAL,m.nativeResetDifferentials.inputs(),c.differential);ResetStateCertificate reset=(ResetStateCertificate)add(m,out,run,Step.RESET,m.nativeResetDifferentials.stateInputs(),new ResetStateRequest(differential,transition.postState,c.constraints));add(m,out,run,Step.RANKS,m.nativeResetDifferentials.algebra(),differential);add(m,out,run,Step.FIELDS,m.nativeResetDifferentials.states(),reset);ContentTransferCertificate transfer=(ContentTransferCertificate)add(m,out,run,Step.CONTENT,m.compactificationCascades.transferInputs(),c.transfer);add(m,out,run,Step.CASCADE,m.compactificationCascades.stepInputs(),new CascadeStepRequest(c.transition.region,c.eventId,c.ordinal,c.axis,c.geometry,c.policy,transition,reset,transfer,c.chiBefore,c.extents,c.tieSet));}
        if(request.branch!=Branch.COMPACTIFICATION){LocalCarrierAtlas atlas=(LocalCarrierAtlas)add(m,out,run,Step.ATLAS,m.finiteVectors.algebra(),request.atlasQuery);add(m,out,run,Step.MATRICES,m.localCarrierDescent.algebra(),atlas);add(m,out,run,Step.PATHS,m.localCarrierDescent.algebra(),atlas);add(m,out,run,Step.TRANSPORTERS,m.localCarrierDescent.algebra(),atlas);add(m,out,run,Step.ORIENTATION,m.localCarrierDescent.algebra(),atlas);add(m,out,run,Step.INTRINSIC,m.localCarrierDescent.algebra(),atlas);QExtensionResult q=(QExtensionResult)add(m,out,run,Step.Q,m.localCarrierDescent.algebra(),atlas);A3SelectorTheoremResult a3=(A3SelectorTheoremResult)add(m,out,run,Step.A3,m.localCarrierDescent.descentAuditInputs(),new P7AuditInputs.Descent(atlas,q));FermionicRealizationResult reference=(FermionicRealizationResult)add(m,out,run,Step.REFERENCE,m.finiteVectors.algebra(),new RationalVector());add(m,out,run,Step.FERMION,m.localCarrierDescent.fermionAuditInputs(),new P7AuditInputs.Fermion(a3,reference));}
        if(!snapshot.equals(request.canonical()))throw new IllegalArgumentException("request changed during actual execution");return new Result(operation(mode),request,mode,run,out,arrowInventory(m));
    }
    private static String inputText(Object x){if(x instanceof UpdateLaw)return((UpdateLaw)x).canonical();if(x instanceof LocalTransitionRequest)return((LocalTransitionRequest)x).canonical();if(x instanceof SourceFrameSelectionRequest)return((SourceFrameSelectionRequest)x).canonical();if(x instanceof SpectralFlagRequest)return((SpectralFlagRequest)x).canonical();if(x instanceof SpectralRestrictionRequest)return((SpectralRestrictionRequest)x).canonical();if(x instanceof ResetDifferentialInput)return((ResetDifferentialInput)x).canonical();if(x instanceof ResetStateRequest)return((ResetStateRequest)x).canonical();if(x instanceof ContentTransferRequest)return((ContentTransferRequest)x).canonical();if(x instanceof CascadeStepRequest)return((CascadeStepRequest)x).canonical();if(x instanceof P7AuditInputs.Descent)return((P7AuditInputs.Descent)x).canonical();if(x instanceof P7AuditInputs.Fermion)return((P7AuditInputs.Fermion)x).canonical();if(x instanceof RationalVector)return FermionicRealizationTheory.vectorInput((RationalVector)x);return outputText(x);}
    private static String identityText(DerivationIdentity id,String input,String payload){return new TypedJson().s("operation",id.operationId).s("run_id",id.runId).s("input_canonical",input).s("input_hash",id.inputHash).s("payload",payload).s("output_hash",id.outputHash).s("region",id.region).s("provenance",id.provenance.name()).close();}
    private static String outputText(Object x){if(x instanceof CertifiedResult)return((CertifiedResult)x).json();if(x instanceof LocalCarrierAtlas){LocalCarrierAtlas a=(LocalCarrierAtlas)x;return new TypedJson().s("id",a.id).ii("complexes",a.complexes).i("total",a.totalComplexes).s("provenance",a.provenance).close();}if(x instanceof TransitionState){TransitionState a=(TransitionState)x;return identityText(a.identity,a.certificateInput(),a.certificatePayload());}if(x instanceof SpectralFlag){SpectralFlag a=(SpectralFlag)x;return identityText(a.identity,a.input.canonical(),a.certificatePayload());}if(x instanceof SpectralRestrictionCertificate){SpectralRestrictionCertificate a=(SpectralRestrictionCertificate)x;return identityText(a.identity,a.input.canonical(),a.certificatePayload());}if(x instanceof ResetDifferentialCertificate){ResetDifferentialCertificate a=(ResetDifferentialCertificate)x;return identityText(a.identity,a.input.canonical(),a.certificatePayload());}if(x instanceof ResetStateCertificate){ResetStateCertificate a=(ResetStateCertificate)x;return identityText(a.identity,a.input.canonical(),a.certificatePayload());}if(x instanceof ContentTransferCertificate){ContentTransferCertificate a=(ContentTransferCertificate)x;return identityText(a.identity,a.input.canonical(),a.certificatePayload());}if(x instanceof CascadeState){CascadeState a=(CascadeState)x;return new TypedJson().s("state",identityText(a.identity,a.input.canonical(),a.certificatePayload())).s("capacity_payload",a.capacity==null?null:a.capacity.json()).close();}throw new IllegalArgumentException("no current exact canonicalizer for "+x.getClass().getName());}
    private static boolean validOutput(Object x,String op){if(x instanceof CertifiedResult){CertifiedResult r=(CertifiedResult)x;return r.valid()&&r.operation().equals(op)&&r.executionValid();}if(x instanceof LocalCarrierAtlas)return((LocalCarrierAtlas)x).isValid();if(x instanceof TransitionState)return((TransitionState)x).isValid()&&((TransitionState)x).identity.operationId.equals(op);if(x instanceof SpectralFlag)return((SpectralFlag)x).isValid()&&((SpectralFlag)x).identity.operationId.equals(op);if(x instanceof SpectralRestrictionCertificate)return((SpectralRestrictionCertificate)x).isValid()&&((SpectralRestrictionCertificate)x).identity.operationId.equals(op);if(x instanceof ResetDifferentialCertificate)return((ResetDifferentialCertificate)x).isValid()&&((ResetDifferentialCertificate)x).identity.operationId.equals(op);if(x instanceof ResetStateCertificate)return((ResetStateCertificate)x).isValid()&&((ResetStateCertificate)x).identity.operationId.equals(op);if(x instanceof ContentTransferCertificate)return((ContentTransferCertificate)x).isValid()&&((ContentTransferCertificate)x).identity.operationId.equals(op);return x instanceof CascadeState&&((CascadeState)x).isValid()&&((CascadeState)x).identity.operationId.equals(op);}
}
