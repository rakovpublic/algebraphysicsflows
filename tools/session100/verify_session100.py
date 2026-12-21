#!/usr/bin/env python3
"""Session 100 verifier (T8218, T8219). Loads a 'world' (sources, evidence, checker, Maven record, ledger, typed graph, catalog, documents, git ancestry), runs every check, then runs
the mutation suite: each mutant edits an in-memory copy of the world (never a file) and is killed iff at least one check that passes on the unmutated world fails on it. Rules 182-196
each have one positive (R1xx) and one negative (N1xx: the rule's predicate must reject a crafted violation) check; correction locks C40-C60 likewise (L40..L60 / M40..M60).
History-dependent checks (git ancestry, Maven tree identity) are listed separately in the output (profile 'history'); every other check is environment-independent.
Writes docs/audit/evidence/session100/VERIFY100.json. Exit 0 iff every check passes and every mutant is killed. Standard library only; git is used read-only.
Usage: python3 tools/session100/verify_session100.py [--pre-release]   (--pre-release: release documents and the Maven record are not yet required)"""
import copy, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; sys.path.insert(0, str(Path(__file__).parent))
import verdicts100 as V

EVD = ROOT / "docs/audit/evidence/session100"; SRC = ROOT / "groupimp/src/main/java"; PRE = "--pre-release" in sys.argv
S100_SOURCES = ["algebra/concrete/CCDRFinitePathSession100Operations.java", "algebra/concrete/CompactificationCascadeAlgebra.java", "algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java",
                "mathematics/linear/SymmetricTensorSelection.java", "mathematics/topology/S100Results.java", "mathematics/topology/OccupancySelectionTheory.java", "mathematics/topology/CascadeHistory.java",
                "mathematics/topology/CompactificationCascadeTheory.java", "mathematics/topology/LocalCarrierAtlas.java", "mathematics/topology/FermionicRealizationTheory.java",
                "mathematics/topology/S100SystemBridge.java", "mathematics/jordan/LocalCarrierDescentTheory.java", "mathematics/jordan/E8KacGradings.java", "mathematics/jordan/SST100Inputs.java",
                "mathematics/jordan/SST100Result.java", "mathematics/jordan/Session100TypedGraph.java", "mathematics/jordan/Session100Pipeline.java", "mathematics/jordan/Session100Integration.java"]
EXTRA_SOURCES = ["algebra/concrete/ConcreteMathematics.java", "algebra/concrete/CCDRFinitePathAlgebra.java", "algebra/concrete/ConstrainedEvolutionEventAlgebra.java", "algebraflow/imp/DAOModuleFlow.java"]
PRODUCTION = [s for s in S100_SOURCES if not s.endswith(("Session100Pipeline.java", "SST100Inputs.java"))]   # the pipeline runner is the only place allowed to build fixtures
ARROWS = [("fold-trigger-reached", "FIRST_HIT["), ("fold-selection-subspace", "E_MIN_NATIVE"), ("fold-metric-reset", "RESET_MAP_NATIVE"), ("cascade-capacity-ratio", "CAPACITY_RATIO"),
          ("cascade-burst", "BURST_DERIVED"), ("p7-descent", "Q_DESCENT_UNIQUE"), ("a3-selector-theorem", "A3_SELECTED"), ("p7-fermionic-realization", "FERMIONIC_REALIZATION_DERIVED"),
          ("e8-kac-scan", "E8_SM_NATIVE_INDUCED"), ("fold-kk-action-criterion", "CRITERION_MET")]
DOCS_REL = ["SESSION100_REPORT_T8061_PLUS.md", "SESSION100_HANDOFF.md"]
DOCS = ["docs/audit/ARCHITECTURE_INVENTORY_S100.md", "docs/audit/CORRECTIONS_S100.md", "docs/audit/FOLD_EVENT_THEOREM_S100.md", "docs/audit/CASCADE_S100.md", "docs/audit/P7_DESCENT_A3_S100.md",
        "docs/audit/FERMIONIC_REALIZATION_S100.md", "docs/audit/E8_KAC_SCAN_S100.md", "docs/audit/CHIRAL_SECTOR_S100.md", "docs/audit/NEW_ALGEBRA_S100.md", "docs/audit/SST100_GATES.md",
        "docs/audit/DEPENDENCY_DIAGRAM_S100.md", "docs/audit/PROVENANCE_S100.md", "docs/audit/AUTHOR_QUESTIONS_S100.md", "docs/audit/LEDGER_S100.md"]
INPUTS = ["docs/audit/AUTHOR_DECISIONS_S100.json", "docs/audit/RULEBOOK_S100.json", "docs/prompts/SESSION100_PROMPT_T8061-T8230_UPDATED.md", "docs/audit/inputs/Session99_audit.md"]
HISTORY = ("GIT.", "MVN.tree_is_final")
TRIVIAL = re.compile(r"\b\w+\s*->\s*true\b"); STAR = re.compile(r"star\s*_?71\s*=|starIndex|star_index", re.I); TOL = re.compile(r"\b\d+(\.\d+)?[eE]-\d+\b|\btolerance\s*=")
SM = re.compile(r"hypercharge\s*=|\bY\s*=\s*1\s*/\s*6|new\s+StandardModel|\"SU\(3\)xSU\(2\)xU\(1\)\"|families\s*=\s*3")
# STAR flags a hard-coded star index; evaluating the star invariant as an A3 candidate is allowed (Rule 194)
FIXTURE_SRC = re.compile(r"Session100Pipeline\.i1off\(\)|Session99Pipeline\.i[13]\(\)")


def git(*a):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True); return r.stdout.strip() if r.returncode == 0 else None
def J(p): p = Path(p); return json.loads(p.read_text(encoding="utf-8")) if p.exists() else None
def anc(a, b): return subprocess.run(["git", "merge-base", "--is-ancestor", a, b], cwd=ROOT, capture_output=True).returncode == 0


def load():
    E = J(EVD / "evidence100.json"); CI = J(EVD / "CHECK_INDEPENDENT100.json"); MV = J(EVD / "MAVEN_S100.json")
    src = {s: (SRC / s).read_text(encoding="utf-8") for s in S100_SOURCES + EXTRA_SOURCES}
    graph = [l.split("\t") for l in (ROOT / "groupimp/src/main/resources/mathematics/session100-typed-graph.tsv").read_text().splitlines() if l and not l.startswith("#")]
    cat = [l.split("\t") for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(encoding="utf-8-sig").splitlines()[1:] if l]
    ops100 = [l.split("\t")[0] for l in (ROOT / "tools/session100/ops100.tsv").read_text().splitlines() if l and not l.startswith("#")]
    files = {p: (ROOT / p).exists() for p in DOCS + DOCS_REL + INPUTS}
    big = [str(p.relative_to(ROOT)) for p in ROOT.rglob("*") if p.is_file() and ".git" not in p.parts and "target" not in p.parts and p.stat().st_size >= 20 * 1024 * 1024]
    hist = {"merge_before_prereg": anc("S100-MERGE", "S100-PREREG"), "prereg_before_flow": anc("S100-PREREG", "S100-FLOW"), "groupimp_tree": git("rev-parse", "HEAD:groupimp"),
            "s99_final_in_history": anc("S99-FINAL", "S100-MERGE")}
    tests = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session100CriticalDerivationTest.java").read_text()
    docs = {p: (ROOT / p).read_text(encoding="utf-8") for p in DOCS if (ROOT / p).exists()}
    ledger = V.build(E, CI, MV)
    return {"E": E, "CI": CI, "MV": MV, "src": src, "graph": graph, "cat": cat, "ops100": ops100, "files": files, "big": big, "git": hist, "tests": tests, "ledger": ledger, "docs": docs,
            "rulebook": J(ROOT / "docs/audit/RULEBOOK_S100.json"), "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S100.json"), "untracked_monolith": not (ROOT / "mathematics-coverage.json").exists() or git("ls-files", "mathematics-coverage.json") == "",
            "pax": not (ROOT / "pax_global_header").exists()}


# ---------------------------------------------------------------- accessors
def P(W, op): return W["E"]["pipeline"][op]["result"]
def C(W, op): return P(W, op)["certificate"]
def X(W, op, inp=None): return [o["result"] for o in W["E"]["ops"] if o["op"] == op and (inp is None or o["input"] == inp)]
def first(W, op, inp=None): return next(o for o in W["E"]["ops"] if o["op"] == op and (inp is None or o["input"] == inp))
def AL(W, prefix): return next(a for a in W["E"]["algebra"] if a["op"].startswith(prefix))
def AR(W, prefix): return AL(W, prefix)["result"]
def rows(W): return C(W, "fold-compactification-amount-v2")["rows"]
I1 = "ConstrainedEvolutionSystem.kasner-scalar-system(I1) > "; LA = "LocalCarrierAtlas.p7-atlas > "
CUBE = "[4, 0, 1, 1, 1, 3, 0]"


# ---------------------------------------------------------------- rule predicates (Rules 182-196)
def r182(W): return all(str(r["q_sat"]).startswith("DIRECTIONAL_SATURATION_DATA_ABSENT") for r in rows(W)) and "chi_a" not in C(W, "fold-occupancy-tensor-v2") and P(W, "fold-occupancy-tensor-v2")["status"].startswith("OCCUPANCY_TENSOR")
def r183(W):
    cs = [C(W, "fold-selection-subspace")] + [r["certificate"] for r in X(W, "fold-selection-subspace")]
    return all(c["multiplicity_exact"] is True and c["e_min_verified"] is True and c["q_sel"] == c["e_min_dimension"] and "." not in str(c["lambda_min"]) for c in cs) and not TOL.search(W["src"]["mathematics/linear/SymmetricTensorSelection.java"])
def r184(W):
    k = C(W, "fold-occupancy-tensor-v2").get("kernel_claims", {})
    return sum(v.startswith("KERNEL_INDEPENDENT") for v in k.values()) >= 4 and all(v.startswith(("KERNEL_INDEPENDENT", "KERNEL_DEPENDENT")) for v in k.values()) and "premises" in C(W, "cascade-capacity-ratio")
def r185(W): c = C(W, "cascade-burst"); return c["stored_as_event_rank"] is False and c["q_burst"] == len(c["events"]) and all(e["q_metric"] == 1 for e in c["events"])
def r186(W): return C(W, "cascade-capacity-ratio")["product_region_hash"] == W["E"]["pipeline"]["fold-product-region"]["result_hash"] and "sign(chi+ - 1) = sign(phi - f)" in C(W, "cascade-timing-branch")["sign_rule"]
def r187(W): return C(W, "cascade-capacity-ratio")["f_numeric_production"] is False and C(W, "cascade-capacity-ratio")["f"].startswith("SYMBOLIC") and all("symbolic" in e["hypothesis"] for e in C(W, "cascade-burst")["events"])
def r188(W): return all(r["completion"] in ("SINGLE", "PROJECTOR") for r in rows(W)) and {r["completion"] for r in rows(W)} == {"SINGLE", "PROJECTOR"} and all(x["certificate"]["completion"] in ("SINGLE", "PROJECTOR") for x in X(W, "fold-metric-reset"))
def r189(W): sf = first(W, "fold-selection-rules", "[0, 4, 0, 1, 1, 1, 3, 0]")["result"]; return sf["status"].startswith("SELECTION_RULES_DISTINCT") and sf["certificate"]["bridge_silently_resolved"] is False and "DEFAULT_PENDING_AUTHOR" in sf["certificate"]["ad219_default"]
def r190(W):
    sc = C(W, "e8-kac-scan"); arrow = next(a for a in W["E"]["sst"]["STRICT"]["arrows"] if a["op"] == "e8-kac-scan")
    return (sc["label"] == "SCAN") == (sc["native_induced"] == 0) and (not arrow["closed"] or sc["native_induced"] > 0) and C(W, "e8-graded-anomaly")["label"] == "SCAN"
def r191(W): d = C(W, "p7-descent"); q = C(W, "q-descent-determined"); return d["local_choice_made"] is False and q["local_choice_made"] is False and (d["existence"] is False or q["fibre_product_certificate"] is True)
def r192(W): return all(e.get("reset_op") == "fold-metric-reset" and e.get("capacity_op") == "cascade-capacity-ratio" and len(e["reset_hash"]) == 64 and len(e["capacity_hash"]) == 64 for e in C(W, "cascade-burst")["events"])
def r193(W): k = C(W, "fold-kk-action-criterion"); return k["adoption_changed"] is False and k["adoption"] == "NOT YET" and W["E"]["pointer"]["ad97"] == "NOT YET"
def r194(W):
    a = C(W, "a3-selector-theorem")
    return a["invariant_used_as_selector"] is False and all(all(isinstance(c[k], bool) for k in ("equivariance", "existence", "uniqueness", "compatibility")) for c in a["candidates"]) and \
        (P(W, "a3-selector-theorem")["status"].startswith("A3_SELECTED") == any(all(c[k] for k in ("equivariance", "existence", "uniqueness", "compatibility")) for c in a["candidates"]))
def r195(W): f = C(W, "p7-fermionic-realization"); return len(f["components"]) == 5 and f["gauge_rep_certifies_fermions"] is False and f["dimension_match_certifies_carrier"] is False and f["chirality_claimed_native"] is False
def r196(W): q = C(W, "q-extension"); return q["local_choice_made"] is False and q["vertices_determined"] <= q["vertices_total"] and AR(W, LA + "fermionic-carrier-descent")["status"].startswith("FERMIONIC_CARRIER_ABSENT")
RULES = {182: r182, 183: r183, 184: r184, 185: r185, 186: r186, 187: r187, 188: r188, 189: r189, 190: r190, 191: r191, 192: r192, 193: r193, 194: r194, 195: r195, 196: r196}
VIOL = {182: lambda W: rows(W)[0].__setitem__("q_sat", "1 (from U)"),
        183: lambda W: C(W, "fold-selection-subspace").__setitem__("multiplicity_exact", False),
        184: lambda W: C(W, "fold-occupancy-tensor-v2").pop("kernel_claims"),
        185: lambda W: C(W, "cascade-burst").__setitem__("stored_as_event_rank", True),
        186: lambda W: C(W, "cascade-capacity-ratio").__setitem__("product_region_hash", "0" * 64),
        187: lambda W: C(W, "cascade-capacity-ratio").__setitem__("f_numeric_production", True),
        188: lambda W: [r.__setitem__("completion", "SINGLE") for r in rows(W)],
        189: lambda W: first(W, "fold-selection-rules", "[0, 4, 0, 1, 1, 1, 3, 0]")["result"]["certificate"].__setitem__("bridge_silently_resolved", True),
        190: lambda W: next(a for a in W["E"]["sst"]["STRICT"]["arrows"] if a["op"] == "e8-kac-scan").__setitem__("closed", True),
        191: lambda W: C(W, "p7-descent").__setitem__("local_choice_made", True),
        192: lambda W: C(W, "cascade-burst")["events"][0].pop("reset_op"),
        193: lambda W: C(W, "fold-kk-action-criterion").__setitem__("adoption_changed", True),
        194: lambda W: C(W, "a3-selector-theorem").__setitem__("invariant_used_as_selector", True),
        195: lambda W: C(W, "p7-fermionic-realization").__setitem__("dimension_match_certifies_carrier", True),
        196: lambda W: C(W, "q-extension").__setitem__("local_choice_made", True)}

# ---------------------------------------------------------------- correction locks C40-C60
def l40(W): c = C(W, "fold-occupancy-tensor-v2"); return c["trace"] == c["S_total"] and c["trace_identity"] is True
def l41(W): return P(W, "fold-selection-subspace")["status"].startswith("E_MIN[") and C(W, "fold-selection-subspace")["e_min_verified"] is True
def l42(W): return all(r["codim"] == r["formula"] == r["q"] * (r["q"] + 1) // 2 - 1 and r["diag_codim"] == r["q"] - 1 for r in C(W, "fold-selection-codimension")["rows"])
def l43(W): return C(W, "fold-occupancy-tensor-v2")["uniform_box"] is True and C(W, "fold-occupancy-tensor-v2")["kernel"] == "UNIFORM_PIECE_MOMENT"
def l44(W): return r189(W)
def l45(W): p = C(W, "cascade-capacity-ratio")["premises"]; return "SOURCE_CONDITIONAL" in p["kk_relation"] and "product" in json.dumps(p) and P(W, "cascade-capacity-ratio")["provenance"] == "SOURCE_CONDITIONAL"
def l46(W): b = C(W, "cascade-timing-branch")["branches"]; return b[0]["condition"] == "f < phi" and b[0]["verdict"].startswith("IMMEDIATE") and b[1]["verdict"].startswith("UNDERDETERMINED")
def l47(W): return all(AR(W, "CascadeHistory.compression-order")["status"].startswith("COMPRESSION_EXACT") for _ in [0])
def l48(W): return C(W, "cascade-endpoint")["physical_identification"] is False and P(W, "cascade-endpoint")["status"].startswith("BURST_ENDPOINT_TENSION")
def l49(W): return C(W, "e8-kac-scan")["multiplicity_read_as_family_number"] is False and C(W, "e8-graded-constituents")["multiplicity_read_as_family_number"] is False
def l50(W): return r195(W)
def l51(W): return (C(W, "e8-kac-scan")["cap_hit"] is False) and first(W, "e8-kac-scan", "[2, 16, 100]")["result"]["status"].startswith("SEARCH_INCOMPLETE")
def l52(W): c = C(W, "p7-path-independence"); return all(x["cycle_count_check"] is True for x in c["components"]) and c.get("sampled_walks") is False and c.get("cycle_basis_complete") is True and not re.search(r"new Random|Math\.random", W["src"]["mathematics/jordan/LocalCarrierDescentTheory.java"])
def l53(W): return P(W, "fold-source-frame-selection")["status"].startswith("SOURCE_FRAME_DATA_ABSENT") and all(str(r["q_frame"]).startswith("NOT_COMPUTABLE") for r in rows(W))
def l54(W): return all(c["metric_sharp_used"] is True for c in [C(W, "fold-selection-subspace")] + [r["certificate"] for r in X(W, "fold-selection-subspace")])
def l55(W): return C(W, "fold-selection-codimension")["genericity_transfer"].startswith("GENERICITY_NOT_TRANSFERRED")
def l56(W): return "KERNEL_DEPENDENT" in json.dumps(C(W, "fold-occupancy-tensor-v2").get("kernel_claims", {})) and C(W, "fold-occupancy-tensor-v2")["kernel"] != "EVEN_ISOTROPIC"
def l57(W): return all(str(r["q_event_native"]).startswith("NOT_COMPUTABLE") for r in rows(W)) and all(str(x["certificate"]["q_event_native"]).startswith("NOT_COMPUTABLE") for x in X(W, "fold-metric-reset"))
def l58(W): return P(W, "cascade-burst")["status"].startswith("BURST_NOT_ESTABLISHED") and C(W, "cascade-burst")["history_valid"] is True
def l59(W): return C(W, "p7-descent")["cech_h1_used_without_cover"] is False and all(c["fundamental_cycles"] == c["nonsingular_edges"] - c["vertices"] + 1 for c in C(W, "p7-path-independence")["components"])
def l60(W): return C(W, "a3-selector-theorem")["geometric_to_carrier_map"] in (None, False, "ABSENT") or str(C(W, "a3-selector-theorem")["geometric_to_carrier_map"]).startswith("ABSENT")
LOCKS = {40: l40, 41: l41, 42: l42, 43: l43, 44: l44, 45: l45, 46: l46, 47: l47, 48: l48, 49: l49, 50: l50, 51: l51, 52: l52, 53: l53, 54: l54, 55: l55, 56: l56, 57: l57, 58: l58, 59: l59, 60: l60}
LVIOL = {40: lambda W: C(W, "fold-occupancy-tensor-v2").__setitem__("trace", "31"),
         41: lambda W: C(W, "fold-selection-subspace").__setitem__("e_min_verified", False),
         42: lambda W: C(W, "fold-selection-codimension")["rows"][4].__setitem__("codim", 2),
         43: lambda W: C(W, "fold-occupancy-tensor-v2").__setitem__("kernel", "EVEN_ISOTROPIC"),
         44: VIOL[189],
         45: lambda W: C(W, "cascade-capacity-ratio")["premises"].__setitem__("kk_relation", "NATIVE"),
         46: lambda W: C(W, "cascade-timing-branch")["branches"][1].__setitem__("verdict", "IMMEDIATE[fixture chi+ > 1]"),
         47: lambda W: AL(W, "CascadeHistory.compression-order")["result"].__setitem__("status", "COMPRESSION_ASSUMED"),
         48: lambda W: C(W, "cascade-endpoint").__setitem__("physical_identification", True),
         49: lambda W: C(W, "e8-kac-scan").__setitem__("multiplicity_read_as_family_number", True),
         50: lambda W: C(W, "p7-fermionic-realization").__setitem__("gauge_rep_certifies_fermions", True),
         51: lambda W: first(W, "e8-kac-scan", "[2, 16, 100]")["result"].__setitem__("status", "KAC_SCAN_COMPLETE[negative]"),
         52: lambda W: C(W, "p7-path-independence")["components"][0].__setitem__("cycle_count_check", False),
         53: lambda W: rows(W)[0].__setitem__("q_frame", "1 (= q_sel)"),
         54: lambda W: C(W, "fold-selection-subspace").__setitem__("metric_sharp_used", False),
         55: lambda W: C(W, "fold-selection-codimension").__setitem__("genericity_transfer", "GENERIC_INITIAL_DATA"),
         56: VIOL[184],
         57: lambda W: first(W, "fold-metric-reset")["result"]["certificate"].__setitem__("q_event_native", 3),
         58: lambda W: P(W, "cascade-burst").__setitem__("status", "BURST_DERIVED[zero duration]"),
         59: lambda W: C(W, "p7-descent").__setitem__("cech_h1_used_without_cover", True),
         60: lambda W: C(W, "a3-selector-theorem").__setitem__("geometric_to_carrier_map", "E_min -> P7 (assumed)")}


# ---------------------------------------------------------------- all checks
def checks(W):
    E = W["E"]; out = []
    def ck(name, f):
        try: ok = bool(f())
        except Exception: ok = False
        out.append((name, ok))
    for k, f in RULES.items():
        ck(f"R{k}", lambda f=f: f(W))
        def neg(k=k, f=f):
            V2 = copy.deepcopy(W); VIOL[k](V2); return not f(V2)
        ck(f"N{k}", neg)
    for k, f in LOCKS.items():
        ck(f"L{k}", lambda f=f: f(W))
        def neg(k=k, f=f):
            V2 = copy.deepcopy(W); LVIOL[k](V2); return not f(V2)
        ck(f"M{k}", neg)
    # SST-100
    S = E["sst"]
    ck("SST.strict_0", lambda: S["STRICT"]["closed"] == 0 == sum(a["closed"] for a in S["STRICT"]["arrows"]))
    ck("SST.split_1_capacity", lambda: S["SPLIT_ALL"]["closed"] == 1 and [a["op"] for a in S["SPLIT_ALL"]["arrows"] if a["closed"]] == ["cascade-capacity-ratio"])
    ck("SST.fixture_0", lambda: S["FIXTURE"]["closed"] == 0 and S["FIXTURE"]["terminal"].startswith("FIXTURE_ONLY"))
    ck("SST.arrow_ops", lambda: all([a["op"] for a in S[m]["arrows"]] == [o for o, _ in ARROWS] for m in S))
    ck("SST.gate", lambda: E["gate"] is True); ck("SST.fixture_gate_false", lambda: E["fixture_gate"] is False)
    ck("SST.valid_hash", lambda: all(S[m]["valid"] and S[m]["inputs_hash_ok"] for m in S))
    ck("SST.no_fixture_input_strict_split", lambda: not any(a["fixture_input"] for m in ("STRICT", "SPLIT_ALL") for a in S[m]["arrows"]))
    ck("SST.common_origin_not_derived", lambda: S["STRICT"]["common_origin"].startswith("COMMON_ORIGIN_NOT_DERIVED"))
    ck("SST.terminal_unchanged", lambda: S["STRICT"]["terminal"].startswith("SM_STRUCT_CONDITIONAL_GRAPH_ONLY"))
    ck("SST.pointer", lambda: E["pointer"] == {"next_task": "T8231", "next_ad": "AD-224", "ad97": "NOT YET", "ad85": "pending"})
    for o, prefix in ARROWS:
        ck(f"ARROW.{o}.strict_consistent", lambda o=o, prefix=prefix: next(a for a in S["STRICT"]["arrows"] if a["op"] == o)["closed"] == (P(W, o)["status"].startswith(prefix) and P(W, o)["provenance"] in ("NATIVE", "DERIVED")))
    # pipeline
    ck("PIPE.30_entries", lambda: len(E["pipeline"]) == 30 and S["STRICT"]["entries"] == 30)
    ck("PIPE.hash_shape", lambda: all(len(e["result_hash"]) == 64 and len(e["input_hash"]) == 64 for e in E["pipeline"].values()))
    ck("PIPE.a3_descent_hash", lambda: next(c for c in C(W, "a3-selector-theorem")["candidates"] if c["candidate"].startswith("global Q descent"))["evidence_hash"] == E["pipeline"]["p7-descent"]["result_hash"])
    ck("PIPE.q_source_hard_core", lambda: C(W, "fold-hard-core-test")["q_source"] == 1 and C(W, "fold-hard-core-test")["hard_core_derived"] is False and P(W, "fold-hard-core-test")["provenance"] == "HARD_CORE")
    ck("PIPE.fixture_only_separate", lambda: set(E["fixture_only"]) == {"fold-first-hit", "fold-cascade-recurrence"} and "fold-first-hit" not in E["pipeline"] and E["fixture_only"]["fold-first-hit"]["result"]["provenance"] == "FIXTURE")
    ck("PIPE.trigger_absent_I3", lambda: P(W, "fold-trigger-reached")["status"].startswith("VECTOR_FIELD_ABSENT") and C(W, "fold-trigger-reached")["initial_on_sigma"] is False)
    ck("PIPE.occupancy_I3", lambda: C(W, "fold-occupancy-tensor-v2")["S_total"] == "30" and C(W, "fold-selection-subspace")["lambda_min"] == "10/13" and C(W, "fold-selection-subspace")["q_sel"] == 1)
    ck("PIPE.capacity_31_61", lambda: C(W, "cascade-capacity-ratio")["capacity_ratio"] == "31/61" and C(W, "fold-product-region")["A_pre"] == "122")
    ck("PIPE.endpoint_1001_2556", lambda: C(W, "cascade-endpoint")["phi_terminal"] == "1001/2556")
    ck("PIPE.burst_4_events", lambda: C(W, "cascade-burst")["q_burst"] == 4 and C(W, "cascade-burst")["events"][0]["phi"] == "30030/70391")
    ck("PIPE.direct_burst_6_21", lambda: C(W, "cascade-direct-vs-burst")["direct"] == C(W, "cascade-direct-vs-burst")["burst"] == {"metric": 1, "vectors": 6, "scalars": 21} and C(W, "cascade-direct-vs-burst")["field_content_equal"] is True)
    ck("PIPE.p7_17_components", lambda: len(C(W, "q-invariant-plane-variety")["components"]) == 17 and P(W, "q-invariant-plane-variety")["status"].startswith("INV2_VARIETY[17 components: 2 DETERMINED, 14 MODULI, 1 OBSTRUCTED"))
    ck("PIPE.p7_descent_obstructed", lambda: P(W, "p7-descent")["status"].startswith("Q_DESCENT_OBSTRUCTED") and C(W, "p7-descent")["glued_vertices"] == 28 and C(W, "p7-descent")["glued_edges"] == 67)
    ck("PIPE.q_extension_8_81", lambda: C(W, "q-extension")["vertices_determined"] == 8 and C(W, "q-extension")["vertices_total"] == 81)
    ck("PIPE.fibre_product_6_1_6", lambda: (C(W, "q-descent-determined")["empty"], C(W, "q-descent-determined")["unique"], C(W, "q-descent-determined")["moduli"]) == (6, 1, 6))
    ck("PIPE.a3_not_selected_5", lambda: P(W, "a3-selector-theorem")["status"].startswith("A3_NOT_SELECTED") and len(C(W, "a3-selector-theorem")["candidates"]) == 5)
    ck("PIPE.e8_3285_3080", lambda: C(W, "e8-kac-scan")["raw"] == 3285 and C(W, "e8-kac-scan")["primitive"] == 3080 and C(W, "e8-kac-scan")["native_induced"] == 0)
    ck("PIPE.e8_a4a4_anomalous", lambda: C(W, "e8-graded-anomaly")["factor_cubic_zero"] is False and C(W, "e8-graded-anomaly")["dim_g1"] == 50)
    ck("PIPE.ka1_2_of_6", lambda: C(W, "fold-kk-action-criterion")["met"] == 2 and len(C(W, "fold-kk-action-criterion")["criteria"]) == 6)
    ck("PIPE.fermion_not_derived", lambda: P(W, "p7-fermionic-realization")["status"].startswith("FERMIONIC_REALIZATION_NOT_DERIVED"))
    ck("PIPE.lorentz_blocked", lambda: P(W, "p7-lorentz-compatibility")["status"].startswith("LORENTZ_BLOCKED"))
    ck("PIPE.spin_2q", lambda: C(W, "fold-fibre-spin-lift")["record"]["spin_structures"] == 2 and all(x["certificate"]["record"]["spin_structures"] == 2 ** x["certificate"]["record"]["q"] for x in X(W, "fold-fibre-spin-lift")))
    ck("PIPE.burst_index_T6_0", lambda: P(W, "fold-burst-index")["status"].startswith("BURST_INDEX[T^6: 0") and C(W, "fold-burst-index")["chirality_claimed_native"] is False)
    ck("PIPE.amount_v2_rows", lambda: len(rows(W)) == 42 and sorted({r["D"] for r in rows(W)}) == list(range(5, 12)))
    ck("PIPE.amount_q_source", lambda: all(str(r["q_source"]).startswith("1 HARD_CORE") for r in rows(W)))
    # ops
    ck("OPS.all_valid", lambda: all(o["result"].get("status") for o in E["ops"]))
    ck("OPS.sf1_witness", lambda: first(W, "fold-selection-rules", "[0, 4, 0, 1, 1, 1, 3, 0]")["result"]["certificate"]["argmin_U"] == [0, 1, 2])
    ck("OPS.grid_n3", lambda: (lambda c: (c["boxes"], c["disagree_iso_scale_invariant"], c["disagree_iso_literal"], c["disagree_capacity"]) == (10, 3, 0, 0))(first(W, "fold-selection-rules", "[1, 3, 3]")["result"]["certificate"]))
    ck("OPS.grid_n4", lambda: (lambda c: (c["boxes"], c["disagree_iso_scale_invariant"], c["disagree_iso_literal"], c["disagree_capacity"]) == (35, 16, 2, 0))(first(W, "fold-selection-rules", "[1, 4, 4]")["result"]["certificate"]))
    ck("OPS.nr1_single_projector", lambda: [x["certificate"]["q_metric"] for x in (first(W, "fold-metric-reset", CUBE[:-1] + ", 0]")["result"], first(W, "fold-metric-reset", CUBE[:-1] + ", 1]")["result"])] == [1, 3])
    ck("OPS.hard_core_projector_tension", lambda: "PROJECTOR tension" in first(W, "fold-hard-core-test", CUBE)["result"]["status"])
    ck("OPS.tie_typed", lambda: first(W, "cascade-burst", "[4, 1, 1, 2, 3, 3, 1]")["result"]["status"].startswith("BURST_CONDITIONAL_TIE"))
    ck("OPS.61_31", lambda: "61/31" in first(W, "cascade-capacity-ratio", "[4, 1, 2, 3, 5, 0, 1]")["result"]["status"])
    ck("OPS.descent_without_cx15", lambda: first(W, "p7-descent", "[15, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14]")["result"]["status"].startswith("Q_DESCENT_OBSTRUCTED"))
    ck("OPS.e8_dims", lambda: [first(W, "e8-graded-constituents", k)["result"]["certificate"]["dim_g1"] for k in ("[0, 1, 0, 0, 0, 0, 0, 0, 0]", "[0, 0, 0, 0, 0, 0, 0, 0, 1]", "[1, 0, 0, 0, 0, 0, 0, 0, 1]")] == [128, 112, 57])
    ck("OPS.burst_index_T1_undefined", lambda: "UNDEFINED" in first(W, "fold-burst-index", "[1]")["result"]["status"])
    # algebra chains
    ck("ALG.154_algebras", lambda: E["algebras"] == 154); ck("ALG.ops_equal_catalog", lambda: E["operations"] == len(W["cat"]))
    ck("ALG.i1_slice_12", lambda: len([a for a in E["algebra"] if a["op"].startswith(I1)]) == 12)
    ck("ALG.atlas_12", lambda: len([a for a in E["algebra"] if a["op"].startswith(LA)]) == 12)
    ck("ALG.history_laws", lambda: (lambda h: h["associative"] and h["identity"] and h["q_eff_additive"] and h["reuse_rejected"])(AL(W, "CascadeHistory laws")))
    ck("ALG.e33_six_extensions", lambda: all(any(a["op"].startswith(p) for a in E["algebra"]) for p in ("FiniteCategory.", "RootSystem(A-G).", "MatrixLie(Q).", "SpinAtlas(Q).", "FiniteDiracModuli(Q(i)).", "LocalBRSTComplex(Q).")))
    ck("ALG.e1_by_construction", lambda: AR(W, I1 + "first-hit")["status"].startswith("BY_CONSTRUCTION"))
    ck("ALG.constraints_preserved", lambda: AR(W, I1 + "reset-constraint-transport")["status"].startswith("CONSTRAINTS_PRESERVED"))
    ck("ALG.overlap_277", lambda: "277 pairs" in AR(W, LA + "overlap-compare")["status"])
    # repairs
    ck("REP.AD205_hash", lambda: E["repairs"]["AD205_avalanche_sha256"] == "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d")
    # sources and architecture
    for s in S100_SOURCES:
        ck(f"SRC.no_trivial_predicate[{Path(s).stem}]", lambda s=s: not TRIVIAL.search(W["src"][s]))
        ck(f"SRC.no_star_index[{Path(s).stem}]", lambda s=s: not STAR.search(W["src"][s]))
        ck(f"SRC.no_sm_data[{Path(s).stem}]", lambda s=s: not SM.search(W["src"][s]))
    for s in PRODUCTION:
        ck(f"SRC.no_fixture_in_production[{Path(s).stem}]", lambda s=s: not FIXTURE_SRC.search(W["src"][s]))
    ck("ARCH.cascade_algebra", lambda: re.search(r"class CompactificationCascadeAlgebra extends ConcreteAlgebra", W["src"]["algebra/concrete/CompactificationCascadeAlgebra.java"]))
    ck("ARCH.descent_algebra", lambda: re.search(r"class EquivariantLocalCarrierDescentAlgebra extends ConcreteAlgebra", W["src"]["algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java"]))
    ck("ARCH.in_concrete_mathematics", lambda: re.search(r"compactificationCascades\s*=\s*new CompactificationCascadeAlgebra", W["src"]["algebra/concrete/ConcreteMathematics.java"]) and re.search(r"localCarrierDescent\s*=\s*new EquivariantLocalCarrierDescentAlgebra", W["src"]["algebra/concrete/ConcreteMathematics.java"]))
    ck("ARCH.extension_hooks", lambda: all(f"CCDRFinitePathSession100Operations.{h}(" in W["src"]["algebra/concrete/ConcreteMathematics.java"] for h in ("extendCategory", "extendRootSystem", "extendSpin", "extendMatrixLie", "extendDirac", "extendBRST")))
    ck("ARCH.category_after_ccdr", lambda: W["src"]["algebra/concrete/ConcreteMathematics.java"].index("ccdrFinitePaths=new CCDRFinitePathAlgebra") < W["src"]["algebra/concrete/ConcreteMathematics.java"].index("extendCategory("))
    ck("ARCH.registrar_wired", lambda: "CCDRFinitePathSession100Operations.register(" in W["src"]["algebra/concrete/CCDRFinitePathAlgebra.java"])
    ck("ARCH.daoflow_routes", lambda: all(k in W["src"]["algebraflow/imp/DAOModuleFlow.java"] for k in ("sst100(", "sst100Gate(", "typed100(", "typed100Chain(", "algebra100(")))
    ck("ARCH.integration_no_domain_math", lambda: not re.search(r"ExactMatrices\.|nullspace\(|MultivariatePolynomial|Rational\.of", W["src"]["mathematics/jordan/Session100Integration.java"]))
    ck("ARCH.strict_rejects_fixture", lambda: "rejects FIXTURE inputs" in W["src"]["mathematics/jordan/Session100Integration.java"])
    ck("ARCH.laws_cascade", lambda: len(re.findall(r"\blaw\(", W["src"]["algebra/concrete/CompactificationCascadeAlgebra.java"])) >= 4)
    ck("ARCH.laws_descent", lambda: len(re.findall(r"\blaw\(", W["src"]["algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java"])) >= 3)
    # graph and catalog
    ck("GRAPH.94_nodes", lambda: len(W["graph"]) == 94 == E["typed_graph_nodes"])
    ck("GRAPH.kinds", lambda: sorted({k: sum(1 for r in W["graph"] if r[1] == k) for k in ("OP", "ORCH", "ALGEBRA_OP", "REJECT")}.items()) == [("ALGEBRA_OP", 43), ("OP", 34), ("ORCH", 5), ("REJECT", 12)])
    ck("GRAPH.op_nodes_registered", lambda: all(("CCDRFinitePath." + r[0]) in {c[0] for c in W["cat"]} for r in W["graph"] if r[1] == "OP"))
    ck("GRAPH.prerequisites_resolve", lambda: all(p in {r[0] for r in W["graph"]} for r in W["graph"] if r[1] == "OP" for p in (r[6].split(",") if r[6] != "-" else [])))
    ck("CAT.ops100_registered", lambda: len(W["ops100"]) >= 80 and all(o in {c[0] for c in W["cat"]} for o in W["ops100"]))
    ck("CAT.v2_rename", lambda: "CCDRFinitePath.fold-occupancy-tensor-v2" in {c[0] for c in W["cat"]} and "CCDRFinitePath.fold-occupancy-tensor" in {c[0] for c in W["cat"]})
    # Maven, checker, ledger (E34), documents (E35), files (E36), git, AD, rulebook
    MV = W["MV"] or {}
    if not PRE:
        ck("MVN.complete", lambda: MV.get("complete") is True and not MV.get("missing"))
        ck("MVN.chunks_pass", lambda: all(c["failures"] + c["errors"] == 0 and c["exit"] == 0 for c in MV["chunks"] if c["chunk"] != "all1880"))
        ck("MVN.all1880_classified", lambda: next(c for c in MV["chunks"] if c["chunk"] == "all1880").get("known_issue", "").startswith("pre-existing"))
        ck("MVN.tree_is_final", lambda: MV.get("groupimp_tree") == W["git"]["groupimp_tree"])
        ck("MVN.ci_not_run", lambda: MV.get("ci") == "CI_NOT_RUN")
    ck("CHK.independent_all_pass", lambda: W["CI"]["pass"] == W["CI"]["checks"] >= 200 and not W["CI"]["fail"])
    ck("LED.170_contiguous", lambda: [r["task"] for r in W["ledger"]] == [f"T{n}" for n in range(8061, 8231)])
    ck("LED.classes", lambda: all(r["class"] in V.CLASSES for r in W["ledger"]))
    ck("LED.evidence_ok", lambda: all(r["evidence_ok"] for r in W["ledger"]) if not PRE else all(r["evidence_ok"] for r in W["ledger"] if r["kind"] != "FILE"))
    ck("TASK.assertion_ids_unique", lambda: len({r["note"] for r in W["ledger"]}) == len(W["ledger"]))
    ck("TASK.evidence_specific", lambda: max([sum(1 for r in W["ledger"] if (r["kind"], r["ref"]) == k) for k in {(r["kind"], r["ref"]) for r in W["ledger"]}]) <= 3)
    ck("TASK.blockH_distinct", lambda: len({(r["kind"], r["ref"]) for r in W["ledger"] if r["task"] >= "T8206"}) == 25)
    if not PRE:
        def h1rows():
            t = W["docs"]["docs/audit/FOLD_EVENT_THEOREM_S100.md"].split("## H1 table", 1)[1].split("\n## ", 1)[0]; return re.findall(r"^\| (\d+) \| ", t, re.M)
        ck("DOC.h1_rows_distinct", lambda: len(h1rows()) == len(set(h1rows())) >= 8)
    ck("FILES.no_20MiB", lambda: not W["big"])
    ck("FILES.no_monolith", lambda: W["untracked_monolith"]); ck("FILES.no_pax", lambda: W["pax"])
    for d in INPUTS + ([] if PRE else DOCS + DOCS_REL):
        ck(f"DOC.{Path(d).name}", lambda d=d: W["files"][d])
    ck("GIT.merge_before_prereg", lambda: W["git"]["merge_before_prereg"]); ck("GIT.prereg_before_flow", lambda: W["git"]["prereg_before_flow"])
    ck("GIT.s99_final_ancestor", lambda: W["git"]["s99_final_in_history"])
    ck("AD.ledger_212_223", lambda: [a["id"] for a in W["ad"]["decisions"] if 212 <= int(a["id"][3:]) <= 223] == [f"AD-{n}" for n in range(212, 224)] and W["ad"]["next_ad"] == "AD-224" and W["ad"]["adoption"] == "AD-97 NOT YET")
    ck("AD.questions_from_224", lambda: [q[0] for q in V.QUESTIONS][0] == "AD-224" and len(V.QUESTIONS) >= 4)
    ck("RB.rules_182_196", lambda: [r["rule"] for r in W["rulebook"]["new"]] == list(range(182, 197)))
    ck("RB.locks_C40_C60", lambda: [r["lock"] for r in W["rulebook"]["correction_locks"]] == [f"C{n}" for n in range(40, 61)])
    return out


# ---------------------------------------------------------------- mutants (block-tagged)
def msrc(file, add): return lambda W: W["src"].__setitem__(file, W["src"][file] + "\n" + add)
def setc(op, key, val): return lambda W: C(W, op).__setitem__(key, val)
def setx(op, inp, key, val): return lambda W: first(W, op, inp)["result"]["certificate"].__setitem__(key, val)
def sets(op, val): return lambda W: P(W, op).__setitem__("status", val)
OPS100 = "algebra/concrete/CCDRFinitePathSession100Operations.java"
MUTANTS = [
 # Block B: occupancy, selection
 ("B", "trace identity broken", setc("fold-occupancy-tensor-v2", "trace", "29")),
 ("B", "chi and U as independent inputs", setc("fold-occupancy-tensor-v2", "trace_identity", False)),
 ("B", "select from raw diagonal (no U#)", setc("fold-selection-subspace", "metric_sharp_used", False)),
 ("B", "numeric multiplicity", setc("fold-selection-subspace", "multiplicity_exact", False)),
 ("B", "tolerance in eigen-multiplicity", msrc("mathematics/linear/SymmetricTensorSelection.java", "// double tolerance = 1e-9;")),
 ("B", "q_sel != dim E_min", setc("fold-selection-subspace", "q_sel", 2)),
 ("B", "q_frame identified with q_sel", lambda W: rows(W)[3].__setitem__("q_frame", "1")),
 ("B", "source frame invented", sets("fold-source-frame-selection", "SOURCE_FRAME[supplied]")),
 ("B", "diagonal codimension used generally", lambda W: C(W, "fold-selection-codimension")["rows"][2].__setitem__("codim", 1)),
 ("B", "genericity transferred to initial data", setc("fold-selection-codimension", "genericity_transfer", "TRANSFERRED")),
 ("B", "even kernel treated as uniform", setc("fold-occupancy-tensor-v2", "kernel", "EVEN_ISOTROPIC")),
 ("B", "kernel claims dropped", lambda W: C(W, "fold-occupancy-tensor-v2").pop("kernel_claims")),
 ("B", "SF1 silently resolved", setx("fold-selection-rules", "[0, 4, 0, 1, 1, 1, 3, 0]", "bridge_silently_resolved", True)),
 ("B", "SF1 witness altered", setx("fold-selection-rules", "[0, 4, 0, 1, 1, 1, 3, 0]", "argmin_U", [3])),
 ("B", "grid count drift", setx("fold-selection-rules", "[1, 4, 4]", "disagree_iso_literal", 0)),
 ("B", "q_sat inferred from U", lambda W: rows(W)[5].__setitem__("q_sat", "q_sel")),
 ("B", "hard core derived", setc("fold-hard-core-test", "hard_core_derived", True)),
 ("B", "q_source changed", setc("fold-hard-core-test", "q_source", 3)),
 # Block C: cascade
 ("C", "product region hash forged", setc("cascade-capacity-ratio", "product_region_hash", "1" * 64)),
 ("C", "KK relation adopted as native", lambda W: C(W, "cascade-capacity-ratio")["premises"].__setitem__("kk_relation", "NATIVE")),
 ("C", "numeric f in production", setc("cascade-capacity-ratio", "f_numeric_production", True)),
 ("C", "capacity ratio altered", setc("cascade-capacity-ratio", "capacity_ratio", "30/61")),
 ("C", "f = phi decided immediate", lambda W: C(W, "cascade-timing-branch")["branches"][1].__setitem__("verdict", "IMMEDIATE")),
 ("C", "fixture decides timing", lambda W: C(W, "cascade-timing-branch").__setitem__("sign_rule", "fixture chi+ > 1")),
 ("C", "q_burst stored as event rank", setc("cascade-burst", "stored_as_event_rank", True)),
 ("C", "burst event without reset op", lambda W: C(W, "cascade-burst")["events"][1].pop("reset_op")),
 ("C", "burst event without capacity hash", lambda W: C(W, "cascade-burst")["events"][2].__setitem__("capacity_hash", "")),
 ("C", "burst declared derived without queue", sets("cascade-burst", "BURST_DERIVED[4 events]")),
 ("C", "endpoint physically identified", setc("cascade-endpoint", "physical_identification", True)),
 ("C", "direct T^q content differs", lambda W: C(W, "cascade-direct-vs-burst")["burst"].__setitem__("scalars", 6)),
 ("C", "compression lemma assumed", lambda W: AL(W, "CascadeHistory.compression-order")["result"].__setitem__("status", "COMPRESSION[assumed]")),
 ("C", "history reuse accepted", lambda W: AL(W, "CascadeHistory laws").__setitem__("reuse_rejected", False)),
 ("C", "AD-205 hash drift", lambda W: W["E"]["repairs"].__setitem__("AD205_avalanche_sha256", "0" * 64)),
 # Block D: reset, first hit
 ("D", "single completion silently chosen", lambda W: [r.__setitem__("completion", "SINGLE") for r in rows(W)]),
 ("D", "PROJECTOR q_metric = 1", setx("fold-metric-reset", "[4, 0, 1, 1, 1, 3, 0, 1]", "q_metric", 1)),
 ("D", "full reset claimed", setx("fold-metric-reset", "[4, 0, 1, 1, 1, 3, 0, 0]", "q_event_native", 1)),
 ("D", "q_event native in table", lambda W: rows(W)[0].__setitem__("q_event_native", "1")),
 ("D", "fixture first hit in pipeline", lambda W: W["E"]["pipeline"].__setitem__("fold-first-hit", W["E"]["fixture_only"]["fold-first-hit"])),
 ("D", "first hit not FIXTURE", lambda W: W["E"]["fixture_only"]["fold-first-hit"]["result"].__setitem__("provenance", "NATIVE")),
 ("D", "vector field fabricated on I3", sets("fold-trigger-reached", "FIRST_HIT[tau = 1/2]")),
 ("D", "on-Sigma E1 counted as hit", lambda W: AL(W, I1 + "first-hit")["result"].__setitem__("status", "FIRST_HIT[0]")),
 ("D", "fixture call in production op", msrc(OPS100, "// v = Session100Pipeline.i1off();")),
 ("D", "constraint transport skipped", lambda W: AL(W, I1 + "reset-constraint-transport")["result"].__setitem__("status", "CONSTRAINTS_ASSUMED")),
 # Block E: P7, A3
 ("E", "local plane chosen", setc("p7-descent", "local_choice_made", True)),
 ("E", "Q filled at non-root vertex", setc("q-extension", "local_choice_made", True)),
 ("E", "Cech H1 without cover", setc("p7-descent", "cech_h1_used_without_cover", True)),
 ("E", "sampled paths", lambda W: C(W, "p7-path-independence")["components"][3].__setitem__("cycle_count_check", False)),
 ("E", "sampled walks", setc("p7-path-independence", "sampled_walks", True)),
 ("E", "random sampling in descent source", msrc("mathematics/jordan/LocalCarrierDescentTheory.java", "Random r = new Random(7);")),
 ("E", "cycle basis miscounted", lambda W: C(W, "p7-path-independence")["components"][1].__setitem__("fundamental_cycles", 2)),
 ("E", "descent claimed unique", sets("p7-descent", "Q_DESCENT_UNIQUE[forced]")),
 ("E", "glued atlas size drift", setc("p7-descent", "glued_edges", 66)),
 ("E", "fibre product counts drift", setc("q-descent-determined", "empty", 5)),
 ("E", "component count drift", lambda W: C(W, "q-invariant-plane-variety")["components"].pop()),
 ("E", "invariant used as selector", setc("a3-selector-theorem", "invariant_used_as_selector", True)),
 ("E", "A3 descent evidence hash forged", lambda W: C(W, "a3-selector-theorem")["candidates"][1].__setitem__("evidence_hash", "e" * 64)),
 ("E", "A3 selected without four certificates", sets("a3-selector-theorem", "A3_SELECTED[star invariant]")),
 ("E", "E_min to P7 without bridge", setc("a3-selector-theorem", "geometric_to_carrier_map", "E_min -> P7")),
 ("E", "star index in source", msrc("mathematics/jordan/LocalCarrierDescentTheory.java", "// int star_71 = 71;")),
 # Block F: E8
 ("F", "E8 multiplicity as family", setc("e8-kac-scan", "multiplicity_read_as_family_number", True)),
 ("F", "scan labelled native", setc("e8-kac-scan", "label", "NATIVE-INDUCED")),
 ("F", "E8 arrow closed on SCAN", lambda W: next(a for a in W["E"]["sst"]["STRICT"]["arrows"] if a["op"] == "e8-kac-scan").__setitem__("closed", True)),
 ("F", "capped scan as negative", lambda W: first(W, "e8-kac-scan", "[2, 16, 100]")["result"].__setitem__("status", "KAC_SCAN_COMPLETE")),
 ("F", "raw count drift", setc("e8-kac-scan", "raw", 3284)),
 ("F", "primitive count drift", setc("e8-kac-scan", "primitive", 3085)),
 ("F", "anomaly flag flipped", setc("e8-graded-anomaly", "factor_cubic_zero", True)),
 ("F", "hard-coded hypercharge", msrc("mathematics/jordan/E8KacGradings.java", "// double hypercharge = 1.0/6;")),
 ("F", "hard-coded family count", msrc("mathematics/jordan/E8KacGradings.java", "// int families = 3;")),
 ("F", "D8 g1 dimension drift", setx("e8-graded-constituents", "[0, 1, 0, 0, 0, 0, 0, 0, 0]", "dim_g1", 120)),
 # Block G: KA1, fermion, spin, index
 ("G", "quote changes adoption", setc("fold-kk-action-criterion", "adoption_changed", True)),
 ("G", "action without quote", setc("fold-kk-action-criterion", "met", 6)),
 ("G", "gauge table as fermionic carrier", setc("p7-fermionic-realization", "gauge_rep_certifies_fermions", True)),
 ("G", "bosonic carrier accepted", setc("p7-fermionic-realization", "dimension_match_certifies_carrier", True)),
 ("G", "gauge-table chirality", setc("p7-fermionic-realization", "chirality_claimed_native", True)),
 ("G", "Lorentz restriction dropped", sets("p7-lorentz-compatibility", "LORENTZ_COMPATIBLE[assumed]")),
 ("G", "silent spin structure", lambda W: first(W, "fold-fibre-spin-lift", "[3]")["result"]["certificate"]["record"].__setitem__("spin_structures", 1)),
 ("G", "chirality from torus", setc("fold-burst-index", "chirality_claimed_native", True)),
 ("G", "odd-dimensional index mislabelled", lambda W: first(W, "fold-burst-index", "[1]")["result"].__setitem__("status", "BURST_INDEX[T^1: 0]")),
 ("G", "fermion component dropped", lambda W: C(W, "p7-fermionic-realization")["components"].pop()),
 ("G", "fermionic carrier filled by descent", lambda W: AL(W, LA + "fermionic-carrier-descent")["result"].__setitem__("status", "FERMIONIC_CARRIER[glued]")),
 # Block H / architecture / release
 ("H", "trivially true predicate", msrc("algebra/concrete/CompactificationCascadeAlgebra.java", "Predicate<Object> p = x -> true;")),
 ("H", "missing cascade algebra", lambda W: W["src"].__setitem__("algebra/concrete/ConcreteMathematics.java", W["src"]["algebra/concrete/ConcreteMathematics.java"].replace("new CompactificationCascadeAlgebra", "null; //"))),
 ("H", "missing descent algebra", lambda W: W["src"].__setitem__("algebra/concrete/ConcreteMathematics.java", W["src"]["algebra/concrete/ConcreteMathematics.java"].replace("new EquivariantLocalCarrierDescentAlgebra", "null; //"))),
 ("H", "missing registrar", lambda W: W["src"].__setitem__("algebra/concrete/CCDRFinitePathAlgebra.java", W["src"]["algebra/concrete/CCDRFinitePathAlgebra.java"].replace("CCDRFinitePathSession100Operations.register(", "/*x*/("))),
 ("H", "missing extension hook", lambda W: W["src"].__setitem__("algebra/concrete/ConcreteMathematics.java", W["src"]["algebra/concrete/ConcreteMathematics.java"].replace("extendSpin(", "noop("))),
 ("H", "category hook before ccdr paths", lambda W: W["src"].__setitem__("algebra/concrete/ConcreteMathematics.java", "// extendCategory( early\n" + W["src"]["algebra/concrete/ConcreteMathematics.java"])),
 ("H", "bypass MathTool (graph node removed)", lambda W: W["graph"].pop()),
 ("H", "domain math in integration", msrc("mathematics/jordan/Session100Integration.java", "// Rational.of(1, 2)")),
 ("H", "fixture accepted in STRICT", lambda W: W["E"]["sst"]["STRICT"]["arrows"][3].__setitem__("fixture_input", True)),
 ("H", "comparator closes STRICT", lambda W: W["E"]["sst"]["STRICT"].__setitem__("closed", 1)),
 ("H", "SPLIT_ALL counted as STRICT", lambda W: W["E"]["sst"]["STRICT"]["arrows"][3].__setitem__("closed", True)),
 ("H", "fixture gate passes", lambda W: W["E"].__setitem__("fixture_gate", True)),
 ("H", "stale input hash", lambda W: W["E"]["sst"]["SPLIT_ALL"].__setitem__("inputs_hash_ok", False)),
 ("H", "shared generic evidence (E34)", lambda W: [r.__setitem__("note", "generic") for r in W["ledger"][:5]]),
 ("H", "Block H rows share evidence (E35/E34)", lambda W: W["ledger"][-2].update({"kind": W["ledger"][-3]["kind"], "ref": W["ledger"][-3]["ref"]})),
 ("H", "H1 duplicate row (E35)", lambda W: W["docs"].__setitem__("docs/audit/FOLD_EVENT_THEOREM_S100.md", W["docs"]["docs/audit/FOLD_EVENT_THEOREM_S100.md"].replace("| 4 | W1(4) |", "| 4 | W1(4) |\n| 4 | W1(4) |", 1))),
 ("H", "file >= 20 MiB (E36)", lambda W: W["big"].append("mathematics-coverage.json")),
 ("H", "tracked monolith (E36)", lambda W: W.__setitem__("untracked_monolith", False)),
 ("H", "pax header (E36)", lambda W: W.__setitem__("pax", False)),
 ("H", "coverage regression (catalog row lost)", lambda W: W["cat"].pop()),
 ("H", "ops100 not registered", lambda W: W["ops100"].append("CCDRFinitePath.not-registered")),
 ("H", "missing audit input", lambda W: W["files"].__setitem__("docs/audit/inputs/Session99_audit.md", False)),
 ("H", "Maven chunk failure masked", lambda W: W["MV"]["chunks"][1].__setitem__("failures", 1)),
 ("H", "Maven on non-FINAL tree", lambda W: W["MV"].__setitem__("groupimp_tree", "0" * 40)),
 ("H", "all1880 masked", lambda W: [c.pop("known_issue", None) for c in W["MV"]["chunks"]]),
 ("H", "CI claimed", lambda W: W["MV"].__setitem__("ci", "CI_PASSED")),
 ("H", "ledger gap", lambda W: W["ledger"].pop(50)),
 ("H", "AD-97 adopted", lambda W: W["E"]["pointer"].__setitem__("ad97", "YES")),
 ("H", "pointer drift", lambda W: W["E"]["pointer"].__setitem__("next_task", "T8232")),
 ("H", "independent checker failing", lambda W: W["CI"].__setitem__("fail", ["OT1.trace"])),
 ("H", "prereg after flow", lambda W: W["git"].__setitem__("prereg_before_flow", False)),
]
if PRE: MUTANTS = [m for m in MUTANTS if not m[1].startswith(("Maven", "all1880", "CI claimed", "H1 duplicate"))]


def main():
    W = load(); res = checks(W); fails = [n for n, ok in res if not ok]; base_ok = {n for n, ok in res if ok}
    killed = []; survivors = []
    for block, name, mut in MUTANTS:
        W2 = copy.deepcopy(W)
        try: mut(W2); r2 = checks(W2); k = [n for n, ok in r2 if not ok and n in base_ok]
        except Exception as ex: k = []; name = name + " [mutation raised " + type(ex).__name__ + ": not counted as killed]"
        (killed if k else survivors).append({"mutant": name, "block": block, "killed_by": k[:4]})
    hist = [n for n, _ in res if n.startswith(HISTORY)]
    out = {"session": 100, "verifier": "tools/session100/verify_session100.py", "pre_release": PRE, "total": len(res), "passed": len(res) - len(fails), "failed": fails,
           "environment_independent": len(res) - len(hist), "history_dependent": hist,
           "checks": [{"check": n, "pass": ok} for n, ok in res], "mutants": len(MUTANTS), "mutants_killed": len(killed),
           "mutants_by_block": {b: sum(1 for m in MUTANTS if m[0] == b) for b in "BCDEFGH"}, "survivors": survivors, "mutant_results": killed + survivors}
    (EVD / "VERIFY100.json").write_text(json.dumps(out, indent=1) + "\n")
    for f in fails: print("FAIL", f)
    for s in survivors: print("SURVIVED", s["mutant"])
    print(f"verify_session100: {out['passed']}/{out['total']} checks, mutants {len(killed)}/{len(MUTANTS)} killed")
    sys.exit(0 if not fails and not survivors else 1)


if __name__ == "__main__":
    main()
