package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session133OverlapLocalityBoundTest {
    private static Session133OverlapLocalityBound.Result bound(Session122OverlapSource.Result parent) {
        var r = run(owner.overlaps, parent, "overlap-locality-bound-s133", Session133OverlapLocalityBound.Result.class);
        assertSame(parent, r.parent);
        return r;
    }

    @Test
    public void exactLocalityBoundsAndComponentPreservation() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = produce("locality_test", request(g, h, certificate()));
        var r = bound(parent);

        assertEquals(parent.dimension, r.dimension);
        assertEquals(source.vertices, r.vertices);
        assertEquals(2, r.blockSize);
        assertEquals(3, r.polynomialDegree);

        assertTrue("Component preservation must hold", r.componentPreservationHolds);
        assertEquals("Cross-component leakage must be strictly zero", Rational.ZERO, r.crossComponentLeakage);
        assertTrue("Spectral gap must be positive", r.spectralGapPositive);
        assertTrue("Sign involution must hold", r.signInvolutionHolds);
        assertTrue("GW relation is checked, not a physical species-count theorem", r.naiveAnticommutationNotAssumed);
        assertTrue(r.gradingIsVertexLocal);
        assertTrue(r.rangeBoundHolds);

        assertTrue("Max adjacent norm must be strictly positive", r.maxAdjacentNorm.signum() > 0);
    }

    @Test
    public void threeVertexChainHasLegitimateDistanceTwoCouplingAndDisconnectedControl() {
        init();
        int n = 2 * source.vertices;
        assertTrue("fixture needs at least four source vertices", source.vertices >= 4);
        var h = Qi.scale(Qi.identity(n), Rational.of(2));
        for (int q = 0; q < 2; q++) {
            h[q][2 + q] = h[2 + q][q] = Qi.of(3, 0);
            h[2 + q][4 + q] = h[4 + q][2 + q] = Qi.of(4, 0);
        }
        // Eigenvalues on each chain: -3, 2, 7. Polynomial P(-3)=-1,
        // P(2)=P(7)=1, so P(H)^2=I and P(H)_{0,2}=-12/25.
        Rational[] polynomial = {Rational.of(11,25), Rational.of(9,25), Rational.of(-1,25)};
        var parent = produce("three_vertex_polynomial_chain", request(Qi.identity(n), h, polynomial));
        var r = bound(parent);
        assertEquals(2, r.polynomialDegree);
        assertEquals(0, r.graphDistance(0, 0));
        assertEquals(1, r.graphDistance(0, 1));
        assertEquals(2, r.graphDistance(0, 2));
        assertEquals(-1, r.graphDistance(0, 3));
        assertFalse("distance-two coupling is legal for quadratic polynomial",
                Qi.isZero(Session122OverlapSource.block(parent.operator(), 0, 2, 4, 2)));
        assertTrue(r.componentPreservationHolds);
        assertTrue(r.rangeBoundHolds);
        assertEquals(Rational.ZERO, r.crossComponentLeakage);
    }

    @Test
    public void typedGraphReachabilityAndRejections() {
        assertNotNull(Session107TypedGraph.NODES.get("overlap-locality-bound-s133"));

        try {
            Session133OverlapLocalityBound.construct(null);
            fail("null parent must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}
    }
}
