#!/usr/bin/env python3
"""Session 91 verifier (T6694). Reads JSON evidence (OPS_ROWS, TASK_LEDGER, TASK_PLAN, STRUCT91, NARRATIVE_MAP, TELEMETRY, CHECK_INDEPENDENT, preregistration),
the registration sources (ops*.tsv, CCDRFinitePathSession*Operations.java, DAOModuleFlow.java, concrete-catalog.tsv, mathematics-coverage.json) and git facts.
Every check is a function of the loaded data D; the mutation suite perturbs a copy of D and requires the targeted check to fail.
Writes docs/audit/evidence/session91/TASK6531_PLUS_VERIFY.json; exit 1 on any failed check or surviving mutant."""
import json, copy, os, subprocess, sys, tempfile, filecmp
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session91"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
G = ROOT / "groupimp"


def load():
    D = {"ops": J(EV / "TASK6531_PLUS_OPS_ROWS.json"), "led": J(EV / "TASK6531_PLUS_TASK_LEDGER.json"), "plan": J(EV / "TASK6531_PLUS_TASK_PLAN.json"), "struct": J(EV / "TASK6531_PLUS_STRUCT91.json"),
         "narr": J(EV / "TASK6531_PLUS_NARRATIVE_MAP.json"), "tel": J(EV / "TASK6531_PLUS_TELEMETRY.json"), "ind": J(EV / "TASK6531_PLUS_CHECK_INDEPENDENT.json"),
         "pr": {p.stem: J(p) for p in sorted((EV / "preregistration").glob("PR-*.json"))}, "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S91.json"),
         "tsv": {s: [l.split("\t")[0] for l in (ROOT / f"tools/session{s}/ops{s}.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")] for s in (89, 90, 91)},
         "regsrc": {s: (G / f"src/main/java/algebra/concrete/CCDRFinitePathSession{s}Operations.java").read_text() for s in (89, 90, 91)},
         "flow": (G / "src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(), "catalog": (G / "src/test/resources/mathematics/concrete-catalog.tsv").read_text(),
         "coverage": {c["id"] for c in J(ROOT / "mathematics-coverage.json")["concepts"]}, "report": (ROOT / "SESSION91_REPORT_T6531_PLUS.md").read_text() if (ROOT / "SESSION91_REPORT_T6531_PLUS.md").exists() else "",
         "handoff": (ROOT / "SESSION91_HANDOFF.md").read_text() if (ROOT / "SESSION91_HANDOFF.md").exists() else ""}
    D["prereg_tree"] = subprocess.run(["git", "ls-tree", "-r", "--name-only", "S91-PREREG", "docs/audit/evidence/session91/preregistration"], cwd=ROOT, capture_output=True, text=True).stdout.split()
    return D


def rows(D, op, tag):
    return [r[1:] for r in D["ops"]["ops"][op][""]["rows"] if r[0] == str(tag)]


I = lambda x: int(x.split("/")[0]) if "/" not in x else None
led = lambda D: {t["task"]: t for t in D["led"]["tasks"]}
WEAK = {0, 5, 6, 7}


def pidx(D, name):
    return D["ops"]["provenance_names"].index(name)


def layer_recompute(D, split):
    L = led(D); out = []
    for lay in D["ops"]["layers"]:
        cs = []
        for s in lay["sources"]:
            t = L.get(f"T{s}"); c = 4 if t is None else t["class"]; p = None if t is None else pidx(D, t["provenance"])
            if split and p in (0, 5): c = min(c, 1)
            cs.append((c, p))
        w = max(c for c, _ in cs)
        if not split and w == 0 and all(p in WEAK for _, p in cs): w = 1
        out.append(w)
    return out


def gate(ls): return 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2


def reach(D, src, dst):
    dep = {t["id"]: t["deps"] for t in D["plan"]["tasks"]}; seen, fr = set(), [src]
    while fr:
        x = fr.pop()
        if x == dst: return True
        for d in dep.get(x, []):
            if d not in seen: seen.add(d); fr.append(d)
    return False


TERMINAL = lambda D: set(range(len(D["ops"]["class_names"]))) - {5}
C = []


def chk(rule, name):
    def deco(f): C.append((rule, name, f)); return f
    return deco


# ---------------- Rule 55
@chk("R55", "ledger has exactly T6531..T6700, one verdict each")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(6531, 6701)], len(ids)
@chk("R55", "star set equals the frozen plan (92)")
def _(D): return {t["task"] for t in D["led"]["tasks"] if t["star"]} == {t["id"] for t in D["plan"]["tasks"] if t["star"]} and D["plan"]["stars"] == 92, D["plan"]["stars"]
@chk("R55", "every star task has a terminal class and no unresolved / unmet label")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and (t["class"] not in TERMINAL(D) or t["label"].startswith("UNRESOLVED") or "condition not met" in t["label"])]; return not bad, bad
@chk("R55", "Java star discipline row (diagram-91 #6682): 83/83, 0 violations")
def _(D): r = rows(D, "diagram-91", 6682)[0]; return r[0] == r[1] and r[2] == "0", r[:3]
@chk("R55", "ledger rule55_violations empty")
def _(D): return D["led"]["rule55_violations"] == [], D["led"]["rule55_violations"]
# ---------------- Rule 56
@chk("R56", "S91-PREREG is an ancestor of S91-FLOW")
def _(D): return D["tel"]["git"]["prereg_is_ancestor_of_flow"] is True, D["tel"]["git"]["prereg_is_ancestor_of_flow"]
@chk("R56", "S91-PREREG changes nothing under groupimp/src/main")
def _(D): return D["tel"]["git"]["prereg_src_main_changes"] == 0, D["tel"]["git"]["prereg_src_main_changes"]
@chk("R56", "all seven PR files frozen_before_results and committed in S91-PREREG")
def _(D): ok = len(D["pr"]) == 7 and all(v.get("frozen_before_results") is True for v in D["pr"].values()) and all(f"docs/audit/evidence/session91/preregistration/{k}.json" in D["prereg_tree"] for k in D["pr"]); return ok, sorted(D["pr"])
@chk("R56", "FLOW carries the implementation (src/main changes > 0)")
def _(D): return D["tel"]["git"]["flow_src_main_changes"] > 0, D["tel"]["git"]["flow_src_main_changes"]
# ---------------- Rule 60
@chk("R60", "orientation overlaps non-empty (#6621 counts > 0, #empty = 0)")
def _(D): r = rows(D, "orientation-91", 6621)[0]; return all(int(x) > 0 for x in r[:5]) and r[5] == "0", r[:6]
@chk("R60", "selection overlaps non-empty (matching-91 #6587)")
def _(D): r = rows(D, "matching-91", 6587)[0]; return all(int(x) > 0 for x in r[:3]) and r[3] == "0", r[:4]
@chk("R60", "independent overlap recount agrees (check_independent E1)")
def _(D): e = [c for c in D["ind"]["checks"] if c["check"].startswith("E1")]; return bool(e) and all(c["pass"] for c in e), len(e)
# ---------------- Rule 61
@chk("R61", "zip union manifest equals the tree (path, mode, blob)")
def _(D): z = D["tel"]["release"].get("zip", {}); return z.get("union_equals_tree") is True and z.get("entries") == z.get("tree_entries"), (z.get("entries"), z.get("tree_entries"))
@chk("R61", "public-tree check: public ref fails, candidate passes")
def _(D): p = D["tel"]["release"].get("public_tree", {}); return p.get("public_expected_fail") is True and p.get("candidate_pass") is True, (p.get("public_expected_fail"), p.get("candidate_pass"))
@chk("R61", "bundle verifies and carries session80-86, 88-91 refs")
def _(D): b = D["tel"]["release"].get("bundle", {}); need = {f"session{i}" for i in list(range(80, 87)) + list(range(88, 92))}; return b.get("verify_ok") is True and need <= set(b.get("refs", [])), sorted(set(need) - set(b.get("refs", [])))
# ---------------- Rule 64
@chk("R64", "diagram arrows recomputed from S91 ledger classes (worst over sources, missing = NOT_DERIVED)")
def _(D):
    L = led(D); got = [max((L[f"T{s}"]["class"] if f"T{s}" in L else 4) for s in a["sources"]) for a in D["ops"]["arrows"]]; return got == [a["class"] for a in D["ops"]["arrows"]], got
@chk("R64", "every arrow source is a Session 91 task")
def _(D): return all(6531 <= s <= 6700 for a in D["ops"]["arrows"] for s in a["sources"]), len(D["ops"]["arrows"])
@chk("R64", "STRUCT91 arrows equal the recomputed classes")
def _(D): cn = D["ops"]["class_names"]; return all(D["struct"]["arrows"][a["arrow"]] == cn[a["class"]] for a in D["ops"]["arrows"]), len(D["struct"]["arrows"])
@chk("R64", "STRICT layers recomputed (worst + Rule 47 cap) equal Java")
def _(D): got = layer_recompute(D, False); return got == [l["strict"] for l in D["ops"]["layers"]], got
@chk("R64", "SPLIT_ALL layers recomputed equal Java")
def _(D): got = layer_recompute(D, True); return got == [l["split_all"] for l in D["ops"]["layers"]], got
@chk("R64", "STRICT gate code recomputed equals gate-91 #16674 and STRUCT91")
def _(D): g = gate(layer_recompute(D, False)); return g == int(rows(D, "gate-91", 16674)[0][0]) == D["struct"]["strict"]["code"], g
@chk("R64", "SPLIT_ALL reported separately, does not govern, AD-85 pending")
def _(D): s = D["struct"]["split_all"]; ad = {d["id"]: d for d in D["ad"]["decisions"]}; return s["governs"] is False and "PENDING" in ad["AD-85"]["status"] and rows(D, "gate-91", 16675)[0][2] == "0", s["governs"]
# ---------------- Rule 65 / 70 family firewall
@chk("R65", "forbidden-source scan: 0 forbidden sources, family numbers from the Bott character only")
def _(D): r = rows(D, "family-frame-91", 6653)[0]; return r[2] == "0" and r[0] == r[1], r[:3]
@chk("R65", "no family multiplicity promoted: FAMILY layer and T6664 not class 0 while the multiplicity code is index-only")
def _(D): code = rows(D, "family-frame-91", 6652)[0][0]; L = led(D); fam = next(l for l in D["ops"]["layers"] if l["layer"] == "FAMILY"); return not (code != "1" and (L["T6664"]["class"] == 0 or fam["strict"] == 0)), code
@chk("R70", "vertical family conditions: elliptic vertical Dolbeault on the complex route, no vertical spin^c on the real route")
def _(D): r = {x[0]: x for x in rows(D, "family-frame-91", 6649)}; return r["1"][7] == "1" and r["2"][4] == "0", (r["1"][7], r["2"][4])
@chk("R70", "index without multiplicity theorem is not PROVEN (T6652 class != 0)")
def _(D): return led(D)["T6652"]["class"] != 0, led(D)["T6652"]["class"]
# ---------------- Rule 66 Q-type gate
@chk("R66", "Q type established on all vertices and traversals (tensor-catalogue #6573)")
def _(D): r = rows(D, "tensor-catalogue-91", 6573)[0]; return r[0] == r[1] and r[4] == r[5], r[:6]
@chk("R66", "every q_type_dependent task depends transitively on T6573")
def _(D): bad = [t["id"] for t in D["plan"]["tasks"] if t.get("q_type_dependent") and t["id"] != "T6573" and not reach(D, t["id"], "T6573")]; return not bad, bad
@chk("R66", "family carrier T6642 depends on T6573")
def _(D): return reach(D, "T6642", "T6573"), True
# ---------------- Rule 67 full stabiliser
@chk("R67", "full STAR-FRAME stabiliser order = 2^5 |Pi| at each frame vertex")
def _(D): rs = rows(D, "star-frame-91", 6575); return bool(rs) and all(int(r[6]) == 32 * int(r[3]) for r in rs), [(r[3], r[6]) for r in rs]
@chk("R67", "building stabiliser not assumed S5 (|Pi| != 120)")
def _(D): return all(r[2] != "120" for r in rows(D, "star-frame-91", 6578)), [r[2] for r in rows(D, "star-frame-91", 6578)]
# ---------------- Rule 68 holonomy layers
@chk("R68", "full holonomy, phase kernel and permutation image reported separately")
def _(D): return bool(rows(D, "holonomy-91", 6607)) and bool(rows(D, "fock-holonomy-91", 16607)) and bool(rows(D, "holonomy-91", 16605)), True
@chk("R68", "Fock order = permutation image x sign kernel (not hardcoded)")
def _(D): r = rows(D, "fock-holonomy-91", 16607)[0]; return int(r[1]) == int(r[3]) * int(r[4]), r[1:5]
@chk("R68", "Fock group identified correctly: twisted (all elements prod eps = sgn pi), not standard W(D5)")
def _(D): r = rows(D, "fock-holonomy-91", 16607)[0]; return r[8] == r[1] and r[7] != r[1], (r[7], r[8])
@chk("R68", "independent W(B5) argument agrees (check_independent D1)")
def _(D): e = [c for c in D["ind"]["checks"] if c["check"].startswith("D1")]; return len(e) == 3 and all(c["pass"] for c in e), len(e)
# ---------------- Rule 69 modification classes
@chk("R69", "Levi reduction reported per component with witness and class-C extra structure (holonomy-91 #6609)")
def _(D): r = rows(D, "holonomy-91", 6609)[0]; return int(r[3]) + int(r[4]) == int(rows(D, "holonomy-91", 16606)[0][2]), r[:6]
@chk("R69", "TRANSPORT_FIELD layer not PROVEN while a Levi-irreducible witness exists")
def _(D): r = rows(D, "holonomy-91", 6609)[0]; tf = next(l for l in D["ops"]["layers"] if l["layer"] == "TRANSPORT_FIELD"); return not (int(r[3]) > 0 and tf["strict"] == 0), (r[3], tf["strict"])
# ---------------- narrative / writer
@chk("NARR", "every narrative entry resolves to its JSON value")
def _(D):
    bad = []
    for e in D["narr"]["entries"]:
        op, rest = e["path"][4:].split("#"); tag, occ, col = rest.split("[")[0], int(rest.split("[")[1][:-1]), int(rest.split("[")[2][:-1])
        if rows(D, op, tag)[occ][col] != e["value"]: bad.append(e["path"])
    return not bad and len(D["narr"]["entries"]) > 0, bad[:5]
@chk("NARR", "report has 45 numbered tables and STRICT terminal from STRUCT91")
def _(D): import re; return len(re.findall(r"^## \d+\. ", D["report"], re.M)) == 45 and D["struct"]["strict"]["terminal"] in D["report"], True
@chk("NARR", "handoff sets next pointer T6701")
def _(D): return "T6701" in D["handoff"] and int(rows(D, "export-session91", 16688)[0][0]) == 6701, True
# ---------------- registrations
@chk("REG", "ops89/90/91 registered, flow-reachable, catalogued, coverage records")
def _(D):
    miss = []
    for s, names in D["tsv"].items():
        for n in names:
            if f'"{n}"' not in D["regsrc"][s]: miss.append(("reg", n))
            if f'performAlgebraTransfer("CCDRFinitePath.{n}")' not in D["flow"]: miss.append(("flow", n))
            if f"CCDRFinitePath.{n}\t" not in D["catalog"]: miss.append(("catalog", n))
            if f"concrete-operation.CCDRFinitePath.{n}" not in D["coverage"]: miss.append(("coverage", n))
    return not miss, f"{sum(len(v) for v in D['tsv'].values())} ops; missing {miss[:4]}"
@chk("REG", "every Session 91 op exported with certificate rows")
def _(D): return set(D["tsv"][91]) == set(D["ops"]["ops"]) and all(D["ops"]["ops"][n][""]["rows"] for n in D["tsv"][91]), len(D["ops"]["ops"])
@chk("REG", "every Java verdict source is a registered Session 91 op")
def _(D): return all(v["source"] in D["tsv"][91] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
# ---------------- read sets / provenance
@chk("READ", "CascadeState declares 7 read sets (cascade-state-91 #16546) as frozen in PR-STATE91")
def _(D): return len(rows(D, "cascade-state-91", 16546)) == 7 == len(D["pr"]["PR-STATE91"]["read_sets"]), len(rows(D, "cascade-state-91", 16546))
@chk("PROV", "every ledger entry carries a known provenance")
def _(D): return all(t["provenance"] in D["ops"]["provenance_names"] for t in D["led"]["tasks"]), True
@chk("PROV", "UPDATE: T6557 EXPLICIT_USER_DECISION (AD-104), T6551 THEOREM")
def _(D): L = led(D); return L["T6557"]["provenance"] == D["ops"]["provenance_names"][5] and L["T6551"]["provenance"] == D["ops"]["provenance_names"][1], (L["T6557"]["provenance"], L["T6551"]["provenance"])
@chk("PROV", "Rule 47: no class-0 layer rests only on weak provenance")
def _(D):
    L = led(D); bad = [l["layer"] for l in D["ops"]["layers"] if l["strict"] == 0 and all(pidx(D, L[f"T{s}"]["provenance"]) in WEAK for s in l["sources"])]; return not bad, bad
@chk("PROV", "ledger classes of Java tasks equal the Java verdicts")
def _(D): L = led(D); return all(L[v["task"]]["class"] == v["class"] and L[v["task"]]["label"] == v["label"] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
# ---------------- runs
@chk("RUN", "independent checks all pass")
def _(D): return D["ind"]["n"] > 0 and D["ind"]["passed"] == D["ind"]["n"], (D["ind"]["passed"], D["ind"]["n"])
@chk("RUN", "Lean: certificates check, every negative control fails")
def _(D): f = D["tel"]["lean"]["files"]; return bool(f) and all((v["exit"] != 0) == v["expect_fail"] for v in f.values()) and any(v["expect_fail"] for v in f.values()), {k: v["exit"] for k, v in f.items()}
@chk("RUN", "focused Maven exit 0, 0 failures / errors")
def _(D): m = D["tel"]["maven"].get("focused", {}); return m.get("exit") == 0 and m.get("failures") == 0 and m.get("errors") == 0 and m.get("tests", 0) > 0, (m.get("tests"), m.get("exit"))
@chk("RUN", "regression chunks S70-S91 exit 0")
def _(D): ch = {k: v for k, v in D["tel"]["maven"].items() if k.startswith("s")}; return len(ch) >= 3 and all(v["exit"] == 0 and v["failures"] == 0 and v["errors"] == 0 for v in ch.values()), {k: v["exit"] for k, v in ch.items()}
@chk("RUN", "CI reported as CI_NOT_RUN")
def _(D): return D["tel"]["ci"] == "CI_NOT_RUN", D["tel"]["ci"]


def run(D):
    out = []
    for rule, name, f in C:
        try: ok, det = f(D)
        except Exception as e: ok, det = False, f"exception {type(e).__name__}: {e}"
        out.append({"rule": rule, "check": name, "pass": bool(ok), "detail": str(det)[:300]})
    return out


def find(name): return next(i for i, c in enumerate(C) if c[1] == name)


def setv(D, path, v):
    x = D
    for k in path[:-1]: x = x[k]
    x[path[-1]] = v


def rowmut(op, tag, col, val):
    def m(D):
        for r in D["ops"]["ops"][op][""]["rows"]:
            if r[0] == str(tag): r[col + 1] = val; return
    return m


def ledmut(task, key, val):
    def m(D):
        for t in D["led"]["tasks"]:
            if t["task"] == task: t[key] = val
    return m


MUT = [("ledger has exactly", lambda D: D["led"]["tasks"].pop()),
       ("star set equals", ledmut("T6531", "star", True)),
       ("every star task has a terminal", ledmut("T6557", "label", "UNRESOLVED[x]")),
       ("Java star discipline", rowmut("diagram-91", 6682, 2, "1")),
       ("ledger rule55_violations", lambda D: setv(D, ["led", "rule55_violations"], ["T6557"])),
       ("S91-PREREG is an ancestor", lambda D: setv(D, ["tel", "git", "prereg_is_ancestor_of_flow"], False)),
       ("S91-PREREG changes nothing", lambda D: setv(D, ["tel", "git", "prereg_src_main_changes"], 1)),
       ("all seven PR files", lambda D: D["prereg_tree"].clear()),
       ("orientation overlaps non-empty", rowmut("orientation-91", 6621, 0, "0")),
       ("selection overlaps non-empty", rowmut("matching-91", 6587, 3, "1")),
       ("zip union manifest", lambda D: setv(D, ["tel", "release", "zip", "union_equals_tree"], False)),
       ("public-tree check", lambda D: setv(D, ["tel", "release", "public_tree", "candidate_pass"], False)),
       ("diagram arrows recomputed", ledmut("T6619", "class", 0)),
       ("every arrow source", lambda D: D["ops"]["arrows"][0]["sources"].append(6200)),
       ("STRICT layers recomputed", lambda D: setv(D, ["ops", "layers", 0, "strict"], 0)),
       ("SPLIT_ALL layers recomputed", lambda D: setv(D, ["ops", "layers", 2, "split_all"], 1)),
       ("STRICT gate code", rowmut("gate-91", 16674, 0, "1")),
       ("SPLIT_ALL reported separately", lambda D: setv(D, ["struct", "split_all", "governs"], True)),
       ("forbidden-source scan", rowmut("family-frame-91", 6653, 2, "1")),
       ("no family multiplicity promoted", ledmut("T6664", "class", 0)),
       ("index without multiplicity", ledmut("T6652", "class", 0)),
       ("Q type established", rowmut("tensor-catalogue-91", 6573, 1, "80")),
       ("full STAR-FRAME stabiliser", rowmut("star-frame-91", 6575, 6, "120")),
       ("building stabiliser not assumed", rowmut("star-frame-91", 6578, 2, "120")),
       ("Fock order", rowmut("fock-holonomy-91", 16607, 1, "3840")),
       ("Fock group identified", rowmut("fock-holonomy-91", 16607, 7, "1920")),
       ("TRANSPORT_FIELD layer not PROVEN", lambda D: setv(D, ["ops", "layers", 4, "strict"], 0)),
       ("every narrative entry", lambda D: D["narr"]["entries"][0].__setitem__("value", "-999")),
       ("ops89/90/91 registered", lambda D: D["tsv"][91].append("phantom-91")),
       ("UPDATE: T6557", ledmut("T6557", "provenance", "THEOREM")),
       ("ledger classes of Java tasks", ledmut("T6609", "class", 1)),
       ("Lean: certificates", lambda D: D["tel"]["lean"]["files"]["S91NegativeControl1.lean"].__setitem__("exit", 0)),
       ("focused Maven", lambda D: D["tel"]["maven"]["focused"].__setitem__("failures", 1)),
       ("CI reported", lambda D: setv(D, ["tel", "ci"], "PASSED"))]


def main():
    D = load(); res = run(D)
    # writer regeneration: the committed documents must equal a fresh run of the writer
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S91_OUT=tmp); p = subprocess.run([sys.executable, str(ROOT / "tools/session91/write_session91.py")], env=env, capture_output=True, text=True)
        docs = ["SESSION91_REPORT_T6531_PLUS.md", "SESSION91_HANDOFF.md", "docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md", "docs/audit/STATE_UPDATE_S91.md", "docs/audit/Q_SELECTION_S91.md",
                "docs/audit/VERTEX_TRANSPORT_S91.md", "docs/audit/ORIENTATION_S91.md", "docs/audit/FAMILY_FRAME_SPACE_S91.md", "docs/audit/PROVENANCE_S91.md", "docs/audit/evidence/session91/TASK6531_PLUS_TASK_LEDGER.json"]
        same = p.returncode == 0 and all(filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False) for d in docs)
        res.append({"rule": "NARR", "check": "committed documents equal a fresh writer run (no hand edits)", "pass": same, "detail": p.stderr[-200:]})
    killed = 0; mres = []
    for prefix, m in MUT:
        i = next(k for k, c in enumerate(C) if c[1].startswith(prefix)); D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"target": C[i][1], "killed": not ok}); killed += (not ok)
    out = {"session": 91, "n": len(res), "passed": sum(r["pass"] for r in res), "mutants": len(MUT), "killed": killed, "checks": res, "mutations": mres}
    (EV / "TASK6531_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["target"])
    print(f"verify_session91: {out['passed']}/{out['n']} checks, mutants killed {killed}/{len(MUT)}")
    sys.exit(0 if out["passed"] == out["n"] and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
