package algebra.concrete;
import algebra.imp.Algebra;
import mathematics.jordan.*;
/** Same initialized owner; no event hook, solver, dispatcher or transfer wrapper. */
public final class CCDRSession113Operations {
 private CCDRSession113Operations(){}
 public static final class Structural implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final EquivariantLocalCarrierDescentAlgebra owner;
  public final Algebra<Session112SourceFlag.Reversal> reversals;
  public final Algebra<Session112SourceAlgebra.ArrowRequest> algebraArrowInputs;public final Algebra<Session112SourceAlgebra.Arrow> algebraArrows;
  public final Algebra<Session112Channels.RawRequest> residualInputs;public final Algebra<Session112Channels.RawResult> residuals;
  public final Algebra<Session112Channels.ElementaryIntersection> elementary;
  public final Algebra<Session112Channels.TransportRequest> residualTransportInputs;public final Algebra<Session112Channels.TransportResult> transportedResiduals;
  public final Algebra<Session112Channels.SumRequest> sumInputs;public final Algebra<Session112Channels.SumResult> sums;
  public final Algebra<Session112SourceAlgebra.LineTensors> lines;
  public final Algebra<Session113Lorentz.Request> weylInputs;public final Algebra<Session113Lorentz.Weyl> weyl;
  public final Algebra<Session113Action.Request> actionInputs;public final Algebra<Session113Action.Form> actions;
  public final Algebra<Session113Action.SliceRequest> sliceInputs;public final Algebra<Session113Action.Slice> slices;
  private Structural(ConcreteMathematics m){owner=m.localCarrierDescent;if(owner==null||owner.session112==null||owner.session113!=null)throw new IllegalStateException("S113 requires actual S112 owner exactly once");
   reversals=owner.carrier("OrthogonalSourceReversalS113",Session112SourceFlag.Reversal.class,"Actual orthogonal pencil reversal with signed J, not physical orientation selection",x->x!=null&&x.valid());
   algebraArrowInputs=owner.carrier("SourceAlgebraArrowInputS113",Session112SourceAlgebra.ArrowRequest.class,"Actual preceding-parent flag algebra arrows",x->x!=null&&x.valid());
   algebraArrows=owner.carrier("SourceAlgebraArrowS113",Session112SourceAlgebra.Arrow.class,"Conjugation/product/star and determinant-line maps",x->x!=null&&x.valid());
   residualInputs=owner.carrier("RawChannelResidualInputS113",Session112Channels.RawRequest.class,"Arbitrary diagnostic coefficients before admission",x->x!=null&&x.valid());
   residuals=owner.carrier("RawChannelResidualS113",Session112Channels.RawResult.class,"Complete sparse J/star/odd/first-order residual and rejection certificate",x->x!=null&&x.valid());
   elementary=owner.carrier("ElementaryIntersectionS113",Session112Channels.ElementaryIntersection.class,"Exact nonlinear admission on supplied Domain I, zero strata retained",x->x!=null&&x.valid());
   weylInputs=owner.carrier("LorentzWeylInputS113",Session113Lorentz.Request.class,"Actual equipped internal lift and supplied Lorentzian background",x->x!=null&&x.valid());
   weyl=owner.carrier("LorentzWeylS113",Session113Lorentz.Weyl.class,"Exact Lorentzian Clifford/J/adjoint dictionary; conditional associated-Weyl assembly only",x->x!=null&&x.valid());
   actionInputs=owner.carrier("LocalActionFormInputS113",Session113Action.Request.class,"Same actual v6 fields and Lorentzian background",x->x!=null&&x.valid());
   actions=owner.carrier("LocalActionFormS113",Session113Action.Form.class,"Symmetry-allowed local polynomial operator form with curvature; not source image",x->x!=null&&x.valid());
   sliceInputs=owner.carrier("FiniteCompatibilityInputS113",Session113Action.SliceRequest.class,"Actual matching finite/source and conditional-action parents",x->x!=null&&x.valid());
   slices=owner.carrier("FiniteCompatibilityS113",Session113Action.Slice.class,"Finite compatibility, not a full native SM implication",x->x!=null&&x.valid());
   residualTransportInputs=owner.carrier("ResidualTransportInputS113",Session112Channels.TransportRequest.class,"Actual preceding source/Frame arrow and full residual",x->x!=null&&x.valid());
   transportedResiduals=owner.carrier("ResidualTransportS113",Session112Channels.TransportResult.class,"Transport all equations and rejection without frozen sector masks",x->x!=null&&x.valid());
   sumInputs=owner.carrier("DeclaredVectorSumInputS113",Session112Channels.SumRequest.class,"Supplied Domain II copies, not source physical selection",x->x!=null&&x.valid());
   sums=owner.carrier("DeclaredVectorSumS113",Session112Channels.SumResult.class,"Exact factored whole-operator sum and residual intersection",x->x!=null&&x.valid());
   lines=owner.carrier("SourceLineTensorsS113",Session112SourceAlgebra.LineTensors.class,"Typed E/N/volume determinant dualities, not chosen sections",x->x!=null&&x.valid());
   owner.unary("raw-residual-transport-s113",residualTransportInputs,transportedResiduals,true,Session112Channels::transportResiduals);
   owner.unary("declared-vector-sum-s113",sumInputs,sums,true,Session112Channels::declaredSum);
   owner.unary("source-line-tensors-s113",owner.session112.flags,lines,true,Session112SourceAlgebra::lines);
   owner.unary("source-orthogonal-reversal-s113",owner.session112.flags,reversals,true,Session112SourceFlag::reverseOrthogonal);
   owner.unary("source-algebra-arrow-s113",algebraArrowInputs,algebraArrows,true,Session112SourceAlgebra::arrow);
   owner.unary("raw-channel-residual-s113",residualInputs,residuals,true,Session112Channels::residuals);
   owner.unary("source-elementary-intersection-s113",owner.session111.interactions,elementary,true,Session112Channels::elementary);
   owner.unary("lorentz-weyl-dictionary-s113",weylInputs,weyl,true,Session113Lorentz::construct);
   owner.unary("local-action-form-s113",actionInputs,actions,true,Session113Action::classify);
   owner.unary("finite-compatible-slice-s113",sliceInputs,slices,true,Session113Action::compose);
   owner.law("S113 preserves supplied A1, diagnostic/physical field distinction, conventional Weyl/family premises, original AD150 and full-P7 obstruction. No success flag supplied by caller.");
  }
 }
 public static Structural structural(ConcreteMathematics m){Structural s=new Structural(m);m.localCarrierDescent.session113=s;return s;}
}
