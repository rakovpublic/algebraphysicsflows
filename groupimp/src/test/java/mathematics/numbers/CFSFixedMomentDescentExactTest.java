package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class CFSFixedMomentDescentExactTest {
 static FiniteCausalFermionSystem tenPoint(){
  Rational q=Rational.of(987,1220),r=Rational.of(47,120),e=Rational.of(39107,50000);int[] keep={0,2,3,4,5,6,8,9,11};Rational[][] rows=new Rational[10][5];
  RationalMatrix shell=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,q).pauliTable();
  for(int i=0;i<9;i++)for(int j=0;j<5;j++)rows[i][j]=j==0?e.divide(Rational.of(9)):shell.get(keep[i],j);
  rows[9]=new Rational[]{Rational.ONE.subtract(e),Rational.of(1,2),r,r.negate(),r};return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));
 }
 static FiniteCausalFermionSystem move(FiniteCausalFermionSystem f,RationalVector d,Rational t){RationalMatrix p=f.pauliTable();Rational[][] rows=new Rational[f.size()][5];for(int i=0;i<f.size();i++)for(int j=0;j<5;j++)rows[i][j]=j==0?p.get(i,j).add(t.multiply(d.get(i))):p.get(i,j);return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(rows));}
 @Test public void reportedTenPointWitnessIsNotAConstrainedWeightMinimum(){
  FiniteCausalFermionSystem f=tenPoint();RationalVector d=f.hermitianFixedMomentWeightDescent();RationalMatrix c=f.hermitianFixedMomentDescentCertificate();
  assertTrue(c.get(0,0).signum()>0);assertEquals(c.get(0,0).negate(),c.get(0,1));assertEquals(c.get(0,1).multiply(Rational.of(2)),c.get(0,3));assertTrue(c.get(0,5).signum()>0);assertEquals(Rational.of(2),c.get(0,8));
  FiniteCausalFermionSystem g=move(f,d,c.get(0,5));assertEquals(f.hermitianBoundednessCertificate().get(0,0),g.hermitianBoundednessCertificate().get(0,0));assertEquals(f.traceConstraintValue(),g.traceConstraintValue());
  assertEquals(c.get(0,6),g.action());assertEquals(c.get(0,7),g.boundednessFunctional());assertTrue(g.action().compareTo(f.action())<0);assertTrue(g.boundednessFunctional().compareTo(f.boundednessFunctional())<0);
 }
 @Test public void aSimpleTwoWeightTransferIsAnIndependentExactDescentWitness(){
  FiniteCausalFermionSystem f=tenPoint();Rational[] entries=new Rational[10];java.util.Arrays.fill(entries,Rational.ZERO);entries[0]=Rational.ONE;entries[2]=Rational.of(-1);RationalVector d=new RationalVector(entries);RationalMatrix jet=f.hermitianWeightJet(d);
  assertEquals(Rational.of(-3166591469L,44652000000000L),jet.get(0,1));assertEquals(Rational.of(1346269,372100),jet.get(0,2));
  for(Rational t:new Rational[]{Rational.of(1,1000000),Rational.of(1,10000000)}){FiniteCausalFermionSystem g=move(f,d,t);assertTrue(g.action().compareTo(f.action())<0);assertTrue(g.boundednessFunctional().compareTo(f.boundednessFunctional())<0);}
 }
 @Test public void rankOneMinimumHasNoSpuriousFixedMomentDescent(){FiniteCausalFermionSystem f=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE);RationalVector d=f.hermitianFixedMomentWeightDescent();assertEquals(Rational.ZERO,d.dot(d));assertEquals(Rational.ZERO,f.hermitianFixedMomentDescentCertificate().get(0,0));}
 @Test public void bothCfsAlgebraFacadesPreserveTheSameBaseMeasureIdentity(){ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem f=tenPoint();RationalMatrix c=f.hermitianFixedMomentDescentCertificate();assertEquals(c,DAOModuleFlow.cfsFixedMomentDescent(m,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(c,TwoTierFlow.cfsFixedMomentDescent(m,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());}
 @Test public void projectedDirectionPreservesUnequalTraceAndDepthConstraints(){
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(new Rational[][]{
   {Rational.of(1,4),Rational.of(1,2),Rational.ONE,Rational.ZERO,Rational.ZERO},
   {Rational.of(1,4),Rational.of(1,3),Rational.ZERO,Rational.ONE,Rational.ZERO},
   {Rational.of(1,4),Rational.of(1,4),Rational.ZERO,Rational.ZERO,Rational.ONE},
   {Rational.of(1,4),Rational.of(1,5),Rational.of(-1),Rational.ZERO,Rational.ZERO}}));
  RationalMatrix c=f.hermitianFixedMomentDescentCertificate();assertEquals(Rational.of(3),c.get(0,8));RationalMatrix jet=f.hermitianWeightJet(f.hermitianFixedMomentWeightDescent());assertEquals(Rational.ZERO,jet.get(2,1));assertEquals(Rational.ZERO,jet.get(3,1));
 }
}
