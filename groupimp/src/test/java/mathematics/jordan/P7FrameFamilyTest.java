package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.topology.*;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

public class P7FrameFamilyTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();private static FamilyCarrierAuditResult cached;
    private static synchronized FamilyCarrierAuditResult result(){if(cached==null)cached=(FamilyCarrierAuditResult)M.flow(M.localCarrierDescent,Collections.singletonList(LocalCarrierDescentTheory.atlas())).performAlgebraTransfer("p7-frame-family-audit").collectAlgebraItems().get(0).getResult();return cached;}
    @Test public void actualHistoricalTypedFlowAndRawExport()throws Exception{FamilyCarrierAuditResult r=result();assertTrue(r.valid());for(Map<String,Object> f:r.<Map<String,Object>>list("frames")){assertEquals(20,((Number)f.get("ordered_histories")).intValue());assertEquals(10,((Number)f.get("distinct_labels")).intValue());assertEquals(10,((Number)f.get("linear_span_rank")).intValue());}assertEquals(4,r.i("shared_labels"));assertEquals(10,r.i("joint_linear_span_rank"));assertTrue(r.z("same_linear_span"));String path=System.getProperty("p7.family.observations");if(path!=null)Files.write(Paths.get(path),r.json().getBytes(StandardCharsets.UTF_8));System.out.println("ACTUAL_FRAME_FAMILY "+r.status());}
    @SuppressWarnings("unchecked") @Test public void actualReferenceExtensionsNotFamilyCounts(){FamilyCarrierAuditResult r=result();Map<String,Object> h=(Map<String,Object>)r.certificate().get("extension_h"),lc=(Map<String,Object>)r.certificate().get("extension_lc");assertEquals(1,((Number)h.get("dimExt1")).intValue());assertEquals(0,((Number)lc.get("dimExt1")).intValue());assertEquals(Boolean.FALSE,h.get("extension_split"));assertEquals(Boolean.TRUE,lc.get("extension_split"));assertFalse(r.z("extension_dimension_used_as_family_count"));assertEquals("NOT_DERIVED",r.s("family_count_status"));assertTrue(r.s("global_spinor_descent_status").startsWith("NOT_DERIVED"));}
    @Test public void noFamilyFromHistoryAndNoMutableFrame(){FamilyCarrierAuditResult r=result();Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put("history_count_used_as_family_count",true);assertFalse(new FamilyCarrierAuditResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());try{r.<Map<String,Object>>list("frames").get(0).put("distinct_labels",3);fail("mutable history");}catch(UnsupportedOperationException expected){}}
}
