package mathematics.topology;

import java.util.*;

/** Exact linear intertwiners of addressed fixed native tuples; never a chosen transport.
 * K-rational witnesses and geometric statements over Kbar are separately labelled. */
public final class IntertwinerFamilyResult extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OPERATION="LocalCarrierAtlas.p7-intertwiner-family";
    public IntertwinerFamilyResult(DerivationProvenance p,String status,List<String> assumptions,List<String> quotes,Map<String,Object> cert,Map<String,String> hypotheses){
        super(OPERATION,p,status,assumptions,quotes,immutableCertificate(cert),hypotheses);
    }
    @Override protected boolean check(){
        try{
            if(!operation().equals(OPERATION)||!executionValid()||!s("request_canonical").equals(((Map<?,?>)certificate().get("execution")).get("input_canonical")))return false;
            if(!s("assertion_id").equals("T8337.INTERTWINER."+sha256(s("request_canonical")))||!s("falsifier_id").equals("S101.INTERTWINER.REHASHED-TUPLE-BASIS-WITNESS")||!status().equals("INTERTWINER_FAMILY["+s("exact_status")+"]"))return false;
            P7IntertwinerRequest.Matching mode=P7IntertwinerRequest.Matching.valueOf(s("matching"));
            if(provenance()!=(mode==P7IntertwinerRequest.Matching.DECLARED_BIJECTION?DerivationProvenance.DECLARED:DerivationProvenance.NATIVE))return false;
            if(z("native_transporter_chosen")||z("physical_connection_derived")||z("arbitrary_external_matrices_accepted")||i("matrix_dimension")!=5||i("probe_cap")!=10000||i("scalar_bit_cap")!=4096||i("compositum_degree_cap")!=128)return false;
            for(String k:Arrays.asList("source_address","target_address")){List<?> a=list(k);if(a.size()!=2||!(a.get(0) instanceof Integer)||!(a.get(1) instanceof Integer)||(Integer)a.get(0)<0||(Integer)a.get(1)<0)return false;}
            if(mode==P7IntertwinerRequest.Matching.NATIVE_SELF&&!list("source_address").equals(list("target_address")))return false;
            if(i("source_generator_count")<0||i("target_generator_count")<0)return false;
            if(!z("linear_space_complete"))return !has("parameterized_plane_graph")&&!has("relative_graph_geometry")&&i("hom_dimension")==-1&&list("hom_basis").isEmpty()&&s("invertible_status").equals("NOT_COMPUTED")&&(mode==P7IntertwinerRequest.Matching.NOT_SUPPLIED?s("exact_status").equals("GENERATOR_CORRESPONDENCE_NOT_SUPPLIED"):Arrays.asList("RESOURCE_LIMIT_PRIMITIVE_FIELD_DEGREE","RESOURCE_LIMIT_COMPOSITUM_DEGREE","RESOURCE_LIMIT_SCALAR_BITS").contains(s("exact_status")));
            if(mode==P7IntertwinerRequest.Matching.NOT_SUPPLIED||i("source_generator_count")!=i("target_generator_count"))return false;
            int d=i("hom_dimension");if(d<0||d>25||list("hom_basis").size()!=d||i("equation_rank")!=25-d||list("source_generators").size()!=list("target_generators").size())return false;
            if(!s("linear_classification").equals(d==0?"ZERO_SPACE":d==1?"UNIQUE_UP_TO_SCALAR":"MODULI"))return false;
            if(!s("graph_assertion_id").equals("T8327.PARAMETERIZED-GRAPH."+sha256(s("request_canonical")))||!s("graph_falsifier_id").equals("S101.GRAPH-PQ.PARAMETERS-OPENS-FRONTIER")||!s("exact_status_scope").equals("Linear Hom and invertibility classification only;relative graph expansion has its own completion status")||!graphValid(certificate().get("parameterized_plane_graph"),d,list("field_generators_squared").size()))return false;
            String inv=s("invertible_status"),reason=s("invertibility_reason");
            if(!Arrays.asList("YES","NO","RESOURCE_LIMIT").contains(inv)||i("candidates_tested")<0||i("candidates_tested")>10000||i("grid_points_tested")<0||i("grid_points_tested")>i("candidates_tested"))return false;
            if(inv.equals("YES")&&(certificate().get("invertible_witness")==null||certificate().get("invertible_determinant")==null))return false;
            if(inv.equals("YES")?!TransporterComparisonResult.graphGeometry(certificate().get("relative_graph_geometry"),d,true):!emptyOrLimitedGraph(certificate().get("relative_graph_geometry"),inv,reason,certificate().get("frontier")))return false;
            if(!inv.equals("YES")&&certificate().get("invertible_witness")!=null)return false;
            if(inv.equals("NO")&&!Arrays.asList("ZERO_SPACE","SINGULAR_LINE","FULL_CARTESIAN_GRID").contains(reason))return false;
            if(inv.equals("NO")&&reason.equals("ZERO_SPACE")&&d!=0||inv.equals("NO")&&reason.equals("SINGULAR_LINE")&&d!=1)return false;
            if(inv.equals("NO")&&reason.equals("FULL_CARTESIAN_GRID")&&!java.math.BigInteger.valueOf(6).pow(d).equals(java.math.BigInteger.valueOf(i("grid_points_tested"))))return false;
            if(inv.equals("RESOURCE_LIMIT")&&(!s("exact_status").equals("RESOURCE_LIMIT_INVERTIBILITY")||certificate().get("frontier")==null))return false;
            String sk=s("nonzero_singular_over_K"),sg=s("nonzero_singular_over_Kbar");if(!Arrays.asList("YES","NO","UNKNOWN").contains(sk)||!Arrays.asList("YES","NO").contains(sg))return false;
            if(sk.equals("YES")&&certificate().get("nonzero_singular_witness")==null||sk.equals("NO")&&d>1)return false;
            if(d==0&&!sg.equals("NO")||d>1&&!sg.equals("YES"))return false;
            return s("exact_status").equals(inv.equals("RESOURCE_LIMIT")?"RESOURCE_LIMIT_INVERTIBILITY":"CLASSIFIED");
        }catch(RuntimeException bad){return false;}
    }
    private static boolean emptyOrLimitedGraph(Object raw,String inv,String reason,Object frontier){if(!(raw instanceof Map))return false;Map<?,?> g=(Map<?,?>)raw;return (inv.equals("NO")?"EMPTY_NO_UNIT_INTERTWINER":"RESOURCE_LIMIT_UNIT_LOCUS_NOT_CLASSIFIED").equals(g.get("status"))&&Collections.emptyList().equals(g.get("components"))&&reason.equals(g.get("invertibility_reason"))&&Objects.equals(frontier,g.get("frontier"))&&Boolean.FALSE.equals(g.get("native_physical_connection_derived"));}
    static boolean graphValid(Object raw,int d,int radicals){try{
        if(d<0||d>25||radicals<0||radicals>6||!(raw instanceof Map))return false;Map<?,?> g=(Map<?,?>)raw;
        if(!Integer.valueOf(d).equals(g.get("parameter_count"))||!Integer.valueOf(5).equals(g.get("ambient_dimension"))||!Integer.valueOf(4096).equals(g.get("scalar_bit_cap")))return false;
        List<String> names=new ArrayList<>();for(String prefix:Arrays.asList("p","q"))for(int i=0;i<5;i++)for(int j=i+1;j<5;j++)names.add(prefix+i+j);for(int a=0;a<d;a++)names.add("t"+a);
        if(!names.equals(g.get("variables"))||!Arrays.asList("p != 0","q != 0","det(sum_a t_a*C_a) != 0").equals(g.get("open_conditions")))return false;
        if(!Integer.valueOf(1<<(radicals+1)).equals(g.get("coefficient_field_degree_over_Q")))return false;
        if(!"Conjoin both addressed native source/target cycle-invariance ideals in the displayed common field".equals(g.get("native_base_ideal_source")))return false;
        for(String flag:Arrays.asList("relative_equations_only","native_base_ideals_required"))if(!Boolean.TRUE.equals(g.get(flag)))return false;
        for(String flag:Arrays.asList("parameters_projectivized","saturation_computed","variety_decomposition_computed"))if(!Boolean.FALSE.equals(g.get(flag)))return false;
        if(!"independent p then q in lexicographic Lambda^2 pairs,then affine t_a multiplying displayed hom_basis;no p=q identification".equals(g.get("variable_convention"))||!"((Lambda^2(sum_a t_a*C_a))p)_i*q_j-((Lambda^2(sum_a t_a*C_a))p)_j*q_i".equals(g.get("equation")))return false;
        if(!(g.get("closed_equations_complete") instanceof Boolean)||((List<?>)g.get("plucker_ideal_generators")).size()!=10||!factoredValid(g.get("factored_generators"),d,radicals))return false;
        boolean complete=Boolean.TRUE.equals(g.get("closed_equations_complete"));
        if(!(complete?"EXACT_GRAPH_COEFFICIENTS_EXPANDED_NOT_SOLVED":"RESOURCE_LIMIT_NOT_OBSTRUCTION").equals(g.get("status"))||(g.get("frontier")==null)!=complete)return false;
        if(!complete){if(!(g.get("frontier") instanceof Map))return false;Map<?,?> f=(Map<?,?>)g.get("frontier");if(!(f.get("reason") instanceof String)||((String)f.get("reason")).isEmpty()||!Arrays.asList("INPUT_BASIS","DIAGONAL_EXTERIOR_SQUARE","POLARIZED_EXTERIOR_SQUARE","GRAPH_ACCUMULATION").contains(f.get("stage")))return false;List<?> ab=(List<?>)f.get("next_parameter_pair");if(ab.size()!=2||!(ab.get(0) instanceof Integer)||!(ab.get(1) instanceof Integer)||(Integer)ab.get(0)<0||(Integer)ab.get(1)<(Integer)ab.get(0)||(Integer)ab.get(1)>=Math.max(1,d))return false;for(String key:Arrays.asList("row_index","column","coefficient_side"))if(!(f.get(key) instanceof Integer))return false;int row=(Integer)f.get("row_index"),col=(Integer)f.get("column"),side=(Integer)f.get("coefficient_side");if("GRAPH_ACCUMULATION".equals(f.get("stage"))?(row<0||row>=45||col<0||col>=10||side<0||side>1):(row!=-1||col!=-1||side!=-1))return false;}
        if(!((List<?>)g.get(complete?"partial_polynomial_accumulators":"parameterized_graph_ideal_generators")).isEmpty())return false;
        int cap=(Integer)g.get("term_cap"),active=(Integer)g.get("active_graph_terms"),done=(Integer)g.get("parameter_pairs_completed");if(cap<1||cap>4096||active<0||active>cap||done<0||done>d*(d+1)/2||complete&&done!=d*(d+1)/2)return false;
        Set<List<?>> pairs=new HashSet<>();int terms=0;
        for(Object value:(List<?>)g.get(complete?"parameterized_graph_ideal_generators":"partial_polynomial_accumulators")){Map<?,?> row=(Map<?,?>)value;List<?> pair=(List<?>)row.get("row_pair");if(pair.size()!=2||!(pair.get(0) instanceof Integer)||!(pair.get(1) instanceof Integer)||(Integer)pair.get(0)<0||(Integer)pair.get(0)>=(Integer)pair.get(1)||(Integer)pair.get(1)>=10||!pairs.add(pair))return false;
            List<?> polynomial=(List<?>)row.get("terms");if(polynomial.isEmpty())return false;Set<List<?>> seen=new HashSet<>();for(Object item:polynomial){List<?> term=(List<?>)item,ex=(List<?>)term.get(0);if(term.size()!=2||ex.size()!=20+d||!seen.add(ex)||!graphScalar(term.get(1),1<<radicals))return false;int p=0,q=0,t=0;for(int k=0;k<ex.size();k++){if(!(ex.get(k) instanceof Integer)||(Integer)ex.get(k)<0||(Integer)ex.get(k)>(k<20?1:2))return false;int e=(Integer)ex.get(k);if(k<10)p+=e;else if(k<20)q+=e;else t+=e;}if(p!=1||q!=1||t!=2)return false;terms++;}
        }return terms==active;
    }catch(RuntimeException malformed){return false;}}
    private static boolean factoredValid(Object raw,int d,int radicals){
        if(!(raw instanceof Map))return false;Map<?,?> f=(Map<?,?>)raw;if(!"MINOR2_PROJECTIVE_GRAPH_V1".equals(f.get("encoding"))||!Integer.valueOf(5).equals(f.get("matrix_dimension"))||!Integer.valueOf(d).equals(f.get("parameter_count"))||!Boolean.FALSE.equals(f.get("expanded_coefficients_required"))||!(f.get("complete") instanceof Boolean))return false;
        if(!"X_ij=sum displayed coefficients*t_a; W_(ij,uv)=X_iu*X_jv-X_iv*X_ju; graph_(k,l)=sum_v W_kv*p_v*q_l-W_lv*p_v*q_k".equals(f.get("definition")))return false;
        List<List<Integer>> pairs=new ArrayList<>();for(int i=0;i<10;i++)for(int j=i+1;j<10;j++)pairs.add(Arrays.asList(i,j));if(!pairs.equals(f.get("graph_row_pairs")))return false;if(Boolean.TRUE.equals(f.get("complete"))?f.get("frontier")!=null:!(f.get("frontier") instanceof Map))return false;
        Set<String> cells=new HashSet<>();for(Object obj:(List<?>)f.get("affine_matrix_entries")){List<?> e=(List<?>)obj;if(e.size()!=3||!(e.get(0) instanceof Integer)||!(e.get(1) instanceof Integer))return false;int i=(Integer)e.get(0),j=(Integer)e.get(1);if(i<0||i>=5||j<0||j>=5||!cells.add(i+":"+j))return false;Set<Integer> ps=new HashSet<>();for(Object t:(List<?>)e.get(2)){List<?> term=(List<?>)t;if(term.size()!=2||!(term.get(0) instanceof Integer))return false;int a=(Integer)term.get(0);if(a<0||a>=d||!ps.add(a)||!graphScalar(term.get(1),1<<radicals))return false;}}
        return true;
    }
    private static boolean graphScalar(Object raw,int masks){
        List<?> scalar=(List<?>)raw;if(scalar.size()!=masks)return false;boolean nonzero=false;
        for(Object item:scalar){List<?> pair=(List<?>)item;if(pair.size()!=2)return false;for(Object value:pair){if("0".equals(value))continue;if("1".equals(value)||"-1".equals(value)){nonzero=true;continue;}if(!(value instanceof String)||!((String)value).matches("-?[0-9]+(/[0-9]+)?"))return false;String[] parts=((String)value).split("/");java.math.BigInteger n=new java.math.BigInteger(parts[0]),den=parts.length==1?java.math.BigInteger.ONE:new java.math.BigInteger(parts[1]);if(den.signum()<=0||n.abs().bitLength()>4096||den.bitLength()>4096)return false;nonzero|=n.signum()!=0;}}
        return nonzero;
    }
}
