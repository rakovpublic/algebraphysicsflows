package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session133GinspargWilsonSpectralPairingTest {
    private static Session133GinspargWilsonSpectralPairing.Result pair(Session122OverlapSource.Result parent) {
        var r = run(owner.overlaps, parent, "ginsparg-wilson-spectral-pairing-s133", Session133GinspargWilsonSpectralPairing.Result.class);
        assertSame(parent, r.parent);
        return r;
    }

    @Test
    public void zeroModePreservationAndNonZeroModePairing() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = run(owner.overlapInputs, request(g, h, certificate()), "certified-source-overlap-s122", Session122OverlapSource.Result.class);
        var r = pair(parent);

        assertEquals(parent.dimension, r.dimension);
        assertEquals(parent.zeroModes, r.zeroModes);
        assertEquals(parent.dimension - parent.zeroModes, r.nonZeroModes);
        assertEquals(parent.index, r.index);

        System.out.println("TEST TRACES: dim=" + r.dimension + " zero=" + r.zeroModes + " index=" + r.index
                + " tr(g)=" + r.traceGamma + " tr(ghat)=" + r.traceHatGamma
                + " tr(zero)=" + r.traceZeroGamma + " tr(nonZero_g)=" + r.traceNonZeroGamma
                + " tr(nonZero_ghat)=" + r.traceNonZeroHatGamma);
        assertTrue("Zero mode preservation must hold on ker(D)", r.zeroModePreservationHolds);
        if (r.traceGamma.equals(Qi.ZERO)) {
            assertEquals("Tr_range(gamma)=-index", Qi.of(r.index.negate()), r.traceNonZeroGamma);
            assertEquals("Tr_range(ghat)=+index", Qi.of(r.index), r.traceNonZeroHatGamma);
        }
        assertTrue("Non-zero mode trace sum Tr(gamma + ghat) must vanish", r.nonZeroTraceSumIsZero);
        assertTrue("Non-zero chiral pairing D ghat + gamma D = 0 must hold", r.nonZeroChiralPairingHolds);
        assertTrue("Total trace index relation Tr(gamma + ghat) = 2 index(D) must hold", r.totalTraceIndexRelationHolds);
    }

    @Test
    public void controlledZeroModesAndIndexScan() {
        init();
        int n = 2 * source.vertices;
        for (int k = 0; k < 3; k++) {
            var h = Qi.scale(Qi.identity(n), Rational.of(2));
            for (int i = 0; i < 2 * k; i++) h[i][i] = Qi.of(-2, 0);
            var parent = produce("pairing_control_" + k, request(Qi.identity(n), h, certificate()));
            var r = pair(parent);

            assertEquals(2 * k, r.zeroModes);
            assertEquals(Rational.of(2 * k), r.index);
            assertTrue("Zero modes preserved for k=" + k, r.zeroModePreservationHolds);
            assertTrue("Non-zero trace sum vanishes for k=" + k, r.nonZeroTraceSumIsZero);
            assertTrue("Chiral pairing holds for k=" + k, r.nonZeroChiralPairingHolds);
            assertTrue("Total trace relation holds for k=" + k, r.totalTraceIndexRelationHolds);
        }
    }

    @Test
    public void tracelessGradingWithNonzeroIndexHasOppositeNonzeroTraces() {
        init();
        int n = 2 * source.vertices;
        var h = Qi.scale(Qi.identity(n), Rational.of(-2));
        var parent = produce("traceless_nonzero_index_control", request(grading(n), h, certificate()));
        var r = pair(parent);
        assertEquals(Qi.ZERO, r.traceGamma);
        assertTrue(r.index.signum() > 0);
        assertEquals(n / 2, r.zeroModes);
        assertEquals(Qi.of(r.index.negate()), r.traceNonZeroGamma);
        assertEquals(Qi.of(r.index), r.traceNonZeroHatGamma);
        assertFalse("nonzero index forbids separate cancellation", r.nonZeroTraceGammaIsZero);
        assertFalse("nonzero index forbids separate cancellation", r.nonZeroTraceHatGammaIsZero);
        assertTrue(r.nonZeroTraceSumIsZero);
        assertTrue(r.nonZeroChiralPairingHolds);
    }

    @Test
    public void typedGraphReachabilityAndRejections() {
        assertNotNull(Session107TypedGraph.NODES.get("ginsparg-wilson-spectral-pairing-s133"));

        try {
            Session133GinspargWilsonSpectralPairing.construct(null);
            fail("null parent must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}
    }
}
