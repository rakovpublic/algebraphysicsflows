#!/usr/bin/env python3
"""Session 80 verifier (T4811, T4814, T4819, T4822). Run once on the result commit:
    python3 tools/session80/verify_session80.py [--bundle session80.bundle] [--zip session80-source.zip] [--tree STAGED|HEAD]
Checks (each a structured PASS/FAIL; an exception or missing input is a FAIL with the exact reason, never a crash or a pass):
 0 hygiene (pax_global_header absent from tree / worktree / bundle / manifest, .gitattributes, 100755 modes of the Session 80 tools) + upload manifest == tree
 1 ancestry (f34352b9 <- 3d2e84f1 S80-PREREG (2nd parent bb9e8c57) <- HEAD; Session 79 commits 83fc4a0b / 071dfb48 / bb9e8c57; bundle ref session79)
 2 pre-registration hashes + immutability of ledger / PR files / AD file / prompt / tree reconciliation since the prereg commit; no code in it
 3 report-named files present (nine PATH_STATUS Session 80 blocks, status docs current, next T4831)
 4 title fidelity (record title == bold lead of the prompt task, 170 once, T4661..T4830)
 5 verdict enum, NO_GO sub-labels, CONDITIONAL_ON, statistics / Lorentz / path tags, result labels; no unsupported 'derived SM' claim
 6 evidence references resolve (files, registered *-80 operations)
 7 comparator isolation + forbidden SM literals in the Session 80 sources
 8 adoption-state immutability (no change vs graph v14; the 12 new EXT nodes NONE)
 9 typed graph v15: own re-propagation == Java statuses, STRUCT80 columns (NTS via antichains and the class table), antichains, comparator gate; STRUCT80 == STRUCT79
10 mutation tests (title, ledger, adoption, SP misclassified GENERIC, MULT_F_3 in NTS, plane omitted, fake completeness, Majorana deletion, correspondence consumer, PR-TS-1 G-tests removed)
11 certificates: compile / focused metas, independent Python, 11 operations in catalogue + coverage with typed flows exercised by the test
12 structural-mode compliance (no dynamics operation / claim) and N-gates unchanged from v14 (0/54 derived)
13 correspondence isolation
14 premises: class table == graph classes; every EXT classified; PR-TS-1 G1-G6 text present (blob fd145ecf); Session 79 class JSON blob 5b83f4ba unchanged; Session 80 GENERIC premises non-selective
15 cross-path contamination (P8 / P9 / P1 STRUCT80 cones)
16 no family numeral / normalisation literal in the Session 80 sources
17 Majorana completeness: one channel (singlet), rank 1 / radical 15, no blanket prohibition
18 schema validation: STRUCTURAL_STRATIFICATION_S80.json and the typed-graph JSON against their schemas
19 no time-crystal / oscillating-crystallisation text in Session 80 sources, records or graph
20 archive: the git-archive ZIP (if --zip) has no pax_global_header, no .git, no surefire XML and lists exactly the tree files (no size ceiling: regression test that a
   43 MB archive of a complete tree is accepted, which is the Session 79 check-18 defect)
Writes docs/audit/evidence/session80/verify_session80.json.
"""
import copy, hashlib, json, os, re, subprocess, sys, tempfile, time, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session80"
sys.path.insert(0, str(ROOT / "tools/session71")); sys.path.insert(0, str(ROOT / "tools/session80"))
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
ZIP = sys.argv[sys.argv.index("--zip") + 1] if "--zip" in sys.argv else None
BASE, PREREG, S79TIP = "f34352b9", "3d2e84f1", "bb9e8c57"
REACH = ["83fc4a0b", "071dfb48", "bb9e8c57"]
BUNDLE_REFS = {"refs/heads/session79": "bb9e8c57"}
LEDGER = "docs/audit/TASK4661_PLUS_PREREGISTRATION_LEDGER.json"; PRINC = "docs/audit/evidence/session80/preregistration/"
PROMPT = "docs/prompts/SESSION80_PROMPT_T4661-T4830.md"; CMP = "TASK3131_PLUS_SM_COMPARATOR"
FROZEN = [LEDGER, PRINC, PROMPT, "docs/audit/AUTHOR_DECISIONS_S80.json", "docs/audit/PR-SELP-1.md", "docs/audit/PR-NATSRC-1.md", "docs/audit/evidence/session80/TREE_RECONCILIATION_S79.md"]
S79BLOBS = {"docs/audit/evidence/session79/preregistration/PR-TS-1.md": "fd145ecf", "docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json": "5b83f4ba"}
RECS = "TASK4661_PLUS_TASK_RECORDS.json"; G80 = "docs/audit/TASK4661_PLUS_TYPED_GRAPH.json"; G79 = "docs/audit/TASK4491_PLUS_TYPED_GRAPH.json"; G78 = "docs/audit/TASK4321_PLUS_TYPED_GRAPH.json"
PCL = "docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json"; IND = "docs/audit/evidence/session80/check_independent80.json"
ACTIVE = ["P1", "P7", "P8", "P9"]; ALLP = ["P%d" % k for k in range(1, 10)]; COMPS = ["S%d" % s for s in range(1, 12)]
COLS = ["author", "all_extensions", "non_target_shaped", "nts_plus_A3", "no_extension"]
STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
NEW_EXT = sorted(["X.SP_%d.P7" % k for k in range(1, 10)] + ["X.X_TENSOR_SECT.P7", "X.F_ALIGN.P7", "X.MULT_F_3.P7"])
TOOLS80 = ["tools/hooks/pre-commit"] + ["tools/session80/%s.py" % n for n in ("verify_session80", "check_independent80", "upload_manifest", "write_session80", "records80", "register_ops80", "preregister")]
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
def deps_of(nodes, i): n = nodes.get(i, {}); return set(n.get("all_of", [])) | {d for a in n.get("any_of", []) for d in a}
def cone(nodes, i):
    seen = set(); todo = [i]
    while todo:
        x = todo.pop()
        for d in deps_of(nodes, x):
            if d not in seen: seen.add(d); todo.append(d)
    return seen
def s80_sources(files): return [f for f in files if re.search(r"Session80\w*\.java$", f) and "/test/" not in f]
def tracked(): return [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if l]

# ------------------------------------------------------------------ 0 hygiene
def s0():
    t = tree_id(); files = git("ls-tree", "-r", "--name-only", t).stdout.split("\n"); modes = {l.split("\t")[1]: l.split()[0] for l in git("ls-tree", "-r", t).stdout.split("\n") if "\t" in l}
    pax = [f for f in files if f.endswith("pax_global_header")] + (["worktree"] if (ROOT / "pax_global_header").exists() else [])
    if BUNDLE: pax += ["bundle:" + h for h in git("bundle", "list-heads", BUNDLE).stdout.split() if "pax" in h]
    ex = [f for f in TOOLS80 if modes.get(f) != "100755"]
    import upload_manifest as um
    man = json.loads((ROOT / um.MAN).read_text()); cur = um.blob_hashes(um.tree_entries(t))
    mdiff = sorted(set(cur) ^ set(man["files"])) + sorted(p for p in cur if p in man["files"] and cur[p]["sha256"] != man["files"][p]["sha256"])
    pax += [p for p in man["files"] if p.endswith("pax_global_header")]
    ga = (ROOT / ".gitattributes").read_text() if (ROOT / ".gitattributes").exists() else ""
    check("0 hygiene: pax_global_header absent (tree %s, worktree%s, manifest), .gitattributes tracked, Session 80 tools 100755; upload manifest (%d files) == tree" % (t[:8], ", bundle" if BUNDLE else "", len(man["files"])),
          not pax and ".gitattributes" in files and ga.strip() and not ex and not mdiff, {"pax": pax, "not_executable": ex, "manifest_diff": mdiff[:20]})
safe("0 hygiene", s0)

# ------------------------------------------------------------------ 1 ancestry
def s1():
    anc = lambda a, b: git("merge-base", "--is-ancestor", a, b).returncode == 0
    head = "HEAD"; parents = git("rev-list", "--parents", "-n", "1", PREREG).stdout.split(); hd = git("rev-parse", head).stdout.strip()
    ok = anc(BASE, PREREG) and anc(PREREG, head) and git("rev-parse", PREREG).stdout.strip() != hd and len(parents) == 3 and parents[1].startswith(BASE) and parents[2].startswith(S79TIP)
    reach = {c: git("cat-file", "-e", c + "^{commit}").returncode == 0 for c in REACH}; reach["bb9e8c57 ancestor of HEAD"] = anc(S79TIP, head)
    bund = None
    if BUNDLE:
        v = git("bundle", "verify", BUNDLE); lh = git("bundle", "list-heads", BUNDLE).stdout.split("\n"); refs = {l.split()[1]: l.split()[0] for l in lh if len(l.split()) == 2}
        bad = [r for r, c in BUNDLE_REFS.items() if not refs.get(r, "").startswith(c)]
        bund = {"verify_rc": v.returncode, "heads": lh[:8], "missing_or_wrong_refs": bad, "carries_HEAD": any(l.startswith(hd) for l in lh)}
        ok = ok and v.returncode == 0 and bund["carries_HEAD"] and not bad
    msg = git("log", "-1", "--format=%s", PREREG).stdout
    check("1 ancestry: %s <- %s (S80-PREREG, parents f34352b9 + bb9e8c57, strict ancestor of HEAD); Session 79 commits reachable%s" % (BASE, PREREG, "; bundle verifies, carries HEAD and ref session79" if BUNDLE else ""),
          ok and all(reach.values()) and msg.startswith("S80-PREREG"), {"parents": parents, "reachable": reach, "bundle": bund})
safe("1 ancestry", s1)

# ------------------------------------------------------------------ 2 pre-registration
def s2():
    L = jload(LEDGER); ents = L.get("entries") or []
    bad = [e for e in ents if "file" in e and "sha256" in e and sha(ROOT / e["file"]) != e["sha256"]]
    changed = [l for l in git("diff", "--name-only", PREREG, "--", *FROZEN).stdout.split("\n") if l]
    changed += [l[3:] for l in git("status", "--porcelain", "--", *FROZEN).stdout.split("\n") if l.strip()]
    inprereg = git("ls-tree", "-r", "--name-only", PREREG).stdout.split()
    need = [PRINC + n for n in ("PR-DSTRAT-1.md", "PR-FAM-80.md", "PR-PROJ-80.md", "PR-GATE-15.md")] + ["docs/audit/PR-SELP-1.md", "docs/audit/PR-NATSRC-1.md", LEDGER, PROMPT, "docs/audit/AUTHOR_DECISIONS_S80.json"]
    miss = [n for n in need if n not in inprereg]
    code = [l for l in git("diff", "--name-only", BASE, PREREG).stdout.split() if l.endswith(".java")]
    check("2 pre-registration: %d ledger hashes match; ledger, PR files, AD file, prompt and tree reconciliation unchanged since %s; PR-SELP-1, PR-NATSRC-1, PR-DSTRAT-1, PR-FAM-80, PR-PROJ-80, PR-GATE-15 in the prereg commit; no code in it" % (len(ents), PREREG),
          ents and not bad and not changed and not miss and not code, {"bad": [e.get("file") for e in bad], "changed": changed, "missing": miss, "code_in_prereg": code})
safe("2 pre-registration", s2)

# ------------------------------------------------------------------ 3 report files
import upload_manifest as _um
REQ = _um.REQUIRED + ["docs/audit/UPLOAD_CHECKLIST.md", "docs/audit/UPLOAD_MANIFEST.json", "CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md", "SM_DERIVATION_STATUS.json"]
DIRS = ["CDT_DAO", "CST_DAO", "CFS_DAO", "CDT_TWOTIER", "CST_TWOTIER", "CFS_TWOTIER", "CDT_EJP", "CST_EJP", "CFS_EJP"]
def s3():
    miss = [f for f in REQ if not (ROOT / f).is_file() and not f.endswith("check_independent80.json")]
    ps = [d for d in DIRS if "BEGIN SESSION80 STRUCT STATUS" not in (ROOT / "docs/derivations" / d / "PATH_STATUS.md").read_text()]
    cur = [f for f in ("CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md") if "Session 80 CURRENT" not in (ROOT / f).read_text()]
    nxt = jload("SM_DERIVATION_STATUS.json").get("next_task_id")
    check("3 report-named files: %d required present, nine PATH_STATUS Session 80 blocks, status docs current, next T4831" % len(REQ), not miss and not ps and not cur and nxt == "T4831", {"missing": miss, "path_status": ps, "not_current": cur, "next": nxt})
safe("3 report files", s3)

# ------------------------------------------------------------------ 4 titles
def prompt_titles():
    t = (ROOT / PROMPT).read_text(encoding="utf-8")
    return {"T" + m.group(1): m.group(2).strip() for m in re.finditer(r"^\*\*T(\d{4}) — (.*?)\*\*", t, re.M)}
def title_ok(recs, pt): return [r["task"] for r in recs if pt.get(r["task"]) != r["title"]]
def s4():
    pt = prompt_titles(); recs = jload(RECS)["records"]; ids = [r["task"] for r in recs]; bad = title_ok(recs, pt)
    check("4 title fidelity: %d prompt tasks, %d records, ids T4661-T4830 exactly once, %d title mismatches" % (len(pt), len(recs), len(bad)),
          len(pt) == 170 and ids == ["T%d" % n for n in range(4661, 4831)] and not bad, {"mismatch": bad[:10]})
safe("4 title fidelity", s4)

# ------------------------------------------------------------------ 5 tags
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"]
LABELS = ["[proved on the declared class]", "[computer-assisted on a finite declared class]", "[conditional]", "[numerical]", "[counterexample/falsified]", "[scoped no-go]", "[exactly blocked]"]
def tag_errors(recs):
    err = []
    for r in recs:
        if r["verdict"] not in ENUM: err.append((r["task"], "enum"))
        if r["verdict"] == "NO_GO" and r.get("sublabel") not in ("UNDERDETERMINED", "NO_GO_SCOPED"): err.append((r["task"], "sublabel"))
        if r["verdict"] == "CONDITIONAL" and not str(r.get("conditional_on", "")).startswith("CONDITIONAL_ON["): err.append((r["task"], "conditional_on"))
        if r["path"] not in ("P1", "P7", "P8", "P9", "CROSS_PATH"): err.append((r["task"], "path"))
        if r["statistics"] not in ("FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"): err.append((r["task"], "stats"))
        if r.get("lorentz") not in ("SPINOR_(1/2,0)", "SCALAR_(0,0)", "LINK_GROUP_VALUED", "NONE"): err.append((r["task"], "lorentz"))
        if not any(l in r["result"] for l in LABELS): err.append((r["task"], "result label"))
        if r["verdict"] == "FALSIFIED" and "[counterexample/falsified]" not in r["result"]: err.append((r["task"], "falsified label"))
        if r["verdict"] == "NO_GO" and "[scoped no-go]" not in r["result"]: err.append((r["task"], "no-go label"))
        if re.search(r"\bSM (is )?DERIVED\b|\bD-AX (is )?(reached|derived)\b", r["result"]) and "NOT" not in r["result"]: err.append((r["task"], "derivation claim"))
        if "UNKNOWN" in json.dumps(r) or "@" in r["result"]: err.append((r["task"], "placeholder"))
    return err
def s5():
    recs = jload(RECS)["records"]; err = tag_errors(recs)
    c = {p: sum(1 for r in recs if r["path"] == p) for p in ("P1", "P7", "P8", "P9", "CROSS_PATH")}
    check("5 verdict enum / NO_GO sub-labels / CONDITIONAL_ON / statistics / Lorentz / path tags %s; every result carries a prompt label; no SM-derived claim; placeholders filled" % c, not err, {"errors": err[:20]})
safe("5 tags", s5)

# ------------------------------------------------------------------ 6 evidence
def s6():
    recs = jload(RECS)["records"]; cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); miss = []
    for r in recs:
        for o in re.findall(r"CCDRFinitePath\.([a-z0-9-]+-80)", r["evidence"]):
            if "CCDRFinitePath." + o not in cat: miss.append((r["task"], o))
        for f in re.findall(r"[\w./-]+\.(?:json|md|py|java|meta|txt|tsv)", r["evidence"]):
            if Path(f).name == "verify_session80.json": continue  # written by this run
            f = f.rstrip("."); cands = [ROOT / f, AUD / f, EV / f, ROOT / "tools/session80" / Path(f).name, AUD / Path(f).name, EV / Path(f).name, ROOT / "groupimp/src/test/java/mathematics/jordan" / Path(f).name]
            if not any(c.exists() for c in cands): miss.append((r["task"], f))
    check("6 evidence references: every file and registered *-80 operation cited by a record resolves", not miss, {"missing": miss[:20]})
safe("6 evidence", s6)

# ------------------------------------------------------------------ 7 comparator isolation
def s7():
    files = [l for l in tracked() if re.search(r"\.(java|py|sh)$", l)]
    exempt = tuple("tools/session%d/verify_session%d.py" % (k, k) for k in range(71, 81))
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore") and not (re.match(r"tools/session[78]\d/write_session[78]\d\.py$", f) and grep_only(f)))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c", "-1/3, 2/3"]
    s80 = s80_sources(files); hard = sorted({(f, x) for f in s80 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("7 comparator isolation: only Session71StructGate.java names the comparator; no forbidden SM literal in the %d Session 80 main sources" % len(s80),
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard and len(s80) >= 8, {"readers": readers, "hardcoded": hard})
safe("7 comparator isolation", s7)

# ------------------------------------------------------------------ 8 adoption
def adoption_diff(ga, gb):
    a = {n["id"]: n["adoption"] for n in ga["nodes"] if n["kind"] == "EXT"}; b = {n["id"]: n["adoption"] for n in gb["nodes"] if n["kind"] == "EXT"}
    return {i: (a.get(i), b[i]) for i in b if i in a and a[i] != b[i]}, sorted(set(b) - set(a)), sorted(set(a) - set(b))
def adoption_ok(g79, g80):
    ch, new, gone = adoption_diff(g79, g80); n80 = {n["id"]: n for n in g80["nodes"]}
    return (not ch and not gone and new == NEW_EXT and all(n80[i]["adoption"] == "NONE" for i in new)), ch, new, gone
def s8():
    ok, ch, new, gone = adoption_ok(jload(G79), jload(G80))
    check("8 adoption immutability: changed %s, %d new EXT nodes all NONE, none removed" % (ch or "none", len(new)), ok, {"changed": ch, "new": new, "removed": gone})
safe("8 adoption", s8)

# ------------------------------------------------------------------ 9 typed graph v15 (own engine)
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
                r = prod(r, [] if (d in n.get("continuum_required", []) and nodes.get(d, {}).get("regime") != "CONTINUUM") else ac(d))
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
def columns(nodes, ext, cls, tier="STRUCT80"):
    from graph71 import Ev
    au = {x for x in ext if nodes[x]["adoption"] != "NONE"}; ts = {e for e in ext if cls.get(e) == "TARGET_SHAPED"}
    eva, evx, ev0, ev4 = Ev(nodes, au), Ev(nodes, set(ext)), Ev(nodes, set()), Ev(nodes, (set(ext) - ts) | {"X.A3.P7"}); ac = antichain_fn(nodes); out = {}
    for p in ACTIVE:
        out[p] = {}
        for k in COMPS + ["GATE"]:
            i = "%s.%s.%s" % (p, tier, k); sx = evx.status(i); A = ac(i)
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
    G = jload(G80); nodes, ext, eva, evx, mism = struct_mismatch(G)
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    orbit = {n["id"]: n.get("orbit", False) for n in jload(G78)["nodes"]}; CG = G["comparator_gate"]; cmp = comparator_witnesses(); au = {x for x in ext if nodes[x]["adoption"] != "NONE"}; gm = []
    for state, E in (("author", au), ("all_extensions", set(ext)), ("no_extension", set())):
        r = gate_eval(nodes, E, lambda p, s, st=state: CG["states"][st][p]["components"]["S%d" % s]["witness"], cmp, orbit)
        for p, v in r.items():
            j = CG["states"][state][p]
            if v["outcome"] != j["outcome"] or v["blocking"] != j["blocking"] or any(v["comps"]["S%d" % s] != (j["components"]["S%d" % s]["code"], j["components"]["S%d" % s]["comparator"]) for s in range(1, 12)): gm.append((state, p))
    s79col, _, _ = columns(nodes, ext, {e: v["class"] for e, v in G["premise_classes"].items()}, tier="STRUCT79")
    same79 = [(p, k, c) for p in ACTIVE for k in COMPS + ["GATE"] for c in ("author", "all_extensions", "non_target_shaped", "no_extension") if s79col[p][k][c] != G["struct_table"][p][k][c]]
    p7 = G["struct_table"]["P7"]; reg = G["regression"]
    exp = all(p7[k]["author"] == "BLOCKED" and p7[k]["all_extensions"] == "CONDITIONAL" and p7[k]["non_target_shaped"] == "UNDERDETERMINED" for k in COMPS + ["GATE"])
    ds = (nodes["P7.DSTRAT80"]["status_all_extensions"], nodes["P7.DSTRAT80_FULL"]["status_all_extensions"])
    check("9 typed graph v15 (%d nodes / %d edges / %d violations, regression %s = [changed pre-80, STRUCT80 != STRUCT79, antichain failures, non-minimal, unclassified, permuted diffs, permuted edges equal]): own re-propagation reproduces every node status, the STRUCT80 columns (NTS via antichains and the class table), antichains with TS tags, the comparator gate in three states; STRUCT80 == STRUCT79 (author / all-ext / NTS / none); P7 author BLOCKED / all-ext CONDITIONAL / NTS UNDERDETERMINED; D-STRAT scoped %s, full %s (blocked by the OPEN special remainder)" % (G["n_nodes"], G["n_edges"], len(G["violations"]), reg, ds[0], ds[1]),
          not G["violations"] and not any(reg[:6]) and reg[6:] == [1] and not diff and not mism and not gm and not same79 and exp and ds == ("DERIVED", "BLOCKED") and nodes["SHARED.nonpure_special80"]["status_all_extensions"] == "OPEN" and CG.get("comparator_available"),
          {"status_diffs": diff[:10], "column_mismatch": mism[:10], "gate_mismatch": gm, "struct80_vs_79": same79[:10]})
safe("9 typed graph", s9)

# ------------------------------------------------------------------ 14 premises (defined before the mutation tests, which reuse it)
def premise_problems(G, PC, recs, gtext):
    out = []; cls = G["premise_classes"]; ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]
    out += [("unclassified EXT", e) for e in ext if e not in cls or e not in PC["premises"]]
    out += [("class differs", e) for e in ext if e in PC["premises"] and PC["premises"][e]["class"] != cls.get(e, {}).get("class")]
    for e, r in PC["premises"].items():
        t = r.get("type", "PREMISE"); exp = t if t in ("CONVENTION", "AUTHOR_DEFINITION") else ("GENERIC" if r["features_G1_G6"] == "111111" else "TARGET_SHAPED")
        if exp != r["class"]: out.append(("rule", e))
    sel = PC.get("selectivity", {})
    out += [("selective GENERIC", e) for e, r in PC["premises"].items() if r.get("session80_entry") and r["class"] == "GENERIC" and sel.get(e, {}).get("selects_line") is not False]
    out += [("TS expected", e) for e in ("X.SP_1.P7", "X.SP_2.P7", "X.SP_7.P7", "X.SP_8.P7", "X.F_ALIGN.P7", "X.MULT_F_3.P7", "X.A3.P7") if PC["premises"].get(e, {}).get("class") != "TARGET_SHAPED"]
    for g in ("G1", "G2", "G3", "G4", "G5", "G6"):
        if g + ":" not in gtext: out.append(("PR-TS-1 text", g))
    R = {r["task"]: r for r in recs}
    if not (R["T4693"]["verdict"] == "PROVEN_COMPUTER_ASSISTED" and "plane" in R["T4693"]["result"]): out.append(("plane countermodel", "T4693"))
    if not (R["T4754"]["verdict"] == "NO_GO" and R["T4754"].get("sublabel") == "UNDERDETERMINED"): out.append(("S6 status", "T4754"))
    if R["T4702"]["verdict"] != "FALSIFIED": out.append(("Sigma_SM uniqueness", "T4702"))
    s6 = G["struct_table"]["P7"]["S6"]
    if s6["antichain"] and not all({"X.X16.P7", "X.MULT_F_3.P7"} & set(a["target_shaped"]) for a in s6["antichain"]): out.append(("S6 antichain without X16 / MULT_F_3", ""))
    return out
def s14():
    G = jload(G80); gtext = (ROOT / "docs/audit/evidence/session79/preregistration/PR-TS-1.md").read_text()
    blobs = {p: git("hash-object", str(ROOT / p)).stdout.strip() for p in S79BLOBS}; bb = [p for p, h in S79BLOBS.items() if not blobs[p].startswith(h)]
    pr = premise_problems(G, jload(PCL), jload(RECS)["records"], gtext)
    check("14 premises: class table == graph classes for every EXT, written PR-TS-1 rule reproduces every class, Session 80 GENERIC premises non-selective, SP-1/2/7/8, F_ALIGN, MULT_F_3, A3 TARGET_SHAPED; PR-TS-1 contains G1-G6; S79 blobs fd145ecf / 5b83f4ba unchanged; plane countermodel, Sigma_SM uniqueness falsified, S6 UNDERDETERMINED",
          not pr and not bb, {"problems": pr[:20], "changed_blobs": bb})
safe("14 premises", s14)

# ------------------------------------------------------------------ 17 Majorana (defined before the mutation tests)
def majorana_problems(recs, ind):
    R = {r["task"]: r for r in recs}; out = []
    if R["T4735"]["verdict"] != "PROVEN_COMPUTER_ASSISTED" or "singlet" not in R["T4735"]["result"]: out.append(("channel missing", "T4735"))
    if "Majorana" not in R["T4736"]["result"] or "Sym^2" not in R["T4736"]["result"]: out.append(("sterile channel", "T4736"))
    if "radical of dim 15" not in R["T4738"]["result"]: out.append(("rank / radical", "T4738"))
    for r in recs:
        if re.search(r"Majorana[^.;]*\b(forbidden|prohibited|excluded)\b", r["result"]) and not re.search(r"\bnot forbidden\b|no prohibition", r["result"]): out.append(("blanket prohibition", r["task"]))
    if not any(c["check"].startswith("C8") and c["pass"] for c in ind["checks"]): out.append(("independent check", "C8"))
    return out
def s17():
    pr = majorana_problems(jload(RECS)["records"], jload(IND))
    check("17 Majorana completeness: one invariant channel (charge-0 singlet, Sym^2 F), rank 1 / radical 15 per copy, re-checked by the independent C8; no blanket prohibition", not pr, {"problems": pr})
safe("17 Majorana", s17)

# ------------------------------------------------------------------ 10 mutation tests
def corr_violations(G):
    nodes = {n["id"]: n for n in G["nodes"]}; corr = {i for i, n in nodes.items() if n.get("kind") == "CORRESPONDENCE" or i.startswith("COIN.CORR")}
    consumers = sorted((i, c) for i in nodes for c in corr if c in deps_of(nodes, i))
    struct_ids = [i for i in nodes if re.fullmatch(r"P\d\.STRUCT\d*\.(S\d+|GATE)", i)]
    in_cone = sorted({c for s in struct_ids for c in (cone(nodes, s) & corr)})
    return consumers + [("STRUCT cone", c) for c in in_cone]
def s10():
    pt = prompt_titles(); recs = jload(RECS)["records"]; G = jload(G80); PC = jload(PCL); ind = jload(IND); gtext = (ROOT / "docs/audit/evidence/session79/preregistration/PR-TS-1.md").read_text()
    r2 = copy.deepcopy(recs); r2[15]["title"] += " (paraphrase)"; t_ok = title_ok(r2, pt) == [r2[15]["task"]]
    L = jload(LEDGER); e = next(x for x in L["entries"] if "sha256" in x); l_ok = sha(ROOT / e["file"]) == e["sha256"] and e["sha256"] != "0" * 64
    g2 = copy.deepcopy(G); next(n for n in g2["nodes"] if n["id"] == "X.SP_2.P7")["adoption"] = "ADOPTED"; a_ok = not adoption_ok(jload(G79), g2)[0]
    p2 = copy.deepcopy(PC); p2["premises"]["X.SP_2.P7"]["class"] = "GENERIC"; sp_ok = bool(premise_problems(G, p2, recs, gtext))
    mf_ok = bool(struct_mismatch(G, extra_nts=("X.MULT_F_3.P7", "X.X16.P7"))[4])
    r3 = copy.deepcopy(recs); next(r for r in r3 if r["task"] == "T4693")["result"] = "A1 + N-DIST imply A3"; pl_ok = bool(premise_problems(G, PC, r3, gtext))
    g3 = copy.deepcopy(G); g3["struct_table"]["P7"]["S6"]["antichain"].append({"premises": ["X.X10.P7"], "target_shaped": []}); fc_ok = bool(struct_mismatch(g3)[4])
    r4 = copy.deepcopy(recs); next(r for r in r4 if r["task"] == "T4736")["result"] = "W not self-dual: every mass term forbidden"; mj_ok = bool(majorana_problems(r4, ind))
    g4 = copy.deepcopy(G); g4["nodes"].append({"id": "MUT.consumer", "kind": "NODE", "all_of": [next(n["id"] for n in G["nodes"] if n["kind"] == "CORRESPONDENCE")], "any_of": []}); c_ok = bool(corr_violations(g4))
    gt_ok = bool(premise_problems(G, PC, recs, re.sub(r"G[1-6]:", "", gtext)))
    res = {"title": t_ok, "ledger_intact_and_nonzero": l_ok, "adoption": a_ok, "SP2_misclassified_GENERIC": sp_ok, "MULT_F_3_in_NTS": mf_ok, "plane_omitted": pl_ok, "fake_completeness": fc_ok,
           "majorana_deletion": mj_ok, "correspondence_consumer": c_ok, "PR_TS_1_G_tests_removed": gt_ok}
    check("10 mutation tests: paraphrased title, adoption tampering, SP-2 misclassified GENERIC, MULT_F_3 / X16 admitted to NTS, plane countermodel omitted, fake antichain completeness, Majorana deletion, correspondence consumer, G1-G6 removed from PR-TS-1: all detected", all(res.values()), res)
safe("10 mutation tests", s10)

# ------------------------------------------------------------------ 11 certificates
def meta(n):
    out = {}
    for l in (EV / n).read_text().split("\n"):
        if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def s11():
    cm, fm = meta("compile_official.meta"), meta("focused_maven.meta"); ind = jload(IND)
    rows = [l for l in (ROOT / "tools/session80/ops80.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]; ops = [l.split("\t")[0] for l in rows]
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); cov = (ROOT / "mathematics-coverage.json").read_text()
    miss = [o for o in ops if "CCDRFinitePath." + o not in cat or "CCDRFinitePath." + o not in cov]
    flows = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(); nof = [l.split("\t")[2] for l in rows if " " + l.split("\t")[2] + "(" not in flows]
    test = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session80CriticalDerivationTest.java").read_text(); untested = [l.split("\t")[2] for l in rows if l.split("\t")[2] not in test]
    m = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+)", fm.get("result", "")); fok = bool(m) and m.group(2) == "0" and m.group(3) == "0" and int(m.group(1)) >= 70
    ok = cm.get("exit") == "0" and "clean" in cm.get("command", "") and fm.get("exit") == "0" and fok and "Session80" in fm.get("command", "") and ind["passed"] == ind["total"] and not miss and not nof and not untested and len(ops) == 11
    check("11 certificates: compile exit %s; focused %s in %s s; independent Python %d/%d; %d operations registered in catalogue + coverage with typed flows, all exercised by Session80CriticalDerivationTest" % (cm.get("exit"), fm.get("result", "-"), fm.get("elapsed_s"), ind["passed"], ind["total"], len(ops)), ok, {"missing": miss, "no_flow": nof, "untested": untested})
safe("11 certificates", s11)

# ------------------------------------------------------------------ 12 structural mode + N-gates
def s12():
    ops = [l.split("\t")[0] for l in (ROOT / "tools/session80/ops80.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
    bad_ops = [o for o in ops if re.search(r"action|sign|vacu|regulat|minimi|induced|potential|hessian", o)]
    G = jload(G80); nodes = {n["id"]: n for n in G["nodes"]}; n79 = {n["id"]: n for n in jload(G79)["nodes"]}
    gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
    gchg = [g for g in gates if g not in n79 or nodes[g]["status_author"] != n79[g]["status_author"] or nodes[g]["status_all_extensions"] != n79[g]["status_all_extensions"]]
    der = [g for g in gates if nodes[g]["status_author"] == "DERIVED"]
    feed = sorted({g for g in gates for d in cone(nodes, g) if nodes.get(d, {}).get("session") == 80})
    recs = jload(RECS)["records"]; ad13 = [r["task"] for r in recs if r["verdict"] in ("PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED") and re.search(r"\b(minimiser|minimizer|vacuum solution|regulator choice|mass ordering established)\b", r["result"], re.I)]
    check("12 structural mode + N-gates: no dynamics operation, no proven dynamical claim; %d physical N-gates, %d derived, all statuses identical to v14, no Session 80 node in any N-gate cone" % (len(gates), len(der)),
          not bad_ops and not ad13 and len(gates) == 54 and not der and not gchg and not feed, {"ops": bad_ops, "proven_dynamical": ad13, "changed_gates": gchg, "session80_in_gate_cone": feed[:10]})
safe("12 structural mode", s12)

# ------------------------------------------------------------------ 13 correspondence
def s13():
    G = jload(G80); v = corr_violations(G); corr = [n["id"] for n in G["nodes"] if n["kind"] == "CORRESPONDENCE"]
    check("13 correspondence isolation: %d CORRESPONDENCE nodes, no consumer, none in a STRUCT cone" % len(corr), not v and len(corr) >= 6, {"violations": v[:10]})
safe("13 correspondence isolation", s13)

# ------------------------------------------------------------------ 15 cross-path contamination
def s15():
    G = jload(G80); nodes = {n["id"]: n for n in G["nodes"]}; bad = []
    for p in ("P8", "P9"):
        for k in COMPS:
            i = "%s.STRUCT80.%s" % (p, k); direct = {d for d in deps_of(nodes, i) if d.startswith("P7.")}
            if direct: bad.append((i, sorted(direct)))
            for d in cone(nodes, i):
                if d.startswith("P7.") and not any(d in cone(nodes, m) for m in ("MAP.SHARED->" + p,)):
                    bad.append((i, d)); break
    for k in COMPS:
        c = cone(nodes, "P1.STRUCT80." + k); hit = sorted(x for x in c if x.startswith("P7."))
        if hit: bad.append(("P1.STRUCT80." + k, hit[:3]))
    check("15 cross-path contamination: P8 / P9 STRUCT80 reach P7 nodes only inside MAP.SHARED cones; P1 STRUCT80 cones contain no P7 node", not bad, {"violations": bad[:10]})
safe("15 cross-path", s15)

# ------------------------------------------------------------------ 16 family numeral / normalisation literals
def s16():
    files = s80_sources(tracked())
    pats = [r"(?i)famil\w*\s*(==|=|<|>)\s*3\b", r"(?i)\bnFam\w*\s*=", r"(?i)three\s*famil\w*\s*=", r"\"3 families\"", r"Rational\.of\(1,\s*6\)\s*;\s*//\s*Y", r"(?i)hypercharge\s*=\s*Rational\.of\(", r"(?i)\bdimF\s*=\s*3\b"]
    hits = sorted({(f, p) for f in files for p in pats if re.search(p, (ROOT / f).read_text(errors="ignore"))})
    check("16 no family-numeral or normalisation literal in the %d Session 80 main sources" % len(files), not hits and len(files) >= 8, {"hits": hits})
safe("16 literals", s16)

# ------------------------------------------------------------------ 18 schema validation (minimal draft 2020-12 subset: type, const, enum, required, properties, additionalProperties, items, minItems, maxItems)
TYPES = {"object": dict, "array": list, "string": str, "integer": int, "number": (int, float), "boolean": bool, "null": type(None)}
def schema_errors(x, s, path="$"):
    e = []
    if "type" in s:
        ts = s["type"] if isinstance(s["type"], list) else [s["type"]]
        if not any(isinstance(x, TYPES[t]) and not (t in ("integer", "number") and isinstance(x, bool)) for t in ts): return [path + ": type"]
    if "const" in s and x != s["const"]: e.append(path + ": const")
    if "enum" in s and x not in s["enum"]: e.append(path + ": enum")
    if isinstance(x, dict):
        e += [path + ": missing " + k for k in s.get("required", []) if k not in x]
        for k, v in x.items():
            if k in s.get("properties", {}): e += schema_errors(v, s["properties"][k], path + "." + k)
            elif isinstance(s.get("additionalProperties"), dict): e += schema_errors(v, s["additionalProperties"], path + "." + k)
    if isinstance(x, list):
        if "minItems" in s and len(x) < s["minItems"]: e.append(path + ": minItems")
        if "maxItems" in s and len(x) > s["maxItems"]: e.append(path + ": maxItems")
        if "items" in s: [e.extend(schema_errors(v, s["items"], "%s[%d]" % (path, i))) for i, v in enumerate(x)]
    return e
def s18():
    a = schema_errors(jload("docs/audit/STRUCTURAL_STRATIFICATION_S80.json"), jload("docs/audit/STRUCTURAL_STRATIFICATION_S80.schema.json"))
    G = jload(G80); b = schema_errors(G, jload("docs/audit/TASK4661_PLUS_TYPED_GRAPH.schema.json"))
    bad = copy.deepcopy(jload("docs/audit/STRUCTURAL_STRATIFICATION_S80.json")); bad["sigma_sm"]["result"] = "unique"; bad["link_universe"]["size_bound"] = 12
    m = len(schema_errors(bad, jload("docs/audit/STRUCTURAL_STRATIFICATION_S80.schema.json"))) >= 2
    S = jload("docs/audit/STRUCTURAL_STRATIFICATION_S80.json")
    sem = S["sigma_sm"]["result"] == "SM-b (multiple)" and len(S["sigma_sm"]["torus_stable_types"]) == 6 and S["torus_stable"]["n_types"] == 34 and S["link_universe"]["size_bound"] is None
    check("18 schema validation: stratification JSON (%d errors) and typed-graph v15 JSON (%d errors) validate; mutated stratification (unique / bounded links) rejected; 34 types, Sigma_SM multiple (6), unbounded link universe" % (len(a), len(b)),
          not a and not b and m and sem, {"strat": a[:10], "graph": b[:10]})
safe("18 schema", s18)

# ------------------------------------------------------------------ 19 no time-crystal text
def s19():
    pat = re.compile(r"(?i)time[- ]?crystal|oscillating[- ]crystalli[sz]ation")
    files = s80_sources(tracked()) + ["groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession80Operations.java"]
    hits = [f for f in files if pat.search((ROOT / f).read_text(errors="ignore"))]
    G = jload(G80); gh = [n["id"] for n in G["nodes"] if pat.search(json.dumps(n))]
    rh = [r["task"] for r in jload(RECS)["records"] if pat.search(r["result"]) and r["task"] not in ("T4785",)]
    check("19 no time-crystal / oscillating-crystallisation node, operation or claim (sources %d, graph, records; T4785 records the absence)" % len(files), not hits and not gh and not rh, {"sources": hits, "graph": gh, "records": rh})
safe("19 time crystal", s19)

# ------------------------------------------------------------------ 20 archive
def archive_problems(zpath, tf):
    z = zipfile.ZipFile(zpath); names = [n for n in z.namelist() if not n.endswith("/")]
    pre = names[0].split("/")[0] + "/" if names and all(n.startswith(names[0].split("/")[0] + "/") for n in names) else ""
    rel = sorted(n[len(pre):] for n in names)
    bad = [n for n in rel if n.endswith("pax_global_header") or n.startswith(".git/") or "surefire-reports" in n]
    return bad, sorted(set(rel) - set(tf)), sorted(set(tf) - set(rel))
def s20():
    # regression for the Session 79 check-18 defect: a complete 43 MB archive must not fail on size
    with tempfile.TemporaryDirectory() as d:
        zp = os.path.join(d, "big.zip")
        with zipfile.ZipFile(zp, "w", zipfile.ZIP_STORED) as z:
            z.writestr("a/x.txt", "x"); z.writestr("a/big.bin", os.urandom(43 * 1000 * 1000))
        rb, re_, rm = archive_problems(zp, ["x.txt", "big.bin"]); reg_ok = not rb and not re_ and not rm and os.path.getsize(zp) > 43e6
        with zipfile.ZipFile(zp, "w") as z: z.writestr("a/x.txt", "x"); z.writestr("a/pax_global_header", "p")
        neg_ok = bool(archive_problems(zp, ["x.txt"])[0])
    if not ZIP:
        check("20 archive: no --zip given (archives are built from the final commit after this run and checked with upload_manifest.py check); no size ceiling: 43 MB complete-archive regression accepted %s, pax entry rejected %s" % (reg_ok, neg_ok),
              reg_ok and neg_ok and ("--require-zip" not in sys.argv), {"zip": None}); return
    t = tree_id(); tf = sorted(f for f in git("ls-tree", "-r", "--name-only", t).stdout.split("\n") if f); bad, extra, missing = archive_problems(ZIP, tf)
    check("20 archive: %s (%.1f MB) has no pax_global_header, no .git, no surefire XML, lists exactly the %d files of tree %s; no size ceiling (43 MB regression accepted)" % (Path(ZIP).name, Path(ZIP).stat().st_size / 1e6, len(tf), t[:8]),
          not bad and not extra and not missing and reg_ok and neg_ok, {"bad": bad[:10], "extra": extra[:10], "missing": missing[:10]})
safe("20 archive", s20)

checks.sort(key=lambda c: int(c["check"].split()[0]))
res = {"tool": "tools/session80/verify_session80.py", "tree": TREE, "bundle": BUNDLE, "zip": ZIP, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1), "checks": checks}
OUT = Path(os.environ.get("VERIFY80_OUT", str(EV / "verify_session80.json"))); OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("verify_session80: %d/%d (%.1f s)" % (res["passed"], res["total"], res["seconds"]))
sys.exit(0 if res["passed"] == res["total"] else 1)
