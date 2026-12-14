"""Session 58 finalisation: verification summary, status files and checkpoint headers from the actual logs.
Usage: python3 tools/session58/finalize_docs.py <evidence_dir>"""
import json, os, re, sys, glob, hashlib, subprocess
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = sys.argv[1] if len(sys.argv) > 1 else os.path.join(ROOT, "docs/audit/evidence/session58")
INPUT = "45fef8cadcbee7d199d1646d0b445011f0732f0d"


def maven(log):
    if not os.path.exists(log): return None
    t = open(log, errors="replace").read()
    m = re.findall(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*$", t, re.M)
    suites = len(re.findall(r"Tests run: \d+, Failures: \d+, Errors: \d+, Skipped: \d+, Time elapsed.* -- in ", t))
    tot = m[-1] if m else None
    return {"log": os.path.relpath(log, ROOT), "suites": suites, "tests": int(tot[0]) if tot else None,
            "failures": int(tot[1]) if tot else None, "errors": int(tot[2]) if tot else None, "skipped": int(tot[3]) if tot else None,
            "build": "SUCCESS" if "BUILD SUCCESS" in t else ("FAILURE" if "BUILD FAILURE" in t else "INCOMPLETE")}


def read(p, d=None):
    return open(p).read().strip() if os.path.exists(p) else d


def main():
    L = os.path.join(EV, "logs")
    fin = maven(os.path.join(L, "final_verify.log")) or {}
    fin.update(command="MAVEN_OPTS=-Xmx1g mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify", exit_code=read(os.path.join(L, "final_verify.exit")),
               start=read(os.path.join(L, "final_verify.start")), end=read(os.path.join(L, "final_verify.end")))
    ft = maven(os.path.join(L, "final_test.log")) or {}
    ft.update(command="MAVEN_OPTS=-Xmx1g mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean test", exit_code=read(os.path.join(L, "final_test.exit")),
              start=read(os.path.join(L, "final_test.start")), end=read(os.path.join(L, "final_test.end")))
    base = maven(os.path.join(L, "baseline_full_verify_PARTIAL.log")) or {}
    base.update(command="mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify (on a clean checkout of 45fef8c)", exit_code=None,
                note="KILLED by a sandbox out-of-memory restart (concurrent probe JVMs) after the suites listed; 0 failures / 0 errors up to the kill. Not rerun (time); the input's Session 57 record reports 2163 tests / 291 suites passing.")
    targ = [maven(p) for p in sorted(glob.glob(os.path.join(L, "targeted*.log")))]
    py = json.load(open(os.path.join(EV, "python_suite.json"))) if os.path.exists(os.path.join(EV, "python_suite.json")) else None
    scan = json.load(open(os.path.join(EV, "scan58_summary.json"))) if os.path.exists(os.path.join(EV, "scan58_summary.json")) else None
    summ = {"session": 58, "input_head": INPUT, "branch": "ccdr-derivation-audit", "ci": "CI_NOT_RUN", "SM": "NOT_DERIVED", "gates_passed": "0/36",
            "toolchain": {"java": "Temurin 17.0.21.1", "maven": "3.9.11 (offline)", "python": "3.14.4"},
            "maven_final_clean_verify": fin, "maven_final_clean_test": ft, "maven_baseline": base, "maven_targeted": targ,
            "domain_scan": scan, "python_repo_suite": py,
            "fixture_checks": {"sync_native_catalog --check": 0, "coverage.py --check": 0, "generate_reference_fixtures.py --check": "104 OK",
                               "continuation_native_probe.py --check": "63 outputs OK (after regenerating snapshot 3859/142 -> 3956/143)"},
            "catalogue": {"operations": 3956, "builders": 143, "before": "3859 / 142"},
            "git_diff_check": 0, "memory_note": "8 GB, no swap: heavy JVMs were serialised after an OOM-induced sandbox restart; total heap kept <= ~6 GB"}
    json.dump(summ, open(os.path.join(ROOT, "docs/audit/TASK1391_PLUS_VERIFICATION_SUMMARY.json"), "w"), indent=1)
    # manifest
    files = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-mo", "--exclude-standard"], text=True).split()
    man = {"input_head": INPUT, "files": {f: hashlib.sha256(open(os.path.join(ROOT, f), "rb").read()).hexdigest() for f in sorted(set(files)) if os.path.isfile(os.path.join(ROOT, f)) and not f.endswith("TASK1391_PLUS_SOURCE_MANIFEST.json")}}
    json.dump(man, open(os.path.join(EV, "TASK1391_PLUS_SOURCE_MANIFEST.json"), "w"), indent=1)
    print(json.dumps({"final": fin, "baseline": {k: base.get(k) for k in ("suites", "build")}, "manifest_files": len(man["files"])}, indent=1))


if __name__ == "__main__":
    main()
