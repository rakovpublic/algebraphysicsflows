package mathematics.jordan;
import algebra.concrete.*;import algebra.imp.Algebra;import mathematics.numbers.*;import java.util.*;import java.util.function.*;import java.nio.file.*;import java.nio.charset.StandardCharsets;
import org.junit.*;import org.junit.runners.MethodSorters;import static org.junit.Assert.*;import static mathematics.jordan.Session107ConstructionTest.*;import static mathematics.jordan.Session115PairScalarExtension.Kind.*;
/** Second continuation only; predecessor parent initializer, never old @Test cohorts. */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Session115CoupledTransportTest {
 static ConcreteMathematics m;static Session115EquippedPairTail.Result one,two,three;
 static Session115PairScalarExtension.Suite s,t,u,secondK;static Session114ExactField.Field K,L;
 static Session114ExactField.Embedding eta,theta,total;static Session115SemilinearTail.Arrow alpha,beta;static Session115SemilinearTail.Path path;
 static final List<Object> cases=new ArrayList<>(),pathCases=new ArrayList<>();
 static <I,T>T run(Algebra<I> a,I q,String key,Class<T> c){return Session105TypedGraph.transfer(m,a,q,Session107TypedGraph.NODES.get(key).algebra,c);}
 @BeforeClass public static void parents()throws Exception{Session115ContinuationTest.parents();m=Session115ContinuationTest.m;}
 static Session115EquippedPairTail.Result tail(Session115EquippedPairTail.Result previous,int a,int b,Rational z){Session111SourceReduction.Request req=previous==null?new Session111SourceReduction.Request(Session115ContinuationTest.e,Arrays.asList(new Session111SourceReduction.Step(a,b,z))):new Session111SourceReduction.Request(previous.parents.pairArrow.parents.sourceArrow,Arrays.asList(new Session111SourceReduction.Step(a,b,z)));Session115PairTransport.Arrow ar=Session115ContinuationTest.arrow(previous==null?Session115ContinuationTest.cert.core:previous.targetPair,req);Session115EquippedPairTail.Request q=previous==null?new Session115EquippedPairTail.Request(Session115ContinuationTest.cert,Session115ContinuationTest.geometry,ar):new Session115EquippedPairTail.Request(previous,ar);return run(m.localCarrierDescent.session115.tailInputs,q,"equipped-pair-tail-s115",Session115EquippedPairTail.Result.class);}
 static Session114ExactField.Embedding embedding(Session115EquippedPairTail.Result at,Session114ExactField.Field a,Session114ExactField.Field b,boolean signed){List<Session114ExactField.Scalar> images=null;if(signed){images=new ArrayList<>();for(java.math.BigInteger g:a.generators())images.add(b.multiply(b.rational(Qi.of(-1,0)),b.root(new Rational(g,java.math.BigInteger.ONE))));}return Session114ExactField.construct(new Session114ExactField.Request(at.targetPair,a,b,images));}
 static Session115PairScalarExtension.Result scalar(Session115EquippedPairTail.Result at,Session114ExactField.Embedding e){return run(m.localCarrierDescent.session115.scalarInputs,new Session115PairScalarExtension.Request(at,e),"pair-map-scalar-extension-s115",Session115PairScalarExtension.Result.class);}
 static Session115SemilinearTail.Arrow arrow(Session115PairScalarExtension.Suite a,Session115PairScalarExtension.Suite b,Session114ExactField.Embedding e){return run(m.localCarrierDescent.session115.coupledInputs,new Session115SemilinearTail.Request(a,b,e),"coupled-tail-arrow-s115",Session115SemilinearTail.Arrow.class);}
 static Session115SemilinearTail.Path compose(Session115SemilinearTail.PathRequest q){return run(m.localCarrierDescent.session115.coupledPathInputs,q,"coupled-tail-path-s115",Session115SemilinearTail.Path.class);}
 static Session115PairScalarExtension.Vector vec(Session115PairScalarExtension.Suite q,Session115PairScalarExtension.Kind k,int seed){List<Session114ExactField.Scalar> entries=new ArrayList<>();for(int i=0;i<q.module(k).dimension;i++){Session114ExactField.Scalar c=q.field.rational(Qi.of(seed+i+1,(i+seed)%3));for(java.math.BigInteger g:q.field.generators())c=q.field.add(c,q.field.multiply(q.field.root(new Rational(g,java.math.BigInteger.ONE)),q.field.rational(Qi.of(1+i%2,(seed+i)%2))));entries.add(c);}return q.vector(k,entries);}
 static Object fv(Session115PairScalarExtension.Vector v){return Session115ContinuationTest.fv(v);}
 @Test public void aActualMixedEndpointsCanonicalRotorAndAllNamedModules(){
  one=tail(null,8,9,Rational.of(1,3));two=tail(one,0,1,Rational.of(1,2));three=tail(two,1,4,Rational.of(1,4));K=new Session114ExactField.Field(Arrays.asList(Rational.of(2)));L=new Session114ExactField.Field(Arrays.asList(Rational.of(2),Rational.of(3)));
  s=scalar(one,embedding(one,K,K,false)).source;eta=embedding(two,K,L,true);Session115PairScalarExtension.Result mid=scalar(two,eta);secondK=mid.source;t=mid.target;u=scalar(three,embedding(three,L,L,false)).target;theta=embedding(three,L,L,true);total=embedding(three,K,L,false);alpha=arrow(s,t,eta);beta=arrow(t,u,theta);
  assertSame(one,two.parents.previous);assertSame(t,alpha.parents.target);assertSame(t,beta.parents.source);assertFalse(Qi.equal(alpha.map(ADAPTED_EVEN),alpha.map(CONJUGATE_ADAPTED)));
  for(Session115SemilinearTail.Arrow a:Arrays.asList(alpha,beta)){
   List<RationalComplex[][]> gs=Session111SourceReduction.clifford();RationalComplex[][] T=a.map(CLIFFORD_SPINOR);assertTrue(Qi.equal(Session111SourceReduction.spinBlock(T),a.map(NATIVE_EVEN)));
   for(int j=0;j<10;j++)assertTrue(Qi.equal(Qi.mul(T,gs.get(j)),Qi.mul(Session111SourceInteraction.linear(gs,a.parents.target.tail.parents.pairArrow.vector().column(j)),T)));
   for(Session115PairScalarExtension.Kind k:Session115PairScalarExtension.Kind.values()){Session115PairScalarExtension.Vector v=vec(a.parents.source,k,1),w=a.apply(v);assertSame(a.parents.target.module(k),w.parent);}
  }
 }
 static void recordVector(Session115SemilinearTail.Arrow a,String name,Object input,Session115PairScalarExtension.Vector before,Session115PairScalarExtension.Vector after){Session115PairScalarExtension.Vector via=a.apply(before);assertTrue(a.parents.target.equal(via,after));Map<String,Object> c=new LinkedHashMap<>();c.put("arrow",a==alpha?0:1);c.put("name",name);c.put("input",input);c.put("source_output",fv(before));c.put("via",fv(via));c.put("target_output",fv(after));cases.add(c);}
 static void unary(Session115SemilinearTail.Arrow a,String name,Session115PairScalarExtension.Vector x,BiFunction<Session115PairScalarExtension.Suite,Session115PairScalarExtension.Vector,Session115PairScalarExtension.Vector> f){recordVector(a,name,fv(x),f.apply(a.parents.source,x),f.apply(a.parents.target,a.apply(x)));}
 @Test public void bFullTensorJMetricCliffordAndUnprojectedOperatorNaturality(){for(Session115SemilinearTail.Arrow ar:Arrays.asList(alpha,beta)){
  Session115PairScalarExtension.Suite q=ar.parents.source,r=ar.parents.target;Session115PairScalarExtension.Vector a=vec(q,ADAPTED_EVEN,1),b=vec(q,ADAPTED_EVEN,2),v=vec(q,CLIFFORD_VECTOR,3),psi=vec(q,CLIFFORD_SPINOR,4),x=vec(q,EQUIPPED,5),y=vec(q,EQUIPPED,6);
  unary(ar,"fock",a,(f,z)->f.fock(z));unary(ar,"inverse_fock",q.fock(a),(f,z)->f.inverseFock(z));unary(ar,"include",a,(f,z)->f.include(z));unary(ar,"project",x,(f,z)->f.project(z));unary(ar,"to_conjugate",a,(f,z)->f.toConjugate(z));unary(ar,"from_conjugate",q.toConjugate(a),(f,z)->f.fromConjugate(z));unary(ar,"partner_include",q.toConjugate(a),(f,z)->f.partnerInclude(z));unary(ar,"partner_retraction",x,(f,z)->f.partnerRetraction(z));unary(ar,"J",x,(f,z)->f.realStructure(z));unary(ar,"grading",x,(f,z)->f.grading(z));unary(ar,"creator",vec(q,CREATOR,7),(f,z)->f.creator(z));unary(ar,"compact_coordinates",q.creator(vec(q,CREATOR,7)),(f,z)->f.compactCoordinates(z));
  for(int k=0;k<6;k++){final int j=k;unary(ar,"sector_include_"+k,vec(q,Session115PairScalarExtension.Kind.values()[SECTOR0.ordinal()+k],2),(f,z)->f.includeSector(j,z));unary(ar,"sector_project_"+k,q.fock(a),(f,z)->f.projectSector(j,z));}
  Map<String,Object> inputs=new LinkedHashMap<>();inputs.put("v",fv(v));inputs.put("spinor",fv(psi));recordVector(ar,"clifford",inputs,q.clifford(v,psi),r.clifford(ar.apply(v),ar.apply(psi)));
  inputs=new LinkedHashMap<>();inputs.put("v",fv(v));inputs.put("spinor",fv(x));recordVector(ar,"amplitude",inputs,q.amplitude(v,x),r.amplitude(ar.apply(v),ar.apply(x)));
  Session114ExactField.Scalar z=q.field.add(q.field.root(Rational.of(2)),q.field.rational(Qi.I));inputs=new LinkedHashMap<>(inputs);inputs.put("y",complex(new RationalComplex[][]{z.coefficients()}));recordVector(ar,"real_operator",inputs,q.realOperator(v,z,x),r.realOperator(ar.apply(v),ar.parents.embedding.apply(z),ar.apply(x)));
  assertTrue(q.equal(x,q.add(q.include(q.project(x)),q.partnerInclude(q.partnerRetraction(x)))));assertTrue(q.equal(a,q.fromConjugate(q.toConjugate(a))));assertTrue(q.equal(q.realStructure(q.include(a)),q.partnerInclude(q.toConjugate(a))));
  Session114ExactField.Scalar pol=q.polarization(v,a,b),metric=q.metric(x,y),pt=r.polarization(ar.apply(v),ar.apply(a),ar.apply(b)),mt=r.metric(ar.apply(x),ar.apply(y));assertTrue(r.field.equal(ar.parents.embedding.apply(pol),pt));assertTrue(r.field.equal(ar.parents.embedding.apply(metric),mt));Map<String,Object> c=new LinkedHashMap<>();c.put("arrow",ar==alpha?0:1);c.put("name","scalar_tensors");c.put("v",fv(v));c.put("a",fv(a));c.put("b",fv(b));c.put("x",fv(x));c.put("y",fv(y));c.put("source_polarization",complex(new RationalComplex[][]{pol.coefficients()}));c.put("target_polarization",complex(new RationalComplex[][]{pt.coefficients()}));c.put("source_metric",complex(new RationalComplex[][]{metric.coefficients()}));c.put("target_metric",complex(new RationalComplex[][]{mt.coefficients()}));cases.add(c);
  assertTrue(r.equal(ar.apply(q.scale(z,x)),r.scale(ar.parents.embedding.apply(z),ar.apply(x))));assertTrue(r.equal(ar.apply(q.add(x,y)),r.add(ar.apply(x),ar.apply(y))));
  Session115PairScalarExtension.Vector rv=q.realVectorPart(v),iv=q.imaginaryVectorPart(v);assertTrue(q.isRealVector(rv)&&q.isRealVector(iv));assertFalse(q.isRealVector(v));assertTrue(q.equal(v,q.add(rv,q.scale(q.field.rational(Qi.I),iv))));assertTrue(r.equal(ar.apply(rv),r.realVectorPart(ar.apply(v))));assertTrue(r.equal(ar.apply(iv),r.imaginaryVectorPart(ar.apply(v))));
  Session115PairScalarExtension.Vector split=q.add(q.realOperator(rv,z,x),q.realOperator(iv,q.field.multiply(q.field.rational(Qi.I),z),x));assertTrue(q.equal(split,q.realOperator(v,z,x)));Session114ExactField.Scalar tz=ar.parents.embedding.apply(z);Session115PairScalarExtension.Vector targetSplit=r.add(r.realOperator(ar.apply(rv),tz,ar.apply(x)),r.realOperator(ar.apply(iv),r.field.multiply(r.field.rational(Qi.I),tz),ar.apply(x)));inputs=new LinkedHashMap<>();inputs.put("v",fv(v));inputs.put("spinor",fv(x));inputs.put("y",complex(new RationalComplex[][]{z.coefficients()}));inputs.put("real_part",fv(rv));inputs.put("imaginary_part",fv(iv));recordVector(ar,"complex_vector_split",inputs,split,targetSplit);
  RationalComplex[][] V=ar.map(CLIFFORD_VECTOR);assertTrue(Qi.equal(Qi.mul(Session107FluctuationMap.realMatrix(r.tail.sourceQuotient()),V),Session107FluctuationMap.realMatrix(q.tail.sourceQuotient())));assertTrue(Qi.equal(Qi.mul(r.tail.hMap(),V),q.tail.hMap()));
 }}
 @Test public void cOrderedPathsIdentityAndSourceFieldInterchange(){
  path=compose(new Session115SemilinearTail.PathRequest(Arrays.asList(alpha,beta),total));Session115SemilinearTail.Path left=compose(new Session115SemilinearTail.PathRequest(Arrays.asList(alpha),eta)),right=compose(new Session115SemilinearTail.PathRequest(Arrays.asList(beta),theta)),joined=compose(new Session115SemilinearTail.PathRequest(left,right,total));
  Session115SemilinearTail.Path idS=compose(new Session115SemilinearTail.PathRequest(s,embedding(one,K,K,false))),idU=compose(new Session115SemilinearTail.PathRequest(u,embedding(three,L,L,false)));Session115SemilinearTail.Path leftUnit=compose(new Session115SemilinearTail.PathRequest(idS,path,total)),rightUnit=compose(new Session115SemilinearTail.PathRequest(path,idU,total));assertSame(s,path.source);assertSame(u,path.target);
  Session115PairScalarExtension.Suite firstL=scalar(one,embedding(one,K,L,true)).target;Session115SemilinearTail.Arrow fieldBefore=arrow(s,firstL,embedding(one,K,L,true)),spinAfter=arrow(firstL,t,embedding(two,L,L,false)),spinBefore=arrow(s,secondK,embedding(two,K,K,false)),fieldAfter=arrow(secondK,t,eta);Session115SemilinearTail.Path before=compose(new Session115SemilinearTail.PathRequest(Arrays.asList(fieldBefore,spinAfter),eta)),after=compose(new Session115SemilinearTail.PathRequest(Arrays.asList(spinBefore,fieldAfter),eta));
  assertFalse(Qi.equal(Qi.mul(alpha.map(EQUIPPED),beta.map(EQUIPPED)),path.map(EQUIPPED)));
  for(Session115PairScalarExtension.Kind k:Session115PairScalarExtension.Kind.values()){
   Session115PairScalarExtension.Vector x=vec(s,k,3),ordered=beta.apply(alpha.apply(x));assertTrue(u.equal(ordered,path.apply(x)));assertTrue(u.equal(ordered,joined.apply(x)));assertTrue(u.equal(ordered,leftUnit.apply(x)));assertTrue(u.equal(ordered,rightUnit.apply(x)));assertTrue(s.equal(x,idS.apply(x)));assertTrue(t.equal(alpha.apply(x),before.apply(x)));assertTrue(t.equal(alpha.apply(x),after.apply(x)));assertTrue(Qi.equal(path.map(k),Qi.mul(beta.map(k),alpha.map(k))));
   Map<String,Object> o=new LinkedHashMap<>();o.put("kind",k.name());o.put("input",fv(x));o.put("ordered",fv(ordered));o.put("path",fv(path.apply(x)));o.put("joined",fv(joined.apply(x)));o.put("identity",fv(idS.apply(x)));o.put("left_unit",fv(leftUnit.apply(x)));o.put("right_unit",fv(rightUnit.apply(x)));o.put("direct",fv(alpha.apply(x)));o.put("field_then_spin",fv(before.apply(x)));o.put("spin_then_field",fv(after.apply(x)));pathCases.add(o);
  }
 }
 @Test public void dActualParentsRejectionsImmutabilityAndNormalDiscovery(){
  Session113GraphAssertions.assertRequiredGraph();assertSame(m.localCarrierDescent,m.localCarrierDescent.session115.owner);assertSame(m.localCarrierDescent.session115.coupledArrows,m.initialize().getAlgebra(m.localCarrierDescent.session115.coupledArrows.getAlgebraName()));
  rejects(()->new Session115SemilinearTail.Request(s,u,total),"ACTUAL preceding or identical");rejects(()->new Session115SemilinearTail.Request(s,t,embedding(one,K,L,true)),"same ACTUAL coupled field");
  Session115PairScalarExtension.Suite cloneS=scalar(one,embedding(one,K,K,false)).source,cloneT=scalar(two,eta).target;rejects(()->alpha.apply(vec(cloneS,EQUIPPED,1)),"same ACTUAL source suite");Session115SemilinearTail.Arrow wrongMiddle=arrow(cloneT,u,theta);rejects(()->new Session115SemilinearTail.PathRequest(Arrays.asList(alpha,wrongMiddle),total),"identical ACTUAL middle");rejects(()->new Session115SemilinearTail.PathRequest(Arrays.asList(alpha,beta),embedding(three,K,L,true)),"ordered composite embedding agrees");rejects(()->new Session115SemilinearTail.PathRequest(u,theta),"ordered composite embedding agrees");rejects(()->new Session115SemilinearTail.PathRequest(Arrays.asList(beta,alpha),total),"identical ACTUAL middle");
  rejects(()->t.realStructure(alpha.apply(vec(s,CLIFFORD_SPINOR,1))),"same ACTUAL typed module");rejects(()->s.realVectorPart(vec(s,EQUIPPED,1)),"same ACTUAL typed module");rejects(()->s.partnerInclude(vec(s,ADAPTED_EVEN,1)),"same ACTUAL typed module");assertTrue(s.equal(s.partner(vec(s,ADAPTED_EVEN,1)),s.partnerInclude(s.toConjugate(s.conjugate(vec(s,ADAPTED_EVEN,1))))));RationalComplex[][] cp=alpha.map(EQUIPPED);cp[0][0]=Qi.of(999,0);assertFalse(Qi.equal(cp,alpha.map(EQUIPPED)));RationalComplex[][] full=two.parents.pairArrow.parents.sourceArrow.incomingCliffordSpin();full[0][0]=Qi.of(999,0);assertFalse(Qi.equal(full,two.parents.pairArrow.parents.sourceArrow.incomingCliffordSpin()));
  rejects(()->run(m.localCarrierDescent.session115.coupledInputs,alpha.parents,"coupled-tail-arrow-s115",Session113Action.Form.class),"wrong typed output");assertEquals(0,Session115SemilinearTail.Arrow.class.getConstructors().length);assertEquals(0,Session115SemilinearTail.Path.class.getConstructors().length);
 }
 @Test public void eAlgebraicDualInActualEquippedPartner() throws Exception {
  List<Object> evidence=new ArrayList<>();
  for(Session115EquippedPairTail.Result current:Arrays.asList(two,three)){
   Session115EquippedPairTail.Result previous=current.parents.previous;
   RationalComplex[][] M=current.parents.pairArrow.adaptedSpin(), D=Qi.transpose(Session107Effective.inverse(M));
   RationalComplex[][] P=current.parents.pairArrow.parents.sourceArrow.incomingPhysical();
   RationalComplex[][] I=current.inclusion(), F=current.equippedCovectorInclusion();
   RationalComplex[][] h=Qi.mul(Qi.adjoint(I),Qi.mul(current.frame.metric(),I));
   assertSame(previous.targetPair,current.parents.pairArrow.source);
   assertTrue(Qi.equal(Qi.mul(F,D),Qi.mul(P,previous.equippedCovectorInclusion())));
   assertTrue(Qi.equal(Qi.mul(current.partnerProjection(),Qi.mul(F,Qi.transpose(h))),Qi.identity(h.length)));
   List<RationalComplex[][]> left=current.frame.left(),right=current.frame.right(),restrictions=new ArrayList<>();
   for(int k=0;k<left.size();k++){
    RationalComplex[][] onPair=Qi.mul(current.projection(),Qi.mul(left.get(k),I));
    assertTrue(Qi.equal(Qi.mul(left.get(k),I),Qi.mul(I,onPair)));
    assertTrue(Qi.equal(Qi.mul(right.get(k),F),Qi.mul(F,Qi.transpose(onPair))));
    restrictions.add(onPair);
   }
   Map<String,Object> row=new LinkedHashMap<>();row.put("G",complex(current.frame.metric()));row.put("I",complex(I));
   row.put("J",complex(current.frame.realStructure()));row.put("F",complex(F));row.put("oldF",complex(previous.equippedCovectorInclusion()));
   row.put("P",complex(P));row.put("M",complex(M));row.put("A",mats(restrictions));row.put("R",mats(right));evidence.add(row);
  }
  String output=System.getProperty("s129.export");
  if(output!=null)Files.writeString(Paths.get(output),Session111TargetGradesTest.json(evidence),StandardCharsets.UTF_8);
 }
 @Test public void fDistinguishRepresentedWeakLeftAndOpposite() throws Exception {
  List<Object> evidence=new ArrayList<>();Session115EquippedPairTail.WeakActions previous=null;
  var weak=Session115ContinuationTest.cert.interaction.audit.target.parent.lift().exterior().parents.weak.action;
  var field=Session94Field.fromRadicands(weak.radicands());
  List<RationalComplex[][]> generators=new ArrayList<>();for(var x:weak.matrices())generators.add(Session107Operator.gaussian(field,x));
  var basis=new mathematics.representation.Echelon(2*weak.dimension*weak.dimension);
  for(var x:generators)assertTrue(basis.add(Qi.flattenRealified(x)));
  for(var endpoint:Arrays.asList(one,two,three)){
   var w=endpoint.weakActions();assertSame(endpoint,w.parent);
   var l=w.left();var r=w.opposite();var g=w.jFixed();var J=endpoint.frame.realStructure();
   var P=endpoint.parents.pairArrow.parents.sourceArrow.incomingPhysical();
   for(int i=0;i<l.size();i++){
    assertFalse(Qi.isZero(l.get(i)));assertFalse(Qi.isZero(r.get(i)));
    assertTrue(Qi.equal(Session107Operator.realConjugate(J,g.get(i)),g.get(i)));
    assertFalse(Qi.equal(Session107Operator.realConjugate(J,Qi.add(l.get(i),r.get(i))),Qi.add(l.get(i),r.get(i))));
    for(int j=0;j<l.size();j++){
     assertTrue(Qi.isZero(Qi.mul(l.get(i),r.get(j))));
     Rational[] c=basis.coordinates(Qi.flattenRealified(Qi.commutator(generators.get(i),generators.get(j))));assertNotNull(c);
     var v=new mathematics.linear.RationalVector(c);
     assertTrue(Qi.equal(Qi.commutator(l.get(i),l.get(j)),Session111SourceInteraction.linear(l,v)));
     assertTrue(Qi.equal(Qi.commutator(r.get(i),r.get(j)),Qi.scale(Session111SourceInteraction.linear(r,v),Qi.of(-1,0))));
     assertTrue(Qi.equal(Qi.commutator(g.get(i),g.get(j)),Session111SourceInteraction.linear(g,v)));
    }
    if(previous!=null){
     assertTrue(Qi.equal(Qi.mul(l.get(i),P),Qi.mul(P,previous.left().get(i))));
     assertTrue(Qi.equal(Qi.mul(r.get(i),P),Qi.mul(P,previous.opposite().get(i))));
    }
   }
   Map<String,Object> e=new LinkedHashMap<>();e.put("small",mats(generators));e.put("left",mats(l));e.put("opposite",mats(r));e.put("fixed",mats(g));
   e.put("J",complex(J));e.put("P",complex(P));e.put("leftSupport",complex(w.leftSupport()));e.put("rightSupport",complex(w.rightSupport()));evidence.add(e);previous=w;
  }
  String output=System.getProperty("s129.weakExport");
  if(output!=null)Files.writeString(Paths.get(output),Session111TargetGradesTest.json(evidence),StandardCharsets.UTF_8);
 }
 static Object mats(List<RationalComplex[][]> x){return Session113StructuralTest.matList(x);}
 static Object suite(Session115PairScalarExtension.Suite q){Map<String,Object> o=new LinkedHashMap<>();o.put("pair",Session115TransportTest.pair(q.tail.targetPair));o.put("G",complex(q.tail.frame.metric()));o.put("J",complex(q.tail.frame.realStructure()));o.put("Gamma",complex(q.tail.frame.grading()));o.put("M",complex(q.tail.projection()));o.put("R",complex(q.tail.inclusion()));o.put("MR",complex(q.tail.partnerProjection()));o.put("RR",complex(q.tail.partnerInclusion()));o.put("beta",mats(q.tail.polarizations()));o.put("amplitudes",mats(q.tail.amplitudes()));o.put("Q",matrix(q.tail.sourceQuotient()));o.put("h",complex(q.tail.hMap()));o.put("generators",q.field.generators());return o;}
 static Object arrowData(Session115SemilinearTail.Arrow a){Map<String,Object> o=new LinkedHashMap<>();o.put("source",suite(a.parents.source));o.put("target",suite(a.parents.target));Map<String,Object> maps=new LinkedHashMap<>();for(Session115PairScalarExtension.Kind k:Session115PairScalarExtension.Kind.values())maps.put(k.name(),complex(a.map(k)));o.put("maps",maps);List<Object> steps=new ArrayList<>();for(Session111SourceReduction.Step z:a.parents.target.tail.parents.pairArrow.parents.sourceArrow.parents.steps)steps.add(Arrays.asList(z.a,z.b,z.parameter.toString()));o.put("steps",steps);List<Object> images=new ArrayList<>();for(Session114ExactField.Scalar z:a.parents.embedding.basisImages())images.add(complex(new RationalComplex[][]{z.coefficients()}));o.put("embedding_images",images);return o;}
 @AfterClass public static void export()throws Exception{String dest=System.getProperty("s115d.exports");if(dest==null||path==null)return;Map<String,Object> o=new LinkedHashMap<>();o.put("arrows",Arrays.asList(arrowData(alpha),arrowData(beta)));o.put("naturality_cases",cases);o.put("path_cases",pathCases);Map<String,Object> maps=new LinkedHashMap<>();for(Session115PairScalarExtension.Kind k:Session115PairScalarExtension.Kind.values())maps.put(k.name(),complex(path.map(k)));o.put("path_maps",maps);Path d=Paths.get(dest);Files.createDirectories(d);Files.write(d.resolve("S115_COUPLED_MAPS.json"),Session111TargetGradesTest.json(o).getBytes(StandardCharsets.UTF_8));}
}
