package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.topology.CascadeState;
import mathematics.linear.RationalVector;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124ConfigurationJets.Domain.AFFINE_GENERATED;

/** Common positive representative rescaling commuting with a declared deletion and an actual label restriction. */
public final class Session124EndpointCalibration {
 private Session124EndpointCalibration(){}
 public static final class Request implements Serializable {
  public final Session124EventBridgeAudit.Result parent;
  private final Rational[] covector;
  private final List<RationalVector> anchors;
  public Request(Session124EventBridgeAudit.Result parent,List<RationalVector> anchors,Rational[] covector){
   need(anchors!=null&&covector!=null,"explicit endpoint anchors and exact covector required");
   this.parent=parent;this.anchors=Collections.unmodifiableList(new ArrayList<>(anchors));this.covector=covector.clone();
   need(valid(),"actual admitted coordinate deletion and nonidentity chart comparison, with distinct post-coordinate anchors");
  }
  public boolean valid(){
   if(parent==null||!parent.valid()||!parent.representedComparatorStep||!parent.chartSourceChanges||!parent.actualQueueTransitionToResetPoint)return false;
   CascadeState e=parent.parents.event;RationalVector b=e.input.reset.postState;
   if(e.input.reset.input.preState.dimension()!=b.dimension()+1||!Integer.valueOf(1).equals(e.spatialRank)||covector.length!=b.dimension())return false;
   if(!b.equals(delete(e.input.reset.input.preState,e.input.axis)))return false;
   Set<RationalVector> seen=new HashSet<>();seen.add(b);
   for(RationalVector a:anchors)if(a==null||a.dimension()!=b.dimension()||!seen.add(a))return false;
   for(Rational a:covector)if(a==null)return false;
   return true;
  }
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final RationalVector postBase;
  public final int freePostCovectorDimension,removedAxis;
  private final int[] separatingCoordinates;
  private final RationalComplex[][] beforeLabels,afterLabels;
  private final RationalComplex[][] restriction;
  private Result(Request p){
   parents=p;CascadeState e=p.parent.parents.event;postBase=e.input.reset.postState;removedAxis=e.input.axis;
   freePostCovectorDimension=postBase.dimension();Session124ConfigurationJets.Arrow chart=p.parent.parents.chartComparison;
   beforeLabels=chart.parents.to.tangent.source.parents.labels();afterLabels=chart.parents.from.tangent.source.parents.labels();restriction=chart.fieldMap();
   need(compatible(beforeLabels,afterLabels),"the actual retained chart labels agree before any rescaling");
   separatingCoordinates=new int[p.anchors.size()];
   for(int k=0;k<p.anchors.size();k++){
    RationalVector a=p.anchors.get(k);int i=0;while(a.get(i).equals(postBase.get(i)))i++;
    separatingCoordinates[k]=i;
   }
   need(containsAffine(chart.parents.to,flat(beforeLabels))&&containsAffine(chart.parents.from,flat(afterLabels)),"common radial velocity is admitted in both generated affine jets");
  }
  public boolean valid(){return parents.valid();}
  public Rational afterScale(RationalVector x){
   requireDimension(x);Rational y=Rational.ZERO;
   for(int i=0;i<postBase.dimension();i++)y=y.add(parents.covector[i].multiply(x.get(i).subtract(postBase.get(i))));
   for(int k=0;k<separatingCoordinates.length;k++){
    int i=separatingCoordinates[k];Rational a=parents.anchors.get(k).get(i),v=x.get(i).subtract(a).divide(postBase.get(i).subtract(a));
    y=y.multiply(v).multiply(v);
   }
   return Rational.ONE.add(y).add(y.multiply(y));
  }
  public Rational beforeScale(RationalVector x){return afterScale(project(x));}
  public Rational[] afterCovectorAtBase(){return parents.covector.clone();}
  public Rational[] beforeCovectorAtBase(){
   Rational[] a=new Rational[postBase.dimension()+1];for(int i=0,j=0;i<a.length;i++)a[i]=i==removedAxis?Rational.ZERO:parents.covector[j++];return a;
  }
  public RationalComplex[][] afterVelocityAtBase(RationalVector delta){
   requireDimension(delta);Rational f=Rational.ZERO;for(int i=0;i<postBase.dimension();i++)f=f.add(parents.covector[i].multiply(delta.get(i)));
   return Qi.scale(afterLabels,f);
  }
  public RationalComplex[][] afterRepresentatives(RationalVector x){return Qi.scale(afterLabels,afterScale(x));}
  public RationalComplex[][] beforeRepresentatives(RationalVector x){return Qi.scale(beforeLabels,beforeScale(x));}
  public boolean commutesAt(RationalVector x){return compatible(beforeRepresentatives(x),afterRepresentatives(project(x)));}
  private RationalVector project(RationalVector x){need(x!=null&&x.dimension()==postBase.dimension()+1,"actual pre-reset coordinate dimension");return delete(x,removedAxis);}
  private void requireDimension(RationalVector x){need(x!=null&&x.dimension()==postBase.dimension(),"actual post-reset coordinate dimension");}
  private boolean compatible(RationalComplex[][] f,RationalComplex[][] c){return Qi.isZero(Qi.sub(Qi.apply(restriction,flat(f)),flat(c)));}
  public boolean nativeEndpointMapDerived(){return false;}
 }
 private static boolean containsAffine(Session124ConfigurationJets.Result jet,RationalComplex[] v){
  RationalComplex[][] b=jet.basis(AFFINE_GENERATED);
  return Qi.rank(Session110Deformation.concat(b,Qi.columns(Collections.singletonList(v),v.length)))==b[0].length;
 }
 private static RationalComplex[] flat(RationalComplex[][] a){return Session110Deformation.flatten(Qi.transpose(a));}
 private static RationalVector delete(RationalVector v,int axis){
  Rational[] a=new Rational[v.dimension()-1];for(int i=0,j=0;i<v.dimension();i++)if(i!=axis)a[j++]=v.get(i);return new RationalVector(a);
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual comparator calibration request");return new Result(p);}
}
