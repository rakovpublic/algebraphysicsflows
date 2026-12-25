package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.*;
import mathematics.linear.*;
import java.util.*;
import static mathematics.jordan.TannakianCategoryObject.*;

/** Compact typed End(M)-module law family, not new multiplication on a P7 vector fibre.
 * End(M) and the standard initial Hermitian metric are explicit MODEL data. Arbitrary
 * invertible frames act on both the algebra and module. No physical gauge force inferred. */
public final class LocalModuleLaws {
 private LocalModuleLaws(){}
 public enum TensorRole { FIXED_VALUE, TRANSFORMING_FIELD }
 private static RationalComplex[][] cp(RationalComplex[][] a){if(a==null)return null;RationalComplex[][] b=new RationalComplex[a.length][];for(int i=0;i<a.length;i++)b[i]=a[i].clone();return b;}
 private static RationalComplex[][] shape(RationalComplex[][] a,int n,String name){if(a==null||a.length!=n)throw MathFailure.invalid(name+" shape");for(RationalComplex[] r:a){if(r==null||r.length!=n)throw MathFailure.invalid(name+" shape");for(RationalComplex z:r)if(z==null)throw MathFailure.invalid(name+" null scalar");}return cp(a);}
 private static RationalComplex[][] inv(RationalComplex[][] a){int n=a.length;List<RationalComplex[]> columns=new ArrayList<>();for(int j=0;j<n;j++)columns.add(Qi.solve(a,Qi.unit(n,j)));return Qi.columns(columns,n);}
 private static RationalComplex[][] conj(RationalComplex[][] g,RationalComplex[][] a,RationalComplex[][] gi){return Qi.mul(Qi.mul(g,a),gi);}
 public static final class Structures implements java.io.Serializable {
  private static final long serialVersionUID=1L;private final RationalComplex[][] sourceMetric,targetMetric,complex,real,grading;
  public final TensorRole metricRole,complexRole,realRole,gradingRole;
  public Structures(RationalComplex[][] hs,RationalComplex[][] ht,TensorRole hr,RationalComplex[][] j,TensorRole jr,RationalComplex[][] c,TensorRole cr,RationalComplex[][] g,TensorRole gr){if((hs!=null||ht!=null)&&hr==null)throw MathFailure.invalid("explicit metric role required");sourceMetric=cp(hs);targetMetric=cp(ht);complex=cp(j);real=cp(c);grading=cp(g);metricRole=hr;complexRole=jr;realRole=cr;gradingRole=gr;}
 }
 private static RationalComplex[][] metric(RationalComplex[][] a,int n){RationalComplex[][] h=a==null?Qi.identity(n):shape(a,n,"Hermitian metric");if(!Qi.equal(h,Qi.adjoint(h)))throw MathFailure.invalid("Hermitian metric required");Session94Field K=new Session94Field(Collections.emptyList());for(int d=1;d<=n;d++){RationalComplex[][] sub=Qi.zero(d,d);for(int i=0;i<d;i++)for(int j=0;j<d;j++)sub[i][j]=h[i][j];RationalComplex[] det=K.det(K.lift(sub));if(det[0].imaginary.signum()!=0||det[0].real.signum()<=0)throw MathFailure.invalid("positive definite Hermitian metric required");}return h;}
 private static RationalComplex[][] structure(RationalComplex[][] value,TensorRole role,RationalComplex[][] g,RationalComplex[][] gi,int square,boolean antilinear){if(value==null)return null;if(role==null)throw MathFailure.invalid("explicit structure role required");RationalComplex[][] a=shape(value,g.length,"module structure"),a2=Qi.mul(a,antilinear?Qi.conj(a):a);if(!Qi.equal(a2,Qi.scale(Qi.identity(g.length),Rational.of(square))))throw MathFailure.invalid("structure square law fails");RationalComplex[][] next=Qi.mul(Qi.mul(g,a),antilinear?Qi.conj(gi):gi);if(role==TensorRole.FIXED_VALUE&&!Qi.equal(a,next))throw MathFailure.invalid("frame violates fixed module structure");return next;}
 public static final class Request implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final ActualAction source,target;
  public final TensorRole betaRole,projectorRole;
  public final Structures structures;
  private final RationalComplex[][] gs,gt,link,loop,beta,projector;
  public Request(ActualAction s,ActualAction t,RationalComplex[][] a,RationalComplex[][] b,RationalComplex[][] T,RationalComplex[][] H,RationalComplex[][] be,TensorRole br,RationalComplex[][] P,TensorRole pr){this(s,t,a,b,T,H,be,br,P,pr,null);}
  public Request(ActualAction s,ActualAction t,RationalComplex[][] a,RationalComplex[][] b,RationalComplex[][] T,RationalComplex[][] H,RationalComplex[][] be,TensorRole br,RationalComplex[][] P,TensorRole pr,Structures st){source=s;target=t;gs=cp(a);gt=cp(b);link=cp(T);loop=cp(H);beta=cp(be);projector=cp(P);betaRole=br;projectorRole=pr;structures=st;}
  public boolean valid(){return source!=null&&target!=null&&source.valid()&&target.valid()&&source.dimension==target.dimension&&source.dimension<=16&&gs!=null&&gt!=null&&(beta==null||betaRole!=null)&&(projector==null||projectorRole!=null);}
 }
 public static final class Family implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final mathematics.topology.DerivationProvenance provenance=mathematics.topology.DerivationProvenance.CONDITIONAL;
  public final String premiseOrigin="NEW_CANDIDATE_PREMISE",logicalResult="CONDITIONAL_THEOREM",physicalIdentification="CORE_RELATIVE_MODEL",verification="IMPLEMENTED_UNVERIFIED";
  public final Request parents;
  public final String algebra="explicit End(M), actual supplied positive h (default I); not an inferred P7 product";
  public final String identification="CORE_RELATIVE_MODEL; kinematic conditional theorem; no gauge dynamics";
  public final String arrowKind;
  private final RationalComplex[][] gs,gt,gsi,gti,link,phiSourceLink,loop,beta,projector,hs,ht,complex,real,grading;
  private Family(Request q){
   if(q==null||!q.valid())throw MathFailure.invalid("actual module-space parents, bounded dimensions and tensor roles required");parents=q;int n=q.source.dimension;
   gs=shape(q.gs,n,"source frame");gt=shape(q.gt,n,"target frame");gsi=inv(gs);gti=inv(gt);
   Structures st=q.structures;RationalComplex[][] h0=metric(st==null?null:st.sourceMetric,n),h1=metric(st==null?null:st.targetMetric,n);hs=Qi.mul(Qi.mul(Qi.adjoint(gsi),h0),gsi);ht=Qi.mul(Qi.mul(Qi.adjoint(gti),h1),gti);
   if(st!=null&&st.metricRole==TensorRole.FIXED_VALUE&&(!Qi.equal(h0,hs)||!Qi.equal(h1,ht)))throw MathFailure.invalid("frame violates fixed Hermitian metric");
   complex=st==null?null:structure(st.complex,st.complexRole,gs,gsi,-1,false);real=st==null?null:structure(st.real,st.realRole,gs,gsi,1,true);grading=st==null?null:structure(st.grading,st.gradingRole,gs,gsi,1,false);
   if(q.link==null){link=null;phiSourceLink=null;arrowKind="ABSENT";}else{
    RationalComplex[][] T=shape(q.link,n,"actual link");link=Qi.mul(Qi.mul(gt,T),gsi);
    if(Qi.rank(T)==n){phiSourceLink=cp(T);arrowKind="ALGEBRA_MODULE_ISOMORPHISM";}else{phiSourceLink=null;arrowKind="SUPPLIED_LINEAR_NONINVERTIBLE; no polar/groupoid repair or algebra-map assertion";}
   }
   loop=q.loop==null?null:conj(gs,shape(q.loop,n,"loop holonomy"),gsi);
   if(q.beta==null)beta=null;else{RationalComplex[][] B=shape(q.beta,n,"beta");if(!Qi.equal(B,Qi.transpose(B)))throw MathFailure.invalid("symmetric beta required");RationalComplex[][] transformed=Qi.mul(Qi.mul(Qi.transpose(gsi),B),gsi);if(q.betaRole==TensorRole.FIXED_VALUE&&!Qi.equal(B,transformed))throw MathFailure.invalid("frame does not preserve declared fixed beta");beta=transformed;}
   if(q.projector==null)projector=null;else{RationalComplex[][] P=shape(q.projector,n,"projector");if(!Qi.equal(Qi.mul(P,P),P))throw MathFailure.invalid("actual idempotent required");RationalComplex[][] transformed=conj(gs,P,gsi);if(q.projectorRole==TensorRole.FIXED_VALUE&&!Qi.equal(P,transformed))throw MathFailure.invalid("frame does not preserve declared fixed projector");projector=transformed;}
  }
  public boolean valid(){return parents.valid()&&gs!=null&&gsi!=null;}
  public Request reframedRequest(RationalComplex[][] s,RationalComplex[][] t){return new Request(parents.source,parents.target,Qi.mul(shape(s,gs.length,"next source frame"),gs),Qi.mul(shape(t,gt.length,"next target frame"),gt),parents.link,parents.loop,parents.beta,parents.betaRole,parents.projector,parents.projectorRole,parents.structures);}
  public RationalComplex[][] transformedComplexStructure(){return cp(complex);}public RationalComplex[][] transformedRealStructure(){return cp(real);}public RationalComplex[][] transformedGrading(){return cp(grading);}
  public RationalComplex[][] sourceFrame(){return cp(gs);} public RationalComplex[][] targetFrame(){return cp(gt);}
  public RationalComplex[][] transformedLink(){return cp(link);}public RationalComplex[][] transformedLoop(){return cp(loop);}
  public RationalComplex[][] transformedBeta(){return cp(beta);}public RationalComplex[][] transformedProjector(){return cp(projector);}
  public RationalComplex[][] sourceHermitian(){return cp(hs);}public RationalComplex[][] targetHermitian(){return cp(ht);}
  /** actual algebra automorphism alpha_s(a)=g_s a g_s^-1 */
  public RationalComplex[][] sourceAlgebraImage(RationalComplex[][] a){return conj(gs,shape(a,parents.source.dimension,"algebra element"),gsi);}
  public RationalComplex[][] targetAlgebraImage(RationalComplex[][] a){return conj(gt,shape(a,parents.source.dimension,"algebra element"),gti);}
  public RationalComplex[][] originalPhi(RationalComplex[][] a){if(phiSourceLink==null)throw MathFailure.invalid("no invertible algebra/module arrow supplied");return conj(phiSourceLink,shape(a,gs.length,"algebra element"),inv(phiSourceLink));}
  public RationalComplex[][] transformedPhi(RationalComplex[][] a){if(phiSourceLink==null)throw MathFailure.invalid("missing or singular arrow is NOT an isomorphism");return conj(link,shape(a,gs.length,"algebra element"),inv(link));}
  public RationalComplex[] covariantDifference(RationalComplex[] s,RationalComplex[] t){if(parents.link==null)throw MathFailure.invalid("no transport arrow");if(s==null||t==null||s.length!=gs.length||t.length!=gs.length)throw MathFailure.invalid("section shape");return Qi.sub(Qi.apply(parents.link,s),t);}
 }
 public static Family construct(Request q){return new Family(q);}
 /** Exact joint stabilizer for the fixed h=beta=I4 witness. It is computed INSIDE
  * so4 (the fixed-beta su4 intersection), not by relabelling su4's projector stabilizer. */
 public static final class JointStabilizer implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final Rational rhoSquared;
  public final String scope="fixed h=beta=I4 on the SAME equipped complex four-space; no assertion on A1 or octonion carriers";
  private final RationalComplex[] line;
  private final List<RationalComplex[][]> basis;
  private JointStabilizer(RationalComplex[] z,List<RationalComplex[][]> b,Rational rho){line=z.clone();basis=b;rhoSquared=rho;}
  public int dimension(){return basis.size();}
  public List<RationalComplex[][]> basis(){List<RationalComplex[][]> out=new ArrayList<>();for(RationalComplex[][] X:basis)out.add(cp(X));return out;}
  public RationalComplex[] line(){return line.clone();}
  public boolean valid(){return line.length==4&&basis!=null;}
 }
 public static JointStabilizer fixedQuadraticProjector(RationalComplex[] input){
  if(input==null||input.length!=4)throw MathFailure.invalid("actual nonzero four-component complex line required");RationalComplex[] z=input.clone();for(RationalComplex v:z)if(v==null)throw MathFailure.invalid("null line coordinate");
  RationalComplex h=Qi.ZERO,beta=Qi.ZERO;for(RationalComplex v:z){h=h.add(v.conjugate().multiply(v));beta=beta.add(v.multiply(v));}if(Qi.isZero(h))throw MathFailure.invalid("zero line");
  RationalComplex[][] P=Qi.zero(4,4);for(int i=0;i<4;i++)for(int j=0;j<4;j++)P[i][j]=z[i].multiply(z[j].conjugate()).divide(h);
  List<RationalComplex[][]> so=new ArrayList<>();for(int i=0;i<4;i++)for(int j=i+1;j<4;j++){RationalComplex[][] X=Qi.zero(4,4);X[i][j]=Qi.ONE;X[j][i]=Qi.ONE.negate();so.add(X);}
  List<Rational[]> eq=new ArrayList<>();List<RationalComplex[][]> comm=new ArrayList<>();for(RationalComplex[][] X:so)comm.add(Qi.commutator(X,P));for(int i=0;i<4;i++)for(int j=0;j<4;j++)for(int part=0;part<2;part++){Rational[] row=new Rational[so.size()];for(int k=0;k<so.size();k++)row[k]=part==0?comm.get(k)[i][j].real:comm.get(k)[i][j].imaginary;eq.add(row);}
  List<RationalComplex[][]> out=new ArrayList<>();for(Rational[] c:RationalEchelon.nullspace(eq,so.size())){RationalComplex[][] X=Qi.zero(4,4);for(int k=0;k<c.length;k++)X=Qi.add(X,Qi.scale(so.get(k),c[k]));out.add(X);}
  Rational rho=beta.conjugate().multiply(beta).divide(h.multiply(h)).real;return new JointStabilizer(z,out,rho);
 }
}
