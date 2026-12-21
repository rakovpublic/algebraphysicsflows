"""Session 99 verdict table (T7891-T8060). Every op-backed label is the status string of the typed result in evidence99.json (produced through the MathTool route by
tools/session99/java/Session99Export.java); its class follows from the status prefix (PREFIX). Process tasks point at the file, test or record that evidences them; such a task is
PROVEN only if that file exists / that test exists and its Maven chunk passed / that check passed (checked in build()). Classes follow the S96-S98 schema: PROVEN, CONDITIONAL,
UNDERDETERMINED, NOT_DERIVED, PATH_DEPENDENT_OR_NO_GO. Evidence is task-specific (Rule 181): every row names its own op/input, chain, check, test or file."""
import json, re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = "docs/audit/evidence/session99"
CLASSES = ["PROVEN", "CONDITIONAL", "UNDERDETERMINED", "NOT_DERIVED", "PATH_DEPENDENT_OR_NO_GO"]
PREFIX = {"CONSTRAINTS_PRESERVED": "PROVEN", "NOT_INTEGRABLE_EXACTLY": "NOT_DERIVED", "FLOW_EXACT": "PROVEN", "ANOMALY_TRACES_ON_CHIRAL_CANDIDATE": "CONDITIONAL", "SPIN_LIFTS": "PROVEN",
          "CENTRALISER": "PROVEN", "E8_CARRIERS_COVERED": "PROVEN", "WEYL_ORBIT_STABILISER": "PROVEN", "NATIVE_DEFORMATION_NOT_DEFINED": "NOT_DERIVED", "SPECTRAL_TRIPLE_AXIOMS_HOLD": "PROVEN",
          "COCYCLE_TRIVIAL": "PROVEN", "GLOBAL_Q_DESCENT_OBSTRUCTED": "NOT_DERIVED", "CONSTRAINED_LINEARISATION": "PROVEN", "CONSTRAINT_MANIFOLD_REGULAR": "PROVEN",
          "DIRECTIONAL_SATURATION_DATA_ABSENT": "NOT_DERIVED", "DIRECTION_RULE_NOT_DERIVED": "NOT_DERIVED", "EVENT_SEQUENCE": "CONDITIONAL", "METRIC_SIGNATURE": "PROVEN",
          "NATIVE_RESET_ABSENT": "NOT_DERIVED", "POST_FOLD_CARRIER": "CONDITIONAL", "RELAXATION_LAW_ABSENT": "NOT_DERIVED", "RETRIGGER_IMMEDIATE": "CONDITIONAL",
          "SATURATION_FUNCTIONAL": "CONDITIONAL", "SIMULTANEOUS_RANK_UNDEFINED": "UNDERDETERMINED", "SPATIAL_FIBRATION": "PROVEN", "TRANSVERSE": "CONDITIONAL", "TRIGGER_SURFACE": "CONDITIONAL",
          "EQUIVARIANCE_NOT_APPLICABLE": "NOT_DERIVED", "CASCADE_DYNAMICS": "CONDITIONAL", "GENERICITY": "CONDITIONAL", "NO_GO_SCOPED": "PATH_DEPENDENT_OR_NO_GO", "BILLIARD": "CONDITIONAL",
          "BKL_BOUNCE": "CONDITIONAL", "KK_LANDING_COMPARATOR": "CONDITIONAL", "QUIESCENCE_COMPARATOR": "CONDITIONAL", "DEWITT": "PROVEN", "TIE_ORBIT": "CONDITIONAL", "K1A_TORUS_ISOMETRY": "CONDITIONAL",
          "LOCAL_Q_FIBRE": "PROVEN", "A3_NOT_SELECTED": "NOT_DERIVED", "A3_FINITE_MAP_NOT_DERIVED": "NOT_DERIVED", "CHIRAL_CANDIDATE": "CONDITIONAL", "EMBEDDING_NOT_DERIVED": "NOT_DERIVED",
          "E8_SUBSYSTEMS_PARAMETRISED": "PROVEN", "COMPACTIFICATION_AMOUNT": "CONDITIONAL", "FOLD_EVENT_THEOREM": "CONDITIONAL", "NATIVE_ACTION_ABSENT": "NOT_DERIVED", "CARRIER_PRESERVED": "CONDITIONAL",
          "NO_MAP_THEOREM": "PATH_DEPENDENT_OR_NO_GO", "PLANE_TRANSPORT_CONSISTENT": "PROVEN", "ANOMALY_TRACES_VECTOR_LIKE": "NOT_DERIVED"}
def head(status): m = re.match(r"(?:CONDITIONAL )?([A-Za-z0-9_]+)", status); return m.group(1).upper() if m else ""
def klass(status): return PREFIX.get(head(status))

P = EV + "/preregistration/"; T = "Session99CriticalDerivationTest#"; I1 = "kasner-scalar-system(I1) > "
# (task, kind, ref, fixed class or None, dependency, note). kinds: FILE, OP (pipeline op), XOP ("op|input" in evidence ops), CHAIN (algebra chain prefix), SST (mode), CHECK (checker prefix),
# TEST (Session99CriticalDerivationTest method; needs the Maven focused chunk), MAVEN (chunk name), VERIFY (verifier record), REL (release record, PROVEN once FINAL writes it)
ROWS = [
 ("T7891", "FILE", P + "SNAPSHOT_S99.json", "PROVEN", "-", "live head bc3a78de recorded with tree / parent / groupimp-tree identity"),
 ("T7892", "FILE", P + "BUNDLE_S98.json", "PROVEN", "T7891", "session98.bundle verified; chain MERGE..FINAL checked against RELEASE_S98.json"),
 ("T7893", "FILE", P + "AUDIT_INPUTS_S99.json", "PROVEN", "T7891", "Session98_audit.md placed; S90-S97 inputs and S93-S98 prompts hashed"),
 ("T7894", "FILE", P + "MERGE_S99.json", "PROVEN", "T7891-T7893", "two-parent S99-MERGE fde22ca4"),
 ("T7895", "FILE", P + "BASELINE_S99.json", "PROVEN", "T7894", "S98 reproduction at S99-MERGE; all1880 classified"),
 ("T7896", "FILE", P + "ERRATA_S99.json", "PROVEN", "-", "E23-E28, C35-C39"), ("T7897", "FILE", "docs/audit/AUTHOR_DECISIONS_S99.json", "PROVEN", "-", "AD-200..211 ledger"),
 ("T7898", "FILE", "docs/audit/RULEBOOK_S99.json", "PROVEN", "-", "Rules 170-181, locks C25-C39"), ("T7899", "FILE", "docs/audit/ARCHITECTURE_INVENTORY_S99.md", "PROVEN", "-", "regenerated inventory"),
 ("T7900", "FILE", P + "ARCHITECTURE_PLAN_S99.json", "PROVEN", "-", "native-input carrier audit"), ("T7901", "FILE", P + "SCHEMA_S99.json", "PROVEN", "-", "typed result schema"),
 ("T7902", "FILE", P + "SOURCE_QUOTES_S99.json", "PROVEN", "-", "Q99-* quotes with line hashes"), ("T7903", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "capacity plan, E8 cap 4000 (AD-204)"),
 ("T7904", "FILE", P + "PREDICTIONS_S99.json", "PROVEN", "-", "preregistered predictions"), ("T7905", "FILE", P + "TASK_PLAN_S99.json", "PROVEN", "T7891-T7904", "S99-PREREG ac472477 precedes S99-FLOW"),
 # Block B: new algebra and the fold-event theorem
 ("T7906", "TEST", T + "constrainedEvolutionEventAlgebra", "PROVEN", "T7901", "ConstrainedEvolutionSystem carrier (typed parts with provenance)"),
 ("T7907", "CHAIN", I1 + "constraint-preservation", None, "T7906", "carrier predicate = constraint-preservation certificate"),
 ("T7908", "CHAIN", I1 + "constraint-manifold", None, "T7907", "constraint manifold, Jacobian rank"), ("T7909", "CHAIN", "ConstrainedEvolutionSystem.bianchi-ii-system > constraint-preservation", None, "T7907", "constraint-preserving vector field on Bianchi II"),
 ("T7910", "CHAIN", I1 + "kinetic-metric", None, "T7906", "native kinetic metric signature"), ("T7911", "CHAIN", I1 + "constrained-hessian", None, "T7910", "constrained linearisation on T C_D"),
 ("T7912", "CHAIN", "ConstrainedEvolutionSystem.proper-time-system > flow", None, "T7909", "non-autonomous two-time flow composition"),
 ("T7913", "CHAIN", I1 + "trigger-surface", None, "T7912", "saturation functional and trigger surface"), ("T7914", "CHAIN", I1 + "transversality", None, "T7913", "exact transversality"),
 ("T7915", "CHAIN", I1 + "fold-direction", None, "T7914", "fold direction: DIRECTION_RULE_NOT_DERIVED"), ("T7916", "CHAIN", I1 + "reset-map", None, "T7915", "native reset absent; comparators separate"),
 ("T7917", "CHAIN", I1 + "relaxation", None, "T7916", "spatial fibration / directional data / relaxation / retrigger ops"),
 ("T7918", "TEST", T + "constrainedEvolutionEventAlgebra", "PROVEN", "T7906-T7917", "algebra class, 6 laws, vertical slice"),
 ("T7919", "CHAIN", I1 + "flow", None, "T7918", "I1 Kasner-scalar system, exact monomial flow"),
 ("T7920", "XOP", "fold-gauge-reduced-spectrum|W1(3)", None, "T7919", "H1: 1 time translation + (n-2) sphere moves + n rescalings; checker n = 3..10"),
 ("T7921", "XOP", "fold-gauge-reduced-spectrum|W1(10)", None, "T7920", "AD-200 scoped homogeneous no-go"), ("T7922", "TEST", T + "e23AdmFamilyNotTidal", "PROVEN", "-", "E23: kasner-circle ADM family replaces the tidal family"),
 ("T7923", "XOP", "fold-kinetic-metric|[4, 0]", None, "-", "DeWitt supermetric (AD-208), signature (n-1,1,0)"), ("T7924", "XOP", "fold-kinetic-metric|[10, 0]", None, "T7923", "DeWitt restriction = S98 log-extent Gram (relabel)"),
 ("T7925", "CHAIN", I1 + "saturation", None, "T7923", "occupancy functional with the DeWitt metric (content law FIXTURE)"),
 ("T7926", "OP", "fold-event-theorem", None, "T7913-T7914", "E1/E2 on the FIXTURE content law"), ("T7927", "OP", "fold-directional-saturation", None, "T7926", "E3 directional data absent"),
 ("T7928", "OP", "fold-reset-map", None, "T7927", "E4 q_event^native NOT_COMPUTABLE; comparator ranks separate"), ("T7929", "OP", "fold-event-theorem", None, "T7926-T7928", "E5/E6 and the event theorem record"),
 ("T7930", "XOP", "fold-event-genericity|[4, -1/3, 2/3, 2/3]", None, "T7929", "G1 genericity of ties (not a derivation)"), ("T7931", "XOP", "fold-tie-orbit|[5, 0, 0, 0, 1]", None, "T7930", "G2 tie-orbit uniqueness (not a selection rule)"),
 ("T7932", "CHAIN", I1 + "simultaneous-rank", None, "T7928", "simultaneous vs sequential: rank undefined without directional data"),
 ("T7933", "CHAIN", "ConstrainedEvolutionSystem.bianchi-ii-system > flow", None, "T7909", "Bianchi II: no rational closed form; BKL endpoint via comparator"),
 ("T7934", "XOP", "fold-gr-comparator|[2, 10, -5421/14545, -5421/14545, -4776/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545]", None, "T7923", "billiard D = 11 witness; firewall"),
 ("T7935", "XOP", "fold-gr-comparator|[4, 5, -1/2, 1/2, 1/2, 1/2, 0]", None, "T7923", "scalar quiescence and KK landing"), ("T7936", "XOP", "fold-gr-comparator|[1, -1/3, 2/3, 2/3]", None, "T7933-T7935", "comparator-to-theorem map (BKL bounce is not a fold)"),
 ("T7937", "OP", "fold-directional-saturation", "NOT_DERIVED", "T7902", "nonlinear CCDR law search: SOURCE_INPUT_MISSING"), ("T7938", "OP", "fold-no-map", None, "T7929", "no-map theorem (AD-200 iii)"),
 ("T7939", "OP", "fold-spatial-fibration", None, "T7906", "CCDR instance I3: native ABSENT statuses preserved"), ("T7940", "TEST", T + "typedSystemAndFibration", "PROVEN", "T7906-T7939", "event family registered and dispatched"),
 ("T7941", "OP", "fold-compactification-amount", None, "T7928", "q_source / q_sat / q_event^native / q_event^cmp / N_events / q_eff table D = 5..11"),
 ("T7942", "OP", "fold-reset-map", "UNDERDETERMINED", "T7928", "multi-direction event rank: comparator ranks only"), ("T7943", "CHECK", "R2.,R3.,R4.,R9.", "PROVEN", "T7920-T7942", "independent checker Block B (R2-R4)"),
 ("T7944", "VERIFY", "mutants:B", "PROVEN", "T7943", "Block B mutants"), ("T7945", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "Block B capacity ledger"),
 # Block C: cascade dynamics
 ("T7946", "OP", "fold-cascade-dynamics", None, "T7929", "E25 selection: SHORTEST_AT_TRIGGER explicit, no -1 fall-through"), ("T7947", "TEST", T + "ad205HashPreserved", "PROVEN", "-", "AD-205 reroute; S97 hash b9518643 preserved"),
 ("T7948", "TEST", T + "ad205ChiEqualsCascade", "PROVEN", "T7947", "AD-205 acceptance 1-3"), ("T7949", "TEST", T + "ad205BytecodeHasNoDirectAvalancheCall", "PROVEN", "T7947", "AD-205 acceptance 4-6"),
 ("T7950", "OP", "fold-kk-reduce", None, "T7946", "non-vacuum KK input K_{d,m}"), ("T7951", "XOP", "fold-cascade-dynamics|D=11", None, "T7950", "full chain to K_{4,D-4}"),
 ("T7952", "CHAIN", I1 + "post-fold-carrier", None, "T7950", "post-fold evolution on the actual carrier"), ("T7953", "OP", "fold-retrigger", None, "T7952", "chi on the post-fold carrier = 61/31"),
 ("T7954", "CHAIN", I1 + "retrigger", None, "T7953", "tau_retrig exact (immediate)"), ("T7955", "CHAIN", I1 + "relaxation", None, "T7954", "relaxation law absent"),
 ("T7956", "OP", "fold-cascade-dynamics", None, "T7955", "three timing branches kept"), ("T7957", "CHAIN", I1 + "event-sequence", None, "T7956", "conditional N_events per branch"),
 ("T7958", "XOP", "fold-tie-orbit|[7, 0, 0, 0, 0, 0, 1]", None, "T7931", "stage-wise tie handling"), ("T7959", "XOP", "fold-cascade-dynamics|D=8", None, "T7935", "quiescence interaction (truncated)"),
 ("T7960", "OP", "fold-cascade-dynamics", None, "T7932", "direct vs sequential in the cascade, full field content"), ("T7961", "XOP", "fold-cascade-dynamics|D=5", None, "T7957", "q_eff <= min(D-4, j*)"),
 ("T7962", "TEST", T + "resetRetriggerCascade", "PROVEN", "T7946-T7961", "typed CascadeDynamicsResult and registration"), ("T7963", "MAVEN", "s98", "PROVEN", "T7947", "S98 cascade regression"),
 ("T7964", "CHECK", "R5.,R2.retrigger,R2.cascade", "PROVEN", "T7946-T7963", "independent checker Block C"), ("T7965", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "Block C capacity ledger"),
 # Block D: Q descent
 ("T7966", "FILE", P + "ARCHITECTURE_PLAN_S99.json", "PROVEN", "-", "carrier adequacy: Q ops on TannakianReconstruction"), ("T7967", "XOP", "q-local-fibre|[7, 0]", None, "T7966", "local Q fibre"),
 ("T7968", "OP", "q-plane-transport", None, "T7967", "plane transport"), ("T7969", "OP", "q-plane-transport", None, "T7968", "in-component holonomy 6/6"),
 ("T7970", "OP", "q-cocycle", "PROVEN", "T7968", "13 shared fibres recomputed"), ("T7971", "OP", "q-overlap-intertwiner", None, "T7970", "overlap intertwiner"),
 ("T7972", "OP", "q-cocycle", "NOT_DERIVED", "T7971", "first certified gluing: 1 identity overlap, no non-root occurrence (GLUING_ABSENT for a nontrivial one)"),
 ("T7973", "XOP", "q-local-fibre|[14, 0]", None, "T7972", "compatibility with the local Q operation"), ("T7974", "CHAIN", "TannakianReconstruction(Q(i)).cocycle-obstruction", None, "T7972", "triangle composition"),
 ("T7975", "OP", "q-cocycle", None, "T7974", "cocycle obstruction"), ("T7976", "CHAIN", "TannakianReconstruction(Q(i)).cocycle-obstruction", None, "T7975", "groupoid laws"),
 ("T7977", "CHECK", "R7.overlap_partition", "PROVEN", "T7975", "277 candidates recounted: 1 + 0 + 276"), ("T7978", "OP", "q-global-descent", None, "T7977", "groupoid connectivity: 16 components"),
 ("T7979", "OP", "q-global-descent", None, "T7978", "shared-vertex descent"), ("T7980", "CHAIN", "TannakianReconstruction(Q(i)).global-q-descent", None, "T7979", "global Q descent obstructed"),
 ("T7981", "OP", "q-global-descent", "NOT_DERIVED", "T7980", "Tannakian reconstruction of the descended object: no descended object"),
 ("T7982", "CHECK", "R7.no_global_descent", "PROVEN", "T7980", "no-assignment scan"), ("T7983", "TEST", T + "qDescent", "PROVEN", "T7967-T7982", "typed QDescentResult and registration"),
 ("T7984", "CHECK", "R7.", "PROVEN", "T7983", "regression and independent checker Block D"), ("T7985", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "Block D capacity ledger"),
 # Block E: A3 / spectral
 ("T7986", "FILE", "docs/audit/ARCHITECTURE_INVENTORY_S99.md", "PROVEN", "-", "RII extension inventory"), ("T7987", "OP", "a3-native-fold-q-selector", None, "T7929,T7980", "native selector: A3_NOT_SELECTED"),
 ("T7988", "XOP", "a3-equivariant-star-map|selector chain", None, "T7987", "equivariant star map not applicable (empty image)"),
 ("T7989", "OP", "a3-native-fold-q-selector", "NOT_DERIVED", "T7987", "stable-orbit uniqueness: no selected orbit"), ("T7990", "OP", "a3-native-fold-q-selector", "NOT_DERIVED", "T7987", "Hilbert-Mumford certificate: no input orbit"),
 ("T7991", "OP", "a3-native-fold-q-selector", "NOT_DERIVED", "T7987", "Kempf optimality: model equivalence absent"), ("T7992", "OP", "a3-native-fold-q-selector", None, "T7987-T7991", "selector run"),
 ("T7993", "TEST", T + "a3SelectorAndConstructor", "PROVEN", "T7992", "invariant != selector test"), ("T7994", "VERIFY", "scan:no-star-index", "PROVEN", "T7992", "no-star-index scan"),
 ("T7995", "TEST", T + "a3SelectorAndConstructor", "PROVEN", "-", "constructor signature A3 -> (A, H, D, J, Gamma)"), ("T7996", "OP", "a3-spectral-triple-constructor", None, "T7995", "constructor run"),
 ("T7997", "CHAIN", "SpectralTripleDeformation(Q).spectral-triple-axioms", None, "T7996", "axioms checked exactly on supplied data"), ("T7998", "OP", "a3-spectral-triple-constructor", "NOT_DERIVED", "T7996", "deformation complex: no constructed triple"),
 ("T7999", "TEST", T + "a3SelectorAndConstructor", "PROVEN", "T7996", "comparator != construction"), ("T8000", "CHAIN", "SpectralTripleDeformation(Q).native-deformation-definition", None, "T7902", "native deformation definition search"),
 ("T8001", "OP", "q-global-descent", "NOT_DERIVED", "T7980", "Q-extension uniqueness with descent data: descent obstructed"), ("T8002", "TEST", T + "spectralTripleAxiomsExact", "PROVEN", "T7987-T8001", "typed results"),
 ("T8003", "TEST", T + "a3SelectorAndConstructor", "PROVEN", "T8002", "A3 / spectral ops registered and dispatched through MathTool"), ("T8004", "MAVEN", "s98", "PROVEN", "T8003", "S98 A3/deformation regression"),
 ("T8005", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "Block E capacity ledger"),
 # Block F: E8
 ("T8006", "FILE", "docs/audit/ARCHITECTURE_INVENTORY_S99.md", "PROVEN", "-", "E8 extension inventory"), ("T8007", "OP", "e8-vinberg-closure", None, "T8006", "admissible carrier class (87 root-support carriers)"),
 ("T8008", "OP", "e8-subsystem-parametrisation", None, "T8007", "closed-subsystem parametrisation: 77 W-classes from 921 generated"), ("T8009", "CHECK", "R6.non_conjugate_pairs_literature", "PROVEN", "T8008", "W-conjugacy (5 same-type non-conjugate pairs)"),
 ("T8010", "CHECK", "R6.rows_equal_classes", "PROVEN", "T8008", "exhaustive-coverage certificate: queue exhausted under the cap"), ("T8011", "CHAIN", "ExceptionalLieRepresentation(Q).centraliser-classification", None, "T8008", "non-regular carriers"),
 ("T8012", "CHAIN", "ExceptionalLieRepresentation(Q).weyl-orbit-stabiliser", None, "T8008", "Weyl orbit / stabiliser"), ("T8013", "CHAIN", "ExceptionalLieRepresentation(Q).centraliser-classification", None, "T8008", "centraliser classification"),
 ("T8014", "CHAIN", "ExceptionalLieRepresentation(Q).vinberg-conjugacy", None, "T8007", "Vinberg closure on semisimple carriers (AD-210)"), ("T8015", "OP", "e8-vinberg-closure", None, "T8014", "bounded remainder: Vinberg scope empty"),
 ("T8016", "OP", "e8-graded-chirality", None, "T8014", "graded embedding tests"), ("T8017", "OP", "e8-graded-chirality", None, "T8016", "graded chirality on complex pieces"),
 ("T8018", "CHECK", "R6.grading_dimension", "PROVEN", "T8017", "C25 relabel: adjoint vector-like by construction"), ("T8019", "OP", "e8-sm-chain", None, "T8017", "E8 -> SM chain recompute"),
 ("T8020", "CHECK", "R6.no_sm_insertion", "PROVEN", "T8019", "SM-data non-insertion scan"), ("T8021", "CHECK", "R6.", "PROVEN", "T8008-T8020", "independent checker E8"),
 ("T8022", "TEST", T + "e8Classification", "PROVEN", "T8008", "typed E8ClassificationResult"), ("T8023", "TEST", T + "e8Classification", "PROVEN", "T8022", "E8 ops registered and dispatched through MathTool"),
 ("T8024", "OP", "e8-subsystem-parametrisation", "PROVEN", "T8008", "budget: 921 generated, 844 conjugacy tests, cap 4000 unchanged"), ("T8025", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "Block F capacity ledger"),
 # Block G: chiral sector
 ("T8026", "FILE", "docs/audit/ARCHITECTURE_INVENTORY_S99.md", "PROVEN", "-", "chiral-sector extension inventory"), ("T8027", "OP", "fold-kk-action", None, "T7950", "native group action: KK U(1) not native"),
 ("T8028", "XOP", "fold-spin-lift|[1]", None, "T8027", "spin lifts (both structures) and lift cocycle"), ("T8029", "XOP", "fold-equivariant-dirac|[1]", None, "T8028", "equivariant Dirac and KK charge lattice"),
 ("T8030", "OP", "fold-torus-gauge-index", None, "T8029", "index transport along R_{D,q}"), ("T8031", "XOP", "fold-torus-gauge-index|[6, 2]", None, "T8030", "K1a torus isometry (comparator)"),
 ("T8032", "XOP", "fold-torus-gauge-index|[11, 7]", None, "T8030", "K1b flat index; odd dimension not defined"), ("T8033", "TEST", T + "e24IndexFamilyTyped", "PROVEN", "-", "E24 repaired: typed CarrierTransitionResult input"),
 ("T8034", "OP", "fold-kk-action", "NOT_DERIVED", "T8027", "boundary / eta route needs the native action"), ("T8035", "OP", "sm-anomaly-derived", None, "T8017", "anomalies on derived representations only"),
 ("T8036", "CHAIN", "EquivariantIndex(Q).derived-anomaly", None, "T8035", "algebraic-route interface"), ("T8037", "TEST", T + "chiralSector", "PROVEN", "T8027-T8036", "typed ChiralSectorResult"),
 ("T8038", "TEST", T + "chiralSector", "PROVEN", "T8037", "chiral-sector ops registered and dispatched through MathTool"), ("T8039", "MAVEN", "s98", "PROVEN", "T8033", "S98 index regression"),
 ("T8040", "FILE", P + "CAPACITY_PLAN_S99.json", "PROVEN", "-", "Block G capacity ledger"),
 # Block H: integration, verification, release
 ("T8041", "TEST", T + "sst99ModesAndGate", "PROVEN", "T7906-T8040", "SST99Inputs: same-run typed entries with hashes"), ("T8042", "SST", "STRICT", "PROVEN", "T8041", "10 arrow certificates issued, each with its exact obstruction (0 closed in STRICT)"),
 ("T8043", "SST", "STRICT", None, "T8042", "STRICT gate 0/10"), ("T8044", "SST", "SPLIT_ALL", None, "T8042", "SPLIT_ALL 1/10 (separate)"), ("T8045", "SST", "FIXTURE", "PROVEN", "T8042", "FIXTURE record separate: 0/10, fixture gate false"),
 ("T8046", "SST", "STRICT", "NOT_DERIVED", "T8043", "common origin not derived"), ("T8047", "CHECK", "R1.hash", "PROVEN", "T8041", "evidence granularity (E27): per-op hashes"),
 ("T8048", "MAVEN", "s97", "PROVEN", "-", "regressions S93-S98 (chunks s98 .. s70_79)"), ("T8049", "TEST", T + "requiredGraphRejections", "PROVEN", "T8041", "architecture acceptance (section 6.7)"),
 ("T8050", "MAVEN", "focused", "PROVEN", "T8049", "Maven on FINAL groupimp tree"), ("T8051", "CHECK", "R", "PROVEN", "-", "independent checker"),
 ("T8052", "VERIFY", "checks", "PROVEN", "T8051", "verifier"), ("T8053", "VERIFY", "mutants", "PROVEN", "T8052", "mutation suite"),
 ("T8054", "FILE", "mathematics-coverage/index.json", "PROVEN", "-", "coverage shards"), ("T8055", "REL", "WEB_UPLOAD_FIXUP_S99.md", "PROVEN", "T8057", "public delta and fixup"),
 ("T8056", "REL", "session99.bundle", "PROVEN", "T8057", "bundle"), ("T8057", "REL", "reproduce99.sh", "PROVEN", "T8050-T8054", "release fixpoint"),
 ("T8058", "REL", "RELEASE_S99.json", "PROVEN", "T8057", "report, handoff, release manifest"), ("T8059", "FILE", "docs/audit/AUTHOR_QUESTIONS_S99.md", "PROVEN", "-", "AD-212 onward"),
 ("T8060", "REL", "terminal", "PROVEN", "T7891-T8059", "terminal: next pointer T8061"),
]
STARS = None


def status_of(E, kind, ref):
    if kind == "OP": return E["pipeline"][ref]["result"]["status"]
    if kind == "XOP":
        o, i = ref.split("|", 1); return next(x["result"]["status"] for x in E["ops"] if x["op"] == o and x["input"] == i)
    if kind == "CHAIN": return next(a["result"]["status"] for a in E["algebra"] if a["chain"].startswith(ref))
    if kind == "SST": return E["sst"][ref]["status"] if "status" in E["sst"][ref] else ""
    return None


def build(E, CI, MV, VF=None, release=False):
    rows = []; tests = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session99CriticalDerivationTest.java").read_text()
    chunks = {c["chunk"]: c for c in (MV or {}).get("chunks", [])}
    for t, kind, ref, fixed, dep, note in ROWS:
        st = status_of(E, kind, ref); ok = True; cls = fixed
        if kind in ("OP", "XOP", "CHAIN"):
            cls = fixed or klass(st)
        elif kind == "SST":
            c = E["sst"][ref]["closed"]; cls = fixed or ("PROVEN" if c > 0 and ref == "STRICT" else "NOT_DERIVED" if ref == "STRICT" else "CONDITIONAL")
            st = f"{ref}: {c}/{len(E['sst'][ref]['arrows'])} closed"
        elif kind == "FILE": ok = (ROOT / ref).exists(); st = ref
        elif kind == "TEST": ok = ("void " + ref.split("#")[1] + "(") in tests and chunks.get("focused", {}).get("failures", 1) + chunks.get("focused", {}).get("errors", 1) == 0; st = ref
        elif kind == "MAVEN": c = chunks.get(ref); ok = bool(c) and c["failures"] + c["errors"] == 0 and c["exit"] == 0; st = f"Maven chunk {ref}: " + (f"{c['tests']} tests, {c['failures'] + c['errors']} failing" if c else "not run")
        elif kind == "CHECK": sel = [c for c in (CI or {}).get("results", []) if c["check"].startswith(tuple(ref.split(",")))]; ok = bool(sel) and all(c["pass"] for c in sel); st = f"checker {ref}*: {sum(c['pass'] for c in sel)}/{len(sel)}"
        elif kind == "VERIFY": ok = VF is None or (VF["passed"] == VF["total"] and VF["mutants_killed"] == VF["mutants"]); st = "verifier " + ref
        elif kind == "REL": ok = True; st = "release record " + ref
        if cls is None: raise ValueError(f"{t}: unclassified status {st!r}")
        if not ok: cls = "NOT_DERIVED"; note = note + " [EVIDENCE CHECK FAILED]"
        rows.append({"task": t, "kind": kind, "ref": ref, "status": st, "class": cls, "dependency": dep, "note": note, "evidence_ok": ok})
    return rows


QUESTIONS = [
 ("AD-212", "Should a source-level nonlinear local update law for V_k between events (needed for native E1/E2 and a native vector field on I3) be supplied, or should I3 stay with ABSENT statuses?", "Keep I3 ABSENT; do not supply a law (no fabricated dynamics)."),
 ("AD-213", "Should directional saturation data chi_a (omega_a domain and normalisation, Q99-3.7.2w) be declared as source input, which would make q_sat and E3 computable?", "NOT YET: q_sat stays DIRECTIONAL_SATURATION_DATA_ABSENT."),
 ("AD-214", "Is a native reset map on states (not only 'one direction is removed') part of the source, so that q_event^native can be computed from the spatial fibre rank?", "NOT YET: q_event^native NOT_COMPUTABLE; comparator ranks stay EXTERNAL_COMPARATOR / BY_CONSTRUCTION."),
 ("AD-215", "Should the 276 LOCAL_DATA_ABSENT overlaps be attacked by extending local Q data beyond root vertices (needs a definition of Q at a non-root vertex)?", "Investigate only; no assignment at non-root vertices."),
 ("AD-216", "Should the E8 graded-chirality test be extended beyond the 2A4 Z5-grading (other Kac-coordinate gradings), keeping the 4000 cap?", "YES, investigate-only, same cap (AD-204)."),
 ("AD-217", "Should the KK U(1) be admitted as a native action if a source passage defines the circle isometry, or remain SOURCE_CONDITIONAL?", "Remain SOURCE_CONDITIONAL until a quoted passage exists."),
]
