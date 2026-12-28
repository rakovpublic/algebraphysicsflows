package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual ad(h) image/partial inverse on the SAME source E7. The generation
 * Cartan and real trace-zero h are declared choices, NEVER physical eligibility.
 * No Fock/pair/family-number input is required to define this operator. */
public final class Session116AdjointSpectral {
 private Session116AdjointSpectral(){}
 public static final class Request implements java.io.Serializable {
  public final Session116Adjoint.Result adjoint;private final Rational[] lambda;
  public Request(Session116Adjoint.Result a,Rational[] l){need(a!=null&&a.valid()&&l!=null&&l.length==3,"actual adjoint and three Cartan eigenvalues, not family-count data");Rational t=Rational.ZERO;for(Rational z:l){need(z!=null,"real Cartan coefficient");t=t.add(z);}need(t.signum()==0,"traceless actual generation Cartan");adjoint=a;lambda=l.clone();}
  public Rational[] eigenvalues(){return lambda.clone();}public boolean valid(){return adjoint.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int imageDimension,kernelDimension;
  public final String scope="CHOICE_RELATIVE_ADJOINT_SPECTRAL_IMAGE; actual raw ADJOINT operator, not raw physical source states or sufficient fermion eligibility";
  private final Rational[] l;private final Session116Adjoint.Element h;private final List<Rational> squares;private final int[] ranks=new int[3];
  private Result(Request q){parents=q;l=q.eigenvalues();RationalComplex[][] d=Qi.zero(3,3);for(int i=0;i<3;i++)d[i][i]=new RationalComplex(Rational.ZERO,l[i]);h=q.adjoint.sl3(d);need(Qi.equal(h.matrix(),q.adjoint.source.realConjugate(h).matrix()),"actual compact source-real generation Cartan, not colour Cartan");need(Qi.isZero(Qi.add(Qi.adjoint(h.matrix()),h.matrix())),"actual compact generator is skew-Hermitian in the inherited faithful56 realization; HS is not the Killing form");Set<Rational> ss=new TreeSet<>();int n=0;
   for(int k=0;k<3;k++){int i=(k+1)%3,j=(k+2)%3;ranks[k]=(l[k].signum()==0?0:30)+(l[i].subtract(l[j]).signum()==0?0:2);n+=ranks[k];addSquare(ss,l[k]);for(int j0=k+1;j0<3;j0++)addSquare(ss,l[k].subtract(l[j0]));}
   imageDimension=n;kernelDimension=q.adjoint.source.dimension()-n;squares=Collections.unmodifiableList(new ArrayList<>(ss));
  }
  public boolean valid(){return parents.valid();}public Session116Adjoint.Element cartan(){return h;}public List<Rational> frequencySquares(){return squares;}public int[] algebraicFamilyRanks(){return ranks.clone();}
  public Rational discriminant(){Rational z=Rational.ONE;for(int i=0;i<3;i++){z=z.multiply(l[i]).multiply(l[i]);for(int j=i+1;j<3;j++){Rational x=l[i].subtract(l[j]);z=z.multiply(x).multiply(x);}}return z;}
  /** This is the original source bracket, not a diagonal label standing for it. */
  public Session116Adjoint.Element derivative(Session116Adjoint.Element x){return parents.adjoint.source.bracket(h,x);}
  /** Matched factored weight realization of ad(h), image projection or its partial inverse. */
  private Session116Adjoint.Element factored(Session116Adjoint.Element x,int kind){Session116Adjoint.Result a=parents.adjoint;a.source.same(x);RationalComplex[][] c=a.sl3Coordinates(x),r=Qi.zero(3,3);for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(i!=j)r[i][j]=c[i][j].multiply(factor(l[i].subtract(l[j]),kind));List<Session116Adjoint.Element> es=new ArrayList<>();List<RationalComplex> cs=new ArrayList<>();es.add(a.sl3(r));cs.add(Qi.ONE);for(int degree:new int[]{2,4})for(int mask:a.masks(degree))for(int f=0;f<3;f++){RationalComplex z=a.coefficient(x,degree,mask,f).multiply(factor(degree==2?l[f]:l[f].negate(),kind));if(!Qi.isZero(z)){es.add(a.evaluate(degree,mask,f));cs.add(z);}}return a.source.sum(es,cs.toArray(new RationalComplex[0]));}
  public RationalComplex innerProduct(Session116Adjoint.Element x,Session116Adjoint.Element y){parents.adjoint.source.same(x);parents.adjoint.source.same(y);return Session116Adjoint.tr(Qi.adjoint(x.matrix()),y.matrix());}
  public Session116Adjoint.Element factoredDerivative(Session116Adjoint.Element x){return factored(x,0);}
  public Session116Adjoint.Element image(Session116Adjoint.Element x){return factored(x,1);}
  public Session116Adjoint.Element preimage(Session116Adjoint.Element x){return factored(x,2);}
  public Session116Adjoint.Element kernel(Session116Adjoint.Element x){parents.adjoint.source.same(x);return parents.adjoint.source.sum(Arrays.asList(x,image(x)),new RationalComplex[]{Qi.ONE,Qi.ONE.negate()});}
  /** Product over DISTINCT nonzero frequency squares: Q0=prod(1+D^2/w^2).
   * It uses only the actual source bracket. Its degree drops on every stratum. */
  public Session116Adjoint.Element bracketZeroProjector(Session116Adjoint.Element x){parents.adjoint.source.same(x);Session116Adjoint.Element y=x;for(Rational s:squares)y=parents.adjoint.source.sum(Arrays.asList(y,derivative(derivative(y))),new RationalComplex[]{Qi.ONE,Qi.ONE.divide(Qi.of(s))});return y;}
 }
 private static void addSquare(Set<Rational> s,Rational x){if(x.signum()!=0)s.add(x.multiply(x));}
 private static RationalComplex factor(Rational w,int kind){if(w.signum()==0)return Qi.ZERO;RationalComplex z=new RationalComplex(Rational.ZERO,w);return kind==0?z:kind==1?Qi.ONE:Qi.ONE.divide(z);}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual adjoint spectral request");return new Result(q);}
}
