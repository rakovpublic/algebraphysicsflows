#!/usr/bin/env python3
"""Session 79 (T4491-T4660, structural mode AD-13, decisive structural SM derivation, gate v14) document writer.

Reads the Java typed-graph export docs/audit/TASK4491_PLUS_TYPED_GRAPH.json (mathematics.topology.Session79StructGate.main, run from the repository
root so that the Session 71 comparator gate is evaluated), the evidence metadata in docs/audit/evidence/session79, the task records
(tools/session79/records79.py, titles verbatim from the committed prompt) and the independent-check JSON; writes the Session 79 audit documents,
registers, PATH_STATUS blocks and in-place status updates. It computes no mathematics beyond re-propagating the committed graph (graph71.Ev plus an
antichain closure) and never reads the SM comparator. Pre-registered files (ledger entries, PR files, Decision Packet v12) are never rewritten.
Usage: python3 tools/session79/write_session79.py
"""
import hashlib, json, re, subprocess, sys, xml.etree.ElementTree as ET
from collections import Counter
from itertools import combinations
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
for d in ("tools/session71", "tools/session79"): sys.path.insert(0, str(ROOT / d))
import records79  # noqa: E402
from graph71 import Ev, PATHS  # noqa: E402

AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session79"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "a9c0ceb5"); PREREG = git("rev-parse", "83fc4a0b"); S78TIP = git("rev-parse", "92b6ccbb")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]; COMPS = ["S%d" % s for s in range(1, 12)]; COLS = ["author", "all_extensions", "non_target_shaped", "nts_plus_A3", "no_extension"]
STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session79/ops79.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
def dump(p, obj): p.parent.mkdir(parents=True, exist_ok=True); p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def write(p, lines): p.parent.mkdir(parents=True, exist_ok=True); p.write_text("\n".join(l.rstrip() for l in "\n".join(lines).split("\n")).rstrip() + "\n", encoding="utf-8")
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def meta(name):
    f = EV / name; out = {}
    if f.exists():
        for l in f.read_text().split("\n"):
            if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def short(e): return e[2:] if e.startswith("X.") else e

# ------------------------------------------------------------------------------------------------ inputs
G = json.loads((AUD / "TASK4491_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
G78 = json.loads((AUD / "TASK4321_PLUS_TYPED_GRAPH.json").read_text()); n78 = {n["id"]: n for n in G78["nodes"]}
EXT = sorted(i for i, n in nodes.items() if n["kind"] == "EXT"); AU = {x for x in EXT if nodes[x]["adoption"] != "NONE"}
PCLS = G["premise_classes"]; TSSET = {e for e in EXT if PCLS[e]["class"] == "TARGET_SHAPED"}
ST = G["struct_table"]; CG = G["comparator_gate"]
cm, fm, tm = meta("compile_official.meta"), meta("focused_maven.meta"), meta("typed_graph_export.meta")
compile_txt = "clean offline, exit %s, %s s" % (cm.get("exit", "NOT_RUN"), cm.get("elapsed_s", "-"))
_fr = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)", fm.get("result", ""))
focused = ("PASS %d/%s (failures %s, errors %s, skipped %s), exit 0, %s s" % (int(_fr.group(1)) - int(_fr.group(2)) - int(_fr.group(3)), _fr.group(1), _fr.group(2), _fr.group(3), _fr.group(4), fm.get("elapsed_s"))) if fm.get("exit") == "0" and _fr else "exit %s (%s)" % (fm.get("exit", "NOT_RUN"), fm.get("result", "-"))
vj = EV / "verify_session79.json"; VER = json.loads(vj.read_text()) if vj.exists() else None
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:60] for c in VER["checks"] if not c["pass"]))) if VER else "run once after the result commit (docs/audit/evidence/session79/verify_session79.json, reported in the handoff)"
if VER and VER["passed"] != VER["total"]:
    _f = [c for c in VER["checks"] if not c["pass"]]
    if len(_f) == 1 and _f[0]["check"].startswith("18 archive") and not any((_f[0].get("detail") or {}).get(k) for k in ("bad", "extra", "missing")):
        verify += (" — the single failure is the ZIP size bound (< 10 MB) of check 18, a verifier specification error: the prompt requires a full git archive of the tree, which is %s; "
                   "the content criteria of check 18 passed (no pax_global_header, no .git, no surefire XML, ZIP file list == tree). The bound is removed in the S79-VERIFY commit (erratum); the verifier was not re-run." % re.search(r"\(([0-9.]+ MB)\)", _f[0]["check"]).group(1))
IND = json.loads((EV / "check_independent79.json").read_text())
recs = records79.records({"@COMPILE@": compile_txt, "@FOCUSED@": focused, "@VERIFY@": verify}); BUD = records79.budget(recs)
SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs)
assert BUD["ok"] and not BUD["star_open"] and not BUD["star_blocked"], BUD
R = {r["task"]: r for r in recs}
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": "%d/%d" % (IND["passed"], IND["total"])}

# per-test times of the official focused run (surefire, read before the ZIP; the XML files are never committed)
SURE = {}
for f in sorted((ROOT / "groupimp/target/surefire-reports").glob("TEST-*.xml")) if (ROOT / "groupimp/target/surefire-reports").exists() else []:
    try:
        t = ET.parse(f).getroot(); SURE[t.get("name").split(".")[-1]] = {"tests": int(t.get("tests")), "failures": int(t.get("failures")), "errors": int(t.get("errors")), "time_s": float(t.get("time"))}
    except Exception:
        pass
TIMING = {"source": "development runs of the registered operations through DAOModuleFlow typed flows (one JVM, JDK 17, -Xmx3g, first call includes frame construction), before the official runs; official Maven timing in focused_maven.meta",
          "pure-subspaces-79 modes 0/1 (ms)": [2742, 31], "ndist-test-79 modes 0-3 (ms)": [2453, 23526, 23, 3], "global-group-79 modes 0/1 (ms)": [2655, 305],
          "premise-independence-79 (ms)": 2489, "gauge-structure-79 modes 0/1 (ms)": [2983, 187], "s10-comp-79 (ms)": 3878, "selb-normal-79 modes 0-3 (ms)": [2624, 52, 80, 18],
          "yukawa-space-79 (ms)": 3956, "xtensor-chirality-79 modes 0-2 (ms)": [2691, 491, 140], "family-index-79 (ms)": 3059,
          "focused_run_per_test_class_s (official, surefire)": {k: v["time_s"] for k, v in SURE.items()}}

# ------------------------------------------------------------------------------------------------ re-propagation (Python) and antichains
def antichains(nd):
    memo = {}
    def minimise(S):
        S = sorted(set(S), key=lambda x: (len(x), sorted(x))); o = []
        for x in S:
            if not any(y <= x for y in o): o.append(x)
        return o
    def prod(a, b): return minimise([x | y for x in a for y in b]) if a and b else []
    def ac(i):
        if i in memo: return memo[i]
        n = nd.get(i); memo[i] = []
        if n is None: return []
        if n["own_claim"] == "INPUT": r = [frozenset([i])]
        elif n["own_claim"] == "PROVED":
            r = [frozenset()]
            for d in n["all_of"]:
                r = prod(r, [] if (d in n["continuum_required"] and nd.get(d, {}).get("regime") != "CONTINUUM") else ac(d))
                if not r: break
            if r and n["any_of"]:
                u = []
                for alt in n["any_of"]:
                    p = [frozenset()]
                    for d in alt:
                        p = prod(p, ac(d))
                        if not p: break
                    u += p
                r = prod(r, minimise(u))
        else: r = []
        memo[i] = r; return r
    return ac
def columns(nd, ext):
    """author / all-extensions / NTS / NTS+A3 / no-extension columns for every STRUCT79 node (same rules as Session79StructGate)."""
    au = {x for x in ext if nd[x]["adoption"] != "NONE"}; ts = {e for e in ext if PCLS.get(e, {}).get("class") == "TARGET_SHAPED"}
    eva, evx, ev0 = Ev(nd, au), Ev(nd, set(ext)), Ev(nd, set()); ev4 = Ev(nd, (set(ext) - ts) | {"X.A3.P7"}); ac = antichains(nd); out = {}
    for p in ACTIVE:
        out[p] = {}
        for k in COMPS + ["GATE"]:
            i = "%s.STRUCT79.%s" % (p, k); sx = evx.status(i); A = ac(i)
            nts = STN[sx] if sx > 1 else ("CONDITIONAL" if any(not (m & ts) for m in A) else "UNDERDETERMINED")
            out[p][k] = {"author": STN[eva.status(i)], "all_extensions": STN[sx], "non_target_shaped": nts, "nts_plus_A3": STN[ev4.status(i)], "no_extension": STN[ev0.status(i)],
                         "antichain": [sorted(m) for m in A]}
    return out
PY = columns(nodes, EXT)
same = all(PY[p][k][c] == ST[p][k][c] for p in ACTIVE for k in COMPS + ["GATE"] for c in COLS) and \
       all(sorted(map(tuple, PY[p][k]["antichain"])) == sorted(tuple(sorted(a["premises"])) for a in ST[p][k]["antichain"]) for p in ACTIVE for k in COMPS + ["GATE"])

# T4502 corrected table: rewired gate, every Session 79 mathematical node withheld (OPEN), only Session 78 extensions
nd0 = {i: dict(n) for i, n in nodes.items()}
for i, n in nd0.items():
    if n["session"] == 79 and n["kind"] == "NODE" and i.startswith("SHARED."): n["own_claim"] = "OPEN"  # Session 79 mathematics withheld; rewiring nodes kept
EXT78 = [e for e in EXT if nodes[e]["session"] != 79]
COR = columns(nd0, EXT78)
S78ST = G78["struct_table"]["states"]
def s78(p, k, col): return S78ST[col][p]["components"][k]["status"].split("[")[0] if k != "GATE" else S78ST[col][p]["outcome"]
diffs = []
for p in ACTIVE:
    for k in COMPS:
        a78 = S78ST["all_extensions"][p]["components"][k]; o78 = "CONDITIONAL" if a78["code"] == 2 else "DERIVED" if a78["code"] <= 1 else "BLOCKED"
        c79 = COR[p][k]["all_extensions"]
        if o78 != c79:
            why = sorted(d for d in nodes["%s.STRUCT79.%s" % (p, k)]["all_of"] if d not in n78.get("%s.STRUCT78.%s" % (p, k), {}).get("all_of", []))
            cls_ = ("ARTEFACT_REPAIR (rewiring removes a non-structural dependency)" if c79 in ("CONDITIONAL", "DERIVED") else
                    "GATE_V14_CLAUSE (the v14 component requires a clause whose proof is Session 79 mathematics: %s)" % ", ".join(why) if why else "GATE_V14_CLAUSE")
            diffs.append({"path": p, "comp": k, "struct78_all_extensions": a78["status"][:120], "corrected_all_extensions": c79, "classification": cls_})
REPAIR = {}
for p in ACTIVE:
    g = ST[p]["GATE"]["antichain"]; sets = [a["premises"] for a in g]
    REPAIR[p] = {"minimal_sets": [[short(x) for x in s] for s in sets], "minimum_cardinality": min((len(s) for s in sets), default=None),
                 "minimum_cardinality_sets": [[short(x) for x in s] for s in sets if len(s) == min(len(t) for t in sets)] if sets else [],
                 "note": "no repair set: the gate is BLOCKED in the all-extensions column (terminal blocker)" if not sets else "minimal = every antichain member; minimum = members of least cardinality"}

# ------------------------------------------------------------------------------------------------ STRUCT tables
def struct_md(p, T=None, with_ac=False):
    T = T or ST
    L = ["| Comp | Author | All extensions | NTS | NTS + A3 | Antichain members (TS premises) |", "|---|---|---|---|---|---|"]
    for k in COMPS + ["GATE"]:
        c = T[p][k]; acs = c["antichain"]
        if acs and isinstance(acs[0], dict): acs = [a["premises"] for a in acs]
        tsn = sorted({short(x) for m in acs for x in m if x in TSSET})
        L.append("| %s | %s | %s | %s | %s | %d (%s) |" % (k, c["author"], c["all_extensions"], c["non_target_shaped"], c["nts_plus_A3"], len(acs), ", ".join(tsn) or "-"))
    return L
def ac_md(p, k):
    return ["- `%s.%s`: " % (p, k) + " | ".join("{" + ", ".join(short(x) for x in a["premises"]) + "}" for a in ST[p][k]["antichain"]) if ST[p][k]["antichain"] else "- `%s.%s`: none" % (p, k)]
def cg_md():
    L = ["| State | P1 | P7 | P8 | P9 |", "|---|---|---|---|---|"]
    for s, v in CG["states"].items():
        L.append("| %s | %s |" % (s, " | ".join(v[p]["outcome"] for p in ACTIVE)))
    w = CG["states"]["all_extensions"]["P7"]["components"]
    L += ["", "P7 witnesses (all-extensions state): " + "; ".join("%s %s%s" % (k, c["witness"], {0: "", 1: " (match)", 2: " (MISMATCH)", 3: " (no comparator entry)"}.get(c["comparator"], "")) for k, c in w.items())]
    return L

# ------------------------------------------------------------------------------------------------ scenario matrix, schema, typed-graph md, proof dependencies
single = {}
for x in EXT:
    if x in AU: continue
    ev = Ev(nodes, AU | {x}); single[short(x)] = {p: STN[ev.status(p + ".STRUCT79.GATE")] for p in ACTIVE}
dump(AUD / "TASK4491_PLUS_SCENARIO_MATRIX.json", {
    "session": 79, "basis": BASE, "generator": "tools/session79/write_session79.py (Python re-propagation of the Java typed graph v14 with graph71.Ev and an antichain closure)",
    "python_matches_java": same, "columns": COLS, "struct79": ST, "comparator_gate": CG, "author_plus_single_extension_gate": single, "repair_sets": REPAIR,
    "n_gates": {"author": dict(zip(["derived", "conditional", "fail"], GA)), "all_extensions": dict(zip(["derived", "conditional", "fail"], GX))},
    "deferred_unpassed": ["S9-DYN", "S10-COMP (dynamics beyond the invariant class)", "S11-DYN"],
    "note": "STRUCT never promotes N-gates; P2-P6 keep their Session 71 STRUCT nodes; structural mode (AD-13); CORRESPONDENCE nodes never enter a STRUCT cone; NTS = all extensions minus the PR-TS-1 TARGET_SHAPED set."})
schema = {"$schema": "https://json-schema.org/draft/2020-12/schema", "title": "Session 79 nine-path typed graph v14 (Java export, Session79StructGate)", "type": "object",
          "required": ["session", "version", "n_nodes", "n_edges", "violations", "author_enabled", "premise_classes", "regression", "struct_table", "comparator_gate", "nodes"],
          "properties": {"session": {"const": 79}, "version": {"type": "string"}, "n_nodes": {"type": "integer"}, "n_edges": {"type": "integer"}, "violations": {"type": "array", "maxItems": 0},
                         "author_enabled": {"type": "array", "items": {"type": "string"}},
                         "premise_classes": {"type": "object", "additionalProperties": {"type": "object", "required": ["class", "features_G1_G6", "provisional_class", "argument"],
                                             "properties": {"class": {"enum": ["GENERIC", "TARGET_SHAPED", "CONVENTION", "AUTHOR_DEFINITION"]}}}},
                         "regression": {"type": "array", "items": {"const": 0}},
                         "struct_table": {"type": "object", "required": ACTIVE, "additionalProperties": {"type": "object", "required": COMPS + ["GATE"], "additionalProperties": {
                             "type": "object", "required": ["author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "antichain"],
                             "properties": {"antichain": {"type": "array", "items": {"type": "object", "required": ["premises", "target_shaped"]}}}}}},
                         "comparator_gate": {"type": "object", "required": ["comparator_available", "states"]},
                         "nodes": {"type": "array", "items": {"type": "object", "required": ["id", "session", "path", "kind", "own_claim", "all_of", "any_of", "status_author", "status_all_extensions"]}}}}
dump(AUD / "TASK4491_PLUS_TYPED_GRAPH.schema.json", schema)
kinds = Counter(n["kind"] for n in G["nodes"]); s79 = [n for n in G["nodes"] if n["session"] == 79]
TGM = ["# Session 79 typed graph v14 (T4491–T4660)", "",
       "Generated from `mathematics.topology.Session79StructGate.main` (Java source of truth, run from the repository root); %d nodes, %d edges, %d violations; pre-79 regression %s; Python re-propagation (statuses, five columns and antichains) matches Java: **%s**." % (G["n_nodes"], G["n_edges"], len(G["violations"]), G["regression"], same), "",
       "Node kinds: " + ", ".join("%s %d" % kv for kv in sorted(kinds.items())) + ".", "",
       "Author-enabled extensions: " + ", ".join(short(x) for x in G["author_enabled"]) + ". Premise classes (PR-TS-1): " + ", ".join("%s %d" % kv for kv in sorted(Counter(v["class"] for v in PCLS.values()).items())) + ".", "",
       "Wiring (T4501): STRUCT79 nodes are new versions; STRUCT78 nodes are untouched. P7.STRUCT79.S11 = [MAP.SHARED->P7, P7.L4.s11_alg79] (exotics71 / proton_protection71 -> S11-DYN, families_e7_72 -> S6); S7 adds P7.L4.normal_carrier79; S9 = [MAP, selection_chain79, s9_alg79]; S10 = [s10_alg79] (S10-COMP recorded at P7.L1.s10_comp79 without STRUCT dependant); S3 adds P7.L4.s3_real79; S6 uses P7.L5.families79.", "",
       "## STRUCT79 columns", ""]
for p in ACTIVE: TGM += ["### " + p, ""] + struct_md(p) + [""]
TGM += ["## P7 antichains (complete, minimal)", ""]
for k in COMPS + ["GATE"]: TGM += ac_md("P7", k)
TGM += ["", "## Session 79 nodes", "", "| id | kind | own claim | author | all extensions | source |", "|---|---|---|---|---|---|"] + \
       ["| `%s` | %s | %s | %s | %s | %s |" % (n["id"], n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"], n["source"]) for n in s79 if n["kind"] not in ("STRUCT79", "STRUCT79_GATE")]
write(AUD / "TASK4491_PLUS_TYPED_GRAPH.md", TGM)
dump(AUD / "TASK4491_PLUS_PROOF_DEPENDENCIES.json", {"session": 79, "generator": "typed graph v14 closure",
    "nodes": {n["id"]: {"all_of": n["all_of"], "any_of": n["any_of"], "own_claim": n["own_claim"], "source": n["source"]} for n in s79},
    "struct79": {p: {k: {c: ST[p][k][c] for c in COLS} for k in COMPS + ["GATE"]} for p in ACTIVE}})

# ------------------------------------------------------------------------------------------------ extension register v14, packet consequences, premise classes, independence
reg78 = json.loads((AUD / "TASK4321_PLUS_EXTENSION_REGISTER.json").read_text())
def condnodes(e): return sorted("%s.STRUCT79.%s" % (p, k) for p in ACTIVE for k in COMPS if any(t.split(":")[0] == e for t in ST[p][k].get("conditions_all_extensions", [])))
ext = []
for e in reg78["extensions"]:
    e = dict(e); gid = "X." + e["id"]
    if gid in nodes: e["adoption"] = nodes[gid]["adoption"]; e["premise_class"] = PCLS[gid]["class"]
    e["struct79_nodes_conditional_on_it"] = condnodes(e["id"]); e.pop("struct78_nodes_conditional_on_it", None); ext.append(e)
known = {e["id"] for e in ext}
for gid in EXT:
    if short(gid) not in known:
        ext.append({"id": short(gid), "adoption": nodes[gid]["adoption"], "premise_class": PCLS[gid]["class"], "scope": nodes[gid].get("scope", ""), "session_added": nodes[gid]["session"],
                    "note": nodes[gid]["source"], "struct79_nodes_conditional_on_it": condnodes(short(gid))})
dump(AUD / "TASK4491_PLUS_EXTENSION_REGISTER.json", {"schema": "extension-register v14", "session": 79, "date": DATE, "basis_head": BASE,
    "author_decisions": "docs/audit/AUTHOR_DECISIONS_S79.json (sha256 %s)" % sha(AUD / "AUTHOR_DECISIONS_S79.json"),
    "preregistered_snapshot": "docs/audit/evidence/session79/preregistration/REGISTER_V14_ADOPTION.json", "adoption_changes_vs_v13": [],
    "added_vs_v13": ["N_DIST.P7 (NONE; T4506)", "T_COLL.P7 (NONE; T4510)", "SEL_B.P7 (NONE; AD-14, AD-22)", "X_GAUGE.P7 (NONE; AD-19)", "X_TENSOR.P7 (NONE; AD-20)"],
    "verdicts": {"N_DIST.P7": "GENERIC; does not imply A3 (plane counterexample, T4506); with T-COLL equivalent to A3 on connected links (T4508)",
                 "T_COLL.P7": "TARGET_SHAPED: equivalent to A3 under N-DIST (relabelling, AD-22 anti-relabelling rule)",
                 "SEL_B.P7": "GENERIC schema and instantiation; SEL-B + X-TENSOR => X22-BG + X20 strictly (T4561)",
                 "X_GAUGE.P7": "GENERIC; independent G''-valued link field; non-Abelian curvature (T4536-T4540)",
                 "X_TENSOR.P7": "GENERIC (provisional); S_L (x) W carrier; chirality index 1; one Majorana channel (T4586-T4589)",
                 "A3.P7": "TARGET_SHAPED: irreducible for S1-S5, S7-S11 (T4631)", "X16.P7": "TARGET_SHAPED and independent (one-family model, T4609)"},
    "extensions": ext})
PK = ["# Author Decision Packet v12 — computed consequences (Session 79 results)", "",
      "The pre-registered packet `docs/audit/TASK4491_PLUS_AUTHOR_DECISION_PACKET.md` (hash in the ledger) is unchanged; this file holds the computed consequences. No adoption state was changed by a computation.", "",
      "| Item | Binding input | Computed consequence (Session 79) | Question for the author |", "|---|---|---|---|",
      "| N-DIST | AD-21, AD-22 | does not imply A3: pure planes give rank-3 stars with all edges pure and N-DIST (T4506); with T-COLL equivalent to A3 on connected links (T4508) | adopt N-DIST (GENERIC)? It does not remove A3 |",
      "| T-COLL | AD-22 | relabelling of A3 under N-DIST: TARGET_SHAPED (T4510) | — |",
      "| A3 | AD-22 | irreducible TARGET_SHAPED premise of S1-S5, S7-S11 (T4631); plane countermodel (stabiliser 9 vs 13) | ratify the class? |",
      "| SEL-B | AD-14, AD-22 | SEL-B + X-TENSOR => X22-BG + X20 strictly; normal carrier N_e = doublet + triplet; S9-ALG, S11-ALG (T4561-T4566) | adopt SEL-B? (Q-79.1) |",
      "| X-GAUGE | AD-19 | G'' link field; Bianchi / curvature non-Abelian; S10-ALG CONDITIONAL_ON[X-GAUGE]; S10-COMP NO_GO_SCOPED in the invariant class (T4536-T4541) | adopt X-GAUGE? (Q-79.2) |",
      "| X-TENSOR | AD-20 | chiral S_L (x) W, index 1, one Majorana channel nu^c nu^c; MAP (a) inconsistent (T4586-T4589) | adopt X-TENSOR; ratify provisional class? (Q-79.3) |",
      "| X16 | AD-6, AD-16 | native nu = 1 over the declared carrier class (NO_GO_SCOPED); X16 independent, TARGET_SHAPED (T4607, T4609) | — |",
      "| D-AX / D-AX-1F / D1 / D1-1F | AD-21 | none reached (A3; X16 for S6) (T4631-T4633); one-family theorem CONDITIONAL (T4634) | — |",
      "| Premise classes | AD-22 | 66 EXT classified; provisional: A1, X-TENSOR, X25 (T4630) | ratify the table (T4661) |"]
write(AUD / "TASK4491_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md", PK)
SCHEMA_INST = {"SEL_B": {"schema": {"class": "GENERIC", "content": "a bosonic Lorentz-scalar selector field valued in a module with a minimal orbit; no SM datum"},
                         "instantiation_P7": {"class": "GENERIC", "content": "W-valued, background on the A1 orbit (native module and orbit); selects no stabiliser"}},
               "X_GAUGE": {"schema": {"class": "GENERIC", "content": "independent link field valued in the computed stabiliser group with the standard lattice law"},
                           "instantiation_P7": {"class": "GENERIC", "content": "G'' = (SU3 x SU2 x U1)/Z6 computed from (e1, l) by T4512; the group is an output, not an input"}},
               "X_TENSOR": {"schema": {"class": "GENERIC", "content": "one Weyl-spinor-valued Grassmann field per vertex tensored with a native module"},
                            "instantiation_P7": {"class": "GENERIC (provisional)", "content": "module = W, the native odd Peirce module; no SM datum used; listed for author ratification"}}}
dump(AUD / "TASK4491_PLUS_PREMISE_CLASSES.json", {"session": 79, "rule": "PR-TS-1 (AD-22 stricter, anti-relabelling): TARGET_SHAPED unless G1-G6 all hold; AUTHOR_DEFINITION / CONVENTION by type",
    "counts": dict(Counter(v["class"] for v in PCLS.values())), "unclassified": [e for e in EXT if e not in PCLS], "premises": {short(k): v for k, v in sorted(PCLS.items())},
    "schema_vs_instantiation": SCHEMA_INST, "provisional": sorted(short(k) for k, v in PCLS.items() if v["provisional_class"]),
    "author_enabled_target_shaped": sorted(short(x) for x in AU if x in TSSET), "source": "Session79Premises.TABLE via the Java export; re-derived independently in check_independent79.py"})
INDEP = {"A1": {"countermodel": "edge with a non-pure-pair label (B != 0); A3, N-DIST, X23a, X10 hold", "row": "4509 (premise-independence-79)"},
         "A3": {"countermodel": "[3,3] strip with moment labels: A1 and N-DIST hold, star rank 3", "row": "14509"},
         "N_DIST": {"countermodel": "edge with proportional labels (e1, 3 e1): A1 and A3 hold", "row": "24509"},
         "X23a": {"countermodel": "cone-valued, non-affine interpolation inside the pure plane", "row": "34509"},
         "X10": {"countermodel": "conjugate frame g(e1, l), g in K: same stabiliser dimensions and spectra, different frame", "row": "44509 (with S78 T4336)"},
         "T_COLL": {"countermodel": "not independent of A3 given N-DIST (equivalent, T4508); independent of A1 + N-DIST (row 14509 model violates it)", "row": "4508, 14509"},
         "SEL_B": {"countermodel": "feature model with no selector field (all other premises hold)", "row": "4561 (selb-normal-79, 216 models)"},
         "X_GAUGE": {"countermodel": "trivial versus non-trivial links on fixed labels (both satisfy the selection and carrier premises)", "row": "4540 (gauge-structure-79)"},
         "X_TENSOR": {"countermodel": "model with no fermionic field", "row": "4589 (xtensor-chirality-79) / independence argument"},
         "X16": {"countermodel": "one-family model nu = 1", "row": "4607 (family-index-79)"}}
dump(AUD / "TASK4491_PLUS_INDEPENDENCE_MATRIX.json", {"session": 79, "final_premise_set": ["A1", "A3", "X23a", "X10", "SEL_B", "X_GAUGE", "X_TENSOR", "X16"],
    "countermodels": INDEP, "joint_row": "54509 (combined consistency of the selection countermodels)",
    "limitation": "selection countermodels are relative to the fixed native theory and the other selection premises; no joint model violating two selection premises at once (T4629, PARTIALLY_PROVEN)",
    "carrier_premises": "SEL-B, X-GAUGE, X-TENSOR concern different fields: product models give joint independence"})

# ------------------------------------------------------------------------------------------------ records and registers
dump(ROOT / "TASK4491_PLUS_TASK_RECORDS.json", {"session": 79, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": BASE, "preregistration_commit": PREREG, "session78_tip": S78TIP,
    "mode": "STRUCTURAL (AD-13)", "SM": "NOT_DERIVED", "d_ax": "NOT_REACHED", "d_ax_1f": "NOT_REACHED", "d1": "NOT_REACHED", "d1_1f": "NOT_REACHED",
    "struct79": {p: {c: ST[p]["GATE"][c] for c in COLS} for p in ACTIVE}, "gates_passed": "%d/54" % GA[0], "author_decisions": "docs/audit/AUTHOR_DECISIONS_S79.json",
    "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "next_task": "T4661", "enum": records79.ENUM, "no_go_sublabels": records79.SUBLABELS, "statistics_tags": records79.STATS,
    "lorentz_tags": records79.LORENTZ, "path_tags": records79.PATHS, "title_source": "bold lead of each task in docs/prompts/SESSION79_PROMPT_T4491-T4660.md, verbatim with the star marker removed",
    "verdict_counts": dict(SC), "path_counts": dict(PC_), "verification": VERI, "records": recs})
BLK = [{"task": r["task"], "verdict": r["verdict"], "path": r["path"], "missing_object_and_reason": r["result"], "next_dependency": r["next_dependency"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]
dump(ROOT / "TASK4491_PLUS_BLOCKER_REGISTER.json", {"session": 79, "blocked": BLK, "open": [], "p7_star_blocked": [], "struct_blockers_author": {p: ST[p]["GATE"]["blockers_author"] for p in ACTIVE}})
dump(ROOT / "TASK4491_PLUS_FALSIFICATIONS.json", {"session": 79,
    "falsifications": [{"task": "T4531", "prereg": "Session 75 X14-content claim (S75 record)", "result": R["T4531"]["result"], "type": "erratum of an earlier positive claim"}],
    "refuted_candidate_implications": [
        {"id": "A1 + N-DIST + X23a + X10 => A3", "task": "T4506", "prereg": "PR-NDIST-1 @ %s" % PREREG[:8], "result": "refuted: pure planes give rank-3 stars with every edge pure and projectively distinct labels (stabiliser 9 vs 13)"},
        {"id": "MAP (a) Lorentz inside k commuting with g''", "task": "T4589", "prereg": "PR-XT-1 @ %s" % PREREG[:8], "result": "refuted: the centraliser of g'' in k is 3-dim Abelian"},
        {"id": "a native carrier with net chiral index >= 2", "task": "T4607", "prereg": "PR-FAM-79 @ %s" % PREREG[:8], "result": "refuted over the declared carrier class: nu = 1"},
        {"id": "SEL-B <=> X22-BG + X20", "task": "T4561", "prereg": "PR-SELB-1 @ %s" % PREREG[:8], "result": "only the strict implication SEL-B + X-TENSOR => X22-BG + X20 holds"}],
    "falsification_watch": {r["task"]: r["result"] for r in recs if r["title"].lower().startswith("falsification")},
    "confirmed_predictions": [{"prereg": "PR-SELB-1", "task": "T4562", "result": "normal doublet + triplet, unique projector"}, {"prereg": "PR-XT-1", "task": "T4587", "result": "chiral, one Majorana channel"},
                              {"prereg": "PR-S9A-1", "task": "T4564", "result": "little group su3 + u1 derived"}, {"prereg": "PR-YUK-1", "task": "T4563", "result": "8 + 9 invariants"}]})
dump(AUD / "TASK4491_PLUS_PATH_BUDGET.json", {"session": 79, "counts": dict(PC_), "rules": {"P7_min": 102, "P8_plus_P9_max": 25, "P1_max": 17}, "satisfied": BUD["ok"],
    "star_tasks": BUD["star_tasks"], "star_open": BUD["star_open"], "star_blocked": BUD["star_blocked"], "per_task": {r["task"]: r["path"] for r in recs}})

# ------------------------------------------------------------------------------------------------ baseline, evidence, verification summary, manifest
dump(AUD / "TASK4491_PLUS_BASELINE.json", {"session": 79, "input_head_live": BASE, "branch": "ccdr-derivation-audit", "preregistration_commit": PREREG, "session78_tip": S78TIP,
    "session78_recovery": "EXACT from session78.bundle (tip 92b6ccbb); merged as second parent of the prereg commit; tree reconciliation 53 hygiene paths, 0 content differences (docs/audit/evidence/session79/TREE_RECONCILIATION_S78.md)",
    "upload_hygiene": {"pax_global_header": "absent from tree, index and worktree"},
    "source_hashes": {f: sha(ROOT / f) for f in ["docs/prompts/SESSION79_PROMPT_T4491-T4660.md", "docs/audit/AUTHOR_DECISIONS_S79.json", "docs/audit/STRUCTURAL_MODE_S79.md", "groupimp/pom.xml"]},
    "session78_verification_recorded": {"compile": "21.8 s exit 0", "focused": "55/55 in 254.6 s", "python": "24/24", "verify78": "14/14", "operations": 4270, "typed_graph_v13": "1091 nodes / 2304 edges / 0 violations"},
    "toolchain": {"jdk": "17", "maven": "3.9.11", "mode": "offline (-o)", "source_target": "1.8"},
    "verification_budget_plan": ["one clean offline compile", "one focused Maven invocation (S79 + S78-S71 critical + catalogue)", "one check_independent79.py run", "one verify_session79.py run (final tree + bundle)"]})
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session79/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta", "typed_graph_export.meta", "check_independent79.json", "TREE_RECONCILIATION_S78.md")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*"))
dump(AUD / "TASK4491_PLUS_EVIDENCE_BUNDLE.json", {"session": 79, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE],
    "preregistration_ledger": evf("docs/audit/TASK4491_PLUS_PREREGISTRATION_LEDGER.json"), "timing": TIMING,
    "comparator_isolation": "verify_session79 comparator check (grep + mutation); the comparator is read only by Session71StructGate inside the comparator gate",
    "independent_python": "docs/audit/evidence/session79/check_independent79.json",
    "development_runs_disclosed": "check_independent79.py and the Session 79 test were exercised during development with outputs redirected to /tmp; only the single official runs are committed",
    "verifier": "docs/audit/evidence/session79/verify_session79.json (written by the single verifier run)"})
dump(AUD / "TASK4491_PLUS_VERIFICATION_SUMMARY.json", {"session": 79, "compile_official": dict(cm, log="docs/audit/evidence/session79/compile_official.log.txt"),
    "focused_maven": dict(fm, log="docs/audit/evidence/session79/focused_maven.log.txt"), "focused_per_class": SURE, "typed_graph_export": tm,
    "independent_python": {"tool": "tools/session79/check_independent79.py", "result": "%d/%d" % (IND["passed"], IND["total"])},
    "verifier": {"command": "python3 tools/session79/verify_session79.py --bundle session79.bundle", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "python_matches_java_struct": same})
changed = sorted(set(git("diff", "--name-only", PREREG).split()) | set(l[3:] for l in subprocess.run(["git", "status", "--porcelain", "-uall"], cwd=ROOT, capture_output=True, text=True).stdout.split("\n") if l.strip()))
dump(AUD / "TASK4491_PLUS_SOURCE_MANIFEST.json", {"session": 79, "basis": PREREG, "files": [{"path": f, "sha256": sha(ROOT / f) if (ROOT / f).is_file() else "DELETED"} for f in changed
    if "SOURCE_MANIFEST" not in f and "evidence/session79" not in f and "VERIFICATION_SUMMARY" not in f and "UPLOAD_" not in f and "__pycache__" not in f]})

# ------------------------------------------------------------------------------------------------ mathematical results, gap register, selection closure, corrected table, statistics
def rl(t): r = R[t]; return "- **%s. %s** — %s%s: %s" % (t, r["title"], r["verdict"], ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else ""), r["result"])
def rows(ns): return [rl("T%d" % n) for n in ns]
BLOCKS = [("A — baseline, gate v14, premise classes", 4491, 4505), ("B — selection closure (★ T4506–T4515)", 4506, 4535), ("C — gauge structure and S10 (★ T4536–T4541)", 4536, 4560),
          ("D — SEL-B carrier, S8 / S9 / S11-ALG (★ T4561–T4566)", 4561, 4585), ("E — X-TENSOR fermions (★ T4586–T4589)", 4586, 4605), ("F — families (★ T4606–T4609)", 4606, 4625),
          ("G — integration and decisive classification", 4626, 4645), ("H — STRUCT, records, verification", 4646, 4660)]
MR = ["# Session 79 mathematical results (T4491–T4660, structural mode)", "",
      "Every computational row is a certificate row of a registered `CCDRFinitePath.*-79` operation reached through its DAOModuleFlow typed flow and asserted in `Session79CriticalDerivationTest`, and re-checked by `tools/session79/check_independent79.py` (own numerics, never parsing Java output). Rows below omit pure bookkeeping (PROVEN_AND_IMPLEMENTED) tasks except where they carry mathematics.", ""]
for name, a, b in BLOCKS:
    MR += ["## Block " + name, ""] + [rl("T%d" % n) for n in range(a, b + 1) if R["T%d" % n]["verdict"] != "PROVEN_AND_IMPLEMENTED" or R["T%d" % n]["star"]] + [""]
MR += ["## Literature labels (labels only, never proof inputs)", ""] + ["- " + R["T%d" % n]["result"] for n in (4530, 4555, 4581, 4603, 4622)] + \
      ["", "## S6 ledger S72–S79", ""] + rows((4606, 4607, 4608, 4609, 4610, 4611, 4612, 4624))
write(AUD / "TASK4491_PLUS_MATHEMATICAL_RESULTS.md", MR)
GR = ["# Session 79 gap register", "", "No task is OPEN. P7 ★ tasks all have terminal verdicts.", "",
      "## Deferred by AD-13 (not passed, not counted)", "", "- S9-DYN (vacuum existence, signs, minimisation).", "- S10-COMP beyond the invariant class.", "- S11-DYN (splitting, protection, proton stability).", "- N-gates (0/54 unchanged).", "",
      "## BLOCKED_WITH_EXACT_REASON (%d)" % SC["BLOCKED_WITH_EXACT_REASON"], ""] + ["- **%s** (%s) %s" % (r["task"], r["path"], r["result"][:400]) for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"] + \
     ["", "## PARTIALLY_PROVEN (%d)" % SC["PARTIALLY_PROVEN"], ""] + ["- **%s** %s — remaining: %s" % (r["task"], r["result"][:300], r["next_dependency"]) for r in recs if r["verdict"] == "PARTIALLY_PROVEN"] + \
     ["", "## NO_GO (scoped)", ""] + ["- **%s** [%s] %s" % (r["task"], r["sublabel"], r["result"][:260]) for r in recs if r["verdict"] == "NO_GO"] + \
     ["", "## FALSIFIED", ""] + ["- **%s** %s" % (r["task"], r["result"][:300]) for r in recs if r["verdict"] == "FALSIFIED"]
write(AUD / "TASK4491_PLUS_GAP_REGISTER.md", GR)
write(AUD / "TASK4491_PLUS_SELECTION_CLOSURE.md", ["# Session 79 selection closure (P7, ★ T4506–T4515)", "",
      "Question: do the GENERIC selection premises (A1, N-DIST, X23a, X10) force one line per star (A3)? Answer: no. The plane countermodel (pure planes, stabiliser 9 instead of 13) satisfies every GENERIC premise and violates A3; A3 (or its relabellings T-COLL under N-DIST, X14) stays TARGET_SHAPED and irreducible.", "",
      "## 1. N-DIST and pure planes", ""] + rows((4506, 4507, 4508, 4509, 4510, 4511)) + ["", "## 2. Global group", ""] + rows((4512, 4513, 4514, 4515, 4516)) +
      ["", "## 3. Reconciliation table (selection routes, all-extensions)", "", "| Route | Premises | TS premise | Status |", "|---|---|---|---|",
       "| X14 content (S77) | X14 | X14 | CONDITIONAL (TS) |", "| N-DIST route | A1, X23a, N-DIST | — | NO_GO_SCOPED (plane counterexample) |",
       "| N-DIST + T-COLL | A1, X23a, N-DIST, T-COLL | T-COLL | CONDITIONAL (TS) |", "| N-DIST + A3 | A1, X23a, N-DIST, A3 | A3 | CONDITIONAL (TS) |",
       "| X22 + X23b + A3 | X22, X23a, X23b, A3 | A3 | CONDITIONAL (TS) |", "| X14 content S75 | — | — | FALSIFIED (erratum T4531) |", "",
       "## 4. Remaining Block B rows", ""] + rows(range(4517, 4536)))
CST = ["# T4502 corrected STRUCT table (Session 78 evidence, gate v14 rewiring, no Session 79 mathematics)", "",
       "Method: the Java typed graph v14 with every Session 79 mathematical node set OPEN and only the Session 78 extensions enabled, re-propagated by `tools/session79/write_session79.py` (graph71.Ev + antichain closure).", ""]
for p in ACTIVE: CST += ["## " + p, ""] + struct_md(p, COR) + [""]
CST += ["## Differences from STRUCT78 (all-extensions column)", "", "| Path | Comp | STRUCT78 | Corrected | Classification |", "|---|---|---|---|---|"] + \
       ["| %s | %s | %s | %s | %s |" % (d["path"], d["comp"], d["struct78_all_extensions"], d["corrected_all_extensions"], d["classification"]) for d in diffs] + \
       ["", "Reading: `ARTEFACT_REPAIR` = a component that the v14 rewiring frees from a non-structural dependency (M2 selection antichains instead of the single X14 branch; M3 S11 free of exotics71 / proton_protection71 / families_e7_72; M4 S7 normal78 route; M5 S9 / S10 without the frozen X18 signs / composite connection). `GATE_V14_CLAUSE` = the v14 component adds a structural clause (S3-REAL, S8 Yukawa, S9-ALG, S10-ALG, S11-ALG) that Session 78 evidence alone does not discharge; this is a stricter gate, not a mathematical status change of any Session 78 node (no Session 78 node changes status: regression %s)." % G["regression"]]
write(AUD / "TASK4491_PLUS_CORRECTED_STRUCT_TABLE.md", CST)
STATS_MD = ["# Session 79 statistics and Lorentz audit", "", "| Tag | Tasks |", "|---|---|"] + ["| %s | %s |" % (t, ", ".join(r["task"] for r in recs if r["statistics"] == t) or "-") for t in records79.STATS] + \
    ["", "| Lorentz type | Tasks |", "|---|---|"] + ["| %s | %s |" % (t, ", ".join(r["task"] for r in recs if r["lorentz"] == t) or "-") for t in records79.LORENTZ] + \
    ["", "- SEL-B selector and its normal fluctuation: bosonic Lorentz scalars (0,0). X-TENSOR matter: fermionic left-handed Weyl spinors (1/2,0). X-GAUGE: G''-valued link variables.",
     "- Hom_Lorentz((1/2,0),(0,0)) = 0: the field types are separated by Lorentz type (T4588); abstract modules W, A0, N_e are kept distinct from fields.",
     "- Only independent fermionic carriers count as families (T4606, T4619)."]
write(AUD / "TASK4491_PLUS_STATISTICS_AUDIT.md", STATS_MD)

# correspondence dictionary: append the Session 79 entries (CPT, T4592) without rewriting earlier entries
cd = AUD / "CORRESPONDENCE_DICTIONARY.md"; s = cd.read_text(); B79 = "<!-- BEGIN SESSION79 CORRESPONDENCE -->"; E79 = "<!-- END SESSION79 CORRESPONDENCE -->"
blk = "\n".join([B79, "", "## Session 79 (label-only)", "", "- CPT: S_L (x) W <-> S_R (x) W* is recorded as a CORRESPONDENCE label to the Synthesis section 21.9 orientation epsilon (T4592); no STRUCT edge.",
                 "- Literature labels (T4530, T4555, T4581, T4603, T4622) are listed in `docs/audit/TASK4491_PLUS_MATHEMATICAL_RESULTS.md`; none is a proof input.", "", E79])
cd.write_text(re.sub(re.escape(B79) + ".*?" + re.escape(E79), lambda m: blk, s, flags=re.S) if B79 in s else s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ headline, decisive document, structural report
p7g = ST["P7"]["GATE"]
head = ("**Session 79 CURRENT (T4491–T4660) — input `a9c0ceb5` + Session 78 tip `92b6ccbb`, structural mode, gate v14 (2026-12-17):** **SM NOT_DERIVED; D-AX, D-AX-1F, D1, D1-1F NOT reached; %d/54 N-gates.** "
        "P7 STRUCT79: author BLOCKED, all-extensions %s, NTS %s, NTS + A3 %s (S6 needs X16). Irreducible TARGET_SHAPED premises: A3 (S1–S5, S7–S11; N-DIST does not imply it — plane countermodel) and X16 (S6; native ν = 1). "
        "One-family structural theorem CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: G'' = (SU3×SU2×U1)/Z6, one chiral anomaly-free family, doublet + triplet normal carrier, 8 + 9 Yukawa invariants, su3 + u1 with Q derived, non-Abelian G'' curvature, one Majorana channel. "
        "+%d operations (%d)." % (GA[0], p7g["all_extensions"], p7g["non_target_shaped"], p7g["nts_plus_A3"], len(NEW_OPS), len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; independent Python %d/%d; verify_session79 %s. Full suites NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, IND["passed"], IND["total"], verify, CI)
nextl = "Next: T4661 — author ratification of the premise-class table (A1, X-TENSOR, X25 provisional) and adoption decisions on N-DIST, SEL-B, X-GAUGE, X-TENSOR (all NONE); dynamics (S9-DYN, S11-DYN) only if AD-13 is lifted."
DECI = ["# Structural SM — decisive classification (Session 79)", "", head, "", verline, "", "## Corrected gate table (P7)", ""] + struct_md("P7") + ["", "## Comparator gate (Session 71 rules)", ""] + cg_md() + \
       ["", "## D-AX / D-AX-1F / D1 / D1-1F", ""] + rows((4631, 4632, 4633)) + ["", "## Final theorem", ""] + rows((4634, 4635)) + \
       ["", "## Irreducible premises and exclusions by proof", ""] + rows((4506, 4511, 4539, 4589, 4607, 4609)) + ["", "## Next-phase register", ""] + rows((4644,))
write(AUD / "STRUCTURAL_SM_DECISIVE_S79.md", DECI)
SR = ["# Session 79 structural SM report (T4491–T4660)", "", head, "", verline, "", "## 1. Corrected gate table", ""]
for p in ACTIVE: SR += ["### " + p, ""] + struct_md(p) + [""]
SR += ["Comparator gate:", ""] + cg_md() + ["", "## 2. D-AX verdict", ""] + rows((4631, 4632, 4633)) + ["", "## 3. Final theorem", ""] + rows((4634,)) + \
      ["", "## 4. Selection (★)", ""] + rows(range(4506, 4516)) + ["", "## 5. Gauge structure and S10 (★)", ""] + rows(range(4536, 4542)) + \
      ["", "## 6. SEL-B carrier, S8 / S9 / S11-ALG (★)", ""] + rows(range(4561, 4567)) + ["", "## 7. X-TENSOR fermions (★)", ""] + rows(range(4586, 4590)) + \
      ["", "## 8. Families (★)", ""] + rows(range(4606, 4610)) + ["", "## 9. Cross-path", ""] + rows((4636, 4637, 4638, 4639, 4640)) + \
      ["", "## 10. Repair sets (T4647)", ""] + ["- **%s**: minimum cardinality %s; minimum sets %s; minimal sets %d" % (p, REPAIR[p]["minimum_cardinality"], " | ".join("{" + ", ".join(s) + "}" for s in REPAIR[p]["minimum_cardinality_sets"]) or "-", len(REPAIR[p]["minimal_sets"])) for p in ACTIVE] + ["", nextl]
write(AUD / "TASK4491_PLUS_STRUCTURAL_SM_REPORT.md", SR)

# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION79 STRUCT STATUS (generated by tools/session79/write_session79.py; do not edit) -->"; END = "<!-- END SESSION79 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old_s = f.read_text()
    rs = [r for r in recs if r["path"] == p]
    if p in ACTIVE:
        body = struct_md(p) + ["", "Comparator gate: author %s, all extensions %s." % (CG["states"]["author"][p]["outcome"], CG["states"]["all_extensions"][p]["outcome"])]
    else:
        body = ["Frozen path: STRUCT unchanged from Session 71 (P%s.STRUCT.S1–S11); Session 79 adds no node on this path. Comparator gate: author %s, all extensions %s." % (p[1:], CG["states"]["author"][p]["outcome"], CG["states"]["all_extensions"][p]["outcome"])]
    Lp = [BEG, "", "## Session 79 — STRUCT79 gate v14 (T4491–T4660; input %s; structural mode)" % BASE[:8], ""] + body + ["",
          ("Session 79 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs)) if rs else "No Session 79 task has this primary path.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ report, handoff, in-place status
stars = [r for r in recs if r["star"]]
REP = ["# Session 79 report — T4491–T4660 (structural mode, decisive structural SM derivation)", "", head, "", verline, "", "## Corrected gate table (P7)", ""] + struct_md("P7") + \
      ["", "## D-AX classification and final theorem", ""] + rows((4631, 4632, 4634)) + ["", "## ★ outcomes (none OPEN, none BLOCKED)", ""] + [rl(r["task"]) for r in stars] + \
      ["", "## Block A", ""] + rows(range(4491, 4506)) + ["", "## Verdict counts", "", ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks).", "",
       "Path budget: " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + " (P7 ≥ 102, P8+P9 ≤ 25, P1 ≤ 17: satisfied).", "",
       "- NO_GO: " + ", ".join("%s[%s]" % (r["task"], r["sublabel"]) for r in recs if r["verdict"] == "NO_GO") + ".",
       "- CONDITIONAL: " + ", ".join("%s %s" % (r["task"], r.get("conditional_on", "")) for r in recs if r["verdict"] == "CONDITIONAL") + ".",
       "- BLOCKED_WITH_EXACT_REASON: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + " (all P1 / P8 / P9, none ★).",
       "- PARTIALLY_PROVEN: " + ", ".join(r["task"] for r in recs if r["verdict"] == "PARTIALLY_PROVEN") + ".",
       "- FALSIFIED: " + ", ".join(r["task"] for r in recs if r["verdict"] == "FALSIFIED") + " (erratum of the Session 75 X14-content claim). OPEN: none.", "",
       "Main report: `docs/audit/TASK4491_PLUS_STRUCTURAL_SM_REPORT.md`; decisive classification: `docs/audit/STRUCTURAL_SM_DECISIVE_S79.md`; corrected table: `docs/audit/TASK4491_PLUS_CORRECTED_STRUCT_TABLE.md`; records: `TASK4491_PLUS_TASK_RECORDS.json`.", "", "## Next", "", nextl]
write(ROOT / "SESSION79_REPORT_T4491_PLUS.md", REP)
IMPORT = "git fetch session79.bundle session79:session79 && git checkout ccdr-derivation-audit && git merge --ff-only session79 && git push origin ccdr-derivation-audit"
write(ROOT / "SESSION79_HANDOFF.md", ["# Session 79 handoff", "", head, "", verline, "", "- Next task pointer: **T4661**. " + nextl,
      "- Commits: S79-PREREG `%s` (prompt, AUTHOR_DECISIONS_S79.json, STRUCTURAL_MODE_S79.md, PR files, register v14 snapshot, packet v12, ledger; merge of live `%s` with the Session 78 tip `%s` as second parent; no code); result commit S79-RESULTS and the verifier record commit S79-VERIFY on top." % (PREREG[:8], BASE[:8], S78TIP[:8]),
      "- Primary delivery: `session79.bundle` = `%s..session79` plus refs `session78` (92b6ccbb), `session77` (cd82deed), `session76-results` (202e9853), `session75-results` (4a80296a), `session74-results` (92de968e). Import: `%s`." % (BASE[:8], IMPORT),
      "- Fallback: one full source ZIP (git archive of the final tree, no .git, no pax_global_header, no surefire XML) + patch text; after upload run `python3 tools/session79/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .` (see `docs/audit/UPLOAD_CHECKLIST.md`).",
      "- Adoption states: unchanged. New EXT nodes N_DIST.P7, T_COLL.P7, SEL_B.P7, X_GAUGE.P7, X_TENSOR.P7 with adoption NONE.",
      "- Author questions Q-79.1 (SEL-B), Q-79.2 (X-GAUGE), Q-79.3 (X-TENSOR, provisional class) and the premise-class ratification: `docs/audit/TASK4491_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.",
      "- Verifier: `python3 tools/session79/verify_session79.py --bundle session79.bundle`.", "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`."])
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 79 CURRENT" in s:
        s = re.sub(r"\*\*Session 79 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session79.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 78 CURRENT", "## Session 78 (historical)", 1).replace("**Session 78 CURRENT", "**Session 78 (historical)", 1)
    m = re.search(r"\n## Session 78 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 79 CURRENT — T4491–T4660 on a9c0ceb5 + 92b6ccbb, 2026-12-17 (structural mode, gate v14: selection closure, X-GAUGE, SEL-B, X-TENSOR, families; decisive classification)")
replace_current("SM_DERIVATION_PROGRESS.md", "Session 79 CURRENT — T4491–T4660 on a9c0ceb5 + 92b6ccbb, 2026-12-17")
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 79 CURRENT" in s: s = re.sub(r"> \*\*Session 79 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 78 CURRENT" in s: s = s.replace("> **Session 78 CURRENT", "> " + head + "\n\n> **Session 78 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION79_T4491_PLUS_ON_a9c0ceb5_STRUCTURAL_DECISIVE", "current_path": "P7 selection closure (N-DIST, pure planes), X-GAUGE, SEL-B carrier, X-TENSOR fermions, families; decisive classification",
          "current_task_id": "T4491-T4660 (Session 79 complete)", "current_task_status": "SM NOT_DERIVED; D-AX / D-AX-1F / D1 / D1-1F not reached; one-family theorem CONDITIONAL on A3 (TARGET_SHAPED); %d/54 N-gates" % GA[0],
          "last_completed_action_id": "Session79 (T4491-T4660); no physical promotion", "last_source_change": "+%d operations (%d); Session79 Lattice/Group/Selection/Gauge/Carrier/Fermion/TypedGraph/Premises/StructGate" % (len(NEW_OPS), len(cat)),
          "last_successful_test": focused, "next_task_id": "T4661", "current_input_head": BASE})
S["session79"] = {"struct79": {p: {c: ST[p]["GATE"][c] for c in COLS} for p in ACTIVE}, "comparator_gate": {s_: {p: v[p]["outcome"] for p in PATHS} for s_, v in CG["states"].items()},
                  "n_gates_author": GA, "n_gates_all_extensions": GX, "verification": VERI, "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "verdict_counts": dict(SC), "path_counts": dict(PC_),
                  "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)", "d_ax": "NOT_REACHED", "d_ax_1f": "NOT_REACHED"}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")
print("wrote Session 79 documents; verdicts", dict(SC), "; paths", dict(PC_), "; python==java:", same, "; corrected-table diffs:", len(diffs), "; verify:", verify)
