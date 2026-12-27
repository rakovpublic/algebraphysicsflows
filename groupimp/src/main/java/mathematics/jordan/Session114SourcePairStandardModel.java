package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** SP1 composition of the accepted pair-only lemma, NOT a stabilizer solver.
 * The pair core has no frozen algebra, interaction, family or external-D5 input.
 * Proof: docs/audit/session114/PROOFS.md sections 1--4. */
public final class Session114SourcePairStandardModel {
 private Session114SourcePairStandardModel(){}
 public static final class PairInput implements java.io.Serializable {
  public final Session110JordanBridge.Result source;
  public final Session112SourceFlag.Flag flag;
  public final PairCore previous;
  public PairInput(Session110JordanBridge.Result s,Session112SourceFlag.Flag f){
   need(s!=null&&s.valid()&&f!=null&&f.valid(),"actual native Clifford bridge and supplied-edge source flag");
   need(f.sourceArrow==null,"rooted source flag; transported pair needs its actual Clifford bridge comparison");source=s;flag=f;previous=null;
  }
  // Package-only: the S115 arrow constructs and verifies the actual comparison.
  PairInput(PairCore p,Session112SourceFlag.Flag f){
   need(p!=null&&p.valid()&&f!=null&&f.valid()&&f.previous==p.parents.flag&&f.sourceArrow!=null,"actual preceding pair and transported flag identity");
   need(f.sourceArrow.parents.previous==p.parents.flag.sourceArrow&&f.sourceArrow.parents.source.parents.source==p.parents.source,"same preceding source arrow and native Clifford bridge");
   source=p.parents.source;flag=f;previous=p;
  }
  public boolean valid(){return source.valid()&&flag.valid()&&(previous==null||previous.valid()&&flag.previous==previous.parents.flag);}
 }
 /** Actual exterior summand, before any SM label. */
 public static final class Branch implements java.io.Serializable {
  public final int eDegree,nDegree,dimension,primitiveCharge;
  private final RationalComplex[][] inclusion,projection;
  private Branch(int a,int b,RationalComplex[][] f,RationalComplex[][] inverse){
   eDegree=a;nDegree=b;List<Integer> positions=new ArrayList<>();
   for(int i=0;i<16;i++){int m=Session84Base.EVEN[i];if(Integer.bitCount(m&3)==a&&Integer.bitCount(m>>2)==b)positions.add(i);}
   dimension=positions.size();primitiveCharge=3*a-2*b;inclusion=Qi.zero(16,dimension);projection=Qi.zero(dimension,16);
   for(int j=0;j<dimension;j++)for(int i=0;i<16;i++){inclusion[i][j]=f[i][positions.get(j)];projection[j][i]=inverse[positions.get(j)][i];}
   need(Qi.equal(Qi.mul(projection,inclusion),Qi.identity(dimension)),"actual exterior inclusion/retraction");
  }
  public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}public RationalComplex[][] projection(){return Qi.copy(projection);}
 }
 public static final class PairCore implements java.io.Serializable {
  public final PairInput parents;
  public final int weakCentralWeight=3,colourCentralWeight=-2,globalKernelOrder=6;
  public final int rayLieDimension=13,framedLieDimension=12;
  public final List<Branch> branches;
  public final int weakDoublets;
  public final long gravitationalTrace,cubicTrace,colourMixedTrace,weakMixedTrace,colourCubicTrace;
  public final String scope="CONDITIONAL_SOURCE_PAIR_GAUGE_AND_ONE_FAMILY_TYPE; vector fixing is a supplied symmetry reading, not a physical selection law";
  private final RationalComplex[][] fock,inverse,nativeFock,creatorFrame,annihilatorFrame,centralSpin;
  private final RationalMatrix plane,complexStructure,centralVector;
  private PairCore(PairInput q){parents=q;Session112SourceFlag.Flag flag=q.flag;
   annihilatorFrame=Session112SourceFlag.join(flag.complement(),flag.intersection());creatorFrame=Session112SourceFlag.sigma(annihilatorFrame);
   RationalComplex[] vacuum=flag.first();List<RationalComplex[]> columns=new ArrayList<>();
   for(int mask:Session84Base.EVEN){RationalComplex[] v=vacuum.clone();for(int j=4;j>=0;j--)if((mask&(1<<j))!=0)v=Qi.apply(Session89Local.gamma32(Qi.column(creatorFrame,j)),v);columns.add(Session88Clifford.even(v));}
   fock=Qi.columns(columns,16);need(Qi.rank(fock)==16,"actual pure-vector/creator Fock isomorphism, not a dimension match");inverse=Session107Effective.inverse(fock);
   nativeFock=Qi.mul(q.source.fockToMinus(),fock);
   RationalComplex[][] R=Session112SourceFlag.compactCoordinateMap(),Ri=Session107Effective.inverse(R);
   complexStructure=Session111SourceReduction.real(Qi.mul(Ri,Qi.mul(flag.complexStructure(),R)));plane=flag.compactBasis().columnProjector();
   need(plane.multiply(complexStructure).equals(complexStructure.multiply(plane)),"actual pure-spinor complex structure preserves the actual source plane");
   need(Qi.equal(Qi.mul(flag.complexStructure(),annihilatorFrame),Qi.scale(annihilatorFrame,Qi.I.negate()))&&Qi.equal(Qi.mul(flag.complexStructure(),creatorFrame),Qi.scale(creatorFrame,Qi.I)),"annihilator -i / creator +i convention bridge");
   centralVector=complexStructure.multiply(plane.scale(Rational.of(3)).subtract(RationalMatrix.identity(10).subtract(plane).scale(Rational.of(2))));
   List<RationalComplex[][]> gammas=Session111SourceReduction.clifford();RationalComplex[][] z=Qi.zero(16,16);
   for(int a=0;a<10;a++)for(int b=a+1;b<10;b++)if(centralVector.get(a,b).signum()!=0)z=Qi.add(z,Qi.scale(Session111SourceReduction.spinBlock(Qi.mul(gammas.get(a),gammas.get(b))),centralVector.get(a,b).divide(Rational.of(2))));centralSpin=z;
   List<Branch> bs=new ArrayList<>();for(int a=0;a<=2;a++)for(int b=0;b<=3;b++)if(((a+b)&1)==0)bs.add(new Branch(a,b,fock,inverse));branches=Collections.unmodifiableList(bs);
   RationalComplex[][] sum=Qi.zero(16,16);int doubles=0;for(Branch b:bs){sum=Qi.add(sum,Qi.mul(b.inclusion,b.projection));need(Qi.equal(Qi.mul(z,b.inclusion),Qi.scale(b.inclusion,Qi.of(0,b.primitiveCharge))),"actual primitive central action on exterior summand");if(b.eDegree==1)doubles+=b.dimension/2;}
   need(Qi.equal(sum,Qi.identity(16)),"complete six-summand exterior reconstruction");weakDoublets=doubles;
   long g=0,c=0,cm=0,wm=0,cc=0;for(Branch b:bs){long d=b.dimension,w=b.primitiveCharge;g+=d*w;c+=d*w*w*w;if(b.nDegree==1||b.nDegree==2){cm+=(d/3)*w;cc+=(d/3)*(b.nDegree==1?1:-1);}if(b.eDegree==1)wm+=(d/2)*w;}
   gravitationalTrace=g;cubicTrace=c;colourMixedTrace=cm;weakMixedTrace=wm;colourCubicTrace=cc;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] fock(){return Qi.copy(fock);}public RationalComplex[][] inverse(){return Qi.copy(inverse);}public RationalComplex[][] nativeFock(){return Qi.copy(nativeFock);}
  public RationalComplex[][] creatorFrame(){return Qi.copy(creatorFrame);}public RationalComplex[][] annihilatorFrame(){return Qi.copy(annihilatorFrame);}
  public RationalMatrix plane(){return plane;}public RationalMatrix complexStructure(){return complexStructure;}public RationalMatrix centralVector(){return centralVector;}public RationalComplex[][] centralSpin(){return Qi.copy(centralSpin);}
  /** Exterior action of an actual adapted GL(E)xGL(N) map; compact gauge maps
   * additionally preserve the induced metric and have product determinant one. */
  public RationalComplex[][] exteriorAction(RationalComplex[][] a,RationalComplex[][] b){Session107TensorLaws.shape(a,2,2);Session107TensorLaws.shape(b,3,3);need(Qi.rank(a)==2&&Qi.rank(b)==3,"invertible actual factor maps");RationalComplex[][] u=Qi.zero(5,5);for(int i=0;i<2;i++)for(int j=0;j<2;j++)u[i][j]=a[i][j];for(int i=0;i<3;i++)for(int j=0;j<3;j++)u[2+i][2+j]=b[i][j];return Qi.mul(fock,Qi.mul(evenExterior(u),inverse));}
 }
 static RationalComplex[][] evenExterior(RationalComplex[][] u){RationalComplex[][] out=Qi.zero(16,16);for(int k=0;k<=4;k+=2){List<Integer> masks=Session112SourceAlgebra.masks(5,k);RationalComplex[][] w=Session112SourceAlgebra.exterior(u,k);for(int i=0;i<masks.size();i++)for(int j=0;j<masks.size();j++)out[index(masks.get(i))][index(masks.get(j))]=w[i][j];}return out;}
 static int index(int mask){for(int i=0;i<16;i++)if(Session84Base.EVEN[i]==mask)return i;throw new IllegalArgumentException("even mask");}
 public static PairCore pair(PairInput q){need(q!=null&&q.valid(),"actual pair-only inputs");return new PairCore(q);}
 public static final class TailInput implements java.io.Serializable {
  public final PairCore core;public final Session112SourceFlag.Comparison comparison;
  public TailInput(PairCore c,Session112SourceFlag.Comparison p){need(c!=null&&c.valid()&&p!=null&&p.valid()&&p.equalPlanes,"actual pair and equal-plane comparison");need(c.parents.flag==p.parents.flag&&c.parents.source==p.parents.equipped.parents.source,"same actual source flag and native polarization bridge");core=c;comparison=p;}
  public boolean valid(){return core.valid()&&comparison.valid();}
 }
 /** Equipped tail is attached only when the actual p/I comparison also holds.
  * Plane equality alone never transfers a vacuum or its complex structure. */
 public static final class Certificate implements java.io.Serializable {
  public final TailInput parents;public final PairCore core;public final Session111SourceInteraction.Result interaction;
  public final boolean pureVectorAndComplexStructureMatched;
  public final Session112SourceAlgebra.LineTensors annihilatorLines;
  public final String pairComparisonObligation;
  private final RationalComplex[][] equippedToPair;
  private Certificate(TailInput q){parents=q;core=q.core;interaction=q.comparison.parents.equipped;
   RationalComplex[] p=Session88Clifford.even(core.parents.flag.first());boolean vacuum=!Qi.isZero(p[0]);for(int i=1;i<16;i++)vacuum&=Qi.isZero(p[i]);
   Rational[][] ii=Session106Geometry.zeros(10,10);for(int j=0;j<5;j++){ii[2*j+1][2*j]=Rational.ONE;ii[2*j][2*j+1]=Rational.of(-1);}
   pureVectorAndComplexStructureMatched=vacuum&&core.complexStructure.equals(new RationalMatrix(ii))&&core.plane.equals(interaction.audit.admittedBasis().columnProjector());
   equippedToPair=Qi.mul(core.inverse,interaction.audit.fockMap());annihilatorLines=Session112SourceAlgebra.lines(core.parents.flag);
   pairComparisonObligation=pureVectorAndComplexStructureMatched?"DISCHARGED: same nonzero pure-vector line, actual I and actual Fock map; vector-fixing READING still supplied":"UNRESOLVED: plane equality available, but actual pure-vector/I comparison fails; interaction retained only at its independent equipped pair";
  }
  public boolean valid(){return parents.valid();}public RationalComplex[][] equippedToPair(){return Qi.copy(equippedToPair);}
  public boolean transfersSingleDoublet(){return pureVectorAndComplexStructureMatched&&interaction.audit.universalSingleDoublet;}
 }
 public static Certificate compose(TailInput q){need(q!=null&&q.valid(),"actual-parent SP1 equipped-tail input");return new Certificate(q);}
}
