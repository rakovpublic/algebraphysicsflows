package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Conditional SAME-carrier four-dimensional currents and exact reality pullbacks.
 * These are maps on existing supplied/equipped representations, not a physical
 * fermion-domain/species/statistics law or a reconstructed source Dirac operator. */
public final class Session116FermionForms {
 private Session116FermionForms(){}
 public static final class Request implements java.io.Serializable {
  public final Session116D7.Result spin;public final Session116EquippedBridge.Result bridge;
  public Request(Session116D7.Result s,Session116EquippedBridge.Result b){need(s!=null&&s.valid()&&b!=null&&b.valid()&&s.parents.family==b.parents.real.parents.family,"IDENTICAL actual D7/Fock/equipped family parent");spin=s;bridge=b;}
  public boolean valid(){return spin.valid()&&bridge.valid()&&spin.parents.family==bridge.parents.real.parents.family;}
 }
 /** Real20 coefficient equations, before assigning any physical field/copy role. */
 public static final class Constraints implements java.io.Serializable {
  public final int variables=20,rank,dimension;
  private final RationalComplex[][] equations,basis;
  private Constraints(List<RationalComplex[][]> defects){List<RationalComplex[]> rows=new ArrayList<>();for(int i=0;i<32;i++)for(int j=0;j<32;j++){
    if((Integer.bitCount(i)&1)!=(Integer.bitCount(j)&1)){for(RationalComplex[][] d:defects)need(Qi.isZero(d[i][j]),"factored reality defect is grading-even");continue;}
    for(int part=0;part<2;part++){RationalComplex[] row=Qi.zeros(20);for(int k=0;k<20;k++)row[k]=Qi.of(part==0?defects.get(k)[i][j].real:defects.get(k)[i][j].imaginary);if(!Qi.isZero(row))rows.add(row);}
   }
   need(rows.size()*20<=32768,"only new factored20-variable reality equations; no dense family/solver campaign");equations=rows.toArray(new RationalComplex[0][]);List<RationalComplex[]> ker=new ArrayList<>();if(rows.isEmpty()){for(int i=0;i<20;i++)ker.add(Qi.unit(20,i));}else ker=Qi.kernel(equations);basis=Qi.columns(ker,20);dimension=ker.size();rank=20-dimension;for(RationalComplex[] row:basis)for(RationalComplex z:row)need(z.imaginary.signum()==0,"real coefficient kernel computed from real/imaginary equations");
  }
  public RationalComplex[][] equations(){return Qi.copy(equations);}public RationalComplex[][] kernel(){return Qi.copy(basis);}
  public boolean admits(RationalVector c){need(c!=null&&c.dimension()==20,"real20 coefficient domain, not a physical eligibility predicate");if(equations.length==0)return true;return Qi.isZero(Qi.apply(equations,Session115EquippedPairTail.complex(c)));}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final Constraints sourceCompletionConstraints,fockCompletionConstraints;
  public final String scope="CONDITIONAL_FACTORED_4D_CURRENTS_AND_ACTUAL_OPERATOR_REALITY_PULLBACK; no source fermion/kinetic/scalar-copy/Yukawa selection";
  private final RationalComplex[][] metric,source,c10,c4,intersectionEven,intersectionOdd;
  private final List<RationalComplex[][]> sourceOperators,fockOperators;
  private Result(Request q){parents=q;metric=q.bridge.pulledMetric();source=q.bridge.parents.real.sourceReality();c10=q.spin.internalReality();c4=q.spin.lorentzReality();
   for(int i=0;i<32;i++)for(int j=0;j<32;j++)if((Integer.bitCount(i)&1)!=(Integer.bitCount(j)&1))need(Qi.isZero(metric[i][j]),"actual frame metric respects internal grading");
   RationalComplex[][] product=Qi.sub(Qi.mul(source,Qi.conj(c10)),Qi.identity(32));intersectionEven=kernelBlock(product,Session84Base.EVEN);List<Integer> odd=Session116Fock.oddMasks();int[] o=new int[16];for(int i=0;i<16;i++)o[i]=odd.get(i);intersectionOdd=kernelBlock(product,o);
   List<RationalComplex[][]> so=new ArrayList<>(),fo=new ArrayList<>();Session115EquippedPairTail.Result tail=q.bridge.parents.tail;RationalComplex[][] J=tail.frame.realStructure();List<RationalComplex[][]> as=tail.amplitudes();
   for(int r=0;r<10;r++){RationalComplex[][] a=as.get(r),b=Session107Operator.realConjugate(J,a);for(int phase=0;phase<2;phase++){RationalComplex[][] m=phase==0?Qi.add(a,b):Qi.scale(Qi.sub(a,b),Qi.I);so.add(Qi.mul(q.bridge.inverseSourceCompletion(),Qi.mul(m,q.bridge.sourceCompletion())));fo.add(Qi.mul(q.bridge.inverseFockCompletion(),Qi.mul(m,q.bridge.fockCompletion())));}}
   sourceOperators=Session107Operator.copy(so);fockOperators=Session107Operator.copy(fo);List<RationalComplex[][]> sd=new ArrayList<>(),fd=new ArrayList<>();for(int r=0;r<20;r++){sd.add(defect(so.get(r)));fd.add(defect(fo.get(r)));}sourceCompletionConstraints=new Constraints(sd);fockCompletionConstraints=new Constraints(fd);
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] metric(){return Qi.copy(metric);}public RationalComplex[][] simultaneousEven(){return Qi.copy(intersectionEven);}public RationalComplex[][] simultaneousOdd(){return Qi.copy(intersectionOdd);}
  public int simultaneousRealDimension(){return 2*(intersectionEven[0].length+intersectionOdd[0].length);}
  public List<RationalComplex[][]> sourceOperatorColumns(){return Session107Operator.copy(sourceOperators);}public List<RationalComplex[][]> fockOperatorColumns(){return Session107Operator.copy(fockOperators);}
  public RationalComplex[][] sourceMetricRealityDefect(){return Qi.sub(Qi.mul(Qi.adjoint(source),Qi.mul(metric,source)),Qi.conj(metric));}
  public RationalComplex[][] conventionalMetricRealityDefect(){return Qi.sub(Qi.mul(Qi.adjoint(c10),Qi.mul(metric,c10)),Qi.conj(metric));}
  public RationalComplex[][] conventionalRealityDifference(){return Qi.sub(source,c10);}
  private RationalComplex[][] defect(RationalComplex[][] m){return Qi.sub(Qi.mul(source,Qi.conj(m)),Qi.mul(m,source));}
  public RationalComplex[][] sourceOperator(RationalVector c){need(c!=null&&c.dimension()==20,"actual real20 coefficient vector");return Session111SourceInteraction.linear(sourceOperators,c);}
  public RationalComplex[][] sourceOperatorRealityDefect(RationalVector c){return defect(sourceOperator(c));}
  /** E7 source conjugation tensor existing Lorentz charge; not assumed to be the D7 Clifford-real structure. */
  public Session116D7.Half sourceCharge(Session116D7.Half h){parents.spin.same(h);RationalComplex[][] he=h.even(),ho=h.odd(),e=Qi.zero(16,2),o=Qi.zero(16,2);List<Integer> odd=Session116Fock.oddMasks();int se=h.chirality==1?0:2,so=2-se;for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int a=0;a<2;a++)for(int b=0;b<2;b++){e[i][a]=e[i][a].add(source[Session84Base.EVEN[i]][odd.get(j)].multiply(c4[se+a][so+b]).multiply(ho[j][b].conjugate()));o[i][a]=o[i][a].add(source[odd.get(i)][Session84Base.EVEN[j]].multiply(c4[so+a][se+b]).multiply(he[j][b].conjugate()));}return parents.spin.vector(h.chirality,e,o);}
  /** Hermitian vector-current coefficients; integration needs the declared supplied Spin background/domain. */
  public RationalComplex current(int mu,Session116D7.Half a,Session116D7.Half b){parents.spin.same(a);parents.spin.same(b);need(mu>=0&&mu<4&&a.chirality==b.chirality,"same chiral4D current domain");List<RationalComplex[][]> gamma=parents.spin.parents.spacetime.gamma();RationalComplex[][] alpha=Qi.mul(gamma.get(0),gamma.get(mu)),ae=a.even(),ao=a.odd(),be=b.even(),bo=b.odd();List<Integer> odd=Session116Fock.oddMasks();int se=a.chirality==1?0:2,so=2-se;RationalComplex z=Qi.ZERO;for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int s=0;s<2;s++)for(int t=0;t<2;t++){z=z.add(ae[i][s].conjugate().multiply(metric[Session84Base.EVEN[i]][Session84Base.EVEN[j]]).multiply(alpha[se+s][se+t]).multiply(be[j][t]));z=z.add(ao[i][s].conjugate().multiply(metric[odd.get(i)][odd.get(j)]).multiply(alpha[so+s][so+t]).multiply(bo[j][t]));}return z;}
  /** Actual odd full32 operator maps opposite total half; no zero-mass matter deletion. */
  public Session116D7.Half operatorAction(RationalVector c,Session116D7.Half h){parents.spin.same(h);RationalComplex[][] m=sourceOperator(c),he=h.even(),ho=h.odd(),e=Qi.zero(16,2),o=Qi.zero(16,2);List<Integer> odd=Session116Fock.oddMasks();for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int s=0;s<2;s++){e[i][s]=e[i][s].add(m[Session84Base.EVEN[i]][odd.get(j)].multiply(ho[j][s]));o[i][s]=o[i][s].add(m[odd.get(i)][Session84Base.EVEN[j]].multiply(he[j][s]));}return parents.spin.vector(-h.chirality,e,o);}
 }
 static RationalComplex[][] kernelBlock(RationalComplex[][] x,int[] indices){RationalComplex[][] a=Qi.zero(16,16);for(int i=0;i<16;i++)for(int j=0;j<16;j++)a[i][j]=x[indices[i]][indices[j]];return Qi.columns(Qi.kernel(a),16);}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual same-family forms request");return new Result(q);}
}
