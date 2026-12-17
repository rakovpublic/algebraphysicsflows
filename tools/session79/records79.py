"""Session 79 task records: assembles records79_ac (Blocks A-C) and records79_dh (Blocks D-H); helpers and enum in records79_head."""
import sys
from collections import Counter
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parent))
from records79_head import ENUM, PATHS, SUBLABELS, STATS, LORENTZ, title, star
from records79_ac import R_AC
from records79_dh import R_DH

R = R_AC + R_DH


def records(fill=None):
    fill = fill or {}
    out = []
    for (n, v, sub, cond, path, struct, stats, lor, ad, pr, res, ev, nxt) in R:
        assert v in ENUM and v != "OPEN", n
        assert path in PATHS and stats in STATS and lor in LORENTZ and (sub is None or sub in SUBLABELS), n
        assert (sub is not None) == (v == "NO_GO"), n
        assert (cond is not None) == (v == "CONDITIONAL"), n
        for k, val in fill.items(): res = res.replace(k, val)
        r = {"task": "T%d" % n, "title": title(n), "star": star(n), "verdict": v, "path": path, "struct": struct,
             "statistics": stats, "lorentz": lor, "author_decision": ad, "prereg": pr, "result": res, "evidence": ev, "next_dependency": nxt}
        if sub:
            r["sublabel"] = sub
        if cond:
            r["conditional_on"] = "CONDITIONAL_ON[%s]" % ", ".join(cond)
        out.append(r)
    assert [r["task"] for r in out] == ["T%d" % n for n in range(4491, 4661)], "ids must be T4491..T4660 once, in order"
    return out


def budget(recs):
    c = {p: sum(r["path"] == p for r in recs) for p in PATHS}
    ok = c["P7"] >= 102 and c["P8"] + c["P9"] <= 25 and c["P1"] <= 17
    return {"counts": c, "limits": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "ok": ok,
            "star_tasks": sum(r["star"] for r in recs),
            "star_open": [r["task"] for r in recs if r["star"] and r["verdict"] == "OPEN"],
            "star_blocked": [r["task"] for r in recs if r["star"] and r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]}


if __name__ == "__main__":
    recs = records()
    b = budget(recs)
    print(b)
    assert b["ok"] and not b["star_open"]
    print(Counter(r["verdict"] for r in recs))
