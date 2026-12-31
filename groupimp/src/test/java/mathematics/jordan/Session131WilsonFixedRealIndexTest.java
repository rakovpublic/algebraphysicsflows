package mathematics.jordan;

import java.util.List;
import mathematics.linear.FiniteGroup;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static org.junit.Assert.*;

public class Session131WilsonFixedRealIndexTest {
    @Test public void actualNonunitaryComplexFrameDescentPreservesWeightedIndexAndRejectsNonrealLinks() {
        init();
        var initial = produce("twisted_real_connection", request(source,1,1,Rational.ONE));
        var transformed = run(owner.connectionTransports, new Session122ConnectionWilson.TransportRequest(initial, Session122OverlapSourceTest.frames(2,false)),
                "source-edge-wilson-frame-s122-c1", Session122ConnectionWilson.Result.class);
        var bad = produce("genuine_real_defect", request(source,3,1,Rational.ONE));
        int[] ids = new int[initial.vertices];
        for (int v = 0; v < ids.length; v++) ids[v] = v;
        var g = FiniteGroup.ofPermutations(ids.length, List.of(ids), 1);
        var lift = new RationalComplex[1][ids.length][][];
        for (int v = 0; v < ids.length; v++) lift[0][v] = Qi.identity(initial.coefficientDimension);
        var key = "source-edge-local-index-s131";
        var a = run(owner.wilsonLocalIndexInputs, Session131WilsonLocalIndex.Request.onFixedRealForm(initial,g,lift), key, Session131WilsonLocalIndex.Result.class);
        var b = run(owner.wilsonLocalIndexInputs, Session131WilsonLocalIndex.Request.onFixedRealForm(transformed,g,lift), key, Session131WilsonLocalIndex.Result.class);
        assertTrue(b.parents.fixedRealForm);
        assertEquals(a.index.evenKernel, b.index.evenKernel);
        assertEquals(a.index.oddKernel, b.index.oddKernel);
        assertArrayEquals(a.index.characters(), b.index.characters());
        var chart = b.parents.chart(0);
        var m = transformed.parents.equipment.metric(0);
        var mg = Qi.mul(Qi.adjoint(chart), Qi.mul(m,chart));
        assertFalse(Qi.equal(mg, Qi.identity(mg.length)));
        assertTrue(Qi.equal(mg,Qi.conj(mg)));
        rejects(() -> Session131WilsonLocalIndex.Request.onFixedRealForm(bad,g,lift), "edge link must preserve the equipped real structure");
    }
}
