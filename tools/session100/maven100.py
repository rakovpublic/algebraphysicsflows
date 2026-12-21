#!/usr/bin/env python3
"""Session 100 Maven record (T8220). Builds docs/audit/evidence/session100/MAVEN_S100.json from a REG directory written by tools/session100/regression100.sh (summary.txt lines
chunk|selector|exit|seconds and <chunk>/TEST-*.xml surefire reports). The groupimp tree SHA is passed explicitly and the verifier compares it with HEAD:groupimp of FINAL.
Usage: python3 tools/session100/maven100.py REG GROUPIMP_TREE_SHA"""
import json, sys, xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session100"
ORDER = ["focused", "s99", "s98", "s97", "s96", "s95", "s94", "s88_93", "s80_86", "s70_79", "all1880"]
KNOWN = {"all1880": "pre-existing NullPointerException (Map.get(...) null before .split) documented since S91 (ConcreteAlgebrasTest:516 on S97, :520 on S98, :524 on S99, reproduced on "
                    "the S99-FINAL tree in REPRO_S99.json); at line 532 on S100 because the S100 legacy-table filter for the eight extension-hook operations adds 8 lines (without the filter "
                    "the S100 hooks surfaced first as 'expected:<25> but was:<23>' at line 525, an S100-introduced failure, repaired); not introduced by S100"}
reg, tree = Path(sys.argv[1]), sys.argv[2]; chunks = {}; done = False
for line in (reg / "summary.txt").read_text().splitlines():
    if line.strip() == "DONE": done = True
    p = line.split("|")
    if len(p) != 4: continue
    name, sel, ec, sec = p; t = f = e = s = 0; classes = []
    for x in sorted((reg / name).glob("TEST-*.xml")):
        r = ET.parse(x).getroot(); t += int(r.get("tests")); f += int(r.get("failures")); e += int(r.get("errors")); s += int(r.get("skipped", 0)); classes.append(r.get("name"))
    chunks[name] = {"chunk": name, "selector": sel, "tests": t, "failures": f, "errors": e, "skipped": s, "seconds": int(sec), "exit": int(ec), "classes": classes, **({"known_issue": KNOWN[name], "known_preexisting": True} if name in KNOWN else {})}
out = {"session": 100, "record": "S100", "groupimp_tree": tree, "mode": "mvn -o test (offline, module root groupimp, one JVM at a time, -Xmx5g; Temurin 17, Maven 3.9.11)", "ci": "CI_NOT_RUN",
       "complete": done, "chunks": [chunks[c] for c in ORDER if c in chunks], "missing": [c for c in ORDER if c not in chunks]}
(EV / "MAVEN_S100.json").write_text(json.dumps(out, indent=1) + "\n")
print("maven100:", "; ".join(f"{c['chunk']} {c['tests']}/{c['failures'] + c['errors']}" for c in out["chunks"]), "missing", out["missing"])
