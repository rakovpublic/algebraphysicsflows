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
 /** Finite presented overlap skeleton with independently supplied left Weyl
  * lifts. NOT a reconstructed tangent bundle or proof of Spin on a manifold. */
 public static final class FieldArrow implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final int source,target;public final ExteriorModuleFamily.FockRequest transition,connection;
  private final RationalComplex[][] weyl;
  public FieldArrow(int s,int t,ExteriorModuleFamily.FockRequest g,RationalComplex[][] l,ExteriorModuleFamily.FockRequest a){source=s;target=t;transition=g;weyl=shape(l,2,"independent SL(2,C) Weyl lift");connection=a;}
  public RationalComplex[][] weyl(){return cp(weyl);}
 }
 public static final class FieldSkeletonRequest implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final ExteriorModuleFamily family;public final int vertices;public final List<FieldArrow> arrows;private final List<int[]> cells;
  public final String basePremise="PRESENTED_FINITE_OVERLAP_TWO_SKELETON; supplied independent SL(2,C) lifts; conventional LEFT_WEYL domain, no native mirror projection; no tangent/manifold identification";
  public FieldSkeletonRequest(ExteriorModuleFamily f,int v,List<FieldArrow> as,List<int[]> relators){if(f==null||!f.valid()||v<1||v>16||as==null||as.size()>32||relators==null||relators.size()>32)throw MathFailure.invalid("bounded actual overlap skeleton required");family=f;vertices=v;arrows=Collections.unmodifiableList(new ArrayList<>(as));List<int[]> c=new ArrayList<>();for(int[] x:relators){if(x==null||x.length<1||x.length>32)throw MathFailure.invalid("explicit nonempty cell boundary required");c.add(x.clone());}cells=Collections.unmodifiableList(c);}
  public boolean valid(){return family.valid()&&vertices>0;}
  public List<int[]> cells(){List<int[]> out=new ArrayList<>();for(int[] c:cells)out.add(c.clone());return out;}
 }
 public static final class FieldSkeleton implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final FieldSkeletonRequest parents;public final List<ExteriorModuleFamily.FockImplementer> transitions,connections;public final int checkedCells,lorentzCommutationSquares;
  public final String scope="CONDITIONAL_ASSOCIATED_LEFT_WEYL_REPRESENTATION_ON_DECLARED_TWO_SKELETON_ONLY; Spin lifts and internal transitions satisfy every declared cell; connection links may have holonomy; no full-manifold/global-anomaly/native-handedness claim";
  private final List<RationalMatrix> lorentz;
  private FieldSkeleton(FieldSkeletonRequest q,List<ExteriorModuleFamily.FockImplementer> ts,List<ExteriorModuleFamily.FockImplementer> cs,List<RationalMatrix> ls,int squares){parents=q;transitions=Collections.unmodifiableList(ts);connections=Collections.unmodifiableList(cs);lorentz=ls;checkedCells=q.cells.size();lorentzCommutationSquares=squares;}
  public boolean valid(){return parents.valid()&&checkedCells==parents.cells.size();}
  public List<RationalMatrix> lorentzVectorMaps(){return Collections.unmodifiableList(lorentz);}
 }
 /** X -> L X L^dagger on Hermitian 2x2 matrices, in (1,sigma1,sigma2,sigma3).
  * det L=1 implies the real Minkowski determinant t^2-x^2-y^2-z^2. */
 private static RationalMatrix s105Lorentz(RationalComplex[][] L){RationalComplex det=L[0][0].multiply(L[1][1]).subtract(L[0][1].multiply(L[1][0]));if(!det.equals(Qi.ONE))throw MathFailure.invalid("SL(2,C), not orientability or internal spin parity, is required");RationalComplex[][][] P={Qi.identity(2),{{Qi.ZERO,Qi.ONE},{Qi.ONE,Qi.ZERO}},{{Qi.ZERO,Qi.I.negate()},{Qi.I,Qi.ZERO}},{{Qi.ONE,Qi.ZERO},{Qi.ZERO,Qi.ONE.negate()}}};Rational[][] M=new Rational[4][4];for(int j=0;j<4;j++){RationalComplex[][] X=Qi.mul(Qi.mul(L,P[j]),Qi.adjoint(L));RationalComplex[] v={X[0][0].add(X[1][1]),X[0][1].add(X[1][0]),X[1][0].subtract(X[0][1]).divide(Qi.I),X[0][0].subtract(X[1][1])};for(int i=0;i<4;i++){if(v[i].imaginary.signum()!=0)throw MathFailure.invalid("real Lorentz image required");M[i][j]=v[i].real.divide(Rational.of(2));}}RationalMatrix g=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.of(-1),Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.of(-1),Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.of(-1)}}),R=new RationalMatrix(M);if(!R.transpose().multiply(g).multiply(R).equals(g))throw MathFailure.invalid("actual Lorentz quadratic law failed");return R;}
 public static FieldSkeleton fieldSkeleton(FieldSkeletonRequest q){
  if(q==null||!q.valid())throw MathFailure.invalid("actual skeleton and independent Weyl lifts required");Session94Field K=Session94Field.fromRadicands(q.family.even.radicands());List<ExteriorModuleFamily.FockImplementer> ts=new ArrayList<>(),cs=new ArrayList<>();List<RationalMatrix> ls=new ArrayList<>();int squares=0;
  for(FieldArrow a:q.arrows){if(a==null||a.source<0||a.target<0||a.source>=q.vertices||a.target>=q.vertices||a.transition==null||a.transition.family!=q.family||(a.connection!=null&&a.connection.family!=q.family))throw MathFailure.invalid("same ACTUAL family and actual endpoints required; missing transitions are not identities");ts.add(ExteriorModuleFamily.fockImplementer(a.transition));cs.add(a.connection==null?null:ExteriorModuleFamily.fockImplementer(a.connection));ls.add(s105Lorentz(a.weyl));
   for(ExteriorModuleFamily.Block b:q.family.blocks)for(RationalComplex[][][] X:b.action.matrices())for(int u=0;u<2;u++)for(int v=0;v<2;v++){int n=2*b.dimension;RationalComplex[][][] I=K.zeroM(n,n),L=K.zeroM(n,n);for(int i=0;i<b.dimension;i++)for(int j=0;j<b.dimension;j++)for(int k=0;k<2;k++)I[2*i+k][2*j+k]=X[i][j];for(int i=0;i<b.dimension;i++)L[2*i+u][2*i+v]=K.one();if(!K.eqM(K.mulM(I,L),K.mulM(L,I)))throw MathFailure.invalid("independent Weyl/internal actions must commute sectorwise");squares++;}}
  for(int[] cell:q.cells){int start=-1,last=-1;RationalComplex[][] W=Qi.identity(2);RationalComplex[][][] M=K.idM(q.family.even.dimension),D=K.idM(q.family.fundamental.dimension);for(int signed:cell){int i=Math.abs(signed)-1;if(signed==0||i<0||i>=q.arrows.size())throw MathFailure.invalid("missing signed edge in actual cell boundary");FieldArrow a=q.arrows.get(i);int s=signed>0?a.source:a.target,t=signed>0?a.target:a.source;if(start<0){start=s;last=s;}if(s!=last)throw MathFailure.invalid("noncomposable cell boundary");last=t;RationalComplex[][] l=signed>0?a.weyl:inv(a.weyl);W=Qi.mul(l,W);RationalComplex[][][] m=ts.get(i).evenGroup(),d=ts.get(i).fundamentalGroup();if(signed<0){m=Session95Wedderburn.inv(K,m);d=Session95Wedderburn.inv(K,d);}M=K.mulM(m,M);D=K.mulM(d,D);}if(last!=start||!Qi.equal(W,Qi.identity(2))||!K.eqM(M,K.idM(M.length))||!K.eqM(D,K.idM(D.length)))throw MathFailure.invalid("actual matter/scalar/Spin two-cell relator failed; SO identity cannot erase a minus Spin sign");}
  return new FieldSkeleton(q,ts,cs,ls,squares);
 }
 /** Euler obstruction is independent of Spin. This is a theorem applied to a
  * supplied Euler characteristic of a closed oriented 4-manifold, not a
  * computation of that characteristic or a manifold-recognition algorithm. */
 public enum FoldSection { GLOBAL_SECTION_ADMISSIBLE_NOT_SUPPLIED, LOCAL_SECTIONS_WITH_DEFECTS_REQUIRED }
 public static FoldSection closedOrientedFourFoldSection(java.math.BigInteger euler){if(euler==null)throw MathFailure.invalid("actual Euler characteristic premise required");return euler.signum()==0?FoldSection.GLOBAL_SECTION_ADMISSIBLE_NOT_SUPPLIED:FoldSection.LOCAL_SECTIONS_WITH_DEFECTS_REQUIRED;}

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
