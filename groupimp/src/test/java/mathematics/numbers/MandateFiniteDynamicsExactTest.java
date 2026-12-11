package mathematics.numbers;

import algebra.IAlgebraItem;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.AlgebraFlow;
import algebraflow.imp.ListAlgebraInput;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.topology.*;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;

/** Independent examples, exhaustive finite oracles, failure cases and native flows. */
public class MandateFiniteDynamicsExactTest {
    private static RationalMatrix matrix(long a,long b,long c,long d) {
        return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.of(b)},{Rational.of(c),Rational.of(d)}});
    }
    private static <T> AlgebraFlow<T> flow(ConcreteMathematics math,algebra.imp.Algebra<T> carrier,T value) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(carrier,Collections.singletonList(value)),math,carrier.getAlgebraName());
    }
    @Test public void rootedStripCountsMatchExhaustiveBinaryWords() {
        for(int l=1;l<=5;l++) for(int m=1;m<=5;m++) {
            int count=0;
            // First U is fixed, choose the remaining U positions independently.
            for(int word=0;word<(1<<(l+m-1));word++) if(Integer.bitCount(word)==l-1) count++;
            assertEquals(BigInteger.valueOf(count),CDTStripTransfer.count(l,m));
        }
        assertEquals(BigInteger.ONE,CDTStripTransfer.count(1,1));
        assertEquals(BigInteger.valueOf(3),CDTStripTransfer.count(2,2));
        assertThrows(MathFailure.class,()->CDTStripTransfer.count(0,1));
        assertThrows(MathFailure.class,()->new CDTStripTransfer(0,Rational.of(1,4)));
        assertThrows(MathFailure.class,()->new CDTStripTransfer(2,Rational.ONE));
        assertThrows(MathFailure.class,()->new CDTStripTransfer(2,Rational.of(-1,4)));
    }
    @Test public void transferBalanceAndBlockingAreCalculatedAndSingleCouplingClosureFails() {
        CDTStripTransfer model=new CDTStripTransfer(2,Rational.of(1,4));
        RationalMatrix t=model.transfer(),h=model.balanceMetric(),b=model.blockedTransfer();
        assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(1,16),Rational.of(1,64)},
                {Rational.of(1,32),Rational.of(3,256)}}),t);
        assertEquals(h.multiply(t),t.transpose().multiply(h));
        assertEquals(t.multiply(t),b);
        assertEquals(Rational.of(9,2048),b.get(0,0));
        assertEquals(Rational.of(-345,134217728),model.oneCouplingResidual());
        Rational originalResidual=t.get(0,0).multiply(t.get(1,1)).multiply(Rational.of(2))
                .subtract(t.get(0,1).multiply(t.get(1,0)).multiply(Rational.of(3)));
        assertEquals(Rational.ZERO,originalResidual);
        assertThrows(MathFailure.class,()->new CDTStripTransfer(1,Rational.of(1,4)).oneCouplingResidual());
    }
    @Test public void cutoffTailBoundsControlIndependentLongerSumsAndZeroFugacity() {
        CDTStripTransfer model=new CDTStripTransfer(4,Rational.of(1,4));
        for(int l=1;l<=4;l++) for(int n=1;n<=4;n++) {
            Rational tail=Rational.ZERO,rowTail=Rational.ZERO;
            for(int m=5;m<=40;m++) {
                tail=tail.add(model.entry(l,m).multiply(model.entry(m,n)));
                rowTail=rowTail.add(model.entry(l,m));
            }
            assertTrue(tail.compareTo(model.twoStepTailBound(l,n))<=0);
            assertTrue(rowTail.compareTo(model.rowTail(l))<=0);
            assertTrue(model.rowTail(l).signum()>0);
        }
        CDTStripTransfer zero=new CDTStripTransfer(2,Rational.ZERO);
        assertTrue(zero.transfer().isZero()); assertTrue(zero.blockedTransfer().isZero());
        assertTrue(zero.rowTails().isZero()); assertTrue(zero.twoStepTailBounds().isZero());
        assertEquals(Rational.ZERO,zero.oneCouplingResidual());
        assertThrows(MathFailure.class,()->new CDTStripTransfer(2,Rational.of(9,10)).twoStepTailBound(2,2));
    }
    @Test public void cstIncidenceUsesOrderNotLabelsAndIncludesNontrivialMobiusValues() {
        FiniteCausalSet diamond=FiniteCausalSet.fromStrictRelations(4,new int[][]{{3,2},{3,1},{2,0},{1,0}});
        CSTIncidenceCalculus incidence=new CSTIncidenceCalculus(diamond);
        RationalMatrix mu=incidence.mobius(),z=incidence.zeta();
        assertEquals(Rational.ONE,mu.get(3,0));
        assertEquals(Rational.of(-1),mu.get(3,1));
        assertEquals(RationalMatrix.identity(4),z.multiply(mu));
        assertEquals(RationalMatrix.identity(4),mu.multiply(z));
        assertEquals(RationalMatrix.identity(3),new CSTIncidenceCalculus(FiniteCausalSet.antichain(3)).mobius());
        assertThrows(MathFailure.class,()->new CSTIncidenceCalculus(FiniteCausalSet.antichain(0)));
        // All six forward-pair subsets, and independent interval recursion oracle.
        int[][] pairs={{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};
        for(int mask=0;mask<64;mask++) {
            List<int[]> edges=new ArrayList<>(); for(int bit=0;bit<6;bit++) if((mask&(1<<bit))!=0) edges.add(pairs[bit]);
            FiniteCausalSet order=FiniteCausalSet.fromStrictRelations(4,edges.toArray(new int[0][]));
            Rational[][] oracle=new Rational[4][4]; for(Rational[] row:oracle) Arrays.fill(row,Rational.ZERO);
            for(int x=3;x>=0;x--) for(int y=x;y<4;y++) {
                if(x==y) oracle[x][y]=Rational.ONE;
                else if(order.precedes(x,y)) for(int k=x;k<y;k++) if(order.related(k,y)) oracle[x][y]=oracle[x][y].subtract(oracle[x][k]);
            }
            assertEquals(new RationalMatrix(oracle),new CSTIncidenceCalculus(order).mobius());
        }
    }
    @Test public void cfsBoundednessDistinguishesTwoSpectralQuantitiesAndSatisfiesDefinition() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.model();
        assertEquals(Rational.of(17),s.spectralWeightSquared(0,0));
        assertEquals(Rational.of(25),s.spectralWeightSumSquared(0,0));
        assertEquals(Rational.of(4),s.spectralWeightSquared(0,3));
        assertEquals(Rational.of(8),s.spectralWeightSumSquared(0,3));
        Rational sum=Rational.ZERO;
        for(int i=0;i<s.size();i++) for(int j=0;j<s.size();j++) {
            // The defining spectral identity L=|(xy)^2| - |xy|^2/(2n).
            assertEquals(s.lagrangian(i,j),s.spectralWeightSquared(i,j).subtract(s.spectralWeightSumSquared(i,j).divide(Rational.of(2))));
            sum=sum.add(s.weight(i).multiply(s.weight(j)).multiply(s.spectralWeightSumSquared(i,j)));
        }
        assertEquals(Rational.of(998101,62500),sum);
        assertEquals(sum,s.boundednessFunctional());
        assertNotEquals(Rational.of(1354601,125000),sum);
    }
    private static Rational shiftedAction(FiniteCausalFermionSystem s,List<RationalMatrix> v,Rational t) {
        List<RationalMatrix> operators=new ArrayList<>();
        for(int i=0;i<s.size();i++) operators.add(s.operator(i).add(v.get(i).scale(t)));
        return FiniteCausalFermionSystem.of(operators,s.weights()).action();
    }
    @Test public void cfsOperatorDerivativesMatchExactQuarticInterpolationOnNoncommutingSupport() {
        List<RationalMatrix> ops=Arrays.asList(matrix(2,0,0,-1),matrix(3,1,1,-1));
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(ops,Arrays.asList(Rational.of(1,3),Rational.of(2,3)));
        List<RationalMatrix> v=Arrays.asList(matrix(1,1,1,0),matrix(0,1,1,-1));
        assertFalse(ops.get(0).multiply(ops.get(1)).equals(ops.get(1).multiply(ops.get(0))));
        CFSCausalActionVariation variation=new CFSCausalActionVariation(s,v);
        Rational e=Rational.of(1,100),two=Rational.of(2);
        Rational fp=shiftedAction(s,v,e),fm=shiftedAction(s,v,e.negate());
        Rational f2p=shiftedAction(s,v,e.multiply(two)),f2m=shiftedAction(s,v,e.multiply(two).negate());
        Rational first=fm.subtract(fp).multiply(Rational.of(8)).add(f2p.subtract(f2m)).negate().divide(e.multiply(Rational.of(12)));
        Rational second=fp.add(fm).multiply(Rational.of(16)).subtract(f2p.add(f2m)).subtract(s.action().multiply(Rational.of(30))).divide(e.pow(2).multiply(Rational.of(12)));
        assertEquals(first,variation.firstDerivative()); assertEquals(second,variation.secondDerivative());
        List<RationalMatrix> doubled=Arrays.asList(v.get(0).scale(two),v.get(1).scale(two));
        CFSCausalActionVariation scaled=new CFSCausalActionVariation(s,doubled);
        assertEquals(first.multiply(two),scaled.firstDerivative()); assertEquals(second.multiply(Rational.of(4)),scaled.secondDerivative());
    }
    @Test public void cfsVariationsRejectUncertifiedBranchesAndInvalidTangents() {
        FiniteCausalFermionSystem boundary=FiniteCausalFermionSystem.of(Collections.singletonList(matrix(1,0,0,-1)),Collections.singletonList(Rational.ONE));
        CFSCausalActionVariation kink=new CFSCausalActionVariation(boundary,Collections.singletonList(matrix(1,0,0,0)));
        assertThrows(MathFailure.class,kink::firstDerivative);
        FiniteCausalFermionSystem rankOne=FiniteCausalFermionSystem.of(Collections.singletonList(matrix(1,0,0,0)),Collections.singletonList(Rational.ONE));
        assertThrows(MathFailure.class,()->new CFSCausalActionVariation(rankOne,Collections.singletonList(matrix(0,0,0,0))));
        assertThrows(MathFailure.class,()->new CFSCausalActionVariation(boundary,Collections.singletonList(matrix(0,1,0,0))));
        assertThrows(MathFailure.class,()->new CFSCausalActionVariation(boundary,Collections.emptyList()));
        FiniteCausalFermionSystem smooth=FiniteCausalFermionSystem.of(Collections.singletonList(matrix(2,0,0,-1)),Collections.singletonList(Rational.ONE));
        CFSCausalActionVariation zero=new CFSCausalActionVariation(smooth,Collections.singletonList(matrix(0,0,0,0)));
        assertEquals(Rational.ZERO,zero.firstDerivative()); assertEquals(Rational.ZERO,zero.secondDerivative());
    }
    @Test public void everyNewOperationExecutesThroughNativeMathToolItemsAndTypedFlows() {
        ConcreteMathematics math=new ConcreteMathematics();
        CDTStripTransfer strip=new CDTStripTransfer(2,Rational.of(1,4));
        String[] operations={"strip-transfer","strip-blocked-transfer","strip-balance-metric","strip-row-tails","strip-two-step-tail-bounds"};
        RationalMatrix[] expected={strip.transfer(),strip.blockedTransfer(),strip.balanceMetric(),strip.rowTails(),strip.twoStepTailBounds()};
        for(int i=0;i<operations.length;i++) {
            String id="CCDRFinitePath."+operations[i];
            IAlgebraItem<RationalMatrix> result=flow(math,math.ccdrFinitePaths.cdtStripTransfers,strip).<RationalMatrix>performAlgebraTransfer(id).<RationalMatrix>collectAlgebraItems().get(0);
            assertEquals(expected[i],result.getResult()); assertTrue(math.operations().containsKey(id));
        }
        assertEquals(strip.oneCouplingResidual(),flow(math,math.ccdrFinitePaths.cdtStripTransfers,strip).<Rational>performAlgebraTransfer("CCDRFinitePath.strip-one-coupling-residual").<Rational>collectAlgebraItems().get(0).getResult());
        CSTIncidenceCalculus order=new CSTIncidenceCalculus(FiniteCausalSet.chain(3));
        assertEquals(order.zeta(),flow(math,math.ccdrFinitePaths.cstIncidence,order).<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.cst-zeta").<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(order.mobius(),flow(math,math.ccdrFinitePaths.cstIncidence,order).<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.cst-mobius").<RationalMatrix>collectAlgebraItems().get(0).getResult());
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Collections.singletonList(matrix(2,0,0,-1)),Collections.singletonList(Rational.ONE));
        CFSCausalActionVariation variation=new CFSCausalActionVariation(s,Collections.singletonList(matrix(1,0,0,0)));
        assertEquals(variation.firstDerivative(),flow(math,math.ccdrFinitePaths.cfsOperatorVariations,variation).<Rational>performAlgebraTransfer("CCDRFinitePath.cfs-operator-first-variation").<Rational>collectAlgebraItems().get(0).getResult());
        assertEquals(variation.secondDerivative(),flow(math,math.ccdrFinitePaths.cfsOperatorVariations,variation).<Rational>performAlgebraTransfer("CCDRFinitePath.cfs-operator-second-variation").<Rational>collectAlgebraItems().get(0).getResult());
        assertEquals(variation.firstDerivative(),math.ccdrFinitePaths.cfsOperatorVariations.buildAlgebraItem(variation).<Rational>performAlgebraTransfer("CCDRFinitePath.cfs-operator-first-variation").perform().getResult());
    }
}
