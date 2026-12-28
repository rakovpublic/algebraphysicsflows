package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** SAME internal family, existing Clifford10 and Lorentz4 only; no dense64/128
 * representation, no D7-inside-E7 claim. Spin(11,3) is explicit EQUIPMENT.
 */
public final class Session116D7 {
 private Session116D7(){}
 public static final class Request implements java.io.Serializable {
  public final Session116Fock.Result family;public final Session113Lorentz.Weyl spacetime;
  public Request(Session116Fock.Result f,Session113Lorentz.Weyl s){need(f!=null&&f.valid()&&s!=null&&s.valid(),"same actual internal family and supplied ordinary Lorentzian Spin background");family=f;spacetime=s;}
  public boolean valid(){return family.valid()&&spacetime.valid();}
 }
 /** Two factored 16x2 branches. In positive half, (even,SL)+(odd,SR).
  * The negative half interchanges SL,SR. No family multiplicity allocated here. */
 public static final class Half implements java.io.Serializable {
  public final Result parent;public final int chirality;private final RationalComplex[][] even,odd;
  private Half(Result p,int c,RationalComplex[][] e,RationalComplex[][] o){parent=p;chirality=c;even=Qi.copy(e);odd=Qi.copy(o);}
  public RationalComplex[][] even(){return Qi.copy(even);}public RationalComplex[][] odd(){return Qi.copy(odd);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="COMPLEX_D7_RESTRICTION_AND_EQUIPPED_SPIN_11_3_REAL_CHIRAL_COMPARISON; no source signature, physical chiral domain, kinetic or Yukawa selection";
  public final String orientation="internal Gamma10=(-1)^degree; Gamma4=-gamma5_L; Gamma14=-Gamma10*gamma5_L; positive=(16,2L)+(16bar,2R)";
  private final List<RationalComplex[][]> g10,g4;private final RationalComplex[][] c10,c4;
  private final List<Integer> odd=Session116Fock.oddMasks();
  private Result(Request q){parents=q;RationalComplex[][] f=q.family.canonicalCliffordFock(),fi=q.family.inverseCanonicalCliffordFock();List<RationalComplex[][]> gs=Session111SourceReduction.clifford(),out=new ArrayList<>();RationalComplex[][] c=Qi.identity(32);for(int j=0;j<10;j++){out.add(Qi.mul(fi,Qi.mul(gs.get(j),f)));if(j%2==0)c=Qi.mul(c,gs.get(j));}g10=Session107Operator.copy(out);g4=q.spacetime.gamma();c10=Qi.mul(fi,Qi.mul(c,Qi.conj(f)));c4=q.spacetime.chargeConjugation();need(Qi.equal(Qi.mul(c10,Qi.conj(c10)),Qi.identity(32)),"actual internal real structure square +1; not internal KO6 J");for(int j=0;j<10;j++)need(Qi.equal(Qi.mul(c10,Qi.conj(g10.get(j))),Qi.mul(g10.get(j),c10)),"internal real Clifford intertwiner");for(int i=0;i<32;i++)for(int j=0;j<32;j++)if(Integer.bitCount(i)%2==Integer.bitCount(j)%2)need(Qi.isZero(c10[i][j]),"internal real structure exchanges half-spin modules");}
  public boolean valid(){return parents.valid();}
  public Half vector(int chirality,RationalComplex[][] even,RationalComplex[][] odd){need(chirality==1||chirality==-1,"actual half-spin chirality");Session107TensorLaws.shape(even,16,2);Session107TensorLaws.shape(odd,16,2);return new Half(this,chirality,even,odd);}
  void same(Half h){need(h!=null&&h.parent==this,"identical actual D7/family/Lorentz parent");}
  /** G_internal=gamma10 tensor 1, G_space=Gamma10 tensor gamma_L.
   * Thus signature (11,3). Multiplying the three negative generators by i
   * gives the complex compact14 convention, not a global Wick rotation. */
  public Half clifford(int index,Half h){same(h);need(index>=0&&index<14,"fourteen factored Clifford generators");RationalComplex[][] e=Qi.zero(16,2),o=Qi.zero(16,2);if(index<10){RationalComplex[][] g=g10.get(index);for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int s=0;s<2;s++){e[i][s]=e[i][s].add(g[Session84Base.EVEN[i]][odd.get(j)].multiply(h.odd[j][s]));o[i][s]=o[i][s].add(g[odd.get(i)][Session84Base.EVEN[j]].multiply(h.even[j][s]));}}else{RationalComplex[][] g=g4.get(index-10);int se=h.chirality==1?0:2,so=2-se;for(int i=0;i<16;i++)for(int a=0;a<2;a++)for(int b=0;b<2;b++){e[i][a]=e[i][a].add(g[2-se+a][se+b].multiply(h.even[i][b]));o[i][a]=o[i][a].subtract(g[2-so+a][so+b].multiply(h.odd[i][b]));}}return new Half(this,-h.chirality,e,o);}
  /** Conditional 14D Majorana involution; it preserves total chirality but
   * EXCHANGES both 4D chirality and internal chirality. No 4D MW spinor. */
  public Half realConjugate(Half h){same(h);RationalComplex[][] e=Qi.zero(16,2),o=Qi.zero(16,2);int se=h.chirality==1?0:2,so=2-se;for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int a=0;a<2;a++)for(int b=0;b<2;b++){e[i][a]=e[i][a].add(c10[Session84Base.EVEN[i]][odd.get(j)].multiply(c4[se+a][so+b]).multiply(h.odd[j][b].conjugate()));o[i][a]=o[i][a].add(c10[odd.get(i)][Session84Base.EVEN[j]].multiply(c4[so+a][se+b]).multiply(h.even[j][b].conjugate()));}return new Half(this,h.chirality,e,o);}
  public Half realPart(Half h){Half c=realConjugate(h);return addScale(h,c,Rational.of(1,2));}
  private Half addScale(Half a,Half b,Rational q){same(a);same(b);need(a.chirality==b.chirality,"same half");return new Half(this,a.chirality,Qi.scale(Qi.add(a.even,b.even),q),Qi.scale(Qi.add(a.odd,b.odd),q));}
  /** Spin(10) even Clifford action and Spin+(1,3) action commute on SAME fields. */
  public Half internalBivector(int a,int b,Half h){need(a>=0&&a<10&&b>=0&&b<10&&a!=b,"internal bivector");return clifford(a,clifford(b,h));}
  public Half lorentz(RationalComplex[][] sl2,Half h){same(h);RationalComplex[][] g=parents.spacetime.spinLift(sl2);int se=h.chirality==1?0:2,so=2-se;RationalComplex[][] e=Qi.zero(16,2),o=Qi.zero(16,2);for(int i=0;i<16;i++)for(int a=0;a<2;a++)for(int b=0;b<2;b++){e[i][a]=e[i][a].add(g[se+a][se+b].multiply(h.even[i][b]));o[i][a]=o[i][a].add(g[so+a][so+b].multiply(h.odd[i][b]));}return new Half(this,h.chirality,e,o);}
  /** Existing matrices exposed defensively for explicit parent-bound changes of comparison. */
  public List<RationalComplex[][]> internalClifford(){return Session107Operator.copy(g10);}
  public RationalComplex[][] internalReality(){return Qi.copy(c10);}public RationalComplex[][] lorentzReality(){return Qi.copy(c4);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual same-family conditional D7 input");return new Result(q);}
}
