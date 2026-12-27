package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Concrete scalar extension of ACTUAL fixed pair/tail maps, not a context stamp.
 * Arithmetic delegates exclusively to the existing Session94Field engine.
 * Distinct canonical Clifford32 and equipped32 parents are never identified.
 * Proof: CONTINUATION_PROOFS.md, EXT115C. */
public final class Session115PairScalarExtension {
 private Session115PairScalarExtension(){}
 public enum Kind { ADAPTED_EVEN,NATIVE_EVEN,EQUIPPED,CLIFFORD_SPINOR,CLIFFORD_VECTOR,CREATOR,WITT_VECTOR,CONJUGATE_ADAPTED,SECTOR0,SECTOR1,SECTOR2,SECTOR3,SECTOR4,SECTOR5 }
 public static final class Module implements java.io.Serializable {
  public final Suite owner;public final Kind kind;public final int dimension;
  private Module(Suite s,Kind k,int d){owner=s;kind=k;dimension=d;}
 }
 public static final class Vector implements java.io.Serializable {
  public final Module parent;private final RationalComplex[][] coefficients;
  private Vector(Module p,RationalComplex[][] c){need(c!=null&&c.length==p.dimension,"actual module dimension");parent=p;coefficients=new RationalComplex[c.length][];for(int i=0;i<c.length;i++)coefficients[i]=p.owner.field.scalar(c[i]).coefficients();}
  public List<Session114ExactField.Scalar> coordinates(){List<Session114ExactField.Scalar> out=new ArrayList<>();for(RationalComplex[] c:coefficients)out.add(parent.owner.field.scalar(c));return Collections.unmodifiableList(out);}
 }
 public static final class Suite implements java.io.Serializable {
  public final Session115EquippedPairTail.Result tail;public final Session114ExactField.Field field;
  private final Module[] modules;private final List<RationalComplex[][]> gammas;
  private Suite(Session115EquippedPairTail.Result t,Session114ExactField.Field f){tail=t;field=f;gammas=Session107Operator.copy(Session111SourceReduction.clifford());modules=new Module[Kind.values().length];for(Kind k:Kind.values()){int d;if(k==Kind.CREATOR)d=5;else if(k==Kind.CLIFFORD_VECTOR||k==Kind.WITT_VECTOR)d=10;else if(k==Kind.EQUIPPED||k==Kind.CLIFFORD_SPINOR)d=32;else if(k.ordinal()>=Kind.SECTOR0.ordinal())d=t.targetPair.branches.get(k.ordinal()-Kind.SECTOR0.ordinal()).dimension;else d=16;modules[k.ordinal()]=new Module(this,k,d);}}
  public Module module(Kind k){need(k!=null,"named actual scalar-extended module");return modules[k.ordinal()];}
  public Vector vector(Kind k,List<Session114ExactField.Scalar> entries){Module m=module(k);need(entries!=null&&entries.size()==m.dimension,"actual module vector length");RationalComplex[][] c=new RationalComplex[m.dimension][];for(int i=0;i<c.length;i++){Session114ExactField.Scalar x=entries.get(i);need(x!=null&&x.parent==field,"same ACTUAL scalar field parent");c[i]=x.coefficients();}return new Vector(m,c);}
  private void own(Vector v,Kind k){need(v!=null&&v.parent==module(k),"same ACTUAL typed module parent, not equal dimension/presentation");}
  private RationalComplex[][][] column(Vector v){RationalComplex[][][] out=new RationalComplex[v.coefficients.length][1][];for(int i=0;i<out.length;i++)out[i][0]=v.coefficients[i].clone();return out;}
  private Vector result(Kind k,RationalComplex[][][] x){RationalComplex[][] out=new RationalComplex[x.length][];for(int i=0;i<x.length;i++){need(x[i].length==1,"actual vector output");out[i]=x[i][0];}return new Vector(module(k),out);}
  private Vector apply(RationalComplex[][] map,Vector v,Kind from,Kind to){own(v,from);Session94Field K=field.arithmetic();return result(to,K.mulM(K.lift(map),column(v)));}
  /** Package-only endpoint bridge used by the actual coupled-arrow producer.
   * All arithmetic and fixed-map evaluation still use THIS existing suite. */
  Vector changeBaseAndApply(Suite from,Session114ExactField.Embedding eta,Vector v,RationalComplex[][] actualMap){need(from!=null&&eta!=null&&eta.valid()&&eta.parents.source==from.field&&eta.parents.target==field&&v!=null&&v.parent==from.module(v.parent.kind),"actual coupled source module and field embedding");List<Session114ExactField.Scalar> cs=new ArrayList<>();for(Session114ExactField.Scalar c:v.coordinates())cs.add(eta.apply(c));Kind k=v.parent.kind;return apply(actualMap,vector(k,cs),k,k);}
  public Vector conjugate(Vector v){need(v!=null&&v.parent.owner==this,"same actual suite");Session94Field K=field.arithmetic();RationalComplex[][] out=new RationalComplex[v.coefficients.length][];for(int i=0;i<out.length;i++)out[i]=K.conj(v.coefficients[i]);return new Vector(v.parent,out);}
  public boolean equal(Vector a,Vector b){need(a!=null&&b!=null&&a.parent.owner==this&&a.parent==b.parent,"same ACTUAL module equality domain");Session94Field K=field.arithmetic();for(int i=0;i<a.coefficients.length;i++)if(!K.eq(a.coefficients[i],b.coefficients[i]))return false;return true;}
  /** Fixed real compact-vector form only; not internal KO6 J or Weyl reality. */
  public boolean isRealVector(Vector v){own(v,Kind.CLIFFORD_VECTOR);return equal(v,conjugate(v));}
  public Vector realVectorPart(Vector v){own(v,Kind.CLIFFORD_VECTOR);return scale(field.rational(Qi.of(Rational.of(1,2))),add(v,conjugate(v)));}
  public Vector imaginaryVectorPart(Vector v){own(v,Kind.CLIFFORD_VECTOR);return scale(field.rational(new RationalComplex(Rational.ZERO,Rational.of(-1,2))),add(v,scale(field.rational(Qi.of(-1,0)),conjugate(v))));}
  public Vector add(Vector a,Vector b){need(a!=null&&b!=null&&a.parent.owner==this&&a.parent==b.parent,"same actual module addition domain");Session94Field K=field.arithmetic();RationalComplex[][] out=new RationalComplex[a.coefficients.length][];for(int i=0;i<out.length;i++)out[i]=K.add(a.coefficients[i],b.coefficients[i]);return new Vector(a.parent,out);}
  public Vector scale(Session114ExactField.Scalar c,Vector v){need(c!=null&&c.parent==field&&v!=null&&v.parent.owner==this,"same actual scalar/module action domain");Session94Field K=field.arithmetic();RationalComplex[][] out=new RationalComplex[v.coefficients.length][];for(int i=0;i<out.length;i++)out[i]=K.mul(c.coefficients(),v.coefficients[i]);return new Vector(v.parent,out);}
  public Vector fock(Vector v){return apply(tail.targetPair.fock(),v,Kind.ADAPTED_EVEN,Kind.NATIVE_EVEN);}
  public Vector inverseFock(Vector v){return apply(tail.targetPair.inverse(),v,Kind.NATIVE_EVEN,Kind.ADAPTED_EVEN);}
  public Vector include(Vector v){return apply(tail.inclusion(),v,Kind.ADAPTED_EVEN,Kind.EQUIPPED);}
  public Vector project(Vector v){return apply(tail.projection(),v,Kind.EQUIPPED,Kind.ADAPTED_EVEN);}
  /** Legacy SAME-frame linear coordinate adapters; not natural adapted-module
   * maps under a changing pair. Use the conjugate-typed maps below for arrows. */
  public Vector partner(Vector v){return apply(tail.partnerInclusion(),v,Kind.ADAPTED_EVEN,Kind.EQUIPPED);}
  public Vector partnerProject(Vector v){return apply(tail.partnerProjection(),v,Kind.EQUIPPED,Kind.ADAPTED_EVEN);}
  public Vector toConjugate(Vector v){own(v,Kind.ADAPTED_EVEN);return apply(Qi.identity(16),conjugate(v),Kind.ADAPTED_EVEN,Kind.CONJUGATE_ADAPTED);}
  public Vector fromConjugate(Vector v){own(v,Kind.CONJUGATE_ADAPTED);return apply(Qi.identity(16),conjugate(v),Kind.CONJUGATE_ADAPTED,Kind.ADAPTED_EVEN);}
  public Vector partnerInclude(Vector v){return apply(tail.partnerInclusion(),v,Kind.CONJUGATE_ADAPTED,Kind.EQUIPPED);}
  public Vector partnerRetraction(Vector v){return apply(tail.partnerProjection(),v,Kind.EQUIPPED,Kind.CONJUGATE_ADAPTED);}
  public Vector realStructure(Vector v){own(v,Kind.EQUIPPED);return apply(tail.frame.realStructure(),conjugate(v),Kind.EQUIPPED,Kind.EQUIPPED);}
  public Vector grading(Vector v){return apply(tail.frame.grading(),v,Kind.EQUIPPED,Kind.EQUIPPED);}
  public Vector creator(Vector v){return apply(tail.targetPair.creatorFrame(),v,Kind.CREATOR,Kind.WITT_VECTOR);}
  public Vector compactCoordinates(Vector v){return apply(Session107Effective.inverse(Session112SourceFlag.compactCoordinateMap()),v,Kind.WITT_VECTOR,Kind.CLIFFORD_VECTOR);}
  private Kind sector(int k){need(k>=0&&k<6,"actual complete exterior sector index");return Kind.values()[Kind.SECTOR0.ordinal()+k];}
  public Vector includeSector(int k,Vector v){Kind kind=sector(k);return apply(tail.targetPair.branches.get(k).inclusion(),v,kind,Kind.NATIVE_EVEN);}
  public Vector projectSector(int k,Vector v){Kind kind=sector(k);return apply(tail.targetPair.branches.get(k).projection(),v,Kind.NATIVE_EVEN,kind);}
  /** Complexified compact-coordinate Clifford multiplication on the CANONICAL
   * Fock32 module; never silently applied to the unrelated equipped32 module. */
  public Vector clifford(Vector v,Vector spinor){own(v,Kind.CLIFFORD_VECTOR);own(spinor,Kind.CLIFFORD_SPINOR);Session94Field K=field.arithmetic();RationalComplex[][][] op=K.zeroM(32,32);for(int i=0;i<10;i++)op=K.addM(op,K.scaleM(K.lift(gammas.get(i)),v.coefficients[i]));return result(Kind.CLIFFORD_SPINOR,K.mulM(op,column(spinor)));}
  /** Actual transported symmetric polarization, bilinear in adapted spinors. */
  public Session114ExactField.Scalar polarization(Vector v,Vector a,Vector b){own(v,Kind.CLIFFORD_VECTOR);own(a,Kind.ADAPTED_EVEN);own(b,Kind.ADAPTED_EVEN);Session94Field K=field.arithmetic();RationalComplex[][][] beta=K.zeroM(16,16);List<RationalComplex[][]> bs=tail.polarizations();for(int i=0;i<10;i++)beta=K.addM(beta,K.scaleM(K.lift(bs.get(i)),v.coefficients[i]));RationalComplex[][][] row=new RationalComplex[1][16][];for(int i=0;i<16;i++)row[0][i]=a.coefficients[i];return field.scalar(K.mulM(row,K.mulM(beta,column(b)))[0][0]);}
  public Session114ExactField.Scalar metric(Vector a,Vector b){own(a,Kind.EQUIPPED);own(b,Kind.EQUIPPED);Session94Field K=field.arithmetic();return field.scalar(K.mulM(K.adj(column(a)),K.mulM(K.lift(tail.frame.metric()),column(b)))[0][0]);}
  public Vector amplitude(Vector v,Vector spinor){own(v,Kind.CLIFFORD_VECTOR);own(spinor,Kind.EQUIPPED);Session94Field K=field.arithmetic();RationalComplex[][][] op=K.zeroM(32,32);List<RationalComplex[][]> as=tail.amplitudes();for(int i=0;i<10;i++)op=K.addM(op,K.scaleM(K.lift(as.get(i)),v.coefficients[i]));return result(Kind.EQUIPPED,K.mulM(op,column(spinor)));}
  /** One actual full32 family block, without a scalar-output projection. */
  public Vector realOperator(Vector v,Session114ExactField.Scalar y,Vector spinor){return add(scale(y,amplitude(v,spinor)),realStructure(scale(y,amplitude(v,realStructure(spinor)))));}
 }
 public static final class Request implements java.io.Serializable {
  public final Session115EquippedPairTail.Result tail;public final Session114ExactField.Embedding embedding;
  public final Result previous,composedFirst,composedSecond;private final Suite sourceSuite,targetSuite;
  public Request(Session115EquippedPairTail.Result t,Session114ExactField.Embedding e){this(t,e,null,null,null,null,null);}
  /** Reuse the ACTUAL preceding target modules, rather than equal-looking copies. */
  public Request(Result p,Session114ExactField.Embedding e){this(p==null?null:p.parents.tail,e,p,null,null,p==null?null:p.target,null);}
  /** A composite uses EXACTLY the already supplied source and target suites. */
  public Request(Result a,Result b,Session114ExactField.Embedding composite){this(a==null?null:a.parents.tail,composite,null,a,b,a==null?null:a.source,b==null?null:b.target);}
  private Request(Session115EquippedPairTail.Result t,Session114ExactField.Embedding e,Result p,Result a,Result b,Suite s,Suite d){
   need(t!=null&&t.valid()&&e!=null&&e.valid()&&e.parents.context==t.targetPair,"actual equipped-tail pair and SAME field-embedding context identity");
   need(p==null||p.valid()&&p.parents.tail==t&&p.target==s&&s.field==e.parents.source,"ACTUAL preceding scalar-extension suite and field");
   need(s==null||s.tail==t&&s.field==e.parents.source,"ACTUAL scalar source suite");need(d==null||d.tail==t&&d.field==e.parents.target,"ACTUAL scalar target suite");
   if(a!=null||b!=null){need(a!=null&&b!=null&&a.valid()&&b.valid()&&a.parents.tail==t&&b.parents.tail==t&&a.target==b.source&&s==a.source&&d==b.target,"identical ACTUAL middle scalar-extension suite");for(java.math.BigInteger g:a.source.field.generators()){Session114ExactField.Scalar x=a.source.field.root(new Rational(g,java.math.BigInteger.ONE));need(e.parents.target.equal(e.apply(x),b.parents.embedding.apply(a.parents.embedding.apply(x))),"actual composite embedding agrees on every field generator");}}
   tail=t;embedding=e;previous=p;composedFirst=a;composedSecond=b;sourceSuite=s;targetSuite=d;
  }
  public boolean valid(){return tail.valid()&&embedding.valid()&&(previous==null||previous.valid())&&(composedFirst==null||composedFirst.valid()&&composedSecond.valid());}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final Suite source,target;
  public final String scope="ACTUAL_FIXED_QI_PAIR_TAIL_CLIFFORD_POLARIZATION_J_GRADING_METRIC_MAPS_EXTENDED_TO_BOUNDED_S94_FIELDS; not arbitrary algebraic fields, positivity selection or full source-category descent";
  private Result(Request q){parents=q;source=q.sourceSuite==null?new Suite(q.tail,q.embedding.parents.source):q.sourceSuite;target=q.targetSuite!=null?q.targetSuite:q.embedding.parents.target==source.field?source:new Suite(q.tail,q.embedding.parents.target);}
  public boolean valid(){return parents.valid();}
  /** eta-semilinear transport between ACTUAL module parents, not array relabelling. */
  public Vector transport(Vector v){need(v!=null&&v.parent.owner==source,"actual source scalar-extension suite/module identity");List<Session114ExactField.Scalar> out=new ArrayList<>();for(Session114ExactField.Scalar z:v.coordinates())out.add(parents.embedding.apply(z));return target.vector(v.parent.kind,out);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual pair-map scalar-extension request");return new Result(q);}
}
