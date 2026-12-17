#!/usr/bin/env python3
"""Session 81 verifier (T4989, T4992). Run once on the result commit:
    python3 tools/session81/verify_session81.py [--bundle session81.bundle] [--zip session81-source.zip] [--tree STAGED|HEAD]
Checks (each a structured PASS/FAIL; an exception or missing input is a FAIL with the exact reason, never a crash or a pass):
 0 hygiene (pax_global_header absent from tree / worktree / bundle / manifest, .gitattributes, 100755 modes of the Session 81 tools and the hook) + upload manifest == tree
 1 ancestry (012be2a9 <- d7696a03 S81-PREREG (parents 012be2a9, 49e9db4e) <- HEAD; Session 80 / 79 tips reachable; bundle refs session80 / session79)
 2 pre-registration hashes, immutability of ledger / PR files / AD file / prompt / tree reconciliation since the prereg commit, no code in it; every registered
   *-81 operation is preregistered (the single disclosed deviation pair-intersection-81 -> annihilator-81 must be disclosed in the records)
 3 report-named files present (nine PATH_STATUS Session 81 blocks, status docs current, next T5001, handoff bold first line, report has the 12 sections in order)
 4 title fidelity (record title == bold lead of the prompt task, 170 once, T4831..T5000)
 5 verdict enum, NO_GO sub-labels, CONDITIONAL_ON, tags, result labels, mechanism-verdict vocabulary; no 'SM derived' / 'native A3' claim
 6 evidence references resolve (files, registered *-81 operations)
 7 comparator isolation + no hardcoded SM data (charges, Table 2 labels, family numeral) in the Session 81 Java sources
 8 adoption-state immutability (no change vs graph v15; the 12 new EXT nodes NONE)
 9 typed graph v16: own re-propagation == Java statuses for author / all / none, STRUCT81 columns incl. S6 split (NTS via antichains), regression vector, STRUCT81 == STRUCT80
10 mutation tests (8): paraphrased title, adoption tampering, X-CLIFFOLD misclassified GENERIC, MULT_F_3 admitted to NTS, provisional class read as adoption,
   fake antichain completeness, external S3 alone wired to completeW, mechanism verdict outside the vocabulary
11 certificates: compile / focused metas, independent Python, 15 operations in catalogue + coverage with typed flows exercised by the test
12 structural mode and N-gates unchanged from v15 (0/54 derived), no Session 81 node in any N-gate cone
13 historical files unchanged: every path modified since S81-PREREG is on the allowed list (status docs, PATH_STATUS, registration files); S79 / S80 blobs intact
14 premises: class table == graph classes; written PR-TS-1 rule reproduces every class; all 12 Session 81 premises TARGET_SHAPED, adoption NONE; AD-28 provisional kept
15 schema validation: STRUCTURAL_STRATIFICATION_S81.json and the typed-graph JSON
16 no time-crystal / oscillating-crystallisation node, operation or claim
17 archive: the git-archive ZIP (if --zip) has no pax_global_header, no .git, no surefire XML; lists the tree files (or the small-ZIP subset)
Writes docs/audit/evidence/session81/verify_session81.json.
"""
import copy, hashlib, json, os, re, subprocess, sys, time, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session81"
sys.path.insert(0, str(ROOT / "tools/session71")); sys.path.insert(0, str(ROOT / "tools/session81"))
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
ZIP = sys.argv[sys.argv.index("--zip") + 1] if "--zip" in sys.argv else None
BASE, PREREG, S80TIP, S79TIP = "012be2a9", "d7696a03", "49e9db4e", "bb9e8c57"
BUNDLE_REFS = {"refs/heads/session80": S80TIP, "refs/heads/session79": S79TIP}
LEDGER = "docs/audit/TASK4831_PLUS_PREREGISTRATION_LEDGER.json"; PRINC = "docs/audit/evidence/session81/preregistration/"
PROMPT = "docs/prompts/SESSION81_PROMPT_T4831-T5000.md"; CMP = "TASK3131_PLUS_SM_COMPARATOR"
FROZEN = [LEDGER, PRINC, PROMPT, "docs/audit/AUTHOR_DECISIONS_S81.json", "docs/audit/evidence/session81/TREE_RECONCILIATION_S80.md"]
RECS = "TASK4831_PLUS_TASK_RECORDS.json"; G81 = "docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"; G80 = "docs/audit/TASK4661_PLUS_TYPED_GRAPH.json"
PCL = "docs/audit/TASK4831_PLUS_PREMISE_CLASSES.json"; IND = "docs/audit/evidence/session81/check_independent81.json"
ACTIVE = ["P1", "P7", "P8", "P9"]; ALLP = ["P%d" % k for k in range(1, 10)]; COMPS = ["S%d" % s for s in range(1, 12)] + ["GATE", "S6_count", "S6_completeW", "S6_align"]
STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
NEW_EXT = sorted("X.%s.P7" % n for n in ("CLIFFOLD", "FOLDNORMAL", "DESCENT", "INT_T2FLUX", "INT_CP1", "INT_GR35", "INT_OG510", "INT_FLUX_SELECT", "SCALAR_U1_FLUX", "EXT_SEDS3", "EXT_TRIALITY", "D0_EQ_M"))
TOOLS81 = ["tools/hooks/pre-commit"] + ["tools/session81/%s.py" % n for n in ("verify_session81", "check_independent81", "upload_manifest", "write_session81", "records81", "register_ops81")]
MECH = re.compile(r"^(MECHANISM_NATIVE|MECHANISM_CONDITIONAL\[.+\]|MECHANISM_INSERTED|MECHANISM_FAILS\[.+\]|MECHANISM_OPEN\[.+\])$")
ALLOWED_MOD = {"CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md", "SM_DERIVATION_STATUS.json", "docs/audit/UPLOAD_CHECKLIST.md", "docs/audit/UPLOAD_MANIFEST.json",
               "groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java", "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java",
               "groupimp/src/test/resources/mathematics/concrete-catalog.tsv", "mathematics-coverage.json"} | {"docs/derivations/%s/PATH_STATUS.md" % d for d in
               ("CDT_DAO", "CST_DAO", "CFS_DAO", "CDT_TWOTIER", "CST_TWOTIER", "CFS_TWOTIER", "CDT_EJP", "CST_EJP", "CFS_EJP")}
HIST = ["docs/audit/evidence/session79/preregistration/PR-TS-1.md", "docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json", "docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json",
        "docs/audit/TASK4661_PLUS_TYPED_GRAPH.json", "TASK4661_PLUS_TASK_RECORDS.json", "docs/audit/STRUCTURAL_STRATIFICATION_S80.json", "docs/audit/evidence/session79/preregistration/PR-FAM-79.md"]
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def tree_id(): return git("write-tree").stdout.strip() if TREE == "STAGED" else git("rev-parse", TREE + "^{tree}").stdout.strip()
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
def deps_of(nodes, i): n = nodes.get(i, {}); return set(n.get("all_of", [])) | {d for a in n.get("any_of", []) for d in a}
def cone(nodes, i):
    seen = set(); todo = [i]
    while todo:
        x = todo.pop()
        for d in deps_of(nodes, x):
            if d not in seen: seen.add(d); todo.append(d)
    return seen
def tracked(): return [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if l]
def s81_sources(files): return [f for f in files if re.search(r"Session81\w*\.java$", f) and "/test/" not in f]
def ops81(): return [l.split("\t") for l in (ROOT / "tools/session81/ops81.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]

# ------------------------------------------------------------------ 0 hygiene
def s0():
    t = tree_id(); files = git("ls-tree", "-r", "--name-only", t).stdout.split("\n"); modes = {l.split("\t")[1]: l.split()[0] for l in git("ls-tree", "-r", t).stdout.split("\n") if "\t" in l}
    pax = [f for f in files if f.endswith("pax_global_header")] + (["worktree"] if (ROOT / "pax_global_header").exists() else [])
    if BUNDLE: pax += ["bundle:" + h for h in git("bundle", "list-heads", BUNDLE).stdout.split() if "pax" in h]
    ex = [f for f in TOOLS81 if modes.get(f) != "100755"]
    import upload_manifest as um
    man = json.loads((ROOT / um.MAN).read_text()); cur = um.blob_hashes(um.tree_entries(t))
    mdiff = sorted(set(cur) ^ set(man["files"])) + sorted(p for p in cur if p in man["files"] and cur[p]["sha256"] != man["files"][p]["sha256"])
    pax += [p for p in man["files"] if p.endswith("pax_global_header")]
    ga = (ROOT / ".gitattributes").read_text() if (ROOT / ".gitattributes").exists() else ""
    check("0 hygiene: pax_global_header absent (tree %s, worktree%s, manifest), .gitattributes tracked, Session 81 tools + hook 100755; upload manifest (%d files) == tree" % (t[:8], ", bundle" if BUNDLE else "", len(man["files"])),
          not pax and ".gitattributes" in files and ga.strip() and not ex and not mdiff, {"pax": pax, "not_executable": ex, "manifest_diff": mdiff[:20]})
safe("0 hygiene", s0)

# ------------------------------------------------------------------ 1 ancestry
def s1():
    anc = lambda a, b: git("merge-base", "--is-ancestor", a, b).returncode == 0
    parents = git("rev-list", "--parents", "-n", "1", PREREG).stdout.split(); hd = git("rev-parse", "HEAD").stdout.strip()
    ok = anc(BASE, PREREG) and anc(PREREG, "HEAD") and git("rev-parse", PREREG).stdout.strip() != hd and len(parents) == 3 and parents[1].startswith(BASE) and parents[2].startswith(S80TIP)
    reach = {"49e9db4e ancestor of HEAD": anc(S80TIP, "HEAD"), "bb9e8c57 ancestor of HEAD": anc(S79TIP, "HEAD"), "f34352b9 ancestor of HEAD": anc("f34352b9", "HEAD")}
    bund = None
    if BUNDLE:
        v = git("bundle", "verify", BUNDLE); lh = git("bundle", "list-heads", BUNDLE).stdout.split("\n"); refs = {l.split()[1]: l.split()[0] for l in lh if len(l.split()) == 2}
        bad = [r for r, c in BUNDLE_REFS.items() if not refs.get(r, "").startswith(c)]
        bund = {"verify_rc": v.returncode, "heads": lh[:8], "missing_or_wrong_refs": bad, "carries_HEAD": any(l.startswith(hd) for l in lh)}
        ok = ok and v.returncode == 0 and bund["carries_HEAD"] and not bad
    msg = git("log", "-1", "--format=%s", PREREG).stdout
    check("1 ancestry: %s <- %s (S81-PREREG, parents 012be2a9 + 49e9db4e, strict ancestor of HEAD); Session 80 / 79 tips reachable%s" % (BASE, PREREG, "; bundle verifies, carries HEAD and refs session80 / session79" if BUNDLE else ""),
          ok and all(reach.values()) and msg.startswith("S81-PREREG"), {"parents": parents, "reachable": reach, "bundle": bund})
safe("1 ancestry", s1)

# ------------------------------------------------------------------ 2 pre-registration
def s2():
    L = jload(LEDGER); ents = L.get("entries") or []
    bad = [e for e in ents if "file" in e and "sha256" in e and sha(ROOT / e["file"]) != e["sha256"]]
    changed = [l for l in git("diff", "--name-only", PREREG, "--", *FROZEN).stdout.split("\n") if l]
    changed += [l[3:] for l in git("status", "--porcelain", "--", *FROZEN).stdout.split("\n") if l.strip()]
    inprereg = git("ls-tree", "-r", "--name-only", PREREG).stdout.split()
    need = [PRINC + n for n in ("PR-CA-1.md", "PR-CLF-1.md", "PR-DESC-1.md", "PR-NATSRC-2.md", "PR-FAMGEN-1.md", "PR-IDX-1.md", "PR-NUM-1.md", "PR-GATE-16.md", "PR-DSTRAT-2.md")] + [LEDGER, PROMPT, "docs/audit/AUTHOR_DECISIONS_S81.json"]
    miss = [n for n in need if n not in inprereg]
    code = [l for l in git("diff", "--name-only", BASE, PREREG).stdout.split() if l.endswith(".java")]
    preops = {o for e in ents for o in e.get("operations", [])}; reg = {"CCDRFinitePath." + r[0] for r in ops81()}
    unpre = sorted(reg - preops); notreg = sorted(preops - reg)
    disclosed = all(any(o in r["result"] for r in jload(RECS)["records"]) for o in notreg)
    check("2 pre-registration: %d ledger hashes match; frozen files unchanged since %s; nine PR files + prompt + AD file in the prereg commit; no code in it; %d registered operations all preregistered; deviations disclosed: %s" % (len(ents), PREREG, len(reg), notreg or "none"),
          ents and not bad and not changed and not miss and not code and not unpre and disclosed, {"bad": [e.get("file") for e in bad], "changed": changed, "missing": miss, "code_in_prereg": code, "unpreregistered_ops": unpre, "not_registered": notreg})
safe("2 pre-registration", s2)

# ------------------------------------------------------------------ 3 report files
import upload_manifest as _um
REQ = _um.REQUIRED + ["docs/audit/UPLOAD_CHECKLIST.md", "docs/audit/UPLOAD_MANIFEST.json", "CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md", "SM_DERIVATION_STATUS.json"]
DIRS = ["CDT_DAO", "CST_DAO", "CFS_DAO", "CDT_TWOTIER", "CST_TWOTIER", "CFS_TWOTIER", "CDT_EJP", "CST_EJP", "CFS_EJP"]
SECT = ["1. Input", "2. AD-28", "3. Preregistration", "4. Selection", "5. D-STRAT", "6. Families", "7. Class table", "8. STRUCT81", "9. P1 / P8 / P9", "10. Totals", "11. Verification", "12. Limitations"]
def s3():
    miss = [f for f in REQ if not (ROOT / f).is_file()]
    ps = [d for d in DIRS if "BEGIN SESSION81 STRUCT STATUS" not in (ROOT / "docs/derivations" / d / "PATH_STATUS.md").read_text()]
    cur = [f for f in ("CCDR_MASTER_CHECKPOINT.md", "README.md", "SM_DERIVATION_PROGRESS.md") if "Session 81 CURRENT" not in (ROOT / f).read_text()]
    nxt = jload("SM_DERIVATION_STATUS.json").get("next_task_id")
    hand = (ROOT / "SESSION81_HANDOFF.md").read_text().split("\n")[0].strip() == "**Push session81.bundle history, not a squashed tree.**"
    rep = (ROOT / "SESSION81_REPORT_T4831_PLUS.md").read_text(); heads = [l[3:] for l in rep.split("\n") if l.startswith("## ")]
    order = len(heads) == 12 and all(h.startswith(s) for h, s in zip(heads, SECT))
    check("3 report-named files: %d required present, nine PATH_STATUS Session 81 blocks, status docs current, next T5001, handoff bold first line, report sections 1-12 in prompt order" % len(REQ),
          not miss and not ps and not cur and nxt == "T5001" and hand and order, {"missing": miss, "path_status": ps, "not_current": cur, "next": nxt, "handoff_line": hand, "sections": heads})
safe("3 report files", s3)

# ------------------------------------------------------------------ 4 titles
def prompt_titles():
    t = (ROOT / PROMPT).read_text(encoding="utf-8")
    return {"T" + m.group(1): m.group(2).strip() for m in re.finditer(r"^\*\*T(\d{4}) — (.*?)\*\*", t, re.M)}
def title_ok(recs, pt): return [r["task"] for r in recs if pt.get(r["task"]) != r["title"]]
def s4():
    pt = prompt_titles(); recs = jload(RECS)["records"]; ids = [r["task"] for r in recs]; bad = title_ok(recs, pt)
    check("4 title fidelity: %d prompt tasks, %d records, ids T4831-T5000 exactly once, %d title mismatches" % (len(pt), len(recs), len(bad)),
          len(pt) == 170 and ids == ["T%d" % n for n in range(4831, 5001)] and not bad, {"mismatch": bad[:10]})
safe("4 title fidelity", s4)

# ------------------------------------------------------------------ 5 tags + mechanism vocabulary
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
        if "mechanism_verdict" in r and not MECH.match(r["mechanism_verdict"]): err.append((r["task"], "mechanism vocabulary"))
        if not any(l in r["result"] for l in LABELS): err.append((r["task"], "result label"))
        if r["verdict"] == "FALSIFIED" and "[counterexample/falsified]" not in r["result"]: err.append((r["task"], "falsified label"))
        if r["verdict"] == "NO_GO" and "[scoped no-go]" not in r["result"]: err.append((r["task"], "no-go label"))
        if re.search(r"\bSM (is )?DERIVED\b|\bD-AX (is )?(reached|derived)\b|\bA3 (is )?native\b|\bthree families (are )?derived\b", r["result"], re.I) and "NOT" not in r["result"] and "not" not in r["result"]: err.append((r["task"], "derivation claim"))
        if "UNKNOWN" in json.dumps(r) or "@" in r["result"]: err.append((r["task"], "placeholder"))
    return err
def s5():
    recs = jload(RECS)["records"]; err = tag_errors(recs); mech = sum(1 for r in recs if "mechanism_verdict" in r)
    check("5 verdict enum / NO_GO sub-labels / CONDITIONAL_ON / tags; %d mechanism verdicts in the prompt vocabulary; every result carries a prompt label; no SM-derived / native-A3 claim; placeholders filled" % mech, not err and mech >= 5, {"errors": err[:20]})
safe("5 tags", s5)

# ------------------------------------------------------------------ 6 evidence
def s6():
    recs = jload(RECS)["records"]; cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); miss = []
    for r in recs:
        for o in re.findall(r"CCDRFinitePath\.([a-z0-9-]+-81)", r["evidence"]):
            if "CCDRFinitePath." + o not in cat: miss.append((r["task"], o))
        for f in re.findall(r"[\w./-]+\.(?:json|md|py|java|meta|txt|tsv)", r["evidence"]):
            if Path(f).name == "verify_session81.json": continue
            f = f.rstrip("."); cands = [ROOT / f, AUD / f, EV / f, ROOT / "tools/session81" / Path(f).name, AUD / Path(f).name, EV / Path(f).name, ROOT / "groupimp/src/test/java/mathematics/jordan" / Path(f).name]
            if not any(c.exists() for c in cands) and not f.endswith("/"): miss.append((r["task"], f))
    check("6 evidence references: every file and registered *-81 operation cited by a record resolves", not miss, {"missing": miss[:20]})
safe("6 evidence", s6)

# ------------------------------------------------------------------ 7 comparator isolation / no SM data in Java
SMLIT = [r"Rational\.of\(\s*-?2\s*,\s*3\s*\)", r"Rational\.of\(\s*-?1\s*,\s*3\s*\)", r"Rational\.of\(\s*-?4\s*,\s*3\s*\)", r"(?i)\bhypercharge\s*=", r"\"[eud]\+?-?[LR]\"", r"(?i)\bnu_?[LR]\b\s*=",
         r"(?i)\"[^\"\n]*table\s*2[^\"\n]*\"", r"(?i)\bnFam\w*\s*=\s*3", r"(?i)famil\w*\s*(==|=)\s*3\b", r"su3:8,su2:3,u1:1", r"1:0,1:6,2:-3"]
def sm_hits(files): return sorted({(f, p) for f in files for p in SMLIT if re.search(p, (ROOT / f).read_text(errors="ignore"))})
def s7():
    files = [l for l in tracked() if re.search(r"\.(java|py|sh)$", l)]
    exempt = tuple("tools/session%d/verify_session%d.py" % (k, k) for k in range(71, 82)) + ("tools/session81/upload_manifest.py",)
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore") and not (re.match(r"tools/session[78]\d/write_session[78]\d\.py$", f) and grep_only(f)))
    s81 = s81_sources(files); hard = sm_hits(s81)
    check("7 comparator isolation: only Session71StructGate.java names the comparator; no SM charge / Table 2 label / family numeral in the %d Session 81 main sources (Gresnigt Table 2 lives only in check_independent81.py)" % len(s81),
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard and len(s81) >= 10, {"readers": readers, "hardcoded": hard})
safe("7 comparator isolation", s7)

# ------------------------------------------------------------------ 8 adoption
def adoption_diff(ga, gb):
    a = {n["id"]: n["adoption"] for n in ga["nodes"] if n["kind"] == "EXT"}; b = {n["id"]: n["adoption"] for n in gb["nodes"] if n["kind"] == "EXT"}
    return {i: (a.get(i), b[i]) for i in b if i in a and a[i] != b[i]}, sorted(set(b) - set(a)), sorted(set(a) - set(b))
def adoption_ok(g80, g81):
    ch, new, gone = adoption_diff(g80, g81); n81 = {n["id"]: n for n in g81["nodes"]}
    return (not ch and not gone and new == NEW_EXT and all(n81[i]["adoption"] == "NONE" for i in new)), ch, new, gone
def s8():
    ok, ch, new, gone = adoption_ok(jload(G80), jload(G81))
    check("8 adoption immutability: changed %s, %d new EXT nodes all NONE, none removed" % (ch or "none", len(new)), ok, {"changed": ch, "new": new, "removed": gone})
safe("8 adoption", s8)

# ------------------------------------------------------------------ 9 typed graph v16 (own engine)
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
def columns(nodes, ext, cls, tier="STRUCT81"):
    from graph71 import Ev
    au = {x for x in ext if nodes[x]["adoption"] != "NONE"}; ts = {e for e in ext if cls.get(e) == "TARGET_SHAPED"}
    nts = set(ext) - ts
    eva, evx, ev0, ev4, evc = Ev(nodes, au), Ev(nodes, set(ext)), Ev(nodes, set()), Ev(nodes, nts | {"X.A3.P7"}), Ev(nodes, nts | {"X.CLIFFOLD.P7", "X.DESCENT.P7"})
    ac = antichain_fn(nodes); out = {}; ds = STN[evx.status("P7.DSTRAT81")]
    for p in ACTIVE:
        out[p] = {}
        for k in COMPS:
            i = "%s.%s.%s" % (p, tier, k)
            if i not in nodes: continue
            sx = evx.status(i); A = ac(i)
            out[p][k] = {"author": STN[eva.status(i)], "all_extensions": STN[sx], "nts_plus_A3": STN[ev4.status(i)], "no_extension": STN[ev0.status(i)], "nts_plus_cliffold": STN[evc.status(i)], "dstrat": ds,
                         "non_target_shaped": STN[sx] if sx > 1 else ("CONDITIONAL" if any(not (m & ts) for m in A) else "UNDERDETERMINED"),
                         "antichain": sorted(tuple(sorted(m)) for m in A), "nonempty_iff_pass": (len(A) > 0) == (sx <= 1)}
    return out, eva, evx
COLS = ["author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "dstrat", "nts_plus_cliffold"]
def struct_mismatch(G, cls=None, extra_nts=()):
    nodes = {n["id"]: n for n in G["nodes"]}; ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]
    cls = cls or {e: v["class"] for e, v in G["premise_classes"].items()}
    cls = {e: ("GENERIC" if e in extra_nts else c) for e, c in cls.items()}
    col, eva, evx = columns(nodes, ext, cls); ST = G["struct_table"]; mism = []
    for p in ACTIVE:
        for k in col[p]:
            for c in COLS:
                if col[p][k][c] != ST[p][k].get(c): mism.append((p, k, c, col[p][k][c], ST[p][k].get(c)))
            if col[p][k]["antichain"] != sorted(tuple(sorted(a["premises"])) for a in ST[p][k]["antichain"]): mism.append((p, k, "antichain"))
            if any(sorted(a["target_shaped"]) != sorted(x for x in a["premises"] if cls.get(x) == "TARGET_SHAPED") for a in ST[p][k]["antichain"]): mism.append((p, k, "ts-tags"))
            if not col[p][k]["nonempty_iff_pass"]: mism.append((p, k, "antichain-vs-pass"))
    return nodes, ext, eva, evx, mism
def s9():
    from graph71 import Ev
    G = jload(G81); nodes, ext, eva, evx, mism = struct_mismatch(G); ev0 = Ev(nodes, set())
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"] or STN[ev0.status(i)] != nodes[i].get("status_no_extension", STN[ev0.status(i)])]
    s80c, _, _ = columns(nodes, ext, {e: v["class"] for e, v in G["premise_classes"].items()}, tier="STRUCT80")
    same80 = [(p, k, c) for p in ACTIVE for k in s80c[p] for c in ("author", "all_extensions", "non_target_shaped", "no_extension") if s80c[p][k][c] != G["struct_table"][p][k][c]]
    p7 = G["struct_table"]["P7"]; reg = G["regression"]
    exp = all(p7[k]["author"] == "BLOCKED" and p7[k]["all_extensions"] == "CONDITIONAL" and p7[k]["non_target_shaped"] == "UNDERDETERMINED" for k in COMPS)
    ds = (nodes["P7.DSTRAT81"]["status_all_extensions"], nodes["P7.DSTRAT81_FULL"]["status_all_extensions"])
    check("9 typed graph v16 (%d nodes / %d edges / %d violations, regression %s): own re-propagation reproduces every node status (author / all / none), all seven STRUCT81 columns incl. the S6 split and every antichain on P1 / P7 / P8 / P9; P7 author BLOCKED, all CONDITIONAL, NTS UNDERDETERMINED; STRUCT81 == STRUCT80; DSTRAT81 %s / FULL %s"
          % (G["n_nodes"], G["n_edges"], len(G["violations"]), reg, ds[0], ds[1]),
          not G["violations"] and not any(reg[:6]) and reg[6:] == [1, 0] and not diff and not mism and not same80 and exp and ds == ("DERIVED", "BLOCKED"),
          {"status_diffs": diff[:10], "column_mismatch": mism[:10], "struct81_vs_80": same80[:10]})
safe("9 typed graph", s9)

# ------------------------------------------------------------------ 14 premises (used by the mutation tests)
def premise_problems(G, PC, gtext):
    out = []; cls = G["premise_classes"]; ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; nodes = {n["id"]: n for n in G["nodes"]}
    out += [("unclassified EXT", e) for e in ext if e not in cls or e not in PC["premises"]]
    out += [("class differs", e) for e in ext if e in PC["premises"] and PC["premises"][e]["class"] != cls.get(e, {}).get("class")]
    for e, r in PC["premises"].items():
        t = r.get("type", "PREMISE"); exp = t if t in ("CONVENTION", "AUTHOR_DEFINITION") else ("GENERIC" if r["features_G1_G6"] == "111111" else "TARGET_SHAPED")
        if exp != r["class"]: out.append(("rule", e))
    out += [("S81 premise not TARGET_SHAPED / NONE", e) for e in NEW_EXT if PC["premises"].get(e, {}).get("class") != "TARGET_SHAPED" or nodes.get(e, {}).get("adoption") != "NONE"]
    out += [("AD-28 provisional lost", e) for e in ("X.SP_3.P7", "X.SP_9.P7", "X.X_TENSOR_SECT.P7") if not PC["premises"].get(e, {}).get("provisional_class")]
    out += [("provisional read as adopted", e) for e, r in PC["premises"].items() if r.get("provisional_class") and r.get("adoption") not in ("NONE", nodes.get(e, {}).get("adoption"))]
    out += [("TS expected", e) for e in ("X.A3.P7", "X.MULT_F_3.P7", "X.F_ALIGN.P7") if PC["premises"].get(e, {}).get("class") != "TARGET_SHAPED"]
    for g in ("G1", "G2", "G3", "G4", "G5", "G6"):
        if g + ":" not in gtext: out.append(("PR-TS-1 text", g))
    return out
def s14():
    G = jload(G81); gtext = (ROOT / "docs/audit/evidence/session79/preregistration/PR-TS-1.md").read_text(); pr = premise_problems(G, jload(PCL), gtext)
    check("14 premises: class table == graph classes for every EXT, PR-TS-1 rule reproduces every class, 12 Session 81 premises TARGET_SHAPED with adoption NONE, SP_3 / SP_9 / X_TENSOR_SECT provisional (AD-28), A3 / MULT_F_3 / F_ALIGN TARGET_SHAPED",
          not pr, {"problems": pr[:20]})
safe("14 premises", s14)

# ------------------------------------------------------------------ 10 mutation tests (8)
def s10():
    from graph71 import Ev
    pt = prompt_titles(); recs = jload(RECS)["records"]; G = jload(G81); PC = jload(PCL); gtext = (ROOT / "docs/audit/evidence/session79/preregistration/PR-TS-1.md").read_text()
    r2 = copy.deepcopy(recs); r2[15]["title"] += " (paraphrase)"; m1 = title_ok(r2, pt) == [r2[15]["task"]]
    g2 = copy.deepcopy(G); next(n for n in g2["nodes"] if n["id"] == "X.A3.P7")["adoption"] = "ADOPTED"; m2 = not adoption_ok(jload(G80), g2)[0]
    p3 = copy.deepcopy(PC); p3["premises"]["X.CLIFFOLD.P7"]["class"] = "GENERIC"; m3 = bool(premise_problems(G, p3, gtext))
    m4 = bool(struct_mismatch(G, extra_nts=("X.MULT_F_3.P7", "X.EXT_SEDS3.P7", "X.INT_FLUX_SELECT.P7"))[4])
    p5 = copy.deepcopy(PC); p5["premises"]["X.SP_3.P7"]["adoption"] = "ADOPTED"; m5 = bool(premise_problems(G, p5, gtext))
    g6 = copy.deepcopy(G); g6["struct_table"]["P7"]["S6_count"]["antichain"].append({"premises": ["X.X10.P7"], "target_shaped": []}); m6 = bool(struct_mismatch(g6)[4])
    g7 = copy.deepcopy(G); n7 = {n["id"]: n for n in g7["nodes"]}; n7["P7.L5.s6_completew81"]["any_of"].append(["SHARED.seds3_81", "X.EXT_SEDS3.P7"])
    ext = {n["id"] for n in g7["nodes"] if n["kind"] == "EXT"}; E = ext - {"X.X_TENSOR.P7", "X.D0_EQ_M.P7"}
    m7 = Ev(n7, E).status("P7.L5.s6_completew81") <= 1 and Ev({n["id"]: n for n in G["nodes"]}, E).status("P7.L5.s6_completew81") > 1
    r8 = copy.deepcopy(recs); next(r for r in r8 if r.get("mechanism_verdict"))["mechanism_verdict"] = "MECHANISM_PROBABLY_NATIVE"; m8 = bool(tag_errors(r8))
    res = {"M1_paraphrased_title": m1, "M2_adoption_tampering": m2, "M3_cliffold_misclassified_GENERIC": m3, "M4_integer_sources_admitted_to_NTS": m4, "M5_provisional_read_as_adopted": m5,
           "M6_fake_antichain_completeness": m6, "M7_external_S3_alone_wired_to_completeW_detected": m7, "M8_mechanism_verdict_outside_vocabulary": m8}
    check("10 mutation tests (8): every injected defect is detected: %s" % ", ".join(k for k, v in res.items() if v), all(res.values()), res)
safe("10 mutation tests", s10)

# ------------------------------------------------------------------ 11 certificates
def meta(n):
    out = {}
    for l in (EV / n).read_text().split("\n"):
        if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def s11():
    cm, fm = meta("compile_official.meta"), meta("focused_maven.meta"); ind = jload(IND); rows = ops81(); ops = [r[0] for r in rows]
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(); cov = (ROOT / "mathematics-coverage.json").read_text()
    miss = [o for o in ops if "CCDRFinitePath." + o not in cat or "CCDRFinitePath." + o not in cov]
    flows = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(); nof = [r[2] for r in rows if " " + r[2] + "(" not in flows]
    test = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session81CriticalDerivationTest.java").read_text(); untested = [r[2] for r in rows if r[2] not in test]
    m = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+)", fm.get("result", "")); fok = bool(m) and m.group(2) == "0" and m.group(3) == "0" and int(m.group(1)) >= 80
    ok = cm.get("exit") == "0" and "clean" in cm.get("command", "") and fm.get("exit") == "0" and fok and "Session81" in fm.get("command", "") and ind["passed"] == ind["total"] and not miss and not nof and not untested and len(ops) == 15
    check("11 certificates: compile exit %s; focused %s in %s s; independent Python %d/%d; %d operations registered in catalogue + coverage with typed flows, all exercised by Session81CriticalDerivationTest" % (cm.get("exit"), fm.get("result", "-"), fm.get("elapsed_s"), ind["passed"], ind["total"], len(ops)),
          ok, {"missing": miss, "no_flow": nof, "untested": untested})
safe("11 certificates", s11)

# ------------------------------------------------------------------ 12 structural mode + N-gates
def s12():
    ops = [r[0] for r in ops81()]; bad_ops = [o for o in ops if re.search(r"action-|vacu|regulat|minimi|potential|hessian", o)]
    G = jload(G81); nodes = {n["id"]: n for n in G["nodes"]}; n80 = {n["id"]: n for n in jload(G80)["nodes"]}
    gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
    gchg = [g for g in gates if g not in n80 or nodes[g]["status_author"] != n80[g]["status_author"] or nodes[g]["status_all_extensions"] != n80[g]["status_all_extensions"]]
    der = [g for g in gates if nodes[g]["status_author"] == "DERIVED"]
    feed = sorted({g for g in gates for d in cone(nodes, g) if nodes.get(d, {}).get("session") == 81})
    check("12 structural mode + N-gates: no dynamics operation; %d physical N-gates, %d derived, statuses identical to v15, no Session 81 node in any N-gate cone" % (len(gates), len(der)),
          not bad_ops and len(gates) == 54 and not der and not gchg and not feed, {"ops": bad_ops, "changed_gates": gchg, "session81_in_gate_cone": feed[:10]})
safe("12 structural mode", s12)

# ------------------------------------------------------------------ 13 historical files unchanged
def s13():
    t = tree_id(); d = git("diff", "--name-status", PREREG, t).stdout.split("\n")
    mod = [l.split("\t")[-1] for l in d if l and l[0] in "MDR"]; bad = sorted(set(mod) - ALLOWED_MOD)
    hb = {p: (git("rev-parse", "%s:%s" % (PREREG, p)).stdout.strip(), git("rev-parse", "%s:%s" % (t, p)).stdout.strip()) for p in HIST}
    hchg = [p for p, (a, b) in hb.items() if not a or a != b]
    check("13 historical files: %d paths modified since S81-PREREG, all on the allowed list (status docs, PATH_STATUS, registration files); %d Session 79 / 80 files byte-identical (PR-TS-1, PR-FAM-79, S79 / S80 class tables, v15 graph, S80 records, S80 stratification)" % (len(mod), len(HIST)),
          not bad and not hchg, {"not_allowed": bad, "historical_changed": hchg})
safe("13 historical files", s13)

# ------------------------------------------------------------------ 15 schema validation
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
def s15():
    SS = jload("docs/audit/STRUCTURAL_STRATIFICATION_S81.schema.json"); S = jload("docs/audit/STRUCTURAL_STRATIFICATION_S81.json")
    a = schema_errors(S, SS); b = schema_errors(jload(G81), jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.schema.json"))
    bad = copy.deepcopy(S); bad["sigma_sm"]["result"] = "unique"; bad["per_k"] = bad["per_k"][:5]; m = len(schema_errors(bad, SS)) >= 2
    sem = S["sigma_sm"]["result"] == "SM-b (multiple)" and S["sigma_sm"]["count"] == 6 and sum(1 for k in S["per_k"] if k["status"].startswith("BLOCKED")) == 5 and S["status"]["P7.DSTRAT81_FULL"] == "BLOCKED"
    check("15 schema validation: stratification v2 (%d errors) and typed-graph v16 (%d errors) validate; mutated stratification rejected; Sigma_SM multiple (6), 5 special k-values BLOCKED, full D-STRAT BLOCKED" % (len(a), len(b)),
          not a and not b and m and sem, {"strat": a[:10], "graph": b[:10]})
safe("15 schema", s15)

# ------------------------------------------------------------------ 16 no time crystal
def s16():
    pat = re.compile(r"(?i)time[- ]?crystal|oscillating[- ]crystalli[sz]ation")
    files = s81_sources(tracked()) + ["groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession81Operations.java"]
    hits = [f for f in files if pat.search((ROOT / f).read_text(errors="ignore"))]
    gh = [n["id"] for n in jload(G81)["nodes"] if n.get("session") == 81 and pat.search(json.dumps(n))]
    rh = [r["task"] for r in jload(RECS)["records"] if pat.search(r["result"]) and r["task"] != "T4959"]
    check("16 no time-crystal / oscillating-crystallisation node, operation or claim (sources %d, Session 81 graph nodes, records; T4959 records the absence)" % len(files), not hits and not gh and not rh, {"sources": hits, "graph": gh, "records": rh})
safe("16 time crystal", s16)

# ------------------------------------------------------------------ 17 archive
def archive_problems(zpath, tf):
    z = zipfile.ZipFile(zpath); names = [n for n in z.namelist() if not n.endswith("/")]
    pre = names[0].split("/")[0] + "/" if names and all(n.startswith(names[0].split("/")[0] + "/") for n in names) else ""
    rel = sorted(n[len(pre):] for n in names)
    bad = [n for n in rel if n.endswith("pax_global_header") or n.startswith(".git/") or "surefire-reports" in n]
    return bad, sorted(set(rel) - set(tf)), sorted(set(tf) - set(rel))
def s17():
    if not ZIP:
        check("17 archive: no --zip given (archives are built from the final commit after this run and checked with upload_manifest.py check)", "--require-zip" not in sys.argv, {"zip": None}); return
    t = tree_id(); tf = sorted(f for f in git("ls-tree", "-r", "--name-only", t).stdout.split("\n") if f)
    if "--small" in sys.argv: tf = [f for f in tf if not _um.small_excluded(f)]
    bad, extra, missing = archive_problems(ZIP, tf)
    check("17 archive: %s (%.1f MB) has no pax_global_header, no .git, no surefire XML, lists exactly the %d expected files of tree %s" % (Path(ZIP).name, Path(ZIP).stat().st_size / 1e6, len(tf), t[:8]),
          not bad and not extra and not missing, {"bad": bad[:10], "extra": extra[:10], "missing": missing[:10]})
safe("17 archive", s17)

checks.sort(key=lambda c: int(c["check"].split()[0]))
res = {"tool": "tools/session81/verify_session81.py", "tree": TREE, "bundle": BUNDLE, "zip": ZIP, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1), "checks": checks}
OUT = Path(os.environ.get("VERIFY81_OUT", str(EV / "verify_session81.json"))); OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("verify_session81: %d/%d (%.1f s)" % (res["passed"], res["total"], res["seconds"]))
sys.exit(0 if res["passed"] == res["total"] else 1)
