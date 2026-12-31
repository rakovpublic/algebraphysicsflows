package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.util.List;
import mathematics.linear.FiniteGroup;
import mathematics.numbers.Rational;
import mathematics.topology.IndexLocalCoefficients;
import mathematics.topology.IndexProblem;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static org.junit.Assert.*;

public class Session131IndexLocalCoefficientsTest {
    private static IndexLocalCoefficients.Result run(ConcreteMathematics m, IndexProblem p, int[] edgeSigns, int[][] vertexSigns) {
        var l = new Rational[p.edgeCount()][1][1];
        var u = new Rational[p.group.order][p.vertices][1][1];
        for (int e = 0; e < l.length; e++) l[e][0][0] = Rational.of(edgeSigns[e]);
        for (int g = 0; g < u.length; g++) for (int v = 0; v < p.vertices; v++) u[g][v][0][0] = Rational.of(vertexSigns[g][v]);
        return Session105TypedGraph.transfer(m, m.equivariantIndex.localCoefficientInputs, new IndexLocalCoefficients.Request(p, l, u),
                Session107TypedGraph.NODES.get("equivariant-index-local-coefficients-s131").algebra, IndexLocalCoefficients.Result.class);
    }
    @Test public void localHolonomyCanChangeKernelsWithoutChangingIndexButReversedFixedEdgesSeeIt() {
        var m = new ConcreteMathematics();
        var cover = IndexProblem.figureEightCover(3);
        int[][] flatU = {{1,1,1},{1,1,1},{1,1,1}};
        var flat = run(m, cover, new int[]{1,1,1,1,1,1}, flatU);
        var twisted = run(m, cover, new int[]{-1,1,-1,1,-1,1}, flatU);
        assertEquals(flat.evenKernel - 1, twisted.evenKernel);
        assertEquals(flat.oddKernel - 1, twisted.oddKernel);
        assertArrayEquals(flat.characters(), twisted.characters());
        assertArrayEquals(twisted.characters(), twisted.cellularCharacters());
        var reflection = IndexProblem.withAction("declared reversed edge", "TEST", 2, List.of(new int[]{0,1}), FiniteGroup.cyclic(2), "DECLARED_SWAP");
        int[][] reflectionU = {{1,1},{1,1}};
        var plus = run(m, reflection, new int[]{1}, reflectionU);
        var minus = run(m, reflection, new int[]{-1}, reflectionU);
        int nonidentity = 1 - reflection.group.identity;
        assertEquals(Rational.ONE, plus.characters()[nonidentity]);
        assertEquals(Rational.ONE.negate(), minus.characters()[nonidentity]);
        assertEquals(plus.ordinaryIndex, minus.ordinaryIndex);
        rejects(() -> run(m, cover, new int[]{-1,1,1,1,-1,1}, flatU), "covary on the actual oriented edge");
    }
}
