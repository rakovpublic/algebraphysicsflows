package mathematics;

import mathematics.analytic.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.structures.NumberFieldElement;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** E5/G5: Toeplitz algebra, finite GNS, AF traces; exact winding numbers and index pairings checked against a numerical argument principle. */
public class Campaign33OperatorKTheoryExactTest {
    static ToeplitzAlgebra.Element S(){return ToeplitzAlgebra.Element.shift();} static ToeplitzAlgebra.Element Sa(){return ToeplitzAlgebra.Element.shiftAdjoint();} static ToeplitzAlgebra.Element I(){return ToeplitzAlgebra.Element.one();}
    @Test public void toeplitzRelationsCompactIdealAndSymbol(){
        assertEquals(I(),Sa().multiply(S()));
        ToeplitzAlgebra.Element p=I().subtract(S().multiply(Sa()));
        assertTrue(p.isCompact()); assertFalse(S().multiply(Sa()).isCompact()); assertTrue(p.symbol().isEmpty());
        assertEquals(ToeplitzAlgebra.Element.matrixUnit(0,0),p);
        ToeplitzAlgebra.Element e01=ToeplitzAlgebra.Element.matrixUnit(0,1),e12=ToeplitzAlgebra.Element.matrixUnit(1,2),e02=ToeplitzAlgebra.Element.matrixUnit(0,2);
        assertEquals(e02,e01.multiply(e12)); assertTrue(e12.multiply(e01).isZero());
        Random rnd=new Random(7);
        for(int t=0;t<30;t++) { ToeplitzAlgebra.Element a=ToeplitzAlgebra.Element.word(rnd.nextInt(3),rnd.nextInt(3),c(rnd.nextInt(5)-2,rnd.nextInt(5)-2)),b=ToeplitzAlgebra.Element.word(rnd.nextInt(3),rnd.nextInt(3),c(rnd.nextInt(5)-2,1));
            assertEquals(b.star().multiply(a.star()),a.multiply(b).star()); assertEquals(a,a.star().star()); }
        assertEquals(c(1,0),I().vacuum()); assertEquals(c(0,0),S().vacuum());
    }
    @Test public void fockIndicesOfMonomials(){
        for(int m=0;m<4;m++) for(int n=0;n<4;n++) assertEquals(n-m,ToeplitzAlgebra.monomialIndex(m,n)[2]);
    }
    /** Numerical oracle: winding number by the argument principle on 4096 samples. */
    static int numericWinding(SortedMap<Integer,RationalComplex> f){ int N=4096; double total=0,prev=Double.NaN;
        for(int k=0;k<=N;k++) { double th=2*Math.PI*k/N,re=0,im=0; for(Map.Entry<Integer,RationalComplex> e:f.entrySet()) { double a=dd(e.getValue().real),b=dd(e.getValue().imaginary),ph=e.getKey()*th; re+=a*Math.cos(ph)-b*Math.sin(ph); im+=a*Math.sin(ph)+b*Math.cos(ph); }
            double arg=Math.atan2(im,re); if(k>0) { double dlt=arg-prev; while(dlt>Math.PI) dlt-=2*Math.PI; while(dlt<-Math.PI) dlt+=2*Math.PI; total+=dlt; } prev=arg; }
        return (int)Math.round(total/(2*Math.PI)); }
    static double dd(Rational x){ return x.numerator().doubleValue()/x.denominator().doubleValue(); }
    static double minModulus(SortedMap<Integer,RationalComplex> f){ double m=1e9; for(int k=0;k<4096;k++) { double th=2*Math.PI*k/4096,re=0,im=0; for(Map.Entry<Integer,RationalComplex> e:f.entrySet()) { double a=dd(e.getValue().real),b=dd(e.getValue().imaginary),ph=e.getKey()*th; re+=a*Math.cos(ph)-b*Math.sin(ph); im+=a*Math.sin(ph)+b*Math.cos(ph); } m=Math.min(m,Math.hypot(re,im)); } return m; }
    @Test public void exactWindingAgreesWithTheArgumentPrincipleOnRandomLoops(){
        Random rnd=new Random(33); int tested=0;
        while(tested<40) { SortedMap<Integer,RationalComplex> f=new TreeMap<>(); int lo=-rnd.nextInt(3),hi=rnd.nextInt(3); for(int k=lo;k<=hi;k++) { RationalComplex q=c(rnd.nextInt(7)-3,rnd.nextInt(7)-3); if(q.real.signum()!=0||q.imaginary.signum()!=0) f.put(k,q); }
            if(f.isEmpty()||minModulus(f)<0.05) continue; tested++;
            int w=LaurentLoop.winding(f); assertEquals(f.toString(),numericWinding(f),w);
            assertEquals(-w,((Integer)LaurentLoop.toeplitzIndex(f)[0]).intValue());
            assertEquals(-w,((Integer)FredholmModules.OddModule.hardy().indexPairing(f)[0]).intValue()); }
    }
    @Test public void pairingsAddUnderDirectSumsAndVanishForDegenerateModules(){
        SortedMap<Integer,RationalComplex> u=new TreeMap<>(); u.put(1,c(3,0)); u.put(0,c(1,0)); u.put(-1,c(0,1));
        assertEquals(1,LaurentLoop.winding(u)); assertTrue((((Evidence)LaurentLoop.toeplitzIndex(u)[1]).certificates().toString()).contains("Rouche"));
        FredholmModules.OddModule h=FredholmModules.OddModule.hardy();
        assertEquals(-2,((Integer)h.directSum(FredholmModules.OddModule.hardy()).indexPairing(u)[0]).intValue());
        assertEquals(0,((Integer)FredholmModules.OddModule.degenerateModule().indexPairing(u)[0]).intValue());
        assertTrue(FredholmModules.toeplitzSixTerm().exact());
        SortedMap<Integer,RationalComplex> vanish=new TreeMap<>(); vanish.put(1,c(1,0)); vanish.put(0,c(-1,0));
        try { LaurentLoop.winding(vanish); fail("loop vanishing on the circle"); } catch(RuntimeException expected) {}
        LaurentLoop rot=new LaurentLoop(2,twoByTwoRotation()); assertTrue(rot.isUnitary()); assertEquals(1,rot.windingOfDeterminant());
    }
    static Map<Integer,RationalComplex[][]> twoByTwoRotation(){ RationalComplex o=c(0,0),one=c(1,0); Map<Integer,RationalComplex[][]> m=new HashMap<>(); m.put(1,new RationalComplex[][]{{one,o},{o,o}}); m.put(0,new RationalComplex[][]{{o,o},{o,one}}); return m; }
    @Test public void finiteGnsAndCStarNormAudit(){
        RationalMatrix rho=new RationalMatrix(new Rational[][]{{r(1,3),q(0)},{q(0),r(2,3)}});
        OperatorAlgebras.FiniteGns g=OperatorAlgebras.gns(rho,OperatorAlgebras.matrixUnits(2));
        assertEquals(4,g.dimension()); assertTrue(g.innerProductPositiveDefinite());
        for(RationalMatrix x:OperatorAlgebras.matrixUnits(2)) { assertTrue(g.recoversState(x)); assertTrue(g.isStarRepresentation(x)); }
        RationalMatrix pure=new RationalMatrix(new Rational[][]{{q(1),q(0),q(0)},{q(0),q(0),q(0)},{q(0),q(0),q(0)}});
        assertEquals(3,OperatorAlgebras.gns(pure,OperatorAlgebras.matrixUnits(3)).dimension());
        assertNotNull(OperatorAlgebras.cStarIdentityCounterexample(OperatorAlgebras.NormKind.FROBENIUS,Collections.singletonList(RationalMatrix.identity(2))));
        assertNull(OperatorAlgebras.cStarIdentityCounterexample(OperatorAlgebras.NormKind.OPERATOR,Arrays.asList(RationalMatrix.identity(2),matrix(new long[][]{{1,2},{0,1}}))));
    }
    @Test public void fibonacciAFAlgebraTraceLivesInQPhi(){
        int[][] A={{1,1},{1,0}}; OperatorAlgebras.Bratteli b=new OperatorAlgebras.Bratteli(new int[]{1,1},Arrays.asList(A,A,A));
        assertArrayEquals(new int[]{5,3},b.dimensions().get(3)); for(int k=0;k<3;k++) assertTrue(b.embeddingIsUnitalStarHomomorphism(k));
        Object[] t=OperatorAlgebras.stationaryTrace(new int[]{1,1},A); NumberFieldElement[] tau=(NumberFieldElement[])t[2];
        assertTrue(tau[0].add(tau[1]).isRational()); assertEquals(q(1),tau[0].add(tau[1]).coordinates().get(0));
        // A^T tau = lambda tau with lambda the Perron-Frobenius root, lambda^2 = lambda + 1
        NumberFieldElement phi=(NumberFieldElement)t[1]; assertEquals(phi.add(phi.field().constant(q(1))),phi.multiply(phi));
        assertEquals(tau[0].add(tau[1]),phi.multiply(tau[0])); assertEquals(tau[0],phi.multiply(tau[1]));
    }
}
