#!/usr/bin/env python3
"""Session 100 document writer (T8227). Regenerates every Session 100 document from the committed evidence (evidence100.json, CHECK_INDEPENDENT100.json, MAVEN_S100.json,
VERIFY100.json, REPRO_S99.json, preregistration records, AD ledger, rulebook) and the verdict table (verdicts100.py). Deterministic: the output depends only on those files, so a
second run on a committed tree reproduces it byte for byte (release fixpoint, T8224). Usage: python3 tools/session100/write_session100.py"""
import hashlib, json, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; sys.path.insert(0, str(Path(__file__).parent))
import verdicts100 as V

EVD = ROOT / "docs/audit/evidence/session100"; AUD = ROOT / "docs/audit"; PRE = EVD / "preregistration"
def J(p, d=None): p = Path(p); return json.loads(p.read_text(encoding="utf-8")) if p.exists() else d
E = J(EVD / "evidence100.json"); CI = J(EVD / "CHECK_INDEPENDENT100.json"); MV = J(EVD / "MAVEN_S100.json"); VF = J(EVD / "VERIFY100.json"); REP = J(EVD / "REPRO_S99.json")
SNAP = J(PRE / "SNAPSHOT_S100.json"); BUN = J(PRE / "BUNDLE_S99.json"); MERGE = J(PRE / "MERGE_S100.json"); ERR = J(PRE / "ERRATA_S100.json"); AD = J(AUD / "AUTHOR_DECISIONS_S100.json")
PRED = J(PRE / "PREDICTIONS_S100.json"); REL = J(EVD / "RELEASE_PLAN_S100.json", {}); E99 = J(ROOT / "docs/audit/evidence/session99/evidence99.json")
Pp = E["pipeline"]
def st(op): return Pp[op]["result"]["status"]
def ce(op): return Pp[op]["result"]["certificate"]
def pv(op): return Pp[op]["result"]["provenance"]
def xop(op, inp): return next(o["result"] for o in E["ops"] if o["op"] == op and o["input"] == inp)
def ch(prefix): return next(a["result"] for a in E["algebra"] if a["op"].startswith(prefix))
def fx(op): return E["fixture_only"][op]["result"]
CI_ROWS = {c["check"]: c for c in CI["rows"]} if CI else {}
LEDGER = V.build(E, CI, MV, VF); CNT = Counter(r["class"] for r in LEDGER)
CIP = f"{CI['pass']}/{CI['checks']}" if CI else "not run"
VFL = f"{VF['passed']}/{VF['total']} checks, mutants {VF['mutants_killed']}/{VF['mutants']} killed" if VF else "not yet run"
def maven_line():
    if not MV: return "not yet run"
    return "; ".join(f"{c['chunk']} {c['tests']} tests / {c['failures'] + c['errors']} failing" for c in MV["chunks"]) + (f"; missing {MV['missing']}" if MV["missing"] else "")
def w(path, text): (ROOT / path).parent.mkdir(parents=True, exist_ok=True); (ROOT / path).write_text(text.rstrip() + "\n", encoding="utf-8")
def table(h, rows): return "\n".join(["| " + " | ".join(h) + " |", "|" + "---|" * len(h)] + ["| " + " | ".join(str(c).replace("|", "\\|").replace("\n", " ") for c in r) + " |" for r in rows])
I1 = "ConstrainedEvolutionSystem.kasner-scalar-system(I1) > "; LA = "LocalCarrierAtlas.p7-atlas > "
SST = E["sst"]; ARROWS = SST["STRICT"]["arrows"]
STRICT_L = f"STRICT {SST['STRICT']['closed']}/10, SPLIT_ALL {SST['SPLIT_ALL']['closed']}/10, FIXTURE {SST['FIXTURE']['closed']}/10; gate {str(E['gate']).lower()}, fixture gate {str(E['fixture_gate']).lower()}"
HDR = "Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN."

# ---------------------------------------------------------------- corrections (actual repairs; the preregistered task/test pointers are kept verbatim in ERRATA_S100.json)
ACTUAL = {"E29": ("T8137, T8138", "Session100CriticalDerivationTest#firstHitAndTrigger; checker FH.*"),
          "E30": ("T8076-T8084", "Session100CriticalDerivationTest#occupancyTensorAndSelection; checker OT1.*, OT2.*"),
          "E31": ("T8107-T8109", "Session100CriticalDerivationTest#capacityTimingBurst; checker CD1.chi+_f0=61/31(S99 E31)"),
          "E32": ("T8186, T8187", "Session100CriticalDerivationTest#fermionicRealizationAndChiral (fold-kk-action-criterion); checker KA1.*"),
          "E33": ("T8195-T8200", "Session100CriticalDerivationTest#constrainedEvolutionSystemAdditions (six extensions through MathTool)"),
          "E34": ("T8212, T8218", "verify_session100 TASK.assertion_ids_unique / TASK.evidence_specific"),
          "E35": ("T8225", "verify_session100 DOC.h1_rows_distinct (FOLD_EVENT_THEOREM_S100.md H1 table, one row per n)"),
          "E36": ("T8064, T8221, T8222", "check_public_tree100.py; verify_session100 FILES.* / PUB.*"),
          "SF1": ("T8091-T8093", "Session100CriticalDerivationTest#selectionRulesSF1; checker SF1.*")}
w("docs/audit/CORRECTIONS_S100.md", f"""# Corrections S100 (E29-E36, SF1; locks C40-C60)

{HDR}

{table(["id", "location", "issue", "repair (S100)", "actual repair tasks", "regression evidence"], [[e["id"], e["where"], e["issue"], e["repair"], ACTUAL[e["id"]][0], ACTUAL[e["id"]][1]] for e in ERR["errata"]])}

Pointer drift in the preregistration: `ERRATA_S100.json` (frozen at S100-PREREG) names planned task numbers and planned test names (e.g. `firstHitOffSurface`, `sf1Witness`) that
were assigned before the task list was laid out against the code. The record stays unchanged (preregistration is immutable); the two right-hand columns above are the actual
tasks and the actual test methods / checks that carry each regression. No erratum was dropped.

SF1 exact witness: uniform box (1,1,1,3): U = diag(1/4, 1/4, 1/4, 9/4), least occupancy selects axes {{0, 1, 2}} (q_sel = 3), while the isoperimetric rule selects axis 3 under both
exponent readings (scale-invariant 2/3, literal 3/4) - `{xop('fold-selection-rules', '[0, 4, 0, 1, 1, 1, 3, 0]')['status']}`.

Session corrections found while producing S100 evidence (repaired before RESULTS):

- `fold-occupancy-tensor` id collided with the S96 operation of the same name: the S100 operation is `fold-occupancy-tensor-v2` (carrier `S100OccupancyTensorResult`); the S97
  `OccupancyTensorResult` is the precursor and is unchanged.
- Javadoc task labels on Session100Pipeline / SST100Inputs / Session100Integration / SST100Result / E8KacGradings / FermionicRealizationTheory pointed at the wrong task ranges;
  corrected to T8206 / T8207-T8211 / Block F T8168-T8185 / Block G T8186-T8205 (comment-only change).
- FIXTURE first hit (I1 content 61) is confined to `fixture_only` in the evidence and never enters STRICT or SPLIT_ALL (Rule 187).
- Maven all1880: the eight Session 100 extension-hook operations added to legacy algebras made `ConcreteAlgebrasTest.all1880...` fail first with
  `expected:<25> but was:<23>` (line 525), an S100-introduced regression that would have masked the pre-existing NPE. Repaired: the legacy expected-value table now
  excludes exactly those eight operations (each is dispatched through AlgebraFlow in Session100CriticalDerivationTest); the chunk again fails only with the pre-existing
  NullPointerException (line 532; line 524 on S99-FINAL), which stays classified, not masked.
""")

# ---------------------------------------------------------------- fold-event theorem (Blocks B and D) with the E35 H1 regeneration
h1 = {}
for o in E99["ops"]:
    if o["op"] == "fold-gauge-reduced-spectrum":
        c = o["result"]["certificate"]; h1.setdefault(c["n"], {"inputs": [], "c": c, "status": o["result"]["status"]})["inputs"].append(o["input"])
amount = ce("fold-compactification-amount-v2")["rows"]
cod = ce("fold-selection-codimension")["rows"]
w("docs/audit/FOLD_EVENT_THEOREM_S100.md", f"""# Fold-event theorem S100 (occupancy selection OT1-OT4, SF1, NR1, first hit, q table v2)

{HDR}

## OT1-OT4 occupancy tensor and spectral selection

- `fold-occupancy-tensor-v2` (I3 box (1,2,3,5), provenance {pv('fold-occupancy-tensor-v2')}): `{st('fold-occupancy-tensor-v2')}`; U = diag({', '.join(ce('fold-selection-rules')['U_diag'])}), tr U = S_total = 30.
- kernel claims: {'; '.join(f"{k}: {v}" for k, v in ce('fold-occupancy-tensor-v2')['kernel_claims'].items())}
- `fold-selection-subspace`: `{st('fold-selection-subspace')}`; (1,1,1,3): `{xop('fold-selection-subspace', '[4, 0, 1, 1, 1, 3, 0]')['status']}`; (1,1,2): `{xop('fold-selection-subspace', '[3, 0, 1, 1, 2, 0]')['status']}`; non-uniform (2,2,3,3,7): `{xop('fold-selection-subspace', '[5, 0, 2, 2, 3, 3, 7, 0]')['status']}`.
- OT2 (source frame vs spectral): `{st('fold-source-frame-selection')}`. q_sel and q_frame stay distinct; the Rayleigh witness U = R diag(1,3) R^T (checker OT2.rayleigh_non_eigenframe) shows a frame-axis minimum 43/25 > lambda_min = 1.
- OT3: `{st('fold-selection-codimension')}`

{table(["n", "q", "dim Sym(n)", "stratum dim", "codim", "q(q+1)/2 - 1", "diagonal codim"], [[r["n"], r["q"], r["ambient"], r["stratum_dim"], r["codim"], r["formula"], r["diag_codim"]] for r in cod])}

Genericity is a statement in matrix space; it is not transferred to initial data (no first-hit transversality of the occupancy map is available: the vector field is ABSENT on I3).

## SF1 and the selection-rule comparison

- I3 box: `{st('fold-selection-rules')}`
- (1,1,1,3): `{xop('fold-selection-rules', '[0, 4, 0, 1, 1, 1, 3, 0]')['status']}`
- grid n = 3: `{xop('fold-selection-rules', '[1, 3, 3]')['status']}`
- grid n = 4: `{xop('fold-selection-rules', '[1, 4, 4]')['status']}`

Least occupancy is the primary reading and the isoperimetric rule a comparator (AD-219 default, DEFAULT_PENDING_AUTHOR); no bridge is silently resolved.

## NR1 metric-projection reset

- SINGLE (I3): `{st('fold-metric-reset')}`
- SINGLE (1,1,1,3): `{xop('fold-metric-reset', '[4, 0, 1, 1, 1, 3, 0, 0]')['status']}`
- PROJECTOR (1,1,1,3): `{xop('fold-metric-reset', '[4, 0, 1, 1, 1, 3, 0, 1]')['status']}`
- hard-core test (I3): `{st('fold-hard-core-test')}`; (1,1,1,3): `{xop('fold-hard-core-test', '[4, 0, 1, 1, 1, 3, 0]')['status']}`
- constraint transport (I1): `{ch(I1 + 'reset-constraint-transport')['status']}` - projection is not KK reduction; full-state reset ABSENT (AD-214).

Both completions are reported, neither adopted (AD-220 default).

## First hit and E29

- I1 on-Sigma datum (E29 repair): `{ch(I1 + 'first-hit')['status'][:300]}`
- I1 off-surface FIXTURE (content 61, chi0 = 1/2; never used in STRICT): `{fx('fold-first-hit')['status'][:400]}`
- I3: `{st('fold-trigger-reached')}`
- RVM: energy exchange is not equated with entropy transfer (equation of state, temperature, volume evolution and Weyl entropy evolution absent): no conditional flow (T8139 NOT_DERIVED).
- Native action / kinetic search (T8131): no quoted action; `ConstrainedVariationalStabilityAlgebra` NOT_CREATED[no native action] (T8132).

## H1 table (E35: regenerated, one row per n)

{table(["n", "inputs", "time translation", "sphere moves", "rescalings", "growing fwd / bwd"], [[n, ", ".join(v["inputs"]), v["c"]["time_translation"], v["c"]["sphere_moves"], v["c"]["rescalings"], f"{v['c']['physical_growing_forward']} / {v['c']['physical_growing_backward']}"] for n, v in sorted(h1.items())])}

The S99 table listed n = 3 twice (two inputs produce the same certificate); the rows are now keyed by n with all inputs listed.

## Compactification amount table v2 (D = 5..11, endpoint 4)

{table(["D", "completion", "branch", "q_source", "q_sel", "q_frame", "q_sat", "q_metric", "q_event^native", "q_event^cmp", "q_burst", "N_events", "q_eff"], [[r["D"], r["completion"], r["branch"], r["q_source"], r["q_sel"][:40], r["q_frame"][:30], r["q_sat"][:30], r["q_metric"], r["q_event_native"][:30], r["q_event_cmp"][:30], r["q_burst"], r["N_events"], r["q_eff"]] for r in amount])}
""")

# ---------------------------------------------------------------- cascade (Block C)
bu = ce("cascade-burst"); en = ce("cascade-endpoint")
w("docs/audit/CASCADE_S100.md", f"""# Compactification cascade S100 (CD1-CD4)

{HDR}

Hypotheses: product region + KK relation G_(k-1) = G_k / l (stated premises, AD-221, SOURCE_CONDITIONAL); f_i symbolic; event-queue convention absent unless declared.

- CD1 product region: `{st('fold-product-region')}` ({ce('fold-product-region')['identity']})
- CD1 capacity ratio: `{st('cascade-capacity-ratio')}`; f = 0 reproduction of S99 61/31: `{xop('cascade-capacity-ratio', '[4, 1, 2, 3, 5, 0, 1]')['status']}`; axis 3: `{xop('cascade-capacity-ratio', '[4, 1, 2, 3, 5, 3, 0]')['status']}`
- CD2 timing: `{st('cascade-timing-branch')}`
- compression-order lemma: `{ch('CascadeHistory.compression-order')['status']}`
- CD3 burst: `{st('cascade-burst')}`; with declared queue (input flag 1): `{xop('cascade-burst', '[7, 1, 2, 3, 5, 7, 11, 13, 4, 1]')['status'][:300]}`; tie: `{xop('cascade-burst', '[4, 1, 1, 2, 3, 3, 1]')['status'][:300]}`
- CD4 endpoint: `{st('cascade-endpoint')}`; (1,2,3,5) -> 4: `{xop('cascade-endpoint', '[4, 1, 2, 3, 5, 4]')['status']}`
- direct vs burst: `{st('cascade-direct-vs-burst')}`
- AD-205: S97 avalanche hash `{E['repairs']['AD205_avalanche_sha256']}` preserved.

Burst events (1,2,3,5,7,11,13) -> 4:

{table(["stage", "D", "fold length", "phi", "hypothesis", "q_metric", "reset hash", "capacity hash"], [[e["stage"], f"{e['from_D']} -> {e['to_D']}", e["fold_length"], e["phi"], e["hypothesis"], e["q_metric"], e["reset_hash"][:16], e["capacity_hash"][:16]] for e in bu["events"]])}

Endpoint: phi_terminal = {en['phi_terminal']}; stop condition `{en['stop_condition']}`; physical identification {en['physical_identification']}.
""")

# ---------------------------------------------------------------- P7 descent and A3 (Block E)
comps = ce("q-invariant-plane-variety")["components"]; de = ce("p7-descent"); a3 = ce("a3-selector-theorem")
w("docs/audit/P7_DESCENT_A3_S100.md", f"""# P7 local-carrier descent and A3 selector S100

{HDR}

Atlas P7-S99: 16 complexes, 17 components, 81 vertices, 13 shared fibres; exhaustive (no sampling).

- invariant-plane variety: `{st('q-invariant-plane-variety')}`
- Q extension: `{st('q-extension')}`
- fibre product: `{st('q-fibre-product')}`
- path independence: `{st('p7-path-independence')[:400]}`
- overlap recount: `{ch(LA + 'overlap-compare')['status']}`
- cocycle: `{ch(LA + 'cocycle')['status'][:300]}`
- descent: `{st('p7-descent')}`; without CX15: `{xop('p7-descent', '[15, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14]')['status']}`
- pairwise obstruction: `{ch(LA + 'obstruction-witness')['status']}`
- edge selectors: `{ch(LA + 'edge-selector-compatibility')['status']}`
- fermionic carrier descent: `{ch(LA + 'fermionic-carrier-descent')['status'][:300]}`

Witness: {json.dumps(de['witness'])}

{table(["component", "complex", "V", "E (nonsingular)", "cycles", "non-identity holonomies", "dim A", "types", "Inv_2 dim", "status"], [[c["component"], c.get("complex_id", "-"), c["vertices"], c["nonsingular_edges"], c["fundamental_cycles"], c["non_identity_holonomies"], c["dimA"], c["types"], c["inv2_dim"], c["status"]] for c in comps])}

## A3 selector theorem

`{st('a3-selector-theorem')}`

{table(["candidate", "equivariance", "existence", "uniqueness", "compatibility", "verdict"], [[c["candidate"], c["equivariance"], c["existence"], c["uniqueness"], c["compatibility"], c["verdict"]] for c in a3["candidates"]])}

Spectral constructor rerun: `{ch('FiniteDiracModuli(Q(i)).jgammad-constructor-input')['status']}`. No E_min -> P7 use without a bridge (none exists).
""")

# ---------------------------------------------------------------- E8 (Block F)
sc = ce("e8-kac-scan")
w("docs/audit/E8_KAC_SCAN_S100.md", f"""# E8 Kac-coordinate scan S100

{HDR}

`{st('e8-kac-scan')}`

- highest-root marks {sc['highest_root_marks']}; orders {sc['m_range']}; cap {sc['cap']} (cap hit {sc['cap_hit']}); raw {sc['raw']}, primitive {sc['primitive']}, g1 = 0: {sc['g1_empty']},
  distinct g0 types {sc['distinct_g0_types']}, inconsistent {sc['inconsistent']}, anomaly-free (full flags) {sc['anomaly_free']}; NATIVE-INDUCED {sc['native_induced']} (label {sc['label']}).
- cap test: `{xop('e8-kac-scan', '[2, 16, 100]')['status'][:200]}`
- D8 (m = 2): `{xop('e8-graded-constituents', '[0, 1, 0, 0, 0, 0, 0, 0, 0]')['status']}`
- A1+E7 (m = 2): `{xop('e8-graded-constituents', '[0, 0, 0, 0, 0, 0, 0, 0, 1]')['status']}`
- E7+u(1) (m = 3): `{xop('e8-graded-constituents', '[1, 0, 0, 0, 0, 0, 0, 0, 1]')['status']}`
- A4+A4 (m = 5): `{st('e8-graded-constituents')}`; anomaly `{st('e8-graded-anomaly')}`
- E8 -> SM: NOT_APPLICABLE (no NATIVE-INDUCED grading); multiplicities are not read as family numbers.
- independent check: the checker rebuilds the 240 roots from the Cartan matrix and recomputes raw / primitive / g1-empty counts per order and the four dimension pairs ({sum(1 for k, c in CI_ROWS.items() if k.startswith('E8.') and c['pass'])}/{sum(1 for k in CI_ROWS if k.startswith('E8.'))} pass).

{table(["m", "Kac coordinates", "primitive", "g1 empty", "self-conjugate (ss)", "anomaly-free"], [[r["m"], r["kac_coordinates"], r["primitive"], r["g1_empty"], r["ss_self_conjugate_g1"], r["anomaly_free_scan"]] for r in sc["per_order"]])}
""")

# ---------------------------------------------------------------- fermionic realisation and chiral sector (Block G)
frc = ce("p7-fermionic-realization"); ka = ce("fold-kk-action-criterion")
w("docs/audit/FERMIONIC_REALIZATION_S100.md", f"""# Fermionic realisation S100 (five-way record)

{HDR}

`{st('p7-fermionic-realization')}`

{table(["component", "status", "evidence"], [[c["component"], c["status"], c["evidence"]] for c in frc["components"]])}

- product lemma: {json.dumps(frc['product_lemma'])}
- Lorentz: `{st('p7-lorentz-compatibility')}`
- gauge representation certifies fermions: {frc['gauge_rep_certifies_fermions']}; dimension match certifies carrier: {frc['dimension_match_certifies_carrier']}; chirality claimed native: {frc['chirality_claimed_native']}.
- independent check: real Cl(3,1) generators rebuilt (s1 x I, s3 x I, e x e, e x s1), anticommutators 2 eta and volume element square -1 verified.
""")
w("docs/audit/CHIRAL_SECTOR_S100.md", f"""# Chiral sector S100 (KA1, spin lifts, burst index)

{HDR}

- KA1: `{st('fold-kk-action-criterion')}`

{table(["criterion", "status", "source"], [[c["criterion"], c["status"], c["source"]] for c in ka["criteria"]])}

- spin lifts: `{st('fold-fibre-spin-lift')}`; T^3 `{xop('fold-fibre-spin-lift', '[3]')['status']}`; T^6 `{xop('fold-fibre-spin-lift', '[6]')['status']}`; SpinAtlas extension T^2 `{ch('SpinAtlas(Q).fold-fibre-spin-lift')['status']}`
- burst index: `{st('fold-burst-index')}`; T^1 `{xop('fold-burst-index', '[1]')['status']}`
- equivariant Dirac on a candidate action: NOT_APPLICABLE (KA1 not met). Anomalies on derived pieces: NOT_APPLICABLE (no derived carrier); the A4+A4 anomaly flags are a SCAN diagnostic.
- S99 K1a / K1b reproduced through the S99 chunk (Maven) and the S99 evidence (unchanged).
""")

# ---------------------------------------------------------------- new algebra, gates, diagram, provenance, questions, ledger, mutation report, inventory
alg_rows = [[a["op"][:80], a["input"][:40] if isinstance(a.get("input"), str) else a.get("input"), (a["result"]["status"][:110] if isinstance(a.get("result"), dict) and "status" in a["result"] else json.dumps(a.get("result", a.get("value")))[:110])] for a in E["algebra"]]
w("docs/audit/NEW_ALGEBRA_S100.md", f"""# New algebras and extensions S100

{HDR}

- `algebra.concrete.CompactificationCascadeAlgebra extends ConcreteAlgebra<CascadeHistory>` (field `compactificationCascades`): carrier `mathematics.topology.CascadeHistory`
  (event words with per-event reset / capacity hashes); laws: associativity, identity, q_eff additivity, reuse rejection (Session100CriticalDerivationTest#cascadeHistoryLaws).
- `algebra.concrete.EquivariantLocalCarrierDescentAlgebra extends ConcreteAlgebra<LocalCarrierAtlas>` (field `localCarrierDescent`): carrier `mathematics.topology.LocalCarrierAtlas`
  (P7 atlas with per-datum provenance; unprovenanced data rejected); ops overlap-compare, invariant-plane-variety, q-extension, q-fibre-product, equivariant-transport,
  path-independence, cocycle, descent-existence, descent-uniqueness, obstruction-witness, edge-selector-compatibility, fermionic-carrier-descent.
- `ConstrainedEvolutionEventAlgebra` (S99) gains occupancy-tensor, selection-subspace, selection-codimension, selection-rule-compare, first-hit, trigger-reached,
  metric-projection-reset, reset-constraint-transport, product-region-decomposition, fibre-volume-area (I1 vertical slice).
- E33 completion: FiniteCategory (invariant-plane-variety, q-fibre-product; registered after `ccdrFinitePaths`, fixing the initialization order), RootSystem (kac-coordinates,
  grading-by-labels), MatrixLie (graded-constituents), SpinAtlas (fold-fibre-spin-lift), FiniteDiracModuli (jgammad-constructor-input), LocalBRSTComplex (anomaly-descent).
- Not created: `ConstrainedVariationalStabilityAlgebra` - NOT_CREATED[no native action] (no quoted action / kinetic structure; GR_BULK Hessians remain comparators).
- registrar `CCDRFinitePathSession100Operations`; algebras {E['algebras']}, operations {E['operations']}.

{table(["algebra op chain", "input", "status / value"], alg_rows)}
""")

w("docs/audit/SST100_GATES.md", f"""# SST-100 gates

{HDR}

{STRICT_L}

{table(["arrow", "op", "STRICT", "SPLIT_ALL", "FIXTURE", "status (STRICT)"], [[a["arrow"], a["op"], a["closed"], SST["SPLIT_ALL"]["arrows"][i]["closed"], SST["FIXTURE"]["arrows"][i]["closed"], a["status"][:160]] for i, a in enumerate(ARROWS)])}

Terminal: `{SST['STRICT']['terminal']}`. Common origin: `{SST['STRICT']['common_origin']}`. The gate consumes only same-run typed results (input hashes verified:
{', '.join(f"{k} {SST[k]['inputs_hash_ok']}" for k in SST)}); SOURCE_CONDITIONAL and comparator results cannot close a STRICT arrow; fixtures are confined to the FIXTURE record.
""")

w("docs/audit/DEPENDENCY_DIAGRAM_S100.md", """# Dependency diagram S100

```
fold-occupancy-tensor-v2 -> fold-selection-subspace -> {fold-source-frame-selection, fold-selection-codimension, fold-selection-rules, fold-hard-core-test}
fold-selection-subspace -> fold-metric-reset -> fold-compactification-amount-v2 ; fold-trigger-reached (I3: VECTOR_FIELD_ABSENT)
fold-product-region -> cascade-capacity-ratio -> cascade-timing-branch -> cascade-burst -> {cascade-endpoint, cascade-direct-vs-burst} ; cascade-history
p7-local-atlas -> q-invariant-plane-variety -> q-extension -> q-fibre-product -> q-descent-determined
p7-local-atlas -> p7-path-independence -> p7-descent -> a3-selector-theorem
e8-kac-scan -> e8-graded-constituents -> e8-graded-anomaly
fold-kk-action-criterion ; fold-fibre-spin-lift -> fold-burst-index ; p7-fermionic-realization <- p7-lorentz-compatibility
all of the above -> sst100-inputs -> sst100-arrow-certificate (STRICT) | sst100-split-all | sst100-fixture-gate -> sst100-gate
```

Full typed graph: `groupimp/src/main/resources/mathematics/session100-typed-graph.tsv` (94 nodes: 34 OP, 43 ALGEBRA_OP, 5 ORCH, 12 REJECT).
""")

w("docs/audit/PROVENANCE_S100.md", "# Provenance matrix S100\n\n" + HDR + "\n\n" + table(["op", "provenance", "status head", "result hash"], [[k, pv(k), V.head(st(k)), Pp[k]["result_hash"][:16]] for k in Pp]))

w("docs/audit/AUTHOR_QUESTIONS_S100.md", "# Author questions S100 (AD-224 onward)\n\nAnswered ADs (AD-212..218) are not reopened; AD-219..223 carry DEFAULT_PENDING_AUTHOR. Each question has a default.\n\n" + table(["AD", "question", "default"], V.QUESTIONS))

w("docs/audit/LEDGER_S100.md", f"# Ledger S100 (170 tasks)\n\n{HDR}\n\nClasses: {dict(sorted(CNT.items()))}\n\n" + table(["task", "class", "kind", "evidence", "dependency", "note"], [[r["task"], r["class"], r["kind"], r["ref"][:80], r["dependency"], r["note"]] for r in LEDGER]))
(EVD / "TASK8061_PLUS_TASK_LEDGER.json").write_text(json.dumps({"session": 100, "tasks": len(LEDGER), "classes": dict(sorted(CNT.items())), "rows": LEDGER}, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")

if VF:
    w("docs/audit/MUTATION_REPORT_S100.md", f"# Mutation report S100\n\nVerifier: {VFL}.\n\n" + table(["mutant", "block", "killed by (first checks)"], [[m["mutant"], m.get("block", "-"), ", ".join(m["killed_by"])] for m in VF["mutant_results"]]))

src_rows = []
for p in sorted((ROOT / "groupimp/src/main/java").rglob("*.java")):
    t = p.read_text(encoding="utf-8")
    if "Session 100" in t or "Session100" in p.name:
        src_rows.append([str(p.relative_to(ROOT / "groupimp/src/main/java")), len(t.splitlines())])
w("docs/audit/ARCHITECTURE_INVENTORY_S100.md", f"""# Architecture inventory S100

{HDR}

- algebras {E['algebras']}, operations {E['operations']} (catalog rows), typed-graph nodes {E['typed_graph_nodes']}.
- route: Algebra -> registered op -> MathTool (`AlgebraFlow`) -> typed result; orchestration via `DAOModuleFlow` (`typed100`, `typed100Chain`, `algebra100`, `sst100`, `sst100Gate`).
- registrar `CCDRFinitePathSession100Operations` (wired from `CCDRFinitePathAlgebra`); extension hooks `extendCategory`, `extendRootSystem`, `extendSpin`, `extendMatrixLie`,
  `extendDirac`, `extendBRST` called from `ConcreteMathematics` right after the extended algebra is constructed (FiniteCategory after `ccdrFinitePaths`).
- S97 precursor: `mathematics.topology.OccupancyTensorResult` (S97) is unchanged; S100 uses `S100Results.OccupancyTensorResult` / `S100OccupancyTensorResult` under the renamed
  operation `fold-occupancy-tensor-v2` because `fold-occupancy-tensor` already exists since S96.
- coverage: `mathematics-coverage/` shards + index authoritative (`python3 tools/coverage.py --check`); `mathematics-coverage.json` untracked.

## Source files touching Session 100

{table(["file", "lines"], src_rows)}
""")

# ---------------------------------------------------------------- predictions
def pred_outcome(pid):
    o = {"P1": ("CONFIRMED", "OT1.trace=S_total=V*"), "P2": ("CONFIRMED", "OT2.rayleigh_non_eigenframe"), "P3": ("CONFIRMED", "OT3.codim*"), "P4": ("CONFIRMED", "OT4.argmin_U=argmin_L*"),
         "P5": ("CONFIRMED", "SF1.witness_(1,1,1,3)_distinct"), "P6": ("CONFIRMED", "CD1.chi+_f0=61/31(S99 E31)"), "P7": ("CONFIRMED", "CD2.trichotomy"),
         "P8": ("CONFIRMED", "CD3.queue_absent_not_established, CD4.no_physical_identification"), "P9": ("CONFIRMED", "CD3.direct_vs_burst*"),
         "P10": ("CONFIRMED", "NR1.*"), "P11": ("CONFIRMED", "FH.root_bracket, FH.forward_not_reached_fixture, FH.I3_vector_field_absent"),
         "P12": ("PARTIALLY_CONFIRMED", "counts confirmed (P7.*); location refined: the obstruction sits on the glued component through 26 fibres (types (1,1)(4,1)), not on one fibre shared by all 16 complexes"),
         "P13": ("CONFIRMED", "A3.every_candidate_target_shaped"), "P14": ("CONFIRMED", "E8.raw_total_3285, E8.primitive_3080, E8.no_native_induced"),
         "P15": ("CONFIRMED", "KA1.*, FR.not_derived"), "P16": ("CONFIRMED", "SST.STRICT_0/10")}
    return o[pid]
pred_rows = [[p["id"], p["claim"], *pred_outcome(p["id"])] for p in PRED["predictions"]]

# ---------------------------------------------------------------- report and handoff
def sec(n, title, body): return f"## {n}. {title}\n\n{body}\n"
verd = table(["task", "status class", "provenance / label", "dependency", "evidence pointer"], [[r["task"], r["class"], r["status"][:110], r["dependency"], f"{r['kind']}: {r['ref'][:70]} - {r['note']}"] for r in LEDGER])
rel = REL or {}
chain = rel.get("chain", {})
chain_l = " -> ".join(f"{k} `{v[:8]}`" for k, v in chain.items()) if chain else "MERGE `681c6644` -> PREREG `17860a6a` -> FLOW `0488e1e3` -> RESULTS / VERIFY / FINAL (RELEASE_S100.json)"
rep_l = "not recorded"
if REP:
    rep_l = (f"bundle profile: checker {REP['bundle']['check_independent99']}, verifier {REP['bundle']['verify_session99']}, reproduce99 {REP['bundle']['reproduce99']}; public profile: checker "
             f"{REP['public']['check_independent99']}, verifier {REP['public']['verify_session99']} (failures {', '.join(REP['public']['verify_failures'])}); Maven on S99-FINAL: "
             + "; ".join(f"{c['chunk']} exit {c['exit']}" for c in REP["maven_on_S99_FINAL"]["chunks"]))
report = f"""# SESSION 100 REPORT (T8061-T8230)

{HDR}

Branch `session100` (from `ccdr-derivation-audit`); chain {chain_l}. Next pointer **T8231**, next AD **AD-224**.

{sec(1, "Preflight and S99", f'''- live head `{SNAP['live_head']}` (tree `{SNAP['live_tree']}`, parent `{SNAP['live_parents'][0]}`); groupimp tree `{SNAP['groupimp_tree_live']}` = S99-FINAL groupimp tree.
- session99.bundle sha256 `{BUN['sha256']}`: {BUN['git_bundle_verify']} ({BUN['refs']} refs); the prompt's abbreviation drops one digit of the suffix (prefix and manifest match).
- S100-MERGE `{MERGE['commit']}`: parents {', '.join(p[:8] for p in MERGE['parents'])}; tree equals S99-FINAL: {MERGE['tree_equals_S99_FINAL']} (live regressions restored).
- S99 reproduction: {rep_l}.
- S100 Maven (tree `{MV['groupimp_tree'] if MV else '-'}`): {maven_line()}.''')}
{sec(2, "AD / rulebook", f"AD ledger in `docs/audit/AUTHOR_DECISIONS_S100.json`: AD-212..218 answered, AD-219..223 DEFAULT_PENDING_AUTHOR (AD-220: SINGLE and PROJECTOR reported, neither adopted); adoption {AD.get('adoption', 'NOT YET')}. Rules 182-196 and locks C40-C60 in `docs/audit/RULEBOOK_S100.json`, each with a positive and a negative verifier check.")}
{sec(3, "Corrections", "See `docs/audit/CORRECTIONS_S100.md` (E29-E36, SF1; actual repair tasks and regressions next to the frozen preregistered pointers).")}
{sec(4, "Occupancy selection (Block B)", "See `docs/audit/FOLD_EVENT_THEOREM_S100.md`. OT1 trace / frame identities PROVEN (uniform piece moments, positive measure); OT2 q_sel vs q_frame distinct (source frame ABSENT); OT3 codimension q(q+1)/2 - 1 exact for n = 2..6, genericity not transferred; OT4 uniform box argmin U = argmin L; SF1 distinct (exact witness and grids).")}
{sec(5, "Cascade (Block C)", "See `docs/audit/CASCADE_S100.md`. CD1 capacity ratio 1 - phi exact on product regions (31/61; 61/31 at f = 0); CD2 trichotomy with f = phi UNDERDETERMINED; CD3 burst conditional (queue semantics absent), direct T^q only a carrier comparison; CD4 endpoint tension phi_5->4 = 1001/2556.")}
{sec(6, "Reset / first hit (Block D)", "NR1 metric-only reset: SINGLE q_metric = 1, PROJECTOR q_metric = q_sel; full reset NOT_COMPUTABLE (AD-214). E29 repaired (on-Sigma E1 BY_CONSTRUCTION; off-surface FIXTURE root bracketed). Native action search: SOURCE_INPUT_MISSING; variational algebra NOT_CREATED. RVM: no conditional flow.")}
{sec(7, "P7 descent / A3 (Block E)", "See `docs/audit/P7_DESCENT_A3_S100.md`. 17 components: 2 DETERMINED, 14 MODULI (10 x dim 6, 4 x dim 2), 1 OBSTRUCTED; 8/81 vertices determined; fibre product 6 empty / 1 unique / 6 moduli; global descent Q_DESCENT_OBSTRUCTED (glued component, 26 fibres); A3_NOT_SELECTED (5 candidates).")}
{sec(8, "E8 (Block F)", "See `docs/audit/E8_KAC_SCAN_S100.md`. Orders 2..16: 3285 raw / 3080 primitive, cap not hit, 56 g0 types, 0 NATIVE-INDUCED; E8 -> SM NOT_APPLICABLE.")}
{sec(9, "Fermionic / chiral (Block G)", "See `docs/audit/FERMIONIC_REALIZATION_S100.md` and `docs/audit/CHIRAL_SECTOR_S100.md`. KA1 CRITERION_PARTIAL (2/6); five-way record FERMIONIC_REALIZATION_NOT_DERIVED; spin lifts 2^q retained; burst index T^6 0, T^1 UNDEFINED.")}
{sec(10, "Integration / SST-100", f"{STRICT_L}. See `docs/audit/SST100_GATES.md`, `docs/audit/DEPENDENCY_DIAGRAM_S100.md`, `docs/audit/PROVENANCE_S100.md`.")}
{sec(11, "Architecture", "See `docs/audit/ARCHITECTURE_INVENTORY_S100.md` and `docs/audit/NEW_ALGEBRA_S100.md`.")}
{sec(12, "Predictions (preregistered P1-P16)", table(["id", "claim", "outcome", "evidence"], pred_rows))}
{sec(13, "Verification / release", f'''- Maven: {maven_line()}
- independent checker: {CIP}; verifier: {VFL}; CI: CI_NOT_RUN.
- release: RELEASE_S100.json (bundle, public delta, fixpoint, SHA-256 list). Push: NOT performed (no credentials); web upload per WEB_UPLOAD_FIXUP_S100.md.''')}
{sec(14, "All 170 task verdicts", f"Class counts: {dict(sorted(CNT.items()))}.\n\n" + verd)}
{sec(15, "Remaining author questions", table(["AD", "question", "default"], V.QUESTIONS))}
{sec(16, "Next pointer", "**T8231** (next AD: AD-224). AD-97 NOT YET; AD-85 pending.")}
"""
w("SESSION100_REPORT_T8061_PLUS.md", report)
first = rel.get("handoff_first_line") or "Session 100 release state: RELEASE_S100.json not yet written (pre-release tree); session100.bundle NOT YET VERIFIED; not pushed; CI_NOT_RUN."
w("SESSION100_HANDOFF.md", f"""{first}

- next task T8231, next AD AD-224; {STRICT_L}; AD-97 NOT YET; AD-85 pending.
- chain: {chain_l}.
- live head at start: {SNAP['live_head']} (refresh before S101; do not assume).
- verification: Maven {maven_line()}; checker {CIP}; verifier {VFL}.
- open: native action / vector field (AD-212), source frame data, event-queue convention, KK relation premise, P7 cover, E8 carrier induction, fermionic carrier (AD-224..AD-229 with defaults).
- reproduce: `bash tools/session100/reproduce100.sh` (add `--export` to regenerate evidence100.json through DAOModuleFlow).
""")
print(f"write_session100: 170 tasks {dict(sorted(CNT.items()))}; checker {CIP}; verifier {VFL}")
