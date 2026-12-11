package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.topology.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class FiniteSpacetimeExactTest {
    @Test public void finiteCausalOrderIntervalsChainsAndMaximumAntichainsAreComputed() {
        FiniteCausalSet order=FiniteCausalSet.productGrid(2,2); CSTInvariantExpansion data=new CSTInvariantExpansion(order);
        assertEquals(4,data.getCardinality()); assertEquals(3,data.computeLongestChain());
        assertEquals(Rational.of(4),data.computeIntervalAbundance().get(0));
        assertEquals(Rational.ONE,data.computeIntervalAbundance().get(2));
        assertEquals(2,data.computeAntichainStructure().get(0).columns());
        assertEquals(1,new CSTInvariantExpansion(FiniteCausalSet.chain(5)).computeAntichainStructure().get(0).columns());
        assertEquals(5,new CSTInvariantExpansion(FiniteCausalSet.antichain(5)).computeAntichainStructure().get(0).columns());
        assertTrue(new CSTDiscreteOperator(order).verifySymmetries());
    }
    @Test public void orderAlgorithmsAreInvariantUnderRelabellingAndRejectCycles() {
        FiniteCausalSet a=FiniteCausalSet.fromStrictRelations(4,new int[][]{{0,1},{0,2},{1,3},{2,3}});
        FiniteCausalSet b=FiniteCausalSet.fromStrictRelations(4,new int[][]{{3,2},{3,1},{2,0},{1,0}});
        assertEquals(new CSTInvariantExpansion(a).computeIntervalAbundance(),new CSTInvariantExpansion(b).computeIntervalAbundance());
        assertEquals(new CSTInvariantExpansion(a).computeLongestChain(),new CSTInvariantExpansion(b).computeLongestChain());
        assertThrows(IllegalArgumentException.class,()->FiniteCausalSet.fromStrictRelations(2,new int[][]{{0,1},{1,0}}));
    }
    @Test public void maximumAntichainAgreesWithAnExhaustiveFourPointOracle() {
        // Every subset of the six forward pairs generates a labelled finite partial order.
        int[][] pairs={{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};
        for(int mask=0;mask<64;mask++) {
            List<int[]> edges=new ArrayList<>(); for(int bit=0;bit<6;bit++) if((mask&(1<<bit))!=0) edges.add(pairs[bit]);
            FiniteCausalSet order=FiniteCausalSet.fromStrictRelations(4,edges.toArray(new int[0][])); int maximum=0;
            for(int subset=0;subset<16;subset++) {
                boolean valid=true;
                for(int i=0;i<4;i++) for(int j=0;j<4;j++) if((subset&(1<<i))!=0 && (subset&(1<<j))!=0 && order.precedes(i,j)) valid=false;
                if(valid) maximum=Math.max(maximum,Integer.bitCount(subset));
            }
            assertEquals(maximum,new CSTInvariantExpansion(order).computeAntichainStructure().get(0).columns());
        }
    }
    @Test public void causalFermionWeightHessianMatchesExactFiniteDifferences() {
        RationalMatrix a=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.of(-1)}});
        RationalMatrix b=new RationalMatrix(new Rational[][]{{Rational.of(2),Rational.ZERO},{Rational.ZERO,Rational.of(-1)}});
        List<RationalMatrix> ops=Arrays.asList(a,b);
        FiniteCausalFermionSystem system=FiniteCausalFermionSystem.of(ops,Arrays.asList(Rational.ONE,Rational.of(2)));
        CFSOperatorExpansion data=new CFSOperatorExpansion(system,1); RationalMatrix h=data.computeHessian().get(0);
        assertEquals(Rational.ONE,data.computeTrace()); assertEquals(Rational.of(-2),data.computeDeterminant());
        assertEquals(system.action(),data.computeCausalAction());
        Rational epsilon=Rational.of(1,7);
        for(int i=0;i<2;i++) {
            List<Rational> plus=new ArrayList<>(system.weights()),minus=new ArrayList<>(system.weights());
            plus.set(i,plus.get(i).add(epsilon)); minus.set(i,minus.get(i).subtract(epsilon));
            Rational difference=FiniteCausalFermionSystem.of(ops,plus).action().add(FiniteCausalFermionSystem.of(ops,minus).action()).subtract(system.action().multiply(Rational.of(2))).divide(epsilon.multiply(epsilon));
            assertEquals(h.get(i,i),difference);
        }
        assertEquals(h,h.transpose());
        RationalMatrix weights=new RationalMatrix(new Rational[][]{{Rational.ONE},{Rational.of(2)}});
        assertEquals(system.action(),weights.transpose().multiply(h).multiply(weights).get(0,0).divide(Rational.of(2)));
    }
    @Test public void cdtBoundarySquaredAndHodgeDiracAreActualMatrices() {
        FiniteCausalTriangulation t=FiniteCausalTriangulation.fromLayers(new int[]{2,2});
        CDTGeometryInvariants geometry=new CDTGeometryInvariants(t); List<RationalMatrix> boundaries=geometry.getIncidenceMatrices();
        assertTrue(boundaries.get(0).multiply(boundaries.get(1)).isZero());
        assertEquals(Rational.of((long)t.vertexCount()-t.edgeCount()+t.triangleCount()),geometry.getEulerCharacteristic());
        CDTSpectralOperator spectral=new CDTSpectralOperator(t); assertTrue(spectral.verifySymmetries());
        assertEquals(t.vertexCount()+t.edgeCount()+t.triangleCount(),spectral.getDiracOperator().rows());
        assertFalse(spectral.getDiracOperator().isZero());
    }
    @Test public void threeDaoFinitePathsUseDifferentNativeSpacetimeMathematics() {
        ConcreteMathematics math=new ConcreteMathematics();
        DAOJointModuleDecomposition dao=new DAOJointModuleDecomposition(Collections.singletonList(RationalMatrix.identity(2)));
        FiniteCausalTriangulation cdt=FiniteCausalTriangulation.fromLayers(new int[]{2,2});
        CCDRFinitePath[] paths={CCDRFinitePath.dao(cdt,dao),CCDRFinitePath.dao(FiniteCausalSet.chain(3),dao),CCDRFinitePath.dao(FiniteCausalFermionSystem.model(),dao)};
        for(CCDRFinitePath path:paths) {
            CCDRFinitePath.Result result=math.flow(math.ccdrFinitePaths,Collections.singletonList(path)).<CCDRFinitePath.Result>performAlgebraTransfer("analyze")
                    .<CCDRFinitePath.Result>collectAlgebraItems().get(0).getResult();
            assertEquals(CCDRFinitePath.AlgebraicRoute.DAO,result.route); assertEquals(2,result.invariantBlockCount);
            assertEquals("UNRESOLVED",result.couplingStatus); assertEquals("UNRESOLVED",result.continuumStatus);
            assertTrue(path.finiteOperator().rows()>0);
        }
        assertEquals(Rational.of(3),paths[1].analyze().finiteObservables.get("longestChain"));
        assertEquals(FiniteCausalFermionSystem.model().action(),paths[2].analyze().finiteObservables.get("action"));
    }
}
