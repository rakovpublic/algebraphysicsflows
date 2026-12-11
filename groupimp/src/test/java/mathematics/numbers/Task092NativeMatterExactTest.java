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

public class Task092NativeMatterExactTest {
    static RationalMatrix mat(long[][] a){return Task084SpectralExtensionExactTest.mat(a);}
    static RationalVector v(Rational... a){return new RationalVector(a);}
    @Test public void actualAnticommutatorPotentialsOnAllSixIndependentFields() {
        for(FiniteAlgebraFieldAction a:Task086NativeLayersExactTest.six()) {
            RationalMatrix f=Task086NativeLayersExactTest.field(a,false),w=a.nativeAnticommutatorPotential(f);
            assertEquals(w,w.transpose());assertEquals(Rational.of(4),w.get(0,0));assertEquals(Rational.ZERO,w.get(0,1));
            assertEquals(a.nativeCommutatorPotential(f).rows(),w.rows());
            for(int i=0;i<w.rows();i++)for(int j=0;j<w.columns();j++)assertTrue(w.get(i,j).signum()>=0);
        }
    }
    @Test public void centeredFourteenPointOctonionFibreHasExactGlobalMomentBound() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(14),CCDRFinitePath.AlgebraicRoute.DAO);
        Rational[][] f=new Rational[14][8];for(Rational[] row:f)Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<7;i++){f[2*i][1+i]=Rational.ONE;f[2*i+1][1+i]=Rational.of(-1);}
        RationalMatrix w=a.nativeAnticommutatorPotential(new RationalMatrix(f));Rational sum=Rational.ZERO;
        for(int i=0;i<14;i++)for(int j=0;j<14;j++)sum=sum.add(w.get(i,j));
        assertEquals(Rational.of(4,7),sum.divide(Rational.of(196)));
        for(int k=0;k<8;k++){Rational mean=Rational.ZERO;for(int i=0;i<14;i++)mean=mean.add(f[i][k]);assertEquals(Rational.ZERO,mean);}
        // This exact fibre calculation is not a CST->CFS transfer or existence proof.
    }
    @Test public void actualC3PreservesProductsKernelsNormsAndPotentialsOnAllSixInputs() {
        for(FiniteAlgebraFieldAction a:Task086NativeLayersExactTest.six()) {
            RationalMatrix f=Task086NativeLayersExactTest.field(a,false),g=Task086NativeLayersExactTest.field(a,true);
            RationalMatrix af=a.nativeOrderThreeAutomorphism(f),ag=a.nativeOrderThreeAutomorphism(g);
            assertEquals(f,a.nativeOrderThreeAutomorphism(a.nativeOrderThreeAutomorphism(af)));
            assertEquals(a.nativeOrderThreeAutomorphism(a.pointwiseProduct(f,g)),a.pointwiseProduct(af,ag));
            assertEquals(a.nativeOrderThreeAutomorphism(a.apply(f)),a.apply(af));
            assertEquals(a.nativeAnticommutatorPotential(f),a.nativeAnticommutatorPotential(af));
            assertEquals(a.nativeCommutatorPotential(f),a.nativeCommutatorPotential(af));
            for(int i=0;i<f.rows();i++)assertEquals(f.row(i).dot(f.row(i)),af.row(i).dot(af.row(i)));
            assertFalse(f.equals(af));
        }
    }
    @Test public void c3CovarianceChecksMixedFullDixonCoordinatesNotOnlyEmbeddedOctonions() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cfs(FiniteCausalFermionSystem.fromPauliTable(mat(new long[][]{{1,0,1,0,0}})),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        for(int seed=1;seed<=8;seed++) {
            Rational[][] x=new Rational[1][128],y=new Rational[1][128];Arrays.fill(x[0],Rational.ZERO);Arrays.fill(y[0],Rational.ZERO);
            for(int j=0;j<128;j++){if((j+seed)%17==0)x[0][j]=Rational.of(j%3-1);if((j+2*seed)%19==0)y[0][j]=Rational.of(j%5-2);}
            RationalMatrix f=new RationalMatrix(x),g=new RationalMatrix(y);
            assertEquals(a.nativeOrderThreeAutomorphism(a.pointwiseProduct(f,g)),a.pointwiseProduct(a.nativeOrderThreeAutomorphism(f),a.nativeOrderThreeAutomorphism(g)));
        }
    }
    @Test public void bothFacadesReachNewNativeMatterOperationsForEachFoundationAndFibre() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(FiniteAlgebraFieldAction a:Task086NativeLayersExactTest.six()) {
            RationalMatrix f=Task086NativeLayersExactTest.field(a,false),w=a.nativeAnticommutatorPotential(f),c=a.nativeOrderThreeAutomorphism(f);
            assertEquals(w,DAOModuleFlow.nativeAnticommutatorPotential(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(w,TwoTierFlow.nativeAnticommutatorPotential(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(c,DAOModuleFlow.nativeOrderThreeAutomorphism(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(c,TwoTierFlow.nativeOrderThreeAutomorphism(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
    }
    @Test public void sexticFlowRejectsOldQuarticFixedPointAsFullStationaryPoint() {
        RationalMatrix j=FiniteAlgebraFieldAction.z2SexticFrgJet(v(Rational.of(-1,3),Rational.of(2,81),Rational.ZERO));
        assertEquals(Rational.ZERO,j.get(0,0));assertEquals(Rational.ZERO,j.get(0,1));assertEquals(Rational.of(-10,729),j.get(0,2));assertFalse(j.get(4,0).equals(Rational.ZERO));
    }
    @Test public void exactSexticJetIncludesAllJacobiansAndGeneratedOctic() {
        RationalMatrix j=FiniteAlgebraFieldAction.z2SexticFrgJet(v(Rational.ZERO,Rational.ONE,Rational.ONE));
        assertEquals(mat(new long[][]{{-12,12,30},{22,-12,0},{-80,92,-32},{72,-324,210},{-32,0,0}}),j);
        RationalMatrix z=FiniteAlgebraFieldAction.z2SexticFrgJet(v(Rational.ZERO,Rational.ZERO,Rational.ZERO));
        for(int i=0;i<3;i++){assertEquals(Rational.ZERO,z.get(0,i));assertEquals(Rational.of(-2*(i+1)),z.get(i+1,i));}
    }
    @Test public void bothFacadesExecuteTheSameRegisteredSexticProjection() {
        ConcreteMathematics m=new ConcreteMathematics();RationalVector p=v(Rational.of(1,3),Rational.of(2,7),Rational.of(3,11));RationalMatrix j=FiniteAlgebraFieldAction.z2SexticFrgJet(p);
        assertEquals(j,DAOModuleFlow.finiteZ2GftSexticFrg(m,p).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(j,TwoTierFlow.finiteZ2GftSexticFrg(m,p).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test(expected=MathFailure.class) public void sexticPoleRejected(){FiniteAlgebraFieldAction.z2SexticFrgJet(v(Rational.of(-1),Rational.ONE,Rational.ONE));}
    @Test(expected=MathFailure.class) public void unstableNegativeSexticRejected(){FiniteAlgebraFieldAction.z2SexticFrgJet(v(Rational.ZERO,Rational.ONE,Rational.of(-1)));}
    @Test(expected=MathFailure.class) public void wrongSexticDimensionRejected(){FiniteAlgebraFieldAction.z2SexticFrgJet(v(Rational.ZERO,Rational.ONE));}
    @Test(expected=MathFailure.class) public void wrongNativeAnticommutatorDimensionRejected(){Task086NativeLayersExactTest.six().get(0).nativeAnticommutatorPotential(RationalMatrix.identity(2));}
    @Test(expected=MathFailure.class) public void wrongNativeC3DimensionRejected(){Task086NativeLayersExactTest.six().get(0).nativeOrderThreeAutomorphism(RationalMatrix.identity(2));}
}
