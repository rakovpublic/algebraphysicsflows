package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact partial elimination of the FULL alternating S120 Hessian, retaining
 * every null-normal multiplier. The existing counting complement is diagnostic
 * equipment, not a physical heavy split or a deletion of off-shell fields. */
public final class Session120SingularFermionDescent {
 private Session120SingularFermionDescent() {}
 // Source-specific block assembly only; all arithmetic/solving stays in Qi.
 static RationalComplex[][] full(Session120SourceFermionAction.Result a,int kind){
  int n=kind<2?a.labels:a.profiles,q=a.coefficientDimension;RationalComplex[][] out=Qi.zero(n*q,n*q);
  for(int v=0;v<n;v++)for(int w=0;w<n;w++)put(out,v*q,w*q,kind==0?a.raw(v,w):kind==1?a.hessian(v,w):kind==2?a.reducedHessian(v,w):kind==3?a.reducedOperator(v,w):a.reducedReal(v,w));return out;
 }
 static void put(RationalComplex[][] out,int row,int col,RationalComplex[][] b){for(int i=0;i<b.length;i++)for(int j=0;j<b[i].length;j++)out[row+i][col+j]=b[i][j];}
 static RationalComplex[][] sub(RationalComplex[][] a,int row,int nr,int col,int nc){RationalComplex[][] b=Qi.zero(nr,nc);for(int i=0;i<nr;i++)for(int j=0;j<nc;j++)b[i][j]=a[row+i][col+j];return b;}
 static RationalComplex[][] tensorIdentity(RationalComplex[][] a,int rows,int cols,int q){RationalComplex[][] b=Qi.zero(rows*q,cols*q);for(int i=0;i<rows;i++)for(int j=0;j<cols;j++)for(int k=0;k<q;k++)b[i*q+k][j*q+k]=a[i][j];return b;}
 static RationalComplex[][] frames(Session120SourceFermionAction.Result a,boolean inverse){int n=a.labels,q=a.coefficientDimension;RationalComplex[][] b=Qi.zero(n*q,n*q);for(int v=0;v<n;v++)put(b,v*q,v*q,inverse?Session107Effective.inverse(a.parents.frame(v)):a.parents.frame(v));return b;}
 static RationalComplex[][] embedding(Session120SourceFermionAction.Result a){return Qi.mul(frames(a,false),tensorIdentity(a.parents.source.parent.inclusion(),a.labels,a.profiles,a.coefficientDimension));}
 static RationalComplex[][] real(Session120SourceFermionAction.Result a){int n=a.labels,q=a.coefficientDimension;RationalComplex[][] b=Qi.zero(n*q,n*q);for(int v=0;v<n;v++)put(b,v*q,v*q,a.parents.real(v));return b;}
 static RationalComplex[][] operator(Session120SourceFermionAction.Result a){int n=a.labels,q=a.coefficientDimension;RationalComplex[][] b=Qi.zero(n*q,n*q);for(int v=0;v<n;v++)for(int w=0;w<n;w++)put(b,v*q,w*q,a.parents.operator(v,w));return b;}
 static RationalComplex[][] left(RationalComplex[][] a,int rows,int cols){
  if(cols==0)return Qi.zero(0,rows);List<Integer> piv=Qi.rref(Qi.transpose(a));need(piv.size()==cols,"actual independent retained null-normal basis");RationalComplex[][] square=Qi.zero(cols,cols);for(int i=0;i<cols;i++)square[i]=a[piv.get(i)].clone();RationalComplex[][] inv=Session107Effective.inverse(square),out=Qi.zero(cols,rows);for(int i=0;i<cols;i++)for(int j=0;j<cols;j++)out[i][piv.get(j)]=inv[i][j];return out;
 }
 public static final class Result implements java.io.Serializable {
  public final Session120SourceFermionAction.Result parent;
  public final Session119VariationalDescent.Result splitParent;
  public final int fullDimension,lightDimension,normalDimension,normalRank,retainedNormalDimension,effectiveDimension;
  public final String scope="FULL_FINITE_ODD_STATIONARY_KERNEL_REDUCTION_WITH_NULL_NORMAL_FIELDS_RETAINED; NOT_PHYSICAL_HEAVY_ELIMINATION";
  private final RationalComplex[][] raw,split,inverseSplit,light,cross,normal,partialInverse,normalKernel,normalKernelLeft,compatibility,schur,saddle,lift,kernel,fullKernel;
  private final int[] normalPivots;
  private Result(Session120SourceFermionAction.Result a){
   parent=a;splitParent=Session119VariationalDescent.construct(a.parents.source);int q=a.coefficientDimension;
   fullDimension=a.labels*q;lightDimension=a.profiles*q;normalDimension=fullDimension-lightDimension;
   raw=full(a,1);split=Qi.mul(frames(a,false),tensorIdentity(splitParent.split(),a.labels,a.labels,q));inverseSplit=Session107Effective.inverse(split);
   RationalComplex[][] blocks=Qi.mul(Qi.transpose(split),Qi.mul(raw,split));
   light=sub(blocks,0,lightDimension,0,lightDimension);cross=sub(blocks,0,lightDimension,lightDimension,normalDimension);normal=sub(blocks,lightDimension,normalDimension,lightDimension,normalDimension);
   RationalComplex[][] c=sub(blocks,lightDimension,normalDimension,0,lightDimension);
   List<Integer> pv=normalDimension==0?Collections.emptyList():Qi.rref(Qi.copy(normal));normalRank=pv.size();normalPivots=new int[normalRank];for(int j=0;j<normalRank;j++)normalPivots[j]=pv.get(j);
   retainedNormalDimension=normalDimension-normalRank;effectiveDimension=lightDimension+retainedNormalDimension;
   partialInverse=Qi.zero(normalDimension,normalDimension);
   if(normalRank>0){RationalComplex[][] e=Qi.zero(normalRank,normalRank);for(int i=0;i<normalRank;i++)for(int j=0;j<normalRank;j++)e[i][j]=normal[pv.get(i)][pv.get(j)];RationalComplex[][] inv=Session107Effective.inverse(e);for(int i=0;i<normalRank;i++)for(int j=0;j<normalRank;j++)partialInverse[pv.get(i)][pv.get(j)]=inv[i][j];}
   normalKernel=normalDimension==0?Qi.zero(0,0):Qi.columns(Qi.kernel(normal),normalDimension);normalKernelLeft=left(normalKernel,normalDimension,retainedNormalDimension);
   compatibility=retainedNormalDimension==0?Qi.zero(0,lightDimension):Qi.mul(Qi.transpose(normalKernel),c);
   RationalComplex[][] fc=normalDimension==0?Qi.zero(0,lightDimension):Qi.mul(partialInverse,c);
   schur=normalDimension==0?Qi.copy(light):Qi.sub(light,Qi.mul(cross,fc));
   saddle=Qi.zero(effectiveDimension,effectiveDimension);put(saddle,0,0,schur);
   if(retainedNormalDimension>0){put(saddle,0,lightDimension,Qi.mul(cross,normalKernel));put(saddle,lightDimension,0,compatibility);}
   RationalComplex[][] l=Qi.zero(fullDimension,effectiveDimension);put(l,0,0,Qi.identity(lightDimension));if(normalDimension>0)put(l,lightDimension,0,Qi.scale(fc,Qi.ONE.negate()));if(retainedNormalDimension>0)put(l,lightDimension,lightDimension,normalKernel);
   lift=Qi.mul(split,l);kernel=Qi.columns(Qi.kernel(saddle),effectiveDimension);fullKernel=Qi.mul(lift,kernel);
  }
  public boolean valid(){return parent!=null&&parent.valid();}
  public int[] normalPivots(){return normalPivots.clone();}
  public RationalComplex[][] raw(){return Qi.copy(raw);}public RationalComplex[][] split(){return Qi.copy(split);}public RationalComplex[][] inverseSplit(){return Qi.copy(inverseSplit);}
  public RationalComplex[][] light(){return Qi.copy(light);}public RationalComplex[][] cross(){return Qi.copy(cross);}public RationalComplex[][] normal(){return Qi.copy(normal);}
  /** Algebraic partial inverse on a computed nondegenerate principal block;
   * NOT a physical propagator or a Moore-Penrose/gap assumption. */
  public RationalComplex[][] partialInverse(){return Qi.copy(partialInverse);}
  public RationalComplex[][] normalKernel(){return Qi.copy(normalKernel);}public RationalComplex[][] compatibility(){return Qi.copy(compatibility);}
  public RationalComplex[][] schur(){return Qi.copy(schur);}public RationalComplex[][] saddle(){return Qi.copy(saddle);}public RationalComplex[][] stationaryLift(){return Qi.copy(lift);}
  public RationalComplex[][] kernel(){return Qi.copy(kernel);}public RationalComplex[][] fullKernel(){return Qi.copy(fullKernel);}
  public boolean normalNullFieldsDecouple(){return retainedNormalDimension==0||Qi.isZero(compatibility);}
  public RationalComplex[][] liftStationary(RationalComplex[][] x){need(x!=null&&x.length==effectiveDimension&&x[0]!=null,"actual retained light-plus-null domain");Session107TensorLaws.shape(x,effectiveDimension,x[0].length);need(Qi.isZero(Qi.mul(saddle,x)),"all retained Euler equations, not Schur-only equations");return Qi.mul(lift,x);}
  public RationalComplex[][] stationaryCoordinates(RationalComplex[][] fields){
   need(fields!=null&&fields.length==fullDimension&&fields[0]!=null,"actual full stationary fields");int cols=fields[0].length;Session107TensorLaws.shape(fields,fullDimension,cols);need(Qi.isZero(Qi.mul(raw,fields)),"actual full odd Euler equations");
   RationalComplex[][] s=Qi.mul(inverseSplit,fields),out=Qi.zero(effectiveDimension,cols),x=sub(s,0,lightDimension,0,cols);put(out,0,0,x);
   if(retainedNormalDimension>0){RationalComplex[][] c=Qi.scale(Qi.transpose(cross),Qi.ONE.negate()),res=Qi.add(sub(s,lightDimension,normalDimension,0,cols),Qi.mul(partialInverse,Qi.mul(c,x)));put(out,lightDimension,0,Qi.mul(normalKernelLeft,res));}
   need(Qi.equal(Qi.mul(lift,out),fields),"exact reconstruction on the full stationary kernel");return out;
  }
 }
 public static Result construct(Session120SourceFermionAction.Result a){need(a!=null&&a.valid(),"actual SAME S120 full odd coefficient result");return new Result(a);}
}
