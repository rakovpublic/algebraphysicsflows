#!/usr/bin/env python3
"""Session 95 telemetry recorder (T7369-T7379). Records what was actually run: Maven chunks (from surefire XML and the run summary written by the regression
driver), Lean checks (runs the Lean binary now), Python checkers (reads their JSON outputs), git facts (merge parents, PREREG order, src/main diff) and, when present,
release-check results. Writes docs/audit/evidence/session95/TASK7211_PLUS_TELEMETRY.json. It records; it does not judge.
Usage: telemetry95.py [--reg DIR] [--lean PATH] [--release DIR]"""
import json, subprocess, sys, glob, os, time
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session95"
args = sys.argv[1:]
opt = lambda k, d: args[args.index(k) + 1] if k in args else d
REG = Path(opt("--reg", "/tmp/s95reg")); LEAN = opt("--lean", "/tmp/leanx/lean-4.15.0-linux/bin/lean"); REL = Path(opt("--release", "/tmp/s95/release"))
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
old = json.loads((EV / "TASK7211_PLUS_TELEMETRY.json").read_text()) if (EV / "TASK7211_PLUS_TELEMETRY.json").exists() else {}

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

lean = {}
for f in sorted((ROOT / "formal/session95").glob("*.lean")):
    t0 = time.time(); p = subprocess.run([LEAN, f.name], cwd=f.parent, capture_output=True, text=True, timeout=900)
    lean[f.name] = {"exit": p.returncode, "seconds": round(time.time() - t0, 1), "expect_fail": "NegativeControl" in f.name, "theorems": sum(1 for l in f.read_text().splitlines() if l.startswith("theorem ")),
                    "first_error": (p.stdout + p.stderr).strip().splitlines()[0] if p.returncode else ""}
lean_version = subprocess.run([LEAN, "--version"], capture_output=True, text=True).stdout.strip() if os.path.exists(LEAN) else "not installed"

J = lambda p: json.loads(p.read_text()) if p.exists() else {}
ind = J(EV / "TASK7211_PLUS_CHECK_INDEPENDENT.json"); ver = J(EV / "TASK7211_PLUS_VERIFY.json")
tags = {t: git("rev-parse", t) for t in ("S95-MERGE", "S95-PREREG", "S95-FLOW", "S95-FLOW2", "S95-RESULTS", "S95-VERIFY", "S95-FINAL", "S95-ARCH", "S95-FINAL2") if git("rev-parse", "-q", "--verify", t)}
g = {"tags": tags, "trees": {t: git("rev-parse", f"{s}^{{tree}}") for t, s in tags.items()}, "parents": {t: git("rev-list", "--parents", "-n", "1", s).split()[1:] for t, s in tags.items()},
     "prereg_is_ancestor_of_flow": subprocess.run(["git", "merge-base", "--is-ancestor", "S95-PREREG", "S95-FLOW"], cwd=ROOT).returncode == 0,
     "prereg_src_main_changes": len([l for l in git("diff", "--name-only", "S95-MERGE", "S95-PREREG").splitlines() if l.startswith("groupimp/src/main/")]),
     "flow2_src_main_files": [l for l in git("diff", "--name-only", "S95-FLOW", "S95-FLOW2").splitlines() if l.startswith("groupimp/src/")] if git("rev-parse", "-q", "--verify", "S95-FLOW2") else [],
     "arch_src_files": [l for l in git("diff", "--name-only", "S95-FINAL", "S95-ARCH").splitlines() if l.startswith("groupimp/src/")] if git("rev-parse", "-q", "--verify", "S95-ARCH") else [],
     "flow_src_main_changes": len([l for l in git("diff", "--name-only", "S95-PREREG", "S95-FLOW").splitlines() if l.startswith("groupimp/src/main/")]),
     "public": "b8f6c2687e5743a51d8dae8f1862905877a08082", "s94_final": git("rev-parse", "S94-FINAL") or "5d8c6426cd19e35a6b11f7d95873b19bdec2db62",
     "largest_tracked_bytes": max((int(l.split()[3]), l.split("\t")[1]) for l in git("ls-tree", "-r", "-l", "--full-tree", "HEAD").splitlines() if l.split()[1] == "blob"),
     "tracked_over_20MiB": [l.split("\t")[1] for l in git("ls-tree", "-r", "-l", "--full-tree", "HEAD").splitlines() if l.split()[1] == "blob" and int(l.split()[3]) > 20 * 1024 * 1024],
     "coverage_store_check": subprocess.run([sys.executable, "tools/coverage_store.py", "check"], cwd=ROOT, capture_output=True, text=True).returncode,
     }
release = {p.stem: J(p) for p in sorted(REL.glob("*.json"))} if REL.exists() else {}
out = {"session": 95, "ci": "CI_NOT_RUN", "maven": maven or old.get("maven", {}), "lean": {"version": lean_version, "dependencies": "core Lean 4.15.0, no Mathlib; S95Certificates.lean re-checks finite bookkeeping and the Rule 128 decision rule", "command": "lean <file> (from formal/session95)", "files": lean},
       "independent": {"command": "python3 tools/session95/check_independent95.py", "n": ind.get("total"), "passed": ind.get("passed")},
       "verifier": {"command": "python3 tools/session95/verify_session95.py", "n": ver.get("n"), "passed": ver.get("passed"), "mutants": ver.get("mutants"), "killed": ver.get("killed")},
       "git": g, "release": release or old.get("release", {}),
       "baseline_s94": J(EV / "preregistration/BASELINE_S95.json")}
(EV / "TASK7211_PLUS_TELEMETRY.json").write_text(json.dumps(out, indent=1) + "\n")
print("telemetry:", {k: (v["exit"], v["tests"], v["failures"], v["errors"]) for k, v in out["maven"].items()}, {k: v["exit"] for k, v in lean.items()})
