"""Session 65: writes task records, blocker register, falsifications, proof dependencies,
verification summary and source manifest from records_data.py.
Usage: python3 tools/session65/write_records.py"""
import hashlib
import json
import os
import re
import subprocess
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from records_data import HEAD, TASKS, BLOCKERS, FALS, INPUT, PY  # noqa: E402

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session65")
OK = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL",
      "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
KEYS = ["id", "title", "classification", "statement", "domain_and_assumptions", "dependencies", "source_references",
        "test_evidence", "independent_verification", "physical_meaning", "limitation_next"]


def dump(obj, rel):
    with open(os.path.join(ROOT, rel), "w") as f:
        json.dump(obj, f, indent=1, ensure_ascii=False)
        f.write("\n")


def maven_targeted():
    log = os.path.join(EV, "logs/maven_targeted_test.log")
    if not os.path.exists(log):
        return {"build": "NOT_RUN"}
    t = open(log, errors="replace").read()
    res = {}
    for m in re.finditer(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+), Time elapsed: ([\d.]+) s.*? in (\S+)", t):
        res[m.group(6)] = {"tests": int(m.group(1)), "failures": int(m.group(2)), "errors": int(m.group(3)),
                           "skipped": int(m.group(4)), "seconds": float(m.group(5))}
    ok = "BUILD SUCCESS" in t
    return {"command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session65CriticalDerivationTest test",
            "exit_code": 0 if ok else 1, "build": "SUCCESS" if ok else "FAILURE", "classes": res,
            "log": "docs/audit/evidence/session65/logs/maven_targeted_test.log"}


def main():
    tasks = [dict(zip(KEYS, x)) for x in TASKS]
    assert [x["id"] for x in tasks] == ["T%d" % i for i in range(1745, 1821)]
    assert all(x["classification"] in OK for x in tasks)
    ids = {x["id"] for x in tasks}
    edges = [[d, x["id"]] for x in tasks for d in x["dependencies"]]
    assert all(d in ids for d, _ in edges)
    counts = {}
    for x in tasks:
        counts[x["classification"]] = counts.get(x["classification"], 0) + 1
    rec = dict(HEAD, theme="Native action and measure identifiability, exact local move layers, non-stacked causal ensemble, extended transfer, refinement/radion/species/six-path audits",
               catalogue="4034 -> 4044 operations, 143 builders",
               workstream_counts={"action T1752-T1762": 11, "measure T1763-T1770": 8, "local_layers T1771-T1774": 4, "nonstacked T1775-T1782": 8, "extended_transfer T1783-T1790": 8, "refinement_phase_rvm T1791-T1800": 10, "radion_species T1801-T1808": 8, "graph_ledger T1809-T1816": 8},
               status_counts=counts, tasks=tasks)
    dump(rec, "TASK1745_PLUS_TASK_RECORDS.json")
    dump(dict(HEAD, blockers=[dict(zip(["id", "previous", "title", "status", "exact_reason", "missing"], b)) for b in BLOCKERS]),
         "TASK1745_PLUS_BLOCKER_REGISTER.json")
    dump(dict(HEAD, falsifications=[dict(zip(["id", "target", "finding", "consequence", "evidence"], f)) for f in FALS]),
         "TASK1745_PLUS_FALSIFICATIONS.json")
    dump(dict(HEAD, edges=edges), "docs/audit/TASK1745_PLUS_PROOF_DEPENDENCIES.json")
    py = json.load(open(os.path.join(EV, "python_verify.json")))
    summ = dict(HEAD,
                toolchain={"java": "Temurin 17.0.21.1", "maven": "3.9.11 offline", "MAVEN_OPTS": "-Xmx3g"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0,
                               "log": "docs/audit/evidence/session65/logs/maven_compile.log"},
                maven_targeted=maven_targeted(),
                python={"script": PY, "result": "PASS" if py.get("passed") == py.get("total") else "FAIL", "checks": "%s/%s" % (py.get("passed"), py.get("total")), "runs": "2 (run 1: 25/26, the failure was an integer-division bug in the verifier, not in Java; log python_verify_run1_verifier_bug.log)",
                        "output": "docs/audit/evidence/session65/python_verify.json"},
                registration_audit="docs/audit/evidence/session65/registration_audit.json (10/10)",
                fixture_checks={"sync_native_catalog.py --check": 0, "coverage.py --check": 0, "git diff --check": 0},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_full_suite": "NOT_RUN_RESOURCE_LIMIT",
                         "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                note="No javac probes. Expected values were taken from scratch Python prototypes (/tmp, not evidence) and confirmed by the single targeted Maven run. *.log files are git-ignored and shipped in the delivery folder.",
                catalogue={"before": "4034 / 143", "after": "4044 / 143"})
    dump(summ, "docs/audit/TASK1745_PLUS_VERIFICATION_SUMMARY.json")
    files = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-mo", "--exclude-standard"], text=True).split()
    man = {"input_head": INPUT, "files": {}}
    for x in sorted(set(files)):
        p = os.path.join(ROOT, x)
        if os.path.isfile(p) and not x.endswith("TASK1745_PLUS_SOURCE_MANIFEST.json"):
            man["files"][x] = hashlib.sha256(open(p, "rb").read()).hexdigest()
    dump(man, "docs/audit/TASK1745_PLUS_SOURCE_MANIFEST.json")
    print(counts, "manifest", len(man["files"]), summ["maven_targeted"].get("classes"))


if __name__ == "__main__":
    main()
