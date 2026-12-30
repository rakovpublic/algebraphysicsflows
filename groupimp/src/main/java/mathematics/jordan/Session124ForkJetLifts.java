package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124SourceExtensions.*;
import static mathematics.jordan.Session124ConfigurationJets.Domain.*;

/** Relative radial gluing obstruction for two actual refinements of one source object. */
public final class Session124ForkJetLifts {
 private Session124ForkJetLifts(){}
 public static final class Request implements Serializable {
  public final ResultParents branches;
  public Request(Session124SourceExtensions.Result f,Session124SourceExtensions.Result s){
   need(f!=null&&s!=null&&f.valid()&&s.valid()&&f.parent.parents.from==s.parent.parents.from,"identical actual shared coarse object");branches=new ResultParents(f,s);
  }
  public boolean valid(){return branches.first.valid()&&branches.second.valid();}
 }
 public static final class ResultParents implements Serializable {
  public final Session124SourceExtensions.Result first,second;
  private ResultParents(Session124SourceExtensions.Result f,Session124SourceExtensions.Result s){first=f;second=s;}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int projectivePairDimension,affinePairDimension,compatibleRadialKernel,radialAdjustmentRank,possibleGapRank,obstructionDimension;
  public final String scope="ACTUAL_TWO_BRANCH_AFFINE_GLUE_OF_RAY_SECTIONS; NO_NATIVE_EVENT_STATE";
  private final Lift firstRay,secondRay;
  private final RationalComplex[][] diff,adjustments,gapFrame,coherent;private final int k,l;
  private Result(Request p){
   parents=p;Session124SourceExtensions.Result f=p.branches.first,s=p.branches.second;
   RationalComplex[][] first=f.domain(AFFINE_GENERATED).large,second=s.domain(AFFINE_GENERATED).large;
   firstRay=rayLift(f,first);secondRay=rayLift(s,second);k=firstRay.largeDimension;l=secondRay.largeDimension;
   RationalComplex[][] R=f.parent.fieldMap(),S=s.parent.fieldMap(),A=Qi.mul(R,first),B=Qi.mul(S,second);
   diff=Session110Deformation.concat(A,Qi.scale(B,Qi.of(-1,0)));
   Session124ConfigurationJets.Result coarse=f.parent.parents.from;
   RationalComplex[][] W=kernel(Session124LocalJetSupports.horizontalize(coarse,diff),k+l);int w=width(W);
   RationalComplex[][] D=Qi.mul(diff,W),C=Session110Deformation.concat(Qi.mul(R,firstRay.vertical),Qi.scale(Qi.mul(S,secondRay.vertical),Qi.of(-1,0)));
   adjustments=Qi.columns(Qi.image(C),C.length);gapFrame=Qi.columns(Qi.image(Session110Deformation.concat(adjustments,D)),D.length);
   possibleGapRank=Qi.rank(D);radialAdjustmentRank=width(adjustments);obstructionDimension=possibleGapRank-radialAdjustmentRank;
   need(obstructionDimension>=0&&width(gapFrame)==possibleGapRank,"fine radial corrections are among possible coherent ray mismatches");
   coherent=kernel(diff,k+l);affinePairDimension=width(coherent);compatibleRadialKernel=firstRay.freeDimension+secondRay.freeDimension-radialAdjustmentRank;
   projectivePairDimension=w-firstRay.freeDimension-secondRay.freeDimension;
   need(affinePairDimension-compatibleRadialKernel+obstructionDimension==projectivePairDimension,"rank identity for affine reconstruction of both projective branches");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] radialAdjustmentBasis(){return Qi.copy(adjustments);}
  public RationalComplex[][] possibleGapBasis(){return Qi.copy(gapFrame);}
  public RationalComplex[][] compatibleFineCoefficients(){return Qi.copy(coherent);}
  /** Class of the retained radial gap for two compatible fine projective velocities. */
  public RationalComplex[] obstruction(RationalComplex[] first,RationalComplex[] second){
   RationalComplex[] a=initial(first,second);RationalComplex[] v=Qi.apply(diff,a),c=coordinates(gapFrame,v);
   return Arrays.copyOfRange(c,radialAdjustmentRank,c.length);
  }
  /** Stacked coefficients in the two fine affine bases, with identical actual retained velocities. */
  public RationalComplex[] liftPair(RationalComplex[] first,RationalComplex[] second){
   RationalComplex[] a=initial(first,second);
   List<RationalComplex[]> cols=new ArrayList<>();
   // Solve in the available radial kernel only, never by changing the supplied projective fields.
   RationalComplex[][] K=Qi.zero(k+l,firstRay.freeDimension+secondRay.freeDimension);
   RationalComplex[][] k1=coords(firstRay.large,firstRay.vertical),k2=coords(secondRay.large,secondRay.vertical);
   for(int i=0;i<k;i++)System.arraycopy(k1[i],0,K[i],0,firstRay.freeDimension);
   for(int i=0;i<l;i++)System.arraycopy(k2[i],0,K[k+i],firstRay.freeDimension,secondRay.freeDimension);
   RationalComplex[][] can=Qi.mul(diff,K);List<Integer> piv=Qi.rref(Qi.copy(can));for(int j:piv)cols.add(Qi.column(can,j));
   RationalComplex[] target=Qi.scale(Qi.apply(diff,a),Qi.of(-1,0));
   RationalComplex[] x=coordinates(Qi.columns(cols,can.length),target),z=Qi.zeros(width(K));
   for(int i=0;i<piv.size();i++)z[piv.get(i)]=x[i];
   RationalComplex[] out=Qi.add(a,Qi.apply(K,z));need(Qi.isZero(Qi.apply(diff,out)),"exact shared coarse affine representative");return out;
  }
  private RationalComplex[] initial(RationalComplex[] first,RationalComplex[] second){
   RationalComplex[] a=coordinates(firstRay.large,firstRay.lift(first)),b=coordinates(secondRay.large,secondRay.lift(second));
   RationalComplex[] c=Arrays.copyOf(a,k+l);System.arraycopy(b,0,c,k,l);
   RationalComplex[] x=Qi.apply(diff,c);
   need(Qi.isZero(Session124LocalJetSupports.horizontalize(parents.branches.first.parent.parents.from,Qi.columns(Collections.singletonList(x),x.length))),"actual compatible projective retained labels");return c;
  }
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual relative lift fork");return new Result(p);}
 private static Lift rayLift(Session124SourceExtensions.Result r,RationalComplex[][] g){
  Session124ConfigurationJets.Result fine=r.parent.parents.to;RationalComplex[][] b=fine.basis(PROJECTIVIZED_GENERATED);
  return new Lift(b,g,coords(b,Session124LocalJetSupports.horizontalize(fine,g)));
 }
}
