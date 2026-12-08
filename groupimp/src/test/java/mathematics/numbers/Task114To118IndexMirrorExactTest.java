package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Tasks114-118. P1/P4: chiral-index rigidity under non-flat colour transport and the
 * on-site index law on native CDT strips. P2/P5: two-dimensional (sprinkling) orders and
 * order-complex chain counts. P3/P6: complex-conjugation mirror symmetry of the actual
 * n=1 CFS action. All are finite exact statements; none is an SM derivation. */
public class Task114To118IndexMirrorExactTest {
    static RationalVector axis(int i) { return RationalMatrix.identity(8).row(i); }
    static Rational q(long n) { return Rational.of(n); }
    static void row(RationalMatrix m,int r,long... values) {
        for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c));
    }
    static FiniteCausalTriangulation strip(boolean periodic,int... l) {
        return periodic?FiniteCausalTriangulation.fromPeriodicLayers(l):FiniteCausalTriangulation.fromLayers(l);
    }
    @Test public void nonFlatColourTransportCannotChangeTheChiralIndex() {
        // cylinder: flat (8,8) -> twisted (2,2); triplet zero modes are lifted in PAIRS, index stays 0
        for(int[] l:Arrays.asList(new int[]{3,3},new int[]{3,4})) {
            RationalMatrix c=FiniteAlgebraFieldAction.octonionTwistedChiralIndexCertificate(strip(true,l),axis(4));
            int v=l[0]+l[1];
            row(c,0,v,2*v,v,0,0,1);
            row(c,1,2,2,0,0,8,8);
            row(c,2,2,2,0,0,0,0);
            assertEquals(Rational.of(1536,625),c.get(3,0)); assertEquals(q(4),c.get(3,1));
        }
        // disk: chi=1 forces ker_ev-ker_odd=8 = 2 (singlet) + 6 (triplet), SAME sign for both summands
        RationalMatrix d=FiniteAlgebraFieldAction.octonionTwistedChiralIndexCertificate(strip(false,2,2),axis(4));
        row(d,0,4,5,2,1,0,1);
        row(d,1,8,0,8,8,8,0);
        row(d,2,2,0,2,6,0,6);
    }
    @Test public void twistedCertificateFlowsNativelyAndRejectsAScalarAxis() {
        Rational[] in=new Rational[11]; for(int k=0;k<8;k++) in[k]=axis(4).get(k); in[8]=Rational.ZERO; in[9]=q(2); in[10]=q(2);
        assertEquals(FiniteAlgebraFieldAction.octonionTwistedChiralIndexCertificate(strip(false,2,2),axis(4)),
            DAOModuleFlow.octonionCdtTwistedChiralIndexCertificate(new ConcreteMathematics(),new RationalVector(in)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        try { FiniteAlgebraFieldAction.octonionTwistedChiralIndexCertificate(strip(false,2,2),axis(0)); fail("scalar is not a complex structure"); } catch(RuntimeException expected) { }
    }
    @Test public void onSiteIndexLawHoldsAndForcesUniformFibresUnderRefinement() {
        int[][] fibres={{1,1,1},{3,1,0},{1,2,3},{2,0,1},{0,1,0},{5,3,2}};
        List<FiniteCausalTriangulation> ts=Arrays.asList(strip(false,2,2),strip(false,3,3),strip(false,2,3,2),strip(true,3,3),strip(true,3,4),strip(true,3,3,3),strip(true,4,5,4));
        for(FiniteCausalTriangulation t:ts) for(int[] m:fibres) {
            RationalMatrix r=FiniteAlgebraFieldAction.cdtOnSiteIndexLaw(t,m[0],m[1],m[2]);
            assertEquals(Rational.ONE,r.get(0,7));
            if(m[0]==m[1] && m[1]==m[2]) assertEquals(r.get(0,4).multiply(q(m[0])),r.get(0,5));
        }
        // fibre (3,1,0): bulk-stable (m0-3m1+2m2=0) but index = chi*3 + E_bd: grows with slice length
        assertEquals(q(6),FiniteAlgebraFieldAction.cdtOnSiteIndexLaw(strip(true,3,3),3,1,0).get(0,5));
        assertEquals(q(9),FiniteAlgebraFieldAction.cdtOnSiteIndexLaw(strip(true,4,5),3,1,0).get(0,5));
        // uniform fibres on every periodic CDT strip: index 0 for every irrep
        for(FiniteCausalTriangulation t:ts.subList(3,7)) assertEquals(Rational.ZERO,FiniteAlgebraFieldAction.cdtOnSiteIndexLaw(t,7,7,7).get(0,5));
        ConcreteMathematics math=new ConcreteMathematics();
        RationalVector in=new RationalVector(new Rational[]{q(3),q(1),q(0),Rational.ONE,q(3),q(3)});
        RationalMatrix expected=FiniteAlgebraFieldAction.cdtOnSiteIndexLaw(strip(true,3,3),3,1,0);
        assertEquals(expected,DAOModuleFlow.cdtOnSiteIndexLaw(math,in).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(expected,TwoTierFlow.cdtOnSiteIndexLaw(math,in).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void twoDimensionalOrdersRealiseEverySphereAndEulerIndex() {
        // ordinal sum of k two-antichains = join of k copies of S^0 = S^{k-1}
        int[][] perms={{1,0},{1,0,3,2},{1,0,3,2,5,4},{1,0,3,2,5,4,7,6}};
        int[][] betti={{2},{1,1},{1,0,1},{1,0,0,1}};
        long[][] chains={{2},{4,4},{6,12,8},{8,24,32,16}};
        for(int k=0;k<perms.length;k++) {
            FiniteCausalSet c=FiniteCausalSet.twoDimensionalOrder(perms[k]);
            assertArrayEquals(betti[k],c.orderComplexBettiNumbers());
            assertArrayEquals(chains[k],c.orderComplexChainCounts());
            long chi=0,bchi=0; for(int i=0;i<chains[k].length;i++) { chi+=(i%2==0?1:-1)*chains[k][i]; bchi+=(i%2==0?1:-1)*betti[k][i]; }
            assertEquals(bchi,chi);
        }
        // a sprinkling-type 2D order with a global min and max is a cone: contractible
        assertArrayEquals(new int[]{1,0,0,0},FiniteCausalSet.twoDimensionalOrder(new int[]{0,2,1,4,3,5}).orderComplexBettiNumbers());
        try { FiniteCausalSet.twoDimensionalOrder(new int[]{0,0,1}); fail("not a permutation"); } catch(IllegalArgumentException expected) { }
        ConcreteMathematics math=new ConcreteMathematics();
        RationalMatrix p=new RationalMatrix(new Rational[][]{{q(1),q(0),q(3),q(2),q(5),q(4)}});
        assertEquals(new RationalVector(new Rational[]{q(1),q(0),q(1)}),
            math.flow(math.rectangularMatrices,Collections.singletonList(p)).performAlgebraTransfer("CCDRFinitePath.cst-two-dimensional-order-betti").<RationalVector>collectAlgebraItems().get(0).getResult());
        Rational[][] m=new Rational[4][4]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[0][2]=m[0][3]=m[1][2]=m[1][3]=Rational.ONE;
        assertEquals(new RationalVector(new Rational[]{q(4),q(4)}),
            math.flow(math.rectangularMatrices,Collections.singletonList(new RationalMatrix(m))).performAlgebraTransfer("CCDRFinitePath.cst-order-complex-chain-counts").<RationalVector>collectAlgebraItems().get(0).getResult());
    }
    @Test public void expectedEulerIndexOfRandomTwoDimensionalOrdersIsOneMinusLaguerre() {
        // exhaustive over all N! permutation orders: E[chi] = sum_j (-1)^(j-1) C(N,j)/j! = 1 - L_N(1)
        for(int n=1;n<=6;n++) {
            List<int[]> perms=new ArrayList<>(); permute(new int[n],new boolean[n],0,perms);
            Rational sum=Rational.ZERO;
            for(int[] p:perms) { long[] c=FiniteCausalSet.twoDimensionalOrder(p).orderComplexChainCounts(); long chi=0; for(int k=0;k<c.length;k++) chi+=(k%2==0?1:-1)*c[k]; sum=sum.add(q(chi)); }
            Rational mean=sum.divide(q(perms.size())),laguerre=Rational.ZERO; long binom=1,fact=1;
            for(int j=0;j<=n;j++) { if(j>0) { binom=binom*(n-j+1)/j; fact*=j; } laguerre=laguerre.add(Rational.of((j%2==0?1:-1)*binom,fact)); }
            assertEquals("N="+n,Rational.ONE.subtract(laguerre),mean);
        }
    }
    static void permute(int[] p,boolean[] used,int k,List<int[]> out) {
        if(k==p.length) { out.add(p.clone()); return; }
        for(int x=0;x<p.length;x++) if(!used[x]) { used[x]=true; p[k]=x; permute(p,used,k+1,out); used[x]=false; }
    }
    @Test public void cfsActionIsMirrorSymmetricWhileTheTripleOrientationIsOdd() {
        Rational h=Rational.of(1,2);
        // chiral three-atom support: Bloch vectors e_x,e_y,e_z (radius 1/2), a=1/2 (rank one)
        RationalMatrix table=new RationalMatrix(new Rational[][]{{Rational.of(1,3),h,h,Rational.ZERO,Rational.ZERO},
            {Rational.of(1,3),h,Rational.ZERO,h,Rational.ZERO},{Rational.of(1,3),h,Rational.ZERO,Rational.ZERO,h}});
        FiniteCausalFermionSystem chiral=FiniteCausalFermionSystem.fromPauliTable(table);
        RationalMatrix c=chiral.hermitianMirrorCertificate();
        assertEquals(c.get(0,0),c.get(0,1)); assertEquals(c.get(0,2),c.get(0,3)); assertEquals(c.get(0,4),c.get(0,5));
        assertEquals(Rational.ZERO,c.get(1,0)); assertEquals(Rational.ZERO,c.get(1,5));
        assertEquals(q(6),c.get(1,2)); assertEquals(Rational.ZERO,c.get(1,1)); // the 3! orderings of {x,y,z}: Im tr = +-1/4, reversed by conj
        assertEquals(Rational.ONE,c.get(1,3)); assertEquals(Rational.ZERO,c.get(1,4));
        // known minimiser / competitor families are ACHIRAL: conj rho = rho as a weighted set
        for(FiniteCausalFermionSystem m:Arrays.asList(FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE),
                FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,Rational.of(3,4)),
                FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.of(17,21),Rational.of(14,15)))) {
            RationalMatrix x=m.hermitianMirrorCertificate();
            assertEquals(x.get(0,0),x.get(0,1)); assertEquals(Rational.ONE,x.get(1,4)); assertEquals(Rational.ONE,x.get(1,3));
            assertEquals(Rational.ZERO,x.get(1,1)); assertEquals(Rational.ZERO,x.get(1,0));
        }
        RationalMatrix six=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE).hermitianMirrorCertificate();
        assertEquals(Rational.of(1,6),six.get(0,0)); assertEquals(q(48),six.get(1,2));
        ConcreteMathematics math=new ConcreteMathematics();
        assertEquals(c,DAOModuleFlow.hermitianMirrorCertificate(math,chiral).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(c,TwoTierFlow.hermitianMirrorCertificate(math,chiral).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(chiral.hermitianTripleTraceTable(),chiral.hermitianComplexConjugate().hermitianComplexConjugate().hermitianTripleTraceTable());
        assertFalse(chiral.hermitianTripleTraceTable().equals(chiral.hermitianComplexConjugate().hermitianTripleTraceTable()));
    }
}
