package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 15 (Tasks116, 119-122 and the Pachner index law). Exact finite statements on the
 * actual native carriers; none is a Standard Model derivation. */
public class Task116To122CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static Rational q(String s) { String[] p=s.split("/"); return p.length==1?new Rational(new java.math.BigInteger(p[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(p[0]),new java.math.BigInteger(p[1])); }
    static void row(RationalMatrix m,int r,long... values) {
        for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c));
    }
    static FiniteCausalTriangulation strip(boolean periodic,int... l) {
        return periodic?FiniteCausalTriangulation.fromPeriodicLayers(l):FiniteCausalTriangulation.fromLayers(l);
    }
    static RationalVector vec(Rational... x) { return new RationalVector(x); }

    @Test public void task116NineFrameSecondOrderFormIsExactlyPsdWithThirteenCircleKernel() {
        RationalMatrix c=FiniteAlgebraFieldAction.dixonNineFrameSecondOrderCertificate();
        row(c,0,539,274,8,526,13,1);
        row(c,1,13,13,13,0,0,0);
        assertEquals(c,TwoTierFlow.dixonNineFrameSecondOrderCertificate(new ConcreteMathematics()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }

    @Test public void task119OnlyLocalInvolutionAnticommutingWithKahlerDiracIsCochainParity() {
        RationalMatrix cyl=FiniteAlgebraFieldAction.cdtKahlerDiracChiralityCertificate(strip(true,3,3,3));
        row(cyl,0,9,21,12,0,-3,1);
        row(cyl,1,1,3,3,3,1,0);
        row(cyl,2,3,3,3,0,1,1);
        row(cyl,3,0,0,1,0,0,0);
        RationalMatrix disk=FiniteAlgebraFieldAction.cdtKahlerDiracChiralityCertificate(strip(false,2,3,2));
        row(disk,0,7,12,6,1,1,1);
        row(disk,1,1,3,3,3,1,0);
        row(disk,2,3,3,3,0,1,1);
        row(disk,3,1,1,1,0,0,0);
        RationalMatrix small=FiniteAlgebraFieldAction.cdtKahlerDiracChiralityCertificate(strip(true,3,4));
        row(small,1,1,3,3,3,1,0); row(small,2,3,3,3,0,1,1);
        assertEquals(cyl,DAOModuleFlow.cdtKahlerDiracChiralityCertificate(new ConcreteMathematics(),vec(q(1),q(3),q(3),q(3))).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }

    @Test public void task120ComplexStructuresInTheLeftRightPencilAreExactlyTheTwoSixSpheres() {
        Rational z=Rational.ZERO,o=Rational.ONE;
        RationalMatrix left=FiniteAlgebraFieldAction.octonionComplexStructurePencil(vec(o,z,z,z,z,z,z, z,z,z,z,z,z,z));
        row(left,0,1,0,1,1,1,1); row(left,1,16,8,14,1,0,0);
        RationalMatrix right=FiniteAlgebraFieldAction.octonionComplexStructurePencil(vec(z,z,z,z,z,z,z, z,z,z,o,z,z,z));
        row(right,0,0,1,1,1,1,1); assertEquals(q(16),right.get(1,0)); assertEquals(q(8),right.get(1,1));
        // x=y: L_xR_x+R_xL_x = 2 L_xR_x is not scalar, J^2 != -1
        RationalMatrix same=FiniteAlgebraFieldAction.octonionComplexStructurePencil(vec(o,z,z,z,z,z,z, o,z,z,z,z,z,z));
        row(same,0,1,1,0,1,0,1);
        // a 3-4-5 mixture of different axes: 2xy is not real, so J^2 != -1
        Rational a=Rational.of(3,5),b=Rational.of(4,5);
        RationalMatrix mixed=FiniteAlgebraFieldAction.octonionComplexStructurePencil(vec(a,z,z,z,z,z,z, z,b,z,z,z,z,z));
        assertEquals(q(1),mixed.get(0,0).add(mixed.get(0,1)));
        assertEquals(Rational.of(9,25),mixed.get(0,0)); assertEquals(Rational.of(16,25),mixed.get(0,1));
        assertEquals(q(0),mixed.get(0,2)); assertEquals(q(1),mixed.get(0,3)); assertEquals(q(0),mixed.get(0,4)); assertEquals(q(1),mixed.get(0,5));
        assertEquals(left,DAOModuleFlow.octonionComplexStructurePencil(new ConcreteMathematics(),vec(o,z,z,z,z,z,z, z,z,z,z,z,z,z)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }

    @Test public void task121ExactEulerMomentsMatchEveryPermutationOrder() {
        RationalMatrix m=FiniteCausalSet.randomOrderEulerMoments(9);
        String[][] expected={{"1","1","0"},{"3/2","5/2","1/4"},{"5/3","10/3","5/9"},{"13/8","83/24","157/192"},{"22/15","19/6","457/450"},
            {"181/144","1981/720","121459/103680"},{"437/420","3029/1260","25899/19600"},{"4873/5760","89189/40320","347505737/232243200"},{"3131/4536","11359/5184","17640355/10287648"}};
        long[] a={1,1,-7,27,-95,331,-1163,4133,-14843};
        for(int n=1;n<=9;n++) { for(int c=0;c<3;c++) assertEquals(q(expected[n-1][c]),m.get(n-1,c+1)); assertEquals(q(a[n-1]),m.get(n-1,4)); }
        // independent route: the native 2D-order constructor and its own chain counts, all N! permutations
        for(int n=1;n<=6;n++) {
            long s1=0,s2=0,count=0; int[] p=new int[n]; for(int i=0;i<n;i++) p[i]=i;
            do { long chi=FiniteCausalSet.twoDimensionalOrder(p).orderComplexEuler(); s1+=chi; s2+=chi*chi; count++; } while(nextPermutation(p));
            assertEquals(Rational.of(s1,count),m.get(n-1,1)); assertEquals(Rational.of(s2,count),m.get(n-1,2));
        }
        // variance growth (exact values): Var at N=40 exceeds 31, at N=80 exceeds 333
        RationalMatrix big=FiniteCausalSet.randomOrderEulerMoments(80);
        assertTrue(big.get(39,3).compareTo(q(31))>0); assertTrue(big.get(79,3).compareTo(q(333))>0);
        assertEquals(m,TwoTierFlow.cstRandomOrderEulerMoments(new ConcreteMathematics(),vec(q(9))).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    static boolean nextPermutation(int[] p) {
        int i=p.length-2; while(i>=0 && p[i]>=p[i+1]) i--; if(i<0) return false;
        int j=p.length-1; while(p[j]<=p[i]) j--; int t=p[i]; p[i]=p[j]; p[j]=t;
        for(int l=i+1,r=p.length-1;l<r;l++,r--) { t=p[l]; p[l]=p[r]; p[r]=t; } return true;
    }

    static final String[][] DESIGN={
        {"67541963342987/547374994825464","-18/35","3/7","-26/35"},{"25413058394875/168423075330912","0","24/25","7/25"},
        {"455962133181247/9122916580424400","-2/11","-6/11","-9/11"},{"490271940333025/4378999958603712","0","-4/5","-3/5"},
        {"485575727348705/4378999958603712","0","-4/5","3/5"},{"782257760141913/12163888773899200","16/141","44/141","-133/141"},
        {"180371228001727/8757999917207424","12/49","24/49","41/49"},{"2344964706119593/13684374870636600","-18/23","-3/23","14/23"},
        {"1722056256748231/8757999917207424","84/85","0","13/85"}};
    static FiniteCausalFermionSystem design() {
        Rational[][] t=new Rational[DESIGN.length][5]; Rational h=Rational.of(1,2);
        for(int k=0;k<DESIGN.length;k++) { t[k][0]=q(DESIGN[k][0]); t[k][1]=h; for(int c=0;c<3;c++) t[k][2+c]=q(DESIGN[k][1+c]).multiply(h); }
        return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(t));
    }
    @Test public void task122ChiralGlobalMinimiserExistsButTheMinimiserSetContainsItsAchiralMirrorMixture() {
        FiniteCausalFermionSystem rho=design();
        RationalMatrix b=rho.hermitianBoundednessCertificate();
        assertEquals(q(1),b.get(0,0)); assertEquals(q(1),b.get(0,1));
        assertEquals(Rational.of(1,6),b.get(0,4)); assertEquals(b.get(0,6),b.get(0,5)); assertEquals(Rational.of(1,3),b.get(0,5));
        RationalMatrix c=rho.hermitianChiralityCertificate();
        assertEquals(Rational.of(1,6),c.get(0,0)); assertEquals(Rational.of(1,3),c.get(0,1)); assertEquals(q(1),c.get(0,2));
        assertEquals(q(0),c.get(0,3)); assertEquals(q(0),c.get(0,5));
        assertTrue(c.get(0,4).compareTo(q(1))>=0);                 // identity is a proper symmetry
        assertEquals(Rational.of(1,6),c.get(1,0)); assertEquals(Rational.of(1,6),c.get(1,1));
        assertTrue(c.get(1,2).signum()>0); assertEquals(q(1),c.get(1,3));
        // the certified six-axis minimiser and the Task118 'chiral test support' are both O(3)-achiral
        assertEquals(q(1),FiniteCausalFermionSystem.hermitianRankOneMinimum(q(1),q(1)).hermitianChiralityCertificate().get(0,5));
        Rational h=Rational.of(1,2),w=Rational.of(1,3),z=Rational.ZERO;
        FiniteCausalFermionSystem xyz=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(new Rational[][]{{w,h,h,z,z},{w,h,z,h,z},{w,h,z,z,h}}));
        assertEquals(q(1),xyz.hermitianChiralityCertificate().get(0,5));
        assertEquals(c,DAOModuleFlow.hermitianChiralityCertificate(new ConcreteMathematics(),rho).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }

    @Test public void pachnerInvariantFibresGiveIndexChiTimesM0() {
        RationalMatrix two=FiniteAlgebraFieldAction.pachnerIndexLaw(2);
        row(two,0,-1,-3,-2); row(two,1,0,0,0); row(two,2,1,3,2); row(two,3,2,1,2);
        RationalMatrix four=FiniteAlgebraFieldAction.pachnerIndexLaw(4);
        row(four,0,-1,-5,-10,-10,-4); row(four,5,3,1,2,0,0);
        for(int d=2;d<=7;d++) { RationalMatrix r=FiniteAlgebraFieldAction.pachnerIndexLaw(d);
            assertEquals(q(d/2+1),r.get(d+1,0)); assertEquals(q(1),r.get(d+1,1)); assertEquals(q(d%2==0?2:0),r.get(d+1,2)); }
        assertEquals(four,TwoTierFlow.pachnerIndexLaw(new ConcreteMathematics(),vec(q(4))).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
}
