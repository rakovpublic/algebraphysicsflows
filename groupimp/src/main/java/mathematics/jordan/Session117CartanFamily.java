package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Concrete SAME-E7 support comparison and actual torus/sector characters.
 * No physical eligibility, source-selected Cartan or common family is assumed. */
public final class Session117CartanFamily {
 private Session117CartanFamily(){}
 public static final class Request implements java.io.Serializable {
  public final Session116RealGauge.Result real;
  public final Session116AdjointSpectral.Result from,to;
  public Request(Session116RealGauge.Result r,Session116AdjointSpectral.Result a,Session116AdjointSpectral.Result b){
   need(r!=null&&r.valid()&&a!=null&&a.valid()&&b!=null&&b.valid(),"actual real gauge and spectral parents");
   need(a.parents.adjoint==b.parents.adjoint&&a.parents.adjoint==r.parents.family.parents.adjoint,"IDENTICAL actual E7 decomposition, not equal-coordinate parents");
   need(Arrays.equals(support(a),support(b)),"matching fixed-Cartan weight support, including adverse strata");real=r;from=a;to=b;
  }
  public boolean valid(){return real.valid()&&from.valid()&&to.valid()&&from.parents.adjoint==to.parents.adjoint&&from.parents.adjoint==real.parents.family.parents.adjoint&&Arrays.equals(support(from),support(to));}
 }
 /** Ordered lambda supports, followed by three root-pair supports. Not a physical predicate. */
 private static int[] support(Session116AdjointSpectral.Result s){Rational[] l=s.parents.eigenvalues();int[] o=new int[6];for(int i=0;i<3;i++)o[i]=l[i].signum()==0?0:1;int n=3;for(int i=0;i<3;i++)for(int j=i+1;j<3;j++)o[n++]=l[i].equals(l[j])?0:1;return o;}
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="FIXED_CARTAN_IMAGE_ONLY_PARAMETER_ELIMINATION_AND_ACTUAL_TORUS_SECTOR_MAPS; not source matter, physical eligibility, selected Cartan or selected common B";
  private final int[] signature;
  private Result(Request q){parents=q;signature=support(q.from);}
  public boolean valid(){return parents.valid();}
  public int[] supportSignature(){return signature.clone();}
  /** Actual inclusion of the common image; identity is justified by equal supports. */
  public Session116Adjoint.Element imageTransport(Session116Adjoint.Element x){Session116Adjoint.Result a=parents.from.parents.adjoint;a.source.same(x);need(Qi.equal(parents.from.image(x).matrix(),x.matrix()),"element of the ACTUAL common image");return x;}
  public Session116Adjoint.Element kernelTransport(Session116Adjoint.Element x){Session116Adjoint.Result a=parents.from.parents.adjoint;a.source.same(x);need(Qi.isZero(parents.from.image(x).matrix()),"element of the ACTUAL common kernel");return x;}
  /** Integral characters on H1=diag(1,-1,0), H2=diag(0,1,-1). */
  public int[][] characters(int degree){need(degree==0||degree==2||degree==4,"neutral, ten or five-bar exterior degree");int[][] w={{1,0},{-1,1},{0,-1}},o=new int[3][2];for(int k=0;k<3;k++)for(int a=0;a<2;a++)o[k][a]=degree==2?w[k][a]:degree==4?-w[k][a]:w[(k+1)%3][a]-w[(k+2)%3][a];return o;}
  /** Complete two-generator Hom equations in nine matrix entries (row-major). */
  public RationalComplex[][] intertwinerEquations(int fromDegree,int toDegree){int[][] f=characters(fromDegree),t=characters(toDegree);RationalComplex[][] e=Qi.zero(18,9);for(int a=0;a<2;a++)for(int i=0;i<3;i++)for(int j=0;j<3;j++)e[9*a+3*i+j][3*i+j]=Qi.of(t[i][a]-f[j][a],0);return e;}
  public List<RationalComplex[][]> intertwiners(int fromDegree,int toDegree){List<RationalComplex[][]> out=new ArrayList<>();for(RationalComplex[] v:Qi.kernel(intertwinerEquations(fromDegree,toDegree))){RationalComplex[][] x=Qi.zero(3,3);for(int i=0;i<3;i++)for(int j=0;j<3;j++)x[i][j]=v[3*i+j];out.add(x);}return Session107Operator.copy(out);}
  private RationalComplex[] phases(RationalComplex[] z){need(z!=null&&z.length==3,"three actual compact generation-torus phases");RationalComplex p=Qi.ONE;for(RationalComplex x:z){need(x!=null&&x.multiply(x.conjugate()).equals(Qi.ONE),"unit compact phase, not arbitrary GL3");p=p.multiply(x);}need(p.equals(Qi.ONE),"determinant-one generation torus");return z.clone();}
  /** Integrated actual adjoint action on ALL components, not a labelled96 placeholder. */
  public Session116Adjoint.Element torusAction(RationalComplex[] input,Session116Adjoint.Element x){RationalComplex[] z=phases(input);Session116Adjoint.Result a=parents.from.parents.adjoint;a.source.same(x);RationalComplex[][] g=a.sl3Coordinates(x);for(int i=0;i<3;i++)for(int j=0;j<3;j++)g[i][j]=g[i][j].multiply(z[i]).divide(z[j]);List<Session116Adjoint.Element> es=new ArrayList<>();List<RationalComplex> cs=new ArrayList<>();es.add(a.sl6(a.sl6Coordinates(x)));cs.add(Qi.ONE);es.add(a.sl3(g));cs.add(Qi.ONE);for(int d:new int[]{2,4})for(int m:a.masks(d))for(int k=0;k<3;k++){RationalComplex c=a.coefficient(x,d,m,k).multiply(d==2?z[k]:z[k].conjugate());if(!Qi.isZero(c)){es.add(a.evaluate(d,m,k));cs.add(c);}}return a.source.sum(es,cs.toArray(new RationalComplex[0]));}
  /** Action on the SAME even16 real-family coordinates, with sector variance retained. */
  public RationalComplex[][] evenAction(RationalComplex[] input,int family){RationalComplex[] z=phases(input);need(family>=0&&family<3,"actual Cartan-labelled family");RationalComplex[][] x=Qi.zero(16,16);for(int n=0;n<16;n++){int d=Integer.bitCount(Session84Base.EVEN[n]);x[n][n]=d==2?z[family]:d==4?z[family].conjugate():z[(family+1)%3].divide(z[(family+2)%3]);}return x;}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual matching-support Cartan comparison");return new Result(q);}
}
