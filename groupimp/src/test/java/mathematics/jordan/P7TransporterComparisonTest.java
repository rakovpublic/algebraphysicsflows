package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.topology.*;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

public class P7TransporterComparisonTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();private static TransporterComparisonResult cached;
    private static synchronized TransporterComparisonResult result(){if(cached==null)cached=(TransporterComparisonResult)M.flow(M.localCarrierDescent,Collections.singletonList(LocalCarrierDescentTheory.atlas())).performAlgebraTransfer("p7-transporter-comparison").collectAlgebraItems().get(0).getResult();return cached;}
    private static Map<String,Object> candidate(String name){for(Map<String,Object> c:result().<Map<String,Object>>list("candidates"))if(name.equals(c.get("name")))return c;throw new AssertionError(name);}
    @SuppressWarnings("unchecked") private static List<Map<String,Object>> rows(String name){return (List<Map<String,Object>>)candidate(name).get("rows");}
    @SuppressWarnings("unchecked") @Test public void relativeUnitGraphHasProductRatherThanStabilizerDimensions(){
        for(Object raw:(List<?>)candidate("INTERTWINER").get("self_intertwiner_spaces")){Map<String,Object> row=(Map<String,Object>)raw;Map<String,Object> geo=(Map<String,Object>)row.get("relative_graph_geometry");assertEquals(Boolean.TRUE,geo.get("preconditions_certified"));int d=((Number)row.get("dimension")).intValue();for(Object value:(List<?>)geo.get("components")){Map<String,Object> c=(Map<String,Object>)value;assertEquals(d+((Number)c.get("source_base_dimension")).intValue(),c.get("graph_dimension"));assertEquals(2,((List<?>)c.get("source_plane_basis")).size());assertEquals(2,((List<?>)c.get("target_plane_basis")).size());}Map<String,Object> graph=(Map<String,Object>)row.get("parameterized_plane_graph"),f=(Map<String,Object>)graph.get("factored_generators");assertEquals(Boolean.TRUE,f.get("complete"));assertEquals(45,((List<?>)f.get("graph_row_pairs")).size());assertEquals(Boolean.FALSE,f.get("expanded_coefficients_required"));}
        for(String name:Arrays.asList("FOLD","POLAR"))for(Map<String,Object> row:rows(name))if(row.get("invariant_plane_graph_id")!=null){Map<String,Object> g=(Map<String,Object>)row.get("graph_geometry");assertEquals(Boolean.TRUE,g.get("preconditions_certified"));for(Object raw:(List<?>)g.get("components")){Map<String,Object> c=(Map<String,Object>)raw;assertEquals(c.get("source_base_dimension"),c.get("graph_dimension"));}}
    }
    @Test public void registeredComparisonExportsFiveDifferentlyTypedCandidates()throws Exception{
        TransporterComparisonResult r=result();assertTrue(r.valid());assertEquals(5,r.list("candidates").size());assertFalse(r.z("winner_selected"));assertFalse(r.z("fallback_used"));assertFalse(r.z("native_physical_connection_derived"));
        String json=r.json();assertTrue(json.getBytes(StandardCharsets.UTF_8).length<16*1024*1024);String dest=System.getProperty("p7.transporter.observations");if(dest!=null)Files.write(Paths.get(dest),json.getBytes(StandardCharsets.UTF_8));
    }
    @Test public void foldWrongTargetIsNotHiddenByAnOrthogonalRepresentative(){int match=0,mismatch=0;for(Map<String,Object> r:rows("FOLD"))if(Boolean.TRUE.equals(r.get("raw_target_matches")))match++;else{mismatch++;assertNull(r.get("orientation_on_raw_edge_centre_bit"));}assertEquals(2,match);assertEquals(127,mismatch);}
    @Test public void polarRetainsTheTwoActualSingularAbsences(){int defined=0,undefined=0;for(Map<String,Object> r:rows("POLAR"))if(r.get("matrix")==null){undefined++;assertEquals("POLAR_UNDEFINED_SINGULAR_NO_FALLBACK",r.get("status"));}else defined++;assertEquals(127,defined);assertEquals(2,undefined);}
    @Test public void sigmaIsNotSilentlyComplexLinearOrGivenAnOrientationSign(){for(Map<String,Object> r:rows("SIGMA")){assertEquals(Boolean.TRUE,r.get("antilinear"));assertEquals(Boolean.TRUE,r.get("sigma_squared_identity"));assertEquals(Boolean.TRUE,r.get("antiunitary"));assertEquals(Boolean.FALSE,r.get("complex_linear"));assertNull(r.get("edge_centre_orientation_character"));}}
    @Test public void pairingIsADualityAndAreaResetChangesActualMap(){for(Map<String,Object> r:rows("PAIRING")){assertEquals(Boolean.TRUE,r.get("nondegenerate"));assertTrue(r.get("map_target").toString().contains("dual(Q_x)"));}for(Object o:(List<?>)candidate("INTERTWINER").get("area_representatives")){Map<?,?> r=(Map<?,?>)o;assertEquals(Boolean.TRUE,r.get("phase_covariance_checked"));assertEquals(Boolean.FALSE,r.get("same_map_after_basis_area_reset"));}}
    @Test public void nativeSelfSpacesHaveIdentityAndActualNonzeroSingularStrata(){int count=0;for(Object o:(List<?>)candidate("INTERTWINER").get("self_intertwiner_spaces")){Map<?,?> r=(Map<?,?>)o;assertEquals(Boolean.TRUE,r.get("same_as_certified_commutant_dimension"));assertTrue(((Number)r.get("dimension")).intValue()>1);assertNotNull(r.get("identity_invertible_witness"));assertNotNull(r.get("nonzero_singular_witness"));assertTrue(((Number)r.get("nonzero_singular_rank")).intValue()>0);assertTrue(r.get("parameterized_ideal_status").toString().contains("SATURATION_AND_DECOMPOSITION_NOT_COMPUTED"));Map<?,?> ideal=(Map<?,?>)r.get("parameterized_ideal");assertNotNull(ideal);assertEquals(r.get("dimension"),ideal.get("parameter_count"));assertEquals(Boolean.FALSE,ideal.get("saturation_computed"));assertEquals(Boolean.FALSE,ideal.get("variety_decomposition_computed"));assertEquals(5,((List<?>)ideal.get("plucker_ideal_generators")).size());assertTrue(Boolean.TRUE.equals(ideal.get("closed_equations_complete"))||"RESOURCE_LIMIT_NOT_OBSTRUCTION".equals(ideal.get("status")));count++;}assertEquals(17,count);}
    @Test public void canonicalComparisonIncludesRelativeGraphsSeparatelyFromFixedPlaneIncidence(){int count=0;for(Object value:(List<?>)candidate("INTERTWINER").get("self_intertwiner_spaces")){Map<?,?> row=(Map<?,?>)value,g=(Map<?,?>)row.get("parameterized_plane_graph");int d=((Number)row.get("dimension")).intValue();assertNotNull(g);assertEquals(20+d,((List<?>)g.get("variables")).size());assertEquals("p01",((List<?>)g.get("variables")).get(0));assertEquals("q01",((List<?>)g.get("variables")).get(10));assertEquals(Arrays.asList("p != 0","q != 0","det(sum_a t_a*C_a) != 0"),g.get("open_conditions"));assertEquals(Boolean.FALSE,g.get("parameters_projectivized"));assertEquals(Boolean.FALSE,g.get("saturation_computed"));assertEquals(Boolean.FALSE,g.get("variety_decomposition_computed"));assertEquals(10,((List<?>)g.get("plucker_ideal_generators")).size());count++;}assertEquals(17,count);}
    @Test public void existingKernelEngineSeparatesZeroScalarLineAndModuli(){
        Session94Field K=new Session94Field(Collections.emptyList());RationalComplex[][][] I=K.idM(2),twoI=K.scaleM(I,K.of(Qi.of(Rational.of(2))));
        assertEquals(0,Session95Wedderburn.intertwinerBasis(K,Collections.singletonList(I),Collections.singletonList(twoI),2,2).size());
        assertEquals(4,Session95Wedderburn.intertwinerBasis(K,Collections.singletonList(I),Collections.singletonList(I),2,2).size());
        RationalComplex[][][] A=K.idM(2),B=K.idM(2);A[0][1]=K.one();B[1][0]=K.one();List<RationalComplex[][][]> tuple=Arrays.asList(A,B);
        List<RationalComplex[][][]> scalar=Session95Wedderburn.intertwinerBasis(K,tuple,tuple,2,2);assertEquals(1,scalar.size());assertEquals(2,K.rank(scalar.get(0)));
        try{Session95Wedderburn.intertwinerBasis(K,tuple,Collections.singletonList(A),2,2);fail("unmatched generator tuple");}catch(RuntimeException expected){}
    }
    @Test public void actualCompactFoldNaturalityAndEligibleVarietyScopes(){
        int polarCases=0,foldEligible=0;RationalComplex[][] S=Qi.zero(10,10);for(int i=0;i<10;i++)S[i][(i+5)%10]=Qi.ONE;
        for(Session89Local.Edge old:Session89Local.edges())if(!old.reversed){
            Session94Kato.Result r=Session95Holonomy.cx(old.ci);Session94Field K=r.K;Session94Kato.Edge e=r.byKey.get(Session94Kato.key(old.x,old.y));RationalComplex[][] R=old.reversalVector;
            RationalComplex[][] conjugate=Qi.zero(10,10);for(int i=0;i<10;i++)for(int j=0;j<10;j++)conjugate[i][j]=R[i][j].conjugate();assertTrue(Qi.equal(Qi.mul(S,conjugate),Qi.mul(R,S)));
            if(Session89Local.sameSp(Session88Clifford.Lof(old.py),r.g.L.get(old.y)))foldEligible++;
            List<RationalComplex[]> bx=new ArrayList<>(),by=new ArrayList<>();for(RationalComplex[] v:r.g.L.get(old.x).vecs())bx.add(Qi.apply(R,v));for(RationalComplex[] v:r.g.L.get(old.y).vecs())by.add(Qi.apply(R,v));
            Session94Kato.Edge transformed=Session94Kato.edge(Session86Base.span(10,bx),Session86Base.span(10,by),old.x,old.y);assertEquals(e.lam,transformed.lam);assertEquals(e.singular,transformed.singular);
            if(!e.singular){RationalComplex[][][] covariant=K.mulM(K.lift(R),K.mulM(Session94Kato.U(K,e),K.lift(Qi.adjoint(R))));assertTrue(K.eqM(covariant,Session94Kato.U(K,transformed)));polarCases++;}
        }assertEquals(127,polarCases);assertEquals(2,foldEligible);
        for(Map<String,Object> row:rows("FOLD"))if(Boolean.TRUE.equals(row.get("raw_target_matches"))){assertEquals(Boolean.TRUE,row.get("algebra_conjugacy"));assertEquals("ALL_INV2_PRESERVED_BY_EXACT_ALGEBRA_CONJUGACY",row.get("variety_preservation"));assertNotNull(row.get("root_coordinate_action"));}
        for(Map<String,Object> c:result().<Map<String,Object>>list("candidates")){assertNotNull(c.get("first_full_raw_graph_failure"));assertNotNull(c.get("coherence_scope"));}
    }
    @SuppressWarnings("unchecked") private static TransporterComparisonResult changedEligibleFold(Map<String,Object> patch){
        TransporterComparisonResult r=result();List<Object> candidates=new ArrayList<>();boolean changed=false;
        for(Map<String,Object> old:r.<Map<String,Object>>list("candidates")){
            Map<String,Object> candidate=new LinkedHashMap<>(old);
            if("FOLD".equals(old.get("name"))){List<Object> rows=new ArrayList<>();for(Object item:(List<?>)old.get("rows")){
                Map<String,Object> row=new LinkedHashMap<>((Map<String,Object>)item);
                if(!changed&&Boolean.TRUE.equals(row.get("raw_target_matches"))){row.putAll(patch);changed=true;}rows.add(row);
            }candidate.put("rows",rows);}candidates.add(candidate);
        }assertTrue("eligible native fold exists",changed);Map<String,Object> cert=new LinkedHashMap<>(r.certificate());cert.put("candidates",candidates);Set<Object> used=new HashSet<>();for(Object item:candidates){Map<?,?> cc=(Map<?,?>)item;if("FOLD".equals(cc.get("name"))||"POLAR".equals(cc.get("name")))for(Object row:(List<?>)cc.get("rows")){Object ref=((Map<?,?>)row).get("invariant_plane_graph_id");if(ref!=null)used.add(ref);}}Map<String,Object> graphs=new LinkedHashMap<>((Map<String,Object>)cert.get("invariant_plane_graphs"));graphs.keySet().retainAll(used);cert.put("invariant_plane_graphs",graphs);
        return new TransporterComparisonResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),cert,r.hypotheses());
    }
    @Test public void foldPositiveClaimRequiresRootCoordinateEvidence(){
        Map<String,Object> p=new LinkedHashMap<>();p.put("root_coordinate_action",null);assertFalse(changedEligibleFold(p).valid());
    }
    @Test public void foldPositiveClaimCannotDisagreeWithConjugacyCheck(){
        Map<String,Object> p=new LinkedHashMap<>();p.put("algebra_conjugacy",false);assertFalse(changedEligibleFold(p).valid());
    }
    @Test public void foldWrongCarrierCannotCarryAPositiveVarietyClaim(){
        Map<String,Object> p=new LinkedHashMap<>();p.put("raw_target_matches",false);assertFalse(changedEligibleFold(p).valid());
    }
    @Test public void foldFailedSufficientTestRemainsAValidNonObstructionResult(){
        Map<String,Object> p=new LinkedHashMap<>();p.put("algebra_conjugacy",false);p.put("variety_preservation","SUFFICIENT_ALGEBRA_TEST_NOT_PASSED_NOT_A_NO_GO");assertTrue(changedEligibleFold(p).valid());
    }
    @Test public void foldAbsentComponentEvidenceRemainsAValidTypedAbsence(){
        Map<String,Object> p=new LinkedHashMap<>();p.put("algebra_conjugacy",null);p.put("root_coordinate_action",null);p.put("invariant_plane_graph_id",null);p.put("variety_preservation","NATIVE_COMPONENT_INPUT_MISSING");assertTrue(changedEligibleFold(p).valid());
    }
    @SuppressWarnings("unchecked") private static TransporterComparisonResult changedFamilyClaim(String field,Object value){
        TransporterComparisonResult r=result();List<Object> candidates=new ArrayList<>();
        for(Map<String,Object> old:r.<Map<String,Object>>list("candidates")){Map<String,Object> candidate=new LinkedHashMap<>(old);
            if("INTERTWINER".equals(old.get("name"))){List<Object> spaces=new ArrayList<>();boolean first=true;for(Object item:(List<?>)old.get("self_intertwiner_spaces")){Map<String,Object> row=new LinkedHashMap<>((Map<String,Object>)item);if(first){Map<String,Object> ideal=new LinkedHashMap<>((Map<String,Object>)row.get("parameterized_ideal"));ideal.put(field,value);row.put("parameterized_ideal",ideal);first=false;}spaces.add(row);}candidate.put("self_intertwiner_spaces",spaces);}candidates.add(candidate);
        }Map<String,Object> cert=new LinkedHashMap<>(r.certificate());cert.put("candidates",candidates);return new TransporterComparisonResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),cert,r.hypotheses());
    }
    @Test public void relativeFamilyEquationsCannotBePromotedToASolvedVariety(){assertFalse(changedFamilyClaim("saturation_computed",true).valid());assertFalse(changedFamilyClaim("variety_decomposition_computed",true).valid());assertFalse(changedFamilyClaim("relative_equations_only",false).valid());assertFalse(changedFamilyClaim("native_base_ideal_required",false).valid());}
    @Test public void familyCapCannotBeSilentlyRaised(){assertFalse(changedFamilyClaim("term_cap",4097).valid());}
    @Test public void unitIncidenceIsScopedAndHasActualNativeRankVectorComponents(){int count=0;for(Object item:(List<?>)candidate("INTERTWINER").get("self_intertwiner_spaces")){Map<?,?> row=(Map<?,?>)item,g=(Map<?,?>)row.get("unit_incidence_geometry");assertEquals(Boolean.TRUE,g.get("preconditions_certified"));assertEquals(row.get("dimension"),g.get("commutant_dimension"));for(String key:Arrays.asList("expanded_saturation_basis_computed","full_affine_singular_locus_classified","cross_fibre_transporter_chosen","native_physical_selector_derived"))assertEquals(Boolean.FALSE,g.get(key));for(Object comp:(List<?>)g.get("components")){Map<?,?> c=(Map<?,?>)comp;assertEquals(row.get("dimension"),c.get("incidence_dimension"));assertEquals(((Number)row.get("dimension")).intValue(),((Number)c.get("grassmann_base_dimension")).intValue()+((Number)c.get("parabolic_fibre_dimension")).intValue());assertEquals(Boolean.TRUE,c.get("smooth_on_declared_open"));assertEquals(Boolean.TRUE,c.get("geometrically_irreducible"));assertEquals("EXACT_FIELD_POINT",c.get("point_status"));assertEquals(2,((List<?>)c.get("plane_basis")).size());}count++;}assertEquals(17,count);}
    @Test public void actualGraphCoversHaveDistinctProjectiveVariablesAndNonzeroScale(){Map<?,?> graphs=(Map<?,?>)result().certificate().get("invariant_plane_graphs");assertFalse(graphs.isEmpty());for(Object value:graphs.values()){Map<?,?> g=(Map<?,?>)value;List<?> vars=(List<?>)g.get("variables");assertEquals(21,vars.size());assertEquals("p01",vars.get(0));assertEquals("q01",vars.get(10));assertEquals("z",vars.get(20));assertEquals(Arrays.asList("p != 0","q != 0","z != 0"),g.get("open_conditions"));assertEquals(10,((List<?>)g.get("graph_ideal_generators")).size());assertEquals(10,((List<?>)g.get("plucker_ideal_generators")).size());}for(Map<String,Object> row:rows("POLAR"))assertEquals(row.get("matrix")==null,row.get("invariant_plane_graph_id")==null);}
    @Test public void winnerFallbackOrPhysicalPromotionAndMutableOutputRejected(){
        TransporterComparisonResult r=result();for(String flag:Arrays.asList("winner_selected","fallback_used","native_physical_connection_derived")){Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put(flag,true);assertFalse(new TransporterComparisonResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());}
        try{candidate("FOLD").put("status","WINNER");fail("mutable candidate");}catch(UnsupportedOperationException good){}
    }
}
