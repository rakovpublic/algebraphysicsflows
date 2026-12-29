package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.calculus.MultivariatePolynomial;
import static mathematics.jordan.Session107TensorLaws.need;

/** Source-relative mathematical equipment, not a native physical Dirac law.
 * Recovers stabilizers inside ALL existing compact Spin generators before any
 * comparison with the old native ray answer. Aggregate and labelled tuple are
 * different inputs; their stabilizers must not be interchanged. */
public final class Session123SourceProjectorOperators {
 private Session123SourceProjectorOperators(){}
 private static final String[] SIX={"scalar-kinetic","scalar-potential","operator-base","operator-affine","pairing","profile"};
 public enum Potential { RADIAL_QUARTIC, LABEL_QUARTIC }
 public static RationalComplex[][] projector(RationalComplex[] p){
  need(p!=null&&p.length>0,"nonempty actual spinor, not a requested gauge dimension");RationalComplex norm=Qi.ZERO;
  for(RationalComplex z:p){need(z!=null,"exact spinor entries");norm=norm.add(z.conjugate().multiply(z));}
  need(norm.imaginary.signum()==0&&norm.real.signum()>0,"nonzero spinor for normalized Hermitian projector");
  RationalComplex[][] a=Qi.zero(p.length,p.length);for(int i=0;i<p.length;i++)for(int j=0;j<p.length;j++)a[i][j]=p[i].multiply(p[j].conjugate()).divide(norm);return a;
 }
 private static RationalComplex[][] compact(RationalComplex[][] a,int d){RationalComplex[][] r=Qi.copy(a);int rank=Qi.rref(r).size();return rank==0?Qi.zero(1,d):Arrays.copyOf(r,rank);}
 private static RationalComplex[][] stabilizerEquations(List<RationalComplex[][]> ps,List<RationalComplex[][]> gs){
  int q=ps.get(0).length,d=gs.size();RationalComplex[][] a=Qi.zero(2*q*q*ps.size(),d);
  for(int v=0;v<ps.size();v++)for(int k=0;k<d;k++){RationalComplex[] x=Session121ActionSymmetry.flat(Qi.commutator(ps.get(v),gs.get(k)));for(int i=0;i<x.length;i++)a[v*2*q*q+i][k]=x[i];}return compact(a,d);
 }
 public static final class Result implements java.io.Serializable {
  public final Session122NativeIsotropy.Result parents;public final int vertices,spinDimension,tupleDimension,aggregateDimension,projectorSpanRank;
  public final String scope="SOURCE_NORMALIZED_SPIN_PROJECTORS_AND_FULL_AMBIENT_STABILIZERS; NOT_SELECTED_PHYSICAL_OPERATORS_OR_SM";
  private final List<RationalComplex[][]> projectors;
  private final RationalComplex[][] aggregate,gram,tupleEquations,aggregateEquations,tupleBasis,aggregateBasis;
  private Result(Session122NativeIsotropy.Result n){
   parents=n;vertices=n.vertices;spinDimension=n.parents.parents.source.spinor.dimension;List<RationalComplex[][]> ps=new ArrayList<>();RationalComplex[][] labels=n.labels();
   for(int v=0;v<vertices;v++){RationalComplex[][] p=projector(Qi.column(labels,v));need(Qi.equal(p,Qi.adjoint(p))&&Qi.equal(Qi.mul(p,p),p)&&Qi.trace(p).equals(Qi.ONE),"actual normalized Hermitian rank-one projector");ps.add(p);}projectors=Session107Operator.copy(ps);
   Rational[] one=new Rational[vertices];Arrays.fill(one,Rational.ONE);aggregate=moment(one);gram=Qi.zero(vertices,vertices);for(int v=0;v<vertices;v++)for(int w=0;w<vertices;w++)gram[v][w]=Qi.trace(Qi.mul(ps.get(v),ps.get(w)));projectorSpanRank=Qi.rank(gram);
   List<RationalComplex[][]> gs=Session122NativeIsotropy.ambientGenerators(n);tupleEquations=stabilizerEquations(ps,gs);aggregateEquations=stabilizerEquations(Collections.singletonList(aggregate),gs);tupleBasis=Qi.columns(Qi.kernel(tupleEquations),gs.size());aggregateBasis=Qi.columns(Qi.kernel(aggregateEquations),gs.size());tupleDimension=tupleBasis[0].length;aggregateDimension=aggregateBasis[0].length;
   need(Session122NativeIsotropy.same(tupleBasis,n.rayBasis()),"full ambient projector tuple kernel equals ray isotropy, not a dimension label");need(Qi.isZero(Qi.mul(aggregateEquations,tupleBasis)),"tuple isotropy is contained in aggregate isotropy");
  }
  public boolean valid(){return parents!=null&&parents.valid();}public List<RationalComplex[][]> projectors(){return Session107Operator.copy(projectors);}public RationalComplex[][] aggregate(){return Qi.copy(aggregate);}public RationalComplex[][] gram(){return Qi.copy(gram);}public RationalComplex[][] tupleEquations(){return Qi.copy(tupleEquations);}public RationalComplex[][] aggregateEquations(){return Qi.copy(aggregateEquations);}public RationalComplex[][] tupleBasis(){return Qi.copy(tupleBasis);}public RationalComplex[][] aggregateBasis(){return Qi.copy(aggregateBasis);}
  public RationalComplex[][] moment(Rational[] weights){need(weights!=null&&weights.length==vertices,"one actual nonnegative weight per labelled source vertex");RationalComplex[][] out=Qi.identity(spinDimension);for(int v=0;v<vertices;v++){need(weights[v]!=null&&weights[v].signum()>=0,"nonnegative weights retain a positive invertible base operator");out=Qi.add(out,Qi.scale(projectors.get(v),weights[v]));}return out;}
 }
 public static Result construct(Session122NativeIsotropy.Result n){need(n!=null&&n.valid(),"actual generated-source/native parent");return new Result(n);}

 public static final class PencilRequest implements java.io.Serializable {
  public final Result source;public final Session123NativeActionCompatibility.Result coordinates;public final Potential potential;public final int square;
  public PencilRequest(Result s,Session123NativeActionCompatibility.Result c,Potential v,int epsilon){need(s!=null&&s.valid()&&c!=null&&c.valid()&&c.parents.nativeSource==s.parents&&v!=null&&(epsilon==1||epsilon==-1),"identical native parents, explicit coordinate donor, scalar policy and real-square sign");source=s;coordinates=c;potential=v;square=epsilon;}
  public boolean valid(){return source.valid()&&coordinates.valid();}
 }
 /** All scalar generators survive as unknowns until the SAME S121 laws solve
  * them. Six-law reduction uses the proved operator-completion theorem; it is
  * not a new physical symmetry engine or a fixed-scalar shortcut. */
 public static final class Pencil implements java.io.Serializable {
  public final PencilRequest parents;public final Session123CompletedSourceAction.Result completion;
  public final Session121ActionLaws.Restricted ambientOriginal;
  public final int parameterDimension,dimension,nativeImageDimension,scalarOnlyDimension;
  public final boolean nativeImageEqualsRay;
  public final String scope="SOURCE_GENERATED_AFFINE_PROJECTOR_PENCIL_AND_COMPLETE_AMBIENT_SPIN_PLUS_SCALAR_KERNEL; SCALAR_POLICY_AND_J_SIGN_NOT_PHYSICALLY_SELECTED";
  private final RationalComplex[][] equations,basis,nativeImage,fixedScalarKernel;
  private Pencil(PencilRequest p){
   parents=p;Result s=p.source;int n=s.vertices,q=s.spinDimension,N=n*q;Session120SourceFermionAction.Request donor=p.coordinates.parents.action.base.parents;RationalComplex[][] u=p.coordinates.parents.coefficientToSpin(),ui=Session107Effective.inverse(u);
   RationalComplex[][][] m=new RationalComplex[n][][],g=new RationalComplex[n][][],f=new RationalComplex[n][][];List<RationalComplex[][]> frames=new ArrayList<>();
   for(int v=0;v<n;v++){f[v]=donor.frame(v);RationalComplex[][] b=Qi.mul(f[v],ui),bi=Session107Effective.inverse(b);frames.add(b);m[v]=Qi.mul(b,Qi.conj(bi));g[v]=Qi.mul(Qi.adjoint(bi),bi);}
   List<RationalComplex[][]> nativeOperators=new ArrayList<>();nativeOperators.add(s.aggregate());nativeOperators.addAll(s.projectors());List<Session120SourceFermionAction.Result> actions=new ArrayList<>();
   for(RationalComplex[][] d:nativeOperators){RationalComplex[][][][] blocks=new RationalComplex[n][n][][];for(int v=0;v<n;v++)for(int w=0;w<n;w++)blocks[v][w]=v==w?Qi.mul(frames.get(v),Qi.mul(d,Session107Effective.inverse(frames.get(v)))):Qi.zero(q,q);actions.add(Session120SourceFermionAction.construct(new Session120SourceFermionAction.Request(donor.source,q,1,donor.normalization,m,g,f,blocks)));}
   MultivariatePolynomial radial=MultivariatePolynomial.constant(n,Rational.ZERO),local=MultivariatePolynomial.constant(n,Rational.ZERO);for(int a=0;a<n;a++){MultivariatePolynomial x=MultivariatePolynomial.variable(n,a),x2=x.multiply(x);radial=radial.add(x2);local=local.add(x2.multiply(x2));}
   Session120ScalarActionRadical.Request scalar=new Session120ScalarActionRadical.Request(actions.get(0),actions.subList(1,actions.size()),Qi.identity(n),p.potential==Potential.RADIAL_QUARTIC?radial.multiply(radial):local);
   Session123NativeActionCompatibility.Result original=Session123NativeActionCompatibility.construct(new Session123NativeActionCompatibility.Request(s.parents,scalar,u));completion=Session123CompletedSourceAction.construct(new Session123CompletedSourceAction.Request(original,Session123CompletedSourceAction.Lift.OPERATOR,p.square));need(completion.operatorPreserves(),"every actual affine projector coefficient preserves the entire completed source profile");
   List<RationalComplex[][]> ambient=new ArrayList<>();for(RationalComplex[][] a:Session122NativeIsotropy.ambientGenerators(s.parents)){RationalComplex[][] x=Qi.zero(N,N);for(int v=0;v<n;v++)Session120SingularFermionDescent.put(x,v*q,v*q,Qi.mul(frames.get(v),Qi.mul(a,Session107Effective.inverse(frames.get(v)))));ambient.add(x);}
   ambientOriginal=original.conjugation.laws.restrict(ambient,Session122NativeIsotropy.ambientLie(s.parents));parameterDimension=ambientOriginal.parameterDimension;equations=ambientOriginal.equationsFor(SIX);basis=ambientOriginal.basisFor(SIX);dimension=basis[0].length;RationalComplex[][] projection=Qi.zero(ambient.size(),dimension);for(int a=0;a<ambient.size();a++)projection[a]=basis[a].clone();nativeImage=Qi.columns(Qi.image(projection),ambient.size());nativeImageDimension=nativeImage[0].length;scalarOnlyDimension=dimension-nativeImageDimension;nativeImageEqualsRay=Session122NativeIsotropy.same(nativeImage,s.tupleBasis());
   RationalComplex[][] fixed=Qi.zero(equations.length,ambient.size());for(int i=0;i<fixed.length;i++)for(int a=0;a<ambient.size();a++)fixed[i][a]=equations[i][a];fixedScalarKernel=Qi.columns(Qi.kernel(fixed),ambient.size());need(Session122NativeIsotropy.same(fixedScalarKernel,s.tupleBasis()),"entire fixed-scalar ambient kernel recovered from actual operators, not assumed candidate ray algebra");
   if(p.potential==Potential.LABEL_QUARTIC){need(nativeImageEqualsRay&&dimension==s.tupleDimension&&scalarOnlyDimension==0,"label quartic forces S=0 as a derived polynomial identity, not a frozen-scalar input");}
   RationalComplex[][] restricted=Qi.zero(parameterDimension,completion.leftOnly.parameterDimension);Session120SingularFermionDescent.put(restricted,0,0,s.parents.rayBasis());Session120SingularFermionDescent.put(restricted,ambient.size(),s.tupleDimension,Qi.identity(n*n));need(Qi.isZero(Qi.mul(equations,Qi.mul(restricted,completion.leftOnly.basis()))),"actual completed left kernel satisfies full ambient six-law equations");
  }
  public RationalComplex[] coordinates(RationalComplex[] u){need(u!=null&&u.length==parameterDimension,"all ambient Spin and scalar coordinates");for(RationalComplex z:u)need(z!=null&&z.imaginary.signum()==0,"real joint coordinates");need(Qi.isZero(Qi.apply(equations,u)),"failed source-pencil generators reject, never project");return dimension==0?Qi.zeros(0):Qi.solve(basis,u);}
  public RationalComplex[][] fullField(RationalComplex[] u){return Session123CompletedSourceAction.doubled(ambientOriginal.field(u),parents.source.spinDimension);}
  public RationalComplex[][] scalar(RationalComplex[] u){return ambientOriginal.scalar(u);}
  public RationalComplex[] bracket(RationalComplex[] u,RationalComplex[] v){coordinates(u);coordinates(v);RationalComplex[] z=ambientOriginal.bracket(u,v);coordinates(z);return z;}
  public boolean valid(){return parents!=null&&parents.valid();}public RationalComplex[][] equations(){return Qi.copy(equations);}public RationalComplex[][] basis(){return Qi.copy(basis);}public RationalComplex[][] nativeImage(){return Qi.copy(nativeImage);}public RationalComplex[][] fixedScalarKernel(){return Qi.copy(fixedScalarKernel);}
 }
 public static Pencil pencil(PencilRequest p){need(p!=null&&p.valid(),"actual source-generated projector pencil request");return new Pencil(p);}

 public static final class ArrowRequest implements java.io.Serializable {
  public final Result from,to;public final Session122NativeIsotropy.Arrow arrow;
  public ArrowRequest(Result f,Result t,Session122NativeIsotropy.Arrow a){need(f!=null&&t!=null&&f.valid()&&t.valid()&&a!=null&&a.valid()&&a.parents.from==f.parents&&a.parents.to==t.parents,"identical actual native arrow endpoints, not source IDs");from=f;to=t;arrow=a;}
  public boolean valid(){return from.valid()&&to.valid();}
 }
 public static final class Arrow implements java.io.Serializable {
  public final ArrowRequest parents;public final boolean unweightedNatural,scalarKineticNatural;
  public final String scope="ACTUAL_NATIVE_LABEL_ARROW_IN_CANONICAL_MINUS_COMPLETION; NOT_GENERAL_EQUIPPED_PENCIL_OR_PHYSICAL_P7_TRANSPORT";
  private final RationalComplex[][] counts,unweightedDefect,scalarPush,kineticDefect,fieldPullback,profilePullback,operatorDefect,profileOperatorDefect;
  private Arrow(ArrowRequest p){
   parents=p;Result f=p.from,t=p.to;int[] map=p.arrow.parents.arrow.sourceArrow.parents.vertices();RationalComplex[][] l=p.arrow.parents.arrow.sourceArrow.multiplicityMap();scalarPush=Qi.transpose(l);counts=Qi.zero(t.vertices,1);Rational[] weights=new Rational[t.vertices];Arrays.fill(weights,Rational.ZERO);
   for(int v=0;v<f.vertices;v++){need(Qi.equal(f.projectors.get(v),t.projectors.get(map[v])),"actual normalized projectors respect native labels");weights[map[v]]=weights[map[v]].add(Rational.ONE);}for(int w=0;w<t.vertices;w++)counts[w][0]=Qi.of(weights[w]);need(Qi.equal(f.aggregate,t.moment(weights)),"weighted source moment naturality, including duplicate and omitted labels");unweightedDefect=Qi.sub(f.aggregate,t.aggregate);unweightedNatural=Qi.isZero(unweightedDefect);kineticDefect=Qi.sub(Qi.identity(f.vertices),Qi.mul(l,Qi.transpose(l)));scalarKineticNatural=Qi.isZero(kineticDefect);
   int q=f.spinDimension;RationalComplex[][] ef=Session123CompletedSourceAction.profile(kron(f.parents.parents.inclusion(),q),q,true),et=Session123CompletedSourceAction.profile(kron(t.parents.parents.inclusion(),q),q,true),rf=Session123CompletedSourceAction.profileRetraction(kron(f.parents.parents.retraction(),q),q,true);fieldPullback=kron(l,2*q);profilePullback=Qi.mul(rf,Qi.mul(fieldPullback,et));need(Qi.equal(Qi.mul(ef,profilePullback),Qi.mul(fieldPullback,et)),"actual entire completed-profile arrow square");RationalComplex[][] jf=Session123CompletedSourceAction.swap(f.parents.seedRank*q,-1),jt=Session123CompletedSourceAction.swap(t.parents.seedRank*q,-1);need(Qi.equal(Qi.mul(jf,Qi.conj(profilePullback)),Qi.mul(profilePullback,jt)),"anti-linear completed-profile arrow square");
   RationalComplex[][] df=Session123CompletedSourceAction.doubled(kron(Qi.identity(f.vertices),f.aggregate),q),dt=Session123CompletedSourceAction.doubled(kron(Qi.identity(t.vertices),t.aggregate),q);operatorDefect=Qi.sub(Qi.mul(df,fieldPullback),Qi.mul(fieldPullback,dt));profileOperatorDefect=Qi.mul(rf,Qi.mul(operatorDefect,et));RationalComplex[][] weighted=Session123CompletedSourceAction.doubled(kron(Qi.identity(t.vertices),t.moment(weights)),q);need(Qi.equal(Qi.mul(df,fieldPullback),Qi.mul(fieldPullback,weighted)),"weighted completed operators intertwine on the entire fields, not just dimensions");
  }
  public boolean valid(){return parents.valid();}public RationalComplex[][] counts(){return Qi.copy(counts);}public RationalComplex[][] unweightedDefect(){return Qi.copy(unweightedDefect);}public RationalComplex[][] scalarPush(){return Qi.copy(scalarPush);}public RationalComplex[][] kineticDefect(){return Qi.copy(kineticDefect);}public RationalComplex[][] fieldPullback(){return Qi.copy(fieldPullback);}public RationalComplex[][] profilePullback(){return Qi.copy(profilePullback);}public RationalComplex[][] operatorDefect(){return Qi.copy(operatorDefect);}public RationalComplex[][] profileOperatorDefect(){return Qi.copy(profileOperatorDefect);}
 }
 private static RationalComplex[][] kron(RationalComplex[][] a,int q){return kron(a,Qi.identity(q));}
 private static RationalComplex[][] kron(RationalComplex[][] a,RationalComplex[][] b){RationalComplex[][] out=Qi.zero(a.length*b.length,a[0].length*b[0].length);for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)Session120SingularFermionDescent.put(out,i*b.length,j*b[0].length,Qi.scale(b,a[i][j]));return out;}
 public static Arrow transport(ArrowRequest p){need(p!=null&&p.valid(),"actual source/projector arrow request");return new Arrow(p);}
}
