package algebra.concrete;

import mathematics.numbers.CCDRFinitePath;

/** Registers six finite input combinations in the EXISTING engine. No coupling is invented. */
public final class CCDRFinitePathAlgebra extends ConcreteAlgebra<CCDRFinitePath> {
    private static final long serialVersionUID=1L;
    public final algebra.imp.Algebra<mathematics.topology.CDTRenormalizationGroup> suppliedRGMaps;
    public final algebra.imp.Algebra<mathematics.topology.CDTStripTransfer> cdtStripTransfers;
    public final algebra.imp.Algebra<mathematics.topology.CSTIncidenceCalculus> cstIncidence;
    public final algebra.imp.Algebra<mathematics.topology.CFSCausalActionVariation> cfsOperatorVariations;
    public final algebra.imp.Algebra<mathematics.topology.CFSConstraintAnalysis> cfsConstraints;
    public final algebra.imp.Algebra<mathematics.topology.FiniteAlgebraFieldAction> fieldActions;
    public final algebra.imp.Algebra<mathematics.topology.FiniteAlgebraConnection> fieldConnections;
    public final algebra.imp.Algebra<mathematics.numbers.FiniteCausalFermionSystem> cfsMeasures;
    public final algebra.imp.Algebra<mathematics.topology.CCDRBoxFoldGeometry> boxFoldGeometries;
    public CCDRFinitePathAlgebra(ConcreteMathematics math) {
        super(carrier("CCDRFinitePath",CCDRFinitePath.class,"Typed finite spacetime/algebra inputs; continuum and coupling unresolved",x->true),math.unit);
        algebra.imp.Algebra<CCDRFinitePath.Result> result=carrier("CCDRFinitePathResult",CCDRFinitePath.Result.class,"Computed finite ingredients, not an SM derivation",x->x.finiteObservables!=null);
        unary("analyze",algebra(),result,false,CCDRFinitePath::analyze);
        unary("finite-operator",algebra(),math.rectangularMatrices.algebra(),true,CCDRFinitePath::finiteOperator);
        suppliedRGMaps=carrier("SuppliedAffineRGMap",mathematics.topology.CDTRenormalizationGroup.class,"Explicit finite map g'=Ag+b; not inferred from CDT data",x->true);
        unary("rg-fixed-points",suppliedRGMaps,math.affineSpaces.algebra(),true,mathematics.topology.CDTRenormalizationGroup::fixedPoints);
        unary("rg-jacobian",suppliedRGMaps,math.rectangularMatrices.algebra(),true,mathematics.topology.CDTRenormalizationGroup::jacobian);
        binary("rg-step",suppliedRGMaps,math.finiteVectors.algebra(),math.finiteVectors.algebra(),true,mathematics.topology.CDTRenormalizationGroup::step);
        cdtStripTransfers=carrier("CDTRootedStripTransfer",mathematics.topology.CDTStripTransfer.class,"Specified 1+1 causal-word ensemble, not inferred four-dimensional dynamics",x->true);
        unary("strip-transfer",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::transfer);
        unary("strip-blocked-transfer",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::blockedTransfer);
        unary("strip-balance-metric",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::balanceMetric);
        unary("strip-row-tails",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::rowTails);
        unary("strip-two-step-tail-bounds",cdtStripTransfers,math.rectangularMatrices.algebra(),true,mathematics.topology.CDTStripTransfer::twoStepTailBounds);
        unary("strip-one-coupling-residual",cdtStripTransfers,math.rationals.algebra(),true,mathematics.topology.CDTStripTransfer::oneCouplingResidual);
        cstIncidence=carrier("CSTIncidenceCalculus",mathematics.topology.CSTIncidenceCalculus.class,"Exact finite order incidence and Mobius inverse; no continuum assertion",x->true);
        unary("cst-zeta",cstIncidence,math.rectangularMatrices.algebra(),false,mathematics.topology.CSTIncidenceCalculus::zeta);
        unary("cst-mobius",cstIncidence,math.rectangularMatrices.algebra(),false,mathematics.topology.CSTIncidenceCalculus::mobius);
        cfsOperatorVariations=carrier("CFSOperatorVariation",mathematics.topology.CFSCausalActionVariation.class,"Simultaneous exact jets: legacy two-sided smooth chart or explicit right affine germs at spectral/rank/weight boundaries; no minimum inferred",x->true);
        unary("cfs-operator-first-variation",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::firstDerivative);
        unary("cfs-operator-second-variation",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::secondDerivative);
        unary("cfs-boundedness-first-variation",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::boundednessFirstDerivative);
        unary("cfs-boundedness-second-variation",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::boundednessSecondDerivative);
        unary("cfs-volume-first-variation",cfsOperatorVariations,math.rationals.algebra(),false,mathematics.topology.CFSCausalActionVariation::volumeFirstDerivative);
        unary("cfs-trace-first-variation",cfsOperatorVariations,math.rationals.algebra(),false,mathematics.topology.CFSCausalActionVariation::traceFirstDerivative);
        unary("cfs-trace-second-variation",cfsOperatorVariations,math.rationals.algebra(),false,mathematics.topology.CFSCausalActionVariation::traceSecondDerivative);
        unary("cfs-right-functional-polynomials",cfsOperatorVariations,math.rectangularMatrices.algebra(),true,mathematics.topology.CFSCausalActionVariation::rightFunctionalPolynomials);
        unary("cfs-right-admissible-radius",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::rightAdmissibleRadius);
        binary("cfs-right-constraint-feasible",cfsOperatorVariations,math.rationals.algebra(),math.booleans.algebra(),true,mathematics.topology.CFSCausalActionVariation::rightConstraintFeasible);
        cfsConstraints=carrier("CFSConstraintAnalysis",mathematics.topology.CFSConstraintAnalysis.class,"Positive fixed-cardinality smooth n=1 chart; exact constrained diagnostics, not a vacuum solver",x->true);
        unary("cfs-constraint-gradients",cfsConstraints,math.rectangularMatrices.algebra(),false,mathematics.topology.CFSConstraintAnalysis::gradients);
        unary("cfs-constraint-jacobian",cfsConstraints,math.rectangularMatrices.algebra(),false,mathematics.topology.CFSConstraintAnalysis::constraintJacobian);
        unary("cfs-tangent-projector",cfsConstraints,math.rectangularMatrices.algebra(),false,mathematics.topology.CFSConstraintAnalysis::tangentProjector);
        unary("cfs-descent-direction",cfsConstraints,math.finiteVectors.algebra(),false,mathematics.topology.CFSConstraintAnalysis::descentDirection);
        unary("cfs-stationary-multipliers",cfsConstraints,math.affineSpaces.algebra(),false,mathematics.topology.CFSConstraintAnalysis::stationaryMultipliers);
        unary("cfs-constraint-regular",cfsConstraints,math.booleans.algebra(),false,mathematics.topology.CFSConstraintAnalysis::regular);
        unaryFlat("cfs-tangent-basis",cfsConstraints,math.finiteVectors.algebra(),false,mathematics.topology.CFSConstraintAnalysis::tangentBasis);
        binary("cfs-kkt-multiplier",cfsConstraints,math.finiteVectors.algebra(),math.booleans.algebra(),true,mathematics.topology.CFSConstraintAnalysis::kktMultiplier);
        binary("cfs-lagrangian-hessian",cfsConstraints,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.CFSConstraintAnalysis::lagrangianHessian);
        fieldActions=carrier("FiniteAlgebraFieldAction",mathematics.topology.FiniteAlgebraFieldAction.class,"Weak scalar tensor action on actual octonion or Dixon-Z2 fields; not an internal gauge derivation",x->true);
        unary("field-action-kernel",fieldActions,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraFieldAction::kernel);
        unary("field-action-leibniz-residuals",fieldActions,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraFieldAction::leibnizUnitResiduals);
        unary("field-action-product-residuals",fieldActions,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraFieldAction::multiplicativeUnitResiduals);
        unary("field-action-unit-preserved",fieldActions,math.booleans.algebra(),false,mathematics.topology.FiniteAlgebraFieldAction::preservesUnit);
        unary("field-action-metric-skew-residual",fieldActions,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraFieldAction::metricSkewResidual);
        binary("field-action-apply",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::apply);
        binary("field-action-linear-descent",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::inducedKernel);
        binary("field-action-with-kernel",fieldActions,math.rectangularMatrices.algebra(),fieldActions,true,mathematics.topology.FiniteAlgebraFieldAction::withKernel);
        fieldConnections=carrier("FiniteAlgebraConnection",mathematics.topology.FiniteAlgebraConnection.class,"Scalar-base graph connection on actual fibres; supplied GL links, separately checked product compatibility; no physical gauge selection",x->true);
        unary("field-flat-connection",fieldActions,fieldConnections,false,mathematics.topology.FiniteAlgebraConnection::new);
        unary("connection-incidence",fieldConnections,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraConnection::incidence);
        unary("connection-matrix",fieldConnections,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraConnection::matrix);
        unary("connection-links",fieldConnections,math.rectangularMatrices.algebra(),false,mathematics.topology.FiniteAlgebraConnection::linkTable);
        unary("connection-product-compatible",fieldConnections,math.booleans.algebra(),false,mathematics.topology.FiniteAlgebraConnection::productCompatible);
        binary("connection-apply",fieldConnections,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraConnection::apply);
        binary("connection-with-links",fieldConnections,math.rectangularMatrices.algebra(),fieldConnections,true,mathematics.topology.FiniteAlgebraConnection::withLinks);
        binary("connection-gauge-transform",fieldConnections,math.rectangularMatrices.algebra(),fieldConnections,true,mathematics.topology.FiniteAlgebraConnection::gaugeTransform);
        binary("connection-coordinate-energy",fieldConnections,math.rectangularMatrices.algebra(),math.rationals.algebra(),true,mathematics.topology.FiniteAlgebraConnection::coordinateEnergy);
        binary("connection-triangle-curvature",fieldConnections,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraConnection::triangleCurvature);
        cfsMeasures=carrier("FiniteCFSMeasure",mathematics.numbers.FiniteCausalFermionSystem.class,"Actual finite rational-Hermitian n=1 measure; legacy real chart explicit, no physical vacuum selection",x->true);
        unary("cfs-rank-one-moments",cfsMeasures,math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::rankOneMomentCertificate);
        binary("cfs-rank-one-supporting-potential",cfsMeasures,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::rankOneSupportingPotential);
        unary("cfs-rank-one-minimum",math.finiteVectors.algebra(),cfsMeasures,true,v->{
            if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply Vec(Q) [volume,integrated trace]");
            return mathematics.numbers.FiniteCausalFermionSystem.rankOneMinimum(v.get(0),v.get(1));
        });
        unary("cfs-from-pauli-table",math.rectangularMatrices.algebra(),cfsMeasures,true,mathematics.numbers.FiniteCausalFermionSystem::fromPauliTable);
        unary("cfs-pauli-table",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::pauliTable);
        unary("cfs-hermitian-boundedness-certificate",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianBoundednessCertificate);
        unary("cfs-hermitian-moment-cone",cfsMeasures,math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianMomentConeCertificate);
        unary("cfs-hermitian-weight-hessian",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianWeightHessian);
        unary("cfs-hermitian-action",cfsMeasures,math.rationals.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::action);
        unary("cfs-hermitian-boundedness",cfsMeasures,math.rationals.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::boundednessFunctional);
        unary("cfs-hermitian-rank-one-minimum",math.finiteVectors.algebra(),cfsMeasures,true,v->{
            if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [V,T]");
            return mathematics.numbers.FiniteCausalFermionSystem.hermitianRankOneMinimum(v.get(0),v.get(1));
        });
        unary("cfs-cyclic-shell",math.finiteVectors.algebra(),cfsMeasures,true,v->{
            if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [V,T,q]");
            return mathematics.numbers.FiniteCausalFermionSystem.cyclicShellMeasure(v.get(0),v.get(1),v.get(2));
        });
        unary("cfs-cyclic-shell-curve",math.rationals.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::cyclicShellCurve);
        unary("cfs-mixed-rank-one-shell",math.finiteVectors.algebra(),cfsMeasures,true,v->{
            if(v.dimension()!=4) throw mathematics.core.MathFailure.invalid("Supply [V,T,q,epsilon]");
            return mathematics.numbers.FiniteCausalFermionSystem.mixedRankOneShellMeasure(v.get(0),v.get(1),v.get(2),v.get(3));
        });
        unary("finite-dirac-fluctuation-adjoint-defect",math.rationals.algebra(),math.rationals.algebra(),false,phi->mathematics.numbers.FiniteSpectralActionAudit.model().fluctuationSelfAdjointDefect(phi));
        boxFoldGeometries=carrier("CCDRBoxFoldGeometry",mathematics.topology.CCDRBoxFoldGeometry.class,"Exact box quotient geometry testing the optional occupancy-axis implication; not a physical fold",x->true);
        unary("box-fold-geometry",math.finiteVectors.algebra(),boxFoldGeometries,true,mathematics.topology.CCDRBoxFoldGeometry::new);
        unary("box-fold-from-self-extent",math.finiteVectors.algebra(),boxFoldGeometries,true,mathematics.topology.CCDRBoxFoldGeometry::fromSelfExtent);
        unary("box-fold-scores",boxFoldGeometries,math.rectangularMatrices.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::scores);
        unary("box-fold-isotropic-relaxation-scores",boxFoldGeometries,math.finiteVectors.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::isotropicRelaxationScores);
        unary("box-fold-minimizers",boxFoldGeometries,math.finiteVectors.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::minimizers);
        binary("box-fold-occupancy-comparison",boxFoldGeometries,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.CCDRBoxFoldGeometry::occupancyComparison);
        law("Each path evaluates its own finite spacetime data and independent algebra input; no spacetime-to-gauge map or continuum limit is inferred.");
        law("Rooted strip transfer entries count explicit causal words; finite time blocking need not close in the original one-coupling family.");
        law("Finite causal-set Mobius matrices invert their own order zeta matrices; CFS variations differentiate the actual n=1 action on smooth spectral branches.");
    }
}
