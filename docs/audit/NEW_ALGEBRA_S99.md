# New algebra S99: ConstrainedEvolutionEventAlgebra

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

- class `algebra.concrete.ConstrainedEvolutionEventAlgebra extends ConcreteAlgebra<ConstrainedEvolutionSystem>`; field `constrainedEvolutionEvents` in `ConcreteMathematics`
  (MathTool discovery: algebra name `ConstrainedEvolutionSystem`); carrier `mathematics.topology.ConstrainedEvolutionSystem` (configuration, polynomial constraints, rational vector
  field with time form, kinetic metric, saturation functional, directional data, reset maps; per-part provenance).
- predicate: constraint-preservation certificate (L_F h_j in the constraint ideal over Q, `PolynomialIdealCertificates`), not `x -> true`.
- constructors: kasner-scalar-system, bianchi-ii-system, proper-time-system; 17 operations; 6 executable laws (Session99CriticalDerivationTest#constrainedEvolutionEventAlgebra).
- vertical slices: I1 (GR_BULK Kasner-scalar, K_(5,0)) and I3 (CCDR V_5: native ABSENT statuses kept; KK comparator data in a separate provenance branch).
- extensions (section 6.5): (a) ReductiveIncidenceInvariant: selector/HM/Kempf scope ops; (b) TannakianReconstruction: Q transport, intertwiner, cocycle, global descent;
  (c) ExceptionalLieRepresentation: parametrisation, Weyl orbit/stabiliser, centraliser, Vinberg conjugacy; (d) EquivariantIndex: spin lift, derived anomaly, KK action;
  (e) SpectralTripleDeformation: constructor, axioms, native deformation definition. Q-descent ops live on TannakianReconstruction (FiniteCategoryAlgebra not extended: field
  initialisation order).

| chain | status |
|---|---|
| kasner-scalar-system(I1) > constraint-manifold | CONSTRAINT_MANIFOLD_REGULAR[K_{5,0}, rank 2 of 2, tangent dimension 6] |
| kasner-scalar-system(I1) > constraint-preservation | CONSTRAINTS_PRESERVED[L_F h_j in (h_1..h_k) over Q, 2 certificates] |
| kasner-scalar-system(I1) > kinetic-metric | METRIC_SIGNATURE[(3,1,0) on the rate coordinates; restricted to the constraint tangent at the base point: (2,0 |
| kasner-scalar-system(I1) > constrained-hessian | CONSTRAINED_LINEARISATION[T C_D invariant under DF, tangent dimension 6, base point not an equilibrium: linear |
| kasner-scalar-system(I1) > flow | FLOW_EXACT[monomial flow on C_D: [a_1 ~ tau^-1, a_2 ~ tau^1, a_3 ~ tau^1, a_4 ~ tau^1], u = e^s = tau^2; auton |
| kasner-scalar-system(I1) > saturation | SATURATION_FUNCTIONAL[chi = N / Dn, chi(base) = 1; content law FIXTURE:FIXTURE[chi = c / A(a): uniform box con |
| kasner-scalar-system(I1) > trigger-surface | TRIGGER_SURFACE[regular; first event backward NONE, forward NONE, base on Sigma] |
| kasner-scalar-system(I1) > spatial-fibration | SPATIAL_FIBRATION[X_D = (a_1, a_2, a_3, a_4), dimension 4; 4 candidate quotient maps] |
| kasner-scalar-system(I1) > directional-saturation | DIRECTIONAL_SATURATION_DATA_ABSENT[ABSENT[DIRECTIONAL_SATURATION_DATA_ABSENT: CCDR supplies only the scalar ch |
| kasner-scalar-system(I1) > transversality | TRANSVERSE[1 crossing(s): sign of chi' decided exactly from L_F(Dn - N) at the isolated root] |
| kasner-scalar-system(I1) > fold-direction | DIRECTION_RULE_NOT_DERIVED[source directional saturation data chi_a; omega_a domain and normalisation (Q99-3.7 |
| kasner-scalar-system(I1) > reset-map | NATIVE_RESET_ABSENT[q_event^native NOT_COMPUTABLE]; comparators 4 (q_event^cmp = spatial fibre dimension n - r |
| kasner-scalar-system(I1) > post-fold-carrier | POST_FOLD_CARRIER[K_{5,0} -> K_{4,1} by KK_CIRCLE[axis 1]] |
| kasner-scalar-system(I1) > relaxation | RELAXATION_LAW_ABSENT[ABSENT[RELAXATION_LAW_ABSENT: no relaxation criterion in the source]] |
| kasner-scalar-system(I1) > retrigger | RETRIGGER_IMMEDIATE[chi+ = 61/31 >= 1 at x+ = R(x-)] |
| kasner-scalar-system(I1) > event-sequence | EVENT_SEQUENCE[N_events = 1, q_eff = 1; stop ENDPOINT[d = 4]] |
| kasner-scalar-system(I1) > simultaneous-rank | SIMULTANEOUS_RANK_UNDEFINED[directional saturation data absent: q_sat not computable; q_event^native NOT_COMPU |
| ConstrainedEvolutionSystem.bianchi-ii-system > flow [3, -1/3, 2/3, 2/3 | NOT_INTEGRABLE_EXACTLY[NO_EXTENT_RATE_PAIRS; no rational closed form from the field structure] |
| ConstrainedEvolutionSystem.bianchi-ii-system > constraint-preservation | CONSTRAINTS_PRESERVED[L_F h_j in (h_1..h_k) over Q, 2 certificates] |
| ConstrainedEvolutionSystem.proper-time-system > flow [4, 3, -1/3, 2/3, | FLOW_EXACT[non-autonomous proper-time form: two-time composition Phi_{t2,t1} o Phi_{t1,t0} = Phi_{t2,t0} holds |
| TannakianReconstruction(Q(i)).global-q-descent [] | GLOBAL_Q_DESCENT_OBSTRUCTED[LOCAL_DATA_ABSENT on 15 of 17 components (no unique invariant 2-plane); overlap gr |
| TannakianReconstruction(Q(i)).cocycle-obstruction [] | COCYCLE_TRIVIAL[1 certified overlap(s) (identities on common fibres), 0 failing; triple overlaps compose ident |
| ExceptionalLieRepresentation(Q).weyl-orbit-stabiliser [1] | WEYL_ORBIT_STABILISER[class 1 (D7): \|N_W\| = \|W(Psi)\| \|W(Psi-perp)\| \|A\| = 322560 * 1 * 2, orbit 1080] |
| ExceptionalLieRepresentation(Q).centraliser-classification [1] | CENTRALISER[class 1 (D7): roots orthogonal to the subsystem form 0 (0 roots), torus 1; centraliser of the regu |
| ExceptionalLieRepresentation(Q).vinberg-conjugacy [] | E8_CARRIERS_COVERED[admissible class: 87 root-support carriers (W_0-class representatives in g_1); every gener |
| EquivariantIndex(Q).derived-anomaly [1] | ANOMALY_TRACES_ON_CHIRAL_CANDIDATE[CHIRAL_CANDIDATE[g_1, g_2, g_3, g_4][G_0 = 2A4 (from the grade-0 roots); g_ |
| EquivariantIndex(Q).spin-lift [1] | SPIN_LIFTS[circle of radius 1: PERIODIC (charges n/r, 1 zero mode, trivial lift cocycle) and ANTIPERIODIC (cha |
| SpectralTripleDeformation(Q).native-deformation-definition [] | NATIVE_DEFORMATION_NOT_DEFINED[no quoted source passage defines a deformation of a finite spectral triple or o |
| SpectralTripleDeformation(Q).spectral-triple-axioms [1, 1, 1, 0, 1, 1, | SPECTRAL_TRIPLE_AXIOMS_HOLD[supplied: order zero true, first order true, J^2 = 1, JD = 1 DJ, J Gamma = 1 Gamma |
