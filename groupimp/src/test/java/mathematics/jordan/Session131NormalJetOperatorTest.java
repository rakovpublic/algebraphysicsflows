package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.util.List;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static org.junit.Assert.*;

public class Session131NormalJetOperatorTest {
    @Test public void normalAndConstantLeaksAreIndependentAndTraceIsNotEnough() {
        var m = new ConcreteMathematics();
        var s = m.localCarrierDescent.session115.session116.session117.session118.session119;
        String key = Session107TypedGraph.NODES.get("source-orbifold-parity-jets-s119-c2").algebra;
        var q = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 2), key, Session119SourceFoldJets.Result.class);
        var same = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 1), key, Session119SourceFoldJets.Result.class);
        var flip = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(-1, 1), key, Session119SourceFoldJets.Result.class);
        var trace = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 0), key, Session119SourceFoldJets.Result.class);
        String op = Session107TypedGraph.NODES.get("normal-jet-coefficient-audit-s131").algebra;
        var id = Qi.identity(q.gamma5().length);
        var odd = Session96Chirality.gamma(4);
        var zero = Qi.zero(id.length, id.length);
        var ok = Session105TypedGraph.transfer(m, s.normalJetInputs, new Session131NormalJetOperator.Request(q, same, odd, id), op, Session131NormalJetOperator.Result.class);
        var bad = Session105TypedGraph.transfer(m, s.normalJetInputs, new Session131NormalJetOperator.Request(q, same, id, odd), op, Session131NormalJetOperator.Result.class);
        var opposite = Session105TypedGraph.transfer(m, s.normalJetInputs, new Session131NormalJetOperator.Request(q, flip, id, zero), op, Session131NormalJetOperator.Result.class);
        assertTrue(ok.testedBothDegrees && ok.mapsAllJets);
        assertTrue(opposite.mapsAllJets);
        assertFalse(bad.mapsAllJets);
        assertFalse(Qi.isZero(bad.normalLeak(0)));
        assertFalse(Qi.isZero(bad.constantLeak(0)));
        var u = Qi.identity(q.inclusion(0)[0].length);
        var x = q.include(List.of(u, u, Qi.scale(u, Qi.of(2, 0))));
        var y = ok.apply(x);
        assertTrue(Qi.equal(same.trace(y), Qi.add(Qi.mul(odd, x.derivatives().get(1)), q.trace(x))));
        var d = q.differentiate(x, flip);
        assertTrue(Qi.equal(flip.trace(opposite.apply(x)), flip.trace(d)));
        rejects(() -> bad.apply(x), "verified universal target parity");
        var orderOne = same;
        var shortOnly = Session105TypedGraph.transfer(m, s.normalJetInputs, new Session131NormalJetOperator.Request(orderOne, trace, q.projector(0), zero), op, Session131NormalJetOperator.Result.class);
        var full = Session105TypedGraph.transfer(m, s.normalJetInputs, new Session131NormalJetOperator.Request(q, same, q.projector(0), zero), op, Session131NormalJetOperator.Result.class);
        assertTrue(shortOnly.mapsAllJets);
        assertFalse(shortOnly.testedBothDegrees);
        assertTrue(Qi.isZero(full.normalLeak(0)));
        assertFalse(Qi.isZero(full.normalLeak(1)));
        assertFalse(full.mapsAllJets);
    }
}
