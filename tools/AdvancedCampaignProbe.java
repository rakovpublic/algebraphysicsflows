import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;

/** Independent campaign probe; all carrier construction/transfers use the native tool and flows. */
public final class AdvancedCampaignProbe {
 static RationalOctonion unit(int i) { Rational[] c=new Rational[8]; Arrays.fill(c,Rational.ZERO); c[i]=Rational.ONE; return new RationalOctonion(c); }
 static final class SignedPermutation {
  final int[] row; final Rational[] value;
  SignedPermutation(RationalMatrix m) {
   int n=m.rows(); row=new int[n]; value=new Rational[n]; boolean[] used=new boolean[n];
   for(int j=0;j<n;j++) { int nonzero=0; for(int i=0;i<n;i++) if(m.get(i,j).signum()!=0) { row[j]=i; value[j]=m.get(i,j); nonzero++; }
    if(nonzero!=1||used[row[j]]||!value[j].multiply(value[j]).equals(Rational.ONE)) throw new AssertionError("Not a signed permutation"); used[row[j]]=true;
   }
  }
 }
 static void emit(String name,Object value) { System.out.println(name+"\t"+value); }
 static void inspect(String name,List<RationalMatrix> matrices) {
  int n=matrices.get(0).rows(); List<SignedPermutation> gs=new ArrayList<>(); for(RationalMatrix m:matrices) gs.add(new SignedPermutation(m));
  int failures=0;
  for(int i=0;i<7;i++) for(int j=0;j<7;j++) for(int column=0;column<n;column++) {
   SignedPermutation a=gs.get(i),b=gs.get(j); int first=a.row[b.row[column]],second=b.row[a.row[column]];
   Rational c1=b.value[column].multiply(a.value[b.row[column]]),c2=a.value[column].multiply(b.value[a.row[column]]);
   if(i==j) { if(first!=column||second!=column||!c1.add(c2).equals(Rational.of(-2))) failures++; }
   else if(first!=second||c1.add(c2).signum()!=0) failures++;
  }
  int[] rows=new int[n]; Rational[] values=new Rational[n]; for(int j=0;j<n;j++) { rows[j]=j; values[j]=Rational.ONE; }
  for(int i=6;i>=0;i--) { SignedPermutation g=gs.get(i); for(int j=0;j<n;j++) { values[j]=values[j].multiply(g.value[rows[j]]); rows[j]=g.row[rows[j]]; } }
  Rational scalar=values[0]; for(int j=0;j<n;j++) if(rows[j]!=j||!values[j].equals(scalar)) throw new AssertionError("Nonscalar Clifford volume");
  emit(name+".rational-module-dimension",n); emit(name+".clifford-anticommutator-failures",failures); emit(name+".ordered-seven-gamma-volume",scalar);
  emit(name+".invertible-odd-scalar-volume-obstruction",scalar.signum()!=0 && failures==0); // X omega=-omega X forces X=0; no kernel dimension is hardcoded.
  if(failures!=0) throw new AssertionError("Clifford failure");
 }
 public static void main(String[] args) {
  ConcreteMathematics m=new ConcreteMathematics(); List<RationalMatrix> oct=new ArrayList<>(),two=new ArrayList<>();
  for(int i=1;i<=7;i++) {
   oct.add(m.flow(m.octonions,Collections.singletonList(unit(i))).performAlgebraTransfer("left-multiplication-matrix").<RationalMatrix>collectAlgebraItems().get(0).getResult());
   two.add(m.flow(m.octonions,Collections.singletonList(unit(i))).performAlgebraTransfer("DixonZ2(Q).embed-octonion").performAlgebraTransfer("left-multiplication-matrix").<RationalMatrix>collectAlgebraItems().get(0).getResult());
  }
  inspect("octonion",oct); inspect("two-tier-embedded-octonion",two);
  for(RationalMatrix g:oct) {
   List<String> norm=m.flow(m.rectangularMatrices,Collections.singletonList(g)).performAlgebraTransfer("Operator(Q).from-matrix").performAlgebraTransfer("norm-squared").collect();
   if(!norm.equals(Collections.singletonList("1"))) throw new AssertionError(norm);
  }
  emit("octonion.operator-bridge-norm-tests",7);
  try { m.flow(m.rectangularMatrices,Collections.singletonList(two.get(0))).performAlgebraTransfer("Operator(Q).from-matrix").collect(); throw new AssertionError("Silently accepted 128x128 operator"); }
  catch(mathematics.core.MathFailure e) { emit("two-tier.operator-bridge-bound",e.kind()); }
 }
}
