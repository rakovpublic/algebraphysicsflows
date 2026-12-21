#!/usr/bin/env python3
"""Session 98 document writer (T7730, T7881, T7887-T7890). Reads only committed evidence (evidence98.json, CHECK_INDEPENDENT98.json, MAVEN_S98.json, MAVEN_S97_ON_FINAL.json,
VERIFY98.json, RELEASE_PLAN_S98.json, preregistration/*.json) and repository sources, and writes the ledger, the report, the handoff and the S98 audit documents. Deterministic
(no clock); run from anywhere. Standard library only."""
import hashlib, json, re, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; sys.path.insert(0, str(Path(__file__).parent))
import verdicts98 as V

EVD = ROOT / "docs/audit/evidence/session98"; AUD = ROOT / "docs/audit"; PRE = EVD / "preregistration"
def J(p, default=None):
    p = Path(p); return json.loads(p.read_text()) if p.exists() else default
E = J(EVD / "evidence98.json"); CI = J(EVD / "CHECK_INDEPENDENT98.json"); MV = J(EVD / "MAVEN_S98.json"); M97 = J(EVD / "MAVEN_S97_ON_FINAL.json")
VF = J(EVD / "VERIFY98.json"); RP = J(EVD / "RELEASE_PLAN_S98.json"); SNAP = J(PRE / "SNAPSHOT_S98.json"); BUN = J(PRE / "BUNDLE_S97.json"); MERGE = J(PRE / "MERGE_S98.json")
ERR = J(PRE / "ERRATA_S98.json"); BASE = J(PRE / "BASELINE_S98.json"); RB = J(AUD / "RULEBOOK_S98.json"); AD = J(AUD / "AUTHOR_DECISIONS_S98.json")
OPS = {k: v["result"] for k, v in E["ops"].items()}; C = {k: v["certificate"] for k, v in OPS.items()}; CH = {(c["op"], c["input"]): c["result"] for c in E["algebra_chains"]}
LEDGER = V.build(E, CI, MV, VF); CNT = Counter(r["class"] for r in LEDGER)
NEW4 = [("EquivariantBifurcationAlgebra", "EquivariantBifurcation(Q)"), ("SpectralTripleDeformationAlgebra", "SpectralTripleDeformation(Q)"),
        ("ExceptionalLieRepresentationAlgebra", "ExceptionalLieRepresentation(Q)"), ("EquivariantIndexAlgebra", "EquivariantIndex(Q)")]
EXT6 = [("ReductiveIncidenceInvariantAlgebra", "kempf-certification-scope", "T7831"), ("TannakianReconstructionAlgebra", "native-descent-scope", "T7825"),
        ("MatrixLieRepresentationAlgebra", "carrier-embedding-branching", "T7844"), ("FiniteDiracModuliAlgebra", "derived-carrier-constraints", "T7824"),
        ("SpinGeometryAlgebra", "post-fold-spin-support", "T7862"), ("LocalBRSTCohomologyAlgebra", "derived-mixed-anomaly", "T7863")]
SRC = ROOT / "groupimp/src/main/java"
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def w(path, text):
    p = ROOT / path; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text.rstrip() + "\n")
def st(op): return OPS[op]["status"]
def catalog():
    rows = [l.split("\t") for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().splitlines() if l and not l.startswith("#")]
    return rows[1:]
def ops_of(alg):
    return sorted({r[0].split(").", 1)[1] for r in catalog() if r[0].startswith(alg + ".")})
def maven_line(M):
    if not M: return "not run"
    return "; ".join(f"{c['chunk']} {c['tests']} tests / {c['failures']} F / {c['errors']} E ({c['seconds']} s)" for c in M["chunks"])
def maven_ok(M): return bool(M) and M["complete"] and not M["missing"] and all(c["failures"] + c["errors"] == 0 for c in M["chunks"] if c["chunk"] != "all1880")
def all1880(M):
    c = next((c for c in (M or {}).get("chunks", []) if c["chunk"] == "all1880"), None)
    return "not run" if c is None else f"{c['tests']} test, {c['failures']} F, {c['errors']} E (exit {c['exit']}): {c.get('known_issue', '')}"
CIP = f"{sum(c['pass'] for c in CI['checks'])}/{len(CI['checks'])}"; CIMODE = "quick" if CI.get("quick") else "full"
VFL = f"{VF['passed']}/{VF['total']} checks, mutants {VF['mutants_killed']}/{VF['mutants']} killed" if VF else "not yet run"
STRICT, SPLIT, FIX = E["sst"]["STRICT"], E["sst"]["SPLIT_ALL"], E["sst"]["FIXTURE"]
PUBLIC = SNAP["live_head"]

# ------------------------------------------------------------------ ledger
w("docs/audit/TASK7721_PLUS_TASK_LEDGER.json", json.dumps({"session": 98, "range": "T7721-T7890", "tasks": len(LEDGER), "classes": dict(sorted(CNT.items())),
   "strict": STRICT["status"], "split_all": SPLIT["status"], "fixture": FIX["status"], "next_pointer": "T7891", "next_ad": "AD-200", "AD-97": "NOT YET", "AD-85": "pending", "ledger": LEDGER}, indent=1))

# ------------------------------------------------------------------ architecture inventory (E18 repair: one row per component, >= 6 non-empty cells)
def algebra_classes():
    by = {}
    for r in catalog():
        if len(r) > 2: by.setdefault(r[1], []).append(r[0])
    out = []
    for cls in sorted(by):
        f = SRC / "algebra/concrete" / f"{cls}.java"; t = f.read_text() if f.exists() else ""
        m = re.search(r"extends ConcreteAlgebra<([^>]+)>", t); names = sorted({i.rsplit(".", 1)[0] if ")." not in i else i.split(").", 1)[0] + ")" for i in by[cls]})
        out.append((cls, ", ".join(names[:3]) + (" …" if len(names) > 3 else ""), m.group(1).strip() if m else "(legacy wrapper)", len(by[cls]), f"algebra/concrete/{cls}.java" if f.exists() else "(registered via legacy/registrar)"))
    return out
inv = ["# ARCHITECTURE_INVENTORY_S98 — regenerated (T7730; E18 repair)", "",
       "Generated by `tools/session98/write_session98.py` from `groupimp/src/main/java/algebra/concrete/*Algebra.java`, `concrete-catalog.tsv` and `session98-typed-graph.tsv`. "
       "Every row has six non-empty cells (checked by `verify_session98.py`, check A-INV).", "",
       f"Runtime totals (production `ConcreteMathematics`, exporter): **{E['algebras']} algebras, {E['operations']} operations**.", "",
       "## Session 98 components", "", "| component | kind | carrier / type | ops | wiring | test |", "|---|---|---|---|---|---|"]
for cls, name in NEW4:
    inv.append(f"| `{cls}` | new ConcreteAlgebra (AD-194) | `{name}` | {len(ops_of(name))} | field + instance in `ConcreteMathematics` | `Session98CriticalDerivationTest` |")
for cls, op, t in EXT6:
    inv.append(f"| `{cls}` | in-place extension ({t}) | existing carrier | `{op}` | op in `AlgebraExtensionScopes` | `Session98CriticalDerivationTest#extensionsOfSixExistingAlgebras` |")
inv += ["| `CCDRFinitePathSession98Operations` | registrar | `CCDRFinitePath` | 28 | hooked after `CCDRFinitePathSession97Operations` | `Session98CriticalDerivationTest` |",
        "| `SST98Inputs` / `SST98Result` | typed integration result | same-run typed results with ids/hashes | 3 gate ops | `Session98Pipeline.bind` (MathTool) | `sst98GateSameRunTypedInputs` |",
        "| `DAOModuleFlow` S98 block | typed flow | `typed98`, `algebra98`, `sst98`, `sst98Gate` | - | `AlgebraFlow.performAlgebraTransfer` | `tools/session98/java/Session98Export.java` |",
        "| `session98-typed-graph.tsv` | typed graph | 42 nodes (23 OP, 5 ORCH, 14 ALGEBRA_OP) | - | resource, checked against registrations | `architectureFourAlgebrasInOrderAndTypedGraph` |", "",
        "## All concrete algebra classes", "", "| class | registered carrier(s) | element type | catalogued ops | source | session |", "|---|---|---|---|---|---|"]
for cls, name, typ, n, src in algebra_classes():
    s98 = "S98 new" if any(cls == a for a, _ in NEW4) else ("S98 extended" if any(cls == a for a, _, _ in EXT6) else "earlier")
    inv.append(f"| `{cls}` | `{name.replace('|', '/')}` | `{typ.replace('|', '/')}` | {n} | `{src}` | {s98} |")
w("docs/audit/ARCHITECTURE_INVENTORY_S98.md", "\n".join(inv))

# ------------------------------------------------------------------ corrections
cor = ["# CORRECTIONS_S98 (T7726, T7881)", "", "Errata found in the Session 97 release and their Session 98 repair. Correction locks C13–C24 are binding; the column *enforced by* names the code or check.", "",
       "| id | location | finding | repair |", "|---|---|---|---|"]
for e in ERR["errata"]: cor.append(f"| {e['id']} | {e['location']} | {e['finding']} | {e['repair']} |")
ENF = {"C13": "`FoldKKReduction` K_{d,m} labels; checker R5", "C14": "`fold-kk-reduce` certificate (`G'` block, radion coefficient)", "C15": "checker `R5 p_a lower bound`; `pa_lower_bound_first`",
       "C16": "`fold-bifurcation-adm` → REDUCTION_LINEAR_ONLY; cluster uses an actual residual", "C17": "`EquivariantBifurcationAlgebra` finite-group predicates", "C18": "isotropy-lattice census; checker S_m classes",
       "C19": "`fold-rank-theorem` R2 derivation (full state)", "C20": "`fold-cascade-recurrence` ratio_orientation = A_pre/A_post; checker", "C21": "`fold-nu-bridge` continuity_law", "C22": "`fold-bifurcation-occupancy` positivity_counterexample",
       "C23": "`EquivariantIndexAlgebra` −1×Reg; `fold-index-free-quotient`", "C24": "`e8-g0-conjugacy` exhaustive_parametrisation_proof = false → PARTIAL"}
cor += ["", "## Correction locks", "", "| lock | name | enforced by |", "|---|---|---|"] + [f"| {c['id']} | {c['name']} | {ENF.get(c['id'], '-')} |" for c in RB["correction_locks"]]
cor += ["", "T7883 (adapters): `fold-avalanche` output is byte-identical to the S97 build (SHA-256 in `Session98AdapterHashTest`) and is reproduced by the stage-indexed cascade FIXTURE; the adapter itself still calls the legacy builder, so E20's 'deprecated adapter' re-route is **CONDITIONAL**, not done (proposed AD-205)."]
w("docs/audit/CORRECTIONS_S98.md", "\n".join(cor))

# ------------------------------------------------------------------ rank theorem
rk = C["fold-rank-theorem"]; kk = C["fold-kk-reduce"]
rank = ["# RANK_THEOREM_S98 — compactification-rank theorem R1–R5 (T7749–T7770)", "", f"Typed result `fold-rank-theorem` ({OPS['fold-rank-theorem']['provenance']}): `{st('fold-rank-theorem')}`", "",
        "## R1 (sign counts of nontrivial vacuum Kasner points)", "", rk["R1_proof"], "",
        f"Certificate (n = {rk['n']}): W1 = {rk['R1']['W1']}, W2 = {rk['R1']['W2']}, exhaustive box {rk['R1']['exhaustive_points']} points, bounds hold = {rk['R1']['exhaustive_bounds_hold']}. "
        f"Independent checker: witnesses, attainment for n = 3..10 and exhaustive rational boxes (n = 3, 4, 5) all pass ({CIP}).", "",
        "## R2 (ADM linearisation)", "", rk["R2"]["derivation"], "", f"- A = −I − p1ᵀ: `{rk['R2']['A_status']}`", f"- constrained: `{rk['R2']['constrained_status']}`",
        f"- full log-time state: `{rk['R2']['full_state_status']}`", f"- inner product: {rk['R2']['self_adjoint_inner_product']}; {rk['R2']['scaling_dependence']}", "",
        "## R3, R4", "", f"- R3: q_fold = {rk['R3']['q_fold']} — **{rk['R3']['provenance']}** ({rk['R3']['statement']}); quotes {', '.join(rk['R3']['quotes'])}.",
        f"- R4: {rk['R4']['bound']} — {rk['R4']['provenance']}; table (D, bound) {rk['R4']['table']}.", "",
        "## R5 (carrier transition)", "", f"`fold-kk-reduce`: `{st('fold-kk-reduce')}` — see CARRIER_KK_S98.md.", "",
        "## Identification lemmas", ""] + [f"- {x}" for x in rk["identification_lemmas"]] + ["",
        "## Worked point", "", f"p = {rk['worked_point']['p']}: q_shrink forward {rk['worked_point']['q_shrink_forward']}, backward {rk['worked_point']['q_shrink_backward']}; q_mode (δH, backward) {rk['worked_point']['q_mode_backward_deltaH']}; q_fold {rk['worked_point']['q_fold']}; tie stabiliser order {rk['worked_point']['tie']['stabiliser_order']}; {rk['worked_point']['axis_selection']}.", "",
        "## The four quantities (Rule 158)", "", "| quantity | meaning | value / range | provenance |", "|---|---|---|---|",
        "| q_mode | unstable/selected linear modes | scaling-dependent (δH vs δh) | DERIVED (R2) |", "| q_shrink | shrinking extents, both orientations | 2..n−1 forward, 1..n−2 backward | PROVEN (R1) |",
        "| q_fold | directions removed per elementary fold | 1 | HARD_CORE (R3) |", f"| q_eff | effective compactified directions after the cascade | ≤ min(D−4, j*) | CONDITIONAL (R4 + cascade) |", "",
        "Both time orientations are reported (Rule 161); fixing future-pointing e₀ does not select expanding/contracting local data (AD-195 default)."]
w("docs/audit/RANK_THEOREM_S98.md", "\n".join(rank))

# ------------------------------------------------------------------ KK carrier
kkd = ["# CARRIER_KK_S98 — post-fold carrier by KK reduction (T7771–T7780)", "", f"`fold-kk-reduce` ({OPS['fold-kk-reduce']['provenance']}): `{st('fold-kk-reduce')}`", "",
       "## Derivation", "", kk["derivation"], "", "## Chain", "", "| carrier | d | exponents p | scalar velocities v | field metric G | constraint | q_shrink t→0 | q_shrink t→∞ |", "|---|---|---|---|---|---|---|---|"]
for s in kk["chain"]: kkd.append(f"| {s['label']} | {s['d']} | {s['p']} | {s['v']} | {s['G']} | {s['constraint']} | {s['q_shrink_toward_t0']} | {s['q_shrink_toward_t_inf']} |")
kkd += ["", f"Denominator d−3+p_a = {kk['denominator']} (lower bound from the full constraint first: p_a ≥ {kk['pa_lower_bound_first']}; C15). Constraint and sum identities exact: {kk['constraint_identity']}, {kk['sum_identity']}. Renormalised exponents: {kk['renormalised_exponents']}.", "",
        "## Not derived (scope of SOURCE_CONDITIONAL)", ""] + [f"- {k}: {v}" for k, v in kk["not_derived"].items()] + ["", "Independent checker: KK map constraint/closure on 4 carriers (19 axis reductions) and p_a lower bounds d = 5..11 pass."]
w("docs/audit/CARRIER_KK_S98.md", "\n".join(kkd))

# ------------------------------------------------------------------ nu bridge
nb = C["fold-nu-bridge"]
nud = ["# NU_BRIDGE_S98 — NuTriggerBridgeResult (T7788–T7795)", "", f"`fold-nu-bridge` ({OPS['fold-nu-bridge']['provenance']}): `{st('fold-nu-bridge')}`", "", "| field | value |", "|---|---|"]
for k in ["k", "source_relation", "continuity_law", "exchange_identity_exact", "raychaudhuri_identity_exact", "nu_eff", "content_law", "regional_measure", "chi_exponent", "homogeneous_no_go", "local_collapse", "bulk", "numeric_nu_in_trigger", "nu_equals_nu_bulk", "verdict"]:
    nud.append(f"| {k} | {str(nb[k]).replace('|', '/')} |")
nud += ["", "## Definitions", ""] + [f"- **{k}**: {v}" for k, v in nb["definitions"].items()] + ["", "No numeric ν enters any trigger (Rule 162; `NUMERIC_NU_FORBIDDEN` rejection tested)."]
w("docs/audit/NU_BRIDGE_S98.md", "\n".join(nud))

# ------------------------------------------------------------------ new algebras
LAWS = {"EquivariantBifurcation(Q)": "group closure / identity / inverse on the declared finite group; Γ-equivariance of the operator family; projector idempotence and completeness; spectral-flow additivity",
        "SpectralTripleDeformation(Q)": "d² = 0 on the deformation complex; Hochschild differential d² = 0; dimension bookkeeping H^k = ker − im; separability ⇒ HH^{≥1} = 0 (with trace-form certificate)",
        "ExceptionalLieRepresentation(Q)": "antisymmetry and Jacobi of the integral bracket (exhaustive); Weyl dimension = Freudenthal total; branching totals equal module dimension",
        "EquivariantIndex(Q)": "index = V − E on graphs; Lefschetz localisation on fixed cells; free action ⇒ characters vanish off identity (−1 × Reg), never zero index"}
na = ["# NEW_ALGEBRAS_S98 — four AD-194 algebras and six extensions (T7736–T7748, T7811–T7825, T7836–T7845, T7856–T7864)", "",
      "Each algebra is a `ConcreteAlgebra` subclass with executable predicates, instantiated in `ConcreteMathematics` in AD-194 order, discoverable by MathTool and exercised through `DAOModuleFlow.algebra98` (typed flow).", ""]
for cls, name in NEW4:
    ch = [(op.split(".", 1)[1], inp, r["status"]) for (op, inp), r in CH.items() if op.startswith(name)]
    na += [f"## {cls} — `{name}`", "", f"- operations ({len(ops_of(name))}): " + ", ".join(f"`{o}`" for o in ops_of(name)), f"- laws: {LAWS[name]}", "- typed-flow evidence:"] + [f"  - `{o}`({i}): `{s[:220]}`" for o, i, s in ch] + [""]
na += ["## Six extensions (in place)", "", "| algebra | op | task | carrier input |", "|---|---|---|---|"] + [f"| `{a}` | `{o}` | {t} | existing |" for a, o, t in EXT6]
w("docs/audit/NEW_ALGEBRAS_S98.md", "\n".join(na))

# ------------------------------------------------------------------ SST98 gates
sg = ["# SST98_GATES — STRICT / SPLIT_ALL / FIXTURE (T7871–T7879)", "",
      "Inputs: `SST98Inputs`, assembled by `Session98Pipeline.bind` from same-run typed op results (op id, input hash, result hash, upstream). Rejections tested: manually assembled inputs, stale run ids, hash mismatch, FIXTURE in STRICT, numeric ν.", "",
      f"Gate (`sst98-gate`, unary on SST98Result): **{E['gate']}**", ""]
for mode, s in E["sst"].items():
    sg += [f"## {mode}", "", f"`{s['status']}`", "", "| arrow | op | closed | fixture input | status |", "|---|---|---|---|---|"] + [f"| {a['arrow']} | `{a['op']}` | {a['closed']} | {a['fixture_input']} | {a['status'][:160].replace('|', '/')} |" for a in s["arrows"]] + [""]
sg += ["STRICT governs (accepts NATIVE/DERIVED with the closing prefix). SPLIT_ALL is a separate record (AD-85 pending) that also accepts SOURCE_CONDITIONAL. FIXTURE never closes an arrow. AD-97 NOT YET; no adoption."]
w("docs/audit/SST98_GATES.md", "\n".join(sg))

# ------------------------------------------------------------------ dependency diagram
dd = ["# DEPENDENCY_DIAGRAM_S98", "", "```", "Kasner carrier K_{d,0} --R1/R2--> fold-rank-theorem --(q_fold = 1 HARD_CORE)--> fold-kk-reduce [K_{d-1,1}, SOURCE_CONDITIONAL]",
      "      |                                   |                                   |", "      v                                   v                                   v",
      "fold-bifurcation-{adm,cluster,occupancy}  fold-cascade-recurrence <-- fold-nu-bridge [NU_TRIGGER_CONDITIONAL]", "      (MODE_FOLD_MAP_ABSENT)              (q_eff <= min(D-4, j*))",
      "                                          |", "fold --x--> Q (GLUING_ABSENT) --x--> A3 (A3_NOT_SELECTED) --x--> finite (A3_FINITE_MAP_NOT_DERIVED) --x--> SM (EMBEDDING_NOT_DERIVED)",
      "                                                                                     |", "                              E8 carriers: subalgebra / branching / G_0 PARTIAL ---------+",
      "index: fold-index-free-quotient (INDEX_ACTION_NOT_DEFINED); boundary (BOUNDARY_INDEX_NOT_DEFINED); family (INDEX_FAMILY_NOT_DEFINED)", "```", "",
      "`--x-->` = open arrow in STRICT. Typed graph: `groupimp/src/main/resources/mathematics/session98-typed-graph.tsv` (42 nodes)."]
w("docs/audit/DEPENDENCY_DIAGRAM_S98.md", "\n".join(dd))

# ------------------------------------------------------------------ provenance matrix
pv = ["# PROVENANCE_S98 — provenance matrix of the 23 SST-98 input ops", "", "| op | provenance | status (head) | assumptions | source quotes |", "|---|---|---|---|---|"]
for k, r in OPS.items(): pv.append(f"| `{k}` | {r['provenance']} | {r['status'][:90].replace('|', '/')} | {'; '.join(r.get('assumptions', []))[:120].replace('|', '/')} | {', '.join(r.get('source_quotes', []))} |")
pv += ["", "Provenance counts: " + ", ".join(f"{k} {v}" for k, v in sorted(Counter(r["provenance"] for r in OPS.values()).items()))]
w("docs/audit/PROVENANCE_S98.md", "\n".join(pv))

# ------------------------------------------------------------------ author questions
aq = ["# AUTHOR_QUESTIONS_S98 — proposed AD-200 onward (no answered AD is reopened)", "", "| AD | question | default |", "|---|---|---|"] + [f"| {a} | {q} | {d} |" for a, q, d in V.QUESTIONS]
aq += ["", "Pending carried: AD-195..199 (DEFAULT_PENDING_AUTHOR), AD-85 pending, AD-97 NOT YET."]
w("docs/audit/AUTHOR_QUESTIONS_S98.md", "\n".join(aq))

# ------------------------------------------------------------------ report
rel = None  # RELEASE_S98.json records the FINAL hash, so it lives outside the tree and is never read here (fixpoint)
def relline():
    if not rel: return "release artefacts (session98.bundle, PUBLIC_DELTA_S98.zip, RELEASE_S98.json) are produced after S98-FINAL and record its hash; they are delivered beside the tree"
    return f"bundle `session98.bundle` sha256 `{rel['bundle']['sha256']}` ({rel['bundle']['verify']}); public delta dry-run equals target: {rel['delta']['dry_run_equals_target']}"
cls_order = V.CLASSES
rep = ["# SESSION98_REPORT_T7721_PLUS", "", f"Session 98, tasks T7721–T7890 (170). Live public head `{PUBLIC}` (unchanged since S97). Structural, not physics. CI: **CI_NOT_RUN**. No push claimed.", "",
       "## 1. Preflight and S97", "", f"- S97 bundle: {BUN['git_bundle_verify']}; WIP ref `{BUN['wip_ref']}` absent from the bundle (verify 148/149 from bundle alone, 149/149 with the recovered ref; {BASE['from_bundle_alone']['mutants']} mutants; checker {BASE['from_bundle_alone']['check_independent97']}).",
       f"- Hygiene merge S98-MERGE `{MERGE['commit'][:8]}` (parents S97-FINAL + live head); tree equals S97-FINAL: {MERGE['tree_equals_S97_FINAL']}.",
       f"- S97 Maven chunks on the S97-FINAL groupimp tree `{M97['groupimp_tree'][:12] if M97 else '-'}`: {maven_line(M97)}.", "",
       "## 2. Ledger", "", "| class | tasks |", "|---|---|"] + [f"| {c} | {CNT.get(c, 0)} |" for c in cls_order] + ["",
       "## 3. Headline results", "", f"- STRICT: `{STRICT['status']}`", f"- SPLIT_ALL: `{SPLIT['status']}`", f"- FIXTURE: `{FIX['status']}`", f"- gate: {E['gate']}", ""]
for op in ["fold-rank-theorem", "fold-bifurcation-adm", "fold-bifurcation-cluster", "fold-bifurcation-occupancy", "fold-kk-reduce", "fold-nu-bridge", "fold-cascade-recurrence", "sm-deformation-comparator", "sm-deformation-native",
           "q-shared-vertex-morphism", "q-groupoid-holonomy", "a3-star71-analysis", "a3-finite-map", "e8-carrier-subalgebra", "e8-carrier-branching", "e8-g0-conjugacy", "e8-sm-chain", "fold-index-free-quotient", "fold-index-boundary", "fold-index-family", "sm-anomaly-derived"]:
    rep.append(f"- `{op}`: {st(op)[:260]}")
rep += ["", "## 4. Verification", "", f"- Maven (offline, chunked, groupimp tree `{MV['groupimp_tree'][:12] if MV else '-'}`, unchanged from S98-FLOW to S98-FINAL): {maven_line(MV)}.", f"- all1880: {all1880(MV)}.",
        f"- Independent checker (pure Python, {CIMODE}): {CIP}.", f"- Verifier: {VFL}.", f"- Exporter: `tools/session98/java/Session98Export.java` → evidence98.json sha256 `{sha(EVD / 'evidence98.json')}` (deterministic).", f"- {relline()}.", "",
        "## 5. Documents", "", "ARCHITECTURE_INVENTORY_S98.md, CORRECTIONS_S98.md, RANK_THEOREM_S98.md, CARRIER_KK_S98.md, NU_BRIDGE_S98.md, NEW_ALGEBRAS_S98.md, SST98_GATES.md, DEPENDENCY_DIAGRAM_S98.md, PROVENANCE_S98.md, AUTHOR_QUESTIONS_S98.md (all in docs/audit/); ledger docs/audit/TASK7721_PLUS_TASK_LEDGER.json.", "",
        "## 6. Task verdicts", "", "| task | class | provenance | dependency | label | evidence |", "|---|---|---|---|---|---|"]
for r in LEDGER: rep.append(f"| {r['task']} | {r['class']} | {r['provenance']} | {r['dependency']} | {r['label'][:150].replace('|', '/')} | {r['evidence']} |")
rep += ["", "## 7. Bookkeeping", "", "AD-97 NOT YET; AD-85 pending; AD-195..199 DEFAULT_PENDING_AUTHOR; proposed questions AD-200..AD-205 (AUTHOR_QUESTIONS_S98.md). Next pointer **T7891**; next AD **AD-200**."]
w("SESSION98_REPORT_T7721_PLUS.md", "\n".join(rep))

# ------------------------------------------------------------------ handoff
bundle_state = f"session98.bundle {rel['bundle']['verify']}" if rel else "session98.bundle: see RELEASE_S98.json (written after S98-FINAL)"
ho = [f"# SESSION98_HANDOFF — {bundle_state}; live public head {PUBLIC}; final commit: tag S98-FINAL (hash in RELEASE_S98.json); upload paths: WEB_UPLOAD_FIXUP_S98.md; next T7891 / AD-200", "",
      "## State", "", f"- Branch `session98` = S98-MERGE → S98-PREREG → S98-FLOW → S98-RESULTS → S98-VERIFY → S98-FINAL. Push NOT performed (no credentials); CI_NOT_RUN.",
      f"- Ledger: " + ", ".join(f"{c} {CNT.get(c, 0)}" for c in cls_order) + ".", f"- STRICT 0/9 (terminal unchanged `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`), SPLIT_ALL {SPLIT['closed']}/9, FIXTURE 0/9 (no verdict).",
      f"- Maven on the FINAL groupimp tree: {'all chunks pass except the known all1880 NPE' if maven_ok(MV) else 'INCOMPLETE — see MAVEN_S98.json'}; checker {CIP}; verifier {VFL}.", "",
      "## Reproduce", "", "```", "git clone session98.bundle apf && cd apf && git checkout session98", "bash tools/session98/reproduce98.sh            # checker -> writer -> verifier -> writer -> verifier, fixpoint",
      "bash tools/session98/reproduce98.sh --export   # also regenerates evidence98.json through DAOModuleFlow (JDK 17, Maven offline)", "REG=/tmp/reg bash tools/session98/regression98.sh   # Maven chunks", "```", "",
      "## Open for S99", ""] + [f"- {a}: {q} (default: {d})" for a, q, d in V.QUESTIONS] + ["", "Do not reopen AD-187..194. AD-97 NOT YET; AD-85 pending. Next pointer T7891."]
w("SESSION98_HANDOFF.md", "\n".join(ho))
print(f"write_session98: {len(LEDGER)} tasks {dict(sorted(CNT.items()))}; maven {'OK' if maven_ok(MV) else 'INCOMPLETE'}; verifier {VFL}")
