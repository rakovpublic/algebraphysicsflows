package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Projective and pure-spinor tangents at the actual source labels. No scalar admission. */
public final class Session124SourceTangent {
 private Session124SourceTangent(){}
 public enum Kind { PROJECTIVE, PURE_SPINOR }
 public static final class Result implements java.io.Serializable {
  public final Session123SourceProjectorOperators.Result source;
  private final RationalComplex[][] labels, include, retract;
  private final Session110Normal.Bundle normal;
  private final List<RationalComplex[][]> projectors, pure, pureEquations, generators;
  private Result(Session123SourceProjectorOperators.Result s){
   source=s;labels=s.parents.labels();include=s.parents.parents.inclusion();retract=s.parents.parents.retraction();
   need(Qi.equal(Qi.mul(retract,include),Qi.identity(s.parents.seedRank)),"actual split coefficient profile");
   projectors=s.projectors();pure=new ArrayList<>();pureEquations=new ArrayList<>();generators=Session122NativeIsotropy.ambientGenerators(s.parents);
   normal=Session110Normal.bundle(s.parents.parents.parents.polarization);
   for(int v=0;v<s.vertices;v++){
    Session110Normal.Result fibre=normal.vertices.get(v);
    RationalComplex[][] h=Qi.sub(Qi.identity(s.spinDimension),projectors.get(v));
    RationalComplex[] p=Qi.column(labels,v);need(Qi.equal(p,fibre.parents.point()),"identical coefficient and Peirce spinor label");
    RationalComplex[][] b=Qi.columns(Qi.image(Qi.mul(h,fibre.halfProjector())),s.spinDimension);
    List<RationalComplex[]> orbit=new ArrayList<>();for(RationalComplex[][] x:generators)orbit.add(Qi.apply(h,Qi.apply(x,p)));
    need(Session122NativeIsotropy.same(b,Qi.columns(Qi.image(Qi.columns(orbit,s.spinDimension)),s.spinDimension)),"actual horizontalized Peirce half equals the pure projective orbit tangent");
    pure.add(b);pureEquations.add(Qi.columns(Qi.kernel(Qi.transpose(b)),s.spinDimension));
   }
  }
  public boolean valid(){return source!=null&&source.valid();}
  public Session110Normal.Bundle normal(){return normal;}
  private void vertex(int v){need(v>=0&&v<source.vertices,"actual source vertex");}
  public RationalComplex[][] fibre(int v,Kind kind){
   vertex(v);need(kind!=null,"explicit tangent kind");
   return kind==Kind.PURE_SPINOR?Qi.copy(pure.get(v)):Qi.columns(Qi.kernel(projectors.get(v)),source.spinDimension);
  }
  public RationalComplex[] horizontal(int v,RationalComplex[] variation){
   vertex(v);need(variation!=null&&variation.length==source.spinDimension,"actual spinor variation");
   for(RationalComplex z:variation)need(z!=null,"exact spinor variation");
   return Qi.apply(Qi.sub(Qi.identity(source.spinDimension),projectors.get(v)),variation);
  }
  public RationalComplex[][] differential(int v,RationalComplex[] variation){
   RationalComplex[][] u=Qi.columns(Collections.singletonList(horizontal(v,variation)),source.spinDimension);
   RationalComplex[][] p=Qi.columns(Collections.singletonList(Qi.column(labels,v)),source.spinDimension);
   RationalComplex[][] a=Qi.mul(u,Qi.adjoint(p));
   return Qi.scale(Qi.add(a,Qi.adjoint(a)),Qi.ONE.divide(Qi.mul(Qi.adjoint(p),p)[0][0]));
  }
  /** Columns of C in the actual S118 split coordinates, flattened spin-major. */
  public RationalComplex[][] profileBasis(Kind kind){
   need(kind!=null,"explicit tangent kind");int q=source.spinDimension,n=source.vertices,r=source.parents.seedRank;
   int rows=0;for(int v=0;v<n;v++)rows+=normals(v,kind)[0].length;
   RationalComplex[][] a=Qi.zero(rows,q*r);int k=0;
   for(int v=0;v<n;v++){
    RationalComplex[][] b=normals(v,kind);
    for(int h=0;h<b[0].length;h++,k++)for(int i=0;i<q;i++)for(int j=0;j<r;j++)a[k][i*r+j]=b[i][h].multiply(include[v][j]);
   }
   return Qi.columns(Qi.kernel(a),q*r);
  }
  private RationalComplex[][] normals(int v,Kind kind){
   return kind==Kind.PURE_SPINOR?pureEquations.get(v):Qi.conj(Qi.columns(Collections.singletonList(Qi.column(labels,v)),source.spinDimension));
  }
  public boolean admits(RationalComplex[][] u,Kind kind,boolean profile){
   need(kind!=null,"explicit tangent kind");Session107TensorLaws.shape(u,source.spinDimension,source.vertices);
   if(profile&&!Qi.equal(u,Qi.mul(Qi.mul(u,Qi.transpose(retract)),Qi.transpose(include))))return false;
   for(int v=0;v<source.vertices;v++)if(!Qi.isZero(Qi.apply(Qi.transpose(normals(v,kind)),Qi.column(u,v))))return false;
   return true;
  }
  /** Exact representation on full horizontal tuples, or the compatible profile if requested. */
  public RationalComplex[][] act(int generator,RationalComplex[][] u,Kind kind,boolean profile){
   need(admits(u,kind,profile),"off-tangent or off-profile input; do not project");
   RationalComplex[][] x=source.parents.generator(generator),a=Qi.mul(x,u),phase=source.parents.phases();
   for(int v=0;v<source.vertices;v++)for(int i=0;i<a.length;i++)a[i][v]=a[i][v].subtract(Qi.I.multiply(phase[v][generator]).multiply(u[i][v]));
   need(admits(a,kind,profile),"actual tangent/profile representation has no leakage");return a;
  }
  /** Orbit velocity for the marked chain, not an endomorphism action at a moving basepoint. */
  public RationalComplex[][] markedVelocity(Session122NativeIsotropy.EdgeComparison edge,int generator){
   need(edge!=null&&edge.valid()&&edge.parents.source==source.parents,"identical marked/raw source parent");
   RationalComplex[][] b=edge.markedBasis();need(generator>=0&&generator<b[0].length,"actual marked generator");
   RationalComplex[][] x=Qi.zero(source.spinDimension,source.spinDimension);
   for(int k=0;k<generators.size();k++)if(!b[k][generator].equals(Qi.ZERO))x=Qi.add(x,Qi.scale(generators.get(k),b[k][generator]));
   List<RationalComplex[]> u=new ArrayList<>();for(int v=0;v<source.vertices;v++)u.add(horizontal(v,Qi.apply(x,Qi.column(labels,v))));
   return Qi.columns(u,source.spinDimension);
  }
 }
 public static Result construct(Session123SourceProjectorOperators.Result s){need(s!=null&&s.valid(),"actual source projector parent");return new Result(s);}
 public static final class ArrowRequest implements java.io.Serializable {
  public final Result from,to;public final Session122NativeIsotropy.Arrow nativeArrow;
  public ArrowRequest(Result f,Result t,Session122NativeIsotropy.Arrow a){
   need(f!=null&&t!=null&&f.valid()&&t.valid()&&a!=null&&a.valid()&&a.parents.from==f.source.parents&&a.parents.to==t.source.parents,"identical native tangent arrow endpoints");from=f;to=t;nativeArrow=a;
  }
  public boolean valid(){return from.valid()&&to.valid()&&nativeArrow.valid();}
 }
 public static final class Arrow implements java.io.Serializable {
  public final ArrowRequest parents;private final RationalComplex[][] pull;
  private Arrow(ArrowRequest p){
   parents=p;pull=Qi.transpose(p.nativeArrow.parents.arrow.sourceArrow.multiplicityMap());
   need(Qi.equal(Qi.mul(p.to.labels,pull),p.from.labels),"actual arrow preserves spinor labels, not just dimensions");
   need(Qi.equal(Qi.mul(Qi.transpose(p.to.include),pull),Qi.mul(p.nativeArrow.seedMap(),Qi.transpose(p.from.include))),"actual split profile square");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] labelPullback(){return Qi.copy(pull);}
  /** Exact coefficient push; a single arrow does not choose object-level weights. */
  public RationalComplex[] pushWeights(RationalComplex[] w){
   need(w!=null&&w.length==parents.from.source.vertices,"one weight per actual source label");
   for(RationalComplex z:w)need(z!=null&&z.imaginary.signum()==0&&z.real.signum()>=0,"nonnegative real moment weights");
   return Qi.apply(pull,w);
  }
  /** A nonzero vector orthogonal to all from-labels but not to all to-labels, or zero.
   * Certifies impossibility of fixed-base positive target moment naturality if present. */
  public RationalComplex[] strictSupportWitness(){
   Session118GeneratedSource.Result f=parents.from.source.parents.parents;
   RationalComplex[][] h=Qi.sub(Qi.identity(parents.from.source.spinDimension),Qi.mul(f.span(),f.spanRetraction()));
   for(int v=0;v<parents.to.source.vertices;v++){
    RationalComplex[] w=Qi.apply(h,Qi.column(parents.to.labels,v));if(!Qi.isZero(w))return w;
   }
   return Qi.zeros(h.length);
  }
  public RationalComplex[][] pullback(RationalComplex[][] u,Kind kind,boolean profile){
   need(parents.to.admits(u,kind,profile),"target tangent/profile required");RationalComplex[][] a=Qi.mul(u,pull);
   need(parents.from.admits(a,kind,profile),"source tangent/profile square");return a;
  }
 }
 public static Arrow transport(ArrowRequest p){need(p!=null&&p.valid(),"actual tangent arrow request");return new Arrow(p);}
}
