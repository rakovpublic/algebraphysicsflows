package mathematics.jordan;

import mathematics.numbers.*;
import org.junit.*;
import static org.junit.Assert.*;

/** Focused exact checks on original P7 source faces, not hand-written triangles. */
public class Session134EquippedConnectionCurvatureTest {
 @BeforeClass public static void initialize(){Session122ConnectionWilsonTest.init();}
 static Session122ConnectionWilson.Result connection(Session119SourceDomain.Result s,int twist){
  return Session122ConnectionWilsonTest.run(Session122ConnectionWilsonTest.owner.connectionInputs,
    Session122ConnectionWilsonTest.request(s,twist,0,Rational.ONE),
    "source-edge-wilson-s122-c1",Session122ConnectionWilson.Result.class);
 }
 static Session134EquippedConnectionCurvature.Result curvature(Session122ConnectionWilson.Result c){
  return Session122ConnectionWilsonTest.run(Session122ConnectionWilsonTest.owner.connectionCurvatureInputs,
    new Session134EquippedConnectionCurvature.Request(c),"source-edge-curvature-bianchi-s134",
    Session134EquippedConnectionCurvature.Result.class);
 }
 @Test public void actualFourCliqueHasNonzeroCurvatureAndNonabelianBianchi(){
  Session119SourceDomain.Result s=Session122ConnectionWilsonTest.source(0); // actual CX-LINE4
  Session122ConnectionWilson.Result c=connection(s,1);
  Session134EquippedConnectionCurvature.Result out=curvature(c);
  assertSame(c,out.parents.connection);
  assertEquals(4,out.triangleCount);
  assertEquals(1,out.tetrahedronCount);
  assertTrue(out.nontrivialPlaquetteCount>0);
  assertEquals(0,out.tetrahedra().get(0)[0]);
  var face=out.triangles().get(0);face[0]=999;
  assertNotEquals(999,out.triangles().get(0)[0]);
  var p=out.plaquette(0);p[0][0]=Qi.of(999,0);
  assertNotEquals(p[0][0],out.plaquette(0)[0][0]);
  assertSame(c,curvature(c).parents.connection);
  assertNotNull(Session107TypedGraph.NODES.get("source-edge-curvature-bianchi-s134"));
 }
 @Test public void faceHolonomyCovariesUnderActualNonunitaryAllEquipmentTransport(){
  Session119SourceDomain.Result s=Session122ConnectionWilsonTest.source(0);
  Session122ConnectionWilson.Result c=connection(s,1);
  RationalComplex[][][] frames=new RationalComplex[c.vertices][][];
  for(int v=0;v<c.vertices;v++){
   frames[v]=Qi.identity(c.coefficientDimension);
   frames[v][0][0]=Qi.of(v+2,0);
   frames[v][0][1]=Qi.ONE;
  }
  Session122ConnectionWilson.Result moved=Session122ConnectionWilsonTest.run(Session122ConnectionWilsonTest.owner.connectionTransports,
   new Session122ConnectionWilson.TransportRequest(c,frames),"source-edge-wilson-frame-s122-c1",
   Session122ConnectionWilson.Result.class);
  assertNotNull("registered S122 transport must retain its parent",moved.transportParent);
  var a=curvature(c);var b=curvature(moved);
  assertSame("curvature must retain the actual transported result",moved,b.parents.connection);
  assertEquals(a.triangleCount,b.triangleCount);
  assertEquals(a.tetrahedronCount,b.tetrahedronCount);
  boolean changed=false;
  for(int i=0;i<a.triangleCount;i++){
   int v=a.triangles().get(i)[0];
   RationalComplex[][] expected=Qi.mul(Session107Effective.inverse(frames[v]),Qi.mul(a.plaquette(i),frames[v]));
   assertTrue(Qi.equal(expected,b.plaquette(i)));
   if(!Qi.equal(a.plaquette(i),b.plaquette(i)))changed=true;
  }
  assertTrue("noncentral plaquette must test genuine covariance",changed);
  var request=new Session134EquippedConnectionCurvature.FrameRequest(a,b,frames);
  var stored=request.frame(0);stored[0][0]=Qi.ZERO;
  assertFalse("frame accessor must be defensive",Qi.equal(stored,request.frame(0)));
  frames[0][0][0]=Qi.ZERO;
  var compared=Session122ConnectionWilsonTest.run(Session122ConnectionWilsonTest.owner.connectionCurvatureFrameInputs,
    request,"source-curvature-frame-compare-s134",Session134EquippedConnectionCurvature.FrameComparison.class);
  assertSame(a,compared.parents.from);assertSame(b,compared.parents.to);
  assertTrue(compared.valid());assertTrue(compared.hasNonunitaryFrame);
  assertFalse(compared.nativeGaugeSelection);
  assertNotNull(Session107TypedGraph.NODES.get("source-curvature-frame-compare-s134"));
  var otherSource=Session122ConnectionWilsonTest.source(0); // same fixture data, different literal parent
  try{new Session134EquippedConnectionCurvature.FrameRequest(a,curvature(connection(otherSource,1)),
     new RationalComplex[][][]{request.frame(0),request.frame(1),request.frame(2),request.frame(3)});
      fail("same-looking but different source parent must reject");}
   catch(mathematics.core.MathFailure|IllegalArgumentException expected){}
  try{Session134EquippedConnectionCurvature.FrameComparison.construct(
     new Session134EquippedConnectionCurvature.FrameRequest(a,a,
      new RationalComplex[][][]{request.frame(0),request.frame(1),request.frame(2),request.frame(3)}));
      fail("untransported target must not pass provenance check");}
   catch(mathematics.core.MathFailure|IllegalArgumentException expected){}
 }
 @Test public void noncommutingActualGradedLinksSatisfyOrderedBianchi(){
  Session119SourceDomain.Result s=Session122ConnectionWilsonTest.source(0);
  int n=s.vertices,m=Session122ConnectionWilsonTest.edges(s).size(),q=4;
  RationalComplex[][][] real=new RationalComplex[n][][],metric=new RationalComplex[n][][],frames=new RationalComplex[n][][],grade=new RationalComplex[n][][];
  RationalComplex[][][] links=new RationalComplex[m][][],odd=new RationalComplex[m][][];
  Rational[] weights=new Rational[m];
  for(int v=0;v<n;v++){
   real[v]=metric[v]=frames[v]=Qi.identity(q);
   grade[v]=Session122OverlapSourceTest.grading(q);
  }
  for(int e=0;e<m;e++){
   links[e]=Qi.identity(q);odd[e]=Qi.zero(q,q);weights[e]=Rational.ONE;
   var edge=Session122ConnectionWilsonTest.edges(s).get(e);
   if(edge.source==0&&edge.target==1){
    links[e][0][0]=links[e][2][2]=Qi.ZERO;
    links[e][0][2]=Qi.ONE;links[e][2][0]=Qi.ONE.negate();
   }
   if(edge.source==0&&edge.target==2)links[e][0][0]=Qi.ONE.negate();
  }
  var input=new Session122ConnectionWilson.Request(s,q,1,Qi.ONE,real,metric,frames,grade,links,odd,weights,Rational.ZERO);
  Session122ConnectionWilson.Result connection=Session122ConnectionWilsonTest.run(Session122ConnectionWilsonTest.owner.connectionInputs,
   input,"source-edge-wilson-s122-c1",Session122ConnectionWilson.Result.class);
  var result=curvature(connection);
  assertEquals(1,result.tetrahedronCount);
  var a=Session134EquippedConnectionCurvature.triangle(connection,0,1,2);
  var b=Session134EquippedConnectionCurvature.triangle(connection,0,1,3);
  assertFalse("plaquettes on one original graph must really fail to commute",Qi.isZero(Qi.commutator(a,b)));
  Session134EquippedConnectionCurvature.NonflatBianchiDistinction distinction=Session122ConnectionWilsonTest.run(
    Session122ConnectionWilsonTest.owner.connectionCurvatures,result,
    "source-nonflat-bianchi-distinction-s134",Session134EquippedConnectionCurvature.NonflatBianchiDistinction.class);
  assertSame(result,distinction.parent);
  assertTrue(distinction.orderedBianchiHolds);
  assertFalse(distinction.flatLinkCocycle);
  assertFalse(distinction.nativeGaugeConnection);
  assertNotNull(Session107TypedGraph.NODES.get("source-nonflat-bianchi-distinction-s134"));
 }
 @Test public void flatAndDisconnectedActualSourceHaveNoFabricatedTetrahedron(){
  Session119SourceDomain.Result s=Session122ConnectionWilsonTest.source(0);
  var flat=curvature(connection(s,0));
  assertEquals(0,flat.nontrivialPlaquetteCount);
  try{Session134EquippedConnectionCurvature.NonflatBianchiDistinction.construct(flat);fail("flat connection is not nonflat witness");}
  catch(RuntimeException expected){}
  Session119SourceDomain.Result disconnected=Session122ConnectionWilsonTest.source(10);
  var out=curvature(connection(disconnected,0));
  assertEquals(0,out.tetrahedronCount);
  try{new Session134EquippedConnectionCurvature.Request(null);fail("null should reject");}
  catch(RuntimeException expected){}
 }
}
