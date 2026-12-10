package mathematics;
import algebra.concrete.*;
import algebraflow.IAlgebraFlow;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.io.*;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationIntegrityExactTest {
    @Test public void everyNewRegistrationExecutesThroughTheExistingNativeFlow(){ConcreteMathematics m=new ConcreteMathematics();int count=0,builders=0;for(ConcreteAlgebra<?> a:m.algebras())if(ContinuationNativeTestSupport.owns(a)){ContinuationNativeTestSupport.exerciseBuilder(m,a);count+=a.operations().size();builders++;}assertEquals(11,builders);assertTrue(count>=130);}
    @Test public void quantumNcPipelinesAndGaugeFlowsSerializeWithoutChangingTheirExecutionModel()throws Exception{
        ConcreteMathematics m=new ConcreteMathematics();List<String> values=m.flow(m.sweedler,Collections.singletonList(SweedlerHopfElement.basis(2))).performAlgebraTransfer("associative-element").performAlgebraTransfer("UniversalOmega(Q).from-element").performOneOperandOperation("differential").performOneOperandOperation("connes").performAlgebraTransfer("coordinates").collect();assertEquals(Collections.singletonList(new RationalVector(FiniteAssociativeElement.zeros(36)).toString()),values);
        IAlgebraFlow<?> original=m.flow(m.canonicalBRST,Collections.singletonList(CanonicalBRSTState.affineLine())).performOneOperandOperation("charge").performOneOperandOperation("differential").performAlgebraTransfer("coordinates");ByteArrayOutputStream bytes=new ByteArrayOutputStream();try(ObjectOutputStream o=new ObjectOutputStream(bytes)){o.writeObject(original);}IAlgebraFlow<?> copy;try(ObjectInputStream in=new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))){copy=(IAlgebraFlow<?>)in.readObject();}assertEquals(original.collect(),copy.collect());assertEquals(copy.collect(),copy.collect());
    }
    @Test public void differentMathematicalFramesAndBoundsAreRejectedRatherThanSilentlyCoerced(){
        ConcreteMathematics m=new ConcreteMathematics();FiniteAssociativeElement a=ContinuationNativeTestSupport.dual();assertThrows(MathFailure.class,()->run(m,m.finiteAssociative,"multiply",a,FiniteAssociativeElement.truncatedPolynomial(3).basis(1)));
        UniversalDifferentialForm top=new UniversalDifferentialForm(a.presentation(),4,v(0,0));assertEquals(MathFailure.Kind.IMPLEMENTATION_FAILURE,assertThrows(MathFailure.class,()->run(m,m.universalForms,"differential",top,null)).kind());
        assertThrows(MathFailure.class,()->run(m,m.splitSpinors,"clifford-action",SplitSpinorState.vacuum(1),RationalClifford.basis(v(1,1),1)));
        assertThrows(MathFailure.class,()->run(m,m.canonicalBRST,"add",CanonicalBRSTState.translation(),CanonicalBRSTState.affineLine()));
        assertThrows(MathFailure.class,()->run(m,m.finiteKTheory,"Kasparov-product",ContinuationNativeTestSupport.map().kkClass(),new FiniteKKClass(new int[]{2},new int[]{1},new BigInteger[][]{{BigInteger.ONE}})));
        assertThrows(MathFailure.class,()->run(m,m.sweedler,"q-integer",q(2),BigInteger.ONE.shiftLeft(100)));
    }
}
