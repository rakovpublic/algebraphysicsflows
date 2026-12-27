package mathematics.jordan;
import java.util.*;import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact evaluated normal sequence over Q(i), extending to C.
 * The global/local-scheme proof is in POLARIZATION_NORMAL_PROOF.md; catalog ranks are controls, not its proof. */
public final class Session110Normal {
 private Session110Normal(){}
 public static final class Request implements java.io.Serializable {
  public final Session110Polarization.Result parent;private final RationalComplex[] point;
  public Request(Session110Polarization.Result p,RationalComplex[] s){need(p!=null&&p.valid(),"actual source/polarization parent");Session110Polarization.checkSpinor(s);need(!Qi.isZero(s),"nonzero pure-spinor locus; origin is singular and has no rank-five sequence");parent=p;point=s.clone();}
  public RationalComplex[] point(){return point.clone();}public boolean valid(){return parent.valid()&&!Qi.isZero(point);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;private final RationalComplex[][] beta,kernel,L,normalLift,quotient,P2,P1,P0;
  public final int rank,tangentDimension;
  private Result(Request q){parents=q;RationalComplex[] p=q.point;Session88Clifford.PS pc=Session88Clifford.peirce(Session110Polarization.full(p));
   need(pc.L.dim()==5,"actual nonzero pure point, annihilator dimension5");need(Qi.isZero(q.parent.tensor.beta(p,p)),"pure diagonal identity");
   beta=q.parent.tensor.at(p);rank=Qi.rank(beta);need(rank==5,"normal rank5 at nonzero pure point");
   List<RationalComplex[]> kb=Qi.kernel(beta);tangentDimension=kb.size();kernel=Qi.columns(kb,16);L=Qi.columns(pc.L.vecs(),10);
   quotient=Qi.zero(5,16);for(int j=0;j<16;j++){RationalComplex[] x=Qi.solve(L,Qi.column(beta,j));need(x!=null,"actual vector-polarization image is L_p, not just dimension5");for(int i=0;i<5;i++)quotient[i][j]=x[i];}
   P2=Qi.copy(pc.peirce.p1);P1=Qi.copy(pc.peirce.pHalf);P0=Qi.copy(pc.peirce.p0);
   need(Qi.isZero(Qi.mul(beta,Qi.add(P2,P1)))&&Qi.equal(Qi.mul(beta,P0),beta),"actual Peirce tangent/normal compatibility");
   need(Qi.rank(Qi.add(P2,P1))==11&&Qi.rank(P0)==5,"actual Peirce ranks, not an inferred identification");
   RationalComplex[][] A=Qi.mul(P0,Qi.adjoint(quotient));normalLift=Qi.mul(A,Session88Clifford.inverse(Qi.mul(quotient,A)));
   need(Qi.equal(Qi.mul(quotient,normalLift),Qi.identity(5))&&Qi.equal(Qi.mul(normalLift,quotient),P0),"actual quotient/reconstruction and Peirce normal inverse");
   need(Qi.equal(Qi.mul(beta,normalLift),L)&&Qi.isZero(Qi.mul(beta,kernel))&&tangentDimension==11,"normal exact sequence maps");
  }
  public boolean valid(){return parents.valid()&&rank==5&&tangentDimension==11;}
  public RationalComplex[][] differential(){return Qi.copy(beta);}public RationalComplex[][] tangent(){return Qi.copy(kernel);}public RationalComplex[][] annihilator(){return Qi.copy(L);}
  public RationalComplex[][] quotient(){return Qi.copy(quotient);}public RationalComplex[][] lift(){return Qi.copy(normalLift);}
  public RationalComplex[][] radialProjector(){return Qi.copy(P2);}public RationalComplex[][] halfProjector(){return Qi.copy(P1);}public RationalComplex[][] normalProjector(){return Qi.copy(P0);}
  public RationalComplex[] normalCoordinates(RationalComplex[] variation){Session110Polarization.checkSpinor(variation);return Qi.apply(quotient,variation);}
  public RationalComplex[] tangentPart(RationalComplex[] variation){Session110Polarization.checkSpinor(variation);return Qi.apply(Qi.add(P2,P1),variation);}
  /** Normal input is explicit; an admissible tangent is not promoted to a nonzero normal fluctuation. */
  public RationalComplex[] tangentCoordinates(RationalComplex[] v){Session110Polarization.checkSpinor(v);need(Qi.isZero(Qi.apply(beta,v)),"admissible cone tangent has ZERO normal image");RationalComplex[] c=Qi.solve(kernel,v);need(c!=null,"actual tangent coordinates");return c;}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual nonzero pure normal request");return new Result(q);}
 public static final class Bundle implements java.io.Serializable {
  public final Session110Polarization.Result parent;public final List<Result> vertices;public final String domain="NONZERO_PURE_CONE_NORMAL_BUNDLE; NOT_PURE_TANGENT_FLUCTUATION_OR_PHYSICAL_D";
  private Bundle(Session110Polarization.Result p){parent=p;List<Result> n=new ArrayList<>();Session85Complex.Cx cx=Session91Base.cxs().get(p.parent.parents.complex);List<RationalComplex[][]> projectors=p.parent.projectors();for(int i=0;i<cx.V.size();i++){Result x=construct(new Request(p,Session88Clifford.even(cx.V.get(i).p)));need(Qi.equal(Qi.mul(projectors.get(i),x.beta),x.beta),"same actual S109 L-valued incidence fibre, not dimension identification");n.add(x);}vertices=Collections.unmodifiableList(n);}
  public boolean valid(){return parent.valid()&&vertices.size()==parent.parent.vertices();}
  /** Canonical point-evaluated normal-to-incidence square. The result is L-valued, not a physical interaction. */
  public List<RationalComplex[]> evaluate(List<RationalComplex[]> w){need(w!=null&&w.size()==vertices.size(),"factored vertex variations");List<RationalComplex[]> s=new ArrayList<>();for(int i=0;i<w.size();i++){Session110Polarization.checkSpinor(w.get(i));s.add(Qi.apply(vertices.get(i).beta,w.get(i)));}return Collections.unmodifiableList(s);}
  public List<RationalComplex[]> incidence(List<RationalComplex[]> w){return parent.parent.differential(evaluate(w));}
  /** (delta beta)^*=beta^* delta^*, with the SAME S109 target-edge metric/domain. */
  public List<RationalComplex[]> incidenceAdjoint(List<RationalComplex[]> edgeValues){List<RationalComplex[]> d=parent.parent.adjoint(edgeValues),out=new ArrayList<>();for(int i=0;i<vertices.size();i++)out.add(Qi.apply(Qi.adjoint(vertices.get(i).beta),d.get(i)));return Collections.unmodifiableList(out);}
 }
 public static final class AdjointRequest implements java.io.Serializable {
  public final Bundle parent;private final List<RationalComplex[]> values;
  public AdjointRequest(Bundle p,List<RationalComplex[]> e){need(p!=null&&p.valid()&&e!=null,"actual normal bundle and target-edge cochain");parent=p;List<RationalComplex[]> z=new ArrayList<>();for(RationalComplex[] x:e){need(x!=null,"actual edge value");z.add(x.clone());}values=Collections.unmodifiableList(z);}
  public boolean valid(){return parent.valid();}public List<RationalComplex[]> edgeValues(){List<RationalComplex[]> z=new ArrayList<>();for(RationalComplex[] x:values)z.add(x.clone());return Collections.unmodifiableList(z);}
 }
 public static final class Adjoint implements java.io.Serializable {
  public final AdjointRequest parents;private final List<RationalComplex[]> values;
  private Adjoint(AdjointRequest q){parents=q;values=q.parent.incidenceAdjoint(q.values);}
  public boolean valid(){return parents.valid();}public List<RationalComplex[]> values(){List<RationalComplex[]> z=new ArrayList<>();for(RationalComplex[] x:values)z.add(x.clone());return Collections.unmodifiableList(z);}
 }
 public static Adjoint adjoint(AdjointRequest q){need(q!=null&&q.valid(),"actual adjoint request");return new Adjoint(q);}
 public static Bundle bundle(Session110Polarization.Result p){need(p!=null&&p.valid(),"actual native polarization parent");return new Bundle(p);}
}
