package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Final-gate tests:validity of a negative/conditional report is not hypothesis satisfaction or a typed producer. */
public class Session101GateAdmissionTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static SST100Inputs inputs;
    private static synchronized SST100Inputs inputs(){if(inputs==null)inputs=Session100Pipeline.run(false,Session100Pipeline.executor(M));return inputs;}
    private static final class Claimed extends CertifiedResult {
        Claimed(String op,DerivationProvenance p,String hypothesis){super(op,p,"FIRST_HIT[CLAIMED]",Collections.singletonList("Explicit nonnative truth-table fixture;not a source proof"),Collections.emptyList(),c().put("synthetic_admission_test_only",true).map(),Collections.singletonMap("domain hypothesis",hypothesis));}
        @Override protected boolean check(){return true;}
    }
    @Test public void validNegativeReportCannotSatisfyHypotheses(){for(SST100Result.Mode m:SST100Result.Mode.values())for(DerivationProvenance p:new DerivationProvenance[]{DerivationProvenance.NATIVE,DerivationProvenance.DERIVED,DerivationProvenance.SOURCE_CONDITIONAL})for(String h:new String[]{"FAIL","NOT_CHECKED"}){CertifiedResult r=new Claimed("fold-trigger-reached",p,h);assertTrue(r.valid());assertFalse(Session100Integration.ok(r,m));}}
    @Test public void admissionTableKeepsPremisesReadingsFixturesAndComparatorsDistinct(){for(SST100Result.Mode m:SST100Result.Mode.values())for(DerivationProvenance p:DerivationProvenance.values()){CertifiedResult r=new Claimed("fold-trigger-reached",p,"PASS");boolean expected=p==DerivationProvenance.NATIVE||p==DerivationProvenance.DERIVED||(m==SST100Result.Mode.SPLIT_ALL&&p==DerivationProvenance.SOURCE_CONDITIONAL);assertEquals(p+"/"+m,expected,Session100Integration.ok(r,m));}}
    @Test public void actualRuntimeRolesAreImmutableAndPreserveHistoricalTen(){Map<String,Class<?>> roles=Session100Integration.requiredResultTypes();assertEquals(10,roles.size());assertEquals(Session100Integration.requiredProducers(),new ArrayList<>(roles.keySet()));assertSame(S100Results.FirstHitResult.class,roles.get("fold-trigger-reached"));assertSame(S100Results.DescentResult.class,roles.get("p7-descent"));assertSame(S100Results.FermionicRealizationResult.class,roles.get("p7-fermionic-realization"));assertThrows(UnsupportedOperationException.class,()->roles.put("fabricated-eleventh-arrow",Claimed.class));}
    @Test public void freshlyHashedGenericSuccessCannotReplaceActualTypedProducer(){SST100Inputs old=inputs();Map<String,SST100Inputs.Entry> entries=new LinkedHashMap<>(old.entries());String op="fold-trigger-reached";SST100Inputs.Entry e=old.need(op);Claimed fake=new Claimed(op,DerivationProvenance.NATIVE,"PASS");assertTrue(fake.valid());entries.put(op,new SST100Inputs.Entry(old.runId,op,e.inputHash,fake,e.upstream));SST100Inputs rebound=new SST100Inputs(old.runId,entries,true);assertTrue(rebound.hashConsistent());assertTrue(rebound.sameRun());for(SST100Result.Mode mode:SST100Result.Mode.values())assertThrows(RuntimeException.class,()->Session100Integration.arrows(rebound,mode));}
    @Test public void entryProducerLabelMustMatchItsActualTypedRole(){SST100Inputs old=inputs();Map<String,SST100Inputs.Entry> entries=new LinkedHashMap<>(old.entries());String op="fold-trigger-reached";SST100Inputs.Entry e=old.need(op);entries.put(op,new SST100Inputs.Entry(old.runId,"fold-first-hit",e.inputHash,e.result,e.upstream));SST100Inputs rebound=new SST100Inputs(old.runId,entries,true);assertTrue(rebound.hashConsistent());assertThrows(RuntimeException.class,()->Session100Integration.arrows(rebound,SST100Result.Mode.STRICT));}
    @Test public void modesRecomputeIndependentlyAndFixtureGateNeverClosesPhysicalClaim(){SST100Inputs in=inputs();for(SST100Result.Mode mode:SST100Result.Mode.values()){SST100Result r=Session100Integration.arrows(in,mode);assertEquals(10,r.arrows.size());assertEquals(10,r.closed.length);assertTrue(r.valid());if(mode==SST100Result.Mode.FIXTURE)assertFalse(Session100Integration.gate(r));for(int i=0;i<r.closed.length;i++)if(r.closed[i]){CertifiedResult parent=in.result(r.arrowOps.get(i));assertTrue(parent.allHypothesesPass());assertFalse(r.fixtureInput[i]);assertEquals(Session100Integration.requiredResultTypes().get(r.arrowOps.get(i)),parent.getClass());}}}
}
