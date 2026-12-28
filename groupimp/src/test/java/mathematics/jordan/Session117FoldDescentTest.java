package mathematics.jordan;
import algebra.concrete.*;import algebra.imp.Algebra;import mathematics.numbers.*;
import java.util.*;import java.nio.file.*;import java.nio.charset.StandardCharsets;
import org.junit.*;import org.junit.runners.MethodSorters;import static org.junit.Assert.*;
import static mathematics.jordan.Session117FoldDescent.*;

/** Fresh continuation only: no old @Test/checker.run/main or E7 initialization. */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Session117FoldDescentTest {
 static ConcreteMathematics m;static Session109SourceMultiplicity.Cochains coarse,fine;static Session109SourceMultiplicity.Restriction restriction;static Session113Lorentz.Weyl weyl;
 static final List<Result> folds=new ArrayList<>();static final List<Object> cases=new ArrayList<>(),zeros=new ArrayList<>();static final Map<String,Object> export=new LinkedHashMap<>();
 static <I,T>T run(Algebra<I> a,I q,String key,Class<T> type){return Session105TypedGraph.transfer(m,a,q,Session107TypedGraph.NODES.get(key).algebra,type);}
 static void eq(RationalComplex[][] a,RationalComplex[][] b){assertTrue(Qi.equal(a,b));}
 static void reject(Runnable r){try{r.run();fail("required domain/actual-parent rejection");}catch(mathematics.core.MathFailure|IllegalArgumentException e){}}
 static Object mat(RationalComplex[][] a){if(a.length>0)return Session116ContinuationTest.mat(a);Map<String,Object> o=new LinkedHashMap<>();o.put("rows",0);o.put("columns",0);o.put("entries",Collections.emptyList());return o;}
 static Object tensor(RationalComplex[][][] c){List<Object> out=new ArrayList<>();for(RationalComplex[][] row:c)out.add(mat(row));return out;}
 static RationalComplex[][][] coeff(int rows,int n,int seed){RationalComplex[][][] c=new RationalComplex[rows][][];for(int s=0;s<rows;s++){c[s]=Qi.zero(16,n);for(int i=0;i<16;i++)for(int v=0;v<n;v++)c[s][i][v]=Qi.of((seed+s+i+2*v)%7-3,(2*seed+s+v-i)%5);}return c;}
 static Result fold(Session109SourceMultiplicity.Cochains source,SpinStructure t,int e){return run(m.localCarrierDescent.session115.session116.session117.foldInputs,new Request(source,weyl,t,e,Rational.of(3,2)),"source-fold-mode-descent-s117",Result.class);}
 static Session109SourceMultiplicity.Cochains source(int c){Session109SourceIncidence.Result p=run(m.localCarrierDescent.session109.incidenceInputs,new Session109SourceIncidence.Request(c),"source-incidence-s109",Session109SourceIncidence.Result.class);return run(m.localCarrierDescent.session109.incidence,p,"source-spinors-s109",Session109SourceMultiplicity.Cochains.class);}
 @BeforeClass public static void parents()throws Exception{
  Session115ContinuationTest.parents();m=Session115ContinuationTest.m;coarse=source(0);fine=source(6);
  restriction=run(m.localCarrierDescent.session109.sourceRestrictionInputs,new Session109SourceMultiplicity.RestrictionRequest(coarse,fine,new int[]{0,2,4,6}),"source-restriction-s109",Session109SourceMultiplicity.Restriction.class);
  weyl=run(m.localCarrierDescent.session113.weylInputs,new Session113Lorentz.Request((Session107Operator.Frozen)Session115ContinuationTest.e.audit.target.parent.lift(),new Session113Lorentz.Background("M","g(+---)","o","t","P_Spin")),"lorentz-weyl-dictionary-s113",Session113Lorentz.Weyl.class);
 }
 @Test public void aNormalFourierOperatorReflectionAndCompleteFactorKernels(){
  List<Object> gamma=new ArrayList<>();for(RationalComplex[][] g:weyl.gamma())gamma.add(mat(g));export.put("gamma",gamma);export.put("gamma5",mat(weyl.gamma5()));export.put("charge",mat(weyl.chargeBilinear()));
  for(SpinStructure t:SpinStructure.values())for(int e:new int[]{-1,1}){
   Result r=fold(coarse,t,e);folds.add(r);eq(Qi.mul(r.parity(),r.parity()),Qi.identity(8));RationalComplex[][] g=r.bulkGamma(4);eq(Qi.mul(g,g),Qi.scale(Qi.identity(4),Qi.of(-1,0)));RationalComplex[][] volume=Qi.identity(4);for(int a=0;a<5;a++)volume=Qi.mul(volume,r.bulkGamma(a));eq(volume,Qi.identity(4));for(int a=0;a<4;a++)assertTrue(Qi.isZero(Qi.add(Qi.mul(g,r.bulkGamma(a)),Qi.mul(r.bulkGamma(a),g))));
   assertEquals(t==SpinStructure.PERIODIC?2:0,r.zeroSpinDimension());assertEquals((t==SpinStructure.PERIODIC?2:0)*coarse.dimension,r.zeroComplexDimension());assertEquals(coarse.multiplicity,r.rawFamilyMultiplicity());
   for(int k:new int[]{0,1,2,5}){
    RationalComplex[][] n=r.normalMatrix(k);eq(Qi.mul(n,n),Qi.scale(Qi.identity(8),r.frequency(k).pow(2).negate()));RationalComplex[][] anti=Qi.add(Qi.mul(n,r.parity()),Qi.mul(r.parity(),n));assertTrue(Qi.isZero(anti));
    RationalComplex[][] b=r.kernelInclusion(k);assertEquals(k==0&&t==SpinStructure.PERIODIC?2:0,b[0].length);assertTrue(Qi.isZero(Qi.mul(r.kernelEquations(k),b)));
    RationalComplex[][][] input=coeff(8,coarse.multiplicity,k+2);if(k==0&&t==SpinStructure.PERIODIC)for(int s=4;s<8;s++)input[s]=Qi.zero(16,coarse.multiplicity);Mode x=r.mode(k,input),p=r.project(x,1),nx=r.normal(p);
    assertTrue(r.equal(nx,r.project(nx,-1)));assertTrue(r.equal(r.normal(r.normal(p)),r.mode(k,neg(r.massSquared(p).coefficients()))));
    Map<String,Object> row=new LinkedHashMap<>();row.put("spin",t.name());row.put("orientation",e);row.put("k",k);row.put("radius","3/2");row.put("frequency",r.frequency(k).toString());row.put("P",mat(r.parity()));row.put("N",mat(n));row.put("derivative",mat(r.derivative(k)));row.put("equations",mat(r.kernelEquations(k)));row.put("kernel",mat(b));row.put("input",tensor(input));row.put("kept",tensor(p.coefficients()));row.put("normal",tensor(nx.coefficients()));row.put("mass_squared",tensor(r.massSquared(p).coefficients()));cases.add(row);
   }
  }
  export.put("blocks",cases);
 }
 static RationalComplex[][][] neg(RationalComplex[][][] a){for(int i=0;i<a.length;i++)a[i]=Qi.scale(a[i],Qi.of(-1,0));return a;}
 @Test public void bActualSourceZeroEvaluationAllSixSectorsAndPullback(){
  Session114SourceSections.Result sections=run(m.localCarrierDescent.session114.sectionInputs,new Session114SourceSections.Request(coarse,Session115ContinuationTest.cert.core),"raw-source-sections-s114",Session114SourceSections.Result.class);
  List<Object> branches=new ArrayList<>();for(Session114SourcePairStandardModel.Branch b:sections.parents.pair.branches){Map<String,Object> row=new LinkedHashMap<>();row.put("eDegree",b.eDegree);row.put("nDegree",b.nDegree);row.put("inclusion",mat(b.inclusion()));row.put("projection",mat(b.projection()));branches.add(row);}export.put("branches",branches);
  for(Result r:folds){
   Result target=fold(fine,r.parents.spinStructure,r.parents.orientation);RationalComplex[][][] z=coeff(target.zeroSpinDimension(),fine.multiplicity,4);Mode fineZero=target.includeZero(z),coarseZero=r.pullback(restriction,target,fineZero);RationalComplex[][][] back=target.extractZero(fineZero);for(int i=0;i<z.length;i++)eq(z[i],back[i]);assertTrue(target.equal(target.includeZero(back),fineZero));
   RationalComplex[][][] expected=new RationalComplex[z.length][][];for(int i=0;i<z.length;i++)expected[i]=coarse.coordinates(restriction.pullback(fine.reconstruct(z[i])));assertTrue(r.equal(r.includeZero(expected),coarseZero));List<List<List<RationalComplex[]>>> split=r.splitZero(sections,coarseZero);RationalComplex[][][] extracted=r.extractZero(coarseZero);for(int i=0;i<split.size();i++)eq(extracted[i],coarse.coordinates(sections.reconstruct(split.get(i))));
   for(Session114SourcePairStandardModel.Branch b:sections.parents.pair.branches){RationalComplex[][] projector=Qi.mul(b.inclusion(),b.projection());Mode acted=r.internal(coarseZero,projector);RationalComplex[][][] cc=r.extractZero(acted);for(int i=0;i<cc.length;i++)eq(cc[i],Qi.mul(projector,extracted[i]));}
   Mode x=target.project(target.mode(2,coeff(8,fine.multiplicity,5)),1);assertTrue(r.equal(r.normal(r.pullback(restriction,target,x)),r.pullback(restriction,target,target.normal(x))));assertTrue(r.equal(r.parity(r.pullback(restriction,target,x)),r.pullback(restriction,target,target.parity(x))));
   Map<String,Object> row=new LinkedHashMap<>();row.put("spin",r.parents.spinStructure.name());row.put("orientation",r.parents.orientation);row.put("basis",mat(r.zeroInclusion()));row.put("fine_coordinates",tensor(z));row.put("fine_zero",tensor(fineZero.coefficients()));row.put("coarse_zero",tensor(coarseZero.coefficients()));row.put("coarse_coordinates",tensor(extracted));row.put("fine_mode",tensor(x.coefficients()));row.put("fine_normal",tensor(target.normal(x).coefficients()));row.put("coarse_mode",tensor(r.pullback(restriction,target,x).coefficients()));row.put("coarse_normal",tensor(r.normal(r.pullback(restriction,target,x)).coefficients()));zeros.add(row);
  }
  export.put("source_multiplicity",coarse.multiplicity);export.put("target_multiplicity",fine.multiplicity);export.put("source_pullback",mat(restriction.multiplicityMap()));export.put("zero_maps",zeros);
 }
 @Test public void cDiracAndChargeBilinearsAreDifferentChannels(){
  List<Object> bs=new ArrayList<>(),cs=new ArrayList<>();Session110Polarization.Result bp=run(m.localCarrierDescent.session109.incidence,coarse.parent,"polarization-s110",Session110Polarization.Result.class),fp=run(m.localCarrierDescent.session109.incidence,fine.parent,"polarization-s110",Session110Polarization.Result.class);RationalComplex[] dual=Qi.zeros(10);for(int i=0;i<10;i++)dual[i]=Qi.of(i-4,(i%3)-1);export.put("dual",mat(new RationalComplex[][]{dual}));RationalComplex[][] sl2=new RationalComplex[][]{{Qi.of(2,0),Qi.I},{Qi.ZERO,Qi.of(Rational.of(1,2))}};export.put("sl2",mat(sl2));export.put("spin_lift",mat(weyl.spinLift(sl2)));
  for(Result r:folds){
   assertTrue(Qi.isZero(r.chiralityDiracBilinear()));assertEquals(2,Qi.rank(r.chiralityChargeBilinear()));RationalComplex[][] q=r.weylProjector(),qbar=Qi.sub(Qi.identity(4),q);assertTrue(Qi.isZero(Qi.mul(Qi.transpose(q),Qi.mul(weyl.chargeBilinear(),qbar))));Map<String,Object> row=new LinkedHashMap<>();row.put("orientation",r.parents.orientation);row.put("projector",mat(q));row.put("dirac",mat(r.chiralityDiracBilinear()));row.put("charge",mat(r.chiralityChargeBilinear()));bs.add(row);
   Result target=fold(fine,r.parents.spinStructure,r.parents.orientation);ChargeTensor b=r.polarization(bp),fb=target.polarization(fp);RationalComplex[][] odd=b.oddForm(dual);if(r.zeroSpinDimension()>0){eq(odd,Qi.scale(Qi.transpose(odd),Qi.of(-1,0)));assertTrue(Qi.rank(odd)>0);}else assertEquals(0,odd.length);
   Mode fx=target.includeZero(coeff(target.zeroSpinDimension(),fine.multiplicity,7)),fy=target.includeZero(coeff(target.zeroSpinDimension(),fine.multiplicity,11)),cx=r.pullback(restriction,target,fx),cy=r.pullback(restriction,target,fy);RationalComplex[] value=b.pointwise(dual,cx,cy),fv=fb.pointwise(dual,fx,fy);assertTrue(Qi.equal(value,Qi.apply(restriction.multiplicityMap(),fv)));assertTrue(Qi.equal(value,Qi.scale(b.pointwise(dual,cy,cx),Qi.of(-1,0))));assertTrue(Qi.isZero(b.pointwise(dual,cx,cx)));Mode sx=r.spinAction(cx,sl2),sy=r.spinAction(cy,sl2);assertTrue(Qi.equal(value,b.pointwise(dual,sx,sy)));Mode wave=r.project(r.mode(1,coeff(8,coarse.multiplicity,9)),1);assertTrue(r.equal(r.normal(r.spinAction(wave,sl2)),r.spinAction(r.normal(wave),sl2)));reject(()->r.polarization(fp));reject(()->b.internalForm(new RationalComplex[9]));
   Map<String,Object> z=new LinkedHashMap<>();z.put("spin",r.parents.spinStructure.name());z.put("orientation",r.parents.orientation);z.put("spin_form",mat(b.spinForm()));z.put("internal_form",mat(b.internalForm(dual)));z.put("odd_form",mat(odd));z.put("x",tensor(r.extractZero(cx)));z.put("y",tensor(r.extractZero(cy)));z.put("spin_x",tensor(r.extractZero(sx)));z.put("spin_y",tensor(r.extractZero(sy)));z.put("fine_value",mat(new RationalComplex[][]{fv}));z.put("value",mat(new RationalComplex[][]{value}));cs.add(z);
  }
  export.put("bilinears",bs);export.put("charge_tensors",cs);
 }
 @Test public void dSameOwnerActualParentsDomainsAndDefensiveCopies()throws Exception{
  Session113GraphAssertions.assertRequiredGraph();assertSame(m.localCarrierDescent,m.localCarrierDescent.session115.session116.session117.owner);assertSame(m.localCarrierDescent.session115.session116.session117.folds,m.initialize().getAlgebra(m.localCarrierDescent.session115.session116.session117.folds.getAlgebraName()));Result r=folds.get(0),other=fold(coarse,SpinStructure.PERIODIC,-1);Mode x=r.mode(1,coeff(8,coarse.multiplicity,2));reject(()->other.normal(x));reject(()->r.extractZero(x));reject(()->new Request(coarse,weyl,SpinStructure.PERIODIC,0,Rational.ONE));reject(()->new Request(coarse,weyl,SpinStructure.PERIODIC,1,Rational.ZERO));reject(()->r.frequency(-1));reject(()->r.projector(0));reject(()->r.bulkGamma(5));reject(()->r.mode(0,coeff(8,coarse.multiplicity,1)));reject(()->r.includeZero(coeff(3,coarse.multiplicity,1)));reject(()->r.pullback(restriction,other,x));
  RationalComplex[][][] original=x.coefficients(),c=x.coefficients();c[0][0][0]=Qi.of(999,0);assertFalse(c[0][0][0].equals(x.coefficients()[0][0][0]));Mode y=r.mode(1,original);original[0][0][0]=Qi.of(998,0);assertFalse(original[0][0][0].equals(y.coefficients()[0][0][0]));RationalComplex[][] b=r.zeroInclusion();b[0][0]=Qi.of(999,0);assertFalse(b[0][0].equals(r.zeroInclusion()[0][0]));assertEquals(0,Result.class.getConstructors().length);assertEquals(0,Mode.class.getConstructors().length);
  Path dest=Paths.get(System.getProperty("s117c1.exports"));Files.createDirectories(dest);Files.write(dest.resolve("S117_C1_MAPS.json"),Session111TargetGradesTest.json(export).getBytes(StandardCharsets.UTF_8));
 }
}
