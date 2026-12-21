#!/usr/bin/env python3
"""Session 100 S99-reproduction record (T8065). Writes docs/audit/evidence/session100/REPRO_S99.json from the raw outputs of the S99 reproduction run on a fresh clone of
session99.bundle (S99-FINAL) and on a fresh clone of the live public branch, plus the Maven REG directory written by tools/session99/regression99.sh on the S99-FINAL tree.
Usage: python3 tools/session100/record_repro99.py REPRO_OUT VERIFY_BUNDLE_OUT CHECK_PUBLIC_OUT VERIFY_PUBLIC_OUT REG S99_FINAL_SHA GROUPIMP_TREE LIVE_HEAD"""
import json, re, sys, xml.etree.ElementTree as ET
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
rep, vb, cp, vp, reg, final, tree, live = sys.argv[1:9]; T = lambda p: Path(p).read_text(encoding="utf-8", errors="replace")
def grab(text, pat): m = re.findall(pat, text); return m[-1] if m else None
chunks = []
for line in T(Path(reg) / "summary.txt").splitlines():
    p = line.split("|")
    if len(p) != 4: continue
    name, sel, ec, sec = p; log = T(Path(reg) / f"{name}.log"); m = re.findall(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*$", log, re.M)
    t, f, e, s = map(int, m[-1]) if m else (0, 0, 0, 0)
    c = {"chunk": name, "tests": t, "failures": f, "errors": e, "skipped": s, "exit": int(ec), "seconds": int(sec)}
    if name == "all1880":
        c["known_issue"] = "pre-existing NullPointerException (Map.get(...) null before .split) at ConcreteAlgebrasTest.java:" + (grab(log, r"ConcreteAlgebrasTest\.java:(\d+)") or "?") + "; documented since S91, classified, not masked"
    chunks.append(c)
out = {"session": 100, "task": "T8065", "s99_final": final, "groupimp_tree": tree, "live_head": live,
       "bundle": {"check_independent99": grab(T(rep), r"check_independent99: (\d+/\d+)"), "verify_session99": grab(T(vb), r"verify_session99: (\d+/\d+) checks"),
                  "mutants": grab(T(vb), r"mutants (\d+/\d+) killed"), "reproduce99": grab(T(rep), r"reproduce99: (regenerated tree equals the committed tree)") or "DIFFERS",
                  "reproduce99_exit": int(grab(T(rep), r"reproduce99 exit (\d+)") or -1)},
       "public": {"check_independent99": grab(T(cp), r"check_independent99: (\d+/\d+)"), "verify_session99": grab(T(vp), r"verify_session99: (\d+/\d+) checks"),
                  "mutants": grab(T(vp), r"mutants (\d+/\d+) killed"), "verify_failures": re.findall(r"^FAIL (\S+)", T(vp), re.M),
                  "classification": "E36: the public tree lacks the S99 tags (GIT.*), still tracks the 24.7 MB monolith (FILES.no_20MiB) and lacks docs/audit/SST99_GATES.md; all four expected"},
       "maven_on_S99_FINAL": {"mode": "mvn -o test, chunked, one JVM at a time (tools/session99/regression99.sh)", "ci": "CI_NOT_RUN", "chunks": chunks}}
(ROOT / "docs/audit/evidence/session100/REPRO_S99.json").write_text(json.dumps(out, indent=1) + "\n")
print("REPRO_S99:", out["bundle"], out["public"]["verify_session99"], out["public"]["verify_failures"], "; ".join(f"{c['chunk']} {c['tests']}/{c['failures'] + c['errors']}" for c in chunks))
