package mathematics.topology;

import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;
import static mathematics.linear.SymmetricTensorSelection.*;

/** Exact composite-kernel theorem on two actual linear comparator parents and a checked post-leaf map.
 * Neither the request nor the evaluator has a target rank, H1, or q_source argument.
 */
public final class CompositeSpatialRankCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OP="NativeResetDifferential.composite-spatial-rank";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final ResetDifferentialCertificate first,second;private final Rational[][] postLeafMap;
        public Request(ResetDifferentialCertificate first,ResetDifferentialCertificate second,Rational[][] postLeafMap){
            if(first==null||second==null||!first.hasRegisteredProducer()||!second.hasRegisteredProducer()||first.input.kind!=ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||second.input.kind!=ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||!first.input.region.equals(second.input.region))throw new IllegalArgumentException("actual registered linear reset parents in same region required");
            ObservableIdentifiabilityCertificate.matrix(postLeafMap);
            Rational[][] j=first.input.jacobian(),i=first.input.spatialInclusion(),next=second.input.spatialInclusion();
            if(j.length!=next.length||next[0].length!=postLeafMap.length||postLeafMap[0].length!=i[0].length||!Arrays.deepEquals(mul(j,i),mul(next,postLeafMap)))throw new IllegalArgumentException("actual post-spatial-leaf compatibility J0 I0 = I1 L required");
            this.first=first;this.second=second;this.postLeafMap=copy(postLeafMap);
        }
        public Rational[][] postLeafMap(){return copy(postLeafMap);}
        public boolean isValid(){try{new Request(first,second,postLeafMap);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return first.identity.operationId+";"+first.identity.runId+";"+first.identity.outputHash+";"+first.input.canonical()+";"+second.identity.operationId+";"+second.identity.runId+";"+second.identity.outputHash+";"+second.input.canonical()+";postLeafMap="+Arrays.deepToString(postLeafMap);}
    }
    private final Request request;
    private CompositeSpatialRankCertificate(Request r,Map<String,Object> d){super(OP,DerivationProvenance.EXTERNAL_COMPARATOR,"COMPOSITE_KERNEL_EXACT_SEQUENCE",Arrays.asList("Two declared linear maps; explicit injective leaves and exact leaf compatibility","Not native resets; not a physical event history"),Collections.singletonList("0 -> ker L -> ker(KL) -> ker K intersect im L -> 0"),immutableCertificate(d),h().put("post leaf compatibility checked",true).nc("native physical spatial identification").map());request=r;}
    public static CompositeSpatialRankCertificate compute(Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("compatible actual reset parents required");CompositeSpatialRankCertificate p=new CompositeSpatialRankCertificate(r,data(r));return new CompositeSpatialRankCertificate(r,executionCertificate(p,r.canonical(),r.first.input.region));}
    protected boolean check(){try{Map<?,?> e=(Map<?,?>)certificate().get("execution");return request.isValid()&&executionValid()&&request.canonical().equals(e.get("input_canonical"))&&request.first.input.region.equals(e.get("region"))&&jsonWithoutCertificateField("execution").equals(new CompositeSpatialRankCertificate(request,data(request)).json());}catch(RuntimeException e){return false;}}
    public CompositeSpatialRankCertificate withCertificate(Map<String,Object> c){Map<String,Object>d=new LinkedHashMap<>(c);d.remove("execution");CompositeSpatialRankCertificate p=new CompositeSpatialRankCertificate(request,d);return new CompositeSpatialRankCertificate(request,executionCertificate(p,request.canonical(),request.first.input.region));}
    private static Map<String,Object> data(Request r){Rational[][] l=r.postLeafMap,k=mul(r.second.input.jacobian(),r.second.input.spatialInclusion()),kl=mul(k,l);List<Rational[]> imageIntersection=new ArrayList<>();
        for(Rational[] v:kernel(kl)){Rational[] w=apply(l,v);List<Rational[]> extended=new ArrayList<>(imageIntersection);extended.add(w);if(rank(extended)>imageIntersection.size())imageIntersection.add(w);}
        int ql=l[0].length-rank(l),qk=k[0].length-rank(k),qn=l[0].length-rank(kl),meet=imageIntersection.size();
        if(qn!=ql+meet)throw new IllegalStateException("exact sequence identity failed");
        return c().put("field","Q").put("region",r.first.input.region).put("first_operation",r.first.identity.operationId).put("first_run",r.first.identity.runId).put("first_hash",r.first.identity.outputHash).put("first_input",r.first.input.canonical()).put("second_operation",r.second.identity.operationId).put("second_run",r.second.identity.runId).put("second_hash",r.second.identity.outputHash).put("second_input",r.second.input.canonical()).put("J0",r.first.input.jacobian()).put("I0",r.first.input.spatialInclusion()).put("J1",r.second.input.jacobian()).put("I1",r.second.input.spatialInclusion()).put("L",l).put("K",k).put("KL",kl).put("intersection_basis",imageIntersection).put("intersection_dimension",meet).put("q_first",ql).put("q_second",qk).put("q_eff",ql+qk).put("q_net",qn).put("additive",qn==ql+qk).put("kerK_contained_in_imL",meet==qk).put("q_fullJac_first",r.first.fullNullity).put("q_fullJac_second",r.second.fullNullity).put("q_fibre_net",qn).put("q_event_native",null).put("geometric_delta_D",null).put("elementary_event_count",null).put("declared_map_count",2).put("native_physical_admission",false).put("H1_used",false).put("proof","L maps ker(KL) onto ker K intersect im L with kernel ker L. Exactness gives the nullity formula; injection of I1 proves ker(J0 I0)=ker L. Constant-rank linear fibres have q_net dimension, not a native dimension-loss identification.").map();}
}
