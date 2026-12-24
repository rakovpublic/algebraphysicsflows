package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Final-gate-only cases:actual separately executed legacy subgraphs,not a shortened physical gate. */
public class Session101BranchPipelineTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static final Map<Session100Pipeline.Branch,SST100Inputs> CACHE=new EnumMap<>(Session100Pipeline.Branch.class);
    private static SST100Inputs execute(Session100Pipeline.Branch b){String op=b==Session100Pipeline.Branch.P7?"CCDRFinitePath.sst101-p7-inputs":"CCDRFinitePath.sst101-compactification-inputs";return(SST100Inputs)M.flow(M.finiteVectors.algebra(),Collections.singletonList(new RationalVector(new Rational[0]))).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static synchronized SST100Inputs branch(Session100Pipeline.Branch b){SST100Inputs old=CACHE.get(b);if(old==null){old=execute(b);CACHE.put(b,old);}return old;}
    private static Set<String> plan(Session100Pipeline.Branch b){Set<String> seen=new LinkedHashSet<>();for(Map.Entry<String,RationalVector> step:Session100Pipeline.branchSteps(b)){Session100TypedGraph.Node n=Session100TypedGraph.node(step.getKey());assertTrue(n.id,seen.containsAll(n.prerequisites));seen.add(n.id);}return seen;}
    @Test public void branchPlansAreClosedDisjointAndImmutable(){Set<String> compact=plan(Session100Pipeline.Branch.COMPACTIFICATION),p7=plan(Session100Pipeline.Branch.P7);assertFalse(compact.isEmpty());assertFalse(p7.isEmpty());assertTrue(Collections.disjoint(compact,p7));assertTrue(p7.contains("p7-descent"));assertTrue(compact.contains("cascade-burst"));for(String op:p7)assertEquals("p7",Session100TypedGraph.node(op).family);assertThrows(UnsupportedOperationException.class,()->Session100Pipeline.branchSteps(Session100Pipeline.Branch.P7).clear());}
    @Test public void p7StatusesComeFromActualP7OnlyMathToolExecution(){SST100Inputs in=branch(Session100Pipeline.Branch.P7);assertTrue(in.pipelineBuilt);assertTrue(in.hashConsistent());assertTrue(in.sameRun());assertTrue(in.result("p7-descent").valid());assertFalse(in.entries().containsKey("fold-metric-reset"));for(SST100Inputs.Entry e:in.entries().values()){assertEquals("p7",Session100TypedGraph.node(e.op).family);assertEquals(Session100TypedGraph.outputType(e.op),e.result.getClass());}}
    @Test public void compactificationStatusesNeedNoP7Result(){SST100Inputs in=branch(Session100Pipeline.Branch.COMPACTIFICATION);assertTrue(in.hashConsistent());assertTrue(in.sameRun());assertTrue(in.result("fold-metric-reset").valid());assertTrue(in.result("cascade-burst").valid());assertFalse(in.entries().containsKey("p7-descent"));for(SST100Inputs.Entry e:in.entries().values())assertFalse("p7".equals(Session100TypedGraph.node(e.op).family));}
    @Test public void partialBranchesNeverShortenHistoricalTenArrowGate(){for(Session100Pipeline.Branch b:Session100Pipeline.Branch.values()){SST100Inputs in=branch(b);for(SST100Result.Mode mode:SST100Result.Mode.values())assertThrows(RuntimeException.class,()->Session100Integration.arrows(in,mode));}assertEquals(10,Session100Integration.requiredProducers().size());}
    @Test public void otherBranchExecutionDoesNotOverwriteEarlierTerminals(){SST100Inputs p7=branch(Session100Pipeline.Branch.P7);Map<String,String> before=new LinkedHashMap<>();for(Map.Entry<String,SST100Inputs.Entry> e:p7.entries().entrySet())before.put(e.getKey(),e.getValue().result.status());SST100Inputs compact=execute(Session100Pipeline.Branch.COMPACTIFICATION);assertNotEquals(p7.runId,compact.runId);for(Map.Entry<String,String> e:before.entrySet()){CertifiedResult r=p7.result(e.getKey());assertEquals(e.getValue(),r.status());assertTrue(r.valid());}assertTrue(p7.hashConsistent());}
}
