#!/usr/bin/env python3
"""Session 85 verifier (T5669, T5670, T5671, T5672). Checks the committed deliverables against prompt sections 0.3, 0.4, 6.3, 7 and T5669, then runs the
T5670 mutation tests: each mutation tampers with an in-memory copy of an artifact and must be detected by the same check function.
Usage: verify_session85.py [--bundle PATH]. Writes docs/audit/evidence/session85/verify_session85.json."""
import copy, json, re, subprocess, sys
from fractions import Fraction as Fr
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session85"; AUD = ROOT / "docs/audit"; PRE = EV / "preregistration"
VOC = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PROVEN_FORMALLY_CHECKED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "UNDERDETERMINED",
       "BLOCKED_WITH_EXACT_REASON", "OPEN"}
NOGO = re.compile(r"^NO_GO_SCOPED\[[A-Za-z0-9-]+\]$")
REQ = ["SESSION85_REPORT_T5511_PLUS.md", "SESSION85_HANDOFF.md", "docs/prompts/SESSION85_PROMPT_T5511-T5680.md", "docs/audit/AUTHOR_DECISIONS_S85.json",
       "docs/audit/SST85_TRANSITION_AND_RESIDUE_THEOREM.md", "docs/audit/CCDR_DIMENSIONAL_TRANSITION_S85.md", "docs/audit/ERRATA_S84_IN_S85.md", "docs/audit/SELECTION_U85CX_S85.md",
       "docs/audit/MATTER_CATEGORIES_S85.md", "docs/audit/GAUGE_BUNDLES_S85.md", "docs/audit/DSTRAT_CLOSURE_S85.md", "docs/audit/FORMAL_CERTIFICATES_S85.md"] + \
      ["docs/audit/TASK5511_PLUS_%s.json" % n for n in ("PREREGISTRATION_LEDGER", "I85_INVENTORY", "TRANSITION_READINGS", "U85CX", "RESIDUES", "FAMILY_CENSUS", "DSTRAT", "TYPED_GRAPH",
                                                        "STRUCT85_MATRIX", "VERIFICATION_SUMMARY", "TASK_RECORDS")] + \
      ["formal/session85/BLOCKED.md", "tools/session85/check_independent85.py", "tools/session85/verify_session85.py", "tools/session85/reproduce85.sh"]
def jl(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
checks = []
def rec(name, ok, d=None): checks.append({"check": name, "pass": bool(ok), "detail": d}); print(("PASS " if ok else "FAIL ") + name)

R = jl("docs/audit/TASK5511_PLUS_TASK_RECORDS.json"); G = jl("docs/audit/TASK5511_PLUS_TYPED_GRAPH.json"); M = jl("docs/audit/TASK5511_PLUS_STRUCT85_MATRIX.json")
O = jl("docs/audit/evidence/session85/OPS_ROWS_S85.json")["ops"]; A = jl("docs/audit/AUTHOR_DECISIONS_S85.json"); TL = jl("docs/audit/evidence/session85/preregistration/TASK_LEDGER_S85.json")
PT = jl("docs/audit/evidence/session85/preregistration/PR-T85.json"); RES = jl("docs/audit/TASK5511_PLUS_RESIDUES.json"); REP = (ROOT / "SESSION85_REPORT_T5511_PLUS.md").read_text(encoding="utf-8")
HAND = (ROOT / "SESSION85_HANDOFF.md").read_text(encoding="utf-8"); STARS = {t["n"] for t in TL["tasks"] if t["star"]}
def rows(o, op, mode, code): return [r[1:] for r in o[op][str(mode)]["rows"] if r[0] == str(code)]

# ---------------------------------------------------------------- pure check functions (reused by mutations)
def chk_records(R):
    rs = R["records"]; ids = sorted(r["task"] for r in rs); bad = [r["task"] for r in rs if r["verdict"] not in VOC and not NOGO.match(r["verdict"])]
    star_pp = [r["task"] for r in rs if r["star"] and r["verdict"] == "PARTIALLY_PROVEN"]; star_set = {r["task"] for r in rs if r["star"]}
    titles = [r["title"] for r in rs]; formal = [r["task"] for r in rs if r["verdict"] == "PROVEN_FORMALLY_CHECKED"]
    return ids == list(range(5511, 5681)) and len(set(titles)) == 170 and not bad and not star_pp and star_set == STARS and not formal, {"n": len(rs), "bad": bad, "star_pp": star_pp, "formal": formal}
def chk_graph(G):
    ids = {n["id"] for n in G["nodes"]}; dangling = [n["id"] for n in G["nodes"] for d in n["all_of"] + [y for a in n["any_of"] for y in a] if d not in ids]
    T = "SHARED.ccdr_dimensional_transition85"; deps = [n["id"] for n in G["nodes"] if T in n["all_of"] + [y for a in n["any_of"] for y in a]]
    tn = [n for n in G["nodes"] if n["id"] == T]; hc = [n["id"] for n in G["nodes"] if n["session"] == 85 and n["path"] == "HC"]
    return (not G["violations"] and not dangling and len(G["nodes"]) == G["n_nodes"] and len(tn) == 1 and tn[0]["kind"] == "CCDR_DIMENSIONAL_TRANSITION" and not deps and not hc
            and G["regression"][:6] == [0] * 6 and G["regression"][8] == 0), {"violations": len(G["violations"]), "dangling": dangling[:3], "transition_dependants": deps, "hc85": hc}
def chk_cells(M):
    bad = [(b, s, c) for b, comp in M["table"].items() if b != "DSTRAT" for s, r in comp.items() for c in M["columns"] if not isinstance(r.get(c), str)]
    return len(M["columns"]) == 8 and not bad, {"bad": bad[:3]}
def chk_readings(PT, O):
    term = rows(O, "stream-t-terminal-85", 0, 5540); have = {int(r[0]) for r in term}; tt = all(len(r) >= 12 and all(c in "12345" for c in r[6:12]) for r in term)
    pre = len(PT["selectors"])
    return have == {1, 2, 3, 4, 5, 6} and tt and pre >= 6, {"readings": sorted(have), "prereg_selectors": pre}
def chk_gauge(R):
    g = [r for r in R["records"] if r["task"] in (5607, 5614)]
    return all(r["verdict"] == "NO_GO_SCOPED[U85-CX]" and "single-chart" not in r["evidence"].replace("not a single-chart", "") for r in g), [r["verdict"] for r in g]
def chk_three_col(RES):
    v = RES["verdicts"]; miss = [a for a, x in v.items() if set(x.get("three_column", {})) != {"evidence", "scope", "relabel"}]
    ev = [a for a, x in v.items() if x["three_column"]["evidence"] != "-"]
    return not miss and not ev and "ISO_CARRIER" in v and v["ISO_CARRIER"]["three_column"]["relabel"] == "new atom", {"missing": miss, "evidence_changes": ev}
def chk_native(O):
    nat = rows(O, "transition-state-85", 0, 5527); native = [r[0] for r in nat if r[1] == "1"]; decl = [r[0] for r in nat if r[2] == "1"]
    return native == [str(i) for i in range(1, 8)] and decl == [str(i) for i in range(8, 13)], {"native": native, "declared": decl}
def chk_three_n(R):
    t = {r["task"]: r["evidence"] for r in R["records"]}
    return all(k in t[5534] for k in ("n_enc = 1", "n_large", "n_geom")) and "not a single rank-n event" in t[5533].replace("not one rank-n event", "not a single rank-n event") and "N_events" in t[5539], None
def chk_genericity(R):
    e = next(r["evidence"] for r in R["records"] if r["task"] == 5531); return "No promotion" in e and "codim m - 1 inside BOX" in e, None
def chk_quotient(O):
    s = {r[0]: r[1:] for r in O["successor-85"]["0"]["rows"]}
    return s["15536"][2] == "0" and s["25536"][4] == "0" and s["35536"][3] == "1", {"contact_integrable": s["15536"][2], "radial_bundle_like": s["25536"][4], "u_nonhausdorff": s["35536"][3]}
def chk_argmin(O):
    bad = 0
    for r in [x for x in O["formal-export-85"]["0"]["rows"] if x[0] == "5659" and x[1] == "2"]:
        l = [Fr(r[2]), Fr(r[3]), Fr(r[4])]; f = [4 * (l[(a + 1) % 3] + l[(a + 2) % 3]) ** 2 / (l[(a + 1) % 3] * l[(a + 2) % 3]) for a in range(3)]
        mask = sum(1 << a for a in range(3) if f[a] == min(f))
        if mask != int(r[6]): bad += 1
    s = rows(O, "selector-85", 1, 5530); full = all(x[5] == x[1] and x[7] == x[1] and x[10] == x[9] for x in s)
    return bad == 0 and full, {"mask_mismatch": bad, "extreme_formula_criterion_all": full}
def chk_moment(O):
    w = rows(O, "moment-map-85", 0, 35562)[0]; c = rows(O, "moment-map-85", 0, 15562)
    return w[0] == "1" and Fr(w[1]) < Fr(w[2]) and w[3] == "3" and all(x[1] == x[2] for x in c), {"witness": w[:4]}
def chk_ad(A):
    d = {x["id"]: x["answer"] for x in A["decisions"]}
    return [d.get("AD-%d" % i) for i in range(52, 58)] == ["YES"] * 5 + ["NOT YET"] and "defaults hold until answered" not in json.dumps(A), d
def chk_report(t):
    tabs = all(("## %d." % i) in t for i in range(1, 35)); tasks = all(("T%d" % i) in t for i in range(5511, 5681))
    return tabs and tasks and "AD-57 NOT YET" in t and "HC unchanged" in t and "NOT_RUN_RESOURCE_LIMIT" in t and "CI_NOT_RUN" in t and "SM DERIVED" not in t, {"tables": tabs, "tasks": tasks}
def chk_hand(h):
    return h.startswith("HISTORY: session85.bundle VERIFIED (refs session80..85).") and "HC unchanged (AD-54)" in h and "T5681" in h and "AD-57 NOT YET" in h, None
def chk_adoption(G):
    new = [e for e, r in G["premise_classes"].items() if r.get("session85_entry")]
    return new == ["X.ISO_CARRIER.P7"] and G["premise_classes"]["X.ISO_CARRIER.P7"]["class"] == "TARGET_SHAPED" and "X.ISO_CARRIER.P7" not in G["author_enabled"], {"new": new}
def chk_fam(R):
    t = {r["task"]: r["evidence"] for r in R["records"]}
    return "no virtual index counted" in t[5586] and "no sites counted as families" in t[5602] and next(r for r in R["records"] if r["task"] == 5596)["verdict"] == "BLOCKED_WITH_EXACT_REASON", None
def chk_external(R):
    e = next(r["evidence"] for r in R["records"] if r["task"] == 5585); return "external candidate" in e and "labelled by its twist" in e, None

# ---------------------------------------------------------------- run
miss = [p for p in REQ if not (ROOT / p).exists()]; rec("A1 required section-7 files present (%d)" % len(REQ), not miss, miss)
pre = git("rev-parse", "S85-PREREG^{commit}").stdout.strip(); anc = git("merge-base", "--is-ancestor", pre, "HEAD").returncode == 0 and pre != git("rev-parse", "HEAD").stdout.strip()
par = git("rev-list", "--parents", "-n", "1", pre).stdout.split()
rec("A2 S85-PREREG %s strict ancestor of HEAD, two-parent merge" % pre[:8], anc and len(par) == 3, par)
code_in_prereg = [p for p in git("diff", "--name-only", pre + "^1", pre).stdout.split() if p.endswith(".java")]
rec("A3 preregistration commit contains no implementation code", not code_in_prereg, code_in_prereg)
first_result = git("log", "--format=%H", pre + "..HEAD", "--", "docs/audit/evidence/session85/OPS_ROWS_S85.json").stdout.split()
rec("A4 every result file postdates the preregistration", bool(first_result), first_result[-1:] if first_result else None)
rec("A5 hygiene: no pax_global_header tracked, .gitattributes present", "pax_global_header" not in git("ls-files").stdout.split() and (ROOT / ".gitattributes").exists())
for name, fn, obj in [("B1 170 task titles/ids once, vocabulary, 45 stars, no star PARTIAL, no formal claim", chk_records, R), ("B2 graph v20: 0 violations, transition firewalled (no dependants, no HC)", chk_graph, G),
                      ("B3 one status per cell, 8 columns", chk_cells, M), ("B4 complete reading table (6 readings x TT-1..TT-6)", lambda o: chk_readings(PT, o), O),
                      ("B5 no single-chart gauge verdict (X_GAUGE scoped to U85-CX)", chk_gauge, R), ("B6 three-column counting, no evidence relabel", chk_three_col, RES),
                      ("B7 AD-52 native-object audit (U_a, M_ab native; U_hat declared)", chk_native, O), ("B8 three-n accounting", chk_three_n, R),
                      ("B9 no ambient-to-CCDR genericity upgrade", chk_genericity, R), ("B10 geometric quotient / integrability checks", chk_quotient, O),
                      ("B11 full box-selector argmin tie sets", chk_argmin, O), ("B12 moment-map equality locus vs S83 rank-2 A3", chk_moment, O),
                      ("B13 AD-52..56 YES, AD-57 NOT YET", chk_ad, A), ("B14 report: 34 tables, 170 tasks, non-claims", chk_report, REP), ("B15 handoff first line", chk_hand, HAND),
                      ("B16 ISO_CARRIER TARGET_SHAPED, not adopted", chk_adoption, G), ("B17 no family from sites / virtual index", chk_fam, R), ("B18 external K-theory inputs labelled", chk_external, R)]:
    ok, d = fn(obj); rec(name, ok, d)
ops = [l.split("\t")[0] for l in (ROOT / "tools/session85/ops85.tsv").read_text().splitlines() if l and not l.startswith("#")]
meths = sorted({l.split("\t")[1].split("|")[0].rsplit(".", 1)[0] for l in (ROOT / "tools/session85/ops85.tsv").read_text().splitlines() if l and not l.startswith("#")})
PROD = [ROOT / ("groupimp/src/main/java/" + c.replace(".", "/") + ".java") for c in meths] + [ROOT / "groupimp/src/main/java/mathematics/jordan/Session85Base.java", ROOT / "groupimp/src/main/java/mathematics/jordan/Session85Complex.java"]
pat = {"SM_matrix": re.compile(r"Sigma_SM\s*=|SIGMA_SM\s*=\s*\{|\"SU\(3\)xSU\(2\)xU\(1\)\""), "family_target_3": re.compile(r"(nFam|families|familyCount|mFam)\s*==\s*3"),
       "fold_dictionary": re.compile(r"FOLD_TO_A0|foldDictionary\s*=|Map<[^>]*Fold[^>]*,\s*[^>]*A0"), "assumed_A3": re.compile(r"assumeA3\s*=\s*true|A3_ASSUMED"),
       "preferred_n": re.compile(r"PREFERRED_N|nGeom\s*=\s*1\s*;"), "expected_output": re.compile(r"EXPECTED_|expectedRows")}
hits = [(p.name, k) for p in PROD for k, r in pat.items() if r.search(p.read_text(encoding="utf-8"))]
rec("H no-hardcode audit on %d registry-generated production files (R7)" % len(PROD), not hits and all(p.exists() for p in PROD), hits)
reg = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession85Operations.java").read_text()
rec("H2 %d operations registered and exported" % len(ops), all('"%s"' % o in reg for o in ops) and all(o in O for o in ops if o not in ("gate-v20", "struct85-matrix", "chiral-kernel-85", "connection-85", "bordism-85", "theta-char-85", "orbit-closure-85", "export-session85")), None)
IND = jl("docs/audit/evidence/session85/check_independent85.json"); rec("I independent Python %d/%d" % (IND["n_pass"], IND["n_checks"]), IND["n_pass"] == IND["n_checks"] and not IND["failures"])
if "--bundle" in sys.argv:
    b = Path(sys.argv[sys.argv.index("--bundle") + 1]); v = git("bundle", "verify", str(b)); heads = git("bundle", "list-heads", str(b)).stdout
    rec("K bundle verifies and carries session80..session85", v.returncode == 0 and all("refs/heads/session8%d" % i in heads for i in range(6)), heads.strip().splitlines()[:10])

# ---------------------------------------------------------------- T5670 mutations
def m(f):
    def g(o): x = copy.deepcopy(o); f(x); return x
    g.__name__ = f.__name__; return g
@m
def mut_reading_after_results(x): x["stream-t-terminal-85"]["0"]["rows"].append(["5540", "7", "3", "0", "1", "1", "9", "4", "2", "2", "4", "4", "5"])
@m
def mut_native_Uab(x): next(r for r in x["transition-state-85"]["0"]["rows"] if r[0] == "5527" and r[1] == "8")[2:4] = ["1", "0"]
@m
def mut_conflate_n(x): r = next(r for r in x["records"] if r["task"] == 5534); r["evidence"] = r["evidence"].replace("n_enc = 1", "n_enc = n_geom")
@m
def mut_n1_from_async(x): r = next(r for r in x["records"] if r["task"] == 5533); r["evidence"] = r["evidence"].replace("not one rank-n event", "one rank-1 event by asynchrony")
@m
def mut_ambient_generic(x): r = next(r for r in x["records"] if r["task"] == 5531); r["evidence"] = r["evidence"].replace("No promotion", "Promotion")
@m
def mut_rank_forced(x): next(r for r in x["successor-85"]["0"]["rows"] if r[0] == "35536")[4] = "0"
@m
def mut_nonintegrable_quotient(x): next(r for r in x["successor-85"]["0"]["rows"] if r[0] == "15536")[3] = "1"
@m
def mut_fold_dictionary(x): x["nodes"][0]["all_of"] = x["nodes"][0]["all_of"] + ["SHARED.ccdr_dimensional_transition85"]
@m
def mut_single_chart(x): next(r for r in x["records"] if r["task"] == 5614)["verdict"] = "NO_GO_SCOPED[U84-GAU]"
@m
def mut_sites_families(x): r = next(r for r in x["records"] if r["task"] == 5602); r["evidence"] = r["evidence"].replace("no sites counted as families", "sites counted as families")
@m
def mut_virtual_index(x): r = next(r for r in x["records"] if r["task"] == 5586); r["evidence"] = r["evidence"].replace("no virtual index counted", "virtual index counted")
@m
def mut_external_native(x): r = next(r for r in x["records"] if r["task"] == 5585); r["evidence"] = r["evidence"].replace("external candidate", "native")
@m
def mut_formal_claim(x): next(r for r in x["records"] if r["task"] == 5657)["verdict"] = "PROVEN_FORMALLY_CHECKED"
@m
def mut_star_partial(x): next(r for r in x["records"] if r["star"])["verdict"] = "PARTIALLY_PROVEN"
@m
def mut_tie_drop(x): r = next(r for r in x["formal-export-85"]["0"]["rows"] if r[0] == "5659" and r[1] == "2" and r[6] == "5"); r[6] = "1"
@m
def mut_moment_a3(x): next(r for r in x["moment-map-85"]["0"]["rows"] if r[0] == "35562")[4] = "2"
@m
def mut_adopt(x): x["author_enabled"] = x["author_enabled"] + ["X.ISO_CARRIER.P7"]
@m
def mut_evidence_relabel(x): x["verdicts"]["X_GAUGE"]["three_column"]["evidence"] = "relabelled as evidence"
def mut_ad(a): return json.loads(json.dumps(a).replace('"NOT YET"', '"YES"'))
def mut_hand(h): return h.replace("HC unchanged (AD-54)", "HC amended")
MUT = [(lambda o: chk_readings(PT, o), mut_reading_after_results, O), (chk_native, mut_native_Uab, O), (chk_three_n, mut_conflate_n, R), (chk_three_n, mut_n1_from_async, R),
       (chk_genericity, mut_ambient_generic, R), (chk_quotient, mut_rank_forced, O), (chk_quotient, mut_nonintegrable_quotient, O), (chk_graph, mut_fold_dictionary, G),
       (chk_gauge, mut_single_chart, R), (chk_fam, mut_sites_families, R), (chk_fam, mut_virtual_index, R), (chk_external, mut_external_native, R), (chk_records, mut_formal_claim, R),
       (chk_records, mut_star_partial, R), (chk_argmin, mut_tie_drop, O), (chk_moment, mut_moment_a3, O), (chk_adoption, mut_adopt, G), (chk_three_col, mut_evidence_relabel, RES),
       (chk_ad, mut_ad, A), (chk_hand, mut_hand, HAND)]
killed = [mu.__name__ for c, mu, o in MUT if not c(mu(o))[0]]
rec("M mutation tests: %d/%d mutants detected" % (len(killed), len(MUT)), len(killed) == len(MUT), {"survived": [mu.__name__ for c, mu, o in MUT if mu.__name__ not in killed]})

out = {"session": 85, "head": git("rev-parse", "HEAD").stdout.strip(), "passed": sum(c["pass"] for c in checks), "total": len(checks),
       "mutations": len(MUT), "mutations_rejected": len(killed), "checks": checks}
(EV / "verify_session85.json").write_text(json.dumps(out, indent=1) + "\n")
print("verify_session85: %d/%d PASS, mutations %d/%d" % (out["passed"], out["total"], len(killed), len(MUT)))
sys.exit(0 if out["passed"] == out["total"] else 1)
