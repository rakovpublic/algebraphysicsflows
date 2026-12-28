package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Choice-relative A4/gauge/Fock comparison on an ACTUAL S114 pair.
 * Line L and determinant sections are LOCAL equipment, never global defaults.
 * The E7 source-real involution is not replaced by compact E7.
 */
public final class Session116Fock {
 private Session116Fock(){}
 public static final class Request implements java.io.Serializable {
  public final Session116Adjoint.Result adjoint;public final Session114SourcePairStandardModel.PairCore pair;
  public Request(Session116Adjoint.Result a,Session114SourcePairStandardModel.PairCore p){need(a!=null&&a.valid()&&p!=null&&p.valid(),"actual E7 decomposition and SAME actual S114 pair");adjoint=a;pair=p;}
  public boolean valid(){return adjoint.valid()&&pair.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="LOCAL_CHOICE_RELATIVE_COMPLEX_A4_AND_GAUGE_MODULE_INTERTWINERS; W6=V5+L; L and det(V5) locally trivialized, not globally selected; source-real compatibility separate";
  private final RationalComplex[][] full,inverse,partner,partnerInverse;
  private Result(Request q){parents=q;List<RationalComplex[]> cs=new ArrayList<>();RationalComplex[] vacuum=q.pair.parents.flag.first();RationalComplex[][] creators=q.pair.creatorFrame();for(int mask=0;mask<32;mask++){RationalComplex[] v=vacuum.clone();for(int j=4;j>=0;j--)if((mask&(1<<j))!=0)v=Qi.apply(Session89Local.gamma32(Qi.column(creators,j)),v);cs.add(v);}full=Qi.columns(cs,32);inverse=Session107Effective.inverse(full);
   for(int i=0;i<16;i++)for(int j=0;j<16;j++)need(full[Session84Base.EVEN[i]][Session84Base.EVEN[j]].equals(q.pair.fock()[i][j]),"SAME actual S114 creator/vacuum even Fock columns");
   RationalComplex[][] h=Qi.mul(Qi.adjoint(creators),creators),g=Session114SourcePairStandardModel.evenExterior(h),b=Qi.zero(16,16);List<Integer> odd=oddMasks();for(int i=0;i<16;i++)for(int j=0;j<16;j++){int a=Session84Base.EVEN[i],z=odd.get(j);if((a&z)==0&&(a|z)==31)b[i][j]=Qi.of(wedgeSign(a,z),0);}partner=Qi.mul(Session107Effective.inverse(b),Qi.conj(g));partnerInverse=Session107Effective.inverse(partner);
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] canonicalCliffordFock(){return Qi.copy(full);}public RationalComplex[][] inverseCanonicalCliffordFock(){return Qi.copy(inverse);}
  public RationalComplex[][] conjugateEvenToOdd(){return Qi.copy(partner);}public RationalComplex[][] oddToConjugateEven(){return Qi.copy(partnerInverse);}
  /** Intrinsic Cartan weight spaces -> exterior coordinates. Not a physical matter map. */
  public RationalComplex[] project(Session116Adjoint.Element x,int family){Session116Adjoint.Result a=parents.adjoint;a.source.same(x);need(family>=0&&family<3,"Cartan-labelled family");RationalComplex[] out=Qi.zeros(32);int i=(family+1)%3,j=(family+2)%3;RationalComplex[][] z=a.sl3Coordinates(x);out[0]=z[i][j];out[31]=z[j][i];for(int m=1;m<31;m++){int w=Integer.bitCount(m),mask=(w%2==0)?m:m|32;out[m]=a.coefficient(x,(w%2==0)?w:w+1,mask,family);}return out;}
  public Session116Adjoint.Element include(RationalComplex[] v,int family){need(v!=null&&v.length==32&&family>=0&&family<3,"local exterior32 and Cartan-labelled family");Session116Adjoint.Result a=parents.adjoint;List<Session116Adjoint.Element> es=new ArrayList<>();List<RationalComplex> cs=new ArrayList<>();int i=(family+1)%3,j=(family+2)%3;es.add(a.generationRoot(i,j));cs.add(v[0]);es.add(a.generationRoot(j,i));cs.add(v[31]);for(int m=1;m<31;m++){int w=Integer.bitCount(m),mask=(w%2==0)?m:m|32;es.add(a.evaluate((w%2==0)?w:w+1,mask,family));cs.add(v[m]);}return a.source.sum(es,cs.toArray(new RationalComplex[0]));}
  public RationalComplex[][] a4Action(RationalComplex[][] x){Session107TensorLaws.shape(x,5,5);need(Qi.isZero(Qi.trace(x)),"sl5 generator");return exteriorLie(x);}
  public Session116Adjoint.Element a4(RationalComplex[][] x){Session107TensorLaws.shape(x,5,5);RationalComplex[][] z=Qi.zero(6,6);for(int i=0;i<5;i++)for(int j=0;j<5;j++)z[i][j]=x[i][j];return parents.adjoint.sl6(z);}
  /** Actual even S114 gauge coordinates versus the same exterior action. */
  public RationalComplex[][] nativeEven(RationalComplex[][] x){RationalComplex[][] e=a4Action(x),b=Qi.zero(16,16);for(int i=0;i<16;i++)for(int j=0;j<16;j++)b[i][j]=e[Session84Base.EVEN[i]][Session84Base.EVEN[j]];return Qi.mul(parents.pair.fock(),Qi.mul(b,parents.pair.inverse()));}
  /** This chosen complex A4 need not be source-real compact SU5. Defect is actual. */
  public RationalComplex[][] sourceRealityDefect(RationalComplex[][] x){RationalComplex[][] s=a4(x).matrix();return Qi.sub(s,Qi.conj(s));}
 }
 static List<Integer> oddMasks(){List<Integer> m=new ArrayList<>();for(int j=0;j<32;j++)if(Integer.bitCount(j)%2==1)m.add(j);return m;}
 static int wedgeSign(int a,int b){int n=0;for(int i=0;i<6;i++)if((a&(1<<i))!=0)n+=Integer.bitCount(b&((1<<i)-1));return n%2==0?1:-1;}
 /** Existing exterior basis, infinitesimal Leibniz formula, no new Clifford engine. */
 static RationalComplex[][] exteriorLie(RationalComplex[][] x){int n=x.length;RationalComplex[][] a=Qi.zero(1<<n,1<<n);for(int mask=0;mask<(1<<n);mask++)for(int j=0;j<n;j++)if((mask&(1<<j))!=0){int removed=mask^(1<<j),s=Integer.bitCount(mask&((1<<j)-1))%2==0?1:-1;for(int i=0;i<n;i++)if((removed&(1<<i))==0&&!Qi.isZero(x[i][j])){int t=Integer.bitCount(removed&((1<<i)-1))%2==0?1:-1;a[removed|(1<<i)][mask]=a[removed|(1<<i)][mask].add(Qi.scale(x[i][j],Rational.of(s*t)));}}return a;}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual parent-bound Fock comparison");return new Result(q);}
}
