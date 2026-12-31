package mathematics.jordan;
import algebra.concrete.*;import algebra.imp.Algebra;import mathematics.numbers.*;import java.util.*;import java.nio.file.*;import java.nio.charset.StandardCharsets;import org.junit.*;import org.junit.runners.MethodSorters;import static org.junit.Assert.*;import static mathematics.jordan.Session107ConstructionTest.*;

/** S115-only map controls. Inherited constructors initialize parents, not predecessor test cohorts. */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Session115TransportTest {
 static ConcreteMathematics m;static Session111SourceInteraction.Result equipped;
 static Session114SourcePairStandardModel.PairCore root;
 static Session115PairTransport.Arrow first,second,inverse;
 static Session115PairTransport.Composition composite,closed;
 static Session115SourceSectionArrow.Arrow sections;
 static List<RationalComplex[]> values,pulled;
 static RationalComplex[][] factorA,factorB,transportedAction;
 static List<List<RationalComplex[]>> split,pulledSplit;
 static <I,T>T run(Algebra<I> a,I q,String key,Class<T> t){return Session105TypedGraph.transfer(m,a,q,Session107TypedGraph.NODES.get(key).algebra,t);}
 @BeforeClass public static void parents()throws Exception{
  Session111SourceInteractionTest.parents();m=Session111SourceInteractionTest.m;equipped=Session111SourceInteractionTest.zero;
  Session112SourceFlag.Flag f=run(m.localCarrierDescent.session112.flagInputs,new Session112SourceFlag.Request(equipped.audit.target.parent.lift().generated().parents.comparison.parents.edge,Session112SourceFlag.Marking.PROJECTIVE_RAYS),"source-a1-flag-s112",Session112SourceFlag.Flag.class);
  root=run(m.localCarrierDescent.session114.pairInputs,new Session114SourcePairStandardModel.PairInput(equipped.parents.source,f),"source-pair-core-s114",Session114SourcePairStandardModel.PairCore.class);
 }
 static Session111SourceReduction.Result reduction(Session111SourceReduction.Request q){return run(m.localCarrierDescent.session111.reductionInputs,q,"source-reduction-s111",Session111SourceReduction.Result.class);}
 static Session115PairTransport.Arrow arrow(Session114SourcePairStandardModel.PairCore p,Session111SourceReduction.Result a){return run(m.localCarrierDescent.session115.pairInputs,new Session115PairTransport.Request(p,a),"source-pair-arrow-s115",Session115PairTransport.Arrow.class);}
 @Test public void aActualTransportedPairNativeAndAllSixSectorSquares(){
  Session111SourceReduction.Result r=reduction(new Session111SourceReduction.Request(equipped,Arrays.asList(new Session111SourceReduction.Step(0,4,Rational.of(1,3)))));
  first=arrow(root,r);
  Session111SourceReduction.Result s=reduction(new Session111SourceReduction.Request(r,Arrays.asList(new Session111SourceReduction.Step(4,6,Rational.of(1,2)))));
  second=arrow(first.target,s);
  assertSame(root,first.source);assertSame(root,first.target.parents.previous);assertSame(first.target,second.source);
  assertSame(r.frame,first.parents.sourceArrow.frame);assertSame(r,first.target.parents.flag.sourceArrow);
  assertFalse(first.target.plane().equals(root.plane()));assertFalse(Qi.equal(first.spin(),Qi.identity(16)));
  factorA=new RationalComplex[][]{{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}};factorB=Qi.identity(3);factorB[0][0]=Qi.I;factorB[1][1]=Qi.I.negate();
  transportedAction=first.transportAction(factorA,factorB);
  assertTrue(Qi.equal(Qi.mul(transportedAction,first.spin()),Qi.mul(first.spin(),root.exteriorAction(factorA,factorB))));
  for(Session115PairTransport.Arrow a:Arrays.asList(first,second)){
   assertTrue(Qi.equal(Qi.mul(a.target.fock(),a.adaptedSpin()),Qi.mul(a.spin(),a.source.fock())));
   assertTrue(Qi.equal(Qi.mul(a.nativeSpin(),a.source.nativeFock()),Qi.mul(a.target.nativeFock(),a.adaptedSpin())));
   assertTrue(Qi.equal(Qi.mul(a.target.centralSpin(),a.spin()),Qi.mul(a.spin(),a.source.centralSpin())));
   List<RationalComplex[][]> covectors=a.covectorSectors();
   for(int k=0;k<6;k++){
    assertTrue(Qi.equal(Qi.mul(a.inverseSectors().get(k),a.sectors().get(k)),Qi.identity(a.source.branches.get(k).dimension)));
    assertTrue(Qi.equal(covectors.get(k),Qi.transpose(a.inverseSectors().get(k))));
   }
  }
 }
 @Test public void bNoncommutingOrderedCompositionAndInverseHistory(){
  composite=run(m.localCarrierDescent.session115.compositionInputs,new Session115PairTransport.CompositionRequest(first,second),"source-pair-composition-s115",Session115PairTransport.Composition.class);
  assertFalse(Qi.equal(Qi.mul(first.spin(),second.spin()),composite.spin()));
  List<RationalComplex[][]> left=first.covectorSectors(),right=second.covectorSectors(),both=composite.covectorSectors();
  for(int k=0;k<both.size();k++)assertTrue(Qi.equal(both.get(k),Qi.mul(right.get(k),left.get(k))));
  Session111SourceReduction.Result back=reduction(new Session111SourceReduction.Request(second.parents.sourceArrow,Arrays.asList(new Session111SourceReduction.Step(4,6,Rational.of(-1,2)),new Session111SourceReduction.Step(0,4,Rational.of(-1,3)))));
  inverse=arrow(second.target,back);
  closed=run(m.localCarrierDescent.session115.compositionInputs,new Session115PairTransport.CompositionRequest(second,inverse),"source-pair-composition-s115",Session115PairTransport.Composition.class);
  assertTrue(Qi.equal(Qi.mul(inverse.spin(),composite.spin()),Qi.identity(16)));
  assertEquals(root.plane(),inverse.target.plane());
  assertTrue(Qi.equal(Qi.mul(inverse.target.fock(),Qi.mul(inverse.adaptedSpin(),composite.adaptedSpin())),root.fock()));
  assertTrue(Qi.equal(Qi.mul(closed.spin(),first.spin()),Qi.identity(16)));
 }
 @Test public void cRawContravariantSectionsAcrossDifferentActualPairs(){
  Session109SourceIncidence.Result i=run(m.localCarrierDescent.session109.incidenceInputs,new Session109SourceIncidence.Request(root.parents.flag.parents.edge.complex),"source-incidence-s109",Session109SourceIncidence.Result.class);
  Session109SourceMultiplicity.Cochains c=run(m.localCarrierDescent.session109.incidence,i,"source-spinors-s109",Session109SourceMultiplicity.Cochains.class);
  Session114SourceSections.Result from=run(m.localCarrierDescent.session114.sectionInputs,new Session114SourceSections.Request(c,root),"raw-source-sections-s114",Session114SourceSections.Result.class);
  Session114SourceSections.Result to=run(m.localCarrierDescent.session114.sectionInputs,new Session114SourceSections.Request(c,first.target),"raw-source-sections-s114",Session114SourceSections.Result.class);
  int[] id=new int[c.multiplicity];for(int j=0;j<id.length;j++)id[j]=j;
  Session109SourceMultiplicity.Restriction r=run(m.localCarrierDescent.session109.sourceRestrictionInputs,new Session109SourceMultiplicity.RestrictionRequest(c,c,id),"source-restriction-s109",Session109SourceMultiplicity.Restriction.class);
  sections=run(m.localCarrierDescent.session115.sectionInputs,new Session115SourceSectionArrow.Request(first,r,from,to),"raw-source-pair-pullback-s115",Session115SourceSectionArrow.Arrow.class);
  values=new ArrayList<>();for(int v=0;v<c.multiplicity;v++){RationalComplex[] x=Qi.zeros(16);for(int j=0;j<16;j++)x[j]=Qi.of(v-j,(v+2*j)%3);values.add(x);}
  split=to.split(values);pulled=sections.pullback(values);pulledSplit=sections.pullbackSectors(split);
  List<RationalComplex[]> back=from.reconstruct(pulledSplit);for(int v=0;v<c.multiplicity;v++)assertTrue(Qi.equal(pulled.get(v),back.get(v)));
  rejects(()->from.pullback(r,to,split),"SAME pair");
  rejects(()->new Session115SourceSectionArrow.Request(first,r,to,from),"actual endpoint");
 }
 @Test public void dActualParentImmutabilityAndNormalPublicDiscovery(){
  Session113GraphAssertions.assertRequiredGraph();assertSame(m.localCarrierDescent,m.localCarrierDescent.session115.owner);
  assertSame(m.localCarrierDescent.session115.pairArrows,m.initialize().getAlgebra(m.localCarrierDescent.session115.pairArrows.getAlgebraName()));
  assertTrue(m.algebras().indexOf(m.tannakianReconstruction)<m.algebras().indexOf(m.localCarrierDescent));
  rejects(()->new Session114SourcePairStandardModel.PairInput(equipped.parents.source,first.target.parents.flag),"rooted source flag");
  rejects(()->new Session115PairTransport.Request(root,second.parents.sourceArrow),"actual previous transported flag");
  rejects(()->new Session115PairTransport.CompositionRequest(first,first),"identical actual middle");
  rejects(()->run(m.localCarrierDescent.session115.pairInputs,first.parents,"source-pair-arrow-s115",Session113Action.Form.class),"wrong typed output");
  rejects(()->Session105TypedGraph.transfer(m,m.localCarrierDescent.session115.pairInputs,first.parents,"LocalCarrierAtlas.FULL_SOURCE_STRUCTURAL_SM",Session115PairTransport.Arrow.class),"unreachable");
  RationalComplex[][] cp=first.creatorCoordinates();cp[0][0]=Qi.of(999,0);assertFalse(Qi.equal(cp,first.creatorCoordinates()));
  List<RationalComplex[][]> ss=first.sectors();ss.get(0)[0][0]=Qi.of(999,0);assertFalse(Qi.equal(ss.get(0),first.sectors().get(0)));
  assertEquals(0,Session115PairTransport.Arrow.class.getConstructors().length);assertEquals(0,Session115PairTransport.Composition.class.getConstructors().length);assertEquals(0,Session115SourceSectionArrow.Arrow.class.getConstructors().length);
 }
 static Object mats(List<RationalComplex[][]> x){return Session113StructuralTest.matList(x);}
 static Object values(List<RationalComplex[]> x){List<Object> a=new ArrayList<>();for(RationalComplex[] v:x)a.add(complex(new RationalComplex[][]{v}));return a;}
 static Object pair(Session114SourcePairStandardModel.PairCore p){Map<String,Object> o=new LinkedHashMap<>();o.put("fock",complex(p.fock()));o.put("inverse",complex(p.inverse()));o.put("creator",complex(p.creatorFrame()));o.put("native_fock",complex(p.nativeFock()));o.put("plane",matrix(p.plane()));o.put("I",matrix(p.complexStructure()));o.put("central_spin",complex(p.centralSpin()));List<Object> bs=new ArrayList<>();for(Session114SourcePairStandardModel.Branch b:p.branches){Map<String,Object> v=new LinkedHashMap<>();v.put("degrees",Arrays.asList(b.eDegree,b.nDegree));v.put("inclusion",complex(b.inclusion()));v.put("projection",complex(b.projection()));bs.add(v);}o.put("branches",bs);return o;}
 static Object arrowExport(Session115PairTransport.Arrow a){Map<String,Object> o=new LinkedHashMap<>();List<Object> steps=new ArrayList<>();for(Session111SourceReduction.Step s:a.parents.sourceArrow.parents.steps)steps.add(Arrays.asList(s.a,s.b,s.parameter.toString()));o.put("steps",steps);o.put("source",pair(a.source));o.put("target",pair(a.target));o.put("spin",complex(a.spin()));o.put("inverse_spin",complex(a.inverseSpin()));o.put("vector",matrix(a.vector()));o.put("creator_coordinates",complex(a.creatorCoordinates()));o.put("adapted_spin",complex(a.adaptedSpin()));o.put("native_spin",complex(a.nativeSpin()));o.put("sectors",mats(a.sectors()));o.put("inverse_sectors",mats(a.inverseSectors()));return o;}
 @AfterClass public static void export()throws Exception{String dest=System.getProperty("s115.exports");if(dest==null||first==null||second==null||inverse==null||sections==null)return;Map<String,Object> o=new LinkedHashMap<>();o.put("arrows",Arrays.asList(arrowExport(first),arrowExport(second),arrowExport(inverse)));o.put("bridge",complex(root.parents.source.fockToMinus()));o.put("factor_a",complex(factorA));o.put("factor_b",complex(factorB));o.put("transported_action",complex(transportedAction));o.put("composite_spin",complex(composite.spin()));o.put("composite_creator",complex(composite.creatorCoordinates()));o.put("composite_adapted",complex(composite.adaptedSpin()));o.put("composite_sectors",mats(composite.sectors()));o.put("closed_spin",complex(closed.spin()));o.put("restriction",complex(sections.parents.restriction.multiplicityMap()));o.put("vertices",sections.parents.restriction.parents.vertices());o.put("values",values(values));o.put("pulled",values(pulled));List<Object> ss=new ArrayList<>(),pp=new ArrayList<>();for(List<RationalComplex[]> s:split)ss.add(values(s));for(List<RationalComplex[]> s:pulledSplit)pp.add(values(s));o.put("split",ss);o.put("pulled_split",pp);Path p=Paths.get(dest);Files.createDirectories(p);Files.write(p.resolve("S115_MAPS.json"),Session111TargetGradesTest.json(o).getBytes(StandardCharsets.UTF_8));}
}
