package mathematics;

import mathematics.structures.*;
import mathematics.calculus.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** G2/G8: Kontsevich weights through hbar^3 validated on unseen structures and against Moyal; lambda-brackets, Kac determinants and fusion. */
public class Campaign33KontsevichVertexExactTest {
    static MultivariatePolynomial x(int n,int i){return MultivariatePolynomial.variable(n,i);}
    @Test public void order3WeightsAreSolvedAndValidatedOnUnseenStructures(){
        assertEquals(1,KontsevichGraphs.classes(1).size()); assertEquals(4,KontsevichGraphs.classes(2).size()); assertEquals(30,KontsevichGraphs.classes(3).size());
        KontsevichGraphs.Order3 o=KontsevichGraphs.universalOrder3();
        assertEquals(24,o.rank); assertEquals(6,o.nullity); assertEquals(12,o.weights.size());
        PoissonElement.Structure unseen=KontsevichGraphs.nambu(x(3,0).multiply(x(3,0)).multiply(x(3,1)).add(x(3,2).multiply(x(3,2)).multiply(x(3,2))).add(x(3,1).multiply(x(3,2))));
        assertEquals(Arrays.asList(0,0,0),new KontsevichGraphs(unseen).associatorSizes(o.coefficients(),3));
        PoissonElement.Structure plane=new PoissonElement.Structure(new PolynomialMap(new MultivariatePolynomial[]{x(2,0).multiply(x(2,1)).multiply(x(2,1)).add(MultivariatePolynomial.constant(2,q(1)))}));
        assertEquals(Arrays.asList(0,0,0),new KontsevichGraphs(plane).associatorSizes(o.coefficients(),3));
    }
    @Test public void constantPoissonStructureReproducesMoyalThroughOrder3(){
        PoissonElement.Structure c=new PoissonElement.Structure(new PolynomialMap(new MultivariatePolynomial[]{MultivariatePolynomial.constant(2,q(1))}));
        MultivariatePolynomial f=x(2,0).multiply(x(2,0)).multiply(x(2,0)).multiply(x(2,1)),g=x(2,1).multiply(x(2,1)).multiply(x(2,1)).add(x(2,0).multiply(x(2,1)));
        List<MultivariatePolynomial> k=new KontsevichGraphs(c).star(KontsevichGraphs.universalOrder3().coefficients(),f,g);
        List<PoissonElement> moyal=c.element(f).moyal(c.element(g));
        for(int i=0;i<=3;i++) assertEquals("hbar^"+i,moyal.get(i).polynomial(),k.get(i));
        assertEquals(r(1,6),KontsevichGraphs.universalOrder3().weights.get(new KontsevichGraphs.Graph(new int[][]{{KontsevichGraphs.L,KontsevichGraphs.R},{KontsevichGraphs.L,KontsevichGraphs.R},{KontsevichGraphs.L,KontsevichGraphs.R}})));
    }
    @Test public void virasoroLambdaBracketAndModeAlgebra(){
        LambdaBracketAlgebra vir=LambdaBracketAlgebra.virasoro(r(1,2));
        assertTrue(vir.violations().isEmpty()); assertEquals(4,vir.locality(0,0)); assertTrue(vir.graded());
        Map<Integer,MultivariatePolynomial> mc=vir.modeCommutator(0,0);
        for(int m=-3;m<=3;m++) for(int n=-3;n<=3;n++) { assertEquals(q(m-n),mc.get(0).evaluate(v(m,n)));
            // central term c/12 (m^3 - m) delta_{m+n,0}
            if(m+n==0) assertEquals(r(1,24).multiply(q((long)m*m*m-m)),mc.get(LambdaBracketAlgebra.VACUUM).evaluate(v(m,n))); }
        assertTrue(LambdaBracketAlgebra.heisenberg(q(1)).violations().isEmpty());
        assertTrue(LambdaBracketAlgebra.affineSl2(q(3)).violations().isEmpty());
    }
    /** Kac: deg_h det_N = sum_{r s <= N} p(N - r s). */
    static int kacDegree(int N){ int d=0; for(int r=1;r<=N;r++) for(int s=1;r*s<=N;s++) d+=VirasoroVerma.partitions(N-r*s).size(); return d; }
    @Test public void kacDeterminantsAgreeWithTheKacFormula(){
        for(int N=1;N<=4;N++) { MultivariatePolynomial det=VirasoroVerma.determinant(VirasoroVerma.gram(N)); int degH=0; for(List<Integer> e:det.coefficients().keySet()) degH=Math.max(degH,e.get(1)); assertEquals(kacDegree(N),degH);
            // vanishes at every Kac weight h_{r,s} with r s <= N (minimal model c=1/2, t=3/4)
            for(int r=1;r<=N;r++) for(int s=1;r*s<=N;s++) assertEquals(q(0),det.evaluate(rv(r(1,2),VirasoroVerma.kacWeight(r,s,r(3,4))))); }
        assertEquals(r(1,2),VirasoroVerma.centralCharge(r(3,4)));
        assertEquals(new HashSet<>(Arrays.asList(r(1,16),r(1,2))),new HashSet<>(Arrays.asList(VirasoroVerma.kacWeight(1,2,r(3,4)),VirasoroVerma.kacWeight(2,1,r(3,4)))));
        // Ising vacuum module: simple quotient vs universal (singular vector at level 6)
        assertEquals(Arrays.asList(1,0,1,1,2,2,3,3),VirasoroVerma.simpleQuotientDimensions(r(1,2),q(0),7));
        assertEquals(Arrays.asList(1,0,1,1,2,2,4,4),VirasoroVerma.universalVacuumDimensions(7));
        assertEquals(1,VirasoroVerma.singularVectors(r(1,2),r(1,16),2).size());
        assertEquals(0,VirasoroVerma.singularVectors(r(1,2),r(1,3),2).size());
    }
    @Test public void verlindeFusionEqualsKacWalton(){
        for(int k=1;k<=5;k++) { int[][][] N=AffineSl2Fusion.verlinde(k);
            for(int a=0;a<=k;a++) for(int b=0;b<=k;b++) { assertEquals(a==b?1:0,N[0][a][b]); for(int c=0;c<=k;c++) assertEquals(AffineSl2Fusion.kacWalton(k,a,b,c),N[a][b][c]); } }
    }
}
