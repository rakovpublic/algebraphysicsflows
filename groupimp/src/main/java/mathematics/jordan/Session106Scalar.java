package mathematics.jordan;
import mathematics.core.MathFailure;
import mathematics.numbers.*;
import mathematics.linear.ExactMatrices;
import java.util.*;
import static mathematics.jordan.TannakianCategoryObject.*;

/** Canonical colour-fixed submodule, not a native physical scalar selector. */
public final class Session106Scalar {
 private Session106Scalar(){}
 private static void need(boolean b,String s){if(!b)throw MathFailure.invalid("S106 scalar: "+s);}
 private static Rational rational(Session94Field K,RationalComplex[] z){need(K.inQi(z)&&z[0].imaginary.signum()==0,"rational compact trace inner product");return z[0].real;}
 public static final class Result implements java.io.Serializable {
  public final ExteriorModuleFamily.ScalarYukawa parent;public final ActualAction reduced;
  public final int realDimension,complexifiedDimension;public final Rational nonzeroEigenvalue;
  public final List<ExteriorModuleFamily.YukawaChannel> survivingChannels;
  public final String premise="X_scalar: S=V^SU3_C; canonical functor, physical scalar-carrier choice NOT derived";
  private final RationalComplex[][][] gram,casimir,projector,embedding,reality;
  private Result(ExteriorModuleFamily.ScalarYukawa p,ActualAction a,Rational c,RationalComplex[][][] g,RationalComplex[][][] C,RationalComplex[][][] P,RationalComplex[][][] B,RationalComplex[][][] J,List<ExteriorModuleFamily.YukawaChannel> ys){parent=p;reduced=a;realDimension=a.dimension;complexifiedDimension=a.dimension;nonzeroEigenvalue=c;gram=Session106Couplings.cp(g);casimir=Session106Couplings.cp(C);projector=Session106Couplings.cp(P);embedding=Session106Couplings.cp(B);reality=Session106Couplings.cp(J);survivingChannels=Collections.unmodifiableList(ys);}
  public boolean valid(){return parent.valid()&&reduced.valid();}
  public RationalComplex[][][] gram(){return Session106Couplings.cp(gram);}public RationalComplex[][][] casimir(){return Session106Couplings.cp(casimir);}public RationalComplex[][][] projector(){return Session106Couplings.cp(projector);}public RationalComplex[][][] embedding(){return Session106Couplings.cp(embedding);}public RationalComplex[][][] reality(){return Session106Couplings.cp(reality);}
 }
 public static Result construct(ExteriorModuleFamily.ScalarYukawa p){need(p!=null&&p.valid(),"actual full-vector scalar parent");Session94Field K=Session106Couplings.field(p.parent);List<RationalComplex[][][]> X=p.vector.matrices();int gc=p.parent.parents.colour.action.labels().size(),n=p.vector.dimension;
  // The compact form is inherited from actual division-module anti-Hermitian
  // generators. Use their invariant positive trace metric, not an assumed
  // orthonormal basis or imported Casimir eigenvalue.
  List<RationalComplex[][][]> F=p.parent.fundamental.matrices();RationalComplex[][][] G=K.zeroM(gc,gc);Rational[][] gq=new Rational[gc][gc];for(int i=0;i<gc;i++)for(int j=0;j<gc;j++){Rational v=rational(K,K.neg(K.trace(K.mulM(F.get(i),F.get(j)))));G[i][j]=K.of(Qi.of(v));gq[i][j]=v;}need(ExactMatrices.positiveDefinite(gq),"compact trace form positive definite");RationalComplex[][][] gi=Session95Wedderburn.inv(K,G),C=K.zeroM(n,n);for(int i=0;i<gc;i++)for(int j=0;j<gc;j++)C=K.subM(C,K.scaleM(K.mulM(X.get(i),X.get(j)),gi[i][j]));
  Rational tr=rational(K,K.trace(C));need(tr.signum()>0,"nontrivial positive colour Casimir");RationalComplex[][][] C2=K.mulM(C,C);Rational eigen=rational(K,K.trace(C2)).divide(tr);need(eigen.signum()>0&&K.eqM(C2,K.scaleM(C,K.of(Qi.of(eigen)))),"calculated minimal polynomial x(x-c)");
  RationalComplex[][][] P=K.subM(K.idM(n),K.scaleM(C,K.of(Qi.of(Rational.ONE.divide(eigen)))));need(K.eqM(K.mulM(P,P),P),"spectral projector idempotent");int rank=K.rank(P);need(rank>0&&rank<n,"both minimal-polynomial factors occur");
  // Independent simultaneous-kernel equations; no target rank or coordinates.
  RationalComplex[][][] stacked=K.zeroM(gc*n,n);for(int a=0;a<gc;a++)for(int i=0;i<n;i++)for(int j=0;j<n;j++)stacked[a*n+i][j]=X.get(a)[i][j];List<RationalComplex[][]> ker=K.kernel(stacked,n);need(ker.size()==rank,"kernel Casimir equals simultaneous-kernel dimension");RationalComplex[][][] B=K.zeroM(n,rank);for(int j=0;j<rank;j++)for(int i=0;i<n;i++)B[i][j]=ker.get(j)[i];need(K.eqM(K.mulM(P,B),B)&&K.isZeroM(K.mulM(stacked,B)),"projector image is exact simultaneous kernel");
  RationalComplex[][][] J=p.reality(),barP=K.zeroM(n,n);for(int i=0;i<n;i++)for(int j=0;j<n;j++)barP[i][j]=K.conj(P[i][j]);need(K.eqM(K.mulM(P,J),K.mulM(J,barP)),"antilinear reality compatibility");for(RationalComplex[][][] a:X)need(K.eqM(K.mulM(P,a),K.mulM(a,P)),"surviving-gauge covariance");ActualAction reduced=p.vector.restrictTo(B);
  // B is a coordinate-kernel basis in this accepted vector domain; solve its
  // induced antilinear map by the exact metric left inverse, not a label.
  RationalComplex[][][] left=K.mulM(Session95Wedderburn.inv(K,K.mulM(K.adj(B),B)),K.adj(B)),barB=K.zeroM(n,rank);for(int i=0;i<n;i++)for(int j=0;j<rank;j++)barB[i][j]=K.conj(B[i][j]);RationalComplex[][][] jr=K.mulM(left,K.mulM(J,barB)),bj=K.zeroM(rank,rank);for(int i=0;i<rank;i++)for(int j=0;j<rank;j++)bj[i][j]=K.conj(jr[i][j]);need(K.eqM(K.mulM(B,jr),K.mulM(J,barB))&&K.eqM(K.mulM(jr,bj),K.idM(rank)),"restricted real involution");
  List<ExteriorModuleFamily.YukawaChannel> ys=new ArrayList<>();for(ExteriorModuleFamily.YukawaChannel y:p.channels){boolean fixed=true;List<RationalComplex[][][]> ms=y.scalar.matrices();for(int a=0;a<gc;a++)if(!K.isZeroM(ms.get(a)))fixed=false;if(fixed)ys.add(y);}
  return new Result(p,reduced,eigen,G,C,P,B,jr,ys);
 }
}
