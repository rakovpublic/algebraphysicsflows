package mathematics.topology;

import java.util.*;

/** Role-aware consumer of the existing exact reset engine;no second rank computation or native promotion. */
public final class ResetRankAdmission extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OP="NativeResetDifferential.rank-claim";
    private static final List<String> ASSUMPTIONS=Collections.singletonList("Requested value/role is checked against its actual exact parent;comparator rank is not native reset physics");
    public final ResetRankRequest request;
    private ResetRankAdmission(DerivationProvenance provenance,String status,Map<String,Object> data,Map<String,String> hypotheses,ResetRankRequest request){super(OP,provenance,status,ASSUMPTIONS,Collections.emptyList(),immutableCertificate(data),hypotheses);this.request=request;}
    private static boolean exactParent(ResetRankRequest r){return r.parent!=null&&r.parent.valid()&&r.parent.differentialParent()!=null&&r.parent.differentialParent().hasRegisteredProducer();}
    private static Integer actual(ResetRankRequest r){
        if(!exactParent(r)||r.evidence!=ResetRankRequest.Evidence.EXACT_PARENT)return null;
        ResetDifferentialCertificate p=r.parent.differentialParent();
        switch(r.quantity){case METRIC:return p.qMetric();case FULL_JACOBIAN_NULLITY:return p.qFullJac();case SPATIAL_COMPARATOR_NULLITY:return p.spatialNullity;case NATIVE_SPATIAL_EVENT:return p.nativeMap()?p.qEventNative():null;case FULL_FIBRE_DIMENSION:return p.fullFibreDimension;case SPATIAL_FIBRE_DIMENSION:return p.spatialFibreDimension;case SOURCE_HARD_CORE:return null;default:throw new IllegalArgumentException("unsupported rank role");}
    }
    private static String reason(ResetRankRequest r,Integer value){if(r.quantity==ResetRankRequest.Quantity.SOURCE_HARD_CORE)return "SOURCE_PRESCRIPTION_IS_NOT_COMPUTED_RANK";if(r.evidence!=ResetRankRequest.Evidence.EXACT_PARENT)return "EXACT_ROLE_SPECIFIC_CERTIFICATE_REQUIRED";if(!exactParent(r))return "EXACT_PARENT_NOT_SUPPLIED_OR_INVALID";if(value==null)return r.quantity==ResetRankRequest.Quantity.NATIVE_SPATIAL_EVENT?"NATIVE_FULL_RESET_NOT_DERIVED":"REQUESTED_QUANTITY_NOT_DERIVED";return value.intValue()==r.claimedValue?"EXACT_ROLE_VALUE_CONFIRMED":"ROLE_VALUE_MISMATCH";}
    private static Map<String,Object> data(ResetRankRequest r){if(r==null||!r.isValid())throw new IllegalArgumentException("invalid rank request schema");Integer value=actual(r);boolean admitted=value!=null&&value.intValue()==r.claimedValue;return c().put("schema","ResetRankAdmission-v1").put("quantity",r.quantity.name()).put("evidence",r.evidence.name()).put("claimed_value",r.claimedValue).put("exact_role_value",value).put("admitted",admitted).put("reason",reason(r,value)).put("parent_operation",r.parent==null?null:r.parent.operation()).put("parent_result_hash",r.parent==null?null:r.parent.resultHash()).put("parent_payload",r.parent==null?null:r.parent.json()).put("native_physical_rank_claim",admitted&&r.quantity==ResetRankRequest.Quantity.NATIVE_SPATIAL_EVENT).map();}
    private static Map<String,String> hypotheses(ResetRankRequest r){Integer value=actual(r);return h().put("actual exact parent",exactParent(r)).put("exact rather than numeric/metric/source evidence",r.evidence==ResetRankRequest.Evidence.EXACT_PARENT).put("requested role derived",value!=null).put("role value matches",value!=null&&value.intValue()==r.claimedValue).map();}
    private static DerivationProvenance provenance(ResetRankRequest r){return exactParent(r)?r.parent.provenance():DerivationProvenance.DECLARED;}
    private static String status(ResetRankRequest r){Integer value=actual(r);return value!=null&&value.intValue()==r.claimedValue?"RANK_ROLE_ADMITTED":"RANK_ROLE_REJECTED";}
    public static ResetRankAdmission compute(ResetRankRequest r){Map<String,Object> data=data(r);ResetRankAdmission p=new ResetRankAdmission(provenance(r),status(r),data,hypotheses(r),r);String region=exactParent(r)?r.parent.differentialParent().input.region:"RANK_PARENT_NOT_SUPPLIED";return new ResetRankAdmission(p.provenance(),p.status(),executionCertificate(p,r.canonical(),region),p.hypotheses(),r);}
    public boolean admitted(){return valid()&&z("admitted")&&allHypothesesPass();}
    @Override protected boolean check(){try{if(request==null||!request.isValid()||!operation().equals(OP)||provenance()!=provenance(request)||!status().equals(status(request))||!assumptions().equals(ASSUMPTIONS)||!sourceQuotes().isEmpty()||!hypotheses().equals(hypotheses(request))||!executionValid())return false;Map<String,Object> actual=new LinkedHashMap<>(certificate());actual.remove("execution");Map<?,?> execution=(Map<?,?>)certificate().get("execution");String region=exactParent(request)?request.parent.differentialParent().input.region:"RANK_PARENT_NOT_SUPPLIED";return immutableCertificate(data(request)).equals(actual)&&request.canonical().equals(execution.get("input_canonical"))&&region.equals(execution.get("region"));}catch(RuntimeException malformed){return false;}}
}
