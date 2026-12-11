package mathematics;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** B1-B3: generic coalgebra/bialgebra/Hopf presentations, with group algebras and Sweedler H4 as regression fixtures. */
public class Campaign32FiniteHopfExactTest {
    static RationalVector col(long... a){ return v(a); }
    @Test public void bridgesReproduceExistingHopfExamples(){
        FiniteHopfElement.Presentation h=h4(),g=FiniteHopfElement.fromGroup(cyclic(4));
        assertTrue(h.hasAntipode()&&g.hasAntipode());
        assertFalse(h.basis(0).semisimple()); assertTrue(g.basis(0).semisimple());
        assertEquals(4,h.basis(0).antipodeOrder()); assertEquals(2,g.basis(0).antipodeOrder());
        assertEquals(0,h.basis(0).primitives().size());
        assertEquals(1,h.basis(0).leftIntegrals().size());
    }
    @Test public void axiomsAreCheckedNotAssumed(){
        FiniteHopfElement.Presentation h=h4();
        try{ new FiniteHopfElement.Presentation(h.multiplicationTensor(),h.unitVector(),h.comultiplicationTensor(),h.counitVector(),RationalMatrix.identity(4)); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Antipode")); }
        // non-coassociative comultiplication on Q^2: Delta e1 = e1 tensor e1 + e0 tensor e1 + e1 tensor e0... perturbed
        // dual of the non-associative unital algebra e1e1=e2, e2e2=e1: not coassociative
        Rational[] d=new Rational[27]; Arrays.fill(d,q(0)); for(int i=0;i<3;i++){ d[(0*3+i)*3+i]=q(1); d[(i*3+0)*3+i]=q(1); } d[(1*3+1)*3+2]=q(1); d[(2*3+2)*3+1]=q(1);
        try{ new FiniteHopfElement.Presentation(null,null,new RationalTensor(new int[]{3,3,3},d),v(1,0,0),null); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("coassociative")); }
        try{ new FiniteHopfElement.Presentation(null,null,h.comultiplicationTensor(),v(0,1,0,0),null); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Counit")); }
        // algebra/coalgebra mismatch: Q[C2] algebra with the function-algebra coproduct is not a bialgebra
        FiniteHopfElement.Presentation grp=FiniteHopfElement.fromGroup(cyclic(2)),fun=FiniteHopfElement.fromGroup(new FiniteGroupHopf(new int[][]{{0,1},{1,0}},true,v(0,0)));
        try{ new FiniteHopfElement.Presentation(grp.multiplicationTensor(),grp.unitVector(),fun.comultiplicationTensor(),fun.counitVector(),null); fail(); }catch(MathFailure expected){}
    }
    @Test public void tensorDualAndConvolution(){
        FiniteHopfElement.Presentation h=h4(); FiniteHopfElement.Presentation t=h.tensor(h);
        assertEquals(16,t.dimension()); assertTrue(t.hasAntipode()); assertFalse(t.basis(0).semisimple());
        FiniteHopfElement.Presentation d=h.dual(); assertTrue(d.hasAntipode()); assertEquals(4,d.basis(0).antipodeOrder());
        // Hom(H,H) convolution: id * S = epsilon tensor 1 (antipode is the convolution inverse of id)
        FiniteHopfElement id=FiniteHopfElement.identityMap(h); int n=4; Rational[] s=new Rational[16],u=new Rational[16];
        for(int a=0;a<n;a++){ RationalVector sa=h.basis(a).antipode().coordinates(); Rational e=h.basis(a).counit(); for(int b=0;b<n;b++){ s[a*n+b]=sa.get(b); u[a*n+b]=e.multiply(h.unitVector().get(b)); } }
        FiniteHopfElement S=new FiniteHopfElement(id.presentation(),new RationalVector(s));
        assertEquals(new FiniteHopfElement(id.presentation(),new RationalVector(u)),id.multiply(S));
        assertEquals(id.multiply(S),S.multiply(id));
        assertTrue(id.isMorphism()); assertFalse(S.isMorphism()); // S is an anti-morphism of the noncommutative H4
    }
    @Test public void subHopfQuotientAndIdeals(){
        FiniteHopfElement.Presentation h=h4();
        assertEquals(2,h.basis(1).subHopfGenerated().size()); assertEquals(4,h.basis(2).subHopfGenerated().size());
        assertEquals(3,h.basis(2).subcoalgebraGenerated().size()); // x, 1, g
        List<RationalVector> ideal=Arrays.asList(col(0,0,1,0),col(0,0,0,1));
        assertTrue(h.basis(0).isHopfIdeal(ideal));
        FiniteHopfElement q=h.basis(1).quotient(ideal); assertEquals(2,q.presentation().dimension()); assertTrue(q.presentation().basis(0).semisimple());
        assertFalse(h.basis(0).isHopfIdeal(Collections.singletonList(col(0,0,1,0))));
        // span{1-g} is a coideal with epsilon=0 but not a two-sided ideal (x(1-g)=x+gx), so the quotient is refused
        assertFalse(h.basis(0).isHopfIdeal(Collections.singletonList(col(1,-1,0,0))));
        try{ h.basis(0).quotient(Collections.singletonList(col(1,-1,0,0))); fail(); }catch(MathFailure expected){}
    }
    @Test public void quasitriangularStructure(){
        FiniteHopfElement.Presentation h=h4();
        assertTrue(h.basis(0).quasitriangular(rMatrix()));
        Rational[][] one=new Rational[4][4]; for(Rational[] r:one)Arrays.fill(r,q(0)); one[0][0]=q(1);
        assertFalse(h.basis(0).quasitriangular(new RationalMatrix(one)));
        assertTrue(FiniteHopfElement.fromGroup(cyclic(3)).basis(0).quasitriangular(new RationalMatrix(new Rational[][]{{q(1),q(0),q(0)},{q(0),q(0),q(0)},{q(0),q(0),q(0)}})));
    }
    @Test public void truncatedTensorCoalgebraIsAnHonestSubcoalgebra(){
        FiniteHopfElement.Presentation t=FiniteHopfElement.tensorCoalgebra(2,3);
        assertEquals(15,t.dimension()); assertTrue(t.hasCoalgebra()); assertFalse(t.hasAlgebra());
        // the word (0,1) has coproduct with 3 terms: ()|(01), (0)|(1), (01)|()
        int idx=1+2; RationalMatrix c=t.basis(idx).coproduct(); int nz=0; for(int i=0;i<15;i++)for(int j=0;j<15;j++) if(c.get(i,j).signum()!=0) nz++;
        assertEquals(3,nz);
        try{ FiniteHopfElement.tensorCoalgebra(2,4); fail(); }catch(MathFailure expected){}
    }
}
