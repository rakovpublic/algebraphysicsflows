"""Generate the Session 37 per-file source manifest (exact SHA-256 provenance).

Scope: groupimp/src, groupimp/pom.xml, tools and mathematics-coverage.json, restricted to
source-like extensions. Includes tracked files plus untracked files that are not ignored.
The aggregate hash is sha256 over newline-joined sorted "path sha256" lines.
"""
import hashlib
import json
import subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
EXTS = {".java", ".py", ".tsv", ".json", ".xml", ".properties"}


def in_scope(path: Path) -> bool:
    text = path.as_posix()
    if path.name == "mathematics-coverage.json" or path.as_posix().startswith("mathematics-coverage/"):  # sharded since S94 (T7202)
        return True
    if text == "groupimp/pom.xml":
        return True
    return (text.startswith("groupimp/src/") or text.startswith("tools/")) and path.suffix in EXTS


def git_lines(*args: str):
    return subprocess.check_output(["git", *args], cwd=ROOT, text=True).splitlines()


files = set()
for name in git_lines("ls-files"):
    path = Path(name)
    if in_scope(path) and (ROOT / path).exists():
        files.add(path.as_posix())
for name in git_lines("ls-files", "--others", "--exclude-standard"):
    path = Path(name)
    if in_scope(path) and (ROOT / path).exists():
        files.add(path.as_posix())

entries = {name: hashlib.sha256((ROOT / name).read_bytes()).hexdigest() for name in sorted(files)}
aggregate = hashlib.sha256("\n".join(f"{name} {digest}" for name, digest in entries.items()).encode()).hexdigest()
changed = sorted(line[3:] for line in git_lines("status", "--porcelain")
                 if len(line) > 3 and in_scope(Path(line[3:])))

data = {
    "session": 37,
    "date": "2026-12-11",
    "input_head": "b17c5c0be40411ed4ba3c8ca393d837323f44e37",
    "output": "additive uncommitted Session37 work on top of committed Session36 (b17c5c0); no commit/push/ancestry change",
    "source_freeze_filter": sorted(EXTS),
    "tested_source_file_count": len(entries),
    "aggregate_sha256": aggregate,
    "aggregate_scope": "sha256 over newline-joined sorted 'path sha256' lines",
    "changed_or_new_vs_head": changed,
    "changed_or_new_count": len(changed),
    "tested_source_sha256": entries,
}
(ROOT / "TASK919_PLUS_SOURCE_MANIFEST.json").write_text(
    json.dumps(data, indent=1, ensure_ascii=False) + "\n", encoding="utf-8", newline="\n")
print("files", len(entries), "aggregate", aggregate, "changed", len(changed))
for name in changed:
    print(" ", name)
