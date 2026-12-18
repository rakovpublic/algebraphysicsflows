#!/usr/bin/env python3
"""Session 83 verifier (T5329, T5330, T5332, T5340). Checks the committed deliverables against prompt sections 0.3, 3 and 8, then runs mutation tests: each
mutation tampers with an in-memory copy of an exported artifact and must be detected by the same check. Writes docs/audit/evidence/session83/verify_session83.json."""
import copy, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session83"; AUD = ROOT / "docs/audit"
PREREG = "11774ac34bf45e78fecab8519358aca9789c2345"
VOC = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NO_GO_SCOPED", "BLOCKED_WITH_EXACT_REASON", "UNDERDETERMINED", "FALSIFIED", "NUMERICAL_ONLY"}
REQ = ["SESSION83_REPORT_T5171_PLUS.md", "SESSION83_HANDOFF.md", "docs/audit/SST83_STRUCTURAL_SM_THEOREM.md", "docs/audit/CASCADE_HISTORY_ROUTE_S83.md", "docs/audit/LINE_SPAN_AND_SUMMANDS_S83.md",
       "docs/audit/PREMISE_LEDGER_S83.md", "docs/audit/FAMILY_ENDGAME_S83.md", "docs/audit/DSTRAT_CHARACTERISTICS_S83.md", "docs/audit/ERRATA_S82_IN_S83.md", "docs/audit/PREDATING_QUOTES_S83.json",
       "docs/audit/TASK5171_PLUS_TYPED_GRAPH.json", "docs/audit/TASK5171_PLUS_PREMISE_LEDGER.json", "docs/audit/TASK5171_PLUS_UNIVERSES.json", "docs/audit/TASK5171_PLUS_FAMILY_CENSUS.json",
       "docs/audit/TASK5171_PLUS_DSTRAT.json", "docs/audit/TASK5171_PLUS_STRUCT83_MATRIX.json", "docs/audit/TASK5171_PLUS_VERIFICATION_SUMMARY.json", "docs/audit/TASK5171_PLUS_TASK_RECORDS.json",
       "docs/audit/TASK5171_PLUS_PREREGISTRATION_LEDGER.json", "docs/audit/AUTHOR_DECISIONS_S83.json", "docs/audit/evidence/session83/OPS_ROWS_S83.json", "docs/audit/evidence/session83/check_independent83.json",
       "tools/session83/check_independent83.py", "tools/session83/reproduce83.sh", "groupimp/src/test/java/mathematics/jordan/Session83CriticalDerivationTest.java"]
PROD = sorted((ROOT / "groupimp/src/main/java/mathematics").rglob("Session83*.java")) + [ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession83Operations.java"]
def jl(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
checks = []
def rec(name, ok, d=None): checks.append({"check": name, "pass": bool(ok), "detail": d}); print(("PASS " if ok else "FAIL ") + name)

# ---------------------------------------------------------------- check functions (pure; reused by the mutation tests)
def chk_records(R):
    rs = R["records"]; ids = sorted(r["task"] for r in rs)
    bad = [r["task"] for r in rs if r["verdict"] not in VOC]; star_pp = [r["task"] for r in rs if r["star"] and r["verdict"] == "PARTIALLY_PROVEN"]
    return ids == list(range(5171, 5341)) and not bad and not star_pp and sum(r["star"] for r in rs) == 43, {"n": len(rs), "bad": bad, "star_pp": star_pp}
def chk_graph(G):
    ids = {n["id"] for n in G["nodes"]}; dangling = [n["id"] for n in G["nodes"] for d in n["all_of"] + [y for a in n["any_of"] for y in a] if d not in ids]
    s83 = [n for n in G["nodes"] if n["session"] == 83]; ngate = [n["id"] for n in s83 if n["kind"] == "N_GATE" or n["id"].startswith("N.")]
    return not G["violations"] and not dangling and G["regression"][0] == 0 and G["regression"][-1] == 0 and len(G["nodes"]) == G["n_nodes"] and not ngate, {"violations": G["violations"], "dangling": dangling[:3], "regression": G["regression"], "nodes": len(G["nodes"]), "s83": len(s83)}
def chk_ledger(L):
    s, f, g, a = set(L["sel"]), set(L["fam"]), set(L["lambda_gen"]), set(L["lambda_all"])
    return not (s & f or s & g or f & g) and (s | f | g) == a and set(L["verdicts"]) == g and "X.A3.P7" in s and f == {"X.MULT_F_3.P7"}, {"sel": len(s), "fam": len(f), "gen": len(g), "all": len(a)}
def chk_adoption(G):
    new = [e for e, r in G["premise_classes"].items() if r.get("session83_entry")]
    return all(G["premise_classes"][e]["class"] == "TARGET_SHAPED" for e in new) and not [e for e in new if e in G["author_enabled"]] and len(new) == 2, {"new": new}
def chk_matrix(M):
    bad = [(p, c, k) for p, comp in M["matrix"].items() for c, r in comp.items() for k, v in r.items() if k in M["columns"] and not isinstance(v, str)]
    p7 = M["matrix"]["P7"]["GATE"]; dstrat_col = any("dstrat" in k.lower() for k in M["columns"])
    return not bad and p7["author"] == "BLOCKED" and p7["lambda_gen_minus_sel_fam"] == "CONDITIONAL" and p7["lambda_gen_minus"] == "BLOCKED" and not dstrat_col and len(M["columns"]) == 10, {"bad": bad[:3]}
def chk_census(C):
    eq3 = [e["index"] for e in C["entries"] if e["value"] == 3]; car = [e for e in C["entries"] if e["carrier"]]
    return eq3 == [0, 3] and not car and all(e["verdict"] == "NUMERICAL_COINCIDENCE" for e in C["entries"] if e["value"] == 3), {"eq3": eq3, "carriers": len(car)}
def chk_ad(A):
    t = json.dumps(A); return "AD-45" in t and re.search(r"AD-45[^}]*NOT YET", t) is not None, None
def chk_report(txt):
    return all(s in txt for s in ("SST83_NOT_CLOSED_WITH_EXACT_REASON", "SM NOT_DERIVED", "0/54 N-gates", "AD-45 NOT YET", "T5341", "NOT_RUN_RESOURCE_LIMIT", "CI_NOT_RUN")) and "SST83 PROVEN" not in txt, None

# ---------------------------------------------------------------- run
miss = [p for p in REQ if not (ROOT / p).exists()]; rec("required files present (%d)" % len(REQ), not miss, miss)
R = jl("docs/audit/TASK5171_PLUS_TASK_RECORDS.json"); G = jl("docs/audit/TASK5171_PLUS_TYPED_GRAPH.json"); L = jl("docs/audit/TASK5171_PLUS_PREMISE_LEDGER.json")
M = jl("docs/audit/TASK5171_PLUS_STRUCT83_MATRIX.json"); C = jl("docs/audit/TASK5171_PLUS_FAMILY_CENSUS.json"); A = jl("docs/audit/AUTHOR_DECISIONS_S83.json"); REP = (ROOT / "SESSION83_REPORT_T5171_PLUS.md").read_text()
for name, fn, obj in [("170 task records, vocabulary, 43 stars, no starred PARTIALLY_PROVEN", chk_records, R), ("typed graph v18: 0 violations, no dangling edge, no Session 83 N-gate", chk_graph, G),
                      ("ledger partition [SEL] | [FAM] | Lambda_gen", chk_ledger, L), ("Session 83 premises TARGET_SHAPED, not adopted", chk_adoption, G), ("STRUCT83 matrix: one status per cell, 10 columns, gate statuses", chk_matrix, M),
                      ("census: entries equal to 3 are #0, #3, both coincidences", chk_census, C), ("AD-45 NOT YET", chk_ad, A), ("report top line and non-claims", chk_report, REP)]:
    ok, d = fn(obj); rec(name, ok, d)
# no-hardcode audit of production builders
pat = {"SM_matrix": re.compile(r"Sigma_SM\s*=|SIGMA_SM\s*=\s*\{|\"SU\(3\)xSU\(2\)xU\(1\)\""), "family_target_3": re.compile(r"(nFam|families|familyCount|mFam)\s*==\s*3"),
       "fold_dictionary": re.compile(r"FOLD_TO_A0|foldDictionary\s*=|Map<[^>]*Fold[^>]*,\s*[^>]*A0"), "assumed_A3": re.compile(r"assumeA3\s*=\s*true|A3_ASSUMED")}
hits = [(p.name, k) for p in PROD for k, r in pat.items() if r.search(p.read_text(encoding="utf-8"))]
rec("no-hardcode audit on %d production files" % len(PROD), not hits, hits)
anc = subprocess.run(["git", "merge-base", "--is-ancestor", PREREG, "HEAD"], cwd=ROOT).returncode == 0; rec("preregistration %s is an ancestor of HEAD" % PREREG[:8], anc)
IND = jl("docs/audit/evidence/session83/check_independent83.json"); rec("independent Python %d/%d" % (IND["passed"], IND["total"]), IND["passed"] == IND["total"])
O = jl("docs/audit/evidence/session83/OPS_ROWS_S83.json")["ops"]; rec("16 Session 83 operations exported", len(O) == 16, sorted(O))

# ---------------------------------------------------------------- mutation tests
def mut_records(R):
    x = copy.deepcopy(R); r = next(r for r in x["records"] if r["star"]); r["verdict"] = "PARTIALLY_PROVEN"; return x
def mut_records2(R):
    x = copy.deepcopy(R); x["records"].pop(); return x
def mut_vocab(R):
    x = copy.deepcopy(R); x["records"][0]["verdict"] = "PROVEN"; return x
def mut_graph(G):
    x = copy.deepcopy(G); n = next(n for n in x["nodes"] if n["session"] == 83 and n["all_of"]); n["all_of"].append("P7.NONEXISTENT"); return x
def mut_graph2(G):
    x = copy.deepcopy(G); x["violations"] = ["mutant"]; return x
def mut_ledger(L):
    x = copy.deepcopy(L); x["fam"] = x["fam"] + [x["sel"][0]]; return x
def mut_ledger2(L):
    x = copy.deepcopy(L); x["lambda_gen"] = x["lambda_gen"][1:]; return x
def mut_adopt(G):
    x = copy.deepcopy(G); x["author_enabled"] = x["author_enabled"] + ["X.D_FOLD.P7"]; return x
def mut_class(G):
    x = copy.deepcopy(G); x["premise_classes"]["X.H_UNIQUE.P7"]["class"] = "GENERIC"; return x
def mut_matrix(M):
    x = copy.deepcopy(M); x["matrix"]["P7"]["GATE"]["lambda_gen_minus"] = "CONDITIONAL"; return x
def mut_matrix2(M):
    x = copy.deepcopy(M); x["columns"] = x["columns"] + ["dstrat"]; return x
def mut_census(C):
    x = copy.deepcopy(C); x["entries"][0]["carrier"] = 1; return x
def mut_ad(A):
    return json.loads(json.dumps(A).replace("NOT YET", "YES"))
def mut_report(t): return t.replace("SM NOT_DERIVED", "SM DERIVED")
MUT = [(chk_records, mut_records, R), (chk_records, mut_records2, R), (chk_records, mut_vocab, R), (chk_graph, mut_graph, G), (chk_graph, mut_graph2, G), (chk_ledger, mut_ledger, L), (chk_ledger, mut_ledger2, L),
       (chk_adoption, mut_adopt, G), (chk_adoption, mut_class, G), (chk_matrix, mut_matrix, M), (chk_matrix, mut_matrix2, M), (chk_census, mut_census, C), (chk_ad, mut_ad, A), (chk_report, mut_report, REP)]
killed = [m.__name__ for c, m, o in MUT if not c(m(o))[0]]
rec("mutation tests: %d/%d mutants detected" % (len(killed), len(MUT)), len(killed) == len(MUT), {"killed": killed})

out = {"session": 83, "head": subprocess.run(["git", "rev-parse", "HEAD"], cwd=ROOT, capture_output=True, text=True).stdout.strip(), "passed": sum(c["pass"] for c in checks), "total": len(checks),
       "mutations": "%d/%d" % (len(killed), len(MUT)), "checks": checks}
(EV / "verify_session83.json").write_text(json.dumps(out, indent=1) + "\n")
print("verify_session83: %d/%d PASS, mutations %s" % (out["passed"], out["total"], out["mutations"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
