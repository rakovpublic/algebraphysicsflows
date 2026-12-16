#!/usr/bin/env python3
"""Session 73 (T3471-T3640) independent verifier (run once).

Pure Python; never calls Java. Reads the evidence bundle first (docs/audit/TASK3471_PLUS_EVIDENCE_BUNDLE.json) and FAILS (never crashes) on missing
evidence. Checks: delivery / pax hygiene, evidence bundle, comparator isolation, the two-commit pre-registration (ledger hashes, prereg commit touches
only principle files + ledger, strict ancestry, principle files immutable, record hashes = ledger), task records (closed enum, path keyword tags for
Sessions 72 and 73), the independent u(5) pair model (check_pairs73) and sign/arithmetic checks (check_signs73), re-propagation of the Java typed graph
v8 by the Python rules of tools/session71/graph71.py with the STRUCT table recomputed (tier STRUCT73 on P1/P7/P8/P9) plus gate mutation tests, the P1
stack manifest, and the catalogue / registration of the twenty *-73 operations.

Usage: python3 tools/session73/verify_session73.py [--out docs/audit/evidence/session73/verify_session73.json] [--tree STAGED|HEAD|<treeish>]
"""
import hashlib, json, re, subprocess, sys, time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session72", "tools/session73"): sys.path.insert(0, str(ROOT / d))
AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session73"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session73.json"
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
t0 = time.time(); checks = []
PRINCIPLE_DIR = "docs/audit/evidence/session73/preregistration/"
LEDGER = "docs/audit/TASK3471_PLUS_PREREGISTRATION_LEDGER.json"


def check(name, ok, detail=None):
    checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()


# ============================================================================ 0. tree hygiene (T3472)
def s0():
    import check_tree
    tree = git("write-tree").stdout.strip() if TREE == "STAGED" else TREE
    rep = check_tree.check(ROOT, tree)
    hook = ROOT / "tools/hooks/pre-commit"; installed = ROOT / ".git/hooks/pre-commit"
    hook_ok = hook.exists() and "pax_global_header" in hook.read_text() and (hook.stat().st_mode & 0o111) != 0
    check("0 pax_global_header absent from the checked tree (%s) and the working tree, ignored; pre-commit hook present and installed" % TREE,
          rep["ok"] and hook_ok and installed.exists(), {"check_tree": rep, "hook_ok": hook_ok, "hook_installed": installed.exists()})
safe("0 tree hygiene", s0)


# ============================================================================ 1. evidence bundle (T3473): read first, FAIL not crash
def s1():
    p = AUD / "TASK3471_PLUS_EVIDENCE_BUNDLE.json"
    if not p.exists(): return check("1 evidence bundle present", False, {"missing": str(p.relative_to(ROOT))})
    B = json.loads(p.read_text())
    need = ["compile", "focused_maven", "p1_stack", "preregistration", "isolation_grep", "restored_evidence"]
    miss = [k for k in need if k not in B]
    bad = [f["path"] for f in B.get("files", []) if not (ROOT / f["path"]).exists() or sha(ROOT / f["path"]) != f["sha256"]]
    r71 = sum(1 for f in B.get("restored_evidence", {}).get("session71", []) if (ROOT / f).exists())
    r72 = sum(1 for f in B.get("restored_evidence", {}).get("session72", []) if (ROOT / f).exists())
    check("1 evidence bundle: compile / focused / stack logs inlined, pre-registration files, isolation grep, restored Session 71 (%d) + 72 (%d) evidence; listed file hashes match" % (r71, r72),
          not miss and not bad and r71 >= 15 and r72 >= 27, {"missing_keys": miss, "hash_mismatch": bad})
safe("1 evidence bundle", s1)


# ============================================================================ 2. comparator isolation
CMP = "TASK3131_PLUS_SM_COMPARATOR"
def s2():
    files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
    exempt = ("tools/session71/verify_session71.py", "tools/session72/verify_session72.py", "tools/session73/verify_session73.py")
    # the document writer names the comparator only as the pattern of the isolation-evidence git grep (it never opens the file): allowed iff every
    # line naming it is that grep
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore")
                     and not (f == "tools/session73/write_session73.py" and grep_only(f)))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c"]
    s73 = [f for f in files if re.search(r"Session73\w*\.java$", f) and "/test/" not in f]
    hard = sorted({(f, x) for f in s73 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("2 comparator isolation: only Session71StructGate.java names the comparator (verifiers exempt); no Session 73 main source contains a comparator witness literal",
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard, {"readers": readers, "hardcoded": hard, "scanned": len(files)})
safe("2 comparator isolation", s2)


# ============================================================================ 3. two-commit pre-registration (T3474)
def s3():
    led = json.loads((ROOT / LEDGER).read_text()); E = led["entries"]
    hashes = {e["id"]: (ROOT / e["file"]).exists() and sha(ROOT / e["file"]) == e["sha256"] for e in E}
    log = git("log", "--format=%H %s", "HEAD").stdout.split("\n")
    pre = [l.split()[0] for l in log if " prereg: Session 73" in l]
    det = {"hashes": hashes, "prereg_commit": pre}
    if len(pre) != 1: return check("3 pre-registration: exactly one prereg commit in history", False, det)
    c = pre[0]; touched = [x for x in git("show", "--name-only", "--format=", c).stdout.split("\n") if x]
    only = all(x.startswith(PRINCIPLE_DIR) or x == LEDGER for x in touched) and LEDGER in touched
    head = git("rev-parse", "HEAD").stdout.strip()
    anc = git("merge-base", "--is-ancestor", c, "HEAD").returncode == 0
    strict = head != c if TREE == "HEAD" else True          # in STAGED mode the result commit is not yet made; the staged tree is checked instead
    tree = git("write-tree").stdout.strip() if TREE == "STAGED" else TREE
    immut = all(git("rev-parse", "%s:%s" % (c, x)).stdout.strip() == git("rev-parse", "%s:%s" % (tree, x)).stdout.strip() for x in touched)
    import records73
    recs = json.loads((ROOT / "TASK3471_PLUS_TASK_RECORDS.json").read_text())["records"]
    led_h = {e["id"]: e["sha256"] for e in E}
    rh = all(p["sha256"] == led_h.get(p["id"]) and c.startswith(p["ancestor_commit"]) for r in recs for p in r.get("preregistration", []))
    used = sorted({p["id"] for r in recs for p in r.get("preregistration", [])})
    det.update({"touched": touched, "ancestor": anc, "strict": strict, "immutable": immut, "record_hashes_match": rh, "ids_used": used})
    check("3 pre-registration: %d ledger hashes match their files; commit %s touches only principle files + ledger, is an ancestor of HEAD%s; principle files unchanged in the "
          "checked tree; every selection record carries the ledger hash and the prereg commit" % (len(E), c[:8], " (strict)" if TREE == "HEAD" else ""),
          all(hashes.values()) and only and anc and strict and immut and rh and set(used) <= set(led_h), det)
safe("3 pre-registration", s3)


# ============================================================================ 4. task records + path tags (T3476, T3636)
def s4():
    import records73, records72
    d = json.loads((ROOT / "TASK3471_PLUS_TASK_RECORDS.json").read_text()); recs = d["records"]
    ok73 = records73.check(recs)
    d72 = json.loads((ROOT / "TASK3301_PLUS_TASK_RECORDS.json").read_text())
    bad72 = [r["task"] for r in d72["records"] if not records73.path_keyword_ok(r)] + \
            [t for t, p in records72.PATH_EXPLICIT.items() if next(r["path"] for r in d72["records"] if r["task"] == t) != p]
    from collections import Counter
    cnt = dict(Counter(r["status"] for r in recs))
    check("4 task records: T3471..T3640 exactly once, closed enum, NO_GO sub-labels, STRUCT tags, path tag = path keyword (Session 73 and repaired Session 72); SM NOT_DERIVED; gates 0/54",
          ok73 and not bad72 and d["SM"] == "NOT_DERIVED" and d["gates_passed"] == "0/54" and d["status_counts"] == cnt, {"counts": cnt, "s72_bad": bad72})
safe("4 task records", s4)


# ============================================================================ 5-6. independent checks
def run_py(n, f):
    r = subprocess.run([sys.executable, str(ROOT / "tools/session73" / f)], cwd=ROOT, capture_output=True, text=True, timeout=600)
    last = [l for l in r.stdout.split("\n") if l.strip()][-1:] or [""]
    try: okv = json.loads(last[0]).get("ok"); good = okv is True or (isinstance(okv, list) and okv and all(okv))
    except ValueError: good = "PASS" in last[0]
    check(n, r.returncode == 0 and good, {"tail": r.stdout.strip().split("\n")[-12:], "stderr": r.stderr[-500:]})
safe("5 check_pairs73", lambda: run_py("5 independent u(5) pair model: Peirce dims, stabilisers 12/16/11/7, mixed 7, PR-MIN 9 vs 13, triangle-free label graph", "check_pairs73.py"))
safe("6 check_signs73", lambda: run_py("6 sign / arithmetic checks: r range, mu^2 thresholds, Fourier + q-line, portal tie, moment portal, e8 arithmetic", "check_signs73.py"))


# ============================================================================ 7-8. typed graph re-propagation, STRUCT table, mutation tests (T3631-T3633)
def struct_eval(nodes, E, wit_of, cmp):
    from graph71 import Ev
    ev = Ev(nodes, set(E)); out = {}
    for p in ["P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"]:
        tier = "STRUCT73" if p in ("P1", "P7", "P8", "P9") else "STRUCT"; comps = {}; blocking = []; allg = True; onlyc = True
        for s in range(1, 12):
            i = "%s.%s.S%d" % (p, tier, s); st = ev.status(i); orb = any(nodes[x]["orbit"] for x in ev.cone(i))
            if st == 0: code = 1 if orb else 0
            elif st == 1: code = 2
            else:
                labels = {nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"}; code = 3 if labels else 4
            w = wit_of(p, s); cw = cmp.get("S%d" % s)
            cc = 0 if w in (None, "-") else 3 if cw is None else 1 if cw == w else 2
            good = code <= 1 and cc in (0, 1)
            if not good: allg = False; blocking.append("S%d" % s)
            if code >= 3 or cc >= 2: onlyc = False
            comps["S%d" % s] = (code, cc)
        out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if allg else "STRUCTURAL_SM_CONDITIONAL" if onlyc else "BLOCKED", "blocking": blocking, "comps": comps}
    return out
def comparator_witnesses():  # the only place this verifier reads the comparator (final evaluator)
    return json.loads((AUD / (CMP + ".json")).read_text())["struct_witnesses"]
def s7():
    G = json.loads((AUD / "TASK3471_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
    ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; au = {x for x in ext if nodes[x]["adoption"] != "NONE"}
    from graph71 import Ev
    STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
    eva, evx = Ev(nodes, au), Ev(nodes, set(ext))
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    ST = G["struct_table"]["states"]; wit = lambda st: (lambda p, s: ST[st][p]["components"]["S%d" % s]["witness"]); cmp = comparator_witnesses(); mism = []
    for state, E in (("author", au), ("all_extensions", set(ext))):
        r = struct_eval(nodes, E, wit(state), cmp)
        for p, v in r.items():
            j = ST[state][p]
            if v["outcome"] != j["outcome"] or v["blocking"] != j["blocking"] or any(v["comps"]["S%d" % s] != (j["components"]["S%d" % s]["code"], j["components"]["S%d" % s]["comparator"]) for s in range(1, 12)):
                mism.append((state, p))
    adopt = {x[2:]: nodes[x]["adoption"] for x in ext if x[2:].startswith(("X20", "X21"))}
    keep = {x[2:]: nodes[x]["adoption"] for x in ext if x[2:] in ("X1a", "X3", "X4")}
    author = {p: ST["author"][p]["outcome"] for p in ST["author"]}
    s73 = sum(1 for n in G["nodes"] if n.get("session") == 73)
    # path differentiation (F10): P7 vs P8/P9 S1 blockers
    fal = lambda p: any(nodes[b]["own_claim"] == "FALSIFIED" for b in evx.blockers("%s.STRUCT73.S1" % p)) or any(nodes[b]["own_claim"] == "FALSIFIED" for b in eva.blockers("%s.STRUCT73.S1" % p))
    pdiff = {"P7": fal("P7"), "P8": fal("P8"), "P9": fal("P9")}
    ok = (G["n_nodes"] == 691 and G["n_edges"] == 1200 and not G["violations"] and not diff and not mism and adopt and all(v == "NONE" for v in adopt.values())
          and keep == {"X1a": "PROVISIONAL", "X3": "PROVISIONAL", "X4": "ADOPTED"} and all(author[p] == "BLOCKED" for p in author) and pdiff == {"P7": False, "P8": True, "P9": True})
    check("7 typed graph v8 (691 nodes / 1200 edges / 0 violations, %d Session 73 nodes): independent re-propagation reproduces every node status; recomputed STRUCT table "
          "(tier STRUCT73) equals the Java table on all nine paths; X20.*/X21.* NONE; X1a/X3/X4 unchanged; all paths BLOCKED (author); P8/P9 S1 FALSIFIED-blocked, P7 not" % s73,
          ok, {"status_diffs": diff[:10], "struct_mismatch": mism, "adoption": adopt, "kept": keep, "author": author, "path_falsified_S1": pdiff})
    r_t = struct_eval(nodes, set(ext), lambda p, s: "su3:8,su2:2,u1:1" if s == 1 and p == "P7" else wit("all_extensions")(p, s), cmp)
    r_e = struct_eval(nodes, set(ext), wit("all_extensions"), {})
    m_ok = r_t["P7"]["comps"]["S1"][1] == 2 and "S1" in r_t["P7"]["blocking"] and r_t["P7"]["outcome"] == "BLOCKED" and all(v["outcome"] != "STRUCTURAL_SM_DERIVED" for v in r_e.values())
    check("8 gate mutation tests: tampered P7 S1 witness -> comparator code 2, S1 blocks; empty comparator -> no path DERIVED", m_ok, {"tampered_P7": r_t["P7"]["comps"]["S1"]})
safe("7 typed graph / 8 mutation", s7)


# ============================================================================ 9. P1 stack (T3479)
def s9():
    cache = EV / "p1_stack_cache"; man = cache / "manifest.tsv"; prof = cache / "profile.tsv"
    if not man.exists() or not prof.exists(): return check("9 P1 stack manifest + profile present", False, {"missing": str(man.relative_to(ROOT))})
    rows = [l.split("\t") for l in man.read_text().split("\n") if l and not l.startswith("#")]
    P = {(p[0], p[1]): (p[7], p[8]) for p in (l.split("\t") for l in prof.read_text().split("\n") if l and not l.startswith("#"))}
    st = {}; hok = []
    for c in rows:
        op, inp, h = c[0], c[1], c[2]; status, rep = P.get((op, inp), ("?", "?"))
        key = op + "__" + re.sub(r"[\[\] ]", "", inp).replace("/", "_").replace(",", "_"); f = cache / (key + ".tsv")
        hok.append(f.exists() and sha(f) == h); st["%s %s" % (op, inp)] = (status, rep)
    s72 = [k for k, v in st.items() if not k.split()[0].endswith("73")]
    new = [k for k in st if k.split()[0].endswith("73")]
    ok = rows and all(hok) and all(v[0] == "OK" for v in st.values()) and all(st[k][1] == "REPRODUCED" for k in s72) and len(new) == 7
    check("9 P1 stack: %d entries OK, cache hashes match the manifest, the %d Session 72 entries REPRODUCED, 7 new Session 73 entries" % (len(rows), len(s72)), ok, {"status": st, "hash_ok": hok})
safe("9 P1 stack", s9)


# ============================================================================ 10. catalogue + registration
def s10():
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")
    ops = [l.split("\t")[1] if "\t" in l else l for l in cat if l.strip()]
    c73 = sorted({x for l in cat for x in re.findall(r"CCDRFinitePath\.[\w-]+-73", l)})
    reg = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession73Operations.java").read_text()
    r73 = sorted({"CCDRFinitePath." + x for x in re.findall(r'"([\w-]+-73)"', reg)})
    led = json.loads((ROOT / LEDGER).read_text())["entries"]
    lops = sorted({e["operation"] for e in led})
    ok = len(c73) == 20 and c73 == r73 and all(o in c73 for o in lops)
    check("10 catalogue: twenty CCDRFinitePath.*-73 operations in concrete-catalog.tsv, identical to the registration class; every ledger operation registered",
          ok, {"catalog73": c73, "registered73": r73, "ledger_ops": lops, "catalog_lines": len(ops)})
safe("10 catalogue", s10)


n_pass = sum(c["pass"] for c in checks)
summary = {"session": 73, "verifier": "tools/session73/verify_session73.py", "tree": TREE, "checks": checks, "passed": n_pass, "total": len(checks),
           "seconds": round(time.time() - t0, 1), "never_calls_java": True}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str) + "\n")
print("SUMMARY %d/%d PASS in %.1f s" % (n_pass, len(checks), time.time() - t0))
sys.exit(0 if n_pass == len(checks) else 1)
