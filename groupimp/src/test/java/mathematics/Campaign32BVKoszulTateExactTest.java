package mathematics;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** C1/C4/D1-D3: graded signs, BV identities, canonical transformations, Koszul-Tate resolutions, DGA tensor/morphisms, superchart Berezinians. */
public class Campaign32BVKoszulTateExactTest {
    static SuperPolynomial x(int i){ return g(bv(),i); }
    static List<SuperPolynomial> samples(){ SuperPolynomial a=x(0),b=x(1),c=x(2),d=x(3);
        return Arrays.asList(a,b,c,d,a.multiply(b),a.multiply(a).multiply(c),b.multiply(c),a.multiply(d).add(b.multiply(c)),c.multiply(d),a.multiply(b).multiply(c).multiply(d).add(a)); }
    @Test public void gradedCommutativityUsesTotalParity(){
        for(SuperPolynomial u:samples()) for(SuperPolynomial w:samples()) if(u.isHomogeneous()&&w.isHomogeneous()) assertTrue(u.supercommutator(w).isZero());
        assertTrue(x(1).multiply(x(1)).isZero()); assertFalse(x(0).multiply(x(0)).isZero());
    }
    @Test public void bvLaplacianIdentities(){
        for(SuperPolynomial f:samples()){ assertTrue(f.bvLaplacian().bvLaplacian().isZero());
            for(SuperPolynomial g:samples()){ if(!f.isHomogeneous()) continue; int p=f.totalParity();
                SuperPolynomial lhs=f.multiply(g).bvLaplacian(),rhs=f.bvLaplacian().multiply(g);
                SuperPolynomial t=f.multiply(g.bvLaplacian()).add(f.antibracket(g)); rhs=p==0?rhs.add(t):rhs.subtract(t); assertEquals(lhs,rhs); } }
        // quantum master defect convention: Delta(S^2)=2 S Delta S+(S,S) for even S
        SuperPolynomial S=x(1).multiply(x(2)).add(x(0).multiply(x(0)).multiply(x(1)).multiply(x(2)));
        assertEquals(S.multiply(S).bvLaplacian(),S.multiply(S.bvLaplacian()).scale(q(2)).add(S.antibracket(S)));
        assertEquals(S.antibracket(S).scale(Rational.of(1,2)).add(S.bvLaplacian().scale(q(3))),S.quantumMasterDefect(q(3)));
    }
    @Test public void canonicalTransformationsPreserveTheMasterEquation(){
        SuperPolynomial S=x(1).multiply(x(2)); assertTrue(S.antibracket(S).isZero());
        SuperPolynomial psi=x(1).multiply(x(0)).multiply(x(0)); // odd generating function x* x^2
        SuperPolynomial T=S.canonicalTransform(psi); assertTrue(T.antibracket(T).isZero()); assertNotEquals(S,T);
        try{ S.canonicalTransform(x(0)); fail(); }catch(MathFailure expected){}
        SuperPolynomial fixed=S.gaugeFix(x(0).multiply(x(2)));
        // x* -> d psi/dx = c, c* -> d psi/dc = x: S=x* c becomes c*c=0
        assertTrue(fixed.isZero());
        try{ S.gaugeFix(x(1)); fail(); }catch(MathFailure expected){}
    }
    @Test public void koszulTateDetectsReducibility(){
        MultivariatePolynomial a=MultivariatePolynomial.variable(2,0),b=MultivariatePolynomial.variable(2,1);
        SemiFreeDGA regular=SemiFreeDGA.koszulTate(new PolynomialMap(a,b),null);
        assertEquals(1,regular.cohomologyDimension(0,0)); for(int w=1;w<=3;w++){ assertEquals(0,regular.cohomologyDimension(0,w)); assertEquals(0,regular.cohomologyDimension(-1,w)); }
        SemiFreeDGA redundant=SemiFreeDGA.koszulTate(new PolynomialMap(a,a),null);
        assertEquals(1,redundant.cohomologyDimension(-1,1)); // P1-P2 is a nontrivial cycle
        SemiFreeDGA resolved=SemiFreeDGA.koszulTate(new PolynomialMap(a,a),matrix(new long[][]{{1,-1}}));
        for(int w=1;w<=3;w++){ assertEquals(0,resolved.cohomologyDimension(-1,w)); assertEquals(0,resolved.cohomologyDimension(-2,w)); }
        try{ SemiFreeDGA.koszulTate(new PolynomialMap(a,a),matrix(new long[][]{{1,1,1}})); fail(); }catch(MathFailure expected){}
    }
    @Test public void dgaTensorLeibnizAndMorphisms(){
        SemiFreeDGA a=LieSuperElement.Structure.gl(1,1).chevalleyEilenberg(); SemiFreeDGA t=a.tensor(a);
        assertEquals(8,t.presentation().signature().size());
        // Kunneth in total degree 1: H^1(A tensor A)=2 H^1(A)H^0(A)
        assertEquals(2,t.cohomologyDimension(1,1));
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) assertTrue(a.generator(i).leibnizDefect(a.generator(j).multiply(a.generator(i))).value().isZero());
        SemiFreeDGAMorphism id=SemiFreeDGAMorphism.identity(a.presentation());
        List<SuperPolynomial> bad=new ArrayList<>(id.images()); bad.set(0,bad.get(0).scale(q(2)));
        try{ new SemiFreeDGAMorphism(a.presentation(),a.presentation(),bad); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("chain")); }
    }
    @Test public void bvBRSTFromMasterAction(){
        SemiFreeDGA s=SemiFreeDGA.fromMasterAction(x(1).multiply(x(2)));
        for(int i=0;i<4;i++) assertTrue(s.generator(i).differential().differential().value().isZero());
        try{ SemiFreeDGA.fromMasterAction(x(0).multiply(x(1)).add(x(1).multiply(x(1)).add(x(0).multiply(x(3))))); fail(); }catch(MathFailure expected){}
    }
    @Test public void linearSuperchartsAndBerezinIntegral(){
        SuperPolynomial.Signature s=SuperPolynomial.Signature.of(new int[]{0,0,1,1},new int[]{0,0,0,0});
        SuperPolynomial f=g(s,0).multiply(g(s,2)).multiply(g(s,3)).add(g(s,1).multiply(g(s,2)));
        RationalMatrix m=matrix(new long[][]{{2,1,0,0},{0,1,0,0},{0,0,1,2},{0,0,3,4}});
        assertEquals(Rational.of(2).divide(q(-2)),f.berezinian(m));
        // Berezin integral of the pullback = det(odd block) * (integral of f) pulled back along the even block.
        SuperPolynomial lhs=f.linearChange(m).berezin(),rhs=f.berezin().linearChange(m).scale(q(-2)); assertEquals(lhs,rhs);
        try{ f.linearChange(matrix(new long[][]{{1,0,1,0},{0,1,0,0},{0,0,1,0},{0,0,0,1}})); fail(); }catch(MathFailure expected){}
    }
    @Test public void automaticKoszulTateFindsSyzygiesAndResolvesQuotient(){
        MultivariatePolynomial a=MultivariatePolynomial.variable(2,0),b=MultivariatePolynomial.variable(2,1);
        // redundant constraints (a,a): one ghost-for-ghost detected automatically, as with the supplied syzygy
        SemiFreeDGA auto=SemiFreeDGA.koszulTateAutomatic(new PolynomialMap(a,a),2,3);
        assertEquals(5,auto.presentation().signature().size()); for(int w=1;w<=3;w++){ assertEquals(0,auto.cohomologyDimension(-1,w)); assertEquals(0,auto.cohomologyDimension(-2,w)); }
        // non-regular (a^2, ab): Koszul syzygy b*a^2 - a*ab in weight 3; H_0 = Q[a,b]/(a^2,ab) has Hilbert function 1,2,1,1,1 (independent count of monomials b^k)
        SemiFreeDGA r=SemiFreeDGA.koszulTateAutomatic(new PolynomialMap(a.multiply(a),a.multiply(b)),2,5);
        assertTrue(r.presentation().signature().size()>4);
        for(int w=1;w<=5;w++){ assertEquals(0,r.cohomologyDimension(-1,w)); assertEquals(0,r.cohomologyDimension(-2,w)); }
        int[] h0={1,2,1,1,1,1}; for(int w=0;w<=5;w++) assertEquals("H_0 weight "+w,h0[w],r.cohomologyDimension(0,w));
        assertEquals(1,SemiFreeDGA.koszulTate(new PolynomialMap(a.multiply(a),a.multiply(b)),null).cohomologyDimension(-1,3));
        // regular sequence: nothing to add
        assertEquals(4,SemiFreeDGA.koszulTateAutomatic(new PolynomialMap(a,b),2,4).presentation().signature().size());
    }
}
