package mathematics.jordan;

import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Perturbative four-dimensional Weyl-representation trace tensors on the
 * ACTUAL derived coefficient action, conditional on an explicit commuting
 * grading. The grading is supplied equipment, not derived physical chirality.
 * No claim about Pfaffian/reality factors, boundary inflow, non-Spin domains,
 * global groups, or global anomalies follows from these local traces. */
public final class Session121GradedAnomalies {
 private Session121GradedAnomalies() {}
 public static final class Request implements java.io.Serializable {
  public final Session121ActionSymmetry.Result symmetry;
  private final RationalComplex[][] chirality;
  public Request(Session121ActionSymmetry.Result s,RationalComplex[][] c){
   need(s!=null&&s.valid(),"actual derived same-object symmetry result");Session107TensorLaws.shape(c,s.fieldDimension,s.fieldDimension);
   need(Qi.equal(Qi.mul(c,c),Qi.identity(s.fieldDimension)),"explicit complex-linear involution on the entire specified carrier");
   for(int a=0;a<s.dimension;a++)need(Qi.isZero(Qi.commutator(c,s.fieldGenerator(a))),"grading must commute with EVERY derived generator; no representation projection");
   symmetry=s;chirality=Qi.copy(c);
  }
  public boolean valid(){return symmetry!=null&&symmetry.valid();}public RationalComplex[][] chirality(){return Qi.copy(chirality);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final int generators,positiveDimension,negativeDimension;
  public final boolean mixedGravitationalZero,cubicZero;
  public final String scope="CONDITIONAL_4D_COMPLEX_WEYL_LOCAL_TRACE_TENSORS_ONLY; PHYSICAL_CHIRALITY_AND_GLOBAL_CONSISTENCY_UNPROVED";
  private final RationalComplex[] linear;
  private final RationalComplex[][][] cubic;
  private Result(Request p){parents=p;Session121ActionSymmetry.Result s=p.symmetry;generators=s.dimension;positiveDimension=Qi.rank(Qi.add(Qi.identity(s.fieldDimension),p.chirality));negativeDimension=Qi.rank(Qi.sub(Qi.identity(s.fieldDimension),p.chirality));need(positiveDimension+negativeDimension==s.fieldDimension,"complete involutive grading split");linear=Qi.zeros(generators);cubic=new RationalComplex[generators][generators][generators];boolean lz=true,cz=true;
   for(int a=0;a<generators;a++){linear[a]=Qi.trace(Qi.mul(p.chirality,s.fieldGenerator(a)));lz&=Qi.isZero(linear[a]);for(int b=0;b<generators;b++)for(int c=0;c<generators;c++){RationalComplex[][] anticommutator=Qi.add(Qi.mul(s.fieldGenerator(b),s.fieldGenerator(c)),Qi.mul(s.fieldGenerator(c),s.fieldGenerator(b)));cubic[a][b][c]=Qi.trace(Qi.mul(p.chirality,Qi.mul(s.fieldGenerator(a),anticommutator)));cz&=Qi.isZero(cubic[a][b][c]);}}
   mixedGravitationalZero=lz;cubicZero=cz;
   for(int a=0;a<generators;a++)for(int b=0;b<generators;b++){
    RationalComplex linearWard=Qi.ZERO;for(int j=0;j<generators;j++)linearWard=linearWard.add(s.bracket(a,b)[j].multiply(linear[j]));need(Qi.isZero(linearWard),"mixed trace vanishes on the derived commutator algebra");
    for(int c=0;c<generators;c++){need(cubic[a][b][c].equals(cubic[b][a][c])&&cubic[a][b][c].equals(cubic[a][c][b]),"complete symmetric cubic anomaly tensor");for(int d=0;d<generators;d++){RationalComplex ward=Qi.ZERO;for(int j=0;j<generators;j++)ward=ward.add(s.bracket(a,b)[j].multiply(cubic[j][c][d])).add(s.bracket(a,c)[j].multiply(cubic[b][j][d])).add(s.bracket(a,d)[j].multiply(cubic[b][c][j]));need(Qi.isZero(ward),"exact adjoint Ward identity of the computed cubic tensor");}}
   }
  }
  public boolean valid(){return parents!=null&&parents.valid();}public RationalComplex[] mixedGravitational(){return linear.clone();}public RationalComplex cubic(int a,int b,int c){need(a>=0&&a<generators&&b>=0&&b<generators&&c>=0&&c<generators,"actual derived generator indices");return cubic[a][b][c];}
  public boolean localTracesVanish(){return mixedGravitationalZero&&cubicZero;}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual same representation and commuting grading");return new Result(p);}
}
