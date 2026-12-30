package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.topology.CascadeState;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124ConfigurationJets.Domain;

/** Exact conditional intertwiner square between coordinate deletion and a labelled field restriction. */
public final class Session124ComparatorJetSquare {
 private Session124ComparatorJetSquare(){}
 public static final class Request implements Serializable {
  public final Session124EventBridgeAudit.Result event;
  public final Session124SourceExtensions.Result extension;
  public final Domain domain;
  private final RationalComplex[][] postDerivative;
  public Request(Session124EventBridgeAudit.Result event,Session124SourceExtensions.Result extension,Domain domain,RationalComplex[][] derivative){
   this.event=event;this.extension=extension;this.domain=domain;
   need(derivative!=null,"explicit post-coordinate derivative matrix required");
   for(RationalComplex[] row:derivative)need(row!=null,"non-null derivative rows required");
   postDerivative=Qi.copy(derivative);
   need(valid(),"actual common chart comparison and compatible declared one-axis reset and post derivative");
  }
  public boolean valid(){
   if(event==null||!event.valid()||!event.representedComparatorStep||!event.actualQueueTransitionToResetPoint||!event.chartSourceChanges||extension==null||!extension.valid()||event.parents.chartComparison!=extension.parent||domain==null)return false;
   CascadeState s=event.parents.event;int n=s.input.reset.input.preState.dimension(),m=s.input.reset.postState.dimension();
   if(m!=n-1||!Integer.valueOf(1).equals(s.spatialRank)||postDerivative.length!=extension.domain(domain).small.length)return false;
   for(RationalComplex[] row:postDerivative){if(row.length!=m)return false;for(RationalComplex z:row)if(z==null)return false;}
   return true;
  }
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final boolean admitsSquare;
  public final int obstructionSpaceDimension,freeSquareDimension,removedAxis;
  private final RationalComplex[][] obstruction,particular,kernel;
  private Result(Request p){
   parents=p;CascadeState s=p.event.parents.event;int n=s.input.reset.input.preState.dimension(),m=n-1;
   removedAxis=s.input.axis;Session124SourceExtensions.Lift L=p.extension.domain(p.domain);
   obstructionSpaceDimension=m*L.obstructionDimension;
   obstruction=Qi.zero(L.obstructionDimension,m);
   boolean ok=true;
   for(int i=0;i<m;i++){
    RationalComplex[] ob=L.obstruction(Qi.column(p.postDerivative,i));ok&=Qi.isZero(ob);
    for(int j=0;j<ob.length;j++)obstruction[j][i]=ob[j];
   }
   admitsSquare=ok;freeSquareDimension=ok?n*L.freeDimension:0;
   kernel=L.kernelInFineAmbient();
   if(!ok){particular=null;return;}
   particular=Qi.zero(L.large.length,n);RationalComplex[][] c=Qi.zero(L.small.length,n);
   for(int i=0,j=0;i<n;i++)if(i!=removedAxis){
    RationalComplex[] v=Qi.column(p.postDerivative,j++),w=L.lift(v);
    for(int k=0;k<v.length;k++)c[k][i]=v[k];for(int k=0;k<w.length;k++)particular[k][i]=w[k];
   }
   RationalComplex[][] r=p.extension.parent.fieldMap();
   need(Qi.equal(Qi.mul(r,particular),c)&&Qi.isZero(Qi.mul(r,kernel)),"exact commuting square and relative free columns");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] obstructionColumns(){return Qi.copy(obstruction);}
  public RationalComplex[][] fineKernelBasis(){return Qi.copy(kernel);}
  public RationalComplex[][] particularFineDerivative(){need(admitsSquare,"no commuting lift for supplied coarse derivative");return Qi.copy(particular);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual labelled comparator square request");return new Result(p);}
}
