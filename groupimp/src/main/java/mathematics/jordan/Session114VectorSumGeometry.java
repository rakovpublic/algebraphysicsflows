package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;
/** A NEW six-row complex-corner rank witness resolves the supplied vector-sum
 * intersection at its actual matched lift. No generic polynomial solver and
 * no assumption that a real residual kernel is complex-linear. */
public final class Session114VectorSumGeometry {
 private Session114VectorSumGeometry(){}
 private static final int[][] WITNESS={{0,0,8,28},{0,0,8,29},{0,0,9,29},{0,1,14,27},{0,1,14,28},{0,1,14,29}};
 public static final class Stratum implements java.io.Serializable {
  public final int declaredCopies,maxRank,dimension,singularMaxRank;
  private Stratum(int m){need(m>=0,"supplied nonnegative copy count");declaredCopies=m;maxRank=Math.min(m,4);dimension=maxRank*(16-maxRank);singularMaxRank=maxRank>0&&maxRank<4?maxRank-1:-1;}
 }
 public static final class Result implements java.io.Serializable {
  public final Session112Channels.Admission parent;
  public final int complexResidualRank;
  public final String scope="MATCHED_SUPPLIED_DOMAIN_II_VECTOR_CHANNEL_ONLY; exact admitted determinantal variety; no physical source copy/channel law";
  private final RationalComplex[][] witness;
  private final RationalMatrix h,leftInverse,q;
  private Result(Session112Channels.Admission p){parent=p;Session111SourceInteraction.Audit a=p.parents.equipped.audit;Session107Operator.Lift lift=a.target.parent.lift();
   h=a.admittedBasis();q=a.quotientResidual();need(h.columns()==4&&h.rank()==4&&q.rank()==6,"actual imported four-plane and rank-six real quotient");leftInverse=h.pseudoinverse();
   RationalComplex[][] gamma=lift.grading(),plus=Qi.scale(Qi.add(Qi.identity(32),gamma),Rational.of(1,2)),minus=Qi.scale(Qi.sub(Qi.identity(32),gamma),Rational.of(1,2));
   List<RationalComplex[][]> amps=a.rawAmplitudes(),ls=lift.left(),rs=lift.right();
   for(RationalComplex[][] b:amps)need(Qi.equal(Qi.mul(plus,Qi.mul(b,minus)),b),"actual separated chiral amplitude corner");
   for(RationalComplex[][] b:ls)need(Qi.isZero(Qi.commutator(gamma,b)),"all actual left generators even");for(RationalComplex[][] b:rs)need(Qi.isZero(Qi.commutator(gamma,b)),"all actual right generators even");
   witness=Qi.zero(6,10);for(int c=0;c<10;c++){RationalComplex[][] first=Qi.commutator(amps.get(c),ls.get(0)),r0=Qi.commutator(first,rs.get(0)),r1=Qi.commutator(first,rs.get(1));for(int k=0;k<6;k++){int[] w=WITNESS[k];witness[k][c]=(w[1]==0?r0:r1)[w[2]][w[3]];}}
   complexResidualRank=Qi.rank(witness);need(complexResidualRank==6,"selected actual complex residual minor rank six; otherwise this branch theorem is unavailable");
   need(Qi.isZero(Qi.mul(witness,Session107FluctuationMap.realMatrix(h))),"actual H complexification is exactly the witness kernel by rank-nullity");
  }
  public boolean valid(){return parent.valid();}public RationalComplex[][] witness(){return Qi.copy(witness);}public RationalMatrix planeBasis(){return h;}public RationalMatrix quotient(){return q;}
  public int[][] selectedEntries(){int[][] out=new int[WITNESS.length][];for(int i=0;i<out.length;i++)out[i]=WITNESS[i].clone();return out;}
  public Stratum stratum(int suppliedCopies){return new Stratum(suppliedCopies);}
  public boolean admittedFactor(RationalMatrix t){need(t!=null&&t.rows()==10&&t.columns()==12,"actual real10 by real12 vector-sum factor");return q.multiply(t).isZero();}
  public RationalMatrix reducedCoordinates(RationalMatrix t){need(admittedFactor(t),"factor in the proved admitted vector-sum image");return leftInverse.multiply(t);}
  public RationalMatrix factor(RationalMatrix z){need(z!=null&&z.rows()==4&&z.columns()==12,"actual admitted-plane real coordinates");return h.multiply(z);}
  public boolean contains(Session112Channels.SumResult s){need(s!=null&&s.valid()&&s.parents.parent==parent,"same actual supplied vector-sum admission parent");boolean v=admittedFactor(s.factor());need(v==s.admitted,"new proved reduction agrees with complete residual, not a replaced evaluator");return v;}
 }
 public static Result construct(Session112Channels.Admission p){need(p!=null&&p.valid(),"actual complete diagnostic parent; conclusion restricted to its supplied vector subdomain");return new Result(p);}
}
