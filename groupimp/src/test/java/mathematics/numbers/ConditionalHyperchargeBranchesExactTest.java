package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Derived polynomial constraints on assumed reps, never a matter derivation. */
public class ConditionalHyperchargeBranchesExactTest {
 @Test public void cubicFactorizationHoldsOnIndependentRationalParameterGrid(){
  for(int qi=-2;qi<=2;qi++)for(int ni=-2;ni<=2;ni++)for(int si=-2;si<=2;si++){
   Rational q=Rational.of(qi,3),n=Rational.of(ni,5),s=Rational.of(si,7);
   RationalVector charges=StandardModelGaugeModule.conditionalLinearAnomalyCharges(new RationalVector(q,n,s));
   RationalMatrix a=StandardModelGaugeModule.conditionalGenerationAnomalies(charges);
   for(int c:new int[]{0,1,2,3,5})assertEquals(Rational.ZERO,a.get(0,c));
   Rational fact=Rational.of(18).multiply(q).multiply(q.multiply(Rational.of(3)).subtract(n).pow(2).subtract(s.pow(2)));
   assertEquals(fact,a.get(0,4));
  }
 }
 @Test public void bothGenericBranchesAndExceptionalQZeroCancelAllAnomalies(){
  for(Rational q:Arrays.asList(Rational.ZERO,Rational.of(1,6),Rational.of(2,7)))for(Rational n:Arrays.asList(Rational.ZERO,Rational.ONE,Rational.of(-3,2)))for(int sign:new int[]{-1,1}){
   Rational s=q.signum()==0?Rational.of(5,11):q.multiply(Rational.of(3)).subtract(n).multiply(Rational.of(sign));
   assertTrue(StandardModelGaugeModule.conditionalGenerationAnomalies(StandardModelGaugeModule.conditionalLinearAnomalyCharges(new RationalVector(q,n,s))).isZero());
  }
 }
 @Test public void anomalyCancellationDoesNotSelectNeutralNeutrinoOrHypercharge(){
  Rational q=Rational.of(1,6);RationalVector a=StandardModelGaugeModule.conditionalLinearAnomalyCharges(new RationalVector(q,Rational.ZERO,Rational.of(1,2)));
  RationalVector b=StandardModelGaugeModule.conditionalLinearAnomalyCharges(new RationalVector(q,Rational.ONE,Rational.of(-1,2)));
  assertNotEquals(a,b);assertEquals(Rational.ZERO,a.get(5));assertEquals(Rational.ONE,b.get(5));
  assertTrue(StandardModelGaugeModule.conditionalGenerationAnomalies(a).isZero());assertTrue(StandardModelGaugeModule.conditionalGenerationAnomalies(b).isZero());
 }
 @Test public void anomalousChargeAssignmentIsNotSilentlyAccepted(){
  RationalMatrix a=StandardModelGaugeModule.conditionalGenerationAnomalies(new RationalVector(Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO));
  assertEquals(Rational.of(2),a.get(0,1));assertEquals(Rational.of(3),a.get(0,2));assertEquals(Rational.of(6),a.get(0,3));assertEquals(Rational.of(6),a.get(0,4));
 }
 @Test public void generalizedAnomalyOperationsUseExistingNativeVectorFlow(){
  ConcreteMathematics m=new ConcreteMathematics();RationalVector p=new RationalVector(Rational.of(1,6),Rational.ZERO,Rational.of(1,2));
  RationalMatrix a=m.flow(m.finiteVectors,Collections.singletonList(p))
   .performOneOperandOperation("CCDRFinitePath.conditional-linear-anomaly-charges")
   .<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.conditional-generation-anomalies")
   .<RationalMatrix>collectAlgebraItems().get(0).getResult();
  assertTrue(a.isZero());
 }
 @Test(expected=mathematics.core.MathFailure.class) public void incompleteChargesFail(){
  StandardModelGaugeModule.conditionalGenerationAnomalies(new RationalVector(Rational.ONE));
 }
}
