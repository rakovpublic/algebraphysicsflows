package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session23: registered operations through typed flows; no direct owner-method shortcuts. */
public class Task719PlusSession23Test {
    static RationalMatrix matrix(long[][] x) { Rational[][] r=new Rational[x.length][x[0].length]; for(int i=0;i<x.length;i++) for(int j=0;j<x[0].length;j++) r[i][j]=Rational.of(x[i][j]); return new RationalMatrix(r); }
    static RationalVector vector(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void eq(long n,Rational x) { assertEquals(Rational.of(n),x); }
    @Test public void task719AllSevenSplits() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalMatrix in=matrix(new long[][]{{0,3},{2,4},{1,4},{1,4}});
        RationalMatrix r=DAOModuleFlow.semisimpleCommutingRightActions(m,in).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(7,r.rows()); assertEquals(7,r.columns()); int natural=0;
        for(int i=0;i<7;i++) { int count=0; for(int j=0;j<3;j++) { eq(4,r.get(i,2*j).add(r.get(i,2*j+1).multiply(Rational.of(3)))); if(r.get(i,2*j+1).equals(Rational.ONE)) count++; }
            assertTrue(count>0); if(count==3) { natural++; eq(6,r.get(i,6)); } }
        assertEquals(1,natural);
        assertEquals(r,TwoTierFlow.semisimpleCommutingRightActions(m,in).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task719NonSMAndRejectedDomains() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=DAOModuleFlow.semisimpleCommutingRightActions(m,matrix(new long[][]{{0,2},{3,5}})).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(2,r.rows()); eq(3,r.get(0,0)); eq(1,r.get(0,1)); eq(10,r.get(0,2));
        try { DAOModuleFlow.semisimpleCommutingRightActions(m,matrix(new long[][]{{0,3},{2,2}})).collectAlgebraItems(); fail("Impossible faithful action accepted"); } catch(RuntimeException expected) {}
    }
    @Test public void task720FullRankSelectsNaturalSplitConditionally() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalMatrix in=matrix(new long[][]{{0,3},{2,4},{1,4},{1,4}});
        RationalMatrix splits=DAOModuleFlow.semisimpleCommutingRightActions(m,in).<RationalMatrix>collectAlgebraItems().get(0).getResult(); int full=0;
        for(int i=0;i<splits.rows();i++) { long[][] t={{0,3,0,0},{1,2,0,0},{-1,1,0,0},{-1,1,0,0}};
            for(int j=0;j<3;j++) { t[j+1][2]=splits.get(i,2*j).numerator().longValueExact(); t[j+1][3]=splits.get(i,2*j+1).numerator().longValueExact(); }
            RationalMatrix r=DAOModuleFlow.semisimpleOddIntertwinerRank(m,matrix(t)).<RationalMatrix>collectAlgebraItems().get(0).getResult(); eq(8,r.get(0,0)); eq(8,r.get(0,1));
            if(r.get(0,2).equals(Rational.of(8))) { full++; eq(8,r.get(0,5)); }
            assertEquals(r,TwoTierFlow.semisimpleOddIntertwinerRank(m,matrix(t)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
        assertEquals(1,full);
    }
    @Test public void task721SymbolicAnomaly() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalMatrix r=DAOModuleFlow.sixSectorAnomalyPolynomial(m,matrix(new long[][]{{1,0,0},{-3,0,0},{1,1,0},{1,-1,0},{-3,0,-1},{-3,0,1}})).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(2,r.rows());
        for(int i=0;i<r.rows();i++) { eq(1,r.get(i,0)); eq(0,r.get(i,3)); if(r.get(i,1).equals(Rational.of(2))) { eq(0,r.get(i,2)); eq(-18,r.get(i,4)); } else { eq(0,r.get(i,1)); eq(2,r.get(i,2)); eq(18,r.get(i,4)); } }
        RationalMatrix t=DAOModuleFlow.sixSectorAnomalyPolynomial(m,matrix(new long[][]{{1},{0},{0},{0},{0},{0}})).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(2,t.rows());
    }
    @Test public void task722ContinuousAndFiniteKernels() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalMatrix r=DAOModuleFlow.sixSectorContinuousKernel(m,vector(1,-3,4,-2,0,-6)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(64,r.rows()); eq(6,r.get(63,5)); eq(0,r.get(63,7));
        for(int s=0;s<6;s++) { eq(6,r.get(63^(1<<s),5)); eq(0,r.get(63^(1<<s),7)); }
        eq(1,r.get(16,4)); eq(6,r.get(16,5)); eq(12,r.get(16,7)); // only nu: ENTIRE group
        eq(36,r.get(32,5)); eq(11,r.get(32,7)); // only e: centre intersection Z3 x Z2 x mu6
        RationalMatrix twice=DAOModuleFlow.sixSectorContinuousKernel(m,vector(2,-6,8,-4,0,-12)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        eq(12,twice.get(63,5));
    }
    @Test public void task724OppositeClifford() {
        RationalMatrix r=DAOModuleFlow.octonionOppositeCliffordCertificate(new ConcreteMathematics(),vector(0)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        long[] values={8,1,-1,1,-1,64,1,0}; for(int i=0;i<8;i++) eq(values[i],r.get(0,i));
        try { TwoTierFlow.class.getMethod("octonionOppositeCliffordCertificate",ConcreteMathematics.class,RationalVector.class); fail("DA/O operation leaked"); } catch(NoSuchMethodException expected) {}
    }
    @Test public void task729ExistingNativeFirstOrderAndRealCompletion() {
        java.util.List<long[]> rows=new java.util.ArrayList<>(); int[] dims={2,1,1,1,3};
        for(int i=0;i<3;i++) for(int j=3;j<5;j++) for(int a=0;a<dims[i];a++) for(int b=0;b<dims[j];b++) rows.add(new long[]{i,a,j,b,0,i==0?1:-1});
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=DAOModuleFlow.semisimpleGradedFirstOrderCertificate(m,matrix(rows.toArray(new long[0][]))).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        eq(16,r.get(0,0)); eq(8,r.get(0,1)); eq(8,r.get(0,2)); eq(16,r.get(0,3)); eq(0,r.get(0,4));
        int n=rows.size(); for(int k=0;k<n;k++) { long[] v=rows.get(k); rows.add(new long[]{v[2],v[3],v[0],v[1],v[4],-v[5]}); }
        RationalMatrix c=DAOModuleFlow.semisimpleGradedFirstOrderCertificate(m,matrix(rows.toArray(new long[0][]))).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        eq(32,c.get(0,0)); eq(16,c.get(0,1)); eq(16,c.get(0,2)); eq(1,c.get(0,4));
    }
    @Test public void task732CentralLiftRemovesIndependentLeftBlindAssumptionConditionally() {
        java.util.List<long[]> coords=new java.util.ArrayList<>(); int[] dims={2,1,1,1,3};
        for(int i=0;i<3;i++) for(int j=3;j<5;j++) for(int a=0;a<dims[i];a++) for(int b=0;b<dims[j];b++) coords.add(new long[]{i,a,j,b,0,i==0?1:-1});
        ConcreteMathematics m=new ConcreteMathematics(); RationalMatrix desc=matrix(coords.toArray(new long[0][]));
        RationalMatrix full=DAOModuleFlow.semisimpleChiralAnomalyCoefficients(m,desc).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        Rational[][] constraints=new Rational[4][5]; for(Rational[] row:constraints) java.util.Arrays.fill(row,Rational.ZERO);
        for(int r=0;r<full.rows();r++) { int kind=full.get(r,0).numerator().intValueExact(); if(kind==0) constraints[0][full.get(r,1).numerator().intValueExact()]=full.get(r,4);
            if(kind==2) { int factor=full.get(r,1).numerator().intValueExact(); constraints[factor==0?1:2][full.get(r,2).numerator().intValueExact()]=full.get(r,4); } }
        constraints[3][1]=Rational.ONE; constraints[3][3]=Rational.of(-1); // neutral nu = x1-z_lepton
        RationalMatrix C=new RationalMatrix(constraints); assertEquals(3,C.rank());
        RationalMatrix incidence=matrix(new long[][]{{1,0,0,0,-1},{1,0,0,-1,0},{0,1,0,0,-1},{0,0,1,0,-1},{0,1,0,-1,0},{0,0,1,-1,0}});
        assertEquals(4,incidence.rank()); int nonzero=0; long[] normalized={1,-3,4,-2,0,-6};
        for(RationalVector p:C.nullspace()) { RationalVector y=incidence.multiply(p); boolean nz=false; for(int k=0;k<6;k++) nz|=y.get(k).signum()!=0;
            if(nz) { nonzero++; assertTrue(y.get(0).signum()!=0); for(int k=0;k<6;k++) eq(normalized[k],y.get(k).divide(y.get(0))); } }
        assertTrue(nonzero>0);
        RationalMatrix polynomials=DAOModuleFlow.restrictedAnomalies(m,desc,matrix(new long[][]{{0,0},{0,1},{0,-1},{3,0},{-1,0}})).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        for(int r=0;r<polynomials.rows();r++) eq(0,polynomials.get(r,4)); // full mixed cubic identities, not an integer sample
        long[][] plain=new long[coords.size()][5]; for(int r=0;r<plain.length;r++) System.arraycopy(coords.get(r),0,plain[r],0,5);
        RationalMatrix gauge=DAOModuleFlow.semisimpleBimoduleGaugeCertificate(m,matrix(plain)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        eq(5,gauge.get(0,0)); eq(16,gauge.get(0,1)); eq(1,gauge.get(0,3)); eq(15,gauge.get(0,4));
    }
    @Test public void task725AllDerivationsNativeNotBlockAnsatz() {
        RationalMatrix r=TwoTierFlow.twoTierFullDerivationCertificate(new ConcreteMathematics(),vector(0)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        eq(128,r.get(0,0)); eq(20,r.get(0,2)); eq(26,r.get(0,3)); eq(26,r.get(0,4)); eq(12,r.get(0,5)); eq(12,r.get(0,6)); eq(2,r.get(0,7));
        eq(1,r.get(1,0)); eq(1,r.get(1,1)); eq(1,r.get(1,2)); eq(6,r.get(1,3)); eq(6,r.get(1,4)); eq(0,r.get(1,5));
        eq(6,r.get(1,6)); eq(6,r.get(1,7)); eq(1,r.get(2,2));
    }
    @Test public void task726LabelledOrderAndObstruction() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalMatrix d=matrix(new long[][]{{0,2,3},{-2,0,4},{-3,-4,0}});
        RationalMatrix r=DAOModuleFlow.labelledSkewOrder(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(matrix(new long[][]{{0,1,1},{0,0,1},{0,0,0}}),r);
        assertEquals(r,TwoTierFlow.labelledSkewOrder(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        try { DAOModuleFlow.labelledSkewOrder(m,matrix(new long[][]{{0,1,-1},{-1,0,1},{1,-1,0}})).collectAlgebraItems(); fail("Directed cycle accepted"); } catch(RuntimeException expected) {}
        try { DAOModuleFlow.labelledSkewOrder(m,matrix(new long[][]{{0,1,0},{-1,0,1},{0,-1,0}})).collectAlgebraItems(); fail("Non-transitive support accepted"); } catch(RuntimeException expected) {}
    }
}
