package mathematics.jordan;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.EventResults;
import mathematics.topology.S100Results;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Authored final-gate controls for wrong-package homonyms and mutable graph prerequisites. */
public class Session101ExactGraphTypeTest {
    private static final class SelectionSubspaceResult {}
    private static final class ResetMapResult {}
    @Test public void sameSimpleNameIsNotAnActualTypedProducer(){assertEquals("SelectionSubspaceResult",new SelectionSubspaceResult().getClass().getSimpleName());assertThrows(RuntimeException.class,()->Session100TypedGraph.checkOutput("fold-selection-subspace",new SelectionSubspaceResult()));assertThrows(RuntimeException.class,()->Session100TypedGraph.checkOutput("ConstrainedEvolutionSystem.fold-reset-map",new ResetMapResult()));}
    @Test public void everyProducingNodeResolvesToAnActualConcreteType(){for(Session100TypedGraph.Node n:Session100TypedGraph.nodes().values())if(!n.kind.equals("REJECT")){Class<?> expected=Session100TypedGraph.outputType(n.id);assertEquals(n.id,n.output,expected.getSimpleName());}assertSame(S100Results.SelectionSubspaceResult.class,Session100TypedGraph.outputType("fold-selection-subspace"));assertSame(EventResults.ResetMapResult.class,Session100TypedGraph.outputType("ConstrainedEvolutionSystem.fold-reset-map"));for(Map.Entry<String,Class<?>> e:Session100Integration.requiredResultTypes().entrySet())assertSame(e.getKey(),e.getValue(),Session100TypedGraph.outputType(e.getKey()));}
    @Test public void graphPrerequisitesCannotBeRelabelledAfterLoading(){Session100TypedGraph.Node n=Session100TypedGraph.node("p7-descent");List<String> old=new ArrayList<>(n.prerequisites);assertThrows(UnsupportedOperationException.class,()->n.prerequisites.set(0,"fold-trigger-reached"));assertEquals(old,n.prerequisites);assertThrows(UnsupportedOperationException.class,()->Session100TypedGraph.nodes().remove("p7-descent"));}
    @Test public void existingValueTypesStillMatchAndRejectNodesHaveNoProducer(){RationalVector v=new RationalVector(new Rational[]{Rational.ONE});assertSame(v,Session100TypedGraph.checkOutput("CascadeHistory.q-eff",v));assertSame(Boolean.FALSE,Session100TypedGraph.checkOutput("sst100-gate",Boolean.FALSE));assertThrows(RuntimeException.class,()->Session100TypedGraph.checkOutput("sst100-gate",v));assertThrows(RuntimeException.class,()->Session100TypedGraph.checkOutput("fold-first-hit",null));assertThrows(RuntimeException.class,()->Session100TypedGraph.outputType("reject:manual-inputs"));assertThrows(RuntimeException.class,()->Session100TypedGraph.outputType("not-a-registered-node"));}
}
