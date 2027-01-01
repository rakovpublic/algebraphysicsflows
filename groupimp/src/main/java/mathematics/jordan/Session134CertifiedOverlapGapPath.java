package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** An ACTUAL supplied straight-line path between two certified source-parented
 * Wilson kernels, with an exact Neumann bound. Unlike a single pointwise gap,
 * this proves a connected invertible parameter segment. It does not select
 * that parameter path physically or assert a native CCDR chamber. */
public final class Session134CertifiedOverlapGapPath {
 private Session134CertifiedOverlapGapPath(){}
 public static final class Request implements Serializable {
  public final Session122OverlapSource.Result first,second;
  public Request(Session122OverlapSource.Result a,Session122OverlapSource.Result b){
   need(a!=null&&b!=null&&a.valid()&&b.valid(),"two certified overlap endpoints required");
   need(a.parents.wilson.source==b.parents.wilson.source,"literal identical original source required");
   need(a.dimension==b.dimension&&Qi.equal(a.parents.gamma(),b.parents.gamma())
    &&Qi.equal(a.metric(),b.metric()),"same dimension, grading and positive metric required");
   need(a.parents.mass.equals(b.parents.mass)&&a.parents.spacing.equals(b.parents.spacing),
    "same mass and spacing for a single Wilson kernel path");
   need(!Qi.equal(a.kernel(),b.kernel()),"nonconstant supplied parameter path required");
   first=a;second=b;
  }
  public boolean valid(){return first!=null&&second!=null&&first.valid()&&second.valid()
    &&first.parents.wilson.source==second.parents.wilson.source
    &&first.dimension==second.dimension&&Qi.equal(first.parents.gamma(),second.parents.gamma())
    &&Qi.equal(first.metric(),second.metric())
    &&first.parents.mass.equals(second.parents.mass)
    &&first.parents.spacing.equals(second.parents.spacing)
    &&!Qi.equal(first.kernel(),second.kernel());}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final Rational neumannUpperBound,wholeSegmentGapLowerBound,commonIndex;
  public final boolean segmentIsInvertible=true,indexInvariantAlongSegment=true,nativePhysicalPath=false;
  public final String scope="TWO_CERTIFIED_SAME_SOURCE_WILSON_ENDPOINTS_AND_EXPLICIT_SUPPLIED_LINEAR_PATH; NOT_NATIVE_PARAMETER_OR_PHYSICAL_CHAMBER";
  private Result(Request r){
   need(r!=null&&r.valid(),"matched exact overlap endpoints required");parents=r;
   var h0=r.first.kernel();var h1=r.second.kernel();int n=r.first.dimension;
   var hInv=Session107Effective.inverse(h0);
   var delta=Qi.sub(h1,h0);
   // H(t)=H0(I+tH0^{-1}Delta), 0<=t<=1. This exact rational
   // complex row norm dominates the usual infinity norm and is
   // submultiplicative. δ<1 licenses a UNIFORM Neumann series.
   neumannUpperBound=rowNorm(Qi.mul(hInv,delta));
   need(neumannUpperBound.compareTo(Rational.ONE)<0,
     "no exact full-segment gap from these endpoints: Neumann bound >= 1");
   Rational inverseUpper=rowNorm(hInv);
   need(inverseUpper.signum()>0,"nonzero invertible starting kernel");
   wholeSegmentGapLowerBound=Rational.ONE.subtract(neumannUpperBound).divide(inverseUpper);
   need(wholeSegmentGapLowerBound.signum()>0,"uniform spectral modulus lower bound");
   // Both H(t) are Hermitian in the SAME positive G. Since no eigenvalue
   // crosses zero, Tr sign(H(t)) is a continuous integer; its index is fixed.
   var g=r.first.metric();
   need(Qi.equal(Qi.mul(Qi.adjoint(h0),g),Qi.mul(g,h0))
    &&Qi.equal(Qi.mul(Qi.adjoint(h1),g),Qi.mul(g,h1)),"common-metric selfadjoint path");
   commonIndex=r.first.index;
   need(commonIndex.equals(r.second.index),"no index jump across the proved uniform gap");
  }
  private static Rational rowNorm(RationalComplex[][] m){
   Rational best=Rational.ZERO;
   for(RationalComplex[] row:m){
    Rational total=Rational.ZERO;
    for(RationalComplex x:row){
     total=total.add(x.real.signum()<0?x.real.negate():x.real);
     total=total.add(x.imaginary.signum()<0?x.imaginary.negate():x.imaginary);
    }
    if(total.compareTo(best)>0)best=total;
   }
   return best;
  }
  public boolean valid(){return parents!=null&&parents.valid()&&neumannUpperBound.compareTo(Rational.ONE)<0
    &&wholeSegmentGapLowerBound.signum()>0&&segmentIsInvertible&&indexInvariantAlongSegment&&!nativePhysicalPath;}
 }
 public static Result construct(Request r){return new Result(r);}
}
