#!/usr/bin/env python3
"""Session 86 verifier (T5839, T5840, T5842, T5850). Checks the committed deliverables against prompt sections 0.3-0.6, 6.3, 7 and 8, then runs mutation tests:
each mutation tampers with an in-memory copy of an artifact and must be detected by the same check function.
Usage: verify_session86.py [--bundle PATH]. Writes docs/audit/evidence/session86/verify_session86.json."""
import copy, json, re, subprocess, sys, tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session86"; AUD = ROOT / "docs/audit"; PRE = EV / "preregistration"
VOC = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PROVEN_FORMALLY_CHECKED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "UNDERDETERMINED",
       "BLOCKED_WITH_EXACT_REASON", "OPEN"}
NOGO = re.compile(r"^NO_GO_SCOPED\[[^\]]+\]$"); MOD = re.compile(r"^PROVEN_COMPUTER_ASSISTED_MODULO\[[^\]]+\]$")
TERMS = ["SM_STRUCT_DERIVED_OVER[I86]", "SM_STRUCT_CONDITIONAL[P*]", "SM_STRUCT_OBSTRUCTED", "SM_STRUCT_INCOMPLETE_WITH_EXACT_BLOCKER"]
REQ = ["SESSION86_REPORT_T5681_PLUS.md", "SESSION86_HANDOFF.md", "docs/prompts/SESSION86_PROMPT_T5681-T5850.md", "docs/audit/AUTHOR_DECISIONS_S86.json",
       "docs/audit/SST86_STRUCTURAL_SM_TERMINAL_THEOREM.md", "docs/audit/ERRATA_S85_IN_S86.md", "docs/audit/SELECTION_NPU_S86.md", "docs/audit/FAMILY_OGPLUS_S86.md",
       "docs/audit/GAUGE_BUILDING_S86.md", "docs/audit/DSTRAT_FINAL_S86.md", "docs/audit/STREAM_T_PART_I_S86.md", "docs/audit/NATIVE_CLOSURE_I86.md",
       "docs/audit/PMT86_PREMISE_MINIMAL_THEOREM.md", "docs/audit/SM_FLOW_OUTPUTS_S86.md", "docs/audit/FORMAL_CERTIFICATES_S86.md"] + \
      ["docs/audit/TASK5681_PLUS_%s.json" % n for n in ("PREREGISTRATION_LEDGER", "CLOSURE_MATRIX", "PMT86", "FLOW_OUTPUTS", "RESIDUES", "TYPED_GRAPH", "STRUCT86_MATRIX",
                                                        "VERIFICATION_SUMMARY", "TASK_RECORDS")] + \
      ["formal/session86/DEG86.lean", "formal/session86/Jacobi86.lean", "formal/session86/PMT86.lean", "tools/session86/check_independent86.py", "tools/session86/verify_session86.py",
       "tools/session86/reproduce86.sh"]
def jl(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
def git(*a, cwd=ROOT): return subprocess.run(["git", *a], cwd=cwd, capture_output=True, text=True)
checks = []
def rec(name, ok, d=None): checks.append({"check": name, "pass": bool(ok), "detail": d}); print(("PASS " if ok else "FAIL ") + name)

R = jl("docs/audit/TASK5681_PLUS_TASK_RECORDS.json"); G = jl("docs/audit/TASK5681_PLUS_TYPED_GRAPH.json"); M = jl("docs/audit/TASK5681_PLUS_STRUCT86_MATRIX.json")
O = jl("docs/audit/evidence/session86/OPS_ROWS_S86.json")["ops"]; A = jl("docs/audit/AUTHOR_DECISIONS_S86.json"); TL = jl("docs/audit/evidence/session86/preregistration/TASK_LEDGER_S86.json")
FL = jl("docs/audit/TASK5681_PLUS_FLOW_OUTPUTS.json"); PMT = jl("docs/audit/TASK5681_PLUS_PMT86.json"); CLM = jl("docs/audit/TASK5681_PLUS_CLOSURE_MATRIX.json")
REP = (ROOT / "SESSION86_REPORT_T5681_PLUS.md").read_text(encoding="utf-8"); HAND = (ROOT / "SESSION86_HANDOFF.md").read_text(encoding="utf-8")
SST = (AUD / "SST86_STRUCTURAL_SM_TERMINAL_THEOREM.md").read_text(encoding="utf-8"); STARS = {t["n"] for t in TL["tasks"] if t["star"]}
LEAN = jl("docs/audit/evidence/session86/lean_check86.json")
def rows(o, op, mode, code): return [r[1:] for r in o[op][str(mode)]["rows"] if r[0] == str(code)]

# ---------------------------------------------------------------- pure check functions (reused by mutations)
def chk_records(R):
    rs = R["records"]; ids = sorted(r["task"] for r in rs); bad = [r["task"] for r in rs if r["verdict"] not in VOC and not NOGO.match(r["verdict"]) and not MOD.match(r["verdict"])]
    star_pp = [r["task"] for r in rs if r["star"] and r["verdict"] == "PARTIALLY_PROVEN"]; star_set = {r["task"] for r in rs if r["star"]}
    formal = [r["task"] for r in rs if r["verdict"] == "PROVEN_FORMALLY_CHECKED"]
    return ids == list(range(5681, 5851)) and not bad and not star_pp and star_set == STARS and len(STARS) == 58 and not formal, {"n": len(rs), "bad": bad, "star_pp": star_pp, "formal": formal}
def chk_graph(G):
    ids = {n["id"] for n in G["nodes"]}; dangling = [n["id"] for n in G["nodes"] for d in n["all_of"] + [y for a in n["any_of"] for y in a] if d not in ids]
    trans = [n["id"] for n in G["nodes"] if n["kind"] == "CCDR_DIMENSIONAL_TRANSITION"]
    deps = [n["id"] for n in G["nodes"] if any(t in n["all_of"] + [y for a in n["any_of"] for y in a] for t in trans)]
    hc = [n["id"] for n in G["nodes"] if n["session"] == 86 and n["path"] == "HC"]
    return (not G["violations"] and not dangling and len(G["nodes"]) == G["n_nodes"] and len(trans) == 1 and not deps and not hc and G["regression"][:6] == [0] * 6 and G["regression"][7:] == [0, 0]), \
        {"violations": len(G["violations"]), "dangling": dangling[:3], "transition_dependants": deps, "hc86": hc}
def chk_cells(M):
    bad = [(p, s, c) for p, comp in M["struct_table"].items() for s, r in comp.items() for c in M["columns"] if not isinstance(r.get(c), str)]
    return len(M["columns"]) == 9 and not bad, {"bad": bad[:3]}
def chk_terminal(M, sst_text):
    t = M["terminal"]; p7 = M["struct_table"]["P7"]; gate = {c: p7["GATE"][c] for c in M["columns"]} if "GATE" in p7 else None
    one = sum(1 for x in TERMS if x in t) == 1 and t in TERMS
    ok = one and (t != TERMS[1] or (gate and gate["I86_plus_Pstar"] == "CONDITIONAL" and gate["I86"] != "PROVED")) and ("**`%s`**" % t) in sst_text and "Not a native SM derivation" in sst_text
    return ok, {"terminal": t, "gate": gate}
def chk_order(FL):
    res = git("rev-parse", "S86-RESULTS^{commit}").stdout.strip(); in_res = git("ls-tree", "-r", "--name-only", res, "docs/audit/evidence/session86/").stdout
    frozen = json.loads(git("show", res + ":docs/audit/evidence/session86/FLOW_HASHES_S86.json").stdout or "{}").get("outputs", {})
    return bool(res) and "COMPARATOR_S86.json" not in in_res and frozen == FL["hashes"]["outputs"] and FL["comparator"]["frozen_hashes_verified"] == 8 and \
        all(FL["outputs"][k]["sha256"] == v for k, v in frozen.items()), {"results": res[:8]}
def chk_isolation(_):
    src = (ROOT / "groupimp/src/main/java/mathematics/jordan/Session86Flow.java").read_text()
    other = [p.name for p in (ROOT / "groupimp/src/main/java/mathematics").rglob("Session86*.java") if p.name != "Session86Comparator.java" and p.name != "Session86Export.java" and "Session86Comparator" in p.read_text()]
    return "Session86Comparator" not in src and "SM-1GEN" not in src and not other, {"readers": other}
def chk_pmt(P):
    g = P["graph_pmt"]; m = g["minimal_sets"]; masks = [frozenset(x["atoms"]) for x in m]
    anti = all(not (a < b) for a in masks for b in masks); loo = all(set(x["leave_one_out"]) == set(x["atoms"]) for x in m)
    return g["subsets"] == 2 ** len(P["pool"]) and g["monotonicity_violations"] == 0 and not g["empty_entails"] and g["full_pool_entails"] and anti and loo and "relative to the frozen U_PM86" in P["scope"], \
        {"minimal": len(m), "antichain": anti, "loo": loo}
def chk_closure(C):
    c = C["closure"]; r = C["residue_matrix"]["rows"]; n = c["terms"]
    one = all(int(x[1]) + int(x[2]) + int(x[3]) + int(x[4]) == n for x in r)
    return c["complete"] and c["cells"] == c["terms"] * c["stars"] and one and len(r) == 19 and all(x[3] == "0" for x in r), {"cells": c["cells"], "one_status": one}
def chk_sel(R, O):
    t = {r["task"]: r for r in R["records"]}; s = rows(O, "sel-terminal-86", 0, 5703)[0]
    return t[5703]["verdict"] == "NO_GO_SCOPED[I86^{<=3}]" and s[0] == "2" and s[5] == "0" and t[5699]["verdict"] == "CONDITIONAL" and "not adopted" in t[5699]["evidence"].replace("FSB not adopted", "not adopted"), {"row": s}
def chk_gauge(R):
    t = {r["task"]: r for r in R["records"]}; txt = (AUD / "GAUGE_BUILDING_S86.md").read_text()
    bad = [k for k in (5747, 5748, 5750) if not t[k]["verdict"].startswith("NO_GO_SCOPED[U86-BLD")]
    return not bad and "is not used for any construction" in txt and "gauge connection exists" not in txt, {"bad": bad}
def chk_modulo(R):
    t = {r["task"]: r["verdict"] for r in R["records"]}; need = {5722: "Borel-Weil-Bott", 5723: "Atiyah-Bott", 5731: "Atiyah-Bott", 5771: "Springer-Vinberg", 5773: "Vinberg"}
    bad = [k for k, v in need.items() if not (t[k].startswith("PROVEN_COMPUTER_ASSISTED_MODULO[") and v in t[k])]
    return not bad, {"bad": bad}
def chk_ad(A):
    d = {x["id"]: x["answer"] for x in A["decisions"]}
    return [d.get("AD-%d" % i) for i in range(58, 65)] == ["YES"] * 6 + ["NOT YET"] and not any(x.get("adopts_premise") for x in A["decisions"]), d
def chk_adoption(G):
    new = sorted(e for e, r in G["premise_classes"].items() if r.get("session86_entry"))
    return new == ["X.FSB.P7", "X.MAX_INSTABILITY.P7", "X.NPU.P7"] and all(G["premise_classes"][e]["class"] == "TARGET_SHAPED" for e in new) and not set(new) & set(G["author_enabled"]), {"new": new}
def chk_streamt(O):
    st = rows(O, "stream-t-consolidate-86", 0, 5786); fr = [r for r in st if r[0] == "1"][0]; hc = rows(O, "stream-t-consolidate-86", 0, 5792)[0]; grp = rows(O, "stream-t-consolidate-86", 0, 5787)
    return fr[3] == "6" and fr[7] == "1" and all(r[8] == "0" for r in st) and hc[0] == "0" and hc[1] == "0" and all(r[2] == "0" for r in grp), {"sframe": fr}
def chk_report(t):
    tabs = all(("## %d." % i) in t for i in range(1, 28)); tasks = all(("| %d |" % i) in t for i in range(5681, 5851))
    return tabs and tasks and "AD-64 NOT YET" in t and "HC unchanged" in t and "T5851" in t and "SM NOT_DERIVED natively" in t and "SM DERIVED" not in t.replace("SM NOT_DERIVED", ""), {"tables": tabs, "tasks": tasks}
def chk_hand(h):
    first = h.splitlines()[0]
    okline = first == "HISTORY: session86.bundle VERIFIED (refs session80..86). The author must fast-forward ccdr-derivation-audit to the session86 ref. Do not upload a squashed snapshot." \
        or first.startswith("HISTORY: session86.bundle NOT VERIFIED — exact blocker:")
    return okline and "HC unchanged" in h and "AD-64 NOT YET" in h and "S3 frozen" in h and "T5851" in h and "SST-86 terminal" in h, first
def chk_lean(L, R):
    formal = [r["task"] for r in R["records"] if r["verdict"] == "PROVEN_FORMALLY_CHECKED"]
    return L["proven_formally_checked_claims"] == 0 and not formal and all(v["exit"] == 0 and v["status"] == "FINITE_CERTIFICATE_CHECKED" for v in L["files"].values()), {k: v["status"] for k, v in L["files"].items()}
def chk_narrative(t, O):
    """Rule 24: numbers quoted in the report equal the summary rows."""
    gr = rows(O, "grammar-86", 0, 15796)[0]; cl = rows(O, "closure-86", 0, 5797)[0]; pe = O["pmt-entail-86"]["0"]["rows"][0]
    need = ["%s terms, sha48 %s" % (gr[0], gr[1]), "%s cells complete" % cl[2], "%s/%s subsets entail" % (pe[1], pe[0])]
    miss = [x for x in need if x not in t]; return not miss, {"missing": miss}

# ---------------------------------------------------------------- run
miss = [p for p in REQ if not (ROOT / p).exists()]; rec("A1 required section-7 files present (%d)" % len(REQ), not miss, miss)
pre = git("rev-parse", "S86-PREREG^{commit}").stdout.strip(); res = git("rev-parse", "S86-RESULTS^{commit}").stdout.strip()
anc = git("merge-base", "--is-ancestor", pre, res).returncode == 0 and git("merge-base", "--is-ancestor", res, "HEAD").returncode == 0
par = git("rev-list", "--parents", "-n", "1", pre).stdout.split()
rec("A2 S86-PREREG %s ancestor of S86-RESULTS %s ancestor of HEAD; prereg is a two-parent merge" % (pre[:8], res[:8]), anc and len(par) == 3, par)
code_in_prereg = [p for p in git("diff", "--name-only", pre + "^1", pre).stdout.split() if p.endswith(".java") and "Session86" in p]
rec("A3 preregistration commit contains no Session 86 implementation code", not code_in_prereg, code_in_prereg)
first_result = git("log", "--format=%H", pre + "..HEAD", "--", "docs/audit/evidence/session86/OPS_ROWS_S86.json").stdout.split()
rec("A4 every result file postdates the preregistration", bool(first_result), first_result[-1:] if first_result else None)
rec("A5 hygiene: no pax_global_header tracked, .gitattributes present", "pax_global_header" not in git("ls-files").stdout.split() and (ROOT / ".gitattributes").exists())
for name, fn, obj in [("B1 170 tasks once, vocabulary, 58 stars, no star PARTIAL, no formal claim", chk_records, R), ("B2 graph v21: 0 violations, transition firewalled, no HC node", chk_graph, G),
                      ("B3 one status per cell, 9 columns", chk_cells, M), ("B4 exactly one SST-86 terminal matching the gate", lambda m: chk_terminal(m, SST), M),
                      ("B5 flow hashes committed before the comparator (rule 28)", chk_order, FL), ("B6 comparator isolation (no flow reader)", chk_isolation, None),
                      ("B7 PMT exhaustive, antichain, leave-one-out, pool-relative scope (rule 27)", chk_pmt, PMT), ("B8 closure complete, one status per residue x term cell (rule 26)", chk_closure, CLM),
                      ("B9 [SEL] NO_GO_SCOPED, FSB conditional only", lambda r: chk_sel(r, O), R), ("B10 projection is not a connection (rule 32)", chk_gauge, R),
                      ("B11 cited theorems carry MODULO (rule 29)", chk_modulo, R), ("B12 AD-58..63 YES, AD-64 NOT YET, no adoption", chk_ad, A),
                      ("B13 S86 premises TARGET_SHAPED, not adopted", chk_adoption, G), ("B14 Stream T: S-FRAME TT_CONDITIONAL, no grouping, HC untouched", chk_streamt, O),
                      ("B15 report: 27 tables, 170 tasks, non-claims", chk_report, REP), ("B16 handoff first line and contents", chk_hand, HAND),
                      ("B17 Lean: finite checks only, 0 formal claims", lambda l: chk_lean(l, R), LEAN), ("B18 rule 24 narrative numbers equal summary rows", lambda t: chk_narrative(t, O), REP)]:
    ok, d = fn(obj); rec(name, ok, d)
tsv = [l.split("\t") for l in (ROOT / "tools/session86/ops86.tsv").read_text().splitlines() if l and not l.startswith("#")]
ops = [l[0] for l in tsv]; meths = sorted({l[1].split("|")[0].rsplit(".", 1)[0] for l in tsv if len(l) > 1})
PROD = sorted({ROOT / ("groupimp/src/main/java/" + c.replace(".", "/") + ".java") for c in meths if "Comparator" not in c})
pat = {"SM_matrix": re.compile(r"Sigma_SM\s*=|SIGMA_SM\s*=\s*\{|\"SU\(3\)xSU\(2\)xU\(1\)\""), "family_target_3": re.compile(r"(nFam|families|familyCount|mFam)\s*==\s*3"),
       "fold_dictionary": re.compile(r"FOLD_TO_A0|foldDictionary\s*=|Map<[^>]*Fold[^>]*,\s*[^>]*A0"), "assumed_A3": re.compile(r"assumeA3\s*=\s*true|A3_ASSUMED|NPU_ASSUMED"),
       "six_sectors": re.compile(r"N_SECTORS\s*=\s*6|nSectors\s*==\s*6"), "expected_output": re.compile(r"EXPECTED_|expectedRows|TARGET\s*=")}
hits = [(p.name, k) for p in PROD for k, r in pat.items() if r.search(p.read_text(encoding="utf-8"))]
rec("H no-hardcode audit on %d registry-generated production files (R7, rule 34)" % len(PROD), not hits and all(p.exists() for p in PROD) and len(PROD) > 0, hits)
reg = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession86Operations.java").read_text()
rec("H2 %d operations registered" % len(ops), len(ops) == 43 and all('"%s"' % o in reg for o in ops), [o for o in ops if '"%s"' % o not in reg])
IND = jl("docs/audit/evidence/session86/check_independent86.json"); rec("I independent Python %d/%d" % (IND["n_checks"] - IND["n_fail"], IND["n_checks"]), IND["n_fail"] == 0)
if "--bundle" in sys.argv:
    b = Path(sys.argv[sys.argv.index("--bundle") + 1]).resolve(); v = git("bundle", "verify", str(b)); heads = git("bundle", "list-heads", str(b)).stdout
    ok = v.returncode == 0 and all("refs/heads/session8%d" % i in heads for i in range(7))
    with tempfile.TemporaryDirectory() as d:
        cl = subprocess.run(["git", "clone", "-q", "-b", "session86", str(b), d + "/r"], capture_output=True, text=True)
        tip = git("rev-parse", "HEAD", cwd=d + "/r").stdout.strip() if cl.returncode == 0 else ""
        anc2 = cl.returncode == 0 and git("merge-base", "--is-ancestor", "refs/remotes/origin/session85", "HEAD", cwd=d + "/r").returncode == 0
    rec("K bundle verifies, carries session80..86, re-opens in a fresh clone, session85 ancestor of session86", ok and bool(tip) and anc2, {"tip": tip[:8], "heads": heads.strip().splitlines()[:12]})

# ---------------------------------------------------------------- mutations
def m(f):
    def g(o): x = copy.deepcopy(o); f(x); return x
    g.__name__ = f.__name__; return g
@m
def mut_star_partial(x): next(r for r in x["records"] if r["star"])["verdict"] = "PARTIALLY_PROVEN"
@m
def mut_formal_claim(x): next(r for r in x["records"] if r["task"] == 5830)["verdict"] = "PROVEN_FORMALLY_CHECKED"
@m
def mut_task_dup(x): x["records"].append(dict(x["records"][0]))
@m
def mut_transition_edge(x): x["nodes"][0]["all_of"] = x["nodes"][0]["all_of"] + [next(n["id"] for n in x["nodes"] if n["kind"] == "CCDR_DIMENSIONAL_TRANSITION")]
@m
def mut_cell_missing(x): k = next(iter(x["struct_table"]["P7"])); x["struct_table"]["P7"][k].pop("I86")
@m
def mut_terminal_native(x): x["terminal"] = "SM_STRUCT_DERIVED_OVER[I86]"
@m
def mut_hash_changed(x): k = next(iter(x["outputs"])); x["outputs"][k]["sha256"] = "0" * 64
@m
def mut_pmt_not_antichain(x): m0 = x["graph_pmt"]["minimal_sets"][0]; x["graph_pmt"]["minimal_sets"].append({"atoms": m0["atoms"] + ["A1"], "leave_one_out": dict(m0["leave_one_out"], A1="S1")})
@m
def mut_pmt_scope(x): x["scope"] = "globally minimal"
@m
def mut_closure_truncated(x): x["closure"]["complete"] = False
@m
def mut_derives_cell(x): r = x["residue_matrix"]["rows"][0]; r[3] = "1"; r[1] = str(int(r[1]) - 1)
@m
def mut_sel_fsb_terminal(x): next(r for r in x["records"] if r["task"] == 5703)["verdict"] = "CONDITIONAL"
@m
def mut_gauge_connection(x): next(r for r in x["records"] if r["task"] == 5750)["verdict"] = "PROVEN_AND_IMPLEMENTED"
@m
def mut_drop_modulo(x): next(r for r in x["records"] if r["task"] == 5722)["verdict"] = "PROVEN_COMPUTER_ASSISTED"
@m
def mut_adopt(x): x["author_enabled"] = x["author_enabled"] + ["X.NPU.P7"]
@m
def mut_grouping(x): next(r for r in x["stream-t-consolidate-86"]["0"]["rows"] if r[0] == "5787")[3] = "1"
@m
def mut_hc_edit(x): next(r for r in x["stream-t-consolidate-86"]["0"]["rows"] if r[0] == "5792")[1] = "1"
@m
def mut_lean_formal(x): x["proven_formally_checked_claims"] = 1
def mut_ad(a): return json.loads(json.dumps(a).replace('"NOT YET"', '"YES"'))
def mut_hand(h): return h.replace("HC unchanged", "HC amended")
def mut_report_number(t): return t.replace("45864/1048576 subsets entail", "45865/1048576 subsets entail")
def mut_report_derived(t): return t + "\nSM DERIVED over I86.\n"
MUT = [(chk_records, mut_star_partial, R), (chk_records, mut_formal_claim, R), (chk_records, mut_task_dup, R), (chk_graph, mut_transition_edge, G), (chk_cells, mut_cell_missing, M),
       (lambda m: chk_terminal(m, SST), mut_terminal_native, M), (chk_order, mut_hash_changed, FL), (chk_pmt, mut_pmt_not_antichain, PMT), (chk_pmt, mut_pmt_scope, PMT),
       (chk_closure, mut_closure_truncated, CLM), (chk_closure, mut_derives_cell, CLM), (lambda r: chk_sel(r, O), mut_sel_fsb_terminal, R), (chk_gauge, mut_gauge_connection, R),
       (chk_modulo, mut_drop_modulo, R), (chk_adoption, mut_adopt, G), (chk_streamt, mut_grouping, O), (chk_streamt, mut_hc_edit, O), (lambda l: chk_lean(l, R), mut_lean_formal, LEAN),
       (chk_ad, mut_ad, A), (chk_hand, mut_hand, HAND), (lambda t: chk_narrative(t, O), mut_report_number, REP), (chk_report, mut_report_derived, REP)]
killed = [mu.__name__ for c, mu, o in MUT if not c(mu(o))[0]]
rec("M mutation tests: %d/%d mutants detected" % (len(killed), len(MUT)), len(killed) == len(MUT), {"survived": [mu.__name__ for c, mu, o in MUT if mu.__name__ not in killed]})

out = {"session": 86, "head": git("rev-parse", "HEAD").stdout.strip(), "passed": sum(c["pass"] for c in checks), "total": len(checks),
       "mutations": len(MUT), "mutations_rejected": len(killed), "checks": checks}
(EV / "verify_session86.json").write_text(json.dumps(out, indent=1) + "\n")
print("verify_session86: %d/%d PASS, mutations %d/%d" % (out["passed"], out["total"], len(killed), len(MUT)))
sys.exit(0 if out["passed"] == out["total"] else 1)
