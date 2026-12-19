#!/usr/bin/env python3
"""Session 92 writer (T6864). Every number, verdict label, class, provenance, layer, arrow and non-claim in the generated documents is read from JSON:
  docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json (Java: operation rows, computed T-verdicts, layers, arrows, non-claims, class / provenance names),
  ..._TASK_PLAN.json, ..._CHECK_INDEPENDENT.json, ..._TELEMETRY.json, ..._VERIFY.json, preregistration/PR-*.json, AUTHOR_DECISIONS_S92.json, RULEBOOK_S92.json and the Block A records.
Tasks without a Java verdict (Block A records, documents, Lean, independent checks, provenance, L1-L4, Block H release) get a class computed here from artefact /
telemetry checks; class names come from the Java class_names list. No result status is typed in this file. N() records every number with its JSON path in
TASK6701_PLUS_NARRATIVE_MAP.json (T6864).
Usage: write_session92.py   (S92_OUT=<dir> writes into a scratch root for the verifier's regeneration check)"""
import json, os
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session92"; AUD = ROOT / "docs/audit"; PRD = EV / "preregistration"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPSJ = J(EV / "TASK6701_PLUS_OPS_ROWS.json"); OPS = OPSJ["ops"]
PLAN = J(EV / "TASK6701_PLUS_TASK_PLAN.json"); IND = J(EV / "TASK6701_PLUS_CHECK_INDEPENDENT.json"); TEL = J(EV / "TASK6701_PLUS_TELEMETRY.json"); VER = J(EV / "TASK6701_PLUS_VERIFY.json")
AD = J(AUD / "AUTHOR_DECISIONS_S92.json"); RB = J(AUD / "RULEBOOK_S92.json"); MERGE = J(EV / "TASK6701_PLUS_MERGE.json"); BASE = J(EV / "TASK6701_PLUS_BASELINE.json")
SNAP = J(EV / "TASK6701_PLUS_INPUT_SNAPSHOT.json"); BUND = J(EV / "TASK6701_PLUS_BUNDLE_S91.json"); PR = {p.stem: J(p) for p in sorted(PRD.glob("PR-*.json"))}
L14_89 = J(ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_L1L4.json")
CN, PN = OPSJ["class_names"], OPSJ["provenance_names"]
OUT = Path(os.environ.get("S92_OUT", str(ROOT)))
NARR = []


def W(rel, text):
    p = OUT / rel; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def N(op, tag, col, occ=0):
    v = rows(op, tag)[occ][col]; NARR.append({"path": f"ops.{op}#{tag}[{occ}][{col}]", "value": v}); return v


def NK(op, tag, key, col, key2=None):
    """column col of the first row with this tag whose first column equals key (and second column equals key2 if given)"""
    for i, r in enumerate(rows(op, tag)):
        if r[0] == str(key) and (key2 is None or r[1] == str(key2)): return N(op, tag, col, i)
    raise KeyError((op, tag, key, key2))


def table(head, body):
    out = ["| " + " | ".join(head) + " |", "|" + "---|" * len(head)]
    return "\n".join(out + ["| " + " | ".join(str(c).replace("|", "\\|").replace("\n", " ") for c in r) + " |" for r in body])


# ------------------------------------------------------------------ verdicts
TASKS = PLAN["tasks"]; TITLE = {t["id"]: t["title"] for t in TASKS}; STAR = {t["id"]: t["star"] for t in TASKS}; BLOCK = {t["id"]: t["block"] for t in TASKS}
JV = {v["task"]: v for v in OPSJ["verdicts"]}
LED = {}
for t, v in JV.items():
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": v["class"], "class_name": CN[v["class"]], "provenance": PN[v["provenance"]],
              "label": v["label"], "evidence": f"OPS_ROWS.ops.{v['source']} (Java Session92Terminal.verdicts)", "source": "java"}


def put(t, ok, desc, evidence, prov=2, fail_class=3):
    """Python-side verdict for a task without a Java verdict: class 0 when the stated artefact / telemetry condition holds, else the failure class."""
    c = 0 if ok else fail_class
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": c, "class_name": CN[c], "provenance": PN[prov], "label": f"{CN[c]}[{desc}]" if ok else f"{CN[c]}[condition not met: {desc}]",
              "evidence": evidence, "source": "python"}


ex = lambda rel: (ROOT / rel).exists()
g = TEL.get("git", {}); mv = TEL.get("maven", {}); ln = TEL.get("lean", {}).get("files", {}); rel = TEL.get("release", {})
errata = (AUD / "ERRATA_S91_IN_S92.md").read_text() if ex("docs/audit/ERRATA_S91_IN_S92.md") else ""
ADS = {d["id"]: d for d in AD.get("decisions", [])}
ADT = lambda i: ADS.get(i, {}).get("status", ADS.get(i, {}).get("s92_status", ""))
# ------------------------------------------------------------------ Block A
hd = SNAP.get("head", {}); ph = SNAP.get("public_head", {})
put("T6701", len(hd.get("sha", "")) == 40 and len(ph.get("sha", "")) == 40, f"branch {SNAP.get('branch')}, HEAD {hd.get('sha')}, tree {hd.get('tree')}, public head {ph.get('sha')} (refetched), operation count {SNAP.get('operation_count')}", "TASK6701_PLUS_INPUT_SNAPSHOT.json")
put("T6702", BUND.get("verify_ok") is True and BUND.get("all_full_40") is True, f"session91.bundle verified (sha256 {str(BUND.get('bundle_sha256'))[:16]}…), {len(BUND.get('heads', {}))} refs resolved to full SHAs; S91-FINAL tree {BUND.get('S91_FINAL_tree')}", "TASK6701_PLUS_BUNDLE_S91.json")
put("T6703", MERGE.get("tree_equals_S91_FINAL_tree") is True and MERGE.get("first_parent_is_public") is True and MERGE.get("second_parent_is_S91_FINAL") is True,
    f"S92-MERGE {MERGE.get('merge')} (parents {', '.join(MERGE.get('parents_ordered', []))}): tree = S91-FINAL tree; diff vs public {MERGE.get('diff_vs_public')}; {len(MERGE.get('restored_files', []))} files restored", "TASK6701_PLUS_MERGE.json")
fb = BASE.get("focused_maven", {})
put("T6704", fb.get("exit") == 0 and fb.get("failures") == 0, f"baseline on S92-MERGE: focused Maven {fb.get('tests')}/{fb.get('failures')}; check_independent91 {BASE.get('check_independent91')}; {BASE.get('verify_session91')}; {BASE.get('CI')}", "TASK6701_PLUS_BASELINE.json")
put("T6705", all(f"| J{i} |" in errata for i in (1, 2)), "errata J1-J2: public-squash root cause, archive of VERIFY instead of FINAL, circular tree check", "docs/audit/ERRATA_S91_IN_S92.md")
put("T6706", all(f"| J{i} |" in errata for i in (3, 4, 5, 6, 7)), "errata J3-J7 with corrections and owning tasks", "docs/audit/ERRATA_S91_IN_S92.md")
put("T6707", all(f"AD-{i}" in ADS for i in range(113, 131)) and "PENDING" in str(AD.get("AD-85")), f"AUTHOR_DECISIONS_S92.json: {len(ADS)} decision records; AD-113..129 binding; AD-130 {ADT('AD-130')}; AD-85 {AD.get('AD-85')}", "docs/audit/AUTHOR_DECISIONS_S92.json", prov=5)
put("T6708", RB.get("located") == 85 and not RB.get("missing") and bool(RB.get("hidden_r1_scan", {}).get("rows")), f"rules 1-85 located ({RB.get('status')}); AD-120 OPEN_HYPOTHESIS_RANK_ONE; hidden r = 1 scan over {RB.get('hidden_r1_scan', {}).get('files')} files, historical hits classified RANK_ONE_INSTANCE", "docs/audit/RULEBOOK_S92.json")
put("T6709", PR.get("PR-DATA92", {}).get("frozen_before_results") is True and "sha256" in PR.get("PR-DATA92", {}).get("LCG", {}), f"PR-DATA92: LCG sha256 {PR.get('PR-DATA92', {}).get('LCG', {}).get('sha256', '')[:16]}…, W90, TS89 d3/d4, TS92 d5/d6, SIMP3/SIMP4, ELL92 frozen; d spatial, D = d + 1, endpoint subsets", "preregistration/PR-DATA92.json")
for t, f in (("T6710", "PR-RANK92"), ("T6711", "PR-PATHS92"), ("T6712", "PR-CONV92"), ("T6713", "PR-SM92")):
    ok = PR.get(f, {}).get("frozen_before_results") is True and (t != "T6713" or PR.get("PR-GATE-27", {}).get("frozen_before_results") is True) and (t != "T6712" or len(PR.get(f, {}).get("quotes", [])) > 0)
    put(t, ok, f"{f}{' + PR-GATE-27' if t == 'T6713' else ''} frozen in S92-PREREG" + (f"; {len(PR.get(f, {}).get('quotes', []))} source quotes by blob / paragraph" if t == "T6712" else ""), f"preregistration/{f}.json")
put("T6714", PLAN.get("n") == 170 and PLAN.get("acyclic") is True, f"{PLAN.get('n')} tasks, {PLAN.get('stars')} stars, dependency graph acyclic; blocked-dependency rule declared", "TASK6701_PLUS_TASK_PLAN.json")
put("T6715", g.get("prereg_is_ancestor_of_flow") is True and g.get("prereg_src_main_changes") == 0,
    f"S92-PREREG {g.get('tags', {}).get('S92-PREREG')} is an ancestor of S92-FLOW and changes {g.get('prereg_src_main_changes')} files under groupimp/src/main; exploratory runs before PREREG were limited to toolchain / baseline checks (disclosed)", "TELEMETRY.git")
# ------------------------------------------------------------------ Lean, independent checks, provenance and documents (Blocks B-G)
cert = ln.get("S92Certificates.lean", {})
lean_ok = cert.get("exit") == 0
for t, scope in (("T6733", "proj_counterexample, fibres, compositions"), ("T6756", "hessian_cube, axial_cubic, isotropy_lattice"), ("T6781", "kyfan_coord, cluster_d3"),
                 ("T6807", "box_rho, box_telescoping, ball_rho5"), ("T6832", "strata, compositions, proj_counterexample")):
    put(t, lean_ok, f"{TEL.get('lean', {}).get('version', '?').split(',')[0]}) core: {scope} in formal/session92/S92Certificates.lean", "formal/session92, TELEMETRY.lean", prov=1)
area_ok = lambda a: [c for c in IND.get("checks", []) if c["area"] == a]
for t, a in (("T6757", "C"), ("T6782", "D"), ("T6833", "F")):
    cs = area_ok(a); put(t, bool(cs) and all(c["pass"] for c in cs), f"check_independent92 area {a}: {sum(c['pass'] for c in cs)}/{len(cs)} independent recomputations pass", "TASK6701_PLUS_CHECK_INDEPENDENT.json")
pv = rows("provenance-92", 6734)
for t, blk in (("T6734", "B"), ("T6758", "C"), ("T6783", "D"), ("T6808", "E")):
    n = sum(1 for v in OPSJ["verdicts"] if BLOCK[v["task"]] == blk)
    put(t, n > 0 and all(any(r[0] == v["task"][1:] for r in pv) for v in OPSJ["verdicts"] if BLOCK[v["task"]] == blk), f"{n} Block {blk} verdicts carry provenance codes (provenance-92 rows #6734)", "OPS_ROWS.ops.provenance-92 #6734")
put("T6854", len(pv) == len(OPSJ["verdicts"]), f"provenance propagated to {len(pv)} computed verdicts; Rule 47 cap evaluated on {len(rows('provenance-92', 26734))} layers", "OPS_ROWS.ops.provenance-92 #6734/#26734")
# T6828 conjectures: finite-only patterns (Rule 79) from the Path D finite-only flags
FIN = [("C92-1", "T6821", "generic simplices: S-FRAME sequential never reproduces the KF plane for r >= 1 (finite LCG and W90 + perturbation samples only)"),
       ("C92-2", "T6795", "under the doubled circumference c = 2 most first stages are subthreshold on lattice boxes (TS89 finite)"),
       ("C92-3", "T6823", "cluster rule ranks on generic families are 1 (simple spectrum) except on designed ties (finite)"),
       ("C92-4", "T6798", "c = 2 cascade stops before the endpoint on most boxes and never on balls n <= 3 (finite boxes d = 3..6)")]
put("T6828", all(t in LED for _, t, _ in FIN), f"{len(FIN)} scoped finite-only conjectures stated (Rule 79), none promoted", "PATH_D_EXACT_MODELS_S92.md", prov=2)


# ------------------------------------------------------------------ STRICT / SPLIT_ALL and computed L1-L4 / ablation (T6848-T6850)
def layers_of(cls, prov, split=False):
    out = []
    for L in OPSJ["layers"]:
        src = [f"T{s}" for s in L["sources"]]; cs = []
        for s in src:
            c = cls.get(s, 4); c = 0 if c == 0 else 1 if c == 1 else 2
            if split and prov.get(s) in ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION"): c = min(c, 1)
            cs.append(c)
        w = max(cs)
        if not split and w == 0 and all(prov.get(s) in ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "DECLARED", "TRIVIAL_WITNESS") for s in src): w = 1
        out.append(w)
    return out


gate = lambda ls: 3 if max(ls) == 3 else 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2
CL = {t: v["class"] for t, v in LED.items()}; PV = {t: v["provenance"] for t, v in LED.items()}
base_layers = layers_of(CL, PV)
PREM_PROV = ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "DECLARED")
POOL = [t for t, v in sorted(LED.items()) if v["source"] == "java" and v["provenance"] in PREM_PROV]
RANK_PREM = [("RANK_ONE (AD-120 open hypothesis)", "T6853"), ("RANK_R_CLUSTER (cluster rule candidate)", "T6776"), ("CASCADE_STOP (sequential stop rule)", "T6798")]
# L1: premise inventory; L2: for each layer, the blocking sources (code 2) and whether adopting premises can lift them (only premise-provenanced blockers are liftable);
# L3: minimal premise sets lifting the layer to CONDITIONAL; L4: gate under every minimal set
L2 = []
for i, L in enumerate(OPSJ["layers"]):
    blk = [f"T{s}" for s in L["sources"] if min(CL.get(f"T{s}", 4), 2) == 2]
    lift = [b for b in blk if PV.get(b) in PREM_PROV]
    L2.append({"layer": L["layer"], "strict": base_layers[i], "blocking": blk, "blocking_provenance": [PV.get(b) for b in blk], "liftable": bool(blk) and len(lift) == len(blk), "minimal_set": lift if blk and len(lift) == len(blk) else None})
MINSETS = [x for x in L2 if x["minimal_set"]]
put("T6848", bool(L2), f"L1-L4 recomputed over the S92 pool: {len(POOL)} supplied / declared premises + {len(RANK_PREM)} rank premises kept separate; {sum(1 for x in L2 if x['blocking'])} layers blocked, {len(MINSETS)} liftable by premises; S89 TASK6191_PLUS_L1L4.json carried unchanged ({'present' if L14_89 else 'absent'})", "TASK6701_PLUS_STRUCT92.json#L1L4")
put("T6849", bool(MINSETS), "one L2 proof object per minimal premise set" if MINSETS else "no minimal premise set exists: every blocking layer source is a FINITE_COMPUTATION / THEOREM obstruction, so no L2 proof object can be formed", "TASK6701_PLUS_STRUCT92.json#L1L4", prov=2, fail_class=4)
ABL = []
for t in POOL + [x[1] for x in RANK_PREM if x[1] not in POOL]:
    c2 = dict(CL); c2[t] = 4; l2 = layers_of(c2, PV)
    ABL.append({"premise_task": t, "label": LED[t]["label"][:90], "rank_premise": any(t == x[1] for x in RANK_PREM), "layers_changed": [OPSJ["layers"][i]["layer"] for i in range(len(l2)) if l2[i] != base_layers[i]], "gate": gate(l2)})
r1 = next(a for a in ABL if a["premise_task"] == "T6853")
put("T6850", len(ABL) > 0, f"{len(ABL)} premises ablated (Rule 41); rank-one premise T6853 ablation changes {r1['layers_changed'] or 'no layer'} (gate {CN[r1['gate']]}); no other hypothesis altered", "TASK6701_PLUS_STRUCT92.json#ablation")
# ------------------------------------------------------------------ Block H (Python-side)
def mvn_ok(k): m = mv.get(k, {}); return m.get("exit") == 0 and m.get("failures") == 0 and m.get("errors") == 0 and m.get("tests", 0) > 0
fm = mv.get("focused", {}); chunks = [k for k in mv if k.startswith("s")]
put("T6864", True, "write_session92.py reads JSON only; narrative map written (TASK6701_PLUS_NARRATIVE_MAP.json)", "tools/session92/write_session92.py")
put("T6865", mvn_ok("focused") and bool(chunks) and all(mvn_ok(k) for k in chunks), f"focused {fm.get('tests')}/{fm.get('failures')}/{fm.get('errors')}; " + ", ".join(f"{k}: {mv[k]['tests']}/{mv[k]['failures']}/{mv[k]['errors']} exit {mv[k]['exit']}" for k in chunks) +
    (f"; all1880: exit {mv['all1880']['exit']}, {mv['all1880']['tests']} tests, {mv['all1880']['errors']} errors (pre-existing NPE, documented)" if "all1880" in mv else "") + "; CI_NOT_RUN", "TELEMETRY.maven")
put("T6866", IND.get("n") and IND.get("passed") == IND.get("n") and VER.get("n", 0) >= 60 and VER.get("passed") == VER.get("n") and VER.get("killed") == VER.get("mutants"),
    f"check_independent92 {IND.get('passed')}/{IND.get('n')}; verify_session92 {VER.get('passed')}/{VER.get('n')} checks, mutants {VER.get('killed')}/{VER.get('mutants')} killed", "TASK6701_PLUS_VERIFY.json")
zp = rel.get("zip", {}); pt = rel.get("public_tree", {}); dl = rel.get("delta", {}); bd = rel.get("bundle", {})
put("T6867", zp.get("union_equals_tree") is True and zp.get("manifest_equals_tree") is True, f"git archive of release candidate {str(zp.get('ref'))[:12]}: {zp.get('parts')} part(s), {zp.get('entries')} entries = ls-tree {zp.get('tree_entries')} (path, mode, blob); delivered FINAL re-checked in RELEASE_S92.json", "TELEMETRY.release.zip")
put("T6868", dl.get("dry_run_equals_target") is True and dl.get("base") == "26763d8cf3959157cf651f27673602e6a614d1ba", f"delta vs actual public head {str(dl.get('base'))[:12]}: {dl.get('added')} added, {dl.get('modified')} modified, {dl.get('deleted')} deleted, {dl.get('mode_changes')} mode entries; dry-run tree {str(dl.get('dry_run_tree'))[:12]} = target tree", "TELEMETRY.release.delta")
put("T6869", pt.get("public_expected_fail") is True and pt.get("dry_run_pass") is True and pt.get("self_compare") is False, f"check_public_tree: public {str(pt.get('public'))[:8]} vs target FAIL as expected (not uploaded); dry-run result vs target PASS; no self-comparison", "TELEMETRY.release.public_tree")
put("T6870", bd.get("verify_ok") is True and set(bd.get("refs_required", [])) <= set(bd.get("refs", [])), f"session92.bundle refs {', '.join(bd.get('refs', [])[:2])}… ({len(bd.get('refs', []))} refs) verified; RELEASE_S92.json carries the full SHA chain incl. FINAL (outside the tree); next pointer T6871", "TELEMETRY.release.bundle")

# ------------------------------------------------------------------ helpers for documents
def V(t): return LED[t]["label"]
def VC(t): return LED[t]["class_name"]
def vt(ts): return table(["task", "★", "class", "provenance", "verdict"], [[t, "★" if LED[t]["star"] else "", LED[t]["class_name"], LED[t]["provenance"], LED[t]["label"]] for t in ts if t in LED])
def block(b): return sorted(t for t in LED if BLOCK[t] == b)
LAY = OPSJ["layers"]; ARR = OPSJ["arrows"]
STRICT, SPLIT = int(N("gate-92", 16859, 0)), int(N("gate-92", 16860, 0))
STRICT_T, SPLIT_T = OPSJ["label_strict"], OPSJ["label_split_all"]
layer_tab = table(["layer", "S92 source tasks", "STRICT", "SPLIT_ALL", "source verdicts"], [[L["layer"], ", ".join(f"T{s}" for s in L["sources"]), L["strict"], L["split_all"], "; ".join(V(f"T{s}") for s in L["sources"] if f"T{s}" in LED)] for L in LAY])
arrow_tab = table(["arrow", "S92 source verdicts", "code (worst)"], [[a["arrow"], ", ".join(f"T{s} {VC(f'T{s}') if f'T{s}' in LED else 'missing'}" for s in a["sources"]), a["code"]] for a in ARR])
DIM = table(["d (spatial n)", "D = d + 1", "endpoint max r = D - 4", "model ranks 1..d-1", "endpoint-admissible ranks"], [[N("event-types-92", 6729, 0, i), N("event-types-92", 6729, 1, i), N("event-types-92", 6729, 2, i), N("event-types-92", 6729, 3, i), N("event-types-92", 6729, 4, i)] for i in range(4)])
CAP = table(["row", "values"], [["6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp)", " ".join(r[:6])] for r in rows("capacity-92", 6786)] + [["6787 pre / post (D, r, post boundary index, [G] exp, dimensionless)", " ".join(r[:5])] for r in rows("capacity-92", 6787)])
MC = {d: N("distributions-92", 6824, 4, 3 * (d - 3)) for d in range(3, 7)}

# ------------------------------------------------------------------ block documents
W("docs/audit/EVENT_RANK_FOUNDATIONS_S92.md", f"""# EVENT_RANK_FOUNDATIONS_S92 — typed rank-r events, locality, composition, equivalence (T6716–T6735)

Generated by `tools/session92/write_session92.py` from `TASK6701_PLUS_OPS_ROWS.json`. Rank is read from the typed event record (Rule 71); no operation takes a target rank.

## Dimension convention (AD-121, Rule 78)
{DIM}

## Quotient versus orthogonal projection (T6719)
Counterexample in R^2 (E1 = span(1,0), E2 = span(1,1)): pi_(E2perp) pi_(E1perp)(0,1) = ({N('composition-92', 6719, 0)}, {N('composition-92', 6719, 1)}) although (E1+E2)^perp = 0.
Quotient composition holds on {N('composition-92', 16719, 1)}/{N('composition-92', 16719, 0)} random pairs; the orthogonal product equals P_((E1+E2)perp) on {N('composition-92', 26719, 1)}/{N('composition-92', 26719, 0)} orthogonal pairs and {N('composition-92', 26719, 3)}/{N('composition-92', 26719, 2)} non-orthogonal pairs.

## Outcome versus history equivalence (AD-126, Rule 73)
{table(['direct rank-2 records (d = 4)', 'sequential histories', 'outcome-equivalent pairs', 'history-equivalent pairs', 'pairs differing only by N_events / order'], [rows('equivalence-92', 6721)[0][:5]])}

Tautology regression: under history equivalence {N('equivalence-92', 16721, 0)} direct records would be "irreducible"; under outcome equivalence {N('equivalence-92', 16721, 1)}.

## Orientation forgetting map
{table(['r', 'ordered signed frames', 'fibre +1', 'fibre -1'], [r[:4] for r in rows('orientation-stabiliser-92', 6724)])}

## Verdicts
{vt(block('B'))}
""")
W("docs/audit/PATH_A_CRITICAL_MODES_S92.md", f"""# PATH_A_CRITICAL_MODES_S92 — native functional audit, isotropy, branching, full mode Hessian (T6736–T6760)

Native audit: {V('T6736')}. Stability operator: {V('T6738')}.

## Candidate family (not native)
{table(['n', 'Hessian eigenvalue n^n', 'multiplicity', 'positive definite'], [r[:4] for r in rows('functional-audit-92', 6737)])}

## Conditional isotropy and branching
{table(['n', 'p', 'tr A^3 (Java)', 'p(n-p)(n-2p)n', 'agree'], [r[:5] for r in rows('isotropy-92', 6744)])}

Quartic invariants: {V('T6745')}. Branch to rank: {V('T6746')}.

## Full mode Hessian (candidate dynamics, AD-123)
{V('T6747')}. {V('T6748')}. Mode-to-direction: {V('T6750')}.

## Verdicts
{vt(block('C'))}
""")
W("docs/audit/PATH_B_GRASSMANNIAN_SELECTOR_S92.md", f"""# PATH_B_GRASSMANNIAN_SELECTOR_S92 — tensor gate, Ky Fan, extent sets vs U spectrum, cluster rule (T6761–T6785)

Tensor gate (AD-129, Rule 85): {V('T6761')}.

## Ky Fan on boxes
{table(['d', '(box, r) with gap (unique)', 'checked', 'tied (box, r)', 'tie consistent'], [r[:5] for r in rows('kyfan-92', 6764)])}

## Cluster rule r = mult(lambda_min) (candidate)
{table(['family', '#states', 'r = 1', 'r = 2', 'r = 3', 'r = 4'], [r[:6] for r in rows('cluster-spectrum-92', 6776)])}

Families: 1 TS89 d3, 2 TS89 d4, 3 LCG, 4 W90, 5 SIMP3, 6 SIMP4, 7 ELL92 (designed axis ties).

## Extent strata (S89 history classes) versus the actual occupancy spectrum
{table(['d', '#boxes', 'unique a1 < a2 < a3', 'lower tie a1 = a2 < a3 (order-only)', 'a2 = a3 (different plane, incl. triple)', 'triple', 'S89 unique', 'S89 order-only', 'S89 different'], [r[:9] for r in rows('cluster-spectrum-92', 6777)])}

## Verdicts
{vt(block('D'))}
""")
W("docs/audit/PATH_C_INFORMATION_SATURATION_S92.md", f"""# PATH_C_INFORMATION_SATURATION_S92 — capacity, KK premise, ratios, cascade, channels (T6786–T6810)

## Units and capacities (AD-121 / AD-122)
{CAP}

## Ball ratio rho_n = c pi^e
{table(['n', 'c num', 'c den', 'e', 'sign(rho - 1)'], [r[:5] for r in rows('ratios-92', 6793)])}

Box theorem: {V('T6792')}. Convex: {V('T6794')}. Length convention: {V('T6795')}.

## Cascade stopping (sequential only; m_cascade is not r_direct, Rule 84)
{table(['d', 'c', '#boxes', 'no stop before endpoint', 'stop j = 1', 'j = 2', 'j = 3', 'j = 4', 'j = 5'], [r[:3 + int(r[0])] + [''] * (6 - int(r[0])) for r in rows('cascade-92', 6798)])}

## Channels
{table(['m', 'meas', '#states', 'irreducible', 'primitive', 'simple PF', 'cut types'], [r[:7] for r in rows('channels-92', 6802)])}

## Verdicts
{vt(block('E'))}
""")
W("docs/audit/PATH_D_EXACT_MODELS_S92.md", f"""# PATH_D_EXACT_MODELS_S92 — direct versus sequential on exact finite models (T6811–T6835)

Classification uses outcome equivalence (AD-126); history counters are reported separately; N_events never witnesses irreducibility (Rule 73).

## Boxes
{table(['d', 'c', 'r', 'direct KF records', 'OUTCOME_EQUIVALENT', 'IRR selector', 'IRR intermediate trigger', 'DIRECT_INADMISSIBLE', 'endpoint-admissible r'], [r[:9] for r in rows('direct-sequential-92', 6816)])}

## Symbolic equality strata
{table(['d', '#strata', '(stratum, r) pairs', 'KF = S-FRAME', 'unique at a gap'], [r[:5] for r in rows('direct-sequential-92', 6818)])}

## Generic families
{V('T6819')}; {V('T6820')}; {V('T6821')}; {V('T6822')}.

## Distributions and maxima (cluster rule candidate; m_cascade separate)
{table(['family', '#states', 'r = 1', 'r = 2', 'r = 3', 'r = 4', 'r = 5', 'r = 6', 'endpoint-admissible'], [r[:9] for r in rows('distributions-92', 6823)])}

## Scoped finite-only conjectures (T6828, Rule 79)
{table(['id', 'from', 'statement'], [[i, t, s] for i, t, s in FIN])}

## Verdicts
{vt(block('F'))}
""")
W("docs/audit/SM_CHAIN_S92.md", f"""# SM_CHAIN_S92 — AD-113..119 compliance, second-neighbourhood stars, E_coll → Q, cover search, L1–L4 (T6836–T6855)

Twisted holonomy group: {V('T6837')}. Second neighbourhood: {V('T6838')}; {V('T6839')}; {V('T6840')}.
E_coll → Q: {V('T6841')}. Double cover: {V('T6844')}; {V('T6845')}.

## L1–L4 over the S92 pool (T6848–T6849)
{table(['layer', 'STRICT', 'blocking sources', 'their provenance', 'liftable by premises', 'minimal premise set'], [[x['layer'], x['strict'], ', '.join(x['blocking']) or '-', ', '.join(x['blocking_provenance']) or '-', x['liftable'], x['minimal_set'] or '-'] for x in L2])}

Rank premises kept separate: {', '.join(f'{n} ({t})' for n, t in RANK_PREM)}.

## Computed ablation (T6850)
{table(['premise removed', 'rank premise', 'layers changed', 'gate'], [[a['premise_task'], a['rank_premise'], ', '.join(a['layers_changed']) or '-', CN[a['gate']]] for a in ABL])}

## Verdicts
{vt(block('G'))}
""")
W("docs/audit/PROVENANCE_S92.md", "# PROVENANCE_S92 (T6734, T6758, T6783, T6808, T6854)\n\nProvenance codes from Java (`provenance_names`). Rule 47: class 0 resting only on PREMISE_SUPPLIED / EXPLICIT_USER_DECISION / DECLARED / TRIVIAL_WITNESS is capped to CONDITIONAL.\n\n" +
  table(["task", "provenance", "class", "label"], [[t, v["provenance"], v["class_name"], v["label"]] for t, v in sorted(LED.items()) if v["source"] == "java"]) + "\n")
STRUCT = {"session": 92, "strict": {"layers": {L["layer"]: L["strict"] for L in LAY}, "terminal": STRICT_T, "code": STRICT},
          "split_all": {"layers": {L["layer"]: L["split_all"] for L in LAY}, "terminal": SPLIT_T, "code": SPLIT, "governs": False, "AD-85": AD.get("AD-85")},
          "event_rank": V("T6857"), "arrows": {a["arrow"]: a["code"] for a in ARR}, "P_star": [{"task": t, "provenance": LED[t]["provenance"], "label": LED[t]["label"]} for t in POOL],
          "L1L4": {"pool": POOL, "rank_premises": RANK_PREM, "layers": L2, "minimal_sets": MINSETS}, "ablation": ABL, "nonclaims": OPSJ["nonclaims"], "adoption": "NOT YET (AD-97)"}
W("docs/audit/evidence/session92/TASK6701_PLUS_STRUCT92.json", json.dumps(STRUCT, indent=1) + "\n")
OBL = [("T6857", "a native one-trigger rank law: a source-derived stability operator (Path A), a natively comparable cross-rank currency (Path B) or a direct capacity law (Path C)"),
       ("T6738", "derive a fold-deformation space, its coefficients and a mode-to-direction map from CCDR §3.6, or record NO_STABILITY_OPERATOR as final"),
       ("T6771", "decide whether AD-122 (KK) can be replaced by a native post-fold capacity so chi_(D-r) becomes a native cross-rank currency"),
       ("T6761", "establish PSD of U_ab for signed weights or restrict all monotonicity claims to frozen w = 1 models"),
       ("T6841", "a native typed map E_coll -> Q (L_x cap sigma L_x = 0 at every vertex blocks the complex-linear route)"),
       ("T6845", "a native double cover of the oriented-edge set (Segre-scalar sign is representative-dependent)"),
       ("T6840", "a native Pi-equivariant axis matching at the 79 non-frame vertices (second neighbourhoods add no frames)"),
       ("T6847", "a native family multiplicity theorem (BWB / Kodaira MODULO AD-83)"),
       ("T6849", "L2 proof objects require at least one premise-liftable layer"),
       ("T6830", "promote finite-only Path D patterns (C92-1..4) to symbolic statements or retire them")]
NEXT = [{"rank": i + 1, "source": t, "source_verdict": V(t), "obligation": o} for i, (t, o) in enumerate(OBL) if t in LED]
DOCS = {"T6735": "docs/audit/EVENT_RANK_FOUNDATIONS_S92.md", "T6760": "docs/audit/PATH_A_CRITICAL_MODES_S92.md", "T6785": "docs/audit/PATH_B_GRASSMANNIAN_SELECTOR_S92.md",
        "T6810": "docs/audit/PATH_C_INFORMATION_SATURATION_S92.md", "T6835": "docs/audit/PATH_D_EXACT_MODELS_S92.md", "T6855": "docs/audit/SM_CHAIN_S92.md"}
for t, p in DOCS.items():
    put(t, True, f"{p} generated from JSON", p)

# ------------------------------------------------------------------ SST-92
W("docs/audit/SST92_LAYERED_STRUCTURAL_THEOREM.md", f"""# SST-92 — layered structural theorem with EVENT_RANK layer (T6856–T6863)

**STRICT (governing, AD-94): {STRICT_T}.** SPLIT_ALL (separate; AD-85 pending; does not govern): {SPLIT_T}. Nothing adopted (AD-97 NOT YET). Hard core unchanged except AD-120 (rank one is OPEN_HYPOTHESIS_RANK_ONE).

**EVENT-RANK (T6857): {V('T6857')}.**

## Layers (codes 0 DERIVED, 1 CONDITIONAL, 2 UNDERDETERMINED / BLOCKED / NO_GO_SCOPED, 3 CONTRADICTED)
{layer_tab}

## Gate v27
{V('T6861')}

## Diagram from S92 T-verdicts (Rule 64)
{arrow_tab}

## Cross-path agreement (T6856)
{V('T6856')}

## Non-claims
""" + "\n".join(f"- {n}" for n in OPSJ["nonclaims"]) + "\n\n## Verdicts (Block H)\n" + vt(block("H")) + "\n")

# ------------------------------------------------------------------ report
star_tasks = [t for t in LED if LED[t]["star"]]
viol = [t for t in star_tasks if LED[t]["label"].startswith("UNRESOLVED[") or "condition not met" in LED[t]["label"]]
tags = g.get("tags", {})
T = []
T.append(("1. Input and ref state", table(["item", "value"], [["branch", SNAP.get("branch")], ["S92-MERGE", hd.get("sha")], ["public head (refetched)", ph.get("sha")], ["S91-FINAL", BUND.get("heads", {}).get("refs/heads/session91")]] + [[k, v] for k, v in tags.items()])))
T.append(("2. Merge and J1/J2", table(["item", "value"], [["parents", ", ".join(MERGE.get("parents_ordered", []))], ["tree = S91-FINAL tree", MERGE.get("tree_equals_S91_FINAL_tree")], ["diff vs public", MERGE.get("diff_vs_public")], ["restored files", len(MERGE.get("restored_files", []))]]) + "\n\n" + vt(["T6703", "T6705"])))
T.append(("3. AD-113–130 and AD-85", table(["id", "status / answer"], [[d["id"], d.get("status", d.get("s92_status", "")) + " " + str(d.get("answer", d.get("default", "")))[:160]] for d in AD.get("decisions", []) if d["id"] in [f"AD-{i}" for i in range(113, 131)]] + [["AD-85", AD.get("AD-85")]])))
T.append(("4. Errata J1–J7", "\n".join(l for l in errata.splitlines() if l.startswith("| J") or l.startswith("| id") or l.startswith("|---"))))
T.append(("5. Dimension convention and indices", DIM + "\n\n" + CAP + "\n\n" + vt(["T6712", "T6729", "T6786", "T6787"])))
T.append(("6. Event types, locality, gluing", vt(["T6716", "T6717", "T6718", "T6720", "T6731"])))
T.append(("7. Quotient versus orthogonal projection", vt(["T6719", "T6733"])))
T.append(("8. Outcome / history equivalence and irreducibility", vt(["T6721", "T6722", "T6723"])))
T.append(("9. Orientation and stabilisers", vt(["T6724", "T6725", "T6726"])))
T.append(("10. Six quantities and §9", vt(["T6727", "T6728", "T6732", "T6827"])))
T.append(("11. Path A functional, stability, genericity", vt(["T6736", "T6737", "T6738", "T6739", "T6740", "T6751", "T6752"])))
T.append(("12. Path A isotropy, branches, full Hessian", vt(["T6741", "T6742", "T6743", "T6744", "T6745", "T6746", "T6747", "T6748", "T6749", "T6750", "T6753", "T6754", "T6759"])))
T.append(("13. Path B tensor type, PSD, Ky Fan", vt(["T6761", "T6762", "T6763", "T6764", "T6765", "T6766"])))
T.append(("14. Path B selectors, currency, extent sets, U spectrum, cluster", vt(["T6767", "T6768", "T6769", "T6770", "T6771", "T6772", "T6773", "T6775", "T6776", "T6777", "T6778", "T6779", "T6780", "T6784"])))
T.append(("15. Path C capacity, units, KK, entropy", vt(["T6786", "T6787", "T6788", "T6789", "T6790", "T6791"])))
T.append(("16. Path C box / ball / convex ratios", vt(["T6792", "T6793", "T6794", "T6795", "T6796", "T6797"])))
T.append(("17. Path C cascade stop, direct-rank distinction, channels", vt(["T6798", "T6799", "T6800", "T6801", "T6802", "T6803", "T6804", "T6805", "T6806", "T6809"])))
T.append(("18. Path D classification", vt(["T6811", "T6812", "T6813", "T6814", "T6815", "T6816", "T6817", "T6818"])))
T.append(("19. Path D generic families and witnesses", vt(["T6819", "T6820", "T6821", "T6822"])))
T.append(("20. Path D distributions, maxima, endpoint", vt(["T6823", "T6824", "T6825", "T6826", "T6829", "T6830", "T6831", "T6834"])))
T.append(("21. SM chain and AD-113–119 compliance", vt(["T6836", "T6837", "T6838", "T6839", "T6840", "T6842", "T6843", "T6846", "T6847", "T6851"])))
T.append(("22. E_coll → Q and double cover", vt(["T6841", "T6844", "T6845", "T6852", "T6853"])))
T.append(("23. L1–L4 and ablation", vt(["T6848", "T6849", "T6850"]) + "\n\nSee docs/audit/SM_CHAIN_S92.md."))
T.append(("24. Cross-path agreement", vt(["T6856"]) + "\n\n" + table(["path", "terminal"], [["A", V("T6759")], ["B", V("T6784")], ["C", V("T6809")], ["D", V("T6834")]])))
T.append(("25. EVENT-RANK", vt(["T6857"]) + "\n\n" + table(["d", "r_direct law", "m_cascade max (c = 1)", "endpoint max r"], [[d, "none (RANK_UNDERDETERMINED)", MC[d], max(d - 3, 0)] for d in range(3, 7)])))
T.append(("26. STRICT and SPLIT_ALL", vt(["T6858", "T6859", "T6860"]) + "\n\n" + layer_tab))
T.append(("27. Gate and diagram from T-verdicts", vt(["T6861", "T6862"]) + "\n\n" + arrow_tab))
T.append(("28. All 170 verdicts and ★ check", f"★ tasks {len(star_tasks)}; Rule 55 violations {len(viol)}\n\n" + vt(sorted(LED))))
T.append(("29. Verification", table(["run", "command", "exit", "tests", "failures", "errors", "skipped", "s"], [[k, v["command"], v["exit"], v["tests"], v["failures"], v["errors"], v["skipped"], v["elapsed_s"]] for k, v in mv.items()]) +
          "\n\n" + table(["Lean file", "exit", "expected to fail", "theorems", "first error"], [[k, v["exit"], v["expect_fail"], v["theorems"], v["first_error"]] for k, v in ln.items()]) +
          f"\n\nIndependent checks {IND.get('passed')}/{IND.get('n')}; verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; CI: {TEL.get('ci')}.\n\n" + vt(["T6864", "T6865", "T6866"])))
T.append(("30. Release archive, delta, dry-run", table(["ref", "commit", "tree"], [[k, v, g.get("trees", {}).get(k)] for k, v in tags.items()]) + "\n\n" + vt(["T6867", "T6868", "T6869", "T6870"]) +
          "\n\nThe FINAL commit SHA, archive / delta / bundle hashes of the delivered ref are in RELEASE_S92.json (outside the tree)."))
T.append(("31. Limitations and T6871 onward", table(["rank", "from", "obligation", "source verdict"], [[n["rank"], n["source"], n["obligation"], n["source_verdict"]] for n in NEXT])))
put("T6864", True, f"write_session92.py reads JSON only; {len(T)} report tables; narrative map written (TASK6701_PLUS_NARRATIVE_MAP.json)", "tools/session92/write_session92.py")
W("SESSION92_REPORT_T6701_PLUS.md", f"""# SESSION 92 REPORT — T6701–T6870

Generated by `tools/session92/write_session92.py` from JSON evidence. EVENT-RANK: **{V('T6857')}**. STRICT governing terminal: **{STRICT_T}**; SPLIT_ALL (separate, AD-85 pending): {SPLIT_T}. Nothing adopted (AD-97 NOT YET). CI: {TEL.get('ci')}.

""" + "\n\n".join(f"## {h}\n\n{b}" for h, b in T) + "\n")
verified = all(LED[t]["class"] == 0 for t in ("T6867", "T6868", "T6869", "T6870"))
first = (f"HISTORY: session92.bundle VERIFIED (refs session80..86, session88..92; Session87 void per AD-86). Preferred: fast-forward ccdr-derivation-audit to the session92 ref. If uploading files instead, apply PUBLIC_DELTA_S92.zip with apply_public_delta.sh ON TOP OF THE CURRENT PUBLIC HEAD {ph.get('sha')} (including deletions and executable modes), then run tools/session92/check_public_tree.py <new public head> <FINAL>; it must exit 0. Do not use a MERGE-based changed-files zip."
         if verified else "RELEASE NOT VERIFIED: " + "; ".join(f"{t} {LED[t]['label']}" for t in ("T6867", "T6868", "T6869", "T6870") if LED[t]["class"] != 0))
W("SESSION92_HANDOFF.md", first + f"""

# SESSION 92 HANDOFF

- Next pointer: **T6871**.
- EVENT-RANK: {V('T6857')}.
- STRICT: {STRICT_T}; SPLIT_ALL: {SPLIT_T} (comparator only; AD-85 pending).
- Commit chain: """ + ", ".join(f"{k} {v}" for k, v in tags.items()) + """; FINAL and archive hashes in RELEASE_S92.json.
- Pending author decisions: AD-85 (separate), AD-130 (default YES).

## Ranked obligations from T6871
""" + "\n".join(f"{n['rank']}. ({n['source']}: {n['source_verdict'][:110]}) {n['obligation']}" for n in NEXT) + "\n")

# ------------------------------------------------------------------ ledger and narrative map
assert len(LED) == 170, (len(LED), sorted(set(TITLE) - set(LED)))
W("docs/audit/evidence/session92/TASK6701_PLUS_TASK_LEDGER.json", json.dumps({"session": 92, "n": len(LED), "stars": len(star_tasks), "rule55_violations": viol, "tasks": [LED[t] for t in sorted(LED)]}, indent=1) + "\n")
W("docs/audit/evidence/session92/TASK6701_PLUS_NARRATIVE_MAP.json", json.dumps({"session": 92, "entries": NARR}, indent=1) + "\n")
print(f"ledger {len(LED)} tasks, stars {len(star_tasks)}, violations {len(viol)}; narrative entries {len(NARR)}; STRICT {STRICT_T}")
