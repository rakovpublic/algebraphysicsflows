package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class DAOPositiveMetricIrreducibilityExactTest {
    private static RationalMatrix m(long[][] input) {
        Rational[][] a=new Rational[input.length][input[0].length];
        for(int i=0;i<a.length;i++) for(int j=0;j<a[i].length;j++) a[i][j]=Rational.of(input[i][j]);
        return new RationalMatrix(a);
    }
    @Test public void complexAndQuaternionicCommutantsStillAdmitRealIrreducibilityCertificates() {
        DAOJointModuleDecomposition complex=new DAOJointModuleDecomposition(Collections.singletonList(m(new long[][]{{0,-1},{1,0}})));
        assertEquals(2,complex.commutant().size());
        assertEquals(Rational.ONE,complex.positiveMetricIrreducibilityCertificate(RationalMatrix.identity(2)).get(0,2));
        assertEquals(DAOJointModuleDecomposition.Status.MATHEMATICALLY_VERIFIED,complex.analyze().status());
        DAOJointModuleDecomposition quaternion=new DAOJointModuleDecomposition(Arrays.asList(
            m(new long[][]{{0,-1,0,0},{1,0,0,0},{0,0,0,-1},{0,0,1,0}}),
            m(new long[][]{{0,0,-1,0},{0,0,0,1},{1,0,0,0},{0,-1,0,0}})));
        assertEquals(4,quaternion.commutant().size());
        assertEquals(Rational.ONE,quaternion.positiveMetricIrreducibilityCertificate(RationalMatrix.identity(4)).get(0,2));
        assertEquals(DAOJointModuleDecomposition.Status.MATHEMATICALLY_VERIFIED,quaternion.analyze().status());
    }
    @Test public void schurianReducibleAndSplitModulesAreNotFalsePositives() {
        DAOJointModuleDecomposition schurian=new DAOJointModuleDecomposition(Arrays.asList(m(new long[][]{{1,0},{0,0}}),m(new long[][]{{0,1},{0,0}})));
        assertEquals(1,schurian.commutant().size()); RationalMatrix cert=schurian.positiveMetricIrreducibilityCertificate(RationalMatrix.identity(2));
        assertEquals(Rational.ZERO,cert.get(0,0)); assertEquals(Rational.ZERO,cert.get(0,2));
        assertEquals(DAOJointModuleDecomposition.Status.UNRESOLVED,schurian.analyze().status());
        DAOJointModuleDecomposition split=new DAOJointModuleDecomposition(Collections.singletonList(RationalMatrix.identity(2)));
        assertEquals(Rational.of(3),split.positiveMetricIrreducibilityCertificate(RationalMatrix.identity(2)).get(0,1));
        assertEquals(Rational.ZERO,split.positiveMetricIrreducibilityCertificate(RationalMatrix.identity(2)).get(0,2));
    }
    @Test public void nonstandardPositiveFormAndRationalOnlyBoundaryAreExplicit() {
        DAOJointModuleDecomposition rotated=new DAOJointModuleDecomposition(Collections.singletonList(m(new long[][]{{0,-2},{1,0}})));
        RationalMatrix g=m(new long[][]{{1,0},{0,2}});
        assertEquals(Rational.ONE,rotated.positiveMetricIrreducibilityCertificate(g).get(0,2));
        assertEquals(Rational.ZERO,rotated.positiveMetricIrreducibilityCertificate(RationalMatrix.identity(2)).get(0,2));
        DAOJointModuleDecomposition rationalOnly=new DAOJointModuleDecomposition(Collections.singletonList(m(new long[][]{{0,2},{1,0}})));
        // Minimal polynomial x^2-2 is irreducible over Q, but this criterion targets
        // sufficient real simplicity and deliberately returns inconclusive here.
        assertEquals(Rational.ZERO,rationalOnly.positiveMetricIrreducibilityCertificate(g).get(0,2));
        assertThrows(MathFailure.class,()->rotated.positiveMetricIrreducibilityCertificate(m(new long[][]{{1,0},{0,-1}})));
        assertThrows(MathFailure.class,()->rotated.positiveMetricIrreducibilityCertificate(m(new long[][]{{1,1},{0,1}})));
        assertThrows(MathFailure.class,()->rotated.positiveMetricIrreducibilityCertificate(m(new long[][]{{1,0},{0,0}})));
    }
    @Test public void actualNativeMetricCertificateRunsThroughTypedFlow() {
        ConcreteMathematics math=new ConcreteMathematics();
        DAOJointModuleDecomposition d=new DAOJointModuleDecomposition(Collections.singletonList(m(new long[][]{{0,-1},{1,0}})));
        AlgebraFlow<DAOJointModuleDecomposition> flow=new AlgebraFlow<>(new ListAlgebraInput<>(math.daoModules.algebra(),Collections.singletonList(d)),math,math.daoModules.algebra().getAlgebraName());
        RationalMatrix cert=flow.performLeftProjectionOperation("positive-metric-irreducibility-certificate",RationalMatrix.identity(2)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(Rational.ONE,cert.get(0,2));
    }
}
