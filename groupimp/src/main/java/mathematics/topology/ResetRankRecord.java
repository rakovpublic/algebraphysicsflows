package mathematics.topology;

import java.util.*;

/** Typed, separately named reset ranks and hypotheses; no metric/full/spatial/native substitution. */
public final class ResetRankRecord extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OP="NativeResetDifferential.rank-record";
    private final ResetDifferentialCertificate parent;
    private static final List<String> ASSUMPTIONS=Collections.singletonList("Actual reset-differential producer;declared/comparator data do not become a source-native full reset");
    public ResetRankRecord(String operation,DerivationProvenance provenance,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses,ResetDifferentialCertificate parent){super(operation,provenance,status,assumptions,quotes,immutableCertificate(certificate),hypotheses);this.parent=parent;}
    public ResetDifferentialCertificate differentialParent(){return parent;}
    private static void domain(ResetDifferentialCertificate r){if(r==null||!r.hasRegisteredProducer())throw new IllegalArgumentException("Actual registered reset differential producer required");}
    private static Map<String,Object> data(ResetDifferentialCertificate r){
        domain(r);ResetDifferentialInput in=r.input;String stratum;
        if(in.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT)stratum="NOT_SUPPLIED";
        else if(in.kind==ResetDifferentialInput.Kind.ABSOLUTE_VALUE)stratum=in.point.signum()==0?"ABS_VALUE_INTERFACE_x=0;AMBIENT_DERIVATIVE_UNDEFINED":in.point.signum()>0?"OPEN_HALF_LINE_x>0":"OPEN_HALF_LINE_x<0";
        else if(in.kind==ResetDifferentialInput.Kind.SQUARE)stratum=in.point.signum()==0?"AMBIENT_POLYNOMIAL_GERM_AT_CRITICAL_POINT_x=0":"AMBIENT_POLYNOMIAL_REGULAR_GERM";
        else if(in.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP)stratum="AMBIENT_POLYNOMIAL_GERM_WITH_DECLARED_AFFINE_SPATIAL_LEAF";
        else stratum="ENTIRE_DECLARED_LINEAR_DOMAIN_WITH_SUPPLIED_SPATIAL_INJECTION";
        mathematics.numbers.Rational[][] jacobian=null,inclusion=null;
        if(r.differentialDefined){if(in.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||in.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP){jacobian=in.jacobian();inclusion=in.spatialInclusion();}else{jacobian=new mathematics.numbers.Rational[][]{{in.kind==ResetDifferentialInput.Kind.SQUARE?in.point.multiply(mathematics.numbers.Rational.of(2)):mathematics.numbers.Rational.of(in.point.signum())}};inclusion=new mathematics.numbers.Rational[][]{{mathematics.numbers.Rational.ONE}};}}
        List<Object> polynomials=new ArrayList<>();if(in.mapDefinition!=null)for(ResetMapDefinition.Polynomial p:in.mapDefinition.outputs())polynomials.add(ResetFieldTransferCertificate.terms(p));
        Map<String,Object> q=c().put("q_metric",r.qMetric()).put("q_fullJac",r.qFullJac()).put("q_event_native",r.qEventNative()).put("q_fibre",r.qFibre()).put("q_fibre_full",r.fullFibreDimension).put("q_event_comparator",r.spatialNullity).map();
        return c().put("schema","ResetRankRecord-v1").put("parent_operation",r.identity.operationId).put("parent_run_id",r.identity.runId).put("parent_input_hash",r.identity.inputHash).put("parent_output_hash",r.identity.outputHash).put("parent_payload",r.certificatePayload()).put("map_input",in.canonical()).put("map_kind",in.kind.name()).put("scalar_point",in.point).put("jacobian",jacobian).put("spatial_inclusion",inclusion).put("polynomial_outputs",polynomials).put("ambient_point",in.spatialLeaf==null?null:in.spatialLeaf.point()).put("quantities",q).put("full_rank",r.fullRank).put("spatial_rank",r.spatialRank).put("full_kernel",r.fullKernel()).put("spatial_kernel_in_inclusion_coordinates",r.spatialKernel()).put("differential_defined",r.differentialDefined).put("constant_full_rank_near_point",r.constantRankNearPoint).put("constant_spatial_rank_near_point",r.constantSpatialRankNearPoint).put("regularity",r.regularity()).put("stratum",stratum).put("spatial_leaf_address",in.spatialLeaf==null?null:in.spatialLeaf.leafAddress).put("fibre_justification",r.fibreJustification()).put("native_full_reset_derived",false).put("q_source_reused_as_computed_rank",false).map();
    }
    private static Map<String,String> hypotheses(ResetDifferentialCertificate r){H h=h().put("actual typed differential certificate",true).put("no source/native rank promotion",true);if(r.input.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT)return h.nc("actual full reset supplied").nc("ambient derivative").nc("local full constant rank").nc("local spatial constant rank").map();return h.put("actual full reset supplied",true).put("ambient derivative",r.differentialDefined).put("local full constant rank",r.constantRankNearPoint).put("local spatial constant rank",r.constantSpatialRankNearPoint).map();}
    private static String status(ResetDifferentialCertificate r){return r.status.name();}
    private static String input(ResetDifferentialCertificate r){return "ResetRankRecord-v1\n"+r.identity.operationId+"\n"+r.identity.runId+"\n"+r.identity.inputHash+"\n"+r.identity.outputHash;}
    public static ResetRankRecord compute(ResetDifferentialCertificate r){Map<String,Object> c=data(r);ResetRankRecord p=new ResetRankRecord(OP,r.identity.provenance,status(r),ASSUMPTIONS,Collections.emptyList(),c,hypotheses(r),r);return new ResetRankRecord(OP,p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),executionCertificate(p,input(r),r.input.region),p.hypotheses(),r);}
    @Override protected boolean check(){try{if(parent==null||!operation().equals(OP)||provenance()!=parent.identity.provenance||!assumptions().equals(ASSUMPTIONS)||!sourceQuotes().isEmpty()||!hypotheses().equals(hypotheses(parent))||!status().equals(status(parent))||!executionValid())return false;Map<String,Object> actual=new LinkedHashMap<>(certificate());actual.remove("execution");Map<?,?> e=(Map<?,?>)certificate().get("execution");return immutableCertificate(data(parent)).equals(actual)&&input(parent).equals(e.get("input_canonical"))&&parent.input.region.equals(e.get("region"));}catch(RuntimeException ex){return false;}}
}
