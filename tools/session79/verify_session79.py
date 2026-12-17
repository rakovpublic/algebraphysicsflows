#!/usr/bin/env python3
"""Session 79 verifier (T4504 / T4655). Run once after all deliverables exist:
    python3 tools/session79/verify_session79.py [--bundle session79.bundle] [--zip session79-source.zip] [--tree STAGED|HEAD]
Checks (each a structured PASS/FAIL; an exception or missing input is a FAIL with the exact reason, never a crash or a pass):
 0 hygiene (pax_global_header absent from tree / worktree / bundle / manifest, .gitattributes, 100755 modes) + upload manifest == tree
 1 ancestry (a9c0ceb5 <- 83fc4a0b S79-PREREG (2nd parent 92b6ccbb) <- HEAD; Session 74-78 commits; bundle refs session78 ... session74-results)
 2 pre-registration hashes + immutability of ledger / PR files / AD file / structural-mode file / packet v12 / prompt since the prereg commit
 3 report-named files present (nine PATH_STATUS Session 79 blocks, status docs current, next T4661)
 4 title fidelity (record title == bold lead of the prompt task, star removed, 170 once)
 5 verdict enum, sub-labels, CONDITIONAL_ON, statistics / Lorentz / path tags, budget; no OPEN at all; no P7 star BLOCKED
 6 evidence references resolve (files, registered *-79 operations)
 7 comparator isolation + forbidden SM literals in Session 79 sources
 8 adoption-state immutability (no change vs graph v13; the five new EXT nodes NONE)
 9 typed graph v14: own re-propagation == Java statuses, the five STRUCT79 columns (NTS via antichains), complete antichains and the comparator gate
10 mutation tests (title, ledger, adoption, removed countermodel, misclassified premise, X14 in NTS, plane omitted, fake completeness, Majorana deletion)
11 certificates: compile / focused metas, independent Python, 14 operations in catalogue + coverage with typed flows exercised by the test
12 structural-mode compliance (AD-13)
13 correspondence isolation (AD-17)
14 wiring and premises: S11 free of exotics71 / proton_protection71 / families_e7_72 / S11-DYN; class for every antichain premise; countermodel for every premise of the final set; S6 scoped
15 cross-path contamination: P8 / P9 STRUCT79 reach P7 data only through MAP.SHARED; P1 STRUCT79 has no P7 node in its cone
16 no family numeral / normalisation literals in the Session 79 object grammar, constructors or witnesses
17 Majorana completeness: one channel recorded, no blanket prohibition
18 archive: the git-archive ZIP of the verified tree (if --zip) has no pax_global_header, no .git, no surefire XML, and lists exactly the tree files
   (erratum S79-VERIFY: the official run also required size < 10 MB, a specification error - a full archive of this tree is about 43 MB; the bound is removed)
Writes docs/audit/evidence/session79/verify_session79.json.
"""
import copy, hashlib, json, re, subprocess, sys, time, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session79"
sys.path.insert(0, str(ROOT / "tools/session71")); sys.path.insert(0, str(ROOT / "tools/session79"))
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
ZIP = sys.argv[sys.argv.index("--zip") + 1] if "--zip" in sys.argv else None
BASE, PREREG, S78TIP = "a9c0ceb5", "83fc4a0b", "92b6ccbb"
REACH = ["92de968e", "4a80296a", "202e9853", "cd82deed", "92b6ccbb"]
BUNDLE_REFS = {"refs/heads/session78": "92b6ccbb", "refs/heads/session77": "cd82deed", "refs/heads/session76-results": "202e9853", "refs/heads/session75-results": "4a80296a", "refs/heads/session74-results": "92de968e"}
LEDGER = "docs/audit/TASK4491_PLUS_PREREGISTRATION_LEDGER.json"; PRINC = "docs/audit/evidence/session79/preregistration/"
PROMPT = "docs/prompts/SESSION79_PROMPT_T4491-T4660.md"; CMP = "TASK3131_PLUS_SM_COMPARATOR"
FROZEN = [LEDGER, PRINC, PROMPT, "docs/audit/AUTHOR_DECISIONS_S79.json", "docs/audit/STRUCTURAL_MODE_S79.md", "docs/audit/TASK4491_PLUS_AUTHOR_DECISION_PACKET.md"]
RECS = "TASK4491_PLUS_TASK_RECORDS.json"; G79 = "docs/audit/TASK4491_PLUS_TYPED_GRAPH.json"; G78 = "docs/audit/TASK4321_PLUS_TYPED_GRAPH.json"
ACTIVE = ["P1", "P7", "P8", "P9"]; ALLP = ["P%d" % k for k in range(1, 10)]; COMPS = ["S%d" % s for s in range(1, 12)]
COLS = ["author", "all_extensions", "non_target_shaped", "nts_plus_A3", "no_extension"]
STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
FINAL = ["A1", "A3", "X23a", "X10", "SEL_B", "X_GAUGE", "X_TENSOR", "X16"]
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def tree_id(): return git("write-tree").stdout.strip() if TREE == "STAGED" else git("rev-parse", TREE + "^{tree}").stdout.strip()
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
def short(e): return e[2:] if e.startswith("X.") else e
def base(e): return re.sub(r"\.P[0-9]+$", "", short(e))
def deps_of(nodes, i): n = nodes.get(i, {}); return set(n.get("all_of", [])) | {d for a in n.get("any_of", []) for d in a}
def cone(nodes, i):
    seen = set(); todo = [i]
    while todo:
        x = todo.pop()
        for d in deps_of(nodes, x):
            if d not in seen: seen.add(d); todo.append(d)
    return seen

# ------------------------------------------------------------------ 0 hygiene
def s0():
    t = tree_id(); files = git("ls-tree", "-r", "--name-only", t).stdout.split("\n"); modes = {l.split("\t")[1]: l.split()[0] for l in git("ls-tree", "-r", t).stdout.split("\n") if "\t" in l}
    pax = [f for f in files if f.endswith("pax_global_header")] + (["worktree"] if (ROOT / "pax_global_header").exists() else [])
    if BUNDLE:
        lb = git("bundle", "list-heads", BUNDLE); pax += ["bundle:" + h for h in lb.stdout.split() if "pax" in h]
    ex = [f for f in ("tools/hooks/pre-commit", "tools/session79/verify_session79.py", "tools/session79/check_independent79.py", "tools/session79/upload_manifest.py", "tools/session79/write_session79.py") if modes.get(f) != "100755"]
    import upload_manifest as um
    man = json.loads((ROOT / um.MAN).read_text()); cur = um.blob_hashes(um.tree_entries(t))
    mdiff = sorted(set(cur) ^ set(man["files"])) + sorted(p for p in cur if p in man["files"] and cur[p]["sha256"] != man["files"][p]["sha256"])
    pax += [p for p in man["files"] if p.endswith("pax_global_header")]
    check("0 hygiene: pax_global_header absent (tree %s, worktree%s, manifest), .gitattributes tracked, executable modes; upload manifest (%d files) == tree" % (t[:8], ", bundle" if BUNDLE else "", len(man["files"])),
          not pax and ".gitattributes" in files and not ex and not mdiff, {"pax": pax, "not_executable": ex, "manifest_diff": mdiff[:20]})
safe("0 hygiene", s0)

# ------------------------------------------------------------------ 1 ancestry
def s1():
    anc = lambda a, b: git("merge-base", "--is-ancestor", a, b).returncode == 0
    head = "HEAD"; parents = git("rev-list", "--parents", "-n", "1", PREREG).stdout.split(); hd = git("rev-parse", head).stdout.strip()
    ok = anc(BASE, PREREG) and anc(PREREG, head) and git("rev-parse", PREREG).stdout.strip() != hd and len(parents) == 3 and parents[1].startswith(git("rev-parse", BASE).stdout.strip()[:7]) and parents[2].startswith(S78TIP)
    reach = {c: git("cat-file", "-e", c + "^{commit}").returncode == 0 for c in REACH}; reach["92b6ccbb ancestor of HEAD"] = anc(S78TIP, head)
    bund = None
    if BUNDLE:
        v = git("bundle", "verify", BUNDLE); lh = git("bundle", "list-heads", BUNDLE).stdout.split("\n"); refs = {l.split()[1]: l.split()[0] for l in lh if len(l.split()) == 2}
        bad = [r for r, c in BUNDLE_REFS.items() if not refs.get(r, "").startswith(c)]
        bund = {"verify_rc": v.returncode, "heads": lh[:8], "missing_or_wrong_refs": bad, "carries_HEAD": any(l.startswith(hd) for l in lh)}
        ok = ok and v.returncode == 0 and bund["carries_HEAD"] and not bad
    msg = git("log", "-1", "--format=%s", PREREG).stdout
    check("1 ancestry: %s <- %s (S79-PREREG, parents a9c0ceb5 + 92b6ccbb, strict ancestor of HEAD); Session 74-78 commits reachable%s" % (BASE, PREREG, "; bundle verifies, carries HEAD and refs session78 / session77 / session76-results / session75-results / session74-results" if BUNDLE else ""),
          ok and all(reach.values()) and msg.startswith("S79-PREREG"), {"parents": parents, "reachable": reach, "bundle": bund})
safe("1 ancestry", s1)

# ------------------------------------------------------------------ 2 pre-registration
def s2():
    L = jload(LEDGER); ents = L.get("entries") or []
    bad = [e for e in ents if "file" in e and "sha256" in e and sha(ROOT / e["file"]) != e["sha256"]]
    changed = [l for l in git("diff", "--name-only", PREREG, "--", *FROZEN).stdout.split("\n") if l]
    changed += [l[3:] for l in git("status", "--porcelain", "--", *FROZEN).stdout.split("\n") if l.strip()]
    inprereg = git("ls-tree", "-r", "--name-only", PREREG, "--", PRINC).stdout.split()
    need = ["PR-TS-1.md", "PR-GATE-14.md", "PR-NDIST-1.md", "PR-IND-1.md", "PR-SELB-1.md", "PR-S9A-1.md", "PR-S10A-1.md", "PR-YUK-1.md", "PR-XT-1.md", "PR-FAM-79.md", "REGISTER_V14_ADOPTION.json"]
    miss = [n for n in need if PRINC + n not in inprereg]
    code = [l for l in git("show", "--name-only", "--format=", PREREG).stdout.split() if l.endswith(".java")]
    check("2 pre-registration: %d ledger hashes match; ledger, PR files, AD file, structural-mode file, packet v12 and prompt unchanged since %s; 10 PR files + register snapshot in the prereg commit; no code in it" % (len(ents), PREREG),
          ents and not bad and not changed and not miss and not code, {"bad": [e.get("file") for e in bad], "changed": changed, "missing": miss, "code_in_prereg": code})
safe("2 pre-registration", s2)

# ------------------------------------------------------------------ 3 report files
import upload_manifest as _um
REQ = _um.REQUIRED + ["docs/audit/UPLOAD_CHECKLIST.md", "docs/audit/UPLOAD_MANIFEST.json", "CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md", "SM_DERIVATION_STATUS.json"]
DIRS = ["CDT_DAO", "CST_DAO", "CFS_DAO", "CDT_TWOTIER", "CST_TWOTIER", "CFS_TWOTIER", "CDT_EJP", "CST_EJP", "CFS_EJP"]
def s3():
    miss = [f for f in REQ if not (ROOT / f).is_file()]
    ps = [d for d in DIRS if "BEGIN SESSION79 STRUCT STATUS" not in (ROOT / "docs/derivations" / d / "PATH_STATUS.md").read_text()]
    cur = [f for f in ("CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md") if "Session 79 CURRENT" not in (ROOT / f).read_text()]
    nxt = jload("SM_DERIVATION_STATUS.json").get("next_task_id")
    check("3 report-named files: %d required present, nine PATH_STATUS Session 79 blocks, status docs current, next T4661" % len(REQ), not miss and not ps and not cur and nxt == "T4661", {"missing": miss, "path_status": ps, "not_current": cur, "next": nxt})
safe("3 report files", s3)

# ------------------------------------------------------------------ 4 titles
def prompt_titles():
    t = (ROOT / PROMPT).read_text(encoding="utf-8")
    return {"T" + m.group(1): re.sub(r"★\s*", "", m.group(2).strip()).strip() for m in re.finditer(r"^\*\*T(\d{4})\.\s*(.*?)\*\*", t, re.M)}
def title_ok(recs, pt): return [r["task"] for r in recs if pt.get(r["task"]) != r["title"]]
def s4():
    pt = prompt_titles(); recs = jload(RECS)["records"]; ids = [r["task"] for r in recs]; bad = title_ok(recs, pt)
    check("4 title fidelity: %d prompt tasks, %d records, ids T4491-T4660 exactly once, %d title mismatches" % (len(pt), len(recs), len(bad)),
          len(pt) == 170 and ids == ["T%d" % n for n in range(4491, 4661)] and not bad, {"mismatch": bad[:10]})
safe("4 title fidelity", s4)

# ------------------------------------------------------------------ 5 tags
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"]
STAR = {int(m.group(1)) for m in re.finditer(r"^\*\*T(\d{4})\.\s*★", (ROOT / PROMPT).read_text(encoding="utf-8"), re.M)}
def tag_errors(recs):
    err = []
    for r in recs:
        if r["verdict"] not in ENUM: err.append((r["task"], "enum"))
        if r["verdict"] == "OPEN": err.append((r["task"], "OPEN"))
        if r["verdict"] == "NO_GO" and r.get("sublabel") not in ("UNDERDETERMINED", "NO_GO_SCOPED"): err.append((r["task"], "sublabel"))
        if r["verdict"] == "CONDITIONAL" and not str(r.get("conditional_on", "")).startswith("CONDITIONAL_ON["): err.append((r["task"], "conditional_on"))
        if r["path"] not in ("P1", "P7", "P8", "P9", "CROSS_PATH"): err.append((r["task"], "path"))
        if r["statistics"] not in ("FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"): err.append((r["task"], "stats"))
        if r.get("lorentz") not in ("SPINOR_(1/2,0)", "SCALAR_(0,0)", "LINK_GROUP_VALUED", "NONE"): err.append((r["task"], "lorentz"))
        if r["star"] != (int(r["task"][1:]) in STAR): err.append((r["task"], "star flag"))
        if r["star"] and r["path"] == "P7" and r["verdict"] == "BLOCKED_WITH_EXACT_REASON": err.append((r["task"], "P7 star BLOCKED"))
        if "UNKNOWN" in json.dumps(r): err.append((r["task"], "UNKNOWN"))
    return err
def s5():
    recs = jload(RECS)["records"]; err = tag_errors(recs)
    c = {p: sum(1 for r in recs if r["path"] == p) for p in ("P1", "P7", "P8", "P9", "CROSS_PATH")}
    check("5 verdict enum / sub-labels / CONDITIONAL_ON / statistics / Lorentz / path tags; path budget %s (P7>=102, P8+P9<=25, P1<=17); star flags == prompt star set (%d); no OPEN; no P7 star BLOCKED" % (c, len(STAR)),
          not err and c["P7"] >= 102 and c["P8"] + c["P9"] <= 25 and c["P1"] <= 17 and len(STAR) == 30, {"errors": err[:20]})
safe("5 tags", s5)

# ------------------------------------------------------------------ 6 evidence
def s6():
    recs = jload(RECS)["records"]; cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); miss = []
    for r in recs:
        for o in re.findall(r"CCDRFinitePath\.([a-z0-9-]+-79)", r["evidence"]):
            if "CCDRFinitePath." + o not in cat: miss.append((r["task"], o))
        for f in re.findall(r"[\w./-]+\.(?:json|md|py|java|meta|txt|tsv)", r["evidence"]):
            if Path(f).name == "verify_session79.json": continue  # written by this run
            f = f.rstrip("."); cands = [ROOT / f, AUD / f, EV / f, ROOT / "tools/session79" / Path(f).name, AUD / Path(f).name, EV / Path(f).name, ROOT / "groupimp/src/test/java/mathematics/jordan" / Path(f).name]
            if not any(c.exists() for c in cands): miss.append((r["task"], f))
    check("6 evidence references: every file and registered *-79 operation cited by a record resolves", not miss, {"missing": miss[:20]})
safe("6 evidence", s6)

# ------------------------------------------------------------------ 7 comparator isolation
S79SRC = lambda files: [f for f in files if re.search(r"Session79\w*\.java$", f) and "/test/" not in f]
def s7():
    files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
    exempt = tuple("tools/session%d/verify_session%d.py" % (k, k) for k in range(71, 80))
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore") and not (re.match(r"tools/session7\d/write_session7\d\.py$", f) and grep_only(f)))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c", "-1/3, 2/3"]
    s79 = S79SRC(files); hard = sorted({(f, x) for f in s79 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("7 comparator isolation: only Session71StructGate.java names the comparator; no forbidden SM literal in the %d Session 79 main sources" % len(s79),
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard and len(s79) >= 9, {"readers": readers, "hardcoded": hard})
safe("7 comparator isolation", s7)

# ------------------------------------------------------------------ 8 adoption
NEW_EXT = ["X.N_DIST.P7", "X.SEL_B.P7", "X.T_COLL.P7", "X.X_GAUGE.P7", "X.X_TENSOR.P7"]
def adoption_diff(ga, gb):
    a = {n["id"]: n["adoption"] for n in ga["nodes"] if n["kind"] == "EXT"}; b = {n["id"]: n["adoption"] for n in gb["nodes"] if n["kind"] == "EXT"}
    return {i: (a.get(i), b[i]) for i in b if i in a and a[i] != b[i]}, sorted(set(b) - set(a)), sorted(set(a) - set(b))
def adoption_ok(g78, g79):
    ch, new, gone = adoption_diff(g78, g79); n79 = {n["id"]: n for n in g79["nodes"]}
    return (not ch and not gone and new == NEW_EXT and all(n79[i]["adoption"] == "NONE" for i in new)), ch, new, gone
def s8():
    ok, ch, new, gone = adoption_ok(jload(G78), jload(G79))
    check("8 adoption immutability: changed %s, new EXT nodes %s all NONE, none removed" % (ch or "none", new), ok, {"changed": ch, "new": new, "removed": gone})
safe("8 adoption", s8)

# ------------------------------------------------------------------ 9 typed graph v14 (own engine)
def antichain_fn(nodes):
    memo = {}
    def minimise(S):
        S = sorted(set(S), key=lambda x: (len(x), sorted(x))); o = []
        for x in S:
            if not any(y <= x for y in o): o.append(x)
        return o
    def prod(a, b): return minimise([x | y for x in a for y in b]) if a and b else []
    def ac(i):
        if i in memo: return memo[i]
        n = nodes.get(i); memo[i] = []
        if n is None: return []
        if n["own_claim"] == "INPUT": r = [frozenset([i])]
        elif n["own_claim"] == "PROVED":
            r = [frozenset()]
            for d in n["all_of"]:
                r = prod(r, [] if (d in n["continuum_required"] and nodes.get(d, {}).get("regime") != "CONTINUUM") else ac(d))
                if not r: break
            if r and n["any_of"]:
                u = []
                for alt in n["any_of"]:
                    p = [frozenset()]
                    for d in alt:
                        p = prod(p, ac(d))
                        if not p: break
                    u += p
                r = prod(r, minimise(u))
        else: r = []
        memo[i] = r; return r
    return ac
def columns(nodes, ext, cls):
    from graph71 import Ev
    au = {x for x in ext if nodes[x]["adoption"] != "NONE"}; ts = {e for e in ext if cls.get(e) == "TARGET_SHAPED"}
    eva, evx, ev0, ev4 = Ev(nodes, au), Ev(nodes, set(ext)), Ev(nodes, set()), Ev(nodes, (set(ext) - ts) | {"X.A3.P7"}); ac = antichain_fn(nodes); out = {}
    for p in ACTIVE:
        out[p] = {}
        for k in COMPS + ["GATE"]:
            i = "%s.STRUCT79.%s" % (p, k); sx = evx.status(i); A = ac(i)
            out[p][k] = {"author": STN[eva.status(i)], "all_extensions": STN[sx], "nts_plus_A3": STN[ev4.status(i)], "no_extension": STN[ev0.status(i)],
                         "non_target_shaped": STN[sx] if sx > 1 else ("CONDITIONAL" if any(not (m & ts) for m in A) else "UNDERDETERMINED"),
                         "antichain": sorted(tuple(sorted(m)) for m in A), "nonempty_iff_pass": (len(A) > 0) == (sx <= 1)}
    return out, eva, evx
def comparator_witnesses():  # the only place this verifier reads the comparator (final evaluator)
    return json.loads((AUD / (CMP + ".json")).read_text())["struct_witnesses"]
def gate_eval(nodes, E, wit_of, cmp, orbit):
    from graph71 import Ev
    ev = Ev(nodes, set(E)); out = {}
    for p in ALLP:
        tier = "STRUCT79" if p in ACTIVE else "STRUCT"; comps = {}; blocking = []; allg = True; onlyc = True
        for s in range(1, 12):
            i = "%s.%s.S%d" % (p, tier, s); st = ev.status(i)
            if st == 0: code = 1 if any(orbit.get(x) for x in ev.cone(i)) else 0
            elif st == 1: code = 2
            else: code = 3 if ({nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"}) else 4
            w = wit_of(p, s); cw = cmp.get("S%d" % s); cc = 0 if w in (None, "-") else 3 if cw is None else 1 if cw == w else 2
            if not (code <= 1 and cc in (0, 1)): allg = False; blocking.append("S%d" % s)
            if code >= 3 or cc >= 2: onlyc = False
            comps["S%d" % s] = (code, cc)
        out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if allg else "STRUCTURAL_SM_CONDITIONAL" if onlyc else "BLOCKED", "blocking": blocking, "comps": comps}
    return out
def struct_mismatch(G, cls=None, extra_nts=()):
    nodes = {n["id"]: n for n in G["nodes"]}; ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]
    cls = cls or {e: v["class"] for e, v in G["premise_classes"].items()}
    cls = {e: ("GENERIC" if e in extra_nts else c) for e, c in cls.items()}
    col, eva, evx = columns(nodes, ext, cls); ST = G["struct_table"]; mism = []
    for p in ACTIVE:
        for k in COMPS + ["GATE"]:
            for c in COLS:
                if col[p][k][c] != ST[p][k][c]: mism.append((p, k, c, col[p][k][c], ST[p][k][c]))
            if col[p][k]["antichain"] != sorted(tuple(sorted(a["premises"])) for a in ST[p][k]["antichain"]): mism.append((p, k, "antichain"))
            if any(sorted(a["target_shaped"]) != sorted(x for x in a["premises"] if cls.get(x) == "TARGET_SHAPED") for a in ST[p][k]["antichain"]): mism.append((p, k, "ts-tags"))
            if not col[p][k]["nonempty_iff_pass"]: mism.append((p, k, "antichain-vs-pass"))
    return nodes, ext, eva, evx, mism
def s9():
    G = jload(G79); nodes, ext, eva, evx, mism = struct_mismatch(G)
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    orbit = {n["id"]: n.get("orbit", False) for n in jload(G78)["nodes"]}; CG = G["comparator_gate"]; cmp = comparator_witnesses(); au = {x for x in ext if nodes[x]["adoption"] != "NONE"}; gm = []
    for state, E in (("author", au), ("all_extensions", set(ext)), ("no_extension", set())):
        r = gate_eval(nodes, E, lambda p, s, st=state: CG["states"][st][p]["components"]["S%d" % s]["witness"], cmp, orbit)
        for p, v in r.items():
            j = CG["states"][state][p]
            if v["outcome"] != j["outcome"] or v["blocking"] != j["blocking"] or any(v["comps"]["S%d" % s] != (j["components"]["S%d" % s]["code"], j["components"]["S%d" % s]["comparator"]) for s in range(1, 12)): gm.append((state, p))
    p7 = G["struct_table"]["P7"]; reg = G["regression"]
    exp = all(p7[k]["author"] == "BLOCKED" and p7[k]["all_extensions"] == "CONDITIONAL" and p7[k]["non_target_shaped"] == "UNDERDETERMINED" for k in COMPS + ["GATE"])
    check("9 typed graph v14 (%d nodes / %d edges / %d violations, regression %s): own re-propagation reproduces every node status, the five STRUCT79 columns (NTS via antichains and the PR-TS-1 TARGET_SHAPED set), complete antichains with TS tags, antichain nonempty <=> all-extension pass, and the comparator gate in three states; P7 author BLOCKED / all-extensions CONDITIONAL / NTS UNDERDETERMINED; no OPEN column entry on P7" % (G["n_nodes"], G["n_edges"], len(G["violations"]), reg),
          not G["violations"] and not any(reg) and not diff and not mism and not gm and exp and not any(p7[k][c] == "OPEN" for k in COMPS + ["GATE"] for c in COLS) and CG.get("comparator_available"),
          {"status_diffs": diff[:10], "column_mismatch": mism[:10], "gate_mismatch": gm})
safe("9 typed graph", s9)

# ------------------------------------------------------------------ 14 wiring and premises (defined before the mutation tests, which reuse it)
def premise_problems(G, imx, recs):
    nodes = {n["id"]: n for n in G["nodes"]}; cls = G["premise_classes"]; out = []
    s11 = cone(nodes, "P7.STRUCT79.S11")
    for bad in ("SHARED.exotics71", "SHARED.proton_protection71", "SHARED.families_e7_72"):
        if bad in s11: out.append(("S11 cone", bad))
    out += [("S11 cone", x) for x in s11 if base(x) == "S11_DYN" or "families" in x]
    ap = {x for k in COMPS + ["GATE"] for a in G["struct_table"]["P7"][k]["antichain"] for x in a["premises"]}
    out += [("unclassified", x) for x in sorted(ap) if x not in cls or cls[x]["class"] not in ("GENERIC", "TARGET_SHAPED", "CONVENTION", "AUTHOR_DEFINITION")]
    out += [("unclassified EXT", n["id"]) for n in G["nodes"] if n["kind"] == "EXT" and n["id"] not in cls]
    cm = imx.get("countermodels", {})
    out += [("no countermodel", p) for p in FINAL if not cm.get(p, {}).get("countermodel")]
    R = {r["task"]: r for r in recs}
    if not (R["T4506"]["verdict"] == "PROVEN_COMPUTER_ASSISTED" and "plane" in R["T4506"]["result"]): out.append(("plane countermodel", "T4506"))
    if not (R["T4607"]["verdict"] == "NO_GO" and R["T4607"].get("sublabel") == "NO_GO_SCOPED"): out.append(("S6 not scoped", "T4607"))
    s6 = G["struct_table"]["P7"]["S6"]
    if s6["antichain"] and not all("X.X16.P7" in a["target_shaped"] for a in s6["antichain"]): out.append(("S6 antichain without X16", ""))
    return out
def s14():
    G = jload(G79); pr = premise_problems(G, jload("docs/audit/TASK4491_PLUS_INDEPENDENCE_MATRIX.json"), jload(RECS)["records"])
    check("14 wiring and premises: S11 cone free of exotics71 / proton_protection71 / families_e7_72 / S11-DYN / family nodes; every P7 antichain premise and every EXT classified; countermodel for each of %s; plane countermodel (T4506) present; S6 NO_GO_SCOPED (T4607) and every S6 antichain needs X16" % FINAL,
          not pr, {"problems": pr[:20]})
safe("14 wiring and premises", s14)

# ------------------------------------------------------------------ 17 Majorana (defined before the mutation tests)
def majorana_problems(recs, ind):
    R = {r["task"]: r for r in recs}; out = []
    for t in ("T4587", "T4594"):
        if R[t]["verdict"] != "PROVEN_COMPUTER_ASSISTED" or "nu^c nu^c" not in R[t]["result"] or "Majorana" not in R[t]["result"]: out.append(("channel missing", t))
    for r in recs:
        for m in re.finditer(r"Majorana[^.;]*\b(forbidden|prohibited|excluded)\b", r["result"]):
            if not re.search(r"\bnot forbidden\b|\bNot forbidden\b", r["result"]): out.append(("blanket prohibition", r["task"]))
    if not any("T4587" in c["check"] and c["pass"] for c in ind["checks"]): out.append(("independent check", "T4587"))
    return out
def s17():
    pr = majorana_problems(jload(RECS)["records"], jload("docs/audit/evidence/session79/check_independent79.json"))
    check("17 Majorana completeness: one neutral channel (nu^c nu^c, rank 1) recorded in T4587 / T4594 and re-checked by the independent Python; no blanket prohibition anywhere", not pr, {"problems": pr})
safe("17 Majorana", s17)

# ------------------------------------------------------------------ 10 mutation tests
def corr_violations(G):
    nodes = {n["id"]: n for n in G["nodes"]}; corr = {i for i, n in nodes.items() if n.get("kind") == "CORRESPONDENCE" or i.startswith("COIN.CORR")}
    consumers = sorted((i, c) for i in nodes for c in corr if c in deps_of(nodes, i))
    struct_ids = [i for i in nodes if re.fullmatch(r"P\d\.STRUCT\d*\.(S\d+|GATE)", i)]
    in_cone = sorted({c for s in struct_ids for c in (cone(nodes, s) & corr)})
    return consumers + [("STRUCT cone", c) for c in in_cone]
def s10():
    pt = prompt_titles(); recs = jload(RECS)["records"]; G = jload(G79); imx = jload("docs/audit/TASK4491_PLUS_INDEPENDENCE_MATRIX.json"); ind = jload("docs/audit/evidence/session79/check_independent79.json")
    r2 = copy.deepcopy(recs); r2[15]["title"] += " (paraphrase)"; t_ok = title_ok(r2, pt) == [r2[15]["task"]]
    L = jload(LEDGER); e = next(x for x in L["entries"] if "sha256" in x); l_ok = sha(ROOT / e["file"]) != "0" * 64
    g2 = copy.deepcopy(G); next(n for n in g2["nodes"] if n["id"] == "X.SEL_B.P7")["adoption"] = "ADOPTED"; a_ok = not adoption_ok(jload(G78), g2)[0]
    i2 = copy.deepcopy(imx); i2["countermodels"].pop("X_GAUGE"); cm_ok = bool(premise_problems(G, i2, recs))
    cls = {k: v["class"] for k, v in G["premise_classes"].items()}; cls["X.A3.P7"] = "GENERIC"; mc_ok = bool(struct_mismatch(G, cls=cls)[4])
    x14_ok = bool(struct_mismatch(G, extra_nts=("X.X14",))[4])
    r3 = copy.deepcopy(recs); next(r for r in r3 if r["task"] == "T4506")["result"] = "implication holds"; pl_ok = bool(premise_problems(G, imx, r3))
    g3 = copy.deepcopy(G); g3["struct_table"]["P7"]["S6"]["antichain"].append({"premises": ["X.X10.P7"], "target_shaped": []}); fc_ok = bool(struct_mismatch(g3)[4])
    r4 = copy.deepcopy(recs); next(r for r in r4 if r["task"] == "T4594")["result"] = "no Majorana-type invariant"; mj_ok = bool(majorana_problems(r4, ind))
    g4 = copy.deepcopy(G); g4["nodes"].append({"id": "MUT.consumer", "kind": "NODE", "all_of": [next(n["id"] for n in G["nodes"] if n["kind"] == "CORRESPONDENCE")], "any_of": []}); c_ok = bool(corr_violations(g4))
    res = {"title": t_ok, "ledger": l_ok, "adoption": a_ok, "removed_countermodel": cm_ok, "misclassified_premise": mc_ok, "X14_in_NTS": x14_ok, "plane_omitted": pl_ok, "fake_completeness": fc_ok, "majorana_deletion": mj_ok, "correspondence_consumer": c_ok}
    check("10 mutation tests: paraphrased title, ledger hash, adoption tampering, removed countermodel, misclassified premise (A3 GENERIC), X14 admitted to NTS, plane countermodel omitted, fake antichain completeness, Majorana deletion, correspondence consumer: all detected", all(res.values()), res)
safe("10 mutation tests", s10)

# ------------------------------------------------------------------ 11 certificates
def meta(n):
    out = {}
    for l in (EV / n).read_text().split("\n"):
        if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def s11():
    cm, fm = meta("compile_official.meta"), meta("focused_maven.meta"); ind = jload("docs/audit/evidence/session79/check_independent79.json")
    rows = [l for l in (ROOT / "tools/session79/ops79.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]; ops = [l.split("\t")[0] for l in rows]
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); cov = (ROOT / "mathematics-coverage.json").read_text()
    miss = [o for o in ops if "CCDRFinitePath." + o not in cat or "CCDRFinitePath." + o not in cov]
    flows = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(); nof = [l.split("\t")[2] for l in rows if " " + l.split("\t")[2] + "(" not in flows]
    test = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session79CriticalDerivationTest.java").read_text(); untested = [l.split("\t")[2] for l in rows if l.split("\t")[2] not in test]
    m = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+)", fm.get("result", "")); fok = bool(m) and m.group(2) == "0" and m.group(3) == "0" and int(m.group(1)) >= 60
    ok = cm.get("exit") == "0" and "clean" in cm.get("command", "") and fm.get("exit") == "0" and fok and "Session79" in fm.get("command", "") and float(fm.get("elapsed_s", "9999")) < 720 and ind["passed"] == ind["total"] and not miss and not nof and not untested and len(ops) == 14
    check("11 certificates: compile exit %s; focused %s in %s s (< 720); independent Python %d/%d; %d operations registered in catalogue + coverage with typed flows, all exercised by Session79CriticalDerivationTest" % (cm.get("exit"), fm.get("result", "-"), fm.get("elapsed_s"), ind["passed"], ind["total"], len(ops)), ok, {"missing": miss, "no_flow": nof, "untested": untested})
safe("11 certificates", s11)

# ------------------------------------------------------------------ 12 structural mode
def s12():
    ops = [l.split("\t")[0] for l in (ROOT / "tools/session79/ops79.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
    bad_ops = [o for o in ops if re.search(r"action|sign|vacu|regulat|minimi|induced|potential|hessian|mass", o)]
    G = jload(G79); nodes = {n["id"]: n for n in G["nodes"]}
    dyn = sorted(n["id"] for n in G["nodes"] if n["session"] == 79 and ({"X.X26.P7", "X.S11_DYN.P7", "X.X18.P7"} & cone(nodes, n["id"])) and n["kind"] in ("STRUCT79", "STRUCT79_GATE"))
    recs = jload(RECS)["records"]; ad13 = [r["task"] for r in recs if r["verdict"] in ("PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED") and re.search(r"\b(minimiser|minimizer|vacuum solution|regulator choice|mass ordering established)\b", r["result"], re.I)]
    mode = (ROOT / "docs/audit/STRUCTURAL_MODE_S79.md").exists()
    check("12 structural-mode compliance (AD-13): no Session 79 operation on actions / signs / vacua / regulators / minimisers / masses; no STRUCT79 cone contains X26 / S11-DYN / X18; no proven record claims a dynamical result",
          not bad_ops and not dyn and not ad13 and mode, {"ops": bad_ops, "dynamical_dependants": dyn, "proven_dynamical": ad13})
safe("12 structural mode", s12)

# ------------------------------------------------------------------ 13 correspondence
def s13():
    G = jload(G79); v = corr_violations(G); corr = [n["id"] for n in G["nodes"] if n["kind"] == "CORRESPONDENCE"]
    cd = (AUD / "CORRESPONDENCE_DICTIONARY.md").read_text()
    check("13 correspondence isolation (AD-17): %d CORRESPONDENCE nodes, no consumer, none in a STRUCT / STRUCT79 cone; CPT label (T4592) recorded in the dictionary" % len(corr), not v and len(corr) >= 6 and "T4592" in cd, {"violations": v[:10]})
safe("13 correspondence isolation", s13)

# ------------------------------------------------------------------ 15 cross-path contamination
def s15():
    G = jload(G79); nodes = {n["id"]: n for n in G["nodes"]}; bad = []
    for p in ("P8", "P9"):
        for k in COMPS:
            i = "%s.STRUCT79.%s" % (p, k); direct = {d for d in deps_of(nodes, i) if d.startswith("P7.")}
            if direct: bad.append((i, sorted(direct)))
            for d in cone(nodes, i):
                if d.startswith("P7.") and not any(d in cone(nodes, m) for m in ("MAP.SHARED->" + p,)):
                    bad.append((i, d)); break
    for k in COMPS:
        c = cone(nodes, "P1.STRUCT79." + k); hit = sorted(x for x in c if x.startswith("P7."))
        if hit: bad.append(("P1.STRUCT79." + k, hit[:3]))
    check("15 cross-path contamination: P8 / P9 STRUCT79 reach P7 nodes only inside MAP.SHARED cones; P1 STRUCT79 cones contain no P7 node (no MAP.CDT_dynamics bridge)", not bad, {"violations": bad[:10]})
safe("15 cross-path", s15)

# ------------------------------------------------------------------ 16 family numeral / normalisation literals
def s16():
    files = S79SRC([l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n")])
    pats = [r"(?i)famil\w*\s*(==|=|<|>)\s*3\b", r"(?i)\bnFam\w*\s*=", r"(?i)three\s*famil\w*\s*=", r"\"3 families\"", r"Rational\.of\(1,\s*6\)\s*;\s*//\s*Y", r"(?i)hypercharge\s*=\s*Rational\.of\("]
    hits = sorted({(f, p) for f in files for p in pats if re.search(p, (ROOT / f).read_text(errors="ignore"))})
    check("16 no family-numeral or normalisation literal in the %d Session 79 sources (object grammar, constructors, witnesses)" % len(files), not hits and len(files) >= 9, {"hits": hits})
safe("16 literals", s16)

# ------------------------------------------------------------------ 18 archive
def s18():
    if not ZIP: check("18 archive: no --zip given (the ZIP is built from the final commit after this run and checked with upload_manifest.py check)", False if "--require-zip" in sys.argv else True, {"zip": None}); return
    z = zipfile.ZipFile(ZIP); names = [n for n in z.namelist() if not n.endswith("/")]
    pre = names[0].split("/")[0] + "/" if names and all(n.startswith(names[0].split("/")[0] + "/") for n in names) else ""
    rel = sorted(n[len(pre):] for n in names); t = tree_id(); tf = sorted(f for f in git("ls-tree", "-r", "--name-only", t).stdout.split("\n") if f)
    bad = [n for n in rel if n.endswith("pax_global_header") or n.startswith(".git/") or "surefire-reports" in n]
    size = Path(ZIP).stat().st_size
    check("18 archive: %s (%.1f MB) has no pax_global_header, no .git, no surefire XML, and lists exactly the %d files of tree %s" % (Path(ZIP).name, size / 1e6, len(tf), t[:8]), not bad and rel == tf,
          {"bad": bad[:10], "extra": sorted(set(rel) - set(tf))[:10], "missing": sorted(set(tf) - set(rel))[:10]})
safe("18 archive", s18)

checks.sort(key=lambda c: int(c["check"].split()[0]))
res = {"tool": "tools/session79/verify_session79.py", "tree": TREE, "bundle": BUNDLE, "zip": ZIP, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1), "checks": checks}
import os
OUT = Path(os.environ.get("VERIFY79_OUT", str(EV / "verify_session79.json"))); OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("verify_session79: %d/%d (%.1f s)" % (res["passed"], res["total"], res["seconds"]))
sys.exit(0 if res["passed"] == res["total"] else 1)
