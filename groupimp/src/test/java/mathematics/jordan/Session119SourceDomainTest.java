package mathematics.jordan;
import algebra.concrete.*;import algebra.imp.Algebra;import mathematics.numbers.*;import java.util.*;import java.nio.file.*;import java.nio.charset.StandardCharsets;import org.junit.*;import org.junit.runners.MethodSorters;import static org.junit.Assert.*;

/** Only new S119 controls; one normal owner, no predecessor fixture/test/run/main. */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Session119SourceDomainTest {
 static ConcreteMathematics m;static CCDRSession119Operations.Structural owner;
 static final int[] catalogue={0,6,1,12,2};static final List<Session119SourceDomain.Result> cases=new ArrayList<>();
 static final Map<String,Object> output=new LinkedHashMap<>();
 static <I,T>T run(Algebra<I> a,I q,String key,Class<T> t){Session100TypedGraph.Node n=Session107TypedGraph.NODES.get(key);assertNotNull(n);return Session105TypedGraph.transfer(m,a,q,n.algebra,t);}
 static void eq(RationalComplex[][] a,RationalComplex[][] b){assertTrue(Qi.equal(a,b));}
 static void reject(Runnable r){try{r.run();fail("actual parent/domain rejection required");}catch(mathematics.core.MathFailure|IllegalArgumentException e){}}
 static RationalComplex[][] matrix(int r,int c,int seed){RationalComplex[][] a=Qi.zero(r,c);for(int i=0;i<r;i++)for(int j=0;j<c;j++)a[i][j]=Qi.of((seed+2*i+j)%7-3,(seed+i+2*j)%5-2);return a;}
 static Object mat(RationalComplex[][] a){return mat(a,a.length==0?0:a[0].length);}
 static Object mat(RationalComplex[][] a,int columns){Map<String,Object> x=new LinkedHashMap<>();x.put("rows",a.length);x.put("columns",columns);List<Object> es=new ArrayList<>();for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)if(!Qi.isZero(a[i][j]))es.add(Arrays.asList(i,j,a[i][j].real.toString(),a[i][j].imaginary.toString()));x.put("entries",es);return x;}
 static RationalComplex[][] diag(RationalComplex[] a){RationalComplex[][] d=Qi.zero(a.length,a.length);for(int i=0;i<a.length;i++)d[i][i]=a[i];return d;}
 static List<RationalComplex[][]> local(Session119SourceDomain.Result d,boolean good){List<RationalComplex[][]> out=new ArrayList<>();int[] c=d.componentOf();for(int v=0;v<d.vertices;v++)out.add(matrix(16,16,3+(good?c[v]:v)));return out;}
 static Session119SourceDomain.Arrow arrow(int f,int t,int... vertices){Session119SourceDomain.Result a=cases.get(f),b=cases.get(t);Session109SourceMultiplicity.Restriction r=run(m.localCarrierDescent.session109.sourceRestrictionInputs,new Session109SourceMultiplicity.RestrictionRequest(a.parent.parents.source,b.parent.parents.source,vertices),"source-restriction-s109",Session109SourceMultiplicity.Restriction.class);return a.arrowTo(b,a.parent.arrowTo(b.parent,r));}
 @BeforeClass public static void parents()throws Exception{
  m=new ConcreteMathematics();CCDRSession118Operations.Structural p=m.localCarrierDescent.session115.session116.session117.session118;owner=p.session119;
  for(int ci:catalogue){Session109SourceIncidence.Result s=run(m.localCarrierDescent.session109.incidenceInputs,new Session109SourceIncidence.Request(ci),"source-incidence-s109",Session109SourceIncidence.Result.class);Session109SourceMultiplicity.Cochains c=run(m.localCarrierDescent.session109.incidence,s,"source-spinors-s109",Session109SourceMultiplicity.Cochains.class);Session110Polarization.Result b=run(m.localCarrierDescent.session109.incidence,s,"polarization-s110",Session110Polarization.Result.class);Session118GeneratedSource.Result g=run(p.generatedInputs,new Session118GeneratedSource.Request(c,b),"source-generated-family-s118-c1",Session118GeneratedSource.Result.class);cases.add(run(p.generated,g,"source-generated-domain-algebra-s119",Session119SourceDomain.Result.class));}
 }
 @Test public void aExactLocalStabilizerRestrictedMomentImageAndOperatorLeakage(){
  List<Object> records=new ArrayList<>();
  for(int z=0;z<cases.size();z++){
   Session119SourceDomain.Result d=cases.get(z);Session118GeneratedSource.Result p=d.parent;int n=d.vertices,r=d.familyRank,c=d.components;
   RationalComplex[][] e=d.componentMasks(),er=d.componentRetraction(),a=d.multiplierEquations();
   eq(Qi.mul(a,e),Qi.zero(n*r,c));eq(Qi.mul(er,e),Qi.identity(c));assertEquals(c,n-Qi.rank(a));
   RationalComplex[][] weights=matrix(c,10,5);Session118GeneratedSource.Coefficients coeff=d.multiplierCoefficients(weights);
   eq(coeff.raw(),Qi.mul(e,weights));eq(coeff.symmetricCoordinates(),Qi.mul(d.restrictedMoments(),weights));
   eq(Qi.mul(d.restrictedMoments(),d.momentKernel()),Qi.zero(r*(r+1)/2,c-d.visibleMultiplierProfiles));assertEquals(d.visibleMultiplierProfiles,Qi.rank(d.momentImage()));if(d.momentImageConstraint().length>0)eq(Qi.mul(d.momentImageConstraint(),d.restrictedMoments()),Qi.zero(r*(r+1)/2-d.visibleMultiplierProfiles,c));assertEquals(d.intrinsicUnitaryPhases,c-Qi.rank(d.intrinsicPhaseEquations()));if(catalogue[z]==2){assertEquals(2,c);assertEquals(1,d.intrinsicUnitaryPhases);}
   for(int k=0;k<c;k++){RationalComplex[] v=Qi.column(e,k);assertTrue(Qi.equal(Qi.unit(c,k),d.multiplierCoordinates(v)));eq(Qi.mul(p.constraint(),Qi.mul(diag(v),p.inclusion())),Qi.zero(n,r));}
   RationalComplex[][] b=matrix(n,n,9),q=matrix(n,n,13);Session119SourceDomain.Compression cb=d.compress(b),cq=d.compress(q),product=cb.then(cq),lap=d.incidenceLaplacian();
   eq(Qi.add(Qi.mul(p.inclusion(),cb.reduced()),cb.leakage()),Qi.mul(b,p.inclusion()));
   eq(Qi.sub(product.reduced(),Qi.mul(cq.reduced(),cb.reduced())),Qi.mul(p.retraction(),Qi.mul(q,cb.leakage())));
   assertFalse(cb.invariant());reject(()->cb.restrict(Qi.unit(r,0)));
   Session119SourceDomain.LocalAction good=d.localAction(local(d,true)),bad=d.localAction(local(d,false));assertTrue(good.invariant());assertFalse(bad.invariant());
   RationalComplex[][] coordinates=matrix(16,r,17),applied=good.apply(coordinates),raw=p.parents.source.coordinates(p.evaluate(coordinates)),acted=Qi.zero(16,n);List<RationalComplex[][]> loc=local(d,true);
   for(int v=0;v<n;v++){RationalComplex[] y=Qi.apply(loc.get(v),Qi.column(raw,v));for(int j=0;j<16;j++)acted[j][v]=y[j];}
   eq(p.parents.source.coordinates(p.evaluate(applied)),acted);reject(()->bad.apply(coordinates));
   Map<String,Object> rec=new LinkedHashMap<>();rec.put("catalogue",catalogue[z]);rec.put("n",n);rec.put("r",r);rec.put("components",c);rec.put("component_of",d.componentOf().clone());rec.put("A",mat(a));rec.put("E",mat(e));rec.put("RE",mat(er));rec.put("DE",mat(d.multiplierDefect()));rec.put("ME",mat(d.restrictedMoments()));rec.put("moment_kernel",mat(d.momentKernel()));rec.put("moment_image",mat(d.momentImage()));rec.put("H",mat(d.intrinsicMetric()));rec.put("moment_constraint",mat(d.momentImageConstraint(),r*(r+1)/2));rec.put("phase_equations",mat(d.intrinsicPhaseEquations()));rec.put("intrinsic_unitary_phases",d.intrinsicUnitaryPhases);rec.put("weights",mat(weights));rec.put("coefficients",mat(coeff.symmetricCoordinates()));rec.put("B",mat(b));rec.put("C",mat(q));rec.put("K",mat(cb.reduced()));rec.put("leakage",mat(cb.leakage()));rec.put("product_K",mat(product.reduced()));rec.put("laplacian",mat(lap.raw()));rec.put("lap_K",mat(lap.reduced()));rec.put("lap_leakage",mat(lap.leakage()));rec.put("edges",p.parents.source.parent.edges.stream().map(x->new int[]{x.source,x.target}).toArray(int[][]::new));rec.put("local_entries",mat(good.entries()));rec.put("local_reduced",mat(good.reduced()));rec.put("local_leakage",mat(good.leakage()));rec.put("bad_entries",mat(bad.entries()));rec.put("bad_leakage",mat(bad.leakage()));rec.put("coordinates",mat(coordinates));rec.put("local_applied",mat(applied));records.add(rec);
  }
  output.put("cases",records);
 }
 @Test public void bActualArrowMultiplierPullbackDualPushforwardAndIntrinsicCoisometry(){
  List<Object> records=new ArrayList<>();Session119SourceDomain.Arrow refine=arrow(0,1,0,2,4,6),drop=arrow(3,4,0,1,3);
  assertFalse(Qi.isZero(refine.dualDomainDefect()));assertFalse(Qi.isZero(refine.visibleDomainDefect()));assertEquals(1,drop.to.familyRank-drop.from.familyRank);
  for(Session119SourceDomain.Arrow a:Arrays.asList(refine,drop)){
   RationalComplex[][] t=a.sourceArrow.familyMap(),j=a.sourceArrow.sourceArrow.multiplicityMap(),u=a.multiplierPullback(),star=a.metricAdjoint(),k=a.kernelProjector();
   eq(Qi.mul(a.from.componentMasks(),u),Qi.mul(j,a.to.componentMasks()));eq(Qi.mul(t,star),Qi.identity(a.from.familyRank));eq(Qi.mul(k,k),k);eq(Qi.mul(t,k),Qi.zero(a.from.familyRank,a.to.familyRank));eq(Qi.mul(a.to.intrinsicMetric(),k),Qi.mul(Qi.adjoint(k),a.to.intrinsicMetric()));
   Map<String,Object> rec=new LinkedHashMap<>();rec.put("from",cases.indexOf(a.from));rec.put("to",cases.indexOf(a.to));rec.put("vertices",a.sourceArrow.sourceArrow.parents.vertices().clone());rec.put("T",mat(t));rec.put("U",mat(u));rec.put("dual_defect",mat(a.dualDomainDefect()));rec.put("visible_defect",mat(a.visibleDomainDefect(),a.from.components));rec.put("Tstar",mat(star));rec.put("kernel_projector",mat(k));records.add(rec);
  }
  output.put("arrows",records);
 }
 @Test public void cSameOwnerDiscoveryPrivateParentsAndDefensiveDomains()throws Exception{
  Session113GraphAssertions.assertRequiredGraph();assertSame(m.localCarrierDescent,owner.owner);assertSame(owner.domains,m.initialize().getAlgebra(owner.domains.getAlgebraName()));assertEquals(0,Session119SourceDomain.Result.class.getConstructors().length);assertEquals(0,Session119SourceDomain.Compression.class.getConstructors().length);assertEquals(0,Session119SourceDomain.LocalAction.class.getConstructors().length);assertEquals(0,Session119SourceDomain.Arrow.class.getConstructors().length);
  Session119SourceDomain.Result d=cases.get(0);reject(()->d.multiplierCoefficients(Qi.zero(d.components+1,10)));reject(()->d.compress(Qi.zero(d.vertices,1)));reject(()->d.localAction(Collections.emptyList()));reject(()->d.multiplierCoordinates(Qi.zeros(1)));reject(()->d.compress(Qi.identity(d.vertices)).then(cases.get(1).compress(Qi.identity(cases.get(1).vertices))));Session119SourceDomain.Arrow a=arrow(0,1,0,2,4,6);reject(()->d.arrowTo(cases.get(2),a.sourceArrow));
  RationalComplex[] bad=Qi.zeros(d.vertices);bad[d.vertices-1]=Qi.ONE;reject(()->d.multiplierCoordinates(bad));
  RationalComplex[][] e=d.componentMasks();e[0][0]=Qi.of(999,0);assertNotEquals(e[0][0],d.componentMasks()[0][0]);int[] c=d.componentOf();c[0]=999;assertNotEquals(999,d.componentOf()[0]);RationalComplex[][] b=matrix(d.vertices,d.vertices,5);Session119SourceDomain.Compression q=d.compress(b);b[0][0]=Qi.of(998,0);assertNotEquals(b[0][0],q.raw()[0][0]);RationalComplex[][] ell=matrix(d.components,10,5);Session118GeneratedSource.Coefficients coeff=d.multiplierCoefficients(ell);ell[0][0]=Qi.of(997,0);assertNotEquals(ell[0][0],coeff.raw()[0][0]);
  output.put("scope","S119 exact local stabilizer/leakage/restricted coefficient and intrinsic-metric comparisons, NOT physical admission or full S");Path dest=Paths.get(System.getProperty("s119.exports"));Files.createDirectories(dest);Files.write(dest.resolve("S119_MAPS.json"),Session111TargetGradesTest.json(output).getBytes(StandardCharsets.UTF_8));
 }
}
