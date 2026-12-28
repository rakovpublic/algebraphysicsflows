package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Finite gauge first jets and ORIGINAL-equipped-metric ordinary4D pairing.
 * Reuses S116 dirac/Jet/Potential; no new operator, connection law adoption or metric. */
public final class Session117OrdinaryKinetics {
 private Session117OrdinaryKinetics(){}
 private static final int[] EV=Session84Base.EVEN,OD=odd();
 private static int[] odd(){int[] a=new int[16];int n=0;for(int i=0;i<32;i++)if(Integer.bitCount(i)%2==1)a[n++]=i;return a;}
 public static final class Request implements java.io.Serializable {
  public final Session116SourceClifford.Result source;
  public Request(Session116SourceClifford.Result s){need(s!=null&&s.valid(),"actual SAME-family source-compatible first jets");source=s;}
  public boolean valid(){return source.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="ORIGINAL_EQUIPPED_METRIC_ORDINARY4D_PAIRING_AND_FINITE_GAUGE_JETS; computed invariance defects retained; no physical field/domain/mirror or source-bundle selection";
  private final RationalComplex[][] metric,realityDefect;
  private final List<RationalComplex[][]> gaugeDefects;
  private Result(Request q){parents=q;metric=q.source.parents.bridge.pulledMetric();need(Qi.equal(metric,Qi.adjoint(metric)),"actual Hermitian pulled equipped metric");for(int i=0;i<32;i++)for(int j=0;j<32;j++)if((Integer.bitCount(i)&1)!=(Integer.bitCount(j)&1))need(Qi.isZero(metric[i][j]),"actual parity-orthogonal equipped metric for this half-spinor pairing");List<RationalComplex[][]> ds=new ArrayList<>();for(RationalComplex[][] w:compactBasis(2))ds.add(metricDefect(q.source.gauge(w,Qi.zero(3,3),Rational.ZERO)));for(RationalComplex[][] c:compactBasis(3))ds.add(metricDefect(q.source.gauge(Qi.zero(2,2),c,Rational.ZERO)));ds.add(metricDefect(q.source.gauge(Qi.zero(2,2),Qi.zero(3,3),Rational.ONE)));gaugeDefects=Session107Operator.copy(ds);RationalComplex[][] r=q.source.parents.bridge.parents.real.sourceReality();realityDefect=Qi.sub(Qi.mul(Qi.adjoint(r),Qi.mul(metric,r)),Qi.conj(metric));}
  public boolean valid(){return parents.valid();}
  private RationalComplex[][] metricDefect(RationalComplex[][] x){return Qi.add(Qi.mul(Qi.adjoint(x),metric),Qi.mul(metric,x));}
  public RationalComplex[][] metric(){return Qi.copy(metric);}
  public RationalComplex[][] sourceMetricDefect(){return Qi.copy(realityDefect);}
  public List<RationalComplex[][]> gaugeMetricDefects(){return Session107Operator.copy(gaugeDefects);}
  private Session116D7.Half action(RationalComplex[][] u,Session116D7.Half h){Session116D7.Result s=parents.source.parents.spin;s.same(h);return s.vector(h.chirality,Qi.mul(Session116SourceClifford.block(u,EV,EV),h.even()),Qi.mul(Session116SourceClifford.block(u,OD,OD),h.odd()));}
  /** Original K_eq, NOT the separate S116 Clifford Gram metric. */
  public RationalComplex kineticDensity(Session116D7.Half x,Session116D7.Half opposite){Session116D7.Result s=parents.source.parents.spin;s.same(x);s.same(opposite);need(x.chirality==-opposite.chirality,"opposite-half ordinary first-order output");Session116D7.Half y=parents.source.ordinaryGamma(0,opposite);RationalComplex z=Qi.ZERO;RationalComplex[][] e=x.even(),o=x.odd(),a=y.even(),b=y.odd();for(int i=0;i<16;i++)for(int j=0;j<16;j++)for(int t=0;t<2;t++){z=z.add(e[i][t].conjugate().multiply(metric[EV[i]][EV[j]]).multiply(a[j][t]));z=z.add(o[i][t].conjugate().multiply(metric[OD[i]][OD[j]]).multiply(b[j][t]));}return z;}
  /** xi are actual compact right logarithmic derivatives (du)u^-1 at a point. */
  public Transition transition(RationalComplex[][] weak,RationalComplex[][] colour,RationalComplex phase,List<RationalComplex[][]> xiWeak,List<RationalComplex[][]> xiColour,Rational[] xiTheta){return new Transition(this,weak,colour,phase,xiWeak,xiColour,xiTheta);}
 }
 public static final class Transition implements java.io.Serializable {
  public final Result parent;private final RationalComplex[][] weak,colour,matrix,inverse,creatorAction;
  private final RationalComplex phase;private final List<RationalComplex[][]> dw,dc,logs;private final Rational[] dt;
  private Transition(Result p,RationalComplex[][] w,RationalComplex[][] c,RationalComplex z,List<RationalComplex[][]> xw,List<RationalComplex[][]> xc,Rational[] xt){parent=p;Session116RealGauge.Result r=p.parents.source.parents.bridge.parents.real;
   // Existing group producer validates SU2/SU3/unit phase before any exterior action.
   r.group(w,c,z);need(xw!=null&&xc!=null&&xt!=null&&xw.size()==4&&xc.size()==4&&xt.length==4,"four compact right-logarithmic transition derivatives");weak=Qi.copy(w);colour=Qi.copy(c);phase=z;dw=Session107Operator.copy(xw);dc=Session107Operator.copy(xc);dt=xt.clone();List<RationalComplex[][]> ls=new ArrayList<>();for(int mu=0;mu<4;mu++)ls.add(p.parents.source.gauge(dw.get(mu),dc.get(mu),dt[mu]));logs=Session107Operator.copy(ls);
   RationalComplex[][] v=Qi.zero(5,5);RationalComplex z3=z.multiply(z).multiply(z),zm2=z.conjugate().multiply(z.conjugate());for(int i=0;i<2;i++)for(int j=0;j<2;j++)v[i][j]=w[i][j].multiply(z3);for(int i=0;i<3;i++)for(int j=0;j<3;j++)v[2+i][2+j]=c[i][j].multiply(zm2);v=Qi.mul(r.inverseCreatorNormalizer(),Qi.mul(v,r.creatorNormalizer()));creatorAction=Qi.copy(v);matrix=Qi.zero(32,32);for(int d=0;d<=5;d++){List<Integer> masks=Session112SourceAlgebra.masks(5,d);RationalComplex[][] block=Session112SourceAlgebra.exterior(v,d);for(int i=0;i<masks.size();i++)for(int j=0;j<masks.size();j++)matrix[masks.get(i)][masks.get(j)]=block[i][j];}inverse=Session107Effective.inverse(matrix);
  }
  public RationalComplex[][] matrix(){return Qi.copy(matrix);}public RationalComplex[][] inverseMatrix(){return Qi.copy(inverse);}
  /** Same pair compact vector action. Creator/annihilator variance is retained. */
  public RationalMatrix vector(){Session114SourcePairStandardModel.PairCore p=parent.parents.source.parents.spin.parents.family.parents.pair;RationalComplex[][] frame=Session112SourceFlag.join(p.creatorFrame(),p.annihilatorFrame()),u=Qi.zero(10,10);for(int i=0;i<5;i++)for(int j=0;j<5;j++){u[i][j]=creatorAction[i][j];u[5+i][5+j]=creatorAction[i][j].conjugate();}RationalComplex[][] r=Session112SourceFlag.compactCoordinateMap();return Session111SourceReduction.real(Qi.mul(Session107Effective.inverse(r),Qi.mul(frame,Qi.mul(u,Qi.mul(Session107Effective.inverse(frame),r)))));}
  /** Two real vector channels in the EXISTING diagnostic real20 envelope.
   * This transports coefficients; it does not select a physical field/copy law. */
  public RationalVector operatorCoefficients(RationalVector c){need(c!=null&&c.dimension()==20,"actual diagnostic real20 coefficient domain, not physical scalar species");Rational[] a=new Rational[10],b=new Rational[10];for(int i=0;i<10;i++){a[i]=c.get(2*i);b[i]=c.get(2*i+1);}RationalMatrix v=vector();RationalVector x=v.multiply(new RationalVector(a)),y=v.multiply(new RationalVector(b));Rational[] out=new Rational[20];for(int i=0;i<10;i++){out[2*i]=x.get(i);out[2*i+1]=y.get(i);}return new RationalVector(out);}
  public RationalComplex[][] rightDerivative(int mu){need(mu>=0&&mu<4,"four gauge derivative directions");return Qi.copy(logs.get(mu));}
  public Session116D7.Half field(Session116D7.Half h){return parent.action(matrix,h);}
  public Session116SourceClifford.Jet jet(Session116SourceClifford.Jet j){need(j!=null&&j.parent==parent.parents.source,"IDENTICAL actual source first-jet parent");Session116D7.Half y=field(j.value);List<Session116D7.Half> out=new ArrayList<>();List<Session116D7.Half> ds=j.derivatives();for(int mu=0;mu<4;mu++)out.add(parent.parents.source.add(field(ds.get(mu)),parent.action(logs.get(mu),y)));return parent.parents.source.jet(y,out);}
  public Session116SourceClifford.Potential potential(Session116SourceClifford.Potential a){need(a!=null&&a.parent==parent.parents.source,"IDENTICAL actual source potential parent");List<RationalComplex[][]> aw=new ArrayList<>(),ac=new ArrayList<>();Rational[] at=new Rational[4];RationalComplex[][] wi=Qi.adjoint(weak),ci=Qi.adjoint(colour);for(int mu=0;mu<4;mu++){aw.add(Qi.sub(Qi.mul(weak,Qi.mul(a.weak(mu),wi)),dw.get(mu)));ac.add(Qi.sub(Qi.mul(colour,Qi.mul(a.colour(mu),ci)),dc.get(mu)));at[mu]=a.theta(mu).subtract(dt[mu]);}return parent.parents.source.potential(aw,ac,at);}
  /** Ordered next o this; derivative cocycle is Y+Ad(next)X. */
  public Transition then(Transition next){need(next!=null&&next.parent==parent,"IDENTICAL actual finite-jet comparison parent");List<RationalComplex[][]> aw=new ArrayList<>(),ac=new ArrayList<>();Rational[] at=new Rational[4];for(int mu=0;mu<4;mu++){aw.add(Qi.add(next.dw.get(mu),Qi.mul(next.weak,Qi.mul(dw.get(mu),Qi.adjoint(next.weak)))));ac.add(Qi.add(next.dc.get(mu),Qi.mul(next.colour,Qi.mul(dc.get(mu),Qi.adjoint(next.colour)))));at[mu]=next.dt[mu].add(dt[mu]);}return parent.transition(Qi.mul(next.weak,weak),Qi.mul(next.colour,colour),next.phase.multiply(phase),aw,ac,at);}
  public Transition inverse(){List<RationalComplex[][]> aw=new ArrayList<>(),ac=new ArrayList<>();Rational[] at=new Rational[4];for(int mu=0;mu<4;mu++){aw.add(Qi.scale(Qi.mul(Qi.adjoint(weak),Qi.mul(dw.get(mu),weak)),Qi.ONE.negate()));ac.add(Qi.scale(Qi.mul(Qi.adjoint(colour),Qi.mul(dc.get(mu),colour)),Qi.ONE.negate()));at[mu]=dt[mu].negate();}return parent.transition(Qi.adjoint(weak),Qi.adjoint(colour),phase.conjugate(),aw,ac,at);}
 }
 private static List<RationalComplex[][]> compactBasis(int n){List<RationalComplex[][]> out=new ArrayList<>();for(int i=0;i<n;i++)for(int j=i+1;j<n;j++){RationalComplex[][] a=Qi.zero(n,n),b=Qi.zero(n,n);a[i][j]=Qi.ONE;a[j][i]=Qi.ONE.negate();b[i][j]=b[j][i]=Qi.I;out.add(a);out.add(b);}for(int i=0;i<n-1;i++){RationalComplex[][] a=Qi.zero(n,n);a[i][i]=Qi.I;a[n-1][n-1]=Qi.I.negate();out.add(a);}return out;}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual original-metric finite-jet comparison");return new Result(q);}
}
