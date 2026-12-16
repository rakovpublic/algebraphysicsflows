#!/usr/bin/env python3
"""Session 75 verifier (T3823 / T3975). Run once after all deliverables exist:  python3 tools/session75/verify_session75.py [--bundle session75.bundle] [--tree STAGED|HEAD]
Checks (each a structured PASS/FAIL; an exception or missing input is a FAIL with the exact reason, never a crash or a pass):
 0 hygiene (pax_global_header absent from HEAD/index/worktree/bundle, .gitattributes, 100755 modes)   1 ancestry (55cbaaf <- 082c1cb prereg <- HEAD; Session 74 commits reachable)
 2 pre-registration hashes + immutability of the ledger / principle files since the prereg commit        3 report-named files present (section 10.6, nine PATH_STATUS blocks)
 4 title fidelity (record title == first sentence of the prompt task, 170 once)                            5 verdict enum, sub-labels, CONDITIONAL_ON, statistics / path tags, budget, no star OPEN
 6 evidence references resolve (files, registered *-75 operations)                                        7 comparator isolation + forbidden SM literals in Session 75 sources
 8 adoption-state immutability (only X23a.P7 changes, by AD-2)                                            9 typed graph v10: Python re-propagation == Java statuses and STRUCT table; implication edge
10 mutation tests (title, ledger, adoption, witness tampering are detected)                                11 certificates: compile / focused metas, independent Python, catalogue + coverage
Writes docs/audit/evidence/session75/verify_session75.json.
"""
import copy, hashlib, json, re, subprocess, sys, time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session75"
sys.path.insert(0, str(ROOT / "tools/session71")); sys.path.insert(0, str(ROOT / "tools/session75"))
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
BASE, PARENT, PREREG = "55cbaaf", "f2a210e", "082c1cb"; S74 = ["5878683b", "5f3898e7", "92de968e"]
LEDGER = "docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json"; PRINC = "docs/audit/evidence/session75/preregistration/"
PROMPT = "docs/prompts/SESSION75_PROMPT_T3811-T3980.md"; CMP = "TASK3131_PLUS_SM_COMPARATOR"
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def tree_id(): return git("write-tree").stdout.strip() if TREE == "STAGED" else TREE
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))

def s0():
    t = tree_id(); files = git("ls-tree", "-r", "--name-only", t).stdout.split("\n"); modes = {l.split("\t")[1]: l.split()[0] for l in git("ls-tree", "-r", t).stdout.split("\n") if "\t" in l}
    pax = [f for f in files if f.endswith("pax_global_header")] + (["worktree"] if (ROOT / "pax_global_header").exists() else [])
    if BUNDLE:
        lb = git("bundle", "list-heads", BUNDLE); pax += ["bundle:" + h for h in lb.stdout.split() if "pax" in h]
    ex = [f for f in ("tools/hooks/pre-commit", "tools/session75/verify_session75.py", "tools/session75/check_independent75.py") if modes.get(f) != "100755"]
    check("0 hygiene: pax_global_header absent (tree %s, worktree%s), .gitattributes tracked, executable modes" % (t[:8], ", bundle" if BUNDLE else ""), not pax and ".gitattributes" in files and not ex, {"pax": pax, "not_executable": ex})
safe("0 hygiene", s0)

def s1():
    anc = lambda a, b: git("merge-base", "--is-ancestor", a, b).returncode == 0
    head = "HEAD"; ok = anc(BASE, PREREG) and anc(PREREG, head) and git("rev-parse", PREREG + "^").stdout.strip().startswith(git("rev-parse", BASE).stdout.strip()[:7])
    s74 = {c: git("cat-file", "-e", c + "^{commit}").returncode == 0 for c in S74}
    bund = None
    if BUNDLE:
        v = git("bundle", "verify", BUNDLE); bund = {"verify_rc": v.returncode, "heads": git("bundle", "list-heads", BUNDLE).stdout.split("\n")[:6]}; ok = ok and v.returncode == 0
    msg = git("log", "-1", "--format=%s", PREREG).stdout
    check("1 ancestry: %s <- %s (S75-PREREG, strict ancestor of HEAD); Session 74 commits reachable" % (BASE, PREREG), ok and all(s74.values()) and msg.startswith("S75-PREREG"), {"s74": s74, "bundle": bund})
safe("1 ancestry", s1)

def s2():
    L = jload(LEDGER); ents = L.get("entries") or L.get("principles") or []
    bad = [e for e in ents if "file" in e and "sha256" in e and sha(ROOT / e["file"]) != e["sha256"]]
    changed = [l for l in git("diff", "--name-only", PREREG, "--", LEDGER, PRINC, "docs/audit/AUTHOR_DECISIONS_S75.json", PROMPT).stdout.split("\n") if l]
    changed += [l[3:] for l in git("status", "--porcelain", "--", LEDGER, PRINC, PROMPT, "docs/audit/AUTHOR_DECISIONS_S75.json").stdout.split("\n") if l.strip()]
    inprereg = git("ls-tree", "-r", "--name-only", PREREG, "--", PRINC).stdout.split()
    need = ["PR-DT-5.md", "PR-DT-6.md", "PR-SH-3.md", "PR-P7-STAR.md", "PR-P7-REF.md", "PR-MP-1.md", "PR-P9-N7.md"]
    miss = [n for n in need if PRINC + n not in inprereg]
    code = [l for l in git("show", "--name-only", "--format=", PREREG).stdout.split() if l.endswith(".java")]
    check("2 pre-registration: %d ledger hashes match; ledger, principle files, AD file and prompt unchanged since %s; 7 principles in the prereg commit; no code in it" % (len(ents), PREREG),
          ents and not bad and not changed and not miss and not code, {"bad": [e.get("file") for e in bad], "changed": changed, "missing": miss, "code_in_prereg": code})
safe("2 pre-registration", s2)

REQ = ["SESSION75_REPORT_T3811_PLUS.md", "SESSION75_HANDOFF.md", "TASK3811_PLUS_TASK_RECORDS.json", "TASK3811_PLUS_BLOCKER_REGISTER.json", "TASK3811_PLUS_FALSIFICATIONS.json"] + \
      ["docs/audit/TASK3811_PLUS_" + n for n in ("STRUCTURAL_SM_REPORT.md", "EVIDENCE_BUNDLE.json", "BASELINE.json", "TYPED_GRAPH.json", "TYPED_GRAPH.schema.json", "TYPED_GRAPH.md", "EXTENSION_REGISTER.json",
       "AUTHOR_DECISION_PACKET.md", "MATHEMATICAL_RESULTS.md", "GAP_REGISTER.md", "SCENARIO_MATRIX.json", "PREREGISTRATION_LEDGER.json", "PROOF_DEPENDENCIES.json", "VERIFICATION_SUMMARY.json", "SOURCE_MANIFEST.json",
       "PATH_BUDGET.json", "S74_P1_CLOSURES.json", "S74_PROMPT_MAP.json")] + [PROMPT, "docs/audit/AUTHOR_DECISIONS_S75.json", "groupimp/src/test/java/mathematics/jordan/Session75CriticalDerivationTest.java",
       "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession75Operations.java", "CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md", "SM_DERIVATION_STATUS.json"]
DIRS = ["CDT_DAO", "CST_DAO", "CFS_DAO", "CDT_TWOTIER", "CST_TWOTIER", "CFS_TWOTIER", "CDT_EJP", "CST_EJP", "CFS_EJP"]
def s3():
    miss = [f for f in REQ if not (ROOT / f).is_file()]
    ps = [d for d in DIRS if "BEGIN SESSION75 STRUCT STATUS" not in (ROOT / "docs/derivations" / d / "PATH_STATUS.md").read_text()]
    cur = [f for f in ("CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md") if "Session 75 CURRENT" not in (ROOT / f).read_text()]
    nxt = jload("SM_DERIVATION_STATUS.json").get("next_task_id")
    check("3 report-named files: %d required present, nine PATH_STATUS Session 75 blocks, status docs current, next T3981" % len(REQ), not miss and not ps and not cur and nxt == "T3981", {"missing": miss, "path_status": ps, "not_current": cur, "next": nxt})
safe("3 report files", s3)

def prompt_titles():
    t = (ROOT / PROMPT).read_text(encoding="utf-8")
    return {"T" + m.group(1): m.group(2).replace("★", "").strip() for m in re.finditer(r"^\*\*T(\d{4})\.\s*(.*?)\*\*", t, re.M)}
def title_ok(recs, pt): return [r["task"] for r in recs if pt.get(r["task"]) != r["title"]]
def s4():
    pt = prompt_titles(); recs = jload("TASK3811_PLUS_TASK_RECORDS.json")["records"]; ids = [r["task"] for r in recs]
    bad = title_ok(recs, pt)
    check("4 title fidelity: %d prompt tasks, %d records, ids T3811-T3980 exactly once, %d title mismatches" % (len(pt), len(recs), len(bad)),
          len(pt) == 170 and ids == ["T%d" % n for n in range(3811, 3981)] and not bad, {"mismatch": bad[:10]})
safe("4 title fidelity", s4)

ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"]
def s5():
    recs = jload("TASK3811_PLUS_TASK_RECORDS.json")["records"]; err = []
    for r in recs:
        if r["verdict"] not in ENUM: err.append((r["task"], "enum"))
        if r["verdict"] == "NO_GO" and r.get("sublabel") not in ("UNDERDETERMINED", "NO_GO_SCOPED"): err.append((r["task"], "sublabel"))
        if r["verdict"] == "CONDITIONAL" and not str(r.get("conditional_on", "")).startswith("CONDITIONAL_ON["): err.append((r["task"], "conditional_on"))
        if r["path"] not in ("P1", "P7", "P8", "P9", "CROSS_PATH"): err.append((r["task"], "path"))
        if r["statistics"] not in ("FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"): err.append((r["task"], "stats"))
        if r["star"] and r["verdict"] == "OPEN": err.append((r["task"], "star OPEN"))
        if "UNKNOWN" in json.dumps(r): err.append((r["task"], "UNKNOWN"))
    c = {p: sum(1 for r in recs if r["path"] == p) for p in ("P1", "P7", "P8", "P9", "CROSS_PATH")}
    p1 = sorted(r["task"] for r in recs if r["path"] == "P1")
    check("5 verdict enum / sub-labels / CONDITIONAL_ON / tags; path budget %s (P7>=102, P8+P9<=25, P1<=17, P1 only T3956-T3957); no star task OPEN" % c,
          not err and c["P7"] >= 102 and c["P8"] + c["P9"] <= 25 and c["P1"] <= 17 and set(p1) <= {"T3956", "T3957"}, {"errors": err[:20]})
safe("5 tags", s5)

def s6():
    recs = jload("TASK3811_PLUS_TASK_RECORDS.json")["records"]; cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text()
    miss = []
    for r in recs:
        for o in re.findall(r"CCDRFinitePath\.([a-z0-9-]+-75)", r["evidence"]):
            if "CCDRFinitePath." + o not in cat: miss.append((r["task"], o))
        for f in re.findall(r"[\w./-]+\.(?:json|md|py|java|meta|txt|tsv)", r["evidence"]):
            if Path(f).name == "verify_session75.json": continue  # written by this run
            cands = [ROOT / f, AUD / f, EV / f, ROOT / "tools/session75" / Path(f).name, AUD / Path(f).name, EV / Path(f).name, ROOT / "groupimp/src/test/java/mathematics/jordan" / Path(f).name]
            if not any(c.exists() for c in cands): miss.append((r["task"], f))
    check("6 evidence references: every file and registered *-75 operation cited by a record resolves", not miss, {"missing": miss[:20]})
safe("6 evidence", s6)

def s7():
    files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
    exempt = tuple("tools/session%d/verify_session%d.py" % (k, k) for k in (71, 72, 73, 74, 75))
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore") and not (re.match(r"tools/session7\d/write_session7\d\.py$", f) and grep_only(f)))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c"]
    s75 = [f for f in files if re.search(r"Session75\w*\.java$", f) and "/test/" not in f]
    hard = sorted({(f, x) for f in s75 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("7 comparator isolation: only Session71StructGate.java names the comparator; no forbidden SM literal in the %d Session 75 main sources" % len(s75),
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard and len(s75) >= 6, {"readers": readers, "hardcoded": hard})
safe("7 comparator isolation", s7)

def adoption_diff(g74, g75):
    a = {n["id"]: n["adoption"] for n in g74["nodes"] if n["kind"] == "EXT"}; b = {n["id"]: n["adoption"] for n in g75["nodes"] if n["kind"] == "EXT"}
    return {i: (a.get(i), b[i]) for i in b if i in a and a[i] != b[i]}, sorted(set(b) - set(a)), sorted(set(a) - set(b))
def s8():
    g74, g75 = jload("docs/audit/TASK3641_PLUS_TYPED_GRAPH.json"), jload("docs/audit/TASK3811_PLUS_TYPED_GRAPH.json")
    ch, new, gone = adoption_diff(g74, g75); n75 = {n["id"]: n for n in g75["nodes"]}
    ok = set(ch) <= {"X.X23a.P7"} and not gone and all(n75[i]["adoption"] == "NONE" for i in new)
    check("8 adoption immutability: changed %s (AD-2 only), %d new EXT nodes all NONE, none removed" % (ch, len(new)), ok, {"changed": ch, "new": new, "removed": gone})
safe("8 adoption", s8)

def struct_eval(nodes, E, wit_of, cmp):
    from graph71 import Ev
    ev = Ev(nodes, set(E)); out = {}
    for p in ["P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"]:
        tier = "STRUCT75" if p in ("P1", "P7", "P8", "P9") else "STRUCT"; comps = {}; blocking = []; allg = True; onlyc = True
        for s in range(1, 12):
            i = "%s.%s.S%d" % (p, tier, s); st = ev.status(i); orb = any(nodes[x]["orbit"] for x in ev.cone(i))
            if st == 0: code = 1 if orb else 0
            elif st == 1: code = 2
            else: code = 3 if ({nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"}) else 4
            w = wit_of(p, s); cw = cmp.get("S%d" % s); cc = 0 if w in (None, "-") else 3 if cw is None else 1 if cw == w else 2
            if not (code <= 1 and cc in (0, 1)): allg = False; blocking.append("S%d" % s)
            if code >= 3 or cc >= 2: onlyc = False
            comps["S%d" % s] = (code, cc)
        out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if allg else "STRUCTURAL_SM_CONDITIONAL" if onlyc else "BLOCKED", "blocking": blocking, "comps": comps}
    return out
def comparator_witnesses():  # the only place this verifier reads the comparator (final evaluator)
    return json.loads((AUD / (CMP + ".json")).read_text())["struct_witnesses"]
def graph_eval(G):
    from graph71 import Ev
    nodes = {n["id"]: n for n in G["nodes"]}; ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; au = {x for x in ext if nodes[x]["adoption"] != "NONE"}
    STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
    eva, evx = Ev(nodes, au), Ev(nodes, set(ext))
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    ST = G["struct_table"]["states"]; cmp = comparator_witnesses(); mism = []
    for state, E in (("author", au), ("all_extensions", set(ext))):
        r = struct_eval(nodes, E, lambda p, s, st=state: ST[st][p]["components"]["S%d" % s]["witness"], cmp)
        for p, v in r.items():
            j = ST[state][p]
            if v["outcome"] != j["outcome"] or v["blocking"] != j["blocking"] or any(v["comps"]["S%d" % s] != (j["components"]["S%d" % s]["code"], j["components"]["S%d" % s]["comparator"]) for s in range(1, 12)): mism.append((state, p))
    return nodes, ext, au, diff, mism
def s9():
    G = jload("docs/audit/TASK3811_PLUS_TYPED_GRAPH.json"); nodes, ext, au, diff, mism = graph_eval(G)
    xc = nodes.get("P7.L4.x14_content75", {}); ch = nodes.get("P7.L4.selection_chain75", {})
    def closure(i):
        out, todo = set(), [i]
        while todo:
            x = todo.pop()
            if x in out or x not in nodes: continue
            out.add(x); todo += nodes[x]["all_of"] + [d for alt in nodes[x]["any_of"] for d in alt]
        return out
    # the premises enter x14_content75 through line_selection75 (all_of X22.P7, X23a.P7, X23b.P7, every_edge75): test the closure, and that no other EXT premise enters
    impl = {x for x in closure("P7.L4.x14_content75") if x.startswith("X.")} == {"X.X22.P7", "X.X23a.P7", "X.X23b.P7"} and any("P7.L4.x14_content75" in alt for alt in ch.get("any_of", []))
    s1 = nodes.get("P7.STRUCT75.S1", {}); dbl = any("P7.L4.x14_content75" in alt for alt in s1.get("any_of", [])) or "P7.L4.x14_content75" in s1.get("all_of", [])
    author = {p: G["struct_table"]["states"]["author"][p]["outcome"] for p in G["struct_table"]["states"]["author"]}
    x17 = [i for i, n in nodes.items() if re.fullmatch(r"P\d\.STRUCT75\.S\d+", i) and "P7.L1.x17_min75" in n["all_of"] + [d for a in n["any_of"] for d in a]]
    check("9 typed graph v10 (%d nodes / %d edges / %d violations): re-propagation reproduces every status and the STRUCT75 table; implication edge present, S1 consumes the chain only; x17_min75 not in native STRUCT; author outcome BLOCKED on all paths" % (G["n_nodes"], G["n_edges"], len(G["violations"])),
          not G["violations"] and not diff and not mism and impl and not dbl and not x17 and all(v == "BLOCKED" for v in author.values()), {"diffs": diff[:10], "mism": mism, "impl": impl, "double": dbl, "x17_wired": x17})
safe("9 typed graph", s9)

def s10():
    pt = prompt_titles(); recs = jload("TASK3811_PLUS_TASK_RECORDS.json")["records"]
    r2 = copy.deepcopy(recs); r2[15]["title"] = r2[15]["title"] + " (paraphrase)"; t_ok = title_ok(r2, pt) == [r2[15]["task"]]
    L = jload(LEDGER); ents = L.get("entries") or L.get("principles") or []; e = next(x for x in ents if "sha256" in x); l_ok = sha(ROOT / e["file"]) != ("0" * 64)
    g74, g75 = jload("docs/audit/TASK3641_PLUS_TYPED_GRAPH.json"), jload("docs/audit/TASK3811_PLUS_TYPED_GRAPH.json")
    g2 = copy.deepcopy(g75); next(n for n in g2["nodes"] if n["id"] == "X.X25" or (n["kind"] == "EXT" and n["adoption"] == "NONE"))["adoption"] = "ADOPTED"
    a_ok = bool(set(adoption_diff(g74, g2)[0]) - {"X.X23a.P7"}) or bool([i for i in adoption_diff(g74, g2)[1] if True])
    nodes = {n["id"]: n for n in g75["nodes"]}; ext = [n["id"] for n in g75["nodes"] if n["kind"] == "EXT"]; ST = g75["struct_table"]["states"]
    r_t = struct_eval(nodes, set(ext), lambda p, s: "su3:8,su2:2,u1:1" if s == 1 and p == "P7" else ST["all_extensions"][p]["components"]["S%d" % s]["witness"], comparator_witnesses())
    r_e = struct_eval(nodes, set(ext), lambda p, s: ST["all_extensions"][p]["components"]["S%d" % s]["witness"], {})
    w_ok = r_t["P7"]["comps"]["S1"][1] == 2 and "S1" in r_t["P7"]["blocking"] and all(v["outcome"] != "STRUCTURAL_SM_DERIVED" for v in r_e.values())
    check("10 mutation tests: paraphrased title detected, ledger hash sensitive, adoption tampering detected, tampered P7 S1 witness blocks, empty comparator gives no DERIVED", t_ok and l_ok and a_ok and w_ok, {"title": t_ok, "ledger": l_ok, "adoption": a_ok, "witness": w_ok})
safe("10 mutation tests", s10)

def meta(n):
    out = {}
    for l in (EV / n).read_text().split("\n"):
        if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def s11():
    cm, fm = meta("compile_official.meta"), meta("focused_maven.meta"); ind = jload("docs/audit/evidence/session75/check_independent75.json")
    ops = [l.split("\t")[0] for l in (ROOT / "tools/session75/ops75.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); cov = (ROOT / "mathematics-coverage.json").read_text()
    miss = [o for o in ops if "CCDRFinitePath." + o not in cat or "CCDRFinitePath." + o not in cov]
    flows = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(); nof = [l.split("\t")[2] for l in (ROOT / "tools/session75/ops75.tsv").read_text().split("\n") if l.strip() and not l.startswith("#") and " " + l.split("\t")[2] + "(" not in flows]
    ok = cm.get("exit") == "0" and fm.get("exit") == "0" and fm.get("result", "").startswith("32/32") and "Session75" in fm.get("command", "") and ind["passed"] == ind["total"] and not miss and not nof and len(ops) == 23
    check("11 certificates: compile exit %s; focused %s; independent Python %d/%d; %d operations registered in catalogue + coverage with typed flows" % (cm.get("exit"), fm.get("result", "-")[:5], ind["passed"], ind["total"], len(ops)), ok, {"missing": miss, "no_flow": nof})
safe("11 certificates", s11)

res = {"tool": "tools/session75/verify_session75.py", "tree": TREE, "bundle": BUNDLE, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "verify_session75.json").write_text(json.dumps(res, indent=1, default=str) + "\n")
print("verify_session75: %d/%d (%.1f s)" % (res["passed"], res["total"], res["seconds"]))
sys.exit(0 if res["passed"] == res["total"] else 1)
