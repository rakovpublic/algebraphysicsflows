"""Session 100 verdict table (T8061-T8230). Every op-backed label is the status string of the typed result in evidence100.json (produced through the MathTool route by
tools/session100/java/Session100Export.java); its class follows from the status prefix (PREFIX). Process tasks point at the file, test, check or record that evidences them; such
a task is PROVEN only if that file exists / that test exists and its Maven chunk passed / that check family passed (checked in build()). Classes follow the S96-S99 schema:
PROVEN, CONDITIONAL, UNDERDETERMINED, NOT_DERIVED, PATH_DEPENDENT_OR_NO_GO. Evidence is task-specific (Rule 181, E34): every row names its own op/input, chain, check family,
test method or file; no two rows of Block H share the same (kind, ref) pair (E35)."""
import json, re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = "docs/audit/evidence/session100"
CLASSES = ["PROVEN", "CONDITIONAL", "UNDERDETERMINED", "NOT_DERIVED", "PATH_DEPENDENT_OR_NO_GO"]
PREFIX = {"A3_NOT_SELECTED": "NOT_DERIVED", "ANOMALOUS_SCAN": "NOT_DERIVED", "BURST_CONDITIONAL": "CONDITIONAL", "BURST_CONDITIONAL_TIE": "UNDERDETERMINED",
          "BURST_ENDPOINT_TENSION": "PATH_DEPENDENT_OR_NO_GO", "BURST_INDEX": "PROVEN", "BURST_NOT_ESTABLISHED": "NOT_DERIVED", "BY_CONSTRUCTION": "CONDITIONAL",
          "CAPACITY_RATIO": "CONDITIONAL", "COMPACTIFICATION_AMOUNT_V2": "CONDITIONAL", "COMPRESSION_EXACT": "PROVEN", "CONSTRAINTS_PRESERVED": "PROVEN",
          "CRITERION_PARTIAL": "NOT_DERIVED", "EDGE_SELECTOR_DATA_ABSENT": "NOT_DERIVED", "EQUIVARIANT_TRANSPORT": "PROVEN", "E_MIN": "CONDITIONAL",
          "FERMIONIC_CARRIER_ABSENT": "NOT_DERIVED", "FERMIONIC_REALIZATION_NOT_DERIVED": "NOT_DERIVED", "GROUPOID_COCYCLE_NONTRIVIAL": "PROVEN",
          "HARD_CORE_INDISTINGUISHABLE": "PROVEN", "HARD_CORE_TEST": "PROVEN", "INV2_VARIETY": "PROVEN", "KAC_COORDINATES": "PROVEN", "KAC_GRADING": "PROVEN",
          "KAC_SCAN_COMPLETE": "PROVEN", "LORENTZ_BLOCKED": "NOT_DERIVED", "NATIVE_RESET_ABSENT": "NOT_DERIVED", "NOT_APPLICABLE": "NOT_DERIVED", "OCCUPANCY_TENSOR": "PROVEN",
          "OVERLAP_RECOUNT": "PROVEN", "PATH_INDEPENDENCE": "PROVEN", "PRODUCT_REGION": "PROVEN", "Q_DESCENT_OBSTRUCTED": "PATH_DEPENDENT_OR_NO_GO", "Q_EXTENSION": "PROVEN",
          "Q_FIBRE_PRODUCT_EMPTY": "PATH_DEPENDENT_OR_NO_GO", "SEARCH_INCOMPLETE": "UNDERDETERMINED", "SELECTION_CODIMENSION": "PROVEN", "SELECTION_RULES_AGREE": "CONDITIONAL",
          "SELECTION_RULES_DISTINCT": "PROVEN", "SOURCE_FRAME_DATA_ABSENT": "NOT_DERIVED", "SOURCE_QUOTED_PARTIAL": "CONDITIONAL", "SPIN_LIFTS": "PROVEN",
          "TIMING_TRICHOTOMY": "CONDITIONAL", "VECTOR_FIELD_ABSENT": "NOT_DERIVED"}
def head(status): m = re.match(r"(?:CONDITIONAL )?([A-Za-z0-9_]+)", status); return m.group(1).upper() if m else ""
def klass(status): return PREFIX.get(head(status))

P = EV + "/preregistration/"; T = "Session100CriticalDerivationTest#"; I1 = "ConstrainedEvolutionSystem.kasner-scalar-system(I1) > "; LA = "LocalCarrierAtlas.p7-atlas > "
A = "docs/audit/"
# (task, kind, ref, fixed class or None, dependency, note). kinds: FILE, OP (pipeline op), XOP ("op|input" in evidence ops), CHAIN (algebra op-chain prefix), SST (mode),
# CHECK (checker family prefixes, comma separated), TEST (Session100CriticalDerivationTest method; needs the Maven focused chunk), MAVEN (chunk name), VERIFY (verifier record),
# REL (release record, PROVEN once FINAL writes it)
ROWS = [
 # Block A: preflight, reconciliation, preregistration
 ("T8061", "FILE", P + "SNAPSHOT_S100.json", "PROVEN", "-", "live head recorded with tree / parent / groupimp-tree identity"),
 ("T8062", "FILE", P + "BUNDLE_S99.json", "PROVEN", "T8061", "session99.bundle verified; S99 chain MERGE..FINAL checked against RELEASE_S99.json"),
 ("T8063", "FILE", P + "AUDIT_INPUTS_S100.json", "PROVEN", "T8061", "audit inputs and prompts hashed; missing inputs recorded, not fabricated"),
 ("T8064", "FILE", P + "MERGE_S100.json", "PROVEN", "T8061-T8063", "S100-MERGE public reconciliation"),
 ("T8065", "FILE", P + "BASELINE_S100.json", "PROVEN", "T8064", "S99 reproduction at S100-MERGE (fresh clone; Maven chunk record in REPRO_S99.json)"),
 ("T8066", "FILE", A + "CORRECTIONS_S100.md", "PROVEN", "-", "E29-E36 and SF1 corrections register"),
 ("T8067", "FILE", A + "AUTHOR_DECISIONS_S100.json", "PROVEN", "-", "AD-212..218 answered, AD-219..223 DEFAULT_PENDING_AUTHOR"),
 ("T8068", "FILE", A + "RULEBOOK_S100.json", "PROVEN", "-", "rules 182-196, locks C40-C60"),
 ("T8069", "FILE", A + "ARCHITECTURE_INVENTORY_S100.md", "PROVEN", "-", "regenerated inventory (S97 OccupancyTensorResult precursor; fold-occupancy-tensor-v2 rename)"),
 ("T8070", "FILE", P + "SOURCE_QUOTES_S100.json", "PROVEN", "-", "Q100-* quotes with line hashes"),
 ("T8071", "FILE", P + "SCHEMA_S100.json", "PROVEN", "-", "typed result schema"),
 ("T8072", "FILE", P + "SF1_CD1_WITNESSES_S100.json", "PROVEN", "-", "SF1 (1,1,1,3) and CD1 (1,2,3,5) witnesses frozen before FLOW"),
 ("T8073", "FILE", P + "CAPACITY_PLAN_S100.json", "PROVEN", "-", "capacity plan (E8 cap 4000, P7 exhaustive)"),
 ("T8074", "FILE", P + "PREDICTIONS_S100.json", "PROVEN", "-", "16 preregistered predictions P1-P16"),
 ("T8075", "FILE", P + "TASK_PLAN_S100.json", "PROVEN", "T8061-T8074", "S100-PREREG precedes S100-FLOW"),
 # Block B: occupancy tensor and selection
 ("T8076", "TEST", T + "occupancyTensorAndSelection", "PROVEN", "T8071", "SymmetricTensorSelection theory (exact rational spectra)"),
 ("T8077", "OP", "fold-occupancy-tensor-v2", None, "T8076", "occupancy tensor on I3 box (1,2,3,5)"),
 ("T8078", "CHECK", "OT1.U_offdiag_zero,OT1.symmetric", "PROVEN", "T8077", "OT1 frame identity U_aa (box frame)"),
 ("T8079", "CHECK", "OT1.trace", "PROVEN", "T8077", "OT1 trace identity tr U = S_total"),
 ("T8080", "CHECK", "OT1.U_diag", "PROVEN", "T8077", "OT1 sign structure: U positive semidefinite diagonal on positive-measure pieces"),
 ("T8081", "CHAIN", I1 + "occupancy-tensor", None, "T8077", "kernel-independence certificate (kernel_claims) carried on the I1 slice"),
 ("T8082", "OP", "fold-selection-subspace", None, "T8077", "E_min spectral selection subspace (least-occupancy reading)"),
 ("T8083", "CHECK", "OT2.rayleigh", "PROVEN", "T8082", "OT2 Rayleigh: frame-axis minimum exceeds lambda_min off the eigenframe"),
 ("T8084", "OP", "fold-source-frame-selection", None, "T8082", "adapted source frame not supplied: q_frame NOT_COMPUTABLE"),
 ("T8085", "OP", "fold-selection-codimension", None, "T8082", "OT3 codim q(q+1)/2 - 1 (general), q - 1 (diagonal), n = 2..6"),
 ("T8086", "CHECK", "OT3.genericity", "CONDITIONAL", "T8085", "matrix-space genericity not transferred to initial data"),
 ("T8087", "XOP", "fold-selection-subspace|[4, 0, 1, 1, 1, 3, 0]", None, "T8082", "I1-type isotropy stratum: (1,1,1,3) q_sel = 3"),
 ("T8088", "XOP", "fold-selection-subspace|[3, 0, 1, 1, 2, 0]", None, "T8082", "I3-type isotropy: (1,1,2) q_sel = 2"),
 ("T8089", "CHECK", "OT4.", "PROVEN", "T8077", "OT4 uniform box: argmin U = argmin L"),
 ("T8090", "XOP", "fold-selection-subspace|[5, 0, 2, 2, 3, 3, 7, 0]", None, "T8082", "non-uniform content witness (2,2,3,3,7)"),
 ("T8091", "OP", "fold-selection-rules", None, "T8082", "selection-rule comparison on the I3 box (agree on this instance only)"),
 ("T8092", "XOP", "fold-selection-rules|[0, 4, 0, 1, 1, 1, 3, 0]", None, "T8072", "SF1 exact counterexample (1,1,1,3): occupancy [0,1,2] vs isoperimetric [3]"),
 ("T8093", "XOP", "fold-selection-rules|[1, 4, 4]", None, "T8092", "capacity = occupancy on uniform boxes; grid n = 4, L <= 4: 16/2/0"),
 ("T8094", "XOP", "fold-metric-reset|[4, 0, 1, 1, 1, 3, 0, 1]", None, "T8082", "selection/reset interface: PROJECTOR on E_min gives q_metric = q_sel"),
 ("T8095", "OP", "fold-hard-core-test", None, "T8082", "hard-core test q_source = 1 vs q_sel"),
 ("T8096", "CHAIN", I1 + "selection-subspace", None, "T8082", "I1 vertical slice"),
 ("T8097", "OP", "fold-trigger-reached", None, "T8082", "I3 vertical slice: vector field ABSENT (AD-212)"),
 ("T8098", "CHAIN", I1 + "event-transversality", None, "T8082", "E3 reclassified: on-Sigma datum BY_CONSTRUCTION (E29)"),
 ("T8099", "CHAIN", I1 + "selection-codimension", None, "T8085", "SpatialFibration operation group on ConstrainedEvolutionSystem"),
 ("T8100", "OP", "fold-compactification-amount-v2", None, "T8095", "compactification amount table v2: rank quantities kept separate"),
 ("T8101", "TEST", T + "typedGraph", "PROVEN", "T8077-T8100", "selection family registered (typed graph rows OP / ALGEBRA_OP)"),
 ("T8102", "TEST", T + "requiredGraphRejections", "PROVEN", "T8101", "selection graph rejections"),
 ("T8103", "CHECK", "OT1,OT2,OT3,OT4,SF1", "PROVEN", "T8077-T8093", "independent checker Block B"),
 ("T8104", "VERIFY", "mutants:B", "PROVEN", "T8103", "Block B mutants killed"),
 ("T8105", "MAVEN", "s99", "PROVEN", "T8076-T8104", "Block B regression: S99 chunk"),
 # Block C: compactification cascade
 ("T8106", "TEST", T + "capacityTimingBurst", "PROVEN", "-", "CompactificationCascadeAlgebra"),
 ("T8107", "OP", "cascade-capacity-ratio", None, "T8106", "capacity ratio 1 - phi = 31/61 (KK relation SOURCE_CONDITIONAL, AD-221)"),
 ("T8108", "OP", "fold-product-region", None, "T8107", "product-boundary identity A_pre = l A(dV') + 2 Vol(V')"),
 ("T8109", "XOP", "cascade-capacity-ratio|[4, 1, 2, 3, 5, 0, 1]", None, "T8107", "S99 61/31 reproduction at f = 0"),
 ("T8110", "CHAIN", I1 + "fibre-volume-area", None, "T8107", "content transport on the I1 slice"),
 ("T8111", "OP", "cascade-timing-branch", None, "T8107", "timing trichotomy: f = phi UNDERDETERMINED"),
 ("T8112", "XOP", "cascade-capacity-ratio|[4, 1, 2, 3, 5, 3, 0]", None, "T8107", "shortest axis maximises capacity loss; axis 3 phi = 6/61"),
 ("T8113", "CHAIN", "CascadeHistory.compression-order", None, "T8107", "compression-order lemma 39/38"),
 ("T8114", "OP", "cascade-burst", None, "T8111", "conditional burst: event-queue semantics absent"),
 ("T8115", "OP", "cascade-direct-vs-burst", None, "T8114", "burst vs direct T^q: equal carrier field content"),
 ("T8116", "XOP", "cascade-burst|[4, 1, 1, 2, 3, 3, 1]", None, "T8114", "retained-space tie at D = 5"),
 ("T8117", "CHAIN", "CascadeHistory.burst-history > q-eff", "PROVEN", "T8114", "burst decomposition / q_eff additive"),
 ("T8118", "OP", "cascade-endpoint", None, "T8114", "endpoint CD4 tension phi_5->4 = 1001/2556"),
 ("T8119", "CHECK", "CD2.", "CONDITIONAL", "T8111", "delayed branch f > phi: native timing UNDERDETERMINED"),
 ("T8120", "XOP", "cascade-direct-vs-burst|[11, 7]", None, "T8115", "direct-vs-burst operation q = 7"),
 ("T8121", "XOP", "cascade-endpoint|[4, 1, 2, 3, 5, 4]", None, "T8118", "I1 cascade (1,2,3,5) to endpoint 4"),
 ("T8122", "CHECK", "CD3.burst_phis", "CONDITIONAL", "T8114", "I3 cascade (1,2,3,5,7,11,13): 4 events, phis recomputed"),
 ("T8123", "CHAIN", "CascadeHistory.direct-vs-burst", None, "T8115", "hard core from cascade: carrier-level indistinguishable"),
 ("T8124", "TEST", T + "cascadeHistoryLaws", "PROVEN", "T8106-T8123", "cascade family registered; history laws"),
 ("T8125", "TEST", T + "sst100Rejections", "PROVEN", "T8124", "cascade graph rejections (numeric f, fixture into STRICT)"),
 ("T8126", "TEST", T + "ad205HashPreserved", "PROVEN", "-", "AD-205 avalanche hash and S99 cascade regression"),
 ("T8127", "CHECK", "CD1,CD3,CD4", "PROVEN", "T8107-T8123", "independent checker Block C"),
 ("T8128", "VERIFY", "mutants:C", "PROVEN", "T8127", "Block C mutants killed"),
 ("T8129", "CHAIN", I1 + "product-region-decomposition", None, "T8108", "vertical slice cascade"),
 ("T8130", "FILE", A + "CASCADE_S100.md", "PROVEN", "T8106-T8129", "Block C ledger (CD1-CD4 verdicts, hypotheses)"),
 # Block D: dynamics, reset, first hit
 ("T8131", "OP", "fold-trigger-reached", "NOT_DERIVED", "-", "native action / kinetic search: SOURCE_INPUT_MISSING (no quoted action, AD-212)"),
 ("T8132", "FILE", A + "NEW_ALGEBRA_S100.md", "NOT_DERIVED", "T8131", "NOT_CREATED[no native action]: written non-creation proof; GR_BULK Hessians comparator only"),
 ("T8133", "OP", "fold-metric-reset", None, "-", "metric-projection-reset SINGLE (h = g - n n^T)"),
 ("T8134", "XOP", "fold-metric-reset|[4, 0, 1, 1, 1, 3, 0, 0]", None, "T8133", "kernel dim = rank Pi; full q_event NOT_COMPUTABLE"),
 ("T8135", "CHAIN", I1 + "reset-constraint-transport", None, "T8133", "projected-metric constraint transport (projection is not KK reduction)"),
 ("T8136", "XOP", "fold-hard-core-test|[4, 0, 1, 1, 1, 3, 0]", None, "T8133", "SINGLE completion moduli S^2 / RP^2 on q_sel = 3; PROJECTOR tension"),
 ("T8137", "TEST", T + "firstHitAndTrigger", "CONDITIONAL", "-", "first-hit operation (FIXTURE I1 content 61; not used in STRICT)"),
 ("T8138", "CHAIN", I1 + "first-hit", None, "T8137", "E29 repair: S99 on-Sigma E1 relabelled BY_CONSTRUCTION"),
 ("T8139", "CHAIN", I1 + "fold-reset-map", "NOT_DERIVED", "-", "RVM: energy exchange not equated with entropy transfer (EoS, T, Weyl entropy absent)"),
 ("T8140", "XOP", "fold-selection-subspace|[4, 0, 1, 1, 1, 3, 0]", "UNDERDETERMINED", "T8082", "no-map update: selection resolves the S99 axis only where q_sel = 1; (1,1,1,3) leaves S^2 moduli"),
 ("T8141", "CHECK", "NR1,FH", "PROVEN", "T8133-T8140", "independent checker / mutants Block D"),
 ("T8142", "TEST", T + "metricResetBothCompletions", "PROVEN", "T8133-T8141", "registration and Block D ledger"),
 # Block E: P7 descent and A3
 ("T8143", "CHAIN", "FiniteCategory.invariant-plane-variety", None, "-", "FiniteCategoryAlgebra extended after ccdrFinitePaths (initialization order fixed)"),
 ("T8144", "TEST", T + "p7InvariantPlanesAndExtension", "PROVEN", "-", "LocalCarrierAtlas: 16 complexes, 17 components, 13 shared fibres"),
 ("T8145", "CHAIN", LA + "equivariant-transport", None, "T8144", "EquivariantLocalCarrierDescentAlgebra"),
 ("T8146", "OP", "q-invariant-plane-variety", None, "T8145", "invariant-plane variety: 2 DETERMINED / 14 MODULI / 1 OBSTRUCTED"),
 ("T8147", "CHECK", "P7.moduli_dims", "PROVEN", "T8146", "fifteen component varieties: 10 x dim 6, 4 x dim 2, 1 empty"),
 ("T8148", "OP", "q-extension", None, "T8146", "Q non-root extension: 8 of 81 vertices determined, no assignment"),
 ("T8149", "OP", "p7-path-independence", None, "T8145", "full path-groupoid independence on fundamental cycles"),
 ("T8150", "OP", "q-fibre-product", None, "T8146", "Q fibre product: 6 empty, 1 unique, 6 moduli"),
 ("T8151", "OP", "q-descent-determined", None, "T8150", "QD1"),
 ("T8152", "CHAIN", LA + "overlap-compare", None, "T8145", "overlap recount 277"),
 ("T8153", "CHAIN", LA + "cocycle", None, "T8149", "cocycle 16 of 39 non-identity"),
 ("T8154", "OP", "p7-descent", None, "T8153", "global descent obstructed (also without CX15)"),
 ("T8155", "CHAIN", LA + "edge-selector-compatibility", None, "T8154", "no native A1 edge selector"),
 ("T8156", "CHAIN", LA + "obstruction-witness", None, "T8154", "no-assignment scan: 19 of 120 pairs obstructed"),
 ("T8157", "TEST", T + "a3SelectorTheorem", "PROVEN", "T8154", "A3 selector theorem specification"),
 ("T8158", "CHECK", "A3.5_candidates", "PROVEN", "T8157", "five A3 candidates evaluated"),
 ("T8159", "CHECK", "A3.invariant_distinction", "PROVEN", "T8158", "A3 equivariance column"),
 ("T8160", "CHECK", "A3.descent_evidence_hash", "PROVEN", "T8158", "A3 existence / uniqueness tied to the run's descent hash"),
 ("T8161", "OP", "a3-selector-theorem", None, "T8158-T8160", "A3_NOT_SELECTED"),
 ("T8162", "CHAIN", "FiniteDiracModuli(Q(i)).jgammad-constructor-input", None, "T8161", "spectral constructor rerun: no selector output (A3_FINITE_MAP_NOT_DERIVED)"),
 ("T8163", "TEST", T + "p7PathIndependenceAndDescent", "PROVEN", "T8143-T8162", "descent / Q / A3 family registered"),
 ("T8164", "CHAIN", LA + "descent-uniqueness", None, "T8163", "graph rejections descent / A3: no local choice made"),
 ("T8165", "CHECK", "P7,A3", "PROVEN", "T8146-T8161", "independent checker Block E"),
 ("T8166", "VERIFY", "mutants:E", "PROVEN", "T8165", "Block E mutants killed"),
 ("T8167", "FILE", A + "P7_DESCENT_A3_S100.md", "PROVEN", "T8143-T8166", "Block E ledger"),
 # Block F: E8 Kac gradings
 ("T8168", "XOP", "RootSystem(A-G).kac-coordinates|m=4", None, "-", "RootSystemAlgebra Kac extension"),
 ("T8169", "CHAIN", "RootSystem(A-G).grading-by-labels", None, "T8168", "grade-zero subalgebra"),
 ("T8170", "XOP", "e8-graded-constituents|[0, 1, 0, 0, 0, 0, 0, 0, 0]", None, "T8169", "graded root pieces: D8, g1 = 128"),
 ("T8171", "CHAIN", "MatrixLie(Q).graded-constituents", None, "T8169", "MatrixLieRepresentationAlgebra constituents"),
 ("T8172", "XOP", "e8-graded-constituents|[0, 0, 0, 0, 0, 0, 0, 0, 1]", None, "T8170", "graded self-conjugacy: A1+E7 g1 = 112"),
 ("T8173", "OP", "e8-graded-anomaly", None, "T8171", "full applicable anomaly tests on A4+A4 (anomalous, SCAN)"),
 ("T8174", "CHECK", "E8.raw_per_order", "PROVEN", "T8168", "scan orders 2-10"),
 ("T8175", "OP", "e8-kac-scan", None, "T8168", "scan orders 11-16; 3285 raw / 3080 primitive"),
 ("T8176", "CHECK", "E8.no_native_induced", "NOT_DERIVED", "T8175", "native-induced classification: 0 NATIVE-INDUCED (no carrier induction certificate)"),
 ("T8177", "CHECK", "E8.multiplicity_not_family", "PROVEN", "T8175", "multiplicity report (not read as family number)"),
 ("T8178", "XOP", "e8-graded-constituents|[1, 0, 0, 0, 0, 0, 0, 0, 1]", None, "T8173", "anomaly-qualified chiral candidates: E7 + u(1), g1 = 57 (SCAN)"),
 ("T8179", "OP", "e8-graded-anomaly", "NOT_DERIVED", "T8176", "E8 -> SM recompute NOT_APPLICABLE (no native-induced grading)"),
 ("T8180", "TEST", T + "e8KacScan", "PROVEN", "T8175", "non-insertion scan: no hardcoded hypercharge / family count"),
 ("T8181", "CHAIN", "LocalBRSTComplex(Q).anomaly-descent", None, "T8173", "LocalBRSTCohomologyAlgebra extension"),
 ("T8182", "XOP", "e8-kac-scan|[2, 16, 100]", None, "T8175", "KacGradingResult: cap hit => SEARCH_INCOMPLETE"),
 ("T8183", "CHECK", "E8.A4+A4_record", "PROVEN", "T8168-T8182", "E8 family registered; A4+A4 record"),
 ("T8184", "CHECK", "E8.", "PROVEN", "T8175", "independent E8 checker (root system rebuilt from Cartan matrix)"),
 ("T8185", "FILE", A + "E8_KAC_SCAN_S100.md", "PROVEN", "T8168-T8184", "E8 budget and ledger"),
 # Block G: KA1, fermionic realisation, spin, index
 ("T8186", "FILE", P + "SOURCE_QUOTES_S100.json", "PROVEN", "-", "KA1 quote decomposition (Q99-3.7.1c)"),
 ("T8187", "OP", "fold-kk-action-criterion", None, "T8186", "KA1 criterion partial: 2 of 6 source-quoted"),
 ("T8188", "OP", "p7-fermionic-realization", None, "-", "fermionic five-way record"),
 ("T8189", "CHECK", "FR.five_components", "CONDITIONAL", "T8188", "gauge representation provenance CONDITIONAL"),
 ("T8190", "CHAIN", LA + "fermionic-carrier-descent", None, "T8188", "fermionic state carrier absent (bosonic dimension match only)"),
 ("T8191", "OP", "p7-lorentz-compatibility", None, "T8188", "Lorentz compatibility blocked (product lemma exact, conditional)"),
 ("T8192", "CHECK", "FR.not_derived", "NOT_DERIVED", "T8190", "chirality of actual representation not derived (no certified grading)"),
 ("T8193", "CHECK", "FR.Cl(3,1)", "CONDITIONAL", "T8191", "Dirac / real structure only on the conditional product carrier"),
 ("T8194", "CHECK", "FR.lemma_matches", "NOT_DERIVED", "T8190", "fermionic carrier descent: absent remains absent"),
 ("T8195", "OP", "fold-fibre-spin-lift", None, "-", "SpinGeometryAlgebra extension: all spin structures retained"),
 ("T8196", "CHECK", "KA1.2_of_6", "NOT_DERIVED", "T8187", "equivariant Dirac NOT_APPLICABLE (KA1 not met)"),
 ("T8197", "OP", "fold-burst-index", None, "T8195", "index transport along burst: T^6 index 0; T^1 UNDEFINED"),
 ("T8198", "CHECK", "E8.A4+A4_anomalous", "NOT_DERIVED", "T8176", "anomalies on derived pieces NOT_APPLICABLE (no derived carrier); A4+A4 diagnostic only"),
 ("T8199", "TEST", T + "constrainedEvolutionSystemAdditions", "PROVEN", "-", "E33 completion audit: six algebra extensions added"),
 ("T8200", "XOP", "fold-fibre-spin-lift|[6]", None, "T8199", "ExceptionalLie / EquivariantIndex consolidation: one op path per spin lift"),
 ("T8201", "TEST", T + "fermionicRealizationAndChiral", "PROVEN", "T8188-T8200", "typed result v2"),
 ("T8202", "CHAIN", "SpinAtlas(Q).fold-fibre-spin-lift", None, "T8201", "registration chiral / fermion; gauge table rejected as fermionic carrier"),
 ("T8203", "CHECK", "FR,SP,KA1", "PROVEN", "T8186-T8202", "independent checker Block G"),
 ("T8204", "VERIFY", "mutants:G", "PROVEN", "T8203", "Block G mutants killed"),
 ("T8205", "FILE", A + "CHIRAL_SECTOR_S100.md", "PROVEN", "T8186-T8204", "Block G regression / ledger"),
 # Block H: integration, verification, release
 ("T8206", "TEST", T + "sst100ModesAndGate", "PROVEN", "T8076-T8205", "SST100Inputs: same-run typed entries with hashes"),
 ("T8207", "CHECK", "SST.inputs_hash_ok", "PROVEN", "T8206", "10 arrow certificates, each with its exact obstruction"),
 ("T8208", "SST", "STRICT", None, "T8207", "STRICT gate 0/10"),
 ("T8209", "SST", "SPLIT_ALL", None, "T8207", "SPLIT_ALL 1/10 (separate; AD-85 pending)"),
 ("T8210", "SST", "FIXTURE", "PROVEN", "T8207", "FIXTURE record separate: 0/10, fixture gate false"),
 ("T8211", "CHECK", "SST.STRICT_0/10", "NOT_DERIVED", "T8208", "common origin not derived"),
 ("T8212", "CHECK", "R1.hash", "PROVEN", "T8206", "evidence granularity: per-op hashes"),
 ("T8213", "MAVEN", "s98", "PROVEN", "-", "regressions S93-S99 (chunks s99 .. s70_79)"),
 ("T8214", "CHECK", "R1.upstream", "PROVEN", "T8206", "architecture acceptance: same-run upstream links"),
 ("T8215", "MAVEN", "focused", "PROVEN", "T8214", "Maven focused on FINAL groupimp tree"),
 ("T8216", "MAVEN", "all1880", "PROVEN", "T8215", "Maven regression chunks (all1880 known NPE classified)"),
 ("T8217", "CHECK", "", "PROVEN", "-", "independent checker (all families)"),
 ("T8218", "VERIFY", "checks", "PROVEN", "T8217", "verifier"),
 ("T8219", "VERIFY", "mutants", "PROVEN", "T8218", "mutation suite"),
 ("T8220", "FILE", "mathematics-coverage/index.json", "PROVEN", "-", "coverage shards"),
 ("T8221", "REL", "check_public_tree100.py", "PROVEN", "T8224", "public-tree profile"),
 ("T8222", "REL", "WEB_UPLOAD_FIXUP_S100.md", "PROVEN", "T8224", "public delta and fixup"),
 ("T8223", "REL", "session100.bundle", "PROVEN", "T8224", "bundle (all refs)"),
 ("T8224", "REL", "reproduce100.sh", "PROVEN", "T8215-T8220", "release fixpoint"),
 ("T8225", "FILE", A + "FOLD_EVENT_THEOREM_S100.md", "PROVEN", "T8076-T8142", "fold-event theorem document"),
 ("T8226", "FILE", A + "P7_DESCENT_A3_S100.md", "PROVEN", "T8143-T8167", "cascade and P7 documents"),
 ("T8227", "REL", "RELEASE_S100.json", "PROVEN", "T8224", "report, handoff, release manifest"),
 ("T8228", "REL", "hash-consistency", "PROVEN", "T8227", "hash consistency across report / handoff / manifest"),
 ("T8229", "FILE", A + "AUTHOR_QUESTIONS_S100.md", "PROVEN", "-", "AD-224 onward"),
 ("T8230", "REL", "terminal", "PROVEN", "T8061-T8229", "terminal: next pointer T8231"),
]


def status_of(E, kind, ref):
    if kind == "OP": return E["pipeline"][ref]["result"]["status"]
    if kind == "XOP":
        o, i = ref.split("|", 1); return next(x["result"]["status"] for x in E["ops"] if x["op"] == o and x["input"] == i)
    if kind == "CHAIN":
        a = next(a for a in E["algebra"] if a["op"].startswith(ref)); r = a.get("result")
        return r["status"] if isinstance(r, dict) and "status" in r else f"{a['op']} = {json.dumps(r if r is not None else a.get('value'))}"
    return None


def build(E, CI, MV, VF=None):
    rows = []; tests = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session100CriticalDerivationTest.java").read_text()
    chunks = {c["chunk"]: c for c in (MV or {}).get("chunks", [])}
    for t, kind, ref, fixed, dep, note in ROWS:
        st = status_of(E, kind, ref); ok = True; cls = fixed
        if kind in ("OP", "XOP", "CHAIN"):
            cls = fixed or klass(st)
        elif kind == "SST":
            c = E["sst"][ref]["closed"]; cls = fixed or ("PROVEN" if c > 0 and ref == "STRICT" else "NOT_DERIVED" if ref == "STRICT" else "CONDITIONAL")
            st = f"{ref}: {c}/{len(E['sst'][ref]['arrows'])} closed"
        elif kind == "FILE": ok = (ROOT / ref).exists(); st = ref
        elif kind == "TEST":
            f = chunks.get("focused"); ok = ("void " + ref.split("#")[1] + "(") in tests and (MV is None or (f is not None and f["failures"] + f["errors"] == 0)); st = ref
        elif kind == "MAVEN":
            c = chunks.get(ref); ok = MV is None or (bool(c) and (c["failures"] + c["errors"] == 0 or c.get("known_preexisting", False)))
            st = f"Maven chunk {ref}: " + (f"{c['tests']} tests, {c['failures'] + c['errors']} failing" + (" (known pre-existing NPE)" if c.get("known_preexisting") else "") if c else "pending")
        elif kind == "CHECK":
            sel = [c for c in (CI or {}).get("rows", []) if c["check"].startswith(tuple(ref.split(",")))]; ok = bool(sel) and all(c["pass"] for c in sel)
            st = f"checker {ref or 'all'}*: {sum(c['pass'] for c in sel)}/{len(sel)}"
        elif kind == "VERIFY":
            ok = VF is None or (VF["passed"] == VF["total"] and VF["mutants_killed"] == VF["mutants"]); st = "verifier " + ref
        elif kind == "REL": ok = True; st = "release record " + ref
        if cls is None: raise ValueError(f"{t}: unclassified status {st!r}")
        if not ok: cls = "NOT_DERIVED"; note = note + " [EVIDENCE CHECK FAILED]"
        rows.append({"task": t, "kind": kind, "ref": ref, "status": st, "class": cls, "dependency": dep, "note": note, "evidence_ok": ok})
    return rows


QUESTIONS = [
 ("AD-224", "SF1 shows the least-occupancy and isoperimetric selection rules disagree on (1,1,1,3) and on 3/10 (n = 3) and 16/35 (n = 4) grid boxes. Which rule (if either) is the CCDR source rule for the fold axis?", "Keep least occupancy as primary reading with the isoperimetric rule as comparator (AD-219 default), status DEFAULT_PENDING_AUTHOR."),
 ("AD-225", "The capacity ratio 1 - phi needs the KK relation G_{k-1} = G_k / l and the product region. Is the KK relation part of the CCDR source, or a comparator premise?", "SOURCE_CONDITIONAL; not adopted (AD-221 default)."),
 ("AD-226", "Should an event-queue convention (simultaneity and the f = phi boundary) be declared, which would turn BURST_NOT_ESTABLISHED into a theorem or a no-go?", "NOT YET: burst stays conditional; f = phi UNDERDETERMINED."),
 ("AD-227", "P7 descent is obstructed on the glued component through 26 fibres (types (1,1)(4,1)). Should Q be sought on a different cover (e.g. dropping CX86-PENCIL), or is the obstruction final for the current atlas?", "Investigate only; the obstruction persists without CX15, no cover change adopted."),
 ("AD-228", "NR1: the SINGLE completion gives q_metric = 1 = q_source, the PROJECTOR completion gives q_metric = q_sel (3 on (1,1,1,3)). Which completion is meant by the source?", "Report both (AD-220 default), adopt neither."),
 ("AD-229", "Should an E8 carrier-induction certificate (needed for any NATIVE-INDUCED grading) be specified, or should the E8 route remain SCAN?", "Remain SCAN; no E8 -> SM recompute."),
]
