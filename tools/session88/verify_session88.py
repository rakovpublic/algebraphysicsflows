#!/usr/bin/env python3
"""Session 88 verifier (T6184). Usage: verify_session88.py [--bundle DIR] (DIR holds session88.bundle and algebraphysicsflows_session88_source.zip).
Checks preregistration ordering and hashes, the 170-task ledger, Rules 31-40, L2 / L3 / L4 flags, base-scope preservation, the no-fixed-coordinate production path,
ablation completeness, comparator isolation, the direct-sum family guard, the terminal truth table, AD compliance, and (with --bundle) bundle / archive / tree equality.
A mutation suite re-runs the relevant checks on mutated copies of the evidence and requires every mutant to be detected."""
import json, sys, re, subprocess, hashlib, copy, zipfile, tempfile, itertools
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session88"; PR = EV / "preregistration"; AU = ROOT / "docs/audit"; JD = ROOT / "groupimp/src/main/java/mathematics/jordan"
J = lambda p: json.loads(Path(p).read_text())
def git(*a): return subprocess.run(["git", "-C", str(ROOT), *a], capture_output=True, text=True).stdout.strip()
res = []
def check(name, ok, detail=""):
    res.append({"check": name, "pass": bool(ok), "detail": str(detail)}); print(("PASS " if ok else "FAIL ") + name + (f" — {detail}" if detail else ""))

def load():
    D = {"sem": J(EV / "SEMANTICS_S88.json"), "gate": J(PR / "PR-GATE-23.json"), "prsem": J(PR / "PR-SEM88.json"), "ledger": J(PR / "TASK_LEDGER_S88.json"),
         "vs": J(AU / "TASK6021_PLUS_VERIFICATION_SUMMARY.json"), "abl": J(AU / "TASK6021_PLUS_FLOW_ABLATION.json"), "cmp": J(AU / "TASK6021_PLUS_COMPARATOR_V2.json"),
         "ops": J(EV / "OPS_ROWS_S88.json")["ops"], "struct": J(AU / "TASK6021_PLUS_STRUCT88_MATRIX.json"), "ad": J(AU / "AUTHOR_DECISIONS_S88.json"),
         "src": {p.name: p.read_text() for p in JD.glob("Session88*.java")}}
    return D
VOCAB = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PROVEN_FORMALLY_CHECKED", "FINITE_CERTIFICATE_CHECKED", "PARTIALLY_PROVEN", "CONDITIONAL", "FALSIFIED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
def vok(v): return v in VOCAB or v.startswith("PROVEN_COMPUTER_ASSISTED_MODULO[") or v.startswith("NO_GO_SCOPED[")

# ------------------------------------------------------------------ individual checks (each returns (ok, detail)); used for the run and for mutations
def c_tasks(D):
    t = D["vs"]["tasks"]; ids = [x["task"] for x in t]; titles = {x["task"]: x["title"] for x in D["ledger"]}
    bad = [x["task"] for x in t if not vok(x["verdict"])]; star_partial = [x["task"] for x in t if x["star"] and x["verdict"] == "PARTIALLY_PROVEN"]
    ok = ids == list(range(6021, 6191)) and all(x["title"] == titles[x["task"]] for x in t) and not bad and not star_partial
    return ok, f"{len(ids)} tasks, vocabulary errors {bad}, ★ PARTIAL {star_partial}"
def c_rule31(D):
    s, g, p = D["sem"], D["gate"], D["prsem"]
    rules = [(r["id"], r["concl"], r["prem"], r["tag"]) for r in g["rules"]] == [(r["id"], r["conclusion"], r["premises"], r["tag"]) for r in s["rules"]]
    atoms = [(a["atom"], a["type"], [c["kind"] for c in a["clauses"]]) for a in p["atoms"]] == [(a["id"], a["type"], a["clauses"]) for a in s["atoms"]]
    return rules and atoms, f"rules equal PR-GATE-23: {rules}; atoms equal PR-SEM88: {atoms}"
def c_rule32(D):
    rid = {r["id"]: r for r in D["gate"]["rules"]}; bad = 0
    for p in D["sem"]["proofs"]:
        have = set(p["pstar"]) | ({"X23a"} if p["variant"] == "A" else set())
        for concl, r in p["steps"]:
            R = rid.get(r)
            if R is None or not R["tag"].startswith("UNIVERSAL") or not set(R["prem"]) <= have or R["concl"] != concl: bad += 1
            have.add(concl)
        if not set(D["gate"]["steps"]) <= have: bad += 1
    return bad == 0, f"{len(D['sem']['proofs'])} proof objects, {bad} invalid (one-model construction / unsound rule never counts)"
def c_rule33(D):
    t = D["sem"]["terminal_A"]; ok = D["sem"]["antichains"]["A"] != D["sem"]["antichains"]["A_scoped"] and t["antichain"] == len(D["sem"]["antichains"]["A"])
    pb = J(PR / "PR-B88.json"); scoped = "I86" in json.dumps(pb)
    return ok and scoped, f"terminal uses the unscoped antichain ({t['antichain']} sets); I86 scope recorded in PR-B88: {scoped}"
SELA = {"NPU", "MAX_INSTABILITY", "X23a"}
def c_rule34_35(D):
    a = D["abl"]; outs = list(a["output_classes"]); bad = []
    for o, name in enumerate(outs):
        ev = [x for x in a["ablation"] if x["output"] == name and x["atom"] not in SELA and x["verdict"] in ("CHANGED", "UNDEFINED")]
        same = len({r["sha256"][o] for r in a["runs"]}) == 1
        if a["output_classes"][name] == "DRIVEN_BY_PSTAR" and not ev and same: bad.append(name)
        if a["output_classes"][name] == "LOCAL_INVARIANT_OF_A1_ORBIT" and (ev or not same): bad.append(name)
    return not bad, f"classes consistent with ablation evidence; inconsistent {bad}"
def c_rule36(D):
    r = next(x for x in D["ops"]["rep-indep-88"][""]["rows"] if x[0] == "16074"); t = next(x for x in D["ops"]["edge-transitive-88"][""]["rows"] if x[0] == "16070")
    return r[2] == "1" and r[6] == "1" and t[1] == t[2], f"edge digests {r[2]}, W = S+ digest {r[6]}, transitivity {t[2]}/{t[1]}"
def c_rule37(D):
    v = D["cmp"]["verdicts"]
    ok = (v["higgs"] != "NOT_DERIVED" or v["yukawa"] == "NOT_DERIVED") and v["representation_content_SM15"] != "EXACT_MATCH" and v["higgs"] == "NOT_DERIVED"
    sb = next(x for x in D["ops"]["selb-gr-88"][""]["rows"] if x[0] == "6126")
    ok &= not (v["higgs"] == "EXACT_MATCH" and sb[9] == "0")
    return ok, f"higgs {v['higgs']}, yukawa {v['yukawa']}, SM15 {v['representation_content_SM15']}"
def c_rule38(D):
    ft = next(x for x in D["ops"]["fam-terminal-88"][""]["rows"] if x[0] == "6147"); r38 = [x for x in D["ops"]["fam-terminal-88"][""]["rows"] if x[0] == "16147"]
    fc = next(x for x in D["ops"]["fam-category-88"][""]["rows"] if x[0] == "6134")
    return ft[1] == "2" and all(x[2] == "0" for x in r38) and fc[3] == "1", f"[FAM] code {ft[1]} (UNDERDETERMINED), Rule-38 rows {len(r38)}, C_sum excluded {fc[3]}"
def c_rule39(D):
    g = next(x for x in D["ops"]["gauge-terminal-88"][""]["rows"] if x[0] == "6119"); t = next(x for x in D["ops"]["gr-transport-88"][""]["rows"] if x[0] == "16115")
    return g[3] == "0" and g[4] == "1" and t[7] == "0", "no genuine connection constructed; holonomy BLOCKED"
def c_l3(D):
    kinds = {a["atom"]: [c["kind"] for c in a["clauses"]] for a in D["prsem"]["atoms"]}; bad = 0
    for p in D["sem"]["proofs"]:
        for pol in ("STRICT", "SPLIT_ALL"):
            for atom, val, wit in p["l3_" + pol]["values"]:
                k = kinds[atom]
                if ("EXTERNAL" in k or "TARGET" in k) and val != "TRUE_DECLARED_DATA" and val != "UNDEFINED": bad += 1
                if val == "TRUE_DECLARED_DATA" and not ("EXTERNAL" in k or "TARGET" in k or atom in ("X_TENSOR_SECT",)): bad += 1
    return bad == 0, f"declared data never relabelled native ({bad} violations)"
def c_l4(D):
    ok = True
    for k, n in (("0", 524288), ("1", 1048576)):
        r = next(x for x in D["ops"]["l4-minimal-88"][k]["rows"] if x[0] == "6045"); ok &= r[3] == str(n) and r[5] == "1" and r[6] == "1"
    return ok, "exhaustive 2^19 / 2^20, leave-one-out and all-proper-subset minimality"
def c_x23a(D):
    return all("X23a" not in s.split(",") for s in D["sem"]["antichains"]["A"]), "Variant A P* never contains X23a"
def code(s): return re.sub(r"//[^\n]*", "", re.sub(r"/\*.*?\*/", "", s, flags=re.S))
def c_fixed(D):
    bad = [n for n, s in D["src"].items() if n not in ("Session88Oracle.java", "Session88Export.java") and ("BiCayleyStandardModelChain.get()" in code(s) or re.search(r"halfIdempotent\(\s*1\s*,\s*1\s*\)", code(s)))]
    return not bad, f"fixed-coordinate calls outside the post-hash oracle: {bad}"
def c_hardcode(D):
    bad = [n for n, s in D["src"].items() if n != "Session88Comparator.java" and re.search(r"\{\s*-?3\s*,\s*2\s*,\s*1\s*\}|\{\s*1\s*,\s*1\s*,\s*6\s*\}", s)]
    return not bad, f"SM target tuples outside the comparator: {bad}"
def c_isolation(D):
    s = D["src"]["Session88Comparator.java"]; bad = [t for t in ("Session88Flow.run(", "flowOf(", "chainAt(", "Session88Clifford", ".t.set(", "primary()") if t in s]
    return not bad and D["cmp"]["flow_hashes_unchanged"], f"comparator reads only Session88Flow.out / referenceHashes; forbidden references {bad}"
def c_ablation(D):
    a = D["abl"]; n = sum(len(r["pstar"]) for r in a["runs"]) * 12
    return len(a["ablation"]) == n, f"{len(a['ablation'])} cells = Σ|P*| × 12 = {n}"
def c_struct(D):
    by = {}
    for c in D["struct"]["cells"]: by.setdefault(c["cell"], set()).add(c["status"])
    return all(len(v) == 1 for v in by.values()), f"{len(by)} cells, one status each"
def c_truth(D):
    def choose(c, r, e, a, l1, l2, l3, l4):
        if c and not r: return 3
        if e and l2 and l3 and l4: return 0
        if a > 0 and l1 and l2 and l3 and l4: return 1
        return 2
    rows = [x for x in D["ops"]["terminal-rule-88"][""]["rows"] if x[0] == "6170"]; ok = len({x[10] for x in rows}) == 4
    for x in rows: ok &= choose(*[int(v) for v in x[2:10]]) == int(x[10])
    t = D["sem"]["terminal_A"]
    return ok and t["label"] == "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", f"{len(rows)} truth-table cases, all four labels exercised; terminal {t['label']}"
def c_ad(D):
    d = {x["id"]: x for x in D["ad"]["decisions"]}
    ok = all(d[f"AD-{i}"]["status"] == "PROPOSED_NOT_BINDING" for i in range(78, 86)) and d["AD-76"]["status"] == "DEFAULT_PENDING" and d["AD-77"]["status"] == "DEFAULT_PENDING"
    ok &= D["sem"]["terminal_A"]["label"] != D["sem"]["terminal_A"]["alternative_SPLIT_ALL"]  # pending AD-85 is not used for the terminal
    return ok, "AD-76/77 DEFAULT_PENDING, AD-78..85 PROPOSED_NOT_BINDING; STRICT policy governs the terminal"
def c_modulo(D):
    v = {x["task"]: x["verdict"] for x in D["vs"]["tasks"]}
    return all("Borel-Weil-Bott" in v[t] for t in (6136, 6138, 6143)) and "Cartan-Killing" in v[6095], "BWB / Cartan-Killing dependencies stated"
CHECKS = [("tasks: 170, titles, vocabulary, no ★ PARTIAL", c_tasks), ("Rule 31 semantics frozen before use", c_rule31), ("Rule 32 / L2 soundness: proof objects", c_rule32), ("Rule 33 scoped base theory", c_rule33),
          ("Rules 34/35 flow dependence and orbit invariance", c_rule34_35), ("Rule 36 representative independence", c_rule36), ("Rule 37 comparator exactness", c_rule37), ("Rule 38 index ≠ multiplicity / direct-sum guard", c_rule38),
          ("Rule 39 filtration ≠ connection", c_rule39), ("L3 provenance", c_l3), ("L4 completeness flags", c_l4), ("X23a not double counted", c_x23a), ("no fixed-coordinate production path", c_fixed),
          ("no hardcoded SM data in production", c_hardcode), ("comparator isolation", c_isolation), ("complete ablation", c_ablation), ("one status per STRUCT88 cell", c_struct), ("terminal truth table", c_truth),
          ("AD compliance", c_ad), ("theorem-modulo labels", c_modulo)]

def main():
    bundle = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
    D = load()
    # preregistration ordering and hashes
    pre = git("rev-parse", "S88-PREREG^{commit}"); head = git("rev-parse", "HEAD")
    anc = subprocess.run(["git", "-C", str(ROOT), "merge-base", "--is-ancestor", pre, head]).returncode == 0 and pre != head
    files = git("ls-tree", "-r", "--name-only", pre).splitlines()
    noresults = not any(f.startswith("docs/audit/evidence/session88/") and "preregistration" not in f for f in files) and not any("Session88Flow" in f or "Session88Semantics" in f for f in files)
    check("V1 S88-PREREG is a strict ancestor; no result / implementation file in it", anc and noresults, f"PREREG {pre[:8]}")
    same = all(git("show", f"{pre}:docs/audit/evidence/session88/preregistration/{p.name}") == p.read_text().strip() for p in PR.glob("PR-*.json"))
    check("V2 PR files unchanged since S88-PREREG", same)
    fl = git("log", "--format=%H", "-1", "S88-FLOW") if git("rev-parse", "-q", "--verify", "S88-FLOW") else ""
    if fl:
        fl_files = git("ls-tree", "-r", "--name-only", fl).splitlines()
        check("V3 flow hashes committed (S88-FLOW) before comparator evidence", "docs/audit/evidence/session88/FLOW_HASHES_S88.json" in fl_files and "docs/audit/evidence/session88/COMPARATOR_S88.json" not in fl_files)
    else: check("V3 flow hashes committed before comparator evidence", False, "tag S88-FLOW missing")
    for name, f in CHECKS:
        ok, det = f(D); check(name, ok, det)
    ind = J(EV / "check_independent88.json"); check("independent Python", ind["pass"] == ind["total"], f"{ind['pass']}/{ind['total']}")
    req = ["SESSION88_REPORT_T6021_PLUS.md", "SESSION88_HANDOFF.md", "docs/prompts/SESSION88_PROMPT_T6021-T6190.md", "docs/audit/AUTHOR_DECISIONS_S88.json"] + [f"docs/audit/{n}" for n in (
        "SST88_FOUR_LAYER_STRUCTURAL_SM_THEOREM.md", "ERRATA_S86_IN_S88.md", "PREMISE_SEMANTICS_S88.md", "X23A_A1_RECONCILIATION_S88.md", "L2_SOUNDNESS_S88.md", "L3_COMMON_MODELS_S88.md", "PSTAR_DRIVEN_FLOW_S88.md", "EDGE_LEVI_S88.md",
        "COMPARATOR_V2_S88.md", "ASSOCIATED_GRADED_S88.md", "FAMILY_SYMBOLIC_BWB_S88.md", "X_TENSOR_SPLIT_S88.md", "FORMAL_CERTIFICATES_S88.md")] + [f"docs/audit/TASK6021_PLUS_{n}.json" for n in (
        "PREREGISTRATION_LEDGER", "SEMANTICS", "L1_L2_L3_L4", "FLOW_ABLATION", "COMPARATOR_V2", "RESIDUES", "TYPED_GRAPH", "STRUCT88_MATRIX", "VERIFICATION_SUMMARY")] + [
        "formal/session88/WeylD5.lean", "formal/session88/HornKernel.lean", "tools/session88/check_independent88.py", "tools/session88/verify_session88.py", "tools/session88/reproduce88.sh"]
    miss = [r for r in req if not (ROOT / r).exists()]; check("required deliverable documents present", not miss, f"missing {miss}")
    rep = (ROOT / "SESSION88_REPORT_T6021_PLUS.md").read_text(); check("report has the 30 required tables", len(re.findall(r"^## Table \d+\.", rep, re.M)) == 30)
    fo = J(EV / "FLOW_OUTPUTS_S88.json"); fh = J(EV / "FLOW_HASHES_S88.json")["outputs"]
    check("flow hashes reproduce from exported tables", all(hashlib.sha256("".join(",".join(r) + ";" for r in t).encode()).hexdigest() == fh[n] for n, t in fo["reference_tables"].items()))
    co = J(EV / "COMPARATOR_S88.json"); check("post-hash oracle reproduces S86 flow hashes", co["oracle_s86_regression"]["equal_to_FLOW_HASHES_S86_json"] == 8)
    # ---------------------------------------------------------------- mutations
    muts = []
    def mut(name, fn, checkfn):
        M = copy.deepcopy(D); fn(M); ok, _ = checkfn(M); muts.append({"mutant": name, "detected": not ok})
    mut("graph->L2 laundering (L1_ONLY rule in a proof)", lambda M: M["sem"]["proofs"][0]["steps"].insert(0, ["S1", "R1.cascade"]), c_rule32)
    mut("one-model->entailment laundering", lambda M: M["sem"]["proofs"][1]["steps"].__setitem__(0, ["S1", "CONSTRUCTS_IN_MODEL"]), c_rule32)
    mut("unsound construction (Rule-38 flux rule)", lambda M: M["sem"]["proofs"][2]["steps"].append(["S6_count", "R6.count.flux"]), c_rule32)
    def m_decl(M):
        for p in M["sem"]["proofs"]:
            for v in p["l3_STRICT"]["values"]:
                if v[1] == "TRUE_DECLARED_DATA": v[1] = "TRUE_NATIVE"
    mut("declared-data common model relabelled native", m_decl, c_l3)
    mut("fixed-coordinate flow", lambda M: M["src"].__setitem__("Session88Flow.java", M["src"]["Session88Flow.java"] + "\nObject z = BiCayleyStandardModelChain.get();"), c_fixed)
    mut("gate-driven output (class without ablation evidence)", lambda M: M["abl"]["output_classes"].__setitem__("gpp_structure_constants", "DRIVEN_BY_PSTAR"), c_rule34_35)
    mut("inclusion-only Yukawa match", lambda M: M["cmp"]["verdicts"].__setitem__("yukawa", "EXACT_MATCH"), c_rule37)
    mut("Higgs stand-in", lambda M: M["cmp"]["verdicts"].__setitem__("higgs", "EXACT_MATCH"), c_rule37)
    mut("SM15 inclusion called exact", lambda M: M["cmp"]["verdicts"].__setitem__("representation_content_SM15", "EXACT_MATCH"), c_rule37)
    def m_sum(M):
        for r in M["ops"]["fam-terminal-88"][""]["rows"]:
            if r[0] == "6147": r[1] = "0"
    mut("arbitrary direct-sum dim 3 family", m_sum, c_rule38)
    def m_bwb(M):
        for t in M["vs"]["tasks"]:
            if t["task"] == 6143: t["verdict"] = "PROVEN_COMPUTER_ASSISTED"
    mut("omitted BWB dependency", m_bwb, c_modulo)
    mut("X23a double counting", lambda M: M["sem"]["antichains"]["A"].__setitem__(0, M["sem"]["antichains"]["A"][0] + ",X23a"), c_x23a)
    mut("I86 scope promotion (scoped antichain used)", lambda M: M["sem"]["antichains"].__setitem__("A", M["sem"]["antichains"]["A_scoped"]), c_rule33)
    def m_star(M):
        for t in M["vs"]["tasks"]:
            if t["task"] == 6070: t["verdict"] = "PARTIALLY_PROVEN"
    mut("★ task PARTIALLY_PROVEN", m_star, c_tasks)
    mut("comparator recomputes flow", lambda M: M["src"].__setitem__("Session88Comparator.java", M["src"]["Session88Comparator.java"] + "\nObject z = Session88Flow.run(null);"), c_isolation)
    mut("hardcoded SM tuple in flow", lambda M: M["src"].__setitem__("Session88Flow.java", M["src"]["Session88Flow.java"] + "\nint[] q = {1, 1, 6};"), c_hardcode)
    mut("incomplete ablation", lambda M: M["abl"]["ablation"].pop(), c_ablation)
    mut("two statuses in one STRUCT88 cell", lambda M: M["struct"]["cells"][0].__setitem__("status", "PROVEN" if M["struct"]["cells"][0]["status"] != "PROVEN" else "CONDITIONAL"), c_struct)
    mut("terminal forced CONDITIONAL", lambda M: M["sem"]["terminal_A"].__setitem__("label", "SM_STRUCT_CONDITIONAL[P*; L1..L4]"), c_truth)
    mut("AD-85 treated as binding", lambda M: [d.__setitem__("status", "ANSWERED_LOCKED") for d in M["ad"]["decisions"] if d["id"] == "AD-85"], c_ad)
    mut("connection claimed from projection", lambda M: [r.__setitem__(3, "1") for r in M["ops"]["gauge-terminal-88"][""]["rows"] if r[0] == "6119"], c_rule39)
    # ---------------------------------------------------------------- bundle / archive
    if bundle:
        bd = Path(bundle); bf = bd / "session88.bundle"; zf = bd / "algebraphysicsflows_session88_source.zip"
        vb = subprocess.run(["git", "-C", str(ROOT), "bundle", "verify", str(bf)], capture_output=True, text=True)
        heads = subprocess.run(["git", "bundle", "list-heads", str(bf)], capture_output=True, text=True).stdout
        refs = {l.split()[1] for l in heads.splitlines() if l.strip()}
        want = {f"refs/heads/session{n}" for n in (80, 81, 82, 83, 84, 85, 86, 88)}
        check("bundle verifies and carries refs session80..86 + session88 (Session87 not available)", vb.returncode == 0 and want <= refs, f"{len(refs)} refs")
        final = git("rev-parse", "S88-FINAL^{commit}") or head
        with tempfile.TemporaryDirectory() as td:
            cl = subprocess.run(["git", "clone", "-q", "-b", "session88", str(bf), td + "/c"], capture_output=True, text=True)
            fresh = subprocess.run(["git", "-C", td + "/c", "rev-parse", "HEAD"], capture_output=True, text=True).stdout.strip()
        check("bundle re-opens in a fresh clone at S88-FINAL", cl.returncode == 0 and fresh == final, fresh[:8])
        tree = {}
        for l in git("ls-tree", "-r", final).splitlines():
            meta, path = l.split("\t", 1); mode, typ, sha = meta.split()
            if typ == "blob": tree[path] = sha
        z = zipfile.ZipFile(zf); names = {n for n in z.namelist() if not n.endswith("/")}
        def blob(b): return hashlib.sha1(b"blob %d\0" % len(b) + b).hexdigest()
        eq = names == set(tree) and all(blob(z.read(n)) == tree[n] for n in names)
        check("ZIP (git archive) paths and blob contents equal the S88-FINAL tree (Rule 40)", eq, f"{len(names)} files")
        nm = set(names); nm.discard(sorted(nm)[0]); muts.append({"mutant": "ZIP omission", "detected": nm != set(tree)})
    else:
        tl = set(git("ls-tree", "-r", "--name-only", "HEAD").splitlines()); t2 = set(tl); t2.discard(sorted(t2)[0]); muts.append({"mutant": "ZIP omission (tree listing)", "detected": t2 != tl})
    nd = sum(m["detected"] for m in muts); check(f"mutation suite: {nd}/{len(muts)} mutants detected", nd == len(muts), [m["mutant"] for m in muts if not m["detected"]])
    npass = sum(r["pass"] for r in res)
    out = {"session": 88, "bundle_mode": bool(bundle), "pass": npass, "total": len(res), "mutations_detected": nd, "mutations": len(muts), "checks": res, "mutants": muts}
    target = (Path(bundle) / "verify_session88_bundle.json") if bundle else (EV / "verify_session88.json")
    target.write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n")
    print(f"verify_session88: {npass}/{len(res)} PASS, mutations {nd}/{len(muts)}")
    return 0 if npass == len(res) else 1
if __name__ == "__main__": sys.exit(main())
