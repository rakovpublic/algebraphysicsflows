package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124SourceExtensions.*;

/** Kernel–cokernel hexagon for actual composable source-changing label restrictions. */
public final class Session124ExtensionSequence {
 private Session124ExtensionSequence(){}
 public static final class Request implements Serializable {
  public final Session124SourceExtensions.Result outer,inner,composite;
  public Request(Session124SourceExtensions.Result f,Session124SourceExtensions.Result g,Session124SourceExtensions.Result h){
   need(f!=null&&g!=null&&h!=null&&f.valid()&&g.valid()&&h.valid()&&f.parent.parents.to==g.parent.parents.from&&h.parent.parents.from==f.parent.parents.from&&h.parent.parents.to==g.parent.parents.to,"same actual source, middle and fine parents including the claimed composite");
   outer=f;inner=g;composite=h;
   need(Qi.equal(Qi.mul(f.parent.fieldMap(),g.parent.fieldMap()),h.parent.fieldMap()),"actual field map equals ordered restriction composite");
  }
  public boolean valid(){return outer.valid()&&inner.valid()&&composite.valid();}
 }
 public static final class Exact implements Serializable {
  private final int[] dimensions,ranks;
  private final RationalComplex[][][] arrows;
  public final int newCoarseObstruction,middleKernelNotReachable;
  private Exact(Lift f,Lift g,Lift h){
   need(Qi.equal(product(f.R,g.R,g.largeDimension),h.R),"identical domain-coordinate composite");
   RationalComplex[][] kf=kernel(f.R,f.largeDimension),kg=kernel(g.R,g.largeDimension),kh=kernel(h.R,h.largeDimension);
   dimensions=new int[]{g.freeDimension,h.freeDimension,f.freeDimension,g.obstructionDimension,h.obstructionDimension,f.obstructionDimension};
   arrows=new RationalComplex[][][]{coords(kh,kg),coords(kf,product(g.R,kh,h.freeDimension)),coker(g,kf),coker(h,product(f.R,representatives(g),g.obstructionDimension)),coker(f,representatives(h))};
   ranks=new int[arrows.length];for(int i=0;i<ranks.length;i++)ranks[i]=Qi.rank(arrows[i]);
   for(int i=0;i<dimensions.length;i++)need(dimensions[i]==(i==0?0:ranks[i-1])+(i==ranks.length?0:ranks[i]),"six-term kernel–cokernel sequence exact dimensions");
   for(int i=0;i+1<arrows.length;i++)need(Qi.isZero(product(arrows[i+1],arrows[i],dimensions[i])),"adjacent arrows compose to zero in the actual sequence");
   middleKernelNotReachable=ranks[2];newCoarseObstruction=ranks[3];
   need(newCoarseObstruction==f.rank-h.rank,"new coarse obstruction beyond the first restriction");
  }
  public int[] dimensions(){return dimensions.clone();}
  public int[] ranks(){return ranks.clone();}
  public RationalComplex[][] arrow(int i){return Qi.copy(arrows[i]);}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  private final EnumMap<Session124ConfigurationJets.Domain,Exact> seq=new EnumMap<>(Session124ConfigurationJets.Domain.class);
  public final String scope="EXACT_SEQUENCE_OF_LABEL_RESTRICTIONS_ONLY; NO_NATIVE_TEMPORAL_COMPOSITION";
  private Result(Request p){parents=p;for(Session124ConfigurationJets.Domain d:Session124ConfigurationJets.Domain.values())seq.put(d,new Exact(p.outer.domain(d),p.inner.domain(d),p.composite.domain(d)));}
  public boolean valid(){return parents.valid();}
  public Exact sequence(Session124ConfigurationJets.Domain d){return seq.get(d);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual composable extensions");return new Result(p);}
 private static RationalComplex[][] representatives(Lift l){
  RationalComplex[][] b=Qi.zero(l.smallDimension,l.obstructionDimension);
  for(int i=0;i<b.length;i++)System.arraycopy(l.cokernelFrame[i],l.rank,b[i],0,l.obstructionDimension);return b;
 }
 private static RationalComplex[][] coker(Lift l,RationalComplex[][] x){
  RationalComplex[][] a=coords(l.cokernelFrame,x);return Arrays.copyOfRange(a,l.rank,l.smallDimension);
 }
}
