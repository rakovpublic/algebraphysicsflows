package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.util.List;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static org.junit.Assert.*;

public class Session131NormalJetOperatorTest {
    @Test public void twoExceptionalAdjointBlocksAtPrimalOrderTwoAreSeparatelySharp() {
        var m = new ConcreteMathematics();
        var s = m.localCarrierDescent.session115.session116.session117.session118.session119;
        String key = Session107TypedGraph.NODES.get("source-orbifold-parity-jets-s119-c2").algebra;
        var src = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 3), key, Session119SourceFoldJets.Result.class);
        var tgt = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 2), key, Session119SourceFoldJets.Result.class);
        var low = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 1), key, Session119SourceFoldJets.Result.class);
        var zero = Qi.zero(4, 4);
        var k = Qi.mul(Session96Chirality.gamma(4), src.projector(1));
        var plus = src.projector(0);
        var variableKey = Session107TypedGraph.NODES.get("variable-normal-jet-coefficient-audit-s132").algebra;
        var adjointKey = Session107TypedGraph.NODES.get("normal-jet-formal-adjoint-s132").algebra;
        for (int leakRow = 0; leakRow <= 1; leakRow++) {
            var aa = leakRow == 0 ? List.of(zero, Qi.scale(k, Qi.of(-1,0)), zero) : List.of(zero, zero, plus);
            var bb = leakRow == 0 ? List.of(k, zero, zero) : List.of(zero, zero, zero);
            var op = Session105TypedGraph.transfer(m, s.variableNormalJetInputs, new Session131NormalJetOperator.VariableRequest(src, tgt, aa, bb),
                    variableKey, Session131NormalJetOperator.VariableResult.class);
            var result = Session105TypedGraph.transfer(m, s.normalJetAdjointInputs, new Session131NormalJetOperator.AdjointRequest(op, null, tgt, low),
                    adjointKey, Session131NormalJetOperator.AdjointResult.class);
            assertTrue(op.mapsAllJets && result.frontierApplies);
            assertEquals(List.of(new Session131NormalJetOperator.LeakDegree(0,0), new Session131NormalJetOperator.LeakDegree(1,0)), result.possibleAdjointLeakage);
            for (int row = 0; row <= 1; row++) {
                for (int col = 0; col <= row + 1; col++) {
                    assertEquals(row != leakRow || col != 0, Qi.isZero(result.adjoint.leak(row,col)));
                }
            }
        }
    }

    @Test public void variableCoefficientLeakageCombinesOnlyTheSameInputDegree() {
        var m = new ConcreteMathematics();
        var s = m.localCarrierDescent.session115.session116.session117.session118.session119;
        String key = Session107TypedGraph.NODES.get("source-orbifold-parity-jets-s119-c2").algebra;
        var q = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 2), key, Session119SourceFoldJets.Result.class);
        var target = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 1), key, Session119SourceFoldJets.Result.class);
        var longSource = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 4), key, Session119SourceFoldJets.Result.class);
        var longTarget = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 3), key, Session119SourceFoldJets.Result.class);
        var id = Qi.identity(q.gamma5().length);
        var zero = Qi.zero(id.length, id.length);
        var odd = Session96Chirality.gamma(4);
        var leak = Qi.mul(odd, q.projector(1));
        String op = Session107TypedGraph.NODES.get("variable-normal-jet-coefficient-audit-s132").algebra;
        var neg = Qi.scale(leak, Qi.of(-1, 0));
        var ok = Session105TypedGraph.transfer(m, s.variableNormalJetInputs,
                new Session131NormalJetOperator.VariableRequest(q, target, List.of(zero, neg), List.of(leak, odd)), op,
                Session131NormalJetOperator.VariableResult.class);
        assertTrue(ok.mapsAllJets);
        var u = Qi.identity(q.inclusion(0)[0].length);
        var x = q.include(List.of(u, u, u));
        var y = ok.apply(x);
        assertSame(target, y.parent);
        assertTrue(Qi.isZero(target.trace(y)));
        assertTrue(Qi.equal(Qi.mul(odd, q.trace(x)), y.derivatives().get(1)));
        var bad = Session105TypedGraph.transfer(m, s.variableNormalJetInputs,
                new Session131NormalJetOperator.VariableRequest(q, target, List.of(zero, zero), List.of(leak, odd)), op,
                Session131NormalJetOperator.VariableResult.class);
        assertFalse(bad.mapsAllJets);
        assertTrue(Qi.isZero(bad.leak(1, 0)));
        assertTrue(Qi.equal(Qi.mul(leak, q.inclusion(1)), bad.leak(1, 1)));
        rejects(() -> bad.apply(x), "zero universal Leibniz leakage");
        var longResult = Session105TypedGraph.transfer(m, s.variableNormalJetInputs,
                new Session131NormalJetOperator.VariableRequest(longSource, longTarget,
                        List.of(zero, neg, zero, zero), List.of(leak, odd, zero, zero)), op,
                Session131NormalJetOperator.VariableResult.class);
        assertFalse(longResult.mapsAllJets);
        assertTrue(Qi.equal(Qi.scale(Qi.mul(leak, longSource.inclusion(3)), Qi.of(-2, 0)), longResult.leak(3, 3)));
        var trace = Session105TypedGraph.transfer(m, s.parityJetInputs, new Session119SourceFoldJets.Request(1, 0), key, Session119SourceFoldJets.Result.class);
        var plus = q.projector(0);
        var traceOnly = Session105TypedGraph.transfer(m, s.variableNormalJetInputs,
                new Session131NormalJetOperator.VariableRequest(target, trace, List.<RationalComplex[][]>of(plus), List.<RationalComplex[][]>of(zero)), op,
                Session131NormalJetOperator.VariableResult.class);
        assertTrue(traceOnly.mapsAllJets);
        assertFalse(Qi.isZero(traceOnly.standardGreenTracePairing()));
        var failsAtOne = Session105TypedGraph.transfer(m, s.variableNormalJetInputs,
                new Session131NormalJetOperator.VariableRequest(q, target, List.of(plus, zero), List.of(zero, zero)), op,
                Session131NormalJetOperator.VariableResult.class);
        assertFalse(failsAtOne.mapsAllJets);
        assertTrue(Qi.equal(Qi.mul(plus, q.inclusion(2)), failsAtOne.leak(1, 2)));
        var nonzeroSymbol = Session105TypedGraph.transfer(m, s.variableNormalJetInputs,
                new Session131NormalJetOperator.VariableRequest(q, target, List.of(odd, zero), List.of(zero, zero)), op,
                Session131NormalJetOperator.VariableResult.class);
        assertTrue(nonzeroSymbol.mapsAllJets);
        assertTrue(Qi.isZero(nonzeroSymbol.standardGreenTracePairing()));
    }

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
