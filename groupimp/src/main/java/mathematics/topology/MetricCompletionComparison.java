package mathematics.topology;

import java.io.Serializable;
import java.util.*;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.S100Results.MetricResetResult;

/** AD-228: compare both metric candidates on an explicit supplied spatial leaf.
 * A supplied full-reset differential can compare kernel spaces, but is never a native physical reset.
 */
public final class MetricCompletionComparison {
    private MetricCompletionComparison() {}
    public static final String OP="NativeResetDifferential.metric-completion-comparison";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        private final Rational[][] g,u,leaf;
        public final ResetDifferentialCertificate reset;
        public Request(Rational[][] g,Rational[][] u,Rational[][] leaf,ResetDifferentialCertificate reset){
            if(g==null||u==null||leaf==null||g.length==0||g.length>8||u.length!=g.length||leaf.length!=g.length)throw new IllegalArgumentException("explicit compatible metric,tensor,injective spatial leaf required");
            int k=leaf[0].length;if(k<1||k>g.length)throw new IllegalArgumentException("leaf dimension1..n");
            for(int i=0;i<g.length;i++)if(g[i].length!=g.length||u[i].length!=g.length||leaf[i].length!=k)throw new IllegalArgumentException("matrix shape");
            if(!SymmetricTensorSelection.positiveDefinite(g)||!SymmetricTensorSelection.symmetric(u)||SymmetricTensorSelection.rank(leaf)!=k)throw new IllegalArgumentException("positive metric,symmetric tensor and injective leaf required");
            if(reset!=null&&(!reset.hasRegisteredProducer()||!Arrays.deepEquals(leaf,reset.input.spatialInclusion())))throw new IllegalArgumentException("actual reset parent with identical spatial inclusion required");
            this.g=SymmetricTensorSelection.copy(g);this.u=SymmetricTensorSelection.copy(u);this.leaf=SymmetricTensorSelection.copy(leaf);this.reset=reset;
        }
        public boolean isValid(){try{new Request(g,u,leaf,reset);return true;}catch(RuntimeException x){return false;}}
        public String canonical(){return "AD-228;g="+Arrays.deepToString(g)+";U="+Arrays.deepToString(u)+";leaf="+Arrays.deepToString(leaf)+";reset="+(reset==null?"ABSENT":reset.identity.outputHash);}
    }
    public static final class Result extends CertifiedResult {
        private static final long serialVersionUID=1L;private final Request request;
        private Result(Request request,Map<String,Object> c){super(OP,DerivationProvenance.SOURCE_CONDITIONAL,"BOTH_METRIC_COMPLETIONS_NOT_ADOPTED",Collections.singletonList("Explicit supplied metric,tensor,leaf;no complete native physical reset"),Arrays.asList("AD-228","Q99-3.7.1b"),immutableCertificate(c),h().put("both candidates computed",true).nc("complete native physical reset compatibility").map());this.request=request;}
        protected boolean check(){try{return request.isValid()&&executionValid()&&jsonWithoutCertificateField("execution").equals(new Result(request,data(request)).json());}catch(RuntimeException x){return false;}}
        public Result withCertificate(Map<String,Object> c){Map<String,Object> changed=new LinkedHashMap<>(c);changed.remove("execution");Result payload=new Result(request,changed);return new Result(request,CertifiedResult.executionCertificate(payload,request.canonical(),"SUPPLIED_SPATIAL_LEAF"));}
    }
    public static Result compute(Request request){if(request==null||!request.isValid())throw new IllegalArgumentException("valid supplied comparison request required");Result p=new Result(request,data(request));return new Result(request,CertifiedResult.executionCertificate(p,request.canonical(),"SUPPLIED_SPATIAL_LEAF"));}
    private static Map<String,Object> data(Request r){
        List<Object> rows=new ArrayList<>();Rational[][][] metrics=new Rational[2][][];
        for(int code=0;code<2;code++){
            MetricResetResult q=OccupancySelectionTheory.metricReset("AD228.metric-candidate",r.g,r.u,code);
            if(!q.valid())throw new IllegalArgumentException("invalid metric candidate");
            CertifiedResult.C c=CertifiedResult.c().put("completion",q.s("completion")).put("q_metric",q.i("q_metric")).put("ambient_dimension",r.g.length).put("metric_rank",r.g.length-q.i("q_metric")).put("choice_space",q.s("choice_space")).put("candidate_payload",q.json()).put("candidate_hash",q.resultHash()).put("adopted",false);
            if(q.has("h")){
                Rational[][] h=(Rational[][])q.certificate().get("h");metrics[code]=h;
                Rational[][] restricted=SymmetricTensorSelection.mul(SymmetricTensorSelection.mul(SymmetricTensorSelection.transpose(r.leaf),h),r.leaf);
                List<Rational[]> ker=SymmetricTensorSelection.kernel(h),spatial=SymmetricTensorSelection.kernel(restricted);
                c.put("metric",h).put("kernel_basis",ker).put("spatial_restricted_metric",restricted).put("spatial_rank",SymmetricTensorSelection.rank(restricted)).put("spatial_kernel_basis",spatial).put("spatial_nullity",spatial.size());
                if(r.reset!=null&&r.reset.differentialDefined){List<Rational[]> other=Arrays.asList(r.reset.spatialKernel());List<Rational[]> joined=new ArrayList<>(spatial);joined.addAll(other);boolean same=spatial.size()==other.size()&&(joined.isEmpty()||SymmetricTensorSelection.rank(joined.toArray(new Rational[0][]))==spatial.size());c.put("supplied_reset_spatial_kernel_equal",same);}
                else c.put("supplied_reset_spatial_kernel_equal",null);
            }else c.put("metric_field_status","ALGEBRAIC_METRIC_NOT_EXPORTED_BY_THIS_RATIONAL_COMPARISON;symbolic q_metric retained").put("supplied_reset_spatial_kernel_equal",null);
            c.put("native_complete_reset_compatibility","NOT_COMPUTABLE_NATIVE_COMPLETE_RESET_ABSENT");rows.add(c.map());
        }
        return CertifiedResult.c().put("author_decision","AD-228").put("g",r.g).put("U",r.u).put("spatial_inclusion",r.leaf).put("candidates",rows).put("metrics_equal_on_this_supplied_input",metrics[0]==null||metrics[1]==null?null:Arrays.deepEquals(metrics[0],metrics[1])).put("general_equivalence_theorem",false).put("neither_adopted",true).put("geometric_projector_is_complete_reset",false).put("native_event_rank",null).put("native_complete_reset_compatibility","NOT_COMPUTABLE_NATIVE_COMPLETE_RESET_ABSENT").put("kernel_comparison_scope","Exact supplied differential kernel equality only;not nonlinear/full-state/physical reset compatibility").put("reset_parent_operation",r.reset==null?null:r.reset.identity.operationId).put("reset_parent_run",r.reset==null?null:r.reset.identity.runId).put("reset_parent_hash",r.reset==null?null:r.reset.identity.outputHash).put("reset_jacobian",r.reset==null?null:r.reset.input.jacobian()).put("reset_spatial_inclusion",r.reset==null?null:r.reset.input.spatialInclusion()).put("reset_parent_scope",r.reset==null?"ABSENT":"EXTERNAL_COMPARATOR_DIFFERENTIAL_NOT_NATIVE_PHYSICAL_RESET").map();
    }
}
