package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session133BoundaryOverlapModificationTest {
    private static Session133BoundaryOverlapModification.Result modify(Session133BoundaryOverlapModification.Request req) {
        var r = run(owner.boundaryOverlapInputs, req, "boundary-overlap-modification-s133", Session133BoundaryOverlapModification.Result.class);
        assertSame(req.parent, r.parent);
        return r;
    }

    @Test
    public void exactBoundaryDefectAndInteriorVanishing() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = produce("boundary_test", request(g, h, certificate()));

        // Partition: vertices {0, 1, 2} in domain Omega, vertex {3} in exterior Omega^c
        boolean[] mask = new boolean[]{true, true, true, false};
        var req = new Session133BoundaryOverlapModification.Request(parent, mask);
        var r = modify(req);

        assertEquals(4, r.totalVertices);
        assertEquals(3, r.domainVertices);
        assertEquals(1, r.exteriorVertices);
        assertEquals(6, r.domainDimension);

        assertTrue("Boundary defect must match boundary-crossing hopping identically", r.defectMatchesBoundaryCrossingHopping);
        assertTrue("Interior defect must vanish identically", r.interiorDefectStrictlyZero);
        assertTrue("Defect must be localized to boundary layer", r.boundaryLayerLocalized);
    }

    @Test
    public void twoVertexPartitionAndRejections() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = produce("boundary_test_2", request(g, h, certificate()));

        // Partition: vertices {0, 1} in domain Omega, {2, 3} in exterior Omega^c
        boolean[] mask = new boolean[]{true, true, false, false};
        var req = new Session133BoundaryOverlapModification.Request(parent, mask);
        var r = modify(req);

        assertEquals(2, r.domainVertices);
        assertEquals(2, r.exteriorVertices);
        assertTrue("Boundary defect must match crossing hopping", r.defectMatchesBoundaryCrossingHopping);
        assertTrue("Interior defect must vanish identically", r.interiorDefectStrictlyZero);

        // Rejections:
        try {
            new Session133BoundaryOverlapModification.Request(null, mask);
            fail("null parent must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}

        try {
            new Session133BoundaryOverlapModification.Request(parent, new boolean[]{true, true, true, true});
            fail("all-in domain must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}

        try {
            new Session133BoundaryOverlapModification.Request(parent, new boolean[]{false, false, false, false});
            fail("all-out domain must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}
    }
}
