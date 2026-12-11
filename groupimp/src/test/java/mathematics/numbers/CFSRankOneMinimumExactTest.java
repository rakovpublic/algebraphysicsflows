package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class CFSRankOneMinimumExactTest {
    private static RationalMatrix matrix(long a,long b,long c) {
        return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.of(b)},{Rational.of(b),Rational.of(c)}});
    }
    @Test public void actualNoncommutingMeasureAttainsExactGlobalRestrictedMinimum() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.rankOneMinimum(Rational.ONE,Rational.ONE);
        assertEquals(Rational.of(3,16),s.action()); assertEquals(Rational.of(3,8),s.boundednessFunctional());
        assertFalse(s.operator(0).multiply(s.operator(2)).equals(s.operator(2).multiply(s.operator(0))));
        RationalMatrix c=s.rankOneMomentCertificate();
        for(int i=5;i<9;i++) assertEquals(Rational.ZERO,c.get(0,i));
        assertTrue(s.action().compareTo(Rational.of(481,2500))<0);
        assertTrue(s.action().compareTo(Rational.of(1,4))<0);
    }
    @Test public void volumeTraceScalingAndZeroTraceAreIncluded() {
        for(Rational v:Arrays.asList(Rational.of(2),Rational.of(7,3))) for(Rational t:Arrays.asList(Rational.ZERO,Rational.ONE,Rational.of(5,2))) {
            FiniteCausalFermionSystem s=FiniteCausalFermionSystem.rankOneMinimum(v,t);
            RationalMatrix c=s.rankOneMomentCertificate(); assertEquals(v,c.get(0,0)); assertEquals(t,c.get(0,1));
            assertEquals(t.pow(4).divide(v.pow(2)).multiply(Rational.of(3,16)),s.action()); assertEquals(Rational.ZERO,c.get(0,8));
            assertEquals(s.action().multiply(Rational.of(2)),s.boundednessFunctional());
        }
    }
    @Test public void variableTracesAndAnisotropyGiveIndependentNonnegativeGaps() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Arrays.asList(matrix(1,0,0),matrix(0,0,2),matrix(1,1,1)),Arrays.asList(Rational.of(1,2),Rational.of(1,3),Rational.of(1,6)));
        RationalMatrix c=s.rankOneMomentCertificate(); assertEquals(Rational.ZERO,c.get(0,8));
        assertTrue(c.get(0,5).signum()>0); assertTrue(c.get(0,6).signum()>0); assertTrue(c.get(0,7).signum()>0);
        assertEquals(s.action().subtract(c.get(0,4)),c.get(0,5).add(c.get(0,6)).add(c.get(0,7)));
        FiniteCausalFermionSystem ignored=FiniteCausalFermionSystem.of(Arrays.asList(matrix(0,0,0),matrix(2,0,-1)),Arrays.asList(Rational.ONE,Rational.ZERO));
        assertEquals(Rational.ZERO,ignored.rankOneMomentCertificate().get(0,3));
    }
    @Test public void supportingELInequalityUsesActualMixedSpectralActionBeyondRankOne() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.rankOneMinimum(Rational.ONE,Rational.ONE);
        int checked=0;
        for(int a=-2;a<=2;a++) for(int b=-2;b<=2;b++) for(int c=-2;c<=2;c++) if(a*c-b*b<=0) {
            RationalMatrix x=matrix(a,b,c),cert=s.rankOneSupportingPotential(x);
            assertEquals(Rational.ZERO,cert.get(0,2)); assertTrue(cert.get(0,1).signum()>=0);
            Rational independent=Rational.of(3).multiply(x.trace().pow(2)).subtract(x.determinant().multiply(Rational.of(4))).divide(Rational.of(16));
            assertEquals(independent,cert.get(0,0)); checked++;
        }
        assertTrue(checked>70);
        for(RationalMatrix x:s.operators()) assertEquals(Rational.ZERO,s.rankOneSupportingPotential(x).get(0,1));
        // Rank-two insertion is not in the moment-bound subclass but is in the EL test.
        assertTrue(s.rankOneSupportingPotential(matrix(2,0,-1)).get(0,1).signum()>0);
    }
    @Test public void genuineSupportMixtureHasNonnegativeFirstVariation() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.rankOneMinimum(Rational.ONE,Rational.ONE);
        Rational e=Rational.of(1,10); List<RationalMatrix> xs=new ArrayList<>(s.operators()); xs.add(matrix(2,0,-1));
        List<Rational> ws=new ArrayList<>(); for(int i=0;i<4;i++) ws.add(Rational.ONE.subtract(e).divide(Rational.of(4))); ws.add(e);
        FiniteCausalFermionSystem mix=FiniteCausalFermionSystem.of(xs,ws);
        assertEquals(Rational.ONE,mix.traceConstraintValue());
        Rational cross=s.rankOneSupportingPotential(matrix(2,0,-1)).get(0,0);
        Rational predicted=Rational.ONE.subtract(e).pow(2).multiply(s.action()).add(Rational.of(2).multiply(e).multiply(Rational.ONE.subtract(e)).multiply(cross)).add(e.pow(2).multiply(Rational.of(9,2)));
        assertEquals(predicted,mix.action()); assertTrue(cross.subtract(s.action()).signum()>0);
    }
    @Test public void invalidDomainsAreRejectedRatherThanCalledGlobalMinima() {
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.rankOneMinimum(Rational.ZERO,Rational.ONE));
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.rankOneMinimum(Rational.ONE,Rational.of(-1)));
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.of(Arrays.asList(matrix(2,0,-1)),Arrays.asList(Rational.ONE)).rankOneMomentCertificate());
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.of(Arrays.asList(matrix(-1,0,0)),Arrays.asList(Rational.ONE)).rankOneMomentCertificate());
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.rankOneMinimum(Rational.of(2),Rational.ONE).rankOneSupportingPotential(matrix(1,0,0)));
        assertThrows(IllegalArgumentException.class,()->FiniteCausalFermionSystem.rankOneMinimum(Rational.ONE,Rational.ONE).rankOneSupportingPotential(matrix(1,0,1)));
    }
    @Test public void allThreeNewCFSOperationsRunThroughOriginalTypedFlows() {
        ConcreteMathematics math=new ConcreteMathematics(); RationalVector params=new RationalVector(Rational.ONE,Rational.ONE);
        AlgebraFlow<RationalVector> input=new AlgebraFlow<>(new ListAlgebraInput<>(math.finiteVectors.algebra(),Collections.singletonList(params)),math,math.finiteVectors.algebra().getAlgebraName());
        FiniteCausalFermionSystem s=input.<FiniteCausalFermionSystem>performAlgebraTransfer("CCDRFinitePath.cfs-rank-one-minimum").<FiniteCausalFermionSystem>collectAlgebraItems().get(0).getResult();
        AlgebraFlow<FiniteCausalFermionSystem> flow=new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(s)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName());
        assertEquals(s.rankOneMomentCertificate(),flow.<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.cfs-rank-one-moments").<RationalMatrix>collectAlgebraItems().get(0).getResult());
        AlgebraFlow<FiniteCausalFermionSystem> again=new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(s)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName());
        assertEquals(s.rankOneSupportingPotential(matrix(2,0,-1)),again.performLeftProjectionOperation("CCDRFinitePath.cfs-rank-one-supporting-potential",matrix(2,0,-1)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
}
