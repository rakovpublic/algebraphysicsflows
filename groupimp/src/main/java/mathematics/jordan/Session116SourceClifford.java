package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Explicit change of Clifford comparison, NOT an identification of the two
 * previously fixed real structures or a source-selected physical field theory.
 * Only32 internal matrices and two16x2 spacetime branches are used. */
public final class Session116SourceClifford {
 private Session116SourceClifford(){}
 private static final int[] EV=Session84Base.EVEN,OD=odd();
 private static int[] odd(){int[] a=new int[16];int n=0;for(int i=0;i<32;i++)if(Integer.bitCount(i)%2==1)a[n++]=i;return a;}
 public static final class Request implements java.io.Serializable {
  public final Session116D7.Result spin;public final Session116EquippedBridge.Result bridge;
  public Request(Session116D7.Result s,Session116EquippedBridge.Result b){need(s!=null&&s.valid()&&b!=null&&b.valid()&&s.parents.family==b.parents.real.parents.family,"IDENTICAL D7/Fock/source-real bridge parent");spin=s;bridge=b;}
  public boolean valid(){return spin.valid()&&bridge.valid()&&spin.parents.family==bridge.parents.real.parents.family;}
 }
 public static final class Jet implements java.io.Serializable {
  public final Result parent;public final Session116D7.Half value;private final List<Session116D7.Half> partial;
  private Jet(Result p,Session116D7.Half v,List<Session116D7.Half> d){p.parents.spin.same(v);need(d!=null&&d.size()==4,"four local orthonormal-frame first derivatives");for(Session116D7.Half h:d){p.parents.spin.same(h);need(h.chirality==v.chirality,"same first-jet chirality");}parent=p;value=v;partial=Collections.unmodifiableList(new ArrayList<>(d));}
  public List<Session116D7.Half> derivatives(){return new ArrayList<>(partial);}
 }
 public static final class Potential implements java.io.Serializable {
  public final Result parent;private final List<RationalComplex[][]> matrices,weakComponents,colourComponents;private final Rational[] thetaComponents;
  private Potential(Result p,List<RationalComplex[][]> weak,List<RationalComplex[][]> colour,Rational[] theta){need(weak!=null&&colour!=null&&theta!=null&&weak.size()==4&&colour.size()==4&&theta.length==4,"four supplied actual compactGSM potential components");parent=p;List<RationalComplex[][]> a=new ArrayList<>();for(int mu=0;mu<4;mu++)a.add(p.gauge(weak.get(mu),colour.get(mu),theta[mu]));matrices=Session107Operator.copy(a);weakComponents=Session107Operator.copy(weak);colourComponents=Session107Operator.copy(colour);thetaComponents=theta.clone();}
  public RationalComplex[][] matrix(int mu){need(mu>=0&&mu<4,"potential component");return Qi.copy(matrices.get(mu));}
  /** Defensive exports of ALREADY supplied coefficients for exact finite transitions. */
  public RationalComplex[][] weak(int mu){need(mu>=0&&mu<4,"potential component");return Qi.copy(weakComponents.get(mu));}
  public RationalComplex[][] colour(int mu){need(mu>=0&&mu<4,"potential component");return Qi.copy(colourComponents.get(mu));}
  public Rational theta(int mu){need(mu>=0&&mu<4,"potential component");return thetaComponents[mu];}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="SOURCE_COMPATIBLE_CLIFFORD_BY_EXPLICIT_CHANGE_OF_COMPARISON_AND_CONDITIONAL_LOCAL_FIRST_JET_DIRAC; no native field/domain/statistics/connection/action selection";
  private final RationalComplex[][] a,ai,metric,equippedMetric;private final List<RationalComplex[][]> gamma;
  private Result(Request q){parents=q;RationalComplex[][] r=q.bridge.parents.real.sourceReality(),c=q.spin.internalReality();RationalComplex[][] qo=block(r,OD,EV),co=block(c,OD,EV);a=Qi.identity(32);RationalComplex[][] ao=Qi.mul(co,Session107Effective.inverse(qo));for(int i=0;i<16;i++)for(int j=0;j<16;j++)a[OD[i]][OD[j]]=ao[i][j];ai=Session107Effective.inverse(a);
   need(Qi.equal(Qi.mul(a,r),Qi.mul(c,Qi.conj(a))),"actual source/conventional anti-linear comparison, not fixed-map equality");
   List<RationalComplex[][]> gs=new ArrayList<>();for(RationalComplex[][] g:q.spin.internalClifford())gs.add(Qi.mul(ai,Qi.mul(g,a)));gamma=Session107Operator.copy(gs);
   RationalComplex[][] f=q.spin.parents.family.canonicalCliffordFock();metric=Qi.mul(Qi.adjoint(a),Qi.mul(Qi.adjoint(f),Qi.mul(f,a)));equippedMetric=q.bridge.pulledMetric();
  }
  public boolean valid(){return parents.valid();}public RationalComplex[][] comparison(){return Qi.copy(a);}public RationalComplex[][] inverseComparison(){return Qi.copy(ai);}public List<RationalComplex[][]> internalClifford(){return Session107Operator.copy(gamma);}public RationalComplex[][] cliffordMetric(){return Qi.copy(metric);}public RationalComplex[][] equippedMetricDifference(){return Qi.sub(equippedMetric,metric);}
  public List<RationalComplex[][]> equippedCliffordMetricDefects(){List<RationalComplex[][]> d=new ArrayList<>();for(RationalComplex[][] g:gamma)d.add(Qi.sub(Qi.mul(Qi.adjoint(g),equippedMetric),Qi.mul(equippedMetric,g)));return d;}
  /** Same underlying factored coordinates; these maps CHANGE the comparison. */
  public Session116D7.Half toConventional(Session116D7.Half h){return evenAction(a,h);}public Session116D7.Half fromConventional(Session116D7.Half h){return evenAction(ai,h);}
  public Session116D7.Half sourceCharge(Session116D7.Half h){return fromConventional(parents.spin.realConjugate(toConventional(h)));}
  public Session116D7.Half clifford(int index,Session116D7.Half h){return fromConventional(parents.spin.clifford(index,toConventional(h)));}
  public RationalComplex[][] gauge(RationalComplex[][] weak,RationalComplex[][] colour,Rational theta){Session116RealGauge.Result r=parents.bridge.parents.real;return parents.spin.parents.family.a4Action(r.creatorLie(weak,colour,theta));}
  public Session116D7.Half gaugeAction(RationalComplex[][] weak,RationalComplex[][] colour,Rational theta,Session116D7.Half h){return evenAction(gauge(weak,colour,theta),h);}
  public Jet jet(Session116D7.Half value,List<Session116D7.Half> partial){return new Jet(this,value,partial);}
  public Potential potential(List<RationalComplex[][]> weak,List<RationalComplex[][]> colour,Rational[] theta){return new Potential(this,weak,colour,theta);}
  public Session116D7.Half add(Session116D7.Half x,Session116D7.Half y){parents.spin.same(x);parents.spin.same(y);need(x.chirality==y.chirality,"same half for sum");return parents.spin.vector(x.chirality,Qi.add(x.even(),y.even()),Qi.add(x.odd(),y.odd()));}
  public Session116D7.Half scale(Session116D7.Half x,RationalComplex z){parents.spin.same(x);need(z!=null,"nonnull scalar");return parents.spin.vector(x.chirality,Qi.scale(x.even(),z),Qi.scale(x.odd(),z));}
  /** Ordinary4D gamma, not Gamma10 tensor gamma4: charge ANTI-commutes with it. */
  public Session116D7.Half ordinaryGamma(int mu,Session116D7.Half x){need(mu>=0&&mu<4,"four ordinary spacetime generators");Session116D7.Half y=parents.spin.clifford(10+mu,x);return parents.spin.vector(y.chirality,y.even(),Qi.scale(y.odd(),Qi.ONE.negate()));}
  /** i gamma^mu(partial_mu+A_mu+Omega_mu), in an explicitly supplied local
   * orthonormal Spin frame. Omega_mu=1/2 sum_(a<b) omega_mu,ab gamma^a gamma^b.
   * This is a pointwise first-jet operator, NOT D_CDT or global PDE/domain data. */
  public Session116D7.Half dirac(Jet j,Potential p,Rational[][] omega){need(j!=null&&j.parent==this&&p!=null&&p.parent==this,"IDENTICAL source-Clifford first-jet/potential parents");need(omega!=null&&omega.length==4,"four Lorentz connection components");Session116D7.Half total=scale(ordinaryGamma(0,j.value),Qi.ZERO);List<RationalComplex[][]> g=parents.spin.parents.spacetime.gamma();for(int mu=0;mu<4;mu++){need(omega[mu]!=null&&omega[mu].length==6,"six real bivector coefficients per connection component");RationalComplex[][] spin=Qi.zero(4,4);int n=0;for(int x=0;x<4;x++)for(int y=x+1;y<4;y++){need(omega[mu][n]!=null,"real spin connection coefficient");spin=Qi.add(spin,Qi.scale(Qi.mul(g.get(x),g.get(y)),omega[mu][n++].multiply(Rational.of(1,2))));}Session116D7.Half nabla=add(j.partial.get(mu),add(evenAction(p.matrices.get(mu),j.value),spacetimeEven(spin,j.value)));total=add(total,scale(ordinaryGamma(mu,nabla),Qi.I));}return total;}
  /** a^dagger K gamma0 b, b in the opposite total half. A local complex pairing,
   * not an integrated Grassmann/source action or a choice of physical fields. */
  public RationalComplex kineticDensity(Session116D7.Half x,Session116D7.Half opposite){parents.spin.same(x);parents.spin.same(opposite);need(x.chirality==-opposite.chirality,"opposite-half first-order kinetic output");Session116D7.Half y=ordinaryGamma(0,opposite);RationalComplex[][] e=x.even(),o=x.odd(),ye=y.even(),yo=y.odd();RationalComplex z=Qi.ZERO;for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int s=0;s<2;s++){z=z.add(e[i][s].conjugate().multiply(metric[EV[i]][EV[j]]).multiply(ye[j][s]));z=z.add(o[i][s].conjugate().multiply(metric[OD[i]][OD[j]]).multiply(yo[j][s]));}return z;}
  private Session116D7.Half evenAction(RationalComplex[][] m,Session116D7.Half h){parents.spin.same(h);return parents.spin.vector(h.chirality,Qi.mul(block(m,EV,EV),h.even()),Qi.mul(block(m,OD,OD),h.odd()));}
  private Session116D7.Half spacetimeEven(RationalComplex[][] m,Session116D7.Half h){parents.spin.same(h);int se=h.chirality==1?0:2,so=2-se;int[] e={se,se+1},o={so,so+1};return parents.spin.vector(h.chirality,Qi.mul(h.even(),Qi.transpose(block(m,e,e))),Qi.mul(h.odd(),Qi.transpose(block(m,o,o))));}
 }
 static RationalComplex[][] block(RationalComplex[][] a,int[] r,int[] c){RationalComplex[][] x=Qi.zero(r.length,c.length);for(int i=0;i<r.length;i++)for(int j=0;j<c.length;j++)x[i][j]=a[r[i]][c[j]];return x;}
 public static Result construct(Request q){need(q!=null&&q.valid(),"same-parent source Clifford comparison request");return new Result(q);}
}
