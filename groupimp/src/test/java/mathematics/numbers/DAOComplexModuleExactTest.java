package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class DAOComplexModuleExactTest {
    private static RationalMatrix m(long[][] x) {
        Rational[][] a=new Rational[x.length][x[0].length];
        for(int r=0;r<a.length;r++) for(int c=0;c<a[r].length;c++) a[r][c]=Rational.of(x[r][c]);
        return new RationalMatrix(a);
    }
    private static RationalMatrix stack(RationalMatrix a,RationalMatrix b) {
        Rational[][] x=new Rational[a.rows()+b.rows()][a.columns()];
        for(int r=0;r<a.rows();r++) for(int c=0;c<a.columns();c++) { x[r][c]=a.get(r,c); x[r+a.rows()][c]=b.get(r,c); }
        return new RationalMatrix(x);
    }
    private static RationalMatrix j() { return m(new long[][]{{0,-1},{1,0}}); }
    private static DAOJointModuleDecomposition module(RationalMatrix... gs) { return new DAOJointModuleDecomposition(Arrays.asList(gs)); }
    @Test public void realComplexificationAndChosenComplexModuleAreDifferentQuestions() {
        DAOJointModuleDecomposition d=module(j()); RationalMatrix g=RationalMatrix.identity(2);
        RationalMatrix c=d.complexificationCertificate(g);
        assertEquals(m(new long[][]{{1,2,1,1,0}}),c);
        assertEquals(m(new long[][]{{1,2,1,1}}),d.complexModuleCertificate(stack(g,j())));
    }
    @Test public void scalarRealCommutantWithAdjointsCertifiesAbsoluteIrreducibility() {
        DAOJointModuleDecomposition d=module(m(new long[][]{{1,0},{0,0}}),m(new long[][]{{0,1},{1,0}}));
        assertEquals(m(new long[][]{{1,1,1,1,1}}),d.complexificationCertificate(RationalMatrix.identity(2)));
    }
    @Test public void schurianNonSemisimpleCounterexampleIsStillInconclusive() {
        DAOJointModuleDecomposition d=module(m(new long[][]{{1,0},{0,0}}),m(new long[][]{{0,1},{0,0}}));
        assertEquals(m(new long[][]{{0,1,1,0,-1}}),d.complexificationCertificate(RationalMatrix.identity(2)));
    }
    @Test public void quaternionicModuleIsComplexIrreducibleButItsComplexificationIsNot() {
        RationalMatrix i=m(new long[][]{{0,-1,0,0},{1,0,0,0},{0,0,0,-1},{0,0,1,0}});
        RationalMatrix k=m(new long[][]{{0,0,-1,0},{0,0,0,1},{1,0,0,0},{0,-1,0,0}});
        RationalMatrix rightI=m(new long[][]{{0,-1,0,0},{1,0,0,0},{0,0,0,1},{0,0,-1,0}});
        DAOJointModuleDecomposition d=module(i,k); RationalMatrix g=RationalMatrix.identity(4);
        assertEquals(m(new long[][]{{1,4,1,1,0}}),d.complexificationCertificate(g));
        assertEquals(m(new long[][]{{1,2,1,1}}),d.complexModuleCertificate(stack(g,rightI)));
    }
    @Test public void repeatedComplexLinesAreDetectedAsReducibleIncludingAllMultiplicity() {
        RationalMatrix jj=m(new long[][]{{0,-1,0,0},{1,0,0,0},{0,0,0,-1},{0,0,1,0}});
        DAOJointModuleDecomposition d=module(jj);
        assertEquals(m(new long[][]{{1,8,4,0}}),d.complexModuleCertificate(stack(RationalMatrix.identity(4),jj)));
    }
    @Test public void complexEigenspacesHaveExactComplementOrthogonalityAndIntertwining() {
        DAOJointModuleDecomposition d=module(j()); RationalMatrix g=RationalMatrix.identity(2);
        RationalMatrix p=d.complexEigenprojector(stack(g,j())), id=RationalMatrix.identity(4), q=id.subtract(p);
        RationalMatrix jc=m(new long[][]{{0,-1,0,0},{1,0,0,0},{0,0,0,-1},{0,0,1,0}});
        RationalMatrix scalarI=m(new long[][]{{0,0,-1,0},{0,0,0,-1},{1,0,0,0},{0,1,0,0}});
        assertEquals(p,p.multiply(p)); assertEquals(q,q.multiply(q)); assertEquals(id,p.add(q));
        assertEquals(id.scale(Rational.ZERO),p.multiply(q)); assertEquals(2,p.rank()); assertEquals(2,q.rank());
        assertEquals(p,p.transpose()); assertEquals(jc.multiply(p),scalarI.multiply(p));
        assertEquals(jc.multiply(q),scalarI.multiply(q).scale(Rational.of(-1)));
        assertEquals(jc.multiply(p),p.multiply(jc));
    }
    @Test public void domainChecksAndNonEuclideanMetricAreExact() {
        DAOJointModuleDecomposition d=module(j()); RationalMatrix g=RationalMatrix.identity(2);
        assertThrows(MathFailure.class,()->d.complexModuleCertificate(g));
        assertThrows(MathFailure.class,()->d.complexModuleCertificate(stack(g,g)));
        assertThrows(MathFailure.class,()->d.complexModuleCertificate(stack(m(new long[][]{{1,0},{0,2}}),j())));
        assertThrows(MathFailure.class,()->module(m(new long[][]{{1,0},{0,0}})).complexModuleCertificate(stack(g,j())));
        assertThrows(MathFailure.class,()->d.complexificationCertificate(m(new long[][]{{1,0},{0,0}})));
        RationalMatrix jj=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(-2)},{Rational.ONE.divide(Rational.of(2)),Rational.ZERO}});
        RationalMatrix gg=m(new long[][]{{1,0},{0,4}});
        assertEquals(Rational.ONE,module(jj).complexModuleCertificate(stack(gg,jj)).get(0,3));
        assertEquals(2,module(jj).complexEigenprojector(stack(gg,jj)).rank());
    }
    @Test public void actualOctonionStabilizerComplementIsOneComplexTripletNotAnAbsoluteRealModule() {
        ConcreteMathematics math=new ConcreteMathematics();
        DAOJointModuleDecomposition d=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE)
                .<DAOJointModuleDecomposition>performAlgebraTransfer("DAOJointModule.octonion-stabilizer-complement").getResult();
        RationalMatrix j=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE)
                .<RationalMatrix>performAlgebraTransfer("DAOJointModule.octonion-stabilizer-complex-structure").getResult();
        RationalMatrix g=RationalMatrix.identity(6), input=stack(g,j);
        assertEquals(8,d.generators().size()); assertEquals(6,d.getDimension());
        for(RationalMatrix a:d.generators()) {
            assertEquals(a.scale(Rational.of(-1)),a.transpose());
            assertEquals(a.multiply(j),j.multiply(a));
        }
        assertEquals(m(new long[][]{{1,2,1,1,0}}),d.complexificationCertificate(g));
        assertEquals(m(new long[][]{{1,2,1,1}}),d.complexModuleCertificate(input));
        RationalMatrix p=d.complexEigenprojector(input);
        assertEquals(12,p.rows()); assertEquals(6,p.rank());
        // Direct parenthesized native multiplication on the six basis vectors.
        int[] indices={1,2,3,5,6,7};
        for(int c=0;c<6;c++) {
            Rational[] coeff=new Rational[8]; Arrays.fill(coeff,Rational.ZERO); coeff[indices[c]]=Rational.ONE;
            RationalOctonion value=RationalOctonion.L.multiply(new RationalOctonion(coeff));
            for(int r=0;r<6;r++) assertEquals(value.coordinate(indices[r]),j.get(r,c));
        }
    }
    @Test public void allThreeRegisteredOperationsExecuteThroughOriginalTypedFlow() {
        ConcreteMathematics math=new ConcreteMathematics(); DAOJointModuleDecomposition d=module(j());
        RationalMatrix g=RationalMatrix.identity(2), input=stack(g,j());
        String[] names={"complexification-certificate","complex-module-certificate","complex-eigenprojector"};
        RationalMatrix[] args={g,input,input};
        RationalMatrix[] expected={d.complexificationCertificate(g),d.complexModuleCertificate(input),d.complexEigenprojector(input)};
        for(int i=0;i<names.length;i++) {
            AlgebraFlow<DAOJointModuleDecomposition> flow=math.flow(math.daoModules,Collections.singletonList(d));
            RationalMatrix result=flow.performLeftProjectionOperation(names[i],args[i]).<RationalMatrix>collectAlgebraItems().get(0).getResult();
            assertEquals(expected[i],result);
        }
        assertEquals(expected[0],DAOModuleFlow.complexification(math,d.generators(),g).collectAlgebraItems().get(0).getResult());
        assertEquals(expected[1],DAOModuleFlow.complexModule(math,d.generators(),input).collectAlgebraItems().get(0).getResult());
        assertEquals(expected[2],DAOModuleFlow.complexEigenprojector(math,d.generators(),input).collectAlgebraItems().get(0).getResult());
    }
}
