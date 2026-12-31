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
        assertTrue("Must evade Nielsen-Ninomiya through GW relation", r.evadesNielsenNinomiya);

        assertTrue("Max adjacent norm must be strictly positive", r.maxAdjacentNorm.signum() > 0);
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
