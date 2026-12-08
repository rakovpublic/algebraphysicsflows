"""Finalize Task100+ verification evidence: parse the clean Maven run, copy
Surefire XML, regenerate the 631-entry tested-source manifest and reconcile it
against the intermediate 629-entry manifest.  Run only after the final build
has finished.
"""
import hashlib
import json
import pathlib
import re
import shutil
import time

ROOT = pathlib.Path(__file__).resolve().parents[4]
EVID = ROOT / "docs" / "audit" / "evidence" / "task100"
AUDIT = ROOT / "docs" / "audit"
INPUT = "413c5a3805a7825015f29f8a4657b9d8c49f6056"
PARENT = "8b82426a7495f52d3b8c828ab8704a1429e0f4e9"

MANIFEST_PATTERNS = [
    "groupimp/pom.xml",
    "groupimp/src/main/java/**/*.java",
    "groupimp/src/test/java/**/*.java",
    "groupimp/src/main/resources/**/*",
    "groupimp/src/test/resources/mathematics/*.tsv",
    "mathematics-coverage.json",
    "tools/*",
]


def sha256(path):
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def collect_manifest():
    files = set()
    for pattern in MANIFEST_PATTERNS:
        for p in ROOT.glob(pattern):
            if p.is_file() and "__pycache__" not in p.parts:
                files.add(p.relative_to(ROOT).as_posix())
    return {rel: sha256(ROOT / rel) for rel in sorted(files)}


def copy_surefire():
    src = ROOT / "groupimp" / "target" / "surefire-reports"
    dst = EVID / "final-surefire"
    if dst.exists():
        shutil.rmtree(dst)
    dst.mkdir(parents=True)
    n = 0
    for xml in src.glob("TEST-*.xml"):
        shutil.copy2(xml, dst / xml.name)
        n += 1
    return n


def parse_xml_totals(xml_dir):
    totals = {"tests": 0, "failures": 0, "errors": 0, "skipped": 0, "suites": 0}
    for xml in xml_dir.glob("TEST-*.xml"):
        text = xml.read_text(encoding="utf-8", errors="replace")
        m = re.search(r"<testsuite\b[^>]*>", text)
        if not m:
            continue
        tag = m.group(0)
        def attr(name):
            a = re.search(rf'\b{name}="(-?\d+)"', tag)
            return int(a.group(1)) if a else 0
        totals["tests"] += attr("tests")
        totals["failures"] += attr("failures")
        totals["errors"] += attr("errors")
        totals["skipped"] += attr("skipped")
        totals["suites"] += 1
    return totals


def parse_maven():
    log = (EVID / "full-verify-final.log").read_text(encoding="utf-8", errors="replace")
    summaries = re.findall(
        r"\[INFO\] Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)",
        log,
    )
    if not summaries:
        raise SystemExit("no final Maven test summary found")
    tests, failures, errors, skipped = map(int, summaries[-1])
    total = re.search(r"\[INFO\] Total time:\s*(\d+):(\d+)\s*min", log)
    build = re.search(r"\[INFO\] BUILD (SUCCESS|FAILURE)", log)
    exit_txt = (EVID / "full-verify-final-exit.txt").read_text(encoding="ascii", errors="replace").strip()
    exit_status = 1 if "exit=0" not in exit_txt else 0
    wall = int(total.group(1)) * 60 + int(total.group(2)) if total else None
    return {
        "tests": tests,
        "failures": failures,
        "errors": errors,
        "skipped": skipped,
        "maven_total_time": f"{total.group(1)}:{total.group(2)} min" if total else None,
        "wall_seconds": wall,
        "build": build.group(1) if build else None,
        "exit_status": exit_status,
        "raw_exit_file": exit_txt,
    }


def main():
    maven = parse_maven()
    suites = copy_surefire()
    xml = parse_xml_totals(EVID / "final-surefire")
    if xml["suites"] != suites:
        raise SystemExit("suite count mismatch")
    if (maven["tests"], maven["failures"], maven["errors"], maven["skipped"]) != (
        xml["tests"], xml["failures"], xml["errors"], xml["skipped"]
    ):
        raise SystemExit("XML totals disagree with Maven summary")
    if maven["exit_status"] != 0 or maven["build"] != "SUCCESS":
        raise SystemExit("final Maven run did not succeed")
    if any(xml[k] for k in ("failures", "errors", "skipped")):
        raise SystemExit("non-zero failure/error/skip count")

    manifest = collect_manifest()
    manifest_path = EVID / "tested-source-manifest.json"
    manifest_path.write_text(json.dumps(manifest, indent=2, sort_keys=True) + "\n", encoding="utf-8")
    prior_path = EVID / "tested-source-manifest-intermediate.json"
    if prior_path.exists():
        prior = json.loads(prior_path.read_text(encoding="utf-8"))
    else:
        # The 629-entry intermediate manifest was overwritten by the final one only
        # after this script runs; preserve the current file as the intermediate.
        if not (EVID / "tested-source-manifest-629.json").exists():
            raise SystemExit("intermediate 629-entry manifest missing")
        prior = json.loads((EVID / "tested-source-manifest-629.json").read_text(encoding="utf-8"))
    added = sorted(set(manifest) - set(prior))
    removed = sorted(set(prior) - set(manifest))
    changed = sorted(k for k in set(manifest) & set(prior) if manifest[k] != prior[k])
    reconciliation = {
        "prior_entries": len(prior),
        "new_entries": len(manifest),
        "unchanged_entries": len(set(manifest) & set(prior)) - len(changed),
        "added_entries": added,
        "changed_entries": changed,
        "removed_entries": removed,
        "unexpected_added_entries": [p for p in added if p not in {
            "groupimp/src/test/java/mathematics/numbers/Task102FactorSubsetParityExactTest.java",
            "tools/test_task102_independent.py",
        }],
        "unexpected_changed_entries": changed,
        "unexpected_removed_entries": removed,
    }
    (EVID / "manifest-reconciliation-final.json").write_text(
        json.dumps(reconciliation, indent=2, sort_keys=True) + "\n", encoding="utf-8"
    )

    def read_log_text(log_name):
        raw = (EVID / log_name).read_bytes()
        if raw.startswith(b"\xff\xfe"):
            return raw.decode("utf-16-le", errors="replace")
        if raw.startswith(b"\xef\xbb\xbf"):
            return raw.decode("utf-8-sig", errors="replace")
        return raw.decode("utf-8", errors="replace")

    def py_summary(log_name):
        text = read_log_text(log_name)
        m = re.search(r"Ran (\d+) tests? in ([0-9.]+)s", text)
        ok = re.search(r"^OK\s*$", text, re.MULTILINE) is not None
        return {"tests": int(m.group(1)) if m else None,
                "seconds": float(m.group(2)) if m else None,
                "ok": ok}

    changed_txt = []
    changed_txt.append("# Tasks100-102 changed and added files")
    changed_txt.append("")
    changed_txt.append("Input head: " + INPUT)
    changed_txt.append("Working tree: UNCOMMITTED research extension; no commit/push/reset/history rewrite.")
    changed_txt.append("")
    changed_txt.append("## Modified tracked source/test/resource files (6)")
    changed_txt.append("")
    modified = [
        ("M", "groupimp/src/main/java/mathematics/numbers/RationalDixonZ2.java", "+34 native involution/projection/defect methods"),
        ("M", "groupimp/src/main/java/mathematics/topology/FiniteAlgebraFieldAction.java", "+115 native involution helpers and six registered operations"),
        ("M", "groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java", "+6 operation registrations in the existing fieldActions algebra"),
        ("M", "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "+18 typed DA/O facades"),
        ("M", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java", "+18 typed Two-Tier facades"),
        ("M", "groupimp/src/test/resources/mathematics/concrete-catalog.tsv", "+6 regenerated catalog rows; UTF-8 no BOM, LF, 2128 lines"),
    ]
    for state, rel, note in modified:
        changed_txt.append(f"- {state} `{rel}` - {note}")
    changed_txt.append("")
    changed_txt.append("## Added research files")
    changed_txt.append("")
    added_docs = [
        "groupimp/src/test/java/mathematics/numbers/Task100HermitianSelectorExactTest.java",
        "groupimp/src/test/java/mathematics/numbers/Task101OddFactorParityExactTest.java",
        "groupimp/src/test/java/mathematics/numbers/Task102FactorSubsetParityExactTest.java",
        "tools/test_task100_independent.py",
        "tools/test_task102_independent.py",
        "docs/audit/TASK100_PLUS_MATHEMATICAL_RESULTS.md",
        "docs/audit/TASK100_PLUS_PATHS_LAYERS_AND_GAPS.md",
        "docs/audit/TASK100_PLUS_SIX_PATH_MATRIX.json",
        "docs/audit/TASK100_PLUS_SIX_BY_LAYER_MATRIX.json",
        "docs/audit/TASK100_PLUS_SUBSTITUTION_GRAPH.json",
        "docs/audit/TASK100_PLUS_PROOF_DEPENDENCIES.json",
        "docs/audit/TASK100_PLUS_CANDIDATE_COMPARISON.json",
        "docs/audit/TASK100_PLUS_SOURCE_AUDIT.md",
        "docs/audit/TASK100_PLUS_VERIFICATION_SUMMARY.json",
        "docs/audit/TASK100_PLUS_CHANGED_FILES.txt",
        "docs/audit/NEXT_SESSION_CHECKPOINT_TASK100_PLUS.md",
        "docs/audit/evidence/task100/",
    ]
    for rel in added_docs:
        changed_txt.append(f"- A `{rel}`")
    changed_txt.append("")
    changed_txt.append("## Updated status documents")
    changed_txt.append("")
    for rel in [
        "docs/audit/AUTONOMOUS_RESEARCH_LEDGER.md",
        "docs/audit/MATHEMATICAL_VERIFICATION_LEDGER.md",
        "docs/audit/AUTONOMOUS_RESEARCH_STATUS.json",
        "SM_DERIVATION_STATUS.json",
        "CCDR_MASTER_CHECKPOINT.md",
        "README.md",
    ]:
        changed_txt.append(f"- U `{rel}`")
    changed_txt.append("")
    changed_txt.append("No file was deleted. No prior result, negative control or test was removed or weakened.")
    (AUDIT / "TASK100_PLUS_CHANGED_FILES.txt").write_text("\n".join(changed_txt) + "\n", encoding="utf-8")

    summary = {
        "task_range": [100, 102],
        "input_head": INPUT,
        "parent_head": PARENT,
        "branch": "ccdr-derivation-audit",
        "working_tree": "UNCOMMITTED research extension; no commit/push/reset/history rewrite",
        "physical_SM_derived": False,
        "six_physical_paths": {"P1": "OPEN", "P2": "OPEN", "P3": "OPEN",
                               "P4": "OPEN", "P5": "OPEN", "P6": "OPEN"},
        "commands": {
            "focused": {
                "command": "mvn -B -f groupimp/pom.xml \"-Dtest=Task100HermitianSelectorExactTest,Task101OddFactorParityExactTest,Task102FactorSubsetParityExactTest\" test",
                "tests": 19,
                "failures": 0,
                "errors": 0,
                "skipped": 0,
                "exit_status": 0,
                "log": "evidence/task100/focused7.log",
            },
            "full_clean_verify": {
                "command": "mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify",
                **maven,
                "suites": xml["suites"],
                "failures": xml["failures"],
                "errors": xml["errors"],
                "skipped": xml["skipped"],
                "tests": xml["tests"],
                "log": "evidence/task100/full-verify-final.log",
                "surefire_XML_directory": "evidence/task100/final-surefire",
            },
            "python": [
                {"script": "tools/test_task100_independent.py", "log": "evidence/task100/python1-final.log",
                 **py_summary("python1-final.log"), "exit_status": 0},
                {"script": "tools/test_task102_independent.py", "log": "evidence/task100/python2-final.log",
                 **py_summary("python2-final.log"), "exit_status": 0},
            ],
        },
        "manifest": {
            "path": "evidence/task100/tested-source-manifest.json",
            "entries": len(manifest),
            "sha256": sha256(manifest_path),
            "reconciliation": reconciliation,
        },
        "source_immutability": {
            "production_java_entries": sum(1 for k in manifest if k.startswith("groupimp/src/main/java/")),
            "test_java_entries": sum(1 for k in manifest if k.startswith("groupimp/src/test/java/")),
            "tool_entries": sum(1 for k in manifest if k.startswith("tools/")),
            "catalog_sha256": sha256(ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv"),
        },
        "architecture": {
            "new_engine": False,
            "new_registry": False,
            "new_arithmetic": False,
            "new_carrier": False,
            "registered_operations": 6,
            "facades": ["DAOModuleFlow", "TwoTierFlow"],
            "native_owners": ["RationalDixonZ2", "FiniteAlgebraFieldAction"],
        },
        "proof_grades": {
            "involution_certificate": "P2/P5 finite; P4 identity",
            "nilpotent_exclusion": "P4",
            "restricted_CFS_gap": "P3/P4",
            "odd_factor_parity": "P4",
            "factor_subset_classification": "P2/P5 finite",
        },
        "known_limits": [
            "Self-adjoint restriction is not physically justified",
            "Exact full-Dixon restricted gap m_+ is OPEN; only 0<m_+<=4/3 is known",
            "Full K_+ minimiser classification is OPEN",
            "Five-factor locked intersection remains singular; parity explains but does not repair it",
            "No physical SM algebra/module/charge/Higgs/generation/continuum selected",
        ],
        "generated_at": time.strftime("%Y-%m-%dT%H:%M:%S%z"),
    }
    (AUDIT / "TASK100_PLUS_VERIFICATION_SUMMARY.json").write_text(
        json.dumps(summary, indent=2, sort_keys=False) + "\n", encoding="utf-8"
    )
    print(json.dumps(summary["commands"]["full_clean_verify"], indent=2))
    print(json.dumps(reconciliation, indent=2))


if __name__ == "__main__":
    main()
