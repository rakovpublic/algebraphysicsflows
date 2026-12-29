package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.RationalMatrix;
import mathematics.topology.FiniteAlgebraFieldAction;
import static mathematics.jordan.Session107TensorLaws.need;

/** Certified rational functional calculus on an existing FULL S120 source.
 * Uses the existing exact Hermitian-inertia engine, not a second spectral engine.
 * A sign polynomial is a CHECKED certificate, never an assumed spectral flag.
 * This finite equipped construction does not select physical geometry, gamma,
 * Wilson coefficients, a gauge group, families, a continuum limit or a domain. */
public final class Session122OverlapSource {
 private Session122OverlapSource() {}
 public static final class Request implements java.io.Serializable {
  public final Session120SourceFermionAction.Request wilson;
  public final Rational mass,spacing;
  private final RationalComplex[][] gamma;
  private final Rational[] polynomial;
  public Request(Session120SourceFermionAction.Request w,RationalComplex[][] g,Rational m,Rational a,Rational[] p){
   need(w!=null&&w.valid()&&m!=null&&a!=null&&a.signum()>0&&p!=null&&p.length>0,"actual source/Wilson operator, gamma, mass, positive spacing and nonempty sign-polynomial certificate");
   int n=w.source.vertices*w.coefficientDimension;Session107TensorLaws.shape(g,n,n);
   for(Rational c:p)need(c!=null,"all sign polynomial coefficients supplied");
   wilson=w;gamma=Qi.copy(g);mass=m;spacing=a;polynomial=p.clone();
  }
  public boolean valid(){return wilson!=null&&wilson.valid();}
  public RationalComplex[][] gamma(){return Qi.copy(gamma);}public Rational[] polynomial(){return polynomial.clone();}
  /** psi=T psi'; local frames, gamma and all source equipment move together.
   * This is coordinate naturality, not a universal physical transporter. */
  public Request inFrame(RationalComplex[][][] t){
   Session120SourceFermionAction.Request w=wilson.inFrame(t);RationalComplex[][] big=local(t,w.source.vertices,w.coefficientDimension);
   return new Request(w,Qi.mul(Session107Effective.inverse(big),Qi.mul(gamma,big)),mass,spacing,polynomial);
  }
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final Session120SourceFermionAction.Result action;
  public final int dimension,zeroModes;
  public final Rational index;
  public final String scope="CERTIFIED_FINITE_OVERLAP_ON_SUPPLIED_FULL_SOURCE; NOT_PHYSICAL_CHIRALITY_FAMILIES_OR_SM";
  private final RationalComplex[][] metric,kernel,sign,operator,modified,spectralSquare,zeroBasis,zeroGrading;
  private Result(Request p){
   parents=p;int n=p.wilson.source.vertices,q=p.wilson.coefficientDimension;dimension=n*q;RationalComplex[][] id=Qi.identity(dimension),g=p.gamma;
   metric=Qi.zero(dimension,dimension);RationalComplex[][] dw=Qi.zero(dimension,dimension);
   for(int v=0;v<n;v++){Session120SingularFermionDescent.put(metric,v*q,v*q,p.wilson.metric(v));for(int w=0;w<n;w++)Session120SingularFermionDescent.put(dw,v*q,w*q,p.wilson.operator(v,w));}
   requirePositive(metric,"positive coefficient pairing is required for THIS finite spectral calculus, not inferred for physical Lorentz signature");
   need(Qi.equal(Qi.mul(g,g),id),"actual involutory grading");need(Qi.equal(Qi.mul(Qi.adjoint(g),metric),Qi.mul(metric,g)),"actual grading self-adjoint for the supplied pairing");
   kernel=Qi.mul(g,Qi.sub(dw,Qi.scale(id,p.mass)));need(hermitian(Qi.mul(metric,kernel)),"actual weighted Hermitian Wilson kernel, not merely a named Dirac matrix");
   RationalComplex[][] evaluated=Qi.zero(dimension,dimension);for(int j=p.polynomial.length-1;j>=0;j--)evaluated=Qi.add(Qi.mul(evaluated,kernel),Qi.scale(id,p.polynomial[j]));sign=evaluated;
   need(Qi.equal(Qi.mul(sign,sign),id),"sign certificate must be an exact involution");need(hermitian(Qi.mul(metric,sign)),"weighted self-adjoint sign certificate");need(Qi.isZero(Qi.commutator(kernel,sign)),"functional-calculus commutator");
   requirePositive(Qi.mul(metric,Qi.mul(kernel,sign)),"H epsilon strictly positive: rejects zero strata and wrong signs instead of adopting a spectral flag");
   operator=Qi.scale(Qi.add(id,Qi.mul(g,sign)),Rational.ONE.divide(p.spacing));modified=Qi.scale(sign,Rational.of(-1));
   need(Qi.equal(Qi.add(Qi.mul(g,operator),Qi.mul(operator,g)),Qi.scale(Qi.mul(operator,Qi.mul(g,operator)),p.spacing)),"exact Ginsparg-Wilson identity");
   RationalComplex[][] sharp=Qi.mul(Session107Effective.inverse(metric),Qi.mul(Qi.adjoint(operator),metric));
   need(Qi.equal(sharp,Qi.mul(g,Qi.mul(operator,g))),"weighted gamma-Hermiticity");need(Qi.equal(Qi.mul(modified,modified),id),"derived modified grading");
   need(Qi.isZero(Qi.add(Qi.mul(operator,modified),Qi.mul(g,operator))),"D maps modified-left to ordinary-right; do not confuse the two gradings");
   spectralSquare=Qi.mul(sharp,operator);need(Qi.equal(spectralSquare,Qi.mul(operator,sharp)),"weighted overlap normality");
   RationalComplex z=Qi.trace(Qi.sub(g,sign)).multiply(Qi.of(Rational.of(1,2)));need(z.imaginary.signum()==0&&z.real.denominator().equals(java.math.BigInteger.ONE),"finite integer index");index=z.real;
   zeroBasis=Qi.columns(Qi.kernel(operator),dimension);zeroModes=zeroBasis[0].length;zeroGrading=Qi.zero(zeroModes,zeroModes);
   for(int j=0;j<zeroModes;j++){RationalComplex[] c=Qi.solve(zeroBasis,Qi.apply(g,Qi.column(zeroBasis,j)));need(Qi.isZero(Qi.sub(Qi.apply(zeroBasis,c),Qi.apply(g,Qi.column(zeroBasis,j)))),"gamma preserves actual zero modes");for(int i=0;i<zeroModes;i++)zeroGrading[i][j]=c[i];}
   need(Qi.trace(zeroGrading).equals(Qi.of(index)),"finite index equals the graded ACTUAL kernel, not number of physical species");
   RationalComplex[][][] ms=new RationalComplex[n][][],gs=new RationalComplex[n][][],xs=new RationalComplex[n][][];RationalComplex[][][][] ds=new RationalComplex[n][n][][];
   for(int v=0;v<n;v++){ms[v]=p.wilson.real(v);gs[v]=p.wilson.metric(v);xs[v]=p.wilson.frame(v);for(int w=0;w<n;w++)ds[v][w]=block(operator,v*q,q,w*q,q);}
   action=Session120SourceFermionAction.construct(new Session120SourceFermionAction.Request(p.wilson.source,q,p.wilson.realSquare,p.wilson.normalization,ms,gs,xs,ds));
  }
  public boolean valid(){return parents!=null&&parents.valid()&&action.valid();}
  public RationalComplex[][] metric(){return Qi.copy(metric);}public RationalComplex[][] kernel(){return Qi.copy(kernel);}public RationalComplex[][] sign(){return Qi.copy(sign);}public RationalComplex[][] operator(){return Qi.copy(operator);}public RationalComplex[][] modifiedGrading(){return Qi.copy(modified);}public RationalComplex[][] spectralSquare(){return Qi.copy(spectralSquare);}public RationalComplex[][] zeroBasis(){return Qi.copy(zeroBasis);}public RationalComplex[][] zeroGrading(){return Qi.copy(zeroGrading);}
  /** Auxiliary self-adjoint spectral object, NOT additional physical fermions
   * or a mirror-removal mechanism. The metric is diag(G,G). */
  public RationalComplex[][] selfAdjointDouble(){RationalComplex[][] b=Qi.zero(2*dimension,2*dimension),sharp=Qi.mul(Session107Effective.inverse(metric),Qi.mul(Qi.adjoint(operator),metric));Session120SingularFermionDescent.put(b,0,dimension,sharp);Session120SingularFermionDescent.put(b,dimension,0,operator);return b;}
  public RationalComplex[][] doubledMetric(){RationalComplex[][] b=Qi.zero(2*dimension,2*dimension);Session120SingularFermionDescent.put(b,0,0,metric);Session120SingularFermionDescent.put(b,dimension,dimension,metric);return b;}
  /** Exact positive spectral-square moments. Not an asymptotic heat-kernel
   * coefficient, arbitrary smooth cutoff, scalar potential or continuum limit. */
  public RationalComplex spectralPolynomial(Rational[] c){need(c!=null&&c.length>0,"actual nonempty finite polynomial cutoff coefficients");RationalComplex[][] f=Qi.zero(dimension,dimension),id=Qi.identity(dimension);for(int i=c.length-1;i>=0;i--){need(c[i]!=null,"actual spectral coefficient");f=Qi.add(Qi.mul(f,spectralSquare),Qi.scale(id,c[i]));}return Qi.trace(f);}
 }
 public static final class TransportRequest implements java.io.Serializable {
  public final Result source;private final RationalComplex[][][] frames;
  public TransportRequest(Result s,RationalComplex[][][] t){need(s!=null&&s.valid(),"actual overlap parent");s.parents.inFrame(t);source=s;frames=new RationalComplex[t.length][][];for(int i=0;i<t.length;i++)frames[i]=Qi.copy(t[i]);}
  public boolean valid(){return source!=null&&source.valid();}
 }
 public static Result transport(TransportRequest p){need(p!=null&&p.valid(),"actual overlap transport request");Result b=construct(p.source.parents.inFrame(p.frames));RationalComplex[][] t=local(p.frames,p.source.action.labels,p.source.action.coefficientDimension),ti=Session107Effective.inverse(t);
  need(Qi.equal(b.operator,Qi.mul(ti,Qi.mul(p.source.operator,t))),"overlap functional-calculus naturality");need(Qi.equal(b.sign,Qi.mul(ti,Qi.mul(p.source.sign,t))),"sign naturality");need(Qi.equal(b.spectralSquare,Qi.mul(ti,Qi.mul(p.source.spectralSquare,t))),"positive spectral-square naturality");need(b.index.equals(p.source.index),"index naturality");
  need(Qi.equal(Session120SingularFermionDescent.full(b.action,1),Qi.mul(Qi.transpose(t),Qi.mul(Session120SingularFermionDescent.full(p.source.action,1),t))),"ACTUAL Grassmann Hessian congruence with M dagger G D, not D by notation");return b;
 }
 public static final class AnomalyRequest implements java.io.Serializable {
  public final Result overlap;public final Session121ActionSymmetry.Result symmetry;
  public AnomalyRequest(Result o,Session121ActionSymmetry.Result s){need(o!=null&&o.valid()&&s!=null&&s.valid()&&s.parents.base==o.action,"same actual overlap action and computed symmetry, not an equal-size replacement");new Session121GradedAnomalies.Request(s,o.modifiedGrading());overlap=o;symmetry=s;}
  public boolean valid(){return overlap!=null&&overlap.valid()&&symmetry!=null&&symmetry.valid();}
 }
 public static Session121GradedAnomalies.Request anomalyInput(AnomalyRequest p){need(p!=null&&p.valid(),"actual overlap and symmetry parents");return new Session121GradedAnomalies.Request(p.symmetry,p.overlap.modifiedGrading());}
 static RationalComplex[][] block(RationalComplex[][] a,int r,int nr,int c,int nc){RationalComplex[][] b=Qi.zero(nr,nc);for(int i=0;i<nr;i++)for(int j=0;j<nc;j++)b[i][j]=a[r+i][c+j];return b;}
 static RationalComplex[][] local(RationalComplex[][][] a,int n,int q){need(a!=null&&a.length==n,"one frame per existing source label");RationalComplex[][] b=Qi.zero(n*q,n*q);for(int i=0;i<n;i++){Session107TensorLaws.shape(a[i],q,q);Session120SingularFermionDescent.put(b,i*q,i*q,a[i]);}return b;}
 static boolean hermitian(RationalComplex[][] a){return Qi.equal(a,Qi.adjoint(a));}
 static void requirePositive(RationalComplex[][] a,String message){need(hermitian(a),message+" (Hermitian required)");int n=a.length;Rational[][] re=new Rational[n][n],im=new Rational[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++){re[i][j]=a[i][j].real;im[i][j]=a[i][j].imaginary;}int[] in=FiniteAlgebraFieldAction.exactHermitianInertia(new RationalMatrix(re),new RationalMatrix(im));need(in[0]==n&&in[1]==0&&in[2]==0,message);}
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual source-parented overlap request");return new Result(p);}
}
