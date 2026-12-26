package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.*;
import java.util.*;
import static mathematics.jordan.TannakianCategoryObject.*;

/** Actual induced coefficient arrows and factored multilinear evaluators.
 * Generic input provenance remains supplied here; Session106Generated retains
 * the actual quotient provenance when these operations consume generated K. */
public final class Session106Couplings {
 private Session106Couplings(){}
 private static void need(boolean b,String s){if(!b)throw MathFailure.invalid("S106 coupling: "+s);}
 static RationalComplex[][][] transpose(RationalComplex[][][] A){RationalComplex[][][] B=new RationalComplex[A[0].length][A.length][];for(int i=0;i<A.length;i++)for(int j=0;j<A[0].length;j++)B[j][i]=A[i][j].clone();return B;}
 static RationalComplex[][][] kron(Session94Field K,RationalComplex[][][] A,RationalComplex[][][] B){RationalComplex[][][] C=K.zeroM(A.length*B.length,A[0].length*B[0].length);for(int i=0;i<A.length;i++)for(int j=0;j<A[0].length;j++)for(int k=0;k<B.length;k++)for(int l=0;l<B[0].length;l++)C[i*B.length+k][j*B[0].length+l]=K.mul(A[i][j],B[k][l]);return C;}
 static RationalComplex[][][] cp(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++){b[i]=new RationalComplex[a[i].length][];for(int j=0;j<a[i].length;j++)b[i][j]=a[i][j].clone();}return b;}
 static RationalComplex[][][] bar(Session94Field K,RationalComplex[][][] A){RationalComplex[][][] B=K.zeroM(A.length,A[0].length);for(int i=0;i<A.length;i++)for(int j=0;j<A[0].length;j++)B[i][j]=K.conj(A[i][j]);return B;}
 static Session94Field field(ExteriorModuleFamily f){return Session94Field.fromRadicands(f.even.radicands());}
 static Session94Field field(ExteriorModuleFamily.CommonFamily f){return Session94Field.fromRadicands(f.parents.radicands());}
 static RationalComplex[][][] extend(ExteriorModuleFamily.CommonFamily f,Session94Field K,RationalComplex[][][] a){return ExteriorModuleFamily.extendField(field(f),K,a);}
 static void shape(Session94Field K,RationalComplex[][][] a,int r,int c){need(a!=null&&a.length==r&&r>0&&r<=64&&c>0&&c<=64,"bounded actual matrix");for(RationalComplex[][] row:a){need(row!=null&&row.length==c,"matrix shape");for(RationalComplex[] z:row){need(z!=null&&z.length==K.n,"exact field mask");for(RationalComplex x:z)need(x!=null,"non-null field coefficient");}}}
 public static final class TransportRequest implements java.io.Serializable {
  public final ExteriorModuleFamily.CommonFamily source,target;
  private final List<RationalComplex[][][]> simple,ambient;
  private final RationalComplex[][][] lieCoordinates;public final List<Rational> radicands;public final boolean conjugatesSource;
  public TransportRequest(ExteriorModuleFamily.CommonFamily s,ExteriorModuleFamily.CommonFamily t,List<RationalComplex[][][]> r,List<RationalComplex[][][]> a){this(s,t,r,a,null);}
  public TransportRequest(ExteriorModuleFamily.CommonFamily s,ExteriorModuleFamily.CommonFamily t,List<RationalComplex[][][]> r,List<RationalComplex[][][]> a,RationalComplex[][][] lie){this(s,t,r,a,lie,false);}
  public TransportRequest(ExteriorModuleFamily.CommonFamily s,ExteriorModuleFamily.CommonFamily t,List<RationalComplex[][][]> r,List<RationalComplex[][][]> a,RationalComplex[][][] lie,boolean conjugate){conjugatesSource=conjugate;need(s!=null&&t!=null&&s.valid()&&t.valid(),"actual evaluated parents");need(lie!=null||s.parents.family==t.parents.family,"heterogeneous actual parents require an explicit Lie comparison");need(r!=null&&a!=null&&r.size()==s.parents.family.blocks.size()&&a.size()==r.size()&&t.parents.family.blocks.size()==r.size(),"every charged and neutral sector arrow");need(s.dimension==t.dimension,"equal-rank invertible coefficient arrow");source=s;target=t;simple=new ArrayList<>();ambient=new ArrayList<>();List<Rational> rs=new ArrayList<>(s.parents.radicands());rs.addAll(t.parents.radicands());Session94Field K=Session94Field.fromRadicands(rs);need(K.k<=6,"supported joined field has at most six independent radicals");List<Rational> joined=new ArrayList<>();for(java.math.BigInteger p:K.p)joined.add(Rational.of(p));radicands=Collections.unmodifiableList(joined);int ng=s.parents.family.even.labels().size();if(lie==null)lieCoordinates=K.idM(ng);else{shape(K,lie,t.parents.family.even.labels().size(),ng);lieCoordinates=cp(lie);}for(int i=0;i<r.size();i++){int d=s.parents.family.blocks.get(i).dimension;need(t.parents.family.blocks.get(i).dimension==d,"matching actual simple sector dimensions");shape(K,r.get(i),d,d);shape(K,a.get(i),d*s.dimension,d*s.dimension);simple.add(cp(r.get(i)));ambient.add(cp(a.get(i)));}}
  public boolean valid(){return source!=null&&target!=null;}
 }
 public static final class Transport implements java.io.Serializable {
  public final TransportRequest parents;public final int dimension;public final int checkedEntries;private final RationalComplex[][][] k;
  public final String normalization="ACTUAL_SUPPLIED_SIMPLE_ARROW_FIXED; rescaling that arrow inversely rescales K, no preferred scalar trivialization";
  private Transport(TransportRequest p,RationalComplex[][][] a,int n){parents=p;k=cp(a);dimension=a.length;checkedEntries=n;}
  public RationalComplex[][][] matrix(){return cp(k);}public boolean valid(){return parents.valid();}
  /** Matrix inverse; the inverse of a semilinear ARROW also conjugates it. */
  public RationalComplex[][][] inverse(){return Session95Wedderburn.inv(Session94Field.fromRadicands(parents.radicands),k);}
  public Transport reverse(){Session94Field K=Session94Field.fromRadicands(parents.radicands);List<RationalComplex[][][]> rs=new ArrayList<>(),as=new ArrayList<>();for(RationalComplex[][][] r:parents.simple){RationalComplex[][][] a=Session95Wedderburn.inv(K,r);rs.add(parents.conjugatesSource?bar(K,a):a);}for(RationalComplex[][][] r:parents.ambient){RationalComplex[][][] a=Session95Wedderburn.inv(K,r);as.add(parents.conjugatesSource?bar(K,a):a);}RationalComplex[][][] lie=Session95Wedderburn.inv(K,parents.lieCoordinates);if(parents.conjugatesSource)lie=bar(K,lie);List<Rational> joined=new ArrayList<>(parents.target.parents.radicands());joined.addAll(parents.source.parents.radicands());Session94Field reverseField=Session94Field.fromRadicands(joined);List<RationalComplex[][][]> rr=new ArrayList<>(),aa=new ArrayList<>();for(RationalComplex[][][] x:rs)rr.add(ExteriorModuleFamily.extendField(K,reverseField,x));for(RationalComplex[][][] x:as)aa.add(ExteriorModuleFamily.extendField(K,reverseField,x));return induce(new TransportRequest(parents.target,parents.source,rr,aa,ExteriorModuleFamily.extendField(K,reverseField,lie),parents.conjugatesSource));}
 }
 public static Transport induce(TransportRequest q){need(q!=null&&q.valid(),"transport request");ExteriorModuleFamily f=q.source.parents.family;Session94Field K=Session94Field.fromRadicands(q.radicands);int n=q.source.dimension;RationalComplex[][][] common=null;int entries=0;
  List<RationalComplex[][][]> es=new ArrayList<>(),et=new ArrayList<>();for(RationalComplex[][][] x:q.source.evaluations()){RationalComplex[][][] u=extend(q.source,K,x);es.add(q.conjugatesSource?bar(K,u):u);}for(RationalComplex[][][] x:q.target.evaluations())et.add(extend(q.target,K,x));for(int s=0;s<f.blocks.size();s++){
   ActualAction R=f.blocks.get(s).action;need(R.hom(R).dimension==1,"absolute Schur endomorphism algebra must be scalars");RationalComplex[][][] r=q.simple.get(s),a=q.ambient.get(s);need(K.rank(r)==R.dimension&&K.rank(a)==a.length,"invertible actual overlap maps");
   // The normalized simple arrow must actually intertwine the specified generator tuple.
   List<RationalComplex[][][]> sx=ExteriorModuleFamily.rebase(R,K),tx=ExteriorModuleFamily.rebase(q.target.parents.family.blocks.get(s).action,K);for(int g=0;g<sx.size();g++){RationalComplex[][][] X=K.zeroM(R.dimension,R.dimension);for(int j=0;j<tx.size();j++)X=K.addM(X,K.scaleM(tx.get(j),q.lieCoordinates[j][g]));need(K.eqM(K.mulM(X,r),K.mulM(r,q.conjugatesSource?bar(K,sx.get(g)):sx.get(g))),"actual simple arrow does not intertwine supplied Lie comparison");}
   RationalComplex[][][] B=K.mulM(Session95Wedderburn.inv(K,et.get(s)),K.mulM(a,es.get(s)));RationalComplex[][][] C=K.mulM(kron(K,Session95Wedderburn.inv(K,r),K.idM(n)),B),k=K.zeroM(n,n);for(int i=0;i<n;i++)for(int j=0;j<n;j++)k[i][j]=C[i][j];
   need(K.eqM(B,kron(K,r,k)),"ambient arrow does not factor through the supplied simple map, every entry");need(K.rank(k)==n,"invertible induced coefficient map");if(common==null)common=k;else need(K.eqM(common,k),"actual charged/neutral coefficient arrows disagree");entries+=B.length*B.length;
  }return new Transport(q,common,entries);
 }
 public static void cell(List<Transport> path){need(path!=null&&!path.isEmpty(),"explicit nonempty cell");List<Rational> rs=new ArrayList<>();for(Transport t:path)rs.addAll(t.parents.radicands);Session94Field K=Session94Field.fromRadicands(rs);RationalComplex[][][] p=K.idM(path.get(0).dimension);boolean conjugate=false;ExteriorModuleFamily.CommonFamily at=path.get(0).parents.source;for(Transport t:path){need(t.parents.source==at,"actual cell endpoints");p=K.mulM(ExteriorModuleFamily.extendField(Session94Field.fromRadicands(t.parents.radicands),K,t.k),t.parents.conjugatesSource?bar(K,p):p);conjugate^=t.parents.conjugatesSource;at=t.parents.target;}need(!conjugate&&at==path.get(0).parents.source&&K.eqM(p,K.idM(p.length)),"coefficient cell is not identity");}
 /** Coefficient covariance is a section law, NEVER a parallelism condition. */
 public static RationalComplex[][][] covary(Transport t,RationalComplex[][][] Y){Session94Field K=Session94Field.fromRadicands(t.parents.radicands);shape(K,Y,t.dimension,t.dimension);RationalComplex[][][] ki=t.inverse();return K.mulM(transpose(ki),K.mulM(t.parents.conjugatesSource?bar(K,Y):Y,ki));}
 public static final class CovarianceRequest implements java.io.Serializable {
  public final Result source,target;public final Transport arrow;public final int tensor;
  private final RationalComplex[][][] coefficient,first,second,scalar;
  public CovarianceRequest(Result s,Result t,Transport e,int i,RationalComplex[][][] Y,RationalComplex[][][] u,RationalComplex[][][] v,RationalComplex[][][] h){need(s!=null&&t!=null&&e!=null&&s.valid()&&t.valid()&&e.valid(),"actual coupling/arrow parents");need(s.parents.family==e.parents.source&&t.parents.family==e.parents.target&&s.parents.scalars==t.parents.scalars,"actual source/target evaluation parents");need(i>=0&&i<s.tensors.size()&&s.tensors.size()==t.tensors.size(),"compatible tensor index");source=s;target=t;arrow=e;tensor=i;Session94Field K=field(s.parents.family);Tensor g=s.tensors.get(i);int n=e.dimension;shape(K,Y,n,n);shape(K,u,n*g.gaugeParent.first.dimension,1);shape(K,v,n*g.gaugeParent.second.dimension,1);shape(K,h,g.gauge.length,1);coefficient=cp(Y);first=cp(u);second=cp(v);scalar=cp(h);}
  public boolean valid(){return source!=null&&target!=null&&arrow!=null;}
 }
 public static final class Covariance implements java.io.Serializable {
  public final CovarianceRequest parents;private final RationalComplex[] sourceValue,targetValue;
  private Covariance(CovarianceRequest q,RationalComplex[] a,RationalComplex[] b){parents=q;sourceValue=a.clone();targetValue=b.clone();}
  public boolean valid(){return parents.valid();}public RationalComplex[] sourceValue(){return sourceValue.clone();}public RationalComplex[] targetValue(){return targetValue.clone();}
 }
 public static Covariance evaluateGlobal(CovarianceRequest q){need(q!=null&&q.valid(),"global evaluator request");Session94Field K=field(q.source.parents.family);Tensor g=q.source.tensors.get(q.tensor);int i=q.source.parents.scalars.parent.blocks.indexOf(g.gaugeParent.first),j=q.source.parents.scalars.parent.blocks.indexOf(g.gaugeParent.second);RationalComplex[] a=q.source.evaluate(q.tensor,q.coefficient,q.first,q.second,q.scalar),b=q.target.evaluate(q.tensor,covary(q.arrow,q.coefficient),K.mulM(q.arrow.parents.ambient.get(i),q.first),K.mulM(q.arrow.parents.ambient.get(j),q.second),q.scalar);need(K.eq(a,b),"actual ambient trilinear overlap evaluation square");return new Covariance(q,a,b);}
 public enum Symmetry { GENERAL, SYMMETRIC, ALTERNATING }
 public static final class Coefficients implements java.io.Serializable {
  public final int dimension;public final Symmetry symmetry;private final List<RationalComplex[][][]> basis;
  private Coefficients(int n,Symmetry s,List<RationalComplex[][][]> b){dimension=n;symmetry=s;basis=b;}
  public List<RationalComplex[][][]> basis(){List<RationalComplex[][][]> a=new ArrayList<>();for(RationalComplex[][][] b:basis)a.add(cp(b));return a;}
 }
 public static Coefficients coefficients(Session94Field K,int n,Symmetry s){need(n>0&&n<=64&&s!=null,"bounded coefficient domain");List<RationalComplex[][][]> b=new ArrayList<>();for(int i=0;i<n;i++)for(int j=0;j<n;j++){if(s!=Symmetry.GENERAL&&(s==Symmetry.SYMMETRIC?j<i:j<=i))continue;RationalComplex[][][] a=K.zeroM(n,n);a[i][j]=K.one();if(s!=Symmetry.GENERAL&&i!=j)a[j][i]=K.of(s==Symmetry.SYMMETRIC?Qi.ONE:Qi.of(-1,0));b.add(a);}return new Coefficients(n,s,b);}
 public static final class Request implements java.io.Serializable {
  public final ExteriorModuleFamily.ScalarYukawa scalars;public final ExteriorModuleFamily.CommonFamily family;
  public Request(ExteriorModuleFamily.ScalarYukawa s,ExteriorModuleFamily.CommonFamily f){need(s!=null&&f!=null&&s.valid()&&f.valid()&&s.parent==f.parents.family,"same actual scalar/common-family parents");scalars=s;family=f;}
  public boolean valid(){return scalars!=null&&family!=null;}
 }
 public static final class Tensor implements java.io.Serializable {
  public final ExteriorModuleFamily.YukawaChannel gaugeParent;public final int gaugeIndex;public final Coefficients coefficients;
  private final RationalComplex[][][] gauge;
  private Tensor(ExteriorModuleFamily.YukawaChannel y,int i,RationalComplex[][][] g,Coefficients c){gaugeParent=y;gaugeIndex=i;gauge=cp(g);coefficients=c;}
  public RationalComplex[][][] gauge(){return cp(gauge);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final List<Tensor> tensors;public final Coefficients majorana;public final List<Integer> neutralSectors;
  private Result(Request p,List<Tensor> ts,Coefficients m,List<Integer> ns){parents=p;tensors=Collections.unmodifiableList(ts);majorana=m;neutralSectors=Collections.unmodifiableList(ns);}
  public boolean valid(){return parents.valid();}
  /** Evaluate actual ambient matter vectors through inverse E, then the actual
   * gauge Hom tensor, scalar vector and arbitrary coefficient matrix. */
  public RationalComplex[] evaluate(int tensor,RationalComplex[][][] Y,RationalComplex[][][] u,RationalComplex[][][] v,RationalComplex[][][] scalar){return evaluateOver(parents.family.parents.radicands(),tensor,Y,u,v,scalar);}
  public RationalComplex[] evaluateOver(List<Rational> rs,int tensor,RationalComplex[][][] Y,RationalComplex[][][] u,RationalComplex[][][] v,RationalComplex[][][] scalar){need(tensor>=0&&tensor<tensors.size(),"tensor index");Tensor t=tensors.get(tensor);Session94Field K=Session94Field.fromRadicands(rs);RationalComplex[][][] gauge=ExteriorModuleFamily.extendField(field(parents.family),K,t.gauge);int n=parents.family.dimension,a=t.gaugeParent.first.dimension,b=t.gaugeParent.second.dimension,h=t.gauge.length;shape(K,Y,n,n);shape(K,u,a*n,1);shape(K,v,b*n,1);shape(K,scalar,h,1);validateSymmetry(K,Y,t.coefficients.symmetry);
   List<RationalComplex[][][]> E=new ArrayList<>();for(RationalComplex[][][] e:parents.family.evaluations())E.add(extend(parents.family,K,e));int i=parents.scalars.parent.blocks.indexOf(t.gaugeParent.first),j=parents.scalars.parent.blocks.indexOf(t.gaugeParent.second);RationalComplex[][][] x=K.mulM(Session95Wedderburn.inv(K,E.get(i)),u),y=K.mulM(Session95Wedderburn.inv(K,E.get(j)),v);RationalComplex[] out=K.zero();for(int r=0;r<h;r++)for(int c=0;c<a;c++)for(int d=0;d<b;d++)for(int k=0;k<n;k++)for(int l=0;l<n;l++)out=K.add(out,K.mul(K.mul(gauge[r][c*b+d],scalar[r][0]),K.mul(Y[k][l],K.mul(x[c*n+k][0],y[d*n+l][0]))));return out;
  }
  public RationalComplex[] majorana(RationalComplex[][][] M,RationalComplex[][][] u,RationalComplex[][][] v){return majoranaOver(parents.family.parents.radicands(),M,u,v);}
  public RationalComplex[] majoranaOver(List<Rational> rs,RationalComplex[][][] M,RationalComplex[][][] u,RationalComplex[][][] v){need(!neutralSectors.isEmpty(),"no gauge-trivial neutral sector");Session94Field K=Session94Field.fromRadicands(rs);int n=parents.family.dimension;shape(K,M,n,n);shape(K,u,n,1);shape(K,v,n,1);validateSymmetry(K,M,Symmetry.SYMMETRIC);List<RationalComplex[][][]> E=parents.family.evaluations();RationalComplex[][][] ei=Session95Wedderburn.inv(K,extend(parents.family,K,E.get(neutralSectors.get(0)))),x=K.mulM(ei,u),y=K.mulM(ei,v);RationalComplex[] z=K.zero();for(int i=0;i<n;i++)for(int j=0;j<n;j++)z=K.add(z,K.mul(M[i][j],K.mul(x[i][0],y[j][0])));return z;}
 }
 private static void validateSymmetry(Session94Field K,RationalComplex[][][] Y,Symmetry s){if(s==Symmetry.GENERAL)return;RationalComplex[][][] t=transpose(Y);if(s==Symmetry.ALTERNATING)t=K.scaleM(t,K.of(Qi.of(-1,0)));need(K.eqM(Y,t),"wrong coefficient exchange symmetry");}
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual coupling parents");Session94Field K=field(p.family);List<Tensor> ts=new ArrayList<>();for(ExteriorModuleFamily.YukawaChannel y:p.scalars.channels){int i=0;for(RationalComplex[][][] raw:y.tensors.basis()){RationalComplex[][][] g=ExteriorModuleFamily.extendField(field(p.scalars.parent),K,raw);
   if(y.first!=y.second)ts.add(new Tensor(y,i,g,coefficients(K,p.family.dimension,Symmetry.GENERAL)));
   else for(int sign:new int[]{1,-1}){int d=y.first.dimension;RationalComplex[][][] t=K.zeroM(g.length,d*d);for(int r=0;r<g.length;r++)for(int a=0;a<d;a++)for(int b=0;b<d;b++)t[r][a*d+b]=K.scale(K.add(g[r][a*d+b],K.scale(g[r][b*d+a],Qi.of(sign,0))),Qi.of(Rational.of(1,2)));if(!K.isZeroM(t))ts.add(new Tensor(y,i,t,coefficients(K,p.family.dimension,sign==1?Symmetry.SYMMETRIC:Symmetry.ALTERNATING)));}i++;}}
  List<Integer> ns=new ArrayList<>();for(int i=0;i<p.scalars.parent.blocks.size();i++){ActualAction a=p.scalars.parent.blocks.get(i).action;boolean trivial=true;for(RationalComplex[][][] x:ExteriorModuleFamily.rebase(a,K))if(!K.isZeroM(x))trivial=false;if(trivial)ns.add(i);}return new Result(p,ts,coefficients(K,p.family.dimension,Symmetry.SYMMETRIC),ns);
 }
}
