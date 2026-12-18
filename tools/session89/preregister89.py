#!/usr/bin/env python3
"""Session 89 preregistration (T6191-T6205). Writes the frozen PR-B89, PR-SEM89, PR-CAS89, PR-LOCAL89, PR-FLOW89, PR-CMP89 and PR-GATE-24 objects, the
author-decision file AUTHOR_DECISIONS_S89.json, the 170-task ledger with dependency DAG, the preflight record and a hash manifest. Administrative only: no results.
PR-SEM89 copies the semantic constants verbatim from Session89Selection.java (parsed, not retyped); verify_session89.py re-checks them against the Java export
(semantic freeze audit). Every PR object is content-hashed (sha256 of canonical JSON)."""
import hashlib, json, re, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PR = ROOT / "docs/audit/evidence/session89/preregistration"
PROMPT = ROOT / "docs/prompts/SESSION89_PROMPT_T6191-T6360.md"
SEL = ROOT / "groupimp/src/main/java/mathematics/jordan/Session89Selection.java"


def canon(o):
    return json.dumps(o, sort_keys=True, ensure_ascii=False, separators=(",", ":"))


def sha(o):
    return hashlib.sha256(canon(o).encode()).hexdigest()


def java_table(name):
    src = SEL.read_text()
    m = re.search(r"static final String\[\]\[\] " + name + r" = \{(.*?)\};", src, re.S)
    assert m, name
    return [re.findall(r'"([^"]*)"', row) for row in re.findall(r"\{([^{}]*)\}", m.group(1))]


def java_steps():
    m = re.search(r"static final String\[\] STEPS = \{(.*?)\};", SEL.read_text(), re.S)
    return re.findall(r'"([^"]*)"', m.group(1))


S88_POOL = json.loads((ROOT / "docs/audit/evidence/session88/SEMANTICS_S88.json").read_text())["pool"]
POOL89 = [a for a in S88_POOL if a != "X_TENSOR"] + ["X_TENSOR_LORENTZ", "F_UPDATE", "ORIENT"]

PR_B89 = {
    "id": "PR-B89", "session": 89,
    "base": "B88-A[I86] (bi-Cayley triple W, Clifford model, U86-BLD complexes, X10/X22/X23b with DERIVED_OVER[I86], X23a as the AD-2 definition) plus X_TENSOR^alg = C^0(K; S+) with exact scope DERIVED_OVER[I88] (AD-90 default)",
    "variants": {"A": "X23a in base (AD-76 default)", "B": "X23a as a pool atom (S86 arrangement)", "S88_POOL_COMPAT": "S88 pool (X_TENSOR as an atom, no S2_orient goal), Variant A base, for comparison only"},
    "pool": POOL89, "pool_rule": "U_PM89 = U_PM88 - {X_TENSOR} + {X_TENSOR_LORENTZ, F_UPDATE, ORIENT}; no name-keyed STRICT exemption (rule 41): X_TENSOR^alg enters through rule R3.carrier.base with empty premises and tag UNIVERSAL_DERIVED_OVER[I88]",
    "scope_rule": "every imported result keeps its source scope (AD-80); LOCAL is stated over B89_scoped + one oriented A1 edge",
}

PR_SEM89 = {
    "id": "PR-SEM89", "session": 89,
    "pool": POOL89, "steps": java_steps(), "atoms": java_table("ATOMS"), "rules": java_table("RULES"), "atom_objects": java_table("ATOM_OBJECTS"),
    "declared_family_dimension": {"EXT_SEDS3": 3, "MULT_F_3": 3},
    "declared_note": "the only numerical family data in Session 89: the dimensions DECLARED by the premises EXT_SEDS3 and MULT_F_3 themselves (TARGET clauses); the flow reads them from this file, never from a literal in code (rule 42)",
    "l3_policies": {"STRICT": "every clause of every premise interpreted in M89; FIELD_CONTENT / LORENTZ clauses undefined => GRAPH_ONLY", "SPLIT_ALL": "alg clauses interpreted, Lorentz / field-content clauses split off as recorded premises (AD-85 default; governing policy pending)"},
    "statuses": ["DEFINED", "CONDITIONAL", "UNDEFINED", "TORSOR", "TRIVIAL"],
    "output_class": "computed per output from all primary runs: 0 = identical across runs, 1 = run dependent, 2 = orientation torsor (values exchanged by edge reversal); never keyed by output index (rule 41)",
}

PR_LOCAL89 = {
    "id": "PR-LOCAL89", "session": 89,
    "edge_set": "all oriented A1 edges of U86-BLD (both orientations of every unoriented A1 edge)",
    "objects": ["l_c = stabiliser of the ordered pair (L_x, L_y) in compact so(10)", "derived algebra and centre z(l_c)", "central cut candidates at each endpoint: Peirce-grading element, Killing-dual of the Peirce projector, pure-spinor normal",
                "orientation reversal element T (compact, swaps L_x and L_y)", "joint Peirce cells of S+", "root data / Cartan matrices / Dynkin labels of every simple ideal"],
    "candidates_frozen_before_results": True,
    "unoriented_invariants": ["[1:1] cut", "[1:-1] cut", "intersection of the two endpoint g''"],
    "certificate": "every oriented edge: cut equality across the three endpoint candidates, reversal T exchanges the endpoint cuts, charge table of each orientation, anomaly sums",
}

PR_CAS89 = {
    "id": "PR-CAS89", "session": 89,
    "transition_state": "TransitionState(d, ordered labels l_1 < ... < l_d, Cayley data) on BOX GRID and SIMP3-89 families",
    "selectors": {"S-FRAME": "verbatim S85/S86 rule (AD-58 primary)", "S-EIG-1": "simple lowest eigenspace of M_ab (AD-89 reading)", "S-EIG-M": "full lowest eigenspace (multiplicity recorded)"},
    "updates": ["U-NONE", "U-RESTRICT", "U-RECOMPUTE", "U-ISO-RELAX"],
    "retrigger": {"LC-1": "chi' = S/(S - x_a)", "LC-2": "chi' = S/(2(S - x_a))"},
    "d_fold_candidates": {"DF-WITT": "axis a -> f_a - sigma f_a in the Gram-Schmidt h-orthogonal Witt frame of L_x", "DF-PEIRCE": "Peirce-normal vectors", "DF-TRIPOTENT": "tripotent-frame vectors"},
    "families": {"BOX": "integer boxes (l_1..l_d), d = 3,4,5", "SIMP3-89": "tetrahedra with vertex 0 and v_i in {0,1,2}^3, nondegenerate"},
    "ts89": "BOX (2,3,4): frozen test state",
    "verdict_vocabulary": ["COVARIANT", "UNDERDETERMINED", "RETRIGGER_CONDITIONAL", "HISTORY_PATH_DEPENDENT", "TARGET_SHAPED", "UNIVERSAL"],
    "firewall": "sequential cascade results and simultaneous selector results are reported separately; no sequential result upgrades a simultaneous statement (rule 44)",
}

PR_FLOW89 = {
    "id": "PR-FLOW89", "session": 89,
    "outputs": re.findall(r'"([^"]*)"', re.search(r"static final String\[\] OUTPUTS = \{(.*?)\};", SEL.read_text(), re.S).group(1)),
    "routes": {"selector": "every oriented edge of every complex whose selector role object is satisfied everywhere", "cascade": "edges constructed from all labels by D_FOLD histories"},
    "no_first_pick": "no first complex / vertex / neighbour pick (rule 43); representative independence checked over all edges of the route",
    "digests": "source-relative cell digests; invariance across routes recorded",
    "ablation": "every primary run x every atom removal, cell-wise CHANGED / UNCHANGED / UNDEFINED / status",
}

TARGET = {"SM16_colour_weak_6Y": [[3, 2, 1], [3, 1, -4], [3, 1, 2], [1, 2, -3], [1, 1, 6], [1, 1, 0]]}
PR_CMP89 = {
    "id": "PR-CMP89", "session": 89, "version": "v2.1", "target": TARGET, "target_sha256": sha(TARGET),
    "categories": ["gauge_algebra_root_data", "sm16_multiset", "charge_lattice_primitive", "chirality", "anomalies", "sm15", "global_group", "higgs", "yukawa", "doublet_triplet", "families", "orientation_assignment"],
    "verdicts": ["EXACT_MATCH", "MATCH_WITH_EXTRA_COUPLINGS", "PARTIAL_MATCH", "MISMATCH", "NOT_DERIVED"],
    "rules": ["read-only; runs after LOCAL and flow hashes are written", "both orientations compared separately; endpoint assignment reported separately from the unordered multiset",
              "dimensions from root data: colour/weak dimension = sector dimension / highest-weight multiplicity", "matching up to the A2 diagram automorphism, reported as a separate equivalence",
              "U(1) normalisation = native primitive lattice (AD-82)"],
}

PR_GATE_24 = {
    "id": "PR-GATE-24", "session": 89,
    "layers": ["LOCAL", "CASCADE", "SELECTION", "FIELD", "FAMILY"],
    "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL (typed premises, certified)", "2": "GRAPH_ONLY / RULE_ONLY / UNDERDETERMINED / BLOCKED", "3": "CONTRADICTED"},
    "truth_table": [
        "D = SM_STRUCT_OBSTRUCTED if some layer is CONTRADICTED and the contradiction is not resource-limited",
        "A = SM_STRUCT_DERIVED_OVER[I89] if every layer is DERIVED, P* and Q* are empty, the global orientation is native and every comparator category is EXACT",
        "B = SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4] if every layer is DERIVED or CONDITIONAL and L1-L4 pass (Q* omitted when the cascade layer is not conditional)",
        "C = SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] otherwise"],
    "precedence": "D before A before B before C; the code assigns the terminal (Session89Terminal.choose); STRICT is the binding-provisional reading, SPLIT_ALL is reported as the alternative (AD-85 pending)",
    "scope_rule7": "Higgs / Yukawa / families excluded from the structural chain: the theorem is titled a local gauge-and-fermion representation theorem",
}

AD = {
    "session": 89, "date": "2026-12-18",
    "source": "docs/prompts/SESSION89_PROMPT_T6191-T6360.md section 2",
    "carried": "AD-1..AD-75 carried: AD-41 strict; AD-47, AD-51, AD-57, AD-64, AD-65 NOT YET; AD-52..56 and AD-58..63 YES; AD-70 NOT YET; AD-75 NO.",
    "decisions": [
        {"id": "AD-76", "default": "YES; report both variants", "status": "DEFAULT_PENDING"}, {"id": "AD-77", "default": "YES", "status": "DEFAULT_PENDING"},
        {"id": "AD-78", "default": "YES", "status": "DEFAULT_PENDING"}, {"id": "AD-79", "default": "YES", "status": "DEFAULT_PENDING"},
        {"id": "AD-80", "default": "YES", "status": "DEFAULT_PENDING"}, {"id": "AD-81", "default": "YES", "status": "DEFAULT_PENDING"},
        {"id": "AD-82", "default": "YES", "status": "DEFAULT_PENDING"}, {"id": "AD-83", "default": "YES", "status": "DEFAULT_PENDING"},
        {"id": "AD-84", "default": "YES", "status": "DEFAULT_PENDING"},
        {"id": "AD-85", "default": "YES; report STRICT and SPLIT_ALL; governing policy pending", "status": "DEFAULT_PENDING"},
        {"id": "AD-86", "default": "YES: Session87 void (never run); bundles carry session80..86, session88, session89", "status": "DEFAULT_PENDING"},
        {"id": "AD-87", "answer": "YES: reopen Stream T as cascade-derivation stream within structural scope; hard core unchanged; no numerology", "status": "ANSWERED_LOCKED (author, 18 Dec 2026)"},
        {"id": "AD-88", "default": "evaluate ORIENTED_BY[cascade] as a reading", "status": "DEFAULT_PENDING"},
        {"id": "AD-89", "default": "evaluate S-EIG-1 as a reading, not adopted; S-FRAME primary", "status": "DEFAULT_PENDING"},
        {"id": "AD-90", "default": "YES: X_TENSOR^alg into B89 with I88 scope; Lorentz part stays in pool; S88-pool variant retained", "status": "DEFAULT_PENDING"},
        {"id": "AD-91", "default": "fold-reflection transport is a candidate connection only", "status": "DEFAULT_PENDING"}],
    "note": "No premise is adopted by Session 89. Defaults are provisional execution policies, never author answers.",
}


def tasks():
    txt = PROMPT.read_text()
    out = []
    for m in re.finditer(r"(?m)^\*\*T(\d{4}) — (.+?)\*\*", txt):
        title = m.group(2).strip()
        star = title.startswith("★")
        out.append({"task": int(m.group(1)), "star": star, "title": title.lstrip("★ ").rstrip(".")})
    assert len(out) == 170 and [t["task"] for t in out] == list(range(6191, 6361)), len(out)
    blocks = [("A", 6191, 6205), ("B", 6206, 6230), ("C", 6231, 6270), ("D", 6271, 6290), ("E", 6291, 6310), ("F", 6311, 6330), ("G", 6331, 6350), ("H", 6351, 6360)]
    for t in out:
        b = next(b for b, lo, hi in blocks if lo <= t["task"] <= hi)
        lo = next(lo for bb, lo, hi in blocks if bb == b)
        t["block"] = b
        deps = [] if b == "A" else [6205]
        if t["task"] > lo and b in ("A", "H"):
            deps.append(t["task"] - 1)
        t["deps"] = deps
    extra = {6207: [6206], 6208: [6206], 6209: [6207, 6208], 6210: [6207, 6208], 6211: [6207, 6208], 6212: [6207, 6208], 6213: [6209, 6210, 6211, 6212],
             6232: [6231], 6233: [6231], 6234: [6231], 6235: [6232, 6233, 6234], 6236: [6232, 6233, 6234], 6237: [6232, 6233, 6234], 6238: [6237], 6239: [6237],
             6240: [6232, 6239], 6241: [6232, 6239], 6242: [6232, 6239], 6243: [6209, 6210, 6241], 6244: [6232, 6235, 6237, 6238, 6241, 6243],
             6271: [6244], 6272: [6244], 6274: [6273], 6275: [6241, 6243], 6276: [6275], 6277: [6275], 6281: [6210, 6243],
             6291: [6241, 6275], 6293: [6292], 6294: [6291, 6292, 6293], 6315: [6239, 6243, 6281, 6311, 6312, 6313, 6314], 6316: [6239, 6243, 6281, 6311, 6312, 6313, 6314],
             6317: [6213, 6314], 6318: [6315, 6316, 6317], 6331: [6213, 6294, 6318], 6332: [6213, 6244, 6290, 6294, 6318], 6333: [6332], 6334: [6332, 6333], 6335: [6334], 6336: [6244, 6294, 6318]}
    for t in out:
        t["deps"] = sorted(set(t["deps"] + extra.get(t["task"], [])))
    return out


def main():
    PR.mkdir(parents=True, exist_ok=True)
    objs = {"PR-B89": PR_B89, "PR-SEM89": PR_SEM89, "PR-CAS89": PR_CAS89, "PR-LOCAL89": PR_LOCAL89, "PR-FLOW89": PR_FLOW89, "PR-CMP89": PR_CMP89, "PR-GATE-24": PR_GATE_24}
    hashes = {}
    for k, o in objs.items():
        (PR / f"{k}.json").write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n")
        hashes[k] = sha(o)
    T = tasks()
    ids = {t["task"] for t in T}
    for t in T:
        assert all(d in ids and d < t["task"] for d in t["deps"]), t
    (PR / "TASK_LEDGER_S89.json").write_text(json.dumps(T, indent=1, ensure_ascii=False) + "\n")
    (ROOT / "docs/audit/AUTHOR_DECISIONS_S89.json").write_text(json.dumps(AD, indent=1, ensure_ascii=False) + "\n")
    pre = {"session": 89, "input": {"session88_final": "4d529a4d15decb2daad9dee049542241869731a8", "session88_tree": "cb4e68d2cd1e02f74fefd89e5194c2752e5c481c",
           "live_ccdr_derivation_audit_head": "90169fc3432cf8e968e6deea15de3071adac45ac", "live_tree": "326f2169",
           "live_vs_s88_diff": "metadata only: 91 files; 88 mode changes 100755 -> 100644, .gitattributes deleted, .gitignore -3 lines, pax_global_header added; no source content change",
           "merge": "two-parent S89-PREREG merge (strategy ours over the live head) so the live branch fast-forwards to session89"},
           "session87": "void / not run (AD-86 default); no session87 ref exists or is fabricated",
           "toolchain": "Temurin 17.0.21.1 (17.0.x), Maven 3.9.x offline (-o)"}
    (PR / "PREFLIGHT_S89.json").write_text(json.dumps(pre, indent=1) + "\n")
    ledger = {"session": 89, "tasks": "T6191-T6360", "n_tasks": len(T), "n_star": sum(t["star"] for t in T), "next_pointer": "T6361", "pr_hashes": hashes,
              "prompt_sha256": hashlib.sha256(PROMPT.read_bytes()).hexdigest(), "rules_hash": sha(PR_SEM89["rules"]), "atoms_hash": sha(PR_SEM89["atoms"]),
              "target_table_hash": sha(TARGET), "dag": "every dependency precedes its task; all result tasks depend on T6205 (preregistration commit)"}
    (ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_PREREGISTRATION_LEDGER.json").write_text(json.dumps(ledger, indent=1) + "\n")
    print(json.dumps({"tasks": len(T), "star": ledger["n_star"], **hashes}, indent=1))


if __name__ == "__main__":
    main()
