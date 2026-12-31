package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.math.BigInteger;
import java.util.List;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1RepresentedPeriodsTest {
    @Test public void actualSameParentA1AndGeneratedLiftMatchIntegralPeriodsAndAllWeights(){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;
        var a=Session89Local.nativeEdgeAddresses()[0];
        var fold=new FiniteAlgebraFieldAction.FoldPairInput(v(1,0,0,0),v(0,1,0,0),1);
        var old=Session105TypedGraph.conditional(m,fold,v(a[0],a[1],a[2],0));
        var e=Session105TypedGraph.transfer(m,m.naturals.algebra(),BigInteger.TWO,"ExceptionalLieRepresentation(Q).exceptional-type",ExceptionalLieData.class);
        var g=Session106TypedGraph.generated(m,new Session106Generated.Request(Session106TypedGraph.parabolic(m,e),old.comparison));
        var lift=Session107TypedGraph.independentLiftPOST_C3(m,new Session107Operator.LiftRequest(g));
        var c=Session107TypedGraph.liftCharactersPOST_C3(m,lift);
        var represented=Session105TypedGraph.transfer(m,o.session107.liftCharacters,c,
                Session107TypedGraph.NODES.get("represented-compact-weight-lattice-s131").algebra,Session131CompactWeightLattice.Result.class);
        var a1=periods(m,old.krasnov);
        var r=Session105TypedGraph.transfer(m,o.session107.a1RepresentedPeriodInputs,new Session131A1RepresentedPeriods.Request(a1,represented),
                Session107TypedGraph.NODES.get("a1-represented-period-compare-s131").algebra,Session131A1RepresentedPeriods.Result.class);
        assertSame(a1,r.parents.a1);
        assertEquals(16,r.comparedWeights);
        assertEquals(6,r.comparedExteriorSectors);
        assertEquals(List.of(BigInteger.ONE,BigInteger.ONE,BigInteger.ONE,BigInteger.ONE),
                new IntegerSmithNormalForm.Computation().decompose(r.representedToA1Periods).invariantFactors());
        var other=Session105TypedGraph.conditional(m,fold,v(a[0],a[1],a[2],1));
        Session107ConstructionTest.rejects(()->new Session131A1RepresentedPeriods.Request(periods(m,other.krasnov),represented),"identical A1 module comparison");
    }
    private static Session131A1PhasePeriods.Result periods(ConcreteMathematics m,Session89Local.KrasnovPair k){
        return Session105TypedGraph.transfer(m,m.localCarrierDescent.session105.krasnov,k,
                Session107TypedGraph.NODES.get("a1-phase-periods-s131").algebra,Session131A1PhasePeriods.Result.class);
    }
}
