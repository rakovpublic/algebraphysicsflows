package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.calculus.*;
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

/** G1/G2: polynomial Poisson structures and star products, against closed forms and independent implementations. */
public class Campaign32PoissonDeformationExactTest {
    static MultivariatePolynomial x(int n,int i){ return MultivariatePolynomial.variable(n,i); }
    @Test public void jacobiIsVerifiedAndCasimirsMatchInvariantTheory(){
        try{ new PoissonElement.Structure(new PolynomialMap(x(3,2),x(3,0).multiply(x(3,0)),x(3,1))); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Jacobi")); }
        PoissonElement.Structure so3=PoissonElement.Structure.liePoisson(so3Constants());
        // invariants of so(3) on g*: Q[r^2]; dimensions of degree<=2k slices are k+1
        for(int k=0;k<=3;k++) assertEquals(k+1,so3.casimirs(2*k).size());
        MultivariatePolynomial r2=x(3,0).multiply(x(3,0)).add(x(3,1).multiply(x(3,1))).add(x(3,2).multiply(x(3,2)));
        assertTrue(so3.element(r2).isCasimir());
        assertEquals(0,so3.poissonFirstCohomologySlice(2)); // H^1 of a semisimple Lie-Poisson structure vanishes
        // quadratic pi^{ij}=c_ij x_i x_j with c=(1,2,-3): Casimir x^a y^b z^c with a*c_12..: monomials with b+2c=0,... only constants up to degree 3 here
        assertEquals(1,quadratic().casimirs(3).size());
        // zero Poisson structure on Q^2: every vector field is Poisson, no Hamiltonians: slice d=1 has dimension 2*3
        assertEquals(6,new PoissonElement.Structure(new PolynomialMap(MultivariatePolynomial.constant(2,q(0)))).poissonFirstCohomologySlice(1));
    }
    @Test public void kontsevichOrderTwoIsAssociativeAndMatchesMoyal(){
        PoissonElement.Structure[] all={PoissonElement.Structure.liePoisson(so3Constants()),quadratic()};
        for(PoissonElement.Structure s:all){ List<MultivariatePolynomial> b=s.monomialBasis(2);
            for(MultivariatePolynomial f:b) for(MultivariatePolynomial g:b) for(MultivariatePolynomial h:Arrays.asList(x(3,0),x(3,1).multiply(x(3,2))))
                for(MultivariatePolynomial r:s.associatorOrder2(f,g,h)) assertTrue(r.isZero()); }
        // sensitivity: dropping the 1/3 d(pi) term breaks associativity for so(3) (computed here independently)
        PoissonElement.Structure so3=all[0]; MultivariatePolynomial f=x(3,0).multiply(x(3,1)),g=x(3,2).multiply(x(3,2)),h=x(3,0).multiply(x(3,2));
        List<MultivariatePolynomial> assoc=naiveAssociator(so3,f,g,h); assertFalse(assoc.get(2).isZero());
    }
    static List<MultivariatePolynomial> naive(PoissonElement.Structure s,MultivariatePolynomial f,MultivariatePolynomial g){
        int n=s.variables(); MultivariatePolynomial b2=MultivariatePolynomial.constant(n,q(0));
        for(int i=0;i<n;i++)for(int j=0;j<n;j++)for(int k=0;k<n;k++)for(int l=0;l<n;l++) b2=b2.add(s.pi(i,j).multiply(s.pi(k,l)).multiply(f.partial(i).partial(k)).multiply(g.partial(j).partial(l)).scale(Rational.of(1,2)));
        return Arrays.asList(f.multiply(g),s.bracket(f,g),b2);
    }
    static List<MultivariatePolynomial> naiveAssociator(PoissonElement.Structure s,MultivariatePolynomial f,MultivariatePolynomial g,MultivariatePolynomial h){
        List<MultivariatePolynomial> fg=naive(s,f,g),gh=naive(s,g,h),out=new ArrayList<>(); for(int k=0;k<3;k++) out.add(MultivariatePolynomial.constant(s.variables(),q(0)));
        for(int a=0;a<=2;a++) for(int b=0;a+b<=2;b++){ out.set(a+b,out.get(a+b).add(naive(s,fg.get(a),h).get(b)).subtract(naive(s,f,gh.get(a)).get(b))); }
        return out;
    }
    @Test public void moyalClosedForms(){
        PoissonElement.Structure c=new PoissonElement.Structure(new PolynomialMap(MultivariatePolynomial.constant(2,q(1))));
        MultivariatePolynomial X=x(2,0),P=x(2,1);
        List<MultivariatePolynomial> xp=c.moyal(X,P),px=c.moyal(P,X);
        assertEquals(MultivariatePolynomial.constant(2,q(2)),xp.get(1).subtract(px.get(1))); // [x,p]_* = 2 hbar
        // x^2 * p^2 = x^2p^2 + 4hbar xp + 2hbar^2 (independent hand expansion)
        List<MultivariatePolynomial> s=c.moyal(X.multiply(X),P.multiply(P)); assertEquals(3,s.size());
        assertEquals(X.multiply(P).scale(q(4)),s.get(1)); assertEquals(MultivariatePolynomial.constant(2,q(2)),s.get(2));
        // Kontsevich order 2 agrees with Moyal through hbar^2 for constant pi
        for(MultivariatePolynomial f:c.monomialBasis(3)) for(MultivariatePolynomial g:c.monomialBasis(3)){ List<MultivariatePolynomial> m=c.moyal(f,g),k=c.starOrder2(f,g); for(int i=0;i<3;i++) assertEquals(i<m.size()?m.get(i):MultivariatePolynomial.constant(2,q(0)),k.get(i)); }
    }
    @Test public void nativeFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        PoissonElement r=(PoissonElement)run(m,m.poissonAlgebras,"lie-poisson",so3Constants(),x(3,0));
        PoissonElement y=(PoissonElement)run(m,m.poissonAlgebras,"with-polynomial",r,x(3,1));
        assertEquals(x(3,2),((PoissonElement)run(m,m.poissonAlgebras,"bracket",r,y)).polynomial());
        assertEquals(Boolean.TRUE,run(m,m.poissonAlgebras,"associative-to-order-2-on-degree",r,BigInteger.valueOf(2)));
        assertEquals(2,((List<?>)run(m,m.poissonAlgebras,"casimirs",r,BigInteger.valueOf(2))).size());
    }
}
