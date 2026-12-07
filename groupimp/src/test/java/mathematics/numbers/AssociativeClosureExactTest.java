package mathematics.numbers;

import mathematics.linear.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Independent entrywise centralizer equations and analytic small examples. */
public class AssociativeClosureExactTest {
 static RationalMatrix m(long[][] v) {
  Rational[][] a=new Rational[v.length][v[0].length];
  for(int r=0;r<v.length;r++) for(int c=0;c<v[0].length;c++) a[r][c]=Rational.of(v[r][c]);
  return new RationalMatrix(a);
 }
 static Rational[] vector(RationalMatrix a) {
  Rational[] v=new Rational[a.rows()*a.columns()];
  for(int r=0;r<a.rows();r++) for(int c=0;c<a.columns();c++) v[r*a.columns()+c]=a.get(r,c);
  return v;
 }
 static int rank(List<RationalMatrix> matrices) {
  if(matrices.isEmpty()) return 0;
  RationalHomogeneousSystem s=new RationalHomogeneousSystem(vector(matrices.get(0)).length);
  for(RationalMatrix a:matrices)s.add(vector(a));
  return s.rank();
 }
 static void inSpan(List<RationalMatrix> basis,RationalMatrix a) {
  RationalHomogeneousSystem s=new RationalHomogeneousSystem(vector(a).length);
  for(RationalMatrix b:basis)s.add(vector(b));
  assertFalse("Not in generated span",s.add(vector(a)));
 }
 // No Kronecker product: independently expand (GX-XG)[r,c].
 static List<RationalMatrix> directCommutant(List<RationalMatrix> generators) {
  int n=generators.get(0).rows();
  RationalHomogeneousSystem s=new RationalHomogeneousSystem(n*n);
  for(RationalMatrix g:generators)for(int r=0;r<n;r++)for(int c=0;c<n;c++) {
   Rational[] row=new Rational[n*n];Arrays.fill(row,Rational.ZERO);
   for(int k=0;k<n;k++) {
    row[k*n+c]=row[k*n+c].add(g.get(r,k));
    row[r*n+k]=row[r*n+k].subtract(g.get(k,c));
   }
   s.add(row);
  }
  List<RationalMatrix> out=new ArrayList<>();
  for(RationalVector v:s.nullspace()) {
   Rational[][] a=new Rational[n][n];
   for(int r=0;r<n;r++)for(int c=0;c<n;c++)a[r][c]=v.get(r*n+c);
   out.add(new RationalMatrix(a));
  }
  return out;
 }
 static void check(List<RationalMatrix> generators,long... expected) {
  RationalMatrix cert=TwoTierAssociatorOperatorAlgebra.bicommutantCertificate(generators);
  for(int k=0;k<4;k++)assertEquals(Rational.of(expected[k]),cert.get(0,k));
  List<RationalMatrix> a=TwoTierAssociatorOperatorAlgebra.generatedAssociativeAlgebraBasis(generators);
  List<RationalMatrix> c=TwoTierAssociatorOperatorAlgebra.commutantBasis(generators);
  List<RationalMatrix> independent=directCommutant(generators);
  assertEquals(c.size(),independent.size());
  for(RationalMatrix x:c)inSpan(independent,x);
  if(!a.isEmpty()) {
   List<RationalMatrix> ca=directCommutant(a);
   assertEquals(c.size(),ca.size());
   for(RationalMatrix x:c)inSpan(ca,x);
  }
  List<RationalMatrix> cc=directCommutant(independent);
  assertEquals(expected[2],cc.size());
  for(RationalMatrix x:a) {
   inSpan(cc,x);
   for(RationalMatrix g:generators) {inSpan(a,g.multiply(x));inSpan(a,x.multiply(g));}
   for(RationalMatrix y:a)inSpan(a,x.multiply(y));
  }
 }
 @Test public void scalarIdentityAndZeroHaveDifferentNonunitalClosures() {
  check(Arrays.asList(RationalMatrix.identity(2)),1,4,1,1);
  check(Arrays.asList(m(new long[][]{{0,0},{0,0}})),0,4,1,0);
 }
 @Test public void nonsymmetricNilpotentExposesVectorisationErrors() {
  check(Arrays.asList(m(new long[][]{{0,2},{0,0}})),1,2,2,0);
 }
 @Test public void noncommutingIrreducibleMatrixUnitsGenerateFullAlgebra() {
  check(Arrays.asList(m(new long[][]{{0,1},{0,0}}),m(new long[][]{{0,0},{1,0}})),4,1,4,1);
 }
 @Test public void reducibleUnitalAndNonunitalExamples() {
  check(Arrays.asList(m(new long[][]{{2,0},{0,3}})),2,2,2,1);
  check(Arrays.asList(m(new long[][]{{1,0},{0,0}})),1,2,2,0);
 }
 @Test public void upperTriangularUnitalAlgebraIsNotItsBicommutant() {
  // Equality is not a general finite-dimensional bicommutant theorem.
  check(Arrays.asList(m(new long[][]{{1,0},{0,0}}),m(new long[][]{{0,1},{0,0}}),
    m(new long[][]{{0,0},{0,1}})),3,1,4,0);
 }
 @Test public void cubicWordIsRequiredForClosure() {
  check(Arrays.asList(m(new long[][]{{0,1,0,0},{0,0,1,0},{0,0,0,1},{0,0,0,0}})),3,4,4,0);
 }
 @Test(expected=IllegalArgumentException.class)public void rectangularInputRejected(){
  TwoTierAssociatorOperatorAlgebra.generatedAssociativeAlgebraBasis(Arrays.asList(m(new long[][]{{1,0}})));
 }
 @Test(expected=IllegalArgumentException.class)public void mixedSizesRejected(){
  TwoTierAssociatorOperatorAlgebra.bicommutantCertificate(Arrays.asList(RationalMatrix.identity(2),RationalMatrix.identity(3)));
 }
 @Test(expected=IllegalArgumentException.class)public void dimensionlessEmptyCentralizerRejected(){
  TwoTierAssociatorOperatorAlgebra.bicommutantCertificate(Collections.emptyList());
 }
 @Test public void emptyPositiveWordClosureIsEmpty(){
  assertTrue(TwoTierAssociatorOperatorAlgebra.generatedAssociativeAlgebraBasis(Collections.emptyList()).isEmpty());
 }
}
