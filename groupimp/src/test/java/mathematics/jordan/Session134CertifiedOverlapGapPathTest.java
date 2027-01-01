package mathematics.jordan;

import mathematics.numbers.*;
import org.junit.*;
import static org.junit.Assert.*;

/** Supplies a genuinely nonconstant finite source-parented parameter segment. */
public class Session134CertifiedOverlapGapPathTest {
 @BeforeClass public static void init(){Session122OverlapSourceTest.init();}
 static Session122OverlapSource.Result certified(RationalComplex[][] gamma,RationalComplex[][] h){
  return Session122OverlapSourceTest.run(Session122OverlapSourceTest.owner.overlapInputs,
   Session122OverlapSourceTest.request(gamma,h,Session122OverlapSourceTest.certificate()),
   "certified-source-overlap-s122",Session122OverlapSource.Result.class);
 }
 @Test public void nonconstantOffdiagonalPathHasUniformGapAndSameIndex(){
  int n=2*Session122OverlapSourceTest.source.vertices;
  var g=Session122OverlapSourceTest.grading(n);
  var h0=Qi.scale(g,Rational.of(2));
  var u=Qi.identity(n);
  u[0][0]=u[1][1]=Qi.of(Rational.of(99,101));
  u[0][1]=Qi.of(Rational.of(20,101));
  u[1][0]=Qi.of(Rational.of(-20,101));
  assertTrue(Qi.equal(Qi.mul(Qi.transpose(u),u),Qi.identity(n)));
  var h1=Qi.mul(u,Qi.mul(h0,Qi.transpose(u)));
  assertNotEquals(Qi.ZERO,h1[0][1]);
  var first=certified(g,h0);var second=certified(g,h1);
  assertSame(first.parents.wilson.source,second.parents.wilson.source);
  assertEquals(first.index,second.index);
  var request=new Session134CertifiedOverlapGapPath.Request(first,second);
  Session134CertifiedOverlapGapPath.Result result=Session122OverlapSourceTest.run(
   Session122OverlapSourceTest.owner.certifiedGapPathInputs,request,
   "certified-overlap-small-gap-path-s134",Session134CertifiedOverlapGapPath.Result.class);
  assertSame(first,result.parents.first);
  assertSame(second,result.parents.second);
  assertTrue(result.neumannUpperBound.compareTo(Rational.ZERO)>0);
  assertTrue(result.neumannUpperBound.compareTo(Rational.ONE)<0);
  assertTrue(result.wholeSegmentGapLowerBound.signum()>0);
  assertTrue(result.segmentIsInvertible);
  assertTrue(result.indexInvariantAlongSegment);
  assertFalse(result.nativePhysicalPath);
  assertNotNull(Session107TypedGraph.NODES.get("certified-overlap-small-gap-path-s134"));
  var reversed=certified(g,Qi.scale(g,Rational.of(-2)));
  try{Session134CertifiedOverlapGapPath.construct(new Session134CertifiedOverlapGapPath.Request(first,reversed));
   fail("index equality alone must not license a gap bound");}catch(RuntimeException expected){}
  try{new Session134CertifiedOverlapGapPath.Request(first,first);fail("constant path must reject");}
  catch(RuntimeException expected){}
 }
}
