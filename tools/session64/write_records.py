"""Session 64: writes task records, blocker register, falsifications, proof dependencies,
verification summary and source manifest from records_data.py.
Usage: python3 tools/session64/write_records.py"""
import hashlib
import json
import os
import re
import subprocess
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from records_data import HEAD, TASKS, BLOCKERS, FALS, INPUT, PY  # noqa: E402

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session64")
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
    return {"command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session64CriticalDerivationTest test",
            "exit_code": 0 if ok else 1, "build": "SUCCESS" if ok else "FAILURE", "classes": res,
            "log": "docs/audit/evidence/session64/logs/maven_targeted_test.log"}


def main():
    tasks = [dict(zip(KEYS, x)) for x in TASKS]
    assert [x["id"] for x in tasks] == ["T%d" % i for i in range(1679, 1745)]
    assert all(x["classification"] in OK for x in tasks)
    ids = {x["id"] for x in tasks}
    edges = [[d, x["id"]] for x in tasks for d in x["dependencies"]]
    assert all(d in ids for d, _ in edges)
    counts = {}
    for x in tasks:
        counts[x["classification"]] = counts.get(x["classification"], 0) + 1
    rec = dict(HEAD, theme="Native CDT dynamics, dimensional phase transitions, RVM-chi_D-radion, temporal order, spinor/continuum/matter bottlenecks",
               catalogue="4020 -> 4034 operations, 143 builders",
               workstream_counts={"phase_transitions T1696-T1703": 8, "rvm T1704-T1709": 6, "time_crystal T1710-T1714": 5},
               status_counts=counts, tasks=tasks)
    dump(rec, "TASK1679_PLUS_TASK_RECORDS.json")
    dump(dict(HEAD, blockers=[dict(zip(["id", "previous", "title", "status", "exact_reason", "missing"], b)) for b in BLOCKERS]),
         "TASK1679_PLUS_BLOCKER_REGISTER.json")
    dump(dict(HEAD, falsifications=[dict(zip(["id", "target", "finding", "consequence", "evidence"], f)) for f in FALS]),
         "TASK1679_PLUS_FALSIFICATIONS.json")
    dump(dict(HEAD, edges=edges), "docs/audit/TASK1679_PLUS_PROOF_DEPENDENCIES.json")
    py = json.load(open(os.path.join(EV, "python_verify.json")))
    summ = dict(HEAD,
                toolchain={"java": "Temurin 17.0.21.1", "maven": "3.9.11 offline", "MAVEN_OPTS": "-Xmx3g"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0,
                               "log": "docs/audit/evidence/session64/logs/maven_compile.log"},
                maven_targeted=maven_targeted(),
                python={"script": PY, "result": py.get("result"), "checks": "%s/%s" % (py.get("n_pass"), py.get("n_checks")),
                        "output": "docs/audit/evidence/session64/python_verify.json"},
                registration_audit="docs/audit/evidence/session64/logs/registration_audit.json (14/14)",
                fixture_checks={"sync_native_catalog.py --check": 0, "coverage.py --check": 0, "git diff --check": 0},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_full_suite": "NOT_RUN_RESOURCE_LIMIT",
                         "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                note="Development javac probes outside Maven fixed asserted values; they are not test evidence. *.log files are git-ignored and shipped in the delivery folder.",
                catalogue={"before": "4020 / 143", "after": "4034 / 143"})
    dump(summ, "docs/audit/TASK1679_PLUS_VERIFICATION_SUMMARY.json")
    files = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-mo", "--exclude-standard"], text=True).split()
    man = {"input_head": INPUT, "files": {}}
    for x in sorted(set(files)):
        p = os.path.join(ROOT, x)
        if os.path.isfile(p) and not x.endswith("TASK1679_PLUS_SOURCE_MANIFEST.json"):
            man["files"][x] = hashlib.sha256(open(p, "rb").read()).hexdigest()
    dump(man, "docs/audit/TASK1679_PLUS_SOURCE_MANIFEST.json")
    print(counts, "manifest", len(man["files"]), summ["maven_targeted"].get("classes"))


if __name__ == "__main__":
    main()
