package mathematics.jordan;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.complex;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session115TransportTest.*;
import static org.junit.Assert.*;

public class Session131PairComparisonTest {
    private static Session131PairComparison.Result compare(List<Session115PairTransport.Arrow> a,
            List<Session115PairTransport.Arrow> b) {
        return run(m.localCarrierDescent.session115.relativePairInputs,
                new Session131PairComparison.Request(a, b), "source-pair-relative-s131", Session131PairComparison.Result.class);
    }
    @Test public void suppliedLineAndDualsComposeWithoutIdentifyingExactMarks() throws Exception {
        Session115TransportTest.parents();
        var id = arrow(root, reduction(new Session111SourceReduction.Request(equipped, List.of())));
        var half = new Session111SourceReduction.Step(0, 6, Rational.ONE);
        var a = arrow(root, reduction(new Session111SourceReduction.Request(equipped, List.of(half))));
        var b = arrow(a.target, reduction(new Session111SourceReduction.Request(a.parents.sourceArrow, List.of(half))));
        var aPath = List.of(id);
        var bPath = List.of(a);
        var cPath = List.of(a, b);
        var ab = compare(aPath, bPath);
        var bc = compare(bPath, cPath);
        var ac = compare(aPath, cPath);
        assertTrue(ac.marks.sameVectorTransport && ac.marks.sameProjectiveMarks);
        assertFalse(ac.marks.sameExactMarks);
        assertTrue(Qi.equal(ac.marks.relativeSpin(), Qi.scale(Qi.identity(ac.marks.relativeSpin().length), Qi.ONE.negate())));
        assertTrue(Qi.equal(ac.creator(), Qi.identity(ac.creator().length)));
        assertTrue(Qi.equal(ac.adaptedSpin(), Qi.identity(ac.adaptedSpin().length)));
        assertEquals(Qi.ONE, ac.determinantLine);
        assertFalse(ab.marks.sameVectorTransport);
        assertTrue(Qi.equal(Qi.mul(bc.creator(), ab.creator()), ac.creator()));
        assertTrue(Qi.equal(Qi.mul(bc.adaptedSpin(), ab.adaptedSpin()), ac.adaptedSpin()));
        assertEquals(bc.determinantLine.multiply(ab.determinantLine), ac.determinantLine);
        for (int k = 0; k < ac.sectors().size(); k++) {
            assertTrue(Qi.equal(Qi.mul(bc.sectors().get(k), ab.sectors().get(k)), ac.sectors().get(k)));
            assertTrue(Qi.equal(Qi.mul(bc.covectors().get(k), ab.covectors().get(k)), ac.covectors().get(k)));
        }
        var copiedRoot = Session114SourcePairStandardModel.pair(root.parents);
        var wrongRoot = arrow(copiedRoot, id.parents.sourceArrow);
        rejects(() -> new Session131PairComparison.Request(aPath, List.of(wrongRoot)), "same actual pair root");
        rejects(() -> new Session131PairComparison.Request(aPath, List.of(id, b)), "identical actual internal endpoints");
        String export = System.getProperty("s131.relativePairExport");
        if (export != null) {
            var out = new LinkedHashMap<String, Object>();
            for (var e : List.of(ab, bc, ac)) {
                var data = new LinkedHashMap<String, Object>();
                data.put("spin", complex(e.marks.relativeSpin()));
                data.put("creator", complex(e.creator()));
                data.put("adapted", complex(e.adaptedSpin()));
                data.put("determinant", complex(new mathematics.numbers.RationalComplex[][]{{e.determinantLine}}));
                data.put("sectors", mats(e.sectors()));
                data.put("duals", mats(e.covectors()));
                out.put(e == ab ? "ab" : e == bc ? "bc" : "ac", data);
            }
            Files.writeString(Path.of(export), Session111TargetGradesTest.json(out));
        }
    }
}
