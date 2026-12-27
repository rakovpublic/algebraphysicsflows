package mathematics.jordan;

import mathematics.numbers.*;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Specialized tensor on the EXISTING five-mode Fock model, not another Clifford engine.
 * Raw B: Lambda-even(U) x Lambda-odd(U) -> det(U), COMPLEX BILINEAR.
 * The fixed ordered volume trivializes det(U). The native Spin action includes the
 * determinant half-twist; B and beta are invariant in that Spin trivialization.
 * See docs/audit/session110/POLARIZATION_NORMAL_PROOF.md for the line-bundle theorem. */
public final class Session110Polarization {
 private Session110Polarization(){}
 public static final String CONVENTION="B(u,w)=[rev(u) wedge w]_01234; c(v):Splus->Sminus; bilinear, not Hermitian; raw target V tensor det(U); fixed native Spin/volume trivialization";
 public static final class Tensor implements java.io.Serializable {
  private final RationalComplex[][] pairing;
  private final List<RationalComplex[][]> coefficients;
  public final int reducedVariables,uniquenessDimension;
  private Tensor(){
   pairing=Qi.zero(16,16);
   for(int i=0;i<16;i++)for(int j=0;j<16;j++){
    int a=Session84Base.EVEN[i],b=Session84Base.ODD[j],k=Integer.bitCount(a);
    if((a&b)==0&&(a|b)==31)pairing[i][j]=Qi.of(reverseSign(k)*wedgeSign(a,b),0);
   }
   need(Qi.rank(pairing)==16,"opposite-chirality Fock pairing nondegenerate");
   for(int i=0;i<16;i++)for(int j=0;j<16;j++)need(pairing[i][j].equals(Session89Local.s105Pair(Qi.unit(32,Session84Base.EVEN[i]),Qi.unit(32,Session84Base.ODD[j]))),"same actual existing S105 Chevalley/Fock pairing, not root bracket pairing");
   coefficients=new ArrayList<>();
   for(int a=0;a<10;a++){
    // q-duality swaps the creation/contraction coordinate, since q=[[0,I],[I,0]].
    long[][] c=Session86Gauge.cop((a+5)%10);RationalComplex[][] C=Qi.zero(16,16);
    for(int i=0;i<16;i++)for(int j=0;j<16;j++)C[i][j]=Qi.of(c[Session84Base.ODD[i]][Session84Base.EVEN[j]],0);
    RationalComplex[][] t=Qi.mul(pairing,C);need(Qi.equal(t,Qi.transpose(t)),"symmetric vector polarization channel");coefficients.add(t);
   }
   List<RationalComplex[]> flat=new ArrayList<>();for(RationalComplex[][] A:coefficients){RationalComplex[] f=Qi.zeros(256);for(int i=0;i<16;i++)for(int j=0;j<16;j++)f[16*i+j]=A[i][j];flat.add(f);}need(Qi.rank(flat.toArray(new RationalComplex[0][]))==10,"ten independent vector coefficients");
   for(int t=0;t<45;t++){
    RationalComplex[][] plus=spin(t),minus=Qi.zero(16,16),V=vector(t);
    for(int i=0;i<16;i++)for(int j=0;j<16;j++)minus[i][j]=Qi.of(Session86Gauge.Z[t][Session84Base.ODD[i]][Session84Base.ODD[j]],0);
    need(Qi.isZero(Qi.add(Qi.mul(Qi.transpose(plus),pairing),Qi.mul(pairing,minus))),"bilinear Spin pairing infinitesimal covariance");
    for(int a=0;a<10;a++){
     RationalComplex[][] lhs=Qi.add(Qi.mul(Qi.transpose(plus),coefficients.get(a)),Qi.mul(coefficients.get(a),plus)),rhs=Qi.zero(16,16);
     for(int b=0;b<10;b++)rhs=Qi.add(rhs,Qi.scale(coefficients.get(b),V[a][b]));
     need(Qi.equal(lhs,rhs),"actual native polarization tensor covariance");
    }
   }
   // COMPLETE Hom solve AFTER Cartan-weight elimination, never the 1360-variable system.
   List<int[]> slots=new ArrayList<>();for(int a=0;a<10;a++)for(int i=0;i<16;i++)for(int j=i;j<16;j++)if(weightMatches(a,Session84Base.EVEN[i],Session84Base.EVEN[j]))slots.add(new int[]{a,i,j});
   reducedVariables=slots.size();need(reducedVariables<=640&&45*reducedVariables<=32768,"existing Hom/work bounds");
   List<RationalComplex[]> rows=new ArrayList<>();
   for(int t=0;t<45;t++){RationalComplex[][] S=spin(t),V=vector(t);
    for(int a=0;a<10;a++)for(int i=0;i<16;i++)for(int j=i;j<16;j++){
     RationalComplex[] row=Qi.zeros(reducedVariables);
     for(int k=0;k<slots.size();k++){int[] z=slots.get(k);RationalComplex val=Qi.ZERO;
      if(z[0]==a){if(z[2]==j)val=val.add(S[z[1]][i]);if(z[1]!=z[2]&&z[1]==j)val=val.add(S[z[2]][i]);if(z[1]==i)val=val.add(S[z[2]][j]);if(z[1]!=z[2]&&z[2]==i)val=val.add(S[z[1]][j]);}
      if(z[1]==i&&z[2]==j)val=val.subtract(V[a][z[0]]);row[k]=val;
     }
     if(!Qi.isZero(row))rows.add(row);
    }
   }
   uniquenessDimension=Qi.kernel(rows.toArray(new RationalComplex[0][])).size();need(uniquenessDimension==1,"complete weight-reduced symmetric vector channel is a line");
  }
  public RationalComplex[][] pairing(){return Qi.copy(pairing);}
  public List<RationalComplex[][]> coefficients(){return Session107Operator.copy(coefficients);}
  public RationalComplex[] beta(RationalComplex[] u,RationalComplex[] w){checkSpinor(u);checkSpinor(w);RationalComplex[] o=Qi.zeros(10);for(int a=0;a<10;a++)o[a]=bilinear(u,Qi.apply(coefficients.get(a),w));return o;}
  public RationalComplex[][] at(RationalComplex[] p){checkSpinor(p);RationalComplex[][] M=Qi.zero(10,16);for(int a=0;a<10;a++)for(int j=0;j<16;j++)for(int i=0;i<16;i++)M[a][j]=M[a][j].add(p[i].multiply(coefficients.get(a)[i][j]));return M;}
 }
 private static Tensor TENSOR;
 public static synchronized Tensor tensor(){if(TENSOR==null)TENSOR=new Tensor();return TENSOR;}
 public static final class Result implements java.io.Serializable {
  public final Session109SourceIncidence.Result parent;public final Tensor tensor;
  private Result(Session109SourceIncidence.Result p){parent=p;tensor=tensor();}
  public boolean valid(){return parent!=null&&parent.valid();}
 }
 public static Result construct(Session109SourceIncidence.Result p){need(p!=null&&p.valid(),"actual original source incidence parent, not a physical interaction");return new Result(p);}
 static int reverseSign(int degree){return ((degree*(degree-1)/2)&1)==0?1:-1;}
 static int wedgeSign(int a,int b){int n=0;for(int i=0;i<5;i++)if((a&(1<<i))!=0)n+=Integer.bitCount(b&((1<<i)-1));return (n&1)==0?1:-1;}
 static boolean weightMatches(int a,int m,int n){for(int i=0;i<5;i++){int v=((m>>i)&1)+((n>>i)&1)-1,w=i==a%5?(a<5?1:-1):0;if(v!=w)return false;}return true;}
 static void checkSpinor(RationalComplex[] p){need(p!=null&&p.length==16,"actual even chiral carrier of length16, not opposite chirality/L-vector");for(RationalComplex z:p)need(z!=null,"exact Gaussian coefficients");}
 static RationalComplex bilinear(RationalComplex[] a,RationalComplex[] b){RationalComplex x=Qi.ZERO;for(int i=0;i<a.length;i++)x=x.add(a[i].multiply(b[i]));return x;}
 static RationalComplex[][] spin(int t){RationalComplex[][] M=Qi.zero(16,16);for(int i=0;i<16;i++)for(int j=0;j<16;j++)M[i][j]=Qi.of(Session86Gauge.Z[t][Session84Base.EVEN[i]][Session84Base.EVEN[j]],0);return M;}
 static RationalComplex[][] vector(int t){RationalComplex[][] M=Qi.zero(10,10);for(int i=0;i<10;i++)for(int j=0;j<10;j++)M[i][j]=Qi.of(Session86Gauge.XV[t][i][j],0);return M;}
 static RationalComplex[] full(RationalComplex[] p){checkSpinor(p);RationalComplex[] o=Qi.zeros(32);for(int i=0;i<16;i++)o[Session84Base.EVEN[i]]=p[i];return o;}
}
