package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static org.junit.Assert.*;

public class Session124ComparatorMixtureTest {
 @Test public void exactW90SwitchAndFailureOfCommutationForEveryInteriorParameter(){
  Session123SourceProjectorOperatorsTest.init();
  Session124ComparatorMixture.Result r=Session123SourceProjectorOperatorsTest.run(
   Session123SourceProjectorOperatorsTest.owner.comparatorMixtureInputs,
   new Session124ComparatorMixture.Request(Session90Update.W90),"comparator-mixture-s124-c6",Session124ComparatorMixture.Result.class);
  assertEquals(0,r.firstAxis);assertArrayEquals(new int[]{1,2},r.retainedAxes());
  assertArrayEquals(new Rational[]{q(31,20),q(31,30),q(-221417,63948)},r.varianceDifferenceCoefficients());
  assertArrayEquals(new Rational[]{q(32,15),q(1008,365),q(14,73)},r.orderMeanDifferenceCoefficients());
  assertTrue(r.varianceGap(q(83,100)).signum()>0);assertTrue(r.varianceGap(q(17,20)).signum()<0);
  assertTrue(r.everyInteriorMixtureFailsFixedAxisCommutation());
  for(int i=0;i<3;i++){
   assertEquals(Rational.ZERO,r.orderMeanGap(i,Rational.ZERO));
   assertEquals(Rational.ZERO,r.orderMeanGap(i,Rational.ONE));
   assertTrue(r.orderMeanGap(i,q(1,2)).signum()>0);
  }
  Session113GraphAssertions.assertRequiredGraph();
 }
 private static Rational q(long a,long b){return Rational.of(a,b);}
}
