package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Independent matrix-unit equation checks, not projection self-comparisons. */
public class RegularBimoduleFirstOrderExactTest {
 static RationalMatrix zero(int n){return RationalMatrix.identity(n).scale(Rational.ZERO);}
 static RationalMatrix unit(int n,int r,int c){Rational[][] a=new Rational[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)a[i][j]=i==r&&j==c?Rational.ONE:Rational.ZERO;return new RationalMatrix(a);}
 static RationalMatrix action(int n,RationalMatrix a,boolean left){
  Rational[][] out=new Rational[n*n][n*n];
  for(int r=0;r<n;r++)for(int c=0;c<n;c++)for(int k=0;k<n;k++)for(int l=0;l<n;l++)out[r*n+c][k*n+l]=left?(c==l?a.get(r,k):Rational.ZERO):(r==k?a.get(l,c):Rational.ZERO);
  return new RationalMatrix(out);
 }
 static RationalMatrix bracket(RationalMatrix a,RationalMatrix b){return a.multiply(b).subtract(b.multiply(a));}
 static boolean firstOrder(int n,RationalMatrix d){
  for(int a=0;a<n*n;a++)for(int b=0;b<n*n;b++)if(!bracket(bracket(d,action(n,unit(n,a/n,a%n),true)),action(n,unit(n,b/n,b%n),false)).isZero())return false;
  return true;
 }
 @Test public void everySuperoperatorMatrixUnitProjectsToAnActualFirstOrderOperator(){
  for(int n=1;n<=3;n++)for(int r=0;r<n*n;r++)for(int c=0;c<n*n;c++)assertTrue(firstOrder(n,FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(unit(n*n,r,c))));
 }
 @Test public void exactDimensionAndOrthogonalProjectionAreIndependentlyChecked(){
  for(int n=1;n<=3;n++){
   int size=n*n;RationalHomogeneousSystem span=new RationalHomogeneousSystem(size*size);
   for(int r=0;r<size;r++)for(int c=0;c<size;c++){
    RationalMatrix e=unit(size,r,c),p=FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(e),z=e.subtract(p);
    Rational[] flat=new Rational[size*size];for(int i=0;i<size;i++)for(int j=0;j<size;j++)flat[i*size+j]=p.get(i,j);span.add(flat);
    assertEquals(p,FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(p));
    for(int a=0;a<n*n;a++)for(boolean left:new boolean[]{false,true}){
     RationalMatrix b=action(n,unit(n,a/n,a%n),left);Rational dot=Rational.ZERO;
     for(int i=0;i<size;i++)for(int j=0;j<size;j++)dot=dot.add(z.get(i,j).multiply(b.get(i,j)));
     assertEquals(Rational.ZERO,dot);
    }
   }
   assertEquals(2*n*n-1,span.rank());
  }
 }
 @Test public void leftPlusRightActionIsFixedAndItsCanonicalLeftFactorIsTraceless(){
  RationalMatrix a=new RationalMatrix(new Rational[][]{{Rational.of(2),Rational.of(3)},{Rational.of(5),Rational.of(7)}});
  RationalMatrix b=new RationalMatrix(new Rational[][]{{Rational.of(-1),Rational.of(11)},{Rational.of(13),Rational.of(17)}});
  RationalMatrix d=action(2,a,true).add(action(2,b,false));
  assertEquals(d,FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(d));assertTrue(firstOrder(2,d));
  RationalMatrix f=FiniteDiracSpectralAction.regularBimoduleFirstOrderFactors(d);assertEquals(Rational.ZERO,f.get(0,0).add(f.get(1,1)));
 }
 @Test public void transpositionFailsForNAboveOneAndCannotBeSilentlyAccepted(){
  Rational[][] entries=new Rational[4][4];for(int i=0;i<4;i++)for(int j=0;j<4;j++)entries[i][j]=(i/2==j%2&&i%2==j/2)?Rational.ONE:Rational.ZERO;
  RationalMatrix t=new RationalMatrix(entries);assertFalse(firstOrder(2,t));assertFalse(t.equals(FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(t)));
 }
 @Test public void fullSimpleRegularGaugeLiftKillsTheCentre(){
  for(int n=2;n<=3;n++)assertEquals(action(n,RationalMatrix.identity(n),true),action(n,RationalMatrix.identity(n),false));
 }
 @Test public void typedFacadesUseExistingUnaryDispatch(){ConcreteMathematics m=new ConcreteMathematics();RationalMatrix d=unit(4,0,3),p=FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(d);
  assertEquals(p,DAOModuleFlow.regularBimoduleProjection(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(p,TwoTierFlow.regularBimoduleProjection(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test(expected=mathematics.core.MathFailure.class) public void nonsquareModuleDimensionFails(){FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(RationalMatrix.identity(3));}
}
