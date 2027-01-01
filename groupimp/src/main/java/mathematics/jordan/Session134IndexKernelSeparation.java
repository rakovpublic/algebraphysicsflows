package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import static mathematics.jordan.Session107TensorLaws.need;

/** Equal exact overlap indices do not determine the COMPLETE zero-mode kernel,
 * even on the same source and grading. The two Wilson parents are supplied. */
public final class Session134IndexKernelSeparation {
 private Session134IndexKernelSeparation(){}
 public static final class Request implements Serializable {
  public final Session122OverlapSource.Result first,second;
  public Request(Session122OverlapSource.Result a,Session122OverlapSource.Result b){
   need(a!=null&&b!=null&&a.valid()&&b.valid(),"two certified overlap parents required");
   need(a.parents.wilson.source==b.parents.wilson.source,"literal identical actual source parent required");
   need(a.dimension==b.dimension&&Qi.equal(a.parents.gamma(),b.parents.gamma()),"identical dimension and original grading required");
   need(a.index.equals(b.index)&&a.zeroModes!=b.zeroModes,"same index but distinct full kernels required");
   first=a;second=b;
  }
  public boolean valid(){return first!=null&&second!=null&&first.valid()&&second.valid()
   &&first.parents.wilson.source==second.parents.wilson.source
   &&first.dimension==second.dimension&&Qi.equal(first.parents.gamma(),second.parents.gamma())
   &&first.index.equals(second.index)&&first.zeroModes!=second.zeroModes;}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final Rational commonIndex;
  public final int firstZeroModes,secondZeroModes,firstPositive,firstNegative,secondPositive,secondNegative;
  public final boolean completeKernelDeterminedByIndex=false,physicalMultipletDerived=false;
  public final String scope="SAME_SOURCE_AND_GRADING_TWO_CERTIFIED_SUPPLIED_WILSON_PARENTS; INDEX_NOT_COMPLETE_KERNEL_OR_PHYSICAL_MULTIPLET";
  private Result(Request p){
   need(p!=null&&p.valid(),"same-source equal-index different-kernel comparison required");parents=p;
   commonIndex=p.first.index;firstZeroModes=p.first.zeroModes;secondZeroModes=p.second.zeroModes;
   int[] a=counts(p.first),b=counts(p.second);
   firstPositive=a[0];firstNegative=a[1];secondPositive=b[0];secondNegative=b[1];
   need(firstPositive-firstNegative==commonIndex.numerator().intValueExact() &&
    secondPositive-secondNegative==commonIndex.numerator().intValueExact(),"full zero grading agrees with common index");
  }
  private static int[] counts(Session122OverlapSource.Result a){
   var trace=Qi.trace(a.zeroGrading());
   need(trace.imaginary.signum()==0&&trace.real.equals(a.index),"integer index equals actual zero grading trace");
   int k=a.zeroModes,t=a.index.numerator().intValueExact();
   need(a.index.denominator().equals(java.math.BigInteger.ONE)&&
        (k+t)%2==0&&k>=Math.abs(t),"integer zero chirality counts");
   return new int[]{(k+t)/2,(k-t)/2};
  }
  public boolean valid(){return parents!=null&&parents.valid()&&!completeKernelDeterminedByIndex&&!physicalMultipletDerived;}
 }
 public static Result construct(Request p){return new Result(p);}
}
