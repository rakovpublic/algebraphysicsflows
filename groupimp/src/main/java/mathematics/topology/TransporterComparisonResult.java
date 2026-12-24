package mathematics.topology;

import java.util.*;

/** Typed comparison of differently typed candidate maps/forms/families, never an automatic winner or fallback. */
public final class TransporterComparisonResult extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String UNIT_SCHEME="{(X,P): X in End_A(V)^units, P in Inv_2(A), X(P)=P}; projective P and det(X)!=0";
    public TransporterComparisonResult(String op,DerivationProvenance p,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses){super(op,p,status,assumptions,quotes,certificate,hypotheses);}
    @Override protected boolean check(){
        if(!has("candidates"))return false;
        for(String key:new String[]{"winner_selected","fallback_used","native_physical_connection_derived"})if(!has(key)||z(key))return false;
        if(!(certificate().get("invariant_plane_graphs") instanceof Map))return false;Map<?,?> graphs=(Map<?,?>)certificate().get("invariant_plane_graphs");Set<String> used=new HashSet<>();
        Set<String> names=new HashSet<>();for(Object o:list("candidates")){
            if(!(o instanceof Map))return false;Map<?,?> m=(Map<?,?>)o;
            for(String k:new String[]{"name","domain","codomain","map_kind","status","provenance"})if(!m.containsKey(k)||m.get(k)==null)return false;
            if(!names.add(String.valueOf(m.get("name"))))return false;
            if("FOLD".equals(m.get("name"))&&!foldRowsConsistent(m.get("rows")))return false;
            if("INTERTWINER".equals(m.get("name"))&&!familyExpansionsConsistent(m.get("self_intertwiner_spaces")))return false;
            if(("FOLD".equals(m.get("name"))||"POLAR".equals(m.get("name")))&&!graphReferences(m,graphs,used))return false;
        }return used.equals(graphs.keySet())&&names.equals(new HashSet<>(Arrays.asList("FOLD","POLAR","SIGMA","PAIRING","INTERTWINER")));
    }
    /** Structural consistency only; independent coefficient reconstruction remains mandatory. */
    private static boolean familyExpansionsConsistent(Object spaces){
        if(!(spaces instanceof List))return false;
        for(Object item:(List<?>)spaces){
            if(!(item instanceof Map))return false;Map<?,?> row=(Map<?,?>)item;
            if(!(row.get("dimension") instanceof Number)||!(row.get("basis") instanceof List)||!(row.get("native_base_cycle_matrices") instanceof List)||!(row.get("parameterized_ideal") instanceof Map))return false;
            int d=((Number)row.get("dimension")).intValue();if(!unitGeometry(row.get("unit_incidence_geometry"),d)||!graphGeometry(row.get("relative_graph_geometry"),d,true))return false;if(!(row.get("field_generators_squared") instanceof List)||!IntertwinerFamilyResult.graphValid(row.get("parameterized_plane_graph"),d,((List<?>)row.get("field_generators_squared")).size()))return false;Map<?,?> p=(Map<?,?>)row.get("parameterized_ideal");
            if(d<0||((List<?>)row.get("basis")).size()!=d||!(p.get("parameter_count") instanceof Number)||((Number)p.get("parameter_count")).intValue()!=d)return false;
            if(!(p.get("variables") instanceof List)||((List<?>)p.get("variables")).size()!=10+d||!(p.get("plucker_ideal_generators") instanceof List)||((List<?>)p.get("plucker_ideal_generators")).size()!=5)return false;
            if(!Boolean.FALSE.equals(p.get("saturation_computed"))||!Boolean.FALSE.equals(p.get("variety_decomposition_computed"))||!Boolean.TRUE.equals(p.get("relative_equations_only"))||!Boolean.TRUE.equals(p.get("native_base_ideal_required")))return false;
            if(!(p.get("active_invariance_terms") instanceof Number)||!(p.get("term_cap") instanceof Number))return false;
            int count=((Number)p.get("active_invariance_terms")).intValue(),cap=((Number)p.get("term_cap")).intValue();if(cap<1||cap>4096||count<0||count>cap)return false;
            if(!(p.get("parameterized_invariance_ideal_generators") instanceof List)||!(p.get("partial_polynomial_accumulators") instanceof List))return false;
            boolean complete=Boolean.TRUE.equals(p.get("closed_equations_complete"));
            if(complete){if(!"EXACT_COEFFICIENTS_EXPANDED_NOT_SOLVED".equals(p.get("status"))||p.get("frontier")!=null||!((List<?>)p.get("partial_polynomial_accumulators")).isEmpty())return false;}
            else if(!Boolean.FALSE.equals(p.get("closed_equations_complete"))||!"RESOURCE_LIMIT_NOT_OBSTRUCTION".equals(p.get("status"))||!(p.get("frontier") instanceof Map)||!((List<?>)p.get("parameterized_invariance_ideal_generators")).isEmpty())return false;
        }return true;
    }
    private static boolean graphReferences(Map<?,?> candidate,Map<?,?> graphs,Set<String> used){
        if(!(candidate.get("rows") instanceof List))return false;
        for(Object item:(List<?>)candidate.get("rows")){
            if(!(item instanceof Map))return false;Map<?,?> row=(Map<?,?>)item;Object ref=row.get("invariant_plane_graph_id");boolean required="POLAR".equals(candidate.get("name"))?!"POLAR_UNDEFINED_SINGULAR_NO_FALLBACK".equals(row.get("status")):Boolean.TRUE.equals(row.get("raw_target_matches"))&&row.get("root_coordinate_action")!=null;
            if(!required){if(ref!=null)return false;continue;}if(!graphGeometry(row.get("graph_geometry"),0,false))return false;if(!(ref instanceof String)||!((String)ref).matches("[0-9a-f]{64}")||!(graphs.get(ref) instanceof Map))return false;used.add((String)ref);Map<?,?> g=(Map<?,?>)graphs.get(ref);
            if(!Objects.equals(row.get("root_coordinate_action"),g.get("linear_map"))||!(g.get("variables") instanceof List)||((List<?>)g.get("variables")).size()!=21||!(g.get("exterior_square") instanceof List)||((List<?>)g.get("exterior_square")).size()!=10)return false;
            if(!(g.get("graph_ideal_generators") instanceof List)||((List<?>)g.get("graph_ideal_generators")).size()!=10||!(g.get("plucker_ideal_generators") instanceof List)||((List<?>)g.get("plucker_ideal_generators")).size()!=10)return false;
            List<String> variables=new ArrayList<>();for(String prefix:Arrays.asList("p","q"))for(int i=0;i<5;i++)for(int j=i+1;j<5;j++)variables.add(prefix+i+j);variables.add("z");if(!variables.equals(g.get("variables")))return false;
            if(!Arrays.asList("p != 0","q != 0","z != 0").equals(g.get("open_conditions"))||!Boolean.TRUE.equals(g.get("native_base_ideals_required")))return false;
        }return true;
    }
    /** Structural theorem-scope/dimension checks. Raw splitting and sample planes are independently checked. */
    private static boolean unitGeometry(Object value,int dimension){
        if(!(value instanceof Map))return false;Map<?,?> g=(Map<?,?>)value;if(!UNIT_SCHEME.equals(g.get("scheme"))||!"docs/audit/P7_UNIT_INCIDENCE_PROOF_S101.md".equals(g.get("proof")))return false;
        for(String k:Arrays.asList("expanded_saturation_basis_computed","full_affine_singular_locus_classified","cross_fibre_transporter_chosen","native_physical_selector_derived"))if(!Boolean.FALSE.equals(g.get(k)))return false;
        if(!Integer.valueOf(dimension).equals(g.get("commutant_dimension"))||!(g.get("components") instanceof List)||!(g.get("preconditions_certified") instanceof Boolean))return false;
        List<?> components=(List<?>)g.get("components");if(Boolean.FALSE.equals(g.get("preconditions_certified")))return components.isEmpty()&&"SPLIT_SEMISIMPLE_CERTIFICATE_NOT_ESTABLISHED".equals(g.get("status"));
        if(!(g.get("native_block_types") instanceof List))return false;List<?> types=(List<?>)g.get("native_block_types");int n=0,comm=0;for(Object t:types){if(!(t instanceof List)||((List<?>)t).size()!=2)return false;List<?> pair=(List<?>)t;if(!(pair.get(0) instanceof Integer)||!(pair.get(1) instanceof Integer))return false;int a=(Integer)pair.get(0),b=(Integer)pair.get(1);if(a<1||b<1||a!=1&&b!=1)return false;n+=a*b;comm+=b*b;}if(n!=5||comm!=dimension)return false;
        Set<List<Integer>> expected=new HashSet<>();dimensionVectors(types,0,0,new ArrayList<>(),expected);Set<List<Integer>> seen=new HashSet<>();
        for(Object item:components){if(!(item instanceof Map))return false;Map<?,?> c=(Map<?,?>)item;if(!(c.get("dimension_vector") instanceof List))return false;List<?> v=(List<?>)c.get("dimension_vector");if(v.size()!=types.size())return false;List<Integer> vec=new ArrayList<>();int base=0;for(int i=0;i<v.size();i++){if(!(v.get(i) instanceof Integer))return false;int a=(Integer)v.get(i),b=(Integer)((List<?>)types.get(i)).get(1);vec.add(a);base+=a*(b-a);}if(!expected.contains(vec)||!seen.add(vec)||!Integer.valueOf(base).equals(c.get("grassmann_base_dimension"))||!Integer.valueOf(dimension-base).equals(c.get("parabolic_fibre_dimension"))||!Integer.valueOf(dimension).equals(c.get("incidence_dimension"))||!Boolean.TRUE.equals(c.get("geometrically_irreducible"))||!Boolean.TRUE.equals(c.get("smooth_on_declared_open")))return false;}
        return seen.equals(expected)&&(components.isEmpty()?"EMPTY_BECAUSE_NATIVE_INV2_EMPTY":"UNIT_INCIDENCE_COMPONENTS_CLASSIFIED").equals(g.get("status"));
    }
    static boolean graphGeometry(Object raw,int dimension,boolean variable){try{
        if(!(raw instanceof Map))return false;Map<?,?> g=(Map<?,?>)raw;if(!Integer.valueOf(dimension).equals(g.get("unit_parameter_dimension"))||!(variable?"UNIT_GRAPH_ISOMORPHIC_TO_UNIT_HOM_TIMES_SOURCE_INV2":"FIXED_GRAPH_ISOMORPHIC_TO_SOURCE_INV2").equals(g.get("scheme")))return false;
        for(String flag:Arrays.asList("nonunit_maps_are_global_grassmann_transporters","affine_singular_incidence_classified","native_physical_connection_derived"))if(!Boolean.FALSE.equals(g.get(flag)))return false;
        List<?> cs=(List<?>)g.get("components");if(Boolean.FALSE.equals(g.get("preconditions_certified")))return cs.isEmpty()&&"GRAPH_BASE_INTERSECTION_NOT_CLASSIFIED".equals(g.get("status"));if(!Boolean.TRUE.equals(g.get("preconditions_certified")))return false;
        List<?> types=(List<?>)g.get("native_block_types");int rank=0,comm=0;for(Object t:types){List<?> p=(List<?>)t;if(p.size()!=2||!(p.get(0) instanceof Integer)||!(p.get(1) instanceof Integer))return false;int n=(Integer)p.get(0),m=(Integer)p.get(1);if(n<1||n>5||m<1||m>5||n!=1&&m!=1)return false;rank+=n*m;comm+=m*m;}if(rank!=5||variable&&comm!=dimension||!variable&&dimension!=0)return false;
        Set<List<Integer>> expected=new HashSet<>(),seen=new HashSet<>();dimensionVectors(types,0,0,new ArrayList<>(),expected);for(Object obj:cs){Map<?,?> c=(Map<?,?>)obj;List<?> vector=(List<?>)c.get("dimension_vector");if(vector.size()!=types.size())return false;List<Integer> v=new ArrayList<>();int b=0;for(int i=0;i<vector.size();i++){if(!(vector.get(i) instanceof Integer))return false;int d=(Integer)vector.get(i),m=(Integer)((List<?>)types.get(i)).get(1);v.add(d);b+=d*(m-d);}if(!expected.contains(v)||!seen.add(v)||!Integer.valueOf(b).equals(c.get("source_base_dimension"))||!Integer.valueOf(dimension).equals(c.get("unit_parameter_dimension"))||!Integer.valueOf(dimension+b).equals(c.get("graph_dimension"))||!Boolean.TRUE.equals(c.get("geometrically_irreducible"))||!Boolean.TRUE.equals(c.get("smooth")))return false;}
        return seen.equals(expected)&&(cs.isEmpty()?"EMPTY_SOURCE_INVARIANT_PLANE_BASE":"GRAPH_COMPONENTS_CLASSIFIED").equals(g.get("status"));
    }catch(RuntimeException malformed){return false;}}
    private static void dimensionVectors(List<?> types,int i,int rank,List<Integer> v,Set<List<Integer>> out){if(i==types.size()){if(rank==2)out.add(new ArrayList<>(v));return;}List<?> t=(List<?>)types.get(i);int n=(Integer)t.get(0),m=(Integer)t.get(1);for(int d=0;d<=m&&rank+n*d<=2;d++){v.add(d);dimensionVectors(types,i+1,rank+n*d,v,out);v.remove(v.size()-1);}}
    /** Structural evidence consistency, not a substitute for the exact independent matrix checker. */
    private static boolean foldRowsConsistent(Object rows){
        if(!(rows instanceof List))return false;
        for(Object item:(List<?>)rows){
            if(!(item instanceof Map))return false;Map<?,?> row=(Map<?,?>)item;
            if(!(row.get("raw_target_matches") instanceof Boolean))return false;
            Object verdict=row.get("variety_preservation");
            if(Boolean.FALSE.equals(row.get("raw_target_matches"))){
                if(!"NOT_A_MAP_BETWEEN_REQUESTED_RAW_FIBRES".equals(verdict)||row.get("orientation_on_raw_edge_centre_bit")!=null)return false;
                continue;
            }
            if("NATIVE_COMPONENT_INPUT_MISSING".equals(verdict)){
                if(row.get("algebra_conjugacy")!=null)return false;
                continue;
            }
            boolean positive="ALL_INV2_PRESERVED_BY_EXACT_ALGEBRA_CONJUGACY".equals(verdict);
            if(!positive&&!"SUFFICIENT_ALGEBRA_TEST_NOT_PASSED_NOT_A_NO_GO".equals(verdict))return false;
            if(!Boolean.valueOf(positive).equals(row.get("algebra_conjugacy")))return false;
            if(!(row.get("source_component") instanceof String)||!(row.get("target_component") instanceof String)||!(row.get("root_coordinate_action") instanceof List))return false;
            if(((List<?>)row.get("root_coordinate_action")).isEmpty())return false;
        }return true;
    }
}
