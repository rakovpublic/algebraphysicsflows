#!/usr/bin/env python3
"""Session 96 telemetry recorder (T7548-T7550). Records what was actually run: Maven chunks (from surefire XML and the run summary written by the regression
driver), Python checkers (reads their JSON outputs), git facts (merge parents, PREREG order, src/main diff) and, when present,
release-check results. Writes docs/audit/evidence/session96/TASK7381_PLUS_TELEMETRY.json. It records; it does not judge.
Usage: telemetry96.py [--reg DIR] [--release DIR]. Session 96 runs no Lean step (not required by the S96 prompt)."""
import json, subprocess, sys, glob, os, time
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session96"
args = sys.argv[1:]
opt = lambda k, d: args[args.index(k) + 1] if k in args else d
REG = Path(opt("--reg", "/tmp/s96reg")); REL = Path(opt("--release", "/tmp/s96/release"))
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
old = json.loads((EV / "TASK7381_PLUS_TELEMETRY.json").read_text()) if (EV / "TASK7381_PLUS_TELEMETRY.json").exists() else {}

maven = {}
if (REG / "summary.txt").exists():
    for line in (REG / "summary.txt").read_text().splitlines():
        if "|" not in line: continue
        name, tests, ec, sec = line.split("|")
        suites = []
        for x in sorted(glob.glob(str(REG / name / "TEST-*.xml"))):
            r = ET.parse(x).getroot()
            if r.get("name").split(".")[-1] not in {t.split("#")[0] for t in tests.split(",")}: continue
            fails = [tc.get("name") for tc in r.iter("testcase") if tc.find("failure") is not None or tc.find("error") is not None]
            suites.append({"suite": r.get("name"), "tests": int(r.get("tests")), "failures": int(r.get("failures")), "errors": int(r.get("errors")), "skipped": int(r.get("skipped")), "time_s": float(r.get("time")), "failing": fails})
        tot = {k: sum(s[k] for s in suites) for k in ("tests", "failures", "errors", "skipped")}
        err = ""
        log = REG / f"{name}.log"
        if log.exists():
            t = log.read_text(errors="replace"); i = t.find("NullPointerException")
            if i >= 0: err = t[max(0, i - 200): i + 600]
        maven[name] = {"command": f"cd groupimp && mvn -o test -Dtest=\"{tests}\" -DargLine=-Xmx5g -DfailIfNoTests=false", "exit": int(ec), "elapsed_s": int(sec), **tot, "suites": suites, "npe_excerpt": err}

J = lambda p: json.loads(p.read_text()) if p.exists() else {}
ind = J(EV / "TASK7381_PLUS_CHECK_INDEPENDENT.json"); ver = J(EV / "TASK7381_PLUS_VERIFY.json")
tags = {t: git("rev-parse", t) for t in ("S96-MERGE", "S96-PREREG", "S96-FLOW", "S96-FLOW2", "S96-RESULTS", "S96-VERIFY", "S96-FINAL") if git("rev-parse", "-q", "--verify", t)}
g = {"tags": tags, "trees": {t: git("rev-parse", f"{s}^{{tree}}") for t, s in tags.items()}, "parents": {t: git("rev-list", "--parents", "-n", "1", s).split()[1:] for t, s in tags.items()},
     "prereg_is_ancestor_of_flow": subprocess.run(["git", "merge-base", "--is-ancestor", "S96-PREREG", "S96-FLOW"], cwd=ROOT).returncode == 0,
     "prereg_src_main_changes": len([l for l in git("diff", "--name-only", "S96-MERGE", "S96-PREREG").splitlines() if l.startswith("groupimp/src/main/")]),
     "flow_src_main_changes": len([l for l in git("diff", "--name-only", "S96-PREREG", "S96-FLOW").splitlines() if l.startswith("groupimp/src/main/")]),
     "public": "54c554d083dc91f164cac0b6f8b5091051401801", "s95_final2": git("rev-parse", "S95-FINAL2") or "8bc660c5860e951c4042d91070f4a6a26eabc699",
     "post_flow_src_main_files": [l for l in git("diff", "--name-only", "S96-FLOW", "HEAD").splitlines() if l.startswith("groupimp/src/main/")],
     "largest_tracked_bytes": max((int(l.split()[3]), l.split("\t")[1]) for l in git("ls-tree", "-r", "-l", "--full-tree", "HEAD").splitlines() if l.split()[1] == "blob"),
     "tracked_over_20MiB": [l.split("\t")[1] for l in git("ls-tree", "-r", "-l", "--full-tree", "HEAD").splitlines() if l.split()[1] == "blob" and int(l.split()[3]) > 20 * 1024 * 1024],
     "coverage_store_check": subprocess.run([sys.executable, "tools/coverage_store.py", "check"], cwd=ROOT, capture_output=True, text=True).returncode,
     }
release = {p.stem: J(p) for p in sorted(REL.glob("*.json"))} if REL.exists() else {}
out = {"session": 96, "ci": "CI_NOT_RUN", "maven": maven or old.get("maven", {}),        "independent": {"command": "python3 tools/session96/check_independent96.py", "n": ind.get("total"), "passed": ind.get("passed")},
       "verifier": {"command": "python3 tools/session96/verify_session96.py", "n": ver.get("n"), "passed": ver.get("passed"), "mutants": ver.get("mutants"), "killed": ver.get("killed")},
       "git": g, "release": release or old.get("release", {}),
       "baseline_s95": J(EV / "preregistration/BASELINE_S96.json")}
(EV / "TASK7381_PLUS_TELEMETRY.json").write_text(json.dumps(out, indent=1) + "\n")
print("telemetry:", {k: (v["exit"], v["tests"], v["failures"], v["errors"]) for k, v in out["maven"].items()})
