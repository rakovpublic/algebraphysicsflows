package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.math.BigInteger;
import java.util.List;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1EndpointTensorsTest {
    @Test public void squareOfActualEndpointCovectorCannotSelectItsSign(){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;
        var a=Session89Local.nativeEdgeAddresses()[0];
        var old=Session105TypedGraph.conditional(m,new FiniteAlgebraFieldAction.FoldPairInput(v(1,0,0,0),v(0,1,0,0),1),v(a[0],a[1],a[2],0));
        var period=Session105TypedGraph.transfer(m,o.session105.krasnov,old.krasnov,
                Session107TypedGraph.NODES.get("a1-phase-periods-s131").algebra,Session131A1PhasePeriods.Result.class);
        var phase=Session105TypedGraph.transfer(m,o.a1Actions(),old.comparison.parents.edge,
                Session107TypedGraph.NODES.get("a1-endpoint-phases-s131").algebra,Session131A1EndpointPhases.Result.class);
        var r=Session105TypedGraph.transfer(m,o.session113.a1EndpointTensorInputs,new Session131A1EndpointTensors.Request(phase,period),
                Session107TypedGraph.NODES.get("a1-endpoint-tensors-s131").algebra,Session131A1EndpointTensors.Result.class);
        assertSame(phase,r.parents.phases);
        assertEquals(BigInteger.TWO,r.firstSquareComponents);
        assertEquals(BigInteger.ONE,r.mixedBilinearComponents);
        assertEquals(BigInteger.ONE,r.relativeSesquilinearComponents);
        assertEquals(List.of(BigInteger.ONE,BigInteger.TWO),r.jointQuadraticInvariantFactors);
        assertEquals(List.of(BigInteger.ONE,BigInteger.ONE),r.withFirstVectorInvariantFactors);
        assertTrue(r.simultaneousMinusSurvivesQuadratics);
        var x=old.comparison.parents.edge.sourceSpinor();
        assertEquals(Qi.ONE,Qi.dot(x,Qi.apply(r.firstSquare(),x)));
    }
}
