"""Session 67 Part 2 (T2493/T2495): update docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json in place with the Block D-K results and the
independence fields (relations from tools/session67/typed_graph.py independence(), mirroring CCDRFinitePath.extension-independence-67).
Usage: python3 tools/session67/update_register_p2.py"""
import json
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from typed_graph import independence, INDEPENDENT, IMPLIED  # noqa: E402

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
P = os.path.join(ROOT, "docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json")

PART2 = {
    "X1a": ("Block D: exact map to standard CDT couplings (det -1); textual part Z = sum_T exp(-S_Regge), extension part = exclusion of hinge-local terms (dim >= 22); "
            "with X1b and X2 the finite branch partition functions are exact (CONDITIONAL).", ["T2251", "T2252", "T2258-T2260", "T2266-T2267"]),
    "X1b": ("Block D: coupling point is an input of cdt-branch-67; X2 + positivity gives kappa4 < -ln u*(m) at fixed m only (1.05935 at m = 1); no fixed point positive for all m.",
            ["T2253", "T2282", "T2487"]),
    "X2": ("Part 1 Block C; Block D: M0 vs M1 change finite observables (labelled/unlabelled ratio 1225/6544 at m = 2, T = 3).", ["T2283"]),
    "X3": ("Block D: convention table fixed; alpha -> -alpha maps Lorentzian (3,1) data to Euclidean-admissible Gram data iff alpha > 7/12 (det41 = t/2 - 3/16, det32 = 3t/4 - 7/16). "
           "Consistent convention on alpha > 7/12; not a path-integral theorem.", ["T2254", "T2255"]),
    "X4": ("Block D/K: one scale datum; independent of every other candidate and of all others jointly (scaling countermodel).", ["T2256", "T2488", "T2489"]),
    "X5": ("Block K: e+ polarisation + first order do not imply X5 (2 tastes remain); X5 => X6 UNKNOWN.", ["T2482", "T2483"]),
    "X6": ("Block K: X5 => X6 UNKNOWN.", ["T2482"]),
    "X7a": ("Block F: existence native (16 first-order KO-6 blocks, 2 Y+-neutral); inclusion in D not forced (D2 countermodel): X7a reduced to the inclusion choice A_M.",
            ["T2333", "T2334", "T2355", "T2484"]),
    "X7b": ("Block F: NO_GO_SCOPED in unweighted spectral class (sigma = 0 for all positive moments, uniform KD/curvature/chi/radion terms); UNDERDETERMINED in weighted "
            "gauge-invariant class (least weight 3). Under X7b: ray Y+ = T3R + (B-L), residual algebra dim 12, kernel Z6, anomalies zero.", ["T2341", "T2342-T2344", "T2366"]),
    "X8": ("Block G: NO_GO_SCOPED for one abelian flux in span{T3R, B-L} on any closed oriented surface (index qQ per block, never universal); lattice index NUMERICAL; "
           "q is an input.", ["T2371-T2377", "T2383-T2386", "T2409"]),
    "X9": ("Block H: native {Lambda, B} gives AdS only (theorem, symbolic n); flux window Lambda C/B^2 <= (n+2)^2/(4n(n+4)), Minkowski at 1/4 (codim 1); "
           "Casimir-type witness gives dS without flux.", ["T2417", "T2416", "T2424", "T2438"]),
}


def main():
    d = json.load(open(P, encoding="utf-8"))
    rel = {}
    for a, b, w in INDEPENDENT:
        rel[(a, b)] = rel[(b, a)] = ("INDEPENDENT", w)
    for a, b, w in IMPLIED:
        rel[(a, b)] = ("IMPLIES", w)
        rel[(b, a)] = ("IMPLIED_BY", w)
    for e in d["extensions"]:
        x = e["id"]
        e["independence"] = {y: rel.get((x, y), ("UNKNOWN", ""))[0] for y in e["independence"]}
        e["independence_witness"] = {y: rel[(x, y)][1] for y in e["independence"] if (x, y) in rel}
        e["independent_of_all_others_jointly"] = "PROVED (scaling countermodel)" if x == "X4" else "UNKNOWN: joint consistency of the other scenarios not established (T2489)"
        e["independence_note"] = "Block K (Session 67 Part 2): relations only with proof/scoped countermodel (extension-independence-67); otherwise UNKNOWN"
        txt, ev = PART2[x]
        e["part2_consequences"] = txt
        e["evidence"] = list(dict.fromkeys(e["evidence"] + ev))
        e["final_necessity_class"] = e["v2_necessity_code"] + " (not eliminated; candidate option not shown necessary)"
    d["session"] = "67 Parts 1+2"
    d["basis_head_part2"] = "2431ab757d3468b54244f6b58f4d4202514068db"
    d["independence_summary"] = independence()
    with open(P, "w", encoding="utf-8") as f:
        json.dump(d, f, indent=1, ensure_ascii=False)
        f.write("\n")
    print(d["independence_summary"]["counts"])


if __name__ == "__main__":
    main()
