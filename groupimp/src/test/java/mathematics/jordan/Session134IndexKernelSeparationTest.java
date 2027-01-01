package mathematics.jordan;

import mathematics.numbers.*;
import org.junit.*;
import static org.junit.Assert.*;

/** Exact same-source zero-versus-empty complete kernels of equal index. */
public class Session134IndexKernelSeparationTest {
 @BeforeClass public static void initialize(){Session122OverlapSourceTest.init();}
 static Session122OverlapSource.Result certified(RationalComplex[][] gamma,int hSign){
  var h=Qi.scale(gamma,Rational.of(2*hSign));
  return Session122OverlapSourceTest.run(Session122OverlapSourceTest.owner.overlapInputs,
   Session122OverlapSourceTest.request(gamma,h,Session122OverlapSourceTest.certificate()),
   "certified-source-overlap-s122",Session122OverlapSource.Result.class);
 }
 @Test public void identicalSourceAndTracelessGradingEqualIndexDifferentKernels(){
  int n=Session122OverlapSourceTest.source.vertices*2;
  RationalComplex[][] gamma=Session122OverlapSourceTest.grading(n);
  var all=certified(gamma,-1);var empty=certified(gamma,+1);
  assertEquals(Rational.ZERO,all.index);
  assertEquals(all.index,empty.index);
  assertEquals(n,all.zeroModes);
  assertEquals(0,empty.zeroModes);
  var req=new Session134IndexKernelSeparation.Request(all,empty);
  var result=Session122OverlapSourceTest.run(Session122OverlapSourceTest.owner.indexKernelComparisonInputs,
    req,"overlap-index-kernel-separation-s134",Session134IndexKernelSeparation.Result.class);
  assertSame(all,result.parents.first);
  assertSame(empty,result.parents.second);
  assertEquals(n/2,result.firstPositive);
  assertEquals(n/2,result.firstNegative);
  assertEquals(0,result.secondPositive);
  assertEquals(0,result.secondNegative);
  assertFalse(result.completeKernelDeterminedByIndex);
  assertFalse(result.physicalMultipletDerived);
  assertTrue(Qi.isZero(all.operator()));
  assertEquals(n,Qi.rank(empty.operator()));
  assertNotNull(Session107TypedGraph.NODES.get("overlap-index-kernel-separation-s134"));
  try{new Session134IndexKernelSeparation.Request(all,all);fail("equal kernels must reject");}
  catch(RuntimeException expected){}
 }
}
