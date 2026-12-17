#!/usr/bin/env python3
"""Session 77 (T4151-T4320, structural mode AD-13) document writer. Reads the Java typed-graph export docs/audit/TASK4151_PLUS_TYPED_GRAPH.json
(mathematics.topology.Session77TypedGraph), the evidence metadata in docs/audit/evidence/session77, the task records (tools/session77/records77.py, titles
verbatim from the committed prompt) and the independent-check JSON; writes the Session 77 audit documents, registers, PATH_STATUS blocks and in-place
status updates. It computes no mathematics and never reads the SM comparator (comparator codes come from the Java STRUCT table). Pre-registered files
(ledger entries, including the v10 Decision Packet) are never rewritten: computed consequences go to a separate file.
Usage: python3 tools/session77/write_session77.py
"""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session77"): sys.path.insert(0, str(ROOT / d))
import records77  # noqa: E402
from graph71 import Ev, PATHS  # noqa: E402

AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session77"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "d2861775"); PARENT = git("rev-parse", "d2861775^"); PREREG = git("rev-parse", "58f39808"); S76TIP = git("rev-parse", "202e9853")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session77/ops77.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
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
G = json.loads((AUD / "TASK4151_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
G76 = json.loads((AUD / "TASK3981_PLUS_TYPED_GRAPH.json").read_text())
EXT = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; AU = {x for x in EXT if nodes[x]["adoption"] != "NONE"}
ST = G["struct_table"]["states"]; A = ST["author"]; X = ST["all_extensions"]
cm, fm, tm = meta("compile_official.meta"), meta("focused_maven.meta"), meta("typed_graph_export.meta")
compile_txt = "clean offline, exit %s, %s s" % (cm.get("exit", "NOT_RUN"), cm.get("elapsed_s", "-"))
focused = ("PASS %s, exit 0, %s s" % (fm.get("result", "").split(" (")[0], fm.get("elapsed_s"))) if fm.get("exit") == "0" else "exit %s (%s)" % (fm.get("exit", "NOT_RUN"), fm.get("result", "-"))
vj = EV / "verify_session77.json"; VER = json.loads(vj.read_text()) if vj.exists() else None
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:60] for c in VER["checks"] if not c["pass"]))) if VER else "run once after the result commit (docs/audit/evidence/session77/verify_session77.json, reported in the handoff addendum)"
IND = json.loads((EV / "check_independent77.json").read_text())
recs = records77.records(); BUD = records77.budget(recs); SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs)
assert BUD["ok"] and not BUD["star_open"], BUD
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": "%d/%d" % (IND["passed"], IND["total"])}
R = {r["task"]: r for r in recs}
TIMING = {"source": "development runs of the registered operations through DAOModuleFlow typed flows (one JVM, JDK 17, -Xmx3g); official Maven timing in focused_maven.meta",
          "all 14 *-77 operations, every mode (one JVM)": 17.7, "polarisation-77": 3.6, "hard-core-line-77 (four strips)": 3.2, "isotropy-strata-77": 2.9, "composite-connection-77": 3.6,
          "composite-carriers-77": 0.1, "family-index-77": 0.7, "peirce-copies-77": 0.3, "one-family-spine-77": 0.3, "typed-graph-77": 1.1,
          "Session77CriticalDerivationTest (dev JUnitCore run before the official Maven run)": 17.2}

# ------------------------------------------------------------------------------------------------ STRUCT re-evaluation (comparator codes from the Java table)
def struct(E):
    ev = Ev(nodes, set(E)); out = {}
    for p in PATHS:
        tier = "STRUCT77" if p in ACTIVE else "STRUCT"; blocking = []; allg = True; onlyc = True; codes = {}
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
ad12 = struct(AU | {"X.A1.P7"})
S11HIST = G76["struct_table"]["states"]["author"]["P7"]["components"]["S11"]
P7MIN = ["A1 or (X22, X23b) — selection axioms (equivalent by T4166; no native source, T4169)", "A3 — one line per star (hard core does not imply it, T4171)",
         "X10 — representative convention for E22 (T4174)", "X23a — author definition of the interpolant (AD-2)", "X17-min — edge paths / sections for the composite connection (T4200)",
         "X25 — a native bosonic A0 carrier with doublet support (T4224)", "a fermionic MAP realising the W content on a native carrier (T4266, T4269)",
         "X16.P7 — a family mechanism (every route NO_GO_SCOPED, T4249; target-shaped)"]
dump(AUD / "TASK4151_PLUS_SCENARIO_MATRIX.json", {
    "session": 77, "basis": BASE, "generator": "tools/session77/write_session77.py (Python re-evaluation of the Java typed graph v12; comparator codes from the Java table)",
    "python_matches_java_outcomes": same, "states": {k: {p: v[p] for p in PATHS} for k, v in scen.items()},
    "author_plus_single_extension_struct": single, "ad12_counterfactual_author_plus_A1": {p: ad12[p] for p in ACTIVE}, "minimum_repair_sets": REPAIR, "p7_minimum_premise_set": P7MIN,
    "s11_versions": {"historical S11-v1 (AD-3, Session 76 graph, P7.STRUCT76.S11)": {"status": S11HIST["status"], "blockers": S11HIST["blockers"]},
                     "operative S11-ALG (AD-11, P7.STRUCT77.S11)": {"author": A["P7"]["components"]["S11"]["status"], "blockers": A["P7"]["components"]["S11"].get("blockers", []), "all_extensions": X["P7"]["components"]["S11"]["status"]},
                     "S11-DYN (deferred, AD-13)": "not evaluated; scenario A (protected light doublet / mass ordering) requires dynamics"},
    "s10_models": {"homogeneous-space connection data": "native (T4196, T4199 curvature rank 13)", "composite link field": "CONDITIONAL_ON[X17-min] (T4200)"},
    "n_gates": {"author": dict(zip(["derived", "conditional", "fail"], GA)), "all_extensions": dict(zip(["derived", "conditional", "fail"], GX))},
    "note": "STRUCT never promotes N-gates; frozen P2-P6 rows use their Session 71 STRUCT nodes without upgrade; structural mode (AD-13): no dynamics evaluated."})

# ------------------------------------------------------------------------------------------------ typed graph schema / md / proof dependencies
schema = json.loads((AUD / "TASK3981_PLUS_TYPED_GRAPH.schema.json").read_text())
schema["title"] = "Session 77 nine-path typed graph v12 (Java export)"; schema.setdefault("properties", {})["session"] = {"const": 77}
dump(AUD / "TASK4151_PLUS_TYPED_GRAPH.schema.json", schema)
kinds = Counter(n["kind"] for n in G["nodes"]); s77 = [n for n in G["nodes"] if n["session"] == 77]
TGM = ["# Session 77 typed graph v12 (T4151–T4320)", "", "Generated from `mathematics.topology.Session77TypedGraph` (Java source of truth); %d nodes, %d edges, %d violations; Python re-propagation matches Java outcomes: **%s**." % (G["n_nodes"], G["n_edges"], len(G["violations"]), same), "",
       "Node kinds: " + ", ".join("%s %d" % kv for kv in sorted(kinds.items())) + ".", "",
       "Changed versus the Session 76 author state: " + (", ".join("`%s` %s" % kv for kv in G.get("changed_vs_session76_author", {}).items()) or "none") + ".", "",
       "Wiring: STRUCT77 (P7) consumes `P7.L4.selection_chain77` (A1-or-(X22, X23b) + X23a + A3 + X10, made explicit), `P7.L1.s10_77` (any-of: Session 76 S10 | composite connection needing X.X17), `P7.L5.families77`, and for S11 the operative AD-11 node `P7.L4.AD11_S11_STRUCTURAL` = all(SHARED.s11_alg77, X.X25). `P7.L4.triplet_fate76` (historical AD-3 / S11-v1) is preserved but no longer feeds the operative S11. New EXT nodes X.A1.P7, X.A3.P7, X.S11_ALG, X.S11_DYN all have adoption NONE.", "",
       "## Session 77 nodes", "", "| id | kind | own claim | author | all extensions |", "|---|---|---|---|---|"] + \
      ["| `%s` | %s | %s | %s | %s |" % (n["id"], n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"]) for n in s77] + ["", "## Minimum repair sets (all-extensions tags / blocking nodes)", ""]
for p in ACTIVE: TGM += ["- **%s**: extensions %s; blockers %s" % (p, ", ".join(REPAIR[p]["extensions"]) or "-", ", ".join(REPAIR[p]["blocking_nodes_all_extensions"][:12]) or "-")]
TGM += ["", "P7 minimum non-native premise set (T4288): " + "; ".join(P7MIN) + ".", "", "S11-DYN repair set (separate, deferred): a native protection / mass-ordering mechanism for the doublet pair (dynamics, frozen by AD-13)."]
write(AUD / "TASK4151_PLUS_TYPED_GRAPH.md", TGM)
dump(AUD / "TASK4151_PLUS_PROOF_DEPENDENCIES.json", {"session": 77, "generator": "typed graph v12 closure", "nodes": {n["id"]: {"all_of": n["all_of"], "any_of": n["any_of"], "own_claim": n["own_claim"], "source": n["source"]} for n in s77},
    "struct77": {p: {k: {"author": A[p]["components"][k]["status"], "all_extensions": X[p]["components"][k]["status"]} for k in A[p]["components"]} for p in ACTIVE}})

# ------------------------------------------------------------------------------------------------ extension register v12, packet consequences
reg76 = json.loads((AUD / "TASK3981_PLUS_EXTENSION_REGISTER.json").read_text())
ext = []
for e in reg76["extensions"]:
    e = dict(e); gid = "X." + e["id"]
    if gid in nodes: e["adoption"] = nodes[gid]["adoption"]
    e["struct77_nodes_conditional_on_it"] = sorted(i for i in nodes if re.fullmatch(r"P\d\.STRUCT77\.S\d+", i) and any(t.split(":")[0] == e["id"] for t in X[i.split(".")[0]]["components"][i.split(".")[-1]].get("tags", [])))
    e.pop("struct76_nodes_conditional_on_it", None); ext.append(e)
known = {e["id"] for e in ext}
for gid in EXT:
    if gid[2:] not in known:
        ext.append({"id": gid[2:], "adoption": nodes[gid]["adoption"], "resolution": nodes[gid].get("resolution", "-"), "scope": nodes[gid].get("scope", ""), "session_added": 77, "note": nodes[gid]["source"]})
dump(AUD / "TASK4151_PLUS_EXTENSION_REGISTER.json", {"schema": "extension-register v12", "session": 77, "date": DATE, "basis_head": BASE,
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S77.json (sha256 %s)" % sha(AUD / "AUTHOR_DECISIONS_S77.json"),
    "preregistered_snapshot": "docs/audit/evidence/session77/preregistration/REGISTER_V12_ADOPTION.json",
    "adoption_changes_vs_v11": [], "added_vs_v11": ["A1.P7 (NONE; AD-12)", "A3.P7 (NONE)", "S11_ALG (NONE; AD-11 marker)", "S11_DYN (NONE; deferred)"],
    "nativeness_verdicts": {"A1.P7": "NONE: equivalent to X22 + X23b-edge (theorem T4166); no native source (T4169)", "A3.P7": "NONE: hard core admits multi-line stars (T4171)",
                            "X22.P7 / X23b.P7": "NONE (AD-12 NO); equivalences never promote", "X10-SEL": "NONE: E22 definable, not natively selected (T4174)",
                            "X17": "NONE (AD-5); composite connection not native under AD-8 (T4200)", "X25": "NONE (AD-4): no native bosonic carrier with doublet support (T4224)",
                            "X16.P7": "NONE: every Session 77 route NO_GO_SCOPED (T4249)", "S11_ALG": "algebraic separation native on A0 (T4225); applies only with X25", "X26.P7": "frozen (AD-13)"},
    "extensions": ext})
PK = ["# Author Decision Packet v10 — computed consequences (Session 77 results)", "", "The pre-registered packet `docs/audit/TASK4151_PLUS_AUTHOR_DECISION_PACKET.md` (hash in the ledger) is unchanged; this file holds the computed consequences. No adoption state was changed by a computation.", "",
      "| Item | Binding input | Computed consequence (Session 77) | Question for the author |", "|---|---|---|---|",
      "| A1 vs X22 + X23b | AD-12 NO | theorem: A1 ⇔ all edge pencils pure ⇔ X22 + B-admissibility for the X23a interpolant (T4166); X22 alone is insufficient (588 triples) | adopt A1 (one premise) instead of (X22, X23b)? (Q-77.1) |",
      "| A3 (one line per star) | — | not implied by the hard core: 1-line stars 7280 of 13303161 admissible interior labellings; multi-line stars admissible (T4171) | supply a native source or adopt A3? (Q-77.2) |",
      "| native sources | AD-12 | none of k-invariants, Albert frame, KD, CDT, c supplies e1 / J / sigma / l / p (T4169, T4170); E22 not natively selected (T4174) | — |",
      "| orbit-type selection | — | criterion (X) picks the one-line class uniquely; criterion (P) and Michel criticality do not (T4172, T4181) | adopt criterion (X) as a selection principle? (Q-77.3) |",
      "| S10 | AD-8 | homogeneous-space connection data native; no native edge paths / sections: CONDITIONAL_ON[X17-min] (T4200) | — |",
      "| S11 | AD-11 | S11-ALG: P_D = (36Y² − 4)/5 is the unique g''-equivariant doublet projector on A0 (native); carrier missing: CONDITIONAL_ON[X25] (T4225); S11-DYN deferred (T4226) | adopt X25 or supply a carrier? (Q-77.4) |",
      "| families | AD-6 | index / grid / Peirce / same-line routes all NO_GO_SCOPED (T4249) | — |",
      "| one family | — | six-sector content, primitive lattice hypercharge, anomaly-free, B−L; fermionic realisation CONDITIONAL (T4266–T4273) | — |",
      "| D1 | AD-11 | not reached: S6 needs X16 (target-shaped); gate BLOCKED in author mode (T4289) | — |"]
write(AUD / "TASK4151_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md", PK)

# ------------------------------------------------------------------------------------------------ task records, registers
dump(ROOT / "TASK4151_PLUS_TASK_RECORDS.json", {"session": 77, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": BASE, "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)",
    "SM": "NOT_DERIVED", "structural_sm": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "gates_passed": "%d/54" % GA[0],
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S77.json", "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "next_task": "T4321",
    "enum": records77.ENUM, "no_go_sublabels": records77.SUBLABELS, "statistics_tags": records77.STATS, "path_tags": records77.PATHS,
    "title_source": "bold lead of each task in docs/prompts/SESSION77_PROMPT_T4151-T4320.md, verbatim with the star marker removed", "verdict_counts": dict(SC), "path_counts": dict(PC_), "verification": VERI, "records": recs})
BLK = [{"task": r["task"], "verdict": r["verdict"], "reason": r["result"], "next_dependency": r["next_dependency"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]
BLK += [{"task": "T4168(b)", "verdict": "BLOCKED_WITH_EXACT_REASON (sub-item)", "reason": "octonionic-unit characterisation needs a complex unit of O in the repository Albert model; none is native", "next_dependency": "native unit or author definition"}]
dump(ROOT / "TASK4151_PLUS_BLOCKER_REGISTER.json", {"session": 77, "blocked": BLK, "open": [{"task": r["task"], "reason": r["result"]} for r in recs if r["verdict"] == "OPEN"]})
dump(ROOT / "TASK4151_PLUS_FALSIFICATIONS.json", {"session": 77, "falsifications": [], "refuted_candidate_implications": [
    {"id": "X22 => A1", "task": "T4166", "prereg": "PR-AX-1 @ %s" % PREREG[:8], "result": "refuted: 588 X22-only triples have an impure interior point; A1 needs every edge pencil pure"},
    {"id": "hard core => one line per star (A3)", "task": "T4171", "prereg": "PR-LINE-1 @ %s" % PREREG[:8], "result": "refuted: 434760 two-line and 12861120 >= 3-line admissible interior labellings (PR-LINE-1 outcome ii)"},
    {"id": "Michel criticality selects the one-line type", "task": "T4181", "prereg": "PR-SEL-ALG @ %s" % PREREG[:8], "result": "refuted: all five tested orbit types are critical (T^H = 0)"},
    {"id": "Neher grids single out (E22, e1, e2)", "task": "T4173", "prereg": "PR-SEL-ALG @ %s" % PREREG[:8], "result": "refuted: collinear and orthogonal pairs are both minimal grids"},
    {"id": "Peirce copies give three independent families", "task": "T4248", "prereg": "PR-FAM-77 @ %s" % PREREG[:8], "result": "refuted: pairwise overlaps 8, common g'' only su3"},
    {"id": "selector-only composites carry a doublet", "task": "T4223", "prereg": "PR-HC-1 @ %s" % PREREG[:8], "result": "refuted: selector-only composites are triplet-only"}],
    "note": "No pre-registered hypothesis was FALSIFIED as a task verdict in Session 77; refuted candidate implications are recorded with their scoped NO_GO / PROVEN records. Prominent finding: the Session 75 node x14_content75 relied on one line per star implicitly (T4171)."})
dump(AUD / "TASK4151_PLUS_PATH_BUDGET.json", {"session": 77, "counts": dict(PC_), "rules": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "satisfied": BUD["ok"],
    "per_task": {r["task"]: r["path"] for r in recs}})

# ------------------------------------------------------------------------------------------------ baseline, evidence, verification summary, manifest
dump(AUD / "TASK4151_PLUS_BASELINE.json", {"session": 77, "input_head": BASE, "parent": PARENT, "branch": "ccdr-derivation-audit", "preregistration_commit": PREREG,
    "session76_tip": S76TIP, "session76_recovery": "EXACT from session76.bundle (tip 202e9853); merged as second parent of the prereg commit",
    "upload_hygiene": {"pax_global_header": "removed in the prereg commit", ".gitattributes": "restored", "executable_modes": "restored in the prereg commit"},
    "source_hashes": {f: sha(ROOT / f) for f in ["docs/prompts/SESSION77_PROMPT_T4151-T4320.md", "docs/audit/AUTHOR_DECISIONS_S77.json", "docs/audit/STRUCTURAL_MODE_S77.md", "groupimp/pom.xml"]},
    "session76_verification_recorded": {"compile": "21.5 s exit 0", "focused": "40/40 in 147.4 s", "python": "21/21", "verify76": "12/12", "operations": 4246, "typed_graph_v11": "940 nodes / 1864 edges"},
    "starting_struct": "identical to Session 76: author BLOCKED on all nine paths; historical S11-v1 = %s" % S11HIST["status"],
    "toolchain": {"jdk": "17.0.21.1", "maven": "3.9.11", "mode": "offline (-o)"},
    "verification_budget_plan": ["one clean offline compile", "one focused Maven invocation (S77 + S76/75/74/73/72/71 critical + catalogue)", "one check_independent77.py run", "one verify_session77.py run"]})
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session77/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta", "typed_graph_export.meta", "check_independent77.json")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*"))
dump(AUD / "TASK4151_PLUS_EVIDENCE_BUNDLE.json", {"session": 77, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE],
    "preregistration_ledger": evf("docs/audit/TASK4151_PLUS_PREREGISTRATION_LEDGER.json"),
    "timing": TIMING, "comparator_isolation": "verify_session77 check 7 (grep + mutation)", "independent_python": "docs/audit/evidence/session77/check_independent77.json",
    "verifier": "docs/audit/evidence/session77/verify_session77.json (written by the single verifier run)"})
dump(AUD / "TASK4151_PLUS_VERIFICATION_SUMMARY.json", {"session": 77, "compile_official": dict(cm, log="docs/audit/evidence/session77/compile_official.log.txt"), "focused_maven": dict(fm, log="docs/audit/evidence/session77/focused_maven.log.txt"),
    "typed_graph_export": tm, "independent_python": {"tool": "tools/session77/check_independent77.py", "result": "%d/%d" % (IND["passed"], IND["total"])},
    "verifier": {"command": "python3 tools/session77/verify_session77.py --bundle session77.bundle", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "python_matches_java_struct": same})
changed = sorted(set(git("diff", "--name-only", PREREG).split()) | set(l[3:] for l in subprocess.run(["git", "status", "--porcelain", "-uall"], cwd=ROOT, capture_output=True, text=True).stdout.split("\n") if l.strip()))
dump(AUD / "TASK4151_PLUS_SOURCE_MANIFEST.json", {"session": 77, "basis": PREREG, "files": [{"path": f, "sha256": sha(ROOT / f) if (ROOT / f).is_file() else "DELETED"} for f in changed
    if "SOURCE_MANIFEST" not in f and "evidence/session77" not in f and "VERIFICATION_SUMMARY" not in f and "UPLOAD_" not in f and "__pycache__" not in f]})

# ------------------------------------------------------------------------------------------------ mathematical results, gap register, selection spine, structural report
def rl(t): r = R[t]; return "- **%s. %s** — %s%s: %s" % (t, r["title"], r["verdict"], ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else ""), r["result"])
BLOCKS = [("B — algebraic selection spine (★ T4166–T4175)", 4166, 4195), ("C — composite connection and S10 (AD-8)", 4196, 4220), ("D — composite carriers and S11-ALG (AD-11)", 4221, 4245),
          ("E — families", 4246, 4265), ("F — one-family spine", 4266, 4285), ("G — integration, P8 / P9 / P1", 4286, 4305)]
MR = ["# Session 77 mathematical results (T4151–T4320, structural mode)", "", "Every row is a certificate row of a registered `CCDRFinitePath.*-77` operation reached through its DAOModuleFlow typed flow and asserted in `Session77CriticalDerivationTest`, unless marked otherwise. Independent Python: %d/%d (`check_independent77.json`)." % (IND["passed"], IND["total"]), ""]
for name, a, b in BLOCKS:
    MR += ["## Block " + name, ""] + [rl("T%d" % n) for n in range(a, b + 1) if R["T%d" % n]["verdict"] != "PROVEN_AND_IMPLEMENTED"] + [""]
write(AUD / "TASK4151_PLUS_MATHEMATICAL_RESULTS.md", MR)
GR = ["# Session 77 gap register", "", "## Carried gaps", "", "- T4002 (Session 76, line selection by dynamics): frozen by AD-13 (X26.P7).", "- T4078 (pi0 of the stabiliser): recomputed in T4250 — central kernel Z6 native, pi0 still not computed natively (PARTIALLY_PROVEN).",
      "- T4084 (M32(C) certificate): CLOSED by T4251.", "- T4085 (subtriple ↔ line correspondence): CLOSED by T4176.", "",
      "## New gap found in Session 77", "", "- Session 75 implication node `x14_content75` used one line per star implicitly; T4171 shows the hard core admits multi-line stars, so Session 77 makes A3 an explicit premise (`x14_content77`, `X.A3.P7`). Session 75 files unchanged.", "",
      "## BLOCKED_WITH_EXACT_REASON (%d)" % SC["BLOCKED_WITH_EXACT_REASON"], ""] + ["- **%s** %s — next: %s" % (r["task"], r["result"][:300], r["next_dependency"]) for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"] + \
     ["", "## OPEN (%d)" % SC["OPEN"], ""] + ["- **%s. %s**" % (r["task"], r["title"]) for r in recs if r["verdict"] == "OPEN"] + \
     ["", "## PARTIALLY_PROVEN (%d)" % SC["PARTIALLY_PROVEN"], ""] + ["- **%s** %s" % (r["task"], r["result"][:300]) for r in recs if r["verdict"] == "PARTIALLY_PROVEN"] + \
     ["", "## NO_GO (scoped)", ""] + ["- **%s** [%s] %s" % (r["task"], r["sublabel"], r["result"][:240]) for r in recs if r["verdict"] == "NO_GO"]
write(AUD / "TASK4151_PLUS_GAP_REGISTER.md", GR)
SPN = ["# Session 77 selection spine (P7)", "", "Chain: definitions → equivalences → native sources → orbit-type selection → one-line criterion → remaining premises → composite connection → carriers / S11-ALG → families → one-family content.", "",
       "## 1. Definitions and equivalences", ""] + [rl("T%d" % n) for n in (4166, 4167, 4168, 4176, 4182, 4184)] + ["", "## 2. Native sources", ""] + [rl("T%d" % n) for n in (4169, 4170, 4174)] + \
      ["", "## 3. Orbit-type selection and the one-line condition", ""] + [rl("T%d" % n) for n in (4171, 4172, 4173, 4180, 4181, 4183)] + \
      ["", "## 4. Remaining premises", ""] + [rl("T4175"), rl("T4288")] + ["", "## 5. Composite connection (S10)", ""] + [rl("T%d" % n) for n in (4196, 4197, 4199, 4200)] + \
      ["", "## 6. Carriers and S11-ALG", ""] + [rl("T%d" % n) for n in (4221, 4224, 4225, 4226)] + ["", "## 7. Families and one family", ""] + [rl("T%d" % n) for n in (4246, 4248, 4249, 4266, 4267, 4268, 4273)] + \
      ["", "## Literature labels (correspondence only; nothing imported)", "", "- Baez–Huerta: SU(5) ∩ (Spin(4) × Spin(6)) ↔ T4168(a). Dubois-Violette–Todorov / Krasnov: F4, Spin(9) ↔ T4168(c); octonionic-unit form blocked.",
       "- Neher grids ↔ T4173; Loos Jordan pairs ↔ T4167; Kobayashi–Nomizu canonical connections ↔ T4196; SO(10) 16 × 16 → 10 ↔ q(x, y) (T4239); Boyle / Furey / Witten ↔ Block E (T4261)."]
write(AUD / "TASK4151_PLUS_SELECTION_SPINE.md", SPN)
head = ("**Session 77 CURRENT (T4151–T4320) — input `d2861775`, structural mode (2026-12-17):** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author baseline and all-extensions); %d/54 N-gates; no three-family claim; D1 not reached.** "
        "Block B: theorem A1 ⇔ X22 + X23b-edge ⇔ X22 + B-admissibility for the X23a interpolant (exact polarisation identity); no native source for e1 / J / l / p or E22; the hard core admits multi-line stars, so A3 is an explicit premise (Session 75 implicit premise found); criterion (X) selects the one-line orbit type, Michel criticality does not. "
        "Block C: homogeneous-space connection data native (complement non-unique, curvature rank 13); S10 CONDITIONAL_ON[X17-min]. "
        "Block D: selector composites are triplet-only, no native bosonic doublet carrier (X25 NONE); S11-ALG projector P_D = (36Y² − 4)/5 native on A0 → S11-ALG CONDITIONAL_ON[X25]; S11-DYN deferred. "
        "Block E: index / grid / Peirce routes give one or overlapping copies (NO_GO_SCOPED). Block F: six-sector content, primitive lattice hypercharge (6Y = −3, 2, −4, 1, 6, 0), anomalies vanish, B−L — matter realisation CONDITIONAL on a fermionic MAP. +14 operations (4246 -> %d)." % (GA[0], len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; independent Python %d/%d; verify_session77 %s. Full suites NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, IND["passed"], IND["total"], verify, CI)
nextl = "Next: T4321 — a native source (or an author decision) for A3 / A1, then a native bosonic A0 carrier (X25) and a fermionic MAP for the W content."
SR = ["# Session 77 structural SM report (T4151–T4320)", "", head, "", verline, "", "## 1. Selection spine (★)", ""] + [rl("T%d" % n) for n in range(4166, 4176)] + \
     ["", "## 2. S10: composite connection (AD-8)", ""] + [rl("T%d" % n) for n in (4196, 4197, 4198, 4199, 4200, 4201)] + \
     ["", "## 3. S11: carriers and S11-ALG (AD-11)", ""] + [rl("T%d" % n) for n in range(4221, 4227)] + \
     ["", "S11 versions: historical S11-v1 (AD-3) = %s; operative S11-ALG = %s; S11-DYN not evaluated (AD-13)." % (S11HIST["status"], A["P7"]["components"]["S11"]["status"]), "", "## 4. Families and one family", ""] + \
     [rl("T%d" % n) for n in (4246, 4247, 4248, 4249, 4266, 4267, 4268, 4269)] + ["", "## 5. Native versus conditional STRUCT per active path", ""]
for p in ACTIVE: SR += ["### " + p, ""] + struct_md(p) + [""]
SR += ["## 6. Cross-path (P8 / P9 / P1)", ""] + [rl("T%d" % n) for n in (4186, 4294, 4295, 4296, 4278)] + \
      ["", "Cross-path differences trace to own data: interpolation (A1) exists only on P7; frame + unit on P9; order data on P8; P1 contributes only through MAP.CDT_dynamics->P7.", "",
       "## 7. D1 and the minimum premise set", "", rl("T4288"), rl("T4289"), "", "## 8. Highest-impact bottleneck per active path", "",
       "- **P7**: a native source for one line per star (A3) and the selection axioms (A1); then X25 and the fermionic MAP; X16 remains target-shaped.",
       "- **P8**: no interpolation on its own data (T4186).", "- **P9**: octonionic unit not native (T4295).", "- **P1**: MAP only (T4278).", "", nextl]
write(AUD / "TASK4151_PLUS_STRUCTURAL_SM_REPORT.md", SR)
STATS_MD = ["# Session 77 statistics audit", "", "| Tag | Tasks |", "|---|---|"] + ["| %s | %s |" % (t, ", ".join(r["task"] for r in recs if r["statistics"] == t) or "-") for t in records77.STATS] + \
    ["", "- Selector labels, lines and grids are bosonic selector data (Block B); composites q(x, y) are bosonic A0 covectors (Block D); no boson–fermion bilinear is used as a bosonic field (T4228).",
     "- The W content (Block F) is tagged FERMIONIC_W but its realisation on a native fermionic carrier is CONDITIONAL (T4266, T4269); bosonic selector copies are never counted as families (T4260)."]
write(AUD / "TASK4151_PLUS_STATISTICS_AUDIT.md", STATS_MD)

# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION77 STRUCT STATUS (generated by tools/session77/write_session77.py; do not edit) -->"; END = "<!-- END SESSION77 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old_s = f.read_text()
    rs = [r for r in recs if r["path"] == p]
    Lp = [BEG, "", "## Session 77 — STRUCT gate S1–S11 (T4151–T4320; input %s; structural mode, S11 per AD-11)" % BASE[:8], ""] + struct_md(p) + ["", ("Session 77 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs) + ".") if rs else "Frozen path: STRUCT carried from its Session 71 nodes without upgrade.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ report, handoff, in-place status
stars = [r for r in recs if r["star"]]
REP = ["# Session 77 report — T4151–T4320 (structural mode)", "", head, "", verline, "", "## ★ outcomes (none OPEN)", ""] + [rl(r["task"]) for r in stars] + \
      ["", "## Block A", ""] + [rl("T%d" % n) for n in range(4151, 4166)] + ["", "## Verdict counts", "", ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks).", "",
       "Path budget: " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + " (P7 ≥ 102, P8+P9 ≤ 25, P1 ≤ 17: satisfied).", "",
       "- NO_GO: " + ", ".join("%s[%s]" % (r["task"], r["sublabel"]) for r in recs if r["verdict"] == "NO_GO") + ".",
       "- CONDITIONAL: " + ", ".join("%s %s" % (r["task"], r.get("conditional_on", "")) for r in recs if r["verdict"] == "CONDITIONAL") + ".",
       "- BLOCKED_WITH_EXACT_REASON: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + ".",
       "- PARTIALLY_PROVEN: " + ", ".join(r["task"] for r in recs if r["verdict"] == "PARTIALLY_PROVEN") + ".", "- FALSIFIED: none. OPEN: none.", "",
       "Process note (T4233): the independent Python check caught a covector-convention error (A0 action used on A0* values) in a pre-commit draft of composite-carriers-77; the operation was fixed (dual action) before any result was recorded.", "",
       "Main report: `docs/audit/TASK4151_PLUS_STRUCTURAL_SM_REPORT.md`; selection spine: `docs/audit/TASK4151_PLUS_SELECTION_SPINE.md`; records: `TASK4151_PLUS_TASK_RECORDS.json`.", "", "## Next", "", nextl]
write(ROOT / "SESSION77_REPORT_T4151_PLUS.md", REP)
write(ROOT / "SESSION77_HANDOFF.md", ["# Session 77 handoff", "", head, "", verline, "", "- Next task pointer: **T4321**. " + nextl,
      "- Commits: S77-PREREG `%s` (prompt, AUTHOR_DECISIONS_S77.json, STRUCTURAL_MODE_S77.md, 6 principle files, register v12 snapshot, packet v10, ledger; hygiene merge with the Session 76 tip `%s` as second parent; no code) on `%s`; result commit S77-RESULTS on top." % (PREREG[:8], S76TIP[:8], BASE[:8]),
      "- Primary delivery: `session77.bundle` = `55cbaaf..HEAD` plus refs `session76-results` (202e9853), `session75-results` (4a80296a) and `session74-results` (92de968e). Import: `git fetch session77.bundle ccdr-derivation-audit:session77 && git merge --ff-only session77`.",
      "- Fallback: changed-files ZIP overlay (no Git ancestry, no pax_global_header) + patch text; after upload run `python3 tools/session77/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .` (see `docs/audit/UPLOAD_CHECKLIST.md`).",
      "- Adoption states: unchanged. New EXT nodes A1.P7, A3.P7, S11_ALG, S11_DYN with adoption NONE; X17, X25, X16.P7 NONE; X26.P7 frozen (AD-13).",
      "- Decision questions Q-77.1..Q-77.4: `docs/audit/TASK4151_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.",
      "- Verifier: `python3 tools/session77/verify_session77.py --bundle session77.bundle`.", "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`."])
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 77 CURRENT" in s:
        s = re.sub(r"\*\*Session 77 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session77.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 76 CURRENT", "## Session 76 (historical)", 1).replace("**Session 76 CURRENT", "**Session 76 (historical)", 1)
    m = re.search(r"\n## Session 76 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 77 CURRENT — T4151–T4320 on d2861775, 2026-12-17 (structural mode: selection spine, composite connection, S11-ALG, one-family spine)")
replace_current("SM_DERIVATION_PROGRESS.md", "Session 77 CURRENT — T4151–T4320 on d2861775, 2026-12-17")
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 77 CURRENT" in s: s = re.sub(r"> \*\*Session 77 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 76 CURRENT" in s: s = s.replace("> **Session 76 CURRENT", "> " + head + "\n\n> **Session 76 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION77_T4151_PLUS_ON_d2861775_STRUCTURAL", "current_path": "P7 algebraic selection spine (A1 / A3), composite connection (S10), composite carriers and S11-ALG, families, one-family spine",
          "current_task_id": "T4151-T4320 (Session 77 complete)", "current_task_status": "SM NOT_DERIVED; STRUCT BLOCKED on all paths; %d/54 N-gates; D1 not reached" % GA[0],
          "last_completed_action_id": "Session77 (T4151-T4320); no physical promotion", "last_source_change": "+14 operations (4246 -> %d); Session77 Base/Spine/Connection/Family/TypedGraph/StructGate" % len(cat),
          "last_successful_test": focused, "next_task_id": "T4321", "current_input_head": BASE})
S["session77"] = {"struct": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "n_gates_author": GA, "n_gates_all_extensions": GX, "verification": VERI, "ci": CI,
                  "full_suites": "NOT_RUN_RESOURCE_LIMIT", "verdict_counts": dict(SC), "path_counts": dict(PC_), "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)"}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")
print("wrote Session 77 documents; verdicts", dict(SC), "; paths", dict(PC_), "; python==java:", same, "; verify:", verify)
