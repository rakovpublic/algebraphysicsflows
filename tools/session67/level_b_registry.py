"""Session 67 (T2187): build docs/audit/TASK2121_PLUS_LEVEL_B_PREDICTIONS.json from plain-text conversions of
CCDR_v7_10_EN.docx and Synthesis_v3_9_EN.docx (pandoc -t plain --wrap=auto). Every numbered prediction (P1..P42 with
sub-items, combined IDs such as P10/P25, P-A01..P-A32) and every §-anchored empirical claim of the CCDR §13 list is kept as
its own entry with a verbatim excerpt and line reference; the Synthesis §10 table row (mechanism / status / decisive test /
layer) is attached when present. Structural Level-B items from the extension register v2 and the derivation records are
appended. Nothing is merged, dropped or promoted: fields not stated in the source are 'NOT_STATED_IN_SOURCE'.
Usage: python3 tools/session67/level_b_registry.py CCDR.txt SYNTHESIS.txt OUT.json"""
import json
import re
import sys

ID = r"(?:P-A\d{2}(?:-v2)?|P\d{1,2}[a-z]?(?:\s*/\s*P\d{1,2})?|§\d+\.\d+[a-z]?)"
HEAD = re.compile(r"^(%s)(?: \(v7\.8 form\))? (?:—|-) " % ID)
HEAD2 = re.compile(r"^(§\d+\.\d+[a-z]?) ")
HEAD3 = re.compile(r"^New numbered prediction (?:—|-) (P\d{1,2})\b")


def entries(lines, lo, hi, doc):
    out, cur = [], None
    for i in range(lo, hi):
        l = lines[i].rstrip()
        m = HEAD.match(l) or HEAD3.match(l) or (HEAD2.match(l) if l.startswith("§") and ("Status" in " ".join(lines[i:i + 3]) or "status" in " ".join(lines[i:i + 3])) else None)
        if m:
            if cur: out.append(cur)
            cur = {"id": re.sub(r"\s+", "", m.group(1)), "source_document": doc, "source_line": i + 1, "excerpt": l}
        elif cur is not None:
            if not l.strip():
                if len(cur["excerpt"]) > 40: out.append(cur); cur = None
                continue
            if len(cur["excerpt"]) < 1500: cur["excerpt"] += " " + l.strip()
    if cur: out.append(cur)
    return out


def table(lines):
    start = next(i for i, l in enumerate(lines) if l.strip() == "10. Complete Predictions Table")
    end = next(i for i in range(start + 5, len(lines)) if re.match(r"^1[1-9]\. [A-Z]", lines[i]))
    txt = " ".join(l.strip() for l in lines[start:end])
    rows = re.findall(r"\|\s*(%s)\s*\|(.*?)(?=\|\s*%s\s*\||$)" % (ID, ID), txt)
    out = {}
    for rid, rest in rows:
        f = [x.strip() for x in rest.split("|")]
        out[re.sub(r"\s+", "", rid)] = {"short_description": f[0] if f else "", "mechanism": f[1] if len(f) > 1 else "", "status_synthesis": f[2] if len(f) > 2 else "",
                                         "decisive_test": f[3] if len(f) > 3 else "", "falsifiability_layer": f[4] if len(f) > 4 else "", "synthesis_line": start + 1}
    return out


def status_of(x):
    m = re.search(r"\*?Status(?: \(v[\d.]+\))?:\s*([^.*]+)", x)
    return m.group(1).strip() if m else "NOT_STATED_IN_SOURCE"


def main(cpath, spath, out):
    C = open(cpath, encoding="utf-8").read().split("\n"); S = open(spath, encoding="utf-8").read().split("\n")
    ents = entries(C, 0, len(C), "CCDR_v7_10_EN.docx") + entries(S, 0, len(S), "Synthesis_v3_9_EN.docx")
    tab = table(S); seen = {}
    for e in ents:
        e["status_in_source"] = status_of(e["excerpt"])
        dec = re.search(r"Decisive(?: test)?:\s*([^.]+)", e["excerpt"]); e["decisive_test_in_source"] = dec.group(1).strip() if dec else "NOT_STATED_IN_SOURCE"
        fal = re.search(r"(?:[Ff]alsif\w*|fail threshold)[^.]*\.", e["excerpt"]); e["falsification_criterion_in_source"] = fal.group(0).strip() if fal else "NOT_STATED_IN_SOURCE"
        e["synthesis_table_row"] = tab.get(e["id"])
        seen.setdefault(e["id"], []).append(e)
    regs = []
    for k, es in seen.items():
        for j, e in enumerate(es):
            e["registry_id"] = "LB-" + re.sub(r"[^A-Za-z0-9]", "_", k) + ("" if j == 0 else "-%d" % (j + 1))
            e.update(kind="numbered prediction" if k.startswith("P") else "section-anchored empirical claim",
                     prediction_vs_retrodiction_fit_identity="UNASSESSED (classification requires the per-item derivation audit; Part 3 Block O)",
                     assumptions="see excerpt; not separately stated", free_parameters="see excerpt (nu, N, r_grain etc. as stated); not separately enumerated",
                     validation_state_session67="NOT_TESTED_IN_SESSION67 (registry only)", level="B")
            regs.append(e)
    for t in tab:
        if t not in seen:
            regs.append({"registry_id": "LB-" + re.sub(r"[^A-Za-z0-9]", "_", t), "id": t, "source_document": "Synthesis_v3_9_EN.docx", "source_line": tab[t]["synthesis_line"],
                         "excerpt": "Synthesis §10 table row only", "synthesis_table_row": tab[t], "status_in_source": tab[t]["status_synthesis"], "kind": "numbered prediction",
                         "prediction_vs_retrodiction_fit_identity": "UNASSESSED", "validation_state_session67": "NOT_TESTED_IN_SESSION67 (registry only)", "level": "B"})
    # IDs referenced in either text without a definitional entry: keep them as inline-referenced entries (first mention)
    for doc, L in (("CCDR_v7_10_EN.docx", C), ("Synthesis_v3_9_EN.docx", S)):
        for i, l in enumerate(L):
            for rid in re.findall(r"\b(P-A\d{2}|P\d{1,2}[a-z]?)\b", l):
                have = {r["id"] for r in regs} | {x for r in regs for x in r["id"].split("/")}
                if rid not in have:
                    regs.append({"registry_id": "LB-" + rid.replace("-", "_"), "id": rid, "source_document": doc, "source_line": i + 1, "excerpt": " ".join(x.strip() for x in L[max(0, i - 1):i + 2]),
                                 "kind": "numbered prediction (inline reference only; no definitional entry in this version)", "status_in_source": "NOT_STATED_IN_SOURCE",
                                 "prediction_vs_retrodiction_fit_identity": "UNASSESSED", "validation_state_session67": "NOT_TESTED_IN_SESSION67 (registry only)", "level": "B"})
    structural = [
        ("LB-S-Btest", "Intermediate-scale B-test", "B <= 0.613 vs required 0.717 (n_H <= 4)", "FALSIFIED (Session 62)", "derivation records TASK1551_PLUS (Session 62)"),
        ("LB-S-nu_eff", "nu_eff = 1 - F - c F'", "running vacuum coefficient from the radion sector", "CONDITIONAL (Session 66)", "TASK1821_PLUS records (Session 66)"),
        ("LB-S-thetaQCD", "strong-CP theta_SU(3)", "theta from the native carrier", "OPEN", "extension register v2 level_B_items"),
        ("LB-S-HiggsIsotype", "Higgs isotype weights", "relative weights of the 16 Higgs directions (3 Goldstone + 13 physical, Session 64)", "OPEN", "extension register v2 level_B_items"),
        ("LB-S-YukawaCKM", "Yukawas / CKM", "Yukawa matrices and mixing on the product candidate", "BLOCKED (B8b product triple not a valid spectral triple with first order on C(V)(x)A_F)", "extension register v2 level_B_items"),
        ("LB-S-gauge_ratios", "gauge kinetic ratios", "g3 = g2, sin^2 theta_W = 3/8 on the hypercharge ray (Session 62)", "CONDITIONAL (X6, X7b ray)", "Session 62 records"),
        ("LB-S-quartic", "Higgs quartic / mass ratio", "spectral-action trace ratio", "OPEN (T2315, Part 1 not computed)", "Session 67 T2315"),
    ]
    for rid, obs, form, st, src in structural:
        regs.append({"registry_id": rid, "id": rid[5:], "source_document": src, "source_line": None, "excerpt": form, "observable": obs, "status_in_source": st, "kind": "structural Level-B output",
                     "prediction_vs_retrodiction_fit_identity": "UNASSESSED", "validation_state_session67": st, "level": "B"})
    doc = {"session": 67, "task": "T2187", "generated_by": "tools/session67/level_b_registry.py",
           "sources": {"CCDR_v7_10_EN.docx": "pandoc plain-text conversion, line numbers refer to it", "Synthesis_v3_9_EN.docx": "pandoc plain-text conversion; §10 Complete Predictions Table parsed"},
           "rules": "every source item kept as its own entry (duplicates across the two documents kept separately, suffix -2, -3); no merge, drop or promotion; Level-B items never pass a Level-A gate",
           "n_entries": len(regs), "n_numbered_predictions": sum(1 for r in regs if r["kind"].startswith("numbered prediction")),
           "distinct_prediction_ids": sorted({r["id"] for r in regs if r["kind"].startswith("numbered prediction")}),
           "ids_absent_from_both_texts": [p for p in ["P%d" % k for k in range(1, 43)] if p not in {x for r in regs for x in r["id"].split("/")} and not any(x.startswith(p) and x[len(p):].isalpha() for r in regs for x in r["id"].split("/"))], "entries": regs}
    json.dump(doc, open(out, "w", encoding="utf-8"), indent=1, ensure_ascii=False); open(out, "a").write("\n")
    print(doc["n_entries"], "entries;", len(doc["distinct_prediction_ids"]), "distinct prediction ids")


if __name__ == "__main__":
    main(*sys.argv[1:4])
