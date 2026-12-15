"""Session 67 repository checks used by tools/coverage.py --check (T2122, T2177):
1. pax_global_header must not be tracked (it was re-added in Sessions 47, 48 and 66);
2. docs/audit/TASK2121_PLUS_TYPED_GRAPH.json validates against its JSON schema, with the extra rules
   NOT_APPLICABLE regime only on EXT nodes and evidence grade NONE only on OPEN/BLOCKED own claims.
Returns a list of error strings (empty = pass)."""
import json
import subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


def errors():
    out = []
    try:
        tracked = subprocess.run(["git", "ls-files", "--error-unmatch", "pax_global_header"], cwd=ROOT, capture_output=True, text=True).returncode == 0
    except OSError:
        tracked = False
    if tracked:
        out.append("pax_global_header is tracked (git rm --cached pax_global_header)")
    g, s = ROOT / "docs/audit/TASK2121_PLUS_TYPED_GRAPH.json", ROOT / "docs/audit/TASK2121_PLUS_TYPED_GRAPH.schema.json"
    if g.exists():
        data = json.loads(g.read_text(encoding="utf-8"))
        try:
            import jsonschema
            for e in jsonschema.Draft202012Validator(json.loads(s.read_text(encoding="utf-8"))).iter_errors(data):
                out.append("typed graph schema: %s at %s" % (e.message, "/".join(map(str, e.path))))
        except ImportError:
            out.append("typed graph schema: jsonschema not installed")
        for n in data.get("nodes", []):
            if n.get("regime") == "NOT_APPLICABLE" and n.get("kind") != "EXT":
                out.append("typed graph: NOT_APPLICABLE regime on non-extension node " + n["id"])
            if n.get("evidence_grade") == "NONE" and n.get("own_claim") not in ("OPEN", "BLOCKED"):
                out.append("typed graph: node without evidence that is not OPEN/BLOCKED: " + n["id"])
            if n.get("status") == "DERIVED" and not n.get("scope"):
                out.append("typed graph: DERIVED node without scope " + n["id"])
    return out


if __name__ == "__main__":
    e = errors()
    print("\n".join(e) if e else "typed graph schema and pax_global_header checks: PASS")
    raise SystemExit(1 if e else 0)
