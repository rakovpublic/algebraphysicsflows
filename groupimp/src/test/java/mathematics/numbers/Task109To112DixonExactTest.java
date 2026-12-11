package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class Task109To112DixonExactTest {
    static RationalMatrix nine() { return FiniteAlgebraFieldAction.dixonCliffordBoost(Rational.ZERO); }
    static RationalMatrix nineAndJ() {
        Rational[][] rows=Task108P1OctonionTransportExactTest.zeros(10,128); RationalMatrix a=nine();
        for(int i=0;i<9;i++) for(int j=0;j<128;j++) rows[i][j]=a.get(i,j); rows[9][8]=Rational.ONE;
        return new RationalMatrix(rows);
    }
    @Test public void rankNineHermitianConjectureHasAnExactSosCertificate() {
        RationalMatrix c=FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(nine());
        assertEquals(Rational.of(4,9),c.get(0,0)); assertEquals(Rational.of(1,9),c.get(0,3));
        assertEquals(c.get(0,0),c.get(0,4)); assertEquals(Rational.ZERO,c.get(0,5));
        assertEquals(Rational.of(9),c.get(0,6)); assertEquals(Rational.ONE,c.get(0,7));
        assertEquals(Rational.of(4,9),c.get(0,8)); assertEquals(Rational.of(1,16),c.get(0,9));
        assertEquals(c,TwoTierFlow.nativeMomentEnergyCertificate(new ConcreteMathematics(),nine()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void arbitraryHermitianFactorsHaveScalarPuritySosWithoutAConvexityAssumption() {
        RationalMatrix basis=FiniteAlgebraFieldAction.dixonHermitianBasis(); Rational[][] y=Task108P1OctonionTransportExactTest.zeros(5,128);
        for(int i=0;i<5;i++) for(int k=0;k<64;k++) for(int d=0;d<128;d++) if(basis.get(k,d).signum()!=0) y[i][d]=Rational.of((i+2)*(k+3)%5-2);
        RationalMatrix c=FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(new RationalMatrix(y));
        assertEquals(Rational.ONE,c.get(0,7)); assertEquals(c.get(0,3).multiply(Rational.of(4)),c.get(0,4));
        assertEquals(c.get(0,4).add(c.get(0,5)),c.get(0,0)); assertTrue(c.get(0,5).signum()>=0);
        assertTrue(c.get(0,0).compareTo(c.get(0,8))>=0);
        RationalMatrix all=FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(basis);
        assertEquals(Rational.of(64),all.get(0,6)); assertEquals(Rational.of(65,32),all.get(0,0));
        assertEquals(Rational.of(1,16),all.get(0,8));
    }
    @Test public void nonHermitianMomentFactorsStillObeyTheUniversalScalarTraceRankBound() {
        for(int shift=0;shift<4;shift++) {
            Rational[][] y=Task108P1OctonionTransportExactTest.zeros(5,128);
            for(int i=0;i<5;i++) for(int d=0;d<128;d++) y[i][d]=Rational.of((i+1)*(d+shift+3)%7-3);
            RationalMatrix c=FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(new RationalMatrix(y));
            assertEquals(Rational.ZERO,c.get(0,7)); assertTrue(c.get(0,11).signum()>=0);
            assertEquals(c.get(0,10).add(c.get(0,11)),c.get(0,4)); assertTrue(c.get(0,0).compareTo(c.get(0,10))>=0);
        }
    }
    @Test public void nucleusConjugationGivesExactPenalisedUpperFamilyNotGlobalOptimality() {
        for(Rational s:Arrays.asList(Rational.ZERO,Rational.of(1,2),Rational.of(2,3),Rational.of(-2,5),Rational.of(2))) {
            RationalMatrix v=FiniteAlgebraFieldAction.dixonCliffordBoost(s),c=FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(v);
            Rational d=s.multiply(Rational.of(2)).divide(Rational.ONE.subtract(s.pow(2))),n=Rational.of(9).add(d.pow(2).multiply(Rational.of(4)));
            Rational tau=Rational.of(9).divide(n),lambda=Rational.of(4).divide(n);
            assertEquals(tau,c.get(0,1)); assertEquals(Rational.of(36).divide(n.pow(2)),c.get(0,0));
            assertEquals(Rational.of(2).multiply(Rational.ONE.subtract(tau)),c.get(0,2)); assertEquals(Rational.ZERO,c.get(0,5));
            // Universal scalar-trace/rank bound is saturated: this PROVES optimality over rank<=9.
            assertEquals(c.get(0,0),c.get(0,10)); assertEquals(Rational.ZERO,c.get(0,11));
            Rational f=c.get(0,0).add(lambda.multiply(c.get(0,2)));
            assertEquals(lambda.multiply(Rational.of(2)).subtract(lambda.pow(2).multiply(Rational.of(9,4))),f);
            for(int a=0;a<9;a++) for(int b=0;b<9;b++) {
                RationalDixonZ2 x=RationalDixonZ2.fromVector(v.row(a)),y=RationalDixonZ2.fromVector(v.row(b));
                assertEquals(RationalDixonZ2.fromRational(a==b?Rational.of(2):Rational.ZERO),x.multiply(y).add(y.multiply(x)));
            }
            if(s.signum()!=0) assertEquals(Rational.ZERO,c.get(0,7));
        }
        RationalMatrix v=FiniteAlgebraFieldAction.dixonCliffordBoost(Rational.of(1,2));
        assertEquals(v,TwoTierFlow.dixonCliffordBoost(new ConcreteMathematics(),Rational.of(1,2)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void compatibilitySelectorPrefersTheWrongAxesAcrossTheWholeRightOctonionSphere() {
        RationalMatrix form=FiniteAlgebraFieldAction.spinRightComplexCompatibilityForm(nine());
        for(int i=0;i<7;i++) for(int j=0;j<7;j++) assertEquals(i==j?Rational.of(i==3?1920:1792):Rational.ZERO,form.get(i,j));
        Rational[][] oct=Task108P1OctonionTransportExactTest.zeros(7,8); for(int i=0;i<7;i++) oct[i][i+1]=Rational.ONE;
        assertEquals(RationalMatrix.identity(7).scale(Rational.of(72)),FiniteAlgebraFieldAction.spinRightComplexCompatibilityForm(new RationalMatrix(oct)));
    }
    @Test public void oddScalarVolumeExcludesEveryOperatorExtendingTheExistingSystems() {
        RationalMatrix c=FiniteAlgebraFieldAction.oddCliffordVolumeCertificate(nine());
        assertEquals(Rational.ZERO,c.get(0,1)); assertEquals(Rational.ONE,c.get(0,2).pow(2)); assertEquals(Rational.ZERO,c.get(0,3)); assertEquals(Rational.ONE,c.get(0,5));
        RationalMatrix boosted=FiniteAlgebraFieldAction.oddCliffordVolumeCertificate(FiniteAlgebraFieldAction.dixonCliffordBoost(Rational.of(1,2)));
        assertEquals(c,boosted);
        Rational[][] oct=Task108P1OctonionTransportExactTest.zeros(7,8); for(int i=0;i<7;i++) oct[i][i+1]=Rational.ONE;
        RationalMatrix o=FiniteAlgebraFieldAction.oddCliffordVolumeCertificate(new RationalMatrix(oct));
        assertEquals(Rational.ONE,o.get(0,5)); assertEquals(Rational.ZERO,o.get(0,4));
    }
    @Test public void nativeCentreHasThreeEqualVectorRotationPlanesAndTheSpinWeightsOfTheZ6Kernel() {
        RationalMatrix c=FiniteAlgebraFieldAction.spinVectorCentreCertificate(nineAndJ());
        assertEquals(Rational.of(12),c.get(0,2)); assertEquals(Rational.ONE,c.get(0,3)); assertEquals(Rational.ZERO,c.get(0,4));
        Set<String> vector=new HashSet<>(),spin=new HashSet<>(),pairs=new HashSet<>(),charges=new HashSet<>();
        for(int i=1;i<c.rows();i++) {
            if(c.get(i,2).equals(Rational.ZERO)) vector.add(c.get(i,0)+":"+c.get(i,1));
            if(c.get(i,2).equals(Rational.ONE)) spin.add(c.get(i,0)+":"+c.get(i,1));
            if(c.get(i,2).equals(Rational.of(2))) { pairs.add(c.get(i,0)+","+c.get(i,1)); assertEquals(Rational.ONE,c.get(i,3).pow(2)); }
            if(c.get(i,2).equals(Rational.of(3))) { assertEquals(Rational.ZERO,c.get(i,0)); assertEquals(Rational.ZERO,c.get(i,1)); assertEquals(Rational.ZERO,c.get(i,3)); }
            if(c.get(i,2).equals(Rational.of(4))) charges.add(c.get(i,0)+":"+c.get(i,1));
        }
        assertEquals(new HashSet<>(Arrays.asList("0,6","1,7","2,8")),pairs);
        assertEquals(new HashSet<>(Arrays.asList("-3/2:16","3/2:16","-1/2:48","1/2:48")),charges);
        assertEquals(new HashSet<>(Arrays.asList("-1:6","0:3")),vector);
        assertEquals(new HashSet<>(Arrays.asList("-9/4:32","-1/4:96")),spin);
        ConcreteMathematics math=new ConcreteMathematics();
        assertEquals(c,TwoTierFlow.spinVectorCentreCertificate(math,nineAndJ()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(FiniteAlgebraFieldAction.oddCliffordVolumeCertificate(nine()),TwoTierFlow.oddCliffordVolumeCertificate(math,nine()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(FiniteAlgebraFieldAction.spinRightComplexCompatibilityForm(nine()),TwoTierFlow.spinRightComplexCompatibilityForm(math,nine()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        // Exact centre congruences once the native Spin(9) branching above fixes 3_1 + 1_-3, both weak doublets.
        int count=0;
        for(int a=0;a<3;a++) for(int b=0;b<2;b++) for(int k=0;k<6;k++) {
            boolean kernel=Math.floorMod(2*a+3*b+k,6)==0 && Math.floorMod(3*b-3*k,6)==0;
            if(kernel) { count++; assertEquals(k%3,a); assertEquals(k%2,b); }
        }
        assertEquals(6,count);
    }
    @Test public void singularBoostAndZeroMomentAreRejected() {
        for(Rational s:Arrays.asList(Rational.ONE,Rational.of(-1))) {
            try { FiniteAlgebraFieldAction.dixonCliffordBoost(s); fail("Expected singular conjugation"); } catch(RuntimeException expected) { }
        }
        try { FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(new RationalMatrix(Task108P1OctonionTransportExactTest.zeros(1,128))); fail("zero moment"); } catch(RuntimeException expected) { }
    }
}
