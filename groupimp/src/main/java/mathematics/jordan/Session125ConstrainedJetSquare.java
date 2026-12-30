package mathematics.jordan;

import java.io.Serializable;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.RationalComplex;
import mathematics.topology.ResetDifferentialInput;
import mathematics.topology.ResetStateCertificate;
import mathematics.topology.ResetStateRequest;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124SourceExtensions.*;

/** Exact tangent restriction and conditional labelled lift; neither selects a physical derivative. */
public final class Session125ConstrainedJetSquare {
 private Session125ConstrainedJetSquare(){}

 public static final class Tangent implements Serializable {
  private static final long serialVersionUID=1L;
  public final ResetStateCertificate reset;
  public final int preDimension,postDimension,rank,nullity,cokernelDimension;
  private final RationalComplex[][] pre,post,map,image,kernel,cokernel;
  private Tangent(ResetStateCertificate r){
   reset=r;
   ResetStateRequest.ConstraintModule module=r.input.constraints;
   RationalComplex[][] a=exact(module.preGenerators),b=exact(module.postGenerators);
   RationalComplex[][] j=Qi.fromRational(r.input.reset.input.jacobian());
   pre=kernel(a,j[0].length);post=kernel(b,j.length);
   preDimension=width(pre);postDimension=width(post);
   RationalComplex[][] landing=Qi.mul(j,pre);
   need(Qi.isZero(Qi.mul(b,landing)),"actual affine reset maps pre tangents into post tangents");
   map=coords(post,landing);
   rank=Qi.rank(map);nullity=preDimension-rank;cokernelDimension=postDimension-rank;
   image=Qi.columns(Qi.image(map),postDimension);
   kernel=product(pre,kernel(map,preDimension),nullity);
   RationalComplex[][] frame=extendToIdentity(image,postDimension);
   RationalComplex[][] complement=Qi.zero(postDimension,cokernelDimension);
   for(int i=0;i<postDimension;i++)System.arraycopy(frame[i],rank,complement[i],0,cokernelDimension);
   cokernel=product(post,complement,cokernelDimension);
  }
  public RationalComplex[][] preBasis(){return Qi.copy(pre);}
  public RationalComplex[][] postBasis(){return Qi.copy(post);}
  /** Matrix in the displayed pre/post tangent bases. */
  public RationalComplex[][] map(){return Qi.copy(map);}
  public RationalComplex[][] imageBasis(){return product(post,image,rank);}
  public RationalComplex[][] kernelBasis(){return Qi.copy(kernel);}
  /** Representatives in the post tangent, not a canonical section of the quotient. */
  public RationalComplex[][] cokernelRepresentatives(){return Qi.copy(cokernel);}
 }

 private static RationalComplex[][] exact(RationalMatrix matrix){
  RationalComplex[][] out=Qi.zero(matrix.rows(),matrix.columns());
  for(int i=0;i<matrix.rows();i++)for(int j=0;j<matrix.columns();j++)out[i][j]=Qi.of(matrix.get(i,j));
  return out;
 }

 private static boolean affine(ResetStateCertificate r){
  if(r==null||!r.eventConstraintTransportVerified())return false;
  ResetDifferentialInput d=r.input.reset.input;
  return d.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||
    d.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP&&d.mapDefinition.affine();
 }
 public static Tangent tangent(ResetStateCertificate r){
  need(affine(r),"verified actual affine reset and constraint transport required");
  return new Tangent(r);
 }

 public static final class Request implements Serializable {
  private static final long serialVersionUID=1L;
  public final Session124EventBridgeAudit.Result event;
  public final Session124SourceExtensions.Result extension;
  public final Session124ConfigurationJets.Domain domain;
  public final Tangent tangent;
  private final RationalComplex[][] coarse;
  /** Coarse derivative from the displayed post tangent basis to the selected coarse label basis. */
  public Request(Session124EventBridgeAudit.Result event,Session124SourceExtensions.Result extension,
                 Session124ConfigurationJets.Domain domain,Tangent tangent,RationalComplex[][] coarse){
   this.event=event;this.extension=extension;this.domain=domain;this.tangent=tangent;
   need(coarse!=null,"explicit coarse tangent derivative required");
   for(RationalComplex[] row:coarse)need(row!=null,"non-null derivative rows required");
   this.coarse=Qi.copy(coarse);
   need(valid(),"identical event reset and chart parents and an exact coarse derivative in their tangent/domain bases required");
  }
  public boolean valid(){
   if(event==null||!event.valid()||!event.representedComparatorStep||!event.actualQueueTransitionToResetPoint||
      !event.chartSourceChanges||extension==null||!extension.valid()||event.parents.chartComparison!=extension.parent||
      tangent==null||tangent.reset!=event.parents.event.input.reset||!affine(tangent.reset)||domain==null||
      coarse.length!=extension.domain(domain).smallDimension)return false;
   for(RationalComplex[] row:coarse){
    if(row.length!=tangent.postDimension)return false;
    for(RationalComplex z:row)if(z==null)return false;
   }
   return true;
  }
 }

 public static final class Result implements Serializable {
  private static final long serialVersionUID=1L;
  public final Request parents;
  public final boolean admitsSquare;
  public final int obstructionSpaceDimension,obstructionRank,freeSquareDimension;
  private final RationalComplex[][] obstruction,particular;
  private Result(Request p){
   parents=p;
   Lift lift=p.extension.domain(p.domain);
   Tangent t=p.tangent;
   RationalComplex[][] reachable=product(lift.small,product(p.coarse,t.map,t.preDimension),t.preDimension);
   obstructionSpaceDimension=t.rank*lift.obstructionDimension;
   obstruction=Qi.zero(lift.obstructionDimension,t.preDimension);
   for(int k=0;k<t.preDimension;k++)put(obstruction,k,lift.obstruction(Qi.column(reachable,k)));
   obstructionRank=Qi.rank(obstruction);
   admitsSquare=obstructionRank==0;
   freeSquareDimension=admitsSquare?t.preDimension*lift.freeDimension:0;
   if(!admitsSquare){particular=null;return;}
   particular=Qi.zero(lift.large.length,t.preDimension);
   for(int k=0;k<t.preDimension;k++)put(particular,k,lift.lift(Qi.column(reachable,k)));
   need(Qi.equal(Qi.mul(p.extension.parent.fieldMap(),particular),reachable),"exact restricted commuting square");
  }
  public boolean valid(){return parents.valid();}
  public boolean nativeDerivativeDerived(){return false;}
  public RationalComplex[][] obstructionColumns(){return Qi.copy(obstruction);}
  public RationalComplex[][] fineKernelBasis(){return parents.extension.domain(parents.domain).kernelInFineAmbient();}
  public RationalComplex[][] particularFineDerivative(){
   need(admitsSquare,"no commuting lift for supplied coarse tangent derivative");return Qi.copy(particular);
  }
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual constrained jet square request required");return new Result(p);}
}
