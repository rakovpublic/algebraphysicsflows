package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual SP1 comparison over existing preceding Frame/Spin arrows.
 * Not a new Frame, physical gauging law, source selector or full-P7 functor.
 * Universal proof: docs/audit/session115/PROOFS.md, PAIR115. */
public final class Session115PairTransport {
 private Session115PairTransport(){}
 public static final class Request implements java.io.Serializable {
  public final Session114SourcePairStandardModel.PairCore previous;
  public final Session111SourceReduction.Result sourceArrow;
  public Request(Session114SourcePairStandardModel.PairCore p,Session111SourceReduction.Result a){
   need(p!=null&&p.valid()&&a!=null&&a.valid(),"actual pair and existing source Frame/Spin arrow");
   need(p.parents.source==a.parents.source.parents.source,"same native Clifford bridge identity");
   new Session112SourceFlag.ArrowRequest(p.parents.flag,a); // exact preceding flag/Frame contracts
   previous=p;sourceArrow=a;
  }
  public boolean valid(){return previous.valid()&&sourceArrow.valid()&&previous.parents.flag.sourceArrow==sourceArrow.parents.previous;}
 }
 public static final class Arrow implements java.io.Serializable {
  public final Request parents;
  public final Session114SourcePairStandardModel.PairCore source,target;
  public final String scope="ACTUAL_PAIR_TRANSPORT_OVER_SUPPLIED_PRECEDING_FRAME_SPIN_ARROWS; not physical-family, gauging, equipped-tail transport or fullP7";
  private final RationalComplex[][] spin,inverseSpin,creatorCoordinates,adaptedSpin,nativeSpin;
  private final RationalMatrix vector;
  private final List<RationalComplex[][]> sectors,inverseSectors;
  private Arrow(Request q){
   parents=q;source=q.previous;
   Session112SourceFlag.Flag f=Session112SourceFlag.transport(new Session112SourceFlag.ArrowRequest(source.parents.flag,q.sourceArrow));
   target=Session114SourcePairStandardModel.pair(new Session114SourcePairStandardModel.PairInput(source,f));
   spin=q.sourceArrow.incomingSpin();inverseSpin=Session107Effective.inverse(spin);vector=q.sourceArrow.incomingVector();
   RationalComplex[][] R=Session112SourceFlag.compactCoordinateMap();
   RationalComplex[][] witt=Qi.mul(R,Qi.mul(Session107FluctuationMap.realMatrix(vector),Session107Effective.inverse(R)));
   List<RationalComplex[]> columns=new ArrayList<>();
   for(int j=0;j<5;j++)columns.add(Qi.solve(target.creatorFrame(),Qi.apply(witt,Qi.column(source.creatorFrame(),j))));
   creatorCoordinates=Qi.columns(columns,5);
   need(Qi.rank(creatorCoordinates)==5,"actual invertible creator comparison");
   RationalComplex[][] hs=Qi.mul(Qi.adjoint(source.creatorFrame()),source.creatorFrame()),ht=Qi.mul(Qi.adjoint(target.creatorFrame()),target.creatorFrame());
   need(Qi.equal(Qi.mul(Qi.adjoint(creatorCoordinates),Qi.mul(ht,creatorCoordinates)),hs),"actual transported Hermitian creator metrics");
   for(int i=0;i<5;i++)for(int j=0;j<5;j++)if((i<2)!=(j<2))need(Qi.isZero(creatorCoordinates[i][j]),"actual transported E/N splitting, not a desired sector table");
   need(Qi.equal(Qi.apply(spin,Session88Clifford.even(source.parents.flag.first())),Session88Clifford.even(f.first())),"exact transported pure VECTOR, not merely its ray");
   adaptedSpin=Qi.mul(target.inverse(),Qi.mul(spin,source.fock()));
   need(Qi.equal(adaptedSpin,Session114SourcePairStandardModel.evenExterior(creatorCoordinates)),"actual Clifford/exterior naturality square");
   need(target.plane().equals(vector.multiply(source.plane()).multiply(vector.transpose())),"actual pair-plane transport");
   need(target.complexStructure().equals(vector.multiply(source.complexStructure()).multiply(vector.transpose())),"actual pair complex-structure transport");
   need(Qi.equal(Qi.mul(target.centralSpin(),spin),Qi.mul(spin,source.centralSpin())),"primitive central action intertwines");
   RationalComplex[][] bridge=source.parents.source.fockToMinus();
   nativeSpin=Qi.mul(bridge,Qi.mul(spin,Session107Effective.inverse(bridge)));
   need(Qi.equal(Qi.mul(nativeSpin,source.nativeFock()),Qi.mul(target.nativeFock(),adaptedSpin)),"actual native bridge/Fock square");
   List<RationalComplex[][]> ss=new ArrayList<>(),ii=new ArrayList<>();
   for(int k=0;k<source.branches.size();k++){
    Session114SourcePairStandardModel.Branch a=source.branches.get(k),b=target.branches.get(k);
    RationalComplex[][] s=Qi.mul(b.projection(),Qi.mul(spin,a.inclusion())),t=Qi.mul(a.projection(),Qi.mul(inverseSpin,b.inclusion()));
    need(Qi.equal(Qi.mul(b.inclusion(),s),Qi.mul(spin,a.inclusion())),"actual complete exterior-sector square");
    need(Qi.equal(Qi.mul(t,s),Qi.identity(a.dimension))&&Qi.equal(Qi.mul(s,t),Qi.identity(b.dimension)),"actual two-sided sector inverse");
    ss.add(s);ii.add(t);
   }
   sectors=Session107Operator.copy(ss);inverseSectors=Session107Operator.copy(ii);
  }
  public boolean valid(){return parents.valid()&&source.valid()&&target.valid();}
  public RationalComplex[][] spin(){return Qi.copy(spin);}public RationalComplex[][] inverseSpin(){return Qi.copy(inverseSpin);}
  public RationalMatrix vector(){return vector;}
  public RationalComplex[][] creatorCoordinates(){return Qi.copy(creatorCoordinates);}
  public RationalComplex[][] adaptedSpin(){return Qi.copy(adaptedSpin);}public RationalComplex[][] nativeSpin(){return Qi.copy(nativeSpin);}
  public List<RationalComplex[][]> sectors(){return Session107Operator.copy(sectors);}
  public List<RationalComplex[][]> inverseSectors(){return Session107Operator.copy(inverseSectors);}
  /** Forward transport of covectors on the actual even sectors, constructed via
   * complementary exterior powers and the inverse determinant-line character.
   * This is not the equipped J partner or a source-native right action. */
  public List<RationalComplex[][]> covectorSectors(){return covectors(creatorCoordinates,source.branches,sectors);}
  /** Conjugates an actual factor action, without declaring it physically gauged. */
  public RationalComplex[][] transportAction(RationalComplex[][] a,RationalComplex[][] b){
   Session107TensorLaws.shape(a,2,2);Session107TensorLaws.shape(b,3,3);
   RationalComplex[][] u=Qi.zero(2,2),v=Qi.zero(3,3);
   for(int i=0;i<2;i++)for(int j=0;j<2;j++)u[i][j]=creatorCoordinates[i][j];
   for(int i=0;i<3;i++)for(int j=0;j<3;j++)v[i][j]=creatorCoordinates[2+i][2+j];
   RationalComplex[][] action=target.exteriorAction(Qi.mul(u,Qi.mul(a,Session107Effective.inverse(u))),Qi.mul(v,Qi.mul(b,Session107Effective.inverse(v))));
   need(Qi.equal(Qi.mul(action,spin),Qi.mul(spin,source.exteriorAction(a,b))),"actual pair group-action intertwining");return action;
  }
 }
 public static Arrow construct(Request q){need(q!=null&&q.valid(),"actual parent-bound pair transport request");return new Arrow(q);}
 private static List<RationalComplex[][]> covectors(RationalComplex[][] u,List<Session114SourcePairStandardModel.Branch> branches,List<RationalComplex[][]> forward){
  List<RationalComplex[][]> dual=new ArrayList<>();
  for(int k=0;k<branches.size();k++){
   Session114SourcePairStandardModel.Branch b=branches.get(k);
   dual.add(complementaryCovector(u,b.eDegree,b.nDegree,forward.get(k)));
  }
  return Collections.unmodifiableList(dual);
 }
 /** In E-before-N mask coordinates, H pairs a monomial with its wedge complement.
  * If M is the even-sector arrow and C the complementary odd-sector arrow,
  * then M^t H C = det(u) H; det(u)^-1 H C H^t is the forward dual. */
 static RationalComplex[][] complementaryCovector(RationalComplex[][] u,int e,int n,RationalComplex[][] forward){
  Session107TensorLaws.shape(u,5,5);
  need(e>=0&&e<=2&&n>=0&&n<=3&&((e+n)&1)==0,"actual even exterior bidegree");
  for(int i=0;i<5;i++)for(int j=0;j<5;j++)if((i<2)!=(j<2))need(Qi.isZero(u[i][j]),"E/N splitting for complementary covectors");
  RationalComplex det=Session88Clifford.det(u);
  need(!Qi.isZero(det),"invertible creator arrow for determinant-line dualization");
  List<Integer> left=new ArrayList<>(),right=Session112SourceAlgebra.masks(5,5-e-n),positions=new ArrayList<>();
  for(int mask:Session84Base.EVEN)if(Integer.bitCount(mask&3)==e&&Integer.bitCount(mask>>2)==n)left.add(mask);
  for(int j=0;j<right.size();j++)if(Integer.bitCount(right.get(j)&3)==2-e&&Integer.bitCount(right.get(j)>>2)==3-n)positions.add(j);
  int dim=left.size();Session107TensorLaws.shape(forward,dim,dim);
  need(positions.size()==dim,"perfect complementary exterior pairing");
  RationalComplex[][] wedge=Qi.zero(dim,dim),odd=Qi.zero(dim,dim),full=Session112SourceAlgebra.exterior(u,5-e-n);
  for(int i=0;i<dim;i++)for(int j=0;j<dim;j++){
   int a=left.get(i),b=right.get(positions.get(j));
   if((a&b)==0){int inversions=0;for(int bit=0;bit<5;bit++)if((a&(1<<bit))!=0)inversions+=Integer.bitCount(b&((1<<bit)-1));wedge[i][j]=Qi.of((inversions&1)==0?1:-1,0);}
   odd[i][j]=full[positions.get(i)][positions.get(j)];
  }
  RationalComplex[][] wt=Qi.transpose(wedge);
  need(Qi.equal(Qi.mul(wedge,wt),Qi.identity(dim)),"nondegenerate signed complement identification");
  RationalComplex[][] dual=Qi.scale(Qi.mul(wedge,Qi.mul(odd,wt)),Qi.ONE.divide(det));
  need(Qi.equal(Qi.mul(Qi.transpose(forward),dual),Qi.identity(dim)),"actual sector/determinant-line covector evaluation square");
  return dual;
 }
 public static final class CompositionRequest implements java.io.Serializable {
  public final Arrow first,second;
  public CompositionRequest(Arrow a,Arrow b){need(a!=null&&a.valid()&&b!=null&&b.valid()&&a.target==b.source,"identical actual middle pair, not coordinate equality");first=a;second=b;}
  public boolean valid(){return first.valid()&&second.valid()&&first.target==second.source;}
 }
 /** A comparison of the actual composed maps, not a new source-history arrow. */
 public static final class Composition implements java.io.Serializable {
  public final CompositionRequest parents;
  private final RationalComplex[][] spin,creatorCoordinates,adaptedSpin;
  private final RationalMatrix vector;
  private final List<RationalComplex[][]> sectors;
  private Composition(CompositionRequest q){
   parents=q;Arrow a=q.first,b=q.second;
   spin=Qi.mul(b.spin,a.spin);vector=b.vector.multiply(a.vector);
   creatorCoordinates=Qi.mul(b.creatorCoordinates,a.creatorCoordinates);adaptedSpin=Qi.mul(b.adaptedSpin,a.adaptedSpin);
   need(Qi.equal(adaptedSpin,Session114SourcePairStandardModel.evenExterior(creatorCoordinates)),"composed exterior functor square");
   need(Qi.equal(Qi.mul(b.target.fock(),adaptedSpin),Qi.mul(spin,a.source.fock())),"actual composite endpoint square");
   RationalComplex[][] preceding=a.source.parents.flag.sourceArrow==null?Qi.identity(16):a.source.parents.flag.sourceArrow.spin();
   need(Qi.equal(Qi.mul(spin,preceding),q.second.parents.sourceArrow.spin()),"preceding source history composition, no reversed order");
   List<RationalComplex[][]> ss=new ArrayList<>();
   for(int k=0;k<a.sectors.size();k++){
    RationalComplex[][] s=Qi.mul(b.sectors.get(k),a.sectors.get(k));
    need(Qi.equal(s,Qi.mul(b.target.branches.get(k).projection(),Qi.mul(spin,a.source.branches.get(k).inclusion()))),"all complete-sector composition squares");ss.add(s);
   }
   sectors=Session107Operator.copy(ss);
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] spin(){return Qi.copy(spin);}public RationalMatrix vector(){return vector;}
  public RationalComplex[][] creatorCoordinates(){return Qi.copy(creatorCoordinates);}public RationalComplex[][] adaptedSpin(){return Qi.copy(adaptedSpin);}
  public List<RationalComplex[][]> sectors(){return Session107Operator.copy(sectors);}
  public List<RationalComplex[][]> covectorSectors(){
   List<RationalComplex[][]> a=parents.first.covectorSectors(),b=parents.second.covectorSectors(),out=covectors(creatorCoordinates,parents.first.source.branches,sectors);
   for(int k=0;k<out.size();k++)need(Qi.equal(out.get(k),Qi.mul(b.get(k),a.get(k))),"ordered covector composition on the actual middle pair");
   return out;
  }
 }
 public static Composition compose(CompositionRequest q){need(q!=null&&q.valid(),"actual composable pair comparisons");return new Composition(q);}
}
