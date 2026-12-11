package algebraflow.imp;

import algebra.concrete.ConcreteMathematics;
import algebraflow.IAlgebraFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.TwoTierAssociatorOperatorAlgebra;
import mathematics.numbers.Rational;
import java.util.Collections;

/** Uses the existing typed AlgebraFlow; no second engine or DA/O result transfer. */
public final class TwoTierFlow {
    private TwoTierFlow() { }
    /** Actual nonassociative product, scoped regular-fold module obstruction and Theta intertwiner. */
    public static IAlgebraFlow<RationalMatrix> dixonThetaFoldModuleCertificate(ConcreteMathematics m,RationalVector v) {
        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.dixon-theta-fold-module-certificate");
    }
    /** Nucleus monomials Theta L_q: necessary conditions only (square, antilinearity, fold). Not a KO-6 triple. */
    public static IAlgebraFlow<RationalMatrix> dixonNativeKo6CandidateCertificate(ConcreteMathematics m,RationalVector v) {
        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.dixon-native-ko6-candidate-certificate");
    }
    /** KO-6 audit of J_q=Theta L_q on the left regular Dixon module: J^2=-1, antiunitary, graded by L_i R_r, but order zero fails (scoped NO_GO). */
    public static IAlgebraFlow<RationalMatrix> dixonJqKo6AuditCertificate(ConcreteMathematics m,RationalVector v) {
        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.dixon-jq-ko6-audit-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> oddScalarChannels(ConcreteMathematics math,RationalMatrix descriptor,RationalMatrix potentials) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(descriptor)).performCustomResultOperation("CCDRFinitePath.semisimple-odd-scalar-channels",potentials);
    }
    public static IAlgebraFlow<RationalMatrix> nativeAnticommutatorPotential(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-anticommutator-potential",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeInvolutionDefects(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-involution-defects",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeHermitianProjection(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-hermitian-projection",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeNullProductCertificate(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-null-product-certificate",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeHermitianAnticommutatorPotential(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-hermitian-anticommutator-potential",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeInvolutionCertificate(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-involution-certificate",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeAdjointCertificate(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-adjoint-certificate",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeOrderThreeAutomorphism(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-order-three-automorphism",field);
    }
    public static IAlgebraFlow<RationalMatrix> finiteZ2GftSexticFrg(ConcreteMathematics math,RationalVector parameters) {
        return math.flow(math.finiteVectors,Collections.singletonList(parameters)).performAlgebraTransfer("CCDRFinitePath.finite-z2-gft-sextic-frg");
    }
    public static IAlgebraFlow<RationalMatrix> restrictedAnomalies(ConcreteMathematics math,RationalMatrix descriptor,RationalMatrix potentials) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(descriptor)).performCustomResultOperation("CCDRFinitePath.semisimple-restricted-anomaly-coefficients",potentials);
    }
    public static IAlgebraFlow<RationalMatrix> innerOneForms(ConcreteMathematics math,RationalMatrix operator,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(operator)).performCustomResultOperation("CCDRFinitePath.semisimple-inner-one-form-basis",descriptor);
    }
    public static IAlgebraFlow<RationalMatrix> seesawSchur(ConcreteMathematics math,RationalMatrix dirac,RationalMatrix heavy) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(dirac)).performCustomResultOperation("CCDRFinitePath.conditional-seesaw-schur",heavy);
    }
    public static IAlgebraFlow<RationalMatrix> cfsSpinProjectors(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-spin-projectors");
    }
    public static IAlgebraFlow<RationalMatrix> nativeCommutatorPotential(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-commutator-potential",field);
    }
    public static IAlgebraFlow<RationalMatrix> finiteZ2GftClosure(ConcreteMathematics math) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.unit,Collections.singletonList(mathematics.foundations.Unit.INSTANCE)),math,math.unit.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.finite-z2-gft-closure-projector");
    }
    public static IAlgebraFlow<RationalMatrix> finiteZ2GftFrg(ConcreteMathematics math,RationalVector parameters) {
        return math.flow(math.finiteVectors,Collections.singletonList(parameters)).performAlgebraTransfer("CCDRFinitePath.finite-z2-gft-quartic-frg");
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleChiralAnomalyCoefficients(ConcreteMathematics math,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(descriptor)).performOneOperandOperation("CCDRFinitePath.semisimple-chiral-anomaly-coefficients");
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleChiralIntersection(ConcreteMathematics math,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(descriptor)).performOneOperandOperation("CCDRFinitePath.semisimple-chiral-intersection");
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleGradedFirstOrderCertificate(ConcreteMathematics math,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(descriptor)).performOneOperandOperation("CCDRFinitePath.semisimple-graded-first-order-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleGradedFirstOrderProjection(ConcreteMathematics math,RationalMatrix operator,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(operator)).performCustomResultOperation("CCDRFinitePath.semisimple-graded-first-order-projection",descriptor);
    }
    public static IAlgebraFlow<RationalMatrix> cfsHermitianCoercivityCertificate(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-coercivity-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleBimoduleGaugeCertificate(ConcreteMathematics math,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(descriptor))
                .performOneOperandOperation("CCDRFinitePath.semisimple-bimodule-gauge-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleBimoduleProjection(ConcreteMathematics math,RationalMatrix operator,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(operator))
                .performCustomResultOperation("CCDRFinitePath.semisimple-bimodule-first-order-projection",descriptor);
    }
    public static IAlgebraFlow<RationalMatrix> semisimpleBimoduleCertificate(ConcreteMathematics math,RationalMatrix operator,RationalMatrix descriptor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(operator))
                .performCustomResultOperation("CCDRFinitePath.semisimple-bimodule-first-order-certificate",descriptor);
    }
    public static IAlgebraFlow<RationalMatrix> regularBimoduleProjection(ConcreteMathematics math,RationalMatrix operator) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(operator))
                .performOneOperandOperation("CCDRFinitePath.regular-bimodule-first-order-projection");
    }
    public static IAlgebraFlow<mathematics.numbers.FiniteCausalFermionSystem> cfsSphereRotate(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure,RationalVector parameters) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName())
                .performCustomMemberOperation("CCDRFinitePath.cfs-hermitian-sphere-rotate",parameters);
    }
    public static IAlgebraFlow<RationalMatrix> cfsSphereRotationJets(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName())
                .performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-sphere-rotation-jets");
    }
    public static IAlgebraFlow<RationalMatrix> cfsFixedMomentDescent(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName())
                .performAlgebraTransfer("CCDRFinitePath.cfs-fixed-moment-descent-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> conditionalMajorana(ConcreteMathematics math,RationalMatrix chargesAndMass) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(chargesAndMass))
                .performOneOperandOperation("CCDRFinitePath.conditional-majorana-charge-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> compactRadical(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input,boolean graded) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer(graded?"compact-radical-j-graded":"compact-radical-j-linear");
    }
    public static IAlgebraFlow<RationalMatrix> binaryWitness(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input,RationalMatrix candidate) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input)).performLeftProjectionOperation("binary-leibniz-witness",candidate);
    }
    public static IAlgebraFlow<RationalMatrix> compactActionCertificate(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performAlgebraTransfer("compact-action-bicommutant-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> compactActionFixedProjector(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performAlgebraTransfer("compact-action-fixed-projector");
    }
    public static IAlgebraFlow<RationalMatrix> multiplicationEnvelope(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performAlgebraTransfer("full-multiplication-envelope-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> suppliedEnvelopeSu3(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer("envelope-supplied-su3");
    }
    public static IAlgebraFlow<RationalMatrix> execute(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer("associator-preservers");
    }
    public static IAlgebraFlow<RationalMatrix> nativeTraceFormCertificate(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-trace-form-certificate",field);
    }
    public static IAlgebraFlow<RationalMatrix> nativeUniformMeasureEnergies(ConcreteMathematics math,mathematics.topology.FiniteAlgebraFieldAction action,RationalMatrix field) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.fieldActions,Collections.singletonList(action)),math,math.ccdrFinitePaths.fieldActions.getAlgebraName()).performLeftProjectionOperation("CCDRFinitePath.field-native-uniform-measure-energies",field);
    }
    public static IAlgebraFlow<RationalMatrix> anticommutationGraph(ConcreteMathematics math,RationalMatrix elements) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(elements)).performOneOperandOperation("CCDRFinitePath.carrier-anticommutation-graph");
    }
    public static IAlgebraFlow<RationalMatrix> cliffordSystemCertificate(ConcreteMathematics math,RationalMatrix elements) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(elements)).performOneOperandOperation("CCDRFinitePath.carrier-clifford-system-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> spinCentraliserProfile(ConcreteMathematics math,RationalMatrix elements) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(elements)).performOneOperandOperation("CCDRFinitePath.carrier-spin-centraliser-profile");
    }
    public static IAlgebraFlow<RationalMatrix> nativeMomentEnergyCertificate(ConcreteMathematics math,RationalMatrix factor) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(factor)).performOneOperandOperation("CCDRFinitePath.carrier-native-moment-energy-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> spinRightComplexCompatibilityForm(ConcreteMathematics math,RationalMatrix elements) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(elements)).performOneOperandOperation("CCDRFinitePath.carrier-spin-right-complex-compatibility-form");
    }
    public static IAlgebraFlow<RationalMatrix> dixonExtendedCliffordFrame(ConcreteMathematics math,Rational size) {
        return math.flow(math.rationals,Collections.singletonList(size)).performAlgebraTransfer("CCDRFinitePath.dixon-extended-clifford-frame");
    }
    public static IAlgebraFlow<RationalMatrix> dixonExtendedCliffordCertificate(ConcreteMathematics math,Rational size) {
        return math.flow(math.rationals,Collections.singletonList(size)).performAlgebraTransfer("CCDRFinitePath.dixon-extended-clifford-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> dixonExtendedSpinProfile(ConcreteMathematics math,RationalVector parameters) {
        return math.flow(math.finiteVectors,Collections.singletonList(parameters)).performAlgebraTransfer("CCDRFinitePath.dixon-extended-spin-profile");
    }
    public static IAlgebraFlow<RationalMatrix> dixonCliffordBoost(ConcreteMathematics math,Rational parameter) {
        return math.flow(math.rationals,Collections.singletonList(parameter)).performAlgebraTransfer("CCDRFinitePath.dixon-clifford-nucleus-boost");
    }
    public static IAlgebraFlow<RationalMatrix> oddCliffordVolumeCertificate(ConcreteMathematics math,RationalMatrix elements) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(elements)).performOneOperandOperation("CCDRFinitePath.carrier-odd-clifford-volume-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> spinVectorCentreCertificate(ConcreteMathematics math,RationalMatrix elements) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(elements)).performOneOperandOperation("CCDRFinitePath.carrier-spin-vector-centre-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> hermitianTripleTraceTable(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-triple-traces");
    }
    public static IAlgebraFlow<RationalMatrix> dixonHermitianCliqueProfile(ConcreteMathematics math) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.unit,Collections.singletonList(mathematics.foundations.Unit.INSTANCE)),math,math.unit.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.dixon-hermitian-clique-profile");
    }
    /** Task108 all-rank first-order (KKT) certificate at the retained nine-frame. */
    public static IAlgebraFlow<RationalMatrix> dixonNineFrameKktCertificate(ConcreteMathematics math) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.unit,Collections.singletonList(mathematics.foundations.Unit.INSTANCE)),math,math.unit.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.dixon-nine-frame-kkt-certificate");
    }
    /** Task115 facade: [m0,m1,m2, periodic 0/1, layer sizes...]; on-site chiral index law on a native CDT strip. */
    public static IAlgebraFlow<RationalMatrix> cdtOnSiteIndexLaw(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-on-site-index-law");
    }
    /** Task118 facade: complex-conjugation mirror certificate of the actual n=1 CFS action. */
    public static IAlgebraFlow<RationalMatrix> hermitianMirrorCertificate(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-mirror-certificate");
    }
    /** Task116: exact second-order (sigma-term) certificate on the 539-dim critical cone at the nine-frame, plus exact great circles. */
    public static IAlgebraFlow<RationalMatrix> dixonNineFrameSecondOrderCertificate(ConcreteMathematics math) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.unit,Collections.singletonList(mathematics.foundations.Unit.INSTANCE)),math,math.unit.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.dixon-nine-frame-second-order-certificate");
    }
    /** Task119 facade: [periodic 0/1, layer sizes...]; Kaehler-Dirac/staggered local chirality audit of the CDT cochain operator. */
    public static IAlgebraFlow<RationalMatrix> cdtKahlerDiracChiralityCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-kahler-dirac-chirality-certificate");
    }
    /** Task121 facade: [N_max]; exact E chi, E chi^2, Var chi of random 2D-order complexes. */
    public static IAlgebraFlow<RationalMatrix> cstRandomOrderEulerMoments(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-random-order-euler-moments");
    }
    /** Task122 facade: exact O(3) chirality decision of an n=1 Hermitian CFS measure and its mirror mixture. */
    public static IAlgebraFlow<RationalMatrix> hermitianChiralityCertificate(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-chirality-certificate");
    }
    /** Direction 7 facade: [d]; Pachner-invariant on-site index law Ind = chi m_0. */
    public static IAlgebraFlow<RationalMatrix> pachnerIndexLaw(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.pachner-index-law");
    }
    /** Task123 facade: [periodic 0/1, layers...]; primal+dual doubled Kaehler-Dirac complex and Hodge grading (index identically 0). */
    public static IAlgebraFlow<RationalMatrix> cdtDoubledHodgeKahlerDiracCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-doubled-hodge-kahler-dirac-certificate");
    }
    /** Task124/127/128 facade: [m,q,s,periodic,layers...]; exact Z4-gauged Ginsparg-Wilson/overlap indices via Sylvester inertia. */
    public static IAlgebraFlow<RationalMatrix> cdtGaugedOverlapIndexCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-gauged-overlap-index-certificate");
    }
    /** Task125 facade: [d], d=2,3; causal-type fibre index law under CDT foliation-preserving moves. */
    public static IAlgebraFlow<RationalMatrix> cdtFoliatedMoveIndexLaw(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-foliated-move-index-law");
    }
    /** Task125 facade: [m_v,m_s,m_t,m21,m12,periodic,layers...]; typed-fibre index on an actual strip. */
    public static IAlgebraFlow<RationalMatrix> cdtTypedFibreIndex(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-typed-fibre-index");
    }
    /** Task126 facade: [r,periodic,layers...]; support-radius-r commutant/anticommutant versus native word span. */
    public static IAlgebraFlow<RationalMatrix> cdtRangeChiralityCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-range-chirality-certificate");
    }
    /** Task137 facade: [q,s,periodic,layers...]; exact tr D_U^2, tr D_U^4 and the induced Wilson plaquette action. */
    public static IAlgebraFlow<RationalMatrix> cdtGaugedWilsonTraceCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-gauged-wilson-trace-certificate");
    }
    /** Task140/141 facade: [N_max<=8]; exact Pauli-Jordan Pfaffian distribution over random 2D orders. */
    public static IAlgebraFlow<RationalMatrix> cstPauliJordanPfaffianDistribution(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-pauli-jordan-pfaffian-distribution");
    }
    /** Task142/143/145 facade: mirror-mixture energy gap Q_S, Q_B of an n=1 Hermitian CFS measure. */
    public static IAlgebraFlow<RationalMatrix> hermitianMirrorEnergyGap(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName()).performAlgebraTransfer("CCDRFinitePath.cfs-hermitian-mirror-energy-gap");
    }
    /** Task166/167 facade: [d]; generated foliated CDT move set, typed-invariant fibres and the periodic product index (zero for even d). */
    public static IAlgebraFlow<RationalMatrix> cdtFoliatedMoveLawGeneral(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-foliated-move-law-general");
    }
    /** Task170 facade: [d, seed]; exact fourth-moment Wilson identity with order-dependent plaquette multiplicities on the d-sphere. */
    public static IAlgebraFlow<RationalMatrix> simplicialWilsonTraceCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.simplicial-wilson-trace-certificate");
    }
    /** Task164/165 facade: [periodic, layers...]; Ind(D,G)=tr G for four gradings of the single and doubled complex. */
    public static IAlgebraFlow<RationalMatrix> cdtDoubledGradingTraceCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-doubled-grading-trace-certificate");
    }
    /** Task180 facade: [a,b,c] (24 coordinates); tr(L_aL_bL_c)=8[Re((ab)c)-Re((a'b')c')]. */
    public static IAlgebraFlow<RationalMatrix> octonionLeftMultiplicationTraceLaw(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.octonion-left-multiplication-trace-law");
    }
    /** Task198-202 facade: [L, Q, q, mode, seed]; exact overlap index -sig(gamma5(D_W-1))/2 with the orientation-odd Clifford grading on the periodic square torus (shared spinor-fibre statement; not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cdtWilsonOverlapIndexCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-wilson-overlap-index-certificate");
    }
    /** Task203/204 facade: [variant]; exact distribution of the Wilson multiplicity mu_f over all vertex orderings (algebra-blind combinatorics). */
    public static IAlgebraFlow<RationalMatrix> wilsonOrderingAverageCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.wilson-ordering-average-certificate");
    }
    /** Task207/208 facade: [d]; rank M_d = floor(d/2)+floor((d-1)^2/4) = floor(d^2/4) with the sigma-eigenspace certificate (algebra-blind). */
    public static IAlgebraFlow<RationalMatrix> cdtFoliatedMoveRankTheorem(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-foliated-move-rank-theorem");
    }
    /** Task213/214 facade: [N]; certified exact census of Pf(C-C^T) over all 2D orders and the twin lemma (linear algebra shared by both routes). */
    public static IAlgebraFlow<RationalMatrix> cstTwoOrderPfaffianModularCensus(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-two-order-pfaffian-modular-census");
    }
    /** Task215/216 facade: [seed, steps, permutation...]; exact Pf(A_U)=det(iK_U) with Gaussian-rational links, gauge invariance and wall scan. */
    public static IAlgebraFlow<RationalMatrix> cstU1GaugedPauliJordanCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-u1-gauged-pauli-jordan-certificate");
    }
    /** Task243/246/252/253 facade: [L, Q, q, mode, seed]; exact overlap index versus the EXACTLY certified winding charge, gauge/C/reflection/spin-sector laws (shared spinor-fibre statement on the framed square torus; not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cdtOverlapExactChargeCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-overlap-exact-charge-certificate");
    }
    /** Task245/254 facade: [L, Q, mode, seed]; certified enclosure of sign(H), Ginsparg-Wilson identity and locality bounds (shared, not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cdtOverlapSignEnclosureCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-overlap-sign-enclosure-certificate");
    }
    /** Task250/251 facade: [L0..L3, Q12, Q34, seed]; exact 4D overlap index versus exact charge Q12*Q34 (shared, not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cdtOverlap4dExactIndexCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-overlap-4d-exact-index-certificate");
    }
    /** Task247 facade: [L]; cochain map and Kaehler-Dirac obstruction between the framed cubical torus and its triangulation (shared, algebra-blind). */
    public static IAlgebraFlow<RationalMatrix> cubicalSimplicialKahlerDiracCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cubical-simplicial-kahler-dirac-certificate");
    }
    /** Task242 (2.4) facade: [seed, permutation...]; perfect-2-matching support and cycle-cover sign theorem for det(iK_U) (shared U(1)-fibre linear algebra; not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cstGaugedPauliJordanSupportTheorem(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-gauged-pauli-jordan-support-theorem");
    }
    /** Task314-330 facade: [shape, Q, sector, seed, layers...]; native simplicial CDT spinor/overlap index on the spinor fibre (shared, algebra-blind; no Dixon-boundary statement). */
    public static IAlgebraFlow<RationalMatrix> cdtSimplicialFrameOverlapCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-simplicial-frame-overlap-certificate");
    }
    /** Task334/335 facade: [L, Q, mode, den, seed]; theorem T335 (shared, not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cdtOverlapAdmissibilityBoundCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-overlap-admissibility-bound-certificate");
    }
    /** Task369/370 facade: [seed, permutation...]; fibre parity walls (shared; P5 use: the associative H factor gives SU(2) fibres without walls). */
    public static IAlgebraFlow<RationalMatrix> cstSunFibreParityWallCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-sun-fibre-parity-wall-certificate");
    }
    /** Task373-377 facade: [seed, samples]; split n = 2 CFS mirror identity (shared CFS identity; P6 use). */
    public static IAlgebraFlow<RationalMatrix> cfsSplitSpinTwoMirrorCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cfs-split-spin-two-mirror-certificate");
    }
    /** Task382/384 facade (TWO-TIER ONLY): [0]; exact octonion-factor derivations of the actual crossed product (Q(i) H O) x| Z2 = Cent_g2(alpha) = so(4); no su(3). */
    public static IAlgebraFlow<RationalMatrix> twoTierCrossedDerivationCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.two-tier-crossed-derivation-certificate");
    }
    /** Task403 facade: [a,b,d]...; CFS -> CST: the native timelike relation can be an induced C5, hence admits no causal-order orientation (foundation swap, algebra-blind). */
    public static IAlgebraFlow<RationalMatrix> cfsTimelikeComparabilityCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cfs-timelike-comparability-certificate");
    }
    /** Task590-609 facade (TWO-TIER ONLY): [0]; complete derivation algebra of the actual crossed product: dim 26 = A_O + B_H + Z, no su(3). */
    public static IAlgebraFlow<RationalMatrix> twoTierFullDerivationCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.two-tier-full-derivation-certificate");
    }
    /** Task490-504 facade: [d, L, N, den, seed]; exact d-dim pairwise identity H^2 = 1 + sum P_{mu nu} and the bound H^2 >= 1 - (5/2) d(d-1) eps (shared, not algebra-specific). */
    public static IAlgebraFlow<RationalMatrix> cdtOverlapPairwiseAdmissibilityCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-overlap-pairwise-admissibility-certificate");
    }
    /** Task550-569/610-629 facade: [seed, permutation...]; CST site-local chirality grading exists iff height <= 2 (U(1)); non-flat U(2) fibres lift it (shared CST). */
    public static IAlgebraFlow<RationalMatrix> cstChiralityGradingCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-chirality-grading-certificate");
    }
    /** Task570-589/630-649 facade: [seed, samples]; CFS action is invariant under complex conjugation (J -> -J), which is not inner: no orientation selection (shared CFS). */
    public static IAlgebraFlow<RationalMatrix> cfsConjugationOrientationCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cfs-conjugation-orientation-certificate");
    }
    /** T720: generic graded module map rank; does not identify Dixon with an associative algebra. */
    public static IAlgebraFlow<RationalMatrix> semisimpleOddIntertwinerRank(ConcreteMathematics math,RationalMatrix input) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(input)).performOneOperandOperation("CCDRFinitePath.semisimple-odd-intertwiner-rank");
    }
    /** T719: generic semisimple representation classification, not a replacement of the Dixon product. */
    public static IAlgebraFlow<RationalMatrix> semisimpleCommutingRightActions(ConcreteMathematics math,RationalMatrix input) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(input)).performOneOperandOperation("CCDRFinitePath.semisimple-commuting-right-actions");
    }
    /** T733 shared CDT simplex geometry (no DA/O matter content). */
    public static IAlgebraFlow<RationalMatrix> cdtSimplexVertexGram(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-simplex-vertex-gram");
    }
    /** T745 (Two-Tier ONLY): actual Dixon Z2 crossed-product colour-conjugate completion; non-derivation module action. */
    public static IAlgebraFlow<RationalMatrix> dixonColourConjugateCompletionCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-colour-conjugate-completion-certificate");
    }
    /** T788 (Two-Tier ONLY): every linear action satisfying the Session 25 module axiom on the actual Dixon carrier, as the commutant algebra C. */
    public static IAlgebraFlow<RationalMatrix> dixonModuleAxiomCommutantCertificate(ConcreteMathematics math,RationalVector unit) {
        return math.flow(math.finiteVectors,Collections.singletonList(unit)).performAlgebraTransfer("CCDRFinitePath.dixon-module-axiom-commutant-certificate");
    }
    /** T751/T759 (shared octonion unit, Two-Tier view): alpha parity of u and the actual Dixon relation U u = alpha(u) U. */
    public static IAlgebraFlow<RationalMatrix> octonionUnitSelectorOrbitCertificate(ConcreteMathematics math,RationalVector unit) {
        return math.flow(math.finiteVectors,Collections.singletonList(unit)).performAlgebraTransfer("CCDRFinitePath.octonion-unit-selector-orbit-certificate");
    }
    /** T752/T753 (CDT geometry, algebra independent; P4 foundation): layered S^3 x S^1 CDT triangulation, Euler/KD index and homology. */
    public static IAlgebraFlow<RationalMatrix> cdtLayeredSphereCircleEulerIndex(ConcreteMathematics math,RationalVector k) {
        return math.flow(math.finiteVectors,Collections.singletonList(k)).performAlgebraTransfer("CCDRFinitePath.cdt-layered-sphere-circle-euler-index");
    }
    /** T726: restricted labelled skew-support order reconstruction, algebra independent. */
    public static IAlgebraFlow<RationalMatrix> labelledSkewOrder(ConcreteMathematics math,RationalMatrix input) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(input)).performOneOperandOperation("CCDRFinitePath.labelled-skew-order");
    }
    /** Task716+ facade: [L, Q, den, seed]; sharp 2D per-pair constant, exact identity and P + eps PSD (shared CDT overlap). */
    public static IAlgebraFlow<RationalMatrix> cdtOverlapSharpConstantCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-overlap-sharp-constant-certificate");
    }
    /** T789 (Two-Tier ONLY): real structure, grading, order zero and the chirality-projector first-order lemma on the actual Dixon carrier. */
    public static IAlgebraFlow<RationalMatrix> twoTierDixonRealStructureCertificate(ConcreteMathematics math,RationalVector unit) {
        return math.flow(math.finiteVectors,Collections.singletonList(unit)).performAlgebraTransfer("CCDRFinitePath.two-tier-dixon-real-structure-certificate");
    }
    /** T790 (Two-Tier ONLY): T788 module-axiom commutant on a degree window of the twisted Hahn completion D((G;sigma,tau)). */
    public static IAlgebraFlow<RationalMatrix> dixonHahnCompletionCommutantCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-hahn-completion-commutant-certificate");
    }
    /** T785.2 (shared CDT kernel): exact overlap index of the Euler-graded twisted Kaehler-Dirac operator with a non-D-commuting Wilson term. */
    public static IAlgebraFlow<RationalMatrix> simplicialEulerOverlapIndexCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.simplicial-euler-overlap-index-certificate");
    }
    /** T820 (shared CDT geometry): local simplex automorphism group, invariant edge vectors and Lambda^k invariants. */
    public static IAlgebraFlow<RationalMatrix> cdtSimplexLocalSymmetryCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cdt-simplex-local-symmetry-certificate");
    }
    /** T837/T839 (Two-Tier ONLY): coefficientwise action of the order-3 holonomy g_u' on the actual Dixon product and its alpha-compatibility. */
    public static IAlgebraFlow<RationalMatrix> dixonDefectHolonomyAlphaCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-defect-holonomy-alpha-certificate");
    }
    /** T842 (shared fold kernel): exact index of the oriented S^1/Z2 fold operator, one or two folds, with domain walls. */
    public static IAlgebraFlow<RationalMatrix> orientedFoldChiralIndexCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.oriented-fold-chiral-index-certificate");
    }
    /** T826 (CST, P5): naturality of a link-built fibre at an element of a finite causal set. */
    public static IAlgebraFlow<RationalMatrix> cstLinkFibreNaturalityCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.cst-link-fibre-naturality-certificate");
    }
    /** T848.3-4 (shared simplicial kernel, P4): canonical-transition monodromy group, hinge holonomies and colourability of a finite pseudomanifold. */
    public static IAlgebraFlow<RationalMatrix> simplicialCanonicalMonodromyCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.simplicial-canonical-monodromy-certificate");
    }
    /** T849 (shared fibre kernel, P4): associator/commutator functionals, their non-GL-invariance and sign-dependent selection. */
    public static IAlgebraFlow<RationalMatrix> fibreFunctionalInvarianceCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.fibre-functional-invariance-certificate");
    }
    /** T863 (Two-Tier ONLY): every graded lift of an octonion-factor map to the actual Dixon product needs [g, alpha] = 0; alpha-odd colour has no lift. */
    public static IAlgebraFlow<RationalMatrix> dixonGradedLiftClassificationCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-graded-lift-classification-certificate");
    }
    /** T878/T891-T893 (Two-Tier ONLY): the Dixon Z2 crossed product has no new weak singlets, Nuc = Nuc(A) + Nuc(A)U (dim 16), centre C, and every unital module is H-free (module-level escape). */
    public static IAlgebraFlow<RationalMatrix> dixonModuleEscapeCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-module-escape-certificate");
    }
    /** T879.P4/T901 (Two-Tier ONLY): omega_4 = alpha = U-conjugation on the actual Dixon product, sp_- graded lifts are Dixon derivations with alpha-even fixed space; no compact colour su(3)_{e4} commutes with sp_-. */
    public static IAlgebraFlow<RationalMatrix> dixonPeirceCornerCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-peirce-corner-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> dixonCliffordParityCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-clifford-parity-certificate");
    }
    /** T914 (Two-Tier ONLY): fold idempotent (1+s i_C n)/2 on the ACTUAL Dixon product: rank, non-nuclearity, alpha-swap, H-freeness, su3_n-fixed subspace and Theta = conj_C alpha. */
    public static IAlgebraFlow<RationalMatrix> dixonFoldIdempotentCertificate(ConcreteMathematics math,RationalVector input) {
        return math.flow(math.finiteVectors,Collections.singletonList(input)).performAlgebraTransfer("CCDRFinitePath.dixon-fold-idempotent-certificate");
    }
}
