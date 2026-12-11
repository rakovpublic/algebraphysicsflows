package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Supplied A6 comparison, not native algebra selection or physical gamma5. */
public class Task091SixFactorExactTest {
    static final int[] SIZES={3,2,1,1,1,1};
    static final int[][] EDGES={{0,1},{2,0},{3,0},{1,2},{2,3},{2,4},{3,5}};
    static RationalMatrix mat(long[][] a){return Task084SpectralExtensionExactTest.mat(a);}
    static RationalMatrix descriptor(boolean doubled) {
        List<int[]> e=new ArrayList<>();for(int[] v:EDGES)e.add(new int[]{v[0],v[1],1,1});
        if(doubled)for(int[] v:EDGES)e.add(new int[]{v[1],v[0],1,-1});
        return SemisimpleChiralAnomalyExactTest.descriptor(SIZES,e.toArray(new int[0][]));
    }
    static RationalMatrix potentials(){return mat(new long[][]{{0,0},{1,0},{-2,0},{4,0},{-2,-1},{4,1}});}
    static int val(RationalMatrix d,int r,int c){return d.get(r,c).numerator().intValueExact();}
    static Rational[][] zeros(int n){Rational[][] a=new Rational[n][n];for(Rational[] r:a)Arrays.fill(r,Rational.ZERO);return a;}
    static RationalMatrix exchange(RationalMatrix d) {
        Rational[][] j=zeros(d.rows());
        for(int r=0;r<d.rows();r++)for(int s=0;s<d.rows();s++)if(d.get(r,0).equals(d.get(s,2))&&d.get(r,1).equals(d.get(s,3))&&d.get(r,2).equals(d.get(s,0))&&d.get(r,3).equals(d.get(s,1)))j[r][s]=Rational.ONE;
        return new RationalMatrix(j);
    }
    static RationalMatrix dirac(boolean generic) {return diracFor(descriptor(true),generic);}
    static RationalMatrix diracFor(RationalMatrix d,boolean generic) {
        int n=d.rows();Rational[][] x=zeros(n);
        for(int r=0;r<n;r++)for(int s=0;s<n;s++) {
            int i=val(d,r,0),k=val(d,s,0),j=val(d,r,2);
            if(i>=k||i==0||!d.get(r,2).equals(d.get(s,2))||!d.get(r,3).equals(d.get(s,3))||d.get(r,5).equals(d.get(s,5)))continue;
            if(!generic && !(i==2&&k==5))continue;
            int weak=(i==1&&k==3&&j==2)?1:0;
            if((SIZES[i]==2&&val(d,r,1)!=weak)||(SIZES[k]==2&&val(d,s,1)!=weak))continue;
            x[r][s]=x[s][r]=Rational.ONE;
        }
        RationalMatrix xx=new RationalMatrix(x),jj=exchange(d);return xx.add(jj.multiply(xx).multiply(jj));
    }
    @Test public void seventeenThirtyFourNondegenerateAndAllOddFirstOrderDirections() {
        assertEquals(17,descriptor(false).rows());assertEquals(34,descriptor(true).rows());
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(descriptor(true));
        assertEquals(Rational.ONE,q.determinant());assertEquals(6,q.rank());assertEquals(q.scale(Rational.of(-1)),q.transpose());
        RationalMatrix c=FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(descriptor(true));
        assertEquals(Rational.of(84),c.get(0,3));assertEquals(Rational.ONE,c.get(0,4));
    }
    @Test public void completeMixedAbelianNonabelianGravityAndWittenAnomaliesVanish() {
        RationalMatrix a=FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(descriptor(false),potentials());
        for(int r=0;r<a.rows();r++)assertEquals("anomaly row "+r,Rational.ZERO,a.get(r,4));
        assertEquals(Rational.ZERO,SemisimpleChiralAnomalyExactTest.coef(a,1,0,0,1));
        assertEquals(Rational.ZERO,SemisimpleChiralAnomalyExactTest.coef(a,1,0,1,1));
    }
    @Test public void actualChannelsIncludeUniqueChargedSingletButNoPureXSinglet() {
        RationalMatrix c=FiniteDiracSpectralAction.semisimpleOddScalarChannels(descriptor(true),potentials());
        assertEquals(8,c.rows());assertEquals(11,c.columns());int sum=0,singlets=0;
        for(int r=0;r<c.rows();r++) {
            sum+=val(c,r,8);
            if(val(c,r,6)==1&&val(c,r,7)==1) {
                singlets++;assertEquals(2,val(c,r,0));assertEquals(5,val(c,r,1));assertEquals(3,val(c,r,2));
                assertEquals(Rational.of(-6),c.get(r,9));assertEquals(Rational.of(-1),c.get(r,10));
            }
        }
        assertEquals(21,sum);assertEquals(1,singlets);
    }
    @Test public void actualSOnlyAndGenericColourPreservingOneFormsAndRealStructures() {
        RationalMatrix d=descriptor(true),p=SemisimpleChiralAnomalyExactTest.plain(d),j=exchange(d);
        assertEquals(RationalMatrix.identity(34),j.multiply(j));
        for(boolean generic:new boolean[]{false,true}) {
            RationalMatrix op=dirac(generic);assertEquals(op,op.transpose());assertEquals(op,j.multiply(op).multiply(j));
            assertEquals(op,FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(op,d));
            for(int r=0;r<34;r++)for(int s=0;s<34;s++)if(!op.get(r,s).equals(Rational.ZERO))assertFalse(d.get(r,5).equals(d.get(s,5)));
            assertEquals(generic?18:2,FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(op,p).rank());
        }
    }
    @Test public void singletMassRankAndActualSpectralTracePolynomial() {
        RationalMatrix s=dirac(false),s2=s.multiply(s);assertEquals(4,s.rank());
        assertEquals(Rational.of(4),s2.trace());assertEquals(Rational.of(4),s2.multiply(s2).trace());
        assertEquals(s2,s2.multiply(s2)); // chosen |S|=1; no inferred cutoff coefficients
    }
    @Test public void directExtraPairMassRemainsFirstOrderForbidden() {
        RationalMatrix d=descriptor(true);Rational[][] x=zeros(34);
        for(int r=0;r<34;r++)for(int s=0;s<34;s++)if(val(d,r,0)==2&&val(d,r,2)==4&&val(d,s,0)==5&&val(d,s,2)==3)x[r][s]=x[s][r]=Rational.ONE;
        RationalMatrix op=new RationalMatrix(x);assertFalse(op.isZero());assertTrue(FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(op,d).isZero());
    }
    @Test public void scalarBreakingLeavesRankFourLockedIntersection() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(descriptor(true));Rational[][] f=new Rational[5][6];for(Rational[] row:f)Arrays.fill(row,Rational.ZERO);
        for(int k=0;k<6;k++)f[k==5?2:k][k]=Rational.ONE;
        RationalMatrix a=new RationalMatrix(f),locked=a.multiply(q).multiply(a.transpose());assertEquals(4,locked.rank());assertEquals(Rational.ZERO,locked.determinant());
    }
    @Test public void fullLeftDeterminantNeedsKernelPhaseNotASilentCharacterExchange() {
        RationalMatrix d=descriptor(true);Rational t=Rational.ZERO,x=Rational.ZERO;
        for(int r=0;r<d.rows();r++){int i=val(d,r,0);t=t.add(potentials().get(i,0));x=x.add(potentials().get(i,1));}
        assertEquals(Rational.of(16),t);assertEquals(Rational.ZERO,x);
        // The all-complex common phase IS available, unlike a quaternion-restricted lift.
        Rational c=Rational.of(-8,17);assertEquals(Rational.ZERO,t.add(c.multiply(Rational.of(34))));
        Rational[][] b=new Rational[6][2];for(int i=0;i<6;i++){b[i][0]=potentials().get(i,0).add(c);b[i][1]=potentials().get(i,1);}
        assertEquals(FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(descriptor(false),potentials()),FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(descriptor(false),new RationalMatrix(b)));
    }
    @Test public void lowEnergyFifteenStateModuleHasSixtyOddDirectionsButThreeDoublets() {
        int[][] edges={{0,1,1,1},{2,0,1,1},{3,0,1,1},{1,2,1,1},{2,4,1,1},{1,0,1,-1},{0,2,1,-1},{0,3,1,-1},{2,1,1,-1},{4,2,1,-1}};
        RationalMatrix d=SemisimpleChiralAnomalyExactTest.descriptor(new int[]{3,2,1,1,1},edges);
        assertEquals(30,d.rows());assertEquals(Rational.of(60),FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(d).get(0,3));
        assertEquals(4,FiniteDiracSpectralAction.semisimpleChiralIntersection(d).rank());
        assertEquals(12,FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(diracFor(d,true),SemisimpleChiralAnomalyExactTest.plain(d)).rank());
    }
    @Test public void bothTypedFacadesReachCandidateChannelsAndExistingExactOperations() {
        ConcreteMathematics m=new ConcreteMathematics();RationalMatrix d=descriptor(true),b=potentials();
        RationalMatrix c=FiniteDiracSpectralAction.semisimpleOddScalarChannels(d,b);
        assertEquals(c,DAOModuleFlow.oddScalarChannels(m,d,b).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(c,TwoTierFlow.oddScalarChannels(m,d,b).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(d);
        assertEquals(q,DAOModuleFlow.semisimpleChiralIntersection(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(q,TwoTierFlow.semisimpleChiralIntersection(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        RationalMatrix forms=FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(dirac(false),SemisimpleChiralAnomalyExactTest.plain(d));
        assertEquals(forms,DAOModuleFlow.innerOneForms(m,dirac(false),SemisimpleChiralAnomalyExactTest.plain(d)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(forms,TwoTierFlow.innerOneForms(m,dirac(false),SemisimpleChiralAnomalyExactTest.plain(d)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void noChannelUsesExplicitSentinelNotAFictitiousScalar() {
        RationalMatrix d=SemisimpleChiralAnomalyExactTest.descriptor(new int[]{1,1},new int[][]{{0,1,1,1},{1,0,1,-1}});
        RationalMatrix c=FiniteDiracSpectralAction.semisimpleOddScalarChannels(d,RationalMatrix.identity(2));assertEquals(1,c.rows());assertEquals(Rational.of(-1),c.get(0,0));assertEquals(Rational.ZERO,c.get(0,8));
    }
    @Test(expected=MathFailure.class) public void wrongPotentialRowsRejected(){FiniteDiracSpectralAction.semisimpleOddScalarChannels(descriptor(true),RationalMatrix.identity(5));}
    @Test(expected=MathFailure.class) public void ungradedDescriptorRejected(){FiniteDiracSpectralAction.semisimpleOddScalarChannels(SemisimpleChiralAnomalyExactTest.plain(descriptor(true)),potentials());}
}
