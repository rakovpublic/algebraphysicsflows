package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** G3: generic Jordan algebras against matrix computations and classical dimension formulas. */
public class Campaign32JordanExactTest {
    @Test public void hermitianMatricesMatchClassicalData(){
        for(int m=1;m<=4;m++){ JordanElement.Structure h=JordanElement.symmetricMatrices(m);
            assertEquals(m*(m+1)/2,h.dimension()); assertTrue(h.semisimple()); assertEquals(m*(m-1)/2,h.derivationDimension()); } // Der H_m = so(m)
        JordanElement.Structure h3=JordanElement.symmetricMatrices(3); // basis E11,E12+E21,E13+E31,E22,E23+E32,E33
        JordanElement e11=h3.basis(0); assertEquals(Arrays.asList(3,2,1),e11.peirce());
        JordanElement d=new JordanElement(h3,v(1,0,0,2,0,3)); assertEquals(poly(-6,11,-6,1),d.minimalPolynomial());
        // U_x(y) = x y x, checked against explicit matrix products
        JordanElement x=new JordanElement(h3,v(1,2,0,0,1,0)),y=new JordanElement(h3,v(0,1,1,1,0,2));
        RationalMatrix X=matrix(new long[][]{{1,2,0},{2,0,1},{0,1,0}}),Y=matrix(new long[][]{{0,1,1},{1,1,0},{1,0,2}}),U=X.multiply(Y).multiply(X);
        RationalVector u=x.quadratic(y).coordinates(); assertEquals(U.get(0,0),u.get(0)); assertEquals(U.get(0,1),u.get(1)); assertEquals(U.get(1,1),u.get(3)); assertEquals(U.get(1,2),u.get(4)); assertEquals(U.get(2,2),u.get(5));
        assertEquals(x.quadratic(y),x.triple(y,x));
    }
    @Test public void spinFactorsAndSpecialAlgebras(){
        JordanElement.Structure sp=JordanElement.spinFactor(matrix(new long[][]{{1,0,0},{0,1,0},{0,0,-1}}));
        assertTrue(sp.semisimple()); assertEquals(3,sp.derivationDimension()); // so(2,1)
        JordanElement.Structure deg=JordanElement.spinFactor(matrix(new long[][]{{0,0},{0,0}}));
        assertFalse(deg.semisimple()); assertEquals(2,deg.traceRadicalDimension());
        JordanElement v=new JordanElement(sp,v(0,1,0,0)); assertEquals(poly(-1,0,1),v.minimalPolynomial()); // v^2 = B(v,v) 1
        JordanElement.Structure m2=JordanElement.special(FiniteAssociativeElement.matrixTwo()); assertEquals(4,m2.dimension()); assertTrue(m2.semisimple()); assertEquals(3,m2.derivationDimension());
        JordanElement.Structure tp=JordanElement.special(FiniteAssociativeElement.truncatedPolynomial(3)); assertFalse(tp.semisimple());
    }
    @Test public void nonJordanDataIsRejected(){
        // commutative algebra with e1 e1 = e2, e2 e2 = e1 (plus unit) fails the Jordan identity
        Rational[] t=new Rational[27]; Arrays.fill(t,q(0)); for(int i=0;i<3;i++){ t[(i*3+0)*3+i]=q(1); t[(i*3+i)*3+0]=q(1);} t[(2*3+1)*3+1]=q(1); t[(1*3+2)*3+2]=q(1);
        try{ new JordanElement.Structure(new RationalTensor(new int[]{3,3,3},t)); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Jordan identity")); }
        Rational[] nc=new Rational[8]; Arrays.fill(nc,q(0)); nc[(0*2+0)*2+0]=q(1); nc[(1*2+0)*2+1]=q(1);
        try{ new JordanElement.Structure(new RationalTensor(new int[]{2,2,2},nc)); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("commutative")); }
    }
    @Test public void nativeFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        Object e=run(m,m.jordanAlgebras,"symmetric-matrices",BigInteger.valueOf(3),BigInteger.ZERO);
        assertEquals(Arrays.asList(BigInteger.valueOf(3),BigInteger.valueOf(2),BigInteger.ONE),run(m,m.jordanAlgebras,"peirce-dimensions",e,null));
        assertEquals(BigInteger.valueOf(3),run(m,m.jordanAlgebras,"derivation-dimension",e,null));
        Object s=run(m,m.jordanAlgebras,"special-from-associative",FiniteAssociativeElement.matrixTwo().basis(1),null);
        assertEquals(Boolean.TRUE,run(m,m.jordanAlgebras,"is-semisimple",s,null));
    }
}
