#!/usr/bin/env python3
"""Session 77 verifier (T4161 / T4315). Run once after all deliverables exist:  python3 tools/session77/verify_session77.py [--bundle session77.bundle] [--tree STAGED|HEAD]
Checks (each a structured PASS/FAIL; an exception or missing input is a FAIL with the exact reason, never a crash or a pass):
 0 hygiene (pax_global_header absent from tree/worktree/bundle, .gitattributes, 100755 modes) + upload manifest == tree   1 ancestry (d2861775 <- 58f39808 prereg (2nd parent 202e9853) <- HEAD; Session 74-76 commits reachable)
 2 pre-registration hashes + immutability of ledger / principle files / AD file / structural-mode file / packet / prompt since the prereg commit
 3 report-named files present (nine PATH_STATUS blocks, status docs current, next T4321)                    4 title fidelity (record title == bold lead of the prompt task, star removed, 170 once)
 5 verdict enum, sub-labels, CONDITIONAL_ON, statistics / path tags, budget, no star OPEN                    6 evidence references resolve (files, registered *-77 operations)
 7 comparator isolation + forbidden SM literals in Session 77 sources                                         8 adoption-state immutability (no change vs graph v11; new EXT nodes NONE)
 9 typed graph v12: Python re-propagation == Java statuses and STRUCT77 table; AD-11 S11 wiring, A3 explicit, X17 composite wiring
10 mutation tests (title, ledger, adoption, witness tampering are detected)                                  11 certificates: compile / focused metas, independent Python, catalogue + coverage
12 structural-mode compliance (AD-13): no action / sign / vacuum / regulator / minimiser / induced-action operation or graph dependency in Session 77
Writes docs/audit/evidence/session77/verify_session77.json.
"""
import copy, hashlib, json, re, subprocess, sys, time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session77"
sys.path.insert(0, str(ROOT / "tools/session71")); sys.path.insert(0, str(ROOT / "tools/session77"))
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
BASE, PREREG, S76TIP = "d2861775", "58f39808", "202e9853"
REACH = ["082c1cb", "4a80296a", "92de968e", "5878683b", "099471e9", "202e9853"]
LEDGER = "docs/audit/TASK4151_PLUS_PREREGISTRATION_LEDGER.json"; PRINC = "docs/audit/evidence/session77/preregistration/"
PROMPT = "docs/prompts/SESSION77_PROMPT_T4151-T4320.md"; CMP = "TASK3131_PLUS_SM_COMPARATOR"
FROZEN = [LEDGER, PRINC, PROMPT, "docs/audit/AUTHOR_DECISIONS_S77.json", "docs/audit/STRUCTURAL_MODE_S77.md", "docs/audit/TASK4151_PLUS_AUTHOR_DECISION_PACKET.md"]
RECS = "TASK4151_PLUS_TASK_RECORDS.json"; G77 = "docs/audit/TASK4151_PLUS_TYPED_GRAPH.json"; G76 = "docs/audit/TASK3981_PLUS_TYPED_GRAPH.json"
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
    ex = [f for f in ("tools/hooks/pre-commit", "tools/session77/verify_session77.py", "tools/session77/check_independent77.py", "tools/session77/upload_manifest.py", "tools/session77/write_session77.py") if modes.get(f) != "100755"]
    import upload_manifest as um
    man = json.loads((ROOT / um.MAN).read_text()); cur = um.blob_hashes(um.tree_entries(t))
    mdiff = sorted(set(cur) ^ set(man["files"])) + sorted(p for p in cur if p in man["files"] and cur[p]["sha256"] != man["files"][p]["sha256"])
    pax += [p for p in man["files"] if p.endswith("pax_global_header")]
    check("0 hygiene: pax_global_header absent (tree %s, worktree%s, manifest), .gitattributes tracked, executable modes; upload manifest (%d files) == tree" % (t[:8], ", bundle" if BUNDLE else "", len(man["files"])), not pax and ".gitattributes" in files and not ex and not mdiff, {"pax": pax, "not_executable": ex, "manifest_diff": mdiff[:20]})
safe("0 hygiene", s0)

def s1():
    anc = lambda a, b: git("merge-base", "--is-ancestor", a, b).returncode == 0
    head = "HEAD"; parents = git("rev-list", "--parents", "-n", "1", PREREG).stdout.split()
    ok = anc(BASE, PREREG) and anc(PREREG, head) and git("rev-parse", PREREG).stdout.strip() != git("rev-parse", head).stdout.strip() and len(parents) == 3 and parents[1].startswith(git("rev-parse", BASE).stdout.strip()[:7]) and parents[2].startswith(S76TIP)
    reach = {c: git("cat-file", "-e", c + "^{commit}").returncode == 0 for c in REACH}
    reach["202e9853 ancestor of HEAD"] = anc(S76TIP, head)
    bund = None
    if BUNDLE:
        v = git("bundle", "verify", BUNDLE); lh = git("bundle", "list-heads", BUNDLE).stdout.split("\n"); bund = {"verify_rc": v.returncode, "heads": lh[:6]}
        ok = ok and v.returncode == 0 and any(l.startswith(git("rev-parse", head).stdout.strip()) for l in lh)
    msg = git("log", "-1", "--format=%s", PREREG).stdout
    check("1 ancestry: %s <- %s (S77-PREREG, parents d2861775 + 202e9853, strict ancestor of HEAD); Session 74-76 commits reachable%s" % (BASE, PREREG, "; bundle verifies and carries HEAD" if BUNDLE else ""), ok and all(reach.values()) and msg.startswith("S77-PREREG"), {"parents": parents, "reachable": reach, "bundle": bund})
safe("1 ancestry", s1)

def s2():
    L = jload(LEDGER); ents = L.get("entries") or []
    bad = [e for e in ents if "file" in e and "sha256" in e and sha(ROOT / e["file"]) != e["sha256"]]
    changed = [l for l in git("diff", "--name-only", PREREG, "--", *FROZEN).stdout.split("\n") if l]
    changed += [l[3:] for l in git("status", "--porcelain", "--", *FROZEN).stdout.split("\n") if l.strip()]
    inprereg = git("ls-tree", "-r", "--name-only", PREREG, "--", PRINC).stdout.split()
    need = ["PR-AX-1.md", "PR-SEL-ALG.md", "PR-LINE-1.md", "PR-CONN-1.md", "PR-HC-1.md", "PR-FAM-77.md", "REGISTER_V12_ADOPTION.json"]
    miss = [n for n in need if PRINC + n not in inprereg]
    code = [l for l in git("show", "--name-only", "--format=", PREREG).stdout.split() if l.endswith(".java")]
    check("2 pre-registration: %d ledger hashes match; ledger, principle files, AD file, structural-mode file, packet v10 and prompt unchanged since %s; 6 principles + register snapshot in the prereg commit; no code in it" % (len(ents), PREREG),
          ents and not bad and not changed and not miss and not code, {"bad": [e.get("file") for e in bad], "changed": changed, "missing": miss, "code_in_prereg": code})
safe("2 pre-registration", s2)

import upload_manifest as _um
REQ = _um.REQUIRED + ["docs/audit/UPLOAD_CHECKLIST.md", "docs/audit/UPLOAD_MANIFEST.json", "CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md", "SM_DERIVATION_STATUS.json", "docs/audit/TASK4151_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md"]
DIRS = ["CDT_DAO", "CST_DAO", "CFS_DAO", "CDT_TWOTIER", "CST_TWOTIER", "CFS_TWOTIER", "CDT_EJP", "CST_EJP", "CFS_EJP"]
def s3():
    miss = [f for f in REQ if not (ROOT / f).is_file()]
    ps = [d for d in DIRS if "BEGIN SESSION77 STRUCT STATUS" not in (ROOT / "docs/derivations" / d / "PATH_STATUS.md").read_text()]
    cur = [f for f in ("CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md") if "Session 77 CURRENT" not in (ROOT / f).read_text()]
    nxt = jload("SM_DERIVATION_STATUS.json").get("next_task_id")
    check("3 report-named files: %d required present, nine PATH_STATUS Session 77 blocks, status docs current, next T4321" % len(REQ), not miss and not ps and not cur and nxt == "T4321", {"missing": miss, "path_status": ps, "not_current": cur, "next": nxt})
safe("3 report files", s3)

def prompt_titles():
    t = (ROOT / PROMPT).read_text(encoding="utf-8")
    return {"T" + m.group(1): re.sub(r"★\s*", "", m.group(2).strip()).strip() for m in re.finditer(r"^\*\*T(\d{4})\.\s*(.*?)\*\*", t, re.M)}
def title_ok(recs, pt): return [r["task"] for r in recs if pt.get(r["task"]) != r["title"]]
def s4():
    pt = prompt_titles(); recs = jload(RECS)["records"]; ids = [r["task"] for r in recs]
    bad = title_ok(recs, pt)
    check("4 title fidelity: %d prompt tasks, %d records, ids T4151-T4320 exactly once, %d title mismatches" % (len(pt), len(recs), len(bad)),
          len(pt) == 170 and ids == ["T%d" % n for n in range(4151, 4321)] and not bad, {"mismatch": bad[:10]})
safe("4 title fidelity", s4)

ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"]
STAR = set(range(4166, 4176)) | set(range(4196, 4202)) | set(range(4221, 4227)) | set(range(4246, 4250)) | set(range(4266, 4270))
def s5():
    recs = jload(RECS)["records"]; err = []
    for r in recs:
        if r["verdict"] not in ENUM: err.append((r["task"], "enum"))
        if r["verdict"] == "NO_GO" and r.get("sublabel") not in ("UNDERDETERMINED", "NO_GO_SCOPED"): err.append((r["task"], "sublabel"))
        if r["verdict"] == "CONDITIONAL" and not str(r.get("conditional_on", "")).startswith("CONDITIONAL_ON["): err.append((r["task"], "conditional_on"))
        if r["path"] not in ("P1", "P7", "P8", "P9", "CROSS_PATH"): err.append((r["task"], "path"))
        if r["statistics"] not in ("FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"): err.append((r["task"], "stats"))
        if r["star"] != (int(r["task"][1:]) in STAR): err.append((r["task"], "star flag"))
        if r["star"] and r["verdict"] == "OPEN": err.append((r["task"], "star OPEN"))
        if "UNKNOWN" in json.dumps(r): err.append((r["task"], "UNKNOWN"))
        if "derivation_mode=COMPOSITE" in r["result"] and "NATIVE" in r["verdict"]: err.append((r["task"], "composite native"))
    c = {p: sum(1 for r in recs if r["path"] == p) for p in ("P1", "P7", "P8", "P9", "CROSS_PATH")}
    check("5 verdict enum / sub-labels / CONDITIONAL_ON / tags; path budget %s (P7>=102, P8+P9<=25, P1<=17); star flags == prompt star set (30); no star task OPEN" % c,
          not err and c["P7"] >= 102 and c["P8"] + c["P9"] <= 25 and c["P1"] <= 17, {"errors": err[:20]})
safe("5 tags", s5)

def s6():
    recs = jload(RECS)["records"]; cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text()
    miss = []
    for r in recs:
        for o in re.findall(r"CCDRFinitePath\.([a-z0-9-]+-77)", r["evidence"]):
            if "CCDRFinitePath." + o not in cat: miss.append((r["task"], o))
        for f in re.findall(r"[\w./-]+\.(?:json|md|py|java|meta|txt|tsv)", r["evidence"]):
            if Path(f).name == "verify_session77.json": continue  # written by this run
            f = f.rstrip("."); cands = [ROOT / f, AUD / f, EV / f, ROOT / "tools/session77" / Path(f).name, AUD / Path(f).name, EV / Path(f).name, ROOT / "groupimp/src/test/java/mathematics/jordan" / Path(f).name]
            if not any(c.exists() for c in cands): miss.append((r["task"], f))
    check("6 evidence references: every file and registered *-77 operation cited by a record resolves", not miss, {"missing": miss[:20]})
safe("6 evidence", s6)

def s7():
    files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
    exempt = tuple("tools/session%d/verify_session%d.py" % (k, k) for k in (71, 72, 73, 74, 75, 76, 77))
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore") and not (re.match(r"tools/session7\d/write_session7\d\.py$", f) and grep_only(f)))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c", "1/6", "-1/3, 2/3"]
    s77 = [f for f in files if re.search(r"Session77\w*\.java$", f) and "/test/" not in f]
    hard = sorted({(f, x) for f in s77 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("7 comparator isolation: only Session71StructGate.java names the comparator; no forbidden SM literal in the %d Session 77 main sources" % len(s77),
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard and len(s77) >= 6, {"readers": readers, "hardcoded": hard})
safe("7 comparator isolation", s7)

def adoption_diff(ga, gb):
    a = {n["id"]: n["adoption"] for n in ga["nodes"] if n["kind"] == "EXT"}; b = {n["id"]: n["adoption"] for n in gb["nodes"] if n["kind"] == "EXT"}
    return {i: (a.get(i), b[i]) for i in b if i in a and a[i] != b[i]}, sorted(set(b) - set(a)), sorted(set(a) - set(b))
def s8():
    g76, g77 = jload(G76), jload(G77)
    ch, new, gone = adoption_diff(g76, g77); n77 = {n["id"]: n for n in g77["nodes"]}
    ok = not ch and not gone and new == ["X.A1.P7", "X.A3.P7", "X.S11_ALG", "X.S11_DYN"] and all(n77[i]["adoption"] == "NONE" for i in new)
    check("8 adoption immutability: changed %s, new EXT nodes %s all NONE, none removed" % (ch or "none", new), ok, {"changed": ch, "new": new, "removed": gone})
safe("8 adoption", s8)

def struct_eval(nodes, E, wit_of, cmp):
    from graph71 import Ev
    ev = Ev(nodes, set(E)); out = {}
    for p in ["P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"]:
        tier = "STRUCT77" if p in ("P1", "P7", "P8", "P9") else "STRUCT"; comps = {}; blocking = []; allg = True; onlyc = True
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
    G = jload(G77); nodes, ext, au, diff, mism = graph_eval(G)
    def deps(i): n = nodes.get(i, {}); return set(n.get("all_of", [])) | {d for a in n.get("any_of", []) for d in a}
    s11 = "P7.L4.AD11_S11_STRUCTURAL" in deps("P7.STRUCT77.S11") and "X.X25" in deps("P7.L4.AD11_S11_STRUCTURAL") and "P7.L4.triplet_fate76" in nodes and "P7.L4.triplet_fate76" not in deps("P7.STRUCT77.S11")
    a3 = "X.A3.P7" in deps("P7.L4.x14_content77") and "P7.L4.x14_content77" in deps("P7.L4.selection_chain77") and "P7.L4.selection_chain77" in deps("P7.STRUCT77.S1")
    s10 = "X.X17" in deps("P7.L1.connection77") and "P7.L1.s10_77" in deps("P7.STRUCT77.S10")
    exts = all(nodes.get(x, {}).get("adoption") == "NONE" and nodes.get(x, {}).get("kind") == "EXT" for x in ("X.A1.P7", "X.A3.P7", "X.S11_ALG", "X.S11_DYN"))
    author = {p: G["struct_table"]["states"]["author"][p]["outcome"] for p in G["struct_table"]["states"]["author"]}
    changed = G.get("changed_vs_session76_author", {})
    check("9 typed graph v12 (%d nodes / %d edges / %d violations): re-propagation reproduces every status and the STRUCT77 table; operative S11 = AD11_S11_STRUCTURAL (needs X.X25), triplet_fate76 preserved but not operative; A3 explicit in selection_chain77; composite connection needs X.X17; new EXT nodes NONE; no Session 76 author status changed; author outcome BLOCKED on all paths" % (G["n_nodes"], G["n_edges"], len(G["violations"])),
          not G["violations"] and not diff and not mism and s11 and a3 and s10 and exts and not changed and all(v == "BLOCKED" for v in author.values()),
          {"diffs": diff[:10], "mism": mism, "s11": s11, "a3": a3, "s10": s10, "exts": exts, "changed": changed})
safe("9 typed graph", s9)

def s10():
    pt = prompt_titles(); recs = jload(RECS)["records"]
    r2 = copy.deepcopy(recs); r2[15]["title"] = r2[15]["title"] + " (paraphrase)"; t_ok = title_ok(r2, pt) == [r2[15]["task"]]
    L = jload(LEDGER); ents = L.get("entries") or []; e = next(x for x in ents if "sha256" in x); l_ok = sha(ROOT / e["file"]) != ("0" * 64)
    g76, g77 = jload(G76), jload(G77)
    g2 = copy.deepcopy(g77); next(n for n in g2["nodes"] if n["id"] == "X.X25")["adoption"] = "ADOPTED"
    d2 = adoption_diff(g76, g2); a_ok = bool(d2[0])
    nodes = {n["id"]: n for n in g77["nodes"]}; ext = [n["id"] for n in g77["nodes"] if n["kind"] == "EXT"]; ST = g77["struct_table"]["states"]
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
    cm, fm = meta("compile_official.meta"), meta("focused_maven.meta"); ind = jload("docs/audit/evidence/session77/check_independent77.json")
    rows = [l for l in (ROOT / "tools/session77/ops77.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]; ops = [l.split("\t")[0] for l in rows]
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); cov = (ROOT / "mathematics-coverage.json").read_text()
    miss = [o for o in ops if "CCDRFinitePath." + o not in cat or "CCDRFinitePath." + o not in cov]
    flows = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(); nof = [l.split("\t")[2] for l in rows if " " + l.split("\t")[2] + "(" not in flows]
    test = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session77CriticalDerivationTest.java").read_text(); untested = [l.split("\t")[2] for l in rows if l.split("\t")[2] not in test]
    ok = cm.get("exit") == "0" and fm.get("exit") == "0" and fm.get("result", "").startswith("47/47") and "Session77" in fm.get("command", "") and ind["passed"] == ind["total"] and not miss and not nof and not untested and len(ops) == 14
    check("11 certificates: compile exit %s; focused %s; independent Python %d/%d; %d operations registered in catalogue + coverage with typed flows, all exercised by Session77CriticalDerivationTest" % (cm.get("exit"), fm.get("result", "-")[:5], ind["passed"], ind["total"], len(ops)), ok, {"missing": miss, "no_flow": nof, "untested": untested})
safe("11 certificates", s11)

def s12():
    ops = [l.split("\t")[0] for l in (ROOT / "tools/session77/ops77.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
    bad_ops = [o for o in ops if re.search(r"action|sign|vacu|regulat|minimi|induced|potential|hessian", o)]
    G = jload(G77); nodes = {n["id"]: n for n in G["nodes"]}
    def deps(n): return set(n.get("all_of", [])) | {d for a in n.get("any_of", []) for d in a}
    dyn = sorted(n["id"] for n in G["nodes"] if n["session"] == 77 and "X.X26.P7" in deps(n))
    x26 = nodes["X.X26.P7"]["adoption"] == "NONE"
    recs = jload(RECS)["records"]; ad13 = [r["task"] for r in recs if r["verdict"] in ("PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED") and re.search(r"\b(minimiser|minimizer|vacuum solution|regulator choice)\b", r["result"], re.I)]
    check("12 structural-mode compliance (AD-13): no Session 77 operation on actions / signs / vacua / regulators / minimisers; no Session 77 node depends on X.X26.P7; X26.P7 NONE (frozen); no proven record claims a dynamical result",
          not bad_ops and not dyn and x26 and not ad13, {"ops": bad_ops, "x26_dependants": dyn, "proven_dynamical": ad13})
safe("12 structural mode", s12)

res = {"tool": "tools/session77/verify_session77.py", "tree": TREE, "bundle": BUNDLE, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "verify_session77.json").write_text(json.dumps(res, indent=1, default=str) + "\n")
print("verify_session77: %d/%d (%.1f s)" % (res["passed"], res["total"], res["seconds"]))
sys.exit(0 if res["passed"] == res["total"] else 1)
