#!/usr/bin/env python3
"""Session 94 archive tool (T7205). `make REF OUTDIR [MAX_MB]`: git archive the full tree of REF, split by top-level path groups into parts below MAX_MB if needed,
and write UNION_MANIFEST.json (path, mode, blob SHA, part). `check REF OUTDIR`: re-read every part, recompute the git blob SHA and mode of every entry from the zip bytes,
and require that the union equals `git ls-tree -r --full-tree REF` exactly (no file-count approximation). Exit 0 iff equal."""
import hashlib, json, subprocess, sys, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
git = lambda *a, **k: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, check=True, **k).stdout


def lstree(ref):
    t = {}
    for line in git("ls-tree", "-r", "--full-tree", ref, text=True).splitlines():
        meta, path = line.split("\t", 1); mode, typ, sha = meta.split(); t[path] = (mode, sha)
    return t


def make(ref, outdir, max_mb):
    out = Path(outdir); out.mkdir(parents=True, exist_ok=True); T = lstree(ref); sha = git("rev-parse", ref, text=True).strip()
    # compressed-size estimate per blob (zlib level 6 ~ zip deflate), then path-ordered bins below MAX_MB
    import zlib
    paths = sorted(T); est = {}
    proc = subprocess.Popen(["git", "cat-file", "--batch"], cwd=ROOT, stdin=subprocess.PIPE, stdout=subprocess.PIPE)
    for p in paths:
        proc.stdin.write((T[p][1] + "\n").encode()); proc.stdin.flush()
        hdr = proc.stdout.readline().split(); n = int(hdr[2]); body = proc.stdout.read(n); proc.stdout.read(1)
        est[p] = min(len(zlib.compress(body, 6)), n) + 100 + 2 * len(p.encode())
    proc.stdin.close(); proc.wait()
    bins, cur, cs = [], [], 0; lim = max_mb * 1024 * 1024
    for p in paths:
        if cur and cs + est[p] > lim: bins.append(cur); cur, cs = [], 0
        cur.append(p); cs += est[p]
    if cur: bins.append(cur)
    man = {"ref": sha, "tree": git("rev-parse", f"{ref}^{{tree}}", text=True).strip(), "parts": [], "entries": []}
    for i, paths in enumerate(bins):
        name = f"algebraphysicsflows_session94_source.part{i + 1:02d}.zip" if len(bins) > 1 else "algebraphysicsflows_session94_source.zip"
        data = git("archive", "--format=zip", ref, "--", *[f":(literal){p}" for p in paths])
        (out / name).write_bytes(data)
        man["parts"].append({"name": name, "sha256": hashlib.sha256(data).hexdigest(), "bytes": len(data), "entries": len(paths)})
        man["entries"] += [{"path": p, "mode": T[p][0], "blob": T[p][1], "part": name} for p in sorted(paths)]
    (out / "UNION_MANIFEST.json").write_text(json.dumps(man, indent=0) + "\n")
    print(f"{len(bins)} part(s), {len(T)} entries")


def check(ref, outdir):
    out = Path(outdir); man = json.loads((out / "UNION_MANIFEST.json").read_text()); T = lstree(ref); got = {}
    for part in man["parts"]:
        data = (out / part["name"]).read_bytes(); assert hashlib.sha256(data).hexdigest() == part["sha256"], part["name"]
        with zipfile.ZipFile(out / part["name"]) as z:
            for info in z.infolist():
                if info.is_dir(): continue
                body = z.read(info); unix = info.external_attr >> 16; ftype = unix & 0o170000
                mode = "120000" if ftype == 0o120000 else ("100755" if unix & 0o111 else "100644")
                blob = hashlib.sha1(b"blob %d\0" % len(body) + body).hexdigest()
                assert info.filename not in got, f"duplicate {info.filename}"; got[info.filename] = (mode, blob)
    manset = {e["path"]: (e["mode"], e["blob"]) for e in man["entries"]}
    res = {"ref": git("rev-parse", ref, text=True).strip(), "parts": len(man["parts"]), "entries": len(got), "tree_entries": len(T), "union_equals_tree": got == T, "manifest_equals_tree": manset == T,
           "missing": sorted(set(T) - set(got))[:10], "extra": sorted(set(got) - set(T))[:10], "mismatched": sorted(p for p in set(T) & set(got) if T[p] != got[p])[:10],
           "manifest_sha256": hashlib.sha256((out / "UNION_MANIFEST.json").read_bytes()).hexdigest(), "part_hashes": {p["name"]: p["sha256"] for p in man["parts"]}}
    (out / "ZIP_CHECK.json").write_text(json.dumps(res, indent=1) + "\n")
    print(("PASS" if res["union_equals_tree"] and res["manifest_equals_tree"] else "FAIL") + f": {res['entries']} zip entries vs {res['tree_entries']} tree entries in {res['parts']} part(s)")
    sys.exit(0 if res["union_equals_tree"] and res["manifest_equals_tree"] else 1)


if sys.argv[1] == "make": make(sys.argv[2], sys.argv[3], float(sys.argv[4]) if len(sys.argv) > 4 else 9)
else: check(sys.argv[2], sys.argv[3])
