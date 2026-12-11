package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Full multiplication envelope is not the fixed-product automorphism algebra. */
public class TwoTierFullEnvelopeExactTest {
 private static final TwoTierAssociatorOperatorAlgebra MODEL=new TwoTierAssociatorOperatorAlgebra();
 @Test public void nativeFactorsGiveFullCentralComplexEndomorphismEnvelopeThroughFlow(){
  ConcreteMathematics m=new ConcreteMathematics();
  RationalMatrix c=TwoTierFlow.multiplicationEnvelope(m,MODEL).<RationalMatrix>collectAlgebraItems().get(0).getResult();
  assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(256),Rational.of(16),Rational.of(2),Rational.of(8192),Rational.of(16384)}}),c);
 }
 @Test public void crossedFactorGeneratorsReallyAreRestrictedNativeMultiplications(){
  List<RationalMatrix> gs=TwoTierAssociatorOperatorAlgebra.crossedOctonionEnvelopeGenerators();
  assertEquals(9,gs.size());
  for(int g=0;g<9;g++)for(int c=0;c<16;c++) {
   int axis=2*(c%8)+(c<8?0:64),x=g<7?2*(g+1):(g==7?8:64);
   RationalDixonZ2 b=TwoTierAlgebra.basisElement(axis),a=TwoTierAlgebra.basisElement(x);
   RationalVector v=(g<7?a.multiply(b):b.multiply(a)).toVector();
   for(int r=0;r<16;r++)assertEquals(v.get(2*(r%8)+(r<8?0:64)),gs.get(g).get(r,c));
  }
 }
 @Test public void explicitSuppliedSu3IsIndependentSkewComplexAndLieClosed(){
  ConcreteMathematics m=new ConcreteMathematics();
  List<RationalMatrix> gs=MODEL.envelopeSu3Candidates();
  assertEquals(8,TwoTierFlow.suppliedEnvelopeSu3(m,MODEL).collectAlgebraItems().size());
  RationalHomogeneousSystem span=new RationalHomogeneousSystem(128*128);
  for(RationalMatrix a:gs) {
   Rational[] flat=new Rational[128*128];for(int r=0;r<128;r++)for(int c=0;c<128;c++)flat[r*128+c]=a.get(r,c);
   assertTrue(span.add(flat));assertTrue(a.add(a.transpose()).isZero());
   // Central complex linearity checked entrywise, independently of dense J products.
   for(int r=0;r<128;r+=2)for(int c=0;c<128;c+=2){assertEquals(a.get(r,c),a.get(r+1,c+1));assertEquals(a.get(r,c+1).negate(),a.get(r+1,c));}
  }
  for(RationalMatrix a:gs)for(RationalMatrix b:gs){
   RationalMatrix k=a.multiply(b).subtract(b.multiply(a));Rational[] flat=new Rational[128*128];
   for(int r=0;r<128;r++)for(int c=0;c<128;c++)flat[r*128+c]=k.get(r,c);
   assertFalse(span.add(flat));
  }
 }
 @Test public void envelopeSu3DoesNotEvadeFixedProductNoGo(){
  for(RationalMatrix a:MODEL.envelopeSu3Candidates()) {
   RationalMatrix w=MODEL.firstBinaryLeibnizDefect(a);
   assertNotEquals(Rational.ZERO,w.get(0,3));
  }
  // The first generator moves 1 to -o1, impossible for any derivation.
  assertEquals(Rational.of(-1),MODEL.envelopeSu3Candidates().get(0).get(2,0));
 }
}
