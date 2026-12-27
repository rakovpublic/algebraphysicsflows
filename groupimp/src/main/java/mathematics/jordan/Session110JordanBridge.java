package mathematics.jordan;
import mathematics.numbers.*;import java.util.*;import static mathematics.jordan.Session107TensorLaws.need;
/** Actual native bi-Cayley pair to the existing Fock Clifford model. Distinct pair grades;
 * trace-dual opposite carrier, not kappa silently treated as a bilinear identification. */
public final class Session110JordanBridge {
 private Session110JordanBridge(){}
 public static final class Result implements java.io.Serializable {
  public final Session110Polarization.Result parent;public final JordanPairStructure pair;public final ExceptionalLieCertificates.Inner inner;
  private final RationalComplex[][] even,odd,trace,creators,annihilators;private final List<RationalComplex[][]> M,N;
  private Result(Session110Polarization.Result p){parent=p;pair=ExceptionalJordanPairs.biCayleyPair();inner=ExceptionalLieCertificates.inner(pair);need(inner.dimension()==46,"actual native inner pair carrier46, no type census");
   RationalComplex[] vacuum=ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1,1),mathematics.numbers.Bioctonion.ZERO);
   RationalComplex[][] L=Qi.columns(Session81Annihilator.L(vacuum),10),F=Qi.scale(Session81Annihilator.cliff().g,Qi.of(2,0));need(L[0].length==5,"actual native pure vacuum annihilator");
   RationalComplex[][] A=Qi.mul(Qi.transpose(L),F),R=Qi.mul(Qi.adjoint(A),Session72Selection.inverse(Qi.mul(A,Qi.adjoint(A))));
   R=Qi.sub(R,Qi.scale(Qi.mul(L,Qi.mul(Qi.transpose(R),Qi.mul(F,R))),Qi.of(Rational.of(1,2))));
   need(Qi.equal(Qi.mul(Qi.transpose(L),Qi.mul(F,R)),Qi.identity(5))&&Qi.isZero(Qi.mul(Qi.transpose(R),Qi.mul(F,R))),"actual native isotropic Witt dual frame, normalization from CAR");annihilators=L;creators=R;
   M=new ArrayList<>();N=new ArrayList<>();for(int j=0;j<5;j++){M.add(Session81Annihilator.M(Qi.column(R,j)));N.add(Session81Annihilator.N(Qi.column(R,j)));}
   List<RationalComplex[]> ev=new ArrayList<>(),od=new ArrayList<>();for(int mask=0;mask<32;mask++){RationalComplex[] v=vacuum.clone();boolean plus=true;for(int i=4;i>=0;i--)if((mask&(1<<i))!=0){v=Qi.apply(plus?M.get(i):N.get(i),v);plus=!plus;}if(plus)ev.add(v);else od.add(v);}
   even=Qi.columns(ev,16);RationalComplex[][] rawOdd=Qi.columns(od,16);need(Qi.rank(even)==16&&Qi.rank(rawOdd)==16,"actual full native Clifford/Fock isomorphisms, not equal dimensions");
   for(int a=0;a<10;a++){RationalComplex[] v=Qi.column(a<5?R:L,a%5);RationalComplex[][] cm=Session81Annihilator.M(v),cn=Session81Annihilator.N(v);long[][] op=Session86Gauge.cop(a);RationalComplex[][] fo=Qi.zero(16,16),fe=Qi.zero(16,16);for(int i=0;i<16;i++)for(int j=0;j<16;j++){fo[i][j]=Qi.of(op[Session84Base.ODD[i]][Session84Base.EVEN[j]],0);fe[i][j]=Qi.of(op[Session84Base.EVEN[i]][Session84Base.ODD[j]],0);}need(Qi.equal(Qi.mul(cm,even),Qi.mul(rawOdd,fo))&&Qi.equal(Qi.mul(cn,rawOdd),Qi.mul(even,fe)),"every actual native Clifford generator intertwines both chiral carriers");}
   trace=Qi.zero(16,16);for(int i=0;i<16;i++)for(int j=0;j<16;j++)trace[i][j]=Qi.trace(pair.dOperator(1,Qi.unit(16,i),Qi.unit(16,j)));need(Qi.rank(trace)==16,"actual pair trace bilinear opposite-grade duality");
   // plus pair coordinates -> Fock odd; even maps Fock even -> pair MINUS.
   odd=Qi.mul(Session72Selection.inverse(p.tensor.pairing()),Qi.mul(Qi.transpose(even),Qi.transpose(trace)));
   need(Qi.rank(odd)==16,"trace duality fixes opposite chirality without copying plus/minus tensors");
   for(Rational[] b:inner.basis){RationalComplex[][] a=Qi.fromRational(pair.minusBlock(b)),c=Qi.fromRational(pair.plusBlock(b));need(Qi.isZero(Qi.add(Qi.mul(Qi.transpose(c),trace),Qi.mul(trace,a))),"actual trace pairing invariance for every native inner generator");}
  }
  public boolean valid(){return parent.valid()&&pair==ExceptionalJordanPairs.biCayleyPair();}
  public RationalComplex[][] fockToMinus(){return Qi.copy(even);}public RationalComplex[][] plusToOdd(){return Qi.copy(odd);}public RationalComplex[][] tracePairing(){return Qi.copy(trace);}public RationalComplex[][] creationFrame(){return Qi.copy(creators);}public RationalComplex[][] annihilationFrame(){return Qi.copy(annihilators);}
 }
 public static Result construct(Session110Polarization.Result p){need(p!=null&&p.valid(),"actual native polarization parent");return new Result(p);}
}
