"""Session 67 Part 3 (T2512, T2533, T2556, T2560, T2596, T2597): finalise docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json in place (v3) with the
Part 3 consequences and the path-specific analogues, and append the Part 3 section to the Author Decision Packet. author_approved stays false everywhere.
Idempotent. Usage: python3 tools/session67/update_register_p3.py"""
import json
import os

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
P = os.path.join(ROOT, "docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json")
ADP = os.path.join(ROOT, "docs/audit/TASK2121_PLUS_AUTHOR_DECISION_PACKET.md")
MARK = "Session 67 Part 3"

PART3 = {
    "X1a": ("Block J: no 4D FEM on branch ensembles; Block O: P1 gates under X1a-X4 alone: none hold.", ["T2469", "T2579"]),
    "X1b": ("Block J: one-step M1 positivity at bounded kappa4 impossible (kappa4 < -ln u*(m) -> -infinity); a running kappa4(m) is the only X1b-type escape.", ["T2473"]),
    "X2": ("Block J/L: P2 has its own measure question (uniform vs BD-weighted differ exactly for n <= 5).", ["T2508"]),
    "X3": ("No Part 3 change.", []),
    "X4": ("No Part 3 change.", []),
    "X5": ("Block I: index of the product is 0 for every KD factor; X5 still needed for 2 -> 1 tastes.", ["T2471"]),
    "X6": ("Block I: no Higgs result uses X6; X6 only for the first order of C(V) (x) A_F.", ["T2458"]),
    "X7a": ("No Part 3 change.", []),
    "X7b": ("Block I: under X7b the Higgs module carries one |hypercharge| (ad(Y+)^2 = -12; ratio 9 to the smallest carrier value).", ["T2443"]),
    "X8": ("Block I: with n_f = 1 no mixing (NO_GO_SCOPED); no index-3 construction, family Yukawa BLOCKED.", ["T2450", "T2451"]),
    "X9": ("No Part 3 change.", []),
}
NEW_DECISIONS = [
    {"id": "H1", "question": "Select one Higgs doublet in the multiplicity space C^4 (End_g(Y) = M_4(C))?", "consequence": "without it: 4 doublets, P1.L4.one_higgs_doublet NO_GO_SCOPED", "evidence": ["T2441", "T2442"]},
    {"id": "H2", "question": "Add non-spectral potential terms (break Tr Phi^4 / (Tr Phi^2)^2 = 1/n equality)?", "consequence": "without it: degenerate masses at every spectral minimum, 5 non-gauge flat directions", "evidence": ["T2446"]},
    {"id": "Y1", "question": "Select a non-universal Yukawa element in the 16-dimensional allowed space?", "consequence": "without it: D0^2 = 1 (universal), no top dominance", "evidence": ["T2448", "T2453"]},
]
PATH_ANALOGUES = [
    {"id": "P2.X1", "path": "P2", "role": "action", "text": "BD action and its non-locality scale", "author_approved": False, "evidence": ["T2512"]},
    {"id": "P2.X2", "path": "P2", "role": "measure", "text": "uniform vs BD-weighted measure on orders (differ exactly, n <= 5)", "author_approved": False, "evidence": ["T2508", "T2512"]},
    {"id": "P2.X3", "path": "P2", "role": "continuation", "text": "none needed (Lorentzian native); a Euclidean estimator would be a choice", "author_approved": False, "evidence": ["T2512"]},
    {"id": "P2.X4", "path": "P2", "role": "scale", "text": "sprinkling density", "author_approved": False, "evidence": ["T2512"]},
    {"id": "P3.X1", "path": "P3/P6", "role": "action", "text": "causal Lagrangian choice", "author_approved": False, "evidence": ["T2533"]},
    {"id": "P3.X2", "path": "P3/P6", "role": "measure", "text": "number of points N and weights", "author_approved": False, "evidence": ["T2533"]},
    {"id": "P3.X3", "path": "P3/P6", "role": "continuation", "text": "none (Lorentzian native)", "author_approved": False, "evidence": ["T2533"]},
    {"id": "P3.X4", "path": "P3/P6", "role": "scale", "text": "regularisation / spin dimension", "author_approved": False, "evidence": ["T2533"]},
    {"id": "P3.S1", "path": "P3/P6", "role": "selection", "text": "non-invariant datum (boundary state or fundamental symmetry) breaking U(4); fold selector in Hom(E+, E-) (128 / 512)", "author_approved": False, "evidence": ["T2527", "T2531", "T2532"]},
    {"id": "P4.X1-X4", "path": "P4", "role": "CDT data", "text": "as P1 X1-X4", "author_approved": False, "evidence": ["T2556"]},
    {"id": "P4.S1", "path": "P4/P5/P6", "role": "chirality", "text": "external datum breaking the structural Z2 of C (x) H (x) O, or a non-left-module construction", "author_approved": False, "evidence": ["T2551", "T2554"]},
    {"id": "P5.X1-X4", "path": "P5", "role": "CST data", "text": "as P2.X1-X4", "author_approved": False, "evidence": ["T2560"]},
]


def main():
    d = json.load(open(P, encoding="utf-8"))
    for e in d["extensions"]:
        txt, ev = PART3[e["id"]]
        e["part3_consequences"] = txt
        e["evidence"] = list(dict.fromkeys(e["evidence"] + ev))
        e["author_approved"] = False
    d["session"] = "67 Parts 1-3 (register v3, final)"
    d["basis_head_part3"] = "2f6b0d825cd7c4967a92319ba3ddff5e6f3c26bd"
    d["path_specific_analogues"] = PATH_ANALOGUES
    d["part3_decisions"] = NEW_DECISIONS
    d["author_approved_any"] = False
    with open(P, "w", encoding="utf-8") as f:
        json.dump(d, f, indent=1, ensure_ascii=False)
        f.write("\n")
    s = open(ADP, encoding="utf-8").read()
    if MARK not in s:
        s = s.rstrip("\n") + "\n\n## " + MARK + " (T2596): computed consequences added\n\n" + "\n".join(
            "- **%s.** %s Without it: %s. Evidence: %s." % (x["id"], x["question"], x["consequence"], ", ".join(x["evidence"])) for x in NEW_DECISIONS) + "\n" + (
            "- **Path-specific analogues** (P2, P3/P6, P4, P5) are listed in the extension register v3 (`path_specific_analogues`); none approved.\n"
            "- Per-extension Part 3 consequences: `part3_consequences` in the register. `author_approved = false` for every entry; SM NOT_DERIVED, 0/36.\n")
        open(ADP, "w", encoding="utf-8").write(s)
    print("register v3:", len(d["extensions"]), "extensions,", len(PATH_ANALOGUES), "path analogues")


if __name__ == "__main__":
    main()
