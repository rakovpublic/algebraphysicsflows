package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.TwoTierFlow;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
public class TwoTierCompactRadicalExactTest {
 private static final TwoTierAssociatorOperatorAlgebra A=new TwoTierAssociatorOperatorAlgebra();
 @Test public void actualRadicalCarriesCompactJLinearButNotSelectedGaugeSymmetries(){
  RationalMatrix p=A.associatorRadicalProjector(),j=RationalDixonZ2.complexPhaseGeneratorMatrix();assertEquals(16,p.rank());
  List<RationalMatrix> all=A.compactRadicalOperators(false),graded=A.compactRadicalOperators(true);assertEquals(64,all.size());assertEquals(32,graded.size());
  // Exact coordinate identities for diagonal P and the actual signed-permutation J;
  // equivalent to PXP=X, X^t=-X, XJ=JX, without dense cubic multiplication.
  for(int r=0;r<128;r++)for(int c=0;c<128;c++)assertEquals(r==(c^1)?(c%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO,j.get(r,c));
  for(RationalMatrix x:all)for(int r=0;r<128;r++)for(int c=0;c<128;c++){
   assertEquals(x.get(r,c).negate(),x.get(c,r));
   if(p.get(r,r).signum()==0||p.get(c,c).signum()==0)assertEquals(Rational.ZERO,x.get(r,c));
   assertEquals(x.get(r,c^1).multiply(Rational.of(c%2==0?1:-1)),x.get(r^1,c).multiply(Rational.of(r%2==0?-1:1)));
  }
  for(RationalMatrix x:graded)for(int r=0;r<128;r++)for(int c=0;c<128;c++)if(r/64!=c/64)assertEquals(Rational.ZERO,x.get(r,c));
 }
 @Test public void everyGradedCompactBasisDirectionHasAnActualBinaryDefect(){
  for(RationalMatrix x:A.compactRadicalOperators(true)){
   RationalMatrix w=A.firstBinaryLeibnizDefect(x);assertTrue(w.get(0,3).signum()!=0);int i=w.get(0,0).numerator().intValue(),k=w.get(0,1).numerator().intValue(),r=w.get(0,2).numerator().intValue();
   Rational[] a=new Rational[128],b=new Rational[128];Arrays.fill(a,Rational.ZERO);Arrays.fill(b,Rational.ZERO);a[i]=Rational.ONE;b[k]=Rational.ONE;
   mathematics.linear.RationalVector av=new mathematics.linear.RationalVector(a),bv=new mathematics.linear.RationalVector(b);
   RationalDixonZ2 aa=RationalDixonZ2.fromVector(av),bb=RationalDixonZ2.fromVector(bv);
   mathematics.linear.RationalVector lhs=x.multiply(aa.multiply(bb).toVector());
   mathematics.linear.RationalVector rhs=RationalDixonZ2.fromVector(x.multiply(av)).multiply(bb).add(aa.multiply(RationalDixonZ2.fromVector(x.multiply(bv)))).toVector();
   assertEquals(w.get(0,3),lhs.get(r).subtract(rhs.get(r)));
  }
 }
 @Test public void zeroOperatorPassesAllBasisPairsAndInvalidShapesFail(){
  assertEquals(Rational.ZERO,A.firstBinaryLeibnizDefect(RationalMatrix.identity(128).scale(Rational.ZERO)).get(0,3));
  assertThrows(MathFailure.class,()->A.firstBinaryLeibnizDefect(RationalMatrix.identity(2)));
 }
 @Test public void allThreeNewOperationsRunInTheOriginalTwoTierFlow(){
  ConcreteMathematics m=new ConcreteMathematics();assertEquals(64,TwoTierFlow.compactRadical(m,A,false).collectAlgebraItems().size());assertEquals(32,TwoTierFlow.compactRadical(m,A,true).collectAlgebraItems().size());
  RationalMatrix x=A.compactRadicalOperators(true).get(0);assertEquals(A.firstBinaryLeibnizDefect(x),TwoTierFlow.binaryWitness(m,A,x).collectAlgebraItems().get(0).getResult());
 }
}
