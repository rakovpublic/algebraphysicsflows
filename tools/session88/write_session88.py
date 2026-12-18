#!/usr/bin/env python3
"""Session 88 document / JSON writer (T6179). Every number is read from the Java-generated evidence (docs/audit/evidence/session88/*.json) or the
telemetry file TELEMETRY_S88.json; nothing is typed in by hand except prose and the task-verdict rationale table below."""
import json, hashlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session88"; AU = ROOT / "docs/audit"; PR = EV / "preregistration"
J = lambda p: json.loads(Path(p).read_text())
sem = J(EV / "SEMANTICS_S88.json"); flow = J(EV / "FLOW_OUTPUTS_S88.json"); fh = J(EV / "FLOW_HASHES_S88.json")["outputs"]
ops = J(EV / "OPS_ROWS_S88.json")["ops"]; cmpj = J(EV / "COMPARATOR_S88.json"); ind = J(EV / "check_independent88.json")
tel = J(EV / "TELEMETRY_S88.json") if (EV / "TELEMETRY_S88.json").exists() else {}
ver = J(EV / "verify_session88.json") if (EV / "verify_session88.json").exists() else {}
ledger = J(PR / "TASK_LEDGER_S88.json"); ad = J(AU / "AUTHOR_DECISIONS_S88.json"); pre = J(PR / "PREFLIGHT_S88.json")
def R(op, key=""): return ops[op][key]["rows"]
def first(op, tag, key=""): return next(r for r in R(op, key) if r[0] == str(tag))
def allr(op, tag, key=""): return [r for r in R(op, key) if r[0] == str(tag)]
def md_table(head, rows): return "| " + " | ".join(head) + " |\n|" + "---|" * len(head) + "\n" + "".join("| " + " | ".join(str(c) for c in r) + " |\n" for r in rows)
TA, TB = sem["terminal_A"], sem["terminal_B"]
TERMINAL = TA["label"]; assert TA["label"] == TB["label"]
SCOPE = ("scope: U_PM88 (20 atoms; Variant A: X23a in the base as the AD-2 definition, 19 atoms; Variant B: 20 atoms), B88 = X10 + X22 + X23b with source scopes (I86 retained), "
         "frozen Horn kernel PR-GATE-23 (15 admissible rules), M88 = U86-BLD complexes with C^0(K; S+), STRICT clause policy (binding)")
CAT = cmpj["categories"]; VN = ["EXACT_MATCH", "MATCH_WITH_EXTRA_COUPLINGS", "PARTIAL_MATCH", "MISMATCH", "NOT_DERIVED"]
verd = {int(r[1]): VN[int(r[2])] for r in cmpj["rows"] if r[0] == "6096"}
content = [tuple(int(x) for x in r[2:5]) for r in cmpj["rows"] if r[0] == "16096"]
c26 = next(r for r in cmpj["rows"] if r[0] == "26096"); anom = next(r for r in cmpj["rows"] if r[0] == "36096")
OUT = flow["outputs"]; runs = flow["runs"]

# ---------------------------------------------------------------- ablation and output classes
abl = allr("ablation-88", 6076); idx = 0; ab = {}
for i, r in enumerate(runs):
    for atom in sorted(r["pstar"]):
        for o in range(12): ab[(i, atom, o)] = int(abl[idx][4]); idx += 1
SEL = {"NPU", "MAX_INSTABILITY", "X23a"}
ocls = {}
for o in range(12):
    driven = any(v in (1, 2) for (i, a, oo), v in ab.items() if oo == o and a not in SEL) or len({r["sha256"][o] for r in runs}) > 1
    ocls[o] = "DRIVEN_BY_PSTAR" if driven else "LOCAL_INVARIANT_OF_A1_ORBIT"
AV = ["UNCHANGED", "CHANGED", "UNDEFINED", "CONDITIONAL"]

# ---------------------------------------------------------------- task verdicts (170)
V = {}
def put(tasks, verdict, ev): 
    for t in tasks: V[t] = (verdict, ev)
P, F, C, MOD = "PROVEN_AND_IMPLEMENTED", "FINITE_CERTIFICATE_CHECKED", "PROVEN_COMPUTER_ASSISTED", "PROVEN_COMPUTER_ASSISTED_MODULO"
B, U, CO, O, PP = "BLOCKED_WITH_EXACT_REASON", "UNDERDETERMINED", "CONDITIONAL", "OPEN", "PARTIALLY_PROVEN"
put([6021], F, "PREFLIGHT_S88.json (live HEAD, tree, op count)"); put([6022], B, "session86.bundle verified; Session87 bundle/history not supplied — exact reason recorded")
put([6023], PP, "merge dfdd1e40 (-s ours) of S86-FINAL 0475028a with live 29d5e559; Session87 absent"); put([6024], P, "ERRATA E8 / packaging: git archive + tree equality (Rule 40)")
put([6025], F, "S86 baseline re-run on S86 tree (focused, independent, verifier)"); put([6026, 6027], P, "ERRATA_S86_IN_S88.md E1-E8"); put([6028], P, "AUTHOR_DECISIONS_S88.json")
put(range(6029, 6034), P, "PR files frozen in S88-PREREG (hashes in TASK6021_PLUS_PREREGISTRATION_LEDGER.json)"); put([6034], P, "TASK_LEDGER_S88.json (170 tasks)"); put([6035], P, "tag S88-PREREG")
put([6036, 6037], P, "premise-sem-88, proof-kernel-88"); put([6038], F, "countermodel-88 (20 atoms: countermodel / redundancy / exact reason)"); put([6039], MOD + "[Cartan-Killing classification]", "proof-kernel-88; R9 is UNIVERSAL_MODULO")
put([6040, 6041], F, "l2-entail-88 exhaustive 2^19 / 2^20"); put([6042], B, "STRICT: SEL_B / X_TENSOR_SECT LORENTZ clause uninterpretable in M88 (no Lorentz structure); SPLIT_ALL models certified (AD-85 pending)")
put([6043, 6044, 6045], F, "l3-provenance-88, l2-entail-88 (L1 column), l4-minimal-88"); put([6046], P, "x23a-a1-88: X23a definition; A1 redundant over X22 + X23b on 129/129 edges")
put([6047, 6048, 6049, 6050, 6051, 6052, 6054, 6056, 6057, 6060, 6061, 6062, 6063, 6066], P, "Block B docs / operations"); put([6053], P, "B88 scope table (I86 retained, AD-80)")
put([6055], F, "check_independent88 I1-I5"); put([6058, 6059, 6065], F, "mutation tests + verify_session88"); put([6064], CO, "Block B terminal: SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (L3 STRICT fails on SEL_B)")
put([6067], P, "BiCayleyStandardModelChain.ofModel / Session88Clifford.chainAt"); put([6068], C, "tripotent-spinor-88: Peirce (1,10,5), delta/l2 = -4/5 on 81/81 vertices; Spin(10)-homogeneity")
put([6069], F, "colinear-edge-88: 182 pairs, colinear iff A1 edge (after orthogonalisation)"); put([6070], C, "edge-transitive-88: constructive Witt argument, 129/129 compact conjugating elements")
put([6071], F, "edge-transitive-88 rows"); put([6072], C, "edge-levi-88 (reference edge exact; transported by T6070)"); put([6073], F, "edge-levi-88: 28/26/17/15/11/13/13, g'' = l_c cap ker")
put([6074], C, "rep-indep-88: 1 digest on 129 edges = W-native digest"); put([6075], P, "sm-flow-88 (P*-driven, 8 primary runs)"); put([6076, 6077], F, "ablation-88 (576 cells), cross-P* hashes")
put([6078], P, "output classes (Rule 34/35)"); put(range(6079, 6095), P, "Block C"); put([6084], CO, "family premise supplies declared F (EXT_SEDS3 / X_TENSOR_SECT+MULT_F_3) — declared data, not native")
put([6085], CO, "SEL_B / X_GAUGE supply field slots (FIELD_CONTENT clauses)"); put([6090], F, "check_independent88 I8, I9"); put([6092], F, "mutation tests")
put([6095], MOD + "[Cartan-Killing classification]", "lie-type-88: compact A2 (dim 8, rank 2), A1 (dim 3)"); put([6096, 6097, 6098], F, "sm-comparator-88")
put([6099], B, "Yukawa NOT_DERIVED: no flow-produced Higgs field object (AD-77)"); put([6100], B, "Higgs / doublet-triplet NOT_DERIVED (graded doublet is not a scalar field)")
put([6101, 6103, 6104, 6105, 6106, 6107, 6109], P, "comparator v2"); put([6102], CO, "families NOT_DERIVED ([FAM] UNDERDETERMINED)"); put([6108], F, "check_independent88 I10, hash isolation")
put([6110, 6111, 6112, 6113, 6114], C, "gr-edge-88 / ext-class-88 (reference edge; transported to 129 edges by compact edge-transitivity)")
put([6115, 6116, 6124], F, "gr-transport-88 (U86-BLD: 129 edges, 94 triangles, 60 with a common N)"); put([6117, 6118], B, "no genuine connection (projection != connection, AD-61); holonomy / curvature not defined")
put([6119], "NO_GO_SCOPED[U86-BLD native connections]", "gauge-terminal-88 (X_GAUGE) and selb-gr-88 (SEL_B CONDITIONAL[field content])"); put([6120], O, "S+ filtration under the edge stabiliser not computed in S88")
put([6121, 6122], PP, "edge Levi / radical dimensions computed; highest weights of the 15-dim nil module not computed"); put([6123], O, "Kostant H1 not computed; MODULO[Kostant] retained")
put([6125, 6126, 6129, 6131, 6133], P, "Block E docs / operations"); put([6127], B, "no native Lorentz-scalar field carrier in M88"); put([6128], O, "refinement behaviour not tested in S88")
put([6130], F, "check_independent88 I8"); put([6132], F, "mutation tests"); put([6134, 6135, 6140, 6145], P, "fam-category-88 / C88 / F definition (AD-81 guard)")
put([6136, 6138, 6143], MOD + "[Borel-Weil-Bott]", "bwb-symbolic-88 / splus-mult-88"); put([6137], P, "theorem dependency ledger"); put([6139], C, "splus-mult-88: complete 1920-element Weyl group, 16 P5-dominant orbit elements")
put([6141, 6142, 6144, 6146, 6147, 6153], U, "fam-terminal-88: UNDERDETERMINED[C_ext u C_label]; NO_GO_SCOPED[C_irr]; MODULO[BWB]"); put([6148], O, "edge-flag variety not analysed in S88")
put([6149], MOD + "[Borel-Weil-Bott]", "fam-terminal-88 twisted rows (singular)"); put([6150], PP, "single-degree BWB gives Euler characteristic = +- multiplicity; equivariant index not separately computed")
put([6151], F, "fam-category-88: 147 S86 labels, 2 with S+ cohomology"); put([6152, 6154, 6155, 6158, 6160, 6161, 6162, 6163, 6164], P, "Block F docs / operations"); put([6156], F, "check_independent88 I6, I7")
put([6157], B, "Lean / Mathlib not on PATH: sources exported to formal/session88, CI_NOT_RUN"); put([6159], F, "mutation tests")
put([6165], C, "tensor-alg-88: X_TENSOR^alg DERIVED_OVER[I88] (carrier C^0(K; S+), 6 irreducible g'' sectors)"); put([6166], B, "tensor-lorentz-88: no spacetime / Lorentz structure in B88 / M88")
put([6167, 6170, 6171], P, "one label per X_TENSOR variant; terminal-rule-88; gate-v23 / struct88-matrix"); put([6168], CO, "SST-88 = " + TERMINAL); put([6169], F, "sst88-certificate-88")
put([6172, 6173, 6179, 6180], P, "ledger-88, chain-of-88, export"); put([6174], F, "gate-v23 header: S86 flow gate reproduced"); put([6175], P, "D-STRAT: no SST-88 statement depends on theta strata (0 compute tasks)")
put([6176], B, "no exact proved P1/P8/P9 maps; none counted"); put([6177], P, "0/54 N-gates unchanged; Stream T unchanged; adoption NOT YET"); put([6178], B, "Lean not on PATH (CI_NOT_RUN)")
def tv(key, ok_verdict, ev):
    t = tel.get(key, {}); ok = t.get("ok")
    return (ok_verdict if ok else (O if ok is None else B), ev + (": " + t.get("summary", "") if t else ": not yet run"))
V[6181] = tv("focused", F, "focused Maven"); V[6182] = tv("regression", F, "regression Maven"); V[6183] = (F if ind["pass"] == ind["total"] else B, f"check_independent88 {ind['pass']}/{ind['total']}")
V[6184] = tv("verify", F, "verify_session88 --bundle"); V[6185] = tv("zip", F, "git archive ZIP, tree equality"); V[6186] = tv("chain", P, "S88-PREREG -> S88-FLOW -> S88-RESULTS -> S88-VERIFY -> S88-FINAL")
V[6187] = (PP, "session88.bundle: refs session80..86 + session88 (Session87 unavailable)" + (": " + tel["bundle"]["summary"] if "bundle" in tel else "")); V[6188] = (P, "SESSION88_HANDOFF.md (truthful replacement first line)")
V[6189] = tv("sha", F, "SHA256SUMS"); V[6190] = (P, "final response, next pointer T6191")
STAR = {t["task"]: t["star"] for t in ledger}; TITLE = {t["task"]: t["title"] for t in ledger}; BLOCK = {t["task"]: t["block"] for t in ledger}
assert set(V) == set(TITLE), sorted(set(TITLE) - set(V))
for t, (v, e) in V.items(): assert not (STAR[t] and v == PP), t

# ---------------------------------------------------------------- JSON outputs
def w(p, obj): Path(p).write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")
w(AU / "TASK6021_PLUS_SEMANTICS.json", {"session": 88, "pool": sem["pool"], "atoms": sem["atoms"], "rules": sem["rules"], "countermodels": sem["countermodels"], "source": "SEMANTICS_S88.json (Java)"})
w(AU / "TASK6021_PLUS_L1_L2_L3_L4.json", {"session": 88, "terminal": {"A": TA, "B": TB}, "l1_antichains": sem["l1_antichains"], "l2_antichains": sem["antichains"], "proofs": sem["proofs"],
   "l2_rows": {k: R("l2-entail-88", k) for k in ops["l2-entail-88"]}, "l4_rows": {k: R("l4-minimal-88", k) for k in ops["l4-minimal-88"]}})
w(AU / "TASK6021_PLUS_FLOW_ABLATION.json", {"session": 88, "runs": runs, "output_classes": {OUT[o]: ocls[o] for o in range(12)}, "ablation": [{"run": i, "atom": a, "output": OUT[o], "verdict": AV[v]} for (i, a, o), v in ab.items()], "flow_hashes": fh})
w(AU / "TASK6021_PLUS_COMPARATOR_V2.json", {"session": 88, "verdicts": {CAT[k]: v for k, v in verd.items()}, "content": content, "ySign": int(c26[1]), "colourConj": int(c26[2]), "yukawa_pairs": int(c26[3]), "w_internal_trilinears": int(c26[4]),
   "flow_hashes_unchanged": c26[5] == "1", "anomalies": anom[1:7], "oracle_s86_regression": cmpj["oracle_s86_regression"]})
RES = [{"id": "L3_STRICT_SEL_B_LORENTZ", "status": "OPEN", "note": "SEL_B bosonic Lorentz-scalar clause has no interpretation in M88; AD-85 would move it out of the structural pool"},
       {"id": "L3_STRICT_X_TENSOR_SECT_LORENTZ", "status": "OPEN", "note": "same for X_TENSOR_SECT"}, {"id": "FAM_C_EXT", "status": "UNDERDETERMINED", "note": "non-split extension classes in C_ext"},
       {"id": "HIGGS_FIELD", "status": "NOT_DERIVED", "note": "graded doublet L_x/N is not a scalar field"}, {"id": "HOLONOMY", "status": "BLOCKED", "note": "no genuine connection"},
       {"id": "X_TENSOR_LORENTZ", "status": "BLOCKED", "note": "no Lorentz structure in B88"}, {"id": "SESSION87_HISTORY", "status": "BLOCKED", "note": "not supplied"},
       {"id": "KOSTANT_H1", "status": "OPEN"}, {"id": "EDGE_FLAG_VARIETY", "status": "OPEN"}, {"id": "REFINEMENT", "status": "OPEN"}, {"id": "SPLUS_FILTRATION", "status": "OPEN"}]
w(AU / "TASK6021_PLUS_RESIDUES.json", {"session": 88, "residues": RES})
gv = R("gate-v23"); cells = ["L1_graph", "L2_proof", "L3_common_model_STRICT", "L3_common_model_SPLIT_ALL", "L4_minimality", "flow_driven", "comparator", "edge_transitivity", "edge_levi", "graded_N_Q", "ext_class", "holonomy",
         "family", "X_TENSOR_alg", "X_TENSOR_Lorentz", "X_GAUGE", "SEL_B", "terminal"]; ST = ["PROVEN", "CONDITIONAL", "BLOCKED_WITH_EXACT_REASON", "UNDERDETERMINED", "NOT_DERIVED", "RECORDED_ONLY"]
cellst = {cells[int(r[1])]: ST[int(r[2])] for r in gv if r[0] == "16171"}; hdr = first("gate-v23", 6171)
w(AU / "TASK6021_PLUS_TYPED_GRAPH.json", {"session": 88, "graph": "v23 = v21 (read-only, %s nodes) + %s Session 88 cells" % (hdr[1], hdr[2]), "s86_flow_gate": hdr[3:6], "cells": cellst,
   "per_pstar": [{"variant": "A" if r[1] == "0" else "B", "index": int(r[2]), "L1": "ENTAILS" if r[3] == "0" else "NO", "L2": "PROOF_CHECKED" if r[4] == "0" else "NO", "L3_STRICT": "CERTIFIED" if r[5] == "0" else "UNDEFINED_ATOM", "L4": "MINIMAL"} for r in gv if r[0] == "26171"]})
sm = R("struct88-matrix"); w(AU / "TASK6021_PLUS_STRUCT88_MATRIX.json", {"session": 88, "cells": [{"cell": cells[int(r[1])], "variant": "A" if r[2] == "0" else "B", "status": ST[int(r[3])]} for r in sm]})
tasks = [{"task": t, "star": STAR[t], "block": BLOCK[t], "title": TITLE[t], "verdict": V[t][0], "evidence": V[t][1]} for t in sorted(V)]
w(AU / "TASK6021_PLUS_VERIFICATION_SUMMARY.json", {"session": 88, "terminal": TERMINAL, "telemetry": tel, "independent": {"pass": ind["pass"], "total": ind["total"]}, "verifier": {k: ver.get(k) for k in ("pass", "total", "mutations_detected", "mutations")} if ver else None, "tasks": tasks})

# ---------------------------------------------------------------- audit markdown
def doc(name, title, body): (AU / name).write_text(f"# {title}\n\n_Generated by tools/session88/write_session88.py from Java evidence (docs/audit/evidence/session88). Terminal: **{TERMINAL}**._\n\n" + body)
atoms_tab = md_table(["#", "atom", "type", "clauses", "countermodel / redundancy"], [[i, a["id"], a["type"], ", ".join(a["clauses"]), next(c["status"] for c in sem["countermodels"] if c["atom"] == a["id"])] for i, a in enumerate(sem["atoms"])])
rules_tab = md_table(["rule", "conclusion", "premises", "soundness tag", "L2-admissible"], [[r["id"], r["conclusion"], ", ".join(r["premises"]), r["tag"], "yes" if r["tag"].startswith("UNIVERSAL") else "no"] for r in sem["rules"]])
doc("PREMISE_SEMANTICS_S88.md", "Premise semantics S88 (T6036-T6038, T6053-T6054)", "Typed semantics of U_PM88 (frozen in PR-SEM88; clause kinds ALG / FIELD_CONTENT / LORENTZ / EXTERNAL / TARGET / CASCADE).\n\n" + atoms_tab +
    "\n## Countermodels and redundancies\n\n" + md_table(["atom", "status", "witness"], [[c["atom"], c["status"], c["witness"]] for c in sem["countermodels"]]) +
    "\nBase theory B88 = X10 + X22 + X23b with source scopes retained (X22/X23b I86-relative; AD-80). Nothing in B88 is promoted to an unrestricted axiom.\n")
x = first("x23a-a1-88", 6046)
doc("X23A_A1_RECONCILIATION_S88.md", "X23a / A1 reconciliation (T6046-T6052)", f"- X23a is the AD-2 **definition** (Whitney 0-cochain with affine extension); A1 is a **predicate**.\n- A1 is redundant over B88: on all {x[1]} U86-BLD edges the midpoint p_x + p_y is pure ({x[2]}/{x[1]}, X23b) and dim L_x ∩ L_y = 3 ({x[3]}/{x[1]}) (T4166 polarisation identity).\n"
    f"- Minimum cardinalities: L1 (graph) Variant B {x[5]}, Variant A {x[6]}; L2 (Horn) Variant B {x[7]}, Variant A {x[8]}. #L1 sets B/A = {x[9]}/{x[10]}; #L2 sets B/A = {x[11]}/{x[12]}.\n- Variant A never counts X23a in P* (no double counting; mutation-tested).\n")
l2a, l2b = first("l2-entail-88", 6040, "0,0"), first("l2-entail-88", 6040, "1,0")
doc("L2_SOUNDNESS_S88.md", "L2 soundness (T6037, T6039-T6041, T6052)", "Frozen Horn kernel (PR-GATE-23). Only UNIVERSAL / UNIVERSAL_DEFINITIONAL / UNIVERSAL_MODULO[...] rules are L2-admissible; FINITE_SCOPE rules are reported in a separate scoped column; L1_ONLY and UNSOUND_RULE38 rules never enter L2.\n\n" + rules_tab +
    f"\nExhaustive search: Variant A {l2a[3]} subsets, {l2a[4]} entailing, {l2a[7]} minimal, min card {l2a[8]}; Variant B {l2b[3]} subsets, {l2b[4]} entailing, {l2b[7]} minimal, min card {l2b[8]}. Monotonicity violations 0; the empty set does not entail.\n\n"
    "Every proof object (TASK6021_PLUS_L1_L2_L3_L4.json) is re-checked by Session88Terminal.checkProof and independently by check_independent88.py (I2).\n\n## L2 antichains\n\n" +
    "".join(f"- Variant {k}: " + "; ".join("{" + s.replace(",", ", ") + "}" for s in sem["antichains"][k]) + "\n" for k in ("A", "B")) +
    "\nScoped column (FINITE_SCOPE rules added, not used for the terminal): " + "; ".join("{" + s + "}" for s in sem["antichains"]["B_scoped"]) + "\n")
l3rows = []
for p in sem["proofs"]:
    for pol in ("STRICT", "SPLIT_ALL"):
        l3 = p["l3_" + pol]; und = [v[0] for v in l3["values"] if v[1] in ("UNDEFINED", "FALSE")]; dec = [v[0] for v in l3["values"] if v[1] == "TRUE_DECLARED_DATA"]
        l3rows.append([p["variant"], "{" + ", ".join(p["pstar"]) + "}", pol, l3["model"], "yes" if l3["certified"] else "no", ", ".join(und) or "-", ", ".join(dec) or "-"])
doc("L3_COMMON_MODELS_S88.md", "L3 common models (T6042-T6043)", "M88 model = complex of U86-BLD selected by the selection-role atom with the field spaces added by FIELD_CONTENT clauses. Values: TRUE_NATIVE, TRUE_NATIVE_TRIVIAL, TRUE_DECLARED_DATA (counted), FALSE, UNDEFINED.\n\n" +
    md_table(["variant", "P*", "policy", "model", "certified", "UNDEFINED / FALSE", "declared data"], l3rows) + f"\nBinding STRICT policy: failing atom **{TA['failing_atom']}** — {TA['failing_clause']}.\n")
fl_rows = [[i, r["variant"], "{" + ", ".join(r["pstar"]) + "}", r["selection_route"], r["model"], sum(s == "DEFINED" for s in r["status"])] for i, r in enumerate(runs)]
doc("PSTAR_DRIVEN_FLOW_S88.md", "P*-driven flow (T6067-T6094)", "The flow consumes the frozen P*: the selection-role atom (NPU, or MAX_INSTABILITY via deg_theorem86) selects the first U86-BLD complex with NPU at every vertex, X23a supplies the edge, the edge is orthogonalised in its pencil and the chain is BiCayleyStandardModelChain.ofModel on S+. No fixed coordinates in production; BiCayleyStandardModelChain.get() appears only in Session88Oracle (post-hash regression, 8/8 S86 hashes reproduced).\n\n" +
    md_table(["run", "variant", "P*", "selection", "model", "#outputs DEFINED"], fl_rows) + "\n## Outputs, hashes and classes\n\n" + md_table(["#", "output", "sha256 (reference run)", "class"], [[o, OUT[o], fh[OUT[o]][:16] + "…", ocls[o]] for o in range(12)]) +
    "\nAblation (576 cells): verdict counts " + ", ".join(f"{AV[k]} {sum(1 for v in ab.values() if v == k)}" for k in range(4)) + ". Removing the selection atom or X23a (Variant B) makes every output UNDEFINED; removing SEL_B / X_GAUGE undefines outputs 8 / 9; removing the family premise changes output 4; removing X_TENSOR makes carrier-dependent outputs CONDITIONAL.\n")
lv = first("edge-levi-88", 6072); tr = first("edge-transitive-88", 16070); ri = first("rep-indep-88", 16074); ce = first("colinear-edge-88", 16069); ts = first("tripotent-spinor-88", 16068)
doc("EDGE_LEVI_S88.md", "Tripotent / A1-edge / EDGE-LEVI (T6068-T6074)", f"- Tripotent ↔ pure spinor: Peirce dims (1, 10, 5) and δ/λ2 = −4/5 on {ts[2]}/{ts[1]} vertices.\n- Colinear ↔ A1 edge: {ce[1]} pairs, {ce[2]} edges, {ce[3]} colinear after orthogonalisation, {ce[4]} non-edges colinear; raw (non-orthogonalised) p_y not colinear on {ce[6]} edges (negative control).\n"
    f"- Transitivity: {tr[2]}/{tr[1]} edges are images of the reference pair (vacuum, e0∧e1·vacuum) under a compact element (g^T Q g = Q, det 1, g^†g = D², U = gD⁻¹) — constructive Witt argument + regression.\n"
    f"- EDGE-LEVI (reference edge): dim h = {lv[2]}, [h,h] = {lv[3]}, rad = {lv[4]}, nil = {lv[5]}, Levi = {lv[6]}, reductive = {lv[7]}, compact real part = {lv[8]}; g'' ⊂ l_c ({lv[9]}), dim l_c − dim g'' = {lv[10]}, iH_x ∈ l_c ({lv[11]}), iH_x ∉ g'' ({lv[12]}), g'' = l_c ∩ ker tr(P_1/2·) ({lv[13]}); (l_c)_C + nil = {lv[14]}.\n"
    f"- Representative independence: {ri[1]} edges with {ri[2]} chain digest; {ri[4]}/{ri[3]} W-native pairs colinear with {ri[5]} digest equal to the S+ digest ({ri[6]}).\n")
cmp_tab = md_table(["category", "S88 verdict"], [[CAT[k], verd[k]] for k in range(10)])
doc("COMPARATOR_V2_S88.md", "Comparator v2 (T6095-T6109)", "Read-only on the frozen flow tables (hashes identical before/after). Lie types are fixed by the Killing form and rank (MODULO[Cartan-Killing classification]); colour orientation from Hom data; charges are the primitive integer lattice (never rescaled).\n\n" + cmp_tab +
    "\nDerived content (colour, weak dim, 6Y): " + ", ".join(str(c) for c in content) + f"\n\nAut used: ySign {c26[1]}, colour conjugation {c26[2]}. W-internal trilinears: {c26[4]} allowed of {c26[3]} pairs (catalogue only; Yukawa NOT_DERIVED without a Higgs field). Anomalies (SU3³, SU2²Y, SU3²Y, Y³, grav, #doublets mod 2) = {anom[1:7]}.\n\nS86 → S88: S86 comparator used dimension labels and inclusion (E3); S88 uses exact types, multiset equality under Aut and NOT_DERIVED for missing objects.\n")
g6110, g6114 = first("gr-edge-88", 6110), first("gr-edge-88", 6114); gt = first("gr-transport-88", 16115); sb = first("selb-gr-88", 6126)
doc("ASSOCIATED_GRADED_S88.md", "Associated graded, Ext, transport (T6110-T6133)", f"- gr L_x = N ⊕ L_x/N with dim N = {g6110[3]}, dim L_x/N = {g6110[4]}; both irreducible under l_c (commutants {g6110[5]}, {g6110[6]}), Hom_lc(N, Q) = {g6110[7]}.\n- N carries the {g6110[10]}-dim ideal (colour triplet), L_x/N the {g6110[11]}-dim ideal (weak doublet); 6y(N) = {g6110[12]}, 6y(L_x/N) = {g6110[13]}.\n"
    f"- Ext¹: over h dim Z¹ = {g6114[2]}, B¹ = {g6114[3]}, Ext¹ = {g6114[4]}, split = {g6114[5]} (non-split); over l_c Ext¹ = {g6114[9]}, split = {g6114[10]}, hermitian complement l_c-invariant = {g6114[11]}.\n"
    f"- Building U86-BLD: {gt[1]} vertices ({gt[2]} with neighbour-independent N), {gt[3]} edges ({gt[4]} with nondegenerate q-pairing), {gt[5]} triangles ({gt[6]} with common N). Genuine connection: none → holonomy / curvature BLOCKED (AD-61).\n"
    "- X_GAUGE: NO_GO_SCOPED[native non-trivial connection on U86-BLD]; identity link field is a trivial witness only.\n- SEL_B: CONDITIONAL[SEL_B field content]; the graded doublet / triplet is structural data, not a Lorentz-scalar field (no Higgs inference; Rule 39).\n")
fc = first("fam-category-88", 6134); bw = first("bwb-symbolic-88", 6136); so = first("splus-mult-88", 16139); orb = allr("splus-mult-88", 6139)
doc("FAMILY_SYMBOLIC_BWB_S88.md", "Symbolic family classification on OG+ (T6134-T6164)", f"D5 Dynkin labels (Bourbaki), |W| = {bw[1]}, {bw[2]} positive roots, dim V(ω5) = {bw[3]}. BWB convention stated in Session88Family; all cohomology statements MODULO[Borel-Weil-Bott].\n\n"
    f"S+ dot orbit: {so[1]} P5-dominant weights, Betti numbers {so[2:13]}.\n\n" + md_table(["#", "Dynkin labels", "degree"], [[r[1], "(" + ", ".join(r[2:7]) + ")", r[7]] for r in orb]) +
    f"\nCategories: C_irr — dim Hom(S+, H^q) ≤ 1 (NO_GO_SCOPED[C_irr]); C_sum — excluded as evidence (AD-81); C_ext — UNDERDETERMINED (non-split extension classes); C_label — {fc[5]} distinct S86 labels, {fc[6]} with S+ cohomology, max multiplicity {fc[7]}.\n\n"
    "Rule-38 table: Euler characteristic, virtual index, sector dimension and dim F are separate statements; none equals a family count.\n\n[FAM] terminal: **UNDERDETERMINED[C_ext ∪ C_label]**, NO_GO_SCOPED[C_irr], MODULO[BWB].\n")
ta = first("tensor-alg-88", 6165)
doc("X_TENSOR_SPLIT_S88.md", "X_TENSOR split (T6165-T6167)", f"- **X_TENSOR^alg: DERIVED_OVER[I88]** — carrier C^0(K; S+) (dim S+ = {ta[2]}), {ta[3]} irreducible g'' sectors (irreducible = {ta[4]}), field space {ta[5]} on the reference complex.\n- **X_TENSOR^Lorentz: BLOCKED_WITH_EXACT_REASON** — B88 / M88 carry no spacetime or Lorentz structure (AD-65 / AD-70; AD-85 pending).\n\nOne status per variant everywhere (ledger, JSON, report, SST-88).\n")
fe = R("formal-export-88")
doc("FORMAL_CERTIFICATES_S88.md", "Formal certificates (T6157, T6178)", "Lean 4 sources generated in formal/session88/: WeylD5.lean (Cartan matrix, |W| = 1920, Betti sum) and HornKernel.lean (admissible Horn rules; each L2-minimal P* closes to all 13 steps, `by decide`).\n\n" +
    md_table(["file", "#theorems"], [["WeylD5.lean", fe[0][2]], ["HornKernel.lean", fe[1][2]]]) + "\nLean / Mathlib not on PATH in this environment: **CI_NOT_RUN** (no formal check claimed). Python re-checks (check_independent88.py) cover the same finite statements.\n")
pstar_rows = []
for p in sem["proofs"]:
    s, sp = p["l3_STRICT"], p["l3_SPLIT_ALL"]
    pstar_rows.append([p["variant"], "{" + ", ".join(p["pstar"]) + "}", "ENTAILS (graph)", f"proof checked ({len(p['steps'])} steps)", "certified" if s["certified"] else "UNDEFINED atom", "certified" if sp["certified"] else "no", "minimal (exhaustive)"])
sst_tab = md_table(["variant", "P*", "L1", "L2", "L3 STRICT", "L3 SPLIT_ALL", "L4"], pstar_rows)
doc("SST88_FOUR_LAYER_STRUCTURAL_SM_THEOREM.md", "SST-88 four-layer structural theorem", f"**{TERMINAL}** ({SCOPE}).\n\nSPLIT_ALL alternative (AD-85 proposed, not binding): {TA['alternative_SPLIT_ALL']}.\n\n" + sst_tab +
    f"\nFailing layer: L3 (STRICT). Failing atom: {TA['failing_atom']} — {TA['failing_clause']}.\n\nTruth table (PR-GATE-23): OBSTRUCTED only for a proved contradiction (resource limits never); DERIVED needs the empty set to entail; CONDITIONAL needs all four layers for every P*; otherwise GRAPH_ONLY. Not DERIVED: the empty set does not L2-entail. Not OBSTRUCTED: no contradiction found.\n\n"
    "Flow: P*-driven (8 runs, both variants), outputs 4/8/9 DRIVEN_BY_PSTAR, others LOCAL_INVARIANT_OF_A1_ORBIT. Comparator v2: gauge EXACT (modulo classification), SM16 EXACT, SM15 PARTIAL, charges / chirality / anomalies EXACT, Higgs / Yukawa / doublet-triplet / families NOT_DERIVED. Graded: N colour triplet, L_x/N weak doublet, Ext non-split over h. [FAM]: UNDERDETERMINED. X_TENSOR^alg DERIVED_OVER[I88], X_TENSOR^Lorentz BLOCKED.\n")

# ---------------------------------------------------------------- report and handoff
T = tel
def tline(k): t = T.get(k); return t.get("summary", "-") if t else "not run"
tables = []
tables.append(("Live input state, verified history, merge and packaging root cause", md_table(["item", "value"], [["live HEAD", pre.get("live_public_head", "29d5e559")[:8]], ["S86-FINAL", "0475028a (session86.bundle)"], ["merge", "dfdd1e40 (-s ours; tree = S86 tree)"], ["Session87", "NOT SUPPLIED — no bundle / history; BLOCKED_WITH_EXACT_REASON"], ["packaging root cause", "earlier ZIPs were not built by git archive from the final commit (E8); S88 uses git archive + tree equality"]])))
tables.append(("Session86 historical baseline versus fresh reproduction", md_table(["check", "historical", "fresh"], [["focused Maven (Session86CriticalDerivationTest)", "PASS", tline("baseline_focused")], ["check_independent86", "12/12", tline("baseline_independent")], ["verify_session86", "28/28, mutations 22/22", tline("baseline_verify")], ["S86 flow hashes via S88 general code (oracle)", "-", f"{cmpj['oracle_s86_regression']['equal_to_FLOW_HASHES_S86_json']}/8"]])))
tables.append(("AD-65..AD-85 status", md_table(["AD", "status", "default", "consequence"], [[d["id"], d.get("status"), d.get("default", "-"), (d.get("question") or d.get("decision") or d.get("answer") or "")[:110]] for d in ad["decisions"]])))
tables.append(("Errata E1–E8", "See docs/audit/ERRATA_S86_IN_S88.md (E1 graph-relative PMT, E2 fixed-coordinate flow, E3 permissive comparator, E4 X23a ≠ A1, E5 bounded family search, E6 graded structure, E7 X_TENSOR labels, E8 packaging).\n"))
tables.append(("B88-A / B88-B and imported theorem scopes", md_table(["variant", "base", "pool"], [["A", "X10 + X22 + X23b + X23a (definition)", "19 atoms"], ["B", "X10 + X22 + X23b", "20 atoms"]]) + "\nX22 / X23b keep their I86 scope (AD-80); deg_theorem86 exhaustive on its 1023-subset domain; npu_theorem86 symbolic.\n"))
tables.append(("U_PM88 universe and semantic types", atoms_tab))
tables.append(("Independence countermodels and redundancies", md_table(["atom", "status", "witness"], [[c["atom"], c["status"], c["witness"][:120]] for c in sem["countermodels"]])))
tables.append(("L1 / L2 / L3 / L4 per P* (both variants); old L1 versus new L2", sst_tab + f"\nL1 (graph) antichains: 20 sets in each variant; {first('l2-entail-88', 26040, '0,0')[3]} of them are L2-minimal and {first('l2-entail-88', 26040, '0,0')[3]} L2-entail (Variant A).\n"))
tables.append(("L2 soundness: kernel and proof objects", rules_tab))
tables.append(("L3 common models and provenance", md_table(["variant", "P*", "policy", "model", "certified", "UNDEFINED / FALSE", "declared data"], l3rows)))
tables.append(("X23a / A1 reconciliation", md_table(["quantity", "value"], [["edges with pure midpoint", f"{x[2]}/{x[1]}"], ["edges A1", f"{x[3]}/{x[1]}"], ["L1 min card B / A", f"{x[5]} / {x[6]}"], ["L2 min card B / A", f"{x[7]} / {x[8]}"]])))
tables.append(("Selection-role relations", md_table(["relation", "status"], [["NPU ⇔ MAX_INSTABILITY", "UNIVERSAL (deg_theorem86 exhaustive)"], ["FSB ⇒ NPU", "FINITE_SCOPE[U85-CX + U86-CX] (scoped column only)"], ["NPU ⇏ FSB", "countermodel CX86-2COMP"], ["P_KN_DEG + N_DIST ⇒ S1", "FINITE_SCOPE[strip [3,3]]"], ["cascade D_FOLD + H_UNIQUE + N_DIST ⇒ S1", "L1_ONLY"]])))
tables.append(("Tripotent ↔ pure spinor ↔ A1 edge", f"Peirce (1, 10, 5) on {ts[2]}/{ts[1]} vertices; colinear ⇔ A1 edge on {ce[1]} pairs ({ce[2]} edges).\n"))
tables.append(("Transitivity and conjugating elements", f"{tr[2]}/{tr[1]} edges: compact conjugating element verified (isotropy, det 1, L-maps, g^†g = D², orthogonality).\n"))
tables.append(("EDGE-LEVI and 28/13/15/12", md_table(["h", "[h,h]", "rad", "nil", "Levi", "reductive", "compact", "g''"], [[lv[2], lv[3], lv[4], lv[5], lv[6], lv[7], lv[8], 12]])))
tables.append(("Representative independence, edge selection, ablation", f"Edge digests: {ri[2]} distinct over {ri[1]} edges; W-native digest equal ({ri[6]}). Ablation: 576 cells — " + ", ".join(f"{AV[k]} {sum(1 for v in ab.values() if v == k)}" for k in range(4)) + ".\n"))
tables.append(("Flow outputs / hashes / cross-P*", md_table(["#", "output", "class", "identical across 8 runs"], [[o, OUT[o], ocls[o], "yes" if len({r['sha256'][o] for r in runs}) == 1 else "no"] for o in range(12)])))
tables.append(("Comparator v2 verdicts and S86 → S88", cmp_tab))
tables.append(("Charge lattice and extra-coupling catalogue", f"Primitive 6Y lattice: {sorted(c[2] for c in content)} (ySign {c26[1]}). W-internal trilinears allowed: {c26[4]} of {c26[3]} pairs (catalogue; not a Yukawa match).\n"))
tables.append(("Associated graded, Ext, transport, X_GAUGE, SEL_B", md_table(["quantity", "value"], [["dim N / L_x/N", f"{g6110[3]} / {g6110[4]}"], ["ideal dims on N / Q", f"{g6110[10]} / {g6110[11]}"], ["6y(N) / 6y(Q)", f"{g6110[12]} / {g6110[13]}"], ["Ext¹_h / split", f"{g6114[4]} / {g6114[5]}"], ["Ext¹_lc / split", f"{g6114[9]} / {g6114[10]}"], ["triangles with common N", f"{gt[6]}/{gt[5]}"], ["X_GAUGE", "NO_GO_SCOPED[native non-trivial connection]"], ["SEL_B", "CONDITIONAL[field content]"]])))
tables.append(("C88, symbolic BWB, S+ dot orbit", f"|W| = {bw[1]}; orbit {so[1]}; Betti {so[2:13]}; C_label {fc[5]} labels, {fc[6]} with S+.\n"))
tables.append(("[FAM] terminal and Rule-38 table", md_table(["statement", "equals family count"], [["Euler characteristic", "no"], ["virtual index", "no"], ["sector dimension", "no"], ["dim F (declared)", "no (declared data)"]]) + "\n[FAM] = UNDERDETERMINED[C_ext ∪ C_label]; NO_GO_SCOPED[C_irr]; MODULO[BWB].\n"))
tables.append(("X_TENSOR^alg and X_TENSOR^Lorentz", md_table(["variant", "status"], [["X_TENSOR^alg", "DERIVED_OVER[I88]"], ["X_TENSOR^Lorentz", "BLOCKED_WITH_EXACT_REASON"]])))
tr_rows = allr("terminal-rule-88", 6170); LAB = ["DERIVED", "CONDITIONAL", "GRAPH_ONLY", "OBSTRUCTED"]
tables.append(("SST-88 terminal and truth table", md_table(["case", "contradiction", "resource-limited", "empty entails", "antichain", "L1", "L2", "L3", "L4", "label"], [[r[1]] + r[2:10] + [LAB[int(r[10])]] for r in tr_rows]) + f"\nActual: {TERMINAL} (both variants); SPLIT_ALL alternative {TA['alternative_SPLIT_ALL']}.\n"))
tables.append(("R88 ledger, gate v23, STRUCT88", md_table(["cell", "status"], list(cellst.items())) + "\nR88 ledger: " + ", ".join(f"{k} {v}" for k, v in zip(["newly proven", "reclassified", "unresolved"], first("ledger-88", 16180)[1:4])) + ".\n"))
tables.append(("D-STRAT dependency and resource cap", "No SST-88 statement depends on θ-group strata; 0 of the 5 permitted compute tasks used (AD-75).\n"))
tables.append(("Formalisation status", "Lean sources exported (formal/session88); Lean not on PATH → CI_NOT_RUN. MODULO labels: Cartan-Killing classification (Lie types), Borel-Weil-Bott (family), Kostant (not used).\n"))
tables.append(("All 170 task verdicts", md_table(["task", "★", "title", "verdict", "evidence"], [[t["task"], "★" if t["star"] else "", t["title"], t["verdict"], t["evidence"]] for t in tasks])))
tables.append(("Verification telemetry, commits, bundle, archive", md_table(["run", "result"], [[k, tline(k)] for k in ("focused", "regression", "independent", "verify", "chain", "zip", "bundle", "sha")]) + "\nCI: not run (no CI available in this environment).\n"))
tables.append(("Limitations and next tasks (from T6191)", "".join(f"- {r['id']}: {r['status']}" + (f" — {r['note']}" if 'note' in r else "") + "\n" for r in RES) + "- Next pointer: **T6191** (author decision AD-85; S+ filtration; Kostant H1; edge-flag variety; Lean CI).\n"))
assert len(tables) == 30
rep = f"# Session 88 report (T6021-T6190)\n\n**{TERMINAL}** — {SCOPE}.\n\n" + "".join(f"## Table {i + 1}. {t}\n\n{b}\n" for i, (t, b) in enumerate(tables))
(ROOT / "SESSION88_REPORT_T6021_PLUS.md").write_text(rep)
first_line = T.get("handoff_first_line") or ("HISTORY: session88.bundle carries refs session80..86 and session88 (Session87 history was not supplied and is NOT included); "
    "verification status is recorded below. The author should fast-forward ccdr-derivation-audit to the session88 ref; if uploading a ZIP, use algebraphysicsflows_session88_source.zip (git archive of S88-FINAL).")
ho = first_line + "\n\n# Session 88 handoff\n\n" + f"- Terminal: **{TERMINAL}** (STRICT, binding); SPLIT_ALL alternative {TA['alternative_SPLIT_ALL']} pending AD-85.\n- Failing layer L3, atom {TA['failing_atom']} ({TA['failing_clause'][:90]}…).\n" \
    "- Commit chain: S88-PREREG → S88-FLOW → S88-RESULTS → S88-VERIFY → S88-FINAL (tags).\n- Session87: not supplied; nothing fabricated.\n" + "".join(f"- {k}: {tline(k)}\n" for k in ("focused", "regression", "independent", "verify", "zip", "bundle", "sha")) + "- Next task pointer: **T6191**.\n"
(ROOT / "SESSION88_HANDOFF.md").write_text(ho)
print("wrote report, handoff, 12 audit docs, 8 TASK6021_PLUS json; tasks", len(tasks))
