"""Session 66: writes task records, blocker register, falsifications, proof dependencies,
verification summary and source manifest from records_data.py.
Usage: python3 tools/session66/write_records.py"""
import hashlib
import json
import os
import re
import subprocess
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from records_data import HEAD, TASKS, BLOCKERS, FALS, INPUT, PY  # noqa: E402

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session66")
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
    return {"command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session66CriticalDerivationTest test",
            "exit_code": 0 if ok else 1, "build": "SUCCESS" if ok else "FAILURE", "classes": res,
            "log": "docs/audit/evidence/session66/logs/maven_targeted_test.log", "runs": "2 (run 1: 17/18, t2011LensDirac test-expectation error (F4), log maven_targeted_test_run1.log; run 2: 18/18)"}


def main():
    tasks = [dict(zip(KEYS, x)) for x in TASKS]
    assert [x["id"] for x in tasks] == ["T%d" % i for i in range(1821, 2121)]
    assert all(x["classification"] in OK for x in tasks)
    ids = {x["id"] for x in tasks}
    edges = [[d, x["id"]] for x in tasks for d in x["dependencies"]]
    assert all(d in ids for d, _ in edges)
    WS = {}
    for lo, hi, nm in [(1821, 1835, "preflight"), (1836, 1865, "action_measure_wick_scale"), (1866, 1895, "local_moves_nonstacked"), (1896, 1925, "ccdr_rvm_kk"), (1926, 1955, "metric_whitney_dirac"), (1956, 1980, "doubled_real_structure"), (1981, 2005, "higgs_yukawa"), (2006, 2030, "hopf_lens"), (2031, 2055, "p3_cfs"), (2056, 2080, "p2_cst"), (2081, 2100, "p4_p6_two_tier"), (2101, 2120, "anomaly_crystal_integration")]:
        WS["%s T%d-T%d" % (nm, lo, hi)] = hi - lo + 1
    assert sum(WS.values()) == 300
    counts = {}
    for x in tasks:
        counts[x["classification"]] = counts.get(x["classification"], 0) + 1
    rec = dict(HEAD, theme="Action non-uniqueness on the combined ensemble, exact layer orbits, PL certificates, exact transfer inertia (M1 positivity), metric FEM / Kaehler-Dirac, radion, doubled real structure, lens / monopole indices, P2 CST, P3 rank-one CFS, Two-Tier operator algebras, anomalies, crystallography, six-path graph",
               catalogue="4044 -> 4062 operations, 143 builders",
               workstream_counts=WS,
               status_counts=counts, tasks=tasks)
    dump(rec, "TASK1821_PLUS_TASK_RECORDS.json")
    dump(dict(HEAD, blockers=[dict(zip(["id", "previous", "title", "status", "exact_reason", "missing"], b)) for b in BLOCKERS]),
         "TASK1821_PLUS_BLOCKER_REGISTER.json")
    dump(dict(HEAD, falsifications=[dict(zip(["id", "target", "finding", "consequence", "evidence"], f)) for f in FALS]),
         "TASK1821_PLUS_FALSIFICATIONS.json")
    dump(dict(HEAD, edges=edges), "docs/audit/TASK1821_PLUS_PROOF_DEPENDENCIES.json")
    py = json.load(open(os.path.join(EV, "python_verify.json")))
    summ = dict(HEAD,
                toolchain={"java": "Temurin 17.0.21.1", "maven": "3.9.11 offline", "MAVEN_OPTS": "-Xmx3g"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0,
                               "log": "docs/audit/evidence/session66/logs/maven_compile_run1.log", "note": "run 1 PASS; the subsequent lens flag fix was compiled by the targeted test run"},
                maven_targeted=maven_targeted(),
                python={"script": PY, "result": "PASS" if py.get("passed") == py.get("total") else "FAIL", "checks": "%s/%s" % (py.get("passed"), py.get("total")), "runs": "3 (run 1: crash on verifier bugs, including the detection of the Java even-p eta orientation flag error (F3), log python_verify_run1.log; run 2: 41/41, log python_verify_run2.log; run 3 final with the kmin check: 42/42)",
                        "output": "docs/audit/evidence/session66/python_verify.json"},
                registration_audit="docs/audit/evidence/session66/registration_audit.json (18/18)",
                fixture_checks={"sync_native_catalog.py --check": 0, "coverage.py --check": 0, "git diff --check": 0},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_full_suite": "NOT_RUN_RESOURCE_LIMIT",
                         "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                note="No javac probes. Expected values were taken from scratch Python prototypes (/tmp, not evidence) and confirmed by the single targeted Maven run. *.log files are git-ignored and shipped in the delivery folder.",
                catalogue={"before": "4044 / 143", "after": "4062 / 143"})
    dump(summ, "docs/audit/TASK1821_PLUS_VERIFICATION_SUMMARY.json")
    files = subprocess.check_output(["git", "-C", ROOT, "diff", "--name-only", "HEAD"], text=True).split()
    man = {"input_head": INPUT, "files": {}}
    for x in sorted(set(files)):
        p = os.path.join(ROOT, x)
        if os.path.isfile(p) and not x.endswith("TASK1821_PLUS_SOURCE_MANIFEST.json"):
            man["files"][x] = hashlib.sha256(open(p, "rb").read()).hexdigest()
    dump(man, "docs/audit/TASK1821_PLUS_SOURCE_MANIFEST.json")
    print(counts, "manifest", len(man["files"]), summ["maven_targeted"].get("classes"))


if __name__ == "__main__":
    main()
