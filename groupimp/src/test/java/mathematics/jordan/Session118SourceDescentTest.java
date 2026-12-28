package mathematics.jordan;
import algebra.concrete.*;
import algebra.imp.Algebra;
import mathematics.numbers.*;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.*;
import org.junit.runners.MethodSorters;
import static org.junit.Assert.*;
import static mathematics.jordan.Session118SourceDescent.*;
import static mathematics.jordan.Session117FoldDescent.SpinStructure.*;

/** One fresh shared normal-owner route. No inherited @Test/checker/main or E7 constructor. */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Session118SourceDescentTest {
 static ConcreteMathematics m;static CCDRSession118Operations.Structural owner;
 static Session109SourceMultiplicity.Cochains triangle,line,refined;
 static Session113Lorentz.Weyl weyl;
 static Session117FoldDescent.Result ft,fl,fr;
 static Result first,second,composite;static Session110Normal.Bundle normal;static TangentCore tangent;static Session114SourceSections.Result sectors;
 static final Map<String,Object> output=new LinkedHashMap<>();
 static <I,T>T run(Algebra<I> a,I q,String key,Class<T> t){Session100TypedGraph.Node n=Session107TypedGraph.NODES.get(key);assertNotNull(n);return Session105TypedGraph.transfer(m,a,q,n.algebra,t);}
 static void eq(RationalComplex[][] a,RationalComplex[][] b){assertTrue(Qi.equal(a,b));}
 static void reject(Runnable r){try{r.run();fail("actual parent/domain rejection required");}catch(mathematics.core.MathFailure|IllegalArgumentException e){}}
 static Object mat(RationalComplex[][] a){Map<String,Object> v=new LinkedHashMap<>();v.put("rows",a.length);v.put("columns",a.length==0?0:a[0].length);List<Object> rows=new ArrayList<>();for(RationalComplex[] row:a){List<Object> cells=new ArrayList<>();for(RationalComplex z:row)cells.add(Arrays.asList(z.real.toString(),z.imaginary.toString()));rows.add(cells);}v.put("entries",rows);return v;}
 static Object tensors(RationalComplex[][][] a){List<Object> v=new ArrayList<>();for(RationalComplex[][] b:a)v.add(mat(b));return v;}
 static RationalComplex[][] matrix(int r,int c,int seed){RationalComplex[][] a=Qi.zero(r,c);for(int i=0;i<r;i++)for(int j=0;j<c;j++)a[i][j]=Qi.of((seed+2*i+j)%7-3,(seed+i-2*j)%5);return a;}
 static RationalComplex[][][] coordinates(int spin,int n,int seed){RationalComplex[][][] a=new RationalComplex[spin][][];for(int s=0;s<spin;s++)a[s]=matrix(16,n,seed+s);return a;}
 static Session109SourceMultiplicity.Cochains source(int ci){Session109SourceIncidence.Result p=run(m.localCarrierDescent.session109.incidenceInputs,new Session109SourceIncidence.Request(ci),"source-incidence-s109",Session109SourceIncidence.Result.class);return run(m.localCarrierDescent.session109.incidence,p,"source-spinors-s109",Session109SourceMultiplicity.Cochains.class);}
 static Session117FoldDescent.Result fold(Session109SourceMultiplicity.Cochains c,Session117FoldDescent.SpinStructure t){return run(m.localCarrierDescent.session115.session116.session117.foldInputs,new Session117FoldDescent.Request(c,weyl,t,-1,Rational.of(3,2)),"source-fold-mode-descent-s117",Session117FoldDescent.Result.class);}
 static Session109SourceMultiplicity.Restriction arrow(Session109SourceMultiplicity.Cochains a,Session109SourceMultiplicity.Cochains b,int... vertices){return run(m.localCarrierDescent.session109.sourceRestrictionInputs,new Session109SourceMultiplicity.RestrictionRequest(a,b,vertices),"source-restriction-s109",Session109SourceMultiplicity.Restriction.class);}
 static Result construct(Session109SourceMultiplicity.Restriction a,Session117FoldDescent.Result f,Session117FoldDescent.Result t){Session110Polarization.Result p=run(m.localCarrierDescent.session109.incidence,a.parents.from.parent,"polarization-s110",Session110Polarization.Result.class);return run(owner.inputs,new Request(a,f,t,p),"source-image-interaction-s118",Result.class);}
 @BeforeClass public static void parents()throws Exception{
  // Bare prerequisite fixture only, including its disclosed inherited native tensor checks.
  Session115ContinuationTest.parents();m=Session115ContinuationTest.m;owner=m.localCarrierDescent.session115.session116.session117.session118;
  triangle=source(12);line=source(0);refined=source(6);
  weyl=run(m.localCarrierDescent.session113.weylInputs,new Session113Lorentz.Request((Session107Operator.Frozen)Session115ContinuationTest.e.audit.target.parent.lift(),new Session113Lorentz.Background("M","g(+---)","o","t","P_Spin")),"lorentz-weyl-dictionary-s113",Session113Lorentz.Weyl.class);
  ft=fold(triangle,PERIODIC);fl=fold(line,PERIODIC);fr=fold(refined,PERIODIC);
  first=construct(arrow(triangle,line,0,1,2),ft,fl);second=construct(arrow(line,refined,0,2,4,6),fl,fr);composite=first.then(second);
  sectors=run(m.localCarrierDescent.session114.sectionInputs,new Session114SourceSections.Request(triangle,Session115ContinuationTest.cert.core),"raw-source-sections-s114",Session114SourceSections.Result.class);
  normal=run(m.localCarrierDescent.session110.polarizations,first.parents.polarization,"normal-bundle-s110",Session110Normal.Bundle.class);
  tangent=run(owner.tangentInputs,new TangentRequest(first,normal),"source-tangent-family-core-s118",TangentCore.class);
 }
 static Map<String,Object> record(Result r){Map<String,Object> a=new LinkedHashMap<>();a.put("source",r.sourceVertices);a.put("target",r.targetVertices);a.put("f",r.parents.arrow.parents.vertices());a.put("support",r.support());a.put("fibre",r.fibre());a.put("sizes",r.fibreSizes());a.put("d",r.factorDimension);a.put("Q",mat(r.quotient()));a.put("E",mat(r.extension()));a.put("I",mat(r.inclusion()));a.put("R",mat(r.retraction()));a.put("D",mat(r.constraint()));a.put("pullback",mat(r.parents.arrow.multiplicityMap()));return a;}
 @Test public void aActualSourceIdealImageConstraintAndOrderedComposition(){
  List<Object> cases=new ArrayList<>();for(Result r:Arrays.asList(first,second,composite)){
   int d=r.factorDimension;eq(Qi.mul(r.quotient(),r.extension()),Qi.identity(d));eq(Qi.mul(r.retraction(),r.inclusion()),Qi.identity(d));eq(Qi.mul(r.inclusion(),r.quotient()),r.parents.arrow.multiplicityMap());eq(Qi.mul(r.constraint(),r.inclusion()),Qi.zero(r.sourceVertices,d));eq(Qi.mul(r.constraint(),r.constraint()),r.constraint());
   // These released labels are distinct: no nontrivial physical constraint is manufactured.
   assertEquals(r.sourceVertices,d);assertTrue(Qi.isZero(r.constraint()));assertEquals(10*d,r.coefficientRank);assertEquals(0,r.coefficientKernelDimension);
   RationalComplex[][] c=matrix(16,d,2);eq(c,r.inverse(r.evaluate(c)));RationalComplex[][] raw=matrix(16,r.targetVertices,5);eq(r.parents.arrow.parents.from.coordinates(r.parents.arrow.pullback(r.parents.arrow.parents.to.reconstruct(raw))),r.parents.arrow.parents.from.coordinates(r.pullback(r.parents.arrow.parents.to.reconstruct(raw))));
   RationalComplex[] u=Qi.column(matrix(r.sourceVertices,1,3),0),v=Qi.column(matrix(r.sourceVertices,1,7),0);assertTrue(Qi.isZero(r.multiplicationDefect(u,v)));cases.add(record(r));
  }
  eq(composite.parents.arrow.multiplicityMap(),Qi.mul(first.parents.arrow.multiplicityMap(),second.parents.arrow.multiplicityMap()));
  RationalComplex[][] raw=matrix(16,refined.multiplicity,4);eq(triangle.coordinates(composite.pullback(refined.reconstruct(raw))),triangle.coordinates(first.pullback(second.pullback(refined.reconstruct(raw)))));
  // Nonzero discarded-vertex ideal witness: quotient zero does not mean raw interaction zero.
  RationalComplex[] discarded=Qi.unit(first.targetVertices,3);assertTrue(Qi.isZero(first.quotient(discarded)));assertFalse(Qi.isZero(discarded));
  output.put("arrows",cases);
 }
 @Test public void bSameSourceZeroEvaluationSixSectorsAndAntiperiodicDomain(){
  RationalComplex[][][] c=coordinates(ft.zeroSpinDimension(),first.factorDimension,11);Session117FoldDescent.Mode x=first.includeZero(c);RationalComplex[][][] back=first.extractZero(x);for(int s=0;s<c.length;s++)eq(c[s],back[s]);assertTrue(ft.equal(x,first.includeZero(back)));
  List<List<List<RationalComplex[]>>> split=first.splitZero(sectors,x);for(int s=0;s<split.size();s++)eq(ft.extractZero(x)[s],triangle.coordinates(sectors.reconstruct(split.get(s))));
  List<Object> branches=new ArrayList<>();for(Session114SourcePairStandardModel.Branch b:sectors.parents.pair.branches){Map<String,Object> e=new LinkedHashMap<>();e.put("J",mat(b.inclusion()));e.put("p",mat(b.projection()));branches.add(e);}
  Result anti=construct(first.parents.arrow,fold(triangle,ANTIPERIODIC),fold(line,ANTIPERIODIC));Session117FoldDescent.Mode empty=anti.includeZero(new RationalComplex[0][][]);assertEquals(0,anti.extractZero(empty).length);for(RationalComplex[][] a:anti.coefficients(matrix(triangle.multiplicity,10,3)).oddBlocks())assertEquals(0,a.length);
  output.put("factor_coordinates",tensors(c));output.put("included_coordinates",tensors(ft.extractZero(x)));output.put("branches",branches);output.put("spin_form",mat(ft.polarization(first.parents.polarization).spinForm()));
 }
 @Test public void cActualOddCoefficientImageFullBlocksAndBilinearVariance(){
  RationalComplex[][] dual=matrix(first.sourceVertices,10,9);Coefficients c=first.coefficients(dual);eq(Qi.mul(Qi.transpose(first.inclusion()),dual),c.reduced());List<Object> ys=new ArrayList<>(),blocks=new ArrayList<>();for(int a=0;a<10;a++){RationalComplex[][] y=c.familyMatrix(a);eq(y,Qi.mul(Qi.transpose(first.inclusion()),Qi.mul(diagonal(Qi.column(dual,a)),first.inclusion())));ys.add(mat(y));}for(RationalComplex[][] b:c.oddBlocks()){eq(b,Qi.scale(Qi.transpose(b),Qi.of(-1,0)));blocks.add(mat(b));}
  RationalComplex[][][] x=coordinates(ft.zeroSpinDimension(),first.factorDimension,3),y=coordinates(ft.zeroSpinDimension(),first.factorDimension,8);RationalComplex value=c.value(x,y);assertEquals(value,c.value(y,x).negate());
  RationalComplex raw=Qi.ZERO;List<RationalComplex[][]> nativeB=first.parents.polarization.tensor.coefficients();RationalComplex[][] spin=ft.polarization(first.parents.polarization).spinForm();RationalComplex[][][] xx=ft.extractZero(first.includeZero(x)),yy=ft.extractZero(first.includeZero(y));for(int v=0;v<first.sourceVertices;v++)for(int a=0;a<10;a++)for(int r=0;r<x.length;r++)for(int s=0;s<y.length;s++)if(!Qi.isZero(spin[r][s]))for(int i=0;i<16;i++)for(int j=0;j<16;j++)if(!Qi.isZero(nativeB.get(a)[i][j]))raw=raw.add(dual[v][a].multiply(spin[r][s]).multiply(nativeB.get(a)[i][j]).multiply(xx[r][i][v]).multiply(yy[s][j][v]));assertEquals(raw,value);
  // Dual map of ordered actual source pullbacks; no assumed physical integration weights.
  RationalComplex[][] all=matrix(triangle.multiplicity,10,5);eq(Qi.mul(Qi.transpose(composite.parents.arrow.multiplicityMap()),all),Qi.mul(Qi.transpose(second.parents.arrow.multiplicityMap()),Qi.mul(Qi.transpose(first.parents.arrow.multiplicityMap()),all)));
  output.put("dual",mat(dual));output.put("reduced_dual",mat(c.reduced()));output.put("family_coefficients",ys);output.put("odd_blocks",blocks);output.put("x",tensors(x));output.put("y",tensors(y));output.put("value",Arrays.asList(value.real.toString(),value.imaginary.toString()));
 }
 @Test public void cPureTangentActualConstraintAndMaximalCompleteFactor(){
  int n=first.sourceVertices,d=first.factorDimension;eq(Qi.mul(tangent.scalarConstraint(),tangent.scalarInverse()),Qi.identity(n));eq(tangent.reducedConstraint(),Qi.mul(tangent.scalarConstraint(),first.inclusion()));eq(Qi.mul(tangent.leftInverse(),tangent.reducedConstraint()),Qi.identity(d));assertEquals(0,tangent.coreDimension);eq(Qi.mul(tangent.reducedConstraint(),tangent.coreInclusion()),Qi.zero(n,0));
  List<Object> points=new ArrayList<>(),derivatives=new ArrayList<>(),goodValues=new ArrayList<>(),badValues=new ArrayList<>();int[] aa=tangent.vectorRows(),ii=tangent.spinColumns(),jj=tangent.inputColumns();
  for(int v=0;v<n;v++){
   RationalComplex[][] good=tangent.tangentWitness(v),bad=tangent.matrixUnitWitness(v),e=Qi.zero(16,16);e[ii[v]][jj[v]]=Qi.ONE;eq(bad,Qi.mul(e,good));
   RationalComplex[][] gv=Qi.columns(tangent.normalValues(good),10),bv=Qi.columns(tangent.normalValues(bad),10);assertTrue(Qi.isZero(gv));assertFalse(Qi.isZero(bv));assertEquals(bv[aa[v]][v],tangent.scalarConstraint()[v][v].multiply(normal.vertices.get(v).parents.point()[jj[v]]));
   points.add(mat(Qi.columns(Collections.singletonList(normal.vertices.get(v).parents.point()),16)));derivatives.add(mat(normal.vertices.get(v).differential()));goodValues.add(mat(gv));badValues.add(mat(bv));
  }
  Map<String,Object> q=new LinkedHashMap<>();q.put("points",points);q.put("derivatives",derivatives);q.put("vector_rows",aa.clone());q.put("spin_columns",ii.clone());q.put("input_columns",jj.clone());q.put("C",mat(tangent.scalarConstraint()));q.put("C_inverse",mat(tangent.scalarInverse()));q.put("reduced",mat(tangent.reducedConstraint()));q.put("left_inverse",mat(tangent.leftInverse()));q.put("core",mat(tangent.coreInclusion()));q.put("good_values",goodValues);q.put("bad_values",badValues);output.put("tangent_core",q);
  List<Object> sectorRecords=new ArrayList<>();RationalComplex[][] common=Qi.identity(d);
  for(int b=0;b<sectors.parents.pair.branches.size();b++){
   SectorCore sc=tangent.sectorCore(sectors,b);Session114SourcePairStandardModel.Branch br=sectors.parents.pair.branches.get(b);RationalComplex[][] k=sc.inclusion(),coords=matrix(br.dimension,sc.factorDimension,17+b);List<RationalComplex[]> admitted=sc.evaluate(coords);eq(coords,sc.inverse(admitted));assertTrue(Qi.isZero(Qi.columns(normal.evaluate(admitted),10)));eq(Qi.mul(sc.constraint(),k),Qi.zero(n,sc.factorDimension));if(sc.factorDimension==0)common=Qi.zero(d,d);else{eq(Qi.mul(Qi.transpose(k),k),Qi.identity(sc.factorDimension));common=Qi.mul(common,Qi.mul(k,Qi.transpose(k)));}
   Map<String,Object> z=new LinkedHashMap<>();z.put("e_degree",br.eDegree);z.put("n_degree",br.nDegree);z.put("q",br.primitiveCharge);z.put("J",mat(br.inclusion()));z.put("p",mat(br.projection()));z.put("C",mat(sc.constraint()));z.put("K",mat(k));z.put("dimension",sc.factorDimension);z.put("coordinates",mat(coords));z.put("admitted",mat(triangle.coordinates(admitted)));List<Object> rr=new ArrayList<>();for(RationalComplex[][] r:sc.restrictions())rr.add(mat(r));z.put("restrictions",rr);sectorRecords.add(z);
  }
  assertTrue(Qi.isZero(common));q.put("sector_cores",sectorRecords);q.put("common_profile_projector",mat(common));assertEquals(0,SectorCore.class.getConstructors().length);reject(()->tangent.sectorCore(sectors,6));reject(()->tangent.sectorCore(null,0));
  reject(()->new TangentRequest(second,normal));reject(()->tangent.tangentWitness(-1));reject(()->tangent.matrixUnitWitness(n));reject(()->tangent.normalValues(Qi.zero(16,d+1)));assertEquals(0,TangentCore.class.getConstructors().length);assertSame(owner.tangentCores,m.initialize().getAlgebra(owner.tangentCores.getAlgebraName()));
  RationalComplex[][] c=tangent.scalarConstraint();c[0][0]=Qi.of(999,0);assertFalse(c[0][0].equals(tangent.scalarConstraint()[0][0]));aa[0]=99;assertNotEquals(99,tangent.vectorRows()[0]);
 }
 static RationalComplex[][] diagonal(RationalComplex[] x){RationalComplex[][] a=Qi.zero(x.length,x.length);for(int i=0;i<x.length;i++)a[i][i]=x[i];return a;}
 @Test public void dNormalPublicDiscoveryForeignParentsAndDefensiveOutputs()throws Exception{
  Session113GraphAssertions.assertRequiredGraph();assertSame(m.localCarrierDescent,owner.owner);assertSame(owner.results,m.initialize().getAlgebra(owner.results.getAlgebraName()));assertEquals(0,Result.class.getConstructors().length);assertEquals(0,Coefficients.class.getConstructors().length);
  reject(()->new Request(first.parents.arrow,fl,ft,first.parents.polarization));reject(()->new Request(first.parents.arrow,ft,fold(line,ANTIPERIODIC),first.parents.polarization));reject(()->first.then(first));reject(()->first.extract(new RationalComplex[2]));reject(()->first.coefficients(Qi.zero(2,10)));reject(()->first.coefficients(matrix(first.sourceVertices,10,2)).familyMatrix(10));reject(()->first.extractZero(second.includeZero(coordinates(2,second.factorDimension,1))));reject(()->new Session109SourceMultiplicity.RestrictionRequest(line,line,new int[]{0,0,2,3}));
  RationalComplex[][] a=first.inclusion();a[0][0]=Qi.of(999,0);assertFalse(a[0][0].equals(first.inclusion()[0][0]));int[] s=first.support();s[0]=999;assertNotEquals(999,first.support()[0]);RationalComplex[][] d=matrix(first.sourceVertices,10,4);Coefficients c=first.coefficients(d);d[0][0]=Qi.of(999,0);assertFalse(d[0][0].equals(c.raw()[0][0]));RationalComplex[][] out=c.reduced();out[0][0]=Qi.of(998,0);assertFalse(out[0][0].equals(c.reduced()[0][0]));List<RationalComplex[][]> b=c.oddBlocks();b.get(0)[0][0]=Qi.of(997,0);assertFalse(b.get(0)[0][0].equals(c.oddBlocks().get(0)[0][0]));
  output.put("full_S_proved",false);output.put("family_decision","UNRESOLVED_FAMILY_SELECTION");output.put("scope","source-arrow-relative algebra and coefficient image, not physical source action");Path dest=Paths.get(System.getProperty("s118.exports"));Files.createDirectories(dest);Files.write(dest.resolve("S118_MAPS.json"),Session111TargetGradesTest.json(output).getBytes(StandardCharsets.UTF_8));
 }
}
