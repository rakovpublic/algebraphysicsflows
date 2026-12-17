#!/usr/bin/env python3
"""Session 82 verifier (T5159-T5162, T5167, T5170). Usage: python3 tools/session82/verify_session82.py [--tree HEAD|STAGED] [--bundle path]

 0 hygiene: no pax_global_header in the tree; upload manifest == tree (when present)
 1 ancestry: base 5044d5f7, Session 81 tip 05d0594e and S82-PREREG d3391fd0 are ancestors of HEAD; bundle verifies and carries session82 (when given)
 2 preregistration: ledger sha256 entries match the prereg commit and the frozen files are unchanged since; prereg commit contains no Java source
 3 required output files of prompt section 7 present; handoff first line follows section 7.2
 4 170 task IDs T5001-T5170 exactly once; titles verbatim from the prompt
 5 flat status vocabulary; no PARTIALLY_PROVEN; every CONDITIONAL names its conditions; no SM-derived claim
 6 registered *-82 operations: in ops82.tsv, the coverage manifest, the concrete catalogue, DAOModuleFlow, and exported rows (all non-graph ops)
 7 no hardcoded SM data in the Session 82 main sources
 8 adoption immutability: author-enabled set equal to v16; Session 82 premises not adopted
 9 typed graph v17: own re-propagation reproduces every STRUCT82 status; v16 statuses unchanged; S6 split nodes separate; P_min parts sufficient and independent
10 physical firewall: N-gates 0/54 (no physical GATE node changed); SM NOT_DERIVED in the status JSON
11 official metas: clean compile exit 0; focused Maven exit 0 with 0 failures / errors
12 mutation tests: each injected defect is detected by the corresponding check function
Writes docs/audit/evidence/session82/verify_session82.json.
"""
import hashlib, json, re, subprocess, sys, copy
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session82"
sys.path.insert(0, str(Path(__file__).resolve().parent)); import records82  # noqa: E402
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "HEAD"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
def tree_files(): return [l for l in git("ls-tree", "-r", "--name-only", TREE).stdout.split("\n") if l] if TREE != "STAGED" else [l for l in git("ls-files").stdout.split("\n") if l]
BASE, S81TIP, PREREG = "5044d5f7", "05d0594e", "d3391fd0"

def s0():
    files = tree_files(); pax = [f for f in files if f.endswith("pax_global_header")]
    man = ROOT / "docs/audit/UPLOAD_MANIFEST.json"; mm = None
    if man.exists():
        M = json.loads(man.read_text()); excl = set(M.get("excluded", [])); mm = sorted(set(M["files"]) ^ (set(files) - excl))
    check("0 hygiene: pax_global_header absent (%d files); manifest == tree: %s" % (len(files), "n/a" if mm is None else "yes" if not mm else "no"), not pax and (mm is None or not mm or TREE == "STAGED"), {"diff": (mm or [])[:10]})
safe("0", s0)

def s1():
    anc = [git("merge-base", "--is-ancestor", c, "HEAD").returncode == 0 for c in (BASE, S81TIP, PREREG)]
    par = git("rev-list", "--parents", "-n", "1", PREREG).stdout.split()
    bun = None
    if BUNDLE:
        v = git("bundle", "verify", BUNDLE); heads = git("bundle", "list-heads", BUNDLE).stdout
        bun = v.returncode == 0 and "refs/heads/session82" in heads
    check("1 ancestry: %s, %s, %s ancestors of HEAD %s; prereg parents %s; bundle %s" % (BASE, S81TIP, PREREG, anc, [p[:8] for p in par[1:]], bun), all(anc) and len(par) == 3 and bun in (None, True))
safe("1", s1)

def ledger_ok(L, pre):
    bad = []
    for e in L["entries"]:
        blob = subprocess.run(["git", "show", "%s:%s" % (pre, e["file"])], cwd=ROOT, capture_output=True).stdout
        if hashlib.sha256(blob).hexdigest() != e["sha256"]: bad.append(e["file"])
    return bad
def s2():
    L = jload("docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json"); bad = ledger_ok(L, PREREG)
    frozen = [e["file"] for e in L["entries"]] + ["docs/prompts/SESSION82_PROMPT_T5001-T5170.md", "docs/audit/AUTHOR_DECISIONS_S82.json"]
    changed = [f for f in frozen if git("diff", "--quiet", PREREG, TREE if TREE != "STAGED" else "--cached", "--", f).returncode != 0] if TREE != "STAGED" else \
              [f for f in frozen if git("diff", "--quiet", "--cached", PREREG, "--", f).returncode != 0]
    java = [l for l in git("diff", "--name-only", PREREG + "^1", PREREG).stdout.split("\n") if l.endswith(".java")]
    check("2 preregistration: %d ledger hashes match; frozen files unchanged since %s (%d changed); prereg commit has %d Java files" % (len(L["entries"]) - len(bad), PREREG, len(changed), len(java)), not bad and not changed and not java,
          {"bad": bad, "changed": changed, "java": java[:5]})
safe("2", s2)

REQ = ["SESSION82_REPORT_T5001_PLUS.md", "SESSION82_HANDOFF.md", "docs/prompts/SESSION82_PROMPT_T5001-T5170.md", "docs/audit/AUTHOR_DECISIONS_S82.json", "docs/audit/STRUCTURAL_SM_DECISIVE_S82.md",
       "docs/audit/DSTRAT_THETA_GROUPS_S82.md", "docs/audit/ANNIHILATOR_TRANSPORT_S82.md", "docs/audit/MINIMAL_SELECTOR_S82.md", "docs/audit/FAMILY_INDEX_ANOMALY_S82.md", "docs/audit/MCDT_ENDPOINT_S82.md",
       "docs/audit/TASK5001_PLUS_PREMISE_CLASSES.json", "docs/audit/TASK5001_PLUS_TYPED_GRAPH.json", "docs/audit/STRUCTURAL_STRATIFICATION_S82.json", "docs/audit/TASK5001_PLUS_VERIFICATION_SUMMARY.json",
       "docs/audit/evidence/session82/OPS_ROWS_S82.json", "tools/session82/check_independent82.py", "tools/session82/verify_session82.py", "TASK5001_PLUS_TASK_RECORDS.json"]
SECTIONS = ["Task-by-task verdicts", "Theorems", "D-STRAT by k", "θ-groups", "τ status ladder", "G_min", "Necessity", "Independence and irreducibility", "G1–G6 / R1–R5", "Index attainable sets", "Spin-Z4",
            "S6 components", "MCDT certificate", "P1/P7/P8/P9 transfer matrix", "Gate v16 → v17 delta", "Verification", "Telemetry", "Reproduction"]
def handoff_ok(first, bundle_verified): return (first == "Push session82.bundle history, not a squashed tree.") == bundle_verified
def s3():
    files = set(tree_files()) if TREE != "STAGED" else {f for f in REQ if (ROOT / f).exists()}
    miss = [f for f in REQ if f not in files]; rep = (ROOT / "SESSION82_REPORT_T5001_PLUS.md").read_text(encoding="utf-8")
    sec = [s for s in SECTIONS if "## " + s not in rep]; first = (ROOT / "SESSION82_HANDOFF.md").read_text(encoding="utf-8").split("\n")[0]
    bv = (EV / "bundle_verify.txt").exists() and "is okay" in (EV / "bundle_verify.txt").read_text()
    check("3 required files (%d, missing %d); report sections (missing %d); next T5171; handoff first line consistent with bundle verification (%s)" % (len(REQ), len(miss), len(sec), bv),
          not miss and not sec and "T5171" in rep and handoff_ok(first, bv), {"missing": miss, "sections": sec, "first": first})
safe("3", s3)

def ids_ok(recs, titles):
    ids = [r["task"] for r in recs]; bad = [r["task"] for r in recs if titles.get(int(r["task"][1:])) != r["title"]]
    return ids == ["T%d" % i for i in range(5001, 5171)] and not bad, bad
def s4():
    R = jload("TASK5001_PLUS_TASK_RECORDS.json")["records"]; ok, bad = ids_ok(R, records82.titles())
    check("4 170 task IDs T5001-T5170 exactly once; %d title mismatches" % len(bad), ok and len(records82.titles()) == 170, {"bad": bad[:10]})
safe("4", s4)

def vocab_errors(recs):
    err = []
    for r in recs:
        if r["verdict"] not in records82.VOCAB or r["verdict"] == "PARTIALLY_PROVEN": err.append((r["task"], "vocab"))
        if r["verdict"] == "CONDITIONAL" and not r["conditions"]: err.append((r["task"], "no condition"))
        if re.search(r"(?i)\bSM (is )?DERIVED\b", r["result"]): err.append((r["task"], "SM claim"))
        if "@" in r["result"]: err.append((r["task"], "placeholder"))
    return err
def s5():
    R = jload("TASK5001_PLUS_TASK_RECORDS.json")["records"]; err = vocab_errors(R)
    check("5 flat vocabulary, PARTIALLY_PROVEN 0, CONDITIONAL with conditions, no SM-derived claim, no placeholders (%d errors)" % len(err), not err, {"err": err[:10]})
safe("5", s5)

def ops82(): return [l.split("\t")[0] for l in (ROOT / "tools/session82/ops82.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
def flows82(): return [l.split("\t")[2] for l in (ROOT / "tools/session82/ops82.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
def s6():
    ops = ops82(); cov = (ROOT / "mathematics-coverage.json").read_text(); cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text()
    flow = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(); rows = jload("docs/audit/evidence/session82/OPS_ROWS_S82.json")["ops"]
    graph_ops = {"typed-graph-82", "premise-classes-82", "struct-gate-82", "gate-antichain-82", "mcdt-endpoint-82"}
    miss = [o for o in ops if ("CCDRFinitePath." + o) not in cov or ("CCDRFinitePath." + o) not in cat]
    noexp = [o for o in ops if o not in rows and o not in graph_ops]
    check("6 %d registered *-82 operations in coverage + catalogue (missing %d); exported rows for all non-graph ops (missing %d); flow methods present" % (len(ops), len(miss), len(noexp)),
          len(ops) == 14 and not miss and not noexp and all(re.search(r"\b%s\s*\(" % f, flow) for f in flows82()), {"missing": miss, "noexport": noexp})
safe("6", s6)

SMLIT = [r"Rational\.of\(\s*-?2\s*,\s*3\s*\)", r"Rational\.of\(\s*-?1\s*,\s*3\s*\)", r"Rational\.of\(\s*-?4\s*,\s*3\s*\)", r"Rational\.of\(\s*-?1\s*,\s*6\s*\)", r"(?i)\bhypercharge\s*=",
         r"\"[eud]\+?-?[LR]\"", r"(?i)\bnu_?[LR]\b\s*=", r"(?i)\bnFam\w*\s*=\s*3", r"(?i)famil\w*\s*(==|=)\s*3\b", r"su3:8,su2:3,u1:1", r"1:0,1:6,2:-3"]
def sm_hits(texts): return sorted({(f, p) for f, t in texts.items() for p in SMLIT if re.search(p, t)})
def s82_sources(): return {f: (ROOT / f).read_text(errors="ignore") for f in tree_files() if re.search(r"Session82\w*\.java$", f) and "/test/" not in f}
def s7():
    src = s82_sources(); hard = sm_hits(src)
    check("7 no hardcoded SM data in the %d Session 82 main sources" % len(src), len(src) >= 10 and not hard, {"hard": hard})
safe("7", s7)

def s8():
    G = jload("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); G81 = jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json")
    new = [e for e, v in G["premise_classes"].items() if v.get("session82_entry")]
    nodes = {n["id"]: n for n in G["nodes"]}; adopted = [e for e in new if nodes.get(e, {}).get("adoption", "NONE") not in ("NONE", "-") or e in G["author_enabled"]]
    check("8 adoption immutability: author-enabled set unchanged (%s); %d Session 82 premises, adopted %d" % (sorted(G["author_enabled"]) == sorted(G81["author_enabled"]), len(new), len(adopted)),
          sorted(G["author_enabled"]) == sorted(G81["author_enabled"]) and not adopted and len(new) == 4, {"adopted": adopted})
safe("8", s8)

def evaluator(Nn, En):
    memo = {}
    def d(i):
        if i in memo: return memo[i]
        memo[i] = False; x = Nn[i]
        if x["kind"] == "EXT": r = i in En
        elif x["own_claim"] not in ("PROVED", "INPUT"): r = False
        else: r = all(d(y) for y in x["all_of"]) and (not x["any_of"] or any(all(d(y) for y in alt) for alt in x["any_of"]))
        memo[i] = r; return r
    return d
def graph_errors(G, G81):
    Nn = {x["id"]: x for x in G["nodes"]}; ext = {i for i, x in Nn.items() if x["kind"] == "EXT"}; err = []
    modes = {"status_author": set(G["author_enabled"]), "status_all_extensions": ext, "status_no_extension": set()}
    for key, En in modes.items():
        d = evaluator(Nn, En)
        for i, x in Nn.items():
            if x["kind"].startswith("STRUCT82") and (x[key] in ("DERIVED", "CONDITIONAL")) != d(i): err.append(("prop", key, i))
    for n in G81["nodes"]:
        m = Nn.get(n["id"])
        if m is None or any(m.get(k) != n.get(k) for k in ("status_author", "status_all_extensions", "status_no_extension")): err.append(("v16", n["id"]))
    for c in ("S6_count", "S6_completeW", "S6_align"):
        if "P7.STRUCT82." + c not in Nn: err.append(("s6", c))
    nts = {e for e in ext if G["premise_classes"][e]["class"] != "TARGET_SHAPED"}
    if evaluator(Nn, nts)("P7.STRUCT82.GATE"): err.append(("nts-derives", ""))
    for part in G["mcdt_pmin"]:
        if not evaluator(Nn, nts | set(part))("P7.STRUCT82.GATE"): err.append(("insufficient", part))
        for p in part:
            if evaluator(Nn, (nts | set(part)) - {p})("P7.STRUCT82.GATE"): err.append(("dependent", part, p))
    return err
def s9():
    G = jload("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); G81 = jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"); err = graph_errors(G, G81)
    check("9 typed graph v17 (%d nodes / %d edges / %d violations): STRUCT82 re-propagation, v16 statuses unchanged, S6 split separate, %d P_min parts sufficient + independent (%d errors)" % (G["n_nodes"], G["n_edges"], len(G["violations"]), len(G["mcdt_pmin"]), len(err)),
          not err and not G["violations"] and len(G["mcdt_pmin"]) == 12, {"err": err[:10]})
safe("9", s9)

def s10():
    G = jload("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); G81 = jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"); n81 = {n["id"]: n for n in G81["nodes"]}
    phys = [n for n in G["nodes"] if n["kind"] == "GATE" and n["id"] in n81]; ch = [n["id"] for n in phys if n["status_author"] != n81[n["id"]]["status_author"]]
    S = jload("SM_DERIVATION_STATUS.json")
    check("10 physical firewall: %d v16 GATE nodes unchanged (changed %d); N-gates %s; SM %s" % (len(phys), len(ch), S["session82"]["n_gates"], "NOT_DERIVED" if "NOT_DERIVED" in S["current_task_status"] else "?"),
          not ch and S["session82"]["n_gates"] == "0/54" and "SM NOT_DERIVED" in S["current_task_status"], {"changed": ch})
safe("10", s10)

def meta(name):
    f = EV / name; out = {}
    if f.exists():
        for l in f.read_text().split("\n"):
            if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def s11():
    cm, fm = meta("compile_official.meta"), meta("focused_maven.meta"); r = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+)", fm.get("result", ""))
    ok = cm.get("exit") == "0" and fm.get("exit") == "0" and r and r.group(2) == "0" and r.group(3) == "0"
    check("11 official runs: compile exit %s; focused exit %s (%s)" % (cm.get("exit"), fm.get("exit"), fm.get("result", "-")), ok)
safe("11", s11)

def s12():
    det = {}
    R = jload("TASK5001_PLUS_TASK_RECORDS.json")["records"]; T = records82.titles()
    m = copy.deepcopy(R); m[40]["verdict"] = "PARTIALLY_PROVEN"; det["vocab: PARTIALLY_PROVEN"] = bool(vocab_errors(m))
    m = copy.deepcopy(R); m[10]["conditions"] = []; m[10]["verdict"] = "CONDITIONAL"; det["vocab: CONDITIONAL without condition"] = bool(vocab_errors(m))
    m = copy.deepcopy(R); del m[99]; det["ids: gap"] = not ids_ok(m, T)[0]
    m = copy.deepcopy(R); m[5]["title"] += " (edited)"; det["ids: title"] = not ids_ok(m, T)[0]
    det["hardcode: injected 2/3 hypercharge"] = bool(sm_hits({"X.java": "Rational y = Rational.of(2, 3);"}))
    G = jload("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); G81 = jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json")
    g = copy.deepcopy(G); g["premise_classes"]["X.A3.P7"]["class"] = "GENERIC"; det["graph: A3 reclassified GENERIC (NTS derives more)"] = bool(graph_errors(g, G81))
    g = copy.deepcopy(G); g["mcdt_pmin"][0] = g["mcdt_pmin"][0][:1]; det["graph: truncated P_min part"] = bool(graph_errors(g, G81))
    g = copy.deepcopy(G); nid = next(n for n in g["nodes"] if n["kind"].startswith("STRUCT82")); nid["status_author"] = "DERIVED" if nid["status_author"] != "DERIVED" else "BLOCKED"; det["graph: flipped STRUCT82 status"] = bool(graph_errors(g, G81))
    L = jload("docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json"); L["entries"][0]["sha256"] = "0" * 64; det["ledger: altered hash"] = bool(ledger_ok(L, PREREG))
    det["handoff: bundle claim without verification"] = not handoff_ok("Push session82.bundle history, not a squashed tree.", False)
    miss = [k for k, v in det.items() if not v]
    check("12 mutation tests: %d/%d injected defects detected" % (len(det) - len(miss), len(det)), not miss, {"undetected": miss})
safe("12", s12)

out = {"session": 82, "tool": "tools/session82/verify_session82.py", "tree": TREE, "head": git("rev-parse", "HEAD").stdout.strip(), "passed": sum(c["pass"] for c in checks), "total": len(checks), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "verify_session82.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
print("verify_session82: %d/%d PASS" % (out["passed"], out["total"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
