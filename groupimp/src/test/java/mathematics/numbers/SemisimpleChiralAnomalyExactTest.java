package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Supplied algebras/graphs are conditional controls, never native SM selection. */
public class SemisimpleChiralAnomalyExactTest {
 static RationalMatrix descriptor(int[] n,int[][] edges) {
  List<Rational[]> rows=new ArrayList<>();Map<String,Integer> next=new HashMap<>();
  for(int[] e:edges)for(int copy=0;copy<e[2];copy++) {
   String key=e[0]+":"+e[1];int mu=next.getOrDefault(key,0);next.put(key,mu+1);
   for(int a=0;a<n[e[0]];a++)for(int b=0;b<n[e[1]];b++)rows.add(new Rational[]{Rational.of(e[0]),Rational.of(a),Rational.of(e[1]),Rational.of(b),Rational.of(mu),Rational.of(e[3])});
  }
  return new RationalMatrix(rows.toArray(new Rational[0][]));
 }
 static RationalMatrix candidate(boolean doubled) {
  int[][] plus={{0,1,1,1},{2,0,1,1},{3,0,1,1},{1,2,1,1},{2,3,1,1}};
  List<int[]> e=new ArrayList<>(Arrays.asList(plus));if(doubled)for(int[] x:plus)e.add(new int[]{x[1],x[0],1,-1});
  return descriptor(new int[]{3,2,1,1},e.toArray(new int[0][]));
 }
 static int v(RationalMatrix a,int r,int c){return a.get(r,c).numerator().intValueExact();}
 static Rational coef(RationalMatrix a,int kind,int i,int j,int k) {
  for(int r=0;r<a.rows();r++)if(v(a,r,0)==kind&&v(a,r,1)==i&&v(a,r,2)==j&&v(a,r,3)==k)return a.get(r,4);
  throw new AssertionError("Missing coefficient");
 }
 static Rational eval(RationalMatrix a,int kind,Rational[] c) {
  Rational s=Rational.ZERO;
  for(int r=0;r<a.rows();r++)if(v(a,r,0)==kind) {
   Rational t=a.get(r,4).multiply(c[v(a,r,1)]);
   if(kind==1)t=t.multiply(c[v(a,r,2)]).multiply(c[v(a,r,3)]);
   s=s.add(t);
  }return s;
 }
 static RationalMatrix plain(RationalMatrix a){Rational[][] b=new Rational[a.rows()][5];for(int i=0;i<a.rows();i++)for(int j=0;j<5;j++)b[i][j]=a.get(i,j);return new RationalMatrix(b);}
 @Test public void fullCentralCubicDetectsEachNetOrientedEdge() {
  for(int k=-2;k<=2;k++) {
   RationalMatrix d=descriptor(new int[]{3,2},new int[][]{{0,1,3+k,1},{1,0,3,1}});
   RationalMatrix a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d);
   assertEquals(Rational.of(-18L*k),coef(a,1,0,0,1));assertEquals(Rational.of(18L*k),coef(a,1,0,1,1));
  }
 }
 @Test public void tensorExpansionMatchesLiteralCoordinateChargeTraces() {
  RationalMatrix d=candidate(false),a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d);
  for(int t=-3;t<=3;t++) {
   Rational[] c={Rational.of(t,7),Rational.of(2,5),Rational.of(-3,11),Rational.of(4,13)};Rational g=Rational.ZERO,p=Rational.ZERO;
   for(int r=0;r<d.rows();r++){Rational q=c[v(d,r,0)].subtract(c[v(d,r,2)]);g=g.add(d.get(r,5).multiply(q));p=p.add(d.get(r,5).multiply(q.pow(3)));}
   assertEquals(g,eval(a,0,c));assertEquals(p,eval(a,1,c));
  }
 }
 @Test public void diagonalAdjointBlocksAreCentrallyNeutralAndHaveNoCubicOrWittenAnomaly() {
  RationalMatrix d=descriptor(new int[]{3,2},new int[][]{{0,0,1,1},{1,1,1,-1}});
  RationalMatrix a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d);
  for(int r=0;r<a.rows();r++)assertEquals(Rational.ZERO,a.get(r,4));
 }
 @Test public void oppositeChiralityJDoublingAddsTheCubicInsteadOfCancelling() {
  RationalMatrix d=descriptor(new int[]{1,1},new int[][]{{0,1,1,1},{1,0,1,-1}}),a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d);
  assertEquals(Rational.of(2),coef(a,1,0,0,0));assertEquals(Rational.of(-6),coef(a,1,0,0,1));
 }
 @Test public void suppliedFourFactorGraphSelectsExactlyOneEffectiveCentralLine() {
  RationalMatrix a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(candidate(false));List<Rational[]> rows=new ArrayList<>();
  for(int r=0;r<a.rows();r++)if(v(a,r,0)==2) {
   int factor=v(a,r,1);if(rows.size()==0||v(a,r-1,1)!=factor){Rational[] row=new Rational[4];Arrays.fill(row,Rational.ZERO);rows.add(row);}
   rows.get(rows.size()-1)[v(a,r,2)]=a.get(r,4);
  }
  rows.add(new Rational[]{Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO});
  List<RationalVector> ker=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();assertEquals(1,ker.size());
  Rational scale=ker.get(0).get(1);Rational[] c=new Rational[4];for(int i=0;i<4;i++)c[i]=ker.get(0).get(i).divide(scale);
  assertArrayEquals(new Rational[]{Rational.ZERO,Rational.ONE,Rational.of(-2),Rational.of(4)},c);
  assertEquals(Rational.ZERO,eval(a,0,c));assertEquals(Rational.ZERO,eval(a,1,c));
  assertEquals(Rational.ZERO,coef(a,3,0,-1,-1));assertEquals(Rational.ZERO,coef(a,4,1,-1,-1));
  assertNotEquals(Rational.ZERO,coef(a,1,0,0,1)); // full centre still anomalous
 }
 @Test public void nativeMinimalSignedQuiverEnumerationDoesNotStartWithChargeLabels() {
  int[][] pairs={{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};int[] n={3,2,1,1},cost={6,3,3,2,2,1};int checked=0,accepted=0;
  for(int y=-3;y<=3;y++)for(int z=-3;z<=3;z++)for(int l=-4;l<=4;l++)for(int m=-4;m<=4;m++)for(int s=-9;s<=9;s++) {
   int[] k={1,y,z,l,m,s};int size=0;for(int i=0;i<6;i++)size+=cost[i]*Math.abs(k[i]);
   if(size>15||2+y+z!=0||Math.floorMod(3+l+m,2)!=0)continue;checked++;
   List<int[]> e=new ArrayList<>();for(int i=0;i<6;i++)if(k[i]!=0)e.add(new int[]{k[i]>0?pairs[i][0]:pairs[i][1],k[i]>0?pairs[i][1]:pairs[i][0],Math.abs(k[i]),1});
   RationalMatrix a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(descriptor(n,e.toArray(new int[0][])));
   Rational[][] eq=new Rational[4][4];for(Rational[] row:eq)Arrays.fill(row,Rational.ZERO);eq[3][0]=Rational.ONE;
   for(int r=0;r<a.rows();r++) {
    int kind=v(a,r,0);if(kind==0)eq[0][v(a,r,1)]=a.get(r,4);
    if(kind==2&&v(a,r,1)<2)eq[1+v(a,r,1)][v(a,r,2)]=a.get(r,4);
   }
   for(RationalVector c:new RationalMatrix(eq).nullspace())if(!c.get(0).equals(c.get(1))) {
    Rational[] cc=new Rational[4];for(int i=0;i<4;i++)cc[i]=c.get(i);
    if(eval(a,1,cc).signum()==0) {accepted++;assertEquals(15,size);assertEquals(-1,y);assertEquals(-1,z);assertEquals(1,Math.abs(l)+Math.abs(m));assertEquals(1,Math.abs(s));}
   }
  }assertEquals(36,checked);assertEquals(4,accepted);
 }
 @Test public void globalKernelIsComputedFromCentreCongruences() {
  int count=0;for(int a=0;a<3;a++)for(int b=0;b<2;b++)for(int k=0;k<6;k++)if(Math.floorMod(2*a+3*b-k,6)==0&&Math.floorMod(-2*a-2*k,6)==0&&Math.floorMod(-2*a+4*k,6)==0&&Math.floorMod(3*b+3*k,6)==0)count++;
  assertEquals(6,count);
 }
 @Test public void minimalRealDoubleHasSeventyTwoOddFirstOrderDirectionsButRankTwoIntersection() {
  RationalMatrix d=candidate(true),c=FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(d);
  assertEquals(Rational.of(30),c.get(0,0));assertEquals(Rational.of(15),c.get(0,1));assertEquals(Rational.of(15),c.get(0,2));assertEquals(Rational.of(72),c.get(0,3));assertEquals(Rational.ONE,c.get(0,4));assertEquals(Rational.of(2),c.get(0,5));
  RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(d);assertTrue(q.add(q.transpose()).isZero());assertEquals(2,q.rank());assertEquals(Rational.ONE,q.get(0,1));
 }
 @Test public void allFourMinimalGraphsHaveSingularMinimalProjectionPairings() {
  int[][] ks={{1,-1,-1,-1,0,-1},{1,-1,-1,0,-1,1},{1,-1,-1,0,1,-1},{1,-1,-1,1,0,1}};int[][] pairs={{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};
  for(int[] k:ks) {
   List<int[]> e=new ArrayList<>();for(int i=0;i<6;i++)if(k[i]!=0){int a=k[i]>0?pairs[i][0]:pairs[i][1],b=k[i]>0?pairs[i][1]:pairs[i][0];e.add(new int[]{a,b,1,1});e.add(new int[]{b,a,1,-1});}
   assertEquals(2,FiniteDiracSpectralAction.semisimpleChiralIntersection(descriptor(new int[]{3,2,1,1},e.toArray(new int[0][]))).rank());
  }
 }
 @Test public void oddProjectionHasExactImageDimensionAndSatisfiesIndependentEquations() {
  RationalMatrix d=descriptor(new int[]{2,1},new int[][]{{0,1,1,1},{1,0,1,-1},{1,1,1,1}}),pdesc=plain(d);int n=d.rows();RationalHomogeneousSystem span=new RationalHomogeneousSystem(n*n);
  for(int r=0;r<n;r++)for(int s=0;s<n;s++) {
   RationalMatrix p=FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(SemisimpleBimoduleFirstOrderExactTest.unit(n,r,s),d);span.add(SemisimpleBimoduleFirstOrderExactTest.flat(p));
   assertEquals(p,FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(p,d));
   for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(d.get(i,5).equals(d.get(j,5)))assertEquals(Rational.ZERO,p.get(i,j));
   for(RationalMatrix l:SemisimpleBimoduleFirstOrderExactTest.actions(pdesc,true))for(RationalMatrix rr:SemisimpleBimoduleFirstOrderExactTest.actions(pdesc,false))assertTrue(SemisimpleBimoduleFirstOrderExactTest.bracket(SemisimpleBimoduleFirstOrderExactTest.bracket(p,l),rr).isZero());
  }
  assertEquals(Rational.of(span.rank()),FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(d).get(0,3));
 }
 @Test public void twoIndependentColourSpectatorLinksSurviveRealityGradingAndFirstOrder() {
  RationalMatrix d=candidate(true);int n=d.rows();Rational[][] jr=new Rational[n][n];for(Rational[] row:jr)Arrays.fill(row,Rational.ZERO);
  for(int r=0;r<n;r++)for(int s=0;s<n;s++)if(v(d,r,0)==v(d,s,2)&&v(d,r,1)==v(d,s,3)&&v(d,r,2)==v(d,s,0)&&v(d,r,3)==v(d,s,1))jr[r][s]=Rational.ONE;
  RationalMatrix j=new RationalMatrix(jr);assertEquals(RationalMatrix.identity(n),j.multiply(j));RationalMatrix previous=null;
  for(int scalar=2;scalar<=3;scalar++) {
   Rational[][] a=new Rational[n][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);
   for(int r=0;r<n;r++)for(int s=0;s<n;s++)if(v(d,r,0)==0&&v(d,r,2)==1&&v(d,r,3)==0&&v(d,s,0)==0&&v(d,s,2)==scalar&&v(d,r,1)==v(d,s,1)){a[r][s]=Rational.ONE;a[s][r]=Rational.ONE;}
   RationalMatrix x=new RationalMatrix(a);x=x.add(j.multiply(x).multiply(j));assertFalse(x.isZero());assertEquals(x,x.transpose());assertEquals(j.multiply(x),x.multiply(j));assertEquals(x,FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(x,d));
   if(previous!=null)assertFalse(x.equals(previous));previous=x;
  }
 }
 @Test public void bothTypedFacadesExecuteAllFourRegisteredInternalOperations() {
  ConcreteMathematics m=new ConcreteMathematics();RationalMatrix d=descriptor(new int[]{1,1},new int[][]{{0,1,1,1},{1,0,1,-1}}),op=SemisimpleBimoduleFirstOrderExactTest.unit(2,0,1);
  assertEquals(FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d),DAOModuleFlow.semisimpleChiralAnomalyCoefficients(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d),TwoTierFlow.semisimpleChiralAnomalyCoefficients(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleChiralIntersection(d),DAOModuleFlow.semisimpleChiralIntersection(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleChiralIntersection(d),TwoTierFlow.semisimpleChiralIntersection(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(d),DAOModuleFlow.semisimpleGradedFirstOrderCertificate(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(d),TwoTierFlow.semisimpleGradedFirstOrderCertificate(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(op,d),DAOModuleFlow.semisimpleGradedFirstOrderProjection(m,op,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(op,d),TwoTierFlow.semisimpleGradedFirstOrderProjection(m,op,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test public void multiplicityGradingIsAllowedButRealClosureIsNotAutomatic() {
  RationalMatrix d=descriptor(new int[]{1},new int[][]{{0,0,2,1},{0,0,1,-1}}),c=FiniteDiracSpectralAction.semisimpleGradedFirstOrderCertificate(d);
  assertEquals(Rational.of(4),c.get(0,3));assertEquals(Rational.ZERO,c.get(0,4));assertEquals(Rational.ONE,FiniteDiracSpectralAction.semisimpleChiralIntersection(d).get(0,0));
 }
 @Test(expected=mathematics.core.MathFailure.class) public void nonAlgebraCompatibleGradeRejected() {
  RationalMatrix d=descriptor(new int[]{2,1},new int[][]{{0,1,1,1}});Rational[][] a={{d.get(0,0),d.get(0,1),d.get(0,2),d.get(0,3),d.get(0,4),Rational.ONE},{d.get(1,0),d.get(1,1),d.get(1,2),d.get(1,3),d.get(1,4),Rational.of(-1)}};FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(new RationalMatrix(a));
 }
 @Test(expected=mathematics.core.MathFailure.class) public void zeroGradeRejected(){FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}}));}
 @Test(expected=mathematics.core.MathFailure.class) public void wrongDescriptorWidthRejected(){FiniteDiracSpectralAction.semisimpleChiralIntersection(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}}));}
 @Test(expected=mathematics.core.MathFailure.class) public void wrongOddOperatorShapeRejected(){FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(RationalMatrix.identity(1),candidate(false));}
}
