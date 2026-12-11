package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** A1: rational quadratic forms, checked against the two- and three-square theorems and explicit isometries. */
public class Campaign32QuadraticFormExactTest {
    static QuadraticSpaceElement.Space diag(long... d){ long[][] a=new long[d.length][d.length]; for(int i=0;i<d.length;i++) a[i][i]=d[i]; return new QuadraticSpaceElement.Space(matrix(a)); }
    static boolean sumOfTwoSquares(int m){ for(int p=2;p<=m;p++){ int v=0; while(m%p==0){ m/=p; v++; } if(p%4==3&&v%2==1) return false; } return true; }
    static boolean sumOfThreeSquares(int m){ while(m%4==0) m/=4; return m%8!=7; }
    @Test public void isotropyMatchesClassicalSquareTheorems(){
        for(int m=1;m<=60;m++){
            assertEquals("x^2+y^2-"+m+"z^2",sumOfTwoSquares(m),diag(1,1,-m).isotropic());
            assertEquals("x^2+y^2+z^2-"+m+"w^2",sumOfThreeSquares(m),diag(1,1,1,-m).isotropic());
        }
        assertFalse(diag(1,1,1).isotropic()); assertTrue(diag(1,-1).isotropic()); assertFalse(diag(1,-2).isotropic()); assertTrue(diag(1,1,1,1,-1).isotropic());
    }
    @Test public void diagonalisationAndClassification(){
        QuadraticSpaceElement.Space h=new QuadraticSpaceElement.Space(matrix(new long[][]{{0,1},{1,0}})); // hyperbolic plane
        assertTrue(h.isometric(diag(1,-1))); assertEquals(BigInteger.valueOf(-1),h.discriminant()); assertTrue(h.isotropic());
        assertTrue(diag(1,1).isometric(diag(2,2)));   // (x+y)^2+(x-y)^2
        assertFalse(diag(1,1).isometric(diag(3,3)));  // same rank/signature/disc, Hasse at 3 differs
        assertEquals(-1,diag(3,3).hasse(BigInteger.valueOf(3))); assertEquals(1,diag(1,1).hasse(BigInteger.valueOf(3)));
        assertFalse(diag(1,1).isometric(diag(1,3)));
        QuadraticSpaceElement.Space deg=new QuadraticSpaceElement.Space(matrix(new long[][]{{1,1,0},{1,1,0},{0,0,2}}));
        assertEquals(2,deg.rank()); assertArrayEquals(new int[]{2,0,1},deg.signature()); assertTrue(deg.isometric(diag(1,0,2)));
        // Hilbert symbol reciprocity: product over all places is 1
        long[][] pairs={{3,5},{-1,-1},{2,7},{-3,10},{6,-15}};
        for(long[] pr:pairs){ int prod=QuadraticSpaceElement.hilbert(q(pr[0]),q(pr[1]),BigInteger.ZERO); for(int p:new int[]{2,3,5,7,11,13}) prod*=QuadraticSpaceElement.hilbert(q(pr[0]),q(pr[1]),BigInteger.valueOf(p)); assertEquals(1,prod); }
    }
    @Test public void reflectionsAndCliffordBridge(){
        QuadraticSpaceElement.Space s=new QuadraticSpaceElement.Space(matrix(new long[][]{{2,1,0},{1,0,3},{0,3,-1}}));
        QuadraticSpaceElement u=new QuadraticSpaceElement(s,v(1,0,0)),x=new QuadraticSpaceElement(s,v(1,2,-1)),y=new QuadraticSpaceElement(s,v(0,1,4));
        assertEquals(x.bilinear(y),u.reflect(x).bilinear(u.reflect(y))); assertEquals(x,u.reflect(u.reflect(x)));
        for(QuadraticSpaceElement z:Arrays.asList(u,x,y,x.add(y))){ RationalClifford c=z.cliffordImage(); RationalClifford sq=c.multiply(c);
            assertEquals(RationalClifford.basis(s.diagonal(),0).scale(z.norm()),sq); }
        try{ new QuadraticSpaceElement.Space(matrix(new long[][]{{1,2},{0,1}})); fail(); }catch(MathFailure expected){}
    }
    @Test public void nativeFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        Object h=run(m,m.quadraticSpaces,"vector",matrix(new long[][]{{0,1},{1,0}}),v(1,1));
        assertEquals(q(2),run(m,m.quadraticSpaces,"quadratic-value",h,null));
        assertEquals(Boolean.TRUE,run(m,m.quadraticSpaces,"isotropic",h,null));
        Object d=run(m,m.quadraticSpaces,"vector",matrix(new long[][]{{3,0},{0,3}}),v(1,0));
        assertEquals(BigInteger.valueOf(-1),run(m,m.quadraticSpaces,"hasse-invariant",d,BigInteger.valueOf(3)));
        assertEquals(Boolean.FALSE,run(m,m.quadraticSpaces,"isometric",d,run(m,m.quadraticSpaces,"vector",matrix(new long[][]{{1,0},{0,1}}),v(1,0))));
    }
}
