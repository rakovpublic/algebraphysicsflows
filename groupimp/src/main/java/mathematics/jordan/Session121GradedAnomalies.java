package mathematics.jordan;

import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Perturbative four-dimensional Weyl-representation trace tensors on the
 * ACTUAL derived coefficient action, conditional on an explicit commuting
 * grading. The grading is supplied equipment, not derived physical chirality.
 * No claim about Pfaffian/reality factors, boundary inflow, non-Spin domains,
 * global groups, or global anomalies follows from these local traces. */
public final class Session121GradedAnomalies {
 private Session121GradedAnomalies() {}
 public static final class Request implements java.io.Serializable {
  public final Session121ActionSymmetry.Result symmetry;
  private final RationalComplex[][] chirality;
  public Request(Session121ActionSymmetry.Result s,RationalComplex[][] c){
   need(s!=null&&s.valid(),"actual derived same-object symmetry result");Session107TensorLaws.shape(c,s.fieldDimension,s.fieldDimension);
   need(Qi.equal(Qi.mul(c,c),Qi.identity(s.fieldDimension)),"explicit complex-linear involution on the entire specified carrier");
   for(int a=0;a<s.dimension;a++)need(Qi.isZero(Qi.commutator(c,s.fieldGenerator(a))),"grading must commute with EVERY derived generator; no representation projection");
   symmetry=s;chirality=Qi.copy(c);
  }
  public boolean valid(){return symmetry!=null&&symmetry.valid();}public RationalComplex[][] chirality(){return Qi.copy(chirality);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final int generators,positiveDimension,negativeDimension;
  public final boolean mixedGravitationalZero,cubicZero;
  public final String scope="CONDITIONAL_4D_COMPLEX_WEYL_LOCAL_TRACE_TENSORS_ONLY; PHYSICAL_CHIRALITY_AND_GLOBAL_CONSISTENCY_UNPROVED";
  private final RationalComplex[] linear;
  private final RationalComplex[][][] cubic;
  private Result(Request p){parents=p;Session121ActionSymmetry.Result s=p.symmetry;generators=s.dimension;positiveDimension=Qi.rank(Qi.add(Qi.identity(s.fieldDimension),p.chirality));negativeDimension=Qi.rank(Qi.sub(Qi.identity(s.fieldDimension),p.chirality));need(positiveDimension+negativeDimension==s.fieldDimension,"complete involutive grading split");linear=Qi.zeros(generators);cubic=new RationalComplex[generators][generators][generators];boolean lz=true,cz=true;
   for(int a=0;a<generators;a++){linear[a]=Qi.trace(Qi.mul(p.chirality,s.fieldGenerator(a)));lz&=Qi.isZero(linear[a]);for(int b=0;b<generators;b++)for(int c=0;c<generators;c++){RationalComplex[][] anticommutator=Qi.add(Qi.mul(s.fieldGenerator(b),s.fieldGenerator(c)),Qi.mul(s.fieldGenerator(c),s.fieldGenerator(b)));cubic[a][b][c]=Qi.trace(Qi.mul(p.chirality,Qi.mul(s.fieldGenerator(a),anticommutator)));cz&=Qi.isZero(cubic[a][b][c]);}}
   mixedGravitationalZero=lz;cubicZero=cz;
   for(int a=0;a<generators;a++)for(int b=0;b<generators;b++){
    RationalComplex linearWard=Qi.ZERO;for(int j=0;j<generators;j++)linearWard=linearWard.add(s.bracket(a,b)[j].multiply(linear[j]));need(Qi.isZero(linearWard),"mixed trace vanishes on the derived commutator algebra");
    for(int c=0;c<generators;c++){need(cubic[a][b][c].equals(cubic[b][a][c])&&cubic[a][b][c].equals(cubic[a][c][b]),"complete symmetric cubic anomaly tensor");for(int d=0;d<generators;d++){RationalComplex ward=Qi.ZERO;for(int j=0;j<generators;j++)ward=ward.add(s.bracket(a,b)[j].multiply(cubic[j][c][d])).add(s.bracket(a,c)[j].multiply(cubic[b][j][d])).add(s.bracket(a,d)[j].multiply(cubic[b][c][j]));need(Qi.isZero(ward),"exact adjoint Ward identity of the computed cubic tensor");}}
   }
  }
  public boolean valid(){return parents!=null&&parents.valid();}public RationalComplex[] mixedGravitational(){return linear.clone();}public RationalComplex cubic(int a,int b,int c){need(a>=0&&a<generators&&b>=0&&b<generators&&c>=0&&c<generators,"actual derived generator indices");return cubic[a][b][c];}
  public boolean localTracesVanish(){return mixedGravitationalZero&&cubicZero;}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual same representation and commuting grading");return new Result(p);}

 /** Factored evaluation of the SAME linear/cubic trace functionals on
  * Hom(B,A), L_a(C)=X_a C-C Y_a. This is not a new Lie/anomaly engine or
  * a physical grading choice. No dense dim(A)*dim(B) matrix is required. */
 public static final class HomTraces implements java.io.Serializable {
  public final int generators,targetDimension,sourceDimension;
  public final boolean linearZero,cubicZero,leftLinearZero,leftCubicZero;
  private final RationalComplex[] linear,leftLinear;
  private final RationalComplex[][][] cubic,leftCubic;
  private HomTraces(int n,int r,java.util.List<RationalComplex[][]> x,java.util.List<RationalComplex[][]> y){
   targetDimension=n;sourceDimension=r;generators=x.size();int d=generators;
   linear=Qi.zeros(d);leftLinear=Qi.zeros(d);cubic=new RationalComplex[d][d][d];leftCubic=new RationalComplex[d][d][d];
   RationalComplex[] tx=Qi.zeros(d),ty=Qi.zeros(d);RationalComplex[][] qx=Qi.zero(d,d),qy=Qi.zero(d,d);
   RationalComplex[][][][] xx=new RationalComplex[d][d][][],yy=new RationalComplex[d][d][][];
   for(int a=0;a<d;a++){tx[a]=Qi.trace(x.get(a));ty[a]=Qi.trace(y.get(a));leftLinear[a]=tx[a];linear[a]=tx[a].multiply(Qi.of(r,0)).subtract(ty[a].multiply(Qi.of(n,0)));}
   for(int a=0;a<d;a++)for(int b=a;b<d;b++){
    xx[a][b]=Qi.add(Qi.mul(x.get(a),x.get(b)),Qi.mul(x.get(b),x.get(a)));xx[b][a]=xx[a][b];
    yy[a][b]=Qi.add(Qi.mul(y.get(a),y.get(b)),Qi.mul(y.get(b),y.get(a)));yy[b][a]=yy[a][b];
    qx[a][b]=qx[b][a]=Qi.trace(xx[a][b]).divide(Qi.of(2,0));qy[a][b]=qy[b][a]=Qi.trace(yy[a][b]).divide(Qi.of(2,0));
   }
   boolean lz=true,cz=true,lxz=true,cxz=true;
   for(int a=0;a<d;a++){lz&=Qi.isZero(linear[a]);lxz&=Qi.isZero(leftLinear[a]);
    for(int b=0;b<d;b++)for(int c=0;c<d;c++){
     RationalComplex sx=tracePair(x.get(a),xx[b][c]),sy=tracePair(y.get(a),yy[b][c]);leftCubic[a][b][c]=sx;
     RationalComplex minus=qx[a][b].multiply(ty[c]).add(qx[a][c].multiply(ty[b])).add(qx[b][c].multiply(ty[a]));
     RationalComplex plus=tx[a].multiply(qy[b][c]).add(tx[b].multiply(qy[a][c])).add(tx[c].multiply(qy[a][b]));
     cubic[a][b][c]=sx.multiply(Qi.of(r,0)).subtract(sy.multiply(Qi.of(n,0))).add(plus.subtract(minus).multiply(Qi.of(2,0)));
     cz&=Qi.isZero(cubic[a][b][c]);cxz&=Qi.isZero(sx);
    }
   }
   linearZero=lz;cubicZero=cz;leftLinearZero=lxz;leftCubicZero=cxz;
  }
  public RationalComplex[] linear(){return linear.clone();}public RationalComplex[] leftLinear(){return leftLinear.clone();}
  public RationalComplex cubic(int a,int b,int c){indices(a,b,c);return cubic[a][b][c];}
  public RationalComplex leftCubic(int a,int b,int c){indices(a,b,c);return leftCubic[a][b][c];}
  private void indices(int a,int b,int c){need(a>=0&&b>=0&&c>=0&&a<generators&&b<generators&&c<generators,"actual trace tensor coordinates");}
 }
 private static RationalComplex tracePair(RationalComplex[][] a,RationalComplex[][] b){RationalComplex s=Qi.ZERO;for(int i=0;i<a.length;i++)for(int j=0;j<a.length;j++)if(!Qi.isZero(a[i][j])&&!Qi.isZero(b[j][i]))s=s.add(a[i][j].multiply(b[j][i]));return s;}
 public static HomTraces homTraces(int targetDimension,int sourceDimension,java.util.List<RationalComplex[][]> left,java.util.List<RationalComplex[][]> right){
  need(targetDimension>0&&sourceDimension>0&&left!=null&&right!=null&&left.size()==right.size(),"actual equal generator tuples and positive Hom dimensions");
  for(RationalComplex[][] a:left)Session107TensorLaws.shape(a,targetDimension,targetDimension);
  for(RationalComplex[][] a:right)Session107TensorLaws.shape(a,sourceDimension,sourceDimension);
  return new HomTraces(targetDimension,sourceDimension,left,right);
 }
}
