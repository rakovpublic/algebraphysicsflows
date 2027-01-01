package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import mathematics.jordan.Session105TypedGraph;
import mathematics.jordan.Session107TypedGraph;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class Session133OccupancyTransverseSplittingTest {
    private final ConcreteMathematics math = new ConcreteMathematics();

    @Test
    public void exactTransversalSplittingAndSymmetryReversal() {
        var L = new Rational[]{Rational.ONE, Rational.ONE, Rational.of(2)};
        var eps = Rational.of(1, 10);
        var req = new DeclaredOccupancyTransverseSplitting.Request(L, 0, 1, eps);
        assertTrue(req.valid());

        var res = Session105TypedGraph.transfer(math, math.nativeLocalDynamics.transverseSplittingInputs, req,
                "NativeLocalDynamics.declared-occupancy-transverse-splitting-s133",
                DeclaredOccupancyTransverseSplitting.Result.class);
        assertSame(req, res.parents);
        assertTrue(res.valid());

        assertEquals(3, res.dimension);
        assertEquals(2, res.unperturbedMultiplicity);
        assertEquals(Arrays.asList(0, 1), res.unperturbedMinimizers);
        assertEquals(Arrays.asList(0), res.plusMinimizers);
        assertEquals(Arrays.asList(1), res.minusMinimizers);

        assertEquals(Rational.of(77, 1035), res.splittingPlus);
        assertEquals(Rational.of(-171, 2905), res.splittingMinus);
        assertEquals(Rational.of(2, 3), res.transversalDerivative);

        assertTrue("Transverse crossing must hold", res.transverseCrossingHolds);
        assertTrue("Symmetry reversal must hold", res.symmetryReversalHolds);
        assertFalse("No admission receipt was executed in this comparator", res.admissionReceiptVerified);
        assertFalse("A minimizer boolean is not an admission result", res.tieTriggersAdmissionBlock);
        assertTrue("S2 symmetry has no fixed choice among tied minimizers",
                res.occupancyOnlyEquivariantUniqueSelectorImpossible);
    }

    @Test
    public void threefoldTieStillCannotSelectEquivariantlyFromUniformTensorAlone() {
        Rational[] L = {Rational.ONE, Rational.ONE, Rational.ONE};
        var res = DeclaredOccupancyTransverseSplitting.compute(
                new DeclaredOccupancyTransverseSplitting.Request(L,0,1,Rational.of(1,10)));
        assertEquals(3,res.unperturbedMultiplicity);
        assertEquals(Arrays.asList(0,1,2),res.unperturbedMinimizers);
        assertTrue("The S3 orbit of minima has no invariant chosen axis",
                res.occupancyOnlyEquivariantUniqueSelectorImpossible);
        assertFalse("No registered admission parent supplied",res.tieTriggersAdmissionBlock);
        assertFalse("Third tied axis prevents unique +/- selection",res.symmetryReversalHolds);
    }

    @Test
    public void typedGraphReachabilityAndDefensiveCopies() {
        assertNotNull(Session107TypedGraph.NODES.get("declared-occupancy-transverse-splitting-s133"));

        var L = new Rational[]{Rational.of(2), Rational.of(2), Rational.of(3)};
        var eps = Rational.of(1, 5);
        var req = new DeclaredOccupancyTransverseSplitting.Request(L, 0, 1, eps);
        var res = DeclaredOccupancyTransverseSplitting.compute(req);

        var u0 = res.uUnperturbed();
        u0[0][0] = Rational.of(999);
        assertNotEquals(u0[0][0], res.uUnperturbed()[0][0]);

        var up = res.uPlus();
        up[0][0] = Rational.of(888);
        assertNotEquals(up[0][0], res.uPlus()[0][0]);

        // Rejection tests
        try {
            DeclaredOccupancyTransverseSplitting.compute(null);
            fail("null request must fail");
        } catch (IllegalArgumentException expected) {}

        try {
            // Unequal unperturbed extents
            new DeclaredOccupancyTransverseSplitting.Request(new Rational[]{Rational.ONE, Rational.of(2), Rational.of(3)}, 0, 1, eps);
            fail("unequal unperturbed extents must fail");
        } catch (IllegalArgumentException expected) {}

        try {
            // Negative epsilon
            new DeclaredOccupancyTransverseSplitting.Request(L, 0, 1, Rational.of(-1, 5));
            fail("negative epsilon must fail");
        } catch (IllegalArgumentException expected) {}

        try {
            // Epsilon exceeds extent
            new DeclaredOccupancyTransverseSplitting.Request(L, 0, 1, Rational.of(5));
            fail("epsilon >= L[axisB] must fail");
        } catch (IllegalArgumentException expected) {}
    }
}
