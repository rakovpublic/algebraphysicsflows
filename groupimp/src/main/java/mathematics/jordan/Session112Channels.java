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
 /** Arbitrary coefficient input is kept separate from admitted coordinates.
  * Domain III is diagnostic; the actual Admission identity binds all parents. */
 public static final class RawRequest implements java.io.Serializable {
  public final Admission parent;private final List<RationalComplex[][]> blocks;
  public RawRequest(Admission p,List<RationalComplex[][]> s){need(p!=null&&p.valid()&&s!=null&&s.size()==9,"actual diagnostic parent and nine coefficient blocks");for(RationalComplex[][] x:s){Session107TensorLaws.shape(x,16,16);for(RationalComplex[] row:x)for(RationalComplex z:row)need(z!=null&&z.real!=null&&z.imaginary!=null,"exact Gaussian rational scalar; no forged field coefficient");}parent=p;blocks=Session107Operator.copy(s);}
  public boolean valid(){return parent.valid();}public List<RationalComplex[][]> blocks(){return Session107Operator.copy(blocks);}
 }
 /** Sparse nonzero residual, with omitted entries exactly zero. All generator
  * pairs are evaluated; rejection never substitutes a target coordinate. */
 public static final class Residual implements java.io.Serializable {
  public final String law;public final int familyRow,familyColumn,leftGenerator,rightGenerator;
  private final Map<Integer,RationalComplex> entries;
  private Residual(String l,int a,int b,int x,int y,RationalComplex[][] m){law=l;familyRow=a;familyColumn=b;leftGenerator=x;rightGenerator=y;Map<Integer,RationalComplex> e=new TreeMap<>();for(int i=0;i<32;i++)for(int j=0;j<32;j++)if(!Qi.isZero(m[i][j]))e.put(32*i+j,m[i][j]);entries=Collections.unmodifiableMap(e);}
  public Map<Integer,RationalComplex> entries(){return entries;}
 }
 public static final class RawResult implements java.io.Serializable {
  public final RawRequest parents;public final int testedMatrixLaws;public final boolean admitted;
  public final String scope="COMPLETE_DIAGNOSTIC_RESIDUAL_KERNEL_ON_FIXED_EQUIPPED_PARENT; NOT_A_PHYSICAL_FIELD_DOMAIN";
  private final List<RationalComplex[][]> raw;private final List<Residual> residuals;private final RationalVector coordinates;
  private RawResult(RawRequest q){parents=q;raw=q.parent.raw(q.blocks);Session107Operator.Lift p=q.parent.parents.equipped.audit.target.parent.lift();
   Evaluation e=evaluate(raw,p.left(),p.right(),p.realStructure(),p.metric(),p.grading());
   residuals=e.residuals;testedMatrixLaws=e.tests;admitted=residuals.isEmpty();
   // The inherited complete-basis theorem is used AFTER all raw equations.
   need(admitted==q.parent.parents.equipped.audit.target.parent.contains(raw),"complete residual-kernel/admitted-basis equivalence on this fixed lift");
   coordinates=admitted?q.parent.coordinates(q.blocks):null;
  }
  public boolean valid(){return parents.valid();}public List<RationalComplex[][]> raw(){return Session107Operator.copy(raw);}public List<Residual> residuals(){return residuals;}
  public RationalVector coordinates(){return coordinates==null?null:new RationalVector(Session107FluctuationMap.values(coordinates));}
 }
 static void residual(List<Residual> out,String law,int a,int b,int x,int y,RationalComplex[][] m){if(!Qi.isZero(m))out.add(new Residual(law,a,b,x,y,m));}
 /** One equation evaluator shared by frozen inputs and authenticated Frames. */
 private static final class Evaluation {final List<Residual> residuals;final int tests;Evaluation(List<Residual> r,int n){residuals=Collections.unmodifiableList(r);tests=n;}}
 private static Evaluation evaluate(List<RationalComplex[][]> raw,List<RationalComplex[][]> left,List<RationalComplex[][]> right,RationalComplex[][] J,RationalComplex[][] G,RationalComplex[][] gamma){List<Residual> out=new ArrayList<>();int tests=0;
  for(int a=0;a<3;a++)for(int b=0;b<3;b++){RationalComplex[][] d=raw.get(3*a+b);
   residual(out,"J",a,b,-1,-1,Qi.sub(d,Session107Operator.realConjugate(J,d)));tests++;
   residual(out,"STAR",a,b,-1,-1,Qi.sub(d,Session107Operator.hermitianReverse(G,raw.get(3*b+a))));tests++;
   residual(out,"ODD",a,b,-1,-1,Qi.add(Qi.mul(gamma,d),Qi.mul(d,gamma)));tests++;
   for(int x=0;x<left.size();x++){RationalComplex[][] c=Qi.commutator(d,left.get(x));for(int y=0;y<right.size();y++){if(!Qi.isZero(c))residual(out,"FIRST_ORDER",a,b,x,y,Qi.commutator(c,right.get(y)));tests++;}}
  }return new Evaluation(out,tests);
 }
 public static final class TransportRequest implements java.io.Serializable {
  public final RawResult source;public final Session111SourceReduction.Result arrow;public final TransportResult previous;
  public TransportRequest(RawResult s,Session111SourceReduction.Result a){this(s,a,null);}
  public TransportRequest(TransportResult p,Session111SourceReduction.Result a){this(p==null?null:p.parents.source,a,p);}
  private TransportRequest(RawResult s,Session111SourceReduction.Result a,TransportResult p){need(s!=null&&s.valid()&&a!=null&&a.valid(),"actual raw residual and source arrow");need(a.parents.source.audit==s.parents.parent.parents.equipped.audit,"same actual source/lift/family audit");need(p==null?a.parents.previous==null:p.valid()&&p.parents.source==s&&a.parents.previous==p.parents.arrow,"actual preceding residual/Frame arrow; not equal endpoints");source=s;arrow=a;previous=p;}
  public boolean valid(){return source.valid()&&arrow.valid()&&(previous==null||previous.valid());}
 }
 public static final class TransportResult implements java.io.Serializable {
  public final TransportRequest parents;public final boolean admitted;public final int testedMatrixLaws;
  public final String scope="ACTUAL_FRAME_RESIDUAL_COVARIANCE_NOT_FIXED_LIFT_GAUGE_OR_PHYSICAL_DOMAIN";
  private final List<RationalComplex[][]> coefficients,raw;private final List<Residual> residuals;
  private TransportResult(TransportRequest q){parents=q;RationalComplex[][] p=q.arrow.incomingPhysical(),pi=Session107Effective.inverse(p);List<RationalComplex[][]> before=q.previous==null?q.source.raw:q.previous.raw;List<RationalComplex[][]> ds=new ArrayList<>();for(RationalComplex[][] d:before)ds.add(Qi.mul(p,Qi.mul(d,pi)));raw=Session107Operator.copy(ds);
   coefficients=transport(q.source.parents.parent,q.arrow,q.source.parents.blocks());Session107FluctuationMap.Frame f=q.arrow.frame;RationalComplex[][] C=q.source.parents.parent.comparison(),v=Qi.mul(Session107Effective.inverse(f.metric()),Qi.mul(f.realStructure(),Qi.transpose(C)));
   for(int k=0;k<9;k++){RationalComplex[][] amp=Qi.mul(v,Qi.mul(coefficients.get(k),C));need(Qi.equal(raw.get(k),Qi.add(amp,Session107Operator.realConjugate(f.realStructure(),amp))),"actual transported coefficient/operator square");}
   Evaluation e=evaluate(raw,f.left(),f.right(),f.realStructure(),f.metric(),f.grading());residuals=e.residuals;testedMatrixLaws=e.tests;admitted=residuals.isEmpty();
   List<Residual> old=q.previous==null?q.source.residuals:q.previous.residuals;need(old.size()==residuals.size(),"invertible arrow preserves every nonzero residual slot");for(int k=0;k<old.size();k++){Residual a=old.get(k),b=residuals.get(k);need(a.law.equals(b.law)&&a.familyRow==b.familyRow&&a.familyColumn==b.familyColumn&&a.leftGenerator==b.leftGenerator&&a.rightGenerator==b.rightGenerator,"actual residual slot parents");need(Qi.equal(matrix(b),Qi.mul(p,Qi.mul(matrix(a),pi))),"complete residual conjugation including rejection");}need(admitted==q.source.admitted,"kernel and rejection preserved without fixed-sector masks");
  }
  public boolean valid(){return parents.valid();}public List<RationalComplex[][]> raw(){return Session107Operator.copy(raw);}public List<RationalComplex[][]> coefficients(){return Session107Operator.copy(coefficients);}public List<Residual> residuals(){return residuals;}public RationalVector sourceCoordinates(){return parents.source.coordinates();}
 }
 static RationalComplex[][] matrix(Residual r){RationalComplex[][] m=Qi.zero(32,32);for(Map.Entry<Integer,RationalComplex> x:r.entries.entrySet())m[x.getKey()/32][x.getKey()%32]=x.getValue();return m;}
 public static TransportResult transportResiduals(TransportRequest q){need(q!=null&&q.valid(),"actual residual transport request");return new TransportResult(q);}
 /** Domain II is an EXPLICITLY SUPPLIED number of real-vector summands.
  * No source copy-count or physical field-domain selection is asserted. */
 public static final class SumRequest implements java.io.Serializable {
  public final Admission parent;public final Domain domain=Domain.DECLARED_SUM;public final List<Session111SourceInteraction.Result> terms;
  public SumRequest(Admission a,List<Session111SourceInteraction.Result> ts){need(a!=null&&a.valid()&&ts!=null,"actual diagnostic comparison and declared vector sum");for(Session111SourceInteraction.Result t:ts)need(t!=null&&t.valid()&&t.audit==a.parents.equipped.audit,"same actual source/lift/family for every declared term");parent=a;terms=Collections.unmodifiableList(new ArrayList<>(ts));}
  public boolean valid(){return parent.valid();}
 }
 public static final class SumResult implements java.io.Serializable {
  public final SumRequest parents;public final int declaredCopies,factorRank;public final boolean admitted;public final RawResult diagnostic;
  public final String scope="SUPPLIED_REAL_VECTOR_SUM_RANK_DETERMINANTAL_INTERSECTION_NOT_PHYSICAL_COPY_SELECTION";
  private final RationalMatrix factor;private final List<RationalComplex[][]> coefficients;
  private SumResult(SumRequest q){parents=q;declaredCopies=q.terms.size();RationalMatrix t=new RationalMatrix(Session106Geometry.zeros(10,12));List<RationalComplex[][]> ss=new ArrayList<>(),sum=new ArrayList<>();for(int i=0;i<9;i++){ss.add(Qi.zero(16,16));sum.add(Qi.zero(32,32));}
   for(Session111SourceInteraction.Result r:q.terms){ElementaryIntersection e=elementary(r);t=t.add(e.factor);RationalComplex[][] s=Session111SourceInteraction.linear(q.parent.parents.tensors.blocks().subList(0,10),r.parents.vector()),y=r.parents.family();for(int i=0;i<3;i++)for(int j=0;j<3;j++){int k=3*i+j;ss.set(k,Qi.add(ss.get(k),Qi.scale(s,y[i][j])));sum.set(k,Qi.add(sum.get(k),r.rawDirac().get(k)));}}
   factor=t;factorRank=t.rank();need(factorRank<=declaredCopies,"actual sum-of-rank-one factor bound, zeros allowed");coefficients=Session107Operator.copy(ss);diagnostic=residuals(new RawRequest(q.parent,ss));admitted=diagnostic.admitted;need(Session109Selection.equal(sum,diagnostic.raw()),"whole operator is the sum before any admission or scalar projection");
  }
  public boolean valid(){return parents.valid();}public RationalMatrix factor(){return factor;}public List<RationalComplex[][]> coefficients(){return Session107Operator.copy(coefficients);}
 }
 public static SumResult declaredSum(SumRequest q){need(q!=null&&q.valid(),"actual supplied declared-sum request");return new SumResult(q);}
 public static RawResult residuals(RawRequest q){need(q!=null&&q.valid(),"actual arbitrary-input diagnostic residual request");return new RawResult(q);}
 /** Exact nonlinear Domain-I intersection on the inherited SUPPLIED channel.
  * This does not select this channel or its number of copies as physical. */
 public static final class ElementaryIntersection implements java.io.Serializable {
  public final Session111SourceInteraction.Result parent;public final boolean coefficientZero,vectorAdmitted,operatorAdmitted;public final int realFactorRank;
  public final String scope="SUPPLIED_ELEMENTARY_REAL10_TIMES_SYMMETRIC_FAMILY_COEFFICIENT; NOT_UNIVERSAL_PHYSICAL_EXCLUSIVITY";
  private final RationalMatrix factor;
  private ElementaryIntersection(Session111SourceInteraction.Result r){parent=r;RationalComplex[][] y=r.parents.family();coefficientZero=Qi.isZero(y);vectorAdmitted=r.sourceAdmitted;operatorAdmitted=r.fullDomainAdmitted;
   // First-order residuals of A and J-bar(A) occupy opposite Gamma blocks.
   // A nonzero complex family entry therefore cannot hide vector rejection.
   Session107Operator.Lift p=r.audit.target.parent.lift();RationalComplex[][] gamma=p.grading(),plus=Qi.scale(Qi.add(Qi.identity(32),gamma),Rational.of(1,2)),minus=Qi.sub(Qi.identity(32),plus),amp=Session111SourceInteraction.linear(r.audit.rawAmplitudes(),r.parents.vector());
   need(Qi.equal(amp,Qi.mul(plus,Qi.mul(amp,minus))),"actual oriented chiral amplitude support; nonzero complex coefficient cannot cancel opposite grade");
   List<RationalComplex[][]> even=new ArrayList<>(p.left());even.addAll(p.right());for(RationalComplex[][] a:even)need(Qi.isZero(Qi.commutator(gamma,a)),"actual even left/right actions separate first-order chiral residuals");
   Rational[][] a=Session106Geometry.zeros(10,12);int k=0;for(int i=0;i<3;i++)for(int j=i;j<3;j++){for(int v=0;v<10;v++){a[v][2*k]=r.parents.vector().get(v).multiply(y[i][j].real);a[v][2*k+1]=r.parents.vector().get(v).multiply(y[i][j].imaginary);}k++;}factor=new RationalMatrix(a);realFactorRank=factor.rank();need(realFactorRank<=1,"real elementary decomposability; not configuration-rank equals field-copy count");
   need(operatorAdmitted==(vectorAdmitted||coefficientZero),"exact supplied-channel nonlinear admission including zero-family stratum");
  }
  public boolean valid(){return parent.valid();}public RationalMatrix factor(){return factor;}
 }
 public static ElementaryIntersection elementary(Session111SourceInteraction.Result r){need(r!=null&&r.valid(),"actual supplied vector-channel result");return new ElementaryIntersection(r);}
 public static Admission admit(AdmissionRequest q){need(q!=null&&q.valid(),"actual diagnostic channel admission");return new Admission(q);}
 /** Actual congruence on complete tensor coefficients. Parent coherence is
  * inherited from the accepted whole-lift arrow, not from old-sector masks. */
 public static List<RationalComplex[][]> transport(Admission a,Session111SourceReduction.Result arrow,List<RationalComplex[][]> s){need(a!=null&&a.valid()&&arrow!=null&&arrow.valid()&&arrow.parents.source.audit==a.parents.equipped.audit,"same actual equipped source/whole-lift transport parent");RationalComplex[][] ti=Session107Effective.inverse(arrow.spin());List<RationalComplex[][]> out=new ArrayList<>();for(RationalComplex[][] x:s)out.add(Qi.mul(Qi.transpose(ti),Qi.mul(x,ti)));return Session107Operator.copy(out);}
}
