"""Session 67 Part 1: writes task records, blocker register, falsifications, proof dependencies, verification summary,
source manifest and the Session 66 records audit from records_data.py.
Usage: python3 tools/session67/write_records.py"""
import collections
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from records_data import HEAD, R, BLOCKERS, FALS, INPUT, PY  # noqa: E402
from task_titles import TITLES  # noqa: E402

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EVR = "docs/audit/evidence/session67/"
EV = os.path.join(ROOT, EVR)
OK = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL",
      "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
IDS = list(range(2121, 2251)) + list(range(2291, 2331))
BLOCKS = [("A", 2121, 2150, "preflight and Session 66 corrections"), ("B", 2151, 2200, "typed derivation graph and extension register"),
          ("C", 2201, 2250, "measure, positivity and reflection"), ("E", 2291, 2330, "internal D0, product triple and species polarisation")]


def dump(obj, rel):
    with open(os.path.join(ROOT, rel), "w") as f:
        json.dump(obj, f, indent=1, ensure_ascii=False)
        f.write("\n")


def title(t):
    t = t.rstrip(" -")
    m = re.match(r"(.{20,220}?[.?!])(\s|$)", t)
    return m.group(1) if m else t[:220]


def s66_audit():
    d = json.load(open(os.path.join(ROOT, "TASK1821_PLUS_TASK_RECORDS.json")))["tasks"]
    ra = [x for x in d if "records / analysis" in json.dumps(x.get("source_references", ""))]
    pca = [x for x in d if x["classification"] == "PROVEN_COMPUTER_ASSISTED"]

    def kw(x):
        s = json.dumps(x).lower()
        if "numerical" in s or "floating" in s or "double" in s:
            return "floating comparison present"
        if "declared" in s or "supplied" in s or "input" in s:
            return "declared value present"
        return "exact certificate only"
    out = {"source": "TASK1821_PLUS_TASK_RECORDS.json", "records": len(d),
           "classification_counts": dict(collections.Counter(x["classification"] for x in d)),
           "records_analysis": {"count": len(ra), "classification_counts": dict(collections.Counter(x["classification"] for x in ra)),
                                "ids": [x["id"] for x in ra]},
           "pca_keyword_audit": {"rule": "lower-cased record text: 'numerical'|'floating'|'double' -> floating; else 'declared'|'supplied'|'input' -> declared; else exact",
                                 "counts": dict(collections.Counter(kw(x) for x in pca)),
                                 "by_record": {x["id"]: kw(x) for x in pca}},
           "note": "Keyword classification only; no record downgraded in place in Session 67 Part 1 (T2140)."}
    dump(out, EVR + "records_audit_s66.json")
    return out


def main():
    assert sorted(R) == IDS and sorted(TITLES) == IDS
    graph = json.load(open(os.path.join(ROOT, "docs/audit/TASK2121_PLUS_TYPED_GRAPH.json")))
    node_ids = {n["id"] for n in graph["nodes"]}
    tasks = []
    for i in IDS:
        cls, qual, regime, level, st, src, ev, nodes, lim = R[i]
        assert cls in OK, i
        assert all(n in node_ids for n in nodes), (i, nodes)
        rec = {"id": "T%d" % i, "block": next(b for b, lo, hi, _ in BLOCKS if lo <= i <= hi), "title": title(TITLES[i]),
               "task_text": TITLES[i].rstrip(" -"), "classification": cls, "regime": regime, "level": level, "statement": st,
               "domain_and_assumptions": "regime %s; level %s%s" % (regime, level, "; " + qual if qual else ""),
               "source_references": src, "test_evidence": ev, "independent_verification": ev if PY in ev else "-",
               "typed_graph_nodes": nodes, "physical_meaning": "none claimed (finite mathematics; Level-B interpretation not asserted)" if level != "infrastructure" else "n/a",
               "limitation_next": lim}
        if cls == "NO_GO":
            assert qual.startswith(("NO_GO_SCOPED:", "UNDERDETERMINED:")), i
            rec["no_go_label"] = qual.split(":")[0]
            rec["no_go_scope"] = qual.split(":", 1)[1].strip()
        if cls == "CONDITIONAL":
            assert qual.startswith("CONDITIONAL_ON["), i
            rec["conditional_on"] = qual
        tasks.append(rec)
    counts = dict(collections.Counter(x["classification"] for x in tasks))
    bc = {b: dict(collections.Counter(x["classification"] for x in tasks if x["block"] == b)) for b, *_ in BLOCKS}
    dump(dict(HEAD, theme="Session 67 Part 1: preflight/corrections (A), typed derivation graph + extension register (B), measure positivity (C), native D0 product triple and species polarisation (E)",
              scope_note="Part 1 of 3. Only T2121-T2250 and T2291-T2330 are recorded here; Session 67 is not complete.",
              catalogue="4062 -> 4070 operations, 143 builders", block_counts=bc, status_counts=counts, tasks=tasks),
         "TASK2121_PLUS_TASK_RECORDS.json")
    dump(dict(HEAD, blockers=[dict(zip(["id", "previous", "title", "status", "exact_reason", "missing"], b)) for b in BLOCKERS]),
         "TASK2121_PLUS_BLOCKER_REGISTER.json")
    dump(dict(HEAD, falsifications=[dict(zip(["id", "target", "finding", "consequence", "evidence"], f)) for f in FALS]),
         "TASK2121_PLUS_FALSIFICATIONS.json")
    edges = []
    for n in graph["nodes"]:
        for d in n["all_of"]:
            edges.append({"from": d, "to": n["id"], "type": "all_of"})
        for k, alt in enumerate(n["any_of"]):
            for d in (alt if isinstance(alt, list) else [alt]):
                edges.append({"from": d, "to": n["id"], "type": "any_of[%d]" % k})
        for d in n["continuum_required"]:
            edges.append({"from": d, "to": n["id"], "type": "continuum_required"})
    links = [{"task": x["id"], "node": n} for x in tasks for n in x["typed_graph_nodes"]]
    dump(dict(HEAD, source="docs/audit/TASK2121_PLUS_TYPED_GRAPH.json", node_edges=edges, task_node_links=links),
         "docs/audit/TASK2121_PLUS_PROOF_DEPENDENCIES.json")
    shutil.copyfile(os.path.join(ROOT, "docs/audit/TASK2121_PLUS_TYPED_GRAPH.json"), os.path.join(EV, "typed_graph_part1_baseline.json"))
    aud = s66_audit()
    py = json.load(open(os.path.join(EV, "verify_session67.json")))
    reg = json.load(open(os.path.join(EV, "registration_audit.json")))
    summ = dict(HEAD,
                toolchain={"java": "Temurin 17.0.21.1", "maven": "3.9.x offline (tools/java-env.sh)", "MAVEN_OPTS": "-Xmx3g"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0},
                maven_focused={"command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session67CriticalDerivationTest test", "exit_code": 0,
                               "result": "7/7 PASS, 428.5 s (one run)", "log": EVR + "s67_focused_test.log (git-ignored *.log; shipped in the delivery folder)"},
                python={"script": PY, "result": "PASS" if py.get("passed") == py.get("total") else "FAIL",
                        "checks": "%s/%s" % (py.get("passed"), py.get("total")), "seconds": 88.3,
                        "runs": "run 1: 22/24 (verifier defects: C10 grid tolerance, B4 key names, B5 vacuous; log verify_session67_run1.log); an aborted attempt (process killed by the operator, discarded); run 2 after documented fixes: 26/26",
                        "output": EVR + "verify_session67.json"},
                session66_verifier_rerun={"result": "42/42", "seconds": 150.9, "output": EVR + "s66_verifier_rerun.json"},
                registration_audit="%s (%s)" % (EVR + "registration_audit.json", reg["count"]),
                fixture_checks={"sync_native_catalog.py --check": 0, "coverage.py --check (incl. check_typed_graph.py)": 0,
                                "generate_path_status.py --check": 0, "git diff --check": 0},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_full_suite": "NOT_RUN_RESOURCE_LIMIT",
                         "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                records_audit_s66={"records_analysis": aud["records_analysis"]["count"], "pca_keyword": aud["pca_keyword_audit"]["counts"]},
                catalogue={"before": "4062 / 143", "after": "4070 / 143"})
    dump(summ, "TASK2121_PLUS_VERIFICATION_SUMMARY.json")
    files = subprocess.check_output(["git", "-C", ROOT, "status", "--porcelain", "-uall"], text=True).splitlines()
    man = {"input_head": INPUT, "files": {}}
    for line in files:
        x = line[3:].strip()
        p = os.path.join(ROOT, x)
        if os.path.isfile(p) and not x.endswith("TASK2121_PLUS_SOURCE_MANIFEST.json"):
            man["files"][x] = hashlib.sha256(open(p, "rb").read()).hexdigest()
    dump(man, "TASK2121_PLUS_SOURCE_MANIFEST.json")
    print(counts, bc, "manifest", len(man["files"]))


if __name__ == "__main__":
    main()
