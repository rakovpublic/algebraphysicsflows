package mathematics.jordan;
import mathematics.core.MathFailure;
import mathematics.numbers.*;

/** Bounded exact coefficient-bundle connection/section laws. Not a manifold producer. */
public final class Session106Global {
 private Session106Global(){}
 private static void need(boolean x,String s){if(!x)throw MathFailure.invalid("S106 global: "+s);}
 public static final class Request implements java.io.Serializable {
  public final Session106Couplings.Transport transition;
  private final RationalComplex[][][] connection,sourceFrame,targetFrame,sourceYukawa;
  public Request(Session106Couplings.Transport e,RationalComplex[][][] T,RationalComplex[][][] gs,RationalComplex[][][] gt,RationalComplex[][][] Y){need(e!=null&&e.valid(),"actual transition");transition=e;Session94Field K=Session94Field.fromRadicands(e.parents.radicands);for(RationalComplex[][][] a:new RationalComplex[][][][]{T,gs,gt,Y})Session106Couplings.shape(K,a,e.dimension,e.dimension);need(K.rank(gs)==e.dimension&&K.rank(gt)==e.dimension,"invertible local frame changes");connection=Session106Couplings.cp(T);sourceFrame=Session106Couplings.cp(gs);targetFrame=Session106Couplings.cp(gt);sourceYukawa=Session106Couplings.cp(Y);}
  public boolean valid(){return transition.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;private final RationalComplex[] determinantCharacter;
  public RationalComplex[] determinantCharacter(){return determinantCharacter.clone();}
  private final RationalComplex[][][] targetYukawa,changedConnection,changedTransition;
  public final String scope="SUPPLIED_COEFFICIENT_EDGE; transition != connection; no flatness or parallel-Yukawa condition";
  private Result(Request q,RationalComplex[] d,RationalComplex[][][] Y,RationalComplex[][][] T,RationalComplex[][][] k){parents=q;determinantCharacter=d.clone();targetYukawa=Session106Couplings.cp(Y);changedConnection=Session106Couplings.cp(T);changedTransition=Session106Couplings.cp(k);}
  public boolean valid(){return parents.valid();}
  public RationalComplex[][][] targetYukawa(){return Session106Couplings.cp(targetYukawa);}public RationalComplex[][][] changedConnection(){return Session106Couplings.cp(changedConnection);}public RationalComplex[][][] changedTransition(){return Session106Couplings.cp(changedTransition);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual edge request");Session94Field K=Session94Field.fromRadicands(q.transition.parents.radicands);RationalComplex[][][] si=Session95Wedderburn.inv(K,q.sourceFrame),ti=Session95Wedderburn.inv(K,q.targetFrame),T=K.mulM(q.targetFrame,K.mulM(q.connection,si)),k=K.mulM(q.targetFrame,K.mulM(q.transition.matrix(),si));
  // Exact difference/loop identities follow for arbitrary connection matrices,
  // including curved or singular links; no transition cocycle is imposed on T.
  need(K.eqM(K.mulM(T,q.sourceFrame),K.mulM(q.targetFrame,q.connection)),"covariant-difference square");
  RationalComplex[][][] Y=Session106Couplings.covary(q.transition,q.sourceYukawa),ys=K.mulM(Session106Couplings.transpose(si),K.mulM(q.sourceYukawa,si)),yt=K.mulM(Session106Couplings.transpose(ti),K.mulM(Y,ti)),ki=Session95Wedderburn.inv(K,k);
  need(K.eqM(yt,K.mulM(Session106Couplings.transpose(ki),K.mulM(ys,ki))),"nonparallel Yukawa section frame square");
  return new Result(q,K.det(q.transition.matrix()),Y,T,k);
 }
 public static final class TheoremRequest implements java.io.Serializable {
  public final LocalCarrierDescentTheory.InternalTheorem internal;
  public final Session106Scalar.Result scalar;public final Session106Couplings.Result couplings;
  public TheoremRequest(LocalCarrierDescentTheory.InternalTheorem t,Session106Scalar.Result s,Session106Couplings.Result y){need(t!=null&&s!=null&&y!=null&&t.valid()&&s.valid()&&y.valid(),"actual theorem parents");need(t.parents.scalars==s.parent&&s.parent==y.parents.scalars,"same actual scalar parent");need(t.parents.comparison.parents.family==y.parents.family.parents.family,"same actual internal/common-family parent");internal=t;scalar=s;couplings=y;}
  public boolean valid(){return internal.valid()&&scalar.valid()&&couplings.valid();}
 }
 public static final class Theorem implements java.io.Serializable {
  public final TheoremRequest parents;public final int version=2,oneFamilyDimension,scalarRealDimension,suppliedMultiplicity;
  public final String T1="REUSED_CONDITIONAL_INTERNAL1F",T2="NOT_CLOSED: supplied K, not parabolic-to-S89 generated families; global/chiral completion partial",T3="NOT_CLOSED: source selectors not supplied";
  public final String model="POSITIVE_CONDITIONAL_COLOUR_FIXED_SCALAR_AND_EVALUATED_SUPPLIED_FAMILY_TENSORS; X_scalar not native";
  private Theorem(TheoremRequest q){parents=q;oneFamilyDimension=q.internal.internalDimension;scalarRealDimension=q.scalar.realDimension;suppliedMultiplicity=q.couplings.parents.family.dimension;}
  public boolean valid(){return parents.valid();}
 }
 public static Theorem compose(TheoremRequest q){need(q!=null&&q.valid(),"versioned compatible theorem request");return new Theorem(q);}
}
