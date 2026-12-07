package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class TwoTierAssociatorExactTest {
    private static final TwoTierAssociatorOperatorAlgebra MODEL=new TwoTierAssociatorOperatorAlgebra();
    private static int[][] nativeSigns() {
        int n=TwoTierAlgebra.DIMENSION; int[][] signs=new int[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            RationalVector product=TwoTierAlgebra.basisElement(i).multiply(TwoTierAlgebra.basisElement(j)).toVector();
            for(int k=0;k<n;k++) {
                Rational expected=k==(i^j)?product.get(i^j):Rational.ZERO;
                assertEquals(expected,product.get(k));
            }
            assertEquals(Rational.ONE,product.get(i^j).multiply(product.get(i^j)));
            signs[i][j]=product.get(i^j).signum();
            assertEquals(signs[i][j],TwoTierAlgebra.productBasisSign(i,j));
            assertEquals(i^j,TwoTierAlgebra.productBasisIndex(i,j));
        }
        return signs;
    }
    private static int ac(int[][] signs,int i,int j,int k) { return signs[i][j]*signs[i^j][k]-signs[j][k]*signs[i][j^k]; }
    @Test public void fullTableAndEveryBasisTripleDetermineAssociatorImage() {
        int[][] signs=nativeSigns(); boolean[] seen=new boolean[signs.length];
        for(int i=0;i<signs.length;i++) for(int j=0;j<signs.length;j++) for(int k=0;k<signs.length;k++) {
            int a=ac(signs,i,j,k); assertEquals(a==0,TwoTierAlgebra.basisAssociatorIsZero(i,j,k));
            if(a!=0) seen[i^j^k]=true;
        }
        int rank=0; for(boolean hit:seen) if(hit) rank++;
        assertTrue(rank>0); assertEquals(rank,MODEL.getAssociatorBasis().size());
        System.out.println("EXACT_ASSOCIATOR_IMAGE_DIMENSION="+rank);
    }
    @Test public void ordinaryAndTernaryOperatorsAreSolvedAndDistinguished() {
        List<RationalMatrix> aps=MODEL.solve(), ds=MODEL.ordinaryDerivations(), intersection=MODEL.intersectWithDerivations();
        assertFalse(aps.isEmpty()); assertFalse(ds.isEmpty());
        for(RationalMatrix d:ds) { assertTrue(MODEL.isOrdinaryDerivation(d)); assertTrue(MODEL.preservesAssociator(d)); }
        for(RationalMatrix d:aps) assertTrue(MODEL.preservesAssociator(d));
        for(RationalMatrix d:intersection) { assertTrue(MODEL.isOrdinaryDerivation(d)); assertTrue(MODEL.preservesAssociator(d)); }
        assertEquals(ds.size(),intersection.size());
        assertFalse(MODEL.isOrdinaryDerivation(RationalMatrix.identity(128)));
        assertFalse(MODEL.preservesAssociator(RationalMatrix.identity(128)));
        assertTrue(MODEL.isLieClosed()); assertTrue(MODEL.areOrdinaryDerivationsLieClosed());
        RationalMatrix sum=ds.get(0).add(ds.get(ds.size()-1).scale(Rational.of(3,7)));
        assertTrue(MODEL.isOrdinaryDerivation(sum)); assertTrue(MODEL.preservesAssociator(sum));
        System.out.println("EXACT_TERNARY_OPERATOR_DIMENSION="+aps.size());
        System.out.println("EXACT_ORDINARY_DERIVATION_DIMENSION="+ds.size());
        System.out.println("EXACT_INTERSECTION_DIMENSION="+intersection.size());
    }
    @Test public void independentlyComputedFullDerivationsSpanTheSameBinaryKernel() {
        List<RationalMatrix> basis=FullTwoTierDerivationAlgebra.model().basis();
        assertEquals(MODEL.ordinaryDerivations().size(),basis.size());
        for(RationalMatrix d:basis) assertTrue(MODEL.isOrdinaryDerivation(d));
        mathematics.linear.RationalHomogeneousSystem rank=new mathematics.linear.RationalHomogeneousSystem(basis.size());
        outer:for(int r=0;r<128;r++) for(int c=0;c<128;c++) {
            Rational[] row=new Rational[basis.size()];
            for(int k=0;k<row.length;k++) row[k]=basis.get(k).get(r,c);
            rank.add(row); if(rank.rank()==basis.size()) break outer;
        }
        assertEquals(basis.size(),rank.rank());
        // Inclusion, equal dimension and independence identify the two exact spaces.
        // The previously computed four-ideal obstruction therefore concerns this
        // same binary kernel, NOT the separate 282-dimensional ternary kernel.
        assertEquals(GaugeEmbeddingStatus.FALSIFIED,TwoTierGaugeEmbeddingAnalysis.model().abstractSu3Status());
    }
    @Test public void ternaryStabilizerSplitsIntoFreeRadicalEndomorphismsAndBinaryImageAction() {
        RationalMatrix p=MODEL.associatorRadicalProjector();
        assertEquals(16,p.rank()); assertEquals(p,p.multiply(p)); assertEquals(p,p.transpose());
        RationalMatrix cert=MODEL.associatorSplittingCertificate();
        assertEquals(new RationalMatrix(new Rational[][]{
                {Rational.of(16),Rational.of(112),Rational.of(256),Rational.of(282)},
                {Rational.of(26),Rational.of(26),Rational.of(128),Rational.of(282)}}),cert);
        // Directly check that every returned ternary operator is block diagonal.
        for(RationalMatrix x:MODEL.solve()) for(int r=0;r<128;r++) for(int c=0;c<128;c++)
            if(!p.get(r,r).equals(p.get(c,c))) assertEquals(Rational.ZERO,x.get(r,c));
        // Every radical coordinate annihilates the native associator in all slots.
        for(int r=0;r<128;r++) if(p.get(r,r).equals(Rational.ONE))
            for(int j=0;j<128;j++) for(int k=0;k<128;k++) {
                assertTrue(TwoTierAlgebra.basisAssociatorIsZero(r,j,k));
                assertTrue(TwoTierAlgebra.basisAssociatorIsZero(j,r,k));
                assertTrue(TwoTierAlgebra.basisAssociatorIsZero(j,k,r));
            }
        // An explicit radical endomorphism is ternary, but not an ordinary derivation.
        assertTrue(MODEL.preservesAssociator(p)); assertFalse(MODEL.isOrdinaryDerivation(p));
        ConcreteMathematics math=new ConcreteMathematics();
        assertEquals(p,math.twoTierOperators.algebra().buildAlgebraItem(MODEL).<RationalMatrix>performAlgebraTransfer("associator-radical-projector").perform().getResult());
        assertEquals(cert,math.twoTierOperators.algebra().buildAlgebraItem(MODEL).<RationalMatrix>performAlgebraTransfer("associator-splitting-certificate").perform().getResult());
        assertEquals(p,math.flow(math.twoTierOperators,Collections.singletonList(MODEL)).<RationalMatrix>performAlgebraTransfer("associator-radical-projector").<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(cert,math.flow(math.twoTierOperators,Collections.singletonList(MODEL)).<RationalMatrix>performAlgebraTransfer("associator-splitting-certificate").<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void nativeTypedFlowReturnsTheComputedOperatorBasis() {
        ConcreteMathematics math=new ConcreteMathematics();
        List<algebra.IAlgebraItem<RationalMatrix>> result=TwoTierFlow.execute(math,MODEL).collectAlgebraItems();
        assertEquals(MODEL.solve().size(),result.size());
        for(int i=0;i<result.size();i++) assertEquals(MODEL.solve().get(i),result.get(i).getResult());
        assertTrue(math.operations().containsKey("TwoTierTensorOperators.associator-preservers"));
        algebra.IAlgebraItem<TwoTierAssociatorOperatorAlgebra> item=math.twoTierOperators.algebra().buildAlgebraItem(MODEL);
        assertEquals(MODEL.ordinaryDerivations().size(),item.<RationalMatrix>performAlgebraFlatTransfer("ordinary-derivations").size());
        assertEquals(MODEL.intersectWithDerivations().size(),item.<RationalMatrix>performAlgebraFlatTransfer("intersection").size());
        assertEquals(MODEL.getAssociatorBasis().size(),item.<RationalMatrix>performAlgebraFlatTransfer("associator-image").size());
        assertEquals(Boolean.TRUE,item.<Boolean>performAlgebraTransfer("lie-closed").getResult());
    }
    private static RationalDixonZ2 apply(RationalMatrix t,RationalDixonZ2 x) {
        RationalVector v=x.toVector(); Rational[] out=new Rational[128]; Arrays.fill(out,Rational.ZERO);
        for(int c=0;c<128;c++) if(v.get(c).signum()!=0) for(int r=0;r<128;r++) if(t.get(r,c).signum()!=0)
            out[r]=out[r].add(t.get(r,c).multiply(v.get(c)));
        return RationalDixonZ2.fromVector(new RationalVector(out));
    }
    private static RationalMatrix sparseProduct(RationalMatrix a,RationalMatrix b) {
        Rational[][] out=new Rational[128][128]; for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        for(int r=0;r<128;r++) for(int k=0;k<128;k++) if(a.get(r,k).signum()!=0)
            for(int c=0;c<128;c++) if(b.get(k,c).signum()!=0) out[r][c]=out[r][c].add(a.get(r,k).multiply(b.get(k,c)));
        return new RationalMatrix(out);
    }
    private static RationalMatrix bracket(RationalMatrix x,RationalMatrix y) { return sparseProduct(x,y).subtract(sparseProduct(y,x)); }
    @Test public void nativeMultiplicationIndependentlyChecksEveryReturnedOperatorOnMixedInputs() {
        RationalDixonZ2 x=TwoTierAlgebra.basisElement(2).add(TwoTierAlgebra.basisElement(65));
        RationalDixonZ2 y=TwoTierAlgebra.basisElement(4).add(TwoTierAlgebra.basisElement(82));
        RationalDixonZ2 z=TwoTierAlgebra.basisElement(8).add(TwoTierAlgebra.basisElement(35));
        for(RationalMatrix t:MODEL.solve()) {
            RationalDixonZ2 left=apply(t,TwoTierAlgebra.associator(x,y,z));
            RationalDixonZ2 right=TwoTierAlgebra.associator(apply(t,x),y,z)
                    .add(TwoTierAlgebra.associator(x,apply(t,y),z)).add(TwoTierAlgebra.associator(x,y,apply(t,z)));
            assertEquals(left,right);
        }
        for(RationalMatrix t:MODEL.ordinaryDerivations())
            assertEquals(apply(t,x.multiply(y)),apply(t,x).multiply(y).add(x.multiply(apply(t,y))));
    }
    @Test public void actualOperatorBracketsAreAntisymmetricAndSatisfyJacobi() {
        List<RationalMatrix> all=MODEL.solve();
        List<RationalMatrix> chosen=Arrays.asList(all.get(0),all.get(all.size()/2),all.get(all.size()-1));
        for(RationalMatrix x:chosen) for(RationalMatrix y:chosen) {
            assertEquals(bracket(x,y),bracket(y,x).scale(Rational.of(-1)));
            assertTrue(MODEL.preservesAssociator(bracket(x,y)));
            for(RationalMatrix z:chosen)
                assertTrue(bracket(x,bracket(y,z)).add(bracket(y,bracket(z,x))).add(bracket(z,bracket(x,y))).isZero());
        }
    }
    @Test public void threeTwoTierFinitePathsRemainIndependentOfDao() {
        ConcreteMathematics math=new ConcreteMathematics();
        CCDRFinitePath[] paths={
            CCDRFinitePath.twoTier(mathematics.topology.FiniteCausalTriangulation.fromLayers(new int[]{2,2}),MODEL),
            CCDRFinitePath.twoTier(mathematics.topology.FiniteCausalSet.chain(3),MODEL),
            CCDRFinitePath.twoTier(FiniteCausalFermionSystem.model(),MODEL)};
        for(CCDRFinitePath path:paths) {
            CCDRFinitePath.Result result=math.flow(math.ccdrFinitePaths,Collections.singletonList(path)).<CCDRFinitePath.Result>performAlgebraTransfer("analyze")
                    .<CCDRFinitePath.Result>collectAlgebraItems().get(0).getResult();
            assertEquals(CCDRFinitePath.AlgebraicRoute.TWO_TIER,result.route);
            assertEquals(MODEL.ordinaryDerivations().size(),result.ordinaryDerivationDimension);
            assertEquals(MODEL.solve().size(),result.associatorOperatorDimension);
            assertEquals("UNRESOLVED",result.couplingStatus); assertEquals("UNRESOLVED",result.physicalSMStatus);
            RationalMatrix op=math.flow(math.ccdrFinitePaths,Collections.singletonList(path)).<RationalMatrix>performAlgebraTransfer("finite-operator")
                    .<RationalMatrix>collectAlgebraItems().get(0).getResult();
            assertEquals(path.finiteOperator(),op);
        }
    }
}
