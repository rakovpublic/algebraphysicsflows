#!/usr/bin/env python3
"""Session 81 document writer (T4842, T4885, T4951-T4964, T4974-T4977, T4994-T5000). Reads only machine outputs: the Java typed graph v16
(docs/audit/TASK4831_PLUS_TYPED_GRAPH.json, Session81StructGate), the certificate rows of the registered CCDRFinitePath.*-81 operations
(docs/audit/evidence/session81/OPS_ROWS_S81.json, Session81Export), the independent Python record (check_independent81.json), the official run metas and
records81.py. Writes the premise-class table v81, stratification JSON + schema, graph schema + Markdown export, hard-core text audit, errata, blocker
register, falsifications, task records, decisive / annihilator / family / consequences / report / handoff documents, PATH_STATUS blocks, CURRENT headlines
and SM_DERIVATION_STATUS.json. Idempotent: rerun after the official runs to fill the placeholders."""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent)); import records81  # noqa: E402

ROOT = Path(__file__).resolve().parents[2]
AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session81"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "012be2a9"); BASEP = git("rev-parse", "f34352b9"); PREREG = git("rev-parse", "d7696a03"); S80TIP = git("rev-parse", "49e9db4e"); S79TIP = git("rev-parse", "bb9e8c57")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]; COMPS = ["S%d" % s for s in range(1, 12)]; SPLIT = ["S6_count", "S6_completeW", "S6_align"]
COLS = ["author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "dstrat", "nts_plus_cliffold"]
COLH = ["Author", "All ext.", "NTS", "No ext.", "NTS + A3", "D-STRAT node (scoped, same for every row)", "NTS + X-CLIFFOLD + DESCENT"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session81/ops81.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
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
def jl(p): q = ROOT / p; return json.loads(q.read_text(encoding="utf-8")) if q.exists() else None
def I(x):
    try: return int(x)
    except ValueError: return x

# ------------------------------------------------------------------------------------------------ inputs
G = jl("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"); nodes = {n["id"]: n for n in G["nodes"]}
G80 = jl("docs/audit/TASK4661_PLUS_TYPED_GRAPH.json"); n80 = {n["id"]: n for n in G80["nodes"]}
EXT = sorted(i for i, n in nodes.items() if n["kind"] == "EXT")
PCLS = G["premise_classes"]; TSSET = {e for e in EXT if PCLS[e]["class"] == "TARGET_SHAPED"}
ST = G["struct_table"]
O = jl("docs/audit/evidence/session81/OPS_ROWS_S81.json")["ops"]
def rows(op, m, task): return [[I(x) for x in r[1:]] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
cm, fm = meta("compile_official.meta"), meta("focused_maven.meta")
compile_txt = ("clean offline, exit %s, %s s" % (cm["exit"], cm.get("elapsed_s", "-"))) if cm.get("exit") else "NOT_RUN (filled after the official compile)"
_fr = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)", fm.get("result", ""))
focused = ("PASS %d/%s (failures %s, errors %s, skipped %s), exit 0, %s s" % (int(_fr.group(1)) - int(_fr.group(2)) - int(_fr.group(3)), _fr.group(1), _fr.group(2), _fr.group(3), _fr.group(4), fm.get("elapsed_s"))) \
    if fm.get("exit") == "0" and _fr else ("exit %s (%s)" % (fm["exit"], fm.get("result", "-")) if fm.get("exit") else "NOT_RUN (filled after the official focused run)")
INDJ = jl("docs/audit/evidence/session81/check_independent81.json")
ind = ("PASS %d/%d (%s s)" % (INDJ["passed"], INDJ["total"], INDJ["elapsed_s"]) if INDJ["passed"] == INDJ["total"] else "FAIL %d/%d" % (INDJ["passed"], INDJ["total"])) if INDJ else "NOT_RUN"
VER = jl("docs/audit/evidence/session81/verify_session81.json")
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:70] for c in VER["checks"] if not c["pass"]))) if VER \
    else "run once on the result commit (docs/audit/evidence/session81/verify_session81.json, reported in the handoff)"
recs = records81.records({"@COMPILE@": compile_txt, "@FOCUSED@": focused, "@IND@": ind, "@VERIFY@": verify})
SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs); R = {r["task"]: r for r in recs}
MC = Counter(r["mechanism_verdict"].split("[")[0] for r in recs if r.get("mechanism_verdict"))
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
gate_same_v15 = all(nodes[g]["status_author"] == n80[g]["status_author"] and nodes[g]["status_all_extensions"] == n80[g]["status_all_extensions"] for g in gates if g in n80)
s81 = [n for n in G["nodes"] if n["session"] == 81]
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": ind}

# ------------------------------------------------------------------------------------------------ premise classes v81 (S79 / S80 tables untouched)
S80PC = jl("docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json")
def ptype(c): return c if c in ("CONVENTION", "AUTHOR_DEFINITION") else "PREMISE"
PORT = {"X.CLIFFOLD.P7": "defined only for (G, V) with an invariant non-degenerate quadratic form: (SO(10), C^10) yes; (Spin(10), 16) through the vector-valued B; (U(5), C^5), (h, N), (SU(3), C^3), (SU(5), C^5) no (native-map-81 rows 24866)",
        "X.FOLDNORMAL.P7": "requires a map fold data -> A0; no registered operation (native-map-81 row 4854 / catalogue scan)",
        "X.DESCENT.P7": "requires a transport on the N-field; none registered", "X.INT_T2FLUX.P7": "portable (any group with a scalar u(1)); integer free",
        "X.INT_CP1.P7": "portable (any line); one irreducible module", "X.INT_GR35.P7": "portable to Gr(k, n); 3 never attained for (3, 5)", "X.INT_OG510.P7": "portable to OG(n, 2n); 3 never attained for n = 5",
        "X.INT_FLUX_SELECT.P7": "selects the integer by fiat (G3 fails)", "X.SCALAR_U1_FLUX.P7": "portable; integer free", "X.EXT_SEDS3.P7": "tied to the sedenion / Cl(10) construction; not portable",
        "X.EXT_TRIALITY.P7": "tied to Spin(8)", "X.D0_EQ_M.P7": "portable; restates complete copies (d0 = m)"}
premises = {}
for e in EXT:
    c = PCLS[e]
    premises[e] = {"type": ptype(c["class"]), "class": c["class"], "features_G1_G6": c["features_G1_G6"], "provisional_class": c["provisional_class"], "session81_entry": c.get("session81_entry", False),
                   "primacy": c.get("primacy", "-"), "argument": c["argument"], "adoption": nodes[e]["adoption"], "portability": PORT.get(e, "unchanged from Session 80"),
                   "session80_class": (S80PC["premises"].get(e) or {}).get("class"),
                   "antichain_membership": sorted("%s.%s" % (p, k) for p in ACTIVE for k in COMPS + ["GATE"] + SPLIT if k in ST[p] and any(e in a["premises"] for a in ST[p][k]["antichain"]))}
pc_counts = Counter(v["class"] for v in premises.values())
changed80 = [e for e, v in premises.items() if v["session80_class"] and v["session80_class"] != v["class"]]
new81 = sorted(e for e, v in premises.items() if v["session81_entry"])
dump(AUD / "TASK4831_PLUS_PREMISE_CLASSES.json", {
    "session": 81, "version": "PR-TS-1 table v3 (Session 81); TASK4491_PLUS (S79) and TASK4661_PLUS (S80) tables preserved byte-for-byte",
    "rule": "PR-TS-1 (docs/audit/evidence/session79/preregistration/PR-TS-1.md): CONVENTION / AUTHOR_DEFINITION keep their type; otherwise GENERIC iff G1..G6 all evidenced, else TARGET_SHAPED; R1-R5 (relabelling, portability, primacy, independent audit, ratification never reclassifies TARGET_SHAPED)",
    "generator": "tools/session81/write_session81.py from Session81Premises (premise_classes of the v16 graph export)",
    "counts": dict(pc_counts), "n_premises": len(premises), "provisional": sorted(e for e, v in premises.items() if v["provisional_class"]),
    "session81_entries": new81, "changed_from_session80": changed80,
    "author_enabled": G["author_enabled"], "author_enabled_target_shaped": sorted(e for e in G["author_enabled"] if e in TSSET),
    "premises": premises,
    "ad28": {"SP_3": "NOT YET (provisional GENERIC kept)", "SP_9": "NOT YET (provisional GENERIC kept)", "X_TENSOR_SECT": "NOT YET (provisional GENERIC kept)",
             "evidence": "T4952; adoption read only from the adoption field (verifier mutation M3)"},
    "ratification": "no reclassification in Session 81; author ratification packet in TASK4831_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md"})

# ------------------------------------------------------------------------------------------------ stratification JSON v81 (extends S80; S80 file untouched)
S80STR = jl("docs/audit/STRUCTURAL_STRATIFICATION_S80.json")
r4876 = rows("dstrat-remainder-81", 0, 4876)[0]; r14876 = rows("dstrat-remainder-81", 1, 14876); r24876 = rows("dstrat-remainder-81", 1, 24876)
r4877 = rows("dstrat-remainder-81", 2, 4877); r34883 = rows("dstrat-remainder-81", 3, 34883)
r4878 = rows("ca-sigma-81", 1, 4878)[0]; r14878 = rows("ca-sigma-81", 1, 14878); r4850 = rows("ca-sigma-81", 0, 4850)[0]; r14850 = rows("ca-sigma-81", 0, 14850)
r14849 = rows("ca-a3-81", 2, 14849); r4849 = rows("ca-a3-81", 2, 4849)[0]; r24849 = rows("ca-a3-81", 3, 24849)
STATUS_K = {1: "CLOSED (computed)", 2: "CLOSED by cited finite-orbit theorem (Kronecker pencils) + computed generic stratum", 3: "BLOCKED_WITH_EXACT_REASON (special loci not classified)"}
STRAT = {
    "session": 81, "version": "D-STRAT v2 (PR-DSTRAT-2, AD-33): Session 80 scoped classification + remainder reduction", "generator": "tools/session81/write_session81.py from OPS_ROWS_S81.json (dstrat-remainder-81, ca-sigma-81, ca-a3-81)",
    "session80_reference": {"file": "docs/audit/STRUCTURAL_STRATIFICATION_S80.json", "sha256": sha(AUD / "STRUCTURAL_STRATIFICATION_S80.json"), "n_torus_stable_types": S80STR["torus_stable"]["n_types"]},
    "remainder_reduction": {"statement": "non-pure, non-torus-stable star orbits <-> Stab_C([p])-orbits on Gr(k, K_p/p), K_p = ker B(p, .)",
                            "dim_stab_C_p": r4876[0], "image_dim": r4876[1], "kernel_dim": r4876[2], "kernel_unipotent_abelian": bool(r4876[3]), "K_p_mod_p_dim": 10, "K_p_mod_p_note": "dim ker B(p, .) = 11 (Session 80 row 4677)",
                            "row_4876": r4876},
    "per_k": [{"k": r[0], "dim_Gr": r[1], "generic_orbit_dim": r[2], "generic_moduli": r[3], "status": STATUS_K[r[4]]} for r in r34883],
    "k1_k9_orbits": [{"k": r[0], "witness": "decomposable" if r[1] == 1 else "generic", "B_uu_zero": bool(r[2]), "pair_orbit_dim": r[3], "orbit_dim_in_Gr": r[4], "dim_Gr": r[5]} for r in r14876],
    "duality_rows": r24876,
    "rank6_invariant": {"k": 5, "hilbert_function": r4877[0][1:5] if r4877 else None, "reading": "degree-5 genus-one curve cut by 5 Pfaffian quadrics (Buchsbaum-Eisenbud); j-invariant the candidate modulus (cited, not proved to separate orbits)"},
    "stabiliser_jumps": {"k=1,9": "decomposable vs generic (stabiliser dims differ by 3)", "2<=k<=8": "generic stabiliser dim 25 - generic orbit dim; special loci not enumerated"},
    "annihilator_profiles": {"torus_stable": [{"index": r[0], "rank": r[1], "common_N_dim": r[2]} for r in r14849], "summary_row_4849": r4849,
                             "generic_labels": [{"k": r[0], "rank": r[1], "common_N_dim": r[2]} for r in r24849]},
    "sigma_sm": {"result": "SM-b (multiple)", "count": r4850[0], "compact_stabiliser_dims": r4850[4:7], "complex_stabiliser_encoding": [{"rank": r[1], "complex_dim": r[6], "encodes": {1: "N", 2: "M", 3: "N + M split"}.get(r[10], "none")} for r in r14850],
                 "M3_single_splitting": "FALSIFIED (T4850)", "over_remainder": {"dim_h": r4878[0], "End_h_K_mod_p": r4878[3], "h_invariant_spans": r4878[4], "with_stab_h": r4878[5], "all_torus_stable": bool(r4878[6]), "no_remainder_type": bool(r4878[7])}},
    "status": {"P7.DSTRAT81": nodes["P7.DSTRAT81"]["status_all_extensions"], "P7.DSTRAT81_FULL": nodes["P7.DSTRAT81_FULL"]["status_all_extensions"],
               "SHARED.dstrat_special81": nodes["SHARED.dstrat_special81"]["status_all_extensions"]},
    "labels": {"remainder_reduction": "computer-assisted on a finite declared class", "k in {0,1,9,10}": "computer-assisted (closed)", "generic strata": "computer-assisted",
               "special loci 2<=k<=8": "exactly blocked", "sigma_sm_multiple": "counterexample/falsified (uniqueness)"},
}
dump(AUD / "STRUCTURAL_STRATIFICATION_S81.json", STRAT)
dump(AUD / "STRUCTURAL_STRATIFICATION_S81.schema.json", {"$schema": "https://json-schema.org/draft/2020-12/schema", "title": "Session 81 D-STRAT closure (scoped) with remainder reduction", "type": "object",
    "required": ["session", "version", "session80_reference", "remainder_reduction", "per_k", "rank6_invariant", "stabiliser_jumps", "annihilator_profiles", "sigma_sm", "status", "labels"],
    "properties": {"session": {"const": 81},
                   "per_k": {"type": "array", "minItems": 11, "maxItems": 11, "items": {"type": "object", "required": ["k", "dim_Gr", "generic_orbit_dim", "generic_moduli", "status"]}},
                   "sigma_sm": {"type": "object", "required": ["result", "count", "M3_single_splitting"], "properties": {"result": {"enum": ["SM-a (unique)", "SM-b (multiple)", "SM-c (empty)", "SM-d (scoped-underdetermined)"]}}},
                   "status": {"type": "object", "additionalProperties": {"enum": ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]}}}})
GSCH = jl("docs/audit/TASK4661_PLUS_TYPED_GRAPH.schema.json") or {"type": "object", "properties": {}}
GSCH["title"] = "Session 81 nine-path typed graph v16 (Java export, Session81StructGate)"; GSCH.setdefault("properties", {})["session"] = {"const": 81}
GSCH["properties"]["regression"] = {"type": "array", "minItems": 8, "maxItems": 8, "items": {"type": "integer"}}
GSCH["properties"]["struct_table"] = {"type": "object", "additionalProperties": {"type": "object", "required": COMPS + ["GATE"] + SPLIT}}
dump(AUD / "TASK4831_PLUS_TYPED_GRAPH.schema.json", GSCH)

# ------------------------------------------------------------------------------------------------ tables
def struct_md(p):
    L = ["| Comp | " + " | ".join(COLH) + " | Antichains (TS premises) |", "|---" * (len(COLH) + 2) + "|"]
    for k in COMPS + ["GATE"] + SPLIT:
        if k not in ST[p]: continue
        c = ST[p][k]; acs = [a["premises"] for a in c["antichain"]]
        tsn = sorted({short(x) for m in acs for x in m if x in TSSET})
        L.append("| %s | %s | %d (%s) |" % (k, " | ".join(c.get(col, "-") for col in COLS), len(acs), ", ".join(tsn) or "-"))
    return L
def rl(t):
    r = R[t]; lab = r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else "") + (" · " + r["mechanism_verdict"] if r.get("mechanism_verdict") else "")
    return "- **%s. %s** — %s: %s" % (t, r["title"], lab, r["result"])
def rws(ns): return [rl("T%d" % n) for n in ns]
def rng(a, b): return rws(range(a, b + 1))

# ------------------------------------------------------------------------------------------------ hard-core text audit (v7.10 quotes)
blob = git("rev-parse", "HEAD:CCDR_v7_10_EN.docx") or "6ed065041d3ac1cce157be1cbbd0314666bc6ae3"
write(EV / "HARDCORE_TEXT_AUDIT_S81.md", ["# Hard-core text audit — CCDR v7.10 (T4838, T4860, T4913, T4953, T4956-T4958)", "",
    "Source: `CCDR_v7_10_EN.docx`, git blob `%s`, last changed in commit `1c44b70d` (2026-12-07). Text extracted with markitdown; quotations verbatim." % blob, "",
    "## §1.1 The Single Rule", "", "> The framework rests on one idea: dimensional reduction is a local, scale-dependent phase transition that fires whenever the information content of a region saturates the holographic bound for its current dimensionality.", "",
    "The rule is stated per region V (order parameter χ_k(V, t)); no vertex, graph or A0 object appears.", "",
    "## §1.2 Locality and Asynchrony", "", "> each cascade stage is a locally triggered event. The Big Bang is just the earliest, most-globally-synchronised reduction in our patch, not the only one.", "",
    "Locality and asynchrony are stated per patch; nothing forces constancy of an annihilator field across a star (T4858).", "",
    "## §3.7.1 The reduction co-vector", "",
    "> The k → k−1 reduction removes one spatial direction; label the unit vector along it the reduction co-vector n_k ∈ {e_1, …, e_{k−1}}, together with a cascade orientation ε_k = ±1 fixing the arrow along n_k (defined in §3.7.3). The pair (n_k, ε_k) is the fold address of the step.", "",
    "> The induced metric on ∂V is h_{ab} = g_{ab} − (g·n_k)_a (g·n_k)_b / |n_k|² — the bulk metric with the n_k direction projected out.", "",
    "n_k is a unit (non-isotropic) spacetime frame vector; the reduction is a projection. A Pin reflection along n_k is a possible representation but is not stated (T4956, T4958).", "",
    "## §3.7.3 Chirality from the oriented terminal fold", "",
    "> In odd spacetime dimension d = 5 the Clifford algebra admits a single irreducible Dirac representation and no independent chirality operator",  "",
    "This is the only occurrence of 'Clifford' in v7.10: it concerns the spacetime Clifford algebra of the 4+1D bulk, not the internal A0 = C^10 of P7, and contains no reflection lift of the fold address.", "",
    "## Findings", "",
    "- No statement of a Clifford / Pin reflection acting on A0, of a fold-normal-to-A0 map, of descent of an annihilator field, or of 'one reduction event per vertex' exists in v7.10.",
    "- X-CLIFFOLD, X-FOLDNORMAL and DESCENT are therefore first formulated in Session 81 (G6 fails, AD-29: candidate only).",
    "- The fold address supplies a direction and a sign per reduction step but no compact fibre or bundle (T4913)."])

# ------------------------------------------------------------------------------------------------ errata, records, registers
ERR = [("T4679", "T4879"), ("T4682", "T4877"), ("T4697", "T4880"), ("T4704", "T4861"), ("T4720", "T4881"), ("T4742", "T4854"), ("T4750", "T4940"), ("T4786", "T4861"), ("T4788", "T4862"), ("T4803", "T4883")]
R80 = {r["task"]: r for r in jl("TASK4661_PLUS_TASK_RECORDS.json")["records"]}
dump(AUD / "TASK4831_PLUS_ERRATA_S80.json", {"session": 81, "rule": "historical Session 80 records unchanged; each supersession is a new Session 81 record that points to the immutable historical record",
    "historical_file": {"path": "TASK4661_PLUS_TASK_RECORDS.json", "sha256": sha(ROOT / "TASK4661_PLUS_TASK_RECORDS.json")},
    "supersessions": [{"session80_task": a, "session80_verdict": R80[a]["verdict"], "session80_title": R80[a]["title"], "superseded_by": b, "session81_verdict": R[b]["verdict"]} for a, b in ERR],
    "family_routes_reclassified": "T4928: Session 72-80 family routes checked against the finite-index limitation (T4896); none fixes m natively"})
dump(ROOT / "TASK4831_PLUS_TASK_RECORDS.json", {"session": 81, "tasks": "T4831-T5000", "prereg": PREREG, "verdict_counts": dict(SC), "path_counts": dict(PC_), "mechanism_counts": dict(MC), "records": recs})
BLK = [{"task": r["task"], "path": r["path"], "missing_object_and_reason": r["result"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"]
NGS = [{"task": r["task"], "sublabel": r["sublabel"], "scope": r["result"]} for r in recs if r["verdict"] == "NO_GO"]
dump(AUD / "BLOCKER_REGISTER_S81.json", {"session": 81, "blocked": BLK, "no_go_scopes": NGS,
    "struct81_blockers": {p: {k: {"author": ST[p][k].get("blockers_author", []), "all_extensions": ST[p][k].get("blockers_all_extensions", [])} for k in COMPS + ["GATE"] + SPLIT if k in ST[p]} for p in ACTIVE}})
dump(ROOT / "TASK4831_PLUS_FALSIFICATIONS.json", {"session": 81, "falsified": [{"task": r["task"], "claim_and_counterexample": r["result"], "evidence": r["evidence"]} for r in recs if r["verdict"] == "FALSIFIED"]})

# typed graph Markdown export
s81ids = sorted(n["id"] for n in s81)
TGM = ["# Typed graph v16 (Session 81) — Markdown export", "", "Generated from `docs/audit/TASK4831_PLUS_TYPED_GRAPH.json` (Java source of truth: `mathematics.topology.Session81StructGate`).", "",
       "Nodes %d, edges %d, violations %d, EXT %d, Session 81 nodes %d; regression vector vs v15 %s." % (G["n_nodes"], G["n_edges"], len(G["violations"]), len(EXT), len(s81), G["regression"]), "",
       "## Session 81 nodes", "", "| Id | Kind | Own claim | Author | All ext. | Adoption | Scope |", "|---|---|---|---|---|---|---|"]
for i in s81ids:
    n = nodes[i]; TGM.append("| %s | %s | %s | %s | %s | %s | %s |" % (i, n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"], n.get("adoption", "-"), n["scope"].replace("|", "/")[:160]))
for p in ACTIVE: TGM += ["", "## STRUCT81 — " + p, ""] + struct_md(p)
write(AUD / "TASK4831_PLUS_TYPED_GRAPH.md", TGM)

# ------------------------------------------------------------------------------------------------ headline
p7g = ST["P7"]["GATE"]
head = ("**Session 81 CURRENT (T4831–T5000) — input `%s` + Session 80 tip `%s`, structural mode, gate v16 (%s):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; %d/54 N-gates.** "
        "Selection: pair theorem (dims 5 / 3 / 1) and CA-A3 proved; CA-Σ M3 falsified; Clifford-fold realisations exist but are not unique; no native fold→A0 map (NO_GO_SCOPED); descent blocked; X-CLIFFOLD + DESCENT ≡ A3 (R1), A3 stays TARGET_SHAPED. "
        "D-STRAT: remainder reduced to Stab([p])-orbits on Gr(k, Λ²C⁵); k ∈ {0, 1, 9, 10} and generic strata closed, special loci 2 ≤ k ≤ 8 BLOCKED; Σ_SM still 6 types. "
        "Families: finite graded index fixed by input; T² / scalar flux / lattice attain every integer (MECHANISM_INSERTED); CP¹, Gr(3,5), OG(5,10) MECHANISM_FAILS; Gresnigt Cl(10)-S₃ reproduced only with Q₁ → −Q₁, sectors W ⊕ W*, MECHANISM_INSERTED; triality / E8 / Jordan NO_GO_SCOPED. "
        "P7 STRUCT81 GATE: author %s, all extensions %s, NTS %s, NTS + A3 %s. +%d operations (%d)."
        % (BASE[:8], S80TIP[:8], DATE, GA[0], p7g["author"], p7g["all_extensions"], p7g["non_target_shaped"], p7g["nts_plus_A3"], len(NEW_OPS), len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; independent Python %s; verify_session81 %s. Full suite NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, ind, verify, CI)
nextl = "Next: T5001 — a registered native map from fold data to A0 (or its exact absence on a larger catalogue), enumeration of the special D-STRAT loci 2 ≤ k ≤ 8, and a native compact X_F with transport; no physical gate without a dynamics phase."

# ------------------------------------------------------------------------------------------------ decisive, annihilator, family, consequences
DECI = ["# Structural SM — decisive classification (Session 81)", "", head, "", verline, "", "## P7 STRUCT81 gate table (v16)", ""] + struct_md("P7") + \
       ["", "## Terminal objectives", ""] + rws((4970, 4971, 4972, 4973, 4977, 4978)) + ["", "## Selection terminal", ""] + rws((4855, 4875)) + \
       ["", "## Family terminal", ""] + rws((4910, 4936, 4950)) + ["", "## D-STRAT", ""] + rws((4883,)) + ["", nextl]
write(AUD / "STRUCTURAL_SM_DECISIVE_S81.md", DECI)
write(AUD / "ANNIHILATOR_SELECTION_S81.md", ["# Annihilator selection, Clifford-fold bridge and descent (Session 81, Block B)", "", head, "",
    "Preregistration: PR-CA-1, PR-CLF-1, PR-DESC-1, PR-NATSRC-2 (S81-PREREG `%s`). Operations: annihilator-81, ca-a3-81, ca-sigma-81, clifford-fold-81, native-map-81." % PREREG[:8], "",
    "## Pairwise annihilator theorem and degeneracies", ""] + rws((4846, 4847, 4870)) + ["", "## CA-A3 and profiles", ""] + rws((4848, 4849, 4851, 4859)) + ["", "## CA-Σ / M3", ""] + rws((4850,)) + [
    "", "| Σ_SM rank | complex stabiliser dim | encodes |", "|---|---|---|"] + ["| %d | %d | %s |" % (x["rank"], x["complex_dim"], x["encodes"]) for x in STRAT["sigma_sm"]["complex_stabiliser_encoding"]] + [
    "", "## Clifford folds", ""] + rws((4852, 4853, 4856, 4861, 4867)) + ["", "## Native-map inventory (PR-NATSRC-2)", "", "| Group | dim_R | dim End_G(A0) | fixed vectors | L_p inv. | N inv. | M inv. |", "|---|---|---|---|---|---|---|"] + \
    ["| %s | %d | %d | %d | %d | %d | %d |" % ({1: "so(10)", 2: "Stab([p])", 3: "h(e1,l)"}[r[0]], r[1], r[2], r[3], r[4], r[5], r[6]) for r in rows("native-map-81", 0, 14854)] + [""] + rws((4854, 4866)) + [
    "", "## Descent, transport and hard core", ""] + rws((4857, 4858, 4860, 4862, 4863, 4864, 4865)) + ["", "## Terminal outcome", ""] + rws((4855, 4875)))
FROWS = [("Finite graded index (T4896)", "input graded dimension", "fixed", "-", "-", "-", "PROVEN (limitation)"),
         ("T² + scalar flux M (T4900, T4901)", "chosen flux M", "every integer", "M", "M", "automatic (gauge-trivial)", "MECHANISM_INSERTED"),
         ("Lattice Wilson / overlap, L = 4, 6 (T4902-T4905)", "topological charge Q", "-3..3 (all tested)", "|Q|", "-", "-", "MECHANISM_INSERTED (pilot only)"),
         ("CP¹ = P(l), O(k) (T4911, T4938)", "degree k", "k + 1 ≥ 1", "one irreducible module", "-", "no", "MECHANISM_FAILS"),
         ("Gr(3, L_p) (T4912)", "degree k", "0, 0, 0, 1, 10, 50, 175", "never 3", "-", "-", "MECHANISM_FAILS"),
         ("OG(5, 10) (T4912)", "degree k", "1, 16, 126, 672", "never 3", "-", "-", "MECHANISM_FAILS"),
         ("Native X_F / fold fibre (T4897, T4913)", "-", "-", "-", "-", "-", "BLOCKED (no X_F)"),
         ("Round S^n untwisted (T4914)", "-", "0", "0", "-", "-", "NO_GO_SCOPED"),
         ("Cl(10)-S₃, Gresnigt 2026 (T4931-T4936)", "order of imported ψ₃", "3", "1 per sector (W ⊕ W*)", "label", "psi permutes sectors; [Q₁, ψQ₁] ≠ 0", "MECHANISM_INSERTED"),
         ("Spin(8) triality (T4937)", "-", "-", "-", "-", "-", "NO_GO_SCOPED (MECHANISM_FAILS)"),
         ("E8 > E6 × SU(3) (T4939)", "branching", "3 (vector-like)", "-", "-", "-", "NO_GO_SCOPED (MECHANISM_FAILS)"),
         ("J3(O) Peirce slots (T4940)", "-", "8v, 8s, 8c inequivalent", "-", "-", "-", "NO_GO_SCOPED (MECHANISM_FAILS)"),
         ("MULT_F_3 / X16 (Sessions 78-80)", "premise", "any", "m", "free", "F_ALIGN", "TARGET_SHAPED input")]
write(AUD / "FAMILY_GENERATION_S81.md", ["# Family generation (Session 81, FAM-GEN, Blocks D and E)", "", head, "",
    "Preregistration: PR-FAMGEN-1, PR-IDX-1, PR-NUM-1 (S81-PREREG `%s`); every candidate registered before index code and reported with its full attainable set." % PREREG[:8], "",
    "## Mechanism table", "", "| Candidate | Integer source | Attained set | charged m | d₀ | Alignment | Verdict |", "|---|---|---|---|---|---|---|"] + ["| %s |" % " | ".join(r) for r in FROWS] + [
    "", "## Index limitation and frameworks", ""] + rws((4896, 4897, 4898, 4899)) + ["", "## Flux, T² and lattice pilots", ""] + rws((4900, 4901, 4902, 4903, 4904, 4905, 4906, 4907, 4908, 4909)) + [
    "", "## Geometric candidates", ""] + rws((4911, 4912, 4913, 4914, 4915, 4916, 4917, 4918)) + ["", "## Terminal FAM-GEN index verdict", ""] + rws((4910,)) + [
    "", "## Sedenion-induced Cl(10)-S₃ (external)", ""] + rws((4931, 4932, 4933, 4934, 4935, 4936, 4941, 4945)) + [
    "", "Table 2 of Gresnigt (PLB 880 (2026) 140782) was compared after the sector decomposition was frozen (sedenion-s3-81 mode 3, check_independent81 C8): with the printed Q₁ the charges match %s states; with Q₁ → −Q₁ all 32 match. The comparison table lives only in Python and in this report (no SM data in Java)." % "4 of 32", "",
    "## Other screens", ""] + rws((4937, 4938, 4939, 4940)) + ["", "## S6 split", ""] + rws((4967, 4969)) + ["", "## Summary", ""] + rws((4930, 4950)) + ["", "## Literature (labels, not evidence of a CCDR map)", ""] + rws((4927, 4949)))
write(AUD / "TASK4831_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md", ["# Author decision packet — computed consequences (Session 81)", "",
    "AD-28..AD-33 were implemented as given (no adoption change). The rows below are optional future decisions with the consequences the v16 graph computes; none is required for Session 81 results. Ratification never moves a TARGET_SHAPED premise to GENERIC (R5).", "",
    "| Decision | Current state | If YES | If NO |", "|---|---|---|---|",
    "| Adopt X-CLIFFOLD + DESCENT | TARGET_SHAPED, adoption NONE | selection-chain components S1-S5, S7 CONDITIONAL on them (relabelling of A3, R1); S6, S8-S11, GATE unchanged | no change |",
    "| Adopt A3 | TARGET_SHAPED, adoption NONE | P7 author column S1-S5, S7-S11 CONDITIONAL; GATE still needs a family integer | P7 author column BLOCKED |",
    "| Adopt a family integer source (MULT_F_3, INT flux + INT_FLUX_SELECT, or EXT_SEDS3) | TARGET_SHAPED, adoption NONE | S6.count CONDITIONAL; S6.completeW additionally needs X_TENSOR or D0_EQ_M; S6.align needs F_ALIGN | S6 BLOCKED / UNDERDETERMINED |",
    "| Ratify SP-3, SP-9, X_TENSOR_SECT (AD-28 NOT YET) | GENERIC, provisional | provisional flags removed; no STRUCT change | reclassification by a new erratum |",
    "| Accept D-STRAT scoped with special loci 2 ≤ k ≤ 8 BLOCKED | P7.DSTRAT81 DERIVED (scoped), DSTRAT81_FULL BLOCKED | D-STRAT closed as a scoped classification | enumeration of special loci remains a next-phase task |", "",
    "Consequences per D-objective:", ""] + rws((4926, 4948, 4963)))

# ------------------------------------------------------------------------------------------------ report (prompt section 9 order, 12 sections)
rec_ver = "Verdict totals (bookkeeping only, not derivation progress): " + ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks); paths " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + \
          "; mechanism verdicts " + ", ".join("%s %d" % kv for kv in sorted(MC.items())) + "."
PCT = ["| Premise | Class | G1–G6 | Provisional | Adoption | Portability |", "|---|---|---|---|---|---|"] + \
      ["| %s | %s | %s | %s | %s | %s |" % (short(e), premises[e]["class"], premises[e]["features_G1_G6"], "yes" if premises[e]["provisional_class"] else "no", premises[e]["adoption"], premises[e]["portability"][:90]) for e in new81 + ["X.SP_3.P7", "X.SP_9.P7", "X.X_TENSOR_SECT.P7"] if e in premises]
REP = ["# Session 81 report — T4831–T5000 (structural mode: annihilator selection, D-STRAT closure, family generation)", "", head, "", verline, "",
       "## 1. Input, provenance, tree diff and hygiene", ""] + rng(4831, 4836) + [
       "", "## 2. AD-28…AD-33 dispositions", "", "No adoption state changed.", ""] + rws((4837, 4838, 4839, 4840, 4892, 4925)) + [
       "", "## 3. Preregistration, ancestry and comparator isolation", ""] + rws((4841, 4842, 4843, 4844, 4872, 4888, 4924, 4947)) + [
       "", "## 4. Selection", ""] + rng(4846, 4867) + rws((4868, 4875)) + [
       "", "## 5. D-STRAT closure", ""] + rng(4876, 4883) + rws((4886, 4889, 4891, 4895)) + [
       "", "## 6. Families", "", "### 6.1 Index limitation, X_F, frameworks", ""] + rws((4896, 4897, 4898, 4899)) + [
       "", "### 6.2 Mechanism table", "", "| Candidate | Integer source | Attained set | charged m | d₀ | Alignment | Verdict |", "|---|---|---|---|---|---|---|"] + ["| %s |" % " | ".join(r) for r in FROWS] + [
       "", "### 6.3 Pilots and index-three search", ""] + rng(4900, 4909) + rws((4910, 4918, 4922)) + [
       "", "### 6.4 Geometric candidates", ""] + rng(4911, 4917) + [
       "", "### 6.5 Cl(10)-S₃ reproduction and P7 compatibility", ""] + rng(4931, 4936) + rws((4945,)) + [
       "", "### 6.6 Triality, CP¹/O(2), E8 / Jordan / Cl(8) screens", ""] + rws((4937, 4938, 4939, 4940, 4941)) + [
       "", "### 6.7 S6.count / completeW / align", ""] + rws((4967,)) + [
       "", "## 7. Class table v81 and ratification packet", "", "Class counts: " + ", ".join("%s %d" % kv for kv in sorted(pc_counts.items())) + "; %d premises; %d Session 81 entries; changed from Session 80: %s." % (len(premises), len(new81), changed80 or "none"), ""] + PCT + [""] + \
       rws((4951, 4952, 4953, 4954, 4955, 4956, 4957, 4958, 4959, 4963, 4964)) + [
       "", "## 8. STRUCT81 and terminal objectives", ""] + struct_md("P7") + [""] + rws((4966, 4968, 4969, 4970, 4971, 4972, 4973, 4974, 4975, 4976, 4977, 4978)) + [
       "", "## 9. P1 / P8 / P9", ""]
for p in ("P1", "P8", "P9"): REP += ["### " + p, ""] + struct_md(p) + [""]
REP += rws((4979, 4980, 4981)) + [
       "", "## 10. Totals", "", rec_ver, "",
       "Operations: +%d (%d registered). Typed graph v16: %d nodes, %d edges, %d violations, %d Session 81 nodes; regression vector vs v15 %s; N-gates author %s / all extensions %s, unchanged vs v15: %s." % (
           len(NEW_OPS), len(cat), G["n_nodes"], G["n_edges"], len(G["violations"]), len(s81), G["regression"], GA, GX, gate_same_v15), "",
       "## 11. Verification", ""] + rws((4982, 4983, 4984, 4986, 4987, 4988, 4989, 4990, 4991, 4992)) + [
       "", "## 12. Limitations, exact blockers, decisions, next", "",
       "- OPEN / BLOCKED: special D-STRAT loci 2 ≤ k ≤ 8 (SHARED.dstrat_special81); descent / transport of the N-field (SHARED.descent81); native compact X_F (SHARED.int_space81); CCDR-complex Dirac operator.",
       "- Bounded results: native-map NO_GO on the registered catalogue + equivariant maps; refinement on three star models; index-three search on the registered candidates; lattice pilot on L = 4, 6.",
       "- Exact blockers: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + " (`docs/audit/BLOCKER_REGISTER_S81.json`).",
       "- Author decisions (optional, not AD-28..33 again): `docs/audit/TASK4831_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.", "- " + nextl]
write(ROOT / "SESSION81_REPORT_T4831_PLUS.md", REP)
IMPORT = "git fetch session81.bundle session81:session81 && git checkout ccdr-derivation-audit && git merge --ff-only session81 && git push origin ccdr-derivation-audit"
write(ROOT / "SESSION81_HANDOFF.md", ["**Push session81.bundle history, not a squashed tree.**", "", "# Session 81 handoff", "", head, "", verline, "", "- Next task pointer: **T5001**. " + nextl,
    "- Commits: S81-PREREG `%s` (two-parent merge of public `%s` and the verified Session 80 tip `%s`; prompt, AUTHOR_DECISIONS_S81.json, PR-CA-1, PR-CLF-1, PR-DESC-1, PR-NATSRC-2, PR-FAMGEN-1, PR-IDX-1, PR-NUM-1, PR-GATE-16, PR-DSTRAT-2, ledger, tree reconciliation, hygiene; no code); S81-RESULTS and S81-VERIFY on top (see `git log`)." % (PREREG[:8], BASE[:8], S80TIP[:8]),
    "- Primary delivery: `session81.bundle` with refs `session81`, `session80` (%s), `session79` (%s). Import: `%s`. The public HEAD %s is a squashed upload whose tree equals 49e9db4e up to hygiene; the merge keeps both histories." % (S80TIP[:8], S79TIP[:8], IMPORT, BASE[:8]),
    "- Fallbacks: small source ZIP and tar.xz (git archive of the final tree, evidence bulk excluded from the ZIP), patch.txt from `%s`; after upload run `python3 tools/session81/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .` (`docs/audit/UPLOAD_CHECKLIST.md`)." % BASE[:8],
    "- Adoption states unchanged; new EXT nodes (adoption NONE): " + ", ".join(short(e) for e in new81) + ".",
    "- Full suite: NOT_RUN_RESOURCE_LIMIT (`mvn -o -f groupimp/pom.xml test` not run). " + CI,
    "- Verifier: `python3 tools/session81/verify_session81.py --bundle session81.bundle`.",
    "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`; keep executable modes (68 restored in S81-PREREG)."])
# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION81 STRUCT STATUS (generated by tools/session81/write_session81.py; do not edit) -->"; END = "<!-- END SESSION81 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"
    if not f.exists(): continue
    old_s = f.read_text(); rs = [r for r in recs if r["path"] == p]
    body = struct_md(p) if p in ACTIVE else ["Frozen path: STRUCT unchanged from Session 71; Session 81 adds no node on this path."]
    Lp = [BEG, "", "## Session 81 — STRUCT81 gate v16 (T4831–T5000; input %s; structural mode)" % BASE[:8], ""] + body + ["",
          ("Session 81 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs)) if rs else "No Session 81 task has this primary path.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ CURRENT headlines and status JSON
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 81 CURRENT" in s:
        s = re.sub(r"\*\*Session 81 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session81.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 80 CURRENT", "## Session 80 (historical)", 1).replace("**Session 80 CURRENT", "**Session 80 (historical)", 1)
    m = re.search(r"\n## Session 80 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 81 CURRENT — T4831–T5000 on 012be2a9 + 49e9db4e, %s (structural mode, gate v16: annihilator selection, D-STRAT closure, FAM-GEN)" % DATE)
replace_current("SM_DERIVATION_PROGRESS.md", "Session 81 CURRENT — T4831–T5000 on 012be2a9 + 49e9db4e, %s" % DATE)
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 81 CURRENT" in s: s = re.sub(r"> \*\*Session 81 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 80 CURRENT" in s: s = s.replace("> **Session 80 CURRENT", "> " + head + "\n\n> **Session 80 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION81_T4831_PLUS_ON_012be2a9_ANNIHILATOR_DSTRAT_FAMGEN", "current_path": "P7 annihilator selection, Clifford-fold bridge, D-STRAT closure, family generation (index, Cl(10)-S3)",
          "current_task_id": "T4831-T5000 (Session 81 complete)", "current_task_status": "SM NOT_DERIVED; D-AX / D1 not reached; D-AX-1F / D1-1F CONDITIONAL on A3 (TARGET_SHAPED); family integer an input; %d/54 N-gates" % GA[0],
          "last_completed_action_id": "Session81 (T4831-T5000); no physical promotion", "last_source_change": "+%d operations (%d); Session81 Annihilator/Fold/Strata/Index/Sedenion/Screens/Export/Premises/TypedGraph/StructGate" % (len(NEW_OPS), len(cat)),
          "last_successful_test": focused, "next_task_id": "T5001", "current_input_head": BASE})
S["session81"] = {"struct81": {p: {c: ST[p]["GATE"].get(c) for c in COLS} for p in ACTIVE}, "s6_split_P7": {k: {c: ST["P7"][k].get(c) for c in COLS} for k in SPLIT},
                  "n_gates_author": GA, "n_gates_all_extensions": GX, "n_gates_same_as_v15": gate_same_v15, "verification": VERI, "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT",
                  "verdict_counts": dict(SC), "path_counts": dict(PC_), "mechanism_counts": dict(MC), "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)",
                  "d_ax": "NOT_REACHED", "d_ax_1f": "CONDITIONAL_ON_A3", "d_strat": "SCOPED DERIVED; special loci 2<=k<=8 BLOCKED", "sigma_sm": "SM-b (multiple, 6)",
                  "selection": "UNDERDETERMINED natively; X-CLIFFOLD + DESCENT = R1 relabelling of A3", "families": "integer always inserted (flux / MULT_F_3 / EXT_SEDS3)"}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")

# ------------------------------------------------------------------------------------------------ evidence bundle, source hashes, verification summary
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session81/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta",
                                                       "check_independent81.json", "OPS_ROWS_S81.json", "TREE_RECONCILIATION_S80.md", "HARDCORE_TEXT_AUDIT_S81.md")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*"))
SRC = sorted(str(p.relative_to(ROOT)) for p in list((ROOT / "groupimp/src/main/java").rglob("Session81*.java")) + [ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession81Operations.java",
             ROOT / "groupimp/src/test/java/mathematics/jordan/Session81CriticalDerivationTest.java"] + list((ROOT / "tools/session81").glob("*")) if p.is_file())
dump(AUD / "TASK4831_PLUS_EVIDENCE_BUNDLE.json", {"session": 81, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE],
    "preregistration_ledger": evf("docs/audit/TASK4831_PLUS_PREREGISTRATION_LEDGER.json"), "source_hashes": [evf(p) for p in SRC],
    "comparator_isolation": "verify_session81: Session 81 Java sources contain no SM charge table or literal family number; Table 2 of Gresnigt 2026 appears only in check_independent81.py and the reports",
    "development_runs_disclosed": "the Session 81 test, Java mains and check_independent81.py were exercised during development with outputs in /tmp; only the official runs are committed"})
dump(AUD / "TASK4831_PLUS_VERIFICATION_SUMMARY.json", {"session": 81, "compile_official": dict(cm, log="docs/audit/evidence/session81/compile_official.log.txt"),
    "focused_maven": dict(fm, log="docs/audit/evidence/session81/focused_maven.log.txt"), "independent_python": {"tool": "tools/session81/check_independent81.py", "result": ind},
    "verifier": {"command": "python3 tools/session81/verify_session81.py --bundle session81.bundle", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "n_gates": {"author": GA, "all_extensions": GX, "same_as_v15": gate_same_v15}})
print("wrote Session 81 documents; verdicts", dict(SC), "; mech", dict(MC), "; classes", dict(pc_counts), "; N-gates", GA, GX, gate_same_v15, "; verify:", verify)
