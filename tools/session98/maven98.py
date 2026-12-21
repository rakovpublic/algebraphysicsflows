#!/usr/bin/env python3
"""Session 98 Maven records (T7725, T7880, T7884). Builds MAVEN_S98.json (regression98.sh on the S98-FLOW groupimp tree, which FINAL leaves unchanged) and MAVEN_S97_ON_FINAL.json
(Session 97 chunks on the S98-MERGE tree, T7725) from REG directories holding summary.txt (chunk|selector|exit|seconds) and <chunk>/TEST-*.xml surefire reports.
Usage: python3 tools/session98/maven98.py S98:REG=GROUPIMP_TREE_SHA S97:REG=GROUPIMP_TREE_SHA   (either may be omitted; an omitted record is left as committed)."""
import json, sys, xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session98"
ORDER = {"S98": ["focused", "s97", "s96", "s95", "s94", "s88_93", "s80_86", "s70_79", "all1880"], "S97": ["focused", "s96", "s95", "s94", "s88_93", "s80_86", "s70_79"]}
FILE = {"S98": "MAVEN_S98.json", "S97": "MAVEN_S97_ON_FINAL.json"}
KNOWN = {"all1880": "pre-existing NullPointerException (Map.get(...) null before .split) documented since S91; reproduced in this session on the S97-FINAL groupimp tree at ConcreteAlgebrasTest:516; at line 520 on S98 because the S98 skip list adds 4 lines; not introduced by S98"}
for arg in sys.argv[1:]:
    kind, rest = arg.split(":", 1); reg, tree = rest.split("=", 1); reg = Path(reg); chunks = {}; done = False
    for line in (reg / "summary.txt").read_text().splitlines():
        if line.strip() == "DONE": done = True
        p = line.split("|")
        if len(p) != 4: continue
        name, sel, ec, sec = p; t = f = e = s = 0; classes = []
        for x in sorted((reg / name).glob("TEST-*.xml")):
            r = ET.parse(x).getroot(); t += int(r.get("tests")); f += int(r.get("failures")); e += int(r.get("errors")); s += int(r.get("skipped", 0)); classes.append(r.get("name"))
        chunks[name] = {"chunk": name, "selector": sel, "tests": t, "failures": f, "errors": e, "skipped": s, "seconds": int(sec), "exit": int(ec), "classes": classes, **({"known_issue": KNOWN[name]} if name in KNOWN else {})}
    out = {"session": 98, "record": kind, "groupimp_tree": tree, "mode": "mvn -o test (offline, module root groupimp, one JVM at a time, -Xmx5g; Temurin 17.0.21.1, Maven 3.9.11)", "ci": "CI_NOT_RUN",
           "complete": done, "chunks": [chunks[c] for c in ORDER[kind] if c in chunks], "missing": [c for c in ORDER[kind] if c not in chunks]}
    (EV / FILE[kind]).write_text(json.dumps(out, indent=1) + "\n")
    print(f"maven98 {kind}:", "; ".join(f"{c['chunk']} {c['tests']}/{c['failures'] + c['errors']}" for c in out["chunks"]), "missing", out["missing"])
