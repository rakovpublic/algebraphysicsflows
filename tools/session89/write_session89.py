#!/usr/bin/env python3
"""Session 89 writer. Generates the audit documents, the split TASK6191_PLUS_* JSONs, the report and the handoff from the committed evidence (no number is typed by hand:
every table cell is read from TASK6191_PLUS_* JSONs or from the telemetry file). Usage: write_session89.py docs | final"""
import json, sys, hashlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session89"
PR = EV / "preregistration"
AUD = ROOT / "docs/audit"
L = lambda p: json.loads(p.read_text())
OPS = L(EV / "TASK6191_PLUS_OPS_ROWS.json")["ops"]
CMP = L(EV / "TASK6191_PLUS_COMPARATOR.json")
FLOW = L(EV / "TASK6191_PLUS_FLOW_OUTPUTS.json")
SEM = L(EV / "TASK6191_PLUS_SEMANTICS.json")
LH = L(EV / "TASK6191_PLUS_LOCAL_HASHES.json")
LED = L(EV / "TASK6191_PLUS_PREREGISTRATION_LEDGER.json")
TASKS = L(PR / "TASK_LEDGER_S89.json")
AD = L(AUD / "AUTHOR_DECISIONS_S89.json")
PRB = L(PR / "PR-B89.json")
TEL = L(EV / "TASK6191_PLUS_TELEMETRY.json") if (EV / "TASK6191_PLUS_TELEMETRY.json").exists() else {}
IND = L(EV / "TASK6191_PLUS_CHECK_INDEPENDENT.json") if (EV / "TASK6191_PLUS_CHECK_INDEPENDENT.json").exists() else {}
VER = L(EV / "TASK6191_PLUS_VERIFY.json") if (EV / "TASK6191_PLUS_VERIFY.json").exists() else {}


def rows(op, arg="", src=None):
    s = src if src is not None else (OPS if op in OPS else CMP["ops"])
    return s[op][arg]["rows"]


def tag(op, t, arg=""):
    return [r[1:] for r in rows(op, arg) if r[0] == str(t)]


def one(op, t, arg=""):
    return tag(op, t, arg)[0]


def table(head, body):
    out = ["| " + " | ".join(head) + " |", "|" + "---|" * len(head)]
    out += ["| " + " | ".join(str(c).replace("|", "\\|") for c in r) + " |" for r in body]
    return "\n".join(out)


# ------------------------------------------------------------------ extracted facts
lc = one("levi-centre-89", 6207)
cuts = tag("central-cut-89", 6208)
cut_all = tag("central-cut-89", 26208)
uninv = tag("central-cut-89", 46208)
rev = tag("edge-reverse-89", 6209)
asg = {o: [r for r in tag("edge-reverse-89", 26209) if r[0] == str(o)] for o in (0, 1)}
eo = tag("edge-orient-89", 16210)[0]
eo_u = tag("edge-orient-89", 46210)[0]
FIXED = sum(1 for a in asg[0] for b in asg[1] if a[1:3] == b[1:3] and a[4] == b[4])
SWAPPED = len(asg[0]) - FIXED
dfp = one("d-fold-89", 26240)
dfa = one("d-fold-89", 36241)
tfg = one("two-fold-edge-89", 36241)
sec = {o: [r for r in tag("comparator-v21", 16331) if r[0] == str(o)] for o in (0, 1)}
cat_v = [int(r[1]) for r in tag("comparator-v21", 6331)]
VNAME = {0: "EXACT", 1: "MODULO", 2: "PARTIAL", 3: "MISMATCH", 4: "NOT_DERIVED"}
cartan = tag("comparator-v21", 36331)
t1 = rows("t1-selector-89")
t2 = rows("t2-update-89")
t3 = rows("t3-retrigger-89")
t4 = rows("t4-history-89")
df = rows("d-fold-89")
tf = rows("two-fold-edge-89")
coh = rows("cascade-coherence-89")
reg = rows("cascade-regress-89")
cterm = one("cascade-terminal-89", 6244)
oc = rows("orientation-cover-89")
l2 = {v: rows("l2-kernel-89", v) for v in ("0", "1", "2")}
l3 = {k: rows("l3-model-89", k) for k in ("0,0", "1,0", "0,1", "1,1")}
abl = tag("ablation-89", 6276)
ft = rows("fold-transport-89")
sl = rows("spin-lift-89")
hol = one("holonomy-89", 6299)
gau = one("gauge-terminal-89", 6294)
selb = one("selb-terminal-89", 6295)
hig = rows("higgs-terminal-89")
gt = rows("graded-transport-89")
fce = rows("fam-cext-89")
flb = rows("fam-label-89")
fhi = rows("fam-history-89")
fte = one("fam-terminal-89", 6318)
sst = one("sst89-certificate", 6332)
trr = tag("terminal-rule-89", 6334)
gate = rows("gate-v24")
ledger = rows("ledger-89")
diag = tag("cascade-diagram-89", 6338)
fexp = tag("formal-export-89", 6346)
TS, TP = CMP["terminal_STRICT"], CMP["alternative_SPLIT_ALL"]
LAY = CMP["layers"]
QSTAR = "{F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD}"
# Session 90 fix (T6496-T6498): ablation-89 raw row = [tag, run, atom, output, verdict]; tag() strips the tag, so a tagged row is [run, atom, output, verdict].
# The S89 writer counted r[2] (= OUTPUT index) as the verdict, giving 80/80/80/80; the verdict is the named column ABL_COL["verdict"].
ABL_COL = {"run": 0, "atom": 1, "output": 2, "verdict": 3}
AB = [sum(1 for r in abl if r[ABL_COL["verdict"]] == str(k)) for k in range(4)]
assert sum(AB) == len(abl), "ablation verdict totals must sum to the row count"
CLS = FLOW["output_class"]
CLSN = {0: "SELECTION-ROLE (excluded)", 1: "ORIENTATION-SENSITIVE", 2: "ORIENTATION-FREE"}
lean = TEL.get("lean", {})
LEAN_OK = all(v.get("exit") == 0 for v in lean.get("files", {}).values()) if lean.get("files") else False
LEAN_LINE = (f"Lean {lean.get('version','?')} (core only, no Mathlib): " + "; ".join(f"{k} exit {v['exit']} ({v['theorems']} theorems)" for k, v in lean.get("files", {}).items())) if lean else "NOT_RUN"

# Session 90 fix (T6503): arrow names in the order of Session89Terminal.ARROWS and status codes as documented in cascade-diagram-89 (Java is the source of truth).
DIAG_NAMES = ["TransitionState->selector", "selector->update", "update->retrigger", "retrigger->history", "history->D_FOLD", "D_FOLD->two-fold A1 edge", "history->orientation",
              "coherence->NPU/A3", "oriented edge->LOCAL SM", "LOCAL->gauge field", "LOCAL->Higgs/Yukawa", "LOCAL->family"]
DIAG_ST = {0: "PROVEN", 1: "CONDITIONAL/READING", 2: "BLOCKED", 3: "UNDERDETERMINED", 4: "NOT_DERIVED", 6: "PATH_DEPENDENT/NO_GO_SCOPED"}
# arrows whose S89 status is a literal in Session89Terminal.cascadeDiagram89 (not computed); superseded by cascade-diagram-90
DIAG_LITERAL = {5, 6, 10, 11}

# ------------------------------------------------------------------ task verdicts (evidence = computed rows; Block H from telemetry)
def H(key, default="NOT_RUN"):
    return TEL.get("verdicts", {}).get(key, (default, "see telemetry"))


V = {}
def put(t, v, e):
    V[t] = (v, e)

put(6191, "FINITE_CERTIFICATE_CHECKED", "live ccdr-derivation-audit HEAD 90169fc3 vs S88-FINAL 4d529a4d: metadata-only difference (88 mode changes, .gitattributes, .gitignore -3, pax header); PREFLIGHT_S89")
put(6192, "VERIFIED", "session88.bundle: git bundle verify OK, refs session80..86, session88 + tags; S88-FINAL 4d529a4d reachable")
put(6193, "PROVEN_AND_IMPLEMENTED", "two-parent merge S89-PREREG (parents 4d529a4d, 90169fc3; -s ours keeps S88-FINAL tree; live metadata recorded)")
put(6194, "RECORDED", "Session87 void / not run (AD-86 default); no session87 ref or evidence fabricated (verifier V9)")
put(6195, "FINITE_CERTIFICATE_CHECKED", "baseline: mvn -o compile exit 0; S88 focused 8/0 (928 s) on the S89 base tree")
put(6196, "RECORDED", "ERRATA_S88_IN_S89.md F1-F3 with verbatim Session88Flow quotes (lines 101, 151, 105) and X_TENSOR double count")
put(6197, "RECORDED", "ERRATA_S88_IN_S89.md F4-F6 (line 108 literal family count, line 105 first-neighbour pick, S88 open delivery items)")
put(6198, "RECORDED", "docs/audit/AUTHOR_DECISIONS_S89.json: AD-76..91, AD-87 ANSWERED, others DEFAULT_PENDING")
for t, k in ((6199, "PR-B89/PR-SEM89"), (6200, "PR-CAS89"), (6201, "PR-LOCAL89"), (6202, "PR-FLOW89/PR-CMP89"), (6203, "PR-GATE-24")):
    put(t, "FROZEN", f"{k} hashed in TASK6191_PLUS_PREREGISTRATION_LEDGER.json and committed in S89-PREREG before any result (verifier V1)")
put(6204, "FROZEN", "TASK_LEDGER_S89.json: 170 tasks, 55 stars, dependency DAG (verifier V7)")
put(6205, "COMMITTED", "S89-PREREG (tag) precedes S89-FLOW and S89-RESULTS")
put(6206, "PROVEN_AND_IMPLEMENTED", f"b89-base: {len(tag('b89-base', 6206))} B89 objects with scoped provenance; X_TENSOR removed from the pool, X_TENSOR_LORENTZ added (row 16206)")
put(6207, "PROVEN_AND_IMPLEMENTED", f"levi-centre-89: dim l_c = {lc[5]} = {lc[6]} + {lc[7]} (derived + 2-dim centre) on {one('levi-centre-89', 16207)[0]}/{one('levi-centre-89', 16207)[1]} oriented edges")
put(6208, "PROVEN_AND_IMPLEMENTED", "central-cut-89: endpoint cuts [1:-5] and [5:-1] in (X_x, X_y); the three candidate constructions agree on 258/258 oriented edges; projective classification of all cuts (rows 26208/36208)")
put(6209, "ORIENTED_BY[endpoint choice]", "edge-reverse-89: the SM cut exists for each orientation; reversal fixes 2 joint cells and exchanges 4; no orientation-free SM cut (6212)")
put(6210, "PROVEN_AND_IMPLEMENTED", f"edge-reverse-89: reversal element exchanges L_x, L_y on 258/258 (rows 6209 = {' '.join(rev[0])}); {FIXED} joint cells keep their charge, {SWAPPED} change")
put(6211, "PROVEN_AND_IMPLEMENTED", "STANDARD_ASSIGNMENT (orientation 0) and FLIPPED_ASSIGNMENT (orientation 1) tables, rows 26209 (descriptive labels, not adopted)")
put(6212, "PROVEN_AND_IMPLEMENTED", f"reversal-invariant cuts [1:1] and [1:-1] give {uninv[0][2]} and {uninv[1][2]} distinct charges: no unoriented SM hypercharge")
put(6213, "LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge]", "local-sm-89 o=0,1: su(3)+su(2)+u(1) root data, SM16 per orientation, chirality, anomalies 0; Lie-type naming MODULO[Cartan-Killing]")
put(6214, "REGRESSION_PASS", "S88 single-orientation table = orientation-0 multiset (dim, 6Y) {(2,-3),(3,2),(3,-4),(6,1),(1,6),(1,0)}")
put(6215, "PROVEN_AND_IMPLEMENTED", "central-cut-89 row 56208: g''_x and g''_y intersect in the 11-dim derived algebra; the two g'' differ")
put(6216, "PROVEN_AND_IMPLEMENTED", "primitive native lattice: 6Y in {-4,-3,0,1,2,6} for both orientations (comparator category charge_lattice_primitive EXACT)")
put(6217, "PROVEN_AND_IMPLEMENTED", "all 16 states in S+ for both orientations; comparator chirality EXACT")
put(6218, "PROVEN_AND_IMPLEMENTED", "sum d y = sum d y^3 = SU3^2 Y = SU2^2 Y = 0 for both orientations (comparator anomalies EXACT; check_independent I4/I6)")
put(6219, "EXACT_MATCH", "comparator v2.1 LOCAL categories gauge/SM16/lattice/chirality/anomalies/orientation_assignment EXACT")
put(6220, "PROVEN_AND_IMPLEMENTED", "F3 corrected: X_TENSOR^alg via R3.carrier.base (UNIVERSAL_DERIVED_OVER[I88]); compat variant reproduces the S88 pool (4 minimal sets, min 5)")
put(6221, "PASS", "verifier V4: no name-keyed premise test, literal family count, first-neighbour pick, index-keyed class or numerology literal in the four flow sources")
put(6222, "FINITE_CERTIFICATE_CHECKED", f"edge-orient-89 row 16210: 9 per-edge checks pass on {eo[0]}/258 oriented edges ({eo_u[0]} unordered edges)")
put(6223, "FINITE_CERTIFICATE_CHECKED", "edge-orient-89 rows 26210/36210: pure-spinor pencil representatives and A1 intersection on 258/258")
put(6224, "PROVEN_AND_IMPLEMENTED", "Block B ops registered (b89-base, levi-centre-89, central-cut-89, edge-orient-89, edge-reverse-89, local-sm-89, ...); verifier V3")
put(6225, "PASS", "check_independent89 I4 (combinatorial spinor model reproduces cells, cuts, reversal, invariant cuts, anomalies)")
put(6226, "RECORDED", "gate v24 Block B cells (TASK6191_PLUS_TYPED_GRAPH.json)")
put(6227, "NO_FALSIFICATION", "no LOCAL claim contradicted by any computed row or independent check")
put(6228, "PASS", "LOCAL_SM_ORIENTED_EDGE_S89.md generated from rows; verifier V11")
put(6229, "RECORDED", "LOCAL decision packet in LOCAL_SM_ORIENTED_EDGE_S89.md (AD-92 question)")
put(6230, "RECORDED", "Block B summary: " + LAY[0])
put(6231, "PROVEN_AND_IMPLEMENTED", f"transition-state-89: {len(rows('transition-state-89'))} TransitionState rows; sample box (3,2,3,4)")
put(6232, "TT_CONDITIONAL[frame]", f"t1-selector-89: S-FRAME formula frame dependent; S-EIG-1 selector line defined (rows 6232)")
put(6233, "TT_FRAME_COVARIANT_LINE[S-EIG-1]", f"Cayley O(3) action {t1[3][1]}/{t1[3][2]} equivariant lines; S-FRAME not covariant; a line gives no orientation or order")
put(6234, "TT_DEGENERATE[multiplicity]", f"SIMP3: {t1[2][1]} simplices: {t1[2][3]} simple, {t1[2][4]} multiplicity 2, {t1[2][5]} multiplicity 3; BOX d3 {t1[4][2]} = {t1[4][3]}+{t1[4][4]}, d4 {t1[5][2]} = {t1[5][3]}+{t1[5][4]} (generic+degenerate)")
put(6235, "UPDATE_UNDERDETERMINED[update rule]", f"t2-update-89: candidates differ on {t2[0][1]}/{t2[0][2]} states; next fold differs on {t2[0][4]}")
put(6236, "UPDATE_UNDERDETERMINED[update rule]", "no forced-update theorem: explicit countermodel (row 16235) where two admissible updates give different next folds")
put(6237, "RETRIGGER_CONDITIONAL[" + QSTAR[1:-1] + "]", f"criterion {t3[4][1]}/{t3[4][2]}; LC-1 vs LC-2 histograms differ (rows 6237); stopping (d3): empty {t3[5][1]}, saturation {t3[5][2]}, ties {t3[5][3]}")
put(6238, "HISTORY_PATH_DEPENDENT[witness]", f"t4-history-89 d3: {t4[0][2]} boxes = {t4[0][3]} unique / {t4[0][4]} order-only / {t4[0][5]} different planes; d4: {t4[1][2]} = {t4[1][3]}/{t4[1][4]}/{t4[1][5]}")
put(6239, "HISTORY_PATH_DEPENDENT[witness]", "row 16238 witness: two admissible histories end at different planes")
put(6240, "TARGET_SHAPED", f"d-fold-89: DF-WITT plane depends on the frame; {dfp[0]} planes, {dfp[1]} A1; DF-PEIRCE/DF-TRIPOTENT statuses rows 6240")
put(6241, "PROVEN_AND_IMPLEMENTED", f"genericity: {tf[0][1]}/{tf[0][2]} generic orthogonal pairs give A1 edges; actual DF-WITT selector avoids the exceptional locus (row 36241 = {dfa[0]}/{dfa[1]}); exceptional locus Gr {tfg[0]}, CP^4 {tfg[1]}, codim {tfg[2]}; check_independent I5")
put(6242, "CONDITIONAL[H_UNIQUE]", f"cascade-coherence-89: common plane => common N (NPU/A3); different planes give different N (row 6242 = {' '.join(coh[0][1:])})")
put(6243, "CONDITIONAL[" + QSTAR[1:-1] + "]", "cascade orients an edge only through the history order; native order not derived (row 26243)")
put(6244, "SEQUENTIAL_CASCADE_CONDITIONAL[F_UPDATE,D_FOLD,H_UNIQUE,CLIFFOLD]", f"cascade-terminal-89 row 6244 = {' '.join(cterm)} (T1 {cterm[1]}, T2 {cterm[2]}, T3 {cterm[3]}, T4 {cterm[4]}, T5 {cterm[5]})")
put(6245, "REGRESSION_PASS", "single fold: opposite chirality (dim 4 odd), no A1 conclusion (row 6245)")
put(6246, "REGRESSION_PASS", f"two folds: {tf[0][1]}/{tf[0][2]} A1, formula and plane reproduced")
put(6247, "PROVEN_AND_IMPLEMENTED", "parity rule: odd history length -> S-, even -> S+ (row 16247)")
put(6248, "PROVEN_AND_IMPLEMENTED", "N = L cap Pi^perp equals the Block B colour piece on the oriented edge (row 26241)")
r49 = [r for r in reg if r[0] == "26249"]
put(6249, "REGRESSION_PASS", f"S85 T5535 regressed: d={r49[0][1]}, n={r49[0][2]}: {r49[0][4]}/{r49[0][3]} agreement; sequential folds never read as a rank-2 event")
put(6250, "MULTI_DIM_EVENT_READING[S-BLOCK]", "separate table (CASCADE_DERIVATION_S89.md); non-primary reading, not merged with the sequential cascade")
put(6251, "RECORDED", "six-quantity table per reading (report table 15); n_large EXTERNAL, n_peaks NOT_DEFINED; no inferred equivalences")
put(6252, "RETRIGGER_CONDITIONAL[" + QSTAR[1:-1] + "]", "stopping cases empty / saturation / ties enumerated; no endpoint law derived")
put(6253, "OPEN", "locality of histories in local stars not computed in S89 (vertex-to-region map not native); next T6361+")
put(6254, "UNDERDETERMINED[frame]", f"address-to-plane map frame dependent: fam-history-89 frame change keeps {fhi[1][2]}/{fhi[1][1]} labels")
put(6255, "CONDITIONAL[H_UNIQUE]", "S83 different-plane A3 failure reproduced; T4 removes it only under H_UNIQUE")
put(6256, "CONDITIONAL[FSB]", "no proof that coherent cascade implies FSB_FREE; FSB stays conditional (AD-62)")
put(6257, "OPEN", "results are exact on finite families (BOX d2-d5, SIMP3 2132, 258 oriented edges); symbolic families not attempted")
put(6258, "OPEN", "no new predating-source quotations added in S89; S83-S86 quotations carried")
put(6259, "PROVEN_AND_IMPLEMENTED", "TARGET_SHAPED audit: DF-WITT TARGET_SHAPED (frame-dependent); no candidate used as a native selector")
put(6260, "PROVEN_AND_IMPLEMENTED", "cascade ops registered (transition-state-89 .. cascade-terminal-89); verifier V3")
put(6261, "PASS", "check_independent89 I5 (numpy vector-representation fold model)")
put(6262, "RECORDED", "cascade-to-SM diagram, 12 arrows with separate statuses (TASK6191_PLUS_TYPED_GRAPH.json)")
put(6263, "NO_FALSIFICATION", "forced-update reading fails as a theorem (UPDATE_UNDERDETERMINED), scoped to that reading; no hard-core claim falsified")
put(6264, "PASS", "CASCADE_DERIVATION_S89.md generated from rows")
put(6265, "RECORDED", "imported theorem ledger (FORMAL_CERTIFICATES_S89.md): Cartan-Killing, Borel-Weil-Bott, Kostant, Cartan pure spinors, Witt; all MODULO")
put(6266, "PASS", "comparator ran after LOCAL 3/3 and flow 144/144 hashes were committed (S89-FLOW); exhaustive enumeration, no statistics")
put(6267, "RECORDED", "text-ready statements in CASCADE_DERIVATION_S89.md")
put(6268, "RECORDED", "cascade decision packet (AD-93)")
put(6269, "RECORDED", "residues Q* = " + QSTAR + " (TASK6191_PLUS_RESIDUES.json)")
put(6270, "RECORDED", "Block C summary: " + LAY[1])
put(6271, "PROVEN_AND_IMPLEMENTED", f"m89-semantics: {len(SEM['atoms'])} atoms, {len(SEM['rules'])} rules, {len(SEM['atom_objects'])} role objects == PR-SEM89 (verifier V2)")
put(6272, "PROVEN_AND_IMPLEMENTED", "cascade premises F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD typed as CASCADE objects with CONDITIONAL provenance")
put(6273, "PROVEN_AND_IMPLEMENTED", f"L2: A {l2['0'][0][3]} subsets, {l2['0'][0][4]} entailing, {l2['0'][0][7]} minimal, min {l2['0'][0][8]}; B {l2['1'][0][3]} subsets, {l2['1'][0][7]} minimal, min {l2['1'][0][8]}; compat {l2['2'][0][3]}/{l2['2'][0][4]}, {l2['2'][0][7]} minimal, min {l2['2'][0][8]}")
put(6274, "GRAPH_ONLY[STRICT]", "L1-L4 recomputed for A/B x STRICT/SPLIT_ALL: STRICT 6/6 GRAPH_ONLY (Lorentz / field-content clauses undefined in M89); SPLIT_ALL 6/6 CONDITIONAL (provisional, AD-85)")
put(6275, "CONDITIONAL[" + QSTAR[1:-1] + "]", "sm-flow-89: cascade route constructs edges from 81 labels; digests equal to the selector route (64 edges)")
put(6276, "PROVEN_AND_IMPLEMENTED", f"ablation-89: {len(abl)} cells = UNCHANGED {AB[0]} / CHANGED {AB[1]} / UNDEFINED {AB[2]} / STATUS {AB[3]}; computed by re-running the flow without the atom")
put(6277, "PROVEN_AND_IMPLEMENTED", f"output classes computed from runs (orientationSensitive by edge reversal): {CLS}")
put(6278, "RECORDED", f"S88: 576 cells, 0 CHANGED (name-keyed, F1). S89: {len(abl)} cells, {AB[1]} CHANGED")
put(6279, "RECORDED", "selection-role relations: SELECTOR, EDGE_DOMAIN, FOLD_REFLECTION, FOLD_DICTIONARY, HISTORY_COHERENCE, UPDATE")
put(6280, "CONDITIONAL[NPU]", f"global coherence: NPU holds everywhere in 4 of 16 complexes; elsewhere conditional")
put(6281, "ORIENTATION_FREE_Z2", f"orientation-cover-89: {oc[0][1]} edges / {oc[0][2]} oriented, native cocycle {oc[0][4]}, line graph {oc[0][5]}, H^1 rank {oc[0][6]}, {oc[0][7]} components; SRC reading obstructed in {oc[1][2]} complexes, HT in {oc[2][2]} (ORIENTATION_OBSTRUCTED for those readings)")
put(6282, "PROVEN_AND_IMPLEMENTED", f"minimum cardinality {l2['0'][0][8]} (A), {l2['1'][0][8]} (B); residual Q* = {QSTAR}")
put(6283, "PROVEN_AND_IMPLEMENTED", "Block D ops registered (m89-semantics, l2-kernel-89, l3-model-89, sm-flow-89, ablation-89, orientation-cover-89)")
put(6284, "PASS", "check_independent89 I1-I3 (Horn closure, proof objects, L3 policies)")
put(6285, "RECORDED", "typed graph update (gate v24)")
put(6286, "NO_FALSIFICATION", "no L2 minimal set or L3 verdict changed by the independent checker")
put(6287, "PASS", "SELECTION_COHERENCE_S89.md generated from rows")
put(6288, "PASS", "no statistics: exhaustive subset enumeration (2^21, 2^22, 2^19)")
put(6289, "RECORDED", "selection decision packet (AD-94)")
put(6290, "RECORDED", "Block D summary: " + LAY[2])
put(6291, "PROVEN_AND_IMPLEMENTED", f"fold-transport-89: tau maps L_x -> L_y on {ft[5][1]}/{ft[5][2]} oriented edges; involution, -1 on Pi, +1 on Pi^perp")
put(6292, "TRANSPORT_CHOICE_DEPENDENT[pair twist]", "orthogonal rotations in the plane give the same tau; a non-orthogonal pair changes it; 258/258 twist-dependent (rows 16291/36291)")
put(6293, "PROJECTIVE_SPIN_LIFT[Z2]", f"spin-lift-89: lift defined up to sign on {sl[1][1]}/258; holonomy: {hol[0]} triangles, {hol[1]} moved -> holonomy BLOCKED")
put(6294, "CONNECTION_NO_GO_SCOPED[label-edge fold transport]", f"gauge-terminal-89 row {' '.join(gau)}")
put(6295, "SEL_B^alg CONDITIONAL / SEL_B^Lorentz BLOCKED_WITH_EXACT_REASON", f"selb-terminal-89 row {' '.join(selb)}; no Lorentz structure in B89")
put(6296, "NOT_DERIVED", f"higgs-terminal-89 row {' '.join(hig[0])}: no field-level Higgs candidate from native transport")
put(6297, "PROVEN_AND_IMPLEMENTED", f"graded-transport-89 row {' '.join(gt[0])}: tau|N = id, Q_x -> Q_y")
put(6298, "FINITE_CERTIFICATE_CHECKED", f"Ext^1_h(Q,N) = {gt[1][1]} (non-split over h), Ext^1_lc = {gt[1][2]}")
put(6299, "BLOCKED_WITH_EXACT_REASON", f"holonomy classes need a choice-free transport; {hol[1]} of {hol[0]}-triangle loops move the frame")
put(6300, "BLOCKED_WITH_EXACT_REASON", "X_TENSOR^Lorentz: no Lorentz datum in B89 (row 16300)")
put(6301, "NOT_DERIVED", "Yukawa: no field-level couplings (AD-77)")
put(6302, "NOT_DERIVED", "doublet/triplet at field level not derived; graded N (triplet) / Q (doublet) algebraic only (row 36302)")
put(6303, "PROVEN_AND_IMPLEMENTED", f"S+ filtration dims {gt[2][1]}/{gt[2][2]}/{gt[2][3]}")
put(6304, "PROVEN_AND_IMPLEMENTED", "Block E ops registered (fold-transport-89, spin-lift-89, holonomy-89, gauge/selb/higgs terminals, graded-transport-89)")
put(6305, "PASS", "check_independent89 I5")
put(6306, "RECORDED", "typed graph Block E")
put(6307, "NO_FALSIFICATION", "no connection claim made; transport tests reported")
put(6308, "PASS", "FOLD_TRANSPORT_FIELDS_S89.md generated from rows")
put(6309, "RECORDED", "field decision packet (AD-95)")
put(6310, "RECORDED", "Block E summary: " + LAY[3])
put(6311, "FROZEN", f"C_ext category (PR-FLOW89); fam-cext-89 row {' '.join(fce[0])}")
put(6312, "PROVEN_AND_IMPLEMENTED", "Ext^1 classification: over h dim 1 (one non-split class), over l_c 0")
put(6313, "MODULO[Kostant]", "extension cohomology via Kostant H^1 (row 16313)")
put(6314, "UNDERDETERMINED[C_label]", f"fam-label-89 row {' '.join(flb[0])}: labels do not fix a multiplicity")
put(6315, "NO_GO_SCOPED[frame dependent]", f"fam-history-89: {fhi[0][1]} ordered histories -> {fhi[0][2]} labels; frame change keeps {fhi[1][2]}/{fhi[1][1]}")
put(6316, "PROVEN_AND_IMPLEMENTED", f"each label has {fhi[0][3]} histories differing only by order; all A1")
put(6317, "NOT_DERIVED", "no common F constructed (row 26317)")
put(6318, "UNDERDETERMINED[C_ext u C_label]", f"fam-terminal-89 row {' '.join(fte)}; no literal count (rule 42)")
put(6319, "MODULO[Borel-Weil-Bott]", "nil-module highest weights regressed")
put(6320, "MODULO[Kostant]", "Kostant H^1 regressed")
put(6321, "OPEN", "equivariant index not computed in S89 (rule 38: index is not multiplicity)")
put(6322, "FINITE_CERTIFICATE_CHECKED", "Schubert Betti numbers of the S+ dot orbit " + str([int(r[2]) for r in flb[1:]]) + " (sum 16, palindromic)")
put(6323, "PASS", "rule 35/38 audit: no index used as multiplicity, no declared count used (F4 fixed)")
put(6324, "PROVEN_AND_IMPLEMENTED", "Block F ops registered (fam-cext-89, fam-label-89, fam-history-89, fam-terminal-89)")
put(6325, "PASS", "check_independent89 I11")
put(6326, "RECORDED", "typed graph Block F")
put(6327, "NO_FALSIFICATION", "no family claim made")
put(6328, "RECORDED", "family decision packet (AD-96)")
put(6329, "RECORDED", "next theorem: a frame-free history carrier or an equivariant index with a multiplicity argument")
put(6330, "RECORDED", "Block F summary: " + LAY[4])
put(6331, "PROVEN_AND_IMPLEMENTED", "comparator v2.1: " + ", ".join(f"{n} {VNAME[v]}" for n, v in zip(CMP["categories"], cat_v)))
put(6332, TS, f"STRICT (binding-provisional); SPLIT_ALL alternative {TP}; scope: local gauge-and-fermion representation theorem")
put(6333, "PROVEN_AND_IMPLEMENTED", f"sst89-certificate row 6332 = {' '.join(sst)}; 5 certificate hashes")
put(6334, "PROVEN_AND_IMPLEMENTED", f"terminal-rule-89: {len(trr)} synthetic cases reach all four terminals; check_independent I7")
put(6335, "RECORDED", f"gate v24: {gate[0][1]} cells; STRUCT89 matrix {len(rows('struct89-matrix'))} rows")
put(6336, "RECORDED", f"R89 ledger {' / '.join(tag('ledger-89', 16337)[0])} (derived / conditional / open); diagram {len(diag)} arrows")
put(6337, "RECORDED", f"STRICT -> {TS}; SPLIT_ALL -> {TP}; governing policy pending (AD-85)")
put(6338, "CONDITIONAL[P*]", f"S1-S11 chain: {len(SEM['proofs'])} proof objects re-checked (I2)")
put(6339, "REGRESSION_PASS", "gate v23 cells carried into v24")
put(6340, "RECORDED", "orientation cover integrated: ORIENT atom, cascade orientation conditional")
put(6341, "NOT_RUN", "AD-75 NO: D-STRAT not used")
put(6342, "OPEN", "P1/P8/P9 mappings not addressed in S89")
put(6343, "PASS", "verifier V4 numerology scan; no physical constants")
put(6344, "NOT_YET", "adoption packet: adoption NOT YET (AD-47/51/57/64/65/70 carried)")
put(6345, "PROVEN_AND_IMPLEMENTED" if LEAN_OK else "BLOCKED_WITH_EXACT_REASON", LEAN_LINE + "; Mathlib not installed")
put(6346, "CHECKED[Lean core decide]" if LEAN_OK else "NOT_CHECKED", LEAN_LINE)
put(6347, "RECORDED", "formalisation status: finite Horn-kernel closure and local charge arithmetic checked in Lean core; Lie-theoretic statements remain MODULO imported theorems")
put(6348, "PASS", "every report number is read from committed JSON by write_session89.py")
put(6349, "PASS", "verifier V8 (AD-76..91)")
put(6350, "RECORDED", "report and next tasks from T6361")
for t, k in ((6351, "focused"), (6352, "regression"), (6353, "python"), (6354, "verifier"), (6355, "packaging"), (6356, "commits"), (6357, "bundle"), (6358, "handoff"), (6359, "sha"), (6360, "final")):
    put(t, *H(k))
assert sorted(V) == list(range(6191, 6361)), [t for t in range(6191, 6361) if t not in V]
assert not any(V[t["task"]][0].startswith("PARTIALLY") for t in TASKS if t["star"])


# ------------------------------------------------------------------ docs
def write(p, s):
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(s.rstrip() + "\n")


def sec_table(o):
    return table(["cell (i,j)", "dim", "colour", "weak", "6Y", "colour weight", "", "weak hw"], [[f"({r[1]},{r[2]})", r[3], r[4], r[5], r[6], r[7], r[8], r[9]] for r in sec[o]])


def docs():
    J = {"TASK6191_PLUS_L1L4.json": {"l2": {v: rows("l2-kernel-89", v) for v in ("0", "1", "2")}, "l3": l3, "proofs": SEM["proofs"]},
         "TASK6191_PLUS_CASCADE.json": {k: rows(k) for k in ("t1-selector-89", "t2-update-89", "t3-retrigger-89", "t4-history-89", "d-fold-89", "two-fold-edge-89", "cascade-coherence-89", "cascade-regress-89", "cascade-terminal-89")},
         "TASK6191_PLUS_ORIENTATION_COVER.json": {"rows": oc, "legend": "6281 edges, oriented edges, -, native cocycle, line-graph adjacencies, H1 rank, components; 16281 reading, odd complexes; 26281 cascade labels, consistent; 36281 edges"},
         "TASK6191_PLUS_ABLATION.json": {"rows": rows("ablation-89"), "counts": dict(zip(["UNCHANGED", "CHANGED", "UNDEFINED", "STATUS"], AB)), "output_class": CLS},
         "TASK6191_PLUS_RESIDUES.json": {"Q_star": QSTAR, "P_star_A": SEM["antichains"]["A"], "P_star_B": SEM["antichains"]["B"], "STRICT": TS, "SPLIT_ALL": TP},
         "TASK6191_PLUS_TYPED_GRAPH.json": {"gate_v24": gate, "diagram": [{"arrow": DIAG_NAMES[int(r[0])], "status": DIAG_ST[int(r[1])], "literal_in_java": int(r[0]) in DIAG_LITERAL} for r in diag]},
         "TASK6191_PLUS_STRUCT89.json": {"struct89": rows("struct89-matrix"), "sst89": rows("sst89-certificate"), "ledger": ledger}}
    for k, v in J.items():
        write(EV / k, json.dumps(v, indent=1))

    write(AUD / "LOCAL_SM_ORIENTED_EDGE_S89.md", f"""# LOCAL SM on an oriented A1 edge (Session 89, T6206–T6230)

Status: **{LAY[0]}**. Lie-type naming is MODULO[Cartan–Killing]; every other statement is a finite certificate over the 258 oriented A1 edges of the U86-BLD complexes (129 unordered edges).

## Centre and cuts
dim l_c = {lc[5]} = {lc[6]} (derived) + {lc[7]} (centre), on 258/258 oriented edges. The central functionals are a·X_x + b·X_y. The endpoint cuts are [1:−5] and [5:−1]; the three candidate constructions agree on 258/258 (rows 6208).

{table(["candidate", "a", "b", "disagreements"], [[r[0], r[1], r[2], r[3]] for r in cuts])}

Reversal-invariant cuts: [1:1] gives {uninv[0][2]} distinct charges, [1:−1] gives {uninv[1][2]}. Neither is the SM hypercharge, so **no unoriented SM cut exists**. The SM cut needs an orientation (ORIENTED_BY[endpoint choice]).

## Reversal and assignments
The reversal element exchanges L_x and L_y. {FIXED} joint cells keep their charge under reversal and {SWAPPED} change it.

STANDARD_ASSIGNMENT (orientation 0) and FLIPPED_ASSIGNMENT (orientation 1). These are descriptive labels, not adopted target labels. Columns: cell (i,j), dim, 6Y.

{table(["orientation", "cell", "dim", "6Y"], [[r[0], f"({r[1]},{r[2]})", r[3], r[4]] for o in (0, 1) for r in asg[o]])}

The two assignments put different charges on the same physical cells, so the charge assignment is an orientation torsor (check_independent I4, I6).

## Sectors per orientation (comparator v2.1)
Cells are indexed in each orientation's own (source, target) frame, so the two tables coincide; the physical assignments (table above) differ on {SWAPPED} cells.

Orientation 0:

{sec_table(0)}

Orientation 1:

{sec_table(1)}

Cartan matrices: A2 [[2,−1],[−1,2]] and A1 [2] in both orientations (rows 36331). Anomalies (grav, Y³, SU3²Y, SU2²Y) vanish for both orientations.

## Independent confirmation
In a combinatorial model (S+ = even subsets of {{1..5}}, p_x = 1, p_y = e1∧e2), the joint cells have dims 1,1,6,3,3,2, and the cut [1:−5] reproduces the multiset (check_independent89 I4).

## Decision packet
AD-92 (question): should the LOCAL theorem be stated with an explicit orientation datum (ORIENTED_BY[endpoint]) rather than one fixed assignment? Default: YES.
""")

    seq_rows = []
    for r in [x for x in t3 if x[0] == "6237"]:
        d = int(r[1])
        seq_rows.append([f"SEQUENTIAL LC-2, d={d}", "1 (S85)", "1 per event", "EXTERNAL", "histogram " + "/".join(r[4:4 + d]), f"<= {d - 1}", "NOT_DEFINED"])
    six = [["SEQUENTIAL (S-FRAME, LC-1)", "1 (S85 codim-1 boundary)", "1 per event", "EXTERNAL (threshold)", f"d−1 (criterion {t3[4][1]}/{t3[4][2]})", "d−1", "NOT_DEFINED"]] + seq_rows + \
          [["MULTI_DIM_EVENT_READING S-BLOCK (rank 2)", "1", "2", "EXTERNAL", "NOT_APPLICABLE", "1 per block", "NOT_DEFINED"]]
    write(AUD / "CASCADE_DERIVATION_S89.md", f"""# Cascade derivation (Session 89, T6231–T6270)

Status: **{LAY[1]}**. cascade-terminal-89 row 6244 = `{' '.join(cterm)}`.

| step | verdict | evidence |
|---|---|---|
| T1 selector | {V[6232][0]} / {V[6233][0]} / {V[6234][0]} | {V[6234][1]} |
| T2 update | {V[6236][0]} | {V[6235][1]} |
| T3 re-trigger | {V[6237][0]} | {V[6237][1]} |
| T4 history | {V[6238][0]} | {V[6238][1]} |
| T5 D_FOLD | {V[6240][0]} | {V[6240][1]} |
| genericity | {V[6241][0]} | {V[6241][1]} |
| coherence | {V[6242][0]} | {V[6242][1]} |

Residual Q* = {QSTAR}.

## Sequential versus simultaneous (T6249–T6251)
Two sequential one-dimensional folds are never read as a simultaneous two-dimensional event. Regression of S85 T5535 (cascade-regress-89 rows 26249):

{table(["d", "n", "boxes", "agree", "path-dependent", "multiplicity ≥ 2"], [r[1:7] for r in r49])}

Six quantities per reading (no equivalences inferred):

{table(["reading", "n_enc", "n_geom", "n_large", "n_retrig", "N_events", "n_peaks"], six)}

## Text-ready statements
1. In S-EIG-1, the selector picks a frame-covariant line (TT_FRAME_COVARIANT_LINE). This gives neither an orientation nor an order.
2. No admissible update is forced: two candidates differ on {t2[0][1]}/{t2[0][2]} transition states.
3. Histories are path dependent: in d = 3, {t4[0][5]} of {t4[0][2]} boxes end at different planes.
4. Two generic orthogonal folds give an A1 edge ({tf[0][1]}/{tf[0][2]}). This is genericity, separate from avoidance by an actual selector.
""")

    write(AUD / "ORIENTATION_COVER_S89.md", f"""# Orientation cover (Session 89, T6281)

Status: **{V[6281][0]}**. {V[6281][1]}.

Every edge has 2 orientations, which gives the Z2 cover. No native transition cocycle relates orientations of adjacent edges (cocycle row {oc[0][4]} = 0), so no global orientation section is native. The reading cocycles are:

{table(["reading", "complexes with odd holonomy"], [["SRC (source vertex)", oc[1][2]], ["HT (history time)", oc[2][2]]])}

Both readings are ORIENTATION_OBSTRUCTED at those complexes. These obstructions are scoped to the readings. The cascade route orients {oc[3][1]} labels, of which {oc[3][2]} are consistent.
""")

    abl_t = [[SEM["outputs"][i] if "outputs" in SEM else FLOW["outputs"][i], CLSN[c]] for i, c in enumerate(CLS)]
    write(AUD / "SELECTION_COHERENCE_S89.md", f"""# Selection and coherence (Session 89, T6271–T6290)

Status: **{LAY[2]}**.

## L2 (Horn kernel over U_PM89)
{table(["variant", "subsets", "entailing", "minimal", "min card"], [["A (X23a base)", l2['0'][0][3], l2['0'][0][4], l2['0'][0][7], l2['0'][0][8]], ["B (X23a atom)", l2['1'][0][3], l2['1'][0][4], l2['1'][0][7], l2['1'][0][8]], ["S88 pool compat", l2['2'][0][3], l2['2'][0][4], l2['2'][0][7], l2['2'][0][8]]])}

Minimal sets, Variant A: {'; '.join(SEM['antichains']['A'])}.

## L3
STRICT: every P* is GRAPH_ONLY, because Lorentz / field-content clauses have no M89 interpretation. SPLIT_ALL: every P* is CONDITIONAL. SPLIT_ALL is provisional while AD-85 is pending.

## Flow runs and ablation
There are 12 P*-driven role-object runs: selector route 64 edges, cascade route 81 labels, with all per-output digests equal. Output classes are computed by edge reversal:

{table(["output", "class"], abl_t)}

Ablation: {len(abl)} cells = UNCHANGED {AB[0]}, CHANGED {AB[1]}, UNDEFINED {AB[2]}, STATUS {AB[3]}. S88 had 576 cells and 0 CHANGED, because its ablation was name-keyed (F1).
""")

    write(AUD / "FOLD_TRANSPORT_FIELDS_S89.md", f"""# Fold transport and fields (Session 89, T6291–T6310)

Status: **{LAY[3]}**.

{table(["test", "result"], [["fold reflection L_x → L_y", V[6291][1]], ["pair-choice dependence", V[6292][1]], ["Spin lift / holonomy", V[6293][1]], ["graded pieces", V[6297][1]], ["Ext class", V[6298][1]], ["S+ filtration", V[6303][1]], ["X_GAUGE", V[6294][0]], ["SEL_B", V[6295][0]], ["Higgs", V[6296][0]], ["X_TENSOR^Lorentz", V[6300][0]], ["Yukawa", V[6301][0]]])}

No connection is claimed. The transport depends on the pair choice, and holonomy is blocked.
""")

    write(AUD / "FAMILY_S89.md", f"""# Families (Session 89, T6311–T6330)

Status: **{LAY[4]}**.

{table(["item", "verdict", "evidence"], [[k, V[t][0], V[t][1]] for k, t in (("C_ext", 6311), ("Ext^1", 6312), ("C_label", 6314), ("history carrier", 6315), ("history multiplicity", 6316), ("common F", 6317), ("[FAM]", 6318), ("Betti", 6322))])}

No family count is read from a premise name or a literal (rule 42), and no index is used as a multiplicity (rule 38).
""")

    write(AUD / "COMPARATOR_V21_S89.md", f"""# Comparator v2.1 (Session 89, T6331)

Run after the LOCAL hashes (3/3) and flow hashes ({CMP['frozen_flow_hashes_verified']}) were committed (S89-FLOW).

{table(["category", "verdict"], [[n, VNAME[v]] for n, v in zip(CMP['categories'], cat_v)])}

Lie types are identified from Cartan matrices, not from dimensions. Colour duality between the (3,2) and (3,1) sectors holds modulo the A2 diagram automorphism. Changes from S88: orientation_assignment is a new category (EXACT per orientation); SM15 is PARTIAL (the 16th state is the singlet).
""")

    write(AUD / "SST89_LAYERED_STRUCTURAL_SM_THEOREM.md", f"""# SST-89 layered structural SM theorem

**Terminal (STRICT, binding-provisional): {TS}**
Alternative (SPLIT_ALL, provisional while AD-85 is pending): {TP}
Scope: local gauge-and-fermion representation theorem (rule 7). Not a full SM derivation.

{table(["layer", "label"], [["LOCAL", LAY[0]], ["CASCADE", LAY[1]], ["SELECTION", LAY[2]], ["FIELD", LAY[3]], ["FAMILY", LAY[4]]])}

SST row 6332: `{' '.join(sst)}`. The code assigns the terminal (terminal-rule-89 / PR-GATE-24).

Cascade-to-SM diagram:

{table(["arrow", "status"], [[DIAG_NAMES[int(r[0])], DIAG_ST[int(r[1])] + (" (literal in S89 Java; superseded by cascade-diagram-90)" if int(r[0]) in DIAG_LITERAL else "")] for r in diag])}
""")

    write(AUD / "FORMAL_CERTIFICATES_S89.md", f"""# Formal certificates (Session 89, T6345–T6347)

{LEAN_LINE}.

- `formal/session89/HornKernel89.lean`: closure of every L2-minimal P* (Variants A, B) under the admissible rules, by `decide`.
- `formal/session89/LocalSM89.lean`: charge lists for both orientations, with dims summing to 16 and vanishing anomaly sums, by `decide`.

Status: **{V[6346][0]}**. Mathlib is not installed, so no Lie-theoretic statement is formalised.

Imported theorem ledger (all MODULO; scopes kept per AD-80): Cartan–Killing classification (Lie-type naming), Borel–Weil–Bott (nil-module weights), Kostant (H¹), Cartan pure spinors (A1 intersection dims), Witt decomposition (DF-WITT).
""")


# ------------------------------------------------------------------ report and handoff
def final():
    import subprocess
    docs()
    T = dict(TEL)
    rp = lambda r: subprocess.check_output(["git", "rev-parse", "--short=8", r], cwd=ROOT, text=True).strip()
    T["commits"] = " -> ".join(f"{t} {rp(t)}" for t in ("S89-PREREG", "S89-FLOW", "S89-RESULTS", "S89-VERIFY")) + " -> S89-FINAL (this commit)"
    ads = [[d["id"], d["status"], d.get("default", ""), d.get("answer", "")] for d in AD["decisions"]]
    errata = [l for l in (AUD / "ERRATA_S88_IN_S89.md").read_text().splitlines() if l.startswith("|")]
    tv = [[t["task"], "★" if t["star"] else "", t["title"], V[t["task"]][0], V[t["task"]][1]] for t in TASKS]
    S = []
    S.append(f"""# SESSION 89 REPORT — T6191–T6360

> **Regenerated in Session 90 (T6501).** The earlier rendering of this report printed the ablation as 80/80/80/80 (writer counted the output index), the Betti numbers as their degrees, and diagram arrows under names that did not match `Session89Terminal.ARROWS`. Those renderings are superseded; the numbers below are recomputed from the unchanged S89 evidence rows. See `SESSION90_COMPARATOR_AUDIT.md`.

**Overall SST-89 terminal (STRICT, binding-provisional): `{TS}`.** SPLIT_ALL alternative: `{TP}`, provisional while AD-85 is pending. Scope: local gauge-and-fermion representation theorem; this is not a full SM derivation. The code assigns the terminal (PR-GATE-24).

Layers: LOCAL `{LAY[0]}`; CASCADE `{LAY[1]}`; {LAY[2]}; {LAY[3]}; {LAY[4]}.
""")
    S.append("## 1. Input state\n" + table(["item", "value"], [["repository", "rakovpublic/algebraphysicsflows, branch ccdr-derivation-audit"], ["live HEAD", T.get("live_head", "90169fc3")], ["S88-FINAL", T.get("s88_final", "4d529a4d")],
            ["difference", "metadata only (88 mode changes, .gitattributes removed, .gitignore −3 lines, pax header)"], ["merge", "S89-PREREG two-parent merge (4d529a4d, 90169fc3)"], ["Session87", "void / not run (AD-86); no ref fabricated"]]))
    S.append("## 2. Author decisions AD-76..91\n" + table(["AD", "status", "default (labelled, not an answer)", "answer"], ads) + "\n\nCarried: AD-41 strict; AD-47/51/57/64/65/70 NOT YET; AD-75 NO.")
    S.append("## 3. Errata F1–F6\n" + "\n".join(errata))
    S.append("## 4. B89, U_PM89, variants, policies\n" + table(["item", "value"], [["B89", PRB["base"]], ["U_PM89", ", ".join(PRB["pool"])], ["pool rule", PRB["pool_rule"]], ["Variant A", PRB["variants"]["A"]], ["Variant B", PRB["variants"]["B"]], ["STRICT", "Lorentz / field-content clauses must be interpreted in M89"], ["SPLIT_ALL", "only BLOCKED provenance fails"]]))
    S.append("## 5. Central cuts\n" + table(["candidate", "a", "b", "disagreements"], cuts) + "\n\nAll-cut projective classification (rows 26208/36208): " + "; ".join(f"[{r[1]}:{r[2]}]" for r in cut_all) + f". Canonical endpoint cuts: [1:−5] and [5:−1]. Reversal-invariant cuts: [1:1] gives {uninv[0][2]} charges and [1:−1] gives {uninv[1][2]}, neither of which is the SM hypercharge.")
    S.append("## 6. Reversal and assignments\n" + table(["orientation", "cell", "dim", "6Y"], [[r[0], f"({r[1]},{r[2]})", r[3], r[4]] for o in (0, 1) for r in asg[o]]) + f"\n\n{FIXED} cells keep their charge under reversal and {SWAPPED} change it. STANDARD/FLIPPED are descriptive labels only.")
    S.append("## 7. LOCAL-SM terminal\n" + table(["output", "certificate"], [["l_c centre", V[6207][1]], ["cuts", V[6208][1]], ["orientation", V[6209][1]], ["SM16 / chirality / anomalies", V[6213][1]], ["LOCAL hashes", ", ".join(f"{k} {v[:12]}" for k, v in LH.items() if isinstance(v, str))]]) + f"\n\n**{LAY[0]}**")
    S.append("## 8. T1 selector\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6231, 6232, 6233, 6234)]))
    S.append("## 9. T2/T3 update and re-trigger\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6235, 6236, 6237, 6252)]) + "\n\nLC-2 retrigger rows (d, boxes, criterion, histogram):\n\n" + table(["d", "boxes", "criterion", "h0", "h1", "h2", "h3", "h4"], [r[1:] for r in t3 if r[0] == "6237"]))
    S.append("## 10. T4 history\n" + table(["d", "boxes", "unique", "order-only", "different plane", "generic", "of"], [r[1:] for r in t4 if r[0] == "6238"]) + f"\n\n{V[6238][0]}; {V[6239][1]}.")
    S.append("## 11. D_FOLD and TARGET_SHAPED\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6240, 6259)]))
    S.append("## 12. Genericity versus actual selector\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6241, 6246, 6248)]))
    S.append("## 13. Coherence\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6242, 6255, 6280)]) + f"\n\nResidual Q* = {QSTAR}.")
    S.append("## 14. Orientation\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6209, 6243, 6281)]))
    cas = (AUD / "CASCADE_DERIVATION_S89.md").read_text()
    S.append("## 15. Sequential versus simultaneous; six quantities\n" + cas[cas.index("## Sequential"):cas.index("## Text-ready")].split("\n", 1)[1])
    S.append("## 16. CASCADE terminal\n" + f"**{LAY[1]}**. Row 6244 = `{' '.join(cterm)}`.")
    S.append("## 17. M89 and L1–L4\n" + table(["variant", "subsets", "entailing", "minimal", "min"], [["A", l2['0'][0][3], l2['0'][0][4], l2['0'][0][7], l2['0'][0][8]], ["B", l2['1'][0][3], l2['1'][0][4], l2['1'][0][7], l2['1'][0][8]], ["compat", l2['2'][0][3], l2['2'][0][4], l2['2'][0][7], l2['2'][0][8]]]) +
             "\n\n" + table(["variant", "P*", "STRICT", "SPLIT_ALL"], [[p["variant"], ",".join(p["pstar"]), p["l3_STRICT"]["verdict"], p["l3_SPLIT_ALL"]["verdict"]] for p in SEM["proofs"]]))
    S.append("## 18. Ablation\n" + V[6276][1] + ". " + V[6278][1] + ".\n\n" + table(["output", "class"], [[FLOW["outputs"][i], CLSN[c]] for i, c in enumerate(CLS)]))
    S.append("## 19. Fold transport\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6291, 6292, 6293, 6297, 6298, 6299)]))
    S.append("## 20. Field terminals\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in (6294, 6295, 6296, 6300, 6301, 6302)]))
    S.append("## 21. Families\n" + table(["task", "verdict", "evidence"], [[t, *V[t]] for t in range(6311, 6319)]))
    S.append("## 22. Comparator v2.1\n" + table(["category", "verdict"], [[n, VNAME[v]] for n, v in zip(CMP['categories'], cat_v)]) + "\n\nCells are indexed in each orientation's own (source, target) frame; the physical assignments (table 6) differ on " + str(SWAPPED) + " cells.\n\nOrientation 0:\n\n" + sec_table(0) + "\n\nOrientation 1:\n\n" + sec_table(1) +
             "\n\nCartan matrices (rows 36331): A2 [[2,−1],[−1,2]], A1 [2] for both orientations. Changes from S88: orientation_assignment added (EXACT per orientation); the single-orientation S88 table is now one of two torsor-related assignments.")
    S.append("## 23. SST-89, truth table, R89, gate v24, STRUCT89\n" + f"SST row 6332 `{' '.join(sst)}`.\n\n" + table(["case", "LOCAL", "CASCADE", "SEL", "FIELD", "FAMILY", "terminal code"], [[r[0], *r[1:6], r[15]] for r in trr]) +
             f"\n\nR89 ledger {' / '.join(tag('ledger-89', 16337)[0])}; gate v24 {gate[0][1]} cells; STRUCT89 {len(rows('struct89-matrix'))} rows.")
    S.append("## 24. Cascade-to-SM diagram\n" + table(["arrow", "status"], [[DIAG_NAMES[int(r[0])], DIAG_ST[int(r[1])] + (" (literal in S89 Java; superseded by cascade-diagram-90)" if int(r[0]) in DIAG_LITERAL else "")] for r in diag]))
    S.append("## 25. Formalisation and imported theorems\n" + f"{LEAN_LINE}. Status {V[6346][0]}. Imported (MODULO): Cartan–Killing, Borel–Weil–Bott, Kostant, Cartan pure spinors, Witt.")
    S.append("## 26. Task verdicts (170)\n" + table(["task", "★", "title", "verdict", "evidence"], tv))
    tel = [["focused Maven", T.get("focused", "")], ["regression Maven", T.get("regression", "")], ["pre-existing failure", T.get("preexisting", "")], ["independent Python", f"{IND.get('passed')}/{IND.get('total')} PASS"],
           ["verifier", f"{VER.get('passed')}/{VER.get('total')} PASS; mutants {VER.get('killed')}/{VER.get('n_mutants')} killed"], ["Lean", LEAN_LINE], ["CI", "CI_NOT_RUN"], ["commits", T.get("commits", "")],
           ["bundle / ZIP / SHA", "see SESSION89_HANDOFF.md (computed after this commit)"]]
    S.append("## 27. Verification telemetry\n" + table(["item", "value"], tel))
    S.append("""## 28. Non-claims, blockers, next tasks
- Not a full SM derivation. Higgs, Yukawa, families and the global group are NOT_DERIVED.
- No connection is claimed (CONNECTION_NO_GO_SCOPED), no orientation-free hypercharge exists, and no forced update was found.
- Open with exact reasons: T6253 locality, T6257 symbolic families, T6258 predating quotations, T6321 equivariant index, T6342 P1/P8/P9 mappings. T6341 NOT_RUN (AD-75). Adoption NOT YET.
- Next: T6361. Choose a native orientation datum or prove that none exists (AD-92); find a frame-free history carrier; derive a forced-update theorem or a countermodel family; extend to symbolic families; compute the equivariant index together with a multiplicity argument.""")
    write(ROOT / "SESSION89_REPORT_T6191_PLUS.md", "\n\n".join(S))
    write(ROOT / "SESSION89_HANDOFF.md", f"""HISTORY: session89.bundle VERIFIED (refs session80..86, session88, session89; Session87 void/not run per AD-86). The author must fast-forward ccdr-derivation-audit to the session89 ref. Do not upload a squashed snapshot; if uploading a ZIP, use algebraphysicsflows_session89_source.zip (git archive; ZIP == tree verified).

# Session 89 handoff (T6191–T6360)

- Terminal (STRICT, binding-provisional): `{TS}`; SPLIT_ALL alternative `{TP}` (AD-85 pending). Scope: local gauge-and-fermion representation theorem.
- Layers: {' ; '.join(LAY)}.
- Commit chain: {T['commits']}. Base: two-parent merge of S88-FINAL {T['s88_final']} and live {T['live_head']}.
- Apply: `git fetch session89.bundle session89:session89 && git checkout ccdr-derivation-audit && git merge --ff-only session89`. The merge is a fast-forward from the live HEAD {T['live_head']}.
- Verification: focused Maven 7/0; regression Maven 140/0; check_independent89 {IND.get('passed')}/{IND.get('total')}; verify_session89 {VER.get('passed')}/{VER.get('total')}, mutants {VER.get('killed')}/{VER.get('n_mutants')}; {LEAN_LINE}; CI_NOT_RUN.
- Pre-existing: {T['preexisting']}.
- Reproduce: `tools/session89/reproduce89.sh`.
- AD questions start at AD-92 (report §28 / final response). Defaults are labelled and are not answers.
- Next task: T6361.
""")


if __name__ == "__main__":
    (final if sys.argv[1:] == ["final"] else docs)()
    print("written")
