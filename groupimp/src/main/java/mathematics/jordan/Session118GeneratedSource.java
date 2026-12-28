package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual cyclic source module Hom(span{p_v},S+), not a physical admission axiom.
 * Source state, action, row relations and quadratic moments determine every map.
 * No external multiplicity, desired rank, family identification or scalar flag. */
public final class Session118GeneratedSource {
 private Session118GeneratedSource(){}
 public static final class Request implements java.io.Serializable {
  public final Session109SourceMultiplicity.Cochains source;
  public final Session110Polarization.Result polarization;
  public Request(Session109SourceMultiplicity.Cochains s,Session110Polarization.Result p){need(s!=null&&s.valid()&&p!=null&&p.valid()&&s.parent==p.parent,"identical native source/polarization parents");source=s;polarization=p;}
  public boolean valid(){return source.valid()&&polarization.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int vertices,familyRank,momentRank;
  public final String scope="ACTUAL_SOURCE_ACTION_CYCLIC_MODULE_AND_COEFFICIENT_IMAGE; NOT_PHYSICAL_ELIGIBILITY_OR_UNIFORM_THREE";
  private final int[] pivots;private final RationalComplex[][] labels,inclusion,retraction,constraint,relations,span,spanRetraction,moments,momentKernel,momentImage,quadrics;
  private final int[][] symmetricPairs;
  private Result(Request q){
   parents=q;vertices=q.source.multiplicity;Session85Complex.Cx cx=Session91Base.cxs().get(q.source.parent.parents.complex);List<RationalComplex[]> points=new ArrayList<>();for(Session85Complex.Vertex v:cx.V)points.add(Session88Clifford.even(v.p));labels=q.source.coordinates(points);
   RationalComplex[][] echelon=Qi.copy(labels);List<Integer> pv=Qi.rref(echelon);familyRank=pv.size();need(familyRank>0,"actual source has nonzero labels");pivots=new int[familyRank];RationalComplex[][] rows=Qi.zero(familyRank,vertices);for(int s=0;s<familyRank;s++){pivots[s]=pv.get(s);rows[s]=echelon[s].clone();}
   inclusion=Qi.transpose(rows);retraction=Qi.zero(familyRank,vertices);for(int s=0;s<familyRank;s++)retraction[s][pivots[s]]=Qi.ONE;constraint=Qi.sub(Qi.identity(vertices),Qi.mul(inclusion,retraction));relations=Qi.columns(Qi.kernel(labels),vertices);
   span=Qi.mul(labels,Qi.transpose(retraction));spanRetraction=Qi.mul(Session88Clifford.inverse(Qi.mul(Qi.adjoint(span),span)),Qi.adjoint(span));
   int z=familyRank*(familyRank+1)/2;symmetricPairs=new int[z][2];moments=Qi.zero(z,vertices);int k=0;for(int i=0;i<familyRank;i++)for(int j=i;j<familyRank;j++){symmetricPairs[k]=new int[]{i,j};for(int v=0;v<vertices;v++)moments[k][v]=inclusion[v][i].multiply(inclusion[v][j]);k++;}
   momentRank=Qi.rank(moments);momentKernel=Qi.columns(Qi.kernel(moments),vertices);momentImage=Qi.columns(Qi.image(moments),z);quadrics=Qi.zero(10,z);List<RationalComplex[][]> bs=q.polarization.tensor.coefficients();for(int a=0;a<10;a++){RationalComplex[][] b=Qi.mul(Qi.transpose(span),Qi.mul(bs.get(a),span));for(int t=0;t<z;t++){int i=symmetricPairs[t][0],j=symmetricPairs[t][1];quadrics[a][t]=b[i][j].multiply(Qi.of(i==j?1:2,0));}}
  }
  public boolean valid(){return parents.valid();}
  public int[] pivotVertices(){return pivots.clone();}public int[][] symmetricPairs(){int[][] a=new int[symmetricPairs.length][];for(int i=0;i<a.length;i++)a[i]=symmetricPairs[i].clone();return a;}
  public RationalComplex[][] labels(){return Qi.copy(labels);}public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}public RationalComplex[][] retraction(){return Qi.copy(retraction);}public RationalComplex[][] constraint(){return Qi.copy(constraint);}public RationalComplex[][] relations(){return Qi.copy(relations);}
  public RationalComplex[][] span(){return Qi.copy(span);}public RationalComplex[][] spanRetraction(){return Qi.copy(spanRetraction);}public RationalComplex[][] moments(){return Qi.copy(moments);}public RationalComplex[][] momentKernel(){return Qi.copy(momentKernel);}public RationalComplex[][] momentImage(){return Qi.copy(momentImage);}public RationalComplex[][] quadrics(){return Qi.copy(quadrics);}
  public List<RationalComplex[]> evaluate(RationalComplex[][] c){Session107TensorLaws.shape(c,16,familyRank);return parents.source.reconstruct(Qi.mul(c,Qi.transpose(inclusion)));}
  public RationalComplex[][] inverse(List<RationalComplex[]> section){RationalComplex[][] x=parents.source.coordinates(section);need(Qi.isZero(Qi.mul(x,Qi.transpose(constraint))),"actual source-generated module, not all raw sections");return Qi.mul(x,Qi.transpose(retraction));}
  /** Derived representative in the existing faithful matrix image of U(spin10).
   * This auxiliary section is not asserted natural or a physical source operator. */
  public RationalComplex[][] operatorLift(RationalComplex[][] c){Session107TensorLaws.shape(c,16,familyRank);return Qi.mul(c,spanRetraction);}
  public List<RationalComplex[]> actOnSeed(RationalComplex[][] a){Session107TensorLaws.shape(a,16,16);return parents.source.reconstruct(Qi.mul(a,labels));}
  public RationalComplex[] unitDefect(){RationalComplex[] one=Qi.zeros(vertices);Arrays.fill(one,Qi.ONE);return Qi.apply(constraint,one);}
  public RationalComplex[] productDefect(RationalComplex[] a,RationalComplex[] b){need(a!=null&&b!=null&&a.length==familyRank&&b.length==familyRank,"actual generated family profile coordinates");for(int i=0;i<familyRank;i++)need(a[i]!=null&&b[i]!=null,"exact generated profile coefficients");RationalComplex[] x=Qi.apply(inclusion,a),y=Qi.apply(inclusion,b),z=Qi.zeros(vertices);for(int v=0;v<vertices;v++)z[v]=x[v].multiply(y[v]);return Qi.apply(constraint,z);}
  public Session117FoldDescent.Mode includeZero(Session117FoldDescent.Result fold,RationalComplex[][][] c){sameFold(fold);need(c!=null&&c.length==fold.zeroSpinDimension(),"computed normal-zero spin rows, including empty domain");RationalComplex[][][] out=new RationalComplex[c.length][][];for(int s=0;s<c.length;s++)out[s]=parents.source.coordinates(evaluate(c[s]));return fold.includeZero(out);}
  public RationalComplex[][][] extractZero(Session117FoldDescent.Result fold,Session117FoldDescent.Mode x){sameFold(fold);RationalComplex[][][] a=fold.extractZero(x),out=new RationalComplex[a.length][][];for(int s=0;s<a.length;s++)out[s]=inverse(parents.source.reconstruct(a[s]));return out;}
  private void sameFold(Session117FoldDescent.Result f){need(f!=null&&f.valid()&&f.parents.source==parents.source,"identical actual source/fold parents");}
  public List<List<List<RationalComplex[]>>> splitZero(Session114SourceSections.Result sectors,Session117FoldDescent.Result f,Session117FoldDescent.Mode x){extractZero(f,x);need(sectors!=null&&sectors.valid()&&sectors.parents.source==parents.source,"identical marked sector source");return f.splitZero(sectors,x);}
  /** Minimal module of the SAME seed under the marked GSM algebra, not the
   * restriction of its larger Spin-generated module. Empty sectors are retained. */
  public SectorSeed sectorSeed(Session114SourceSections.Result sectors,int b){need(sectors!=null&&sectors.valid()&&sectors.parents.source==parents.source&&b>=0&&b<sectors.parents.pair.branches.size(),"identical actual marked source and existing branch");return new SectorSeed(this,sectors,b);}
  public Coefficients coefficients(RationalComplex[][] raw){Session107TensorLaws.shape(raw,vertices,10);return new Coefficients(this,raw);}
  public Arrow arrowTo(Result target,Session109SourceMultiplicity.Restriction f){need(target!=null&&target.valid()&&f!=null&&f.valid()&&f.parents.from==parents.source&&f.parents.to==target.parents.source,"actual source-generated arrow endpoints, not supplied B");return new Arrow(this,target,f);}
 }
 public static final class SectorSeed implements java.io.Serializable {
  public final Result parent;public final Session114SourceSections.Result sectors;public final int branch,dimension,multiplicity;
  private final RationalComplex[][] projected,inclusion,retraction,constraint;
  private SectorSeed(Result p,Session114SourceSections.Result s,int b){parent=p;sectors=s;branch=b;Session114SourcePairStandardModel.Branch br=s.parents.pair.branches.get(b);dimension=br.dimension;projected=Qi.mul(br.projection(),p.labels);RationalComplex[][] e=Qi.copy(projected);List<Integer> piv=Qi.rref(e);multiplicity=piv.size();inclusion=Qi.zero(p.vertices,multiplicity);retraction=Qi.zero(multiplicity,p.vertices);for(int i=0;i<multiplicity;i++){retraction[i][piv.get(i)]=Qi.ONE;for(int v=0;v<p.vertices;v++)inclusion[v][i]=e[i][v];}constraint=multiplicity==0?Qi.identity(p.vertices):Qi.sub(Qi.identity(p.vertices),Qi.mul(inclusion,retraction));}
  public RationalComplex[][] projectedSeed(){return Qi.copy(projected);}public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}public RationalComplex[][] retraction(){return Qi.copy(retraction);}public RationalComplex[][] constraint(){return Qi.copy(constraint);}
  public List<RationalComplex[]> evaluate(RationalComplex[][] c){Session107TensorLaws.shape(c,dimension,multiplicity);RationalComplex[][] raw=multiplicity==0?Qi.zero(dimension,parent.vertices):Qi.mul(c,Qi.transpose(inclusion));return parent.parents.source.reconstruct(Qi.mul(sectors.parents.pair.branches.get(branch).inclusion(),raw));}
  public RationalComplex[][] inverse(List<RationalComplex[]> section){RationalComplex[][] raw=parent.parents.source.coordinates(section);Session114SourcePairStandardModel.Branch br=sectors.parents.pair.branches.get(branch);RationalComplex[][] c=Qi.mul(br.projection(),raw);need(Qi.equal(Qi.mul(br.inclusion(),c),raw)&&Qi.isZero(Qi.mul(c,Qi.transpose(constraint))),"actual marked cyclic-seed sector, including zero domain");return multiplicity==0?Qi.zero(dimension,0):Qi.mul(c,Qi.transpose(retraction));}
 }
 public static final class Arrow implements java.io.Serializable {
  public final Result from,to;public final Session109SourceMultiplicity.Restriction sourceArrow;private final RationalComplex[][] family,kernel;
  private Arrow(Result f,Result t,Session109SourceMultiplicity.Restriction a){from=f;to=t;sourceArrow=a;family=Qi.mul(f.retraction,Qi.mul(a.multiplicityMap(),t.inclusion));kernel=Qi.columns(Qi.kernel(family),t.familyRank);}
  public RationalComplex[][] familyMap(){return Qi.copy(family);}public RationalComplex[][] kernel(){return Qi.copy(kernel);}
  public RationalComplex[][] pullback(RationalComplex[][] c){Session107TensorLaws.shape(c,16,to.familyRank);return Qi.mul(c,Qi.transpose(family));}
  public Arrow then(Arrow next){need(next!=null&&to==next.from,"identical generated middle parent");int[] f=sourceArrow.parents.vertices(),g=next.sourceArrow.parents.vertices(),h=new int[f.length];for(int i=0;i<h.length;i++)h[i]=g[f[i]];return from.arrowTo(next.to,Session109SourceMultiplicity.restrict(new Session109SourceMultiplicity.RestrictionRequest(from.parents.source,next.to.parents.source,h)));}
 }
 public static final class Coefficients implements java.io.Serializable {
  public final Result parent;private final RationalComplex[][] raw,symmetric;
  private Coefficients(Result p,RationalComplex[][] x){parent=p;raw=Qi.copy(x);symmetric=Qi.mul(p.moments,x);}
  public RationalComplex[][] raw(){return Qi.copy(raw);}public RationalComplex[][] symmetricCoordinates(){return Qi.copy(symmetric);}
  public RationalComplex[][] familyMatrix(int a){need(a>=0&&a<10,"actual vector-dual coordinate");RationalComplex[][] y=Qi.zero(parent.familyRank,parent.familyRank);for(int k=0;k<parent.symmetricPairs.length;k++){int i=parent.symmetricPairs[k][0],j=parent.symmetricPairs[k][1];y[i][j]=y[j][i]=symmetric[k][a];}return y;}
  /** Factored full odd operator: never materializes a new dense32r carrier. */
  public RationalComplex[][] oddBlock(Session117FoldDescent.Result fold,int s,int t){parent.sameFold(fold);need(s>=0&&s<parent.familyRank&&t>=0&&t<parent.familyRank,"computed generated family block");RationalComplex[] ell=Qi.zeros(10);for(int a=0;a<10;a++)ell[a]=familyMatrix(a)[s][t];return fold.polarization(parent.parents.polarization).oddForm(ell);}
  public Coefficients push(Arrow f){need(f!=null&&f.from==parent,"identical actual generated coefficient arrow");return f.to.coefficients(Qi.mul(Qi.transpose(f.sourceArrow.multiplicityMap()),raw));}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual source label section and native action/polarization request");return new Result(q);}
}
