package mathematics.jordan;

import org.junit.Test;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session133BulkFoldedOverlapComparisonTest {
    private static Session133BulkFoldedOverlapComparison.Result compare(Session122OverlapSource.Result parent) {
        var r = run(owner.overlaps, parent, "bulk-folded-overlap-comparison-s133", Session133BulkFoldedOverlapComparison.Result.class);
        assertSame(parent, r.parent);
        return r;
    }

    @Test
    public void exactBulkFoldedIsomorphismAndTrace() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = produce("bulk_folded_test", request(g, h, certificate()));
        var r = compare(parent);

        assertEquals(parent.dimension, r.bulkDimension);
        assertEquals(source.vertices, r.bulkVertices);
        assertEquals(source.vertices / 2, r.foldedVertices);
        assertEquals(2, r.blockSize);

        assertTrue("Unitary equivalence must hold identically", r.unitaryEquivalenceHolds);
        assertTrue("Folded Ginsparg-Wilson must hold identically", r.foldedGinspargWilsonHolds);
        assertTrue("Trace must be invariant under folding", r.tracePreserved);
        assertTrue("Modified grading must intertwine", r.modifiedGradingIntertwined);
        assertTrue(r.coordinateEquivalenceOnly);
        assertFalse("No native CCDR fold producer was supplied", r.physicalFoldDerived);
        assertFalse("Permutation cannot isolate a physical chiral boundary branch", r.boundaryBranchIsolated);
    }

    @Test
    public void typedGraphReachabilityAndRejections() {
        assertNotNull(Session107TypedGraph.NODES.get("bulk-folded-overlap-comparison-s133"));

        try {
            Session133BulkFoldedOverlapComparison.construct(null);
            fail("null parent must fail");
        } catch (mathematics.core.MathFailure | IllegalArgumentException expected) {}
    }
}
