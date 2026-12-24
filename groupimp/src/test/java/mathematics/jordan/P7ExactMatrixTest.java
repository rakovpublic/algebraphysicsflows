package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.InvariantPlaneVariety;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

/** Actual registered existing finite-model inputs; not a native physical or A3-selection claim. */
public class P7ExactMatrixTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static InvariantPlaneVariety all;
    private static InvariantPlaneVariety run(LocalCarrierAtlas a) {
        return (InvariantPlaneVariety)M.flow(M.localCarrierDescent,Collections.singletonList(a))
            .performAlgebraTransfer("p7-matrix-presentation").collectAlgebraItems().get(0).getResult();
    }
    private static synchronized InvariantPlaneVariety all() { if(all==null)all=run(LocalCarrierDescentTheory.atlas());return all; }
    @Test public void actualRegisteredFullAtlasExport() throws Exception {
        InvariantPlaneVariety p=all(); assertTrue(p.valid()); assertTrue(p.allHypothesesPass());
        assertEquals(Session95Holonomy.comps().size(),p.list("components").size());
        assertTrue(p.s("scope").contains("no native physical selector")); assertFalse(p.z("local_choice_made"));
        String json=p.json();assertTrue("declared output verification cap, not a mathematical obstruction",json.getBytes(StandardCharsets.UTF_8).length<16*1024*1024); String dest=System.getProperty("p7.observations");
        if(dest!=null)Files.write(Paths.get(dest),json.getBytes(StandardCharsets.UTF_8));
    }
    @Test public void actualHolonomyCachedAndFreshCertificatesAgree() {
        for(int[] id:Session95Holonomy.comps()) {
            Session94Kato.Result r=Session95Holonomy.cx(id[0]);Session94Kato.Comp c=r.comps.get(id[1]);
            Session95Wedderburn.Cert a=Session95Holonomy.cert(r,c);
            Session95Wedderburn.Cert b=Session95Wedderburn.certify(r.K,new ArrayList<>(c.hol),Session95Holonomy.gram(r.K,r.g.L.get(c.root)));
            assertEquals(a.dimA,b.dimA);assertEquals(a.dimAstar,b.dimAstar);assertEquals(a.dimC,b.dimC);assertEquals(a.dimZ,b.dimZ);
            assertEquals(a.blocked,b.blocked);assertEquals(a.blocks.size(),b.blocks.size());
            assertEquals(Session95Holonomy.typeCode(a.types()),Session95Holonomy.typeCode(b.types()));
            assertEquals(c.dimA,a.dimA);assertEquals(c.dimC,a.dimC);assertEquals(c.dimZ,a.dimZ);
            for(int i=0;i<a.blocks.size();i++){assertTrue(r.K.eqM(a.blocks.get(i).e0,b.blocks.get(i).e0));assertTrue(r.K.eqM(a.blocks.get(i).e1,b.blocks.get(i).e1));}
        }
    }
    @Test public void actualVarietiesHaveNoUnprovedPromotion() {
        for(Map<String,Object> c:all().<Map<String,Object>>list("components")) {
            assertEquals(Boolean.FALSE,c.get("physical_identification"));assertEquals(Boolean.TRUE,c.get("semisimple_certificate_pass"));
            assertNotNull(c.get("cycle_holonomies"));assertEquals(5,((List<?>)c.get("plucker_ideal_generators")).size());
            assertEquals(((List<?>)c.get("cycle_holonomies")).size(),((List<?>)c.get("exterior_square_actions")).size());
            assertEquals(((List<?>)c.get("cycle_holonomies")).size(),((List<?>)c.get("invariance_ideal_generators_by_cycle")).size());
            assertFalse(c.get("exact_status").toString().contains("LIMITED"));
        }
    }
    @SuppressWarnings("unchecked") @Test public void exportedNestedDataCannotMutateTheCachedModelOrHash() {
        InvariantPlaneVariety p=all();String hash=p.resultHash();Map<String,Object> c=p.<Map<String,Object>>list("components").get(0);
        try{c.put("exact_status","DETERMINED");fail("mutable nested certificate");}catch(UnsupportedOperationException good){}
        try{((List<Object>)c.get("cycle_edges")).clear();fail("mutable native cycle alias");}catch(UnsupportedOperationException good){}
        assertEquals(hash,p.resultHash());
    }
    @SuppressWarnings("unchecked") @Test public void actualIdentityBindsRegisteredInputAndCanonicalPayload() {
        InvariantPlaneVariety p=all();Map<String,Object> e=(Map<String,Object>)p.certificate().get("execution");
        assertEquals("LocalCarrierAtlas.p7-matrix-presentation",e.get("operation_id"));
        assertTrue(e.get("run_id").toString().startsWith(e.get("operation_id")+":"));
        assertEquals(DerivationIdentity.digest((String)e.get("input_canonical")),e.get("input_hash"));
        Map<String,Object> body=new LinkedHashMap<>(p.certificate());body.remove("execution");
        InvariantPlaneVariety payload=new InvariantPlaneVariety(p.operation(),p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),body,p.hypotheses());
        assertEquals(CertifiedResult.sha256(payload.json()),e.get("payload_sha256"));
        assertEquals(DerivationIdentity.digest(e.get("operation_id")+"\n"+e.get("input_hash")+"\n"+e.get("region")+"\n"+e.get("provenance")+"\n"+payload.json()),e.get("output_hash"));
    }
    @Test public void nonidentityDoesNotImplyEmptyInvariantVariety() {
        boolean witnessed=false;
        for(Map<String,Object> c:all().<Map<String,Object>>list("components"))
            if(((Number)c.get("non_identity_holonomies")).intValue()>0 && !((List<?>)c.get("variety_components")).isEmpty())witnessed=true;
        assertTrue("actual counterexample to nonidentity => obstruction",witnessed);
    }
    @Test public void pluckerControlsSeparateActualPlanesFromNondecomposableBivectors() {
        Rational[] plane=new Rational[10],notPlane=new Rational[10];Arrays.fill(plane,Rational.ZERO);Arrays.fill(notPlane,Rational.ZERO);
        plane[Session95Invariants.pairIndex(0,1)]=Rational.ONE;notPlane[Session95Invariants.pairIndex(0,1)]=Rational.ONE;notPlane[Session95Invariants.pairIndex(2,3)]=Rational.ONE;
        boolean rejected=false;for(Session95Poly.P p:Session95Invariants.pluckerQuadrics(10,0,Session95Invariants.GREVLEX)){
            assertEquals(Rational.ZERO,p.eval(plane));if(!p.eval(notPlane).equals(Rational.ZERO))rejected=true;
        }assertTrue(rejected);
    }
    @SuppressWarnings("unchecked") @Test public void actualRestrictedAtlasIsANewExecutionNotARelabelledOldRun() {
        InvariantPlaneVariety p=run(LocalCarrierDescentTheory.atlas(new int[]{0}));assertTrue(p.valid());assertEquals(1,p.list("components").size());
        Map<String,Object> a=(Map<String,Object>)all().certificate().get("execution"),b=(Map<String,Object>)p.certificate().get("execution");
        assertFalse(a.get("run_id").equals(b.get("run_id")));assertFalse(a.get("input_hash").equals(b.get("input_hash")));assertFalse(a.get("output_hash").equals(b.get("output_hash")));
    }
    @Test public void invalidAtlasCannotSelectOrInventAComponent() {
        for(LocalCarrierAtlas a:Arrays.asList(new LocalCarrierAtlas("x",new int[]{-1},1,"p"),new LocalCarrierAtlas("x",new int[]{0,0},Session95Holonomy.ncx(),"p"),new LocalCarrierAtlas("x",new int[]{0},1,"p"))) {
            try{run(a);fail("invalid atlas accepted");}catch(RuntimeException good){}
        }
    }
}
