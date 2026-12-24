package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.CertifiedResult;
import mathematics.numbers.RationalComplex;
import mathematics.topology.S100Results.QExtensionResult;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

/** Exact common-fibre intersection is not silently a glued-subatlas computation. */
public class P7QEqualiserTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();private static QExtensionResult cached;
    private static synchronized QExtensionResult result(){if(cached==null)cached=run(LocalCarrierDescentTheory.atlas());return cached;}
    private static QExtensionResult run(LocalCarrierAtlas a){return (QExtensionResult)M.flow(M.localCarrierDescent,Collections.singletonList(a)).performAlgebraTransfer("p7-q-descent-presentation").collectAlgebraItems().get(0).getResult();}
    @Test public void actualRegisteredWholeAtlasExport()throws Exception{
        QExtensionResult r=result();assertTrue(r.valid());assertFalse(r.z("local_choice_made"));assertFalse(r.z("physical_Q_or_A3_derived"));assertEquals(17,r.list("root_modules").size());
        String json=r.json();assertTrue("declared observation bound, not a no-go",json.getBytes(StandardCharsets.UTF_8).length<16*1024*1024);String dest=System.getProperty("p7.q.observations");if(dest!=null)Files.write(Paths.get(dest),json.getBytes(StandardCharsets.UTF_8));
        System.out.println("ACTUAL Q CANDIDATES="+r.i("overlap_candidate_count")+" STATUS_COUNTS="+r.certificate().get("overlap_candidate_status_counts")+" VERTICES="+r.list("rows").size()+" SHARED_FIBRES="+r.list("shared_fibres").size());
    }
    @Test public void nativeRootStatusesDoNotAssignPlanesOnModuli(){
        int unique=0,empty=0,moduli=0;for(Map<String,Object> root:result().<Map<String,Object>>list("root_modules")){String status=root.get("exact_status").toString();if(status.equals("DETERMINED"))unique++;else if(status.equals("OBSTRUCTED_EMPTY"))empty++;else if(status.equals("MODULI"))moduli++;}
        assertEquals(2,unique);assertEquals(1,empty);assertEquals(14,moduli);
        for(Map<String,Object> row:result().<Map<String,Object>>list("rows")){assertEquals(Boolean.FALSE,row.get("plane_assigned"));if(!"DETERMINED".equals(row.get("root_status")))assertNull(row.get("unique_plane_in_vertex_coordinates"));else assertEquals(2,((List<?>)row.get("unique_plane_in_vertex_coordinates")).size());}
    }
    @SuppressWarnings("unchecked") @Test public void everyCrossComplexPairHasAnIndividualResult(){
        Set<String> keys=new HashSet<>();int n=0;for(Map<String,Object> row:result().<Map<String,Object>>list("overlap_candidates")){
            String a=row.get("first").toString(),b=row.get("second").toString();assertNotEquals(a.split(":")[0],b.split(":")[0]);assertTrue(keys.add(row.get("fibre")+"|"+a+"|"+b));
            Map<String,Object> e=(Map<String,Object>)row.get("equaliser");assertNotNull(e.get("exact_status"));if(!Boolean.TRUE.equals(e.get("semisimple_certificate_pass")))assertFalse(Arrays.asList("DETERMINED","MODULI","OBSTRUCTED_EMPTY").contains(e.get("exact_status")));n++;
        }assertEquals(result().i("overlap_candidate_count"),n);assertTrue(n>0);
    }
    @Test public void singleFibreAndGluedSubatlasScopesAreSeparate(){
        int compared=0;for(Map<String,Object> g:result().<Map<String,Object>>list("shared_fibres")){
            assertNotNull(g.get("simultaneous_single_fibre_equaliser"));assertNotNull(g.get("glued_subatlas_through_fibre"));assertTrue(g.get("single_fibre_scope").toString().contains("no additional identifications"));
            if(g.containsKey("local_constraint_algebra_in_glued_algebra")){assertEquals(Boolean.TRUE,g.get("local_constraint_algebra_in_glued_algebra"));compared++;}
        }assertTrue(compared>0);
    }
    @Test public void globalObstructionRestrictsToActualLocalEmptyModule(){QExtensionResult r=result();assertEquals(Boolean.FALSE,r.certificate().get("global_existence"));assertTrue(r.<String>list("local_empty_obstruction_witnesses").contains("15:0"));assertTrue(r.certificate().get("global_status").toString().contains("THIS_NATIVE_IDENTITY_GLUED_MODEL"));assertTrue(r.z("independent_of_spatial_spectral_flags"));}
    @Test public void restrictedInputGetsItsOwnActualExecutionAndNoFabricatedOverlaps(){QExtensionResult r=run(LocalCarrierDescentTheory.atlas(new int[]{15}));assertTrue(r.valid());assertEquals(0,r.i("overlap_candidate_count"));assertEquals(1,r.list("root_modules").size());assertEquals(Boolean.FALSE,r.certificate().get("global_existence"));assertNotEquals(result().certificate().get("execution"),r.certificate().get("execution"));}
    @SuppressWarnings("unchecked") @Test public void knownNativeProjectorsResolveTheFourActualDegreeFiveProfileLimits(){
        int refined=0;for(Map<String,Object> row:result().<Map<String,Object>>list("overlap_candidates")){
            Map<String,Object> m=(Map<String,Object>)row.get("equaliser");assertTrue(Arrays.asList("DETERMINED","MODULI","OBSTRUCTED_EMPTY").contains(m.get("exact_status")));
            if(Arrays.asList(22,93,141,205).contains(((Number)row.get("candidate")).intValue())){assertEquals("VALIDATED_CENTRAL_PROJECTOR_REFINEMENT",m.get("central_split_method"));assertEquals(5,((List<?>)m.get("central_blocks")).size());assertEquals(10,((List<?>)m.get("variety_components")).size());refined++;}
        }assertEquals(4,refined);assertEquals(277,result().i("overlap_candidate_count"));
    }
    @Test public void centralProjectorSeedsCannotInjectANonmemberOrNoncentralChoice(){
        Session94Field K=new Session94Field(Collections.emptyList());RationalComplex[][][] I=K.idM(2),P=K.zeroM(2,2);P[0][0]=K.one();
        Session95Wedderburn.Cert scalar=Session95Wedderburn.certify(K,Collections.singletonList(I),I,Collections.singletonList(P));assertEquals(0,scalar.centralSeedsAccepted);assertEquals(1,scalar.blocks.size());assertEquals(2,scalar.blocks.get(0).m);
        RationalComplex[][][] A=K.idM(2),B=K.idM(2);A[0][1]=K.one();B[1][0]=K.one();Session95Wedderburn.Cert full=Session95Wedderburn.certify(K,Arrays.asList(A,B),I,Collections.singletonList(P));assertEquals(0,full.centralSeedsAccepted);assertEquals(1,full.blocks.size());assertEquals(2,full.blocks.get(0).n);
    }
    @SuppressWarnings("unchecked") @Test public void wholeNonRootVarietiesAndEverySchemeFactorAreExplicit(){
        QExtensionResult r=result();assertTrue(r.z("fibre_product_certificate"));int nonroot=0;
        for(Map<String,Object> row:r.<Map<String,Object>>list("rows")){Map<String,Object> v=(Map<String,Object>)row.get("variety_transport");assertEquals(Boolean.TRUE,v.get("isomorphism_verified"));assertEquals(Boolean.TRUE,v.get("entire_variety_not_chosen_plane"));assertEquals(Boolean.TRUE,v.get("projective_nonzero_required"));assertEquals(10,((Map<String,Object>)v.get("exterior_square_inverse")).get("rows"));if(((Number)row.get("root")).intValue()!=Integer.parseInt(String.valueOf(row.get("occurrence")).split("@")[1]))nonroot++;}assertEquals(64,nonroot);
        for(Map<String,Object> pair:r.<Map<String,Object>>list("overlap_candidates")){Map<String,Object> p=(Map<String,Object>)pair.get("fibre_product_presentation");assertEquals(2,((List<?>)p.get("ideal_sum_terms")).size());assertEquals(Boolean.FALSE,p.get("additional_glued_fibre_constraints_included"));assertEquals(Boolean.TRUE,p.get("complete"));}
    }
    private static QExtensionResult rebound(QExtensionResult r,Map<String,Object> c){c.remove("execution");QExtensionResult payload=new QExtensionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses());Map<?,?> ex=(Map<?,?>)r.certificate().get("execution");return new QExtensionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),CertifiedResult.executionCertificate(payload,(String)ex.get("input_canonical"),(String)ex.get("region")),r.hypotheses());}
    @SuppressWarnings("unchecked") @Test public void rehashedSchemeScopeAndWholeVarietyPromotionsReject(){
        QExtensionResult r=result();Map<String,Object> c=new LinkedHashMap<>(r.certificate());List<Object> rows=new ArrayList<>(r.list("rows"));Map<String,Object> row=new LinkedHashMap<>((Map<String,Object>)rows.get(0));Map<String,Object> v=new LinkedHashMap<>((Map<String,Object>)row.get("variety_transport"));v.put("projective_nonzero_required",false);row.put("variety_transport",v);rows.set(0,row);c.put("rows",rows);assertFalse(rebound(r,c).valid());
        c=new LinkedHashMap<>(r.certificate());List<Object> pairs=new ArrayList<>(r.list("overlap_candidates"));Map<String,Object> p=new LinkedHashMap<>((Map<String,Object>)pairs.get(0));Map<String,Object> fp=new LinkedHashMap<>((Map<String,Object>)p.get("fibre_product_presentation"));fp.put("additional_glued_fibre_constraints_included",true);p.put("fibre_product_presentation",fp);pairs.set(0,p);c.put("overlap_candidates",pairs);assertFalse(rebound(r,c).valid());
    }
    @Test public void rehashedOmittedCandidateCannotPassByAdjustingOnlyItsCount(){QExtensionResult r=result();Map<String,Object> c=new LinkedHashMap<>(r.certificate());List<Object> pairs=new ArrayList<>(r.list("overlap_candidates"));pairs.remove(pairs.size()-1);c.put("overlap_candidates",pairs);c.put("overlap_candidate_count",pairs.size());assertFalse(rebound(r,c).valid());}
    @Test public void invalidActualComplexAndMutableResultRejected(){try{run(new LocalCarrierAtlas("bad",new int[]{999},16,LocalCarrierDescentTheory.PROV));fail("invalid complex");}catch(RuntimeException good){}Map<String,Object> row=result().<Map<String,Object>>list("rows").get(0);try{row.put("plane_assigned",true);fail("mutable Q data");}catch(UnsupportedOperationException good){}}
}
