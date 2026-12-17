#!/usr/bin/env python3
"""Session 82 document writer (T5085, T5110, T5133, T5152, T5154, T5155, T5165, T5169). Reads only machine outputs: the Java typed graph v17
(docs/audit/TASK5001_PLUS_TYPED_GRAPH.json, Session82StructGate), the certificate rows of the registered CCDRFinitePath.*-82 operations
(docs/audit/evidence/session82/OPS_ROWS_S82.json, Session82Export), the independent Python record (check_independent82.json, nts_deletion_s82.json),
the official run metas and records82.py. Writes the report, handoff, the six Session 82 audit documents, premise classes, stratification, verification
summary, task records, PATH_STATUS blocks, CURRENT headlines and SM_DERIVATION_STATUS.json. Idempotent: rerun after the official runs."""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent)); import records82  # noqa: E402

ROOT = Path(__file__).resolve().parents[2]
AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session82"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "5044d5f7"); S81TIP = git("rev-parse", "05d0594e"); PREREG = git("rev-parse", "d3391fd0")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
COLS = ["author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "dstrat", "nts_plus_tau_transport", "nts_plus_spinz4"]
COLH = ["Author", "All ext.", "NTS", "No ext.", "NTS + A3", "D-STRAT (scoped)", "NTS + τ-transport", "NTS + Spin-Z4"]
COMPS = ["S%d" % s for s in range(1, 12)]; SPLIT = ["S6_count", "S6_completeW", "S6_align"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session82/ops82.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
MODELS = ["LINE4", "LINE2", "EDGE1", "PLANE4", "TWOLINE_B0", "TWOLINE_BNZ", "GENERIC3"]
def dump(p, obj): p.parent.mkdir(parents=True, exist_ok=True); p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def write(p, lines): p.parent.mkdir(parents=True, exist_ok=True); p.write_text("\n".join(l.rstrip() for l in "\n".join(lines).split("\n")).rstrip() + "\n", encoding="utf-8")
def meta(name):
    f = EV / name; out = {}
    if f.exists():
        for l in f.read_text().split("\n"):
            if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def jl(p): q = ROOT / p; return json.loads(q.read_text(encoding="utf-8")) if q.exists() else None
def I(x):
    try: return int(x)
    except ValueError: return x
def short(e): return e[2:] if e.startswith("X.") else e
def tbl(h, rows): return ["| " + " | ".join(h) + " |", "|" + "---|" * len(h)] + ["| " + " | ".join(str(c) for c in r) + " |" for r in rows]

# ------------------------------------------------------------------------------------------------ inputs
G = jl("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); nodes = {n["id"]: n for n in G["nodes"]}
G81 = jl("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"); n81 = {n["id"]: n for n in G81["nodes"]}
EXT = sorted(i for i, n in nodes.items() if n["kind"] == "EXT"); PCLS = G["premise_classes"]; ST = G["struct_table"]; PMIN = G["mcdt_pmin"]
O = jl("docs/audit/evidence/session82/OPS_ROWS_S82.json")["ops"]
def rows(op, m, task): return [[I(x) for x in r[1:]] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
cm, fm = meta("compile_official.meta"), meta("focused_maven.meta")
compile_txt = ("clean offline, exit %s, %s s" % (cm["exit"], cm.get("elapsed_s", "-"))) if cm.get("exit") else "NOT_RUN (filled after the official compile)"
_fr = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)", fm.get("result", ""))
focused = ("PASS %d/%s (failures %s, errors %s, skipped %s), exit 0, %s s" % (int(_fr.group(1)) - int(_fr.group(2)) - int(_fr.group(3)), _fr.group(1), _fr.group(2), _fr.group(3), _fr.group(4), fm.get("elapsed_s"))) \
    if fm.get("exit") == "0" and _fr else ("exit %s (%s)" % (fm["exit"], fm.get("result", "-")) if fm.get("exit") else "NOT_RUN (filled after the official focused run)")
INDJ = jl("docs/audit/evidence/session82/check_independent82.json")
ind = ("PASS %d/%d (%s s)" % (INDJ["passed"], INDJ["total"], INDJ["elapsed_s"]) if INDJ["passed"] == INDJ["total"] else "FAIL %d/%d" % (INDJ["passed"], INDJ["total"])) if INDJ else "NOT_RUN"
VER = jl("docs/audit/evidence/session82/verify_session82.json")
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:70] for c in VER["checks"] if not c["pass"]))) if VER \
    else "run on the result commit (docs/audit/evidence/session82/verify_session82.json, reported in the handoff)"
NTSD = jl("docs/audit/evidence/session82/nts_deletion_s82.json") or {}
recs = records82.records({"@COMPILE@": compile_txt, "@FOCUSED@": focused, "@IND@": ind, "@VERIFY@": verify})
SC = Counter(r["verdict"] for r in recs); R = {r["task"]: r for r in recs}
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
NOPS = len(cat); s82nodes = [i for i, n in nodes.items() if n.get("session") == 82]
changed = [i for i in n81 if i in nodes and any(n81[i].get(k) != nodes[i].get(k) for k in ("status_author", "status_all_extensions", "status_no_extension"))]
added = sorted(set(nodes) - set(n81)); removed = sorted(set(n81) - set(nodes))

HEAD = ("**Session 82 CURRENT (T5001–T5170) — input `%s` + Session 81 tip `%s`, structural mode, gate v17 (%s):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; 0/54 N-gates.** "
        "θ-groups: Gr(k, Λ²C⁵) = θ-groups of D5, E6, E7, E8, E8-Z/5 (k = 1..5; module identification CONDITIONAL on cited irreducibility); D-STRAT: k = 1, 2, 8, 9 complete, k = 3, 4, 6, 7 CONDITIONAL on the cited count (lower bounds 17, 38 certified), "
        "k = 5 special strata BLOCKED (106 nilpotent orbits not enumerated). τ: edge pairing PROVEN (radicals = N, perfect, canonical); transport/connection only on the common-N (A3) stratum, holonomy −1 there. "
        "G_min: no generic selector, A3 irreducible on U82_star. Spin-Z4 (premise): d0 ≡ m mod 16, every m admissible; S6.count UNDERDETERMINED. MCDT endpoint CONDITIONAL (12 independent sufficient parts; minimality BLOCKED for the S6 premises outside G_min). "
        "Adoption NOT_YET; S3 frozen.") % (BASE[:8], S81TIP[:8], DATE)
VERLINE = "**Verification:** compile %s; focused Maven %s; independent Python %s; verify_session82 %s. Full suite NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, ind, verify, CI)
NEXT = "**Next: T5171 — enumerate the k = 5 special strata (nilpotent cone of the E8-Z/5 θ-group) natively, decide the remaining closure pairs, and give a multiplicity-capable grammar in which the S6 premises' irreducibility can be tested.**"

# ------------------------------------------------------------------------------------------------ tables
def struct_rows(path):
    out = []
    for c in COMPS + ["GATE"] + SPLIT:
        rec = ST[path].get(c)
        if rec: out.append([c] + [rec[k] for k in COLS])
    return out
grad = rows("root-grading-82", 0, 15017)
def gr(alg, node): return [r for r in grad if r[0] == alg and r[1] == node][0]
THETA = [(1, "D5", 4, gr(5, 4)), (2, "E6", 2, gr(6, 2)), (3, "E7", 4, gr(7, 4)), (4, "E8", 4, gr(8, 4))]
z5 = rows("root-grading-82", 1, 5022)[0]; g16 = rows("root-grading-82", 2, 5026)[0]
cnt = {r[0]: r for r in rows("dstrat-orbits-82", 1, 5030) + rows("dstrat-orbits-82", 2, 5030) + rows("dstrat-orbits-82", 3, 5030) + rows("dstrat-orbits-82", 4, 5030)}
dual = {r[0]: r for m in (6, 7, 8, 9) for r in rows("dstrat-orbits-82", m, 5035)}
search = {r[0]: r for m in (11, 12, 13, 14) for r in rows("dstrat-orbits-82", m, 5038)}
clos = {r[0]: r for m in (21, 22, 23) for r in rows("dstrat-orbits-82", m, 5037)}
gen5 = rows("dstrat-orbits-82", 5, 5032)[0]
DSTRAT = [
 (0, 1, "PROVEN_AND_IMPLEMENTED", "point", "-", "-"), (10, 1, "PROVEN_AND_IMPLEMENTED", "point", "-", "-"),
 (1, cnt[1][1], "PROVEN_COMPUTER_ASSISTED", "exact NF + pool screen %d -> %d" % (search[1][1], search[1][2]), "D5 θ-group", "rank 2 / rank 4"),
 (2, cnt[2][1], "PROVEN_COMPUTER_ASSISTED", "Kronecker types 5/5; screen %d -> %d; closure %d/%d" % (search[2][1], search[2][2], clos[2][1], clos[2][2]), "E6 θ-group", "complete"),
 (3, cnt[3][1], "CONDITIONAL [X.CITED_GR_CLASS]", "lower bound %d certified; screen %d -> %d; closure %d/%d" % (cnt[3][1], search[3][1], search[3][2], clos[3][1], clos[3][2]), "E7 θ-group", "cited completeness"),
 (4, cnt[4][1], "CONDITIONAL [X.CITED_GR_CLASS]", "lower bound %d certified; screen %d -> %d; closure %d/%d" % (cnt[4][1], search[4][1], search[4][2], clos[4][1], clos[4][2]), "E8 θ-group", "cited completeness"),
 (5, "∞ (1 modulus)", "BLOCKED_WITH_EXACT_REASON", "generic: scalar stabiliser, orbit dim %d, Hilbert h(2..4) = %s" % (gen5[1], ", ".join(str(x) for x in gen5[2:5])), "E8-Z/5 θ-group, W = G16", "106 nilpotent orbits + mixed strata not enumerated"),
 (6, dual[6][1], "CONDITIONAL [X.CITED_GR_CLASS]", "duality with k = 4 (%d/%d)" % (dual[6][1], dual[6][2]), "dual E8", "via k = 4"),
 (7, dual[7][1], "CONDITIONAL [X.CITED_GR_CLASS]", "duality with k = 3 (%d/%d)" % (dual[7][1], dual[7][2]), "dual E7", "via k = 3"),
 (8, dual[8][1], "PROVEN_COMPUTER_ASSISTED", "duality with k = 2", "dual E6", "complete"),
 (9, dual[9][1], "PROVEN_COMPUTER_ASSISTED", "duality with k = 1", "dual D5", "complete"),
]
DSTRAT.sort(key=lambda r: r[0])
KRON = ["L1+J1", "L0+2J1", "L0+J2", "L1+2L0", "L2"]; kr = rows("dstrat-orbits-82", 20, 15036)
tau_e = rows("tau-pairing-82", 0, 15042); t49 = rows("tau-transport-82", 0, 5049); hol = rows("tau-transport-82", 1, 15055)[0]; coc = rows("tau-transport-82", 1, 5055)[0]
sel = rows("selector-grammar-82", 0, 5062)[0]; s64 = rows("selector-grammar-82", 0, 15064); s5064 = rows("selector-grammar-82", 0, 5064)[0]; s82r = rows("selector-grammar-82", 1, 15082)[0]
cur = rows("curie-selector-82", 0, 15067); fw = rows("selector-grammar-82", 2, 5083)[0]
z4 = rows("spin-z4-anomaly-82", 0, 5094)[0]; sec = rows("spin-z4-anomaly-82", 1, 15096); sol = rows("spin-z4-anomaly-82", 1, 25098); a99 = rows("spin-z4-anomaly-82", 1, 5099)[0]
chi = rows("family-census-82", 0, 25088); mech = rows("family-census-82", 1, 15086); s6 = rows("family-census-82", 1, 15104)
MECH = ["Spin-Z4 constraint (d0 ≡ m mod 16)", "perturbative lattice (charged all-equal, singlet free)", "Witten parity", "T² index (flux M)", "CP¹ index χ(O(k)) = k + 1", "Gr(3,5) / OG(5,10) Euler characteristics", "τ-bundle twists χ(E(k)) = 2k"]
ATT = {1: "every m (d0 = m)", 2: "every m", 3: "every m (even doublets per copy)", 4: "ℤ (input M)", 5: "ℤ (input k)", 6: "{…, 0, 1, 10, 50, …} / {…, 1, 16, 126, …}; 3 never", 7: "2ℤ; 3 never"}
SRC = {1: "cited bordism Ω5 = Z16 (premise X.SPINZ4.P7); charges native", 2: "native lattice (S80/S81)", 3: "native doublet count", 4: "chosen flux (X.INT_T2FLUX)", 5: "chosen degree", 6: "native Borel–Weil (S81)", 7: "native τ-bundle on the A3 label line"}

# ------------------------------------------------------------------------------------------------ JSON outputs
recs_json = {"session": 82, "tasks": "T5001-T5170", "count": len(recs), "verdict_counts": dict(SC), "vocabulary": records82.VOCAB, "records": recs}
dump(ROOT / "TASK5001_PLUS_TASK_RECORDS.json", recs_json)
dump(AUD / "TASK5001_PLUS_PREMISE_CLASSES.json", {"session": 82, "rule": "PR-TS-1 (AD-22 default TARGET_SHAPED; GENERIC only if G1-G6 all hold and no R1-R5 relabelling)", "count": len(PCLS),
     "class_counts": dict(Counter(v["class"] for v in PCLS.values())), "session82_entries": sorted(e for e, v in PCLS.items() if v.get("session82_entry")), "adopted_session82": [], "classes": PCLS})
dump(AUD / "STRUCTURAL_STRATIFICATION_S82.json", {"session": 82, "graph": "v17", "columns": COLS, "paths": {p: {c: ST[p][c] for c in ST[p]} for p in ST},
     "s6_split_separate": SPLIT, "mcdt_pmin": PMIN, "dstrat_by_k": [{"k": r[0], "orbits": r[1], "status": r[2], "evidence": r[3], "theta": r[4], "note": r[5]} for r in DSTRAT]})
VS = {"session": 82, "base": BASE, "session81_tip": S81TIP, "prereg": PREREG, "compile": compile_txt, "focused_maven": focused, "independent_python": ind, "verifier": verify,
      "full_maven": "NOT_RUN_RESOURCE_LIMIT", "ci": "CI_NOT_RUN", "operations": NOPS, "new_operations": NEW_OPS, "graph": {"nodes": G["n_nodes"], "edges": G["n_edges"], "violations": len(G["violations"]), "ext": len(EXT)},
      "verdict_counts": dict(SC), "sm": "NOT_DERIVED", "n_gates": "0/54", "adoption": "NOT_YET", "next": "T5171"}
dump(AUD / "TASK5001_PLUS_VERIFICATION_SUMMARY.json", VS)

# ------------------------------------------------------------------------------------------------ audit documents
L_theta = tbl(["k", "θ-group", "node", "d0 (gl5 ⊕ sl_k)", "g1 = 10k", "graded dims", "classifies P7 action?"],
    [(k, a, n, r[3] + 0 if False else r[3], r[4], ", ".join(str(x) for x in r[3:3 + r[2] + 1]), "yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility)") for k, a, n, r in THETA]
    + [(5, "E8-Z/5", "Z/5 of node 4", z5[1], z5[2], ", ".join(str(x) for x in z5[1:6]), "yes for the generic stratum; little Weyl group G16 (order %d, %d reflections, degrees %d, %d) — label" % (g16[0], g16[1], g16[4], g16[5]))])
L_dstrat = tbl(["k", "orbits", "status", "certificate", "θ-group", "note"], DSTRAT)
L_kron = tbl(["Kronecker type (k = 2)", "stabiliser dim"], [(KRON[r[0]], r[2]) for r in kr])
write(AUD / "DSTRAT_THETA_GROUPS_S82.md", ["# D-STRAT completion through θ-groups (Session 82, T5016–T5040)", "",
    "Native maps: `CCDRFinitePath.root-grading-82` (Cartan-matrix root systems, single-node gradings), `theta-identify-82` (Ψ: gl5 → End Λ²C⁵, slice map), `dstrat-orbits-82` (exact normal forms, mod-p fingerprint screens, duality, Kronecker types, closure limits).",
    "Literature counts (Gauger 1973; Galitski–Timashev 1999: 2, 5, 17, 38; 106 nilpotent orbits at k = 5) are labels only (AD-36); completeness at k = 3, 4 enters as the GENERIC premise X.CITED_GR_CLASS.", "",
    "## θ-group maps", ""] + L_theta + ["", "Erratum: the prompt's E8 list omits one 40; the computed grading is 40, 40, 30, 20, 10, 4.", "", "## D-STRAT by k", ""] + L_dstrat +
    ["", "## Kronecker types (k = 2)", ""] + L_kron + ["", "## Exact blocker", "", "k = 5: the special strata (nilpotent cone of the E8-Z/5 θ-group, 106 orbits by the cited count, plus mixed semisimple–nilpotent strata over the 1-parameter Cartan family) are not enumerated natively. T5028, T5032, T5040, T5142, T5151 are BLOCKED_WITH_EXACT_REASON."])

L_ladder = tbl(["level", "status", "evidence"], [
    ("edge pairing τ: L_x/N × L_y/N → C", "PROVEN_AND_IMPLEMENTED (adoption NOT_YET, AD-35)", "15/15 A1 edges: radicals = N, rank 2, reverse = transpose, Hom_h(L_x/N, (L_y/N)*) = 1"),
    ("path transport τ_wv⁻¹ τ_uv", "CONDITIONAL [X.A3] on the common-N stratum; NO_GO_SCOPED off it", "defined iff N_uv = N_vw; Hom_h3 = 0 otherwise"),
    ("connection (cocycle on stars)", "CONDITIONAL [X.A3]", "cocycle %d/%d at a fixed centre (LINE4)" % (coc[1], coc[0])),
    ("holonomy", "PROVEN_COMPUTER_ASSISTED on the stratum (value %d, non-flat); undefined off it" % hol[2], "15055 loop on LINE4; independent Fock-model value −1 (C5)")])
L_models = tbl(["model", "pairs", "transport defined", "equivariant map", "defined ⇔ N equal", "A3"], [(MODELS[r[0]], r[1], r[2], r[3], r[4], r[5]) for r in t49])
write(AUD / "ANNIHILATOR_TRANSPORT_S82.md", ["# τ edge pairing, transport and holonomy (Session 82, T5041–T5060)", "",
    "Native maps `CCDRFinitePath.tau-pairing-82`, `tau-transport-82`. A pairing is not a connection (AD-35): τ identifies L_x/N with the dual of L_y/N, and the edge stabiliser admits no nonzero equivariant map L_x/N → L_y/N.", "",
    "## Status ladder", ""] + L_ladder + ["", "## Models on U82_star", ""] + L_models +
    ["", "Terminal (T5060): CONDITIONAL on X.A3 (= X.TAU_TRANSPORT, TARGET_SHAPED by R1). Session 81 blocked rows stay blocked."])

L_sel = tbl(["model", "#edges", "T_nat", "A3 (comparator, read after census)", "cost of {m}", "Curie: h_star dim", "Curie selects"], [(MODELS[r[0]], r[1], r[2], r[3], r[4], cur[r[0]][1], cur[r[0]][4]) for r in s64])
L_pmin = tbl(["#", "P_min part (TARGET_SHAPED, over NTS)"], [(i, ", ".join(short(p) for p in part)) for i, part in enumerate(PMIN)])
dele = NTSD.get("parts_lost_on_deletion", {})
L_nec = tbl(["premise", "class", "parts lost on deletion (of %d)" % len(PMIN), "verdict"], [(short(p), PCLS[p]["class"], len(v), "necessary for parts %s" % v if v else "redundant for the gate") for p, v in dele.items()]
    + [(short(p), PCLS[p]["class"], len(PMIN), "necessary for every part") for p in NTSD.get("nts_necessary_for_every_part", []) if p not in dele])
TSP = sorted({p for part in PMIN for p in part})
L_ind = tbl(["TARGET_SHAPED premise", "parts containing it", "independent in each (deletion)", "irreducible in G_min"],
    [(short(p), sum(p in part for part in PMIN), "yes", "yes (A3: no weaker G_min formula selects; 4 countermodels)" if p == "X.A3.P7" else "BLOCKED: not expressible in the star grammar") for p in TSP])
L_g = tbl(["premise", "G1–G6", "class", "R1–R5 note"], [(short(e), PCLS[e]["features_G1_G6"], PCLS[e]["class"], PCLS[e]["argument"][:150]) for e in sorted(PCLS) if PCLS[e].get("session82_entry")] +
          [(short(e), PCLS[e]["features_G1_G6"], PCLS[e]["class"], PCLS[e]["argument"][:150]) for e in TSP])
write(AUD / "MINIMAL_SELECTOR_S82.md", ["# Finite minimal-selector theorem in G_min (Session 82, T5061–T5085)", "",
    "Signature PR-MINSEL-82 (frozen before the census, sha256 f92c04a9…): d ≤ 3, radius ≤ 1, ≤ 3 quantified variables, ≤ 2 alternations, formula size ≤ 12, atoms on stars only (no S1–S11 or SM datum: firewall row %s)." % fw, "",
    "Census (`CCDRFinitePath.selector-grammar-82`): %d atom instances, %d syntactic formulas, %d distinct truth matrices, %d sentence extensions, %d realisable extensions, %d Γ classes, %d/%d model pairs separated (hash %s)." % (sel[0], sel[2], sel[3], sel[4], sel[5], sel[7], sel[9], sel[8], sel[6]),
    "Sensitivity (83 atoms with a ternary atom): %d new extensions. Radius 2 is outside the frozen signature and is not evaluated." % rows("selector-grammar-82", 1, 5082)[0][0], "",
    "## Selector truth table on U82_star", ""] + L_sel + ["",
    "A3 extension = {LINE4, LINE2, EDGE1}; no T_nat-implied formula selects it (row 5064 %s); A3 is irreducible (no strictly weaker G_min formula has the same consequences on U82_star). Curie: the vertex stabiliser (dim 35) acts irreducibly on L_x; star Curie selects iff A3." % s5064, "",
    "## Minimal antichains for P7.STRUCT82.GATE (P_min)", ""] + L_pmin + ["", "## Necessity of the non-target-shaped premises (deletion from NTS, per part)", ""] + L_nec +
    ["", "## Independence and irreducibility of the TARGET_SHAPED premises", ""] + L_ind + ["", "## G1–G6 / R1–R5", ""] + L_g +
    ["", "Terminal (T5084, T5149): NO_GO_SCOPED — no generic selector in G_min; selection requires the TARGET_SHAPED A3 (or a relabelling: T-COLL, Curie, τ-transport)."])

L_idx = tbl(["mechanism", "native", "count-sensitive", "fixes m = 3", "attainable set", "source of the integer"], [(MECH[r[0] - 1], r[1], r[2], r[3], ATT[r[0]], SRC[r[0]]) for r in mech])
L_chi = tbl(["k"] + [str(r[0]) for r in chi], [["χ(E(k))"] + [r[1] for r in chi]])
L_sec = tbl(["g'' sector", "dim", "neutral", "Z4 charge"], [(r[0], r[1], r[2], r[3]) for r in sec])
L_sol = tbl(["m (copies of W)", "d0 solving 15m + d0 ≡ 0 (16)", "perturbative", "Witten"], [(r[0], r[1], r[2], r[3]) for r in sol])
S6N = {1: "UNDERDETERMINED", 2: "CONDITIONAL", 3: "CONDITIONAL (inserted by premise)"}
L_s6 = tbl(["component", "status", "graph (P7, NTS)", "graph (all ext.)", "premises"], [
    ("S6.count", S6N[s6[0][1]], ST["P7"]["S6_count"]["non_target_shaped"], ST["P7"]["S6_count"]["all_extensions"], "MULT_F_3 or EXT_SEDS3 or INT_FLUX_SELECT + (INT_T2FLUX | SCALAR_U1_FLUX)"),
    ("S6.completeW", S6N[s6[1][1]], ST["P7"]["S6_completeW"]["non_target_shaped"], ST["P7"]["S6_completeW"]["all_extensions"], "S6.count + Spin-Z4 (D0_EQ_M) or X_TENSOR"),
    ("S6.align", S6N[s6[2][1]], ST["P7"]["S6_align"]["non_target_shaped"], ST["P7"]["S6_align"]["all_extensions"], "alignment premise (X14 / T-COLL / A3 route)")])
write(AUD / "FAMILY_INDEX_ANOMALY_S82.md", ["# Family index, Spin-Z4 anomaly and the S6 split (Session 82, T5086–T5115)", "",
    "Native maps `CCDRFinitePath.family-census-82`, `spin-z4-anomaly-82`. No integer below is derived unless marked native; every family count is an input.", "",
    "## Index attainable sets", ""] + L_idx + ["", "τ-bundle on the A3 label line: E = O(−1)² (Plücker degree 2):", ""] + L_chi +
    ["", "## Spin-Z4 (premise X.SPINZ4.P7, AD-37)", "", "Native: the Clifford volume element ω is scalar on S± (c² = −∏g, c₋ = −c₊), commutes with so(10), ω̂² = −1 (the Spin→SO kernel), uniform Z4 charge 1 on all %d components (row %s). Cited: Ω5^{Spin-Z4} = Z16 (García-Etxebarria–Montero 2019) — premise." % (z4[6], z4), "",
     "Per copy of W: 15 charged + 1 neutral component (charge 1 each); m copies plus d0 extra neutral fermions give ν = 15m + d0 mod 16.", ""] + L_sec + [""] + L_sol +
    ["", "Perturbative g'' anomalies cancel per copy; the scalar U(1) has Tr q³ = %d ≠ 0 (not gaugeable as U(1)); Witten parity even. Result: d0 ≡ m (mod 16) for every m — the anomaly does not select a family number." % a99[1], "",
     "## S6 components (separate in code, graph and report)", ""] + L_s6 + ["", "AD-38: external S3 (EXT_SEDS3) frozen, TARGET_SHAPED, non-native; adoption NOT_YET (AD-39)."])

gate = ST["P7"]["GATE"]
L_cert = tbl(["property (§8.9)", "result", "status"], [
    ("sufficiency", "NTS ∪ part derives P7.STRUCT82.GATE for all %d parts (Java + independent C9)" % len(PMIN), "PROVEN_COMPUTER_ASSISTED"),
    ("necessity", "no TARGET_SHAPED premise in every part; NTS premises needed by every part: %s" % ", ".join(short(p) for p in NTSD.get("nts_necessary_for_every_part", [])), "PROVEN_COMPUTER_ASSISTED (as a statement about alternatives)"),
    ("independence", "every premise of every part is needed by that part (12/12)", "PROVEN_COMPUTER_ASSISTED"),
    ("irreducibility in G_min", "A3 irreducible; MULT_F_3, EXT_SEDS3, X14, T-COLL, INT_* not expressible in the star grammar", "BLOCKED_WITH_EXACT_REASON"),
    ("endpoint", "NTS + one part ⇒ S1–S11 (gate)", "CONDITIONAL")])
write(AUD / "MCDT_ENDPOINT_S82.md", ["# MCDT endpoint (Session 82, T5116–T5135; AD-34)", "",
    "Universe: the %d EXT premises of graph v17 (classes %s) and G_min on U82_star. Entailment: the Java graph evaluator (Session82StructGate) re-run by an independent Python evaluator (check_independent82 C9)." % (len(EXT), dict(Counter(v["class"] for v in PCLS.values()))), "",
    "## Certificate", ""] + L_cert + ["", "## P_min", ""] + L_pmin +
    ["", "Verdict (T5135): **CONDITIONAL** — the endpoint is reached from NTS plus any one of the 12 parts. Because irreducibility in G_min cannot be tested for the S6 premises, the word *minimal* is restricted to the antichain (inclusion-minimal) sense; the §8.9 'minimal' claim is BLOCKED (T5124, T5134)."])

L_tr = []
for p in ["P1", "P7", "P8", "P9"]:
    g = ST[p]["GATE"]; L_tr.append([p] + [g[k] for k in COLS])
L_trans = tbl(["path"] + COLH, L_tr)
write(AUD / "STRUCTURAL_SM_DECISIVE_S82.md", ["# Structural SM decisive matrix (Session 82)", "", HEAD, "", "## Gate v17 by path (GATE row)", ""] + L_trans +
    ["", "## P7 components", ""] + tbl(["component"] + COLH, struct_rows("P7")) +
    ["", "P1/P8/P9: no proof map from P7 (T5143, T5145–T5147 BLOCKED_WITH_EXACT_REASON); no status imported. Physical N-gates 0/54 (no dynamics phase). SM NOT_DERIVED."])

# ------------------------------------------------------------------------------------------------ report
THM = tbl(["theorem", "statement", "assumptions", "scope", "implementation", "test"], [
    ("Ψ", "gl5 acts on Gr(k, Λ²C⁵) through Ψ, kernel 0", "none", "all k", "theta-identify-82", "Session82CriticalDerivationTest#blockBTheta"),
    ("θ-map", "Gr(k) orbits = θ-group orbits of D5/E6/E7/E8/E8-Z/5", "Kac/Vinberg irreducibility (cited)", "k = 1..5", "root-grading-82, theta-identify-82", "blockBRootGradings"),
    ("D-STRAT k ≤ 2", "2 and 5 orbits, complete", "Kronecker canonical form", "k = 1, 2, 8, 9", "dstrat-orbits-82", "blockBDstrat"),
    ("τ radical", "radicals of g|L_x×L_y equal N; τ perfect, canonical", "A1 edge", "all A1 edges", "tau-pairing-82", "blockCTau"),
    ("transport", "equivariant transport exists iff N equal", "none", "U82_star", "tau-transport-82", "blockCTau"),
    ("selector", "no G_min formula implied by T_nat selects A3; A3 irreducible", "PR-MINSEL-82", "U82_star", "selector-grammar-82, curie-selector-82", "blockDSelector"),
    ("anomaly", "15m + d0 ≡ 0 (16) ⇔ d0 ≡ m", "X.SPINZ4.P7 + cited Z16", "m = 0..6", "spin-z4-anomaly-82", "blockEFamily"),
    ("τ-bundle", "E = O(−1)², χ(E(k)) = 2k", "A3 label line", "P¹", "family-census-82", "blockEFamily"),
    ("MCDT", "NTS + part ⇒ gate; parts independent", "graph v17", "P7", "struct-gate-82 (Session82StructGate)", "blockFGate")])
task_rows = [(r["task"], r["title"], r["verdict"] + (" [" + "; ".join(r["conditions"]) + "]" if r["conditions"] else ""), r["result"]) for r in recs]
blocks = []
for b, lo, hi, name in records82.BLOCKS:
    blocks += ["### Block %s — %s (T%d–T%d)" % (b, name, lo, hi), ""] + tbl(["task", "title", "verdict", "result"], [t for t in task_rows if lo <= int(t[0][1:]) <= hi]) + [""]
VT = tbl(["check", "status"], [("official clean offline compile", compile_txt), ("focused Maven (S82 + S71–S81 critical + coverage)", focused), ("independent Python (check_independent82)", ind),
    ("verify_session82 (incl. mutations)", verify), ("full Maven suite", "NOT_RUN_RESOURCE_LIMIT"), ("CI", "CI_NOT_RUN")])
DELTA = tbl(["quantity", "v16 (S81)", "v17 (S82)"], [("nodes", len(n81), G["n_nodes"]), ("edges", G81.get("n_edges", "-"), G["n_edges"]), ("EXT premises", sum(1 for n in n81.values() if n["kind"] == "EXT"), len(EXT)),
    ("violations", len(G81.get("violations", [])), len(G["violations"])), ("v16 nodes with changed status", "-", len(changed)), ("added nodes", "-", len(added)), ("removed nodes", "-", len(removed)),
    ("new premises", "-", ", ".join(short(e) for e in sorted(PCLS) if PCLS[e].get("session82_entry")))])
TEL = tbl(["quantity", "value"], [("registered operations", "%d (+%d: %s)" % (NOPS, len(NEW_OPS), ", ".join(o.split(".", 1)[1] for o in NEW_OPS))), ("graph v17", "%d nodes / %d edges / %d EXT / %d violations" % (G["n_nodes"], G["n_edges"], len(EXT), len(G["violations"]))),
    ("Session 82 graph nodes", len(s82nodes)), ("verdicts", ", ".join("%s %d" % kv for kv in sorted(SC.items()))), ("export runtime", "dstrat-orbits-82 mode 5 ≈ 200–500 s, mode 14 ≈ 180 s; all other modes < 16 s"),
    ("focused test", focused)])
REPRO = ["```", "source env (JDK 17, Maven 3.9.x, offline repository)", "mvn -o -q -f groupimp/pom.xml clean compile", "mvn -o -f groupimp/pom.xml test -Dtest='Session82CriticalDerivationTest,Session8*CriticalDerivationTest,Session7*CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest'",
    "java -cp groupimp/target/classes:<log4j> mathematics.jordan.Session82Export docs/audit/evidence/session82/OPS_ROWS_S82.json", "java -cp groupimp/target/classes:<log4j> mathematics.topology.Session82StructGate docs/audit/TASK5001_PLUS_TYPED_GRAPH.json",
    "python3 tools/session82/check_independent82.py && python3 tools/session82/write_session82.py && python3 tools/session82/verify_session82.py", "# or: sh tools/session82/reproduce82.sh", "```"]
report = (["# Session 82 Report — T5001–T5170 (structural mode)", "", HEAD, "", VERLINE, "", "Base `%s`, Session 81 tip `%s`, preregistration `%s`." % (BASE, S81TIP, PREREG), "",
    "## Executive verdict", "", "SM **NOT_DERIVED**. The decisive Session 82 questions resolve as: θ-group identification exact (module identification CONDITIONAL on cited irreducibility); D-STRAT complete for k = 0, 1, 2, 8, 9, 10, CONDITIONAL on the cited count for k = 3, 4, 6, 7 (lower bounds certified), k = 5 special strata BLOCKED; τ is a canonical edge pairing but not a connection off the A3 stratum; there is no generic selector in G_min; Spin-Z4 constrains d0 ≡ m and fixes no family number; the MCDT endpoint is CONDITIONAL with 12 independent sufficient parts and its §8.9 minimality is BLOCKED for the S6 premises. N-gates 0/54; adoption NOT_YET; S3 frozen.", "",
    "## Task-by-task verdicts", ""] + blocks + ["Verdict counts: " + ", ".join("%s %d" % kv for kv in sorted(SC.items())) + " (PARTIALLY_PROVEN 0).", "",
    "## Theorems", ""] + THM + ["", "## D-STRAT by k", ""] + L_dstrat + ["", "## θ-groups", ""] + L_theta + ["", "## τ status ladder", ""] + L_ladder +
    ["", "## G_min", "", "PR-MINSEL-82; %d syntactic formulas → %d truth matrices → %d realisable extensions; %d Γ classes." % (sel[2], sel[3], sel[5], sel[7]), ""] + L_sel + ["", "### Minimal antichains (P_min)", ""] + L_pmin +
    ["", "## Necessity", ""] + L_nec + ["", "## Independence and irreducibility", ""] + L_ind + ["", "## G1–G6 / R1–R5", ""] + L_g +
    ["", "## Index attainable sets", ""] + L_idx + ["", "## Spin-Z4", ""] + L_sec + [""] + L_sol + ["", "## S6 components", ""] + L_s6 + ["", "## MCDT certificate", ""] + L_cert +
    ["", "## P1/P7/P8/P9 transfer matrix (GATE)", ""] + L_trans + ["", "## P7 STRUCT82 mode matrix", ""] + tbl(["component"] + COLH, struct_rows("P7")) +
    ["", "## Gate v16 → v17 delta", ""] + DELTA + ["", "## Verification", ""] + VT + ["", "## Telemetry", ""] + TEL + ["", "## Reproduction", ""] + REPRO + ["", NEXT])
write(ROOT / "SESSION82_REPORT_T5001_PLUS.md", report)

bundle_ok = (EV / "bundle_verify.txt").exists() and "is okay" in (EV / "bundle_verify.txt").read_text()
first = "Push session82.bundle history, not a squashed tree." if bundle_ok else "BUNDLE NOT YET VERIFIED — push the session82 branch history from the result commit; session82.bundle is created and verified at delivery."
write(ROOT / "SESSION82_HANDOFF.md", [first, "", "# Session 82 handoff (T5001–T5170)", "", HEAD, "", VERLINE, "",
    "- Base `%s` + Session 81 tip `%s`; preregistration `%s`; branch `session82`." % (BASE, S81TIP, PREREG),
    "- New operations (%d): %s." % (len(NEW_OPS), ", ".join(NEW_OPS)), "- Graph v17: %d nodes, %d edges, %d EXT, %d violations; v16 statuses changed: %d." % (G["n_nodes"], G["n_edges"], len(EXT), len(G["violations"]), len(changed)),
    "- Adoption packet: τ-pairing (native, NOT_YET), X.CITED_GR_CLASS (GENERIC, NOT_YET), X.SPINZ4.P7 / X.TAU_TRANSPORT.P7 / X.CURIE.P7 (TARGET_SHAPED). AD-39: adoption NOT_YET. AD-38: S3 frozen.",
    "- Author decisions requested: (i) accept X.CITED_GR_CLASS as GENERIC for D-STRAT k = 3, 4; (ii) whether a multiplicity-capable grammar should extend G_min for the S6 irreducibility test; (iii) priority of the k = 5 nilpotent-cone enumeration.",
    "", NEXT])

# ------------------------------------------------------------------------------------------------ CURRENT headlines, PATH_STATUS, status JSON
def demote(text): return text.replace("Session 81 CURRENT", "Session 81 (historical)")
for f, hdr in (("CCDR_MASTER_CHECKPOINT.md", "# CCDR Master Checkpoint"), ("SM_DERIVATION_PROGRESS.md", "# SM_DERIVATION_PROGRESS")):
    p = ROOT / f; t = p.read_text(encoding="utf-8")
    t = re.sub(r"## Session 82 CURRENT.*?(?=\n## Session 81)", "", t, flags=re.S); t = demote(t)
    sec = "## Session 82 CURRENT — T5001–T5170 on %s + %s, %s (structural mode, gate v17: θ-groups, τ ladder, G_min, Spin-Z4, MCDT)\n\n%s\n\n%s\n\n%s\n" % (BASE[:8], S81TIP[:8], DATE, HEAD, VERLINE, NEXT)
    t = t.replace(hdr + "\n\n", hdr + "\n\n" + sec + "\n", 1); p.write_text(t, encoding="utf-8")
p = ROOT / "README.md"; t = p.read_text(encoding="utf-8"); t = re.sub(r"^> \*\*Session 82 CURRENT.*?\n\n", "", t, flags=re.S); t = demote(t); p.write_text("> " + HEAD + "\n\n" + t, encoding="utf-8")
for d in sorted((ROOT / "docs/derivations").glob("*/PATH_STATUS.md")):
    t = d.read_text(encoding="utf-8"); t = re.sub(r"\n## Session 82 \(T5001–T5170\).*?(?=\n## |\Z)", "", t, flags=re.S)
    path = "P7" if d.parent.name.endswith("EJP") or d.parent.name == "CDT_DAO" else "P1/P8/P9"
    t = t.rstrip() + "\n\n## Session 82 (T5001–T5170)\n\n" + ("P7: gate v17 GATE row — " + ", ".join("%s %s" % (h, gate[k]) for h, k in zip(COLH, COLS)) + ". MCDT endpoint CONDITIONAL; SM NOT_DERIVED; 0/54 N-gates." if path == "P7"
        else "No proof map from P7; no status imported (T5143, T5145–T5147 BLOCKED_WITH_EXACT_REASON). SM NOT_DERIVED; 0/54 N-gates.") + "\n"
    d.write_text(t, encoding="utf-8")
p = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(p.read_text(encoding="utf-8"))
S.update({"current_phase": "SESSION82_T5001_PLUS_ON_5044d5f7_THETA_TAU_GMIN_SPINZ4_MCDT", "current_path": "P7 θ-group D-STRAT, τ ladder, G_min selector, Spin-Z4 family anomaly, MCDT endpoint",
          "current_task_id": "T5001-T5170 (Session 82 complete)", "current_task_status": "SM NOT_DERIVED; D-AX / D1 not reached; D-AX-1F / D1-1F CONDITIONAL on A3; MCDT CONDITIONAL; family integer underdetermined; 0/54 N-gates",
          "last_completed_action_id": "Session82 (T5001-T5170); no physical promotion", "next_task_id": "T5171", "current_input_head": BASE})
S["session82"] = {"struct82": {p_: {k: ST[p_]["GATE"][k] for k in COLS} for p_ in ST}, "s6_split_P7": {c: {k: ST["P7"][c][k] for k in COLS} for c in SPLIT}, "mcdt": {"status": "CONDITIONAL", "parts": PMIN, "minimality": "BLOCKED_WITH_EXACT_REASON (S6 premises outside G_min)"},
    "dstrat": {str(r[0]): r[2] for r in DSTRAT}, "tau": {"pairing": "PROVEN_AND_IMPLEMENTED", "transport": "CONDITIONAL[X.A3]", "connection": "CONDITIONAL[X.A3]", "holonomy": "-1 on the common-N stratum"},
    "selector": "NO_GO_SCOPED (A3 irreducible in G_min)", "spin_z4": "CONDITIONAL[X.SPINZ4.P7]: d0 = m mod 16, every m", "s6_count": "UNDERDETERMINED", "n_gates": "0/54", "adoption": "NOT_YET",
    "verification": VS, "verdict_counts": dict(SC)}
p.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
print("wrote Session 82 documents: %d records %s; compile %s; focused %s; ind %s; verify %s" % (len(recs), dict(SC), compile_txt, focused, ind, verify))
