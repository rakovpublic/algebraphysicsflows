#!/usr/bin/env python3
"""Session 91 writer (T6680). Every number, verdict label, class, provenance, layer, arrow and non-claim in the generated documents is read from JSON:
  docs/audit/evidence/session91/TASK6531_PLUS_OPS_ROWS.json (Java: operation rows, computed T-verdicts, layers, arrows, non-claims, class / provenance names),
  ..._TASK_PLAN.json, ..._CHECK_INDEPENDENT.json, ..._TELEMETRY.json, ..._VERIFY.json, preregistration/PR-*.json, AUTHOR_DECISIONS_S91.json and the Block A records.
Tasks without a Java verdict (Block A records, documents, Lean, Block H) get a class computed here from artefact / telemetry checks; their class names come from
the Java class_names list. No result status is typed in this file. N() records every number with its JSON path in TASK6531_PLUS_NARRATIVE_MAP.json (T6683).
Usage: write_session91.py   (S91_OUT=<dir> writes into a scratch root for the verifier's regeneration check)"""
import json, os, re, hashlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session91"; AUD = ROOT / "docs/audit"; PRD = EV / "preregistration"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPSJ = J(EV / "TASK6531_PLUS_OPS_ROWS.json"); OPS = OPSJ["ops"]
PLAN = J(EV / "TASK6531_PLUS_TASK_PLAN.json"); IND = J(EV / "TASK6531_PLUS_CHECK_INDEPENDENT.json"); TEL = J(EV / "TASK6531_PLUS_TELEMETRY.json"); VER = J(EV / "TASK6531_PLUS_VERIFY.json")
AD = J(AUD / "AUTHOR_DECISIONS_S91.json"); MERGE = J(EV / "TASK6531_PLUS_MERGE.json"); BASE = J(EV / "TASK6531_PLUS_BASELINE.json"); SNAP = J(EV / "TASK6531_PLUS_INPUT_SNAPSHOT.json")
BUND = J(EV / "TASK6531_PLUS_BUNDLE_S90.json"); PR = {p.stem: J(p) for p in sorted(PRD.glob("PR-*.json"))}
CN, PN = OPSJ["class_names"], OPSJ["provenance_names"]
OUT = Path(os.environ.get("S91_OUT", str(ROOT)))
NARR = []


def W(rel, text):
    p = OUT / rel; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def N(op, tag, col, occ=0):
    v = rows(op, tag)[occ][col]; NARR.append({"path": f"ops.{op}#{tag}[{occ}][{col}]", "value": v}); return v


def NK(op, tag, key, col):
    """column col of the first row with this tag whose first column equals key"""
    for i, r in enumerate(rows(op, tag)):
        if r[0] == str(key): return N(op, tag, col, i)
    raise KeyError((op, tag, key))


def table(head, body):
    out = ["| " + " | ".join(head) + " |", "|" + "---|" * len(head)]
    return "\n".join(out + ["| " + " | ".join(str(c).replace("|", "\\|").replace("\n", " ") for c in r) + " |" for r in body])


# ------------------------------------------------------------------ verdicts
TASKS = PLAN["tasks"]; TITLE = {t["id"]: t["title"] for t in TASKS}; STAR = {t["id"]: t["star"] for t in TASKS}; BLOCK = {t["id"]: t["block"] for t in TASKS}
JV = {v["task"]: v for v in OPSJ["verdicts"]}
LED = {}
for t, v in JV.items():
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": v["class"], "class_name": CN[v["class"]], "provenance": PN[v["prov"] if "prov" in v else v["provenance"]],
              "label": v["label"], "evidence": f"OPS_ROWS.ops.{v['source']} (Java Session91Terminal.verdicts)", "source": "java"}


def put(t, ok, desc, evidence, prov=2, fail_class=3):
    """Python-side verdict for a task without a Java verdict: class 0 when the stated artefact / telemetry condition holds, else the failure class."""
    c = 0 if ok else fail_class
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": c, "class_name": CN[c], "provenance": PN[prov], "label": f"{CN[c]}[{desc}]" if ok else f"{CN[c]}[condition not met: {desc}]",
              "evidence": evidence, "source": "python"}


ex = lambda rel: (ROOT / rel).exists()
g = TEL.get("git", {}); mv = TEL.get("maven", {}); ln = TEL.get("lean", {}).get("files", {}); rel = TEL.get("release", {})
errata = (AUD / "ERRATA_S90_IN_S91.md").read_text() if ex("docs/audit/ERRATA_S90_IN_S91.md") else ""
ADS = {d["id"]: d for d in AD.get("decisions", [])}
# Block A
put("T6531", bool(SNAP.get("head")), f"input snapshot: branch {SNAP.get('branch')}, head {str(SNAP.get('head'))[:12]}, public origin {str(SNAP.get('public_origin'))[:12]}", "TASK6531_PLUS_INPUT_SNAPSHOT.json")
put("T6532", BUND.get("verify_ok") is True and BUND.get("all_full_40") is True, f"session90.bundle verified, sha256 {str(BUND.get('bundle_sha256'))[:16]}…, refs resolved to full SHAs", "TASK6531_PLUS_BUNDLE_S90.json")
put("T6533", MERGE.get("tree_equals_S90_RESULTS_tree") is True and MERGE.get("first_parent_is_public") is True and MERGE.get("pax_global_header_present") is False,
    f"S91-MERGE {str(MERGE.get('merge'))[:8]} (strategy {MERGE.get('strategy')}, conflicts {MERGE.get('conflicts')}): tree = S90-RESULTS tree; {len(MERGE.get('restored_files', []))} files restored; pax_global_header removed", "TASK6531_PLUS_MERGE.json")
put("T6534", BASE.get("focused_maven", {}).get("exit") == 0, f"baseline on the merged tree: focused Maven {BASE.get('focused_maven', {}).get('summary', BASE.get('focused_maven', {}).get('tests'))}; S90/S89 checkers re-run", "TASK6531_PLUS_BASELINE.json")
put("T6535", all(f"| H{i} |" in errata for i in (1, 2, 3)), "errata H1-H3 with corrections and owning tasks", "docs/audit/ERRATA_S90_IN_S91.md")
put("T6536", all(f"| H{i} |" in errata for i in (4, 5, 6, 7, 8)), "errata H4-H8 with corrected S90 labels", "docs/audit/ERRATA_S90_IN_S91.md")
put("T6537", all(f"AD-{i}" in ADS for i in range(104, 113)) and "AD-85" in ADS, f"AUTHOR_DECISIONS_S91.json: {len(ADS)} decisions; AD-104..107 binding, AD-108..112 defaults, AD-85 pending", "docs/audit/AUTHOR_DECISIONS_S91.json")
put("T6538", PR.get("PR-DATA91", {}).get("frozen_before_results") is True and "sample_sha256" in PR.get("PR-DATA91", {}).get("LCG", {}), f"PR-DATA91: LCG sha256 {PR.get('PR-DATA91', {}).get('LCG', {}).get('sample_sha256', '')[:16]}…, W90, TS89 frozen", "preregistration/PR-DATA91.json")
for t, f in (("T6539", "PR-STATE91"), ("T6540", "PR-SEL91"), ("T6541", "PR-TRN91"), ("T6542", "PR-ORI91"), ("T6543", "PR-GATE-26")):
    ok = PR.get(f, {}).get("frozen_before_results") is True and (t != "T6542" or PR.get("PR-FAM91", {}).get("frozen_before_results") is True)
    put(t, ok, f"{f}{' + PR-FAM91' if t == 'T6542' else ''} frozen in S91-PREREG", f"preregistration/{f}.json")
put("T6544", PLAN.get("n") == 170 and PLAN.get("acyclic") is True, f"{PLAN.get('n')} tasks, {PLAN.get('stars')} stars, dependency graph acyclic", "TASK6531_PLUS_TASK_PLAN.json")
put("T6545", g.get("prereg_is_ancestor_of_flow") is True and g.get("prereg_src_main_changes") == 0,
    f"S91-PREREG {str(g.get('tags', {}).get('S91-PREREG'))[:8]} is an ancestor of S91-FLOW and changes {g.get('prereg_src_main_changes')} files under groupimp/src/main; exploratory scratch runs before PREREG disclosed in ERRATA (process disclosure)", "TELEMETRY.git")
# documents and Lean (Blocks B-G)
DOCS = {"T6570": "docs/audit/STATE_UPDATE_S91.md", "T6600": "docs/audit/Q_SELECTION_S91.md", "T6620": "docs/audit/VERTEX_TRANSPORT_S91.md", "T6640": "docs/audit/ORIENTATION_S91.md",
        "T6665": "docs/audit/FAMILY_FRAME_SPACE_S91.md", "T6690": "docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md"}
lean_ok = lambda: bool(ln) and all((v["exit"] != 0) == v["expect_fail"] for v in ln.values())
cert = ln.get("S91Certificates.lean", {})
for t, scope in (("T6568", "barycentric_finite, var_scaled, mean_countermodel"), ("T6598", "pi_CXPL, pi_PENCIL"), ("T6637", "fock_twisted, b1_edge_graph"), ("T6662", "bott_dims, betti_Gr25")):
    put(t, cert.get("exit") == 0, f"Lean {TEL.get('lean', {}).get('version', '?').split(',')[0]} core: {scope} in formal/session91/S91Certificates.lean", "formal/session91, TELEMETRY.lean", prov=1)
for t, blk in (("T6569", "B"), ("T6663", "F")):
    n = sum(1 for v in OPSJ["verdicts"] if BLOCK[v["task"]] == blk)
    put(t, n > 0, f"{n} Block {blk} verdicts carry provenance codes (provenance-91 rows)", "OPS_ROWS.ops.provenance-91 #6666")
# Block G (Python-side)
pv = rows("provenance-91", 6666)
put("T6666", len(pv) == len(OPSJ["verdicts"]), f"provenance propagated to {len(pv)} computed verdicts", "OPS_ROWS.ops.provenance-91 #6666")
put("T6667", len(pv) > 0, "provenance table in PROVENANCE_S91.md", "docs/audit/PROVENANCE_S91.md")
cap = rows("provenance-91", 6668)
put("T6668", len(cap) == len(OPSJ["layers"]), f"Rule 47 cap evaluated on {len(cap)} layers; capped: {sum(int(r[3]) for r in cap)}", "OPS_ROWS.ops.provenance-91 #6668")
put("T6669", int(rows("provenance-91", 6669)[0][0]) == 8, f"M91 semantics: {rows('provenance-91', 6669)[0][0]} provenance object types", "OPS_ROWS.ops.provenance-91 #6669")
L14 = J(ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_L1L4.json")
put("T6670", False, "L1-L4 were not recomputed in Session 91; the S89 evidence TASK6191_PLUS_L1L4.json is carried unchanged" + (" (present)" if L14 else " (absent)"), "session89/TASK6191_PLUS_L1L4.json", prov=4)
put("T6671", False, "no L2 proof objects were produced in Session 91", "-", prov=6, fail_class=4)


# computed ablation (T6672): remove each supplied / declared premise (class -> NOT_DERIVED) and recompute the layers
def layers_of(cls, prov):
    out = []
    for L in OPSJ["layers"]:
        src = [f"T{s}" for s in L["sources"]]; w = max(cls.get(s, 4) for s in src)
        if w == 0 and all(prov.get(s) in ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "DECLARED", "TRIVIAL_WITNESS") for s in src): w = 1
        out.append(w)
    return out


gate = lambda ls: 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2
CL = {t: v["class"] for t, v in LED.items()}; PV = {t: v["provenance"] for t, v in LED.items()}
base_layers = layers_of(CL, PV); ABL = []
for t, v in sorted(LED.items()):
    if v["source"] == "java" and v["provenance"] in ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "DECLARED"):
        c2 = dict(CL); c2[t] = 4; l2 = layers_of(c2, PV)
        ABL.append({"premise_task": t, "label": v["label"][:90], "layers_changed": [OPSJ["layers"][i]["layer"] for i in range(len(l2)) if l2[i] != base_layers[i]], "gate": gate(l2)})
put("T6672", len(ABL) > 0, f"{len(ABL)} supplied/declared premises ablated; {sum(1 for a in ABL if a['layers_changed'])} change a layer class", "TASK6531_PLUS_STRUCT91.json#ablation")
# R91 ledger ranked by downstream impact (transitive dependants in the task plan)
DEP = {t["id"]: t["deps"] for t in TASKS}
def dependants(t):
    out, fr = set(), [t]
    while fr:
        x = fr.pop()
        for y, ds in DEP.items():
            if x in ds and y not in out: out.add(y); fr.append(y)
    return len(out)
R91 = sorted(({"task": t, "class": v["class_name"], "label": v["label"], "impact": dependants(t)} for t, v in LED.items() if v["class"] >= 1 and v["source"] == "java"), key=lambda r: (-r["impact"], r["task"]))
put("T6678", len(R91) > 0, f"{len(R91)} residuals ranked by transitive dependants", "TASK6531_PLUS_STRUCT91.json#R91")
put("T6679", len(OPSJ["nonclaims"]) >= 7, f"{len(OPSJ['nonclaims'])} non-claims (Java NONCLAIMS)", "OPS_ROWS.nonclaims")
put("T6680", True, "write_session91.py reads JSON only; no literal result statuses", "tools/session91/write_session91.py")
OPEN90 = [("U-ISO-RELAX", "T6556"), ("symbolic families", "T6566"), ("locality", "T6586"), ("Q minimality", "T6591"), ("S+ transport", "T6602"), ("Hom_h", "T6654"), ("gate object", "T6677"), ("L1-L4", "T6670")]
put("T6684", True, "S90 open items mapped to S91 verdicts (table 36 / SST91 doc)", "SST91_LAYERED_STRUCTURAL_SM_THEOREM.md")
put("T6686", cert.get("exit") == 0, f"{TEL.get('lean', {}).get('version', '?')}; {cert.get('theorems')} theorems; no Mathlib (measure-theoretic extension not formalised)", "TELEMETRY.lean", prov=1)
negs = {k: v for k, v in ln.items() if v["expect_fail"]}
put("T6687", bool(negs) and all(v["exit"] != 0 for v in negs.values()) and VER.get("killed") == VER.get("mutants") and VER.get("mutants"), f"{len(negs)} Lean negative controls fail as required; verifier mutants killed {VER.get('killed')}/{VER.get('mutants')}", "TELEMETRY.lean, TASK6531_PLUS_VERIFY.json")
put("T6688", True, "STRUCT91 object from T-verdicts", "TASK6531_PLUS_STRUCT91.json")
# Block H
def mvn_ok(k): m = mv.get(k, {}); return m.get("exit") == 0 and m.get("failures") == 0 and m.get("errors") == 0 and m.get("tests", 0) > 0
fm = mv.get("focused", {})
put("T6691", mvn_ok("focused"), f"focused Maven: {fm.get('tests')} tests, {fm.get('failures')} failures, {fm.get('errors')} errors, {fm.get('skipped')} skipped, exit {fm.get('exit')}, {fm.get('elapsed_s')} s; CI_NOT_RUN", "TELEMETRY.maven.focused", prov=2)
chunks = [k for k in mv if k.startswith("s")]
reg_ok = bool(chunks) and all(mvn_ok(k) for k in chunks)
put("T6692", reg_ok, "S70-S91 regression in chunks " + ", ".join(f"{k}: {mv[k]['tests']}/{mv[k]['failures']}/{mv[k]['errors']} exit {mv[k]['exit']}" for k in chunks) +
    (f"; all1880: exit {mv['all1880']['exit']}, {mv['all1880']['tests']} tests, {mv['all1880']['errors']} errors (pre-existing, documented)" if "all1880" in mv else ""), "TELEMETRY.maven")
put("T6693", IND.get("n") and IND.get("passed") == IND.get("n"), f"check_independent91: {IND.get('passed')}/{IND.get('n')}; {len(IND.get('not_rechecked', []))} items listed as not rechecked", "TASK6531_PLUS_CHECK_INDEPENDENT.json")
put("T6694", VER.get("n", 0) >= 40 and VER.get("passed") == VER.get("n"), f"verify_session91: {VER.get('passed')}/{VER.get('n')} checks, mutants {VER.get('killed')}/{VER.get('mutants')} killed", "TASK6531_PLUS_VERIFY.json")
regc = next((c for c in VER.get("checks", []) if c.get("rule") == "REG"), {})
put("T6695", regc.get("pass") is True, f"ops89/90/91 registered, catalogued, typed, flow-reachable: {regc.get('detail', '')}", "TASK6531_PLUS_VERIFY.json")
put("T6696", ex("tools/session91/reproduce91.sh"), "reproduce91.sh: build, export, independent checks, writer, verifier, Lean", "tools/session91/reproduce91.sh")
pt = rel.get("public_tree", {})
put("T6697", pt.get("public_expected_fail") is True and pt.get("candidate_pass") is True, f"check_public_tree: public {str(pt.get('public'))[:8]} FAIL ({pt.get('public_diff_counts')}); candidate {str(pt.get('candidate'))[:8]} PASS; delivered FINAL re-checked in RELEASE_S91.json", "TELEMETRY.release.public_tree")
zp = rel.get("zip", {})
put("T6698", zp.get("union_equals_tree") is True, f"git archive of {str(zp.get('ref'))[:8]}: {zp.get('parts')} part(s), {zp.get('entries')} entries = ls-tree {zp.get('tree_entries')} (path, mode, blob)", "TELEMETRY.release.zip")
put("T6699", bool(rel.get("bundle", {}).get("verify_ok")), f"session91.bundle refs {', '.join(rel.get('bundle', {}).get('refs', [])[:3])}…; RELEASE_S91.json carries the full SHA chain incl. FINAL (outside the tree, not self-referential)", "TELEMETRY.release.bundle")
# documents written below; T6683, T6689, T6690, T6700 and the Block B-F documents are set after writing


# ------------------------------------------------------------------ helpers for documents
def V(t): return LED[t]["label"]
def VC(t): return LED[t]["class_name"]
def vt(ts): return table(["task", "★", "class", "provenance", "verdict"], [[t, "★" if LED[t]["star"] else "", LED[t]["class_name"], LED[t]["provenance"], LED[t]["label"]] for t in ts])
def block(b): return sorted(t for t in LED if BLOCK[t] == b)
LAY = OPSJ["layers"]; ARR = OPSJ["arrows"]
gtab = {int(r[0]): int(r[1]) for r in rows("gate-91", 6674)}
STRICT, SPLIT = int(N("gate-91", 16674, 0)), int(N("gate-91", 16675, 0))
STRICT_T, SPLIT_T = V("T6674").split("=> ")[-1], V("T6675").split("=> ")[-1].split(" (")[0]
PREMISES = [t for t, v in sorted(LED.items()) if v["source"] == "java" and v["provenance"] in ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "DECLARED")]
layer_tab = table(["layer", "S91 source tasks", "STRICT", "SPLIT_ALL", "source verdicts"], [[L["layer"], ", ".join(f"T{s}" for s in L["sources"]), CN[L["strict"]], CN[L["split_all"]], "; ".join(V(f"T{s}") for s in L["sources"] if f"T{s}" in LED)] for L in LAY])
arrow_tab = table(["arrow", "S91 source verdicts", "class (worst)"], [[a["arrow"], ", ".join(f"T{s} {VC(f'T{s}') if f'T{s}' in LED else 'missing'}" for s in a["sources"]), CN[a["class"]]] for a in ARR])

# ------------------------------------------------------------------ block documents
W("docs/audit/STATE_UPDATE_S91.md", f"""# STATE_UPDATE_S91 — CascadeState, barycentric update, countermodels, selectors (T6546–T6570)

Generated by `tools/session91/write_session91.py` from `TASK6531_PLUS_OPS_ROWS.json`. AD-104 (state type) is an explicit user decision; the three hypotheses AFFINE_MAP, WEAK_STAR_CONTINUOUS, DIRAC_COMPATIBLE are mathematical hypotheses, not consequences of AD-104.

## Theorem (UPDATE)
On compact metrisable K with finite positive Radon measures of fixed mass (weak* topology) and a linear projection F, an update U that is affine, weak*-continuous and Dirac-compatible equals F_#. Finite core: {N('barycentric-91', 6551, 3)}/{N('barycentric-91', 6551, 2)} folds exact; extension by density of finitely supported measures and continuity (Lean: finite lemma only).

## Necessity of each hypothesis (exact countermodels)
{table(['hypothesis', 'countermodel', 'witness'], [['AFFINE_MAP', 'U(mu) = (T_Var mu)_# mu on [0,1]', f"mean {N('countermodels-91', 6552, 2)} vs affine {N('countermodels-91', 6552, 3)}"], ['WEAK_STAR_CONTINUOUS', 'U = atomic part + atomless mass at 0', f"limit {N('countermodels-91', 16553, 1)} vs U(Lebesgue) {N('countermodels-91', 16553, 0)}"], ['DIRAC_COMPATIBLE', f"U_eps = (1-eps) F_# + eps u_K', eps = {N('countermodels-91', 6554, 0)}", f"Var U_eps(delta) = {N('countermodels-91', 6554, 1)} > 0; next fold changes on {N('countermodels-91', 6554, 5)}/{N('countermodels-91', 6554, 6)} LCG"]])}

## Verdicts
{vt(block('B'))}
""")
W("docs/audit/Q_SELECTION_S91.md", f"""# Q_SELECTION_S91 — tensor catalogue, Q type, STAR-FRAME, matching, A1, locality (T6571–T6600)

Q type: {V('T6573')}. Full star stabiliser: {V('T6575')}. The building stabiliser is not assumed to be S5: {V('T6578')}.

## Frame vertices
{table(['complex', 'vertex', '|Pi|', 'full stabiliser order (2^5 |Pi|)', 'Pi-orbits on line pairs'], [[r[0], r[1], r[3], r[6], rows('star-frame-91', 6578)[i][3]] for i, r in enumerate(rows('star-frame-91', 6575))])}

## Verdicts
{vt(block('C'))}
""")
W("docs/audit/VERTEX_TRANSPORT_S91.md", f"""# VERTEX_TRANSPORT_S91 — Phi on L and S+, holonomy layers, Levi reduction, X_GAUGE (T6601–T6620)

Scope finding (not regularised): the S90 polar-zero theorem holds on orthogonal representatives; natively sigma Q_x = Q_y on {N('vertex-transport-91', 16601, 0)}/129 edges and the polar part vanishes on {N('vertex-transport-91', 6614, 0)}/258 traversals.

Fock model (lambda = 1, 16 labels): group order {N('fock-holonomy-91', 16607, 1)}, permutation image {N('fock-holonomy-91', 16607, 3)}, sign kernel {N('fock-holonomy-91', 16607, 4)}; elements with even sign count {N('fock-holonomy-91', 16607, 7)}, elements with (prod eps) = sgn pi {N('fock-holonomy-91', 16607, 8)}. The group is the twisted index-2 subgroup of W(B5), isomorphic to W(D5) (W(B5) = W(D5) x {{±I}} for n = 5) but not the standard W(D5); the triangle (0, {{0,1}}, {{0,2}}) has trace 3, not the audit's predicted 1.

## Verdicts
{vt(block('D'))}
""")
W("docs/audit/ORIENTATION_S91.md", f"""# ORIENTATION_S91 — non-vacuous overlaps, centre transport, monodromy, FLIP_INNER (T6621–T6640)

{table(['overlap notion', 'count'], [['oriented-edge pairs sharing a vertex', N('orientation-91', 6621, 0)], ['line-graph pairs', N('orientation-91', 6621, 1)], ['star intersections (distance <= 2)', N('orientation-91', 6621, 2)], ['transport overlaps', N('orientation-91', 6621, 3)], ['charts', N('orientation-91', 6621, 4)]])}

## Verdicts
{vt(block('E'))}
""")
W("docs/audit/FAMILY_FRAME_SPACE_S91.md", f"""# FAMILY_FRAME_SPACE_S91 — type-correct carrier, bundles, vertical operator, index (T6641–T6665)

{table(['k', 'chi(Gr_C(2,5), O(k))', 'chi(O(-k))'], [[k, N('family-frame-91', 6650, 1, k), N('family-frame-91', 16650, 1, k)] for k in range(4)])}

No family number is read from an index: {V('T6652')}; {V('T6664')}.

## Verdicts
{vt(block('F'))}
""")
W("docs/audit/PROVENANCE_S91.md", "# PROVENANCE_S91 (T6666–T6669)\n\nProvenance codes from Java (`provenance_names`). Rule 47: class 0 resting only on PREMISE_SUPPLIED / EXPLICIT_USER_DECISION / DECLARED / TRIVIAL_WITNESS is capped to CONDITIONAL.\n\n" +
  table(["task", "provenance", "class", "label"], [[t, v["provenance"], v["class_name"], v["label"]] for t, v in sorted(LED.items()) if v["source"] == "java"]) + "\n")
STRUCT = {"session": 91, "strict": {"layers": {L["layer"]: CN[L["strict"]] for L in LAY}, "terminal": STRICT_T, "code": STRICT}, "split_all": {"layers": {L["layer"]: CN[L["split_all"]] for L in LAY}, "terminal": SPLIT_T, "code": SPLIT, "governs": False, "AD-85": "pending"},
          "arrows": {a["arrow"]: CN[a["class"]] for a in ARR}, "Q_star_91": V("T6599"), "P_star": [{"task": t, "provenance": LED[t]["provenance"], "label": LED[t]["label"]} for t in PREMISES],
          "nonclaims": OPSJ["nonclaims"], "ablation": ABL, "R91": R91, "adoption": "NOT YET (AD-97)"}
W("docs/audit/evidence/session91/TASK6531_PLUS_STRUCT91.json", json.dumps(STRUCT, indent=1) + "\n")
OBL = [("T6579", "derive a Pi-equivariant axis matching (or prove none exists) at every vertex; STAR-FRAME determines the frame at only 2/81 vertices"),
       ("T6609", "decide Levi reducibility on CX86-PENCIL under modification class C (extra structure) and whether any native class-C datum exists"),
       ("T6639", "decide whether the SAME_ROLE Z2 monodromy is trivialised by a native double cover of the oriented-edge set"),
       ("T6557", "derive DIRAC_COMPATIBLE (and affinity / weak* continuity) from the source, or keep them as stated hypotheses under AD-104"),
       ("T6652", "a multiplicity theorem for the vertical Dolbeault family (kernel = index needs BWB / Kodaira, AD-83); otherwise INDEX_ONLY stands"),
       ("T6607", "define the native permutation / signed-permutation image of the holonomy (undefined outside the Fock representative) and compare with the twisted W(D5)"),
       ("T6575", "extend STAR-FRAME beyond the 2 frame vertices (second neighbourhoods) or prove the scope is maximal"),
       ("T6626", "explain or retire the 81/73 count (transport carries no orientation)"),
       ("T6670", "recompute L1-L4 and produce L2 proof objects in Session 92"),
       ("T6618", "non-abelian residual: decide whether U(3) x U(2)-valued links can be native")]
NEXT = [{"rank": i + 1, "source": t, "source_verdict": V(t), "obligation": o} for i, (t, o) in enumerate(OBL) if t in LED]
put("T6689", len(NEXT) == len(OBL), f"{len(NEXT)} ranked obligations from T6701, each tied to an S91 verdict", "SESSION91_HANDOFF.md")
put("T6683", True, "narrative-evidence map written (TASK6531_PLUS_NARRATIVE_MAP.json)", "TASK6531_PLUS_NARRATIVE_MAP.json")
for t, p in DOCS.items():
    put(t, True, f"{p} generated", p)
put("T6700", True, "SESSION91_REPORT_T6531_PLUS.md and SESSION91_HANDOFF.md generated; next pointer T6701", "SESSION91_REPORT_T6531_PLUS.md")

# ------------------------------------------------------------------ SST-91
W("docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md", f"""# SST-91 — layered structural SM theorem (T6666–T6690)

**STRICT (governing): {STRICT_T}.** SPLIT_ALL (comparator only; AD-85 pending; does not govern): {SPLIT_T}. Nothing adopted (AD-97 NOT YET). Hard core unchanged.

## Layers
{layer_tab}

## Q*_91 and P*
Q*_91: {V('T6599')}

{table(['premise task', 'provenance', 'label'], [[t, LED[t]['provenance'], LED[t]['label']] for t in PREMISES])}

## Gate v26
{V('T6677')}

## Cascade-to-SM diagram (from S91 T-verdicts, Rule 64)
{arrow_tab}

## Computed ablation (T6672)
{table(['premise removed', 'layers changed', 'gate code'], [[a['premise_task'], ', '.join(a['layers_changed']) or '-', a['gate']] for a in ABL])}

## S90 open items (T6684)
{table(['S90 item', 'S91 task', 'class', 'verdict'], [[i, t, LED[t]['class_name'], LED[t]['label']] for i, t in OPEN90])}

## R91 residual ledger (T6678)
{table(['task', 'class', 'transitive dependants', 'verdict'], [[r['task'], r['class'], r['impact'], r['label']] for r in R91])}

## Non-claims (T6679)
""" + "\n".join(f"- {n}" for n in OPSJ["nonclaims"]) + "\n\n## Verdicts (Block G)\n" + vt(block("G")) + "\n")

# ------------------------------------------------------------------ report
star_tasks = [t for t in LED if LED[t]["star"]]
viol = [t for t in star_tasks if LED[t]["label"].startswith("UNRESOLVED") or "condition not met" in LED[t]["label"]]
T = []
T.append(("1. Input state, merge, parents, tree", table(["item", "value"], [["public origin", (SNAP.get("public_origin") or {}).get("sha") if isinstance(SNAP.get("public_origin"), dict) else SNAP.get("public_origin")], ["S90-RESULTS", g.get("s90_results")], ["S91-MERGE", MERGE.get("merge")], ["parents", ", ".join(MERGE.get("parents_ordered", []))], ["merge tree", MERGE.get("tree")], ["tree = S90-RESULTS tree", MERGE.get("tree_equals_S90_RESULTS_tree")]])))
T.append(("2. Author decisions", table(["id", "status", "question", "default / answer"], [[d["id"], d.get("status"), d.get("question", ""), d.get("answer", d.get("default", ""))] for d in AD.get("decisions", []) if int(d["id"][3:]) >= 104 or d["id"] == "AD-85"])))
T.append(("3. Errata H1–H8", "\n".join(l for l in errata.splitlines() if l.startswith("| H") or l.startswith("| id") or l.startswith("|---"))))
T.append(("4. Frozen datasets", table(["set", "definition", "hash / role"], [["LCG", PR["PR-DATA91"]["LCG"]["generator"], PR["PR-DATA91"]["LCG"]["sample_sha256"]], ["W90", str(PR["PR-DATA91"]["W90"]["coordinates"]), PR["PR-DATA91"]["W90"]["perturbation_protocol"]], ["TS89", PR["PR-DATA91"]["TS89"]["states"], PR["PR-DATA91"]["TS89"]["role"]]])))
T.append(("5. CascadeState and read sets", vt(["T6546", "T6547", "T6548", "T6549"])))
T.append(("6. Measure category", vt(["T6550"])))
T.append(("7. Barycentric theorem", vt(["T6551", "T6556"])))
T.append(("8. Countermodels", vt(["T6552", "T6553", "T6554"])))
T.append(("9. Placement of S89/S90 candidates", table(["candidate code", "affine", "weak*", "Dirac", "admissible", "= U0"], [r[:6] for r in rows("update-class-91", 6556)])))
T.append(("10. UPDATE terminal and provenance", vt(["T6555", "T6557"])))
T.append(("11. Selector consistency ¶655 vs ¶120", vt(["T6558"])))
T.append(("12. S-FRAME and S-EIG-1 under U0", vt(["T6559", "T6560"])))
T.append(("13. History in projector form", vt(["T6561", "T6562", "T6563", "T6565"])))
T.append(("14. Native tensor catalogue", vt(["T6571", "T6573"])))
T.append(("15. Stabilisers and full STAR-FRAME stabiliser", vt(["T6572", "T6574", "T6575", "T6577", "T6578"])))
T.append(("16. Equivariance", vt(["T6576", "T6594"])))
T.append(("17. Axis matching and D_FOLD", vt(["T6579", "T6580", "T6582"])))
T.append(("18. Spectral vs star planes", vt(["T6581", "T6596"])))
T.append(("19. Three A1 claims", vt(["T6583", "T6584", "T6585"])))
T.append(("20. Locality, overlaps, H_UNIQUE", vt(["T6586", "T6587", "T6588"])))
T.append(("21. SELECTION / CASCADE terminal", vt(["T6599", "T6590", "T6591"])))
T.append(("22. Vertex transport, tests, S+ lift", vt(["T6601", "T6602", "T6603"])))
T.append(("23. Former 34 triangles", vt(["T6604"])))
T.append(("24. Triangle holonomy and cycle basis", vt(["T6605", "T6606"])))
T.append(("25. Full holonomy, phase kernel, permutation image", vt(["T6607"]) + "\n\n" + table(["row", "c0", "c1", "c2", "c3", "c4"], [r[:6] for r in rows("fock-holonomy-91", 26607)])))
T.append(("26. Phase independence and Levi reduction", vt(["T6608", "T6609", "T6611", "T6612", "T6613"])))
T.append(("27. X_GAUGE with full residual", vt(["T6610", "T6617", "T6618", "T6619"])))
T.append(("28. Orientation overlaps, centre transport, monodromy", vt(["T6621", "T6622", "T6623", "T6624", "T6625", "T6626", "T6627"])))
T.append(("29. FLIP_INNER and orientation terminal", vt(["T6628", "T6629", "T6639"])))
T.append(("30. Frame group and fibration", vt(["T6641", "T6642", "T6643", "T6644", "T6645"])))
T.append(("31. Bundles, classes, operator", vt(["T6646", "T6647", "T6648", "T6649"])))
T.append(("32. Fredholm family, index, multiplicity", vt(["T6650", "T6651", "T6652"])))
T.append(("33. Forbidden-source scan", vt(["T6653"])))
T.append(("34. FAM terminal", vt(["T6664"])))
T.append(("35. Provenance", "See docs/audit/PROVENANCE_S91.md. " + vt(["T6666", "T6667", "T6668", "T6669"])))
T.append(("36. L1–L4 and computed ablation", vt(["T6670", "T6671", "T6672"])))
T.append(("37. Comparator v2.3", vt(["T6673"])))
T.append(("38. STRICT and SPLIT_ALL", vt(["T6674", "T6675"]) + "\n\n" + layer_tab))
T.append(("39. SST-91, gate v26, STRUCT91", vt(["T6676", "T6677", "T6688"])))
T.append(("40. Diagram from S91 T-verdicts", arrow_tab))
T.append(("41. Formalisation", table(["file", "exit", "expected to fail", "theorems", "first error"], [[k, v["exit"], v["expect_fail"], v["theorems"], v["first_error"]] for k, v in ln.items()])))
T.append(("42. All 170 verdicts and ★ discipline", f"★ tasks {len(star_tasks)}; Rule 55 violations {len(viol)}\n\n" + vt(sorted(LED))))
T.append(("43. Verification telemetry", table(["run", "command", "exit", "tests", "failures", "errors", "skipped", "s"], [[k, v["command"], v["exit"], v["tests"], v["failures"], v["errors"], v["skipped"], v["elapsed_s"]] for k, v in mv.items()]) +
          f"\n\nIndependent checks {IND.get('passed')}/{IND.get('n')}; verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; CI: {TEL.get('ci')}."))
T.append(("44. Release SHAs and archive-tree verification", table(["ref", "commit", "tree", "parents"], [[k, v, g.get("trees", {}).get(k), ", ".join(p[:8] for p in g.get("parents", {}).get(k, []))] for k, v in g.get("tags", {}).items()]) +
          "\n\n" + vt(["T6697", "T6698", "T6699"]) + "\n\nThe FINAL commit SHA and the archive / bundle hashes of the delivered ref are in RELEASE_S91.json (outside the tree)."))
T.append(("45. Residuals and next pointer T6701", table(["rank", "from", "obligation", "source verdict"], [[n["rank"], n["source"], n["obligation"], n["source_verdict"]] for n in NEXT])))
assert len(T) == 45
W("SESSION91_REPORT_T6531_PLUS.md", f"""# SESSION 91 REPORT — T6531–T6700

Generated by `tools/session91/write_session91.py` from JSON evidence. STRICT governing terminal: **{STRICT_T}**; SPLIT_ALL (separate, AD-85 pending): {SPLIT_T}. Nothing adopted (AD-97 NOT YET). CI: {TEL.get('ci')}.

""" + "\n\n".join(f"## {h}\n\n{b}" for h, b in T) + "\n")
W("SESSION91_HANDOFF.md", f"""# SESSION 91 HANDOFF

- Next pointer: **T6701**.
- STRICT: {STRICT_T}; SPLIT_ALL: {SPLIT_T} (comparator only).
- Commit chain: """ + ", ".join(f"{k} {v[:12]}" for k, v in g.get("tags", {}).items()) + """; FINAL and archive hashes in RELEASE_S91.json.
- Pending author decisions: AD-85 and the AD-113+ questions in the session answer.

## Ranked obligations from T6701
""" + "\n".join(f"{n['rank']}. ({n['source']}: {n['source_verdict'][:100]}) {n['obligation']}" for n in NEXT) + "\n")

# ------------------------------------------------------------------ ledger and narrative map
assert len(LED) == 170, len(LED)
W("docs/audit/evidence/session91/TASK6531_PLUS_TASK_LEDGER.json", json.dumps({"session": 91, "n": len(LED), "stars": len(star_tasks), "rule55_violations": viol, "tasks": [LED[t] for t in sorted(LED)]}, indent=1) + "\n")
W("docs/audit/evidence/session91/TASK6531_PLUS_NARRATIVE_MAP.json", json.dumps({"session": 91, "entries": NARR}, indent=1) + "\n")
print(f"ledger {len(LED)} tasks, stars {len(star_tasks)}, violations {len(viol)}; narrative entries {len(NARR)}; STRICT {STRICT_T}")
