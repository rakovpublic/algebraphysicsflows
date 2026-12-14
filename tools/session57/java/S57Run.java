package mathematics.topology;
import mathematics.numbers.Rational; import mathematics.linear.RationalMatrix;
public class S57Run { static void p(String n,RationalMatrix m){ System.out.println("== "+n); for(int i=0;i<m.rows();i++){ StringBuilder b=new StringBuilder(); for(int j=0;j<m.columns();j++) b.append(m.get(i,j)).append(' '); System.out.println(b);} }
 public static void main(String[] a){ Rational f=Rational.of(Long.parseLong(a[0])); String[] q=a[1].split("/"); Rational al=Rational.of(Long.parseLong(q[0]),Long.parseLong(q[1])); Rational[] in={f,al};
  long t=System.currentTimeMillis();
  for(String op:a[2].split(",")) { switch(op){
   case "sf": p("scalarField",Session57P1Derivation.nativeScalarFieldTheorem57(in)); break;
   case "cd": p("commutant",Session57P1Derivation.compactCommutantDecomposition57(in)); break;
   case "hom": p("hom",Session57P1Derivation.isotypeHomClassification57(in)); break;
   case "wo": p("orbit t=1/2",Session57P1Derivation.weakOrbitTheorem57(new Rational[]{f,al,Rational.of(1),Rational.of(2)})); p("orbit inf",Session57P1Derivation.weakOrbitTheorem57(new Rational[]{f,al,Rational.of(1),Rational.of(0)})); break;
   case "hg": p("higgs",Session57P1Derivation.higgsGaugeOrbit57(in)); break;
   case "hy": p("hyper",Session57P1Derivation.hyperchargeAnomalyPlane57(in)); break;
   case "g": p("graph",Session57P1Derivation.p1DerivationGraph57(in)); break; }
   System.out.println("t="+(System.currentTimeMillis()-t)); } } }
