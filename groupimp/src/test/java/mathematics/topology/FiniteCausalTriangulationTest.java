package mathematics.topology;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/**
 * Exact structural tests for the finite 1+1 causal triangulation.
 *
 * <p>The tests check the actual simplicial counts of the constructed complex and
 * the causal order derived from its timelike edges.  They do not assume any
 * continuum or dynamical input.</p>
 */
public final class FiniteCausalTriangulationTest {

    @Test
    public void stripCountsMatchTheTriangulationFormula() {
        FiniteCausalTriangulation triangulation = FiniteCausalTriangulation.fromLayers(new int[]{3, 3, 3});

        assertEquals(9, triangulation.vertexCount());
        assertEquals(3, triangulation.layerCount());
        assertArrayEquals(new int[]{3, 3, 3}, triangulation.volumeProfile());

        // A strip with a bottom and b top vertices has a + b - 2 triangles.
        assertEquals(2 * (3 + 3 - 2), triangulation.triangleCount());
        // Three spatial paths of two edges each.
        assertEquals(6, triangulation.spatialEdgeCount());
        // Each open strip contributes a + b - 1 timelike edges.
        assertEquals(2 * (3 + 3 - 1), triangulation.timelikeEdgeCount());
        assertEquals(triangulation.spatialEdgeCount() + triangulation.timelikeEdgeCount(),
                triangulation.edgeCount());
    }

    @Test
    public void causalOrderComesFromTimelikeEdgesOnly() {
        FiniteCausalTriangulation triangulation = FiniteCausalTriangulation.fromLayers(new int[]{3, 3});

        // Bottom vertices 0,1,2; top vertices 3,4,5.  The strip edges are
        // 0-3, 1-3, 2-3, 2-4, 2-5, so with only two layers the causal order is
        // exactly those five timelike relations.
        assertEquals(5, triangulation.causalRelationCount());
        assertEquals(5, triangulation.linkCount());
        assertEquals(0L, triangulation.chainCount(3));
        assertTrue("same-layer vertices are spacelike", !triangulation.causalSet().precedes(0, 1));
        assertTrue("a timelike strip edge is causal", triangulation.causalSet().precedes(0, 3));
    }

    @Test
    public void longerCausalChainsExistWithMoreLayers() {
        FiniteCausalTriangulation triangulation = FiniteCausalTriangulation.fromLayers(new int[]{2, 2, 2});
        assertTrue("three layers admit a causal 3-chain", triangulation.chainCount(3) > 0);
        assertTrue(triangulation.causalRelationCount() > triangulation.linkCount());
    }

    @Test
    public void equalVertexAndTriangleCountsCanHaveDifferentVolumeProfiles() {
        FiniteCausalTriangulation narrow = FiniteCausalTriangulation.fromLayers(new int[]{2, 4});
        FiniteCausalTriangulation wide = FiniteCausalTriangulation.fromLayers(new int[]{3, 3});

        assertEquals(narrow.vertexCount(), wide.vertexCount());
        assertEquals(6, narrow.vertexCount());
        assertEquals(narrow.triangleCount(), wide.triangleCount());
        assertEquals(4, narrow.triangleCount());
        assertEquals(narrow.edgeCount(), wide.edgeCount());

        assertNotEquals(java.util.Arrays.toString(narrow.canonicalVolumeProfile()),
                java.util.Arrays.toString(wide.canonicalVolumeProfile()));
        assertNotEquals(java.util.Arrays.toString(narrow.volumeProfile()),
                java.util.Arrays.toString(wide.volumeProfile()));
    }

    @Test
    public void canonicalVolumeProfileIsStableUnderTimeReversal() {
        FiniteCausalTriangulation forward = FiniteCausalTriangulation.fromLayers(new int[]{2, 3, 4});
        FiniteCausalTriangulation reversed = FiniteCausalTriangulation.fromLayers(new int[]{4, 3, 2});
        assertArrayEquals(forward.canonicalVolumeProfile(), reversed.canonicalVolumeProfile());
    }

    @Test
    public void validationRejectsTrianglesThatAreNotCausal() {
        int[] times = {0, 0, 0};
        int[][] triangle = {{0, 1, 2}};
        assertThrows(IllegalArgumentException.class, () -> FiniteCausalTriangulation.of(times, triangle));

        int[] spanning = {0, 0, 2};
        int[][] longTriangle = {{0, 1, 2}};
        assertThrows(IllegalArgumentException.class, () -> FiniteCausalTriangulation.of(spanning, longTriangle));
    }

    @Test
    public void validationRejectsRepeatedVerticesAndGaps() {
        int[] repeated = {0, 0, 1};
        int[][] triangle = {{0, 0, 2}};
        assertThrows(IllegalArgumentException.class, () -> FiniteCausalTriangulation.of(repeated, triangle));

        int[] gap = {0, 0, 2};
        int[][] validShape = {{0, 1, 2}};
        assertThrows(IllegalArgumentException.class, () -> FiniteCausalTriangulation.of(gap, validShape));
    }
}
