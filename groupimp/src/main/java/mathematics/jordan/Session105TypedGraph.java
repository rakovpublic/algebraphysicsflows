package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.topology.FiniteAlgebraFieldAction;
import java.util.*;

/** Orchestration only. All mathematics remains in existing owners and all
 * outputs are obtained through normal MathTool/AlgebraFlow registered transfers. */
public final class Session105TypedGraph {
 private Session105TypedGraph(){}
 public static final Map<String,Session100TypedGraph.Node> NODES;
 static {Map<String,Session100TypedGraph.Node> n=new LinkedHashMap<>();
  node(n,"geometry","fold-pair-factor-comparison","FoldPairInput","FoldPairResult","-","supplied SAME oriented metric four-space, unit first normal; no history selector");
  node(n,"forms","actual-singlet-symmetric-forms","ExteriorModuleFamily","SingletForms","primitive","actual action, bilinear Hom not sesquilinear");
  node(n,"neutral-branches","both-neutral-character-branches","SingletForms","NeutralBranches","forms","canonical free vacuum-character torus, both branches retained");
  node(n,"krasnov","krasnov-endpoint-pair","ModuleComparison","KrasnovPair","a1-compare","actual purity, orthogonality, pencil polynomial and vector/line cut; existing theorem attributed");
  node(n,"scalars","full-vector-scalar-yukawa","ExteriorModuleFamily","ScalarYukawa","primitive","full candidate including triplet, no field selection");
  node(n,"families","common-family-evaluation","CommonFamilyRequest","CommonFamily","primitive","actual supplied ambients/alignment; no input copy count credited");
  node(n,"skeleton","associated-weyl-skeleton","FieldSkeletonRequest","FieldSkeleton","primitive","all declared cells, supplied independent lifts; connections not assumed flat");
  node(n,"theorem","compose-internal-theorem","InternalTheoremRequest","InternalTheorem","a1-compare,krasnov,forms,scalars,halfspin","private actual parents must agree; T1 extension only; T2/T3 remain unclosed");NODES=Collections.unmodifiableMap(n);}
 private static void node(Map<String,Session100TypedGraph.Node> n,String key,String op,String in,String out,String pre,String law){n.put(key,new Session100TypedGraph.Node(new String[]{key,"PRODUCE","CONDITIONAL_MODEL","LocalCarrierAtlas."+op,in,out,pre,law}));}
 public static <I,O> O transfer(ConcreteMathematics m,Algebra<I> a,I x,String op,Class<O> type){String prefix=a.getAlgebraName()+".",alias=op.startsWith(prefix)?op.substring(prefix.length()):op;if(a.getTransferOperation(alias)==null)throw MathFailure.invalid("unreachable registered operation "+op);Object y=m.flow(a,Collections.singletonList(x)).performAlgebraTransfer(alias).collectAlgebraItems().get(0).getResult();if(y==null||y.getClass()!=type)throw MathFailure.invalid("wrong typed output for "+op);return type.cast(y);}
 private static String op(String key){return NODES.get(key).algebra;}
 public static FiniteAlgebraFieldAction.FoldPairResult geometry(ConcreteMathematics m,FiniteAlgebraFieldAction.FoldPairInput p){return transfer(m,m.localCarrierDescent.session105.geometryInputs,p,op("geometry"),FiniteAlgebraFieldAction.FoldPairResult.class);}
 public static ExteriorModuleFamily.SingletForms forms(ConcreteMathematics m,ExteriorModuleFamily f){return transfer(m,m.tannakianReconstruction.exteriorFamilies(),f,op("forms"),ExteriorModuleFamily.SingletForms.class);}
 public static ExteriorModuleFamily.NeutralBranches neutralBranches(ConcreteMathematics m,ExteriorModuleFamily.SingletForms f){return transfer(m,m.localCarrierDescent.session105.forms,f,op("neutral-branches"),ExteriorModuleFamily.NeutralBranches.class);}
 public static ExteriorModuleFamily.ScalarYukawa scalars(ConcreteMathematics m,ExteriorModuleFamily f){return transfer(m,m.tannakianReconstruction.exteriorFamilies(),f,op("scalars"),ExteriorModuleFamily.ScalarYukawa.class);}
 public static ExteriorModuleFamily.CommonFamily families(ConcreteMathematics m,ExteriorModuleFamily.CommonFamilyRequest q){return transfer(m,m.localCarrierDescent.session105.familyInputs,q,op("families"),ExteriorModuleFamily.CommonFamily.class);}
 public static LocalModuleLaws.FieldSkeleton skeleton(ConcreteMathematics m,LocalModuleLaws.FieldSkeletonRequest q){return transfer(m,m.localCarrierDescent.session105.skeletonInputs,q,op("skeleton"),LocalModuleLaws.FieldSkeleton.class);}
 public static LocalCarrierDescentTheory.InternalTheorem compose(ConcreteMathematics m,LocalCarrierDescentTheory.InternalTheoremRequest q){return transfer(m,m.localCarrierDescent.session105.theoremInputs,q,op("theorem"),LocalCarrierDescentTheory.InternalTheorem.class);}
 public static final class Result {
  public final FiniteAlgebraFieldAction.FoldPairResult geometry;public final Session104TypedGraph.Result model;public final Session89Local.ModuleComparison comparison;public final Session89Local.KrasnovPair krasnov;public final ExteriorModuleFamily.SingletForms forms;public final ExteriorModuleFamily.ScalarYukawa scalars;public final LocalCarrierDescentTheory.InternalTheorem theorem;
  private Result(FiniteAlgebraFieldAction.FoldPairResult g,Session104TypedGraph.Result m,Session89Local.ModuleComparison c,Session89Local.KrasnovPair k,ExteriorModuleFamily.SingletForms f,ExteriorModuleFamily.ScalarYukawa s,LocalCarrierDescentTheory.InternalTheorem t){geometry=g;model=m;comparison=c;krasnov=k;forms=f;scalars=s;theorem=t;}
 }
 public static Result conditional(ConcreteMathematics m,FiniteAlgebraFieldAction.FoldPairInput pair,RationalVector edge){
  FiniteAlgebraFieldAction.FoldPairResult g=geometry(m,pair);Session104TypedGraph.Result r=Session104TypedGraph.ordinaryNeutralModel(m,g.foldAxis,g.externalRightAxis);Session89Local.LocalAction a=Session104TypedGraph.recoveredA1(m,edge);
  Session89Local.ModuleComparison c=transfer(m,m.localCarrierDescent.a1ComparisonInputs(),new Session89Local.ComparisonRequest(a,r.exterior),"LocalCarrierAtlas.a1-division-module-comparison",Session89Local.ModuleComparison.class);
  Session89Local.KrasnovPair k=transfer(m,m.localCarrierDescent.a1Comparisons(),c,op("krasnov"),Session89Local.KrasnovPair.class);ExteriorModuleFamily.SingletForms f=forms(m,r.exterior);ExteriorModuleFamily.ScalarYukawa s=scalars(m,r.exterior);
  LocalCarrierDescentTheory.InternalTheorem t=compose(m,new LocalCarrierDescentTheory.InternalTheoremRequest(c,k,f,s,r.halfSpin,g,null,null));return new Result(g,r,c,k,f,s,t);
 }
}
