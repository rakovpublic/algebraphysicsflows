package mathematics.jordan;
import java.util.*;
import java.math.BigInteger;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;
/** Parent-stamped adapter to the EXISTING Session94 multiquadratic engine.
 * No replacement arithmetic/field engine. Canonical positive roots unless an
 * explicit, checked signed embedding is supplied. Domain bounded to64 Qi coefficients. */
public final class Session114ExactField {
 private Session114ExactField(){}
 public static final class Field implements java.io.Serializable {
  private final transient Session94Field engine;private final List<Rational> radicands;
  public final int dimension;
  public Field(List<Rational> rs){need(rs!=null&&rs.size()<=6,"at most six supplied radicands /64-dimensional coefficient bound");List<Rational> a=new ArrayList<>();for(Rational r:rs){need(r!=null&&r.signum()>0,"strictly positive real radicands");need(r.numerator().bitLength()<=20&&r.denominator().bitLength()<=20,"bounded exact existing radicand-factorization interface");a.add(r);}engine=Session94Field.fromRadicands(a);dimension=engine.n;need(dimension<=64,"exact coefficient dimension bound");radicands=Collections.unmodifiableList(a);}
  private Object readResolve(){return new Field(radicands);}
  // Package-scoped access for actual typed module scalar extension; SAME engine.
  Session94Field arithmetic(){return engine;}
  public List<Rational> radicands(){return radicands;}public List<BigInteger> generators(){return Collections.unmodifiableList(Arrays.asList(engine.p.clone()));}
  public Scalar scalar(RationalComplex[] c){need(c!=null&&c.length==dimension,"exact coefficient vector length for this actual field");for(RationalComplex z:c)need(z!=null&&z.real!=null&&z.imaginary!=null,"well-formed exact Gaussian-rational coefficient");return new Scalar(this,c);}
  public Scalar rational(RationalComplex q){need(q!=null&&q.real!=null&&q.imaginary!=null,"well-formed base coefficient");return scalar(engine.of(q));}
  public Scalar root(Rational r){need(r!=null&&r.signum()>0,"positive radicand in this field");return scalar(engine.sqrt(r));}
  private void own(Scalar a){need(a!=null&&a.parent==this,"same ACTUAL field parent; equal-looking presentations are not identities");}
  public Scalar add(Scalar a,Scalar b){own(a);own(b);return scalar(engine.add(a.c,b.c));}public Scalar multiply(Scalar a,Scalar b){own(a);own(b);return scalar(engine.mul(a.c,b.c));}
  public Scalar inverse(Scalar a){own(a);return scalar(engine.inv(a.c));}public Scalar conjugate(Scalar a){own(a);return scalar(engine.conj(a.c));}
  public boolean equal(Scalar a,Scalar b){own(a);own(b);return engine.eq(a.c,b.c);}
 }
 public static final class Scalar implements java.io.Serializable {
  public final Field parent;private final RationalComplex[] c;
  private Scalar(Field f,RationalComplex[] a){parent=f;c=a.clone();}public RationalComplex[] coefficients(){return c.clone();}
 }
 public static final class Request implements java.io.Serializable {
  public final Session114SourcePairStandardModel.PairCore context;
  public final Field source,target;private final List<Scalar> images;
  public Request(Session114SourcePairStandardModel.PairCore p,Field s,Field t){this(p,s,t,null);}
  public Request(Session114SourcePairStandardModel.PairCore p,Field s,Field t,List<Scalar> suppliedImages){need(p!=null&&p.valid()&&s!=null&&t!=null,"actual pair-core scalar-extension context and source/target field parents");context=p;source=s;target=t;List<Scalar> a=new ArrayList<>();List<BigInteger> gs=s.generators();need(suppliedImages==null||suppliedImages.size()==gs.size(),"one image per actual independent field generator");for(int i=0;i<gs.size();i++){Scalar x=suppliedImages==null?t.root(new Rational(gs.get(i),BigInteger.ONE)):suppliedImages.get(i);t.own(x);need(t.equal(t.multiply(x,x),t.rational(Qi.of(new Rational(gs.get(i),BigInteger.ONE)))) ,"generator image satisfies its exact square relation");need(t.equal(t.conjugate(x),x),"real generator embedding commutes with conjugation");a.add(x);}images=Collections.unmodifiableList(a);}
  public boolean valid(){return context.valid()&&source!=null&&target!=null;}
 }
 public static final class Embedding implements java.io.Serializable {
  public final Request parents;
  public final String scope="EXACT_PARENT_BOUND_MULTIQUADRATIC_FIELD_EMBEDDING_VIA_EXISTING_S94_ENGINE; NOT_A_PHYSICAL_REAL_FORM_SELECTION";
  private final List<Scalar> monomials;
  private Embedding(Request q){parents=q;List<Scalar> ms=new ArrayList<>();for(int mask=0;mask<q.source.dimension;mask++){Scalar x=q.target.rational(Qi.ONE);for(int j=0;j<q.images.size();j++)if((mask&(1<<j))!=0)x=q.target.multiply(x,q.images.get(j));ms.add(x);}monomials=Collections.unmodifiableList(ms);}
  public boolean valid(){return parents.valid();}public List<Scalar> basisImages(){return monomials;}
  public Scalar apply(Scalar x){parents.source.own(x);Field t=parents.target;Scalar y=t.rational(Qi.ZERO);for(int i=0;i<monomials.size();i++)y=t.add(y,t.multiply(t.rational(x.c[i]),monomials.get(i)));return y;}
 }
 public static Embedding construct(Request q){need(q!=null&&q.valid(),"checked exact-field embedding request");return new Embedding(q);}
}
