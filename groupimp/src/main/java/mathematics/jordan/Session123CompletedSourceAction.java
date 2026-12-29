package mathematics.jordan;
import java.util.*;import mathematics.numbers.*;import static mathematics.jordan.Session107TensorLaws.need;

/** Actual conjugate source/profile completion. The operator-preserving and
 * odd-action-preserving lifts are DIFFERENT equipment constructions. Neither
 * selects physical fields, a source, a reality sign, or an SM gauge algebra. */
public final class Session123CompletedSourceAction {
 private Session123CompletedSourceAction(){}
 public enum Lift { OPERATOR, ODD_ACTION }
 public static final class Request implements java.io.Serializable {
  public final Session123NativeActionCompatibility.Result original;public final Lift lift;public final int square;
  public Request(Session123NativeActionCompatibility.Result p,Lift l,int s){need(p!=null&&p.valid()&&l!=null&&(s==1||s==-1),"actual parent-bound compatibility, explicit lift and J sign");original=p;lift=l;square=s;}
  public boolean valid(){return original!=null&&original.valid();}
 }
 /** Sector coordinates are (old,conjugate-old), but field rows are interleaved
  * at each actual source site. No common-profile substitution is assumed. */
 static int site(int i,int q,boolean bar){return (i/q)*2*q+i%q+(bar?q:0);}
 static RationalComplex[][] blocks(RationalComplex[][] a,RationalComplex[][] b,RationalComplex[][] c,RationalComplex[][] d,int q){int n=a.length;RationalComplex[][] o=Qi.zero(2*n,2*n);for(int i=0;i<n;i++)for(int j=0;j<n;j++){o[site(i,q,false)][site(j,q,false)]=a[i][j];o[site(i,q,false)][site(j,q,true)]=b[i][j];o[site(i,q,true)][site(j,q,false)]=c[i][j];o[site(i,q,true)][site(j,q,true)]=d[i][j];}return o;}
 static RationalComplex[][] doubled(RationalComplex[][] a,int q){return blocks(a,Qi.zero(a.length,a.length),Qi.zero(a.length,a.length),Qi.conj(a),q);}
 static RationalComplex[][] profile(RationalComplex[][] a,int q,boolean conjugate){int n=a.length,r=a[0].length;RationalComplex[][] o=Qi.zero(2*n,2*r);for(int i=0;i<n;i++)for(int j=0;j<r;j++){o[site(i,q,false)][j]=a[i][j];o[site(i,q,true)][r+j]=conjugate?a[i][j].conjugate():a[i][j];}return o;}
 static RationalComplex[][] profileRetraction(RationalComplex[][] a,int q,boolean conjugate){int r=a.length,n=a[0].length;RationalComplex[][] o=Qi.zero(2*r,2*n);for(int i=0;i<r;i++)for(int j=0;j<n;j++){o[i][site(j,q,false)]=a[i][j];o[r+i][site(j,q,true)]=conjugate?a[i][j].conjugate():a[i][j];}return o;}
 static RationalComplex[][] swap(int n,int sign){RationalComplex[][] x=Qi.zero(2*n,2*n);for(int i=0;i<n;i++){x[i][n+i]=Qi.ONE;x[n+i][i]=Qi.of(sign,0);}return x;}
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final Session121ActionLaws laws;public final Session121ActionLaws.Restricted conjugation,leftOnly;
  public final int originalFieldDimension,completedFieldDimension,originalProfileDimension,completedProfileDimension;
  public final String scope="ACTUAL_CONJUGATE_PROFILE_AND_EQUIPPED_AFFINE_ACTION_CONSTRUCTION; NOT_NATIVE_PHYSICAL_SELECTION_OR_FULL_SM";
  private final List<RationalComplex[][]> homFields,leftFields,naiveHomFields,operatorLeakages;
  private final RationalComplex[][] profileJ,naiveProfileJDefect,homVolume,leftVolume,naiveVolume,naiveGlobalJDefect;
  private Result(Request p){parents=p;Session123NativeActionCompatibility.Result original=p.original;Session121ActionLaws base=original.conjugation.laws;int q=base.coefficientDimension,N=base.fieldDimension,R=base.embedding()[0].length;originalFieldDimension=N;completedFieldDimension=2*N;originalProfileDimension=R;completedProfileDimension=2*R;
   RationalComplex[][] e=profile(base.embedding(),q,true),r=profileRetraction(base.profileRetraction(),q,true),z=Qi.zero(N,N),id=Qi.identity(N),j=blocks(z,id,Qi.scale(id,Qi.of(p.square,0)),z,q),g=doubled(base.metric(),q);profileJ=swap(R,p.square);
   need(Qi.equal(Qi.mul(j,Qi.conj(e)),Qi.mul(e,profileJ)),"actual completed J/profile square, not two copies of the old profile");
   RationalComplex[][] wrong=profile(base.embedding(),q,false),wrongRet=profileRetraction(base.profileRetraction(),q,false);naiveProfileJDefect=Qi.mul(Qi.sub(Qi.identity(2*N),Qi.mul(wrong,wrongRet)),Qi.mul(j,Qi.conj(wrong)));
   List<RationalComplex[][]> ds=new ArrayList<>();for(RationalComplex[][] d:base.operators()){
    if(p.lift==Lift.OPERATOR)ds.add(doubled(d,q));else{RationalComplex[][] t=Qi.mul(Session107Effective.inverse(base.real()),d);ds.add(blocks(z,Qi.conj(t),Qi.scale(t,Qi.of(p.square,0)),z,q));}
   }
   laws=new Session121ActionLaws(base,2*q,p.square,j,g,ds,e,r);List<RationalComplex[][]> leaks=new ArrayList<>();for(RationalComplex[][] d:ds)leaks.add(Qi.sub(Qi.mul(d,e),Qi.mul(e,Qi.mul(r,Qi.mul(d,e)))));operatorLeakages=Session107Operator.copy(leaks);
   List<RationalComplex[][]> hs=new ArrayList<>(),ls=new ArrayList<>(),ns=new ArrayList<>(),oldHs=original.homFields(),oldLs=original.leftFields();RationalComplex[][] phases=original.parents.nativeSource.phases();for(int a=0;a<original.parents.nativeSource.rayDimension;a++){
    hs.add(doubled(oldHs.get(a),q));RationalComplex[][] l=doubled(oldLs.get(a),q),naive=Qi.copy(l);ls.add(l);for(int v=0;v<base.labels;v++)for(int i=0;i<2*q;i++)naive[v*2*q+i][v*2*q+i]=naive[v*2*q+i][v*2*q+i].subtract(Qi.I.multiply(phases[v][a]));ns.add(naive);
   }homFields=Session107Operator.copy(hs);leftFields=Session107Operator.copy(ls);naiveHomFields=Session107Operator.copy(ns);conjugation=laws.restrict(hs,original.parents.nativeSource.rayLie);leftOnly=laws.restrict(ls,original.parents.nativeSource.rayLie);
   if(p.lift==Lift.ODD_ACTION){need(Session122NativeIsotropy.same(conjugation.actionBasis(),original.conjugation.actionBasis()),"odd-action lift preserves the ENTIRE Hom action-only joint kernel");need(Session122NativeIsotropy.same(leftOnly.actionBasis(),original.leftOnly.actionBasis()),"odd-action lift preserves the ENTIRE left action-only joint kernel");List<RationalComplex[][]> bh=base.hessians(),oh=laws.hessians(),bd=base.operators();for(int a=0;a<bh.size();a++){
     RationalComplex[][] raw=Qi.mul(Qi.adjoint(base.real()),Qi.mul(base.metric(),bd.get(a))),lower=Qi.scale(Qi.conj(Qi.sub(raw,Qi.transpose(raw))),base.parents.base.parents.normalization);need(Qi.equal(oh.get(a),blocks(bh.get(a),z,z,lower,q)),"exact normalized odd-Hessian transport, including complex alpha");
   }}
   RationalComplex[][] volume=Session123NativeCharacter.globalKernel(original.parents.nativeSource).volume(),v=Qi.zero(N,N),u=Session107Effective.inverse(original.parents.coefficientToSpin());for(int b=0;b<base.labels;b++){RationalComplex[][] f=Qi.mul(original.parents.action.base.parents.frame(b),u);Session120SingularFermionDescent.put(v,b*q,b*q,Qi.mul(f,Qi.mul(volume,Session107Effective.inverse(f))));}leftVolume=doubled(v,q);RationalComplex scalar=volume[0][0];homVolume=doubled(Qi.scale(v,Qi.ONE.divide(scalar)),q);need(Qi.equal(homVolume,Qi.identity(2*N)),"correct completed Hom cancels the SAME conjugated right source center");naiveVolume=Qi.scale(leftVolume,Qi.ONE.divide(scalar));naiveGlobalJDefect=Qi.sub(Qi.mul(j,Qi.conj(naiveVolume)),Qi.mul(naiveVolume,j));need(Qi.rank(naiveGlobalJDefect)==2*N,"naive common right source phase fails global J on the complete carrier");
  }
  public boolean valid(){return parents!=null&&parents.valid();}public RationalComplex[][] profileJ(){return Qi.copy(profileJ);}public RationalComplex[][] naiveProfileJDefect(){return Qi.copy(naiveProfileJDefect);}public RationalComplex[][] homVolume(){return Qi.copy(homVolume);}public RationalComplex[][] leftVolume(){return Qi.copy(leftVolume);}public RationalComplex[][] naiveVolume(){return Qi.copy(naiveVolume);}public RationalComplex[][] naiveGlobalJDefect(){return Qi.copy(naiveGlobalJDefect);}
  public List<RationalComplex[][]> homFields(){return Session107Operator.copy(homFields);}public List<RationalComplex[][]> leftFields(){return Session107Operator.copy(leftFields);}public List<RationalComplex[][]> naiveHomFields(){return Session107Operator.copy(naiveHomFields);}public List<RationalComplex[][]> operatorLeakages(){return Session107Operator.copy(operatorLeakages);}
  public RationalComplex[] include(RationalComplex[] c){need(c!=null&&c.length==completedProfileDimension,"all completed profile coordinates");return Qi.apply(laws.embedding(),c);}public RationalComplex[] coordinates(RationalComplex[] f){need(f!=null&&f.length==completedFieldDimension,"all completed field coordinates");RationalComplex[] c=Qi.apply(laws.profileRetraction(),f);need(Arrays.equals(include(c),f),"actual completed profile image, never projection");return c;}
  public boolean operatorPreserves(){for(RationalComplex[][] x:operatorLeakages)if(!Qi.isZero(x))return false;return true;}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual completed-source request");return new Result(p);}
}
