#!/usr/bin/env python3
"""Session 76 (T3981-T4150) document writer. Reads the Java typed-graph export docs/audit/TASK3981_PLUS_TYPED_GRAPH.json (mathematics.topology.Session76TypedGraph),
the evidence metadata in docs/audit/evidence/session76, the task records (tools/session76/records76.py, titles verbatim from the committed prompt) and the
independent-check JSON; writes the Session 76 audit documents, registers, PATH_STATUS blocks, the chain erratum and in-place status updates. It computes no
mathematics and never reads the SM comparator (comparator codes come from the Java STRUCT table). Session 75 files are not touched.
Usage: python3 tools/session76/write_session76.py
"""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session76"): sys.path.insert(0, str(ROOT / d))
import records76  # noqa: E402
from graph71 import Ev, PATHS  # noqa: E402

AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session76"; DATE = "2026-12-16"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "ef08672"); PARENT = git("rev-parse", "55cbaaf"); PREREG = git("rev-parse", "099471e9"); S75RES = git("rev-parse", "4a80296a"); S75PRE = git("rev-parse", "082c1cb")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session76/ops76.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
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
G = json.loads((AUD / "TASK3981_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
EXT = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; AU = {x for x in EXT if nodes[x]["adoption"] != "NONE"}
ST = G["struct_table"]["states"]; A = ST["author"]; X = ST["all_extensions"]
cm, fm, tm = meta("compile_official.meta"), meta("focused_maven.meta"), meta("typed_graph_export.meta")
compile_txt = "clean offline, exit %s, %s s" % (cm.get("exit", "NOT_RUN"), cm.get("elapsed_s", "-"))
focused = ("PASS %s, exit 0, %s s" % (fm.get("result", "").split(" (")[0], fm.get("elapsed_s"))) if fm.get("exit") == "0" else "exit %s (%s)" % (fm.get("exit", "NOT_RUN"), fm.get("result", "-"))
vj = EV / "verify_session76.json"; VER = json.loads(vj.read_text()) if vj.exists() else None
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:60] for c in VER["checks"] if not c["pass"]))) if VER else "run once after the result commit (docs/audit/evidence/session76/verify_session76.json, reported in the handoff addendum)"
IND = json.loads((EV / "check_independent76.json").read_text())
recs = records76.records(); BUD = records76.budget(recs); SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs)
assert BUD["ok"] and not BUD["star_open"], BUD
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": "%d/%d" % (IND["passed"], IND["total"])}
R = {r["task"]: r for r in recs}
TIMING = {"source": "development runs of the registered operations (op driver, JDK 17, -Xmx3g); official Maven timing in focused_maven.meta",
          "invariant-algebra-76": 15.4, "kinetic-form-76": 0.1, "boundedness-76": 2.6, "purity-vacuum-76": 0.1, "strip-vacua-76 [3,3] per chamber": 0.3, "strip-vacua-76 [4,4] per chamber": 9.9,
          "portal-nolink-76": 12.0, "selector-hessian-76": 0.1, "accidental-symmetry-76": 3.6, "torsor-76": 0.1, "groupoid-76": 0.1, "wilson-76": 0.1, "covariant-portal-76": 0.1,
          "anti-splitting-76": 0.1, "protected-kernel-76": 2.5, "carriers-76": 0.1, "yukawa-cg-76": 0.1, "group-stabiliser-76": 0.5, "family-routes-76": 38.6, "p9-n8-76": 2.7,
          "Session76CriticalDerivationTest (official focused run, 8 tests)": 21.7, "check_independent76.py (official single run)": 5.7}

# ------------------------------------------------------------------------------------------------ STRUCT re-evaluation (comparator codes from the Java table)
def struct(E):
    ev = Ev(nodes, set(E)); out = {}
    for p in PATHS:
        tier = "STRUCT76" if p in ACTIVE else "STRUCT"; blocking = []; allg = True; onlyc = True; codes = {}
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
P7MIN = ["a native action principle fixing the X26.P7 signs (gamma, eps, kappa, mu^2; T3997, T4012)", "a native line selection (X14 content; one-line-per-star never dynamical for a > 0, T4002)",
         "a native family mechanism (X16.P7; every pre-registered route NO_GO_SCOPED, T4108)", "native link sections / connection / dynamics for S10 (X17-min; torsor geometry only native, T4030)",
         "a native protected light-doublet carrier (scenario A, PR-DT-7 NO_GO_SCOPED on every carrier, T4060)", "a native A0-valued bosonic field (X25 NONE) for kappa / mu^2 / orientation"]
dump(AUD / "TASK3981_PLUS_SCENARIO_MATRIX.json", {
    "session": 76, "basis": BASE, "generator": "tools/session76/write_session76.py (Python re-evaluation of the Java typed graph v11; comparator codes from the Java table)",
    "python_matches_java_outcomes": same, "states": {k: {p: v[p] for p in PATHS} for k, v in scen.items()},
    "author_plus_single_extension_struct": single, "minimum_repair_sets": REPAIR, "p7_minimum_repair_set": P7MIN,
    "s11_scenarios": {"A (binding, AD-3)": "NOT MET: PR-DT-7 NO_GO_SCOPED on all six carriers (T4053-T4060)",
                      "B (intermediate)": "CONDITIONAL_ON[X25, X26.P7.kappa > 0] (T4061); no-link kappa BLOCKED (T4003); link (PR-DT-8b) FALSIFIED: kappa_8b = 0 (T4031)"},
    "s10_models": {"torsor geometry": "native (T4026-T4029)", "X17-min sections / connection / dynamics": "CONDITIONAL_ON[X17] (T4030)"},
    "n_gates": {"author": dict(zip(["derived", "conditional", "fail"], GA)), "all_extensions": dict(zip(["derived", "conditional", "fail"], GX))},
    "note": "STRUCT never promotes N-gates; frozen P2-P6 rows use their Session 71 STRUCT nodes without upgrade."})

# ------------------------------------------------------------------------------------------------ typed graph schema / md / proof dependencies
schema = json.loads((AUD / "TASK3811_PLUS_TYPED_GRAPH.schema.json").read_text())
schema["title"] = "Session 76 nine-path typed graph v11 (Java export)"; schema.setdefault("properties", {})["session"] = {"const": 76}
dump(AUD / "TASK3981_PLUS_TYPED_GRAPH.schema.json", schema)
kinds = Counter(n["kind"] for n in G["nodes"]); s76 = [n for n in G["nodes"] if n["session"] == 76]
TGM = ["# Session 76 typed graph v11 (T3981–T4150)", "", "Generated from `mathematics.topology.Session76TypedGraph` (Java source of truth); %d nodes, %d edges, %d violations; Python re-propagation matches Java outcomes: **%s**." % (G["n_nodes"], G["n_edges"], len(G["violations"]), same), "",
       "Node kinds: " + ", ".join("%s %d" % kv for kv in sorted(kinds.items())) + ".", "",
       "Changed versus the Session 75 author state: " + (", ".join("`%s` %s" % kv for kv in G.get("changed_vs_session75_author", {}).items()) or "none") + ".", "",
       "Wiring: STRUCT76 (P7) replaces selection_chain75 → selection_chain76, families75 → families76, orientation75 → orientation76, local_gauge72 → s10_76 (any-of: local_gauge72 | s10_torsor76, the latter needs X.X17), triplet_fate75 → triplet_fate76, and adds group_stab76 (S2) and yukawa_cg76 (S8). X.X26.P7 is an EXT node with adoption NONE.", "",
       "## Session 76 nodes", "", "| id | kind | own claim | author | all extensions |", "|---|---|---|---|---|"] + \
      ["| `%s` | %s | %s | %s | %s |" % (n["id"], n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"]) for n in s76] + ["", "## Minimum repair sets (all-extensions tags / blocking nodes)", ""]
for p in ACTIVE: TGM += ["- **%s**: extensions %s; blockers %s" % (p, ", ".join(REPAIR[p]["extensions"]) or "-", ", ".join(REPAIR[p]["blocking_nodes_all_extensions"][:12]) or "-")]
TGM += ["", "P7 minimum native repair set (T4118): " + "; ".join(P7MIN) + "."]
write(AUD / "TASK3981_PLUS_TYPED_GRAPH.md", TGM)
dump(AUD / "TASK3981_PLUS_PROOF_DEPENDENCIES.json", {"session": 76, "generator": "typed graph v11 closure", "nodes": {n["id"]: {"all_of": n["all_of"], "any_of": n["any_of"], "own_claim": n["own_claim"], "source": n["source"]} for n in s76},
    "struct76": {p: {k: {"author": A[p]["components"][k]["status"], "all_extensions": X[p]["components"][k]["status"]} for k in A[p]["components"]} for p in ACTIVE}})

# ------------------------------------------------------------------------------------------------ extension register v11, decision packet v9
reg75 = json.loads((AUD / "TASK3811_PLUS_EXTENSION_REGISTER.json").read_text())
ext = []
for e in reg75["extensions"]:
    e = dict(e); gid = "X." + e["id"]
    if gid in nodes: e["adoption"] = nodes[gid]["adoption"]
    e["struct76_nodes_conditional_on_it"] = sorted(i for i in nodes if re.fullmatch(r"P\d\.STRUCT76\.S\d+", i) and any(t.split(":")[0] == e["id"] for t in X[i.split(".")[0]]["components"][i.split(".")[-1]].get("tags", [])))
    e.pop("struct75_nodes_conditional_on_it", None); ext.append(e)
known = {e["id"] for e in ext}
X26 = {"a (Dirichlet / kinetic)": {"status": "NONZERO_FIXED_SIGN", "region": "a > 0 (kinetic positivity, cotangent weights positive iff alpha > 1/2; CONDITIONAL_ON[X3])", "task": "T3998"},
       "m (vertex mass)": {"status": "NONZERO_SIGN_OPEN", "region": "zero field is the minimum iff m >= 0", "task": "T4000"},
       "g1 (h^2)": {"status": "NONZERO_SIGN_OPEN", "region": "g1 >= 0 (boundedness)", "task": "T3999"},
       "gamma (|q|^2)": {"status": "NONZERO_SIGN_OPEN", "region": "g1 + 8 gamma >= 0 (rho_max = 8, necessary and sufficient)", "task": "T3999"},
       "eps (edge |q(x_i, x_j)|^2)": {"status": "NONZERO_SIGN_OPEN", "region": "sufficient g1 + 8 gamma^- + 4 d_max eps^- >= 0", "task": "T3999"},
       "kappa (portal, coefficient of -(P1 - P2)^2)": {"status": "UNCONSTRAINED", "region": "-", "task": "T4003; link version kappa_8b = 0 (T4031)"},
       "mu^2": {"status": "UNCONSTRAINED", "region": "-", "task": "T4004"},
       "phi-sector quartics (2, X25-conditional)": {"status": "UNCONSTRAINED", "region": "-", "task": "T4003"}}
for gid in EXT:
    if gid[2:] not in known:
        e = {"id": gid[2:], "adoption": nodes[gid]["adoption"], "resolution": nodes[gid].get("resolution", "-"), "scope": nodes[gid].get("regime", ""), "session_added": 76, "note": nodes[gid]["source"]}
        if gid == "X.X26.P7": e["coefficients"] = X26
        ext.append(e)
dump(AUD / "TASK3981_PLUS_EXTENSION_REGISTER.json", {"schema": "extension-register v11", "session": 76, "date": DATE, "basis_head": BASE,
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S76.json (sha256 %s)" % sha(AUD / "AUTHOR_DECISIONS_S76.json"),
    "adoption_changes_vs_v10": [], "added_vs_v10": ["X26.P7 (NONE; AD-9)"],
    "nativeness_verdicts": {"X26.P7": "NONE: no native action principle fixes any coefficient sign beyond a > 0 (T3997, T4012)", "X17": "not adopted (AD-5); torsor geometry native, sections / dynamics CONDITIONAL_ON[X17-min] (AD-8, T4030)",
                            "X22.P7": "dynamically realised only in the X26 chamber gamma, eps > 0 (T4010)", "X23b.P7": "never dynamically selected for a > 0 (T4002, T4010)",
                            "X25": "NONE (AD-4); induced action not native (AD-10, T4008)", "X16.P7": "every native route NO_GO_SCOPED (T4110)"},
    "extensions": ext})
PK = ["# Author Decision Packet v9 — Session 76 (T3981–T4150)", "", "Binding inputs: `docs/audit/AUTHOR_DECISIONS_S76.json` (AD-1..AD-10, committed in S76-PREREG `%s`). Computed consequences follow; no adoption state was changed by a computation." % PREREG[:8], "",
      "| Item | Binding input | Computed consequence (Session 76) | Question for the author |", "|---|---|---|---|",
      "| P7 action | AD-9, AD-10 | complete candidate invariant family (T3996); only the Dirichlet form is native; 5 selector coefficients free (T3997: NO_GO[UNDERDETERMINED]) | supply a native variational principle, or adopt X26.P7 signs as an extension? (Q-76.1) |",
      "| X26.P7 | AD-9 | a > 0 fixed by kinetic positivity (X3); m, g1, gamma, eps sign-open with exact regions; kappa, mu^2, phi quartics unconstrained (T4012) | which chamber, if any, to adopt? |",
      "| purity / admissibility | AD-1 | realised only for gamma > 0, eps > 0 (T4000, T4001); one-line-per-star never a minimiser for a > 0 (sign-only theorem, T4002) | — |",
      "| S10 / links | AD-8 | torsor geometry native (dim 33, stabiliser 13, Ad(U) Stab(p1) = Stab(p2)); sections, connection, dynamics CONDITIONAL_ON[X17-min] (T4030); PR-DT-8b FALSIFIED (T4031) | adopt X17-min? (Q-76.2) |",
      "| S11 scenario A | AD-3 | PR-DT-7 NO_GO_SCOPED on all six carriers; common kernel = T (triplet) (T4053–T4060) | test a native discrete symmetry acting on T only? (Q-76.3) |",
      "| X25 / induced action | AD-4, AD-10 | induced action needs phi (X25 NONE) and a regulator class: not native (T4008) | — |",
      "| X16.P7 | AD-6 | E8 + Lorentz, trinification, triality, mirror, taste, same-line, torsor-link: all NO_GO_SCOPED (T4108) | — |",
      "| Y1 / AD-7 items | AD-7 | recorded unchanged | — |",
      "| T4084 | — | M_{3,2}(C) equivariant isomorphism not re-verified (BLOCKED, budget) | — |", "",
      "Q-76.4: confirm that the chain erratum (`docs/audit/ERRATUM_S75_CHAIN_CONVENTION.md`) is the convention for future sessions."]
write(AUD / "TASK3981_PLUS_AUTHOR_DECISION_PACKET.md", PK)

# ------------------------------------------------------------------------------------------------ task records, registers
dump(ROOT / "TASK3981_PLUS_TASK_RECORDS.json", {"session": 76, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": BASE, "preregistration_commit": PREREG,
    "SM": "NOT_DERIVED", "structural_sm": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "gates_passed": "%d/54" % GA[0],
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S76.json", "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "next_task": "T4151",
    "enum": records76.ENUM, "no_go_sublabels": records76.SUBLABELS, "statistics_tags": records76.STATS, "path_tags": records76.PATHS,
    "title_source": "bold lead of each task in docs/prompts/SESSION76_PROMPT_T3981-T4150.md, verbatim", "verdict_counts": dict(SC), "path_counts": dict(PC_), "verification": VERI, "records": recs})
BLK = [{"task": r["task"], "verdict": r["verdict"], "reason": r["result"], "next_dependency": r["next_dependency"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]
dump(ROOT / "TASK3981_PLUS_BLOCKER_REGISTER.json", {"session": 76, "blocked": BLK, "open": [{"task": r["task"], "reason": r["result"]} for r in recs if r["verdict"] == "OPEN"]})
dump(ROOT / "TASK3981_PLUS_FALSIFICATIONS.json", {"session": 76, "falsifications": [
    {"id": "PR-DT-8b", "task": "T4031", "prereg": "PR-DT-8b @ %s" % PREREG[:8], "statement": "a covariant link term P2 phi2 - U P1 phi1 generates the S-portal", "result": "FALSIFIED: rho_A0(U) P1 rho_A0(U)^-1 = P2, so the covariant difference is P2(phi2 - U phi1) and kappa_8b = 0 (10/10 samples)"},
    {"id": "AS_univ", "task": "T4052", "prereg": "PR-REG-1 @ %s" % PREREG[:8], "statement": "every selector-built quadratic operator makes the doublets heavier than the triplets", "result": "FALSIFIED in C1 (O* = -P1 - P2 + 4 P1P2) and in C2 ((P1 + P2)^2 puts T~ at 1)"},
    {"id": "AS_both (C1)", "task": "T4052", "prereg": "PR-REG-1 @ %s" % PREREG[:8], "statement": "in the full commutant C1 both doublets are at least as heavy as T", "result": "FALSIFIED by O* (doublets -1/2, T 0); holds in C2"},
    {"id": "line selection by the full action", "task": "T4019", "prereg": "PR-ACT-1 @ %s" % PREREG[:8], "statement": "the full candidate action selects one-line-per-star configurations", "result": "FALSIFIED for every a > 0 chamber (sign-only theorem T4002)"}],
    "note": "NO_GO results carry their scope in the task records; FALSIFIED is used only for pre-registered hypotheses refuted by an exact computation."})
dump(AUD / "TASK3981_PLUS_PATH_BUDGET.json", {"session": 76, "counts": dict(PC_), "rules": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "satisfied": BUD["ok"],
    "per_task": {r["task"]: r["path"] for r in recs}})

# ------------------------------------------------------------------------------------------------ baseline, evidence, verification summary, manifest
restored = [l for l in git("diff", "--name-only", "--diff-filter=A", BASE, PREREG).split("\n") if l and "session76" not in l and "SESSION76" not in l and "S76" not in l and "TASK3981" not in l]
dump(AUD / "TASK3981_PLUS_BASELINE.json", {"session": 76, "input_head": BASE, "parent": PARENT, "branch": "ccdr-derivation-audit", "preregistration_commit": PREREG,
    "session75_commits": {"S75-PREREG": S75PRE or "082c1cb", "S75-RESULTS": S75RES}, "session75_recovery": "EXACT from session75.bundle; merged as second parent of the prereg commit",
    "upload_loss": {"files_restored": len(restored), "executable_modes_restored": 24, "pax_global_header": "removed in the prereg commit", ".gitattributes": "restored"},
    "source_hashes": {f: sha(ROOT / f) for f in ["docs/prompts/SESSION76_PROMPT_T3981-T4150.md", "docs/audit/AUTHOR_DECISIONS_S76.json", "groupimp/pom.xml"]},
    "session75_verification_recorded": {"compile": "20.9 s exit 0", "focused": "32/32 in 300.3 s", "python": "16/16", "verify75": "12/12", "operations": 4225, "typed_graph_v10": "862 nodes / 1646 edges"},
    "toolchain": {"jdk": "17.0.21.1", "maven": "3.9.11", "mode": "offline (-o)"},
    "verification_budget_plan": ["one clean offline compile", "one focused Maven invocation (S76 + S75/74/73/72/71 critical + catalogue)", "one check_independent76.py run", "one verify_session76.py run"]})
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session76/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta", "typed_graph_export.meta", "check_independent76.json")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*"))
dump(AUD / "TASK3981_PLUS_EVIDENCE_BUNDLE.json", {"session": 76, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE],
    "preregistration_ledger": evf("docs/audit/TASK3981_PLUS_PREREGISTRATION_LEDGER.json"), "session75_restored_exact": [evf(p) for p in restored],
    "timing": TIMING, "comparator_isolation": "verify_session76 check 7 (grep + mutation)", "independent_python": "docs/audit/evidence/session76/check_independent76.json",
    "verifier": "docs/audit/evidence/session76/verify_session76.json (written by the single verifier run)"})
dump(AUD / "TASK3981_PLUS_VERIFICATION_SUMMARY.json", {"session": 76, "compile_official": dict(cm, log="docs/audit/evidence/session76/compile_official.log.txt"), "focused_maven": dict(fm, log="docs/audit/evidence/session76/focused_maven.log.txt"),
    "typed_graph_export": tm, "independent_python": {"tool": "tools/session76/check_independent76.py", "result": "%d/%d" % (IND["passed"], IND["total"])},
    "verifier": {"command": "python3 tools/session76/verify_session76.py --bundle session76.bundle", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "python_matches_java_struct": same})
changed = sorted(set(git("diff", "--name-only", BASE).split()) | set(l[3:] for l in subprocess.run(["git", "status", "--porcelain", "-uall"], cwd=ROOT, capture_output=True, text=True).stdout.split("\n") if l.strip()))
dump(AUD / "TASK3981_PLUS_SOURCE_MANIFEST.json", {"session": 76, "basis": BASE, "files": [{"path": f, "sha256": sha(ROOT / f) if (ROOT / f).is_file() else "DELETED"} for f in changed
    if "SOURCE_MANIFEST" not in f and "evidence/session76" not in f and "VERIFICATION_SUMMARY" not in f and "UPLOAD_" not in f]})

# ------------------------------------------------------------------------------------------------ erratum
write(AUD / "ERRATUM_S75_CHAIN_CONVENTION.md", ["# Erratum (Session 76, %s): breaking-chain convention in Session 75 documents" % DATE, "",
    "Session 75 records and reports are left byte-for-byte unchanged; this note supersedes their chain statements for live documentation.", "",
    "**Correct convention.** Lie-algebra stabilisers along the selector chain: `so(10): 45 → 24 → 12 → 9` and `k = so(10) ⊕ u(1)_c: 46 → 25 → 13 → 10` "
    "(full algebra → stabiliser of one pure point e1 (u(5) type) → point + line stabiliser g'' → stabiliser of the two-line / centre-fixed data). The k chain is the so(10) chain plus the one central direction at every stage.", "",
    "**Historical tables that used the mixed chain** (`46 → 25 → 12 → 9`, differences `21 / 13 / 3`, which compares the k stabiliser 25 with the so(10) stabiliser 12): "
    "Session 71 T3172 (`TASK3131_PLUS_TASK_RECORDS.json`, `docs/audit/TASK3131_PLUS_MATHEMATICAL_RESULTS.md`; certificate row 3173 of the Session 71 Higgs operation, asserted as `46, 25, 12, 9, 21, 13, 3` in `Session71CriticalDerivationTest`); "
    "Session 73 T3551 / T3572 (`TASK3471_PLUS_TASK_RECORDS.json`, `docs/audit/TASK3471_PLUS_MATHEMATICAL_RESULTS.md`, rows asserted in `Session73CriticalDerivationTest`, with the claim 'Goldstone counts match'); "
    "the prompts of Sessions 72, 73 and 75 (T3351, T3572, T3944). Session 75 T3944 already computed the correct chains and flagged the mix; its records, reports and the Session 75 typed graph are correct and stay byte-for-byte unchanged. "
    "The Session 71 / 73 operations and tests are historical evidence and are not edited (their rows are internally consistent as the numbers k, stab_k(e1), g''_so(10), ...); live Session 76 documents and graph nodes use the corrected chains only.", "",
    "**What the numbers are.** 45, 24, 12, 9 (so(10)) and 46, 25, 13, 10 (k) are dimensions of Lie-algebra stabilisers. The differences 21, 12, 3 are tangent dimensions of the orbits (21 = real dimension of the pure-spinor cone orbit through e1, 12 = Gr-type line data through e1, 3 = remaining two-line data); the extra central direction of k is not an orbit direction (it acts on W by a phase and fixes every projective point).", "",
    "**Eaten Goldstones.** The Session 73 statement 'Goldstone counts match' is superseded. No count of eaten Goldstone modes follows from the dimension chain alone. Broken directions could be eaten only in a genuinely gauged model with dynamical link variables (X17-min, CONDITIONAL; Session 76 T4030, T4032: 33 broken directions per link from dim k − dim T_ij). Session 76 does not adopt such a model."])

# ------------------------------------------------------------------------------------------------ mathematical results, gap register, structural report
def rl(t): r = R[t]; return "- **%s. %s** — %s%s: %s" % (t, r["title"], r["verdict"], ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else ""), r["result"])
BLOCKS = [("B — P7 native bosonic action, coefficients and vacua (★)", 3996, 4025), ("C — transporter torsors, groupoids and S10 (AD-8)", 4026, 4050), ("D — anti-splitting and S11 carriers (PR-DT-7)", 4051, 4075),
          ("E — Yukawa CG, group-level stabiliser, exotics", 4076, 4095), ("F — families", 4096, 4115), ("G — end-to-end flow, P8/P9, P1, cross-path", 4116, 4135)]
MR = ["# Session 76 mathematical results (T3981–T4150)", "", "Every row is a certificate row of a registered `CCDRFinitePath.*-76` operation reached through its DAOModuleFlow typed flow and asserted in `Session76CriticalDerivationTest`, unless marked otherwise. Independent Python: %d/%d (`check_independent76.json`)." % (IND["passed"], IND["total"]), ""]
for name, a, b in BLOCKS:
    MR += ["## Block " + name, ""] + [rl("T%d" % n) for n in range(a, b + 1) if R["T%d" % n]["verdict"] != "PROVEN_AND_IMPLEMENTED" or n in (4012, 4092)] + [""]
write(AUD / "TASK3981_PLUS_MATHEMATICAL_RESULTS.md", MR)
GR = ["# Session 76 gap register", "", "## BLOCKED_WITH_EXACT_REASON (%d)" % SC["BLOCKED_WITH_EXACT_REASON"], ""] + ["- **%s** %s — next: %s" % (r["task"], r["result"][:300], r["next_dependency"]) for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"] + \
     ["", "## OPEN (%d)" % SC["OPEN"], ""] + ["- **%s. %s**" % (r["task"], r["title"]) for r in recs if r["verdict"] == "OPEN"] + \
     ["", "## PARTIALLY_PROVEN (%d)" % SC["PARTIALLY_PROVEN"], ""] + ["- **%s** %s — missing: %s" % (r["task"], r["result"][:240], r["next_dependency"]) for r in recs if r["verdict"] == "PARTIALLY_PROVEN"] + \
     ["", "## NO_GO (scoped)", ""] + ["- **%s** [%s] %s" % (r["task"], r["sublabel"], r["result"][:240]) for r in recs if r["verdict"] == "NO_GO"]
write(AUD / "TASK3981_PLUS_GAP_REGISTER.md", GR)
head = ("**Session 76 CURRENT (T3981–T4150) — input `ef08672` (2026-12-16):** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author baseline and all-extensions); %d/54 N-gates; no three-family claim.** "
        "Block B: complete candidate invariant family for the P7 bosonic action (C1), but no native action principle (only the Dirichlet form is native; NO_GO[UNDERDETERMINED]); rho_max = 8 gives the exact vertex boundedness region; "
        "purity / admissibility are vacuum conditions only in the X26 chamber gamma, eps > 0; one-line-per-star configurations are never minimisers for a > 0 (sign-only theorem); all unresolved signs in X26.P7. "
        "Block C: native transporter torsors (dim 33, stabiliser 13) and groupoid; sections / connection / dynamics CONDITIONAL_ON[X17-min]; PR-DT-8b FALSIFIED (kappa_8b = 0). "
        "Block D: commutant dim 4; AS_univ refuted; PR-DT-7 NO_GO_SCOPED on every carrier (common kernel = the triplet). Block E: Yukawa CG (9 blocks, down = lepton, up = Dirac nu, no Majorana from A0); g'' group-level data (Z6 kernel). "
        "Block F: every family route NO_GO_SCOPED (E8 + Lorentz impossible, triality off W, mirror vector-like). P9 N = 8 mixed. +21 operations (4225 -> %d)." % (GA[0], len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; independent Python %d/%d; verify_session76 %s. Full suites NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, IND["passed"], IND["total"], verify, CI)
nextl = "Next: T4151 — a native coefficient / action principle fixing the X26.P7 signs (or an author adoption), a native protected light-doublet carrier (scenario A), and X17-min link dynamics for S10."
SR = ["# Session 76 structural SM report (T3981–T4150)", "", head, "", verline, "", "## 1. P7 bosonic action (★)", ""] + [rl("T%d" % n) for n in (3996, 3997, 3998, 3999, 4000, 4001, 4002, 4003, 4004, 4007, 4012)] + \
     ["", "## 2. S10: torsors and groupoid (AD-8)", ""] + [rl("T%d" % n) for n in (4026, 4027, 4029, 4030, 4031)] + \
     ["", "## 3. S11: anti-splitting and carriers (convention M^2 = mu^2 I − kappa (P1 − P2)^2 + M^2_other)", ""] + [rl("T%d" % n) for n in (4051, 4052, 4053, 4055, 4060, 4061)] + \
     ["", "Scenario A (binding, AD-3): **not met**. Scenario B (intermediate): **CONDITIONAL_ON[X25, kappa > 0]**.", "", "## 4. Yukawa, group, families", ""] + [rl("T%d" % n) for n in (4076, 4077, 4078, 4080, 4096, 4098, 4099, 4108)] + \
     ["", "## 5. Native versus conditional STRUCT per active path", ""]
for p in ACTIVE: SR += ["### " + p, ""] + struct_md(p) + [""]
SR += ["## 6. P8 / P9 / P1", ""] + [rl("T%d" % n) for n in (4123, 4124, 4126, 4129)] + \
      ["", "## 7. Highest-impact bottleneck per active path", "", "- **P7**: a native action principle fixing the X26.P7 signs (purity needs gamma, eps > 0; kappa, mu^2 free) and a native line selection; then S11 scenario A and S10 dynamics.",
       "- **P8**: no action principle on the order structure (T4124).", "- **P9**: the CFS action imposes no line condition through N = 8 (T4126).", "- **P1**: MAP only (T4129).", "",
       "Literature labels (no claims imported): missing-partner mechanism, Dimopoulos–Wilczek, pseudo-Goldstone Higgs, gauge–Higgs unification (T4066).", "", nextl]
write(AUD / "TASK3981_PLUS_STRUCTURAL_SM_REPORT.md", SR)

STATS_MD = ["# Session 76 statistics audit", "", "| Tag | Tasks |", "|---|---|"] + ["| %s | %s |" % (t, ", ".join(r["task"] for r in recs if r["statistics"] == t) or "-") for t in records76.STATS] + \
    ["", "- The selector x (W-valued 0-cochain) and phi (A0, X25-conditional) are bosonic background data; no boson–fermion bilinear is used as a mass term (T4013).",
     "- Yukawa blocks (T4076–T4080) are fermion–fermion–boson couplings; transporters and links are bosonic geometric data (T4039).",
     "- Carriers in Block D are tagged per carrier (A0 operators BOSONIC_A0, gauge directions GEOMETRIC, selector fluctuations BOSONIC_SELECTOR); no mixed-carrier mass term (T4071)."]
write(AUD / "TASK3981_PLUS_STATISTICS_AUDIT.md", STATS_MD)

# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION76 STRUCT STATUS (generated by tools/session76/write_session76.py; do not edit) -->"; END = "<!-- END SESSION76 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old_s = f.read_text()
    rs = [r for r in recs if r["path"] == p]
    Lp = [BEG, "", "## Session 76 — STRUCT gate S1–S11 (T3981–T4150; input %s)" % BASE[:8], ""] + struct_md(p) + ["", ("Session 76 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs) + ".") if rs else "Frozen path: STRUCT carried from its Session 71 nodes without upgrade.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ report, handoff, in-place status
stars = [r for r in recs if r["star"]]
REP = ["# Session 76 report — T3981–T4150", "", head, "", verline, "", "## ★ outcomes (none OPEN)", ""] + [rl(r["task"]) for r in stars] + \
      ["", "## Block A", ""] + [rl("T%d" % n) for n in range(3981, 3996)] + ["", "## Verdict counts", "", ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks).", "",
       "Path budget: " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + " (P7 ≥ 102, P8+P9 ≤ 25, P1 ≤ 17: satisfied).", "",
       "- NO_GO: " + ", ".join("%s[%s]" % (r["task"], r["sublabel"]) for r in recs if r["verdict"] == "NO_GO") + ".",
       "- CONDITIONAL: " + ", ".join("%s %s" % (r["task"], r.get("conditional_on", "")) for r in recs if r["verdict"] == "CONDITIONAL") + ".",
       "- BLOCKED_WITH_EXACT_REASON: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + ".",
       "- PARTIALLY_PROVEN: " + ", ".join(r["task"] for r in recs if r["verdict"] == "PARTIALLY_PROVEN") + ".",
       "- FALSIFIED: " + ", ".join(r["task"] for r in recs if r["verdict"] == "FALSIFIED") + " (PR-DT-8b; line selection by the full action).", "- OPEN: none.", "",
       "Limitation (T4002): chamber minimisers other than (+,+,+) were computed with unit coefficient magnitudes as fixed by PR-ACT-1; only the sign-only theorem is magnitude-independent.", "",
       "Main report: `docs/audit/TASK3981_PLUS_STRUCTURAL_SM_REPORT.md`; records: `TASK3981_PLUS_TASK_RECORDS.json`; chain erratum: `docs/audit/ERRATUM_S75_CHAIN_CONVENTION.md`.", "", "## Next", "", nextl]
write(ROOT / "SESSION76_REPORT_T3981_PLUS.md", REP)
write(ROOT / "SESSION76_HANDOFF.md", ["# Session 76 handoff", "", head, "", verline, "", "- Next task pointer: **T4151**. " + nextl,
      "- Commits: S76-PREREG `%s` (prompt, AUTHOR_DECISIONS_S76.json, 7 principle files, register v11 snapshot, ledger; hygiene merge with the Session 75 tip `%s` as second parent; no code) on `%s`; result commit S76-RESULTS on top." % (PREREG[:8], S75RES[:8], BASE[:8]),
      "- Primary delivery: `session76.bundle` = `ef08672..HEAD` plus refs `session75-results` (4a80296a) and `session74-results` (92de968e). Import: `git fetch session76.bundle ccdr-derivation-audit:session76 && git merge --ff-only session76`.",
      "- Fallback: source-only ZIP from `git archive` (no Git ancestry, no pax_global_header) + patch text; after upload run `python3 tools/session76/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .` (see `docs/audit/UPLOAD_CHECKLIST.md`).",
      "- Session 75 provenance recovered EXACT from session75.bundle (T3982); Session 75 files unchanged; chain erratum is a separate note (T3993).",
      "- Adoption states: unchanged. X26.P7 added with adoption NONE; X17 NONE; X25 NONE.",
      "- Verifier: `python3 tools/session76/verify_session76.py --bundle session76.bundle`.", "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`."])
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 76 CURRENT" in s:
        s = re.sub(r"\*\*Session 76 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session76.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 75 CURRENT", "## Session 75 (historical)", 1).replace("**Session 75 CURRENT", "**Session 75 (historical)", 1)
    m = re.search(r"\n## Session 75 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 76 CURRENT — T3981–T4150 on ef08672, 2026-12-16 (P7 bosonic action, torsors, anti-splitting)")
replace_current("SM_DERIVATION_PROGRESS.md", "Session 76 CURRENT — T3981–T4150 on ef08672, 2026-12-16")
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 76 CURRENT" in s: s = re.sub(r"> \*\*Session 76 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 75 CURRENT" in s: s = s.replace("> **Session 75 CURRENT", "> " + head + "\n\n> **Session 75 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION76_T3981_PLUS_ON_ef08672", "current_path": "P7 native bosonic action and X26.P7 signs; transporter torsors (AD-8); anti-splitting / S11 carriers; Yukawa CG; families",
          "current_task_id": "T3981-T4150 (Session 76 complete)", "current_task_status": "SM NOT_DERIVED; STRUCT BLOCKED on all paths; %d/54 N-gates" % GA[0],
          "last_completed_action_id": "Session76 (T3981-T4150); no physical promotion", "last_source_change": "+21 operations (4225 -> %d); Session76 Action/Torsor/S11/Groups/TypedGraph/StructGate" % len(cat),
          "last_successful_test": focused, "next_task_id": "T4151", "current_input_head": BASE})
S["session76"] = {"struct": {p: {"author": A[p]["outcome"], "all_extensions": X[p]["outcome"]} for p in PATHS}, "n_gates_author": GA, "n_gates_all_extensions": GX, "verification": VERI, "ci": CI,
                  "full_suites": "NOT_RUN_RESOURCE_LIMIT", "verdict_counts": dict(SC), "path_counts": dict(PC_), "preregistration_commit": PREREG}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")
print("wrote Session 76 documents; verdicts", dict(SC), "; paths", dict(PC_), "; python==java:", same, "; verify:", verify)
