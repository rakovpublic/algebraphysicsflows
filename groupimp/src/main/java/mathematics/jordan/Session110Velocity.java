package mathematics.jordan;
import java.util.*;import mathematics.numbers.*;import static mathematics.jordan.Session107TensorLaws.need;

/** Constraint diagnostic on an ACTUAL internal spinor configuration, registered late on
 * the existing reset owner. No source-state/spatial/reset/evolution identification is invented. */
public final class Session110Velocity {
 private Session110Velocity(){}
 public enum Slice { AFFINE_CONE, FIXED_NORM, HORIZONTAL_PROJECTIVE }
 public static final class Request implements java.io.Serializable {
  public final Session110Deformation.Complex parent;public final Slice slice;private final List<RationalComplex[]> values;
  public Request(Session110Deformation.Complex p,List<RationalComplex[]> v,Slice s){need(p!=null&&p.valid()&&s!=null,"actual configuration/deformation and declared tangent slice");need(v!=null&&p.annihilates(p.coordinates(v)),"actual purity AND determinantal incidence velocity constraints");parent=p;slice=s;List<RationalComplex[]> a=new ArrayList<>();for(RationalComplex[] u:v)a.add(u.clone());values=Collections.unmodifiableList(a);}
  public List<RationalComplex[]> values(){List<RationalComplex[]> v=new ArrayList<>();for(RationalComplex[] x:values)v.add(x.clone());return Collections.unmodifiableList(v);}public boolean valid(){return parent.valid()&&slice!=null;}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final String scope="INTERNAL_ADMISSIBLE_VELOCITY_DIAGNOSTIC_ONLY; NO_SELECTED_EVOLUTION_RESET_SPATIAL_MAP_OR_COMPACTIFICATION";
  private final List<RationalComplex> innerProducts;private final Map<Integer,Rational> quotient;
  private Result(Request q){parents=q;List<RationalComplex> h=new ArrayList<>();for(int i=0;i<q.values.size();i++){RationalComplex z=Session88Clifford.herm(q.parent.parent.vertices.get(i).parents.point(),q.values.get(i));if(q.slice!=Slice.AFFINE_CONE)need(z.real.signum()==0,"fixed-norm tangent requires 2Re<h(p),velocity>=0");if(q.slice==Slice.HORIZONTAL_PROJECTIVE)need(Qi.isZero(z),"horizontal projective representative removes radial AND phase directions");h.add(z);}innerProducts=Collections.unmodifiableList(h);quotient=q.parent.quotient(q.values);}
  public boolean valid(){return parents.valid();}public List<RationalComplex> innerProducts(){return innerProducts;}public Map<Integer,Rational> quotient(){return Collections.unmodifiableMap(new TreeMap<>(quotient));}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual internal configuration velocity request, not a missing native reset");return new Result(q);}
}
