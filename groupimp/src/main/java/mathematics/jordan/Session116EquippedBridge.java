package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Two explicit completions of the SAME actual even16 inclusion.
 * Fock completion uses the metric/wedge conjugate module; source completion is
 * the UNIQUE extension intertwining actual E7 conjugation with actual tail J.
 * Equality of the two completions/Clifford structures is NOT assumed. */
public final class Session116EquippedBridge {
 private Session116EquippedBridge(){}
 public static final class Request implements java.io.Serializable {
  public final Session116RealGauge.Result real;public final Session115EquippedPairTail.Result tail;
  public Request(Session116RealGauge.Result r,Session115EquippedPairTail.Result t){need(r!=null&&r.valid()&&t!=null&&t.valid()&&r.parents.family.parents.pair==t.targetPair,"IDENTICAL actual Fock/pair/equipped-tail parent, not a same-dimensional substitute");real=r;tail=t;}
  public boolean valid(){return real.valid()&&tail.valid()&&real.parents.family.parents.pair==tail.targetPair;}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="ACTUAL_E7_FOCK_CONJUGATE_PARTNER_EQUIPPED_MAPS; source-real and Fock completions kept distinct; not physical matter/domain selection or allP7";
  private final RationalComplex[][] bf,bfi,br,bri,roe;
  private Result(Request q){parents=q;List<Integer> odd=Session116Fock.oddMasks();RationalComplex[][] p=q.real.parents.family.conjugateEvenToOdd();roe=Qi.zero(16,16);RationalComplex[][] source=q.real.sourceReality();for(int i=0;i<16;i++)for(int j=0;j<16;j++)roe[i][j]=source[odd.get(i)][Session84Base.EVEN[j]];
   RationalComplex[][] ri=Session107Effective.inverse(roe);bf=complete(q.tail.inclusion(),Qi.mul(q.tail.partnerInclusion(),q.real.parents.family.oddToConjugateEven()));bfi=retract(q.tail.projection(),Qi.mul(p,q.tail.partnerProjection()));br=complete(q.tail.inclusion(),Qi.mul(q.tail.partnerInclusion(),ri));bri=retract(q.tail.projection(),Qi.mul(roe,q.tail.partnerProjection()));
   need(Qi.equal(Qi.mul(bfi,bf),Qi.identity(32))&&Qi.equal(Qi.mul(bri,br),Qi.identity(32)),"new actual complete32 bridge inverses from distinct conjugate-typed sectors");
   need(Qi.equal(Qi.mul(br,source),Qi.mul(q.tail.frame.realStructure(),Qi.conj(br))),"actual source-real extension, not a forced Fock/Clifford intertwiner");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] fockCompletion(){return Qi.copy(bf);}public RationalComplex[][] inverseFockCompletion(){return Qi.copy(bfi);}
  public RationalComplex[][] sourceCompletion(){return Qi.copy(br);}public RationalComplex[][] inverseSourceCompletion(){return Qi.copy(bri);}
  public RationalComplex[][] sourceOddConjugate(){return Qi.copy(roe);}
  public RationalComplex[][] pulledMetric(){return Qi.mul(Qi.adjoint(br),Qi.mul(parents.tail.frame.metric(),br));}
  public RationalComplex[][] pulledFockMetric(){return Qi.mul(Qi.adjoint(bf),Qi.mul(parents.tail.frame.metric(),bf));}
  public RationalComplex[][] pulledJ(){return Qi.mul(bri,Qi.mul(parents.tail.frame.realStructure(),Qi.conj(br)));}
  public RationalComplex[][] pulledGrading(){return Qi.mul(bri,Qi.mul(parents.tail.frame.grading(),br));}
  public RationalComplex[][] fockRealityDefect(){return Qi.sub(Qi.mul(bf,parents.real.sourceReality()),Qi.mul(parents.tail.frame.realStructure(),Qi.conj(bf)));}
  public RationalComplex[][] completionDifference(){return Qi.sub(br,bf);}
  public RationalComplex[] toEquipped(RationalComplex[] v){need(v!=null&&v.length==32,"actual exterior32 domain");return Qi.apply(br,v);}
  public RationalComplex[] fromEquipped(RationalComplex[] v){need(v!=null&&v.length==32,"actual equipped32 domain");return Qi.apply(bri,v);}
  public RationalComplex[][] canonicalCliffordToEquipped(){return Qi.mul(br,parents.real.parents.family.inverseCanonicalCliffordFock());}
  public RationalComplex[][] equippedGauge(RationalComplex[][] weak,RationalComplex[][] colour,Rational theta){RationalComplex[][] x=parents.real.creatorLie(weak,colour,theta);return Qi.mul(br,Qi.mul(parents.real.parents.family.a4Action(x),bri));}
  /** The existing actual incoming Frame map, with actual middle-tail identity. */
  public RationalComplex[][] sourceArrowTo(Result target){preceding(target);return Qi.mul(target.bri,Qi.mul(target.parents.tail.parents.pairArrow.parents.sourceArrow.incomingPhysical(),br));}
  public RationalComplex[][] fockArrowTo(Result target){preceding(target);return Qi.mul(target.bfi,Qi.mul(target.parents.tail.parents.pairArrow.parents.sourceArrow.incomingPhysical(),bf));}
  private void preceding(Result t){need(t!=null&&t.valid()&&t.parents.tail.parents.previous==parents.tail&&t.parents.real.parents.family.parents.adjoint==parents.real.parents.family.parents.adjoint,"IDENTICAL actual preceding tail and E7 parent for supplied arrow; not allP7");}
  public RationalComplex[][] sourceArrowRealityDefect(Result target){RationalComplex[][] a=sourceArrowTo(target);return Qi.sub(Qi.mul(target.parents.real.sourceReality(),Qi.conj(a)),Qi.mul(a,parents.real.sourceReality()));}
 }
 static RationalComplex[][] complete(RationalComplex[][] even,RationalComplex[][] odd){RationalComplex[][] b=Qi.zero(32,32);List<Integer> o=Session116Fock.oddMasks();for(int i=0;i<32;i++)for(int j=0;j<16;j++){b[i][Session84Base.EVEN[j]]=even[i][j];b[i][o.get(j)]=odd[i][j];}return b;}
 static RationalComplex[][] retract(RationalComplex[][] even,RationalComplex[][] odd){RationalComplex[][] b=Qi.zero(32,32);List<Integer> o=Session116Fock.oddMasks();for(int i=0;i<16;i++)for(int j=0;j<32;j++){b[Session84Base.EVEN[i]][j]=even[i][j];b[o.get(i)][j]=odd[i][j];}return b;}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual parent-bound equipped bridge");return new Result(q);}
}
