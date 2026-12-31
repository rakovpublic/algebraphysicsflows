package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.OccupancySelectionTheory;
import mathematics.topology.S100Results;
import org.junit.Test;
import static org.junit.Assert.*;

public class Session132OccupancyRefinementTest {
    private static RationalVector v(long... values) {
        return new RationalVector(Arrays.stream(values).mapToObj(Rational::of).toArray(Rational[]::new));
    }

    @Test public void pieceKernelCannotSeeThePooledCheckerboardCrossMoment() {
        var m = new ConcreteMathematics();var carrier = m.finiteVectors.algebra();
        var op = "CCDRFinitePath.fold-occupancy-tensor-v2";
        for(int sign : new int[]{1,-1}) {
            int high=2+sign, low=2-sign;
            var declared=Session105TypedGraph.transfer(m,carrier,
                v(2,0,2,2,4, high,0,0,1,1, low,0,1,1,2, low,1,0,2,1, high,1,1,2,2),op,S100Results.OccupancyTensorResult.class);
            var unprovided=Session105TypedGraph.transfer(m,carrier,
                v(2,1,2,2,4, high,0,0,1,1, low,0,1,1,2, low,1,0,2,1, high,1,1,2,2),op,S100Results.OccupancyTensorResult.class);
            var u=(Rational[][])declared.certificate().get("U");
            assertArrayEquals(new Rational[]{Rational.of(4),Rational.ZERO},u[0]);
            assertArrayEquals(new Rational[]{Rational.ZERO,Rational.of(4)},u[1]);
            assertNull(unprovided.certificate().get("U"));
            assertEquals(Rational.of(4),Rational.of(high+low)); // both half-interval marginals have density 4
            var pooledCross=Rational.of(high,4).subtract(Rational.of(low,4))
                .subtract(Rational.of(low,4)).add(Rational.of(high,4));
            assertEquals(Rational.of(sign),pooledCross);
            assertNotEquals(pooledCross,u[0][1]);
        }
    }

    @Test public void homogeneousPartitionCanReverseTheUniqueDeclaredOccupancyAxis() {
        var m = new ConcreteMathematics();
        var carrier = m.finiteVectors.algebra();
        var op = Session107TypedGraph.NODES.get("fold-uniform-occupancy-refinement-s132").algebra;
        var tie = Session105TypedGraph.transfer(m,carrier,v(2,2,1,3,2,1),op,OccupancySelectionTheory.UniformRefinement.class);
        var flip = Session105TypedGraph.transfer(m,carrier,v(2,2,1,3,3,1),op,OccupancySelectionTheory.UniformRefinement.class);
        assertEquals(List.of(1),flip.coarseMinAxes);
        assertEquals(List.of(0,1),tie.refinedMinAxes);
        assertEquals(List.of(0),flip.refinedMinAxes);
        assertEquals(List.of(BigInteger.valueOf(3),BigInteger.ONE),flip.minimumSingleAxisCutsForStrictSelection);
        assertEquals(Rational.of(6),flip.content);
        assertEquals(tie.content,flip.content);
        assertEquals(Rational.of(6),flip.boundaryArea);
        assertEquals(tie.boundaryArea,flip.boundaryArea);
        Rational[] parts = Arrays.stream(new long[]{2,0,2,1,3,3,0,0,0,1,3,0,0,0,1,3,0,0,2,1})
                .mapToObj(Rational::of).toArray(Rational[]::new);
        for (int i=0; i<3; i++) {
            parts[6+5*i]=Rational.of(2*i,3);
            parts[8+5*i]=Rational.of(2*(i+1),3);
        }
        var enumerated = Session105TypedGraph.transfer(m,carrier,new RationalVector(parts),"CCDRFinitePath.fold-occupancy-tensor-v2",S100Results.OccupancyTensorResult.class);
        assertTrue(Arrays.deepEquals(flip.refinedTensor(),(Rational[][])enumerated.certificate().get("U")));
        assertEquals(Rational.of(2,9),flip.withinCellMoment()[0][0]);
        assertEquals(Rational.of(16,9),flip.betweenCellMoment()[0][0]);
        assertEquals(Rational.ZERO,flip.betweenCellMoment()[1][1]);
        assertTrue(Arrays.deepEquals(flip.coarseTensor(),flip.globallyNormalizedTensor()));
        assertTrue(Arrays.deepEquals(tie.globallyNormalizedTensor(),flip.globallyNormalizedTensor()));
        assertFalse(Arrays.deepEquals(flip.refinedTensor(),flip.globallyNormalizedTensor()));
    }
}
