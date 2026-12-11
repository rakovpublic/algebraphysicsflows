package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import static org.junit.Assert.*;

/** Literal Pauli dot-products, independent of the native pair-spectrum path. */
public class CFSCoercivityExactTest {
 static RationalMatrix table(long[][] x) {Rational[][] a=new Rational[x.length][5];for(int i=0;i<x.length;i++)for(int j=0;j<5;j++)a[i][j]=Rational.of(x[i][j]);return new RationalMatrix(a);}
 static void verify(FiniteCausalFermionSystem rho) {
  RationalMatrix t=rho.pauliTable(),cert=rho.hermitianCoercivityCertificate();Rational direct=Rational.ZERO,lower=Rational.ZERO,moment=Rational.ZERO;
  for(int i=0;i<t.rows();i++) {
   Rational norm=Rational.ZERO;for(int a=1;a<5;a++)norm=norm.add(t.get(i,a).pow(2));moment=moment.add(t.get(i,0).multiply(norm));
   for(int j=0;j<t.rows();j++) {
    Rational z=Rational.ZERO,di=t.get(i,1).pow(2).negate(),dj=t.get(j,1).pow(2).negate();
    for(int a=1;a<5;a++)z=z.add(t.get(i,a).multiply(t.get(j,a)));
    for(int a=2;a<5;a++){di=di.add(t.get(i,a).pow(2));dj=dj.add(t.get(j,a).pow(2));}
    Rational weight=t.get(i,0).multiply(t.get(j,0)).multiply(Rational.of(4)),zz=z.pow(2),dd=di.multiply(dj);
    direct=direct.add(weight.multiply(zz.compareTo(dd)>=0?zz:dd));lower=lower.add(weight.multiply(zz));
   }
  }
  assertEquals(direct,cert.get(0,3));assertEquals(lower,cert.get(0,4));assertEquals(moment,cert.get(0,2));assertEquals(direct.subtract(lower),cert.get(0,5));assertEquals(lower.subtract(moment.pow(2)),cert.get(0,6));assertTrue(cert.get(0,5).signum()>=0);assertTrue(cert.get(0,6).signum()>=0);
 }
 @Test public void fullIndefiniteComplexHermitianSupportHasExactCoercivity() {verify(FiniteCausalFermionSystem.fromPauliTable(table(new long[][]{{1,1,2,0,0},{2,-1,0,2,1},{1,0,1,-2,2}})));}
 @Test public void rankOneTraceConstrainedControlsSatisfyTheSameUnrestrictedEstimate() {
  verify(FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE));
  RationalMatrix t=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.of(3),Rational.of(2)).pauliTable();Rational[][] negative=new Rational[t.rows()][5];
  for(int r=0;r<t.rows();r++)for(int k=0;k<5;k++)negative[r][k]=k==0?t.get(r,k):t.get(r,k).negate();
  FiniteCausalFermionSystem rho=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(negative));assertEquals(Rational.of(-2),rho.traceConstraintValue());verify(rho);
 }
 @Test public void zeroOperatorMeasureIsAValidZeroCapControl(){FiniteCausalFermionSystem r=FiniteCausalFermionSystem.fromPauliTable(table(new long[][]{{2,0,0,0,0}}));verify(r);assertEquals(Rational.ZERO,r.hermitianCoercivityCertificate().get(0,3));}
 @Test public void weakDepthEqualityEscapeSequenceHasFixedBoundednessNotFixedWeakDepth() {
  for(int n=2;n<=9;n++) {
   Rational w=Rational.of(1,(long)n*n);RationalMatrix t=new RationalMatrix(new Rational[][]{{Rational.ONE.subtract(w),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},{w,Rational.ZERO,Rational.of(n),Rational.ZERO,Rational.ZERO}});
   FiniteCausalFermionSystem r=FiniteCausalFermionSystem.fromPauliTable(t);verify(r);assertEquals(Rational.of(4),r.boundednessFunctional());assertEquals(Rational.ZERO,r.action());assertEquals(Rational.ONE,r.hermitianCoercivityCertificate().get(0,2));
  }
 }
 @Test public void twoTypedFacadesDispatchTheExistingCFSCarrier() {
  ConcreteMathematics m=new ConcreteMathematics();FiniteCausalFermionSystem r=FiniteCausalFermionSystem.fromPauliTable(table(new long[][]{{1,0,1,2,0},{1,1,1,0,0}}));RationalMatrix expected=r.hermitianCoercivityCertificate();
  assertEquals(expected,DAOModuleFlow.cfsHermitianCoercivityCertificate(m,r).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(expected,TwoTierFlow.cfsHermitianCoercivityCertificate(m,r).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test public void kernelBoundHasCorrectQuarticSupportAndQuadraticWeightScaling() {
  FiniteCausalFermionSystem a=FiniteCausalFermionSystem.fromPauliTable(table(new long[][]{{1,0,1,2,0}})),b=FiniteCausalFermionSystem.fromPauliTable(table(new long[][]{{3,0,2,4,0}}));
  assertEquals(a.boundednessFunctional().multiply(Rational.of(144)),b.boundednessFunctional());assertEquals(a.hermitianCoercivityCertificate().get(0,2).multiply(Rational.of(12)),b.hermitianCoercivityCertificate().get(0,2));verify(b);
 }
}
