#!/usr/bin/env python3
"""Session 90 verifier (T6511, T6524, T6525). Checks registrations (G1), ledger, narrative evidence (AD-103), diagram-from-verdicts, provenance (rule 47),
no-literal and no-count scans, AD compliance and telemetry; then runs every check against mutated inputs (each mutant must be killed).
Writes docs/audit/evidence/session90/TASK6361_PLUS_VERIFY.json; exit 1 on failure."""
import json, re, copy, hashlib, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session90"
J = lambda p: json.loads(p.read_text())
GEN = ["SESSION90_REPORT_T6361_PLUS.md", "SESSION90_HANDOFF.md", "docs/audit/UPDATE_LAW_S90.md", "docs/audit/FRAME_FREE_SELECTION_S90.md", "docs/audit/ORIENTATION_S90.md", "docs/audit/EDGE_TRANSPORT_S90.md",
       "docs/audit/FAMILY_CARRIER_S90.md", "docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md", "docs/audit/PROVENANCE_S90.md", "docs/audit/ERRATA_S89_IN_S90.md"]
STATUS = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON", "OPEN"]
JAVA = ROOT / "groupimp/src/main/java"


def regenerate():
    """Run the writer into a scratch root; the generated documents must equal the committed ones byte for byte (rule 48)."""
    import subprocess, tempfile, os
    d = tempfile.mkdtemp(prefix="s90w")
    subprocess.run([sys.executable, str(ROOT / "tools/session90/write_session90.py")], env=dict(os.environ, S90_OUT=d), check=True, capture_output=True)
    return {p: (Path(d) / p).read_text() for p in GEN}


def load():
    c = {}
    c["regen"] = regenerate()
    c["ops90"] = [l.split("\t")[0] for l in (ROOT / "tools/session90/ops90.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
    c["ops89"] = [l.split("\t")[0] for l in (ROOT / "tools/session89/ops89.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
    c["reg90"] = (JAVA / "algebra/concrete/CCDRFinitePathSession90Operations.java").read_text()
    c["reg89"] = (JAVA / "algebra/concrete/CCDRFinitePathSession89Operations.java").read_text()
    c["alg"] = (JAVA / "algebra/concrete/CCDRFinitePathAlgebra.java").read_text()
    c["dao"] = (JAVA / "algebraflow/imp/DAOModuleFlow.java").read_text()
    c["cat"] = next(ROOT.rglob("concrete-catalog.tsv")).read_text()
    c["cov"] = (ROOT / "mathematics-coverage.json").read_text()
    c["term"] = (JAVA / "mathematics/jordan/Session90Terminal.java").read_text()
    c["ops"] = J(EV / "TASK6361_PLUS_OPS_ROWS.json")["ops"]
    c["ledger"] = J(EV / "TASK6361_PLUS_TASK_LEDGER.json")
    c["narr"] = J(EV / "TASK6361_PLUS_NARRATIVE_MAP.json")
    c["ind"] = J(EV / "TASK6361_PLUS_CHECK_INDEPENDENT.json")
    c["tel"] = J(EV / "TASK6361_PLUS_TELEMETRY.json")
    c["graph"] = J(EV / "TASK6361_PLUS_TYPED_GRAPH.json")
    c["ad"] = J(ROOT / "docs/audit/AUTHOR_DECISIONS_S90.json")
    c["abl89"] = J(ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_ABLATION.json")
    c["docs"] = {p: (ROOT / p).read_text() for p in GEN}
    c["s89report"] = (ROOT / "SESSION89_REPORT_T6191_PLUS.md").read_text() + (ROOT / "docs/audit/SELECTION_COHERENCE_S89.md").read_text() + (ROOT / "docs/audit/FAMILY_S89.md").read_text()
    return c


def rows(c, op, tag):
    return [r[1:] for r in c["ops"][op][""]["rows"] if r[0] == str(tag)]


def opname(o):
    return o


CHECKS = []


def check(name):
    def d(f): CHECKS.append((name, f)); return f
    return d


@check("ops90.tsv lists 17 operations")
def _(c): return len(c["ops90"]) == 17
@check("every S90 op registered in CCDRFinitePathSession90Operations")
def _(c): return all(f'"{o}"' in c["reg90"] for o in c["ops90"])
@check("every S90 op has a DAOModuleFlow flow")
def _(c): return all(f'"CCDRFinitePath.{o}"' in c["dao"] for o in c["ops90"])
@check("every S90 op is in the concrete catalogue")
def _(c): return all(f"CCDRFinitePath.{o}\t" in c["cat"] or f"CCDRFinitePath.{o}" in c["cat"] for o in c["ops90"])
@check("every S90 op is in mathematics-coverage.json")
def _(c): return all(f"CCDRFinitePath.{o}" in c["cov"] for o in c["ops90"])
@check("ops89.tsv lists 42 operations, all registered (G1)")
def _(c): return len(c["ops89"]) == 42 and all(f'"{o}"' in c["reg89"] for o in c["ops89"])
@check("every S89 op has a DAOModuleFlow flow (G1)")
def _(c): return all(f'"CCDRFinitePath.{o}"' in c["dao"] for o in c["ops89"])
@check("every S89 op is in the catalogue (G1)")
def _(c): return all(f"CCDRFinitePath.{o}" in c["cat"] for o in c["ops89"])
@check("Session89 and Session90 registered on the algebra")
def _(c): return "CCDRFinitePathSession89Operations" in c["alg"] and "CCDRFinitePathSession90Operations" in c["alg"]
@check("evidence JSON has rows for all 17 S90 ops")
def _(c): return all(o in c["ops"] and c["ops"][o][""]["rows"] for o in c["ops90"])
@check("ledger: exactly 170 tasks T6361..T6530")
def _(c): return [t["id"] for t in c["ledger"]["tasks"]] == [f"T{i}" for i in range(6361, 6531)]
@check("ledger: dependency graph acyclic and backward")
def _(c):
    ids = {t["id"]: t for t in c["ledger"]["tasks"]}
    return all(all(d in ids and int(d[1:]) < int(t["id"][1:]) for d in t["deps"]) for t in c["ledger"]["tasks"])
@check("ledger: no ★ task PARTIALLY_PROVEN")
def _(c): return not any(t["star"] and t["status"] == "PARTIALLY_PROVEN" for t in c["ledger"]["tasks"])
@check("ledger: every task has a title and a status")
def _(c): return all(t["title"] and t["status"] for t in c["ledger"]["tasks"])
@check("narrative map: every recorded number re-resolves to its JSON value (AD-103)")
def _(c):
    for e in c["narr"]["entries"]:
        m = re.match(r"(.+)#(\d+)\[(\d+)\]\[(\d+)\]", e["path"]); op, tag, occ, col = m.group(1), m.group(2), int(m.group(3)), int(m.group(4))
        if rows(c, op, tag)[occ][col] != e["value"]: return False
    return c["narr"]["n"] > 100
@check("narrative map: every recorded number appears in the generated documents")
def _(c):
    text = "\n".join(c["docs"].values()) + json.dumps(c["ledger"], ensure_ascii=False)
    return all(e["value"] in text for e in c["narr"]["entries"])
@check("documents equal a fresh regeneration from JSON (no hand edits)")
def _(c): return all(c["docs"][p] == c["regen"][p] for p in GEN)
@check("no stale 80/80/80/80 ablation in S89/S90 documents")
def _(c):
    bad = re.compile(r"UNCHANGED 80\b|80 / 80 / 80 / 80")
    return not bad.search(c["s89report"]) and not any(bad.search(v) for v in c["docs"].values())
@check("S89 Betti row in the regenerated report equals topology-90")
def _(c): return "[" + ", ".join(r[1] for r in rows(c, "topology-90", 6504)) + "]" in c["s89report"]
@check("typed outputs: 0 inconsistent (type, status) pairs")
def _(c): return rows(c, "typed-output-90", 16515)[0][1] == "0" and all(r["consistent"] for r in c["graph"]["typed_results"])
@check("rule 47: no PROVEN status resting on a PREMISE provenance")
def _(c): return not any(int(r[4]) in (0, 1) and r[3] == "0" for r in rows(c, "typed-output-90", 6513))
@check("diagram from verdicts: report diagram = cascade-diagram-90 rows")
def _(c):
    want = [(r["arrow"], r["status"]) for r in c["graph"]["diagram"]]
    got = [(a, STATUS[int(s)]) for a, s in [(c["graph"]["diagram"][int(r[0])]["arrow"], r[1]) for r in rows(c, "cascade-diagram-90", 6522)]]
    sst = c["docs"]["docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md"]
    return want == got and all(f"| {a} | {s} |" in sst for a, s in want)
@check("no-literal scan: every diagram status in cascadeDiagram90 is computed")
def _(c):
    m = re.search(r"int\[\] s = \{(.*?)\};", c["term"][c["term"].index("cascadeDiagram90(RationalVector"):], re.S)
    items = re.split(r",\s*(?![^()]*\))", m.group(1))
    return len(items) == 12 and all("?" in x for x in items)
@check("no-count scan: no forced family count emitted (rules 38, 46, 54)")
def _(c): r = rows(c, "family-carrier-90", 6491)[0]; return r[2] == "0" and r[3] == "0" and rows(c, "family-carrier-90", 6489)[0][0] == "0"
@check("AD set: AD-76..AD-103 present; AD-85 pending; AD-94 STRICT; AD-97 NOT YET")
def _(c):
    d = {x["id"]: x for x in c["ad"]["decisions"]}
    return all(f"AD-{i}" in d for i in range(76, 104)) and d["AD-85"]["status"] == "PENDING_AUTHOR" and d["AD-94"]["answer"] == "STRICT" and d["AD-97"]["answer"] == "NOT YET"
@check("STRICT governs: SST-90 headline uses the STRICT terminal code")
def _(c):
    code = int(rows(c, "selection-90", 6506)[0][1]); names = ["SM_STRUCT_DERIVED", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_NOT_DERIVED"]
    return rows(c, "selection-90", 6509)[0][:2] == ["1", "0"] and f"STRICT (governing, AD-94): `{names[code]}`" in c["docs"]["docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md"]
@check("nothing adopted; terminal not promoted; U-RESTRICT not adopted")
def _(c): r = rows(c, "sst90-certificate", 26528)[0]; return r[1] == "0" and r[2] == "0" and rows(c, "spectral-flag-90", 6415)[0][3] == "0"
@check("UPDATE terminal is not FORCED while two laws are admissible")
def _(c): return rows(c, "update-theorem-90", 6404)[0][0] == "3" and "UPDATE_FORCED" not in c["docs"]["docs/audit/UPDATE_LAW_S90.md"].split("\n")[2]
@check("S89 ablation evidence recount equals ablation-recount-90")
def _(c):
    ab = [r for r in c["abl89"]["rows"] if r[0] == "6276"]; cnt = [str(sum(1 for r in ab if r[4] == str(k))) for k in range(4)]
    return [str(len(ab))] + cnt == rows(c, "ablation-recount-90", 6499)[0][:5]
@check("independent checks all pass")
def _(c): return c["ind"]["all_pass"] and c["ind"]["n_checks"] >= 10
@check("Lean: certificates exit 0, negative controls non-zero")
def _(c): l = c["tel"]["lean"]; return l["certificates_exit"] == 0 and all(x != 0 for x in l["negative_exits"])
@check("Maven focused: 0 failures, 0 errors")
def _(c): f = c["tel"]["maven"]["focused"]; return f["failures"] == 0 and f["errors"] == 0 and f["tests"] > 0
@check("handoff: next pointer T6531")
def _(c): return "next pointer T6531" in c["docs"]["SESSION90_HANDOFF.md"] and rows(c, "export-session90", 16530)[0][0] == "6531"
@check("AD-85 recorded separately from AD-94 in the SST document")
def _(c): return "AD-85 PENDING_AUTHOR" in c["docs"]["docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md"]

MUTANTS = [
    ("drop an S90 flow", lambda c: c.__setitem__("dao", c["dao"].replace('"CCDRFinitePath.orientation-90"', '"X"'))),
    ("drop an S89 catalogue row", lambda c: c.__setitem__("cat", c["cat"].replace("CCDRFinitePath.comparator-v21", "X"))),
    ("drop the Session90 algebra line", lambda c: c.__setitem__("alg", c["alg"].replace("CCDRFinitePathSession90Operations", "X"))),
    ("drop an S90 coverage record", lambda c: c.__setitem__("cov", c["cov"].replace("CCDRFinitePath.topology-90", "X"))),
    ("169 tasks", lambda c: c["ledger"]["tasks"].pop()),
    ("forward dependency", lambda c: c["ledger"]["tasks"][0]["deps"].append("T6530")),
    ("★ PARTIALLY_PROVEN", lambda c: next(t for t in c["ledger"]["tasks"] if t["star"]).__setitem__("status", "PARTIALLY_PROVEN")),
    ("narrative value drift", lambda c: c["narr"]["entries"][0].__setitem__("value", "999999")),
    ("report number edited", lambda c: c["docs"].__setitem__("docs/audit/ERRATA_S89_IN_S90.md", c["docs"]["docs/audit/ERRATA_S89_IN_S90.md"].replace("522", "80"))),
    ("stale 80/80 reintroduced", lambda c: c.__setitem__("s89report", c["s89report"] + "UNCHANGED 80 / CHANGED 80")),
    ("Betti as degrees", lambda c: c.__setitem__("s89report", c["s89report"].replace("[1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1]", "[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10]"))),
    ("typed result inconsistent", lambda c: c["graph"]["typed_results"][0].__setitem__("consistent", False)),
    ("PROVEN on a premise", lambda c: c["ops"]["typed-output-90"][""]["rows"].append(["6513", "99", "0", "0", "0", "0", "1"])),
    ("diagram status edited in the document", lambda c: c["docs"].__setitem__("docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md", c["docs"]["docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md"].replace("| selector->update | UNDERDETERMINED |", "| selector->update | PROVEN_AND_IMPLEMENTED |"))),
    ("literal diagram status", lambda c: c.__setitem__("term", re.sub(r"(int\[\] s = \{)at\(sf", r"\g<1>3, at(sf", c["term"], count=1))),
    ("forced family count", lambda c: c["ops"]["family-carrier-90"][""]["rows"].append(["6491", "1", "6", "3", "1", "1"]) or [r.__setitem__(3, "3") for r in c["ops"]["family-carrier-90"][""]["rows"] if r[0] == "6491"]),
    ("AD-85 answered", lambda c: next(x for x in c["ad"]["decisions"] if x["id"] == "AD-85").__setitem__("status", "ANSWERED")),
    ("premise adopted", lambda c: [r.__setitem__(2, "1") for r in c["ops"]["sst90-certificate"][""]["rows"] if r[0] == "26528"]),
    ("update claimed forced", lambda c: [r.__setitem__(1, "0") for r in c["ops"]["update-theorem-90"][""]["rows"] if r[0] == "6404"]),
    ("ablation recount edited", lambda c: [r.__setitem__(2, "80") for r in c["ops"]["ablation-recount-90"][""]["rows"] if r[0] == "6499"]),
    ("independent check failed", lambda c: c["ind"].__setitem__("all_pass", False)),
    ("negative control passes", lambda c: c["tel"]["lean"].__setitem__("negative_exits", [0, 1])),
    ("Maven failure", lambda c: c["tel"]["maven"]["focused"].__setitem__("failures", 1)),
    ("wrong next pointer", lambda c: c["docs"].__setitem__("SESSION90_HANDOFF.md", c["docs"]["SESSION90_HANDOFF.md"].replace("T6531", "T6530"))),
    ("SPLIT_ALL headline", lambda c: [r.__setitem__(2, "1") for r in c["ops"]["selection-90"][""]["rows"] if r[0] == "6506" and r[1] == "0"]),
]


def run(c):
    out = []
    for name, f in CHECKS:
        try: ok = bool(f(c))
        except Exception as e: ok = False
        out.append((name, ok))
    return out


def main():
    c0 = load(); res = run(c0)
    killed = 0; mut = []
    for name, m in MUTANTS:
        c = copy.deepcopy(c0); m(c); r = run(c); k = any(not ok for _, ok in r); killed += k; mut.append({"mutant": name, "killed": k})
    arts = {}
    for p in GEN + ["docs/audit/evidence/session90/TASK6361_PLUS_OPS_ROWS.json", "docs/audit/evidence/session90/TASK6361_PLUS_TASK_LEDGER.json", "docs/audit/evidence/session90/TASK6361_PLUS_NARRATIVE_MAP.json"]:
        arts[p] = hashlib.sha256((ROOT / p).read_bytes()).hexdigest()
    reg = all(ok for n, ok in res if "G1" in n or "registered" in n or "flow" in n or "catalogue" in n or "coverage" in n)
    v = {"session": 90, "checks": [{"check": n, "pass": ok} for n, ok in res], "n_checks": len(res), "passed": sum(ok for _, ok in res), "all_pass": all(ok for _, ok in res) and killed == len(MUTANTS),
         "mutants": len(MUTANTS), "mutants_killed": killed, "mutation": mut, "registration_ok": reg, "ci": "CI_NOT_RUN", "artifact_sha256": arts}
    (EV / "TASK6361_PLUS_VERIFY.json").write_text(json.dumps(v, indent=1) + "\n")
    for n, ok in res: print(("PASS   " if ok else "FAIL   ") + n)
    for m in mut: print(("KILLED " if m["killed"] else "ALIVE  ") + m["mutant"])
    print(f"verify_session90: {v['passed']}/{v['n_checks']} PASS; mutants killed {killed}/{len(MUTANTS)}; CI_NOT_RUN")
    sys.exit(0 if v["all_pass"] else 1)


if __name__ == "__main__":
    main()
