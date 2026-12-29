package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.calculus.MultivariatePolynomial;
import static mathematics.jordan.Session107TensorLaws.need;

/** Extracted SAME S121 law evaluator. Both the original unrestricted solver and
 * native restricted solver consume these identical nine full off-shell laws.
 * No new arithmetic/elimination or physical symmetry-selection engine. */
public final class Session121ActionLaws implements java.io.Serializable {
 public final Session120ScalarActionRadical.Request parents;
 public final int labels,coefficientDimension,fieldDimension,scalars,ambientDimension;
 private final List<RationalComplex[][]> hs,ds;
 private final RationalComplex[][] real,metric,embedding,projector,retraction;
 private final List<List<Integer>> monomials;
 private final MultivariatePolynomial[][] variations;
 public Session121ActionLaws(Session120ScalarActionRadical.Request p){
  need(p!=null&&p.valid(),"actual same-object finite affine action");parents=p;labels=p.base.labels;coefficientDimension=p.base.coefficientDimension;fieldDimension=labels*coefficientDimension;scalars=p.scalars;ambientDimension=2*labels*coefficientDimension*coefficientDimension+scalars*scalars;
  hs=new ArrayList<>();ds=new ArrayList<>();List<Session120SourceFermionAction.Result> all=new ArrayList<>();all.add(p.base);all.addAll(p.interactions);
  for(Session120SourceFermionAction.Result a:all){hs.add(Session120SingularFermionDescent.full(a,1));RationalComplex[][] d=Qi.zero(fieldDimension,fieldDimension);for(int v=0;v<labels;v++)for(int w=0;w<labels;w++)Session120SingularFermionDescent.put(d,v*coefficientDimension,w*coefficientDimension,a.parents.operator(v,w));ds.add(d);}
  real=Qi.zero(fieldDimension,fieldDimension);metric=Qi.zero(fieldDimension,fieldDimension);embedding=Qi.zero(fieldDimension,p.base.profiles*coefficientDimension);RationalComplex[][] t=Qi.zero(p.base.profiles*coefficientDimension,fieldDimension),i=p.base.parents.source.parent.inclusion(),r=p.base.parents.source.parent.retraction();
  for(int v=0;v<labels;v++){Session120SingularFermionDescent.put(real,v*coefficientDimension,v*coefficientDimension,p.base.parents.real(v));Session120SingularFermionDescent.put(metric,v*coefficientDimension,v*coefficientDimension,p.base.parents.metric(v));for(int a=0;a<p.base.profiles;a++){Session120SingularFermionDescent.put(embedding,v*coefficientDimension,a*coefficientDimension,Qi.scale(p.base.parents.frame(v),i[v][a]));Session120SingularFermionDescent.put(t,a*coefficientDimension,v*coefficientDimension,Qi.scale(Session107Effective.inverse(p.base.parents.frame(v)),r[a][v]));}}
  retraction=Qi.copy(t);projector=Qi.mul(embedding,t);variations=new MultivariatePolynomial[scalars][scalars];TreeSet<List<Integer>> powers=new TreeSet<>((a,b)->{for(int j=0;j<a.size();j++){int c=Integer.compare(a.get(j),b.get(j));if(c!=0)return c;}return 0;});
  for(int a=0;a<scalars;a++)for(int b=0;b<scalars;b++){variations[a][b]=p.potential.partials().get(a).multiply(MultivariatePolynomial.variable(scalars,b));powers.addAll(variations[a][b].coefficients().keySet());}
  List<List<Integer>> mons=new ArrayList<>();for(List<Integer> key:powers)mons.add(Collections.unmodifiableList(new ArrayList<>(key)));monomials=Collections.unmodifiableList(mons);
 }
 /** Transformed finite equipment on the SAME scalar context. The original
  * parents retain provenance, NOT an assertion that their old coefficient
  * carrier/profile equals this new one. Only the common nine-law evaluator is used. */
 Session121ActionLaws(Session121ActionLaws context,int q,int square,RationalComplex[][] m,RationalComplex[][] g,List<RationalComplex[][]> d,RationalComplex[][] e,RationalComplex[][] r){
  need(context!=null&&q>0&&(square==1||square==-1),"actual scalar context and completed J sign");parents=context.parents;labels=context.labels;coefficientDimension=q;fieldDimension=labels*q;scalars=context.scalars;ambientDimension=2*labels*q*q+scalars*scalars;
  Session107TensorLaws.shape(m,fieldDimension,fieldDimension);Session107TensorLaws.shape(g,fieldDimension,fieldDimension);need(Qi.equal(Qi.mul(m,Qi.conj(m)),Qi.scale(Qi.identity(fieldDimension),Qi.of(square,0))),"actual transformed J square");need(Qi.equal(Qi.adjoint(g),g)&&Qi.equal(Qi.mul(Qi.adjoint(m),Qi.mul(g,m)),Qi.conj(g)),"actual transformed Hermitian pairing and anti-isometry");need(e!=null&&e.length==fieldDimension&&e[0].length>0,"complete nonempty transformed profile embedding");Session107TensorLaws.shape(e,fieldDimension,e[0].length);Session107TensorLaws.shape(r,e[0].length,fieldDimension);need(Qi.equal(Qi.mul(r,e),Qi.identity(e[0].length)),"actual transformed split profile, not dimension matching");need(d!=null&&d.size()==scalars+1,"all affine operator coefficients on completed carrier");
  real=Qi.copy(m);metric=Qi.copy(g);embedding=Qi.copy(e);retraction=Qi.copy(r);projector=Qi.mul(e,r);ds=new ArrayList<>();hs=new ArrayList<>();for(RationalComplex[][] x:d){Session107TensorLaws.shape(x,fieldDimension,fieldDimension);ds.add(Qi.copy(x));RationalComplex[][] b=Qi.mul(Qi.adjoint(m),Qi.mul(g,x));hs.add(Qi.scale(Qi.sub(b,Qi.transpose(b)),parents.base.parents.normalization));}variations=context.variations;monomials=context.monomials;
 }
 public RationalComplex[][] embedding(){return Qi.copy(embedding);}public RationalComplex[][] profileRetraction(){return Qi.copy(retraction);}public RationalComplex[][] real(){return Qi.copy(real);}public RationalComplex[][] metric(){return Qi.copy(metric);}public List<RationalComplex[][]> operators(){return Session107Operator.copy(ds);}public List<RationalComplex[][]> hessians(){return Session107Operator.copy(hs);}
 public List<List<Integer>> potentialMonomials(){return monomials;}
 public RationalComplex[] pack(RationalComplex[][] x,RationalComplex[][] s){Session107TensorLaws.shape(x,fieldDimension,fieldDimension);Session107TensorLaws.shape(s,scalars,scalars);need(Qi.isRational(s),"real scalar generators");for(int i=0;i<fieldDimension;i++)for(int j=0;j<fieldDimension;j++)need(i/coefficientDimension==j/coefficientDimension||Qi.isZero(x[i][j]),"actual block-local field generator, no off-block projection");RationalComplex[] u=Qi.zeros(ambientDimension);int k=0;for(int v=0;v<labels;v++)for(int i=0;i<coefficientDimension;i++)for(int j=0;j<coefficientDimension;j++){RationalComplex z=x[v*coefficientDimension+i][v*coefficientDimension+j];u[k++]=Qi.of(z.real);u[k++]=Qi.of(z.imaginary);}for(int i=0;i<scalars;i++)for(int j=0;j<scalars;j++)u[k++]=s[i][j];return u;}
 public Map<String,RationalComplex[]> defects(RationalComplex[][] x,RationalComplex[][] s){pack(x,s);Map<String,RationalComplex[]> out=new LinkedHashMap<>();
  out.put("odd-base",Session121ActionSymmetry.flat(Qi.add(Qi.mul(Qi.transpose(x),hs.get(0)),Qi.mul(hs.get(0),x))));List<RationalComplex[]> affine=new ArrayList<>(),ops=new ArrayList<>();
  for(int b=0;b<scalars;b++){RationalComplex[][] h=Qi.add(Qi.mul(Qi.transpose(x),hs.get(b+1)),Qi.mul(hs.get(b+1),x)),d=Qi.commutator(ds.get(b+1),x);for(int a=0;a<scalars;a++){h=Qi.add(h,Qi.scale(hs.get(a+1),s[a][b]));d=Qi.add(d,Qi.scale(ds.get(a+1),s[a][b]));}affine.add(Session121ActionSymmetry.flat(h));ops.add(Session121ActionSymmetry.flat(d));}
  out.put("odd-affine",Session121ActionSymmetry.concat(affine));out.put("scalar-kinetic",Session121ActionSymmetry.flat(Qi.add(Qi.mul(Qi.transpose(s),parents.kinetic()),Qi.mul(parents.kinetic(),s))));
  RationalComplex[] pv=Qi.zeros(monomials.size());for(int i=0;i<monomials.size();i++)for(int a=0;a<scalars;a++)for(int b=0;b<scalars;b++)pv[i]=pv[i].add(s[a][b].multiply(Qi.of(variations[a][b].coefficients().getOrDefault(monomials.get(i),Rational.ZERO))));out.put("scalar-potential",pv);
  out.put("operator-base",Session121ActionSymmetry.flat(Qi.commutator(ds.get(0),x)));out.put("operator-affine",Session121ActionSymmetry.concat(ops));out.put("real-structure",Session121ActionSymmetry.flat(Qi.sub(Qi.mul(real,Qi.conj(x)),Qi.mul(x,real))));out.put("pairing",Session121ActionSymmetry.flat(Qi.add(Qi.mul(Qi.adjoint(x),metric),Qi.mul(metric,x))));out.put("profile",Session121ActionSymmetry.flat(Qi.mul(Qi.sub(Qi.identity(fieldDimension),projector),Qi.mul(x,embedding))));return Collections.unmodifiableMap(out);
 }
 /** Maximal simultaneous kernel inside the supplied represented native Lie
  * algebra times ALL real scalar endomorphisms, never just inert scalars. */
 public static final class Restricted implements java.io.Serializable {
  public final Session121ActionLaws laws;
  public final ExactLieAlgebra candidate;
  public final int nativeDimension,scalars,parameterDimension,dimension,actionDimension,nativeImageDimension,scalarOnlyDimension;
  private final List<RationalComplex[][]> fields;
  private final Map<String,RationalComplex[][]> equationsByLaw;
  private final RationalComplex[][] equations,actionEquations,basis,actionBasis,nativeImage;
  private Restricted(Session121ActionLaws l,List<RationalComplex[][]> fs,ExactLieAlgebra lie){
   need(l!=null&&fs!=null&&lie!=null&&fs.size()==lie.dimension(),"actual represented native candidate");laws=l;candidate=lie;nativeDimension=fs.size();scalars=l.scalars;parameterDimension=nativeDimension+scalars*scalars;fields=Session107Operator.copy(fs);
   for(RationalComplex[][] x:fields)laws.pack(x,Qi.zero(scalars,scalars));
   for(int a=0;a<nativeDimension;a++)for(int b=0;b<nativeDimension;b++){Rational[] c=lie.bracket(a,b);RationalComplex[][] expected=Qi.zero(l.fieldDimension,l.fieldDimension);for(int k=0;k<nativeDimension;k++)if(c[k].signum()!=0)expected=Qi.add(expected,Qi.scale(fields.get(k),c[k]));need(Qi.equal(Qi.commutator(fields.get(a),fields.get(b)),expected),"actual candidate representation, not dimension-only Lie label");}
   // Same defects and exact row order, but never retain a dense coefficient
   // rectangle of freshly allocated zeros for every full-field law/column.
   Map<String,SortedMap<Integer,RationalComplex[]>> raw=new LinkedHashMap<>();
   for(int c=0;c<parameterDimension;c++)for(Map.Entry<String,RationalComplex[]> e:laws.defects(field(Qi.unit(parameterDimension,c)),scalar(Qi.unit(parameterDimension,c))).entrySet()){
    SortedMap<Integer,RationalComplex[]> a=raw.get(e.getKey());if(a==null){a=new TreeMap<>();raw.put(e.getKey(),a);}for(int row=0;row<e.getValue().length;row++)if(!Qi.isZero(e.getValue()[row])){RationalComplex[] values=a.get(row);if(values==null){values=Qi.zeros(parameterDimension);a.put(row,values);}values[c]=e.getValue()[row];}
   }
   Map<String,RationalComplex[][]> trimmed=new LinkedHashMap<>();for(Map.Entry<String,SortedMap<Integer,RationalComplex[]>> e:raw.entrySet())trimmed.put(e.getKey(),Session121ActionSymmetry.trim(e.getValue().values().toArray(new RationalComplex[e.getValue().size()][]),parameterDimension));equationsByLaw=Collections.unmodifiableMap(trimmed);
   equations=Session121ActionSymmetry.join(equationsByLaw,Session121ActionSymmetry.STRICT,parameterDimension);actionEquations=Session121ActionSymmetry.join(equationsByLaw,Session121ActionSymmetry.ACTION,parameterDimension);
   basis=Qi.columns(Qi.kernel(equations),parameterDimension);actionBasis=Qi.columns(Qi.kernel(actionEquations),parameterDimension);dimension=basis[0].length;actionDimension=actionBasis[0].length;
   if(nativeDimension==0){nativeImage=Qi.zero(0,0);nativeImageDimension=0;}else{RationalComplex[][] projection=Qi.zero(nativeDimension,dimension);for(int a=0;a<nativeDimension;a++)projection[a]=basis[a].clone();nativeImage=Qi.columns(Qi.image(projection),nativeDimension);nativeImageDimension=nativeImage[0].length;}scalarOnlyDimension=dimension-nativeImageDimension;
   checkClosed(basis,equations);checkClosed(actionBasis,actionEquations);
  }
  private void realCoordinates(RationalComplex[] u){need(u!=null&&u.length==parameterDimension,"complete native plus scalar coordinates");for(RationalComplex z:u)need(z!=null&&z.imaginary.signum()==0,"real joint Lie coordinates");}
  public RationalComplex[][] field(RationalComplex[] u){realCoordinates(u);RationalComplex[][] x=Qi.zero(laws.fieldDimension,laws.fieldDimension);for(int a=0;a<nativeDimension;a++)if(!Qi.isZero(u[a]))x=Qi.add(x,Qi.scale(fields.get(a),u[a]));return x;}
  public RationalComplex[][] scalar(RationalComplex[] u){realCoordinates(u);RationalComplex[][] s=Qi.zero(scalars,scalars);for(int a=0;a<scalars;a++)for(int b=0;b<scalars;b++)s[a][b]=u[nativeDimension+a*scalars+b];return s;}
  public RationalComplex[] bracket(RationalComplex[] u,RationalComplex[] v){realCoordinates(u);realCoordinates(v);RationalComplex[] out=Qi.zeros(parameterDimension);for(int a=0;a<nativeDimension;a++)if(!Qi.isZero(u[a]))for(int b=0;b<nativeDimension;b++)if(!Qi.isZero(v[b])){Rational[] c=candidate.bracket(a,b);for(int k=0;k<nativeDimension;k++)if(c[k].signum()!=0)out[k]=out[k].add(u[a].multiply(v[b]).multiply(Qi.of(c[k])));}RationalComplex[][] s=Qi.commutator(scalar(u),scalar(v));for(int a=0;a<scalars;a++)for(int b=0;b<scalars;b++)out[nativeDimension+a*scalars+b]=s[a][b];return out;}
  private void checkClosed(RationalComplex[][] k,RationalComplex[][] e){for(int a=0;a<k[0].length;a++)for(int b=0;b<k[0].length;b++){RationalComplex[] z=bracket(Qi.column(k,a),Qi.column(k,b));need(Qi.isZero(Qi.apply(e,z)),"full joint native/scalar kernel Lie closure without projection");need(Qi.equal(Qi.apply(k,Qi.solve(k,z)),z),"exact restricted bracket reconstruction");}}
  public RationalComplex[] coordinates(RationalComplex[] u){realCoordinates(u);need(Qi.isZero(Qi.apply(equations,u)),"incompatible joint generators reject, never project");return dimension==0?Qi.zeros(0):Qi.solve(basis,u);}
  /** Select already evaluated laws using the SAME exact kernel/bracket engine.
   * Used by the proved operator-completion six-law theorem, not a second solver. */
  public RationalComplex[][] equationsFor(String... keys){need(keys!=null&&keys.length>0,"nonempty explicit existing law selection");Set<String> used=new HashSet<>();for(String key:keys)need(equationsByLaw.containsKey(key)&&used.add(key),"known nonduplicate S121 laws");return Session121ActionSymmetry.join(equationsByLaw,keys,parameterDimension);}
  public RationalComplex[][] basisFor(String... keys){RationalComplex[][] e=equationsFor(keys),b=Qi.columns(Qi.kernel(e),parameterDimension);checkClosed(b,e);return b;}
  public RationalComplex[][] basis(){return Qi.copy(basis);}public RationalComplex[][] actionBasis(){return Qi.copy(actionBasis);}public RationalComplex[][] equations(){return Qi.copy(equations);}public RationalComplex[][] actionEquations(){return Qi.copy(actionEquations);}public RationalComplex[][] nativeImage(){return Qi.copy(nativeImage);}
  public RationalComplex[][] law(String key){need(equationsByLaw.containsKey(key),"existing S121 law name");return Qi.copy(equationsByLaw.get(key));}public Set<String> lawNames(){return equationsByLaw.keySet();}
 }
 public Restricted restrict(List<RationalComplex[][]> fields,ExactLieAlgebra lie){return new Restricted(this,fields,lie);}
}
