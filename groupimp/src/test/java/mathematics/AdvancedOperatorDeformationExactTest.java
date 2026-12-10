package mathematics;
import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

public class AdvancedOperatorDeformationExactTest {
    @Test public void adjointsPositivityStatesAndCStarIdentityInSupportedRealMatrices() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalOperator a=new RationalOperator(matrix(new long[][]{{0,3},{4,0}}));
        RationalOperator adjoint=(RationalOperator)run(m,m.operators,"adjoint",a,null);
        RationalOperator gram=(RationalOperator)run(m,m.operators,"compose",adjoint,a);
        assertEquals(q(16),run(m,m.operators,"norm-squared",a,null));
        assertEquals(q(256),run(m,m.operators,"norm-squared",gram,null));
        assertEquals(true,run(m,m.operators,"is-positive",gram,null));
        assertEquals(false,run(m,m.operators,"is-positive",new RationalOperator(matrix(new long[][]{{0,1},{1,0}})),null));
        assertEquals(true,run(m,m.operators,"is-positive",new RationalOperator(matrix(new long[][]{{1,1},{1,1}})),null));
        RationalOperator rho=new RationalOperator(RationalMatrix.identity(2).scale(Rational.of(1,2)));
        RationalOperator observable=new RationalOperator(matrix(new long[][]{{2,0},{0,6}}));
        assertEquals(true,run(m,m.operators,"is-density",rho,null)); assertEquals(false,run(m,m.operators,"is-pure-density",rho,null));
        assertEquals(q(4),run(m,m.operators,"expectation",rho,observable));
        RationalOperator pure=new RationalOperator(matrix(new long[][]{{1,0},{0,0}}));
        assertEquals(true,run(m,m.operators,"is-pure-density",pure,null));
        assertEquals(q(1),run(m,m.operators,"projection-K0-rank",pure,null));
        assertEquals(q(2),run(m,m.operators,"projection-K0-rank",new RationalOperator(RationalMatrix.identity(2)),null));
        try { run(m,m.operators,"norm-squared",new RationalOperator(matrix(new long[][]{{1,2},{0,1}})),null); fail(); } catch(MathFailure e) { assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,e.kind()); }
    }
    private RationalOperator jordan(ConcreteMathematics m,RationalOperator a,RationalOperator b) { return (RationalOperator)run(m,m.operators,"jordan",a,b); }
    @Test public void specialJordanIdentityPowerAssociativityAndCommutantReuse() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int x=-1;x<=1;x++) for(int y=-1;y<=1;y++) for(int z=-1;z<=1;z++) {
            RationalOperator a=new RationalOperator(matrix(new long[][]{{x,1},{y,z}})),b=new RationalOperator(matrix(new long[][]{{z,y},{1,x}}));
            RationalOperator square=jordan(m,a,a);
            assertEquals(jordan(m,jordan(m,square,b),a),jordan(m,square,jordan(m,b,a)));
            assertEquals(a.multiply(a).multiply(a),jordan(m,square,a));
            assertEquals(jordan(m,a,b),jordan(m,b,a));
        }
        RationalOperator diag=new RationalOperator(matrix(new long[][]{{1,0},{0,2}}));
        List<?> commutant=(List<?>)run(m,m.operators,"commutant-basis",diag,null); assertEquals(2,commutant.size());
        for(Object a:commutant) assertTrue(diag.commutator((RationalOperator)a).matrix().isZero());
    }
    @Test public void finiteSpectralGeometryHasSpectrumChiralityAndDistanceButFirstOrderCanFail() {
        ConcreteMathematics m=new ConcreteMathematics(); FiniteRealSpectralTriple triple=(FiniteRealSpectralTriple)run(m,m.operators,"two-point-triple",q(3),null);
        assertEquals(Rational.of(1,3),run(m,m.operators,"two-point-distance",triple,null));
        RationalOperator dirac=(RationalOperator)run(m,m.operators,"dirac",triple,null),grading=(RationalOperator)run(m,m.operators,"grading",triple,null);
        assertEquals(Arrays.asList(q(-3),q(3)),dirac.matrix().rationalEigenvalues());
        assertTrue(grading.multiply(dirac).add(dirac.multiply(grading)).matrix().isZero());
        assertEquals(false,run(m,m.operators,"real-J-first-order",triple,new RationalOperator(RationalMatrix.identity(2))));
        assertEquals(true,run(m,m.operators,"real-J-first-order",FiniteRealSpectralTriple.twoPoint(q(0)),new RationalOperator(RationalMatrix.identity(2))));
        try { run(m,m.operators,"two-point-distance",FiniteRealSpectralTriple.twoPoint(q(0)),null); fail(); } catch(MathFailure expected) {}
        try { new FiniteRealSpectralTriple(triple.generators(),new RationalOperator(matrix(new long[][]{{0,1},{0,0}})),null); fail(); } catch(MathFailure expected) {}
    }
    private MultivariatePolynomial poisson(ConcreteMathematics m,MultivariatePolynomial a,MultivariatePolynomial b) { return (MultivariatePolynomial)run(m,m.moyal,"canonical-poisson",a,b); }
    @Test public void canonicalPoissonJacobiLeibnizAndHamiltonianAction() {
        ConcreteMathematics m=new ConcreteMathematics(); MultivariatePolynomial x=MultivariatePolynomial.variable(2,0),p=MultivariatePolynomial.variable(2,1),one=MultivariatePolynomial.constant(2,q(1));
        List<MultivariatePolynomial> basis=Arrays.asList(one,x,p,x.multiply(x),p.multiply(p),x.multiply(p));
        assertEquals(one,poisson(m,x,p));
        for(MultivariatePolynomial a:basis) for(MultivariatePolynomial b:basis) for(MultivariatePolynomial c:basis) {
            assertTrue(poisson(m,a,poisson(m,b,c)).add(poisson(m,b,poisson(m,c,a))).add(poisson(m,c,poisson(m,a,b))).isZero());
            assertEquals(poisson(m,a,b).multiply(c).add(b.multiply(poisson(m,a,c))),poisson(m,a,b.multiply(c)));
        }
        MultivariatePolynomial h=x.multiply(x).add(p.multiply(p)).scale(Rational.of(1,2));
        assertEquals(p.scale(q(-1)),poisson(m,h,x)); assertEquals(x,poisson(m,h,p));
    }
    private TruncatedMoyal star(ConcreteMathematics m,TruncatedMoyal a,TruncatedMoyal b) { return (TruncatedMoyal)run(m,m.moyal,"star",a,b); }
    @Test public void moyalAssociativityAndFirstOrderPoissonCorrespondenceModuloDeclaredOrder() {
        ConcreteMathematics m=new ConcreteMathematics(); MultivariatePolynomial x=MultivariatePolynomial.variable(2,0),p=MultivariatePolynomial.variable(2,1),one=MultivariatePolynomial.constant(2,q(1));
        List<MultivariatePolynomial> polynomials=Arrays.asList(one,x,p,x.multiply(x),p.multiply(p),x.multiply(p),x.multiply(x).multiply(p));
        for(int order=0;order<=3;order++) for(MultivariatePolynomial a:polynomials) for(MultivariatePolynomial b:polynomials) {
            TruncatedMoyal f=TruncatedMoyal.constant(a,order),g=TruncatedMoyal.constant(b,order);
            assertEquals(a.multiply(b),star(m,f,g).coefficient(0));
            if(order>0) assertEquals(poisson(m,a,b),star(m,f,g).add(star(m,g,f).scale(q(-1))).coefficient(1));
            for(MultivariatePolynomial c:polynomials) {
                TruncatedMoyal h=TruncatedMoyal.constant(c,order);
                assertEquals(star(m,star(m,f,g),h),star(m,f,star(m,g,h)));
            }
        }
        TruncatedMoyal f=TruncatedMoyal.constant(x,3).add(TruncatedMoyal.constant(p,3).shift());
        assertEquals(star(m,star(m,f,f),f),star(m,f,star(m,f,f)));
        try { star(m,TruncatedMoyal.constant(x,1),TruncatedMoyal.constant(x,2)); fail(); } catch(MathFailure expected) {}
    }
    @Test public void exactQuadraticFieldsGaloisActionsAndMinimalPolynomialSplitting() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int d:new int[]{-3,-1,2,5,13}) for(int a=-2;a<=2;a++) for(int b=-2;b<=2;b++) {
            RationalQuadratic value=new RationalQuadratic(d,q(a),q(b));
            assertEquals(value,run(m,m.quadraticFields,"conjugate",value.conjugate(),null));
            assertEquals(q(2L*a),run(m,m.quadraticFields,"trace",value,null));
            assertEquals(q((long)a*a-(long)d*b*b),run(m,m.quadraticFields,"norm",value,null));
            assertEquals(new RationalQuadratic(d,value.norm(),q(0)),run(m,m.quadraticFields,"multiply",value,value.conjugate()));
            Polynomial minimal=(Polynomial)run(m,m.quadraticFields,"minimal-polynomial",value,null);
            RationalQuadratic evaluated=new RationalQuadratic(d,q(0),q(0));
            for(int k=minimal.degree();k>=0;k--) evaluated=evaluated.multiply(value).add(new RationalQuadratic(d,minimal.coefficient(k),q(0)));
            assertEquals(new RationalQuadratic(d,q(0),q(0)),evaluated);
            if(a!=0||b!=0) assertEquals(new RationalQuadratic(d,q(1),q(0)),value.multiply((RationalQuadratic)run(m,m.quadraticFields,"inverse",value,null)));
        }
        for(int d:new int[]{0,1,4,8,12}) try { new RationalQuadratic(d,q(1),q(1)); fail(); } catch(MathFailure expected) {}
    }
}
