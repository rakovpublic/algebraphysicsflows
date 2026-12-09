package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task113. P1: periodic-slice CDT, chiral-kernel lemma, locality of colour-commuting
 * symmetries and site-multiplicity candidates. P2/P5: order-complex homology of CST orders.
 * Task108: all-rank first-order KKT certificate at the retained nine-frame.
 * None of these is a gauge-theory, generation or Standard Model derivation. */
public class Task113ChiralKernelAndKktExactTest {
    static RationalVector axis(int i) { return RationalMatrix.identity(8).row(i); }
    static Rational q(long n) { return Rational.of(n); }
    static void row(RationalMatrix m,int r,long... values) {
        for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c));
    }
    @Test public void periodicSliceCdtIsAValidatedCylinderWithEulerIndexZero() {
        for(int[] l:Arrays.asList(new int[]{3,3},new int[]{3,4},new int[]{3,3,3},new int[]{4,5})) {
            FiniteCausalTriangulation t=FiniteCausalTriangulation.fromPeriodicLayers(l);
            int sum=0; for(int x:l) sum+=x;
            assertEquals(sum,t.vertexCount());
            assertEquals(0,t.vertexCount()-t.edgeCount()+t.triangleCount());
            assertEquals(l[0]+l[l.length-1],t.boundaryEdgeCount());
            int strips=0; for(int k=0;k+1<l.length;k++) strips+=l[k]+l[k+1];
            assertEquals(strips,t.triangleCount());
        }
        try { FiniteCausalTriangulation.fromPeriodicLayers(new int[]{2,3}); fail("two-vertex cycle is not simplicial"); } catch(IllegalArgumentException expected) { }
    }
    @Test public void chiralAsymmetryOfCommutingSymmetriesLivesOnlyOnTheActualKernel() {
        // disk: b=(1,0,0); cylinder: b=(1,1,0). Massive spectrum pairs H+ and H- exactly.
        Object[][] cases={{false,new int[]{2,2},new long[]{4,5,2,1,0,0},14L},{false,new int[]{3,3},new long[]{6,9,4,1,0,0},10L},
            {true,new int[]{3,3},new long[]{6,12,6,1,1,0},37L},{true,new int[]{3,4},new long[]{7,14,7,1,1,0},21L}};
        for(Object[] c:cases) {
            boolean periodic=(Boolean)c[0]; int[] l=(int[])c[1]; long[] head=(long[])c[2]; long comm=(Long)c[3];
            FiniteCausalTriangulation t=periodic?FiniteCausalTriangulation.fromPeriodicLayers(l):FiniteCausalTriangulation.fromLayers(l);
            RationalMatrix cert=FiniteAlgebraFieldAction.octonionChiralKernelCertificate(t,axis(4));
            row(cert,0,head);
            long ev=head[3]+head[5],od=head[4];
            row(cert,1,ev,od,ev-od,1,1,1);
            row(cert,2,comm,ev*ev+od*od,comm-ev*ev-od*od,0,Math.max(ev,od),0);
            // fibre End_{colour,J}(O)=C+C; cell-local compact symmetry u(1)+u(1), abelian, one component
            row(cert,3,4,2*(ev*ev+od*od),4,2,0,1);
        }
    }
    @Test public void chiralKernelCertificateIsIndependentOfTheRationalComplexAxisAndFlowsNatively() {
        RationalVector mixed=new RationalVector(new Rational[]{Rational.ZERO,Rational.of(3,5),Rational.ZERO,Rational.ZERO,Rational.of(4,5),Rational.ZERO,Rational.ZERO,Rational.ZERO});
        FiniteCausalTriangulation t=FiniteCausalTriangulation.fromPeriodicLayers(new int[]{3,3});
        assertEquals(FiniteAlgebraFieldAction.octonionChiralKernelCertificate(t,axis(4)),FiniteAlgebraFieldAction.octonionChiralKernelCertificate(t,mixed));
        Rational[] in=new Rational[11]; for(int k=0;k<8;k++) in[k]=axis(4).get(k); in[8]=Rational.ONE; in[9]=q(3); in[10]=q(3);
        assertEquals(FiniteAlgebraFieldAction.octonionChiralKernelCertificate(t,axis(4)),
            DAOModuleFlow.octonionCdtChiralKernelCertificate(new ConcreteMathematics(),new RationalVector(in)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        try { FiniteAlgebraFieldAction.octonionChiralKernelCertificate(t,axis(0)); fail("scalar is not a complex structure"); } catch(RuntimeException expected) { }
    }
    @Test public void siteMultiplicityWeakCandidatesComeOnlyFromTriangulationSymmetry() {
        // [n, distinct eigenvalues, dim comm, nonabelian flag, max rational multiplicity, compact colour/J dim]
        Object[][] cases={{false,new int[]{2,2},new long[]{11,5,27,1,3,54}},{false,new int[]{3,3},new long[]{19,19,19,0,1,38}},
            {false,new int[]{2,3,2},new long[]{25,25,25,0,1,50}},{true,new int[]{3,3},new long[]{24,11,74,1,5,148}},{true,new int[]{3,4},new long[]{28,21,42,1,2,84}}};
        for(Object[] c:cases) {
            int[] l=(int[])c[1];
            FiniteCausalTriangulation t=(Boolean)c[0]?FiniteCausalTriangulation.fromPeriodicLayers(l):FiniteCausalTriangulation.fromLayers(l);
            FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cdt(t,CCDRFinitePath.AlgebraicRoute.DAO);
            row(a.kineticMultiplicityCertificate(),0,(long[])c[2]);
        }
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cdt(FiniteCausalTriangulation.fromLayers(new int[]{3,3}),CCDRFinitePath.AlgebraicRoute.DAO);
        RationalMatrix skew=a.kernel().subtract(a.kernel().transpose()); assertTrue(skew.isZero());
    }
    @Test public void orderComplexHomologyGivesIndependentCstCapacities() {
        assertArrayEquals(new int[]{1,0,0,0,0},FiniteCausalSet.causalDiamond(2).orderComplexBettiNumbers());
        assertArrayEquals(new int[]{1,0,0,0},FiniteCausalSet.productGrid(2,3).orderComplexBettiNumbers());
        int[][] crown={{0,3},{0,4},{1,4},{1,5},{2,5},{2,3}};
        assertArrayEquals(new int[]{1,1},FiniteCausalSet.fromStrictRelations(6,crown).orderComplexBettiNumbers());
        assertArrayEquals(new int[]{2,0},FiniteCausalSet.fromStrictRelations(4,new int[][]{{0,1},{2,3}}).orderComplexBettiNumbers());
        List<int[]> sphere=new ArrayList<>(Arrays.asList(crown));
        for(int i=0;i<6;i++) { sphere.add(new int[]{i,6}); sphere.add(new int[]{i,7}); }
        assertArrayEquals(new int[]{1,0,1},FiniteCausalSet.fromStrictRelations(8,sphere.toArray(new int[0][])).orderComplexBettiNumbers());
        List<int[]> cone=new ArrayList<>(sphere); cone.add(new int[]{6,8}); cone.add(new int[]{7,8});
        for(int i=0;i<6;i++) cone.add(new int[]{i,8});
        assertArrayEquals(new int[]{1,0,0,0},FiniteCausalSet.fromStrictRelations(9,cone.toArray(new int[0][])).orderComplexBettiNumbers());
        Rational[][] m=new Rational[6][6]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); for(int[] p:crown) m[p[0]][p[1]]=Rational.ONE;
        ConcreteMathematics math=new ConcreteMathematics();
        RationalVector out=math.flow(math.rectangularMatrices,Collections.singletonList(new RationalMatrix(m)))
            .performAlgebraTransfer("CCDRFinitePath.cst-order-complex-betti").<RationalVector>collectAlgebraItems().get(0).getResult();
        assertEquals(new RationalVector(new Rational[]{Rational.ONE,Rational.ONE}),out);
    }
    @Test public void nineFrameSatisfiesExactKktWithStrictComplementarityAtEveryRank() {
        RationalMatrix k=FiniteAlgebraFieldAction.dixonNineFrameKktCertificate();
        assertEquals(Rational.of(4,9),k.get(0,0)); assertEquals(Rational.ZERO,k.get(0,1));
        assertEquals(q(55),k.get(0,2)); assertEquals(q(9),k.get(0,3)); assertEquals(Rational.ONE,k.get(0,4)); assertEquals(q(5),k.get(0,5));
        Rational[] eig={Rational.ZERO,Rational.of(16,9),Rational.of(32,9),Rational.of(48,9),Rational.of(64,9)}; long[] mult={9,30,18,6,1};
        for(int i=0;i<5;i++) { assertEquals(eig[i],k.get(i+1,0)); assertEquals(q(mult[i]),k.get(i+1,1)); }
        assertEquals(q(13),k.get(6,0)); assertEquals(q(495),k.get(6,1));
        assertEquals(k,TwoTierFlow.dixonNineFrameKktCertificate(new ConcreteMathematics()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
}
