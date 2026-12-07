package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class Task086NativeLayersExactTest {
    static RationalMatrix mat(long[][] a){return Task084SpectralExtensionExactTest.mat(a);}
    static List<FiniteAlgebraFieldAction> six() {
        List<FiniteAlgebraFieldAction> out=new ArrayList<>();
        for(CCDRFinitePath.AlgebraicRoute route:CCDRFinitePath.AlgebraicRoute.values()) {
            out.add(FiniteAlgebraFieldAction.cdt(FiniteCausalTriangulation.fromLayers(new int[]{2,2}),route));
            out.add(FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),route));
            out.add(FiniteAlgebraFieldAction.cfs(FiniteCausalFermionSystem.fromPauliTable(mat(new long[][]{{1,0,1,0,0},{1,0,0,0,1}})),route));
        }
        return out;
    }
    static RationalMatrix field(FiniteAlgebraFieldAction a,boolean constant) {
        Rational[][] f=new Rational[a.kernel().rows()][a.algebraDimension()];for(Rational[] row:f)Arrays.fill(row,Rational.ZERO);
        int i=a.algebraDimension()==8?1:2,j=a.algebraDimension()==8?2:4;
        for(int k=0;k<f.length;k++)f[k][constant?i:(k==1?j:i)]=Rational.ONE;
        return new RationalMatrix(f);
    }
    @Test public void actualNativeProductsOnAllSixBaseFieldsGiveSymmetricPositivePotential() {
        for(FiniteAlgebraFieldAction a:six()) {
            RationalMatrix w=a.nativeCommutatorPotential(field(a,false));assertEquals(w,w.transpose());assertEquals(Rational.of(4),w.get(0,1));
            for(int i=0;i<w.rows();i++)for(int j=0;j<w.rows();j++){assertTrue(w.get(i,j).signum()>=0);if(i==j)assertEquals(Rational.ZERO,w.get(i,j));}
            assertTrue(a.nativeCommutatorPotential(field(a,true)).isZero());
        }
    }
    @Test public void bothFacadesExecuteNativePotentialIndependentlyForAllSixInputs() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(FiniteAlgebraFieldAction a:six()) {
            RationalMatrix f=field(a,false),expected=a.nativeCommutatorPotential(f);
            assertEquals(expected,DAOModuleFlow.nativeCommutatorPotential(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(expected,TwoTierFlow.nativeCommutatorPotential(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
    }
    @Test public void measureDerivedProjectorsHandleComplexRankZeroOneTwoAndNegativeTrace() {
        Rational half=Rational.of(1,2);Rational[][] t={{Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},
            {Rational.ONE,half,Rational.ZERO,half,Rational.ZERO},{Rational.ONE,half.negate(),half,Rational.ZERO,Rational.ZERO},
            {Rational.ONE,Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO}};
        FiniteCausalFermionSystem measure=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(t));RationalMatrix table=measure.hermitianSpinProjectors();int[] ranks={0,1,1,2};
        for(int i=0;i<4;i++) {
            Rational a=table.get(i,2),x=table.get(i,3),y=table.get(i,4),z=table.get(i,5);
            ComplexRationalMatrix p=new ComplexRationalMatrix(new RationalMatrix(new Rational[][]{{a.add(z),x},{x,a.subtract(z)}}),new RationalMatrix(new Rational[][]{{Rational.ZERO,y.negate()},{y,Rational.ZERO}}));
            assertEquals(Rational.of(ranks[i]),table.get(i,1));assertEquals(p,p.multiply(p));assertTrue(p.isHermitian());assertEquals(measure.hermitianOperator(i),p.multiply(measure.hermitianOperator(i)));
            assertEquals(Rational.of(ranks[i]),p.trace().real);
        }
        ConcreteMathematics m=new ConcreteMathematics();assertEquals(table,DAOModuleFlow.cfsSpinProjectors(m,measure).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(table,TwoTierFlow.cfsSpinProjectors(m,measure).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void supportProjectorStillJumpsAtRankLoss() {
        RationalMatrix nonzero=FiniteCausalFermionSystem.fromPauliTable(mat(new long[][]{{1,0,1,0,0}})).hermitianSpinProjectors();
        RationalMatrix zero=FiniteCausalFermionSystem.fromPauliTable(mat(new long[][]{{1,0,0,0,0}})).hermitianSpinProjectors();
        assertEquals(Rational.ONE,nonzero.get(0,2));assertEquals(Rational.ZERO,zero.get(0,2));
    }
    @Test public void actualHaarClosureProjectorHasFourOrbitModes() {
        RationalMatrix p=FiniteAlgebraFieldAction.z2RankThreeClosureProjector();assertEquals(p,p.transpose());assertEquals(p,p.multiply(p));assertEquals(4,p.rank());
        for(int i=0;i<8;i++)for(int j=0;j<8;j++)assertEquals(p.get(i,j),p.get(i^7,j));
        ConcreteMathematics m=new ConcreteMathematics();assertEquals(p,DAOModuleFlow.finiteZ2GftClosure(m).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(p,TwoTierFlow.finiteZ2GftClosure(m).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void projectedFrgHasExactFixedPointsAndSaddleStability() {
        RationalVector v=new RationalVector(new Rational[]{Rational.of(-1,3),Rational.of(2,81)});RationalMatrix jet=FiniteAlgebraFieldAction.z2QuarticFrgJet(v);
        assertEquals(Rational.ZERO,jet.get(0,0));assertEquals(Rational.ZERO,jet.get(0,1));assertEquals(Rational.ZERO,jet.get(1,0));assertEquals(Rational.of(-27),jet.get(1,1));assertEquals(Rational.of(-4,9),jet.get(2,0));assertEquals(Rational.of(4),jet.get(2,1));
        RationalMatrix gaussian=FiniteAlgebraFieldAction.z2QuarticFrgJet(new RationalVector(new Rational[]{Rational.ZERO,Rational.ZERO}));assertEquals(Rational.of(-2),gaussian.get(1,0));assertEquals(Rational.of(-4),gaussian.get(2,1));
        ConcreteMathematics m=new ConcreteMathematics();assertEquals(jet,DAOModuleFlow.finiteZ2GftFrg(m,v).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(jet,TwoTierFlow.finiteZ2GftFrg(m,v).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test(expected=MathFailure.class) public void frgPoleRejected(){FiniteAlgebraFieldAction.z2QuarticFrgJet(new RationalVector(new Rational[]{Rational.of(-1),Rational.ONE}));}
    @Test(expected=MathFailure.class) public void unstableQuarticRejected(){FiniteAlgebraFieldAction.z2QuarticFrgJet(new RationalVector(new Rational[]{Rational.ZERO,Rational.of(-1)}));}
    @Test(expected=MathFailure.class) public void wrongFrgDimensionRejected(){FiniteAlgebraFieldAction.z2QuarticFrgJet(new RationalVector(new Rational[]{Rational.ZERO}));}
    @Test(expected=MathFailure.class) public void wrongNativeFibreDimensionRejected(){six().get(0).nativeCommutatorPotential(RationalMatrix.identity(2));}
}
