package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.math.BigInteger;
import java.util.List;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1PhasePeriodsTest {
    @Test public void actualAdaptedSpinPairAdmitsIndependentPrimitiveEndpointPhases(){
        var m=new ConcreteMathematics();var a=Session89Local.nativeEdgeAddresses()[0];
        var old=Session105TypedGraph.conditional(m,new FiniteAlgebraFieldAction.FoldPairInput(v(1,0,0,0),v(0,1,0,0),1),v(a[0],a[1],a[2],0));
        var p=Session105TypedGraph.transfer(m,m.localCarrierDescent.session105.krasnov,old.krasnov,
                Session107TypedGraph.NODES.get("a1-phase-periods-s131").algebra,Session131A1PhasePeriods.Result.class);
        assertSame(old.krasnov,p.parent);
        assertEquals(List.of(BigInteger.ONE,BigInteger.ONE),p.endpointInvariantFactors);
        assertEquals(4,p.firstVectorPeriods.columns());
        assertEquals(4,p.secondVectorPeriods.columns());
        assertEquals(4,p.commonPhasePeriods.columns());
        assertEquals(3,p.bothVectorPeriods.columns());
        // Twice around the fifth plane is one Spin period; it induces opposite phases.
        assertEquals(BigInteger.ONE.negate(),p.endpointCharacters.get(0,4));
        assertEquals(BigInteger.ONE,p.endpointCharacters.get(1,4));
        assertEquals(BigInteger.ONE,p.rayCentreComponents);
        assertEquals(BigInteger.ONE,p.firstVectorCentreComponents);
        assertEquals(BigInteger.ONE,p.secondVectorCentreComponents);
        assertEquals(BigInteger.TWO,p.commonPhaseCentreComponents);
        assertEquals(BigInteger.valueOf(6),p.bothVectorCentreComponents);
        assertTrue(p.commonPhaseNotIsomorphicToEitherSingleVectorCut);
    }
}
