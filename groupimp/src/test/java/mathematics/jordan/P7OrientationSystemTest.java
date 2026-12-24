package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.topology.*;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

/** Different bases/carriers cannot turn a discrete zero cocycle into a native overlap orientation. */
public class P7OrientationSystemTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();private static OrientationLocalSystem cached;
    private static synchronized OrientationLocalSystem result(){if(cached==null)cached=(OrientationLocalSystem)M.flow(M.localCarrierDescent,Collections.singletonList(LocalCarrierDescentTheory.atlas())).performAlgebraTransfer("p7-orientation-system").collectAlgebraItems().get(0).getResult();return cached;}
    @Test public void actualRegisteredTypedOrientationExport() throws Exception {
        OrientationLocalSystem r=result();assertTrue(r.valid());assertTrue(r.allHypothesesPass());assertEquals(3,r.list("systems").size());assertFalse(r.z("orientation_section_chosen"));assertFalse(r.z("physical_chirality_derived"));
        String json=r.json();assertTrue(json.getBytes(StandardCharsets.UTF_8).length<16*1024*1024);String dest=System.getProperty("p7.orientation.observations");if(dest!=null)Files.write(Paths.get(dest),json.getBytes(StandardCharsets.UTF_8));
    }
    @SuppressWarnings("unchecked") @Test public void discreteZeroClassDoesNotSupplyAnEquivariantOrNativeSection(){
        List<Map<String,Object>> systems=result().list("systems");Map<String,Object> discrete=systems.get(0),action=systems.get(1),overlap=systems.get(2);
        assertEquals(0,discrete.get("H1_rank"));assertTrue(((Number)discrete.get("log2_number_of_nonequivariant_sections")).intValue()>1);
        assertEquals("NO_EQUIVARIANT_SECTION_ON_THIS_RESTRICTED_ACTION_GROUPOID",action.get("section_status"));
        assertEquals("UNDEFINED_NOT_ZERO",overlap.get("transition_status"));assertNull(overlap.get("native_cocycle_class"));assertTrue(((Number)overlap.get("underlying_graph_constant_Z2_H1_rank")).intValue()>0);
        for(Object x:(List<?>)overlap.get("overlaps"))assertNull(((Map<?,?>)x).get("native_transition_sign"));
    }
    @Test public void actualCapturedSpinReversalSwapsTheTwoRealCentreGenerators(){
        int n=0;for(Session89Local.Edge e:Session89Local.edges())if(!e.reversed){
            assertTrue(Qi.equal(Qi.mul(e.reversalSpin,e.reversalSpinInverse),Qi.identity(16)));
            assertTrue(Qi.equal(Qi.mul(Qi.mul(e.reversalSpin,e.centreX),e.reversalSpinInverse),e.centreY));
            assertTrue(Qi.equal(Qi.mul(Qi.mul(e.reversalSpin,e.centreY),e.reversalSpinInverse),e.centreX));n++;
        }assertTrue(n>0);
    }
    @SuppressWarnings("unchecked") @Test public void orthogonalRepresentativeIsNotSilentlyTheOriginalP7Target(){
        Map<String,Object> action=result().<Map<String,Object>>list("systems").get(1);int mismatch=0,same=0;
        for(Object v:(List<?>)action.get("witnesses")) {Map<?,?> w=(Map<?,?>)v;assertEquals(Boolean.TRUE,w.get("source_equals_raw_source"));if(Boolean.TRUE.equals(w.get("orthogonal_target_equals_raw_target")))same++;else mismatch++;}
        assertTrue(mismatch>0);assertTrue(same>0);
    }
    @Test public void declaredRoleCoChainsDoNotBecomeNativeCocyclesOnFilledTriangles(){
        boolean odd=false;for(Map<String,Object> c:result().<Map<String,Object>>list("declared_rule_comparators")){
            assertEquals("DECLARED_RULE_NOT_NATIVE_ORIENTATION",c.get("provenance"));assertTrue(c.get("triangles_if_filled").toString().contains("not an H1 cocycle"));if(Boolean.FALSE.equals(c.get("same_role_section_exists")))odd=true;
        }assertTrue(odd);assertEquals(1,(1+1+1)%2);
    }
    @Test public void orientationAndChiralityAssignmentsAreInvalidAndNestedDataImmutable(){
        OrientationLocalSystem p=result();Map<String,Object> c=new LinkedHashMap<>(p.certificate());c.put("orientation_section_chosen",true);
        assertFalse(new OrientationLocalSystem(p.operation(),p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),c,p.hypotheses()).valid());
        c.put("orientation_section_chosen",false);c.put("physical_chirality_derived",true);assertFalse(new OrientationLocalSystem(p.operation(),p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),c,p.hypotheses()).valid());
        Map<String,Object> system=p.<Map<String,Object>>list("systems").get(0);try{system.put("section_status","NATIVE_SELECTED");fail("mutable orientation result");}catch(UnsupportedOperationException good){}
    }
}
