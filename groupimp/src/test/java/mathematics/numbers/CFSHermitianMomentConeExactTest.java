package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.linear.ComplexRationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
public class CFSHermitianMomentConeExactTest {
    private static algebraflow.imp.AlgebraFlow<FiniteCausalFermionSystem> flow(ConcreteMathematics m,FiniteCausalFermionSystem f){return new algebraflow.imp.AlgebraFlow<>(new algebraflow.imp.ListAlgebraInput<>(m.ccdrFinitePaths.cfsMeasures,Collections.singletonList(f)),m,m.ccdrFinitePaths.cfsMeasures.getAlgebraName());}
    private static RationalMatrix table(Rational a,Rational r){Rational[][] out=new Rational[6][5];for(int k=0;k<6;k++){Arrays.fill(out[k],Rational.ZERO);out[k][0]=Rational.of(1,6);out[k][1]=a;out[k][2+k/2]=k%2==0?r:r.negate();}return new RationalMatrix(out);}
    @Test public void sixComplexPauliProjectorsIntegrateNativelyAndAttainTheBound(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE);
        assertEquals(Rational.of(1,6),f.action());assertEquals(Rational.of(1,3),f.boundednessFunctional());assertEquals(Rational.ONE,f.traceConstraintValue());
        RationalMatrix c=f.hermitianMomentConeCertificate();assertEquals(Rational.of(1,4),c.get(0,2));assertEquals(Rational.ZERO,c.get(0,3));for(int i=6;i<12;i++)assertEquals(Rational.ZERO,c.get(0,i));
        assertThrows(MathFailure.class,()->f.operator(2));assertThrows(MathFailure.class,f::operators);
        assertEquals(f.pauliTable(),FiniteCausalFermionSystem.fromPauliTable(f.pauliTable()).pauliTable());
    }
    @Test public void determinantDepthCertificateIncludesGenuinelyIndefiniteComplexSupport(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(table(Rational.of(1,2),Rational.of(3,5)));
        RationalMatrix c=f.hermitianMomentConeCertificate();assertEquals(Rational.of(11,100),c.get(0,3));assertTrue(c.get(0,9).signum()>0);assertTrue(f.action().compareTo(Rational.of(1,6))>0);assertEquals(Rational.ZERO,c.get(0,11));
        for(int i=6;i<11;i++)assertTrue(c.get(0,i).signum()>=0);
    }
    @Test public void clippingGapIsRetainedNotDropped(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(new Rational[][]{
            {Rational.of(1,2),Rational.of(1,2),Rational.ZERO,Rational.ZERO,Rational.of(3,5)},
            {Rational.of(1,2),Rational.of(1,2),Rational.of(12,25),Rational.ZERO,Rational.of(-9,25)}}));
        RationalMatrix c=f.hermitianMomentConeCertificate();assertTrue(c.get(0,10).signum()>0);assertEquals(Rational.ZERO,c.get(0,11));
    }
    @Test public void outsideMomentConeIsInconclusiveNotAGlobalMinimumClaim(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(table(Rational.of(1,2),Rational.ONE));
        assertTrue(f.action().signum()>0);assertThrows(MathFailure.class,f::hermitianMomentConeCertificate);
    }
    @Test public void pauliFixedSupportWeightHessianIsPositiveDefiniteWithExactSpectrum(){
        RationalMatrix h=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE).hermitianWeightHessian();
        assertEquals(h,h.transpose());assertEquals(Arrays.asList(Rational.of(1,2),Rational.ONE,Rational.of(2)),h.rationalEigenvalues());
        assertEquals(2,h.eigenvalueMultiplicity(Rational.of(1,2)));assertEquals(3,h.eigenvalueMultiplicity(Rational.ONE));assertEquals(1,h.eigenvalueMultiplicity(Rational.of(2)));
    }
    @Test public void legacyRealChartAndHermitianEmbeddingAgreeExactly(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.model();List<ComplexRationalMatrix> xs=new ArrayList<>();for(RationalMatrix x:f.operators())xs.add(ComplexRationalMatrix.real(x));
        FiniteCausalFermionSystem g=FiniteCausalFermionSystem.ofHermitian(xs,f.weights());assertEquals(f.action(),g.action());assertEquals(f.boundednessFunctional(),g.boundednessFunctional());assertEquals(f.operators(),g.operators());
        for(int i=0;i<f.size();i++)for(int j=0;j<f.size();j++){assertEquals(f.lagrangian(i,j),g.lagrangian(i,j));assertEquals(f.spectralWeightSquared(i,j),g.spectralWeightSquared(i,j));assertEquals(f.spectralWeightSumSquared(i,j),g.spectralWeightSumSquared(i,j));}
    }
    @Test public void scalingZeroTraceAndZeroWeightBoundaryCasesAreExplicit(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.of(3),Rational.of(2));assertEquals(Rational.of(8,27),f.action());assertEquals(Rational.ZERO,f.hermitianMomentConeCertificate().get(0,11));
        FiniteCausalFermionSystem z=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ZERO);assertEquals(Rational.ZERO,z.action());assertEquals(Rational.ZERO,z.hermitianMomentConeCertificate().get(0,11));
        RationalMatrix t=table(Rational.of(1,2),Rational.of(1,2));Rational[][] a=new Rational[7][5];for(int i=0;i<6;i++)for(int j=0;j<5;j++)a[i][j]=t.get(i,j);a[6]=new Rational[]{Rational.ZERO,Rational.ZERO,Rational.of(100),Rational.ZERO,Rational.ZERO};assertEquals(Rational.of(1,6),FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(a)).hermitianMomentConeCertificate().get(0,4));
    }
    @Test public void invalidSupportIsRejectedWithoutChangingTheSpinDomain(){
        assertThrows(IllegalArgumentException.class,()->FiniteCausalFermionSystem.fromPauliTable(table(Rational.ONE,Rational.of(1,2))));
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.fromPauliTable(RationalMatrix.identity(2)));
        assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ZERO,Rational.ONE));
        assertThrows(IllegalArgumentException.class,()->FiniteCausalFermionSystem.ofHermitian(Collections.singletonList(ComplexRationalMatrix.identity(2)),Collections.singletonList(Rational.ONE)));
    }
    @Test public void fullHermitianBoundednessCertificateWorksOutsideTheActionMomentCone(){
        FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(table(Rational.of(1,2),Rational.ONE));RationalMatrix c=f.hermitianBoundednessCertificate();assertTrue(c.get(0,3).compareTo(c.get(0,2))>0);
        assertEquals(Rational.of(1,3),c.get(0,6));for(int k=7;k<12;k++)assertTrue(c.get(0,k).signum()>=0);assertEquals(Rational.ZERO,c.get(0,12));assertEquals(Rational.ZERO,c.get(0,13));assertTrue(c.get(0,5).compareTo(c.get(0,6))>0);
    }
    @Test public void globalBoundednessEqualityAndSignedTraceAreExact(){
        for(Rational t:Arrays.asList(Rational.of(-2),Rational.ZERO,Rational.of(2))){FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(table(t.divide(Rational.of(2)),t.signum()<0?t.negate().divide(Rational.of(2)):t.divide(Rational.of(2))));RationalMatrix c=f.hermitianBoundednessCertificate();assertEquals(t.pow(4).divide(Rational.of(3)),c.get(0,5));for(int k=7;k<14;k++)assertEquals(Rational.ZERO,c.get(0,k));}
    }
    @Test public void twelveRationalIndefinitePointsStrictlyBeatTheRankOneActionAtALooseBound(){
        Rational[][] rows=new Rational[12][5];int k=0;
        for(int zero=0;zero<3;zero++)for(int s:new int[]{-1,1})for(int t:new int[]{-1,1}){
            Arrays.fill(rows[k],Rational.ZERO);rows[k][0]=Rational.of(1,12);rows[k][1]=Rational.of(1,2);rows[k][2+(zero+1)%3]=Rational.of(s,2);rows[k][2+(zero+2)%3]=Rational.of(13*t,16);k++;
        }
        ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem f=m.rectangularMatrices.algebra().buildAlgebraItem(new RationalMatrix(rows)).<FiniteCausalFermionSystem>performAlgebraTransfer("CCDRFinitePath.cfs-from-pauli-table").getResult();
        assertEquals(Rational.ONE,f.hermitianBoundednessCertificate().get(0,0));assertEquals(Rational.ONE,f.traceConstraintValue());assertEquals(Rational.of(233,1536),f.action());assertEquals(Rational.of(100595,49152),f.boundednessFunctional());assertTrue(f.action().compareTo(Rational.of(1,6))<0);
        for(int i=0;i<12;i++)for(int j=0;j<12;j++)assertEquals(i==j?Rational.of(233,128):Rational.ZERO,f.lagrangian(i,j));
        assertThrows(MathFailure.class,f::hermitianMomentConeCertificate);assertEquals(Rational.ZERO,f.hermitianBoundednessCertificate().get(0,12));
        assertEquals(f.action(),flow(m,f).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-action").<Rational>collectAlgebraItems().get(0).getResult());
    }
    @Test public void boundednessGapExcludesTheOutsideConeBelowTheExplicitGlobalActionThreshold(){
        // If D>A>=T^2/(4V), B>(28/3)A^2>=7T^4/(12V^2).
        for(Rational d:Arrays.asList(Rational.of(1,4),Rational.of(1,2),Rational.ONE)){
            Rational a=Rational.of(1,4),bLower=a.pow(2).multiply(Rational.of(16,3)).add(a.multiply(d).multiply(Rational.of(8,3))).add(d.pow(2).multiply(Rational.of(4,3)));
            assertTrue(bLower.compareTo(Rational.of(7,12))>=0);
        }
        assertEquals(Rational.of(7,12),Rational.of(28,3).multiply(Rational.of(1,4).pow(2)));
    }
    @Test public void allEightOperationsUseExistingRegisteredCarrierAndTypedFlows(){
        ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem f=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE);
        FiniteCausalFermionSystem built=m.rectangularMatrices.algebra().buildAlgebraItem(f.pauliTable()).<FiniteCausalFermionSystem>performAlgebraTransfer("CCDRFinitePath.cfs-from-pauli-table").getResult();assertEquals(f.action(),built.action());
        String[] names={"cfs-pauli-table","cfs-hermitian-moment-cone","cfs-hermitian-weight-hessian","cfs-hermitian-boundedness-certificate"};RationalMatrix[] values={f.pauliTable(),f.hermitianMomentConeCertificate(),f.hermitianWeightHessian(),f.hermitianBoundednessCertificate()};
        for(int k=0;k<names.length;k++)assertEquals(values[k],flow(m,f).performAlgebraTransfer("CCDRFinitePath."+names[k]).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(f.action(),flow(m,f).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-action").<Rational>collectAlgebraItems().get(0).getResult());
        assertEquals(f.boundednessFunctional(),flow(m,f).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-boundedness").<Rational>collectAlgebraItems().get(0).getResult());
        FiniteCausalFermionSystem g=m.finiteVectors.algebra().buildAlgebraItem(new RationalVector(new Rational[]{Rational.ONE,Rational.ONE})).<FiniteCausalFermionSystem>performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-rank-one-minimum").getResult();assertEquals(f.pauliTable(),g.pauliTable());
    }
}
