#!/usr/bin/env python3
"""Session 89 verifier (T6353-T6355). Structural audit of the committed evidence, the registry and the sources:
V1 PR hashes / prompt hash; V2 semantic freeze (PR-SEM89 == Java export); V3 registry-derived source list (ops89.tsv == registration == DAOModuleFlow == catalogue ==
coverage); V4 prohibited-literal / name-keyed scan of the Session 89 flow sources (rules 41-43); V5 errata quotes present verbatim in Session88Flow.java; V6 comparator ran
after frozen LOCAL / flow hashes; V7 task ledger (170, 55 stars, DAG); V8 author decisions (AD-87 answered, defaults labelled); V9 Session87 not fabricated; V10 formal files;
V11 terminal recomputed; V12 output classes computed (not index keyed). Then mutation tests: each mutant must be caught by the corresponding check."""
import copy, hashlib, json, re, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session89"
PR = EV / "preregistration"
J = ROOT / "groupimp/src/main/java/mathematics/jordan"


def canon(o):
    return json.dumps(o, sort_keys=True, ensure_ascii=False, separators=(",", ":"))


def sha(o):
    return hashlib.sha256(canon(o).encode()).hexdigest()


def load():
    d = {"ledger": json.loads((EV / "TASK6191_PLUS_PREREGISTRATION_LEDGER.json").read_text()), "pr": {}, "sem": json.loads((EV / "TASK6191_PLUS_SEMANTICS.json").read_text()),
         "cmp": json.loads((EV / "TASK6191_PLUS_COMPARATOR.json").read_text()), "flow": json.loads((EV / "TASK6191_PLUS_FLOW_OUTPUTS.json").read_text()),
         "lh": json.loads((EV / "TASK6191_PLUS_LOCAL_HASHES.json").read_text()), "tasks": json.loads((PR / "TASK_LEDGER_S89.json").read_text()),
         "ad": json.loads((ROOT / "docs/audit/AUTHOR_DECISIONS_S89.json").read_text()), "prompt": (ROOT / "docs/prompts/SESSION89_PROMPT_T6191-T6360.md").read_bytes(),
         "ops": [l.split("\t") for l in (ROOT / "tools/session89/ops89.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")],
         "reg": (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession89Operations.java").read_text(),
         "flowf": (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(),
         "cat": (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(),
         "cov": {r["id"] for r in json.loads((ROOT / "mathematics-coverage.json").read_text())["concepts"]},
         "src": {p.name: p.read_text() for p in sorted(J.glob("Session89*.java"))}, "s88flow": (J / "Session88Flow.java").read_text(),
         "errata": (ROOT / "docs/audit/ERRATA_S88_IN_S89.md").read_text(), "formal": {p.name: p.read_text() for p in sorted((ROOT / "formal/session89").glob("*.lean"))},
         "opsrows": json.loads((EV / "TASK6191_PLUS_OPS_ROWS.json").read_text())}
    for p in PR.glob("PR-*.json"):
        d["pr"][p.stem] = json.loads(p.read_text())
    return d


def v1(d):
    ok = all(sha(d["pr"][k]) == h for k, h in d["ledger"]["pr_hashes"].items()) and hashlib.sha256(d["prompt"]).hexdigest() == d["ledger"]["prompt_sha256"]
    return ok, f"{len(d['ledger']['pr_hashes'])} PR objects"


def v2(d):
    s, p = d["sem"], d["pr"]["PR-SEM89"]
    rules = [[r["id"], r["conclusion"], ",".join(r["premises"]), r["tag"]] for r in s["rules"]]
    ok = s["pool"] == p["pool"] and s["steps"] == p["steps"] and s["atoms"] == p["atoms"] and rules == p["rules"] and s["atom_objects"] == p["atom_objects"]
    return ok, f"{len(p['atoms'])} atoms, {len(p['rules'])} rules, {len(p['atom_objects'])} role objects"


def v3(d):
    names = [o[0] for o in d["ops"]]
    miss = [n for n in names if f'"{n}"' not in d["reg"] or f'"CCDRFinitePath.{n}"' not in d["flowf"] or f"CCDRFinitePath.{n}\t" not in d["cat"] or f"concrete-operation.CCDRFinitePath.{n}" not in d["cov"]]
    exported = set(d["opsrows"]["ops"]) | set(d["cmp"]["ops"])
    meth = [o[1].rsplit(".", 1) for o in d["ops"]]
    nosrc = [m for c, m in meth if f"public static RationalMatrix {m}(" not in d["src"].get(c.rsplit(".", 1)[1] + ".java", "")]
    return not miss and set(names) == exported and not nosrc, f"{len(names)} ops; missing {miss}; not exported {set(names) - exported}; no source {nosrc}"


PROHIBITED = [(r'P\.contains\("', "name-keyed premise test (rule 41)"), (r'\? 3 :', "literal family count (rule 42)"), (r"nb\.get\(0\)", "first-neighbour pick (rule 43)"),
              (r"o == 4 \|\| o == 8", "index-keyed output class (rule 41)"), (r"ORIENTATION_SENSITIVE\[", "index-keyed orientation flag (rule 41)"), (r"r\.ci = ci; r\.x = v", "first complex / vertex pick (rule 43)"),
              (r"1/137|137\.0|alpha_em|m_e/m_p", "numerology (hard core)")]
FLOW_FILES = ["Session89Selection.java", "Session89Local.java", "Session89Cascade.java", "Session89Fields.java"]


def v4(d):
    hits = [(f, why) for f in FLOW_FILES for pat, why in PROHIBITED if re.search(pat, d["src"].get(f, ""))]
    return not hits, f"{len(FLOW_FILES)} flow sources scanned; hits {hits}"


QUOTES = ['if (P.contains("NPU")) r.selRoute = "NPU"; else if (P.contains("MAX_INSTABILITY"))', 'int declared = P.contains("EXT_SEDS3") ? 3 : (P.contains("X_TENSOR_SECT") && P.contains("MULT_F_3") ? 3 : 0)',
          "return (o == 4 || o == 8 || o == 9) ? 0 : 1;", "r.y = nb.get(0);", "for (int v = 0; v < c.V.size() && r.ci < 0; v++)"]


def v5(d):
    miss = [q for q in QUOTES if q not in d["s88flow"]]
    shown = all(q.split(";")[0][:30].replace("|", "\\|") in d["errata"] or q[:25] in d["errata"] for q in QUOTES)
    return not miss and shown and all(f"| F{i} |" in d["errata"] for i in range(1, 7)), f"missing in S88 source {miss}"


def v6(d):
    c = d["cmp"]
    nflow = sum(len(r["sha256"]) for r in d["flow"]["runs"])
    hashes_on_disk = all(re.fullmatch(r"[0-9a-f]{64}", d["lh"][k]) for k in ("local_sm_89_orientation_0", "local_sm_89_orientation_1", "central_cut_89"))
    return c["frozen_local_hashes_verified"] == 3 and c["frozen_flow_hashes_verified"] == nflow and hashes_on_disk, f"LOCAL {c['frozen_local_hashes_verified']}/3, flow {c['frozen_flow_hashes_verified']}/{nflow}"


def v7(d):
    T = d["tasks"]
    ids = [t["task"] for t in T]
    dag = all(all(x in ids and x < t["task"] for x in t["deps"]) for t in T)
    return ids == list(range(6191, 6361)) and sum(t["star"] for t in T) == 55 and dag, f"{len(T)} tasks, {sum(t['star'] for t in T)} stars, DAG {dag}"


def v8(d):
    D = {x["id"]: x for x in d["ad"]["decisions"]}
    ok = set(D) == {f"AD-{i}" for i in range(76, 92)} and D["AD-87"]["status"].startswith("ANSWERED") and all(x["status"] == "DEFAULT_PENDING" and "answer" not in x for k, x in D.items() if k != "AD-87")
    return ok, f"{len(D)} decisions; AD-87 {D['AD-87']['status']}"


def v9(d):
    bad = [n for n, s in d["src"].items() if re.search(r"session87\.bundle|refs? session87\b", s)]
    return not bad and "void" in json.dumps(d["ad"]), f"no session87 ref claimed; {bad}"


def v10(d):
    f = d["formal"]
    ok = set(f) == {"HornKernel89.lean", "LocalSM89.lean"} and all("sorry" not in s for s in f.values())
    return ok, {k: s.count("\ntheorem ") for k, s in f.items()}


A, B, C, D_ = "SM_STRUCT_DERIVED_OVER[I89]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"


def v11(d):
    rows = [[int(x.split("/")[0]) for x in r] for r in d["cmp"]["ops"]["sst89-certificate"][""]["rows"] if r[0] == "6332"][0][1:]
    loc, cas, sS, sP, fld, fam = rows[:6]
    l2, l4, og, ce, qs = [bool(x) for x in rows[10:15]]

    def ch(sel):
        L = [loc, cas, sel, fld, fam]
        if 3 in L:
            return D_
        if all(x == 0 for x in L) and og and ce:
            return A
        if all(x <= 1 for x in L) and l2 and l4:
            return B if qs else "SM_STRUCT_CONDITIONAL[P*; L1..L4]"
        return C
    return ch(sS) == d["cmp"]["terminal_STRICT"] and ch(sP) == d["cmp"]["alternative_SPLIT_ALL"], f"STRICT {ch(sS)}; SPLIT_ALL {ch(sP)}"


def v12(d):
    cls = d["flow"]["output_class"]
    src = d["src"]["Session89Selection.java"]
    computed = "static int outputClass(int o) { List<Run> R = primary();" in src and "orientationSensitive(o)" in src
    return computed and set(cls) <= {0, 1, 2} and len(set(cls)) > 1, f"classes {cls}"


CHECKS = [("V1 preregistration and prompt hashes", v1), ("V2 semantic freeze PR-SEM89 == Java export", v2), ("V3 registry-derived op list (registration, flow, catalogue, coverage, export, source)", v3),
          ("V4 prohibited-literal / name-keyed scan", v4), ("V5 errata F1-F6 quote S88 source verbatim", v5), ("V6 comparator after frozen LOCAL and flow hashes", v6),
          ("V7 170-task ledger, 55 stars, DAG", v7), ("V8 author decisions AD-76..91 (AD-87 answered; defaults labelled)", v8), ("V9 Session87 void, no fabricated ref", v9),
          ("V10 formal sources present, no sorry", v10), ("V11 terminal recomputed by the PR-GATE-24 truth table", v11), ("V12 output classes computed from runs", v12)]


def run_all(d, quiet=False):
    out = []
    for name, f in CHECKS:
        try:
            ok, det = f(d)
        except Exception as e:  # a malformed (mutated) input is a failed check
            ok, det = False, f"exception {e!r}"
        out.append({"check": name, "pass": bool(ok), "detail": str(det)})
        if not quiet:
            print(("PASS " if ok else "FAIL ") + name + " — " + str(det))
    return out


def mutants(d):
    M = []

    def mut(name, idx, f):
        x = copy.deepcopy(d)
        f(x)
        M.append((name, idx, x))
    mut("PR-SEM89 atom kind edited", 1, lambda x: x["pr"]["PR-SEM89"]["atoms"][0].__setitem__(2, "TARGET"))
    mut("Java semantics rule tag edited", 1, lambda x: x["sem"]["rules"][0].__setitem__("tag", "FINITE_SCOPE[x]"))
    mut("prompt edited", 0, lambda x: x.__setitem__("prompt", x["prompt"] + b" "))
    mut("op dropped from catalogue", 2, lambda x: x.__setitem__("cat", x["cat"].replace("CCDRFinitePath.gate-v24\t", "CCDRFinitePath.gate-v24x\t")))
    mut("op dropped from export", 2, lambda x: x["cmp"]["ops"].pop("gate-v24"))
    mut("name-keyed test injected", 3, lambda x: x["src"].__setitem__("Session89Selection.java", x["src"]["Session89Selection.java"] + '\n// if (P.contains("NPU"))'))
    mut("literal family count injected", 3, lambda x: x["src"].__setitem__("Session89Fields.java", x["src"]["Session89Fields.java"] + "\nint f = sect ? 3 : 0;"))
    mut("first-neighbour pick injected", 3, lambda x: x["src"].__setitem__("Session89Local.java", x["src"]["Session89Local.java"] + "\nr.y = nb.get(0);"))
    mut("errata quote removed from S88 source view", 4, lambda x: x.__setitem__("s88flow", x["s88flow"].replace("r.y = nb.get(0);", "r.y = pick(nb);")))
    mut("comparator ran before hashes (flow hash unverified)", 5, lambda x: x["cmp"].__setitem__("frozen_flow_hashes_verified", 143))
    mut("task removed", 6, lambda x: x["tasks"].pop())
    mut("star count changed", 6, lambda x: x["tasks"][0].__setitem__("star", not x["tasks"][0]["star"]))
    mut("default shown as answer", 7, lambda x: x["ad"]["decisions"][0].__setitem__("status", "ANSWERED_LOCKED"))
    mut("session87 ref fabricated", 8, lambda x: x["src"].__setitem__("Session89Terminal.java", x["src"]["Session89Terminal.java"] + "\n// session87.bundle"))
    mut("sorry in Lean", 9, lambda x: x["formal"].__setitem__("LocalSM89.lean", x["formal"]["LocalSM89.lean"] + "\ntheorem t : 1 = 2 := by sorry\n"))
    mut("terminal label upgraded", 10, lambda x: x["cmp"].__setitem__("terminal_STRICT", "SM_STRUCT_DERIVED_OVER[I89]"))
    mut("layer code relaxed (selection STRICT 2 -> 1)", 10, lambda x: [r.__setitem__(3, "1") for r in x["cmp"]["ops"]["sst89-certificate"][""]["rows"] if r[0] == "6332"])
    mut("index-keyed output class restored", 11, lambda x: x["src"].__setitem__("Session89Selection.java", x["src"]["Session89Selection.java"].replace("orientationSensitive(o)", "(o == 1)")))
    mut("PR hash ledger edited", 0, lambda x: x["ledger"]["pr_hashes"].__setitem__("PR-CMP89", "0" * 64))
    mut("LOCAL hash not on disk", 5, lambda x: x["lh"].__setitem__("central_cut_89", "pending"))
    mut("formal file missing", 9, lambda x: x["formal"].pop("HornKernel89.lean"))
    mut("AD set incomplete", 7, lambda x: x["ad"]["decisions"].pop())
    return M


def main():
    d = load()
    res = run_all(d)
    base_ok = all(r["pass"] for r in res)
    killed = []
    for name, idx, x in mutants(d):
        r = run_all(x, quiet=True)
        k = not r[idx]["pass"]
        killed.append({"mutant": name, "target_check": CHECKS[idx][0], "killed": k})
        print(("KILLED   " if k else "SURVIVED ") + name)
    nk = sum(m["killed"] for m in killed)
    out = {"session": 89, "checks": res, "passed": sum(r["pass"] for r in res), "total": len(res), "mutants": killed, "killed": nk, "n_mutants": len(killed), "ci": "CI_NOT_RUN"}
    (EV / "TASK6191_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    print(f"verify_session89: {out['passed']}/{out['total']} PASS; mutants killed {nk}/{len(killed)}; CI_NOT_RUN")
    sys.exit(0 if base_ok and nk == len(killed) else 1)


if __name__ == "__main__":
    main()
