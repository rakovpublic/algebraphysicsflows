#!/usr/bin/env python3
"""Session 74 (T3641-T3810) independent verifier (run once).

Pure Python; never calls Java. Reads the evidence bundle first (docs/audit/TASK3641_PLUS_EVIDENCE_BUNDLE.json) and FAILS (never crashes) on missing
evidence. Checks: delivery hygiene (pax_global_header, .gitattributes, 100755 modes), evidence bundle, comparator isolation + forbidden literals,
the gated commit order (Block B commit before the prereg commit, no Block C-G source in it), the pre-registration (ledger hashes, prereg commit touches
only principle files + ledger, ancestry, immutability, record hashes), the Session 73 ancestry after the upstream squash, task records, the
independent Python checks (spinor cone / spectral triple), re-propagation of the Java typed graph v9 with the STRUCT table recomputed (tier STRUCT74)
plus mutation tests, the statistics exclusion (no STRUCT74 closure reaches an excluded Session 73 node), the P1 stack manifest, and the catalogue.

Usage: python3 tools/session74/verify_session74.py [--out FILE] [--tree STAGED|HEAD|<treeish>] [--bundle session74.bundle]
"""
import hashlib, json, re, subprocess, sys, time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session72", "tools/session73", "tools/session74"): sys.path.insert(0, str(ROOT / d))
AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session74"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session74.json"
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
BUNDLE = sys.argv[sys.argv.index("--bundle") + 1] if "--bundle" in sys.argv else None
t0 = time.time(); checks = []
PRINCIPLE_DIR = "docs/audit/evidence/session74/preregistration/"
LEDGER = "docs/audit/TASK3641_PLUS_PREREGISTRATION_LEDGER.json"
BASE = "f2a210e"; BLOCKB = "5878683b"; PREREG = "5f3898e7"
LATE = ["Session74Cone", "Session74Spectral", "Session74Families", "Session74P1", "Session74TypedGraph", "Session74StructGate"]
EXCL = ["SHARED.sh_i3_73", "SHARED.sh_c73", "SHARED.sh_mu2_73", "SHARED.sh_orientation73", "SHARED.dt_trilinear73", "SHARED.higgs_lepton73"]


def check(name, ok, detail=None):
    checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def tree_id(): return git("write-tree").stdout.strip() if TREE == "STAGED" else TREE


# ============================================================================ 0. delivery hygiene (Block A)
def s0():
    import check_tree
    t = tree_id(); rep = check_tree.check(ROOT, t)
    ls = {l.split("\t")[1]: l.split()[0] for l in git("ls-tree", "-r", t).stdout.split("\n") if "\t" in l}
    exe = [f for f in ls if f == "tools/hooks/pre-commit" or re.match(r"tools/session7[34]/.*\.(py|sh)$", f)]
    bad_mode = sorted(f for f in exe if ls[f] != "100755")
    attrs = ".gitattributes" in ls
    hook_inst = (ROOT / ".git/hooks/pre-commit").exists()
    bundle = None
    if BUNDLE:
        b = subprocess.run(["git", "bundle", "verify", BUNDLE], cwd=ROOT, capture_output=True, text=True)
        heads = subprocess.run(["git", "bundle", "list-heads", BUNDLE], cwd=ROOT, capture_output=True, text=True).stdout.split()
        tip = heads[0] if heads else ""
        pax_b = "pax_global_header" in git("ls-tree", "-r", "--name-only", tip).stdout.split("\n") if tip else True
        bundle = {"verify_rc": b.returncode, "heads": heads, "pax_in_tip": pax_b}
    ok = rep["ok"] and not bad_mode and attrs and hook_inst and len(exe) >= 10 and (bundle is None or (bundle["verify_rc"] == 0 and not bundle["pax_in_tip"]))
    check("0 hygiene: pax_global_header absent (tree %s, worktree%s), ignored; .gitattributes tracked; %d hook/tool scripts 100755; hook installed" % (TREE, ", bundle" if BUNDLE else "", len(exe)),
          ok, {"check_tree": rep, "bad_mode": bad_mode, "gitattributes": attrs, "hook_installed": hook_inst, "bundle": bundle})
safe("0 hygiene", s0)


# ============================================================================ 1. evidence bundle: read first, FAIL not crash
def s1():
    p = AUD / "TASK3641_PLUS_EVIDENCE_BUNDLE.json"
    if not p.exists(): return check("1 evidence bundle present", False, {"missing": str(p.relative_to(ROOT))})
    B = json.loads(p.read_text())
    need = ["baseline", "compile", "focused_maven", "p1_stack", "python_checks", "typed_graph_export", "preregistration", "isolation_grep"]
    miss = [k for k in need if k not in B]
    files = ["baseline_compile.meta", "baseline_verify73.meta", "baseline_focused.meta", "compile_official.meta", "focused_maven.meta", "focused_maven.log.txt",
             "p1_stack_run.meta", "p1_stack.log.txt", "typed_graph_export.meta", "check_spinor74.json", "check_spectral74.json"]
    absent = [f for f in files if not (EV / f).exists()]
    bad = [f["path"] for f in B.get("files", []) if not (ROOT / f["path"]).exists() or sha(ROOT / f["path"]) != f["sha256"]]
    metas = {k: B.get(k, {}).get("meta", {}).get("exit") for k in ("compile", "focused_maven", "p1_stack")}
    check("1 evidence bundle: baseline / compile / focused / stack / python checks / graph export / prereg / isolation grep present; %d evidence files present; listed hashes match; exits %s" % (len(files) - len(absent), metas),
          not miss and not absent and not bad and all(v == "0" for v in metas.values()), {"missing_keys": miss, "absent": absent, "hash_mismatch": bad, "exits": metas})
safe("1 evidence bundle", s1)


# ============================================================================ 2. comparator isolation + forbidden literals
CMP = "TASK3131_PLUS_SM_COMPARATOR"
def s2():
    files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
    exempt = tuple("tools/session%d/verify_session%d.py" % (k, k) for k in (71, 72, 73, 74))
    def grep_only(f): return all("git" in l and "grep" in l for l in (ROOT / f).read_text(errors="ignore").split("\n") if CMP in l)
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore")
                     and not (re.match(r"tools/session7[34]/write_session7[34]\.py$", f) and grep_only(f)))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c"]
    s74 = [f for f in files if re.search(r"Session74\w*\.java$", f) and "/test/" not in f]
    hard = sorted({(f, x) for f in s74 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("2 comparator isolation: only Session71StructGate.java names the comparator; no forbidden SM literal in the %d Session 74 main sources" % len(s74),
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard and len(s74) >= 7, {"readers": readers, "hardcoded": hard, "s74_main": s74})
safe("2 comparator isolation", s2)


# ============================================================================ 3. gated commit order + pre-registration
def s3():
    led = json.loads((ROOT / LEDGER).read_text()); E = led["entries"]
    hashes = {e["id"]: (ROOT / e["file"]).exists() and sha(ROOT / e["file"]) == e["sha256"] for e in E}
    c = git("rev-parse", PREREG).stdout.strip(); b = git("rev-parse", BLOCKB).stdout.strip(); base = git("rev-parse", BASE).stdout.strip()
    touched = [x for x in git("show", "--name-only", "--format=", c).stdout.split("\n") if x]
    only = all(x.startswith(PRINCIPLE_DIR) or x == LEDGER for x in touched) and LEDGER in touched
    parent_ok = git("rev-parse", c + "^").stdout.strip() == b and git("rev-parse", b + "^").stdout.strip() == base
    anc = git("merge-base", "--is-ancestor", c, "HEAD").returncode == 0
    bfiles = [x for x in git("show", "--name-only", "--format=", b).stdout.split("\n") if x]
    late_in_b = [x for x in bfiles if any(n in x for n in LATE)]
    t = tree_id()
    immut = all(git("rev-parse", "%s:%s" % (c, x)).stdout.strip() == git("rev-parse", "%s:%s" % (t, x)).stdout.strip() for x in touched)
    recs = json.loads((ROOT / "TASK3641_PLUS_TASK_RECORDS.json").read_text())["records"]
    led_h = {e["id"]: e["sha256"] for e in E}
    rh = all(p["sha256"] == led_h.get(p["id"]) and c.startswith(p["ancestor_commit"]) for r in recs for p in r.get("preregistration", []))
    used = sorted({p["id"] for r in recs for p in r.get("preregistration", [])})
    det = {"hashes": hashes, "touched": touched, "parents_ok": parent_ok, "ancestor": anc, "late_sources_in_blockB": late_in_b, "immutable": immut, "record_hashes_match": rh, "ids_used": used}
    check("3 gated order + pre-registration: f2a210e -> %s (Block B, no Block C-G source) -> %s (principle files + ledger only) is an ancestor of HEAD; %d ledger hashes match; "
          "principle files unchanged; every selection record carries the ledger hash" % (b[:8], c[:8], len(E)),
          all(hashes.values()) and len(E) == 6 and only and parent_ok and anc and not late_in_b and immut and rh and set(used) == set(led_h), det)
safe("3 pre-registration", s3)


# ============================================================================ 4. Session 73 ancestry after the upstream squash
def s4():
    # the Session 73 prereg commit 642d0f2f is not in the delivered history (upstream squashed it into c563872 / f2a210e)
    present = git("cat-file", "-e", "642d0f2fedf2f67d6a2ad6b4d35a50bd8a1070df^{commit}").returncode == 0
    anc = present and git("merge-base", "--is-ancestor", "642d0f2fedf2f67d6a2ad6b4d35a50bd8a1070df", "HEAD").returncode == 0
    led73 = json.loads((AUD / "TASK3471_PLUS_PREREGISTRATION_LEDGER.json").read_text())["entries"]
    h73 = all((ROOT / e["file"]).exists() and sha(ROOT / e["file"]) == e["sha256"] for e in led73)
    status = "ANCESTRY_VERIFIED" if anc else "ANCESTRY_UNVERIFIABLE_AFTER_SQUASH"
    rep = (AUD / "TASK3641_PLUS_BASELINE.json").read_text() if (AUD / "TASK3641_PLUS_BASELINE.json").exists() else ""
    check("4 Session 73 pre-registration: ledger file hashes still match (%d); commit ancestry %s (reported, not claimed)" % (len(led73), status), h73, {"status": status, "commit_present": present})
safe("4 s73 ancestry", s4)


# ============================================================================ 5. task records
def s5():
    import records74
    d = json.loads((ROOT / "TASK3641_PLUS_TASK_RECORDS.json").read_text()); recs = d["records"]
    ok = records74.check(recs) is not False
    tasks = [r["task"] for r in recs]
    from collections import Counter
    cnt = dict(Counter(r["status"] for r in recs))
    rng = tasks == ["T%d" % i for i in range(3641, 3811)]
    stats_ok = all(r["statistics"] in records74.STATS for r in recs)
    nf = "FALSIFIED" not in cnt
    check("5 task records: T3641..T3810 exactly once in order (170), closed enum, NO_GO sub-labels, statistics tags; SM NOT_DERIVED; gates 0/54; no FALSIFIED; next T3811",
          ok and rng and stats_ok and nf and d["SM"] == "NOT_DERIVED" and d["gates_passed"] == "0/54" and d["status_counts"] == cnt and d["next_task"] == "T3811", {"counts": cnt})
safe("5 task records", s5)


# ============================================================================ 6-7. independent Python checks
def run_py(n, f):
    r = subprocess.run([sys.executable, str(ROOT / "tools/session74" / f)], cwd=ROOT, capture_output=True, text=True, timeout=600)
    try: good = json.loads(r.stdout).get("pass") is True
    except ValueError: good = False
    check(n, r.returncode == 0 and good, {"tail": r.stdout.strip().split("\n")[-8:], "stderr": r.stderr[-500:]})
safe("6 check_spinor74", lambda: run_py("6 independent Fock model: pure-spinor cone 11, line criterion, Gr(2,5), point+line stabiliser 12 (k 13), P^4 and P^3 cone-plane families", "check_spinor74.py"))
safe("7 check_spectral74", lambda: run_py("7 statistics-consistent triple: WW / WWW invariants 0, chi of slabs 0, Regge cosh, norm equation over Q(i) vs Q(i, sqrt 3)", "check_spectral74.py"))


# ============================================================================ 8-9. typed graph v9 re-propagation, STRUCT table, mutation tests, statistics leaks
def struct_eval(nodes, E, wit_of, cmp):
    from graph71 import Ev
    ev = Ev(nodes, set(E)); out = {}
    for p in ["P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"]:
        tier = "STRUCT74" if p in ("P1", "P7", "P8", "P9") else "STRUCT"; comps = {}; blocking = []; allg = True; onlyc = True
        for s in range(1, 12):
            i = "%s.%s.S%d" % (p, tier, s); st = ev.status(i); orb = any(nodes[x]["orbit"] for x in ev.cone(i))
            if st == 0: code = 1 if orb else 0
            elif st == 1: code = 2
            else:
                labels = {nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"}; code = 3 if labels else 4
            w = wit_of(p, s); cw = cmp.get("S%d" % s)
            cc = 0 if w in (None, "-") else 3 if cw is None else 1 if cw == w else 2
            if not (code <= 1 and cc in (0, 1)): allg = False; blocking.append("S%d" % s)
            if code >= 3 or cc >= 2: onlyc = False
            comps["S%d" % s] = (code, cc)
        out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if allg else "STRUCTURAL_SM_CONDITIONAL" if onlyc else "BLOCKED", "blocking": blocking, "comps": comps}
    return out
def comparator_witnesses():  # the only place this verifier reads the comparator (final evaluator)
    return json.loads((AUD / (CMP + ".json")).read_text())["struct_witnesses"]
def closure(nodes, i):
    out, todo = set(), [i]
    while todo:
        x = todo.pop()
        if x in out or x not in nodes: continue
        out.add(x); n = nodes[x]; todo += n["all_of"] + [d for alt in n["any_of"] for d in alt]
    return out
def s8():
    G = json.loads((AUD / "TASK3641_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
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
    new = {x[2:]: nodes[x]["adoption"] for x in ext if x[2:].startswith(("X22", "X23", "X24"))}
    keep = {x[2:]: nodes[x]["adoption"] for x in ext if x[2:] in ("X1a", "X3", "X4")}
    author = {p: ST["author"][p]["outcome"] for p in ST["author"]}
    # S73 statuses unchanged against the Session 73 export
    G73 = json.loads((AUD / "TASK3471_PLUS_TYPED_GRAPH.json").read_text()); n73 = {n["id"]: n for n in G73["nodes"]}
    changed73 = [i for i in n73 if i not in nodes or nodes[i]["status_author"] != n73[i]["status_author"]]
    # path differentiation: only P7 S1 conditional in the all-extensions state
    s1x = {p: ST["all_extensions"][p]["components"]["S1"]["code"] for p in ("P7", "P8", "P9")}
    s74 = sum(1 for n in G["nodes"] if n.get("session") == 74)
    ok = (G["n_nodes"] == 783 and G["n_edges"] == 1432 and not G["violations"] and not diff and not mism and new and all(v == "NONE" for v in new.values())
          and keep == {"X1a": "PROVISIONAL", "X3": "PROVISIONAL", "X4": "ADOPTED"} and all(author[p] == "BLOCKED" for p in author) and not changed73 and s1x["P7"] == 2 and s1x["P8"] >= 3 and s1x["P9"] >= 3)
    check("8 typed graph v9 (783 / 1432 / 0 violations, %d Session 74 nodes): re-propagation reproduces every status; Session 73 statuses unchanged; STRUCT table (tier STRUCT74) equals the Java "
          "table; X22-X24 NONE; X1a/X3/X4 unchanged; all BLOCKED (author); all-extensions S1 conditional on P7 only" % s74,
          ok, {"status_diffs": diff[:10], "struct_mismatch": mism, "new_ext": new, "kept": keep, "author": author, "changed73": changed73[:10], "S1_all_ext_codes": s1x})
    r_t = struct_eval(nodes, set(ext), lambda p, s: "su3:8,su2:2,u1:1" if s == 1 and p == "P7" else wit("all_extensions")(p, s), cmp)
    r_e = struct_eval(nodes, set(ext), wit("all_extensions"), {})
    m_ok = r_t["P7"]["comps"]["S1"][1] == 2 and "S1" in r_t["P7"]["blocking"] and r_t["P7"]["outcome"] == "BLOCKED" and all(v["outcome"] != "STRUCTURAL_SM_DERIVED" for v in r_e.values())
    leaks = sorted(i for i, n in nodes.items() if n["kind"] == "STRUCT74" and closure(nodes, i) & set(EXCL))
    present = [x for x in EXCL if x in nodes]
    check("9 mutation tests (tampered P7 S1 witness blocks; empty comparator -> no DERIVED) and statistics exclusion: %d excluded Session 73 nodes kept, %d STRUCT74 leaks" % (len(present), len(leaks)),
          m_ok and not leaks and len(present) == len(EXCL), {"tampered_P7": r_t["P7"]["comps"]["S1"], "leaks": leaks, "present": present})
safe("8 typed graph / 9 mutation + statistics", s8)


# ============================================================================ 10. P1 stack
def s10():
    cache = EV / "p1_stack_cache"; man = cache / "manifest.tsv"; prof = cache / "profile.tsv"
    if not man.exists() or not prof.exists(): return check("10 P1 stack manifest + profile present", False, {"missing": str(man.relative_to(ROOT))})
    rows = [l.split("\t") for l in man.read_text().split("\n") if l and not l.startswith("#")]
    P = {(p[0], p[1]): (p[7], p[8] if len(p) > 8 else "?") for p in (l.split("\t") for l in prof.read_text().split("\n") if l and not l.startswith("#"))}
    st = {}; hok = []
    for c in rows:
        op, inp, h = c[0], c[1], c[2]; status, rep = P.get((op, inp), ("?", "?"))
        key = op + "__" + re.sub(r"[\[\] ]", "", inp).replace("/", "_").replace(",", "_"); f = cache / (key + ".tsv")
        hok.append(f.exists() and sha(f) == h); st["%s %s" % (op, inp)] = (status, rep)
    old = [k for k in st if not k.split()[0].endswith("74")]; new = [k for k in st if k.split()[0].endswith("74")]
    ok = rows and all(hok) and all(v[0] == "OK" for v in st.values()) and all(st[k][1] == "REPRODUCED" for k in old) and len(new) == 2
    check("10 P1 stack: %d entries OK, cache hashes match the manifest, %d earlier entries REPRODUCED, 2 new Session 74 entries" % (len(rows), len(old)), ok, {"status": st, "hash_ok": hok})
safe("10 P1 stack", s10)


# ============================================================================ 11. catalogue + registration
def s11():
    cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")
    c74 = sorted({x for l in cat for x in re.findall(r"CCDRFinitePath\.[\w-]+-74", l)})
    reg = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession74Operations.java").read_text()
    r74 = sorted({"CCDRFinitePath." + x for x in re.findall(r'"([\w-]+-74)"', reg)})
    tsv = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session74/ops74.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
    lops = sorted({e["operation"] for e in json.loads((ROOT / LEDGER).read_text())["entries"]})
    n = len([l for l in cat[1:] if l.strip() and not l.startswith("#")])
    ok = len(c74) == 22 and c74 == r74 == tsv and all(o in c74 for o in lops) and n == 4202
    check("11 catalogue: 22 CCDRFinitePath.*-74 operations identical in concrete-catalog.tsv, registration class and ops74.tsv; ledger operations registered; %d catalogue rows" % n,
          ok, {"catalog74": c74, "registered74": r74, "ledger_ops": lops, "rows": n})
safe("11 catalogue", s11)


n_pass = sum(c["pass"] for c in checks)
summary = {"session": 74, "verifier": "tools/session74/verify_session74.py", "tree": TREE, "bundle": BUNDLE, "checks": checks, "passed": n_pass, "total": len(checks),
           "seconds": round(time.time() - t0, 1), "never_calls_java": True}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str) + "\n")
print("SUMMARY %d/%d PASS in %.1f s" % (n_pass, len(checks), time.time() - t0))
sys.exit(0 if n_pass == len(checks) else 1)
