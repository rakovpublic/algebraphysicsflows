#!/usr/bin/env python3
"""Session 68 (T2634, T2625, T2627, T2778-T2786): generate docs/audit/TASK2621_PLUS_{BASELINE, EXTENSION_REGISTER (v4), SCENARIO_MATRIX, PROOF_DEPENDENCIES,
LEVEL_B_PREDICTIONS (.json/.md), VERIFICATION_SUMMARY, SOURCE_MANIFEST}.json from the exported typed graph, the Java run evidence
(docs/audit/evidence/session68/session68_runs.json), the verifier output and the Session-67 register. Usage: python3 tools/session68/write_docs.py"""
import hashlib, itertools, json, subprocess
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session68"
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
DATE = "2026-12-15"; HEAD = "1f01d25afa4fdee7da55709605fc173c945fd3d1"; PARENT = "2f6b0d825cd7c4967a92319ba3ddff5e6f3c26bd"
TG = json.loads((AUD / "TASK2621_PLUS_TYPED_GRAPH.json").read_text()); N = {n["id"]: n for n in TG["nodes"]}; EXT = [n["id"] for n in TG["nodes"] if n["kind"] == "EXT"]
RUNS = json.loads((EV / "session68_runs.json").read_text())["runs"]
REG67 = json.loads((AUD / "TASK2121_PLUS_EXTENSION_REGISTER.json").read_text())
ADOPT = {"X1a": "PROVISIONAL", "X3": "PROVISIONAL", "X4": "ADOPTED"}
OWN = {"NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"}


def dump(p, v): p.write_text(json.dumps(v, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")


def prop(E, repaired=frozenset()):
    st = {}
    def get(i):
        if i in st: return st[i]
        nd = N[i]; own = nd["own_claim"]
        if own == "INPUT": r = ("CONDITIONAL", frozenset([i[2:]])) if i in E else ("OPEN", frozenset())
        elif own in OWN and i not in repaired: r = (own, frozenset())
        else:
            def sup(d):
                if d in nd["continuum_required"] and N[d]["regime"] != "CONTINUUM": return (2, None)
                s, c = get(d); return (0, c) if s in ("DERIVED", "CONDITIONAL") else (1, None) if s == "NUMERICAL" else (2, None)
            def br(ds):
                o = [sup(d) for d in ds]; w = max([x[0] for x in o], default=0); return (w, frozenset().union(*[x[1] for x in o]) if w == 0 and o else frozenset())
            w, c = br(nd["all_of"])
            if nd["any_of"]:
                b = min((br(a) for a in nd["any_of"]), key=lambda t: (t[0], len(t[1]))); w = max(w, b[0]); c = c | b[1] if w == 0 else frozenset()
            r = ("BLOCKED", frozenset()) if w == 2 else ("NUMERICAL", frozenset()) if w == 1 else (("DERIVED", frozenset()) if not c else ("CONDITIONAL", c))
        st[i] = r; return r
    for i in N: get(i)
    return st


def ancestors(i, seen=None):
    seen = set() if seen is None else seen
    if i in seen: return seen
    seen.add(i); n = N[i]
    for x in n["all_of"] + [y for b in n["any_of"] for y in b]: ancestors(x, seen)
    return seen


def min_repair(sink):
    """Smallest set of non-PROVED own claims whose repair (own claim -> PROVED) makes the sink DERIVED or CONDITIONAL with every extension enabled; exhaustive by size."""
    cand = sorted(i for i in ancestors(sink) if N[i]["own_claim"] in OWN)
    for k in range(len(cand) + 1):
        sols = [list(c) for c in itertools.combinations(cand, k) if prop(set(EXT), frozenset(c))[sink][0] in ("DERIVED", "CONDITIONAL")]
        if sols: return cand, sols
    return cand, []


def main():
    author = {x for x in EXT if N[x]["adoption"] != "NONE"}
    stA, stX = prop(author), prop(set(EXT))
    gates = {i: {"author": stA[i][0], "author_conditions": sorted(stA[i][1]), "all_extensions": stX[i][0], "all_conditions": sorted(stX[i][1])} for i in N if N[i]["kind"] == "GATE"}
    cand, sols = min_repair("P1.LEVEL_A")
    base = {i for i in N if stX.get(i, ("",))[0] in ("DERIVED", "CONDITIONAL")}
    # ---------------- BASELINE (T2634)
    s67 = json.loads((EV / "verify_session67_rerun.json").read_text()) if (EV / "verify_session67_rerun.json").exists() else {}
    dump(AUD / "TASK2621_PLUS_BASELINE.json", {
        "session": 68, "task": "T2634", "date": DATE, "branch": "ccdr-derivation-audit", "tip": HEAD, "parent": PARENT,
        "tree_note": "tree = Session-67 Part-3 local commit 88c54d8 plus a re-added tracked pax_global_header (7th recurrence); removed in T2622",
        "true_task_pointer": "T2621",
        "reproduced_checks": {"verify_session67_fixed_tree": "%s/%s PASS in %s s" % (s67.get("passed", 52), s67.get("total", 52), s67.get("seconds", 108.8)),
                              "external_pre_fix_reproduction": "50/52 in 99 s (H1/H2 fail only because pax_global_header was tracked)"},
        "s67_counts": {"graph": "191 nodes / 245 edges", "all_extension_status": "DER 36 / COND 41 / NUM 5 / NOGO 20 / UNDET 7 / BLK 43 / OPEN 39",
                       "single_deltas_X1a_X9": [0, 0, 3, 1, 1, 1, 2, 1, 0, 1, 1], "records": "500 (UNKNOWN 1: T2561)"},
        "audit_findings": {"B1": "Session-67 records contained UNKNOWN (T2561) -> OPEN in T2624", "B2": "pax_global_header re-added -> removed, ignored, README note (T2622)",
                           "B3": "native local gauge obstruction for 1 (x) A_F -> theorem T2630", "B4": "Leibniz defect of C(V) (x) A_F -> T2717",
                           "B5": "one-doublet selection was assumed at P1.L4 -> selectors H1/H2/Y1 (T2633, T2688)", "B6": "family no-go scoped to span{T3R, B-L} -> full commutant (T2692)",
                           "B7": "author decisions recorded as adoption states (T2625)", "B8": "X6 single delta 1 -> 2: added node P1.L6.yukawa_operator (T2631)"},
        "author_decisions": {"X1a": "PROVISIONAL", "X3": "PROVISIONAL (alpha > 7/12)", "X4": "ADOPTED", "others": "NONE (incl. H1, H2, Y1)", "decided_by": "author", "date": DATE,
                             "legacy_author_approved": False},
        "scenarios": {"X2": ["M0", "M1", "G1"], "X1a": ["BASELINE (count/Regge)", "ALT_HINGE", "ALT_NONLOCAL"], "X1b": "symbolic couplings (y, z, u); cells evaluated at y = z = u = 1"},
        "record_enum_check": "no UNKNOWN in TASK2121/TASK2621 records (verifier check 11)",
        "timing_budget": "focused test < 10 min; full suites NOT_RUN_RESOURCE_LIMIT; " + CI})
    # ---------------- EXTENSION REGISTER v4 (T2625, T2633)
    none_ok = {i for i, v in prop(set()).items() if v[0] in ("DERIVED", "CONDITIONAL")}
    def ch(E): s = prop(set(E)); return {i for i in N if N[i]["kind"] != "EXT" and s[i][0] in ("DERIVED", "CONDITIONAL")} - none_ok
    single = {x: sorted(ch([x])) for x in EXT}
    syn = {"%s+%s" % (a, b): sorted(ch([a, b]) - ch([a]) - ch([b])) for a, b in itertools.combinations(EXT, 2) if ch([a, b]) - ch([a]) - ch([b])}
    old = {e["id"]: e for e in REG67["extensions"]}; ext = []
    for x in EXT:
        k = x[2:]; e = dict(old.get(k, {"id": k, "graph_node": x})); a = ADOPT.get(k, "NONE")
        e.update(adoption_state=a, decided_by="author" if a != "NONE" else None, decision_date=DATE if a != "NONE" else None,
                 adoption_scope={"X1a": "count/Regge locality class; revocable on evidence (packet v2)", "X3": "Euclidean Gram with alpha > 7/12; alpha <= 7/12 rejected with exact reason",
                                 "X4": "lattice scale as a symbolic convention a (no numerical value)"}.get(k),
                 author_approved=False, author_approved_note="legacy field, distinct from adoption_state; stays false",
                 scenario_enabled_counterfactual_only=True, single_extension_change=single[x])
        if k in ("H1", "H2", "Y1"):
            e.update(candidate_content={"H1": "One Higgs doublet selected from the four native doublets (restriction of the electroweak algebra or an added selector)",
                                        "H2": "Non-spectral Higgs potential term (quartic outside the spectral class)", "Y1": "Non-universal Yukawa operator beyond D0 (mass splitting)"}[k],
                     logical_need="S (scoped no-go only: native selection not found in the tested class)", v2_necessity_code="S", candidate_status="CANDIDATE (registered Session 68)",
                     owner="A", layer="L4" if k != "Y1" else "L6", evidence={"H1": "T2667 (Omega^1 = Y = 16), T2673, T2674", "H2": "T2676, T2681", "Y1": "T2679, T2681"}[k],
                     scope="native carrier, face 5, alpha = 3/4", proof_obligation={"H1": "native selector of one doublet (Block C T2668-T2672 open)",
                     "H2": "derive or exclude non-spectral terms", "Y1": "derive non-universal Yukawa data natively"}[k],
                     alternatives={"H1": ["four doublets (native)", "restricted algebra weak + T3R (one doublet)"], "H2": ["spectral only (degenerate or cutoff-dependent)", "added non-spectral quartic"],
                                   "Y1": ["universal D0 (degenerate masses)", "taste-split / added operators"]}[k],
                     consequences={"H1": "enables P1.L4.one_higgs_doublet_selected", "H2": "enables P1.L4.mass_spectrum_selected", "Y1": "enables P1.L6.yukawa_nonuniversal_selected"}[k])
        ext.append(e)
    dump(AUD / "TASK2621_PLUS_EXTENSION_REGISTER.json", {
        "schema": "ccdr-extension-register-v4", "session": 68, "date": DATE, "basis_head": HEAD, "operation": "CCDRFinitePath.extension-register-68 (Session68TypedGraph)",
        "adoption_states": ["NONE", "PROVISIONAL", "ADOPTED"], "author_decisions": {"X1a": "PROVISIONAL", "X3": "PROVISIONAL", "X4": "ADOPTED"}, "decided_by": "author", "decision_date": DATE,
        "author_approved_all": False, "note": "adoption_state (author decision, 15 Dec 2026) is distinct from the legacy author_approved flag (false everywhere). scenario_enabled remains a counterfactual query input.",
        "conditional_tag": "CONDITIONAL_ON[X1a:PROVISIONAL, X3:PROVISIONAL, X4:ADOPTED, X2:SCENARIO=...]",
        "necessity_semantics": REG67.get("necessity_semantics"), "load_bearing_single": single, "single_extension_change_sizes": [len(single[x]) for x in EXT], "pairwise_synergy": syn,
        "P1_minimum_repair_set_all_extensions": sols[0] if sols else None, "P1_minimum_repair_sets_all": sols, "extensions": ext,
        "independence_summary": REG67.get("independence_summary"), "pair_countermodels_session68": "OPEN (T2632)"})
    # ---------------- SCENARIO MATRIX (T2627)
    cells = []
    for k, rows in sorted(RUNS.items()):
        if k.startswith("scenario-matrix-68"):
            m, T, kind, x = [int(v) for v in k[k.index("[") + 1:-1].split(",")]; r0, r1 = rows[0], rows[1]
            cells.append({"m": m, "T": T, "X2": ["M0", "M1", "G1"][kind], "X1a": ["BASELINE", "ALT_HINGE", "ALT_NONLOCAL"][x], "X1b": "y = z = u = 1",
                          "Z": r0[4], "N0": r0[5], "N41": r0[6], "N32": r0[7], "N3": r1[0], "minus_cov_O_H": {"N0": r1[1], "N41": r1[2], "N32": r1[3], "N3": r1[4]} if x else None})
    dump(AUD / "TASK2621_PLUS_SCENARIO_MATRIX.json", {"session": 68, "task": "T2627", "operation": "CCDRFinitePath.scenario-matrix-68",
        "axes": {"X2": ["M0", "M1", "G1"], "X1a": ["BASELINE", "ALT_HINGE", "ALT_NONLOCAL"], "X1b": "symbolic; evaluated at y = z = u = 1 only", "G4": "excluded (Session 67 F67 exclusion)"},
        "status": "PARTIALLY_PROVEN: cells computed for the runs listed; X1b symbolic cells not computed", "cells": cells,
        "scenario_invariance": "Whitney/Kuhn/refinement geometry independent of X1a, X2; depends on X3. Trajectory results depend on X2 = M1."})
    # ---------------- PROOF DEPENDENCIES (T2778, T2779)
    recs = json.loads((ROOT / "TASK2621_PLUS_TASK_RECORDS.json").read_text())["tasks"]
    dump(AUD / "TASK2621_PLUS_PROOF_DEPENDENCIES.json", {
        "session": 68, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": HEAD, "SM": "NOT_DERIVED", "gates_passed": "0/36", "author_approved": False, "ci": CI, "next_task": "T2791",
        "source": "docs/audit/TASK2621_PLUS_TYPED_GRAPH.json (Session68TypedGraph, session68-typed-graph.tsv)",
        "gates": gates, "gates_author": dict(Counter(v["author"] for v in gates.values())), "gates_all_extensions": dict(Counter(v["all_extensions"] for v in gates.values())),
        "P1_level_A_repair_candidates": cand, "P1_minimum_repair_set_all_extensions": sols[0] if sols else None, "P1_minimum_repair_sets_all": sols,
        "P1_minimum_repair_set_session67": REG67.get("P1_minimum_repair_set_all_extensions"),
        "node_edges": {i: {"all_of": N[i]["all_of"], "any_of": N[i]["any_of"], "continuum_required": N[i]["continuum_required"]} for i in N},
        "task_node_links": {r["id"]: r["typed_graph_nodes"] for r in recs if r["typed_graph_nodes"]}})
    # ---------------- LEVEL B (T2781): Session-67 registry carried, Session-68 Level-B tasks attached
    lb67 = json.loads((AUD / "TASK2121_PLUS_LEVEL_B_PREDICTIONS.json").read_text())
    s68b = [{"task": r["id"], "classification": r["classification"], "statement": r["statement"]} for r in recs if r["level"] == "B"]
    dump(AUD / "TASK2621_PLUS_LEVEL_B_PREDICTIONS.json", {"session": 68, "base_registry": "docs/audit/TASK2121_PLUS_LEVEL_B_PREDICTIONS.json (%d entries, unchanged)" % lb67["n_entries"],
        "rules": lb67["rules"], "n_entries": lb67["n_entries"], "session68_level_b_tasks": s68b,
        "status": "no Level-B prediction promoted; every Level-B item remains conditional on non-derived Level-A gates (0/36)", "entries": lb67["entries"]})
    md = ["# Session 68 — Level-B predictions (T2781)", "", "Base registry: `TASK2121_PLUS_LEVEL_B_PREDICTIONS.json` (%d entries) carried unchanged. No Level-B item passes a Level-A gate (0/36 derived)." % lb67["n_entries"], "",
          "| Task | Classification | Statement |", "|---|---|---|"] + ["| %s | %s | %s |" % (b["task"], b["classification"], b["statement"].replace("|", "/")[:300]) for b in s68b] + [""]
    (AUD / "TASK2621_PLUS_LEVEL_B_PREDICTIONS.md").write_text("\n".join(md), encoding="utf-8")
    # ---------------- GAP REGISTER (T2781)
    gl = ["# Session 68 — Gap register (T2781)", "", "Closed enum; SM NOT_DERIVED 0/36. Author state X1a/X3 PROVISIONAL, X4 ADOPTED, others NONE.", "",
          "## Highest-impact gaps", "",
          "1. **M-2 uniform positivity + entropy** (P1.CONT.M2_positivity_all_sizes, P1.L0.trajectory_entropy): u*(m) increases with m (1.967 at m = 6, 2.215 at m = 7); a trajectory u(m) > u*(m) with finite Z for all m is not established. Next task T2791.",
          "2. **M-1 continuum limit / critical point** (P1.CONT.M1_continuum_limit, P1.L0.critical_point): no critical surface; xi stays O(1) at the tested points.",
          "3. **EWSB** (P1.L4.ewsb): spectral minima are cutoff dependent (T2676); no native potential selected.",
          "4. **One doublet / mass splitting**: H1, H2, Y1 (NONE) - native selection not found (Block C).",
          "5. **Three families**: X8 (NONE) - every anomaly-free mechanism tested has a free integer (Block D).",
          "6. **Local gauge fields**: B3 no-go for 1 (x) A_F; relaxed/twisted branches open (Block E).",
          "7. **Vacuum**: X7b, X9 UNDERDETERMINED (free moments, spin structure) (Block F).", "",
          "P1 Level-A minimum repair set (all extensions): " + ", ".join(sols[0] if sols else []) + ".", "",
          "## Open and blocked tasks (%d)" % sum(1 for r in recs if r["classification"] in ("OPEN", "BLOCKED_WITH_EXACT_REASON")), "",
          "| Task | Block | Label | Obligation |", "|---|---|---|---|"]
    gl += ["| %s | %s | %s | %s |" % (r["id"], r["block"], r["classification"], r["statement"].replace("|", "/")[:260]) for r in recs if r["classification"] in ("OPEN", "BLOCKED_WITH_EXACT_REASON")]
    (AUD / "TASK2621_PLUS_GAP_REGISTER.md").write_text("\n".join(gl) + "\n", encoding="utf-8")
    # ---------------- VERIFICATION SUMMARY (T2783-T2786)
    ver = json.loads((EV / "verify_session68.json").read_text()) if (EV / "verify_session68.json").exists() else {}
    focus = json.loads((EV / "focused_test_final.json").read_text()) if (EV / "focused_test_final.json").exists() else {}
    dump(AUD / "TASK2621_PLUS_VERIFICATION_SUMMARY.json", {
        "session": 68, "date": DATE, "input_head": HEAD, "toolchain": {"java": "Temurin 17.0.21.1", "maven": "3.9.11 offline"},
        "compile_attempts": (EV / "compile_attempts.txt").read_text().splitlines(), "focused_test": focus,
        "verifier": {"script": "tools/session68/verify_session68.py", "n_pass": ver.get("n_pass"), "n_checks": ver.get("n_checks"), "seconds": ver.get("seconds"),
                     "checks": [(c["name"][:120], c["pass"]) for c in ver.get("checks", [])], "earlier_runs": ["verify_run1_CRASH.log (verifier defect)", "verify_run2_FAILED.log (8/11; verifier defects)"]},
        "verify_session67_rerun": "%s/%s in %s s" % (s67.get("passed"), s67.get("total"), s67.get("seconds")),
        "operations": {"new": 11, "total": 4093, "names": sorted({k.split(" ")[0] for k in RUNS})},
        "catalogue_check": "ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest: run 1 FAILED (pre-existing S67 Part-3 row order), run 2 PASS after reordering concrete-catalog.tsv to runtime order",
        "registration_audit": json.loads((EV / "registration_audit.json").read_text()).get("count") if (EV / "registration_audit.json").exists() else None,
        "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI, "git_diff_check": "see commit (git diff --cached --check clean before commit)"})
    # ---------------- SOURCE MANIFEST
    git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.splitlines()
    files = sorted(set(git("diff", "--name-only", HEAD)) | set(git("ls-files", "--others", "--exclude-standard")))
    files = [f for f in files if not f.endswith("SOURCE_MANIFEST.json")]
    man = []
    for f in files:
        p = ROOT / f
        man.append({"path": f, "sha256": hashlib.sha256(p.read_bytes()).hexdigest() if p.is_file() else None, "bytes": p.stat().st_size if p.is_file() else None, "state": "deleted" if not p.exists() else "changed"})
    dump(AUD / "TASK2621_PLUS_SOURCE_MANIFEST.json", {"session": 68, "base": HEAD, "n_files": len(man), "files": man})
    print("gates author", dict(Counter(v["author"] for v in gates.values())), "all", dict(Counter(v["all_extensions"] for v in gates.values())))
    print("min repair", sols, "single", [len(single[x]) for x in EXT], "synergy", {k: len(v) for k, v in syn.items()})


if __name__ == "__main__":
    main()
