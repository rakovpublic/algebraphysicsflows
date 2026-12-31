package mathematics.jordan;

import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session113StructuralTest.*;
import static org.junit.Assert.*;

public class Session131OppositeLorentzTraceTest {
    @Test public void oneComplexSpinElementSeparatesOppositeSignedTraces() throws Exception {
        parents();
        var s = m.localCarrierDescent;
        var jets = s.session115.session116.session117.session118.session119;
        var w = run(s.session113.weylInputs, new Session113Lorentz.Request((Session107Operator.Frozen) equipped.audit.target.parent.lift(),
                new Session113Lorentz.Background("supplied M", "g", "o", "t", "spin")), "lorentz-weyl-dictionary-s113", Session113Lorentz.Weyl.class);
        var plus = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 0), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var minus = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(-1, 0), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var z = Qi.of(2, 1);
        RationalComplex[][] g = {{z,Qi.ZERO},{Qi.ZERO,Qi.ONE.divide(z)}};
        var key = "lorentz-signed-jet-action-s131";
        var a = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, g), key, Session131LorentzJetAction.Result.class);
        var b = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, minus, g), key, Session131LorentzJetAction.Result.class);
        var ck = "lorentz-opposite-trace-s131";
        var r = run(jets.oppositeTraceInputs, new Session131LorentzJetAction.OppositeTraceRequest(a, b), ck, Session131LorentzJetAction.OppositeTrace.class);
        assertEquals(0, r.elementLinearHomDimension);
        assertTrue(r.fullLinearHomVanishesByThisElement);
        assertTrue(Qi.equal(Qi.mul(r.antiLinear(), Qi.conj(a.block(0))), Qi.mul(b.block(0), r.antiLinear())));
        var id = Qi.identity(2);
        var ia = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, id), key, Session131LorentzJetAction.Result.class);
        var ib = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, minus, id), key, Session131LorentzJetAction.Result.class);
        var both = run(jets.oppositeTraceInputs, new Session131LorentzJetAction.OppositeTraceRequest(ia, ib), ck, Session131LorentzJetAction.OppositeTrace.class);
        assertEquals(ia.block(0).length * ib.block(0).length, both.elementLinearHomDimension);
        assertFalse(both.fullLinearHomVanishesByThisElement);
        rejects(() -> new Session131LorentzJetAction.OppositeTraceRequest(a, ib), "same actual supplied Weyl parent and Spin element");
    }
}
