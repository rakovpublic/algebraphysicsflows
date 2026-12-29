package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Parent-bound coefficient identification and exact restriction of the SAME
 * S121 action laws. The supplied identification and J/G/D remain equipment,
 * never a native physical-source or SM-selection theorem. */
public final class Session123NativeActionCompatibility {
 private Session123NativeActionCompatibility(){}
 public static final class Request implements java.io.Serializable {
  public final Session122NativeIsotropy.Result nativeSource;
  public final Session120ScalarActionRadical.Request action;
  private final RationalComplex[][] toSpin;
  public final String identificationProvenance="EXPLICIT_SUPPLIED_COEFFICIENT_TO_NATIVE_SPIN_ISOMORPHISM; NOT_INFERRED_FROM_EQUAL_DIMENSIONS";
  public Request(Session122NativeIsotropy.Result n,Session120ScalarActionRadical.Request a,RationalComplex[][] u){
   need(n!=null&&n.valid()&&a!=null&&a.valid()&&a.base.parents.source.parent==n.parents,"identical actual generated-source parent, not source-ID/dimension matching");
   int q=n.parents.parents.source.spinor.dimension;need(a.base.coefficientDimension==q,"complete native coefficient carrier, no field projection");Session107TensorLaws.shape(u,q,q);need(Qi.rank(u)==q,"explicit invertible coefficient identification");nativeSource=n;action=a;toSpin=Qi.copy(u);
  }
  public boolean valid(){return nativeSource!=null&&nativeSource.valid()&&action!=null&&action.valid();}
  public RationalComplex[][] coefficientToSpin(){return Qi.copy(toSpin);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final Session121ActionLaws.Restricted conjugation,leftOnly;
  public final int labels,spinDimension,seedRank,parameterDimension;
  public final boolean conjugationEqualsLeftIntersectPoint;
  public final String scope="COMPLETE_EQUIPMENT_CONDITIONAL_NATIVE_PLUS_ALL_SCALAR_LINEAR_COMPATIBILITY; NOT_PHYSICAL_GAUGING_CHIRALITY_OR_SM";
  private final List<RationalComplex[][]> homFields,leftFields,leftCentralJDefects;
  private final RationalComplex[][] phaseEquations,expectedHomKernel;
  private Result(Request p){
   parents=p;Session122NativeIsotropy.Result n=p.nativeSource;labels=n.vertices;spinDimension=n.parents.parents.source.spinor.dimension;seedRank=n.seedRank;int d=n.rayDimension,q=spinDimension,N=labels*q;parameterDimension=d+p.action.scalars*p.action.scalars;
   RationalComplex[][] ui=Session107Effective.inverse(p.toSpin);List<RationalComplex[][]> hs=new ArrayList<>(),ls=new ArrayList<>();RationalComplex[][] phases=n.phases();
   for(int a=0;a<d;a++){RationalComplex[][] h=Qi.zero(N,N),l=Qi.zero(N,N);for(int v=0;v<labels;v++){
    RationalComplex[][] f=Qi.mul(p.action.base.parents.frame(v),ui),fi=Session107Effective.inverse(f),x=n.generator(a),y=Qi.sub(x,Qi.scale(Qi.identity(q),Qi.I.multiply(phases[v][a])));
    Session120SingularFermionDescent.put(l,v*q,v*q,Qi.mul(f,Qi.mul(x,fi)));Session120SingularFermionDescent.put(h,v*q,v*q,Qi.mul(f,Qi.mul(y,fi)));
   }hs.add(h);ls.add(l);}
   homFields=Session107Operator.copy(hs);leftFields=Session107Operator.copy(ls);Session121ActionLaws laws=new Session121ActionLaws(p.action);conjugation=laws.restrict(hs,n.rayLie);leftOnly=laws.restrict(ls,n.rayLie);
   // Invertible LOCAL J_v forces every local imaginary trace to vanish.
   // Hence every native ray phase vanishes, even for disconnected Gram graph.
   need(d==0||Qi.isZero(Qi.mul(phases,conjugation.nativeImage())),"local J forces ALL native ray phases to vanish, not only summed trace");
   phaseEquations=Qi.zero(labels,parameterDimension);for(int v=0;v<labels;v++)for(int a=0;a<d;a++)phaseEquations[v][a]=phases[v][a];
   RationalComplex[][] le=leftOnly.equations(),e=Qi.zero(le.length+labels,parameterDimension);Session120SingularFermionDescent.put(e,0,0,le);Session120SingularFermionDescent.put(e,le.length,0,phaseEquations);expectedHomKernel=Qi.columns(Qi.kernel(e),parameterDimension);
   conjugationEqualsLeftIntersectPoint=Session122NativeIsotropy.same(conjugation.basis(),expectedHomKernel);need(conjugationEqualsLeftIntersectPoint,"FULL joint kernel identity: K_Hom = K_left intersect ker(all phases), scalar compensation retained");
   Session123NativeCharacter.GlobalKernel g=Session123NativeCharacter.globalKernel(n);List<RationalComplex[][]> cd=new ArrayList<>();for(int v=0;v<labels;v++){
    RationalComplex[][] f=Qi.mul(p.action.base.parents.frame(v),ui),z=Qi.mul(f,Qi.mul(g.volume(),Session107Effective.inverse(f))),m=p.action.base.parents.real(v),def=Qi.sub(Qi.mul(m,Qi.conj(z)),Qi.mul(z,m));
    need(Qi.rank(def)==q,"primitive nonreal native center forbids an invertible commuting J on left-only carrier");cd.add(def);
   }leftCentralJDefects=Session107Operator.copy(cd);
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public List<RationalComplex[][]> homFields(){return Session107Operator.copy(homFields);}public List<RationalComplex[][]> leftFields(){return Session107Operator.copy(leftFields);}public List<RationalComplex[][]> leftCentralJDefects(){return Session107Operator.copy(leftCentralJDefects);}
  public RationalComplex[][] phaseEquations(){return Qi.copy(phaseEquations);}public RationalComplex[][] expectedHomKernel(){return Qi.copy(expectedHomKernel);}
  /** Native C is an actual map W->S, not a family label inferred from r. */
  public RationalComplex[][] include(RationalComplex[][] c){Session107TensorLaws.shape(c,spinDimension,seedRank);RationalComplex[][] raw=Qi.mul(Qi.mul(Session107Effective.inverse(parents.toSpin),c),Qi.transpose(parents.nativeSource.parents.inclusion())),out=Qi.zero(spinDimension,labels);for(int v=0;v<labels;v++){RationalComplex[] x=Qi.apply(parents.action.base.parents.frame(v),Qi.column(raw,v));for(int i=0;i<spinDimension;i++)out[i][v]=x[i];}return out;}
  public RationalComplex[][] coordinates(RationalComplex[][] f){return Qi.mul(parents.toSpin,parents.action.base.coordinates(f));}
  public RationalComplex[][] actOnSection(int a,RationalComplex[][] f,boolean hom){need(a>=0&&a<parents.nativeSource.rayDimension,"actual native basis index");Session107TensorLaws.shape(f,spinDimension,labels);RationalComplex[][] x=(hom?homFields:leftFields).get(a),out=Qi.zero(spinDimension,labels);for(int v=0;v<labels;v++)for(int i=0;i<spinDimension;i++)for(int j=0;j<spinDimension;j++)out[i][v]=out[i][v].add(x[v*spinDimension+i][v*spinDimension+j].multiply(f[j][v]));return out;}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual parent-bound native equipped action");return new Result(p);}
 /** Factored minimal conjugate completion of the LEFT representation. It is
  * an auxiliary representation theorem, NOT added physical fermion fields. */
 public static final class RealCompletion implements java.io.Serializable {
  public final Session122NativeIsotropy.Result parents;
  public final int originalDimension,minimumCompletedDimension,minimumExtraDimension;
  public final String scope="MINIMAL_AUXILIARY_COMPLEX_REPRESENTATION_WITH_COMMUTING_ANTILINEAR_J; NOT_PHYSICAL_DOUBLING_OR_ANOMALY_REPAIR";
  private final List<RationalComplex[][]> spinActions;
  private final RationalComplex[][] plus,minus,volume,oddPairing,fockIdentification,nativeChargeConjugation;
  private RealCompletion(Session122NativeIsotropy.Result n){parents=n;int q=n.parents.parents.source.spinor.dimension;originalDimension=q*n.seedRank;minimumExtraDimension=originalDimension;minimumCompletedDimension=2*originalDimension;
   plus=Qi.zero(2*q,2*q);minus=Qi.zero(2*q,2*q);for(int i=0;i<q;i++){plus[i][q+i]=plus[q+i][i]=Qi.ONE;minus[i][q+i]=Qi.ONE;minus[q+i][i]=Qi.ONE.negate();}oddPairing=Qi.copy(minus);
   need(Qi.equal(Qi.mul(plus,Qi.conj(plus)),Qi.identity(2*q))&&Qi.equal(Qi.mul(minus,Qi.conj(minus)),Qi.scale(Qi.identity(2*q),Qi.of(-1,0))),"both exact real/quaternionic auxiliary J squares");
   // Compare with the EXISTING full Fock module, not another 32 by size.
   RationalComplex[][][] gamma=new RationalComplex[10][][];for(int j=0;j<5;j++){RationalComplex[][] w=Session88Clifford.lc(Session86Gauge.cop(j)),a=Session88Clifford.lc(Session86Gauge.cop(j+5));gamma[j]=Qi.add(w,a);gamma[j+5]=Qi.scale(Qi.sub(w,a),Qi.I);}
   RationalComplex[][] charge=Qi.identity(2*q);for(int j=0;j<5;j++)charge=Qi.mul(charge,gamma[j]);nativeChargeConjugation=Qi.copy(charge);need(Qi.equal(Qi.mul(charge,Qi.conj(charge)),Qi.identity(2*q)),"native particle-hole anti-linear involution");
   RationalComplex[][] p=Qi.zero(2*q,2*q);for(int j=0;j<q;j++){p[Session84Base.EVEN[j]][j]=Qi.ONE;RationalComplex[] v=Qi.column(charge,Session84Base.EVEN[j]);for(int i=0;i<2*q;i++)p[i][q+j]=v[i];}fockIdentification=Qi.copy(p);need(Qi.equal(Qi.mul(Qi.adjoint(p),p),Qi.identity(2*q)),"actual unitary comparison with full native Fock basis");need(Qi.equal(Qi.mul(charge,Qi.conj(p)),Qi.mul(p,plus)),"native particle-hole J and auxiliary real J are the SAME under actual comparison");
   int pair=0;for(int a=0;a<10;a++)for(int b=a+1;b<10;b++){need(Qi.equal(Qi.mul(Qi.mul(gamma[a],gamma[b]),p),Qi.mul(p,direct(Session88Clifford.kS().get(pair++)))),"ALL 45 native compact Spin actions intertwine with inherited full Fock module");}
   List<RationalComplex[][]> xs=new ArrayList<>();for(int a=0;a<n.rayDimension;a++){RationalComplex[][] x=direct(n.generator(a));need(Qi.equal(Qi.mul(plus,Qi.conj(x)),Qi.mul(x,plus))&&Qi.equal(Qi.mul(minus,Qi.conj(x)),Qi.mul(x,minus)),"native action commutes with both represented anti-linear structures");need(Qi.isZero(Qi.add(Qi.mul(Qi.transpose(x),oddPairing),Qi.mul(oddPairing,x))),"actual invariant alternating form on the compact conjugate completion");xs.add(x);}spinActions=Session107Operator.copy(xs);volume=direct(Session123NativeCharacter.globalKernel(n).volume());need(Qi.equal(Qi.mul(plus,Qi.conj(volume)),Qi.mul(volume,plus)),"global native center obstruction removed by actual conjugate pair, not trace relabelling");
  }
  private static RationalComplex[][] direct(RationalComplex[][] a){int q=a.length;RationalComplex[][] x=Qi.zero(2*q,2*q);Session120SingularFermionDescent.put(x,0,0,a);Session120SingularFermionDescent.put(x,q,q,Qi.conj(a));return x;}
  public boolean valid(){return parents!=null&&parents.valid();}public List<RationalComplex[][]> spinActions(){return Session107Operator.copy(spinActions);}public RationalComplex[][] realPlus(){return Qi.copy(plus);}public RationalComplex[][] realMinus(){return Qi.copy(minus);}public RationalComplex[][] volume(){return Qi.copy(volume);}public RationalComplex[][] oddPairing(){return Qi.copy(oddPairing);}public RationalComplex[][] fockIdentification(){return Qi.copy(fockIdentification);}public RationalComplex[][] nativeChargeConjugation(){return Qi.copy(nativeChargeConjugation);}
 }
 public static RealCompletion realCompletion(Session122NativeIsotropy.Result p){need(p!=null&&p.valid(),"actual native source representation");return new RealCompletion(p);}
}
