#!/usr/bin/env python3
"""Session 97 Maven record (T7711). Builds docs/audit/evidence/session97/MAVEN_S97.json from regression97.sh outputs: one or more REG directories, each with summary.txt
(chunk|selector|exit|seconds) and <chunk>/TEST-*.xml surefire reports, and the groupimp/src tree hash each directory was run on. Later directories override earlier ones per chunk.
Usage: python3 tools/session97/maven97.py REG1=SRC_TREE_SHA [REG2=SRC_TREE_SHA ...]"""
import json, sys, xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
ORDER = ["focused", "s96", "s95", "s94", "s88_93", "s80_86", "s70_79"]
chunks = {}
for arg in sys.argv[1:]:
    reg, tree = arg.split("=", 1); reg = Path(reg)
    for line in (reg / "summary.txt").read_text().splitlines():
        p = line.split("|")
        if len(p) != 4: continue
        name, sel, ec, sec = p; t = f = e = s = 0; classes = []
        for x in sorted((reg / name).glob("TEST-*.xml")):
            r = ET.parse(x).getroot(); t += int(r.get("tests")); f += int(r.get("failures")); e += int(r.get("errors")); s += int(r.get("skipped", 0)); classes.append(r.get("name"))
        chunks[name] = {"chunk": name, "selector": sel, "tests": t, "failures": f, "errors": e, "skipped": s, "seconds": int(sec), "exit": int(ec), "src_tree": tree, "classes": classes}
out = {"session": 97, "mode": "mvn -o test (offline, module root groupimp, one JVM at a time, -Xmx5g)", "ci": "CI_NOT_RUN",
       "chunks": [chunks[c] for c in ORDER if c in chunks]}
(ROOT / "docs/audit/evidence/session97/MAVEN_S97.json").write_text(json.dumps(out, indent=1) + "\n")
print("maven97:", "; ".join(f"{c['chunk']} {c['tests']}/{c['failures'] + c['errors']}" for c in out["chunks"]))
