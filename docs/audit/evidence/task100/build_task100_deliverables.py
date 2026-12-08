"""Build the Task100+ matrix, graph, candidate and dependency JSON deliverables
from the preserved Tasks091-099 records.  Writes UTF-8 without BOM.
"""
import json
import pathlib

ROOT = pathlib.Path(__file__).resolve().parents[4]
AUDIT = ROOT / "docs" / "audit"
INPUT = "413c5a3805a7825015f29f8a4657b9d8c49f6056"
PARENT = "8b82426a7495f52d3b8c828ab8704a1429e0f4e9"

T100 = {
    "task": "TASK100_PLUS",
    "task_range": [100, 102],
    "input_head": INPUT,
    "parent_head": PARENT,
    "uncommitted_extension": True,
    "sm_derived": False,
    "headline": "Native involution selector, odd-factor parity, factor-subset classification; physical SM not derived.",
}

DAO_INVOLUTION = (
    "native octonion conjugation; self-adjoint locus R*1 "
    "(dimension 1), anti-self-adjoint locus Im(O) (dimension 7); no nonzero "
    "self-adjoint or anti-self-adjoint nilpotent; exact defects/certificates; "
    "restricted CFS gaps m_+=4 and m_-=4/7. Selector is a domain restriction, "
    "not a physical derivation."
)
TT_INVOLUTION = (
    "native crossed-product involution on the actual 128-real "
    "Dixon/Z2 carrier; self-adjoint and anti-self-adjoint loci both dimension 64, "
    "direct sum 128, orthogonal; Task099 unit nilpotent has both defects 2 and lies "
    "in neither locus; no nonzero self-adjoint/anti-self-adjoint nilpotent; restricted "
    "self-adjoint unit-fibre gap m_+ strictly positive, 0<m_+<=4/3; unrestricted "
    "full-128 minimum 0 preserved."
)
PARITY = (
    "any antisymmetric intersection form on an odd number of active simple "
    "factors is singular (det 0, even rank, odd nullity >=1). Actual A6: det 1/rank 6/"
    "Pfaffian -1. Actual locked A5: rank 4/nullity 1, parity-forced rather than an "
    "edge-list accident. Task102: exact ranks of all 63 principal subforms; seven "
    "nondegenerate pairs are exactly the seven supplied edges, six nondegenerate "
    "quartets, full set. No physical factor set selected."
)
CFS_DAO = (
    "Task092 imaginary-O minimum 4/7 "
    "on the anti-self-adjoint locus; Task100 real self-adjoint locus has exact gap 4; "
    "Task099 Dixon nilpotent counterexample is NOT a DA/O result; finite native "
    "evaluations only."
)
CFS_TT = (
    "Task099 unrestricted full-128 "
    "centred unit fibre has minimum 0; Task100 restricts to the self-adjoint (or "
    "anti-self-adjoint) sphere and proves a strictly positive gap m_+ in (0,4/3], so "
    "the null-circle measures are excluded on the restricted domain. Exact m_+ and "
    "full minimiser classification remain OPEN."
)
CFS_P4P5 = (
    "The CFS result is NOT a CDT or CST "
    "foundation map. Task100's Two-Tier selector restricts the fibre domain and gives "
    "a positive gap on that restricted domain; the unrestricted Task099 minimum 0 "
    "remains valid. No physical CDT/CST measure selected."
)

def update_matrix():
    path = AUDIT / "TASK091_PLUS_SIX_PATH_MATRIX.json"
    doc = json.loads(path.read_text(encoding="utf-8"))
    doc["input_head"] = INPUT
    doc["task_range"] = [100, 102]
    doc["task100_plus"] = T100
    doc["sm_derived"] = False
    rows = doc["rows"]

    for pid in doc["path_order"]:
        dao = doc["paths"][int(pid[1]) - 1]["algebra"] == "DAO"
        rows["native algebra"][pid]["detail"] += (
            ". Task100: " + (DAO_INVOLUTION if dao else TT_INVOLUTION)
        )
        rows["intersection/nondegeneracy"][pid] = {
            "status": "OBSTRUCTED UNDER SPECIFIED HYPOTHESES; ODD-FACTOR PARITY IS STRUCTURAL",
            "detail": PARITY,
        }
        if pid == "P3":
            rows["centered CFS fibre minimum"][pid] = {
                "status": "ANALYTIC THEOREM UNDER SPECIFIED HYPOTHESES",
                "detail": CFS_DAO,
            }
        elif pid == "P6":
            rows["centered CFS fibre minimum"][pid] = {
                "status": "ANALYTIC THEOREM UNDER SPECIFIED HYPOTHESES; RESTRICTED POSITIVE GAP",
                "detail": CFS_TT,
            }
        elif pid in ("P1", "P2"):
            rows["centered CFS fibre minimum"][pid]["detail"] += " " + CFS_DAO
        else:
            rows["centered CFS fibre minimum"][pid]["detail"] += " " + CFS_P4P5

    rows["native involution selector"] = {}
    rows["odd-factor intersection parity"] = {}
    for pid in doc["path_order"]:
        dao = doc["paths"][int(pid[1]) - 1]["algebra"] == "DAO"
        rows["native involution selector"][pid] = {
            "status": "IMPLEMENTED AND TESTED (NATIVE FINITE OPERATIONS)",
            "detail": DAO_INVOLUTION if dao else TT_INVOLUTION,
        }
        rows["odd-factor intersection parity"][pid] = {
            "status": "PROVED P4; P2/P5 FINITE CONTROLS",
            "detail": PARITY,
        }

    out = AUDIT / "TASK100_PLUS_SIX_PATH_MATRIX.json"
    out.write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return doc


def update_layers():
    path = AUDIT / "TASK091_PLUS_SIX_BY_LAYER_MATRIX.json"
    doc = json.loads(path.read_text(encoding="utf-8"))
    doc["input_head"] = INPUT
    doc["task_range"] = [100, 102]
    doc["task100_plus"] = T100
    doc["task100_plus_layer_updates"] = {
        "updated_layers": ["SSM"],
        "unchanged_layers": [k for k in doc["layers"] if k != "SSM"],
        "note": (
            "Task100-102 add a native involution selector, an odd-factor parity theorem "
            "and a finite factor-subset classification. They change the SSM/native-"
            "intersection cells only; all other physical layers retain their prior "
            "Tasks091-099 status and dependencies. No new physical layer map is claimed."
        ),
    }
    for pid, cell in doc["layers"]["SSM"].items():
        cell["mathematical_evidence"] = (
            cell["mathematical_evidence"]
            + "; TASK100_PLUS_MATHEMATICAL_RESULTS.md sections 1-3"
        )
        cell["failures"] = (
            cell["failures"]
            + "; Task100 self-adjoint selector excludes the Task099 null circle only on "
              "a restricted domain and is not physically justified; Task101 proves the "
              "five-factor locked intersection is parity-forced singular; Task102 "
              "classifies all 63 supplied A6 principal subforms but selects no physical "
              "factor set; exact Two-Tier gap m_+ and full minimiser classification remain open"
        )
        cell["remaining_dependencies"] = (
            cell["remaining_dependencies"]
            + "; native justification of the involution restriction/penalty, exact "
              "m_+, full K_+ minimisers, even-active-factor or non-antisymmetric "
              "intersection repair, and all six independent physical maps"
        )
        cell["task100_plus_status"] = (
            "CONDITIONAL: native finite selector/parity results, no physical SM derivation"
        )
    out = AUDIT / "TASK100_PLUS_SIX_BY_LAYER_MATRIX.json"
    out.write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return doc


def update_candidates():
    path = AUDIT / "TASK091_PLUS_CANDIDATE_COMPARISON.json"
    doc = json.loads(path.read_text(encoding="utf-8"))
    doc["input_head"] = INPUT
    doc["task_range"] = [100, 102]
    doc["task100_plus"] = T100
    for cand in doc["candidates"]:
        if cand["id"] == "A6 high":
            cand["intersection"] = "det1/rank6; Pfaffian -1; nondegenerate"
            cand["factor_subset_classification"] = (
                "Task102: all 63 principal subforms classified; every odd subset "
                "singular; nondegenerate subsets are 7 edges, 6 quartets and the full set"
            )
            cand["status"] += "; Task101/102 exact parity/subset classification added"
        elif cand["id"] == "A5 light afterS":
            cand["intersection"] = (
                "det0/rank4/nullity1; singular by odd-factor parity, not an edge-list accident"
            )
            cand["factor_subset_classification"] = (
                "Task102: five-factor deletions all rank4/nullity1; four-factor induced "
                "forms are 9 singular rank2 and 6 nondegenerate rank4"
            )
            cand["status"] += "; Task101 explains rank4 as parity-forced"
        elif cand["id"] == "native O/real forms":
            cand["involution_selector"] = (
                "Task100: native octonion conjugation; S_+=R (exact gap 4), "
                "S_-=Im O (prior 4/7); no nonzero self-adjoint nilpotent; "
                "selector is a restricted domain, not a physical selection"
            )
        elif cand["id"] == "TwoTier envelope comparisons":
            cand["involution_selector"] = (
                "Task100: native crossed-product involution on the actual 128-real "
                "carrier; S_+/S_- both dimension 64; Task099 null line excluded from "
                "both unit spheres; restricted gap m_+ in (0,4/3]; exact value OPEN"
            )
    doc["no_native_winner_selected"] = True
    out = AUDIT / "TASK100_PLUS_CANDIDATE_COMPARISON.json"
    out.write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return doc


def update_substitution_graph():
    path = AUDIT / "TASK091_PLUS_SUBSTITUTION_GRAPH.json"
    doc = json.loads(path.read_text(encoding="utf-8"))
    doc["input_head"] = INPUT
    doc["task_range"] = [100, 102]
    doc["task100_plus"] = T100
    ids = {n["id"] for n in doc["nodes"]}
    for node in [
        {"id": "NATIVE_INVOLUTION_SELECTOR", "layer": "native algebra operation"},
        {"id": "ODD_FACTOR_PARITY", "layer": "intersection theorem"},
        {"id": "FACTOR_SUBSET_CLASSIFICATION", "layer": "finite supplied-data classification"},
    ]:
        if node["id"] not in ids:
            doc["nodes"].append(node)
    doc["edges"].extend([
        {
            "from": "DAO",
            "to": "NATIVE_INVOLUTION_SELECTOR",
            "type": "native operation",
            "status": "IMPLEMENTED_AND_TESTED",
            "required": "octonion conjugation, defect/projection certificates; no matrix surrogate",
        },
        {
            "from": "TWO_TIER",
            "to": "NATIVE_INVOLUTION_SELECTOR",
            "type": "native operation",
            "status": "IMPLEMENTED_AND_TESTED",
            "required": "crossed-product involution, 64/64 locus splitting, defect/projection certificates",
        },
        {
            "from": "NATIVE_INVOLUTION_SELECTOR",
            "to": "SSM",
            "type": "restricted-domain selection result",
            "status": "CONDITIONAL_NOT_PHYSICAL",
            "required": "physical justification of the self-adjoint restriction or an equivalent native penalty; exact m_+; full minimisers",
        },
        {
            "from": "ODD_FACTOR_PARITY",
            "to": "SSM",
            "type": "intersection constraint",
            "status": "PROVED_SCOPED_OBSTRUCTION",
            "required": "even active-factor count, non-antisymmetric intersection, or changed minimal-projection definition",
        },
        {
            "from": "FACTOR_SUBSET_CLASSIFICATION",
            "to": "SSM",
            "type": "finite supplied-data classification",
            "status": "EXACT_FINITE_NO_SELECTOR",
            "required": "physical factor-set selection and nondegenerate low-energy intersection",
        },
    ])
    doc["commuting_squares"].append({
        "maps": ["native *-involution", "order3 C3 automorphism"],
        "status": "EXACT_FINITE_COMMUTATION",
        "does_not_imply": "physical foundation/algebra equivalence or a physical selector",
        "evidence": "Task100HermitianSelectorExactTest#orderThreeAutomorphismCommutesWithTheNativeInvolution",
    })
    doc["task100_plus_note"] = (
        "No new foundation or algebra substitution is proved. The new nodes record native "
        "operations and scoped finite theorems only. DAO->TWO_TIER remains non-equivalent; "
        "the O 4/7 moment bound is not transferred to the full Dixon carrier."
    )
    out = AUDIT / "TASK100_PLUS_SUBSTITUTION_GRAPH.json"
    out.write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return doc


def build_dependencies():
    doc = {
        "task_range": [100, 102],
        "historical_graph": "TASK091_PLUS_PROOF_DEPENDENCIES.json",
        "input_head": INPUT,
        "parent_head": PARENT,
        "nodes": [
            {
                "id": "100_involution_certificate",
                "grade": "P2/P5 finite, P4 identity",
                "status": "PROVED_AND_TESTED_ON_NATIVE_CARRIER",
                "result": "Real-linear C-antilinear anti-multiplicative isometric involution; L_x^T=L_{x*} on the actual 128-real Dixon/Z2 and 8-real O carriers",
            },
            {
                "id": "100_nilpotent_exclusion",
                "grade": "P4",
                "status": "PROVED",
                "result": "No nonzero self-adjoint or anti-self-adjoint nilpotent; Task099 a has defects 2 and lies in neither locus",
            },
            {
                "id": "100_locus_dimensions",
                "grade": "P2/P5",
                "status": "PROVED_AND_TESTED",
                "result": "Dixon S_+/S_- both dimension 64, direct sum 128, orthogonal; O S_+=R dimension 1, S_-=Im O dimension 7",
            },
            {
                "id": "100_restricted_CFS_gap",
                "grade": "P3/P4",
                "status": "PROVED_ON_RESTRICTED_DOMAIN",
                "result": "On compact self-adjoint/anti-self-adjoint unit fibres, the anticommutator energy has a strictly positive attained minimum; O exact m_+=4, m_-=4/7; Dixon 0<m_+<=4/3, exact value OPEN",
            },
            {
                "id": "100_selection_scope",
                "grade": "P4 scope",
                "status": "CONDITIONAL_NOT_PHYSICAL",
                "result": "Restriction excludes the Task099 null circle; unrestricted minimum 0 preserved; physical justification of the restriction OPEN",
            },
            {
                "id": "101_odd_parity",
                "grade": "P4",
                "status": "PROVED",
                "result": "Odd-dimensional antisymmetric Q is singular with even rank and odd nullity >=1; actual A5 rank4/nullity1; actual A6 det1/rank6/Pfaffian -1",
            },
            {
                "id": "102_subset_classification",
                "grade": "P2/P5 finite",
                "status": "EXACT_FINITE_ON_SUPPLIED_A6",
                "result": "All 63 principal subforms: size1 rank0x6; size2 rank0x8,rank2x7; size3 rank0x3,rank2x17; size4 rank2x9,rank4x6; size5 rank4x6; size6 rank6x1. Nondegenerate: 7 edges, 6 quartets, full set",
            },
            {
                "id": "selected_native_A_H",
                "grade": "P0",
                "status": "OPEN",
                "result": "Native admissibility/selection law; the involution restriction is not yet derived",
            },
            {"id": "physical_CDT_spin", "grade": "P0", "status": "OPEN", "result": "Both native routes independently"},
            {"id": "physical_CST_spin", "grade": "P0", "status": "OPEN", "result": "Both routes, no imported foliation"},
            {"id": "physical_CFS_spin", "grade": "P0", "status": "OPEN", "result": "Both routes, rank/continuum/transport"},
            {"id": "physical_SM", "grade": "none", "status": "NOT_DERIVED", "result": "Zero completed physical paths"},
        ],
        "edges": [
            {"from": "100_involution_certificate", "to": "100_nilpotent_exclusion", "relation": "adjoint identity and positive definiteness"},
            {"from": "100_nilpotent_exclusion", "to": "100_restricted_CFS_gap", "relation": "pointwise no-zero plus compactness of measures"},
            {"from": "100_locus_dimensions", "to": "100_restricted_CFS_gap", "relation": "compact unit fibres"},
            {"from": "100_restricted_CFS_gap", "to": "100_selection_scope", "relation": "restricted-domain interpretation"},
            {"from": "101_odd_parity", "to": "102_subset_classification", "relation": "parity check on every induced subform"},
            {"from": "100_selection_scope", "to": "selected_native_A_H", "relation": "physical justification remains mandatory"},
            {"from": "102_subset_classification", "to": "physical_SM", "relation": "finite supplied-data classification, not a physical selector"},
            {"from": "selected_native_A_H", "to": "physical_SM", "relation": "unresolved mandatory dependency"},
            {"from": "physical_CDT_spin", "to": "physical_SM", "relation": "unresolved mandatory dependency"},
            {"from": "physical_CST_spin", "to": "physical_SM", "relation": "unresolved mandatory dependency"},
            {"from": "physical_CFS_spin", "to": "physical_SM", "relation": "unresolved mandatory dependency"},
        ],
        "next_task": 103,
        "physical_SM_derived": False,
    }
    out = AUDIT / "TASK100_PLUS_PROOF_DEPENDENCIES.json"
    out.write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return doc


def write_paths_markdown(rows_doc, layers_doc):
    lines = []
    lines.append("# Tasks100–102 — six paths, all layers and gaps\n")
    lines.append("**No physical SM path is complete.** P1=CDT–DA/O; P2=CST–DA/O; P3=CFS–DA/O; P4=CDT–Two-Tier; P5=CST–Two-Tier; P6=CFS–Two-Tier. Shared supplied-data results are not foundation maps. The cell-by-cell record is in `TASK100_PLUS_SIX_PATH_MATRIX.json` and `TASK100_PLUS_SIX_BY_LAYER_MATRIX.json`.\n")
    lines.append("## Six-path requirements matrix\n")
    lines.append("| Requirement | P1 | P2 | P3 | P4 | P5 | P6 |")
    lines.append("|---|---|---|---|---|---|---|")
    for key, row in rows_doc["rows"].items():
        cells = []
        for pid in rows_doc["path_order"]:
            cell = row[pid]
            text = f"{cell.get('status','')}: {cell.get('detail','')}".replace("|", "/")
            cells.append(text)
        lines.append("|" + key.replace("|", "/") + "|" + "|".join(cells) + "|")
    lines.append("\n## Sixteen-layer interface matrix\n")
    lines.append("Every cell in `TASK100_PLUS_SIX_BY_LAYER_MATRIX.json` records actual object, actual map, preserved invariants, failures, evidence, implementation and separate remaining foundation/native dependencies. Task100–102 update only the `SSM` row; the other fifteen physical layers retain their Tasks091–099 content.\n")
    lines.append("| Layer | P1 | P2 | P3 | P4 | P5 | P6 |")
    lines.append("|---|---|---|---|---|---|---|")
    for layer, cells in layers_doc["layers"].items():
        vals = []
        for pid in layers_doc["paths"]:
            cell = cells[pid]
            vals.append(f"{cell.get('status','')}: {cell.get('failures','')}".replace("|", "/"))
        lines.append("|" + layer.replace("|", "/") + "|" + "|".join(vals) + "|")
    lines.append("\n## All nine directions\n")
    lines.append("| Direction | Concrete continuation | Limit |")
    lines.append("|---|---|---|")
    directions = [
        ("1", "Field-metric/reparametrization control for swampland gradient", "No foundation-derived scalar/time"),
        ("2", "Exact one-generation Schur pole error bound and kinetic normalization", "No native flavour/generations"),
        ("3", "Nested-volume Poisson martingale/conditional mean/covariance", "No positive mean or HH/unimodular selector"),
        ("4", "Positive kinetic normalization does not erase heavy determinant phase", "No native theta protection"),
        ("5", "Two inequivalent unravelings; conditional monitoring Born weights", "Dephasing does not select monitoring/event law"),
        ("6", "Matter-labelled finite gluing, sextic fixedpoint, nonzero octic", "No full EPRL/Bahr-Steinhaus/nu_bulk"),
        ("7", "Actual refining cycle heat-trace limit; CST transitive/Hasse spectral obstruction", "No selected CDT/CST/CFS universality/CFT"),
        ("8", "Small-N ladder Hamiltonian family, exact spectra/rung probability", "No calibrated chi or phase transition"),
        ("9", "Fixed-mass versus fixed-density opposite coherence-volume scalings", "No occupancy/event sampling law"),
    ]
    for d in directions:
        lines.append("|" + "|".join(d) + "|")
    lines.append("\nTask100–102 add no new direction result. They supply a native selector theorem and an odd-factor intersection theorem that must be integrated into any future direction-6/7 spectral or continuum construction; they do not replace the missing physical maps.\n")
    lines.append("## Strongest genuinely distinct path progress\n")
    lines.append("- **P1/P2:** native octonion involution certificate; exact self-adjoint/anti-self-adjoint loci and gaps, with no physical spinor promotion.")
    lines.append("- **P3:** the prior 4/7 imaginary-octonion minimum is placed on the anti-self-adjoint locus; the real self-adjoint locus has exact gap 4.")
    lines.append("- **P4/P5:** native crossed-product involution; 64/64 locus splitting; Task099 null line lies in neither locus; restricted gap \\(0<m_+\\le4/3\\).")
    lines.append("- **P6:** restricted self-adjoint/anti-self-adjoint CFS fibre has positive gap; unrestricted full-128 minimum 0 is preserved.")
    lines.append("- **All paths:** odd-factor parity makes the five-factor locked intersection singular; the six-factor form is nondegenerate; all 63 principal subforms are classified.")
    lines.append("\nNo native algebra, module or physical vacuum is selected. All six physical SM chains remain OPEN.\n")
    path = AUDIT / "TASK100_PLUS_PATHS_LAYERS_AND_GAPS.md"
    path.write_text("\n".join(lines), encoding="utf-8")


def main():
    rows = update_matrix()
    layers = update_layers()
    update_candidates()
    update_substitution_graph()
    build_dependencies()
    write_paths_markdown(rows, layers)
    print("wrote Task100+ JSON/markdown deliverables")


if __name__ == "__main__":
    main()
