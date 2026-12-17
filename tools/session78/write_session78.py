#!/usr/bin/env python3
"""Session 78 (T4321-T4490, structural mode AD-13, close-out of the S74-S78 strategy) document writer. Reads the Java typed-graph export
docs/audit/TASK4321_PLUS_TYPED_GRAPH.json (mathematics.topology.Session78TypedGraph), the evidence metadata in docs/audit/evidence/session78, the task
records (tools/session78/records78.py, titles verbatim from the committed prompt) and the independent-check JSON; writes the Session 78 audit documents,
registers, PATH_STATUS blocks and in-place status updates. It computes no mathematics and never reads the SM comparator (comparator codes come from the
Java STRUCT table). Pre-registered files (ledger entries, including the v11 Decision Packet) are never rewritten: computed consequences go to a separate file.
Usage: python3 tools/session78/write_session78.py
"""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session78"): sys.path.insert(0, str(ROOT / d))
import records78  # noqa: E402
from graph71 import Ev, PATHS  # noqa: E402

AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session78"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "f4cdfe22"); PREREG = git("rev-parse", "6ee648fc"); S77TIP = git("rev-parse", "cd82deed")
S77RES = git("rev-parse", "9bec4f9b"); S77PRE = git("rev-parse", "58f39808")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session78/ops78.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
def dump(p, obj): p.parent.mkdir(parents=True, exist_ok=True); p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def write(p, lines): p.parent.mkdir(parents=True, exist_ok=True); p.write_text("\n".join(lines).rstrip() + "\n", encoding="utf-8")
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def meta(name):
    f = EV / name; out = {}
    if f.exists():
        for l in f.read_text().split("\n"):
            if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out

# ------------------------------------------------------------------------------------------------ inputs
G = json.loads((AUD / "TASK4321_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
G77 = json.loads((AUD / "TASK4151_PLUS_TYPED_GRAPH.json").read_text())
EXT = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; AU = {x for x in EXT if nodes[x]["adoption"] != "NONE"}
ST = G["struct_table"]["states"]; A = ST["author"]; X = ST["all_extensions"]
cm, fm, tm, lm = meta("compile_official.meta"), meta("focused_maven.meta"), meta("typed_graph_export.meta"), meta("line_constancy_44.meta")
compile_txt = "clean offline, exit %s, %s s" % (cm.get("exit", "NOT_RUN"), cm.get("elapsed_s", "-"))
focused = ("PASS %s, exit 0, %s s" % (fm.get("result", "").split(" (")[0], fm.get("elapsed_s"))) if fm.get("exit") == "0" else "exit %s (%s)" % (fm.get("exit", "NOT_RUN"), fm.get("result", "-"))
vj = EV / "verify_session78.json"; VER = json.loads(vj.read_text()) if vj.exists() else None
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:60] for c in VER["checks"] if not c["pass"]))) if VER else "run once after the result commit (docs/audit/evidence/session78/verify_session78.json, reported in the handoff addendum)"
IND = json.loads((EV / "check_independent78.json").read_text())
recs = records78.records(); BUD = records78.budget(recs); SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs)
assert BUD["ok"] and not BUD["star_open"], BUD
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": "%d/%d" % (IND["passed"], IND["total"]),
        "line_constancy_44_evidence": ("exit %s, %s s" % (lm.get("exit"), lm.get("elapsed_s"))) if lm else "NOT_RUN"}
R = {r["task"]: r for r in recs}
TIMING = {"source": "development runs of the registered operations through DAOModuleFlow typed flows (one JVM, JDK 17, -Xmx3g), before the official runs; official Maven timing in focused_maven.meta",
          "line-constancy-78 mode 0 ([3,3], [4,3], reduction certificate)": 3.6, "line-constancy-78 mode 1 (admissibility, refinement)": 2.1,
          "line-constancy-78 mode 2 ([4,4] evidence; official evidence run)": lm.get("elapsed_s", "NOT_RUN"),
          "line-stabiliser-78 modes 0-3": 0.7, "octonion-unit-78 modes 0-3": 6.1, "maxiso-fold-78 modes 0-2": 4.2, "whitney-transport-78 modes 0-3": 9.6,
          "selector-normal-78 modes 0-2": 0.25, "fermionic-map-78 modes 0-1": 0.46, "family-routes-78": 0.03,
          "Session78CriticalDerivationTest (official focused run)": 27.52}

# ------------------------------------------------------------------------------------------------ STRUCT re-evaluation (comparator codes from the Java table)
def struct(E):
    ev = Ev(nodes, set(E)); out = {}
    for p in PATHS:
        tier = "STRUCT78" if p in ACTIVE else "STRUCT"; blocking = []; allg = True; onlyc = True; codes = {}
        for s in range(1, 12):
            i = "%s.%s.S%d" % (p, tier, s); st = ev.status(i); orb = any(nodes[x]["orbit"] for x in ev.cone(i)); cc = A[p]["components"]["S%d" % s]["comparator"]
            if st == 0: code, lab = (1, "ORBIT_INVARIANT") if orb else (0, "NATIVE")
            elif st == 1: code, lab = 2, "CONDITIONAL_ON[" + ", ".join(sorted(ev.cd[i])) + "]"
            else:
                labels = sorted({nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"})
                code, lab = (3, "NO_GO[" + "|".join(labels) + "]") if labels else (4, "OPEN")
            if not (code <= 1 and cc in (0, 1)): allg = False; blocking.append("S%d" % s)
            if code >= 3 or cc >= 2: onlyc = False
            codes["S%d" % s] = lab
        out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if allg else "STRUCTURAL_SM_CONDITIONAL" if onlyc else "BLOCKED", "blocking": blocking, "codes": codes}
    return out
def struct_md(p):
    L = ["| Comp | Author | All extensions | Native witness (comparator) | Author blockers |", "|---|---|---|---|---|"]
    for s in range(1, 12):
        k = "S%d" % s; a, x = A[p]["components"][k], X[p]["components"][k]
        w = a.get("witness", "-"); cc = {0: "", 1: " (match)", 2: " (MISMATCH)", 3: " (no comparator entry)"}[a["comparator"]]
        L.append("| %s | %s | %s | %s | %s |" % (k, a["status"], x["status"], w + cc, ", ".join("`%s`" % b for b in a.get("blockers", [])[:6]) or "-"))
    L += ["", "Outcome: author **%s**, all extensions **%s**." % (A[p]["outcome"], X[p]["outcome"])]
    return L
def repair(p):
    tags = set(); bl = set()
    for k, c in X[p]["components"].items():
        if c["code"] == 2: tags |= set(t.split(":")[0] for t in c.get("tags", []))
        if c["code"] >= 3: bl |= set(c.get("blockers", []))
    return sorted(tags), sorted(bl)
scen = {"author": struct(AU), "all_extensions": struct(EXT), "no_extension": struct(set())}
same = all(scen[k][p]["outcome"] == ST[k][p]["outcome"] for k in ("author", "all_extensions") for p in PATHS)
single = {}
for x in EXT:
    if x in AU: continue
    s = struct(AU | {x}); single[x[2:]] = {p: {"outcome": s[p]["outcome"], "blocking": len(s[p]["blocking"])} for p in ACTIVE}
REPAIR = {p: dict(zip(["extensions", "blocking_nodes_all_extensions"], repair(p))) for p in ACTIVE}
bgx = struct(AU | {"X.X22_BG.P7", "X.X20.P7"})
S11V1 = None
S11_77 = G77["struct_table"]["states"]["author"]["P7"]["components"]["S11"]
P7MIN = ["A1 or (X22, X23b) — selection axioms (T4166)", "X23a — author definition of the interpolant (AD-2)",
         "A3 — one line per star; by line constancy (T4336) only needed across equal-label edges", "X10 — representative convention (T4174)",
         "X17-min — complement choice for Whitney transport (T4370)", "X22-BG + X20 — normal-fluctuation carrier with bosonic statistics (T4394–T4396)",
         "fermionic MAP candidate (a): Witt splitting + graviGUT Lorentz embedding (T4419)", "X16.P7 — a family mechanism (no route, T4439; target-shaped)"]
dump(AUD / "TASK4321_PLUS_SCENARIO_MATRIX.json", {
    "session": 78, "basis": BASE, "generator": "tools/session78/write_session78.py (Python re-evaluation of the Java typed graph v13; comparator codes from the Java table)",
    "python_matches_java_outcomes": same, "states": {k: {p: v[p] for p in PATHS} for k, v in scen.items()},
    "author_plus_single_extension_struct": single, "counterfactual_author_plus_X22_BG_and_X20": {p: bgx[p] for p in ACTIVE}, "minimum_repair_sets": REPAIR, "p7_minimum_premise_set": P7MIN,
    "s11_versions": {"Session 77 operative S11-ALG (P7.STRUCT77.S11)": {"status": S11_77["status"], "blockers": S11_77.get("blockers", [])},
                     "Session 78 S11-ALG (P7.STRUCT78.S11 via P7.L4.s11_78)": {"author": A["P7"]["components"]["S11"]["status"], "blockers": A["P7"]["components"]["S11"].get("blockers", []), "all_extensions": X["P7"]["components"]["S11"]["status"]},
                     "S11-DYN (deferred, AD-13)": "not evaluated"},
    "s10_models": {"homogeneous-space connection data": "native (Session 77 T4196)", "Whitney-path transport": "native along pencils; complement choice: CONDITIONAL_ON[X17-min] (T4370)"},
    "n_gates": {"author": dict(zip(["derived", "conditional", "fail"], GA)), "all_extensions": dict(zip(["derived", "conditional", "fail"], GX))},
    "note": "STRUCT never promotes N-gates; frozen P2-P6 rows use their Session 71 STRUCT nodes without upgrade; structural mode (AD-13): no dynamics evaluated; CORRESPONDENCE nodes never enter a STRUCT cone."})

# ------------------------------------------------------------------------------------------------ typed graph schema / md / proof dependencies
schema = json.loads((AUD / "TASK4151_PLUS_TYPED_GRAPH.schema.json").read_text())
schema["title"] = "Session 78 nine-path typed graph v13 (Java export)"; schema.setdefault("properties", {})["session"] = {"const": 78}
dump(AUD / "TASK4321_PLUS_TYPED_GRAPH.schema.json", schema)
kinds = Counter(n["kind"] for n in G["nodes"]); s78 = [n for n in G["nodes"] if n["session"] == 78]
TGM = ["# Session 78 typed graph v13 (T4321–T4490)", "", "Generated from `mathematics.topology.Session78TypedGraph` (Java source of truth); %d nodes, %d edges, %d violations; Python re-propagation matches Java outcomes: **%s**." % (G["n_nodes"], G["n_edges"], len(G["violations"]), same), "",
       "Node kinds: " + ", ".join("%s %d" % kv for kv in sorted(kinds.items())) + ".", "",
       "Changed versus the Session 77 author state: " + (", ".join("`%s` %s" % kv for kv in G.get("changed_vs_session77_author", {}).items()) or "none") + ".", "",
       "Wiring: STRUCT78 (P7) consumes `P7.L4.selection_chain78` (line constancy + reduction + conventions; premises A1-or-(X22, X23b), X23a, A3, X10), `P7.L1.s10_78` (any-of: Session 77 S10 | Whitney transport needing X.X17), `P7.L5.families78`, and for S11 `P7.L4.s11_78` = any-of(AD-11 row `P7.L4.AD11_S11_STRUCTURAL` [X25], `P7.L4.s11_bg78` [SHARED.normal78, X.X22_BG.P7, X.X20.P7]). New EXT nodes X.X22_CFG.P7, X.X22_BG.P7, X.X_MAXISO.P7, X.X27_FOLD.P7 have adoption NONE. CORRESPONDENCE nodes `COIN.CORR78.*` are label-only (no dependants).", "",
       "## Session 78 nodes", "", "| id | kind | own claim | author | all extensions |", "|---|---|---|---|---|"] + \
      ["| `%s` | %s | %s | %s | %s |" % (n["id"], n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"]) for n in s78] + ["", "## Minimum repair sets (all-extensions tags / blocking nodes)", ""]
for p in ACTIVE: TGM += ["- **%s**: extensions %s; blockers %s" % (p, ", ".join(REPAIR[p]["extensions"]) or "-", ", ".join(REPAIR[p]["blocking_nodes_all_extensions"][:12]) or "-")]
TGM += ["", "P7 minimum non-native premise set (T4458): " + "; ".join(P7MIN) + "."]
write(AUD / "TASK4321_PLUS_TYPED_GRAPH.md", TGM)
dump(AUD / "TASK4321_PLUS_PROOF_DEPENDENCIES.json", {"session": 78, "generator": "typed graph v13 closure", "nodes": {n["id"]: {"all_of": n["all_of"], "any_of": n["any_of"], "own_claim": n["own_claim"], "source": n["source"]} for n in s78},
    "struct78": {p: {k: {"author": A[p]["components"][k]["status"], "all_extensions": X[p]["components"][k]["status"]} for k in A[p]["components"]} for p in ACTIVE}})

# ------------------------------------------------------------------------------------------------ extension register v13, packet consequences
reg77 = json.loads((AUD / "TASK4151_PLUS_EXTENSION_REGISTER.json").read_text())
ext = []
for e in reg77["extensions"]:
    e = dict(e); gid = "X." + e["id"]
    if gid in nodes: e["adoption"] = nodes[gid]["adoption"]
    e["struct78_nodes_conditional_on_it"] = sorted(i for i in nodes if re.fullmatch(r"P\d\.STRUCT78\.S\d+", i) and any(t.split(":")[0] == e["id"] for t in X[i.split(".")[0]]["components"][i.split(".")[-1]].get("tags", [])))
    e.pop("struct77_nodes_conditional_on_it", None); ext.append(e)
known = {e["id"] for e in ext}
for gid in EXT:
    if gid[2:] not in known:
        ext.append({"id": gid[2:], "adoption": nodes[gid]["adoption"], "resolution": nodes[gid].get("resolution", "-"), "scope": nodes[gid].get("scope", ""), "session_added": 78, "note": nodes[gid]["source"]})
dump(AUD / "TASK4321_PLUS_EXTENSION_REGISTER.json", {"schema": "extension-register v13", "session": 78, "date": DATE, "basis_head": BASE,
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S78.json (sha256 %s)" % sha(AUD / "AUTHOR_DECISIONS_S78.json"),
    "preregistered_snapshot": "docs/audit/evidence/session78/preregistration/REGISTER_V13_ADOPTION.json",
    "adoption_changes_vs_v12": [], "added_vs_v12": ["X22_CFG.P7 (NONE; AD-14)", "X22_BG.P7 (NONE; AD-14)", "X_MAXISO.P7 (NONE; AD-15)", "X27_FOLD.P7 (NONE; AD-17)"],
    "nativeness_verdicts": {"X22_CFG.P7": "NO_GO_SCOPED as a doublet carrier: the tangent T_e C has no colour-singlet doublet (T4393)",
                            "X22_BG.P7": "NONE: native construction, transformation law and doublet support; statistics needs X20 (T4394-T4396)",
                            "X_MAXISO.P7": "NONE (AD-15): X-L implies one line per star at star level but selects a class (T4342)",
                            "X27_FOLD.P7": "NONE (AD-17): no fold datum implies A3 or is native (T4343)", "A3.P7": "NONE: needed only across equal-label edges (T4336, T4351)",
                            "X17": "NONE: Whitney transport needs a complement choice (T4370)", "X20.P7": "NONE: statistics separation of the normal field (T4396)",
                            "X16.P7": "NONE: no Session 78 family route (T4439)", "X26.P7": "frozen (AD-13)"},
    "extensions": ext})
PK = ["# Author Decision Packet v11 — computed consequences (Session 78 results)", "", "The pre-registered packet `docs/audit/TASK4321_PLUS_AUTHOR_DECISION_PACKET.md` (hash in the ledger) is unchanged; this file holds the computed consequences. No adoption state was changed by a computation.", "",
      "| Item | Binding input | Computed consequence (Session 78) | Question for the author |", "|---|---|---|---|",
      "| A3 (one line per star) | — | line constancy theorem: the line is constant along every distinct-label edge (0 violations on [3,3], [4,3], [4,4]); A3 is needed only across equal-label edges (T4336, T4351) | adopt A3 in this reduced form? (Q-77.2, carried) |",
      "| X-MAXISO | AD-15 NO | X-L maximum (13) attained exactly by the 13 one-line star sets: X-L ⇒ A3 at star level; X-P does not (max 14 on 3 single-neighbour sets) (T4342) | — (not adopted) |",
      "| X27.FOLD | AD-17 | Spin(9) / point / line folds: none implies A3, none native (T4343); fold-address dictionary is correspondence only (T4344) | — |",
      "| octonionic unit | — | line ↔ (V6, J6) and point ↔ SU(2)_R unit proven; l does not determine an Albert unit n (T4339) | — |",
      "| S10 | AD-8 | Whitney transport native along pencils, path dependent, Abelian fixed-line holonomy; complement choice needed: CONDITIONAL_ON[X17-min] (T4366–T4371) | — |",
      "| S11 carrier | AD-14 | X22-CFG: tangent has no doublet (NO_GO_SCOPED); X22-BG: normal N_e = L-like doublet + d^c-like triplet, unique pulled-back projector: S11-ALG CONDITIONAL_ON[X22-BG, X20] (T4393–T4396) | adopt X22-BG together with X20? (Q-78.P1) |",
      "| fermionic MAP | — | (a) Witt/Fock conditional on a splitting + graviGUT Lorentz embedding; (b) falsifier: Lorentz = internal weak so(4) ideal; (c) none native; no native chirality (T4416–T4419) | adopt candidate (a)? (Q-78.P2) |",
      "| families | AD-6 | spin-taste NO_GO_SCOPED (vector-like), crystallographic BLOCKED (no native object), three lines NO_GO_SCOPED; no route (T4439) | — |",
      "| D1 / D1-1F | AD-16 | D1 not reached (T4459); D1-1F CONDITIONAL on the explicit premise set, classification only (T4460) | — |"]
write(AUD / "TASK4321_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md", PK)

# ------------------------------------------------------------------------------------------------ task records, registers
dump(ROOT / "TASK4321_PLUS_TASK_RECORDS.json", {"session": 78, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": BASE, "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)",
    "SM": "NOT_DERIVED", "structural_sm": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "gates_passed": "%d/54" % GA[0],
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S78.json", "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "next_task": "T4491",
    "enum": records78.ENUM, "no_go_sublabels": records78.SUBLABELS, "statistics_tags": records78.STATS, "path_tags": records78.PATHS,
    "title_source": "bold lead of each task in docs/prompts/SESSION78_PROMPT_T4321-T4490.md, verbatim with the star marker removed", "verdict_counts": dict(SC), "path_counts": dict(PC_), "verification": VERI, "records": recs})
BLK = [{"task": r["task"], "verdict": r["verdict"], "reason": r["result"], "next_dependency": r["next_dependency"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]
BLK += [{"task": "T4339 (ii)-(iii)", "verdict": "PARTIALLY_PROVEN sub-item", "reason": "octonionic-unit form of the line needs an Albert unit datum outside l (Stab(l) has no fixed vector on A0)", "next_dependency": "native unit or author definition"}]
dump(ROOT / "TASK4321_PLUS_BLOCKER_REGISTER.json", {"session": 78, "blocked": BLK, "open": [{"task": r["task"], "reason": r["result"]} for r in recs if r["verdict"] == "OPEN"]})
dump(ROOT / "TASK4321_PLUS_FALSIFICATIONS.json", {"session": 78, "falsifications": [], "refuted_candidate_implications": [
    {"id": "X-P (max non-constant stabiliser) => A3", "task": "T4342", "prereg": "PR-MAXISO-1 @ %s" % PREREG[:8], "result": "refuted: the X-P maximum 14 is attained by 3 single-neighbour sets, not by the one-line class; X-L does imply one line per star"},
    {"id": "a fold datum => A3", "task": "T4343", "prereg": "PR-FOLD-1 @ %s" % PREREG[:8], "result": "refuted: Spin(9) fold has no fixed point; the point fold needs the line; the line fold gives no point"},
    {"id": "X22-CFG (tangent fluctuations) carries a doublet", "task": "T4393", "prereg": "PR-NM-1 @ %s" % PREREG[:8], "result": "refuted: T_e C = nu^c + e^c + u^c + Q has no colour-singlet doublet"},
    {"id": "three spatial lines => three families", "task": "T4438", "prereg": "PR-FAM-78 @ %s" % PREREG[:8], "result": "refuted: the direction multiplicity is the SO(3) vector (does not commute with rotations); line constancy gives one line per component"},
    {"id": "candidate (b) so4_sigma = spacetime Lorentz", "task": "T4417", "prereg": "PR-KD-1 @ %s" % PREREG[:8], "result": "FALSIFIER: identifies Lorentz with the internal weak so(4) ideal containing the g'' su(2); W iso Lambda(C^4) only for the spin-left action (reported prominently)"}],
    "confirmed_predictions": [{"prereg": "PR-LINE-2", "task": "T4336", "result": "0 line-constancy violations on [3,3], [4,3], [4,4]"},
                              {"prereg": "PR-WPT-1", "task": "T4369", "result": "fixed-line holonomy Abelian (1-dim central)"}, {"prereg": "PR-NM-1", "task": "T4393", "result": "normal doublet present"}],
    "note": "No pre-registered hypothesis was FALSIFIED as a task verdict in Session 78; refuted candidate implications are recorded with their scoped NO_GO / PROVEN records."})
dump(AUD / "TASK4321_PLUS_PATH_BUDGET.json", {"session": 78, "counts": dict(PC_), "rules": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "satisfied": BUD["ok"],
    "per_task": {r["task"]: r["path"] for r in recs}})

# ------------------------------------------------------------------------------------------------ baseline, evidence, verification summary, manifest
dump(AUD / "TASK4321_PLUS_BASELINE.json", {"session": 78, "input_head_live": BASE, "branch": "ccdr-derivation-audit", "preregistration_commit": PREREG,
    "session77_tip": S77TIP, "session77_results_commit": S77RES, "session77_prereg_commit": S77PRE,
    "session77_recovery": "EXACT from session77.bundle (tip cd82deed); merged as second parent of the prereg commit; refs session74/75/76-results fetched",
    "upload_hygiene": {"pax_global_header": "absent from tree, index and worktree", "hygiene_only_paths_vs_live": 43},
    "source_hashes": {f: sha(ROOT / f) for f in ["docs/prompts/SESSION78_PROMPT_T4321-T4490.md", "docs/audit/AUTHOR_DECISIONS_S78.json", "docs/audit/STRUCTURAL_MODE_S78.md", "groupimp/pom.xml"]},
    "session77_verification_recorded": {"compile": "21.7 s exit 0", "focused": "47/47 in 344.1 s", "python": "21/21", "verify77": "13/13", "operations": 4260, "typed_graph_v12": "1012 nodes / 2080 edges / 0 violations"},
    "starting_struct": "identical to Session 77: gate BLOCKED on all nine paths (author and all-extensions)",
    "toolchain": {"jdk": "17.0.21.1", "maven": "3.9.11", "mode": "offline (-o)"},
    "verification_budget_plan": ["one clean offline compile", "one focused Maven invocation (S78 + S77/76/75/74/73/72/71 critical + catalogue)", "one [4,4] line-constancy evidence run", "one check_independent78.py run", "one verify_session78.py run"]})
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session78/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta", "typed_graph_export.meta",
       "line_constancy_44.log.txt", "line_constancy_44.meta", "check_independent78.json")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*"))
dump(AUD / "TASK4321_PLUS_EVIDENCE_BUNDLE.json", {"session": 78, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE],
    "preregistration_ledger": evf("docs/audit/TASK4321_PLUS_PREREGISTRATION_LEDGER.json"),
    "timing": TIMING, "comparator_isolation": "verify_session78 comparator check (grep + mutation)", "independent_python": "docs/audit/evidence/session78/check_independent78.json",
    "development_runs_disclosed": "check_independent78.py was exercised during development with its output redirected to /tmp (CHECK78_OUT); only the single official run is committed",
    "verifier": "docs/audit/evidence/session78/verify_session78.json (written by the single verifier run)"})
dump(AUD / "TASK4321_PLUS_VERIFICATION_SUMMARY.json", {"session": 78, "compile_official": dict(cm, log="docs/audit/evidence/session78/compile_official.log.txt"), "focused_maven": dict(fm, log="docs/audit/evidence/session78/focused_maven.log.txt"),
    "typed_graph_export": tm, "line_constancy_44_evidence": dict(lm, log="docs/audit/evidence/session78/line_constancy_44.log.txt"),
    "independent_python": {"tool": "tools/session78/check_independent78.py", "result": "%d/%d" % (IND["passed"], IND["total"])},
    "verifier": {"command": "python3 tools/session78/verify_session78.py --bundle session78.bundle", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "python_matches_java_struct": same})
changed = sorted(set(git("diff", "--name-only", PREREG).split()) | set(l[3:] for l in subprocess.run(["git", "status", "--porcelain", "-uall"], cwd=ROOT, capture_output=True, text=True).stdout.split("\n") if l.strip()))
dump(AUD / "TASK4321_PLUS_SOURCE_MANIFEST.json", {"session": 78, "basis": PREREG, "files": [{"path": f, "sha256": sha(ROOT / f) if (ROOT / f).is_file() else "DELETED"} for f in changed
    if "SOURCE_MANIFEST" not in f and "evidence/session78" not in f and "VERIFICATION_SUMMARY" not in f and "UPLOAD_" not in f and "__pycache__" not in f]})

# ------------------------------------------------------------------------------------------------ mathematical results, gap register, new documents, structural report
def rl(t): r = R[t]; return "- **%s. %s** — %s%s: %s" % (t, r["title"], r["verdict"], ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else ""), r["result"])
def rows(ns): return [rl("T%d" % n) for n in ns]
BLOCKS = [("B — selection reduction (★ T4336–T4345)", 4336, 4365), ("C — Whitney-path transport and S10 (AD-8)", 4366, 4390), ("D — selector tangent / normal carrier, S11-ALG (AD-14)", 4391, 4415),
          ("E — fermionic MAP", 4416, 4435), ("F — families", 4436, 4455), ("G — integration, P8 / P9 / P1", 4456, 4475), ("H — STRUCT, records, verification", 4476, 4490)]
MR = ["# Session 78 mathematical results (T4321–T4490, structural mode)", "", "Every row is a certificate row of a registered `CCDRFinitePath.*-78` operation reached through its DAOModuleFlow typed flow and asserted in `Session78CriticalDerivationTest`, unless marked otherwise. Independent Python: %d/%d (`check_independent78.json`)." % (IND["passed"], IND["total"]), ""]
for name, a, b in BLOCKS:
    MR += ["## Block " + name, ""] + [rl("T%d" % n) for n in range(a, b + 1) if R["T%d" % n]["verdict"] != "PROVEN_AND_IMPLEMENTED"] + [""]
write(AUD / "TASK4321_PLUS_MATHEMATICAL_RESULTS.md", MR)
GR = ["# Session 78 gap register", "", "## Carried gaps", "", "- T4002 (line selection by dynamics): frozen by AD-13 (X26.P7).",
      "- T4078 / T4250 (pi0 of the stabiliser): third deferral closed as BLOCKED_WITH_EXACT_REASON (T4440): needs a native group-level K.",
      "- T4168(b) (octonionic-unit characterisation): line ↔ (V6, J6) and point ↔ SU(2)_R unit proven; the unit form needs an Albert unit datum outside l (T4339, PARTIALLY_PROVEN).", "",
      "## New in Session 78", "", "- A3 reduced: needed only across equal-label edges (T4336, T4351).", "- Fermionic MAP candidate (b) falsified as a Lorentz identification (T4417).", "",
      "## BLOCKED_WITH_EXACT_REASON (%d)" % SC["BLOCKED_WITH_EXACT_REASON"], ""] + ["- **%s** %s — next: %s" % (r["task"], r["result"][:300], r["next_dependency"]) for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"] + \
     ["", "## OPEN (%d)" % SC["OPEN"], ""] + ["- **%s. %s**" % (r["task"], r["title"]) for r in recs if r["verdict"] == "OPEN"] + \
     ["", "## PARTIALLY_PROVEN (%d)" % SC["PARTIALLY_PROVEN"], ""] + ["- **%s** %s" % (r["task"], r["result"][:300]) for r in recs if r["verdict"] == "PARTIALLY_PROVEN"] + \
     ["", "## NO_GO (scoped)", ""] + ["- **%s** [%s] %s" % (r["task"], r["sublabel"], r["result"][:240]) for r in recs if r["verdict"] == "NO_GO"]
write(AUD / "TASK4321_PLUS_GAP_REGISTER.md", GR)
write(AUD / "TASK4321_PLUS_SELECTION_REDUCTION.md", ["# Session 78 selection reduction (P7, T4336–T4365)", "",
      "Terminology (T4333): *colinear* = q(x, y) = 0 = dim(L_x ∩ L_y) = 3 (the pencil is pure); *Jordan collinear* = colinear and h-orthogonal.", "",
      "Chain: definitions → line constancy → reduction → conventions → left-right reading → octonionic unit → orbit invariance → X-MAXISO / fold → premises.", "",
      "## 1. Line constancy and reduction", ""] + rows((4336, 4337, 4348, 4349, 4350, 4351)) + ["", "## 2. Conventions, left-right reading, u(1) bookkeeping", ""] + rows((4332, 4338, 4340, 4346)) +
      ["", "## 3. Octonionic unit and orbit invariance", ""] + rows((4339, 4341, 4347)) + ["", "## 4. Selection criteria", ""] + rows((4342, 4343, 4344, 4352)) +
      ["", "## 5. Premises", ""] + rows((4345, 4364)) + ["", "Errata: " + R["T4361"]["result"]])
write(AUD / "TASK4321_PLUS_STABILISER_CONVENTIONS.md", ["# Stabiliser conventions (Session 78, audit L3)", "",
      "| Object | dim in so(10) | dim in k = so(10) ⊕ u(1) |", "|---|---|---|", "| e1 | 24 | 25 |", "| [e1] | 25 | 26 |", "| l | 15 | 16 |", "| (e1, l) | 12 | 13 |", "| ([e1], l) | 13 | 14 |",
      "| ([e1], [e2]) | 13 | 14 |", "| (e1, e2) | 11 | 12 |", "| (e1, [e2]) | 12 | 13 |", "",
      "- g'' (12) = Stab_so10(e1, l) = Stab_k([e1], [e2]) ∩ ker Tr_W ∩ ker Tr(P½(e1) ·); Stab_k(p) = H (13).",
      "- Charge convention: labels are eigenvalues of −iX; T3R normalised +½ on e1, B−L = −1 on L; Y = −T3R + (B−L)/2 (standard Y = T3R_std + (B−L)/2 with T3R_std = −T3R).", "",
      "Source: `CCDRFinitePath.line-stabiliser-78` rows 4332–94332; independent Python check T4331/T4332."])
CORRL = ["# Correspondence dictionary (AD-17; label-only, no STRUCT dependants)", "",
         "Every entry is a `COIN.CORR78.*` node in typed graph v13 with no dependants; verify_session78 checks that none feeds a STRUCT cone.", "",
         "| Node | Correspondence (repository object <-> external label) | Recorded by |", "|---|---|---|"]
for n in G["nodes"]:
    if n["kind"] == "CORRESPONDENCE" or n["id"].startswith("COIN.CORR78"):
        CORRL.append("| `%s` | %s | %s |" % (n["id"], n.get("scope", "-") or "-", n["source"]))
CORRL += ["", "## Literature labels by block", ""] + ["- " + R["T%d" % n]["result"] for n in (4360, 4386, 4412, 4431, 4450)] + ["", "Fold-address dictionary: " + R["T4344"]["result"]]
write(AUD.parent / "audit/CORRESPONDENCE_DICTIONARY.md", CORRL)
head = ("**Session 78 CURRENT (T4321–T4490) — input `f4cdfe22` + Session 77 tip `cd82deed`, structural mode (2026-12-17), close-out of S74–S78:** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author and all-extensions); %d/54 N-gates; no three-family claim; D1 not reached; D1-1F CONDITIONAL (classification only).** "
        "Block B: line-constancy theorem (0 violations on [3,3], [4,3], [4,4]) — A3 needed only across equal-label edges; reduction to line components + point fields; left-right reading su3 + su2_L + su2_R + u(1); Y = −T3R + (B−L)/2; X-L ⇒ A3 at star level (X-MAXISO not adopted); no fold implies A3. "
        "Block C: Whitney transport native along pencils, path dependent, Abelian holonomy; S10 CONDITIONAL_ON[X17-min]. "
        "Block D: tangent = 10 + 1 (no doublet, X22-CFG NO_GO_SCOPED); normal = L-like doublet + d^c-like triplet; S11-ALG CONDITIONAL_ON[X22-BG, X20]. "
        "Block E: no native fermionic MAP; candidate (b) falsified as Lorentz. Block F: no family route. +%d operations (4260 -> %d)." % (GA[0], len(NEW_OPS), len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; [4,4] evidence %s; independent Python %d/%d; verify_session78 %s. Full suites NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, VERI["line_constancy_44_evidence"], IND["passed"], IND["total"], verify, CI)
nextl = "Next: T4491 — author decisions Q-78.P1 (X22-BG + X20), Q-78.P2 (fermionic MAP (a)) and Q-77.2 (A3 across equal-label edges); a native group-level K (pi0); dynamics only after an author decision lifting AD-13."
CLOSE_L = ["# Strategy close-out S74–S78 (structural)", "", head, "", verline, "", "## Bottlenecks", ""] + rows((4472,)) + ["", "## P7 minimum premise set", ""] + ["- " + x for x in P7MIN] + \
          ["", "## D1 / D1-1F", ""] + rows((4459, 4460, 4461, 4462)) + ["", "## S6 ledger S72–S78", ""] + rows((4436, 4437, 4438, 4439, 4441)) + \
          ["", "## Next-phase register", ""] + rows((4473,)) + ["", "## Author decisions used", "", "AD-1..AD-17 (docs/audit/AUTHOR_DECISIONS_S78.json); questions Q-78.P1, Q-78.P2 in the packet consequences."]
write(AUD / "STRATEGY_CLOSEOUT_S74_S78.md", CLOSE_L)
SR = ["# Session 78 structural SM report (T4321–T4490)", "", head, "", verline, "", "## 1. Selection reduction (★ T4336–T4345)", ""] + rows(range(4336, 4346)) + \
     ["", "## 2. S10: Whitney-path transport (AD-8)", ""] + rows(range(4366, 4372)) + \
     ["", "## 3. S7 / S11-ALG: selector tangent / normal carrier (AD-14)", ""] + rows(range(4391, 4397)) + rows((4400, 4401, 4402)) + \
     ["", "S11 versions: Session 77 operative S11-ALG = %s; Session 78 = %s (author), %s (all extensions); S11-DYN not evaluated (AD-13)." % (S11_77["status"], A["P7"]["components"]["S11"]["status"], X["P7"]["components"]["S11"]["status"]),
      "", "## 4. Fermionic MAP", ""] + rows(range(4416, 4424)) + ["", "## 5. Families", ""] + rows((4436, 4437, 4438, 4439, 4440, 4441, 4443)) + \
     ["", "## 6. Native versus conditional STRUCT per active path", ""]
for p in ACTIVE: SR += ["### " + p, ""] + struct_md(p) + [""]
SR += ["## 7. Cross-path (P8 / P9 / P1)", ""] + rows((4354, 4379, 4405, 4426, 4445, 4464, 4466, 4420, 4425, 4468)) + \
      ["", "## 8. D1, D1-1F and the one-family theorem", ""] + rows((4458, 4459, 4460, 4461, 4462, 4463)) + ["", "## 9. Highest-impact bottleneck per active path", "",
       "- **P7**: author decisions on X22-BG + X20 (carrier), fermionic MAP (a), and A3 across equal-label edges; X16 remains target-shaped (no route).",
       "- **P8**: no interpolation / background on its own data (T4464).", "- **P9**: octonionic unit not native (T4466).", "- **P1**: MAP.CDT_dynamics -> P7 only (T4468).", "", nextl]
write(AUD / "TASK4321_PLUS_STRUCTURAL_SM_REPORT.md", SR)
STATS_MD = ["# Session 78 statistics audit", "", "| Tag | Tasks |", "|---|---|"] + ["| %s | %s |" % (t, ", ".join(r["task"] for r in recs if r["statistics"] == t) or "-") for t in records78.STATS] + \
    ["", "- Labels, lines, points, stars and the tangent / normal spaces are bosonic selector data; the normal field N_e = W / T is bosonic only with X20 (T4396).",
     "- The W content is tagged FERMIONIC_W; its realisation as a fermion field needs the fermionic MAP (candidate (a), not native, T4419); bosonic selector copies are never counted as families (T4448)."]
write(AUD / "TASK4321_PLUS_STATISTICS_AUDIT.md", STATS_MD)

# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION78 STRUCT STATUS (generated by tools/session78/write_session78.py; do not edit) -->"; END = "<!-- END SESSION78 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old_s = f.read_text()
    rs = [r for r in recs if r["path"] == p]
    Lp = [BEG, "", "## Session 78 — STRUCT gate S1–S11 (T4321–T4490; input %s; structural mode, S11 per AD-11 / AD-14)" % BASE[:8], ""] + struct_md(p) + ["", ("Session 78 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs) + ".") if rs else "Frozen path: STRUCT carried from its Session 71 nodes without upgrade.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ report, handoff, upload checklist, in-place status
stars = [r for r in recs if r["star"]]
REP = ["# Session 78 report — T4321–T4490 (structural mode, S74–S78 close-out)", "", head, "", verline, "", "## ★ outcomes (none OPEN)", ""] + [rl(r["task"]) for r in stars] + \
      ["", "## Block A", ""] + rows(range(4321, 4336)) + ["", "## Verdict counts", "", ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks).", "",
       "Path budget: " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + " (P7 ≥ 102, P8+P9 ≤ 25, P1 ≤ 17: satisfied).", "",
       "- NO_GO: " + ", ".join("%s[%s]" % (r["task"], r["sublabel"]) for r in recs if r["verdict"] == "NO_GO") + ".",
       "- CONDITIONAL: " + ", ".join("%s %s" % (r["task"], r.get("conditional_on", "")) for r in recs if r["verdict"] == "CONDITIONAL") + ".",
       "- BLOCKED_WITH_EXACT_REASON: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + ".",
       "- PARTIALLY_PROVEN: " + ", ".join(r["task"] for r in recs if r["verdict"] == "PARTIALLY_PROVEN") + ".", "- FALSIFIED: none. OPEN: none.", "",
       "**Falsifier (prominent):** " + R["T4417"]["result"], "",
       "Process note: during development the independent Python check exposed a hypercharge sign convention (labels are eigenvalues of −iX); the Java base (Session78Base.iTimes) and the Python model were aligned before any result was recorded. Development checker runs wrote only to /tmp.", "",
       "Main report: `docs/audit/TASK4321_PLUS_STRUCTURAL_SM_REPORT.md`; reduction: `docs/audit/TASK4321_PLUS_SELECTION_REDUCTION.md`; close-out: `docs/audit/STRATEGY_CLOSEOUT_S74_S78.md`; records: `TASK4321_PLUS_TASK_RECORDS.json`.", "", "## Next", "", nextl]
write(ROOT / "SESSION78_REPORT_T4321_PLUS.md", REP)
IMPORT = "git fetch session78.bundle session78:session78 && git checkout ccdr-derivation-audit && git merge --ff-only session78 && git push origin ccdr-derivation-audit"
write(ROOT / "SESSION78_HANDOFF.md", ["# Session 78 handoff", "", head, "", verline, "", "- Next task pointer: **T4491**. " + nextl,
      "- Commits: S78-PREREG `%s` (prompt, AUTHOR_DECISIONS_S78.json, STRUCTURAL_MODE_S78.md, 8 principle files, register v13 snapshot, packet v11, ledger; merge of live `%s` with the Session 77 tip `%s` as second parent; no code); result commit S78-RESULTS and the verifier record on top." % (PREREG[:8], BASE[:8], S77TIP[:8]),
      "- Primary delivery: `session78.bundle` = `%s..session78` plus refs `session77` (cd82deed), `session76-results` (202e9853), `session75-results` (4a80296a), `session74-results` (92de968e). Import: `%s`." % (BASE[:8], IMPORT),
      "- Fallback: source ZIP (git archive of the final tree, no .git, no pax_global_header) + patch text; after upload run `python3 tools/session78/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .` (see `docs/audit/UPLOAD_CHECKLIST.md`).",
      "- Adoption states: unchanged. New EXT nodes X22_CFG.P7, X22_BG.P7, X_MAXISO.P7, X27_FOLD.P7 with adoption NONE; X26.P7 frozen (AD-13).",
      "- Decision questions Q-78.P1, Q-78.P2 (and carried Q-77.2): `docs/audit/TASK4321_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.",
      "- Verifier: `python3 tools/session78/verify_session78.py --bundle session78.bundle`.", "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`."])
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 78 CURRENT" in s:
        s = re.sub(r"\*\*Session 78 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session78.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 77 CURRENT", "## Session 77 (historical)", 1).replace("**Session 77 CURRENT", "**Session 77 (historical)", 1)
    m = re.search(r"\n## Session 77 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 78 CURRENT — T4321–T4490 on f4cdfe22 + cd82deed, 2026-12-17 (structural mode: selection reduction, Whitney transport, normal carrier, fermionic MAP, families; S74–S78 close-out)")
replace_current("SM_DERIVATION_PROGRESS.md", "Session 78 CURRENT — T4321–T4490 on f4cdfe22 + cd82deed, 2026-12-17")
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 78 CURRENT" in s: s = re.sub(r"> \*\*Session 78 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 77 CURRENT" in s: s = s.replace("> **Session 77 CURRENT", "> " + head + "\n\n> **Session 77 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION78_T4321_PLUS_ON_f4cdfe22_STRUCTURAL_CLOSEOUT", "current_path": "P7 selection reduction (line constancy), Whitney transport (S10), selector normal carrier (S11-ALG), fermionic MAP, families; S74-S78 close-out",
          "current_task_id": "T4321-T4490 (Session 78 complete)", "current_task_status": "SM NOT_DERIVED; STRUCT BLOCKED on all paths; %d/54 N-gates; D1 not reached; D1-1F CONDITIONAL (classification)" % GA[0],
          "last_completed_action_id": "Session78 (T4321-T4490); no physical promotion", "last_source_change": "+%d operations (4260 -> %d); Session78 Base/Reduction/Transport/Carrier/Fermion/TypedGraph/StructGate" % (len(NEW_OPS), len(cat)),
          "last_successful_test": focused, "next_task_id": "T4491", "current_input_head": BASE})
S["session78"] = {"struct": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "n_gates_author": GA, "n_gates_all_extensions": GX, "verification": VERI, "ci": CI,
                  "full_suites": "NOT_RUN_RESOURCE_LIMIT", "verdict_counts": dict(SC), "path_counts": dict(PC_), "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)"}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")
print("wrote Session 78 documents; verdicts", dict(SC), "; paths", dict(PC_), "; python==java:", same, "; verify:", verify)
