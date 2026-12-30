package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Source-incidence first jets over dual numbers. Not a CCDR reset, time evolution, or physical gauge quotient. */
public final class Session124ConfigurationJets {
 private Session124ConfigurationJets(){}
 public enum Domain { FULL, AFFINE_GENERATED, PROJECTIVIZED_GENERATED, STRICT_HORIZONTAL, COMMON_SPIN_ORBIT }
 public static final class Result implements java.io.Serializable {
  public final Session124SourceTangent.Result tangent;
  public final Session110Deformation.Complex incidence;
  public final int radialDimension, lostByHorizontalFirst, orbitQuotientDimension;
  private final int q,n;
  private final RationalComplex[][] allEquations,horizontalEquations,quotientFrame;
  private final EnumMap<Domain,RationalComplex[][]> domains=new EnumMap<>(Domain.class);
  private Result(Session124SourceTangent.Result t){
   tangent=t;q=t.source.spinDimension;n=t.source.vertices;
   Session118GeneratedSource.Result seed=t.source.parents.parents;
   incidence=Session110Deformation.construct(t.normal());
   need(incidence.parent==t.normal(),"same actual Peirce and source-incidence parents");
   RationalComplex[][] labels=t.source.parents.labels(), a=Qi.transpose(seed.inclusion());int r=seed.familyRank;
   List<RationalComplex[][]> coneDuals=new ArrayList<>();int rowCount=0;
   for(Session110Normal.Result v:incidence.parent.vertices){
    RationalComplex[][] b=v.tangent(),ad=Qi.adjoint(b);coneDuals.add(Qi.mul(Session107Effective.inverse(Qi.mul(ad,b)),ad));rowCount+=v.differential().length;
   }
   for(Session110Deformation.Edge e:incidence.edges)rowCount+=e.left().length;
   allEquations=Qi.zero(rowCount,n*q);horizontalEquations=Qi.zero(n,n*q);int row=0;
   for(int v=0;v<n;v++){
    RationalComplex[][] d=incidence.parent.vertices.get(v).differential();
    Session120SingularFermionDescent.put(allEquations,row,v*q,d);row+=d.length;
    for(int i=0;i<q;i++)horizontalEquations[v][v*q+i]=labels[i][v].conjugate();
   }
   for(Session110Deformation.Edge e:incidence.edges){
    RationalComplex[][] l=Qi.mul(e.left(),coneDuals.get(e.source)), rr=Qi.mul(e.right(),coneDuals.get(e.target));
    Session120SingularFermionDescent.put(allEquations,row,e.source*q,l);Session120SingularFermionDescent.put(allEquations,row,e.target*q,rr);row+=l.length;
   }
   RationalComplex[][] eval=Qi.zero(q*n,q*r);
   for(int v=0;v<n;v++)for(int i=0;i<q;i++)for(int j=0;j<r;j++)eval[v*q+i][i*r+j]=a[j][v];
   RationalComplex[][] full=image(horizontalize(Qi.columns(Qi.kernel(allEquations),q*n)));
   RationalComplex[][] affine=Qi.mul(eval,Qi.columns(Qi.kernel(Qi.mul(allEquations,eval)),q*r));
   RationalComplex[][] projected=image(horizontalize(affine));
   RationalComplex[][] strict=Qi.mul(eval,Qi.columns(Qi.kernel(Qi.mul(stack(allEquations,horizontalEquations),eval)),q*r));
   List<RationalComplex[]> rawOrbit=new ArrayList<>();for(RationalComplex[][] x:Session122NativeIsotropy.ambientGenerators(t.source.parents))rawOrbit.add(Session110Deformation.flatten(Qi.transpose(Qi.mul(x,labels))));
   RationalComplex[][] orbit0=Qi.columns(rawOrbit,q*n), orbit=image(horizontalize(orbit0));
   need(Qi.isZero(Qi.mul(allEquations,orbit0))&&contained(affine,orbit0),"actual common Spin orbit in generated affine incidence tangent");
   need(Qi.isZero(Qi.mul(allEquations,projected))&&Qi.isZero(Qi.mul(horizontalEquations,projected))&&contained(projected,strict)&&contained(projected,orbit),"exact generated ray quotient and two distinguished subspaces");
   need(full[0].length==q*n-Qi.rank(allEquations)-n,"all independent labelled radial velocities are killed in full ray quotient");
   domains.put(Domain.FULL,full);domains.put(Domain.AFFINE_GENERATED,affine);domains.put(Domain.PROJECTIVIZED_GENERATED,projected);domains.put(Domain.STRICT_HORIZONTAL,strict);domains.put(Domain.COMMON_SPIN_ORBIT,orbit);
   quotientFrame=image(Session110Deformation.concat(orbit,projected));
   radialDimension=affine[0].length-projected[0].length;lostByHorizontalFirst=projected[0].length-strict[0].length;orbitQuotientDimension=projected[0].length-orbit[0].length;
  }
  public boolean valid(){return tangent.valid()&&incidence.valid();}
  public RationalComplex[][] basis(Domain d){need(d!=null,"explicit first-jet domain");return Qi.copy(domains.get(d));}
  public RationalComplex[][] equations(){return Qi.copy(allEquations);}
  /** Labels are columns; exported domain bases are site-major columns. */
  public RationalComplex[][] project(RationalComplex[][] u){
   Session107TensorLaws.shape(u,q,n);RationalComplex[] x=Session110Deformation.flatten(Qi.transpose(u));
   Qi.solve(domains.get(Domain.AFFINE_GENERATED),x);RationalComplex[][] v=Qi.zero(q,n);
   for(int i=0;i<n;i++){RationalComplex[] p=tangent.horizontal(i,Qi.column(u,i));for(int j=0;j<q;j++)v[j][i]=p[j];}return v;
  }
  /** Quotient by the common COMPLEXIFIED Spin orbit. No claim of a physical gauge reduction. */
  public RationalComplex[] quotient(RationalComplex[][] u){
   Session107TensorLaws.shape(u,q,n);RationalComplex[] c=Qi.solve(quotientFrame,Session110Deformation.flatten(Qi.transpose(u)));
   return Arrays.copyOfRange(c,domains.get(Domain.COMMON_SPIN_ORBIT)[0].length,c.length);
  }
  /** Actual raw-ray isotropy representation on the first-jet quotient. */
  public RationalComplex[][] quotientAction(int generator){
   need(generator>=0&&generator<tangent.source.parents.rayDimension,"actual raw-ray generator");
   RationalComplex[][] action=Qi.zero(orbitQuotientDimension,orbitQuotientDimension);
   int o=domains.get(Domain.COMMON_SPIN_ORBIT)[0].length;
   for(int j=0;j<orbitQuotientDimension;j++){
    RationalComplex[][] u=Qi.zero(q,n);for(int v=0;v<n;v++)for(int i=0;i<q;i++)u[i][v]=quotientFrame[v*q+i][o+j];
    RationalComplex[] z=quotient(tangent.act(generator,u,Session124SourceTangent.Kind.PURE_SPINOR,false));
    for(int i=0;i<z.length;i++)action[i][j]=z[i];
   }return action;
  }
  private RationalComplex[][] horizontalize(RationalComplex[][] b){
   RationalComplex[][] y=Qi.zero(b.length,b[0].length);
   for(int k=0;k<b[0].length;k++)for(int v=0;v<n;v++){
    RationalComplex[] u=Qi.zeros(q);for(int i=0;i<q;i++)u[i]=b[v*q+i][k];u=tangent.horizontal(v,u);
    for(int i=0;i<q;i++)y[v*q+i][k]=u[i];
   }return y;
  }
 }
 public static Result construct(Session124SourceTangent.Result t){need(t!=null&&t.valid(),"actual native source tangent parent");return new Result(t);}
 public static final class ArrowRequest implements java.io.Serializable {
  public final Result from,to;public final Session124SourceTangent.Arrow arrow;
  public ArrowRequest(Result f,Result t,Session124SourceTangent.Arrow a){
   need(f!=null&&t!=null&&f.valid()&&t.valid()&&a!=null&&a.valid()&&a.parents.from==f.tangent&&a.parents.to==t.tangent,"identical actual tangent arrow endpoints");from=f;to=t;arrow=a;
  }
  public boolean valid(){return from.valid()&&to.valid()&&arrow.valid();}
 }
 public static final class Arrow implements java.io.Serializable {
  public final ArrowRequest parents;public final int quotientRank,quotientKernel,quotientCokernel;
  private final RationalComplex[][] map;
  private Arrow(ArrowRequest a){
   parents=a;Result f=a.from,t=a.to;int q=f.q;RationalComplex[][] L=Qi.transpose(a.arrow.labelPullback());
   map=Qi.zero(f.n*q,t.n*q);for(int v=0;v<f.n;v++)for(int w=0;w<t.n;w++)for(int i=0;i<q;i++)map[v*q+i][w*q+i]=L[v][w];
   for(Domain d:Domain.values())need(contained(f.domains.get(d),Qi.mul(map,t.domains.get(d))),"exact native incidence/profile/orbit pullback");
   RationalComplex[][] orbit=f.domains.get(Domain.COMMON_SPIN_ORBIT);
   quotientRank=Qi.rank(Session110Deformation.concat(orbit,Qi.mul(map,t.domains.get(Domain.PROJECTIVIZED_GENERATED))))-orbit[0].length;
   quotientKernel=t.orbitQuotientDimension-quotientRank;quotientCokernel=f.orbitQuotientDimension-quotientRank;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] fieldMap(){return Qi.copy(map);}
 }
 public static Arrow transport(ArrowRequest a){need(a!=null&&a.valid(),"actual native configuration jet arrow");return new Arrow(a);}
 private static RationalComplex[][] image(RationalComplex[][] a){return Qi.columns(Qi.image(a),a.length);}
 private static boolean contained(RationalComplex[][] b,RationalComplex[][] a){return Qi.rank(Session110Deformation.concat(b,a))==b[0].length;}
 private static RationalComplex[][] stack(RationalComplex[][] a,RationalComplex[][] b){
  RationalComplex[][] s=Qi.zero(a.length+b.length,a[0].length);Session120SingularFermionDescent.put(s,0,0,a);Session120SingularFermionDescent.put(s,a.length,0,b);return s;
 }
}
