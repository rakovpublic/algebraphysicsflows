package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.math.BigInteger;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131CompactWeightLatticeTest {
    @Test public void actualFermionsAloneGenerateFaithfulQuotientWeightLattice(){
        var m=new ConcreteMathematics();
        int[] a=Session89Local.nativeEdgeAddresses()[0];
        var old=Session105TypedGraph.conditional(m,new FiniteAlgebraFieldAction.FoldPairInput(v(1,0,0,0),v(0,1,0,0),1),v(a[0],a[1],a[2],0));
        var e=Session105TypedGraph.transfer(m,m.naturals.algebra(),BigInteger.TWO,"ExceptionalLieRepresentation(Q).exceptional-type",ExceptionalLieData.class);
        var g=Session106TypedGraph.generated(m,new Session106Generated.Request(Session106TypedGraph.parabolic(m,e),old.comparison));
        var lift=Session107TypedGraph.independentLiftPOST_C3(m,new Session107Operator.LiftRequest(g));
        var p=Session107TypedGraph.liftCharactersPOST_C3(m,lift);
        var q=Session105TypedGraph.transfer(m,m.localCarrierDescent.session107.liftCharacters,p,
                Session107TypedGraph.NODES.get("represented-compact-weight-lattice-s131").algebra,Session131CompactWeightLattice.Result.class);
        assertSame(p,q.parent);
        assertEquals(16,q.fermionWeights.columns());
        assertEquals(List.of(BigInteger.ONE,BigInteger.ONE,BigInteger.ONE,BigInteger.valueOf(6)),q.invariantFactors);
        assertTrue(q.contains(1,0,1,1));
        assertFalse(q.contains(0,0,0,1));
        assertTrue(q.contains(0,0,0,6));
        var mixed=List.of(Rational.of(1,3),Rational.of(1,3),Rational.of(1,2),Rational.of(1,6));
        var diagonal=List.of(Rational.ZERO,Rational.ZERO,Rational.of(-1),Rational.ONE);
        for(int i=0;i<4;i++){
            Rational z=Rational.ZERO,image=Rational.ZERO;
            for(int j=0;j<4;j++){
                z=z.add(mixed.get(j).multiply(Rational.of(q.characterBasis.get(j,i))));
                image=image.add(mixed.get(j).multiply(Rational.of(q.determinantOneCoverMap.get(i,j))));
            }
            assertEquals(BigInteger.ONE,z.denominator());
            assertEquals(diagonal.get(i),image);
        }
        var smith=new mathematics.linear.IntegerSmithNormalForm.Computation();
        assertEquals(List.of(BigInteger.ONE,BigInteger.ONE,BigInteger.ONE,BigInteger.ONE),
                smith.decompose(q.determinantOnePeriodMap).invariantFactors());
    }
}
