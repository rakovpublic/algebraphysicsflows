package mathematics.topology;

import mathematics.numbers.Rational;
import java.util.*;

/** Separate coefficient identities for addressed geometry,matter,Weyl,gauge and content components. */
public final class ResetFieldTransferCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OP="NativeResetDifferential.field-transfer-audit";
    private static final List<String> ASSUMPTIONS=Collections.singletonList("Only the explicitly supplied addressed component maps are audited;neither pointwise equality nor one field's preservation proves another field or a native reset");
    private final ResetStateCertificate parent;
    public ResetFieldTransferCertificate(String operation,DerivationProvenance provenance,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses,ResetStateCertificate parent){super(operation,provenance,status,assumptions,quotes,immutableCertificate(certificate),hypotheses);this.parent=parent;}
    public ResetStateCertificate stateParent(){return parent;}
    public boolean fullDeclaredIdentity(){return valid()&&z("all_five_named_fields_supplied")&&z("all_declared_field_identities_verified");}

    /** T15745: verify a supplied polynomial identity for one addressed field on the
     * declared pre-constraint locus. This is not the ambient coordinate identity,
     * nor a native field-transfer or physical-leaf producer. No witness is selected.
     */
    public boolean verifyDeclaredFieldIdentityModuloPreConstraints(String address, ResetMapDefinition.Field field,
            List<ResetMapDefinition.Polynomial> multipliers) {
        if (!valid() || !parent.eventConstraintTransportVerified() || address == null || field == null
                || multipliers == null || parent.input.reset.input.kind != ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP)
            return false;
        ResetMapDefinition map = parent.input.reset.input.mapDefinition;
        ResetStateRequest.ConstraintModule constraints = parent.input.constraints;
        int source = -1, target = -1, n = map.domainDimension();
        for (int i = 0; i < n; i++) {
            ResetMapDefinition.Component c = map.domain().get(i);
            if (c.field == field && c.address.equals(address)) source = i;
        }
        for (int i = 0; i < map.codomainDimension(); i++) {
            ResetMapDefinition.Component c = map.codomain().get(i);
            if (c.field == field && c.address.equals(address)) target = i;
        }
        if (source < 0 || target < 0 || multipliers.size() != constraints.preGenerators.rows()) return false;
        Rational[] minusCoordinate = new Rational[n];
        Arrays.fill(minusCoordinate, Rational.ZERO);
        minusCoordinate[source] = Rational.of(-1);
        ResetMapDefinition.Polynomial residual = map.outputs().get(target).add(
                ResetMapDefinition.Polynomial.affine(minusCoordinate, Rational.ZERO));
        int terms = 0;
        for (int i = 0; i < multipliers.size(); i++) {
            ResetMapDefinition.Polynomial p = multipliers.get(i);
            if (p == null || p.variables != n || p.degree() > 7 || (terms += p.terms().size()) > 256) return false;
            Rational[] row = new Rational[n];
            for (int j = 0; j < n; j++) row[j] = constraints.preGenerators.get(i, j);
            residual = residual.add(p.multiplyAffine(row, constraints.preConstants.get(i).negate()).scale(Rational.of(-1)));
        }
        return residual.isZero();
    }
    private static void domain(ResetStateCertificate r){if(r==null||!r.isValid()||!Arrays.asList("NativeResetDifferential.apply-reset","NativeResetDifferential.constraint-transport").contains(r.identity.operationId))throw new IllegalArgumentException("Actual registered reset-state producer required");}
    static List<Object> terms(ResetMapDefinition.Polynomial p){List<Object> out=new ArrayList<>();for(ResetMapDefinition.Term t:p.terms())out.add(c().put("powers",t.powers()).put("coefficient",t.coefficient.toString()).map());return out;}
    private static List<String> values(mathematics.linear.RationalVector v){if(v==null)return null;List<String> out=new ArrayList<>();for(int i=0;i<v.dimension();i++)out.add(v.get(i).toString());return out;}
    private static List<Object> components(List<ResetMapDefinition.Component> list){List<Object> out=new ArrayList<>();for(ResetMapDefinition.Component c:list)out.add(c().put("address",c.address).put("field",c.field.name()).map());return out;}
    private static Map<String,Object> data(ResetStateCertificate r){
        domain(r);ResetDifferentialInput in=r.input.reset.input;boolean schema=in.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP;ResetMapDefinition m=schema?in.mapDefinition:null;Map<String,Object> groups=new LinkedHashMap<>();boolean named=true,all=true;
        for(ResetMapDefinition.Field field:ResetMapDefinition.Field.values()){
            int inputCount=0,outputCount=0,matched=0;boolean equal=true;List<Object> rows=new ArrayList<>();
            if(schema){
                for(ResetMapDefinition.Component c:m.domain())if(c.field==field)inputCount++;
                for(int k=0;k<m.codomainDimension();k++){
                    ResetMapDefinition.Component out=m.codomain().get(k);if(out.field!=field)continue;outputCount++;int source=-1;
                    for(int j=0;j<m.domainDimension();j++){ResetMapDefinition.Component a=m.domain().get(j);if(a.field==field&&a.address.equals(out.address)){source=j;break;}}
                    if(source<0){equal=false;rows.add(c().put("output_address",out.address).put("input_index",null).put("output_index",k).put("global_coordinate_identity",null).put("polynomial_residual",null).put("point_value_equal",null).put("reason","NO_MATCHING_INPUT_FIELD_ADDRESS").map());continue;}
                    matched++;Rational[] weights=new Rational[m.domainDimension()];Arrays.fill(weights,Rational.ZERO);weights[source]=Rational.of(-1);ResetMapDefinition.Polynomial delta=m.outputs().get(k).add(ResetMapDefinition.Polynomial.affine(weights,Rational.ZERO));boolean identity=delta.isZero();equal&=identity;
                    Boolean point=r.input.preState==null||r.postState==null?null:r.input.preState.get(source).equals(r.postState.get(k));
                    rows.add(c().put("output_address",out.address).put("input_index",source).put("output_index",k).put("global_coordinate_identity",identity).put("polynomial_residual",terms(delta)).put("point_value_equal",point).put("reason",identity?"EXACT_SUPPLIED_COORDINATE_IDENTITY":"NONZERO_EXACT_COEFFICIENT_RESIDUAL").map());
                }
            }
            boolean covered=inputCount>0&&inputCount==outputCount&&matched==inputCount;Boolean identity=covered?equal:null;String terminal=!schema?"FIELD_SCHEMA_NOT_SUPPLIED":inputCount==0&&outputCount==0?"COMPONENT_NOT_SUPPLIED":!covered?"INCOMPLETE_FIELD_ADDRESS_MATCH":equal?"DECLARED_COMPONENT_IDENTITY":"DECLARED_COMPONENT_CHANGED";
            if(field!=ResetMapDefinition.Field.OTHER)named&=covered;
            if(inputCount>0||outputCount>0)all&=covered&&equal;
            groups.put(field.name(),c().put("terminal",terminal).put("input_components",inputCount).put("output_components",outputCount).put("matched_components",matched).put("global_coordinate_identity",identity).put("rows",rows).map());
        }
        List<Object> polynomials=new ArrayList<>();if(schema)for(ResetMapDefinition.Polynomial p:m.outputs())polynomials.add(terms(p));
        return c().put("schema","ResetFieldTransfer-v1").put("parent_operation",r.identity.operationId).put("parent_run_id",r.identity.runId).put("parent_input_hash",r.identity.inputHash).put("parent_output_hash",r.identity.outputHash).put("parent_payload",r.certificatePayload()).put("reset_operation",r.resetProducer.operationId).put("reset_run_id",r.resetProducer.runId).put("reset_output_hash",r.resetProducer.outputHash).put("map_kind",in.kind.name()).put("field_schema_available",schema).put("map_input_components",schema?components(m.domain()):Collections.emptyList()).put("map_output_components",schema?components(m.codomain()):Collections.emptyList()).put("map_outputs",polynomials).put("pre_state",values(r.input.preState)).put("post_state",values(r.postState)).put("post_state_available",r.postState!=null).put("fields",groups).put("all_five_named_fields_supplied",schema&&named).put("all_declared_field_identities_verified",schema&&all).put("pointwise_equality_used_as_global_proof",false).put("native_full_reset_derived",false).put("q_event_native",null).map();
    }
    private static Map<String,String> hypotheses(ResetStateCertificate r){H h=h().put("actual reset-state parent",true).put("component claims use coefficient identities,not point tests",true).put("no field-to-field or native promotion",true);if(r.input.reset.input.kind!=ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP)h.nc("addressed field maps supplied");else h.put("addressed field maps supplied",true);return h.map();}
    private static String status(Map<String,Object> c){return Boolean.TRUE.equals(c.get("field_schema_available"))?"DECLARED_RESET_FIELDS_AUDITED_SEPARATELY":"RESET_FIELD_SCHEMA_NOT_SUPPLIED";}
    private static String input(ResetStateCertificate r){return "ResetFieldTransfer-v1\n"+r.identity.operationId+"\n"+r.identity.runId+"\n"+r.identity.inputHash+"\n"+r.identity.outputHash;}
    public static ResetFieldTransferCertificate compute(ResetStateCertificate r){Map<String,Object> c=data(r);ResetFieldTransferCertificate p=new ResetFieldTransferCertificate(OP,DerivationProvenance.EXTERNAL_COMPARATOR,status(c),ASSUMPTIONS,Collections.emptyList(),c,hypotheses(r),r);return new ResetFieldTransferCertificate(OP,p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),executionCertificate(p,input(r),r.input.reset.input.region),p.hypotheses(),r);}
    @Override protected boolean check(){try{if(parent==null||!operation().equals(OP)||provenance()!=DerivationProvenance.EXTERNAL_COMPARATOR||!assumptions().equals(ASSUMPTIONS)||!sourceQuotes().isEmpty()||!hypotheses().equals(hypotheses(parent))||!executionValid())return false;Map<String,Object> expected=immutableCertificate(data(parent)),actual=new LinkedHashMap<>(certificate());actual.remove("execution");Map<?,?> e=(Map<?,?>)certificate().get("execution");return expected.equals(actual)&&status(expected).equals(status())&&input(parent).equals(e.get("input_canonical"))&&parent.input.reset.input.region.equals(e.get("region"));}catch(RuntimeException ex){return false;}}
}
