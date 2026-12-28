package mathematics.jordan;
import algebra.concrete.*;import algebra.imp.Algebra;import mathematics.numbers.*;import java.util.*;import java.nio.file.*;import java.nio.charset.StandardCharsets;import org.junit.*;import org.junit.runners.MethodSorters;import static org.junit.Assert.*;

/** Only NEW/directly affected S116 assertions; no predecessor @Test execution. */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Session116AdjointTest {
 static ConcreteMathematics m;static Session116Adjoint.Result g;static Session116Fock.Result f;static Session116D7.Result d;static Session114SourcePairStandardModel.PairCore pair;
 static <I,T>T run(Algebra<I> a,I q,String key,Class<T> t){return Session105TypedGraph.transfer(m,a,q,Session107TypedGraph.NODES.get(key).algebra,t);}
 static RationalComplex[][] e(int n,int a,int b){return Session116Adjoint.unit(n,a,b);}
 static RationalComplex[][] h(int n,int a){RationalComplex[][] x=e(n,a,a);x[n-1][n-1]=Qi.ONE.negate();return x;}
 static void eq(RationalComplex[][] a,RationalComplex[][] b){assertTrue(Qi.equal(a,b));}
 static void no(Runnable r){try{r.run();fail("required rejection");}catch(mathematics.core.MathFailure|IllegalArgumentException ex){}}
 @Test public void aActualFTSParentEmbeddingsAndFullBranching()throws Exception{
  m=new ConcreteMathematics();m.initialize();
  System.out.println("S116_BEGIN_NORMAL_FTS_COLD_INITIALIZATION");
  g=run(m.localCarrierDescent.session115.session116.adjointInputs,new Session116Adjoint.Request(),"e7-adjoint-branching-s116",Session116Adjoint.Result.class);
  System.out.println("S116_NEW_EMBEDDINGS_READY");assertEquals(133,g.source.dimension());
  List<RationalComplex[][]> xs=new ArrayList<>();for(int i=0;i<6;i++)for(int j=0;j<6;j++)if(i!=j)xs.add(e(6,i,j));for(int i=0;i<5;i++)xs.add(h(6,i));
  for(RationalComplex[][] x:xs){Session116Adjoint.Element z=g.sl6(x);eq(g.sl6Coordinates(z),x);eq(g.reconstruct(z).matrix(),z.matrix());eq(g.source.realConjugate(z).matrix(),g.sl6(g.definingRealInvolution(x)).matrix());}
  for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(i!=j){Session116Adjoint.Element z=g.sl3(e(3,i,j));eq(g.sl3Coordinates(z),e(3,i,j));eq(g.reconstruct(z).matrix(),z.matrix());eq(g.source.realConjugate(z).matrix(),g.sl3(g.generationRealInvolution(e(3,i,j))).matrix());}
  for(int degree:new int[]{2,4})for(int mask:g.masks(degree))for(int k=0;k<3;k++){Session116Adjoint.Element z=g.evaluate(degree,mask,k);eq(g.reconstruct(z).matrix(),z.matrix());eq(g.familyProject(z,k).matrix(),z.matrix());assertTrue(Qi.isZero(g.complementProject(z).matrix()));}
 }
 @Test public void bGeneratorActionsHomVarianceAndRootCartanObstructions(){assertNotNull(g);
  for(int a=0;a<5;a++)for(int dir:new int[]{-1,1}){int i=dir==1?a:a+1,j=dir==1?a+1:a;RationalComplex[][] x=e(6,i,j),sx=g.sl6(x).matrix();for(int degree:new int[]{2,4})for(int mask:g.masks(degree))for(int k=0;k<3;k++){RationalComplex[][] expected=Qi.zero(56,56);if((mask&(1<<j))!=0&&(mask&(1<<i))==0){int rem=mask^(1<<j),n=rem|(1<<i),sg=((Integer.bitCount(mask&((1<<j)-1))+Integer.bitCount(rem&((1<<i)-1)))%2==0)?1:-1;expected=Qi.scale(g.evaluate(degree,n,k).matrix(),Qi.of(sg,0));}eq(Qi.commutator(sx,g.evaluate(degree,mask,k).matrix()),expected);}
   for(int b=0;b<2;b++){assertTrue(Qi.isZero(Qi.commutator(sx,g.sl3(e(3,b,b+1)).matrix())));}}
  for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(i!=j)for(int degree:new int[]{2,4})for(int mask:g.masks(degree))for(int k=0;k<3;k++){RationalComplex[][] expected=Qi.zero(56,56);if(degree==2&&k==j)expected=g.evaluate(2,mask,i).matrix();if(degree==4&&k==i)expected=Qi.scale(g.evaluate(4,mask,j).matrix(),Qi.of(-1,0));eq(Qi.commutator(g.generationRoot(i,j).matrix(),g.evaluate(degree,mask,k).matrix()),expected);}
  Session116Adjoint.Element root=g.generationRoot(1,2),opposite=g.generationRoot(2,1),bracket=g.source.bracket(root,opposite);assertFalse(Qi.isZero(bracket.matrix()));eq(g.complementProject(bracket).matrix(),bracket.matrix());for(int k=0;k<3;k++)assertTrue(Qi.isZero(g.familyProject(bracket,k).matrix()));
  RationalComplex[] c={Qi.ONE,Qi.I,Qi.of(2,-1)},v=Qi.unit(15,0);Session116Adjoint.Multiplicity hom=g.hom(c);Session116Adjoint.Element ev=hom.apply(v);for(int k=0;k<3;k++)assertEquals(c[k],g.coefficient(ev,2,g.masks(2).get(0),k));
  Session116Adjoint.Element changed=g.generationRootChange(1,0,Qi.ONE,g.evaluate(2,3,0));eq(changed.matrix(),Qi.add(g.evaluate(2,3,0).matrix(),g.evaluate(2,3,1).matrix()));
  // A triplet weight is not its dual, even before considering the neutral roots.
  assertFalse(Qi.equal(Qi.commutator(g.sl3(h(3,0)).matrix(),g.evaluate(2,3,0).matrix()),Qi.scale(g.evaluate(2,3,0).matrix(),Qi.of(-1,0))));
 }
 @Test public void cSamePairFockParityD7AndConditionalReality()throws Exception{assertNotNull(g);
  Session111SourceInteractionTest.parents();Session111SourceInteraction.Result equipped=Session111SourceInteractionTest.zero;m=Session111SourceInteractionTest.m;
  Session112SourceFlag.Flag flag=run(m.localCarrierDescent.session112.flagInputs,new Session112SourceFlag.Request(equipped.audit.target.parent.lift().generated().parents.comparison.parents.edge,Session112SourceFlag.Marking.PROJECTIVE_RAYS),"source-a1-flag-s112",Session112SourceFlag.Flag.class);
  pair=run(m.localCarrierDescent.session114.pairInputs,new Session114SourcePairStandardModel.PairInput(equipped.parents.source,flag),"source-pair-core-s114",Session114SourcePairStandardModel.PairCore.class);
  f=run(m.localCarrierDescent.session115.session116.fockInputs,new Session116Fock.Request(g,pair),"e7-fock-comparison-s116",Session116Fock.Result.class);
  RationalComplex[] v=Qi.zeros(32);for(int i=0;i<32;i++)v[i]=Qi.of(i%5-2,(i+1)%3-1);for(int k=0;k<3;k++){Session116Adjoint.Element z=f.include(v,k);assertTrue(Qi.equal(v,f.project(z,k)));eq(g.familyProject(z,k).matrix(),z.matrix());for(int i=0;i<4;i++){RationalComplex[][] x=e(5,i,i+1);eq(g.source.bracket(f.a4(x),z).matrix(),f.include(Qi.apply(f.a4Action(x),v),k).matrix());}}
  RationalComplex[][] y=Qi.zero(5,5);for(int i=0;i<5;i++)y[i][i]=Qi.of(0,i<2?3:-2);eq(f.nativeEven(y),pair.centralSpin());assertFalse(Qi.isZero(f.sourceRealityDefect(y)));
  Session113Lorentz.Weyl lor=run(m.localCarrierDescent.session113.weylInputs,new Session113Lorentz.Request((Session107Operator.Frozen)equipped.audit.target.parent.lift(),new Session113Lorentz.Background("M","g(+---)","o","t","P_Spin")),"lorentz-weyl-dictionary-s113",Session113Lorentz.Weyl.class);
  d=run(m.localCarrierDescent.session115.session116.d7Inputs,new Session116D7.Request(f,lor),"same-family-d7-s116",Session116D7.Result.class);
  RationalComplex[][] ev=Qi.zero(16,2),od=Qi.zero(16,2);for(int i=0;i<16;i++)for(int j=0;j<2;j++){ev[i][j]=Qi.of(i%3,j-1);od[i][j]=Qi.of(2-i%4,j);}
  for(int chirality:new int[]{1,-1}){Session116D7.Half z=d.vector(chirality,ev,od);for(int i=0;i<14;i++){Session116D7.Half twice=d.clifford(i,d.clifford(i,z));int sign=i<11?1:-1;eq(twice.even(),Qi.scale(ev,Qi.of(sign,0)));eq(twice.odd(),Qi.scale(od,Qi.of(sign,0)));for(int j=0;j<i;j++){Session116D7.Half a=d.clifford(i,d.clifford(j,z)),b=d.clifford(j,d.clifford(i,z));assertTrue(Qi.isZero(Qi.add(a.even(),b.even()))&&Qi.isZero(Qi.add(a.odd(),b.odd())));}}
   Session116D7.Half cc=d.realConjugate(d.realConjugate(z));eq(cc.even(),ev);eq(cc.odd(),od);Session116D7.Half fixed=d.realPart(z),cf=d.realConjugate(fixed);eq(fixed.even(),cf.even());eq(fixed.odd(),cf.odd());
   RationalComplex[][] sl={{Qi.ONE,Qi.I},{Qi.ZERO,Qi.ONE}};Session116D7.Half a=d.realConjugate(d.lorentz(sl,z)),b=d.lorentz(sl,d.realConjugate(z));eq(a.even(),b.even());eq(a.odd(),b.odd());
  }
 }
 @Test public void dNewParentRejectionsDiscoveryAndExport()throws Exception{assertNotNull(g);assertNotNull(f);assertNotNull(d);Session113GraphAssertions.assertRequiredGraph();assertSame(m.localCarrierDescent,m.localCarrierDescent.session115.session116.owner);assertSame(m.localCarrierDescent.session115.session116.adjoints,m.initialize().getAlgebra(m.localCarrierDescent.session115.session116.adjoints.getAlgebraName()));
  no(()->g.sl6(Qi.identity(6)));no(()->g.sl3(Qi.identity(3)));no(()->g.source.fromMatrix(Qi.identity(56)));no(()->g.evaluate(2,15,0));no(()->g.hom(Qi.unit(4,0)));no(()->f.project(null,0));no(()->d.vector(0,Qi.zero(16,2),Qi.zero(16,2)));
  RationalComplex[][] a=g.evaluate(2,3,0).matrix();a[0][0]=Qi.of(999,0);assertFalse(Qi.equal(a,g.evaluate(2,3,0).matrix()));assertEquals(0,Session116Adjoint.Result.class.getConstructors().length);
  export();
 }
 static Object sparse(RationalComplex[][] a){Map<String,Object> m=new LinkedHashMap<>();m.put("shape",Arrays.asList(a.length,a[0].length));List<Object> es=new ArrayList<>();for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)if(!Qi.isZero(a[i][j]))es.add(Arrays.asList(i,j,a[i][j].real.toString(),a[i][j].imaginary.toString()));m.put("entries",es);return m;}
 static void export()throws Exception{String dest=System.getProperty("s116.exports");if(dest==null)return;Map<String,Object> out=new LinkedHashMap<>(),s5=new LinkedHashMap<>(),s3=new LinkedHashMap<>(),br=new LinkedHashMap<>();for(int i=0;i<6;i++)for(int j=0;j<6;j++)if(i!=j)s5.put(i+","+j,sparse(g.sl6(e(6,i,j)).matrix()));for(int i=0;i<5;i++)s5.put(i+",h",sparse(g.sl6(h(6,i)).matrix()));for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(i!=j)s3.put(i+","+j,sparse(g.sl3(e(3,i,j)).matrix()));for(int i=0;i<2;i++)s3.put(i+",h",sparse(g.sl3(h(3,i)).matrix()));for(int degree:new int[]{2,4})for(int mask:g.masks(degree))for(int k=0;k<3;k++)br.put(degree+","+mask+","+k,sparse(g.evaluate(degree,mask,k).matrix()));out.put("a5",s5);out.put("a2",s3);out.put("branch",br);out.put("oct_triplet",sparse(g.octonionTriplet()));out.put("oct_dual",sparse(g.octonionDual()));List<Object> ds=new ArrayList<>();for(RationalComplex[][] a:g.octonionDerivations())ds.add(sparse(a));out.put("oct_derivations",ds);out.put("full_fock",sparse(f.canonicalCliffordFock()));out.put("full_fock_inverse",sparse(f.inverseCanonicalCliffordFock()));out.put("partner",sparse(f.conjugateEvenToOdd()));out.put("c10",sparse(d.internalReality()));out.put("c4",sparse(d.lorentzReality()));out.put("gamma4",Session115TransportTest.mats(d.parents.spacetime.gamma()));Path p=Paths.get(dest);Files.createDirectories(p);Files.write(p.resolve("S116_MAPS.json"),Session111TargetGradesTest.json(out).getBytes(StandardCharsets.UTF_8));}
}
