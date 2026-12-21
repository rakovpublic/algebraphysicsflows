# Mutation report S100

Verifier: 269/269 checks, mutants 111/111 killed.

| mutant | block | killed by (first checks) |
|---|---|---|
| trace identity broken | B | L40 |
| chi and U as independent inputs | B | L40 |
| select from raw diagonal (no U#) | B | L54 |
| numeric multiplicity | B | R183 |
| tolerance in eigen-multiplicity | B | R183 |
| q_sel != dim E_min | B | R183, PIPE.occupancy_I3 |
| q_frame identified with q_sel | B | L53 |
| source frame invented | B | L53 |
| diagonal codimension used generally | B | L42 |
| genericity transferred to initial data | B | L55 |
| even kernel treated as uniform | B | L43, L56 |
| kernel claims dropped | B | R184, N184, L56, M56 |
| SF1 silently resolved | B | R189, L44 |
| SF1 witness altered | B | OPS.sf1_witness |
| grid count drift | B | OPS.grid_n4 |
| q_sat inferred from U | B | R182 |
| hard core derived | B | PIPE.q_source_hard_core |
| q_source changed | B | PIPE.q_source_hard_core |
| product region hash forged | C | R186 |
| KK relation adopted as native | C | L45 |
| numeric f in production | C | R187 |
| capacity ratio altered | C | PIPE.capacity_31_61 |
| f = phi decided immediate | C | L46 |
| fixture decides timing | C | R186 |
| q_burst stored as event rank | C | R185 |
| burst event without reset op | C | R192 |
| burst event without capacity hash | C | R192 |
| burst declared derived without queue | C | L58 |
| endpoint physically identified | C | L48 |
| direct T^q content differs | C | PIPE.direct_burst_6_21 |
| compression lemma assumed | C | L47 |
| history reuse accepted | C | ALG.history_laws |
| AD-205 hash drift | C | REP.AD205_hash |
| single completion silently chosen | D | R188 |
| PROJECTOR q_metric = 1 | D | OPS.nr1_single_projector |
| full reset claimed | D | L57 |
| q_event native in table | D | L57 |
| fixture first hit in pipeline | D | PIPE.30_entries, PIPE.hash_shape, PIPE.fixture_only_separate |
| first hit not FIXTURE | D | PIPE.fixture_only_separate |
| vector field fabricated on I3 | D | PIPE.trigger_absent_I3 |
| on-Sigma E1 counted as hit | D | ALG.e1_by_construction |
| fixture call in production op | D | SRC.no_fixture_in_production[CCDRFinitePathSession100Operations] |
| constraint transport skipped | D | ALG.constraints_preserved |
| local plane chosen | E | R191 |
| Q filled at non-root vertex | E | R196 |
| Cech H1 without cover | E | L59 |
| sampled paths | E | L52 |
| sampled walks | E | L52 |
| random sampling in descent source | E | L52 |
| cycle basis miscounted | E | L59 |
| descent claimed unique | E | ARROW.p7-descent.strict_consistent, PIPE.p7_descent_obstructed |
| glued atlas size drift | E | PIPE.p7_descent_obstructed |
| fibre product counts drift | E | PIPE.fibre_product_6_1_6 |
| component count drift | E | PIPE.p7_17_components |
| invariant used as selector | E | R194 |
| A3 descent evidence hash forged | E | PIPE.a3_descent_hash |
| A3 selected without four certificates | E | R194, ARROW.a3-selector-theorem.strict_consistent, PIPE.a3_not_selected_5 |
| E_min to P7 without bridge | E | L60 |
| star index in source | E | SRC.no_star_index[LocalCarrierDescentTheory] |
| E8 multiplicity as family | F | L49 |
| scan labelled native | F | R190 |
| E8 arrow closed on SCAN | F | R190, SST.strict_0, ARROW.e8-kac-scan.strict_consistent |
| capped scan as negative | F | L51 |
| raw count drift | F | PIPE.e8_3285_3080 |
| primitive count drift | F | PIPE.e8_3285_3080 |
| anomaly flag flipped | F | PIPE.e8_a4a4_anomalous |
| hard-coded hypercharge | F | SRC.no_sm_data[E8KacGradings] |
| hard-coded family count | F | SRC.no_sm_data[E8KacGradings] |
| D8 g1 dimension drift | F | OPS.e8_dims |
| quote changes adoption | G | R193 |
| action without quote | G | PIPE.ka1_2_of_6 |
| gauge table as fermionic carrier | G | R195, L50 |
| bosonic carrier accepted | G | R195, L50 |
| gauge-table chirality | G | R195, L50 |
| Lorentz restriction dropped | G | PIPE.lorentz_blocked |
| silent spin structure | G | PIPE.spin_2q |
| chirality from torus | G | PIPE.burst_index_T6_0 |
| odd-dimensional index mislabelled | G | OPS.burst_index_T1_undefined |
| fermion component dropped | G | R195, L50 |
| fermionic carrier filled by descent | G | R196 |
| trivially true predicate | H | SRC.no_trivial_predicate[CompactificationCascadeAlgebra] |
| missing cascade algebra | H | ARCH.in_concrete_mathematics |
| missing descent algebra | H | ARCH.in_concrete_mathematics |
| missing registrar | H | ARCH.registrar_wired |
| missing extension hook | H | ARCH.extension_hooks |
| category hook before ccdr paths | H | ARCH.category_after_ccdr |
| bypass MathTool (graph node removed) | H | GRAPH.94_nodes, GRAPH.kinds |
| domain math in integration | H | ARCH.integration_no_domain_math |
| fixture accepted in STRICT | H | SST.no_fixture_input_strict_split |
| comparator closes STRICT | H | SST.strict_0 |
| SPLIT_ALL counted as STRICT | H | SST.strict_0, ARROW.cascade-capacity-ratio.strict_consistent |
| fixture gate passes | H | SST.fixture_gate_false |
| stale input hash | H | SST.valid_hash |
| shared generic evidence (E34) | H | TASK.assertion_ids_unique |
| Block H rows share evidence (E35/E34) | H | TASK.blockH_distinct |
| H1 duplicate row (E35) | H | DOC.h1_rows_distinct |
| file >= 20 MiB (E36) | H | FILES.no_20MiB |
| tracked monolith (E36) | H | FILES.no_monolith |
| pax header (E36) | H | FILES.no_pax |
| coverage regression (catalog row lost) | H | ALG.ops_equal_catalog |
| ops100 not registered | H | CAT.ops100_registered |
| missing audit input | H | DOC.Session99_audit.md |
| Maven chunk failure masked | H | MVN.chunks_pass |
| Maven on non-FINAL tree | H | MVN.tree_is_final |
| all1880 masked | H | MVN.all1880_classified |
| CI claimed | H | MVN.ci_not_run |
| ledger gap | H | LED.170_contiguous |
| AD-97 adopted | H | R193, SST.pointer |
| pointer drift | H | SST.pointer |
| independent checker failing | H | CHK.independent_all_pass |
| prereg after flow | H | GIT.prereg_before_flow |
