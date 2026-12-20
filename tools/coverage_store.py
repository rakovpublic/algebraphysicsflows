#!/usr/bin/env python3
"""Sharded storage for the mathematics coverage manifest (Session 94, T7202).

The single file mathematics-coverage.json grew past the 20 MiB per-file limit. It is now stored as
mathematics-coverage/index.json (every top-level key except "concepts", plus the ordered shard list) and
mathematics-coverage/concepts-NN.json (consecutive slices of "concepts", each a JSON list).

load() returns exactly the dictionary the old file held (same key order, same concept order); save() writes the
shards back; assemble writes the legacy single file (untracked, .gitignored) byte-identical to the old format
(json.dumps(indent=2, ensure_ascii=False) + newline). Test semantics are unchanged: the Maven test reads only
groupimp/src/test/resources/mathematics/concrete-catalog.tsv.

Usage: python3 tools/coverage_store.py [check|assemble|split [legacy.json]]
"""
import hashlib
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DIR = ROOT / "mathematics-coverage"
INDEX = DIR / "index.json"
LEGACY = ROOT / "mathematics-coverage.json"
SHARD_BYTES = 4 * 1024 * 1024      # target serialized size per shard (well below the 20 MiB limit)
LIMIT = 20 * 1024 * 1024


def dumps(obj) -> str:
    return json.dumps(obj, indent=2, ensure_ascii=False) + "\n"


def load() -> dict:
    if not INDEX.exists():                      # pre-S94 checkout: single file
        return json.loads(LEGACY.read_text(encoding="utf-8"))
    idx = json.loads(INDEX.read_text(encoding="utf-8"))
    concepts = []
    for name in idx["concept_shards"]:
        concepts.extend(json.loads((DIR / name).read_text(encoding="utf-8")))
    out = {}
    for key in idx["key_order"]:
        out[key] = concepts if key == "concepts" else idx["data"][key]
    return out


def save(data: dict) -> list:
    DIR.mkdir(exist_ok=True)
    shards, cur, size = [], [], 0
    for rec in data["concepts"]:
        n = len(dumps(rec).encode("utf-8"))
        if cur and size + n > SHARD_BYTES:
            shards.append(cur); cur, size = [], 0
        cur.append(rec); size += n
    if cur:
        shards.append(cur)
    names = [f"concepts-{i:02d}.json" for i in range(len(shards))]
    for old in DIR.glob("concepts-*.json"):
        if old.name not in names:
            old.unlink()
    for name, part in zip(names, shards):
        (DIR / name).write_text(dumps(part), encoding="utf-8", newline="\n")
    idx = {"format": "sharded mathematics coverage manifest (tools/coverage_store.py)", "key_order": list(data.keys()), "concept_shards": names,
           "concept_count": len(data["concepts"]), "legacy_sha256": hashlib.sha256(dumps(data).encode("utf-8")).hexdigest(),
           "data": {k: v for k, v in data.items() if k != "concepts"}}
    INDEX.write_text(dumps(idx), encoding="utf-8", newline="\n")
    return names


def check() -> int:
    data = load(); legacy = dumps(data).encode("utf-8")
    idx = json.loads(INDEX.read_text(encoding="utf-8"))
    ok = hashlib.sha256(legacy).hexdigest() == idx["legacy_sha256"] and len(data["concepts"]) == idx["concept_count"]
    big = [p.name for p in DIR.iterdir() if p.stat().st_size >= LIMIT]
    print(f"coverage shards {len(idx['concept_shards'])}, concepts {len(data['concepts'])}, legacy bytes {len(legacy)}, sha256 match {ok}, files >= 20 MiB: {big or 'none'}")
    return 0 if ok and not big else 1


if __name__ == "__main__":
    cmd = sys.argv[1] if len(sys.argv) > 1 else "check"
    if cmd == "split":
        src = Path(sys.argv[2]) if len(sys.argv) > 2 else LEGACY
        print("shards:", save(json.loads(src.read_text(encoding="utf-8"))))
        sys.exit(check())
    if cmd == "assemble":
        LEGACY.write_text(dumps(load()), encoding="utf-8", newline="\n"); print(f"wrote {LEGACY.name}"); sys.exit(0)
    sys.exit(check())
