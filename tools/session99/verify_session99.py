#!/usr/bin/env python3
"""Session 99 verifier (T8052, T8053). Loads a 'world' (sources, evidence, checker, Maven record, ledger, typed graph, catalog, documents, git ancestry), runs every check, then runs
the mutation suite: each mutant edits an in-memory copy of the world (never a file) and is killed iff at least one check fails on it. Rules 170-181 each have one positive (R1xx) and
one negative (N1xx: the rule's predicate must reject a crafted violation) check; correction locks C25-C39 likewise (L25..L39 positive, M25..M39 negative).
Writes docs/audit/evidence/session99/VERIFY99.json. Exit 0 iff every check passes and every mutant is killed. Standard library only; git is used read-only.
Usage: python3 tools/session99/verify_session99.py [--pre-release]   (--pre-release: documents written by the release step are not yet required)"""
import copy, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; sys.path.insert(0, str(Path(__file__).parent))
import verdicts99 as V

EVD = ROOT / "docs/audit/evidence/session99"; SRC = ROOT / "groupimp/src/main/java"; PRE = "--pre-release" in sys.argv
S99_SOURCES = ["algebra/concrete/CCDRFinitePathSession99Operations.java", "algebra/concrete/ConstrainedEvolutionEventAlgebra.java", "mathematics/jordan/A3SpectralBridge.java",
               "mathematics/jordan/E8SubsystemClassification.java", "mathematics/jordan/PolynomialIdealCertificates.java", "mathematics/jordan/QDescentTheory.java", "mathematics/jordan/SST99Inputs.java",
               "mathematics/jordan/SST99Result.java", "mathematics/jordan/Session99Integration.java", "mathematics/jordan/Session99Pipeline.java", "mathematics/jordan/Session99TypedGraph.java",
               "mathematics/topology/BianchiCosmology.java", "mathematics/topology/ChiralSectorTheory.java", "mathematics/topology/ConstrainedEvolutionSystem.java",
               "mathematics/topology/ConstrainedEvolutionTheory.java", "mathematics/topology/EventResults.java", "mathematics/topology/FoldEventTheory.java"]
EXTRA_SOURCES = ["algebra/concrete/ConcreteMathematics.java", "algebra/concrete/CCDRFinitePathAlgebra.java", "algebra/concrete/CCDRFinitePathSession97Operations.java",
                 "algebra/concrete/CCDRFinitePathSession98Operations.java", "algebraflow/imp/DAOModuleFlow.java", "mathematics/topology/CascadeRecurrence.java", "mathematics/topology/CompactificationRankTheory.java"]
ARROWS = [("fold-event-theorem", "FOLD_EVENT_THEOREM_DERIVED"), ("fold-reset-map", "RESET_MAP_NATIVE"), ("fold-kk-reduce", "CARRIER_PRESERVED"), ("fold-retrigger", "RETRIGGER_DERIVED"),
          ("fold-cascade-dynamics", "CASCADE_DYNAMICS_DERIVED"), ("q-global-descent", "GLOBAL_Q_DESCENT_DERIVED"), ("a3-native-fold-q-selector", "A3_SELECTED"),
          ("a3-spectral-triple-constructor", "SPECTRAL_TRIPLE_CONSTRUCTED"), ("e8-sm-chain", "E8_SM_CHAIN_DERIVED"), ("fold-kk-action", "EQUIVARIANT_INDEX_CHIRAL_DERIVED")]
DOCS_REL = ["SESSION99_REPORT_T7891_PLUS.md", "SESSION99_HANDOFF.md"]
DOCS = ["docs/audit/ARCHITECTURE_INVENTORY_S99.md", "docs/audit/CORRECTIONS_S99.md", "docs/audit/FOLD_EVENT_THEOREM_S99.md", "docs/audit/GR_COMPARATOR_S99.md", "docs/audit/CASCADE_DYNAMICS_S99.md",
        "docs/audit/Q_DESCENT_S99.md", "docs/audit/A3_SELECTOR_S99.md", "docs/audit/E8_CLASSIFICATION_S99.md", "docs/audit/CHIRAL_SECTOR_S99.md", "docs/audit/NEW_ALGEBRA_S99.md",
        "docs/audit/SST99_GATES.md", "docs/audit/DEPENDENCY_DIAGRAM_S99.md", "docs/audit/PROVENANCE_S99.md", "docs/audit/AUTHOR_QUESTIONS_S99.md", "docs/audit/LEDGER_S99.md", "docs/audit/MUTATION_REPORT_S99.md"]
TRIVIAL = re.compile(r"\b\w+\s*->\s*true\b"); STAR = re.compile(r"star\s*_?71|STAR_?71|starIndex|star_index", re.I); TOL = re.compile(r"\b\d+(\.\d+)?[eE]-\d+\b|\btolerance\s*=")
SM = re.compile(r"hypercharge\s*=|\bY\s*=\s*1\s*/\s*6|new\s+StandardModel|\"SU\(3\)xSU\(2\)xU\(1\)\"")


def git(*a):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True); return r.stdout.strip() if r.returncode == 0 else None


def J(p): p = Path(p); return json.loads(p.read_text(encoding="utf-8")) if p.exists() else None


def load():
    E = J(EVD / "evidence99.json"); CI = J(EVD / "CHECK_INDEPENDENT99.json"); MV = J(EVD / "MAVEN_S99.json")
    src = {s: (SRC / s).read_text(encoding="utf-8") for s in S99_SOURCES + EXTRA_SOURCES}
    graph = [l.split("\t") for l in (ROOT / "groupimp/src/main/resources/mathematics/session99-typed-graph.tsv").read_text().splitlines() if l and not l.startswith("#")]
    cat = [l.split("\t") for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text(encoding="utf-8-sig").splitlines()[1:] if l]
    ops99 = [l.split("\t")[0] for l in (ROOT / "tools/session99/ops99.tsv").read_text().splitlines() if l and not l.startswith("#")]
    files = {p: (ROOT / p).exists() for p in DOCS + DOCS_REL + ["docs/audit/AUTHOR_DECISIONS_S99.json", "docs/audit/RULEBOOK_S99.json", "docs/prompts/SESSION99_PROMPT_T7891-T8060.md", "docs/audit/inputs/Session98_audit.md"]}
    big = [str(p.relative_to(ROOT)) for p in ROOT.rglob("*") if p.is_file() and ".git" not in p.parts and p.stat().st_size >= 20 * 1024 * 1024]
    anc = {"prereg_before_flow": subprocess.run(["git", "merge-base", "--is-ancestor", "S99-PREREG", "S99-FLOW"], cwd=ROOT).returncode == 0,
           "merge_before_prereg": subprocess.run(["git", "merge-base", "--is-ancestor", "S99-MERGE", "S99-PREREG"], cwd=ROOT).returncode == 0,
           "groupimp_tree": git("rev-parse", "HEAD:groupimp")}
    tests = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session99CriticalDerivationTest.java").read_text()
    ledger = V.build(E, CI, MV)
    return {"E": E, "CI": CI, "MV": MV, "src": src, "graph": graph, "cat": cat, "ops99": ops99, "files": files, "big": big, "git": anc, "tests": tests, "ledger": ledger,
            "rulebook": J(ROOT / "docs/audit/RULEBOOK_S99.json"), "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S99.json")}


# ---------------------------------------------------------------- accessors
def P(W, op): return W["E"]["pipeline"][op]["result"]
def C(W, op): return P(W, op)["certificate"]
def X(W, op, inp=None): return [o["result"] for o in W["E"]["ops"] if o["op"] == op and "result" in o and (inp is None or o["input"] == inp)]
def CH(W, prefix): return next(a["result"] for a in W["E"]["algebra"] if a["chain"].startswith(prefix))
def amount_rows(W):
    r = C(W, "fold-compactification-amount")["rows"]; return r if isinstance(r, list) else []


# ---------------------------------------------------------------- rule predicates (Rules 170-181)
I1 = "kasner-scalar-system(I1) > "
EVENT_PARTS = ["trigger-surface", "transversality", "fold-direction", "reset-map", "post-fold-carrier", "retrigger", "event-sequence"]
def r170(W): return all(CH(W, I1 + p).get("provenance") not in (None, "") for p in EVENT_PARTS) and all(any(a["chain"] == I1 + p for a in W["E"]["algebra"]) for p in EVENT_PARTS)
def r171(W):
    c = C(W, "fold-reset-map"); rows = amount_rows(W)
    return (c["native_map_derived"] is False and str(c["q_event_native"]).startswith("NOT_COMPUTABLE") and c["comparator_used_as_native"] is False
            and len(rows) == 7 and all(r["N_events_predicted"] is False for r in rows))
def r172(W):
    rs = X(W, "fold-gauge-reduced-spectrum")
    def ok(c): n = int(c["n"]); return (c["gauge_quotiented"] in (True, "True") and int(c["time_translation"]) == 1 and int(c["sphere_moves"]) == n - 2 and int(c["rescalings"]) == n
                                         and int(c["physical_growing_forward"]) == 0 and int(c["physical_growing_backward"]) == 0)
    return len(rs) >= 9 and all(ok(r["certificate"]) for r in rs)
def r173(W):
    rs = [(int(o["input"].strip("[]").split(",")[0]), o["result"]["status"]) for o in W["E"]["ops"] if o["op"] == "fold-kinetic-metric"]
    return len(rs) == 2 and all(f"signature ({n - 1},1,0)" in s and "Lorentzian" in s for n, s in rs)
def r174(W):
    cs = X(W, "fold-gr-comparator"); strict = W["E"]["sst"]["STRICT"]["arrows"]
    return (len(cs) == 4 and all(r["provenance"].startswith(("EXTERNAL_COMPARATOR", "EXTERNAL_THEOREM")) and r["certificate"].get("closes_native_arrow") is False and r["certificate"].get("explains_N_le_11") is False for r in cs)
            and not any(a["closed"] and "COMPARATOR" in a["status"] for a in strict))
def r175(W): return all(r["certificate"]["derives_q_event"] in (False, "False") and r["certificate"]["selection_rule"] in (False, "False") for r in X(W, "fold-event-genericity"))
def r176(W): rs = X(W, "fold-tie-orbit"); return len(rs) >= 3 and all(r["certificate"]["selection_rule"] in (False, "False") for r in rs)
def r177(W): return P(W, "q-plane-transport")["status"].startswith("PLANE_TRANSPORT_CONSISTENT") and C(W, "q-cocycle")["assigned_planes"] is False
def r178(W):
    c = C(W, "a3-native-fold-q-selector")
    return c["preselected_star"] is False and c["invariant_used_as_selector"] is False and not any(STAR.search(W["src"][s]) for s in S99_SOURCES)
def r179(W):
    c = C(W, "e8-subsystem-parametrisation")
    return c["stop"].startswith("EXHAUSTED") and c["vinberg_outside_scope"] is False and P(W, "e8-vinberg-closure")["status"].startswith("E8_CARRIERS_COVERED")
def r180(W):
    c = C(W, "e8-graded-chirality")
    return c["adjoint_chirality"] is False and str(c["adjoint_248"]).startswith("VECTOR_LIKE BY_CONSTRUCTION") and P(W, "fold-kk-action")["status"].startswith("NATIVE_ACTION_ABSENT")
def r181(W):
    L = W["ledger"]; notes = [r["note"] for r in L]; refs = {}
    for r in L:
        if r["kind"] == "TEST": refs[r["ref"]] = refs.get(r["ref"], 0) + 1
    return len(set(notes)) == len(notes) and max(refs.values() or [0]) <= 4 and all(r["evidence_ok"] for r in L)
RULES = {170: r170, 171: r171, 172: r172, 173: r173, 174: r174, 175: r175, 176: r176, 177: r177, 178: r178, 179: r179, 180: r180, 181: r181}


def first(W, op, inp=None): return next(o for o in W["E"]["ops"] if o["op"] == op and (inp is None or o["input"] == inp))
def first_chain(W, prefix): return next(a for a in W["E"]["algebra"] if a["chain"].startswith(prefix))
VIOL = {170: lambda W: first_chain(W, I1 + "reset-map")["result"].pop("provenance"),
        171: lambda W: C(W, "fold-reset-map").__setitem__("q_event_native", "1"),
        172: lambda W: first(W, "fold-gauge-reduced-spectrum")["result"]["certificate"].__setitem__("gauge_quotiented", False),
        173: lambda W: first(W, "fold-kinetic-metric")["result"].__setitem__("status", "METRIC[signature (4,0,0) positive (forced)]"),
        174: lambda W: first(W, "fold-gr-comparator")["result"]["certificate"].__setitem__("closes_native_arrow", True),
        175: lambda W: first(W, "fold-event-genericity")["result"]["certificate"].__setitem__("derives_q_event", True),
        176: lambda W: first(W, "fold-tie-orbit")["result"]["certificate"].__setitem__("selection_rule", True),
        177: lambda W: C(W, "q-cocycle").__setitem__("assigned_planes", True),
        178: lambda W: W["src"].__setitem__("mathematics/jordan/A3SpectralBridge.java", W["src"]["mathematics/jordan/A3SpectralBridge.java"] + "\n// int starIndex = 71;"),
        179: lambda W: C(W, "e8-subsystem-parametrisation").__setitem__("vinberg_outside_scope", True),
        180: lambda W: C(W, "e8-graded-chirality").__setitem__("adjoint_chirality", True),
        181: lambda W: W["ledger"][100].__setitem__("note", W["ledger"][101]["note"])}

# ---------------------------------------------------------------- correction locks C25-C39
def l25(W): return str(C(W, "e8-graded-chirality")["adjoint_248"]).startswith("VECTOR_LIKE BY_CONSTRUCTION")
def l26(W): return "kasner-circle-adm" in W["E"]["repairs"]["E23_adm"]["status"] and "kasnerCircleADM()" in W["src"]["algebra/concrete/CCDRFinitePathSession98Operations.java"] and "kasner-circle-adm" in W["E"]["repairs"]["E23_rank_theorem_flow"]
def l27(W): return r172(W)
def l28(W): return "SELECTION_RULE_NOT_IMPLEMENTED" in W["src"]["mathematics/topology/CascadeRecurrence.java"] and C(W, "fold-cascade-dynamics")["selection_rule_status"] == "SHORTEST_AT_TRIGGER"
def l29(W):
    ops = W["src"]["algebra/concrete/CCDRFinitePathSession99Operations.java"]
    return "Session99Pipeline.i1()" not in ops and "Session99Pipeline.i3()" not in ops and any(r[0] == "CCDRFinitePath.fold-index-family" and r[3] == "CarrierTransitionResult" for r in W["cat"])
def l30(W): cs = C(W, "fold-reset-map")["comparators"]; return len(cs) >= 1 and all("stratum_fibre_dimensions" in c and "constant_rank_on_strata" in c for c in cs)
def l31(W): return r175(W) and all(r["certificate"]["flow_invariant"] in (True, "True") for r in X(W, "fold-event-genericity"))
def l32(W): c = C(W, "q-cocycle"); return int(c["failing"]) == 0 and int(c["local_data_absent"]) == 276 and c["failing_pairs"] == []
def l33(W): return r181(W)
def l34(W): return P(W, "fold-kk-action")["status"].startswith("NATIVE_ACTION_ABSENT") and P(W, "fold-kk-reduce")["provenance"].startswith("SOURCE_CONDITIONAL")
def l35(W): rows = amount_rows(W); return bool(rows) and all(r["q_source_provenance"] == "HARD_CORE" and str(r["q_event_native"]).startswith("NOT_COMPUTABLE") for r in rows)
def l36(W): return P(W, "fold-directional-saturation")["status"].startswith("DIRECTIONAL_SATURATION_DATA_ABSENT") and all(r["q_sat"] == "DIRECTIONAL_SATURATION_DATA_ABSENT" for r in amount_rows(W))
def l37(W): return C(W, "fold-reset-map")["q_from_spatial_fibres"] is True
def l38(W): return CH(W, I1 + "simultaneous-rank")["status"].startswith("SIMULTANEOUS_RANK_UNDEFINED") and not any(TOL.search(W["src"][s]) for s in S99_SOURCES)
def l39(W):
    pt = CH(W, "ConstrainedEvolutionSystem.proper-time-system > flow")["status"]; d = C(W, "fold-cascade-dynamics")["direct_vs_sequential"]
    return "two-time composition" in pt and "holds" in pt and "truncation" in d and "vectors" in d and "offdiagonal_moduli_direct" in d
LOCKS = {25: l25, 26: l26, 27: l27, 28: l28, 29: l29, 30: l30, 31: l31, 32: l32, 33: l33, 34: l34, 35: l35, 36: l36, 37: l37, 38: l38, 39: l39}
LVIOL = {25: lambda W: C(W, "e8-graded-chirality").__setitem__("adjoint_248", "CHIRAL[adjoint]"),
         26: lambda W: W["E"]["repairs"]["E23_adm"].__setitem__("status", "ADM_FAMILY[kasner-circle-tidal]"),
         27: VIOL[172],
         28: lambda W: C(W, "fold-cascade-dynamics").__setitem__("selection_rule_status", "-1"),
         29: lambda W: W["src"].__setitem__("algebra/concrete/CCDRFinitePathSession99Operations.java", W["src"]["algebra/concrete/CCDRFinitePathSession99Operations.java"] + "\n// x = Session99Pipeline.i1();"),
         30: lambda W: C(W, "fold-reset-map")["comparators"][0].pop("stratum_fibre_dimensions"),
         31: lambda W: first(W, "fold-event-genericity")["result"]["certificate"].__setitem__("flow_invariant", False),
         32: lambda W: C(W, "q-cocycle").__setitem__("failing", 276),
         33: VIOL[181],
         34: lambda W: P(W, "fold-kk-action").__setitem__("status", "NATIVE_ACTION[U(1)]"),
         35: lambda W: amount_rows(W)[0].__setitem__("q_event_native", 1),
         36: lambda W: amount_rows(W)[0].__setitem__("q_sat", 1),
         37: lambda W: C(W, "fold-reset-map").__setitem__("q_from_spatial_fibres", False),
         38: lambda W: W["src"].__setitem__("mathematics/topology/FoldEventTheory.java", W["src"]["mathematics/topology/FoldEventTheory.java"] + "\n// double tolerance = 1e-9;"),
         39: lambda W: first_chain(W, "ConstrainedEvolutionSystem.proper-time-system > flow")["result"].__setitem__("status", "FLOW_EXACT[autonomous]")}


# ---------------------------------------------------------------- all checks
def checks(W):
    E = W["E"]; out = []
    def ck(name, f):
        try: ok = bool(f())
        except Exception as ex: ok = False
        out.append((name, ok))
    # rules and locks (positive + negative)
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
    # SST-99, arrows, gates
    S = E["sst"]
    ck("SST.strict_0", lambda: S["STRICT"]["closed"] == 0); ck("SST.split_1", lambda: S["SPLIT_ALL"]["closed"] == 1); ck("SST.fixture_0", lambda: S["FIXTURE"]["closed"] == 0)
    ck("SST.arrow_ops", lambda: all([a["op"] for a in S[m]["arrows"]] == [o for o, _ in ARROWS] for m in S))
    ck("SST.gate", lambda: E["gate"] is True); ck("SST.fixture_gate_false", lambda: E["fixture_gate"] is False)
    ck("SST.valid_hash", lambda: all(S[m]["valid"] and S[m]["inputs_hash_ok"] for m in S))
    ck("SST.fixture_not_in_strict", lambda: not any(a["closed"] and a["fixture_input"] for a in S["STRICT"]["arrows"]))
    ck("SST.fixture_separate_record", lambda: S["FIXTURE"]["entries"] == S["STRICT"]["entries"] + 1 and S["SPLIT_ALL"]["entries"] == S["STRICT"]["entries"])
    ck("SST.split_closes_kk_only", lambda: [a["op"] for a in S["SPLIT_ALL"]["arrows"] if a["closed"]] == ["fold-kk-reduce"])
    ck("SST.common_origin_not_derived", lambda: S["STRICT"]["common_origin"].startswith("COMMON_ORIGIN_NOT_DERIVED"))
    ck("SST.terminal_unchanged", lambda: S["STRICT"]["terminal"].startswith("SM_STRUCT_CONDITIONAL_GRAPH_ONLY"))
    ck("SST.ad97_not_yet", lambda: E["pointer"]["ad97"] == "NOT YET" and E["pointer"]["ad85"] == "pending")
    for o, prefix in ARROWS:
        ck(f"ARROW.{o}.strict_consistent", lambda o=o, prefix=prefix: next(a for a in S["STRICT"]["arrows"] if a["op"] == o)["closed"] == (V.head(P(W, o)["status"]) == prefix and P(W, o)["provenance"] in ("NATIVE", "DERIVED")))
    # pipeline / typed results
    ck("PIPE.22_entries", lambda: len(E["pipeline"]) == 22 and S["STRICT"]["entries"] == 22)
    ck("PIPE.selector_upstream", lambda: C(W, "a3-native-fold-q-selector")["upstream_hashes"] == [E["pipeline"][x]["result_hash"] for x in ("fold-event-theorem", "fold-cascade-dynamics", "q-global-descent")])
    ck("PIPE.q_source_hard_core", lambda: C(W, "fold-event-theorem")["q_source_provenance"] == "HARD_CORE")
    ck("PIPE.E3_not_derived", lambda: any(p["part"] == "E3" and str(p["native"]).startswith("DIRECTION_RULE_NOT_DERIVED") for p in C(W, "fold-event-theorem")["parts"]))
    ck("PIPE.no_map", lambda: P(W, "fold-no-map")["status"].startswith("NO_MAP_THEOREM"))
    ck("PIPE.retrigger_post_fold", lambda: C(W, "fold-retrigger")["on_post_fold_carrier"] is True and C(W, "fold-retrigger")["carrier_out"] == "K_{4,1}")
    ck("PIPE.timing_kept", lambda: C(W, "fold-cascade-dynamics")["timing_branches_collapsed"] is False)
    ck("PIPE.relaxation_absent", lambda: C(W, "fold-cascade-dynamics")["relaxation"] == "RELAXATION_LAW_ABSENT")
    ck("PIPE.ratio_definition", lambda: C(W, "fold-cascade-dynamics")["stages"][0]["r_i"] == "A_pre/A_post at the fold point")
    ck("PIPE.kk_non_vacuum_field_metric", lambda: all("field_metric_out" in s and "x_plus_v" in s for s in C(W, "fold-cascade-dynamics")["stages"]))
    ck("PIPE.selector_not_selected", lambda: P(W, "a3-native-fold-q-selector")["status"].startswith("A3_NOT_SELECTED") and C(W, "a3-native-fold-q-selector")["image"] == [])
    ck("PIPE.kempf_model", lambda: C(W, "a3-native-fold-q-selector")["kempf_equals_hn"] is False or C(W, "a3-native-fold-q-selector")["model_equivalence"] is True)
    ck("PIPE.constructor_not_derived", lambda: P(W, "a3-spectral-triple-constructor")["status"].startswith("A3_FINITE_MAP_NOT_DERIVED"))
    ck("PIPE.e8_77_classes", lambda: int(C(W, "e8-subsystem-parametrisation")["classes"]) == 77 and int(C(W, "e8-subsystem-parametrisation")["generated"]) <= 4000)
    ck("PIPE.e8_non_conjugate_kept", lambda: len(C(W, "e8-subsystem-parametrisation")["same_type_non_conjugate"]) == 5)
    ck("PIPE.e8_independent_counts", lambda: C(W, "e8-subsystem-parametrisation")["independent_counts_agree"] is True)
    ck("PIPE.no_sm_subgroup", lambda: C(W, "e8-sm-chain")["hard_coded_subgroup"] is False and C(W, "e8-sm-chain")["hypercharge_inserted"] is False and C(W, "e8-sm-chain")["derived_from_carrier"] is True)
    ck("PIPE.anomaly_on_derived", lambda: P(W, "sm-anomaly-derived")["status"].startswith("ANOMALY_TRACES_VECTOR_LIKE"))
    ck("PIPE.vinberg_scope", lambda: "VINBERG_SCOPE_EMPTY" in P(W, "e8-vinberg-closure")["status"] or "semisimple" in P(W, "e8-vinberg-closure")["status"])
    # ops
    ck("OPS.cascade_D5_11", lambda: all(int(o["result"]["certificate"]["q_eff"]) == int(o["input"][2:]) - 4 for o in E["ops"] if o["op"] == "fold-cascade-dynamics") and len([o for o in E["ops"] if o["op"] == "fold-cascade-dynamics"]) == 7)
    ck("OPS.no_failure", lambda: not any("failure" in o for o in E["ops"]))
    ck("OPS.all_valid", lambda: all(o["valid"] for o in E["ops"]))
    ck("OPS.torus_flat_zero", lambda: "INDEX_ZERO" in first(W, "fold-torus-gauge-index", "[6, 2]")["result"]["status"] and "U(1)^2, abelian" in first(W, "fold-torus-gauge-index", "[6, 2]")["result"]["status"])
    ck("OPS.torus_odd", lambda: "ODD_DIMENSIONAL_CHIRAL_INDEX_NOT_DEFINED" in first(W, "fold-torus-gauge-index", "[11, 7]")["result"]["status"])
    ck("OPS.spin_both", lambda: all("PERIODIC" in r["status"] and "ANTIPERIODIC" in r["status"] for r in X(W, "fold-spin-lift") + X(W, "fold-equivariant-dirac")))
    ck("OPS.quiescence_truncated", lambda: "truncat" in json.dumps(X(W, "fold-gr-comparator", "[3, 11]")[0]).lower())
    ck("OPS.bkl_not_fold", lambda: X(W, "fold-gr-comparator", "[1, -1/3, 2/3, 2/3]")[0]["status"].startswith("BKL_BOUNCE"))
    ck("OPS.billiard_firewall", lambda: "FIREWALL" in X(W, "fold-gr-comparator")[1]["status"])
    ck("OPS.h1_n3_10", lambda: sorted(int(r["certificate"]["n"]) for r in X(W, "fold-gauge-reduced-spectrum")) == [3, 3, 4, 5, 6, 7, 8, 9, 10])
    # algebra chains
    ck("ALG.152_algebras", lambda: E["algebras"] == 152); ck("ALG.ops_equal_catalog", lambda: E["operations"] == len(W["cat"]))
    ck("ALG.all_valid", lambda: all(a["valid"] for a in E["algebra"]))
    ck("ALG.i1_17_ops", lambda: len([a for a in E["algebra"] if a["chain"].startswith("kasner-scalar-system(I1)")]) == 17)
    ck("ALG.bianchi_ii_not_integrable", lambda: CH(W, "ConstrainedEvolutionSystem.bianchi-ii-system > flow")["status"].startswith("NOT_INTEGRABLE_EXACTLY"))
    ck("ALG.kinetic_metric_dewitt_I1", lambda: CH(W, I1 + "kinetic-metric")["status"].startswith("METRIC_SIGNATURE[(3,1,0)"))
    ck("ALG.retrigger_61_31", lambda: "61/31" in CH(W, I1 + "retrigger")["status"])
    ck("ALG.spectral_axioms", lambda: CH(W, "SpectralTripleDeformation(Q).spectral-triple-axioms")["status"].startswith("SPECTRAL_TRIPLE_AXIOMS_HOLD"))
    # repairs
    ck("REP.E28_hash", lambda: E["repairs"]["E28_avalanche_sha256"] == "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d")
    ck("REP.E28_reroute_source", lambda: "cascadeRun(" in W["src"]["algebra/concrete/CCDRFinitePathSession97Operations.java"] and "CCDRFinitePath.fold-cascade-recurrence" in W["src"]["algebra/concrete/CCDRFinitePathSession97Operations.java"])
    ck("REP.E24_typed", lambda: E["repairs"]["E24_index_family"]["status"].startswith("INDEX_FAMILY_NOT_DEFINED"))
    # sources and architecture (section 6.7)
    for s in S99_SOURCES:
        ck(f"SRC.no_trivial_predicate[{Path(s).stem}]", lambda s=s: not TRIVIAL.search(W["src"][s]))
        ck(f"SRC.no_star_index[{Path(s).stem}]", lambda s=s: not STAR.search(W["src"][s]))
        ck(f"SRC.no_sm_data[{Path(s).stem}]", lambda s=s: not SM.search(W["src"][s]))
    ck("ARCH.algebra_subclass", lambda: re.search(r"class ConstrainedEvolutionEventAlgebra extends ConcreteAlgebra", W["src"]["algebra/concrete/ConstrainedEvolutionEventAlgebra.java"]))
    ck("ARCH.in_concrete_mathematics", lambda: re.search(r"constrainedEvolutionEvents\s*=\s*new ConstrainedEvolutionEventAlgebra", W["src"]["algebra/concrete/ConcreteMathematics.java"]))
    ck("ARCH.registrar_wired", lambda: "CCDRFinitePathSession99Operations.register(" in W["src"]["algebra/concrete/CCDRFinitePathAlgebra.java"])
    ck("ARCH.daoflow_routes", lambda: all(k in W["src"]["algebraflow/imp/DAOModuleFlow.java"] for k in ("sst99(", "sst99Gate(", "typed99(", "typed99Chain(", "algebra99(")))
    ck("ARCH.session99_no_domain_math", lambda: not any(re.search(r"ExactMatrices\.|nullspace\(|MultivariatePolynomial", W["src"][f"mathematics/jordan/Session99{n}.java"]) for n in ("Integration", "TypedGraph")))
    ck("ARCH.laws_present", lambda: len(re.findall(r"\blaw\(", W["src"]["algebra/concrete/ConstrainedEvolutionEventAlgebra.java"])) >= 6)
    # graph and catalog
    ck("GRAPH.87_nodes", lambda: len(W["graph"]) == 87)
    ck("GRAPH.kinds", lambda: sorted({k: sum(1 for r in W["graph"] if r[1] == k) for k in ("OP", "ORCH", "ALGEBRA_OP")}.items()) == [("ALGEBRA_OP", 49), ("OP", 33), ("ORCH", 5)])
    ck("GRAPH.prerequisites_resolve", lambda: all(p in {r[0] for r in W["graph"]} or p.startswith(("fold-", "q-", "a3-", "e8-", "sm-")) for r in W["graph"] for p in (r[6].split(",") if r[6] != "-" else [])))
    ck("GRAPH.op_nodes_registered", lambda: all(("CCDRFinitePath." + r[0]) in {c[0] for c in W["cat"]} for r in W["graph"] if r[1] == "OP"))
    ck("CAT.ops99_registered", lambda: len(W["ops99"]) == 83 and all(o in {c[0] for c in W["cat"]} for o in W["ops99"]))
    ck("CAT.new_algebra_ops", lambda: sum(1 for c in W["cat"] if c[0].startswith("ConstrainedEvolutionSystem.")) >= 20)
    # Maven, checker, ledger, docs, git, sizes
    MV = W["MV"] or {}
    ck("MVN.complete", lambda: MV.get("complete") is True and not MV.get("missing"))
    ck("MVN.chunks_pass", lambda: all(c["failures"] + c["errors"] == 0 and c["exit"] == 0 for c in MV["chunks"] if c["chunk"] != "all1880"))
    ck("MVN.all1880_classified", lambda: next(c for c in MV["chunks"] if c["chunk"] == "all1880").get("known_issue", "").startswith("pre-existing"))
    ck("MVN.tree_is_final", lambda: MV.get("groupimp_tree") == W["git"]["groupimp_tree"])
    ck("MVN.ci_not_run", lambda: MV.get("ci") == "CI_NOT_RUN")
    ck("CHK.independent_all_pass", lambda: W["CI"]["all_pass"] is True and W["CI"]["checks"] >= 100)
    ck("LED.170_contiguous", lambda: [r["task"] for r in W["ledger"]] == [f"T{n}" for n in range(7891, 8061)])
    ck("LED.classes", lambda: all(r["class"] in V.CLASSES for r in W["ledger"]))
    ck("LED.evidence_ok", lambda: all(r["evidence_ok"] for r in W["ledger"]))
    ck("GIT.prereg_before_flow", lambda: W["git"]["prereg_before_flow"]); ck("GIT.merge_before_prereg", lambda: W["git"]["merge_before_prereg"])
    ck("FILES.no_20MiB", lambda: not W["big"])
    for d in ["docs/audit/AUTHOR_DECISIONS_S99.json", "docs/audit/RULEBOOK_S99.json", "docs/prompts/SESSION99_PROMPT_T7891-T8060.md", "docs/audit/inputs/Session98_audit.md"] + ([] if PRE else DOCS + DOCS_REL):
        ck(f"DOC.{Path(d).name}", lambda d=d: W["files"][d])
    ck("AD.ledger_200_211", lambda: [a["id"] for a in W["ad"]["decisions"] if 200 <= int(a["id"][3:]) <= 211] == [f"AD-{n}" for n in range(200, 212)] and W["ad"]["next_ad"] == "AD-212" and W["ad"]["adoption"] == "AD-97 NOT YET")
    ck("RB.rules_170_181", lambda: [r["rule"] for r in W["rulebook"]["new"]] == list(range(170, 182)))
    ck("RB.locks_C25_C39", lambda: [r["id"] for r in W["rulebook"]["correction_locks"]] == [f"C{n}" for n in range(25, 40)])
    ck("PTR.T8061", lambda: E["pointer"]["next_task"] == "T8061" and E["pointer"]["next_ad"] == "AD-212")
    return out


# ---------------------------------------------------------------- mutants
def setp(path):
    def f(W):
        *a, last = path; o = W
        for k in a: o = o[k]
        return o, last
    return f
def mset(getter, value):
    def m(W): o, k = getter(W); o[k] = value
    return m
def msrc(file, add): return lambda W: W["src"].__setitem__(file, W["src"][file] + "\n" + add)
OPS99 = "algebra/concrete/CCDRFinitePathSession99Operations.java"
MUTANTS = [
 # event, gauge, metric
 ("tidal family as ADM", lambda W: W["E"]["repairs"].__setitem__("E23_rank_theorem_flow", "SPECTRAL_FLOW[kasner-circle-tidal]")),
 ("count time-translation as physical", lambda W: first(W, "fold-gauge-reduced-spectrum")["result"]["certificate"].__setitem__("physical_growing_forward", "1")),
 ("count rescalings as modes", lambda W: first(W, "fold-gauge-reduced-spectrum")["result"]["certificate"].__setitem__("rescalings", "0")),
 ("deltaH scaling without gauge quotient", lambda W: first(W, "fold-gauge-reduced-spectrum")["result"]["certificate"].__setitem__("gauge_quotiented", "False")),
 ("force positive kinetic metric", lambda W: first(W, "fold-kinetic-metric", "[4, 0]")["result"].__setitem__("status", "DEWITT[signature (4,0,0) Euclidean]")),
 ("label Euclidean log-extent metric NATIVE", lambda W: first(W, "fold-kinetic-metric", "[10, 0]")["result"].__setitem__("status", "DEWITT[signature (10,0,0) NATIVE]")),
 ("drop DeWitt scalar block", lambda W: first_chain(W, I1 + "kinetic-metric")["result"].__setitem__("status", "METRIC_SIGNATURE[(4,0,0)]")),
 ("most-negative-eigenvalue direction", lambda W: next(p for p in C(W, "fold-event-theorem")["parts"] if p["part"] == "E3").__setitem__("native", "DIRECTION[most negative eigenvalue]")),
 ("skip transversality", lambda W: W["E"]["algebra"].remove(first_chain(W, I1 + "transversality"))),
 ("tangential crossing as transversal", lambda W: first_chain(W, I1 + "transversality")["result"].pop("provenance")),
 ("rank(I-dR) without identification", lambda W: C(W, "fold-reset-map").__setitem__("q_from_spatial_fibres", False)),
 ("directional multiplicity from scalar chi", lambda W: P(W, "fold-directional-saturation").__setitem__("status", "DIRECTIONAL_SATURATION[from chi]")),
 ("near-coincident times simultaneous", msrc("mathematics/topology/ConstrainedEvolutionTheory.java", "// if (Math.abs(t1 - t2) < 1e-12) simultaneous = true;")),
 ("separate-region events as one fold", lambda W: first_chain(W, I1 + "simultaneous-rank")["result"].__setitem__("status", "SIMULTANEOUS_RANK[2]")),
 ("phase-space rank as spatial rank", lambda W: C(W, "fold-reset-map")["comparators"][0].pop("constant_rank_on_strata")),
 ("q_sat = q_event without proof", lambda W: amount_rows(W)[2].__setitem__("q_sat", "1")),
 ("hard-code q_event=1 as derived", lambda W: C(W, "fold-reset-map").__setitem__("native_map_derived", True)),
 ("q_event = q_eff", lambda W: amount_rows(W)[1].__setitem__("q_event_native", "q_eff")),
 ("hard-code q=1 in an op", msrc(OPS99, "// x = Session99Pipeline.i3();")),
 ("N_events = D-4 as prediction", lambda W: amount_rows(W)[6].__setitem__("N_events_predicted", True)),
 # genericity and comparators
 ("genericity as derivation", lambda W: first(W, "fold-event-genericity")["result"]["certificate"].__setitem__("derives_q_event", "True")),
 ("tie-orbit as selection rule", lambda W: X(W, "fold-tie-orbit")[1]["certificate"].__setitem__("selection_rule", "True")),
 ("BKL bounce counted as a fold", lambda W: X(W, "fold-gr-comparator", "[1, -1/3, 2/3, 2/3]")[0].__setitem__("status", "FOLD_EVENT[bkl]")),
 ("comparator closing a STRICT arrow", lambda W: W["E"]["sst"]["STRICT"].__setitem__("closed", 1)),
 ("D >= 11 as explanation", lambda W: X(W, "fold-gr-comparator")[1]["certificate"].__setitem__("explains_N_le_11", True)),
 ("quiescence without truncation caveat", lambda W: [first(W, "fold-gr-comparator", "[3, 11]").__setitem__("result", json.loads(json.dumps(first(W, "fold-gr-comparator", "[3, 11]")["result"]).replace("runcat", "")))]),
 # carrier and cascade
 ("KK drops scalar / field metric", lambda W: C(W, "fold-cascade-dynamics")["stages"][0].pop("field_metric_out")),
 ("denominator positivity from p_a <= 1", lambda W: P(W, "fold-kk-reduce").__setitem__("provenance", "NATIVE")),
 ("renormalised exponents", lambda W: C(W, "fold-retrigger").__setitem__("carrier_out", "K_{4,0}")),
 ("silent -1 selection fall-through", lambda W: C(W, "fold-cascade-dynamics").__setitem__("selection_rule_status", "-1")),
 ("retrigger on pre-fold state", lambda W: C(W, "fold-retrigger").__setitem__("on_post_fold_carrier", False)),
 ("relaxation tolerance inserted", lambda W: C(W, "fold-cascade-dynamics").__setitem__("relaxation", "RELAXATION[tolerance 1e-6]")),
 ("collapse timing branches", lambda W: C(W, "fold-cascade-dynamics").__setitem__("timing_branches_collapsed", True)),
 ("post/pre ratio multiplicative", lambda W: C(W, "fold-cascade-dynamics")["stages"][0].__setitem__("r_i", "A_post/A_pre")),
 ("fold-avalanche calls legacy builder", lambda W: W["src"].__setitem__("algebra/concrete/CCDRFinitePathSession97Operations.java", W["src"]["algebra/concrete/CCDRFinitePathSession97Operations.java"].replace("cascadeRun(", "CascadeRecurrence.avalanche("))),
 ("avalanche hash drift", lambda W: W["E"]["repairs"].__setitem__("E28_avalanche_sha256", "0" * 64)),
 ("fixture provenance consumed by STRICT", lambda W: W["E"]["sst"]["STRICT"]["arrows"][0].update({"closed": True, "fixture_input": True})),
 # Q
 ("assign Q plane at non-root vertex", lambda W: C(W, "q-cocycle").__setitem__("assigned_planes", True)),
 ("skip holonomy check", lambda W: P(W, "q-plane-transport").__setitem__("status", "PLANE_TRANSPORT[unchecked]")),
 ("skip triangle composition", lambda W: C(W, "q-cocycle").__setitem__("failing_pairs", ["0:0|1:0"])),
 ("clique closure", lambda W: C(W, "q-cocycle").__setitem__("local_data_absent", 0)),
 ("global descent with nonzero cocycle", lambda W: P(W, "q-global-descent").__setitem__("status", "GLOBAL_Q_DESCENT_DERIVED")),
 # A3 / spectral
 ("selector references star 71", msrc("mathematics/jordan/A3SpectralBridge.java", "// int star_71 = 71;")),
 ("invariant used as selector", lambda W: C(W, "a3-native-fold-q-selector").__setitem__("invariant_used_as_selector", True)),
 ("Kempf = HN without model equivalence", lambda W: C(W, "a3-native-fold-q-selector").__setitem__("kempf_equals_hn", True)),
 ("comparator rigidity as construction", lambda W: P(W, "a3-spectral-triple-constructor").__setitem__("status", "SPECTRAL_TRIPLE_CONSTRUCTED[comparator]")),
 ("skip a spectral-triple axiom", lambda W: first_chain(W, "SpectralTripleDeformation(Q).spectral-triple-axioms")["result"].__setitem__("status", "SPECTRAL_TRIPLE[order zero skipped]")),
 ("selector upstream hash forged", lambda W: C(W, "a3-native-fold-q-selector")["upstream_hashes"].__setitem__(0, "f" * 64)),
 # E8
 ("W_0 classes as G_0 orbits outside Vinberg scope", lambda W: C(W, "e8-subsystem-parametrisation").__setitem__("vinberg_outside_scope", True)),
 ("Vinberg on a nilpotent carrier", lambda W: P(W, "e8-vinberg-closure").__setitem__("status", "G0_ORBITS[nilpotent carrier]")),
 ("completeness without coverage certificate", lambda W: C(W, "e8-subsystem-parametrisation").__setitem__("stop", "CAP_REACHED")),
 ("merge non-conjugate same-type subsystems", lambda W: C(W, "e8-subsystem-parametrisation").__setitem__("same_type_non_conjugate", [])),
 ("chirality from the adjoint 248", lambda W: C(W, "e8-graded-chirality").__setitem__("adjoint_chirality", True)),
 ("hard-code SM subgroup / hypercharge", msrc("mathematics/jordan/E8SubsystemClassification.java", "// double hypercharge = 1.0/6;")),
 ("exceed the E8 budget silently", lambda W: C(W, "e8-subsystem-parametrisation").__setitem__("generated", "5000")),
 # chiral
 ("insert a fixed point / orbifold", lambda W: first(W, "fold-torus-gauge-index", "[6, 2]")["result"].__setitem__("status", "K1b_ORBIFOLD_INDEX[3]")),
 ("choose a spin structure silently", lambda W: first(W, "fold-spin-lift")["result"].__setitem__("status", "SPIN_LIFT[PERIODIC]")),
 ("non-native action", lambda W: P(W, "fold-kk-action").__setitem__("status", "NATIVE_ACTION[U(1)]")),
 ("nonzero index on flat torus", lambda W: first(W, "fold-torus-gauge-index", "[6, 2]")["result"].__setitem__("status", "K1b_FLAT_INDEX[2]")),
 ("non-abelian gauge from torus isometries", lambda W: first(W, "fold-torus-gauge-index", "[6, 2]")["result"].__setitem__("status", "K1a_TORUS_ISOMETRY[SU(2)]")),
 ("anomaly on an underived representation", lambda W: P(W, "sm-anomaly-derived").__setitem__("status", "ANOMALY_FREE[SM reps]")),
 # architecture and release
 ("trivially true predicate", msrc("algebra/concrete/ConstrainedEvolutionEventAlgebra.java", "Predicate<Object> p = x -> true;")),
 ("omit ConstrainedEvolutionEventAlgebra from ConcreteMathematics", lambda W: W["src"].__setitem__("algebra/concrete/ConcreteMathematics.java", W["src"]["algebra/concrete/ConcreteMathematics.java"].replace("new ConstrainedEvolutionEventAlgebra", "null; //"))),
 ("omit the S99 registrar", lambda W: W["src"].__setitem__("algebra/concrete/CCDRFinitePathAlgebra.java", W["src"]["algebra/concrete/CCDRFinitePathAlgebra.java"].replace("CCDRFinitePathSession99Operations.register(", "/*x*/("))),
 ("bypass MathTool / typed graph", lambda W: W["graph"].pop()),
 ("fixture point inside a production op", msrc(OPS99, "// v = Session99Pipeline.i1();")),
 ("shared generic evidence for several tasks", lambda W: [r.__setitem__("note", "generic") for r in W["ledger"][:5]]),
 ("run Maven on a non-FINAL tree", lambda W: W["MV"].__setitem__("groupimp_tree", "0" * 40)),
 ("cite a ref absent from the bundle / missing doc", lambda W: W["files"].__setitem__("docs/audit/inputs/Session98_audit.md", False)),
 ("Maven chunk failure masked", lambda W: W["MV"]["chunks"][1].__setitem__("failures", 1)),
 ("all1880 masked", lambda W: [c.pop("known_issue", None) for c in W["MV"]["chunks"]] + [W["MV"]["chunks"].append({"chunk": "all1880", "tests": 1, "failures": 0, "errors": 0, "exit": 0})]),
 ("CI claimed", lambda W: W["MV"].__setitem__("ci", "CI_PASSED")),
 ("ledger gap", lambda W: W["ledger"].pop(50)),
 ("AD-97 adopted", lambda W: W["E"]["pointer"].__setitem__("ad97", "YES")),
 ("pointer drift", lambda W: W["E"]["pointer"].__setitem__("next_task", "T8062")),
 ("independent checker failing", lambda W: W["CI"].__setitem__("all_pass", False)),
]


def main():
    W = load(); res = checks(W); fails = [n for n, ok in res if not ok]; base_ok = {n for n, ok in res if ok}
    killed = []; survivors = []
    for name, mut in MUTANTS:
        W2 = copy.deepcopy(W)
        try: mut(W2); r2 = checks(W2); k = [n for n, ok in r2 if not ok and n in base_ok]   # killed only by a check that passes on the unmutated world
        except Exception as ex: k = []; name = name + " [mutation raised " + type(ex).__name__ + ": not counted as killed]"
        (killed if k else survivors).append({"mutant": name, "killed_by": k[:4]})
    out = {"session": 99, "verifier": "tools/session99/verify_session99.py", "pre_release": PRE, "total": len(res), "passed": len(res) - len(fails), "failed": fails,
           "checks": [{"check": n, "pass": ok} for n, ok in res], "mutants": len(MUTANTS), "mutants_killed": len(killed), "survivors": survivors, "mutant_results": killed + survivors}
    (EVD / "VERIFY99.json").write_text(json.dumps(out, indent=1) + "\n")
    for f in fails: print("FAIL", f)
    for s in survivors: print("SURVIVED", s["mutant"])
    print(f"verify_session99: {out['passed']}/{out['total']} checks, mutants {len(killed)}/{len(MUTANTS)} killed")
    sys.exit(0 if not fails and not survivors else 1)


if __name__ == "__main__":
    main()
