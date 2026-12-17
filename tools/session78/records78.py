"""Session 78 task records: assembles records78_ab (Blocks A-C) and records78_dh (Blocks D-H); helpers and enum in records78_head."""
import sys
from collections import Counter
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parent))
from records78_head import *  # noqa: F401,F403
from records78_head import ENUM, PATHS, SUBLABELS, STATS, title, star
OP = "OPEN"
from records78_ab import R_ABC
from records78_dh import R_DH

R = R_ABC + R_DH


def records():
    out = []
    for (n, v, sub, cond, path, struct, stats, ad, pr, res, ev, nxt) in R:
        assert v in ENUM and v != OP, n
        assert path in PATHS and stats in STATS and (sub is None or sub in SUBLABELS), n
        assert (sub is not None) == (v == "NO_GO"), n
        assert (cond is not None) == (v == "CONDITIONAL"), n
        r = {"task": "T%d" % n, "title": title(n), "star": star(n), "verdict": v, "path": path, "struct": struct,
             "statistics": stats, "author_decision": ad, "prereg": pr, "result": res, "evidence": ev, "next_dependency": nxt}
        if sub:
            r["sublabel"] = sub
        if cond:
            r["conditional_on"] = "CONDITIONAL_ON[%s]" % ", ".join(cond)
        out.append(r)
    assert [r["task"] for r in out] == ["T%d" % n for n in range(4321, 4491)], "ids must be T4321..T4490 once, in order"
    return out


def budget(recs):
    c = {p: sum(r["path"] == p for r in recs) for p in PATHS}
    ok = c["P7"] >= 102 and c["P8"] + c["P9"] <= 25 and c["P1"] <= 17
    return {"counts": c, "limits": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "ok": ok,
            "star_tasks": sum(r["star"] for r in recs),
            "star_open": [r["task"] for r in recs if r["star"] and r["verdict"] == OP]}


if __name__ == "__main__":
    recs = records()
    b = budget(recs)
    print(b)
    assert b["ok"] and not b["star_open"]
    print(Counter(r["verdict"] for r in recs))
