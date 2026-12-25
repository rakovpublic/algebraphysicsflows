package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.numbers.*;
import java.util.*;

/** Small current scenario in the existing Session100TypedGraph.Node declaration format.
 * Orchestration only: every value is produced by normal MathTool/AlgebraFlow transfers.
 * This is not an operation registry, algebra engine, native physical bridge or A1 equivalence. */
public final class Session104TypedGraph {
 private Session104TypedGraph(){}
 public static final Map<String,Session100TypedGraph.Node> NODES;
 static {
  Map<String,Session100TypedGraph.Node> m=new LinkedHashMap<>();
  add(m,"a1","LocalCarrierAtlas.a1-edge-action","RationalVector","LocalAction","-","actual native edge and explicit orientation; B89_scoped");
  add(m,"laws","LocalCarrierAtlas.covariant-module-law-family","Request","Family","-","End(M) declared explicitly; missing/singular arrows retained");
  add(m,"quadratic","LocalCarrierAtlas.fixed-quadratic-projector-stabilizer","RationalVector","JointStabilizer","-","fixed h=beta=I4 witness, not A1/G2");
  add(m,"colour","O(Q).octonion-orbit-module","RationalOctonion","DivisionModule","-","explicit nonzero orbit premise");
  add(m,"weak","H(Q).quaternion-left-complex-module","RationalQuaternion","DivisionModule","-","explicit right-complex-structure premise");
  add(m,"halfspin","LocalCarrierAtlas.quaternion-half-spin-compatibility","DivisionModule","QuaternionHalfSpin","weak","actual quaternion generator identification before Hom");
  add(m,"exterior","TannakianReconstruction(Q(i)).division-exterior-family","Request","ExteriorModuleFamily","colour,weak","declared product/direct sum and actual vacuum parent");
  add(m,"lattice","TannakianReconstruction(Q(i)).exterior-anomaly-lattice","ExteriorModuleFamily","AnomalyLattice","exterior","saturated actual mixed-trace kernel, cubic restriction");
  add(m,"primitive","TannakianReconstruction(Q(i)).ordinary-anomaly-character-branch","AnomalyLattice","ExteriorModuleFamily","lattice","derived primitive ordinary character, no target charge input");
  add(m,"even","TannakianReconstruction(Q(i)).exterior-family-even-action","ExteriorModuleFamily","ActualAction","exterior","actual even exterior representation; no spacetime chirality");
  add(m,"branch-input","TannakianReconstruction(Q(i)).exterior-family-branching-request","ExteriorModuleFamily","BranchingRequest","primitive","actual invariant blocks; proven-isomorphism deduplication only");
  add(m,"branching","TannakianReconstruction(Q(i)).actual-action-branching","BranchingRequest","BranchingResult","branch-input","existing exact Burnside/Hom exhaustive evaluation");
  add(m,"a1-compare","LocalCarrierAtlas.a1-division-module-comparison","ComparisonRequest","ModuleComparison","a1,primitive","actual adapted Fock map and compact Lie-basis identification, not a physical selector");
  add(m,"fock","TannakianReconstruction(Q(i)).exterior-fock-implementer","FockRequest","FockImplementer","primitive","actual creation/contraction and Lie/group covariance with retained vacuum cover");
  add(m,"native-carrier","LocalCarrierAtlas.p7-intrinsic-carrier","LocalCarrierAtlas","IntrinsicCarrierResult","-","complete unmodified native finite atlas");
  add(m,"native-symmetry","LocalCarrierAtlas.p7-qfree-intrinsic-symmetry","Request","IntrinsicSymmetryResult","native-carrier","actual native carrier parent");
  add(m,"completion","LocalCarrierAtlas.p7-qfree-complete-finite","Request","IntrinsicCompletionResult","native-carrier,native-symmetry","existing private native-owner completion, all original loop lifts");
  add(m,"weak-loops","LocalCarrierAtlas.quaternion-all-spin-lift-compatibility","WeakLoopRequest","WeakLoopFamily","completion,halfspin","new squares consume all actual old Spin lifts; moving axis, not fixed physical selection");
  add(m,"orbit-overlap","O(Q).octonion-orbit-overlap","OctonionOverlapRequest","OctonionOverlap","colour","actual product and norm automorphism with complex-module square");
  add(m,"orbit-reduction","O(Q).octonion-orbit-reduction","OrbitReductionRequest","OrbitReduction","orbit-overlap","every supplied composition triangle checked; missing arrows not inserted");
  add(m,"index","LocalCarrierAtlas.source-indexing-candidate","RationalVector","IndexCandidate","-","typed spacetime/spatial/boundary candidate, unadopted");
  add(m,"source-boundary","LocalCarrierAtlas.source-candidate-module-bridge","CandidateRequest","CandidateBoundary","a1-compare,index","actual state-bound source admission plus positive comparison, no fabricated post-fold state");
  NODES=Collections.unmodifiableMap(m);
 }
 private static void add(Map<String,Session100TypedGraph.Node> m,String id,String op,String in,String out,String pre,String rule){m.put(id,new Session100TypedGraph.Node(new String[]{id,"PRODUCE","CONDITIONAL_MODEL",op,in,out,pre,rule}));}
 private static <I,O> O transfer(ConcreteMathematics m,Algebra<I> a,I x,String node,Class<O> type,Map<String,Object> trace){
  Session100TypedGraph.Node n=NODES.get(node);if(n==null)throw MathFailure.invalid("unknown typed scenario node");for(String p:n.prerequisites)if(!trace.containsKey(p))throw MathFailure.invalid("missing actual upstream node "+p);
  String prefix=a.getAlgebraName()+".",alias=n.algebra.startsWith(prefix)?n.algebra.substring(prefix.length()):n.algebra;
  if(a.getTransferOperation(alias)==null)throw MathFailure.invalid("unreachable operation (missing registrar): "+n.algebra);
  Object y=m.flow(a,Collections.singletonList(x)).performAlgebraTransfer(alias).collectAlgebraItems().get(0).getResult();if(y==null||y.getClass()!=type)throw MathFailure.invalid("typed output mismatch at "+node);trace.put(node,y);return type.cast(y);
 }
 public static final class Result {
  public final TannakianCategoryObject.DivisionModule colour,weak;
  public final LocalCarrierDescentTheory.QuaternionHalfSpin halfSpin;
  public final ExteriorModuleFamily exterior;
  public final TannakianCategoryObject.ActualAction even;
  public final Map<String,Object> actualNodes;
  private Result(TannakianCategoryObject.DivisionModule c,TannakianCategoryObject.DivisionModule w,LocalCarrierDescentTheory.QuaternionHalfSpin h,ExteriorModuleFamily f,TannakianCategoryObject.ActualAction e,Map<String,Object> t){colour=c;weak=w;halfSpin=h;exterior=f;even=e;actualNodes=Collections.unmodifiableMap(t);}
 }
 public static Session89Local.LocalAction recoveredA1(ConcreteMathematics m,mathematics.linear.RationalVector address){return transfer(m,m.finiteVectors.algebra(),address,"a1",Session89Local.LocalAction.class,new LinkedHashMap<>());}
 public static LocalModuleLaws.Family laws(ConcreteMathematics m,LocalModuleLaws.Request q){return transfer(m,m.localCarrierDescent.lawRequests(),q,"laws",LocalModuleLaws.Family.class,new LinkedHashMap<>());}
 public static LocalModuleLaws.JointStabilizer quadratic(ConcreteMathematics m,mathematics.linear.RationalVector q){return transfer(m,m.finiteVectors.algebra(),q,"quadratic",LocalModuleLaws.JointStabilizer.class,new LinkedHashMap<>());}
 public static Result ordinaryNeutralModel(ConcreteMathematics m,RationalOctonion u,RationalQuaternion r){
  Map<String,Object> trace=new LinkedHashMap<>();
  TannakianCategoryObject.DivisionModule c=transfer(m,m.octonions.algebra(),u,"colour",TannakianCategoryObject.DivisionModule.class,trace),w=transfer(m,m.quaternions.algebra(),r,"weak",TannakianCategoryObject.DivisionModule.class,trace);
  LocalCarrierDescentTheory.QuaternionHalfSpin h=transfer(m,m.quaternions.weakModules(),w,"halfspin",LocalCarrierDescentTheory.QuaternionHalfSpin.class,trace);
  ExteriorModuleFamily f=transfer(m,m.tannakianReconstruction.exteriorFamilyRequests(),ExteriorModuleFamily.Request.ordinaryCharacterTorus(c,w),"exterior",ExteriorModuleFamily.class,trace);
  ExteriorModuleFamily.AnomalyLattice lattice=transfer(m,m.tannakianReconstruction.exteriorFamilies(),f,"lattice",ExteriorModuleFamily.AnomalyLattice.class,trace);
  ExteriorModuleFamily p=transfer(m,m.tannakianReconstruction.anomalyLattices(),lattice,"primitive",ExteriorModuleFamily.class,trace);
  if(p.characterLatticeParent!=lattice||lattice.parent!=f||p.parents.colour!=c||p.parents.weak!=w)throw MathFailure.invalid("character-lattice ancestry substitution");
  TannakianCategoryObject.ActualAction e=transfer(m,m.tannakianReconstruction.exteriorFamilies(),p,"even",TannakianCategoryObject.ActualAction.class,trace);
  return new Result(c,w,h,p,e,trace);
 }
 public static final class CompleteModel {
  public final Result model;public final Session89Local.LocalAction a1;public final Session89Local.ModuleComparison comparison;
  public final TannakianCategoryObject.BranchingResult branching;public final ExteriorModuleFamily.FockImplementer fock;
  public final mathematics.topology.IntrinsicCompletionResult nativeCompletion;public final LocalCarrierDescentTheory.WeakLoopFamily weakLoops;
  public final Map<String,Object> actualNodes;
  private CompleteModel(Result m,Session89Local.LocalAction a,Session89Local.ModuleComparison c,TannakianCategoryObject.BranchingResult b,ExteriorModuleFamily.FockImplementer f,mathematics.topology.IntrinsicCompletionResult p,LocalCarrierDescentTheory.WeakLoopFamily l,Map<String,Object> t){model=m;a1=a;comparison=c;branching=b;fock=f;nativeCompletion=p;weakLoops=l;actualNodes=Collections.unmodifiableMap(t);}
 }
 public static CompleteModel completeOrdinaryModel(ConcreteMathematics m,RationalOctonion u,RationalQuaternion r,mathematics.linear.RationalVector edge){
  Result model=ordinaryNeutralModel(m,u,r);Map<String,Object> t=new LinkedHashMap<>(model.actualNodes);
  Session89Local.LocalAction a=transfer(m,m.finiteVectors.algebra(),edge,"a1",Session89Local.LocalAction.class,t);
  Session89Local.ModuleComparison c=transfer(m,m.localCarrierDescent.a1ComparisonInputs(),new Session89Local.ComparisonRequest(a,model.exterior),"a1-compare",Session89Local.ModuleComparison.class,t);
  TannakianCategoryObject.BranchingRequest br=transfer(m,m.tannakianReconstruction.exteriorFamilies(),model.exterior,"branch-input",TannakianCategoryObject.BranchingRequest.class,t);
  TannakianCategoryObject.BranchingResult b=transfer(m,m.tannakianReconstruction.branchingInputs(),br,"branching",TannakianCategoryObject.BranchingResult.class,t);
  ExteriorModuleFamily.FockImplementer f=transfer(m,m.tannakianReconstruction.fockInputs(),ExteriorModuleFamily.FockRequest.identity(model.exterior),"fock",ExteriorModuleFamily.FockImplementer.class,t);
  mathematics.topology.LocalCarrierAtlas atlas=LocalCarrierDescentTheory.atlas();mathematics.topology.IntrinsicCarrierResult carrier=transfer(m,m.localCarrierDescent.algebra(),atlas,"native-carrier",mathematics.topology.IntrinsicCarrierResult.class,t);
  mathematics.topology.IntrinsicSymmetryResult.Request sr=new mathematics.topology.IntrinsicSymmetryResult.Request(atlas,carrier);mathematics.topology.IntrinsicSymmetryResult symmetry=transfer(m,m.localCarrierDescent.symmetryRequests(),sr,"native-symmetry",mathematics.topology.IntrinsicSymmetryResult.class,t);
  mathematics.topology.IntrinsicCompletionResult completion=transfer(m,m.localCarrierDescent.completionRequests(),new mathematics.topology.IntrinsicCompletionResult.Request(sr,symmetry),"completion",mathematics.topology.IntrinsicCompletionResult.class,t);
  LocalCarrierDescentTheory.WeakLoopFamily loops=transfer(m,m.localCarrierDescent.weakLoopInputs(),new LocalCarrierDescentTheory.WeakLoopRequest(completion,model.halfSpin),"weak-loops",LocalCarrierDescentTheory.WeakLoopFamily.class,t);
  return new CompleteModel(model,a,c,b,f,completion,loops,t);
 }
 public static TannakianCategoryObject.OctonionOverlap orbitOverlap(ConcreteMathematics m,TannakianCategoryObject.OctonionOverlapRequest q){Map<String,Object> t=new LinkedHashMap<>();if(q!=null&&q.source!=null)t.put("colour",q.source);return transfer(m,m.octonions.overlapInputs(),q,"orbit-overlap",TannakianCategoryObject.OctonionOverlap.class,t);}
 public static TannakianCategoryObject.OrbitReduction orbitReduction(ConcreteMathematics m,TannakianCategoryObject.OrbitReductionRequest q){Map<String,Object> t=new LinkedHashMap<>();if(q!=null&&!q.overlaps.isEmpty())t.put("orbit-overlap",q.overlaps.get(0));return transfer(m,m.octonions.reductionInputs(),q,"orbit-reduction",TannakianCategoryObject.OrbitReduction.class,t);}
 private static <I,O> O existing(ConcreteMathematics m,Algebra<I> a,I x,String op,Class<O> type){if(a.getTransferOperation(op)==null)throw MathFailure.invalid("missing existing source registrar "+op);Object y=m.flow(a,Collections.singletonList(x)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();if(!type.isInstance(y))throw MathFailure.invalid("wrong existing source result type");return type.cast(y);}
 public static mathematics.topology.PhysicalCarrierBridgeCertificate.CandidateBoundary sourceBoundary(ConcreteMathematics m,mathematics.topology.ConstrainedEvolutionSystem state,Session89Local.ModuleComparison comparison){
  if(state==null||!state.isValid()||comparison==null||!comparison.valid())throw MathFailure.invalid("actual source state and computed comparison required");
  mathematics.topology.ResetDifferentialCertificate reset=existing(m,m.nativeResetDifferentials.inputs(),mathematics.topology.ResetDifferentialInput.absent(state.name),"NativeResetDifferential.differentiate",mathematics.topology.ResetDifferentialCertificate.class);
  mathematics.topology.SourceMechanismCertificate.Request q=new mathematics.topology.SourceMechanismCertificate.Request(state,null,reset);
  mathematics.topology.SourceMechanismCertificate trigger=existing(m,m.nativeLocalDynamics.mechanismInputs(),q,mathematics.topology.SourceMechanismCertificate.OP,mathematics.topology.SourceMechanismCertificate.class),resetCut=existing(m,m.nativeLocalDynamics.mechanismInputs(),q,mathematics.topology.SourceMechanismCertificate.RESET,mathematics.topology.SourceMechanismCertificate.class);
  mathematics.topology.TriggerCascadeAdmission admission=existing(m,m.compactificationCascades.admissionInputs(),new mathematics.topology.TriggerCascadeAdmission.Request(state,trigger,resetCut,null,null),mathematics.topology.TriggerCascadeAdmission.SOURCE,mathematics.topology.TriggerCascadeAdmission.class);
  Map<String,Object> trace=new LinkedHashMap<>();trace.put("a1-compare",comparison);
  mathematics.topology.PhysicalCarrierBridgeCertificate.IndexCandidate index=transfer(m,m.finiteVectors.algebra(),new mathematics.linear.RationalVector(Rational.of(state.extents.length)),"index",mathematics.topology.PhysicalCarrierBridgeCertificate.IndexCandidate.class,trace);
  return transfer(m,m.localCarrierDescent.candidateBridgeInputs(),new mathematics.topology.PhysicalCarrierBridgeCertificate.CandidateRequest(admission,comparison,index),"source-boundary",mathematics.topology.PhysicalCarrierBridgeCertificate.CandidateBoundary.class,trace);
 }
 public static Result conditionalModel(ConcreteMathematics m,RationalOctonion u,RationalQuaternion r,ExteriorModuleFamily.Characters characters){
  Map<String,Object> trace=new LinkedHashMap<>();
  TannakianCategoryObject.DivisionModule c=transfer(m,m.octonions.algebra(),u,"colour",TannakianCategoryObject.DivisionModule.class,trace),w=transfer(m,m.quaternions.algebra(),r,"weak",TannakianCategoryObject.DivisionModule.class,trace);
  LocalCarrierDescentTheory.QuaternionHalfSpin h=transfer(m,m.quaternions.weakModules(),w,"halfspin",LocalCarrierDescentTheory.QuaternionHalfSpin.class,trace);
  ExteriorModuleFamily.Request q=new ExteriorModuleFamily.Request(c,w,characters);
  if(q.colour!=trace.get("colour")||q.weak!=trace.get("weak"))throw MathFailure.invalid("actual parent identity mismatch");
  ExteriorModuleFamily f=transfer(m,m.tannakianReconstruction.exteriorFamilyRequests(),q,"exterior",ExteriorModuleFamily.class,trace);
  if(f.parents!=q)throw MathFailure.invalid("producer did not retain actual request");
  TannakianCategoryObject.ActualAction e=transfer(m,m.tannakianReconstruction.exteriorFamilies(),f,"even",TannakianCategoryObject.ActualAction.class,trace);
  if(e!=f.even)throw MathFailure.invalid("even action parent substitution");return new Result(c,w,h,f,e,trace);
 }
}
