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
        unary("occupation-compact-extension-certificate",math.unit,math.rectangularMatrices.algebra(),true,u->mathematics.numbers.DAOModuleDecomposition.occupationCompactExtensionCertificate());
        unary("occupation-compact-extension-relations",math.unit,math.rectangularMatrices.algebra(),true,u->mathematics.numbers.DAOModuleDecomposition.occupationCompactExtensionRelations());
        unary("occupation-product-closure-residuals",math.unit,math.rectangularMatrices.algebra(),false,u->mathematics.numbers.DAOModuleDecomposition.occupationProductClosureResiduals());
        unaryFlat("occupation-compact-vacuum-stabilizer",math.unit,math.rectangularMatrices.algebra(),false,u->mathematics.numbers.DAOModuleDecomposition.occupationCompactVacuumStabilizer());
        unary("occupation-module",math.unit,algebra(),false,u->new DAOJointModuleDecomposition(mathematics.numbers.RestrictedColorStabilizer.model().generators()));
        unary("occupation-metric-and-j",math.unit,math.rectangularMatrices.algebra(),false,u->{
            mathematics.numbers.HistoricalIdealInvariance h=mathematics.numbers.HistoricalIdealInvariance.model();
            mathematics.linear.RationalMatrix g=h.basis().transpose().multiply(h.basis()),j=h.complexStructureCoordinates();
            mathematics.numbers.Rational[][] a=new mathematics.numbers.Rational[32][16];
            for(int r=0;r<16;r++) for(int c=0;c<16;c++) { a[r][c]=g.get(r,c); a[r+16][c]=j.get(r,c); }
            return new mathematics.linear.RationalMatrix(a);
        });
        flat("complex-hermitian-commutant",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,DAOJointModuleDecomposition::complexHermitianCommutant);
        flat("complex-primitive-projectors",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,DAOJointModuleDecomposition::complexPrimitiveProjectors);
        flat("complex-linear-commutant",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(x,a)->x.complexSelfIntertwiners(a,false));
        flat("complex-antilinear-commutant",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(x,a)->x.complexSelfIntertwiners(a,true));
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
