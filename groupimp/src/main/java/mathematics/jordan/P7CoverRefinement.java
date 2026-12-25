package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.topology.*;
import mathematics.topology.S100Results.InvariantPlaneVariety;
import static mathematics.topology.CertifiedResult.c;

/** AD-227: exact common refinements by nonempty copies of every chart of the full fixed atlas.
 * The construction is the strict pullback of the ENTIRE native groupoid, including shared overlaps:
 * objects (x,i), Hom((x,i),(y,j))=Hom_G(x,y), with the original composition and matrices.
 * Projection is fully faithful and essentially surjective. Identity arrows between copies identify
 * their subspaces, so descent objects are equivalent, not just their numerical holonomy counts.
 * No arbitrary geometric cover, component deletion or new transition map is accepted as a refinement.
 */
public final class P7CoverRefinement {
    private P7CoverRefinement() {}
    public static final String OP="LocalCarrierAtlas.p7-cover-refinement";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        private final LocalCarrierAtlas atlas;
        private final int[] left,right;
        public Request(LocalCarrierAtlas a,int[] left,int[] right) {
            if(a==null||!a.isValid()||!a.full())throw new IllegalArgumentException("AD-227 requires the complete atlas, not a diagnostic sub-atlas");
            atlas=new LocalCarrierAtlas(a.id,a.complexes,a.totalComplexes,a.provenance);
            if((left==null)!=(right==null))throw new IllegalArgumentException("both covers or explicit unspecified-cover case required");
            this.left=left==null?null:left.clone();this.right=right==null?null:right.clone();
            if(left!=null){if(left.length!=a.totalComplexes||right.length!=a.totalComplexes)throw new IllegalArgumentException("one multiplicity per original complex required");
                for(int i=0;i<left.length;i++)if(left[i]<1||right[i]<1||left[i]>4||right[i]>4)throw new IllegalArgumentException("nonempty1..4 copies per chart;zero would drop a component");}
        }
        public LocalCarrierAtlas atlas(){return new LocalCarrierAtlas(atlas.id,atlas.complexes,atlas.totalComplexes,atlas.provenance);}
        public int[] left(){return left==null?null:left.clone();}public int[] right(){return right==null?null:right.clone();}
        public boolean specified(){return left!=null;}
        public boolean isValid(){try{new Request(atlas,left,right);return true;}catch(RuntimeException x){return false;}}
        public String canonical(){return "AD-227;FULL_NATIVE_STRICT_GROUPoid_PULLBACK;"+atlas.id+";"+Arrays.toString(atlas.complexes)+";left="+Arrays.toString(left)+";right="+Arrays.toString(right);}
    }
    public static final class Result extends CertifiedResult {
        private static final long serialVersionUID=1L;
        private final Request request;private final InvariantPlaneVariety parent;
        private Result(Request r,InvariantPlaneVariety p,Map<String,Object> c,String status){super(OP,DerivationProvenance.DERIVED,status,Collections.singletonList("Only full-cover nonempty chart-copy pullbacks;not all geometric refinements"),Collections.singletonList("AD-227 author instruction24Dec2026"),immutableCertificate(c),h().put("full native cover retained",true).map());request=r;parent=p;}
        protected boolean check(){try{return request.isValid()&&parent.valid()&&parent.executionValid()&&executionValid()&&certificate().get("parent_hash").equals(parent.resultHash())&&jsonWithoutCertificateField("execution").equals(new Result(request,parent,data(request,parent),statusFor(request,parent)).json());}catch(RuntimeException e){return false;}}
        public Result withCertificate(Map<String,Object> c){Map<String,Object> changed=new LinkedHashMap<>(c);changed.remove("execution");Result payload=new Result(request,parent,changed,status());return new Result(request,parent,CertifiedResult.executionCertificate(payload,request.canonical(),request.atlas().id),status());}
    }
    public static Result compute(Request r,InvariantPlaneVariety parent){
        if(r==null||!r.isValid()||parent==null||!parent.valid()||!parent.executionValid()||!"LocalCarrierAtlas.p7-matrix-presentation".equals(parent.operation())||!r.atlas().id.equals(parent.s("atlas")))throw new IllegalArgumentException("actual full-atlas matrix presentation required");
        Map<String,Object> c=data(r,parent);Result payload=new Result(r,parent,c,statusFor(r,parent));
        return new Result(r,parent,CertifiedResult.executionCertificate(payload,r.canonical(),r.atlas().id),payload.status());
    }
    private static String statusFor(Request r,InvariantPlaneVariety p){if(!r.specified())return "COVER_UNDERDETERMINED";return Boolean.TRUE.equals(data(r,p).get("obstruction_persists"))?"SCOPED_P7_OBSTRUCTION_PERSISTS":"COVER_UNDERDETERMINED";}
    private static Map<String,Object> data(Request r,InvariantPlaneVariety p){
        Set<String> components=new TreeSet<>();Set<Integer> complexes=new TreeSet<>();List<Object> local=new ArrayList<>(),charts=new ArrayList<>();String witness=null;int occurrences=0,refinedOccurrences=0;
        int[] left=r.left(),right=r.right();
        for(Map<String,Object> row:p.<Map<String,Object>>list("components")){
            String id=String.valueOf(row.get("component"));int ci=((Number)row.get("complex_index")).intValue();
            if(!components.add(id)||ci<0||ci>=r.atlas().totalComplexes)throw new IllegalArgumentException("duplicate or foreign component");complexes.add(ci);
            if(!Boolean.TRUE.equals(row.get("semisimple_certificate_pass")))throw new IllegalArgumentException("exact native matrix-unit certificate missing");
            Set<Integer> ranks=new TreeSet<>();ranks.add(0);List<?> blocks=(List<?>)row.get("central_blocks");int dimension=0;
            for(Object raw:blocks){Map<?,?> b=(Map<?,?>)raw;int n=((Number)b.get("n")).intValue(),m=((Number)b.get("m")).intValue();if(n<1||m<1||!Boolean.TRUE.equals(b.get("matrix_units_checked")))throw new IllegalArgumentException("uncertified block");dimension+=n*m;
                Set<Integer> next=new TreeSet<>();for(int a:ranks)for(int k=0;k<=m;k++)next.add(a+n*k);ranks=next;}
            if(dimension!=5||!new ArrayList<>(ranks).equals(row.get("invariant_submodule_ranks")))throw new IllegalArgumentException("native rank-set mismatch");
            boolean empty=!ranks.contains(2);if(empty&&witness==null)witness=id;
            int nvertices=((List<?>)row.get("vertex_indices")).size(),copies=r.specified()?left[ci]*right[ci]:0;occurrences+=nvertices;refinedOccurrences+=nvertices*copies;
            local.add(c().put("component",id).put("original_invariant_ranks",new ArrayList<>(ranks)).put("refined_invariant_ranks",r.specified()?new ArrayList<>(ranks):null).put("empty_original_inv2",empty).put("empty_refined_inv2",r.specified()?empty:null).put("copies",copies).put("native_cycle_count",((List<?>)row.get("cycle_holonomies")).size()).map());
        }
        if(complexes.size()!=r.atlas().totalComplexes)throw new IllegalArgumentException("full native component inventory required");
        if(r.specified())for(int ci=0;ci<left.length;ci++)for(int i=0;i<left[ci];i++)for(int j=0;j<right[ci];j++)charts.add(c().put("complex",ci).put("left_copy",i).put("right_copy",j).put("projection_left",Arrays.asList(ci,i)).put("projection_right",Arrays.asList(ci,j)).map());
        return c().put("author_decision","AD-227").put("atlas",r.atlas().id).put("request_canonical",r.canonical()).put("parent_operation",p.operation()).put("parent_hash",p.resultHash()).put("parent_payload",p.json()).put("components",local).put("original_complexes",complexes.size()).put("original_components",components.size()).put("original_occurrences",occurrences).put("refined_occurrences",refinedOccurrences).put("common_refinement_charts",charts)
            .put("left_multiplicities",left).put("right_multiplicities",right).put("all_components_retained",true).put("refinement_established",r.specified()).put("represented_object_preserved",r.specified()).put("native_transitions_preserved",r.specified()).put("all_overlap_compatibilities_preserved",r.specified()).put("projection_fully_faithful",r.specified()).put("projection_essentially_surjective",r.specified())
            .put("arrow_definition","Hom((x,i,j),(y,k,l))=Hom_G(x,y);all native composition,overlap identifications and matrices pulled back unchanged").put("copy_bridge_matrix","identity5;the native identity arrow;no new transporter choice").put("descent_equivalence_proof","Pull back every native section;conversely identity arrows between copies force identical planes on every copy,so a section descends uniquely to the original object. Both projections of the nonempty product cover are fully faithful and essentially surjective.")
            .put("local_empty_witness",witness).put("original_global_Q_exists",witness==null?null:false).put("refined_global_Q_exists",r.specified()&&witness!=null?false:null).put("obstruction_persists",r.specified()&&witness!=null).put("obstruction_reason","A global rank2 section must restrict to every local invariant2 locus;the actual witness has no admissible rank2 submodule by certified native matrix units. Not inferred from nonidentity holonomy.")
            .put("obstruction_removed",false).put("positive_Q_A3_admitted",false).put("native_physical_admission",false).put("arbitrary_geometric_refinements_solved",false).put("unspecified_cover_status",r.specified()?"NOT_APPLICABLE":"COVER_UNDERDETERMINED").map();
    }
}
