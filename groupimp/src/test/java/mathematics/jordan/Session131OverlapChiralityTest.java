package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122OverlapSourceTest.*;
import static org.junit.Assert.*;

public class Session131OverlapChiralityTest {
    private static Session131OverlapChirality.Result compare(Session122OverlapSource.Result parent) {
        var r = run(owner.overlaps, parent, "overlap-coefficient-chirality-s131", Session131OverlapChirality.Result.class);
        assertSame(parent, r.parent);
        return r;
    }
    @Test public void exactCutoffDefectAndItsWeightedFrameNaturality() {
        init();
        int n = 2 * source.vertices;
        var g = grading(n);
        var h = hamiltonian(n);
        var parent = run(owner.overlapInputs, request(g, h, certificate()), "certified-source-overlap-s122", Session122OverlapSource.Result.class);
        var r = compare(parent);
        assertTrue(r.cutoffRank > 0 && r.cutoffRank < n);
        var frames = frames(2, false);
        var movedParent = run(owner.overlapTransports, new Session122OverlapSource.TransportRequest(parent, frames),
                "certified-overlap-frame-s122", Session122OverlapSource.Result.class);
        var moved = compare(movedParent);
        assertEquals(r.cutoffPlus, moved.cutoffPlus);
        assertEquals(r.cutoffMinus, moved.cutoffMinus);
        var t = Session122OverlapSource.local(frames, source.vertices, 2);
        var ti = Session107Effective.inverse(t);
        eq(moved.cutoffProjector(), Qi.mul(ti, Qi.mul(r.cutoffProjector(), t)));
        eq(moved.comparison(), Qi.mul(ti, Qi.mul(r.comparison(), t)));
        eq(moved.inverseOnComplement(), Qi.mul(ti, Qi.mul(r.inverseOnComplement(), t)));
        var allCutoff = compare(run(owner.overlapInputs, request(Qi.identity(n), Qi.scale(Qi.identity(n), Rational.of(2)), certificate()),
                "certified-source-overlap-s122", Session122OverlapSource.Result.class));
        assertEquals(n, allCutoff.cutoffPlus);
        assertEquals(0, allCutoff.cutoffMinus);
        assertFalse(allCutoff.equalGradingMultiplicities);
        eq(allCutoff.comparison(), Qi.zero(n, n));
        var nonsingular = compare(run(owner.overlapInputs, request(g, Qi.scale(g, Rational.of(-2)), certificate()),
                "certified-source-overlap-s122", Session122OverlapSource.Result.class));
        assertEquals(0, nonsingular.cutoffRank);
        assertTrue(nonsingular.equalGradingMultiplicities);
        eq(nonsingular.inverseOnComplement(), Qi.identity(n));
    }
}
