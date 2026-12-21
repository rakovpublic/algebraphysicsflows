# Ledger S100 (170 tasks)

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

Classes: {'CONDITIONAL': 24, 'NOT_DERIVED': 23, 'PATH_DEPENDENT_OR_NO_GO': 7, 'PROVEN': 113, 'UNDERDETERMINED': 3}

| task | class | kind | evidence | dependency | note |
|---|---|---|---|---|---|
| T8061 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/SNAPSHOT_S100.json | - | live head recorded with tree / parent / groupimp-tree identity |
| T8062 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/BUNDLE_S99.json | T8061 | session99.bundle verified; S99 chain MERGE..FINAL checked against RELEASE_S99.json |
| T8063 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/AUDIT_INPUTS_S100.json | T8061 | audit inputs and prompts hashed; missing inputs recorded, not fabricated |
| T8064 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/MERGE_S100.json | T8061-T8063 | S100-MERGE public reconciliation |
| T8065 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/BASELINE_S100.json | T8064 | S99 reproduction at S100-MERGE (fresh clone; Maven chunk record in REPRO_S99.json) |
| T8066 | PROVEN | FILE | docs/audit/CORRECTIONS_S100.md | - | E29-E36 and SF1 corrections register |
| T8067 | PROVEN | FILE | docs/audit/AUTHOR_DECISIONS_S100.json | - | AD-212..218 answered, AD-219..223 DEFAULT_PENDING_AUTHOR |
| T8068 | PROVEN | FILE | docs/audit/RULEBOOK_S100.json | - | rules 182-196, locks C40-C60 |
| T8069 | PROVEN | FILE | docs/audit/ARCHITECTURE_INVENTORY_S100.md | - | regenerated inventory (S97 OccupancyTensorResult precursor; fold-occupancy-tensor-v2 rename) |
| T8070 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/SOURCE_QUOTES_S100.json | - | Q100-* quotes with line hashes |
| T8071 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/SCHEMA_S100.json | - | typed result schema |
| T8072 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/SF1_CD1_WITNESSES_S100.json | - | SF1 (1,1,1,3) and CD1 (1,2,3,5) witnesses frozen before FLOW |
| T8073 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/CAPACITY_PLAN_S100.json | - | capacity plan (E8 cap 4000, P7 exhaustive) |
| T8074 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/PREDICTIONS_S100.json | - | 16 preregistered predictions P1-P16 |
| T8075 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/TASK_PLAN_S100.json | T8061-T8074 | S100-PREREG precedes S100-FLOW |
| T8076 | PROVEN | TEST | Session100CriticalDerivationTest#occupancyTensorAndSelection | T8071 | SymmetricTensorSelection theory (exact rational spectra) |
| T8077 | PROVEN | OP | fold-occupancy-tensor-v2 | T8076 | occupancy tensor on I3 box (1,2,3,5) |
| T8078 | PROVEN | CHECK | OT1.U_offdiag_zero,OT1.symmetric | T8077 | OT1 frame identity U_aa (box frame) |
| T8079 | PROVEN | CHECK | OT1.trace | T8077 | OT1 trace identity tr U = S_total |
| T8080 | PROVEN | CHECK | OT1.U_diag | T8077 | OT1 sign structure: U positive semidefinite diagonal on positive-measure pieces |
| T8081 | PROVEN | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > occupancy-tensor | T8077 | kernel-independence certificate (kernel_claims) carried on the I1 slice |
| T8082 | CONDITIONAL | OP | fold-selection-subspace | T8077 | E_min spectral selection subspace (least-occupancy reading) |
| T8083 | PROVEN | CHECK | OT2.rayleigh | T8082 | OT2 Rayleigh: frame-axis minimum exceeds lambda_min off the eigenframe |
| T8084 | NOT_DERIVED | OP | fold-source-frame-selection | T8082 | adapted source frame not supplied: q_frame NOT_COMPUTABLE |
| T8085 | PROVEN | OP | fold-selection-codimension | T8082 | OT3 codim q(q+1)/2 - 1 (general), q - 1 (diagonal), n = 2..6 |
| T8086 | CONDITIONAL | CHECK | OT3.genericity | T8085 | matrix-space genericity not transferred to initial data |
| T8087 | CONDITIONAL | XOP | fold-selection-subspace\|[4, 0, 1, 1, 1, 3, 0] | T8082 | I1-type isotropy stratum: (1,1,1,3) q_sel = 3 |
| T8088 | CONDITIONAL | XOP | fold-selection-subspace\|[3, 0, 1, 1, 2, 0] | T8082 | I3-type isotropy: (1,1,2) q_sel = 2 |
| T8089 | PROVEN | CHECK | OT4. | T8077 | OT4 uniform box: argmin U = argmin L |
| T8090 | CONDITIONAL | XOP | fold-selection-subspace\|[5, 0, 2, 2, 3, 3, 7, 0] | T8082 | non-uniform content witness (2,2,3,3,7) |
| T8091 | CONDITIONAL | OP | fold-selection-rules | T8082 | selection-rule comparison on the I3 box (agree on this instance only) |
| T8092 | PROVEN | XOP | fold-selection-rules\|[0, 4, 0, 1, 1, 1, 3, 0] | T8072 | SF1 exact counterexample (1,1,1,3): occupancy [0,1,2] vs isoperimetric [3] |
| T8093 | PROVEN | XOP | fold-selection-rules\|[1, 4, 4] | T8092 | capacity = occupancy on uniform boxes; grid n = 4, L <= 4: 16/2/0 |
| T8094 | CONDITIONAL | XOP | fold-metric-reset\|[4, 0, 1, 1, 1, 3, 0, 1] | T8082 | selection/reset interface: PROJECTOR on E_min gives q_metric = q_sel |
| T8095 | PROVEN | OP | fold-hard-core-test | T8082 | hard-core test q_source = 1 vs q_sel |
| T8096 | CONDITIONAL | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > selection-subspace | T8082 | I1 vertical slice |
| T8097 | NOT_DERIVED | OP | fold-trigger-reached | T8082 | I3 vertical slice: vector field ABSENT (AD-212) |
| T8098 | CONDITIONAL | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > event-transversality | T8082 | E3 reclassified: on-Sigma datum BY_CONSTRUCTION (E29) |
| T8099 | PROVEN | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > selection-codimension | T8085 | SpatialFibration operation group on ConstrainedEvolutionSystem |
| T8100 | CONDITIONAL | OP | fold-compactification-amount-v2 | T8095 | compactification amount table v2: rank quantities kept separate |
| T8101 | PROVEN | TEST | Session100CriticalDerivationTest#typedGraph | T8077-T8100 | selection family registered (typed graph rows OP / ALGEBRA_OP) |
| T8102 | PROVEN | TEST | Session100CriticalDerivationTest#requiredGraphRejections | T8101 | selection graph rejections |
| T8103 | PROVEN | CHECK | OT1,OT2,OT3,OT4,SF1 | T8077-T8093 | independent checker Block B |
| T8104 | PROVEN | VERIFY | mutants:B | T8103 | Block B mutants killed |
| T8105 | PROVEN | MAVEN | s99 | T8076-T8104 | Block B regression: S99 chunk |
| T8106 | PROVEN | TEST | Session100CriticalDerivationTest#capacityTimingBurst | - | CompactificationCascadeAlgebra |
| T8107 | CONDITIONAL | OP | cascade-capacity-ratio | T8106 | capacity ratio 1 - phi = 31/61 (KK relation SOURCE_CONDITIONAL, AD-221) |
| T8108 | PROVEN | OP | fold-product-region | T8107 | product-boundary identity A_pre = l A(dV') + 2 Vol(V') |
| T8109 | CONDITIONAL | XOP | cascade-capacity-ratio\|[4, 1, 2, 3, 5, 0, 1] | T8107 | S99 61/31 reproduction at f = 0 |
| T8110 | CONDITIONAL | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > fibre-volume-area | T8107 | content transport on the I1 slice |
| T8111 | CONDITIONAL | OP | cascade-timing-branch | T8107 | timing trichotomy: f = phi UNDERDETERMINED |
| T8112 | CONDITIONAL | XOP | cascade-capacity-ratio\|[4, 1, 2, 3, 5, 3, 0] | T8107 | shortest axis maximises capacity loss; axis 3 phi = 6/61 |
| T8113 | PROVEN | CHAIN | CascadeHistory.compression-order | T8107 | compression-order lemma 39/38 |
| T8114 | NOT_DERIVED | OP | cascade-burst | T8111 | conditional burst: event-queue semantics absent |
| T8115 | PROVEN | OP | cascade-direct-vs-burst | T8114 | burst vs direct T^q: equal carrier field content |
| T8116 | UNDERDETERMINED | XOP | cascade-burst\|[4, 1, 1, 2, 3, 3, 1] | T8114 | retained-space tie at D = 5 |
| T8117 | PROVEN | CHAIN | CascadeHistory.burst-history > q-eff | T8114 | burst decomposition / q_eff additive |
| T8118 | PATH_DEPENDENT_OR_NO_GO | OP | cascade-endpoint | T8114 | endpoint CD4 tension phi_5->4 = 1001/2556 |
| T8119 | CONDITIONAL | CHECK | CD2. | T8111 | delayed branch f > phi: native timing UNDERDETERMINED |
| T8120 | PROVEN | XOP | cascade-direct-vs-burst\|[11, 7] | T8115 | direct-vs-burst operation q = 7 |
| T8121 | PATH_DEPENDENT_OR_NO_GO | XOP | cascade-endpoint\|[4, 1, 2, 3, 5, 4] | T8118 | I1 cascade (1,2,3,5) to endpoint 4 |
| T8122 | CONDITIONAL | CHECK | CD3.burst_phis | T8114 | I3 cascade (1,2,3,5,7,11,13): 4 events, phis recomputed |
| T8123 | PROVEN | CHAIN | CascadeHistory.direct-vs-burst | T8115 | hard core from cascade: carrier-level indistinguishable |
| T8124 | PROVEN | TEST | Session100CriticalDerivationTest#cascadeHistoryLaws | T8106-T8123 | cascade family registered; history laws |
| T8125 | PROVEN | TEST | Session100CriticalDerivationTest#sst100Rejections | T8124 | cascade graph rejections (numeric f, fixture into STRICT) |
| T8126 | PROVEN | TEST | Session100CriticalDerivationTest#ad205HashPreserved | - | AD-205 avalanche hash and S99 cascade regression |
| T8127 | PROVEN | CHECK | CD1,CD3,CD4 | T8107-T8123 | independent checker Block C |
| T8128 | PROVEN | VERIFY | mutants:C | T8127 | Block C mutants killed |
| T8129 | PROVEN | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > product-region-decompositi | T8108 | vertical slice cascade |
| T8130 | PROVEN | FILE | docs/audit/CASCADE_S100.md | T8106-T8129 | Block C ledger (CD1-CD4 verdicts, hypotheses) |
| T8131 | NOT_DERIVED | OP | fold-trigger-reached | - | native action / kinetic search: SOURCE_INPUT_MISSING (no quoted action, AD-212) |
| T8132 | NOT_DERIVED | FILE | docs/audit/NEW_ALGEBRA_S100.md | T8131 | NOT_CREATED[no native action]: written non-creation proof; GR_BULK Hessians comparator only |
| T8133 | CONDITIONAL | OP | fold-metric-reset | - | metric-projection-reset SINGLE (h = g - n n^T) |
| T8134 | CONDITIONAL | XOP | fold-metric-reset\|[4, 0, 1, 1, 1, 3, 0, 0] | T8133 | kernel dim = rank Pi; full q_event NOT_COMPUTABLE |
| T8135 | PROVEN | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > reset-constraint-transport | T8133 | projected-metric constraint transport (projection is not KK reduction) |
| T8136 | PROVEN | XOP | fold-hard-core-test\|[4, 0, 1, 1, 1, 3, 0] | T8133 | SINGLE completion moduli S^2 / RP^2 on q_sel = 3; PROJECTOR tension |
| T8137 | CONDITIONAL | TEST | Session100CriticalDerivationTest#firstHitAndTrigger | - | first-hit operation (FIXTURE I1 content 61; not used in STRICT) |
| T8138 | CONDITIONAL | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > first-hit | T8137 | E29 repair: S99 on-Sigma E1 relabelled BY_CONSTRUCTION |
| T8139 | NOT_DERIVED | CHAIN | ConstrainedEvolutionSystem.kasner-scalar-system(I1) > fold-reset-map | - | RVM: energy exchange not equated with entropy transfer (EoS, T, Weyl entropy absent) |
| T8140 | UNDERDETERMINED | XOP | fold-selection-subspace\|[4, 0, 1, 1, 1, 3, 0] | T8082 | no-map update: selection resolves the S99 axis only where q_sel = 1; (1,1,1,3) leaves S^2 moduli |
| T8141 | PROVEN | CHECK | NR1,FH | T8133-T8140 | independent checker / mutants Block D |
| T8142 | PROVEN | TEST | Session100CriticalDerivationTest#metricResetBothCompletions | T8133-T8141 | registration and Block D ledger |
| T8143 | PROVEN | CHAIN | FiniteCategory.invariant-plane-variety | - | FiniteCategoryAlgebra extended after ccdrFinitePaths (initialization order fixed) |
| T8144 | PROVEN | TEST | Session100CriticalDerivationTest#p7InvariantPlanesAndExtension | - | LocalCarrierAtlas: 16 complexes, 17 components, 13 shared fibres |
| T8145 | PROVEN | CHAIN | LocalCarrierAtlas.p7-atlas > equivariant-transport | T8144 | EquivariantLocalCarrierDescentAlgebra |
| T8146 | PROVEN | OP | q-invariant-plane-variety | T8145 | invariant-plane variety: 2 DETERMINED / 14 MODULI / 1 OBSTRUCTED |
| T8147 | PROVEN | CHECK | P7.moduli_dims | T8146 | fifteen component varieties: 10 x dim 6, 4 x dim 2, 1 empty |
| T8148 | PROVEN | OP | q-extension | T8146 | Q non-root extension: 8 of 81 vertices determined, no assignment |
| T8149 | PROVEN | OP | p7-path-independence | T8145 | full path-groupoid independence on fundamental cycles |
| T8150 | PATH_DEPENDENT_OR_NO_GO | OP | q-fibre-product | T8146 | Q fibre product: 6 empty, 1 unique, 6 moduli |
| T8151 | PATH_DEPENDENT_OR_NO_GO | OP | q-descent-determined | T8150 | QD1 |
| T8152 | PROVEN | CHAIN | LocalCarrierAtlas.p7-atlas > overlap-compare | T8145 | overlap recount 277 |
| T8153 | PROVEN | CHAIN | LocalCarrierAtlas.p7-atlas > cocycle | T8149 | cocycle 16 of 39 non-identity |
| T8154 | PATH_DEPENDENT_OR_NO_GO | OP | p7-descent | T8153 | global descent obstructed (also without CX15) |
| T8155 | NOT_DERIVED | CHAIN | LocalCarrierAtlas.p7-atlas > edge-selector-compatibility | T8154 | no native A1 edge selector |
| T8156 | PATH_DEPENDENT_OR_NO_GO | CHAIN | LocalCarrierAtlas.p7-atlas > obstruction-witness | T8154 | no-assignment scan: 19 of 120 pairs obstructed |
| T8157 | PROVEN | TEST | Session100CriticalDerivationTest#a3SelectorTheorem | T8154 | A3 selector theorem specification |
| T8158 | PROVEN | CHECK | A3.5_candidates | T8157 | five A3 candidates evaluated |
| T8159 | PROVEN | CHECK | A3.invariant_distinction | T8158 | A3 equivariance column |
| T8160 | PROVEN | CHECK | A3.descent_evidence_hash | T8158 | A3 existence / uniqueness tied to the run's descent hash |
| T8161 | NOT_DERIVED | OP | a3-selector-theorem | T8158-T8160 | A3_NOT_SELECTED |
| T8162 | NOT_DERIVED | CHAIN | FiniteDiracModuli(Q(i)).jgammad-constructor-input | T8161 | spectral constructor rerun: no selector output (A3_FINITE_MAP_NOT_DERIVED) |
| T8163 | PROVEN | TEST | Session100CriticalDerivationTest#p7PathIndependenceAndDescent | T8143-T8162 | descent / Q / A3 family registered |
| T8164 | PATH_DEPENDENT_OR_NO_GO | CHAIN | LocalCarrierAtlas.p7-atlas > descent-uniqueness | T8163 | graph rejections descent / A3: no local choice made |
| T8165 | PROVEN | CHECK | P7,A3 | T8146-T8161 | independent checker Block E |
| T8166 | PROVEN | VERIFY | mutants:E | T8165 | Block E mutants killed |
| T8167 | PROVEN | FILE | docs/audit/P7_DESCENT_A3_S100.md | T8143-T8166 | Block E ledger |
| T8168 | PROVEN | XOP | RootSystem(A-G).kac-coordinates\|m=4 | - | RootSystemAlgebra Kac extension |
| T8169 | PROVEN | CHAIN | RootSystem(A-G).grading-by-labels | T8168 | grade-zero subalgebra |
| T8170 | PROVEN | XOP | e8-graded-constituents\|[0, 1, 0, 0, 0, 0, 0, 0, 0] | T8169 | graded root pieces: D8, g1 = 128 |
| T8171 | PROVEN | CHAIN | MatrixLie(Q).graded-constituents | T8169 | MatrixLieRepresentationAlgebra constituents |
| T8172 | PROVEN | XOP | e8-graded-constituents\|[0, 0, 0, 0, 0, 0, 0, 0, 1] | T8170 | graded self-conjugacy: A1+E7 g1 = 112 |
| T8173 | NOT_DERIVED | OP | e8-graded-anomaly | T8171 | full applicable anomaly tests on A4+A4 (anomalous, SCAN) |
| T8174 | PROVEN | CHECK | E8.raw_per_order | T8168 | scan orders 2-10 |
| T8175 | PROVEN | OP | e8-kac-scan | T8168 | scan orders 11-16; 3285 raw / 3080 primitive |
| T8176 | NOT_DERIVED | CHECK | E8.no_native_induced | T8175 | native-induced classification: 0 NATIVE-INDUCED (no carrier induction certificate) |
| T8177 | PROVEN | CHECK | E8.multiplicity_not_family | T8175 | multiplicity report (not read as family number) |
| T8178 | PROVEN | XOP | e8-graded-constituents\|[1, 0, 0, 0, 0, 0, 0, 0, 1] | T8173 | anomaly-qualified chiral candidates: E7 + u(1), g1 = 57 (SCAN) |
| T8179 | NOT_DERIVED | OP | e8-graded-anomaly | T8176 | E8 -> SM recompute NOT_APPLICABLE (no native-induced grading) |
| T8180 | PROVEN | TEST | Session100CriticalDerivationTest#e8KacScan | T8175 | non-insertion scan: no hardcoded hypercharge / family count |
| T8181 | NOT_DERIVED | CHAIN | LocalBRSTComplex(Q).anomaly-descent | T8173 | LocalBRSTCohomologyAlgebra extension |
| T8182 | UNDERDETERMINED | XOP | e8-kac-scan\|[2, 16, 100] | T8175 | KacGradingResult: cap hit => SEARCH_INCOMPLETE |
| T8183 | PROVEN | CHECK | E8.A4+A4_record | T8168-T8182 | E8 family registered; A4+A4 record |
| T8184 | PROVEN | CHECK | E8. | T8175 | independent E8 checker (root system rebuilt from Cartan matrix) |
| T8185 | PROVEN | FILE | docs/audit/E8_KAC_SCAN_S100.md | T8168-T8184 | E8 budget and ledger |
| T8186 | PROVEN | FILE | docs/audit/evidence/session100/preregistration/SOURCE_QUOTES_S100.json | - | KA1 quote decomposition (Q99-3.7.1c) |
| T8187 | NOT_DERIVED | OP | fold-kk-action-criterion | T8186 | KA1 criterion partial: 2 of 6 source-quoted |
| T8188 | NOT_DERIVED | OP | p7-fermionic-realization | - | fermionic five-way record |
| T8189 | CONDITIONAL | CHECK | FR.five_components | T8188 | gauge representation provenance CONDITIONAL |
| T8190 | NOT_DERIVED | CHAIN | LocalCarrierAtlas.p7-atlas > fermionic-carrier-descent | T8188 | fermionic state carrier absent (bosonic dimension match only) |
| T8191 | NOT_DERIVED | OP | p7-lorentz-compatibility | T8188 | Lorentz compatibility blocked (product lemma exact, conditional) |
| T8192 | NOT_DERIVED | CHECK | FR.not_derived | T8190 | chirality of actual representation not derived (no certified grading) |
| T8193 | CONDITIONAL | CHECK | FR.Cl(3,1) | T8191 | Dirac / real structure only on the conditional product carrier |
| T8194 | NOT_DERIVED | CHECK | FR.lemma_matches | T8190 | fermionic carrier descent: absent remains absent |
| T8195 | PROVEN | OP | fold-fibre-spin-lift | - | SpinGeometryAlgebra extension: all spin structures retained |
| T8196 | NOT_DERIVED | CHECK | KA1.2_of_6 | T8187 | equivariant Dirac NOT_APPLICABLE (KA1 not met) |
| T8197 | PROVEN | OP | fold-burst-index | T8195 | index transport along burst: T^6 index 0; T^1 UNDEFINED |
| T8198 | NOT_DERIVED | CHECK | E8.A4+A4_anomalous | T8176 | anomalies on derived pieces NOT_APPLICABLE (no derived carrier); A4+A4 diagnostic only |
| T8199 | PROVEN | TEST | Session100CriticalDerivationTest#constrainedEvolutionSystemAdditions | - | E33 completion audit: six algebra extensions added |
| T8200 | PROVEN | XOP | fold-fibre-spin-lift\|[6] | T8199 | ExceptionalLie / EquivariantIndex consolidation: one op path per spin lift |
| T8201 | PROVEN | TEST | Session100CriticalDerivationTest#fermionicRealizationAndChiral | T8188-T8200 | typed result v2 |
| T8202 | PROVEN | CHAIN | SpinAtlas(Q).fold-fibre-spin-lift | T8201 | registration chiral / fermion; gauge table rejected as fermionic carrier |
| T8203 | PROVEN | CHECK | FR,SP,KA1 | T8186-T8202 | independent checker Block G |
| T8204 | PROVEN | VERIFY | mutants:G | T8203 | Block G mutants killed |
| T8205 | PROVEN | FILE | docs/audit/CHIRAL_SECTOR_S100.md | T8186-T8204 | Block G regression / ledger |
| T8206 | PROVEN | TEST | Session100CriticalDerivationTest#sst100ModesAndGate | T8076-T8205 | SST100Inputs: same-run typed entries with hashes |
| T8207 | PROVEN | CHECK | SST.inputs_hash_ok | T8206 | 10 arrow certificates, each with its exact obstruction |
| T8208 | NOT_DERIVED | SST | STRICT | T8207 | STRICT gate 0/10 |
| T8209 | CONDITIONAL | SST | SPLIT_ALL | T8207 | SPLIT_ALL 1/10 (separate; AD-85 pending) |
| T8210 | PROVEN | SST | FIXTURE | T8207 | FIXTURE record separate: 0/10, fixture gate false |
| T8211 | NOT_DERIVED | CHECK | SST.STRICT_0/10 | T8208 | common origin not derived |
| T8212 | PROVEN | CHECK | R1.hash | T8206 | evidence granularity: per-op hashes |
| T8213 | PROVEN | MAVEN | s98 | - | regressions S93-S99 (chunks s99 .. s70_79) |
| T8214 | PROVEN | CHECK | R1.upstream | T8206 | architecture acceptance: same-run upstream links |
| T8215 | PROVEN | MAVEN | focused | T8214 | Maven focused on FINAL groupimp tree |
| T8216 | PROVEN | MAVEN | all1880 | T8215 | Maven regression chunks (all1880 known NPE classified) |
| T8217 | PROVEN | CHECK |  | - | independent checker (all families) |
| T8218 | PROVEN | VERIFY | checks | T8217 | verifier |
| T8219 | PROVEN | VERIFY | mutants | T8218 | mutation suite |
| T8220 | PROVEN | FILE | mathematics-coverage/index.json | - | coverage shards |
| T8221 | PROVEN | REL | check_public_tree100.py | T8224 | public-tree profile |
| T8222 | PROVEN | REL | WEB_UPLOAD_FIXUP_S100.md | T8224 | public delta and fixup |
| T8223 | PROVEN | REL | session100.bundle | T8224 | bundle (all refs) |
| T8224 | PROVEN | REL | reproduce100.sh | T8215-T8220 | release fixpoint |
| T8225 | PROVEN | FILE | docs/audit/FOLD_EVENT_THEOREM_S100.md | T8076-T8142 | fold-event theorem document |
| T8226 | PROVEN | FILE | docs/audit/P7_DESCENT_A3_S100.md | T8143-T8167 | cascade and P7 documents |
| T8227 | PROVEN | REL | RELEASE_S100.json | T8224 | report, handoff, release manifest |
| T8228 | PROVEN | REL | hash-consistency | T8227 | hash consistency across report / handoff / manifest |
| T8229 | PROVEN | FILE | docs/audit/AUTHOR_QUESTIONS_S100.md | - | AD-224 onward |
| T8230 | PROVEN | REL | terminal | T8061-T8229 | terminal: next pointer T8231 |
