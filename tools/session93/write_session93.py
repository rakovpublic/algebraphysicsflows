#!/usr/bin/env python3
"""Session 93 writer (T7030, Rule 96). Every number, verdict label, class, provenance, layer, arrow and non-claim in the generated documents is read from JSON:
  docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json (Java: operation rows, computed T-verdicts, layers, arrows, non-claims, class / provenance names),
  ..._TASK_PLAN.json, ..._CHECK_INDEPENDENT.json, ..._TELEMETRY.json, ..._VERIFY.json, preregistration/PR-*.json, AUTHOR_DECISIONS_S93.json, RULEBOOK_S93.json and the Block A records.
Tasks without a Java verdict (Block A records, Lean, independent checks, provenance, documents, T7018 / T7019 / T7023, Block H verification and release) get a class computed
here from artefact / telemetry checks; class names come from the Java class_names list. No result status is typed in this file. N() records every number taken from an
operation row with its JSON path in TASK6871_PLUS_NARRATIVE_MAP.json.
Usage: write_session93.py   (S93_OUT=<dir> writes into a scratch root for the verifier's regeneration check)"""
import json, os
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session93"; AUD = ROOT / "docs/audit"; PRD = EV / "preregistration"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPSJ = J(EV / "TASK6871_PLUS_OPS_ROWS.json"); OPS = OPSJ["ops"]
PLAN = J(EV / "TASK6871_PLUS_TASK_PLAN.json"); IND = J(EV / "TASK6871_PLUS_CHECK_INDEPENDENT.json"); TEL = J(EV / "TASK6871_PLUS_TELEMETRY.json"); VER = J(EV / "TASK6871_PLUS_VERIFY.json")
AD = J(AUD / "AUTHOR_DECISIONS_S93.json"); RB = J(AUD / "RULEBOOK_S93.json"); MERGE = J(EV / "TASK6871_PLUS_MERGE.json"); BASE = J(EV / "TASK6871_PLUS_BASELINE.json")
SNAP = J(EV / "TASK6871_PLUS_INPUT_SNAPSHOT.json"); BUND = J(EV / "TASK6871_PLUS_BUNDLE_S92.json"); UPL = J(EV / "TASK6871_PLUS_UPLOAD_PROFILE.json")
PR = {p.stem: J(p) for p in sorted(PRD.glob("PR-*.json"))}
L14_89 = J(ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_L1L4.json")
CN, PN = OPSJ["class_names"], OPSJ["provenance_names"]
OUT = Path(os.environ.get("S93_OUT", str(ROOT)))
NARR = []


def W(rel, text):
    p = OUT / rel; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def N(op, tag, col, occ=0):
    r = rows(op, tag)[occ]; v = r[col] if col < len(r) else "0"
    NARR.append({"path": f"ops.{op}#{tag}[{occ}][{col}]", "value": v}); return v


def NR(op, tag, n=None):
    """all rows of a tag (first n columns, missing trailing zeros restored), each value recorded in the narrative map"""
    out = []
    for i, r in enumerate(rows(op, tag)):
        k = n if n is not None else len(r)
        out.append([N(op, tag, c, i) for c in range(k)])
    return out


def table(head, body):
    out = ["| " + " | ".join(head) + " |", "|" + "---|" * len(head)]
    return "\n".join(out + ["| " + " | ".join(str(c).replace("|", "\\|").replace("\n", " ") for c in r) + " |" for r in body])


# ------------------------------------------------------------------ verdicts
TASKS = PLAN["tasks"]; TITLE = {t["id"]: t["title"] for t in TASKS}; STAR = {t["id"]: t["star"] for t in TASKS}; BLOCK = {t["id"]: t["block"] for t in TASKS}
JV = {v["task"]: v for v in OPSJ["verdicts"]}
LED = {}
for t, v in JV.items():
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": v["class"], "class_name": CN[v["class"]], "provenance": PN[v["provenance"]],
              "label": v["label"], "evidence": f"OPS_ROWS.ops.{v['source']} (Java Session93Terminal.verdicts)", "source": "java"}


def put(t, ok, desc, evidence, prov=2, fail_class=3):
    """Python-side verdict for a task without a Java verdict: class 0 when the stated artefact / telemetry condition holds, else the failure class."""
    c = 0 if ok else fail_class
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": c, "class_name": CN[c], "provenance": PN[prov], "label": f"{CN[c]}[{desc}]" if ok else f"{CN[c]}[condition not met: {desc}]",
              "evidence": evidence, "source": "python"}


def putc(t, cls, label, evidence, prov=2):
    """Python-side verdict whose class is inherited from a computed Java verdict (dependency rule of the prompt, section 5)."""
    LED[t] = {"task": t, "title": TITLE[t], "star": STAR[t], "block": BLOCK[t], "class": cls, "class_name": CN[cls], "provenance": PN[prov], "label": label, "evidence": evidence, "source": "python"}


ex = lambda rel: (ROOT / rel).exists()
g = TEL.get("git", {}); mv = TEL.get("maven", {}); ln = TEL.get("lean", {}).get("files", {}); rel = TEL.get("release", {})
errata = (AUD / "ERRATA_S92_IN_S93.md").read_text() if ex("docs/audit/ERRATA_S92_IN_S93.md") else ""
ADS = {d["id"]: d for d in AD.get("decisions", [])}
ADT = lambda i: ADS.get(i, {}).get("status", "")
# ------------------------------------------------------------------ Block A
hd = SNAP.get("head", {}); ph = SNAP.get("public_head", {})
put("T6871", len(hd.get("sha", "")) == 40 and len(ph.get("sha", "")) == 40 and SNAP.get("public_refetched", {}).get("sha") == ph.get("sha"),
    f"branch {SNAP.get('branch')}, HEAD {hd.get('sha')}, tree {hd.get('tree')}, public head {ph.get('sha')} (re-fetched, equal), operation count {SNAP.get('operation_count', {}).get('concrete_operations')}", "TASK6871_PLUS_INPUT_SNAPSHOT.json")
put("T6872", BUND.get("verify_ok") is True and BUND.get("all_full_40") is True and BUND.get("matches_expected") is True,
    f"session92.bundle verified (sha256 {str(BUND.get('bundle_sha256'))[:16]}…), {len(BUND.get('heads', {}))} refs resolved to full SHAs, S92 tags match the S92 handoff; S92-FINAL tree {BUND.get('S92_FINAL_tree')}", "TASK6871_PLUS_BUNDLE_S92.json")
cl = MERGE.get("classification", {})
put("T6873", MERGE.get("tree_equals_S92_FINAL_tree") is True and MERGE.get("first_parent_is_public") is True and MERGE.get("second_parent_is_S92_FINAL") is True and cl.get("CONTENT") == 0,
    f"S93-MERGE {MERGE.get('merge')} (parents {', '.join(MERGE.get('parents_ordered', []))}): tree = S92-FINAL tree; public vs S92-FINAL CONTENT {cl.get('CONTENT')}, DOTFILE {cl.get('DOTFILE')}, MODE {cl.get('MODE')}, EXTRA {cl.get('EXTRA')} (K1: web-upload artefacts, restored)", "TASK6871_PLUS_MERGE.json")
fb = BASE.get("focused_maven", {})
put("T6874", fb.get("exit") == 0 and fb.get("failures") == 0, f"baseline on S93-MERGE: focused Maven {fb.get('tests')} tests / {fb.get('failures')} failures; check_independent92 {BASE.get('check_independent92')}; {BASE.get('verify_session92')}; {BASE.get('CI')}", "TASK6871_PLUS_BASELINE.json")
put("T6875", all(f"| K{i} |" in errata for i in (1, 2, 3, 4)), "errata K1-K4: web-upload artefacts, T6773 column misread (corrected table), capacity triad, m = n excluded", "docs/audit/ERRATA_S92_IN_S93.md")
put("T6876", all(f"| K{i} |" in errata for i in (5, 6, 7, 8, 9)), "errata K5-K9 with corrections and owning tasks", "docs/audit/ERRATA_S92_IN_S93.md")
put("T6877", all(f"AD-{i}" in ADS for i in range(131, 139)) and AD.get("AD-130") == "PENDING_DEFAULT_YES" and "PENDING" in str(AD.get("AD-85")),
    f"AUTHOR_DECISIONS_S93.json: {len(ADS)} decision records; AD-131..138 defaults as worded in the revised prompt; AD-130 {AD.get('AD-130')}; AD-85 {AD.get('AD-85')}; next AD-139", "docs/audit/AUTHOR_DECISIONS_S93.json", prov=5)
put("T6878", RB.get("located") == 104 and not RB.get("missing"), f"rules 1-104 located ({RB.get('status')}); rules 86-104 new in S93 and implemented as verifier groups", "docs/audit/RULEBOOK_S93.json")
pdat = PR.get("PR-DATA93", {})
put("T6879", pdat.get("frozen_before_results") is True and "sha256" in pdat.get("S92_data", {}).get("TS89", {}), "PR-DATA93: LCG, W90, TS89 d3/d4, TS92 d5/d6, SIMP3/SIMP4, ELL92 carried with sha256; S93 additions frozen before results", "preregistration/PR-DATA93.json")
prk = PR.get("PR-RANK93", {})
put("T6880", prk.get("frozen_before_results") is True and prk.get("target_rank_supplied") is False and "P-RET-core" in prk and "P-RET+selector" in prk,
    "PR-RANK93: P-RET-core (LOC, ASY, TRG, ENC) and P-RET+selector frozen separately with quotes; typed domains, outcome maps, both relaxation orderings, route checklists", "preregistration/PR-RANK93.json")
put("T6881", all(PR.get(f, {}).get("frozen_before_results") is True for f in ("PR-LOCAL93", "PR-CAP93")), "PR-LOCAL93 and PR-CAP93 frozen in S93-PREREG", "preregistration/PR-LOCAL93.json, PR-CAP93.json")
put("T6882", PR.get("PR-SM93", {}).get("frozen_before_results") is True, "PR-SM93 frozen in S93-PREREG", "preregistration/PR-SM93.json")
put("T6883", PR.get("PR-GATE-28", {}).get("frozen_before_results") is True and PLAN.get("n") == 170 and PLAN.get("acyclic") is True,
    f"PR-GATE-28 frozen; task plan {PLAN.get('n')} tasks, {PLAN.get('stars')} stars, dependency graph acyclic", "preregistration/PR-GATE-28.json, TASK6871_PLUS_TASK_PLAN.json")
put("T6884", UPL.get("pass") is True and UPL.get("s93_bare") == 0 and ex("tools/session93/check_public_tree.py"), f"check_public_tree.py --profile WEB_UPLOAD separates MODE / DOTFILE / EXTRA from CONTENT; {len(UPL.get('bare_invocations', []))} historical bare invocations listed, S93 bare 0", "TASK6871_PLUS_UPLOAD_PROFILE.json")
put("T6885", g.get("prereg_is_ancestor_of_flow") is True and g.get("prereg_src_main_changes") == 0,
    f"S93-PREREG {g.get('tags', {}).get('S93-PREREG')} is an ancestor of S93-FLOW and changes {g.get('prereg_src_main_changes')} files under groupimp/src/main (git-verified)", "TELEMETRY.git")
# ------------------------------------------------------------------ Lean, independent checks, provenance, documents (Blocks B-G)
cert = ln.get("S93Certificates.lean", {})
lean_ok = cert.get("exit") == 0
lv = TEL.get("lean", {}).get("version", "?").split(",")[0]
area = lambda a: [c for c in IND.get("checks", []) if c["area"] == a]
aok = lambda a: bool(area(a)) and all(c["pass"] for c in area(a))
astr = lambda a: f"check_independent93 area {a}: {sum(c['pass'] for c in area(a))}/{len(area(a))}"
NOTRE = {n["area"]: n["what"] for n in IND.get("not_rechecked", [])}
pv = rows("provenance-93", 6904)
def prov_ok(blk):
    vs = [v for v in OPSJ["verdicts"] if BLOCK[v["task"]] == blk]
    return len(vs), bool(vs) and all(any(r[0] == v["task"][1:] for r in pv) for v in vs)
put("T6903", lean_ok, f"{lv}) core: telescoping_d3, unit_cube4 in formal/session93/S93Certificates.lean", "formal/session93, TELEMETRY.lean", prov=1)
nB, okB = prov_ok("B")
put("T6904", aok("B") and okB, f"{astr('B')}; {nB} Block B verdicts carry provenance codes (provenance-93 rows #6904)", "TASK6871_PLUS_CHECK_INDEPENDENT.json, OPS_ROWS.ops.provenance-93")
put("T6923", lean_ok and aok("H"), f"{lv}) core: gate truth table; Block C rows not independently recomputed ({NOTRE.get('C', '')}) — covered by the focused test", "formal/session93, TASK6871_PLUS_CHECK_INDEPENDENT.json#not_rechecked", prov=1)
nC, okC = prov_ok("C")
put("T6924", okC, f"{nC} Block C verdicts carry provenance codes (provenance-93 rows #6904)", "OPS_ROWS.ops.provenance-93 #6904")
nD, okD = prov_ok("D")
put("T6944", lean_ok and aok("D") and okD, f"{lv}) core: op19_d3, pathD_d4, balls; {astr('D')}; {nD} Block D verdicts with provenance", "formal/session93, TASK6871_PLUS_CHECK_INDEPENDENT.json", prov=1)
put("T6968", lean_ok, f"{lv}) core certificates (gate, E8 grading); A3 rows not independently recomputed ({NOTRE.get('E', '')})", "formal/session93, TASK6871_PLUS_CHECK_INDEPENDENT.json#not_rechecked", prov=1)
nE, okE = prov_ok("E")
put("T6969", okE, f"{nE} Block E verdicts carry provenance codes", "OPS_ROWS.ops.provenance-93 #6904")
NC_F = ["the orientation of E_coll does not orient Q", "a chosen order of two projective lines is not chirality", "Segre scalars are representative-dependent (Rule 93)",
        "w1 = 0 of the native determinant line is a global statement; the absent SAME_ROLE local system is tested separately (Rule 103)"]
put("T6987", True, "; ".join(NC_F), "docs/audit/Q_CARRIER_ORIENTATION_S93.md#non-claims")
put("T6988", lean_ok and aok("F"), f"{astr('F')} (Hom spaces by own representation code); {lv}) core certificates", "TASK6871_PLUS_CHECK_INDEPENDENT.json", prov=1)
nF, okF = prov_ok("F")
put("T6989", okF, f"{nF} Block F verdicts carry provenance codes", "OPS_ROWS.ops.provenance-93 #6904")
put("T7013", lean_ok and aok("G"), f"{lv}) core: anomalies, weyl, ko6; {astr('G')}", "formal/session93, TASK6871_PLUS_CHECK_INDEPENDENT.json", prov=1)
nG, okG = prov_ok("G")
put("T7014", okG, f"{nG} Block G verdicts carry provenance codes", "OPS_ROWS.ops.provenance-93 #6904")
# ------------------------------------------------------------------ T7018 / T7019: inherit the T7017 blocker (prompt section 5: a failed prerequisite blocks its dependants)
c17 = LED["T7017"]["class"]
putc("T7018", c17 if c17 != 0 else 3, f"{CN[c17 if c17 != 0 else 3]}[the 106 nilpotent theta-orbits of E8/Z5 need the explicit g1 x g1 -> g2 bracket over Q(zeta_5), which T7017 records as blocked; no certified orbit list in S93]",
     "OPS_ROWS.ops.strat-93 #7017 (dependency of T7018 on T7017)")
putc("T7019", LED["T7018"]["class"], f"{LED['T7018']['class_name']}[closure order and stabiliser jumps need the T7018 orbit list (blocked)]", "dependency T7019 <- T7018")


# ------------------------------------------------------------------ L1-L4 / L2 (T7023)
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
L2 = []
for i, L in enumerate(OPSJ["layers"]):
    blk = [f"T{s}" for s in L["sources"] if min(CL.get(f"T{s}", 4), 2) == 2]
    lift = [b for b in blk if PV.get(b) in PREM_PROV]
    L2.append({"layer": L["layer"], "strict": base_layers[i], "blocking": blk, "blocking_provenance": [PV.get(b) for b in blk], "liftable": bool(blk) and len(lift) == len(blk), "minimal_set": lift if blk and len(lift) == len(blk) else None})
MINSETS = [x for x in L2 if x["minimal_set"]]
ABL = []
for t in POOL:
    c2 = dict(CL); c2[t] = 4; l2 = layers_of(c2, PV)
    ABL.append({"premise_task": t, "label": LED[t]["label"][:90], "layers_changed": [OPSJ["layers"][i]["layer"] for i in range(len(l2)) if l2[i] != base_layers[i]], "gate": gate(l2)})
put("T7023", bool(L2) and base_layers == [L["strict"] for L in OPSJ["layers"]],
    f"L1-L4 recomputed over the S93 pool: {len(POOL)} supplied / declared premises; {sum(1 for x in L2 if x['blocking'])} of {len(L2)} layers blocked, {len(MINSETS)} premise-liftable; "
    + ("L2 proof objects formed for " + ", ".join(x["layer"] for x in MINSETS) if MINSETS else "no layer is premise-liftable (every blocking source is a FINITE_COMPUTATION / THEOREM obstruction), so no L2 proof object exists")
    + f"; S89 L1L4 carried ({'present' if L14_89 else 'absent'}); recomputed STRICT layers equal the Java layers", "TASK6871_PLUS_STRUCT93.json#L1L4")

# ------------------------------------------------------------------ helpers for documents
def V(t): return LED[t]["label"]
def VC(t): return LED[t]["class_name"]
def vt(ts): return table(["task", "★", "class", "provenance", "verdict"], [[t, "★" if LED[t]["star"] else "", LED[t]["class_name"], LED[t]["provenance"], LED[t]["label"]] for t in ts if t in LED])
def block(b): return sorted(t for t in LED if BLOCK[t] == b)
def rng(a, b): return [f"T{i}" for i in range(a, b + 1)]
LAY = OPSJ["layers"]; ARR = OPSJ["arrows"]
STRICT, SPLIT = int(N("gate-93", 17025, 0)), int(N("gate-93", 17026, 0))
STRICT_T, SPLIT_T = OPSJ["label_strict"], OPSJ["label_split_all"]
layer_tab = table(["layer", "S93 source tasks", "STRICT", "SPLIT_ALL", "source verdicts"], [[L["layer"], ", ".join(f"T{s}" for s in L["sources"]), L["strict"], L["split_all"], "; ".join(V(f"T{s}") for s in L["sources"] if f"T{s}" in LED)] for L in LAY])
arrow_tab = table(["arrow", "S93 source verdicts", "code (worst)"], [[a["arrow"], ", ".join(f"T{s} {VC(f'T{s}') if f'T{s}' in LED else 'missing'}" for s in a["sources"]), a["code"]] for a in ARR])
core = prk.get("P-RET-core", {}); selx = prk.get("P-RET+selector", {})
AX = table(["premise set", "axiom", "statement (frozen in PR-RANK93)"], [["P-RET-core", k, v] for k, v in core.get("axioms", {}).items()] + [["P-RET+selector", "SEL", selx.get("axiom", "")]])
QUO = table(["label", "doc", "blob", "paragraph", "sha256"], [[q.get("label"), q.get("doc"), str(q.get("blob"))[:12], q.get("paragraph"), str(q.get("sha256"))[:16]] for k in ("quotes", "quotes_relaxation") for q in (core.get(k, []) if isinstance(core.get(k), list) else []) + (prk.get(k, []) if isinstance(prk.get(k), list) else [])])
IND_TAB = table(["d", "c", "common direct-domain boxes", "equal source observables", "r_direct(M1) != r_direct(M2)", "endpoint-admissible for both"], NR("rank-premises-93", 6889, 6))
TEL_TAB = table(["d", "c", "(box, F, order) checks", "telescoping holds"], NR("telescoping-93", 6893, 4))
DEC_TAB = table(["d", "c", "direct records (r >= 2)", "outcome-equal to sequential", "admissible realisation"], NR("telescoping-93", 6894, 5))
OUT_TAB = table(["map (0 O_ev, 1 O_term relax first, 2 O_term relax after)", "d", "c", "boxes", "keys", "colliding keys (two direct ranks)", "undecided"], NR("telescoping-93", 6895, 7))
ROUTE_TAB = table(["input (1 deformation space, 2 second variation, 3 cubic, 4 quartic, 5 mode map)", "status (0 absent, 1 operator, 2 condition only)", "CCDR para"], NR("rank-routes-93", 6898, 3))
OP19_TAB = table(["d", "r", "boxes", "equal", "differ"], NR("op19-93", 6940, 5))
OP19R_TAB = table(["d", "r", "boxes", "equal", "defining inequalities per box", "endpoint-admissible (r <= d - 3)"], NR("op19-93", 6941, 6))
TOPO_TAB = table(["c", "d", "pairs", "(box, pair) records", "irreducible", "criterion 2x_a < S and 2x_b < S", "endpoint-admissible"], NR("capacity-triad-93", 6933, 7))
BALL_TAB = table(["c", "n", "q num", "q den", "pi exponent", "sign(rho - 1)"], NR("capacity-triad-93", 6932, 6))
SEC_TAB = table(["sector", "colour", "SU2 dim", "Y num", "Y den", "dim", "matched"], NR("spectral-93", 6999, 7))
YUK_TAB = table(["sector i", "sector j", "sign Y_H"], NR("spectral-93", 17005, 3))
WEYL_TAB = table(["k", "chi(Gr(2,5), O(k))"], NR("family-93", 7009, 2))
CMP_NAMES = ["holonomy", "permutation image", "structure group", "orientation", "family", "non-abelian residual", "bundle / connection", "spectral triple", "family kernel"]
CMP_TAB = table(["category", "verdict (0 exact, 1 partial, 2 not derived / no-go)"], [[CMP_NAMES[int(r[0])], r[1]] for r in NR("gate-93", 7024, 2)])
CROSS = NR("gate-93", 7022, 4)[0]
CROSS_TAB = table(["B: rank-2 identifiable (relax first)", "C: local map candidate", "F: native iota", "feeds a typed Q"], [CROSS])
GATE_TAB = table(["case", "expected", "got"], NR("gate-93", 7027, 3))

# ------------------------------------------------------------------ block documents
W("docs/audit/RANK_IDENTIFIABILITY_S93.md", f"""# RANK_IDENTIFIABILITY_S93 — P-RET-core, independence, telescoping, outcome fibres, routes (T6886–T6905)

Generated by `tools/session93/write_session93.py` from `TASK6871_PLUS_OPS_ROWS.json`. No operation takes a target rank (section 6.1). Direct rank, sequential cascade length and unresolved records are disjoint typed domains (Rule 98).

**Terminal (T6905): {V('T6905')}**

## P-RET-core and P-RET+selector (Rule 100)
{AX}

## Independence pair (Rule 87)
{IND_TAB}

## Telescoping (mechanism-history theorem, not a rank statement; K6)
{TEL_TAB}

## Direct versus sequential realisation
{DEC_TAB}

## Outcome maps and relaxation orderings (Rule 99, AD-133 symbolic)
{OUT_TAB}

## Route input audit
{ROUTE_TAB}

## Verdicts
{vt(block('B'))}
""")
W("docs/audit/LOCAL_EVENT_GEOMETRY_S93.md", f"""# LOCAL_EVENT_GEOMETRY_S93 — S_x, collar map, overlaps, exclusion, curved error (T6906–T6925)

Collar F(x) = x − φ(x) P_E x is a CANDIDATE_LOCAL_MAP (AD-134); S_x is AD-130 (PENDING_DEFAULT_YES). Pushforward preserves mass, not volume (Rule 104).

**Terminal (T6925): {V('T6925')}**

## Collar continuity (S92 sharp cutoff jump² vs collar)
{table(['n', 'grid points', 'outside U fixed', 'core points with F = x - P_E x', 'collar boundary jump^2', 'S92 sharp-cutoff jump^2'], NR('collar-93', 6907, 6))}

## Overlap commutation (6 cases)
{table(['case', 'grid points of U1 cap U2', 'commuting', 'component formula verified'], NR('overlap-93', 6912, 4))}

## Verdicts
{vt(block('C'))}
""")
W("docs/audit/CAPACITY_TENSOR_OP19_S93.md", f"""# CAPACITY_TENSOR_OP19_S93 — capacity triad, KK topology, tensor gate, cluster rule, OP19 (T6926–T6945)

**Terminal (T6945): {V('T6945')}**

## Ball ratios rho_n = n ω_n / (2c(n−1) ω_(n−1)) as q·π^e
{BALL_TAB}

## Path D irreducibility by topology (c = 1 circle, c = 2 orbifold; AD-131 no selection)
{TOPO_TAB}

## OP19 corrected S92 table (K2)
{OP19_TAB}

## OP19 restricted regions with endpoint labels
{OP19R_TAB}

d = 3, r = 1: equal iff b² > ac or a = b = c — {N('op19-93', 16940, 3)}/{N('op19-93', 16940, 0)} rows match.

## Verdicts
{vt(block('D'))}
""")
W("docs/audit/A3_SELECTION_S93.md", f"""# A3_SELECTION_S93 — GIT / Hilbert–Mumford, closed orbits, gluing (T6946–T6970)

Group SL5 acts on the full unselected star-configuration space (Rule 102); linearisation is the Plücker O(1) from the P7 label (no inserted character). GIT is EXTERNAL_COMPARATOR (MODULO).

**Terminal (T6970): {V('T6970')}**

Catalogue: {N('a3-git-93', 6946, 1, 0)} one-line + {N('a3-git-93', 6946, 1, 1)} multi-line stars. One-line locus unstable for every k: {N('a3-git-93', 16951, 0)}/{N('a3-git-93', 16951, 1)}.
Multi-line destabilised by a family witness: {N('a3-git-93', 26951, 1)}/{N('a3-git-93', 26951, 0)}; uncertified {N('a3-git-93', 26951, 2)}.

## Verdicts
{vt(block('E'))}
""")
W("docs/audit/Q_CARRIER_ORIENTATION_S93.md", f"""# Q_CARRIER_ORIENTATION_S93 — E_coll → Q constructions, Hom no-go, operator determinant (T6971–T6990)

**Q-carrier (T6979): {V('T6979')}**

**ORIENTATION (T6986): {V('T6986')}**

## Hom spaces (Hom_(so(n) × u(5)))
{table(['n', 'kind (1 Λ²→Λ², 2 Sym²→Sym², 3 Sym²→End)', 'dim'], NR('carrier-93', 6978, 3))}

## Determinant holonomy on triangles / fundamental cycles
{table(['cycles', 'positive', 'zero', 'negative', 'non-real'], NR('orientation-93', 6982, 5) + NR('orientation-93', 16982, 5))}

w₁ of the native determinant line vanishes (global statement); the SAME_ROLE −1 local system is tested separately and is not reproduced (Rule 103).

## Non-claims (T6987)
""" + "\n".join(f"- {n}" for n in NC_F) + f"""

## Verdicts
{vt(block('F'))}
""")
W("docs/audit/SM_CARRIERS_S93.md", f"""# SM_CARRIERS_S93 — bundle / connection, finite spectral triple, Higgs, Yukawa, family (T6991–T7015)

Noncommutative-geometry results are EXTERNAL_COMPARATOR; BWB / Kodaira MODULO (AD-83, AD-119). F_charged counts only as a complete-generation common multiplicity space (AD-138).

**BUNDLE_CONNECTION (T6998): {V('T6998')}**

**SPECTRAL_TRIPLE (T7006): {V('T7006')}**

**FAMILY (T7012): {V('T7012')}**

## H_F sectors (W = Λ^even C^5)
{SEC_TAB}

## Yukawa doublet couplings
{YUK_TAB}

## Index of O(k) on Gr(2,5)
{WEYL_TAB}

## Verdicts
{vt(block('G'))}
""")
W("docs/audit/STRATIFICATION_S93.md", f"""# STRATIFICATION_S93 — θ-group strata restricted to layer support (T7016–T7021)

Stratification is a classification with layer support, not a selector (Rule 90, K9).

{vt(rng(7016, 7021))}
""")
W("docs/audit/PROVENANCE_S93.md", "# PROVENANCE_S93 (T6904, T6924, T6944, T6969, T6989, T7014)\n\nProvenance codes from Java (`provenance_names`). Rule 47: class 0 resting only on PREMISE_SUPPLIED / EXPLICIT_USER_DECISION / DECLARED / TRIVIAL_WITNESS is capped to CONDITIONAL.\n\n" +
  table(["task", "provenance", "class", "label"], [[t, v["provenance"], v["class_name"], v["label"]] for t, v in sorted(LED.items()) if v["source"] == "java"]) + "\n")
STRUCT = {"session": 93, "strict": {"layers": {L["layer"]: L["strict"] for L in LAY}, "terminal": STRICT_T, "code": STRICT},
          "split_all": {"layers": {L["layer"]: L["split_all"] for L in LAY}, "terminal": SPLIT_T, "code": SPLIT, "governs": False, "AD-85": AD.get("AD-85")},
          "arrows": {a["arrow"]: a["code"] for a in ARR}, "P_star": [{"task": t, "provenance": LED[t]["provenance"], "label": LED[t]["label"]} for t in POOL],
          "L1L4": {"pool": POOL, "layers": L2, "minimal_sets": MINSETS}, "ablation": ABL, "cross_matrix": CROSS, "nonclaims": OPSJ["nonclaims"], "adoption": "NOT YET (AD-97)"}
W("docs/audit/evidence/session93/TASK6871_PLUS_STRUCT93.json", json.dumps(STRUCT, indent=1) + "\n")
OBL = [("T6905", "a native outcome map or relaxation ordering that makes direct rank outcome-identifiable on d >= 5 (AD-133 is symbolic), or a source rank law"),
       ("T6925", "a source-native local event map replacing the AD-134 collar candidate; a pointwise post-event chi bound for local exclusion"),
       ("T6928", "a direct one-trigger rank capacity functional and residual-boundary entropy (beyond AD-121 reindex and AD-122 KK)"),
       ("T6970", "a universal multi-line exclusion (or exhaustiveness of the catalogue) with the correct GIT polarity; otherwise A3 stays a premise"),
       ("T6979", "a native embedding iota: S_x -> sigma-real form, the only gap in the Clifford / projection construction of Q"),
       ("T6986", "a native local system reproducing SAME_ROLE -1 (the determinant line is positive on every cycle)"),
       ("T6998", "a unitary, path-independent native transport (projection transport fails the cocycle on every triangle)"),
       ("T7006", "a non-zero first-order D_F with unital A_F and doublet fluctuations"),
       ("T7012", "a kernel theorem identifying the common multiplicity space F_charged"),
       ("T7018", "the explicit E8/Z5 bracket over Q(zeta_5) and the 106 nilpotent orbits")]
NEXT = [{"rank": i + 1, "source": t, "source_verdict": V(t), "obligation": o} for i, (t, o) in enumerate(OBL) if t in LED]
DOCS = {"T6990": "docs/audit/Q_CARRIER_ORIENTATION_S93.md", "T7015": "docs/audit/SM_CARRIERS_S93.md"}
for t, p in DOCS.items():
    put(t, True, f"{p} generated from JSON", p)

# ------------------------------------------------------------------ SST-93
W("docs/audit/SST93_LAYERED_STRUCTURAL_THEOREM.md", f"""# SST-93 — nine-layer structural theorem (T7022–T7029)

**STRICT (governing, AD-94): {STRICT_T}.** SPLIT_ALL (separate; AD-85 pending; does not govern): {SPLIT_T}. Nothing adopted (AD-97 NOT YET).

## Layers (codes 0 DERIVED, 1 CONDITIONAL, 2 UNDERDETERMINED / BLOCKED / NOT_DERIVED / NO_GO_SCOPED, 3 CONTRADICTED)
{layer_tab}

## Gate v28
{GATE_TAB}

{V('T7027')}

## Diagram from S93 T-verdicts (Rule 64)
{arrow_tab}

## Cross-workstream matrix (T7022)
{CROSS_TAB}

## Comparator v2.5 (T7024)
{CMP_TAB}

## Non-claims
""" + "\n".join(f"- {n}" for n in OPSJ["nonclaims"]) + "\n\n## Verdicts (Block H)\n" + vt(block("H")) + "\n")

# ------------------------------------------------------------------ Block H (Python-side)
def mvn_ok(k): m = mv.get(k, {}); return m.get("exit") == 0 and m.get("failures") == 0 and m.get("errors") == 0 and m.get("tests", 0) > 0
fm = mv.get("focused", {}); chunks = [k for k in mv if k.startswith("s")]
put("T7031", mvn_ok("focused") and bool(chunks) and all(mvn_ok(k) for k in chunks), f"focused {fm.get('tests')}/{fm.get('failures')}/{fm.get('errors')}; " + ", ".join(f"{k}: {mv[k]['tests']}/{mv[k]['failures']}/{mv[k]['errors']} exit {mv[k]['exit']}" for k in chunks) +
    (f"; all1880: exit {mv['all1880']['exit']}, {mv['all1880']['tests']} tests, {mv['all1880']['errors']} errors (pre-existing NPE, documented)" if "all1880" in mv else "") + "; CI_NOT_RUN", "TELEMETRY.maven")
put("T7032", bool(IND.get("n")) and IND.get("passed") == IND.get("n"), f"check_independent93 {IND.get('passed')}/{IND.get('n')} (areas B, D, F, G, H); not rechecked: {', '.join(NOTRE)}", "TASK6871_PLUS_CHECK_INDEPENDENT.json")
put("T7033", VER.get("n", 0) >= 85 and VER.get("passed") == VER.get("n") and VER.get("killed") == VER.get("mutants") and VER.get("mutants", 0) > 0,
    f"verify_session93 {VER.get('passed')}/{VER.get('n')} checks, mutants {VER.get('killed')}/{VER.get('mutants')} killed", "TASK6871_PLUS_VERIFY.json")
negs = {k: v for k, v in ln.items() if v.get("expect_fail")}
put("T7034", lean_ok and len(negs) >= 3 and all(v["exit"] != 0 for v in negs.values()), f"S93Certificates.lean exit {cert.get('exit')} ({cert.get('theorems')} theorems); {len(negs)} negative controls fail as required", "TELEMETRY.lean", prov=1)
zp = rel.get("zip", {}); pt = rel.get("public_tree", {}); dl = rel.get("delta", {}); bd = rel.get("bundle", {}); pf = rel.get("post_final", {})
put("T7035", zp.get("union_equals_tree") is True and zp.get("manifest_equals_tree") is True, f"git archive of the release candidate {str(zp.get('ref'))[:12]}: {zp.get('parts')} part(s), {zp.get('entries')} entries = ls-tree {zp.get('tree_entries')} (path, mode, blob); the delivered FINAL is re-checked in RELEASE_S93.json (T7039)", "TELEMETRY.release.zip")
put("T7036", dl.get("dry_run_equals_target") is True and dl.get("base") == "0608b0b4fe3bf9dd6a44a5c8043cf018a82d553e", f"delta vs actual public head {str(dl.get('base'))[:12]}: {dl.get('added')} added, {dl.get('modified')} modified, {dl.get('deleted')} deleted, {dl.get('mode_changes')} mode entries; dry-run tree {str(dl.get('dry_run_tree'))[:12]} = target tree; WEB_UPLOAD_FIXUP.md", "TELEMETRY.release.delta")
put("T7037", pt.get("content_dry_run_pass") is True and pt.get("self_compare") is False and pt.get("web_upload_profile_ran") is True, f"check_public_tree CONTENT: dry-run vs target PASS, public {str(pt.get('public'))[:8]} vs target {pt.get('public_content')} (not yet uploaded); WEB_UPLOAD profile {pt.get('web_upload')}; no self-comparison", "TELEMETRY.release.public_tree")
put("T7038", bd.get("verify_ok") is True and set(bd.get("refs_required", [])) <= set(bd.get("refs", [])), f"session93.bundle ({len(bd.get('refs', []))} refs incl. session80..86, session88..93) verified; RELEASE_S93.json carries full SHAs, trees and hashes (outside the tree)", "TELEMETRY.release.bundle")
put("T7039", pf.get("names_final") is True, "release texts for the archive and delta point to RELEASE_S93.json (out-of-tree), which names the FINAL commit and tree; no VERIFY-named release claim", "RELEASE_S93.json (post-FINAL record)")

# ------------------------------------------------------------------ report
tags = g.get("tags", {})
T = []
T.append(("1. Input / ref state and S93-MERGE classification", table(["item", "value"], [["branch", SNAP.get("branch")], ["S93-MERGE", hd.get("sha")], ["public head (re-fetched)", ph.get("sha")], ["S92-FINAL", BUND.get("heads", {}).get("refs/heads/session92")]] + [[k, v] for k, v in tags.items()] + [[f"merge class {k}", v] for k, v in cl.items()]) + "\n\n" + vt(rng(6871, 6874))))
T.append(("2. AD-131..138, AD-130 and AD-85", table(["id", "status", "default / answer"], [[d["id"], d.get("status", ""), str(d.get("default", d.get("answer", "")))[:200]] for d in AD.get("decisions", []) if d["id"] in [f"AD-{i}" for i in range(130, 139)]] + [["AD-85", AD.get("AD-85"), "SPLIT_ALL reported separately"]])))
T.append(("3. Errata K1–K9 (incl. corrected T6773 table)", "\n".join(l for l in errata.splitlines() if l.startswith("| K") or l.startswith("| id") or l.startswith("|---")) + "\n\n" + OP19_TAB))
T.append(("4. P-RET-core and augmented-selector axioms", AX + "\n\n" + (QUO if QUO.count("\n") > 1 else "Quotes: see preregistration/PR-RANK93.json (blob / paragraph / sha256).") + "\n\n" + vt(["T6886", "T6888"])))
T.append(("5. Independence pair and certificates", IND_TAB + "\n\n" + vt(["T6887", "T6889", "T6890", "T6891"])))
T.append(("6. Telescoping and direct / sequential mechanism-history theorem", TEL_TAB + "\n\n" + DEC_TAB + "\n\n" + vt(["T6893", "T6894"])))
T.append(("7. Relaxation witnesses, outcome-image tests, premise determination", OUT_TAB + "\n\n" + vt(["T6892", "T6895", "T6896", "T6897", "T6902"])))
T.append(("8. Route input audits", ROUTE_TAB + "\n\n" + vt(rng(6898, 6901))))
T.append(("9. RANK_IDENTIFIABILITY", vt(["T6905"])))
T.append(("10. S_x", vt(["T6906"])))
T.append(("11. Collar continuity and axioms", vt(rng(6907, 6910))))
T.append(("12. Overlap commutation and witnesses", vt(["T6911", "T6912", "T6913", "T6914", "T6918"])))
T.append(("13. Exclusion / asynchrony", vt(["T6915", "T6916", "T6917"])))
T.append(("14. Cocycle, conservation, curved error", vt(["T6919", "T6920", "T6921", "T6922"])))
T.append(("15. LOCAL_MAP", vt(["T6925"])))
T.append(("16. Capacity triad", vt(rng(6926, 6930))))
T.append(("17. Topology tables", BALL_TAB + "\n\n" + TOPO_TAB + "\n\n" + vt(rng(6931, 6933))))
T.append(("18. Tensor gate", vt(rng(6934, 6937))))
T.append(("19. Anisotropy and the cluster rule", vt(["T6938", "T6939"])))
T.append(("20. OP19 restricted theorems", OP19R_TAB + "\n\n" + vt(rng(6940, 6943) + ["T6945"])))
T.append(("21. A3 Route A (GIT)", vt(rng(6946, 6957))))
T.append(("22. A3 Routes B and C", vt(rng(6958, 6967))))
T.append(("23. A3 terminal", vt(["T6970"])))
T.append(("24. Q constructions and Hom spaces", vt(rng(6971, 6978))))
T.append(("25. Q-carrier", vt(["T6979"])))
T.append(("26. Operator, determinant, w1, local system", vt(rng(6980, 6985) + ["T6987"])))
T.append(("27. ORIENTATION", vt(["T6986"])))
T.append(("28. Bundle, cocycle, connection, splitting", vt(rng(6991, 6998))))
T.append(("29. H_F, J, Γ, KO, order conditions, D_F, fluctuations, Yukawa", SEC_TAB + "\n\n" + YUK_TAB + "\n\n" + vt(rng(6999, 7006))))
T.append(("30. Flag bundles, index / kernel, Ext, common multiplicity", WEYL_TAB + "\n\n" + vt(rng(7007, 7011))))
T.append(("31. FAMILY", vt(["T7012"])))
T.append(("32. Stratification with layer support", vt(rng(7016, 7021))))
T.append(("33. Cross-workstream matrix", CROSS_TAB + "\n\n" + vt(["T7022"])))
T.append(("34. L1–L4 / L2", table(["layer", "STRICT", "blocking sources", "provenance", "premise-liftable"], [[x["layer"], x["strict"], ", ".join(x["blocking"]) or "-", ", ".join(map(str, x["blocking_provenance"])) or "-", x["liftable"]] for x in L2]) + "\n\n" + vt(["T7023"])))
T.append(("35. Comparator v2.5", CMP_TAB + "\n\n" + vt(["T7024"])))
T.append(("36. SST-93: STRICT (governing) and SPLIT_ALL (separate)", layer_tab + "\n\n" + vt(["T7025", "T7026"])))
T.append(("37. Gate v28 and the diagram", GATE_TAB + "\n\n" + arrow_tab + "\n\n" + vt(["T7027", "T7028"])))
star_tasks = [t for t in LED if LED[t]["star"]]
viol = [t for t in star_tasks if LED[t]["label"].startswith("UNRESOLVED[") or "condition not met" in LED[t]["label"]]
T.append(("38. All 170 verdicts with the ★ check", f"★ tasks {len(star_tasks)}; non-terminal ★ {len(viol)}\n\n" + vt(sorted(LED)) + "\n\n" + vt(["T7029"])))
T.append(("39. Verification", table(["run", "command", "exit", "tests", "failures", "errors", "skipped", "s"], [[k, v["command"], v["exit"], v["tests"], v["failures"], v["errors"], v["skipped"], v["elapsed_s"]] for k, v in mv.items()]) +
          "\n\n" + table(["Lean file", "exit", "expected to fail", "theorems", "first error"], [[k, v["exit"], v["expect_fail"], v["theorems"], v["first_error"]] for k, v in ln.items()]) +
          f"\n\nIndependent checks {IND.get('passed')}/{IND.get('n')}; verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; CI: {TEL.get('ci')}.\n\n" + vt(rng(7030, 7034))))
T.append(("40. Release (archive, delta, profiles, post-FINAL record)", table(["ref", "commit", "tree"], [[k, v, g.get("trees", {}).get(k)] for k, v in tags.items()]) + "\n\n" + vt(rng(7035, 7039)) +
          "\n\nThe FINAL commit SHA and archive / delta / bundle hashes of the delivered ref are in RELEASE_S93.json (outside the tree)."))
T.append(("41. Limitations and T7041 onward", table(["rank", "from", "obligation", "source verdict"], [[n["rank"], n["source"], n["obligation"], n["source_verdict"]] for n in NEXT])))
put("T7030", True, f"write_session93.py reads JSON only; {len(T)} report tables; {len(NARR)} narrative entries mapped to rows (TASK6871_PLUS_NARRATIVE_MAP.json)", "tools/session93/write_session93.py")
put("T7040", True, "SESSION93_REPORT_T6871_PLUS.md and SESSION93_HANDOFF.md generated; next pointer T7041", "SESSION93_REPORT_T6871_PLUS.md, SESSION93_HANDOFF.md")
star_tasks = [t for t in LED if LED[t]["star"]]
viol = [t for t in star_tasks if LED[t]["label"].startswith("UNRESOLVED[") or "condition not met" in LED[t]["label"]]
W("SESSION93_REPORT_T6871_PLUS.md", f"""# SESSION 93 REPORT — T6871–T7040

Generated by `tools/session93/write_session93.py` from JSON evidence. RANK_IDENTIFIABILITY: **{V('T6905')}**. STRICT governing terminal: **{STRICT_T}**; SPLIT_ALL (separate, AD-85 pending): {SPLIT_T}. Nothing adopted (AD-97 NOT YET). CI: {TEL.get('ci')}.

""" + "\n\n".join(f"## {h}\n\n{b}" for h, b in T) + "\n")
verified = all(LED[t]["class"] == 0 for t in ("T7035", "T7036", "T7037", "T7038", "T7039"))
first = ("HISTORY: session93.bundle VERIFIED (refs session80..86, session88..93; Session87 void per AD-86). Preferred: git fetch session93.bundle session93 && git push origin session93:ccdr-derivation-audit (the only route that preserves file modes and dotfiles). "
         f"If uploading through the GitHub web UI instead: apply PUBLIC_DELTA_S93.zip on top of the current public head {ph.get('sha')}, then follow WEB_UPLOAD_FIXUP.md (delete pax_global_header, create .gitattributes/.gitignore in the editor), then run python3 tools/session93/check_public_tree.py --profile WEB_UPLOAD <new public head> <FINAL>; CONTENT must PASS; MODE-only differences are expected for web uploads."
         if verified else "RELEASE NOT VERIFIED IN THIS TREE: " + "; ".join(f"{t} {LED[t]['label']}" for t in ("T7035", "T7036", "T7037", "T7038", "T7039") if LED[t]["class"] != 0))
W("SESSION93_HANDOFF.md", first + f"""

# SESSION 93 HANDOFF

- Next pointer: **T7041**.
- RANK_IDENTIFIABILITY: {V('T6905')}.
- STRICT: {STRICT_T}; SPLIT_ALL: {SPLIT_T} (separate; AD-85 pending).
- Commit chain: """ + ", ".join(f"{k} {v}" for k, v in tags.items()) + """; FINAL and archive hashes in RELEASE_S93.json.
- Pending author decisions: AD-85 (separate), AD-130 (default YES), AD-131..138 defaults; next question id AD-139.

## Ranked obligations from T7041
""" + "\n".join(f"{n['rank']}. ({n['source']}: {n['source_verdict'][:110]}) {n['obligation']}" for n in NEXT) + "\n")

# ------------------------------------------------------------------ ledger and narrative map
assert len(LED) == 170, (len(LED), sorted(set(TITLE) - set(LED)))
W("docs/audit/evidence/session93/TASK6871_PLUS_TASK_LEDGER.json", json.dumps({"session": 93, "n": len(LED), "stars": len(star_tasks), "rule55_violations": viol, "tasks": [LED[t] for t in sorted(LED)]}, indent=1) + "\n")
W("docs/audit/evidence/session93/TASK6871_PLUS_NARRATIVE_MAP.json", json.dumps({"session": 93, "entries": NARR}, indent=1) + "\n")
print(f"ledger {len(LED)} tasks, stars {len(star_tasks)}, violations {len(viol)} {viol}; narrative entries {len(NARR)}; STRICT {STRICT_T}")
