#!/usr/bin/env python3
"""Session 94 verifier (T7198, T7200, T7201, T7204). Reads JSON evidence (OPS_ROWS, TASK_LEDGER, TASK_PLAN, NARRATIVE_MAP, TELEMETRY, CHECK_INDEPENDENT, preregistration,
AUTHOR_DECISIONS_S94, RULEBOOK_S94), the registration sources (ops94.tsv, CCDRFinitePathSession94Operations.java, CCDRFinitePathAlgebra.java, DAOModuleFlow.java,
concrete-catalog.tsv, mathematics-coverage/ shards), the generated documents and git facts. Every check is a function of the loaded data D; the mutation suite perturbs a
copy of D and requires the targeted check to fail. Rules 55-104 are carried as regressions through the ledger / layer / provenance checks; Rules 105-116 each have a
positive check and at least one killed mutant (negative test). Post-checks: R115a committed documents = fresh writer run (fixpoint), R115b the committed report and
VERIFY record show the verifier count of this run. Writes docs/audit/evidence/session94/TASK7041_PLUS_VERIFY.json (deterministic: no clocks)."""
import json, copy, os, re, subprocess, sys, tempfile, filecmp
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session94"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
G = ROOT / "groupimp"
PUBLIC = "347962fcba53dc4e9b1c18d2accf6cce1920dfdf"; S93F = "71334619600519c82f1e19df27262c854705c25b"
DOCS = ["SESSION94_REPORT_T7041_PLUS.md", "SESSION94_HANDOFF.md", "WEB_UPLOAD_FIXUP.md", "docs/audit/CONNECTION_HOLONOMY_S94.md", "docs/audit/A3_S94.md", "docs/audit/CARRIER_S94.md",
        "docs/audit/SPECTRAL_TRIPLE_S94.md", "docs/audit/ORIENTATION_FAMILY_S94.md", "docs/audit/TRANSITION_MECHANISM_S94.md", "docs/audit/STRATIFICATION_GATE_S94.md",
        "docs/audit/evidence/session94/TASK7041_PLUS_TASK_LEDGER.json", "docs/audit/evidence/session94/TASK7041_PLUS_NARRATIVE_MAP.json"]
N_POST = 2


def load():
    rd = lambda p: (ROOT / p).read_text() if (ROOT / p).exists() else ""
    cov = set()
    for p in sorted((ROOT / "mathematics-coverage").glob("concepts-*.json")):
        cov |= {c["id"] for c in json.loads(p.read_text())}
    D = {"ops": J(EV / "TASK7041_PLUS_OPS_ROWS.json"), "led": J(EV / "TASK7041_PLUS_TASK_LEDGER.json"), "plan": J(EV / "preregistration/TASK_PLAN_S94.json"),
         "narr": J(EV / "TASK7041_PLUS_NARRATIVE_MAP.json"), "tel": J(EV / "TASK7041_PLUS_TELEMETRY.json"), "ind": J(EV / "TASK7041_PLUS_CHECK_INDEPENDENT.json"),
         "ver": J(EV / "TASK7041_PLUS_VERIFY.json"), "pr": {p.stem: J(p) for p in sorted((EV / "preregistration").glob("*.json"))},
         "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S94.json"), "rb": J(ROOT / "docs/audit/RULEBOOK_S94.json"), "errata": rd("docs/audit/ERRATA_S93_IN_S94.md"),
         "tsv": [l.split("\t")[0] for l in rd("tools/session94/ops94.tsv").splitlines() if l.strip() and not l.startswith("#")],
         "regsrc": rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession94Operations.java"), "alg": rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java"),
         "flow": rd("groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"), "catalog": rd("groupimp/src/test/resources/mathematics/concrete-catalog.tsv"), "coverage": cov,
         "docs": {d: rd(d) for d in DOCS}, "test": rd("groupimp/src/test/java/mathematics/jordan/Session94CriticalDerivationTest.java"),
         "spectral": rd("groupimp/src/main/java/mathematics/jordan/Session94Spectral.java"), "gitignore": rd(".gitignore"),
         "tracked_cov_json": subprocess.run(["git", "ls-files", "mathematics-coverage.json"], cwd=ROOT, capture_output=True, text=True).stdout.strip()}
    D["prereg_tree"] = subprocess.run(["git", "ls-tree", "-r", "--name-only", "S94-PREREG"], cwd=ROOT, capture_output=True, text=True).stdout.split()
    return D


def rows(D, op, tag): return [r[1:] for r in D["ops"]["ops"][op][""]["rows"] if r[0] == str(tag)]
def cell(r, c): return r[c] if c < len(r) else "0"
I = lambda x: int(F(x))
led = lambda D: {t["task"]: t for t in D["led"]["tasks"]}
WEAK = {0, 5, 6, 7}
code = lambda c: 0 if c == 0 else 1 if c == 1 else 2
def jv(D): return {v["task"]: v for v in D["ops"]["verdicts"]}
def label(ls): return 3 if max(ls) == 3 else 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2
LABELS = {0: "SM_STRUCT_NATIVE", 1: "SM_STRUCT_CONDITIONAL", 2: "SM_STRUCT_CONDITIONAL_GRAPH_ONLY", 3: "SM_STRUCT_BLOCKED"}


def layer_recompute(D, split):
    L = led(D); P = D["ops"]["provenance_names"]; out = []
    for lay in D["ops"]["layers"]:
        cs = []
        for s in lay["sources"]:
            t = L.get(f"T{s}")
            if t is None:                                                       # S93 sources: carried classes from the S93 ledger
                t = S93L.get(f"T{s}")
            c = 2 if t is None else code(t["class"]); p = None if t is None else P.index(t["provenance"]) if isinstance(t["provenance"], str) else t["provenance"]
            if split and p in (0, 5): c = min(c, 1)
            cs.append((c, p))
        w = max(c for c, _ in cs)
        if not split and w == 0 and all(p in WEAK for _, p in cs): w = 1
        out.append(w)
    return out


S93L = {t["task"]: t for t in J(ROOT / "docs/audit/evidence/session93/TASK6871_PLUS_TASK_LEDGER.json").get("tasks", [])}


def opvals(D, op):
    s, by = set(), {}
    for r in D["ops"]["ops"][op][""]["rows"]:
        for x in r[1:]:
            try: s.add(F(x))
            except (ValueError, ZeroDivisionError): pass
        by.setdefault(r[0], []).append(r[1:])
    for rs in by.values():
        s.add(F(len(rs)))
        for c in range(max(len(r) for r in rs)):
            try: s.add(sum(F(cell(r, c)) for r in rs))
            except (ValueError, ZeroDivisionError): pass
    return s


def rule96(D):
    """numbers >= 13 in Java verdict labels must be values of the source rows (cells, column sums, row counts); 'a + b = n' is checked arithmetically;
    rule / line / blob / AD / task / k references are not data."""
    bad = []; allv = set().union(*(opvals(D, op) for op in D["ops"]["ops"]))
    for v in D["ops"]["verdicts"]:
        lab = v["label"]; vs = (allv if v["task"] in AGG else opvals(D, v["source"])) | CONST
        for m in re.finditer(r"((?:\d+ \+ )+\d+) = (\d+)", lab):
            if sum(int(x) for x in m.group(1).split(" + ")) != int(m.group(2)): bad.append((v["task"], m.group(0)))
        arith = {int(m.group(2)) for m in re.finditer(r"((?:\d+ \+ )+\d+) = (\d+)", lab)}
        for m in re.finditer(r"(?<![A-Za-z\-_\d.^/(])(\d+)(?![\d)a-zA-Z])", lab):
            n = int(m.group(1)); pre = lab[max(0, m.start() - 6):m.start()]
            if n <= 12 or n in arith or pre.endswith(("Rule ", "row ", "line ", "lines ", "AD-", "v", "S", "blob ")): continue
            if F(n) not in vs: bad.append((v["task"], n))
    return bad


AGG = {"T7080", "T7100", "T7115", "T7141", "T7150", "T7157", "T7180"} | {f"T{i}" for i in range(7186, 7195)}   # terminals aggregate several ops
CONST = {F(16), F(132)}                                                     # dim Lambda^even C^5 = 16 (structural); 132 = preregistered stars (TASK_PLAN)


def two_plane_class(types):
    opts, pos = 0, False
    for i, (d, m) in enumerate(types):
        if d == 2: opts += 1; pos |= m >= 2
        if d == 1 and m >= 2: opts += 1; pos |= m >= 3
        if d == 1:
            for d2, m2 in types[i + 1:]:
                if d2 == 1: opts += 1; pos |= m >= 2 or m2 >= 2
    return 0 if opts == 0 else 1 if opts == 1 and not pos else 2


C = []
def chk(rule, name):
    def deco(f): C.append((rule, name, f)); return f
    return deco


# ================================================================ Rule 55 / ledger / star discipline (carried rules 55, 94, 96)
@chk("R55", "ledger: exactly 170 tasks T7041-T7210 in order")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(7041, 7211)], len(ids)
@chk("R55", "ledger stars = preregistered stars (132)")
def _(D): return {t["task"] for t in D["led"]["tasks"] if t["star"]} == {t["task"] for t in D["plan"]["tasks"] if t["star"]} and D["plan"]["stars"] == 132, D["plan"]["stars"]
@chk("R55", "every star terminal (no UNRESOLVED / NOT_RUN / NOT_MET / PENDING / NOT_YET)")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and re.match(r"(UNRESOLVED|NOT_RUN|NOT_MET|PENDING|NOT_YET_FIXPOINT)", t["label"])]; return not bad and D["led"]["rule55_violations"] == [], bad
@chk("R55", "every task has exactly one verdict and a source")
def _(D): return all(t["label"] and t["source"] and t["source"] != "none" for t in D["led"]["tasks"]), sum(1 for t in D["led"]["tasks"] if t["source"] == "none")
@chk("R55", "Java verdicts copied verbatim into the ledger (label, class, provenance)")
def _(D):
    L = led(D); P = D["ops"]["provenance_names"]
    bad = [v["task"] for v in D["ops"]["verdicts"] if L[v["task"]]["label"] != v["label"] or L[v["task"]]["class"] != v["class"] or L[v["task"]]["provenance"] != P[v["provenance"]]]
    return not bad, bad
@chk("R55", "Java star verdicts = 119, plus non-star T7185")
def _(D): v = D["ops"]["verdicts"]; return sum(x["star"] for x in v) == 119 and len(v) == 120 and not jv(D)["T7185"]["star"], (sum(x["star"] for x in v), len(v))
@chk("R55", "star-discipline row 7194 = Java star count, 0 violations")
def _(D): r = rows(D, "diagram-94", 7194)[0]; return I(r[0]) == I(r[1]) == sum(x["star"] for x in D["ops"]["verdicts"]) and cell(r, 2) == "0", r[:3]
@chk("R55", "writer covers exactly the non-Java tasks")
def _(D): L = D["led"]["tasks"]; J_ = jv(D); return all((t["task"] in J_) == t["source"].startswith("java:") for t in L) and D["led"]["writer"] == 50, D["led"]["writer"]
@chk("R96", "every number >= 13 in a Java verdict is a value of its source rows")
def _(D): b = rule96(D); return not b, b[:6]
@chk("R96", "every narrative-map entry appears in the report and matches its source")
def _(D):
    rep = D["docs"]["SESSION94_REPORT_T7041_PLUS.md"] + D["docs"]["docs/audit/CONNECTION_HOLONOMY_S94.md"]
    return bool(D["narr"].get("entries")) and all(e["value"] in rep for e in D["narr"]["entries"]), len(D["narr"].get("entries", []))
@chk("R96", "narrative map: ledger counts and checker counts recomputed")
def _(D):
    m = {e["key"]: e["value"] for e in D["narr"]["entries"]}
    return m.get("tasks") == str(len(D["led"]["tasks"])) and m.get("stars") == str(sum(t["star"] for t in D["led"]["tasks"])) and m.get("ind_passed") == str(D["ind"].get("passed")), m.get("tasks")
@chk("R94", "classes and provenance names are the fixed vocabularies")
def _(D): P = set(D["ops"]["provenance_names"]); return all(t["provenance"] in P and 0 <= t["class"] < len(D["ops"]["class_names"]) for t in D["led"]["tasks"]), len(P)
@chk("R96", "provenance-94 rows: one per Java verdict, class and provenance equal")
def _(D):
    r = rows(D, "provenance-94", 7079); V = jv(D)
    return len(r) == len(V) and all(V[f"T{x[0]}"]["class"] == I(x[2]) and V[f"T{x[0]}"]["provenance"] == I(x[3]) for x in r), len(r)
@chk("R47", "provenance capping recomputed per layer (worst vs capped)")
def _(D): r = rows(D, "provenance-94", 27079); return len(r) == len(D["ops"]["layers"]) and all(I(x[2]) >= I(x[1]) for x in r), len(r)

# ================================================================ preregistration / merge / git (Block A)
@chk("A", "S94-PREREG is an ancestor of S94-FLOW")
def _(D): return D["tel"]["git"]["prereg_is_ancestor_of_flow"] is True, D["tel"]["git"]["prereg_is_ancestor_of_flow"]
@chk("A", "S94-PREREG has no groupimp/src/main change")
def _(D): return D["tel"]["git"]["prereg_src_main_changes"] == 0, D["tel"]["git"]["prereg_src_main_changes"]
@chk("A", "S94-FLOW carries the src/main changes")
def _(D): return D["tel"]["git"]["flow_src_main_changes"] > 0, D["tel"]["git"]["flow_src_main_changes"]
@chk("A", "S94-MERGE parents = (actual public head, S93-FINAL)")
def _(D): p = D["tel"]["git"]["parents"]["S94-MERGE"]; return p == [PUBLIC, S93F], p
@chk("A", "S94-MERGE tree = S93-FINAL tree; 3 CONTENT paths restored, pax header removed")
def _(D): m = D["pr"]["MERGE_S94"]; return m["tree_equals_S93_FINAL_tree"] is True and m["classification"]["CONTENT"] == 3, m["classification"]
@chk("A", "PR files frozen in the S94-PREREG tree")
def _(D):
    need = ["PR-CONN94", "PR-A3-94", "PR-CARRIER94", "PR-SPEC94", "PR-TRANS94", "PR-GATE-29", "FREEZE_DATA94", "TASK_PLAN_S94"]
    miss = [n for n in need if f"docs/audit/evidence/session94/preregistration/{n}.json" not in D["prereg_tree"]]; return not miss, miss
@chk("A", "S93 bundle verified (complete history)")
def _(D): return D["pr"]["BUNDLE_S93"]["verify_ok"] is True, D["pr"]["BUNDLE_S93"]["bundle_sha256"][:12]
@chk("A", "baseline: S93 R96 failure reproduced and recorded (M2)")
def _(D): b = D["pr"]["BASELINE_S94"]; return "117/118" in b["verify_session93"] and b["focused_maven"]["exit"] == 0, b["verify_session93"]
@chk("A", "process disclosure: exploratory (not blind) development stated in the report")
def _(D): return "not blind" in D["docs"]["SESSION94_REPORT_T7041_PLUS.md"], True
@chk("A", "task plan: 170 tasks, contiguous, acyclic")
def _(D): p = D["plan"]; return p["count"] == 170 and p["contiguous"] and p["acyclic"], (p["count"], p["acyclic"])
@chk("A", "errata M1-M10 all recorded")
def _(D): miss = [f"M{i}" for i in range(1, 11) if not re.search(rf"\bM{i}\b", D["errata"])]; return not miss, miss
@chk("A", "author decisions: AD-139 NO, AD-140 NOT YET, AD-141 CANDIDATE ONLY, AD-142 YES; 2 pending; AD-97 NOT YET")
def _(D):
    a = D["ad"]; s = json.dumps(a)
    return len(a["pending"]) == 2 and a["adoption"] == "AD-97 NOT YET" and all(k in s for k in ("AD-139", "AD-140", "AD-141", "AD-142", "AD-130", "AD-85")), a["pending"]
@chk("A", "rulebook: 116 rules located, 0 missing")
def _(D): return len(D["rb"]["rules"]) == 116 and not D["rb"]["missing"] and D["rb"]["located"] == 116, D["rb"]["located"]

# ================================================================ registration pipeline (Algebra -> ops -> MathTool -> DAOModuleFlow)
@chk("REG", "ops94.tsv: 23 Session 94 operations")
def _(D): return len(D["tsv"]) == 23 and len(set(D["tsv"])) == 23, len(D["tsv"])
@chk("REG", "every op registered in CCDRFinitePathSession94Operations")
def _(D): miss = [o for o in D["tsv"] if f'"{o}"' not in D["regsrc"]]; return not miss, miss
@chk("REG", "Session 94 registrations hooked into CCDRFinitePathAlgebra")
def _(D): return "CCDRFinitePathSession94Operations" in D["alg"], True
@chk("REG", "every op in the concrete catalogue")
def _(D): miss = [o for o in D["tsv"] if f"CCDRFinitePath.{o}" not in D["catalog"]]; return not miss, miss
@chk("REG", "every op has a coverage record (sharded manifest)")
def _(D): miss = [o for o in D["tsv"] if not any(o in c for c in D["coverage"])]; return not miss, miss[:3]
@chk("REG", "typed DAOModuleFlow block for Session 94")
def _(D): return "Session 94" in D["flow"] or "Session94" in D["flow"], True
@chk("REG", "every exported op is a registered op")
def _(D): return set(D["ops"]["ops"]) <= set(D["tsv"]), sorted(set(D["ops"]["ops"]) - set(D["tsv"]))

# ================================================================ Rule 105: transport is not transition
@chk("R105", "holonomy != id reported as curvature (Block B), never as cocycle / transition failure")
def _(D):
    B = [v for v in D["ops"]["verdicts"] if 7056 <= int(v["task"][1:]) <= 7080]
    return not any(re.search(r"COCYCLE_FAIL|TRANSITION_FAIL|cocycle fail", v["label"]) for v in B), len(B)
@chk("R105", "cocycle tested on the spin lift (transition functions), det / phases recorded separately")
def _(D): L = jv(D); return L["T7074"]["label"].startswith("SPIN_LIFT_TRIVIAL") and L["T7149"]["label"].startswith("ORIENTATION_LOCAL_SYSTEM_TRIVIAL"), L["T7074"]["label"][:30]
@chk("R105", "connection tested by metric compatibility: unitary on every non-singular edge")
def _(D): r = rows(D, "kato-94", 17057); return all(x[1] == x[2] == x[3] for x in r) and sum(I(x[1]) for x in r) == 127, sum(I(x[1]) for x in r)

# ================================================================ Rule 106: unitary (polar) transport only
@chk("R106", "Kato identities T*T = lambda Pi_Qx, TT* = lambda Pi_Qy, Pi_N T = 0, T* = P_x Pi_Qy on every non-singular edge")
def _(D): r = [x for x in rows(D, "kato-94", 7057) if cell(x, 10) == "0"]; return len(r) == 127 and all(x[6] == x[7] == x[8] == x[9] == "1" for x in r), len(r)
@chk("R106", "summary: edges certified = edges; singular 2; geodesic 127")
def _(D): r = rows(D, "kato-94", 27057)[0]; return r[0] == r[1] == "129" and r[2] == "2" and r[3] == "127", r[:4]
@chk("R106", "singular edges excluded from every cycle")
def _(D): r = rows(D, "kato-94", 7058); return len(r) == 2 and all(x[3] == "2" and cell(x, 4) == "0" for x in r), [x[:5] for x in r]
@chk("R106", "chart independence on every non-singular edge")
def _(D): r = rows(D, "kato-94", 7059); return sum(I(x[1]) for x in r) == sum(I(x[2]) for x in r) == 127, sum(I(x[2]) for x in r)
@chk("R106", "no NON_POLAR transport feeds a connection / holonomy verdict")
def _(D): return not any("NON_POLAR" in v["label"] and v["class"] == 0 for v in D["ops"]["verdicts"]), True

# ================================================================ Rule 107: holonomy reduction computed, not chosen
@chk("R107", "invariant 2-plane class recomputed from the computed holonomy types on 17/17 components")
def _(D):
    r = rows(D, "holonomy-94", 7064); s = [(two_plane_class([(int(str(x[10])[i]), int(str(x[10])[i + 1])) for i in range(0, len(str(x[10])), 2)]), I(x[11])) for x in r]
    return len(r) == 17 and all(a == b for a, b in s), [b for _, b in s]
@chk("R107", "H-HOL summary 17064 = recomputed counts (unique / degenerate / none)")
def _(D):
    r = rows(D, "holonomy-94", 7064); s = rows(D, "holonomy-94", 17064)[0]; cl = [I(x[11]) for x in r]
    return [I(s[1]), I(s[2]), I(s[3]), I(s[4])] == [len(r), cl.count(1), cl.count(2), cl.count(0)], s[:5]
@chk("R107", "Q derived only where unique: H-HOL is COMPLEX_DEPENDENT (not REDUCTION)")
def _(D): L = jv(D); return L["T7066"]["label"].startswith("HOL_REDUCTION_COMPLEX_DEPENDENT") and L["T7066"]["class"] == 3, L["T7066"]["class"]
@chk("R107", "no supplied plane: Block B verdicts do not cite P* as derived")
def _(D): return all("supplied" not in v["label"].lower() or v["class"] != 0 for v in D["ops"]["verdicts"] if 7056 <= int(v["task"][1:]) <= 7080), True
@chk("R107", "continuum Ambrose-Singer: curvature span u(5) (rank 25), no reduction")
def _(D): r = rows(D, "continuum-94", 7075)[0]; return r[1] == "25" and r[3] == "25", r[:4]
@chk("R107", "independent type solver agrees (check_independent94)")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] in ("T7064", "T7066")]; return bool(s) and all(c["ok"] for c in s), len(s)

# ================================================================ Rule 108: real first-order computations
@chk("R108", "first-order kernel = independent recomputation (T7142)")
def _(D):
    r = rows(D, "spectral-census-94", 7129)[0]; s = [c for c in D["ind"]["checks"] if c["task"] == "T7142"]
    return bool(s) and all(c["ok"] for c in s) and s[0]["java"] == str([I(r[0]), I(r[1]), I(r[2]), I(r[3])]) and s[0]["independent"] == s[0]["java"], s[0]["java"] if s else None
@chk("R108", "S93 hard-coded zero kernel contradicted (row 7121)")
def _(D): return rows(D, "spectral-census-94", 7121)[0][0] == "1" and jv(D)["T7121"]["label"].startswith("METHOD_INVALID"), True
@chk("R108", "first-order system over the full generator set, identity included and vacuous")
def _(D): return "identity is included and vacuous" in D["spectral"] and jv(D)["T7128"]["label"].startswith("FIRST_ORDER_SYSTEM"), True
@chk("R108", "order-zero census = independent recomputation (T7127)")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] == "T7127"]; return bool(s) and all(c["ok"] for c in s), len(s)
@chk("R108", "kernel nonzero count <= order-zero count; D_F nonzero count consistent")
def _(D): r = [I(x) for x in rows(D, "spectral-census-94", 7129)[0]]; return r[1] <= r[0] and r[4] <= r[1] and r[3] > 0, r[:6]

# ================================================================ Rule 109: D_F symmetry computed (never imposed)
@chk("R109", "no invariance imposed on D_F; invariance algebra an output (T7132 INVARIANCE_OUTPUT from rows 7132/17132, independently recomputed)")
def _(D):
    v = jv(D)["T7132"]; r = rows(D, "spectral-census-94", 7132); dist = rows(D, "spectral-census-94", 17132); dpos = I(rows(D, "spectral-census-94", 7129)[0][4])
    ind = [c for c in D["ind"]["checks"] if c["task"] == "T7132"]
    ok = v["label"].startswith("INVARIANCE_OUTPUT[no invariance imposed") and len(r) == 1 and I(r[0][0]) == dpos and sum(I(x[1]) for x in dist) == dpos and len(ind) == 2 and all(c["ok"] for c in ind)
    return ok, (v["label"][:40], dpos, len(ind))
@chk("R109", "gauge constraints from unimodularity are outputs (T7137)")
def _(D): r = rows(D, "spectral-gauge-94", 7137)[0]; return I(r[0]) == I(rows(D, "spectral-census-94", 7129)[0][4]) and I(r[1]) <= I(r[0]), r[:3]
@chk("R109", "spectral code does not impose G_SM / SU(2)xU(1) on D_F")
def _(D): return not re.search(r"impose(G_?SM|Gauge|SU2)", D["spectral"]), True

# ================================================================ Rule 110: grading provenance
@chk("R110", "3 native Gamma candidates reported, none chosen (unique 0)")
def _(D): r = rows(D, "spectral-setup-94", 7123); v = jv(D)["T7123"]; return len(r) == 3 and "unique 0" in v["label"] and v["class"] == 3, len(r)
@chk("R110", "KO dimension per (Gamma, J) computed; KO depends on Gamma")
def _(D): r = rows(D, "spectral-setup-94", 7124); return len(r) == 6 and len({x[3] for x in r}) == 4, sorted({x[3] for x in r})
@chk("R110", "KO split of D_F nonzero branches sums to the total")
def _(D): r = rows(D, "spectral-census-94", 17129); return sum(I(x[2]) for x in r) == I(rows(D, "spectral-census-94", 7129)[0][4]) and sum(I(x[1]) for x in r) == I(rows(D, "spectral-census-94", 7129)[0][0]), [x[:3] for x in r]

# ================================================================ Rule 111: algebra provenance
@chk("R111", "A_F underdetermined: 5 admissible native algebras, unique 0")
def _(D): r = rows(D, "spectral-setup-94", 17126)[0]; return r[0] == "5" and r[1] == "0" and jv(D)["T7126"]["class"] == 3, r[:2]
@chk("R111", "Chamseddine-Connes is EXTERNAL_COMPARATOR only")
def _(D): v = jv(D)["T7139"]; return D["ops"]["provenance_names"][v["provenance"]] == "EXTERNAL_COMPARATOR" and v["class"] != 0, v["provenance"]
@chk("R111", "H_Q canonical from SU(Q) (dim 4, closed)")
def _(D): r = rows(D, "spectral-setup-94", 7125)[0]; return r[0] == "4" and r[1] == "1", r[:2]

# ================================================================ Rule 112: retired selectors
@chk("R112", "GIT retired by theorem: one-line excess 6k > 0, k = 1..9")
def _(D): r = rows(D, "a3-cert-94", 7085); return [(I(x[0]), I(x[1])) for x in r] == [(k, 6 * k) for k in range(1, 10)], len(r)
@chk("R112", "A3 not selected: T7100 A3_PREMISE, class UNDERDETERMINED")
def _(D): v = jv(D)["T7100"]; return v["label"].startswith("A3_PREMISE") and v["class"] == 3, v["class"]
@chk("R112", "no verdict selects A3 or uses a retired selector as native")
def _(D): return not any(re.search(r"A3_SELECTED|A3_DERIVED|SELECTED_BY_(GIT|DEG|ISOTROPY)", v["label"]) for v in D["ops"]["verdicts"]), True
@chk("R112", "AD-142 certification: 1 stable, 70 unstable of 71")
def _(D): r = rows(D, "a3-cert-94", 7084)[0]; return I(r[0]) == 71 and I(r[5]) == I(r[1]) + I(r[3]) == 70, r[:6]
@chk("R112", "stabiliser and Gram characterisations: iff on 84/84 stars, restatement only")
def _(D): a = rows(D, "a3-stab-94", 7087)[0]; g = rows(D, "a3-gram-94", 7091)[0]; return a[0] == a[1] == "84" and g[0] == g[1] == "84" and jv(D)["T7092"]["class"] == 3, (a[:2], g[:2])

# ================================================================ Rule 113: conditional branches stay typed
@chk("R113", "PS branch (supplied iota, AD-140 NOT YET) CONDITIONAL with PREMISE_SUPPLIED")
def _(D): v = jv(D)["T7108"]; return v["class"] == 1 and D["ops"]["provenance_names"][v["provenance"]] == "PREMISE_SUPPLIED" and "AD-140" in v["label"], v["class"]
@chk("R113", "X-UTENSOR / multi-direction candidates CONDITIONAL (AD-141 CANDIDATE ONLY)")
def _(D): v = jv(D)["T7176"]; return v["class"] == 1 and "AD-141" in v["label"], v["class"]
@chk("R113", "carrier terminal not native: Q_CARRIER_NOT_NATIVE")
def _(D): v = jv(D)["T7115"]; return v["label"].startswith("Q_CARRIER_NOT_NATIVE") and v["class"] == 4, v["class"]
@chk("R113", "no conditional verdict closes a native layer: every layer containing a conditional source is >= 1")
def _(D):
    L = led(D); bad = [l["layer"] for l in D["ops"]["layers"] if any((L.get(f"T{s}") or S93L.get(f"T{s}") or {"class": 2})["class"] != 0 for s in l["sources"]) and l["strict"] == 0]
    return not bad, bad
@chk("R113", "AD-142 complete catalogue: 84 stars = 71 multi-line + 13 one-line")
def _(D): r = rows(D, "a3-stab-94", 7087)[0]; return I(r[0]) == I(r[3]) + I(r[2]) == 84, r[:4]

# ================================================================ Rule 114: shape-expansion provenance
@chk("R114", "chi_k quoted from CCDR v7.10 blob 6ed06504 line 39 (S_total line 45, selector line 249)")
def _(D): r = rows(D, "chi-shape-94", 7161)[0]; v = jv(D)["T7161"]["label"]; return r[:3] == ["39", "45", "249"] and "6ed06504" in v, r[:3]
@chk("R114", "PR-TRANS94 froze the quote before results")
def _(D): p = D["pr"]["PR-TRANS94"]; s = json.dumps(p); return "6ed06504" in s and "docs/audit/evidence/session94/preregistration/PR-TRANS94.json" in D["prereg_tree"], True
@chk("R114", "box Hessian h = -1/(2k), Morse index k - 1")
def _(D): r = rows(D, "chi-shape-94", 7162); return all(F(I(x[3]), I(x[4])) == F(-1, 2 * I(x[0])) and I(x[5]) == I(x[0]) - 1 for x in r) and len(r) == 3, [x[:6] for x in r]
@chk("R114", "ellipsoid Hessian h = -(k+1)/(k(k+2))")
def _(D): r = rows(D, "chi-shape-94", 7163); return all(F(I(x[3]), I(x[4])) == F(-(I(x[0]) + 1), I(x[0]) * (I(x[0]) + 2)) for x in r) and len(r) == 3, [x[:5] for x in r]
@chk("R114", "MODE_DIRECTION_MAP ABSENT (no naming of axes)")
def _(D): v = jv(D)["T7168"]; return v["label"].startswith("MODE_DIRECTION_MAP ABSENT") and v["class"] == 4, v["class"]
@chk("R114", "both deformation families declared (volume preservation not imposed)")
def _(D): return "families" in jv(D)["T7161"]["label"] and len({x[0] for x in rows(D, "chi-shape-94", 7164)}) == 2, sorted({x[0] for x in rows(D, "chi-shape-94", 7164)})
@chk("R114", "independent chi_k series agree")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] in ("T7162", "T7163", "T7164", "T7167")]; return bool(s) and all(c["ok"] for c in s), len(s)

# ================================================================ Rule 116: upload size and completeness
@chk("R116", "no tracked file >= 20 MiB")
def _(D): return D["tel"]["git"]["tracked_over_20MiB"] == [], D["tel"]["git"]["largest_tracked_bytes"]
@chk("R116", "mathematics-coverage.json untracked and ignored; shards assemble to the legacy bytes")
def _(D): return D["tracked_cov_json"] == "" and "/mathematics-coverage.json" in D["gitignore"] and D["tel"]["git"]["coverage_store_check"] == 0, D["tracked_cov_json"]
@chk("R116", "coverage-manifest test passes with the unchanged catalogue (focused chunk)")
def _(D): f = D["tel"]["maven"]["focused"]; return f["exit"] == 0 and f["failures"] == 0 and any("ConcreteAlgebrasTest" in s["suite"] for s in f["suites"]), f["tests"]
@chk("R116", "WEB_UPLOAD_FIXUP lists the coverage shards and the deletion of mathematics-coverage.json")
def _(D): w = D["docs"]["WEB_UPLOAD_FIXUP.md"]; return "`mathematics-coverage/index.json`" in w and "`mathematics-coverage.json`" in w.split("## CONTENT")[0], True
@chk("R116", "public CONTENT check names the missing / stale paths")
def _(D): pc = D["tel"].get("release", {}).get("PUBLIC_CONTENT", {}); return pc.get("pass") is False and len(pc.get("examples", {}).get("CONTENT", [])) > 0, pc.get("classes")

# ================================================================ block results (B-H) recomputed from rows
@chk("B", "projector field: 81/81 vertices isotropic rank 5")
def _(D): r = rows(D, "projectors-94", 27056)[0]; return r[0] == r[1] == "81", r[:2]
@chk("B", "holonomy: 94 triangles, 92 defined, det 1")
def _(D): r = rows(D, "holonomy-94", 7062); return len(r) == 94 and jv(D)["T7061"]["label"].count("92") >= 2, len(r)
@chk("B", "63 fundamental cycles recorded")
def _(D): return len(rows(D, "holonomy-94", 7063)) == 63 and rows(D, "holonomy-94", 17064)[0][5] == "63", True
@chk("B", "labels: 360/360 leaves match")
def _(D): r = rows(D, "labels-94", 7068)[0]; return r[0] == r[1] == "360", r[:2]
@chk("B", "label summary 17071 recomputed from the 84 star rows")
def _(D): r = rows(D, "labels-94", 7071); s = rows(D, "labels-94", 17071)[0]; return len(r) == I(s[0]) == 84, s[:3]
@chk("B", "spin lift: det 1 on L and on the 16 for 63/63 cycles; line phases +1 on 92/92 defined triangles")
def _(D):
    r = rows(D, "spin-lift-94", 7146); t = rows(D, "spin-lift-94", 7074)
    return sum(I(x[1]) for x in r) == sum(I(x[2]) for x in r) == sum(I(x[3]) for x in r) == 63 and sum(I(x[1]) for x in t) == sum(I(x[2]) for x in t) == 92, sum(I(x[1]) for x in t)
@chk("C", "AD-142 stars 71 / 78 / 83 certified with worst excess -1 / 1 / 4")
def _(D): r = rows(D, "a3-cert-94", 7081); return [I(x[0]) for x in r] == [71, 78, 83] and [I(x[7]) for x in r] == [-1, 1, 4], [x[7] for x in r]
@chk("C", "stabiliser dim 13 iff one-line on all 84 stars")
def _(D): r = rows(D, "a3-stab-94", 7086); return len(r) == 84 and all((x[4] == "13") == (x[2] == "1") for x in r) and sum(x[2] == "1" for x in r) == 13, len(r)
@chk("D", "Spin(n) classification counts: Spin(3) 16, Spin(4) 62 reps")
def _(D): return rows(D, "spin-classes-94", 27103)[0][0] == "16" and rows(D, "spin-classes-94", 47103)[0][0] == "62" and len(rows(D, "spin-classes-94", 37103)) == 62, True
@chk("D", "native real form V_R: real dim 10, signature (10, 0)")
def _(D): r = rows(D, "carrier-94", 7105)[0]; return r[0] == "10" and r[2] == "10", r[:3]
@chk("D", "no native iota: Kahler-angle moduli dims n(n-1)/2")
def _(D): r = rows(D, "carrier-94", 7107); return len(r) == 3 and jv(D)["T7107"]["label"].startswith("NO_NATIVE_IOTA"), len(r)
@chk("E", "sector hypercharges computed Y = nQ/2 - nP/3")
def _(D): return jv(D)["T7122"]["label"].count("1/6") == 1 and len(rows(D, "spectral-setup-94", 7122)) == 6, True
@chk("E", "branch count 432 x 3 x 3 x 2 = 7776")
def _(D): return I(rows(D, "spectral-census-94", 7127)[0][0]) == 432 * 18 and rows(D, "spectral-setup-94", 27126)[0][0] == "432", True
@chk("E", "order-zero by option sums to the order-zero count")
def _(D): r = [I(x) for x in rows(D, "spectral-census-94", 7127)[0]]; return r[2] + r[3] + r[4] == r[1], r[:5]
@chk("E", "no single |Y| = 1/2 Higgs doublet (row 7134 col 3 = 0)")
def _(D): r = rows(D, "spectral-census-94", 7134)[0]; return cell(r, 3) == "0" and jv(D)["T7134"]["class"] == 4, r[:4]
@chk("E", "leptoquark blocks counted, not excluded")
def _(D): r = rows(D, "spectral-census-94", 7135)[0]; return I(r[0]) + I(r[1]) == I(rows(D, "spectral-census-94", 7129)[0][4]), r[:2]
@chk("F", "spectral flow 0 on all 63 loops")
def _(D): r = rows(D, "family-94", 7148); return sum(I(x[1]) for x in r) == 63 and all(x[2] == "1" for x in r), sum(I(x[1]) for x in r)
@chk("F", "Euler / rank-nullity on 17 components: ker - coker = index = 16 (V - E)")
def _(D): r = rows(D, "family-94", 7151); return len(r) == 17 and all(I(x[5]) - I(x[6]) == I(x[7]) == 16 * (I(x[2]) - I(x[3])) for x in r), len(r)
@chk("F", "reduced-component TrY = 0, TrY^3 = 3/4 (constraint violated)")
def _(D): r = rows(D, "family-94", 7156); return all(F(I(x[2]), I(x[3])) == 0 and F(I(x[4]), I(x[5])) == F(3, 4) for x in r) and jv(D)["T7156"]["label"].startswith("CONSTRAINT_VIOLATED"), len(r)
@chk("F", "family terminal FAMILY_UNDERDETERMINED, orientation NOT_REPRODUCED")
def _(D): L = jv(D); return L["T7157"]["class"] == 3 and L["T7150"]["label"].startswith("NOT_REPRODUCED"), True
@chk("G", "regional re-trigger strict on every tested case")
def _(D): r = rows(D, "transition-94", 7171); return all(x[2] == x[3] for x in r) and sum(I(x[2]) for x in r) == 4992, sum(I(x[2]) for x in r)
@chk("G", "OP19: agree + degenerate = total, 0 disagreements, k = 3..5")
def _(D): r = rows(D, "transition-94", 7175); return all(I(x[2]) + I(x[3]) == I(x[1]) and cell(x, 4) == "0" for x in r) and [I(x[1]) for x in r] == [64, 256, 1024], [x[:5] for x in r]
@chk("G", "fibre involution NOT_DERIVED")
def _(D): return jv(D)["T7177"]["label"].startswith("NOT_DERIVED") and jv(D)["T7178"]["label"].startswith("NOT_DERIVED"), True
@chk("H", "E8 Z5 grading: 48 + 4 x 50 = 248")
def _(D): r = rows(D, "e8-grading-94", 7181); return sum(I(x[1]) for x in r) == 248 and sorted(I(x[1]) for x in r) == [48, 50, 50, 50, 50], [x[1] for x in r]
@chk("H", "Jacobi on C(248, 3) triples, 0 failures")
def _(D): r = rows(D, "e8-grading-94", 7182)[0]; return I(r[0]) == 248 * 247 * 246 // 6 and r[1] == "0", r[:2]
@chk("H", "orbit classification BLOCKED_WITH_EXACT_REASON")
def _(D): v = jv(D)["T7184"]; return v["label"].startswith("BLOCKED_WITH_EXACT_REASON") and v["class"] == 2, v["class"]
@chk("H", "common origin SEPARATE_PROGRAMMES")
def _(D): return jv(D)["T7186"]["label"].startswith("SEPARATE_PROGRAMMES"), True
@chk("H", "STRICT layers recomputed from ledger classes and provenance")
def _(D): s = layer_recompute(D, False); return s == [l["strict"] for l in D["ops"]["layers"]], s
@chk("H", "SPLIT_ALL layers recomputed (separate, not governing)")
def _(D): s = layer_recompute(D, True); return s == [l["split_all"] for l in D["ops"]["layers"]] and rows(D, "gate-94", 17191)[0][2] == "0", s
@chk("H", "STRICT terminal label = truth table over the layers")
def _(D): s = [l["strict"] for l in D["ops"]["layers"]]; return D["ops"]["label_strict"].startswith(LABELS[label(s)] + "[") and I(rows(D, "gate-94", 17190)[0][0]) == label(s), D["ops"]["label_strict"]
@chk("H", "gate v29: 7/7 synthetic cases, 3 negative controls rejected")
def _(D): r = rows(D, "gate-94", 17192)[0]; c = rows(D, "gate-94", 7192); return r == ["7", "7", "3"] and all(x[1] == x[2] for x in c), r
@chk("H", "diagram arrows = worst class over source verdicts")
def _(D):
    L = led(D); bad = []
    for a in D["ops"]["arrows"]:
        w = max(code((L.get(f"T{s}") or S93L.get(f"T{s}") or {"class": 2})["class"]) for s in a["sources"])
        if w != a["code"]: bad.append(a["arrow"])
    return not bad and len(D["ops"]["arrows"]) == 13, bad

# ================================================================ verification / telemetry / formal
@chk("V", "independent checks all pass")
def _(D): return D["ind"]["passed"] == D["ind"]["total"] and D["ind"]["total"] >= 40, (D["ind"]["passed"], D["ind"]["total"])
@chk("V", "independent checker lists what it does not re-check")
def _(D): return len(D["ind"].get("not_rechecked", {})) >= 1, len(D["ind"].get("not_rechecked", {}))
@chk("V", "Lean: certificates check, every negative control fails")
def _(D):
    f = D["tel"]["lean"]["files"]; n = {k: v for k, v in f.items() if "NegativeControl" in k}
    return f.get("S94Certificates.lean", {}).get("exit") == 0 and len(n) == 3 and all(v["exit"] != 0 for v in n.values()), {k: v["exit"] for k, v in f.items()}
@chk("V", "focused Maven: Session94CriticalDerivationTest + coverage test pass")
def _(D): f = D["tel"]["maven"]["focused"]; return f["exit"] == 0 and f["failures"] == f["errors"] == 0 and f["tests"] >= 10, f["tests"]
@chk("V", "regression chunks s70_79, s80_86, s88_93 pass")
def _(D): m = D["tel"]["maven"]; return all(m[c]["exit"] == 0 and m[c]["failures"] == m[c]["errors"] == 0 for c in ("s70_79", "s80_86", "s88_93")), {c: m[c]["tests"] for c in ("s70_79", "s80_86", "s88_93")}
@chk("V", "all1880 scope recorded (pre-existing NPE disclosed if present)")
def _(D): a = D["tel"]["maven"].get("all1880", {}); return "exit" in a and (a["exit"] == 0 or bool(a.get("npe_excerpt")) or a["failures"] + a["errors"] > 0), a.get("exit")
@chk("V", "CI reported as CI_NOT_RUN")
def _(D): return D["tel"]["ci"] == "CI_NOT_RUN", D["tel"]["ci"]
@chk("V", "focused test contains the four S94 mutation guards (zero kernel, non-polar, supplied plane, normalisation)")
def _(D): t = D["test"]; return all(k in t for k in ("normalisationMatters()", "kernelST(", "twoPlanes(", "hard-coded zero first-order kernel")), True
@chk("M9", "writer uniqueness: no duplicated task rows in any document")
def _(D):
    dup = []
    for d, txt in D["docs"].items():
        if not d.endswith(".md"): continue
        ids = re.findall(r"^\| (T\d{4}) \|", txt, re.M); dup += [(d, i) for i in set(ids) if ids.count(i) > 1]
    return not dup, dup[:3]
@chk("M9", "block documents cover all Block B-H tasks exactly once")
def _(D):
    ids = []
    for d in DOCS[3:10]: ids += re.findall(r"^\| (T\d{4}) \|", D["docs"][d], re.M)
    return sorted(ids) == [f"T{i}" for i in range(7056, 7195) if not (7195 <= i)] and len(ids) == len(set(ids)), len(ids)

# ================================================================ release (T7203-T7207)
@chk("REL", "archive union manifest = ls-tree of the candidate")
def _(D): z = D["tel"].get("release", {}).get("ZIP_CHECK", {}); return z.get("union_equals_tree") is True and z.get("manifest_equals_tree") is True, z.get("entries")
@chk("REL", "public delta against the actual public head; dry-run = target tree")
def _(D): d = D["tel"].get("release", {}).get("DELTA", {}); return d.get("base") == PUBLIC and d.get("dry_run_equals_target") is True, d.get("dry_run_tree")
@chk("REL", "CONTENT dry-run PASS and WEB_UPLOAD PASS, no self-comparison")
def _(D):
    r = D["tel"].get("release", {}); a, b = r.get("DRYRUN_CONTENT", {}), r.get("PUBLIC_WEB", {})
    return a.get("pass") is True and b.get("pass") is True and a.get("candidate") != a.get("release") is not None, (a.get("pass"), b.get("pass"))
@chk("REL", "release tasks T7203-T7207 terminal in the ledger")
def _(D): L = led(D); return all(L[f"T{i}"]["label"].startswith("PROVEN[") for i in range(7202, 7208)), [L[f"T{i}"]["label"][:12] for i in range(7202, 7208)]
@chk("REL", "next pointer T7211 (export row 17210 and handoff)")
def _(D): return rows(D, "export-session94", 17210)[0][0] == "7211" and "T7211" in D["docs"]["SESSION94_HANDOFF.md"], True
@chk("REL", "author questions AD-149 onward, each with a default")
def _(D): h = D["docs"]["SESSION94_HANDOFF.md"]; q = re.findall(r"\*\*AD-(\d+)\*\*", h); return bool(q) and min(map(int, q)) == 149 and h.count("**Default:") >= len(q), q


def run(D):
    out = []
    for rule, name, f in C:
        try: ok, det = f(D)
        except Exception as e: ok, det = False, f"{type(e).__name__}: {e}"
        out.append({"rule": rule, "check": name, "pass": bool(ok), "detail": str(det)[:200]})
    return out


def setv(D, path, v):
    x = D
    for k in path[:-1]: x = x[k]
    x[path[-1]] = v


def rowmut(op, tag, i, col, val):
    def m(D):
        n = -1
        for r in D["ops"]["ops"][op][""]["rows"]:
            if r[0] == str(tag):
                n += 1
                if n == i:
                    while len(r) <= col + 1: r.append("0")
                    r[col + 1] = val; return
        raise KeyError((op, tag, i))
    return m


def vmut(task, key, val):
    def m(D):
        for v in D["ops"]["verdicts"]:
            if v["task"] == task: v[key] = val
        for t in D["led"]["tasks"]:
            if t["task"] == task: t[key] = val if key != "provenance" else D["ops"]["provenance_names"][val] if isinstance(val, int) else val
    return m


def stale_count(D):
    D["docs"]["SESSION94_REPORT_T7041_PLUS.md"] = re.sub(r"Verifier: \d+/\d+", "Verifier: 118/118", D["docs"]["SESSION94_REPORT_T7041_PLUS.md"])


def hard_zero(D):
    rowmut("spectral-census-94", 7129, 0, 1, "0")(D); rowmut("spectral-census-94", 7129, 0, 3, "0")(D)


def supplied_plane(D):                                      # a degenerate component declared to carry a unique plane without type support
    for r in D["ops"]["ops"]["holonomy-94"][""]["rows"]:
        if r[0] == "7064" and r[12] == "2": r[12] = "1"; return


def non_polar(D):                                           # raw projection product: T*T != lambda Pi on one edge, unitarity lost
    rowmut("kato-94", 7057, 0, 6, "0")(D)


# (name, target-check prefix, mutation)
MUT = [("hard-coded zero first-order kernel", "first-order kernel = independent", hard_zero),
       ("non-polar transport", "Kato identities", non_polar),
       ("supplied invariant plane", "invariant 2-plane class recomputed", supplied_plane),
       ("stale verifier count", "R115b", stale_count),
       ("cocycle failure claimed from holonomy", "holonomy != id reported as curvature", vmut("T7062", "label", "COCYCLE_FAILURE[holonomy != id]")),
       ("raw product feeds holonomy", "no NON_POLAR transport", vmut("T7061", "label", "NON_POLAR[raw P_y P_x] used")),
       ("H-HOL promoted", "Q derived only where unique", vmut("T7066", "class", 0)),
       ("summary miscounted", "H-HOL summary 17064", rowmut("holonomy-94", 17064, 0, 2, "3")),
       ("S93 zero kernel regression", "S93 hard-coded zero kernel", rowmut("spectral-census-94", 7121, 0, 0, "0")),
       ("D_F invariance imposed", "no invariance imposed", vmut("T7132", "label", "PROVEN[G_SM imposed on D_F]")),
       ("Gamma chosen", "3 native Gamma candidates", vmut("T7123", "label", "GAMMA_CHOSEN[unique 1]")),
       ("CC comparator promoted", "Chamseddine-Connes is EXTERNAL", vmut("T7139", "provenance", 2)),
       ("A_F selected", "A_F underdetermined", rowmut("spectral-setup-94", 17126, 0, 1, "1")),
       ("GIT selects A3", "no verdict selects A3", vmut("T7096", "label", "A3_SELECTED[by GIT]")),
       ("GIT excess wrong", "GIT retired by theorem", rowmut("a3-cert-94", 7085, 0, 1, "-1")),
       ("A3 forced", "A3 not selected", vmut("T7100", "class", 0)),
       ("PS branch native", "PS branch (supplied iota", vmut("T7108", "class", 0)),
       ("conditional closes a layer", "no conditional verdict closes", lambda D: setv(D, ["ops", "layers", 5, "strict"], 0)),
       ("chi_k misquoted", "chi_k quoted from", rowmut("chi-shape-94", 7161, 0, 0, "40")),
       ("mode direction named", "MODE_DIRECTION_MAP ABSENT", vmut("T7168", "label", "MODE_DIRECTION_MAP DERIVED[x axis]")),
       ("box Hessian wrong", "box Hessian", rowmut("chi-shape-94", 7162, 0, 3, "-2")),
       ("file over 20 MiB", "no tracked file >= 20 MiB", lambda D: setv(D, ["tel", "git", "tracked_over_20MiB"], ["mathematics-coverage.json"])),
       ("coverage json re-tracked", "mathematics-coverage.json untracked", lambda D: setv(D, ["tracked_cov_json"], "mathematics-coverage.json")),
       ("missing paths not named", "public CONTENT check names", lambda D: setv(D, ["tel", "release", "PUBLIC_CONTENT", "examples", "CONTENT"], [])),
       ("PREREG touches src/main", "S94-PREREG has no groupimp", lambda D: setv(D, ["tel", "git", "prereg_src_main_changes"], 3)),
       ("PREREG after FLOW", "S94-PREREG is an ancestor", lambda D: setv(D, ["tel", "git", "prereg_is_ancestor_of_flow"], False)),
       ("merge parent wrong", "S94-MERGE parents", lambda D: setv(D, ["tel", "git", "parents", "S94-MERGE"], ["0608b0b4fe3bf9dd6a44a5c8043cf018a82d553e", S93F])),
       ("non-terminal star", "every star terminal", vmut("T7090", "label", "UNRESOLVED[x]")),
       ("ledger edited", "Java verdicts copied verbatim", lambda D: D["led"]["tasks"][20].__setitem__("label", "PROVEN[edited]")),
       ("number not in rows", "every number >= 13", lambda D: D["ops"]["verdicts"][5].__setitem__("label", D["ops"]["verdicts"][5]["label"] + " 987654")),
       ("STRICT layer edited", "STRICT layers recomputed", lambda D: setv(D, ["ops", "layers", 0, "strict"], 0)),
       ("SPLIT_ALL governs", "SPLIT_ALL layers recomputed", rowmut("gate-94", 17191, 0, 2, "1")),
       ("gate case failed", "gate v29", rowmut("gate-94", 17192, 0, 1, "6")),
       ("arrow edited", "diagram arrows", lambda D: setv(D, ["ops", "arrows", 0, "code"], 2)),
       ("OP19 disagreement", "OP19: agree", rowmut("transition-94", 7175, 0, 4, "1")),
       ("E8 dims", "E8 Z5 grading", rowmut("e8-grading-94", 7181, 0, 1, "49")),
       ("unregistered op", "every exported op is a registered", lambda D: D["ops"]["ops"].__setitem__("phantom-94", {"": {"rows": []}})),
       ("phantom tsv op", "every op registered in", lambda D: D["tsv"].append("phantom-94")),
       ("Lean negative control passes", "Lean: certificates", lambda D: D["tel"]["lean"]["files"]["S94NegativeControl1.lean"].__setitem__("exit", 0)),
       ("focused fails", "focused Maven", lambda D: D["tel"]["maven"]["focused"].__setitem__("failures", 1)),
       ("regression fails", "regression chunks", lambda D: D["tel"]["maven"]["s80_86"].__setitem__("exit", 1)),
       ("CI claimed", "CI reported", lambda D: setv(D, ["tel", "ci"], "PASSED")),
       ("independent mismatch", "independent checks all pass", lambda D: setv(D, ["ind", "passed"], D["ind"]["total"] - 1)),
       ("duplicate task row", "writer uniqueness", lambda D: D["docs"].__setitem__("docs/audit/A3_S94.md", D["docs"]["docs/audit/A3_S94.md"] + "| T7081 | dup |\n")),
       ("zip union broken", "archive union manifest", lambda D: setv(D, ["tel", "release", "ZIP_CHECK", "union_equals_tree"], False)),
       ("delta against stale head", "public delta against", lambda D: setv(D, ["tel", "release", "DELTA", "base"], "0608b0b4fe3bf9dd6a44a5c8043cf018a82d553e")),
       ("author question without default", "author questions AD-149", lambda D: D["docs"].__setitem__("SESSION94_HANDOFF.md", D["docs"]["SESSION94_HANDOFF.md"].replace("**Default:", "Default", 1))),
       ("errata missing", "errata M1-M10", lambda D: setv(D, ["errata"], D["errata"].replace("M10", "Mx"))),
       ("AD pending miscount", "author decisions", lambda D: setv(D, ["ad", "pending"], ["AD-85"]))]


def post_checks(D, n_total):
    """R115a fixpoint and R115b committed count; returned as checks so they are counted."""
    out = []
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S94_OUT=tmp); p = subprocess.run([sys.executable, str(ROOT / "tools/session94/write_session94.py")], env=env, capture_output=True, text=True)
        diff = [d for d in DOCS if not (Path(tmp) / d).exists() or not filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False)] if p.returncode == 0 else ["writer failed"]
        out.append({"rule": "R115a", "check": "committed documents equal a fresh writer run (fixpoint)", "pass": not diff, "detail": str(diff)[:200] + p.stderr[-200:]})
    out.append({"rule": "R115b", "check": "R115b committed report and VERIFY record show this run's check count", "pass": r115b(D, n_total)[0], "detail": str(r115b(D, n_total)[1])})
    return out


def r115b(D, n_total):
    m = re.search(r"Verifier: (\d+)/(\d+) checks", D["docs"]["SESSION94_REPORT_T7041_PLUS.md"])
    return bool(m) and int(m.group(2)) == n_total and D["ver"].get("n") == n_total and int(m.group(1)) == D["ver"].get("passed"), m.groups() if m else None


C.append(("R115b", "R115b committed report and VERIFY record show this run's check count", lambda D: r115b(D, len(C) + N_POST - 1)))


def main():
    D = load(); res = run(D)
    n_total = len(res) + N_POST - 1                                            # R115b is in C (for the mutation suite) and in the post-checks: count once
    res = [r for r in res if r["rule"] != "R115b"] + post_checks(D, n_total)
    killed = 0; mres = []
    for name, prefix, m in MUT:
        i = next(k for k, c in enumerate(C) if c[1].startswith(prefix)); D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"mutant": name, "target": C[i][1], "killed": not ok}); killed += (not ok)
    rules_new = sorted({r["rule"] for r in res if re.fullmatch(r"R1(0[5-9]|1[0-6])[ab]?", r["rule"])})
    neg = sorted({C[next(k for k, c in enumerate(C) if c[1].startswith(p))][0] for _, p, _ in MUT})
    out = {"session": 94, "n": len(res), "passed": sum(r["pass"] for r in res), "mutants": len(MUT), "killed": killed,
           "mutation_names": [m["mutant"] for m in mres if m["killed"]], "uniqueness": next(r["pass"] for r in res if r["check"].startswith("writer uniqueness")),
           "fixpoint": next(r["pass"] for r in res if r["rule"] == "R115a"), "rules_105_116_positive": rules_new, "rules_with_negative_tests": neg, "checks": res, "mutations": mres}
    (EV / "TASK7041_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["mutant"], "->", m["target"])
    print(f"verify_session94: {out['passed']}/{out['n']} checks, mutants killed {killed}/{len(MUT)}")
    sys.exit(0 if out["passed"] == out["n"] and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
