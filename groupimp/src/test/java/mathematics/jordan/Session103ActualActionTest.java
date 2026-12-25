package mathematics.jordan;
import algebra.concrete.ConcreteMathematics;
import mathematics.numbers.*;
import java.util.*;
import java.math.BigInteger;
import org.junit.Test;
import static org.junit.Assert.*;

/** Written before the S103 final gate; explicit action/variance/field controls. */
public class Session103ActualActionTest {
    private static TannakianCategoryObject.ActualAction action(String parent,RationalComplex[][] X){return TannakianCategoryObject.ActualAction.gaussian(parent,"same-actual-algebra","column basis",Collections.singletonList("x"),Collections.singletonList(X),X.length);}
    private static void rejects(Runnable r){try{r.run();fail("invalid action accepted");}catch(RuntimeException expected){assertNotNull(expected);}}
    @Test public void oldApiRemainsScopedSl5(){assertEquals(BigInteger.ONE,TannakianCategoryObject.basic(BigInteger.ONE).hom(TannakianCategoryObject.basic(BigInteger.ONE)));}
    @Test public void noSl5DefaultOnTrivialFiveDimensionalAction(){TannakianCategoryObject.ActualAction a=action("actual-zero",Qi.zero(5,5));assertEquals(25,a.hom(a).dimension);}
    @Test public void rectangularHomUsesCorrectVariance(){RationalComplex[][] X=Qi.zero(2,2);X[0][0]=Qi.ONE;X[1][1]=Qi.of(2,0);TannakianCategoryObject.ActualAction a=action("two",X),b=action("one",new RationalComplex[][]{{Qi.ONE}});TannakianCategoryObject.HomResult h=a.hom(b);assertTrue(h.valid());assertEquals(1,h.dimension);assertEquals(1,h.basis().get(0).length);assertEquals(2,h.basis().get(0)[0].length);assertEquals(Qi.ONE,h.basis().get(0)[0][0][0]);assertEquals(Qi.ZERO,h.basis().get(0)[0][1][0]);}
    @Test public void nonzeroDerivationCovarianceIsNotCentralization(){Session94Field K=new Session94Field(Collections.emptyList());RationalComplex[][] X=Qi.zero(2,2),A=Qi.zero(2,2);X[0][0]=Qi.ONE;X[1][1]=Qi.ONE.negate();A[0][1]=Qi.ONE;TannakianCategoryObject.ActualAction a=action("covariance",X);assertTrue(a.covariance(0,Collections.singletonList(K.lift(A)),Collections.singletonList(K.lift(Qi.scale(A,Qi.of(2,0))))));assertFalse(a.covariance(0,Collections.singletonList(K.lift(A)),Collections.singletonList(K.zeroM(2,2))));}
    @Test public void radicalsAreNotDropped(){Session94Field K=Session94Field.fromRadicands(Collections.singletonList(Rational.of(2)));RationalComplex[][][] X=K.zeroM(2,2);X[0][0]=K.sqrt(Rational.of(2));X[1][1]=K.neg(X[0][0]);TannakianCategoryObject.ActualAction a=new TannakianCategoryObject.ActualAction("radical-parent","radical-algebra","basis",Collections.singletonList(Rational.of(2)),Collections.singletonList("x"),Collections.singletonList(X),2);assertEquals(2,a.hom(a).dimension);}
    @Test public void missingRadicalMasksReject(){RationalComplex[][][] X=new Session94Field(Collections.emptyList()).lift(Qi.identity(2));rejects(()->new TannakianCategoryObject.ActualAction("p","a","b",Collections.singletonList(Rational.of(2)),Collections.singletonList("x"),Collections.singletonList(X),2));}
    @Test public void actualAlgebraAndGeneratorIdentitiesMustMatch(){TannakianCategoryObject.ActualAction a=action("p",Qi.identity(1)),b=TannakianCategoryObject.ActualAction.gaussian("q","different-algebra","b",Collections.singletonList("x"),Collections.singletonList(Qi.identity(1)),1);rejects(()->a.hom(b));}
    @Test public void dimensionAndBasisAreMandatory(){rejects(()->TannakianCategoryObject.ActualAction.gaussian("p","a","",Collections.singletonList("x"),Collections.singletonList(Qi.identity(1)),1));}
    @Test public void noAliasingOfInputOrOutput(){RationalComplex[][] X=Qi.zero(2,2);X[0][0]=Qi.ONE;X[1][1]=Qi.of(2,0);TannakianCategoryObject.ActualAction a=action("immutable",X);X[0][0]=Qi.ZERO;assertEquals(2,a.hom(a).dimension);List<RationalComplex[][][]> out=a.hom(a).basis();out.get(0)[0][0][0]=Qi.of(99,0);assertEquals(2,a.hom(a).dimension);}
    @Test public void dualAndPrimitiveLieTensorHaveExplicitActions(){TannakianCategoryObject.ActualAction a=action("one",new RationalComplex[][]{{Qi.ONE}});assertEquals(0,a.hom(a.dual()).dimension);assertEquals(1,a.tensor(a.dual()).hom(action("zero",Qi.zero(1,1))).dimension);}
    @Test public void registeredHomConsumesActualObjects(){ConcreteMathematics m=new ConcreteMathematics();TannakianCategoryObject.ActualAction a=action("registered",Qi.zero(2,2));Object h=m.flow(m.tannakianReconstruction.actualActions(),Collections.singletonList(a)).performCustomResultOperation("TannakianReconstruction(Q(i)).actual-action-hom",a).collectAlgebraItems().get(0).getResult();assertTrue(h instanceof TannakianCategoryObject.HomResult);assertEquals(4,((TannakianCategoryObject.HomResult)h).dimension);}
}
