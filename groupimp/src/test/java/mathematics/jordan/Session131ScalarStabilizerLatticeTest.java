package mathematics.jordan;

import java.math.BigInteger;
import java.util.List;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.*;
import static org.junit.Assert.*;

public class Session131ScalarStabilizerLatticeTest {
    @Test public void exactRankThreePeriodsAgreeWithActualScalarOrbitElectricWeights(){
        parents();
        var owner=m.localCarrierDescent.session107;
        var lift=Session107TypedGraph.independentLiftPOST_C3(m,new Session107Operator.LiftRequest(generated));
        var chars=Session107TypedGraph.liftCharactersPOST_C3(m,lift);
        var lattice=Session105TypedGraph.transfer(m,owner.liftCharacters,chars,
                Session107TypedGraph.NODES.get("represented-compact-weight-lattice-s131").algebra,Session131CompactWeightLattice.Result.class);
        var scalar=Session107TypedGraph.scalarOrbit(m,new Session107ScalarOrbit.Request(active,ac,null,
                new RationalComplex[]{Qi.ONE,Qi.I}));
        var q=Session105TypedGraph.transfer(m,owner.scalarStabilizerLatticeInputs,new Session131ScalarStabilizerLattice.Request(lattice,scalar),
                Session107TypedGraph.NODES.get("represented-scalar-stabilizer-lattice-s131").algebra,Session131ScalarStabilizerLattice.Result.class);
        assertSame(scalar,q.parents.orbit);
        assertEquals(3,q.stabilizerPeriods.columns());
        assertEquals(List.of(BigInteger.ONE),new IntegerSmithNormalForm.Computation().decompose(q.scalarCharacter).invariantFactors());
        assertEquals(scalar.electricWeights,q.electricWeights);
        assertEquals(List.of(-1,-1,-1,2,2,2),q.electricWeights.get(0));
        assertEquals(9,q.vectorStabilizerDimension);
        assertEquals(10,q.rayStabilizerDimension);
        assertNotEquals(Rational.ZERO,q.vectorWeakEquations.get(1,q.vectorWeakEquations.columns()-1));
        for(int i=0;i<4;i++)assertEquals(Rational.ZERO,q.rayWeakEquations.get(i,q.rayWeakEquations.columns()-1));
    }
}
