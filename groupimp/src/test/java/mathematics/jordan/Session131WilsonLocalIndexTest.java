package mathematics.jordan;

import java.util.List;
import mathematics.linear.ExactMatrices;
import mathematics.linear.FiniteGroup;
import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static org.junit.Assert.*;

public class Session131WilsonLocalIndexTest {
    @Test public void reusesActualS122GraphLinksAndParallelSpaceWithoutCallingItWilsonIndex() {
        init();
        var flat = produce("flat_real_connection", request(source,0,1,Rational.ONE));
        var twist = produce("twisted_real_connection", request(source,1,1,Rational.ONE));
        var complex = produce("complex_link_control", request(source,3,1,Rational.ONE));
        int[] ids = new int[flat.vertices];
        for (int v = 0; v < ids.length; v++) ids[v] = v;
        var g = FiniteGroup.ofPermutations(ids.length, List.of(ids), 1);
        int r = flat.coefficientDimension;
        var lift = new Rational[1][ids.length][][];
        for (int v = 0; v < ids.length; v++) {
            lift[0][v] = ExactMatrices.zero(r,r);
            for (int i = 0; i < r; i++) lift[0][v][i][i] = Rational.ONE;
        }
        var key = "source-edge-local-index-s131";
        var f = run(owner.wilsonLocalIndexInputs, new Session131WilsonLocalIndex.Request(flat,g,lift), key, Session131WilsonLocalIndex.Result.class);
        var t = run(owner.wilsonLocalIndexInputs, new Session131WilsonLocalIndex.Request(twist,g,lift), key, Session131WilsonLocalIndex.Result.class);
        assertSame(flat, f.parents.wilson);
        assertSame(twist, t.parents.wilson);
        assertEquals(flat.parallelDimension, f.index.evenKernel);
        assertEquals(twist.parallelDimension, t.index.evenKernel);
        assertTrue(f.index.evenKernel > t.index.evenKernel);
        assertEquals(f.index.ordinaryIndex, t.index.ordinaryIndex);
        rejects(() -> new Session131WilsonLocalIndex.Request(complex,g,lift), "complex coefficients not silently projected");
    }
}
