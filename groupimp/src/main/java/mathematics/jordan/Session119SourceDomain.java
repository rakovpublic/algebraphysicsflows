package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact local operator stabilizer and leakage of the actual S118 generated source.
 * Neither an off-shell physical admission law nor a choice of physical Dirac operator.
 * All equations, component masks and restricted moments are derived from its labels.
 */
public final class Session119SourceDomain {
 private Session119SourceDomain() {}

 public static final class Result implements java.io.Serializable {
  public final Session118GeneratedSource.Result parent;
  public final int vertices, familyRank, components, visibleMultiplierProfiles, intrinsicUnitaryPhases;
  public final String scope="SOURCE_GENERATED_DOMAIN_STABILIZER_AND_OPERATOR_LEAKAGE; NOT_PHYSICAL_ADMISSION_GAUGING_OR_SCALAR_SELECTION";
  private final RationalComplex[][] equations, masks, maskRetraction, maskDefect;
  private final RationalComplex[][] restrictedMoments, momentKernel, momentImage, momentConstraint, intrinsicMetric, phaseEquations;
  private final int[] componentOf;

  private Result(Session118GeneratedSource.Result p) {
   parent=p;vertices=p.vertices;familyRank=p.familyRank;
   RationalComplex[][] i=p.inclusion(),d=p.constraint();
   equations=Qi.zero(vertices*familyRank,vertices);
   for(int v=0;v<vertices;v++)for(int j=0;j<familyRank;j++)for(int w=0;w<vertices;w++)
    equations[v*familyRank+j][w]=d[v][w].multiply(i[w][j]);
   // Fundamental row relations identify precisely the scalar multiplier classes.
   // Equality of rows of a complete kernel basis is a basis-independent test.
   RationalComplex[][] k=Qi.columns(Qi.kernel(equations),vertices);
   componentOf=new int[vertices];List<Integer> representatives=new ArrayList<>();
   for(int v=0;v<vertices;v++) {
    int c=-1;
    for(int t=0;t<representatives.size();t++)if(Arrays.equals(k[v],k[representatives.get(t)])){c=t;break;}
    if(c<0){c=representatives.size();representatives.add(v);}componentOf[v]=c;
   }
   components=representatives.size();masks=Qi.zero(vertices,components);maskRetraction=Qi.zero(components,vertices);
   for(int v=0;v<vertices;v++)masks[v][componentOf[v]]=Qi.ONE;
   for(int c=0;c<components;c++)maskRetraction[c][representatives.get(c)]=Qi.ONE;
   maskDefect=Qi.sub(Qi.identity(vertices),Qi.mul(masks,maskRetraction));
   restrictedMoments=Qi.mul(p.moments(),masks);visibleMultiplierProfiles=Qi.rank(restrictedMoments);
   momentKernel=Qi.columns(Qi.kernel(restrictedMoments),components);
   momentImage=Qi.columns(Qi.image(restrictedMoments),restrictedMoments.length);
   RationalComplex[][] left=Qi.columns(Qi.kernel(Qi.transpose(restrictedMoments)),restrictedMoments.length);
   momentConstraint=Qi.transpose(left);
   RationalComplex[][] gram=Qi.mul(Qi.adjoint(p.span()),p.span());
   intrinsicMetric=Qi.transpose(Session88Clifford.inverse(gram));
   phaseEquations=Qi.zero(familyRank*familyRank,components);int[] piv=p.pivotVertices();
   for(int s=0;s<familyRank;s++)for(int t=0;t<familyRank;t++){
    int cs=componentOf[piv[s]],ct=componentOf[piv[t]],row=s*familyRank+t;
    phaseEquations[row][ct]=phaseEquations[row][ct].add(intrinsicMetric[s][t]);
    phaseEquations[row][cs]=phaseEquations[row][cs].subtract(intrinsicMetric[s][t]);
   }
   intrinsicUnitaryPhases=components-Qi.rank(phaseEquations);
  }
  public boolean valid(){return parent!=null&&parent.valid();}
  public RationalComplex[][] multiplierEquations(){return Qi.copy(equations);}
  public RationalComplex[][] componentMasks(){return Qi.copy(masks);}
  public RationalComplex[][] componentRetraction(){return Qi.copy(maskRetraction);}
  public RationalComplex[][] multiplierDefect(){return Qi.copy(maskDefect);}
  public int[] componentOf(){return componentOf.clone();}
  public RationalComplex[][] restrictedMoments(){return Qi.copy(restrictedMoments);}
  public RationalComplex[][] momentKernel(){return Qi.copy(momentKernel);}
  public RationalComplex[][] momentImage(){return Qi.copy(momentImage);}
  public RationalComplex[][] momentImageConstraint(){return Qi.copy(momentConstraint);}
  /** Lie equations for real component phases preserving the intrinsic metric;
   * their kernel is defined by equality of phases, not a new physical gauge law. */
  public RationalComplex[][] intrinsicPhaseEquations(){return Qi.copy(phaseEquations);}
  /** Intrinsic dual-span metric only, not a physical kinetic selection. */
  public RationalComplex[][] intrinsicMetric(){return Qi.copy(intrinsicMetric);}

  public RationalComplex[] multiplierCoordinates(RationalComplex[] a){
   need(a!=null&&a.length==vertices,"actual source multiplier length");
   for(RationalComplex z:a)need(z!=null,"exact source multiplier entry");
   need(Qi.isZero(Qi.apply(equations,a)),"pointwise multiplier must preserve the actual generated domain");
   return Qi.apply(maskRetraction,a);
  }
  public Session118GeneratedSource.Coefficients multiplierCoefficients(RationalComplex[][] a){
   Session107TensorLaws.shape(a,components,10);
   return parent.coefficients(Qi.mul(masks,a));
  }
  /** Raw scalar source operator. Compression alone is NOT an invariant restriction. */
  public Compression compress(RationalComplex[][] b){Session107TensorLaws.shape(b,vertices,vertices);return new Compression(this,b);}
  /** The unweighted scalar incidence Laplacian of the ACTUAL source graph.
   * Its counting adjoint is mathematical equipment, not D_CDT or physical kinetics. */
  public Compression incidenceLaplacian(){
   RationalComplex[][] b=Qi.zero(vertices,vertices);
   for(Session109SourceIncidence.Edge e:parent.parents.source.parent.edges){
    int u=e.source,v=e.target;b[u][u]=b[u][u].add(Qi.ONE);b[v][v]=b[v][v].add(Qi.ONE);
    b[u][v]=b[u][v].subtract(Qi.ONE);b[v][u]=b[v][u].subtract(Qi.ONE);
   }
   return compress(b);
  }
  /** Factored local internal matrices: no dense (16*r)-square materialization. */
  public LocalAction localAction(List<RationalComplex[][]> local){
   need(local!=null&&local.size()==vertices,"one actual internal matrix at every source vertex");
   for(RationalComplex[][] a:local)Session107TensorLaws.shape(a,16,16);
   return new LocalAction(this,local);
  }
  public Arrow arrowTo(Result target,Session118GeneratedSource.Arrow arrow){
   need(target!=null&&target.valid()&&arrow!=null&&arrow.from==parent&&arrow.to==target.parent,"identical generated-source arrow endpoints");
   return new Arrow(this,target,arrow);
  }
 }

 public static final class Compression implements java.io.Serializable {
  public final Result parent;
  private final RationalComplex[][] raw,reduced,leakage;
  private Compression(Result p,RationalComplex[][] b){parent=p;raw=Qi.copy(b);RationalComplex[][] bi=Qi.mul(raw,p.parent.inclusion());reduced=Qi.mul(p.parent.retraction(),bi);leakage=Qi.mul(p.parent.constraint(),bi);}
  public RationalComplex[][] raw(){return Qi.copy(raw);}
  public RationalComplex[][] reduced(){return Qi.copy(reduced);}
  public RationalComplex[][] leakage(){return Qi.copy(leakage);}
  public boolean invariant(){return Qi.isZero(leakage);}
  public RationalComplex[] restrict(RationalComplex[] x){need(invariant(),"nonzero operator leakage forbids invariant-domain restriction");need(x!=null&&x.length==parent.familyRank,"derived family coordinate domain");for(RationalComplex z:x)need(z!=null,"exact family coordinate");return Qi.apply(reduced,x);}
  public Compression then(Compression next){need(next!=null&&next.parent==parent,"identical source-domain parent for operator composition");return parent.compress(Qi.mul(next.raw,raw));}
 }

 public static final class LocalAction implements java.io.Serializable {
  public final Result parent;
  private final RationalComplex[][] entries,reduced,leakage;
  private LocalAction(Result p,List<RationalComplex[][]> a){
   parent=p;entries=Qi.zero(p.vertices,256);
   for(int v=0;v<p.vertices;v++)for(int s=0;s<16;s++)for(int t=0;t<16;t++)entries[v][16*s+t]=a.get(v)[s][t];
   leakage=Qi.mul(p.equations,entries);reduced=Qi.zero(p.familyRank*p.familyRank,256);
   RationalComplex[][] r=p.parent.retraction(),i=p.parent.inclusion();
   for(int s=0;s<p.familyRank;s++)for(int t=0;t<p.familyRank;t++)for(int v=0;v<p.vertices;v++)for(int ab=0;ab<256;ab++)
    reduced[s*p.familyRank+t][ab]=reduced[s*p.familyRank+t][ab].add(r[s][v].multiply(i[v][t]).multiply(entries[v][ab]));
  }
  public RationalComplex[][] entries(){return Qi.copy(entries);}
  public RationalComplex[][] reduced(){return Qi.copy(reduced);}
  public RationalComplex[][] leakage(){return Qi.copy(leakage);}
  public boolean invariant(){return Qi.isZero(leakage);}
  public RationalComplex[][] apply(RationalComplex[][] coordinates){
   need(invariant(),"pointwise internal action must preserve generated source domain");Session107TensorLaws.shape(coordinates,16,parent.familyRank);
   RationalComplex[][] out=Qi.zero(16,parent.familyRank);
   for(int i=0;i<parent.familyRank;i++)for(int j=0;j<parent.familyRank;j++)for(int a=0;a<16;a++)for(int b=0;b<16;b++)
    out[a][i]=out[a][i].add(reduced[i*parent.familyRank+j][16*a+b].multiply(coordinates[b][j]));
   return out;
  }
 }

 public static final class Arrow implements java.io.Serializable {
  public final Result from,to;
  public final Session118GeneratedSource.Arrow sourceArrow;
  private final RationalComplex[][] multiplierPullback,dualDomainDefect,visibleDomainDefect,metricAdjoint,kernelProjector;
  private Arrow(Result f,Result t,Session118GeneratedSource.Arrow a){
   from=f;to=t;sourceArrow=a;RationalComplex[][] j=a.sourceArrow.multiplicityMap();
   multiplierPullback=Qi.mul(f.maskRetraction,Qi.mul(j,t.masks));
   RationalComplex[][] push=Qi.mul(Qi.transpose(j),f.masks);
   dualDomainDefect=Qi.mul(t.maskDefect,push);
   visibleDomainDefect=t.momentConstraint.length==0?Qi.zero(0,f.components):Qi.mul(t.momentConstraint,Qi.mul(t.parent.moments(),push));
   RationalComplex[][] m=a.familyMap();
   metricAdjoint=Qi.mul(Session88Clifford.inverse(t.intrinsicMetric),Qi.mul(Qi.adjoint(m),f.intrinsicMetric));
   kernelProjector=Qi.sub(Qi.identity(t.familyRank),Qi.mul(metricAdjoint,m));
  }
  public RationalComplex[][] multiplierPullback(){return Qi.copy(multiplierPullback);}
  /** Zero exactly when dual coefficient pushforward preserves this multiplier domain. */
  public RationalComplex[][] dualDomainDefect(){return Qi.copy(dualDomainDefect);}
  /** Failure even after passage to the exact moment image, not just raw profiles. */
  public RationalComplex[][] visibleDomainDefect(){return Qi.copy(visibleDomainDefect);}
  public RationalComplex[][] metricAdjoint(){return Qi.copy(metricAdjoint);}
  public RationalComplex[][] kernelProjector(){return Qi.copy(kernelProjector);}
 }
 public static Result construct(Session118GeneratedSource.Result p){need(p!=null&&p.valid(),"actual accepted source-generated parent, not supplied U/rank/admission flag");return new Result(p);}
}
