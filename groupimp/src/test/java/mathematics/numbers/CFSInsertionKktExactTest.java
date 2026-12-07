package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import org.junit.Test;
import java.util.*;
import java.math.BigInteger;
import static org.junit.Assert.*;

/** Arbitrary-support diagnostics and exact strict competitors, not a global solver. */
public class CFSInsertionKktExactTest {
 static Rational big(String n,String d){return new Rational(new BigInteger(n),new BigInteger(d));}
 static FiniteCausalFermionSystem shellCube(Rational q,Rational r,Rational e){
  Rational[][] rows=new Rational[20][5];RationalMatrix shell=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,q).pauliTable();
  for(int i=0;i<12;i++)for(int j=0;j<5;j++)rows[i][j]=j==0?e.divide(Rational.of(12)):shell.get(i,j);
  int k=12;for(int x:new int[]{-1,1})for(int y:new int[]{-1,1})for(int z:new int[]{-1,1})
   rows[k++]=new Rational[]{Rational.ONE.subtract(e).divide(Rational.of(8)),Rational.of(1,2),r.multiply(Rational.of(x)),r.multiply(Rational.of(y)),r.multiply(Rational.of(z))};
  return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
 }
 @Test public void improvedRadiusWitnessLowersCertifiedTransitionBoundBelowSixteenNinths(){
  FiniteCausalFermionSystem f=shellCube(Rational.of(987,1220),Rational.of(47,120),Rational.of(17587,20000));
  assertEquals(Rational.ONE,f.traceConstraintValue());
  assertEquals(big("31900742291216622959351","191404905984000000000000"),f.action());
  assertEquals(big("85063660026123366327349","47851226496000000000000"),f.boundednessFunctional());
  assertTrue(f.action().compareTo(Rational.of(1,6))<0);assertTrue(f.boundednessFunctional().compareTo(Rational.of(16,9))<0);
  assertEquals(Rational.ZERO,f.hermitianBoundednessCertificate().get(0,13));
 }
 @Test public void nonCyclicTenPointWitnessImprovesCapBelowEightFifths(){
  Rational q=Rational.of(987,1220),r=Rational.of(47,120),e=Rational.of(39107,50000);
  int[] keep={0,2,3,4,5,6,8,9,11};Rational[][] rows=new Rational[10][5];
  RationalMatrix shell=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,q).pauliTable();
  for(int i=0;i<9;i++)for(int j=0;j<5;j++)rows[i][j]=j==0?e.divide(Rational.of(9)):shell.get(keep[i],j);
  rows[9]=new Rational[]{Rational.ONE.subtract(e),Rational.of(1,2),r,r.negate(),r};
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
  assertEquals(10,f.size());assertEquals(Rational.ONE,f.traceConstraintValue());
  assertEquals(big("12461204579692036903039","74767541400000000000000"),f.action());
  assertEquals(big("943569290057064134581411","598140331200000000000000"),f.boundednessFunctional());
  assertTrue(f.action().compareTo(Rational.of(1,6))<0);assertTrue(f.boundednessFunctional().compareTo(Rational.of(8,5))<0);
  assertTrue(f.everyTermIsNonNegative());assertEquals(Rational.ZERO,f.hermitianBoundednessCertificate().get(0,13));
 }
 @Test public void oldTwentyPointWitnessAlsoHasStrictNonuniformFixedDepthDescent(){
  FiniteCausalFermionSystem f=CFSNonuniformExtensionExactTest.twentyPointWitness(Rational.of(227,250));
  int[] ds={-1,-1,-1,2,-1,0,-1,2,-2,0,-1,4,2,2,1,1,2,1,0,-9};Rational[] d=new Rational[20];for(int i=0;i<20;i++)d[i]=Rational.of(ds[i]);
  RationalMatrix jet=f.hermitianWeightJet(new RationalVector(d));
  assertEquals(Rational.ZERO,jet.get(0,1));assertEquals(Rational.ZERO,jet.get(1,1));assertEquals(Rational.of(-119527,3969),jet.get(0,2));
  assertEquals(Rational.of(-239054,3969),jet.get(1,2));assertEquals(Rational.ZERO,jet.get(2,1));assertEquals(Rational.ZERO,jet.get(3,1));
  for(Rational t:Arrays.asList(Rational.of(1,1000),Rational.of(-1,1000),Rational.of(23,18000),Rational.of(-23,4000))){
   RationalMatrix p=f.pauliTable();Rational[][] rows=new Rational[20][5];
   for(int i=0;i<20;i++)for(int j=0;j<5;j++)rows[i][j]=j==0?p.get(i,0).add(t.multiply(d[i])):p.get(i,j);
   FiniteCausalFermionSystem g=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
   assertEquals(f.action().add(t.pow(2).multiply(jet.get(0,2))),g.action());assertTrue(g.action().compareTo(f.action())<0);
   assertEquals(f.boundednessFunctional().add(t.pow(2).multiply(jet.get(1,2))),g.boundednessFunctional());
  }
 }
 @Test public void insertionPotentialsMatchLiteralConvexInsertionPolynomial(){
  FiniteCausalFermionSystem f=CFSNonuniformExtensionExactTest.twentyPointWitness(Rational.of(227,250));
  RationalMatrix probes=new RationalMatrix(new Rational[][]{{Rational.of(1,2),Rational.of(2,3),Rational.of(1,3),Rational.ZERO}});
  RationalMatrix u=f.hermitianInsertionPotentials(probes);Rational t=Rational.of(1,100);
  RationalMatrix p=f.pauliTable();Rational[][] rows=new Rational[21][5];
  for(int i=0;i<20;i++)for(int j=0;j<5;j++)rows[i][j]=j==0?p.get(i,0).multiply(Rational.ONE.subtract(t)):p.get(i,j);
  rows[20]=new Rational[]{t,probes.get(0,0),probes.get(0,1),probes.get(0,2),probes.get(0,3)};
  FiniteCausalFermionSystem g=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
  Rational one=Rational.ONE.subtract(t);
  assertEquals(one.pow(2).multiply(f.action()).add(t.multiply(one).multiply(u.get(0,2))).add(t.pow(2).multiply(u.get(0,4))),g.action());
  assertEquals(one.pow(2).multiply(f.boundednessFunctional()).add(t.multiply(one).multiply(u.get(0,3))).add(t.pow(2).multiply(u.get(0,5))),g.boundednessFunctional());
  assertEquals(Rational.ONE,g.traceConstraintValue());
 }
 @Test public void supportKktIsCheckedButNeverMistakenForGlobalSufficiency(){
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE);
  RationalMatrix r=f.hermitianWeightKktResiduals(new RationalVector(Rational.ZERO,Rational.of(1,3),Rational.ZERO,Rational.ONE));
  for(int i=0;i<6;i++){assertEquals(Rational.ZERO,r.get(i,1));assertEquals(Rational.ZERO,r.get(i,2));assertEquals(Rational.of(2,3),r.get(i,3));assertEquals(Rational.ZERO,r.get(i,4));}
  // This multiplier passes finite support but fails the off-support condition at x=0.
  RationalMatrix u=f.hermitianInsertionPotentials(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}}));
  assertEquals(Rational.ZERO,u.get(0,2));assertTrue(u.get(0,2).subtract(Rational.of(1,3)).signum()<0);
 }
 @Test public void kktAndInsertionDispatchThroughExistingNativeFlow(){
  ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem f=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE);
  RationalVector params=new RationalVector(Rational.ZERO,Rational.of(1,3),Rational.ZERO,Rational.ONE);
  RationalMatrix p=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
  AlgebraFlow<FiniteCausalFermionSystem> flow=new AlgebraFlow<>(new ListAlgebraInput<>(m.ccdrFinitePaths.cfsMeasures,Collections.singletonList(f)),m,m.ccdrFinitePaths.cfsMeasures.getAlgebraName());
  assertEquals(f.hermitianWeightKktResiduals(params),flow.<RationalMatrix,RationalVector>performAlgebraUnsafe("CCDRFinitePath.cfs-hermitian-weight-kkt",params).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  AlgebraFlow<FiniteCausalFermionSystem> second=new AlgebraFlow<>(new ListAlgebraInput<>(m.ccdrFinitePaths.cfsMeasures,Collections.singletonList(f)),m,m.ccdrFinitePaths.cfsMeasures.getAlgebraName());
  assertEquals(f.hermitianInsertionPotentials(p),second.performLeftProjectionOperation("CCDRFinitePath.cfs-hermitian-insertion-potentials",p).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test(expected=mathematics.core.MathFailure.class) public void negativeBoundMultiplierFails(){
  FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE).hermitianWeightKktResiduals(new RationalVector(Rational.of(-1),Rational.ZERO,Rational.ZERO,Rational.ONE));
 }
 @Test(expected=IllegalArgumentException.class) public void inadmissibleProbeFails(){
  FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE).hermitianInsertionPotentials(new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO}}));
 }
}
