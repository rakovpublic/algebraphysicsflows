package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session133OrdinaryLatticeChiralityTest {
    private static Session133OrdinaryLatticeChirality.Result compare(Session122OverlapSource.Result parent) {
        var r = run(owner.overlaps, parent, "ordinary-lattice-chirality-s133", Session133OrdinaryLatticeChirality.Result.class);
        assertSame(parent, r.parent);
        return r;
    }

    @Test
    public void exactOrdinaryVsLatticeChiralityComparisonAndOffDiagonalAction() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = run(owner.overlapInputs, request(g, h, certificate()), "certified-source-overlap-s122", Session122OverlapSource.Result.class);
        var r = compare(parent);

        assertEquals(parent.dimension, r.dimension);
        assertEquals(parent.zeroModes, r.zeroModes);
        assertEquals(parent.index, r.index);
        assertTrue("Zero mode agreement must hold on ker(D)", r.zeroModeAgreement);
        assertTrue("Modified chiral action must be strictly off-diagonal", r.modifiedChiralActionOffDiagonal);
        assertTrue("Ordinary chiral action must exhibit non-vanishing leakage", r.ordinaryChiralActionHasLeakage);
        assertTrue("Modified scalar mass intertwiner must hold", r.modifiedScalarIntertwinerHolds);
        assertTrue("Index trace relation Tr(ghat - g) = -2 index(D) must hold", r.indexTraceRelationHolds);

        // Explicit check on ordinary leakage: (P_L D P_L + P_R D P_R) == (a/2) g D g D
        var leak = r.ordinaryChiralLeakage();
        assertFalse("Leakage matrix must be non-zero for positive spacing", Qi.isZero(leak));
        var expectedLeak = Qi.scale(Qi.mul(g, Qi.mul(parent.operator(), Qi.mul(g, parent.operator()))), parent.parents.spacing.multiply(Rational.of(1, 2)));
        eq(leak, expectedLeak);
    }

    @Test
    public void frameNaturalityOfChiralityComparison() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = run(owner.overlapInputs, request(g, h, certificate()), "certified-source-overlap-s122", Session122OverlapSource.Result.class);
        var r = compare(parent);

        var frames = frames(2, false);
        var movedParent = run(owner.overlapTransports, new Session122OverlapSource.TransportRequest(parent, frames),
                "certified-overlap-frame-s122", Session122OverlapSource.Result.class);
        var moved = compare(movedParent);

        assertEquals(r.index, moved.index);
        assertEquals(r.zeroModes, moved.zeroModes);
        assertTrue(moved.zeroModeAgreement);
        assertTrue(moved.modifiedChiralActionOffDiagonal);
        assertTrue(moved.ordinaryChiralActionHasLeakage);
        assertTrue(moved.modifiedScalarIntertwinerHolds);
        assertTrue(moved.indexTraceRelationHolds);

        var t = Session122OverlapSource.local(frames, source.vertices, 2);
        var ti = Session107Effective.inverse(t);
        eq(moved.ordinaryChiralLeakage(), Qi.mul(ti, Qi.mul(r.ordinaryChiralLeakage(), t)));
        eq(moved.modifiedChiralDifference(), Qi.mul(ti, Qi.mul(r.modifiedChiralDifference(), t)));
    }

    @Test
    public void typedGraphNodeAndDefensiveCopies() {
        init();
        assertNotNull(Session107TypedGraph.NODES.get("ordinary-lattice-chirality-s133"));
        int n = 2 * source.vertices;
        var parent = run(owner.overlapInputs, request(grading(n), hamiltonian(n), certificate()), "certified-source-overlap-s122", Session122OverlapSource.Result.class);
        var r = compare(parent);

        var l1 = r.ordinaryChiralLeakage();
        l1[0][0] = Qi.of(999, 999);
        assertNotEquals(l1[0][0], r.ordinaryChiralLeakage()[0][0]);

        var d1 = r.modifiedChiralDifference();
        d1[0][0] = Qi.of(888, 888);
        assertNotEquals(d1[0][0], r.modifiedChiralDifference()[0][0]);

        reject(() -> Session133OrdinaryLatticeChirality.construct(null));
    }
}
