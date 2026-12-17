#!/usr/bin/env python3
"""Session 80 document writer (T4756, T4775, T4796, T4806-T4815, T4826-T4830). Reads only machine outputs: the Java typed graph v15
(docs/audit/TASK4661_PLUS_TYPED_GRAPH.json, Session80StructGate), the certificate rows of the registered CCDRFinitePath.*-80 operations
(docs/audit/evidence/session80/OPS_ROWS_S80.json, Session80Export), the independent Python record (check_independent80.json), the official run metas and
records80.py. Writes the premise-class table, the stratification JSON + schema, NATSRC evaluation, erratum ER-DSTRAT-1a, decisive / consequences / report /
handoff documents, PATH_STATUS blocks, CURRENT headlines and SM_DERIVATION_STATUS.json. Idempotent: rerun after the official runs to fill the placeholders."""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent)); import records80  # noqa: E402

ROOT = Path(__file__).resolve().parents[2]
AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session80"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "f34352b9"); PREREG = git("rev-parse", "3d2e84f1"); S79TIP = git("rev-parse", "bb9e8c57")
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
ACTIVE = ["P1", "P7", "P8", "P9"]; PATHS = ["P%d" % i for i in range(1, 10)]; COMPS = ["S%d" % s for s in range(1, 12)]
COLS = ["author", "all_extensions", "non_target_shaped", "nts_plus_A3", "no_extension"]
NEW_OPS = sorted("CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session80/ops80.tsv").read_text().split("\n") if l.strip() and not l.startswith("#"))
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

# ------------------------------------------------------------------------------------------------ inputs
G = jl("docs/audit/TASK4661_PLUS_TYPED_GRAPH.json"); nodes = {n["id"]: n for n in G["nodes"]}
G79 = jl("docs/audit/TASK4491_PLUS_TYPED_GRAPH.json"); n79 = {n["id"]: n for n in G79["nodes"]}
EXT = sorted(i for i, n in nodes.items() if n["kind"] == "EXT")
PCLS = G["premise_classes"]; TSSET = {e for e in EXT if PCLS[e]["class"] == "TARGET_SHAPED"}
ST = G["struct_table"]; CG = G["comparator_gate"]
O = jl("docs/audit/evidence/session80/OPS_ROWS_S80.json")["ops"]
def rows(op, m, task): return [r[1:] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
def I(x):
    try: return int(x)
    except ValueError: return x
cm, fm, tm = meta("compile_official.meta"), meta("focused_maven.meta"), meta("typed_graph_export.meta")
compile_txt = ("clean offline, exit %s, %s s" % (cm["exit"], cm.get("elapsed_s", "-"))) if cm.get("exit") else "NOT_RUN (filled after the official compile)"
_fr = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)", fm.get("result", ""))
focused = ("PASS %d/%s (failures %s, errors %s, skipped %s), exit 0, %s s" % (int(_fr.group(1)) - int(_fr.group(2)) - int(_fr.group(3)), _fr.group(1), _fr.group(2), _fr.group(3), _fr.group(4), fm.get("elapsed_s"))) \
    if fm.get("exit") == "0" and _fr else ("exit %s (%s)" % (fm["exit"], fm.get("result", "-")) if fm.get("exit") else "NOT_RUN (filled after the official focused run)")
INDJ = jl("docs/audit/evidence/session80/check_independent80.json")
ind = ("PASS %d/%d (%s s)" % (INDJ["passed"], INDJ["total"], INDJ["elapsed_s"]) if INDJ["passed"] == INDJ["total"] else "FAIL %d/%d" % (INDJ["passed"], INDJ["total"])) if INDJ else "NOT_RUN"
VER = jl("docs/audit/evidence/session80/verify_session80.json")
verify = ("PASS %d/%d" % (VER["passed"], VER["total"]) if VER["passed"] == VER["total"] else "FAIL %d/%d: %s" % (VER["passed"], VER["total"], "; ".join(c["check"][:70] for c in VER["checks"] if not c["pass"]))) if VER \
    else "run once on the result commit (docs/audit/evidence/session80/verify_session80.json, reported in the handoff)"
recs = records80.records({"@COMPILE@": compile_txt, "@FOCUSED@": focused, "@IND@": ind, "@VERIFY@": verify})
SC = Counter(r["verdict"] for r in recs); PC_ = Counter(r["path"] for r in recs); R = {r["task"]: r for r in recs}
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(key): return [sum(1 for x in gates if nodes[x][key] == "DERIVED"), sum(1 for x in gates if nodes[x][key] == "CONDITIONAL"), sum(1 for x in gates if nodes[x][key] not in ("DERIVED", "CONDITIONAL"))]
GA, GX = gc("status_author"), gc("status_all_extensions")
gate_same_v14 = all(nodes[g]["status_author"] == n79[g]["status_author"] and nodes[g]["status_all_extensions"] == n79[g]["status_all_extensions"] for g in gates if g in n79)
s80 = [n for n in G["nodes"] if n["session"] == 80]
VERI = {"compile": compile_txt, "focused": focused, "verify": verify, "independent_python": ind}

# ------------------------------------------------------------------------------------------------ premise classes (new version; S79 table untouched)
S79PC = jl("docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json")
f4725 = rows("selection-panel-80", 1, 4725)[0]
plane_ok = f4725[0] == "1"
SELECT = {"X.SP_3.P7": {"selects_line": False, "evidence": "selection-panel-80 rows 14725 c = 2, 3 / 4725: the moment-curve plane model satisfies SP-3"},
          "X.SP_9.P7": {"selects_line": False, "evidence": "sigma-sm-80 row 4698: h0 anomaly freedom on all 34 torus-stable types; plane model satisfies SP-9 (row 4725)"},
          "X.X_TENSOR_SECT.P7": {"selects_line": False, "evidence": "carrier schema, not a stratum predicate: it is evaluated on the selected stabiliser and selects no stratum"}}
assert plane_ok, "row 4725 flag 1 must hold (plane model satisfies the GENERIC panel)"
RECHECK = [{"premise": "A1", "change": "unchanged", "reason": "GENERIC, provisional class (AD-25 NOT YET); not equivalent to A3 (plane countermodel re-run, rows 14725)"},
           {"premise": "A3", "change": "unchanged", "reason": "TARGET_SHAPED; SP-2 + N-DIST coincides with A3 on stars (row 4723)"},
           {"premise": "N_DIST", "change": "unchanged", "reason": "GENERIC; on the four Session 80 witnesses N-DIST survives barycentric refinement (row 4725 third flag 0); no general refinement theorem is claimed"},
           {"premise": "T_COLL", "change": "unchanged", "reason": "TARGET_SHAPED (R1 relabelling of A3)"},
           {"premise": "X23a", "change": "unchanged", "reason": "AUTHOR_DEFINITION on P7 (AD-2)"},
           {"premise": "X10", "change": "unchanged", "reason": "CONVENTION (single line orbit; the Sigma_SM line type is one Weyl / K orbit, row 4701)"},
           {"premise": "SEL_B", "change": "unchanged", "reason": "GENERIC"}, {"premise": "X_GAUGE", "change": "unchanged", "reason": "GENERIC"},
           {"premise": "X_TENSOR", "change": "unchanged", "reason": "GENERIC, provisional; read as the uniform schema X-TENSOR(F) = X-TENSOR({F_lambda}) + F_ALIGN + equal dimensions (AD-24); node kept"},
           {"premise": "X16", "change": "unchanged", "reason": "TARGET_SHAPED; X16 == MULT-F(3) only under the uniform aligned schema (row 4753)"},
           {"premise": "X14", "change": "unchanged", "reason": "TARGET_SHAPED"},
           {"premise": "X_MAXISO", "change": "unchanged", "reason": "TARGET_SHAPED; SP-1 over U80 is not equivalent to X-MAXISO (it does not select the line, rows 14723)"}]
def ptype(c): return c if c in ("CONVENTION", "AUTHOR_DEFINITION") else "PREMISE"
premises = {}
for e in EXT:
    c = PCLS[e]
    premises[e] = {"type": ptype(c["class"]), "class": c["class"], "features_G1_G6": c["features_G1_G6"], "provisional_class": c["provisional_class"], "session80_entry": c["session80_entry"],
                   "primacy": c.get("primacy", "-"), "argument": c["argument"], "adoption": nodes[e]["adoption"],
                   "session79_class": (S79PC["premises"].get(e) or {}).get("class"),
                   "antichain_membership": sorted("%s.%s" % (p, k) for p in ACTIVE for k in COMPS + ["GATE"] if any(e in a["premises"] for a in ST[p][k]["antichain"]))}
pc_counts = Counter(v["class"] for v in premises.values())
changed79 = [e for e, v in premises.items() if v["session79_class"] and v["session79_class"] != v["class"]]
dump(AUD / "TASK4661_PLUS_PREMISE_CLASSES.json", {
    "session": 80, "version": "PR-TS-1 table v2 (Session 80); the Session 79 table TASK4491_PLUS_PREMISE_CLASSES.json is preserved byte-for-byte",
    "rule": "PR-TS-1 (docs/audit/evidence/session79/preregistration/PR-TS-1.md, blob fd145ecf; G1-G6 on its line 17, R1-R5 below): type CONVENTION / AUTHOR_DEFINITION keep their type; otherwise GENERIC iff all of G1..G6 are evidenced (features '111111'), else TARGET_SHAPED; default for Session 80 SP premises TARGET_SHAPED (PR-SELP-1); ratification never moves TARGET_SHAPED to GENERIC (R5)",
    "generator": "tools/session80/write_session80.py from Session80Premises (premise_classes of the v15 graph export)",
    "counts": dict(pc_counts), "n_premises": len(premises), "provisional": sorted(e for e, v in premises.items() if v["provisional_class"]),
    "session80_entries": sorted(e for e, v in premises.items() if v["session80_entry"]), "changed_from_session79": changed79,
    "jointly_target_shaped": [], "author_enabled": G["author_enabled"], "author_enabled_target_shaped": sorted(e for e in G["author_enabled"] if e in TSSET),
    "premises": premises, "selectivity": SELECT, "recheck_session79": RECHECK,
    "sp_primacy": {e: premises[e]["primacy"] for e in premises if e.startswith("X.SP_")},
    "portability_panel": {"rows": "selection-panel-80 mode 2 (rows 14722)", "pairs": ["(Spin(10), 16)", "(SU(5), C^5)", "(SO(10), C^10)", "(SU(3), C^3)", "(Spin(8), 8_s)", "(E6, 27)"],
                          "columns": "[g (0 Spin(10)/16, 1 SU(5)/C^5, 2 SO(10)/C^10, 3 SU(3)/C^3, 4 Spin(8)/8_s, 5 E6/27), dim g, dim V, minimal-cone dim, generic orbit dim, stabiliser dim of a minimal vector, stabiliser dim of a generic vector, flag(Tr_V X = 0), cubic anomaly of the traceless part nonzero, flag(self-dual)]", "data": [[I(x) for x in r] for r in rows("selection-panel-80", 2, 14722)]},
    "ratification": "NOT YET (AD-25): A1, X-TENSOR, X25 and the Session 80 GENERIC classes stay provisional"})

# ------------------------------------------------------------------------------------------------ stratification JSON + schema
k4681 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 0, 4681)]; k14681 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 0, 14681)]
p4685 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 1, 4685)]; p14685 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 1, 14685)]
t4677 = [I(x) for x in rows("dstrat-orbits-80", 2, 4677)[0]]; t14677 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 2, 14677)]; t24677 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 2, 24677)]
g14678 = [[I(x) for x in r] for r in rows("dstrat-orbits-80", 3, 14678)]; g4678 = [I(x) for x in rows("dstrat-orbits-80", 3, 4678)[0]]
s14698 = [[I(x) for x in r] for r in rows("sigma-sm-80", 0, 14698)]; s4698 = [I(x) for x in rows("sigma-sm-80", 0, 4698)[0]]
s4701 = [I(x) for x in rows("sigma-sm-80", 1, 4701)[0]]; s14701 = [[I(x) for x in r] for r in rows("sigma-sm-80", 1, 14701)]
types = []
for r in t14677:
    idx = r[0]; pk = next((x for x in s14698 if x[0] == idx), None)
    types.append({"index": idx, "rank": r[1], "edges_in_zero_graph": r[2], "pure": bool(r[3]), "torus_orbit_size_of_1024": r[4], "orbit_dim_pS": r[5], "maximal_pure": bool(r[6]),
                  "package": None if pk is None else {"P1_dim_h": pk[3], "P2_dim_centre": pk[4], "P3_dim_derived": pk[5], "P4_dim_End_h0_W": pk[6], "P5_dim_Hom_h0_W_Wstar": pk[7],
                                                      "P6a_scalar_u1_in_h": bool(pk[8]), "P6b_h0_anomaly_free": bool(pk[9]), "P6c_h_anomaly_free": bool(pk[10]), "P7_package_equals_line": bool(pk[11])},
                  "shared_with_line": None if pk is None else [n for n, ok in (("chirality", pk[7] == 0), ("h0_anomaly_freedom", bool(pk[9])), ("scalar_u1", bool(pk[8]))) if ok]})
sigma_types = [t["index"] for t in types if t["package"] and t["package"]["P7_package_equals_line"]]
STRAT = {
    "session": 80, "version": "D-STRAT v1 (PR-DSTRAT-1, erratum ER-DSTRAT-1a)", "generator": "tools/session80/write_session80.py from OPS_ROWS_S80.json (CCDRFinitePath.dstrat-orbits-80, sigma-sm-80)",
    "ambient": {"W": "S+ of Spin(10), dim 16, weights (+-1/2)^5 with an even number of minus signs", "pairing": "10-valued B; B(w_I, w_J) != 0 iff |I ^ J| = 4", "group": "K = Spin(10) x U(1) (complexified on spans)",
                "dim_ker_B_e1": t4677[0], "pure_cone_affine_dim": t4677[6], "pure_cone_homogeneous": bool(t4677[7]), "weyl_order": 1920},
    "link_universe": {"name": "U80", "grammar": "every finite link graph (cycles, paths, pinched wedges, arbitrary finite graphs) of any size with pure labels in ker B(p, .)",
                      "size_bound": None, "reduction": "the vertex-star orbit type depends only on ([p], span of the labels); max star rank min(n + 1, 11) for every link size n",
                      "max_rank_by_link_size": [[r[0], r[1]] for r in t24677]},
    "parameters": {"discrete": {"rank_r": [1, 11], "torus_type": "isomorphism class of the zero graph on the 5-index labels (34 types)"},
                   "continuous": {"family_dim": "10 + (r - 1)(11 - r)", "generic_moduli_dim_by_rank": {str(r[0]): {"ambient": r[1], "max_orbit_dim": r[2], "upper_bound": r[3], "lower_bound": r[5]} for r in g14678},
                                  "lower_bound_source": "dim image of Stab_so10([e1]) in pgl(ker B(e1,.)/C e1) = %d (row 4678)" % g4678[0]},
                   "quotient": "K-orbits of pairs ([p], S); type count separate from configuration count"},
    "pure_strata": {"by_k": [{"k": r[0], "torus_fixed": r[1], "weyl_orbits": r[2], "orbit_dim_eq_tangent": bool(r[3])} for r in k4681],
                    "orbits": [{"k": r[0], "j": r[1], "orbit_size": r[2], "orbit_dim": r[3], "tangent_dim": r[4], "maximal": bool(r[5])} for r in k14681],
                    "marked_pairs": [{"k": r[0], "torus_fixed": r[1], "weyl_orbits": r[2], "pair_dim_eq_tangent": bool(r[3])} for r in p4685],
                    "marked_pair_orbits": [{"k": r[0], "j": r[1], "orbit_size": r[2], "pair_orbit_dim": r[3], "F_k_orbit_dim": r[4], "stab_transitive_on_PS": bool(r[5])} for r in p14685],
                    "scope": "complete and finite (Borel fixed point + tangent equality); proved"},
    "torus_stable": {"n_spans_p_fixed": t4677[2], "n_types": t4677[3], "n_pure": t4677[4], "n_nonpure": t4677[5], "types": types, "scope": "complete and finite on the torus-stable class; computer-assisted"},
    "jump_loci": {"closed": "pure strata (closed K-orbits)", "torus_stable": "orbit dims per type above",
                  "generic_nonpure": "open orbit for r != 6; one-parameter family for r = 6", "special_nonpure": "OPEN (SHARED.nonpure_special80): non-generic, non-torus-stable non-pure orbits are not classified"},
    "sigma_sm": {"definition": "joint equality of P1-P7 with the line package (PR-DSTRAT-1, ER-DSTRAT-1a)", "result": "SM-b (multiple)", "torus_stable_types": sigma_types,
                 "ranks": sorted({t["rank"] for t in types if t["index"] in sigma_types}),
                 "over_U80": {"dim_h_e1_l": s4701[0], "invariant_points": s4701[1], "invariant_spans": s4701[2], "members": s4701[3], "weyl_types": s4701[4]},
                 "members": [{"p": r[0], "rank": r[1], "stab_eq_h": bool(r[2]), "line_type": bool(r[3])} for r in s14701]},
    "shared_properties": {"n_types": s4698[0], "chiral": s4698[1], "h0_anomaly_free": s4698[2], "h_anomaly_free": s4698[3], "full_package_equals_line": s4698[4],
                          "note": "chirality and h0 anomaly freedom are not line-exclusive (ER-DSTRAT-1a)"},
    "status": {"P7.DSTRAT80": nodes["P7.DSTRAT80"]["status_all_extensions"], "P7.DSTRAT80_FULL": nodes["P7.DSTRAT80_FULL"]["status_all_extensions"],
               "SHARED.nonpure_moduli80": nodes["SHARED.nonpure_moduli80"]["status_all_extensions"], "SHARED.nonpure_special80": nodes["SHARED.nonpure_special80"]["status_all_extensions"]},
    "labels": {"pure_strata": "proved on the declared class", "torus_stable": "computer-assisted on a finite declared class", "generic_moduli": "computer-assisted (lower bound from the stabiliser image, upper bound from witnesses)",
               "special_remainder": "OPEN", "sigma_sm_multiple": "counterexample/falsified (uniqueness)"},
}
dump(AUD / "STRUCTURAL_STRATIFICATION_S80.json", STRAT)
SSCH = {"$schema": "https://json-schema.org/draft/2020-12/schema", "title": "Session 80 D-STRAT parameterised stratification", "type": "object",
        "required": ["session", "version", "ambient", "link_universe", "parameters", "pure_strata", "torus_stable", "jump_loci", "sigma_sm", "shared_properties", "status", "labels"],
        "properties": {"session": {"const": 80},
                       "link_universe": {"type": "object", "required": ["grammar", "size_bound", "reduction"], "properties": {"size_bound": {"type": "null"}}},
                       "parameters": {"type": "object", "required": ["discrete", "continuous", "quotient"]},
                       "pure_strata": {"type": "object", "required": ["by_k", "orbits", "scope"], "properties": {"by_k": {"type": "array", "minItems": 5, "items": {"type": "object", "required": ["k", "torus_fixed", "weyl_orbits"]}}}},
                       "torus_stable": {"type": "object", "required": ["n_types", "types"], "properties": {"types": {"type": "array", "items": {"type": "object", "required": ["index", "rank", "pure", "orbit_dim_pS", "package"]}}}},
                       "sigma_sm": {"type": "object", "required": ["definition", "result", "torus_stable_types", "over_U80"], "properties": {"result": {"enum": ["SM-a (unique)", "SM-b (multiple)", "SM-c (empty)", "SM-d (scoped-underdetermined)"]}}},
                       "status": {"type": "object", "additionalProperties": {"enum": ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]}}}}
dump(AUD / "STRUCTURAL_STRATIFICATION_S80.schema.json", SSCH)
GSCH = jl("docs/audit/TASK4491_PLUS_TYPED_GRAPH.schema.json"); GSCH["title"] = "Session 80 nine-path typed graph v15 (Java export, Session80StructGate)"; GSCH["properties"]["session"] = {"const": 80}; GSCH["properties"]["regression"] = {"type": "array", "minItems": 7, "maxItems": 7, "items": {"type": "integer"}}
dump(AUD / "TASK4661_PLUS_TYPED_GRAPH.schema.json", GSCH)

# ------------------------------------------------------------------------------------------------ NATSRC evaluation
ferm = sorted(c for c in cat if c.startswith("CCDRFinitePath") and re.search(r"ferm|spinor|carrier|multiplic|family|xtensor", c, re.I))
n14703 = [[I(x) for x in r] for r in rows("native-sources-80", 0, 14703)]; n4703 = [I(x) for x in rows("native-sources-80", 0, 4703)[0]]
FN = ["rank", "purity", "edges in the zero graph", "P1 dim h", "P2 dim centre", "P3 dim [h,h]", "P4 dim End_h0(W)", "orbit dim", "maximality", "Weyl orbit size", "P5 chirality", "P6 anomaly"]
dump(EV / "NATSRC_EVALUATION.json", {"session": 80, "preregistration": "docs/audit/PR-NATSRC-1.md", "invariants": [{"f": r[0], "name": FN[r[0] - 1] if 0 < r[0] <= len(FN) else str(r[0]), "distinct_values": r[1], "line_level_set_size": r[2],
    "isolates_line": bool(r[3]), "level_set_is_sigma_sm": bool(r[4])} for r in n14703],
    "summary": {"isolating": n4703[0], "isolating_is_rank_function": bool(n4703[1]), "level_set_sigma_sm": n4703[2]},
    "tensor_grammar": {"bound": "degree <= 3 over {10, 16, 16bar, 45}", "rows_14740": [[I(x) for x in r] for r in rows("native-sources-80", 1, 14740)], "row_4743": [I(x) for x in rows("native-sources-80", 1, 4743)[0]]},
    "triality_row_4749": [I(x) for x in rows("native-sources-80", 2, 4749)[0]],
    "catalogue_inventory": {"search": "CCDRFinitePath operations whose names match ferm|spinor|carrier|multiplic|family|xtensor", "count": len(ferm), "operations": ferm,
                            "finding": "no registered operation constructs a multiplicity space of fixed dimension or an identification of sector multiplicity spaces"},
    "verdict": "NO_GO[NO_GO_SCOPED] for a non-circular native line selector (T4703) and for a native dim F (T4743); scope = the 12 invariants, the bounded grammar and this inventory"})

# ------------------------------------------------------------------------------------------------ STRUCT tables
def struct_md(p, with_d=False):
    L = ["| Comp | Author | All extensions | NTS | NTS + A3 | Antichains (TS premises) |", "|---|---|---|---|---|---|"]
    for k in COMPS + ["GATE"]:
        c = ST[p][k]; acs = [a["premises"] for a in c["antichain"]]
        tsn = sorted({short(x) for m in acs for x in m if x in TSSET})
        L.append("| %s | %s | %s | %s | %s | %d (%s) |" % (k, c["author"], c["all_extensions"], c["non_target_shaped"], c["nts_plus_A3"], len(acs), ", ".join(tsn) or "-"))
    return L
def cg_md():
    L = ["| State | P1 | P7 | P8 | P9 |", "|---|---|---|---|---|"]
    for s_, v in CG["states"].items(): L.append("| %s | %s |" % (s_, " | ".join(v[p]["outcome"] for p in ACTIVE)))
    return L
def rl(t):
    r = R[t]; return "- **%s. %s** — %s%s: %s" % (t, r["title"], r["verdict"], ("[" + r["sublabel"] + "]" if r.get("sublabel") else "") + (" " + r["conditional_on"] if r.get("conditional_on") else ""), r["result"])
def rws(ns): return [rl("T%d" % n) for n in ns]

# ------------------------------------------------------------------------------------------------ erratum, records, registers
write(AUD / "ER-DSTRAT-1a.md", ["# Erratum ER-DSTRAT-1a (prospective)", "",
    "- Id: ER-DSTRAT-1a. Date: %s. Parent: S80-PREREG `%s`. Scope: evaluation algebra of the PR-DSTRAT-1 comparator package; no class, adoption or preregistered outcome is changed." % (DATE, PREREG[:8]), "",
    "## Corrections", "",
    "1. P7 compares the stratum stabiliser with h(e1, l) (dim 14, the stabiliser of the marked line including the e1-fixing scalar), not with g'' (dim 12). The full stabiliser is the native object; g'' is its e1-fixing reductive part.",
    "2. P4, P5 and P6 are evaluated on h0 = h ∩ so(10); P6 additionally records the anomaly of the full h (the scalar u(1) acts on W by the identity, so Tr_W ≠ 0 on every h containing it).",
    "3. Chirality (Hom_h0(W, W*) = 0) and h0 anomaly freedom hold on every torus-containing stratum (no two weights of S+ are negatives; the so(10) anomaly of S+ vanishes); these properties are recorded as shared, not line-exclusive.", "",
    "## Effect", "", "The package computed in `CCDRFinitePath.sigma-sm-80` (rows 14698) uses these definitions. With them the joint package is shared by %d torus-stable types (Sigma_SM multiple). The PR-DSTRAT-1 file is unchanged; this erratum is the only correction." % len(sigma_types)])
dump(ROOT / "TASK4661_PLUS_TASK_RECORDS.json", {"session": 80, "tasks": "T4661-T4830", "prereg": PREREG, "verdict_counts": dict(SC), "path_counts": dict(PC_), "records": recs})
dump(ROOT / "TASK4661_PLUS_BLOCKER_REGISTER.json", {"session": 80, "blocked": [{"task": r["task"], "path": r["path"], "missing_object_and_reason": r["result"]} for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON"],
    "struct80_blockers": {p: {k: {"author": ST[p][k].get("blockers_author", []), "all_extensions": ST[p][k].get("blockers_all_extensions", [])} for k in COMPS + ["GATE"]} for p in ACTIVE}})
dump(ROOT / "TASK4661_PLUS_FALSIFICATIONS.json", {"session": 80, "falsified": [{"task": r["task"], "claim_and_counterexample": r["result"], "evidence": r["evidence"]} for r in recs if r["verdict"] == "FALSIFIED"]})

# ------------------------------------------------------------------------------------------------ headline
p7g = ST["P7"]["GATE"]
head = ("**Session 80 CURRENT (T4661–T4830) — input `%s` + Session 79 tip `%s`, structural mode, gate v15 (%s):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; %d/54 N-gates.** "
        "D-STRAT scoped: pure strata and the 34 torus-stable star types complete, generic moduli exact for every rank (1-dim only at r = 6), special non-pure remainder OPEN. "
        "Σ_SM multiple (%d types, ranks %s): uniqueness falsified; irreducible TARGET_SHAPED selector A3 (relabellings SP-2 + N-DIST, T-COLL). "
        "Family: sector-wise X-TENSOR({F_λ}), commutant ∏ End(F_λ); anomaly forces equal charged multiplicities, singlet free; MULT-F(m) consistent for every m; X16 ≡ MULT-F(3) only under the uniform aligned schema; S6 NO_GO[UNDERDETERMINED]. "
        "One sterile Majorana channel (rank 1, radical 15 per copy). P7 STRUCT80: author %s, all-extensions %s, NTS %s, NTS + A3 %s. +%d operations (%d)."
        % (BASE[:8], S79TIP[:8], DATE, GA[0], len(sigma_types), ", ".join(map(str, STRAT["sigma_sm"]["ranks"])), p7g["author"], p7g["all_extensions"], p7g["non_target_shaped"], p7g["nts_plus_A3"], len(NEW_OPS), len(cat)))
verline = "**Verification:** compile %s; focused Maven %s; independent Python %s; verify_session80 %s. Full suite NOT_RUN_RESOURCE_LIMIT. %s" % (compile_txt, focused, ind, verify, CI)
nextl = "Next: T4831 — author decisions on the provisional GENERIC classes (SP-3, SP-9, X_TENSOR_SECT, A1, X-TENSOR, X25), on F_ALIGN and MULT-F(m) as inputs, and on the D-STRAT special remainder; no physical gate without a dynamics phase."

# ------------------------------------------------------------------------------------------------ decisive, consequences
DECI = ["# Structural SM — decisive classification (Session 80)", "", head, "", verline, "", "## P7 STRUCT80 gate table (v15)", ""] + struct_md("P7") + ["", "## Comparator gate (Session 71 rules)", ""] + cg_md() + \
       ["", "## Terminal objectives", ""] + rws((4801, 4802, 4803, 4804, 4805)) + ["", "## Σ_SM and selection", ""] + rws((4701, 4702, 4703, 4705)) + \
       ["", "## Family and mass", ""] + rws((4713, 4745, 4752, 4753, 4754, 4735, 4738)) + ["", "## Hard core", ""] + rws((4782, 4783, 4786, 4787)) + ["", nextl]
write(AUD / "STRUCTURAL_SM_DECISIVE_S80.md", DECI)
write(AUD / "TASK4661_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md", ["# Author decision packet — computed consequences (Session 80)", "",
    "No adoption state changed in Session 80 (AD-25 NOT YET). Each decision below lists what the v15 graph computes if it is taken; ratification never moves a TARGET_SHAPED premise to GENERIC (R5).", "",
    "| Decision requested | Current state | Consequence if YES | Consequence if NO |", "|---|---|---|---|",
    "| Ratify SP-3 (refinement stability) as GENERIC | GENERIC, provisional | provisional flag removed; no STRUCT change (SP-3 is non-selective) | reclassified TARGET_SHAPED by a new erratum; no STRUCT change |",
    "| Ratify SP-9 (anomaly freedom) as GENERIC | GENERIC, provisional | provisional flag removed; S5 / anomaly lattice unchanged | anomaly-based multiplicity equalities become conditional on a TS premise |",
    "| Ratify X_TENSOR_SECT as GENERIC | GENERIC, provisional | sector-wise carrier native-schema for S6 / mass | S6 and mass results become conditional on a TS carrier |",
    "| Adopt F_ALIGN | TARGET_SHAPED, adoption NONE | diagonal U(F) family symmetry available; class stays TARGET_SHAPED (G6) | product family group ∏ U(d_λ) only |",
    "| Adopt MULT-F(3) or X16 | TARGET_SHAPED, adoption NONE | author-column S6 and D-AX become CONDITIONAL on a TS premise; NTS column unchanged | S6 NO_GO[UNDERDETERMINED] |",
    "| Adopt A3 | TARGET_SHAPED, adoption NONE | author-column S1–S5, S7–S11 CONDITIONAL (P7); D-AX-1F conditional in the author state | P7 author column BLOCKED |",
    "| Accept D-STRAT scoped (special remainder OPEN) | P7.DSTRAT80 DERIVED (scoped), DSTRAT80_FULL BLOCKED by the OPEN remainder | D-STRAT closed as a parameterised classification | remainder stays a next-phase task |",
    "| Ratify A1, X-TENSOR, X25 (Session 79 provisional) | provisional | flags removed | reclassification by erratum |", "",
    "Single-premise effects on the P7 GATE (author + one premise): see `docs/audit/TASK4661_PLUS_TYPED_GRAPH.json` (struct_table, antichains)."])

# ------------------------------------------------------------------------------------------------ report (prompt section 9 order)
rec_ver = "Verdict totals (not derivation progress): " + ", ".join("%s %d" % kv for kv in SC.most_common()) + " (170 tasks); paths " + ", ".join("%s %d" % kv for kv in sorted(PC_.items())) + "."
REP = ["# Session 80 report — T4661–T4830 (structural mode, structural SM stratification)", "", head, "", verline, "",
       "## 1. Input and provenance", ""] + rws((4661, 4662, 4663, 4664)) + [
       "", "## 2. AD-23…AD-27 dispositions", "", "No adoption state changed.", ""] + rws((4668, 4669, 4670, 4671, 4672)) + [
       "", "## 3. PR-TS-1 G1–G6 reconciliation and PR-SELP-1 ancestry", ""] + rws((4665, 4666, 4667, 4673, 4773)) + [
       "", "## 4. D-STRAT scope", ""] + rws((4676, 4677, 4678, 4679, 4680, 4681, 4682, 4683, 4688, 4803)) + [
       "", "## 5. Full-W countermodels and A1 / N-DIST / A3", ""] + rws((4691, 4692, 4693, 4694, 4695, 4697)) + [
       "", "## 6. Σ_SM and shared properties", ""] + rws((4698, 4699, 4700, 4701, 4702, 4714)) + [
       "", "## 7. Selection irreducibility", ""] + rws((4703, 4704, 4705, 4721)) + [
       "", "## 8. SP-1…SP-9 class matrix and portability", "", "| Premise | Class | G1–G6 | Provisional | Primacy |", "|---|---|---|---|---|"] + \
      ["| %s | %s | %s | %s | %s |" % (short(e), premises[e]["class"], premises[e]["features_G1_G6"], "yes" if premises[e]["provisional_class"] else "no", premises[e]["primacy"][:80]) for e in sorted(premises) if premises[e]["session80_entry"]] + \
      [""] + rws((4722, 4723, 4724, 4725, 4726, 4727, 4728, 4729, 4765, 4766)) + [
       "", "## 9. X-TENSOR(F), sector-wise F_λ, commutant, family symmetry", ""] + rws((4706, 4707, 4708, 4709, 4710, 4711, 4713, 4733, 4747)) + [
       "", "## 10. MULT-F(m), X16, native dim F, S6", ""] + rws((4741, 4743, 4744, 4745, 4746, 4752, 4753, 4754)) + [
       "", "## 11. Mass bilinears", ""] + rws((4734, 4735, 4736, 4737, 4738)) + [
       "", "## 12. Projector theory and hard core", ""] + rws((4776, 4777, 4780, 4781, 4782, 4783, 4784, 4786, 4787, 4788)) + [
       "", "## 13. S1–S11 terminal table and terminal objectives", ""] + struct_md("P7") + [""] + rws((4801, 4802, 4803, 4804, 4805)) + [
       "", "## 14. P1 / P8 / P9", ""]
for p in ("P1", "P8", "P9"): REP += ["### " + p, ""] + struct_md(p) + [""]
REP += rws((4791, 4792, 4793, 4795)) + [
       "", "## 15. Totals", "", rec_ver, "", "Operations: +%d (%d registered); typed graph v15: %d nodes, %d edges, %d violations, %d Session 80 nodes; regression vs v14 %s." % (len(NEW_OPS), len(cat), G["n_nodes"], G["n_edges"], len(G["violations"]), len(s80), G["regression"]), "",
       "## 16. Verification", ""] + rws((4816, 4817, 4818, 4819, 4820, 4821)) + [
       "", "## 17. Limitations, blockers, decisions, next", "",
       "- OPEN subclaims: special non-pure remainder of D-STRAT (SHARED.nonpure_special80); H-RANK1 correspondence (SHARED.hrank1_80).",
       "- Bounded results: native tensor grammar degree <= 3; refinement behaviour on four witnesses; higher-order independence on witnesses.",
       "- Exact blockers: " + ", ".join(r["task"] for r in recs if r["verdict"] == "BLOCKED_WITH_EXACT_REASON") + ".",
       "- Author decisions requested: `docs/audit/TASK4661_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.", "- " + nextl]
write(ROOT / "SESSION80_REPORT_T4661_PLUS.md", REP)
IMPORT = "git fetch session80.bundle session80:session80 && git checkout ccdr-derivation-audit && git merge --ff-only session80 && git push origin ccdr-derivation-audit"
write(ROOT / "SESSION80_HANDOFF.md", ["# Session 80 handoff", "", head, "", verline, "", "- Next task pointer: **T4831**. " + nextl,
    "- Commits: S80-PREREG `%s` (merge of live `%s` with the Session 79 tip `%s`; prompt, AUTHOR_DECISIONS_S80.json, PR-SELP-1, PR-NATSRC-1, PR-DSTRAT-1, PR-FAM-80, PR-PROJ-80, PR-GATE-15, ledger, tree reconciliation, hygiene; no code); S80-RESULTS and S80-VERIFY on top." % (PREREG[:8], BASE[:8], S79TIP[:8]),
    "- Primary delivery: `session80.bundle` = `%s..session80` plus ref `session79` (%s). Import: `%s`." % (BASE[:8], S79TIP[:8], IMPORT),
    "- Fallback: small source ZIP (git archive of the final tree without .git and docs/audit evidence) + full tar.xz + patch.txt; after upload run `python3 tools/session80/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .` (see `docs/audit/UPLOAD_CHECKLIST.md`).",
    "- Adoption states unchanged; new EXT nodes (adoption NONE): " + ", ".join(sorted(short(n["id"]) for n in s80 if n["kind"] == "EXT")) + ".",
    "- Full suite: NOT_RUN_RESOURCE_LIMIT (`mvn -o -f groupimp/pom.xml test` not run). " + CI,
    "- Verifier: `python3 tools/session80/verify_session80.py --bundle session80.bundle`.", "- Upload hygiene: `cp tools/hooks/pre-commit .git/hooks/ && chmod +x .git/hooks/pre-commit`; never re-add `pax_global_header`."])

# ------------------------------------------------------------------------------------------------ PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION80 STRUCT STATUS (generated by tools/session80/write_session80.py; do not edit) -->"; END = "<!-- END SESSION80 STRUCT STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old_s = f.read_text()
    rs = [r for r in recs if r["path"] == p]
    if p in ACTIVE: body = struct_md(p) + ["", "Comparator gate: author %s, all extensions %s." % (CG["states"]["author"][p]["outcome"], CG["states"]["all_extensions"][p]["outcome"])]
    else: body = ["Frozen path: STRUCT unchanged from Session 71; Session 80 adds no node on this path. Comparator gate: author %s, all extensions %s." % (CG["states"]["author"][p]["outcome"], CG["states"]["all_extensions"][p]["outcome"])]
    Lp = [BEG, "", "## Session 80 — STRUCT80 gate v15 (T4661–T4830; input %s; structural mode)" % BASE[:8], ""] + body + ["",
          ("Session 80 tasks with this primary path: " + ", ".join("%s %s" % (r["task"], r["verdict"] + ("[" + r["sublabel"] + "]" if r.get("sublabel") else "")) for r in rs)) if rs else "No Session 80 task has this primary path.", "", END]
    blk = "\n".join(Lp)
    f.write_text(re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old_s, flags=re.S) if BEG in old_s else old_s.rstrip() + "\n\n" + blk + "\n")

# ------------------------------------------------------------------------------------------------ CURRENT headlines and status JSON
def replace_current(path, title):
    f = ROOT / path; s = f.read_text()
    if "Session 80 CURRENT" in s:
        s = re.sub(r"\*\*Session 80 CURRENT.*?\n", lambda m: head + "\n", s, count=1); s = re.sub(r"\*\*Verification:\*\* compile .*?verify_session80.*?\n", lambda m: verline + "\n", s, count=1); f.write_text(s); return
    s = s.replace("## Session 79 CURRENT", "## Session 79 (historical)", 1).replace("**Session 79 CURRENT", "**Session 79 (historical)", 1)
    m = re.search(r"\n## Session 79 \(historical\)", s)
    blk = "\n## %s\n\n%s\n\n%s\n\n**%s**\n\n" % (title, head, verline, nextl)
    f.write_text(s[:m.start()] + blk + s[m.start() + 1:] if m else s.rstrip() + "\n" + blk)
replace_current("CCDR_MASTER_CHECKPOINT.md", "Session 80 CURRENT — T4661–T4830 on f34352b9 + bb9e8c57, %s (structural mode, gate v15: D-STRAT, Σ_SM, selection irreducibility, sector-wise family schema, projector theory)" % DATE)
replace_current("SM_DERIVATION_PROGRESS.md", "Session 80 CURRENT — T4661–T4830 on f34352b9 + bb9e8c57, %s" % DATE)
rd = ROOT / "README.md"; s = rd.read_text()
if "Session 80 CURRENT" in s: s = re.sub(r"> \*\*Session 80 CURRENT.*?\n", lambda m: "> " + head + "\n", s, count=1)
elif "> **Session 79 CURRENT" in s: s = s.replace("> **Session 79 CURRENT", "> " + head + "\n\n> **Session 79 (historical)", 1)
else: s = s.rstrip() + "\n\n> " + head + "\n"
rd.write_text(s)
sj = ROOT / "SM_DERIVATION_STATUS.json"; S = json.loads(sj.read_text())
S.update({"current_phase": "SESSION80_T4661_PLUS_ON_f34352b9_STRUCTURAL_STRATIFICATION", "current_path": "P7 D-STRAT, Sigma_SM, selection irreducibility, sector-wise family schema, mass bilinears, projector theory",
          "current_task_id": "T4661-T4830 (Session 80 complete)", "current_task_status": "SM NOT_DERIVED; D-AX / D1 not reached; D-AX-1F / D1-1F CONDITIONAL on A3 (TARGET_SHAPED); Sigma_SM multiple; %d/54 N-gates" % GA[0],
          "last_completed_action_id": "Session80 (T4661-T4830); no physical promotion", "last_source_change": "+%d operations (%d); Session80 Strata/Selection/Family/Collapse/Export/Premises/TypedGraph/StructGate" % (len(NEW_OPS), len(cat)),
          "last_successful_test": focused, "next_task_id": "T4831", "current_input_head": BASE})
S["session80"] = {"struct80": {p: {c: ST[p]["GATE"][c] for c in COLS} for p in ACTIVE}, "comparator_gate": {s_: {p: v[p]["outcome"] for p in ACTIVE} for s_, v in CG["states"].items()},
                  "n_gates_author": GA, "n_gates_all_extensions": GX, "n_gates_same_as_v14": gate_same_v14, "verification": VERI, "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT",
                  "verdict_counts": dict(SC), "path_counts": dict(PC_), "preregistration_commit": PREREG, "mode": "STRUCTURAL (AD-13)", "d_ax": "NOT_REACHED", "d_ax_1f": "CONDITIONAL_ON_A3",
                  "d_strat": "SCOPED (pure + torus-stable + generic moduli); special remainder OPEN", "sigma_sm": "SM-b (multiple)"}
sj.write_text(json.dumps(S, indent=2, ensure_ascii=False) + "\n")

# ------------------------------------------------------------------------------------------------ evidence bundle, verification summary
def evf(p): q = ROOT / p; return {"path": p, "sha256": sha(q), "bytes": q.stat().st_size} if q.exists() else {"path": p, "missing": True}
EVL = ["docs/audit/evidence/session80/" + n for n in ("compile_official.log.txt", "compile_official.meta", "focused_maven.log.txt", "focused_maven.meta", "typed_graph_export.meta",
                                                       "check_independent80.json", "OPS_ROWS_S80.json", "NATSRC_EVALUATION.json", "TREE_RECONCILIATION_S79.md")]
PRE = sorted(str(p.relative_to(ROOT)) for p in (EV / "preregistration").glob("*"))
dump(AUD / "TASK4661_PLUS_EVIDENCE_BUNDLE.json", {"session": 80, "evidence": [evf(p) for p in EVL], "preregistration_files": [evf(p) for p in PRE + ["docs/audit/PR-SELP-1.md", "docs/audit/PR-NATSRC-1.md"]],
    "preregistration_ledger": evf("docs/audit/TASK4661_PLUS_PREREGISTRATION_LEDGER.json"), "erratum": evf("docs/audit/ER-DSTRAT-1a.md"),
    "comparator_isolation": "verify_session80 comparator check: the SM comparator is read only by Session71StructGate; Session 80 sources contain no SM literal",
    "development_runs_disclosed": "the Session 80 test and check_independent80.py were exercised during development with outputs in /tmp; only the official runs are committed"})
dump(AUD / "TASK4661_PLUS_VERIFICATION_SUMMARY.json", {"session": 80, "compile_official": dict(cm, log="docs/audit/evidence/session80/compile_official.log.txt"),
    "focused_maven": dict(fm, log="docs/audit/evidence/session80/focused_maven.log.txt"), "typed_graph_export": tm, "independent_python": {"tool": "tools/session80/check_independent80.py", "result": ind},
    "verifier": {"command": "python3 tools/session80/verify_session80.py --bundle session80.bundle", "result": verify}, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "ci": CI,
    "catalogue": {"operations": len(cat), "new_operations": NEW_OPS}, "n_gates": {"author": GA, "all_extensions": GX, "same_as_v14": gate_same_v14}})
print("wrote Session 80 documents; verdicts", dict(SC), "; paths", dict(PC_), "; classes", dict(pc_counts), "; sigma types", sigma_types, "; N-gates", GA, GX, gate_same_v14, "; verify:", verify)
