package mathematics.numbers;

import algebra.IAlgebraItem;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;

public class DAOActionAuditExactTest {
    private static RationalMatrix diagonal(long a,long b) {
        return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.ZERO},{Rational.ZERO,Rational.of(b)}});
    }
    @Test public void commutingButOverlappingFactorsAreNotADirectSumOrFaithfulFormalImage() {
        RationalMatrix identity=RationalMatrix.identity(2),zero=diagonal(0,0);
        DAOGaugeAlgebraVerification action=new DAOGaugeAlgebraVerification(Collections.singletonList(identity),Collections.singletonList(identity),zero);
        assertTrue(action.verifyClosure()); assertFalse(action.verifyDirectSum()); assertFalse(action.isFaithful());
        ConcreteMathematics math=new ConcreteMathematics(); IAlgebraItem<DAOGaugeAlgebraVerification> item=math.daoModules.gaugeActions.buildAlgebraItem(action);
        assertEquals(Boolean.TRUE,item.<Boolean>performAlgebraTransfer("DAOJointModule.gauge-lie-closed").getResult());
        assertEquals(Boolean.FALSE,item.<Boolean>performAlgebraTransfer("DAOJointModule.gauge-direct-sum").getResult());
        assertEquals(Boolean.FALSE,item.<Boolean>performAlgebraTransfer("DAOJointModule.gauge-formal-faithful").getResult());
    }
    @Test public void redundantSpanningListsDoNotBreakClosureButMissingBracketsDo() {
        RationalMatrix e=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE},{Rational.ZERO,Rational.ZERO}});
        RationalMatrix f=e.transpose(),zero=diagonal(0,0),identity=RationalMatrix.identity(2);
        assertFalse(new DAOGaugeAlgebraVerification(Collections.singletonList(e),Collections.singletonList(f),zero).verifyClosure());
        assertTrue(new DAOGaugeAlgebraVerification(Arrays.asList(identity,identity),Collections.singletonList(zero),zero).verifyClosure());
    }
    @Test public void mixedAnomalyComponentsCannotCancelIntoAFalseZero() {
        RationalMatrix y=diagonal(1,-1),t=diagonal(1,0);
        DAOHyperchargeAnomalyAnalysis audit=new DAOHyperchargeAnomalyAnalysis(Collections.singletonList(y),Arrays.asList(t,t.scale(Rational.of(-1))),Collections.singletonList(RationalMatrix.identity(2)));
        DAOHyperchargeAnomalyAnalysis.AnomalyResult result=audit.analyzeAnomalies().get(0);
        assertEquals(Rational.ZERO,result.trace); assertEquals(Rational.ZERO,result.cubicTrace);
        assertEquals(Rational.ZERO,result.mixedTrace); assertFalse(result.mixedColourTensor.isZero());
        assertTrue(result.mixedWeakTensor.isZero()); assertFalse(result.traceDiagnosticsVanish());
        ConcreteMathematics math=new ConcreteMathematics();
        DAOHyperchargeAnomalyAnalysis.AnomalyResult registered=math.daoModules.anomalyAudits.buildAlgebraItem(audit)
                .<DAOHyperchargeAnomalyAnalysis.AnomalyResult>performAlgebraFlatTransfer("DAOJointModule.anomaly-traces").get(0).getResult();
        assertEquals(result.mixedColourTensor,registered.mixedColourTensor);
    }
    @Test public void compactFactorPreservationUsesActualMatricesAndDoesNotClaimAnOrbitTheorem() {
        DAOCompactFactorSelection selection=new DAOCompactFactorSelection(); ConcreteMathematics math=new ConcreteMathematics();
        IAlgebraItem<DAOCompactFactorSelection> item=math.daoModules.compactFactors.buildAlgebraItem(selection);
        for(int i=0;i<3;i++) {
            BigInteger index=BigInteger.valueOf(i);
            assertTrue(selection.factorPreservesMetric(i));
            assertTrue(selection.factorPreservesSinglet(i));
            assertTrue(selection.mapsFactor(RationalMatrix.identity(16),i,i));
            assertEquals(selection.factorPreservesMetric(i),item.<Boolean,BigInteger>performUnsafeOperation("DAOJointModule.factor-preserves-metric",index).getResult());
            assertEquals(selection.factorPreservesComplexStructure(i),item.<Boolean,BigInteger>performUnsafeOperation("DAOJointModule.factor-preserves-complex-structure",index).getResult());
            assertEquals(selection.factorPreservesSinglet(i),item.<Boolean,BigInteger>performUnsafeOperation("DAOJointModule.factor-preserves-singlet",index).getResult());
        }
        assertTrue(selection.getAutomorphismOrbitStatus().startsWith("UNRESOLVED"));
    }
}
