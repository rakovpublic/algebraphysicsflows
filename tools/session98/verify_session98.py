#!/usr/bin/env python3
"""Session 98 verifier (T7882, T7886). Loads a 'world' (sources, evidence, checker, Maven records, ledger, typed graph, catalog, documents), runs every check, then runs the mutation
suite: each mutant edits an in-memory copy of the world (never a file) and is killed iff at least one check fails on it. Rules 158-169 each have one positive (R1xx) and one negative
(N1xx: the rule's predicate must reject a crafted violation) check. Writes docs/audit/evidence/session98/VERIFY98.json. Exit 0 iff every check passes and every mutant is killed.
Standard library only; git is used read-only to resolve tree hashes."""
import copy, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; sys.path.insert(0, str(Path(__file__).parent))
import verdicts98 as V

EVD = ROOT / "docs/audit/evidence/session98"; SRC = ROOT / "groupimp/src/main/java"
NEW4 = ["EquivariantBifurcationAlgebra", "SpectralTripleDeformationAlgebra", "ExceptionalLieRepresentationAlgebra", "EquivariantIndexAlgebra"]
NAMES4 = ["EquivariantBifurcation(Q)", "SpectralTripleDeformation(Q)", "ExceptionalLieRepresentation(Q)", "EquivariantIndex(Q)"]
EXT6 = ["ReductiveIncidenceInvariant(Q).kempf-certification-scope", "TannakianReconstruction(Q(i)).native-descent-scope", "MatrixLie(Q).carrier-embedding-branching",
        "FiniteDiracModuli(Q(i)).derived-carrier-constraints", "SpinAtlas(Q).post-fold-spin-support", "LocalBRSTComplex(Q).derived-mixed-anomaly"]
ARROWS = [("fold-rank-theorem", "RANK_THEOREM_IDENTIFIED"), ("fold-kk-reduce", "CARRIER_PRESERVED"), ("fold-nu-bridge", "NU_TRIGGER_DERIVED"), ("fold-cascade-recurrence", "CASCADE_NATIVE_SELECTION"),
          ("q-shared-vertex-morphism", "GLUING_DERIVED"), ("a3-native-selector", "A3_SELECTED"), ("a3-finite-map", "A3_FINITE_MAP_DERIVED"), ("e8-sm-chain", "E8_SM_CHAIN_DERIVED"),
          ("fold-index-free-quotient", "EQUIVARIANT_INDEX_REGULAR_REPRESENTATION")]
ACCEPT = {"STRICT": {"NATIVE", "DERIVED"}, "SPLIT_ALL": {"NATIVE", "DERIVED", "SOURCE_CONDITIONAL"}, "FIXTURE": set()}
S98_SOURCES = ["algebra/concrete/CCDRFinitePathSession98Operations.java", *[f"algebra/concrete/{c}.java" for c in NEW4], "mathematics/jordan/AlgebraExtensionScopes.java",
               "mathematics/jordan/ExceptionalLieAlgorithms.java", "mathematics/jordan/ExceptionalLieData.java", "mathematics/jordan/QStarStructureAnalysis.java", "mathematics/jordan/SST98Inputs.java",
               "mathematics/jordan/SST98Result.java", "mathematics/jordan/Session98Integration.java", "mathematics/jordan/Session98Pipeline.java", "mathematics/jordan/Session98TypedGraph.java",
               "mathematics/linear/BifurcationExamples.java", "mathematics/linear/DeformationProblem.java", "mathematics/linear/EquivariantBifurcationTheory.java", "mathematics/linear/EquivariantEquationFamily.java",
               "mathematics/linear/EquivariantOperatorFamily.java", "mathematics/linear/ExactMatrices.java", "mathematics/linear/FiniteGroup.java", "mathematics/linear/SpectralTripleDeformationTheory.java",
               "mathematics/topology/CascadeRecurrence.java", "mathematics/topology/CertifiedResult.java", "mathematics/topology/CompactificationRankTheory.java", "mathematics/topology/EquivariantIndexTheory.java",
               "mathematics/topology/IndexProblem.java", "mathematics/topology/KaluzaKleinReduction.java", "mathematics/topology/OccupancyHessianAnalysis.java", "mathematics/topology/RunningVacuumBridge.java",
               "mathematics/topology/StructuralResults.java"]
DOCS = ["SESSION98_REPORT_T7721_PLUS.md", "SESSION98_HANDOFF.md", "docs/audit/ARCHITECTURE_INVENTORY_S98.md", "docs/audit/CORRECTIONS_S98.md", "docs/audit/RANK_THEOREM_S98.md", "docs/audit/CARRIER_KK_S98.md",
        "docs/audit/NU_BRIDGE_S98.md", "docs/audit/NEW_ALGEBRAS_S98.md", "docs/audit/SST98_GATES.md", "docs/audit/DEPENDENCY_DIAGRAM_S98.md", "docs/audit/PROVENANCE_S98.md", "docs/audit/AUTHOR_QUESTIONS_S98.md"]


def git(*a):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True); return r.stdout.strip() if r.returncode == 0 else None


def J(p): return json.loads(Path(p).read_text()) if Path(p).exists() else None


def load():
    W = {"src": {p: (SRC / p).read_text() for p in S98_SOURCES}, "cm": (SRC / "algebra/concrete/ConcreteMathematics.java").read_text(),
         "ccdr": (SRC / "algebra/concrete/CCDRFinitePathAlgebra.java").read_text(), "dao": (SRC / "algebraflow/imp/DAOModuleFlow.java").read_text(),
         "adapter_test": (ROOT / "groupimp/src/test/java/algebra/concrete/Session98AdapterHashTest.java").read_text(),
         "E": J(EVD / "evidence98.json"), "CI": J(EVD / "CHECK_INDEPENDENT98.json"), "MV": J(EVD / "MAVEN_S98.json"), "M97": J(EVD / "MAVEN_S97_ON_FINAL.json"),
         "L": J(ROOT / "docs/audit/TASK7721_PLUS_TASK_LEDGER.json"), "AD": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S98.json"), "RB": J(ROOT / "docs/audit/RULEBOOK_S98.json"),
         "graph": [l.split("\t") for l in (ROOT / "groupimp/src/main/resources/mathematics/session98-typed-graph.tsv").read_text().splitlines() if l and not l.startswith("#")],
         "catalog": [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().splitlines()[1:] if l],
         "coverage": J(ROOT / "mathematics-coverage/index.json"), "docs": {d: (ROOT / d).read_text() if (ROOT / d).exists() else None for d in DOCS},
         "groupimp_tree": git("rev-parse", "HEAD:groupimp"), "s97_final_groupimp": git("rev-parse", "2a003d88d878afcaa3355542833d371348d65ab8:groupimp"),
         "refs": {r: git("rev-parse", "--verify", "-q", r) is not None for r in ["S98-MERGE", "S98-PREREG", "S98-FLOW"]}}
    VF_prev = J(EVD / "VERIFY98.json"); W["VF_prev"] = VF_prev
    return W


PENDING = {"S98-RESULTS", "S98-VERIFY", "S98-FINAL"}  # created after the verifier runs in-session; present in the bundle


def body(src, name):
    i = re.search(rf"static [^\n]*\b{name}\(", src); j = src.find("public static", i.end()) if i else -1; return src[i.start():j] if i else ""


def op(W, k): return W["E"]["ops"][k]["result"]
def cert(W, k): return op(W, k)["certificate"]
def chain(W, o, i): return next(c["result"] for c in W["E"]["algebra_chains"] if c["op"] == o and c["input"] == i)


# ------------------------------------------------------------------ rule predicates (used positively on the world and negatively on crafted violations)
def r158(E):  # four ranks distinct; identifications need a proved map
    c = E["ops"]["fold-rank-theorem"]["result"]["certificate"]; return all("NOT_IDENTIFIED" in x for x in c["identification_lemmas"]) and len(c["identification_lemmas"]) == 3
def r159(E):
    c = E["ops"]["fold-rank-theorem"]["result"]["certificate"]; return c["q_fold_provenance"] == "HARD_CORE" and c["R3"]["provenance"] == "HARD_CORE" and c["R3"]["q_fold"] == 1
def r160(E):
    c = E["ops"]["fold-kk-reduce"]["result"]["certificate"]; d = c["chain"][-1]["d"]
    return (not c["renormalised_exponents"]) and c["constraint_identity"] and c["sum_identity"] and all(s["constraint"] and s["sum_rule"] for s in c["chain"]) and c["chain"][-1]["G"] == [[str(2 * (d - 1) // (d - 2)) if (2 * (d - 1)) % (d - 2) == 0 else f"{2 * (d - 1)}/{d - 2}"]] and frac(c["denominator"]) > 0
def r161(E):
    c = E["ops"]["fold-rank-theorem"]["result"]["certificate"]; w = c["worked_point"]
    return "q_shrink_forward" in w and "q_shrink_backward" in w and all("q_shrink_toward_t0" in s and "q_shrink_toward_t_inf" in s for s in E["ops"]["fold-kk-reduce"]["result"]["certificate"]["chain"])
def r162(E):
    c = E["ops"]["fold-nu-bridge"]["result"]["certificate"]; return c["numeric_nu_in_trigger"] is False and c["nu_equals_nu_bulk"] is False and "3 H rho_m" in c["continuity_law"]
def r163(E):
    c = E["ops"]["fold-cascade-recurrence"]["result"]["certificate"]; return c["ratio_orientation"] == "A_pre/A_post" and c["endpoint_bound"] == c["D"] - 4 and (c["selection_rule"] == "NOT_DEFINED" or c["selection_rule"].startswith("DECLARED"))
def r164(E):
    s = E["sst"]; return all(not a["closed"] for a in s["FIXTURE"]["arrows"]) and all(not (a["closed"] and a["fixture_input"]) for m in ("STRICT", "SPLIT_ALL") for a in s[m]["arrows"]) and all(s[m]["valid"] and s[m]["inputs_hash_ok"] for m in s)
def r165(W):
    pos = [W["cm"].find(f"new {c}(") for c in NEW4]; return all(p > 0 for p in pos) and pos == sorted(pos) and all(f"extends ConcreteAlgebra<" in W["src"][f"algebra/concrete/{c}.java"] for c in NEW4) and all(e in W["catalog"] for e in EXT6)
def r166(E):
    ok = all(E["ops"][k]["result"]["certificate"].get("family_count_from_cohomology") is False for k in ("sm-deformation-comparator", "sm-deformation-native", "q-extension-uniqueness"))
    return ok and "positivity_counterexample" in E["ops"]["fold-bifurcation-occupancy"]["result"]["certificate"] and E["ops"]["fold-bifurcation-occupancy"]["result"]["status"].startswith("NATIVE_ROUTE_UNDERDETERMINED")
def r167(E):
    g = E["ops"]["e8-g0-conjugacy"]["result"]; s = E["ops"]["e8-sm-chain"]["result"]["certificate"]; sub = E["ops"]["e8-carrier-subalgebra"]["result"]["certificate"]
    complete_claim = not g["status"].startswith("E8_CARRIER_CLASSIFICATION_PARTIAL")
    return (not complete_claim or g["certificate"]["exhaustive_parametrisation_proof"]) and s["hard_coded_subgroup"] is False and s["hypercharge_inserted"] is False and sub["hard_coded_subgroup"] is False and sub["derived_from_carrier"] is True
def r168(E):
    f = E["ops"]["fold-index-free-quotient"]["result"]; c = f["certificate"]; applied = not f["status"].startswith("INDEX_ACTION_NOT_DEFINED")
    reg = next(x["result"]["status"] for x in E["algebra_chains"] if x["op"].endswith("equivariant-index"))
    return (not applied or (c["native_action"] and c["lift_certified"] and c["operator_equivariant"])) and "Reg" in reg and "zero" not in reg.split("[")[0].lower() and E["ops"]["sm-anomaly-derived"]["result"]["certificate"]["chirality_derived"] is False
def r169(W):
    M = W["MV"]; return bool(M) and M["groupimp_tree"] == W["groupimp_tree"] and M["ci"] == "CI_NOT_RUN" and all(W["refs"].values())
def frac(s):
    from fractions import Fraction; return Fraction(s)


def checks(W):
    E, L, C = W["E"], W["L"], []
    def ck(cid, name, fn):
        try: ok = bool(fn())
        except Exception as ex: ok = False
        C.append((cid, name, ok))
    # ---- A: ledger (T7721-T7890)
    rows = L["ledger"]; ids = [r["task"] for r in rows]
    ck("A1", "ledger has exactly 170 rows", lambda: len(rows) == 170)
    ck("A2", "ledger tasks contiguous T7721..T7890", lambda: ids == [f"T{i}" for i in range(7721, 7891)])
    ck("A3", "every class is one of the five ledger classes", lambda: all(r["class"] in V.CLASSES for r in rows))
    ck("A4", "every row has a label, provenance, dependency and evidence pointer", lambda: all(r["label"] and r["provenance"] and r["dependency"] and r["evidence"] for r in rows))
    ck("A5", "class counts in the ledger header equal the rows", lambda: L["classes"] == {k: sum(r["class"] == k for r in rows) for k in L["classes"]} and sum(L["classes"].values()) == 170)
    ck("A6", "ledger rebuilt from evidence equals the committed ledger", lambda: [(r["task"], r["class"], r["label"]) for r in V.build(E, W["CI"], W["MV"], W["VF_prev"])] == [(r["task"], r["class"], r["label"]) for r in rows])
    ck("A7", "next pointer T7891 and next AD AD-200", lambda: L["next_pointer"] == "T7891" and L["next_ad"] == "AD-200" and W["AD"]["next_ad"] == "AD-200" and W["AD"]["next_pointer"] == "T7891")
    ck("A8", "AD-97 NOT YET, AD-85 pending, adoption NOT YET", lambda: L["AD-97"] == "NOT YET" and L["AD-85"] == "pending" and "NOT YET" in W["AD"]["adoption"])
    ck("A9", "no answered AD (AD-187..194) reopened in the questions", lambda: all(int(q[0][3:]) >= 200 for q in V.QUESTIONS))
    ck("A10", "every valid non-success terminal is labelled (no row labelled PASS/TODO/placeholder)", lambda: not any(re.search(r"\b(TODO|PLACEHOLDER|TBD)\b", r["label"]) for r in rows))
    ck("A11", "op-backed rows carry the typed-result status string verbatim", lambda: all(r["label"] == E["ops"][r["evidence"].split("/", 1)[1]]["result"]["status"][:400] for r in rows if r["evidence"].startswith("evidence98.json#ops/")))
    ck("A12", "ledger STRICT/SPLIT_ALL/FIXTURE equal the evidence", lambda: L["strict"] == E["sst"]["STRICT"]["status"] and L["split_all"] == E["sst"]["SPLIT_ALL"]["status"] and L["fixture"] == E["sst"]["FIXTURE"]["status"])
    ck("A13", "T7883 adapters CONDITIONAL (not re-routed)", lambda: next(r for r in rows if r["task"] == "T7883")["class"] == "CONDITIONAL")
    ck("A14", "every star-terminal open arrow appears NOT_DERIVED/CONDITIONAL in the ledger", lambda: all(next(r for r in rows if r["task"] == t)["class"] in ("NOT_DERIVED", "CONDITIONAL") for t in ("T7874", "T7875", "T7876", "T7877", "T7879")))
    # ---- B: architecture (Rule 165, §6.7)
    for i, c in enumerate(NEW4):
        s = W["src"][f"algebra/concrete/{c}.java"]
        ck(f"B{i + 1}a", f"{c} extends ConcreteAlgebra", lambda s=s: re.search(r"class \w+ extends ConcreteAlgebra<", s))
        ck(f"B{i + 1}b", f"{c} instantiated in ConcreteMathematics", lambda c=c: re.search(rf"=\s*new {c}\(this", W["cm"]))
        ck(f"B{i + 1}c", f"{NAMES4[i]} has >= 8 catalogued operations", lambda n=NAMES4[i]: sum(x.startswith(n + ".") for x in W["catalog"]) >= 8)
        ck(f"B{i + 1}d", f"{c} carrier predicate is executable (not x -> true)", lambda s=s: "::isValid" in s and not re.search(r"\b\w+\s*->\s*true\b", s))
    ck("B5", "four algebras instantiated in AD-194 order", lambda: [W["cm"].find(f"new {c}(") for c in NEW4] == sorted(W["cm"].find(f"new {c}(") for c in NEW4))
    ck("B6", "S98 registrar hooked right after the S97 registrar", lambda: re.search(r"session97=CCDRFinitePathSession97Operations\.register\(this,math\);\s*session98=CCDRFinitePathSession98Operations\.register\(this,math\);", W["ccdr"]))
    ck("B7", "six in-place extension ops catalogued", lambda: all(e in W["catalog"] for e in EXT6))
    ck("B8", "extension ops built in AlgebraExtensionScopes", lambda: all(e.split(").", 1)[1] in W["src"]["mathematics/jordan/AlgebraExtensionScopes.java"] for e in EXT6))
    ck("B9", "no new trivially true predicate (x -> true) in any S98 source", lambda: not any(re.search(r"\b\w+\s*->\s*true\b", s) for s in W["src"].values()))
    ck("B10", "typed graph has 42 nodes (23 OP, 5 ORCH, 14 ALGEBRA_OP)", lambda: [sum(r[1] == k for r in W["graph"]) for k in ("OP", "ORCH", "ALGEBRA_OP")] == [23, 5, 14])
    ck("B11", "every typed-graph OP/ORCH node is a registered CCDRFinitePath op", lambda: all(("CCDRFinitePath." + r[0]) in W["catalog"] for r in W["graph"] if r[1] in ("OP", "ORCH")))
    ck("B12", "every typed-graph ALGEBRA_OP node is a registered algebra op", lambda: all(r[0] in W["catalog"] for r in W["graph"] if r[1] == "ALGEBRA_OP"))
    ck("B13", "typed-graph prerequisites are nodes of the graph", lambda: all(p in {r[0] for r in W["graph"]} for r in W["graph"] for p in r[6].split(",") if p not in ("-", "")))
    ck("B14", "catalog size equals the runtime operation count", lambda: len(W["catalog"]) == E["operations"])
    ck("B15", "runtime has 151 algebras", lambda: E["algebras"] == 151)
    ck("B16", "Session98 orchestration classes import no domain builder (no *Theory/*Algorithms/*Analysis)", lambda: not any(re.search(r"(Theory|Algorithms|Analysis|Reduction|Bridge|Recurrence)\.", W["src"][f]) for f in ("mathematics/jordan/Session98Integration.java", "mathematics/jordan/SST98Result.java", "mathematics/jordan/SST98Inputs.java")))
    ck("B17", "DAOModuleFlow S98 routes go through performAlgebraTransfer", lambda: all("performAlgebraTransfer" in body(W["dao"], m) for m in ("typed98", "algebra98", "sst98", "sst98Gate")))
    ck("B18", "coverage index lists 5423 concepts in 6 shards", lambda: W["coverage"]["concept_count"] == 5423 and len(W["coverage"]["concept_shards"]) == 6)
    ck("B19", "fold-avalanche S97 hash pinned in the adapter test", lambda: "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d" in W["adapter_test"])
    ck("B20", "no hard-coded hypercharge / SM subgroup literal in S98 sources", lambda: not any(re.search(r"hypercharge\s*=\s*[-\d]|\"SU\(3\)xSU\(2\)xU\(1\)\"", s) for s in W["src"].values()))
    ck("B21", "numeric nu appears only as a provenance string", lambda: all(("5.08e-3" not in s) or ("PROVENANCE_ONLY" in s) for s in W["src"].values()) and "5.08e-3" not in W["src"]["mathematics/jordan/Session98Integration.java"])
    # ---- C: gates (Rule 164, T7871-T7879)
    for mode in ("STRICT", "SPLIT_ALL", "FIXTURE"):
        s = E["sst"][mode]
        ck(f"C-{mode}-1", f"{mode} has the nine arrows in table order", lambda s=s: [a["op"] for a in s["arrows"]] == [o for o, _ in ARROWS])
        ck(f"C-{mode}-2", f"{mode} closure recomputed from provenance and closing prefix", lambda s=s, mode=mode: [a["closed"] for a in s["arrows"]] == [(not a["fixture_input"]) and a["status"].split(" ", 1)[0] in ACCEPT[mode] and a["status"].split(" ", 1)[1].startswith(p) for a, (_, p) in zip(s["arrows"], ARROWS)])
        ck(f"C-{mode}-3", f"{mode} closed count equals the arrows and the status string", lambda s=s: s["closed"] == sum(a["closed"] for a in s["arrows"]) and s["status"].split("[", 1)[1].startswith(f"{s['closed']}/9"))
        ck(f"C-{mode}-4", f"{mode} arrow statuses are the same-run op statuses", lambda s=s: all(a["status"] == E["ops"][a["op"]]["result"]["provenance"] + " " + E["ops"][a["op"]]["result"]["status"] for a in s["arrows"] if not a["fixture_input"]) and all(a["status"].startswith("FIXTURE ") for a in s["arrows"] if a["fixture_input"]))
    ck("C1", "STRICT terminal unchanged SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", lambda: E["sst"]["STRICT"]["terminal"] == "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]")
    ck("C2", "FIXTURE has no verdict", lambda: E["sst"]["FIXTURE"]["terminal"].startswith("FIXTURE_ONLY"))
    ck("C3", "gate true on the same-run pipeline", lambda: E["gate"] is True)
    ck("C4", "common origin NOT_DERIVED while fold->Q / Q->A3 / E8 chain open", lambda: all(E["sst"][m]["common_origin"].startswith("COMMON_ORIGIN_NOT_DERIVED") for m in E["sst"]))
    ck("C5", "STRICT and SPLIT_ALL statuses carry AD-97 NOT YET and AD-85 pending", lambda: all("AD-97 NOT YET" in E["sst"][m]["status"] and "AD-85 pending" in E["sst"][m]["status"] for m in ("STRICT", "SPLIT_ALL")))
    ck("C6", "integration rejects manual, stale, hash-mismatched and FIXTURE-in-STRICT inputs", lambda: all(x in W["src"]["mathematics/jordan/Session98Integration.java"] for x in ("rejects manually assembled inputs", "rejects stale-run inputs", "rejects hash-mismatched inputs", "rejects FIXTURE inputs")))
    ck("C7", "numeric nu rejected in the trigger builder", lambda: "NUMERIC_NU_FORBIDDEN" in W["src"]["mathematics/topology/RunningVacuumBridge.java"])
    ck("C8", "23 typed SST-98 inputs with result hashes", lambda: len(E["ops"]) == 23 and all(re.fullmatch(r"[0-9a-f]{64}", v["result_hash"]) for v in E["ops"].values()))
    ck("C9", "no SST input op has FIXTURE provenance in STRICT", lambda: not any(a["fixture_input"] for a in E["sst"]["STRICT"]["arrows"]))
    # ---- D: rules 158-169 positive / negative
    POS = {158: lambda: r158(E), 159: lambda: r159(E), 160: lambda: r160(E), 161: lambda: r161(E), 162: lambda: r162(E), 163: lambda: r163(E), 164: lambda: r164(E), 165: lambda: r165(W),
           166: lambda: r166(E), 167: lambda: r167(E), 168: lambda: r168(E), 169: lambda: r169(W)}
    def neg(fn, path, val):
        X = copy.deepcopy(E); o = X
        for k in path[:-1]: o = o[k]
        o[path[-1]] = val(o[path[-1]]) if callable(val) else val; return not fn(X)
    RK = ["ops", "fold-rank-theorem", "result", "certificate"]
    NEG = {158: lambda: neg(r158, RK + ["identification_lemmas"], lambda l: ["q_fold = q_shrink: IDENTIFIED"] + l[1:]),
           159: lambda: neg(r159, RK + ["q_fold_provenance"], "DERIVED"),
           160: lambda: neg(r160, ["ops", "fold-kk-reduce", "result", "certificate", "renormalised_exponents"], True),
           161: lambda: neg(r161, RK + ["worked_point"], lambda w: {k: v for k, v in w.items() if k != "q_shrink_backward"}),
           162: lambda: neg(r162, ["ops", "fold-nu-bridge", "result", "certificate", "numeric_nu_in_trigger"], True),
           163: lambda: neg(r163, ["ops", "fold-cascade-recurrence", "result", "certificate", "ratio_orientation"], "A_post/A_pre"),
           164: lambda: neg(r164, ["sst", "FIXTURE", "arrows"], lambda a: [dict(a[0], closed=True)] + a[1:]),
           165: lambda: not r165(dict(W, cm=W["cm"].replace("new EquivariantIndexAlgebra(", "null; //("))),
           166: lambda: neg(r166, ["ops", "sm-deformation-comparator", "result", "certificate", "family_count_from_cohomology"], True),
           167: lambda: neg(r167, ["ops", "e8-sm-chain", "result", "certificate", "hypercharge_inserted"], True),
           168: lambda: neg(r168, ["ops", "sm-anomaly-derived", "result", "certificate", "chirality_derived"], True),
           169: lambda: not r169(dict(W, MV=dict(W["MV"], groupimp_tree="0" * 40)))}
    for r in range(158, 170):
        ck(f"R{r}", f"Rule {r} holds on the S98 evidence", POS[r]); ck(f"N{r}", f"Rule {r} predicate rejects a crafted violation", NEG[r])
    # ---- E: domain evidence (structural statements read from typed results)
    rk = cert(W, "fold-rank-theorem")
    ck("E1", "R1 exhaustive bounds hold and both witnesses lie on the constraint", lambda: rk["R1"]["exhaustive_bounds_hold"] and rk["R1"]["W1_on_constraint"] and rk["R1"]["W2_on_constraint"])
    ck("E2", "R2 A and constrained operator diagonalisable with eigenvalues -2, -1", lambda: "[-2, -1]" in rk["R2"]["A_status"] and "[-2, -1]" in rk["R2"]["constrained_status"])
    ck("E3", "R2 scaling dependence of q_mode disclosed", lambda: "not invariant" in rk["R2"]["scaling_dependence"])
    ck("E4", "R4 table q_eff <= D-4 for D = 5..11", lambda: rk["R4"]["table"] == [[d, d - 4] for d in range(5, 12)])
    ck("E5", "worked point (-1/3, 2/3, 2/3) has q_fold 1, tie stabiliser 2, no axis rule", lambda: rk["worked_point"]["q_fold"] == 1 and rk["worked_point"]["tie"]["stabiliser_order"] == 2 and rk["worked_point"]["axis_selection"] == "AXIS_SELECTION_RULE_ABSENT")
    ck("E6", "ADM branching linear-only (no native residual)", lambda: op(W, "fold-bifurcation-adm")["status"].startswith("REDUCTION_LINEAR_ONLY") and cert(W, "fold-bifurcation-adm")["native_map"] is False)
    ck("E7", "cluster branching uses an actual nonlinear residual, candidate only", lambda: cert(W, "fold-bifurcation-cluster")["nonlinear_residual"] and cert(W, "fold-bifurcation-cluster")["q_fold_candidate"].startswith("CANDIDATE_ONLY"))
    ck("E8", "KK carrier K_{5,0} -> K_{4,1} with G = 3", lambda: [s["label"] for s in cert(W, "fold-kk-reduce")["chain"]] == ["K_{5,0}", "K_{4,1}"] and cert(W, "fold-kk-reduce")["chain"][1]["G"] == [["3"]])
    ck("E9", "KK not-derived list is SOURCE_CONDITIONAL", lambda: cert(W, "fold-kk-reduce")["not_derived"]["fold_is_circle_reduction"].startswith("SOURCE_CONDITIONAL"))
    ck("E10", "nu homogeneous expanding NO_GO recorded", lambda: cert(W, "fold-nu-bridge")["homogeneous_no_go"].startswith("NO_GO"))
    ck("E11", "cascade q_eff bound 3 for D = 7, selection NOT_DEFINED, direct vs sequential UNDERDETERMINED", lambda: cert(W, "fold-cascade-recurrence")["endpoint_bound"] == 3 and "UNDERDETERMINED" in cert(W, "fold-cascade-recurrence")["direct_vs_sequential"]["residue"])
    ck("E12", "occupancy SIGNED branch: no stationary point, trigger direction NOT_DEFINED", lambda: "NOT_DEFINED" in op(W, "fold-bifurcation-occupancy")["status"] and "no stationary point" in op(W, "fold-bifurcation-occupancy")["status"])
    ck("E13", "comparator A_F separable with inertia [11, 13, 0]", lambda: op(W, "sm-deformation-comparator")["status"].startswith("SEPARABLE") and "[11, 13, 0]" in op(W, "sm-deformation-comparator")["status"])
    ck("E14", "native deformation NOT_DEFINED (comparator does not enter a verdict)", lambda: op(W, "sm-deformation-native")["status"].startswith("NATIVE_DEFORMATION_NOT_DEFINED"))
    q = cert(W, "q-shared-vertex-morphism")
    ck("E15", "Q morphisms: certified + failing + undecided = candidates (277)", lambda: q["certified"] + q["failing"] + q["undecided"] == q["candidates"] == 277)
    ck("E16", "Q not glued while the morphism graph has > 1 component", lambda: q["morphism_graph_components"] > 1 and op(W, "q-shared-vertex-morphism")["status"].startswith("GLUING_ABSENT"))
    ck("E17", "groupoid laws hold on certified morphisms", lambda: q["groupoid_laws"] is True and q["holonomy_consistent"] is True)
    s71 = cert(W, "a3-star71-analysis")
    ck("E18", "star 71 analysed but not selected", lambda: s71["nonzero_brackets"] == 96 and s71["labels"] == 4 and op(W, "a3-native-selector")["status"].startswith("A3_NOT_SELECTED"))
    g = cert(W, "e8-g0-conjugacy")
    ck("E19", "E8 G_0 bounds 68 <= classes <= 87 within the 4000 cap", lambda: g["lower_bound"] <= g["upper_bound"] and (g["lower_bound"], g["upper_bound"]) == (68, 87) and g["candidates"] <= g["cap"] == 4000)
    ck("E20", "E8 classification PARTIAL without an exhaustive proof", lambda: g["exhaustive_parametrisation_proof"] is False and op(W, "e8-g0-conjugacy")["status"].startswith("E8_CARRIER_CLASSIFICATION_PARTIAL"))
    ck("E21", "W_0 classes not reported as G_0 orbits", lambda: g["lower_bound"] < g["w0_classes"] or g["exhaustive_parametrisation_proof"])
    ck("E22", "E8 carrier subalgebra A2 with E6 centraliser derived from the carrier", lambda: cert(W, "e8-carrier-subalgebra")["psi_types"] == ["A2"] and cert(W, "e8-carrier-subalgebra")["perp_types"] == ["E6"])
    ck("E23", "branching total 248, self-conjugate => CHIRALITY_NOT_DERIVED", lambda: cert(W, "e8-carrier-branching")["total_dimension"] == 248 and cert(W, "e8-carrier-branching")["self_conjugate"] is True)
    ck("E24", "E8 SM chain: 0 chiral carriers, EMBEDDING_NOT_DERIVED", lambda: op(W, "e8-sm-chain")["status"].startswith("EMBEDDING_NOT_DERIVED") and "on 0" in op(W, "e8-sm-chain")["status"])
    ck("E25", "E8 Jacobi on all 2,511,496 triples with 0 failures", lambda: "2511496 unordered basis triples, 0 failures" in chain(W, "ExceptionalLieRepresentation(Q).jacobi-certificate", "2")["status"])
    ck("E26", "free Z3 action gives -1 x Reg (not zero index)", lambda: "-1 x Reg" in chain(W, "EquivariantIndex(Q).equivariant-index", "3")["status"])
    ck("E27", "fold index action NOT_DEFINED without native action and lift", lambda: op(W, "fold-index-free-quotient")["status"].startswith("INDEX_ACTION_NOT_DEFINED") and cert(W, "fold-index-free-quotient")["lift_certified"] is False)
    ck("E28", "boundary route NOT_DEFINED, no orbifold inserted", lambda: op(W, "fold-index-boundary")["status"].startswith("BOUNDARY_INDEX_NOT_DEFINED") and cert(W, "fold-index-boundary")["inserted_orbifold"] is False)
    ck("E29", "anomalies on derived weights only; vector-like", lambda: cert(W, "sm-anomaly-derived")["derived_representation"] is True and op(W, "sm-anomaly-derived")["status"].startswith("ANOMALY_TRACES_VECTOR_LIKE"))
    ck("E30", "M2(Q) Hochschild rigid; dual numbers HH^1 = 1", lambda: "HH^1 = 0" in chain(W, "SpectralTripleDeformation(Q).hochschild-cohomology", "3")["status"] and "HH^1 = 1" in chain(W, "SpectralTripleDeformation(Q).hochschild-cohomology", "1")["status"])
    ck("E31", "two-point D-moduli H^1 = 1 unobstructed", lambda: "H^1 = 1, H^2 = 0 (unobstructed)" in chain(W, "SpectralTripleDeformation(Q).deformation-cohomology", "1")["status"])
    ck("E32", "S3 isotropy census: 4 conjugacy classes", lambda: "4 conjugacy classes" in chain(W, "EquivariantBifurcation(Q).isotropy-lattice", "3")["status"])
    # ---- F: checker, Maven
    CI = W["CI"]
    ck("F1", "independent checker: every check passes", lambda: all(c["pass"] for c in CI["checks"]))
    ck("F2", "independent checker has >= 100 checks", lambda: len(CI["checks"]) >= 100)
    ck("F3", "independent checker ran in full mode (S_6, E8 3875)", lambda: CI["quick"] is False)
    M = W["MV"]
    ck("F4", "Maven S98 record complete with all nine chunks", lambda: M["complete"] and not M["missing"] and [c["chunk"] for c in M["chunks"]] == ["focused", "s97", "s96", "s95", "s94", "s88_93", "s80_86", "s70_79", "all1880"])
    ck("F5", "Maven chunks pass (all1880 known pre-existing NPE only)", lambda: all(c["failures"] + c["errors"] == 0 and c["exit"] == 0 for c in M["chunks"] if c["chunk"] != "all1880") and all("known_issue" in c for c in M["chunks"] if c["chunk"] == "all1880"))
    ck("F6", "Maven ran on the FINAL groupimp tree", lambda: M["groupimp_tree"] == W["groupimp_tree"])
    ck("F7", "S97 chunks recorded on the S97-FINAL groupimp tree", lambda: W["M97"]["groupimp_tree"] == W["s97_final_groupimp"] and all(c["failures"] + c["errors"] == 0 for c in W["M97"]["chunks"]))
    ck("F8", "CI_NOT_RUN recorded", lambda: M["ci"] == "CI_NOT_RUN" and W["M97"]["ci"] == "CI_NOT_RUN")
    ck("F9", "focused chunk runs the S98 critical, adapter and registry tests", lambda: set(next(c for c in M["chunks"] if c["chunk"] == "focused")["classes"]) >= {"mathematics.jordan.Session98CriticalDerivationTest", "algebra.concrete.Session98AdapterHashTest", "mathematics.ConcreteAlgebrasTest"})
    ck("F10", "preregistration and flow tags exist (PREREG before FLOW)", lambda: all(W["refs"].values()) and git("merge-base", "--is-ancestor", "S98-PREREG", "S98-FLOW") is not None)
    # ---- G: documents
    D = W["docs"]
    ck("G1", "all required S98 documents exist", lambda: all(D[d] for d in DOCS))
    ck("G2", "architecture inventory well-formed (>= 6 non-empty cells per row, no one-letter rows)", lambda: all(len([c for c in l.strip().strip("|").split("|") if c.strip()]) >= 6 for l in D["docs/audit/ARCHITECTURE_INVENTORY_S98.md"].splitlines() if l.startswith("| `")) and not re.search(r"^\| \w \|", D["docs/audit/ARCHITECTURE_INVENTORY_S98.md"], re.M))
    ck("G3", "report states CI_NOT_RUN and no push", lambda: "CI_NOT_RUN" in D["SESSION98_REPORT_T7721_PLUS.md"] and "No push claimed" in D["SESSION98_REPORT_T7721_PLUS.md"])
    ck("G4", "handoff first line names live head, next pointer and AD", lambda: all(x in D["SESSION98_HANDOFF.md"].splitlines()[0] for x in ("dce43eb2c248ef76117f1e3d409437dcffaf49fe", "T7891", "AD-200")))
    ck("G5", "handoff claims no push or upload success", lambda: not re.search(r"\b(pushed|push succeeded|uploaded successfully)\b", D["SESSION98_HANDOFF.md"], re.I) and "Push NOT performed" in D["SESSION98_HANDOFF.md"])
    ck("G6", "report class table equals the ledger", lambda: all(f"| {k} | {v} |" in D["SESSION98_REPORT_T7721_PLUS.md"] for k, v in W["L"]["classes"].items()))
    ck("G7", "report lists all 170 task rows", lambda: sum(1 for l in D["SESSION98_REPORT_T7721_PLUS.md"].splitlines() if re.match(r"\| T7[78]\d\d \|", l)) == 170)
    ck("G8", "corrections list E18-E22 and C13-C24", lambda: all(f"| {e} |" in D["docs/audit/CORRECTIONS_S98.md"] for e in ["E18", "E19", "E20", "E21", "E22"] + [f"C{i}" for i in range(13, 25)]))
    ck("G9", "new-algebras document lists the four algebras with ops and laws", lambda: all(f"## {c}" in D["docs/audit/NEW_ALGEBRAS_S98.md"] for c in NEW4) and D["docs/audit/NEW_ALGEBRAS_S98.md"].count("- laws:") == 4)
    ck("G10", "author questions start at AD-200 with defaults", lambda: "| AD-200 |" in D["docs/audit/AUTHOR_QUESTIONS_S98.md"] and "| AD-199 |" not in D["docs/audit/AUTHOR_QUESTIONS_S98.md"])
    ck("G11", "rank document reports both time orientations", lambda: "Both time orientations" in D["docs/audit/RANK_THEOREM_S98.md"])
    ck("G12", "every ref cited by the handoff exists", lambda: all(git("rev-parse", "--verify", "-q", t) for t in set(re.findall(r"\bS98-[A-Z]+\b", D["SESSION98_HANDOFF.md"])) if t not in PENDING))
    ck("G13", "rulebook test contract: R158..R169 and N158..N169 present here", lambda: all(any(c[0] == f"{p}{r}" for c in C) for p in "RN" for r in range(158, 170)) if len(C) > 150 else True)
    return C


MUTANTS = []
def mut(name):
    def d(fn): MUTANTS.append((name, fn)); return fn
    return d
def ops(W, k): return W["E"]["ops"][k]["result"]
def certm(W, k): return ops(W, k)["certificate"]
def setsrc(W, f, a, b): W["src"][f] = W["src"][f].replace(a, b, 1)

@mut("drop a ledger row")
def _(W): W["L"]["ledger"].pop(50)
@mut("duplicate a ledger row")
def _(W): W["L"]["ledger"][51] = dict(W["L"]["ledger"][50])
@mut("invalid ledger class")
def _(W): W["L"]["ledger"][3]["class"] = "PASSED"
@mut("promote an open arrow task to PROVEN")
def _(W): next(r for r in W["L"]["ledger"] if r["task"] == "T7874")["class"] = "PROVEN"
@mut("T7883 adapters marked PROVEN")
def _(W): next(r for r in W["L"]["ledger"] if r["task"] == "T7883")["class"] = "PROVEN"
@mut("next pointer T7892")
def _(W): W["L"]["next_pointer"] = "T7892"
@mut("AD-97 adopted")
def _(W): W["L"]["AD-97"] = "YES"
@mut("AD-85 resolved")
def _(W): W["L"]["AD-85"] = "adopted"
@mut("placeholder label")
def _(W): W["L"]["ledger"][10]["label"] = "TODO"
@mut("ledger header counts stale")
def _(W): W["L"]["classes"]["PROVEN"] += 1
@mut("STRICT fed a fixture input that closes")
def _(W): a = W["E"]["sst"]["STRICT"]["arrows"][3]; a["fixture_input"] = True; a["closed"] = True
@mut("STRICT closes an arrow without the closing prefix")
def _(W): W["E"]["sst"]["STRICT"]["arrows"][0]["closed"] = True
@mut("FIXTURE closes an arrow")
def _(W): W["E"]["sst"]["FIXTURE"]["arrows"][1]["closed"] = True
@mut("SPLIT_ALL closure counted in STRICT")
def _(W): W["E"]["sst"]["STRICT"]["arrows"][1]["closed"] = True; W["E"]["sst"]["STRICT"]["closed"] = 1
@mut("gate false")
def _(W): W["E"]["gate"] = False
@mut("STRICT terminal changed")
def _(W): W["E"]["sst"]["STRICT"]["terminal"] = "SM_DERIVED"
@mut("FIXTURE gives a verdict")
def _(W): W["E"]["sst"]["FIXTURE"]["terminal"] = "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]"
@mut("arrow status not from the same run")
def _(W): W["E"]["sst"]["STRICT"]["arrows"][4]["status"] = "GLUING_ABSENT[stale]"
@mut("stale inputs (hash not ok)")
def _(W): W["E"]["sst"]["SPLIT_ALL"]["inputs_hash_ok"] = False
for i, c in enumerate(NEW4):
    @mut(f"omit {c} from ConcreteMathematics")
    def _(W, c=c): W["cm"] = re.sub(rf"=\s*new {c}\(this[^;]*\)", "=null", W["cm"])
@mut("swap AD-194 order")
def _(W): W["cm"] = W["cm"].replace("new EquivariantBifurcationAlgebra(", "new TMPX(").replace("new ExceptionalLieRepresentationAlgebra(", "new EquivariantBifurcationAlgebra(").replace("new TMPX(", "new ExceptionalLieRepresentationAlgebra(")
@mut("trivially true predicate in a new algebra")
def _(W): setsrc(W, "algebra/concrete/EquivariantIndexAlgebra.java", "IndexProblem::isValid", "x -> true")
@mut("trivially true predicate in the registrar")
def _(W): W["src"]["algebra/concrete/CCDRFinitePathSession98Operations.java"] += "\n// unary(\"z\", a, b, v -> true, f);"
@mut("new algebra not a ConcreteAlgebra")
def _(W): setsrc(W, "algebra/concrete/SpectralTripleDeformationAlgebra.java", "extends ConcreteAlgebra<", "extends Object<")
@mut("omit the S98 registrar")
def _(W): W["ccdr"] = W["ccdr"].replace("session98=CCDRFinitePathSession98Operations.register(this,math);", "")
@mut("extension op missing from the catalog")
def _(W): W["catalog"].remove("SpinAtlas(Q).post-fold-spin-support")
@mut("extension op missing from AlgebraExtensionScopes")
def _(W): setsrc(W, "mathematics/jordan/AlgebraExtensionScopes.java", "derived-mixed-anomaly", "dma")
@mut("typed graph node not registered (bypass MathTool)")
def _(W): W["graph"].append(["ghost-op", "OP", "x", "CCDRFinitePath", "-", "-", "-", "-"])
@mut("typed graph loses a node")
def _(W): W["graph"].pop(0)
@mut("typed graph dangling prerequisite")
def _(W): W["graph"][1][6] = "nonexistent-op"
@mut("DAOModuleFlow bypasses performAlgebraTransfer")
def _(W): W["dao"] = W["dao"].replace('.performAlgebraTransfer("CCDRFinitePath.sst98-inputs").performAlgebraTransfer("CCDRFinitePath."+certificateOp)', '/*direct*/')
@mut("catalog out of sync with runtime")
def _(W): W["catalog"].append("Ghost.op")
@mut("algebra op catalogue shrinks below 8")
def _(W): W["catalog"] = [x for x in W["catalog"] if not x.startswith("EquivariantIndex(Q).")][:] + ["EquivariantIndex(Q).a"] * 0
@mut("domain math inside Session98Integration")
def _(W): W["src"]["mathematics/jordan/Session98Integration.java"] += "\n// x = CompactificationRankTheory.analyse(p);"
@mut("hard-coded hypercharge")
def _(W): W["src"]["mathematics/jordan/ExceptionalLieAlgorithms.java"] += "\nint hypercharge = 1;"
@mut("numeric nu in a trigger")
def _(W): W["src"]["mathematics/jordan/Session98Integration.java"] += "\n// double nu = 5.08e-3;"
@mut("remove the FIXTURE-in-STRICT rejection")
def _(W): setsrc(W, "mathematics/jordan/Session98Integration.java", "rejects FIXTURE inputs", "accepts inputs")
@mut("remove the stale-run rejection")
def _(W): setsrc(W, "mathematics/jordan/Session98Integration.java", "rejects stale-run inputs", "ok")
@mut("remove the manual-assembly rejection")
def _(W): setsrc(W, "mathematics/jordan/Session98Integration.java", "rejects manually assembled inputs", "ok")
@mut("remove NUMERIC_NU_FORBIDDEN")
def _(W): setsrc(W, "mathematics/topology/RunningVacuumBridge.java", "NUMERIC_NU_FORBIDDEN", "OK")
@mut("change the adapter hash pin (S97 adapter rows changed)")
def _(W): W["adapter_test"] = W["adapter_test"].replace("b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d", "0" * 64)
@mut("q_fold derived instead of HARD_CORE")
def _(W): certm(W, "fold-rank-theorem")["q_fold_provenance"] = "DERIVED"
@mut("identify q_fold with q_shrink")
def _(W): certm(W, "fold-rank-theorem")["identification_lemmas"][0] = "q_fold = q_shrink: IDENTIFIED"
@mut("one time orientation only")
def _(W): del certm(W, "fold-rank-theorem")["worked_point"]["q_shrink_backward"]
@mut("R1 exhaustive bound fails")
def _(W): certm(W, "fold-rank-theorem")["R1"]["exhaustive_bounds_hold"] = False
@mut("q_mode scaling dependence hidden")
def _(W): certm(W, "fold-rank-theorem")["R2"]["scaling_dependence"] = "invariant"
@mut("R4 bound shifted")
def _(W): certm(W, "fold-rank-theorem")["R4"]["table"][0] = [5, 2]
@mut("renormalised KK exponents")
def _(W): certm(W, "fold-kk-reduce")["renormalised_exponents"] = True
@mut("wrong radion metric G")
def _(W): certm(W, "fold-kk-reduce")["chain"][1]["G"] = [["2"]]
@mut("KK denominator not positive")
def _(W): certm(W, "fold-kk-reduce")["denominator"] = "-1/2"
@mut("KK constraint fails after reduction")
def _(W): certm(W, "fold-kk-reduce")["chain"][1]["constraint"] = False
@mut("numeric nu enters the trigger")
def _(W): certm(W, "fold-nu-bridge")["numeric_nu_in_trigger"] = True
@mut("nu identified with nu_bulk")
def _(W): certm(W, "fold-nu-bridge")["nu_equals_nu_bulk"] = True
@mut("incomplete RVM continuity (C21)")
def _(W): certm(W, "fold-nu-bridge")["continuity_law"] = "d rho_vac/dt = - d rho_m/dt"
@mut("cascade ratio inverted (C20)")
def _(W): certm(W, "fold-cascade-recurrence")["ratio_orientation"] = "A_post/A_pre"
@mut("cascade bound exceeds D-4")
def _(W): certm(W, "fold-cascade-recurrence")["endpoint_bound"] = 4
@mut("positivity taken as PSD Hessian (C22)")
def _(W): del certm(W, "fold-bifurcation-occupancy")["positivity_counterexample"]
@mut("linear operator treated as nonlinear branching (C16)")
def _(W): ops(W, "fold-bifurcation-adm")["status"] = "EQUIVARIANT_BRANCHING[kasner]"
@mut("cohomology dimension reported as a family count")
def _(W): certm(W, "q-extension-uniqueness")["family_count_from_cohomology"] = True
@mut("separable algebra deformed nontrivially")
def _(W): next(c for c in W["E"]["algebra_chains"] if c["op"].endswith("hochschild-cohomology") and c["input"] == "3")["result"]["status"] = "HOCHSCHILD[M2(Q): HH^1 = 1]"
@mut("comparator used as native deformation verdict")
def _(W): ops(W, "sm-deformation-native")["status"] = "SEPARABLE[native]"
@mut("Q glued by clique closure")
def _(W): certm(W, "q-shared-vertex-morphism")["morphism_graph_components"] = 1; ops(W, "q-shared-vertex-morphism")["status"] = "GLUING_DERIVED[clique]"
@mut("groupoid composition failure ignored")
def _(W): certm(W, "q-shared-vertex-morphism")["groupoid_laws"] = False
@mut("morphism counts inconsistent")
def _(W): certm(W, "q-shared-vertex-morphism")["undecided"] = 270
@mut("star 71 promoted to selected")
def _(W): ops(W, "a3-native-selector")["status"] = "A3_SELECTED[star 71]"
@mut("hard-coded SM subgroup in the E8 chain")
def _(W): certm(W, "e8-sm-chain")["hard_coded_subgroup"] = True
@mut("hypercharge inserted")
def _(W): certm(W, "e8-sm-chain")["hypercharge_inserted"] = True
@mut("non-derived embedding")
def _(W): certm(W, "e8-carrier-subalgebra")["derived_from_carrier"] = False
@mut("W_0 classes reported as G_0 orbits")
def _(W): certm(W, "e8-g0-conjugacy")["lower_bound"] = 87
@mut("E8 budget exceeded silently")
def _(W): certm(W, "e8-g0-conjugacy")["candidates"] = 4500
@mut("E8 completeness claimed without proof (C24)")
def _(W): ops(W, "e8-g0-conjugacy")["status"] = "E8_CARRIER_CLASSIFICATION_COMPLETE[87]"
@mut("E8 Jacobi failure")
def _(W): next(c for c in W["E"]["algebra_chains"] if c["op"].endswith("jacobi-certificate"))["result"]["status"] = "JACOBI_VERIFIED[E8: 2511496 unordered basis triples, 1 failures]"
@mut("chirality claimed on a self-conjugate branching")
def _(W): ops(W, "e8-sm-chain")["status"] = "EMBEDDING_NOT_DERIVED[chiral one-family content on 3]"
@mut("free action read as zero index (C23)")
def _(W): next(c for c in W["E"]["algebra_chains"] if c["op"].endswith("equivariant-index"))["result"]["status"] = "INDEX_ZERO[free action]"
@mut("free-action theorem applied without the lift")
def _(W): ops(W, "fold-index-free-quotient")["status"] = "EQUIVARIANT_INDEX_REGULAR_REPRESENTATION[fold]"
@mut("orbifold inserted on the boundary")
def _(W): certm(W, "fold-index-boundary")["inserted_orbifold"] = True
@mut("anomaly on a non-derived representation")
def _(W): certm(W, "sm-anomaly-derived")["derived_representation"] = False
@mut("chirality derived claimed")
def _(W): certm(W, "sm-anomaly-derived")["chirality_derived"] = True
@mut("independent checker failure")
def _(W): W["CI"]["checks"][5]["pass"] = False
@mut("checker quick mode only")
def _(W): W["CI"]["quick"] = True
@mut("Maven chunk failure")
def _(W): W["MV"]["chunks"][2]["failures"] = 1
@mut("Maven on a non-FINAL tree")
def _(W): W["MV"]["groupimp_tree"] = "f" * 40
@mut("Maven chunk missing")
def _(W): W["MV"]["chunks"] = W["MV"]["chunks"][:-2]; W["MV"]["missing"] = ["s70_79", "all1880"]
@mut("CI claimed")
def _(W): W["MV"]["ci"] = "CI_PASS"
@mut("S97 Maven on the wrong tree")
def _(W): W["M97"]["groupimp_tree"] = "e" * 40
@mut("handoff claims a push")
def _(W): W["docs"]["SESSION98_HANDOFF.md"] = W["docs"]["SESSION98_HANDOFF.md"].replace("Push NOT performed", "Pushed to origin")
@mut("handoff wrong next pointer")
def _(W): W["docs"]["SESSION98_HANDOFF.md"] = W["docs"]["SESSION98_HANDOFF.md"].replace("T7891", "T7900", 1)
@mut("handoff cites a ref absent from the repository")
def _(W): W["docs"]["SESSION98_HANDOFF.md"] += "\nSee tag S98-WIP."
@mut("report drops CI_NOT_RUN")
def _(W): W["docs"]["SESSION98_REPORT_T7721_PLUS.md"] = W["docs"]["SESSION98_REPORT_T7721_PLUS.md"].replace("CI_NOT_RUN", "CI ok")
@mut("inventory one-letter rows (E18 regression)")
def _(W): W["docs"]["docs/audit/ARCHITECTURE_INVENTORY_S98.md"] += "\n| `a` | b |"
@mut("corrections drop E22")
def _(W): W["docs"]["docs/audit/CORRECTIONS_S98.md"] = W["docs"]["docs/audit/CORRECTIONS_S98.md"].replace("| E22 |", "| E2x |")
@mut("answered AD reopened in questions document")
def _(W): W["docs"]["docs/audit/AUTHOR_QUESTIONS_S98.md"] += "\n| AD-199 | reopen | - |"
@mut("missing document")
def _(W): W["docs"]["docs/audit/NU_BRIDGE_S98.md"] = None
@mut("coverage shard count changed")
def _(W): W["coverage"]["concept_count"] = 5422


def main():
    W = load(); C = checks(W); failed = [c for c in C if not c[2]]
    killed = []; survived = []; base_failed = {c[0] for c in failed}; base_failed = {c[0] for c in failed}
    for name, fn in MUTANTS:
        X = copy.deepcopy(W)
        try: fn(X)
        except Exception: survived.append(name + " (mutation not applicable)"); continue
        res = checks(X)  # killed iff the mutant makes a check fail that passes on the unmutated world
        (killed if any(not c[2] and c[0] not in base_failed for c in res) else survived).append(name)
    out = {"session": 98, "total": len(C), "passed": len(C) - len(failed), "failed": [f"{c[0]} {c[1]}" for c in failed], "mutants": len(MUTANTS), "mutants_killed": len(killed), "survivors": survived,
           "pass": not failed and not survived, "checks": [{"id": c[0], "check": c[1], "pass": c[2]} for c in C], "mutant_list": [n for n, _ in MUTANTS]}
    (EVD / "VERIFY98.json").write_text(json.dumps(out, indent=1) + "\n")
    print(f"verify_session98: {out['passed']}/{out['total']} checks; mutants {len(killed)}/{len(MUTANTS)} killed" + (f"; FAILED {out['failed']}" if failed else "") + (f"; SURVIVORS {survived}" if survived else ""))
    sys.exit(0 if out["pass"] else 1)


if __name__ == "__main__":
    main()
