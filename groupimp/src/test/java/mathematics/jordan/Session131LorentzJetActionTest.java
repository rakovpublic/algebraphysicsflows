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
