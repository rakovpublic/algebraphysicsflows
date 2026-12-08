"""Freeze the Task100 source/test/tool inputs and reconcile the prior Task091 manifest.

The entry set is exactly the 626-entry Task091 native freeze pattern: pom.xml,
every production and test Java source, the three mathematics TSV resources,
mathematics-coverage.json and every file in tools/.  New Task100 JUnit sources
and the independent Python oracle are included, so the expected count is 629.
"""
import hashlib
import json
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parents[4]
PRIOR = ROOT / "docs/audit/evidence/task091/tested-source-manifest.json"
OUT = ROOT / "docs/audit/evidence/task100/tested-source-manifest.json"
RECON = ROOT / "docs/audit/evidence/task100/manifest-reconciliation.json"


def sha256(path):
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1 << 20), b""):
            digest.update(chunk)
    return digest.hexdigest()


def entry_paths():
    paths = [ROOT / "groupimp/pom.xml"]
    paths += sorted((ROOT / "groupimp/src/main/java").rglob("*.java"))
    paths += sorted((ROOT / "groupimp/src/test/java").rglob("*.java"))
    paths += sorted(p for p in (ROOT / "groupimp/src/main/resources").rglob("*") if p.is_file())
    paths += sorted((ROOT / "groupimp/src/test/resources/mathematics").glob("*.tsv"))
    paths.append(ROOT / "mathematics-coverage.json")
    paths += sorted(p for p in (ROOT / "tools").iterdir() if p.is_file())
    return paths


def relative(path):
    return path.relative_to(ROOT).as_posix()


def main():
    manifest = {relative(path): sha256(path) for path in entry_paths()}
    manifest = dict(sorted(manifest.items()))
    OUT.write_text(json.dumps(manifest, indent=2, sort_keys=True) + "\n", encoding="utf-8")

    prior = json.loads(PRIOR.read_text(encoding="utf-8"))
    prior_set, new_set = set(prior), set(manifest)
    changed = sorted(path for path in prior_set & new_set if prior[path] != manifest[path])
    added = sorted(new_set - prior_set)
    removed = sorted(prior_set - new_set)
    reconciliation = {
        "prior_manifest": "docs/audit/evidence/task091/tested-source-manifest.json",
        "new_manifest": "docs/audit/evidence/task100/tested-source-manifest.json",
        "prior_entries": len(prior),
        "new_entries": len(manifest),
        "unchanged_entries": len(prior_set & new_set) - len(changed),
        "changed_entries": changed,
        "added_entries": added,
        "removed_entries": removed,
        "unexpected_changed_entries": [
            path for path in changed
            if path not in {
                "groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java",
                "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java",
                "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java",
                "groupimp/src/main/java/mathematics/numbers/RationalDixonZ2.java",
                "groupimp/src/main/java/mathematics/topology/FiniteAlgebraFieldAction.java",
                "groupimp/src/test/resources/mathematics/concrete-catalog.tsv",
            }
        ],
        "unexpected_added_entries": [
            path for path in added
            if path not in {
                "groupimp/src/test/java/mathematics/numbers/Task100HermitianSelectorExactTest.java",
                "groupimp/src/test/java/mathematics/numbers/Task101OddFactorParityExactTest.java",
                "tools/test_task100_independent.py",
                "docs/audit/evidence/task100/make_manifest.py",
            }
        ],
    }
    RECON.write_text(json.dumps(reconciliation, indent=2, sort_keys=True) + "\n", encoding="utf-8")
    print(f"entries={len(manifest)} changed={len(changed)} added={len(added)} removed={len(removed)}")
    print(f"unexpected_changed={reconciliation['unexpected_changed_entries']}")
    print(f"unexpected_added={reconciliation['unexpected_added_entries']}")
    return 0 if not reconciliation["unexpected_changed_entries"] and not reconciliation["unexpected_added_entries"] and not removed else 1


if __name__ == "__main__":
    sys.exit(main())
