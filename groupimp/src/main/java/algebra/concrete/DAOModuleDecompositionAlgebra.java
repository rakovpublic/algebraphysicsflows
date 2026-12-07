package algebra.concrete;

import mathematics.numbers.DAOJointModuleDecomposition;

/** Native carrier for a supplied DA/O representation and its exact module operations. */
public final class DAOModuleDecompositionAlgebra extends ConcreteAlgebra<DAOJointModuleDecomposition> {
    private static final long serialVersionUID=1L;
    public final algebra.imp.Algebra<mathematics.numbers.DAOCompactFactorSelection> compactFactors;
    public final algebra.imp.Algebra<mathematics.numbers.DAOGaugeAlgebraVerification> gaugeActions;
    public final algebra.imp.Algebra<mathematics.numbers.DAOHyperchargeAnomalyAnalysis> anomalyAudits;
    public DAOModuleDecompositionAlgebra(ConcreteMathematics math) {
        super(carrier("DAOJointModule",DAOJointModuleDecomposition.class,"Rational representation input; not inferred SM matter",x->x.getDimension()>0),math.unit);
        algebra.imp.Algebra<DAOJointModuleDecomposition.Result> results=carrier("DAOJointModuleResult",DAOJointModuleDecomposition.Result.class,"Verified subspaces with separate irreducibility status",x->x.invarianceVerified && x.directSumVerified);
        law("Returned subspace bases W satisfy G_i W = W R_i; commutant operators separately satisfy D G_i = G_i D. Irreducibility requires its own certificate.");
        unary("analyze",algebra(),results,false,DAOJointModuleDecomposition::analyze);
        unary("octonion-stabilizer-complement",math.unit,algebra(),false,u->new DAOJointModuleDecomposition(mathematics.numbers.RationalOctonionDerivations.stabilizerComplementGenerators()));
        unary("octonion-stabilizer-complex-structure",math.unit,math.rectangularMatrices.algebra(),false,u->mathematics.numbers.RationalOctonionDerivations.stabilizerComplementComplexStructure());
        unaryFlat("commutant",algebra(),math.rectangularMatrices.algebra(),false,DAOJointModuleDecomposition::commutant);
        unaryFlat("invariant-subspaces",algebra(),math.rectangularMatrices.algebra(),false,DAOJointModuleDecomposition::decompose);
        binary("positive-metric-irreducibility-certificate",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,DAOJointModuleDecomposition::positiveMetricIrreducibilityCertificate);
        binary("complexification-certificate",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,DAOJointModuleDecomposition::complexificationCertificate);
        binary("complex-module-certificate",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,DAOJointModuleDecomposition::complexModuleCertificate);
        binary("complex-eigenprojector",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,DAOJointModuleDecomposition::complexEigenprojector);
        compactFactors=carrier("DAOCompactFactorSelection",mathematics.numbers.DAOCompactFactorSelection.class,"Actual finite module-preservation tests; global uniqueness unresolved",x->true);
        binary("factor-preserves-metric",compactFactors,math.naturals.algebra(),math.booleans.algebra(),true,(x,i)->x.factorPreservesMetric(i.intValueExact()));
        binary("factor-preserves-complex-structure",compactFactors,math.naturals.algebra(),math.booleans.algebra(),true,(x,i)->x.factorPreservesComplexStructure(i.intValueExact()));
        binary("factor-preserves-singlet",compactFactors,math.naturals.algebra(),math.booleans.algebra(),true,(x,i)->x.factorPreservesSinglet(i.intValueExact()));
        gaugeActions=carrier("DAOGaugeActionAudit",mathematics.numbers.DAOGaugeAlgebraVerification.class,"Supplied matrix action audit, not a physical gauge identification",x->true);
        unary("gauge-lie-closed",gaugeActions,math.booleans.algebra(),false,mathematics.numbers.DAOGaugeAlgebraVerification::verifyClosure);
        unary("gauge-direct-sum",gaugeActions,math.booleans.algebra(),false,mathematics.numbers.DAOGaugeAlgebraVerification::verifyDirectSum);
        unary("gauge-formal-faithful",gaugeActions,math.booleans.algebra(),false,mathematics.numbers.DAOGaugeAlgebraVerification::isFaithful);
        anomalyAudits=carrier("DAOAnomalyTraceAudit",mathematics.numbers.DAOHyperchargeAnomalyAnalysis.class,"Exact traces on supplied matrices; chiral physical matching unresolved",x->true);
        algebra.imp.Algebra<mathematics.numbers.DAOHyperchargeAnomalyAnalysis.AnomalyResult> anomalyResults=carrier("DAOAnomalyTraceResult",mathematics.numbers.DAOHyperchargeAnomalyAnalysis.AnomalyResult.class,"Full mixed tensors, not a summed-component anomaly test",x->true);
        unaryFlat("anomaly-traces",anomalyAudits,anomalyResults,false,mathematics.numbers.DAOHyperchargeAnomalyAnalysis::analyzeAnomalies);
    }
}
