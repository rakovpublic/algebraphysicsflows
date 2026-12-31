package mathematics.jordan;

import org.junit.Test;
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
        assertTrue("Index must be locally constant", r.indexIsLocallyConstant);
        assertTrue("Sign certificate must be G-self-adjoint", r.signCertificateSelfAdjoint);
        assertTrue("Chamber invariance must hold", r.chamberInvarianceHolds);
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
