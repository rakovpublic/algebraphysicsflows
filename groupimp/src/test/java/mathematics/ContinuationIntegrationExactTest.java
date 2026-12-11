package mathematics;
import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationIntegrationExactTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    private TruncatedHeisenbergState vertex(TruncatedHeisenbergState v,int mode,TruncatedHeisenbergState w){return (TruncatedHeisenbergState)run(m,m.heisenberg,"vertex-apply",run(m,m.heisenberg,"vertex-mode",v,BigInteger.valueOf(mode)),w);}
    @Test public void allStateVertexVacuumCreationTranslationAndSugawaraHoldAwayFromProjection(){
        TruncatedHeisenbergState vac=TruncatedHeisenbergState.vacuum(6),a=vac.mode(-1),a2=a.mode(-1),mixed=a.mode(-2),omega=a2.scale(Rational.of(1,2)),w=vac.add(a);
        for(TruncatedHeisenbergState v:Arrays.asList(vac,a,a2,mixed,vac.mode(-3))){assertEquals(v,vertex(v,-1,vac));assertEquals(v.virasoro(-1),vertex(v,-2,vac));for(int k=-2;k<=3;k++){assertEquals(vertex(v,k-1,w).scale(q(-k)),vertex(v.virasoro(-1),k,w));assertEquals(k==-1?w:w.scale(q(0)),vertex(vac,k,w));}}
        for(int k=-3;k<=4;k++){assertEquals(w.virasoro(k-1),vertex(omega,k,w));assertEquals(w.mode(k),vertex(a,k,w));}
        assertEquals(w.scale(q(0)),run(m,m.heisenberg,"vertex-apply",new BoundedVertexMode(a,BigInteger.ONE.shiftLeft(100)),w));
    }
    @Test public void nonGeneratorVertexCommutatorsAgreeWithWickContractionsAndBoundaryFailureIsVisible(){
        TruncatedHeisenbergState vac=TruncatedHeisenbergState.vacuum(6),a=vac.mode(-1),square=a.mode(-1),w=vac.add(a);
        for(int i=-1;i<=2;i++)for(int j=-1;j<=2;j++){TruncatedHeisenbergState left=vertex(a,i,vertex(square,j,w)).add(vertex(square,j,vertex(a,i,w)).scale(q(-1)));assertEquals(vertex(a,i+j-1,w).scale(q(2L*i)),left);}
        TruncatedHeisenbergState top=vac;for(int i=0;i<6;i++)top=top.mode(-1);TruncatedHeisenbergState comm=vertex(a,1,vertex(a,-1,top)).add(vertex(a,-1,vertex(a,1,top)).scale(q(-1)));assertNotEquals(top,comm);
    }
    @Test public void pointedHomFusionDualityAndRibbonBalancingHaveConcreteCoefficients(){
        PointedBraidedCategory c=new PointedBraidedCategory(ones(2,2,2),matrix(new long[][]{{1,1},{1,-1}}));PointedRibbonData r=(PointedRibbonData)run(m,m.braided,"canonical-ribbon",c,null);assertEquals(v(1,-1),run(m,m.braided,"ribbon-twists",r,null));assertEquals(true,run(m,m.braided,"verify-rigidity",c,null));assertEquals(true,run(m,m.braided,"verify-ribbon",r,null));assertEquals(BigInteger.ONE,run(m,m.braided,"hom-dimension",c,v(1,1)));assertEquals(BigInteger.ZERO,run(m,m.braided,"hom-dimension",c,v(1,0)));assertEquals(BigInteger.ONE,run(m,m.braided,"fusion-multiplicity",c,v(1,1,0)));assertEquals(q(1),run(m,m.braided,"coevaluation",c,BigInteger.ONE));assertThrows(MathFailure.class,()->run(m,m.braided,"with-ribbon-twist",c,v(1,2)));assertThrows(MathFailure.class,()->run(m,m.braided,"dual",c,BigInteger.ONE.shiftLeft(80)));
    }
    @Test public void twoPairMoyalCommutatorsAssociativityCasimirsAndAffineEquivalenceAreExact(){
        MultivariatePolynomial x=MultivariatePolynomial.variable(4,0),p=MultivariatePolynomial.variable(4,1),y=MultivariatePolynomial.variable(4,2),r=MultivariatePolynomial.variable(4,3);TruncatedMoyal a=TruncatedMoyal.constant(x.multiply(y).add(p),3),b=TruncatedMoyal.constant(p.multiply(r).add(y),3),c=TruncatedMoyal.constant(x.multiply(r).add(y.multiply(p)),3);
        assertEquals(a.multiply(b).multiply(c),run(m,m.moyal,"star",a,run(m,m.moyal,"star",b,c)));assertEquals(TruncatedMoyal.constant(MultivariatePolynomial.constant(4,q(1)),3).shift(),TruncatedMoyal.constant(y,3).multiply(TruncatedMoyal.constant(r,3)).add(TruncatedMoyal.constant(r,3).multiply(TruncatedMoyal.constant(y,3)).scale(q(-1))));assertEquals(false,run(m,m.moyal,"is-Poisson-Casimir",a,null));assertEquals(true,run(m,m.moyal,"is-Poisson-Casimir",TruncatedMoyal.constant(MultivariatePolynomial.constant(4,q(7)),3),null));
        PolynomialMap phi=new PolynomialMap(x.add(p).add(MultivariatePolynomial.constant(4,q(2))),p,y,r);assertEquals(true,run(m,m.moyal,"is-canonical-Poisson-map",phi,null));PolynomialMap inverse=(PolynomialMap)run(m,m.moyal,"inverse-affine-Poisson-map",phi,null);assertEquals(a,run(m,m.moyal,"affine-Poisson-pullback",run(m,m.moyal,"affine-Poisson-pullback",a,phi),inverse));assertEquals(run(m,m.moyal,"affine-Poisson-pullback",a.multiply(b),phi),((TruncatedMoyal)run(m,m.moyal,"affine-Poisson-pullback",a,phi)).multiply((TruncatedMoyal)run(m,m.moyal,"affine-Poisson-pullback",b,phi)));
        PolynomialMap nonlinear=new PolynomialMap(x,p.add(x.multiply(x)),y,r);assertEquals(true,run(m,m.moyal,"is-canonical-Poisson-map",nonlinear,null));assertThrows(MathFailure.class,()->run(m,m.moyal,"affine-Poisson-pullback",a,nonlinear));
    }
    @Test public void quadraticGaloisRegularEmbeddingsAndNcBridgePreserveActualFieldProducts(){
        for(int d:new int[]{-1,2,5}){RationalQuadratic a=new RationalQuadratic(d,q(1),q(2)),b=new RationalQuadratic(d,q(3),q(-1));RationalMatrix regular=(RationalMatrix)run(m,m.quadraticFields,"regular-matrix",a,null),g=(RationalMatrix)run(m,m.quadraticFields,"galois-action-matrix",a,null);assertEquals(a.norm(),regular.determinant());assertEquals(a,run(m,m.quadraticFields,"from-regular-matrix",a,regular));assertEquals(a.conjugate().regularMatrix(),g.multiply(regular).multiply(g));assertEquals(a.multiply(b).regularMatrix(),regular.multiply(b.regularMatrix()));FiniteAssociativeElement x=(FiniteAssociativeElement)run(m,m.finiteAssociative,"from-quadratic-field",a,null),y=(FiniteAssociativeElement)run(m,m.finiteAssociative,"from-quadratic-field",b,null);assertEquals(a.multiply(b).finiteAlgebra(),run(m,m.finiteAssociative,"multiply",x,y));assertEquals(BigInteger.ZERO,run(m,m.universalForms,"hochschild-dimension",UniversalDifferentialForm.fromElement(x),BigInteger.ONE));}
    }
    @Test public void exceptionalAlbertJordanIdentityCubicNormAdjointAndInverseUseNativeOctonions(){
        Rational[] v=FiniteAssociativeElement.zeros(27),w=FiniteAssociativeElement.zeros(27);for(int i=0;i<27;i++){v[i]=q((i%5)-2);w[i]=q((i%7)-3);}v[0]=q(11);v[1]=q(13);v[2]=q(17);AlbertJordanElement a=(AlbertJordanElement)run(m,m.albert,"from-coordinates",new RationalVector(v),null),b=new AlbertJordanElement(new RationalVector(w)),aa=(AlbertJordanElement)run(m,m.albert,"jordan",a,a),zero=a.scale(q(0));assertEquals(a,run(m,m.albert,"jordan",a,AlbertJordanElement.unit()));assertEquals(a.jordan(b),b.jordan(a));assertEquals(aa.jordan(a.jordan(b)),a.jordan(aa.jordan(b)));assertEquals(zero,run(m,m.albert,"cubic-residual",a,null));assertEquals(AlbertJordanElement.unit().scale(a.determinant()),run(m,m.albert,"jordan",a,run(m,m.albert,"quadratic-adjoint",a,null)));assertNotEquals(q(0),a.determinant());assertEquals(AlbertJordanElement.unit(),run(m,m.albert,"jordan",a,run(m,m.albert,"inverse",a,null)));assertEquals(a.coordinates(),((RationalMatrix)run(m,m.albert,"left-action-matrix",a,null)).multiply(AlbertJordanElement.unit().coordinates()));assertTrue(((Rational)run(m,m.albert,"trace-form",a,a)).signum()>0);
        Rational[] e=FiniteAssociativeElement.zeros(27);e[3]=q(1);AlbertJordanElement off=new AlbertJordanElement(new RationalVector(e)),diag=AlbertJordanElement.diagonal(v(1,0,0));assertNotEquals(diag.jordan(off).jordan(off),diag.jordan(off.jordan(off)));assertThrows(MathFailure.class,()->run(m,m.albert,"inverse",diag,null));
    }
}
