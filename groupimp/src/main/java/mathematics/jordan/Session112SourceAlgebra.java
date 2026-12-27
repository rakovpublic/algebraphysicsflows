package mathematics.jordan;
import mathematics.numbers.*;
import mathematics.representation.Echelon;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Endomorphism contracts on the source flag, NOT a postulated SM algebra.
 * The natural quaternion SUBALGEBRA is independent of the phase of a local
 * determinant trivialization; a particular quaternionic ANTILINEAR MAP is not. */
public final class Session112SourceAlgebra {
 private Session112SourceAlgebra(){}
 public enum Contract { ALL_GRADED_COMPLEX_ENDOMORPHISMS, WEAK_QUATERNION_SUBALGEBRA_CANDIDATE }
 public static final class Request implements java.io.Serializable {
  public final Session112SourceFlag.Flag flag;public final Contract contract;
  public Request(Session112SourceFlag.Flag f,Contract c){need(f!=null&&f.valid()&&c!=null,"actual source flag and declared endomorphism contract");flag=f;contract=c;}
  public boolean valid(){return flag.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int realDimension,realCentreDimension;
  public final String determinantStatus="Abstract det(E) and metric-induced determinant-line-twisted pseudoreality; no canonical unit epsilon section. Quaternion commutant/subalgebra is phase-independent.";
  public final String physicalSelection="UNDERDETERMINED: neither contract is adopted as the unique physical finite algebra; no independent extra C or full32-state bimodule follows";
  private final List<RationalComplex[][]> basis,centre;private final RationalComplex[][] metric,epsilon,j;
  private final List<mathematics.linear.RationalVector> products,stars;
  private Result(Request q){parents=q;RationalComplex[][] frame=Session112SourceFlag.join(q.flag.complement(),q.flag.intersection());metric=Qi.mul(Qi.adjoint(frame),frame);epsilon=new RationalComplex[][]{{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}};RationalComplex[][] g=Qi.zero(2,2);for(int a=0;a<2;a++)for(int b=0;b<2;b++)g[a][b]=metric[a][b];j=Qi.mul(Session107Effective.inverse(g),epsilon);
   List<RationalComplex[][]> bs=new ArrayList<>();
   if(q.contract==Contract.ALL_GRADED_COMPLEX_ENDOMORPHISMS){for(int a=0;a<5;a++)for(int b=0;b<5;b++)if((a<2)==(b<2))for(RationalComplex z:Arrays.asList(Qi.ONE,Qi.I)){RationalComplex[][] m=Qi.zero(5,5);m[a][b]=z;bs.add(m);}}
   else { // Solve a j=j conjugate(a) over R, retaining the actual source metric.
    List<RationalComplex[][]> units=new ArrayList<>();List<mathematics.numbers.Rational[]> rows=new ArrayList<>();for(int a=0;a<2;a++)for(int b=0;b<2;b++)for(RationalComplex z:Arrays.asList(Qi.ONE,Qi.I)){RationalComplex[][] m=Qi.zero(2,2);m[a][b]=z;units.add(m);}mathematics.numbers.Rational[][] eq=Session106Geometry.zeros(8,8);for(int t=0;t<8;t++){Rational[] v=Qi.flattenRealified(Qi.sub(Qi.mul(units.get(t),j),Qi.mul(j,Qi.conj(units.get(t)))));for(int a=0;a<8;a++)eq[a][t]=v[a];}
    for(mathematics.linear.RationalVector v:new mathematics.linear.RationalMatrix(eq).nullspace()){RationalComplex[][] a=Session111SourceInteraction.linear(units,v),m=Qi.zero(5,5);for(int x=0;x<2;x++)for(int y=0;y<2;y++)m[x][y]=a[x][y];bs.add(m);}for(int a=2;a<5;a++)for(int b=2;b<5;b++)for(RationalComplex z:Arrays.asList(Qi.ONE,Qi.I)){RationalComplex[][] m=Qi.zero(5,5);m[a][b]=z;bs.add(m);}
   }
   basis=Session107Operator.copy(bs);realDimension=bs.size();Echelon span=new Echelon(50);for(RationalComplex[][] b:bs)need(span.add(Qi.flattenRealified(b)),"independent actual source algebra basis");need(span.coordinates(Qi.flattenRealified(Qi.identity(5)))!=null,"actual unit, not a dimension label");List<mathematics.linear.RationalVector> ps=new ArrayList<>(),ss=new ArrayList<>();List<Rational[]> centralRows=new ArrayList<>();
   for(RationalComplex[][] a:bs){Rational[] st=span.coordinates(Qi.flattenRealified(Session107Operator.hermitianReverse(metric,a)));need(st!=null,"source metric star closure");ss.add(new mathematics.linear.RationalVector(st));for(RationalComplex[][] b:bs){Rational[] c=span.coordinates(Qi.flattenRealified(Qi.mul(a,b)));need(c!=null,"complete multiplication closure");ps.add(new mathematics.linear.RationalVector(c));}}
   for(RationalComplex[][] b:bs){List<Rational[]> comm=new ArrayList<>();for(RationalComplex[][] a:bs)comm.add(Qi.flattenRealified(Qi.commutator(a,b)));for(int k=0;k<50;k++){Rational[] row=new Rational[realDimension];for(int t=0;t<realDimension;t++)row[t]=comm.get(t)[k];centralRows.add(row);}}
   List<RationalComplex[][]> ce=new ArrayList<>();for(Rational[] x:RationalEchelon.nullspace(centralRows,realDimension))ce.add(Session111SourceInteraction.linear(bs,new mathematics.linear.RationalVector(x)));centre=Session107Operator.copy(ce);realCentreDimension=ce.size();products=Collections.unmodifiableList(ps);stars=Collections.unmodifiableList(ss);
  }
  public boolean valid(){return parents.valid();}public List<RationalComplex[][]> basis(){return Session107Operator.copy(basis);}public List<RationalComplex[][]> centre(){return Session107Operator.copy(centre);}public RationalComplex[][] metric(){return Qi.copy(metric);}public RationalComplex[][] epsilon(){return Qi.copy(epsilon);}public RationalComplex[][] localPseudoreality(){return Qi.copy(j);}public List<mathematics.linear.RationalVector> products(){return products;}public List<mathematics.linear.RationalVector> stars(){return stars;}
  /** Actual associative defining action. The natural dual is a RIGHT action. */
  public RationalComplex[][] left(RationalComplex[][] a,RationalComplex[][] x){return Qi.mul(a,x);}
  public RationalComplex[][] right(RationalComplex[][] x,RationalComplex[][] b){return Qi.mul(x,b);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual source endomorphism request");return new Result(q);}
 /** U^t epsilon U=det(U)epsilon, for arbitrary GL2, not an SU2 assertion. */
 public static RationalComplex[][] determinantTransform(RationalComplex[][] u){Session107TensorLaws.shape(u,2,2);RationalComplex d=Session88Clifford.det(u);need(!Qi.isZero(d),"invertible actual determinant-line frame");RationalComplex[][] ep={{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}},out=Qi.mul(Qi.transpose(u),Qi.mul(ep,u));need(Qi.equal(out,Qi.scale(ep,d)),"determinant character, not epsilon invariance");return out;}
 /** For dLambda on Lambda^2 W, dLambda(I)=2I; hence not a unital associative
  * algebra homomorphism. This is a defect of that claimed functor only. */
 public static RationalComplex[][] exteriorDifferentialUnitDefect(){return Qi.scale(Qi.identity(10),Qi.of(2,0));}
}
