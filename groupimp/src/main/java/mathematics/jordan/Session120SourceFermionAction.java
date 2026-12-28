package mathematics.jordan;

import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Finite, equipped full-coefficient transfer on the SAME S118/S119 source.
 * All coefficient indices are retained in blocks: they are NOT identified with
 * spin, internal states or families by their size. A nonlocal D is allowed.
 * This computes action pullback even when D or J does not preserve the profile.
 * It neither defines the physical source nor adopts a metric/J/domain. */
public final class Session120SourceFermionAction {
 private Session120SourceFermionAction() {}
 private static RationalComplex[][][] copy3(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++)b[i]=Qi.copy(a[i]);return b;}
 private static RationalComplex[][][][] copy4(RationalComplex[][][][] a){RationalComplex[][][][] b=new RationalComplex[a.length][][][];for(int i=0;i<a.length;i++)b[i]=copy3(a[i]);return b;}
 private static void shape3(RationalComplex[][][] a,int n,int q){need(a!=null&&a.length==n,"one actual local coefficient matrix per source label");for(RationalComplex[][] b:a)Session107TensorLaws.shape(b,q,q);}
 private static void shape4(RationalComplex[][][][] a,int n,int q){need(a!=null&&a.length==n,"actual full source operator block rows");for(RationalComplex[][][] b:a)shape3(b,n,q);}
 public static final class Request implements java.io.Serializable {
  public final Session119SourceDomain.Result source;
  public final int coefficientDimension,realSquare;
  public final RationalComplex normalization;
  private final RationalComplex[][][] real,metric,frames;
  private final RationalComplex[][][][] operator;
  public Request(Session119SourceDomain.Result s,int q,int square,RationalComplex alpha,RationalComplex[][][] m,RationalComplex[][][] g,RationalComplex[][][] x,RationalComplex[][][][] d){
   need(s!=null&&s.valid()&&q>0&&(square==1||square==-1)&&alpha!=null,"actual source, positive coefficient dimension, real-structure square and action normalization");
   int n=s.vertices;shape3(m,n,q);shape3(g,n,q);shape3(x,n,q);shape4(d,n,q);
   for(int v=0;v<n;v++){
    need(Qi.equal(Qi.mul(m[v],Qi.conj(m[v])),Qi.scale(Qi.identity(q),Qi.of(square,0))),"actual represented J square");
    need(Qi.equal(Qi.adjoint(g[v]),g[v]),"Hermitian supplied pairing, possibly degenerate/indefinite");
    need(Qi.equal(Qi.mul(Qi.adjoint(m[v]),Qi.mul(g[v],m[v])),Qi.conj(g[v])),"actual anti-isometry of supplied pairing");
    need(Qi.rank(x[v])==q,"invertible supplied local inclusion frame, not physical adoption");
   }
   source=s;coefficientDimension=q;realSquare=square;normalization=alpha;
   real=copy3(m);metric=copy3(g);frames=copy3(x);operator=copy4(d);
  }
  public boolean valid(){return source!=null&&source.valid();}
  public RationalComplex[][] real(int v){return Qi.copy(real[v]);}
  public RationalComplex[][] metric(int v){return Qi.copy(metric[v]);}
  public RationalComplex[][] frame(int v){return Qi.copy(frames[v]);}
  public RationalComplex[][] operator(int v,int w){return Qi.copy(operator[v][w]);}
  /** Old coordinates psi=T psi'. The profile inclusion changes with the SAME
   * local frames; holding it fixed would generally be a different subspace. */
  public Request inFrame(RationalComplex[][][] t){
   int n=source.vertices,q=coefficientDimension;shape3(t,n,q);
   RationalComplex[][][] ti=new RationalComplex[n][][],mm=new RationalComplex[n][][],gg=new RationalComplex[n][][],xx=new RationalComplex[n][][];
   RationalComplex[][][][] dd=new RationalComplex[n][n][][];
   for(int v=0;v<n;v++){need(Qi.rank(t[v])==q,"actual invertible coordinate change");ti[v]=Session107Effective.inverse(t[v]);mm[v]=Qi.mul(ti[v],Qi.mul(real[v],Qi.conj(t[v])));gg[v]=Qi.mul(Qi.adjoint(t[v]),Qi.mul(metric[v],t[v]));xx[v]=Qi.mul(ti[v],frames[v]);}
   for(int v=0;v<n;v++)for(int w=0;w<n;w++)dd[v][w]=Qi.mul(ti[v],Qi.mul(operator[v][w],t[w]));
   return new Request(source,q,realSquare,normalization,mm,gg,xx,dd);
  }
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final int labels,profiles,coefficientDimension;
  public final String scope="FINITE_EQUIPPED_FULL_ODD_COEFFICIENT_AND_NONLOCAL_PROFILE_TRANSFER; NOT_PHYSICAL_SOURCE_OR_ADMISSION";
  private final RationalComplex[][][][] raw,hessian,reducedRaw,reducedHessian,reducedOperator,reducedReal,operatorLeakage,realLeakage;
  private final RationalComplex[][][] inverseFrames;
  private final RationalComplex[][] inclusion,retraction;
  private Result(Request p){
   parents=p;labels=p.source.vertices;profiles=p.source.familyRank;coefficientDimension=p.coefficientDimension;
   int n=labels,r=profiles,q=coefficientDimension;
   inclusion=p.source.parent.inclusion();retraction=p.source.parent.retraction();inverseFrames=new RationalComplex[n][][];
   raw=new RationalComplex[n][n][][];hessian=new RationalComplex[n][n][][];
   for(int v=0;v<n;v++){
    inverseFrames[v]=Session107Effective.inverse(p.frames[v]);RationalComplex[][] left=Qi.mul(Qi.adjoint(p.real[v]),p.metric[v]);
    for(int w=0;w<n;w++)raw[v][w]=Qi.mul(left,p.operator[v][w]);
   }
   for(int v=0;v<n;v++)for(int w=0;w<n;w++)hessian[v][w]=Qi.scale(Qi.sub(raw[v][w],Qi.transpose(raw[w][v])),p.normalization);
   reducedRaw=new RationalComplex[r][r][][];reducedHessian=new RationalComplex[r][r][][];reducedOperator=new RationalComplex[r][r][][];reducedReal=new RationalComplex[r][r][][];
   for(int a=0;a<r;a++)for(int b=0;b<r;b++){
    RationalComplex[][] br=Qi.zero(q,q),hr=Qi.zero(q,q),dr=Qi.zero(q,q),jr=Qi.zero(q,q);
    for(int v=0;v<n;v++){
     RationalComplex[][] ev=Qi.scale(p.frames[v],inclusion[v][a]),rv=Qi.scale(inverseFrames[v],retraction[a][v]);
     jr=Qi.add(jr,Qi.mul(rv,Qi.mul(p.real[v],Qi.conj(Qi.scale(p.frames[v],inclusion[v][b])))));
     for(int w=0;w<n;w++){
      RationalComplex[][] ew=Qi.scale(p.frames[w],inclusion[w][b]);
      br=Qi.add(br,Qi.mul(Qi.transpose(ev),Qi.mul(raw[v][w],ew)));
      hr=Qi.add(hr,Qi.mul(Qi.transpose(ev),Qi.mul(hessian[v][w],ew)));
      dr=Qi.add(dr,Qi.mul(rv,Qi.mul(p.operator[v][w],ew)));
     }
    }
    reducedRaw[a][b]=br;reducedHessian[a][b]=hr;reducedOperator[a][b]=dr;reducedReal[a][b]=jr;
   }
   operatorLeakage=new RationalComplex[n][r][][];realLeakage=new RationalComplex[n][r][][];
   for(int v=0;v<n;v++)for(int a=0;a<r;a++){
    RationalComplex[][] dl=Qi.zero(q,q),jl=Qi.mul(p.real[v],Qi.conj(Qi.scale(p.frames[v],inclusion[v][a])));
    for(int w=0;w<n;w++)dl=Qi.add(dl,Qi.mul(p.operator[v][w],Qi.scale(p.frames[w],inclusion[w][a])));
    for(int b=0;b<r;b++){RationalComplex[][] ev=Qi.scale(p.frames[v],inclusion[v][b]);dl=Qi.sub(dl,Qi.mul(ev,reducedOperator[b][a]));jl=Qi.sub(jl,Qi.mul(ev,reducedReal[b][a]));}
    operatorLeakage[v][a]=dl;realLeakage[v][a]=jl;
   }
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public RationalComplex[][] raw(int v,int w){return Qi.copy(raw[v][w]);}
  /** S=alpha psi^T B psi = (1/2) psi^T H psi for independent odd generators. */
  public RationalComplex[][] hessian(int v,int w){return Qi.copy(hessian[v][w]);}
  public RationalComplex[][] reducedRaw(int a,int b){return Qi.copy(reducedRaw[a][b]);}
  public RationalComplex[][] reducedHessian(int a,int b){return Qi.copy(reducedHessian[a][b]);}
  public RationalComplex[][] reducedOperator(int a,int b){return Qi.copy(reducedOperator[a][b]);}
  public RationalComplex[][] reducedReal(int a,int b){return Qi.copy(reducedReal[a][b]);}
  public RationalComplex[][] operatorLeakage(int v,int a){return Qi.copy(operatorLeakage[v][a]);}
  public RationalComplex[][] realLeakage(int v,int a){return Qi.copy(realLeakage[v][a]);}
  public boolean operatorPreserves(){for(RationalComplex[][][] row:operatorLeakage)for(RationalComplex[][] b:row)if(!Qi.isZero(b))return false;return true;}
  public boolean realPreserves(){for(RationalComplex[][][] row:realLeakage)for(RationalComplex[][] b:row)if(!Qi.isZero(b))return false;return true;}
  public RationalComplex[][] include(RationalComplex[][] c){
   Session107TensorLaws.shape(c,coefficientDimension,profiles);RationalComplex[][] out=Qi.zero(coefficientDimension,labels),profile=Qi.mul(c,Qi.transpose(inclusion));
   for(int v=0;v<labels;v++){RationalComplex[] y=Qi.apply(parents.frames[v],Qi.column(profile,v));for(int j=0;j<coefficientDimension;j++)out[j][v]=y[j];}return out;
  }
  public RationalComplex[][] coordinates(RationalComplex[][] fields){
   Session107TensorLaws.shape(fields,coefficientDimension,labels);RationalComplex[][] unframed=Qi.zero(coefficientDimension,labels);
   for(int v=0;v<labels;v++){RationalComplex[] y=Qi.apply(inverseFrames[v],Qi.column(fields,v));for(int j=0;j<coefficientDimension;j++)unframed[j][v]=y[j];}
   RationalComplex[][] c=Qi.mul(unframed,Qi.transpose(retraction));need(Qi.equal(include(c),fields),"actual profile image, not arbitrary off-shell species");return c;
  }
  /** Reduced odd Euler covector, NOT a scalar-profile Hermitian gradient. */
  public RationalComplex[][] gradient(RationalComplex[][] c){
   Session107TensorLaws.shape(c,coefficientDimension,profiles);RationalComplex[][] out=Qi.zero(coefficientDimension,profiles);
   for(int a=0;a<profiles;a++){RationalComplex[] y=Qi.zeros(coefficientDimension);for(int b=0;b<profiles;b++)y=Qi.add(y,Qi.apply(reducedHessian[a][b],Qi.column(c,b)));for(int j=0;j<coefficientDimension;j++)out[j][a]=y[j];}return out;
  }
  public RationalComplex[][] restrict(RationalComplex[][] c){
   need(operatorPreserves(),"actual full nonlocal operator leakage must vanish, not just action pullback");Session107TensorLaws.shape(c,coefficientDimension,profiles);RationalComplex[][] out=Qi.zero(coefficientDimension,profiles);
   for(int a=0;a<profiles;a++){RationalComplex[] y=Qi.zeros(coefficientDimension);for(int b=0;b<profiles;b++)y=Qi.add(y,Qi.apply(reducedOperator[a][b],Qi.column(c,b)));for(int j=0;j<coefficientDimension;j++)out[j][a]=y[j];}return out;
  }
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual equipped finite source-action request");return new Result(p);}
}
