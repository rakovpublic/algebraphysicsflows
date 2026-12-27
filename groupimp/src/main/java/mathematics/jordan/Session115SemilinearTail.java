package mathematics.jordan;
import java.util.*;
import java.math.BigInteger;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session115PairScalarExtension.Kind;
/** Coupled ACTUAL source/pair/Frame and scalar-field arrows. Not an invented
 * physical source category or a fullP7 descent theorem. No new arithmetic engine.
 * Proof: docs/audit/session115/COUPLED_TRANSPORT_PROOFS.md. */
public final class Session115SemilinearTail {
 private Session115SemilinearTail(){}
 public static final class Request implements java.io.Serializable {
  public final Session115PairScalarExtension.Suite source,target;
  public final Session114ExactField.Embedding embedding;public final boolean fixedTail;
  public Request(Session115PairScalarExtension.Suite s,Session115PairScalarExtension.Suite t,Session114ExactField.Embedding e){
   need(s!=null&&t!=null&&s.tail.valid()&&t.tail.valid()&&(s.tail==t.tail||t.tail.parents.previous==s.tail),"ACTUAL preceding or identical equipped-tail identity, not equal matrices");fixedTail=s.tail==t.tail;
   need(fixedTail||t.tail.parents.pairArrow.source==s.tail.targetPair&&t.tail.parents.pairArrow.target==t.tail.targetPair,"actual pair endpoints of this tail arrow");
   need(e!=null&&e.valid()&&e.parents.context==t.tail.targetPair&&e.parents.source==s.field&&e.parents.target==t.field,"same ACTUAL coupled field parents and target-pair context");source=s;target=t;embedding=e;
  }
  public boolean valid(){return source.tail.valid()&&target.tail.valid()&&embedding.valid()&&(fixedTail?source.tail==target.tail:target.tail.parents.previous==source.tail);}
 }
 public static final class Arrow implements java.io.Serializable {
  public final Request parents;
  public final String scope="ACTUAL_EQUIPPED_PAIR_HISTORY_X_BOUNDED_S94_FIELD_ARROWS; not physical U/families/gauging/Weyl/mirror selection or allP7 descent";
  private final RationalComplex[][][] maps;
  private Arrow(Request q){parents=q;Session115PairTransport.Arrow a=q.target.tail.parents.pairArrow;maps=new RationalComplex[Kind.values().length][][];
   RationalComplex[][] W=Session112SourceFlag.compactCoordinateMap();
   for(Kind k:Kind.values()){
    RationalComplex[][] map;
    if(q.fixedTail)map=Qi.identity(q.source.module(k).dimension);else switch(k){
     case ADAPTED_EVEN:map=a.adaptedSpin();break;
     case NATIVE_EVEN:map=a.spin();break;
     case CONJUGATE_ADAPTED:map=Qi.conj(a.adaptedSpin());break;
     case EQUIPPED:map=a.parents.sourceArrow.incomingPhysical();break;
     case CLIFFORD_SPINOR:map=a.parents.sourceArrow.incomingCliffordSpin();break;
     case CLIFFORD_VECTOR:map=Session107FluctuationMap.realMatrix(a.vector());break;
     case CREATOR:map=a.creatorCoordinates();break;
     case WITT_VECTOR:map=Qi.mul(W,Qi.mul(Session107FluctuationMap.realMatrix(a.vector()),Session107Effective.inverse(W)));break;
     default:map=a.sectors().get(k.ordinal()-Kind.SECTOR0.ordinal());
    }
    Session107TensorLaws.shape(map,q.target.module(k).dimension,q.source.module(k).dimension);maps[k.ordinal()]=Qi.copy(map);
   }
   need(Qi.equal(Session111SourceReduction.spinBlock(maps[Kind.CLIFFORD_SPINOR.ordinal()]),maps[Kind.NATIVE_EVEN.ordinal()]),"actual canonical32 rotor and even16 comparison, not equipped32 identification");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] map(Kind k){need(k!=null,"named actual module");return Qi.copy(maps[k.ordinal()]);}
  public Session115PairScalarExtension.Vector apply(Session115PairScalarExtension.Vector v){need(v!=null&&v.parent.owner==parents.source,"same ACTUAL source suite/module identity");return parents.target.changeBaseAndApply(parents.source,parents.embedding,v,maps[v.parent.kind.ordinal()]);}
 }
 public static Arrow construct(Request q){need(q!=null&&q.valid(),"actual coupled semilinear-tail request");return new Arrow(q);}
 public static final class PathRequest implements java.io.Serializable {
  public final List<Arrow> arrows;public final Session114ExactField.Embedding embedding;public final Session115PairScalarExtension.Suite source,target;
  private static Session115PairScalarExtension.Suite endpoint(List<Arrow> as,boolean last){need(as!=null&&!as.isEmpty(),"nonempty actual coupled path; use explicit identity constructor for the empty path");Arrow a=as.get(last?as.size()-1:0);need(a!=null&&a.valid(),"actual coupled path endpoint");return last?a.parents.target:a.parents.source;}
  private static List<Arrow> join(Path a,Path b){need(a!=null&&b!=null&&a.valid()&&b.valid()&&a.target==b.source,"identical ACTUAL middle path suite");List<Arrow> out=new ArrayList<>(a.parents.arrows);out.addAll(b.parents.arrows);return out;}
  public PathRequest(List<Arrow> as,Session114ExactField.Embedding e){this(as,endpoint(as,false),endpoint(as,true),e);}
  public PathRequest(Session115PairScalarExtension.Suite object,Session114ExactField.Embedding identity){this(Collections.<Arrow>emptyList(),object,object,identity);}
  public PathRequest(Path a,Path b,Session114ExactField.Embedding composite){this(join(a,b),a.source,b.target,composite);}
  private PathRequest(List<Arrow> as,Session115PairScalarExtension.Suite s,Session115PairScalarExtension.Suite t,Session114ExactField.Embedding e){
   need(as!=null&&s!=null&&t!=null&&s.tail.valid()&&t.tail.valid(),"actual coupled path objects");List<Arrow> copy=new ArrayList<>(as);for(Arrow a:copy)need(a!=null&&a.valid(),"actual coupled path arrow");
   if(copy.isEmpty())need(s==t,"identity path on the SAME actual suite");else need(copy.get(0).parents.source==s&&copy.get(copy.size()-1).parents.target==t,"actual ordered path endpoints");
   for(int i=1;i<copy.size();i++)need(copy.get(i-1).parents.target==copy.get(i).parents.source,"identical ACTUAL middle module suite in ordered path");
   need(e!=null&&e.valid()&&e.parents.context==t.tail.targetPair&&e.parents.source==s.field&&e.parents.target==t.field,"actual composite source/target fields and target-pair context");
   for(BigInteger g:s.field.generators()){Session114ExactField.Scalar x=s.field.root(new Rational(g,BigInteger.ONE)),y=x;for(Arrow a:copy)y=a.parents.embedding.apply(y);need(t.field.equal(e.apply(x),y),"ordered composite embedding agrees on every actual field generator");}
   arrows=Collections.unmodifiableList(copy);embedding=e;source=s;target=t;
  }
  public boolean valid(){if(embedding==null||!embedding.valid()||!source.tail.valid()||!target.tail.valid())return false;for(Arrow a:arrows)if(!a.valid())return false;return true;}
 }
 public static final class Path implements java.io.Serializable {
  public final PathRequest parents;public final Session115PairScalarExtension.Suite source,target;
  public final String scope="ORDERED_COMPOSITION_ON_SUPPLIED_ACTUAL_TAIL_AND_FIELD_ARROWS; not allP7 flatness, a gauge connection, or source-native commonB";
  private final RationalComplex[][][] maps;
  private Path(PathRequest q){parents=q;source=q.source;target=q.target;maps=new RationalComplex[Kind.values().length][][];for(Kind k:Kind.values()){RationalComplex[][] b=Qi.identity(source.module(k).dimension);for(Arrow a:q.arrows)b=Qi.mul(a.maps[k.ordinal()],b);maps[k.ordinal()]=Qi.copy(b);}}
  public boolean valid(){return parents.valid();}public RationalComplex[][] map(Kind k){need(k!=null,"actual named path module");return Qi.copy(maps[k.ordinal()]);}
  public Session115PairScalarExtension.Vector apply(Session115PairScalarExtension.Vector v){need(v!=null&&v.parent.owner==source,"same ACTUAL path source module suite");return target.changeBaseAndApply(source,parents.embedding,v,maps[v.parent.kind.ordinal()]);}
 }
 public static Path compose(PathRequest q){need(q!=null&&q.valid(),"actual coupled semilinear path request");return new Path(q);}
}
