package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.TannakianCategoryObject.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual-parent composition of the continuation. Completeness of software in
 * its declared finite domains is not native physical/common-origin closure. */
public final class Session107Completion {
 private Session107Completion(){}
 public static final class Request implements java.io.Serializable {
  public final Session107Theorem.Result previous;public final Session107Normalization.Result normalized;public final Session107LawFrames.Result lawFrames;public final Session107OperatorFamily.Result operators;public final Session107GlobalAnomaly.Result anomaly;public final Session107Effective.Split split;public final Session107ScalarOrbit.Result scalar;public final Session107ParabolicTransport.Result parabolic;public final Session107GeometryAdapter.Result geometry;
  public Request(Session107Theorem.Result p,Session107Normalization.Result n,Session107LawFrames.Result f,Session107OperatorFamily.Result o,Session107GlobalAnomaly.Result a,Session107Effective.Split h,Session107ScalarOrbit.Result s,Session107ParabolicTransport.Result t,Session107GeometryAdapter.Result g){need(p!=null&&p.valid()&&n!=null&&f!=null&&o!=null&&a!=null&&h!=null&&s!=null&&t!=null&&g!=null&&n.valid()&&f.valid()&&o.valid()&&a.valid()&&h.valid()&&s.valid()&&t.valid()&&g.valid(),"all actual completed producer parents");need(f.parents.parent==p.parents.laws&&o.parents.parent==p.parents.operator&&a.parent==p.parents.characters&&h.parents.parent==p.parents.laws&&s.parents.laws==p.parents.laws&&t.parents.parent==p.parents.intrinsic,"same actual law/operator/character/parabolic parents");Session106Descent.Result d=p.parents.previous.parents.interactions.parents.descent;need(n.parents.interactions==p.parents.previous.parents.interactions&&d.arrows.contains(g.parents.internal),"same actual normalized and source-associated original diagram");previous=p;normalized=n;lawFrames=f;operators=o;anomaly=a;split=h;scalar=s;parabolic=t;geometry=g;}
  public boolean valid(){return previous.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int version=5;public final boolean conditionalStructuralSM3,spinConnectedQuotientAnomalyFree,nativeCommonOrigin=false,AD150Joint=false;
  public final String premises="S106 conditional revised model retained; supplied tensors/support, bounded algebra/J/Gamma lift and scalar support rule, independent conventional Spin/Weyl, supplied geometric/internal comparisons. General D family may contain additional scalar modules: one Higgs is NOT an unrestricted-D or native theorem. No source-to-E8/parabolic/operator/vacuum selector or author adoption.";
  private Result(Request q){parents=q;conditionalStructuralSM3=q.previous.conditionalStructuralSM3;spinConnectedQuotientAnomalyFree=q.anomaly.quotientAnomalyTrivial;}public boolean valid(){return parents.valid();}
 }
 public static Result compose(Request q){need(q!=null&&q.valid(),"actual v5 request");return new Result(q);}

 /** v6 parents are independently sufficient mathematical objects, not v5,
  * old scalar reduction, fixed tensor laws or an all-heavy effective model. */
 public enum Chirality { CONVENTIONAL_LEFT_WEYL_WITH_CONJUGATE_REALITY }
 public static final class CouplingRequest implements java.io.Serializable {
  public final Session107Operator.Frozen lift;public final Session107Characters.LiftCharacters characters;public final Session107FluctuationMap.Aligned scalar;
  public CouplingRequest(Session107Operator.Frozen l,Session107Characters.LiftCharacters c,Session107FluctuationMap.Aligned h){need(l!=null&&l.valid()&&c!=null&&c.valid()&&h!=null&&h.valid(),"actual independent lift/characters/scalar-proof parents");need(c.parent==l&&h.parents.map.parents.basis.lift==l,"same actual independent scalar and character lift");need(h.nonzeroDoublet,"explicit old aligned input rule and nonvanishing stratum, not unrestricted colour support");lift=l;characters=c;scalar=h;}
  public boolean valid(){return lift.valid()&&characters.valid()&&scalar.valid();}
 }
 public static final class YukawaSpace implements java.io.Serializable {
  public final int first,second,scalarCharge;public final HomResult gaugeTensors;public final Session106Couplings.Coefficients coefficients;public final ActualAction scalar;
  private YukawaSpace(int a,int b,int q,HomResult t,Session106Couplings.Coefficients c,ActualAction h){first=a;second=b;scalarCharge=q;gaugeTensors=t;coefficients=c;scalar=h;}
 }
 public static final class Couplings implements java.io.Serializable {
  public final CouplingRequest parents;public final List<YukawaSpace> spaces;public final Session106Couplings.Coefficients neutralSymmetric;public final int yukawaComplexDimension;public final List<ActualAction> chargedScalars;
  private Couplings(CouplingRequest p,List<YukawaSpace> ss,List<ActualAction> hs,Session106Couplings.Coefficients n){parents=p;spaces=Collections.unmodifiableList(ss);chargedScalars=Collections.unmodifiableList(hs);neutralSymmetric=n;int d=0;for(YukawaSpace s:ss)d+=s.gaugeTensors.dimension*s.coefficients.basis().size();yukawaComplexDimension=d;}
  public boolean valid(){return parents.valid();}
  /** Exact factored evaluation; numerical coefficients are supplied only here. */
  public RationalComplex[] evaluate(int channel,RationalComplex[][][] Y,RationalComplex[][][] u,RationalComplex[][][] v,RationalComplex[][][] h,RationalComplex[][][] a,RationalComplex[][][] b){YukawaSpace s=spaces.get(channel);Session94Field K=Session94Field.fromRadicands(parents.lift.exterior().even.radicands());ExteriorModuleFamily f=parents.lift.exterior();int[] slots=parents.lift.fieldBlocks();Session106Couplings.shape(K,Y,3,3);Session106Couplings.shape(K,u,f.blocks.get(slots[s.first]).dimension,1);Session106Couplings.shape(K,v,f.blocks.get(slots[s.second]).dimension,1);Session106Couplings.shape(K,h,2,1);Session106Couplings.shape(K,a,3,1);Session106Couplings.shape(K,b,3,1);RationalComplex[][][] T=s.gaugeTensors.basis().get(0),x=Session106Couplings.kron(K,u,v),g=K.mulM(Session106Couplings.transpose(h),K.mulM(T,x)),y=K.mulM(Session106Couplings.transpose(a),K.mulM(Y,b));return K.mul(g[0][0],y[0][0]);}
 }
 public static Couplings invariantCouplings(CouplingRequest q){need(q!=null&&q.valid(),"independent invariant-coupling request");ExteriorModuleFamily f=q.lift.exterior();Session94Field K=Session94Field.fromRadicands(f.even.radicands());Session107FluctuationMap.Sample sample=q.scalar.sample;RationalMatrix z=sample.gauge().get(sample.gauge().size()-1);RationalComplex[][] Z=Session107FluctuationMap.realMatrix(z);int charge=q.characters.primitive.get(6),ss=q.lift.gauge().size();List<ActualAction> scalars=new ArrayList<>();for(int sign:new int[]{1,-1}){List<RationalComplex[]> eig=Qi.kernel(Qi.sub(Z,Qi.scale(Qi.identity(Z.length),Qi.of(0,sign*charge))));need(eig.size()==2,"actual charged complex scalar summand");scalars.add(sample.action.restrictTo(K.lift(Qi.columns(eig,Z.length))));}
  List<YukawaSpace> spaces=new ArrayList<>();int[] slots=q.lift.fieldBlocks();for(int a=0;a<6;a++)for(int b=a;b<6;b++)for(int k=0;k<scalars.size();k++){int h=(k==0?1:-1)*charge;if(q.characters.primitive.get(a)+q.characters.primitive.get(b)+h!=0)continue;ActualAction A=Session107TensorLaws.forget(f.blocks.get(slots[a]).action,ss),B=Session107TensorLaws.forget(f.blocks.get(slots[b]).action,ss);HomResult tensors=A.tensor(B).hom(scalars.get(k).dual());if(tensors.dimension==0)continue;need(a!=b,"new equal-species scalar coupling needs its actual exchange decomposition");spaces.add(new YukawaSpace(a,b,h,tensors,Session106Couplings.coefficients(K,q.lift.generated().common.dimension,Session106Couplings.Symmetry.GENERAL),scalars.get(k)));}
  need(q.characters.primitive.get(5)==0,"actual neutral gauge-singlet line");return new Couplings(q,spaces,scalars,Session106Couplings.coefficients(K,q.lift.generated().common.dimension,Session106Couplings.Symmetry.SYMMETRIC));
 }
 public static final class MinimalRequest implements java.io.Serializable {
  public final Session107Operator.Frozen lift;public final Session107Characters.LiftCharacters characters;public final Session107GlobalAnomaly.RepresentationResult anomaly;public final Session107FluctuationMap.Aligned scalar;public final Couplings couplings;public final Chirality chirality;public final Session106Interactions.FamilyRole familyRole;
  public MinimalRequest(Session107Operator.Frozen l,Session107Characters.LiftCharacters c,Session107GlobalAnomaly.RepresentationResult a,Session107FluctuationMap.Aligned h,Couplings y,Chirality w,Session106Interactions.FamilyRole role,Session107Theorem.Claim claim){need(claim==Session107Theorem.Claim.CONDITIONAL_T2,"no native source induction or adoption; candidate cannot be native");need(l!=null&&l.valid()&&c!=null&&c.valid()&&a!=null&&a.valid()&&h!=null&&h.valid()&&y!=null&&y.valid()&&w!=null,"independently sufficient actual lift, character, anomaly, scalar and coefficient-space parents; conventional Weyl premise explicit");need(c.parent==l&&a.parent==c&&h.parents.map.parents.basis.lift==l&&y.parents.lift==l&&y.parents.characters==c&&y.parents.scalar==h,"same actual minimal parents, not equal dimensions or copied charges");need(h.nonzeroDoublet&&l.generated().common.dimension==3,"proved old-support nonzero scalar branch and actual generated common K3");need(role==Session106Interactions.FamilyRole.GLOBAL_SPURION,"family role is broken/global spurion; standalone gauged/unbroken-family premise not supplied");lift=l;characters=c;anomaly=a;scalar=h;couplings=y;chirality=w;familyRole=role;}
  public boolean valid(){return lift.valid()&&characters.valid()&&anomaly.valid()&&scalar.valid()&&couplings.valid();}
 }
 public static final class Hypothesis implements java.io.Serializable {
  public final String clause,requirement,state;
  private Hypothesis(String c,String r,String s){clause=c;requirement=r;state=s;}
 }
 public static final class Minimal implements java.io.Serializable {
  public final MinimalRequest parents;public final int version=6,generatedFamilies,particleStates,scalarRealDimension;public final boolean conditionalStructuralSM3=true,nativeCommonOrigin=false,AD150Joint=false,genericActiveMajoranaRequired=false,fullHeavyRequired=false,globalSectionClaim=false;public final List<Hypothesis> hypotheses;
  private Minimal(MinimalRequest q){parents=q;generatedFamilies=q.lift.generated().common.dimension;particleStates=q.lift.exterior().even.dimension*generatedFamilies;scalarRealDimension=q.scalar.sample.physicalDimension;hypotheses=Collections.unmodifiableList(Arrays.asList(new Hypothesis("gauge and charged fields","actual external generated parabolic quotient + oriented A1/exterior comparison + frozen algebra/J/Gamma/metric lift","RETAINED_EQUIPPED_PREMISES"),new Hypothesis("characters and faithful kernel","actual lift central trace/unimodular rule and integrated representation","INDEPENDENT_OF_GENERIC_FIXED_M_RECONSTRUCTION"),new Hypothesis("scalar","old aligned input factorization, common direction nonzero, some coefficient nonzero","EXPLICIT_TRADED_MODEL_EXTENSION_NOT_CORE_ENTAILMENT"),new Hypothesis("families","actual generated common K3 and its six evaluation maps; conventional left-Weyl/chiral functor and conjugate reality","RETAINED_NOT_TRIALITY_OR_MIRROR_DELETION"),new Hypothesis("couplings","actual invariant Hom lines tensor arbitrary family coefficient spaces","NO_SELECTED_NUMBERS_OR_FULL_HEAVY_PARENT"),new Hypothesis("global anomaly","actual SU5 representation restriction, cubic cancellation and Spin AHSS differential","ORDINARY_SPIN_CONNECTED_Z6_ALL_BUNDLES_ONLY"),new Hypothesis("global presentation","optional separately authenticated descent/normalization extension","NOT_A_GLOBAL_SECTION_OR_SUPPLIED_VACUUM")));}
  public boolean valid(){return parents.valid();}
 }
 public static Minimal composeMinimal(MinimalRequest q){need(q!=null&&q.valid(),"actual dependency-pruned v6 request");return new Minimal(q);}
 public static final class NeutralRequest implements java.io.Serializable {
  public final Minimal parent;public final int rank;private final RationalComplex[][] M,Y,F;
  public NeutralRequest(Minimal p,RationalComplex[][] m,RationalComplex[][] y,RationalComplex[][] f,int r){need(p!=null&&p.valid()&&r>=0&&r<=3,"actual v6 and supplied optional rank");for(RationalComplex[][] a:Arrays.asList(m,y,f))Session107TensorLaws.shape(a,3,3);parent=p;M=Qi.copy(m);Y=Qi.copy(y);F=Qi.copy(f);rank=r;}
  public boolean valid(){return parent.valid();}
 }
 public static final class Neutral implements java.io.Serializable {
  public final NeutralRequest parents;public final Session107Effective.SplitData split;public final int retainedParticleStates;public final String meaning="SUPPORTED_ELIMINATION_NOT_PROJECTION_OR_MIRROR_REMOVAL; residual light neutral Yukawas retained";
  private Neutral(NeutralRequest q,Session107Effective.SplitData d){parents=q;split=d;retainedParticleStates=3*15+d.lightRank;}public boolean valid(){return parents.valid();}
 }
 public static Neutral extendNeutral(NeutralRequest q){need(q!=null&&q.valid(),"actual optional neutral extension");return new Neutral(q,Session107Effective.splitData(q.M,q.Y,q.F,q.rank));}
}
