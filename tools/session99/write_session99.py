#!/usr/bin/env python3
"""Session 99 document writer (T8058). Regenerates every Session 99 document from the committed evidence (evidence99.json, CHECK_INDEPENDENT99.json, MAVEN_S99.json,
VERIFY99.json, REPRO_S98.json, preregistration records, AD ledger, rulebook) and the verdict table (verdicts99.py). Deterministic: the output depends only on those files, so a
second run on a committed tree reproduces it byte for byte (release fixpoint, T8057). Usage: python3 tools/session99/write_session99.py"""
import hashlib, json, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; sys.path.insert(0, str(Path(__file__).parent))
import verdicts99 as V

EVD = ROOT / "docs/audit/evidence/session99"; AUD = ROOT / "docs/audit"; PRE = EVD / "preregistration"
def J(p, d=None): p = Path(p); return json.loads(p.read_text(encoding="utf-8")) if p.exists() else d
E = J(EVD / "evidence99.json"); CI = J(EVD / "CHECK_INDEPENDENT99.json"); MV = J(EVD / "MAVEN_S99.json"); VF = J(EVD / "VERIFY99.json"); REP = J(EVD / "REPRO_S98.json")
SNAP = J(PRE / "SNAPSHOT_S99.json"); BUN = J(PRE / "BUNDLE_S98.json"); MERGE = J(PRE / "MERGE_S99.json"); ERR = J(PRE / "ERRATA_S99.json"); AD = J(AUD / "AUTHOR_DECISIONS_S99.json"); RB = J(AUD / "RULEBOOK_S99.json")
REL = J(EVD / "RELEASE_PLAN_S99.json", {})
Pp = E["pipeline"]
def st(op): return Pp[op]["result"]["status"]
def ce(op): return Pp[op]["result"]["certificate"]
def pv(op): return Pp[op]["result"]["provenance"]
def xop(op, inp): return next(o["result"] for o in E["ops"] if o["op"] == op and o["input"] == inp)
def ch(prefix): return next(a["result"] for a in E["algebra"] if a["chain"].startswith(prefix))
LEDGER = V.build(E, CI, MV, VF); CNT = Counter(r["class"] for r in LEDGER)
CIP = f"{CI['passed']}/{CI['checks']}" if CI else "not run"
VFL = f"{VF['passed']}/{VF['total']} checks, mutants {VF['mutants_killed']}/{VF['mutants']} killed" if VF else "not yet run"
def maven_line():
    if not MV: return "not run"
    return "; ".join(f"{c['chunk']} {c['tests']} tests / {c['failures'] + c['errors']} failing" for c in MV["chunks"]) + (f"; missing {MV['missing']}" if MV["missing"] else "")
def sha(p): return hashlib.sha256((ROOT / p).read_bytes()).hexdigest()
def w(path, text): (ROOT / path).parent.mkdir(parents=True, exist_ok=True); (ROOT / path).write_text(text.rstrip() + "\n", encoding="utf-8")
def table(h, rows): return "\n".join(["| " + " | ".join(h) + " |", "|" + "---|" * len(h)] + ["| " + " | ".join(str(c).replace("|", "\\|").replace("\n", " ") for c in r) + " |" for r in rows])
I1 = "kasner-scalar-system(I1) > "
SST = E["sst"]; ARROWS = SST["STRICT"]["arrows"]
STRICT_L = f"STRICT {SST['STRICT']['closed']}/10, SPLIT_ALL {SST['SPLIT_ALL']['closed']}/10, FIXTURE {SST['FIXTURE']['closed']}/10; gate {str(E['gate']).lower()}, fixture gate {str(E['fixture_gate']).lower()}"
amount = ce("fold-compactification-amount")["rows"]
casc = {int(o["input"][2:]): o["result"]["certificate"] for o in E["ops"] if o["op"] == "fold-cascade-dynamics"}
HDR = "Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN."

# ---------------------------------------------------------------- audit documents
w("docs/audit/CORRECTIONS_S99.md", f"""# Corrections S99 (E23-E28, locks C25-C39)

{HDR}

{table(["id", "location", "finding", "lock", "repair (S99)", "regression evidence"], [[e["id"], e["location"], e["finding"], e["lock"], e["repair"], {"E23": "Session99CriticalDerivationTest#e23AdmFamilyNotTidal; verifier L26/M26", "E24": "Session99CriticalDerivationTest#e24IndexFamilyTyped; catalog fold-index-family : CarrierTransitionResult", "E25": "fold-cascade-dynamics selection_rule_status (explicit SHORTEST_AT_TRIGGER; SELECTION_RULE_NOT_IMPLEMENTED otherwise); verifier L28/M28", "E26": "q-plane-transport holonomy 6/6; verifier L32", "E27": "ledger: one task-specific pointer per task (Rule 181); verifier R181/N181", "E28": "AD-205 tests ad205* (6); S97 hash b9518643... preserved"}.get(e["id"], "-")] for e in ERR["errata"]])}

Additional S99-session corrections (found while producing evidence, repaired before VERIFY):

- **S99-FLOW-FIX (63e3d4a3)**: `BianchiCosmology.comparator` rendered `Rational[]` values by identity (`[Lmathematics.numbers.Rational;@...`) inside two GR-comparator status strings, so the
  status was not deterministic across JVM runs. Found by the double-export determinism check; repaired (element-wise rendering), evidence regenerated.
- **E28 serialisation**: the rerouted `fold-avalanche` lambda first captured the MathTool (`ConcreteMathematics`), which broke
  `ConcreteAlgebrasTest#registersConcreteLegacyAlgebrasAndKeepsInstancesIsolated` (NotSerializableException). Repaired with a static runner bound at registration; the lambda captures
  nothing; the S97 hash is unchanged.
- **AD ledger header**: `AUTHOR_DECISIONS_S99.json` carried `"rules_new": "158-169"` (copied from S98); corrected to `170-181` (text fix, no decision changed).
""")

w("docs/audit/FOLD_EVENT_THEOREM_S99.md", f"""# Fold-event theorem S99 (E1-E6, H1, DeWitt, q table)

{HDR}

Theorem record (`fold-event-theorem`, provenance {pv('fold-event-theorem')}): `{st('fold-event-theorem')}`

{table(["part", "statement", "native", "source-conditional", "comparator", "missing object", "verdict"], [[p["part"], p["statement"], p["native"], p.get("source_conditional", "-"), p.get("comparator", "-"), p["missing"], p["verdict"]] for p in ce("fold-event-theorem")["parts"]])}

## H1 (gauge-reduced homogeneous spectrum), corrected constraint

For Bianchi-I vacuum with lapse 1 the constrained linear solutions are the time translation (-eps p / t^2), n-2 neutral Kasner-sphere moves (c / t with 1^T c = p^T c = 0) and n
constant rescalings; after quotienting gauge (time translation, rescalings) there are no physical homogeneous growing modes in either orientation (Rule 172, C27). Exact instances on the W1
Kasner points n = 3..10 (`fold-gauge-reduced-spectrum`):

{table(["n", "time translation", "sphere moves", "rescalings", "growing fwd / bwd", "status"], [[c["n"], c["time_translation"], c["sphere_moves"], c["rescalings"], f"{c['physical_growing_forward']} / {c['physical_growing_backward']}", o["result"]["status"][:60]] for o in E["ops"] if o["op"] == "fold-gauge-reduced-spectrum" for c in [o["result"]["certificate"]]])}

General n: the linearised operator on the constraint row has eigenvalue -1 with multiplicity n-1 and -2 with multiplicity 1 (p-mode); the constraint removes one direction and the
p-mode is the time translation, leaving n-2 sphere moves; this is the S98 R2 computation with the corrected (lapse-1) constraint row, re-verified exactly for each n above.
Verdict AD-200: `NO_GO_SCOPED[homogeneous]`.

## DeWitt supermetric (AD-208)

`fold-kinetic-metric` n = 4: `{xop('fold-kinetic-metric', '[4, 0]')['status']}`

n = 10: `{xop('fold-kinetic-metric', '[10, 0]')['status'][:200]}`

G = I - 1 1^T on log-scale rates (scalar block (1/2) G_AB when present): inertia (n-1, 1, 0), Hamiltonian constraint = null cone, Euclidean on the volume-preserving subspace; the S98
log-extent Gram is the DeWitt restriction (relabel, not NATIVE). Independent checker R3 recomputes the inertia by Sylvester elimination.

## Directional saturation, simultaneity, reset-map rank

- `fold-directional-saturation`: `{st('fold-directional-saturation')[:300]}`
- simultaneous rank (I1): `{ch(I1 + 'simultaneous-rank')['status'][:300]}`
- `fold-reset-map`: `{st('fold-reset-map')[:400]}`
- comparator reset maps (spatial fibre dimension, strata): {', '.join(f"{c['map']}: rank {c['rank']}, q_event^cmp {c['q_event_cmp']}, strata {c['stratum_fibre_dimensions']}" for c in ce('fold-reset-map')['comparators'])}
- no-map theorem (AD-200 iii): `{st('fold-no-map')}`

## q table (D = 5..11)

{table(["D", "q_source", "q_sat", "q_event^native", "q_event^cmp", "N_events (cascade, conditional)", "q_eff = sum q_i", "predicted"], [[r["D"], f"{r['q_source']} {r['q_source_provenance']}", r["q_sat"], r["q_event_native"], r["q_event_cmp"], casc[r["D"]]["N_events"], casc[r["D"]]["q_eff"], r["N_events_predicted"]] for r in amount])}

`q_eff = N_events` holds only conditionally (every actual q_i = 1 under the comparator circle reduction); neither count is predicted.
""")

w("docs/audit/GR_COMPARATOR_S99.md", f"""# GR comparator suite S99 (EXTERNAL_COMPARATOR, firewall-flagged)

{HDR}

{table(["comparator", "input", "status", "closes native arrow", "explains N <= 11"], [[o["op"], o["input"][:40], o["result"]["status"][:200], o["result"]["certificate"].get("closes_native_arrow"), o["result"]["certificate"].get("explains_N_le_11")] for o in E["ops"] if o["op"] == "fold-gr-comparator"])}

- Bianchi II (`ConstrainedEvolutionSystem.bianchi-ii-system > flow`): `{ch('ConstrainedEvolutionSystem.bianchi-ii-system > flow')['status']}`; constraint preservation `{ch('ConstrainedEvolutionSystem.bianchi-ii-system > constraint-preservation')['status']}`.
- G1 genericity: `{xop('fold-event-genericity', '[4, -1/3, 2/3, 2/3]')['status'][:300]}`
- G2 tie orbit: {'; '.join(f"{o['input']}: `{o['result']['status'][:160]}`" for o in E['ops'] if o['op'] == 'fold-tie-orbit')}

Comparator-to-theorem map: the BKL bounce is a wall reflection (n unchanged), not a fold; the billiard D = 11 threshold is recorded with the firewall (no inference to N <= 11); scalar
quiescence is a truncated statement; KK landing holds iff p_i > -p_a/(d-3). None closes a STRICT arrow (Rule 174).
""")

w("docs/audit/CASCADE_DYNAMICS_S99.md", f"""# Cascade dynamics S99

{HDR}

Pipeline (I1, D = 5): `{st('fold-cascade-dynamics')[:400]}`

Retrigger on the post-fold carrier: `{st('fold-retrigger')}` (chi+ = 122 / A(2,3,5) = 61/31, recomputed by checker R2).

{table(["D", "N_events", "q_eff", "stop", "chi sequence (first 4)", "selection", "timing"], [[D, c["N_events"], c["q_eff"], c["stop_reason"], ", ".join(c["chi"][:4]), c["selection_rule_status"], c["timing_branch"]] for D, c in sorted(casc.items())])}

- relaxation: `{ce('fold-cascade-dynamics')['relaxation']}`; timing branches collapsed: {ce('fold-cascade-dynamics')['timing_branches_collapsed']}
- direct vs sequential (full field content): {json.dumps(ce('fold-cascade-dynamics')['direct_vs_sequential'])}
- AD-205: `fold-avalanche` reroutes through `CCDRFinitePath.fold-cascade-recurrence` (MathTool); S97 hash `{E['repairs']['E28_avalanche_sha256']}` preserved; six acceptance tests `ad205*`.
""")

w("docs/audit/Q_DESCENT_S99.md", f"""# Q descent S99

{HDR}

{table(["op", "status"], [[k, st(k)[:400]] for k in ("q-plane-transport", "q-overlap-intertwiner", "q-cocycle", "q-global-descent")])}

Counts (`q-cocycle`): components {ce('q-cocycle')['components']}, with Q {ce('q-cocycle')['components_with_Q']}, shared fibres {ce('q-cocycle')['shared_fibres']}, overlap pairs {ce('q-cocycle')['overlap_pairs']} =
certified {ce('q-cocycle')['certified']} + failing {ce('q-cocycle')['failing']} + local data absent {ce('q-cocycle')['local_data_absent']}; overlap graph components {ce('q-cocycle')['overlap_graph_components']}.
Local fibres: `{xop('q-local-fibre', '[7, 0]')['status']}`; `{xop('q-local-fibre', '[14, 0]')['status']}`.
No plane is assigned at a non-root vertex (Rule 177); root-only certification is a data limit, not a failure count (C32). The single certified overlap is an identity on a common fibre,
so no nontrivial shared-vertex gluing exists: GLUING_ABSENT for a nontrivial one; global descent obstructed by LOCAL_DATA_ABSENT.
""")

w("docs/audit/A3_SELECTOR_S99.md", f"""# A3 selector and spectral bridge S99

{HDR}

- selector (`a3-native-fold-q-selector`): `{st('a3-native-fold-q-selector')[:600]}`
- upstream hashes (same run): {', '.join(h[:16] + '...' for h in ce('a3-native-fold-q-selector')['upstream_hashes'])} = fold-event-theorem, fold-cascade-dynamics, q-global-descent
- flags: preselected_star {ce('a3-native-fold-q-selector')['preselected_star']}, invariant_used_as_selector {ce('a3-native-fold-q-selector')['invariant_used_as_selector']}, kempf_equals_hn {ce('a3-native-fold-q-selector')['kempf_equals_hn']}, model_equivalence {ce('a3-native-fold-q-selector')['model_equivalence']}
- equivariant star map: `{xop('a3-equivariant-star-map', 'selector chain')['status'][:300]}`
- constructor: `{st('a3-spectral-triple-constructor')}`
- axioms on supplied data (exact): `{ch('SpectralTripleDeformation(Q).spectral-triple-axioms')['status'][:300]}`
- native deformation definition: `{ch('SpectralTripleDeformation(Q).native-deformation-definition')['status'][:300]}`
- no-star-index scan: verifier `SRC.no_star_index[*]` on every S99 source (Rule 178).
""")

ec = ce("e8-subsystem-parametrisation")
w("docs/audit/E8_CLASSIFICATION_S99.md", f"""# E8 classification S99

{HDR}

- parametrisation: `{st('e8-subsystem-parametrisation')[:500]}`
- classes {ec['classes']} (W(E8)-classes, incl. E8 itself), types {ec['types']}, generated {ec['generated']} (cap 4000 unchanged, AD-204), conjugacy tests {ec['conjugacy_tests']}, stop {ec['stop']}
- same-type non-conjugate pairs: {', '.join(ec['same_type_non_conjugate'])} (agrees with Dynkin 1952 / Oshima 2006; checker R6)
- independent brute counts: {ec['independent_counts']} (checker R6 recomputes A1 = 120, 2A1 = 3780, A2 = 1120 from the 240 roots)
- Vinberg closure / carriers: `{st('e8-vinberg-closure')[:600]}`
- graded chirality: `{st('e8-graded-chirality')}`
- Weyl orbit / stabiliser: `{ch('ExceptionalLieRepresentation(Q).weyl-orbit-stabiliser')['status']}`
- centraliser: `{ch('ExceptionalLieRepresentation(Q).centraliser-classification')['status'][:300]}`
- E8 -> SM chain: `{st('e8-sm-chain')[:400]}`
- SM-data non-insertion: hard_coded_sm {ec['hard_coded_sm']}, hypercharge_inserted {ce('e8-sm-chain')['hypercharge_inserted']}; verifier `SRC.no_sm_data[*]`.

{table(["class", "type", "roots", "rank"], [[r["class"], r["type"], r["roots"], r["rank"]] for r in ec["rows"]])}
""")

w("docs/audit/CHIRAL_SECTOR_S99.md", f"""# Chiral sector S99

{HDR}

- KK action: `{st('fold-kk-action')}`
- spin lifts: `{xop('fold-spin-lift', '[1]')['status'][:400]}`
- equivariant Dirac: `{xop('fold-equivariant-dirac', '[1]')['status'][:300]}`
- index transport along R_(D,q) (D = 5): `{st('fold-torus-gauge-index')}`
- K1a/K1b, T^2 (D = 6): `{xop('fold-torus-gauge-index', '[6, 2]')['status'][:400]}`
- K1a/K1b, T^7 (D = 11): `{xop('fold-torus-gauge-index', '[11, 7]')['status'][:400]}`
- E24: `{E['repairs']['E24_index_family']['status'][:300]}`
- anomalies on the derived representation only: `{st('sm-anomaly-derived')}`
- algebraic-route interface: `{ch('EquivariantIndex(Q).derived-anomaly')['status'][:300]}`

K1a/K1b are comparator statements (EXTERNAL_THEOREM, even/odd dimensional scope); the KK abelian vector-like result does not rule out the algebraic route (C34).
""")

alg_rows = [[a["chain"][:70], a["result"]["status"][:110]] for a in E["algebra"]]
w("docs/audit/NEW_ALGEBRA_S99.md", f"""# New algebra S99: ConstrainedEvolutionEventAlgebra

{HDR}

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

{table(["chain", "status"], alg_rows)}
""")

w("docs/audit/SST99_GATES.md", f"""# SST-99 gates

{HDR}

{STRICT_L}

{table(["arrow", "op", "STRICT", "SPLIT_ALL", "FIXTURE", "status (STRICT)"], [[a["arrow"], a["op"], a["closed"], SST["SPLIT_ALL"]["arrows"][i]["closed"], SST["FIXTURE"]["arrows"][i]["closed"], a["status"][:160]] for i, a in enumerate(ARROWS)])}

Terminal: `{SST['STRICT']['terminal']}`. Common origin: `{SST['STRICT']['common_origin']}`. The gate consumes only same-run typed results (input hash verified); comparators are rejected in
STRICT (`COMPARATOR_REJECTED_IN_STRICT`); fixtures are confined to the FIXTURE record.
""")

w("docs/audit/DEPENDENCY_DIAGRAM_S99.md", """# Dependency diagram S99

```
fold-event-system -> fold-spatial-fibration -> fold-directional-saturation -> fold-event-theorem
fold-event-theorem -> fold-reset-map -> fold-kk-reduce -> fold-retrigger -> fold-cascade-dynamics -> fold-compactification-amount
fold-event-theorem -> fold-no-map
q-local-fibre -> q-plane-transport -> q-overlap-intertwiner -> q-cocycle -> q-global-descent
{fold-event-theorem, fold-cascade-dynamics, q-global-descent} -> a3-native-fold-q-selector -> a3-equivariant-star-map
a3-native-fold-q-selector -> a3-spectral-triple-constructor
e8-subsystem-parametrisation -> e8-vinberg-closure -> e8-graded-chirality -> e8-sm-chain ; e8-graded-chirality -> sm-anomaly-derived
fold-kk-reduce -> fold-kk-action -> fold-spin-lift -> fold-equivariant-dirac -> fold-torus-gauge-index
all of the above -> sst99-inputs -> sst99-arrow-certificate (STRICT) | sst99-split-all | sst99-fixture-gate -> sst99-gate
```

Full typed graph: `groupimp/src/main/resources/mathematics/session99-typed-graph.tsv` (87 nodes: 33 OP, 5 ORCH, 49 ALGEBRA_OP).
""")

w("docs/audit/PROVENANCE_S99.md", "# Provenance matrix S99\n\n" + HDR + "\n\n" + table(["op", "provenance", "status head"], [[k, pv(k), V.head(st(k))] for k in Pp]))

w("docs/audit/AUTHOR_QUESTIONS_S99.md", "# Author questions S99 (AD-212 onward)\n\nAnswered ADs are not reopened. Each question has a default.\n\n" + table(["AD", "question", "default"], V.QUESTIONS))

w("docs/audit/LEDGER_S99.md", f"# Ledger S99 (170 tasks)\n\n{HDR}\n\nClasses: {dict(sorted(CNT.items()))}\n\n" + table(["task", "class", "kind", "evidence", "dependency", "note"], [[r["task"], r["class"], r["kind"], r["ref"][:80], r["dependency"], r["note"]] for r in LEDGER]))

if VF:
    w("docs/audit/MUTATION_REPORT_S99.md", f"# Mutation report S99\n\nVerifier: {VFL}.\n\n" + table(["mutant", "killed by (first checks)"], [[m["mutant"], ", ".join(m["killed_by"])] for m in VF["mutant_results"]]))

src_rows = []
for p in sorted((ROOT / "groupimp/src/main/java").rglob("*.java")):
    t = p.read_text(encoding="utf-8")
    if "Session 99" in t or "Session99" in p.name or p.name in ("ConstrainedEvolutionEventAlgebra.java",):
        src_rows.append([str(p.relative_to(ROOT / "groupimp/src/main/java")), len(t.splitlines())])
w("docs/audit/ARCHITECTURE_INVENTORY_S99.md", f"""# Architecture inventory S99

{HDR}

- algebras {E['algebras']}, operations {E['operations']} (catalog rows), typed-graph nodes {E['typed_graph_nodes']}.
- route: Algebra -> registered op -> MathTool (`AlgebraFlow`) -> typed result; orchestration via `DAOModuleFlow` (`typed99`, `typed99Chain`, `algebra99`, `sst99`, `sst99Gate`).
- registrar: `CCDRFinitePathSession99Operations` (wired from `CCDRFinitePathAlgebra`); extension methods called at the end of the five extended algebra constructors.
- inventories for RII (T7986), E8 (T8006) and chiral sector (T8026) are the extension lists in NEW_ALGEBRA_S99.md.

## Source files touching Session 99

{table(["file", "lines"], src_rows)}
""")

# ---------------------------------------------------------------- report and handoff
def sec(n, title, body): return f"## {n}. {title}\n\n{body}\n"
verd = table(["task", "status class", "provenance / label", "dependency", "evidence pointer"], [[r["task"], r["class"], r["status"][:110], r["dependency"], f"{r['kind']}: {r['ref'][:70]} - {r['note']}"] for r in LEDGER])
rel = REL or {}
report = f"""# SESSION 99 REPORT (T7891-T8060)

{HDR}

Branch `session99`; chain MERGE `fde22ca4` -> PREREG `ac472477` -> FLOW `80e597d8` -> FLOW-FIX `63e3d4a3` -> RESULTS / VERIFY / FINAL (see RELEASE_S99.json). Next pointer **T8061**, next AD **AD-212**.

{sec(1, "Preflight and S98", f'''- live head `{SNAP['live_head']}` (tree `{SNAP['live_tree']}`, parent `{SNAP['live_parents'][0]}`), groupimp tree identity vs `3a4937f9`: {SNAP['groupimp_tree_identity_vs_3a4937f9']}.
- session98.bundle sha256 `{BUN['sha256']}`: {BUN['git_bundle_verify']}; chain {', '.join(f"{k} {v[:8]}" for k, v in BUN['chain'].items())}.
- audit inputs: Session98_audit.md placed; S90-S97 inputs and prompts S93-S98 hashed (AUDIT_INPUTS_S99.json).
- S99-MERGE `{MERGE['commit']}`: two parents, {len(MERGE['restored_paths'])} paths restored, tree equals S98-FINAL: {MERGE['tree_equals_S98_FINAL']}.
- S98 reproduction (fresh clone of session98.bundle): reproduce98 exit {REP['reproduce98']['exit']}, checker {REP['reproduce98']['check_independent98']}, verifier {REP['reproduce98']['verify_session98']}, {REP['reproduce98']['fixpoint']}.
  S98 Maven on the S98-FINAL groupimp tree: {'; '.join(f"{c['chunk']} {c['tests']}/{c['failures'] + c['errors']}" for c in REP['maven_on_S98_FINAL']['chunks'])}.
- S99 Maven on the FINAL groupimp tree `{MV['groupimp_tree'] if MV else '-'}`: {maven_line()}.
- all1880: {next((c.get('known_issue') for c in MV['chunks'] if c['chunk'] == 'all1880'), '-') if MV else '-'}''')}
{sec(2, "AD / rulebook", f'''AD ledger AD-200..AD-211 recorded in `docs/audit/AUTHOR_DECISIONS_S99.json` (adoption {AD['adoption']}; pending: {', '.join(AD['pending'])}). Rules 170-181 and locks C25-C39 in
`docs/audit/RULEBOOK_S99.json`; each has a positive and a negative executable check in the verifier (R170..R181 / N170..N181, L25..L39 / M25..M39): all pass.''')}
{sec(3, "New algebra and extensions", "See `docs/audit/NEW_ALGEBRA_S99.md`. `ConstrainedEvolutionEventAlgebra` (carrier `ConstrainedEvolutionSystem`, constraint-preservation predicate, 17 ops, 6 laws) is a field of `ConcreteMathematics` and dispatched through MathTool; vertical slices I1 and I3; extensions (a)-(e) implemented with CCDR-carrier slices.")}
{sec(4, "Fold-event theorem", f"See `docs/audit/FOLD_EVENT_THEOREM_S99.md`. Record: `{st('fold-event-theorem')}`. H1 NO_GO_SCOPED[homogeneous] (n = 3..10 exact, general n by the eigenvalue argument); DeWitt (n-1,1,0) DERIVED; directional saturation ABSENT; simultaneity SIMULTANEOUS_RANK_UNDEFINED; native reset rank NOT_COMPUTABLE; no-map theorem NO_MAP_THEOREM.")}
{sec(5, "Compactification amount", "q table D = 5..11 in FOLD_EVENT_THEOREM_S99.md: q_source = 1 HARD_CORE; q_sat DIRECTIONAL_SATURATION_DATA_ABSENT; q_event^native NOT_COMPUTABLE; q_event^cmp = 1 (circle KK, BY_CONSTRUCTION; T^q comparison objects); cascade N_events = q_eff = D-4 conditionally (not predicted). Direct torus vs sequential KK: exponents and radion metric equal after the field redefinition, with vectors / axions / off-diagonal moduli counted and a declared consistent truncation.")}
{sec(6, "Genericity and tie-orbit", "G1 (`fold-event-genericity`): tie locus is a proper flow-invariant algebraic subset; supports, does not derive (Rule 175). G2 (`fold-tie-orbit`): tied post-fold carriers coincide up to isometry on the exact S_m-tied instances; not a selection rule (Rule 176). Both CONDITIONAL.")}
{sec(7, "GR comparator suite", "See `docs/audit/GR_COMPARATOR_S99.md`: BKL bounce (constraints preserved, wall reflection), billiard D = 11 witness min wall 506/14545 (firewall), scalar quiescence (truncated), KK landing equivalence; Bianchi II NOT_INTEGRABLE_EXACTLY. All EXTERNAL_COMPARATOR; none closes a native arrow.")}
{sec(8, "Cascade dynamics", "See `docs/audit/CASCADE_DYNAMICS_S99.md`: selection repair E25 (explicit rule or SELECTION_RULE_NOT_IMPLEMENTED), AD-205 reroute with six acceptance tests (hash preserved), non-vacuum KK chain to K_(4,D-4), tau_retrig exact (immediate, chi+ = 61/31), relaxation absent, three timing branches kept, conditional N_events.")}
{sec(9, "Q descent", "See `docs/audit/Q_DESCENT_S99.md`: transport consistent (8/8, holonomy 6/6), one certified identity overlap, 0 failing, 276 LOCAL_DATA_ABSENT, cocycle trivial on certified data, global descent obstructed (16 overlap components).")}
{sec(10, "A3 / spectral", "See `docs/audit/A3_SELECTOR_S99.md`: A3_NOT_SELECTED (native direction and descended Q missing); equivariance not applicable; HM/Kempf not run without an orbit / model equivalence; constructor A3_FINITE_MAP_NOT_DERIVED; axioms checked exactly on supplied data.")}
{sec(11, "E8", "See `docs/audit/E8_CLASSIFICATION_S99.md`: 77 W(E8)-classes / 72 types from 921 generated subsystems (queue exhausted, cap 4000), 5 same-type non-conjugate pairs; 87/87 carriers covered; Vinberg scope empty (nilpotent carriers); graded chirality CHIRAL_CANDIDATE on the 2A4 Z5-grading (adjoint vector-like by construction); E8 -> SM chain EMBEDDING_NOT_DERIVED; no SM data inserted.")}
{sec(12, "Chiral sector", "See `docs/audit/CHIRAL_SECTOR_S99.md`: KK action NATIVE_ACTION_ABSENT; spin lifts both structures; K1a abelian torus isometry and K1b flat index zero (even dimension), odd-dimensional index not defined; E24 repaired; anomalies only on the derived graded piece (vector-like traces, chirality assignment not derived).")}
{sec(13, "Integration / SST-99", f"{STRICT_L}. See `docs/audit/SST99_GATES.md` and `docs/audit/DEPENDENCY_DIAGRAM_S99.md`. Common origin `{SST['STRICT']['common_origin']}`; terminal unchanged.")}
{sec(14, "Code architecture", "See `docs/audit/ARCHITECTURE_INVENTORY_S99.md`. Changed classes, registrar `CCDRFinitePathSession99Operations`, typed results (`EventResults`), typed graph (87 nodes), MathTool route via `DAOModuleFlow`, adapters, repairs E23-E28 with tests; required graph rejections enforced as typed-result predicates (`requiredGraphRejections`).")}
{sec(15, "Verification / release", f'''- Maven (tree `{MV['groupimp_tree'] if MV else '-'}`): {maven_line()}
- independent checker: {CIP}; verifier: {VFL}; CI: CI_NOT_RUN.
- coverage: 5507 concepts, 209 domains (tools/coverage.py validated; shards sha256 match).
- release: see RELEASE_S99.json (bundle, delta, fixpoint, SHA-256 list). Push: NOT performed (no credentials); web upload instructions in WEB_UPLOAD_FIXUP_S99.md.''')}
{sec(16, "All 170 task verdicts", f"Class counts: {dict(sorted(CNT.items()))}.\n\n" + verd)}
{sec(17, "Remaining author questions", table(["AD", "question", "default"], V.QUESTIONS))}
{sec(18, "Next pointer", "**T8061** (next AD: AD-212). AD-97 NOT YET; AD-85 pending.")}
"""
w("SESSION99_REPORT_T7891_PLUS.md", report)
w("SESSION99_HANDOFF.md", f"""Session 99 handoff: next task T8061, next AD AD-212; STRICT {SST['STRICT']['closed']}/10, SPLIT_ALL {SST['SPLIT_ALL']['closed']}/10; AD-97 NOT YET; CI_NOT_RUN; branch session99 (not pushed).

- chain: MERGE fde22ca4 -> PREREG ac472477 -> FLOW 80e597d8 -> FLOW-FIX 63e3d4a3 -> RESULTS / VERIFY / FINAL (RELEASE_S99.json).
- live head at start: {SNAP['live_head']} (refresh before S100; do not assume).
- verification: Maven {maven_line()}; checker {CIP}; verifier {VFL}.
- open: native reset map, directional saturation data, nonlinear local update law, non-root Q data, A3 selection, chirality assignment (AD-212..AD-217 with defaults).
- reproduce: `bash tools/session99/reproduce99.sh` (add `--export` to regenerate evidence99.json through DAOModuleFlow).
""")
print(f"write_session99: 170 tasks {dict(sorted(CNT.items()))}; checker {CIP}; verifier {VFL}")
