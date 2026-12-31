package mathematics.jordan;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.complex;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session113StructuralTest.run;
import static org.junit.Assert.*;

public class Session131MarkingComparisonTest {
    @Test public void actualBranchesSeparateVectorAndSpinDescent() throws Exception {
        Session113StructuralTest.parents();
        var m = Session113StructuralTest.m;
        var equipped = Session113StructuralTest.equipped;
        var s112 = m.localCarrierDescent.session112;
        var s113 = m.localCarrierDescent.session113;
        var s111 = m.localCarrierDescent.session111;
        var edge = equipped.audit.target.parent.lift().generated().parents.comparison.parents.edge;
        var input = new Session112SourceFlag.Request(edge, Session112SourceFlag.Marking.PROJECTIVE_RAYS);
        var root = run(s112.flagInputs, input, "source-a1-flag-s112", Session112SourceFlag.Flag.class);
        var source = Session111SourceInteractionTest.point(equipped.audit.admittedBasis().column(0), Qi.identity(3));
        var step = new Session111SourceReduction.Step(0, 6, Rational.ONE);
        var a = run(s111.reductionInputs, new Session111SourceReduction.Request(source, List.of()),
                "source-reduction-s111", Session111SourceReduction.Result.class);
        var b = run(s111.reductionInputs, new Session111SourceReduction.Request(source, List.of(step)),
                "source-reduction-s111", Session111SourceReduction.Result.class);
        var c = run(s111.reductionInputs, new Session111SourceReduction.Request(b, List.of(step)),
                "source-reduction-s111", Session111SourceReduction.Result.class);
        var fa = run(s112.arrowInputs, new Session112SourceFlag.ArrowRequest(root, a),
                "source-a1-arrow-s112", Session112SourceFlag.Flag.class);
        var fb = run(s112.arrowInputs, new Session112SourceFlag.ArrowRequest(root, b),
                "source-a1-arrow-s112", Session112SourceFlag.Flag.class);
        var fc = run(s112.arrowInputs, new Session112SourceFlag.ArrowRequest(fb, c),
                "source-a1-arrow-s112", Session112SourceFlag.Flag.class);
        var key = "source-marking-compare-s131";
        var central = run(s113.markingComparisonInputs, new Session131MarkingComparison.Request(fa, fc),
                key, Session131MarkingComparison.Result.class);
        assertSame(root, central.parents.root);
        assertTrue(central.sameVectorTransport);
        assertFalse(central.sameSpinTransport);
        assertFalse(central.sameEquippedTransport);
        assertTrue(central.sameAnnihilatorFlag);
        assertTrue(central.sameProjectiveMarks);
        assertFalse(central.sameExactMarks);
        for (var multiplier : central.rayMultipliers()) assertEquals(Qi.ONE.negate(), multiplier);
        assertEquals(a.frame.left().size(), central.leftSquares);
        assertEquals(a.frame.right().size(), central.rightSquares);
        assertEquals(a.rawFamily().size(), central.familySquares);
        var moving = run(s113.markingComparisonInputs, new Session131MarkingComparison.Request(fa, fb),
                key, Session131MarkingComparison.Result.class);
        assertFalse(moving.sameVectorTransport);
        assertFalse(moving.sameProjectiveMarks);
        var same = run(s113.markingComparisonInputs, new Session131MarkingComparison.Request(fc, fc),
                key, Session131MarkingComparison.Result.class);
        assertTrue(same.sameSpinTransport && same.sameEquippedTransport && same.sameExactMarks);
        var unrelatedRoot = Session112SourceFlag.construct(input);
        var unrelated = Session112SourceFlag.transport(new Session112SourceFlag.ArrowRequest(unrelatedRoot, a));
        rejects(() -> new Session131MarkingComparison.Request(fa, unrelated), "same actual marking root");
        var export = System.getProperty("s131.markingExport");
        if (export != null) {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("stepFullSpin", complex(b.incomingCliffordSpin()));
            data.put("centralRelativeSpin", complex(central.relativeSpin()));
            data.put("centralRelativeEquipped", complex(central.relativeEquipped()));
            data.put("centralRelativeVector", Session107ConstructionTest.matrix(central.relativeVector()));
            data.put("markA", complex(marks(fa)));
            data.put("markB", complex(marks(fb)));
            data.put("markC", complex(marks(fc)));
            data.put("movingSpin", complex(moving.relativeSpin()));
            Files.writeString(Path.of(export), Session111TargetGradesTest.json(data));
        }
    }

    @Test public void representativeChangeDoesNotRestartOrExtendSourceTransport() throws Exception {
        Session113StructuralTest.parents();
        var m=Session113StructuralTest.m;
        var equipped=Session113StructuralTest.equipped;
        var s112=m.localCarrierDescent.session112;
        var s111=m.localCarrierDescent.session111;
        var edge=equipped.audit.target.parent.lift().generated().parents.comparison.parents.edge;
        var root=run(s112.flagInputs,new Session112SourceFlag.Request(edge,Session112SourceFlag.Marking.PROJECTIVE_RAYS),
                "source-a1-flag-s112",Session112SourceFlag.Flag.class);
        var source=Session111SourceInteractionTest.point(equipped.audit.admittedBasis().column(0),Qi.identity(3));
        var step=new Session111SourceReduction.Step(0,6,Rational.ONE);
        var a=run(s111.reductionInputs,new Session111SourceReduction.Request(source,List.of(step)),
                "source-reduction-s111",Session111SourceReduction.Result.class);
        var b=run(s111.reductionInputs,new Session111SourceReduction.Request(a,List.of(step)),
                "source-reduction-s111",Session111SourceReduction.Result.class);
        var moved=run(s112.arrowInputs,new Session112SourceFlag.ArrowRequest(root,a),"source-a1-arrow-s112",Session112SourceFlag.Flag.class);
        var exactCopy=Session112SourceFlag.representative(moved,Qi.ONE,Qi.ONE,Qi.ZERO);
        assertSame(moved,exactCopy.previous);
        assertTrue(Qi.equal(marks(moved),marks(exactCopy)));
        rejects(()->new Session112SourceFlag.ArrowRequest(exactCopy,a),"representative comparison");
        rejects(()->new Session112SourceFlag.ArrowRequest(exactCopy,b),"representative comparison");
        var rootCopy=Session112SourceFlag.representative(root,Qi.ONE,Qi.ONE,Qi.ZERO);
        rejects(()->new Session112SourceFlag.ArrowRequest(rootCopy,a),"representative comparison");
        var accepted=run(s112.arrowInputs,new Session112SourceFlag.ArrowRequest(moved,b),"source-a1-arrow-s112",Session112SourceFlag.Flag.class);
        assertSame(moved,accepted.previous);
        assertSame(b,accepted.sourceArrow);
    }

    static mathematics.numbers.RationalComplex[][] marks(Session112SourceFlag.Flag f) {
        return new mathematics.numbers.RationalComplex[][] {Session88Clifford.even(f.first()),
                Session88Clifford.even(f.originalSecond()), Session88Clifford.even(f.orthogonalSecond())};
    }
}
