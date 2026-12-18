#!/usr/bin/env python3
"""Session 84 verifier (T5499-T5502). Checks the committed deliverables against prompt sections 0.3, 0.4, 6.3, 7 and T5499, then runs mutation tests:
each mutation tampers with an in-memory copy of an artifact and must be detected by the same check. Usage: verify_session84.py [--bundle PATH].
Writes docs/audit/evidence/session84/verify_session84.json."""
import copy, hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session84"; AUD = ROOT / "docs/audit"; PRE = EV / "preregistration"
PREREG = "76853866de45fafcc7080f30f8a2368e819e7319"
VOC = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
STARS = set(range(5356, 5366)) | set(range(5381, 5385)) | set(range(5396, 5406)) | set(range(5426, 5436)) | set(range(5456, 5460)) | set(range(5476, 5482))
REQ = ["SESSION84_REPORT_T5341_PLUS.md", "SESSION84_HANDOFF.md", "docs/prompts/SESSION84_PROMPT_T5341-T5510.md", "docs/audit/AUTHOR_DECISIONS_S84.json", "docs/audit/SST84_RESIDUE_REDUCTION_THEOREM.md",
       "docs/audit/SST83_STRUCTURAL_SM_THEOREM.md", "docs/audit/COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md", "docs/audit/ERRATA_S83_IN_S84.md", "docs/audit/STREAM_A_SELECTION_S84.md",
       "docs/audit/STREAM_B_FAMILY_S84.md", "docs/audit/STREAM_C_FIELDS_S84.md", "docs/audit/STREAM_D_DSTRAT_S84.md"] + ["docs/audit/TASK5341_PLUS_%s.json" % n for n in
       ("PREREGISTRATION_LEDGER", "I84_INVENTORY", "RESIDUES", "UNIVERSES", "FAMILY_CENSUS", "DSTRAT", "TYPED_GRAPH", "STRUCT84_MATRIX", "VERIFICATION_SUMMARY", "TASK_RECORDS")] + \
      ["tools/session84/check_independent84.py", "tools/session84/verify_session84.py", "tools/session84/reproduce84.sh", "tools/session84/write_session84.py", "tools/session84/records84.py",
       "docs/audit/evidence/session84/OPS_ROWS_S84.json", "docs/audit/evidence/session84/check_independent84.json", "groupimp/src/test/java/mathematics/jordan/Session84CriticalDerivationTest.java"]
PROD = sorted((ROOT / "groupimp/src/main/java/mathematics").rglob("Session84*.java")) + [ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession84Operations.java"]
def jl(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
checks = []
def rec(name, ok, d=None): checks.append({"check": name, "pass": bool(ok), "detail": d}); print(("PASS " if ok else "FAIL ") + name)
LABELS = re.compile(r"^(DERIVED_OVER\[I84\]|NO_GO_SCOPED\[(U83|U84-[A-Z0-9-]+)\]|BLOCKED_WITH_EXACT_REASON)$")

# ---------------------------------------------------------------- check functions (pure; reused by the mutation tests)
def chk_records(R):
    rs = R["records"]; ids = sorted(r["task"] for r in rs); bad = [r["task"] for r in rs if r["verdict"] not in VOC]
    star_pp = [r["task"] for r in rs if r["star"] and r["verdict"] == "PARTIALLY_PROVEN"]; star_set = {r["task"] for r in rs if r["star"]}
    ng = [r["task"] for r in rs if r["verdict"] == "NO_GO_SCOPED" and not re.search(r"\[(U83|U84-[A-Z0-9-]+)\]", r["evidence"])]
    return ids == list(range(5341, 5511)) and not bad and not star_pp and star_set == STARS and not ng, {"n": len(rs), "bad": bad, "star_pp": star_pp, "unscoped_nogo": ng}
def chk_graph(G):
    ids = {n["id"] for n in G["nodes"]}; dangling = [n["id"] for n in G["nodes"] for d in n["all_of"] + [y for a in n["any_of"] for y in a] if d not in ids]
    s84 = [n for n in G["nodes"] if n["session"] == 84]; ngate = [n["id"] for n in s84 if n["kind"] == "N_GATE" or n["id"].startswith("N.")]
    return (G["version"] in (19, "v19") and not G["violations"] and not dangling and G["regression"][:6] == [0] * 6 and len(G["nodes"]) == G["n_nodes"] and not ngate and len(s84) > 0,
            {"violations": G["violations"], "dangling": dangling[:3], "regression": G["regression"], "nodes": len(G["nodes"]), "s84": len(s84), "version": G["version"]})
def chk_ledger(L):
    s, f, g, a = set(L["sel"]), set(L["fam"]), set(L["lambda_gen"]), set(L["lambda_all"]); V = L["verdicts"]
    bad = [k for k, v in V.items() if not LABELS.match(v["verdict"])]; i84nogo = [k for k, v in V.items() if v["verdict"] == "NO_GO_SCOPED[I84]"]
    r84 = set(L["r84_atoms"]); der = set(L["derived_over_i84"])
    return (not (s & f or s & g or f & g) and (s | f | g) == a and set(V) == g and "X.A3.P7" in s and "X.P_KN_DEG.P7" in s and f == {"X.MULT_F_3.P7"} and not bad and not i84nogo
            and r84 == {k for k, v in V.items() if not v["verdict"].startswith("DERIVED")} and der == g - r84), {"sel": len(s), "fam": len(f), "gen": len(g), "all": len(a), "bad": bad, "r84": len(r84)}
def chk_adoption(G):
    new = [e for e, r in G["premise_classes"].items() if r.get("session84_entry")]
    return new == ["X.P_KN_DEG.P7"] and G["premise_classes"]["X.P_KN_DEG.P7"]["class"] == "TARGET_SHAPED" and not [e for e in new if e in G["author_enabled"]], {"new": new}
def chk_matrix(M):
    cols = ["author", "all_extensions", "lambda_gen_minus", "plus_sel", "plus_fam", "plus_sel_fam", "I84", "I84_plus_R84"]
    bad = [(p, c, k) for p, comp in M["matrix"].items() for c, r in comp.items() for k in cols if not isinstance(r.get(k), str)]
    g = M["matrix"]["P7"]["GATE"]; want = ["BLOCKED", "CONDITIONAL", "BLOCKED", "BLOCKED", "BLOCKED", "CONDITIONAL", "BLOCKED", "CONDITIONAL"]
    return M["columns"] == cols and not bad and [g[c] for c in cols] == want, {"bad": bad[:3], "gate": [g.get(c) for c in cols]}
def chk_census(C, names):
    E = C["entries"]; eq3 = [e["index"] for e in E if e["equals_3"]]; car = [e for e in E if e["carrier"]]; rem = [e["index"] for e in E if not e["defined"]]
    return ([e["name"] for e in E] == names and eq3 == list(range(7)) and not car and rem == [11, 12] and all(e["verdict"] == "NUMERICAL_COINCIDENCE" for e in E if e["equals_3"])
            and C["frozen_before_comparison"] and C["summary"]["hash_unchanged"]), {"eq3": eq3, "carriers": len(car), "removed": rem}
def chk_residues(X):
    pm = X["package_to_entailed_atom"]; none = [i for i, p in enumerate(pm) if p["entails_SEL_member"] == "NONE" or p["entails_FAM_member"] == "NONE"]
    c = X["count"]; return (len(pm) == X["entailment"]["v19_extension"]["members"] and not none and X["entailment"]["v18"]["sel"] == "60/60" and X["entailment"]["v18"]["fam"] == "60/60"
            and c["ledger_level"]["classes"] == 2 and c["s83"]["blocked"] == 12 and "FLAG_LEVEL" in X["class_verdicts"]["[FAM]"]), {"packages": len(pm), "unmapped": none[:3]}
def chk_ad(A):
    d = {x["id"]: x["decision_verbatim"] for x in A["decisions"]}
    return set(d) == {"AD-%d" % i for i in range(46, 52)} and "NOT YET" in d["AD-51"] and "NOT YET" in d["AD-47"], None
def chk_report(txt):
    need = ("SM NOT_DERIVED", "0/54 N-gates", "AD-51 NOT YET", "T5511", "NOT_RUN_RESOURCE_LIMIT", "CI_NOT_RUN", "FLAG_LEVEL", "SST-84")
    tables = all(("## Table %d." % i) in txt for i in range(1, 26)); tasks = all(("T%d" % t) in txt for t in range(5341, 5511))
    return all(s in txt for s in need) and tables and tasks and "SM DERIVED" not in txt and not re.search(r"derives? the physical", txt), {"tables": tables, "tasks": tasks}
def chk_extremal(O):
    r = [x for x in O["extremal-84"]["1"]["rows"] if x[0] == "25365"]; return len(r) == 8 and all(x[8] == "1" for x in r), {"principles": len(r)}

# ---------------------------------------------------------------- run
miss = [p for p in REQ if not (ROOT / p).exists()]; rec("required files present (%d)" % len(REQ), not miss, miss)
R = jl("docs/audit/TASK5341_PLUS_TASK_RECORDS.json"); G = jl("docs/audit/TASK5341_PLUS_TYPED_GRAPH.json"); L = G["ledger"]; M = jl("docs/audit/TASK5341_PLUS_STRUCT84_MATRIX.json")
C = jl("docs/audit/TASK5341_PLUS_FAMILY_CENSUS.json"); X = jl("docs/audit/TASK5341_PLUS_RESIDUES.json"); A = jl("docs/audit/AUTHOR_DECISIONS_S84.json")
REP = (ROOT / "SESSION84_REPORT_T5341_PLUS.md").read_text(encoding="utf-8"); O = jl("docs/audit/evidence/session84/OPS_ROWS_S84.json")["ops"]
NAMES = json.loads((PRE / "PR-NUM-4.json").read_text())["entries"]
for name, fn, obj in [("170 task records once each, vocabulary, 44 stars, no starred PARTIALLY_PROVEN, NO_GO scoped", chk_records, R),
                      ("typed graph v19: 0 violations, no dangling edge, regression clean, no Session 84 N-gate", chk_graph, G),
                      ("ledger partition [SEL] | [FAM] | Lambda_gen, residue labels, no I84-wide NO_GO", chk_ledger, L), ("P_KN_DEG TARGET_SHAPED, not adopted (AD-51)", chk_adoption, G),
                      ("STRUCT84 matrix: 8 columns, one status per cell, gate statuses", chk_matrix, M), ("residues: package-to-entailed-atom mapping, v18 60/60, FLAG_LEVEL", chk_residues, X),
                      ("AD-46..AD-51 present, AD-47 and AD-51 NOT YET", chk_ad, A), ("report: 25 tables, 170 tasks, top line, non-claims", chk_report, REP),
                      ("extremal selections recorded before the A3 join (8/8 sha flags)", chk_extremal, O)]:
    ok, d = fn(obj); rec(name, ok, d)
ok, d = chk_census(C, NAMES); rec("census: 14 PR-NUM-4 entries in frozen order, entries 0-6 equal 3, 0 carriers, 2 removed, frozen before comparison", ok, d)
PA = json.loads((PRE / "PR-A84.json").read_text())["git"]; PI = json.loads((PRE / "PR-I84.json").read_text())
rec("GIT norm, linearisation and compact form frozen (PR-A84)", all(k in PA for k in ("cocharacter_norm", "linearisation", "compact_form")))
rec("finite universes and bounds frozen (PR-I84)", bool(PI.get("finite_universes")) and PI.get("bounds") is not None)
pre_files = subprocess.run(["git", "ls-tree", "-r", "--name-only", PREREG, "docs/audit/evidence/session84/preregistration"], cwd=ROOT, capture_output=True, text=True).stdout.split()
rec("9 preregistration registers committed in S84-PREREG", len(pre_files) == 9, pre_files)
anc = subprocess.run(["git", "merge-base", "--is-ancestor", PREREG, "HEAD"], cwd=ROOT).returncode == 0; rec("preregistration %s is an ancestor of HEAD" % PREREG[:8], anc)
PF = json.loads((PRE / "PREFLIGHT_S84.json").read_text())["s83_sources"]; s83doc = "docs/audit/SST83_STRUCTURAL_SM_THEOREM.md"
rec("SST83 document restored, hash equals the S83 source", hashlib.sha256((ROOT / s83doc).read_bytes()).hexdigest() == PF[s83doc])
brief = (ROOT / "docs/audit/COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md").read_text(encoding="utf-8"); rec("no claim that S84 derives the physical k -> k-1 mechanism", "does **not** derive" in brief)
pat = {"SM_matrix": re.compile(r"Sigma_SM\s*=|SIGMA_SM\s*=\s*\{|\"SU\(3\)xSU\(2\)xU\(1\)\""), "family_target_3": re.compile(r"(nFam|families|familyCount|mFam)\s*==\s*3"),
       "fold_dictionary": re.compile(r"FOLD_TO_A0|foldDictionary\s*=|Map<[^>]*Fold[^>]*,\s*[^>]*A0"), "assumed_A3": re.compile(r"assumeA3\s*=\s*true|A3_ASSUMED"),
       "literal_census_3": re.compile(r"new long\[\]\{\s*3\s*,"), "expected_output": re.compile(r"EXPECTED_|expectedRows")}
hits = [(p.name, k) for p in PROD for k, r in pat.items() if r.search(p.read_text(encoding="utf-8"))]
rec("no-hardcode audit on %d production files" % len(PROD), not hits and len(PROD) >= 10, hits)
IND = jl("docs/audit/evidence/session84/check_independent84.json"); rec("independent Python %d/%d" % (IND["passed"], IND["total"]), IND["passed"] == IND["total"] == 10)
rec("32 Session 84 operations exported", len(O) == 32, sorted(O))
if "--bundle" in sys.argv:
    b = Path(sys.argv[sys.argv.index("--bundle") + 1]); v = subprocess.run(["git", "bundle", "verify", str(b)], cwd=ROOT, capture_output=True, text=True)
    heads = subprocess.run(["git", "bundle", "list-heads", str(b)], cwd=ROOT, capture_output=True, text=True).stdout
    rec("bundle verifies and carries session80..session84", v.returncode == 0 and all("session8%d" % i in heads for i in range(5)), heads.strip().splitlines()[:8])

# ---------------------------------------------------------------- mutation tests
def m(f):
    def g(o): x = copy.deepcopy(o); f(x); return x
    g.__name__ = f.__name__; return g
@m
def mut_star_pp(x): next(r for r in x["records"] if r["star"])["verdict"] = "PARTIALLY_PROVEN"
@m
def mut_drop(x): x["records"].pop()
@m
def mut_vocab(x): x["records"][0]["verdict"] = "PROVEN"
@m
def mut_unscoped(x): r = next(r for r in x["records"] if r["verdict"] == "NO_GO_SCOPED"); r["evidence"] = re.sub(r"\[[^\]]*\]", "", r["evidence"])
@m
def mut_dangling(x): next(n for n in x["nodes"] if n["session"] == 84 and n["all_of"])["all_of"].append("P7.NONEXISTENT")
@m
def mut_violation(x): x["violations"] = ["mutant"]
@m
def mut_ledger(x): x["fam"] = x["fam"] + [x["sel"][0]]
@m
def mut_i84(x): x["verdicts"]["X.A1.P7"]["verdict"] = "NO_GO_SCOPED[I84]"
@m
def mut_adopt(x): x["author_enabled"] = x["author_enabled"] + ["X.P_KN_DEG.P7"]
@m
def mut_class(x): x["premise_classes"]["X.P_KN_DEG.P7"]["class"] = "GENERIC"
@m
def mut_matrix(x): x["matrix"]["P7"]["GATE"]["I84"] = "CONDITIONAL"
@m
def mut_cols(x): x["columns"] = x["columns"] + ["dstrat"]
@m
def mut_census(x): x["entries"][0]["carrier"] = True
@m
def mut_census_order(x): x["entries"][0], x["entries"][1] = x["entries"][1], x["entries"][0]
@m
def mut_pmap(x): x["package_to_entailed_atom"][0]["entails_FAM_member"] = "NONE"
@m
def mut_extremal(x): next(r for r in x["extremal-84"]["1"]["rows"] if r[0] == "25365")[8] = "0"
def mut_ad(A): return json.loads(json.dumps(A).replace("NOT YET", "YES"))
def mut_report(t): return t.replace("SM NOT_DERIVED", "SM DERIVED")
def mut_report2(t): return t.replace("## Table 17.", "## Tabel 17.")
MUT = [(chk_records, mut_star_pp, R), (chk_records, mut_drop, R), (chk_records, mut_vocab, R), (chk_records, mut_unscoped, R), (chk_graph, mut_dangling, G), (chk_graph, mut_violation, G),
       (chk_ledger, mut_ledger, L), (chk_ledger, mut_i84, L), (chk_adoption, mut_adopt, G), (chk_adoption, mut_class, G), (chk_matrix, mut_matrix, M), (chk_matrix, mut_cols, M),
       (lambda c: chk_census(c, NAMES), mut_census, C), (lambda c: chk_census(c, NAMES), mut_census_order, C), (chk_residues, mut_pmap, X), (chk_extremal, mut_extremal, O),
       (chk_ad, mut_ad, A), (chk_report, mut_report, REP), (chk_report, mut_report2, REP)]
killed = [mu.__name__ for c, mu, o in MUT if not c(mu(o))[0]]
rec("mutation tests: %d/%d mutants detected" % (len(killed), len(MUT)), len(killed) == len(MUT), {"killed": killed})

out = {"session": 84, "head": subprocess.run(["git", "rev-parse", "HEAD"], cwd=ROOT, capture_output=True, text=True).stdout.strip(), "passed": sum(c["pass"] for c in checks), "total": len(checks),
       "mutations": "%d/%d" % (len(killed), len(MUT)), "checks": checks}
(EV / "verify_session84.json").write_text(json.dumps(out, indent=1) + "\n")
print("verify_session84: %d/%d PASS, mutations %s" % (out["passed"], out["total"], out["mutations"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
