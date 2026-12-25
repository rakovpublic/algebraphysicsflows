package mathematics.topology;

import mathematics.jordan.P7CoverRefinement;
import java.io.Serializable;
import java.util.*;

/** An exact missing-bridge cut that CONSUMES a separately traced full-atlas refinement.
 * No constructor accepts a native flag,an alternative atlas,or an invented physical map.
 */
public final class PhysicalCarrierBridgeCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;public static final String OP="LocalCarrierAtlas.p7-physical-carrier-bridge-audit";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;public final P7CoverRefinement.Result refinement;public final SourceMechanismCertificate reset;
        public Request(P7CoverRefinement.Result refinement,SourceMechanismCertificate reset){if(refinement==null||!refinement.valid()||!P7CoverRefinement.OP.equals(refinement.operation())||refinement.i("original_complexes")!=16||refinement.i("original_components")!=17||!refinement.z("all_components_retained")||reset==null||!reset.valid()||!SourceMechanismCertificate.RESET.equals(reset.operation()))throw new IllegalArgumentException("actual complete refinement and reset audit parents required");this.refinement=refinement;this.reset=reset;}
        public boolean isValid(){try{new Request(refinement,reset);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return refinement.json()+";post_fold_reset_audit="+reset.json();}
    }
    /** Unadopted but fully typed indexing proposal; no entropy functional is invented. */
    public static final class IndexCandidate implements Serializable {
        private static final long serialVersionUID=1L;
        public final int sourceSpatialDimension,spacetimeDimension,spatialDimension,boundaryDimension;
        public final int sourceNewtonLengthPower,sourceAreaOverNewtonPower,sourceWeylTermPower;
        public final int proposedNewtonLengthPower,proposedAreaOverNewtonPower,proposedWeylTermPower,requiredWeylCoefficientLengthPower;
        public final String sourceSha256="05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb";
        public final String premiseOrigin="NEW_CANDIDATE_PREMISE",adoption="NOT_ADOPTED",entropyFunctional="NOT_SUPPLIED";
        private IndexCandidate(int k){if(k<2||k>64)throw new IllegalArgumentException("bounded source spatial dimension2..64 required");sourceSpatialDimension=k;spacetimeDimension=k+1;spatialDimension=k;boundaryDimension=k-1;sourceNewtonLengthPower=k-2;sourceAreaOverNewtonPower=(k-1)-sourceNewtonLengthPower;sourceWeylTermPower=k-4-sourceNewtonLengthPower;proposedNewtonLengthPower=spacetimeDimension-2;proposedAreaOverNewtonPower=boundaryDimension-proposedNewtonLengthPower;proposedWeylTermPower=spacetimeDimension-4-proposedNewtonLengthPower;requiredWeylCoefficientLengthPower=-proposedWeylTermPower;}
        public boolean valid(){return spacetimeDimension==spatialDimension+1&&boundaryDimension==spatialDimension-1&&proposedAreaOverNewtonPower==0&&sourceAreaOverNewtonPower==1&&sourceWeylTermPower==-2&&proposedWeylTermPower==-2;}
    }
    public static IndexCandidate indexingCandidate(mathematics.linear.RationalVector v){if(v==null||v.dimension()!=1||!v.get(0).denominator().equals(java.math.BigInteger.ONE))throw new IllegalArgumentException("one exact source spatial dimension required");return new IndexCandidate(v.get(0).numerator().intValueExact());}
    public enum MissingArrow { SOURCE_EVENT_LAW, ACTUAL_POST_FOLD_STATE, ORIENTED_A1_MAP, OCTONION_SECTION_MAP, QUATERNION_STRUCTURE_MAP, TRANSITION_COMPATIBILITY, LORENTZ_MODULE, DIRAC_DOMAIN, PHYSICAL_CHIRAL_SPECTRUM }
    public static final class CandidateRequest implements Serializable {
        private static final long serialVersionUID=1L;
        public final TriggerCascadeAdmission sourceAdmission;
        public final mathematics.jordan.Session89Local.ModuleComparison comparison;
        public final IndexCandidate indexing;
        public CandidateRequest(TriggerCascadeAdmission s,mathematics.jordan.Session89Local.ModuleComparison c,IndexCandidate i){
            if(s==null||!s.valid()||!TriggerCascadeAdmission.SOURCE.equals(s.operation())||s.ready()||c==null||!c.valid()||i==null||!i.valid())throw new IllegalArgumentException("actual blocked SOURCE admission, explicit computed A1 comparison and typed unadopted indexing parent required");
            if(s.has("extents")&&s.certificate().get("extents")!=null&&((List<?>)s.certificate().get("extents")).size()!=i.spatialDimension)throw new IllegalArgumentException("source state and indexing spatial dimensions disagree");sourceAdmission=s;comparison=c;indexing=i;
        }
        public boolean valid(){try{new CandidateRequest(sourceAdmission,comparison,indexing);return true;}catch(RuntimeException e){return false;}}
    }
    public static final class CandidateBoundary implements Serializable {
        private static final long serialVersionUID=1L;public final CandidateRequest parents;
        public final String stateHash,physicalIdentification="NOT_IDENTIFIED";
        public final List<String> actualSourceBlockers;public final Map<MissingArrow,List<MissingArrow>> dependencies;
        private CandidateBoundary(CandidateRequest q){parents=q;stateHash=q.sourceAdmission.s("state_sha256");actualSourceBlockers=Collections.unmodifiableList(new ArrayList<String>(q.sourceAdmission.<String>list("source_blockers")));Map<MissingArrow,List<MissingArrow>> g=new EnumMap<>(MissingArrow.class);
            g.put(MissingArrow.SOURCE_EVENT_LAW,Collections.emptyList());g.put(MissingArrow.ACTUAL_POST_FOLD_STATE,Collections.singletonList(MissingArrow.SOURCE_EVENT_LAW));
            for(MissingArrow a:Arrays.asList(MissingArrow.ORIENTED_A1_MAP,MissingArrow.OCTONION_SECTION_MAP,MissingArrow.QUATERNION_STRUCTURE_MAP))g.put(a,Collections.singletonList(MissingArrow.ACTUAL_POST_FOLD_STATE));
            g.put(MissingArrow.TRANSITION_COMPATIBILITY,Collections.unmodifiableList(Arrays.asList(MissingArrow.ORIENTED_A1_MAP,MissingArrow.OCTONION_SECTION_MAP,MissingArrow.QUATERNION_STRUCTURE_MAP)));
            g.put(MissingArrow.LORENTZ_MODULE,Collections.singletonList(MissingArrow.ACTUAL_POST_FOLD_STATE));g.put(MissingArrow.DIRAC_DOMAIN,Collections.unmodifiableList(Arrays.asList(MissingArrow.LORENTZ_MODULE,MissingArrow.TRANSITION_COMPATIBILITY)));g.put(MissingArrow.PHYSICAL_CHIRAL_SPECTRUM,Collections.singletonList(MissingArrow.DIRAC_DOMAIN));dependencies=Collections.unmodifiableMap(g);
        }
        public boolean valid(){return parents.valid()&&!actualSourceBlockers.isEmpty()&&stateHash.equals(parents.sourceAdmission.s("state_sha256"));}
        public MissingArrow firstMissingArrow(){return MissingArrow.SOURCE_EVENT_LAW;}
        public boolean admitsNativePhysicalContinuation(){return false;}
        public int newNativePhysicalArrows(){return 0;}
        public int historicalDenominator(){return 10;}
    }
    public static CandidateBoundary consumeCandidates(CandidateRequest q){if(q==null||!q.valid())throw new IllegalArgumentException("actual parent-bound candidate bridge input required");return new CandidateBoundary(q);}
    private final Request request;
    private PhysicalCarrierBridgeCertificate(Request r,Map<String,Object>d){super(OP,DerivationProvenance.SOURCE_CONDITIONAL,"PHYSICAL_CARRIER_BRIDGE_NOT_DERIVED",Arrays.asList("Existing finite P7 atlas is an algebraic input,not a source-derived post-fold physical carrier","Only certified full chart-copy refinement class investigated"),Arrays.asList("AD-227","Synthesis section21.2 CDT -> algebra chain asserts no addressed post-fold-state -> finite P7 module map"),immutableCertificate(d),h().put("complete atlas parent",true).nc("physical bridge").map());request=r;}
    public static PhysicalCarrierBridgeCertificate compute(Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("actual parent chain required");PhysicalCarrierBridgeCertificate p=new PhysicalCarrierBridgeCertificate(r,data(r));return new PhysicalCarrierBridgeCertificate(r,executionCertificate(p,r.canonical(),r.refinement.s("atlas")));}
    protected boolean check(){try{return request.isValid()&&executionValid()&&request.canonical().equals(((Map<?,?>)certificate().get("execution")).get("input_canonical"))&&jsonWithoutCertificateField("execution").equals(new PhysicalCarrierBridgeCertificate(request,data(request)).json());}catch(RuntimeException e){return false;}}
    public PhysicalCarrierBridgeCertificate withCertificate(Map<String,Object> c){Map<String,Object>d=new LinkedHashMap<>(c);d.remove("execution");PhysicalCarrierBridgeCertificate p=new PhysicalCarrierBridgeCertificate(request,d);return new PhysicalCarrierBridgeCertificate(request,executionCertificate(p,request.canonical(),request.refinement.s("atlas")));}
    private static Map<String,Object> data(Request r){boolean established=r.refinement.z("refinement_established"),persists=r.refinement.z("obstruction_persists");String outcome=established&&persists?"OBSTRUCTION_PERSISTS_UNDER_ADMISSIBLE_REFINEMENT":"COVER_UNDERDETERMINED";
        return c().put("atlas",r.refinement.s("atlas")).put("refinement_outcome",outcome).put("refinement_class","Full strict chart-copy pullbacks of the entire native representation groupoid only").put("refinement_parent_hash",r.refinement.resultHash()).put("refinement_parent_payload",r.refinement.json()).put("reset_parent_hash",r.reset.resultHash()).put("reset_parent_payload",r.reset.json()).put("represented_object","Full finite P7 rank5 carrier with all16 complexes,17 components and81 addressed vertex occurrences").put("missing_bridge_data",Arrays.asList("actual post-fold state and spatial leaf","map to every addressed local P7 representation/module","transition and overlap/action/field compatibility","physical component coverage and source provenance")).put("first_missing_producer","SOURCE_DERIVED_POST_FOLD_STATE_TO_ADDRESSED_P7_CARRIER").put("positive_Q_A3_admitted",false).put("Q_branch",persists?"DESCENDED_Q_OBJECT_OBSTRUCTED":"COVER_UNDERDETERMINED").put("native_physical_carrier",false).put("native_sm_derived",false).put("type_compatibility_is_physical_bridge",false).put("finite_model_obstruction_is_universal_no_go",false).put("fermionic_missing",Arrays.asList("native Lorentz/Spin module and lift","physical fermion representation","Dirac operator and analytic domain","connection and transport","chirality,full index and anomaly data")).put("finite_real_triple_is_spacetime_constructor",false).put("family_number_from_extension_dimension",false).put("native_E8_induction",false).put("SCAN_is_general_proof",false).put("transporter_choice_adopted",false).put("AD230_232","ANSWERED: no native update-law, spectral flag or universal transporter adopted").map();}
}
