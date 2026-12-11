package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Exact competitors, not global CFS minimizers. Full Hermitian support. */
public class CFSNonuniformExtensionExactTest {
 static final int[] D={1,1,1,2,3,-8,-1,2,-1,2,-1,-1,1,1,0,0,0,-2};
 static FiniteCausalFermionSystem base(){return FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.of(17,21),Rational.of(14,15));}
 static RationalVector direction(){Rational[] d=new Rational[18];for(int i=0;i<18;i++)d[i]=Rational.of(D[i]);return new RationalVector(d);}
 static FiniteCausalFermionSystem reweight(FiniteCausalFermionSystem f,Rational t){
  RationalMatrix a=f.pauliTable();Rational[][] v=new Rational[f.size()][5];
  for(int i=0;i<f.size();i++)for(int j=0;j<5;j++)v[i][j]=j==0?a.get(i,0).add(t.multiply(Rational.of(D[i]))):a.get(i,j);
  return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(v));
 }
 @Test public void oldEighteenPointWitnessIsNotEvenALocalWeightMinimumAtItsCap(){
  RationalMatrix j=base().hermitianWeightJet(direction());
  assertEquals(Rational.ZERO,j.get(0,1));assertEquals(Rational.ZERO,j.get(1,1));
  assertEquals(Rational.of(-33853,1764),j.get(0,2));
  assertEquals(Rational.of(-33853,882),j.get(1,2));
  assertEquals(Rational.ZERO,j.get(2,1));assertEquals(Rational.ZERO,j.get(3,1));
  for(Rational t:Arrays.asList(Rational.of(-1,1000),Rational.of(1,1000),Rational.of(1,720))) {
   FiniteCausalFermionSystem f=reweight(base(),t);
   assertEquals(Rational.ONE,f.traceConstraintValue());
   assertEquals(base().action().add(t.pow(2).multiply(j.get(0,2))),f.action());
   assertEquals(base().boundednessFunctional().add(t.pow(2).multiply(j.get(1,2))),f.boundednessFunctional());
   assertTrue(f.action().compareTo(base().action())<0);
   assertTrue(f.boundednessFunctional().compareTo(base().boundednessFunctional())<0);
  }
 }
 static FiniteCausalFermionSystem twentyPointWitness(){return twentyPointWitness(Rational.of(1851,2000));}
 static FiniteCausalFermionSystem twentyPointWitness(Rational eps){
  FiniteCausalFermionSystem shell=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,Rational.of(17,21));
  RationalMatrix p=shell.pauliTable();Rational[][] rows=new Rational[20][5];
  for(int i=0;i<12;i++)for(int j=0;j<5;j++)rows[i][j]=j==0?eps.divide(Rational.of(12)):p.get(i,j);
  int k=12;
  for(int x:new int[]{-1,1})for(int y:new int[]{-1,1})for(int z:new int[]{-1,1}) {
   rows[k++]=new Rational[]{Rational.ONE.subtract(eps).divide(Rational.of(8)),Rational.of(1,2),Rational.of(x,3),Rational.of(y,3),Rational.of(z,3)};
  }
  return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
 }
 @Test public void twentyPointUnequalRadiusNonCyclicCompetitorImprovesBothFunctionals(){
  FiniteCausalFermionSystem f=twentyPointWitness();
  assertEquals(20,f.size());assertEquals(Rational.ONE,f.traceConstraintValue());
  assertEquals(Rational.of(3468082669L,21168000000L),f.action());
  assertEquals(Rational.of(1897461978989L,1037232000000L),f.boundednessFunctional());
  assertTrue(f.action().compareTo(base().action())<0);
  assertTrue(f.boundednessFunctional().compareTo(base().boundednessFunctional())<0);
  assertTrue(f.everyTermIsNonNegative());
  assertEquals(Rational.ZERO,f.hermitianBoundednessCertificate().get(0,13));
  // Continued exact cap search: this also improves the older analytic upper bound.
  FiniteCausalFermionSystem g=twentyPointWitness(Rational.of(227,250));
  assertEquals(Rational.of(82671739,496125000),g.action());
  assertEquals(Rational.of(86849579693L,48620250000L),g.boundednessFunctional());
  assertTrue(g.action().compareTo(Rational.of(1,6))<0);
  assertTrue(g.boundednessFunctional().compareTo(Rational.of(9,5))<0);
  assertEquals(Rational.ONE,g.traceConstraintValue());
  // Exact orbit-average polynomial, not an empirical fit.
  Rational e=Rational.of(227,250);
  Rational closed=Rational.of(5,27).add(e.multiply(Rational.of(3697,31752))).subtract(e.pow(2).multiply(Rational.of(2393,15876)));
  assertEquals(closed,g.action());
 }
 @Test public void exactWeightJetRunsThroughNativeTypedFlow(){
  ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem f=base();
  algebraflow.imp.AlgebraFlow<FiniteCausalFermionSystem> flow=new algebraflow.imp.AlgebraFlow<>(
   new algebraflow.imp.ListAlgebraInput<>(m.ccdrFinitePaths.cfsMeasures,Collections.singletonList(f)),m,m.ccdrFinitePaths.cfsMeasures.getAlgebraName());
  RationalMatrix out=flow.<RationalMatrix,RationalVector>performAlgebraUnsafe("CCDRFinitePath.cfs-hermitian-weight-jet",direction()).<RationalMatrix>collectAlgebraItems().get(0).getResult();
  assertEquals(f.hermitianWeightJet(direction()),out);
 }
 @Test public void weightJetsAllowUnequalTracesAndRadii(){
  Rational[][] rows={{Rational.of(1,3),Rational.of(1,2),Rational.ONE,Rational.ZERO,Rational.ZERO},
   {Rational.of(2,3),Rational.of(1,3),Rational.ZERO,Rational.of(2,3),Rational.ZERO}};
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
  RationalVector d=new RationalVector(Rational.ONE,Rational.of(-1));
  RationalMatrix jet=f.hermitianWeightJet(d);
  assertEquals(Rational.of(1,3),jet.get(3,1));
  Rational t=Rational.of(1,12);rows[0][0]=rows[0][0].add(t);rows[1][0]=rows[1][0].subtract(t);
  FiniteCausalFermionSystem g=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
  assertEquals(jet.get(0,0).add(t.multiply(jet.get(0,1))).add(t.pow(2).multiply(jet.get(0,2))),g.action());
  assertEquals(jet.get(1,0).add(t.multiply(jet.get(1,1))).add(t.pow(2).multiply(jet.get(1,2))),g.boundednessFunctional());
 }
}
