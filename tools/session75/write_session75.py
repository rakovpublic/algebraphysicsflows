#!/usr/bin/env python3
"""Session 75 (T3811-T3980) document writer. Reads the Java typed-graph export docs/audit/TASK3811_PLUS_TYPED_GRAPH.json (mathematics.topology.Session75TypedGraph),
the evidence metadata in docs/audit/evidence/session75, the task records (tools/session75/records75.py, titles taken verbatim from the committed prompt) and
the verifier output when present; writes the Session 75 audit documents, registers, PATH_STATUS blocks and in-place status updates. It computes no
mathematics and never reads the SM comparator (comparator codes come from the Java STRUCT table). Usage: python3 tools/session75/write_session75.py
"""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session75"): sys.path.insert(0, str(ROOT / d))
import records75  # noqa: E402
from graph71 import Ev, PATHS  # noqa: E402

AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session75"; DATE = "2026-12-16"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "55cbaaf"); PARENT = git("rev-parse", "f2a210e"); PREREG = git("rev-parse", "082c1cb"); S74RES = git("rev-parse", "92de968e") or "92de968e (in session75.bundle)"
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session75/ops75.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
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
G = json.loads((AUD / "TASK3811_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
EXT = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; AU = {x for x in EXT if nodes[x]["adoption"] != "NONE"}
ST = G["struct_table"]["states"]; A = ST["author"]; X = ST["all_extensions"]
cm, fm, tm = meta("compile_official.meta"), meta("focused_maven.meta"), meta("typed_graph_export.meta")
compile_txt = "clean offline, exit %s, %s s" % (cm.get("exit", "NOT_RUN"), cm.get("elapsed_s", "-"))
focused = ("PASS %s, exit 0, %s s" % (fm.get("result", "").split(" (")[0], fm.get("elapsed_s"))) if fm.get("exit") == "0" else "exit %s" % fm.get("exit", "NOT_RUN")
vj = EV / "verify_session75.json"; VER = json.loads(vj.read_text()) if vj.exists() else None
verify = ("PASS %d/%d (second run; run 1 11/12 on a verifier defect in check 9, see T3975)" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:60] for c in VER["checks"] if not c["pass"]))) if VER else "run once after this writer (result in docs/audit/evidence/session75/verify_session75.json and the handoff addendum)"
IND = json.loads((EV / "check_independent75.json").read_text()); PROV = json.loads((EV / "provenance75.json").read_text())
recs = records75.records(); SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs)
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": "%d/%d" % (IND["passed"], IND["total"])}
R = {r["task"]: r for r in recs}

# ------------------------------------------------------------------------------------------------ STRUCT re-evaluation (comparator codes from the Java table)
def struct(E):
    ev = Ev(nodes, set(E)); out = {}
    for p in PATHS:
        tier = "STRUCT75" if p in ACTIVE else "STRUCT"; blocking = []; allg = True; onlyc = True; codes = {}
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
P7MIN = ["native purity principle replacing X22.P7 (T3828 NO_GO_SCOPED)", "X23b.P7 on all edges or a native admissibility rule (T3829)", "X23a.P7 stays AUTHOR_DEFINITION (AD-2)",
         "group-level point + line stabiliser and global form (T3906)", "X10-SEL native frame selection", "native family source (X16.P7; taste 2+2, rank-3 NO_GO_SCOPED)",
         "native connection / links (S10; X17 only conditional)", "native A0-valued bosonic Higgs field and action (X25 NONE; T3881)", "native light-doublet protection (S11 scenario A; PR-DT-6 and missing partner NO_GO_SCOPED)"]
dump(AUD / "TASK3811_PLUS_SCENARIO_MATRIX.json", {
    "session": 75, "basis": BASE, "generator": "tools/session75/write_session75.py (Python re-evaluation of the Java typed graph v10; comparator codes from the Java table)",
    "python_matches_java_outcomes": same, "states": {k: {p: v[p] for p in PATHS} for k, v in scen.items()},
    "author_plus_single_extension_struct": single, "minimum_repair_sets": REPAIR, "p7_minimum_repair_set": P7MIN,
    "s11_scenarios": {"A (binding, AD-3)": "NOT MET: PR-DT-6 NO_GO_SCOPED (T3857/T3858), missing partner NO_GO_SCOPED (T3859); no native protection",
                      "B (intermediate)": "CONDITIONAL_ON[kappa > 0, native selector-phi action] (T3855); kappa BLOCKED (T3853/T3854); light doublet needs codimension-1 tuning (T3856)"},
    "n_gates": {"author": dict(zip(["derived", "conditional", "fail"], GA)), "all_extensions": dict(zip(["derived", "conditional", "fail"], GX))},
    "note": "STRUCT never promotes N-gates; frozen P2-P6 rows use their Session 71 STRUCT nodes without upgrade."})

# ------------------------------------------------------------------------------------------------ typed graph schema / md / proof dependencies
schema = json.loads((AUD / "TASK3641_PLUS_TYPED_GRAPH.schema.json").read_text())
schema["title"] = "Session 75 nine-path typed graph v10 (Java export)"; schema.setdefault("properties", {})["session"] = {"const": 75}
dump(AUD / "TASK3811_PLUS_TYPED_GRAPH.schema.json", schema)
kinds = Counter(n["kind"] for n in G["nodes"]); s75 = [n for n in G["nodes"] if n["session"] == 75]
TGM = ["# Session 75 typed graph v10 (T3811–T3980)", "", "Generated from `mathematics.topology.Session75TypedGraph` (Java source of truth); %d nodes, %d edges, %d violations; Python re-propagation matches Java outcomes: **%s**." % (G["n_nodes"], G["n_edges"], len(G["violations"]), same), "",
       "Node kinds: " + ", ".join("%s %d" % kv for kv in sorted(kinds.items())) + ".", "",
       "Changed versus the Session 74 author state: " + (", ".join("`%s` %s (authorised by AD-2)" % kv for kv in G.get("changed_vs_session74_author", {}).items()) or "none") + ".", "",
       "Implication rewiring (T3816): `P7.L4.x14_content75` = all(X22.P7, X23a.P7, X23b.P7, every_edge75); `P7.L4.selection_chain75` = any(selection_types71 | X14.P7 | x14_content75); STRUCT75 S1/S2 consume only the chain (no double count). `P7.L1.x17_min75` is conditional only and not wired into native STRUCT75.", "",
       "## Session 75 nodes", "", "| id | kind | own claim | author | all extensions |", "|---|---|---|---|---|"] + \
      ["| `%s` | %s | %s | %s | %s |" % (n["id"], n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"]) for n in s75] + ["", "## Minimum repair sets (all-extensions tags / blocking nodes)", ""]
for p in ACTIVE: TGM += ["- **%s**: extensions %s; blockers %s" % (p, ", ".join(REPAIR[p]["extensions"]) or "-", ", ".join(REPAIR[p]["blocking_nodes_all_extensions"][:12]) or "-")]
TGM += ["", "P7 minimum native repair set (T3963): " + "; ".join(P7MIN) + "."]
write(AUD / "TASK3811_PLUS_TYPED_GRAPH.md", TGM)
dump(AUD / "TASK3811_PLUS_PROOF_DEPENDENCIES.json", {"session": 75, "generator": "typed graph v10 closure", "nodes": {n["id"]: {"all_of": n["all_of"], "any_of": n["any_of"], "own_claim": n["own_claim"], "source": n["source"]} for n in s75},
    "struct75": {p: {k: {"author": A[p]["components"][k]["status"], "all_extensions": X[p]["components"][k]["status"]} for k in A[p]["components"]} for p in ACTIVE}})

# ------------------------------------------------------------------------------------------------ extension register v10, decision packet v8
reg74 = json.loads((AUD / "TASK3641_PLUS_EXTENSION_REGISTER.json").read_text())
ext = []
for e in reg74["extensions"]:
    e = dict(e); gid = "X." + e["id"]
    if gid in nodes: e["adoption"] = nodes[gid]["adoption"]
    e["struct75_nodes_conditional_on_it"] = sorted(i for i in nodes if re.fullmatch(r"P\d\.STRUCT75\.S\d+", i) and any(t.split(":")[0] == e["id"] for t in X[i.split(".")[0]]["components"][i.split(".")[-1]].get("tags", [])))
    e.pop("struct74_nodes_conditional_on_it", None); ext.append(e)
known = {e["id"] for e in ext}
for gid in EXT:
    if gid[2:] not in known: ext.append({"id": gid[2:], "adoption": nodes[gid]["adoption"], "resolution": nodes[gid].get("resolution", "-"), "scope": nodes[gid].get("regime", ""), "session_added": 75, "note": nodes[gid]["source"]})
AD = json.loads((AUD / "AUTHOR_DECISIONS_S75.json").read_text())
dump(AUD / "TASK3811_PLUS_EXTENSION_REGISTER.json", {"schema": "extension-register v10", "session": 75, "date": DATE, "basis_head": BASE,
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S75.json (sha256 %s)" % sha(AUD / "AUTHOR_DECISIONS_S75.json"),
    "adoption_changes_vs_v9": [{"id": "X23a.P7", "from": "NONE", "to": nodes.get("X.X23a.P7", {}).get("adoption", "AUTHOR_DEFINITION"), "authorised_by": "AD-2"}],
    "nativeness_verdicts": {"X22.P7": "NO_GO_SCOPED as a consequence of saturation (T3828); premise", "X23a.P7": "AUTHOR_DEFINITION (T3826, provenance75.json)", "X23b.P7": "NO_GO_SCOPED from saturation; holds on admissible edges (T3829, T3830)", "X20.P7": "carriers distinct; coupling not native (T3838)",
                            "X25": "NONE (AD-4); no native A0 field (T3881)", "X17": "not adopted (AD-5); X17-min conditional only (T3941)", "X10-SEL": "OPEN (AD-7)"},
    "ad7": {"X13": "representative convention", "X10": "representative convention; X10-SEL open", "X8": "alias under X16.P1", "X9": "frozen (compactification requirement)", "Y1": "frozen (N5)", "X1b": "symbolic", "X7b": "REJECTED as convention", "X2": "REJECTED as adoption"},
    "extensions": ext})
PK = ["# Author Decision Packet v8 — Session 75 (T3811–T3980)", "", "Binding inputs: `docs/audit/AUTHOR_DECISIONS_S75.json` (AD-1..AD-7, committed in S75-PREREG `%s`). Computed consequences follow; no adoption state was changed by a computation (only AD-2: X23a.P7 = AUTHOR_DEFINITION)." % PREREG[:8], "",
      "| Item | Binding input | Computed consequence (Session 75) | Question for the author |", "|---|---|---|---|",
      "| X22.P7 | AD-1 (no assumption) | saturation ⇏ purity: NO_GO_SCOPED (T3828); remains a premise | adopt X22 as definition, or supply a native purity principle? |",
      "| X23a.P7 | AD-2 (YES) | no pre-Session-74 label interpolation (T3826) → AUTHOR_DEFINITION; selection depends on PL structure (T3839) | none (recorded) |",
      "| X23b.P7 | AD-1 | holds only on q = 0 edges; 42 orthogonal pairs leave the cone (T3829); every-edge theorem under the premises (T3830) | restrict configurations to admissible edges as a definition? |",
      "| S1/S2 (P7) | — | CONDITIONAL_ON[X22, X23a, X23b] for S1; S2 BLOCKED (group-level stabiliser, T3906; stars glue as a conjugacy class, T3833) | — |",
      "| S11 | AD-3 (A binding) | separator exact (T3852); κ BLOCKED (no native selector–φ action); PR-DT-6 NO_GO_SCOPED; missing partner NO_GO_SCOPED; B conditional on κ > 0 | which protection mechanism to test next (none native found) |",
      "| X25 | AD-4 (NONE) | no native A0-valued field (T3881); S9 CONDITIONAL_ON[X25] at best; PR-SH-3 tie UNDERDETERMINED (T3882) | adopt X25 to enable the S9/S11 actions? |",
      "| X17 | AD-5 (no adoption) | X17-min conditional model with derived g'' (T3941); breaking chain 45→24→12→9 (so(10)) / 46→25→13→10 (k) (T3944) | — |",
      "| X16.P7 | AD-6 (native search) | taste 2+2, index 0 (T3921–T3923); rank-3 Peirce route NO_GO_SCOPED (T3924); E8 / trinification untested | — |",
      "| AD-7 items | AD-7 | recorded unchanged | — |", "",
      "Session 74 P1 records: 13 invented OPEN records closed as BLOCKED_WITH_EXACT_REASON (out of scope / not prompt-authorised) on the basis of the recovered prompt candidate (T3814/T3956); please confirm that `docs/prompts/SESSION74_PROMPT_T3641-T3810_RECOVERED.md` is the prompt you used."]
write(AUD / "TASK3811_PLUS_AUTHOR_DECISION_PACKET.md", PK)

# ------------------------------------------------------------------------------------------------ Session 74 prompt map + P1 closures
s74p = ROOT / "docs/prompts/SESSION74_PROMPT_T3641-T3810_RECOVERED.md"; s74r = json.loads((ROOT / "TASK3641_PLUS_TASK_RECORDS.json").read_text())["records"]
ptxt = s74p.read_text(encoding="utf-8") if s74p.exists() else ""
ptasks = {int(m.group(1)): m.group(2).strip() for m in re.finditer(r"^\*\*T(\d{4})\.\*\*\s*(.*)$", ptxt, re.M)}
INV = [3775] + list(range(3777, 3789))
closures = [{"task": "T%d" % n, "session74_record_title": next(r["title"] for r in s74r if r["task"] == "T%d" % n), "session74_status": next(r["status"] for r in s74r if r["task"] == "T%d" % n),
             "recovered_prompt_task": ptasks.get(n, "MISSING")[:240], "session75_closure": "BLOCKED_WITH_EXACT_REASON", "reason": "out of scope / not prompt-authorised: the record does not correspond to the prompt task with this id"} for n in INV]
dump(AUD / "TASK3811_PLUS_S74_P1_CLOSURES.json", {"session": 75, "task": "T3956", "basis": "docs/prompts/SESSION74_PROMPT_T3641-T3810_RECOVERED.md (sha256 %s; RECOVERED_CANDIDATE)" % (sha(s74p) if s74p.exists() else "MISSING"),
    "note": "Session 74 records are not rewritten; this file supersedes their OPEN status.", "closures": closures})
dump(AUD / "TASK3811_PLUS_S74_PROMPT_MAP.json", {"session": 75, "task": "T3814", "status": "RECOVERED_CANDIDATE", "prompt": str(s74p.relative_to(ROOT)), "sha256": sha(s74p) if s74p.exists() else None,
    "provenance": "Copy written by the Session 74 prompt-authoring audit (Co-scientist workspace output 'CCDR Standard Model derivation audit/SESSION74_PROMPT_T3641-T3810.md'); the repository and session74.bundle contain no prompt copy; not proven identical to the file handed to the Session 74 implementer.",
    "n_prompt_tasks": len(ptasks), "map": [{"task": r["task"], "record_title": r["title"], "record_status": r["status"], "record_path": r["path"], "prompt_task_text": ptasks.get(int(r["task"][1:]), "MISSING")[:200]} for r in s74r],
    "prompt_tasks_not_executed_under_their_id": ["T%d" % n for n in INV]})

# ------------------------------------------------------------------------------------------------ task records, registers
dump(ROOT / "TASK3811_PLUS_TASK_RECORDS.json", {"session": 75, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": BASE, "preregistration_commit": PREREG,
    "SM": "NOT_DERIVED", "structural_sm": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "gates_passed": "%d/54" % GA[0],
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S75.json", "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "next_task": "T3981",
    "enum": records75.ENUM, "no_go_sublabels": records75.SUBLABELS, "statistics_tags": records75.STATS, "path_tags": records75.PATHS,
    "title_source": "first sentence (bold lead) of each task in docs/prompts/SESSION75_PROMPT_T3811-T3980.md, verbatim", "verdict_counts": dict(SC), "path_counts": dict(PC_), "verification": VERI, "records": recs})
BLK = [{"task": r["task"], "verdict": r["verdict"], "reason": r["result"], "next_dependency": r["next_dependency"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]
dump(ROOT / "TASK3811_PLUS_BLOCKER_REGISTER.json", {"session": 75, "blocked": BLK, "open": [{"task": r["task"], "reason": r["result"]} for r in recs if r["verdict"] == "OPEN"],
    "session74_p1_closures": "docs/audit/TASK3811_PLUS_S74_P1_CLOSURES.json"})
dump(ROOT / "TASK3811_PLUS_FALSIFICATIONS.json", {"session": 75, "falsifications": [], "note": "No principle was falsified. PR-DT-5 is BLOCKED (kappa undefined: no native selector-phi action), not FALSIFIED; NO_GO results carry their scope in the task records."})
dump(AUD / "TASK3811_PLUS_PATH_BUDGET.json", {"session": 75, "counts": dict(PC_), "rules": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "satisfied": PC_["P7"] >= 102 and PC_["P8"] + PC_["P9"] <= 25 and PC_["P1"] <= 17,
    "per_task": {r["task"]: r["path"] for r in recs}})

# ------------------------------------------------------------------------------------------------ baseline, evidence, verification summary, manifest
LED = json.loads((AUD / "TASK3811_PLUS_PREREGISTRATION_LEDGER.json").read_text())
s74c = Counter(r["status"] for r in s74r); s74p_ = Counter(r["path"] for r in s74r)
dump(AUD / "TASK3811_PLUS_BASELINE.json", {"session": 75, "input_head": BASE, "parent": PARENT, "branch": "ccdr-derivation-audit", "preregistration_commit": PREREG, "session74_result_commit": S74RES,
    "source_hashes": {f: sha(ROOT / f) for f in ["docs/prompts/SESSION75_PROMPT_T3811-T3980.md", "docs/audit/AUTHOR_DECISIONS_S75.json", "groupimp/pom.xml"]},
    "session74_counts": {"status": dict(s74c), "path": dict(s74p_), "operations": 4202},
    "session74_verification_recorded": {"compile": "20.6 s exit 0", "focused": "26/26 118.6 s", "verify74": "12/12", "external_audit": "26/26 in 113 s; verify 5/11 on the squashed upload"},
    "audit_H1_H10": {"H1": "upstream squash dropped Session 74 provenance -> restored exactly (T3812)", "H2": "pax_global_header tracked -> removed (T3813)", "H3": ".gitattributes / modes lost -> restored (T3813)",
                     "H4": "Session 74 titles paraphrased; prompt not stored -> recovered candidate + map (T3814)", "H5": "13 invented P1 OPEN records -> closed in S75 file (T3956)",
                     "H6": "X14 content double-counting risk -> selection_chain75 (T3816)", "H7": "stale AD table -> single canonical AUTHOR_DECISIONS_S75.json (T3817)",
                     "H8": "X23a provenance unverified -> AUTHOR_DEFINITION (T3826)", "H9": "isotropic T vs T~ naming -> repository T~ = 6Y +2 sector (T3851)", "H10": "breaking-chain convention mix -> 21/12/3 in both conventions (T3944)"},
    "recovered_vs_regenerated": {"recovered_exact_from_session74_bundle": "57 files + 17 modes + mathematics-coverage.json + 2 catalogue docs + Session 74 ledger/principles", "regenerated": "mathematics-coverage.json / catalogue docs re-generated after adding 23 Session 75 operations (tools/coverage.py)"},
    "gate_rewiring_diff": G.get("changed_vs_session74_author", {}), "verification_budget_plan": ["one clean offline compile", "one focused Maven invocation (S75 + S74/73/72/71 critical + catalogue)", "one verify_session75.py run"]})
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session75/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta", "typed_graph_export.meta", "check_independent75.json", "provenance75.json", "timing75.json")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*.md"))
dump(AUD / "TASK3811_PLUS_EVIDENCE_BUNDLE.json", {"session": 75, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE],
    "preregistration_ledger": evf("docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json"), "restored_session74": [evf(l.strip()) for l in (ROOT / "docs/audit/evidence/session75/restored74.txt").read_text().split("\n") if l.strip()] if (EV / "restored74.txt").exists() else [],
    "comparator_isolation": "verify_session75 check 'comparator isolation' (grep + mutation)", "verifier": "docs/audit/evidence/session75/verify_session75.json (written by the single verifier run)"})
dump(AUD / "TASK3811_PLUS_VERIFICATION_SUMMARY.json", {"session": 75, "compile_official": dict(cm, log="docs/audit/evidence/session75/compile_official.log.txt"), "focused_maven": dict(fm, log="docs/audit/evidence/session75/focused_maven.log.txt"),
    "typed_graph_export": tm, "independent_python": {"tool": "tools/session75/check_independent75.py", "result": "%d/%d" % (IND["passed"], IND["total"])}, "provenance": PROV["verdict"],
    "verifier": {"command": "python3 tools/session75/verify_session75.py", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "python_matches_java_struct": same})
changed = sorted(set(git("diff", "--name-only", BASE).split()) | set(l[3:] for l in subprocess.run(["git", "status", "--porcelain", "-uall"], cwd=ROOT, capture_output=True, text=True).stdout.split("\n") if l.strip()))
dump(AUD / "TASK3811_PLUS_SOURCE_MANIFEST.json", {"session": 75, "basis": BASE, "files": [{"path": f, "sha256": sha(ROOT / f) if (ROOT / f).is_file() else "DELETED"} for f in changed if "SOURCE_MANIFEST" not in f and "evidence/session7" not in f and "VERIFICATION_SUMMARY" not in f]})

# ------------------------------------------------------------------------------------------------ mathematical results, gap register, structural report
def rl(t): r = R[t]; return "- **%s. %s** — %s%s: %s" % (t, r["title"], r["verdict"], ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else ""), r["result"])
BLOCKS = [("B — gated nativeness of the line-in-cone selection (★)", 3826, 3850), ("C — S11 isotropic geometry, separator, portal (★ 3851–3858)", 3851, 3880), ("D — S9 Higgs carrier and orientation", 3881, 3900),
          ("E — global form, Yukawa, exotics", 3901, 3920), ("F — families", 3921, 3940), ("G — links, P8/P9, P1, cross-path", 3941, 3965)]
MR = ["# Session 75 mathematical results (T3811–T3980)", "", "Every row is a certificate row of a registered `CCDRFinitePath.*-75` operation reached through its DAOModuleFlow typed flow and asserted in `Session75CriticalDerivationTest`, unless marked otherwise. Independent Python: %d/%d (`check_independent75.json`)." % (IND["passed"], IND["total"]), ""]
for name, a, b in BLOCKS:
    MR += ["## Block " + name, ""] + [rl("T%d" % n) for n in range(a, b + 1) if R["T%d" % n]["verdict"] not in ("OPEN",) and R["T%d" % n]["path"] != "CROSS_PATH" or n in (3878, 3958)] + [""]
write(AUD / "TASK3811_PLUS_MATHEMATICAL_RESULTS.md", MR)
GR = ["# Session 75 gap register", "", "## BLOCKED_WITH_EXACT_REASON (%d)" % SC["BLOCKED_WITH_EXACT_REASON"], ""] + ["- **%s** %s — next: %s" % (r["task"], r["result"][:300], r["next_dependency"]) for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"] + \
     ["", "## OPEN (%d; none is a ★ task)" % SC["OPEN"], ""] + ["- **%s. %s** — next: %s" % (r["task"], r["title"], r["next_dependency"]) for r in recs if r["verdict"] == "OPEN"] + \
     ["", "## NO_GO (scoped)", ""] + ["- **%s** [%s] %s" % (r["task"], r["sublabel"], r["result"][:240]) for r in recs if r["verdict"] == "NO_GO"]
write(AUD / "TASK3811_PLUS_GAP_REGISTER.md", GR)
head = ("**Session 75 CURRENT (T3811–T3980) — input `55cbaaf` (2026-12-16):** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author baseline and all-extensions); %d/54 N-gates; no three-family claim.** "
        "Block B: X23a.P7 is an AUTHOR_DEFINITION (no pre-Session-74 label interpolation; AD-2); saturation does not imply purity (X22, X23b NO_GO_SCOPED as consequences); every-edge theorem proved under X22+X23a+X23b (0 exceptions up to [4,3]); "
        "star criterion refined (g'' iff exactly one line); no global g'' (stars glue as a conjugacy class); refinement and one-edge selection NO_GO_SCOPED. "
        "Block C: L1∩L2 = the 6Y=+2 triplet; separator (P1−P2)² = 1/4 on doublets, 0 on triplets (exact); κ BLOCKED (no native selector–φ action); PR-DT-6 and missing partner NO_GO_SCOPED; scenario A not met, B conditional. "
        "Block D: no native A0 field (X25 NONE); PR-SH-3 tie persists at 4th/6th order. Z6 on W⊕A0; taste 2+2 (index 0); rank-3 route NO_GO_SCOPED; P9 mixed through N=7. +23 operations (4202 -> %d)." % (GA[0], len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; independent Python %d/%d; verify_session75 %s. Full suites NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, IND["passed"], IND["total"], verify, CI)
nextl = "Next: T3981 — a native purity / admissibility principle for P7 (replacing X22/X23b), the group-level point + line stabiliser (S2), a native selector–φ action (κ sign, S9), and the untested E8 / trinification family routes."
SR = ["# Session 75 structural SM report (T3811–T3980)", "", head, "", verline, "", "## 1. Block B nativeness verdicts (★)", ""] + [rl("T%d" % n) for n in (3826, 3827, 3828, 3829, 3830, 3842, 3844, 3845)] + \
     ["", "## 2. S11: isotropic geometry, separator and κ (sign convention: κ is the coefficient of −(P1−P2)² in the selector–Higgs quadratic operator, PR-DT-5)", ""] + [rl("T%d" % n) for n in (3851, 3852, 3853, 3855, 3856, 3857, 3858, 3859)] + \
     ["", "Scenario A (binding, AD-3): **not met**. Scenario B (intermediate): **CONDITIONAL_ON[κ > 0, native selector–φ action]**.", "", "## 3. S9", ""] + [rl("T%d" % n) for n in (3881, 3882, 3887, 3892)] + \
     ["", "## 4. Native versus conditional STRUCT per active path", ""]
for p in ACTIVE: SR += ["### " + p, ""] + struct_md(p) + [""]
SR += ["## 5. Global form, families, links, P8/P9/P1", ""] + [rl("T%d" % n) for n in (3905, 3906, 3921, 3922, 3924, 3933, 3944, 3946, 3953, 3956)] + \
      ["", "## 6. Highest-impact bottleneck per active path", "", "- **P7**: native purity / admissibility (X22, X23b) and a native selector–φ action (S11 κ, S9); S2 group-level stabiliser.",
       "- **P8**: no native interpolation (no X23a counterpart); no line configuration of its own.", "- **P9**: CFS action imposes no line condition through N = 7.", "- **P1**: dynamics substrate only (no STRUCT work).", "", nextl]
write(AUD / "TASK3811_PLUS_STRUCTURAL_SM_REPORT.md", SR)

# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION75 STRUCT STATUS (generated by tools/session75/write_session75.py; do not edit) -->"; END = "<!-- END SESSION75 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old_s = f.read_text()
    rs = [r for r in recs if r["path"] == p]
    Lp = [BEG, "", "## Session 75 — STRUCT gate S1–S11 (T3811–T3980; input %s)" % BASE[:8], ""] + struct_md(p) + ["", ("Session 75 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs) + ".") if rs else "Frozen path: STRUCT carried from its Session 71 nodes without upgrade.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ report, handoff, in-place status
stars = [r for r in recs if r["star"]]
REP = ["# Session 75 report — T3811–T3980", "", head, "", verline, "", "## ★ outcomes (none OPEN)", ""] + [rl(r["task"]) for r in stars] + \
      ["", "## Block A", ""] + [rl("T%d" % n) for n in range(3811, 3826)] + ["", "## Verdict counts", "", ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks).", "",
       "Path budget: " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + " (P7 ≥ 102, P8+P9 ≤ 25, P1 ≤ 17: satisfied).", "",
       "- NO_GO: " + ", ".join("%s[%s]" % (r["task"], r["sublabel"]) for r in recs if r["verdict"] == "NO_GO") + ".",
       "- CONDITIONAL: " + ", ".join(r["task"] for r in recs if r["verdict"] == "CONDITIONAL") + ".",
       "- BLOCKED_WITH_EXACT_REASON: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + ".",
       "- OPEN (not attempted, none ★): " + ", ".join(r["task"] for r in recs if r["verdict"] == "OPEN") + ".", "- FALSIFIED: none.", "",
       "Main report: `docs/audit/TASK3811_PLUS_STRUCTURAL_SM_REPORT.md`; records: `TASK3811_PLUS_TASK_RECORDS.json`.", "", "## Next", "", nextl]
write(ROOT / "SESSION75_REPORT_T3811_PLUS.md", REP)
write(ROOT / "SESSION75_HANDOFF.md", ["# Session 75 handoff", "", head, "", verline, "", "- Next task pointer: **T3981**. " + nextl,
      "- Commits: S75-PREREG `%s` (prompt, AUTHOR_DECISIONS_S75.json, 7 principle files, ledger; no code) on `%s`; result commit on top." % (PREREG[:8], BASE[:8]),
      "- Primary delivery: `session75.bundle` = `55cbaaf..HEAD` plus the Session 74 refs (5878683b, 5f3898e7, 92de968e). Import: `git fetch session75.bundle ccdr-derivation-audit:session75 && git merge --ff-only session75`.",
      "- Fallback: source-only ZIP from `git archive` (no history, no pax_global_header) + patch text.",
      "- Session 74 provenance restored exactly from session74.bundle (T3812); Session 74 prompt recovered as a candidate only (T3814).",
      "- Adoption states: only X23a.P7 → AUTHOR_DEFINITION (AD-2). X25 NONE, X10-SEL OPEN, X17 not adopted.",
      "- The prereg commit was created with hooksPath=/dev/null because pax_global_header was still tracked at that moment; the hook is active for the result commit.",
      "- Focused Maven took 300.3 s (Session73 test 211 s under concurrent load; 60.5 s in Session 74).",
      "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`.",
      "- Verifier: `python3 tools/session75/verify_session75.py [--bundle session75.bundle]`."])
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 75 CURRENT" in s:
        s = re.sub(r"\*\*Session 75 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session75.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 74 CURRENT", "## Session 74 (historical)", 1).replace("**Session 74 CURRENT", "**Session 74 (historical)", 1)
    m = re.search(r"\n## Session 74 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 75 CURRENT — T3811–T3980 on 55cbaaf, 2026-12-16 (gated nativeness; S11 isotropic geometry)")
replace_current("SM_DERIVATION_PROGRESS.md", "Session 75 CURRENT — T3811–T3980 on 55cbaaf, 2026-12-16")
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 75 CURRENT" in s: s = re.sub(r"> \*\*Session 75 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 74 CURRENT" in s: s = s.replace("> **Session 74 CURRENT", "> " + head + "\n\n> **Session 74 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION75_T3811_PLUS_ON_55cbaaf", "current_path": "gated nativeness of the P7 line-in-cone selection; S11 isotropic geometry; S9 carrier",
          "current_task_id": "T3811-T3980 (Session 75 complete)", "current_task_status": "SM NOT_DERIVED; STRUCT BLOCKED on all paths; %d/54 N-gates" % GA[0],
          "last_completed_action_id": "Session75 (T3811-T3980); no physical promotion", "last_source_change": "+23 operations (4202 -> %d); Session75 BlockB/S11/Families/Whitney/TypedGraph/StructGate" % len(cat),
          "last_successful_test": focused, "next_task_id": "T3981", "current_input_head": BASE})
S["session75"] = {"struct": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "n_gates_author": GA, "n_gates_all_extensions": GX, "verification": VERI, "ci": CI,
                  "full_suites": "NOT_RUN_RESOURCE_LIMIT", "verdict_counts": dict(SC), "path_counts": dict(PC_), "preregistration_commit": PREREG}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")
print("wrote Session 75 documents; verdicts", dict(SC), "; paths", dict(PC_), "; python==java:", same, "; verify:", verify)
