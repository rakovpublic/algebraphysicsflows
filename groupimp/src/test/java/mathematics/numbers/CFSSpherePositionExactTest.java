package mathematics.numbers;

import java.io.*;
import java.math.BigInteger;
import java.util.*;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import org.junit.Test;
import static org.junit.Assert.*;

public class CFSSpherePositionExactTest {
 static Rational fraction(String s){String[] p=s.split("/");return new Rational(new BigInteger(p[0]),p.length==1?BigInteger.ONE:new BigInteger(p[1]));}
 static FiniteCausalFermionSystem optimum() throws Exception {
  List<Rational[]> rows=new ArrayList<>();try(BufferedReader reader=new BufferedReader(new InputStreamReader(CFSSpherePositionExactTest.class.getResourceAsStream("/mathematics/task072-optimal-support.tsv"),"UTF-8"))){String line;while((line=reader.readLine())!=null){String[] p=line.split("\t");Rational[] row=new Rational[5];for(int k=0;k<5;k++)row[k]=fraction(p[k]);rows.add(row);}}
  return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows.toArray(new Rational[0][])));
 }
 static RationalVector rotation(Rational t){return new RationalVector(Rational.ZERO,Rational.ZERO,Rational.of(2),t);}
 static Rational depth(RationalMatrix t,int i){Rational d=t.get(i,1).multiply(t.get(i,1)).negate();for(int k=2;k<5;k++)d=d.add(t.get(i,k).multiply(t.get(i,k)));return d;}
 @Test public void correctedWeightOptimumStillHasStrictRadiusPreservingPositionDescent() throws Exception {
  FiniteCausalFermionSystem a=optimum(),b=a.hermitianSphereRotate(rotation(Rational.of(1,1000000)));
  assertTrue(b.action().compareTo(a.action())<0);assertTrue(b.boundednessFunctional().compareTo(a.boundednessFunctional())<0);
  assertEquals(b.action().subtract(a.action()).multiply(Rational.of(2)),b.boundednessFunctional().subtract(a.boundednessFunctional()));
  assertEquals(a.traceConstraintValue(),b.traceConstraintValue());
  for(int i=0;i<a.size();i++){assertEquals(a.weight(i),b.weight(i));assertEquals(depth(a.pauliTable(),i),depth(b.pauliTable(),i));assertEquals(a.pauliTable().get(i,1),b.pauliTable().get(i,1));}
  RationalMatrix jets=a.hermitianSphereRotationJets();assertEquals(fraction("-376400929484045113646127261722069470017281871315588634273866319081/11761937972316059462728546468381456787786718767556544120000000000000"),jets.get(3,4));
 }
 @Test public void rationalRotationHasExactInverseAndZeroIdentity() throws Exception {
  FiniteCausalFermionSystem a=optimum();assertEquals(a.pauliTable(),a.hermitianSphereRotate(rotation(Rational.ZERO)).pauliTable());
  assertEquals(a.pauliTable(),a.hermitianSphereRotate(rotation(Rational.of(3,7))).hermitianSphereRotate(rotation(Rational.of(-3,7))).pauliTable());
 }
 @Test public void clippingBoundaryUsesRightDerivativeNotAnUnjustifiedSmoothGradient(){
  FiniteCausalFermionSystem a=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(new Rational[][]{{Rational.of(1,2),Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.of(1,2),Rational.ONE,Rational.ONE,Rational.ONE,Rational.ZERO}}));
  RationalMatrix j=a.hermitianSphereRotationJets();assertEquals(Rational.ZERO,j.get(0,4));assertEquals(Rational.of(4),j.get(1,4));assertEquals(Rational.of(8),j.get(1,5));
 }
 @Test public void nativeFlowsPreserveCarrierAndMatchIndependentResults() throws Exception {
  ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem a=optimum();RationalVector p=rotation(Rational.of(1,1000000));RationalMatrix expected=a.hermitianSphereRotate(p).pauliTable();
  assertEquals(expected,DAOModuleFlow.cfsSphereRotate(m,a,p).<FiniteCausalFermionSystem>collectAlgebraItems().get(0).getResult().pauliTable());
  assertEquals(expected,TwoTierFlow.cfsSphereRotate(m,a,p).<FiniteCausalFermionSystem>collectAlgebraItems().get(0).getResult().pauliTable());
  assertEquals(a.hermitianSphereRotationJets(),DAOModuleFlow.cfsSphereRotationJets(m,a).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(a.hermitianSphereRotationJets(),TwoTierFlow.cfsSphereRotationJets(m,a).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test(expected=mathematics.core.MathFailure.class)public void duplicateAxesRejected() throws Exception {optimum().hermitianSphereRotate(new RationalVector(Rational.ZERO,Rational.ONE,Rational.ONE,Rational.ZERO));}
 @Test(expected=mathematics.core.MathFailure.class)public void fractionalIndexRejected() throws Exception {optimum().hermitianSphereRotate(new RationalVector(Rational.of(1,2),Rational.ZERO,Rational.ONE,Rational.ZERO));}
}
