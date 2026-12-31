package mathematics.jordan;

import java.util.List;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session113StructuralTest.*;
import static org.junit.Assert.*;

public class Session131LorentzJetActionTest {
    private static void sameJet(Session119SourceFoldJets.Jet a, Session119SourceFoldJets.Jet b) {
        assertSame(a.parent, b.parent);
        for (int i = 0; i < a.derivatives().size(); i++) assertTrue(Qi.equal(a.derivatives().get(i), b.derivatives().get(i)));
    }
    @Test public void normalJetSpinFrameTransportsMetricAndOwnedGreenTrace() throws Exception {
        parents();
        var s = m.localCarrierDescent;
        var jets = s.session115.session116.session117.session118.session119;
        var w = run(s.session113.weylInputs, new Session113Lorentz.Request((Session107Operator.Frozen) equipped.audit.target.parent.lift(),
                new Session113Lorentz.Background("supplied M", "g", "o", "t", "spin")), "lorentz-weyl-dictionary-s113", Session113Lorentz.Weyl.class);
        var source = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 1), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var target = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 0), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var other = Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(1, 0));
        RationalComplex[][] g = {{Qi.of(2,0), Qi.I},{Qi.ZERO, Qi.of(Rational.of(1,2))}};
        var a = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, source, g), "lorentz-signed-jet-action-s131", Session131LorentzJetAction.Result.class);
        var b = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, target, g), "lorentz-signed-jet-action-s131", Session131LorentzJetAction.Result.class);
        var wrong = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, other, g), "lorentz-signed-jet-action-s131", Session131LorentzJetAction.Result.class);
        var valueBlock = Qi.zero(2, 2);
        valueBlock[1][0] = Qi.ONE;
        var value = Qi.mul(source.inclusion(0), Qi.mul(valueBlock, source.retraction(0)));
        var q = run(jets.variableNormalJetInputs, new Session131NormalJetOperator.VariableRequest(source, target,
                List.<RationalComplex[][]>of(source.projector(0)), List.<RationalComplex[][]>of(value)),
                "variable-normal-jet-coefficient-audit-s132", Session131NormalJetOperator.VariableResult.class);
        var frame = run(jets.normalJetFrameInputs, new Session131NormalJetOperator.FrameRequest(q, a, b),
                "normal-jet-spin-frame-transport-s132", Session131NormalJetOperator.FrameResult.class);
        assertTrue(q.mapsAllJets && frame.transformed.mapsAllJets);
        assertFalse(Qi.equal(frame.transportedMetric(), Qi.identity(4)));
        assertFalse(Qi.isZero(q.standardGreenTracePairing()));
        assertFalse(Qi.equal(q.standardGreenTracePairing(), frame.pulledBackUntransportedMetricPairing()));
        var x = source.include(List.of(Qi.identity(2), g));
        sameJet(b.apply(q.apply(x)), frame.transformed.apply(a.apply(x)));
        rejects(() -> new Session131NormalJetOperator.FrameRequest(q, a, wrong), "same actual operator endpoints");

        var longSource = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 2), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var longLift = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, longSource, g), "lorentz-signed-jet-action-s131", Session131LorentzJetAction.Result.class);
        var odd = Session96Chirality.gamma(4);
        var k = Qi.mul(odd, longSource.projector(1));
        var zero = Qi.zero(4, 4);
        var primal = run(jets.variableNormalJetInputs, new Session131NormalJetOperator.VariableRequest(longSource, source,
                List.of(odd, Qi.scale(k, Qi.of(-1, 0))), List.of(k, zero)),
                "variable-normal-jet-coefficient-audit-s132", Session131NormalJetOperator.VariableResult.class);
        var primalFrame = run(jets.normalJetFrameInputs, new Session131NormalJetOperator.FrameRequest(primal, longLift, a),
                "normal-jet-spin-frame-transport-s132", Session131NormalJetOperator.FrameResult.class);
        var formal = run(jets.normalJetAdjointInputs, new Session131NormalJetOperator.AdjointRequest(primal, primalFrame, source, target),
                "normal-jet-formal-adjoint-s132", Session131NormalJetOperator.AdjointResult.class);
        assertTrue(primal.mapsAllJets);
        assertTrue(Qi.isZero(primal.standardGreenTracePairing()));
        assertFalse(formal.standardAdjoint.mapsAllJets);
        assertFalse(formal.adjoint.mapsAllJets);
        assertTrue(Qi.equal(Qi.scale(Qi.mul(Qi.adjoint(k), source.inclusion(0)), Qi.of(2,0)), formal.standardAdjoint.leak(0,0)));
        assertTrue(Qi.isZero(formal.standardAdjoint.leak(0,1)));
        rejects(() -> new Session131NormalJetOperator.AdjointRequest(primal, frame, source, target), "swapped signed adjoint");
    }

    @Test public void actualInternalJAndOrdinaryChargeDistinguishProductAndFoldParity() throws Exception {
        parents();
        var s = m.localCarrierDescent;
        var jets = s.session115.session116.session117.session118.session119;
        var w = run(s.session113.weylInputs, new Session113Lorentz.Request((Session107Operator.Frozen) equipped.audit.target.parent.lift(),
                new Session113Lorentz.Background("supplied M", "g", "o", "t", "spin")), "lorentz-weyl-dictionary-s113", Session113Lorentz.Weyl.class);
        var jet = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 1), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var f = run(jets.factoredRealityInputs, new Session131LorentzJetAction.FactoredRealityRequest(w, jet),
                "lorentz-factored-jet-reality-s132", Session131LorentzJetAction.FactoredReality.class);
        assertEquals(1, f.chargeSquare);
        assertTrue(f.internalPlus > 0 && f.internalPlus == f.internalMinus);
        var gauge = run(jets.factoredRealities, f, "lorentz-factored-jet-gauge-reality-s132", Session131LorentzJetAction.FactoredGaugeReality.class);
        assertTrue(gauge.realSpanDimension > 0);
        assertEquals(gauge.realSpanDimension, gauge.complexSpanDimension);
        for (int degree = 0; degree <= 1; degree++) {
            var i = jet.inclusion(degree);
            RationalComplex[][] x = null;
            for (int column = 0; column < f.internalDimension; column++) {
                var sample = Qi.zero(i.length, f.internalDimension);
                for (int row = 0; row < i.length; row++) sample[row][column] = i[row][0];
                var cut = f.project(degree, 1, true, sample);
                if (!Qi.isZero(gauge.apply(0, false, cut))) { x = cut; break; }
            }
            assertNotNull(x);
            var conjugate = f.charge(x);
            assertTrue(Qi.equal(x, f.project(degree, 1, false, x)));
            assertTrue(Qi.isZero(f.project(degree, 1, false, conjugate)));
            assertTrue(Qi.equal(conjugate, f.project(degree, -1, false, conjugate)));
            assertTrue(Qi.equal(conjugate, f.project(degree, 1, true, conjugate)));
            var real = Qi.add(x, conjugate);
            assertFalse(Qi.isZero(real));
            assertTrue(Qi.equal(real, f.charge(real)));
            assertTrue(Qi.equal(real, f.project(degree, 1, true, real)));
            assertEquals(0, f.fixedRealDimension(degree, 1, false));
            assertEquals(i[0].length * f.internalDimension, f.fixedRealDimension(degree, 1, true));
            var gauged = gauge.apply(0, false, real);
            var imaginary = gauge.apply(0, true, real);
            assertFalse(Qi.isZero(gauged));
            assertTrue(Qi.equal(gauged, f.charge(gauged)));
            assertTrue(Qi.equal(imaginary, f.project(degree, 1, true, imaginary)));
            assertTrue(Qi.equal(Qi.scale(imaginary,Qi.of(-1,0)), f.charge(imaginary)));
        }
    }

    @Test public void movingOrdinarySpinFrameHasSharpOddDerivativeCut() throws Exception {
        parents();
        var s = m.localCarrierDescent;
        var jets = s.session115.session116.session117.session118.session119;
        var w = run(s.session113.weylInputs, new Session113Lorentz.Request((Session107Operator.Frozen) equipped.audit.target.parent.lift(),
                new Session113Lorentz.Background("supplied M", "g", "o", "t", "spin")), "lorentz-weyl-dictionary-s113", Session113Lorentz.Weyl.class);
        var owner = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 2), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var one = Qi.identity(2);
        var zero = Qi.zero(2,2);
        var n = Qi.zero(2,2);
        n[0][1] = Qi.I;
        var value = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, owner, one), "lorentz-signed-jet-action-s131", Session131LorentzJetAction.Result.class);
        var key = "lorentz-moving-spin-frame-jet-s132";
        var even = run(jets.movingSpinFrameInputs, new Session131LorentzJetAction.MovingFrameRequest(value, List.of(zero, Qi.scale(n,Qi.of(2,0)))),
                key, Session131LorentzJetAction.MovingFrame.class);
        var odd = run(jets.movingSpinFrameInputs, new Session131LorentzJetAction.MovingFrameRequest(value, List.of(n, zero)),
                key, Session131LorentzJetAction.MovingFrame.class);
        assertTrue(even.preservesSignedJets);
        assertEquals(-1, even.firstLeakDegree);
        assertFalse(odd.preservesSignedJets);
        assertEquals(1, odd.firstLeakDegree);
        var x = owner.include(List.of(one,zero,zero));
        var y = even.apply(x);
        var expected = Qi.mul(Qi.scale(Qi.sub(w.spinLift(Qi.add(one,n)),Qi.identity(4)),Qi.of(2,0)),owner.trace(x));
        assertFalse(Qi.isZero(expected));
        assertTrue(Qi.equal(expected,y.derivatives().get(2)));
        rejects(() -> odd.apply(x), "admitted moving Spin frame");
        rejects(() -> Session131LorentzJetAction.constructMovingFrame(new Session131LorentzJetAction.MovingFrameRequest(value, List.of(one,zero))),
                "determinant one through the tested jet order");
        var target = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 1), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var targetValue = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, target, one), "lorentz-signed-jet-action-s131", Session131LorentzJetAction.Result.class);
        var targetFrame = run(jets.movingSpinFrameInputs,
                new Session131LorentzJetAction.MovingFrameRequest(targetValue,List.<RationalComplex[][]>of(zero)), key, Session131LorentzJetAction.MovingFrame.class);
        var symbol = Session96Chirality.gamma(4);
        var z4 = Qi.zero(4,4);
        var operator = run(jets.variableNormalJetInputs, new Session131NormalJetOperator.VariableRequest(owner,target,List.of(symbol,z4),List.of(z4,z4)),
                "variable-normal-jet-coefficient-audit-s132",Session131NormalJetOperator.VariableResult.class);
        var move = run(jets.movingOperatorFrameInputs, new Session131NormalJetOperator.MovingOperatorFrameRequest(operator,even,targetFrame),
                "normal-jet-moving-frame-transport-s132",Session131NormalJetOperator.MovingOperatorFrame.class);
        assertTrue(operator.mapsAllJets && move.transformed.mapsAllJets);
        assertTrue(Qi.isZero(move.frameCorrection(0)));
        assertTrue(Qi.equal(move.frameCorrection(1),Qi.mul(symbol,even.ordinaryDerivative(2))));
        assertFalse(Qi.isZero(operator.apply(y).derivatives().get(1)));
        sameJet(move.transformed.apply(y),targetFrame.apply(operator.apply(x)));
        assertTrue(Qi.isZero(move.transformed.apply(y).derivatives().get(1)));
        rejects(() -> new Session131NormalJetOperator.MovingOperatorFrameRequest(operator,odd,targetFrame), "same admitted moving Spin frame");
    }

    @Test public void genuineComplexSpinActionCommutesWithChargeAndDerivativeNaturality() throws Exception {
        parents();
        var s = m.localCarrierDescent;
        var jets = s.session115.session116.session117.session118.session119;
        var w = run(s.session113.weylInputs, new Session113Lorentz.Request((Session107Operator.Frozen) equipped.audit.target.parent.lift(),
                new Session113Lorentz.Background("supplied M", "g", "o", "t", "spin")), "lorentz-weyl-dictionary-s113", Session113Lorentz.Weyl.class);
        var plus = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 2), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var minus = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(-1, 2), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var derivative = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(-1, 1), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        RationalComplex[][] g = {{Qi.of(2,0), Qi.I},{Qi.ZERO, Qi.of(Rational.of(1,2))}};
        RationalComplex[][] h = {{Qi.ONE, Qi.ZERO},{Qi.I, Qi.ONE}};
        var key = "lorentz-signed-jet-action-s131";
        var ga = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, g), key, Session131LorentzJetAction.Result.class);
        var ha = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, h), key, Session131LorentzJetAction.Result.class);
        var ba = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, Qi.mul(h,g)), key, Session131LorentzJetAction.Result.class);
        var gm = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, minus, g), key, Session131LorentzJetAction.Result.class);
        var gd = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, derivative, g), key, Session131LorentzJetAction.Result.class);
        var x = plus.include(List.of(Qi.identity(2), g, h));
        var gx = ga.apply(x);
        assertFalse(Qi.equal(ga.spin(), Qi.adjoint(Session107Effective.inverse(ga.spin()))));
        sameJet(ha.apply(gx), ba.apply(x));
        sameJet(gm.apply(ga.charge(x, minus)), ga.charge(gx, minus));
        sameJet(gm.charge(ga.charge(x, minus), plus), x);
        sameJet(plus.differentiate(gx, derivative), gd.apply(plus.differentiate(x, derivative)));
        sameJet(derivative.zeroTracePrimitive(gd.apply(plus.differentiate(x, derivative)), plus),
                ga.apply(derivative.zeroTracePrimitive(plus.differentiate(x, derivative), plus)));
        assertTrue(Qi.equal(plus.trace(gx), Qi.mul(ga.spin(), plus.trace(x))));
        assertTrue(Qi.equal(plus.coordinates(gx).get(1), Qi.mul(ga.block(1), g)));
        rejects(() -> ga.charge(x, plus), "opposite-sign");
        rejects(() -> gm.apply(x), "identical actual signed jet parent");
    }
}
