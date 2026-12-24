package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;

/** Exact certificates for supplied finite data; no native spin, module descent or analytic index claim. */
public final class FiniteSpectralTripleCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String CERTIFY="ComplexOperator(Qi).certify-real-triple";
    public static final String TRANSPORT="ComplexOperator(Qi).transport-real-triple-certificate";
    private static final String REGION="supplied-finite-real-spectral-data";
    private static final String SCOPE="FINITE_SUPPLIED_AXIOM_VERIFICATION_NOT_NATIVE_FERMION_OR_ANALYTIC_INDEX";
    private static final List<String> ASSUMPTIONS=Collections.unmodifiableList(Arrays.asList("Supplied H=C^n,1<=n<=8;entire finite Hilbert-space operator domain;supplied represented generators,antiunitary and optional grading","No source-native fermionic module,spacetime Spin action,connection,descent,analytic index or anomaly derivation"));
    private static final int[] EPS={1,1,-1,-1,-1,-1,1,1},EPS_D={1,-1,1,1,1,-1,1,1};
    private final FiniteComplexSpectralTriple triple;
    private final FiniteComplexRealStructure realStructure;
    private final FiniteSpectralTripleCertificate parent;
    private final ComplexOperator basis;
    private final int depth;

    /** Restoration/claim constructor: validity recomputes against actual typed inputs, not caller flags. */
    public FiniteSpectralTripleCertificate(String operation,DerivationProvenance provenance,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses,FiniteComplexSpectralTriple triple,FiniteComplexRealStructure realStructure,FiniteSpectralTripleCertificate parent,ComplexOperator basis){
        super(operation,provenance,status,assumptions,quotes,immutableCertificate(certificate),hypotheses);
        this.triple=triple;this.realStructure=realStructure;this.parent=parent;this.basis=basis;this.depth=parent==null?0:parent.depth+1;
        if(depth>8)throw MathFailure.invalid("Finite certificate transport depth limit8");
    }
    public FiniteComplexSpectralTriple suppliedTriple(){return triple;}
    public FiniteComplexRealStructure suppliedRealStructure(){return realStructure;}
    public FiniteSpectralTripleCertificate transportParent(){return parent;}
    public ComplexOperator changeOfBasis(){return basis;}
    private static RationalComplex scalar(int sign){return new RationalComplex(Rational.of(sign),Rational.ZERO);}
    private static ComplexOperator identity(int n){return ComplexOperator.real(RationalMatrix.identity(n));}
    private static ComplexOperator minus(ComplexOperator a,ComplexOperator b){return a.add(b.scale(scalar(-1)));}
    private static ComplexOperator transpose(ComplexOperator a){return a.conjugate().adjoint();}
    private static ComplexOperator conjugate(ComplexOperator w,ComplexOperator a){return w.multiply(a).multiply(w.adjoint());}
    private static List<Object> matrix(ComplexOperator a){List<Object> out=new ArrayList<>();for(int i=0;i<a.matrix().rows();i++){List<Object> row=new ArrayList<>();for(int k=0;k<a.matrix().columns();k++){RationalComplex z=a.matrix().get(i,k);row.add(Arrays.asList(z.real.toString(),z.imaginary.toString()));}out.add(row);}return out;}
    private static void domain(FiniteComplexSpectralTriple t,FiniteComplexRealStructure j){
        if(t==null||j==null)throw MathFailure.invalid("Actual typed finite triple and antiunitary required");
        int n=t.dirac().matrix().rows();if(n<1||n>8||t.generators().isEmpty()||t.generators().size()>8)throw MathFailure.invalid("Finite supplied carrier/generator cap");
        if(j.unitaryPart().matrix().rows()!=n)throw MathFailure.invalid("Triple and antiunitary dimensions differ");
        if(t.even()!=((j.koDimension()&1)==0))throw MathFailure.invalid("Grading parity must match supplied KO dimension");
    }
    private static Map<String,Object> inputs(FiniteComplexSpectralTriple t,FiniteComplexRealStructure j){
        List<Object> generators=new ArrayList<>();for(ComplexOperator a:t.generators())generators.add(matrix(a));
        return c().put("dimension",t.dirac().matrix().rows()).put("ko_dimension",j.koDimension()).put("D",matrix(t.dirac())).put("U",matrix(j.unitaryPart())).put("gamma",t.even()?matrix(t.grading()):null).put("generators",generators).map();
    }
    private static void residual(Map<String,Object> out,String name,ComplexOperator a){out.put(name,c().put("matrix",matrix(a)).put("zero",a.matrix().isZero()).map());}
    private static Map<String,String> checkedHypotheses(){return h().put("actual supplied finite matrix data",true).put("finite operator domain specified;no native physical promotion",true).map();}
    private static Map<String,Object> data(FiniteComplexSpectralTriple t,FiniteComplexRealStructure j,FiniteSpectralTripleCertificate p,ComplexOperator w){
        domain(t,j);if((p==null)!=(w==null))throw MathFailure.invalid("Typed parent and change of basis required together");
        if(p!=null){
            if(!p.valid()||p.depth>=8||w.matrix().rows()!=t.dirac().matrix().rows()||!w.unitary())throw MathFailure.invalid("Valid typed finite parent and matching unitary required");
            FiniteComplexSpectralTriple transformed=transformedTriple(p.triple,w);FiniteComplexRealStructure transformedJ=transformedJ(p.realStructure,w);
            if(!inputs(t,j).equals(inputs(transformed,transformedJ)))throw MathFailure.invalid("Transported raw data do not match actual typed parent and W");
        }
        int n=t.dirac().matrix().rows(),ko=j.koDimension();ComplexOperator d=t.dirac(),u=j.unitaryPart(),unit=identity(n);Map<String,Object> residuals=new LinkedHashMap<>();
        residual(residuals,"unitarity",minus(u.multiply(u.adjoint()),unit));
        residual(residuals,"J_square",minus(u.multiply(u.conjugate()),unit.scale(scalar(EPS[ko]))));
        residual(residuals,"D_self_adjoint",minus(d.adjoint(),d));
        residual(residuals,"J_D",minus(j.conjugateByJ(d),d.scale(scalar(EPS_D[ko]))));
        if(t.even()){
            ComplexOperator g=t.grading();residual(residuals,"gamma_square",minus(g.multiply(g),unit));residual(residuals,"gamma_self_adjoint",minus(g.adjoint(),g));residual(residuals,"gamma_D",g.multiply(d).add(d.multiply(g)));residual(residuals,"J_gamma",minus(j.conjugateByJ(g),g.scale(scalar(ko%4==0?1:-1))));
            int k=0;for(ComplexOperator a:t.generators())residual(residuals,"gamma_rep_"+(k++),g.commutator(a));
        }
        List<ComplexOperator> star=new ArrayList<>(t.generators());for(ComplexOperator a:t.generators())if(!star.contains(a.adjoint()))star.add(a.adjoint());
        for(int a=0;a<star.size();a++)for(int b=0;b<star.size();b++){
            ComplexOperator opposite=j.conjugateByJ(star.get(b).adjoint());residual(residuals,"order_zero_"+a+"_"+b,star.get(a).commutator(opposite));residual(residuals,"first_order_"+a+"_"+b,d.commutator(star.get(a)).commutator(opposite));
        }
        boolean zero=true;for(Object row:residuals.values())zero&=Boolean.TRUE.equals(((Map<?,?>)row).get("zero"));boolean core=j.verify(t);
        if(zero!=core)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Existing finite verifier disagrees with exact diagnostic residuals");
        if(p!=null&&core!=p.z("finite_relations_hold"))throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Unitary change failed to preserve exact finite relations");
        return c().put("schema","SuppliedFiniteRealTriple-v1").put("scope",SCOPE).put("inputs",inputs(t,j)).put("star_generator_count",star.size()).put("residuals",residuals).put("finite_relations_hold",core).put("finite_positive_verifier_implemented",true).put("native_positive_verifier_implemented",false).put("native_fermionic_module_derived",false).put("analytic_index_claimed",false).put("operator_domain","entire supplied finite Hilbert space C^n").put("transport_depth",p==null?0:p.depth+1).put("transport_kind",p==null?"NONE":"UNITARY_BASIS_COVARIANCE_ONLY_NOT_DESCENT_OR_INDEX").put("transport_parent_hash",p==null?null:p.resultHash()).put("transport_parent_payload",p==null?null:p.json()).put("basis_W",w==null?null:matrix(w)).map();
    }
    private static String status(Map<String,Object> c){return Boolean.TRUE.equals(c.get("finite_relations_hold"))?"SUPPLIED_FINITE_REAL_TRIPLE_VERIFIED":"SUPPLIED_FINITE_REAL_TRIPLE_RELATIONS_FAIL";}
    private static String input(Map<String,Object> c){return c.get("transport_parent_hash")==null?"SuppliedFiniteRealTriple-v1\n"+enc(c.get("inputs")):"SuppliedFiniteRealTripleTransport-v1\n"+c.get("transport_parent_hash")+"\n"+enc(c.get("basis_W"));}
    private static FiniteSpectralTripleCertificate create(FiniteComplexSpectralTriple t,FiniteComplexRealStructure j,FiniteSpectralTripleCertificate p,ComplexOperator w){
        Map<String,Object> c=data(t,j,p,w);String op=p==null?CERTIFY:TRANSPORT;FiniteSpectralTripleCertificate r=new FiniteSpectralTripleCertificate(op,DerivationProvenance.PREMISE_SUPPLIED,status(c),ASSUMPTIONS,Collections.emptyList(),c,checkedHypotheses(),t,j,p,w);
        return new FiniteSpectralTripleCertificate(op,r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),executionCertificate(r,input(c),REGION),r.hypotheses(),t,j,p,w);
    }
    public static FiniteSpectralTripleCertificate certify(FiniteComplexSpectralTriple triple,FiniteComplexRealStructure j){return create(triple,j,null,null);}
    private static FiniteComplexSpectralTriple transformedTriple(FiniteComplexSpectralTriple t,ComplexOperator w){List<ComplexOperator> a=new ArrayList<>();for(ComplexOperator g:t.generators())a.add(conjugate(w,g));return new FiniteComplexSpectralTriple(a,conjugate(w,t.dirac()),t.even()?conjugate(w,t.grading()):null);}
    private static FiniteComplexRealStructure transformedJ(FiniteComplexRealStructure j,ComplexOperator w){return new FiniteComplexRealStructure(w.multiply(j.unitaryPart()).multiply(transpose(w)),j.koDimension());}
    public static FiniteSpectralTripleCertificate transport(FiniteSpectralTripleCertificate source,ComplexOperator w){
        if(source==null||!source.valid()||w==null||w.matrix().rows()!=source.triple.dirac().matrix().rows()||!w.unitary())throw MathFailure.invalid("Actual valid finite certificate and matching unitary required");
        if(source.depth>=8)throw MathFailure.invalid("Finite certificate transport depth limit8");return create(transformedTriple(source.triple,w),transformedJ(source.realStructure,w),source,w);
    }
    @Override protected boolean check(){
        try{
            if(triple==null||realStructure==null||provenance()!=DerivationProvenance.PREMISE_SUPPLIED||!assumptions().equals(ASSUMPTIONS)||!sourceQuotes().isEmpty()||!hypotheses().equals(checkedHypotheses())||!operation().equals(parent==null?CERTIFY:TRANSPORT)||!executionValid())return false;
            Map<String,Object> expected=data(triple,realStructure,parent,basis),actual=new LinkedHashMap<>(certificate());actual.remove("execution");Map<?,?> e=(Map<?,?>)certificate().get("execution");
            return expected.equals(actual)&&status(expected).equals(status())&&input(expected).equals(e.get("input_canonical"))&&REGION.equals(e.get("region"));
        }catch(RuntimeException ex){return false;}
    }
}
