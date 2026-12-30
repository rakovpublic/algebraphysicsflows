package algebra.concrete;
import algebra.imp.Algebra;
import mathematics.jordan.Session118SourceDescent;
import mathematics.jordan.Session118GeneratedSource;

/** Actual source-arrow and pure-tangent comparisons on the existing S115/116/117 owner. */
public final class CCDRSession118Operations {
 private CCDRSession118Operations(){}
 public static final class Structural implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final EquivariantLocalCarrierDescentAlgebra owner;
  public CCDRSession119Operations.Structural session119;
  public final Algebra<Session118SourceDescent.Request> inputs;
  public final Algebra<Session118SourceDescent.Result> results;
  public final Algebra<Session118SourceDescent.TangentRequest> tangentInputs;
  public final Algebra<Session118SourceDescent.TangentCore> tangentCores;
  public final Algebra<Session118GeneratedSource.Request> generatedInputs;
  public final Algebra<Session118GeneratedSource.Result> generated;
  private Structural(ConcreteMathematics m){
   owner=m.localCarrierDescent;
   if(owner==null||owner.session115==null||owner.session115.session116==null||owner.session115.session116.session117==null||owner.session115.session116.session117.session118!=null)throw new IllegalStateException("S118 follows SAME initialized S117 exactly once");
   inputs=owner.carrier("SourceArrowImageInputS118",Session118SourceDescent.Request.class,"Actual source restriction with identical endpoint fold/polarization parents; no physical admission flag",x->x!=null&&x.valid());
   results=owner.carrier("SourceArrowImageMapsS118",Session118SourceDescent.Result.class,"Actual kernel-pair constraint, quotient/image evaluation and odd coefficient image; not eligible three or scalar species",x->x!=null&&x.valid());
   owner.unary("source-image-interaction-descent-s118",inputs,results,true,Session118SourceDescent::construct);
   tangentInputs=owner.carrier("SourcePureTangentInputS118",Session118SourceDescent.TangentRequest.class,"Identical actual image and released pure-normal parent; not physical matter admission",x->x!=null&&x.valid());
   tangentCores=owner.carrier("SourcePureTangentCoreS118",Session118SourceDescent.TangentCore.class,"Actual derivative-derived saturation constraint, left inverse, kernel and matrix-unit nonclosure witnesses",x->x!=null&&x.valid());
   owner.unary("source-tangent-family-core-s118",tangentInputs,tangentCores,true,Session118SourceDescent::tangentCore);
   generatedInputs=owner.carrier("SourceCyclicFamilyInputS118C1",Session118GeneratedSource.Request.class,"Actual source-label section and native irreducible action; no supplied family/rank/physical admission",x->x!=null&&x.valid());
   generated=owner.carrier("SourceCyclicFamilyMapsS118C1",Session118GeneratedSource.Result.class,"Actual source-generated module, row-relation quotient, all-sector factor and quadratic coefficient image",x->x!=null&&x.valid());
   owner.unary("source-generated-family-s118-c1",generatedInputs,generated,true,Session118GeneratedSource::construct);
   owner.law("S118 actual cochain-arrow image is a unital fibre algebra; counting retraction is not multiplicative on raw fields. For this image-of-restriction construction only, source coefficient pushforward has diagonal image; the separate generated-source moment image need not be diagonal. Physical states, eligibility, rank3, selected common B and scalar/source-action laws remain separate.");
  }
 }
 public static Structural structural(ConcreteMathematics m){Structural s=new Structural(m);m.localCarrierDescent.session115.session116.session117.session118=s;return s;}
}
