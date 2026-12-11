package mathematics;
import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationHigherGaugeExactTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    private BoundedAInfinity mixed(){Rational[] t=FiniteAssociativeElement.zeros(27);t[19]=q(1);return new BoundedAInfinity(new int[]{0,0,1},Arrays.asList(new RationalTensor(new int[]{3,3},FiniteAssociativeElement.zeros(9)),new RationalTensor(new int[]{3,3,3},t)));}
    @Test public void suspendedLieShuffleJacobiAndStrictMapsUseNonzeroBrackets(){
        Rational[] t=FiniteAssociativeElement.zeros(27);t[(2*3+0)*3+1]=q(1);t[(2*3+1)*3+0]=q(-1);t[(0*3+2)*3+0]=q(2);t[(0*3+0)*3+2]=q(-2);t[(1*3+2)*3+1]=q(-2);t[(1*3+1)*3+2]=q(2);
        BoundedLInfinity sl2=new BoundedLInfinity(new int[]{-1,-1,-1},Arrays.asList(new RationalTensor(new int[]{3,3},FiniteAssociativeElement.zeros(9)),new RationalTensor(new int[]{3,3,3},t)));
        assertEquals(true,run(m,m.lieHigher,"verify-identities",sl2,null));assertEquals(true,run(m,m.lieHigher,"strict-endomorphism",sl2,RationalMatrix.identity(3)));assertEquals(false,run(m,m.lieHigher,"strict-endomorphism",sl2,RationalMatrix.identity(3).scale(q(2))));
        t[(0*3+2)*3+0]=q(0);t[(0*3+0)*3+2]=q(0);BoundedLInfinity invalid=new BoundedLInfinity(new int[]{-1,-1,-1},Arrays.asList(new RationalTensor(new int[]{3,3},FiniteAssociativeElement.zeros(9)),new RationalTensor(new int[]{3,3,3},t)));assertEquals(false,run(m,m.lieHigher,"verify-identities",invalid,null));assertEquals(false,run(m,m.lieHigher,"strict-endomorphism",invalid,RationalMatrix.identity(3)));
    }
    @Test public void aToLInfinityAndBothMaurerCartanTwistsChangeTheActualDifferential(){
        BoundedAInfinity a=mixed();assertEquals(true,run(m,m.higher,"verify-identities",a,null));BoundedLInfinity l=(BoundedLInfinity)run(m,m.lieHigher,"from-A-infinity",a,null);assertEquals(true,run(m,m.lieHigher,"verify-identities",l,null));
        RationalVector w=v(1,0,0),probe=v(0,1,0),out=v(0,0,1);assertEquals(v(0,0,0),run(m,m.higher,"maurer-cartan-residual",a,w));assertEquals(v(0,0,0),run(m,m.lieHigher,"maurer-cartan-residual",l,w));
        BoundedAInfinity at=(BoundedAInfinity)run(m,m.higher,"twist",a,w);BoundedLInfinity lt=(BoundedLInfinity)run(m,m.lieHigher,"twist",l,w);assertEquals(out,run(m,m.higher,"unary-action",at,probe));assertEquals(out,run(m,m.lieHigher,"unary-action",lt,probe));assertEquals(true,run(m,m.higher,"verify-identities",at,null));assertEquals(true,run(m,m.lieHigher,"verify-identities",lt,null));assertEquals(v(0,0,0),run(m,m.lieHigher,"unary-action",lt,out));
        assertThrows(MathFailure.class,()->run(m,m.higher,"twist",a,v(1,1,0)));assertThrows(MathFailure.class,()->run(m,m.lieHigher,"twist",l,v(1,1,0)));assertThrows(MathFailure.class,()->run(m,m.lieHigher,"twist",l,v(0,0,1)));
    }
    private CanonicalBRSTState s(CanonicalBRSTState f){return (CanonicalBRSTState)run(m,m.canonicalBRST,"differential",f,null);}
    private CanonicalBRSTState product(CanonicalBRSTState a,CanonicalBRSTState b){return (CanonicalBRSTState)run(m,m.canonicalBRST,"multiply",a,b);}
    private CanonicalBRSTState add(CanonicalBRSTState a,CanonicalBRSTState b){return (CanonicalBRSTState)run(m,m.canonicalBRST,"add",a,b);}
    @Test public void actualCanonicalGhostAntighostAndConstraintTransformations(){
        CanonicalBRSTState a=CanonicalBRSTState.translation(),q0=(CanonicalBRSTState)run(m,m.canonicalBRST,"physical-coordinate",a,BigInteger.ZERO),p=(CanonicalBRSTState)run(m,m.canonicalBRST,"physical-coordinate",a,BigInteger.ONE),c=(CanonicalBRSTState)run(m,m.canonicalBRST,"ghost-antighost-coordinate",a,BigInteger.ZERO),b=(CanonicalBRSTState)run(m,m.canonicalBRST,"ghost-antighost-coordinate",a,BigInteger.ONE);
        assertEquals(c.scale(q(-1)),s(q0));assertEquals(p,s(b));assertEquals(a,run(m,m.canonicalBRST,"poisson",c,b));assertEquals(a,run(m,m.canonicalBRST,"poisson",b,c));assertEquals(BigInteger.valueOf(-1),run(m,m.canonicalBRST,"ghost-number",b,null));
        for(CanonicalBRSTState f:Arrays.asList(q0,p,c,b,product(q0,b))){assertTrue(s(s(f)).coordinates().isZero());assertEquals(s(product(b,f)),add(product(s(b),f),product(b,s(f)).scale(q(-1))));}
        CanonicalBRSTState omega=(CanonicalBRSTState)run(m,m.canonicalBRST,"charge",a,null);assertEquals(BigInteger.ONE,run(m,m.canonicalBRST,"ghost-number",omega,null));assertTrue(((CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",omega,omega)).coordinates().isZero());
    }
    @Test public void nonabelianConstraintClosureNilpotencyAndConstructorObstructions(){
        CanonicalBRSTState a=CanonicalBRSTState.affineLine();int n=a.constraints().ambient();CanonicalBRSTState c0=(CanonicalBRSTState)run(m,m.canonicalBRST,"ghost-antighost-coordinate",a,BigInteger.ZERO),c1=(CanonicalBRSTState)run(m,m.canonicalBRST,"ghost-antighost-coordinate",a,BigInteger.ONE);assertEquals(product(c0,c1),s(c0));
        for(int i=0;i<2;i++)assertTrue(s(s((CanonicalBRSTState)run(m,m.canonicalBRST,"physical-coordinate",a,BigInteger.valueOf(i)))).coordinates().isZero());for(int i=0;i<4;i++)assertTrue(s(s((CanonicalBRSTState)run(m,m.canonicalBRST,"ghost-antighost-coordinate",a,BigInteger.valueOf(i)))).coordinates().isZero());
        MultivariatePolynomial x=MultivariatePolynomial.variable(2,0),p=MultivariatePolynomial.variable(2,1);PolynomialMap bad=new PolynomialMap(x,p);RationalTensor zero=new RationalTensor(new int[]{2,2,2},FiniteAssociativeElement.zeros(8));assertThrows(MathFailure.class,()->run(m,m.canonicalBRST,"from-constraints",bad,zero));
        PolynomialMap g=new PolynomialMap(p,x.multiply(p));CanonicalBRSTState reconstructed=(CanonicalBRSTState)run(m,m.canonicalBRST,"from-constraints",g,a.constraints().structure());assertEquals(a,reconstructed);assertEquals(4,n);
    }
    @Test public void invariantFiniteBrstCohomologyHasRepresentativesAndExposesCutoffClasses(){
        CanonicalBRSTState a=CanonicalBRSTState.translation();for(int cutoff=1;cutoff<=3;cutoff++){
            assertEquals(BigInteger.ONE,run(m,m.canonicalBRST,"cohomology-dimension",a,v(0,cutoff)));assertEquals(BigInteger.ZERO,run(m,m.canonicalBRST,"cohomology-dimension",a,v(-1,cutoff)));assertEquals(BigInteger.ONE,run(m,m.canonicalBRST,"cohomology-dimension",a,v(1,cutoff)));
            for(Object x:(List<?>)run(m,m.canonicalBRST,"cohomology-representatives",a,v(0,cutoff)))assertTrue(s((CanonicalBRSTState)x).coordinates().isZero());
        }
        CanonicalBRSTState q0=a.physicalCoordinate(0),c=a.oddCoordinate(0);assertEquals(product(q0,c).scale(q(-2)),s(product(q0,q0))); // A cutoff-one H1 representative becomes exact at cutoff two.
        CanonicalBRSTState nonabelian=CanonicalBRSTState.affineLine();for(int g=-1;g<=1;g++){List<?> representatives=(List<?>)run(m,m.canonicalBRST,"cohomology-representatives",nonabelian,v(g,2));assertEquals(BigInteger.valueOf(representatives.size()),run(m,m.canonicalBRST,"cohomology-dimension",nonabelian,v(g,2)));for(Object r:representatives)assertTrue(s((CanonicalBRSTState)r).coordinates().isZero());}
    }
    @Test public void bracketSatisfiesEvenGradedJacobiOnRealConstraintGenerators(){
        CanonicalBRSTState a=CanonicalBRSTState.affineLine();List<CanonicalBRSTState> basis=Arrays.asList(a.physicalCoordinate(0),a.physicalCoordinate(1),a.oddCoordinate(0),a.oddCoordinate(1),a.oddCoordinate(2),a.oddCoordinate(3));
        for(CanonicalBRSTState x:basis)for(CanonicalBRSTState y:basis)for(CanonicalBRSTState z:basis){CanonicalBRSTState yz=(CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",y,z),xy=(CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",x,y),xz=(CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",x,z);CanonicalBRSTState left=(CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",x,yz),right=add((CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",xy,z),((CanonicalBRSTState)run(m,m.canonicalBRST,"poisson",y,xz)).scale(q(((x.ghostNumber()*y.ghostNumber())&1)==0?1:-1)));assertEquals(left,right);}
    }
}
