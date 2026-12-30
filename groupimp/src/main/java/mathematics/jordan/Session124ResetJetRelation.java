package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact partial relation induced by an existing DECLARED reset comparator, never a native reset. */
public final class Session124ResetJetRelation {
 private Session124ResetJetRelation(){}
 public static final class Request implements java.io.Serializable {
  public final Session124ConfigurationJets.Result before,after;
  public final Session110Maps.ResetRequest comparator;
  public Request(Session124ConfigurationJets.Result b,Session124ConfigurationJets.Result a,Session110Maps.ResetRequest c){
   need(b!=null&&a!=null&&b.valid()&&a.valid()&&c!=null&&c.valid()&&c.before==b.incidence&&c.after==a.incidence,"identical configuration/declared reset parents; no inferred physical state identification");
   need(c.slice==Session110Velocity.Slice.AFFINE_CONE,"use the declared affine comparator; projective quotient checked separately");before=b;after=a;comparator=c;
  }
  public boolean valid(){return before.valid()&&after.valid()&&comparator.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final int realAdmittedLiftDimension,realBeforeDimension,realAfterDimension,realDomain,realImage,realKernel,realIndeterminacy,realCokernel;
  public final boolean totalRelation,singleValued,allAdmittedLiftsTransport;
  public final String scope="DECLARED_INTERNAL_REAL_LINEAR_RESET_RELATION_ONLY; NO_NATIVE_TRANSITION_OR_PHYSICAL_SCALAR";
  private final RationalComplex[][] liftBasis,landingBasis,leftMap,rightMap;
  private Result(Request r){
   parents=r;Session124ConfigurationJets.Result b=r.before,a=r.after;
   int q=b.tangent.source.spinDimension,n=b.tangent.source.vertices,m=q*n;
   need(q==16&&n==a.tangent.source.vertices&&q==a.tangent.source.spinDimension,"actual existing interleaved real spinor contract");
   Rational[][][] Js=new Rational[n][][];RationalComplex[][] bp=b.tangent.source.parents.labels(),ap=a.tangent.source.parents.labels();
   for(int v=0;v<n;v++){Js[v]=r.comparator.jacobian(v);need(Qi.equal(Session110Maps.realApply(Js[v],Qi.column(bp,v)),Qi.column(ap,v)),"actual comparator base-state transport before taking a differential relation");}
   RationalComplex[][] GB=real(b.basis(Session124ConfigurationJets.Domain.AFFINE_GENERATED)),GA=real(a.basis(Session124ConfigurationJets.Domain.AFFINE_GENERATED));
   RationalComplex[][] outputs=Qi.zero(2*m,GB[0].length);
   for(int j=0;j<GB[0].length;j++)putColumn(outputs,j,pack(apply(Js,unpack(Qi.column(GB,j),q,n),q,n)));
   RationalComplex[][] normals=Qi.transpose(Qi.columns(Qi.kernel(Qi.transpose(GA)),2*m));
   RationalComplex[][] equations=normals.length==0?Qi.zero(1,GB[0].length):Qi.mul(normals,outputs);
   RationalComplex[][] K=Qi.columns(Qi.kernel(equations),GB[0].length),lift=Qi.mul(GB,K),land=Qi.mul(outputs,K);
   liftBasis=lift;landingBasis=land;realAdmittedLiftDimension=K[0].length;
   realBeforeDimension=2*b.orbitQuotientDimension;realAfterDimension=2*a.orbitQuotientDimension;
   leftMap=Qi.zero(realBeforeDimension,realAdmittedLiftDimension);rightMap=Qi.zero(realAfterDimension,realAdmittedLiftDimension);
   for(int j=0;j<realAdmittedLiftDimension;j++){
    RationalComplex[][] u=unpack(Qi.column(lift,j),q,n),v=unpack(Qi.column(land,j),q,n);
    putColumn(leftMap,j,pack(b.quotient(b.project(u))));putColumn(rightMap,j,pack(a.quotient(a.project(v))));
   }
   int joint=Qi.rank(stack(leftMap,rightMap,realAdmittedLiftDimension));
   realDomain=Qi.rank(leftMap);realImage=Qi.rank(rightMap);realKernel=joint-realImage;realIndeterminacy=joint-realDomain;realCokernel=realAfterDimension-realImage;
   need(realKernel>=0&&realIndeterminacy>=0&&realCokernel>=0,"exact linear relation ranks");
   totalRelation=realDomain==realBeforeDimension;singleValued=realIndeterminacy==0;allAdmittedLiftsTransport=realAdmittedLiftDimension==GB[0].length;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] sourceQuotientMap(){return Qi.copy(leftMap);}
  public RationalComplex[][] targetQuotientMap(){return Qi.copy(rightMap);}
  public RationalComplex[][] admissibleLiftBasis(){return Qi.copy(liftBasis);}
  /** Actual affine AFTER images, in the exact same column coordinates as admissibleLiftBasis. */
  public RationalComplex[][] landingLiftBasis(){return Qi.copy(landingBasis);}
  /** A total relation with exactly one output for every input. Does not imply all affine lifts transported. */
  public boolean definesTotalMap(){return totalRelation&&singleValued;}
  /** Exact possible outputs over the zero input class. */
  public RationalComplex[][] indeterminacyBasis(){
   if(realAfterDimension==0||realAdmittedLiftDimension==0)return Qi.zero(realAfterDimension,0);
   if(realBeforeDimension==0)return Qi.columns(Qi.image(rightMap),realAfterDimension);
   RationalComplex[][] b=Qi.mul(rightMap,Qi.columns(Qi.kernel(leftMap),realAdmittedLiftDimension));
   return Qi.columns(Qi.image(b),realAfterDimension);
  }
  /** Evaluate only a single-valued relation on its admitted quotient domain. */
  public RationalComplex[] evaluate(RationalComplex[] x){
   need(singleValued,"relation is multivalued; no canonical output may be supplied");realCoordinates(x,realBeforeDimension);
   if(realBeforeDimension==0)return Qi.zeros(realAfterDimension);
   RationalComplex[] c=coefficientWitness(leftMap,x);
   return realAfterDimension==0?Qi.zeros(0):Qi.apply(rightMap,c);
  }
  /** An affine BEFORE representative for an admitted pair, not a selected native velocity. */
  public RationalComplex[][] liftPair(RationalComplex[] x,RationalComplex[] y){
   realCoordinates(x,realBeforeDimension);realCoordinates(y,realAfterDimension);
   RationalComplex[] xy=Qi.zeros(x.length+y.length);System.arraycopy(x,0,xy,0,x.length);System.arraycopy(y,0,xy,x.length,y.length);
   RationalComplex[] c=xy.length==0?Qi.zeros(realAdmittedLiftDimension):coefficientWitness(stack(leftMap,rightMap,realAdmittedLiftDimension),xy);
   return unpack(Qi.apply(liftBasis,c),parents.before.tangent.source.spinDimension,parents.before.tangent.source.vertices);
  }
  private RationalComplex[] coefficientWitness(RationalComplex[][] a,RationalComplex[] z){
   List<Integer> pivots=Qi.rref(Qi.copy(a));List<RationalComplex[]> columns=new ArrayList<>();for(int j:pivots)columns.add(Qi.column(a,j));
   RationalComplex[] w=Qi.solve(Qi.columns(columns,a.length),z),out=Qi.zeros(realAdmittedLiftDimension);
   for(int j=0;j<pivots.size();j++)out[pivots.get(j)]=w[j];return out;
  }
  private static void realCoordinates(RationalComplex[] x,int n){need(x!=null&&x.length==n,"actual real quotient coordinate length");for(RationalComplex z:x)need(z!=null&&z.imaginary.signum()==0,"actual rational quotient coordinates");}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual declared reset relation request");return new Result(q);}
 public static final class CompositionRequest implements java.io.Serializable {
  public final Result first,second;
  public CompositionRequest(Result f,Result s){need(f!=null&&s!=null&&f.valid()&&s.valid()&&f.parents.after==s.parents.before,"identical middle configuration quotient object");first=f;second=s;}
  public boolean valid(){return first.valid()&&second.valid();}
 }
 public static final class Composition implements java.io.Serializable {
  public final CompositionRequest parents;public final int realDomain,realImage,realIndeterminacy;
  private final RationalComplex[][] graph;
  private Composition(CompositionRequest p){
   parents=p;Result a=p.first,b=p.second;int k=a.realAdmittedLiftDimension,l=b.realAdmittedLiftDimension;
   RationalComplex[][] match=Qi.zero(Math.max(1,a.realAfterDimension),k+l);
   for(int i=0;i<a.realAfterDimension;i++){
    System.arraycopy(a.rightMap[i],0,match[i],0,k);for(int j=0;j<l;j++)match[i][k+j]=b.leftMap[i][j].negate();
   }
   RationalComplex[][] w=Qi.columns(Qi.kernel(match),k+l);int c=k+l==0?0:w[0].length;
   RationalComplex[][] x=Qi.zero(a.realBeforeDimension,c),y=Qi.zero(b.realAfterDimension,c);
   for(int j=0;j<c;j++){
    RationalComplex[] v=Qi.column(w,j);if(a.realBeforeDimension>0)putColumn(x,j,Qi.apply(a.leftMap,Arrays.copyOfRange(v,0,k)));
    if(b.realAfterDimension>0)putColumn(y,j,Qi.apply(b.rightMap,Arrays.copyOfRange(v,k,k+l)));
   }
   realDomain=Qi.rank(x);realImage=Qi.rank(y);RationalComplex[][] xy=stack(x,y,c);
   graph=xy.length==0?Qi.zero(0,0):Qi.columns(Qi.image(xy),xy.length);realIndeterminacy=Qi.rank(graph)-realDomain;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] graph(){return Qi.copy(graph);}
 }
 public static Composition compose(CompositionRequest q){need(q!=null&&q.valid(),"actual pair of quotient relations");return new Composition(q);}
 private static RationalComplex[][] real(RationalComplex[][] b){return Qi.fromRational(Qi.realify(b));}
 private static RationalComplex[] pack(RationalComplex[] z){RationalComplex[] r=Qi.zeros(2*z.length);for(int i=0;i<z.length;i++){r[i]=Qi.of(z[i].real);r[z.length+i]=Qi.of(z[i].imaginary);}return r;}
 private static RationalComplex[] pack(RationalComplex[][] b){return pack(Session110Deformation.flatten(Qi.transpose(b)));}
 private static RationalComplex[][] unpack(RationalComplex[] z,int q,int n){
  RationalComplex[][] a=Qi.zero(q,n);int m=q*n;for(int v=0;v<n;v++)for(int i=0;i<q;i++){int j=v*q+i;a[i][v]=new RationalComplex(z[j].real,z[m+j].real);}return a;
 }
 private static RationalComplex[][] apply(Rational[][][] js,RationalComplex[][] u,int q,int n){
  RationalComplex[][] r=Qi.zero(q,n);for(int v=0;v<n;v++){RationalComplex[] z=Session110Maps.realApply(js[v],Qi.column(u,v));for(int i=0;i<q;i++)r[i][v]=z[i];}return r;
 }
 private static void putColumn(RationalComplex[][] m,int j,RationalComplex[] z){need(m.length==z.length,"actual column size");for(int i=0;i<m.length;i++)m[i][j]=z[i];}
 private static RationalComplex[][] stack(RationalComplex[][] a,RationalComplex[][] b,int c){RationalComplex[][] m=Qi.zero(a.length+b.length,c);for(int i=0;i<a.length;i++)m[i]=a[i].clone();for(int i=0;i<b.length;i++)m[a.length+i]=b[i].clone();return m;}
}
