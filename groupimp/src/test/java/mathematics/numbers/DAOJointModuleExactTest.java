package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class DAOJointModuleExactTest {
    private static RationalMatrix m(long[][] input) {
        Rational[][] a=new Rational[input.length][input[0].length];
        for(int r=0;r<a.length;r++) for(int c=0;c<a[r].length;c++) a[r][c]=Rational.of(input[r][c]);
        return new RationalMatrix(a);
    }
    @Test public void commutantIsNotAnInvariantSubspaceDecomposition() {
        DAOJointModuleDecomposition d=new DAOJointModuleDecomposition(Collections.singletonList(m(new long[][]{{1,1,0},{0,2,0},{0,0,3}})));
        assertEquals(3,d.commutant().size());
        DAOJointModuleDecomposition.Result result=d.analyze();
        assertEquals(Arrays.asList(1,1,1),d.getConstituentDimensions());
        for(RationalMatrix w:result.subspaces) { assertEquals(3,w.rows()); assertEquals(1,w.columns()); assertTrue(d.isInvariant(w)); }
        assertEquals(DAOJointModuleDecomposition.Status.MATHEMATICALLY_VERIFIED,result.status());
    }
    @Test public void fullMatrixAlgebraCertifiesRationalIrreducibility() {
        DAOJointModuleDecomposition d=new DAOJointModuleDecomposition(Arrays.asList(m(new long[][]{{0,1},{0,0}}),m(new long[][]{{0,0},{1,0}})));
        assertEquals(1,d.commutant().size()); assertEquals(Collections.singletonList(2),d.getConstituentDimensions());
        assertEquals(DAOJointModuleDecomposition.Status.MATHEMATICALLY_VERIFIED,d.analyze().status());
    }
    @Test public void scalarCommutantDoesNotCertifyASchurianReducibleModule() {
        DAOJointModuleDecomposition d=new DAOJointModuleDecomposition(Arrays.asList(m(new long[][]{{1,0},{0,0}}),m(new long[][]{{0,1},{0,0}})));
        assertEquals(1,d.commutant().size());
        assertEquals(DAOJointModuleDecomposition.Status.UNRESOLVED,d.analyze().status());
        assertTrue(d.isInvariant(m(new long[][]{{1},{0}})));
        assertFalse(d.isInvariant(m(new long[][]{{0},{1}})));
    }
    @Test public void emptyAndMismatchedInputsAreRejected() {
        assertThrows(IllegalArgumentException.class,()->new DAOJointModuleDecomposition(Collections.emptyList()));
        assertThrows(IllegalArgumentException.class,()->new DAOJointModuleDecomposition(Arrays.asList(RationalMatrix.identity(2),RationalMatrix.identity(3))));
    }
    @Test public void nativeMathToolAndTypedFlowComputeActualSubspaces() {
        ConcreteMathematics math=new ConcreteMathematics();
        DAOJointModuleDecomposition.Result result=DAOModuleFlow.execute(math,Collections.singletonList(m(new long[][]{{1,0},{0,2}})))
                .<DAOJointModuleDecomposition.Result>collectAlgebraItems().get(0).getResult();
        assertEquals(2,result.subspaces.size());
        assertSame(math.daoModules.algebra(),math.mathTool.getAlgebra("DAOJointModule"));
        assertTrue(math.operations().containsKey("DAOJointModule.analyze"));
        for(RationalMatrix w:result.subspaces) assertEquals(1,w.columns());
        DAOJointModuleDecomposition input=new DAOJointModuleDecomposition(Collections.singletonList(m(new long[][]{{1,0},{0,2}})));
        algebra.IAlgebraItem<DAOJointModuleDecomposition> item=math.daoModules.algebra().buildAlgebraItem(input);
        assertEquals(2,item.<RationalMatrix>performAlgebraFlatTransfer("commutant").size());
        assertEquals(2,item.<RationalMatrix>performAlgebraFlatTransfer("invariant-subspaces").size());
    }
}
