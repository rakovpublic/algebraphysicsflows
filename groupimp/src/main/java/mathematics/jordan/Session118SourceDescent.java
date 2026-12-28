package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual source-ARROW image, kernel-pair constraint and odd coefficient maps.
 * No physical admission, desired-rank input, selected SM family or scalar law.
 * See IMG/MOR/ALG/ODD/IDEAL/NAT118 in the canonical proof. */
public final class Session118SourceDescent {
 private Session118SourceDescent(){}
 public static final class Request implements java.io.Serializable {
  public final Session109SourceMultiplicity.Restriction arrow;
  public final Session117FoldDescent.Result fromFold,toFold;
  public final Session110Polarization.Result polarization;
  public Request(Session109SourceMultiplicity.Restriction a,Session117FoldDescent.Result f,Session117FoldDescent.Result t,Session110Polarization.Result p){
   need(a!=null&&a.valid()&&f!=null&&f.valid()&&t!=null&&t.valid()&&p!=null&&p.valid(),"actual source restriction/fold/polarization parents");
   need(a.parents.from==f.parents.source&&a.parents.to==t.parents.source&&p.parent==a.parents.from.parent,"identical actual source-incidence/cochain endpoints");
   need(f.parents.weyl==t.parents.weyl&&f.parents.orientation==t.parents.orientation&&f.parents.spinStructure==t.parents.spinStructure&&f.parents.radius.equals(t.parents.radius),"identical ordinarySpin and fold equipment at both source endpoints");
   arrow=a;fromFold=f;toFold=t;polarization=p;
  }
  public boolean valid(){return arrow.valid()&&fromFold.valid()&&toFold.valid()&&polarization.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final int sourceVertices,targetVertices,factorDimension,coefficientRank,coefficientKernelDimension;
  public final String scope="SOURCE_ARROW_RELATIVE_ALGEBRAIC_IMAGE_AND_ODD_COEFFICIENT_MAP; NOT_PHYSICAL_ELIGIBILITY_RANK3_COMMON_B_OR_SCALAR_SPECIES";
  private final int[] support,fibre,sizes;
  private final RationalComplex[][] quotient,extension,inclusion,retraction,constraint;
  private final Session117FoldDescent.ChargeTensor charge;
  private Result(Request q){
   parents=q;sourceVertices=q.arrow.parents.from.multiplicity;targetVertices=q.arrow.parents.to.multiplicity;
   int[] f=q.arrow.parents.vertices();SortedSet<Integer> used=new TreeSet<>();for(int v:f)used.add(v);
   factorDimension=used.size();support=new int[factorDimension];int k=0;for(int v:used)support[k++]=v;
   fibre=new int[sourceVertices];sizes=new int[factorDimension];for(int x=0;x<f.length;x++){fibre[x]=Arrays.binarySearch(support,f[x]);sizes[fibre[x]]++;}
   quotient=Qi.zero(factorDimension,targetVertices);extension=Qi.zero(targetVertices,factorDimension);inclusion=Qi.zero(sourceVertices,factorDimension);retraction=Qi.zero(factorDimension,sourceVertices);
   for(int s=0;s<factorDimension;s++){quotient[s][support[s]]=Qi.ONE;extension[support[s]][s]=Qi.ONE;}
   for(int x=0;x<sourceVertices;x++){inclusion[x][fibre[x]]=Qi.ONE;retraction[fibre[x]][x]=Qi.of(Rational.of(1,sizes[fibre[x]]));}
   constraint=Qi.sub(Qi.identity(sourceVertices),Qi.mul(inclusion,retraction));
   coefficientRank=10*factorDimension;coefficientKernelDimension=10*(sourceVertices-factorDimension);
   charge=q.fromFold.polarization(q.polarization);
  }
  public boolean valid(){return parents.valid();}
  public int[] support(){return support.clone();}public int[] fibre(){return fibre.clone();}public int[] fibreSizes(){return sizes.clone();}
  public RationalComplex[][] quotient(){return Qi.copy(quotient);}public RationalComplex[][] extension(){return Qi.copy(extension);}
  public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}public RationalComplex[][] retraction(){return Qi.copy(retraction);}
  public RationalComplex[][] constraint(){return Qi.copy(constraint);}
  private void scalar(RationalComplex[] a,int n){need(a!=null&&a.length==n,"actual source/factor scalar domain");for(RationalComplex z:a)need(z!=null,"exact Gaussian coefficients");}
  public RationalComplex[] include(RationalComplex[] a){scalar(a,factorDimension);return Qi.apply(inclusion,a);}
  public RationalComplex[] extract(RationalComplex[] a){scalar(a,sourceVertices);need(Qi.isZero(Qi.apply(constraint,a)),"source function satisfies actual kernel-pair constraint");return Qi.apply(retraction,a);}
  public RationalComplex[] quotient(RationalComplex[] a){scalar(a,targetVertices);return Qi.apply(quotient,a);}
  public RationalComplex[] multiply(RationalComplex[] a,RationalComplex[] b){scalar(a,factorDimension);scalar(b,factorDimension);RationalComplex[] c=Qi.zeros(factorDimension);for(int s=0;s<c.length;s++)c[s]=a[s].multiply(b[s]);return c;}
  /** Exact failure of the counting splitting to preserve products on RAW inputs. */
  public RationalComplex[] multiplicationDefect(RationalComplex[] a,RationalComplex[] b){scalar(a,sourceVertices);scalar(b,sourceVertices);RationalComplex[] ab=Qi.zeros(sourceVertices);for(int x=0;x<ab.length;x++)ab[x]=a[x].multiply(b[x]);return Qi.sub(Qi.apply(retraction,ab),multiply(Qi.apply(retraction,a),Qi.apply(retraction,b)));}
  /** ev:W tensor C^S -> ker(1_W tensor D), in existing 16-by-vertex coordinates. */
  public List<RationalComplex[]> evaluate(RationalComplex[][] coordinates){Session107TensorLaws.shape(coordinates,16,factorDimension);return parents.arrow.parents.from.reconstruct(Qi.mul(coordinates,Qi.transpose(inclusion)));}
  public RationalComplex[][] inverse(List<RationalComplex[]> section){RationalComplex[][] a=parents.arrow.parents.from.coordinates(section);need(Qi.isZero(Qi.mul(a,Qi.transpose(constraint))),"actual admitted algebraic image required, not all raw matter");return Qi.mul(a,Qi.transpose(retraction));}
  /** Full source restriction factored through its actual quotient and image. */
  public List<RationalComplex[]> pullback(List<RationalComplex[]> section){RationalComplex[][] a=parents.arrow.parents.to.coordinates(section);return evaluate(Qi.mul(a,Qi.transpose(quotient)));}
  public Session117FoldDescent.Mode includeZero(RationalComplex[][][] coordinates){need(coordinates!=null&&coordinates.length==parents.fromFold.zeroSpinDimension(),"actual computed zero-spin rows, including empty antiperiodic case");RationalComplex[][][] c=new RationalComplex[coordinates.length][][];for(int s=0;s<c.length;s++)c[s]=parents.arrow.parents.from.coordinates(evaluate(coordinates[s]));return parents.fromFold.includeZero(c);}
  public RationalComplex[][][] extractZero(Session117FoldDescent.Mode x){RationalComplex[][][] c=parents.fromFold.extractZero(x),out=new RationalComplex[c.length][][];for(int s=0;s<c.length;s++)out[s]=inverse(parents.arrow.parents.from.reconstruct(c[s]));return out;}
  public List<List<List<RationalComplex[]>>> splitZero(Session114SourceSections.Result sectors,Session117FoldDescent.Mode x){extractZero(x);return parents.fromFold.splitZero(sectors,x);}
  /** Actual finite dual of I, separately in all ten native vector-DUAL coordinates.
   * This is not a physical integration measure or selected scalar coefficient law. */
  public Coefficients coefficients(RationalComplex[][] dualBySourceVertex){Session107TensorLaws.shape(dualBySourceVertex,sourceVertices,10);return new Coefficients(this,dualBySourceVertex);}
  /** Ordered f:X->Y, g:Y->Z; uses existing actual source-map validation, no path engine. */
  public Result then(Result next){need(next!=null&&next.valid()&&parents.arrow.parents.to==next.parents.arrow.parents.from&&parents.toFold==next.parents.fromFold,"identical actual middle source and fold parents");int[] f=parents.arrow.parents.vertices(),g=next.parents.arrow.parents.vertices(),h=new int[f.length];for(int x=0;x<h.length;x++)h[x]=g[f[x]];Session109SourceMultiplicity.Restriction a=Session109SourceMultiplicity.restrict(new Session109SourceMultiplicity.RestrictionRequest(parents.arrow.parents.from,next.parents.arrow.parents.to,h));return construct(new Request(a,parents.fromFold,next.parents.toFold,parents.polarization));}
 }
 public static final class Coefficients implements java.io.Serializable {
  public final Result parent;
  private final RationalComplex[][] raw,reduced;
  private Coefficients(Result p,RationalComplex[][] c){parent=p;raw=Qi.copy(c);reduced=Qi.mul(Qi.transpose(p.inclusion),c);}
  public RationalComplex[][] raw(){return Qi.copy(raw);}public RationalComplex[][] reduced(){return Qi.copy(reduced);}
  public RationalComplex[][] familyMatrix(int a){need(a>=0&&a<10,"native vector-dual coordinate");RationalComplex[][] y=Qi.zero(parent.factorDimension,parent.factorDimension);for(int s=0;s<y.length;s++)y[s][s]=reduced[s][a];return y;}
  /** Full unprojected existing 32x32 (or empty0x0) odd coefficient per actual block. */
  public List<RationalComplex[][]> oddBlocks(){List<RationalComplex[][]> out=new ArrayList<>();for(int s=0;s<parent.factorDimension;s++)out.add(parent.charge.oddForm(reduced[s]));return Collections.unmodifiableList(out);}
  /** Alternating coefficient on TWO actual odd-coordinate arguments; not self substitution. */
  public RationalComplex value(RationalComplex[][][] x,RationalComplex[][][] y){int z=parent.parents.fromFold.zeroSpinDimension();need(x!=null&&y!=null&&x.length==z&&y.length==z,"actual zero-spin family coordinate domains");for(int r=0;r<z;r++){Session107TensorLaws.shape(x[r],16,parent.factorDimension);Session107TensorLaws.shape(y[r],16,parent.factorDimension);}RationalComplex out=Qi.ZERO;RationalComplex[][] spin=parent.charge.spinForm();for(int s=0;s<parent.factorDimension;s++){RationalComplex[][] t=parent.charge.internalForm(reduced[s]);for(int r=0;r<z;r++)for(int u=0;u<z;u++)if(!Qi.isZero(spin[r][u]))for(int i=0;i<16;i++)for(int j=0;j<16;j++)if(!Qi.isZero(t[i][j]))out=out.add(spin[r][u].multiply(t[i][j]).multiply(x[r][i][s]).multiply(y[u][j][s]));}return out;}
 }
 /** Actual pure-tangent equation compared with the canonical complete-internal factor.
  * It is geometry, not an assertion that geometric variations are physical fermions. */
 public static final class TangentRequest implements java.io.Serializable {
  public final Result image;public final Session110Normal.Bundle normal;
  public TangentRequest(Result i,Session110Normal.Bundle n){need(i!=null&&i.valid()&&n!=null&&n.valid(),"actual image and released pure normal bundle");need(n.parent==i.parents.polarization,"identical source polarization/normal parent, not isomorphic coordinates");image=i;normal=n;}
  public boolean valid(){return image.valid()&&normal.valid();}
 }
 public static final class TangentCore implements java.io.Serializable {
  public final TangentRequest parents;public final int coreDimension;
  public final String scope="MAXIMAL_COMPLETE_INTERNAL16_SUBMODULE_OF_GEOMETRIC_PURE_TANGENT_IN_ACTUAL_SOURCE_IMAGE; NOT_PHYSICAL_MATTER_OR_SM_NO_GO";
  private final int[] vectorRows,spinColumns,inputColumns;
  private final RationalComplex[][] scalarConstraint,scalarInverse,reduced,leftInverse,core;
  private TangentCore(TangentRequest q){
   parents=q;int n=q.image.sourceVertices,d=q.image.factorDimension;vectorRows=new int[n];spinColumns=new int[n];inputColumns=new int[n];scalarConstraint=Qi.zero(n,n);scalarInverse=Qi.zero(n,n);
   for(int v=0;v<n;v++){
    RationalComplex[][] b=q.normal.vertices.get(v).differential();int aa=-1,ii=-1;
    search:for(int a=0;a<10;a++)for(int i=0;i<16;i++)if(!Qi.isZero(b[a][i])){aa=a;ii=i;break search;}
    need(aa>=0,"actual nonzero derivative at every nonzero pure source point");vectorRows[v]=aa;spinColumns[v]=ii;RationalComplex z=b[aa][ii];scalarConstraint[v][v]=z;scalarInverse[v][v]=Qi.ONE.divide(z);
    RationalComplex[] p=q.normal.vertices.get(v).parents.point();int jj=0;while(jj<16&&Qi.isZero(p[jj]))jj++;need(jj<16,"actual nonzero source point");inputColumns[v]=jj;
   }
   reduced=Qi.mul(scalarConstraint,q.image.inclusion);leftInverse=Qi.mul(q.image.retraction,scalarInverse);core=Qi.columns(Qi.kernel(reduced),d);coreDimension=d==0?0:core[0].length;
  }
  public boolean valid(){return parents.valid();}
  public int[] vectorRows(){return vectorRows.clone();}public int[] spinColumns(){return spinColumns.clone();}public int[] inputColumns(){return inputColumns.clone();}
  public RationalComplex[][] scalarConstraint(){return Qi.copy(scalarConstraint);}public RationalComplex[][] scalarInverse(){return Qi.copy(scalarInverse);}
  public RationalComplex[][] reducedConstraint(){return Qi.copy(reduced);}public RationalComplex[][] leftInverse(){return Qi.copy(leftInverse);}public RationalComplex[][] coreInclusion(){return Qi.copy(core);}
  public List<RationalComplex[]> normalValues(RationalComplex[][] familyCoordinates){return parents.normal.evaluate(parents.image.evaluate(familyCoordinates));}
  public SectorCore sectorCore(Session114SourceSections.Result sectors,int branch){need(sectors!=null&&sectors.valid()&&sectors.parents.source==parents.image.parents.arrow.parents.from,"identical actual source and marked six-sector parents");need(branch>=0&&branch<sectors.parents.pair.branches.size(),"actual marked irreducible sector");return new SectorCore(this,sectors,branch);}
  /** A genuine radial tangent in the source-image block and a concrete matrix-unit image leaving it. */
  public RationalComplex[][] tangentWitness(int vertex){need(vertex>=0&&vertex<parents.image.sourceVertices,"actual source vertex");RationalComplex[][] w=Qi.zero(16,parents.image.factorDimension);RationalComplex[] p=parents.normal.vertices.get(vertex).parents.point();int s=parents.image.fibre[vertex];for(int i=0;i<16;i++)w[i][s]=p[i];return w;}
  public RationalComplex[][] matrixUnitWitness(int vertex){need(vertex>=0&&vertex<parents.image.sourceVertices,"actual source vertex");RationalComplex[][] w=Qi.zero(16,parents.image.factorDimension);w[spinColumns[vertex]][parents.image.fibre[vertex]]=parents.normal.vertices.get(vertex).parents.point()[inputColumns[vertex]];return w;}
 }
 /** Largest marked-GSM-stable submodule of the actual geometric tangent, sector by sector.
  * Gauge marking is supplied equipment; sector dimensions are not physical family counts. */
 public static final class SectorCore implements java.io.Serializable {
  public final TangentCore parent;public final Session114SourceSections.Result sectors;public final int branchIndex,factorDimension;
  private final List<RationalComplex[][]> restrictions;private final RationalComplex[][] constraint,inclusion;
  private SectorCore(TangentCore p,Session114SourceSections.Result s,int b){
   parent=p;sectors=s;branchIndex=b;int n=p.parents.image.sourceVertices,d=p.parents.image.factorDimension;RationalComplex[][] diagonal=Qi.zero(n,n),j=s.parents.pair.branches.get(b).inclusion();List<RationalComplex[][]> rr=new ArrayList<>();
   for(int v=0;v<n;v++){RationalComplex[][] r=Qi.mul(p.parents.normal.vertices.get(v).differential(),j);rr.add(r);search:for(int a=0;a<r.length;a++)for(int c=0;c<r[a].length;c++)if(!Qi.isZero(r[a][c])){diagonal[v][v]=r[a][c];break search;}}
   restrictions=Collections.unmodifiableList(rr);constraint=Qi.mul(diagonal,p.parents.image.inclusion);inclusion=Qi.columns(Qi.kernel(constraint),d);factorDimension=d==0?0:inclusion[0].length;
  }
  public List<RationalComplex[][]> restrictions(){List<RationalComplex[][]> r=new ArrayList<>();for(RationalComplex[][] a:restrictions)r.add(Qi.copy(a));return Collections.unmodifiableList(r);}
  public RationalComplex[][] constraint(){return Qi.copy(constraint);}public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}
  public List<RationalComplex[]> evaluate(RationalComplex[][] c){int r=sectors.parents.pair.branches.get(branchIndex).dimension;Session107TensorLaws.shape(c,r,factorDimension);RationalComplex[][] w=factorDimension==0?Qi.zero(16,parent.parents.image.factorDimension):Qi.mul(sectors.parents.pair.branches.get(branchIndex).inclusion(),Qi.mul(c,Qi.transpose(inclusion)));return parent.parents.image.evaluate(w);}
  public RationalComplex[][] inverse(List<RationalComplex[]> v){RationalComplex[][] w=parent.parents.image.inverse(v);Session114SourcePairStandardModel.Branch b=sectors.parents.pair.branches.get(branchIndex);RationalComplex[][] c=Qi.mul(b.projection(),w);need(Qi.equal(Qi.mul(b.inclusion(),c),w),"actual single-sector domain");if(factorDimension==0){need(Qi.isZero(w),"empty geometric sector core has only zero field");return Qi.zero(b.dimension,0);}need(Qi.equal(Qi.mul(Qi.mul(c,inclusion),Qi.transpose(inclusion)),c),"actual tangent-admitted sector factor");return Qi.mul(c,inclusion);}
 }
 public static TangentCore tangentCore(TangentRequest q){need(q!=null&&q.valid(),"actual source-image/pure-tangent comparison request");return new TangentCore(q);}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual source-arrow descent request");return new Result(q);}
}
