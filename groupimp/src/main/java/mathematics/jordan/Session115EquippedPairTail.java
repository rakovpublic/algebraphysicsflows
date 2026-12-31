package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** SAME-object equipped pair/polarization/operator transport. Uses the existing
 * actual Frame, never a new lift. No physical family, channel or Weyl selector.
 * Proof: docs/audit/session115/CONTINUATION_PROOFS.md, TAIL115C. */
public final class Session115EquippedPairTail {
 private Session115EquippedPairTail(){}
 static RationalComplex[] complex(RationalVector v){RationalComplex[] out=Qi.zeros(v.dimension());for(int i=0;i<out.length;i++)out[i]=Qi.of(v.get(i));return out;}
 public static final class Request implements java.io.Serializable {
  public final Session114SourcePairStandardModel.Certificate root;
  public final Session114VectorSumGeometry.Result vectorGeometry;
  public final Session115PairTransport.Arrow pairArrow;
  public final Result previous;
  public Request(Session114SourcePairStandardModel.Certificate c,Session114VectorSumGeometry.Result g,Session115PairTransport.Arrow a){this(c,g,a,null);}
  public Request(Result p,Session115PairTransport.Arrow a){this(p==null?null:p.parents.root,p==null?null:p.parents.vectorGeometry,a,p);}
  private Request(Session114SourcePairStandardModel.Certificate c,Session114VectorSumGeometry.Result g,Session115PairTransport.Arrow a,Result p){
   need(c!=null&&c.valid()&&c.pureVectorAndComplexStructureMatched&&c.transfersSingleDoublet(),"actual matched rooted SP1 equipped tail");
   need(g!=null&&g.valid()&&g.parent.parents.equipped==c.interaction,"same ACTUAL vector-geometry/equipped interaction parent");
   need(a!=null&&a.valid()&&a.parents.sourceArrow.parents.source==c.interaction,"same actual supplied source interaction/Frame history");
   need(p==null?a.source==c.core&&a.parents.sourceArrow.parents.previous==null:p.valid()&&p.parents.root==c&&p.parents.vectorGeometry==g&&p.targetPair==a.source&&p.parents.pairArrow.parents.sourceArrow==a.parents.sourceArrow.parents.previous,"actual preceding equipped tail, pair and source arrow identities");
   root=c;vectorGeometry=g;pairArrow=a;previous=p;
  }
  public boolean valid(){return root.valid()&&vectorGeometry.valid()&&pairArrow.valid()&&(previous==null||previous.valid());}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final Session114SourcePairStandardModel.PairCore targetPair;
  public final Session107FluctuationMap.Frame frame;
  public final String scope="SAME_OBJECT_EQUIPPED_PAIR_POLARIZATION_AND_VECTOR_OPERATOR_TRANSPORT; not source-selected physical Weyl/families/channel/copy/exclusivity or fullP7";
  private final RationalComplex[][] projection,inclusion,partnerInclusion,partnerProjection,hMap,coefficientMap;
  private final List<RationalComplex[][]> amplitudes,polarizations;
  private final RationalMatrix admittedBasis,sourceQuotient;
  private Result(Request q){
   parents=q;targetPair=q.pairArrow.target;Session111SourceReduction.Result arrow=q.pairArrow.parents.sourceArrow;frame=arrow.frame;
   Session111SourceInteraction.Audit audit=q.root.interaction.audit;
   RationalComplex[][] C=audit.fockMap(),Ci=Qi.mul(Qi.adjoint(C),Session107Effective.inverse(Qi.mul(C,Qi.adjoint(C))));
   projection=Qi.mul(targetPair.inverse(),C);inclusion=Qi.mul(Ci,targetPair.fock());
   RationalComplex[][] J=frame.realStructure(),G=frame.metric(),Gamma=frame.grading();
   partnerInclusion=Qi.mul(J,Qi.conj(inclusion));partnerProjection=Qi.mul(Qi.conj(projection),Session107Effective.inverse(J));
   need(Qi.equal(Qi.mul(projection,inclusion),Qi.identity(16)),"actual pair/chiral bookkeeping inclusion and projection");
   need(Qi.equal(Qi.mul(partnerProjection,partnerInclusion),Qi.identity(16))&&Qi.isZero(Qi.mul(projection,partnerInclusion))&&Qi.isZero(Qi.mul(partnerProjection,inclusion)),"actual distinct J-partner bookkeeping sectors");
   need(Qi.equal(Qi.add(Qi.mul(inclusion,projection),Qi.mul(partnerInclusion,partnerProjection)),Qi.identity(32)),"complete equipped32 reconstruction, not deletion of physical mirrors");
   need(Qi.equal(Qi.mul(Gamma,inclusion),Qi.scale(inclusion,Qi.of(-1,0)))&&Qi.equal(Qi.mul(Gamma,partnerInclusion),partnerInclusion),"actual INTERNAL grading, not Lorentzian chirality");
   need(Qi.equal(Qi.mul(J,Qi.conj(partnerInclusion)),inclusion),"existing real-structure square on actual partner inclusion");
   RationalComplex[][] P=arrow.incomingPhysical(),Pi=Session107Effective.inverse(P),A=q.pairArrow.adaptedSpin();
   RationalComplex[][] oldM=q.previous==null?Qi.mul(q.root.core.inverse(),C):q.previous.projection;
   RationalComplex[][] oldR=q.previous==null?Qi.mul(Ci,q.root.core.fock()):q.previous.inclusion;
   RationalComplex[][] oldPartner=q.previous==null?Qi.mul(q.root.interaction.audit.target.parent.lift().realStructure(),Qi.conj(oldR)):q.previous.partnerInclusion;
   need(Qi.equal(Qi.mul(projection,P),Qi.mul(A,oldM))&&Qi.equal(Qi.mul(P,oldR),Qi.mul(inclusion,A)),"actual pair/full equipped fermion square");
   need(Qi.equal(Qi.mul(P,oldPartner),Qi.mul(partnerInclusion,Qi.conj(A))),"actual antilinear J-partner transport square");
   admittedBasis=arrow.vector().multiply(q.vectorGeometry.planeBasis());
   sourceQuotient=q.vectorGeometry.quotient().multiply(arrow.vector().transpose());
   need(admittedBasis.columnProjector().equals(targetPair.plane())&&sourceQuotient.multiply(admittedBasis).isZero(),"SAME pair/source-admitted plane after actual transport");
   hMap=Qi.mul(audit.hMap(),Session107FluctuationMap.realMatrix(q.vectorGeometry.planeBasis().pseudoinverse().multiply(arrow.vector().transpose())));
   coefficientMap=audit.coefficientMap();
   RationalComplex[][] Gi=Session107Effective.inverse(G),prefix=Qi.mul(Gi,Qi.mul(J,Qi.transpose(C)));
   List<RationalComplex[][]> amps=new ArrayList<>(),betas=new ArrayList<>();
   for(int r=0;r<10;r++){
    RationalComplex[][] beta=Session111SourceInteraction.spinTensor(q.root.interaction.parents.source,r);
    RationalComplex[][] adapted=Qi.mul(Qi.transpose(targetPair.fock()),Qi.mul(beta,targetPair.fock()));
    need(Qi.equal(Qi.mul(Qi.transpose(projection),Qi.mul(adapted,projection)),Qi.mul(Qi.transpose(C),Qi.mul(beta,C))),"actual polarization/pair/full-parent square");
    betas.add(adapted);amps.add(Qi.mul(prefix,Qi.mul(beta,C)));
   }
   amplitudes=Session107Operator.copy(amps);polarizations=Session107Operator.copy(betas);
   List<RationalComplex[][]> oldAmps=q.previous==null?audit.rawAmplitudes():q.previous.amplitudes;
   RationalMatrix V=arrow.incomingVector();
   for(int r=0;r<10;r++)need(Qi.equal(Session111SourceInteraction.linear(amplitudes,V.column(r)),Qi.mul(P,Qi.mul(oldAmps.get(r),Pi))),"all ten actual bilinear/operator columns at the PRECEDING Frame");
  }
  public boolean valid(){return parents.valid()&&frame.valid()&&targetPair.valid();}
  public RationalComplex[][] projection(){return Qi.copy(projection);}public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}
  public RationalComplex[][] partnerInclusion(){return Qi.copy(partnerInclusion);}public RationalComplex[][] partnerProjection(){return Qi.copy(partnerProjection);}
  /** Linear embedding of algebraic dual columns into the actual equipped J partner.
   * Uses the induced metric; the unweighted partner inclusion acts on conjugate
   * primal coordinates instead. No S112/S94 or physical-source identification. */
  public RationalComplex[][] equippedCovectorInclusion(){
   RationalComplex[][] h=Qi.mul(Qi.adjoint(inclusion),Qi.mul(frame.metric(),inclusion));
   return Qi.mul(partnerInclusion,Session107Effective.inverse(Qi.transpose(h)));
  }
  public WeakActions weakActions(){return new WeakActions(this);}
  public RationalMatrix admittedBasis(){return admittedBasis;}public RationalMatrix sourceQuotient(){return sourceQuotient;}
  public RationalComplex[][] hMap(){return Qi.copy(hMap);}public RationalComplex[][] coefficientMap(){return Qi.copy(coefficientMap);}
  public List<RationalComplex[][]> amplitudes(){return Session107Operator.copy(amplitudes);}public List<RationalComplex[][]> polarizations(){return Session107Operator.copy(polarizations);}
  public boolean admitsVector(RationalVector x){need(x!=null&&x.dimension()==10,"actual real ten-vector domain");return Session111SourceInteraction.zero(sourceQuotient.multiply(x));}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual matched equipped pair-tail request");return new Result(q);}
 /** Weak quaternion labels on an existing Frame. The right operators are an
  * opposite action; negate their infinitesimal generators for the ordinary
  * Lie convention. Neither slot is a selection of a native gauged factor. */
 public static final class WeakActions implements java.io.Serializable {
  public final Result parent;
  private final List<RationalComplex[][]> left,opposite,jFixed;
  private final RationalComplex[][] leftSupport,rightSupport;
  private WeakActions(Result p){
   parent=p;
   Session107Operator.Lift lift=p.parents.root.interaction.audit.target.parent.lift();
   var weak=lift.exterior().parents.weak.action;
   Session94Field field=Session94Field.fromRadicands(weak.radicands());
   var initial=lift.left();var ls=p.frame.left();var rs=p.frame.right();
   RationalComplex[][] j=p.frame.realStructure();
   int id=label(initial,Session107Operator.representation(1,Qi.identity(weak.dimension)));
   leftSupport=ls.get(id);rightSupport=rs.get(id);
   need(Qi.equal(Qi.mul(leftSupport,leftSupport),leftSupport)&&Qi.equal(Qi.mul(rightSupport,rightSupport),rightSupport)
        &&Qi.isZero(Qi.mul(leftSupport,rightSupport))&&Qi.isZero(Qi.mul(rightSupport,leftSupport))
        &&Qi.equal(Session107Operator.realConjugate(j,leftSupport),rightSupport),"distinct actual weak supports exchanged by equipped J");
   List<RationalComplex[][]> l=new ArrayList<>(),r=new ArrayList<>(),g=new ArrayList<>();
   for(RationalComplex[][][] x:weak.matrices()){
    int k=label(initial,Session107Operator.representation(1,Session107Operator.gaussian(field,x)));
    var a=ls.get(k);var b=rs.get(k);var mate=Session107Operator.realConjugate(j,a);
    need(Qi.equal(mate,Qi.scale(b,Qi.of(-1,0)))&&Qi.equal(Qi.mul(leftSupport,a),a)&&Qi.equal(Qi.mul(a,leftSupport),a)
         &&Qi.equal(Qi.mul(rightSupport,b),b)&&Qi.equal(Qi.mul(b,rightSupport),b),"actual opposite weak Lie sign and support");
    l.add(a);r.add(b);g.add(Qi.add(a,mate));
   }
   left=Session107Operator.copy(l);opposite=Session107Operator.copy(r);jFixed=Session107Operator.copy(g);
  }
  private static int label(List<RationalComplex[][]> actions,RationalComplex[][] value){
   int result=-1;
   for(int k=0;k<actions.size();k++)if(Qi.equal(actions.get(k),value)){need(result<0,"unique represented weak label");result=k;}
   need(result>=0,"actual weak label on the root lift");return result;
  }
  public List<RationalComplex[][]> left(){return Session107Operator.copy(left);}
  public List<RationalComplex[][]> opposite(){return Session107Operator.copy(opposite);}
  public List<RationalComplex[][]> jFixed(){return Session107Operator.copy(jFixed);}
  public RationalComplex[][] leftSupport(){return Qi.copy(leftSupport);}
  public RationalComplex[][] rightSupport(){return Qi.copy(rightSupport);}
 }
 public static final class PointRequest implements java.io.Serializable {
  public final Result parent;private final RationalVector vector;private final RationalComplex[][] family;
  public PointRequest(Result p,RationalVector x,RationalComplex[][] y){need(p!=null&&p.valid()&&x!=null&&x.dimension()==10,"actual transported tail and real ten-vector");Session107TensorLaws.shape(y,3,3);need(Qi.equal(y,Qi.transpose(y)),"same supplied symmetric family coefficient channel");parent=p;vector=new RationalVector(Session107FluctuationMap.values(x));family=Qi.copy(y);}
  public boolean valid(){return parent.valid();}public RationalVector vector(){return vector;}public RationalComplex[][] family(){return Qi.copy(family);}
 }
 public static final class Point implements java.io.Serializable {
  public final PointRequest parents;public final boolean sourceAdmitted,fullDomainAdmitted,activeDoublet;
  private final List<RationalComplex[][]> raw;private final RationalComplex[][] scalarCoordinates;
  private Point(PointRequest q){
   parents=q;Result t=q.parent;RationalComplex[][] amp=Session111SourceInteraction.linear(t.amplitudes,q.vector),real=Session107Operator.realConjugate(t.frame.realStructure(),amp);
   List<RationalComplex[][]> ds=new ArrayList<>();for(int a=0;a<3;a++)for(int b=0;b<3;b++)ds.add(Qi.add(Qi.scale(amp,q.family[a][b]),Qi.scale(real,q.family[a][b].conjugate())));raw=Session107Operator.copy(ds);
   sourceAdmitted=t.admitsVector(q.vector);boolean zero=Qi.isZero(q.family);fullDomainAdmitted=sourceAdmitted||zero;activeDoublet=sourceAdmitted&&!zero&&!Session111SourceInteraction.zero(q.vector);
   if(sourceAdmitted){RationalComplex[] h=Qi.apply(t.hMap,complex(q.vector));RationalComplex[] y=Qi.apply(t.coefficientMap,complex(Session111SourceInteraction.familyCoordinates(q.family)));scalarCoordinates=Qi.mul(Qi.columns(Collections.singletonList(h),2),new RationalComplex[][]{y});}
   else scalarCoordinates=null;
  }
  public boolean valid(){return parents.valid();}public List<RationalComplex[][]> raw(){return Session107Operator.copy(raw);}
  /** Coordinates in the transported old scalar basis, NOT a fixed-block projection. */
  public RationalComplex[][] scalarCoordinates(){return scalarCoordinates==null?null:Qi.copy(scalarCoordinates);}
 }
 public static Point point(PointRequest q){need(q!=null&&q.valid(),"actual transported vector-channel point");return new Point(q);}
}
