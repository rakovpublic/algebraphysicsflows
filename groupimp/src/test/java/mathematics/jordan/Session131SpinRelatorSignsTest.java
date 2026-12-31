package mathematics.jordan;

import java.util.List;
import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session113StructuralTest.*;
import static org.junit.Assert.*;

public class Session131SpinRelatorSignsTest {
    @Test public void detectsJointObstructionAndCorrectsAnIndividuallySolvableRelator() throws Exception {
        parents();
        var s111 = m.localCarrierDescent.session111;
        var s113 = m.localCarrierDescent.session113;
        var h = new Session111SourceReduction.Step(0, 6, Rational.ONE);
        var t = new Session111SourceReduction.Step(0, 4, Rational.ONE);
        var key = "source-reduction-s111";
        var g = run(s111.reductionInputs, new Session111SourceReduction.Request(equipped, List.of(h)), key, Session111SourceReduction.Result.class);
        var opposite = run(s111.reductionInputs, new Session111SourceReduction.Request(equipped, List.of(h,h,h)), key, Session111SourceReduction.Result.class);
        var disjoint = run(s111.reductionInputs, new Session111SourceReduction.Request(equipped, List.of(t)), key, Session111SourceReduction.Result.class);
        var op = "source-spin-relator-signs-s131";
        var gs = List.of(g, opposite);
        var corrected = run(s113.relatorSignInputs, new Session131SpinRelatorSigns.Request(gs, List.of(new int[]{1,-2})), op, Session131SpinRelatorSigns.Result.class);
        assertTrue(corrected.signsExist);
        assertEquals(1, corrected.signEquationRank);
        assertEquals(1, corrected.signChanges().cardinality());
        var joint = run(s113.relatorSignInputs, new Session131SpinRelatorSigns.Request(gs, List.of(new int[]{1,-2}, new int[]{1,2})), op, Session131SpinRelatorSigns.Result.class);
        assertFalse(joint.signsExist);
        assertEquals(2, joint.obstructionRelators().cardinality());
        assertTrue(joint.relatorSigns().get(0));
        assertFalse(joint.relatorSigns().get(1));
        assertNull(joint.signChanges());
        var commutator = run(s113.relatorSignInputs, new Session131SpinRelatorSigns.Request(List.of(g, disjoint), List.of(new int[]{1,2,-1,-2})), op, Session131SpinRelatorSigns.Result.class);
        assertFalse(commutator.signsExist);
        assertTrue(commutator.obstructionRelators().get(0));
        rejects(() -> run(s113.relatorSignInputs, new Session131SpinRelatorSigns.Request(gs, List.of(new int[]{1})), op, Session131SpinRelatorSigns.Result.class),
                "every supplied relator must be identity");
    }
}
