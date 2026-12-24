package mathematics.jordan;

import algebra.concrete.*;
import mathematics.examples.ConcreteAlgebrasExample;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalComplex;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

/** Native finite-model vertex/overlap/joint graph audit; no plane or physical selector supplied. */
public class P7QDescentAuditTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static final LocalCarrierAtlas A=LocalCarrierDescentTheory.atlas();
    private static final Map<String,CertifiedResult> cache=new LinkedHashMap<>();
    private static synchronized CertifiedResult run(String name){return cache.computeIfAbsent(name,k->(CertifiedResult)M.flow(M.localCarrierDescent,Collections.singletonList(A)).performAlgebraTransfer(name).collectAlgebraItems().get(0).getResult());}
    private static CertifiedResult shared(String name,String hash){return (CertifiedResult)M.flow(M.localCarrierDescent.sharedRequests(),Collections.singletonList(new SharedFibreRequest(A,hash))).performAlgebraTransfer("LocalCarrierAtlas."+name).collectAlgebraItems().get(0).getResult();}
    private static void save(String name,CertifiedResult r)throws Exception{String d=System.getProperty("p7.qdescent.observations");if(d!=null){byte[] b=r.json().getBytes(StandardCharsets.UTF_8);assertTrue("observation shard >16MiB",b.length<=16*1024*1024);Files.createDirectories(Paths.get(d));Files.write(Paths.get(d,name+".json"),b);}}
    @Test public void discoversEveryNewTypedFamilyThroughMathTool()throws Exception{
        assertSame(M.localCarrierDescent.sharedRequests(),M.mathTool.getAlgebra("SharedFibreRequest"));
        for(String n:Arrays.asList("p7-glued-matrix-presentation","p7-glued-path-presentation","p7-shared-matrix-presentation","p7-shared-path-presentation"))assertNotNull(M.localCarrierDescent.operations().get(n));
        String dest=System.getProperty("p7.catalog.observations");if(dest!=null)Files.write(Paths.get(dest),ConcreteAlgebrasExample.catalogManifest(M).getBytes(StandardCharsets.UTF_8));
    }
    @Test public void exportsActualGluedAndEverySharedFibreMatrixAndPath()throws Exception{
        CertifiedResult matrices=run("p7-glued-matrix-presentation"),paths=run("p7-glued-path-presentation");assertTrue(matrices.valid());assertTrue(paths.valid());save("glued-matrices",matrices);save("glued-paths",paths);
        QExtensionResult fibres=(QExtensionResult)run("q-fibre-product");save("fibre-products",fibres);Set<String> seen=new HashSet<>();int index=0;
        for(Map<String,Object> row:fibres.<Map<String,Object>>list("rows")){String hash=(String)row.get("fibre_sha256");assertTrue(seen.add(hash));assertEquals(hash,CertifiedResult.sha256((String)row.get("raw_fibre_key")));index++;
            CertifiedResult m=shared("p7-shared-matrix-presentation",hash),p=shared("p7-shared-path-presentation",hash);assertTrue(m.valid());assertTrue(p.valid());assertEquals("SHARED:"+hash,m.s("query"));assertEquals(m.s("query"),p.s("query"));
            save(String.format("shared-%02d-matrices",index),m);save(String.format("shared-%02d-paths",index),p);
        }assertEquals(fibres.i("shared_fibres"),index);assertEquals(13,index);
    }
    @Test public void exportsEveryVertexWithoutChoosingAModuliPoint()throws Exception{
        QExtensionResult r=(QExtensionResult)run("q-extension");save("extensions",r);int count=0,nonRoot=0;
        for(Map<String,Object> row:r.<Map<String,Object>>list("rows")){
            for(Object x:(List<?>)row.get("vertex_extensions")){Map<?,?> v=(Map<?,?>)x;count++;if(Boolean.FALSE.equals(v.get("is_root")))nonRoot++;
                assertNotNull(v.get("root_to_vertex"));String s=(String)v.get("status");if(!s.startsWith("DETERMINED"))assertFalse(v.containsKey("plane_basis_at_vertex"));
            }
        }assertEquals(r.i("vertices_on_components"),count);assertEquals(r.i("non_root_extensions"),nonRoot);assertEquals(count-Session95Holonomy.comps().size(),nonRoot);
    }
    @Test public void addressesAllActualOverlapPairsIndividually()throws Exception{
        QExtensionResult r=(QExtensionResult)run("overlap-compare");save("overlaps",r);Set<String> expected=new HashSet<>(),actual=new HashSet<>();
        for(List<int[]> occ:LocalCarrierDescentTheory.fibreOccurrences(A).values())for(int i=0;i<occ.size();i++)for(int j=i+1;j<occ.size();j++)if(occ.get(i)[0]!=occ.get(j)[0])expected.add(Arrays.toString(occ.get(i))+"|"+Arrays.toString(occ.get(j)));
        for(Map<String,Object> row:r.<Map<String,Object>>list("candidate_rows")){assertNotNull(row.get("reason_detail"));assertTrue(actual.add(row.get("left").toString()+"|"+row.get("right").toString()));}
        assertEquals(expected,actual);assertEquals(277,actual.size());assertEquals(r.i("pairs"),actual.size());
    }
    @Test public void unknownDecompositionIsNeverAnEmptyVariety(){
        assertNull(LocalCarrierDescentTheory.descentExistence(Arrays.asList("DETERMINED[x]","UNDERDETERMINED[x]")));
        assertEquals(Boolean.TRUE,LocalCarrierDescentTheory.descentExistence(Arrays.asList("DETERMINED[x]","MODULI[x]")));
        assertEquals(Boolean.FALSE,LocalCarrierDescentTheory.descentExistence(Arrays.asList("UNDERDETERMINED[x]","OBSTRUCTED[x]")));
    }
    @Test public void contradictoryUnknownAndObstructionLabelsFailClosed(){
        Map<String,Object> c=CertifiedResult.c().put("existence","UNDETERMINED").put("uniqueness","UNDETERMINED").put("local_choice_made",false).put("cech_h1_used_without_cover",false).put("witness","unknown is not empty").map();
        assertFalse(new DescentResult("control",DerivationProvenance.NATIVE,"Q_DESCENT_OBSTRUCTED",Collections.emptyList(),Collections.emptyList(),c,Collections.emptyMap()).valid());
        c.put("existence",false);assertFalse(new DescentResult("control",DerivationProvenance.NATIVE,"Q_DESCENT_UNDERDETERMINED",Collections.emptyList(),Collections.emptyList(),c,Collections.emptyMap()).valid());
    }
    @Test public void nonexistentSharedFibreCannotBeInvented(){
        assertThrows(RuntimeException.class,()->shared("p7-shared-matrix-presentation",String.join("",Collections.nCopies(64,"0"))));
        assertThrows(RuntimeException.class,()->LocalCarrierDescentTheory.sharedPathPresentation("control",null));
        assertThrows(RuntimeException.class,()->new SharedFibreRequest(A,"not-a-hash"));
        assertThrows(RuntimeException.class,()->new SharedFibreRequest(null,String.join("",Collections.nCopies(64,"0"))));
    }
    @Test public void sharedRequestDefensiveAtlasCopyAndInstanceIsolation(){
        String h=CertifiedResult.sha256(LocalCarrierDescentTheory.fibreOccurrences(A).keySet().iterator().next());SharedFibreRequest q=new SharedFibreRequest(A,h);LocalCarrierAtlas copy=q.atlas();copy.complexes[0]=999;assertTrue(q.atlas().isValid());
        ConcreteMathematics other=new ConcreteMathematics();assertThrows(RuntimeException.class,()->M.flow(other.localCarrierDescent.sharedRequests(),Collections.singletonList(q)));
    }
    @Test public void actualDescentCarriesCertifiedWitnessAndNoSectionUniqueness()throws Exception{
        CertifiedResult d=run("descent-existence");save("descent",d);assertTrue(d.valid());assertEquals("NOT_ASSERTED",d.s("section_uniqueness"));
        if(d.status().startsWith("Q_DESCENT_OBSTRUCTED")){assertFalse(d.z("existence"));assertNotNull(d.certificate().get("witness"));}
        assertFalse(d.z("cech_h1_used_without_cover"));assertFalse(d.z("local_choice_made"));
    }
    @Test public void a3RecordsItsActualFirstFailingConditionAndExcludesSpectralBridge()throws Exception{
        RationalVector in=Session99Pipeline.cat(Session99Pipeline.theoremInput(),Session100Pipeline.v(Session99Pipeline.SELECTION,Session99Pipeline.TIMING));
        A3SelectorTheoremResult a=(A3SelectorTheoremResult)M.flow(M.finiteVectors,Collections.singletonList(in)).performAlgebraTransfer("CCDRFinitePath.a3-selector-theorem").collectAlgebraItems().get(0).getResult();save("a3",a);assertEquals("ABSENT",a.s("geometric_to_carrier_map"));
        for(Map<String,Object> row:a.<Map<String,Object>>list("candidates")){String first="NONE";for(String k:Arrays.asList("equivariance","existence","uniqueness","compatibility"))if(!Boolean.TRUE.equals(row.get(k))){first=k;break;}assertEquals(first,row.get("first_failing_condition"));assertNotEquals("NONE",first);}
    }
}
