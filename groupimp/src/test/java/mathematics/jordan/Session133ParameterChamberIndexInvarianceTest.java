package mathematics.jordan;

import org.junit.Test;
import mathematics.numbers.Rational;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session133ParameterChamberIndexInvarianceTest {
    private static Session133ParameterChamberIndexInvariance.Result audit(Session122OverlapSource.Result parent) {
        var r = run(owner.overlaps, parent, "parameter-chamber-index-invariance-s133", Session133ParameterChamberIndexInvariance.Result.class);
        assertSame(parent, r.parent);
        return r;
    }

    @Test
    public void exactParameterChamberIndexInvariance() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = produce("chamber_test", request(g, h, certificate()));
        var r = audit(parent);

        assertEquals(parent.dimension, r.dimension);
        assertEquals(parent.index, r.topologicalIndex);
        assertEquals(parent.zeroModes, r.zeroModes);

        assertTrue("Spectral gap must be strictly positive", r.spectralGapStrictlyPositive);
        assertTrue("Actual positive spectral bound required", r.spectralGapLowerBound.signum() > 0);
        assertFalse("One parent is not a parameter family", r.parameterFamilySupplied);
        assertFalse("No path is supplied", r.indexIsLocallyConstant);
        assertTrue("Sign certificate must be G-self-adjoint", r.signCertificateSelfAdjoint);
        assertFalse("No connected chamber is supplied", r.chamberInvarianceHolds);
    }

    @Test
    public void offDiagonalH2DiagonalIsNotASpectralLowerBound() {
        init();
        int n = 2 * source.vertices;
        var h = Qi.scale(Qi.identity(n), Rational.of(2));
        h[0][1] = h[1][0] = Qi.ONE;
        var parent = produce("offdiagonal_gap_control", request(Qi.identity(n), h,
                new Rational[]{Rational.ONE}));
        var r = audit(parent);
        // The 2x2 block has eigenvalues 1,3: H^2 diagonal equals 5,
        // but the true gap is only 1; inverse-infinity bound is exactly 1.
        assertEquals(Rational.ONE, r.spectralGapLowerBound);
        assertTrue(r.spectralGapStrictlyPositive);
        assertFalse(r.chamberInvarianceHolds);
    }

    @Test
    public void typedGraphReachabilityAndRejections() {
        assertNotNull(Session107TypedGraph.NODES.get("parameter-chamber-index-invariance-s133"));

        try {
            Session133ParameterChamberIndexInvariance.construct(null);
            fail("null parent must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}
    }
}
