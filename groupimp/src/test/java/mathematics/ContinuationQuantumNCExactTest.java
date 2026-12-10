package mathematics;
import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationQuantumNCExactTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    private FiniteAssociativeElement mul(FiniteAssociativeElement a,FiniteAssociativeElement b){return (FiniteAssociativeElement)run(m,m.finiteAssociative,"multiply",a,b);}
    private UniversalDifferentialForm form(FiniteAssociativeElement a){return (UniversalDifferentialForm)run(m,m.universalForms,"from-element",a,null);}
    private UniversalDifferentialForm product(UniversalDifferentialForm a,UniversalDifferentialForm b){return (UniversalDifferentialForm)run(m,m.universalForms,"multiply",a,b);}
    private UniversalDifferentialForm d(UniversalDifferentialForm a){return (UniversalDifferentialForm)run(m,m.universalForms,"differential",a,null);}
    private UniversalDifferentialForm add(UniversalDifferentialForm a,UniversalDifferentialForm b){return (UniversalDifferentialForm)run(m,m.universalForms,"add",a,b);}
    @Test public void validatedPresentationsCentersOppositesAndFaithfulRegularAction(){
        FiniteAssociativeElement.Presentation a=FiniteAssociativeElement.matrixTwo();
        for(int i=0;i<4;i++)for(int j=0;j<4;j++){FiniteAssociativeElement x=a.basis(i),y=a.basis(j);RationalMatrix left=(RationalMatrix)run(m,m.finiteAssociative,"left-matrix",mul(x,y),null);assertEquals(((RationalMatrix)run(m,m.finiteAssociative,"left-matrix",x,null)).multiply((RationalMatrix)run(m,m.finiteAssociative,"left-matrix",y,null)),left);
            FiniteAssociativeElement op=(FiniteAssociativeElement)run(m,m.finiteAssociative,"opposite",mul(x,y),null);assertEquals(op,mul((FiniteAssociativeElement)run(m,m.finiteAssociative,"opposite",y,null),(FiniteAssociativeElement)run(m,m.finiteAssociative,"opposite",x,null)));}
        List<?> center=(List<?>)run(m,m.finiteAssociative,"center-basis",a.basis(0),null);assertEquals(1,center.size());assertEquals(a.basis(0),center.get(0));
    }
    @Test public void quotientChecksTheActualTwoSidedIdealAndRejectsNonassociativity(){
        FiniteAssociativeElement a=ContinuationNativeTestSupport.dual();FiniteAssociativeElement image=(FiniteAssociativeElement)run(m,m.finiteAssociative,"quotient",a.presentation().basis(0).add(a),matrix(new long[][]{{0},{1}}));assertEquals(1,image.dimension());assertEquals(v(1),image.coefficients());
        assertThrows(MathFailure.class,()->run(m,m.finiteAssociative,"quotient",FiniteAssociativeElement.matrixTwo().basis(0),matrix(new long[][]{{0},{1},{0},{0}})));
        Rational[] t=FiniteAssociativeElement.zeros(27);for(int i=0;i<3;i++){t[(i*3)*3+i]=q(1);t[(i*3+i)*3]=q(1);}t[(2*3+1)*3+1]=q(1);t[(0*3+2)*3+1]=q(1);
        assertThrows(MathFailure.class,()->run(m,m.finiteAssociative,"from-structure",new RationalTensor(new int[]{3,3,3},t),v(1,0,0)));
    }
    @Test public void universalNoncommutativeDifferentialAndProductHaveActualLeibnizSigns(){
        FiniteAssociativeElement.Presentation a=FiniteAssociativeElement.matrixTwo();
        for(int i=0;i<4;i++)for(int j=0;j<4;j++){
            UniversalDifferentialForm x=form(a.basis(i)),y=form(a.basis(j));assertEquals(d(product(x,y)),add(product(d(x),y),product(x,d(y))));
            UniversalDifferentialForm omega=product(x,d(y));UniversalDifferentialForm z=form(a.basis(3));assertEquals(d(product(omega,z)),add(product(d(omega),z),product(omega,d(z)).scale(q(-1))));
            assertTrue(d(d(x)).coefficients().equals(new RationalVector(FiniteAssociativeElement.zeros(d(d(x)).coefficients().dimension()))));
        }
        UniversalDifferentialForm e=form(a.basis(1)),f=form(a.basis(2));assertNotEquals(product(d(e),f),product(f,d(e))); // NC calculus, not commutative polynomial forms.
    }
    @Test public void genericNormalizedFormsAreAnExecutableHochschildMixedComplex(){
        FiniteAssociativeElement.Presentation a=FiniteAssociativeElement.matrixTwo();
        for(int degree=0;degree<=2;degree++){int size=4;for(int j=0;j<degree;j++)size*=3;for(int index=0;index<size;index++){
            Rational[] e=FiniteAssociativeElement.zeros(size);e[index]=q(1);UniversalDifferentialForm c=new UniversalDifferentialForm(a,degree,new RationalVector(e));
            UniversalDifferentialForm B=(UniversalDifferentialForm)run(m,m.universalForms,"connes",c,null);assertTrue(((UniversalDifferentialForm)run(m,m.universalForms,"connes",B,null)).coefficients().equals(new RationalVector(FiniteAssociativeElement.zeros(((UniversalDifferentialForm)run(m,m.universalForms,"connes",B,null)).coefficients().dimension()))));
            UniversalDifferentialForm bB=(UniversalDifferentialForm)run(m,m.universalForms,"hochschild-boundary",B,null);
            if(degree==0)assertEquals(c.scale(q(0)),bB);else{UniversalDifferentialForm b=(UniversalDifferentialForm)run(m,m.universalForms,"hochschild-boundary",c,null),Bb=(UniversalDifferentialForm)run(m,m.universalForms,"connes",b,null);assertEquals(c.scale(q(0)),add(bB,Bb));if(degree>=2)assertEquals(((UniversalDifferentialForm)run(m,m.universalForms,"hochschild-boundary",b,null)).coefficients(),new RationalVector(FiniteAssociativeElement.zeros(4)));}
        }}
    }
    @Test public void genericHochschildAndCyclicDimensionsComeFromActualRanks(){
        UniversalDifferentialForm dual=form(ContinuationNativeTestSupport.dual());for(int n=0;n<=3;n++){assertEquals(BigInteger.valueOf(n==0?2:1),run(m,m.universalForms,"hochschild-dimension",dual,BigInteger.valueOf(n)));assertEquals(BigInteger.valueOf((n&1)==0?2:0),run(m,m.universalForms,"cyclic-dimension",dual,BigInteger.valueOf(n)));}
        UniversalDifferentialForm matrix=form(FiniteAssociativeElement.matrixTwo().basis(0));for(int n=0;n<=2;n++){assertEquals(BigInteger.valueOf(n==0?1:0),run(m,m.universalForms,"hochschild-dimension",matrix,BigInteger.valueOf(n)));assertEquals(BigInteger.valueOf((n&1)==0?1:0),run(m,m.universalForms,"cyclic-dimension",matrix,BigInteger.valueOf(n)));}
    }
    @Test public void nonsemisimpleTaftRelationsCoproductAndAntipodeAreExact(){
        SweedlerHopfElement g=SweedlerHopfElement.basis(1),x=SweedlerHopfElement.basis(2),one=SweedlerHopfElement.basis(0),zero=one.scale(q(0));assertEquals(one,run(m,m.sweedler,"multiply",g,g));assertEquals(zero,run(m,m.sweedler,"multiply",x,x));assertEquals(((SweedlerHopfElement)run(m,m.sweedler,"multiply",x,g)).scale(q(-1)),run(m,m.sweedler,"multiply",g,x));
        assertEquals(true,run(m,m.sweedler,"verify-hopf",one,null));assertEquals(x.scale(q(-1)),run(m,m.sweedler,"antipode",run(m,m.sweedler,"antipode",x,null),null));
        RationalTensor delta=(RationalTensor)run(m,m.sweedler,"coproduct",x,null);assertEquals(q(1),delta.get(0,2));assertEquals(q(1),delta.get(2,1));assertEquals(q(0),run(m,m.sweedler,"counit",x,null));
    }
    private static RationalMatrix kron(RationalMatrix a,RationalMatrix b){Rational[][] c=new Rational[a.rows()*b.rows()][a.columns()*b.columns()];for(int i=0;i<a.rows();i++)for(int j=0;j<a.columns();j++)for(int k=0;k<b.rows();k++)for(int l=0;l<b.columns();l++)c[i*b.rows()+k][j*b.columns()+l]=a.get(i,j).multiply(b.get(k,l));return new RationalMatrix(c);}
    @Test public void universalRReallyProducesAnIntertwiningYangBaxterBraiding(){
        SweedlerHopfElement one=SweedlerHopfElement.basis(0);assertEquals(true,run(m,m.sweedler,"verify-quasitriangular",one,null));RationalMatrix c=(RationalMatrix)run(m,m.sweedler,"fundamental-braiding",one,null);assertEquals(RationalMatrix.identity(4),c.multiply(c));
        for(int i=0;i<4;i++){SweedlerHopfElement a=SweedlerHopfElement.basis(i);RationalMatrix action=(RationalMatrix)run(m,m.sweedler,"tensor-action",a,null);assertEquals(c.multiply(action),action.multiply(c));for(int j=0;j<4;j++){SweedlerHopfElement b=SweedlerHopfElement.basis(j);assertEquals(((RationalMatrix)run(m,m.sweedler,"tensor-action",a,null)).multiply((RationalMatrix)run(m,m.sweedler,"tensor-action",b,null)),run(m,m.sweedler,"tensor-action",run(m,m.sweedler,"multiply",a,b),null));}}
        RationalMatrix c12=kron(c,RationalMatrix.identity(2)),c23=kron(RationalMatrix.identity(2),c);assertEquals(c12.multiply(c23).multiply(c12),c23.multiply(c12).multiply(c23));
        PointedBraidedCategory superVec=new PointedBraidedCategory(ones(2,2,2),matrix(new long[][]{{1,1},{1,-1}}));assertEquals(run(m,m.braided,"braiding-matrix",superVec,null),c); // Same underlying braiding, NOT an equivalence of the nonsemisimple categories.
    }
    @Test public void gaussianQPolynomialsRemainDefinedAtRootsOfUnity(){
        assertEquals(q(15),run(m,m.sweedler,"q-integer",q(2),BigInteger.valueOf(4)));assertEquals(q(4),run(m,m.sweedler,"q-integer",q(1),BigInteger.valueOf(4)));assertEquals(q(0),run(m,m.sweedler,"q-factorial",q(-1),BigInteger.valueOf(3)));assertEquals(q(35),run(m,m.sweedler,"q-binomial",q(2),v(4,2)));assertEquals(q(2),run(m,m.sweedler,"q-binomial",q(-1),v(4,2)));assertThrows(MathFailure.class,()->run(m,m.sweedler,"q-integer",q(0),BigInteger.ONE));
    }
}
