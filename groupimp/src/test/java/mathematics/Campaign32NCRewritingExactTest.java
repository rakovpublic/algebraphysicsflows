package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** E1: Groebner-Shirshov completion and normal forms, checked against PBW, group orders and class numbers. */
public class Campaign32NCRewritingExactTest {
    static long binom(int n,int k){ long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    @Test public void pbwHilbertFunctions(){
        NCQuotientElement.Presentation weyl=new NCQuotientElement.Presentation(2,Arrays.asList(nc(1,"10",-1,"01",-1,"")));
        List<Integer> h=weyl.hilbertFunction(8); for(int i=0;i<=8;i++) assertEquals(i+1,(int)h.get(i));
        NCQuotientElement x=weyl.generator(0),y=weyl.generator(1); assertEquals(weyl.one(),y.commutator(x));
        NCQuotientElement.Presentation sl2=new NCQuotientElement.Presentation(3,Arrays.asList(nc(1,"01",-1,"10",-1,"2"),nc(1,"20",-1,"02",-2,"0"),nc(1,"21",-1,"12",2,"1")));
        List<Integer> g=sl2.hilbertFunction(7); for(int i=0;i<=7;i++) assertEquals(binom(i+2,2),(long)g.get(i));
        // Casimir ef+fe+h^2/2 is central (independent: commutes with all generators)
        NCQuotientElement e=sl2.generator(0),f=sl2.generator(1),hh=sl2.generator(2),c=e.multiply(f).add(f.multiply(e)).add(hh.multiply(hh).scale(Rational.of(1,2)));
        for(NCQuotientElement z:Arrays.asList(e,f,hh)) assertTrue(c.commutator(z).isZero());
    }
    @Test public void finiteQuotientsMatchGroupData(){
        NCQuotientElement.Presentation s3=s3(); assertEquals(6,s3.finiteDimension());
        FiniteAssociativeElement.Presentation fa=s3.toFiniteAssociative(); assertEquals(3,fa.basis(0).centerBasis().size()); // three conjugacy classes
        NCQuotientElement s=s3.generator(0),t=s3.generator(1); assertEquals(s3.one(),s.multiply(t).pow(3)); // (st)^3=1
        NCQuotientElement.Presentation q8=new NCQuotientElement.Presentation(2,Arrays.asList(nc(1,"0000",-1,""),nc(1,"00",-1,"11"),nc(1,"101",-1,"0")));
        assertEquals(8,q8.finiteDimension()); assertEquals(5,q8.toFiniteAssociative().basis(0).centerBasis().size());
        NCQuotientElement.Presentation upper=new NCQuotientElement.Presentation(2,Arrays.asList(nc(1,"00",-1,"0"),nc(1,"11"),nc(1,"01",-1,"1"),nc(1,"10")));
        assertEquals(3,upper.finiteDimension()); // upper-triangular 2x2 matrices
        NCQuotientElement.Presentation trivial=new NCQuotientElement.Presentation(2,Arrays.asList(nc(1,"00",-1,"0"),nc(1,"11"),nc(1,"10"),nc(1,"01",-1,"")));
        assertEquals(0,trivial.finiteDimension()); assertTrue(trivial.one().isZero());
    }
    @Test public void incompleteCompletionIsRefused(){
        NCQuotientElement.Presentation braid=new NCQuotientElement.Presentation(2,Arrays.asList(nc(1,"010",-1,"101")));
        assertFalse(braid.isComplete());
        try{ braid.generator(0); fail(); }catch(MathFailure e){ assertEquals(MathFailure.Kind.IMPLEMENTATION_FAILURE,e.kind()); }
    }
    @Test public void nativeFlowExteriorAlgebra(){
        ConcreteMathematics m=new ConcreteMathematics();
        NCQuotientElement x=(NCQuotientElement)run(m,m.ncAlgebras,"free-generator",BigInteger.valueOf(2),BigInteger.ZERO);
        NCQuotientElement y=(NCQuotientElement)run(m,m.ncAlgebras,"generator",x,BigInteger.ONE);
        Object q=run(m,m.ncAlgebras,"quotient",x,run(m,m.ncAlgebras,"multiply",x,x));
        NCQuotientElement yq=(NCQuotientElement)run(m,m.ncAlgebras,"generator",q,BigInteger.ONE);
        Object q2=run(m,m.ncAlgebras,"quotient",q,run(m,m.ncAlgebras,"multiply",yq,yq));
        NCQuotientElement x2=(NCQuotientElement)run(m,m.ncAlgebras,"generator",q2,BigInteger.ZERO),y2=(NCQuotientElement)run(m,m.ncAlgebras,"generator",q2,BigInteger.ONE);
        Object anti=run(m,m.ncAlgebras,"add",run(m,m.ncAlgebras,"multiply",x2,y2),run(m,m.ncAlgebras,"multiply",y2,x2));
        Object ext=run(m,m.ncAlgebras,"quotient",x2,anti);
        assertEquals(BigInteger.valueOf(4),run(m,m.ncAlgebras,"finite-dimension",ext,null));
        FiniteAssociativeElement fa=(FiniteAssociativeElement)run(m,m.ncAlgebras,"to-finite-associative",ext,null);
        assertEquals(2,fa.centerBasis().size());
        assertEquals(Arrays.asList(BigInteger.ONE,BigInteger.valueOf(2),BigInteger.ONE,BigInteger.ZERO),run(m,m.ncAlgebras,"hilbert-function",ext,BigInteger.valueOf(3)));
        assertNotNull(y);
    }
}
