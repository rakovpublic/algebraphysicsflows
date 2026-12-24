package algebra.concrete;

import mathematics.numbers.CCDRFinitePath;
import mathematics.numbers.Rational;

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
    /** Session 97 typed carriers (shared with GraphHolonomyStarAlgebra and ReductiveIncidenceInvariantAlgebra). */
    final CCDRFinitePathSession97Operations.Carriers session97;
    final CCDRFinitePathSession98Operations.Carriers session98;
    final CCDRFinitePathSession99Operations.Carriers session99;
    final CCDRFinitePathSession100Operations.Carriers session100;
    public algebra.imp.Algebra<mathematics.jordan.Session101CurrentFlow.Request> currentFlowInputs(){return session100.currentInputs;}
    public algebra.imp.Algebra<mathematics.jordan.Session101CurrentFlow.Result> currentFlowResults(){return session100.currentResults;}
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
        unary("connection-octonion-parallel-imaginary-projector",fieldConnections,math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraConnection::octonionParallelImaginaryProjector);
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
        unary("cfs-hermitian-coercivity-certificate",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianCoercivityCertificate);
        unary("cfs-hermitian-boundedness-certificate",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianBoundednessCertificate);
        unary("cfs-hermitian-moment-cone",cfsMeasures,math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianMomentConeCertificate);
        unary("cfs-hermitian-weight-hessian",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianWeightHessian);
        binary("cfs-hermitian-sphere-rotate",cfsMeasures,math.finiteVectors.algebra(),cfsMeasures,true,mathematics.numbers.FiniteCausalFermionSystem::hermitianSphereRotate);
        unary("cfs-hermitian-sphere-rotation-jets",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianSphereRotationJets);
        unary("cfs-fixed-moment-weight-descent",cfsMeasures,math.finiteVectors.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianFixedMomentWeightDescent);
        unary("cfs-fixed-moment-descent-certificate",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianFixedMomentDescentCertificate);
        binary("cfs-hermitian-weight-jet",cfsMeasures,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianWeightJet);
        binary("cfs-hermitian-insertion-potentials",cfsMeasures,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianInsertionPotentials);
        binary("cfs-hermitian-weight-kkt",cfsMeasures,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianWeightKktResiduals);
        unary("conditional-generation-anomalies",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.StandardModelGaugeModule::conditionalGenerationAnomalies);
        unary("conditional-linear-anomaly-charges",math.finiteVectors.algebra(),math.finiteVectors.algebra(),true,mathematics.numbers.StandardModelGaugeModule::conditionalLinearAnomalyCharges);
        binary("semisimple-restricted-anomaly-coefficients",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleRestrictedAnomalyCoefficients);
        binary("semisimple-inner-one-form-basis",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleInnerOneFormBasis);
        binary("semisimple-odd-scalar-channels",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleOddScalarChannels);
        binary("conditional-seesaw-schur",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.StandardModelYukawaSector::seesawSchurComplement);
        unary("cfs-hermitian-spin-projectors",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianSpinProjectors);
        unary("cfs-hermitian-triple-traces",cfsMeasures,math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteCausalFermionSystem::hermitianTripleTraceTable);
        binary("field-native-commutator-potential",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeCommutatorPotential);
        binary("field-native-anticommutator-potential",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeAnticommutatorPotential);
        binary("field-native-involution-defects",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeInvolutionDefects(field));
        binary("field-native-hermitian-projection",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeHermitianProjection(field));
        binary("field-native-null-product-certificate",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeNullProductCertificate(field));
        binary("field-native-hermitian-anticommutator-potential",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeHermitianAnticommutatorPotential(field));
        binary("field-native-involution-certificate",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeInvolutionCertificate(field));
        binary("field-native-adjoint-certificate",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeAdjointCertificate(field));
        binary("field-native-trace-form-certificate",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeTraceFormCertificate(field));
        binary("field-native-uniform-measure-energies",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,(action,field)->action.nativeUniformMeasureEnergies(field));
        unary("carrier-anticommutation-graph",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::anticommutationGraph);
        unary("carrier-clifford-system-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::cliffordSystemCertificate);
        unary("carrier-spin-centraliser-profile",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::spinCentraliserProfile);
        unary("carrier-native-moment-energy-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeMomentEnergyCertificate);
        unary("carrier-spin-right-complex-compatibility-form",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::spinRightComplexCompatibilityForm);
        unary("carrier-odd-clifford-volume-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::oddCliffordVolumeCertificate);
        unary("carrier-spin-vector-centre-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::spinVectorCentreCertificate);
        unary("dixon-extended-clifford-frame",math.rationals.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonExtendedCliffordFrame);
        unary("dixon-extended-clifford-certificate",math.rationals.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonExtendedCliffordCertificate);
        unary("dixon-extended-spin-profile",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonExtendedSpinProfile);
        unary("dixon-clifford-nucleus-boost",math.rationals.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonCliffordBoost);
        unary("octonion-left-spin-centraliser-profile",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionLeftSpinCentraliserProfile);
        unary("octonion-full-orthogonal-centraliser-profile",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionFullOrthogonalCentraliserProfile);
        unary("octonion-spin-transport-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionSpinTransportCertificate);
        unary("octonion-colour-weak-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionColourWeakCertificate);
        unary("octonion-cdt-chiral-kernel-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<11) throw mathematics.core.MathFailure.invalid("Supply [u_0..u_7, periodic 0/1, layer sizes...]");
            Rational[] u=new Rational[8]; for(int k=0;k<8;k++) u[k]=v.get(k);
            int[] layers=new int[v.dimension()-9];
            for(int k=0;k<layers.length;k++) { Rational x=v.get(9+k); if(!x.denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Integer layer sizes required"); layers[k]=x.numerator().intValueExact(); }
            Rational flag=v.get(8); if(!flag.equals(Rational.ZERO) && !flag.equals(Rational.ONE)) throw mathematics.core.MathFailure.invalid("Periodic flag must be 0 or 1");
            mathematics.topology.FiniteCausalTriangulation t=flag.equals(Rational.ONE)?mathematics.topology.FiniteCausalTriangulation.fromPeriodicLayers(layers):mathematics.topology.FiniteCausalTriangulation.fromLayers(layers);
            return mathematics.topology.FiniteAlgebraFieldAction.octonionChiralKernelCertificate(t,new mathematics.linear.RationalVector(u));
        });
        unary("octonion-cdt-twisted-chiral-index-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<11) throw mathematics.core.MathFailure.invalid("Supply [u_0..u_7, periodic 0/1, layer sizes...]");
            Rational[] u=new Rational[8]; for(int k=0;k<8;k++) u[k]=v.get(k);
            return mathematics.topology.FiniteAlgebraFieldAction.octonionTwistedChiralIndexCertificate(task114Strip(v,8),new mathematics.linear.RationalVector(u));
        });
        unary("cdt-on-site-index-law",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<6) throw mathematics.core.MathFailure.invalid("Supply [m0,m1,m2, periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOnSiteIndexLaw(task114Strip(v,3),task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)));
        });
        unary("cfs-hermitian-mirror-certificate",cfsMeasures,math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianMirrorCertificate);
        unary("cst-order-complex-chain-counts",math.rectangularMatrices.algebra(),math.finiteVectors.algebra(),true,m->{
            long[] c=task117Order(m).orderComplexChainCounts();
            Rational[] out=new Rational[c.length]; for(int k=0;k<c.length;k++) out[k]=Rational.of(c[k]);
            return new mathematics.linear.RationalVector(out);
        });
        unary("cst-two-dimensional-order-betti",math.rectangularMatrices.algebra(),math.finiteVectors.algebra(),true,v->{
            if(v.rows()!=1) throw mathematics.core.MathFailure.invalid("Supply the permutation as one row");
            int[] p=new int[v.columns()]; for(int k=0;k<p.length;k++) p[k]=task114Int(v.get(0,k));
            int[] b=mathematics.topology.FiniteCausalSet.twoDimensionalOrder(p).orderComplexBettiNumbers();
            Rational[] out=new Rational[b.length]; for(int k=0;k<b.length;k++) out[k]=Rational.of(b[k]);
            return new mathematics.linear.RationalVector(out);
        });
        unary("field-kinetic-multiplicity-certificate",fieldActions,math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::kineticMultiplicityCertificate);
        unary("dixon-nine-frame-kkt-certificate",math.unit,math.rectangularMatrices.algebra(),false,ignored->mathematics.topology.FiniteAlgebraFieldAction.dixonNineFrameKktCertificate());
        unary("cst-order-complex-betti",math.rectangularMatrices.algebra(),math.finiteVectors.algebra(),true,m->{
            if(m.rows()!=m.columns()) throw mathematics.core.MathFailure.invalid("Square strict-order 0/1 matrix required");
            java.util.List<int[]> pairs=new java.util.ArrayList<>();
            for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) {
                Rational x=m.get(i,j); if(x.equals(Rational.ONE)) pairs.add(new int[]{i,j}); else if(x.signum()!=0) throw mathematics.core.MathFailure.invalid("Entries must be 0 or 1");
            }
            int[] b=mathematics.topology.FiniteCausalSet.fromStrictRelations(m.rows(),pairs.toArray(new int[0][])).orderComplexBettiNumbers();
            Rational[] out=new Rational[b.length]; for(int k=0;k<b.length;k++) out[k]=Rational.of(b[k]);
            return new mathematics.linear.RationalVector(out);
        });
        unary("dixon-nine-frame-second-order-certificate",math.unit,math.rectangularMatrices.algebra(),false,ignored->mathematics.topology.FiniteAlgebraFieldAction.dixonNineFrameSecondOrderCertificate());
        unary("cdt-kahler-dirac-chirality-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<3) throw mathematics.core.MathFailure.invalid("Supply [periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtKahlerDiracChiralityCertificate(task114Strip(v,0));
        });
        unary("octonion-complex-structure-pencil",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionComplexStructurePencil);
        unary("cst-random-order-euler-moments",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [N_max]");
            return mathematics.topology.FiniteCausalSet.randomOrderEulerMoments(task114Int(v.get(0)));
        });
        unary("cfs-hermitian-chirality-certificate",cfsMeasures,math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianChiralityCertificate);
        unary("pachner-index-law",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [d]");
            return mathematics.topology.FiniteAlgebraFieldAction.pachnerIndexLaw(task114Int(v.get(0)));
        });
        // Session 16 (Tasks123-145)
        unary("cdt-doubled-hodge-kahler-dirac-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<3) throw mathematics.core.MathFailure.invalid("Supply [periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtDoubledHodgeKahlerDiracCertificate(task114Strip(v,0));
        });
        unary("cdt-gauged-overlap-index-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<6) throw mathematics.core.MathFailure.invalid("Supply [m, q, s, periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtGaugedOverlapIndexCertificate(task114Strip(v,3),v.get(0),task114Int(v.get(1)),task114Int(v.get(2)));
        });
        unary("cdt-foliated-move-index-law",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [d]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtFoliatedMoveIndexLaw(task114Int(v.get(0)));
        });
        unary("cdt-typed-fibre-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<8) throw mathematics.core.MathFailure.invalid("Supply [m_v,m_s,m_t,m21,m12, periodic 0/1, layer sizes...]");
            Rational[] m=new Rational[5]; for(int k=0;k<5;k++) m[k]=v.get(k);
            return mathematics.topology.FiniteAlgebraFieldAction.cdtTypedFibreIndex(task114Strip(v,5),new mathematics.linear.RationalVector(m));
        });
        unary("cdt-range-chirality-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<4) throw mathematics.core.MathFailure.invalid("Supply [r, periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtRangeChiralityCertificate(task114Strip(v,1),task114Int(v.get(0)));
        });
        unary("cdt-gauged-wilson-trace-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<5) throw mathematics.core.MathFailure.invalid("Supply [q, s, periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtGaugedWilsonTraceCertificate(task114Strip(v,2),task114Int(v.get(0)),task114Int(v.get(1)));
        });
        unary("octonion-colour-centraliser-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [copies]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionColourCentraliserCertificate(task114Int(v.get(0)));
        });
        unary("cst-pauli-jordan-pfaffian-distribution",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [N_max]");
            return mathematics.topology.FiniteCausalSet.pauliJordanPfaffianDistribution(task114Int(v.get(0)));
        });
        unary("cfs-hermitian-mirror-energy-gap",cfsMeasures,math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteCausalFermionSystem::hermitianMirrorEnergyGap);
        // Session 17 (Tasks161-196)
        unary("cdt-foliated-move-law-general",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [d]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtFoliatedMoveLawGeneral(task114Int(v.get(0)));
        });
        unary("simplicial-wilson-trace-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [d, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.simplicialWilsonTraceCertificate(task114Int(v.get(0)),task114Int(v.get(1)));
        });
        unary("cdt-doubled-grading-trace-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<3) throw mathematics.core.MathFailure.invalid("Supply [periodic 0/1, layer sizes...]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtDoubledGradingTraceCertificate(task114Strip(v,0));
        });
        unary("octonion-colour-commutant-module-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [module 0|1]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionColourCommutantModuleCertificate(task114Int(v.get(0)));
        });
        unary("octonion-left-multiplication-trace-law",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,
            mathematics.topology.FiniteAlgebraFieldAction::octonionLeftMultiplicationTraceLaw);
        // Session 18 (Tasks197-241)
        unary("cdt-wilson-overlap-index-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=5) throw mathematics.core.MathFailure.invalid("Supply [L, Q, q, mode 0|1, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),task114Int(v.get(4)));
        });
        unary("wilson-ordering-average-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0..5]");
            return mathematics.topology.FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate(task114Int(v.get(0)));
        });
        unary("cdt-foliated-move-rank-theorem",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [d]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtFoliatedMoveRankTheorem(task114Int(v.get(0)));
        });
        unary("octonion-colour-su2-representation-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1 || task114Int(v.get(0))!=1) throw mathematics.core.MathFailure.invalid("Supply [1] (module so(8) minus g2)");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionColourSu2RepresentationCertificate();
        });
        unary("cst-two-order-pfaffian-modular-census",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [N]");
            return mathematics.topology.FiniteCausalSet.pauliJordanModularCensus(task114Int(v.get(0)));
        });
        unary("cst-u1-gauged-pauli-jordan-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<3) throw mathematics.core.MathFailure.invalid("Supply [seed, steps, permutation...]");
            int[] p=new int[v.dimension()-2]; for(int k=0;k<p.length;k++) p[k]=task114Int(v.get(k+2));
            return mathematics.topology.FiniteCausalSet.u1GaugedPauliJordanCertificate(p,task114Int(v.get(0)),task114Int(v.get(1)));
        });
        // Session 19 (Tasks242-305)
        unary("cdt-overlap-exact-charge-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=5) throw mathematics.core.MathFailure.invalid("Supply [L, Q, q, mode 0|1|2, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),task114Int(v.get(4)));
        });
        unary("cdt-overlap-sign-enclosure-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=4) throw mathematics.core.MathFailure.invalid("Supply [L, Q, mode 0|1, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOverlapSignEnclosureCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)));
        });
        unary("cdt-overlap-4d-exact-index-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=7) throw mathematics.core.MathFailure.invalid("Supply [L0, L1, L2, L3, Q12, Q34, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOverlap4dExactIndexCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),task114Int(v.get(4)),task114Int(v.get(5)),task114Int(v.get(6)));
        });
        unary("cubical-simplicial-kahler-dirac-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [L]");
            return mathematics.topology.FiniteAlgebraFieldAction.cubicalSimplicialKahlerDiracCertificate(task114Int(v.get(0)));
        });
        unary("octonion-chiral-module-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0 (with nu_R) | 1 (without nu_R)]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionChiralModuleCertificate(task114Int(v.get(0)));
        });
        // Session 20 (Tasks306-439)
        unary("cdt-simplicial-frame-overlap-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<6) throw mathematics.core.MathFailure.invalid("Supply [shape 0|1, Q, sector 0..4, seed, layer sizes... (>= 2 layers)]");
            int[] layers=new int[v.dimension()-4]; for(int k=0;k<layers.length;k++) layers[k]=task114Int(v.get(k+4));
            return mathematics.topology.FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),layers);
        });
        unary("octonion-selection-chirality-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionSelectionChiralityCertificate(task114Int(v.get(0)));
        });
        unary("cdt-overlap-admissibility-bound-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=5) throw mathematics.core.MathFailure.invalid("Supply [L, Q, mode 0|1, perturbation denominator, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOverlapAdmissibilityBoundCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),task114Int(v.get(4)));
        });
        unary("cst-sun-fibre-parity-wall-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<3) throw mathematics.core.MathFailure.invalid("Supply [seed, permutation...]");
            int[] p=new int[v.dimension()-1]; for(int k=0;k<p.length;k++) p[k]=task114Int(v.get(k+1));
            return mathematics.topology.FiniteAlgebraFieldAction.cstSunFibreParityWallCertificate(p,task114Int(v.get(0)));
        });
        unary("cfs-split-spin-two-mirror-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [seed, samples]");
            return mathematics.numbers.FiniteCausalFermionSystem.splitSpinTwoMirrorCertificate(task114Int(v.get(0)),task114Int(v.get(1)));
        });
        unary("two-tier-crossed-derivation-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.twoTierCrossedDerivationCertificate(task114Int(v.get(0)));
        });
        unary("cfs-timelike-comparability-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()%3!=0 || v.dimension()<6 || v.dimension()>18) throw mathematics.core.MathFailure.invalid("Supply [a,b,d] for 2..6 real 2x2 operators");
            java.util.List<Rational> e=new java.util.ArrayList<>(); for(int k=0;k<v.dimension();k++) e.add(v.get(k));
            return mathematics.numbers.FiniteCausalFermionSystem.cfsTimelikeComparabilityCertificate(e);
        });
        // Session 21 (Tasks440-713)
        unary("octonion-complex-structure-selection-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionComplexStructureSelectionCertificate(task114Int(v.get(0)));
        });
        unary("octonion-chiral-protection-hypercharge-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionChiralProtectionHyperchargeCertificate(task114Int(v.get(0)));
        });
        unary("cdt-overlap-pairwise-admissibility-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=5) throw mathematics.core.MathFailure.invalid("Supply [d 2|4, L, N 1|2, den, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOverlapPairwiseAdmissibilityCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),task114Int(v.get(4)));
        });
        unary("two-tier-full-derivation-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.twoTierFullDerivationCertificate(task114Int(v.get(0)));
        });
        unary("cst-chirality-grading-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<3) throw mathematics.core.MathFailure.invalid("Supply [seed, permutation...]");
            int[] p=new int[v.dimension()-1]; for(int k=0;k<p.length;k++) p[k]=task114Int(v.get(k+1));
            return mathematics.topology.FiniteAlgebraFieldAction.cstChiralityGradingCertificate(p,task114Int(v.get(0)));
        });
        unary("cfs-conjugation-orientation-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [seed, samples]");
            return mathematics.topology.FiniteAlgebraFieldAction.cfsConjugationOrientationCertificate(task114Int(v.get(0)),task114Int(v.get(1)));
        });
        // Session 22 (Tasks714+)
        unary("octonion-bimodule-order-zero-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionBimoduleOrderZeroCertificate(task114Int(v.get(0)));
        });
        unary("anomaly-global-form-neutral-singlet-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.anomalyGlobalFormNeutralSingletCertificate(task114Int(v.get(0)));
        });
        unary("cdt-overlap-sharp-constant-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=4) throw mathematics.core.MathFailure.invalid("Supply [L 3|4, Q 0..2, den, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtOverlapSharpConstantCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)));
        });
        unary("generation-triality-no-go-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.generationTrialityNoGoCertificate(task114Int(v.get(0)));
        });
        unary("complex-octonion-clifford-h1-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [variant 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.complexOctonionCliffordH1Certificate(task114Int(v.get(0)));
        });
        unary("cst-gauged-pauli-jordan-support-theorem",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()<2) throw mathematics.core.MathFailure.invalid("Supply [seed, permutation...]");
            int[] p=new int[v.dimension()-1]; for(int k=0;k<p.length;k++) p[k]=task114Int(v.get(k+1));
            return mathematics.topology.FiniteCausalSet.gaugedPauliJordanSupportTheorem(p,task114Int(v.get(0)));
        });
        unary("dixon-hermitian-clique-profile",math.unit,math.rectangularMatrices.algebra(),false,ignored->mathematics.topology.FiniteAlgebraFieldAction.dixonHermitianCliqueProfile());
        binary("field-native-order-three-automorphism",fieldActions,math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeOrderThreeAutomorphism);
        unary("finite-z2-gft-closure-projector",math.unit,math.rectangularMatrices.algebra(),false,ignored->mathematics.topology.FiniteAlgebraFieldAction.z2RankThreeClosureProjector());
        unary("finite-z2-gft-quartic-frg",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::z2QuarticFrgJet);
        unary("finite-z2-gft-sextic-frg",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::z2SexticFrgJet);
        unary("semisimple-chiral-anomaly-coefficients",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleChiralAnomalyCoefficients);
        unary("semisimple-chiral-intersection",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleChiralIntersection);
        unary("semisimple-graded-first-order-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleGradedFirstOrderCertificate);
        binary("semisimple-graded-first-order-projection",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleGradedFirstOrderProjection);
        unary("semisimple-bimodule-gauge-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleBimoduleGaugeCertificate);
        binary("semisimple-bimodule-first-order-projection",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleBimoduleFirstOrderProjection);
        binary("semisimple-bimodule-first-order-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::semisimpleBimoduleFirstOrderCertificate);
        unary("regular-bimodule-first-order-factors",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::regularBimoduleFirstOrderFactors);
        unary("regular-bimodule-first-order-projection",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::regularBimoduleFirstOrderProjection);
        unary("conditional-majorana-charge-residual",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.StandardModelYukawaSector::majoranaChargeResidual);
        unary("conditional-majorana-charge-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.StandardModelYukawaSector::majoranaChargeCertificate);
        unary("conditional-two-point-dirac",math.complexRationals.algebra(),math.rectangularMatrices.algebra(),false,mathematics.numbers.FiniteDiracSpectralAction::twoPointDirac);
        unary("conditional-two-point-spectral-certificate",math.complexRationals.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::twoPointSpectralCertificate);
        unary("conditional-two-point-real-structure",math.unit,math.rectangularMatrices.algebra(),false,ignored->mathematics.numbers.FiniteDiracSpectralAction.twoPointRealStructure());
        unary("conditional-two-point-grading",math.unit,math.rectangularMatrices.algebra(),false,ignored->mathematics.numbers.FiniteDiracSpectralAction.twoPointGrading());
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
        unary("semisimple-odd-intertwiner-rank",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::semisimpleOddIntertwinerRank);
        unary("semisimple-commuting-right-actions",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::semisimpleCommutingRightActions);
        unary("six-sector-anomaly-polynomial",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::sixSectorAnomalyPolynomial);
        unary("six-sector-continuous-kernel",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::sixSectorContinuousKernel);
        unary("octonion-opposite-clifford-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [0]");
            return mathematics.topology.FiniteAlgebraFieldAction.octonionOppositeCliffordCertificate(task114Int(v.get(0)));
        });
        unary("labelled-skew-order",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::labelledSkewOrder);
        unary("cdt-simplex-vertex-gram",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [kind 41|32, vertex 0..4, timelike squared length]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtSimplexVertexGram(task114Int(v.get(0)),task114Int(v.get(1)),v.get(2));
        });
        unary("cdt-octonion-vertex-fibre-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::cdtOctonionVertexFibreCertificate);
        unary("pati-salam-majorana-stabilizer-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::patiSalamMajoranaStabilizerCertificate);
        unary("dixon-colour-conjugate-completion-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [alpha-odd octonion unit 4..7, quaternion unit 1..3]");
            return mathematics.topology.FiniteAlgebraFieldAction.dixonColourConjugateCompletionCertificate(task114Int(v.get(0)),task114Int(v.get(1)));
        });
        unary("cdt-foliation-compact-real-form-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [kind 41|32, vertex 0..4, timelike squared length]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtFoliationCompactRealFormCertificate(task114Int(v.get(0)),task114Int(v.get(1)),v.get(2));
        });
        unary("majorana-first-order-subalgebra-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::majoranaFirstOrderSubalgebraCertificate);
        unary("connes-order-zero-representation-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [mode 0 (M2+M2) | 1 (H+H)]");
            return mathematics.topology.FiniteAlgebraFieldAction.connesOrderZeroRepresentationClassification(task114Int(v.get(0)));
        });
        unary("native-hypercharge-unimodularity-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [mode 0 (W_U) | 1 (W_Q)]");
            return mathematics.topology.FiniteAlgebraFieldAction.nativeHyperchargeUnimodularityCertificate(task114Int(v.get(0)));
        });
        unary("octonion-unit-selector-orbit-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionUnitSelectorOrbitCertificate);
        unary("cdt-layered-sphere-circle-euler-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [number of time slices k, 3..8]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtLayeredSphereCircleEulerIndex(task114Int(v.get(0)));
        });
        unary("cdt-quaternionic-structure-full-carrier-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [kind 41|32, vertex 0..4, timelike squared length < 0]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtQuaternionicStructureFullCarrierAudit(task114Int(v.get(0)),task114Int(v.get(1)),v.get(2));
        });
        unary("majorana-first-order-goursat-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::majoranaFirstOrderGoursatCertificate);
        unary("higgs-yukawa-fluctuation-rank-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::higgsYukawaFluctuationRankCertificate);
        unary("dixon-module-axiom-commutant-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [alpha-odd octonion unit 4..7]");
            return mathematics.topology.FiniteAlgebraFieldAction.dixonModuleAxiomCommutantCertificate(task114Int(v.get(0)));
        });
        // Session 27 (T785, T789, T790, T820)
        unary("two-tier-dixon-real-structure-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [alpha-odd octonion unit 4..7]");
            return mathematics.topology.FiniteAlgebraFieldAction.twoTierDixonRealStructureCertificate(task114Int(v.get(0)));
        });
        unary("dixon-hahn-completion-commutant-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [alpha-odd unit 4..7, twist mode 0..2, window 1..64]");
            return mathematics.topology.FiniteAlgebraFieldAction.dixonHahnCompletionCommutantCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)));
        });
        unary("simplicial-euler-overlap-index-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=5) throw mathematics.core.MathFailure.invalid("Supply [surface 0..2, seed, roughness -1|0|>=2, mass>0, wilson 0|1]");
            return mathematics.topology.FiniteAlgebraFieldAction.simplicialEulerOverlapIndexCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),v.get(3),task114Int(v.get(4)));
        });
        unary("cdt-simplex-local-symmetry-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [kind 41|32, vertex 0..4, timelike squared length t2]");
            return mathematics.topology.FiniteAlgebraFieldAction.cdtSimplexLocalSymmetryCertificate(task114Int(v.get(0)),task114Int(v.get(1)),v.get(2));
        });
        // Session 28 (T826, T836-T839, T842)
        unary("octonion-defect-holonomy-centraliser-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::octonionDefectHolonomyCentraliserCertificate);
        unary("dixon-defect-holonomy-alpha-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=7) throw mathematics.core.MathFailure.invalid("Supply 7 imaginary octonion coordinates u' with |u'|^2 = 3 r^2");
            return mathematics.topology.FiniteAlgebraFieldAction.dixonDefectHolonomyAlphaCertificate(v);
        });
        unary("oriented-fold-chiral-index-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{
            if(v.dimension()!=5) throw mathematics.core.MathFailure.invalid("Supply [L 1..48, eps1 +-1, eps2 0|+-1, walls 0..L, seed]");
            return mathematics.topology.FiniteAlgebraFieldAction.orientedFoldChiralIndexCertificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2)),task114Int(v.get(3)),task114Int(v.get(4)));
        });
        unary("cst-link-fibre-naturality-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::cstLinkFibreNaturalityCertificate);
        // Session 29 (T848 A_hol classification, T849 fibre functional, T851)
        unary("g2-patch-holonomy-functor-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::g2PatchHolonomyFunctorCertificate);
        unary("simplicial-canonical-monodromy-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::simplicialCanonicalMonodromyCertificate);
        unary("fibre-functional-invariance-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::fibreFunctionalInvarianceCertificate);
        // Session 30 (T861 S_sol from (V,g,or); T862 SU(3)_n global group; T863 all graded Dixon lifts; T865-T867; T874 crystal bridge)
        unary("soldered-octonion-structure-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::solderedOctonionStructureCertificate);
        unary("dixon-graded-lift-classification-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonGradedLiftClassificationCertificate);
        // Session 31 (T876 native carrier chirality; T878/T891-T893 Two-Tier module escape)
        unary("native-carrier-chirality-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeCarrierChiralityCertificate);
        unary("dixon-module-escape-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonModuleEscapeCertificate);
        // Session 34 (T879 Clifford chirality exclusion; T880/T894/T895/T897 native gauge algebra and anomalies; T879.P4/T901 Dixon Clifford parity)
        unary("clifford-chirality-exclusion-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::cliffordChiralityExclusionCertificate);
        unary("native-gauge-anomaly-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeGaugeAnomalyCertificate);
        unary("dixon-clifford-parity-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonCliffordParityCertificate);
        unary("native-carrier-category-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeCarrierCategoryCertificate);
        unary("soldered-dirac-symbol-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::solderedDiracSymbolCertificate);
        unary("dixon-peirce-corner-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonPeirceCornerCertificate);
        // Session 36 (T911 separate-slot carrier; T913 selected-carrier anomaly locus; T912 discrete self-dual complex; T914 Dixon fold idempotent; T915 orientation torsor)
        unary("separate-slot-carrier-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::separateSlotCarrierCertificate);
        unary("separate-slot-anomaly-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::separateSlotAnomalyCertificate);
        unary("discrete-self-dual-complex-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::discreteSelfDualComplexCertificate);
        unary("dixon-fold-idempotent-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonFoldIdempotentCertificate);
        unary("orientation-torsor-carrier-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::orientationTorsorCarrierCertificate);
        // Session 37 (T919 real structure and finite-Dirac obstruction on the T911 carrier; P1)
        unary("real-structure-dirac-nogo-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::realStructureDiracNoGoCertificate);
        unary("gf3-axis-stabilizer-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::gf3AxisStabilizerCertificate);
        unary("native-spectral-bimodule-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeSpectralBimoduleCertificate);
        unary("gf3-projective-line",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::gf3ProjectiveLine);
        unary("regular-ko6-dirac",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::regularKO6Dirac);
        unary("six-block-ce-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::sixBlockCECertificate);
        unary("dixon-theta-fold-module-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonThetaFoldModuleCertificate);
        binary("whitney-normalized-mass",math.rectangularMatrices.algebra(),math.rationals.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.SimplicialCochain::whitneyNormalizedMass);
        // Session 39 (T925.D+). Extensions of the same owners; supplied doubles and comparison metrics are not native selections.
        unary("native-noncentral-grading-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::nativeNoncentralGradingCertificate);
        unary("unordered-double-swap-dirac",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.numbers.FiniteDiracSpectralAction::unorderedDoubleSwapDirac);
        unary("gf3-invariant-tensor-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::gf3InvariantTensorCertificate);
        unary("abelian-descent-casimir-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::abelianDescentCasimirCertificate);
        unary("spin-lift-plaquette-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::spinLiftPlaquetteCertificate);
        unary("dixon-native-ko6-candidate-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonNativeKo6CandidateCertificate);
        unary("whitney-two-simplex-vertex-mass",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.SimplicialCochain::whitneyTwoSimplexVertexMass);
        // Session 40 (T925.D+ audit): higher-rank GF3 tensors, Spin covering, Dixon J_q KO-6 audit, oriented two-simplex Whitney assembly.
        unary("gf3-higher-rank-tensor-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::gf3HigherRankTensorCertificate);
        unary("spin-covering-plaquette-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::spinCoveringPlaquetteCertificate);
        unary("dixon-jq-ko6-audit-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::dixonJqKo6AuditCertificate);
        binary("whitney-two-simplex-assembly",math.rectangularMatrices.algebra(),math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.SimplicialCochain::whitneyTwoSimplexAssembly);
        // Session 41 (T935+): polarised native doubling (KO candidates 0/2/4/6), its gauge-invariant KO-6 Dirac operator, multi-factor unordered double.
        unary("polarised-doubling-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::polarisedDoublingCertificate);
        unary("polarised-majorana-dirac",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::polarisedMajoranaDirac);
        unary("unordered-double-multi-factor-dirac",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ int[] d=new int[v.dimension()]; for(int i=0;i<d.length;i++) { if(!v.get(i).denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Factor sizes must be integers"); d[i]=v.get(i).numerator().intValue(); } return mathematics.representation.FiniteDiracModuli.unorderedDoubleMultiFactor(d); });
        // Session 42 (T941+): derived polarisation, order-zero enlargements, unit reduction of the singlet phase, Dixon envelope, CST spin cocycles.
        unary("polarisation-derivation-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::polarisationDerivationCertificate);
        unary("order-zero-enlargement-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::orderZeroEnlargementCertificate);
        unary("order-zero-enlargement-classification",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.representation.FiniteDiracModuli::orderZeroEnlargementTable);
        unary("singlet-phase-reduction-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.FiniteAlgebraFieldAction::singletPhaseReductionCertificate);
        unary("dixon-envelope-order-zero-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [u, v]"); return mathematics.representation.NonAssociativeBimodule.dixonEnvelopeCertificate(task114Int(v.get(0)),task114Int(v.get(1))); });
        unary("cst-spin-cocycle-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,m->task117Order(m).spinCocycleCertificate());
        // Session 43 (T969+): alternative vs ordinary order zero, Dixon colour/weak lattice and derived charge family, charge-family classifier,
        // octonion triality, edge-length simplex/Whitney metrics and CDT Wick thresholds, CST Benincasa-Dowker operator and orientation realizers.
        unary("alternative-order-zero-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [algebra code]"); return mathematics.representation.AlternativeOrderZero.certificate(task114Int(v.get(0))); });
        unary("dixon-weak-colour-lattice-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.DixonWeakColourLattice.certificate(task114Int(v.get(0))); });
        unary("dixon-derived-charge-family",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.DixonWeakColourLattice.derivedChargeFamily(task114Int(v.get(0))); });
        unary("charge-family-classification",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,mathematics.representation.ChargeFamilyClassifier::classify);
        unary("octonion-triality-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1||task114Int(v.get(0))!=1) throw mathematics.core.MathFailure.invalid("Supply [1]"); return mathematics.representation.OctonionTriality.certificate(); });
        unary("simplex-edge-whitney-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ mathematics.numbers.Rational[] a=new mathematics.numbers.Rational[v.dimension()]; for(int i=0;i<a.length;i++) a[i]=v.get(i); return mathematics.topology.SimplexEdgeGeometry.whitneyCertificate(a); });
        unary("cdt-wick-rotation-threshold",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [d, k]"); return mathematics.topology.SimplexEdgeGeometry.cdtWickThreshold(task114Int(v.get(0)),task114Int(v.get(1))); });
        unary("equilateral-regge-deficit",math.finiteVectors.algebra(),math.finiteVectors.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [d]"); return new mathematics.linear.RationalVector(mathematics.topology.SimplexEdgeGeometry.equilateralDeficit(task114Int(v.get(0)))); });
        unary("cst-benincasa-dowker-certificate",math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,m->task117Order(m).benincasaDowkerCertificate());
        unary("cst-orientation-realizer-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ int[] p=new int[v.dimension()]; for(int i=0;i<p.length;i++) p[i]=task114Int(v.get(i)); return mathematics.topology.FiniteCausalSet.orientationRealizerCertificate(p); });
        // Session 44 (T981+): Dixon module categories and polarisations, split-bimodule obstruction, Two-Tier gauge lattice, non-abelian anomalies,
        // Z_n-equivariant finite Dirac index and generation criteria, explicit CDT complexes (Kahler-Dirac index, fold defects, 2D spin transport),
        // oriented CST fibres and the exact 2D BD ensemble.
        unary("dixon-module-category-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.DixonModuleCategory.certificate(task114Int(v.get(0))); });
        unary("dixon-polarisation-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ mathematics.numbers.Rational[] a=new mathematics.numbers.Rational[v.dimension()]; for(int i=0;i<a.length;i++) a[i]=v.get(i); return mathematics.representation.DixonModuleCategory.polarisationCertificate(a); });
        unary("split-bimodule-order-zero-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [algebra code]"); return mathematics.representation.DixonModuleCategory.splitBimoduleCertificate(task114Int(v.get(0))); });
        unary("two-tier-gauge-lattice-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.TwoTierGaugeLattice.certificate(task114Int(v.get(0))); });
        unary("nonabelian-anomaly-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.NonAbelianAnomaly.certificate(task114Int(v.get(0))); });
        unary("z3-equivariant-dirac-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=6) throw mathematics.core.MathFailure.invalid("Supply [n, grading type, s, k0, k1, u]"); return mathematics.representation.EquivariantFiniteIndex.z3DiracIndex(task114Int(v.get(0)),task114Int(v.get(1)),v.get(2),task114Int(v.get(3)),task114Int(v.get(4)),task114Int(v.get(5))); });
        unary("generation-selection-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [nmax]"); return mathematics.representation.EquivariantFiniteIndex.generationSelection(task114Int(v.get(0))); });
        unary("cdt-kahler-dirac-slab-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=3) throw mathematics.core.MathFailure.invalid("Supply [d, kind, slices]"); return mathematics.topology.CDTSimplicialSlab.certificate(task114Int(v.get(0)),task114Int(v.get(1)),task114Int(v.get(2))); });
        unary("cdt-spin-transport-2d",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=2) throw mathematics.core.MathFailure.invalid("Supply [m, slices]"); return mathematics.topology.CDTSimplicialSlab.spinTransport2D(task114Int(v.get(0)),task114Int(v.get(1))); });
        unary("cst-oriented-fibre-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ int[] p=new int[v.dimension()]; for(int i=0;i<p.length;i++) p[i]=task114Int(v.get(i)); return mathematics.topology.FiniteCausalSet.orientedFibreCertificate(p); });
        unary("strip-riordan-blocking-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=4) throw mathematics.core.MathFailure.invalid("Supply [cutoff, g, k, check]"); return new mathematics.topology.CDTStripTransfer(task114Int(v.get(0)),v.get(1)).riordanBlockingCertificate(task114Int(v.get(2)),task114Int(v.get(3))); });
        unary("real-type-dirac-moduli",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()%2!=0||v.dimension()==0) throw mathematics.core.MathFailure.invalid("Supply [types..., dims...]"); int r=v.dimension()/2; int[] t=new int[r],d=new int[r]; for(int i=0;i<r;i++) { t[i]=task114Int(v.get(i)); d[i]=task114Int(v.get(r+i)); } return mathematics.representation.FiniteDiracModuli.realTypeDouble(t,d); });
        unary("cst-bd-exact-ensemble",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [nMax]"); return mathematics.topology.FiniteCausalSet.bdExactEnsemble(task114Int(v.get(0))); });
        // Session 45 (T1022+): exact self-adjoint fibre and CFS polarisation penalty, native first-order Dirac / scalar / Majorana sector,
        // Lie-algebra-cohomology input of the BRST descent, Two-Tier abelian lattice and derivation structure, native CDT soldered carrier,
        // certified Wilson-Kahler-Dirac overlap gap.
        unary("dixon-self-adjoint-fibre",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.NativeFiniteDirac.selfAdjointFibre(s45Array(v,4,"Supply [a0, x1, x2, x3]")));
        unary("cfs-polarisation-penalty",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.NativeFiniteDirac.cfsPolarisationPenalty(s45Array(v,-1,"Supply [a, b, N, (u1, u2, u3, w)...]")));
        unary("native-dirac-scalar-sector",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.NativeFiniteDirac.nativeDiracSector(task114Int(v.get(0))); });
        unary("lie-cohomology-descent",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.NonAbelianAnomaly.lieCohomologyCertificate(task114Int(v.get(0))); });
        unary("two-tier-abelian-lattice",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1) throw mathematics.core.MathFailure.invalid("Supply [u]"); return mathematics.representation.TwoTierGaugeLattice.abelianLatticeCertificate(task114Int(v.get(0))); });
        unary("two-tier-derivation-structure",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ if(v.dimension()!=1||v.get(0).signum()!=0) throw mathematics.core.MathFailure.invalid("Supply [0]"); return mathematics.representation.TwoTierGaugeLattice.derivationStructure(); });
        unary("cdt-native-soldered-carrier",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTSolderedCarrier.certificate(s45Array(v,3,"Supply [k, alpha, eps]")));
        unary("cdt-wilson-overlap-gap",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTSimplicialSlab.wilsonOverlapGap(s45Array(v,6,"Supply [d, kind, slices, r, m, weightScale]")));
        // Session 46 (T1031-T1060): glued CDT carriers, native Two-Tier chirality, CFS global bracket, Eilenberg identities, CST parity
        unary("cdt-glued-carrier-transport",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGluedCarrier.transportCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-hinge-holonomy",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGluedCarrier.holonomyCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("cdt-two-carrier-colour-weak",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGluedCarrier.twoCarrierCertificate(s45Array(v,3,"Supply [face index, alpha, eps]")));
        unary("cdt-four-copy-chiral-module",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGluedCarrier.fourCopyCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-native-fold-frame",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGluedCarrier.foldFrameCertificate(s45Array(v,2,"Supply [k, alpha]")));
        unary("cdt-spinor-dirac-transport",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGluedCarrier.spinorDiracCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("two-tier-native-chirality",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierNativeChirality.certificate(task114Int(s45Array(v,1,"Supply [u]")[0])));
        unary("cfs-polarisation-global-bracket",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSPolarisationMeasure.globalBracket(s45Array(v,-1,"Supply [a, b, N, (s, t, w, flip) x N, D, g_0..g_D]")));
        unary("cfs-two-tier-polarisation-action",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSPolarisationMeasure.twoTierAction(s45Array(v,-1,"Supply [a, b, N, (u+ (3), u- (3), w) x N]")));
        unary("eilenberg-identity-singlet-criterion",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.EilenbergIdentityAnalysis.certificate(s45Array(v,1,"Supply [algebra code]")));
        unary("cst-pfaffian-parity-label",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ int[] p=new int[v.dimension()]; for(int i=0;i<p.length;i++) p[i]=task114Int(v.get(i)); return mathematics.topology.CausalSetParity.pfaffianLabelCertificate(p); });
        unary("cst-time-reversal-incidence",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{ int[] p=new int[v.dimension()]; for(int i=0;i<p.length;i++) p[i]=task114Int(v.get(i)); return mathematics.topology.CausalSetParity.timeReversalCertificate(p); });
        unary("cst-two-dimensional-order-census",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetParity.census(task114Int(s45Array(v,1,"Supply [nMax]")[0])));
        // Session 47 (T1061-T1090): CDT chiral completion and transport field, anomaly descent, spectral couplings, triality/colour, Two-Tier chiral completion,
        //   curved causal-set ensembles and CFS global closure
        unary("cdt-hypercharge-selection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.hyperchargeSelectionCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-one-generation-representation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.oneGenerationCertificate(s45Array(v,3,"Supply [face index, alpha, ray]")));
        unary("cdt-real-structure-obstruction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.realStructureCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-scalar-sector-spectrum",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.scalarSectorCertificate(s45Array(v,10,"Supply [face index, alpha, t1..t8]")));
        unary("cdt-singlet-minimality",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.singletMinimalityCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-transport-alpha-family",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTTransportField.alphaCertificate(s45Array(v,-1,"Supply [alpha] or [0, m]")));
        unary("cdt-transport-refinement",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTTransportField.refinementCertificate(s45Array(v,2,"Supply [kind, alpha]")));
        unary("cdt-fold-patching",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTTransportField.foldPatchingCertificate(s45Array(v,2,"Supply [kind, alpha]")));
        unary("cdt-transport-dirac",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTTransportField.diracCertificate(s45Array(v,2,"Supply [kind, alpha]")));
        unary("cdt-anomaly-descent",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTAnomalyDescent.descentCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-spectral-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTAnomalyDescent.spectralCouplingCertificate(s45Array(v,3,"Supply [face index, alpha, ray]")));
        unary("triality-colour-compatibility",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TrialityColourCompatibility.certificate(s45Array(v,1,"Supply [e]")));
        unary("two-tier-colour-derivation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierChiralCompletion.colourCertificate(s45Array(v,1,"Supply [u]")));
        unary("two-tier-noncentral-charges",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierChiralCompletion.nonCentralChargeCertificate(s45Array(v,1,"Supply [u]")));
        unary("two-tier-chiral-bimodule",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierChiralCompletion.bimoduleCertificate(s45Array(v,1,"Supply [u]")));
        unary("two-tier-dirac-no-go",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierChiralCompletion.diracNoGoCertificate(s45Array(v,1,"Supply [u]")));
        unary("cst-curved-bd-ensemble",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetCurvedStructure.curvedEnsembleCertificate(s45Array(v,-1,"Supply [N, T, (a, b, c) x T]")));
        unary("cfs-kernel-scaling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSGlobalClosure.scalingCertificate(s45Array(v,2,"Supply [a, b]")));
        unary("cfs-uniform-instability",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSGlobalClosure.uniformInstability(s45Array(v,2,"Supply [gamma, lmax]")));
        unary("cfs-two-tier-reduction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSGlobalClosure.p6Reduction(s45Array(v,-1,"Supply [a, b, g0, N, (u+, u-, w) x N]")));
        unary("cfs-support-bound",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSGlobalClosure.supportBound(s45Array(v,3,"Supply [a, b, S_upper]")));
        unary("cfs-measure-stability",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSGlobalClosure.stabilityCertificate(s45Array(v,-1,"Supply [a, b, N, (x, x', w) x N]")));
        unary("cst-curved-spin-structure",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetCurvedStructure.spinStructureCertificate(s45Array(v,-1,"Supply a permutation")));
        unary("cst-incidence-two-tier-obstruction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetCurvedStructure.incidenceTwoTierCertificate(s45Array(v,-1,"Supply a permutation")));
        // Session 48 (T1091-T1120): CDT vacuum structure, refinement dynamics, continuum obstructions, gauge cohomology and spectral coefficients (P1),
        // Two-Tier representation package (P4), causal-set asymptotics and interval compression (P2/P5), CFS carrier sequence (P3/P6), slice point groups.
        unary("cdt-covariance-rank-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.covarianceRankCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-vacuum-charge-selection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.vacuumChargeCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-majorana-naturality",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.majoranaNaturalityCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-curvature-fold-selector",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTRefinementDynamics.curvatureFoldCertificate(s45Array(v,2,"Supply [kind, alpha]")));
        unary("cdt-alpha-dynamics",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTRefinementDynamics.alphaDynamicsCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("cdt-local-face-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTRefinementDynamics.localFaceClassificationCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("cdt-dirac-uniform-bound",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTContinuumObstruction.diracUniformBoundCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("cdt-chiral-index-obstruction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTContinuumObstruction.chiralIndexObstructionCertificate(s45Array(v,1,"Supply [spatial sphere 0, 1 or 2]")));
        unary("cdt-generation-multiplicity",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTContinuumObstruction.generationMultiplicityCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-higgs-potential",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.higgsPotentialCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-yukawa-moduli",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.yukawaModuliCertificate(s45Array(v,10,"Supply [face index, alpha, y1..y8]")));
        unary("cdt-bv-cohomology",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGaugeCohomology.bvCohomologyCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("cdt-spectral-action-coefficients",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTGaugeCohomology.spectralCoefficientsCertificate(s45Array(v,3,"Supply [face index, alpha, ray]")));
        unary("cdt-matter-integration",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.matterIntegrationCertificate(s45Array(v,3,"Supply [face index, alpha, ray]")));
        unary("cdt-native-bimodule",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTVacuumStructure.nativeBimoduleCertificate(s45Array(v,3,"Supply [face index, alpha, variant]")));
        unary("two-tier-operator-colour",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierRepresentationPackage.operatorColourCertificate(s45Array(v,1,"Supply [u]")));
        unary("two-tier-charge-family",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierRepresentationPackage.chargeFamilyCertificate(s45Array(v,2,"Supply [u, box]")));
        unary("two-tier-split-idempotent",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierRepresentationPackage.splitIdempotentCertificate(s45Array(v,1,"Supply [u]")));
        unary("two-tier-noncentral-dirac",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.TwoTierRepresentationPackage.nonCentralDiracCertificate(s45Array(v,1,"Supply [u]")));
        unary("cst-bd-asymptotics",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetAsymptotics.bdAsymptoticsCertificate(s45Array(v,3,"Supply [N, a, b]")));
        unary("cst-boost-connection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetAsymptotics.boostConnectionCertificate(s45Array(v,-1,"Supply [T, (a, b, c) x T]")));
        unary("cst-interval-compression",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CausalSetAsymptotics.intervalCompressionCertificate(s45Array(v,-1,"Supply a permutation")));
        unary("cfs-improved-upper-witness",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSCarrierSequence.improvedUpperCertificate(s45Array(v,-1,"Supply [a, b, N, (s, t, w, flip) x N]")));
        unary("cfs-instability-cover",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSCarrierSequence.instabilityCoverCertificate(s45Array(v,3,"Supply [den, gmaxNum, lmax]")));
        unary("cfs-dispersion-sequence",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSCarrierSequence.dispersionCertificate(s45Array(v,-1,"Supply [a, b, N, (s, t, w, flip) x N, k]")));
        unary("cfs-p6-minimiser-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSCarrierSequence.p6ClassificationCertificate(s45Array(v,-1,"Supply [a, b, N, (s, t, w, flip) x N]")));
        unary("cfs-p6-dispersion",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSCarrierSequence.p6DispersionCertificate(s45Array(v,-1,"Supply [a, b, N, (s, t, w, flip) x N, k]")));
        unary("crystallographic-slice-symmetry",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpatialSliceSymmetry.sliceSymmetryCertificate(s45Array(v,1,"Supply [which]")));
        // Session 49 (T1121-T1150): recursive one-dimensional compactification, spinor reduction and chirality, RVM vacuum dynamics, fibre spectra,
        // compactification anomalies and the independent paths P2-P6.
        unary("ccdr-canonical-dimension-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.canonicalDimensionAuditCertificate(s45Array(v,1,"Supply [k]")));
        unary("compactification-hierarchy-truncation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.hierarchyTruncationCertificate(s45Array(v,2,"Supply [b, J]")));
        unary("one-dimensional-transition",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.transitionCertificate(s45Array(v,3,"Supply [d, fibre, spin]")));
        unary("transition-composition",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.compositionCertificate(s45Array(v,3,"Supply [d, code1, code2]")));
        unary("asynchronous-cascade-confluence",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.cascadeConfluenceCertificate(s45Array(v,-1,"Supply [rule, n, levels, events]")));
        unary("rvm-canonical-equations",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.canonicalEquationsCertificate(s45Array(v,4,"Supply [w, nu, c0, ah]")));
        unary("rvm-vacuum-branches",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.vacuumBranchesCertificate(s45Array(v,4,"Supply [w, nu, c0, ah]")));
        unary("rvm-alpha-ratio",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.alphaRatioCertificate(s45Array(v,5,"Supply [alpha, nu, c0, ah, H^2]")));
        unary("rvm-compactification-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.compactificationCouplingCertificate(s45Array(v,1,"Supply [d]")));
        unary("dimension-count-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.dimensionCountCertificate(s45Array(v,2,"Supply [N, rho]")));
        unary("fibre-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.fibreClassificationCertificate(s45Array(v,1,"Supply [N]")));
        unary("clifford-dimensional-reduction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.cliffordReductionCertificate(s45Array(v,1,"Supply [D]")));
        unary("fibre-dirac-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.fibreIndexCertificate(s45Array(v,5,"Supply [type, n, open0, open1, antiperiodic]")));
        unary("chirality-inheritance",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.chiralityInheritanceCertificate(s45Array(v,-1,"Supply [D, irrep, weyl, orientation, k, codes]")));
        unary("compactification-chirality-sweep",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.chiralitySweepCertificate(s45Array(v,1,"Supply [Dmax]")));
        unary("fold-orientation-derivation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.foldOrientationCertificate(s45Array(v,1,"Supply [D]")));
        unary("fold-nonlocal-transport",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FoldTransportDynamics.nonlocalTransportCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("rvm-s-breaking-test",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.sBreakingCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("rvm-higgs-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.higgsCouplingCertificate(s45Array(v,5,"Supply [f0, f2, f4, N, lambda2]")));
        unary("compactification-chiral-matter",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.chiralMatterCertificate(s45Array(v,4,"Supply [face index, alpha, option, eps]")));
        unary("fibre-yukawa-overlaps",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.yukawaOverlapCertificate(s45Array(v,-1,"Supply [n, m, rL.., rR.., rH]")));
        unary("fibre-continuum-dirac-scale",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.continuumScaleCertificate(s45Array(v,1,"Supply [n]")));
        unary("fibre-heat-kernel-coefficients",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.heatKernelCertificate(s45Array(v,4,"Supply [face index, alpha, ray, u]")));
        unary("compactification-anomaly-inflow",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.anomalyInflowCertificate(s45Array(v,2,"Supply [face index, alpha]")));
        unary("two-tier-compactification-parity",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.twoTierParityCertificate(s45Array(v,1,"Supply [u]")));
        unary("cst-bd-symbolic-closed-form",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.bdSymbolicCertificate(s45Array(v,3,"Supply [a, b, Nmax]")));
        unary("cfs-gamma-tail-cover",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSTailAndCarrier.gammaTailCertificate(s45Array(v,1,"Supply [K]")));
        unary("cst-radical-quotient",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.radicalQuotientCertificate(s45Array(v,-1,"Supply a permutation")));
        unary("cfs-hierarchy-carrier-constraint",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSTailAndCarrier.hierarchyCarrierCertificate(s45Array(v,4,"Supply [S, T, b, J]")));
        // Session 50 (T1151-T1180): RVM covariant dynamics, bulk-slice projection, KK geometry, Pin boundary structure, native Gamma_F lift,
        // arbitrary-dimension Clifford engine, warped fibres, APS/flux indices, jet anomaly cohomology and the independent paths P2-P6.
        unary("session50-audit-dependency-graph",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.session50AuditCertificate(s45Array(v,2,"Supply [J, d]")));
        unary("ccdr-trigger-dimensions",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.triggerDimensionsCertificate(s45Array(v,1,"Supply [D]")));
        unary("rvm-covariant-dimension-general",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.covariantDimensionCertificate(s45Array(v,5,"Supply [D, w, nu, c0, ah]")));
        unary("bianchi-conservation-system",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.bianchiConservationCertificate(s45Array(v,1,"Supply [n]")));
        unary("rvm-bulk-slice-projection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.bulkSliceProjectionCertificate(s45Array(v,-1,"Supply [d, Omega_phi, W_1, .., W_m]")));
        unary("rvm-nonlinear-stability",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.nonlinearStabilityCertificate(s45Array(v,6,"Supply [D, w, nu, c0, ah, x0]")));
        unary("rvm-p1-identifiability",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.p1IdentifiabilityCertificate(s45Array(v,-1,"Supply [Om, z_1, .., z_k]")));
        unary("radion-native-stabilisation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.radionStabilisationCertificate(s45Array(v,4,"Supply [d, Lambda, T, W]")));
        unary("cdt-alpha-scale-selection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.cdtScaleCertificate(s45Array(v,1,"Supply [alpha]")));
        unary("trigger-rvm-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.triggerCouplingCertificate(s45Array(v,2,"Supply [D, nu]")));
        unary("general-cascade-confluence",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.generalCascadeCertificate(s45Array(v,-1,"Supply [rule, n, m, edges, levels, events]")));
        unary("kk-geometric-reduction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.kkGeometryCertificate(s45Array(v,2,"Supply [d, case]")));
        unary("kk-composition-commutation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.compositionGeometryCertificate(s45Array(v,1,"Supply [m]")));
        unary("fibre-pin-boundary-structure",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.pinBoundaryCertificate(s45Array(v,1,"Supply [D]")));
        unary("compactification-selection-tensor",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FoldTransportDynamics.selectionTensorCertificate(s45Array(v,-1,"Supply [n, H.., dH..]")));
        unary("op19-occupancy-isoperimetry",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FoldTransportDynamics.occupancyIsoperimetryCertificate(s45Array(v,-1,"Supply [D, U_1..U_n]")));
        unary("fold-holonomy-action",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FoldTransportDynamics.holonomyActionCertificate(s45Array(v,3,"Supply [p, q, r]")));
        unary("fold-orientation-rule",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.orientationRuleCertificate(s45Array(v,1,"Supply [D]")));
        unary("native-gamma-f-lift",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.nativeGammaLiftCertificate(s45Array(v,4,"Supply [face index, alpha, parity, type]")));
        unary("clifford-arbitrary-dimension",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.arbitraryDimensionCertificate(s45Array(v,1,"Supply [D]")));
        unary("warped-fibre-dirac-spectrum",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.warpedFibreCertificate(s45Array(v,-1,"Supply [type, n, P.., Q.., h..]")));
        unary("aps-eta-flux-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.apsFluxIndexCertificate(s45Array(v,4,"Supply [a0, a1, k1, k2]")));
        unary("generation-multiplicity-sources",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.generationSourcesCertificate(s45Array(v,1,"Supply [m]")));
        unary("derived-lift-chiral-matter",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.derivedLiftMatterCertificate(s45Array(v,3,"Supply [face index, alpha, eps]")));
        unary("jet-brst-anomaly-cohomology",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.jetAnomalyCohomologyCertificate(s45Array(v,3,"Supply [face index, alpha, n]")));
        unary("native-yukawa-localisation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.yukawaLocalisationCertificate(s45Array(v,-1,"Supply [n, P_0..P_n]")));
        unary("warped-heat-kernel-scale",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.warpedHeatKernelCertificate(s45Array(v,-1,"Supply [face, alpha, ray, d, c_b, alphaCDT, W..]")));
        unary("two-tier-commutant-grading",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.commutantGradingCertificate(s45Array(v,1,"Supply [k]")));
        unary("cst-bd-next-order",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.bdNextOrderCertificate(s45Array(v,3,"Supply [a, b, Nmax]")));
        unary("cst-patch-overlap-compatibility",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.patchOverlapCertificate(s45Array(v,-1,"Supply a permutation")));
        unary("cfs-uniform-gamma-tail",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSTailAndCarrier.uniformTailCertificate(s45Array(v,1,"Supply [L0]")));
        unary("cfs-renormalised-carrier",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSTailAndCarrier.renormalisedCarrierCertificate(s45Array(v,4,"Supply [S, T, b, J]")));
        CCDRFinitePathSession51Operations.register(this,math);
        CCDRFinitePathSession52Operations.register(this,math);
        CCDRFinitePathSession53Operations.register(this,math);
        CCDRFinitePathSession54Operations.register(this,math);
        CCDRFinitePathSession55Operations.register(this,math);
        CCDRFinitePathSession56Operations.register(this,math);
        CCDRFinitePathSession57Operations.register(this,math);
        CCDRFinitePathSession58Operations.register(this,math);
        CCDRFinitePathSession59Operations.register(this,math);
        CCDRFinitePathSession60Operations.register(this,math);
        CCDRFinitePathSession61Operations.register(this,math);
        CCDRFinitePathSession62Operations.register(this,math);
        CCDRFinitePathSession63Operations.register(this,math);
        CCDRFinitePathSession64Operations.register(this,math);
        CCDRFinitePathSession65Operations.register(this,math);
        CCDRFinitePathSession66Operations.register(this,math);
        CCDRFinitePathSession67Operations.register(this,math);
        CCDRFinitePathSession68Operations.register(this,math);
        CCDRFinitePathSession69Operations.register(this,math);
        CCDRFinitePathSession70Operations.register(this,math);
        CCDRFinitePathSession71Operations.register(this,math);
        CCDRFinitePathSession72Operations.register(this,math);
        CCDRFinitePathSession73Operations.register(this,math);
        CCDRFinitePathSession74Operations.register(this,math);
        CCDRFinitePathSession75Operations.register(this,math);
        CCDRFinitePathSession76Operations.register(this,math);
        CCDRFinitePathSession77Operations.register(this,math);
        CCDRFinitePathSession78Operations.register(this,math);
        CCDRFinitePathSession79Operations.register(this,math);
        CCDRFinitePathSession80Operations.register(this,math);
        CCDRFinitePathSession81Operations.register(this,math);
        CCDRFinitePathSession82Operations.register(this,math);
        CCDRFinitePathSession83Operations.register(this,math);
        CCDRFinitePathSession84Operations.register(this,math);
        CCDRFinitePathSession85Operations.register(this,math);
        CCDRFinitePathSession86Operations.register(this,math);
        CCDRFinitePathSession88Operations.register(this,math);
        CCDRFinitePathSession89Operations.register(this,math);
        CCDRFinitePathSession90Operations.register(this,math);
        CCDRFinitePathSession91Operations.register(this,math);
        CCDRFinitePathSession92Operations.register(this,math);
        CCDRFinitePathSession93Operations.register(this,math);
        CCDRFinitePathSession94Operations.register(this,math);
        CCDRFinitePathSession95Operations.register(this,math);
        CCDRFinitePathSession96Operations.register(this,math);
        session97=CCDRFinitePathSession97Operations.register(this,math);
        session98=CCDRFinitePathSession98Operations.register(this,math);
        session99=CCDRFinitePathSession99Operations.register(this,math);
        session100=CCDRFinitePathSession100Operations.register(this,math);
        boxFoldGeometries=carrier("CCDRBoxFoldGeometry",mathematics.topology.CCDRBoxFoldGeometry.class,"Exact box quotient geometry testing the optional occupancy-axis implication; not a physical fold",x->true);
        unary("box-fold-geometry",math.finiteVectors.algebra(),boxFoldGeometries,true,mathematics.topology.CCDRBoxFoldGeometry::new);
        unary("box-fold-from-self-extent",math.finiteVectors.algebra(),boxFoldGeometries,true,mathematics.topology.CCDRBoxFoldGeometry::fromSelfExtent);
        unary("box-fold-scores",boxFoldGeometries,math.rectangularMatrices.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::scores);
        unary("box-fold-isotropic-relaxation-scores",boxFoldGeometries,math.finiteVectors.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::isotropicRelaxationScores);
        unary("box-fold-minimizers",boxFoldGeometries,math.finiteVectors.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::minimizers);
        binary("box-anisotropic-completion-certificate",boxFoldGeometries,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.CCDRBoxFoldGeometry::anisotropicCompletionCertificate);
        binary("box-fold-occupancy-comparison",boxFoldGeometries,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.CCDRBoxFoldGeometry::occupancyComparison);
        binary("fold-coarea-law",boxFoldGeometries,math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.topology.CCDRBoxFoldGeometry::coareaQuotient);
        unary("fold-occupancy-moment",boxFoldGeometries,math.rectangularMatrices.algebra(),false,mathematics.topology.CCDRBoxFoldGeometry::secondMoments);
        law("Each path evaluates its own finite spacetime data and independent algebra input; no spacetime-to-gauge map or continuum limit is inferred.");
        law("Rooted strip transfer entries count explicit causal words; finite time blocking need not close in the original one-coupling family.");
        law("Finite causal-set Mobius matrices invert their own order zeta matrices; CFS variations differentiate the actual n=1 action on smooth spectral branches.");
    }
    /** Session 45: the entries of a finite vector (length checked when len >= 0). */
    static mathematics.numbers.Rational[] s45Array(mathematics.linear.RationalVector v,int len,String msg) {
        if(len>=0&&v.dimension()!=len) throw mathematics.core.MathFailure.invalid(msg); mathematics.numbers.Rational[] a=new mathematics.numbers.Rational[v.dimension()]; for(int i=0;i<a.length;i++) a[i]=v.get(i); return a; }
    private static int task114Int(Rational x) {
        if(!x.denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Integer entry required");
        return x.numerator().intValueExact();
    }
    /** [prefix..., periodic 0/1, layer sizes...] with the flag at position offset. */
    private static mathematics.topology.FiniteCausalTriangulation task114Strip(mathematics.linear.RationalVector v,int offset) {
        Rational flag=v.get(offset); if(!flag.equals(Rational.ZERO) && !flag.equals(Rational.ONE)) throw mathematics.core.MathFailure.invalid("Periodic flag must be 0 or 1");
        int[] layers=new int[v.dimension()-offset-1]; for(int k=0;k<layers.length;k++) layers[k]=task114Int(v.get(offset+1+k));
        return flag.equals(Rational.ONE)?mathematics.topology.FiniteCausalTriangulation.fromPeriodicLayers(layers):mathematics.topology.FiniteCausalTriangulation.fromLayers(layers);
    }
    private static mathematics.topology.FiniteCausalSet task117Order(mathematics.linear.RationalMatrix m) {
        if(m.rows()!=m.columns()) throw mathematics.core.MathFailure.invalid("Square strict-order 0/1 matrix required");
        java.util.List<int[]> pairs=new java.util.ArrayList<>();
        for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) {
            Rational x=m.get(i,j); if(x.equals(Rational.ONE)) pairs.add(new int[]{i,j}); else if(x.signum()!=0) throw mathematics.core.MathFailure.invalid("Entries must be 0 or 1");
        }
        return mathematics.topology.FiniteCausalSet.fromStrictRelations(m.rows(),pairs.toArray(new int[0][]));
    }
}
