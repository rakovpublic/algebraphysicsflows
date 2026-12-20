#!/usr/bin/env python3
"""Rule 121 scan (S95): in t.row(TAG, ...) calls of starred tasks (TAG % 10000 + 7000*0 mapped to T(TAG mod 10000) when TAG >= 10000),
flag arguments after the tag that are integer literals, boolean literals, or of the form `identifier +/- integer`."""
import json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
STAR = {int(t["task"][1:]) for t in json.loads((ROOT / "docs/audit/evidence/session95/preregistration/TASK_PLAN_S95.json").read_text())["tasks"] if t["star"]}
BAD = [re.compile(r"^-?\d+L?$"), re.compile(r"^(true|false)$"), re.compile(r"^\w+\s*[+-]\s*\d+$")]

def split_args(s):
    out, depth, cur = [], 0, ""
    for ch in s:
        if ch in "([{": depth += 1
        if ch in ")]}": depth -= 1
        if ch == "," and depth == 0: out.append(cur.strip()); cur = ""
        else: cur += ch
    if cur.strip(): out.append(cur.strip())
    return out

def calls(text):
    for m in re.finditer(r"t\.row\(", text):
        i, depth = m.end(), 1
        while depth:
            depth += {"(": 1, ")": -1}.get(text[i], 0); i += 1
        yield text.count("\n", 0, m.start()) + 1, text[m.end():i - 1]

def scan(paths):
    hits = []
    for p in paths:
        txt = Path(p).read_text()
        for line, body in calls(txt):
            a = split_args(body)
            if not a or not re.match(r"^\d+$", a[0]): continue
            tag = int(a[0]); task = tag % 10000 if tag >= 10000 else tag
            task = task if task >= 7000 else task + 10000 * 0
            if task not in STAR: continue
            for k, x in enumerate(a[1:], 1):
                if any(b.match(x) for b in BAD): hits.append((Path(p).name, line, tag, k, x))
    return hits

if __name__ == "__main__":
    files = sys.argv[1:] or sorted(str(p) for p in (ROOT / "groupimp/src/main/java/mathematics/jordan").glob("Session95*.java"))
    h = scan(files)
    for x in h: print(*x)
    print(f"rule121: {len(h)} literal arguments in starred rows")
    sys.exit(1 if h else 0)
