package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.calculus.MultivariatePolynomial;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact simultaneous LINEAR symmetries of the SAME specified S120 finite
 * affine odd-fermion / real-scalar action. No gauge group, particle list,
 * charge, multiplicity, vacuum, physical quotient or connection is input.
 * X is block-local on the entire off-shell coefficient carrier, S acts on
 * all supplied real scalars. The action-only kernel is deliberately distinct
 * from the strict D/J/pairing/profile-compatible kernel. Neither is a proof
 * of physical gauging, spacetime-local invariance, or source completeness. */
public final class Session121ActionSymmetry {
 private Session121ActionSymmetry() {}
 static final String[] ACTION={"odd-base","odd-affine","scalar-kinetic","scalar-potential"};
 static final String[] STRICT={"odd-base","odd-affine","scalar-kinetic","scalar-potential","operator-base","operator-affine","real-structure","pairing","profile"};
 public static final class Result implements java.io.Serializable {
  public final Session120ScalarActionRadical.Request parents;
  public final int labels,coefficientDimension,fieldDimension,scalars,ambientDimension,actionDimension,dimension,centerDimension,derivedDimension;
  public final String scope="SPECIFIED_FINITE_SAME_OBJECT_LINEAR_ISOTROPY; NOT_PHYSICAL_GAUGE_OR_SM_OR_GLOBAL_GROUP";
  public final String compactTypeCertificate;
  private final RationalComplex[][] actionEquations,equations,actionBasis,basis,gram,center,derived;
  private final Map<String,RationalComplex[][]> laws;
  private final List<RationalComplex[][]> hs,ds;
  private final RationalComplex[][] real,metric,embedding,projector;
  private final List<List<Integer>> potentialMonomials;
  private final MultivariatePolynomial[][] potentialVariations;
  private final RationalComplex[][][] brackets;
  private Result(Session120ScalarActionRadical.Request p){
   parents=p;labels=p.base.labels;coefficientDimension=p.base.coefficientDimension;fieldDimension=labels*coefficientDimension;scalars=p.scalars;ambientDimension=2*labels*coefficientDimension*coefficientDimension+scalars*scalars;
   hs=new ArrayList<>();ds=new ArrayList<>();List<Session120SourceFermionAction.Result> all=new ArrayList<>();all.add(p.base);all.addAll(p.interactions);
   for(Session120SourceFermionAction.Result a:all){hs.add(Session120SingularFermionDescent.full(a,1));RationalComplex[][] d=Qi.zero(fieldDimension,fieldDimension);for(int v=0;v<labels;v++)for(int w=0;w<labels;w++)Session120SingularFermionDescent.put(d,v*coefficientDimension,w*coefficientDimension,a.parents.operator(v,w));ds.add(d);}
   real=Qi.zero(fieldDimension,fieldDimension);metric=Qi.zero(fieldDimension,fieldDimension);embedding=Qi.zero(fieldDimension,p.base.profiles*coefficientDimension);RationalComplex[][] t=Qi.zero(p.base.profiles*coefficientDimension,fieldDimension),i=p.base.parents.source.parent.inclusion(),r=p.base.parents.source.parent.retraction();
   for(int v=0;v<labels;v++){Session120SingularFermionDescent.put(real,v*coefficientDimension,v*coefficientDimension,p.base.parents.real(v));Session120SingularFermionDescent.put(metric,v*coefficientDimension,v*coefficientDimension,p.base.parents.metric(v));for(int a=0;a<p.base.profiles;a++){Session120SingularFermionDescent.put(embedding,v*coefficientDimension,a*coefficientDimension,Qi.scale(p.base.parents.frame(v),i[v][a]));Session120SingularFermionDescent.put(t,a*coefficientDimension,v*coefficientDimension,Qi.scale(Session107Effective.inverse(p.base.parents.frame(v)),r[a][v]));}}
   projector=Qi.mul(embedding,t);
   potentialVariations=new MultivariatePolynomial[scalars][scalars];TreeSet<List<Integer>> powers=new TreeSet<>((a,b)->{for(int j=0;j<a.size();j++){int c=Integer.compare(a.get(j),b.get(j));if(c!=0)return c;}return 0;});
   for(int a=0;a<scalars;a++)for(int b=0;b<scalars;b++){potentialVariations[a][b]=p.potential.partials().get(a).multiply(MultivariatePolynomial.variable(scalars,b));powers.addAll(potentialVariations[a][b].coefficients().keySet());}
   List<List<Integer>> mons=new ArrayList<>();for(List<Integer> key:powers)mons.add(Collections.unmodifiableList(new ArrayList<>(key)));potentialMonomials=Collections.unmodifiableList(mons);
   Map<String,RationalComplex[][]> raw=new LinkedHashMap<>();
   for(int c=0;c<ambientDimension;c++){
    RationalComplex[] u=Qi.unit(ambientDimension,c);Map<String,RationalComplex[]> defects=defects(unpackFields(u),unpackScalars(u));
    for(Map.Entry<String,RationalComplex[]> entry:defects.entrySet()){RationalComplex[][] a=raw.get(entry.getKey());if(a==null){a=Qi.zero(entry.getValue().length,ambientDimension);raw.put(entry.getKey(),a);}for(int row=0;row<a.length;row++)a[row][c]=entry.getValue()[row];}
   }
   Map<String,RationalComplex[][]> trimmed=new LinkedHashMap<>();for(Map.Entry<String,RationalComplex[][]> e:raw.entrySet())trimmed.put(e.getKey(),trim(e.getValue(),ambientDimension));laws=Collections.unmodifiableMap(trimmed);
   actionEquations=join(laws,ACTION,ambientDimension);equations=join(laws,STRICT,ambientDimension);actionBasis=Qi.columns(Qi.kernel(actionEquations),ambientDimension);basis=Qi.columns(Qi.kernel(equations),ambientDimension);actionDimension=actionBasis[0].length;dimension=basis[0].length;
   brackets=new RationalComplex[dimension][dimension][];
   List<RationalComplex[]> commutators=new ArrayList<>();gram=Qi.zero(dimension,dimension);
   for(int a=0;a<dimension;a++)for(int b=0;b<dimension;b++){
    RationalComplex[] v=pack(Qi.commutator(fieldGenerator(a),fieldGenerator(b)),Qi.commutator(scalarGenerator(a),scalarGenerator(b)));need(Qi.isZero(Qi.apply(equations,v)),"computed same-object kernel must be Lie closed, no projection of failed generators");
    brackets[a][b]=Qi.solve(basis,v);need(Qi.isZero(Qi.sub(Qi.apply(basis,brackets[a][b]),v)),"exact bracket reconstruction");commutators.add(brackets[a][b]);
    RationalComplex tr=Qi.trace(Qi.mul(fieldGenerator(a),fieldGenerator(b))).add(Qi.trace(Qi.mul(scalarGenerator(a),scalarGenerator(b))));gram[a][b]=Qi.of(tr.real.negate());
   }
   for(int a=0;a<dimension;a++)for(int b=0;b<dimension;b++)for(int c=0;c<dimension;c++)for(int k=0;k<dimension;k++){
    RationalComplex z=Qi.ZERO;for(int j=0;j<dimension;j++){if(!Qi.isZero(brackets[b][c][j]))z=z.add(brackets[b][c][j].multiply(brackets[a][j][k]));if(!Qi.isZero(brackets[c][a][j]))z=z.add(brackets[c][a][j].multiply(brackets[b][j][k]));if(!Qi.isZero(brackets[a][b][j]))z=z.add(brackets[a][b][j].multiply(brackets[c][j][k]));}need(Qi.isZero(z),"exact Jacobi identity, not an assumed successful flag");
   }
   if(dimension==0){center=Qi.zero(0,0);derived=Qi.zero(0,0);centerDimension=0;derivedDimension=0;compactTypeCertificate="ZERO_ALGEBRA";}
   else {RationalComplex[][] ad=Qi.zero(dimension*dimension,dimension);for(int a=0;a<dimension;a++)for(int b=0;b<dimension;b++)for(int k=0;k<dimension;k++)ad[a*dimension+k][b]=brackets[a][b][k];center=Qi.columns(Qi.kernel(ad),dimension);centerDimension=center[0].length;derived=Qi.columns(Qi.image(Qi.columns(commutators,dimension)),dimension);derivedDimension=derived[0].length;
    for(int a=0;a<dimension;a++)for(int b=0;b<dimension;b++)for(int c=0;c<dimension;c++){RationalComplex z=Qi.ZERO;for(int j=0;j<dimension;j++)z=z.add(brackets[a][b][j].multiply(gram[j][c])).add(brackets[a][c][j].multiply(gram[b][j]));need(Qi.isZero(z),"trace-form ad invariance");}
    compactTypeCertificate=positive(gram)?"POSITIVE_DEFINITE_AD_INVARIANT_TRACE_FORM":"NOT_CERTIFIED_BY_TRACE_FORM";
   }
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  /** Ambient real coordinates: Re/Im of each local X entry, then real S. */
  public RationalComplex[][] unpackFields(RationalComplex[] u){need(u!=null&&u.length==ambientDimension,"all ambient real coordinates required");for(RationalComplex z:u)need(z!=null&&z.imaginary.signum()==0,"real Lie coordinates, not complexification");RationalComplex[][] x=Qi.zero(fieldDimension,fieldDimension);int k=0;for(int v=0;v<labels;v++)for(int i=0;i<coefficientDimension;i++)for(int j=0;j<coefficientDimension;j++){x[v*coefficientDimension+i][v*coefficientDimension+j]=new RationalComplex(u[k].real,u[k+1].real);k+=2;}return x;}
  public RationalComplex[][] unpackScalars(RationalComplex[] u){unpackFields(u);RationalComplex[][] s=Qi.zero(scalars,scalars);int k=2*labels*coefficientDimension*coefficientDimension;for(int i=0;i<scalars;i++)for(int j=0;j<scalars;j++)s[i][j]=u[k++];return s;}
  public RationalComplex[] pack(RationalComplex[][] x,RationalComplex[][] s){Session107TensorLaws.shape(x,fieldDimension,fieldDimension);Session107TensorLaws.shape(s,scalars,scalars);need(Qi.isRational(s),"real scalar generators");for(int i=0;i<fieldDimension;i++)for(int j=0;j<fieldDimension;j++)need(i/coefficientDimension==j/coefficientDimension||Qi.isZero(x[i][j]),"actual block-local field generator, no off-block projection");RationalComplex[] u=Qi.zeros(ambientDimension);int k=0;for(int v=0;v<labels;v++)for(int i=0;i<coefficientDimension;i++)for(int j=0;j<coefficientDimension;j++){RationalComplex z=x[v*coefficientDimension+i][v*coefficientDimension+j];u[k++]=Qi.of(z.real);u[k++]=Qi.of(z.imaginary);}for(int i=0;i<scalars;i++)for(int j=0;j<scalars;j++)u[k++]=s[i][j];return u;}
  public Map<String,RationalComplex[]> defects(RationalComplex[][] x,RationalComplex[][] s){pack(x,s);Map<String,RationalComplex[]> out=new LinkedHashMap<>();
   out.put("odd-base",flat(Qi.add(Qi.mul(Qi.transpose(x),hs.get(0)),Qi.mul(hs.get(0),x))));List<RationalComplex[]> affine=new ArrayList<>(),ops=new ArrayList<>();
   for(int b=0;b<scalars;b++){RationalComplex[][] h=Qi.add(Qi.mul(Qi.transpose(x),hs.get(b+1)),Qi.mul(hs.get(b+1),x)),d=Qi.commutator(ds.get(b+1),x);for(int a=0;a<scalars;a++){h=Qi.add(h,Qi.scale(hs.get(a+1),s[a][b]));d=Qi.add(d,Qi.scale(ds.get(a+1),s[a][b]));}affine.add(flat(h));ops.add(flat(d));}
   out.put("odd-affine",concat(affine));out.put("scalar-kinetic",flat(Qi.add(Qi.mul(Qi.transpose(s),parents.kinetic()),Qi.mul(parents.kinetic(),s))));
   RationalComplex[] pv=Qi.zeros(potentialMonomials.size());for(int i=0;i<potentialMonomials.size();i++)for(int a=0;a<scalars;a++)for(int b=0;b<scalars;b++)pv[i]=pv[i].add(s[a][b].multiply(Qi.of(potentialVariations[a][b].coefficients().getOrDefault(potentialMonomials.get(i),Rational.ZERO))));out.put("scalar-potential",pv);
   out.put("operator-base",flat(Qi.commutator(ds.get(0),x)));out.put("operator-affine",concat(ops));out.put("real-structure",flat(Qi.sub(Qi.mul(real,Qi.conj(x)),Qi.mul(x,real))));out.put("pairing",flat(Qi.add(Qi.mul(Qi.adjoint(x),metric),Qi.mul(metric,x))));out.put("profile",flat(Qi.mul(Qi.sub(Qi.identity(fieldDimension),projector),Qi.mul(x,embedding))));return Collections.unmodifiableMap(out);
  }
  public RationalComplex[][] fieldGenerator(int a){need(a>=0&&a<dimension,"actual derived basis index");return unpackFields(Qi.column(basis,a));}
  public RationalComplex[][] scalarGenerator(int a){need(a>=0&&a<dimension,"actual derived basis index");return unpackScalars(Qi.column(basis,a));}
  public RationalComplex[][] equations(){return Qi.copy(equations);}public RationalComplex[][] actionEquations(){return Qi.copy(actionEquations);}public RationalComplex[][] basis(){return Qi.copy(basis);}public RationalComplex[][] actionBasis(){return Qi.copy(actionBasis);}public RationalComplex[][] traceGram(){return Qi.copy(gram);}public RationalComplex[][] center(){return Qi.copy(center);}public RationalComplex[][] derived(){return Qi.copy(derived);}
  public RationalComplex[][] law(String name){need(laws.containsKey(name),"named computed compatibility law");return Qi.copy(laws.get(name));}public Set<String> lawNames(){return laws.keySet();}public List<List<Integer>> potentialMonomials(){return potentialMonomials;}
  public RationalComplex[] bracket(int a,int b){need(a>=0&&a<dimension&&b>=0&&b<dimension,"derived bracket indices");return brackets[a][b].clone();}
  public RationalComplex[] coordinates(RationalComplex[][] x,RationalComplex[][] s){RationalComplex[] u=pack(x,s);need(Qi.isZero(Qi.apply(equations,u)),"failed actual generators are rejected, never projected");if(dimension==0)return Qi.zeros(0);return Qi.solve(basis,u);}
 }
 static RationalComplex[] flat(RationalComplex[][] a){List<RationalComplex> out=new ArrayList<>();for(RationalComplex[] row:a)for(RationalComplex z:row){out.add(Qi.of(z.real));out.add(Qi.of(z.imaginary));}return out.toArray(new RationalComplex[0]);}
 static RationalComplex[] concat(List<RationalComplex[]> rows){int n=0;for(RationalComplex[] a:rows)n+=a.length;RationalComplex[] out=Qi.zeros(n);int k=0;for(RationalComplex[] a:rows)for(RationalComplex z:a)out[k++]=z;return out;}
 static RationalComplex[][] trim(RationalComplex[][] a,int cols){List<RationalComplex[]> rows=new ArrayList<>();for(RationalComplex[] row:a)if(!Qi.isZero(row))rows.add(row.clone());return rows.toArray(new RationalComplex[rows.size()][]);}
 static RationalComplex[][] join(Map<String,RationalComplex[][]> laws,String[] keys,int columns){List<RationalComplex[]> rows=new ArrayList<>();for(String key:keys)for(RationalComplex[] row:laws.get(key))rows.add(row.clone());if(rows.isEmpty())rows.add(Qi.zeros(columns));return rows.toArray(new RationalComplex[rows.size()][]);}
 static boolean positive(RationalComplex[][] a){if(a.length==0)return true;if(!Qi.isRational(a)||!Qi.equal(a,Qi.transpose(a)))return false;RationalComplex[][] b=Qi.copy(a);for(int k=0;k<b.length;k++){if(b[k][k].real.signum()<=0)return false;for(int i=k+1;i<b.length;i++)for(int j=k+1;j<b.length;j++)b[i][j]=b[i][j].subtract(b[i][k].multiply(b[k][j]).divide(b[k][k]));}return true;}
 public static Result construct(Session120ScalarActionRadical.Request p){need(p!=null&&p.valid(),"actual SAME full finite affine-action parents");return new Result(p);}
}
