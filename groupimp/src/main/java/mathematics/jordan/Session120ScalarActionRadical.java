package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.RationalVector;
import mathematics.calculus.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Maximal arbitrary-local-scalar-field invisibility for the SPECIFIED finite
 * affine-fermion + quadratic-scalar-kinetic + polynomial-potential action.
 * Uses the full source odd Hessians, not just their profile/Yukawa image.
 * Invisible directions remain fields unless the physical source grants a
 * quotient. No Higgs count or actual full-SM action completeness is asserted. */
public final class Session120ScalarActionRadical {
 private Session120ScalarActionRadical() {}
 public static final class Request implements java.io.Serializable {
  public final Session120SourceFermionAction.Result base;
  public final List<Session120SourceFermionAction.Result> interactions;
  public final MultivariatePolynomial potential;
  public final int scalars;
  private final RationalComplex[][] kinetic;
  public Request(Session120SourceFermionAction.Result b,List<Session120SourceFermionAction.Result> ds,RationalComplex[][] k,MultivariatePolynomial v){
   need(b!=null&&b.valid()&&ds!=null&&!ds.isEmpty()&&v!=null&&v.variableCount()==ds.size(),"actual finite action with real scalar coordinates and matching polynomial variables");scalars=ds.size();Session107TensorLaws.shape(k,scalars,scalars);need(Qi.isRational(k)&&Qi.equal(k,Qi.transpose(k)),"actual real symmetric scalar kinetic coefficient; no positivity adoption");
   for(Session120SourceFermionAction.Result a:ds){need(a!=null&&a.valid()&&a.parents.source==b.parents.source&&a.coefficientDimension==b.coefficientDimension&&a.parents.realSquare==b.parents.realSquare&&a.parents.normalization.equals(b.parents.normalization),"identical full field/domain/normalization parents for every affine operator coefficient");for(int site=0;site<b.labels;site++)need(Qi.equal(a.parents.real(site),b.parents.real(site))&&Qi.equal(a.parents.metric(site),b.parents.metric(site))&&Qi.equal(a.parents.frame(site),b.parents.frame(site)),"same actual represented J/pairing/inclusion, not equal source dimensions alone");}
   base=b;interactions=Collections.unmodifiableList(new ArrayList<>(ds));potential=v;kinetic=Qi.copy(k);
  }
  public boolean valid(){return base!=null&&base.valid();}public RationalComplex[][] kinetic(){return Qi.copy(kinetic);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final int scalars,fermionVisibleRank,radicalDimension,quotientDimension;
  public final String scope="MAXIMAL_LOCAL_TRANSLATION_RADICAL_OF_SPECIFIED_FULL_FINITE_ACTION; NOT_PHYSICAL_FIELD_DELETION_OR_ONE_HIGGS";
  private final RationalComplex[][] fermionEquations,potentialEquations,equations,radical,quotient,section,quotientKinetic;
  private final List<RationalComplex[][]> quotientFermions;
  private final MultivariatePolynomial quotientPotential;
  private final List<List<Integer>> derivativeMonomials;
  private Result(Request p){
   parents=p;scalars=p.scalars;int n=p.base.labels*p.base.coefficientDimension,pairs=n*(n-1)/2;
   fermionEquations=Qi.zero(2*pairs,scalars);List<RationalComplex[][]> hs=new ArrayList<>();for(Session120SourceFermionAction.Result a:p.interactions)hs.add(Session120SingularFermionDescent.full(a,1));
   for(int c=0;c<scalars;c++){int row=0;for(int i=0;i<n;i++)for(int j=i+1;j<n;j++){RationalComplex z=hs.get(c)[i][j];fermionEquations[row++][c]=Qi.of(z.real);fermionEquations[row++][c]=Qi.of(z.imaginary);}}
   fermionVisibleRank=Qi.rank(fermionEquations);
   Comparator<List<Integer>> cmp=(a,b)->{for(int j=0;j<a.size();j++){int c=Integer.compare(a.get(j),b.get(j));if(c!=0)return c;}return 0;};TreeSet<List<Integer>> powers=new TreeSet<>(cmp);List<MultivariatePolynomial> derivatives=p.potential.partials();for(MultivariatePolynomial d:derivatives)powers.addAll(d.coefficients().keySet());
   List<List<Integer>> mons=new ArrayList<>();for(List<Integer> key:powers)mons.add(Collections.unmodifiableList(new ArrayList<>(key)));derivativeMonomials=Collections.unmodifiableList(mons);potentialEquations=Qi.zero(mons.size(),scalars);
   for(int row=0;row<mons.size();row++)for(int c=0;c<scalars;c++)potentialEquations[row][c]=Qi.of(derivatives.get(c).coefficients().getOrDefault(mons.get(row),Rational.ZERO));
   equations=Qi.zero(fermionEquations.length+scalars+potentialEquations.length,scalars);Session120SingularFermionDescent.put(equations,0,0,fermionEquations);Session120SingularFermionDescent.put(equations,fermionEquations.length,0,p.kinetic);Session120SingularFermionDescent.put(equations,fermionEquations.length+scalars,0,potentialEquations);
   RationalComplex[][] rr=Qi.copy(equations);List<Integer> piv=Qi.rref(rr);quotientDimension=piv.size();radicalDimension=scalars-quotientDimension;radical=Qi.columns(Qi.kernel(equations),scalars);quotient=Qi.zero(quotientDimension,scalars);for(int i=0;i<quotientDimension;i++)quotient[i]=rr[i].clone();section=Qi.zero(scalars,quotientDimension);for(int j=0;j<quotientDimension;j++)section[piv.get(j)][j]=Qi.ONE;
   List<RationalComplex[][]> coeffs=new ArrayList<>();for(int c=0;c<quotientDimension;c++){RationalComplex[][] h=Qi.zero(n,n);for(int j=0;j<scalars;j++)h=Qi.add(h,Qi.scale(hs.get(j),section[j][c]));coeffs.add(h);}quotientFermions=Collections.unmodifiableList(coeffs);
   if(quotientDimension==0){quotientKinetic=Qi.zero(0,0);quotientPotential=null;}
   else {quotientKinetic=Qi.mul(Qi.transpose(section),Qi.mul(p.kinetic,section));MultivariatePolynomial[] map=new MultivariatePolynomial[scalars];for(int j=0;j<scalars;j++){map[j]=MultivariatePolynomial.constant(quotientDimension,Rational.ZERO);for(int c=0;c<quotientDimension;c++)map[j]=map[j].add(MultivariatePolynomial.variable(quotientDimension,c).scale(section[j][c].real));}quotientPotential=p.potential.substitute(new PolynomialMap(map));}
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public RationalComplex[][] fermionEquations(){return Qi.copy(fermionEquations);}public RationalComplex[][] potentialEquations(){return Qi.copy(potentialEquations);}public RationalComplex[][] equations(){return Qi.copy(equations);}
  public List<List<Integer>> derivativeMonomials(){return derivativeMonomials;}
  public RationalComplex[][] radical(){return Qi.copy(radical);}public RationalComplex[][] quotient(){return Qi.copy(quotient);}public RationalComplex[][] section(){return Qi.copy(section);}public RationalComplex[][] quotientKinetic(){return Qi.copy(quotientKinetic);}
  public List<RationalComplex[][]> quotientFermions(){List<RationalComplex[][]> copy=new ArrayList<>();for(RationalComplex[][] h:quotientFermions)copy.add(Qi.copy(h));return Collections.unmodifiableList(copy);}
  /** Existing polynomial type has no zero-variable object. The point quotient
   * is represented honestly by Optional.empty plus constantPotential(). */
  public Optional<MultivariatePolynomial> quotientPotential(){return Optional.ofNullable(quotientPotential);}
  public Rational constantPotential(){return parents.potential.constantPart();}
  public boolean invisible(Rational[] direction){need(direction!=null&&direction.length==scalars,"one real coordinate per source scalar");RationalComplex[] x=Qi.zeros(scalars);for(int j=0;j<scalars;j++){need(direction[j]!=null,"exact real scalar direction");x[j]=Qi.of(direction[j]);}return Qi.isZero(Qi.apply(equations,x));}
  public Rational[] project(Rational[] fields){need(fields!=null&&fields.length==scalars,"actual original scalar coordinates");RationalComplex[] f=Qi.zeros(scalars);for(int j=0;j<scalars;j++){need(fields[j]!=null,"real scalar coordinate");f[j]=Qi.of(fields[j]);}if(quotientDimension==0)return new Rational[0];RationalComplex[] y=Qi.apply(quotient,f);Rational[] out=new Rational[y.length];for(int j=0;j<y.length;j++)out[j]=y[j].real;return out;}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual SAME full-source finite scalar action request");return new Result(p);}
}
