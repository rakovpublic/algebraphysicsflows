package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import org.junit.Test;
import static org.junit.Assert.*;

public class TransportedOctonionEndpointsExactTest {
 static RationalVector signs(int a,int b){return new RationalVector(Rational.of(a),Rational.of(b));}
 static RationalMatrix rotation(int axes){
  Rational[][] u=new Rational[32][32];for(int i=0;i<32;i++)for(int j=0;j<32;j++)u[i][j]=i==j?Rational.ONE:Rational.ZERO;
  for(int a=0;a<axes;a++)for(int p=0;p<2;p++){int i=2*a+p,j=16+i;u[i][i]=u[j][j]=Rational.of(3,5);u[i][j]=Rational.of(-4,5);u[j][i]=Rational.of(4,5);}
  return new RationalMatrix(u);
 }
 static void verify(RationalVector signs,RationalMatrix u,RationalMatrix p){
  RationalMatrix i=RationalMatrix.identity(32),g=OctonionSpinorModule.gradedDoubleGrading(true),j=OctonionSpinorModule.gradedDoubleComplexStructure();
  assertEquals(p,p.transpose());assertEquals(p,p.multiply(p));assertTrue(i.subtract(g.scale(signs.get(0))).multiply(p).isZero());
  assertTrue(i.subtract(g.scale(signs.get(1))).multiply(u).multiply(p).isZero());assertEquals(j.multiply(p),p.multiply(j));
 }
 @Test public void identityTransportReproducesAllFourOldEndpointIntersections(){
  RationalMatrix u=RationalMatrix.identity(32);for(int a:new int[]{-1,1})for(int b:new int[]{-1,1}){
   RationalVector s=signs(a,b);RationalMatrix p=OctonionSpinorModule.transportedEndpointProjector(s,u);assertEquals(OctonionSpinorModule.orbifoldConstantModeProjector(s),p);verify(s,u,p);
  }
 }
 @Test public void genericGradeMixingCanRemoveAllMatchedModes(){RationalMatrix u=rotation(8),p=OctonionSpinorModule.transportedEndpointProjector(signs(1,1),u);assertEquals(0,p.rank());verify(signs(1,1),u,p);}
 @Test public void partialMixingHasExactEvenRealRankForEverySubsetSize(){
  for(int k=0;k<=8;k++){RationalMatrix u=rotation(k),p=OctonionSpinorModule.transportedEndpointProjector(signs(1,1),u);assertEquals(16-2*k,p.rank());verify(signs(1,1),u,p);}
 }
 @Test public void gradeReversingTransportRestoresOppositeSignModes(){
  Rational[][] entries=new Rational[32][32];for(int i=0;i<32;i++)for(int j=0;j<32;j++)entries[i][j]=i==j?Rational.of(i<16?1:-1):Rational.ZERO;
  RationalMatrix u=new RationalMatrix(entries);for(int a:new int[]{-1,1})for(int b:new int[]{-1,1}){
   RationalVector s=signs(a,b);RationalMatrix p=OctonionSpinorModule.transportedEndpointProjector(s,u);assertEquals(a!=b?16:0,p.rank());verify(s,u,p);
  }
 }
 @Test public void typedFacadeExecutesTheRegisteredSecondResultOperation(){ConcreteMathematics m=new ConcreteMathematics();RationalMatrix u=rotation(3);assertEquals(10,DAOModuleFlow.transportedEndpoints(m,signs(1,1),u).<RationalMatrix>collectAlgebraItems().get(0).getResult().rank());}
 @Test(expected=mathematics.core.MathFailure.class) public void nonunitaryTransportFails(){OctonionSpinorModule.transportedEndpointProjector(signs(1,1),RationalMatrix.identity(32).scale(Rational.of(2)));}
 @Test(expected=mathematics.core.MathFailure.class) public void anticomplexTransportFails(){
  Rational[][] entries=new Rational[32][32];for(int i=0;i<32;i++)for(int j=0;j<32;j++)entries[i][j]=i==j?Rational.of(i%2==0?1:-1):Rational.ZERO;
  OctonionSpinorModule.transportedEndpointProjector(signs(1,1),new RationalMatrix(entries));
 }
}
