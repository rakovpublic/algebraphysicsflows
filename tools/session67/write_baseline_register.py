"""Session 67 Part 1: writes docs/audit/TASK2121_PLUS_BASELINE.json (T2150, T2148, T2158) and
docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json (register v3, T2156/T2157/T2162-T2164/T2181/T2188/T2189).
Register v2 seed is embedded below (source: co-scientist-outputs/.../CCDR_extension_register_v2.json, outside the repository)."""
import json
import os

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
G = json.load(open(os.path.join(ROOT, "docs/audit/TASK2121_PLUS_TYPED_GRAPH.json")))
EV = "docs/audit/evidence/session67/"

V2 = [  # id, content, v2 necessity code, owner, layer, v2 evidence
    ("X1a", "Locality restricted to count/Regge actions (exclude higher hinge terms)", "F", "A", "L0", ["T1755", "T1759-T1762"]),
    ("X1b", "Choice of (kappa0, Delta) and phase; kappa4 critical; count action (k0,k41,k32)", "F", "A", "L0", ["T1752-T1758"]),
    ("X2", "Measure = M1 (labelled/|Aut| = 1/C(T)) extended to the non-stacked ensemble", "F", "A", "L0", ["T1763-T1770"]),
    ("X3", "Wick prescription alpha -> -alpha with a_s, a_t conventions", "F", "A", "L0", ["T1751", "T1762"]),
    ("X4", "Scale-setting datum", "F", "A", "L0", ["T1761", "T1795"]),
    ("X5", "Species lift: complexification or irreducible Q(sqrt5,sqrt13) transport", "S", "A+M", "L1", ["T1805-T1808", "T1608", "T1617"]),
    ("X6", "Carrier / product-grading premise (Axiom SS; J as product imaginary unit)", "S", "A+M", "L2", ["T911", "T1635"]),
    ("X7a", "Existence of gauge-covariant real first-order Majorana block (A_M)", "S", "A+M", "L3", ["T1557", "T1558"]),
    ("X7b", "Vacuum selects sigma != 0 (breaks B-L, fixes hypercharge ray)", "S", "M_else_A", "L3", ["T1629", "T1630", "T1725-T1732"]),
    ("X8", "Family source giving chiral index 3", "S", "M_else_A", "L5", ["T1563", "T1649-T1656", "T1592"]),
    ("X9", "Radion stabiliser (second potential term)", "S", "M_else_A", "L6", ["T1801-T1804", "T1562"]),
]
NEED = {"F": "SOME additional specification is logically required (underdetermination proven); the particular candidate option is NOT forced",
        "S": "scoped no-go only: a native derivation remains possible outside the tested construction"}
ALT = {
    "X1a": ["count/Regge action (candidate)", "hinge-local higher terms (curvature-squared, R^2-type)", "non-local terms"],
    "X1b": ["(kappa0, Delta) in the de Sitter phase with kappa4 critical (candidate)", "running coupling u(m) > u*(m) (Block C T2246)", "other phase"],
    "X2": ["M1 labelled/|Aut| = 1/C(T) (candidate; stacked PD iff u > u*(m), u* unbounded)", "M0 unlabelled (PD above its own threshold, singular at m = 1, u = 1)",
           "G1 (PD above its own threshold)", "G4 (never PD: excluded by exact certificate)", "all-layer M1 (no PD window from m = 2 with flips / m = 3)", "two-step transfer T^2 (trivially PSD; selects nothing)"],
    "X3": ["alpha -> -alpha with a_s, a_t conventions (candidate)", "other analytic continuation"],
    "X4": ["external scale datum (candidate)", "none (dimensionless predictions only)"],
    "X5": ["complexification + polarisation e+ (4 -> 2 tastes, Session 67)", "irreducible Q(sqrt5,sqrt13) transport (untested in Part 1)", "a further native 2 -> 1 reduction (OPEN)"],
    "X6": ["product D = D_KD(x)1 + Gamma_KD(x)D0 with algebra 1(x)A_F (first order holds)", "full algebra C(V)(x)A_F (first order fails; no unitary front/back J)", "other carrier"],
    "X7a": ["gauge-covariant real first-order Majorana block (candidate)", "none"],
    "X7b": ["sigma != 0 vacuum (candidate)", "sigma = 0 (B-L unbroken)"],
    "X8": ["flux / T^2 / genus family source (untested)", "round lens / Hopf (CLOSED: Lichnerowicz, positive scalar curvature)"],
    "X9": ["second potential term (candidate)", "derived two-term potential (Session 65 criterion; Part 2 Block H)"],
}
S67 = {
    "X2": ["F67-1 (T2126-T2130): M1 not PD at m = 4, u = 1", "T2209: sup u* = infinity (NO_GO_SCOPED at fixed coupling)", "T2220-T2222: M0/G1 thresholds, G4 never PD", "T2230: texts do not decide labelled vs unlabelled"],
    "X5": ["T2134/T2302: polarisation leaves 2 tastes (M_2(Q(i)))", "T2303: holonomies reduce the commutant to L"],
    "X6": ["F67-2/F67-A (T2131, T2293): native D0 anticommutes with Gamma_int; product grading native", "T2296: first order fails for C(V)(x)A_F"],
    "X8": ["T2135: round lens/Hopf sectors closed (Lichnerowicz)"],
    "X9": ["T2139: only declared radion parameter sets tested"],
    "X1a": ["T2138: count family 3-dimensional at fixed T", "T2181: upward-closure lemma"],
    "X1b": ["T2246: running coupling would belong here"],
}
SCOPE = {"X1a": "CDT count/Regge class, all m", "X1b": "P1 L0 couplings", "X2": "stacked and all-layer transfer, m <= 6 / m <= 3", "X3": "P1 L0", "X4": "P1 L0",
         "X5": "doubled KD carrier, face 5, alpha = 3/4, field Q(i)", "X6": "product with native D0, face 5, alpha = 3/4, CDT complex T = 3, m = 1",
         "X7a": "P1 L3", "X7b": "P1 L3", "X8": "P1 L5", "X9": "P1 L6"}
PROOF = {"X1a": "Show excluded hinge terms irrelevant at the chosen critical point, or keep as a declared choice",
         "X1b": "Locate a critical point natively or keep as declared choice", "X2": "Derive the measure from the CCDR texts or keep as declared choice; positivity does not select it",
         "X3": "Derive the Wick map natively (Part 2 Block D)", "X4": "Identify a native scale or declare the datum",
         "X5": "Derive 2 -> 1 taste reduction natively or keep the lift", "X6": "Derive the first-order/algebra choice natively", "X7a": "Construct the Majorana block natively",
         "X7b": "Derive sigma != 0 from a native potential", "X8": "Find a native family source with index 3", "X9": "Derive a stabilising second term"}


def main():
    single = G["load_bearing_single"]
    reg = {"schema": "ccdr-extension-register-v3", "session": "67 Part 1", "date": "2026-12-15", "basis_head": "2044a3f10b541b6b97930c2bd836ef13125d070c",
           "operation": "CCDRFinitePath.extension-register-67 (Session67TypedGraph)", "author_approved_all": False,
           "necessity_semantics": NEED, "note": "scenario_enabled is a counterfactual query input only; no entry is author-adopted.",
           "load_bearing_single": single, "pairwise_synergy": G.get("pairwise_synergy"),
           "P1_minimum_repair_set_all_extensions": G.get("P1_minimum_repair_set_all_extensions"), "extensions": []}
    ids = [x[0] for x in V2]
    for xid, content, nec, owner, layer, ev in V2:
        reg["extensions"].append({
            "id": xid, "graph_node": "X." + xid, "candidate_content": content, "logical_need": NEED[nec], "v2_necessity_code": nec,
            "candidate_status": "CANDIDATE (not forced, not adopted)", "owner": owner, "layer": layer, "evidence": ev + S67.get(xid, []),
            "scope": SCOPE[xid], "proof_obligation": PROOF[xid], "alternatives": ALT[xid], "scenario_enabled": False, "author_approved": False,
            "independence": {o: "UNKNOWN" for o in ids if o != xid}, "independence_note": "to be filled by Block K (Part 2)"})
    out = os.path.join(ROOT, "docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json")
    json.dump(reg, open(out, "w"), indent=1, ensure_ascii=False)
    open(out, "a").write("\n")

    base = {
        "session": "67 Part 1", "date": "2026-12-15", "branch": "ccdr-derivation-audit",
        "tip": "2044a3f10b541b6b97930c2bd836ef13125d070c", "parent": "1935038b13f459fc62aa45af92ada5d2cd19c677",
        "tree_tracked_files": 15651, "author_metadata": "Your Name <you@example.com> (placeholder, unchanged)", "worktree_clean_at_clone": True,
        "true_task_pointer": "T2121",
        "reproduced_checks": {"maven_compile_baseline": "exit 0", "session66_verifier": "42/42, 150.9 s (" + EV + "s66_verifier_rerun.json)",
                              "s66_delta": "35 files, +10327 / -21 (git diff 1935038..2044a3f)",
                              "six_path_graph_66_regression": "35 = 9/3/2/14/7 (focused test t2151TypedGraph)"},
        "audit_findings": {
            "A1": {"finding": "pax_global_header tracked again", "disposition": "CONFIRMED; removed (git rm --cached); guard in coverage.py --check", "tasks": ["T2122"]},
            "A2": {"finding": "compile and verifier reproduce", "disposition": "CONFIRMED (compile exit 0; 42/42)", "tasks": ["T2121", "T2125"]},
            "A3": {"finding": "M1 (12,1,0) at m = 4, (1/2,1,1); B2 headline falsified", "disposition": "CONFIRMED and extended: congruence theorem, unique crossing, u* algebraic m <= 6, sup u* = infinity; F67-1", "tasks": ["T2126-T2130", "T2201-T2250"]},
            "A4": {"finding": "native D0 exists; B8 split", "disposition": "CONFIRMED (F67-2); premise '[D0,Gamma_int] = 0' CORRECTED: {D0,Gamma_int} = 0 (F67-A); product candidate built", "tasks": ["T2131", "T2132", "T2291-T2330"]},
            "A5": {"finding": "e+- may be the particle/antiparticle polarisation", "disposition": "CONFIRMED (F67-3): J e+ J^-1 = 1 - e+; 2 tastes remain", "tasks": ["T2133", "T2134", "T2300-T2307"]},
            "A6": {"finding": "lens/Hopf positive curvature forbids harmonic spinors", "disposition": "CONFIRMED; sectors closed for X8", "tasks": ["T2135"]},
            "A7": {"finding": "P3 obstruction scoped to spin dimension 1", "disposition": "CONFIRMED; changes at spin dimension 2 listed", "tasks": ["T2136"]},
            "A8": {"finding": "six-path graph untyped; P2-P6 declared", "disposition": "FIXED by the typed graph (statuses computed, path isolation)", "tasks": ["T2137", "T2151-T2200"]},
            "A9": {"finding": "fourth count direction is T", "disposition": "PARTIALLY CONFIRMED: rank(N0,N41,N32,T) = 4 and the action family is 3-dimensional at fixed T; joint 11-column rank not recomputed", "tasks": ["T2138"]},
            "A10": {"finding": "only declared radion parameters tested", "disposition": "CONFIRMED; untested region listed; derived exponents in Part 2 Block H", "tasks": ["T2139"]}},
        "mapping": {
            "S66 Next: M1 extended non-stacked transfer with flips": "T2201-T2205, T2219 (done)",
            "S66 Next: B8 native finite Dirac operator": "T2131, T2132, T2291-T2330 (done in Part 1, Higgs/Yukawa Part 3 Block I)",
            "S66 Next: push by the author": "unchanged (no credentials); local commit only",
            "remaining-work report M-1 continuum limit": "typed node P1.CONT.M1_continuum_limit; Part 3 Block J",
            "remaining-work report M-2 positivity at all sizes": "P1.CONT.M2_positivity_all_sizes; T2209 (sup u* = infinity)",
            "remaining-work report M-3 continuum spinor limit": "P1.CONT.M3_spinor_limit; Part 3 Block J (gap register: Level-A placement)",
            "remaining-work report M-4 finite-size scaling": "P1.CONT.M4_finite_size; Part 3 Block J",
            "extension ledger v2 / register v2 X1a-X9": "TASK2121_PLUS_EXTENSION_REGISTER.json (v3); author packet; Block K (Part 2) for independence",
            "audit A1-A10": "see audit_findings"},
        "s66_graph_migration": {"source": "six-path-graph-66 (35 nodes)", "rule": "23 Session 65 node names and 12 NODES_66 each map to one typed node (same name prefix in session67-typed-graph.tsv) or are merged; species node reclassified (F67-3)",
                                "older_graphs": "Sessions 52-62 P1 graphs superseded at the Session 63 reset (merged/obsolete); Sessions 63-65 contained in the Session 66 graph"},
        "implementation_order": "Part 1: A -> B -> C -> E; Part 2: D, F, G, H, K; Part 3: I, J, L, M, N, O, P",
    }
    out = os.path.join(ROOT, "docs/audit/TASK2121_PLUS_BASELINE.json")
    json.dump(base, open(out, "w"), indent=1, ensure_ascii=False)
    open(out, "a").write("\n")
    print("baseline + register v3 written;", len(reg["extensions"]), "extensions")


if __name__ == "__main__":
    main()
