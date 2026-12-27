package mathematics.jordan;
import mathematics.numbers.*;
import mathematics.linear.*;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exterior-indexed odd Clifford blocks in the existing32/16 Fock carriers.
 * This is a COMPLETE DIAGNOSTIC complex envelope, not an adopted field model. */
public final class Session112Channels {
 private Session112Channels(){}
 public enum Domain { ELEMENTARY_REAL_VECTOR, DECLARED_SUM, DIAGNOSTIC_COMPLEX_ENVELOPE }
 static RationalComplex inner(RationalComplex[][] a,RationalComplex[][] b){RationalComplex z=Qi.ZERO;for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)if(!Qi.isZero(a[i][j])&&!Qi.isZero(b[i][j]))z=z.add(a[i][j].conjugate().multiply(b[i][j]));return z;}
 public static final class Tensor implements java.io.Serializable {
  public final Session110JordanBridge.Result parent;public final int vectors,threeForms,fiveForms;
  public final String scope="Complex chiral bilinear coefficient reconstruction in declared ordered compact10 volume; no physical channel adoption, no real126 assumption";
  private final List<RationalComplex[][]> blocks;private final int[] masks,degrees;private final RationalComplex[] hodgeRatios;private final RationalComplex volumeEigenvalue;
  private Tensor(Session110JordanBridge.Result p){parent=p;List<RationalComplex[][]> gs=Session111SourceReduction.clifford();RationalComplex[][] pairing=p.parent.tensor.pairing();List<RationalComplex[][]> bs=new ArrayList<>();List<Integer> ms=new ArrayList<>(),ds=new ArrayList<>();List<RationalComplex> hr=new ArrayList<>();int nv=0,nt=0,nf=0;
   // Distinct orthonormal indices: ordered product equals the fully antisymmetrized product /k! convention.
   for(int degree:new int[]{1,3,5})for(int m=1;m<1024;m++)if(Integer.bitCount(m)==degree&&(degree!=5||m<(1023^m))){RationalComplex[][] b=block(m,gs,pairing);int sign=degree==3?-1:1;need(Qi.equal(Qi.transpose(b),Qi.scale(b,Qi.of(sign,0))),"actual bilinear transpose parity");need(inner(b,b).equals(Qi.of(16,0)),"actual coefficient normalization16");for(RationalComplex[][] a:bs)need(Qi.isZero(inner(a,b)),"complete channel orthogonality/independence");bs.add(b);ms.add(m);ds.add(degree);if(degree==1)nv++;if(degree==3)nt++;if(degree==5){nf++;RationalComplex[][] dual=block(1023^m,gs,pairing);RationalComplex ratio=inner(b,dual).divide(Qi.of(16,0));need(Qi.equal(dual,Qi.scale(b,ratio)),"complete middle-form complementary-index duality");hr.add(ratio);}}
   blocks=Session107Operator.copy(bs);masks=ms.stream().mapToInt(Integer::intValue).toArray();degrees=ds.stream().mapToInt(Integer::intValue).toArray();vectors=nv;threeForms=nt;fiveForms=nf;hodgeRatios=hr.toArray(new RationalComplex[0]);need(bs.size()==16*16,"complete complex16x16 reconstruction, not requested target multiplicities");RationalComplex[][] omega=Qi.identity(32);for(RationalComplex[][] g:gs)omega=Qi.mul(omega,g);RationalComplex[][] chiral=Session111SourceReduction.spinBlock(omega);volumeEigenvalue=chiral[0][0];need(Qi.equal(chiral,Qi.scale(Qi.identity(16),volumeEigenvalue))&&volumeEigenvalue.multiply(volumeEigenvalue).equals(Qi.ONE.negate()),"ordered compact10 volume and chirality convention");
   // Match all existing REAL vector semantics; no complex10 substitution.
   for(int r=0;r<10;r++)need(Qi.equal(blocks.get(r),Session111SourceInteraction.spinTensor(p,r)),"unchanged existing native real-vector channel");
  }
  public boolean valid(){return parent.valid();}public List<RationalComplex[][]> blocks(){return Session107Operator.copy(blocks);}public int[] masks(){return masks.clone();}public int[] degrees(){return degrees.clone();}public RationalComplex[] hodgeRatios(){return hodgeRatios.clone();}public RationalComplex volumeEigenvalue(){return volumeEigenvalue;}
  public RationalComplex[] coefficients(RationalComplex[][] s){Session107TensorLaws.shape(s,16,16);RationalComplex[] c=Qi.zeros(blocks.size());for(int k=0;k<c.length;k++)c[k]=inner(blocks.get(k),s).divide(Qi.of(16,0));return c;}
  public RationalComplex[][] reconstruct(RationalComplex[] c){need(c!=null&&c.length==blocks.size(),"all actual chiral channel coefficients");RationalComplex[][] s=Qi.zero(16,16);for(int k=0;k<c.length;k++)if(!Qi.isZero(c[k]))s=Qi.add(s,Qi.scale(blocks.get(k),c[k]));return s;}
 }
 static RationalComplex[][] block(int mask,List<RationalComplex[][]> gs,RationalComplex[][] pairing){RationalComplex[][] full=Qi.identity(32);for(int k=0;k<10;k++)if((mask&(1<<k))!=0)full=Qi.mul(full,gs.get(k));RationalComplex[][] odd=Qi.zero(16,16);for(int a=0;a<16;a++)for(int b=0;b<16;b++)odd[a][b]=full[Session84Base.ODD[a]][Session84Base.EVEN[b]];return Qi.mul(pairing,odd);}
 private static final Map<Session110JordanBridge.Result,Tensor> TENSORS=new IdentityHashMap<>();
 public static synchronized Tensor tensor(Session110JordanBridge.Result p){need(p!=null&&p.valid(),"actual native pairing/Clifford parent");return TENSORS.computeIfAbsent(p,Tensor::new);}
 public static final class AdmissionRequest implements java.io.Serializable {
  public final Session111SourceInteraction.Result equipped;public final Tensor tensors;public final Domain domain;
  public AdmissionRequest(Session111SourceInteraction.Result e,Tensor t,Domain d){need(e!=null&&e.valid()&&t!=null&&t.valid()&&d==Domain.DIAGNOSTIC_COMPLEX_ENVELOPE,"complete diagnostic envelope only; elementary real-vector semantics remain S111");need(e.parents.source==t.parent,"actual matching tensor/source parents");equipped=e;tensors=t;domain=d;}
  public boolean valid(){return equipped.valid()&&tensors.valid();}
 }
 public static final class Admission implements java.io.Serializable {
  public final AdmissionRequest parents;public final int dimension,diagonalDimension,pairedOffDiagonalDimension,weakDimension,complementDimension,neutralDimension;
  public final int additionalChannelWitness;public final String physicalScope="Diagnostic complex coefficient envelope on supplied complete family carrier; no physical channel/family adoption. Preimages may mix channels and are not elementary source-real factorization.";
  private final RationalComplex[][] C,R,V,L,J,G;private final List<Map<Integer,RationalComplex>> coefficientBasis;private final List<Integer> supports;
  private Admission(AdmissionRequest q){parents=q;Session111SourceInteraction.Audit a=q.equipped.audit;Session107Operator.Lift p=a.target.parent.lift();C=a.fockMap();R=Qi.mul(Qi.adjoint(C),Session107Effective.inverse(Qi.mul(C,Qi.adjoint(C))));J=p.realStructure();G=p.metric();V=Qi.mul(Session107Effective.inverse(G),Qi.mul(J,Qi.transpose(C)));L=Qi.mul(Qi.transpose(R),Qi.mul(Session107Effective.inverse(J),G));
   need(Qi.equal(Qi.mul(C,R),Qi.identity(16))&&Qi.equal(Qi.mul(L,V),Qi.identity(16)),"actual full chiral inverse, not dimension equality");need(Qi.isZero(Qi.mul(Qi.conj(C),Qi.mul(J,R))),"inverse kills opposite-J contribution");
   List<Map<Integer,RationalComplex>> coeff=new ArrayList<>();List<Integer> sp=new ArrayList<>();int diag=0,off=0,weak=0,comp=0,neutral=0,witness=-1;List<Map<Integer,RationalComplex>> target=q.equipped.audit.target.parent.columns();
   for(int k=0;k<target.size();k++){
    List<RationalComplex[][]> d=Session108FamilyFluctuations.unpack(target.get(k));List<RationalComplex[][]> s=new ArrayList<>();int support=0;for(int t=0;t<9;t++){RationalComplex[][] b=Qi.isZero(d.get(t))?Qi.zero(16,16):Qi.mul(L,Qi.mul(d.get(t),R));s.add(b);if(!Qi.isZero(b))support|=1<<t;}
    for(int i=0;i<3;i++)for(int j=0;j<3;j++)need(Qi.equal(s.get(3*i+j),Qi.transpose(s.get(3*j+i))),"family transpose parity derived from entire J/star-compatible operator");
    List<RationalComplex[][]> recovered=raw(s);need(Session109Selection.equal(d,recovered),"COMPLETE admitted-domain preimage and raw-operator reconstruction");
    Map<Integer,RationalComplex> packed=packCoefficients(s);coeff.add(Collections.unmodifiableMap(packed));sp.add(support);
    if((support&~((1<<0)|(1<<4)|(1<<8)))==0){if((support&1)!=0)diag++;}else if((support&~((1<<1)|(1<<3)))==0)off++;
    boolean cw=false,cc=false,cn=false;for(int key:target.get(k).keySet()){Session109Selection.Sector sec=Session109Selection.sector(key);cw|=sec==Session109Selection.Sector.WEAK;cc|=sec==Session109Selection.Sector.COMPLEMENT;cn|=sec==Session109Selection.Sector.NEUTRAL;}if(cw)weak++;if(cc)comp++;if(cn)neutral++;
    if(cc&&witness<0){boolean higher=false;for(RationalComplex[][] b:s){RationalComplex[] co=q.tensors.coefficients(b);for(int t=q.tensors.vectors;t<co.length;t++)higher|=!Qi.isZero(co[t]);}if(higher)witness=k;}
   }
   coefficientBasis=Collections.unmodifiableList(coeff);supports=Collections.unmodifiableList(sp);dimension=coeff.size();diagonalDimension=diag;pairedOffDiagonalDimension=off;weakDimension=weak;complementDimension=comp;neutralDimension=neutral;additionalChannelWitness=witness;
  }
  public boolean valid(){return parents.valid();}public RationalComplex[][] comparison(){return Qi.copy(C);}public RationalComplex[][] rightInverse(){return Qi.copy(R);}public RationalComplex[][] amplitudeLeft(){return Qi.copy(V);}public RationalComplex[][] coefficientLeftInverse(){return Qi.copy(L);}public List<Map<Integer,RationalComplex>> coefficientBasis(){return coefficientBasis;}public List<Integer> supports(){return supports;}
  /** Complete raw operator BEFORE first-order membership; no support projection. */
  public List<RationalComplex[][]> raw(List<RationalComplex[][]> s){need(s!=null&&s.size()==9,"nine factored chiral coefficient blocks, no dense96 carrier");List<RationalComplex[][]> out=new ArrayList<>();for(RationalComplex[][] x:s){Session107TensorLaws.shape(x,16,16);RationalComplex[][] A=Qi.mul(V,Qi.mul(x,C));out.add(Qi.add(A,Session107Operator.realConjugate(J,A)));}return out;}
  public List<RationalComplex[][]> coefficients(RationalVector coordinates){need(coordinates!=null&&coordinates.dimension()==dimension,"actual complete admitted coefficients");Map<Integer,RationalComplex> sum=new TreeMap<>();for(int k=0;k<dimension;k++)if(coordinates.get(k).signum()!=0)for(Map.Entry<Integer,RationalComplex> e:coefficientBasis.get(k).entrySet())Session108FamilyFluctuations.add(sum,e.getKey(),e.getValue().multiply(Qi.of(coordinates.get(k))));return unpackCoefficients(sum);}
  public Session109Selection.Result scalar(RationalVector c){return Session109Selection.extract(new Session109Selection.Request(parents.equipped.audit.target,c));}
  public RationalVector coordinates(List<RationalComplex[][]> s){return Session111SourceInteraction.coordinates(parents.equipped.audit.target.parent,raw(s));}
 }
 static Map<Integer,RationalComplex> packCoefficients(List<RationalComplex[][]> s){Map<Integer,RationalComplex> out=new TreeMap<>();for(int t=0;t<9;t++)for(int i=0;i<16;i++)for(int j=0;j<16;j++)if(!Qi.isZero(s.get(t)[i][j]))out.put((16*i+j)*9+t,s.get(t)[i][j]);return out;}
 static List<RationalComplex[][]> unpackCoefficients(Map<Integer,RationalComplex> s){List<RationalComplex[][]> out=new ArrayList<>();for(int t=0;t<9;t++)out.add(Qi.zero(16,16));for(Map.Entry<Integer,RationalComplex> e:s.entrySet()){int site=e.getKey()/9;out.get(e.getKey()%9)[site/16][site%16]=e.getValue();}return out;}
 public static Admission admit(AdmissionRequest q){need(q!=null&&q.valid(),"actual diagnostic channel admission");return new Admission(q);}
 /** Actual congruence on complete tensor coefficients. Parent coherence is
  * inherited from the accepted whole-lift arrow, not from old-sector masks. */
 public static List<RationalComplex[][]> transport(Admission a,Session111SourceReduction.Result arrow,List<RationalComplex[][]> s){need(a!=null&&a.valid()&&arrow!=null&&arrow.valid()&&arrow.parents.source.audit==a.parents.equipped.audit,"same actual equipped source/whole-lift transport parent");RationalComplex[][] ti=Session107Effective.inverse(arrow.spin());List<RationalComplex[][]> out=new ArrayList<>();for(RationalComplex[][] x:s)out.add(Qi.mul(Qi.transpose(ti),Qi.mul(x,ti)));return Session107Operator.copy(out);}
}
