package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Consequences of the source-conditional orbifold parity, BEFORE any normal
 * operator, global spin structure, Hilbert domain or zero-mode restriction.
 * Ordinary spin rows only: the column factor is arbitrary, not a selected B.
 * Reuses the existing gamma dictionary; no Clifford or Fourier engine is added.
 */
public final class Session119SourceFoldJets {
 private Session119SourceFoldJets(){}
 public static final class Request implements java.io.Serializable {
  public final int orientation,order;
  public Request(int epsilon,int highestDerivative){need((epsilon==1||epsilon==-1)&&highestDerivative>=0,"source parity sign +/-1 and nonnegative jet order; neither is a family rank");orientation=epsilon;order=highestDerivative;}
  public boolean valid(){return (orientation==1||orientation==-1)&&order>=0;}
 }
 public static final class Jet implements java.io.Serializable {
  public final Result parent;public final int coefficientColumns;
  private final List<RationalComplex[][]> derivatives;
  private Jet(Result p,List<RationalComplex[][]> a,int columns){parent=p;coefficientColumns=columns;derivatives=copy(a);}
  public List<RationalComplex[][]> derivatives(){return copy(derivatives);}
 }
 static List<RationalComplex[][]> copy(List<RationalComplex[][]> a){List<RationalComplex[][]> b=new ArrayList<>();for(RationalComplex[][] x:a)b.add(Qi.copy(x));return Collections.unmodifiableList(b);}
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="SOURCE_CONDITIONAL_ORBIFOLD_LOCAL_NORMAL_JETS_ONLY; no D_CDT, physical operator domain, source-to-P7 map, global spin structure, zero-mode truncation or selected family factor";
  private final RationalComplex[][] gamma5;
  private final List<RationalComplex[][]> constraints,inclusions,retractions;
  private Result(Request q){
   parents=q;
   // Exactly the ordinary Lorentz dictionary gamma5_L=-gamma5_E of S113,
   // independent of the unrelated internal lift/background premises of its Weyl assembly.
   gamma5=Qi.scale(Session96Chirality.g5(),Qi.ONE.negate());
   List<RationalComplex[][]> cs=new ArrayList<>(),is=new ArrayList<>(),rs=new ArrayList<>();
   for(int k=0;k<2;k++){
    RationalComplex[][] c=Qi.sub(Qi.identity(4),Qi.scale(gamma5,Qi.of(chirality(k),0)));
    RationalComplex[][] i=Qi.columns(Qi.kernel(c),4),r=Qi.mul(Session107Effective.inverse(Qi.mul(Qi.adjoint(i),i)),Qi.adjoint(i));
    cs.add(c);is.add(i);rs.add(r);
   }constraints=copy(cs);inclusions=copy(is);retractions=copy(rs);
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  private void degree(int k){need(k>=0&&k<=parents.order,"actual derivative degree of this jet parent");}
  public int chirality(int k){need(k>=0,"nonnegative normal derivative degree");return ((k&1)==0?1:-1)*parents.orientation;}
  public RationalComplex[][] gamma5(){return Qi.copy(gamma5);}
  public RationalComplex[][] constraint(int k){degree(k);return Qi.copy(constraints.get(k&1));}
  public RationalComplex[][] inclusion(int k){degree(k);return Qi.copy(inclusions.get(k&1));}
  public RationalComplex[][] retraction(int k){degree(k);return Qi.copy(retractions.get(k&1));}
  public RationalComplex[][] projector(int k){degree(k);return Qi.mul(inclusions.get(k&1),retractions.get(k&1));}
  public long spinJetDimension(){return 2L*((long)parents.order+1);}
  public long zeroTraceSpinJetDimension(){return 2L*parents.order;}
  private int shape(List<RationalComplex[][]> a,int rows){need(a!=null&&(long)a.size()==(long)parents.order+1,"one actual derivative coefficient per jet degree");RationalComplex[][] first=a.get(0);need(first!=null&&first.length==rows&&first[0]!=null,"factored spin rows");int cols=first[0].length;for(RationalComplex[][] x:a)Session107TensorLaws.shape(x,rows,cols);return cols;}
  public Jet jet(List<RationalComplex[][]> derivatives){int c=shape(derivatives,4);for(int k=0;k<=parents.order;k++)need(Qi.isZero(Qi.mul(constraints.get(k&1),derivatives.get(k))),"actual source parity at every normal derivative; not merely the value trace");return new Jet(this,derivatives,c);}
  public Jet include(List<RationalComplex[][]> coordinates){shape(coordinates,2);List<RationalComplex[][]> a=new ArrayList<>();for(int k=0;k<=parents.order;k++)a.add(Qi.mul(inclusions.get(k&1),coordinates.get(k)));return jet(a);}
  private void own(Jet a){need(a!=null&&a.parent==this,"identical source-parity jet parent");}
  public List<RationalComplex[][]> coordinates(Jet a){own(a);List<RationalComplex[][]> b=new ArrayList<>();for(int k=0;k<=parents.order;k++)b.add(Qi.mul(retractions.get(k&1),a.derivatives.get(k)));return copy(b);}
  /** A mathematical parity projection of raw local jets, NOT physical admission. */
  public Jet project(List<RationalComplex[][]> raw){shape(raw,4);List<RationalComplex[][]> a=new ArrayList<>();for(int k=0;k<=parents.order;k++)a.add(Qi.mul(projector(k),raw.get(k)));return jet(a);}
  public RationalComplex[][] trace(Jet a){own(a);return Qi.copy(a.derivatives.get(0));}
  public boolean hasZeroTrace(Jet a){return Qi.isZero(trace(a));}
  /** Jets store derivatives, not polynomial coefficients, so differentiation is
   * an exact shift, with NO factorial multiplier. It reverses parity. This is
   * NOT a choice of normal Dirac operator or a closed-operator realization. */
  public Jet differentiate(Jet a,Result target){own(a);need(parents.order>0&&target!=null&&target.valid()&&target.parents.order==parents.order-1&&target.parents.orientation==-parents.orientation,"normal derivative has the opposite parity and one lower jet order");return target.jet(a.derivatives.subList(1,a.derivatives.size()));}
  /** Unique zero-value lift of a derivative jet. Finite local jets only:
   * not a global integration rule or an inverse of an asserted source D. */
  public Jet zeroTracePrimitive(Jet a,Result target){own(a);need(target!=null&&target.valid()&&(long)target.parents.order==(long)parents.order+1&&target.parents.orientation==-parents.orientation,"zero-value primitive has opposite parity and one higher jet order");List<RationalComplex[][]> b=new ArrayList<>();b.add(Qi.zero(4,a.coefficientColumns));b.addAll(a.derivatives);return target.jet(b);}
  public Jet truncate(Jet a,Result target){own(a);need(target!=null&&target.valid()&&target.parents.orientation==parents.orientation&&target.parents.order<=parents.order,"same-parity lower jet parent, not a zero-mode selection");return target.jet(a.derivatives.subList(0,target.parents.order+1));}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual source-parity jet request");return new Result(q);}
}
