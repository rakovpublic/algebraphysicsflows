package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Reconstructs the only possible finite profile on an unchanged label span; tests it rather than selecting it. */
public final class Session124FiniteRadialExtension {
 private Session124FiniteRadialExtension(){}
 public static final class Request implements Serializable {
  public final Session124SourceExtensions.Result extension;
  private final RationalComplex[] scale;
  public Request(Session124SourceExtensions.Result e,RationalComplex[] a){
   need(e!=null&&e.valid()&&e.rawProfileFreedom==0&&a!=null&&a.length==e.parent.parents.from.tangent.source.vertices,"actual relative arrow with no extra label span and one scale per retained point");
   for(RationalComplex z:a)need(z!=null&&!Qi.isZero(z),"exact nonzero radial representatives on the original coarse rays");
   extension=e;scale=a.clone();
  }
  public RationalComplex[] scales(){return scale.clone();}
  public boolean valid(){return extension.valid();}
 }
 public enum Failure { ZERO_FINE_LABEL, IMPURE_FINE_LABEL, MIXED_POLARIZATION, WRONG_EDGE_RANK }
 public static final class Result implements Serializable {
  public final Request parents;
  public final boolean admitted;
  public final int firstBadVertex,firstBadEdge;
  public final Set<Failure> failures;
  public final String scope="UNIQUE_FIXED_PROFILE_CANDIDATE_ON_EQUAL_SOURCE_SPAN; NOT_AN_ADOPTED_FINITE_RESET";
  private final RationalComplex[][] candidate;
  private Result(Request p){
   parents=p;Session124ConfigurationJets.Result f=p.extension.parent.parents.from,t=p.extension.parent.parents.to;
   RationalComplex[][] A=f.tangent.source.parents.labels();int q=A.length,n=t.tangent.source.vertices;RationalComplex[] b=Qi.zeros(A.length*A[0].length);
   for(int j=0;j<A[0].length;j++)for(int i=0;i<q;i++)b[j*q+i]=A[i][j].multiply(p.scale[j]);
   RationalComplex[] z=p.extension.profileRestriction.lift(b);candidate=Qi.zero(q,n);
   for(int j=0;j<n;j++)for(int i=0;i<q;i++)candidate[i][j]=z[j*q+i];
   Session110Polarization.Tensor T=t.incidence.parent.parent.tensor;EnumSet<Failure> bad=EnumSet.noneOf(Failure.class);int v=-1,k=-1;
   List<RationalComplex[][]> ann=new ArrayList<>();for(int j=0;j<n;j++){
    RationalComplex[] x=Qi.column(candidate,j);boolean zero=Qi.isZero(x),impure=!Qi.isZero(T.beta(x,x));
    if(zero)bad.add(Failure.ZERO_FINE_LABEL);if(impure)bad.add(Failure.IMPURE_FINE_LABEL);if(v<0&&(zero||impure))v=j;
    ann.add(Session124LocalStraightJet.ann(x));
   }
   for(int j=0;j<t.incidence.edges.size();j++){
    Session110Deformation.Edge e=t.incidence.edges.get(j);RationalComplex[] u=Qi.column(candidate,e.source),x=Qi.column(candidate,e.target);
    boolean mixed=!Qi.isZero(T.beta(u,x));RationalComplex[][] a=ann.get(e.source),d=ann.get(e.target),C=Arrays.copyOf(a,a.length+d.length);System.arraycopy(d,0,C,a.length,d.length);
    boolean rank=Qi.rank(C)!=7;if(mixed)bad.add(Failure.MIXED_POLARIZATION);if(rank)bad.add(Failure.WRONG_EDGE_RANK);if(k<0&&(mixed||rank))k=j;
   }
   firstBadVertex=v;firstBadEdge=k;failures=Collections.unmodifiableSet(bad);admitted=bad.isEmpty();
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] profileCandidate(){return Qi.copy(candidate);}
  public RationalComplex[][] admittedLabels(){need(admitted,"unique candidate is off the exact pure/incidence stratum");return profileCandidate();}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual equal-span radial extension request");return new Result(p);}
}
