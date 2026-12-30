package algebra.concrete;
import algebra.imp.Algebra;
import mathematics.jordan.*;
/** Delegates only to the SAME initialized structural owner, no event extension. */
public final class CCDRSession114Operations {
 private CCDRSession114Operations(){}
 public static final class Structural implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final EquivariantLocalCarrierDescentAlgebra owner;
  public final Algebra<Session114SourcePairStandardModel.PairInput> pairInputs;
  public final Algebra<Session114SourcePairStandardModel.PairCore> pairs;
  public final Algebra<Session114SourcePairStandardModel.TailInput> tailInputs;
  public final Algebra<Session114SourcePairStandardModel.Certificate> certificates;
  public final Algebra<Session114SourceSections.Request> sectionInputs;
  public final Algebra<Session114SourceSections.Result> sections;
  public final Algebra<Session114CoefficientSymmetry.Request> symmetryInputs;
  public final Algebra<Session114CoefficientSymmetry.Result> symmetries;
  public final Algebra<Session114VectorSumGeometry.Result> vectorGeometries;
  public final Algebra<Session114MixedChannels.Result> mixedChannels;
  public final Algebra<Session114FactorizationFibres.Request> fibreInputs;
  public final Algebra<Session114FactorizationFibres.Result> fibres;
  public final Algebra<Session114FlavourSymmetry.Request> flavourInputs;
  public final Algebra<Session114FlavourSymmetry.Result> flavours;
  public final Algebra<Session114ExactField.Request> fieldInputs;
  public final Algebra<Session114ExactField.Embedding> fieldEmbeddings;
  private Structural(ConcreteMathematics m){owner=m.localCarrierDescent;if(owner==null||owner.session113==null||owner.session114!=null)throw new IllegalStateException("S114 requires the same initialized S113 owner exactly once");
   pairInputs=owner.carrier("SourcePairInputS114",Session114SourcePairStandardModel.PairInput.class,"Native Clifford bridge and supplied-edge flag, no frozen interaction dependency",x->x!=null&&x.valid());
   pairs=owner.carrier("SourcePairCoreS114",Session114SourcePairStandardModel.PairCore.class,"Actual exterior inclusion/action maps; conditional pair-only theorem",x->x!=null&&x.valid());
   tailInputs=owner.carrier("SourcePairTailInputS114",Session114SourcePairStandardModel.TailInput.class,"Actual matching flag/comparison/polarization parents",x->x!=null&&x.valid());
   certificates=owner.carrier("SourcePairStandardModelS114",Session114SourcePairStandardModel.Certificate.class,"SP1 conditional pair and explicitly equipped interaction tail; not physical family-three",x->x!=null&&x.valid());
   sectionInputs=owner.carrier("RawSourceSectionInputS114",Session114SourceSections.Request.class,"Actual cochain/pair parents, not eligible physical matter",x->x!=null&&x.valid());
   sections=owner.carrier("RawSourceSectionsS114",Session114SourceSections.Result.class,"Actual six-sector raw cochain splitting and reconstruction",x->x!=null&&x.valid());
   symmetryInputs=owner.carrier("CoefficientSymmetryInputS114",Session114CoefficientSymmetry.Request.class,"Actual SP1 supplied coefficient, standard family metric supplied",x->x!=null&&x.valid());
   symmetries=owner.carrier("CoefficientSymmetryS114",Session114CoefficientSymmetry.Result.class,"Exact isotropy equations including zero/singular strata; not family gauging",x->x!=null&&x.valid());
   vectorGeometries=owner.carrier("VectorSumGeometryS114",Session114VectorSumGeometry.Result.class,"Proved complex-corner reduction and resolved real determinantal strata on the matched supplied vector channel",x->x!=null&&x.valid());
   mixedChannels=owner.carrier("MixedChannelsS114",Session114MixedChannels.Result.class,"Complete factored diagnostic pure-degree kernels and mixed quotient; not physical fields",x->x!=null&&x.valid());
   fibreInputs=owner.carrier("FactorizationFibreInputS114",Session114FactorizationFibres.Request.class,"Actual admitted T, same vector geometry, supplied labelled-copy count",x->x!=null&&x.valid());
   fibres=owner.carrier("FactorizationFibresS114",Session114FactorizationFibres.Result.class,"All labelled real fibre components, ranks and exact representatives",x->x!=null&&x.valid());
   flavourInputs=owner.carrier("FlavourSymmetryInputS114",Session114FlavourSymmetry.Request.class,"Same supplied family carriers; all PSD kinetic/four-Yukawa/optional-Majorana spurions",x->x!=null&&x.valid());
   flavours=owner.carrier("FlavourSymmetryS114",Session114FlavourSymmetry.Result.class,"All exact infinitesimal strata and full finite stabilizer equations; not family gauging",x->x!=null&&x.valid());
   fieldInputs=owner.carrier("ExactFieldEmbeddingInputS114",Session114ExactField.Request.class,"Checked actual S94 multiquadratic parents and generator images",x->x!=null&&x.valid());
   fieldEmbeddings=owner.carrier("ExactFieldEmbeddingS114",Session114ExactField.Embedding.class,"Parent-stamped exact field extension using the existing arithmetic engine",x->x!=null&&x.valid());
   owner.unary("mixed-channel-kernel-s114",owner.session112.admissions,mixedChannels,true,Session114MixedChannels::construct);
   owner.unary("labelled-factorization-fibres-s114",fibreInputs,fibres,true,Session114FactorizationFibres::construct);
   owner.unary("simultaneous-flavour-symmetry-s114",flavourInputs,flavours,true,Session114FlavourSymmetry::construct);
   owner.unary("exact-field-embedding-s114",fieldInputs,fieldEmbeddings,true,Session114ExactField::construct);
   owner.unary("vector-sum-geometry-s114",owner.session112.admissions,vectorGeometries,true,Session114VectorSumGeometry::construct);
   owner.unary("raw-source-sections-s114",sectionInputs,sections,true,Session114SourceSections::construct);
   owner.unary("coefficient-symmetry-s114",symmetryInputs,symmetries,true,Session114CoefficientSymmetry::construct);
   owner.unary("source-pair-core-s114",pairInputs,pairs,true,Session114SourcePairStandardModel::pair);
   owner.unary("source-pair-standard-model-s114",tailInputs,certificates,true,Session114SourcePairStandardModel::compose);
   owner.law("SP1 imports the proved pair-only lemma; its constructor prerequisites do not select a physical edge, vector framing, gauging, family multiplicity or field domain.");
  }
 }
 public static Structural structural(ConcreteMathematics m){Structural s=new Structural(m);m.localCarrierDescent.session114=s;return s;}
}
