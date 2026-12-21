# Mutation report S99

Verifier: 218/218 checks, mutants 76/76 killed.

| mutant | killed by (first checks) |
|---|---|
| tidal family as ADM | L26 |
| count time-translation as physical | R172, L27 |
| count rescalings as modes | R172, L27 |
| deltaH scaling without gauge quotient | R172, L27 |
| force positive kinetic metric | R173 |
| label Euclidean log-extent metric NATIVE | R173 |
| drop DeWitt scalar block | ALG.kinetic_metric_dewitt_I1 |
| most-negative-eigenvalue direction | PIPE.E3_not_derived |
| skip transversality | R170, N170, ALG.i1_17_ops |
| tangential crossing as transversal | R170 |
| rank(I-dR) without identification | L37 |
| directional multiplicity from scalar chi | L36 |
| near-coincident times simultaneous | L38 |
| separate-region events as one fold | L38 |
| phase-space rank as spatial rank | L30 |
| q_sat = q_event without proof | L36 |
| hard-code q_event=1 as derived | R171 |
| q_event = q_eff | L35 |
| hard-code q=1 in an op | L29 |
| N_events = D-4 as prediction | R171 |
| genericity as derivation | R175, L31 |
| tie-orbit as selection rule | R176 |
| BKL bounce counted as a fold | OPS.bkl_not_fold |
| comparator closing a STRICT arrow | SST.strict_0 |
| D >= 11 as explanation | R174 |
| quiescence without truncation caveat | OPS.quiescence_truncated |
| KK drops scalar / field metric | PIPE.kk_non_vacuum_field_metric |
| denominator positivity from p_a <= 1 | L34, ARROW.fold-kk-reduce.strict_consistent |
| renormalised exponents | PIPE.retrigger_post_fold |
| silent -1 selection fall-through | L28 |
| retrigger on pre-fold state | PIPE.retrigger_post_fold |
| relaxation tolerance inserted | PIPE.relaxation_absent |
| collapse timing branches | PIPE.timing_kept |
| post/pre ratio multiplicative | PIPE.ratio_definition |
| fold-avalanche calls legacy builder | REP.E28_reroute_source |
| avalanche hash drift | REP.E28_hash |
| fixture provenance consumed by STRICT | SST.fixture_not_in_strict, ARROW.fold-event-theorem.strict_consistent |
| assign Q plane at non-root vertex | R177 |
| skip holonomy check | R177 |
| skip triangle composition | L32 |
| clique closure | L32 |
| global descent with nonzero cocycle | ARROW.q-global-descent.strict_consistent |
| selector references star 71 | R178, SRC.no_star_index[A3SpectralBridge] |
| invariant used as selector | R178 |
| Kempf = HN without model equivalence | PIPE.kempf_model |
| comparator rigidity as construction | ARROW.a3-spectral-triple-constructor.strict_consistent, PIPE.constructor_not_derived |
| skip a spectral-triple axiom | ALG.spectral_axioms |
| selector upstream hash forged | PIPE.selector_upstream |
| W_0 classes as G_0 orbits outside Vinberg scope | R179 |
| Vinberg on a nilpotent carrier | R179, PIPE.vinberg_scope |
| completeness without coverage certificate | R179 |
| merge non-conjugate same-type subsystems | PIPE.e8_non_conjugate_kept |
| chirality from the adjoint 248 | R180 |
| hard-code SM subgroup / hypercharge | SRC.no_sm_data[E8SubsystemClassification] |
| exceed the E8 budget silently | PIPE.e8_77_classes |
| insert a fixed point / orbifold | OPS.torus_flat_zero |
| choose a spin structure silently | OPS.spin_both |
| non-native action | R180, L34 |
| nonzero index on flat torus | OPS.torus_flat_zero |
| non-abelian gauge from torus isometries | OPS.torus_flat_zero |
| anomaly on an underived representation | PIPE.anomaly_on_derived |
| trivially true predicate | SRC.no_trivial_predicate[ConstrainedEvolutionEventAlgebra] |
| omit ConstrainedEvolutionEventAlgebra from ConcreteMathematics | ARCH.in_concrete_mathematics |
| omit the S99 registrar | ARCH.registrar_wired |
| bypass MathTool / typed graph | GRAPH.87_nodes, GRAPH.kinds |
| fixture point inside a production op | L29 |
| shared generic evidence for several tasks | R181, L33 |
| run Maven on a non-FINAL tree | MVN.tree_is_final |
| cite a ref absent from the bundle / missing doc | DOC.Session98_audit.md |
| Maven chunk failure masked | MVN.chunks_pass |
| all1880 masked | MVN.all1880_classified |
| CI claimed | MVN.ci_not_run |
| ledger gap | LED.170_contiguous |
| AD-97 adopted | SST.ad97_not_yet |
| pointer drift | PTR.T8061 |
| independent checker failing | CHK.independent_all_pass |
