package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124SourceExtensions.*;
import mathematics.jordan.Session124SourceDiagram.Mode;

/** Compares coherent affine/projective/orbit diagrams with the limit of the objectwise quotient. */
public final class Session124DiagramReduction {
 private Session124DiagramReduction(){}
 public static final class Request implements Serializable {
  public final Session124SourceDiagram.Result affine,projective,orbit,quotient;
  public Request(Session124SourceDiagram.Result a,Session124SourceDiagram.Result b,Session124SourceDiagram.Result o,Session124SourceDiagram.Result q){
   need(a!=null&&b!=null&&o!=null&&q!=null&&a.valid()&&b.valid()&&o.valid()&&q.valid(),"actual computed source diagrams");
   need(a.parents.mode==Mode.AFFINE&&b.parents.mode==Mode.PROJECTIVE&&o.parents.mode==Mode.COMMON_SPIN_ORBIT&&q.parents.mode==Mode.ORBIT_QUOTIENT,"four distinct actual modes in requested order");
   for(Session124SourceDiagram.Result z:Arrays.asList(b,o,q)){
    need(a.parents.objects.equals(z.parents.objects)&&a.parents.arrows.equals(z.parents.arrows),"identical actual diagram objects and arrows in the same order");
   }affine=a;projective=b;orbit=o;quotient=q;
  }
  public boolean valid(){return affine.valid()&&projective.valid()&&orbit.valid()&&quotient.valid();}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int radialKernel,affineToProjectiveRank,projectiveLiftingObstruction,compatibleOrbitDimension,diagonalOrbitDimension;
  public final int orbitCoherenceExcess,quotientRank,quotientObstruction,diagonalOnlyReducedDimension,diagonalRawRayLieDimension;
  public final String scope="REDUCTION_OF_ACTUAL_FINITE_DIAGRAM; NO_PHYSICAL_GAUGE_OR_RESET";
  private final RationalComplex[][] h,o,q,diagonal;
  private Result(Request p){
   parents=p;h=map(p.affine,p.projective,0);o=map(p.orbit,p.projective,1);q=map(p.projective,p.quotient,2);
   affineToProjectiveRank=Qi.rank(h);radialKernel=p.affine.dimension-affineToProjectiveRank;
   projectiveLiftingObstruction=p.projective.dimension-affineToProjectiveRank;
   compatibleOrbitDimension=Qi.rank(o);quotientRank=Qi.rank(q);quotientObstruction=p.quotient.dimension-quotientRank;
   need(compatibleOrbitDimension==p.orbit.dimension&&compatibleOrbitDimension+quotientRank==p.projective.dimension,"kernel of quotient of compatible families is exactly compatible orbit families");
   need(Qi.isZero(product(q,o,p.orbit.dimension)),"actual orbit embedding is killed by quotient");
   List<RationalComplex[][]> ds=new ArrayList<>();int size=0,count=-1;
   for(int i=0;i<p.projective.parents.objects.size();i++){
    Session124ConfigurationJets.Result j=p.projective.parents.objects.get(i);RationalComplex[][] labels=j.tangent.source.parents.labels();
    List<RationalComplex[]> cols=new ArrayList<>();for(RationalComplex[][] x:Session122NativeIsotropy.ambientGenerators(j.tangent.source.parents))cols.add(Session110Deformation.flatten(Qi.transpose(Qi.mul(x,labels))));
    if(count<0)count=cols.size();else need(count==cols.size(),"same native ambient Spin frame on the actual source diagrams");
    RationalComplex[][] block=coords(p.projective.objectFrame(i),Session124LocalJetSupports.horizontalize(j,Qi.columns(cols,labels.length*labels[0].length)));ds.add(block);size+=block.length;
   }
   RationalComplex[][] D=stack(ds,size,count);diagonal=coords(p.projective.basis(),D);diagonalOrbitDimension=Qi.rank(diagonal);
   need(Qi.isZero(product(q,diagonal,count)),"one simultaneous native Spin action lies in the compatible orbit kernel");
   orbitCoherenceExcess=compatibleOrbitDimension-diagonalOrbitDimension;diagonalOnlyReducedDimension=p.projective.dimension-diagonalOrbitDimension;
   diagonalRawRayLieDimension=count-diagonalOrbitDimension;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] affineProjection(){return Qi.copy(h);}
  public RationalComplex[][] compatibleOrbitInclusion(){return Qi.copy(o);}
  public RationalComplex[][] quotientMap(){return Qi.copy(q);}
  public RationalComplex[][] diagonalSpinMap(){return Qi.copy(diagonal);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual matched source diagrams for diagram reduction");return new Result(p);}
 private static RationalComplex[][] map(Session124SourceDiagram.Result from,Session124SourceDiagram.Result to,int kind){
  List<RationalComplex[][]> ds=new ArrayList<>();int size=0;
  for(int i=0;i<from.parents.objects.size();i++){
   Session124ConfigurationJets.Result j=from.parents.objects.get(i);RationalComplex[][] F=from.objectFrame(i),a=product(F,from.marginal(i),from.dimension);
   RationalComplex[][] y=kind==2?Session124LocalJetSupports.quotient(j,a):coords(to.objectFrame(i),kind==0?Session124LocalJetSupports.horizontalize(j,a):a);
   // The diagram quotient frame is the same ordered complement produced by S124c1.
   ds.add(y);size+=y.length;
  }
  return coords(to.basis(),stack(ds,size,from.dimension));
 }
 private static RationalComplex[][] stack(List<RationalComplex[][]> blocks,int rows,int columns){
  RationalComplex[][] out=Qi.zero(rows,columns);int i=0;for(RationalComplex[][] a:blocks)for(RationalComplex[] row:a)out[i++]=row.clone();return out;
 }
}
